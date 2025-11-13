 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FunctionNpcInfoSetting;
 import com.game.xiyou.bean.FunctionSetting;
 import com.game.xiyou.bean.FunctionState;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.List;
 
 public class FunctionSettingDAO
 {
   private static final String UPDATE_FUNCTION_STATE = "update xiyou_function_setting set state=?,time=now() where id=?";
   private static final String INSERT_FUNCTION = "insert into xiyou_function_setting values(?,?,0,now())";
   private static final String SELECT_FUNCTION_STATE = "select * from xiyou_function_setting where id=?";
   private static final String SELECT_FUNCTION_SETTING = "select * from xiyou_function_setting order by id";
   private static final String SELECT_HD_NPC_INFO = "select a.* , b.name,b.state,b.day1 ,b.day2 ,b.npcid from xiyou_hd_npc_info as a ,xiyou_hd_state as b where a.id = ? and a.id = b.id";
 
   public static void insertFunctionDAO(int id, String name)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_function_setting values(?,?,0,now())");
       ps.setInt(1, id);
       ps.setString(2, Tools.getString_gbk_to_iso(name));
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
 
   public static void updateFunctionStateDAO(int state, int id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_function_setting set state=?,time=now() where id=?");
       ps.setInt(1, state);
       ps.setInt(2, id);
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
 
   public static ArrayList<FunctionSetting> getFunctionSettingList()
   {
     FunctionSetting bean = null;
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_function_setting order by id");
       rs = ps.executeQuery();
       while (rs.next()) {
         bean = new FunctionSetting();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setState(rs.getInt("state"));
         bean.setTime(rs.getTimestamp("time"));
         list.add(bean);
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, ps, rs);
     }
     return list;
   }
 
   public static boolean getHDStateFromMaster(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con
         .prepareStatement("select state ,day1 , day2 from xiyou_hd_state where id = " + 
         id);
       rs = pstmt.executeQuery();
       if (rs.next())
         if (rs.getInt("day1") <= rs.getInt("day2")) { if (((rs.getInt(1) != 1) || 
             (SanGuoUtil.DAY_OF_MONTH < rs.getInt("day1")) || 
             (SanGuoUtil.DAY_OF_MONTH > rs
             .getInt("day2"))) && (
             (rs.getInt(1) != 1) || 
             (rs
             .getInt("day1") != 0) || (rs.getInt("day2") != 0))); } else while (true) { return true;
 
             if ((rs.getInt(1) != 1) || (
               (SanGuoUtil.DAY_OF_MONTH < rs.getInt("day1")) && 
               (SanGuoUtil.DAY_OF_MONTH > rs
               .getInt("day2")))) if ((rs.getInt(1) != 1) || 
                 (rs
                 .getInt("day1") != 0) || (rs.getInt("day2") != 0))
                 break;
           }
     }
     catch (Exception e)
     {
       e.printStackTrace();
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
     return false;
   }
 
   public static FunctionNpcInfoSetting getHDNpcInfoFromMaster(int id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FunctionNpcInfoSetting bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       ps = con.prepareStatement("select a.* , b.name,b.state,b.day1 ,b.day2 ,b.npcid from xiyou_hd_npc_info as a ,xiyou_hd_state as b where a.id = ? and a.id = b.id");
       ps.setInt(1, id);
       rs = ps.executeQuery();
       if (rs.next()) {
         bean = new FunctionNpcInfoSetting();
         bean.setHdname(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("b.name")));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("a.name")));
         bean.setImg(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("img")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("descr")));
         bean.setSubject(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("subject")));
         bean.setTime(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("time")));
         bean.setExplain(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("explain")));
         bean.setPage_explain(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("page_explain")));
         bean.setDay1(rs.getInt("b.day1"));
         bean.setDay2(rs.getInt("b.day2"));
         bean.setState(rs.getInt("b.state"));
         bean.setNpcid(rs.getInt("b.npcid"));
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
 
   public static void closeDBConnect(Connection con, PreparedStatement pstmt, ResultSet rs)
   {
     try
     {
       if (rs != null)
         rs.close();
     }
     catch (Exception localException) {
     }
     try {
       pstmt.close();
     } catch (Exception localException1) {
     }
     try {
       con.close();
     } catch (Exception localException2) {
     }
   }
 
   public static FunctionState getHDSwitchInfo(int id) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FunctionState bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       ps = con.prepareStatement("select * from xiyou_hd_state where id = ?");
       ps.setInt(1, id);
       rs = ps.executeQuery();
       if (rs.next()) {
         bean = new FunctionState();
         bean.setState(rs.getInt("state"));
         bean.setDay1(rs.getInt("day1"));
         bean.setDay2(rs.getInt("day2"));
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, ps, rs);
     }
     return bean;
   }
 
   public static List<Integer> getFunctionTestUserList(int act_id) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     List list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       ps = con.prepareStatement("select roleid from sanguo_function_test_user where sub_id = ? and act_id = ? and state = 1");
       ps.setInt(1, SanGuoUtil.SUBAREA_ID);
       ps.setInt(2, act_id);
       rs = ps.executeQuery();
       if (rs.next())
         list.add(Integer.valueOf(rs.getInt("roleid")));
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       closeDBConnect(con, ps, rs);
     }
     return list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.FunctionSettingDAO
 * JD-Core Version:    0.6.2
 */