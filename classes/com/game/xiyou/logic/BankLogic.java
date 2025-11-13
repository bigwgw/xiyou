 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.BankLogBean;
 import com.game.xiyou.bean.JinQuanBean;
 import com.game.xiyou.bean.LoanAccBean;
 import com.game.xiyou.bean.OrderBargainBean;
 import com.game.xiyou.bean.Order_Bean;
 import com.game.xiyou.bean.Order_Stat_Bean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.BankDAO;
 import com.game.xiyou.db.GoodsDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 
 public class BankLogic
 {
   public static int goldNewPrice = 300;
 
   private static String ck_sync = "";
 
   public static ArrayList<BankLogBean> getMoneyLogList(int uid)
   {
     ArrayList list = null;
 
     String key = "SGgetMoneyLogList|" + uid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = BankDAO.getMoneyLogList(uid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static ArrayList<BankLogBean> getMoneyLogList_Gold(int uid)
   {
     ArrayList list = null;
 
     String key = "SGgetMoneyLogList_Gold|" + uid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = BankDAO.getMoneyLogList_Gold(uid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static void clearLogListBuf(int uid)
   {
     String key = "SGgetMoneyLogList|" + uid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearLogListBuf_Gold(int uid)
   {
     String key = "SGgetMoneyLogList_Gold|" + uid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static synchronized int do_qk_gold(int user_id, int site, int gold)
   {
     int rtn = 0;
     int acc = getBalance_gold(user_id);
 
     if ((acc < gold) || (gold < 0))
     {
       return -1;
     }
 
     rtn = BankDAO.do_qk_gold(user_id, site, gold, acc);
 
     clearLogListBuf_Gold(user_id);
     return rtn;
   }
 
   public static synchronized int do_ck_gold(int user_id, int site, int gold)
   {
     int rtn = 0;
     int mo = TempLogic.getUserGold(user_id);
     int acc = getBalance_gold(user_id);
 
     if ((mo < gold) || (gold < 0))
     {
       return -1;
     }
 
     rtn = BankDAO.do_ck_gold(user_id, site, gold, acc);
 
     clearLogListBuf_Gold(user_id);
 
     return rtn;
   }
 
   public static int getBalance_gold(int user_id)
   {
     return BankDAO.getBalance_gold(user_id);
   }
 
   public static synchronized int do_qk(int user_id, int site, int money)
   {
     int rtn = 0;
     int acc = getBalance(user_id);
 
     if (acc < money)
     {
       return -1;
     }
 
     rtn = BankDAO.do_qk(user_id, site, money, acc);
 
     clearLogListBuf(user_id);
 
     return rtn;
   }
 
   public static int do_ck(int user_id, int site, int money)
   {
     synchronized (ck_sync)
     {
       int rtn = 0;
       int mo = TempLogic.getUserMoney(user_id);
       int acc = getBalance(user_id);
       if (mo < money)
       {
         return -1;
       }
 
       rtn = BankDAO.do_ck(user_id, site, money, acc);
 
       clearLogListBuf(user_id);
       return rtn;
     }
   }
 
   public static int do_dh(int user_id, int site, int glod)
   {
     int rtn = 0;
     int gl = TempLogic.getUserGold(user_id);
 
     if (gl < glod)
     {
       return -1;
     }
 
     int rate = getGlodRate();
 
     TempLogic.userAddGold(user_id, -glod, 10, 0, 0);
     TempLogic.userAddMoney(user_id, glod * rate, 14, 0, 0);
     rtn = 1;
 
     return rtn;
   }
 
   public static int getGlodRate()
   {
     String key = "SGgetGlodRate";
     Integer rate;
     if ((rate = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       rate = Integer.valueOf(BankDAO.getGlodRate());
       FluctuantCache.getInstance().putCacheObject(key, rate);
     }
 
     return rate.intValue();
   }
 
   public static float getBankRate()
   {
     String key = "SGgetBankRate";
     Float rate;
     if ((rate = (Float)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       rate = Float.valueOf(BankDAO.getBankRate());
       FluctuantCache.getInstance().putCacheObject(key, rate);
     }
 
     return rate.floatValue();
   }
 
   public static int getBalance(int user_id)
   {
     return BankDAO.getBalance(user_id);
   }
 
   public static int[] getGoldLowPrice_Coutn()
   {
     int[] rtn = new int[2];
 
     ArrayList list = getGoldOrderStatInfoList();
     boolean hasS = false;
     for (int i = 0; i < list.size(); i++)
     {
       Order_Stat_Bean ob = (Order_Stat_Bean)list.get(i);
       if (ob.getType() == 1)
       {
         if ((ob.getPrice() > 0) && (goldNewPrice == 5000))
         {
           goldNewPrice = ob.getPrice();
         }
         return new int[] { ob.getPrice(), ob.getCount() };
       }
     }
     return rtn;
   }
 
   public static int[] getGoldLowPrice_Coutn_buy()
   {
     int[] rtn = new int[2];
 
     ArrayList list = getGoldOrderStatInfoList();
     boolean hasS = false;
     for (int i = 0; i < list.size(); i++)
     {
       Order_Stat_Bean ob = (Order_Stat_Bean)list.get(i);
       if (ob.getType() == 0)
       {
         rtn = new int[] { ob.getPrice(), ob.getCount() };
       }
     }
     return rtn;
   }
 
   public static ArrayList<Order_Stat_Bean> getGoldOrderStatInfoList()
   {
     ArrayList list = null;
 
     String key = "SGgetGoldOrderStatInfoList";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = BankDAO.getGoldOrderStatInfoList();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static synchronized int create_order(int user_id, int count, int price, int type, String sid)
   {
     int rtn = 0;
 
     LoanAccBean laBean = LoanLogic.getUserLoanInfo(user_id);
     if ((laBean != null) && (laBean.getLoan_gold() > 0))
     {
       return -3;
     }
 
     if (type == 2)
     {
       if (TempLogic.getUserGold(user_id) < count)
       {
         return -2;
       }
 
     }
     else if ((TempLogic.getUserMoney(user_id) < price * count) || (price * count < 0))
     {
       return -1;
     }
 
     rtn = BankDAO.create_order(user_id, count, price, type);
 
     clearOrderBufByUser(user_id);
     return rtn;
   }
 
   public static ArrayList<Order_Bean> getOrderList(int price, int otype)
   {
     return BankDAO.getOrderList(price, otype);
   }
 
   public static ArrayList<Order_Bean> getMyGoldOrderList(int uid)
   {
     ArrayList list = null;
 
     String key = "SGgetMyGoldOrderList|" + uid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = BankDAO.getMyOrderList(uid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static Order_Bean getGoldOrderBean(int order_id, int type)
   {
     Order_Bean bean = null;
 
     String key = "SGgetGoldOrderBean|" + order_id + "|" + type;
     if ((bean = (Order_Bean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = BankDAO.getOrderBean(order_id, type);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
 
     return bean;
   }
 
   public static ArrayList<OrderBargainBean> getGoldOrderCJList(int orderid, int type)
   {
     ArrayList list = null;
 
     String key = "SGgetGoldOrderCJList|" + orderid + "|" + type;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = BankDAO.getGoldOrderCJList(orderid, type);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static int cancel_Order(int user_id, int order_id, int type)
   {
     int rtn = BankDAO.cancel_Order(user_id, order_id, type);
 
     return rtn;
   }
 
   public static void clearOrderBuf()
   {
     String key = "SGgetGoldOrderStatInfoList";
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearOrderBufByUser(int uid)
   {
     String key = "SGgetMyGoldOrderList|" + uid;
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetMyGoldOrderList|" + uid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearOrderBufByOid(int order_id)
   {
     String key = "SGgetGoldOrderBean|" + order_id + "|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetGoldOrderBean|" + order_id + "|2";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetGoldOrderCJList|" + order_id + "|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetGoldOrderCJList|" + order_id + "|2";
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static ArrayList<UserRole> getZJ_TJ_list()
   {
     ArrayList rtn = null;
     String key = "SGgetZJ_TJ_list";
     if ((rtn = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       rtn = BankDAO.getZJ_TJ_list();
       FluctuantCache.getInstance().putCacheObject(key, rtn);
     }
     return rtn;
   }
 
   public static long[] getZJ_TJ_date()
   {
     long[] rtn = (long[])null;
     String key = "SGgetZJ_TJ_date";
     if ((rtn = (long[])FluctuantCache.getInstance().getCacheObject(key)) == null) {
       rtn = BankDAO.getZJ_TJ_date();
       FluctuantCache.getInstance().putCacheObject(key, rtn);
     }
 
     return rtn;
   }
 
   public static long[] getZJ_TJ_log(int type)
   {
     long[] rtn = (long[])null;
     String key = "SGgetZJ_TJ_log|" + type;
     if ((rtn = (long[])FluctuantCache.getInstance().getCacheObject(key)) == null) {
       rtn = BankDAO.getZJ_TJ_log(type);
       FluctuantCache.getInstance().putCacheObject(key, rtn);
     }
 
     return rtn;
   }
 
   public static void save_zjtj_log()
   {
     BankDAO.save_zjtj_log();
 
     BankDAO.save_ht_log();
   }
 
   public static void clearZJTJ_BUF()
   {
     String key = "SGgetZJ_TJ_list";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetZJ_TJ_date";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetZJ_TJ_log|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int userAddBalanceGold(int rid, int gold, int type, int gid, int count)
   {
     if (gold < 0)
     {
       if (User.descreateRoleBalanceGold(rid, -gold))
       {
         int bank_gold = getBalance_gold(rid);
         BankDAO.add_bank_account_gold_log(rid, type, gold, 0, bank_gold - gold);
         GoodsDAO.saveLog_Gold(rid, gold, type, gid, count, TempLogic.getUserGold(rid));
         return 1;
       }
 
       return -1;
     }
 
     return -1;
   }
 
   public static int userAddBalanceMoney(int rid, int money, int type, int gid, int count)
   {
     if (money < 0)
     {
       if (User.descreateRoleBalanceSilver(rid, -money))
       {
         int bank_money = getBalance(rid);
         BankDAO.add_bank_account_log(rid, type, money, 0, bank_money - money);
         GoodsDAO.saveLog_Money(rid, money, type, gid, count, TempLogic.getUserMoney(rid));
         return 1;
       }
 
       return -1;
     }
 
     return -1;
   }
 
   public static JinQuanBean getJinQuanInfoById(int id, int roleid)
   {
     return BankDAO.getJinQuanInfo(id, roleid);
   }
 
   public static ArrayList<JinQuanBean> getJinQuanUserPayLogs(int roleid)
   {
     ArrayList list = null;
     String key = "getJinQuanUserPayLogs|" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = BankDAO.getJinQuanUserPayLogs(roleid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static boolean updateJinQuanStatusByOrderId(String orderId, String cardNum, int status, int roleid, int type)
   {
     try
     {
       BankDAO.insertMakeJinJuanLog(roleid, "", orderId, cardNum, status);
     } catch (Exception e) {
       e.printStackTrace();
     }
     clearJinQuanInfoCacheByRoleid(roleid);
 
     return BankDAO.updateJinQuanStatus(orderId, status);
   }
 
   public static void clearJinQuanInfoCacheByRoleid(int roleid)
   {
     String key = "SGgetJinQuanList|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearJinQuanUserPayLogs(int roleid)
   {
     String key = "getJinQuanUserPayLogs|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void updateJinQuanStatus(String orderId, String cardNum, String password, int status, int roleid, int rmb)
   {
     clearJinQuanInfoCacheByRoleid(roleid);
     BankDAO.updateJinQuanStatus(orderId, cardNum, password, 0, rmb);
     BankDAO.insertMakeJinJuanLog(roleid, "", orderId, cardNum, status);
   }
 
   public static ArrayList<JinQuanBean> getJinQuanList(int roleid)
   {
     ArrayList bean = null;
     String key = "SGgetJinQuanList|" + roleid;
     if ((bean = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = BankDAO.getJinQuanList(roleid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static boolean updateJinQuanStatusByID(int id, int roleid, int status, String orderId, String cardNum)
   {
     try
     {
       BankDAO.insertMakeJinJuanLog(roleid, "", orderId, cardNum, status);
     } catch (Exception e) {
       e.printStackTrace();
     }
     clearJinQuanInfoCacheByRoleid(roleid);
     return BankDAO.updateJinQuanStatus(id, status);
   }
 
   public static JinQuanBean getJinQuanInfoByRoleId(int roleid, int status, int type)
   {
     return BankDAO.getJinQuanInfoByRoleId(roleid, status, type);
   }
 
   public static boolean addJinQuan(int id, int sellroleid, int buyroleid, int status)
   {
     if (id > 0) {
       clearJinQuanInfoCacheByRoleid(sellroleid);
       clearJinQuanInfoCacheByRoleid(buyroleid);
       return BankDAO.addJinQuan(id, sellroleid, buyroleid, status);
     }
     return false;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.BankLogic
 * JD-Core Version:    0.6.2
 */