 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MAF_Player;
 import com.game.xiyou.bean.MatchSchedule;
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.ReligionPair;
 import com.game.xiyou.db.MAF_ChiBi_DAO;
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
 
 public class MAF_ChiBi_Logic
 {
   private static long startTime;
   private static long endTime;
   private static boolean initFlag = false;
   private static boolean startMsgFlag = false;
   private static MatchSchedule schedule = null;
   public static final int MAF_CHIBI_STATE_INIT = 0;
   public static final int MAF_CHIBI_STATE_IDLE = 1;
   public static final int MAF_CHIBI_STATE_RUN = 2;
   public static final int MAF_CHIBI_STATE_AWARD = 3;
   public static final int MAF_CHIBI_SIDE_SELF = 0;
   public static final int MAF_CHIBI_SIDE_OPP = 1;
   public static final int MAF_CHIBI_AWARD_TYPE_WIN = 1;
   public static final int MAF_CHIBI_AWARD_TYPE_FAIL = 0;
 
   public static void init()
   {
     if (!SanGuoUtil.has_MAF_ChiBi) {
       return;
     }
 
     if (initFlag) {
       return;
     }
 
     SubAreaLogic.loadSubArea();
 
     schedule = MAF_Logic.getArenaSchedule(3);
     if ((schedule == null) || (schedule.getId() == 0)) {
       System.out.println("MAF CLIENT DEBUG:MAF_Merge_Logic.init:getArenaSchedule failed.");
       return;
     }
 
     setStartTime(schedule.getBegin().getTime() + schedule.getDeviation());
     setEndTime(schedule.getEnd().getTime() + schedule.getDeviation());
 
     initFlag = true;
   }
 
   public static void run()
   {
     if (!SanGuoUtil.has_MAF_ChiBi) {
       return;
     }
 
     if (isMatchEnd())
     {
       resetMatch();
       return;
     }
   }
 
   public static void resetMatch()
   {
     terminateMasterPlayerList(getCurMatchTimes());
     startTime = 0L;
     endTime = 0L;
     initFlag = false;
     startMsgFlag = false;
     schedule = null;
 
     init();
   }
 
   public static boolean isEnterHeFuHd(int roleid)
   {
     MAF_Player player = getMasterPlayerBySideOrder(getCurMatchTimes(), SanGuoUtil.getSubAreaId(), roleid, 
       0);
 
     if ((player == null) || (player.getSum_times() == 0)) {
       player = MAF_Single_Logic.getMasterPlayerBySideOrder(getCurMatchTimes(), SanGuoUtil.getSubAreaId(), roleid);
     }
     if ((player == null) || (player.getSum_times() == 0)) {
       MyReligion_Bean myReligion = ReligionLogic.getUserReligion(roleid);
       if (myReligion != null) {
         player = MAF_Religion_Logic.getMasterPlayerByReligionOrder(MAF_Religion_Logic.getCurMatchTimes(), SanGuoUtil.getSubAreaId(), 
           myReligion.getId(), roleid);
       }
     }
     if ((player != null) && (player.getSum_times() != 0)) {
       return true;
     }
     return false;
   }
 
   public static void sendMessage() {
     if (!isRunning()) {
       return;
     }
 
     if (!startMsgFlag) {
       ChatLogic.broadcastOnlinePlayer(20, 200, "'金戈铁马'活动开始.");
       startMsgFlag = true;
     }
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
 
   public static boolean isShowIndex() {
     Calendar b = new GregorianCalendar();
 
     if ((schedule == null) || (schedule.getId() == 0)) {
       return false;
     }
 
     b.setTimeInMillis(startTime);
     if (Calendar.getInstance().get(1) != b.get(1)) {
       return false;
     }
 
     if (Calendar.getInstance().get(6) >= b.get(6) - 1) {
       return true;
     }
     if (Calendar.getInstance().get(2) != b.get(2) - 1) {
       return false;
     }
 
     if (Calendar.getInstance().get(5) > b.get(5) + 6) {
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
 
   public static String getStartLeavingTime() {
     String str = new String();
 
     if (isRunning()) {
       str = "活动正在进行";
     }
     else if (schedule != null) {
       str = "距第" + schedule.getRnd() + "轮开始还有:" + SanGuoUtil.getLeavingTime(Util.formatTime(startTime, "yyyy-MM-dd HH:mm:ss"));
     }
 
     return str;
   }
 
   public static int getServer() {
     if (schedule == null) {
       return 0;
     }
 
     return schedule.getServer();
   }
 
   public static int getState() {
     if (schedule == null) {
       return 0;
     }
 
     return schedule.getState();
   }
 
   public static int getMatchID() {
     if (schedule == null) {
       return 0;
     }
 
     return schedule.getId();
   }
 
   public static long getStartTime() {
     return startTime;
   }
 
   private static void setStartTime(long bTime) {
     startTime = bTime;
   }
 
   private static boolean isMatchEnd()
   {
     if ((0L != startTime) && (System.currentTimeMillis() > endTime)) {
       return true;
     }
     return false;
   }
 
   public static long getEndTime() {
     return endTime;
   }
 
   private static void setEndTime(long bTime) {
     endTime = bTime;
   }
 
   public static boolean allowPrize(int roleid)
   {
     if (schedule == null) {
       return false;
     }
 
     if (1 == schedule.getState()) {
       return false;
     }
 
     MAF_Player player = getMasterPlayer(schedule.getTimes() - 1, SanGuoUtil.getSubAreaId(), roleid);
     if ((player == null) || (player.getOrder() == 0)) {
       return false;
     }
 
     if (1 == player.getAwarded()) {
       return false;
     }
 
     return true;
   }
 
   public static void prize(int role_id, SanguoRequest req, SanguoResponse rps, GLN_Page_Pack gpPack) {
     if (schedule == null) {
       return;
     }
 
     MAF_Player player = getMasterPlayer(schedule.getTimes() - 1, SanGuoUtil.getSubAreaId(), role_id);
     if (player == null) {
       System.out.println("MAF SERVER DEBUG:MAF_Single_Logic.prize:get winner failed. roleid " + role_id);
       return;
     }
 
     if (1 == player.getAwarded()) {
       return;
     }
     MAF_Logic.updateMasterPlayerAwarded(schedule.getId(), schedule.getTimes() - 1, schedule.getGame_mode(), role_id);
     terminateMasterPlayerList(schedule.getTimes() - 1);
 
     int iMoney = 0;
     String strMsg = "恭喜我区" + player.getName() + "在金戈铁马活动中获得我区第" + player.getOrder() + "名,领取参赛奖励";
 
     if (1 == player.getLucky()) {
       if (1 == player.getOrder()) {
         iMoney = 10000;
         TempLogic.userAddGold(role_id, iMoney, 61, 0, 0);
         strMsg = strMsg + "," + iMoney + "金砖";
 
         Goods_Logic.userAddGoods(role_id, 149, 10, 90);
         strMsg = strMsg + ",特级心法书10本";
       } else if (2 == player.getOrder()) {
         iMoney = 5000;
         TempLogic.userAddGold(role_id, iMoney, 61, 0, 0);
         strMsg = strMsg + "," + iMoney + "金砖";
 
         Goods_Logic.userAddGoods(role_id, 149, 10, 90);
         strMsg = strMsg + ",特级心法书10本";
       } else if (3 == player.getOrder()) {
         iMoney = 2000;
         TempLogic.userAddGold(role_id, iMoney, 61, 0, 0);
         strMsg = strMsg + "," + iMoney + "金砖";
 
         Goods_Logic.userAddGoods(role_id, 149, 10, 90);
         strMsg = strMsg + ",特级心法书10本";
       } else if ((player.getOrder() >= 4) && (player.getOrder() <= 10)) {
         iMoney = 1000;
         TempLogic.userAddGold(role_id, iMoney, 61, 0, 0);
         strMsg = strMsg + "," + iMoney + "金砖";
 
         Goods_Logic.userAddGoods(role_id, 149, 10, 90);
         strMsg = strMsg + ",特级心法书10本";
       } else if ((player.getOrder() >= 10) && (player.getOrder() <= 50))
       {
         Goods_Logic.userAddGoods(role_id, 149, 10, 90);
         strMsg = strMsg + ",特级心法书10本";
       }
       else {
         TempLogic.userAddMoney(role_id, 20000, 61, 0, 0);
         strMsg = strMsg + ",20000银两";
       }
     } else if ((player.getLucky() == 0) && 
       (player.getOrder() <= 50))
     {
       Goods_Logic.userAddGoods(role_id, 149, 10, 90);
       strMsg = strMsg + ",特级心法书10本";
     }
 
     if (player.getLvl() < User.getPlayerLvlLimit(role_id, User.getRoleType(req.getSid()))) {
       int count = SanGuoLogic.getStandarExp(player.getLvl()) * (player.getSum_point() * 10);
       if (count > 0) {
         User.increateRoleExp(role_id, count);
         User.reloadUserRole(role_id);
         User.playerUpgradeOffline(role_id);
         User.reloadUserRole(role_id);
         strMsg = strMsg + "," + count + "经验";
       }
     } else {
       int count = SanGuoLogic.getStandarExp(player.getLvl()) * (player.getSum_point() * 10);
       if ((count > 0) && 
         (TransformLogic.addTransformTQExp(role_id, User.getRoleType(req.getSid()), count) > 0)) {
         strMsg = strMsg + "," + count + "经验,由于您已达到最高级别,所得经验自动注入提前转职所欠经验";
       }
 
     }
 
     ChatLogic.sendWordChat(strMsg);
     ChatLogic.addSystemMessage(role_id, strMsg);
     RequestProcess.sendMsgBox(rps, strMsg);
   }
 
   public static void prize_m(int role_id, SanguoRequest req, SanguoResponse rps, GLN_Page_Pack gpPack)
   {
     int mode = req.getP2();
     int match_id = 0;
     int iGold = 0;
     String strMsg = null;
     MAF_Player player = null;
 
     String ur_name = TempLogic.getUserName(role_id);
     strMsg = "恭喜" + ur_name + "在第" + (mode + 1) + "天跨区征服战中获得";
 
     switch (mode) {
     case 0:
       match_id = 3;
       int myAreaPoint = getMasterSubAreaPoint(getCurMatchTimes(), 0);
       int oppAreaPoint = getMasterSubAreaPoint(getCurMatchTimes(), 1);
       player = getMasterPlayerBySideOrder(getCurMatchTimes(), SanGuoUtil.getSubAreaId(), role_id, 
         0);
       if ((player == null) || (player.getSum_times() == 0)) {
         RequestProcess.sendMsgBox(rps, "您没有参加当天的比赛");
         return;
       }
       if (player.getAwarded() != 0) {
         RequestProcess.sendMsgBox(rps, "您已经领取过奖励");
         return;
       }
       if (myAreaPoint > oppAreaPoint) {
         if (1 == player.getOrder()) {
           iGold = 10000;
           TempLogic.userAddGold(role_id, iGold, 61, 0, 0);
           strMsg = strMsg + iGold + "金砖";
         } else if (2 == player.getOrder()) {
           iGold = 5000;
           TempLogic.userAddGold(role_id, iGold, 61, 0, 0);
           strMsg = strMsg + iGold + "金砖";
         } else if (3 == player.getOrder()) {
           iGold = 2000;
           TempLogic.userAddGold(role_id, iGold, 61, 0, 0);
           strMsg = strMsg + iGold + "金砖";
         } else if ((player.getOrder() >= 4) && (player.getOrder() <= 10)) {
           iGold = 1000;
           TempLogic.userAddGold(role_id, iGold, 61, 0, 0);
           strMsg = strMsg + iGold + "金砖";
         }
       }
       break;
     case 1:
       match_id = 1;
       player = MAF_Single_Logic.getMasterPlayerBySideOrder(MAF_Single_Logic.getCurMatchTimes(), SanGuoUtil.getSubAreaId(), role_id);
 
       if ((player == null) || (player.getSum_times() == 0)) {
         RequestProcess.sendMsgBox(rps, "您没有参加当天的比赛");
         return;
       }
       if (player.getAwarded() != 0) {
         RequestProcess.sendMsgBox(rps, "您已经领取过奖励");
         return;
       }
       int myAreaPoint = MAF_Single_Logic.getMyAreaPoint(MAF_Single_Logic.getCurMatchTimes());
       int oppAreaPoint = MAF_Single_Logic.getOppAreaPoint(MAF_Single_Logic.getCurMatchTimes());
       if (myAreaPoint > oppAreaPoint) {
         if (1 == player.getOrder()) {
           iGold = 10000;
           TempLogic.userAddGold(role_id, iGold, 61, 0, 0);
           strMsg = strMsg + iGold + "金砖";
         } else if (2 == player.getOrder()) {
           iGold = 5000;
           TempLogic.userAddGold(role_id, iGold, 61, 0, 0);
           strMsg = strMsg + iGold + "金砖";
         } else if (3 == player.getOrder()) {
           iGold = 2000;
           TempLogic.userAddGold(role_id, iGold, 61, 0, 0);
           strMsg = strMsg + iGold + "金砖";
         } else if ((player.getOrder() >= 4) && (player.getOrder() <= 10)) {
           iGold = 1000;
           TempLogic.userAddGold(role_id, iGold, 61, 0, 0);
           strMsg = strMsg + iGold + "金砖";
         }
       }
       break;
     case 2:
       match_id = 2;
       MyReligion_Bean myReligion = ReligionLogic.getUserReligion(role_id);
       if (myReligion == null) {
         System.out.println("MAF SERVER DEBUG:MAF_ChiBi_Logic.prize_m:ReligionLogic.getUserReligion failed. role id = " + role_id);
         return;
       }
 
       player = MAF_Religion_Logic.getMasterPlayerByReligionOrder(MAF_Religion_Logic.getCurMatchTimes(), SanGuoUtil.getSubAreaId(), 
         myReligion.getId(), role_id);
 
       if ((player == null) || (player.getSum_times() == 0)) {
         RequestProcess.sendMsgBox(rps, "您没有参加当天的比赛");
         return;
       }
       if (player.getAwarded() != 0) {
         RequestProcess.sendMsgBox(rps, "您已经领取过奖励");
         return;
       }
 
       boolean isWinerSect = false;
       ReligionPair pair = MAF_Religion_Logic.getMasterReligionPair(getCurMatchTimes(), 1, SanGuoUtil.getSubAreaId(), myReligion.getId());
       if (pair != null) {
         if ((pair.getWinner() == 1) && (pair.getSect1_area_id() == SanGuoUtil.getSubAreaId()) && (pair.getSect1_id() == myReligion.getId()))
           isWinerSect = true;
         else if ((pair.getWinner() == 2) && (pair.getSect2_area_id() == SanGuoUtil.getSubAreaId()) && (pair.getSect2_id() == myReligion.getId())) {
           isWinerSect = true;
         }
       }
       if ((isWinerSect) && (player.getOrder() <= 10)) {
         ArmingLogic.create_Rnd_stone_for_user(role_id, 9, 9);
         strMsg = strMsg + ",9级宝石1块";
         TempLogic.userAddMoney(role_id, 10000, 61, 0, 0);
         strMsg = strMsg + ",10000银两";
       }
       break;
     default:
       System.out.println("MAF SERVER DEBUG:MAF_ChiBi_Logic.prize_m:invalid mode = " + mode);
     }
 
     if ((player != null) && (player.getSum_times() != 0) && (player.getAwarded() == 0)) {
       int iExp = 0;
       int iStandardExp = SanGuoLogic.getStandarExp(User.getLvl(role_id));
       if (User.getLvl(role_id) < User.getPlayerLvlLimit(role_id, User.getRoleType(req.getSid()))) {
         iExp = iStandardExp * 20 * player.getSum_win_cnt() + iStandardExp * 10 * (player.getSum_times() - player.getSum_win_cnt());
         User.increateRoleExp(role_id, iExp);
         User.reloadUserRole(role_id);
         User.playerUpgradeOffline(role_id);
         User.reloadUserRole(role_id);
         strMsg = strMsg + iExp + "经验奖励";
       } else {
         iExp = iStandardExp * 20 * player.getSum_win_cnt() + iStandardExp * 10 * (player.getSum_times() - player.getSum_win_cnt());
         if ((iExp > 0) && 
           (TransformLogic.addTransformTQExp(role_id, User.getRoleType(req.getSid()), iExp) > 0)) {
           strMsg = strMsg + iExp + "经验奖励,由于您已达到最高级别,所得经验自动注入提前转职所欠经验";
         }
       }
     }
 
     MAF_Logic.updateMasterPlayerAwarded(match_id, 1, 1, role_id);
     switch (mode) {
     case 0:
       terminateMasterPlayerList(1);
       break;
     case 1:
       MAF_Single_Logic.terminateRankingList(1);
       break;
     case 2:
       MAF_Religion_Logic.terminateMasterPlayerList(1);
       break;
     }
 
     ChatLogic.sendWordChat(strMsg);
     ChatLogic.addSystemMessage(role_id, strMsg);
     RequestProcess.sendMsgBox(rps, strMsg);
   }
 
   public static void terminateMasterPlayerList(int game_times)
   {
     String key = "MAF_ChiBi_Player_List|" + game_times;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static List<MAF_Player> getMasterPlayerList(int game_times)
   {
     String key = "MAF_ChiBi_Player_List|" + game_times;
     ArrayList list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key);
     if ((list == null) || (list.size() == 0)) {
       list = MAF_ChiBi_DAO.getMasterPlayerList(game_times, getCurMatchMode());
     }
 
     FluctuantCache.getInstance().putCacheObject(key, list);
     return list;
   }
 
   public static int getMasterSubAreaPoint(int game_times, int side) {
     int iCnt = 0;
     List tmp_list = getMasterPlayerList(game_times);
     if (tmp_list == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.getMasterSubAreaPoint:getMasterPlayerList failed.");
       return 0;
     }
 
     for (MAF_Player player : tmp_list) {
       if (side == 0) {
         if (player.getSubAreaId() == SanGuoUtil.getSubAreaId()) {
           iCnt += player.getSum_point();
         }
       }
       else if (player.getSubAreaId() != SanGuoUtil.getSubAreaId()) {
         iCnt += player.getSum_point();
       }
 
     }
 
     return iCnt;
   }
 
   public static List<MAF_Player> getMasterPlayerListBySide(int game_times, int side) {
     List tmp_list = getMasterPlayerList(game_times);
     if (tmp_list == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.getMasterPlayerListByReligion:getMasterPlayerList failed.");
       return null;
     }
 
     List rtn_list = new ArrayList();
     for (MAF_Player player : tmp_list) {
       if (side == 0) {
         if (player.getSubAreaId() != SanGuoUtil.getSubAreaId())
           continue;
       }
       else if (side == 1) {
         if (player.getSubAreaId() == SanGuoUtil.getSubAreaId())
           continue;
       }
       else {
         System.out.println("MAF CLIENT DEBUG:MAF_ChiBi_Logic.getMasterPlayerListBySide:invalid side = " + side);
         continue;
       }
 
       rtn_list.add(player);
     }
 
     return rtn_list;
   }
 
   public static MAF_Player getMasterPlayerBySideOrder(int game_times, int area_id, int role_id, int side) {
     int iOrder = 0;
     MAF_Player rtn_player = null;
     List tmp_list = getMasterPlayerList(game_times);
     if (tmp_list == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.getMasterPlayerListByReligion:getMasterPlayerList failed.");
       return null;
     }
 
     List rtn_list = new ArrayList();
     for (MAF_Player player : tmp_list) {
       if (side == 0) {
         if (player.getSubAreaId() != SanGuoUtil.getSubAreaId())
           continue;
       }
       else if (side == 1) {
         if (player.getSubAreaId() == SanGuoUtil.getSubAreaId())
           continue;
       }
       else {
         System.out.println("MAF CLIENT DEBUG:MAF_ChiBi_Logic.getMasterPlayerListBySide:invalid side = " + side);
         continue;
       }
 
       rtn_list.add(player);
     }
 
     Comparator comparator = new MAF_ChiBi_Player_Comparator();
     Collections.sort(rtn_list, comparator);
     for (MAF_Player player : rtn_list) {
       iOrder++;
       player.setOrder(iOrder);
 
       if ((player.getSubAreaId() == area_id) && (player.getId() == role_id)) {
         rtn_player = player;
       }
     }
     return rtn_player;
   }
 
   public static MAF_Player getMasterPlayer(int game_times, int area_id, int role_id) {
     List player_list = getMasterPlayerList(game_times);
     if (player_list == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_ChiBi_Logic.getMasterPlayer:getMasterPlayerList failed.");
       return null;
     }
 
     for (MAF_Player player : player_list)
       if (player.getSubAreaId() == area_id)
       {
         if (player.getId() == role_id)
         {
           return player;
         }
       }
     return null;
   }
 
   public static boolean isWinArea(int game_times) {
     int iCntSelf = 0;
     int iCntOpp = 0;
     List tmp_list = getMasterPlayerList(game_times);
     if (tmp_list == null) {
       System.out.println("MAF CLIENT DEBUG:MAF_Religion_Logic.isWinArea:getMasterPlayerList failed.");
       return false;
     }
 
     for (MAF_Player player : tmp_list) {
       if (player.getSubAreaId() == SanGuoUtil.getSubAreaId())
         iCntSelf += player.getSum_point();
       else {
         iCntOpp += player.getSum_point();
       }
     }
 
     if (iCntSelf > iCntOpp) {
       return true;
     }
 
     return false;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.MAF_ChiBi_Logic
 * JD-Core Version:    0.6.2
 */