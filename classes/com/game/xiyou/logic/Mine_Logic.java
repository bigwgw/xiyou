 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MineMessage;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.sky_module.RequestProcess;
 import com.game.xiyou.sky_module.SanguoRequest;
 import com.game.xiyou.sky_module.SanguoResponse;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.forum.Util;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.Hashtable;
 
 public class Mine_Logic
 {
   public static Hashtable<Integer, int[]> user_c_maps = new Hashtable();
 
   public static String[] type_name = { "挖宝", "银两", "药品", "矿石", "宝石", "原石", "鲜花", "代金", "金砖", "挖空", "书籍" };
 
   private static String SELECT_USER_WB_COUNT = "SELECT  day_wb_count,can_count from xiyou_user_mine where role_id=?";
 
   private static String UPDATE_ADD_USER_WB_COUNT = "UPDATE xiyou_user_mine set day_wb_count=day_wb_count+1,can_count=can_count-1 where role_id=?";
 
   private static String UPDATE_USER_CAN_COUNT = "UPDATE xiyou_user_mine set can_count=can_count+? where role_id=?";
 
   private static String INSERT_MINE_USER = "insert into xiyou_user_mine (role_id)values(?)";
 
   private static String UPDATE_CLEAR_USER_WB_COUNT = "UPDATE xiyou_user_mine set day_wb_count=0 where day_wb_count<>0";
 
   private static String UPDATE_CLEAR_USER_CAN_COUNT = "UPDATE xiyou_user_mine set can_count=0 where can_count<0";
   public static final String Mark_para = "AAAAAAAAAATYU";
   public static String[] log_str = new String[10];
 
   private static String SELECT_USER_HAS_PAY = "SELECT rmb from xiyou_pay where userid=? and state=1 ";
 
   private static String SELECT_USER_HAS_PAY_10000 = "SELECT sum(rmb)as s from xiyou_pay where userid=? and state=1 ";
   public static ArrayList<MineMessage> minemessage = new ArrayList();
   private static final String SELECT_USER_QB_COUNT = "select qb_count from xiyou_user_qb where role_id=?";
   private static final String INSERT_USER_QB_COUNT = "insert into xiyou_user_qb (role_id,qb_count)values(?,1)";
   private static final String ADD_USER_QB_COUNT = "update xiyou_user_qb set qb_count=qb_count+1 where role_id=?";
   private static final String CLEAR_USER_QB_COUNT = "update xiyou_user_qb set qb_count=0";
 
   public static void add_log_str(String nr)
   {
     if ((nr == null) || (nr.length() < 3)) return;
 
     String str = Util.formatTime(new Date().getTime(), "HH:mm") + ")";
 
     for (int i = log_str.length - 1; i > 0; i--)
     {
       log_str[i] = log_str[(i - 1)];
     }
 
     log_str[0] = (str + nr);
   }
 
   public static void add_log_minemessage(String nr, SanguoResponse rps, SanguoRequest req, Session ses, SiteBean site)
   {
     if ((nr == null) || (nr.length() < 3)) return;
 
     String str = Util.formatTime(new Date().getTime(), "HH:mm");
     MineMessage msg = new MineMessage();
     msg.setTimeid(System.currentTimeMillis());
 
     msg.setMessage(nr);
     msg.setDate(str);
 
     ChatLogic.addAreaChat(3, 1000, "系统", nr);
 
     RequestProcess.sendChat_ALL(req, rps, ses, site);
   }
 
   public static int[] getUser_C_MAP(int roleid)
   {
     Integer role_ID = new Integer(roleid);
 
     return (int[])user_c_maps.get(role_ID);
   }
 
   public static void cleaar_User_C_MAP(int roleid)
   {
     Integer role_ID = new Integer(roleid);
 
     user_c_maps.remove(role_ID);
   }
 
   public static int[] create_User_C_MAP(int roleid)
   {
     Integer role_ID = new Integer(roleid);
 
     int[] tmp = new int[9];
 
     return (int[])user_c_maps.put(role_ID, tmp);
   }
 
   public static void set_User_C_MAP_bl(int roleid, int b_id, int type)
   {
     Integer role_ID = new Integer(roleid);
 
     int[] tmp = (int[])user_c_maps.get(role_ID);
 
     if (tmp != null)
     {
       tmp[b_id] = type;
     }
   }
 
   public static int[] getUser_WB_Count(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int[] rtn = new int[2];
     rtn[0] = 99;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_USER_WB_COUNT);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         rtn[0] = rs.getInt("day_wb_count");
         rtn[1] = rs.getInt("can_count");
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       int[] arrayOfInt1 = rtn; return arrayOfInt1;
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
       }
       catch (Exception localException6) {
       }
     }
     return rtn;
   }
 
   public static int addUser_WB_Count(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(UPDATE_ADD_USER_WB_COUNT);
       pstmt.setInt(1, user_id);
 
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement(SELECT_USER_WB_COUNT);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         return rs.getInt("can_count");
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     } finally {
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
     try
     {
       pstmt.close();
     } catch (Exception localException7) {
     }
     try {
       con.close();
     }
     catch (Exception localException8)
     {
     }
     return 0;
   }
 
   public static int addUser_Can_Count(int user_id, int count)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       try
       {
         pstmt = con.prepareStatement(INSERT_MINE_USER);
         pstmt.setInt(1, user_id);
         pstmt.executeUpdate();
         pstmt.close();
       }
       catch (Exception localException1) {
       }
       pstmt = con.prepareStatement(UPDATE_USER_CAN_COUNT);
       pstmt.setInt(1, count);
       pstmt.setInt(2, user_id);
 
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException4) {
       }
       try {
         con.close();
       }
       catch (Exception localException5) {
       }
     }
     return 1;
   }
 
   public static int day_clear()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(UPDATE_CLEAR_USER_WB_COUNT);
 
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     } finally {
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
     return 1;
   }
 
   public static int day_clear_can_count()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(UPDATE_CLEAR_USER_CAN_COUNT);
 
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     } finally {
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
     return 1;
   }
 
   public static boolean hasPay(int user_id)
   {
     Boolean rtn = Boolean.valueOf(false);
     String key = "SGhasPay|" + user_id;
     if ((rtn = (Boolean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       rtn = hasPay_DB(user_id);
 
       if (rtn == null) {
         return false;
       }
       FluctuantCache.getInstance().putCacheObject(key, rtn);
     }
     return rtn.booleanValue();
   }
 
   public static Boolean hasPay_DB(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_USER_HAS_PAY);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return new Boolean(true);
       }
     }
     catch (Exception e)
     {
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
 
   public static boolean hasPay10000(int user_id)
   {
     Boolean rtn = Boolean.valueOf(false);
     String key = "SGhasPay1W|" + user_id;
     if ((rtn = (Boolean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       rtn = hasPay10000_DB(user_id);
 
       if (rtn == null) {
         return false;
       }
       FluctuantCache.getInstance().putCacheObject(key, rtn);
     }
     return rtn.booleanValue();
   }
 
   public static Boolean hasPay10000_DB(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_USER_HAS_PAY_10000);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         int s = rs.getInt("s");
         Boolean localBoolean;
         if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC"))) {
           if (s >= 100)
           {
             return new Boolean(true);
           }
         }
         else if (s >= 10000)
         {
           return new Boolean(true);
         }
 
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return null;
     } finally {
       try {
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
       catch (Exception localException12)
       {
       }
     }
     try
     {
       rs.close();
     } catch (Exception localException13) {
     }
     try {
       pstmt.close();
     } catch (Exception localException14) {
     }
     try {
       con.close();
     }
     catch (Exception localException15) {
     }
     return null;
   }
 
   public static boolean checkWBTime(int user_id)
   {
     Long last_time = new Long(0L);
     String key = "SGcheckWBTime|" + user_id;
     if ((last_time = (Long)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       last_time = new Long(0L);
     }
 
     if (System.currentTimeMillis() - last_time.longValue() > 1000L)
     {
       return true;
     }
 
     return false;
   }
 
   public static void updateWBTime(int user_id)
   {
     String key = "SGcheckWBTime|" + user_id;
 
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     FluctuantCache.getInstance().putCacheObject(key, new Long(System.currentTimeMillis()));
   }
 
   public static void addUserQBCount(int user_id)
   {
     String key = "SGUserQBCount|" + user_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     addUserQBCount_DB(user_id);
   }
 
   public static int getUserQBCount(int userid)
   {
     Integer rtn = null;
 
     String key = "SGUserQBCount|" + userid;
     if ((rtn = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       rtn = new Integer(getUserQBCount_DB(userid));
       FluctuantCache.getInstance().putCacheObject(key, rtn);
     }
 
     return rtn.intValue();
   }
 
   public static void addUserQBCount_DB(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean hasDB = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select qb_count from xiyou_user_qb where role_id=?");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         hasDB = true;
       }
 
       rs.close();
       pstmt.close();
 
       if (hasDB)
       {
         pstmt = con.prepareStatement("update xiyou_user_qb set qb_count=qb_count+1 where role_id=?");
         pstmt.setInt(1, user_id);
         pstmt.executeUpdate();
       }
       else
       {
         pstmt = con.prepareStatement("insert into xiyou_user_qb (role_id,qb_count)values(?,1)");
         pstmt.setInt(1, user_id);
         pstmt.executeUpdate();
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
 
   public static int getUserQBCount_DB(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select qb_count from xiyou_user_qb where role_id=?");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return rs.getInt("qb_count");
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return 0;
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
     return 0;
   }
 
   public static int clearUserQBCount_DB()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_user_qb set qb_count=0");
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return 0;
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.Mine_Logic
 * JD-Core Version:    0.6.2
 */