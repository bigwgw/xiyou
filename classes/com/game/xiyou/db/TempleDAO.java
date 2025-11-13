 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.logic.TempleLogic;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 
 public class TempleDAO
 {
   public static String SELECT_TEMPLE_MONEY_BY_DIS = "select money from xiyou_temple where district=?";
 
   public static String UPDATE_TEMPLE_ADD_MONEY_BY_DIS = "update xiyou_temple set  money=money+? where district=?";
 
   public static Integer getTempleMoneyByDis(int dis)
   {
     Integer money = new Integer(0);
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_TEMPLE_MONEY_BY_DIS);
       pstmt.setInt(1, dis);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         money = new Integer(rs.getInt("money"));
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
     return money;
   }
 
   public static void addTempleMoneyByDis(int money, int dis)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_TEMPLE_ADD_MONEY_BY_DIS);
       pstmt.setInt(1, money);
       pstmt.setInt(2, dis);
 
       pstmt.executeUpdate();
 
       TempleLogic.clearTempleMoneyBufByDis(dis);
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.TempleDAO
 * JD-Core Version:    0.6.2
 */