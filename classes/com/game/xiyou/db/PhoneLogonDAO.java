 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.PhoneLogonBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.text.SimpleDateFormat;
 
 public class PhoneLogonDAO
 {
   public static final String SELECT_PHONE_LOGON_INFO = "select * from xiyou_phone_logon where userid = ?";
   public static final String UPDATE_PHONE_LOGON_PASS = "update xiyou_phone_logon set phone=?,area_id = ?,user = ?,role_id = ?,role_name = ?,role_type = ?,role_lvl = ?,password = ?,change_date=now() where userid = ? ";
   public static final String DELETE_PHONE_LOGON_INFO_BY_USERID = "delete from xiyou_phone_logon where userid = ?";
   public static final String DELETE_PHONE_LOGON_INFO_BY_PHONE = "delete from xiyou_phone_logon where phone = ?";
   public static final String UPDATE_PHONE_LOGON_PHONE = "update xiyou_phone_logon set phone = ? where userid = ?";
   public static final String UPDATE_PHONE_LOGON_PASS2 = "update xiyou_phone_logon set password = ? where userid = ?";
   public static final String UPDATE_PHONE_LOGON_LAST_LOGON = "update xiyou_phone_logon set last_logon = now() where phone = ? and password = ?";
   public static final String IF_PHONE_CAN_LOGON = "select * from xiyou_phone_logon where phone = ? and password = ?";
   public static final String INSERT_PHONE_LOGON_INFO = "insert into xiyou_phone_logon(userid,phone,area_id,user,role_id,role_name,role_type,role_lvl,password,last_logon,creation_date) values(?,?,?,?,?,?,?,?,?,?,now())";
 
   public static int ifPhonePassCanLogon(String phone, String password)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int userid = 0;
     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_phone_logon where phone = ? and password = ?");
       pstmt.setString(1, phone);
       pstmt.setString(2, Tools.getString_gbk_to_iso(password));
       rs = pstmt.executeQuery();
       if (rs.next())
         userid = rs.getInt("userid");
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
     return userid;
   }
 
   public static int updatePhoneLogonLastLogon(String phone, String password)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_phone_logon set last_logon = now() where phone = ? and password = ?");
       pstmt.setString(1, Tools.getString_gbk_to_iso(phone));
       pstmt.setString(2, Tools.getString_gbk_to_iso(password));
       re = pstmt.executeUpdate();
     }
     catch (Exception localException)
     {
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
 
   public static PhoneLogonBean getPhoneLogonInfoByUserid(long userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     PhoneLogonBean bean = null;
     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("select * from xiyou_phone_logon where userid = ?");
       pstmt.setLong(1, userid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new PhoneLogonBean();
         bean.setUserid(rs.getLong("userid"));
         bean.setPhone(rs.getString("phone"));
         bean.setArea_id(rs.getInt("area_id"));
         bean.setUser(rs.getInt("user"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setRole_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("role_name")));
         bean.setRole_type(rs.getInt("role_type"));
         bean.setRole_lvl(rs.getInt("role_lvl"));
         bean.setPassword(Tools.getString_ISO_8859_1_to_gbk(rs.getString("password")));
         bean.setLast_logon(rs.getTimestamp("last_logon"));
         bean.setChange_date(rs.getTimestamp("change_date"));
         bean.setCreation_date(rs.getTimestamp("creation_date"));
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
 
   public static int insertPhoneLogonInfo(long userid, String phone, int area_id, int user, int role_id, String role_name, int role_type, int role_lvl, String password, String last_logon)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("insert into xiyou_phone_logon(userid,phone,area_id,user,role_id,role_name,role_type,role_lvl,password,last_logon,creation_date) values(?,?,?,?,?,?,?,?,?,?,now())");
       pstmt.setLong(1, userid);
       pstmt.setString(2, phone);
       pstmt.setInt(3, area_id);
       pstmt.setInt(4, user);
       pstmt.setInt(5, role_id);
       pstmt.setString(6, Tools.getString_gbk_to_iso(role_name));
       pstmt.setInt(7, role_type);
       pstmt.setInt(8, role_lvl);
       pstmt.setString(9, Tools.getString_gbk_to_iso(password));
       pstmt.setString(10, last_logon);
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
 
   public static boolean updatePhoneLogonPass(long userid, String phone, int area_id, int user, int role_id, String role_name, int role_type, int role_lvl, String password)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     boolean flag = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("update xiyou_phone_logon set phone=?,area_id = ?,user = ?,role_id = ?,role_name = ?,role_type = ?,role_lvl = ?,password = ?,change_date=now() where userid = ? ");
       pstmt.setString(1, Tools.getString_gbk_to_iso(phone));
       pstmt.setInt(2, area_id);
       pstmt.setInt(3, user);
       pstmt.setInt(4, role_id);
       pstmt.setString(5, Tools.getString_gbk_to_iso(role_name));
       pstmt.setInt(6, role_type);
       pstmt.setInt(7, role_lvl);
       pstmt.setString(8, Tools.getString_gbk_to_iso(password));
       pstmt.setLong(9, userid);
       re = pstmt.executeUpdate();
       if (re > 0)
         return true;
     }
     catch (Exception e) {
       e.printStackTrace();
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
     return flag;
   }
 
   public static int updatePhoneLogonPhone(long userid, String phone)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("update xiyou_phone_logon set phone = ? where userid = ?");
       pstmt.setString(1, Tools.getString_gbk_to_iso(phone));
       pstmt.setLong(2, userid);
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
 
   public static int updatePhoneLogonPass(long userid, String pass)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("update xiyou_phone_logon set password = ? where userid = ?");
       pstmt.setString(1, Tools.getString_gbk_to_iso(pass));
       pstmt.setLong(2, userid);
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
 
   public static int deletePhoneLogoninfo(long userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("delete from xiyou_phone_logon where userid = ?");
       pstmt.setLong(1, userid);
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
 
   public static int deletePhoneLogoninfo(String phone)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("delete from xiyou_phone_logon where phone = ?");
       pstmt.setString(1, phone);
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.PhoneLogonDAO
 * JD-Core Version:    0.6.2
 */