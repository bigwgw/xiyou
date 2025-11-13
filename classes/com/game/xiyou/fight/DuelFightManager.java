 package com.game.xiyou.fight;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.SectPkUser;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.User;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.Hashtable;
 
 public class DuelFightManager
 {
   private static Hashtable onlineSession = new Hashtable();
   public static long beginTime;
   public static int duelId;
   public static int lastTime = 60;
   public static final int WAIT = 0;
   public static final int FIGHTING = 1;
   private static Object lock = new Object();
   private static boolean sendMessage;
 
   public static void init()
   {
     duelId = 0;
     beginTime = 0L;
     onlineSession.clear();
     sendMessage = false;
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
     return System.currentTimeMillis() > beginTime;
   }
 
   public static int waitFight(String sid)
   {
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
         else if (User.getHp(sid) > 0) {
           if (User.getLvl(sid) >= 20) {
             if (SanGuoLogic.getUserDuelFailCount(cache.getRoleId(), duelId) < 5) {
               if (SanGuoLogic.getUserDuelWinCount(cache.getRoleId(), duelId) < 10) {
                 user = new SectPkUser();
                 user.setSid(sid);
                 user.setId(cache.getRoleId());
                 user.setGrade(cache.getLvl());
                 user.setName(cache.getName());
                 user.setRoletype(cache.getUserRole().getRoletype());
                 user.setWinexp(getWinWxp(cache.getLvl()));
                 addUser(user);
               } else {
                 return 9;
               }
             }
             else return 7;
           }
           else
             return 1;
         }
         else {
           return 3;
         }
       }
       else
       {
         return 4;
       }
     }
     else return 5;
 
     return 0;
   }
 
   public static int fightAct(int myid, int playerid)
   {
     synchronized (lock) {
       if (isOpen()) {
         SectPkUser myPkUser = getSectPkUser(myid);
         SectPkUser fightPkUser = getSectPkUser(playerid);
         if ((myPkUser != null) && (fightPkUser != null) && (myid != playerid) && (!myPkUser.isFight()) && (!fightPkUser.isFight())) {
           if (myPkUser.allowPk()) {
             if (fightPkUser.allowPk()) {
               SiteBean mysite = SiteLogic.getUserWhere(myPkUser.getId());
               SiteBean fightsite = SiteLogic.getUserWhere(fightPkUser.getId());
               if ((mysite != null) && (fightsite != null)) {
                 if ((mysite.getId() == 87) && (fightsite.getId() == 87)) {
                   PlayerPk fight = FightLogic.initPlayerDuelPK(myPkUser.getSid(), fightPkUser.getSid());
                   if (fight != null) {
                     myPkUser.setFight(true);
                     myPkUser.setFightuserName(fightPkUser.getName());
                     myPkUser.setFightuserId(fightPkUser.getId());
                     fightPkUser.setFight(true);
                     fightPkUser.setFightuserName(myPkUser.getName());
                     fightPkUser.setFightuserId(myPkUser.getId());
                     return 1;
                   }
                 } else {
                   return -8;
                 }
               }
               else return -7; 
             }
             else
             {
               return -1;
             }
           }
           else return -2; 
         }
         else
         {
           if (myPkUser == null) {
             return -3;
           }
           if (fightPkUser == null) {
             return -4;
           }
           if (myPkUser.isFight()) {
             return -5;
           }
           if (fightPkUser.isFight()) {
             return -6;
           }
         }
       }
       return 0;
     }
   }
 
   public static SectPkUser getSectPkUser(int roleid) {
     if (onlineSession.containsKey(Integer.valueOf(roleid))) {
       return (SectPkUser)onlineSession.get(Integer.valueOf(roleid));
     }
     return null;
   }
 
   public static ArrayList<SectPkUser> getWaitPlayer(int mylvl) {
     ArrayList list = new ArrayList();
     Enumeration e = getOnlineSessions();
     if (e != null) {
       while (e.hasMoreElements()) {
         SectPkUser user = (SectPkUser)e.nextElement();
         if ((user != null) && (!user.isFight()) && 
           (SiteLogic.getUserWhere(user.getId()) != null) && 
           (Math.abs(mylvl - user.getGrade()) <= 20)) {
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
 
   public static int getFailExp(int lvl) {
     return SanGuoUtil.floatToint((SanGuoLogic.getNextLvlNeedExpCount(lvl + 1) - SanGuoLogic.getNextLvlNeedExpCount(lvl)) * 0.02F);
   }
 
   public static int getWinWxp(int lvl) {
     return SanGuoUtil.floatToint(getFailExp(lvl) * 0.5F);
   }
 
   public static int getOnlineCount(int sectid) {
     Hashtable user = (Hashtable)onlineSession.get(Integer.valueOf(sectid));
     if (user != null) {
       return user.size();
     }
     return 0;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.DuelFightManager
 * JD-Core Version:    0.6.2
 */