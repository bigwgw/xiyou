 package com.game.xiyou.fight;
 
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.SectPkUser;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.db.SectFightDAO;
 import com.game.xiyou.logic.ReligionLogic;
 import com.game.xiyou.logic.SectFightLogic;
 import com.game.xiyou.logic.User;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.Hashtable;
 
 public class Sect_qualification
 {
   public static Calendar calendar = Calendar.getInstance();
 
   private static ArrayList<Integer> fightSect = new ArrayList();
   private static Hashtable sectOnlinPlayer = new Hashtable();
   public static Date fightTime;
   public static int contestid;
   public static int sect_fightid;
   public static int fightLastTime = 60;
   private static int state;
   public static final int WAIT = 0;
   public static final int FIGHTING = 1;
   public static final int END = 2;
   public static int MAX_SW = 20;
   public static int areaid = 37;
 
   private static Object lock = new Object();
   public static boolean broadcast = false;
 
   public static void init()
   {
     fightSect = new ArrayList();
     sectOnlinPlayer.clear();
     broadcast = false;
   }
 
   public static Enumeration getOnlineSessions()
   {
     return sectOnlinPlayer.elements();
   }
 
   public static void terminateOnline(int key)
   {
     sectOnlinPlayer.remove(Integer.valueOf(key));
   }
 
   public static int getState()
   {
     return state;
   }
 
   public static ArrayList<Integer> getFightList()
   {
     return fightSect;
   }
 
   public static void setFightList(ArrayList<Integer> list) {
     fightSect = list;
   }
 
   public static void addFightSect(int sectid) {
     fightSect.add(Integer.valueOf(sectid));
   }
 
   public static boolean isWaitTime() {
     if (state == 0) {
       return true;
     }
     return false;
   }
 
   public static void setFightState(int s)
   {
     state = s;
   }
 
   public static boolean isFighting() {
     return (fightSect != null) && (state == 1);
   }
 
   public static int waitFight(String sid) {
     UserManager cache = User.getUserManagerCache(sid);
     SectPkUser user = null;
     if (isFighting()) {
       if (cache != null) {
         if (sectOnlinPlayer.containsKey(Integer.valueOf(cache.getRoleId()))) {
           user = (SectPkUser)sectOnlinPlayer.get(Integer.valueOf(cache.getRoleId()));
         }
         if (user != null) {
           user.setLastonlinetime(System.currentTimeMillis());
         }
         else if (User.getHp(sid) > 0) {
           if (User.getLvl(sid) >= 15) {
             MyReligion_Bean bean = ReligionLogic.getUserReligion(cache.getRoleId());
             if ((bean != null) && (bean.getStatus() > 0)) {
               if (!isSectFighting(bean.getId()))
               {
                 if (!SectFightDAO.sectAllowFight(SectFightManager.getFightId(), bean.getId())) {
                   if (SectFightDAO.insertSectQualifyApply(sect_fightid, bean.getId(), cache.getRoleId()))
                     addFightSect(bean.getId());
                 }
                 else {
                   return 9;
                 }
               }
               if (SectFightLogic.getUserSectQualifyFailCount(cache.getRoleId(), contestid) < 3) {
                 if (SectFightLogic.getUserSectQualifyWinCount(cache.getRoleId(), contestid) < 5) {
                   user = new SectPkUser();
                   user.setId(cache.getRoleId());
                   user.setGrade(cache.getLvl());
                   user.setName(cache.getName());
                   user.setSid(sid);
                   user.setSectid(bean.getId());
                   putSectOnline(user);
                 }
                 else {
                   return 13;
                 }
               }
               else return 12;
 
             }
             else
             {
               return 8;
             }
           } else {
             return 14;
           }
         }
         else return 1;
 
         return user.isFight() ? 6 : 2;
       }
       return 7;
     }
 
     return 5;
   }
 
   public static void autoFight()
   {
     if (isFighting()) {
       SectPkUser fightobject = null;
       for (Enumeration e1 = getOnlineSessions(); e1.hasMoreElements(); ) {
         SectPkUser user1 = (SectPkUser)e1.nextElement();
         fightobject = null;
         if (!user1.isFight()) {
           for (Enumeration e2 = getOnlineSessions(); e2.hasMoreElements(); ) {
             SectPkUser user2 = (SectPkUser)e2.nextElement();
             if ((user1.getId() != user2.getId()) && (!user2.isFight()) && (user1.getSectid() != user2.getSectid()) && (
               (fightobject == null) || (Math.abs(user1.getGrade() - user2.getGrade()) < Math.abs(user1.getGrade() - fightobject.getGrade())))) {
               fightobject = user2;
             }
           }
 
           if (fightobject != null) {
             PlayerPk fight = FightLogic.initPlayerSectQualifyPK(user1.getSid(), fightobject.getSid());
             if (fight != null) {
               user1.setFight(true);
               fightobject.setFight(true);
             }
           }
         }
       }
     }
   }
 
   public static boolean isSectFighting(int id)
   {
     if (fightSect != null) {
       for (Integer sectid : fightSect) {
         if (sectid.intValue() == id) {
           return true;
         }
       }
     }
     return false;
   }
 
   public static void putSectOnline(SectPkUser user) {
     if (user != null) {
       user.setLastonlinetime(System.currentTimeMillis());
       sectOnlinPlayer.put(Integer.valueOf(user.getId()), user);
     }
   }
 
   public static ArrayList<SectPkUser> getSectWaitPlayer(int sectid)
   {
     ArrayList list = new ArrayList();
     Enumeration e = SectFightManager.getSectOlinePlayer(sectid);
     if (e != null) {
       while (e.hasMoreElements()) {
         SectPkUser user = (SectPkUser)e.nextElement();
         if ((user != null) && (!user.isFight())) {
           list.add(user);
         }
       }
     }
     return list;
   }
 
   public static ArrayList<SectPkUser> getSectFightingPlayer(int sectid) {
     ArrayList list = new ArrayList();
     Enumeration e = SectFightManager.getSectOlinePlayer(sectid);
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
 
   public static int getCount() {
     return sectOnlinPlayer.size();
   }
 
   public static Enumeration getSectOlinePlayer(int sectid) {
     Hashtable user = (Hashtable)sectOnlinPlayer.get(Integer.valueOf(sectid));
     if (user != null) {
       return user.elements();
     }
     return null;
   }
 
   public static SectPkUser getSectPkUser(int roleid) {
     if (sectOnlinPlayer.containsKey(Integer.valueOf(roleid))) {
       return (SectPkUser)sectOnlinPlayer.get(Integer.valueOf(roleid));
     }
     return null;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.Sect_qualification
 * JD-Core Version:    0.6.2
 */