 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Commentary;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class CommentaryDAO
 {
   private static final String INSERT_USER_COMMENTARY = "insert into xiyou_user_commentary(role_id,commentary,hot) values(?,?,0)";
   private static final String UPDATE_USER_COMMENTARY_HOT = "update xiyou_user_commentary set hot=hot+1 where id=?";
   private static final String DELETE_USER_COMMENTARY = "delete from xiyou_user_commentary where id=?";
   private static final String DELETE_USER_COMMENTARY_VOTE = "delete from xiyou_user_commentary_vote where id=?";
   private static final String INSERT_USER_COMMENTARY_VOTE = "insert into xiyou_user_commentary_vote values(?,?)";
   private static final String SELECT_USER_COMMENTARY = "select * from xiyou_user_commentary where role_id=? order by hot desc";
   private static final String SELECT_USER_COMMENTARY_VOTE = "select id from xiyou_user_commentary_vote where role_id=?";
   private static final String SELECT_USER_COMMENTARY_VOTER = "select role_id from xiyou_user_commentary_vote where id=?";
   private static final String SELECT_THIS_COMMENTARY = "select * from xiyou_user_commentary where id=?";
 
   public static Commentary getthisCommentaryDAO(int id)
   {
     Commentary bean = new Commentary();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_user_commentary where id=?");
       ps.setInt(1, id);
       rs = ps.executeQuery();
       while (rs.next()) {
         bean.setId(rs.getInt("id"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setCommentary(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("commentary")));
         bean.setHot(rs.getInt("hot"));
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
     return bean;
   }
 
   public static ArrayList<Integer> getCommentaryVotersDAO(int id)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select role_id from xiyou_user_commentary_vote where id=?");
       ps.setInt(1, id);
       rs = ps.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("role_id")));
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
 
   public static ArrayList<Integer> getCommentariesVoteDAO(int role_id)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select id from xiyou_user_commentary_vote where role_id=?");
       ps.setInt(1, role_id);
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
 
   public static ArrayList<Commentary> getCommentariesDAO(int role_id)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_user_commentary where role_id=? order by hot desc");
       ps.setInt(1, role_id);
       rs = ps.executeQuery();
       while (rs.next()) {
         Commentary bean = new Commentary();
         bean.setId(rs.getInt("id"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setCommentary(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("commentary")));
         bean.setHot(rs.getInt("hot"));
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
 
   public static void insertCommentaryVoteDAO(int id, int role_id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_user_commentary_vote values(?,?)");
       ps.setInt(1, id);
       ps.setInt(2, role_id);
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
 
   public static void deleteCommentaryVoteDAO(int id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("delete from xiyou_user_commentary_vote where id=?");
       ps.setInt(1, id);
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
 
   public static boolean deleteCommentaryDAO(int id)
   {
     boolean flag = false;
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("delete from xiyou_user_commentary where id=?");
       ps.setInt(1, id);
       ps.executeUpdate();
       flag = true;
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
       } catch (Exception localException4) {
       }
     }
     return flag;
   }
 
   public static void updateHotDAO(int id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_user_commentary set hot=hot+1 where id=?");
       ps.setInt(1, id);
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
 
   public static boolean insertCommentaryDAO(int role_id, String commentary)
   {
     boolean flag = false;
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_user_commentary(role_id,commentary,hot) values(?,?,0)");
       ps.setInt(1, role_id);
       ps.setString(2, Tools.getString_gbk_to_iso(commentary));
       ps.executeUpdate();
       flag = true;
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
       } catch (Exception localException4) {
       }
     }
     return flag;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.CommentaryDAO
 * JD-Core Version:    0.6.2
 */