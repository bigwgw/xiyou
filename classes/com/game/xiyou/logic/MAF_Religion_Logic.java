 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MAF_Player;
 import com.game.xiyou.bean.MAF_Religion_Bean;
 import com.game.xiyou.bean.MatchSchedule;
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.ReligionPair;
 import com.game.xiyou.db.MAF_DAO;
 import com.game.xiyou.db.MAF_Religion_DAO;
 import com.game.xiyou.db.TitleDAO;
 import com.game.xiyou.sky_module.RequestProcess;
 import com.game.xiyou.sky_module.SanguoRequest;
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
 import java.util.List;
 
 public class MAF_Religion_Logic
 {
   public static final int MAF_RELIGION_GROUP_A = 1;
   public static final int MAF_RELIGION_GROUP_B = 2;
   public static final int MAF_RELIGION_GROUP_C = 3;
   public static final int MAF_RELIGION_STATE_INIT = 0;
   public static final int MAF_RELIGION_STATE_LOAD = 1;
   public static final int MAF_RELIGION_STATE_GROUP = 2;
   public static final int MAF_RELIGION_STATE_PAIR = 3;
   public static final int MAF_RELIGION_STATE_SHOW = 4;
   public static final int MAF_RELIGION_STATE_RUNNING = 5;
   public static final int QUALIFY_STATUS_RESERVE = 0;
   public static final int QUALIFY_STATUS_PRESENT = 1;
   public static final int ACT_TYPE_CANCLE = 0;
   public static final int ACT_TYPE_ADD = 1;
   public static final int TITLE_GROUP_A_NO1 = 65;
   public static final int TITLE_GROUP_A_NO2 = 66;
   public static final int TITLE_GROUP_A_NO3 = 67;
   public static final int TITLE_GROUP_B_NO1 = 68;
   public static final int TITLE_GROUP_B_NO2 = 69;
   public static final int TITLE_GROUP_B_NO3 = 70;
   public static final int TITLE_GROUP_C_NO1 = 71;
   public static final int TITLE_GROUP_C_NO2 = 72;
   public static final int TITLE_GROUP_C_NO3 = 73;
   public static final int TITLE_GROUP_A_OTHERS = 74;
   public static final int TITLE_GROUP_B_OTHERS = 75;
   public static final int TITLE_GROUP_C_OTHERS = 76;
   public static final int TITLE_GROUP_NEW_NO1 = 200;
   public static final int TITLE_GROUP_NEW_NO2 = 201;
   public static final int TITLE_GROUP_NEW_NO3 = 202;
   public static final int TITLE_GROUP_NEW_OTHERS = 203;
   public static final int QUALIFY_RELIGION_NUM = 3;
   public static final int QUALIFY_RELIGION_NUM_M = 5;
   private static int match_id;
   private static long startTime;
   private static long endTime;
   private static long sortitionStartTime;
   private static long sortitionEndTime;
   private static long updateMasterTime;
   private static long updateLocalTime;
   private static boolean initFlag = false;
   private static boolean startMsgFlag = false;
   private static boolean sortitionStartMsgFlag = false;
   private static boolean updateMasterReligionFlag = false;
   private static boolean updateMasterReligionPlayerFlag = false;
   private static MatchSchedule schedule = null;
 
   private static String get_prize = "";
 
   public static void init()
   {
     if (!SanGuoUtil.has_MAF_Religion)
     {
       return;
     }
 
     if (initFlag)
     {
       return;
     }
 
     SubAreaLogic.loadSubArea();
 
     schedule = MAF_Logic.getArenaSchedule(2);
     if ((schedule == null) || (schedule.getId() == 0)) {
       System.out.println("MAF CLIENT DEBUG:MAF_Signle_Logic.init:getArenaSchedule failed.");
       return;
     }
 
     sortitionStartMsgFlag = false;
 
     setMatchId(schedule.getId());
     setStartTime(schedule.getBegin().getTime() + schedule.getDeviation());
     setEndTime(schedule.getEnd().getTime() + schedule.getDeviation());
 
     setSortitionStartTime(schedule.getBegin().getTime() + schedule.getDeviation() - 79200000L);
     setSortitionEndTime(schedule.getBegin().getTime() + schedule.getDeviation() - 36000000L);
 
     setUpdateMasterTime(schedule.getBegin().getTime() + schedule.getDeviation() - 86400000L);
 
     updateLocalTime = System.currentTimeMillis() + 300000L;
 
     initFlag = true;
   }
 
   public static void run()
   {
     if (!SanGuoUtil.has_MAF_Religion) {
       return;
     }
 
     if (isUpdateMasterTime()) {
       clearPlayerTitle(8);
       updateMasterReligionList();
       updateMasterReligionPlayerList();
     } else if (isSortitionTime())
     {
       if (!sortitionStartMsgFlag) {
         String strReligion = "";
         List religion_list = getMasterReligionListByArea(getCurMatchTimes(), 
           SanGuoUtil.getSubAreaId());
         if (religion_list == null) {
           System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.run:MAF_Religion_Logic.getMasterReligionListByArea failed.");
           return;
         }
 
         for (MAF_Religion_Bean religion : religion_list) {
           strReligion = strReligion + " " + religion.getName();
         }
 
         ChatLogic.broadcastOnlinePlayer(20, 200, "'跨区教派战'开始抽签决定对阵表,本届比赛我区" + strReligion + "赢得参赛资格,请教派首领到擂台参加抽签.");
         sortitionStartMsgFlag = true;
       }
     } else if ((isRunning()) && (!startMsgFlag))
     {
       if (!startMsgFlag) {
         ChatLogic.broadcastOnlinePlayer(20, 200, "'跨区教派战'开始.");
         startMsgFlag = true;
       }
 
       if (System.currentTimeMillis() > updateLocalTime) {
         terminateMasterPlayerList(getCurMatchTimes());
         terminateMasterReligionList(getCurMatchTimes());
         updateLocalTime += 300000L;
       }
     } else if (isMatchEnd()) {
       terminateMasterReligionList(getCurMatchTimes());
 
       resetMatch();
       return;
     }
   }
 
   public static void resetMatch()
   {
     initFlag = false;
     startMsgFlag = false;
     sortitionStartMsgFlag = false;
     updateMasterReligionFlag = false;
     updateMasterReligionPlayerFlag = false;
     init();
   }
 
   public static int getServer()
   {
     if (schedule == null) {
       return 0;
     }
 
     return schedule.getServer();
   }
 
   public static int getMatchID() {
     return match_id;
   }
 
   public static void setMatchId(int id) {
     match_id = id;
   }
 
   public static long getStartTime()
   {
     return startTime;
   }
 
   public static void setStartTime(long bTime) {
     startTime = bTime;
   }
 
   public static long getEndTime()
   {
     return endTime;
   }
 
   public static void setEndTime(long bTime) {
     endTime = bTime;
   }
 
   public static long getSortitionStartTime()
   {
     return sortitionStartTime;
   }
 
   public static void setSortitionStartTime(long time) {
     sortitionStartTime = time;
   }
 
   public static long getUpdateMasterTime()
   {
     return updateMasterTime;
   }
 
   public static void setUpdateMasterTime(long time) {
     updateMasterTime = time;
   }
 
   public static long getSortitionEndTime()
   {
     return sortitionEndTime;
   }
 
   public static void setSortitionEndTime(long time) {
     sortitionEndTime = time;
   }
 
   public static int getCurMatchTimes()
   {
     if (schedule == null) {
       return 0;
     }
 
     return schedule.getTimes();
   }
 
   public static int getCurMatchRnd() {
     if (schedule == null) {
       return 0;
     }
 
     return schedule.getRnd();
   }
 
   public static int getCurMatchMode() {
     if (schedule == null) {
       return 0;
     }
 
     return schedule.getGame_mode();
   }
 
   public static int getState() {
     if (schedule == null) {
       return 0;
     }
 
     return schedule.getState();
   }
 
   public static boolean isStartDate() {
     Calendar b = new GregorianCalendar();
 
     b.setTimeInMillis(startTime);
     if ((Calendar.getInstance().get(1) == b.get(1)) && (Calendar.getInstance().get(2) == b.get(2)) && 
       (Calendar.getInstance().get(5) == b.get(5))) {
       return true;
     }
 
     return false;
   }
 
   public static boolean isArenaShowIndex() {
     Calendar b = new GregorianCalendar();
 
     if ((schedule == null) || (schedule.getId() == 0)) {
       return false;
     }
 
     if (schedule.getRnd() != 1) {
       if (System.currentTimeMillis() < startTime - 86400000L) {
         return false;
       }
 
       return true;
     }
 
     if (System.currentTimeMillis() > startTime - 79200000L) {
       return true;
     }
 
     b.setTimeInMillis(startTime);
 
     if (Calendar.getInstance().get(5) > b.get(5) + 6) {
       return false;
     }
 
     return true;
   }
 
   public static boolean isUpdateMasterTime()
   {
     if ((0L == updateMasterTime) || (schedule == null) || (schedule.getId() == 0)) {
       return false;
     }
 
     if (schedule.getRnd() != 1) {
       return false;
     }
 
     if ((System.currentTimeMillis() < updateMasterTime) || (System.currentTimeMillis() > updateMasterTime + 3600000L)) {
       return false;
     }
 
     return true;
   }
 
   public static boolean isPairTime()
   {
     if ((0L == updateMasterTime) || (0L == sortitionStartTime) || (schedule == null) || (schedule.getId() == 0)) {
       return false;
     }
 
     if ((System.currentTimeMillis() < updateMasterTime) || (System.currentTimeMillis() > sortitionStartTime)) {
       return false;
     }
 
     return true;
   }
 
   public static boolean isSortitionTime()
   {
     if ((0L == sortitionStartTime) || (0L == sortitionEndTime) || (schedule == null) || (schedule.getId() == 0)) {
       return false;
     }
 
     if ((System.currentTimeMillis() < sortitionStartTime) || (System.currentTimeMillis() > sortitionEndTime)) {
       return false;
     }
 
     return true;
   }
 
   public static boolean isShowTime()
   {
     if ((0L == sortitionEndTime) || (0L == startTime) || (schedule == null) || (schedule.getId() == 0)) {
       return false;
     }
 
     if ((System.currentTimeMillis() < sortitionEndTime) || (System.currentTimeMillis() > startTime)) {
       return false;
     }
 
     return true;
   }
 
   public static boolean isEnterTime()
   {
     if ((System.currentTimeMillis() < startTime - 600000L) || (System.currentTimeMillis() > endTime) || (0L == startTime) || (schedule == null) || 
       (schedule.getId() == 0)) {
       return false;
     }
 
     return true;
   }
 
   public static boolean isRunning()
   {
     if ((System.currentTimeMillis() < startTime) || (System.currentTimeMillis() > endTime) || (0L == startTime) || (schedule == null) || 
       (schedule.getId() == 0)) {
       return false;
     }
 
     return true;
   }
 
   public static boolean isMatchEnd()
   {
     if ((0L != startTime) && (System.currentTimeMillis() > endTime)) {
       return true;
     }
 
     return false;
   }
 
   public static boolean isLastTimeShowResult() {
     Calendar b = new GregorianCalendar();
 
     if ((schedule == null) || (schedule.getId() == 0)) {
       return false;
     }
 
     if ((1 == schedule.getTimes()) || (schedule.getRnd() != 1)) {
       return false;
     }
 
     if (System.currentTimeMillis() > startTime - 79200000L) {
       return false;
     }
 
     b.setTimeInMillis(startTime);
     if (Calendar.getInstance().get(1) != b.get(1)) {
       return false;
     }
 
     if (Calendar.getInstance().get(2) != b.get(2) - 1) {
       return false;
     }
 
     if (Calendar.getInstance().get(5) > b.get(5) + 6) {
       return false;
     }
 
     return true;
   }
 
   public static String getStartLeavingTime() {
     String str = new String();
 
     if (isRunning()) {
       str = "活动正在进行";
     }
     else if (schedule != null) {
       String tmpStr = SanGuoUtil.getLeavingTime(Util.formatTime(startTime, "yyyy-MM-dd HH:mm:ss"));
       str = "距开始还有:" + tmpStr;
     }
 
     return str;
   }
 
   public static boolean isQualifiedMaster(int role_id) {
     int iCnt = 0;
     int iMaxNum = 0;
     int year = Calendar.getInstance().get(1);
     int month = Calendar.getInstance().get(2);
 
     List religion_list = SectFightLogic.getSectRankListByMonth(year, month);
     if (religion_list == null) {
       System.out.println("MAF SERVER DEBUG:MAF_Religion_Logic.isQualifiedMaster:SectFightLogic.getSectRankListByMonth failed");
     }
 
     for (MAF_Religion_Bean religion : religion_list) {
       if (1 == getCurMatchMode())
         iMaxNum = 5;
       else {
         iMaxNum = 3;
       }
 
       if (iCnt >= iMaxNum) {
         break;
       }
       if (ReligionLogic.getMaster_id(religion.getId()) == role_id) {
         return true;
       }
 
       iCnt++;
     }
 
     return false;
   }
 
   public static boolean isTypeDrew(int role_id) {
     MyReligion_Bean my_religion = ReligionLogic.getUserReligion(role_id);
     if (my_religion == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.isTypeDrew:ReligionLogic.getUserReligion failed. role id = " + role_id);
       return true;
     }
 
     terminateMasterReligionList(getCurMatchTimes());
     MAF_Religion_Bean master_religion = getMasterReligion(getCurMatchTimes(), SanGuoUtil.getSubAreaId(), my_religion.getId());
     if (master_religion == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.isTypeDrew:getMasterReligion failed. game_times = " + getCurMatchTimes() + 
         " religion id = " + my_religion.getId());
       return true;
     }
 
     if (master_religion.getType_drew_flag() == 0) {
       return false;
     }
 
     return true;
   }
 
   public static boolean isDrew(int role_id) {
     MyReligion_Bean my_religion = ReligionLogic.getUserReligion(role_id);
     if (my_religion == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.isDrew:ReligionLogic.getUserReligion failed. role id = " + role_id);
       return false;
     }
 
     terminateMasterReligionPairList(getCurMatchTimes());
     ReligionPair pair = getMasterReligionPair(getCurMatchTimes(), getCurMatchRnd(), SanGuoUtil.getSubAreaId(), my_religion.getId());
     if (pair == null) {
       return false;
     }
 
     if ((pair.getSect1_area_id() == SanGuoUtil.getSubAreaId()) && (pair.getSect1_id() == my_religion.getId()) && (
       (1 == pair.getDrew_flag()) || (3 == pair.getDrew_flag()))) {
       return true;
     }
 
     if ((pair.getSect2_area_id() == SanGuoUtil.getSubAreaId()) && (pair.getSect2_id() == my_religion.getId()) && (
       (2 == pair.getDrew_flag()) || (3 == pair.getDrew_flag()))) {
       return true;
     }
 
     return false;
   }
 
   public static boolean isQualifiedPlayer(int roleid) {
     if ((1 == SanGuoUtil.getSubAreaId()) && (
       (roleid == 520146) || (roleid == 107683))) {
       return true;
     }
 
     MyReligion_Bean my_religion = ReligionLogic.getUserReligion(roleid);
     if (my_religion == null) {
       return false;
     }
 
     List player_list = getMasterPlayerListByReligion(getCurMatchTimes(), SanGuoUtil.getSubAreaId(), my_religion.getId());
     if (player_list == null) {
       return false;
     }
 
     for (MAF_Player player : player_list)
       if (player.getQualify_status() != 0)
       {
         if (player.getId() == roleid)
         {
           return true;
         }
       }
     return false;
   }
 
   public static boolean allowPrize(int role_id) {
     if (schedule == null) {
       return false;
     }
 
     if (schedule.getState() != 0) {
       return false;
     }
 
     if (1 == getCurMatchTimes()) {
       return false;
     }
 
     MAF_Player player = getMasterPlayer(getCurMatchTimes() - 1, role_id);
     if (player == null)
     {
       return false;
     }
 
     if (1 == player.getAwarded()) {
       return false;
     }
 
     if (player.getSum_times() < 10) {
       return false;
     }
 
     MyReligion_Bean myReligion = ReligionLogic.getUserReligion(role_id);
     if (myReligion == null) {
       System.out.println("MAF SERVER DEBUG:MAF_Religion_Logic.allowPrize:ReligionLogic.getUserReligion failed. role id = " + role_id);
       return false;
     }
 
     MAF_Religion_Bean master_religion = getMasterReligion(getCurMatchTimes() - 1, SanGuoUtil.getSubAreaId(), myReligion.getId());
     if (master_religion == null) {
       System.out.println("MAF SERVER DEBUG:MAF_Religion_Logic.allowPrize:getMasterReligion failed. religion id = " + myReligion.getId());
       return false;
     }
 
     if (master_religion.getOrder() == 0) {
       return false;
     }
 
     return true;
   }
 
   public static void prize(int role_id, SanguoRequest req, SanguoResponse rps, GLN_Page_Pack gpPack) {
     synchronized (get_prize) {
       MAF_Player player = getMasterPlayer(getCurMatchTimes() - 1, role_id);
       if (player == null)
       {
         return;
       }
 
       MyReligion_Bean myReligion = ReligionLogic.getUserReligion(role_id);
       if (myReligion == null) {
         System.out.println("MAF SERVER DEBUG:MAF_Religion_Logic.prize:ReligionLogic.getUserReligion failed. role id = " + role_id);
         return;
       }
 
       MAF_Religion_Bean master_religion = getMasterReligion(getCurMatchTimes() - 1, SanGuoUtil.getSubAreaId(), myReligion.getId());
       if (master_religion == null) {
         System.out.println("MAF SERVER DEBUG:MAF_Religion_Logic.prize:getMasterReligion failed. religion id = " + myReligion.getId());
         return;
       }
 
       if (1 == player.getAwarded()) {
         return;
       }
 
       MAF_Logic.updateMasterPlayerAwarded(2, schedule.getTimes() - 1, schedule.getGame_mode(), role_id);
       terminateMasterPlayerList(getCurMatchTimes() - 1);
 
       int iMoney = 0;
       String strTitle = null;
       int iOrder = master_religion.getOrder();
 
       String strMsg = "恭喜我区" + master_religion.getName() + "在第" + (schedule.getTimes() - 1) + "届跨区教派战中获得第" + 
         iOrder + "名,成员" + player.getName() + "领取参赛奖励";
 
       if (1 == iOrder) {
         strTitle = TitleLogic.getTitleName(200);
         if (strTitle == null) {
           RequestProcess.sendMsgBox(rps, "数据计算中,请稍候领取奖励");
           return;
         }
         if (getCurMatchTimes() - 1 > 1) {
           strMsg = strMsg + "," + strTitle + "称号";
           TitleLogic.increateUserTitle(role_id, 200);
 
           ArmingLogic.create_Rnd_stone_for_user(role_id, 10, 10);
           strMsg = strMsg + ",10级宝石1块";
 
           iMoney = 5000;
         }
         else {
           iMoney = 500;
         }
         TempLogic.userAddGold(role_id, iMoney, 61, 0, 0);
         strMsg = strMsg + "," + iMoney + "金砖";
       } else if (2 == iOrder)
       {
         strTitle = TitleLogic.getTitleName(201);
         if (strTitle == null) {
           RequestProcess.sendMsgBox(rps, "数据计算中,请稍候领取奖励");
           return;
         }
 
         if (getCurMatchTimes() - 1 > 1) {
           strMsg = strMsg + "," + strTitle + "称号";
           TitleLogic.increateUserTitle(role_id, 201);
 
           ArmingLogic.create_Rnd_stone_for_user(role_id, 9, 10);
           strMsg = strMsg + ",9级宝石1块";
 
           iMoney = 3000;
         }
         else
         {
           iMoney = 300;
         }
         TempLogic.userAddGold(role_id, iMoney, 61, 0, 0);
         strMsg = strMsg + "," + iMoney + "金砖";
       } else if (3 == iOrder)
       {
         strTitle = TitleLogic.getTitleName(202);
         if (strTitle == null) {
           RequestProcess.sendMsgBox(rps, "数据计算中,请稍候领取奖励");
           return;
         }
 
         if (getCurMatchTimes() - 1 > 1) {
           strMsg = strMsg + "," + strTitle + "称号";
           TitleLogic.increateUserTitle(role_id, 202);
 
           ArmingLogic.create_Rnd_stone_for_user(role_id, 8, 10);
           strMsg = strMsg + ",8级宝石1块";
 
           iMoney = 2000;
         }
         else {
           iMoney = 200;
         }
         TempLogic.userAddGold(role_id, iMoney, 61, 0, 0);
         strMsg = strMsg + "," + iMoney + "金砖";
       } else if ((iOrder >= 4) && (iOrder <= 10))
       {
         strTitle = TitleLogic.getTitleName(74);
         if (strTitle == null) {
           RequestProcess.sendMsgBox(rps, "数据计算中,请稍候领取奖励");
           return;
         }
         if (getCurMatchTimes() - 1 > 1) {
           strMsg = strMsg + "," + strTitle + "称号";
           TitleLogic.increateUserTitle(role_id, 74);
 
           ArmingLogic.create_Rnd_stone_for_user(role_id, 7, 10);
           strMsg = strMsg + ",7级宝石1块";
 
           iMoney = 1000;
         }
         else {
           iMoney = 100;
         }
         TempLogic.userAddGold(role_id, iMoney, 61, 0, 0);
         strMsg = strMsg + "," + iMoney + "金砖";
       } else if ((iOrder >= 11) && (iOrder <= 20))
       {
         if (getCurMatchTimes() - 1 > 1)
         {
           ArmingLogic.create_Rnd_stone_for_user(role_id, 6, 10);
           strMsg = strMsg + ",6级宝石1块";
 
           iMoney = 100000;
         }
         else {
           iMoney = 10000;
         }
 
         TempLogic.userAddMoney(role_id, iMoney, 61, 0, 0);
         strMsg = strMsg + "," + iMoney + "银两";
       } else if ((iOrder >= 21) && (iOrder <= 30))
       {
         if (getCurMatchTimes() - 1 > 1)
         {
           ArmingLogic.create_Rnd_stone_for_user(role_id, 5, 10);
           strMsg = strMsg + ",5级宝石1块";
 
           iMoney = 50000;
         }
         else
         {
           iMoney = 5000;
         }
 
         TempLogic.userAddMoney(role_id, iMoney, 61, 0, 0);
         strMsg = strMsg + "," + iMoney + "银两";
       } else {
         if (1 == player.getLucky()) {
           if (getCurMatchTimes() - 1 > 1)
             iMoney = 2000;
           else {
             iMoney = 200;
           }
           TempLogic.userAddGold(role_id, iMoney, 61, 0, 0);
           strMsg = "恭喜" + player.getName() + "在第" + (schedule.getTimes() - 1) + "届天下跨区教派战中获得幸运奖" + iMoney + "金砖";
         }
 
         if (getCurMatchTimes() - 1 > 1)
           iMoney = 20000;
         else {
           iMoney = 2000;
         }
         TempLogic.userAddMoney(role_id, iMoney, 61, 0, 0);
         strMsg = strMsg + ",鼓励奖" + iMoney + "银两";
       }
 
       if (player.getLvl() < User.getPlayerLvlLimit(role_id, User.getRoleType(req.getSid()))) {
         int count = SanGuoLogic.getStandarExp(player.getLvl()) * (
           player.getSum_win_cnt() * 20 + (player.getSum_times() - player.getSum_win_cnt()) * 10);
         if (count > 0) {
           User.increateRoleExp(role_id, count);
           User.reloadUserRole(role_id);
           User.playerUpgradeOffline(role_id);
           User.reloadUserRole(role_id);
           strMsg = strMsg + "," + count + "经验";
         }
       } else {
         int count = SanGuoLogic.getStandarExp(player.getLvl()) * (player.getSum_win_cnt() * 20 + (player.getSum_times() - player.getSum_win_cnt()) * 10);
         if ((count > 0) && 
           (TransformLogic.addTransformTQExp(role_id, User.getRoleType(req.getSid()), count) > 0)) {
           strMsg = strMsg + "," + count + "经验";
         }
       }
 
       ChatLogic.sendWordChat(strMsg);
       ChatLogic.addSystemMessage(role_id, strMsg);
       RequestProcess.sendMsgBox(rps, strMsg);
     }
   }
 
   public static int countPresent(int area_id, int religion_id)
   {
     int iCnt = 0;
     List tmp_list = getMasterPlayerListByReligion(getCurMatchTimes(), area_id, religion_id);
     if (tmp_list == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.countPresent:MAF_Religion_Logic.getMasterPlayerListByReligion failed.");
       return 0;
     }
 
     for (MAF_Player player : tmp_list) {
       if (player.getQualify_status() != 0) {
         iCnt++;
       }
     }
 
     return iCnt;
   }
 
   public static int getReligionSumFightTimes(int game_times, int area_id, int religion_id) {
     int iCnt = 0;
     List player_list = getMasterPlayerListByReligion(game_times, area_id, religion_id);
     if (player_list == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.getReligionFightTimes:getMasterPlayerListByReligion failed.");
       return iCnt;
     }
 
     for (MAF_Player player : player_list) {
       iCnt += player.getSum_times();
     }
 
     return iCnt;
   }
 
   public static int getAreaReligionWinCount(List<ReligionPair> pair_list, int side) {
     int count = 0;
     for (ReligionPair pair : pair_list) {
       int winerArea = 0;
       if (pair.getWinner() == 1)
         winerArea = pair.getSect1_area_id();
       else if (pair.getWinner() == 2) {
         winerArea = pair.getSect2_area_id();
       }
       if (winerArea > 0) {
         if (1 == side) {
           if (winerArea == SanGuoUtil.getSubAreaId()) {
             count++;
           }
         }
         else if (winerArea != SanGuoUtil.getSubAreaId()) {
           count++;
         }
       }
     }
 
     return count;
   }
 
   public static int getReligionTodayFightTimes(int game_times, int area_id, int religion_id) {
     int iCnt = 0;
     List player_list = getMasterPlayerListByReligion(game_times, area_id, religion_id);
     if (player_list == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.getReligionFightTimes:getMasterPlayerListByReligion failed.");
       return iCnt;
     }
 
     for (MAF_Player player : player_list) {
       iCnt += player.getToday_times();
     }
 
     return iCnt;
   }
 
   public static int getReligionSumWinTimes(int game_times, int area_id, int religion_id) {
     int iCnt = 0;
     List player_list = getMasterPlayerListByReligion(game_times, area_id, religion_id);
     if (player_list == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.getReligionFightTimes:getMasterPlayerListByReligion failed.");
       return iCnt;
     }
 
     for (MAF_Player player : player_list) {
       iCnt += player.getSum_win_cnt();
     }
 
     return iCnt;
   }
 
   public static int getReligionTodayWinTimes(int game_times, int area_id, int religion_id) {
     int iCnt = 0;
     List player_list = getMasterPlayerListByReligion(game_times, area_id, religion_id);
     if (player_list == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.getReligionFightTimes:getMasterPlayerListByReligion failed.");
       return iCnt;
     }
 
     for (MAF_Player player : player_list) {
       iCnt += player.getToday_win_cnt();
     }
 
     return iCnt;
   }
 
   public static void terminateMasterPlayerList(int game_times) {
     String key = "MAF_Religion_Player_List|" + game_times;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void updateMasterReligionPlayerList()
   {
     int iReligioniCnt = 0;
     List player_list = new ArrayList();
     List tmp_list = null;
     Calendar c = new GregorianCalendar();
     c.setTimeInMillis(getStartTime());
     c.add(2, -1);
 
     if (updateMasterReligionPlayerFlag) {
       return;
     }
 
     ArrayList religionlist = getMasterReligionListByArea(getCurMatchTimes(), SanGuoUtil.getSubAreaId());
     if (religionlist == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.updateMasterReligionPlayer:getMasterReligionListByArea failed.");
       return;
     }
 
     for (iReligioniCnt = 0; iReligioniCnt < religionlist.size(); iReligioniCnt++) {
       MAF_Religion_Bean religion = (MAF_Religion_Bean)religionlist.get(iReligioniCnt);
       if (religion == null) {
         System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.updateMasterReligionPlayer:religion list get failed. iReligioniCnt = " + 
           iReligioniCnt);
       }
       else {
         if (1 == getCurMatchMode()) {
           tmp_list = getQualifiyPlayerList_m(religion.getId());
         }
         else {
           tmp_list = getQualifiyPlayerList(religion.getId(), c.get(1), c.get(2) + 1);
         }
 
         if (tmp_list == null) {
           System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.updateMasterReligionPlayerList:getQualifyPlayerList failed.");
         }
         else
         {
           List master_player_List = getMasterPlayerListByReligion(getCurMatchTimes(), religion.getSubAreaId(), religion.getId());
           if ((master_player_List == null) || (master_player_List.size() != tmp_list.size()))
           {
             truncateMasterPlayerListByReligion(getCurMatchTimes(), religion.getSubAreaId(), religion.getId());
             player_list.addAll(tmp_list);
           }
         }
       }
     }
     if (player_list.size() <= 0) {
       return;
     }
 
     MAF_Religion_DAO.insertMasterPlayerList(getCurMatchTimes(), getCurMatchMode(), player_list);
     terminateMasterPlayerList(getCurMatchTimes());
     System.out.println("MAF CLIENT INFO:update master player list complete. player num = " + player_list.size());
 
     int iCnt = 0;
     for (iCnt = 0; iCnt < player_list.size(); iCnt++)
     {
       MAF_Player player = (MAF_Player)player_list.get(iCnt);
       if (player != null)
       {
         MAF_Logic.updateMasterPlayerBrief(player.getId());
       }
     }
     updateMasterReligionPlayerFlag = true;
   }
 
   public static List<MAF_Player> getMasterPlayerListByReligion(int gameTimes, int area_id, int religion_id)
   {
     List tmp_list = getMasterPlayerList(gameTimes);
     if (tmp_list == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.getMasterPlayerListByReligion:getMasterPlayerList failed.");
       return null;
     }
 
     List rtn_list = new ArrayList();
     for (MAF_Player player : tmp_list)
       if (player.getSubAreaId() == area_id)
       {
         if (player.getReligionId() == religion_id)
         {
           rtn_list.add(player);
         }
       }
     return rtn_list;
   }
 
   public static List<MAF_Player> getMasterPlayerListByArea(int gameTimes, int area_id) {
     List tmp_list = getMasterPlayerList(gameTimes);
     if (tmp_list == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.getMasterPlayerListByArea:getMasterPlayerList failed.");
       return null;
     }
 
     List rtn_list = new ArrayList();
     for (MAF_Player player : tmp_list) {
       if (player.getSubAreaId() == area_id)
       {
         rtn_list.add(player);
       }
     }
     return rtn_list;
   }
 
   public static MAF_Player getMasterPlayer(int game_times, int role_id) {
     List player_list = getMasterPlayerList(game_times);
     if (player_list == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.getMasterPlayerListByArea:getMasterPlayerList failed.");
       return null;
     }
 
     for (MAF_Player player : player_list)
       if (player.getSubAreaId() == SanGuoUtil.getSubAreaId())
       {
         if (player.getId() == role_id)
         {
           return player;
         }
       }
     return null;
   }
 
   public static MAF_Player getMasterPlayerByReligionOrder(int game_times, int area_id, int religion_id, int role_id) {
     int iOrder = 0;
     MAF_Player rtn_player = null;
 
     List player_list = getMasterPlayerListByReligion(game_times, area_id, religion_id);
     if (player_list == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.getMasterPlayerByReligionOrder:getMasterPlayerListByReligion failed.");
       return null;
     }
 
     Comparator comparator = new MAF_ChiBi_Player_Comparator();
     Collections.sort(player_list, comparator);
 
     for (MAF_Player player : player_list) {
       iOrder++;
       player.setOrder(iOrder);
 
       if ((player.getSubAreaId() == area_id) && (player.getId() == role_id)) {
         rtn_player = player;
       }
     }
 
     return rtn_player;
   }
 
   public static List<MAF_Player> getMasterPlayerList(int game_times) {
     String key = "MAF_Religion_Player_List|" + game_times;
     ArrayList list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key);
     if ((list == null) || (list.size() == 0)) {
       list = MAF_Religion_DAO.getMasterPlayerList(game_times, getCurMatchMode());
     }
 
     FluctuantCache.getInstance().putCacheObject(key, list);
     return list;
   }
 
   public static void terminateMasterReligionList(int game_times) {
     String key = "MAF_Religion_RankingList|" + game_times;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void updateMasterReligionList()
   {
     int iMaxNum = 0;
     Calendar c = new GregorianCalendar();
     c.setTimeInMillis(getStartTime());
     c.add(2, -1);
 
     if (updateMasterReligionFlag) {
       return;
     }
 
     ArrayList tmp_list = SectFightLogic.getSectRankListByMonth(c.get(1), c.get(2) + 1);
     if (tmp_list == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.updateMasterReligionList:SectFightLogic.getSectRankListByMonth failed.");
       return;
     }
 
     if (tmp_list.size() == 0) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.updateMasterReligionList:SectFightLogic.getSectRankListByMonth list size = 0.");
       return;
     }
 
     int iCnt = 0;
     List religion_list = new ArrayList();
     for (MAF_Religion_Bean religion : tmp_list)
       if (religion.getState() == 2)
       {
         if (1 == getCurMatchMode())
           iMaxNum = 5;
         else {
           iMaxNum = 3;
         }
         if (iCnt >= iMaxNum)
         {
           break;
         }
         iCnt++;
         MAF_Religion_Bean master_religion = getMasterReligion(getCurMatchTimes(), religion.getSubAreaId(), religion.getId());
         if (master_religion == null)
         {
           religion.setSubAreaId(SanGuoUtil.SUBAREA_ID);
           religion.setMaster_id(ReligionLogic.getMaster_id(religion.getId()));
           religion_list.add(religion);
         }
       }
     MAF_Religion_DAO.insertMasterReligionList(getCurMatchTimes(), getCurMatchMode(), religion_list);
     terminateMasterReligionList(getCurMatchTimes());
     System.out.println("MAF CLIENT INFO:update master religion list complete. religion num = " + religion_list.size());
     updateMasterReligionFlag = true;
   }
 
   public static List<MAF_Religion_Bean> getMasterReligionList(int gameTimes)
   {
     String key = "MAF_Religion_RankingList|" + gameTimes;
     List list = (List)FluctuantCache.getInstance().getCacheObject(key);
     if ((list == null) || (list.size() == 0)) {
       list = MAF_Religion_DAO.getMasterReligionList(gameTimes, getCurMatchMode());
     }
 
     FluctuantCache.getInstance().putCacheObject(key, list);
     return list;
   }
 
   public static ArrayList<MAF_Religion_Bean> getMasterReligionListByArea(int game_times, int area_id) {
     List tmpList = getMasterReligionList(game_times);
     if ((tmpList == null) || (tmpList.size() == 0)) {
       return null;
     }
 
     ArrayList rtnList = new ArrayList();
     for (MAF_Religion_Bean religion : tmpList) {
       if (religion.getSubAreaId() == area_id) {
         rtnList.add(religion);
       }
     }
 
     return rtnList;
   }
 
   public static ArrayList<MAF_Religion_Bean> getMasterReligionListByLvl(int game_times, int lvl) {
     List tmpList = getMasterReligionList(game_times);
     if ((tmpList == null) || (tmpList.size() == 0)) {
       return null;
     }
 
     ArrayList rtnList = new ArrayList();
     for (MAF_Religion_Bean religion : tmpList)
     {
       if ((1 != schedule.getTimes()) || 
         (religion.getType_drew_flag() != 0))
       {
         rtnList.add(religion);
       }
     }
     return rtnList;
   }
 
   public static MAF_Religion_Bean getMasterReligion(int gameTimes, int area_id, int religion_id) {
     List list = getMasterReligionList(gameTimes);
     if ((list == null) || (list.size() == 0)) {
       return null;
     }
 
     for (MAF_Religion_Bean religion : list) {
       if ((religion.getSubAreaId() == area_id) && (religion.getId() == religion_id)) {
         return religion;
       }
     }
 
     return null;
   }
 
   public static void terminateMasterReligionPairList(int gameTimes) {
     String key = "MAF_Religion_PairList|" + gameTimes;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void updateMasterReligionTypeDrewFlag(int game_times, int area_id, int religion_id, int state)
   {
     MAF_Religion_DAO.updateMasterReligionTypeDrew(game_times, getCurMatchMode(), area_id, religion_id, state);
   }
 
   public static void updateMasterReligionPairState(int game_times, int turn_id, int pair_type, int pair_id, int state)
   {
     MAF_Religion_DAO.updateMasterReligionPairState(game_times, turn_id, getCurMatchMode(), pair_type, pair_id, state);
   }
 
   public static ArrayList<ReligionPair> getMasterReligionPairList(int game_times)
   {
     String key = "MAF_Religion_PairList|" + game_times;
     ArrayList list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key);
     if ((list == null) || (list.size() == 0)) {
       list = MAF_Religion_DAO.getMasterReligionPairList(game_times, getCurMatchMode());
     }
 
     FluctuantCache.getInstance().putCacheObject(key, list);
     return list;
   }
 
   public static ArrayList<ReligionPair> getMasterReligionPairListByRnd(int game_times, int turn_id) {
     ArrayList tmpList = getMasterReligionPairList(game_times);
     if ((tmpList == null) || (tmpList.size() == 0)) {
       return null;
     }
 
     ArrayList rtnList = new ArrayList();
     for (ReligionPair pair : tmpList) {
       if ((turn_id == 0) || 
         (pair.getTurn_id() == turn_id))
       {
         rtnList.add(pair);
       }
     }
     return rtnList;
   }
 
   public static ArrayList<ReligionPair> getMasterReligionPairListByArea(int game_times, int turn_id) {
     ArrayList tmpList = getMasterReligionPairList(game_times);
     if ((tmpList == null) || (tmpList.size() == 0)) {
       return null;
     }
 
     ArrayList rtnList = new ArrayList();
     for (ReligionPair pair : tmpList)
       if ((turn_id == 0) || 
         (pair.getTurn_id() == turn_id))
       {
         if ((pair.getSect1_area_id() == SanGuoUtil.getSubAreaId()) || (pair.getSect2_area_id() == SanGuoUtil.getSubAreaId()))
         {
           if ((pair.getSect1_area_id() != SanGuoUtil.getSubAreaId()) || 
             (pair.getDrew_flag() == 3) || (pair.getDrew_flag() == 1))
           {
             if ((pair.getSect2_area_id() != SanGuoUtil.getSubAreaId()) || 
               (pair.getDrew_flag() == 3) || (pair.getDrew_flag() == 2))
             {
               rtnList.add(pair);
             }
           }
         }
       }
     return rtnList;
   }
 
   public static ArrayList<ReligionPair> getMasterReligionPairListByLvl(int game_times, int turn_id, int lvl) {
     ArrayList tmpList = getMasterReligionPairList(game_times);
     if ((tmpList == null) || (tmpList.size() == 0)) {
       return null;
     }
 
     ArrayList rtnList = new ArrayList();
     for (ReligionPair pair : tmpList)
       if ((turn_id == 0) || 
         (pair.getTurn_id() == turn_id))
       {
         if (pair.getPair_type() == lvl)
         {
           rtnList.add(pair);
         }
       }
     return rtnList;
   }
 
   public static ReligionPair getMasterReligionPair(int game_times, int turn_id, int area_id, int religion_id) {
     ArrayList pair_list = getMasterReligionPairList(game_times);
     if (pair_list == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.getMasterReligionPair:getMasterReligionPairList failed.");
       return null;
     }
     for (ReligionPair pair : pair_list)
       if (pair.getTurn_id() == turn_id)
       {
         if ((pair.getSect1_area_id() == area_id) || (pair.getSect2_area_id() == area_id))
         {
           if ((pair.getSect1_id() == religion_id) || (pair.getSect2_id() == religion_id))
           {
             return pair;
           }
         }
       }
     return null;
   }
 
   public static void terminateChampionList() {
     String key = "MAF_Religion_ChampionList";
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static MAF_Religion_Bean getChampion(int gameTimes)
   {
     ArrayList list = getChampionList();
     if ((list == null) || (list.size() == 0)) {
       return null;
     }
 
     for (MAF_Religion_Bean rel : list) {
       if (rel.getGameTimes() == gameTimes) {
         return rel;
       }
     }
 
     return null;
   }
 
   public static ArrayList<MAF_Religion_Bean> getChampionList() {
     String key = "MAF_Religion_ChampionList";
     ArrayList list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key);
     if (list == null) {
       list = MAF_Religion_DAO.getChampionList();
     }
 
     FluctuantCache.getInstance().putCacheObject(key, list);
     return list;
   }
 
   public static ArrayList<MAF_Religion_Bean> getWinnerList(int gameTimes) {
     String key = "MAF_Religion_WinnerList|" + gameTimes;
     ArrayList list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key);
     if ((list == null) || (list.size() == 0)) {
       list = MAF_Religion_DAO.getWinnerList(gameTimes, getCurMatchMode());
     }
 
     FluctuantCache.getInstance().putCacheObject(key, list);
     return list;
   }
 
   public static ArrayList<MAF_Religion_Bean> getSubAreaWinnerList(int gameTimes) {
     ArrayList rtnList = new ArrayList();
     ArrayList tmpList = getWinnerList(gameTimes);
     if ((tmpList == null) || (tmpList.size() == 0)) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religioin_Logic.getSubAreaWinnerList:getWinnerList failed. game times = " + schedule.getTimes());
       return null;
     }
 
     for (MAF_Religion_Bean rel : tmpList) {
       if (rel.getSubAreaId() == SanGuoUtil.getSubAreaId()) {
         rtnList.add(rel);
       }
     }
 
     return rtnList;
   }
 
   public static void updateScheduleState(int match_id, int state) {
     schedule.setState(state);
     MAF_DAO.updateScheduleState(match_id, state);
   }
 
   public static void sendSortitionMessage()
   {
     if (!isRunning()) {
       ChatLogic.broadcastOnlinePlayer(20, 200, "'跨区教派战'开始.");
       return;
     }
 
     if (!startMsgFlag) {
       ChatLogic.broadcastOnlinePlayer(20, 200, "'跨区教派战'开始.");
       startMsgFlag = true;
     }
   }
 
   public static void updateMasterReligionPlayerQualify(int role_id, int status)
   {
     MAF_Religion_DAO.updateMasterPlayerQualify(getCurMatchTimes(), getCurMatchMode(), SanGuoUtil.getSubAreaId(), role_id, status);
     terminateMasterPlayerList(getCurMatchTimes());
   }
 
   public static List<MAF_Player> getQualifiyPlayerList_m(int religion_id)
   {
     List rtn_list = new ArrayList();
 
     List tmp_list = ReligionLogic.getMemList(religion_id, 0);
     if (tmp_list == null) {
       System.out.println("MAF SERVER DEBUG:MAF_Religion_Logic.getQualifiyPlayerList_m:ReligionLogic.getMemList failed.");
       return null;
     }
 
     for (MyReligion_Bean religion_mem : tmp_list) {
       MAF_Player player = new MAF_Player();
       player.setSubAreaId(SanGuoUtil.getSubAreaId());
       player.setReligionId(religion_mem.getId());
       player.setId(religion_mem.getUser_id());
       player.setName(religion_mem.getUser_name());
       player.setLvl(religion_mem.getUser_level());
       player.setQualify_status(1);
       rtn_list.add(player);
     }
 
     return rtn_list;
   }
 
   public static List<MAF_Player> getQualifiyPlayerList(int religion_id, int year, int month) {
     int iPlayerTimes = 19;
     MAF_Player player = null;
     List rtn_list = new ArrayList();
 
     List tmp_list = SectFightLogic.getSectPlayerRankListByMonth(religion_id, year, month);
     if (tmp_list == null) {
       System.out.println("MAF SERVER DEBUG:MAF_Religion_Logic.getQualifyPlayerList:SectFightLogic.getSectPlayerRankListByMonth failed.");
       return null;
     }
 
     if (tmp_list.size() < iPlayerTimes) {
       iPlayerTimes = tmp_list.size();
     }
     int count = 0;
 
     for (int iPlayerCnt = 0; iPlayerCnt < iPlayerTimes; iPlayerCnt++) {
       player = (MAF_Player)tmp_list.get(iPlayerCnt);
       if (player == null) {
         System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.getQualifiyPlayerList:walk tmpList failed.");
       }
       else if (player.getId() != ReligionLogic.getMaster_id(religion_id))
       {
         if (count < 14) {
           player.setQualify_status(1);
         }
         else {
           player.setQualify_status(0);
         }
         count++;
         rtn_list.add(player);
 
         if (count == 18)
         {
           break;
         }
       }
     }
     MAF_Player leader = getReligionLeader(religion_id);
     if (leader == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.getQualifiyPlayerList:getReligionLeader failed. religion id = " + religion_id);
     }
     else {
       leader.setQualify_status(1);
       rtn_list.add(leader);
     }
 
     return rtn_list;
   }
 
   public static MAF_Player getReligionLeader(int religion_id)
   {
     return MAF_Religion_DAO.getReligionLeader(religion_id);
   }
 
   public static void updateAwarded(int gameTimes, int roleid) {
     MAF_Religion_DAO.updateMasterPlayerAwarded(gameTimes, getCurMatchMode(), SanGuoUtil.getSubAreaId(), roleid);
   }
 
   public static void clearPlayerTitle(int catalog_id)
   {
     TitleDAO.clearPlayerTitle(catalog_id);
   }
 
   public static void truncateMasterPlayerListByReligion(int game_times, int area_id, int religion_id)
   {
     MAF_Religion_DAO.truncateMasterPlayerListByReligion(game_times, getCurMatchMode(), area_id, religion_id);
   }
 
   public static boolean isWinArea(int game_times)
   {
     int iCntSelf = 0;
     int iCntOpp = 0;
     List tmp_list = getMasterReligionList(game_times);
     if (tmp_list == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.isWinArea:getMasterPlayerList failed.");
       return false;
     }
 
     for (MAF_Religion_Bean religion : tmp_list) {
       if (religion.getSubAreaId() == SanGuoUtil.getSubAreaId())
         iCntSelf += religion.getPoint();
       else {
         iCntOpp += religion.getPoint();
       }
     }
 
     if (iCntSelf > iCntOpp) {
       return true;
     }
 
     return false;
   }
 
   public static void prizeForKuaNian2014(int role_id, SanguoRequest req, SanguoResponse rps, GLN_Page_Pack gpPack)
   {
     synchronized (get_prize) {
       MAF_Player player = getMasterPlayer(getCurMatchTimes() - 1, role_id);
       if (player == null)
       {
         return;
       }
 
       MyReligion_Bean myReligion = ReligionLogic.getUserReligion(role_id);
       if (myReligion == null) {
         System.out.println("MAF SERVER DEBUG:MAF_Religion_Logic.prize:ReligionLogic.getUserReligion failed. role id = " + role_id);
         return;
       }
 
       MAF_Religion_Bean master_religion = getMasterReligion(getCurMatchTimes() - 1, SanGuoUtil.getSubAreaId(), myReligion.getId());
       if (master_religion == null) {
         System.out.println("MAF SERVER DEBUG:MAF_Religion_Logic.prize:getMasterReligion failed. religion id = " + myReligion.getId());
         return;
       }
 
       int iMoney = 0;
       String strTitle = null;
       int iOrder = master_religion.getOrder();
 
       String strMsg = "恭喜我区" + master_religion.getName() + "在第一届暑期年度跨区教派战中获得第" + 
         iOrder + "名,成员" + player.getName() + "领取参赛奖励";
 
       if (1 == iOrder) {
         iMoney = 50000;
         TempLogic.userAddGold(role_id, iMoney, 61, 0, 0);
         strMsg = strMsg + "," + iMoney + "金砖";
       } else if (2 == iOrder) {
         iMoney = 30000;
         TempLogic.userAddGold(role_id, iMoney, 61, 0, 0);
         strMsg = strMsg + "," + iMoney + "金砖";
       } else if (3 == iOrder) {
         iMoney = 20000;
         TempLogic.userAddGold(role_id, iMoney, 61, 0, 0);
         strMsg = strMsg + "," + iMoney + "金砖";
       } else if ((iOrder >= 4) && (iOrder <= 10)) {
         iMoney = 10000;
         TempLogic.userAddGold(role_id, iMoney, 61, 0, 0);
         strMsg = strMsg + "," + iMoney + "金砖";
       } else if ((iOrder >= 11) && (iOrder <= 20)) {
         iMoney = 5000;
         TempLogic.userAddGold(role_id, iMoney, 61, 0, 0);
         strMsg = strMsg + "," + iMoney + "金砖";
       } else if ((iOrder >= 21) && (iOrder <= 30)) {
         iMoney = 3000;
         TempLogic.userAddGold(role_id, iMoney, 61, 0, 0);
         strMsg = strMsg + "," + iMoney + "金砖";
       }
 
       if (player.getLvl() < User.getPlayerLvlLimit(role_id, User.getRoleType(req.getSid()))) {
         int count = SanGuoLogic.getStandarExp(player.getLvl()) * (
           player.getSum_win_cnt() * 20 + (player.getSum_times() - player.getSum_win_cnt()) * 10);
         if (count > 0) {
           User.increateRoleExp(role_id, count);
           User.reloadUserRole(role_id);
           User.playerUpgradeOffline(role_id);
           User.reloadUserRole(role_id);
           strMsg = strMsg + "," + count + "经验";
         }
       } else {
         int count = SanGuoLogic.getStandarExp(player.getLvl()) * (
           player.getSum_win_cnt() * 20 + (player.getSum_times() - player.getSum_win_cnt()) * 10);
         if ((count > 0) && 
           (TransformLogic.addTransformTQExp(role_id, User.getRoleType(req.getSid()), count) > 0)) {
           strMsg = strMsg + "," + count + "经验";
         }
 
       }
 
       MAF_Logic.updateMasterPlayerAwarded(2, schedule.getTimes() - 1, schedule.getGame_mode(), role_id);
       terminateMasterPlayerList(getCurMatchTimes() - 1);
       ChatLogic.sendWordChat(strMsg);
       ChatLogic.addSystemMessage(role_id, strMsg);
       RequestProcess.sendMsgBox(rps, strMsg);
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.MAF_Religion_Logic
 * JD-Core Version:    0.6.2
 */