 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FbDoorBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class FbDoorDAO
 {
   private static String selectDoor = "select * from xiyou_fb_door where fbid=? and siteid=?";
   private static String selectDoorByDoorId = "select * from xiyou_fb_door where id=?";
 
   private static String selectDoorLog = "select * from xiyou_fb_door_log where cid=? and doorid=?";
   private static String selectDoorLogByCid = "select * from xiyou_fb_door_log where cid=?";
   private static String insertDoorLog = "insert into xiyou_fb_door_log(cid, doorid, rest) values(?,?,?)";
   private static String updateDoorLog = "update xiyou_fb_door_log set rest=rest-1 where cid=? and doorid=?";
 
   private static String selectDoorToSite = "select * from xiyou_fb_door_tosite";
   private static String selectDoorToSiteByDoorId = "select * from xiyou_fb_door_tosite where portal=?";
 
   public static FbDoorBean selectDoor(int fbid, int siteid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FbDoorBean door = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(selectDoor);
       ps.setInt(1, fbid);
       ps.setInt(2, siteid);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         door = new FbDoorBean();
         door.setId(rs.getInt("id"));
         door.setFbid(fbid);
         door.setSiteid(siteid);
         door.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         door.setDurable(rs.getInt("durable"));
         door.setNpcid(rs.getInt("npcid"));
         door.setPrize(rs.getInt("prize"));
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
     return door;
   }
 
   public static FbDoorBean selectDoorByDoorId(int id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FbDoorBean door = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(selectDoorByDoorId);
       ps.setInt(1, id);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         door = new FbDoorBean();
         door.setId(id);
         door.setFbid(rs.getInt("fbid"));
         door.setSiteid(rs.getInt("siteid"));
         door.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         door.setDurable(rs.getInt("durable"));
         door.setNpcid(rs.getInt("npcid"));
         door.setPrize(rs.getInt("prize"));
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
     return door;
   }
 
   public static FbDoorBean selectDoorLog(int cid, int doorid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FbDoorBean door = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(selectDoorLog);
       ps.setInt(1, cid);
       ps.setInt(2, doorid);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         door = new FbDoorBean();
         door.setId(rs.getInt("id"));
         door.setCid(cid);
         door.setDoorid(doorid);
         door.setRest(rs.getInt("rest"));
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
     return door;
   }
 
   public static ArrayList<Integer> selectDoorLogByCid(int cid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList doorList = new ArrayList();
     FbDoorBean door = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(selectDoorLogByCid);
       ps.setInt(1, cid);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         if (rs.getInt("rest") <= 0)
           doorList.add(Integer.valueOf(rs.getInt("doorid")));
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
     return doorList;
   }
 
   public static int insertDoorLog(int cid, int doorid, int durable)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(insertDoorLog);
       ps.setInt(1, cid);
       ps.setInt(2, doorid);
       ps.setInt(3, durable);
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
 
   public static int updateDoorLog(int cid, int doorid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(updateDoorLog);
       ps.setInt(1, cid);
       ps.setInt(2, doorid);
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
 
   public static HashMap<Integer, FbDoorBean> selectDoorToSite()
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HashMap map = new HashMap();
     FbDoorBean door = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(selectDoorToSite);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         door = new FbDoorBean();
         door.setSiteid(rs.getInt("tosite"));
         door.setDoorids(Tools.getString_ISO_8859_1_to_gbk(rs.getString("doorids")));
         door.setPortal(rs.getInt("portal"));
 
         map.put(Integer.valueOf(rs.getInt("tosite")), door);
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
     return map;
   }
 
   public static FbDoorBean selectDoorToSiteByDoorId(int doorid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FbDoorBean door = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(selectDoorToSiteByDoorId);
       ps.setInt(1, doorid);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         door = new FbDoorBean();
         door.setSiteid(rs.getInt("tosite"));
         door.setDoorids(Tools.getString_ISO_8859_1_to_gbk(rs.getString("doorids")));
         door.setPortal(rs.getInt("portal"));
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
     return door;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.FbDoorDAO
 * JD-Core Version:    0.6.2
 */