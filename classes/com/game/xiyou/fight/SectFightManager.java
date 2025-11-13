 package com.game.xiyou.fight;
 
 import com.game.xiyou.bean.FightResult;
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.Religion_Bean;
 import com.game.xiyou.bean.SectFightDurability;
 import com.game.xiyou.bean.SectPkUser;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.logic.ReligionLogic;
 import com.game.xiyou.logic.SectFightLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Collections;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.Hashtable;
 
 public class SectFightManager
 {
   public static Calendar calendar = Calendar.getInstance();
 
   private static ArrayList<FightResult> fightlist = null;
   public static Hashtable<Integer, Integer> sectCm = new Hashtable();
   public static Hashtable<Integer, Integer> sectQz = new Hashtable();
   public static Hashtable<String, Integer> hassend = new Hashtable();
   public static Hashtable lastFightTime = new Hashtable();
   public static Hashtable sectOnlinPlayer = new Hashtable();
   public static Hashtable fightedPlayer = new Hashtable();
   private static Hashtable tempSession = new Hashtable();
   public static Hashtable sectDurability = new Hashtable();
   public static Hashtable<Integer, Integer> sectPos = new Hashtable();
   public static Date applyBeginTime;
   public static Date firstFightTime;
   public static Date secondFightTime;
   public static Date finalFightTime;
   public static int fightId;
   public static int turnId;
   public static int fightLastTime = 60;
   public static int enterlasttime = 10;
   public static int allowEnter = 30;
   public static int attackQZTime = 30;
   public static int applyLastTime = 7200;
   private static int state;
   public static final int WAIT = 0;
   public static final int APPLYING = 1;
   public static final int READY_FIRST = 2;
   public static final int READY_SECOND = 3;
   public static final int READY_FINAL = 5;
   public static final int FIRST_FIGHTING_ENTER = 25;
   public static final int SECOND_FIGHTING_ENTER = 35;
   public static final int FINAL_FIGHTING_ENTER = 55;
   public static final int FIRST_FIGHTING = 26;
   public static final int SECOND_FIGHTING = 36;
   public static final int FINAL_FIGHTING = 56;
   public static final int END = 7;
   private static Object lock = new Object();
   public static int areaid = 38;
   public static final int WIN_TIMES_OUT = 6;
   public static final int FAIL_TIMES_OUT = 3;
 
   public static void init()
   {
     fightlist = null;
     lastFightTime.clear();
     sectOnlinPlayer.clear();
     fightedPlayer.clear();
     tempSession.clear();
     sectDurability.clear();
     sectPos.clear();
     sectQz.clear();
     sectCm.clear();
     hassend.clear();
   }
 
   public static void addFightPlayer(int playerid) {
     if (!fightedPlayer.containsKey(Integer.valueOf(playerid)))
       fightedPlayer.put(Integer.valueOf(playerid), Integer.valueOf(playerid));
   }
 
   public static void addSectPlayer(int sectid, SectPkUser player)
   {
     Hashtable user = (Hashtable)sectOnlinPlayer.get(Integer.valueOf(sectid));
     if (user == null) {
       user = new Hashtable();
       user.put(Integer.valueOf(player.getId()), player);
       sectOnlinPlayer.put(Integer.valueOf(sectid), user);
     } else if (!user.containsKey(player)) {
       user.put(Integer.valueOf(player.getId()), player);
     }
   }
 
   public static void removeSectPlayer(int sectid, int player) {
     Hashtable user = (Hashtable)sectOnlinPlayer.get(Integer.valueOf(sectid));
     if (user != null)
       user.remove(Integer.valueOf(player));
   }
 
   public static Enumeration getOnlineSessions()
   {
     return tempSession.elements();
   }
 
   public static void terminateOnline(int key)
   {
     tempSession.remove(Integer.valueOf(key));
   }
 
   public static void setTurnId(int id) {
     turnId = id;
   }
 
   public static void setFightId(int v) {
     fightId = v;
   }
 
   public static int getFightId() {
     return fightId;
   }
 
   public static int getTurnId() {
     return turnId;
   }
 
   public static int getState() {
     return state;
   }
 
   public static void setState(int v) {
     state = v;
   }
 
   public static void setLastFightTime(int sectid) {
     lastFightTime.put(Integer.valueOf(sectid), Long.valueOf(System.currentTimeMillis()));
   }
 
   public static SectFightDurability getSectDurability(int sect)
   {
     SectFightDurability durability = null;
     Religion_Bean a = ReligionLogic.getReligionInfo(sect);
     if (sectDurability.containsKey(Integer.valueOf(sect))) {
       durability = (SectFightDurability)sectDurability.get(Integer.valueOf(sect));
     } else {
       durability = new SectFightDurability(getSectCmInitDurability(a.getLevel()), getSectQzInitDurability(a.getLevel()));
       sectDurability.put(Integer.valueOf(sect), durability);
     }
     return durability;
   }
 
   public static void initFight(int roleid, boolean isWiner, int fightPlayer) {
     SectPkUser bean = getSectPkUser(roleid);
     SectPkUser bean2 = getSectPkUser(fightPlayer);
     if (bean != null) {
       if (!isWiner) {
         bean.setPosition(bean.getSectid());
         getSectPos(bean.getSectid());
       }
 
       bean.setFight(false);
       bean.setLastonlinetime(System.currentTimeMillis());
       bean.setCm_qz_status(0);
       setLastFightTime(bean.getSectid());
       try {
         int winCount = SectFightLogic.getUserSectWinCount(roleid, fightId, turnId);
         int failCount = SectFightLogic.getUserSectFailCount(roleid, fightId, turnId);
         if ((failCount >= 3) || (winCount >= 6)) {
           if ((isWiner) && (bean2 != null)) {
             MyReligion_Bean ub = ReligionLogic.getUserReligion(roleid);
             if (ub != null) ub.getStatus();
 
           }
 
           String s2 = "最新战况\n";
           ArrayList fightlist = getFightList();
           if (fightlist != null) {
             Religion_Bean r1 = null;
             Religion_Bean r2 = null;
             for (FightResult result : fightlist) {
               r1 = ReligionLogic.getReligionInfo(result.getSect1());
               r2 = ReligionLogic.getReligionInfo(result.getSect2());
               if ((r1 != null) && (r2 != null)) {
                 if (result.getWiner() == 0) {
                   s2 = s2 + " [c=ffff00]" + r1.getName() + "[/c](" + getSectOnlineCount(r1.getId()) + "人" + SectFightLogic.getWinTimes(r1.getId()) + "胜)VS";
                   s2 = s2 + "[c=ffff00]" + r2.getName() + "[/c](" + getSectOnlineCount(r2.getId()) + "人" + SectFightLogic.getWinTimes(r2.getId()) + "胜)\n";
                 }
                 else if (result.getWiner() == result.getSect1()) {
                   s2 = s2 + " [c=ffff00]" + r1.getName() + "[/c]战胜[c=ffff00]" + r2.getName() + "[/c]\n";
                 } else {
                   s2 = s2 + " [c=ffff00]" + r2.getName() + "[/c]战胜[c=ffff00]" + r1.getName() + "[/c]\n";
                 }
               }
             }
           }
 
           MyReligion_Bean ub = ReligionLogic.getUserReligion(roleid);
           String s1 = "您为" + ub.getName() + "军出战了" + (winCount + failCount) + "场，";
           if (winCount >= 6)
             s1 = s1 + "并取得了" + winCount + "场胜利，不能再继续战斗了！";
           else if (failCount >= 3) {
             s1 = s1 + "并已经失败了" + failCount + "次，不能再继续战斗了！";
           }
           s1 = s1 + "\n目前在场" + getSectOnlineCount(bean.getSectid()) + "人，获得" + SectFightLogic.getWinTimes(bean.getSectid()) + "胜";
           User.getUserCurSiteId(bean.getSid());
 
           tempSession.remove(Integer.valueOf(roleid));
           removeSectPlayer(bean.getSectid(), roleid);
           SiteLogic.routeExitSiteUser(roleid, areaid);
         }
       } catch (Exception e) {
         e.printStackTrace();
       }
     }
   }
 
   public static void setFightList(ArrayList<FightResult> v) {
     fightlist = v;
     lastFightTime.clear();
     sectOnlinPlayer.clear();
     fightedPlayer.clear();
     sectDurability.clear();
     tempSession.clear();
     sectPos.clear();
     sectCm.clear();
     hassend.clear();
     sectQz.clear();
     if (fightlist != null)
       for (FightResult bean : fightlist) {
         lastFightTime.put(Integer.valueOf(bean.getSect1()), Long.valueOf(System.currentTimeMillis()));
         lastFightTime.put(Integer.valueOf(bean.getSect2()), Long.valueOf(System.currentTimeMillis()));
         Religion_Bean a = ReligionLogic.getReligionInfo(bean.getSect1());
         SectFightDurability sect1 = new SectFightDurability(getSectCmInitDurability(a == null ? 0 : a.getLevel()), getSectQzInitDurability(a == null ? 0 : a.getLevel()));
         sectDurability.put(Integer.valueOf(bean.getSect1()), sect1);
         sectPos.put(Integer.valueOf(bean.getSect1()), Integer.valueOf(1));
         sectCm.put(Integer.valueOf(bean.getSect1()), Integer.valueOf(795));
         sectQz.put(Integer.valueOf(bean.getSect1()), Integer.valueOf(830));
         a = ReligionLogic.getReligionInfo(bean.getSect2());
         SectFightDurability sect2 = new SectFightDurability(getSectCmInitDurability(a == null ? 0 : a.getLevel()), getSectQzInitDurability(a == null ? 0 : a.getLevel()));
         sectDurability.put(Integer.valueOf(bean.getSect2()), sect2);
         sectPos.put(Integer.valueOf(bean.getSect2()), Integer.valueOf(-1));
         sectCm.put(Integer.valueOf(bean.getSect2()), Integer.valueOf(797));
         sectQz.put(Integer.valueOf(bean.getSect2()), Integer.valueOf(796));
       }
   }
 
   public static int getSectCmInitDurability(int sectLvl)
   {
     int d = 0;
     if (sectLvl == 1)
       d = 0;
     else if (sectLvl == 2)
       d = 10;
     else if (sectLvl == 3)
       d = 1000;
     else if (sectLvl == 4)
       d = 2000;
     else if (sectLvl == 5) {
       d = 3000;
     }
     return d;
   }
 
   public static int getSectQzInitDurability(int sectLvl) {
     int d = 0;
     if (sectLvl == 1)
       d = 500;
     else if (sectLvl == 2)
       d = 1000;
     else if (sectLvl == 3)
       d = 1500;
     else if (sectLvl == 4)
       d = 2000;
     else if (sectLvl == 5) {
       d = 2500;
     }
     return d;
   }
 
   public static ArrayList<FightResult> getFightList()
   {
     return fightlist;
   }
 
   public static void setApplyBeginTime(Date v) {
     applyBeginTime = v;
   }
 
   public static void setFinalFightTime(Date v) {
     finalFightTime = v;
   }
 
   public static void setFirstFightTime(Date v) {
     firstFightTime = v;
   }
 
   public static void setSecondFightTime(Date v) {
     secondFightTime = v;
   }
 
   public static boolean isWaitTime() {
     if (state == 0) {
       return true;
     }
     return false;
   }
 
   public static boolean isApplyTime() {
     if (state == 1) {
       return true;
     }
     return false;
   }
 
   public static boolean isReadyFirstFight() {
     if (state == 2) {
       return true;
     }
     return false;
   }
 
   public static boolean isReadySecondFight() {
     if (state == 3) {
       return true;
     }
     return false;
   }
 
   public static boolean isReadyFinalFight() {
     if (state == 5) {
       return true;
     }
     return false;
   }
 
   public static boolean isFinalFighting() {
     if (state == 56) {
       return true;
     }
     return false;
   }
 
   public static boolean isSecondFighting() {
     if (state == 36) {
       return true;
     }
     return false;
   }
 
   public static boolean isFirstFighting() {
     if (state == 26) {
       return true;
     }
     return false;
   }
 
   public static boolean isFirstEnterTime() {
     if (state == 25) {
       return true;
     }
     return false;
   }
 
   public static boolean isSecondEnterTime() {
     if (state == 35) {
       return true;
     }
     return false;
   }
 
   public static boolean isFinalEnterTime() {
     if (state == 55) {
       return true;
     }
     return false;
   }
 
   public static boolean isEnterTime() {
     if ((state == 25) || (state == 35) || (state == 55)) {
       return true;
     }
     return false;
   }
 
   public static void setFightState(int s) {
     state = s;
   }
 
   public static boolean isFighting() {
     return (fightlist != null) && ((isFinalFighting()) || (isSecondFighting()) || (isFirstFighting()));
   }
 
   public static int enterFight(String sid)
   {
     UserManager cache = User.getUserManagerCache(sid);
     SectPkUser user = null;
     if (cache != null) {
       if (tempSession.containsKey(Integer.valueOf(cache.getRoleId()))) {
         user = (SectPkUser)tempSession.get(Integer.valueOf(cache.getRoleId()));
       }
       if (user == null) {
         if (SectFightLogic.getUserSectFailCount(cache.getRoleId(), fightId, turnId) < 3) {
           if (SectFightLogic.getUserSectWinCount(cache.getRoleId(), fightId, turnId) < 6) {
             if (isEnterTime()) {
               if (User.getHp(sid) > 0) {
                 MyReligion_Bean bean = ReligionLogic.getUserReligion(cache.getRoleId());
                 if ((bean != null) && (bean.getStatus() > 0)) {
                   if (isSectFighting(bean.getId())) {
                     user = new SectPkUser();
                     user.setId(cache.getRoleId());
                     user.setGrade(cache.getLvl());
                     user.setName(cache.getName());
                     user.setSid(sid);
                     user.setSectid(bean.getId());
                     user.setPosition(bean.getId());
                     putSectOnline(user);
                     addSectPlayer(bean.getId(), user);
                   } else {
                     return 9;
                   }
                 }
                 else return 8; 
               }
               else
               {
                 return 1;
               }
             }
             else return 5;
           }
           else
             return 13;
         }
         else {
           return 12;
         }
       }
       return user.isFight() ? 6 : 2;
     }
     return 7;
   }
 
   public static String enterFight2(String sid)
   {
     UserManager cache = User.getUserManagerCache(sid);
     SectPkUser user = null;
     if (cache != null) {
       if (tempSession.containsKey(Integer.valueOf(cache.getRoleId()))) {
         user = (SectPkUser)tempSession.get(Integer.valueOf(cache.getRoleId()));
       }
       if (user == null) {
         if (SectFightLogic.getUserSectFailCount(cache.getRoleId(), fightId, turnId) < 3) {
           if (SectFightLogic.getUserSectWinCount(cache.getRoleId(), fightId, turnId) < 6) {
             if (isEnterTime()) {
               if (User.getHp(sid) > 0) {
                 MyReligion_Bean bean = ReligionLogic.getUserReligion(cache.getRoleId());
                 if ((bean != null) && (bean.getStatus() > 0)) {
                   if (isSectFighting(bean.getId())) {
                     user = new SectPkUser();
                     user.setId(cache.getRoleId());
                     user.setGrade(cache.getLvl());
                     user.setName(cache.getName());
                     user.setSid(sid);
                     user.setSectid(bean.getId());
                     user.setPosition(bean.getId());
                     user.setStatus(bean.getStatus());
                     putSectOnline(user);
                     addSectPlayer(bean.getId(), user);
                   } else {
                     return "您的教派" + bean.getName() + "没参加此轮战斗.";
                   }
                 }
                 else return "您还没加入教派,赶快加入军团就可以参加教派大战了."; 
               }
               else
               {
                 return "您气血值为零,不能参加战斗.";
               }
             }
             else return "还没有到进场时间或进场时间已结束";
           }
           else
             return "您已经取得了6场胜利，不能再进场参战！";
         }
         else {
           return "您已经战败了3次，不能再进场参战！";
         }
       }
       return "";
     }
     return "请重新登录后再进入战场";
   }
 
   public static String enterFight1(String sid)
   {
     UserManager cache = User.getUserManagerCache(sid);
     SectPkUser user = null;
     if (!isAllowEnter()) {
       if (isFighting()) {
         int winCount = SectFightLogic.getUserSectWinCount(cache.getRoleId(), fightId, turnId);
         int failCount = SectFightLogic.getUserSectFailCount(cache.getRoleId(), fightId, turnId);
         if ((failCount >= 3) || (winCount >= 6)) {
           if (winCount >= 6)
             return "您已经取得了" + winCount + "场胜利，不能再进场参战！";
           if (failCount >= 3)
             return "您已经战败了" + failCount + "次，不能再进场参战！";
         }
         else {
           return "目前战斗已经开始，不能再进入战场";
         }
       } else { if (isReadyFirstFight())
           return "军团大战第一轮淘汰赛" + SectFightLogic.getFirstFightLeavingTime() + "后开战!";
         if (isReadySecondFight())
           return "军团大战第二轮淘汰赛" + SectFightLogic.getSecondFightLeavingTime() + "后开战!";
         if (isReadyFinalFight()) {
           return "军团大战决赛" + SectFightLogic.getFinalFightLeavingTime() + "后开战!";
         }
       }
     }
     if (cache != null) {
       if (tempSession.containsKey(Integer.valueOf(cache.getRoleId()))) {
         user = (SectPkUser)tempSession.get(Integer.valueOf(cache.getRoleId()));
       }
       if (user == null) {
         MyReligion_Bean bean = ReligionLogic.getUserReligion(cache.getRoleId());
         if (SectFightLogic.getUserSectFailCount(cache.getRoleId(), fightId, turnId) < 3) {
           if (SectFightLogic.getUserSectWinCount(cache.getRoleId(), fightId, turnId) < 6) {
             if (User.getHp(sid) > 0) {
               if ((bean != null) && (bean.getStatus() > 0)) {
                 if (isSectFighting(bean.getId())) {
                   user = new SectPkUser();
                   user.setId(cache.getRoleId());
                   user.setGrade(cache.getLvl());
                   user.setName(cache.getName());
                   user.setRoletype(cache.getUserRole().getRoletype());
                   user.setSex(cache.getUserRole().getSex());
                   user.setCm_qz_status(0);
                   user.setHeaderPic(cache.getUserRole().getHeader());
                   user.setSid(sid);
                   user.setSectid(bean.getId());
                   user.setPosition(bean.getId());
 
                   putSectOnline(user);
                   addSectPlayer(bean.getId(), user);
                 } else {
                   return "您的军团" + bean.getName() + "没参加此轮战斗.";
                 }
               }
               else return "您还没加入军团,赶快加入军团就可以参加军团大战了.";
             }
             else
               return "您气血值为零,不能参加战斗.";
           }
           else
             return "您已经取得了6场胜利，不能再进场参战！";
         }
         else {
           return "您已经战败了3次，不能再进场参战！.";
         }
       }
       return "";
     }
     return "请重新登录后再进入战场";
   }
 
   public static boolean isSectFighting(int sectid)
   {
     if (fightlist != null) {
       for (FightResult bean : fightlist) {
         if ((bean.getSect1() == sectid) || (bean.getSect2() == sectid)) {
           return true;
         }
       }
     }
     return false;
   }
 
   public static boolean isSectFail(int sectid) {
     if (fightlist != null) {
       for (FightResult bean : fightlist) {
         if (((bean.getSect1() == sectid) || (bean.getSect2() == sectid)) && (bean.getWiner() > 0) && (bean.getWiner() != sectid)) {
           return true;
         }
       }
     }
     return false;
   }
 
   public static boolean isSectWin(int sectid) {
     if (fightlist != null) {
       for (FightResult bean : fightlist) {
         if (((bean.getSect1() == sectid) || (bean.getSect2() == sectid)) && (bean.getWiner() > 0) && (bean.getWiner() == sectid)) {
           return true;
         }
       }
     }
     return false;
   }
 
   public static int getFightSectid(int sectid)
   {
     if (fightlist != null) {
       for (FightResult bean : fightlist) {
         if (bean.getSect1() == sectid)
           return bean.getSect2();
         if (bean.getSect2() == sectid) {
           return bean.getSect1();
         }
       }
     }
     return 0;
   }
 
   public static String fightAct(int myid, int playerid)
   {
     synchronized (lock) {
       if (isFighting()) {
         SectPkUser myPkUser = getSectPkUser(myid);
         SectPkUser fightPkUser = getSectPkUser(playerid);
         if (myPkUser != null) {
           if (fightPkUser != null) {
             if ((myid != playerid) && (!myPkUser.isFight()) && (!User.isFight(myPkUser.getSid())) && (!fightPkUser.isFight()) && (!User.isFight(fightPkUser.getSid())) && (getFightSectid(myPkUser.getSectid()) == fightPkUser.getSectid())) {
               if (fightPkUser.allowPk()) {
                 if ((myPkUser.getPosition() == fightPkUser.getPosition()) || ((fightPkUser.getPosition() == 0) && (fightPkUser.getCm_qz_status() == 1))) {
                   if (fightPkUser.getGrade() - myPkUser.getGrade() < 30)
                   {
                     if (User.isFight(fightPkUser.getSid())) {
                       removeSectPlayer(fightPkUser.getSectid(), fightPkUser.getId());
                       terminateOnline(playerid);
                       return "对方不在场内,不能发起攻击";
                     }
                     PlayerPk fight = FightLogic.initPlayerSectPK(myPkUser.getSid(), fightPkUser.getSid());
                     if (fight != null)
                     {
                       SectFightLogic.insertFightPlayer(fightId, turnId, myPkUser.getSectid(), myPkUser.getId());
                       SectFightLogic.insertFightPlayer(fightId, turnId, fightPkUser.getSectid(), fightPkUser.getId());
                       myPkUser.setFight(true);
                       myPkUser.setFightuserName(fightPkUser.getName());
                       myPkUser.setFightuserId(fightPkUser.getId());
                       myPkUser.setLastonlinetime(System.currentTimeMillis());
 
                       SectFightLogic.updateCMQZStatus(myPkUser.getId(), 0);
                       fightPkUser.setFight(true);
                       fightPkUser.setFightuserName(myPkUser.getName());
                       fightPkUser.setFightuserId(myPkUser.getId());
                       fightPkUser.setLastonlinetime(System.currentTimeMillis());
 
                       SectFightLogic.updateCMQZStatus(fightPkUser.getId(), 0);
                       addFightPlayer(myPkUser.getId());
                       addFightPlayer(fightPkUser.getId());
                       return "";
                     }
                   } else {
                     return "您与对手实力差距悬殊,无法发起攻击,请选择其他对手";
                   }
                 }
                 else return "双方不在同一阵地,不能发起攻击";
               }
               else
                 return "该玩家正处于受保护状态,请稍等一会再与他决斗";
             }
             else
               return "该玩家已经离开战场或处于战斗状态,请选择其它玩家决斗";
           }
           else
             return "对方不在场内,不能发起攻击";
         }
         else
           return "你不在场内,不能发起攻击";
       }
       else {
         return "战斗还未正式开始,不能发起攻击";
       }
     }
     return "对方没气血,不能发起攻击";
   }
 
   public static int fightAct1(int myid, int playerid)
   {
     synchronized (lock) {
       if (isFighting()) {
         SectPkUser myPkUser = getSectPkUser(myid);
         SectPkUser fightPkUser = getSectPkUser(playerid);
         String mySid = Session.getSession(myid).getSid();
         String fightPkSid = Session.getSession(playerid).getSid();
 
         if ((myPkUser != null) && (mySid != null)) {
           if ((fightPkUser != null) && (fightPkSid != null)) {
             if ((myid != playerid) && (!myPkUser.isFight()) && (!fightPkUser.isFight()) && (getFightSectid(myPkUser.getSectid()) == fightPkUser.getSectid())) {
               if (myPkUser.getPosition() == fightPkUser.getPosition()) {
                 if (fightPkUser.getGrade() - myPkUser.getGrade() < 30) {
                   if (User.getHp(mySid) == 0) {
                     RoleDAO.updateRoleAtt(myPkUser.getId(), User.getMaxHp(mySid), User.getMaxMp(mySid), User.getExp(mySid), 0);
                     User.setCacheHp(mySid, User.getMaxHp(mySid));
                     User.setCacheMp(mySid, User.getMaxMp(mySid));
                   }
                   if (User.getHp(fightPkSid) == 0) {
                     RoleDAO.updateRoleAtt(fightPkUser.getId(), User.getMaxHp(fightPkSid), User.getMaxMp(fightPkSid), User.getExp(fightPkSid), 0);
                     User.setCacheHp(fightPkSid, User.getMaxHp(fightPkSid));
                     User.setCacheMp(fightPkSid, User.getMaxMp(fightPkSid));
                   }
 
                   if (User.isFight(fightPkSid)) {
                     removeSectPlayer(fightPkUser.getSectid(), fightPkUser.getId());
                     terminateOnline(playerid);
                     return 8;
                   }
 
                   PlayerPk fight = FightLogic.initPlayerSectPK(mySid, fightPkSid);
                   if (fight != null)
                   {
                     SectFightLogic.insertFightPlayer(fightId, turnId, myPkUser.getSectid(), myPkUser.getId());
                     SectFightLogic.insertFightPlayer(fightId, turnId, fightPkUser.getSectid(), fightPkUser.getId());
                     myPkUser.setFight(true);
                     myPkUser.setFightuserName(fightPkUser.getName());
                     myPkUser.setFightuserId(fightPkUser.getId());
                     myPkUser.setLastonlinetime(System.currentTimeMillis());
                     fightPkUser.setFight(true);
                     fightPkUser.setFightuserName(myPkUser.getName());
                     fightPkUser.setFightuserId(myPkUser.getId());
                     fightPkUser.setLastonlinetime(System.currentTimeMillis());
                     addFightPlayer(myPkUser.getId());
                     addFightPlayer(fightPkUser.getId());
                     return 1;
                   }
                 } else {
                   return 3;
                 }
               }
               else return 9;
             }
             else
               return 2;
           }
           else
             return 8;
         }
         else
           return 6;
       }
       else {
         return 10;
       }
     }
     return 11;
   }
 
   public static boolean allowEnterFight(int playerid)
   {
     if (isFirstFighting()) {
       if ((firstFightTime.getTime() + fightLastTime * 60 * 1000 - System.currentTimeMillis() < 600000L) && 
         (!fightedPlayer.containsKey(Integer.valueOf(playerid)))) {
         return false;
       }
     }
     else if (isSecondFighting()) {
       if ((secondFightTime.getTime() + fightLastTime * 60 * 1000 - System.currentTimeMillis() < 600000L) && 
         (!fightedPlayer.containsKey(Integer.valueOf(playerid)))) {
         return false;
       }
     }
     else if ((isFinalFighting()) && 
       (finalFightTime.getTime() + fightLastTime * 60 * 1000 - System.currentTimeMillis() < 600000L) && 
       (!fightedPlayer.containsKey(Integer.valueOf(playerid)))) {
       return false;
     }
 
     return true;
   }
 
   public static void putSectOnline(SectPkUser user) {
     if (user != null) {
       user.setLastonlinetime(System.currentTimeMillis());
       tempSession.put(Integer.valueOf(user.getId()), user);
     }
   }
 
   public static long getLastFightTime(int sectid) {
     if (lastFightTime.containsKey(Integer.valueOf(sectid))) {
       return ((Long)lastFightTime.get(Integer.valueOf(sectid))).longValue();
     }
     return 0L;
   }
 
   public static int getSectOnlineCount(int sectid) {
     Hashtable user = (Hashtable)sectOnlinPlayer.get(Integer.valueOf(sectid));
     if (user != null) {
       return user.size();
     }
     return 0;
   }
 
   public static int getSectPos(int sect) {
     return ((Integer)sectPos.get(Integer.valueOf(sect))).intValue();
   }
 
   public static int getSectCm(int sect) {
     return ((Integer)sectCm.get(Integer.valueOf(sect))).intValue();
   }
 
   public static int getSectQz(int sect) {
     return ((Integer)sectQz.get(Integer.valueOf(sect))).intValue();
   }
 
   public static int getHassend(String str)
   {
     int id = 0;
     if (hassend.get(str) == null)
       id = 0;
     else {
       id = ((Integer)hassend.get(str)).intValue();
     }
     return id;
   }
 
   public static void addHassend(String str, int roleid) {
     if (hassend.get(str) == null)
       hassend.put(str, Integer.valueOf(roleid));
   }
 
   public static boolean isAllowEnterAdversary(int sectid)
   {
     Enumeration e = getSectOlinePlayer(sectid);
     if (e != null) {
       while (e.hasMoreElements()) {
         SectPkUser user = (SectPkUser)e.nextElement();
         if ((user != null) && (user.getPosition() == 0) && (!user.isFight())) {
           return false;
         }
       }
     }
     return true;
   }
 
   public static int getSectPlayerCountInPosition(int sectid, int position) {
     int i = 0;
     Enumeration e = getSectOlinePlayer(sectid);
     if (e != null) {
       while (e.hasMoreElements()) {
         SectPkUser user = (SectPkUser)e.nextElement();
         if ((user != null) && (user.getPosition() == position)) {
           i++;
         }
       }
     }
     return i;
   }
 
   public static ArrayList<SectPkUser> getSectWaitPlayer(int sectid, int position) {
     ArrayList list = new ArrayList();
     Enumeration e = getSectOlinePlayer(sectid);
     if (e != null) {
       while (e.hasMoreElements()) {
         SectPkUser user = (SectPkUser)e.nextElement();
         if ((user != null) && (!user.isFight()) && (user.getPosition() == position)) {
           list.add(user);
         }
       }
     }
     return list;
   }
 
   public static int getSectQzDurability(int sect) {
     SectFightDurability a = (SectFightDurability)sectDurability.get(Integer.valueOf(sect));
     if (a != null) {
       return a.getQz();
     }
     return 0;
   }
 
   public static ArrayList<SectPkUser> getSectFightingPlayer(int sectid, int position) {
     ArrayList list = new ArrayList();
     Enumeration e = getSectOlinePlayer(sectid);
     if (e != null) {
       while (e.hasMoreElements()) {
         SectPkUser user = (SectPkUser)e.nextElement();
         if ((user != null) && (user.isFight()) && (user.getPosition() == position)) {
           list.add(user);
         }
       }
     }
     return list;
   }
 
   public static Enumeration getSectOlinePlayer(int sectid) {
     Hashtable user = (Hashtable)sectOnlinPlayer.get(Integer.valueOf(sectid));
     if (user != null) {
       return user.elements();
     }
     return null;
   }
 
   public static SectPkUser getSectPkUser(int roleid) {
     if (tempSession.containsKey(Integer.valueOf(roleid))) {
       return (SectPkUser)tempSession.get(Integer.valueOf(roleid));
     }
     return null;
   }
 
   public static ArrayList<SectPkUser> getSectAllowShowPlayerList(int sectid, int position) {
     ArrayList list = new ArrayList();
     Enumeration e = getSectOlinePlayer(sectid);
     if (e != null) {
       while (e.hasMoreElements()) {
         SectPkUser user = (SectPkUser)e.nextElement();
         if ((user != null) && ((user.getPosition() == position) || ((user.getPosition() == 0) && (user.getCm_qz_status() == 1)))) {
           if (user.getCm_qz_status() > 0)
             user.setShowRankId(2);
           else if (!user.isFight()) {
             user.setShowRankId(1);
           }
           list.add(user);
         }
       }
       if (list.size() > 0) {
         Collections.sort(list, new SectFightManager.1());
       }
 
     }
 
     return list;
   }
 
   public static ArrayList<SectPkUser> getMySectPlayerList(int sectid) {
     ArrayList list = new ArrayList();
     Enumeration e = getSectOlinePlayer(sectid);
     if (e != null) {
       while (e.hasMoreElements()) {
         SectPkUser user = (SectPkUser)e.nextElement();
         list.add(user);
       }
       if (list.size() > 0) {
         Collections.sort(list, new SectFightManager.2());
       }
 
     }
 
     return list;
   }
 
   public static boolean isAllowEnter() {
     if (isEnterTime())
       return true;
     if (isFirstFighting()) {
       if (System.currentTimeMillis() < firstFightTime.getTime() + allowEnter * 60 * 1000)
         return true;
     }
     else if (isSecondFighting()) {
       if (System.currentTimeMillis() < secondFightTime.getTime() + allowEnter * 60 * 1000)
         return true;
     }
     else if ((isFinalFighting()) && 
       (System.currentTimeMillis() < finalFightTime.getTime() + allowEnter * 60 * 1000)) {
       return true;
     }
 
     return false;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.SectFightManager
 * JD-Core Version:    0.6.2
 */