 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 
 public class MTK_GameDAO
 {
   public static String INSERT_CHALLENGER = "insert into game_shitou(user_id,type,bet,value,name,creation_date) values(?,1,?,?,(select name from xiyou_user_role where id=?),now())";
 
   public static String SELECT_CHALLENGER_NUM = "select count(*) as num from game_shitou where type = ? and bet = ? and value = ?";
 
   public static void addChallenger(int user_id, int bet, int value)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(INSERT_CHALLENGER);
       ps.setInt(1, user_id);
       ps.setInt(2, bet);
       ps.setInt(3, value);
       ps.setInt(4, user_id);
       ps.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
       }
       catch (Exception localException1) {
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
         ps.close();
       }
       catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static int selectChallengerCount(int type, int bet, int value, int roleId)
   {
     int num = 0;
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = SELECT_CHALLENGER_NUM;
       if (roleId > 0) {
         sql = sql + " and user_id=?";
       }
       ps = con.prepareStatement(sql);
       ps.setInt(1, type);
       ps.setInt(2, bet);
       ps.setInt(3, value);
       if (roleId > 0) {
         ps.setInt(4, roleId);
       }
       rs = ps.executeQuery();
       if (rs.next())
         num = rs.getInt("num");
     }
     catch (Exception e) {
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
         ps.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return num;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.MTK_GameDAO
 * JD-Core Version:    0.6.2
 */