 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.PayYHJ_Logic;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.Date;
 
 public class PayYHJDAO
 {
   public static String SELECT_USER_POINT = "select sum(point) as p from xiyou_pay_point where user_id=? and to_days(now())-to_days(creation)<31";
 
   public static String INSERT_YHJ = "insert into xiyou_pay_yhj (role_id,creation_date) values(?,now())";
 
   public static String INSERT_YHJ_USE_LOG = "insert into xiyou_pay_yhj_use_log (role_id,creation_date) values(?,now())";
 
   public static String DEL_YHJ = "delete from  xiyou_pay_yhj where role_id=? ";
 
   public static String SELECT_USER_YHJ_STATE = "select state from xiyou_pay_yhj where role_id=? ";
 
   public static String SELECT_USER_YHJ_LIMIT = "select DATE_ADD(creation_date,INTERVAL 14 DAY)as date from xiyou_pay_yhj where role_id=? ";
 
   public static String SELECT_USE_YHJ_LOG = "select role_id from xiyou_pay_yhj_use_log where role_id=? ";
 
   public static String SELECT_CHECK_USER_YHJ = "select role_id from xiyou_pay_yhj where TO_DAYS(now())-TO_DAYS(creation_date)>14";
 
   public static String SELECT_CHECK_USER_YHJ_3DAY = "select role_id,DATE_ADD(creation_date,INTERVAL 14 DAY)as date from xiyou_pay_yhj where TO_DAYS(now())-TO_DAYS(creation_date)=12";
 
   public static String UPDATE_YHJ = "update  xiyou_pay_yhj set  state=? where role_id=? ";
 
   public static String DEL_MONTH_YHJ = "delete from  xiyou_pay_yhj_use_log where MONTH(creation_date)<>MONTH(now())  ";
 
   public static int del_Last_Month_YHJ_LOG()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DEL_MONTH_YHJ);
       pstmt.executeUpdate();
 
       return 1;
     } catch (Exception e) {
       e.printStackTrace();
       return 9;
     }
     finally {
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
   }
 
   public static int add_User_PayYHJ(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_YHJ);
       pstmt.setInt(1, user_id);
       pstmt.executeUpdate();
 
       return 1;
     } catch (Exception e) {
       e.printStackTrace();
       return 9;
     }
     finally {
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
   }
 
   public static int add_Use_PayYHJ_Log(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_YHJ_USE_LOG);
       pstmt.setInt(1, user_id);
       pstmt.executeUpdate();
 
       return 1;
     } catch (Exception e) {
       e.printStackTrace();
       return 9;
     }
     finally {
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
   }
 
   public static int del_User_PayYHJ(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DEL_YHJ);
       pstmt.setInt(1, user_id);
       pstmt.executeUpdate();
 
       return 1;
     } catch (Exception e) {
       e.printStackTrace();
       return 9;
     }
     finally {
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
   }
 
   public static int update_User_PayYHJ_State(int user_id, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_YHJ);
       pstmt.setInt(1, state);
       pstmt.setInt(2, user_id);
       pstmt.executeUpdate();
 
       return 1;
     } catch (Exception e) {
       e.printStackTrace();
       return 9;
     }
     finally {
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
   }
 
   public static boolean getUserPayYHJ_State(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_YHJ_STATE);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       if ((rs.next()) && 
         (rs.getInt("state") == 1))
       {
         return true;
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
     return false;
   }
 
   public static Date get_User_PayYHJ_LimitDate(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Date r_date = new Date();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_YHJ_LIMIT);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return rs.getTimestamp("date");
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
     return r_date;
   }
 
   public static boolean get_UserHasYHJ(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_YHJ_LIMIT);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return true;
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
     return false;
   }
 
   public static boolean get_HasUseYHJLog(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USE_YHJ_LOG);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return true;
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
     return false;
   }
 
   public static void day_check_limit_date()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CHECK_USER_YHJ);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         PayYHJ_Logic.do_Use_PayYHJ(rs.getInt("role_id"));
 
         ChatLogic.addPrivateChat(1000, "系统", rs.getInt("role_id"), "", "您的充值优惠券由于未能使用,已过期销毁!");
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
       catch (Exception localException6)
       {
       }
     }
   }
 
   public static void day_check_last_3Day()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CHECK_USER_YHJ_3DAY);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int role_id = rs.getInt("role_id");
 
         ChatLogic.addPrivateChat(1000, "系统", role_id, "", "您的充值优惠券将于3日后过期消失!");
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
       catch (Exception localException6)
       {
       }
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.PayYHJDAO
 * JD-Core Version:    0.6.2
 */