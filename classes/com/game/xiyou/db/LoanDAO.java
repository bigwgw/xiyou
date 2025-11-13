 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.LoanAccBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 
 public class LoanDAO
 {
   public static final String SELECT_LOAN_ACC_INFO = "select role_id,credit,loan from xiyou_user_loan where role_id=? ";
   public static final String SELECT_LOAN_DATE = "select creation_date,to_days(now())-to_days(creation_date) as day from xiyou_user_loan_log where role_id=? and type=1 order by creation_date desc limit 0,1";
   public static final String INSERT_INTO_LOAN = "insert into xiyou_user_loan (role_id,credit,loan,creation_date)values(?,2000,0,now())";
   public static final String UPDATE_LOAN_ACC_GOLD = "update xiyou_user_loan set loan=loan+? where role_id=? ";
   public static final String UPDATE_LOAN_ACC_GOLD_REPAY = "update xiyou_user_loan set loan=0 where role_id=? ";
   public static final String INSERT_INTO_LOAN_LOG = "insert into xiyou_user_loan_log (role_id,type,loan_gold,creation_date)values(?,?,?,now())";
   public static final String UPDATE_LOAN_ACC_CREDIT = "update xiyou_user_loan set credit=credit+? where role_id=? ";
 
   public static LoanAccBean getUserLoanInfo(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     LoanAccBean laBean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select role_id,credit,loan from xiyou_user_loan where role_id=? ");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         laBean = new LoanAccBean();
 
         laBean.setRole_id(rs.getInt("role_id"));
         laBean.setCredit(rs.getInt("credit"));
         laBean.setLoan_gold(rs.getInt("loan"));
       }
 
       if ((laBean != null) && (laBean.getLoan_gold() > 0))
       {
         rs.close();
         pstmt = con.prepareStatement("select creation_date,to_days(now())-to_days(creation_date) as day from xiyou_user_loan_log where role_id=? and type=1 order by creation_date desc limit 0,1");
         pstmt.setInt(1, role_id);
 
         rs = pstmt.executeQuery();
 
         if (rs.next())
         {
           laBean.setLoan_date(rs.getTimestamp("creation_date"));
           laBean.setDay(rs.getInt("day"));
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
     return laBean;
   }
 
   public static int create_loan_acc(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_user_loan (role_id,credit,loan,creation_date)values(?,2000,0,now())");
       pstmt.setInt(1, role_id);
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
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int do_LoanGold(int role_id, int loan_Gold)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_user_loan set loan=loan+? where role_id=? ");
       pstmt.setInt(1, loan_Gold);
       pstmt.setInt(2, role_id);
       pstmt.executeUpdate();
       pstmt.close();
     }
     catch (Exception e)
     {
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
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int do_RepayGold(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_user_loan set loan=0 where role_id=? ");
       pstmt.setInt(1, role_id);
       pstmt.executeUpdate();
       pstmt.close();
     }
     catch (Exception e)
     {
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
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int add_Credit(int role_id, int value)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_user_loan set credit=credit+? where role_id=? ");
       pstmt.setInt(1, value);
       pstmt.setInt(2, role_id);
       pstmt.executeUpdate();
       pstmt.close();
     }
     catch (Exception e)
     {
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
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int save_Loan_Log(int role_id, int loan_Gold, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_user_loan_log (role_id,type,loan_gold,creation_date)values(?,?,?,now())");
 
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, type);
       pstmt.setInt(3, loan_Gold);
 
       pstmt.executeUpdate();
       pstmt.close();
     }
     catch (Exception e)
     {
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
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.LoanDAO
 * JD-Core Version:    0.6.2
 */