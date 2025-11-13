 package com.game.xiyou.fight;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ChiBiUser;
 import com.game.xiyou.bean.FightResult;
 import com.game.xiyou.bean.HD_send_cortege;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.SiteUserInfo;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.CortegeDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.sky_module.SkyFEED_Logic;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Collections;
 import java.util.Enumeration;
 import java.util.GregorianCalendar;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class ChiBiFightManager
 {
   private static Hashtable onlineSession = new Hashtable();
   private static Hashtable sideTemp = new Hashtable();
   private static Hashtable<String, Integer> fightLogs = new Hashtable();
   private static Object lock = new Object();
   private static int fightid;
   private static long beginTime;
   private static int lastTime = 60;
   public static int TIANBING = 2;
   public static int HUAGUOSHAN = 1;
   public static int num = 0;
   public static int MAX_FIGHT_NUM_SIDES = 3;
 
   private static Random rd = new Random();
 
   public static int[][] TIANBING_NPCID = { { 232 }, { 636, 637, 360, 368 }, { 636, 637, 360, 368 }, { 333, 818, 816 } };
 
   public static int[][] HUAGUOSHAN_NPCID = { { 139 }, { 629, 630, 352, 631 }, { 629, 630, 352, 631 }, { 142, 341, 525, 711 } };
   private static boolean sendMessage;
 
   public static void init()
   {
     sendMessage = false;
     fightid = 0;
     beginTime = 0L;
     num = 0;
     sideTemp.clear();
     fightLogs.clear();
     onlineSession.clear();
   }
 
   public static boolean showFightStartLeavingTime() {
     Calendar b = new GregorianCalendar();
     b.setTimeInMillis(beginTime);
     if (Calendar.getInstance().get(5) == b.get(5)) {
       return true;
     }
     return false;
   }
 
   public static int getPlayerSide(int roleid) {
     int side = 1;
     if (sideTemp.containsKey(Integer.valueOf(roleid))) {
       side = ((Integer)sideTemp.get(Integer.valueOf(roleid))).intValue();
     } else {
       num += 1;
       if (num % 2 == 0)
         side = HUAGUOSHAN;
       else {
         side = TIANBING;
       }
       sideTemp.put(Integer.valueOf(roleid), Integer.valueOf(side));
       String sid = Session.getSession(roleid).getSid();
       UserManager cache = User.getUserManagerCache(sid);
       if ((cache != null) && 
         (onlineSession.get(Integer.valueOf(cache.getRoleId())) == null)) {
         int npcid = 0;
         if (cache.getUserRole().getDistinction() >= 0) {
           if (side == TIANBING)
             npcid = TIANBING_NPCID[cache.getUserRole().getDistinction()][SanGuoUtil.getRan(TIANBING_NPCID[cache.getUserRole().getDistinction()].length)];
           else {
             npcid = HUAGUOSHAN_NPCID[cache.getUserRole().getDistinction()][SanGuoUtil.getRan(HUAGUOSHAN_NPCID[cache.getUserRole().getDistinction()].length)];
           }
         }
         NPCBean bean = null;
         if (npcid != 0) {
           bean = NPCLogic.getNpcInfo(npcid);
         }
         ChiBiUser user = new ChiBiUser();
         user.setDistinction(cache.getUserRole().getDistinction());
         user.setId(cache.getRoleId());
         user.setGrade(cache.getLvl());
         user.setSide(side);
         user.setName(cache.getName());
         user.setRoletype(cache.getUserRole().getRoletype());
         user.setSid(sid);
         user.setNpcid(bean.getNpcid());
         if (bean != null) {
           user.setTempName(bean.getName());
         }
         putChiBiOnline(user);
       }
     }
 
     return side;
   }
 
   public static int playerCount() {
     return sideTemp.size();
   }
 
   public static int waitFight(String sid) {
     UserManager cache = User.getUserManagerCache(sid);
     ChiBiUser user = null;
     if (isOpen()) {
       if (cache != null) {
         if (onlineSession.containsKey(Integer.valueOf(cache.getRoleId()))) {
           user = (ChiBiUser)onlineSession.get(Integer.valueOf(cache.getRoleId()));
         }
         int fightCount = SanGuoLogic.getChiBiPlayerFightCount(fightid, cache.getRoleId());
         if (user != null) {
           if (fightCount < 15)
             user.setLastonlinetime(System.currentTimeMillis());
           else {
             terminateOnline(cache.getRoleId());
           }
         }
         else if (fightCount < 15) {
           int side = getPlayerSide(user.getId());
           int npcid = 0;
           user = (ChiBiUser)onlineSession.get(Integer.valueOf(cache.getRoleId()));
           try {
             npcid = user.getNpcid();
           } catch (Exception e) {
             npcid = 0;
           }
           NPCBean bean = null;
           if (npcid != 0) {
             bean = NPCLogic.getNpcInfo(npcid);
           }
           if (bean != null) {
             user.setTempName(bean.getName());
           }
           putChiBiOnline(user);
         } else {
           return 7;
         }
 
         return user.isFight() ? 6 : 2;
       }
       return 3;
     }
 
     return 1;
   }
 
   public static int fightAct1(int myid, int playerid)
   {
     synchronized (lock) {
       if (isOpen()) {
         ChiBiUser myPkUser = getChiBiPkUser(myid);
         ChiBiUser fightPkUser = getChiBiPkUser(playerid);
 
         if (getPlayerSide(myid) == getPlayerSide(playerid)) {
           return 9;
         }
         int fightCount = SanGuoLogic.getChiBiPlayerFightCount(fightid, myid);
         if (fightCount < 15) {
           int fightCount2 = SanGuoLogic.getChiBiPlayerFightCount(fightid, playerid);
           if (fightCount2 < 15) {
             if ((myPkUser != null) && (fightPkUser != null) && (myid != playerid) && (!myPkUser.isFight()) && 
               (!fightPkUser.isFight()) && (myPkUser.getSide() != fightPkUser.getSide())) {
               if (fightPkUser.getGrade() - myPkUser.getGrade() < 30) {
                 if (getFightNum(fightPkUser.getId(), myPkUser.getId()) < MAX_FIGHT_NUM_SIDES) {
                   PlayerPk fight = FightLogic.initPlayerChiBiPK(myPkUser.getSid(), fightPkUser.getSid());
                   if (fight != null) {
                     myPkUser.setFight(true);
                     myPkUser.setFightuserName(fightPkUser.getName());
                     myPkUser.setFightuserId(fightPkUser.getId());
                     fightPkUser.setFight(true);
                     fightPkUser.setFightuserName(myPkUser.getName());
                     fightPkUser.setFightuserId(myPkUser.getId());
                     increateFightNum(fightPkUser.getId(), myPkUser.getId());
                     return 1;
                   }
                 } else {
                   return 5;
                 }
               }
               else return 3;
             }
           }
           else
             return 8;
         }
         else {
           return 7;
         }
       }
       return 2;
     }
   }
 
   public static boolean fightAct(int myid, int playerid) {
     synchronized (lock) {
       if (isOpen()) {
         ChiBiUser myPkUser = getChiBiPkUser(myid);
         ChiBiUser fightPkUser = getChiBiPkUser(playerid);
         if ((myPkUser != null) && (fightPkUser != null) && (myid != playerid) && (!myPkUser.isFight()) && 
           (!fightPkUser.isFight()) && (myPkUser.getSide() != fightPkUser.getSide())) {
           PlayerPk fight = FightLogic.initPlayerChiBiPK(myPkUser.getSid(), fightPkUser.getSid());
           if (fight != null) {
             myPkUser.setFight(true);
             myPkUser.setFightuserName(fightPkUser.getName());
             myPkUser.setFightuserId(fightPkUser.getId());
             fightPkUser.setFight(true);
             fightPkUser.setFightuserName(myPkUser.getName());
             fightPkUser.setFightuserId(myPkUser.getId());
             increateFightNum(fightPkUser.getId(), myPkUser.getId());
             return true;
           }
         }
       }
       return false;
     }
   }
 
   public static void putChiBiOnline(ChiBiUser user) {
     if (user != null) {
       user.setLastonlinetime(System.currentTimeMillis());
       onlineSession.put(Integer.valueOf(user.getId()), user);
     }
   }
 
   public static ChiBiUser getChiBiPkUser(int roleid)
   {
     if (onlineSession.containsKey(Integer.valueOf(roleid))) {
       return (ChiBiUser)onlineSession.get(Integer.valueOf(roleid));
     }
     return null;
   }
 
   public static Enumeration getOnlineSessions() {
     return onlineSession.elements();
   }
 
   public static int getFightNum(int p1, int p2) {
     int num = 0;
     if (fightLogs.containsKey(p1 + "|" + p2))
       num = ((Integer)fightLogs.get(p1 + "|" + p2)).intValue();
     else if (fightLogs.containsKey(p2 + "|" + p1)) {
       num += ((Integer)fightLogs.get(p2 + "|" + p1)).intValue();
     }
 
     return num;
   }
 
   public static void increateFightNum(int p1, int p2) {
     if (fightLogs.containsKey(p1 + "|" + p2))
       fightLogs.put(p1 + "|" + p2, Integer.valueOf(((Integer)fightLogs.get(p1 + "|" + p2)).intValue() + 1));
     else if (fightLogs.containsKey(p2 + "|" + p1))
       fightLogs.put(p2 + "|" + p1, Integer.valueOf(((Integer)fightLogs.get(p2 + "|" + p1)).intValue() + 1));
     else
       fightLogs.put(p2 + "|" + p1, Integer.valueOf(1));
   }
 
   public static int getOnlineCount()
   {
     return onlineSession.size();
   }
 
   public static void terminateOnline(int key) {
     onlineSession.remove(Integer.valueOf(key));
   }
 
   public static void setFightid(int id) {
     fightid = id;
   }
 
   public static void setBeginTime(long bTime) {
     beginTime = bTime;
   }
 
   public static void setSendMessage(boolean b) {
     sendMessage = b;
   }
 
   public static String getFightStartLeavingTime() {
     return SanGuoUtil.getLeavingTime(Util.formatTime(beginTime, "yyyy-MM-dd HH:mm:ss"));
   }
 
   public static String getFightEndLeavingTime() {
     return SanGuoUtil.getLeavingTime(Util.formatTime(beginTime + lastTime * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));
   }
 
   public static boolean isOpen() {
     return (beginTime < System.currentTimeMillis()) && (System.currentTimeMillis() < beginTime + lastTime * 60 * 1000) && (fightid > 0);
   }
 
   public static boolean isFightEnd() {
     return System.currentTimeMillis() > beginTime + lastTime * 60 * 1000;
   }
 
   public static boolean isUpdateTime() {
     return beginTime == 0L;
   }
 
   public static int getChiBiFightid() {
     return fightid;
   }
 
   public static long getBeginTime() {
     return beginTime;
   }
 
   public static boolean isSendMessage() {
     return sendMessage;
   }
 
   public static ArrayList<ChiBiUser> getMySidePlayer(int side) {
     ArrayList list = new ArrayList();
     for (Enumeration e = getOnlineSessions(); e.hasMoreElements(); ) {
       ChiBiUser user = (ChiBiUser)e.nextElement();
       if ((user != null) && (user.getSide() == side) && (!user.isFight())) {
         list.add(user);
       }
     }
     return list;
   }
 
   public static ArrayList<ChiBiUser> getWaitPlayer(int side, int mylvl) {
     ArrayList list = new ArrayList();
     for (Enumeration e = getOnlineSessions(); e.hasMoreElements(); ) {
       ChiBiUser user = (ChiBiUser)e.nextElement();
       if ((user != null) && (user.getSide() == side) && (!user.isFight())) {
         list.add(user);
       }
     }
 
     Collections.sort(list, new ChiBiFightManager.1());
 
     return list;
   }
 
   public static ArrayList<ChiBiUser> getWaitPlayer(int side, int mylvl, int roleid)
   {
     ArrayList list = new ArrayList();
     for (Enumeration e = getOnlineSessions(); e.hasMoreElements(); ) {
       ChiBiUser user = (ChiBiUser)e.nextElement();
       if ((user != null) && (user.getSide() == side) && (!user.isFight()) && (getFightNum(roleid, user.getId()) < MAX_FIGHT_NUM_SIDES)) {
         list.add(user);
       }
     }
     return list;
   }
 
   public static ArrayList<ChiBiUser> getFightingPlayer() {
     ArrayList list = new ArrayList();
     for (Enumeration e = getOnlineSessions(); e.hasMoreElements(); ) {
       ChiBiUser user = (ChiBiUser)e.nextElement();
       if ((user != null) && (user.isFight())) {
         list.add(user);
       }
     }
     return list;
   }
 
   public static ArrayList<ChiBiUser> getFightingPlayer(int side) {
     ArrayList list = new ArrayList();
     for (Enumeration e = getOnlineSessions(); e.hasMoreElements(); ) {
       ChiBiUser user = (ChiBiUser)e.nextElement();
       if ((user != null) && (user.getSide() == side) && (user.isFight())) {
         list.add(user);
       }
     }
     return list;
   }
 
   public static int getWinJf(int failerD) {
     int jf = 0;
     switch (failerD) {
     case 0:
       jf = 1;
       break;
     case 1:
       jf = 5;
       break;
     case 2:
       jf = 3;
       break;
     case 3:
       jf = 2;
     }
 
     return jf;
   }
 
   public static int getFailJf(int winerlvl, int failerlvl) {
     if (failerlvl - winerlvl >= 10) {
       return 2;
     }
     return 1;
   }
 
   public static int getExpForWiner(int winerlvl, int failerlvl) {
     if (failerlvl - winerlvl >= 10) {
       return 2000;
     }
     return 1000;
   }
 
   public static int getExpForFailer() {
     return 500;
   }
 
   public static void prize() {
     String str = "";
     ArrayList allplayer = SanGuoLogic.getChiBiResult(fightid, 0, 13);
     int i = 0;
 
     if (SanGuoUtil.isTK()) {
       for (FightResult bean : allplayer) {
         i++; switch (i) {
         case 1:
           TempLogic.userAddGold(bean.getP1(), 2000, 26, 0, 0);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在大闹天宫中获得总战功第一名,得到2000金砖.");
           str = str + ",第一名" + bean.getName1() + ",获得2000金砖";
           break;
         case 2:
           TempLogic.userAddGold(bean.getP1(), 1500, 26, 0, 0);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在大闹天宫中获得总战功第二名,得到1500金砖.");
           str = str + ",第二名" + bean.getName1() + ",获得1500金砖";
           break;
         case 3:
           TempLogic.userAddGold(bean.getP1(), 1000, 26, 0, 0);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在大闹天宫中获得总战功第三名,得到1000金砖.");
           str = str + ",第三名" + bean.getName1() + ",获得1000金砖";
           break;
         default:
           TempLogic.userAddGold(bean.getP1(), 200, 26, 0, 0);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在大闹天宫中获得总战功第" + i + "名,得到200金砖.");
           str = str + "," + bean.getName1();
         }
       }
 
       str = str + "各获得200金砖.";
     } else {
       for (FightResult bean : allplayer) {
         i++; switch (i) {
         case 1:
           TempLogic.userAddGold(bean.getP1(), 200, 26, 0, 0);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在大闹天宫中获得总战功第一名,得到200金砖.");
           str = str + ",第一名" + bean.getName1() + ",获得200金砖";
           break;
         case 2:
           TempLogic.userAddGold(bean.getP1(), 150, 26, 0, 0);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在大闹天宫中获得总战功第二名,得到150金砖.");
           str = str + ",第二名" + bean.getName1() + ",获得150金砖";
           break;
         case 3:
           TempLogic.userAddGold(bean.getP1(), 100, 26, 0, 0);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在大闹天宫中获得总战功第三名,得到100金砖.");
           str = str + ",第三名" + bean.getName1() + ",获得100金砖";
           break;
         default:
           TempLogic.userAddGold(bean.getP1(), 20, 26, 0, 0);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在大闹天宫中获得总战功第" + i + "名,得到20金砖.");
           str = str + "," + bean.getName1();
         }
       }
 
       str = str + "各获得20金砖.";
     }
     ChatLogic.sendWordChat("大闹天宫总战功" + str);
     int winSide = 0;
     if (SanGuoLogic.getChiBiSieWinTimes(fightid, HUAGUOSHAN) > SanGuoLogic.getChiBiSieWinTimes(fightid, TIANBING)) {
       winSide = HUAGUOSHAN;
       str = "大闹天宫结束,花果山获得胜利.花果山";
     } else {
       winSide = TIANBING;
       str = "大闹天宫结束,天庭获得胜利.天庭";
     }
     if (winSide > 0)
     {
       i = 0;
       ArrayList winSidePlayer = SanGuoLogic.getChiBiResultBySide(fightid, winSide);
       for (FightResult bean : winSidePlayer) {
         i++;
         try {
           Session ses = Session.getSession(bean.getP1());
           int standarExp = 0; int lvl = 0;
           if (ses != null)
             lvl = User.getLvl(ses.getSid());
           else {
             lvl = User.loadUserRole(bean.getP1()).getLvl();
           }
           switch (i) {
           case 1:
             standarExp = SanGuoLogic.getStandarExp(lvl) * 200;
             str = str + "第一名" + bean.getName1() + ",获得" + standarExp + "经验值,";
             ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在大闹天宫获胜阵营中排第一名,获得" + standarExp + "经验值.");
             break;
           case 2:
             standarExp = SanGuoLogic.getStandarExp(lvl) * 150;
             str = str + "第二名" + bean.getName1() + ",获得" + standarExp + "经验值,";
             ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在大闹天宫获胜阵营中排第二名,获得" + standarExp + "经验值.");
             break;
           case 3:
             standarExp = SanGuoLogic.getStandarExp(lvl) * 100;
             str = str + "第三名" + bean.getName1() + ",获得" + standarExp + "经验值,";
             ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在大闹天宫获胜阵营中排第三名,获得" + standarExp + "经验值.");
             break;
           default:
             standarExp = SanGuoLogic.getStandarExp(lvl) * 50;
             ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在大闹天宫获胜阵营中排第" + i + "名,获得" + standarExp + "经验值.");
           }
 
           User.increateRoleExp(bean.getP1(), standarExp);
           if (ses != null)
             User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
         }
         catch (Exception e) {
           e.printStackTrace();
         }
       }
     }
     ChatLogic.sendWordChat(str);
     str = null;
     long skyid;
     if (SanGuoUtil.has_SEND_FEED)
     {
       ArrayList allplayer33 = SanGuoLogic.getChiBiResult(fightid, 0, 33);
       i = 0;
       for (FightResult bean : allplayer33) {
         i++;
         skyid = 0L;
         try {
           skyid = Long.parseLong(RoleDAO.getMerchantUserByRoleid(bean.getP1()));
         } catch (Exception e) {
           e.printStackTrace();
         }
         SkyFEED_Logic.addUserFeed(skyid, 8, "${fromSkyid}在${appName}" + SanGuoUtil.getSubarea_Name() + "'大闹天宫'中获得总战功第" + i + "名");
       }
 
     }
 
     ArrayList list = new ArrayList();
     ArrayList flist = new ArrayList();
     flist = SanGuoLogic.getChiBiPlayerFightCount3time(fightid);
     if (flist != null) {
       for (HD_send_cortege hd : flist) {
         if ((hd != null) && 
           (hd.getCount() >= 3) && 
           (CortegeLogic.checkUserCanGetCortege(hd.getRoleid()))) {
           list.add(Integer.valueOf(hd.getRoleid()));
         }
 
       }
 
       if ((list != null) && (list.size() > 0)) {
         int luck = rd.nextInt(list.size());
         int roleid = ((Integer)list.get(luck)).intValue();
         CortegeDAO.insertLuckeyUserGetCortege(roleid);
         for (Integer id : list) {
           Goods_Logic.userAddGoods(id.intValue(), 402, 1, 90);
           ChatLogic.addSystemMessage(id.intValue(), "恭喜您得到'请神符'一张，如果您够幸运，使用时默念'汉风保佑'就有机会获得金仙.如果您在活动结束后半个小时之内没有使用物品将消失.");
         }
       }
     }
   }
 
   public static void getDanaotiangong_Mode(ChiBiUser user, Session ses) {
     NPCBean npc = null;
     int npcid = 0;
     try {
       npcid = user.getNpcid();
     } catch (Exception e) {
       e.printStackTrace();
     }
     if (npcid != 0) {
       npc = NPCLogic.getNpcInfo(npcid);
       if ((npc != null) && 
         (User.getModeid(ses.getSid()) != npc.getResourceid())) {
         if (User.getMyModeid(ses.getSid()) == 0)
           User.getUserRole(ses.getSid()).setMymode(User.getModeid(ses.getSid()));
         else {
           User.getUserRole(ses.getSid()).setMymode(User.getMyModeid(ses.getSid()));
         }
         User.getUserRole(ses.getSid()).setModeid(npc.getResourceid());
         if ((npc.getName() != null) && (npc.getName().length() > 0)) {
           User.getUserRole(ses.getSid()).setBasename(user.getTempName());
         }
         if (SiteLogic.userSiteInfo.get(Integer.valueOf(ses.getRoleid())) != null) {
           ((SiteUserInfo)SiteLogic.userSiteInfo.get(Integer.valueOf(ses.getRoleid()))).setModeid(User.getModeid(ses.getSid()));
           ((SiteUserInfo)SiteLogic.userSiteInfo.get(Integer.valueOf(ses.getRoleid()))).setMymode(User.getMyModeid(ses.getSid()));
           ((SiteUserInfo)SiteLogic.userSiteInfo.get(Integer.valueOf(ses.getRoleid()))).setBasename(user.getTempName());
         }
       }
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.ChiBiFightManager
 * JD-Core Version:    0.6.2
 */