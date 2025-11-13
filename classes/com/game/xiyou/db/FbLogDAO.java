 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FbCaseBean;
 import com.game.xiyou.bean.FbCasePlayerBean;
 import com.game.xiyou.bean.FbPrizeBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class FbLogDAO
 {
   private static String insert_fb_prize = "insert into xiyou_fb_prize_log(fb_id, role_id, isawarded, prize_type, prize_num, prize_gid, prize_date) values(?,?,?,?,?,?,now())";
 
   private static String select_fb_case = "select * from xiyou_fb_case where to_days(now())- to_days(start_date) = 1 and status > 0";
   private static String select_fb_case_player_succ = "select b.* from xiyou_fb_case a, xiyou_fb_case_player b where to_days(now())- to_days(a.start_date) = 1 and a.status = 2 and a.id = b.case_id";
   private static String select_fb_case_player = "select b.fb_id, b.role_id, b.orders, b.createdate,a.status from xiyou_fb_case a, xiyou_fb_case_player b where to_days(now())- to_days(a.start_date) = 1 and a.status > 0 and a.id = b.case_id";
   private static String select_fb_prize = "select * from xiyou_fb_prize_log where to_days(now())- to_days(prize_date) = 1";
   private static String select_fb_hufu = "select count(*) as num from xiyou_log_goods where goods_id=369 and count=-1 and to_days(now())- to_days(creation_date) = 1";
 
   private static String insert_fb_case_log_join = "insert into xiyou_fb_case_logs(fbid, areaid, join_case, finish_case, createdate) values(?,?,?,?,?)";
   private static String insert_fb_case_player_log = "insert into xiyou_fb_player_logs(fbid, areaid, join_player, finish_player, prize_lvl, createdate) values(?,?,?,?,?,?)";
   private static String insert_fb_prize_log = "insert into xiyou_fb_prize_log(fbid, areaid, role_id, prize_gid, prize_num, prize_date) values(?,?,?,?,?,?)";
   private static String insert_fb_hufu = "insert into xiyou_fb_expend(areaid, num_hufu, log_time) values(?,?,now())";
 
   private static String select = "select b.fb_id, b.role_id, b.orders, b.createdate,a.status from xiyou_fb_case a, xiyou_fb_case_player b where a.start_date<'2012-08-24' and a.status > 0 and a.id = b.case_id";
 
   public static ArrayList<FbCaseBean> selectFbCase() {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     FbCaseBean fb = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(select_fb_case);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         fb = new FbCaseBean();
         fb.setCid(rs.getInt("id"));
         fb.setFbid(rs.getInt("fb_id"));
         fb.setStatus(rs.getInt("status"));
         fb.setStart(rs.getString("start_date"));
 
         list.add(fb);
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
     return list;
   }
 
   public static int insertFbCaseLogJoin(int fbid, int areaid, int jcase, int fcase, String time) {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       ps = con.prepareStatement(insert_fb_case_log_join);
       ps.setInt(1, fbid);
       ps.setInt(2, areaid);
       ps.setInt(3, jcase);
       ps.setInt(4, fcase);
       ps.setString(5, time);
       re = ps.executeUpdate();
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
     return re;
   }
 
   public static ArrayList<FbCasePlayerBean> selectFbCasePlayer()
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     FbCasePlayerBean fb = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       ps = con.prepareStatement(select_fb_case_player);
 
       rs = ps.executeQuery();
 
       while (rs.next()) {
         fb = new FbCasePlayerBean();
         fb.setFid(rs.getInt("fb_id"));
         fb.setRid(rs.getInt("role_id"));
         fb.setOrders(rs.getInt("orders"));
         fb.setCreatedate(rs.getString("createdate"));
         fb.setStatus(rs.getInt("status"));
 
         list.add(fb);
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
     return list;
   }
 
   public static int insertFbCasePlayerLog(int fbid, int areaid, int jplayer, int fplayer, int prizelvl, String time) {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       ps = con.prepareStatement(insert_fb_case_player_log);
       ps.setInt(1, fbid);
       ps.setInt(2, areaid);
       ps.setInt(3, jplayer);
       ps.setInt(4, fplayer);
       ps.setInt(5, prizelvl);
       ps.setString(6, time);
       re = ps.executeUpdate();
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
     return re;
   }
 
   public static int insertFbPrizeLogBySubarea(int fbid, int roleid, int isawarded, int prize_type, int prize_num, int prize_gid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(insert_fb_prize);
       ps.setInt(1, fbid);
       ps.setInt(2, roleid);
       ps.setInt(3, isawarded);
       ps.setInt(4, prize_type);
       ps.setInt(5, prize_num);
       ps.setInt(6, prize_gid);
       re = ps.executeUpdate();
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
     return re;
   }
 
   public static ArrayList<FbPrizeBean> selectFbPrize()
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     FbPrizeBean fb = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(select_fb_prize);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         fb = new FbPrizeBean();
         fb.setId(rs.getInt("id"));
         fb.setFb_id(rs.getInt("fb_id"));
         fb.setRole_id(rs.getInt("role_id"));
         fb.setIsawarded(rs.getInt("isawarded"));
         fb.setPrize_type(rs.getInt("prize_type"));
         fb.setPrize_num(rs.getInt("prize_num"));
         fb.setPrize_gid(rs.getInt("prize_gid"));
         fb.setPrize_date(rs.getString("prize_date"));
 
         list.add(fb);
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
     return list;
   }
 
   public static int insertFbPrizeLog(FbPrizeBean fb)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       ps = con.prepareStatement(insert_fb_prize_log);
       ps.setInt(1, fb.getFb_id());
       ps.setInt(2, SanGuoUtil.getSubAreaId());
       ps.setInt(3, fb.getRole_id());
       ps.setInt(4, fb.getPrize_gid());
       ps.setInt(5, fb.getPrize_num());
       ps.setString(6, fb.getPrize_date());
 
       re = ps.executeUpdate();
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
     return re;
   }
 
   public static int selectFbHufu()
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(select_fb_hufu);
       rs = ps.executeQuery();
 
       while (rs.next())
         re = rs.getInt("num");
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
 
   public static int insertFbHufuLog(int num)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       ps = con.prepareStatement(insert_fb_hufu);
       ps.setInt(1, SanGuoUtil.getSubAreaId());
       ps.setInt(2, num);
 
       re = ps.executeUpdate();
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
     return re;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.FbLogDAO
 * JD-Core Version:    0.6.2
 */