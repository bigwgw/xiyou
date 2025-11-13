 package com.game.xiyou.db;
 
 import com.game.xiyou.HDUtil;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ActTimeBean;
 import com.game.xiyou.bean.FunctionState;
 import com.game.xiyou.bean.HDNpcBean;
 import com.game.xiyou.bean.HDNpcInfoBean;
 import com.game.xiyou.bean.HDPhoneBean;
 import com.game.xiyou.bean.HDPhoneFlow;
 import com.game.xiyou.bean.HDPlayerBless;
 import com.game.xiyou.bean.HDPrizeBean;
 import com.game.xiyou.bean.HDRewardBean;
 import com.game.xiyou.bean.HDSwitchBean;
 import com.game.xiyou.bean.HD_User_Bean;
 import com.game.xiyou.bean.HD_User_Log;
 import com.game.xiyou.bean.PayBackGoldBean;
 import com.game.xiyou.bean.SF_TD_RelationBean;
 import com.game.xiyou.bean.TPMainBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.hd.HD;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HDLogic;
 import com.game.xiyou.mtk.bean.YDCard_Info;
 import com.game.xiyou.mtk.logic.MTK_Util;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.sql.Timestamp;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.Hashtable;
 
 public class HDDAO
 {
   private static final String INSERT_USER_PHONE_INFO = "insert into xiyou_hd_user_phone (role_id ,phone, state ,creation_date ,update_date)values (? ,?,0 ,now(),now())";
   private static final String SELECT_USER_PHONE_INFO = "select * from xiyou_hd_user_phone where role_id = ?";
   private static final String UPDATE_USER_PHONE_STATE = "update xiyou_hd_user_phone set state = 1 where role_id = ?";
   private static final String SELECT_PHONE_LOGS_NUM = "select count(skyid) as c from xiyou_hd_phone_logs";
   private static final String INSERT_PHONE_LOGS = "insert into xiyou_hd_phone_logs (skyid ,sub_id,role_id ,phone ,name , sub_name ,creation_date ,update_date)values (? ,? ,?,?,?,?,now(),now())";
   private static final String SELECT_PHONE_INFO_BY_SKYID = "select * from xiyou_hd_phone_logs where skyid = ?";
   private static final String SELECT_PHONE_INFO_BY_PHONE = "select skyid from xiyou_hd_phone_logs where phone = ?";
   private static final String SELECT_PHONE_LOGS_MSG = "select * from xiyou_hd_phone_msg order by creation_date desc ";
   private static final String INSERT_PHONE_LOGS_MSG = "insert into xiyou_hd_phone_msg (skyid ,sub_id,role_id ,phone ,name , sub_name ,message,creation_date)values (? ,? ,?,?,?,?,?,now())";
   private static final String SELECT_PHONE_LOGS_MSG_BY_SUBID = "select * from xiyou_hd_phone_msg where sub_id = ?";
   private static final String SELECT_PHONE_PRIZE_NUM = "select num from xiyou_hd_phone_prize ";
   private static final String UPDATE_PHONE_PRIZE_NUM = "update xiyou_hd_phone_prize set num = num - 1 where num > 0 ";
   private static String SEL_FREE_KB_CARD_LOG = "select id from `xiyou_kbcard_cj` where skyid=? ";
   private static String SEL_ALL_KB_CARD_COUNT = "select count(id) as c from `xiyou_kbcard_cj`";
   private static String INSERT_KB_CARD = " insert into `xiyou_kbcard_cj`(skyid,sub_id,role_id,sub_name,name,creation_date)values(?,?,?,?,?,now())";
   private static String INSERT_HD_PRESENT_LOGS = " insert into `xiyou_hd_present_logs`(skyid,sub_id,role_id,sub_name,name,type,creation_date)values(?,?,?,?,?,?,now())";
 
   private static String SEL_FREE_MP_CARD_LOG = "select id from `xiyou_mpcard_cj` where skyid=? ";
   private static String SEL_MP_CZCARD_INFO = " select id,cardnum,cardpwd,state from `xiyou_mpcard_cj` where skyid=? and role_id=? ";
   private static String SEL_CJ_MP_CARD_COUNT = "select count(id) as c from `xiyou_mpcard_cj` where state=0 ";
   private static String UPDATE_FREE_MP5_CARD_LOG = "update `xiyou_mpcard_cj` set skyid=? ,sub_id=?, role_id=? ,sub_name=?,name=? ,update_date=now() ,state=1 where skyid=0 and state=0 limit 1";
   private static String UPDATE_FREE_MP5_CARD_STATE = "update `xiyou_mpcard_cj` set state=? where skyid=? and role_id=? and sub_id=?";
   private static String SEL_MP_CARD_PAY_STATE = "select state from xiyou_pay where userid = ? and cardnum = ?";
   private static final String SELECT_MASTER_TIME = "select now() as t";
   private static final String SEL_FREE_SEND_GOLD_COUNT = "select count(id) as c from `xiyou_gold_ms` where skyid=0 and `day`= ? and `date`=?";
   private static final String SEL_FREE_GET_SEND_GOLD = "select id from `xiyou_gold_ms` where skyid = ?";
   private static final String SEL_FREE_GET_SEND_GOLD_USER_INFO = "select role_id,name,sub_name from `xiyou_gold_ms` where skyid = ?";
   private static final String UPDATE_FREE_GOLD_BRICK = "update `xiyou_gold_ms` set skyid=? ,sub_id=?, role_id=? ,sub_name=?,name=? ,update_date=now() where skyid=0 and `day` = ? and `date`=? limit 1";
   private static final String SEL_GET_GOLD_USER_LIST = "select sub_name,name FROM `xiyou_gold_ms` where  role_id>0 and `day` = ? and `date`= ? ";
   private static final String SELECT_HD_PRIZE = "select * from xiyou_hd_prize where act_id = ? and type = ?";
   private static final String SELECT_ACT_TIME = "select * from xiyou_hd_time where act_id = ?";
   private static final String SELECT_HD_PRIZE_LIST = "select a.* ,b.name from  xiyou_hd_prize as a ,xiyou_hd_state as b where a.act_id = ? and a.act_id = b.id";
   public static final String SELECT_HD_PRIZE_BY_ID = "select * from xiyou_hd_prize where id = ? ";
   public static final String SELECT_HD_PRIZE_BY_ACTID = "select * from xiyou_hd_prize where act_id = ? and status = 1";
   private static final String SEL_CJ_JINQUAN_CARD_COUNT = "select count(id) as c from `xiyou_hd_jinquan_cj` where state=0 ";
   private static final String SEL_JINQUAN_CZCARD_INFO = " select id,cardnum,cardpwd,state from `xiyou_hd_jinquan_cj` where skyid=? and role_id=? ";
   private static final String SEL_FREE_JINQUAN_CARD_LOG = "select id from `xiyou_hd_jinquan_cj` where skyid=? ";
   private static final String UPDATE_FREE_JINQUAN_CARD_LOG = "update `xiyou_hd_jinquan_cj` set skyid=? ,sub_id=?, role_id=? ,sub_name=?,name=? ,update_date=now() ,state=1 where skyid=0 and state=0 limit 1";
   private static final String UPDATE_JIHUO_JINQUAN_STATE = "update `xiyou_hd_jinquan_cj` set state=2 where skyid=? ";
   private static final String SELECT_PLAYER_BM = "select id from xiyou_hd_jinquan_cj_bm where roleid = ?";
   private static final String INSERT_PLAYER_BM_LOGS = "insert into xiyou_hd_jinquan_cj_bm(roleid,creation_date)values(?,now())";
   private static final String INSERT_JINQUAN_CARD_LOG = "insert into `xiyou_hd_jinquan_cj` (skyid ,sub_id ,sub_name,role_id,name ,creation_date)values(?,?,?,?,?,now())";
   private static final String INSERT_PLAYER_PHONE_FLOW = "insert into xiyou_hd_huafei_flow(sg_userid ,sub_id , sub_name ,role_id ,phone,state,creation_date)values (?,?,?,?,?,0,now())";
   private static final String SELECT_CJ_HD_FLOW = "select * from xiyou_hd_cj_flow where sg_userid = ? ";
   private static final String SEL_CJ_HD_FLOW_COUNT = "select count(1) as c from `xiyou_hd_cj_flow` where state = 1";
   private static final String INSERT_CJ_PHONE_FLOW = "insert into xiyou_hd_cj_flow(sg_userid ,sub_id , sub_name ,role_id ,phone,state,creation_date)values (?,?,?,?,?,0,now())";
   private static final String UPDATE_CJ_PHONE_FLOW = "update xiyou_hd_cj_flow set state = 1,update_date = now() where phone = ? and state = 0";
   private static final String INSERT_UPGAME_PRIZE_LOGS = "insert into xiyou_upgame_prize values (?)";
   private static final String SELECT_UPGAME_PRIZE_LOGS = "select * from xiyou_upgame_prize where skyid = ?";
   private static final String SELECT_UPGAME_PRIZE_NUM = "select Count(*) as n from xiyou_upgame_prize";
   private static final String Select_Relational = "select * from xiyou_hd_relational where teacher_id= ? and pupil_id =? ";
   private static final String Insert_Relational = "insert into xiyou_hd_relational values(?,?,?,?,now(),now())";
   private static final String Update_Relational = "update  xiyou_hd_relational set state =? ,updation_date=now() where teacher_id= ? and pupil_id =?  ";
   private static final String Update_RelationalReward = "update  xiyou_hd_relational set reward=?,updation_date=now() where teacher_id= ? and pupil_id =?  ";
   private static final String SELECT_REWARD_LOGS = "select type1,type2,type3,gold_con from `xiyou_hd_reward_logs` where `roleid` = ?  and type =? and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())";
   private static final String SELECT_REWARD_LOGS_COUNT = "select gold_con  as c from xiyou_hd_reward_logs where roleid = ? and type = ?";
   private static final String SELECT_REWARD_LOGS_COUNT_TODAY = "select gold_con as c from xiyou_hd_reward_logs where roleid = ? and type = ? and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())";
   private static final String SEL_CJ_HUAFEI_COUNT = "select count(sg_userid) as c from `xiyou_hd_cj_huafei` where state = 1";
   private static final String INSERT_CJHD_PLAYER_PHONE = "insert into xiyou_hd_cj_huafei(sg_userid ,sub_id , sub_name ,role_id ,name , phone,state,creation_date)values (?,?,?,?,?,?,0,now())";
   private static final String SELECT_CJHD_PLAYER_INFO = "select * from xiyou_hd_cj_huafei where sg_userid = ? and state !=4 ";
   private static final String SELECT_CJHD_PLAYER_INFO_BY_ROLEID = "select sg_userid from xiyou_hd_cj_huafei where sub_id = ? and role_id = ? and state = 0 ";
   private static final String UPDATE_CJHD_PLAYER_STATE = "update xiyou_hd_cj_huafei set state = ? where sg_userid = ? and state = 0";
   private static final String SELECT_CJHD_PLAYER_INFO_BY_PHONE = "select sg_userid from xiyou_hd_cj_huafei where phone = ? and state in(1,2)";
   private static String SELECT_USER_LJ_CARD = "select `user_id`,`num` from `sanguo_user_goods` where goodsid = ?";
 
   private static String SELECT_USER_INN_LJ_CARD = "select `user_id`,`count` from `xiyou_inn_user_goods` where goods_id = ?";
 
   private static String SELECT_SETTING_PAYBACKGOLD = "select * from xiyou_back_gold_card_setting order by id";
   private static String REPLACE_SETTING_PAYBACKGOLD = "replace into xiyou_back_gold_card_setting values (?,?,?)";
 
   private static String INSERT_PAYBACKGOLD_CARD = "insert into xiyou_back_gold_card(roleid, pay, gold, state, creation_date) values (?,?,?,0,now())";
   private static String SELECT_PAYBACKGOLD_CARD = "select * from xiyou_back_gold_card where roleid = ?";
   private static String SELECT_PAYBACKGOLD_CARD_BY_ID = "select * from xiyou_back_gold_card where id=? and roleid = ?";
   private static String UPDATE_PAYBACKGOLD_CARD_STATE = "update xiyou_back_gold_card set state = 1 where id=? and roleid=? and state=0";
   private static String DELETE_PAYBACKGOLD_CARD = "delete from xiyou_back_gold_card where date_sub(curdate(), INTERVAL 60 DAY) > date(creation_date)";
   private static String SELECT_PAYBACKGOLD_CARD_TODAY = "select * from xiyou_back_gold_card where roleid=? and TO_DAYS(creation_date) = TO_DAYS(NOW())";
 
   private static String INSERT_PAYBACKGOLD_CARD_LOG = "insert into xiyou_back_gold_card_log(id, roleid, pay, gold, creation_date) values (?,?,?,?,now())";
   private static String SELECT_PAYBACKGOLD_CARD_LOG = "select * from xiyou_back_gold_card_log where roleid = ?";
   private static String DELETE_PAYBACKGOLD_CARD_LOG = "delete from xiyou_back_gold_card_log where date_sub(curdate(), INTERVAL 60 DAY) > date(creation_date)";
 
   private static String SELECT_GBG_LOGS = "select * from xiyou_gold_back_gold where roleid = ?";
   private static String INSERT_GBG_LOGS = "insert into xiyou_gold_back_gold values(?,?,now());";
   private static String DELETE_GBG_LOGS = "delete from xiyou_gold_back_gold where date_sub(curdate(), INTERVAL 60 DAY) > date(creation_date)";
 
   private static String SELECT_PAYBACKGOLD_ALLGOLD_BY_RID = "select SUM(gold) from xiyou_back_gold_card where roleid = ?";
   public static final String SELECT_USER_GOLD_LOGS_BY_TYPE = "SELECT sum(gold) FROM  xiyou_log_gold where user_id = ? and type = ? and date_sub(curdate(), INTERVAL 30 DAY) <= date(creation_date)";
   public static final String SELECT_PAYBACKGOLD_CARD_NUM = "select roleid,count(*) as n from xiyou_back_gold_card group by roleid order by n desc limit 0,50";
   private static String SELECT_PAYGOLD_ALL_NUM = "SELECT SUM(money) FROM xiyou_pay where userid=? and state=1 and confirm_date>? and confirm_date<?";
   private static String SELECT_PAYBACKGOLD_CHANGE_SUM = "select SUM(pay) from xiyou_back_gold_card_log where roleid = ?";
   private static final String SELECT_TP_MAIN = "select * from xiyou_subarea_tp_main";
   private static final String INSERT_TP_MAIN = "insert into xiyou_subarea_tp_main values(?,?,0)";
   private static final String UPDATE_TP_MAIN = "update xiyou_subarea_tp_main set n=n+1 where id = ?";
   private static final String CLEAR_TP_MAIN = "delete from xiyou_subarea_tp_main";
   private static final String DELETE_TP_MAIN_BY_ID = "delete from xiyou_subarea_tp_main where id = ?";
   private static final String SELECT_ALL_CLOSE_SUBAREA = "select id,name from xiyou_sky_subarea_info where state<-70 order by id";
   private static final String SELECT_TP_WINER = "select name from xiyou_sky_subarea_info where state=? order by id limit 0,1";
   private static final String UPDATE_SUBAREA_STATE_BY_ID = "update xiyou_sky_subarea_info set state = ? where id=?";
   private static final String UPDATE_SUBAREA_STATE_BY_ID_65 = "update xiyou_sky_subarea_info set state = ? where id=?";
   private static final String UPDATE_SUBAREA_STATE_BY_STATE = "update xiyou_sky_subarea_info set state = ? where state=?";
   private static final String SELECT_TP_LOGS_BY_RID = "select * from xiyou_subarea_tp where roleid=?";
   private static final String INSERT_TP_LOGS = "insert into xiyou_subarea_tp values (?)";
   private static final String CLEAR_TP_LOGS = "delete from xiyou_subarea_tp";
 
   public static Boolean getFree_KB_Card(long skyid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean rtn = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_FREE_KB_CARD_LOG);
       pstmt.setLong(1, skyid);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn = true;
     }
     catch (Exception e) {
       e.printStackTrace();
       Boolean localBoolean = Boolean.valueOf(true); return localBoolean;
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
 
     return new Boolean(rtn);
   }
 
   public static int getAll_KB_Card_Count()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_ALL_KB_CARD_COUNT);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn = rs.getInt("c");
     }
     catch (Exception e) {
       e.printStackTrace();
       return -1;
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
 
     return rtn;
   }
 
   public static int insert_KB_Card(long skyid, int roleid, String name)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(INSERT_KB_CARD);
 
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, SanGuoUtil.getSubAreaId());
       pstmt.setInt(3, roleid);
       pstmt.setString(4, Tools.getString_gbk_to_iso(SanGuoUtil.getSubarea_Name()));
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
       rtn = pstmt.executeUpdate();
     }
     catch (Exception e) {
       return -9;
     } finally {
       closeDBConnect(con, pstmt, null);
     }
     return rtn;
   }
 
   public static int getkey(int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     String getkey = "select * from  xiyou_hd_key where roleid =? and type=?";
     int key = -1;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(getkey);
 
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
         key = rs.getInt("Serial");
       else
         key = 0;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
 
     return key;
   }
 
   public static int getkey(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     String getkey = "select * from  xiyou_hd_key where roleid =?";
     int key = -1;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(getkey);
 
       pstmt.setInt(1, roleid);
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
         key = rs.getInt("Serial");
       else
         key = 0;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
 
     return key;
   }
 
   public static int is_key(int key) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String getroleid_by_key = "select * from  xiyou_hd_key where Serial =? ";
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(getroleid_by_key);
 
       pstmt.setInt(1, key);
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn = 1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
 
     return rtn;
   }
 
   public static int getroleid_by_key(int key, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String getroleid_by_key = "select roleid from  xiyou_hd_key where Serial =? and type=?";
     int roleid = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(getroleid_by_key);
 
       pstmt.setInt(1, key);
 
       pstmt.setInt(2, type);
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
         roleid = rs.getInt("roleid");
     }
     catch (Exception e)
     {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
 
     return roleid;
   }
 
   public static ArrayList<Integer[]> getallrole_key(int key, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = null;
     String getkey = "select roleid,state from  xiyou_hd_key where Serial =? and type=?";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(getkey);
 
       pstmt.setInt(1, key);
 
       pstmt.setInt(2, type);
 
       rs = pstmt.executeQuery();
 
       list = new ArrayList();
       while (rs.next()) {
         Integer[] in = new Integer[2];
         in[0] = Integer.valueOf(rs.getInt("roleid"));
         in[1] = Integer.valueOf(rs.getInt("state"));
         list.add(in);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
 
     return list;
   }
 
   public static int get10000card() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     String getkey = "select count(*) as count from  xiyou_hd_key where type=3";
     int count = 20000;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(getkey);
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
         count = rs.getInt("count");
     }
     catch (Exception e)
     {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
 
     return count;
   }
 
   public static int insert_key(int roleid, int key, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     String insert_key = "insert into   xiyou_hd_key values(?,?,?,0,now()) ";
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(insert_key);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, key);
       pstmt.setInt(3, type);
       pstmt.executeUpdate();
       rtn = 1;
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, null);
     }
     return rtn;
   }
 
   public static void update_key(int roleid, int key, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     String insert_key = "update  xiyou_hd_key  set type =?  where roleid=? and Serial =? ";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(insert_key);
       pstmt.setInt(1, type);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, key);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, null);
     }
   }
 
   public static int update_key(int roleid, int key)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     String update_key = "update  xiyou_hd_key  set state =1  where roleid=? and Serial =? ";
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(update_key);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, key);
       pstmt.executeUpdate();
       rtn = 1;
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, null);
     }
 
     return rtn;
   }
 
   public static SF_TD_RelationBean getRelation(int shifuid, int tudiid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SF_TD_RelationBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_hd_relational where teacher_id= ? and pupil_id =? ");
       pstmt.setInt(1, shifuid);
       pstmt.setInt(2, tudiid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SF_TD_RelationBean();
         bean.setShifuid(rs.getInt("teacher_id"));
         bean.setTudiid(rs.getInt("pupil_id"));
         bean.setState(rs.getInt("state"));
         bean.setReward(rs.getInt("reward"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setUpdation_date(rs.getString("updation_date"));
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static int insertRelation(int shifuid, int tudiid, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_hd_relational values(?,?,?,?,now(),now())");
       pstmt.setInt(1, shifuid);
       pstmt.setInt(2, tudiid);
       pstmt.setInt(3, state);
       pstmt.setInt(4, 0);
       pstmt.executeUpdate();
     } catch (Exception e) {
       return 0;
     } finally {
       closeDBConnect(con, pstmt, null);
     }
     return 1;
   }
 
   public static int updateRelation(int shifuid, int tudiid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update  xiyou_hd_relational set state =? ,updation_date=now() where teacher_id= ? and pupil_id =?  ");
       pstmt.setInt(1, state);
       pstmt.setInt(2, shifuid);
       pstmt.setInt(3, tudiid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       return 0;
     } finally {
       closeDBConnect(con, pstmt, null);
     }
     return 1;
   }
 
   public static int updateRelationReward(int shifuid, int tudiid, int reward) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update  xiyou_hd_relational set reward=?,updation_date=now() where teacher_id= ? and pupil_id =?  ");
       pstmt.setInt(1, reward);
       pstmt.setInt(2, shifuid);
       pstmt.setInt(3, tudiid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       return 0;
     } finally {
       closeDBConnect(con, pstmt, null);
     }
     return 1;
   }
 
   public static HD_User_Bean getHDUserInfoBySkyID(long skyid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HD_User_Bean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select sub_id,name,sub_name from `xiyou_kbcard_cj` where skyid = ?");
       pstmt.setLong(1, skyid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new HD_User_Bean();
         bean.setSub_id(rs.getInt("sub_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setSubName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("sub_name")));
       }
     } catch (Exception e) {
       e.printStackTrace();
       return null;
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static HD_User_Log getHDUserInfoBySkyIDAndType(long skyid, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HD_User_Log bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select sub_id , sub_name , name from xiyou_hd_present_logs where type = ? and skyid = ? ");
       pstmt.setInt(1, type);
       pstmt.setLong(2, skyid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new HD_User_Log();
         bean.setSub_id(rs.getInt("sub_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setSubName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("sub_name")));
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static boolean exitHDPresentBySkyID(long skyid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select id from xiyou_hd_present_logs where type = ? and skyid = ? ");
       pstmt.setInt(1, type);
       pstmt.setLong(2, skyid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return true;
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return true;
     }
     finally
     {
       closeDBConnect(con, pstmt, rs); } closeDBConnect(con, pstmt, rs);
 
     return false;
   }
 
   public static int insert_HD_Presert_logs(long skyid, int roleid, String name, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(INSERT_HD_PRESENT_LOGS);
 
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, SanGuoUtil.getSubAreaId());
       pstmt.setInt(3, roleid);
       pstmt.setString(4, Tools.getString_gbk_to_iso(SanGuoUtil.getSubarea_Name()));
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(6, type);
       rtn = pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     } finally {
       closeDBConnect(con, pstmt, null);
     }
     return rtn;
   }
 
   public static Boolean getFree_MP_Card(long skyid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean rtn = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_FREE_MP_CARD_LOG);
       pstmt.setLong(1, skyid);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn = true;
     }
     catch (Exception e) {
       e.printStackTrace();
       Boolean localBoolean = Boolean.valueOf(true); return localBoolean;
     }
     finally {
       closeDBConnect(con, pstmt, rs);
     }
 
     return Boolean.valueOf(rtn);
   }
 
   public static Boolean getFree_JinQuan_Card(long skyid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean rtn = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select id from `xiyou_hd_jinquan_cj` where skyid=? ");
       pstmt.setLong(1, skyid);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn = true;
     }
     catch (Exception e) {
       e.printStackTrace();
       Boolean localBoolean = Boolean.valueOf(true); return localBoolean;
     }
     finally {
       closeDBConnect(con, pstmt, rs);
     }
 
     return Boolean.valueOf(rtn);
   }
 
   public static YDCard_Info getMP_Card_info(long skyid, int roleid)
   {
     YDCard_Info rtn = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_MP_CZCARD_INFO);
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn = new YDCard_Info();
         rtn.setRoleid(roleid);
         rtn.setSkyid(skyid);
         rtn.setCardnum(rs.getString("cardnum"));
         rtn.setCardpwd(rs.getString("cardpwd"));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
 
     return rtn;
   }
 
   public static YDCard_Info getJinQuan_Card_info(long skyid, int roleid)
   {
     YDCard_Info rtn = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(" select id,cardnum,cardpwd,state from `xiyou_hd_jinquan_cj` where skyid=? and role_id=? ");
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn = new YDCard_Info();
         rtn.setRoleid(roleid);
         rtn.setSkyid(skyid);
         rtn.setCardnum(rs.getString("cardnum"));
         rtn.setCardpwd(rs.getString("cardpwd"));
         rtn.setState(rs.getInt("state"));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
 
     return rtn;
   }
 
   public static int getAll_MP_Card_Count()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_CJ_MP_CARD_COUNT);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn = rs.getInt("c");
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int getAll_JINQUAN_Card_Count()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select count(id) as c from `xiyou_hd_jinquan_cj` where state=0 ");
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn = rs.getInt("c");
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int do_GetFree_MP_Card(long skyid, int roleid, String name)
   {
     int r = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(UPDATE_FREE_MP5_CARD_LOG);
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
       pstmt.setInt(3, roleid);
       pstmt.setString(4, Tools.getString_gbk_to_iso(SanGuoUtil.SUBAREA_NAME));
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
       r = pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally {
       closeDBConnect(con, pstmt, null);
     }
 
     return r;
   }
 
   public static int do_GetFree_JinQuan_Card(long skyid, int roleid, String name)
   {
     int r = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("update `xiyou_hd_jinquan_cj` set skyid=? ,sub_id=?, role_id=? ,sub_name=?,name=? ,update_date=now() ,state=1 where skyid=0 and state=0 limit 1");
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
       pstmt.setInt(3, roleid);
       pstmt.setString(4, Tools.getString_gbk_to_iso(SanGuoUtil.SUBAREA_NAME));
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
       r = pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       closeDBConnect(con, pstmt, null);
     }
 
     return r;
   }
 
   public static int updateJiHuoJinQuanState(long skyid)
   {
     int r = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("update `xiyou_hd_jinquan_cj` set state=2 where skyid=? ");
       pstmt.setLong(1, skyid);
       r = pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       closeDBConnect(con, pstmt, null);
     }
 
     return r;
   }
 
   public static int update_MP5_card_state(long skyid, int roleid, int state)
   {
     int r = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(UPDATE_FREE_MP5_CARD_STATE);
       pstmt.setLong(1, state);
       pstmt.setLong(2, skyid);
       pstmt.setInt(3, roleid);
       pstmt.setInt(4, SanGuoUtil.SUBAREA_ID);
 
       r = pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally {
       closeDBConnect(con, pstmt, null);
     }
 
     return r;
   }
 
   public static int getMP_card_pay_state(int roleid, String cardnum) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 2;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SEL_MP_CARD_PAY_STATE);
       pstmt.setInt(1, roleid);
       pstmt.setString(2, cardnum);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn = rs.getInt("state");
     }
     catch (Exception e) {
       rtn = -1;
       e.printStackTrace();
     }
     finally {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static boolean insert_player_blessing(int roleid, String name, String content) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_hd_player_blessing (roleid , name , content ,state , creation_date) values (? , ? , ? ,0 ,now())");
 
       pstmt.setInt(1, roleid);
       pstmt.setString(2, Tools.getString_gbk_to_iso(name));
       pstmt.setString(3, Tools.getString_gbk_to_iso(content));
 
       if (pstmt.executeUpdate() == 1)
         return true;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, null); } closeDBConnect(con, pstmt, null);
 
     return false;
   }
 
   public static long getPlayerBlessingTime(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     long time = 0L;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select creation_date from xiyou_hd_player_blessing where roleid= ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         time = rs.getTimestamp("creation_date").getTime();
     }
     catch (Exception e)
     {
       time = 0L;
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return time;
   }
 
   public static void sendBlessMesToWorld() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String name = "";
     String content = "";
 
     label220: 
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_hd_player_blessing  where state = 0  order by creation_date asc limit 1");
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         int roleid = rs.getInt("roleid");
         name = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
         content = Tools.getString_ISO_8859_1_to_gbk(rs.getString("content"));
         if (roleid > 0) {
           pstmt = con.prepareStatement("update xiyou_hd_player_blessing set state = 1 where roleid = " + roleid);
           int rtn = pstmt.executeUpdate();
           if (rtn != 1) break label220;
           if ((!name.equals("")) && (!content.equals(""))) {
             ChatLogic.addAreaChat(1, roleid, name, "【爱情宣言】‘" + MTK_Util.filterString(content) + "’", 0, 0, "");
           }
         }
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally
     {
       closeDBConnect(con, pstmt, rs);
     }
   }
 
   public static ArrayList<HDPlayerBless> getAllPlayerBlessingList() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_hd_player_blessing order  by creation_date desc ");
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         HDPlayerBless bean = new HDPlayerBless();
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         bean.setRoleid(rs.getInt("roleid"));
         list.add(bean);
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return list;
   }
   public static HDPlayerBless getBlessMessage(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HDPlayerBless bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_hd_player_blessing where roleid= ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new HDPlayerBless();
         bean.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         bean.setCreation_date(rs.getTimestamp("creation_date").getTime());
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static ArrayList<Integer> getHDAreaIdList(int id, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select area_id from sanguo_hd_area where id = ? and state = ?");
       pstmt.setInt(1, id);
       pstmt.setInt(2, state);
       rs = pstmt.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt(1)));
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return list;
   }
 
   public static ArrayList<HDNpcInfoBean> getFunctionStateList(int siteid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select a.* ,b.* from xiyou_hd_state as a , xiyou_hd_npc_site as b where  a.npcid > 0 and a.state = 1 and b.type = 1 and b.site_id = ? and  a.id = b.act_id");
       pstmt.setInt(1, siteid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         HDNpcInfoBean bean = new HDNpcInfoBean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setState(rs.getInt("state"));
         bean.setDay1(rs.getInt("day1"));
         bean.setDay2(rs.getInt("day2"));
         bean.setNpcid(rs.getInt("npcid"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setPic(rs.getInt("b.pic"));
         bean.setNpc_x(rs.getInt("b.npc_x"));
         bean.setNpc_y(rs.getInt("b.npc_y"));
         list.add(bean);
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return list;
   }
 
   public static HDRewardBean getRewardLogs(int roleid, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HDRewardBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select type1,type2,type3,gold_con from `xiyou_hd_reward_logs` where `roleid` = ?  and type =? and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new HDRewardBean();
         bean.setType1(rs.getInt("type1"));
         bean.setType2(rs.getInt("type2"));
         bean.setType3(rs.getInt("type3"));
         bean.setGold_con(rs.getInt("gold_con"));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static int getPlayerRewardLogs(int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select gold_con  as c from xiyou_hd_reward_logs where roleid = ? and type = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         count = rs.getInt("c");
     }
     catch (Exception e) {
       count = -1;
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return count;
   }
 
   public static int getPlayerRewardLogsToday(int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select gold_con as c from xiyou_hd_reward_logs where roleid = ? and type = ? and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return rs.getInt("c");
     }
     catch (Exception e) {
       e.printStackTrace();
       return -1;
     } finally {
       closeDBConnect(con, pstmt, rs); } closeDBConnect(con, pstmt, rs);
 
     return 0;
   }
 
   public static int insertActivityBonus(int roleid, int gold, int month, int day, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select id from xiyou_hd_reward_logs where roleid = ?  and  type = ? and month = ? and day = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       pstmt.setInt(3, month);
       pstmt.setInt(4, day);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         pstmt = con.prepareStatement("update  xiyou_hd_reward_logs set gold_con = gold_con +" + gold + " where  roleid = " + roleid + " and type = " + type + " and month = " + month + " and day = " + day);
         rtn = pstmt.executeUpdate();
       }
       else
       {
         pstmt = con.prepareStatement("insert into xiyou_hd_reward_logs(roleid,gold_con,month,day,type ,creation_date) values(" + roleid + "," + gold + "," + month + "," + day + "," + type + "," + "now()" + ")");
         rtn = pstmt.executeUpdate();
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       rtn = -1;
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int getCortegeRewardLogsToday(int cid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select gold_con as c from xiyou_hd_reward_fj_logs where cid = ? and type = ? and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())");
       pstmt.setInt(1, cid);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return rs.getInt("c");
     }
     catch (Exception e) {
       e.printStackTrace();
       return -1;
     } finally {
       closeDBConnect(con, pstmt, rs); } closeDBConnect(con, pstmt, rs);
 
     return 0;
   }
 
   public static int insertCortegeActivityBonus(int cid, int gold, int month, int day, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select id from xiyou_hd_reward_fj_logs where cid = ?  and  type = ? and month = ? and day = ?");
       pstmt.setInt(1, cid);
       pstmt.setInt(2, type);
       pstmt.setInt(3, month);
       pstmt.setInt(4, day);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         pstmt = con.prepareStatement("update  xiyou_hd_reward_fj_logs set gold_con = gold_con +" + gold + " where  cid = " + cid + " and type = " + type + " and month = " + month + " and day = " + day);
         rtn = pstmt.executeUpdate();
       }
       else
       {
         pstmt = con.prepareStatement("insert into xiyou_hd_reward_fj_logs(cid,gold_con,month,day,type ,creation_date) values(" + cid + "," + gold + "," + month + "," + day + "," + type + "," + "now()" + ")");
         rtn = pstmt.executeUpdate();
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       rtn = -1;
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static HDPrizeBean getHDPrize(int type, int act_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HDPrizeBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from xiyou_hd_prize where act_id = ? and type = ?");
       pstmt.setInt(1, act_id);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new HDPrizeBean();
         bean.setId(rs.getInt("id"));
         bean.setGid(rs.getInt("gid"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setCount(rs.getInt("count"));
         bean.setGold(rs.getInt("gold"));
         bean.setCtype(rs.getInt("ctype"));
         bean.setType(rs.getInt("type"));
         bean.setSex(rs.getInt("sex"));
         bean.setHyd(rs.getInt("hyd"));
         bean.setTime(rs.getInt("time"));
         bean.setPtype(rs.getInt("ptype"));
         bean.setMaxcount(rs.getInt("maxcount"));
         bean.setPaytype(rs.getInt("paytype"));
         bean.setBase_npc_id(rs.getString("base_npc_id"));
         bean.setRandom(rs.getInt("random"));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static int getPlayerReward(int roleid, int type, int aid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select type" + type + " from `xiyou_hd_reward_logs` where  roleid = ? and type = ?  and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, aid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         rtn = rs.getInt(1);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       rtn = -1;
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int getPlayerConvertGold(int roleid, int month, int day, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int gold_con = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select gold_con from xiyou_hd_reward_logs where roleid = " + roleid + " and type = " + type + " and month = " + month + " and day = " + day);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         gold_con = rs.getInt("gold_con");
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return gold_con;
   }
 
   public static int updatePlayerConvertGold(int roleid, int gold_con, int type, int month, int day, int aid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int ret = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_hd_reward_logs set gold_con = ?,type" + type + "=type" + type + "+1 where roleid = ? and type = ? and month = ? and day = ?");
       pstmt.setInt(1, gold_con);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, aid);
       pstmt.setInt(4, month);
       pstmt.setInt(5, day);
       ret = pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       ret = -1;
     } finally {
       closeDBConnect(con, pstmt, null);
     }
     return ret;
   }
 
   public static HDNpcInfoBean getHDNpcInfoByNpcSiteid(int npcid, int siteid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HDNpcInfoBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select a.name ,b.header ,b.pic  from xiyou_hd_state as a ,xiyou_hd_npc_site as b  where a.npcid = ? and b.site_id = ? and a.id = b.act_id ");
       pstmt.setInt(1, npcid);
       pstmt.setInt(2, siteid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new HDNpcInfoBean();
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("a.name")));
         bean.setPic(rs.getInt("b.pic"));
         bean.setHeader(rs.getInt("b.header"));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static HDNpcBean getHDNpcInfoById(int id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HDNpcBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select a.* ,b.* from  xiyou_hd_npc as a ,xiyou_hd_state as b where a.act_id = ? and a.act_id = b.id");
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new HDNpcBean();
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setTitle(Tools.getString_ISO_8859_1_to_gbk(rs.getString("title")));
         bean.setHdtime(Tools.getString_ISO_8859_1_to_gbk(rs.getString("time")));
         bean.setState(rs.getInt("b.state"));
         bean.setDay1(rs.getInt("b.day1"));
         bean.setDay2(rs.getInt("b.day2"));
         bean.setNpcid(rs.getInt("b.npcid"));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static ArrayList<HDPrizeBean> getHDPrizeList(int actId)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select a.* ,b.name from  xiyou_hd_prize as a ,xiyou_hd_state as b where a.act_id = ? and a.act_id = b.id");
       pstmt.setInt(1, actId);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         HDPrizeBean bean = new HDPrizeBean();
         bean.setId(rs.getInt("a.id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("a.name")));
         bean.setGid(rs.getInt("a.gid"));
         bean.setLvl(rs.getInt("a.lvl"));
         bean.setCount(rs.getInt("a.count"));
         bean.setGold(rs.getInt("a.gold"));
         bean.setHdname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setCtype(rs.getInt("a.ctype"));
         bean.setType(rs.getInt("a.type"));
         bean.setSex(rs.getInt("a.sex"));
         bean.setHyd(rs.getInt("a.hyd"));
         bean.setRandom(rs.getInt("a.random"));
         bean.setPaytype(rs.getInt("a.paytype"));
         bean.setMaxcount(rs.getInt("a.maxcount"));
         bean.setTime(rs.getInt("a.time"));
         bean.setBase_npc_id(Tools.getString_ISO_8859_1_to_gbk(rs.getString("a.base_npc_id")));
         bean.setPtype(rs.getInt("a.ptype"));
         list.add(bean);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return list;
   }
 
   public static HDSwitchBean getHDSwitchByID(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HDSwitchBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select name from xiyou_hd_state  where id = ?");
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new HDSwitchBean();
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static ActTimeBean getActMatchTime(int id, int day)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ActTimeBean mb = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from xiyou_hd_time where act_id = ? and day = ?");
       pstmt.setInt(1, id);
       pstmt.setInt(2, day);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         mb = new ActTimeBean();
         mb.setLogontime(rs.getTimestamp("logontime"));
         mb.setStarttime(rs.getTimestamp("starttime"));
         mb.setEndtime(rs.getTimestamp("endtime"));
         mb.setState(rs.getInt("state"));
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return mb;
   }
 
   public static ActTimeBean getActMatchTime(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ActTimeBean mb = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from xiyou_hd_time where act_id = ?");
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         mb = new ActTimeBean();
         mb.setLogontime(rs.getTimestamp("logontime"));
         mb.setStarttime(rs.getTimestamp("starttime"));
         mb.setEndtime(rs.getTimestamp("endtime"));
         mb.setState(rs.getInt("state"));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return mb;
   }
 
   public static Date getMaster_time()
   {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     Date m_time = new Date();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select now() as t");
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         m_time = rs.getTimestamp("t");
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       closeDBConnect(con, pstmt, rs);
     }
 
     return m_time;
   }
 
   public static int getLastGoldCount(int date, int day)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select count(id) as c from `xiyou_gold_ms` where skyid=0 and `day`= ? and `date`=?");
       pstmt.setInt(1, day);
       pstmt.setInt(2, date);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn = rs.getInt("c");
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       closeDBConnect(con, pstmt, rs);
     }
 
     return rtn;
   }
 
   public static boolean hasGetFreeGold(long skyid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select id from `xiyou_gold_ms` where skyid = ?");
       pstmt.setLong(1, skyid);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return true;
     }
     catch (Exception e) {
       e.printStackTrace();
       return true;
     } finally {
       closeDBConnect(con, pstmt, rs); } closeDBConnect(con, pstmt, rs);
 
     return false;
   }
 
   public static String[] getFreeGoldUserInfo(long skyid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String[] userinfo = (String[])null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select role_id,name,sub_name from `xiyou_gold_ms` where skyid = ?");
       pstmt.setLong(1, skyid);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         userinfo = new String[3];
         userinfo[0] = String.valueOf(rs.getInt("role_id"));
         userinfo[1] = Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name"));
         userinfo[2] = Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("sub_name"));
       }
     } catch (Exception e) {
       e.printStackTrace();
       return null;
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return userinfo;
   }
 
   public static int do_GetFree_Gold_Brick(long skyid, int roleid, String name, int day)
   {
     int r = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("update `xiyou_gold_ms` set skyid=? ,sub_id=?, role_id=? ,sub_name=?,name=? ,update_date=now() where skyid=0 and `day` = ? and `date`=? limit 1");
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
       pstmt.setInt(3, roleid);
       pstmt.setString(4, Tools.getString_gbk_to_iso(SanGuoUtil.SUBAREA_NAME));
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(6, day);
       pstmt.setInt(7, HDUtil.FREE_SEND_GOLD_TIMER);
       r = pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally {
       closeDBConnect(con, pstmt, null);
     }
 
     return r;
   }
 
   public static ArrayList<String> get_gold_list_today(int time, int day)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select sub_name,name FROM `xiyou_gold_ms` where  role_id>0 and `day` = ? and `date`= ? ");
       pstmt.setInt(1, day);
       pstmt.setInt(2, time);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         String str = "";
         str = Tools.getString_ISO_8859_1_to_gbk(rs.getString("sub_name"));
         str = str + " " + Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
 
         list.add(str);
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return list;
   }
 
   public static HDPrizeBean getHDPrizeByIDOrActID(int id, String sql)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HDPrizeBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new HDPrizeBean();
         bean.setId(rs.getInt("id"));
         bean.setGid(rs.getInt("gid"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setCount(rs.getInt("count"));
         bean.setGold(rs.getInt("gold"));
         bean.setCtype(rs.getInt("ctype"));
         bean.setType(rs.getInt("type"));
         bean.setSex(rs.getInt("sex"));
         bean.setHyd(rs.getInt("hyd"));
         bean.setTime(rs.getInt("time"));
         bean.setPtype(rs.getInt("ptype"));
         bean.setMaxcount(rs.getInt("maxcount"));
         bean.setPaytype(rs.getInt("paytype"));
         bean.setStatus(rs.getInt("status"));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static int getGoodsType(int gid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select type from xiyou_hd_goods where id = ?");
       pstmt.setInt(1, gid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return rs.getInt("type");
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs); } closeDBConnect(con, pstmt, rs);
 
     return 0;
   }
 
   public static int getRolePayPrize(int roleid, int prizeid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       if ((prizeid == 4) || (prizeid == 5))
         pstmt = con.prepareStatement("select id from xiyou_hd_pay_role_prize where sub_id = ? and roleid = ?  and prizeid in (4,5)");
       else if ((prizeid == 2) || (prizeid == 3))
         pstmt = con.prepareStatement("select id from xiyou_hd_pay_role_prize where sub_id = ? and roleid = ?  and prizeid in (2,3)");
       else {
         return -1;
       }
 
       pstmt.setInt(1, SanGuoUtil.SUBAREA_ID);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return 1;
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return -1;
     } finally {
       closeDBConnect(con, pstmt, rs); } closeDBConnect(con, pstmt, rs);
 
     return 0;
   }
 
   public static HDPrizeBean getPayPrizeNum(int prizeid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HDPrizeBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select *  from xiyou_hd_pay_prize where id = ?");
       pstmt.setInt(1, prizeid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new HDPrizeBean();
         bean.setCount(rs.getInt("count"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static boolean updatePayPrizeIDCount(int prizeid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("update xiyou_hd_pay_prize set count = count - 1 where id  = ?");
       pstmt.setInt(1, prizeid);
       if (pstmt.executeUpdate() == 1)
         return true;
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, null); } closeDBConnect(con, pstmt, null);
 
     return false;
   }
 
   public static int add315ChouJiangNum(int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_hd_reward_logs where roleid = ? and type = ? ");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         pstmt = con.prepareStatement("update  xiyou_hd_reward_logs set gold_con = gold_con + 1 where roleid = ? and type = ?");
         pstmt.setInt(1, roleid);
         pstmt.setInt(2, type);
         rtn = pstmt.executeUpdate();
       }
       else
       {
         pstmt = con.prepareStatement("insert into xiyou_hd_reward_logs(roleid,gold_con,type ,creation_date) values(\t  ?,\t\t ?,   ? ,now())");
 
         pstmt.setInt(1, roleid);
         pstmt.setInt(2, 1);
         pstmt.setInt(3, type);
         rtn = pstmt.executeUpdate();
       }
       FluctuantCache.getInstance().terminateCacheObject("getUser315ChouJiangNum|" + roleid + "|" + type);
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int getUser315ChouJiangNum(int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select gold_con from xiyou_hd_reward_logs where roleid = ? and type = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         rtn = rs.getInt("gold_con");
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       rtn = -1;
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static boolean addPlayerChongJiBaoMingLogs(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_hd_jinquan_cj_bm(roleid,creation_date)values(?,now())");
       pstmt.setLong(1, roleid);
       if (pstmt.executeUpdate() == 1) {
         return true;
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return true;
     }
     finally
     {
       closeDBConnect(con, pstmt, null); } closeDBConnect(con, pstmt, null);
 
     return false;
   }
 
   public static Boolean isJoinCJActivity(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select id from xiyou_hd_jinquan_cj_bm where roleid = ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return Boolean.valueOf(true);
       }
     }
     catch (Exception e)
     {
       Boolean localBoolean;
       e.printStackTrace();
       return Boolean.valueOf(true);
     } finally {
       closeDBConnect(con, pstmt, rs); } closeDBConnect(con, pstmt, rs);
 
     return Boolean.valueOf(false);
   }
 
   public static int updateUser315ChouJiangNum(int roleid, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_hd_reward_logs set gold_con =  gold_con - 1 where  roleid= ? and type = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       rtn = pstmt.executeUpdate();
       FluctuantCache.getInstance().terminateCacheObject("getUser315ChouJiangNum|" + roleid + "|" + type);
     } catch (Exception e) {
       e.printStackTrace();
       rtn = -1;
     } finally {
       closeDBConnect(con, pstmt, null);
     }
     return rtn;
   }
 
   public static boolean insertPayPrizeRoleInfo(UserRole user, int prizeid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int state = 0;
     if ((prizeid == 4) || (prizeid == 5))
       state = 1;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("insert into xiyou_hd_pay_role_prize (sg_userid,sub_id,sub_name, roleid , name,  prizeid , state , creation_date, update_date) values (\t\t?,\t   ?,\t\t?,       ?,    ?,   \t  ?,      ?,      \t  now(), now())");
 
       pstmt.setInt(1, user.getUserid());
       pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
       pstmt.setString(3, Tools.getString_gbk_to_iso(SanGuoUtil.SUBAREA_NAME));
       pstmt.setInt(4, user.getId());
       pstmt.setString(5, Tools.getString_gbk_to_iso(user.getName()));
       pstmt.setInt(6, prizeid);
       pstmt.setInt(7, state);
       FluctuantCache.getInstance().terminateCacheObject("get_315_HD_User_List");
       if (pstmt.executeUpdate() == 1)
         return true;
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, null); } closeDBConnect(con, pstmt, null);
 
     return false;
   }
 
   public static ArrayList<String> get_315_HD_User_List()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
 
       pstmt = con.prepareStatement("select sub_name,name , roleid , prizeid FROM `xiyou_hd_pay_role_prize` where prizeid in (2, 3) order by creation_date desc");
       rs = pstmt.executeQuery();
       int i = 0;
       while (rs.next()) {
         i++;
         String str = "";
         int prizeid = rs.getInt("prizeid");
         String goodsname = "";
         if (prizeid == 2)
           goodsname = "100元充值卡";
         else if (prizeid == 3) {
           goodsname = "50元充值卡";
         }
         str = Tools.getString_ISO_8859_1_to_gbk(rs.getString("sub_name")) + "的";
         str = str + " " + Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")) + "(id" + rs.getInt("roleid") + ")获得" + prizeid + "等奖" + goodsname;
 
         list.add(i + "." + str);
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return list;
   }
 
   public static boolean getPlayerInfoByPhone(String phone)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select skyid from xiyou_hd_phone_logs where phone = ?");
       pstmt.setString(1, phone);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return true;
       }
     } catch (Exception e) {
       e.printStackTrace();
       return true;
     } finally {
       closeDBConnect(con, pstmt, rs); } closeDBConnect(con, pstmt, rs);
 
     return false;
   }
 
   public static HDPhoneBean getRolePhoneInfoBySkyid(Integer skyId)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HDPhoneBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from xiyou_hd_phone_logs where skyid = ?");
       pstmt.setLong(1, skyId.intValue());
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new HDPhoneBean();
         bean.setRole_id(rs.getInt("role_id"));
         bean.setPhone(rs.getString("phone"));
         bean.setSub_id(rs.getInt("sub_id"));
         bean.setSub_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("sub_name")));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static int addRolePhone(Integer skyId, int roleid, String name, String phone)
   {
     FluctuantCache.getInstance().terminateCacheObject("getRolePhoneInfoByRoleid|" + roleid);
     Connection con = null;
     PreparedStatement pstmt = null;
     int rtn = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("insert into xiyou_hd_phone_logs (skyid ,sub_id,role_id ,phone ,name , sub_name ,creation_date ,update_date)values (? ,? ,?,?,?,?,now(),now())");
       pstmt.setLong(1, skyId.intValue());
       pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
       pstmt.setInt(3, roleid);
       pstmt.setString(4, Tools.getString_gbk_to_iso(phone));
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
       pstmt.setString(6, Tools.getString_gbk_to_iso(SanGuoUtil.SUBAREA_NAME));
       rtn = pstmt.executeUpdate();
 
       pstmt.close();
       con.close();
 
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_hd_user_phone (role_id ,phone, state ,creation_date ,update_date)values (? ,?,0 ,now(),now())");
       pstmt.setLong(1, roleid);
       pstmt.setString(2, Tools.getString_gbk_to_iso(phone));
       rtn = pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally
     {
       closeDBConnect(con, pstmt, null);
     }
     return rtn;
   }
 
   public static int APPLY_PHONE_PLAYER_NUM()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select count(skyid) as c from xiyou_hd_phone_logs");
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return rs.getInt("c");
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs); } closeDBConnect(con, pstmt, rs);
 
     return 0;
   }
 
   public static HDPhoneBean getRolePhoneInfoByRoleid(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HDPhoneBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_hd_user_phone where role_id = ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new HDPhoneBean();
         bean.setRole_id(rs.getInt("role_id"));
         bean.setPhone(rs.getString("phone"));
         bean.setState(rs.getInt("state"));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static boolean updatePhonePlayerState(int roleid)
   {
     FluctuantCache.getInstance().terminateCacheObject("getRolePhoneInfoByRoleid|" + roleid);
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_hd_user_phone set state = 1 where role_id = ?");
       pstmt.setInt(1, roleid);
       if (pstmt.executeUpdate() == 1)
         return true;
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, null); } closeDBConnect(con, pstmt, null);
 
     return false;
   }
 
   public static boolean getCurSubZJPlayerBySubid()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from xiyou_hd_phone_msg where sub_id = ?");
       pstmt.setInt(1, SanGuoUtil.SUBAREA_ID);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return true;
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return true;
     } finally {
       closeDBConnect(con, pstmt, rs); } closeDBConnect(con, pstmt, rs);
 
     return false;
   }
 
   public static int getPhonePirzeCount()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select num from xiyou_hd_phone_prize ");
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return rs.getInt("num");
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs); } closeDBConnect(con, pstmt, rs);
 
     return 0;
   }
 
   public static int updatePhonePrizeNum()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int r = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("update xiyou_hd_phone_prize set num = num - 1 where num > 0 ");
       r = pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, null);
     }
     return r;
   }
 
   public static int insertZJMessage(int skyid, int roleid, String name, String phone, String message)
   {
     FluctuantCache.getInstance().terminateCacheObject("HD_get_phone_player_list");
     Connection con = null;
     PreparedStatement pstmt = null;
     int rtn = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("insert into xiyou_hd_phone_msg (skyid ,sub_id,role_id ,phone ,name , sub_name ,message,creation_date)values (? ,? ,?,?,?,?,?,now())");
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
       pstmt.setInt(3, roleid);
       pstmt.setString(4, Tools.getString_gbk_to_iso(phone));
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
       pstmt.setString(6, Tools.getString_gbk_to_iso(SanGuoUtil.SUBAREA_NAME));
       pstmt.setString(7, Tools.getString_gbk_to_iso(message));
       rtn = pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally
     {
       closeDBConnect(con, pstmt, null);
     }
     return rtn;
   }
 
   public static ArrayList<String[]> getPlayerMasterPhoneMsgs()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     SimpleDateFormat df = new SimpleDateFormat("HH:mm ");
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from xiyou_hd_phone_msg order by creation_date desc ");
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         String name = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
         int subid = rs.getInt("sub_id");
         int skyId = rs.getInt("skyid");
         String subname = Tools.getString_ISO_8859_1_to_gbk(rs.getString("sub_name"));
         String time = df.format(rs.getTimestamp("creation_date"));
         String message = Tools.getString_ISO_8859_1_to_gbk(rs.getString("message"));
         String msg = time + subname + name + "(" + skyId + ")获得高清手机一部！";
         String msg2 = message;
 
         String[] n = new String[2];
         n[0] = msg;
         n[1] = msg2;
 
         list.add(n);
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return list;
   }
 
   public static int getAllHuaFeiCount()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select count(sg_userid) as c from `xiyou_hd_cj_huafei` where state = 1");
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn = rs.getInt("c");
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int addPlayerPhone(long sg_userid, int roleid, String name, String phone)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
 
     label202: 
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select sg_userid from xiyou_hd_cj_huafei where phone = ? and state in(1,2)");
       pstmt.setString(1, phone);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         rtn = -1;
       }
       pstmt.close();
 
       if (rtn == 0) {
         pstmt = con.prepareStatement("insert into xiyou_hd_cj_huafei(sg_userid ,sub_id , sub_name ,role_id ,name , phone,state,creation_date)values (?,?,?,?,?,?,0,now())");
         pstmt.setLong(1, sg_userid);
         pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
         pstmt.setString(3, Tools.getString_gbk_to_iso(SanGuoUtil.getSubarea_Name()));
         pstmt.setInt(4, roleid);
         pstmt.setString(5, Tools.getString_gbk_to_iso(name));
         pstmt.setString(6, phone);
         if (pstmt.executeUpdate() != 1) break label202;
         rtn = 1;
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally
     {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static boolean isGetCjPhonePrize(String phone) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from xiyou_hd_cj_huafei where phone = ? and state in(0,1,2)");
       pstmt.setString(1, phone);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         return true;
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return true;
     }
     finally
     {
       closeDBConnect(con, pstmt, rs); } closeDBConnect(con, pstmt, rs);
 
     return false;
   }
 
   public static HDPhoneBean getCJRoleInfoBysgUserid(long sg_userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HDPhoneBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from xiyou_hd_cj_huafei where sg_userid = ? and state !=4 ");
       pstmt.setLong(1, sg_userid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new HDPhoneBean();
         bean.setRole_id(rs.getInt("role_id"));
         bean.setPhone(rs.getString("phone"));
         bean.setSub_id(rs.getInt("sub_id"));
         bean.setSub_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("sub_name")));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setState(rs.getInt("state"));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static boolean getCJRoleInfoByRoleid(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select sg_userid from xiyou_hd_cj_huafei where sub_id = ? and role_id = ? and state = 0 ");
       pstmt.setInt(1, SanGuoUtil.SUBAREA_ID);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return true;
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs); } closeDBConnect(con, pstmt, rs);
 
     return false;
   }
 
   public static int updatePhoneState(long sg_userid, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("update xiyou_hd_cj_huafei set state = ? where sg_userid = ? and state = 0");
       pstmt.setInt(1, state);
       pstmt.setLong(2, sg_userid);
       if (pstmt.executeUpdate() == 1)
         return 1;
     }
     catch (Exception e) {
       rtn = -1;
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, null); } closeDBConnect(con, pstmt, null);
 
     return rtn;
   }
 
   public static ArrayList<ActTimeBean> getActMatchTimeListById(int id, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList tbList = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from xiyou_hd_time where act_id = ? and state = ?");
       pstmt.setInt(1, id);
       pstmt.setInt(2, state);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         ActTimeBean mb = new ActTimeBean();
         mb.setLogontime(rs.getTimestamp("logontime"));
         mb.setStarttime(rs.getTimestamp("starttime"));
         mb.setEndtime(rs.getTimestamp("endtime"));
         mb.setState(rs.getInt("state"));
         tbList.add(mb);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return tbList;
   }
 
   public static synchronized void getAllHDName() {
     if (HD.hdNpcList.size() > 0) {
       return;
     }
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select id,name,npcid from xiyou_hd_state order by id desc ");
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         FunctionState bean = new FunctionState();
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setNpcid(rs.getInt("npcid"));
         HD.hdNpcList.put(Integer.valueOf(rs.getInt("id")), bean);
         if (bean.getNpcid() > 0)
           HD.npcList.add(Integer.valueOf(bean.getNpcid()));
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
   }
 
   public static ArrayList<Integer> getClearGoodsId() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select id from xiyou_hd_goods where status = 1");
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         list.add(Integer.valueOf(rs.getInt("id")));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return list;
   }
 
   public static void clearGoods(int goodsid, String name) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select `user_id`,`num` from `xiyou_user_goods` where goodsid = ?");
       pstmt.setInt(1, goodsid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         int userid = rs.getInt("user_id");
         int num = rs.getInt("num");
         if ((userid > 0) && (num > 0))
         {
           try {
             Goods_Logic.userAddGoods(userid, goodsid, -num, 90);
           } catch (Exception e) {
             continue;
           }
 
           ChatLogic.addSystemMessage(userid, "物品" + name + "已过期.系统已将其回收.感谢您参与本次活动,祝您天天好心情!");
         }
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
   }
 
   public static void clearInnGoods(int id, String name) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select `user_id`,`count` from `sanguo_inn_user_goods` where goods_id = ?");
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         int userid = rs.getInt("user_id");
         int count = rs.getInt("count");
         if ((userid > 0) && (count > 0))
         {
           try {
             InnDAO.clearInnUserGoods(userid, id);
           } catch (Exception e) {
             continue;
           }
           ChatLogic.addSystemMessage(userid, "您存放在馆驿的物品" + name + "已过期.系统已将其回收.感谢您参与本次活动,祝您天天好心情!");
         }
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
   }
 
   public static int updatePlayerRewardLogsByRoleidType(int roleid, int type)
   {
     int day = SanGuoUtil.DAY_OF_MONTH;
     int month = SanGuoUtil.MONTH + 1;
     HDLogic.clearPlayerRewardLog(roleid, type);
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select roleid from xiyou_hd_reward_logs where roleid = ? and type = ? ");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         pstmt = con.prepareStatement("update  xiyou_hd_reward_logs set gold_con = gold_con + 1 where  roleid = ? and type = ? ");
         pstmt.setInt(1, roleid);
         pstmt.setInt(2, type);
         rtn = pstmt.executeUpdate();
       }
       else
       {
         pstmt = con.prepareStatement("insert into xiyou_hd_reward_logs(roleid,gold_con,month,day,type ,creation_date) values(?,?,?,?,?,now())");
         pstmt.setInt(1, roleid);
         pstmt.setInt(2, 1);
         pstmt.setInt(3, month);
         pstmt.setInt(4, day);
         pstmt.setInt(5, type);
         rtn = pstmt.executeUpdate();
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       rtn = -1;
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int insertJinQuanLogs(long sg_userid, int roleid, String name) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rtn = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
 
       pstmt = con.prepareStatement("insert into `xiyou_hd_jinquan_cj` (skyid ,sub_id ,sub_name,role_id,name ,creation_date)values(?,?,?,?,?,now())");
       pstmt.setLong(1, sg_userid);
       pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
       pstmt.setString(3, Tools.getString_gbk_to_iso(SanGuoUtil.getSubarea_Name()));
       pstmt.setInt(4, roleid);
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
       if (pstmt.executeUpdate() == 1) {
         rtn = 1;
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally
     {
       closeDBConnect(con, pstmt, null);
     }
     return rtn;
   }
 
   public static int getConvertNumberLog(long sg_userid, int act_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select id from hd_convert_number where sg_userid = ? and act_id = ?");
       pstmt.setLong(1, sg_userid);
       pstmt.setInt(2, act_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         rtn = rs.getInt("id");
     }
     catch (Exception e) {
       rtn = -1;
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int updateConvertNumberStatae(String number, long sg_userid, int roleid, int act_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("update hd_convert_number set state = ?,sg_userid  = ? ,sub_id = ? ,role_id = ? , act_id = ? where number = ? and state = 0");
       pstmt.setInt(1, 1);
       pstmt.setLong(2, sg_userid);
       pstmt.setInt(3, SanGuoUtil.getSubAreaId());
       pstmt.setInt(4, roleid);
       pstmt.setInt(5, act_id);
       pstmt.setString(6, number);
       rtn = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static void closeDBConnect(Connection con, PreparedStatement pstmt, ResultSet rs)
   {
     try
     {
       if (rs != null)
         rs.close();
     }
     catch (Exception localException) {
     }
     try {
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
 
   public static int getPresentState(int roleid, int gid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int state = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select state from xiyou_new_player_present_log where roleid = ? and gid = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, gid);
       rs = pstmt.executeQuery();
       if (rs.next())
         state = rs.getInt("state");
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return state;
   }
 
   public static int updatPlayerPresentState(int roleid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_new_player_present_log set state = ? where roleid = ? ");
       pstmt.setInt(1, state);
       pstmt.setInt(2, roleid);
 
       rtn = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, null);
     }
     return rtn;
   }
 
   public static int sendPlayerPresentById(long sg_userid, int roleid, String name, String id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("update xiyou_new_player_present set sub_id = ? ,role_id = ? ,name = ? ,sg_userid =? ,state = 1 where id = ? ");
       pstmt.setInt(1, SanGuoUtil.SUBAREA_ID);
       pstmt.setInt(2, roleid);
       pstmt.setString(3, Tools.getString_gbk_to_iso(name));
       pstmt.setLong(4, sg_userid);
       pstmt.setString(5, Tools.getString_gbk_to_iso(id));
 
       rtn = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, null);
     }
     return rtn;
   }
 
   public static int getNewPlayerPresentGid(String id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int gid = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select gid from xiyou_new_player_present where id = ? and sg_userid = 0");
       pstmt.setString(1, Tools.getString_gbk_to_iso(id));
       rs = pstmt.executeQuery();
       if (rs.next())
         gid = rs.getInt("gid");
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return gid;
   }
 
   public static boolean getNewPlayerPresentBySg_Userid(int sgUserid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select id from xiyou_new_player_present where sg_userid = ?");
       pstmt.setInt(1, sgUserid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
       e.printStackTrace();
       return true;
     } finally {
       closeDBConnect(con, pstmt, rs); } closeDBConnect(con, pstmt, rs);
 
     return false;
   }
 
   public static boolean insertNewPlayerPresentLog(int roleid, int gid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_new_player_present_log (roleid,gid,state) values (? ,? ,1)");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, gid);
       if (pstmt.executeUpdate() == 1)
         return true;
     }
     catch (Exception localException) {
     }
     finally {
       closeDBConnect(con, pstmt, null); } closeDBConnect(con, pstmt, null);
 
     return false;
   }
 
   public static ArrayList<Integer> getHDCidList(int actid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
 
       pstmt = con.prepareStatement("select * from xiyou_hd_cid where act_id = ? and state = 1");
       pstmt.setInt(1, actid);
       rs = pstmt.executeQuery();
 
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("cid")));
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return list;
   }
 
   public static void addPlayerPhoneFlow(long sg_userid, int roleid, String phone) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("insert into xiyou_hd_huafei_flow(sg_userid ,sub_id , sub_name ,role_id ,phone,state,creation_date)values (?,?,?,?,?,0,now())");
       pstmt.setLong(1, sg_userid);
       pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
       pstmt.setString(3, Tools.getString_gbk_to_iso(SanGuoUtil.getSubarea_Name()));
       pstmt.setInt(4, roleid);
       pstmt.setString(5, phone);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally
     {
       closeDBConnect(con, pstmt, rs);
     }
   }
 
   public static HDPhoneFlow getMyPhoneFlow(long sg_userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HDPhoneFlow bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from xiyou_hd_cj_flow where sg_userid = ? ");
       pstmt.setLong(1, sg_userid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new HDPhoneFlow();
         bean.setRole_id(rs.getInt("role_id"));
         bean.setPhone(rs.getLong("phone"));
         bean.setSub_id(rs.getInt("sub_id"));
         bean.setSub_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("sub_name")));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setState(rs.getInt("state"));
       }
     }
     catch (Exception e) {
       bean = new HDPhoneFlow();
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static int getAllPhoneFlowCount() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select count(1) as c from `xiyou_hd_cj_flow` where state = 1");
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn = rs.getInt("c");
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int addCJPhoneFlow(long sg_userid, int roleid, String phone) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("insert into xiyou_hd_cj_flow(sg_userid ,sub_id , sub_name ,role_id ,phone,state,creation_date)values (?,?,?,?,?,0,now())");
       pstmt.setLong(1, sg_userid);
       pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
       pstmt.setString(3, Tools.getString_gbk_to_iso(SanGuoUtil.getSubarea_Name()));
       pstmt.setInt(4, roleid);
       pstmt.setString(5, phone);
       rtn = pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       return -1;
     }
     finally
     {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int updateCJPhoneFlowState(long phone)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("update xiyou_hd_cj_flow set state = 1,update_date = now() where phone = ? and state = 0");
       pstmt.setLong(1, phone);
       rtn = pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       return -1;
     }
     finally
     {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int insertPhoneLogonPrize(long sg_userid, String phone, int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_phone_logon_prize_log(sg_userid,phone,cid,logon_date) values(?,?,?,now())");
       pstmt.setLong(1, sg_userid);
       pstmt.setString(2, phone);
       pstmt.setInt(3, cid);
       rtn = pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       return -1;
     }
     finally
     {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int updatePhoneLogonPrizeLog(long sg_userid, int area_id, int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("update xiyou_phone_logon_prize_log set area_id=?,role_id=?,is_prize=1,prize_date=now() where sg_userid=? and state = 0");
       pstmt.setInt(1, area_id);
       pstmt.setInt(2, role_id);
       pstmt.setLong(3, sg_userid);
       rtn = pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       return -1;
     }
     finally
     {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int isCanGetPhoneLogonPrize(long sg_userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = -1;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("select is_prize from xiyou_phone_logon_prize_log where sg_userid = ? and state = 0");
       pstmt.setLong(1, sg_userid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         rtn = rs.getInt("is_prize");
       }
     }
     catch (Exception e)
     {
       return -9;
     }
     finally
     {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int insertNewAreaCZPrize(int roleid, int gold)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_new_area_prize_logs set allcount=allcount+?,lastcount=lastcount+?  where roleid=?");
       pstmt.setInt(1, gold);
       pstmt.setInt(2, gold);
       pstmt.setInt(3, roleid);
       rtn = pstmt.executeUpdate();
 
       if (rtn != 1) {
         pstmt = con.prepareStatement("insert into xiyou_new_area_prize_logs(roleid,allcount,lastcount,creation_date) values(?,?,?,now())");
         pstmt.setInt(1, roleid);
         pstmt.setInt(2, gold);
         pstmt.setInt(3, gold);
         rtn = pstmt.executeUpdate();
       }
     }
     catch (Exception e)
     {
       return -1;
     }
     finally
     {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int updateNewAreaCZPrize(int roleid, int lastcount, int prizecount)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_new_area_prize_logs set lastcount=lastcount+?,prizecount=prizecount+?,change_date=now() where roleid=?");
       pstmt.setInt(1, lastcount);
       pstmt.setInt(2, prizecount);
       pstmt.setInt(3, roleid);
       rtn = pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       return -1;
     }
     finally
     {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int getNewAreaCZPrizeLastcount(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int lastcount = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select lastcount from xiyou_new_area_prize_logs where roleid= ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         lastcount = rs.getInt("lastcount");
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
     finally
     {
       closeDBConnect(con, pstmt, rs);
     }
     return lastcount;
   }
 
   public static int getNewAreaCZPrizeAllcount(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int allcount = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select allcount from xiyou_new_area_prize_logs where roleid= ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         allcount = rs.getInt("allcount");
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
     finally
     {
       closeDBConnect(con, pstmt, rs);
     }
     return allcount;
   }
 
   public static int getNewAreaCZPrizecount(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int prizecount = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select prizecount from xiyou_new_area_prize_logs where roleid= ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         prizecount = rs.getInt("prizecount");
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
     finally
     {
       closeDBConnect(con, pstmt, rs);
     }
     return prizecount;
   }
 
   public static String getNewAreaCZPrizeLogs(int pageid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_new_area_prize_logs order by creation_date limit ?,?");
       pstmt.setInt(1, pageid * 30);
       pstmt.setInt(2, 30);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         rtn = rtn + "<tr><td>" + rs.getInt("roleid") + "</td><td>" + rs.getInt("allcount") + "</td><td>" + rs.getInt("lastcount") + "</td><td>" + rs.getInt("prizecount") + "</td><td>" + rs.getString("creation_date") + "</td><td>" + rs.getString("change_date") + "</td></tr>";
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally
     {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int del_znq_lj()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int userid = 0;
     int num = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_LJ_CARD);
       pstmt.setInt(1, 315);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         userid = rs.getInt("user_id");
         num = rs.getInt("num");
         if ((userid > 0) && (num > 0))
           try
           {
             Goods_Logic.userAddGoods(userid, 315, -num, 90);
             Goods_Logic.userAddGoods(userid, 14, num, 90);
             ChatLogic.addSystemMessage(userid, "周年庆活动未分配的礼券已被系统回收,每个礼券所化为的药品护命丹(共" + num + "粒)已经添加到了您的物品栏里.请您注意查看.感谢您参与本次活动,祝您天天好心情");
           }
           catch (Exception localException1)
           {
           }
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return -1;
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return 1;
   }
 
   public static int del_znq_inn_lj()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int userid = 0;
     int num = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_INN_LJ_CARD);
       pstmt.setInt(1, 315);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         userid = rs.getInt("user_id");
         num = rs.getInt("count");
         if ((userid > 0) && (num > 0))
           try
           {
             InnDAO.clearInnUserGoods(userid, 315);
             Goods_Logic.userAddGoods(userid, 14, num, 90);
             ChatLogic.addSystemMessage(userid, "周年庆活动未分配的礼券已被系统回收,每个礼券所化为的药品护命丹(共" + num + "粒)已经添加到了您的物品栏里.请您注意查看.感谢您参与本次活动,祝您天天好心情");
           }
           catch (Exception localException1)
           {
           }
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return -1;
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return 1;
   }
 
   public static ArrayList<String> selectPayBackGoldSetting()
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement(SELECT_SETTING_PAYBACKGOLD);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         list.add(rs.getString("starttime"));
         list.add(rs.getString("endtime"));
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return list;
   }
 
   public static void replacePayBackGoldSetting(int id, String starttime, String endtime)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement(REPLACE_SETTING_PAYBACKGOLD);
       pstmt.setInt(1, id);
       pstmt.setString(2, starttime);
       pstmt.setString(3, endtime);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
   }
 
   public static int insertPayBackGoldCard(int roleid, int pay, int gold)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_PAYBACKGOLD_CARD);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, pay);
       pstmt.setInt(3, gold);
       rtn = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static int updatePayBackGoldCardState(int id, int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_PAYBACKGOLD_CARD_STATE);
       pstmt.setInt(1, id);
       pstmt.setInt(2, roleid);
       rtn = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static ArrayList<PayBackGoldBean> selectPayBackGoldCard(int roleid)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     PayBackGoldBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PAYBACKGOLD_CARD);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new PayBackGoldBean();
         bean.setId(rs.getInt("id"));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setGold(rs.getInt("gold"));
         bean.setPay(rs.getInt("pay"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getString("creation_date"));
         list.add(bean);
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return list;
   }
 
   public static PayBackGoldBean selectPayBackGoldCardToday(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     PayBackGoldBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PAYBACKGOLD_CARD_TODAY);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new PayBackGoldBean();
         bean.setId(rs.getInt("id"));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setGold(rs.getInt("gold"));
         bean.setPay(rs.getInt("pay"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getString("creation_date"));
       }
     } catch (Exception e) {
       bean = new PayBackGoldBean();
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static PayBackGoldBean selectPayBackGoldCardById(int id, int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     PayBackGoldBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PAYBACKGOLD_CARD_BY_ID);
       pstmt.setInt(1, id);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new PayBackGoldBean();
         bean.setId(rs.getInt("id"));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setGold(rs.getInt("gold"));
         bean.setPay(rs.getInt("pay"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getString("creation_date"));
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static void deletePayBackGoldCard()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_PAYBACKGOLD_CARD);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
   }
 
   public static int insertPayBackGoldCardLOG(int cardid, int roleid, int pay, int gold)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_PAYBACKGOLD_CARD_LOG);
       pstmt.setInt(1, cardid);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, pay);
       pstmt.setInt(4, gold);
       rtn = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static ArrayList<PayBackGoldBean> selectPayBackGoldCardLOG(int roleid)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     PayBackGoldBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PAYBACKGOLD_CARD_LOG);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         bean = new PayBackGoldBean();
         bean.setId(rs.getInt("id"));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setGold(rs.getInt("gold"));
         bean.setPay(rs.getInt("pay"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getString("creation_date"));
         list.add(bean);
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return list;
   }
 
   public static void deletePayBackGoldCardLogs()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_PAYBACKGOLD_CARD_LOG);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
   }
 
   public static int selectPayBackGoldAllNumByRid(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PAYBACKGOLD_ALLGOLD_BY_RID);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         re = rs.getInt(1);
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return re;
   }
 
   public static int insertGBGLogs(int roleid, int gold)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_GBG_LOGS);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, gold);
       rtn = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return rtn;
   }
 
   public static void deleteGBGLogs()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_GBG_LOGS);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
   }
 
   public static int selectGBGLogs(int roleid)
   {
     int re = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     PayBackGoldBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_GBG_LOGS);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         re = 1;
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return re;
   }
 
   public static ArrayList<int[]> selectD11CardNum(int act, String start5, String start6)
   {
     ArrayList cardNum = new ArrayList();
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql1 = "select pay,gold,count(*) as n from xiyou_back_gold_card group by pay,gold";
       if (act == 2) {
         sql1 = "select pay,gold,count(*) as n from xiyou_back_gold_card where creation_date>? and creation_date<? group by pay,gold";
       }
       pstmt = con.prepareStatement(sql1);
       if (act == 2) {
         pstmt.setString(1, start5);
         pstmt.setString(2, start6);
       }
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         int[] arr = { rs.getInt("pay"), rs.getInt("gold"), rs.getInt("n") };
         cardNum.add(arr);
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         if (rs != null)
           rs.close();
       }
       catch (Exception localException1) {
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
         if (rs != null)
           rs.close();
       }
       catch (Exception localException4) {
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
     return cardNum;
   }
 
   public static ArrayList<int[]> selectD11UseCardNum(int act, String start5, String start6)
   {
     ArrayList cardUseNum = new ArrayList();
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql1 = "select pay,gold,count(*) as n from xiyou_back_gold_card where state=1";
       if (act == 2) {
         sql1 = "select pay,gold,count(*) as n from xiyou_back_gold_card where state=1 and creation_date>? and creation_date<?";
       }
       String sql2 = " group by pay,gold";
       pstmt = con.prepareStatement(sql1 + sql2);
       if (act == 2) {
         pstmt.setString(1, start5);
         pstmt.setString(2, start6);
       }
       rs = pstmt.executeQuery();
       while (rs.next()) {
         int[] arr = { rs.getInt("pay"), rs.getInt("gold"), rs.getInt("n") };
         cardUseNum.add(arr);
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         if (rs != null)
           rs.close();
       }
       catch (Exception localException1) {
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
         if (rs != null)
           rs.close();
       }
       catch (Exception localException4) {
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
     return cardUseNum;
   }
 
   public static int getUserGoldLogsByType(int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT sum(gold) FROM  xiyou_log_gold where user_id = ? and type = ? and date_sub(curdate(), INTERVAL 30 DAY) <= date(creation_date)");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
       if (rs.next())
         re = rs.getInt(1);
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return re;
   }
 
   public static ArrayList<String> getGoldCardCountList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     String str = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select roleid,count(*) as n from xiyou_back_gold_card group by roleid order by n desc limit 0,50");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         str = rs.getInt(1) + "|";
         str = str + rs.getInt(2);
         list.add(str);
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return list;
   }
 
   public static int getUserPayAllRMBNum(int roleid, String startTime, String endTime)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PAYGOLD_ALL_NUM);
       pstmt.setInt(1, roleid);
       pstmt.setString(2, startTime);
       pstmt.setString(3, endTime);
       rs = pstmt.executeQuery();
       if (rs.next())
         re = rs.getInt(1);
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return re;
   }
 
   public static int getUserChangeSum(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PAYBACKGOLD_CHANGE_SUM);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         re = rs.getInt(1);
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return re;
   }
 
   public static ArrayList<PayBackGoldBean> selectPayBackCardNumList()
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     PayBackGoldBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT sum(gold) FROM  xiyou_log_gold where user_id = ? and type = ? and date_sub(curdate(), INTERVAL 30 DAY) <= date(creation_date)");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new PayBackGoldBean();
         bean.setRoleid(rs.getInt(1));
         bean.setGold(rs.getInt(2));
         list.add(bean);
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return list;
   }
 
   public static ArrayList<TPMainBean> selectTpMain(int type)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     TPMainBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       String sql = "select * from xiyou_subarea_tp_main";
       if (type == 1) {
         sql = sql + " order by n desc";
       }
       pstmt = con.prepareStatement(sql);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new TPMainBean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setN(rs.getInt("n"));
         list.add(bean);
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return list;
   }
 
   public static int insertTpMain(int id, String name)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("insert into xiyou_subarea_tp_main values(?,?,0)");
       pstmt.setInt(1, id);
       pstmt.setString(2, Tools.getString_gbk_to_iso(name));
       re = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return re;
   }
 
   public static int updateTpMain(int id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("update xiyou_subarea_tp_main set n=n+1 where id = ?");
       pstmt.setInt(1, id);
       re = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return re;
   }
 
   public static void clearTpMain()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("delete from xiyou_subarea_tp_main");
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
   }
 
   public static void deleteTpMainById(int id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("delete from xiyou_subarea_tp_main where id = ?");
       pstmt.setInt(1, id);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
   }
 
   public static int selectTpLogsByRid(int rid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_subarea_tp where roleid=?");
       pstmt.setInt(1, rid);
       rs = pstmt.executeQuery();
       if (rs.next())
         re = 1;
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return re;
   }
 
   public static int insertTpLogs(int rid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_subarea_tp values (?)");
       pstmt.setInt(1, rid);
       re = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return re;
   }
 
   public static void clearTpLogs()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_subarea_tp");
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
   }
 
   public static ArrayList<TPMainBean> selectSubareaList()
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     TPMainBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("select id,name from xiyou_sky_subarea_info where state<-70 order by id");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new TPMainBean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         list.add(bean);
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return list;
   }
 
   public static TPMainBean selectSubareaTPWin(int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     TPMainBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("select name from xiyou_sky_subarea_info where state=? order by id limit 0,1");
       pstmt.setInt(1, state);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new TPMainBean();
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return bean;
   }
 
   public static int updateSubareaStateByID(int id, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("update xiyou_sky_subarea_info set state = ? where id=?");
       pstmt.setInt(1, state);
       pstmt.setInt(2, id);
       re = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return re;
   }
 
   public static int updateSubareaStateByID65(int id, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("update xiyou_sky_subarea_info set state = ? where id=?");
       pstmt.setInt(1, state);
       pstmt.setInt(2, id);
       re = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return re;
   }
 
   public static int updateSubareaStateByState(int newState, int oldState)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("update xiyou_sky_subarea_info set state = ? where state=?");
       pstmt.setInt(1, newState);
       pstmt.setInt(2, oldState);
       re = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return re;
   }
 
   public static void updateActTime(int id, String start, String end)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ActTimeBean mb = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("update xiyou_hd_time set starttime=?, endtime=? where act_id=?");
       pstmt.setString(1, start);
       pstmt.setString(2, end);
       pstmt.setInt(3, id);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
   }
 
   public static int addUpdateGamePrize(long skyid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("insert into xiyou_upgame_prize values (?)");
       pstmt.setLong(1, skyid);
       re = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return re;
   }
 
   public static int selectUpGame()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int n = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select Count(*) as n from xiyou_upgame_prize");
       rs = pstmt.executeQuery();
       if (rs.next())
         n = rs.getInt("n");
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return n;
   }
 
   public static int selectUpdateGamePrize(long skyid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int n = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from xiyou_upgame_prize where skyid = ?");
       pstmt.setLong(1, skyid);
       rs = pstmt.executeQuery();
       if (rs.next())
         n = 1;
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, pstmt, rs);
     }
     return n;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.HDDAO
 * JD-Core Version:    0.6.2
 */