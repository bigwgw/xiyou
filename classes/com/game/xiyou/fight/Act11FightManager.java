 package com.game.xiyou.fight;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.DuelBean;
 import com.game.xiyou.bean.SectPkUser;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.Act11DAO;
 import com.game.xiyou.logic.User;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.Hashtable;
 
 public class Act11FightManager
 {
   private static Hashtable onlineSession = new Hashtable();
   public static long beginTime;
   public static int duelId;
   public static int lastTime = 60;
   public static final int WAIT = 0;
   public static final int FIGHTING = 1;
   private static Object lock = new Object();
   private static boolean sendMessage;
   public static boolean over;
 
   public static void init()
   {
     duelId = 0;
     beginTime = 0L;
     DuelBean bean = Act11DAO.getDuelTime();
     if (bean != null) {
       duelId = bean.getId();
       beginTime = bean.getBegin().getTime();
     }
     onlineSession.clear();
     sendMessage = false;
     over = false;
   }
 
   public static void setSendMessage(boolean b) {
     sendMessage = b;
   }
 
   public static boolean isSendMessage() {
     return sendMessage;
   }
 
   public static boolean isFightEnd()
   {
     return System.currentTimeMillis() > beginTime + lastTime * 60 * 1000;
   }
 
   public static Enumeration getOnlineSessions() {
     return onlineSession.elements();
   }
 
   public static boolean isUpdateTime() {
     return beginTime == 0L;
   }
 
   public static void terminateOnline(int key) {
     onlineSession.remove(Integer.valueOf(key));
   }
 
   public static void setDuelId(int v) {
     duelId = v;
   }
 
   public static int getDuelId() {
     return duelId;
   }
 
   public static String getFightStartLeavingTime() {
     return SanGuoUtil.getLeavingTime(Util.formatTime(beginTime, "yyyy-MM-dd HH:mm:ss"));
   }
 
   public static boolean isWaitTime() {
     return !isOpen();
   }
 
   public static void setBeginTime(long bTime) {
     beginTime = bTime;
   }
 
   public static boolean isOpen() {
     return (beginTime != 0L) && (System.currentTimeMillis() > beginTime);
   }
 
   public static boolean isAllowEnter() {
     if (System.currentTimeMillis() > beginTime + 1800000L) {
       return false;
     }
     return true;
   }
 
   public static int waitFight(String sid) {
     UserManager cache = User.getUserManagerCache(sid);
     SectPkUser user = null;
     if (isOpen()) {
       if (cache != null) {
         if (onlineSession.containsKey(Integer.valueOf(cache.getRoleId()))) {
           user = (SectPkUser)onlineSession.get(Integer.valueOf(cache.getRoleId()));
         }
         if (user != null) {
           user.setLastonlinetime(System.currentTimeMillis());
         }
         else if (isAllowEnter()) {
           if (User.getHp(sid) > 0) {
             if (User.getLvl(sid) >= 50) {
               if (Act11DAO.getUserDuelFailCount(cache.getRoleId(), duelId) < 3) {
                 user = new SectPkUser();
                 user.setSid(sid);
                 user.setId(cache.getRoleId());
                 user.setGrade(cache.getLvl());
                 user.setName(cache.getName());
                 user.setRoletype(cache.getUserRole().getRoletype());
                 int lvl = 0;
                 if (user.getGrade() < 60)
                   lvl = 1;
                 else if (user.getGrade() < 70)
                   lvl = 2;
                 else if (user.getGrade() < 80)
                   lvl = 3;
                 else if (user.getGrade() < 90)
                   lvl = 4;
                 else {
                   lvl = 5;
                 }
                 user.setAct11_lvl(lvl);
                 addUser(user);
               } else {
                 return 7;
               }
             }
             else return 1;
           }
           else
             return 3;
         }
         else {
           return 9;
         }
 
         return user.isFight() ? 6 : 2;
       }
       return 4;
     }
 
     return 5;
   }
 
   public static boolean fightAct(int myid, int playerid)
   {
     synchronized (lock) {
       if (isOpen()) {
         SectPkUser myPkUser = getSectPkUser(myid);
         SectPkUser fightPkUser = getSectPkUser(playerid);
         if ((myPkUser != null) && (fightPkUser != null) && 
           (fightPkUser.getAct11_lvl() == myPkUser.getAct11_lvl()) && 
           (myid != playerid) && (!myPkUser.isFight()) && (!fightPkUser.isFight())) {
           PlayerPk fight = FightLogic.initPlayerAct11PK(myPkUser.getSid(), fightPkUser.getSid());
           if (fight != null) {
             myPkUser.setFight(true);
             myPkUser.setFightuserName(fightPkUser.getName());
             myPkUser.setFightuserId(fightPkUser.getId());
             fightPkUser.setFight(true);
             fightPkUser.setFightuserName(myPkUser.getName());
             fightPkUser.setFightuserId(myPkUser.getId());
             return true;
           }
         }
 
       }
 
       return false;
     }
   }
 
   public static SectPkUser getSectPkUser(int roleid) {
     if (onlineSession.containsKey(Integer.valueOf(roleid))) {
       return (SectPkUser)onlineSession.get(Integer.valueOf(roleid));
     }
     return null;
   }
 
   public static ArrayList<SectPkUser> getWaitPlayer(int lvl) {
     ArrayList list = new ArrayList();
     Enumeration e = getOnlineSessions();
     if (e != null) {
       while (e.hasMoreElements()) {
         SectPkUser user = (SectPkUser)e.nextElement();
         if (lvl < 60)
           lvl = 1;
         else if (lvl < 70)
           lvl = 2;
         else if (lvl < 80)
           lvl = 3;
         else if (lvl < 90)
           lvl = 4;
         else {
           lvl = 5;
         }
         if ((user != null) && (!user.isFight()) && (user.getAct11_lvl() == lvl)) {
           list.add(user);
         }
       }
     }
     return list;
   }
 
   public static void changeState() {
     if ((DuelFightManager.isFightEnd()) && (beginTime != 0L))
     {
       over = true;
     }
   }
 
   public static ArrayList<SectPkUser> getOnlinePlayerByLvl(int lvl) {
     ArrayList list = new ArrayList();
     Enumeration e = getOnlineSessions();
     if (e != null) {
       while (e.hasMoreElements()) {
         SectPkUser user = (SectPkUser)e.nextElement();
         if ((user != null) && (user.getAct11_lvl() == lvl)) {
           list.add(user);
         }
       }
     }
     return list;
   }
 
   public static ArrayList<SectPkUser> getFightingPlayer() {
     ArrayList list = new ArrayList();
     Enumeration e = getOnlineSessions();
     if (e != null) {
       while (e.hasMoreElements()) {
         SectPkUser user = (SectPkUser)e.nextElement();
         if ((user != null) && (user.isFight())) {
           list.add(user);
         }
       }
     }
     return list;
   }
 
   public static void addUser(SectPkUser user) {
     if (user != null) {
       user.setLastonlinetime(System.currentTimeMillis());
       onlineSession.put(Integer.valueOf(user.getId()), user);
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.Act11FightManager
 * JD-Core Version:    0.6.2
 */