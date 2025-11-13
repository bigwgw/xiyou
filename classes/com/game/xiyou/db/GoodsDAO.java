 package com.game.xiyou.db;
 
 import com.game.xiyou.HDUtil;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.DropBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.HDPrizeBean;
 import com.game.xiyou.bean.HeadBean;
 import com.game.xiyou.bean.HouseBean;
 import com.game.xiyou.bean.JydBean;
 import com.game.xiyou.bean.MyBagBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.OrderBargainBean;
 import com.game.xiyou.bean.Order_Bean;
 import com.game.xiyou.bean.Order_Stat_Bean;
 import com.game.xiyou.bean.SkyGoldLogs;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.BourseLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.ForgeLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HDLogic;
 import com.game.xiyou.logic.InnLogic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.TaskThread;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.io.PrintStream;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class GoodsDAO
 {
   public static final String SELECT_GOODS_LIST_BY_SITE_TYPE = "select A.id,A.name,A.price,A.level,A.pic,A.descr from xiyou_goods as A,xiyou_shop_goods as B where A.id =B.goods_id and B.site_id=? and A.type=? and B.shop_type=? and A.state=1 order by A.level";
   public static final String SELECT_GOODS_INFO = "select id,name,price,level,type,hs_price,add_hp,add_mp,add_hp_rate,add_mp_rate,state,weight,creation_date,descr,pic from xiyou_goods  where id =?";
   public static final String SELECT_BUY_ORDER_STAT_BY_SITE_GOODSID = "select price ,sum(count-cj_count) as s from xiyou_bourse_order_buy_goods where site_id=? and goods_id=? and state<2 group by price order by price desc limit 0,3 ";
   public static final String SELECT_SELL_ORDER_STAT_BY_SITE_GOODSID = "select price ,sum(count-cj_count) as s from xiyou_bourse_order_sell_goods where site_id=? and goods_id=? and state<2  group by price order by price  limit 0,3 ";
   public static final String SELECT_BUY_ORDER_BY_SITE_GOODSID_PRICE = "select id,user_id,site_id,goods_id,count,price,TO_DAYS(now())-TO_DAYS(creation_date) as day,state  from xiyou_bourse_order_buy_goods where site_id=? and goods_id=? and price=? order by count desc ";
   public static final String SELECT_SELL_ORDER_BY_SITE_GOODSID_PRICE = "select id,user_id,site_id,goods_id,count,price,TO_DAYS(now())-TO_DAYS(creation_date) as day,state  from xiyou_bourse_order_sell_goods where site_id=? and goods_id=? and price=? order by count desc ";
   public static final String SELECT_DIRECT_ORDER = "select id,user_id,site_id,goods_id,count,price,state,cj_count,shop_type from xiyou_bourse_order_sell_goods where state<2 and goods_id=? and site_id=? and price<? order by price";
   public static final String INSERT_DIRECT_BUY_ORDER = "insert into xiyou_bourse_order_buy_goods (user_id,site_id,goods_id,count,price,can_cancel,creation_date,state,cj_count,shop_type)values(?,?,?,?,?,0,now(),2,?,?) ";
   public static final String SELECT_NEW_DIRECT_BUY_ORDER = "select max(id) as m from xiyou_bourse_order_buy_goods where state=2 and user_id=?";
   public static final String INSERT_BUY_ORDER = "insert into xiyou_bourse_order_buy_goods (user_id,site_id,goods_id,count,price,can_cancel,creation_date,shop_type)values(?,?,?,?,?,?,now(),?) ";
   public static final String INSERT_SELL_ORDER = "insert into xiyou_bourse_order_sell_goods (user_id,site_id,goods_id,count,price,can_cancel,creation_date,shop_type)values(?,?,?,?,?,?,now(),?) ";
   public static final String SELECT_BUY_ORDER_BY_ID = "select A.id,A.user_id,A.site_id,A.goods_id,A.count,A.price,A.state,A.cj_count,TO_DAYS(now())-TO_DAYS(A.creation_date) as day ,A.creation_date,A.can_cancel,A.shop_type,B.name from xiyou_bourse_order_buy_goods  as A , xiyou_goods as B where A.goods_id=B.id and A.id=? ";
   public static final String SELECT_SELL_ORDER_BY_ID = "select A.id,A.user_id,A.site_id,A.goods_id,A.count,A.price,A.state,A.cj_count,TO_DAYS(now())-TO_DAYS(A.creation_date) as day ,A.creation_date,A.can_cancel,A.shop_type,B.name from xiyou_bourse_order_sell_goods as A , xiyou_goods as B where A.goods_id=B.id and A.id=? ";
   public static final String UPDATE_BUY_ORDER_STATE_BY_ID = "update xiyou_bourse_order_buy_goods set state=? where id=?";
   public static final String UPDATE_SELL_ORDER_STATE_BY_ID = "update xiyou_bourse_order_sell_goods set state=? where id=?";
   public static final String CHECK_CJ_BY_SITE = "SELECT A.id as b_id, A.user_id as b_user_id,A.site_id as b_site_id,A.goods_id as b_goods_id,A.count as b_count ,A.price as b_price ,A.cj_count as b_cj_count ,A.state as b_state,  B.id as s_id, B.user_id as s_user_id,B.site_id as s_site_id,B.goods_id as s_goods_id,B.count as s_count ,B.price as s_price ,B.cj_count as s_cj_count ,B.state as s_state  FROM `xiyou_bourse_order_buy_goods` as A , `xiyou_bourse_order_sell_goods`  as B  where A.site_id=B.site_id and A.site_id=? and A.goods_id=B.goods_id and A.price>=B.price and A.state<2 and B.state<2    order by B.user_id=1000 ,B.price,B.creation_date   limit 0,1; ";
   public static final String UPDATE_BUY_ORDER_STATE_CJ = "update xiyou_bourse_order_buy_goods set state=? ,cj_count=? where id=?";
   public static final String UPDATE_SELL_ORDER_STATE_CJ = "update xiyou_bourse_order_sell_goods set state=? ,cj_count=? where id=?";
   public static final String INSERT_CJ_LOG = "insert into xiyou_bourse_order_bargain_goods (buy_order_id,sell_order_id,goods_id,count,site_id,price,creation_date,sell_user,buy_user)values(?,?,?,?,?,?,now(),?,?)";
   public static final String SELECT_USER_ORDER_BUY = "select A.id,A.user_id,A.site_id,A.goods_id,A.count,A.price,A.state,A.cj_count,A.creation_date ,A.can_cancel,B.name,A.shop_type from xiyou_bourse_order_buy_goods as A ,xiyou_goods as B where A.goods_id=B.id and  A.user_id=? and A.site_id=? and A.shop_type=? order by A.creation_date desc ";
   public static final String SELECT_USER_ORDER_SELL = "select A.id,A.user_id,A.site_id,A.goods_id,A.count,A.price,A.state,A.cj_count,A.creation_date ,A.can_cancel,B.name,A.shop_type from xiyou_bourse_order_sell_goods as A ,xiyou_goods as B where A.goods_id=B.id and  A.user_id=? and A.site_id=? and A.shop_type=? and A.can_cancel>0 order by A.creation_date desc ";
   public static final String SELECT_HAS_FARM_ORDER = "select id from xiyou_bourse_order_sell_goods where user_id=? and site_id=? and shop_type=? and can_cancel=0 and state<2 limit 0,1";
   public static final String SELECT_FARM_ORDER_SELL_TJ = "select A.goods_id,sum(A.count) as count,sum(A.cj_count) as cj_count,B.name   from xiyou_bourse_order_sell_goods as A ,xiyou_goods as B  where A.goods_id=B.id and  A.user_id=? and A.site_id=? and A.shop_type=? and A.can_cancel=0  group by goods_id ";
   public static final String SELECT_FARM_ORDER_SELL_TJ_INFO = "select A.goods_id,sum(A.count) as count,sum(A.cj_count) as cj_count,B.name,A.price   from xiyou_bourse_order_sell_goods as A ,xiyou_goods as B  where A.goods_id=B.id and  A.user_id=? and A.site_id=? and A.goods_id=? and A.can_cancel=0";
   public static final String SELECT_CJ_BUY_ORDER_LIST = "select buy_order_id,sell_order_id,goods_id,count,creation_date,site_id,price,sell_user,buy_user from xiyou_bourse_order_bargain_goods where buy_order_id=? ";
   public static final String SELECT_CJ_SELL_ORDER_LIST = "select buy_order_id,sell_order_id,goods_id,count,creation_date,site_id,price,sell_user,buy_user from xiyou_bourse_order_bargain_goods where sell_order_id=? ";
   public static final String GET_USER_ALL_GOODS_WEIGHT = "SELECT sum(B.weight*(A.num +A.bd_num)) as s FROM `xiyou_user_goods` as A, `xiyou_goods` as B where A.goodsid=B.id and A.user_id=? and A.state=1 ";
   public static final String GET_USER_ALL_ARMING_WEIGHT = "SELECT sum(weight) as s FROM `xiyou_user_arming` where user_id=? and state=1 ";
   public static final String UPDATE_USER_WEIGHT = " update xiyou_user_role set weight=?  where id=?";
   public static final String SELECT_MY_GOODS_LIST_BY_TYPE = "select A.id,A.name,A.type,B.num,B.bd_num,A.att,A.present,A.level,A.pic,A.descr,A.add_hp,A.add_mp,A.add_hp_rate,A.add_mp_rate from xiyou_goods as A,xiyou_user_goods as B where A.id=B.goodsid and B.user_id=? and A.state=1 ";
   public static final String SELECT_MY_PHYSIC_LIST_BY_TYPE = "select A.id,A.name,A.type,B.num,A.att,A.present,A.level,A.add_hp,A.add_mp,A.add_hp_rate,A.add_mp_rate from xiyou_goods as A,xiyou_user_goods as B where A.id=B.goodsid and B.user_id=? and A.state=1 ";
   public static final String SELECT_MY_PHYSIC_LIST_BY_TYPE2 = "select A.id,A.name,A.type,B.num,B.bd_num,A.att,A.present,A.level,A.add_hp,A.add_mp,A.add_hp_rate,A.add_mp_rate from xiyou_goods as A,xiyou_user_goods as B where A.id=B.goodsid and B.user_id=? and A.state=1 ";
   public static final String SELECT_TREASURE_GOODS_LIST = "select * from xiyou_goods where type=7 order by id  ";
   private static String SELECT_MYGOODS = "select a.*,b.* from xiyou_user_goods as a,xiyou_goods as b where a.user_id = ? and a.goodsid = ? and a.goodsid = b.id";
 
   public static String INCREATE_USER_GOODS = "update xiyou_user_goods set num = num+? where user_id = ? and goodsid = ?";
   public static String DESCREATE_USER_GOODS = "update xiyou_user_goods set num = num-? where user_id = ? and goodsid = ? ";
   public static String DELETE_USER_GOODS = "delete from xiyou_user_goods where user_id = ? and goodsid = ? and (num+bd_num)<=?";
 
   public static String UPDATE_USER_GOODS_NUM_J = "update xiyou_user_goods set num = num-? where user_id = ? and goodsid = ? and  num>=?";
 
   private static String INSERT_USER_GOODS = "insert into xiyou_user_goods(user_id,typeid,goodsid,num,state)values(?,?,?,?,1)";
   public static final String SELECT_USER_SELL_GOODS_LIST = "select A.id,A.name,A.price,A.level,C.num from xiyou_goods as A,xiyou_shop_goods as B,xiyou_user_goods as C where A.type<>7 and A.id =B.goods_id and A.id=C.goodsid and   B.site_id=? and C.user_id=? and B.shop_type=? ";
   public static final String SELECT_ORDER_SELL_BY_GOODSID = "select user_id,(count-cj_count) as cun ,creation_date from xiyou_bourse_order_sell_goods where site_id=? and goods_id=? and price=? and state<2  ";
   public static final String SELECT_ORDER_BUY_BY_GOODSID = "select user_id,(count-cj_count) as cun ,creation_date from xiyou_bourse_order_buy_goods where site_id=? and goods_id=? and price=? and state<2  ";
   public static String SELECT_TODAY_USETIMES = "select todayuse from xiyou_player_exp_mul where role_id = ? and dayofyear(creation_date) = dayofyear(now())";
   public static String SELECT_USER_JYD = "select mul from xiyou_player_exp_mul where role_id = ? and (unix_timestamp()-unix_timestamp(creation_date)) < (maxhour*3600)";
   public static String SELECT_USER_JYD_HOUR = "select creation_date,maxhour from xiyou_player_exp_mul where role_id = ? and (unix_timestamp()-unix_timestamp(creation_date)) < (maxhour*3600)";
   public static String INSERT_JYD_LOGS = "insert into xiyou_player_exp_mul(role_id,mul,maxhour,usetimes,todayuse,creation_date)values(?,?,?,1,1,now())";
   public static String UPDATE_JYD_LOGS = "update xiyou_player_exp_mul set maxhour = ?,usetimes = usetimes + 1,todayuse = todayuse + 1,creation_date = now() where role_id = ?";
   public static String INCREATE_JYD_MAXHOUR = "update xiyou_player_exp_mul set maxhour = maxhour + ?,usetimes = usetimes + 1,todayuse = todayuse + 1 where role_id = ?";
   public static String CLEAR_JYD_TIMES_LOGS = "update xiyou_player_exp_mul set todayuse = 0,temple = 0,bless =0";
 
   public static String SELECT_CORTEGE_JYD = "select mul from xiyou_cortege_exp_mul where roleid = ? and (unix_timestamp()-unix_timestamp(creation_date)) < (maxhour*3600)";
   public static String SELECT_CORTEGE_JYD_HOUR = "select creation_date,maxhour from xiyou_cortege_exp_mul where roleid = ? and (unix_timestamp()-unix_timestamp(creation_date)) < (maxhour*3600)";
 
   public static String INSERT_CORTEGE_JYD_LOGS = "insert into xiyou_cortege_exp_mul(roleid,mul,maxhour,creation_date)values(?,?,?,now())";
   public static String UPDATE_CORTEGE_JYD_LOGS = "update xiyou_cortege_exp_mul set maxhour = ?,creation_date = now() where roleid = ?";
   public static String INCREATE_CORTEGE_JYD_MAXHOUR = "update xiyou_cortege_exp_mul set maxhour = maxhour + ? where roleid = ?";
 
   public static String SELECT_SITE_LEVEL = " select level from xiyou_site where id=?";
 
   private static String INSERT_GOODS_LOGS = "insert into xiyou_log_goods(user_id,goods_id,count,type,creation_date)values(?,?,?,?,now())";
 
   private static String INSERT_GOODS_ERR_LOGS = "insert into xiyou_log_goods_err(user_id,goods_id,count,user_count,creation_date)values(?,?,?,?,now())";
 
   private static String INSERT_GOLD_LOGS = "insert into xiyou_log_gold(user_id,gold,type,goods_id,count,surplus_gold,creation_date)values(?,?,?,?,?,?,now())";
   private static String INSERT_MONEY_LOGS = "insert into xiyou_log_money(user_id,money,type,goods_id,count,surplus_money,creation_date)values(?,?,?,?,?,?,now())";
 
   private static String INSERT_FJ_LOGS = "insert into xiyou_log_fj(user_id,c_id,type,creation_date)values(?,?,?,now())";
   private static String INSERT_ARMING_LOGS = "insert into xiyou_log_arming(user_id,arming_id,type,creation_date)values(?,?,?,now())";
 
   private static String SELECT_D11_USE_GOLD = "select sum(gold) as gold from xiyou_log_gold where user_id = ? and gold <0 and (type = 6 or type = 7 or type = 60 or type =25 or type = 78) and creation_date > ? and creation_date < ?";
   public static final String SELECT_ALL_SITE_ALL_GOODS = "select A.site_id ,A.goods_id,A.shop_type ,B.price,B.hs_price from xiyou_shop_goods as A,xiyou_goods as B where A.goods_id=B.id  and B.state=1 ";
   public static final String SELECT_SYS_ORDER = "select A.id as a_id,B.id as b_id, A.count as a_count,A.cj_count as a_cj_count,B.count as b_count,B.cj_count as b_cj_count,A.price as a_price ,B.price as b_price from xiyou_bourse_order_buy_goods as A,xiyou_bourse_order_sell_goods as B where A.user_id=B.user_id and A.user_id=? and A.site_id=B.site_id and A.site_id=? and A.goods_id=B.goods_id and A.goods_id=? and A.shop_type=B.shop_type and A.shop_type=? ";
   public static final String UPDATE_SYS_BUY_ORDER = "update xiyou_bourse_order_buy_goods set state=1 ,count=?,price=? where id=?";
   public static final String UPDATE_SYS_SELL_ORDER = "update xiyou_bourse_order_sell_goods set state=1 ,count=?,price=? where id=?";
   public static String SELECT_ROLE_BAG = "select bag_big_time,bag_time,lvxingzhe_bag_time from xiyou_player_bag where role_id = ? ";
 
   private static String INSERT_ROLE_BAG = "insert into xiyou_player_bag(role_id)values(?)";
   public static final String UPDATE_ROLE_BAG_BIG = "update xiyou_player_bag set bag_big_time=now() where role_id=?";
   public static final String UPDATE_ROLE_BAG = "update xiyou_player_bag set bag_time=now() where role_id=?";
   public static final String SELECT_HEADS_BY_ID = "select * from xiyou_heads where id=?";
   public static final String SELECT_HEADS_BY_SEX = "select id,sex,pic,descr from xiyou_heads where sex=?";
   public static final String SELECT_HEADS_BY_SEX_NEW = "select id,sex,pic,descr from xiyou_heads where sex=? and zz=?";
   public static final String UPDATE_HEAD = "update `xiyou_user_role` set header=? where id=?";
   private static String SELECT_TASK_LT_60MIN = "SELECT  day_scboy_index,(now()+0)- (task_last_time_60min+0)>6000 as c  from xiyou_manager_task ";
   private static String UPDATE_TASK_TIME_60MIN = "update xiyou_manager_task set task_last_time_60min=now() , day_scboy_index=day_scboy_index+1";
 
   private static String UPDATE_TASK_SCBOY_CLEAR = "update xiyou_manager_task set day_scboy_index=0";
 
   private static String SELECT_TASK_SCBOY_INDEX = "SELECT  day_scboy_index from xiyou_manager_task ";
 
   private static String UPDATE_CLEAR_SCBOY_LIST = "update xiyou_log_scboy set state=2 where TO_DAYS(now())-TO_DAYS(creation_date)>1 and state=0";
 
   private static String ADD_SCBOY_LIST = "insert into xiyou_log_scboy (user_id,creation_date,state)values(?,now(),0)";
   private static String SELECT_SCBOY_LIST = "SELECT  user_id from xiyou_log_scboy where state=0";
 
   private static String SELECT_HAS_YLLH = "SELECT  user_id from xiyou_log_yllh where user_id=?";
   private static String ADD_YLLH_LOG = "insert into xiyou_log_yllh (user_id,creation_date)values(?,now())";
   public static final String SELECT_CAN_BUY_GOODS = "SELECT * from xiyou_shop_goods as A ,xiyou_goods as B where A.goods_id=B.id and B.type<>7 and A.site_id=? and A.goods_id=? ";
   public static final String SELECT_USER_GOODS_BY_LEVEL_TYPE = "select b.id,b.name,b.type,a.num,b.att,b.present,b.level from xiyou_user_goods as a ,xiyou_goods as b where a.user_id = ? and  a.typeid =? and b.level = ? and a.goodsid = b.id";
   public static final String SELECR_USER_DAY_CURE_COUNT = "select count from xiyou_log_cure where user_id=? ";
   public static final String INSERT_USER_DAY_CURE_COUNT = "insert into xiyou_log_cure values(?,1) ";
   public static final String UPDATE_ADD_USER_DAY_CURE_COUNT = "update xiyou_log_cure set count=count+1 where user_id=?";
   public static final String DELETE_ALL_CURE_FOR_DAY = "delete from xiyou_log_cure";
   public static final String INSERT_GOODS_TEMPINFO = "INSERT INTO temp_goods VALUE(?,?,NOW())";
   public static final String DELETE_GOODS_TEMPINFO = "delete from temp_goods where roleid=? and goodsid=?";
   public static final String CLEAR_GOODS_TEMPINFO = "DELETE FROM temp_goods WHERE TIME < (CURRENT_TIMESTAMP() + INTERVAL -10 MINUTE)";
   private static final String INSERT_GOODS_ZY_LOG = "insert into xiyou_log_goods_zs(from_user,to_user,goods_id, count, managerid,creation_date)values( ?, ?, ?, ?, ?,now())";
 
   public static int getUserCureCount(int user)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count from xiyou_log_cure where user_id=? ");
       pstmt.setInt(1, user);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         rtn = rs.getInt("count");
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
     return rtn;
   }
 
   public static String getGoodsName(int goodsid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     String str = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_goods where id=?");
       pstmt.setInt(1, goodsid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         str = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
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
     return str;
   }
 
   public static void addUserCureCount(int user)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_log_cure set count=count+1 where user_id=?");
       pstmt.setInt(1, user);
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
 
   public static void createUserCureCount(int user)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_log_cure values(?,1) ");
       pstmt.setInt(1, user);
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
 
   public static void clearAllUserCureCount()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_log_cure");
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
 
   public static void deleteusergoods402()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_user_goods where goodsid=402");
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
 
   public static ArrayList<MyGoodsBean> getUserGoodsListByTypeLevel(int user, int type, int level) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select b.id,b.name,b.type,a.num,b.att,b.present,b.level from xiyou_user_goods as a ,xiyou_goods as b where a.user_id = ? and  a.typeid =? and b.level = ? and a.goodsid = b.id");
       pstmt.setInt(1, user);
       pstmt.setInt(2, type);
       pstmt.setInt(3, level);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         MyGoodsBean bean = new MyGoodsBean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setType(rs.getInt("type"));
         bean.setNum(rs.getInt("num"));
         bean.setAtt(rs.getInt("att"));
         bean.setPresent(rs.getInt("present"));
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
 
   public static String openBaoxiang(int user_id) {
     Goods_Bean gb = null;
     Arming_Bean ab = null;
     MyGoodsBean mgb = Goods_Logic.getMyGoods(user_id, 87);
     int randnum = 0;
     int goodsid = 0;
     int armingid = 0;
     int sliver = 0;
     int baoshi = 0;
 
     String str = "";
     if (mgb == null) {
       return "您没有微光宝盒可以打开了!";
     }
     MyGoodsBean mgb2 = Goods_Logic.getMyGoods(user_id, 79);
     if (mgb2 == null) {
       return "您没有微光之钥打开宝盒,请到【功能】项的【商城】购买!";
     }
     int wordflag = 0;
     randnum = new Random().nextInt(1000);
     if (randnum < 100) {
       goodsid = 79;
     }
     if ((randnum >= 100) && (randnum < 150)) {
       goodsid = 68;
     }
     if ((randnum >= 150) && (randnum < 200)) {
       goodsid = 82;
     }
     if ((randnum >= 200) && (randnum < 250)) {
       goodsid = 148;
     }
     if ((randnum >= 250) && (randnum < 300)) {
       goodsid = 149;
     }
     if ((randnum >= 300) && (randnum < 350)) {
       goodsid = 80;
     }
     if ((randnum >= 350) && (randnum < 450)) {
       goodsid = 157;
     }
     if ((randnum >= 450) && (randnum < 650)) {
       goodsid = getRandGoods(2, 2);
     }
     if ((randnum >= 650) && (randnum < 730)) {
       goodsid = getRandGoods(2, 3);
     }
     if ((randnum >= 730) && (randnum < 770)) {
       goodsid = getRandGoods(2, 4);
     }
     if ((randnum >= 770) && (randnum < 790)) {
       goodsid = getRandGoods(2, 5);
     }
     if ((randnum >= 790) && (randnum < 800)) {
       goodsid = getRandGoods(2, 6);
       wordflag = 1;
     }
     if ((randnum >= 800) && (randnum < 900)) {
       goodsid = 33;
     }
     if ((randnum >= 900) && (randnum < 950)) {
       goodsid = 34;
     }
     if ((randnum >= 950) && (randnum < 1000)) {
       goodsid = 349;
     }
 
     if (wordflag == 1) {
       gb = Goods_Logic.getGoodsInfo(goodsid);
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "打开微光宝盒,获得" + gb.getName() + "!");
     }
     if (goodsid > 0) {
       Goods_Logic.userAddGoods(user_id, goodsid, 1, 10);
       gb = Goods_Logic.getGoodsInfo(goodsid);
       if (gb == null) {
         String ss = openBaoxiang(user_id);
         return ss;
       }
       str = "恭喜您获得了一个" + gb.getName();
     }
     if (armingid > 0) {
       ab = ForgeLogic.getArmingDetail(armingid);
       ArmingShopDAO.create_Arming_For_User(ab, 1, user_id, 3);
       ArmingLogic.clearUserArmingsBuf(user_id, ab.getType());
       str = "恭喜您获得了一个" + ab.getName();
     }
 
     Goods_Logic.userAddGoods(user_id, 87, -1, 10);
     Goods_Logic.userAddGoods(user_id, 79, -1, 10);
 
     if (FunctionSettingLogic.isOpen(1)) {
       Goods_Logic.userAddGoods(user_id, 251, 1, 10);
       str = str + ",开宝有奖活动赠送您1积分，仙宠积分已经存入您的杂物中";
     }
     return str;
   }
 
   public static String openGaoBaoxiang(int user_id) {
     Goods_Bean gb = null;
     Arming_Bean ab = null;
     MyGoodsBean mgb = Goods_Logic.getMyGoods(user_id, 88);
     int randnum = 0;
     int goodsid = 0;
     int armingid = 0;
     int sliver = 0;
     int baoshi = 0;
     int wordflag = 0;
     String str = "";
     if (mgb == null) {
       return "您没有星光宝盒可以打开了!";
     }
     MyGoodsBean mgb2 = Goods_Logic.getMyGoods(user_id, 80);
     if (mgb2 == null) {
       return "您没有星光之钥打开宝盒,请到【菜单】项的【商城】购买!";
     }
     randnum = new Random().nextInt(1000);
     if (randnum < 100) {
       goodsid = 80;
     }
     if ((randnum >= 100) && (randnum < 150)) {
       goodsid = 82;
     }
     if ((randnum >= 150) && (randnum < 200)) {
       goodsid = 157;
     }
     if ((randnum >= 200) && (randnum < 250)) {
       goodsid = 158;
     }
     if ((randnum >= 250) && (randnum < 300)) {
       goodsid = 350;
     }
     if ((randnum >= 300) && (randnum < 400)) {
       goodsid = getRandGoods(2, 3);
     }
     if ((randnum >= 400) && (randnum < 550)) {
       goodsid = getRandGoods(2, 4);
     }
     if ((randnum >= 550) && (randnum < 630)) {
       goodsid = getRandGoods(2, 5);
     }
     if ((randnum >= 630) && (randnum < 670)) {
       wordflag = 1;
       goodsid = getRandGoods(2, 6);
     }
     if ((randnum >= 670) && (randnum < 690)) {
       wordflag = 1;
       goodsid = getRandGoods(2, 7);
     }
     if ((randnum >= 690) && (randnum < 700)) {
       wordflag = 1;
       goodsid = getRandGoods(2, 8);
     }
     if ((randnum >= 700) && (randnum < 800)) {
       goodsid = 34;
     }
     if ((randnum >= 800) && (randnum < 900)) {
       goodsid = 35;
     }
     if ((randnum >= 900) && (randnum < 950)) {
       randnum = new Random().nextInt(5);
       if (randnum == 0) {
         goodsid = 362;
       }
       if (randnum == 1) {
         goodsid = 363;
       }
       if (randnum == 2) {
         goodsid = 364;
       }
       if (randnum == 3) {
         goodsid = 365;
       }
       if (randnum == 4) {
         goodsid = 366;
       }
     }
     if ((randnum >= 950) && (randnum < 1000)) {
       goodsid = 78;
     }
     if (wordflag == 1) {
       gb = Goods_Logic.getGoodsInfo(goodsid);
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "打开星光宝盒,获得" + gb.getName() + "!");
     }
 
     if (goodsid > 0) {
       Goods_Logic.userAddGoods(user_id, goodsid, 1, 10);
       gb = Goods_Logic.getGoodsInfo(goodsid);
       str = "恭喜您获得了一个" + gb.getName();
     }
     if (armingid > 0) {
       ab = ForgeLogic.getArmingDetail(armingid);
       ArmingShopDAO.create_Arming_For_User(ab, 1, user_id, 3);
       ArmingLogic.clearUserArmingsBuf(user_id, ab.getType());
       str = "恭喜您获得了一个" + ab.getName();
     }
     Goods_Logic.userAddGoods(user_id, 88, -1, 10);
     Goods_Logic.userAddGoods(user_id, 80, -1, 10);
 
     if (FunctionSettingLogic.isOpen(1)) {
       Goods_Logic.userAddGoods(user_id, 251, 2, 10);
       str = str + ",开宝有奖活动赠送您2积分，仙宠积分已经存入您的杂物中";
     }
     return str;
   }
 
   public static String duihuanyumao(int user_id) {
     Goods_Bean gb = null;
     Arming_Bean ab = null;
     MyGoodsBean mgb1 = Goods_Logic.getMyGoods(user_id, 262);
     MyGoodsBean mgb2 = Goods_Logic.getMyGoods(user_id, 263);
 
     if (mgb1 == null) {
       return "您没有喜鹊羽毛可以兑换!";
     }
     if (mgb2 == null) {
       return "您没有仙女泪珠可以兑换!";
     }
     if (mgb1.getNum() < 10) {
       return "您还没有10个喜鹊羽毛,不能兑换道具!";
     }
     if (mgb2.getNum() < 10) {
       return "您还没有10个仙女泪珠,不能兑换道具!";
     }
     if (!check_duihuan_time(user_id)) {
       return "您在本次活动已经兑换过20次了,不能再兑换了哦!";
     }
 
     int randnum = 0;
     int goodsid = 0;
     int sliver = 0;
     int baoshi = 0;
     int wordflag = 0;
     String str = "";
 
     randnum = new Random().nextInt(1000);
     if (randnum < 300) {
       sliver = 2000;
       str = "恭喜您获得2000银两!";
       TempLogic.userAddMoney(user_id, 2000, 78, 1, 1);
     }
 
     if ((randnum >= 300) && (randnum < 400)) {
       sliver = 5000;
       str = "恭喜您获得5000银两!";
       TempLogic.userAddMoney(user_id, 5000, 78, 1, 1);
     }
 
     if ((randnum >= 400) && (randnum < 700)) {
       User.increateRoleExp(user_id, 10000);
       str = "恭喜您获得10000经验值!";
     }
     if ((randnum >= 700) && (randnum < 800)) {
       User.increateRoleExp(user_id, 20000);
       str = "恭喜您获得20000经验值!";
     }
     if ((randnum >= 800) && (randnum < 810)) {
       sliver = 50000;
       str = "恭喜您获得50000银两!";
       TempLogic.userAddMoney(user_id, 50000, 78, 1, 1);
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "在月老处兑换喜鹊羽毛和仙女眼泪,获得50000银两!");
     }
     if ((randnum >= 810) && (randnum < 820))
     {
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "在月老处兑换喜鹊羽毛和仙女眼泪,获得100000经验!");
       User.increateRoleExp(user_id, 100000);
       str = "恭喜您获得100000经验值!";
     }
     if ((randnum >= 820) && (randnum < 840)) {
       TempLogic.userAddGold(user_id, 5, 78, 1, 1);
       str = "恭喜您获得5金砖!";
     }
     if ((randnum >= 840) && (randnum < 860)) {
       goodsid = 147;
     }
     if ((randnum >= 860) && (randnum < 880)) {
       goodsid = 148;
     }
     if ((randnum >= 880) && (randnum < 890)) {
       goodsid = 149;
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "在月老处兑换喜鹊羽毛和仙女眼泪,获得特级仙宠金丹!");
     }
     if ((randnum >= 890) && (randnum < 900)) {
       goodsid = 135;
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "在月老处兑换喜鹊羽毛和仙女眼泪,获得5级灵珠!");
     }
     if ((randnum >= 900) && (randnum < 920)) {
       goodsid = 68;
     }
     if ((randnum >= 920) && (randnum < 925)) {
       goodsid = 69;
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "在月老处兑换喜鹊羽毛和仙女眼泪,获得收仙金葫!");
     }
     if ((randnum >= 925) && (randnum < 945)) {
       goodsid = 79;
     }
     if ((randnum >= 945) && (randnum < 955)) {
       goodsid = 80;
     }
     if ((randnum >= 955) && (randnum < 960)) {
       goodsid = 81;
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "在月老处兑换喜鹊羽毛和仙女眼泪,获得月光之钥!");
     }
     if ((randnum >= 960) && (randnum < 980)) {
       goodsid = 157;
     }
     if ((randnum >= 980) && (randnum < 985)) {
       goodsid = 158;
     }
     if ((randnum >= 985) && (randnum < 990)) {
       goodsid = 159;
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "在月老处兑换喜鹊羽毛和仙女眼泪,获得灵石宝锤!");
     }
     if ((randnum >= 990) && (randnum < 995)) {
       goodsid = 257;
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "在月老处兑换喜鹊羽毛和仙女眼泪,获得诛仙剑!");
     }
     if ((randnum >= 995) && (randnum < 1000)) {
       goodsid = 78;
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "在月老处兑换喜鹊羽毛和仙女眼泪,获得救命毫毛!");
     }
     if (goodsid > 0) {
       Goods_Logic.userAddGoods(user_id, goodsid, 1, 11);
       gb = Goods_Logic.getGoodsInfo(goodsid);
       str = "恭喜您获得了一个" + gb.getName();
     }
 
     Goods_Logic.userAddGoods(user_id, 262, -10, 11);
     Goods_Logic.userAddGoods(user_id, 263, -10, 11);
 
     return str;
   }
 
   public static String open_hongbao(int user_id) {
     Goods_Bean gb = null;
     Arming_Bean ab = null;
     MyGoodsBean mgb = Goods_Logic.getMyGoods(user_id, 280);
 
     if (mgb == null) {
       return "您没有红包可以打开了!";
     }
 
     int randnum = 0;
     int goodsid = 0;
     int sliver = 0;
     int baoshi = 0;
     int wordflag = 0;
     String str = "";
 
     randnum = new Random().nextInt(1000);
     if (randnum < 300) {
       sliver = 2000;
       str = "恭喜您获得2000银两!";
       TempLogic.userAddMoney(user_id, 2000, 78, 1, 1);
     }
 
     if ((randnum >= 300) && (randnum < 400)) {
       sliver = 5000;
       str = "恭喜您获得5000银两!";
       TempLogic.userAddMoney(user_id, 5000, 78, 1, 1);
     }
 
     if ((randnum >= 400) && (randnum < 700)) {
       User.increateRoleExp(user_id, 10000);
       str = "恭喜您获得10000经验值!";
     }
     if ((randnum >= 700) && (randnum < 800)) {
       User.increateRoleExp(user_id, 20000);
       str = "恭喜您获得20000经验值!";
     }
     if ((randnum >= 800) && (randnum < 810)) {
       sliver = 50000;
       str = "恭喜您获得50000银两!";
       TempLogic.userAddMoney(user_id, 50000, 78, 1, 1);
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "打开红包,获得50000银两!");
     }
     if ((randnum >= 810) && (randnum < 820))
     {
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "打开红包,获得100000经验!");
       User.increateRoleExp(user_id, 100000);
       str = "恭喜您获得100000经验值!";
     }
     if ((randnum >= 820) && (randnum < 840)) {
       if (SanGuoUtil.isTK()) {
         TempLogic.userAddGold(user_id, 50, 78, 1, 1);
         str = "恭喜您获得50金砖!";
       } else {
         TempLogic.userAddGold(user_id, 5, 78, 1, 1);
         str = "恭喜您获得5金砖!";
       }
     }
 
     if ((randnum >= 840) && (randnum < 860)) {
       goodsid = 147;
     }
     if ((randnum >= 860) && (randnum < 880)) {
       goodsid = 148;
     }
     if ((randnum >= 880) && (randnum < 890)) {
       goodsid = 149;
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "打开红包,获得特级仙宠金丹!");
     }
     if ((randnum >= 890) && (randnum < 900)) {
       goodsid = 135;
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "打开红包,获得5级灵珠!");
     }
     if ((randnum >= 900) && (randnum < 920)) {
       goodsid = 68;
     }
     if ((randnum >= 920) && (randnum < 925)) {
       goodsid = 69;
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "打开红包,获得收仙金葫!");
     }
     if ((randnum >= 925) && (randnum < 945)) {
       goodsid = 79;
     }
     if ((randnum >= 945) && (randnum < 955)) {
       goodsid = 80;
     }
     if ((randnum >= 955) && (randnum < 960)) {
       goodsid = 81;
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "打开红包,获得月光之钥!");
     }
     if ((randnum >= 960) && (randnum < 980)) {
       goodsid = 157;
     }
     if ((randnum >= 980) && (randnum < 985)) {
       goodsid = 158;
     }
     if ((randnum >= 985) && (randnum < 990)) {
       goodsid = 159;
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "打开红包,获得灵石宝锤!");
     }
     if ((randnum >= 990) && (randnum < 995)) {
       goodsid = 257;
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "打开红包,获得诛仙剑!");
     }
     if ((randnum >= 995) && (randnum < 1000)) {
       goodsid = 78;
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "打开红包,获得救命毫毛!");
     }
     if (goodsid > 0) {
       Goods_Logic.userAddGoods(user_id, goodsid, 1, 11);
       gb = Goods_Logic.getGoodsInfo(goodsid);
       str = "恭喜您获得了一个" + gb.getName();
     }
 
     Goods_Logic.userAddGoods(user_id, 280, -1, 11);
 
     return str;
   }
 
   public static String open_jiangquan(int user_id) {
     Goods_Bean gb = null;
     Arming_Bean ab = null;
     MyGoodsBean mgb = Goods_Logic.getMyGoods(user_id, 281);
 
     if (mgb == null) {
       return "您没有幸运奖券可以兑换了!";
     }
 
     int randnum = 0;
     int goodsid = 0;
     int sliver = 0;
     String str = "";
 
     randnum = new Random().nextInt(1000);
     if (randnum < 70) {
       sliver = 10000;
       str = "恭喜您获得10000银两!";
       TempLogic.userAddMoney(user_id, 10000, 78, 1, 1);
     }
 
     if ((randnum >= 70) && (randnum < 150)) {
       sliver = 50000;
       str = "恭喜您获得50000银两!";
       TempLogic.userAddMoney(user_id, 50000, 78, 1, 1);
     }
 
     if ((randnum >= 150) && (randnum < 300)) {
       sliver = 100000;
       str = "恭喜您获得100000银两!";
       TempLogic.userAddMoney(user_id, 100000, 78, 1, 1);
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "兑换幸运奖券,获得100000银两!");
     }
 
     if ((randnum >= 300) && (randnum < 370)) {
       User.increateRoleExp(user_id, 10000);
       str = "恭喜您获得10000经验值!";
     }
     if ((randnum >= 370) && (randnum < 450)) {
       User.increateRoleExp(user_id, 50000);
       str = "恭喜您获得50000经验值!";
     }
 
     if ((randnum >= 450) && (randnum < 600))
     {
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "兑换幸运奖券,获得100000经验!");
       User.increateRoleExp(user_id, 100000);
       str = "恭喜您获得100000经验值!";
     }
     if ((randnum >= 600) && (randnum < 800)) {
       if (SanGuoUtil.isTK()) {
         TempLogic.userAddGold(user_id, 200, 78, 1, 1);
         str = "恭喜您获得200金砖!";
       } else {
         TempLogic.userAddGold(user_id, 20, 78, 1, 1);
         str = "恭喜您获得20金砖!";
       }
     }
 
     if ((randnum >= 800) && (randnum < 900)) {
       if (SanGuoUtil.isTK()) {
         TempLogic.userAddGold(user_id, 500, 78, 1, 1);
         str = "恭喜您获得500金砖!";
 
         String user_name = RoleLogic.getRoleName(user_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "兑换幸运奖券,获得500金砖!");
       } else {
         TempLogic.userAddGold(user_id, 50, 78, 1, 1);
         str = "恭喜您获得50金砖!";
 
         String user_name = RoleLogic.getRoleName(user_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "兑换幸运奖券,获得50金砖!");
       }
     }
 
     if ((randnum >= 900) && (randnum < 950)) {
       if (SanGuoUtil.isTK()) {
         TempLogic.userAddGold(user_id, 1000, 78, 1, 1);
         str = "恭喜您获得1000金砖!";
 
         String user_name = RoleLogic.getRoleName(user_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "兑换幸运奖券,获得1000金砖!");
       } else {
         TempLogic.userAddGold(user_id, 100, 78, 1, 1);
         str = "恭喜您获得100金砖!";
 
         String user_name = RoleLogic.getRoleName(user_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "兑换幸运奖券,获得100金砖!");
       }
     }
 
     if ((randnum >= 950) && (randnum < 968)) {
       if (SanGuoUtil.isTK()) {
         TempLogic.userAddGold(user_id, 1500, 78, 1, 1);
         str = "恭喜您获得1500金砖!";
 
         String user_name = RoleLogic.getRoleName(user_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "兑换幸运奖券,获得1500金砖!");
       } else {
         TempLogic.userAddGold(user_id, 150, 78, 1, 1);
         str = "恭喜您获得150金砖!";
 
         String user_name = RoleLogic.getRoleName(user_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "兑换幸运奖券,获得150金砖!");
       }
     }
 
     if ((randnum >= 968) && (randnum < 980)) {
       if (SanGuoUtil.isTK()) {
         TempLogic.userAddGold(user_id, 2000, 78, 1, 1);
         str = "恭喜您获得2000金砖!";
 
         String user_name = RoleLogic.getRoleName(user_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "兑换幸运奖券,获得2000金砖!");
       } else {
         TempLogic.userAddGold(user_id, 200, 78, 1, 1);
         str = "恭喜您获得200金砖!";
 
         String user_name = RoleLogic.getRoleName(user_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "兑换幸运奖券,获得200金砖!");
       }
     }
 
     if ((randnum >= 980) && (randnum < 992)) {
       if (SanGuoUtil.isTK()) {
         TempLogic.userAddGold(user_id, 3000, 78, 1, 1);
         str = "恭喜您获得3000金砖!";
 
         String user_name = RoleLogic.getRoleName(user_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "兑换幸运奖券,获得3000金砖!");
       } else {
         TempLogic.userAddGold(user_id, 300, 78, 1, 1);
         str = "恭喜您获得300金砖!";
 
         String user_name = RoleLogic.getRoleName(user_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "兑换幸运奖券,获得300金砖!");
       }
     }
 
     if ((randnum >= 992) && (randnum < 998)) {
       if (SanGuoUtil.isTK()) {
         TempLogic.userAddGold(user_id, 5000, 78, 1, 1);
         str = "恭喜您获得5000金砖!";
 
         String user_name = RoleLogic.getRoleName(user_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "兑换幸运奖券,获得5000金砖!");
       } else {
         TempLogic.userAddGold(user_id, 500, 78, 1, 1);
         str = "恭喜您获得500金砖!";
 
         String user_name = RoleLogic.getRoleName(user_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "兑换幸运奖券,获得500金砖!");
       }
     }
 
     if ((randnum >= 998) && (randnum < 1000)) {
       if (SanGuoUtil.isTK()) {
         TempLogic.userAddGold(user_id, 10000, 78, 1, 1);
         str = "恭喜您获得10000金砖!";
 
         String user_name = RoleLogic.getRoleName(user_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "兑换幸运奖券,获得10000金砖!");
       } else {
         TempLogic.userAddGold(user_id, 1000, 78, 1, 1);
         str = "恭喜您获得1000金砖!";
 
         String user_name = RoleLogic.getRoleName(user_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "兑换幸运奖券,获得1000金砖!");
       }
 
     }
 
     Goods_Logic.userAddGoods(user_id, 281, -1, 11);
 
     return str;
   }
 
   public static String openTeBaoxiang(int user_id) {
     Goods_Bean gb = null;
     Arming_Bean ab = null;
     MyGoodsBean mgb = Goods_Logic.getMyGoods(user_id, 89);
     int randnum = 0;
     int goodsid = 0;
     int armingid = 0;
     int sliver = 0;
     int baoshi = 0;
     int wordflag = 0;
     String str = "";
     if (mgb == null) {
       return "您没有月光宝盒可以打开了!";
     }
     MyGoodsBean mgb2 = Goods_Logic.getMyGoods(user_id, 81);
     if (mgb2 == null) {
       return "您没有月光之钥打开宝盒,请到【菜单】项的【商城】购买!";
     }
     randnum = new Random().nextInt(1000);
     if (randnum < 50) {
       goodsid = 89;
     }
     if ((randnum >= 50) && (randnum < 100)) {
       goodsid = 69;
     }
     if ((randnum >= 100) && (randnum < 150)) {
       goodsid = 159;
     }
     if ((randnum >= 150) && (randnum < 200)) {
       goodsid = 350;
     }
     if ((randnum >= 200) && (randnum < 350)) {
       randnum = new Random().nextInt(4);
       if (randnum == 0) {
         goodsid = 242;
       }
       if (randnum == 1) {
         goodsid = 243;
       }
       if (randnum == 2) {
         goodsid = 244;
       }
       if (randnum == 3) {
         goodsid = 245;
       }
     }
     if ((randnum >= 350) && (randnum < 400)) {
       goodsid = 257;
     }
     if ((randnum >= 400) && (randnum < 500)) {
       goodsid = getRandGoods(2, 5);
     }
     if ((randnum >= 500) && (randnum < 600)) {
       goodsid = getRandGoods(2, 6);
     }
     if ((randnum >= 600) && (randnum < 650)) {
       goodsid = getRandGoods(2, 7);
     }
     if ((randnum >= 650) && (randnum < 680)) {
       wordflag = 1;
       goodsid = getRandGoods(2, 8);
     }
     if ((randnum >= 680) && (randnum < 690)) {
       wordflag = 1;
       goodsid = getRandGoods(2, 9);
     }
     if ((randnum >= 690) && (randnum < 700)) {
       wordflag = 1;
       goodsid = getRandGoods(2, 10);
     }
     if ((randnum >= 700) && (randnum < 750)) {
       goodsid = 36;
     }
     if ((randnum >= 750) && (randnum < 800)) {
       goodsid = 37;
     }
     if ((randnum >= 800) && (randnum < 900)) {
       randnum = new Random().nextInt(5);
       if (randnum == 0) {
         goodsid = 362;
       }
       if (randnum == 1) {
         goodsid = 363;
       }
       if (randnum == 2) {
         goodsid = 364;
       }
       if (randnum == 3) {
         goodsid = 365;
       }
       if (randnum == 4) {
         goodsid = 366;
       }
     }
     if ((randnum >= 900) && (randnum < 1000)) {
       goodsid = 78;
     }
     if (wordflag == 1) {
       gb = Goods_Logic.getGoodsInfo(goodsid);
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "打开月光宝盒,获得" + gb.getName() + "!");
     }
     if (goodsid > 0) {
       Goods_Logic.userAddGoods(user_id, goodsid, 1, 10);
       gb = Goods_Logic.getGoodsInfo(goodsid);
       str = "恭喜您获得了一个" + gb.getName();
     }
     if (armingid > 0) {
       ab = ForgeLogic.getArmingDetail(armingid);
       ArmingShopDAO.create_Arming_For_User(ab, 1, user_id, 3);
       ArmingLogic.clearUserArmingsBuf(user_id, ab.getType());
       str = "恭喜您获得了一个" + ab.getName();
     }
     Goods_Logic.userAddGoods(user_id, 89, -1, 10);
     Goods_Logic.userAddGoods(user_id, 81, -1, 10);
 
     if (FunctionSettingLogic.isOpen(1)) {
       Goods_Logic.userAddGoods(user_id, 251, 5, 10);
       str = str + ",开宝有奖活动赠送您5积分，仙宠积分已经存入您的杂物中";
     }
     return str;
   }
 
   public static String openXingFuShuiDi(int user_id) {
     Goods_Bean gb = null;
     Arming_Bean ab = null;
 
     MyGoodsBean mgb_st = Goods_Logic.getMyGoods(user_id, 246);
     if ((mgb_st == null) || (mgb_st.getNum() < 1))
     {
       return "您还没有泼水节水桶,请去新手村找泼水节使者领取!";
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(user_id, 247);
     int randnum = 0;
     int goodsid = 0;
     int armingid = 0;
     int sliver = 0;
     int gold = 0;
 
     int baoshi = 0;
     int wordflag = 0;
     String str = "";
     if (mgb == null) {
       return "您还没有幸福水滴,无法兑换礼品!";
     }
     if (mgb.getNum() < 10) {
       return "您还没有搜集到10个幸福水滴,无法兑换礼品了!";
     }
     if (getPoShuiXingFuTime(user_id) > 9) {
       return "您今天已经兑换过10次幸福水滴了,请明天再来吧!";
     }
     randnum = new Random().nextInt(1000);
     if (randnum < 150) {
       goodsid = 123;
     }
     if ((randnum >= 150) && (randnum < 400)) {
       goodsid = 124;
     }
     if ((randnum >= 400) && (randnum < 500)) {
       goodsid = 154;
     }
     if ((randnum >= 500) && (randnum < 550)) {
       goodsid = 155;
     }
     if ((randnum >= 550) && (randnum < 580)) {
       goodsid = 156;
     }
 
     if ((randnum >= 580) && (randnum < 680)) {
       goodsid = 157;
     }
     if ((randnum >= 680) && (randnum < 730)) {
       goodsid = 158;
     }
     if ((randnum >= 730) && (randnum < 750)) {
       goodsid = 159;
     }
     if ((randnum >= 750) && (randnum < 900)) {
       gold = 1;
     }
     if ((randnum >= 900) && (randnum < 970)) {
       gold = 2;
     }
     if ((randnum >= 970) && (randnum < 1000)) {
       wordflag = 1;
       gold = 5;
     }
     if (wordflag == 1) {
       gb = Goods_Logic.getGoodsInfo(goodsid);
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "在泼水节活动中兑换幸福水滴,获得5个金砖!");
     }
     if (goodsid > 0) {
       Goods_Logic.userAddGoods(user_id, goodsid, 1, 11);
       gb = Goods_Logic.getGoodsInfo(goodsid);
       str = "恭喜您获得了一个" + gb.getName();
     }
     if (gold > 0) {
       TempLogic.userAddGold(user_id, gold, 100, 1, 1);
       str = "恭喜您得到" + gold + "金砖";
     }
 
     Goods_Logic.userAddGoods(user_id, 247, -10, 11);
     return str;
   }
 
   public static String openCaiFuShuiDi(int user_id) {
     Goods_Bean gb = null;
     Arming_Bean ab = null;
 
     MyGoodsBean mgb_st = Goods_Logic.getMyGoods(user_id, 246);
     if ((mgb_st == null) || (mgb_st.getNum() < 1))
     {
       return "您还没有泼水节水桶,请去新手村找泼水节使者领取!";
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(user_id, 248);
     int randnum = 0;
     int goodsid = 0;
     int armingid = 0;
     int sliver = 0;
     int gold = 0;
 
     int baoshi = 0;
     int wordflag = 0;
     String str = "";
     if (mgb == null) {
       return "您还没有财富水滴,无法兑换礼品!";
     }
     if (mgb.getNum() < 10) {
       return "您还没有搜集到10个财富水滴,无法兑换礼品了!";
     }
     if (getPoShuiCaiFuTime(user_id) > 9) {
       return "您今天已经兑换过10次财富水滴了,请明天再来吧!";
     }
     randnum = new Random().nextInt(1000);
     if (randnum < 250) {
       goodsid = 87;
     }
     if ((randnum >= 250) && (randnum < 400)) {
       goodsid = 79;
     }
     if ((randnum >= 400) && (randnum < 500)) {
       goodsid = 154;
     }
     if ((randnum >= 500) && (randnum < 550)) {
       goodsid = 155;
     }
     if ((randnum >= 550) && (randnum < 580)) {
       goodsid = 156;
     }
 
     if ((randnum >= 580) && (randnum < 680)) {
       goodsid = 157;
     }
     if ((randnum >= 680) && (randnum < 730)) {
       goodsid = 158;
     }
     if ((randnum >= 730) && (randnum < 750)) {
       goodsid = 159;
     }
     if ((randnum >= 750) && (randnum < 900)) {
       wordflag = 1;
       gold = 5;
     }
     if ((randnum >= 900) && (randnum < 970)) {
       wordflag = 1;
       gold = 8;
     }
     if ((randnum >= 970) && (randnum < 1000)) {
       wordflag = 1;
       gold = 20;
     }
     if (wordflag == 1) {
       gb = Goods_Logic.getGoodsInfo(goodsid);
 
       String user_name = RoleLogic.getRoleName(user_id);
       ChatLogic.sendWordChat("恭喜" + user_name + "在泼水节活动中兑换财富水滴,获得" + gold + "个金砖!");
     }
     if (goodsid > 0) {
       Goods_Logic.userAddGoods(user_id, goodsid, 1, 11);
       gb = Goods_Logic.getGoodsInfo(goodsid);
       str = "恭喜您获得了一个" + gb.getName();
     }
     if (gold > 0) {
       TempLogic.userAddGold(user_id, gold, 100, 1, 1);
       str = "恭喜您得到" + gold + "金砖";
     }
 
     Goods_Logic.userAddGoods(user_id, 248, -10, 11);
     return str;
   }
 
   public static String openkangnaixin(int user_id) {
     Goods_Bean gb = null;
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(user_id, 327);
     int day = 0;
     if (TaskThread.now_date != null)
     {
       day = SanGuoUtil.DAY_OF_MONTH;
     }
 
     int goodsid = 328;
     String str = "";
     if (mgb == null) {
       return "您还没有康乃馨,无法兑换温馨礼品!";
     }
     if (mgb.getNum() < 10) {
       return "您还没有搜集到10支康乃馨,无法兑换温馨礼品!";
     }
     if (getkangnaixinTime(user_id, 1, day) > 2) {
       return "您今天已经兑换过3次温馨礼品了,可兑换次数已经用完,请明天再来吧!";
     }
     int rtn = Goods_Logic.userAddGoods(user_id, 327, -10, 11);
     if (rtn > 0) {
       Goods_Logic.userAddGoods(user_id, goodsid, 1, 11);
       gb = Goods_Logic.getGoodsInfo(goodsid);
       str = "恭喜您获得了一个" + gb.getName();
     }
     return str;
   }
   public static int getRandGoods(int type, int level) {
     int goodsid = 0;
     int randnum = 0;
     if (type == 1) {
       if (level == 1) {
         randnum = new Random().nextInt(2);
         if (randnum == 0)
           goodsid = 1;
         else {
           goodsid = 17;
         }
       }
       if (level == 2) {
         randnum = new Random().nextInt(2);
         if (randnum == 0)
           goodsid = 2;
         else {
           goodsid = 18;
         }
       }
       if (level == 3) {
         randnum = new Random().nextInt(2);
         if (randnum == 0)
           goodsid = 3;
         else {
           goodsid = 19;
         }
       }
       if (level == 4) {
         randnum = new Random().nextInt(2);
         if (randnum == 0)
           goodsid = 4;
         else {
           goodsid = 20;
         }
       }
       if (level == 5) {
         randnum = new Random().nextInt(2);
         if (randnum == 0)
           goodsid = 5;
         else {
           goodsid = 21;
         }
       }
       if (level == 6) {
         randnum = new Random().nextInt(2);
         if (randnum == 0)
           goodsid = 6;
         else {
           goodsid = 22;
         }
       }
       if (level == 7) {
         randnum = new Random().nextInt(2);
         if (randnum == 0)
           goodsid = 7;
         else {
           goodsid = 23;
         }
       }
       if (level == 8) {
         randnum = new Random().nextInt(2);
         if (randnum == 0)
           goodsid = 8;
         else {
           goodsid = 24;
         }
       }
       if (level == 9) {
         randnum = new Random().nextInt(2);
         if (randnum == 0)
           goodsid = 9;
         else {
           goodsid = 25;
         }
       }
       if (level == 10) {
         randnum = new Random().nextInt(2);
         if (randnum == 0)
           goodsid = 10;
         else {
           goodsid = 26;
         }
       }
       if (level == 11) {
         randnum = new Random().nextInt(2);
         if (randnum == 0)
           goodsid = 11;
         else {
           goodsid = 27;
         }
       }
       if (level == 12) {
         randnum = new Random().nextInt(2);
         if (randnum == 0)
           goodsid = 12;
         else {
           goodsid = 28;
         }
       }
       if (level == 13) {
         randnum = new Random().nextInt(2);
         if (randnum == 0)
           goodsid = 13;
         else {
           goodsid = 29;
         }
       }
     }
     if (type == 2) {
       if (level == 1) {
         randnum = new Random().nextInt(3);
         if (randnum == 0) {
           goodsid = 38;
         }
         if (randnum == 1) {
           goodsid = 48;
         }
         if (randnum == 2) {
           goodsid = 58;
         }
       }
       if (level == 2) {
         randnum = new Random().nextInt(3);
         if (randnum == 0) {
           goodsid = 39;
         }
         if (randnum == 1) {
           goodsid = 49;
         }
         if (randnum == 2) {
           goodsid = 59;
         }
       }
       if (level == 3) {
         randnum = new Random().nextInt(3);
         if (randnum == 0) {
           goodsid = 40;
         }
         if (randnum == 1) {
           goodsid = 50;
         }
         if (randnum == 2) {
           goodsid = 60;
         }
       }
       if (level == 4) {
         randnum = new Random().nextInt(3);
         if (randnum == 0) {
           goodsid = 41;
         }
         if (randnum == 1) {
           goodsid = 51;
         }
         if (randnum == 2) {
           goodsid = 61;
         }
       }
       if (level == 5) {
         randnum = new Random().nextInt(3);
         if (randnum == 0) {
           goodsid = 42;
         }
         if (randnum == 1) {
           goodsid = 52;
         }
         if (randnum == 2) {
           goodsid = 62;
         }
       }
       if (level == 6) {
         randnum = new Random().nextInt(3);
         if (randnum == 0) {
           goodsid = 43;
         }
         if (randnum == 1) {
           goodsid = 53;
         }
         if (randnum == 2) {
           goodsid = 63;
         }
       }
       if (level == 7) {
         randnum = new Random().nextInt(3);
         if (randnum == 0) {
           goodsid = 44;
         }
         if (randnum == 1) {
           goodsid = 54;
         }
         if (randnum == 2) {
           goodsid = 64;
         }
       }
       if (level == 8) {
         randnum = new Random().nextInt(3);
         if (randnum == 0) {
           goodsid = 45;
         }
         if (randnum == 1) {
           goodsid = 55;
         }
         if (randnum == 2) {
           goodsid = 65;
         }
       }
       if (level == 9) {
         randnum = new Random().nextInt(3);
         if (randnum == 0) {
           goodsid = 46;
         }
         if (randnum == 1) {
           goodsid = 56;
         }
         if (randnum == 2) {
           goodsid = 66;
         }
       }
       if (level == 10) {
         randnum = new Random().nextInt(3);
         if (randnum == 0) {
           goodsid = 47;
         }
         if (randnum == 1) {
           goodsid = 57;
         }
         if (randnum == 2) {
           goodsid = 67;
         }
       }
     }
 
     if (type == 3) {
       if (level == 1) {
         randnum = new Random().nextInt(17);
         if (randnum == 0) {
           goodsid = 132;
         }
         if (randnum == 1) {
           goodsid = 142;
         }
         if (randnum == 2) {
           goodsid = 152;
         }
         if (randnum == 3) {
           goodsid = 162;
         }
         if (randnum == 4) {
           goodsid = 2;
         }
         if (randnum == 5) {
           goodsid = 3;
         }
         if (randnum == 6) {
           goodsid = 4;
         }
         if (randnum == 7) {
           goodsid = 5;
         }
         if (randnum == 8) {
           goodsid = 6;
         }
         if (randnum == 9) {
           goodsid = 82;
         }
         if (randnum == 10) {
           goodsid = 92;
         }
         if (randnum == 11) {
           goodsid = 102;
         }
         if (randnum == 12) {
           goodsid = 112;
         }
         if (randnum == 13) {
           goodsid = 122;
         }
         if (randnum == 14) {
           goodsid = 72;
         }
         if (randnum == 15) {
           goodsid = 62;
         }
         if (randnum == 16) {
           goodsid = 52;
         }
       }
       if (level == 2) {
         randnum = new Random().nextInt(17);
         if (randnum == 0) {
           goodsid = 133;
         }
         if (randnum == 1) {
           goodsid = 143;
         }
         if (randnum == 2) {
           goodsid = 153;
         }
         if (randnum == 3) {
           goodsid = 163;
         }
         if (randnum == 4) {
           goodsid = 7;
         }
         if (randnum == 5) {
           goodsid = 16;
         }
         if (randnum == 6) {
           goodsid = 25;
         }
         if (randnum == 7) {
           goodsid = 34;
         }
         if (randnum == 8) {
           goodsid = 43;
         }
         if (randnum == 9) {
           goodsid = 83;
         }
         if (randnum == 10) {
           goodsid = 93;
         }
         if (randnum == 11) {
           goodsid = 103;
         }
         if (randnum == 12) {
           goodsid = 113;
         }
         if (randnum == 13) {
           goodsid = 123;
         }
         if (randnum == 14) {
           goodsid = 73;
         }
         if (randnum == 15) {
           goodsid = 63;
         }
         if (randnum == 16) {
           goodsid = 53;
         }
       }
       if (level == 3) {
         randnum = new Random().nextInt(17);
         if (randnum == 0) {
           goodsid = 134;
         }
         if (randnum == 1) {
           goodsid = 144;
         }
         if (randnum == 2) {
           goodsid = 154;
         }
         if (randnum == 3) {
           goodsid = 164;
         }
         if (randnum == 4) {
           goodsid = 8;
         }
         if (randnum == 5) {
           goodsid = 17;
         }
         if (randnum == 6) {
           goodsid = 26;
         }
         if (randnum == 7) {
           goodsid = 35;
         }
         if (randnum == 8) {
           goodsid = 44;
         }
         if (randnum == 9) {
           goodsid = 84;
         }
         if (randnum == 10) {
           goodsid = 94;
         }
         if (randnum == 11) {
           goodsid = 104;
         }
         if (randnum == 12) {
           goodsid = 114;
         }
         if (randnum == 13) {
           goodsid = 124;
         }
         if (randnum == 14) {
           goodsid = 74;
         }
         if (randnum == 15) {
           goodsid = 64;
         }
         if (randnum == 16) {
           goodsid = 54;
         }
       }
       if (level == 4) {
         randnum = new Random().nextInt(17);
         if (randnum == 0) {
           goodsid = 135;
         }
         if (randnum == 1) {
           goodsid = 145;
         }
         if (randnum == 2) {
           goodsid = 155;
         }
         if (randnum == 3) {
           goodsid = 165;
         }
         if (randnum == 4) {
           goodsid = 9;
         }
         if (randnum == 5) {
           goodsid = 18;
         }
         if (randnum == 6) {
           goodsid = 27;
         }
         if (randnum == 7) {
           goodsid = 36;
         }
         if (randnum == 8) {
           goodsid = 45;
         }
         if (randnum == 9) {
           goodsid = 85;
         }
         if (randnum == 10) {
           goodsid = 95;
         }
         if (randnum == 11) {
           goodsid = 105;
         }
         if (randnum == 12) {
           goodsid = 115;
         }
         if (randnum == 13) {
           goodsid = 125;
         }
         if (randnum == 14) {
           goodsid = 75;
         }
         if (randnum == 15) {
           goodsid = 65;
         }
         if (randnum == 16) {
           goodsid = 55;
         }
       }
       if (level == 5) {
         randnum = new Random().nextInt(17);
         if (randnum == 0) {
           goodsid = 136;
         }
         if (randnum == 1) {
           goodsid = 146;
         }
         if (randnum == 2) {
           goodsid = 156;
         }
         if (randnum == 3) {
           goodsid = 166;
         }
         if (randnum == 4) {
           goodsid = 10;
         }
         if (randnum == 5) {
           goodsid = 19;
         }
         if (randnum == 6) {
           goodsid = 28;
         }
         if (randnum == 7) {
           goodsid = 37;
         }
         if (randnum == 8) {
           goodsid = 46;
         }
         if (randnum == 9) {
           goodsid = 86;
         }
         if (randnum == 10) {
           goodsid = 96;
         }
         if (randnum == 11) {
           goodsid = 106;
         }
         if (randnum == 12) {
           goodsid = 116;
         }
         if (randnum == 13) {
           goodsid = 126;
         }
         if (randnum == 14) {
           goodsid = 76;
         }
         if (randnum == 15) {
           goodsid = 66;
         }
         if (randnum == 16) {
           goodsid = 56;
         }
       }
 
     }
 
     if (type == 5) {
       randnum = new Random().nextInt(4);
       if (randnum == 0) {
         goodsid = 242;
       }
       if (randnum == 1) {
         goodsid = 243;
       }
       if (randnum == 2) {
         goodsid = 244;
       }
       if (randnum == 3) {
         goodsid = 245;
       }
     }
     return goodsid;
   }
 
   public static DropBean getSiteDrop(int site_id, int user_id, String sid, int npcid, int sitelvl)
   {
     DropBean db = new DropBean();
     db.setDescr("");
     db.setMoney(0);
 
     Goods_Bean gb = null;
     Arming_Bean ab = null;
 
     int level = 1;
     int randnum = 0;
     int goodsid = 0;
     int armingid = 0;
     try
     {
       int userlvl = User.getLvl(sid);
 
       if ((userlvl >= sitelvl + 15) && (!HDUtil.isActivitysNpc(npcid))) {
         return db;
       }
       randnum = new Random().nextInt(1000);
 
       if (sitelvl <= 10) {
         if (randnum < 300) {
           goodsid = getRandGoods(1, 1);
         }
         if ((randnum >= 300) && (randnum < 400)) {
           goodsid = getRandGoods(1, 2);
         }
         if ((randnum >= 400) && (randnum < 410)) {
           goodsid = 123;
         }
         if ((randnum >= 410) && (randnum < 415)) {
           goodsid = getRandGoods(2, 1);
         }
 
         if ((randnum >= 415) && (randnum < 417)) {
           armingid = getRandGoods(3, 1);
         }
         if ((randnum >= 417) && (randnum < 419)) {
           goodsid = 87;
         }
         if ((randnum >= 500) && (randnum < 510)) {
           goodsid = 302;
         }
       }
       else if ((sitelvl > 10) && (sitelvl <= 20)) {
         if (randnum < 200) {
           goodsid = getRandGoods(1, 1);
         }
         if ((randnum >= 200) && (randnum < 300)) {
           goodsid = getRandGoods(1, 2);
         }
         if ((randnum >= 300) && (randnum < 400)) {
           goodsid = getRandGoods(1, 3);
         }
         if ((randnum >= 400) && (randnum < 410)) {
           goodsid = 123;
         }
         if ((randnum >= 410) && (randnum < 415)) {
           goodsid = getRandGoods(2, 1);
         }
 
         if ((randnum >= 415) && (randnum < 417)) {
           armingid = getRandGoods(3, 1);
         }
         if ((randnum >= 417) && (randnum < 422)) {
           goodsid = 87;
         }
         if ((randnum >= 500) && (randnum < 510)) {
           goodsid = 302;
         }
       }
       else if ((sitelvl > 20) && (sitelvl <= 25)) {
         if (randnum < 100) {
           goodsid = getRandGoods(1, 2);
         }
         if ((randnum >= 100) && (randnum < 300)) {
           goodsid = getRandGoods(1, 3);
         }
         if ((randnum >= 300) && (randnum < 400)) {
           goodsid = getRandGoods(1, 4);
         }
         if ((randnum >= 400) && (randnum < 410)) {
           goodsid = 123;
         }
         if ((randnum >= 410) && (randnum < 420)) {
           goodsid = getRandGoods(2, 1);
         }
 
         if ((randnum >= 420) && (randnum < 421)) {
           armingid = getRandGoods(3, 1);
         }
         if ((randnum >= 421) && (randnum < 422)) {
           armingid = getRandGoods(3, 2);
         }
 
         if ((randnum >= 422) && (randnum < 427)) {
           goodsid = 87;
         }
         if ((randnum >= 500) && (randnum < 520))
           goodsid = 302;
       }
       else if ((sitelvl > 25) && (sitelvl <= 30)) {
         if (randnum < 100) {
           goodsid = getRandGoods(1, 2);
         }
         if ((randnum >= 100) && (randnum < 300)) {
           goodsid = getRandGoods(1, 3);
         }
         if ((randnum >= 300) && (randnum < 400)) {
           goodsid = getRandGoods(1, 4);
         }
         if ((randnum >= 400) && (randnum < 410)) {
           goodsid = 123;
         }
         if ((randnum >= 410) && (randnum < 420)) {
           goodsid = getRandGoods(2, 1);
         }
 
         if ((randnum >= 420) && (randnum < 421)) {
           armingid = getRandGoods(3, 1);
         }
         if ((randnum >= 421) && (randnum < 422)) {
           armingid = getRandGoods(3, 2);
         }
 
         if ((randnum >= 422) && (randnum < 427)) {
           goodsid = 87;
         }
 
         if ((randnum >= 427) && (randnum < 429)) {
           goodsid = 88;
         }
         if ((randnum >= 500) && (randnum < 520)) {
           goodsid = 302;
         }
 
       }
       else if ((sitelvl > 30) && (sitelvl <= 40)) {
         if (randnum < 100) {
           goodsid = getRandGoods(1, 4);
         }
         if ((randnum >= 100) && (randnum < 200)) {
           goodsid = getRandGoods(1, 5);
         }
         if ((randnum >= 200) && (randnum < 300)) {
           goodsid = getRandGoods(1, 6);
         }
         if ((randnum >= 400) && (randnum < 410)) {
           goodsid = 123;
         }
         if ((randnum >= 410) && (randnum < 420)) {
           goodsid = getRandGoods(2, 1);
         }
 
         if ((randnum >= 420) && (randnum < 421)) {
           armingid = getRandGoods(3, 1);
         }
         if ((randnum >= 421) && (randnum < 422)) {
           armingid = getRandGoods(3, 2);
         }
 
         if ((randnum >= 422) && (randnum < 427)) {
           goodsid = 87;
         }
 
         if ((randnum >= 427) && (randnum < 429)) {
           goodsid = 88;
         }
         if ((randnum >= 500) && (randnum < 512)) {
           goodsid = 302;
         }
         if ((randnum >= 512) && (randnum < 520)) {
           goodsid = 303;
         }
 
       }
       else if ((sitelvl > 40) && (sitelvl <= 50)) {
         if (randnum < 100) {
           goodsid = getRandGoods(1, 4);
         }
         if ((randnum >= 100) && (randnum < 200)) {
           goodsid = getRandGoods(1, 5);
         }
         if ((randnum >= 200) && (randnum < 300)) {
           goodsid = getRandGoods(1, 6);
         }
         if ((randnum >= 400) && (randnum < 410)) {
           goodsid = 123;
         }
         if ((randnum >= 410) && (randnum < 420)) {
           goodsid = getRandGoods(2, 1);
         }
 
         if ((randnum >= 510) && (randnum < 520)) {
           goodsid = getRandGoods(2, 2);
         }
 
         if ((randnum >= 420) && (randnum < 421)) {
           armingid = getRandGoods(3, 2);
         }
         if ((randnum >= 421) && (randnum < 422)) {
           armingid = getRandGoods(3, 3);
         }
 
         if ((randnum >= 422) && (randnum < 427)) {
           goodsid = 87;
         }
 
         if ((randnum >= 427) && (randnum < 429)) {
           goodsid = 88;
         }
         if ((randnum >= 500) && (randnum < 506)) {
           goodsid = 302;
         }
         if ((randnum >= 506) && (randnum < 514)) {
           goodsid = 303;
         }
         if ((randnum >= 514) && (randnum < 520)) {
           goodsid = 304;
         }
       }
       else if ((sitelvl > 50) && (sitelvl <= 60)) {
         if (randnum < 100) {
           goodsid = getRandGoods(1, 6);
         }
         if ((randnum >= 100) && (randnum < 200)) {
           goodsid = getRandGoods(1, 7);
         }
         if ((randnum >= 400) && (randnum < 405)) {
           goodsid = 123;
         }
         if ((randnum >= 405) && (randnum < 410)) {
           goodsid = 124;
         }
         if ((randnum >= 410) && (randnum < 420)) {
           goodsid = getRandGoods(2, 1);
         }
         if ((randnum >= 510) && (randnum < 520)) {
           goodsid = getRandGoods(2, 2);
         }
         if ((randnum >= 420) && (randnum < 421)) {
           armingid = getRandGoods(3, 2);
         }
         if ((randnum >= 421) && (randnum < 422)) {
           armingid = getRandGoods(3, 3);
         }
 
         if ((randnum >= 422) && (randnum < 427)) {
           goodsid = 88;
         }
 
         if ((randnum >= 427) && (randnum < 429)) {
           goodsid = 89;
         }
         if ((randnum >= 500) && (randnum < 506)) {
           goodsid = 302;
         }
         if ((randnum >= 506) && (randnum < 514)) {
           goodsid = 303;
         }
         if ((randnum >= 514) && (randnum < 520)) {
           goodsid = 304;
         }
       }
       else if ((sitelvl > 60) && (sitelvl <= 70)) {
         if (randnum < 100) {
           goodsid = getRandGoods(1, 6);
         }
         if ((randnum >= 100) && (randnum < 200)) {
           goodsid = getRandGoods(1, 7);
         }
         if ((randnum >= 400) && (randnum < 405)) {
           goodsid = 123;
         }
         if ((randnum >= 405) && (randnum < 410)) {
           goodsid = 124;
         }
         if ((randnum >= 410) && (randnum < 420)) {
           goodsid = getRandGoods(2, 2);
         }
         if ((randnum >= 510) && (randnum < 520)) {
           goodsid = getRandGoods(2, 3);
         }
         if ((randnum >= 420) && (randnum < 421)) {
           armingid = getRandGoods(3, 3);
         }
         if ((randnum >= 421) && (randnum < 422)) {
           armingid = getRandGoods(3, 4);
         }
 
         if ((randnum >= 422) && (randnum < 427)) {
           goodsid = 88;
         }
 
         if ((randnum >= 427) && (randnum < 429)) {
           goodsid = 89;
         }
         if ((randnum >= 500) && (randnum < 502)) {
           goodsid = 302;
         }
         if ((randnum >= 502) && (randnum < 506)) {
           goodsid = 303;
         }
         if ((randnum >= 506) && (randnum < 514)) {
           goodsid = 304;
         }
         if ((randnum >= 514) && (randnum < 520)) {
           goodsid = 305;
         }
       }
       else if ((sitelvl > 70) && (sitelvl <= 80)) {
         if (randnum < 100) {
           goodsid = getRandGoods(1, 7);
         }
         if ((randnum >= 100) && (randnum < 200)) {
           goodsid = getRandGoods(1, 8);
         }
         if ((randnum >= 400) && (randnum < 405)) {
           goodsid = 123;
         }
         if ((randnum >= 405) && (randnum < 410)) {
           goodsid = 124;
         }
         if ((randnum >= 410) && (randnum < 420)) {
           goodsid = getRandGoods(2, 2);
         }
         if ((randnum >= 510) && (randnum < 520)) {
           goodsid = getRandGoods(2, 3);
         }
         if ((randnum >= 420) && (randnum < 421)) {
           armingid = getRandGoods(3, 3);
         }
         if ((randnum >= 421) && (randnum < 422)) {
           armingid = getRandGoods(3, 4);
         }
 
         if ((randnum >= 422) && (randnum < 427)) {
           goodsid = 88;
         }
 
         if ((randnum >= 427) && (randnum < 429)) {
           goodsid = 89;
         }
         if ((randnum >= 500) && (randnum < 502)) {
           goodsid = 302;
         }
         if ((randnum >= 502) && (randnum < 506)) {
           goodsid = 303;
         }
         if ((randnum >= 506) && (randnum < 514)) {
           goodsid = 304;
         }
         if ((randnum >= 514) && (randnum < 520)) {
           goodsid = 305;
         }
       }
       else if ((sitelvl > 80) && (sitelvl <= 90)) {
         if (randnum < 100) {
           goodsid = getRandGoods(1, 8);
         }
         if ((randnum >= 100) && (randnum < 200)) {
           goodsid = getRandGoods(1, 9);
         }
         if ((randnum >= 400) && (randnum < 405)) {
           goodsid = 123;
         }
         if ((randnum >= 405) && (randnum < 410)) {
           goodsid = 124;
         }
         if ((randnum >= 410) && (randnum < 420)) {
           goodsid = getRandGoods(2, 3);
         }
         if ((randnum >= 510) && (randnum < 520)) {
           goodsid = getRandGoods(2, 4);
         }
         if ((randnum >= 420) && (randnum < 422)) {
           armingid = getRandGoods(3, 5);
         }
 
         if ((randnum >= 422) && (randnum < 427)) {
           goodsid = 88;
         }
         if ((randnum >= 427) && (randnum < 429)) {
           goodsid = 89;
         }
         if ((randnum >= 500) && (randnum < 502)) {
           goodsid = 302;
         }
         if ((randnum >= 502) && (randnum < 504)) {
           goodsid = 303;
         }
         if ((randnum >= 504) && (randnum < 508)) {
           goodsid = 304;
         }
         if ((randnum >= 508) && (randnum < 516)) {
           goodsid = 305;
         }
         if ((randnum >= 516) && (randnum < 520)) {
           goodsid = 306;
         }
       }
       else if ((sitelvl > 90) && (sitelvl <= 130)) {
         if (randnum < 100) {
           goodsid = getRandGoods(1, 9);
         }
         if ((randnum >= 100) && (randnum < 200)) {
           goodsid = getRandGoods(1, 10);
         }
         if ((randnum >= 400) && (randnum < 405)) {
           goodsid = 123;
         }
         if ((randnum >= 405) && (randnum < 410)) {
           goodsid = 124;
         }
         if ((randnum >= 410) && (randnum < 420)) {
           goodsid = getRandGoods(2, 3);
         }
         if ((randnum >= 510) && (randnum < 520)) {
           goodsid = getRandGoods(2, 4);
         }
         if ((randnum >= 420) && (randnum < 422)) {
           armingid = getRandGoods(3, 5);
         }
 
         if ((randnum >= 422) && (randnum < 427)) {
           goodsid = 88;
         }
         if ((randnum >= 427) && (randnum < 429)) {
           goodsid = 89;
         }
         if ((randnum >= 500) && (randnum < 502)) {
           goodsid = 302;
         }
         if ((randnum >= 502) && (randnum < 504)) {
           goodsid = 303;
         }
         if ((randnum >= 504) && (randnum < 508)) {
           goodsid = 304;
         }
         if ((randnum >= 508) && (randnum < 516)) {
           goodsid = 305;
         }
         if ((randnum >= 516) && (randnum < 520)) {
           goodsid = 306;
         }
 
       }
 
       if (goodsid > 0) {
         gb = Goods_Logic.getGoodsInfo(goodsid);
         db.setGoodsid(goodsid);
         db.setGoodsname(gb.getName());
         if (!db.getDescr().equals("")) {
           db.setDescr(db.getDescr() + " ");
         }
 
         if (User.getWeight(sid) + gb.getWeight() <= 
           User.getMaxWeight(sid)) {
           Goods_Logic.userAddGoods(user_id, goodsid, 1, 6);
           db.setDescr(db.getDescr() + "获得1个" + gb.getName());
         } else {
           HouseBean hb = InnLogic.getUserHouse(user_id);
           if (hb == null)
             db.setDescr(db.getDescr() + "您的负重不够,无法携带获得的" + 
               gb.getName() + ",系统已经帮您转交给童子!");
           else {
             db.setDescr(db.getDescr() + "您的负重不够,无法携带获得的" + 
               gb.getName() + ",系统已经帮您转交给您的" + hb.getName() + "!");
           }
           int i = InnLogic.updateInnUserGoods_Pick(user_id, 
             gb.getId(), 1, 
             1);
         }
       }
 
       if (armingid > 0) {
         ab = ForgeLogic.getArmingDetail(armingid);
         db.setArmingid(armingid);
         db.setArmingname(ab.getName());
         db.setArmingpic(ab.getPic());
         if (!db.getDescr().equals("")) {
           db.setDescr(db.getDescr() + " ");
         }
 
         if (User.getWeight(sid) + ab.getWeight() <= 
           User.getMaxWeight(sid)) {
           ArmingShopDAO.create_Arming_For_User(ab, 1, user_id, 4);
           db.setDescr(db.getDescr() + "获得1个" + ab.getName());
           ArmingLogic.clearUserArmingsBuf(user_id, ab.getType());
         }
         else {
           HouseBean hb = InnLogic.getUserHouse(user_id);
           if (hb == null)
             db.setDescr(db.getDescr() + "您的负重不够，无法携带获得的" + 
               ab.getName() + "，系统已经帮您转交给童子！");
           else {
             db.setDescr(db.getDescr() + "您的负重不够，无法携带获得的" + 
               ab.getName() + "，系统已经帮您转交给您的" + hb.getName() + "！");
           }
           int newarmingid = ArmingShopDAO.create_Arming_For_User(ab, 
             1, user_id, 4);
 
           ArmingLogic.clearUserArmingsBuf(user_id, ab.getType());
           int j = ArmingLogic.SaveUserArming(user_id, newarmingid);
         }
 
       }
 
       if (FunctionSettingLogic.getHDStateFromMaster(4)) {
         ArrayList<HDPrizeBean> list = HDLogic.getHDPrizeList(4);
         if ((list != null) && (list.size() > 0)) {
           UserRole ur = User.getUserManagerCache(sid).getUserRole();
           if (ur != null)
             for (HDPrizeBean bean : list)
               if (bean != null) {
                 int rtn = HDUtil.addHDReward(bean, 4, ur, 0);
                 if (rtn == 1) {
                   boolean giveGid = true;
                   Goods_Bean gbean = Goods_Logic.getGoodsInfo(bean.getGid());
                   NPCBean npcBean = null;
                   if (gbean != null) {
                     if ((bean.getBase_npc_id() != null) && (!bean.getBase_npc_id().equals("0"))) {
                       String[] basenpcid = bean.getBase_npc_id().split("\\|");
                       npcBean = NPCLogic.getNpcInfo(npcid);
 
                       boolean npc = false;
                       if (npcBean != null) {
                         for (int i = 0; i < basenpcid.length; i++) {
                           int basenid = Integer.valueOf(basenpcid[i]).intValue();
                           if (basenid == npcBean.getBase_npc_id()) {
                             npc = true;
                             break;
                           }
                         }
                       }
                       if (!npc) giveGid = false;
                     }
                     if (giveGid) {
                       int gid = bean.getGid();
                       String gname = gbean.getName();
                       if (giveGid) {
                         if (npcBean != null) {
                           ChatLogic.addSystemMessage(user_id, "恭喜您战胜" + npcBean.getName() + ",获得" + gbean.getName());
                           ChatLogic.sendWordChat(npcBean.getName() + "居然败倒在了" + User.loadUserRole(user_id).getName() + "的脚下,慌忙之中落下了一个‘" + gbean.getName() + "’！");
                         }
                         if (gid == 71) {
                           try {
                             if (User.getSex(sid) == 0) {
                               gname = "酒菜";
                               gid = 72;
                             }
                           } catch (Exception e) {
                             e.printStackTrace();
                           }
                         }
 
                         int add = HDLogic.insertActivityBonus(user_id, 1, 4);
                         if (add == 1)
                         {
                           Goods_Logic.userAddGoods(user_id, gid, bean.getCount(), 6);
                           db.setDescr(db.getDescr() + "获得'" + gname + bean.getCount() + HDUtil.lc_name[bean.getCtype()] + "'!");
                           break;
                         }
                       }
                     }
                   }
                 }
               }
         }
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return db;
     }
     return db;
   }
 
   public static boolean clearAllJydTodayUse() {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(CLEAR_JYD_TIMES_LOGS);
       pstmt.executeUpdate();
     } catch (Exception e) {
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean increateCortegeJydHour(int roleid, int maxhour) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INCREATE_CORTEGE_JYD_MAXHOUR);
       pstmt.setInt(1, maxhour);
       pstmt.setInt(2, roleid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean increateJydHour(int roleid, int maxhour) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INCREATE_JYD_MAXHOUR);
       pstmt.setInt(1, maxhour);
       pstmt.setInt(2, roleid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean updateCortegeJydLogs(int roleid, int maxhour) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int a = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CORTEGE_JYD_LOGS);
       pstmt.setInt(1, maxhour);
       pstmt.setInt(2, roleid);
       a = pstmt.executeUpdate();
       if (a > 0)
         return true;
     }
     catch (Exception e) {
       return false;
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
 
   public static boolean updateJydLogs(int roleid, int maxhour) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int a = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_JYD_LOGS);
       pstmt.setInt(1, maxhour);
       pstmt.setInt(2, roleid);
       a = pstmt.executeUpdate();
       if (a > 0)
         return true;
     }
     catch (Exception e) {
       return false;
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
 
   public static boolean insertIntoJydLogs(int roleid, int mul, int maxhour) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_JYD_LOGS);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, mul);
       pstmt.setInt(3, maxhour);
       pstmt.executeUpdate();
     } catch (Exception e) {
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean insertIntoCortegeJydLogs(int roleid, int mul, int maxhour) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_CORTEGE_JYD_LOGS);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, mul);
       pstmt.setInt(3, maxhour);
       pstmt.executeUpdate();
     } catch (Exception e) {
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static int getTodayUseTimes(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int times = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_TODAY_USETIMES);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         times = rs.getInt(1);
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
     return times;
   }
 
   public static int getCortegeJydExpMul(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int mul = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CORTEGE_JYD);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         mul = rs.getInt(1);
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
     return mul;
   }
 
   public static int getJydExpMul(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int mul = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_JYD);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         mul = rs.getInt(1);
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
     return mul;
   }
 
   public static JydBean getCortegeJydExpHour(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     JydBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CORTEGE_JYD_HOUR);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new JydBean();
         bean.setCreation_date(rs.getTimestamp("creation_date"));
         bean.setMaxhour(rs.getInt("maxhour"));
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
     return bean;
   }
 
   public static JydBean getPlayerJydExpHour(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     JydBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_JYD_HOUR);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new JydBean();
         bean.setCreation_date(rs.getTimestamp("creation_date"));
         bean.setMaxhour(rs.getInt("maxhour"));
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
     return bean;
   }
 
   public static ArrayList<Goods_Bean> getShopGoodsList(int type, int site, int shop_type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.id,A.name,A.price,A.level,A.pic,A.descr from xiyou_goods as A,xiyou_shop_goods as B where A.id =B.goods_id and B.site_id=? and A.type=? and B.shop_type=? and A.state=1 order by A.level");
 
       pstmt.setInt(1, site);
       pstmt.setInt(2, type);
       pstmt.setInt(3, shop_type);
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         Goods_Bean bean = new Goods_Bean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setPrice(rs.getInt("price"));
         bean.setBuy_price(rs.getInt("price"));
         bean.setPic(rs.getInt("pic"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
 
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
 
   public static Order_Bean getOrderBean(int order_id, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Order_Bean order = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 1)
         pstmt = con.prepareStatement("select A.id,A.user_id,A.site_id,A.goods_id,A.count,A.price,A.state,A.cj_count,TO_DAYS(now())-TO_DAYS(A.creation_date) as day ,A.creation_date,A.can_cancel,A.shop_type,B.name from xiyou_bourse_order_buy_goods  as A , xiyou_goods as B where A.goods_id=B.id and A.id=? ");
       else {
         pstmt = con.prepareStatement("select A.id,A.user_id,A.site_id,A.goods_id,A.count,A.price,A.state,A.cj_count,TO_DAYS(now())-TO_DAYS(A.creation_date) as day ,A.creation_date,A.can_cancel,A.shop_type,B.name from xiyou_bourse_order_sell_goods as A , xiyou_goods as B where A.goods_id=B.id and A.id=? ");
       }
       pstmt.setInt(1, order_id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         order = new Order_Bean();
         order.setId(order_id);
         order.setUser_id(rs.getInt("user_id"));
         order.setSite_id(rs.getInt("site_id"));
         order.setGoods_id(rs.getInt("goods_id"));
         order.setCount(rs.getInt("count"));
         order.setPrice(rs.getInt("price"));
         order.setState(rs.getInt("state"));
         order.setCj_count(rs.getInt("cj_count"));
         order.setDay(rs.getInt("day"));
         order.setCan_cancel(rs.getInt("can_cancel"));
         order.setShop_type(rs.getInt("shop_type"));
         order.setGoods_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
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
 
   public static Goods_Bean getGoodsBean(int gid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id,name,price,level,type,hs_price,add_hp,add_mp,add_hp_rate,add_mp_rate,state,weight,creation_date,descr,pic from xiyou_goods  where id =?");
 
       pstmt.setInt(1, gid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         Goods_Bean bean = new Goods_Bean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setPrice(rs.getInt("price"));
         bean.setBuy_price(rs.getInt("price"));
         bean.setLevel(rs.getInt("level"));
         bean.setType(rs.getInt("type"));
         bean.setHs_price(rs.getInt("hs_price"));
         bean.setAdd_hp(rs.getInt("add_hp"));
         bean.setAdd_mp(rs.getInt("add_mp"));
         bean.setAdd_hp_rate(rs.getInt("add_hp_rate"));
         bean.setAdd_mp_rate(rs.getInt("add_mp_rate"));
         bean.setState(rs.getInt("state"));
         bean.setWeight(rs.getInt("weight"));
         bean.setPic(rs.getInt("pic"));
 
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
 
         return bean;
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
     catch (Exception localException12) {
     }
     return null;
   }
 
   public static ArrayList<Order_Stat_Bean> getOrderStatInfoList(int gid, int site)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select price ,sum(count-cj_count) as s from xiyou_bourse_order_buy_goods where site_id=? and goods_id=? and state<2 group by price order by price desc limit 0,3 ");
 
       pstmt.setInt(1, site);
       pstmt.setInt(2, gid);
 
       rs = pstmt.executeQuery();
       ArrayList listT = new ArrayList();
       while (rs.next()) {
         Order_Stat_Bean bean = new Order_Stat_Bean();
         bean.setGoods_id(gid);
         bean.setSite_id(site);
         bean.setType(0);
         bean.setCount(rs.getInt("s"));
         bean.setPrice(rs.getInt("price"));
 
         listT.add(bean);
       }
 
       for (int i = listT.size() - 1; i >= 0; i--) {
         list.add((Order_Stat_Bean)listT.get(i));
       }
 
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement("select price ,sum(count-cj_count) as s from xiyou_bourse_order_sell_goods where site_id=? and goods_id=? and state<2  group by price order by price  limit 0,3 ");
 
       pstmt.setInt(1, site);
       pstmt.setInt(2, gid);
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         Order_Stat_Bean bean = new Order_Stat_Bean();
         bean.setGoods_id(gid);
         bean.setSite_id(site);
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
 
   public static String direct_buy(int user_id, int site, int gid, int count, int user_money)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
 
     if (count <= 0) {
       return rtn = "输入数量错误,请返回重新输入";
     }
 
     Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
     if (gb == null) {
       return rtn = "所选物品不存在";
     }
 
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id,user_id,site_id,goods_id,count,price,state,cj_count,shop_type from xiyou_bourse_order_sell_goods where state<2 and goods_id=? and site_id=? and price<? order by price");
 
       pstmt.setInt(1, gid);
       pstmt.setInt(2, site);
       pstmt.setInt(3, gb.getPrice());
 
       rs = pstmt.executeQuery();
 
       int tmp_count = count;
       boolean overB = true;
 
       Hashtable cjjl = new Hashtable();
 
       while ((rs.next()) && (overB))
       {
         int o_id = rs.getInt("id");
         int o_price = rs.getInt("price");
         int o_count = rs.getInt("count");
         int o_cj_count = rs.getInt("cj_count");
 
         Order_Bean sell_order = new Order_Bean();
 
         sell_order.setId(o_id);
         sell_order.setUser_id(rs.getInt("user_id"));
         sell_order.setSite_id(site);
         sell_order.setGoods_id(gid);
         sell_order.setCount(o_count);
         sell_order.setPrice(o_price);
         sell_order.setCj_count(o_cj_count);
         sell_order.setState(rs.getInt("state"));
         sell_order.setShop_type(rs.getInt("shop_type"));
 
         user_money = TempLogic.getUserMoney(user_id);
 
         int cj_count = do_direct_buy(user_id, site, gid, tmp_count, user_money, sell_order);
 
         if (cj_count > 0) {
           if (cjjl.containsKey(new Integer(o_price))) {
             int cc = ((Integer)cjjl.get(new Integer(o_price))).intValue();
             cjjl.put(new Integer(o_price), Integer.valueOf(cc + cj_count));
           }
           else {
             cjjl.put(new Integer(o_price), Integer.valueOf(cj_count));
           }
         }
 
         tmp_count -= cj_count;
         if ((cj_count < o_count - o_cj_count) || (tmp_count <= 0)) {
           overB = false;
         }
 
       }
 
       user_money = TempLogic.getUserMoney(user_id);
 
       if ((tmp_count > 0) && (overB)) {
         int[] sys_i = do_system_sell(user_id, site, gid, tmp_count, user_money);
 
         if (cjjl.containsKey(new Integer(sys_i[0]))) {
           int cc = ((Integer)cjjl.get(new Integer(sys_i[0]))).intValue();
           cjjl.put(new Integer(sys_i[0]), Integer.valueOf(cc + sys_i[1]));
         }
         else if (sys_i[1] > 0) {
           cjjl.put(new Integer(sys_i[0]), Integer.valueOf(sys_i[1]));
         }
 
       }
 
       Goods_Bean goods = BourseLogic.getGoodsBean(gid, site);
       String goodsname = goods.getName();
 
       if (cjjl.size() == 0) {
         rtn = "您的现金余额不足无法购买!";
       }
       else
       {
         rtn = rtn + "您已成功";
         Enumeration ele = cjjl.keys();
         while (ele.hasMoreElements()) {
           Integer s_price = (Integer)ele.nextElement();
           Integer s_count = (Integer)cjjl.get(s_price);
 
           rtn = rtn + "以单价" + s_price + "两购买了" + s_count + "个" + goodsname + "!";
         }
 
         rtn = rtn + "您还剩下" + TempLogic.getUserMoney(user_id) + "两";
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
     return rtn;
   }
 
   private static int do_direct_buy(int user_id, int site, int gid, int buy_count, int user_money, Order_Bean sell_order)
   {
     int canB = user_money / sell_order.getPrice();
 
     int sell_count = sell_order.getCount() - sell_order.getCj_count();
 
     int cjc = Math.min(buy_count, sell_count);
 
     if (cjc > canB) {
       cjc = canB;
     }
 
     int sell_state = 1;
     if (cjc == sell_count) {
       sell_state = 2;
     }
 
     int cj_sell = sell_order.getCj_count() + cjc;
 
     if (cjc == 0) {
       return 0;
     }
 
     updateOrderStateAndCJ(sell_order.getId(), sell_state, cj_sell, 2);
 
     Goods_Logic.userAddGoods(user_id, gid, cjc, 1);
 
     TempLogic.userAddMoney(user_id, -cjc * sell_order.getPrice(), 1, gid, cjc);
 
     TempLogic.userAddMoney(sell_order.getUser_id(), (int)(cjc * sell_order.getPrice() * 0.95F), 1, gid, cjc);
 
     int buy_id = create_Direct_order(user_id, site, gid, cjc, sell_order.getPrice(), sell_order.getShop_type());
 
     insertCJ_Log(buy_id, sell_order.getId(), gid, cjc, site, sell_order.getPrice(), sell_order.getUser_id(), user_id);
 
     BourseLogic.Site_Buy_Price_hast.put(Integer.valueOf(site * 10000 + gid), Integer.valueOf(sell_order.getPrice()));
 
     BourseLogic.clearOrderBuf(gid, site);
     BourseLogic.clearOrderBufByUser(sell_order.getUser_id(), sell_order.getSite_id(), sell_order.getShop_type());
     BourseLogic.clearOrderBufByUser(user_id, sell_order.getSite_id(), sell_order.getShop_type());
     BourseLogic.clearOrderBufByOid(sell_order.getId());
 
     Goods_Bean goods = BourseLogic.getGoodsBean(gid, site);
     String goodsname = goods.getName();
 
     ChatLogic.addPrivateChat(1000, "系统", sell_order.getUser_id(), "", "您供货的" + goodsname + "以单价" + sell_order.getPrice() + "的价格成功出售了" + cjc + "个");
 
     return cjc;
   }
 
   private static int[] do_system_sell(int user_id, int site, int gid, int count, int user_money)
   {
     int[] rtn = new int[2];
 
     Goods_Bean goods = BourseLogic.getGoodsBean(gid, site);
     int sys_price = goods.getPrice();
 
     int cjc = user_money / sys_price;
 
     if (cjc > count) {
       cjc = count;
     }
 
     Goods_Logic.userAddGoods(user_id, gid, cjc, 1);
 
     TempLogic.userAddMoney(user_id, -cjc * sys_price, 1, gid, count);
 
     BourseLogic.Site_Buy_Price_hast.put(Integer.valueOf(site * 10000 + gid), Integer.valueOf(sys_price));
 
     rtn[0] = goods.getPrice();
     rtn[1] = cjc;
 
     return rtn;
   }
 
   public static int create_Direct_order(int user_id, int site, int gid, int count, int price, int shop_type)
   {
     int rtn = 0;
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_bourse_order_buy_goods (user_id,site_id,goods_id,count,price,can_cancel,creation_date,state,cj_count,shop_type)values(?,?,?,?,?,0,now(),2,?,?) ");
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, site);
       pstmt.setInt(3, gid);
       pstmt.setInt(4, count);
       pstmt.setInt(5, price);
       pstmt.setInt(6, count);
       pstmt.setInt(7, shop_type);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("select max(id) as m from xiyou_bourse_order_buy_goods where state=2 and user_id=?");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn = rs.getInt("m");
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
     return rtn;
   }
 
   public static synchronized int create_order(int user_id, int site, int gid, int count, int price, int type, int can_cancel, int shop_type)
   {
     int rtn = -5;
 
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 1)
         pstmt = con.prepareStatement("insert into xiyou_bourse_order_buy_goods (user_id,site_id,goods_id,count,price,can_cancel,creation_date,shop_type)values(?,?,?,?,?,?,now(),?) ");
       else {
         pstmt = con.prepareStatement("insert into xiyou_bourse_order_sell_goods (user_id,site_id,goods_id,count,price,can_cancel,creation_date,shop_type)values(?,?,?,?,?,?,now(),?) ");
       }
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, site);
       pstmt.setInt(3, gid);
       pstmt.setInt(4, count);
       pstmt.setInt(5, price);
       pstmt.setInt(6, can_cancel);
       pstmt.setInt(7, shop_type);
 
       int r = pstmt.executeUpdate();
 
       if (r > 0)
       {
         if (type == 1) {
           TempLogic.userAddMoney(user_id, -count * price, 1, 0, 0);
         }
         else
         {
           Goods_Logic.userAddGoods(user_id, gid, -count, 30);
         }
 
         checkCJGoods(site);
 
         BourseLogic.clearOrderBuf(gid, site);
         BourseLogic.clearOrderBufByUser(user_id, site, shop_type);
 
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
     return rtn;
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
 
     if (order.getCan_cancel() == 0)
     {
       return -6;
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
         pstmt = con.prepareStatement("update xiyou_bourse_order_buy_goods set state=? where id=?");
       else {
         pstmt = con.prepareStatement("update xiyou_bourse_order_sell_goods set state=? where id=?");
       }
 
       pstmt.setInt(1, 3);
       pstmt.setInt(2, order_id);
 
       int r = pstmt.executeUpdate();
 
       if (r > 0)
       {
         int nr = order.getCount() - order.getCj_count();
 
         if (type == 1) {
           TempLogic.userAddMoney(user_id, nr * order.getPrice(), 1, 0, 0);
         }
         else {
           Goods_Logic.userAddGoods(user_id, order.getGoods_id(), nr, 31);
         }
 
         BourseLogic.clearOrderBuf(order.getGoods_id(), order.getSite_id());
         BourseLogic.clearOrderBufByUser(order.getUser_id(), order.getSite_id(), order.getShop_type());
         BourseLogic.clearOrderBufByOid(order.getId());
 
         rtn = 1;
       } else {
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
     catch (Exception localException8)
     {
     }
     return rtn; 
} 

   public static void checkCJGoods(int site) {
	     Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     String rtn = null;
	     
	     try {
	       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
	       
	       pstmt = con.prepareStatement("SELECT A.id as b_id, A.user_id as b_user_id,A.site_id as b_site_id,A.goods_id as b_goods_id,A.count as b_count ,A.price as b_price ,A.cj_count as b_cj_count ,A.state as b_state,  B.id as s_id, B.user_id as s_user_id,B.site_id as s_site_id,B.goods_id as s_goods_id,B.count as s_count ,B.price as s_price ,B.cj_count as s_cj_count ,B.state as s_state  FROM `xiyou_bourse_order_buy_goods` as A , `xiyou_bourse_order_sell_goods`  as B  where A.site_id=B.site_id and A.site_id=? and A.goods_id=B.goods_id and A.price>=B.price and A.state<2 and B.state<2    order by B.user_id=1000 ,B.price,B.creation_date   limit 0,1; ");
	       
	       pstmt.setInt(1, site);
	       
	       while (true) {
	         if (rs != null) {
	           rs.close();
	         }
	         rs = pstmt.executeQuery();
	         
	         if (rs.next()) {
	 
	 
	           
	           Order_Bean buy_order = new Order_Bean();
	           Order_Bean sell_order = new Order_Bean();
	           
	           buy_order.setId(rs.getInt("b_id"));
	           buy_order.setUser_id(rs.getInt("b_user_id"));
	           buy_order.setSite_id(rs.getInt("b_site_id"));
	           buy_order.setGoods_id(rs.getInt("b_goods_id"));
	           buy_order.setCount(rs.getInt("b_count"));
	           buy_order.setPrice(rs.getInt("b_price"));
	           buy_order.setCj_count(rs.getInt("b_cj_count"));
	           buy_order.setState(rs.getInt("b_state"));
	           
	           sell_order.setId(rs.getInt("s_id"));
	           sell_order.setUser_id(rs.getInt("s_user_id"));
	           sell_order.setSite_id(rs.getInt("s_site_id"));
	           sell_order.setGoods_id(rs.getInt("s_goods_id"));
	           sell_order.setCount(rs.getInt("s_count"));
	           sell_order.setPrice(rs.getInt("s_price"));
	           sell_order.setCj_count(rs.getInt("s_cj_count"));
	           sell_order.setState(rs.getInt("s_state"));
	           
	           do_CJGoods(buy_order, sell_order);
	           
	           continue;
	         } 
	         
	         break;
	       } 
	     } catch (Exception e) {
	       e.printStackTrace();
	     } finally {
	       try {
	         rs.close();
	       } catch (Exception exception) {}
	       
	       try {
	         pstmt.close();
	       } catch (Exception exception) {}
	       
	       try {
	         con.close();
	       } catch (Exception exception) {}
	     } 
	   }
   public static void do_CJGoods(Order_Bean buy_order, Order_Bean sell_order) { int buy_count = buy_order.getCount() - buy_order.getCj_count();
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
 
     updateOrderStateAndCJ(buy_order.getId(), buy_state, cj_buy, 1);
     updateOrderStateAndCJ(sell_order.getId(), sell_state, cj_sell, 2);
 
     Goods_Logic.userAddGoods(buy_order.getUser_id(), buy_order.getGoods_id(), cjc, 32);
 
     if (buy_order.getPrice() > sell_order.getPrice()) {
       TempLogic.userAddMoney(buy_order.getUser_id(), cjc * (buy_order.getPrice() - sell_order.getPrice()), 1, buy_order.getGoods_id(), cjc);
     }
 
     TempLogic.userAddMoney(sell_order.getUser_id(), (int)(cjc * sell_order.getPrice() * 0.95F), 1, buy_order.getGoods_id(), cjc);
 
     insertCJ_Log(buy_order.getId(), sell_order.getId(), buy_order.getGoods_id(), cjc, buy_order.getSite_id(), sell_order.getPrice(), sell_order.getUser_id(), buy_order.getUser_id());
 
     BourseLogic.Site_Buy_Price_hast.put(new Integer(buy_order.getSite_id() * 10000 + buy_order.getGoods_id()), new Integer(sell_order.getPrice()));
 
     String goods_name = Goods_Logic.getGoodsInfo(buy_order.getGoods_id()).getName();
 
     if (sell_order.getUser_id() != 1000) {
       ChatLogic.addPrivateChat(1000, "系统", sell_order.getUser_id(), "", "您供货的" + goods_name + "以单价" + sell_order.getPrice() + "的价格成功出售了" + cjc + "个");
     }
     if (buy_order.getUser_id() != 1000) {
       ChatLogic.addPrivateChat(1000, "系统", buy_order.getUser_id(), "", "您订购的" + goods_name + "以单价" + sell_order.getPrice() + "的价格成功买入了" + cjc + "个");
     }
 
     BourseLogic.clearOrderBuf(buy_order.getGoods_id(), buy_order.getSite_id());
     BourseLogic.clearOrderBufByUser(buy_order.getUser_id(), buy_order.getSite_id(), buy_order.getShop_type());
     BourseLogic.clearOrderBufByUser(sell_order.getUser_id(), sell_order.getSite_id(), sell_order.getShop_type());
     BourseLogic.clearOrderBufByOid(buy_order.getId());
     BourseLogic.clearOrderBufByOid(sell_order.getId());
   }
 
   public static void updateOrderStateAndCJ(int order_id, int state, int cj_count, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 1)
         pstmt = con.prepareStatement("update xiyou_bourse_order_buy_goods set state=? ,cj_count=? where id=?");
       else {
         pstmt = con.prepareStatement("update xiyou_bourse_order_sell_goods set state=? ,cj_count=? where id=?");
       }
 
       pstmt.setInt(1, state);
       pstmt.setInt(2, cj_count);
       pstmt.setInt(3, order_id);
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
 
   public static void insertCJ_Log(int buy_order_id, int sell_order_id, int goods_id, int count, int site_id, int price, int sell_user, int buy_user)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_bourse_order_bargain_goods (buy_order_id,sell_order_id,goods_id,count,site_id,price,creation_date,sell_user,buy_user)values(?,?,?,?,?,?,now(),?,?)");
 
       pstmt.setInt(1, buy_order_id);
       pstmt.setInt(2, sell_order_id);
       pstmt.setInt(3, goods_id);
       pstmt.setInt(4, count);
       pstmt.setInt(5, site_id);
       pstmt.setInt(6, price);
 
       pstmt.setInt(7, sell_user);
       pstmt.setInt(8, buy_user);
 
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
       catch (Exception localException4) {
       }
     }
   }
 
   public static ArrayList<Order_Bean> getMyOrderList(int uid, int type, int site, int shop_type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 2)
         pstmt = con.prepareStatement("select A.id,A.user_id,A.site_id,A.goods_id,A.count,A.price,A.state,A.cj_count,A.creation_date ,A.can_cancel,B.name,A.shop_type from xiyou_bourse_order_sell_goods as A ,xiyou_goods as B where A.goods_id=B.id and  A.user_id=? and A.site_id=? and A.shop_type=? and A.can_cancel>0 order by A.creation_date desc ");
       else {
         pstmt = con.prepareStatement("select A.id,A.user_id,A.site_id,A.goods_id,A.count,A.price,A.state,A.cj_count,A.creation_date ,A.can_cancel,B.name,A.shop_type from xiyou_bourse_order_buy_goods as A ,xiyou_goods as B where A.goods_id=B.id and  A.user_id=? and A.site_id=? and A.shop_type=? order by A.creation_date desc ");
       }
 
       pstmt.setInt(1, uid);
       pstmt.setInt(2, site);
       pstmt.setInt(3, shop_type);
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         Order_Bean order = new Order_Bean();
 
         order.setId(rs.getInt("id"));
         order.setUser_id(rs.getInt("user_id"));
         order.setSite_id(rs.getInt("site_id"));
         order.setGoods_id(rs.getInt("goods_id"));
         order.setCount(rs.getInt("count"));
         order.setPrice(rs.getInt("price"));
         order.setCj_count(rs.getInt("cj_count"));
         order.setState(rs.getInt("state"));
 
         order.setCreation_date(rs.getTimestamp("creation_date"));
 
         order.setShop_type(rs.getInt("shop_type"));
         order.setGoods_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
 
         if (order.getState() < 3) {
           list.add(order);
         }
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
 
   public static boolean hasFarmOrder(int uid, int site, int shop_type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id from xiyou_bourse_order_sell_goods where user_id=? and site_id=? and shop_type=? and can_cancel=0 and state<2 limit 0,1");
 
       pstmt.setInt(1, uid);
       pstmt.setInt(2, site);
       pstmt.setInt(3, shop_type);
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return true;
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
     return false;
   }
 
   public static ArrayList<Order_Bean> getMyOrderFarmList(int uid, int site, int shop_type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.goods_id,sum(A.count) as count,sum(A.cj_count) as cj_count,B.name   from xiyou_bourse_order_sell_goods as A ,xiyou_goods as B  where A.goods_id=B.id and  A.user_id=? and A.site_id=? and A.shop_type=? and A.can_cancel=0  group by goods_id ");
 
       pstmt.setInt(1, uid);
       pstmt.setInt(2, site);
       pstmt.setInt(3, shop_type);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Order_Bean order = new Order_Bean();
         order.setGoods_id(rs.getInt("goods_id"));
         order.setCount(rs.getInt("count"));
         order.setCj_count(rs.getInt("cj_count"));
         order.setGoods_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
 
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
 
   public static Order_Bean getFarmOrderTGInfo(int uid, int site, int goodsid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.goods_id,sum(A.count) as count,sum(A.cj_count) as cj_count,B.name,A.price   from xiyou_bourse_order_sell_goods as A ,xiyou_goods as B  where A.goods_id=B.id and  A.user_id=? and A.site_id=? and A.goods_id=? and A.can_cancel=0");
 
       pstmt.setInt(1, uid);
       pstmt.setInt(2, site);
       pstmt.setInt(3, goodsid);
 
       rs = pstmt.executeQuery();
       if (rs.next()) {
         Order_Bean order = new Order_Bean();
         order.setGoods_id(rs.getInt("goods_id"));
         order.setCount(rs.getInt("count"));
         order.setCj_count(rs.getInt("cj_count"));
         order.setGoods_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         order.setPrice(rs.getInt("price"));
 
         return order;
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
     return null;
   }
 
   public static ArrayList<OrderBargainBean> getOrderCJList(int orderid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 2) {
         pstmt = con.prepareStatement("select buy_order_id,sell_order_id,goods_id,count,creation_date,site_id,price,sell_user,buy_user from xiyou_bourse_order_bargain_goods where sell_order_id=? ");
         pstmt.setInt(1, orderid);
       } else {
         pstmt = con.prepareStatement("select buy_order_id,sell_order_id,goods_id,count,creation_date,site_id,price,sell_user,buy_user from xiyou_bourse_order_bargain_goods where buy_order_id=? ");
         pstmt.setInt(1, orderid);
       }
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         OrderBargainBean order = new OrderBargainBean();
 
         order.setBuy_order_id(rs.getInt("buy_order_id"));
         order.setSell_order_id(rs.getInt("sell_order_id"));
         order.setGoods_id(rs.getInt("goods_id"));
         order.setCount(rs.getInt("count"));
         order.setCreation_date(rs.getTimestamp("creation_date"));
         order.setSite_id(rs.getInt("site_id"));
         order.setPrice(rs.getInt("price"));
         order.setSell_user_id(rs.getInt("sell_user"));
         order.setBuy_user_id(rs.getInt("buy_user"));
 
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
 
   public static int updateUserWeight(int rid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     int wei = 0;
 
     int wei_y = User.getUserRole_Weight(rid);
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT sum(B.weight*(A.num +A.bd_num)) as s FROM `xiyou_user_goods` as A, `xiyou_goods` as B where A.goodsid=B.id and A.user_id=? and A.state=1 ");
       pstmt.setInt(1, rid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         wei += rs.getInt("s");
       }
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement("SELECT sum(weight) as s FROM `xiyou_user_arming` where user_id=? and state=1 ");
       pstmt.setInt(1, rid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         wei += rs.getInt("s");
       }
 
       if (wei_y != wei)
       {
         rs.close();
         pstmt.close();
 
         pstmt = con.prepareStatement(" update xiyou_user_role set weight=?  where id=?");
         pstmt.setInt(1, wei);
         pstmt.setInt(2, rid);
         pstmt.executeUpdate();
 
         User.updateUserRole_Weight(rid, wei);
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
     return 0;
   }
 
   public static ArrayList<MyGoodsBean> getUserGoodsList(int user, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 1)
         pstmt = con.prepareStatement("select A.id,A.name,A.type,B.num,B.bd_num,A.att,A.present,A.level,A.pic,A.descr,A.add_hp,A.add_mp,A.add_hp_rate,A.add_mp_rate from xiyou_goods as A,xiyou_user_goods as B where A.id=B.goodsid and B.user_id=? and A.state=1  and (A.type>0 and A.type<4) order by A.type,A.level ");
       else if (type == 5) {
         pstmt = con.prepareStatement("select A.id,A.name,A.type,B.num,B.bd_num,A.att,A.present,A.level,A.pic,A.descr,A.add_hp,A.add_mp,A.add_hp_rate,A.add_mp_rate from xiyou_goods as A,xiyou_user_goods as B where A.id=B.goodsid and B.user_id=? and A.state=1  and (A.type>4 and A.type<7) order by A.type,A.id<100,A.level  ");
       }
       else if (type == 4) {
         pstmt = con.prepareStatement("select A.id,A.name,A.type,B.num,B.bd_num,A.att,A.present,A.level,A.pic,A.descr,A.add_hp,A.add_mp,A.add_hp_rate,A.add_mp_rate from xiyou_goods as A,xiyou_user_goods as B where A.id=B.goodsid and B.user_id=? and A.state=1  and (A.type=4 or A.type=7 or A.type=8)");
       }
 
       pstmt.setInt(1, user);
 
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         MyGoodsBean bean = new MyGoodsBean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setType(rs.getInt("type"));
         bean.setNum(rs.getInt("num"));
         bean.setAtt(rs.getInt("att"));
         bean.setPresent(rs.getInt("present"));
         bean.setLevel(rs.getInt("level"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setPic(rs.getInt("pic"));
 
         bean.setAdd_hp(rs.getInt("add_hp"));
         bean.setAdd_mp(rs.getInt("add_mp"));
         bean.setAdd_hp_rate(rs.getInt("add_hp_rate"));
         bean.setAdd_mp_rate(rs.getInt("add_mp_rate"));
 
         bean.setBd_num(rs.getInt("bd_num"));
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
 
   public static ArrayList<MyGoodsBean> getUserPhysicList(int user, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "select A.id,A.name,A.type,B.num,A.att,A.present,A.level,A.add_hp,A.add_mp,A.add_hp_rate,A.add_mp_rate from xiyou_goods as A,xiyou_user_goods as B where A.id=B.goodsid and B.user_id=? and A.state=1  and A.type=? order by A.level ";
       if ((type == 1) || (type == 2)) {
         sql = "select A.id,A.name,A.type,B.num,B.bd_num,A.att,A.present,A.level,A.add_hp,A.add_mp,A.add_hp_rate,A.add_mp_rate from xiyou_goods as A,xiyou_user_goods as B where A.id=B.goodsid and B.user_id=? and A.state=1  and A.type=? order by A.level ";
       }
       pstmt = con.prepareStatement(sql);
 
       pstmt.setInt(1, user);
       pstmt.setInt(2, type);
 
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         MyGoodsBean bean = new MyGoodsBean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setType(rs.getInt("type"));
         if ((type == 1) || (type == 2)) {
           bean.setNum(rs.getInt("num") + rs.getInt("bd_num"));
           bean.setBd_num(rs.getInt("bd_num"));
         } else {
           bean.setNum(rs.getInt("num"));
         }
         bean.setAtt(rs.getInt("att"));
 
         bean.setAdd_hp(rs.getInt("add_hp"));
         bean.setAdd_mp(rs.getInt("add_mp"));
         bean.setAdd_hp_rate(rs.getInt("add_hp_rate"));
         bean.setAdd_mp_rate(rs.getInt("add_mp_rate"));
 
         bean.setPresent(rs.getInt("present"));
 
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
 
   public static ArrayList<MyGoodsBean> getTreasureGoodsList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_goods where type=7 order by id  ");
 
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         MyGoodsBean bean = new MyGoodsBean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setPrice(rs.getInt("price"));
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
 
   public static MyGoodsBean getMyGoods(int user_id, int goodsid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MyGoodsBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MYGOODS);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, goodsid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new MyGoodsBean();
         bean.setRoleid(rs.getInt("user_id"));
         bean.setNum(rs.getInt("num"));
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setPrice(rs.getInt("price"));
         bean.setBuy_price(rs.getInt("price"));
         bean.setLevel(rs.getInt("level"));
         bean.setType(rs.getInt("type"));
         bean.setHs_price(rs.getInt("hs_price"));
         bean.setAdd_hp(rs.getInt("add_hp"));
         bean.setAdd_mp(rs.getInt("add_mp"));
         bean.setAdd_hp_rate(rs.getInt("add_hp_rate"));
         bean.setAdd_mp_rate(rs.getInt("add_mp_rate"));
         bean.setState(rs.getInt("state"));
         bean.setWeight(rs.getInt("weight"));
 
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
 
         bean.setPic(rs.getInt("pic"));
         bean.setAtt(rs.getInt("att"));
 
         bean.setPresent(rs.getInt("present"));
 
         bean.setBd_num(rs.getInt("bd_num"));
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
     return bean;
   }
 
   public static int[] getMyShouyaohuCount(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int[] aa = new int[2];
     MyGoodsBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select a.num from xiyou_user_goods as a,xiyou_goods as b where a.user_id = ? and (a.goodsid = 68 or a.goodsid = 153) and a.goodsid = b.id");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         aa[0] += rs.getInt("num");
       }
       pstmt.close();
       rs.close();
       pstmt = con.prepareStatement("select a.num from xiyou_user_goods as a,xiyou_goods as b where a.user_id = ? and a.goodsid = 69 and a.goodsid = b.id");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       while (rs.next())
         aa[1] += rs.getInt("num");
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
     return aa;
   }
 
   public static boolean updateUserGoods(int user_id, int goodsid, int num, String sql)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, num);
       pstmt.setInt(2, user_id);
       pstmt.setInt(3, goodsid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean updateUserGoodsJ(int user_id, int goodsid, int num)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_USER_GOODS_NUM_J);
       pstmt.setInt(1, num);
       pstmt.setInt(2, user_id);
       pstmt.setInt(3, goodsid);
       pstmt.setInt(4, num);
       int r = pstmt.executeUpdate();
 
       if (r == 0)
         return false;
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return false;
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
     return true;
   }
 
   public static boolean deleteUserGoods(int role_id, int goodsid, int count)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_USER_GOODS);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, goodsid);
       pstmt.setInt(3, count);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean insertUserGoods(int role_id, int typeid, int goodsid, int num)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_USER_GOODS);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, typeid);
       pstmt.setInt(3, goodsid);
       pstmt.setInt(4, num);
       pstmt.executeUpdate();
     } catch (Exception e) {
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static ArrayList<MyGoodsBean> getUserSellGoodsList(int userid, int shop_type, int site)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.id,A.name,A.price,A.level,C.num from xiyou_goods as A,xiyou_shop_goods as B,xiyou_user_goods as C where A.type<>7 and A.id =B.goods_id and A.id=C.goodsid and   B.site_id=? and C.user_id=? and B.shop_type=? ");
 
       pstmt.setInt(1, site);
       pstmt.setInt(2, userid);
       pstmt.setInt(3, shop_type);
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MyGoodsBean bean = new MyGoodsBean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setPrice(rs.getInt("price"));
         bean.setBuy_price(rs.getInt("price"));
         bean.setNum(rs.getInt("num"));
 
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
 
   public static ArrayList<Order_Bean> getOrderList(int gid, int site, int price, int otype)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (otype == 0) {
         pstmt = con.prepareStatement("select user_id,(count-cj_count) as cun ,creation_date from xiyou_bourse_order_buy_goods where site_id=? and goods_id=? and price=? and state<2  ");
       }
       else {
         pstmt = con.prepareStatement("select user_id,(count-cj_count) as cun ,creation_date from xiyou_bourse_order_sell_goods where site_id=? and goods_id=? and price=? and state<2  ");
       }
 
       pstmt.setInt(1, site);
       pstmt.setInt(2, gid);
       pstmt.setInt(3, price);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Order_Bean order = new Order_Bean();
         order.setGoods_id(gid);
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
 
   public static boolean saveLog_Goods(int uid, int gid, int count, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_GOODS_LOGS);
       pstmt.setInt(1, uid);
       pstmt.setInt(2, gid);
       pstmt.setInt(3, count);
       pstmt.setInt(4, type);
 
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean saveErr_Log_Goods(int uid, int gid, int count, int user_count)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_GOODS_ERR_LOGS);
       pstmt.setInt(1, uid);
       pstmt.setInt(2, gid);
       pstmt.setInt(3, count);
       pstmt.setInt(4, user_count);
 
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean saveLog_Gold(int uid, int gold, int type, int gid, int count, int surplus_gold)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_GOLD_LOGS);
       pstmt.setInt(1, uid);
       pstmt.setInt(2, gold);
       pstmt.setInt(3, type);
       pstmt.setInt(4, gid);
       pstmt.setInt(5, count);
       pstmt.setInt(6, surplus_gold);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean saveLog_Money(int uid, int money, int type, int gid, int count, int surplus_money)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_MONEY_LOGS);
       pstmt.setInt(1, uid);
       pstmt.setInt(2, money);
       pstmt.setInt(3, type);
       pstmt.setInt(4, gid);
       pstmt.setInt(5, count);
       pstmt.setInt(6, surplus_money);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static int getD11BackGoldNum(int roleid, String start, String end)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_D11_USE_GOLD);
       pstmt.setInt(1, roleid);
       pstmt.setString(2, start);
       pstmt.setString(3, end);
       rs = pstmt.executeQuery();
       if (rs.next())
         rtn = rs.getInt("gold");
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
     return rtn;
   }
 
   public static boolean saveLog_FJ(int uid, int c_id, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_FJ_LOGS);
       pstmt.setInt(1, uid);
       pstmt.setInt(2, c_id);
       pstmt.setInt(3, type);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean saveLog_Arming(int uid, int a_id, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_ARMING_LOGS);
       pstmt.setInt(1, uid);
       pstmt.setInt(2, a_id);
       pstmt.setInt(3, type);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static void day_Check_Sys_Order()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     PreparedStatement pstmt2 = null;
     ResultSet rs2 = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.site_id ,A.goods_id,A.shop_type ,B.price,B.hs_price from xiyou_shop_goods as A,xiyou_goods as B where A.goods_id=B.id  and B.state=1 ");
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         int site_id = rs.getInt("site_id");
         int goods_id = rs.getInt("goods_id");
         int shop_type = rs.getInt("shop_type");
         int price = rs.getInt("price");
         int hs_price = rs.getInt("hs_price");
         try
         {
           pstmt2 = con.prepareStatement("select A.id as a_id,B.id as b_id, A.count as a_count,A.cj_count as a_cj_count,B.count as b_count,B.cj_count as b_cj_count,A.price as a_price ,B.price as b_price from xiyou_bourse_order_buy_goods as A,xiyou_bourse_order_sell_goods as B where A.user_id=B.user_id and A.user_id=? and A.site_id=B.site_id and A.site_id=? and A.goods_id=B.goods_id and A.goods_id=? and A.shop_type=B.shop_type and A.shop_type=? ");
 
           pstmt2.setInt(1, 1000);
           pstmt2.setInt(2, site_id);
           pstmt2.setInt(3, goods_id);
           pstmt2.setInt(4, shop_type);
           rs2 = pstmt2.executeQuery();
 
           if (rs2.next())
           {
             int a_id = rs2.getInt("a_id");
             int b_id = rs2.getInt("b_id");
             int a_count = rs2.getInt("a_count");
             int a_cj_count = rs2.getInt("a_cj_count");
             int b_count = rs2.getInt("b_count");
             int b_cj_count = rs2.getInt("b_cj_count");
             int a_price = rs2.getInt("a_price");
             int b_price = rs2.getInt("b_price");
 
             if ((a_count - a_cj_count < 150000) || (a_price != hs_price)) {
               updateSysOrder(a_id, a_count + 150000, hs_price, 1);
             }
             if ((b_count - b_cj_count < 150000) || (b_price != price)) {
               updateSysOrder(b_id, b_count + 150000, price, 2);
             }
 
           }
           else
           {
             create_order(1000, site_id, goods_id, 150000, hs_price, 1, 0, shop_type);
             create_order(1000, site_id, goods_id, 150000, price, 2, 0, shop_type);
           }
         }
         catch (Exception e) {
           e.printStackTrace();
           try
           {
             rs2.close();
           } catch (Exception localException1) {
           }
           try {
             pstmt2.close();
           }
           catch (Exception localException2)
           {
           }
         }
         finally
         {
           try
           {
             rs2.close();
           } catch (Exception localException3) {
           }
           try {
             pstmt2.close();
           }
           catch (Exception localException4) {
           }
         }
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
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
     finally
     {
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
     }
   }
 
   public static void updateSysOrder(int order_id, int count, int price, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 1)
         pstmt = con.prepareStatement("update xiyou_bourse_order_buy_goods set state=1 ,count=?,price=? where id=?");
       else {
         pstmt = con.prepareStatement("update xiyou_bourse_order_sell_goods set state=1 ,count=?,price=? where id=?");
       }
 
       pstmt.setInt(1, count);
       pstmt.setInt(2, price);
       pstmt.setInt(3, order_id);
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
 
   public static MyBagBean getMyBag(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MyBagBean mbb = new MyBagBean();
     mbb.setRole_id(roleid);
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ROLE_BAG);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         mbb.setBag_big_Date(rs.getTimestamp("bag_big_time"));
         mbb.setBag_Date(rs.getTimestamp("bag_time"));
         mbb.setBag_lvxing_Date(rs.getTimestamp("lvxingzhe_bag_time"));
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
     return mbb;
   }
 
   public static int do_Use_Bag(int user_id, int gid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int r = 1;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       try {
         pstmt = con.prepareStatement(INSERT_ROLE_BAG);
         pstmt.setInt(1, user_id);
         pstmt.executeUpdate();
         pstmt.close();
       } catch (Exception e) {
         pstmt.close();
       }
 
       if (gid == 108)
         pstmt = con.prepareStatement("update xiyou_player_bag set bag_big_time=now() where role_id=?");
       else if (gid == 109) {
         pstmt = con.prepareStatement("update xiyou_player_bag set bag_time=now() where role_id=?");
       } else if (gid == 503) {
           pstmt = con.prepareStatement("update xiyou_player_bag set lvxingzhe_bag_time=now() where role_id=?");
         }
 
       pstmt.setInt(1, user_id);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -1;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return r;
   }
 
   public static HeadBean getHeadsById(int id) {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HeadBean bean = null;
     try {
       conn = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = conn.prepareStatement("select * from xiyou_heads where id=?");
       ps.setInt(1, id);
       rs = ps.executeQuery();
       while (rs.next()) {
         bean = new HeadBean();
         bean.setId(rs.getInt("id"));
         bean.setPic(Tools.getString_ISO_8859_1_to_gbk(rs.getString("pic")));
         bean.setSex(rs.getInt("sex"));
         bean.setZz(rs.getInt("zz"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         conn.close();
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
         ps.close();
       } catch (Exception localException5) {
       }
       try {
         conn.close();
       } catch (Exception localException6) {
       }
     }
     return bean;
   }
 
   public static ArrayList<HeadBean> getHeadsBySex(int sex)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id,sex,pic,descr from xiyou_heads where sex=?");
 
       pstmt.setInt(1, sex);
 
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         HeadBean bean = new HeadBean();
 
         bean.setId(rs.getInt("id"));
         bean.setPic(Tools.getString_ISO_8859_1_to_gbk(rs.getString("pic")));
         bean.setSex(rs.getInt("sex"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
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
 
   public static ArrayList<HeadBean> getHeadsBySexNew(int sex, int zz)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id,sex,pic,descr from xiyou_heads where sex=? and zz=?");
       pstmt.setInt(1, sex);
 
       pstmt.setInt(2, zz);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         HeadBean bean = new HeadBean();
 
         bean.setId(rs.getInt("id"));
         bean.setPic(Tools.getString_ISO_8859_1_to_gbk(rs.getString("pic")));
         bean.setSex(rs.getInt("sex"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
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
 
   public static ArrayList<HeadBean> getZZHeadsBySex(int sex)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id,sex,pic,descr from xiyou_heads where sex=?");
 
       pstmt.setInt(1, sex);
 
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         HeadBean bean = new HeadBean();
 
         bean.setId(rs.getInt("id"));
         bean.setPic(Tools.getString_ISO_8859_1_to_gbk(rs.getString("pic")));
         bean.setSex(rs.getInt("sex"));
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
 
   public static int change_head(int user_id, String pic)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int r = 1;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update `xiyou_user_role` set header=? where id=?");
       pstmt.setString(1, Tools.getString_gbk_to_iso(pic));
       pstmt.setInt(2, user_id);
       pstmt.executeUpdate();
       pstmt.close();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -1;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return r;
   }
 
   public static boolean check_Task_LastTime_60Min()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_TASK_LT_60MIN);
       rs = pstmt.executeQuery();
       if ((rs.next()) && 
         (rs.getInt("c") > 0) && (rs.getInt("day_scboy_index") < 10)) {
         return true;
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
     return false;
   }
 
   public static int check_Task_SCBOY_INDEX()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_TASK_SCBOY_INDEX);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getInt("day_scboy_index");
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
 
   public static boolean updateTaskTime_60Min()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_TASK_TIME_60MIN);
 
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean updateTaskTime_SCBOY_CLEAR()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_TASK_SCBOY_CLEAR);
 
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static void clear_SCBOY_LIST()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CLEAR_SCBOY_LIST);
 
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
       catch (Exception localException4) {
       }
     }
   }
 
   public static void add_SCBOY_LIST(int user_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(ADD_SCBOY_LIST);
       pstmt.setInt(1, user_id);
 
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
 
   public static Hashtable<Integer, Integer> sel_SCBOY_LIST()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Hashtable rtnHT = new Hashtable();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_SCBOY_LIST);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         int id = rs.getInt("user_id");
         rtnHT.put(new Integer(id), new Integer(id));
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
     return rtnHT;
   }
 
   public static boolean checkUser_Has_yllh_log(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_HAS_YLLH);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return true;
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
     return false;
   }
 
   public static void add_yllh_log(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(ADD_YLLH_LOG);
       pstmt.setInt(1, user_id);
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
       catch (Exception localException4) {
       }
     }
   }
 
   public static int getPoShuiXingFuTime(int user_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     int time = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select time from xiyou_poshuijie where role_id=" + user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         time = rs.getInt(1);
         pstmt = con.prepareStatement("update xiyou_poshuijie set time=time+1 where role_id=" + user_id);
         pstmt.executeUpdate();
       } else {
         time = 1;
         pstmt = con.prepareStatement("insert into xiyou_poshuijie(role_id,time) values(" + user_id + ",1)");
         pstmt.executeUpdate();
       }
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
     return time;
   }
 
   public static int getPoShuiCaiFuTime(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     int time = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select time from xiyou_poshuijie2 where role_id=" + user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         time = rs.getInt(1);
         pstmt = con.prepareStatement("update xiyou_poshuijie2 set time=time+1 where role_id=" + user_id);
         pstmt.executeUpdate();
       } else {
         time = 1;
         pstmt = con.prepareStatement("insert into xiyou_poshuijie2(role_id,time) values(" + user_id + ",1)");
         pstmt.executeUpdate();
       }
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
     return time;
   }
 
   public static int getkangnaixinTime(int user_id, int chaxunflag, int day)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int time = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select time from xiyou_kangnaixin where roleid=" + user_id + " and day=" + day);
       rs = pstmt.executeQuery();
       if (chaxunflag == 1) {
         if (rs.next()) {
           time = rs.getInt(1);
           if (time < 3) {
             pstmt = con.prepareStatement("update xiyou_kangnaixin set time=time+1 where roleid=" + user_id + " and day=" + day);
             pstmt.executeUpdate();
           }
         }
         else {
           time = 1;
           pstmt = con.prepareStatement("insert into xiyou_kangnaixin(roleid,day,time) values(" + user_id + "," + day + ",1)");
           pstmt.executeUpdate();
         }
       }
       else if (rs.next()) {
         time = rs.getInt(1);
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
     return time;
   }
 
   public static int updatePoShuiTime()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     int time = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_poshuijie2 set time=0");
       pstmt.executeUpdate();
       pstmt = con.prepareStatement("update xiyou_poshuijie set time=0");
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
       } catch (Exception localException4) {
       }
     }
     return time;
   }
 
   public static boolean can_Buy_Goods(int gid, int site)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT * from xiyou_shop_goods as A ,xiyou_goods as B where A.goods_id=B.id and B.type<>7 and A.site_id=? and A.goods_id=? ");
 
       pstmt.setInt(1, site);
       pstmt.setInt(2, gid);
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         return true;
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
     return false;
   }
 
    public static boolean check_duihuan_time(int userid) {
	     Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     
	     try {
	       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
	       
	       pstmt = con.prepareStatement("select * from xiyou_check_time where role_id= " + userid);
	       rs = pstmt.executeQuery();
	       if (rs.next()) {
	         if (rs.getInt("time1") < 20) {
	           pstmt = con.prepareStatement("update xiyou_check_time set time1=time1+1 where role_id=" + userid);
	           pstmt.executeUpdate();
	         } else {
	           
	           return false;
	         } 
	       } else {
	         pstmt = con.prepareStatement("insert into xiyou_check_time(role_id) values(" + userid + ")");
	         pstmt.executeUpdate();
	       } 
	 
	       
	       return true;
	     } catch (Exception e) {
	       e.printStackTrace();
	     } finally {
	       try {
	         rs.close();
	       } catch (Exception exception) {}
	       
	       try {
	         pstmt.close();
	       } catch (Exception exception) {}
	       
	       try {
	         con.close();
	       } catch (Exception exception) {}
	     } 
	 
	     
	     return false;
	   }
 
   public static boolean check_buy_role(int userid) {
	     Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     
	     try {
	       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
	       
	       pstmt = con.prepareStatement("select * from xiyou_check_time where role_id= " + userid);
	       rs = pstmt.executeQuery();
	       if (rs.next()) {
	         if (rs.getInt("time2") < 20) {
	           pstmt = con.prepareStatement("update xiyou_check_time set time2=time2+1 where role_id=" + userid);
	           pstmt.executeUpdate();
	         }
	         else {
	           
	           return false;
	         } 
	       } else {
	         pstmt = con.prepareStatement("insert into xiyou_check_time(role_id) values(" + userid + ")");
	         pstmt.executeUpdate();
	       } 
	 
	       
	       return true;
	     } catch (Exception e) {
	       e.printStackTrace();
	     } finally {
	       try {
	         rs.close();
	       } catch (Exception exception) {}
	       
	       try {
	         pstmt.close();
	       } catch (Exception exception) {}
	       
	       try {
	         con.close();
	       } catch (Exception exception) {}
	     } 
	 
	     
	     return false;
	   }
 
   public static int getUserSuiPianLog(int roleid, int day)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String sqlStr = "select count(a.goods_id) as n from xiyou_log_goods as a ,xiyou_goods as b where a.user_id = ? and a.count=1 and a.type=6 and a.goods_id = b.id and b.type = 8 ";
 
     if (day == 1) {
       sqlStr = sqlStr + "and to_days(a.creation_date) >= to_days(now()) and to_days(a.creation_date) <= (to_days(now())+1)";
     }
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(sqlStr);
 
       pstmt.setInt(1, roleid);
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         count = rs.getInt("n");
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
     return count;
   }
 
   public static int getUserLogGoods(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select count(goods_id) as a from xiyou_log_goods where user_id=? and goods_id>=362 and goods_id<=366 and count=1 and to_days(creation_date) >= to_days(now()) and to_days(creation_date) <=(to_days(now())+1)");
 
       pstmt.setInt(1, roleid);
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         count = rs.getInt("a");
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
     return count;
   }
 
   public static void addGood_logs(int fuserid, int toroleid, int gid, int gmId, int count)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_log_goods_zs(from_user,to_user,goods_id, count, managerid,creation_date)values( ?, ?, ?, ?, ?,now())");
 
       pstmt.setInt(1, fuserid);
       pstmt.setInt(2, toroleid);
       pstmt.setInt(3, gid);
       pstmt.setInt(4, count);
       pstmt.setInt(5, gmId);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         pstmt.close();
       }
       catch (Exception localException1)
       {
       }
       try
       {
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
       }
       catch (Exception localException3)
       {
       }
       try
       {
         con.close();
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static boolean check_religion_token()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     boolean result = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select count(*) as a from xiyou_present_logs where type=9");
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         count = rs.getInt("a");
       }
 
       if (count <= 10)
         result = true;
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
     return result;
   }
 
   public static boolean check_religion_token_by_user(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean result = true;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from xiyou_present_logs where roleid = ? and type = 9");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         result = false;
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
     return result;
   }
 
   public static boolean check_user_religion_token(int userId)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean result = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select  * from xiyou_user_goods where user_id = ? and goodsid =400");
       pstmt.setInt(1, userId);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         result = true;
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
     return result;
   }
 
   public static boolean isFirstBangding(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select  * from xiyou_log_money where user_id = ? and type =110");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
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
     catch (Exception localException12) {
     }
     return false;
   }
 
   public static int createTempGoodsInfo(int roleid, int goods)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("INSERT INTO temp_goods VALUE(?,?,NOW())");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, goods);
       re = pstmt.executeUpdate();
     }
     catch (Exception e) {
       System.out.println("roleid:" + roleid + "/goods:" + goods);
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
     return re;
   }
 
   public static void deleteTempGoodsInfo(int roleid, int goods)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from temp_goods where roleid=? and goodsid=?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, goods);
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
 
   public static void clearTempGoodsInfo()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("DELETE FROM temp_goods WHERE TIME < (CURRENT_TIMESTAMP() + INTERVAL -10 MINUTE)");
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
 
   public static ArrayList<SkyGoldLogs> skyGoldLogs(int user_id, String start, String end)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     SkyGoldLogs bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select a.gold,c.name,a.creation_date from sanguo_log_gold as a,sanguo_user_role as b, sanguo_log_type as c where b.user_id=? and a.user_id = b.id and c.is_gold=1 and c.type = a.type and a.creation_date>? and a.creation_date<? order by a.creation_date");
 
       pstmt.setInt(1, user_id);
       pstmt.setString(2, start);
       pstmt.setString(3, end);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new SkyGoldLogs();
         bean.setGold(rs.getInt("gold"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setCreation_date(rs.getString("creation_date"));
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.GoodsDAO
 * JD-Core Version:    0.6.2
 */