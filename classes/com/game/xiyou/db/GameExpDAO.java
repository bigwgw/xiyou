 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 
 public class GameExpDAO
 {
   public static String INSERT_EXP_LOG = "insert into xiyou_log_exp(user_id,exp,now_exp,type,creation_date)values(?,?,?,?,now())";
   public static String SELECT_EXP_LOG = "select * from xiyou_log_exp where user_id = ? order by creation_date desc limit ?,100";
 
   public static boolean saveLog_Exp(int user_id, int exp, int now_exp, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_EXP_LOG);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, exp);
       pstmt.setInt(3, now_exp);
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
 
   public static String getUser_Log_Exp(int role_id, int pageid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     String tName = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_EXP_LOG);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, pageid * 100);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         int exp = rs.getInt("exp");
         int now_exp = rs.getInt("now_exp");
         int type = rs.getInt("type");
         String time = rs.getString("creation_date");
 
         if (type == 1)
           tName = "三界斗";
         else if (type == 2) {
           tName = "猜大小";
         }
 
         rtn = rtn + "<TR><TD>" + tName + "</TD><TD>" + exp + "</TD><TD>" + now_exp + "</TD><TD>" + time + "</TD></TR>";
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.GameExpDAO
 * JD-Core Version:    0.6.2
 */