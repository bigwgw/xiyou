 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MarryBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.MarryLogic;
 import com.game.xiyou.logic.User;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class MarryDAO
 {
   public static final String SELECT_FRDS = "select A.friend_id,B.name,A.hyd from xiyou_user_friend as A,xiyou_user_role as B where A.user_id=? and A.state=1 and  B.sex=? and B.spouse=0 and A.friend_id=B.id ";
   public static final String INSERT_MARRY = "insert into xiyou_marry (user_id,marry_id,state,site_id,creation_date)values(?,?,0,?,now())";
   public static final String SELECT_MARRY_BY_USER = "select A.user_id,A.marry_id,A.state,A.site_id,A.creation_date,B.name as name1,C.name as name2 from xiyou_marry as A,xiyou_user_role as B,xiyou_user_role as C where A.user_id=? and A.state=0 and B.id=A.user_id and C.id=A.marry_id ";
   public static final String DELETE_MARRY = "delete from xiyou_marry where user_id=?";
   public static final String SELECT_MARRY_BY_QH = "select A.user_id,A.marry_id,A.state,A.site_id,A.creation_date,B.name as name1,C.name as name2 from xiyou_marry as A,xiyou_user_role as B,xiyou_user_role as C where A.marry_id=? and A.state=0 and B.id=A.user_id and C.id=A.marry_id ";
   public static final String UPDATE_ROLE_SPOUSE = "update xiyou_user_role set spouse=? where id=?";
   public static final String DELETE_MARRY_BY_QH = "delete from xiyou_marry where marry_id=?";
   public static final String SELECT_CHECK_FRD = "select hyd from xiyou_user_friend where user_id=? and friend_id=? and state=1";
   public static final String INSERT_XYLH = "insert into xiyou_marry_xylh (user_id,marry_id,state,creation_date)values(?,?,0,now())";
   public static final String SELECT_CHECK_XYLH = "select user_id from xiyou_marry_xylh where user_id=?";
   public static final String DEL_XYLH = "delete from  xiyou_marry_xylh where user_id=? and marry_id=?";
   public static final String SELECT_CHECK_XYLH_SQ = "select user_id,marry_id from xiyou_marry_xylh where (TO_DAYS(creation_date)+14)>TO_DAYS(now())";
 
   public static ArrayList<UserRole> getCanMarryByUser(int user_id, int sex)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.friend_id,B.name,A.hyd from xiyou_user_friend as A,xiyou_user_role as B where A.user_id=? and A.state=1 and  B.sex=? and B.spouse=0 and A.friend_id=B.id ");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, sex);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         UserRole bean = new UserRole();
         bean.setId(rs.getInt("friend_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setExp(rs.getInt("hyd"));
 
         list.add(bean);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return list;
   }
 
   public static int addYQ(int user_id, int marry_id, int site_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_marry (user_id,marry_id,state,site_id,creation_date)values(?,?,0,?,now())");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, marry_id);
       pstmt.setInt(3, site_id);
 
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int cancelYQ(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_marry where user_id=?");
       pstmt.setInt(1, user_id);
 
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static MarryBean getMarryInfoByUser(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.user_id,A.marry_id,A.state,A.site_id,A.creation_date,B.name as name1,C.name as name2 from xiyou_marry as A,xiyou_user_role as B,xiyou_user_role as C where A.user_id=? and A.state=0 and B.id=A.user_id and C.id=A.marry_id ");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         MarryBean bean = new MarryBean();
         bean.setUser_id(rs.getInt("user_id"));
         bean.setMarry_user_id(rs.getInt("marry_id"));
         bean.setState(rs.getInt("state"));
         bean.setSite_id(rs.getInt("site_id"));
         bean.setCreation_date(rs.getTimestamp("creation_date"));
         bean.setUser_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name1")));
         bean.setMarry_user_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name2")));
 
         return bean;
       }
     } catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return null;
   }
 
   public static ArrayList<MarryBean> getMarryInfoByQH(int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.user_id,A.marry_id,A.state,A.site_id,A.creation_date,B.name as name1,C.name as name2 from xiyou_marry as A,xiyou_user_role as B,xiyou_user_role as C where A.marry_id=? and A.state=0 and B.id=A.user_id and C.id=A.marry_id ");
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         MarryBean bean = new MarryBean();
         bean.setUser_id(rs.getInt("user_id"));
         bean.setMarry_user_id(rs.getInt("marry_id"));
         bean.setState(rs.getInt("state"));
         bean.setSite_id(rs.getInt("site_id"));
         bean.setCreation_date(rs.getTimestamp("creation_date"));
         bean.setUser_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name1")));
         bean.setMarry_user_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name2")));
 
         list.add(bean);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       ArrayList localArrayList1 = list; return localArrayList1;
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
     return list;
   }
 
   public static int setSpouse(int user_id, int spouse)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set spouse=? where id=?");
       pstmt.setInt(1, spouse);
       pstmt.setInt(2, user_id);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4) {
       }
     }
     User.reloadUserRole(user_id);
 
     return 1;
   }
 
   public static boolean checkFrd(int c_user, int a_user)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean rtn = false;
 
     label163: 
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select hyd from xiyou_user_friend where user_id=? and friend_id=? and state=1");
       pstmt.setInt(1, c_user);
       pstmt.setInt(2, a_user);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         if (rs.getInt("hyd") <= 1000)
           break label163;
         rtn = true;
       }
     } catch (Exception e)
     {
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
     return rtn;
   }
 
   public static int del_QH(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_marry where marry_id=?");
       pstmt.setInt(1, user_id);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int do_xylh(int user_id, int spouse)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_marry_xylh (user_id,marry_id,state,creation_date)values(?,?,0,now())");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, spouse);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
     finally {
       try {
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
     return 1;
   }
 
   public static boolean has_xylh(int user)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean rtn = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select user_id from xiyou_marry_xylh where user_id=?");
       pstmt.setInt(1, user);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
       e.printStackTrace();
       return false;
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
     return rtn;
   }
 
   public static int del_xylh(int user_id, int spouse)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from  xiyou_marry_xylh where user_id=? and marry_id=?");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, spouse);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
     finally {
       try {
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
     return 1;
   }
 
   public static void check_xylh_sq()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select user_id,marry_id from xiyou_marry_xylh where (TO_DAYS(creation_date)+14)>TO_DAYS(now())");
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         int user_id = rs.getInt("user_id");
         int marry_id = rs.getInt("marry_id");
         UserRole user_role = User.loadUserRole(user_id);
         UserRole m_role = User.loadUserRole(marry_id);
 
         if ((user_role != null) && (m_role != null))
         {
           if (user_role.getSpouse() == marry_id)
           {
             MarryLogic.do_xylh_gq(user_role, m_role);
           }
         }
       }
     }
     catch (Exception e)
     {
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.MarryDAO
 * JD-Core Version:    0.6.2
 */