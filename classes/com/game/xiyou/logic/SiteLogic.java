 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.ArmingMaterial;
 import com.game.xiyou.bean.BatchDownload;
 import com.game.xiyou.bean.Commentary;
 import com.game.xiyou.bean.DropBean;
 import com.game.xiyou.bean.ForgeArming;
 import com.game.xiyou.bean.HorseBean;
 import com.game.xiyou.bean.LushuBean;
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.RoleLastLog;
 import com.game.xiyou.bean.SiteArea;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.SiteGoodsCon;
 import com.game.xiyou.bean.SiteSkill;
 import com.game.xiyou.bean.SiteUserInfo;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.ForgingDAO;
 import com.game.xiyou.db.GoodsDAO;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.db.SchoolDAO;
 import com.game.xiyou.db.TitleDAO;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.PermanentCache;
 import java.util.ArrayList;
 import java.util.Collection;
 import java.util.Collections;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class SiteLogic
 {
   private static Random rd = new Random();
 
   public static String[] SITE_FORWARD = { "", "new", "scene", "scene", "scene", "new", "city", "road", "treasure", "fb_scene" };
 
   public static Hashtable<Integer, ArrayList<SiteUserInfo>> showSiteUserList = new Hashtable();
 
   public static Hashtable<Integer, ArrayList<Integer>> siteuser = new Hashtable();
 
   public static Hashtable<Integer, SiteUserInfo> userSiteInfo = new Hashtable();
 
   public static Hashtable<Integer, Integer> userwhere = new Hashtable();
 
   public static int[] HEAD_MENU_INDEX = { 0, 1, 2, 3, 4, 5, 6, 7, 8, 9 };
   public static String[] HEAD_MENU_SHORTNAME = { "", "状", "物", "榜", "任", "将", "友", "邮", "宝", "派" };
   public static String[] HEAD_MENU_NAME = { "", "状态", "物品", "排行榜", "任务", "副将", "好友", "邮包", "商城", "教派" };
   public static String[] HEAD_MENU_URL = { "", "/user_status.jsp", "/item/myphysic.jsp", "/xiyou_rate.jsp", "/user_mission.jsp", "/cortege/user_cortege.jsp", "/friend/onlinefriend.jsp", 
     "/mail2/index.jsp", "/treasure/goods.jsp", "/religion/religion_top.jsp" };
 
   public static Enumeration getSiteUser()
   {
     return siteuser.elements();
   }
   public static void removeUserWhere(int roleid) {
     userwhere.remove(Integer.valueOf(roleid));
   }
 
   public static SiteBean getSiteInfo(int siteid)
   {
     SiteBean bean = null;
     String key = "getSiteInfo|" + siteid;
     if ((bean = (SiteBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = SanGuoDAO.getSiteInfo(siteid);
       if (bean == null) {
         bean = new SiteBean();
       }
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     if ((bean != null) && (bean.getId() == 0)) {
       return null;
     }
     return bean;
   }
 
   public static void checkSiteUser(String sid, int roleid, int siteid)
   {
     try
     {
       if (((ArrayList)showSiteUserList.get(Integer.valueOf(roleid))).size() < getSiteMaxCount(sid, siteid)) {
         ArrayList list = new ArrayList((Collection)showSiteUserList.get(Integer.valueOf(roleid)));
         ArrayList now_list = getUserSameScenePlayer(sid, roleid, siteid);
         now_list.removeAll(list);
         for (Integer newRoleId : now_list)
           addShowSiteUserInfo(roleid, newRoleId.intValue());
       }
     }
     catch (Exception localException)
     {
     }
   }
 
   public static void updateSiteUserXyState(int roleid, int x, int y, int state)
   {
     SiteUserInfo user = (SiteUserInfo)userSiteInfo.get(Integer.valueOf(roleid));
     if (user == null) {
       user = new SiteUserInfo();
       userSiteInfo.put(Integer.valueOf(roleid), user);
     }
     user.setX(x);
     user.setY(y);
     user.setState(state);
   }
 
   public static void updateSiteUserInfo(int roleid, String name, int lvl, int sex, int roletype, int x, int y, int state, int header, int regID, String jiaopaiName, String titleName, String PeiOuName, String XingGe, String Master, int titleType, int pk_flag, int discipleNum, int arm_id, int modeid, int zuoqi)
   {
     SiteUserInfo user = (SiteUserInfo)userSiteInfo.get(Integer.valueOf(roleid));
     if (user == null) {
       user = new SiteUserInfo();
       user.setLastActionTime(System.currentTimeMillis());
       userSiteInfo.put(Integer.valueOf(roleid), user);
     }
     user.setRoleid(roleid);
     user.setName(name);
     user.setLvl(lvl);
     user.setSex(sex);
     user.setRoletype(roletype);
     user.setX(x);
     user.setY(y);
     user.setState(state);
     user.setHeader(header);
     user.setRegID(regID);
     user.setJiaoPaiName(jiaopaiName);
     user.setTitleName(titleName);
     user.setPeiOuName(PeiOuName);
     user.setXingGe(XingGe);
     user.setMastername(Master);
     user.setTitleType(titleType);
     user.setPk_flag(pk_flag);
     user.setDiscipleNum(discipleNum);
     user.setArm_id(arm_id);
     user.setModeid(modeid);
     user.setZuoqi(zuoqi);
   }
 
   public static int getSiteLevel(int siteid)
   {
     SiteBean bean = null;
     String key = "getSiteLevel|" + siteid;
     if ((bean = (SiteBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = SanGuoDAO.getSiteLevel(siteid);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
 
     if (bean == null) {
       return 1;
     }
 
     return bean.getLevel();
   }
 
   public static ArrayList<SiteBean> getSiteListByArea(int area_id)
   {
     ArrayList list = null;
     String key = "getSiteListByArea|" + area_id;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = TitleDAO.getSiteListByArea(area_id);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static SiteArea getSiteArea(int areaid)
   {
     SiteArea bean = null;
     String key = "getSiteArea|" + areaid;
     if ((bean = (SiteArea)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = SanGuoDAO.getSiteArea(areaid);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static SiteBean curSiteEast(String sid)
   {
     SiteBean site = User.getUserCurSite(sid);
     if (site != null) {
       return getSiteInfo(site.getEast());
     }
     return null;
   }
 
   public static SiteBean curSiteWest(String sid)
   {
     SiteBean site = User.getUserCurSite(sid);
     if (site != null) {
       return getSiteInfo(site.getWest());
     }
     return null;
   }
 
   public static void routeEnterSiteUser(String sid, int roleid, int siteid)
   {
     try
     {
       ArrayList list = (ArrayList)siteuser.get(Integer.valueOf(siteid));
       if (list != null)
         for (Integer userid : list)
           if (userid.intValue() != roleid)
             try {
               Session s = Session.getSession(userid.intValue());
               if ((s != null) && (((ArrayList)showSiteUserList.get(userid)).size() < getSiteMaxCount(s.getSid(), siteid)))
                 addShowSiteUserInfo(userid.intValue(), roleid);
             }
             catch (Exception localException)
             {
             }
     }
     catch (Exception localException1)
     {
     }
   }
 
   public static void routeExitSiteUser(int roleid, int siteid)
   {
     try
     {
       ArrayList userlist = (ArrayList)siteuser.get(Integer.valueOf(siteid));
       if (userlist != null)
         for (Integer userid : userlist)
           if (userid.intValue() != roleid) {
             ArrayList a = (ArrayList)showSiteUserList.get(userid);
             if (a != null)
               for (int i = 0; i < a.size(); i++) {
                 SiteUserInfo user = (SiteUserInfo)a.get(i);
                 if (user.getRoleid() == roleid) {
                   a.remove(i);
                   break;
                 }
               }
           }
     }
     catch (Exception localException)
     {
     }
   }
 
   public static void clearSiteUserShowList(int roleid)
   {
     showSiteUserList.remove(Integer.valueOf(roleid));
   }
 
   public static SiteBean curSiteNorth(String sid)
   {
     SiteBean site = User.getUserCurSite(sid);
     if (site != null) {
       return getSiteInfo(site.getNorth());
     }
     return null;
   }
 
   public static SiteBean curSiteSouth(String sid)
   {
     SiteBean site = User.getUserCurSite(sid);
     if (site != null) {
       return getSiteInfo(site.getSouth());
     }
     return null;
   }
 
   public static DropBean getSiteDrop(int site_id, int user_id, String sid, int npcid, int npclvl) {
     DropBean drop = GoodsDAO.getSiteDrop(site_id, user_id, sid, npcid, npclvl);
     return drop;
   }
 
   public static void setSiteUser(int oldsite, int newsite, int roleid, String name, int lvl, int sex, int roletype)
   {
     ArrayList user = null;
     if ((user = (ArrayList)siteuser.get(Integer.valueOf(newsite))) == null) {
       user = new ArrayList();
       siteuser.put(Integer.valueOf(newsite), user);
     }
 
     user.remove(Integer.valueOf(roleid));
     user.add(Integer.valueOf(roleid));
     userwhere.put(Integer.valueOf(roleid), Integer.valueOf(newsite));
 
     ArrayList oldSiteUser = (ArrayList)siteuser.get(Integer.valueOf(oldsite));
 
     if (oldSiteUser != null)
     {
       if (oldsite != newsite)
       {
         oldSiteUser.remove(Integer.valueOf(roleid));
       }
     }
   }
 
   public static void addShowSiteUserInfo(int userid, int adduserid)
   {
     try
     {
       ArrayList userinfo = (ArrayList)showSiteUserList.get(Integer.valueOf(userid));
       if (userinfo == null) {
         userinfo = new ArrayList();
         showSiteUserList.put(Integer.valueOf(userid), userinfo);
       }
       if ((userinfo != null) && (userinfo.size() > 1)) {
         for (SiteUserInfo bean : userinfo) {
           if (bean.getRoleid() == adduserid) {
             return;
           }
         }
       }
       SiteUserInfo bean = (SiteUserInfo)userSiteInfo.get(Integer.valueOf(adduserid));
 
       if (bean != null) {
         SiteUserInfo a = new SiteUserInfo();
         a.setX(bean.getX());
         a.setY(bean.getY());
         a.setHeader(bean.getHeader());
         a.setLastActionTime(bean.getLastActionTime());
         a.setLvl(bean.getLvl());
         a.setName(bean.getName());
         a.setRoleid(bean.getRoleid());
         a.setRoletype(bean.getRoletype());
         a.setSex(bean.getSex());
         a.setState(bean.getState());
         a.setCortegeChanged(bean.getCortegeChanged());
         a.setMymode(bean.getMymode());
         a.setHeader(bean.getHeader());
         a.setRegID(bean.getRegID());
         a.setJiaoPaiName(bean.getJiaoPaiName());
         a.setTitleName(bean.getTitleName());
         a.setPeiOuName(bean.getPeiOuName());
         a.setXingGe(bean.getXingGe());
         a.setHeaderpic(bean.getHeaderpic());
         a.setTitleType(bean.getTitleType());
         a.setPk_flag(bean.getPk_flag());
         a.setDiscipleNum(bean.getDiscipleNum());
         a.setArm_id(bean.getArm_id());
         a.setModeid(bean.getModeid());
         a.setZuoqi(bean.getZuoqi());
         userinfo.add(a);
       }
     }
     catch (Exception localException)
     {
     }
   }
 
   public static void removeShowSiteUserInfo(int userid, int removeuserid) {
     ArrayList userinfo = (ArrayList)showSiteUserList.get(Integer.valueOf(userid));
     if (userinfo != null)
       for (int i = 0; i < userinfo.size(); i++) {
         SiteUserInfo bean = (SiteUserInfo)userinfo.get(i);
         if (bean.getRoleid() == removeuserid) {
           userinfo.remove(i);
           break;
         }
       }
   }
 
   public static void userOfflineClear(int roleid)
   {
     userwhere.remove(Integer.valueOf(roleid));
     showSiteUserList.remove(Integer.valueOf(roleid));
     userSiteInfo.remove(Integer.valueOf(roleid));
 
     for (Enumeration e = siteuser.keys(); e.hasMoreElements(); ) {
       Integer siteid = (Integer)e.nextElement();
       ArrayList list = (ArrayList)siteuser.get(siteid);
       list.remove(Integer.valueOf(roleid));
 
       routeExitSiteUser(roleid, siteid.intValue());
     }
   }
 
   public static void setUserCurSite(String sid, int site)
   {
     setUserCurSite(sid, site, 0);
   }
 
   public static void setUserCurSite(String sid, int site, int type) {
     Session ses = Session.getSession(sid);
     if (ses != null) {
       UserManager cache = User.getUserManagerCache(sid);
       if ((cache != null) && (cache.getUserRole() != null)) {
         if (site <= 0) {
           RoleLastLog sitelog = SanGuoDAO.getRoleLastLogs(ses.getRoleid());
           if (sitelog != null) {
             if (sitelog.getFromside() != 0)
               site = sitelog.getFromside();
             else
               site = User.getUserHomePlace(sid);
           }
           else {
             site = User.getUserHomePlace(sid);
           }
         }
         SiteBean sb = getSiteInfo(site);
         if (sb == null) {
           sb = getSiteInfo(30);
         }
 
         if (!sb.existBank()) {
           SpyLogic.checkUserLC(ses.getRoleid());
         }
 
         if (type != 0) {
           SiteBean csb = getSiteInfo(User.getUserHomePlace(sid));
 
           if ((csb != null) && (sb != null))
           {
             insertRoleStepSiteLog(ses.getRoleid(), cache.getSiteid(), site, type);
             cache.getUserRole().getHeader();
             setSiteUser(cache.getSiteid(), site, cache.getRoleId(), User.getRoleTitleName(sid), cache.getUserRole().getLvl(), User.getSex(sid), User.getRoleType(sid));
             cache.setSiteid(site);
           }
         }
         else {
           insertRoleStepSiteLog(ses.getRoleid(), cache.getSiteid(), site, type);
           setSiteUser(cache.getSiteid(), site, cache.getRoleId(), User.getRoleTitleName(sid), cache.getUserRole().getLvl(), User.getSex(sid), User.getRoleType(sid));
           cache.setSiteid(site);
         }
         String reName = ""; String xingGe = ""; String peiOuName = ""; String mastername = "";
         int regID = 0;
         MyReligion_Bean rb = ReligionLogic.getUserReligion(cache.getRoleId());
         if (rb != null) {
           reName = rb.getName();
           regID = rb.getId();
         }
         ArrayList list = CommentaryLogic.getCommentaries(cache.getRoleId());
         if ((list != null) && (list.size() > 0)) {
           xingGe = ((Commentary)list.get(0)).getCommentary();
         }
         if (User.getRoleSpouse(sid) > 0) {
           peiOuName = TempLogic.getUserName(User.getRoleSpouse(sid));
         }
         if (SchoolLogic.getUserTeacher(cache.getRoleId()) > 0) {
           mastername = TempLogic.getUserName(SchoolLogic.getUserTeacher(cache.getRoleId()));
         }
         HorseBean rideHorse = HorseLogic.getMyRideHorse(ses.getRoleid());
         int horse = 0;
         if (rideHorse != null) {
           horse = Integer.valueOf(rideHorse.getImg()).intValue();
         }
         updateSiteUserInfo(cache.getRoleId(), cache.getUserRole().getName(), cache.getUserRole().getLvl(), User.getSex(sid), User.getRoleType(sid), User.getX(sid), User.getY(sid), 0, cache.getUserRole().getHeader(), 
           regID, reName, User.getRoleTitleName(sid), peiOuName, xingGe, mastername, User.getRoleTitle(sid), User.getPkFlag(sid), SchoolDAO.getUserTD_Count(cache.getRoleId()), User.getArm_id(sid), User.getModeid(sid), horse);
       }
     }
   }
 
   public static ArrayList<String[]> getSiteUser(int roleid, int begin, int length)
   {
     ArrayList user = (ArrayList)showSiteUserList.get(Integer.valueOf(roleid));
     ArrayList list = new ArrayList();
     if (user == null) {
       user = new ArrayList();
     }
     if (user != null) {
       int i = 0;
       for (int k = 0; k < user.size() + 1; k++) {
         SiteUserInfo userinfo = null;
         if (k == 0)
           userinfo = (SiteUserInfo)userSiteInfo.get(Integer.valueOf(roleid));
         else {
           userinfo = (SiteUserInfo)userSiteInfo.get(Integer.valueOf(((SiteUserInfo)user.get(k - 1)).getRoleid()));
         }
         String[] str = new String[15];
         if (userinfo != null) {
           str[0] = String.valueOf(userinfo.getRoleid());
           str[1] = userinfo.getName();
           str[2] = String.valueOf(userinfo.getLvl());
           str[3] = String.valueOf(userinfo.getSex());
           str[4] = String.valueOf(userinfo.getRoletype());
           str[5] = String.valueOf(userinfo.getState());
           str[6] = String.valueOf(userinfo.getX());
           str[7] = String.valueOf(userinfo.getY());
           str[8] = userinfo.getTitleName();
           str[9] = String.valueOf(userinfo.getTitleType());
           str[10] = String.valueOf(userinfo.getPk_flag());
           str[11] = String.valueOf(userinfo.getHeader());
           str[12] = String.valueOf(userinfo.getCortegeChanged());
           str[13] = userinfo.getMastername();
           str[14] = String.valueOf(userinfo.getDiscipleNum());
           list.add(str);
           if (i >= begin * length + length) {
             break;
           }
         }
       }
     }
     return list;
   }
 
   public static ArrayList<String[]> getSiteUser2(int roleid, int siteid, int begin, int length)
   {
     ArrayList user = (ArrayList)siteuser.get(Integer.valueOf(siteid));
     ArrayList list = new ArrayList();
     if (user == null) {
       user = new ArrayList();
     }
     if (user != null) {
       int i = 0;
       for (int k = 0; k < user.size(); k++) {
         SiteUserInfo userinfo = null;
         if (k == 0)
           userinfo = (SiteUserInfo)userSiteInfo.get(Integer.valueOf(roleid));
         else {
           userinfo = (SiteUserInfo)userSiteInfo.get(user.get(k));
         }
 
         String[] str = new String[15];
         str[0] = String.valueOf(userinfo.getRoleid());
         str[1] = userinfo.getName();
         str[2] = String.valueOf(userinfo.getLvl());
         str[3] = String.valueOf(userinfo.getSex());
         str[4] = String.valueOf(userinfo.getRoletype());
         str[5] = String.valueOf(userinfo.getState());
         str[6] = String.valueOf(userinfo.getX());
         str[7] = String.valueOf(userinfo.getY());
         str[8] = userinfo.getTitleName();
         str[9] = String.valueOf(userinfo.getTitleType());
         str[10] = String.valueOf(userinfo.getPk_flag());
         str[11] = String.valueOf(userinfo.getHeader());
         str[12] = String.valueOf(userinfo.getCortegeChanged());
         str[13] = userinfo.getMastername();
         str[14] = String.valueOf(userinfo.getDiscipleNum());
 
         list.add(str);
         if (i >= begin * length + length) {
           break;
         }
       }
     }
     return list;
   }
 
   public static ArrayList<SiteUserInfo> resetSiteUserShowList(String sid, int roleid, int siteid)
   {
     showSiteUserList.remove(Integer.valueOf(roleid));
 
     ArrayList list = getUserSameScenePlayer(sid, roleid, siteid);
     ArrayList siteinfo = new ArrayList();
     for (int i = 0; i < list.size(); i++) {
       int id = ((Integer)list.get(i)).intValue();
       if (id != roleid) {
         addShowSiteUserInfo(roleid, id);
       }
     }
     siteinfo = (ArrayList)showSiteUserList.get(Integer.valueOf(roleid));
     return siteinfo;
   }
 
   public static ArrayList<Integer> getUserSameScenePlayer(String sid, int roleid, int siteid)
   {
     return getSiteUserList(sid, roleid, siteid, getSiteMaxCount(sid, siteid));
   }
 
   public static int getSiteMaxCount(String sid, int siteid)
   {
     int count = 20;
     if ((siteid == 2) || (siteid == 4) || (siteid == 7) || (siteid == 8) || (siteid == 3))
       count = 5;
     else if (siteid == 1) {
       count = 0;
     }
     int a = User.getSceneShowNum(sid);
     if (count > a) {
       count = a;
     }
     return count;
   }
 
   public static ArrayList<Integer> getSiteUserList(String sid, int roleid, int siteid, int count)
   {
     ArrayList list = new ArrayList();
     try {
       if (count > 0) {
         ArrayList user = new ArrayList((Collection)siteuser.get(Integer.valueOf(siteid)));
 
         if (user == null) {
           return list;
         }
 
         for (int i = 0; i < user.size(); i++) {
           if ((user.get(i) != null) && (
             (SchoolLogic.getUserTeacher(((Integer)user.get(i)).intValue()) == roleid) || (SchoolLogic.getUserTeacher(roleid) == ((Integer)user.get(i)).intValue()))) {
             list.add((Integer)user.get(i));
             user.remove(i);
             i--;
             count--; if (count <= 0)
             {
               break;
             }
           }
         }
         if ((count > 0) && (user.size() > 0))
         {
           for (int i = 0; i < user.size(); i++) {
             if ((user.get(i) != null) && 
               (SanGuoLogic.isMyFriend(roleid, ((Integer)user.get(i)).intValue()))) {
               list.add((Integer)user.get(i));
               user.remove(i);
               i--;
               count--; if (count <= 0)
               {
                 break;
               }
             }
           }
         }
         if ((count > 0) && (user.size() > 0))
         {
           for (int i = 0; i < user.size(); i++) {
             if ((user.get(i) != null) && 
               (SanGuoLogic.isMyEnmity(roleid, ((Integer)user.get(i)).intValue()))) {
               list.add((Integer)user.get(i));
               user.remove(i);
               i--;
               count--; if (count <= 0)
               {
                 break;
               }
             }
           }
         }
         if ((count > 0) && (user.size() > 0))
         {
           Collections.sort(user, new SiteLogic.1());
 
           for (Integer id : user)
             if (id.intValue() != roleid) {
               list.add(id);
               count--; if (count <= 0)
                 break;
             }
         }
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     return list;
   }
 
   public static SiteBean getUserWhere(int userid)
   {
     int site = 0;
     try {
       site = ((Integer)userwhere.get(Integer.valueOf(userid))).intValue();
       if (site == 0)
         return null;
     }
     catch (NullPointerException e) {
       return null;
     }
     return getSiteInfo(site);
   }
 
   public static int getSiteUserCount(int site) {
     ArrayList user = null;
     if ((user = (ArrayList)siteuser.get(Integer.valueOf(site))) != null) {
       return user.size();
     }
     return 0;
   }
 
   public static boolean insertRoleStepSiteLog(int role_id, int from_site, int to_site, int type) {
     return true;
   }
 
   public static ArrayList<SiteGoodsCon> getSiteGoodsCon(int site) {
     ArrayList list = null;
     String key = "getSiteGoodsCon|" + site;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = SanGuoDAO.getSiteGoodsCon(site);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<SiteSkill> getSiteSkill(int site, int typeid, int begin, int length) {
     ArrayList list = null;
     String key = "SGgetSiteSkill|" + site + "|" + typeid + "|" + begin;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = SanGuoDAO.getSiteSkill(site, typeid, begin, length);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static SiteSkill getSiteSkillInfo(int site, int skillid) {
     SiteSkill bean = null;
     String key = "getSiteSkillInfo|" + site + "|" + skillid;
     if ((bean = (SiteSkill)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = SanGuoDAO.getSiteSkillInfo(site, skillid);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static ArrayList<SiteBean> getSiteConectBySiteid(int siteid) {
     ArrayList list = null;
     String key = "getSiteConectBySiteid|" + siteid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = TitleDAO.getSiteConectBySiteid(siteid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<ForgeArming> getSiteForgeArmingList(int siteid, int armingtype)
   {
     ArrayList list = null;
     String key = "SGgetSiteForgeArmingList|" + siteid + "|" + armingtype;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = ForgingDAO.getSiteForgeArmingList(siteid, armingtype);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<ArmingMaterial> getArmingMaterial(int armingid) {
     ArrayList list = null;
     String key = "SGgetArmingMaterial|" + armingid;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = ForgingDAO.getArmingMaterial(armingid);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ForgeArming getSiteForgeArming(int siteid, int armingid) {
     ForgeArming bean = null;
     String key = "SGgetSiteForgeArming|" + siteid + "|" + armingid;
     if ((bean = (ForgeArming)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = ForgingDAO.getSiteForgeArming(siteid, armingid);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static String enterSiteCon(String sid, SiteBean cursite, SiteBean nextsite) {
     String message = null;
     Session ses = Session.getSessionBySid(sid);
 
     return message;
   }
 
   public static LushuBean getUserLushu(int roleid)
   {
     LushuBean bean = null;
     String key = "getUserLushu|" + roleid;
     if ((bean = (LushuBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = SanGuoDAO.getUserLushu(roleid);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static void updateUserLushuSite(int roleid, int id, int siteid, int x, int y) {
     SanGuoDAO.updateUserLushuSite(roleid, id, siteid, x, y);
     PermanentCache.getInstance().terminateCacheObject("getUserLushu|" + roleid);
   }
 
   public static BatchDownload getBatchDownloadInfo(int siteid) {
     BatchDownload bean = null;
     String key = "getBatchDownloadInfo|" + siteid;
     if ((bean = (BatchDownload)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = SanGuoDAO.getBatchDownloadInfo(siteid);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static BatchDownload getBatchDownloadInfoForFightType(int siteid) {
     BatchDownload bean = null;
     String key = "getBatchDownloadInfo|" + siteid;
     if ((bean = (BatchDownload)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = SanGuoDAO.getBatchDownloadInfoForFightType(siteid);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.SiteLogic
 * JD-Core Version:    0.6.2
 */