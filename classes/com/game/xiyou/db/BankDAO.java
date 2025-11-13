 package com.game.xiyou.db;
 
 import com.game.xiyou.Constant;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.BankLogBean;
 import com.game.xiyou.bean.JinQuanBean;
 import com.game.xiyou.bean.OrderBargainBean;
 import com.game.xiyou.bean.Order_Bean;
 import com.game.xiyou.bean.Order_Stat_Bean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.BankLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.manager.Session;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.io.PrintStream;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.sql.Timestamp;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class BankDAO
 {
   public static final String ADD_BANK_ACCOUNT_GOLD_LOG = "insert into xiyou_bank_account_gold_log (user_id,type,gold,site,creation_date,bank_gold) values (?,?,?,?,now(),?) ";
   public static final String UPDATE_BANK_BALANCE_GOLD = "update xiyou_bank_account_gold set gold=gold+? where user_id=?";
   public static final String INSERT_BANK_BALANCE_GOLD = "insert into xiyou_bank_account_gold (user_id,gold)values(?,0)";
   public static final String SELECT_BANK_BALANCE_GOLD = "select gold from xiyou_bank_account_gold where user_id=?";
   public static final String SELECT_BANK_GLOD_RATE = "select glod_rate from xiyou_bank";
   public static final String SELECT_BANK_BALANCE = "select balance from xiyou_bank_account where user_id=?";
   public static final String UPDATE_BANK_BALANCE = "update xiyou_bank_account set balance=balance+? where user_id=?";
   public static final String ADD_BANK_ACCOUNT_LOG = "insert into xiyou_bank_account_log (user_id,type,money,site,creation_date,bank_money) values (?,?,?,?,now(),?) ";
   public static final String INSERT_BANK_BALANCE = "insert into xiyou_bank_account (user_id,balance)values(?,0)";
   public static final String SELECT_BUY_ORDER_STAT = "select price ,sum(count-cj_count) as s from xiyou_gold_order_buy where  state<2 group by price order by price desc limit 0,3 ";
   public static final String SELECT_SELL_ORDER_STAT = "select price ,sum(count-cj_count) as s from xiyou_gold_order_sell where  state<2  group by price order by price  limit 0,3 ";
   public static final String INSERT_BUY_ORDER = "insert into xiyou_gold_order_buy (user_id,count,price,creation_date)values(?,?,?,now()) ";
   public static final String INSERT_SELL_ORDER = "insert into xiyou_gold_order_sell (user_id,count,price,creation_date)values(?,?,?,now()) ";
   public static final String CHECK_CJ_BY_SITE = "SELECT A.id as b_id, A.user_id as b_user_id,A.count as b_count ,A.price as b_price ,A.cj_count as b_cj_count ,A.state as b_state,  B.id as s_id, B.user_id as s_user_id ,B.count as s_count ,B.price as s_price ,B.cj_count as s_cj_count ,B.state as s_state  FROM `xiyou_gold_order_buy` as A , `xiyou_gold_order_sell` as B  where  A.price>=B.price and A.state<2 and B.state<2  order by B.user_id=1000, B.price ,B.creation_date,A.creation_date  limit 0,1; ";
   public static final String INSERT_CJ_LOG = "insert into xiyou_gold_order_bargain (buy_order_id,sell_order_id,count,price,creation_date,sell_user,buy_user)values(?,?,?,?,now(),?,?)";
   public static final String UPDATE_BUY_ORDER_STATE_CJ = "update xiyou_gold_order_buy set state=? ,cj_count=? where id=?";
   public static final String UPDATE_SELL_ORDER_STATE_CJ = "update xiyou_gold_order_sell set state=? ,cj_count=? where id=?";
   public static final String SELECT_ORDER_SELL_BY_PRICE = "select user_id,(count-cj_count) as cun ,creation_date from xiyou_gold_order_sell where  price=? and state<2  ";
   public static final String SELECT_ORDER_BUY_BY_PRICE = "select user_id,(count-cj_count) as cun ,creation_date from xiyou_gold_order_buy where   price=? and state<2  ";
   public static final String SELECT_USER_ORDER_BUY = "select A.id,A.user_id,A.count,A.price,A.state,A.cj_count,A.creation_date  from xiyou_gold_order_buy as A  where  A.user_id=?  order by A.creation_date desc ";
   public static final String SELECT_USER_ORDER_SELL = "select A.id,A.user_id,A.count,A.price,A.state,A.cj_count,A.creation_date  from xiyou_gold_order_sell as A  where  A.user_id=?  order by A.creation_date desc ";
   public static final String SELECT_BUY_ORDER_BY_ID = "select A.id,A.user_id,A.count,A.price,A.state,A.cj_count,TO_DAYS(now())-TO_DAYS(A.creation_date) as day ,A.creation_date from xiyou_gold_order_buy  as A  where A.id=? ";
   public static final String SELECT_BUY_RECORD = "select id,user_id,count from xiyou_gold_order_buy where state<2 and time_to_sec(timediff(now(),creation_date))/60>4320";
   public static final String SELECT_SELL_ORDER_BY_ID = "select A.id,A.user_id,A.count,A.price,A.state,A.cj_count,TO_DAYS(now())-TO_DAYS(A.creation_date) as day ,A.creation_date from xiyou_gold_order_sell as A  where  A.id=? ";
   public static final String SELECT_SELL_RECORD = "select id,user_id,count from xiyou_gold_order_sell where state<2 and time_to_sec(timediff(now(),creation_date))/60>4320";
   public static final String SELECT_CJ_BUY_ORDER_LIST = "select buy_order_id,sell_order_id,count,creation_date,price,sell_user,buy_user from xiyou_gold_order_bargain where buy_order_id=? ";
   public static final String SELECT_CJ_SELL_ORDER_LIST = "select buy_order_id,sell_order_id,count,creation_date,price,sell_user,buy_user from xiyou_gold_order_bargain where sell_order_id=? ";
   public static final String UPDATE_BUY_ORDER_STATE_BY_ID = "update xiyou_gold_order_buy set state=? where id=?";
   public static final String UPDATE_SELL_ORDER_STATE_BY_ID = "update xiyou_gold_order_sell set state=? where id=?";
   public static final String SELECT_BANK_LOG_LIST = "select type,money,bank_money,creation_date from xiyou_bank_account_log where user_id=? order by creation_date desc limit 0,100";
   public static final String SELECT_BANK_LOG_LIST_GOLD = "select type,gold,bank_gold,creation_date from xiyou_bank_account_gold_log where user_id=? order by creation_date desc limit 0,100";
   public static final String SELECT_BANK_BALANCE_STATE = "select state from xiyou_bank_account where user_id=?";
   public static final String SELECT_BANK_GOLD_STATE = "select state from xiyou_bank_account_gold where user_id=?";
   public static final String UPDATE_BANK_BALANCE_STATE = "update xiyou_bank_account set state=? where user_id=?";
   public static final String UPDATE_BANK_GOLD_STATE = "update xiyou_bank_account_gold set state=? where user_id=?";
   public static final String SELECT_ZJ_TJ_SUM_1 = "SELECT sum(silver) as s,sum(gold) as g FROM `xiyou_user_role` where id not in (1000,1001,1050,1051,1053,1057,2070,5861,38949)";
   public static final String SELECT_ZJ_TJ_SUM_2 = "SELECT sum(balance) as s FROM xiyou_bank_account   where  user_id not in (1000,1001,1050,1051,1053,1057,2070,5861,38949)";
   public static final String SELECT_ZJ_TJ_SUM_3 = "SELECT sum(count-cj_count) as g FROM xiyou_gold_order_sell where state<2 and user_id not in (1000,1001,1050,1051,1053,1057,2070,5861,38949) ";
   public static final String SELECT_ZJ_TJ_SUM_4 = "SELECT sum((count-cj_count)*price) as s FROM xiyou_gold_order_buy where state<2 and user_id not in (1000,1001,1050,1051,1053,1057,2070,5861,38949) ";
   public static final String SELECT_ZJ_TJ_SUM_5 = "SELECT sum((count-cj_count)*price) as s FROM xiyou_bourse_order_buy_goods where state<2 and user_id not in (1000,1001,1050,1051,1053,1057,2070,5861,38949)";
   public static final String SELECT_ZJ_TJ_SUM_ACC_GOLD = "SELECT sum(gold) as s FROM xiyou_bank_account_gold   where  user_id not in (1000,1001,1050,1051,1053,1057,2070,5861,38949)";
   public static final String SELECT_TODAY_CZ_SUM = " SELECT sum(money) as s FROM xiyou_pay where money>0 and state=1 and TO_DAYS(creation_date)=TO_DAYS(now()) ";
   public static final String SELECT_TODAY_XH_SUM = " SELECT sum(gold) as g FROM xiyou_log_gold where type not in(2,5,8,12,15,16,30,31)  and TO_DAYS(creation_date)=TO_DAYS(now()) and user_id not in (1000,1001,1050,1051,1053,1057,2070,5861,38949)";
   public static final String SELECT_ZJ_TJ_USER_MONEY = "SELECT A.id,A.name,A.silver,A.gold,B.balance,C.gold as ck_g  FROM `xiyou_user_role` as A   LEFT JOIN xiyou_bank_account  as B on A.id=B.user_id  LEFT JOIN  xiyou_bank_account_gold as C on A.id=C.user_id where  A.id>1001 order by A.gold*1500+A.silver+B.balance+C.gold*1500 desc limit 0,500 ";
   public static final String INSERT_ZJTJ_LOG = "insert into xiyou_log_zjtj (xj_g,xj_s,ck_s,qz_g,qz_s,shop_s,cz_sum,xh_sum ,ck_g,creation_date)values(?,?,?,?,?,?,?,?,?,now())";
   public static final String SELECT_ZJ_TJ_LOG = "SELECT *  FROM `xiyou_log_zjtj` order by creation_date desc limit 0,1 ";
   public static final String SELECT_ZJ_TJ_LOG_BY_TYPE = "SELECT *  FROM `xiyou_log_zjtj`  where TO_DAYS(creation_date)=TO_DAYS(now())-?";
   public static final String SAVE_GOODS = "insert into xiyou_ht_goods_log (id,name,num)  SELECT B.id,B.name,sum(A.num) as s  from  xiyou_user_goods as A , xiyou_goods as B where A.goodsid=B.id group by B.id ";
   public static final String SAVE_ARMING = "insert into xiyou_ht_arming_log (id,name,level,num)  SELECT B.id,C.name,C.level ,count(A.arming_id) as s  from  xiyou_user_arming as A , xiyou_arming as B ,  xiyou_arming_class as C where A.arming_id=B.id and B.class_id=C.class_id group by C.class_id order by C.level desc ";
   public static final String SAVE_STONE = "insert into xiyou_ht_stone_log (type,name,level,num)  SELECT C.type,C.name,B.level,count(A.s_id) as s  from  xiyou_user_stone as A , xiyou_stone as B ,  xiyou_stone_type as C  where A.s_id=B.id and B.type=C.type group by C.type ,B.level order by B.level desc ,C.type ";
   public static final String SAVE_FJ = "insert into xiyou_ht_fj_log (name,sort,num)  SELECT B.name,B.sort,count(A.id) as s  from  xiyou_player_cortege as A , xiyou_npc_attribute as B  where A.npc_id=B.id  group by B.base_npc_id order by B.sort ";
   public static final String INSERT_ALLY_ONLINE_LOG = "insert into xiyou_ally_online_log (cid,count,creation_date)values(?,?,now())";
   public static final String SELECT_USER_XD_BANK_MONEY = "SELECT A.id,ifnull(A.silver,0)as silver,ifnull(A.gold,0)as gold,ifnull(B.balance,0) as ck_s,ifnull(C.gold,0) as ck_g FROM `xiyou_user_role` as A LEFT JOIN xiyou_bank_account  as B on A.id=B.user_id  LEFT JOIN  xiyou_bank_account_gold as C on A.id=C.user_id where A.id=? order by A.id";
   public static final String SELECT_USER_ORDER_GOLD = "select sum(ifnull((count-cj_count),0)) as order_g from xiyou_gold_order_sell where state <> 3 and user_id= ?";
   public static final String SELECT_USER_ORDER_SILVER = "select sum(ifnull((count-cj_count)*price,0)) as order_s from xiyou_gold_order_buy where state <> 3 and user_id = ?";
   public static final String SELECT_USE_SILVER_DAY_COUNT = "select ifnull(sum(abs(money)),0) as s  FROM xiyou_log_money where to_days(creation_date)=to_days(now()) and user_id = ?";
   public static final String SELECT_USE_GOLD_DAY_COUNT = "select ifnull(sum(abs(gold)),0) as g from xiyou_log_gold where to_days(creation_date)=to_days(now()) and user_id = ?";
   public static final String SELECT_XD_USER = "insert into xiyou_money_check(user_id) select id as user_id from xiyou_user_role where silver>15000000 or gold >60000";
   public static final String SELECT_BANK_SILVER_USER = "insert into xiyou_money_check(user_id) select user_id from xiyou_bank_account where balance > 15000000";
   public static final String SELECT_BANK_GOLD_USER = "insert into xiyou_money_check(user_id) select user_id from xiyou_bank_account_gold where gold > 60000";
   public static final String SELECT_ORDER_SILVER_USER = "insert into xiyou_money_check(user_id)select user_id from xiyou_gold_order_buy group by user_id  having sum((count-cj_count)*price)>15000000";
   public static final String SELECT_ORDER_GOLD_USER = "insert into xiyou_money_check(user_id)select user_id from xiyou_gold_order_sell  group by user_id having sum(ifnull((count-cj_count),0))>60000";
   public static final String SELECT_MONEY_CHECK_USER = "select distinct(user_id) from xiyou_money_check  order by user_id";
   public static final String DELECT_MONEY_CHECK_USER_INFO = "delete from xiyou_money_check";
   public static final String SELECT_JINQUAN_INFO_BY_ID = "select * from goldcard_info where id = ? and userId = ?";
   public static final String SELECT_JINQUAN_INFO_BY_CARDNUM = "select * from goldcard_info where cardNum = ?";
   public static final String SELECT_JINQUAN_INFO_BY_ORDERID = "select * from goldcard_info where orderId = ?";
   public static final String SELECT_JINQUAN_BY_ROLEID = "select * from goldcard_info where sub_id = ?  and userId = ? and (status = 0 or status = 1 or status = 2 or status = 3) order by createDate desc";
   public static final String UPDATE_JINQUAN_STATUS = "update goldcard_info set status = ? where orderId = ?";
   public static final String UPDATE_JINQUAN_STATUS_BY_ID = "update goldcard_info set status = ? ,updateDate = now() where id = ?";
   public static final String UPDATE_JINQUAN_CARDNUM = "update goldcard_info set cardNum = ?,password = ?,status = ?,rmb =?  where orderId = ?";
   public static final String INSERT_JINQUAN_INFO = "insert into goldcard_info(userId,userName,orderId,status,sub_id,rmb,createDate)values(?,?,?,1000,?,?,now())";
   public static final String INSERT_JINQUAN_LOGS = "insert into goldcard_logs(userId,userName,orderId,status,cardNum,createDate)values(?,?,?,?,?,now())";
   public static final String SELECT_JINQUAN_LOGS = "select * from goldcard_logs where userId = ? order by createDate desc";
   public static final String SELECT_JINQUAN_PAY_LOGS = "select cardNum , createDate ,status from goldcard_logs where userId = ?  and (status = 3 or status = 100 or status = 1012 ) and cardNum > 0 order by createDate desc";
   public static final String SELECT_JINQUAN_CHARGE_LOGS_BY_ORDERID = "select * from goldcard_charge_logs where orderId = ?";
   public static final String UPDATE_JINQUAN_CHARGE_STATUS = "update goldcard_charge_logs set status = ? where orderId = ?";
   public static final String ISERT_JINQUAN_CHARGE_LOGS = "insert into goldcard_charge_logs(orderId,userId,userName,cardNum,password,createDate)values(?,?,?,?,?,now())";
   private static final String SELECT_JINQUAN_USER_ENTRY_COUNT = "select count from goldcard_entry_logs where role_id=?";
   private static final String ADD_JINQUAN_USER_ENTRY_COUNT = "update goldcard_entry_logs set count=count+1 where role_id=?";
   private static final String CLEAR_JINQUAN_USER_ENTRY_COUNT = "update goldcard_entry_logs set count=0";
   private static final String INSERT_JINQUAN_USER_ENTRY_COUNT = "insert into goldcard_entry_logs (role_id,count)values(?,1)";
   public static String SELECT_ALL_BUY_ORDER_LIST = "select * from xiyou_gold_order_buy where state < 2 order by price desc limit ?,50";
   public static String SELECT_ALL_SELL_ORDER_LIST = "select * from xiyou_gold_order_sell where state < 2 order by price desc limit ?,50";
 
   public static String UPDATE_GOLD_ORDER_BUY_RECORD = "update xiyou_gold_order_buy_record set r_count = r_count + ?,sys_count = sys_count + ? where price = ?";
   public static final String INSERT_GOLD_ORDER_BUY_RECORD = "insert into xiyou_gold_order_buy_record (price,r_count,sys_count)values(?,?,?) ";
   public static final String SELECT_GOLD_ORDER_BUY_RECORD = "select sum(r_count) as r from  xiyou_gold_order_buy_record  ";
 
   public static int getBalanceState(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select state from xiyou_bank_account where user_id=?");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getInt("state");
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       try {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         pstmt.close();
       } catch (Exception localException8) {
       }
       try {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       rs.close();
     } catch (Exception localException10) {
     }
     try {
       pstmt.close();
     } catch (Exception localException11) {
     }
     try {
       con.close();
     }
     catch (Exception localException12)
     {
     }
     return 0;
   }
 
   public static int getGoldState(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select state from xiyou_bank_account_gold where user_id=?");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getInt("state");
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       try {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         pstmt.close();
       } catch (Exception localException8) {
       }
       try {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       rs.close();
     } catch (Exception localException10) {
     }
     try {
       pstmt.close();
     } catch (Exception localException11) {
     }
     try {
       con.close();
     }
     catch (Exception localException12)
     {
     }
     return 0;
   }
 
   public static int changeBalanceState(int user_id, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_bank_account set state=? where user_id=?");
       pstmt.setInt(1, state);
       pstmt.setInt(2, user_id);
       pstmt.executeUpdate();
       return 1;
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return 0;
   }
 
   public static int changeGoldState(int user_id, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_bank_account_gold set state=? where user_id=?");
       pstmt.setInt(1, state);
       pstmt.setInt(2, user_id);
       pstmt.executeUpdate();
       return 1;
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6) {
       }
     }
     return 0;
   }
 
   public static int do_qk_gold(int user_id, int site, int gold, int bank_gold)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_bank_account_gold set gold=gold+? where user_id=?");
 
       pstmt.setInt(1, -gold);
       pstmt.setInt(2, user_id);
 
       pstmt.executeUpdate();
 
       TempLogic.userAddGold(user_id, gold, 31, 0, 0);
 
       add_bank_account_gold_log(user_id, 2, gold, site, bank_gold - gold);
 
       return 1;
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6) {
       }
     }
     return 0;
   }
 
   public static int do_ck_gold(int user_id, int site, int gold, int bank_gold)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       try
       {
         pstmt = con.prepareStatement("insert into xiyou_bank_account_gold (user_id,gold)values(?,0)");
         pstmt.setInt(1, user_id);
         pstmt.executeUpdate();
       }
       catch (Exception localException1)
       {
       }
       pstmt.close();
       int a = TempLogic.userAddGold(user_id, -gold, 30, 0, 0);
       if (a == 1) {
         pstmt = con.prepareStatement("update xiyou_bank_account_gold set gold=gold+? where user_id=?");
         pstmt.setInt(1, gold);
         pstmt.setInt(2, user_id);
         pstmt.executeUpdate();
         add_bank_account_gold_log(user_id, 1, gold, site, bank_gold + gold);
       }
       return 1;
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException6) {
       }
       try {
         con.close();
       }
       catch (Exception localException7) {
       }
     }
     return 0;
   }
 
   public static void add_bank_account_gold_log(int user_id, int type, int gold, int site, int acc)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_bank_account_gold_log (user_id,type,gold,site,creation_date,bank_gold) values (?,?,?,?,now(),?) ");
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, type);
       pstmt.setInt(3, gold);
       pstmt.setInt(4, site);
       pstmt.setInt(5, acc);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         pstmt.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static int getBalance_gold(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select gold from xiyou_bank_account_gold where user_id=?");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return rs.getInt("gold");
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     } finally {
       try {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         pstmt.close();
       } catch (Exception localException8) {
       }
       try {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       rs.close();
     } catch (Exception localException10) {
     }
     try {
       pstmt.close();
     } catch (Exception localException11) {
     }
     try {
       con.close();
     }
     catch (Exception localException12)
     {
     }
     return 0;
   }
 
   public static int do_qk(int user_id, int site, int money, int acc)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_bank_account set balance=balance+? where user_id=?");
 
       pstmt.setInt(1, -money);
       pstmt.setInt(2, user_id);
 
       pstmt.executeUpdate();
 
       TempLogic.userAddMoney(user_id, money, 11, 0, 0);
 
       add_bank_account_log(user_id, 2, money, site, acc - money);
 
       return 1;
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6) {
       }
     }
     return 0;
   }
 
   public static int do_ck(int user_id, int site, int money, int bank_money)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       try
       {
         pstmt = con.prepareStatement("insert into xiyou_bank_account (user_id,balance)values(?,0)");
         pstmt.setInt(1, user_id);
         pstmt.executeUpdate();
       }
       catch (Exception localException1) {
       }
       pstmt.close();
       int a = TempLogic.userAddMoney(user_id, -money, 10, 0, 0);
       if (a == 1) {
         pstmt = con.prepareStatement("update xiyou_bank_account set balance=balance+? where user_id=?");
         pstmt.setInt(1, money);
         pstmt.setInt(2, user_id);
         pstmt.executeUpdate();
         add_bank_account_log(user_id, 1, money, site, bank_money + money);
       }
       return 1;
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException6) {
       }
       try {
         con.close();
       }
       catch (Exception localException7) {
       }
     }
     return 0;
   }
 
   public static int getGlodRate()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select glod_rate from xiyou_bank");
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         float rate = rs.getFloat("glod_rate");
 
         return (int)(rate * 1000.0F);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     } finally {
       try {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         pstmt.close();
       } catch (Exception localException8) {
       }
       try {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       rs.close();
     } catch (Exception localException10) {
     }
     try {
       pstmt.close();
     } catch (Exception localException11) {
     }
     try {
       con.close();
     }
     catch (Exception localException12)
     {
     }
     return 1000;
   }
 
   public static float getBankRate()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select glod_rate from xiyou_bank");
       rs = pstmt.executeQuery();
       if (rs.next()) {
         float rate = rs.getFloat("glod_rate");
 
         return rate;
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     } finally {
       try {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         pstmt.close();
       } catch (Exception localException8) {
       }
       try {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       rs.close();
     } catch (Exception localException10) {
     }
     try {
       pstmt.close();
     } catch (Exception localException11) {
     }
     try {
       con.close();
     }
     catch (Exception localException12)
     {
     }
     return 1.0F;
   }
 
   public static void add_bank_account_log(int user_id, int type, int money, int site, int bank_money)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_bank_account_log (user_id,type,money,site,creation_date,bank_money) values (?,?,?,?,now(),?) ");
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, type);
       pstmt.setInt(3, money);
       pstmt.setInt(4, site);
       pstmt.setInt(5, bank_money);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         pstmt.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static int getBalance(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select balance from xiyou_bank_account where user_id=?");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return rs.getInt("balance");
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     } finally {
       try {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         pstmt.close();
       } catch (Exception localException8) {
       }
       try {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       rs.close();
     } catch (Exception localException10) {
     }
     try {
       pstmt.close();
     } catch (Exception localException11) {
     }
     try {
       con.close();
     }
     catch (Exception localException12)
     {
     }
     return 0;
   }
 
   public static ArrayList<Order_Stat_Bean> getGoldOrderStatInfoList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select price ,sum(count-cj_count) as s from xiyou_gold_order_buy where  state<2 group by price order by price desc limit 0,3 ");
 
       rs = pstmt.executeQuery();
       ArrayList listT = new ArrayList();
       while (rs.next()) {
         Order_Stat_Bean bean = new Order_Stat_Bean();
         bean.setType(0);
         bean.setCount(rs.getInt("s"));
         bean.setPrice(rs.getInt("price"));
 
         listT.add(bean);
       }
 
       for (int i = listT.size() - 1; i >= 0; i--)
       {
         list.add((Order_Stat_Bean)listT.get(i));
       }
 
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement("select price ,sum(count-cj_count) as s from xiyou_gold_order_sell where  state<2  group by price order by price  limit 0,3 ");
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         Order_Stat_Bean bean = new Order_Stat_Bean();
         bean.setType(1);
         bean.setCount(rs.getInt("s"));
         bean.setPrice(rs.getInt("price"));
 
         list.add(bean);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static ArrayList<Order_Bean> getGoldBuyRecordTimeOut72Hours()
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id,user_id,count from xiyou_gold_order_buy where state<2 and time_to_sec(timediff(now(),creation_date))/60>4320");
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         Order_Bean order = new Order_Bean();
         order.setUser_id(rs.getInt("user_id"));
         order.setId(rs.getInt("id"));
         list.add(order);
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return list;
   }
   public static ArrayList<Order_Bean> getGoldSellRecordTimeOut72Hours() {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id,user_id,count from xiyou_gold_order_sell where state<2 and time_to_sec(timediff(now(),creation_date))/60>4320");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Order_Bean order = new Order_Bean();
         order.setUser_id(rs.getInt("user_id"));
         order.setId(rs.getInt("id"));
         list.add(order);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static synchronized int create_order(int user_id, int count, int price, int type)
   {
     int rtn = -5;
 
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 1)
         pstmt = con.prepareStatement("insert into xiyou_gold_order_buy (user_id,count,price,creation_date)values(?,?,?,now()) ");
       else {
         pstmt = con.prepareStatement("insert into xiyou_gold_order_sell (user_id,count,price,creation_date)values(?,?,?,now()) ");
       }
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, count);
       pstmt.setInt(3, price);
 
       int r = pstmt.executeUpdate();
 
       if (r > 0)
       {
         if (type == 1) {
           TempLogic.userAddMoney(user_id, -count * price, 12, 0, 0);
         }
         else
         {
           TempLogic.userAddGold(user_id, -count, 12, 0, 0);
         }
 
         checkCJ();
 
         BankLogic.clearOrderBuf();
 
         rtn = 1;
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         pstmt.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4) {
       }
     }
     return rtn; } 
   // ERROR //
   public static void checkCJ() { // Byte code:
     //   0: aconst_null
     //   1: astore_0
     //   2: aconst_null
     //   3: astore_1
     //   4: aconst_null
     //   5: astore_2
     //   6: aconst_null
     //   7: astore_3
     //   8: getstatic 286	com/game/xiyou/SanGuoUtil:DB_NAME	Ljava/lang/String;
     //   11: invokestatic 291	com/sjgo5/wapportal/util/DbConnectionManager:getConnection	(Ljava/lang/String;)Ljava/sql/Connection;
     //   14: astore_0
     //   15: aload_0
     //   16: ldc 47
     //   18: invokeinterface 297 2 0
     //   23: astore_1
     //   24: aload_2
     //   25: ifnull +9 -> 34
     //   28: aload_2
     //   29: invokeinterface 325 1 0
     //   34: aload_1
     //   35: invokeinterface 309 1 0
     //   40: astore_2
     //   41: aload_2
     //   42: invokeinterface 313 1 0
     //   47: ifeq +280 -> 327
     //   50: new 447	com/game/xiyou/bean/Order_Bean
     //   53: dup
     //   54: invokespecial 449	com/game/xiyou/bean/Order_Bean:<init>	()V
     //   57: astore 4
     //   59: new 447	com/game/xiyou/bean/Order_Bean
     //   62: dup
     //   63: invokespecial 449	com/game/xiyou/bean/Order_Bean:<init>	()V
     //   66: astore 5
     //   68: aload 4
     //   70: aload_2
     //   71: ldc_w 475
     //   74: invokeinterface 321 2 0
     //   79: invokevirtual 456	com/game/xiyou/bean/Order_Bean:setId	(I)V
     //   82: aload 4
     //   84: aload_2
     //   85: ldc_w 477
     //   88: invokeinterface 321 2 0
     //   93: invokevirtual 451	com/game/xiyou/bean/Order_Bean:setUser_id	(I)V
     //   96: aload 4
     //   98: aload_2
     //   99: ldc_w 479
     //   102: invokeinterface 321 2 0
     //   107: invokevirtual 481	com/game/xiyou/bean/Order_Bean:setCount	(I)V
     //   110: aload 4
     //   112: aload_2
     //   113: ldc_w 482
     //   116: invokeinterface 321 2 0
     //   121: invokevirtual 484	com/game/xiyou/bean/Order_Bean:setPrice	(I)V
     //   124: aload 4
     //   126: aload_2
     //   127: ldc_w 485
     //   130: invokeinterface 321 2 0
     //   135: invokevirtual 487	com/game/xiyou/bean/Order_Bean:setCj_count	(I)V
     //   138: aload 4
     //   140: aload_2
     //   141: ldc_w 490
     //   144: invokeinterface 321 2 0
     //   149: invokevirtual 492	com/game/xiyou/bean/Order_Bean:setState	(I)V
     //   152: aload 5
     //   154: aload_2
     //   155: ldc_w 495
     //   158: invokeinterface 321 2 0
     //   163: invokevirtual 456	com/game/xiyou/bean/Order_Bean:setId	(I)V
     //   166: aload 5
     //   168: aload_2
     //   169: ldc_w 497
     //   172: invokeinterface 321 2 0
     //   177: invokevirtual 451	com/game/xiyou/bean/Order_Bean:setUser_id	(I)V
     //   180: aload 5
     //   182: aload_2
     //   183: ldc_w 499
     //   186: invokeinterface 321 2 0
     //   191: invokevirtual 481	com/game/xiyou/bean/Order_Bean:setCount	(I)V
     //   194: aload 5
     //   196: aload_2
     //   197: ldc_w 501
     //   200: invokeinterface 321 2 0
     //   205: invokevirtual 484	com/game/xiyou/bean/Order_Bean:setPrice	(I)V
     //   208: aload 5
     //   210: aload_2
     //   211: ldc_w 503
     //   214: invokeinterface 321 2 0
     //   219: invokevirtual 487	com/game/xiyou/bean/Order_Bean:setCj_count	(I)V
     //   222: aload 5
     //   224: aload_2
     //   225: ldc_w 505
     //   228: invokeinterface 321 2 0
     //   233: invokevirtual 492	com/game/xiyou/bean/Order_Bean:setState	(I)V
     //   236: aload 4
     //   238: aload 5
     //   240: invokestatic 507	com/game/xiyou/db/BankDAO:do_CJ	(Lcom/game/xiyou/bean/Order_Bean;Lcom/game/xiyou/bean/Order_Bean;)V
     //   243: goto -219 -> 24
     //   246: astore 4
     //   248: aload 4
     //   250: invokevirtual 330	java/lang/Exception:printStackTrace	()V
     //   253: aload_2
     //   254: invokeinterface 325 1 0
     //   259: goto +5 -> 264
     //   262: astore 7
     //   264: aload_1
     //   265: invokeinterface 328 1 0
     //   270: goto +5 -> 275
     //   273: astore 7
     //   275: aload_0
     //   276: invokeinterface 329 1 0
     //   281: goto +79 -> 360
     //   284: astore 7
     //   286: goto +74 -> 360
     //   289: astore 6
     //   291: aload_2
     //   292: invokeinterface 325 1 0
     //   297: goto +5 -> 302
     //   300: astore 7
     //   302: aload_1
     //   303: invokeinterface 328 1 0
     //   308: goto +5 -> 313
     //   311: astore 7
     //   313: aload_0
     //   314: invokeinterface 329 1 0
     //   319: goto +5 -> 324
     //   322: astore 7
     //   324: aload 6
     //   326: athrow
     //   327: aload_2
     //   328: invokeinterface 325 1 0
     //   333: goto +5 -> 338
     //   336: astore 7
     //   338: aload_1
     //   339: invokeinterface 328 1 0
     //   344: goto +5 -> 349
     //   347: astore 7
     //   349: aload_0
     //   350: invokeinterface 329 1 0
     //   355: goto +5 -> 360
     //   358: astore 7
     //   360: return
     //
     // Exception table:
     //   from	to	target	type
     //   8	246	246	java/lang/Exception
     //   253	259	262	java/lang/Exception
     //   264	270	273	java/lang/Exception
     //   275	281	284	java/lang/Exception
     //   8	253	289	finally
     //   291	297	300	java/lang/Exception
     //   302	308	311	java/lang/Exception
     //   313	319	322	java/lang/Exception
     //   327	333	336	java/lang/Exception
     //   338	344	347	java/lang/Exception
     //   349	355	358	java/lang/Exception } 
   public static void do_CJ(Order_Bean buy_order, Order_Bean sell_order) { int buy_count = buy_order.getCount() - buy_order.getCj_count();
     int sell_count = sell_order.getCount() - sell_order.getCj_count();
 
     int cjc = Math.min(buy_count, sell_count);
 
     int buy_state = 1;
     int sell_state = 1;
     if (cjc == buy_count) {
       buy_state = 2;
     }
     if (cjc == sell_count) {
       sell_state = 2;
     }
 
     int cj_buy = buy_order.getCj_count() + cjc;
     int cj_sell = sell_order.getCj_count() + cjc;
 
     boolean sys_cj = false;
 
     if (SanGuoUtil.has_bank_999) {
       if (buy_order.getPrice() > 999) {
         return;
       }
       Random rd = new Random();
       int rd_num = rd.nextInt(100);
       if (buy_order.getPrice() == 999) {
         if (rd_num < 90) {
           buy_order.setUser_id(1000);
           sys_cj = true;
         }
       } else if ((buy_order.getPrice() < 999) && (buy_order.getPrice() >= 950)) {
         if (rd_num < 70) {
           buy_order.setUser_id(1000);
           sys_cj = true;
         }
       } else if ((buy_order.getPrice() < 950) && (buy_order.getPrice() >= 800)) {
         if (rd_num < 50) {
           buy_order.setUser_id(1000);
           sys_cj = true;
         }
       } else if ((buy_order.getPrice() < 800) && (buy_order.getPrice() >= 500) && 
         (rd_num < 30)) {
         buy_order.setUser_id(1000);
         sys_cj = true;
       }
     }
     else
     {
       int had_count = getGoldOrderBuyRecord();
       if (had_count >= 500000) {
         FunctionSettingLogic.changeFunctionState(1, 118);
         SanGuoUtil.has_bank_999 = true;
       }
     }
     if (sys_cj) {
       cjc = sell_count;
       buy_state = 0;
       sell_state = 2;
       cj_sell = sell_order.getCj_count() + cjc;
       int do_mk = 0;
       do_mk = updateOrderStateAndCJ(sell_order.getId(), sell_state, cj_sell, 2);
       if (do_mk <= 0) {
         System.out.println("==钱庄订单成交do_CJ 改订单状态failed sell_order.getId()=" + sell_order.getId());
         return;
       }
 
       do_mk = TempLogic.userAddMoney(sell_order.getUser_id(), (int)(cjc * sell_order.getPrice() * 0.95F), 12, 0, 0);
       if (do_mk != 1) {
         System.out.println("==钱庄订单成交do_CJ failed 给卖家银子失败  sell_order.getUser_id()=" + sell_order.getUser_id() + " silver=" + (int)(cjc * sell_order.getPrice() * 0.95F));
       }
 
       insertCJ_Log(1000, sell_order.getId(), cjc, sell_order.getPrice(), sell_order.getUser_id(), 1000);
       if (updateGoldOrderBuyRecord(sell_order.getPrice(), 0, cjc) == 0)
         addGoldOrderBuyRecord(sell_order.getPrice(), 0, cjc);
     }
     else {
       int do_mk = 0;
 
       do_mk = updateOrderStateAndCJ(buy_order.getId(), buy_state, cj_buy, 1);
       if (do_mk <= 0) {
         System.out.println("==钱庄订单成交do_CJ 改订单状态failed buy_order.getId()=" + buy_order.getId());
         return;
       }
       do_mk = updateOrderStateAndCJ(sell_order.getId(), sell_state, cj_sell, 2);
       if (do_mk <= 0) {
         System.out.println("==钱庄订单成交do_CJ 改订单状态failed sell_order.getId()=" + sell_order.getId());
         return;
       }
 
       do_mk = TempLogic.userAddGold(buy_order.getUser_id(), cjc, 12, 0, 0);
       if (do_mk != 1) {
         System.out.println("==钱庄订单成交do_CJ failed 给买家发gold失败  buy_order.getUser_id()=" + buy_order.getUser_id() + " gold=" + cjc);
       }
 
       if (buy_order.getPrice() > sell_order.getPrice()) {
         do_mk = TempLogic.userAddMoney(buy_order.getUser_id(), cjc * (buy_order.getPrice() - sell_order.getPrice()), 12, 0, 0);
         if (do_mk != 1) {
           System.out.println("==钱庄订单成交do_CJ failed 给买家退多余银子失败  buy_order.getUser_id()=" + buy_order.getUser_id() + " return silver=" + cjc * (buy_order.getPrice() - sell_order.getPrice()));
         }
 
       }
 
       do_mk = TempLogic.userAddMoney(sell_order.getUser_id(), (int)(cjc * sell_order.getPrice() * 0.95F), 12, 0, 0);
       if (do_mk != 1) {
         System.out.println("==钱庄订单成交do_CJ failed 给卖家银子失败  sell_order.getUser_id()=" + sell_order.getUser_id() + " silver=" + (int)(cjc * sell_order.getPrice() * 0.95F));
       }
 
       insertCJ_Log(buy_order.getId(), sell_order.getId(), cjc, sell_order.getPrice(), sell_order.getUser_id(), buy_order.getUser_id());
       if ((buy_order.getPrice() >= 500) && 
         (updateGoldOrderBuyRecord(buy_order.getPrice(), cjc, 0) == 0)) {
         addGoldOrderBuyRecord(buy_order.getPrice(), cjc, 0);
       }
 
     }
 
     BankLogic.goldNewPrice = sell_order.getPrice();
 
     BankLogic.clearOrderBuf();
     BankLogic.clearOrderBufByUser(buy_order.getUser_id());
     BankLogic.clearOrderBufByUser(sell_order.getUser_id());
     BankLogic.clearOrderBufByOid(buy_order.getId());
     BankLogic.clearOrderBufByOid(sell_order.getId());
 
     if (sell_order.getUser_id() != 1000) {
       ChatLogic.addPrivateChat(1000, "系统", sell_order.getUser_id(), "", "您供货的金砖以单价" + sell_order.getPrice() + "的价格成功出售了" + cjc + "个");
     }
     if (buy_order.getUser_id() != 1000)
       ChatLogic.addPrivateChat(1000, "系统", buy_order.getUser_id(), "", "您订购的金砖以单价" + sell_order.getPrice() + "的价格成功买入了" + cjc + "个");
   }
 
   public static void insertCJ_Log(int buy_order_id, int sell_order_id, int count, int price, int sell_user, int buy_user)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_gold_order_bargain (buy_order_id,sell_order_id,count,price,creation_date,sell_user,buy_user)values(?,?,?,?,now(),?,?)");
 
       pstmt.setInt(1, buy_order_id);
       pstmt.setInt(2, sell_order_id);
       pstmt.setInt(3, count);
       pstmt.setInt(4, price);
       pstmt.setInt(5, sell_user);
       pstmt.setInt(6, buy_user);
 
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         pstmt.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static int updateOrderStateAndCJ(int order_id, int state, int cj_count, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 1)
         pstmt = con.prepareStatement("update xiyou_gold_order_buy set state=? ,cj_count=? where id=?");
       else {
         pstmt = con.prepareStatement("update xiyou_gold_order_sell set state=? ,cj_count=? where id=?");
       }
 
       pstmt.setInt(1, state);
       pstmt.setInt(2, cj_count);
       pstmt.setInt(3, order_id);
       rtn = pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         pstmt.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return rtn;
   }
 
   public static ArrayList<Order_Bean> getOrderList(int price, int otype)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (otype == 0) {
         pstmt = con.prepareStatement("select user_id,(count-cj_count) as cun ,creation_date from xiyou_gold_order_buy where   price=? and state<2  ");
       }
       else {
         pstmt = con.prepareStatement("select user_id,(count-cj_count) as cun ,creation_date from xiyou_gold_order_sell where  price=? and state<2  ");
       }
 
       pstmt.setInt(1, price);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Order_Bean order = new Order_Bean();
         order.setUser_id(rs.getInt("user_id"));
         order.setCount(rs.getInt("cun"));
         order.setCreation_date(rs.getTimestamp("creation_date"));
 
         list.add(order);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static ArrayList<Order_Bean> getMyOrderList(int uid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     ArrayList list2 = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.id,A.user_id,A.count,A.price,A.state,A.cj_count,A.creation_date  from xiyou_gold_order_sell as A  where  A.user_id=?  order by A.creation_date desc ");
       pstmt.setInt(1, uid);
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         Order_Bean order = new Order_Bean();
 
         order.setId(rs.getInt("id"));
         order.setUser_id(rs.getInt("user_id"));
         order.setCount(rs.getInt("count"));
         order.setPrice(rs.getInt("price"));
         order.setCj_count(rs.getInt("cj_count"));
         order.setState(rs.getInt("state"));
 
         order.setShop_type(2);
 
         order.setCreation_date(rs.getTimestamp("creation_date"));
         if (order.getState() < 3) {
           list.add(order);
         }
 
       }
 
       pstmt.close();
       rs.close();
       pstmt = con.prepareStatement("select A.id,A.user_id,A.count,A.price,A.state,A.cj_count,A.creation_date  from xiyou_gold_order_buy as A  where  A.user_id=?  order by A.creation_date desc ");
       pstmt.setInt(1, uid);
       int j = 0;
       rs = pstmt.executeQuery();
       while (rs.next()) {
         Order_Bean order = new Order_Bean();
 
         order.setId(rs.getInt("id"));
         order.setUser_id(rs.getInt("user_id"));
         order.setCount(rs.getInt("count"));
         order.setPrice(rs.getInt("price"));
         order.setCj_count(rs.getInt("cj_count"));
         order.setState(rs.getInt("state"));
         order.setShop_type(1);
         order.setCreation_date(rs.getTimestamp("creation_date"));
 
         if (order.getState() < 3)
         {
           for (; j < list.size(); j++)
           {
             if (!((Order_Bean)list.get(j)).getCreation_date().after(order.getCreation_date()))
               break;
             list2.add((Order_Bean)list.get(j));
           }
 
           list2.add(order);
         }
 
       }
 
       for (; j < list.size(); j++)
       {
         list2.add((Order_Bean)list.get(j));
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6) {
       }
     }
     return list2;
   }
 
   public static Order_Bean getOrderBean(int order_id, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Order_Bean order = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 1)
         pstmt = con.prepareStatement("select A.id,A.user_id,A.count,A.price,A.state,A.cj_count,TO_DAYS(now())-TO_DAYS(A.creation_date) as day ,A.creation_date from xiyou_gold_order_buy  as A  where A.id=? ");
       else {
         pstmt = con.prepareStatement("select A.id,A.user_id,A.count,A.price,A.state,A.cj_count,TO_DAYS(now())-TO_DAYS(A.creation_date) as day ,A.creation_date from xiyou_gold_order_sell as A  where  A.id=? ");
       }
       pstmt.setInt(1, order_id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         order = new Order_Bean();
         order.setId(order_id);
         order.setUser_id(rs.getInt("user_id"));
         order.setCount(rs.getInt("count"));
         order.setPrice(rs.getInt("price"));
         order.setState(rs.getInt("state"));
         order.setCj_count(rs.getInt("cj_count"));
         order.setDay(rs.getInt("day"));
         order.setCreation_date(rs.getTimestamp("creation_date"));
 
         return order;
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       try {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         pstmt.close();
       } catch (Exception localException8) {
       }
       try {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       rs.close();
     } catch (Exception localException10) {
     }
     try {
       pstmt.close();
     } catch (Exception localException11) {
     }
     try {
       con.close();
     }
     catch (Exception localException12)
     {
     }
     return null;
   }
 
   public static ArrayList<OrderBargainBean> getGoldOrderCJList(int orderid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 2) {
         pstmt = con.prepareStatement("select buy_order_id,sell_order_id,count,creation_date,price,sell_user,buy_user from xiyou_gold_order_bargain where sell_order_id=? ");
         pstmt.setInt(1, orderid);
       } else {
         pstmt = con.prepareStatement("select buy_order_id,sell_order_id,count,creation_date,price,sell_user,buy_user from xiyou_gold_order_bargain where buy_order_id=? ");
         pstmt.setInt(1, orderid);
       }
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         OrderBargainBean order = new OrderBargainBean();
 
         order.setBuy_order_id(rs.getInt("buy_order_id"));
         order.setSell_order_id(rs.getInt("sell_order_id"));
         order.setCount(rs.getInt("count"));
         order.setCreation_date(rs.getTimestamp("creation_date"));
         order.setPrice(rs.getInt("price"));
         order.setSell_user_id(rs.getInt("sell_user"));
         order.setBuy_user_id(rs.getInt("buy_user"));
 
         list.add(order);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static int cancel_Order(int user_id, int order_id, int type)
   {
     int rtn = 1;
     Connection con = null;
     PreparedStatement pstmt = null;
 
     Order_Bean order = getOrderBean(order_id, type);
 
     if ((order == null) || (order.getUser_id() != user_id)) {
       return -5;
     }
 
     if (order.getState() == 2) {
       return -8;
     }
 
     if (order.getState() == 3) {
       return -5;
     }
 
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 1)
         pstmt = con.prepareStatement("update xiyou_gold_order_buy set state=? where id=?");
       else {
         pstmt = con.prepareStatement("update xiyou_gold_order_sell set state=? where id=?");
       }
 
       pstmt.setInt(1, 3);
       pstmt.setInt(2, order_id);
 
       int r = pstmt.executeUpdate();
 
       if (r > 0)
       {
         int nr = order.getCount() - order.getCj_count();
 
         if (type == 1) {
           TempLogic.userAddMoney(user_id, nr * order.getPrice(), 13, 0, 0);
         }
         else {
           TempLogic.userAddGold(user_id, nr, 12, 0, 0);
         }
 
         BankLogic.clearOrderBuf();
         BankLogic.clearOrderBufByUser(order.getUser_id());
         BankLogic.clearOrderBufByOid(order.getId());
 
         rtn = 1;
       }
       else {
         return -2;
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return -2;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6)
       {
       }
     }
     try
     {
       pstmt.close();
     } catch (Exception localException7) {
     }
     try {
       con.close();
     }
     catch (Exception localException8) {
     }
     return rtn;
   }
 
   public static boolean checkUserMoneyInfo()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserRole ur = null;
     int role_id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_money_check(user_id) select id as user_id from xiyou_user_role where silver>15000000 or gold >60000");
       pstmt.executeUpdate();
 
       pstmt = con.prepareStatement("insert into xiyou_money_check(user_id) select user_id from xiyou_bank_account where balance > 15000000");
       pstmt.executeUpdate();
 
       pstmt = con.prepareStatement("insert into xiyou_money_check(user_id) select user_id from xiyou_bank_account_gold where gold > 60000");
       pstmt.executeUpdate();
 
       pstmt = con.prepareStatement("insert into xiyou_money_check(user_id)select user_id from xiyou_gold_order_buy group by user_id  having sum((count-cj_count)*price)>15000000");
       pstmt.executeUpdate();
 
       pstmt = con.prepareStatement("insert into xiyou_money_check(user_id)select user_id from xiyou_gold_order_sell  group by user_id having sum(ifnull((count-cj_count),0))>60000");
       pstmt.executeUpdate();
 
       pstmt = con.prepareStatement("select distinct(user_id) from xiyou_money_check  order by user_id");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         checkUserMoney(rs.getInt("user_id"));
       }
       pstmt = con.prepareStatement("delete from xiyou_money_check");
       pstmt.executeUpdate();
 
       return true;
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       try {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         pstmt.close();
       } catch (Exception localException8) {
       }
       try {
         con.close();
       } catch (Exception localException9) {
       }
     }
     return false;
   }
 
   public static boolean checkUserMoney(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int userid = roleid;
     int silver = 0;
     int gold = 0;
     int ck_s = 0;
     int ck_g = 0;
     int order_s = 0;
     int order_g = 0;
     int allSilver = 0;
     int allGold = 0;
     int outSilver = 0;
     int outGold = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT A.id,ifnull(A.silver,0)as silver,ifnull(A.gold,0)as gold,ifnull(B.balance,0) as ck_s,ifnull(C.gold,0) as ck_g FROM `xiyou_user_role` as A LEFT JOIN xiyou_bank_account  as B on A.id=B.user_id  LEFT JOIN  xiyou_bank_account_gold as C on A.id=C.user_id where A.id=? order by A.id");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         userid = rs.getInt("id");
         silver = rs.getInt("silver");
         gold = rs.getInt("gold");
         ck_s = rs.getInt("ck_s");
         ck_g = rs.getInt("ck_g");
       }
       pstmt = con.prepareStatement("select sum(ifnull((count-cj_count),0)) as order_g from xiyou_gold_order_sell where state <> 3 and user_id= ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         order_g = rs.getInt("order_g");
       }
       pstmt = con.prepareStatement("select sum(ifnull((count-cj_count)*price,0)) as order_s from xiyou_gold_order_buy where state <> 3 and user_id = ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         order_s = rs.getInt("order_s");
       }
       if ((userid < 0) || (silver < 0) || (gold < 0) || (ck_s < 0) || (ck_g < 0) || (order_s < 0) || (order_g < 0)) {
         pstmt = con.prepareStatement("insert into xiyou_money_check_log(user_id,silver,out_silver,gold,out_gold,creation_date) values(" + userid + ",-1,-1,-1,-1,now())");
         pstmt.executeUpdate();
         return false;
       }
       allSilver = silver + ck_s + order_s;
       allGold = gold + ck_g + order_g;
 
       outSilver = allSilver - Constant.getsilverlimit(roleid);
 
       outGold = allGold - Constant.getgoldlimit(roleid);
       if (outSilver > 0) {
         if (order_s > 0) {
           pstmt = con.prepareStatement("update xiyou_gold_order_buy set state = 3 where user_id=" + userid);
           pstmt.executeUpdate();
           BankLogic.clearOrderBufByUser(userid);
           ck_s += order_s;
         }
         if (silver > Constant.getsilverlimit(roleid)) {
           pstmt = con.prepareStatement("update xiyou_user_role set silver=" + Constant.getsilverlimit(roleid) + " where id=" + userid);
           pstmt.executeUpdate();
           ck_s = ck_s + silver - Constant.getsilverlimit(roleid);
         }
         try {
           pstmt = con.prepareStatement("insert into xiyou_bank_account (user_id,balance)values(?,0)");
           pstmt.setInt(1, userid);
           pstmt.executeUpdate();
         } catch (Exception localException4) {
         }
         pstmt = con.prepareStatement("update xiyou_bank_account  set state = 1,balance=" + ck_s + " where user_id=" + userid);
         pstmt.executeUpdate();
         ChatLogic.addSystemMessage(userid, "由于您银两拥有量过多，系统已自动撤回您所有的银两交易订单,为防止被盗损失,已将您的银两存款冻结.");
       }
       else {
         outSilver = 0;
       }
       if (outGold > 0) {
         if (order_g > 0) {
           pstmt = con.prepareStatement("update xiyou_gold_order_sell set state = 3 where user_id=" + userid);
           pstmt.executeUpdate();
           BankLogic.clearOrderBufByUser(userid);
           ck_g += order_g;
         }
         if (gold > Constant.getgoldlimit(roleid)) {
           pstmt = con.prepareStatement("update xiyou_user_role set gold=" + Constant.getgoldlimit(roleid) + " where id=" + userid);
           pstmt.executeUpdate();
           ck_g = ck_g + gold - Constant.getgoldlimit(roleid);
         }
         try {
           pstmt = con.prepareStatement("insert into xiyou_bank_account_gold (user_id,gold)values(?,0)");
           pstmt.setInt(1, userid);
           pstmt.executeUpdate();
         } catch (Exception localException5) {
         }
         pstmt = con.prepareStatement("update xiyou_bank_account_gold  set state=1,gold=" + ck_g + " where user_id=" + userid);
         pstmt.executeUpdate();
         ChatLogic.addSystemMessage(userid, "由于您金砖拥有量过多，系统已自动撤回您所有的金砖交易订单,为防止被盗损失,已将您的金砖存款冻结.");
       }
       else {
         outGold = 0;
       }
       if ((outSilver > 0) || (outGold > 0)) {
         pstmt = con.prepareStatement("insert into xiyou_money_check_log(user_id,silver,out_silver,gold,out_gold,creation_date) values(" + userid + "," + allSilver + "," + outSilver + "," + allGold + "," + outGold + ",now())");
         pstmt.executeUpdate();
       }
       return true;
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       try {
         rs.close();
       } catch (Exception localException12) {
       }
       try {
         pstmt.close();
       } catch (Exception localException13) {
       }
       try {
         con.close();
       }
       catch (Exception localException14) {
       }
     }
     return false;
   }
 
   public static String getCheckUserMoneyLog(int day)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     String s_str = "";
     String g_str = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_money_check_log where to_days(creation_date)=to_days(now())-? order by id desc");
       pstmt.setInt(1, day);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         int user_id = rs.getInt("user_id");
         String userName = RoleDAO.getRoleName(user_id);
         int s_state = getBalanceState(user_id);
         int g_state = getGoldState(user_id);
         if (rs.getInt("out_silver") > 0) {
           if (s_state == 1)
             s_str = "<td bgcolor='red'>" + rs.getInt("out_silver") + "</td><td>冻结.<a href='checkUserMoneyInfo.jsp?user_id=" + user_id + "&action=2&day=" + day + "'>解冻</a></td>";
           else
             s_str = "<td bgcolor='green'>" + rs.getInt("out_silver") + "</td><td>正常.<a href='checkUserMoneyInfo.jsp?user_id=" + user_id + "&action=3&day=" + day + "'>冻结</a></td>";
         }
         else if (rs.getInt("silver") > 0) {
           if (s_state == 1)
             s_str = "<td>" + rs.getInt("out_silver") + "</td><td>冻结.<a href='checkUserMoneyInfo.jsp?user_id=" + user_id + "&action=2&day=" + day + "'>解冻</a></td>";
           else
             s_str = "<td>" + rs.getInt("out_silver") + "</td><td>正常.<a href='checkUserMoneyInfo.jsp?user_id=" + user_id + "&action=3&day=" + day + "'>冻结</a></td>";
         }
         else {
           s_str = "<td>" + rs.getInt("out_silver") + "</td><td>无存款</td>";
         }
 
         if (rs.getInt("out_gold") > 0) {
           if (g_state == 1)
             g_str = "<td bgcolor='red'>" + rs.getInt("out_gold") + "</td><td>冻结.<a href='checkUserMoneyInfo.jsp?user_id=" + user_id + "&action=4&day=" + day + "'>解冻</a></td>";
           else
             g_str = "<td bgcolor='green'>" + rs.getInt("out_gold") + "</td><td><font bgcolor='green'>正常</font>.<a href='checkUserMoneyInfo.jsp?user_id=" + user_id + "&action=5&day=" + day + "'>冻结</a></td>";
         }
         else if (rs.getInt("gold") > 0) {
           if (g_state == 1)
             g_str = "<td>" + rs.getInt("out_gold") + "</td><td>冻结.<a href='checkUserMoneyInfo.jsp?user_id=" + user_id + "&action=4&day=" + day + "'>解冻</a></td>";
           else
             g_str = "<td>" + rs.getInt("out_gold") + "</td><td><font bgcolor='green'>正常</font>.<a href='checkUserMoneyInfo.jsp?user_id=" + user_id + "&action=5&day=" + day + "'>冻结</a></td>";
         }
         else {
           g_str = "<td>" + rs.getInt("out_gold") + "</td><td>无存款</td>";
         }
 
         rtn = rtn + "<tr><td><a href='user_info.jsp?role_id=" + user_id + "'>" + userName + "(" + user_id + ")</a></td>" + 
           "<td>" + rs.getInt("silver") + "</td>" + s_str + "<td>" + rs.getInt("gold") + "</td>" + g_str + 
           "<td>" + rs.getString("creation_date") + "</td></tr>";
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6) {
       }
     }
     return rtn;
   }
 
   public static UserRole getUserAllMoneyInfo(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserRole ur = null;
     int silver = 0;
     int gold = 0;
     int ck_s = 0;
     int ck_g = 0;
     int order_s = 0;
     int order_g = 0;
     int allSilver = 0;
     int allGold = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT A.id,ifnull(A.silver,0)as silver,ifnull(A.gold,0)as gold,ifnull(B.balance,0) as ck_s,ifnull(C.gold,0) as ck_g FROM `xiyou_user_role` as A LEFT JOIN xiyou_bank_account  as B on A.id=B.user_id  LEFT JOIN  xiyou_bank_account_gold as C on A.id=C.user_id where A.id=? order by A.id");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         ur = new UserRole();
         ur.setId(rs.getInt("id"));
         silver = rs.getInt("silver");
         gold = rs.getInt("gold");
         ck_s = rs.getInt("ck_s");
         ck_g = rs.getInt("ck_g");
         pstmt = con.prepareStatement("select sum(ifnull((count-cj_count),0)) as order_g from xiyou_gold_order_sell where state <> 3 and user_id= ?");
         pstmt.setInt(1, roleid);
         rs = pstmt.executeQuery();
         if (rs.next()) {
           order_g = rs.getInt("order_g");
         }
         pstmt = con.prepareStatement("select sum(ifnull((count-cj_count)*price,0)) as order_s from xiyou_gold_order_buy where state <> 3 and user_id = ?");
         pstmt.setInt(1, roleid);
         rs = pstmt.executeQuery();
         if (rs.next()) {
           order_s = rs.getInt("order_s");
         }
         allSilver = silver + ck_s + order_s;
         allGold = gold + ck_g + order_g;
         ur.setSilver(allSilver);
         ur.setGold(allGold);
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return ur;
   }
 
   public static int getUserTodayUseGold(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserRole ur = null;
     int use_silver = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select ifnull(sum(abs(gold)),0) as g from xiyou_log_gold where to_days(creation_date)=to_days(now()) and user_id = ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         use_silver = rs.getInt("g");
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return use_silver;
   }
 
   public static int getUserTodayUseSilver(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserRole ur = null;
     int use_silver = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select ifnull(sum(abs(money)),0) as s  FROM xiyou_log_money where to_days(creation_date)=to_days(now()) and user_id = ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         use_silver = rs.getInt("s");
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return use_silver;
   }
 
   public static ArrayList<UserRole> getZJ_TJ_list()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     ArrayList list = new ArrayList();
 
     String rtn = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT A.id,A.name,A.silver,A.gold,B.balance,C.gold as ck_g  FROM `xiyou_user_role` as A   LEFT JOIN xiyou_bank_account  as B on A.id=B.user_id  LEFT JOIN  xiyou_bank_account_gold as C on A.id=C.user_id where  A.id>1001 order by A.gold*1500+A.silver+B.balance+C.gold*1500 desc limit 0,500 ");
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         UserRole ur = new UserRole();
         ur.setId(rs.getInt("id"));
         ur.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
 
         if (rs.getInt("balance") > 0)
           ur.setSilver(rs.getInt("silver") + rs.getInt("balance"));
         else {
           ur.setSilver(rs.getInt("silver"));
         }
 
         if (rs.getInt("ck_g") > 0)
           ur.setGold(rs.getInt("gold") + rs.getInt("ck_g"));
         else {
           ur.setGold(rs.getInt("gold"));
         }
 
         list.add(ur);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static long[] getZJ_TJ_date()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     long xj_s = 0L;
     long xj_g = 0L;
     long qz_g = 0L;
     long qz_s = 0L;
     long ck_s = 0L;
     long ck_g = 0L;
     long shop_s = 0L;
     long cz_sum = 0L;
     long xh_sum = 0L;
 
     long[] rtn = new long[9];
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT sum(silver) as s,sum(gold) as g FROM `xiyou_user_role` where id not in (1000,1001,1050,1051,1053,1057,2070,5861,38949)");
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         xj_s = rs.getLong("s");
         xj_g = rs.getLong("g");
       }
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement("SELECT sum(balance) as s FROM xiyou_bank_account   where  user_id not in (1000,1001,1050,1051,1053,1057,2070,5861,38949)");
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         ck_s = rs.getLong("s");
       }
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement("SELECT sum(count-cj_count) as g FROM xiyou_gold_order_sell where state<2 and user_id not in (1000,1001,1050,1051,1053,1057,2070,5861,38949) ");
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         qz_g = rs.getLong("g");
       }
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement("SELECT sum((count-cj_count)*price) as s FROM xiyou_gold_order_buy where state<2 and user_id not in (1000,1001,1050,1051,1053,1057,2070,5861,38949) ");
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         qz_s = rs.getLong("s");
       }
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement("SELECT sum((count-cj_count)*price) as s FROM xiyou_bourse_order_buy_goods where state<2 and user_id not in (1000,1001,1050,1051,1053,1057,2070,5861,38949)");
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         shop_s = rs.getLong("s");
       }
 
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement("SELECT sum(gold) as s FROM xiyou_bank_account_gold   where  user_id not in (1000,1001,1050,1051,1053,1057,2070,5861,38949)");
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         ck_g = rs.getLong("s");
       }
 
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement(" SELECT sum(money) as s FROM xiyou_pay where money>0 and state=1 and TO_DAYS(creation_date)=TO_DAYS(now()) ");
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         cz_sum = rs.getLong("s");
       }
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement(" SELECT sum(gold) as g FROM xiyou_log_gold where type not in(2,5,8,12,15,16,30,31)  and TO_DAYS(creation_date)=TO_DAYS(now()) and user_id not in (1000,1001,1050,1051,1053,1057,2070,5861,38949)");
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         xh_sum = rs.getLong("g");
       }
 
       rtn[0] = xj_g;
       rtn[1] = xj_s;
       rtn[2] = ck_s;
       rtn[3] = qz_g;
       rtn[4] = qz_s;
       rtn[5] = shop_s;
       rtn[6] = cz_sum;
       rtn[7] = xh_sum;
       rtn[8] = ck_g;
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6) {
       }
     }
     return rtn;
   }
 
   public static void save_zjtj_log()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     long[] d = getZJ_TJ_date();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_log_zjtj (xj_g,xj_s,ck_s,qz_g,qz_s,shop_s,cz_sum,xh_sum ,ck_g,creation_date)values(?,?,?,?,?,?,?,?,?,now())");
       pstmt.setLong(1, d[0]);
       pstmt.setLong(2, d[1]);
       pstmt.setLong(3, d[2]);
       pstmt.setLong(4, d[3]);
       pstmt.setLong(5, d[4]);
       pstmt.setLong(6, d[5]);
       pstmt.setLong(7, d[6]);
       pstmt.setLong(8, d[7]);
       pstmt.setLong(9, d[8]);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         pstmt.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static long[] getZJ_TJ_log(int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     long[] rtn = new long[9];
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT *  FROM `xiyou_log_zjtj`  where TO_DAYS(creation_date)=TO_DAYS(now())-?");
       pstmt.setInt(1, type - 1);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[0] = rs.getLong("xj_g");
         rtn[1] = rs.getLong("xj_s");
         rtn[2] = rs.getLong("ck_s");
         rtn[3] = rs.getLong("qz_g");
         rtn[4] = rs.getLong("qz_s");
         rtn[5] = rs.getLong("shop_s");
         rtn[6] = rs.getLong("cz_sum");
         rtn[7] = rs.getLong("xh_sum");
         rtn[8] = rs.getLong("ck_g");
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6) {
       }
     }
     return rtn;
   }
 
   public static void save_ht_log()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_ht_goods_log (id,name,num)  SELECT B.id,B.name,sum(A.num) as s  from  xiyou_user_goods as A , xiyou_goods as B where A.goodsid=B.id group by B.id ");
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("insert into xiyou_ht_arming_log (id,name,level,num)  SELECT B.id,C.name,C.level ,count(A.arming_id) as s  from  xiyou_user_arming as A , xiyou_arming as B ,  xiyou_arming_class as C where A.arming_id=B.id and B.class_id=C.class_id group by C.class_id order by C.level desc ");
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("insert into xiyou_ht_stone_log (type,name,level,num)  SELECT C.type,C.name,B.level,count(A.s_id) as s  from  xiyou_user_stone as A , xiyou_stone as B ,  xiyou_stone_type as C  where A.s_id=B.id and B.type=C.type group by C.type ,B.level order by B.level desc ,C.type ");
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("insert into xiyou_ht_fj_log (name,sort,num)  SELECT B.name,B.sort,count(A.id) as s  from  xiyou_player_cortege as A , xiyou_npc_attribute as B  where A.npc_id=B.id  group by B.base_npc_id order by B.sort ");
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         pstmt.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static void save_ally_online_log()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       Hashtable nr = new Hashtable();
 
       for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
         Session sess = (Session)e.nextElement();
         if (sess != null) {
           int cid = sess.getCid();
           Integer key = new Integer(cid);
           if (nr.containsKey(key))
           {
             int count = ((Integer)nr.get(key)).intValue();
             count++;
             nr.put(key, new Integer(count));
           }
           else
           {
             nr.put(key, new Integer(1));
           }
 
         }
 
       }
 
       Enumeration enu = nr.keys();
       while (enu.hasMoreElements()) {
         Integer key = (Integer)enu.nextElement();
         Integer val = (Integer)nr.get(key);
 
         pstmt = con.prepareStatement("insert into xiyou_ally_online_log (cid,count,creation_date)values(?,?,now())");
         pstmt.setInt(1, key.intValue());
         pstmt.setInt(2, val.intValue());
 
         pstmt.executeUpdate();
 
         pstmt.close();
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         pstmt.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static ArrayList<BankLogBean> getMoneyLogList(int uid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select type,money,bank_money,creation_date from xiyou_bank_account_log where user_id=? order by creation_date desc limit 0,100");
 
       pstmt.setInt(1, uid);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         BankLogBean bean = new BankLogBean();
         bean.setType(rs.getInt("type"));
         bean.setMoney(rs.getInt("money"));
         bean.setBank_money(rs.getInt("bank_money"));
         bean.setCreation_date(rs.getTimestamp("creation_date"));
 
         list.add(bean);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static ArrayList<BankLogBean> getMoneyLogList_Gold(int uid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select type,gold,bank_gold,creation_date from xiyou_bank_account_gold_log where user_id=? order by creation_date desc limit 0,100");
 
       pstmt.setInt(1, uid);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         BankLogBean bean = new BankLogBean();
         bean.setType(rs.getInt("type"));
         bean.setMoney(rs.getInt("gold"));
         bean.setBank_money(rs.getInt("bank_gold"));
         bean.setCreation_date(rs.getTimestamp("creation_date"));
 
         list.add(bean);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static JinQuanBean getJinQuanInfo(int id, int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     JinQuanBean jqBean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from goldcard_info where id = ? and userId = ?");
       pstmt.setInt(1, id);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         jqBean = new JinQuanBean();
         jqBean.setId(rs.getInt("id"));
         jqBean.setOrderId(rs.getString("orderId"));
         jqBean.setUserid(rs.getInt("userId"));
         jqBean.setCardnum(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cardNum")));
         jqBean.setPassword(Tools.getString_ISO_8859_1_to_gbk(rs.getString("password")));
         jqBean.setStatus(rs.getInt("status"));
         jqBean.setRmb(rs.getInt("rmb"));
         return jqBean;
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       try {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         pstmt.close();
       } catch (Exception localException8) {
       }
       try {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       rs.close();
     } catch (Exception localException10) {
     }
     try {
       pstmt.close();
     } catch (Exception localException11) {
     }
     try {
       con.close();
     }
     catch (Exception localException12) {
     }
     return null;
   }
 
   public static ArrayList<JinQuanBean> getJinQuanUserPayLogs(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select cardNum , createDate ,status from goldcard_logs where userId = ?  and (status = 3 or status = 100 or status = 1012 ) and cardNum > 0 order by createDate desc");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         JinQuanBean bean = new JinQuanBean();
         bean.setCardnum(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cardNum")));
         bean.setStatus(rs.getInt("status"));
         bean.setCreation_date(rs.getTimestamp("createDate").getTime());
         list.add(bean);
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static void insertJinQuan(String orderId, int userId, String userName, int rmb)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("insert into goldcard_info(userId,userName,orderId,status,sub_id,rmb,createDate)values(?,?,?,1000,?,?,now())");
       pstmt.setInt(1, userId);
       pstmt.setString(2, Tools.getString_gbk_to_iso(userName));
       pstmt.setString(3, orderId);
       pstmt.setInt(4, SanGuoUtil.SUBAREA_ID);
       pstmt.setInt(5, rmb);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         pstmt.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static boolean insertMakeJinJuanLog(int userId, String roleName, String orderId, String cardnum, int status)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into goldcard_logs(userId,userName,orderId,status,cardNum,createDate)values(?,?,?,?,?,now())");
       pstmt.setInt(1, userId);
       pstmt.setString(2, Tools.getString_gbk_to_iso(roleName));
       pstmt.setString(3, orderId);
       pstmt.setInt(4, status);
       pstmt.setString(5, cardnum);
       if (pstmt.executeUpdate() == 1) {
         BankLogic.clearJinQuanUserPayLogs(userId);
         return true;
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6)
       {
       }
     }
     try
     {
       pstmt.close();
     } catch (Exception localException7) {
     }
     try {
       con.close();
     }
     catch (Exception localException8) {
     }
     return false;
   }
 
   public static boolean updateJinQuanStatus(int id, int status)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     boolean bool = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
 
       pstmt = con.prepareStatement("update goldcard_info set status = ? ,updateDate = now() where id = ?");
       pstmt.setInt(1, status);
       pstmt.setInt(2, id);
       if (pstmt.executeUpdate() == 1)
         bool = true;
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         pstmt.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return bool;
   }
 
   public static boolean updateJinQuanStatus(String orderid, int status)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
 
       pstmt = con.prepareStatement("update goldcard_info set status = ? where orderId = ?");
       pstmt.setInt(1, status);
       pstmt.setString(2, orderid);
       if (pstmt.executeUpdate() == 1) {
         System.out.println("Test3:" + orderid);
         return true;
       }
     }
     catch (Exception e) {
       System.out.println("Test:" + orderid);
       e.printStackTrace();
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6)
       {
       }
     }
     try
     {
       pstmt.close();
     } catch (Exception localException7) {
     }
     try {
       con.close();
     }
     catch (Exception localException8) {
     }
     System.out.println("Test2:" + orderid);
     return false;
   }
 
   public static JinQuanBean getJinQuanInfoByOrderId(String orderid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     JinQuanBean jqBean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from goldcard_info where orderId = ?");
       pstmt.setString(1, orderid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         jqBean = new JinQuanBean();
         jqBean.setId(rs.getInt("id"));
         jqBean.setOrderId(rs.getString("orderId"));
         jqBean.setUserid(rs.getInt("userId"));
         jqBean.setCardnum(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cardNum")));
         jqBean.setPassword(Tools.getString_ISO_8859_1_to_gbk(rs.getString("password")));
         jqBean.setStatus(rs.getInt("status"));
         jqBean.setCreation_date(rs.getTimestamp("createDate").getTime());
         jqBean.setUpdate_date(rs.getTimestamp("updateDate").getTime());
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return jqBean;
   }
 
   public static void updateJinQuanStatus(String id, String cardNum, String password, int status, int rmb)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("update goldcard_info set cardNum = ?,password = ?,status = ?,rmb =?  where orderId = ?");
       pstmt.setString(1, cardNum);
       pstmt.setString(2, password);
       pstmt.setInt(3, status);
       pstmt.setInt(4, rmb);
       pstmt.setString(5, id);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         pstmt.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static int getUserJinQuanCount_DB(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select count from goldcard_entry_logs where role_id=?");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return rs.getInt("count");
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return 0;
     } finally {
       try {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         pstmt.close();
       } catch (Exception localException8) {
       }
       try {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       rs.close();
     } catch (Exception localException10) {
     }
     try {
       pstmt.close();
     } catch (Exception localException11) {
     }
     try {
       con.close();
     }
     catch (Exception localException12) {
     }
     return 0;
   }
 
   public static void insertJinQuanChargeLogs(String orderId, int userId, String userName, String cardNum, String password)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into goldcard_charge_logs(orderId,userId,userName,cardNum,password,createDate)values(?,?,?,?,?,now())");
       pstmt.setString(1, orderId);
       pstmt.setInt(2, userId);
       pstmt.setString(3, Tools.getString_gbk_to_iso(userName));
       pstmt.setString(4, cardNum);
       pstmt.setString(5, password);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         pstmt.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static void addUserJinQuanCount_DB(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean hasDB = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select count from goldcard_entry_logs where role_id=?");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         hasDB = true;
       }
 
       rs.close();
       pstmt.close();
 
       if (hasDB)
       {
         pstmt = con.prepareStatement("update goldcard_entry_logs set count=count+1 where role_id=?");
         pstmt.setInt(1, user_id);
         pstmt.executeUpdate();
       }
       else
       {
         pstmt = con.prepareStatement("insert into goldcard_entry_logs (role_id,count)values(?,1)");
         pstmt.setInt(1, user_id);
         pstmt.executeUpdate();
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
   }
 
   public static void updateJinQuanChargeStatus(String orderId, int status) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update goldcard_charge_logs set status = ? where orderId = ?");
       pstmt.setInt(1, status);
       pstmt.setString(2, orderId);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         pstmt.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static JinQuanBean getJinQuanChargeLogsByOrderId(String orderid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     JinQuanBean jqBean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from goldcard_charge_logs where orderId = ?");
       pstmt.setString(1, orderid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         jqBean = new JinQuanBean();
         jqBean.setOrderId(rs.getString("orderId"));
         jqBean.setUserid(rs.getInt("userId"));
         jqBean.setCardnum(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cardNum")));
         jqBean.setPassword(Tools.getString_ISO_8859_1_to_gbk(rs.getString("password")));
         jqBean.setStatus(rs.getInt("status"));
         return jqBean;
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       try {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         pstmt.close();
       } catch (Exception localException8) {
       }
       try {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       rs.close();
     } catch (Exception localException10) {
     }
     try {
       pstmt.close();
     } catch (Exception localException11) {
     }
     try {
       con.close();
     }
     catch (Exception localException12) {
     }
     return null;
   }
 
   public static JinQuanBean getJinQuanInfoByCardNum(String cardNum)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     JinQuanBean jqBean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from goldcard_info where cardNum = ?");
       pstmt.setString(1, Tools.getString_gbk_to_iso(cardNum));
       rs = pstmt.executeQuery();
       if (rs.next()) {
         jqBean = new JinQuanBean();
         jqBean.setId(rs.getInt("id"));
         jqBean.setOrderId(rs.getString("orderId"));
         jqBean.setUserid(rs.getInt("userId"));
         jqBean.setCardnum(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cardNum")));
         jqBean.setPassword(Tools.getString_ISO_8859_1_to_gbk(rs.getString("password")));
         jqBean.setStatus(rs.getInt("status"));
         return jqBean;
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       try {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         pstmt.close();
       } catch (Exception localException8) {
       }
       try {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       rs.close();
     } catch (Exception localException10) {
     }
     try {
       pstmt.close();
     } catch (Exception localException11) {
     }
     try {
       con.close();
     }
     catch (Exception localException12) {
     }
     return null;
   }
 
   public static ArrayList<JinQuanBean> getJinQuanList(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from goldcard_info where sub_id = ?  and userId = ? and (status = 0 or status = 1 or status = 2 or status = 3) order by createDate desc");
       pstmt.setInt(1, SanGuoUtil.SUBAREA_ID);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
 
       while (rs.next())
         if ((rs.getInt("status") != 3) || 
           (System.currentTimeMillis() - rs.getTimestamp("updateDate").getTime() <= 172800000L))
         {
           JinQuanBean jqBean = new JinQuanBean();
           jqBean.setId(rs.getInt("id"));
           jqBean.setOrderId(rs.getString("orderId"));
           jqBean.setCardnum(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cardNum")));
           jqBean.setPassword(Tools.getString_ISO_8859_1_to_gbk(rs.getString("password")));
           jqBean.setStatus(rs.getInt("status"));
           jqBean.setRmb(rs.getInt("rmb"));
           list.add(jqBean);
         }
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static int clearUserJinQuanCount_DB()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update goldcard_entry_logs set count=0");
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return 0;
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static JinQuanBean getJinQuanInfoByRoleId(int roleid, int status, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     JinQuanBean jqBean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from goldcard_info where sub_id = ? and userId = ? and status = ? and rmb = ?");
       pstmt.setInt(1, SanGuoUtil.SUBAREA_ID);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, status);
       pstmt.setInt(4, type);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         jqBean = new JinQuanBean();
         jqBean.setId(rs.getInt("id"));
         jqBean.setOrderId(rs.getString("orderId"));
         jqBean.setUserid(rs.getInt("userId"));
         jqBean.setCardnum(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cardNum")));
         jqBean.setPassword(Tools.getString_ISO_8859_1_to_gbk(rs.getString("password")));
         jqBean.setStatus(rs.getInt("status"));
         jqBean.setRmb(rs.getInt("rmb"));
       }
     } catch (Exception e) {
       e.printStackTrace();
       jqBean = new JinQuanBean();
       jqBean.setId(-1);
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return jqBean;
   }
 
   public static boolean addJinQuan(int id, int sellroleid, int buyroleid, int status)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     boolean bool = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       if (buyroleid > 0) {
         pstmt = con.prepareStatement("update goldcard_info set userId = ? , status = ?  where id = ? and userId = ?");
         pstmt.setInt(1, buyroleid);
         pstmt.setInt(2, status);
         pstmt.setInt(3, id);
         pstmt.setInt(4, sellroleid);
       } else {
         pstmt = con.prepareStatement("update goldcard_info set status = ?  where id = ? and userId = ?");
         pstmt.setInt(1, status);
         pstmt.setInt(2, id);
         pstmt.setInt(3, sellroleid);
       }
 
       if (pstmt.executeUpdate() == 1)
         bool = true;
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         pstmt.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return bool;
   }
 
   public static ArrayList<JinQuanBean> getUserJinQuanList(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from goldcard_logs where userId = ? order by createDate desc");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         JinQuanBean bean = new JinQuanBean();
         bean.setOrderId(rs.getString("orderId"));
         bean.setUsername(Tools.getString_ISO_8859_1_to_gbk(rs.getString("userName")));
         bean.setStatus(rs.getInt("status"));
         bean.setCreation_date(rs.getTimestamp("createDate").getTime());
         bean.setCardnum(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cardNum")));
         list.add(bean);
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static boolean roleCanMakeGoldCard(int userId)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     boolean result = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select count(*) from goldcard_logs where userId = ? and (to_days(createDate)=to_days(now())) and status=0 and cardNum !=0 ");
       pstmt.setInt(1, userId);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         count = rs.getInt("count(*)");
       }
 
       if (count < 5)
         result = true;
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return result;
   }
 
   public static int jinQuanOperateCount(int userId, int status)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select count(*) as c from goldcard_logs where userId = ? and status=? and cardNum > 0 and (to_days(createDate)=to_days(now()))");
       pstmt.setInt(1, userId);
       pstmt.setInt(2, status);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt("c");
     }
     catch (Exception e) {
       e.printStackTrace();
       count = -1;
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return count;
   }
 
   public static int subAreaCanMakeGoldCard()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select count(*) from goldcard_logs where to_days(createDate)=to_days(now()) and status=0 and cardNum !=0 ");
       rs = pstmt.executeQuery();
       while (rs.next())
         count = rs.getInt("count(*)");
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return count;
   }
 
   public static ArrayList<Order_Bean> getBuyOrderList(int pageid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_ALL_BUY_ORDER_LIST);
       pstmt.setInt(1, pageid * 50);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         Order_Bean order = new Order_Bean();
         order.setId(rs.getInt("id"));
         order.setUser_id(rs.getInt("user_id"));
         order.setCount(rs.getInt("count"));
         order.setPrice(rs.getInt("price"));
         order.setCj_count(rs.getInt("cj_count"));
         order.setState(rs.getInt("state"));
         order.setShop_type(1);
         order.setCreation_date(rs.getTimestamp("creation_date"));
         list.add(order);
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
   public static ArrayList<Order_Bean> getSellOrderList(int pageid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_ALL_SELL_ORDER_LIST);
       pstmt.setInt(1, pageid * 50);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         Order_Bean order = new Order_Bean();
         order.setId(rs.getInt("id"));
         order.setUser_id(rs.getInt("user_id"));
         order.setCount(rs.getInt("count"));
         order.setPrice(rs.getInt("price"));
         order.setCj_count(rs.getInt("cj_count"));
         order.setState(rs.getInt("state"));
         order.setShop_type(2);
         order.setCreation_date(rs.getTimestamp("creation_date"));
         list.add(order);
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static int updateGoldOrderBuyRecord(int price, int r_count, int sys_count)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_GOLD_ORDER_BUY_RECORD);
       pstmt.setInt(1, r_count);
       pstmt.setInt(2, sys_count);
       pstmt.setInt(3, price);
 
       rtn = pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       rtn = -9;
       try
       {
         pstmt.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return rtn;
   }
 
   public static int addGoldOrderBuyRecord(int price, int r_count, int sys_count)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_gold_order_buy_record (price,r_count,sys_count)values(?,?,?) ");
       pstmt.setInt(1, price);
       pstmt.setInt(2, r_count);
       pstmt.setInt(3, sys_count);
       rtn = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         pstmt.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return rtn;
   }
 
   public static int getGoldOrderBuyRecord()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select sum(r_count) as r from  xiyou_gold_order_buy_record  ");
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt("r");
     }
     catch (Exception e) {
       e.printStackTrace();
       count = -9;
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6) {
       }
     }
     return count;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.BankDAO
 * JD-Core Version:    0.6.2
 */