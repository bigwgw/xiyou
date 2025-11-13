 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FightHelperDropBean;
 import com.game.xiyou.bean.FightHelperLogsBean;
 import com.game.xiyou.bean.FightHelperTryBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class FightHelpDAO
 {
   private static final String SELECT_FIGHT_TRY = "select * from xiyou_fight_helper_try where roleid = ?";
   private static final String INSERT_FIGHT_TRY = "insert into xiyou_fight_helper_try(roleid,try_fight,creation_date) values(?,0,now())";
   private static final String UPDATE_FIGHT_TRY = "update xiyou_fight_helper_try set try_fight = 1 where roleid = ?";
   private static final String CLEAR_FIGHT_TRY = "delete from xiyou_fight_helper_try";
   private static final String SELECT_FIGHT_LOGS = "select * from xiyou_fight_helper_logs where roleid = ? and day = ?";
   private static final String INSERT_FIGHT_LOGS = "insert into xiyou_fight_helper_logs(roleid,fight_count,creation_date,day) values (?,?,now(),?)";
   private static final String UPDATE_FIGHT_LOGS = "update xiyou_fight_helper_logs set fight_count = fight_count + ? where roleid = ? and day = ?";
   private static final String SELECT_FIGHT_LOGS_ORDER20 = "select * from xiyou_fight_helper_logs where day = ? order by fight_count desc limit 0,20";
   private static final String CLEAR_FIGHT_LOGS = "delete from xiyou_fight_helper_logs where DATE_SUB(CURDATE(), INTERVAL 7 DAY) <= date(creation_date)";
   private static final String SELECT_FIGHT_CORTEGE_LOGS = "select * from xiyou_fight_helper_cortege_logs where cortegeid = ? and day = ?";
   private static final String INSERT_FIGHT_CORTEGE_LOGS = "insert into xiyou_fight_helper_cortege_logs(cortegeid,fight_count,creation_date,day) values (?,?,now(),?)";
   private static final String UPDATE_FIGHT_CORTEGE_LOGS = "update xiyou_fight_helper_cortege_logs set fight_count = fight_count + ? where cortegeid = ? and day = ?";
   private static final String CLEAR_FIGHT_CORTEGE_LOGS = "delete from xiyou_fight_helper_cortege_logs";
   private static final String SELECT_FIGHT_DROP = "select * from xiyou_fight_helper_goods_logs where roleid = ?";
   private static final String SELECT_FIGHT_DROP_BY_GOODSID = "select * from xiyou_fight_helper_goods_logs where roleid = ? and goodsid = ?";
   private static final String INSERT_FIGHT_DROP = "insert into xiyou_fight_helper_goods_logs(roleid,descr) values(?,?)";
   private static final String UPDATE_FIGHT_DROP = "update xiyou_fight_helper_goods_logs set num = num + ? where roleid = ? and goodsid = ?";
   private static final String CLEAR_FIGHT_DROP = "delete from xiyou_fight_helper_goods_logs";
 
   public static FightHelperTryBean selectFightTry(int roleid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FightHelperTryBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fight_helper_try where roleid = ?");
       ps.setInt(1, roleid);
       rs = ps.executeQuery();
       if (rs.next()) {
         bean = new FightHelperTryBean();
         bean.setRoleid(roleid);
         bean.setTryf(rs.getInt("try_fight"));
         bean.setCreation_date(rs.getString("creation_date"));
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
 
   public static int insertFightTry(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_fight_helper_try(roleid,try_fight,creation_date) values(?,0,now())");
       pstmt.setInt(1, roleid);
       re = pstmt.executeUpdate();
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
       } catch (Exception localException4) {
       }
     }
     return re;
   }
 
   public static int updateFightTry(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_fight_helper_try set try_fight = 1 where roleid = ?");
       pstmt.setInt(1, roleid);
       re = pstmt.executeUpdate();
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
       } catch (Exception localException4) {
       }
     }
     return re;
   }
 
   public static void clearFightTry()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_fight_helper_try");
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
 
   public static FightHelperLogsBean selectFightLogs(int roleid, int day)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FightHelperLogsBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fight_helper_logs where roleid = ? and day = ?");
       ps.setInt(1, roleid);
       ps.setInt(2, day);
       rs = ps.executeQuery();
       if (rs.next()) {
         bean = new FightHelperLogsBean();
         bean.setRoleid(roleid);
         bean.setFight_count(rs.getInt("fight_count"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setDay(rs.getInt("day"));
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
 
   public static int insertFightLogs(int roleid, int fight_count, int day)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_fight_helper_logs(roleid,fight_count,creation_date,day) values (?,?,now(),?)");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, fight_count);
       pstmt.setInt(3, day);
       re = pstmt.executeUpdate();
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
       } catch (Exception localException4) {
       }
     }
     return re;
   }
 
   public static int updateFightLogs(int roleid, int day, int fight_cout)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_fight_helper_logs set fight_count = fight_count + ? where roleid = ? and day = ?");
       pstmt.setInt(1, fight_cout);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, day);
       re = pstmt.executeUpdate();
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
       } catch (Exception localException4) {
       }
     }
     return re;
   }
 
   public static ArrayList<FightHelperLogsBean> selectFightLogsOrderBy20(int day)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     FightHelperLogsBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fight_helper_logs where day = ? order by fight_count desc limit 0,20");
       ps.setInt(1, day);
       rs = ps.executeQuery();
       while (rs.next()) {
         bean = new FightHelperLogsBean();
         bean.setRoleid(rs.getInt("roleid"));
         bean.setFight_count(rs.getInt("fight_count"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setDay(rs.getInt("day"));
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
 
   public static void clearFightLogs()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_fight_helper_logs where DATE_SUB(CURDATE(), INTERVAL 7 DAY) <= date(creation_date)");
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
 
   public static ArrayList<FightHelperDropBean> selectFightDrop(int roleid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     FightHelperDropBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fight_helper_goods_logs where roleid = ?");
       ps.setInt(1, roleid);
       rs = ps.executeQuery();
       while (rs.next()) {
         bean = new FightHelperDropBean();
         bean.setRoleid(rs.getInt("roleid"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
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
 
   public static int insertFightDrop(int roleid, String descr)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_fight_helper_goods_logs(roleid,descr) values(?,?)");
       pstmt.setInt(1, roleid);
       pstmt.setString(2, Tools.getString_gbk_to_iso(descr));
       re = pstmt.executeUpdate();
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
       } catch (Exception localException4) {
       }
     }
     return re;
   }
 
   public static void clearFightDrop()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_fight_helper_goods_logs");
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
 
   public static FightHelperLogsBean selectFightCortegeLogs(int cortegeid, int day)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FightHelperLogsBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fight_helper_cortege_logs where cortegeid = ? and day = ?");
       ps.setInt(1, cortegeid);
       ps.setInt(2, day);
       rs = ps.executeQuery();
       if (rs.next()) {
         bean = new FightHelperLogsBean();
         bean.setRoleid(cortegeid);
         bean.setFight_count(rs.getInt("fight_count"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setDay(rs.getInt("day"));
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
 
   public static int insertFightCortegeLogs(int cortegeid, int fight_count, int day)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_fight_helper_cortege_logs(cortegeid,fight_count,creation_date,day) values (?,?,now(),?)");
       pstmt.setInt(1, cortegeid);
       pstmt.setInt(2, fight_count);
       pstmt.setInt(3, day);
       re = pstmt.executeUpdate();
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
       } catch (Exception localException4) {
       }
     }
     return re;
   }
 
   public static int updateFightCortegeLogs(int cortegeid, int day, int fight_cout)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_fight_helper_cortege_logs set fight_count = fight_count + ? where cortegeid = ? and day = ?");
       pstmt.setInt(1, fight_cout);
       pstmt.setInt(2, cortegeid);
       pstmt.setInt(3, day);
       re = pstmt.executeUpdate();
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
       } catch (Exception localException4) {
       }
     }
     return re;
   }
 
   public static void clearFightCortegeLogs()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_fight_helper_cortege_logs");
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.FightHelpDAO
 * JD-Core Version:    0.6.2
 */