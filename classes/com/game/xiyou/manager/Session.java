 package com.game.xiyou.manager;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ChiBiUser;
import com.game.xiyou.bean.NpcDialog;
import com.game.xiyou.bean.SectPkUser;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSetting;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.fight.ChiBiFightManager;
 import com.game.xiyou.fight.FightAtt;
 import com.game.xiyou.fight.FightBase;
 import com.game.xiyou.fight.FightSessionManager;
 import com.game.xiyou.fight.SectFightManager;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.User;
 import com.sjgo5.forum.bean.UserBean;
 import java.io.PrintStream;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class Session
 {
     private static Hashtable sessions;
     private Hashtable attribute;
     private long lastActive;
     private long loginTime;
     private UserBean user;
     private String sid;
     private int roleid;
     private String ip;
     private int active;
     private int cid;
     private UserSetting setting;
     private long fight_time;
     private long pick_time;
     private boolean setcorfight;
     private int version;
     private int wide;
     private int mem;
     private long daysign;
     private int daysign_ing;
     private String ua;
     private String IMEI;
     
     static {
         Session.sessions = new Hashtable();
     }
     
     public int getMem() {
         return this.mem;
     }
     
     public void setMem(final int men) {
         this.mem = mem;
     }
     public long getdaysign() {
         return this.daysign;
     }
     
     public void setdaysign(final long daysign) {
         this.daysign = daysign;
     }
     public int getdaysign_ing() {
         return this.daysign_ing;
     }
     
     public void setdaysign_ing(final int daysign_ing) {
         this.daysign_ing = daysign_ing;
     }
     
     public boolean isSetcorfight() {
         return this.setcorfight;
     }
     
     public void setSetcorfight(final boolean setcorfight) {
         this.setcorfight = setcorfight;
     }
     
     public String getUa() {
         return this.ua;
     }
     
     public void setUa(final String ua) {
         this.ua = ua;
     }
     
     public Session(final UserBean userBean) {
         this.attribute = new Hashtable();
         this.setting = null;
         this.setcorfight = true;
         this.version = 0;
         this.wide = 0;
         this.mem = 0;
         this.IMEI = null;
         if (userBean != null) {
             this.user = userBean;
             String sessionID_time;
             do {
                 sessionID_time = createSessionID_time();
                 this.sid = sessionID_time;
             } while (RoleDAO.getUserBean(sessionID_time) != null);
             if (RoleDAO.getSidByUserId(this.user.getId()) == null) {
                 RoleDAO.insertSession(this.user.getId(), this.sid);
             }
             else {
                 RoleDAO.updateSid(this.user.getId(), this.sid);
             }
             this.user.setSid(this.sid);
             this.active = this.user.getV1();
             this.cid = this.user.getV2();
             terminateSession(this.user.getId());
             Session.sessions.put(this.sid, this);
             this.setLastActive();
             this.setLogicActive();
         }
     }
     
     public Session(final UserBean userBean, String oldSid) {
         this.attribute = new Hashtable();
         this.setting = null;
         this.setcorfight = true;
         this.version = 0;
         this.wide = 0;
         this.mem = 0;
         this.IMEI = null;
         if (userBean != null) {
             this.user = userBean;
             String sessionID_time;
             do {
                 sessionID_time = createSessionID_time();
                 this.sid = sessionID_time;
             } while (RoleDAO.getUserBean(sessionID_time) != null);
             oldSid = null;
             if ((oldSid = RoleDAO.getSidByUserId(this.user.getId())) == null) {
                 RoleDAO.insertSession(this.user.getId(), this.sid);
                 this.user.setSid(this.sid);
                 this.active = this.user.getV1();
                 this.cid = this.user.getV2();
                 terminateSession(this.user.getId());
                 Session.sessions.put(this.sid, this);
                 if (SanGuoUtil.IS_DEBUG) {
                     System.out.println("*********");
                 }
             }
             else {
                 int old_roleid = 0;
                 final Session oldSession = getSession(oldSid);
                 RoleDAO.updateSid(this.user.getId(), this.sid);
                 if (oldSession != null) {
                     oldSession.setSid(this.sid);
                     oldSession.getUserBean().setSid(this.sid);
                     if (oldSid != null) {
                         Session.sessions.remove(oldSid);
                     }
                     this.user.setSid(this.sid);
                     this.active = this.user.getV1();
                     this.cid = this.user.getV2();
                     Session.sessions.put(this.sid, this);
                     old_roleid = oldSession.getRoleid();
                     if (User.isFight(this.sid)) {
                         final FightBase fight = FightSessionManager.getBoutFight(User.getFightKey(this.sid));
                         if (fight == null || fight.isFigthboutOver()) {
                             FightSessionManager.clearPlayerKey(this.getRoleid());
                         }
                         else {
                             final Hashtable players = fight.getPlayers();
                             FightAtt player = null;
                             final Enumeration e = players.elements();
                             while (e.hasMoreElements()) {
                                 player = (FightAtt) e.nextElement();
                                 if (player != null && player.getSid() != null && player.getSid().equals(oldSid)) {
                                     player.setSid(this.sid);
                                 }
                             }
                         }
                     }
                     final SectPkUser user = SectFightManager.getSectPkUser(old_roleid);
                     if (user != null) {
                         try {
                             user.setSid(this.sid);
                         }
                         catch (Exception ex) {}
                     }
                     final ChiBiUser user2 = ChiBiFightManager.getChiBiPkUser(old_roleid);
                     if (user2 != null) {
                         try {
                             user2.setSid(this.sid);
                         }
                         catch (Exception ex2) {}
                     }
                 }
                 this.setLastActive();
                 this.setLogicActive();
             }
         }
     }
     
     public void setSid(final String sid) {
         this.sid = sid;
     }
     
     private static String createSessionID_time() {
         final String time = new StringBuilder(String.valueOf(System.currentTimeMillis())).toString().substring(3);
         return String.valueOf(createSessionID(22)) + time;
     }
     
     public UserSetting getUserSetting() {
         if (this.setting == null) {
             this.setting = RoleLogic.getUserSetting(this.roleid);
         }
         return this.setting;
     }
     
     public Session(final String sid) {
         this.attribute = new Hashtable();
         this.setting = null;
         this.setcorfight = true;
         this.version = 0;
         this.wide = 0;
         this.mem = 0;
         this.IMEI = null;
         this.user = RoleDAO.getUserBean(sid);
         if (this.user != null) {
             this.sid = sid;
             this.user.setSid(sid);
             this.cid = this.user.getV2();
             Session.sessions.put(sid, this);
             this.setLastActive();
             this.setLogicActive();
         }
     }
     
     public Session(final String sid, final UserBean user) {
         this.attribute = new Hashtable();
         this.setting = null;
         this.setcorfight = true;
         this.version = 0;
         this.wide = 0;
         this.mem = 0;
         this.IMEI = null;
         if (user != null) {
             user.setSid(this.sid = sid);
             this.user = user;
             this.active = user.getV1();
             this.cid = user.getV2();
             Session.sessions.put(sid, this);
             this.setLastActive();
             this.setLogicActive();
         }
     }
     
     public Object getAttribute(final String key) {
         return this.attribute.get(key);
     }
     
     public void setAttribute(final String key, final Object object) {
         this.attribute.put(key, object);
     }
     
     public Object removeAttribute(final String key) {
         return this.attribute.remove(key);
     }
     
     public Hashtable getAllAttribute() {
         return (Hashtable)this.attribute.clone();
     }
     
     public void setAllAttribute(final Hashtable aa) {
         this.attribute = aa;
     }
     
     public static Session getSessionBySid(final String sid) {
         Session session = null;
         if (sid != null && !sid.equals("null")) {
             if ((session = getSession(sid)) != null) {
                 session.setLastActive();
             }
             else {
                 session = getSessionById(sid);
             }
         }
         return session;
     }
     
     public static Session getSessionById(final String sid) {
         UserBean user = null;
         if (sid != null && sid.length() >= 8 && (user = RoleDAO.getUserBean(sid)) != null) {
             return new Session(sid, user);
         }
         return null;
     }
     
     private static String createSessionID(final int len) {
         final String charlist = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789-_";
         final Random rand = new Random();
         String str = new String();
         for (int i = 0; i < len; ++i) {
             str = String.valueOf(str) + charlist.charAt(rand.nextInt(charlist.length()));
         }
         return str;
     }
     
     public static Session getSession(final String sid) {
         Session rtn = null;
         if (sid == null) {
             System.out.println("SESSION DEBUG:Session.getSession failed. invalide input sid.");
             return null;
         }
         if (Session.sessions != null && Session.sessions.get(sid) != null) {
             rtn = (Session) Session.sessions.get(sid);
         }
         return rtn;
     }
     
     public static void stopSessions() {
         RoleLogic.updateALLUserOutline();
         final Enumeration e = Session.sessions.elements();
         while (e.hasMoreElements()) {
             ((Session) e.nextElement()).destory();
         }
     }
     
     public static Enumeration getSessions() {
         return Session.sessions.elements();
     }
     
     public synchronized void setLastActive() {
         this.lastActive = System.currentTimeMillis();
     }
     
     public synchronized void setLogicActive() {
         this.loginTime = System.currentTimeMillis();
     }
     
     public synchronized long getLastLogon() {
         return this.loginTime;
     }
     
     public synchronized long getLastActive() {
         return this.lastActive;
     }
     
     public static int getSessionCount() {
         return Session.sessions.size();
     }
     
     public static boolean isUserOnline(final int userid) {
         final Enumeration e = getSessions();
         while (e.hasMoreElements()) {
             final Session sess = (Session) e.nextElement();
             if (sess.getUserBean().getId() == userid) {
                 return true;
             }
         }
         return false;
     }
     
     public static Session getSession(final int roleid) {
         final Enumeration e = getSessions();
         while (e.hasMoreElements()) {
             final Session sess = (Session) e.nextElement();
             if (sess != null && sess.getRoleid() == roleid) {
                 return sess;
             }
         }
         return null;
     }
     
     public static boolean terminateSession(final int userid) {
         final Enumeration e = getSessions();
         while (e.hasMoreElements()) {
             final Session sess = (Session) e.nextElement();
             if (sess != null && sess.getUserBean().getId() == userid) {
                 sess.terminate();
                 return true;
             }
         }
         return false;
     }
     
     public static UserBean getSessionUserBean(final int userid) {
         final Enumeration e = getSessions();
         while (e.hasMoreElements()) {
             final Session sess = (Session) e.nextElement();
             if (sess != null && sess.getUserBean().getId() == userid) {
                 return sess.getUserBean();
             }
         }
         return null;
     }
     
     public String getSid() {
         return this.sid;
     }
     
     public int getUserId() {
         if (this.user != null) {
             return this.user.getId();
         }
         return 0;
     }
     
     public int getRoleid() {
         return this.roleid;
     }
     
     public String getIp() {
         return this.ip;
     }
     
     public int getCid() {
         return this.cid;
     }
     
     public boolean isTempPlayer() {
         return this.active == 2;
     }
     
     public UserBean getUserBean() {
         return this.user;
     }
     
     public void destory() {
         Session.sessions.remove(this.sid);
     }
     
     public void terminate() {
         User.clearRoleCacheUserOffLine(this);
         Session.sessions.remove(this.sid);
     }
     
     public void setRoleid(final int roleid) {
         this.roleid = roleid;
     }
     
     public void setIp(final String ip) {
         this.ip = ip;
     }
     
     public void setActive(final int active) {
         this.active = active;
     }
     
     public void setCid(final int cid) {
         this.cid = cid;
     }
     
     public static int getIpOnlineCount(final String ip) {
         int a = 0;
         if (ip != null) {
             final Enumeration e = getSessions();
             while (e.hasMoreElements()) {
                 final Session sess = (Session) e.nextElement();
                 if (sess != null && sess.getIp() != null && sess.getIp().trim().equals(ip)) {
                     ++a;
                 }
             }
         }
         return a;
     }
     
     public UserRole getUserRole() {
         final UserManager cache = (UserManager)this.getAttribute(SanGuoUtil.USER_MANAGER);
         if (cache != null) {
             return cache.getUserRole();
         }
         return null;
     }
     
     public long getFight_time() {
         return this.fight_time;
     }
     
     public void setFight_time(final long fightTime) {
         this.fight_time = fightTime;
     }
     
     public long getPick_time() {
         return this.pick_time;
     }
     
     public void setPick_time(final long pickTime) {
         this.pick_time = pickTime;
     }
     
     public int getVersion() {
         return this.version;
     }
     
     public void setVersion(final int version) {
         this.version = version;
     }
     
     public int getWide() {
         return this.wide;
     }
     
     public void setWide(final int wide) {
         this.wide = wide;
     }
     
     public String getIMEI() {
         return this.IMEI;
     }
     
     public void setIMEI(final String iMEI) {
         this.IMEI = iMEI;
     }
 }
