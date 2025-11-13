 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MAF_Player;
 import com.game.xiyou.bean.MatchSchedule;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.MAF_Single_DAO;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.db.TitleDAO;
 import com.game.xiyou.pay.JinQuanService;
 import com.game.xiyou.sky_module.RequestProcess;
 import com.game.xiyou.sky_module.SanguoResponse;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.forum.Util;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Collections;
 import java.util.Comparator;
 import java.util.Date;
 import java.util.GregorianCalendar;
 import java.util.Hashtable;
 import java.util.List;
 import java.util.Random;
 
 public class MAF_Single_Logic
 {
   private static int match_id;
   private static long startTime;
   private static long endTime;
   private static long refreshMsgTime;
   private static boolean initFlag = false;
   private static boolean startMsgFlag = false;
   private static boolean initMasterPlayerFlag = false;
   private static boolean initLocalPlayersFlag = false;
   private static MatchSchedule schedule = null;
   public static final int ACT_TYPE_ENTER = 1;
   public static final int ACT_TYPE_PRIZE = 2;
   public static final int TITLE_ID_NO1 = 52;
   private static Hashtable<Integer, Integer> localPlayers = new Hashtable();
 
   private static String get_prize = "";
 
   public static void init()
   {
     if (!SanGuoUtil.has_MAF_Single)
     {
       return;
     }
 
     if (initFlag)
     {
       return;
     }
 
     SubAreaLogic.loadSubArea();
 
     schedule = MAF_Logic.getArenaSchedule(1);
     if ((schedule == null) || (schedule.getId() == 0))
     {
       System.out.println("MAF CLIENT DEBUG:MAF_Signle_Logic.init:getArenaSchedule failed.");
       return;
     }
 
     setMatchId(schedule.getId());
     setStartTime(schedule.getBegin().getTime() + schedule.getDeviation());
     setEndTime(schedule.getEnd().getTime() + schedule.getDeviation());
 
     initFlag = true;
   }
 
   public static void run()
   {
     if (!SanGuoUtil.has_MAF_Single)
     {
       return;
     }
 
     if (isMatchEnd())
     {
       resetMatch();
       return;
     }
 
     initLocalPlayers();
 
     if (isInsertMasterPlayerTime())
     {
       insertMasterPlayer();
       insertMasterPlayerBrief();
       clearPlayerTitle(7);
     }
 
     sendMessage();
   }
 
   public static void sendMessage()
   {
     if (!isRunning())
     {
       return;
     }
 
     if (!startMsgFlag)
     {
       ChatLogic.broadcastOnlinePlayer(20, 200, "'乾坤武斗大会'开始.");
       startMsgFlag = true;
     }
 
     if (isTimeRefreshMsg())
     {
       int iCnt = 0;
       int iTimes = 0;
       Integer playerOrder = Integer.valueOf(0);
       String strRank = null;
       String strTitle = null;
       MAF_Player player = null;
 
       if (schedule == null)
       {
         return;
       }
 
       terminateRankingList(schedule.getTimes());
       ArrayList list = getRankingList(schedule.getTimes());
       if ((list == null) || (list.size() == 0))
       {
         return;
       }
 
       if (list.size() < 100)
       {
         iTimes = list.size();
       }
       else
       {
         iTimes = 100;
       }
 
       for (iCnt = 0; iCnt < iTimes; iCnt++)
       {
         player = (MAF_Player)list.get(iCnt);
         if (player != null)
         {
           if (player.getSubAreaId() == SanGuoUtil.getSubAreaId())
           {
             if (player.getSum_times() >= 5)
             {
               playerOrder = (Integer)localPlayers.get(Integer.valueOf(player.getId()));
               if (playerOrder == null)
               {
                 System.out.println("MAF CLIENT SERVER:MAF Single_Logic.sendMessage:get local player failed.roleid = " + player.getId());
               }
               else if (iCnt + 1 <= playerOrder.intValue())
               {
                 Integer iTmp = new Integer(iCnt + 1);
                 localPlayers.remove(Integer.valueOf(player.getId()));
                 localPlayers.put(Integer.valueOf(player.getId()), iTmp);
 
                 if (iCnt < 10)
                 {
                   strRank = "十";
                   strTitle = "威名响彻天下";
                 }
                 else if (iCnt < 30)
                 {
                   strRank = "三十";
                   strTitle = "冲击天下强者";
                 }
                 else if (iCnt < 50)
                 {
                   strRank = "五十";
                   strTitle = "冲击天下高手";
                 }
                 else
                 {
                   strRank = "一百";
                   strTitle = "冲击天下百强";
                 }
 
                 ChatLogic.addAreaChat(1, 1000, "系统", "恭喜本区" + player.getName() + "大胜乾坤武斗大会大会中闯入前" + strRank + "名," + strTitle + ",为本区争光添彩!");
               }
             }
           }
         }
       }
     }
   }
 
   public static int getMatchID() { return match_id; }
 
 
   private static void setMatchId(int id)
   {
     match_id = id;
   }
 
   public static int getServer()
   {
     if (schedule == null)
     {
       return 0;
     }
 
     return schedule.getServer();
   }
 
   public static long getRefreshTime()
   {
     return refreshMsgTime;
   }
 
   public static long getStartTime()
   {
     return startTime;
   }
 
   private static void setStartTime(long bTime)
   {
     startTime = bTime;
   }
 
   public static boolean isRunning()
   {
     if ((System.currentTimeMillis() < startTime) || (System.currentTimeMillis() > endTime) || (0L == startTime) || (schedule == null) || (schedule.getId() == 0))
     {
       return false;
     }
 
     return true;
   }
 
   public static boolean isInsertMasterPlayerTime()
   {
     if (initMasterPlayerFlag)
     {
       return false;
     }
 
     if (System.currentTimeMillis() < startTime - 61200000L)
     {
       return false;
     }
 
     initMasterPlayerFlag = true;
     return true;
   }
 
   public static boolean isStartDate()
   {
     Calendar b = new GregorianCalendar();
 
     b.setTimeInMillis(startTime);
     if ((Calendar.getInstance().get(1) == b.get(1)) && (Calendar.getInstance().get(2) == b.get(2)) && 
       (Calendar.getInstance().get(5) == b.get(5)))
     {
       return true;
     }
 
     return false;
   }
 
   public static boolean isStartWeek()
   {
     Calendar b = new GregorianCalendar();
 
     b.setTimeInMillis(startTime);
     if ((Calendar.getInstance().get(1) == b.get(1)) && (Calendar.getInstance().get(2) == b.get(2)) && 
       (Calendar.getInstance().get(8) == b.get(8)))
     {
       return true;
     }
 
     return false;
   }
 
   public static boolean isStartMonth()
   {
     Calendar b = new GregorianCalendar();
 
     b.setTimeInMillis(startTime);
     if ((Calendar.getInstance().get(1) == b.get(1)) && (Calendar.getInstance().get(2) == b.get(2)))
     {
       return true;
     }
 
     return false;
   }
 
   public static boolean isShowIndex()
   {
     Calendar b = new GregorianCalendar();
 
     if ((schedule == null) || (schedule.getId() == 0))
     {
       return false;
     }
 
     b.setTimeInMillis(startTime);
     if (Calendar.getInstance().get(1) != b.get(1))
     {
       return false;
     }
 
     if (Calendar.getInstance().get(6) >= b.get(6) - 1)
     {
       return true;
     }
 
     if ((Calendar.getInstance().get(2) == b.get(2) - 2) && (Calendar.getInstance().get(5) <= b.get(5) + 5))
     {
       return true;
     }
 
     return false;
   }
 
   public static boolean isTimeRefreshMsg()
   {
     if (System.currentTimeMillis() < refreshMsgTime)
     {
       return false;
     }
 
     refreshMsgTime = System.currentTimeMillis() + 600000L;
     return true;
   }
 
   public static boolean isPlayerQualified(int roleid)
   {
     int iCnt = 0;
     Calendar c = Calendar.getInstance();
     int year = c.get(1);
     int month = c.get(2) + 1;
 
     if (1 == SanGuoUtil.getSubAreaId())
     {
       if ((roleid == 520146) || (roleid == 107683))
       {
         return true;
       }
     }
 
     if (1 == month)
     {
       year--;
       month = 12;
     }
     else
     {
       month--;
     }
     ArrayList list = SanGuoLogic.getArenaPlayerMonthWinForMAF(year, month);
 
     if ((list == null) || (list.size() == 0))
     {
       return false;
     }
 
     for (MAF_Player player : list)
     {
       iCnt++;
       if (getCurMatchMode() == 0 ? 
         iCnt > 50 : 
         iCnt > 100)
       {
         break;
       }
 
       if (player.getId() == roleid)
       {
         return true;
       }
     }
 
     return false;
   }
 
   public static String getStartLeavingTime()
   {
     String str = new String();
 
     if (isRunning())
     {
       str = "活动正在进行";
     }
     else if (schedule != null)
     {
       str = "距开始还有:" + SanGuoUtil.getLeavingTime(Util.formatTime(startTime, "yyyy-MM-dd HH:mm:ss"));
     }
 
     return str;
   }
 
   public static long getEndTime()
   {
     return endTime;
   }
 
   private static boolean isMatchEnd()
   {
     if ((0L != startTime) && (System.currentTimeMillis() > endTime))
     {
       return true;
     }
     return false;
   }
 
   private static void setEndTime(long bTime)
   {
     endTime = bTime;
   }
 
   public static int getCurMatchTimes()
   {
     if (schedule == null)
     {
       return 0;
     }
 
     return schedule.getTimes();
   }
 
   public static int getCurMatchRnd()
   {
     if (schedule == null)
     {
       return 0;
     }
 
     return schedule.getRnd();
   }
 
   public static int getCurMatchMode()
   {
     if (schedule == null)
     {
       return 0;
     }
 
     return schedule.getGame_mode();
   }
 
   public static int getCurMatchState()
   {
     if (schedule == null)
     {
       return 0;
     }
 
     return schedule.getState();
   }
 
   public static boolean allowPrize(int roleid)
   {
     String ur_name = TempLogic.getUserName(roleid);
 
     if (schedule == null)
     {
       return false;
     }
 
     if (1 == schedule.getState())
     {
       return false;
     }
 
     MAF_Player player = getWinner(schedule.getTimes() - 1, roleid);
     if ((player == null) || (ur_name == null) || (player.getOrder() == 0))
     {
       return false;
     }
 
     if (1 == player.getAwarded())
     {
       return false;
     }
 
     return true;
   }
 
   public static void prize(int roleid, SanguoResponse rps, GLN_Page_Pack gpPack)
   {
     int iMoney = 0;
     int iOrder = 0;
     int iTitleNo = 0;
     int kc = 0;
     int gid = 0;
     Random rnd = new Random();
     String strTitle = null;
     String strMsg = "";
     String ur_name = TempLogic.getUserName(roleid);
 
     if (schedule == null)
     {
       return;
     }
 
     synchronized (get_prize) {
       MAF_Player player = getWinner(schedule.getTimes() - 1, roleid);
       if (player == null)
       {
         System.out.println("MAF SERVER DEBUG:MAF_Single_Logic.prize:get winner failed. roleid " + roleid);
         return;
       }
 
       if (1 == player.getAwarded()) {
         return;
       }
       MAF_Logic.updateMasterPlayerAwarded(1, schedule.getTimes() - 1, schedule.getGame_mode(), roleid);
       terminateWinnerList(schedule.getTimes() - 1);
 
       iOrder = player.getOrder();
       strMsg = "恭喜" + ur_name + "在第" + (schedule.getTimes() - 1) + "届乾坤武斗大会中获得第" + iOrder + "名,获得";
       if (1 == iOrder)
       {
         iMoney = 30000;
         TempLogic.userAddGold(roleid, iMoney, 61, 0, 0);
         strMsg = strMsg + iMoney + "金砖";
 
         ArmingLogic.create_Rnd_stone_for_user(roleid, 10, 11);
         strMsg = strMsg + ",10级宝石";
       }
       else if (2 == iOrder)
       {
         iMoney = 20000;
         TempLogic.userAddGold(roleid, iMoney, 61, 0, 0);
         strMsg = strMsg + iMoney + "金砖";
 
         ArmingLogic.create_Rnd_stone_for_user(roleid, 10, 11);
         strMsg = strMsg + ",10级宝石";
       }
       else if (3 == iOrder)
       {
         iMoney = 10000;
         TempLogic.userAddGold(roleid, iMoney, 61, 0, 0);
         strMsg = strMsg + iMoney + "金砖";
 
         ArmingLogic.create_Rnd_stone_for_user(roleid, 10, 11);
         strMsg = strMsg + ",10级宝石";
       }
       else if ((iOrder >= 4) && (iOrder <= 16))
       {
         iMoney = 5000;
         TempLogic.userAddGold(roleid, iMoney, 61, 0, 0);
         strMsg = strMsg + iMoney + "金砖";
 
         ArmingLogic.create_Rnd_stone_for_user(roleid, 9, 11);
         strMsg = strMsg + ",9级宝石";
       }
       else if ((iOrder >= 17) && (iOrder <= 32))
       {
         iMoney = 2000;
         TempLogic.userAddGold(roleid, iMoney, 61, 0, 0);
         strMsg = strMsg + iMoney + "金砖";
 
         ArmingLogic.create_Rnd_stone_for_user(roleid, 8, 11);
         strMsg = strMsg + ",8级宝石";
       }
       else if (isLuckyPlayer(roleid))
       {
         iMoney = 2000;
         TempLogic.userAddGold(roleid, iMoney, 61, 0, 0);
         strMsg = "恭喜" + ur_name + "在第" + (schedule.getTimes() - 1) + "届乾坤武斗大会中获得幸运奖" + iMoney + "金砖";
       }
 
       if (iOrder <= 128)
       {
         if (iOrder <= 10)
         {
           iTitleNo = iOrder;
         }
         if ((iOrder >= 11) && (iOrder <= 32))
         {
           iTitleNo = 11;
         }
         if ((iOrder >= 33) && (iOrder <= 64))
         {
           iTitleNo = 12;
         }
         if ((iOrder >= 65) && (iOrder <= 128))
         {
           iTitleNo = 13;
         }
         strTitle = TitleLogic.getTitleName(52 + iTitleNo - 1);
         if (strTitle == null)
         {
           RequestProcess.sendMsgBox(rps, "数据计算中,请稍候领取奖励");
           return;
         }
 
       }
 
       int count = SanGuoLogic.getStandarExp(player.getLvl()) * (player.getSum_win_cnt() * 20 + (player.getSum_times() - player.getSum_win_cnt() * 10));
       if (count > 0)
       {
         User.increateRoleExp(roleid, count);
         User.reloadUserRole(roleid);
         User.playerUpgradeOffline(roleid);
         User.reloadUserRole(roleid);
         strMsg = strMsg + "," + count + "经验";
       }
 
       ChatLogic.sendWordChat(strMsg);
       ChatLogic.addSystemMessage(roleid, strMsg);
       RequestProcess.sendMsgBox(rps, strMsg);
     }
   }
 
   public static void prizeFor2011_1_2_3Day(long skyid, int roleid, SanguoResponse rps, GLN_Page_Pack gpPack)
   {
     int iMoney = 0;
     int iOrder = 0;
     int iTitleNo = 0;
     String strTitle = null;
     String strMsg = ""; String wordMsg = "";
     String ur_name = TempLogic.getUserName(roleid);
 
     if (schedule == null) {
       return;
     }
 
     MAF_Player player = getWinner(schedule.getTimes() - 1, roleid);
     if (player == null) {
       System.out
         .println("MAF SERVER DEBUG:MAF_Single_Logic.prize:get winner failed. roleid " + 
         roleid);
       return;
     }
 
     if (1 == player.getAwarded()) {
       return;
     }
     iOrder = player.getOrder();
     if (iOrder == 1) {
       strMsg = "获得2012年第一届天下第一比武冠军！获得现金大奖一万元！请联系客服领取！";
       wordMsg = "获得2012年第一届天下第一比武冠军！获得现金大奖一万元！";
     } else if (iOrder == 2) {
       strMsg = "获得2012年第一届天下第一比武亚军！获得现金大奖五千元！请联系客服领取！";
       wordMsg = "获得2012年第一届天下第一比武亚军！获得现金大奖五千元！";
     } else if (iOrder == 3) {
       strMsg = "获得2012年第一届天下第一比武季军！获得现金大奖两千元！请联系客服领取！";
       wordMsg = "获得2012年第一届天下第一比武季军！获得现金大奖两千元！";
     } else if ((iOrder >= 4) && (iOrder <= 10)) {
       strMsg = "获得2012年第一届天下第一比武第" + iOrder + "名！获得现金大奖一千元！请联系客服领取！";
       wordMsg = "获得2012年第一届天下第一比武第" + iOrder + "名！获得现金大奖一千元！";
     } else if ((iOrder >= 11) && (iOrder <= 30)) {
       strMsg = "获得2012年第一届天下第一比武第" + iOrder + "名！获得现金大奖五百元！请联系客服领取！";
       wordMsg = "获得2012年第一届天下第一比武第" + iOrder + "名！获得现金大奖五百元！";
     } else if ((iOrder >= 31) && (iOrder <= 100)) {
       strMsg = "在2012年第一届天下第一比武中获得优异成绩！获得200元冒泡卡！请到您的物品列表查看使用！";
       wordMsg = "在2012年第一届天下第一比武中获得优异成绩！获得200元冒泡卡！";
 
       if (SanGuoDAO.insertMPCard_12_1_2_3_txdy__Log(skyid, roleid, ur_name, 100)) {
         Goods_Logic.userAddGoods(roleid, 358, 1, 90);
       }
       if (SanGuoDAO.insertMPCard_12_1_2_3_txdy__Log(skyid, roleid, ur_name, 101))
         Goods_Logic.userAddGoods(roleid, 357, 1, 90);
     }
     else if ((iOrder >= 101) && (iOrder <= 500)) {
       strMsg = "在2012年第一届天下第一比武中获得优异成绩！获得100元冒泡卡！请到您的物品列表查看使用！";
       wordMsg = "在2012年第一届天下第一比武中获得优异成绩！获得100元冒泡卡！";
 
       if (SanGuoDAO.insertMPCard_12_1_2_3_txdy__Log(skyid, roleid, ur_name, 100))
         Goods_Logic.userAddGoods(roleid, 358, 1, 90);
     }
     else if ((iOrder >= 501) && (iOrder <= 1000)) {
       strMsg = "在2012年第一届天下第一比武中获得优异成绩！获得50元冒泡卡！请到您的物品列表查看使用！";
       wordMsg = "在2012年第一届天下第一比武中获得优异成绩！获得50元冒泡卡！";
 
       if (SanGuoDAO.insertMPCard_12_1_2_3_txdy__Log(skyid, roleid, ur_name, 50)) {
         Goods_Logic.userAddGoods(roleid, 356, 1, 90);
       }
     }
 
     if ((iOrder > 32) && 
       (isLuckyPlayer(roleid))) {
       iMoney = 2000;
       TempLogic.userAddGold(roleid, iMoney, 61, 0, 0);
       if (iOrder > 1000) {
         strMsg = "在第" + (schedule.getTimes() - 1) + 
           "届乾坤武斗大会中获得幸运奖" + iMoney + "金砖";
         wordMsg = "在第" + (schedule.getTimes() - 1) + 
           "届乾坤武斗大会中获得幸运奖" + iMoney + "金砖";
       } else {
         strMsg = strMsg + ",获得幸运奖" + iMoney + "金砖";
         wordMsg = wordMsg + ",获得幸运奖" + iMoney + "金砖";
       }
 
     }
 
     if (iOrder <= 128) {
       if (iOrder <= 10) {
         iTitleNo = iOrder;
       }
       if ((iOrder >= 11) && (iOrder <= 32)) {
         iTitleNo = 11;
       }
       if ((iOrder >= 33) && (iOrder <= 64)) {
         iTitleNo = 12;
       }
       if ((iOrder >= 65) && (iOrder <= 128)) {
         iTitleNo = 13;
       }
       strTitle = TitleLogic.getTitleName(52 + iTitleNo - 1);
       if (strTitle == null) {
         RequestProcess.sendMsgBox(rps, "数据计算中,请稍候领取奖励");
         return;
       }
 
       TitleLogic.increateUserTitle(roleid, 52 + iTitleNo - 1);
     }
 
     if (player.getLvl() < User.getPlayerLvlLimit(roleid, player.getRoletype())) {
       int count = SanGuoLogic.getStandarExp(player.getLvl()) * (
         player.getSum_win_cnt() * 20 + (player.getSum_times() - player
         .getSum_win_cnt() * 10));
       if (count > 0) {
         User.increateRoleExp(roleid, count);
         User.reloadUserRole(roleid);
         User.playerUpgradeOffline(roleid);
         User.reloadUserRole(roleid);
         strMsg = strMsg + "获得" + count + "经验";
         wordMsg = wordMsg + "获得" + count + "经验";
       }
     } else {
       int count = SanGuoLogic.getStandarExp(player.getLvl()) * (
         player.getSum_win_cnt() * 20 + (player.getSum_times() - player
         .getSum_win_cnt() * 10));
       if ((count > 0) && 
         (TransformLogic.addTransformTQExp(roleid, player.getRoletype(), count) > 0)) {
         strMsg = strMsg + "获得" + count + "经验";
         wordMsg = wordMsg + "获得" + count + "经验";
       }
     }
 
     MAF_Logic.updateMasterPlayerAwarded(1, schedule.getTimes() - 1, schedule.getGame_mode(), roleid);
     terminateWinnerList(schedule.getTimes() - 1);
     ChatLogic.sendWordChat("恭喜" + ur_name + strMsg);
     ChatLogic.addSystemMessage(roleid, "恭喜您" + strMsg);
     RequestProcess.sendMsgBox(rps, "恭喜您" + strMsg);
   }
 
   public static void prizeForSkyKuaNian2017(long skyid, int roleid, SanguoResponse rps, GLN_Page_Pack gpPack)
   {
     int iMoney = 0;
     int iOrder = 0;
     int times = schedule.getTimes();
     String strMsg = ""; String wordMsg = "";
     String ur_name = TempLogic.getUserName(roleid);
 
     if (schedule == null) {
       return;
     }
 
     synchronized (get_prize) {
       MAF_Player player = getWinner(times - 1, roleid);
       if (player == null) {
         System.out
           .println("MAF SERVER DEBUG:MAF_Single_Logic.prize:get winner failed. roleid " + 
           roleid);
         return;
       }
 
       if (player.getLastUpdateTime() < 1483200000000L) {
         return;
       }
 
       if (1 == player.getAwarded()) {
         return;
       }
       iOrder = player.getOrder();
       if (iOrder == 1) {
         strMsg = "获得2017年第一届乾坤斗法冠军！获得现金大奖二千元！7天内客服会跟您联系发奖，请您耐心等待！";
         wordMsg = "获得2017年第一届乾坤斗法冠军！获得现金大奖二千元！";
       } else if (iOrder == 2) {
         strMsg = "获得2017年第一届乾坤斗法亚军！获得现金大奖一千元！7天内客服会跟您联系发奖，请您耐心等待！";
         wordMsg = "获得2017年第一届乾坤斗法亚军！获得现金大奖一千元！";
       } else if (iOrder == 3) {
         strMsg = "获得2017年第一届乾坤斗法季军！获得现金大奖五百元！7天内客服会跟您联系发奖，请您耐心等待！";
         wordMsg = "获得2017年第一届乾坤斗法季军！获得现金大奖五百元！";
       } else if ((iOrder >= 4) && (iOrder <= 10)) {
         strMsg = "获得2017年第一届乾坤斗法第" + iOrder + "名！获得三百元汉风券奖励！7天内客服会跟您联系发奖，请您耐心等待！";
         wordMsg = "获得2017年第一届乾坤斗法第" + iOrder + "名！获得三百元汉风券奖励！";
         JinQuanService.addJinquanForKefu(roleid, 100);
         JinQuanService.addJinquanForKefu(roleid, 100);
         JinQuanService.addJinquanForKefu(roleid, 100);
       } else if ((iOrder >= 11) && (iOrder <= 30)) {
         strMsg = "获得2017年第一届乾坤斗法第" + iOrder + "名！获得二百元汉风券奖励！7天内客服会跟您联系发奖，请您耐心等待！";
         wordMsg = "获得2017年第一届乾坤斗法第" + iOrder + "名！获得二百元汉风券奖励！";
         JinQuanService.addJinquanForKefu(roleid, 100);
         JinQuanService.addJinquanForKefu(roleid, 100);
       } else if ((iOrder >= 31) && (iOrder <= 100)) {
         strMsg = "在2017年第一届乾坤斗法中获得优异成绩！获得一百元汉风券奖励！7天内客服会跟您联系发奖，请您耐心等待！";
         wordMsg = "在2017年第一届乾坤斗法中获得优异成绩！获得一百元汉风券奖励！";
         JinQuanService.addJinquanForKefu(roleid, 100);
       } else if ((iOrder >= 101) && (iOrder <= 500)) {
         strMsg = "在2017年第一届乾坤斗法中获得优异成绩！获得二十元汉风券奖励！7天内客服会跟您联系发奖，请您耐心等待！";
         wordMsg = "在2017年第一届乾坤斗法中获得优异成绩！获得二十元砖汉风券奖励！";
         JinQuanService.addJinquanForKefu(roleid, 10);
         JinQuanService.addJinquanForKefu(roleid, 10);
       }
 
       if ((iOrder > 500) && 
         (isLuckyPlayer(roleid))) {
         iMoney = 2000;
         TempLogic.userAddGold(roleid, iMoney, 61, 0, 0);
         strMsg = strMsg + ",获得幸运奖" + iMoney + "金砖";
         wordMsg = wordMsg + ",获得幸运奖" + iMoney + "金砖";
       }
 
       int count = SanGuoLogic.getStandarExp(player.getLvl()) * (player.getSum_win_cnt() * 20 + (player.getSum_times() - player.getSum_win_cnt() * 10));
       if (count > 0)
       {
         User.increateRoleExp(roleid, count);
         User.reloadUserRole(roleid);
         User.playerUpgradeOffline(roleid);
         User.reloadUserRole(roleid);
         strMsg = strMsg + "," + count + "经验";
       }
 
       MAF_Logic.updateMasterPlayerAwarded(1, times - 1, schedule.getGame_mode(), roleid);
       terminateWinnerList(schedule.getTimes() - 1);
       ChatLogic.sendWordChat("恭喜" + ur_name + wordMsg);
       ChatLogic.addSystemMessage(roleid, "恭喜您" + strMsg);
       RequestProcess.sendMsgBox(rps, "恭喜您" + strMsg);
     }
   }
 
   public static void prizeForZYKuaNian2017(long skyid, int roleid, SanguoResponse rps, GLN_Page_Pack gpPack)
   {
     int iMoney = 0;
     int iOrder = 0;
     int times = schedule.getTimes();
     String strMsg = ""; String wordMsg = "";
     String ur_name = TempLogic.getUserName(roleid);
 
     if (schedule == null) {
       return;
     }
     synchronized (get_prize) {
       MAF_Player player = getWinner(times - 1, roleid);
       if (player == null) {
         System.out
           .println("MAF SERVER DEBUG:MAF_Single_Logic.prize:get winner failed. roleid " + 
           roleid);
         return;
       }
 
       if (player.getLastUpdateTime() < 1483200000000L) {
         return;
       }
 
       if (1 == player.getAwarded()) {
         return;
       }
       iOrder = player.getOrder();
       if (iOrder == 1) {
         strMsg = "获得2017年第一届乾坤斗法冠军！获得现金大奖二千元！7天内客服会跟您联系发奖，请您耐心等待！";
         wordMsg = "获得2017年第一届乾坤斗法冠军！获得现金大奖二千元！";
       } else if (iOrder == 2) {
         strMsg = "获得2017年第一届乾坤斗法亚军！获得一千元汉风券！7天内客服会跟您联系发奖，请您耐心等待！";
         wordMsg = "获得2017年第一届乾坤斗法亚军！获得一千元汉风券！";
       } else if (iOrder == 3) {
         strMsg = "获得2017年第一届乾坤斗法季军！获得五百元汉风券！7天内客服会跟您联系发奖，请您耐心等待！";
         wordMsg = "获得2017年第一届乾坤斗法季军！获得五百元汉风券！";
       } else if ((iOrder >= 4) && (iOrder <= 10)) {
         strMsg = "获得2017年第一届乾坤斗法第" + iOrder + "名！获得三百元汉风券！7天内客服会跟您联系发奖，请您耐心等待！";
         wordMsg = "获得2017年第一届乾坤斗法第" + iOrder + "名！获得三百元汉风券！";
         JinQuanService.addJinquanForKefu(roleid, 100);
         JinQuanService.addJinquanForKefu(roleid, 100);
         JinQuanService.addJinquanForKefu(roleid, 100);
       } else if ((iOrder >= 11) && (iOrder <= 30)) {
         strMsg = "获得2017年第一届乾坤斗法第" + iOrder + "名！获得二百元汉风券！7天内客服会跟您联系发奖，请您耐心等待！";
         wordMsg = "获得2017年第一届乾坤斗法第" + iOrder + "名！获得二百元汉风券！";
         JinQuanService.addJinquanForKefu(roleid, 100);
         JinQuanService.addJinquanForKefu(roleid, 100);
       } else if ((iOrder >= 31) && (iOrder <= 100)) {
         strMsg = "在2017年第一届乾坤斗法中获得优异成绩！获得一百元汉风券！7天内客服会跟您联系发奖，请您耐心等待！";
         wordMsg = "在2017年第一届乾坤斗法中获得优异成绩！获得一百元汉风券！";
         JinQuanService.addJinquanForKefu(roleid, 100);
       } else if ((iOrder >= 101) && (iOrder <= 500)) {
         strMsg = "在2017年第一届乾坤斗法中获得优异成绩！获得二十元汉风券！7天内客服会跟您联系发奖，请您耐心等待！";
         wordMsg = "在2017年第一届乾坤斗法中获得优异成绩！获得二十元汉风券！";
         JinQuanService.addJinquanForKefu(roleid, 10);
         JinQuanService.addJinquanForKefu(roleid, 10);
       }
 
       if ((iOrder > 500) && 
         (isLuckyPlayer(roleid))) {
         iMoney = 2000;
         TempLogic.userAddGold(roleid, iMoney, 61, 0, 0);
         strMsg = strMsg + ",获得幸运奖" + iMoney + "金砖";
         wordMsg = wordMsg + ",获得幸运奖" + iMoney + "金砖";
       }
 
       int count = SanGuoLogic.getStandarExp(player.getLvl()) * (player.getSum_win_cnt() * 20 + (player.getSum_times() - player.getSum_win_cnt() * 10));
       if (count > 0)
       {
         User.increateRoleExp(roleid, count);
         User.reloadUserRole(roleid);
         User.playerUpgradeOffline(roleid);
         User.reloadUserRole(roleid);
         strMsg = strMsg + "," + count + "经验";
       }
 
       MAF_Logic.updateMasterPlayerAwarded(1, times - 1, schedule.getGame_mode(), roleid);
       terminateWinnerList(schedule.getTimes() - 1);
       ChatLogic.sendWordChat("恭喜" + ur_name + wordMsg);
       ChatLogic.addSystemMessage(roleid, "恭喜您" + strMsg);
       RequestProcess.sendMsgBox(rps, "恭喜您" + strMsg);
     }
   }
 
   public static String getZY2014JinQuanPrize(long skyid, int roleid, int times)
   {
     int iOrder = 0;
     String strMsg = ""; String wordMsg = "";
     String ur_name = TempLogic.getUserName(roleid);
     synchronized (get_prize) {
       MAF_Player player = getWinner(times, roleid);
       if (player == null) {
         System.out
           .println("MAF SERVER DEBUG:MAF_Single_Logic.prize:get winner failed. roleid " + 
           roleid);
         return "您没有奖励可领取";
       }
 
       if (player.getLastUpdateTime() < 1420041600000L) {
         return "您没有奖励可领取";
       }
       iOrder = player.getOrder();
       if ((iOrder < 4) || (iOrder > 500))
       {
         return "您没有奖励可领取";
       }
 
       if (HDLogic.getPlayerRewardLogs(roleid, 113))
       {
         return "您已经领取了奖励";
       }
 
       int add = HDLogic.insertActivityBonus(roleid, 1, 113);
       if (add == 1)
       {
         if ((iOrder >= 4) && (iOrder <= 10)) {
           strMsg = "获得2017年第一届乾坤斗法第" + iOrder + "名！获得三百元汉风券！请注意查收！";
           wordMsg = "获得2017年第一届乾坤斗法第" + iOrder + "名！获得三百元汉风券！";
           JinQuanService.addJinquanForKefu(roleid, 100);
           JinQuanService.addJinquanForKefu(roleid, 100);
           JinQuanService.addJinquanForKefu(roleid, 100);
         } else if ((iOrder >= 11) && (iOrder <= 30)) {
           strMsg = "获得2017年第一届乾坤斗法第" + iOrder + "名！获得二百元汉风券！请注意查收！";
           wordMsg = "获得2017年第一届乾坤斗法第" + iOrder + "名！获得二百元汉风券！";
           JinQuanService.addJinquanForKefu(roleid, 100);
           JinQuanService.addJinquanForKefu(roleid, 100);
         } else if ((iOrder >= 31) && (iOrder <= 100)) {
           strMsg = "在2017年第一届乾坤斗法中获得优异成绩！获得一百元汉风券！请注意查收！";
           wordMsg = "在2017年第一届乾坤斗法中获得优异成绩！获得一百元汉风券！";
           JinQuanService.addJinquanForKefu(roleid, 100);
         } else if ((iOrder >= 101) && (iOrder <= 500)) {
           strMsg = "在2017年第一届乾坤斗法中获得优异成绩！获得二十元汉风券！请注意查收！";
           wordMsg = "在2017年第一届乾坤斗法中获得优异成绩！获得二十元汉风券！";
           JinQuanService.addJinquanForKefu(roleid, 10);
           JinQuanService.addJinquanForKefu(roleid, 10);
         }
         ChatLogic.sendWordChat("恭喜" + ur_name + wordMsg);
         ChatLogic.addSystemMessage(roleid, "恭喜您" + strMsg);
         strMsg = "恭喜您" + strMsg;
       }
       else
       {
         strMsg = "领取失败，请稍后再试";
       }
 
     }
 
     return strMsg;
   }
 
   public static void resetMatch()
   {
     terminateRankingList(getCurMatchTimes());
     match_id = 0;
     startTime = 0L;
     endTime = 0L;
     refreshMsgTime = 0L;
     initFlag = false;
     startMsgFlag = false;
     initMasterPlayerFlag = false;
     initLocalPlayersFlag = false;
     schedule = null;
     localPlayers.clear();
 
     init();
   }
 
   public static void updateArenaSchedule(int match_id)
   {
     SanGuoDAO.updateArenaScheduleByMonth(match_id, 1);
   }
 
   public static void terminateRankingList(int gameTimes)
   {
     String key = "RankingList|" + gameTimes;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static ArrayList<MAF_Player> getRankingList(int gameTimes)
   {
     String key = "RankingList|" + gameTimes;
     ArrayList list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key);
     if ((list == null) || (list.size() == 0))
     {
       list = MAF_Single_DAO.getRankingList(gameTimes, getCurMatchMode());
     }
 
     FluctuantCache.getInstance().putCacheObject(key, list);
     return list;
   }
 
   public static ArrayList<MAF_Player> getSubAreaRankingList(int gameTimes)
   {
     ArrayList tmpList = getRankingList(gameTimes);
     if ((tmpList == null) || (tmpList.size() == 0))
     {
       return null;
     }
 
     ArrayList rtnList = new ArrayList();
     for (MAF_Player player : tmpList)
     {
       if (player.getSubAreaId() == SanGuoUtil.SUBAREA_ID)
       {
         rtnList.add(player);
       }
     }
 
     return rtnList;
   }
 
   public static int getMyAreaPoint(int gameTimes)
   {
     int iPoint = 0;
     ArrayList tmpList = getRankingList(gameTimes);
     if ((tmpList == null) || (tmpList.size() == 0))
     {
       return 0;
     }
 
     ArrayList rtnList = new ArrayList();
     for (MAF_Player player : tmpList)
     {
       if (player.getSubAreaId() == SanGuoUtil.SUBAREA_ID)
       {
         iPoint += player.getSum_win_cnt();
       }
     }
 
     return iPoint;
   }
 
   public static int getOppAreaPoint(int gameTimes)
   {
     int iPoint = 0;
     ArrayList tmpList = getRankingList(gameTimes);
     if ((tmpList == null) || (tmpList.size() == 0))
     {
       return 0;
     }
 
     ArrayList rtnList = new ArrayList();
     for (MAF_Player player : tmpList)
     {
       if (player.getSubAreaId() != SanGuoUtil.SUBAREA_ID)
       {
         iPoint += player.getSum_win_cnt();
       }
     }
 
     return iPoint;
   }
 
   public static MAF_Player getMasterPlayer(int gameTimes, int roleid)
   {
     ArrayList tmpList = getRankingList(gameTimes);
     if (tmpList == null)
     {
       System.out.println("MAF CLIENT DEBUG:MAF_Single_Logic.getMasterPlayer:getRankingList failed. game times = " + schedule.getTimes());
       return null;
     }
 
     for (MAF_Player player : tmpList)
     {
       if ((player.getId() == roleid) && (player.getSubAreaId() == SanGuoUtil.getSubAreaId()))
       {
         return player;
       }
     }
 
     return null;
   }
 
   public static MAF_Player getMasterPlayerBySideOrder(int game_times, int area_id, int role_id)
   {
     int iOrder = 0;
     MAF_Player rtn_player = null;
     List tmp_list = getRankingList(game_times);
     if (tmp_list == null)
     {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.getMasterPlayerListByReligion:getMasterPlayerList failed.");
       return null;
     }
 
     List rtn_list = new ArrayList();
     for (MAF_Player player : tmp_list)
     {
       if (player.getSubAreaId() == SanGuoUtil.getSubAreaId())
       {
         rtn_list.add(player);
       }
     }
     Comparator comparator = new MAF_ChiBi_Player_Comparator();
     Collections.sort(rtn_list, comparator);
 
     for (MAF_Player player : rtn_list)
     {
       iOrder++;
       player.setOrder(iOrder);
 
       if ((player.getSubAreaId() == area_id) && (player.getId() == role_id))
       {
         rtn_player = player;
       }
     }
     return rtn_player;
   }
 
   public static void terminateWinnerList(int gameTimes)
   {
     String key = "WinnerList|" + gameTimes;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static MAF_Player getWinner(int gameTimes, int roleid)
   {
     ArrayList tmpList = getWinnerList(gameTimes);
 
     if (tmpList == null)
     {
       System.out.println("MAF CLIENT DEBUG:MAF_Single_Logic.getWinner:getWinnerList failed. game times = " + schedule.getTimes());
       return null;
     }
 
     for (MAF_Player player : tmpList)
     {
       if ((player.getId() == roleid) && (player.getSubAreaId() == SanGuoUtil.getSubAreaId()))
       {
         return player;
       }
     }
 
     return null;
   }
 
   public static ArrayList<MAF_Player> getSubAreaWinnerList(int gameTimes)
   {
     ArrayList rtnList = new ArrayList();
     ArrayList tmpList = getWinnerList(gameTimes);
     if ((tmpList == null) || (tmpList.size() == 0))
     {
       System.out.println("MAF CLIENT DEBUG:MAF_Single_Logic.getSubAreaWinnerList:getWinnerList failed. game times = ");
       return null;
     }
 
     for (MAF_Player player : tmpList)
     {
       if (player.getSubAreaId() == SanGuoUtil.getSubAreaId())
       {
         rtnList.add(player);
       }
     }
 
     return rtnList;
   }
 
   public static ArrayList<MAF_Player> getWinnerList(int gameTimes)
   {
     String key = "WinnerList|" + gameTimes;
     ArrayList list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key);
     if ((list == null) || (list.size() == 0))
     {
       list = MAF_Single_DAO.getWinnerList(gameTimes, getCurMatchMode());
     }
 
     FluctuantCache.getInstance().putCacheObject(key, list);
     return list;
   }
 
   public static void terminateChampionList()
   {
     String key = "MAF_Single_ChampionList";
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static ArrayList<MAF_Player> getChampionList()
   {
     String key = "MAF_Single_ChampionList";
     ArrayList list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key);
     if (list == null)
     {
       list = MAF_Single_DAO.getChampionList();
     }
 
     FluctuantCache.getInstance().putCacheObject(key, list);
     return list;
   }
 
   public static MAF_Player getChampion(int gameTimes)
   {
     ArrayList list = getChampionList();
     if ((list == null) || (list.size() == 0))
     {
       return null;
     }
 
     for (MAF_Player user : list)
     {
       if (user.getGameTimes() == gameTimes)
       {
         return user;
       }
     }
 
     return null;
   }
 
   public static boolean isLuckyPlayer(int roleid)
   {
     boolean rtn = false;
 
     if (schedule == null)
     {
       return false;
     }
 
     ArrayList tmpList = getWinnerList(schedule.getTimes() - 1);
 
     if ((tmpList == null) || (tmpList.size() == 0))
     {
       return false;
     }
 
     for (MAF_Player player : tmpList)
     {
       if ((player.getSubAreaId() == SanGuoUtil.SUBAREA_ID) && (player.getId() == roleid))
       {
         if (2 == player.getLucky())
         {
           rtn = true; break;
         }
 
         rtn = false;
 
         break;
       }
     }
 
     return rtn;
   }
 
   public static void insertMasterPlayer()
   {
     int iCnt = 0;
     int iTimes = 0;
     Calendar c = Calendar.getInstance();
     MAF_Player player = null;
 
     int year = c.get(1);
     int month = c.get(2) + 1;
     if (1 == month)
     {
       year--;
       month = 12;
     }
     else
     {
       month--;
     }
 
     ArrayList list = SanGuoLogic.getArenaPlayerMonthWinForMAF(year, month);
     if ((list == null) || (list.size() == 0))
     {
       System.out.println("MAF CLIENT DEBUG:MAF_Single_Logic.insertMasterPlayer:getArenaPlayerMonthWin:list size:" + list.size() + "year " + year + " month " + month);
       return;
     }
 
     int limit = 50;
     if (getCurMatchMode() == 0)
       limit = 50;
     else {
       limit = 100;
     }
     if (list.size() > limit)
     {
       iTimes = limit;
     }
     else
     {
       iTimes = list.size();
     }
 
     for (iCnt = 0; iCnt < iTimes; iCnt++)
     {
       player = (MAF_Player)list.get(iCnt);
       if (player != null)
       {
         if (schedule == null)
         {
           return;
         }
 
         MAF_Player masterPlayer = getMasterPlayer(schedule.getTimes(), player.getId());
         if (masterPlayer == null)
         {
           UserRole role = User.loadUserRole(player.getId());
           if (role == null)
           {
             System.out.println("MAF CLIENT DEBUG:MAF_Single_Logic.insertMasterPlayer:User.loadUserRole failed. role id = " + player.getId());
           }
           else
             MAF_Single_DAO.insertMasterPlayer(schedule.getTimes(), getCurMatchMode(), role);
         }
       }
     }
   }
 
   public static void insertMasterPlayerBrief()
   {
     int iCnt = 0;
     int iTimes = 0;
     Calendar c = Calendar.getInstance();
     MAF_Player player = null;
 
     int year = c.get(1);
     int month = c.get(2) + 1;
     if (1 == month)
     {
       year--;
       month = 12;
     }
     else
     {
       month--;
     }
 
     ArrayList list = SanGuoLogic.getArenaPlayerMonthWinForMAF(year, month);
     if ((list == null) || (list.size() == 0))
     {
       System.out.println("MAF CLIENT DEBUG:MAF_Single_Logic.insertMasterPlayerBrief:getArenaPlayerMonthWin:list size:" + list.size() + "year " + year + " month " + month);
       return;
     }
 
     int limit = 50;
     if (getCurMatchMode() == 0)
       limit = 50;
     else {
       limit = 100;
     }
     if (list.size() > limit)
     {
       iTimes = limit;
     }
     else
     {
       iTimes = list.size();
     }
 
     for (iCnt = 0; iCnt < iTimes; iCnt++)
     {
       player = (MAF_Player)list.get(iCnt);
       if (player != null)
       {
         MAF_Logic.updateMasterPlayerBrief(player.getId());
       }
     }
   }
 
   public static void initLocalPlayers()
   {
     if (initLocalPlayersFlag)
     {
       return;
     }
 
     int iCnt = 0;
     int iTimes = 0;
     Calendar c = Calendar.getInstance();
     MAF_Player player = null;
     int year = c.get(1);
     int month = c.get(2) + 1;
     Integer iOrder = new Integer(100);
     if (1 == month)
     {
       year--;
       month = 12;
     }
     else
     {
       month--;
     }
 
     ArrayList list = SanGuoLogic.getArenaPlayerMonthWinForMAF(year, month);
     if ((list == null) || (list.size() == 0))
     {
       return;
     }
     int limit = 50;
     if (getCurMatchMode() == 0)
       limit = 50;
     else {
       limit = 100;
     }
     if (list.size() > limit)
     {
       iTimes = limit;
     }
     else
     {
       iTimes = list.size();
     }
 
     for (iCnt = 0; iCnt < iTimes; iCnt++)
     {
       player = (MAF_Player)list.get(iCnt);
       if (player != null)
       {
         localPlayers.put(Integer.valueOf(player.getId()), iOrder);
       }
     }
     initLocalPlayersFlag = true;
   }
 
   public static void clearPlayerTitle(int catalog_id)
   {
     TitleDAO.clearPlayerTitle(catalog_id);
   }
 
   public static boolean isWinArea(int game_times)
   {
     int iCntSelf = 0;
     int iCntOpp = 0;
     List tmp_list = getRankingList(game_times);
     if (tmp_list == null)
     {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.isWinArea:getMasterPlayerList failed.");
       return false;
     }
 
     for (MAF_Player player : tmp_list)
     {
       if (player.getSubAreaId() == SanGuoUtil.getSubAreaId())
       {
         iCntSelf += player.getSum_point();
       }
       else
       {
         iCntOpp += player.getSum_point();
       }
     }
 
     if (iCntSelf > iCntOpp)
     {
       return true;
     }
 
     return false;
   }
 
   public static void reloadMAF_Single() {
     initFlag = false;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.MAF_Single_Logic
 * JD-Core Version:    0.6.2
 */