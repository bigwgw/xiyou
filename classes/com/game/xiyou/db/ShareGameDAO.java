 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ShareBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class ShareGameDAO
 {
   public static String SELECT_SHARE_GAME_BY_ID = "select * from share_game where id=?";
 
   public static String INSERT_SHARE_GAME = "insert into share_game(sky_id,area_id,role_id,content,creation_date,param,cortegeid,sharetype) values(?,?,?,?,now(),?,?,?)";
 
   public static String UPDATE_SHARE_INFO_BY_ID = "update share_game set type = ?,state = ?,platform = ?  where id = ?";
 
   public static String UPDATE_SHARE_VISIT = "update share_game set visit = visit + 1 where id = ?";
 
   public static String UPDATE_SHARE_DOWNLOAD_A = "update share_game set download_a = download_a + 1 where id = ?";
 
   public static String UPDATE_SHARE_DOWNLOAD_I = "update share_game set download_i = download_i + 1 where id = ?";
 
   public static String SELECT_SHARE_GAME_INFO = "select * from share_game where id = ?";
 
   public static int createShareGame(int sky_id, int area_id, int role_id, String content, String param, int cid, int shareType)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement(INSERT_SHARE_GAME);
       pstmt.setInt(1, sky_id);
       pstmt.setInt(2, area_id);
       pstmt.setInt(3, role_id);
       pstmt.setString(4, Tools.getString_gbk_to_iso(content));
       pstmt.setString(5, Tools.getString_gbk_to_iso(param));
       pstmt.setInt(6, cid);
       pstmt.setInt(7, shareType);
       pstmt.executeUpdate();
       pstmt = con.prepareStatement("select LAST_INSERT_ID()");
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
 
   public static int updateShare(int share_id, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       if (type == 1)
         pstmt = con.prepareStatement(UPDATE_SHARE_VISIT);
       else if (type == 2)
         pstmt = con.prepareStatement(UPDATE_SHARE_DOWNLOAD_A);
       else if (type == 3) {
         pstmt = con.prepareStatement(UPDATE_SHARE_DOWNLOAD_I);
       }
       pstmt.setInt(1, share_id);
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
 
   public static int updateShareInfoById(int share_id, int type, int state, int platform) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement(UPDATE_SHARE_INFO_BY_ID);
       pstmt.setInt(1, type);
       pstmt.setInt(2, state);
       pstmt.setInt(3, platform);
       pstmt.setInt(4, share_id);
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
 
   public static ShareBean selectShareById(int shareid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     ShareBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement(SELECT_SHARE_GAME_BY_ID);
       pstmt.setInt(1, shareid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new ShareBean();
         bean.setShareid(shareid);
         bean.setCortegeid(rs.getInt("cortegeid"));
         bean.setShareType(rs.getInt("sharetype"));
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.ShareGameDAO
 * JD-Core Version:    0.6.2
 */