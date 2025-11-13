 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.BankLogBean;
 import com.game.xiyou.bean.VIPCardBean;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.VIPCardLogic;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class VIPCardDAO
 {
   public static final String SELECT_HAS_VIP_CARD = "SELECT user_id from xiyou_vip_card where user_id=? ";
   public static final String SELECT_VIP_CARD_INFO = "SELECT user_id,last_count,all_count,all_gold,next_time,creation_date,(now() > next_time) as can_tq from xiyou_vip_card where user_id=?";
   public static final String SELECT_VIP_LOGS_INFO = "SELECT user_id,use_time,gold,count from xiyou_vipcard_log  where user_id=? order by use_time desc ";
   public static final String SELECT_CHECK_VIP_CARD_TQ = "SELECT user_id,last_count,all_count,all_gold,next_time,creation_date,(now() > next_time) as can_tq from xiyou_vip_card where last_count>0 and now() > next_time";
   public static final String UPDATE_VIP_CARD_TQ = "update xiyou_vip_card  set last_count=last_count-1, next_time=DATE_ADD(now(),INTERVAL 1 MONTH) where user_id=?";
   public static final String INSERT_VIP_CARD_LOG = "insert into xiyou_vipcard_log (user_id,use_time,gold,count) values(?,now(),?,?) ";
 
   public static boolean checkHasVIPCard(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT user_id from xiyou_vip_card where user_id=? ");
 
       pstmt.setInt(1, user_id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         return true;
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
     catch (Exception localException12)
     {
     }
     return false;
   }
 
   public static VIPCardBean getVIPCardInfo(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT user_id,last_count,all_count,all_gold,next_time,creation_date,(now() > next_time) as can_tq from xiyou_vip_card where user_id=?");
 
       pstmt.setInt(1, user_id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         VIPCardBean bean = new VIPCardBean();
         bean.setUser_id(rs.getInt("user_id"));
         bean.setLast_count(rs.getInt("last_count"));
         bean.setAll_count(rs.getInt("all_count"));
         bean.setAll_gold(rs.getInt("all_gold"));
         bean.setNext_time(rs.getTimestamp("next_time"));
         bean.setCreation_time(rs.getTimestamp("creation_date"));
 
         bean.setCan_tq(rs.getInt("can_tq"));
 
         return bean;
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
     catch (Exception localException12)
     {
     }
     return null;
   }
 
   public static ArrayList<BankLogBean> getVIP_logs(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT user_id,use_time,gold,count from xiyou_vipcard_log  where user_id=? order by use_time desc ");
 
       pstmt.setInt(1, user_id);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         BankLogBean bean = new BankLogBean();
         bean.setMoney(rs.getInt("gold"));
         bean.setType(rs.getInt("count"));
         bean.setCreation_date(rs.getTimestamp("use_time"));
 
         list.add(bean);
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
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static void day_do_tq()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT user_id,last_count,all_count,all_gold,next_time,creation_date,(now() > next_time) as can_tq from xiyou_vip_card where last_count>0 and now() > next_time");
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         VIPCardBean bean = new VIPCardBean();
         bean.setUser_id(rs.getInt("user_id"));
         bean.setLast_count(rs.getInt("last_count"));
         bean.setAll_count(rs.getInt("all_count"));
         bean.setAll_gold(rs.getInt("all_gold"));
         bean.setNext_time(rs.getTimestamp("next_time"));
         bean.setCreation_time(rs.getTimestamp("creation_date"));
 
         bean.setCan_tq(rs.getInt("can_tq"));
 
         do_tq(bean);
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
 
   public static int do_tq(VIPCardBean bean)
   {
     int r = 0;
     if (bean.getCan_tq() > 0)
     {
       Connection con = null;
       PreparedStatement pstmt = null;
       try
       {
         con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
         pstmt = con.prepareStatement("update xiyou_vip_card  set last_count=last_count-1, next_time=DATE_ADD(now(),INTERVAL 1 MONTH) where user_id=?");
 
         pstmt.setInt(1, bean.getUser_id());
 
         pstmt.executeUpdate();
         pstmt.close();
 
         TempLogic.userAddGold(bean.getUser_id(), 10, 53, 0, 0);
 
         pstmt = con.prepareStatement("insert into xiyou_vipcard_log (user_id,use_time,gold,count) values(?,now(),?,?) ");
 
         pstmt.setInt(1, bean.getUser_id());
         pstmt.setInt(2, 10);
         pstmt.setInt(3, bean.getAll_count() - bean.getLast_count() + 1);
 
         pstmt.executeUpdate();
       }
       catch (Exception e)
       {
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
           con.close(); } catch (Exception localException4) {  } 
       }try { con.close(); }
       catch (Exception localException6)
       {
       }
 
     }
     else
     {
       return -2;
     }
 
     VIPCardLogic.clearBufByUser(bean.getUser_id());
 
     return r;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.VIPCardDAO
 * JD-Core Version:    0.6.2
 */