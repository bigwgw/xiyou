 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ReligionBet;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class ReligionBetDAO
 {
   private static final String INSERT_BET_LOG = "insert into xiyou_religionbet_log values(?,?,?,now())";
   private static final String INSERT_ROLE_BET = "insert into xiyou_religionbet values(?,?,?,?,?,?,?)";
   private static final String UPDATE_ROLE_BET = "update xiyou_religionbet set bonus=?,bet=bet+? where id=? and lid=? and role_id=? and religion_id=?";
   private static final String SELECT_ROLE_BET = "select * from xiyou_religionbet where id=? and lid=? and role_id=? and religion_id=?";
   private static final String INSERT_BET_INFO = "insert into xiyou_religionbet_info values(?,?,?,?,?,?,?,?)";
   private static final String UPDATE_BET_INFO = "update xiyou_religionbet_info set Aodds=?,Bodds=?,Abet=?,Bbet=? where id=? and lid=? and religionA_id=? and religionB_id=?";
   private static final String SELECT_BET_INFO = "select * from xiyou_religionbet_info where id=? and lid=?";
 
   public static ArrayList<ReligionBet> getReligionBetDAO(int id, int lid)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_religionbet_info where id=? and lid=?");
       ps.setInt(1, id);
       ps.setInt(2, lid);
       rs = ps.executeQuery();
       while (rs.next()) {
         ReligionBet bean = new ReligionBet();
         bean.setId(rs.getInt("id"));
         bean.setLid(rs.getInt("lid"));
         bean.setReligionA_id(rs.getInt("religionA_id"));
         bean.setReligionB_id(rs.getInt("religionB_id"));
         bean.setAodds(rs.getDouble("Aodds"));
         bean.setBodds(rs.getDouble("Bodds"));
         bean.setAbet(rs.getInt("Abet"));
         bean.setBbet(rs.getInt("Bbet"));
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
 
   public static void updateBetInfoDAO(double Aodds, double Bodds, int Abet, int Bbet, int id, int lid, int religionA_id, int religionB_id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_religionbet_info set Aodds=?,Bodds=?,Abet=?,Bbet=? where id=? and lid=? and religionA_id=? and religionB_id=?");
       ps.setDouble(1, Aodds);
       ps.setDouble(2, Bodds);
       ps.setInt(3, Abet);
       ps.setInt(4, Bbet);
       ps.setInt(5, id);
       ps.setInt(6, lid);
       ps.setInt(7, religionA_id);
       ps.setInt(8, religionB_id);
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
 
   public static void insertReligionInfoDAO(int id, int lid, int religionA_id, int religionB_id, double Aodds, double Bodds, int Abet, int Bbet)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_religionbet_info values(?,?,?,?,?,?,?,?)");
       ps.setInt(1, id);
       ps.setInt(2, lid);
       ps.setInt(3, religionA_id);
       ps.setInt(4, religionB_id);
       ps.setDouble(5, Aodds);
       ps.setDouble(6, Bodds);
       ps.setInt(7, 1000);
       ps.setInt(8, 1000);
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
 
   public static ReligionBet getReligionBetDAO(int id, int lid, int role_id, int religion_id)
   {
     ReligionBet bean = new ReligionBet();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_religionbet where id=? and lid=? and role_id=? and religion_id=?");
       ps.setInt(1, id);
       ps.setInt(2, lid);
       ps.setInt(3, role_id);
       ps.setInt(4, religion_id);
       rs = ps.executeQuery();
       while (rs.next()) {
         bean.setId(rs.getInt("id"));
         bean.setLid(rs.getInt("lid"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setReligionA_id(rs.getInt("religion_id"));
         bean.setBonus(rs.getInt("bonus"));
         bean.setAbet(rs.getInt("bet"));
         bean.setState(rs.getInt("state"));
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
 
   public static void updateRoleBetDAO(int bonus, int bet, int id, int lid, int role_id, int religion_id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_religionbet set bonus=?,bet=bet+? where id=? and lid=? and role_id=? and religion_id=?");
       ps.setInt(1, bonus);
       ps.setInt(2, bet);
       ps.setInt(3, id);
       ps.setInt(4, lid);
       ps.setInt(5, role_id);
       ps.setInt(6, religion_id);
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
 
   public static void insertRoleBetDAO(int id, int lid, int role_id, int religion_id, int bonus, int bet)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_religionbet values(?,?,?,?,?,?,?)");
       ps.setInt(1, id);
       ps.setInt(2, lid);
       ps.setInt(3, role_id);
       ps.setInt(4, religion_id);
       ps.setInt(5, bonus);
       ps.setInt(6, bet);
       ps.setInt(7, 0);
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
 
   public static void insertBetLogDAO(int role_id, int religion_id, int bet)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_religionbet_log values(?,?,?,now())");
       ps.setInt(1, role_id);
       ps.setInt(2, religion_id);
       ps.setInt(3, bet);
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.ReligionBetDAO
 * JD-Core Version:    0.6.2
 */