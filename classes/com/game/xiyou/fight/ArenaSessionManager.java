 package com.game.xiyou.fight;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ArenaUser;
 import com.game.xiyou.bean.FightResult;
 import com.game.xiyou.bean.HD_send_cortege;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.db.CortegeDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.sky_module.SkyFEED_Logic;
 import com.sjgo5.forum.Util;
 import com.sjgo5.wapportal.util.Tools;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Enumeration;
 import java.util.GregorianCalendar;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class ArenaSessionManager
 {
   private static Hashtable onlineSession = new Hashtable();
   private static Object lock = new Object();
   private static int arenaid;
   private static long beginTime;
   private static int lastTime = 60;
   public static boolean txbwdw = false;
   public static boolean hefu = false;
   private static boolean sendMessage;
   private static Random rd = new Random();
 
   public static int waitFight(String sid) {
     UserManager cache = User.getUserManagerCache(sid);
     ArenaUser user = null;
     if (isOpen()) {
       if (cache != null) {
         if (User.getLvl(sid) >= 15) {
           if (onlineSession.containsKey(Integer.valueOf(cache.getRoleId()))) {
             user = (ArenaUser)onlineSession.get(Integer.valueOf(cache.getRoleId()));
           }
           int fightCount = SanGuoLogic.getArenaPlayerFightCount(arenaid, cache.getRoleId());
           if (user != null) {
             user.setLastonlinetime(System.currentTimeMillis());
             if (fightCount >= 15) {
               terminateOnline(user.getId());
             }
           }
           else if (fightCount < 15) {
             user = new ArenaUser();
             user.setId(cache.getRoleId());
             user.setGrade(cache.getLvl());
             user.setName(cache.getName());
             user.setSid(sid);
             if (fightCount > 6) {
               user.setRandMatch(true);
             }
             putArenaOnline(user);
           } else {
             if (fightCount > 90)
             {
               return 9;
             }
 
             return 7;
           }
 
           if ((!user.isFight()) && (!User.isFight(sid))) {
             randMatchFight(user);
           }
           return user.isFight() ? 6 : 2;
         }
         return 5;
       }
 
       return 3;
     }
 
     return 1;
   }
 
   public static void autoFight()
   {
     if (isOpen()) {
       ArenaUser fightobject = null;
       for (Enumeration e1 = getOnlineSessions(); e1.hasMoreElements(); ) {
         ArenaUser user1 = (ArenaUser)e1.nextElement();
         fightobject = null;
         if ((!user1.isFight()) && (!user1.isRandMatch())) {
           for (Enumeration e2 = getOnlineSessions(); e2.hasMoreElements(); ) {
             ArenaUser user2 = (ArenaUser)e2.nextElement();
             if ((user1.getId() != user2.getId()) && (!user2.isFight()) && 
               (!SanGuoLogic.isPlayerArenaFight(arenaid, user1.getId(), user2.getId())) && (
               (fightobject == null) || (Math.abs(user1.getGrade() - user2.getGrade()) < Math.abs(user1.getGrade() - fightobject.getGrade())))) {
               fightobject = user2;
             }
 
           }
 
           if (fightobject != null) {
             PlayerPk fight = FightLogic.initPlayerArenaPK(user1.getSid(), fightobject.getSid());
             if (fight != null) {
               SanGuoLogic.increateAreaPlayerTimes(arenaid, user1.getId(), user1.getName());
               SanGuoLogic.increateAreaPlayerTimes(arenaid, fightobject.getId(), fightobject.getName());
               user1.setFight(true);
               fightobject.setFight(true);
             }
           }
         }
       }
     }
   }
 
   public static void randMatchFight(ArenaUser myuser) {
     if ((isOpen()) && (myuser.isRandMatch()))
       for (Enumeration e = getOnlineSessions(); e.hasMoreElements(); ) {
         ArenaUser onlineuser = (ArenaUser)e.nextElement();
         if ((myuser.getId() != onlineuser.getId()) && (!onlineuser.isFight()) && (onlineuser.isRandMatch()))
         {
           if (!SanGuoLogic.isPlayerArenaFight(arenaid, myuser.getId(), onlineuser.getId())) {
             PlayerPk fight = FightLogic.initPlayerArenaPK(myuser.getSid(), onlineuser.getSid());
             if (fight != null) {
               SanGuoLogic.increateAreaPlayerTimes(arenaid, myuser.getId(), myuser.getName());
               SanGuoLogic.increateAreaPlayerTimes(arenaid, onlineuser.getId(), onlineuser.getName());
               myuser.setFight(true);
               onlineuser.setFight(true);
             }
           }
         }
       }
   }
 
   public static void putArenaOnline(ArenaUser user)
   {
     if (user != null) {
       user.setLastonlinetime(System.currentTimeMillis());
       onlineSession.put(Integer.valueOf(user.getId()), user);
     }
   }
 
   public static ArenaUser getArenaPkUser(int roleid) {
     if (onlineSession.containsKey(Integer.valueOf(roleid))) {
       return (ArenaUser)onlineSession.get(Integer.valueOf(roleid));
     }
     return null;
   }
 
   public static Enumeration getOnlineSessions() {
     return onlineSession.elements();
   }
 
   public static int getOnlineCount()
   {
     return onlineSession.size();
   }
 
   public static void terminateOnline(int key) {
     onlineSession.remove(Integer.valueOf(key));
   }
 
   public static void setArenaid(int id) {
     arenaid = id;
   }
 
   public static void setBeginTime(long bTime) {
     beginTime = bTime;
   }
 
   public static void setSendMessage(boolean b) {
     sendMessage = b;
   }
 
   public static boolean showFightStartLeavingTime() {
     Calendar b = new GregorianCalendar();
     b.setTimeInMillis(beginTime);
     if (Calendar.getInstance().get(5) == b.get(5)) {
       return true;
     }
     return false;
   }
 
   public static String getFightStartLeavingTime() {
     return SanGuoUtil.getLeavingTime(Util.formatTime(beginTime, "yyyy-MM-dd HH:mm:ss"));
   }
 
   public static String getFightEndLeavingTime() {
     return SanGuoUtil.getLeavingTime(Util.formatTime(beginTime + lastTime * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));
   }
 
   public static boolean isOpen() {
     return (beginTime < System.currentTimeMillis()) && (System.currentTimeMillis() < beginTime + lastTime * 60 * 1000) && (arenaid > 0);
   }
 
   public static boolean isFightEnd() {
     return System.currentTimeMillis() > beginTime + lastTime * 60 * 1000;
   }
 
   public static boolean isUpdateTime() {
     return beginTime == 0L;
   }
 
   public static int getArenaid() {
     return arenaid;
   }
 
   public static long getBeginTime() {
     return beginTime;
   }
 
   public static boolean isSendMessage() {
     return sendMessage;
   }
 
   public static void prize() {
     int i = 0;
     String str = ""; String str1 = "";
 
     ArrayList list1 = SanGuoLogic.getRandArenaPlayer(arenaid);
     for (String[] player : list1) {
       i++; if (i <= 10) {
         str = str + player[1] + ",";
         ChatLogic.addSystemMessage(Tools.getInt(player[0]), "恭喜您，在" + arenaid + "期武神斗赛中您被抽到幸运奖,获得随机5级宝石一块奖励.");
         ArmingLogic.create_Rnd_stone_for_user(Tools.getInt(player[0]), 5, 14);
       } else {
         str = str + player[1] + ",";
         if (SanGuoUtil.isTK()) {
           ChatLogic.addSystemMessage(Tools.getInt(player[0]), "恭喜您，在" + arenaid + "期武神斗赛中您被抽到幸运奖,获得100金砖奖励.");
           TempLogic.userAddGold(Tools.getInt(player[0]), 100, 26, 0, 0);
         }
         else
         {
           ChatLogic.addSystemMessage(Tools.getInt(player[0]), "恭喜您，在" + arenaid + "期武神斗赛中您被抽到幸运奖,获得10金砖奖励.");
           TempLogic.userAddGold(Tools.getInt(player[0]), 10, 26, 0, 0);
         }
       }
     }
     ChatLogic.sendWordChat("获得武神斗幸运奖玩家:" + str);
     i = 0;
     str = "";
     str1 = "";
 
     String num = "";
     ArrayList list = SanGuoLogic.getAreanWin(arenaid, 0, 13);
     if (SanGuoUtil.isTK()) {
       for (FightResult bean : list) {
         i++; switch (i) {
         case 1:
           num = num + String.valueOf(bean.getNum());
           TempLogic.userAddGold(bean.getP1(), 2000, 26, 0, 0);
           ArmingLogic.create_Rnd_stone_for_user(bean.getP1(), 5, 14);
           SanGuoLogic.increatePlayerFightJf_1(arenaid, bean.getP1(), 4);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在" + arenaid + "期武神斗赛中获得冠军,得到2000金砖,随机5级宝石一块.");
           str = str + ",冠军" + bean.getName1() + ",获得2000金砖";
           break;
         case 2:
           num = num + String.valueOf(bean.getNum());
           TempLogic.userAddGold(bean.getP1(), 1500, 26, 0, 0);
           ArmingLogic.create_Rnd_stone_for_user(bean.getP1(), 5, 14);
           SanGuoLogic.increatePlayerFightJf_1(arenaid, bean.getP1(), 3);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在" + arenaid + "期武神斗赛中获得亚军,得到1500金砖,随机5级宝石一块.");
           str = str + ",亚军" + bean.getName1() + ",获得1500金砖";
           break;
         case 3:
           num = num + String.valueOf(bean.getNum());
           TempLogic.userAddGold(bean.getP1(), 1000, 26, 0, 0);
           ArmingLogic.create_Rnd_stone_for_user(bean.getP1(), 5, 14);
           SanGuoLogic.increatePlayerFightJf_1(arenaid, bean.getP1(), 2);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在" + arenaid + "期武神斗赛中获得季军,得到1000金砖,随机5级宝石一块.");
           str = str + ",季军" + bean.getName1() + ",获得1000金砖";
           break;
         default:
           TempLogic.userAddGold(bean.getP1(), 200, 26, 0, 0);
           SanGuoLogic.increatePlayerFightJf_1(arenaid, bean.getP1(), 1);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在" + arenaid + "期武神斗赛中您排名第" + i + ",获得200金砖奖励.");
           str1 = str1 + bean.getName1() + ",";
         }
       }
 
       ChatLogic.sendWordChat("获得武神斗第四至十三名玩家:" + str1 + "每人获得200金砖");
       ChatLogic.sendWordChat("武神斗比赛结束" + str);
     } else {
       for (FightResult bean : list) {
         i++; switch (i) {
         case 1:
           num = num + String.valueOf(bean.getNum());
           TempLogic.userAddGold(bean.getP1(), 200, 26, 0, 0);
           ArmingLogic.create_Rnd_stone_for_user(bean.getP1(), 5, 14);
           SanGuoLogic.increatePlayerFightJf_1(arenaid, bean.getP1(), 4);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在" + arenaid + "期武神斗赛中获得冠军,得到200金砖,随机5级宝石一块.");
           str = str + ",冠军" + bean.getName1() + ",获得200金砖";
           break;
         case 2:
           num = num + String.valueOf(bean.getNum());
           TempLogic.userAddGold(bean.getP1(), 150, 26, 0, 0);
           ArmingLogic.create_Rnd_stone_for_user(bean.getP1(), 5, 14);
           SanGuoLogic.increatePlayerFightJf_1(arenaid, bean.getP1(), 3);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在" + arenaid + "期武神斗赛中获得亚军,得到150金砖,随机5级宝石一块.");
           str = str + ",亚军" + bean.getName1() + ",获得150金砖";
           break;
         case 3:
           num = num + String.valueOf(bean.getNum());
           TempLogic.userAddGold(bean.getP1(), 100, 26, 0, 0);
           ArmingLogic.create_Rnd_stone_for_user(bean.getP1(), 5, 14);
           SanGuoLogic.increatePlayerFightJf_1(arenaid, bean.getP1(), 2);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在" + arenaid + "期武神斗赛中获得季军,得到100金砖,随机5级宝石一块.");
           str = str + ",季军" + bean.getName1() + ",获得100金砖";
           break;
         default:
           TempLogic.userAddGold(bean.getP1(), 20, 26, 0, 0);
           SanGuoLogic.increatePlayerFightJf_1(arenaid, bean.getP1(), 1);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您，在" + arenaid + "期武神斗赛中您排名第" + i + ",获得20金砖奖励.");
           str1 = str1 + bean.getName1() + ",";
         }
       }
 
       ChatLogic.sendWordChat("获得武神斗第四至十三名玩家:" + str1 + "每人获得20金砖");
       ChatLogic.sendWordChat("武神斗比赛结束" + str);
     }
     str = null;
     str1 = null;
     long skyid;
     if (SanGuoUtil.has_SEND_FEED)
     {
       ArrayList list33 = SanGuoLogic.getAreanWin(arenaid, 0, 33);
       i = 0;
       for (FightResult bean : list33) {
         i++;
         skyid = 0L;
         try {
           skyid = Long.parseLong(RoleDAO.getMerchantUserByRoleid(bean.getP1()));
         } catch (Exception e) {
           e.printStackTrace();
         }
         SkyFEED_Logic.addUserFeed(skyid, 8, "${fromSkyid}在${appName}" + SanGuoUtil.getSubarea_Name() + "'" + arenaid + "期武神斗赛'中获得第" + i + "名");
       }
 
     }
 
     ArrayList slist = new ArrayList();
     ArrayList flist = new ArrayList();
     flist = SanGuoLogic.getArenaPlayerFightCount3time(arenaid);
     if (flist != null) {
       for (HD_send_cortege hd : flist) {
         if ((hd != null) && 
           (hd.getCount() >= 3) && 
           (CortegeLogic.checkUserCanGetCortege(hd.getRoleid()))) {
           slist.add(Integer.valueOf(hd.getRoleid()));
         }
 
       }
 
       if ((slist != null) && (slist.size() > 0)) {
         int luck = rd.nextInt(slist.size());
         int roleid = ((Integer)slist.get(luck)).intValue();
         CortegeDAO.insertLuckeyUserGetCortege(roleid);
         for (Integer id : slist) {
           Goods_Logic.userAddGoods(id.intValue(), 402, 1, 90);
           ChatLogic.addSystemMessage(id.intValue(), "恭喜您得到'请神符'一张，如果您够幸运，使用时默念'汉风保佑'就有机会获得金仙.如果您在活动结束后半个小时之内没有使用物品将消失.");
         }
       }
     }
   }
 
   public static int getFailExp(int winplayer, int failplayer)
   {
     try
     {
       ArenaUser user1 = getArenaPkUser(winplayer);
       ArenaUser user2 = getArenaPkUser(failplayer);
       if ((user1.getGrade() > user2.getGrade()) || (user2.getGrade() - user1.getGrade() < 10)) {
         return 500;
       }
       return 200;
     } catch (Exception e) {
     }
     return 200;
   }
 
   public static int getWinExp(int winplayer, int failplayer)
   {
     try {
       ArenaUser user1 = getArenaPkUser(winplayer);
       ArenaUser user2 = getArenaPkUser(failplayer);
       if ((user1.getGrade() > user2.getGrade()) || (user2.getGrade() - user1.getGrade() < 10)) {
         return 1000;
       }
       return 2000;
     } catch (Exception e) {
     }
     return 1000;
   }
 
   public static int getJf(int winplayer, int failplayer)
   {
     return 1;
   }
 
   public static int getFailJf(int winplayer, int failplayer)
   {
     try
     {
       ArenaUser user1 = getArenaPkUser(winplayer);
       ArenaUser user2 = getArenaPkUser(failplayer);
       if ((user1.getGrade() > user2.getGrade()) || (user2.getGrade() - user1.getGrade() < 10)) {
         return 1;
       }
       return 2;
     } catch (Exception e) {
     }
     return 2;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.ArenaSessionManager
 * JD-Core Version:    0.6.2
 */