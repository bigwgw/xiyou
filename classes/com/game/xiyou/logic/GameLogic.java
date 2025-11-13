 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.DaxiaoBean;
 import com.game.xiyou.bean.DaxiaoItemBean;
 import com.game.xiyou.bean.DouquanBean;
 import com.game.xiyou.bean.DouquanItemBean;
 import com.game.xiyou.bean.FarmMessage_Bean;
 import com.game.xiyou.bean.FarmType_Bean;
 import com.game.xiyou.bean.FarmWarehouse_bean;
 import com.game.xiyou.bean.Farm_Bean;
 import com.game.xiyou.bean.Game_caiquan;
 import com.game.xiyou.bean.JuemenBean;
 import com.game.xiyou.bean.JuemenItemBean;
 import com.game.xiyou.bean.MatchBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.GameDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Date;
 
 public class GameLogic
 {
   public static String create_caiquan_silver = "";
 
   private static String caiquan = "";
 
   public static ArrayList<Game_caiquan> getChallengerItem()
   {
     ArrayList list = null;
 
     String key = "getChallengerItem";
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = GameDAO.getChallengerItem();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void clearcache(int user) {
     String key = "";
 
     key = "getChallengerItem";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserGoodsList|" + user + "|2";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserGoodsList|" + user + "|3";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserGoodsList|" + user + "|4";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserGoodsList|" + user + "|7";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserGoodsList|" + user + "|8";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserGoodsList|" + user + "|5";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserGoodsList|" + user + "|6";
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static Game_caiquan getAnswerCount(int user_id)
   {
     return GameDAO.getAnswerCountDAO(user_id);
   }
 
   public static Game_caiquan getChallengerInfo(int id) {
     return GameDAO.getChallenger(id);
   }
 
   public static ArrayList<Game_caiquan> getMyChallengerItem(int user_id)
   {
     ArrayList list = null;
     String key = "getMyChallengerItem|" + user_id;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = GameDAO.getMyChallengerItemDAO(user_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<Game_caiquan> getMyAnswerItem(int user_id)
   {
     ArrayList list = null;
     String key = "getMyAnswerItem|" + user_id;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = GameDAO.getMyAnswerItemDAO(user_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<Game_caiquan> getWinUserItem()
   {
     ArrayList list = null;
     String key = "getWinUserItem";
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = GameDAO.getWinUserItem();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<Game_caiquan> getFundUserItem()
   {
     ArrayList list = null;
     String key = "getFundUserItem";
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = GameDAO.getFundUserItem();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void addChallenger(int user_id, int bet, int value)
   {
     synchronized (create_caiquan_silver) {
       if (TempLogic.getUserMoney(user_id) > bet) {
         int ff = TempLogic.userAddMoney(user_id, bet * -1, 17, 0, 0);
         if (ff > 0) {
           GameDAO.addChallenger(user_id, bet, value);
           String key = "getChallengerItem";
           FluctuantCache.getInstance().terminateCacheObject(key);
           String key1 = "getMyChallengerItem|" + user_id;
           FluctuantCache.getInstance().terminateCacheObject(key1);
         }
       }
     }
   }
 
   public static void addNpcChallenger(int user_id, int bet, int value) {
     GameDAO.addChallenger(user_id, bet, value);
     String key = "getChallengerItem";
     FluctuantCache.getInstance().terminateCacheObject(key);
     String key1 = "getMyChallengerItem|" + user_id;
     FluctuantCache.getInstance().terminateCacheObject(key1);
   }
 
   public static String change(int value) {
     String str = "";
     if (value == 1)
       str = "石头";
     else if (value == 2)
       str = "剪刀";
     else if (value == 3) {
       str = "布";
     }
     return str;
   }
 
   public static void AnswerChallenger(int Challenger_user_id, int Answer_user_id, int state, int bet, int bonus, int id, int c_value, int value)
   {
     synchronized (caiquan) {
       String msg = "";
 
       int i = GameDAO.AnswerChallengerDAO(id, Answer_user_id, state);
       if (i > 0) {
         if (state == 1)
         {
           if (Challenger_user_id != 1000) {
             TempLogic.userAddMoney(Challenger_user_id, bet + bonus, 17, 0, 0);
             GameDAO.insert_daxiao_record(Challenger_user_id, bet + bonus, 0);
           }
           TempLogic.userAddMoney(Answer_user_id, bet * -1, 17, 0, 0);
           GameDAO.updateUserLog(Challenger_user_id, bonus, 1, 1);
           GameDAO.updateUserLog(Answer_user_id, bet, 2, -1);
           if (Challenger_user_id > 0) {
             AccomplishmentLogic.updateAccomplishment(Challenger_user_id, 29, 0, 1);
           }
           msg = RoleLogic.getRoleName(Answer_user_id) + "接受您的猜拳挑战,您出" + change(c_value) + ",对方出" + change(value) + ",您获胜,赚取" + bonus + "银";
         } else if (state == 2) {
           TempLogic.userAddMoney(Answer_user_id, bonus, 17, 0, 0);
           GameDAO.insert_daxiao_record(Answer_user_id, bonus, 0);
           GameDAO.updateUserLog(Challenger_user_id, bet, 1, -1);
           GameDAO.updateUserLog(Answer_user_id, bonus, 2, 1);
           if (Answer_user_id > 0) {
             AccomplishmentLogic.updateAccomplishment(Answer_user_id, 29, 0, 1);
           }
           msg = RoleLogic.getRoleName(Answer_user_id) + "接受您的猜拳挑战,您出" + change(c_value) + ",对方出" + change(value) + ",您失败,输了" + bet + "银";
         } else if (state == 3)
         {
           if (Challenger_user_id != 1000) {
             TempLogic.userAddMoney(Challenger_user_id, bet, 17, 0, 0);
           }
           GameDAO.updateUserLog(Challenger_user_id, 0, 1, 0);
           GameDAO.updateUserLog(Answer_user_id, 0, 2, 0);
           msg = RoleLogic.getRoleName(Answer_user_id) + "接受您的猜拳挑战,您出" + change(c_value) + ",对方出" + change(value) + ",平局";
         } else if (state == 4)
         {
           if (Challenger_user_id != 1000)
             TempLogic.userAddMoney(Challenger_user_id, bet, 17, 0, 0);
         }
         else if (state == 5)
         {
           if (Challenger_user_id != 1000) {
             TempLogic.userAddMoney(Challenger_user_id, bet, 17, 0, 0);
           }
         }
         ChatLogic.addPrivateChat(1000, "系统", Challenger_user_id, "", msg);
         GameDAO.updateChallengerState(Challenger_user_id, state, Answer_user_id);
         GameDAO.updateChallengerState(Challenger_user_id, state, Answer_user_id);
         String key = "getChallengerItem";
         FluctuantCache.getInstance().terminateCacheObject(key);
         String key1 = "getMyAnswerItem|" + Answer_user_id;
         FluctuantCache.getInstance().terminateCacheObject(key1);
 
         String key2 = "getMyChallengerItem|" + Challenger_user_id;
         FluctuantCache.getInstance().terminateCacheObject(key2);
       }
     }
   }
 
   public static DaxiaoBean getDaxiaoState(int site_id) {
     return GameDAO.getDaxiaoState(site_id);
   }
 
   public static MatchBean getMatchState(int role_id) {
     return GameDAO.getMatchState(role_id);
   }
 
   public static DaxiaoBean getMatchDaxiaoState() {
     return GameDAO.getMatchDaxiaoState();
   }
 
   public static JuemenBean getJuenmenState(int site_id) {
     return GameDAO.getJuemenState(site_id);
   }
 
   public static DouquanBean getDouquanState(int site_id, int user_id) {
     return GameDAO.getDouquanState(site_id, user_id);
   }
 
   public static String buyDaxiao(int user_id, int site_id, int type, int bet) {
     return GameDAO.buyDaxiao(user_id, site_id, type, bet);
   }
 
   public static String buyMatchDaxiao(int user_id, int site_id, int type, int bet) {
     return GameDAO.buyMatchDaxiao(user_id, type, bet);
   }
 
   public static String buyJuemen(int user_id, int site_id, int type, int bet) {
     return GameDAO.buyJuemen(user_id, site_id, type, bet);
   }
 
   public static String buyDouquan(int user_id, int site_id, int type, int bet) {
     return GameDAO.buyDouquan(user_id, site_id, type, bet);
   }
 
   public static ArrayList<DouquanItemBean> getDouquanItem(int role_id) {
     return GameDAO.getDouquanItem(role_id);
   }
 
   public static ArrayList<DaxiaoItemBean> getDaxiaoItem(int role_id) {
     return GameDAO.getDaxiaoItem(role_id);
   }
 
   public static ArrayList<DaxiaoItemBean> getMatchDaxiaoItem(int match_id, int role_id) {
     return GameDAO.getMatchDaxiaoItem(match_id, role_id);
   }
 
   public static ArrayList<JuemenItemBean> getJuemenItem(int role_id) {
     return GameDAO.getJuemenItem(role_id);
   }
 
   public static ArrayList<DouquanBean> getDouquanHistoryList() {
     return GameDAO.getDouquanHistoryList();
   }
 
   public static ArrayList<DaxiaoBean> getDaxiaoHistoryList() {
     return GameDAO.getDaxiaoHistoryList();
   }
 
   public static ArrayList<DaxiaoBean> getMatchHistoryList(int matchid) {
     return GameDAO.getMatchHistoryList(matchid);
   }
 
   public static ArrayList<JuemenBean> getJuemenHistoryList() {
     return GameDAO.getJuemenHistoryList();
   }
 
   public static int getTempleState(int user_id) {
     return GameDAO.getTempleState(user_id);
   }
 
   public static int getTempleBlessState(int user_id) {
     return GameDAO.getTempleBlessState(user_id);
   }
 
   public static ArrayList<UserRole> getDaXiaoWinnerList(int game_id) {
     ArrayList list = null;
     String key = "getDaXiaoWinnerList|" + game_id;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = GameDAO.getDaXiaoWinnerList(game_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<UserRole> getMatchWinnerList(int match_id, int game_id) {
     ArrayList list = null;
     String key = "getMatchWinnerList|" + match_id + "|" + game_id;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = GameDAO.getMatchWinnerList(match_id, game_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<UserRole> getMatchRateList(int match_id) {
     return GameDAO.getMatchRateList(match_id);
   }
 
   public static ArrayList<UserRole> getMatchRateListExt(int match_id) {
     return GameDAO.getMatchRateListExt(match_id);
   }
 
   public static MatchBean getMatchTime() {
     MatchBean mb = null;
     String key = "getMatchTime";
     if ((mb = (MatchBean)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       mb = GameDAO.getMatchTime();
       FluctuantCache.getInstance().putCacheObject(key, mb);
     }
     return mb;
   }
 
   public static Farm_Bean getFarmItem(int role_id)
   {
     Farm_Bean fb = null;
     fb = GameDAO.getFarmItem(role_id);
     return fb;
   }
   public static Farm_Bean getFarmItemById(int role_id) {
     Farm_Bean fb = null;
     fb = GameDAO.getFarmItemById(role_id);
     return fb;
   }
   public static ArrayList<Farm_Bean> getFarmItem(int farm_id, int status, int ext_status) {
     return GameDAO.getFarmItemList(farm_id, status, ext_status);
   }
   public static ArrayList<Farm_Bean> getFarmItemListById(int farm_id) {
     return GameDAO.getFarmItemListById(farm_id);
   }
   public static ArrayList<Farm_Bean> getFarmItemAllList(int farm_id, int type) {
     return GameDAO.getFarmItemAllList(farm_id, type);
   }
   public static ArrayList<Farm_Bean> getFarmRateList() {
     return GameDAO.getFarmRateList();
   }
   public static ArrayList<FarmWarehouse_bean> getFarmWarehouseList(int farm_id) {
     return GameDAO.getFarmWarehouseList(farm_id);
   }
   public static ArrayList<FarmWarehouse_bean> getFarmWarehouseZhongZiList(int farm_id) {
     return GameDAO.getFarmWarehouseZhongZiList(farm_id);
   }
   public static ArrayList<FarmMessage_Bean> getFarmMessageList(int role_id, int type) {
     return GameDAO.getFarmMessageList(role_id, type);
   }
   public static ArrayList<FarmMessage_Bean> getFarmFriendMessageList(int role_id, int type) {
     return GameDAO.getFarmFriendMessageList(role_id, type);
   }
   public static ArrayList<FarmType_Bean> getFarmTypeList(int level) {
     return GameDAO.getFarmTypeList(level);
   }
 
   public static FarmType_Bean getFarmTypeBean(int id) {
     return GameDAO.getFarmTypeBean(id);
   }
 
   public static String FarmBoZhong(int role_id, int itmeid, int type) {
     return GameDAO.FarmBoZhong(role_id, itmeid, type);
   }
   public static String FarmNewMsg(int role_id, int friend_id, String msg) {
     return GameDAO.FarmNewMsg(role_id, friend_id, msg);
   }
   public static String FarmShiFei(int role_id, int itmeid) {
     return GameDAO.FarmShiFei(role_id, itmeid);
   }
 
   public static String FarmShouHuo(int role_id, int itmeid) {
     return GameDAO.FarmShouHuo(role_id, itmeid);
   }
 
   public static String FarmGengDi(int role_id, int itmeid) {
     return GameDAO.FarmGengDi(role_id, itmeid);
   }
 
   public static String FarmChuShou(int role_id, int itmeid, int type) {
     return GameDAO.FarmChuShou(role_id, itmeid, type);
   }
 
   public static String FarmBuyZhongzi(int role_id, int type, int num) {
     return GameDAO.FarmBuyZhongzi(role_id, type, num);
   }
 
   public static String FarmBuyHuaFei(int role_id, int num) {
     return GameDAO.FarmBuyHuaFei(role_id, num);
   }
 
   public static String FarmHireGuard(int role_id, int guardid) {
     return GameDAO.FarmHireGuard(role_id, guardid);
   }
 
   public static String FarmUpgrade(int role_id, int action) {
     return GameDAO.FarmUpgrade(role_id, action);
   }
 
   public static String FarmShaChong(int role_id, int itemid) {
     return GameDAO.FarmShaChong(role_id, itemid);
   }
   public static String FarmJiaoShui(int role_id, int itemid) {
     return GameDAO.FarmJiaoShui(role_id, itemid);
   }
   public static String FarmTiQu(int role_id) {
     return GameDAO.FarmTiQu(role_id);
   }
   public static String FarmTou(int role_id, int friend_id, int itemid) {
     return GameDAO.FarmTou(role_id, friend_id, itemid);
   }
 
   public static ArrayList<Farm_Bean> getFarmFriendList(int role_id) {
     return GameDAO.getFarmFriendList(role_id);
   }
 
   public static String FarmFriendSha(int role_id, int friend_id, int itemid) {
     return GameDAO.FarmFriendSha(role_id, friend_id, itemid);
   }
   public static String FarmFriendJiao(int role_id, int friend_id, int itemid) {
     return GameDAO.FarmFriendJiao(role_id, friend_id, itemid);
   }
 
   public static Boolean checkMatchOpen()
   {
     MatchBean mb = null;
     String begintime = new String();
     Boolean flag = Boolean.valueOf(false);
     String key = "CheckMatchOpen";
     if ((mb = (MatchBean)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       mb = GameDAO.getMatchTime();
       FluctuantCache.getInstance().putCacheObject(key, mb);
     }
     try {
       if (mb != null) { Calendar footcal = Calendar.getInstance();
         SimpleDateFormat footformatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
         String foottime = footformatter.format(footcal.getTime());
         SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
         Date date = df.parse(foottime);
         Date now = df.parse(mb.getStarttime());
         long l = now.getTime() - date.getTime();
         long day = l / 86400000L;
         long hour = l / 3600000L - day * 24L;
         long min = l / 60000L - day * 24L * 60L - hour * 60L;
         long s = l / 1000L - day * 24L * 60L * 60L - hour * 60L * 60L - min * 60L;
         hour += day * 24L;
         if ((hour >= 1L) || (min >= 1L) || (s >= 10L)); } return Boolean.valueOf(true);
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }return flag;
   }
 
   public static ArrayList<DouquanItemBean> getDouquanWinnerList(int game_id) {
     ArrayList list = null;
     String key = "getDouquanWinnerList|" + game_id;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = GameDAO.getDouquanWinnerList(game_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<UserRole> getJuenmenWinnerList(int game_id) {
     ArrayList list = null;
     String key = "getJuenmenWinnerList|" + game_id;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = GameDAO.getJuemenWinnerList(game_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
   public static String makeZongZi(int role_id) {
     String str = new String();
     MyGoodsBean mgb = null;
     mgb = Goods_Logic.getMyGoods(role_id, 252);
     if (mgb == null)
       return "您没有粽子皮无法制作粽子!";
     mgb = Goods_Logic.getMyGoods(role_id, 253);
     if (mgb == null)
       return "您没有粽子米无法制作粽子!";
     mgb = Goods_Logic.getMyGoods(role_id, 254);
     if (mgb == null)
       return "您没有粽子线无法制作粽子!";
     mgb = Goods_Logic.getMyGoods(role_id, 255);
     if (mgb == null)
       return "您没有粽子馅无法制作粽子!";
     Goods_Logic.userAddGoods(role_id, 252, -1, 16);
     Goods_Logic.userAddGoods(role_id, 253, -1, 16);
     Goods_Logic.userAddGoods(role_id, 254, -1, 16);
     Goods_Logic.userAddGoods(role_id, 255, -1, 16);
     Goods_Logic.userAddGoods(role_id, 256, 1, 16);
     TempLogic.userAddGold(role_id, -1, 119, 1, 1);
     return "恭喜您成功制作了一个粽子,祝您端午节快乐!";
   }
 
   public static DaxiaoBean getDaxiaoHistory(int gameid)
   {
     return GameDAO.getDaxiaoHistory(gameid);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.GameLogic
 * JD-Core Version:    0.6.2
 */