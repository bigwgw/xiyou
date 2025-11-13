 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.LockBean;
 import com.game.xiyou.bean.Role;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.io.PrintStream;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class LockDAO
 {
   private static final String UPDATE_ROLE_PASSWORD = "update xiyou_user_role set password=?,temppassword=?,password_time=now() where id=?";
   private static final String CANCEL_ROLE_MODIFYPASSWORD = "update xiyou_user_role set password=temppassword,password_time=now() where id=?";
   private static final String MODIFY_ROLE_PASSWORD = "update xiyou_user_role set password=?,password_time=now()+INTERVAL 10 DAY where id=?";
   private static final String TAKEEFFECT_ROLE_PASSWORD = "update xiyou_user_role set temppassword=password where id=?";
   private static final String INSERT_ROLE_GOODS = "insert into xiyou_user_lock values(?,?,?)";
   private static final String SELECT_ROLE_GOODS = "select * from xiyou_user_lock where roleid=?";
   private static final String DELETE_ROLE_GOODS = "delete from xiyou_user_lock where roleid=? and id=? and type=?";
   private static final String ROLE_LOCK_LOG = "insert into xiyou_user_lock_log values(?,?,?,?,now())";
   private static final String SELECT_USER_LOCK = "select password,temppassword,password_time from xiyou_user_role where id=?";
   private static final String INPUT_USER_PASSWORD = "select password,temppassword,password_verify_title,password_verify,(select now()>password_time) as flag from xiyou_user_role where id=?";
   private static final String REMIND_USER_MESSAGE = "select UNIX_TIMESTAMP(password_time) from xiyou_user_role where id=?";
   private static final String SELECT_USER_CORTEGE = "select id from xiyou_user_lock where roleid=? and type=1";
   private static final String SELECT_USER_ARMING = "select id from xiyou_user_lock where roleid=? and type=2";
   private static final String SELECT_USER_PAY = "select * from xiyou_pay where userid=?  and state=1";
   private static final String UPDATE_USER_PASSWORD_VERIFY = "update xiyou_user_role set password_verify_title=?,password_verify=? where id=?";
   private static final String SELECT_USER_STONE = "select id from xiyou_user_lock where roleid=? and type=3";
   private static final String INSERT_ROLE_PASSWORD_LOGS = "insert into xiyou_password_logs values(?,?,now())";
   private static final String SELECT_USER_WITHDRAWAL_LOCK = "select withdrawal_lock from xiyou_user_role where id=? ";
 
   public static boolean isPayDAO(int roleid)
   {
     boolean flag = false;
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_pay where userid=?  and state=1");
       ps.setInt(1, roleid);
       rs = ps.executeQuery();
       while (rs.next())
         flag = true;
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
     return flag;
   }
 
   public static ArrayList<Integer> getArmingDAO(int roleid)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select id from xiyou_user_lock where roleid=? and type=2");
       ps.setInt(1, roleid);
       rs = ps.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("id")));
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
     return list;
   }
 
   public static ArrayList<Integer> getCortegesDAO(int roleid)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select id from xiyou_user_lock where roleid=? and type=1");
       ps.setInt(1, roleid);
       rs = ps.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("id")));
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
     return list;
   }
 
   public static Role getRolePasswordDAO(int roleid)
   {
     Role bean = new Role();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select password,temppassword,password_verify_title,password_verify,(select now()>password_time) as flag from xiyou_user_role where id=?");
       ps.setInt(1, roleid);
       rs = ps.executeQuery();
       while (rs.next()) {
         bean.setPassword(rs.getString("password"));
         bean.setTemppassword(rs.getString("temppassword"));
         bean.setFlag(rs.getInt("flag"));
         bean.setPassword_verify_title(Tools.getString_ISO_8859_1_to_gbk(rs.getString("password_verify_title")));
         bean.setPassword_verify(Tools.getString_ISO_8859_1_to_gbk(rs.getString("password_verify")));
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
     return bean;
   }
 
   public static int remindUserDAO(int roleid)
   {
     int time = 0;
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select UNIX_TIMESTAMP(password_time) from xiyou_user_role where id=?");
       ps.setInt(1, roleid);
       rs = ps.executeQuery();
       while (rs.next())
         time = rs.getInt(1);
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return time;
   }
 
   public static boolean isRoleLockedDAO(int roleid)
   {
     boolean flag = false;
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select password,temppassword,password_time from xiyou_user_role where id=?");
       ps.setInt(1, roleid);
       rs = ps.executeQuery();
       while (rs.next())
       {
         if (!rs.getString("password_time")
           .equals("2007-01-01 00:00:00.0"))
           flag = true;
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return flag;
   }
 
   public static void recordLog(int roleid, int id, int type, int state)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_user_lock_log values(?,?,?,?,now())");
       ps.setInt(1, roleid);
       ps.setInt(2, id);
       ps.setInt(3, type);
       ps.setInt(4, state);
       ps.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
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
 
   public static void unchainDAO(int roleid, int id, int type)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("delete from xiyou_user_lock where roleid=? and id=? and type=?");
       ps.setInt(1, roleid);
       ps.setInt(2, id);
       ps.setInt(3, type);
       ps.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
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
 
   public static ArrayList<LockBean> isLockedDAO(int roleid)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_user_lock where roleid=?");
       ps.setInt(1, roleid);
       rs = ps.executeQuery();
       while (rs.next()) {
         LockBean bean = new LockBean();
         bean.setRole_id(roleid);
         bean.setId(rs.getInt("id"));
         bean.setType(rs.getInt("type"));
         list.add(bean);
       }
     } catch (Exception e) {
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
     return list;
   }
 
   public static void addgoodsDAO(int roleid, int id, int type)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_user_lock values(?,?,?)");
       ps.setInt(1, roleid);
       ps.setInt(2, id);
       ps.setInt(3, type);
       ps.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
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
 
   public static void insertPasswordDAO(String password, int roleid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_user_role set password=?,temppassword=?,password_time=now() where id=?");
       ps.setString(1, password);
       ps.setString(2, password);
       ps.setInt(3, roleid);
       ps.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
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
 
   public static void modifyPasswordDAO(String password, int roleid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_user_role set password=?,password_time=now()+INTERVAL 10 DAY where id=?");
       ps.setString(1, password);
       ps.setInt(2, roleid);
       ps.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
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
 
   public static void cancelmondifyDAO(int roleid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_user_role set password=temppassword,password_time=now() where id=?");
       ps.setInt(1, roleid);
       ps.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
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
 
   public static void newPasswordtakeeffectDAO(int roleid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_user_role set temppassword=password where id=?");
       ps.setInt(1, roleid);
       ps.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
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
 
   public static boolean updateVerifyPassword(int roleid, String password_verify_title, String password_verify)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_user_role set password_verify_title=?,password_verify=? where id=?");
       ps.setString(1, Tools.getString_gbk_to_iso(password_verify_title));
       ps.setString(2, Tools.getString_gbk_to_iso(password_verify));
       ps.setInt(3, roleid);
       ps.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         ps.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static ArrayList<Integer> getStoneDAO(int roleid)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select id from xiyou_user_lock where roleid=? and type=3");
       ps.setInt(1, roleid);
       rs = ps.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("id")));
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
     return list;
   }
 
   public static void insertPasswordLogsDAO(String password, int roleid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_password_logs values(?,?,now())");
       ps.setInt(1, roleid);
       ps.setString(2, password);
       ps.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       System.out.println(e);
       try
       {
         ps.close();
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
         ps.close();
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
 
   public static boolean hasWithdrawalLockDAO(int roleid)
   {
     boolean flag = false;
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select withdrawal_lock from xiyou_user_role where id=? ");
       ps.setInt(1, roleid);
       rs = ps.executeQuery();
       while (rs.next())
         if (rs.getInt("withdrawal_lock") == 1)
           flag = true;
     }
     catch (Exception e)
     {
       flag = false;
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return flag;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.LockDAO
 * JD-Core Version:    0.6.2
 */