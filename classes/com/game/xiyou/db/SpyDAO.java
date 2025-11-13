 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 
 public class SpyDAO
 {
   public static final String SELECT_SEARCH_ROLEID_NAME = "select id from xiyou_user_role where name=? ";
 
   public static int search_RoleID_By_Name(String name)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     int r = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select id from xiyou_user_role where name=? ");
       pstmt.setString(1, Tools.getString_gbk_to_iso(name));
       rs = pstmt.executeQuery();
       if (rs.next())
         r = rs.getInt("id");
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
     return r;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.SpyDAO
 * JD-Core Version:    0.6.2
 */