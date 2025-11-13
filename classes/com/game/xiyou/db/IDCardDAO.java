 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.IDCardBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 
 public class IDCardDAO
 {
   public static final String INSERT_USER_IDCARD = "insert into user_idcard(userid,name,idcard,age,change_date,creation_date) values(?,?,?,?,now(),now())";
   public static final String SELECT_USER_IDCARD = "select * from user_idcard where userid = ?";
   public static final String IF_IDCARD_GET_PRIZE = "select * from user_idcard where idcard = ? and award = 1;";
   public static final String UPDATE_USER_IDCARD = "update user_idcard set award = 1 ,area_id = ?,role_id = ? where userid = ?";
   public static final String INSERT_USER_IDCARD_CHECK = "insert into user_idcard_check(userid,check_date) values(?,now())";
   public static final String SELECT_USER_IDCARD_CHECK = "select * from user_idcard_check where userid = ?";
   public static final String SELECT_USER_IDCARD_CHECK_DAY = "select DATEDIFF(now(),check_date) as d from user_idcard_check where userid = ?";
   public static final String UPDATE_USER_IDCARD_CHECK_DATE = "update user_idcard_check set check_date = now() where userid = ?";
   public static final String SELECT_IDCARD_CHECK_NUM = "select count(*) as num from user_idcard where idcard=?";
 
   public static boolean addIDCard(int userid, String name, String id, int age)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("insert into user_idcard(userid,name,idcard,age,change_date,creation_date) values(?,?,?,?,now(),now())");
       pstmt.setInt(1, userid);
       pstmt.setString(2, Tools.getString_gbk_to_iso(name));
       pstmt.setString(3, id);
       pstmt.setInt(4, age);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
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
 
   public static IDCardBean getIDCardBeanByUserid(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     IDCardBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("select * from user_idcard where userid = ?");
       pstmt.setLong(1, userid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new IDCardBean();
         bean.setUserid(rs.getInt("userid"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setIdcard(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("idcard")));
         bean.setAge(rs.getInt("age"));
         bean.setAward(rs.getInt("award"));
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
 
   public static int ifIDCardGetPrize(String idcard)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("select * from user_idcard where idcard = ? and award = 1;");
       pstmt.setString(1, Tools.getString_gbk_to_iso(idcard));
       rs = pstmt.executeQuery();
       if (rs.next())
         return 1;
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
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
 
   public static boolean updateIDCardPrize(int userid, int area_id, int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("update user_idcard set award = 1 ,area_id = ?,role_id = ? where userid = ?");
       pstmt.setInt(1, area_id);
       pstmt.setInt(2, role_id);
       pstmt.setInt(3, userid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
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
 
   public static boolean addIDCardCheck(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("insert into user_idcard_check(userid,check_date) values(?,now())");
       pstmt.setInt(1, userid);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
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
 
   public static boolean checkIDCardByUserid(int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("select * from user_idcard_check where userid = ?");
       pstmt.setLong(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return true;
       }
     } catch (Exception e) {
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
     return false;
   }
 
   public static int getIDCardDayByUserid(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int day = -1;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("select DATEDIFF(now(),check_date) as d from user_idcard_check where userid = ?");
       pstmt.setLong(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next())
         day = rs.getInt("d");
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
     return day;
   }
 
   public static boolean updateIDCardCheck(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("update user_idcard_check set check_date = now() where userid = ?");
       pstmt.setInt(1, userid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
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
 
   public static int selectIDCardUserNum(String idcard)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int num = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("select count(*) as num from user_idcard where idcard=?");
       pstmt.setString(1, idcard);
       rs = pstmt.executeQuery();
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
     return num;
   }
 
   public static String selectCard(String realid) {
     String name = "";
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from idcard_log where id=?");
       pstmt.setString(1, realid);
       rs = pstmt.executeQuery();
       if (rs.next())
         name = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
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
     return name;
   }
 
   public static boolean selectCardByIdAndName(String realid, String realname) {
     boolean hasIDlog = false;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con
         .prepareStatement("select * from idcard_log where id=? and name=?");
       pstmt.setString(1, realid);
       pstmt.setString(2, Tools.getString_gbk_to_iso(realname));
       rs = pstmt.executeQuery();
       if (rs.next())
         hasIDlog = true;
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
     return hasIDlog;
   }
 
   public static void insertCard(String realid, String realname) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
     rs = null;
     try {
       String sql = "insert into idcard_log(id,name) values(?,?)";
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, realid);
       pstmt.setString(2, Tools.getString_gbk_to_iso(realname));
       pstmt.execute();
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.IDCardDAO
 * JD-Core Version:    0.6.2
 */