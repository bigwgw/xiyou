 package com.game.xiyou.mtk.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.VersionInfo;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import java.io.PrintStream;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 
 public class xyLogin_DAO
 {
   private static final String SELECT_VERSIONINFO = "select *  from `sanguo_version_logs`  where userid=?";
   private static final String UPDATE_VERSIONINFO = "update  sanguo_version_logs set  versionnum=? ,width=?,height=?,platform=?,updation_date=now()   where userid=?";
   private static final String INSERT_VERSIONINFO = "insert into   sanguo_version_logs (userid,versionnum,width,height,platform,cid,creation_date,updation_date) values (?,?,?,?,?,?,now(),now())";
   private static String select_user_other_info = " select id from xiyou_user_other_info where skyid=? and type=?";
   private static String add_user_other_info = " insert into  xiyou_user_other_info(skyid,type,ip,creation_date,cid) values(?,?,?,now(),?) ";
   private static final String UPDATE_USER_PASSWORD_by_phone_cid = "update user set password = ? where  phone = ? and password = ?";
   private static final String UPDATE_USER_PASSWORD_BY_SKYID = "update user set password = ? where  id = ?";
   private static final String LOCK_ACCOUNT_BY_USERID = "update user set phone = ?, password = ? where  id = ?";
 
   public static boolean updateUserPassword_by_phone(String phone, String curpass, String newpass, int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
 
       pstmt = con.prepareStatement("update user set password = ? where  phone = ? and password = ?");
       pstmt.setString(1, newpass);
       pstmt.setString(2, phone);
       pstmt.setString(3, curpass);
 
       int n = pstmt.executeUpdate();
       System.out.println("mima--------------updateUserPassword_by_phone:" + phone + "|" + curpass + "|" + newpass + "|" + cid);
       if (n > 0)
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
 
   public static int UpdateVersionInfo(String userid, int VersionNum, int w, int h, String platform, int cid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("select *  from `sanguo_version_logs`  where userid=?");
       pstmt.setString(1, userid);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         pstmt = con.prepareStatement("update  sanguo_version_logs set  versionnum=? ,width=?,height=?,platform=?,updation_date=now()   where userid=?");
         pstmt.setInt(1, VersionNum);
         pstmt.setInt(2, w);
         pstmt.setInt(3, h);
         pstmt.setString(4, platform);
         pstmt.setString(5, userid);
         pstmt.executeUpdate();
       } else {
         pstmt = con.prepareStatement("insert into   sanguo_version_logs (userid,versionnum,width,height,platform,cid,creation_date,updation_date) values (?,?,?,?,?,?,now(),now())");
         pstmt.setString(1, userid);
         pstmt.setInt(2, VersionNum);
         pstmt.setInt(3, w);
         pstmt.setInt(4, h);
         pstmt.setString(5, platform);
         pstmt.setInt(6, cid);
         pstmt.executeUpdate();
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
     return 1;
   }
 
   public static VersionInfo getVersionInfo(String userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     VersionInfo bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("select *  from `sanguo_version_logs`  where userid=?");
       pstmt.setString(1, userid);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         bean = new VersionInfo();
         bean.setUserid(userid);
         bean.setRoleid(rs.getInt("lastlogin_roleid"));
         bean.setSubid(rs.getInt("lastlogin_subid"));
         bean.setVersionNum(rs.getInt("versionnum"));
         bean.setWidth(rs.getInt("width"));
         bean.setHeight(rs.getInt("height"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setUpdation_date(rs.getString("updation_date"));
         bean.setPlatform(rs.getString("platform"));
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
 
   public static void SaveUserOtherInfo(String userid, String type, String typeval, int cid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement(select_user_other_info);
       pstmt.setString(1, userid);
       pstmt.setString(2, type);
       rs = pstmt.executeQuery();
 
       if (!rs.next())
       {
         pstmt = con.prepareStatement(add_user_other_info);
         pstmt.setString(1, userid);
         pstmt.setString(2, type);
         pstmt.setString(3, typeval);
         pstmt.setInt(4, cid);
         pstmt.executeUpdate();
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
       catch (Exception localException6)
       {
       }
     }
   }
 
   public static boolean updateUserPassword_by_Skyid(long skyid, String new_pass)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("update user set password = ? where  id = ?");
       pstmt.setString(1, new_pass);
       pstmt.setLong(2, skyid);
       int n = pstmt.executeUpdate();
       if (n > 0)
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
 
   public static boolean updateUserPhoneAndPasswordBySkyId(long skyid, String new_phone, String new_pass)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("update user set phone = ?, password = ? where  id = ?");
       pstmt.setString(1, new_phone);
       pstmt.setString(2, new_pass);
       pstmt.setLong(3, skyid);
       int n = pstmt.executeUpdate();
       if (n > 0)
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.mtk.db.xyLogin_DAO
 * JD-Core Version:    0.6.2
 */