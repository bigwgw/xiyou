 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.StrangerAddBean;
 import com.game.xiyou.bean.StrangerMsgBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 
 public class StrangerMessDAO
 {
   public static final String SELECT_USER_STRANGER_MSG_SET = "select * from xiyou_stranger_msg_setting where roleid= ? ";
   public static final String INSERT_USER_STRANGER_MSG_SET = "insert into xiyou_stranger_msg_setting (roleid,msg_set,creation_date)values(?,?,now())";
   public static final String UPDATE_USER_STRANGER_MSG_SET = "update xiyou_stranger_msg_setting set msg_set = ?,creation_date = now() where roleid = ? ";
   public static final String DELETE_USER_STRANGER_MSG_SET = "delete from xiyou_stranger_msg_setting where UNIX_TIMESTAMP(NOW())>UNIX_TIMESTAMP(creation_date)+24*3600 or msg_set=1 ";
   public static final String SELECT_USER_STRANGER_ADD_SET = "select * from xiyou_stranger_add_setting where roleid= ? ";
   public static final String INSERT_USER_STRANGER_ADD_SET = "insert into xiyou_stranger_add_setting (roleid,friend_set,creation_date)values(?,?,now())";
   public static final String UPDATE_USER_STRANGER_ADD_SET = "update xiyou_stranger_add_setting set friend_set = ?,creation_date = now() where roleid = ? ";
   public static final String DELETE_USER_STRANGER_ADD_SET = "delete from xiyou_stranger_add_setting where UNIX_TIMESTAMP(NOW())>UNIX_TIMESTAMP(creation_date)+24*3600 or friend_set=0 ";
 
   public static StrangerMsgBean getStrangerMSGSetByRoleId(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     StrangerMsgBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_stranger_msg_setting where roleid= ? ");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new StrangerMsgBean();
         bean.setRoleid(rs.getInt("roleid"));
         bean.setSet(rs.getInt("msg_set"));
         bean.setDate(rs.getDate("creation_date"));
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
 
   public static void insertStrangerMsgSet(int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_stranger_msg_setting (roleid,msg_set,creation_date)values(?,?,now())");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       pstmt.executeUpdate();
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
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static void updateStrangerMsgSet(int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_stranger_msg_setting set msg_set = ?,creation_date = now() where roleid = ? ");
       pstmt.setInt(1, type);
       pstmt.setInt(2, roleid);
       pstmt.executeUpdate();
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
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static StrangerAddBean getStrangerADDSetByRoleId(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     StrangerAddBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_stranger_add_setting where roleid= ? ");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new StrangerAddBean();
         bean.setRoleid(rs.getInt("roleid"));
         bean.setSet(rs.getInt("friend_set"));
         bean.setDate(rs.getDate("creation_date"));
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
 
   public static void insertStrangerAddSet(int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_stranger_add_setting (roleid,friend_set,creation_date)values(?,?,now())");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       pstmt.executeUpdate();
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
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static void updateStrangerAddSet(int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_stranger_add_setting set friend_set = ?,creation_date = now() where roleid = ? ");
       pstmt.setInt(1, type);
       pstmt.setInt(2, roleid);
       pstmt.executeUpdate();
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
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static void scanStrangerMessSet()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("delete from xiyou_stranger_msg_setting where UNIX_TIMESTAMP(NOW())>UNIX_TIMESTAMP(creation_date)+24*3600 or msg_set=1 ");
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("delete from xiyou_stranger_add_setting where UNIX_TIMESTAMP(NOW())>UNIX_TIMESTAMP(creation_date)+24*3600 or friend_set=0 ");
       pstmt.executeUpdate();
     }
     catch (Exception e) {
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.StrangerMessDAO
 * JD-Core Version:    0.6.2
 */