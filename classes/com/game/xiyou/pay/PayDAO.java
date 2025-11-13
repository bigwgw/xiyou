 package com.game.xiyou.pay;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ChatRecord;
 import com.game.xiyou.bean.EgameUserInfo;
 import com.game.xiyou.bean.PP_PayBeam;
 import com.game.xiyou.bean.Pay19Bean;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SynHandler;
 import com.game.xiyou.pay.bean.PayDetail;
 import com.sjgo5.forum.bean.UserBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class PayDAO
 {
   private static String SELECT_PAY = "select * from xiyou_pay where id = ?";
   private static String SELECT_PAY_BY_TRXID = "select * from xiyou_pay where trxid = ?";
 
   private static String INSERT_SMS_PAY = "insert into xiyou_pay(userid,money,rmb,paytype,payphone,remark,display,cid,confirm_date,creation_date,state) values(?,?,?,?,?,?,?,?,now(),now(),?)";
 
   private static String INSERT_PAY1 = "insert into xiyou_pay(userid,money,rmb,paytype,trxid,remark,state,display,cid,confirm_date,creation_date) values(?,?,?,?,?,?,?,?,?,now(),now())";
 
   private static String INSERT_PAY = "insert into xiyou_pay(userid,rmb,paytype,cardnum,cardpassword,confirm_date,creation_date)values(?,?,?,?,?,now(),now())";
 
   private static String UPDATE_TXID = "update xiyou_pay set trxid = ? where id = ?";
   private static String SELECT_USER_CID = "select b.cid,a.name from xiyou_user_role as a,user as b where a.user_id = b.id and a.id = ?";
   public static final String ADD_ORDER_CODE = "insert into xiyou_pay_code(trxid,payid,message,code,creation_date)values(?,?,?,?,now())";
   public static final String UPDATE_ORDER = "update xiyou_pay set state = ?,remark=?,money=?,confirm_date = now(),display=?,cid=?,name=?,rmb=? where id=?";
   public static final String UPDATE_ORDER_CN_PW = "update xiyou_pay set cardnum=? ,cardpassword=? where id=?";
   public static final String SELECT_CARD_PAY_COUNT = "select count(*) from xiyou_pay where userid = ? and paytype = 1 and state = 1 and remark = ?";
   public static final String INSERT_PRESENT_LOGS = "insert into xiyou_present_logs(roleid,phone,type,creation_date)values(?,?,?,now())";
   public static final String SELECT_SMS_PAY_COUNT = "select count(*) from xiyou_pay where paytype = 3 and payphone = ?";
   public static final String SELECT_PRESENT_LOGS_BYUSERID = "select * from xiyou_present_logs where roleid = ? and type = ?";
   public static final String SELECT_PRESENT_LOGS_BYUSERID_TODAY = "select * from xiyou_present_logs where roleid = ? and type = ? and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())";
   public static final String SELECT_PRESENT_LOGS_PHONE = "select * from xiyou_present_logs where phone = ? and type = ?";
   public static final String SELECT_PRESENT_LOGS_BYUSERID_DAY = "select * from xiyou_present_logs where roleid = ? and type = 5 and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())";
   public static final String SELECT_PRESENT_LOGS_COUNT_BY_TYPE = "select * from xiyou_present_logs where roleid = ? and type = ? and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())";
   public static final String SELECT_PRESENT_LOGS_BYUSERID_MONTH = "select * from xiyou_present_logs where roleid = ? and type = 7 and YEAR(creation_date) = YEAR(now()) and month(creation_date)=month(now())";
   public static final String SELECT_PRESENT_LOGS_BYUSERID_WEEK = "select * from xiyou_present_logs where roleid = ? and type = 6 and YEAR(creation_date) = YEAR(now()) and WEEK(creation_date,1)=WEEK(now(),1)";
   public static final String SELECT_PRESENT_LOGS_BYUSERID_MONTH_type8 = "select * from xiyou_present_logs where roleid = ? and type = 8 and YEAR(creation_date) = YEAR(now()) and month(creation_date)=month(now())";
   public static final String SELECT_PAY_COUNT_DAY = "select sum(rmb) from `xiyou_pay` where userid = ? and state = 1 and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())";
   public static final String SELECT_PAY_COUNT_WEEK = "select sum(rmb) from `xiyou_pay` where userid = ? and state = 1 and YEAR(creation_date) = YEAR(now()) and WEEK(creation_date,1)=WEEK(now(),1)";
   public static final String SELECT_PAY_COUNT_MONTH = "select sum(rmb) from `xiyou_pay` where userid = ? and state = 1 and YEAR(creation_date) = YEAR(now()) and month(creation_date)=month(now())";
   public static final String SELECT_SMS_PAY_COUNT_MONTH = "select count(*) from `xiyou_pay` where userid = ? and paytype = 3 and state = 1 and YEAR(creation_date) = YEAR(now()) and month(creation_date)=month(now())";
   public static final String SELECT_GOLD_COUNT_DAY = "select sum(money) from `xiyou_pay` where userid = ? and state = 1 and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())";
   public static final String SELECT_GOLD_COUNT_WEEK = "select sum(money) from `xiyou_pay` where userid = ? and state = 1 and YEAR(creation_date) = YEAR(now()) and WEEK(creation_date,1)=WEEK(now(),1)";
   public static final String SELECT_GOLD_COUNT_MONTH = "select sum(money) from `xiyou_pay` where userid = ? and state = 1 and YEAR(creation_date) = YEAR(now()) and month(creation_date)=month(now())";
   public static final String SELECT_EX_COUNT_DAY = "select sum(exp) from `xiyou_user_exphd_log` where roleid = ? and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())";
   public static final String SELECT_EX_COUNT_WEEK = "select sum(exp) from `xiyou_user_exphd_log` where roleid = ? and YEAR(creation_date) = YEAR(now()) and WEEK(creation_date,1)=WEEK(now(),1)";
   public static final String SELECT_EX_COUNT_MONTH = "select sum(exp) from `xiyou_user_exphd_log` where roleid = ? and YEAR(creation_date) = YEAR(now()) and month(creation_date)=month(now())";
   public static final String SELECT_TODAY_PAY_DTE_BY_USERID = "select creation_date,hour(timediff(now(),creation_date)) hh,minute(timediff(now(),creation_date)) min from xiyou_pay where userid = ? and to_days(creation_date) = to_days(now()) order by creation_date desc ";
   public static final String SELECT_PAY_COUNT = "select count(*) from xiyou_pay where userid = ? and state = 1 and creation_date > '2009-01-23 00:00:00'";
   public static final String INSERT_SUBAREA_PAY = "insert into xiyou_subarea_pay(payflag,orderid,paytype,paras,creation_date)values(?,?,?,?,now())";
   public static final String SELECT_PAY_MONEY = "select sum(money) from xiyou_pay where userid = ? and state = 1 and creation_date > '2009-07-10 12:00:00'";
   public static final String SELECT_ALL_EX = "select sum(exp) from xiyou_user_exphd_log where roleid = ? and creation_date > '2009-07-10 12:00:00'";
   public static final String SELECT_PAY_CARD_COUNT = "select count(money) from xiyou_pay where userid = ? and state = 1 and paytype>1 and creation_date > '2009-07-10 12:00:00'";
   public static final String SELECT_PAY_SKYK_COUNT = "select count(money) from xiyou_pay where userid = ? and state = 1 and paytype=1 and creation_date > '2009-07-10 12:00:00'";
   public static final String SELECT_PAY_SKYK_COUNT_BEFORE_TODAY = "select count(money) from xiyou_pay where userid = ? and state = 1 and TO_DAYS(creation_date)< TO_DAYS(now())";
   public static final String INSERT_XYSMSPAY_LOG = "insert into user_xysmspay_log(msgid,mobile,roleid,status,rmb,port,creation_date)values(?,?,?,?,?,?,now())";
   public static final String INSERT_19PAY_LOG = "insert into user_19pay_log(orderid,pay_sq,roleid,cardnum,cardpass,request_result,request_resultstr,amount,pay_result,card_status1,card_code1,card_date1,state,creation_date)values(?,?,?,?,?,?,?,?,?,?,?,?,?,now())";
   public static final String SELECT_19PAY_LOG = "select * from user_19pay_log where orderid = ?";
   public static final String UPDATE_19PAY_LOG = "update user_19pay_log set amount=?,pay_result=?,card_status1=?,card_code1=?,card_date1=?,state=? where orderid = ?";
   public static final String INSERT_K007PAY_LOG = "insert into user_ka007pay_log(orderid,tranorder,roleid,transtat,ka007datetime,cardnum,cardpass,creation_date)values(?,?,?,?,?,?,?,now())";
   public static final String SELECT_K007PAY_LOG_BY_ORDERID = "select * from user_ka007pay_log where orderid = ?";
   public static final String UPDATE_K007PAY_TRANSTAT = "update user_ka007pay_log set transtat = ?,traninfo=? where orderid = ?";
   public static final String SELECT_PLAYER_PAY_BY_USERID = "SELECT * FROM xiyou_pay where userid = ? and state = 1 and to_days(creation_date) = to_days(?);";
   public static final String SELECT_SMS_COUNT_TODAY = "SELECT userid,payphone,count(payphone) as a FROM xiyou_pay where paytype = 3 and to_days(creation_date) = to_days(now()) group by payphone order by a desc";
   public static final String SELECT_SMS_COUNT_MONTH = "select userid,payphone,count(payphone) as a from xiyou_pay  where paytype = 3 and  DATE_FORMAT(creation_date,'%Y%m') = DATE_FORMAT(CURDATE(),'%Y%m')  group by payphone order by a desc";
   public static final String INSERT_SMS_TEMP = "insert into xiyou_sms_pay_temp(mobile,userid,create_date)values(?,?,now())";
   public static final String DELETE_SMS_TEMP = "delete from xiyou_sms_pay_temp";
   public static final String SELECT_SMS_TEMP = "select * from xiyou_sms_pay_temp where to_days(create_date) = to_days(now())";
   public static final String SELECT_USER_GOLD_LOGS = "SELECT sum(gold) FROM  xiyou_log_gold where user_id = ? and gold < 0 and to_days(creation_date)=to_days(now()) and type in(6,7,9,11,17,20,22,25,50,51,60)";
   public static final String SELECT_TODAY_PAY_COUNT_BY_USERID = "select count(id) from xiyou_pay where userid = ? and to_days(creation_date) = to_days(now())";
   public static final String SELECT_USER_SMS_TOTAL_MONEY_BY_USERID = "select sum(rmb) from xiyou_pay where userid = ? and paytype =3 and state=1";
   public static final String SELECT_USER_SMS_COUNT_BY_USERID = "select count(id) from xiyou_pay where userid = ? and to_days(creation_date) = to_days(now()) and paytype = 3";
   public static final String SELECT_HMD_BY_ROLEID = " select exp from sanguo_hmd_log where exp=?";
   public static final String INSERT_OL_ERROR_INFO = " insert into sanguo_ol_error (sub_id,skyid,roleid,log,creation_date) values(?,?,?,?,now())";
   public static final String SELECT_MASTER_PR = " select exp,s_exp from sanguo_online_exp where subid=? ";
   public static final String UPDATE_MASTER_PR = " update sanguo_online_exp set exp=exp-? where subid=? ";
   public static final String UPDATE_EXP_SETTING = " update xiyou_exp_setting set val=? where type=? ";
   public static final String SELECT_EXP_SETTING = " select val from xiyou_exp_setting where type=?";
   public static final String ADD_EXP_TMP = " insert into sanguo_exp_tmp (nr,creation_date)values(?,now())";
   public static final String DEL_EXP_TMP = " delete from sanguo_exp_tmp  where now()-creation_date>800";
   public static final String ADD_EXP_LOG = "insert into xiyou_user_exphd_log   (roleid,exp,lvl,creation_date) values (?,?,?,now())";
   public static final String UPDATE_ORDER_USERPHONE = "update xiyou_pay set userphone=? where id=?";
   private static String INSERT_PP_PAY_1002 = "insert into xiyou_pp_pay_1002 (pp_orderid,orderid,state,money,pp_user,cardtype,creation_date)values(?,?,0,?,?,?,now())";
   public static final String UPDATE_ORDER_SAVE_CID = "update xiyou_pay set state = ?,remark=?,money=?,confirm_date = now(),display=?,name=?,rmb=? where id=?";
   public static final String UPDATE_ORDER_SAVE_CID1 = "update xiyou_pay set state = ?,remark=?,confirm_date = now(),display=?,name=? where id=?";
   public static final String UPDATE_ORDER_cardnum = "update xiyou_pay set cardnum = ?,cardpassword = ?  where id=? ";
   public static final String UPDATE_NEW_UC_ORDER_SAVE_CID = "update xiyou_pay set state = ?,remark=?,money=?,confirm_date = now(),display=?,name=?,rmb=?,paytype=? where id=?";
   public static final String UPDATE_ORDER_SAVE_CID1_for_360 = "update xiyou_pay set state = ?,remark=?,money=?,confirm_date = now(),display=?,name=?,rmb=?,paytype=?,cardnum=?,cardpassword=? where id=?";
   private static String UPDATE_PP_PAY_STATE_1002 = "update xiyou_pp_pay_1002 set state=? where id=?";
   private static String INSERT_PP_PAY = "insert into xiyou_pp_pay values(?,?,0,?,?,?,?,now())";
   private static String SELECT_PP_PAY_LIST_1002 = "select id,pp_orderid,orderid,pp_user,money,cardtype from `xiyou_pp_pay_1002` where state=0 ";
   private static String SELECT_PP_PAY_LIST = "select pp_orderid,orderid,pp_user,money,cid,cardtype from `xiyou_pp_pay` where state=0 ";
   private static String UPDATE_PP_PAY_STATE = "update xiyou_pp_pay set state=? where pp_orderid=? and cid=?";
 
   private static String INSERT_PAY_J = "insert into xiyou_pay(userid,rmb,paytype,cardnum,cardpassword,cid,confirm_date,creation_date,main_userid)values(?,?,?,?,?,?,now(),now(),?)";
 
   private static String INSERT_PAY_J_OLD = "insert into xiyou_pay(userid,rmb,paytype,cardnum,cardpassword,cid,confirm_date,creation_date)values(?,?,?,?,?,?,now(),now())";
 
   private static String INSERT_PAY_YDMM = "insert into xiyou_pay(userid,rmb,paytype,cardnum,cardpassword,cid,confirm_date,creation_date,trxid)values(?,?,?,?,?,?,now(),now(),?)";
   public static final String SELECT_HFPAY_COUNT_MONTH = "select sum(rmb) from `xiyou_pay` where userid = ? and cid in(100,1000) and state = 1 and YEAR(creation_date) = YEAR(now()) and month(creation_date)=month(now())";
   public static final String SELECT_HFPAY_COUNT_MONTH1 = "select sum(rmb) from `xiyou_pay` where userid = ? and cid in(100,1000) and state = 1 and YEAR(creation_date) = YEAR(now()) and month(creation_date)=month(now()) and day(creation_date) < 25 ";
   public static final String INSERT_IOS_PAY = "insert into xiyou_pay(userid, money, rmb, paytype, trxid, remark, state, cid, confirm_date, creation_date, main_userid) values (?, ?, ?, ?, ?, ?, ?, ?, now(), now(),?)";
   public static final String UPDATE_PRESENT_LOGS_COUNT = "update xiyou_present_logs set count = count + 1 where roleid = ? and type = ? and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())";
 
   public static int getUserSmsCountByUserid(int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(id) from xiyou_pay where userid = ? and to_days(creation_date) = to_days(now()) and paytype = 3");
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static int getUserGoldLogs(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT sum(gold) FROM  xiyou_log_gold where user_id = ? and gold < 0 and to_days(creation_date)=to_days(now()) and type in(6,7,9,11,17,20,22,25,50,51,60)");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getInt(1);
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
     catch (Exception localException12) {
     }
     return 0;
   }
 
   public static ArrayList<PayDetail> getSmsTemp() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_sms_pay_temp where to_days(create_date) = to_days(now())");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         PayDetail bean = new PayDetail();
         bean.setUserid(rs.getInt("userid"));
         bean.setPhone(rs.getString("mobile"));
         bean.setCreation_date(rs.getString("create_date"));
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
 
   public static boolean deleteSmsTemp() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_sms_pay_temp");
       pstmt.executeUpdate();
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
     return true;
   }
 
   public static boolean insertSmsTemp(String mobile, int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_sms_pay_temp(mobile,userid,create_date)values(?,?,now())");
       pstmt.setString(1, mobile);
       pstmt.setInt(2, userid);
       pstmt.executeUpdate();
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
     return true;
   }
 
   public static ArrayList<PayDetail> getSmsCountMonth() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select userid,payphone,count(payphone) as a from xiyou_pay  where paytype = 3 and  DATE_FORMAT(creation_date,'%Y%m') = DATE_FORMAT(CURDATE(),'%Y%m')  group by payphone order by a desc");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         PayDetail bean = new PayDetail();
         bean.setUserid(rs.getInt("userid"));
         bean.setPhone(rs.getString("payphone"));
         bean.setId(rs.getInt("a"));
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
 
   public static ArrayList<PayDetail> getSmsCountToday() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT userid,payphone,count(payphone) as a FROM xiyou_pay where paytype = 3 and to_days(creation_date) = to_days(now()) group by payphone order by a desc");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         PayDetail bean = new PayDetail();
         bean.setUserid(rs.getInt("userid"));
         bean.setPhone(rs.getString("payphone"));
         bean.setId(rs.getInt("a"));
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
 
   public static ArrayList<PayDetail> getPlayerPayByUserid(int userid, String date) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_pay where userid = ? and state = 1 and to_days(creation_date) = to_days(?);");
       pstmt.setInt(1, userid);
       pstmt.setString(2, date);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         PayDetail bean = new PayDetail();
         bean.setUserid(rs.getInt("userid"));
         bean.setMoney(rs.getInt("money"));
         bean.setRmb(rs.getInt("rmb"));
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
 
   public static Pay19Bean get19PayByOrderid(String order)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Pay19Bean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from user_19pay_log where orderid = ?");
       pstmt.setString(1, order);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new Pay19Bean();
         bean.setOrderid(rs.getString("orderid"));
         bean.setAmount(rs.getString("amount"));
         bean.setCard_code1(rs.getString("card_code1"));
         bean.setCard_date1(rs.getString("card_date1"));
         bean.setCard_status1(rs.getString("card_status1"));
         bean.setCardnum(rs.getString("cardnum"));
         bean.setCardpass(rs.getString("cardpass"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setPay_sq(rs.getString("pay_sq"));
         bean.setRequest_result(rs.getString("request_result"));
         bean.setPay_result(rs.getString("pay_result"));
         bean.setRequest_resultstr(rs.getString("request_resultstr"));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setState(rs.getInt("state"));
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
 
   public static boolean updateKa007TranStat(String orderid, int transtat, String traninfo) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update user_ka007pay_log set transtat = ?,traninfo=? where orderid = ?");
       pstmt.setInt(1, transtat);
       pstmt.setString(2, traninfo);
       pstmt.setString(3, orderid);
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
 
   public static boolean insertK007PayLog(String orderid, String tranorder, int roleid, int transtat, String ka007datetime, String cardnum, String cardpass) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user_ka007pay_log(orderid,tranorder,roleid,transtat,ka007datetime,cardnum,cardpass,creation_date)values(?,?,?,?,?,?,?,now())");
       pstmt.setString(1, orderid);
       pstmt.setString(2, tranorder);
       pstmt.setInt(3, roleid);
       pstmt.setInt(4, transtat);
       pstmt.setString(5, ka007datetime);
       pstmt.setString(6, cardnum);
       pstmt.setString(7, cardpass);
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
 
   public static boolean insert19PayLog(String orderid, String pay_sq, int roleid, String cardnum, String cardpass, String request_result, String request_resultstr, String amount, String pay_result, String card_status1, String card_code1, String card_date1, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user_19pay_log(orderid,pay_sq,roleid,cardnum,cardpass,request_result,request_resultstr,amount,pay_result,card_status1,card_code1,card_date1,state,creation_date)values(?,?,?,?,?,?,?,?,?,?,?,?,?,now())");
       pstmt.setString(1, orderid);
       pstmt.setString(2, pay_sq);
       pstmt.setInt(3, roleid);
       pstmt.setString(4, cardnum);
       pstmt.setString(5, cardpass);
       pstmt.setString(6, request_result);
       pstmt.setString(7, request_resultstr);
       pstmt.setString(8, amount);
       pstmt.setString(9, pay_result);
       pstmt.setString(10, card_status1);
       pstmt.setString(11, card_code1);
       pstmt.setString(12, card_date1);
       pstmt.setInt(13, state);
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
 
   public static boolean update19PayLog(String orderid, String amount, String pay_result, String card_status1, String card_code1, String card_date1, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update user_19pay_log set amount=?,pay_result=?,card_status1=?,card_code1=?,card_date1=?,state=? where orderid = ?");
       pstmt.setString(1, amount);
       pstmt.setString(2, pay_result);
       pstmt.setString(3, card_status1);
       pstmt.setString(4, card_code1);
       pstmt.setString(5, card_date1);
       pstmt.setInt(6, state);
       pstmt.setString(7, orderid);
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
 
   public static boolean insertXySmsPayLogs(String msgid, int roleid, int status, String mobile, int rmb, String port) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user_xysmspay_log(msgid,mobile,roleid,status,rmb,port,creation_date)values(?,?,?,?,?,?,now())");
       pstmt.setString(1, msgid);
       pstmt.setString(2, mobile);
       pstmt.setInt(3, roleid);
       pstmt.setInt(4, status);
       pstmt.setInt(5, rmb);
       pstmt.setString(6, port);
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
 
   public static int getPayMoneyAfter20090710(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(money) from xiyou_pay where userid = ? and state = 1 and creation_date > '2009-07-10 12:00:00'");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
     }
     catch (Exception e) {
       count = -1;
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
 
   public static int getAllEX(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(exp) from xiyou_user_exphd_log where roleid = ? and creation_date > '2009-07-10 12:00:00'");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static int getPayCARD_CountAfter20090710(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(money) from xiyou_pay where userid = ? and state = 1 and paytype>1 and creation_date > '2009-07-10 12:00:00'");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static int getPaySkyK_CountAfter20090710(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(money) from xiyou_pay where userid = ? and state = 1 and paytype=1 and creation_date > '2009-07-10 12:00:00'");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static int getPaySkyK_CountBefore_Today(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(money) from xiyou_pay where userid = ? and state = 1 and TO_DAYS(creation_date)< TO_DAYS(now())");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static boolean insertSubAreaPay(String payflag, String orderid, String paytype, String paras)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_subarea_pay(payflag,orderid,paytype,paras,creation_date)values(?,?,?,?,now())");
       pstmt.setString(1, payflag);
       pstmt.setString(2, orderid);
       pstmt.setString(3, paytype);
       pstmt.setString(4, paras);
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
 
   public static boolean insertPresentLogs(int roleid, String phone, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_present_logs(roleid,phone,type,creation_date)values(?,?,?,now())");
       pstmt.setInt(1, roleid);
       pstmt.setString(2, phone);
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
 
   public static boolean exitPresentBySkyID(long skyid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from xiyou_present_logs where roleid = ? and type = ?");
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, type);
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
       try
       {
         rs.close();
       }
       catch (Exception localException7)
       {
       }
       try
       {
         pstmt.close();
       }
       catch (Exception localException8)
       {
       }
       try
       {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       rs.close();
     }
     catch (Exception localException10)
     {
     }
     try
     {
       pstmt.close();
     }
     catch (Exception localException11)
     {
     }
     try
     {
       con.close();
     }
     catch (Exception localException12)
     {
     }
 
     return false;
   }
 
   public static int getPayCount(int roleid, int money) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(*) from xiyou_pay where userid = ? and paytype = 1 and state = 1 and remark = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, money);
       rs = pstmt.executeQuery();
       if (rs.next())
         id = rs.getInt(1);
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
     return id;
   }
 
   public static boolean exitPresentByPhone(String phone, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_present_logs where phone = ? and type = ?");
       pstmt.setString(1, phone);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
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
     catch (Exception localException12) {
     }
     return false;
   }
 
   public static boolean exitPresentByRoleid(int roleid, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_present_logs where roleid = ? and type = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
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
     catch (Exception localException12) {
     }
     return false;
   }
 
   public static boolean exitPresentByRoleid_Today(int roleid, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_present_logs where roleid = ? and type = ? and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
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
     catch (Exception localException12) {
     }
     return false;
   }
 
   public static boolean exitPresentByType5(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_present_logs where roleid = ? and type = 5 and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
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
     catch (Exception localException12) {
     }
     return false;
   }
 
   public static boolean exitPresentByType7(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_present_logs where roleid = ? and type = 7 and YEAR(creation_date) = YEAR(now()) and month(creation_date)=month(now())");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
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
     catch (Exception localException12) {
     }
     return false;
   }
 
   public static boolean exitPresentByType8(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_present_logs where roleid = ? and type = 8 and YEAR(creation_date) = YEAR(now()) and month(creation_date)=month(now())");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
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
     catch (Exception localException12) {
     }
     return false;
   }
 
   public static int getPresentCountByType(int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_present_logs where roleid = ? and type = ? and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt("count");
     }
     catch (Exception e) {
       e.printStackTrace();
       return 10;
     } finally {
       try {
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
 
   public static boolean updatePresentLogsCount(int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_present_logs set count = count + 1 where roleid = ? and type = ? and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return false;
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
     return true;
   }
 
   public static int getSmsPayCountMonth(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(*) from `xiyou_pay` where userid = ? and paytype = 3 and state = 1 and YEAR(creation_date) = YEAR(now()) and month(creation_date)=month(now())");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static int getPayCountAfter20090123(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(*) from xiyou_pay where userid = ? and state = 1 and creation_date > '2009-01-23 00:00:00'");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static int getPayCountMonth(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(rmb) from `xiyou_pay` where userid = ? and state = 1 and YEAR(creation_date) = YEAR(now()) and month(creation_date)=month(now())");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static int getGoldCountMonth(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(money) from `xiyou_pay` where userid = ? and state = 1 and YEAR(creation_date) = YEAR(now()) and month(creation_date)=month(now())");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
     }
     catch (Exception localException)
     {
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
 
   public static int getEXCountMonth(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(exp) from `xiyou_user_exphd_log` where roleid = ? and YEAR(creation_date) = YEAR(now()) and month(creation_date)=month(now())");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static int getPayCountWeek(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(rmb) from `xiyou_pay` where userid = ? and state = 1 and YEAR(creation_date) = YEAR(now()) and WEEK(creation_date,1)=WEEK(now(),1)");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static int getGoldCountWeek(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(money) from `xiyou_pay` where userid = ? and state = 1 and YEAR(creation_date) = YEAR(now()) and WEEK(creation_date,1)=WEEK(now(),1)");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static int getEXCountWeek(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(exp) from `xiyou_user_exphd_log` where roleid = ? and YEAR(creation_date) = YEAR(now()) and WEEK(creation_date,1)=WEEK(now(),1)");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static int getPayCountDay(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(rmb) from `xiyou_pay` where userid = ? and state = 1 and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static int getGoldCountDay(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(money) from `xiyou_pay` where userid = ? and state = 1 and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static int getEXCountDay(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(exp) from `xiyou_user_exphd_log` where roleid = ? and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static boolean exitPresentByType6(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_present_logs where roleid = ? and type = 6 and YEAR(creation_date) = YEAR(now()) and WEEK(creation_date,1)=WEEK(now(),1)");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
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
     catch (Exception localException12) {
     }
     return false;
   }
 
   public static int getSMSPayCount(String phone) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(*) from xiyou_pay where paytype = 3 and payphone = ?");
       pstmt.setString(1, phone);
       rs = pstmt.executeQuery();
       if (rs.next())
         id = rs.getInt(1);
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
     return id;
   }
 
   public static boolean insertSmsPay(int userid, int money, int rmb, int paytype, String payphone, String remark, int display, int cid) {
     return insertSmsPay(userid, money, rmb, paytype, payphone, remark, display, cid, 1);
   }
 
   public static boolean insertSmsPay(int userid, int money, int rmb, int paytype, String payphone, String remark, int display, int cid, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_SMS_PAY);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, money);
       pstmt.setInt(3, rmb);
       pstmt.setInt(4, paytype);
       pstmt.setString(5, payphone);
       pstmt.setString(6, remark);
       pstmt.setInt(7, display);
       pstmt.setInt(8, cid);
       pstmt.setInt(9, state);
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
 
   public static boolean updateOrder(long orderid, int state, String remark, int money, int display, int cid, String name, int rmb) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_pay set state = ?,remark=?,money=?,confirm_date = now(),display=?,cid=?,name=?,rmb=? where id=?");
       pstmt.setInt(1, state);
       pstmt.setString(2, Tools.getString_gbk_to_iso(remark));
       pstmt.setInt(3, money);
       pstmt.setInt(4, display);
       pstmt.setInt(5, cid);
       pstmt.setString(6, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(7, rmb);
       pstmt.setLong(8, orderid);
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
     if (state == 1) {
       SynHandler.addCardPayAct(orderid);
     }
     return true;
   }
 
   public static boolean addOrderCode(String trxid, long payid, String message, int code)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_pay_code(trxid,payid,message,code,creation_date)values(?,?,?,?,now())");
       pstmt.setString(1, trxid);
       pstmt.setLong(2, payid);
       pstmt.setString(3, message);
       pstmt.setInt(4, code);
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
 
   public static boolean updatTxid(long id, String txid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_TXID);
       pstmt.setString(1, txid);
       pstmt.setLong(2, id);
       pstmt.executeUpdate();
     } catch (Exception e) {
       return false;
     } finally {
       try {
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
     return true;
   }
 
   public static synchronized long insertPayForJava(int userid, int rmb, int paytype, String cardnum, String cardpassword, int cid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     long a = 0L;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_PAY_J);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, rmb);
       pstmt.setInt(3, paytype);
       pstmt.setString(4, cardnum);
       pstmt.setString(5, cardpassword);
       pstmt.setInt(6, cid);
       String merid = RoleLogic.selectMainUserID(userid);
       pstmt.setString(7, merid);
       pstmt.executeUpdate();
       pstmt.close();
       pstmt = con.prepareStatement("select LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next())
         a = rs.getInt(1);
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
     return a;
   }
 
   public static synchronized long insertPayForYDMM(int userid, int rmb, int paytype, String cardnum, String cardpassword, int cid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     long a = 0L;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_PAY_J_OLD);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, rmb);
       pstmt.setInt(3, paytype);
       pstmt.setString(4, cardnum);
       pstmt.setString(5, cardpassword);
       pstmt.setInt(6, cid);
       pstmt.executeUpdate();
       pstmt.close();
       pstmt = con.prepareStatement("select LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next())
         a = rs.getInt(1);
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
     return a;
   }
 
   public static synchronized long insertPayForYDMM(int userid, int rmb, int paytype, String cardnum, String cardpassword, int cid, long trxid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     long a = 0L;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_PAY_YDMM);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, rmb);
       pstmt.setInt(3, paytype);
       pstmt.setString(4, cardnum);
       pstmt.setString(5, cardpassword);
       pstmt.setInt(6, cid);
       pstmt.setString(7, trxid);
       pstmt.executeUpdate();
       pstmt.close();
       pstmt = con.prepareStatement("select LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next())
         a = rs.getInt(1);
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
     return a;
   }
 
   public static synchronized long insertPay(int userid, int rmb, int paytype, String cardnum, String cardpassword) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     long a = 0L;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_PAY);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, rmb);
       pstmt.setInt(3, paytype);
       pstmt.setString(4, cardnum);
       pstmt.setString(5, cardpassword);
       pstmt.executeUpdate();
       pstmt.close();
       pstmt = con.prepareStatement("select LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next())
         a = rs.getInt(1);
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
     return a;
   }
 
   public static boolean insertPay(int userid, int gold, int rmb, int paytype, int state, int display, int cid, String trxid, String remark)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_PAY1);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, gold);
       pstmt.setInt(3, rmb);
       pstmt.setInt(4, paytype);
       pstmt.setString(5, trxid);
       pstmt.setString(6, remark);
       pstmt.setInt(7, state);
       pstmt.setInt(8, display);
       pstmt.setInt(9, cid);
       pstmt.executeUpdate();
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
     return true;
   }
 
   public static UserBean getUserCid(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_CID);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new UserBean();
         bean.setId(rs.getInt("b.cid"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("a.name")));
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
 
   public static PayDetail getPay(long payid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     PayDetail bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PAY);
       pstmt.setLong(1, payid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new PayDetail();
         bean.setId(rs.getLong("id"));
         bean.setUserid(rs.getInt("userid"));
         bean.setMoney(rs.getInt("money"));
         bean.setState(rs.getInt("state"));
         bean.setPaytype(rs.getInt("paytype"));
         bean.setRmb(rs.getInt("rmb"));
         bean.setDisplay(rs.getInt("display"));
         bean.setCardnum(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cardnum")));
         bean.setCardpasswrod(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cardpassword")));
         bean.setCreation_date(Tools.getString_ISO_8859_1_to_gbk(rs.getString("creation_date")));
         bean.setCid(rs.getInt("cid"));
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
 
   public static PayDetail getPayByTrxid(String trxid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     PayDetail bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PAY_BY_TRXID);
       pstmt.setString(1, trxid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new PayDetail();
         bean.setId(rs.getLong("id"));
         bean.setUserid(rs.getInt("userid"));
         bean.setMoney(rs.getInt("money"));
         bean.setState(rs.getInt("state"));
         bean.setPaytype(rs.getInt("paytype"));
         bean.setRmb(rs.getInt("rmb"));
         bean.setDisplay(rs.getInt("display"));
         bean.setCardnum(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cardnum")));
         bean.setCardpasswrod(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cardpassword")));
         bean.setCreation_date(Tools.getString_ISO_8859_1_to_gbk(rs.getString("creation_date")));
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
 
   public static boolean updateOrder_CN_PW(long orderid, String CN, String PW)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_pay set cardnum=? ,cardpassword=? where id=?");
       pstmt.setString(1, CN);
       pstmt.setString(2, PW);
       pstmt.setLong(3, orderid);
 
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
 
   public static boolean isHMD(long exp)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(" select exp from sanguo_hmd_log where exp=?");
       pstmt.setLong(1, exp);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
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
     catch (Exception localException12) {
     }
     return false;
   }
 
   public static int save_online_error(ChatRecord info)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(" insert into sanguo_ol_error (sub_id,skyid,roleid,log,creation_date) values(?,?,?,?,now())");
 
       pstmt.setInt(1, SanGuoUtil.SUBAREA_ID);
       pstmt.setLong(2, info.getId());
       pstmt.setLong(3, info.getFuserid());
 
       String cnum = info.getFname();
       String cpwd = info.getTname();
       int am = info.getTuserid();
 
       String tmp_v = SanGuoUtil.SUBAREA_ID + "," + info.getId() + "," + cnum + "," + cpwd + "," + am;
 
       String log = new String(PayUtil.encodeBase64(tmp_v.getBytes()));
 
       pstmt.setString(4, log);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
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
     return 1;
   }
 
   public static int[] getMaster_PR()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int[] rtn = new int[2];
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(" select exp,s_exp from sanguo_online_exp where subid=? ");
 
       pstmt.setInt(1, SanGuoUtil.SUBAREA_ID);
 
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         rtn[0] = rs.getInt("exp");
         rtn[1] = rs.getInt("s_exp");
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
 
   public static int update_Master_PR(int exp)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(" update sanguo_online_exp set exp=exp-? where subid=? ");
       pstmt.setInt(1, exp);
       pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
 
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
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
     return 1;
   }
 
   public static int set_exp_setting_int(int type, int values)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" update xiyou_exp_setting set val=? where type=? ");
       pstmt.setInt(1, values);
       pstmt.setInt(2, type);
 
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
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
     return 1;
   }
 
   public static int get_exp_setting_int(int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" select val from xiyou_exp_setting where type=?");
       pstmt.setInt(1, type);
       rs = pstmt.executeQuery();
       if (rs.next())
         rtn = rs.getInt(1);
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
 
   public static int add_exp_log(int roleid, int gold, int lvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_user_exphd_log   (roleid,exp,lvl,creation_date) values (?,?,?,now())");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, gold);
       pstmt.setInt(3, lvl);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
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
 
   public static int set_exp_info(String nr) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(" insert into sanguo_exp_tmp (nr,creation_date)values(?,now())");
       pstmt.setString(1, nr);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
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
 
   public static boolean insertPresentLogsBySkyID(long skyid, String phone, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("insert into xiyou_present_logs(roleid,phone,type,creation_date)values(?,?,?,now())");
       pstmt.setLong(1, skyid);
       pstmt.setString(2, phone);
       pstmt.setInt(3, type);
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
       try
       {
         pstmt.close();
       }
       catch (Exception localException5)
       {
       }
       try
       {
         con.close();
       }
       catch (Exception localException6)
       {
       }
     }
     try
     {
       pstmt.close();
     }
     catch (Exception localException7)
     {
     }
     try
     {
       con.close();
     }
     catch (Exception localException8)
     {
     }
 
     return false;
   }
 
   public static int del_exp_tmp()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(" delete from sanguo_exp_tmp  where now()-creation_date>800");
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
       } catch (Exception localException4) {
       }
     }
     return rtn;
   }
 
   public static int getCardPayCount(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(*) from xiyou_pay where userid = ? and state = 1");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         count = rs.getInt(1);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       }
       catch (Exception localException1)
       {
       }
       try
       {
         pstmt.close();
       }
       catch (Exception localException2)
       {
       }
       try
       {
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
       }
       catch (Exception localException4)
       {
       }
       try
       {
         pstmt.close();
       }
       catch (Exception localException5)
       {
       }
       try
       {
         con.close();
       }
       catch (Exception localException6)
       {
       }
     }
     return count;
   }
 
   public static boolean updateOrder_Userphone(long orderid, String userphone)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_pay set userphone=? where id=?");
       pstmt.setString(1, userphone);
       pstmt.setLong(2, orderid);
 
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
 
   public static boolean insertPP_Pay_BDDK1002(String pp_orderid, String orderid, int money, int pp_user, int cid, int cardtype)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(INSERT_PP_PAY_1002);
       pstmt.setString(1, pp_orderid);
       pstmt.setString(2, orderid);
       pstmt.setLong(3, money);
       pstmt.setLong(4, pp_user);
       pstmt.setInt(5, cardtype);
 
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
 
   public static boolean updateOrder_saveCid(long orderid, int state, String remark, int money, int display, String name, int rmb) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_pay set state = ?,remark=?,money=?,confirm_date = now(),display=?,name=?,rmb=? where id=?");
       pstmt.setInt(1, state);
       pstmt.setString(2, Tools.getString_gbk_to_iso(remark));
       pstmt.setInt(3, money);
       pstmt.setInt(4, display);
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(6, rmb);
       pstmt.setLong(7, orderid);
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
     if (state == 1) {
       SynHandler.addCardPayAct(orderid);
     }
     return true;
   }
 
   public static boolean updateOrder_saveCid_NotChangeRmb(long orderid, int state, String remark, int money, int display, String name, int rmb) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_pay set state = ?,remark=?,confirm_date = now(),display=?,name=? where id=?");
       pstmt.setInt(1, state);
       pstmt.setString(2, Tools.getString_gbk_to_iso(remark));
       pstmt.setInt(3, display);
       pstmt.setString(4, Tools.getString_gbk_to_iso(name));
       pstmt.setLong(5, orderid);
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
     if (state == 1) {
       SynHandler.addCardPayAct(orderid);
     }
     return true;
   }
 
   public static boolean updateNEWUCOrder_saveCid(long orderid, int state, String remark, int money, int display, String name, int rmb, int payway) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_pay set state = ?,remark=?,money=?,confirm_date = now(),display=?,name=?,rmb=?,paytype=? where id=?");
       pstmt.setInt(1, state);
       pstmt.setString(2, Tools.getString_gbk_to_iso(remark));
       pstmt.setInt(3, money);
       pstmt.setInt(4, display);
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(6, rmb);
       pstmt.setInt(7, payway);
       pstmt.setLong(8, orderid);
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
     if (state == 1) {
       SynHandler.addCardPayAct(orderid);
     }
     return true;
   }
 
   public static boolean updateOrder_saveCid_NotChangeRmb_for_360(long orderid, int state, String remark, int money, int display, String name, int rmb, int payway, String cardnum, String cardpwd) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_pay set state = ?,remark=?,money=?,confirm_date = now(),display=?,name=?,rmb=?,paytype=?,cardnum=?,cardpassword=? where id=?");
       pstmt.setInt(1, state);
       pstmt.setString(2, Tools.getString_gbk_to_iso(remark));
       pstmt.setInt(3, money);
       pstmt.setInt(4, display);
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(6, rmb);
       pstmt.setInt(7, payway);
       pstmt.setString(8, cardnum);
       pstmt.setString(9, cardpwd);
       pstmt.setLong(10, orderid);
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
     if (state == 1) {
       SynHandler.addCardPayAct(orderid);
     }
     return true;
   }
 
   public static boolean updateOrder_ydmm(String trxid, int state, String remark, int money, int display, String name, int rmb, int payway, String cardnum) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_pay set state = ?,remark=?,money=?,confirm_date = now(),display=?,name=?,rmb=?,paytype=?,cardnum=? where trxid=?");
       pstmt.setInt(1, state);
       pstmt.setString(2, Tools.getString_gbk_to_iso(remark));
       pstmt.setInt(3, money);
       pstmt.setInt(4, display);
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(6, rmb);
       pstmt.setInt(7, payway);
       pstmt.setString(8, cardnum);
       pstmt.setString(9, trxid);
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
 
   public static boolean updatePP_Pay_State_BDDK1002(int id, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(UPDATE_PP_PAY_STATE_1002);
       pstmt.setInt(1, state);
       pstmt.setInt(2, id);
 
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
 
   public static boolean insertPP_Pay(long pp_orderid, String orderid, int money, int pp_user, int cid, int cardtype)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(INSERT_PP_PAY);
       pstmt.setLong(1, pp_orderid);
       pstmt.setString(2, orderid);
       pstmt.setLong(3, money);
       pstmt.setLong(4, pp_user);
       pstmt.setInt(5, cid);
       pstmt.setInt(6, cardtype);
 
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
 
   public static ArrayList<PP_PayBeam> getPP_Pay_list_BDDK1002() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SELECT_PP_PAY_LIST_1002);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         PP_PayBeam v = new PP_PayBeam();
         v.setId(rs.getInt("id"));
         v.setS_pp_orderid(rs.getString("pp_orderid"));
         v.setSg_orderid(rs.getString("orderid"));
         v.setPp_userid(rs.getLong("pp_user"));
         v.setAmount(rs.getInt("money"));
         v.setCardtype(rs.getInt("cardtype"));
         list.add(v);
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
 
   public static ArrayList<PP_PayBeam> getPP_Pay_list() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SELECT_PP_PAY_LIST);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         PP_PayBeam v = new PP_PayBeam();
         v.setPp_orderid(rs.getLong("pp_orderid"));
         v.setSg_orderid(rs.getString("orderid"));
         v.setPp_userid(rs.getLong("pp_user"));
         v.setAmount(rs.getInt("money"));
         v.setCid(rs.getInt("cid"));
         v.setCardtype(rs.getInt("cardtype"));
         list.add(v);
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
 
   public static boolean updatePP_Pay_State(long pp_orderid, int state, int cid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(UPDATE_PP_PAY_STATE);
       pstmt.setInt(1, state);
       pstmt.setLong(2, pp_orderid);
       pstmt.setInt(3, cid);
 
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
 
   public static int isSendCortegeBySkyid(String skyid, int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int state = -1;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from `xiyou_hd_send_cortege` where skyid=? and roleid=? and type=1 ");
       pstmt.setString(1, skyid);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         state = rs.getInt("state");
         return state;
       }
     } catch (Exception e) {
       e.printStackTrace();
       return -1;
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
     return -1;
   }
 
   public static int isSendCortegeBySkyid(String skyid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int state = -1;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from `xiyou_hd_send_cortege` where skyid=?  and type=1 ");
       pstmt.setString(1, skyid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         state = rs.getInt("state");
         return state;
       }
     } catch (Exception e) {
       e.printStackTrace();
       return -1;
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
 
   public static boolean insertSendCortege(String skyid, int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("insert into xiyou_hd_send_cortege(skyid,state,creation_date,type,roleid,subarea) values(?,0,now(),1,?,?)");
       pstmt.setString(1, skyid);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, SanGuoUtil.getSubAreaId());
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
 
   public static boolean updateSendCortege(String skyid, int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("update xiyou_hd_send_cortege set state=1 where skyid=? and roleid=?");
       pstmt.setString(1, skyid);
       pstmt.setInt(2, roleid);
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
 
   public static int getEgameUserInfo(int userid, int subareaid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int result = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from egame_user_info where userid =? and subareaid = ?");
       pstmt.setInt(1, userid);
       pstmt.setInt(2, subareaid);
       rs = pstmt.executeQuery();
       while (rs.next())
         result = rs.getInt("egame_id");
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
 
   public static int insertEgameUserInfo(int userid, int subareaid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int result = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("insert into egame_user_info(userid,subareaid,createtime)values(?,?,now())");
       pstmt.setInt(1, userid);
       pstmt.setInt(2, subareaid);
       int r = pstmt.executeUpdate();
       if (r > 0) {
         pstmt = con.prepareStatement("SELECT LAST_INSERT_ID()");
         rs = pstmt.executeQuery();
         if (rs.next())
           result = rs.getInt(1);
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
       } catch (Exception localException4) {
       }
     }
     return result;
   }
 
   public static EgameUserInfo getEgameUserInfo(Integer egameuserid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     EgameUserInfo userInfo = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from egame_user_info where egame_id =? ");
       pstmt.setInt(1, egameuserid.intValue());
       rs = pstmt.executeQuery();
       while (rs.next()) {
         userInfo = new EgameUserInfo();
         userInfo.setUserid(rs.getInt("userid"));
         userInfo.setSubareaid(rs.getInt("subareaid"));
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
     return userInfo;
   }
 
   public static void insertMsgPayInfo(String userid, String resultmsg, String toolcode, String toolcounts, String subareaid, String respPayString)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("insert into msg_pay_info(userid,resultmsg,toolcode,toolcounts,subareaid,resp_payString,createtime)values(?,?,?,?,?,?,now())");
       pstmt.setInt(1, Integer.parseInt(userid));
       pstmt.setString(2, resultmsg);
       pstmt.setString(3, toolcode);
       pstmt.setInt(4, Integer.valueOf(toolcounts).intValue());
       pstmt.setInt(5, Integer.parseInt(subareaid));
       pstmt.setString(6, respPayString);
 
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
       catch (Exception localException4) {
       }
     }
   }
 
   public static int getRolePayMonthPrizeCount(int roleid, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count from xiyou_pay_prize where roleid = ? and type = ? and  year = ? and month = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       pstmt.setInt(3, SanGuoUtil.YEAR);
       pstmt.setInt(4, SanGuoUtil.MONTH + 1);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         count = rs.getInt("count");
       } else {
         pstmt.close();
 
         pstmt = con.prepareStatement("insert into xiyou_pay_prize (roleid , type , year , month ,count ,creation_date) values(?,?,?,?,0,now())");
         pstmt.setInt(1, roleid);
         pstmt.setInt(2, type);
         pstmt.setInt(3, SanGuoUtil.YEAR);
         pstmt.setInt(4, SanGuoUtil.MONTH + 1);
         pstmt.executeUpdate();
       }
     } catch (Exception e) {
       count = -1;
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
 
   public static int updateRolePayMonthPrizeCount(int roleid, int type, int addcount) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_pay_prize  set count =count +" + addcount + " ,creation_date = now() where roleid = ? and type = ? and  year = ? and month = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       pstmt.setInt(3, SanGuoUtil.YEAR);
       pstmt.setInt(4, SanGuoUtil.MONTH + 1);
       count = pstmt.executeUpdate();
     } catch (Exception e) {
       count = -1;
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
     return count;
   }
 
   public static int updateRolePayMonthPrizeCount(int roleid, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_pay_prize  set count =count +1 ,creation_date = now() where roleid = ? and type = ? and  year = ? and month = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       pstmt.setInt(3, SanGuoUtil.YEAR);
       pstmt.setInt(4, SanGuoUtil.MONTH + 1);
       count = pstmt.executeUpdate();
     } catch (Exception e) {
       count = -1;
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
     return count;
   }
 
   public static int getDayPayCountByUserid(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 99;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(id) from xiyou_pay where userid = ? and to_days(creation_date) = to_days(now())");
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static int getUserSmsTotalMoneyByUserid(int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int totalmoney = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(rmb) from xiyou_pay where userid = ? and paytype =3 and state=1");
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next())
         totalmoney = rs.getInt(1);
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
     return totalmoney;
   }
 
   public static boolean getDayPayDteMore30min(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean more30min = false;
 
     label175: 
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select creation_date,hour(timediff(now(),creation_date)) hh,minute(timediff(now(),creation_date)) min from xiyou_pay where userid = ? and to_days(creation_date) = to_days(now()) order by creation_date desc ");
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         int hh = rs.getInt("hh");
         int min = rs.getInt("min");
         if (hh <= 0) { if (hh == 0) if (min < 30)
               break label175;  } else more30min = true; 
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
     return more30min;
   }
 
   public static boolean updateOrder_cardnum(long orderid, String cardnum, String cardpass) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_pay set cardnum = ?,cardpassword = ?  where id=? ");
       pstmt.setString(1, cardnum);
       pstmt.setString(2, cardpass);
       pstmt.setLong(3, orderid);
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
       }
       catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static int getYDMMDayPayCount(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(id) from `xiyou_pay` where userid = ? and state = 1 and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now()) and paytype <> 88");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static int getHFPayCountMonth(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(rmb) from `xiyou_pay` where userid = ? and cid in(100,1000) and state = 1 and YEAR(creation_date) = YEAR(now()) and month(creation_date)=month(now())");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static int getHFPayCountBeforeOn25th(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(rmb) from `xiyou_pay` where userid = ? and cid in(100,1000) and state = 1 and YEAR(creation_date) = YEAR(now()) and month(creation_date)=month(now()) and day(creation_date) < 25 ");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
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
     return count;
   }
 
   public static synchronized int insertIOS_Pay(int rid, int money, int rmb, int paytype, String orderId, int state, String remark, int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_pay(userid, money, rmb, paytype, trxid, remark, state, cid, confirm_date, creation_date, main_userid) values (?, ?, ?, ?, ?, ?, ?, ?, now(), now(),?)");
       pstmt.setInt(1, rid);
       pstmt.setInt(2, money);
       pstmt.setInt(3, rmb);
       pstmt.setInt(4, paytype);
       pstmt.setString(5, orderId);
       pstmt.setString(6, Tools.getString_gbk_to_iso(remark));
       pstmt.setInt(7, state);
       pstmt.setInt(8, cid);
       String merid = RoleLogic.selectMainUserID(rid);
       pstmt.setString(9, merid);
       re = pstmt.executeUpdate();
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
     return re;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.pay.PayDAO
 * JD-Core Version:    0.6.2
 */