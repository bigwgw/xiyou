 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.UserRole;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.Date;
 
 public class TopMasterDAO
 {
   public static final String SELECT_END_TIME = "SELECT end_time FROM xiyou_top_master where state=0 ";
   public static final String DELETE_END_TIME = "delete FROM xiyou_top_master";
   public static final String SELECT_MASTER_VOTE_COUNT = "SELECT count(1) as c FROM xiyou_top_master_vote  where master_user=? ";
   public static final String SELECT_VOTE_LIST = "SELECT master_user,count(1) as c FROM xiyou_top_master_vote group by master_user order by c desc";
   public static final String INSERT_VOTE = "insert into xiyou_top_master_vote (vote_user,master_user,creation_date)values(?,?,now()) ";
   public static final String SELECT_VOTE_TD_LIST = "SELECT distinct(vote_user) FROM xiyou_top_master_vote where master_user=? ";
   public static final String SELECT_VOTE_TDTJ_LIST = "SELECT vote_user,count(1) as c FROM xiyou_top_master_vote where master_user=? group by vote_user order by c desc";
 
   public static int del_endTime()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete FROM xiyou_top_master");
 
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
 
   public static Date getEndDTime()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Date date = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT end_time FROM xiyou_top_master where state=0 ");
       rs = pstmt.executeQuery();
       if (rs.next())
         date = rs.getTimestamp("end_time");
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
     return date;
   }
 
   public static int do_Vote(int vote_role, int master_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_top_master_vote (vote_user,master_user,creation_date)values(?,?,now()) ");
 
       pstmt.setInt(1, vote_role);
       pstmt.setInt(2, master_id);
 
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
 
   public static Integer getMasterVoteCount(int master_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Integer count = new Integer(0);
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT count(1) as c FROM xiyou_top_master_vote  where master_user=? ");
       pstmt.setInt(1, master_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = new Integer(rs.getInt("c"));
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
     return count;
   }
 
   public static ArrayList<UserRole> getVoteList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT master_user,count(1) as c FROM xiyou_top_master_vote group by master_user order by c desc");
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         UserRole bean = new UserRole();
         bean.setId(rs.getInt("master_user"));
         bean.setGold(rs.getInt("c"));
         list.add(bean);
       }
     } catch (Exception e) {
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
 
   public static ArrayList<UserRole> getVoteTDListByMasterID(int masterID)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT distinct(vote_user) FROM xiyou_top_master_vote where master_user=? ");
       pstmt.setInt(1, masterID);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         UserRole bean = new UserRole();
         bean.setId(rs.getInt("vote_user"));
         list.add(bean);
       }
     } catch (Exception e) {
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
 
   public static ArrayList<UserRole> getVoteTDTJListByMasterID(int masterID)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT vote_user,count(1) as c FROM xiyou_top_master_vote where master_user=? group by vote_user order by c desc");
       pstmt.setInt(1, masterID);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         UserRole bean = new UserRole();
         bean.setId(rs.getInt("vote_user"));
         bean.setGold(rs.getInt("c"));
         list.add(bean);
       }
     } catch (Exception e) {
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.TopMasterDAO
 * JD-Core Version:    0.6.2
 */