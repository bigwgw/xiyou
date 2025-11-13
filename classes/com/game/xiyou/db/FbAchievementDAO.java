 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class FbAchievementDAO
 {
   public static int completeCount(int fbid, int rid, int cid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int num = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select count(*) as num from xiyou_fb_case_player where fb_id=? and role_id=? and orders != 0");
       ps.setInt(1, fbid);
       ps.setInt(2, rid);
       rs = ps.executeQuery();
       while (rs.next())
         num = rs.getInt("num");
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
     return num;
   }
 
   public static ArrayList<Integer> killNpc(int cid, int rid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select npc_id from xiyou_fb_score_logs where case_id=? and role_id=?");
       ps.setInt(1, cid);
       ps.setInt(2, rid);
       rs = ps.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("npc_id")));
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
 
   public static int allScore(int cid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int num = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select sum(score_sum) as num from xiyou_fb_case_player where case_id=?");
       ps.setInt(1, cid);
       rs = ps.executeQuery();
       while (rs.next())
         num = rs.getInt("num");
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
     return num;
   }
 
   public static int oneScore(int cid, int rid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int num = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select score_sum from xiyou_fb_case_player where case_id=? and role_id=?");
       ps.setInt(1, cid);
       ps.setInt(2, rid);
       rs = ps.executeQuery();
       while (rs.next())
         num = rs.getInt("score_sum");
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
     return num;
   }
 
   public static int notOut(int cid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select isgoon from xiyou_fb_case_player where case_id=?");
       ps.setInt(1, cid);
       rs = ps.executeQuery();
       while (rs.next()) {
         if (rs.getInt("isgoon") != 0)
           re = 1;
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
     return re;
   }
 
   public static int timeLimit(int cid, int s)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_case where id = ? and UNIX_TIMESTAMP(success_time) - UNIX_TIMESTAMP(start_date) < ?");
       ps.setInt(1, cid);
       ps.setInt(2, s);
       rs = ps.executeQuery();
       while (rs.next())
         re = 1;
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
     return re;
   }
 
   public static ArrayList<Integer> selectDetailid(int fbid, int type)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select detailid from xiyou_fb_achievement where fbid=? and type=?");
       ps.setInt(1, fbid);
       ps.setInt(2, type);
       rs = ps.executeQuery();
       String[] detailid;
       int i;
       for (; rs.next(); 
         i < detailid.length)
       {
         detailid = rs.getString("detailid").split(",");
         i = 0; continue;
         list.add(Integer.valueOf(Integer.parseInt(detailid[i])));
 
         i++;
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
 
   public static String selectAchievementPrize(int fbid, int type)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     String re = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_achievement where fbid=? and type=?");
       ps.setInt(1, fbid);
       ps.setInt(2, type);
       rs = ps.executeQuery();
       while (rs.next())
         re = rs.getString("prize") + "/" + rs.getInt("prizetype") + "/" + rs.getInt("gid") + "/" + rs.getString("region");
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
     return re;
   }
 
   public static ArrayList<Integer> selectAchievementCount(int fbid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select type from xiyou_fb_achievement where fbid=?");
       ps.setInt(1, fbid);
       rs = ps.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt(1)));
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
 
   public static String selectAchievementDetail(int fbid, int type)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     String re = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_achievement where fbid=? and type=?");
       ps.setInt(1, fbid);
       ps.setInt(2, type);
       rs = ps.executeQuery();
       while (rs.next())
         re = rs.getString("detailid");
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
     return re;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.FbAchievementDAO
 * JD-Core Version:    0.6.2
 */