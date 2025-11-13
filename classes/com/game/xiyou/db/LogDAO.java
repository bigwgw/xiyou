 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.GoodsLogBean;
 import com.game.xiyou.bean.MoneyLogBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class LogDAO
 {
   public static int selectGoldLogLength(int user_id, String date)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select count(*) from xiyou_log_gold_bak where user_id=? and to_days(creation_date)<=to_days(?)");
       ps.setInt(1, user_id);
       ps.setString(2, date);
       rs = ps.executeQuery();
       while (rs.next())
         count = rs.getInt("1");
     }
     catch (Exception localException)
     {
       try {
         rs.close(); } catch (Exception localException1) {
       }try { ps.close(); } catch (Exception localException2) {
       }try { con.close(); }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close(); } catch (Exception localException4) {
       }try { ps.close(); } catch (Exception localException5) {
       }try { con.close(); } catch (Exception localException6) {  }
     }
     return count;
   }
   public static int selectGoodsLogLength(int user_id, String date) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select count(*) from xiyou_log_goods_bak where user_id=? and to_days(creation_date)<=to_days(?)");
       ps.setInt(1, user_id);
       ps.setString(2, date);
       rs = ps.executeQuery();
       while (rs.next())
         count = rs.getInt("1");
     }
     catch (Exception localException)
     {
       try {
         rs.close(); } catch (Exception localException1) {
       }try { ps.close(); } catch (Exception localException2) {
       }try { con.close(); }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close(); } catch (Exception localException4) {
       }try { ps.close(); } catch (Exception localException5) {
       }try { con.close(); } catch (Exception localException6) {  }
     }
     return count;
   }
   public static int selectMoneyLogLength(int user_id, String date) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select count(*) from xiyou_log_money_bak where user_id=? and to_days(creation_date)<=to_days(?)");
       ps.setInt(1, user_id);
       ps.setString(2, date);
       rs = ps.executeQuery();
       while (rs.next())
         count = rs.getInt("1");
     }
     catch (Exception localException)
     {
       try {
         rs.close(); } catch (Exception localException1) {
       }try { ps.close(); } catch (Exception localException2) {
       }try { con.close(); }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close(); } catch (Exception localException4) {
       }try { ps.close(); } catch (Exception localException5) {
       }try { con.close(); } catch (Exception localException6) {  }
     }
     return count;
   }
   public static ArrayList<MoneyLogBean> selectGoldLogBak(int user_id, int startpage, int pageNUM, String date) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     PreparedStatement pstmt_1 = null;
     ResultSet rs_1 = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select b.*,a.id,a.name from xiyou_user_role as a,xiyou_log_gold_bak as b where b.user_id = a.id and b.user_id=? and to_days(b.creation_date)<=to_days(?) order by b.creation_date desc limit ?,?");
       ps.setInt(1, user_id);
       ps.setString(2, date);
       ps.setInt(3, startpage);
       ps.setInt(4, pageNUM);
       rs = ps.executeQuery();
       while (rs.next()) {
         MoneyLogBean log = new MoneyLogBean();
         log.setUserid(rs.getInt("id"));
         log.setGold(rs.getInt("gold"));
         log.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         log.setGoodsid(rs.getInt("goods_id"));
         log.setType(rs.getInt("type"));
         log.setCount(rs.getInt("count"));
         log.setSurplus_gold(rs.getInt("surplus_gold"));
         log.setCreation_date(rs.getString("creation_date"));
         try {
           pstmt_1 = con
             .prepareStatement("SELECT name FROM xiyou_xiyou_ where id = " + 
             rs.getInt("goods_id"));
           rs_1 = pstmt_1.executeQuery();
           if (rs_1.next())
             log.setGoods_name(Tools.getString_ISO_8859_1_to_gbk(rs_1.getString("name")));
         }
         catch (Exception ex)
         {
           ex.printStackTrace();
         }
         list.add(log);
       }
     } catch (Exception e) {
       e.printStackTrace();
       try {
         rs.close(); } catch (Exception localException1) {
       }try { ps.close(); } catch (Exception localException2) {
       }try { rs_1.close(); } catch (Exception localException3) {
       }try { pstmt_1.close(); } catch (Exception localException4) {
       }try { con.close(); }
       catch (Exception localException5)
       {
       }
     }
     finally
     {
       try
       {
         rs.close(); } catch (Exception localException6) {
       }try { ps.close(); } catch (Exception localException7) {
       }try { rs_1.close(); } catch (Exception localException8) {
       }try { pstmt_1.close(); } catch (Exception localException9) {
       }try { con.close(); } catch (Exception localException10) {  }
     }
     return list;
   }
   public static ArrayList<MoneyLogBean> selectMoneyLogBak(int user_id, int startpage, int pageNUM, String date) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     PreparedStatement pstmt_1 = null;
     ResultSet rs_1 = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select b.*,a.id,a.name from xiyou_user_role as a,xiyou_log_money_bak as b where b.user_id = a.id and b.user_id=? and to_days(b.creation_date)<=to_days(?) order by b.creation_date desc limit ?,?");
       ps.setInt(1, user_id);
       ps.setString(2, date);
       ps.setInt(3, startpage);
       ps.setInt(4, pageNUM);
       rs = ps.executeQuery();
       while (rs.next()) {
         MoneyLogBean log = new MoneyLogBean();
         log.setUserid(rs.getInt("id"));
         log.setMoney(rs.getInt("money"));
         log.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         log.setGoodsid(rs.getInt("goods_id"));
         log.setType(rs.getInt("type"));
         log.setCount(rs.getInt("count"));
         log.setCreation_date(rs.getString("creation_date"));
         try {
           pstmt_1 = con
             .prepareStatement("SELECT name FROM xiyou_xiyou_ where id = " + 
             rs.getInt("goods_id"));
           rs_1 = pstmt_1.executeQuery();
           if (rs_1.next())
             log.setGoods_name(Tools.getString_ISO_8859_1_to_gbk(rs_1.getString("name")));
         }
         catch (Exception ex)
         {
           ex.printStackTrace();
         }
         list.add(log);
       }
     } catch (Exception e) {
       e.printStackTrace();
       try {
         rs.close(); } catch (Exception localException1) {
       }try { ps.close(); } catch (Exception localException2) {
       }try { rs_1.close(); } catch (Exception localException3) {
       }try { pstmt_1.close(); } catch (Exception localException4) {
       }try { con.close(); }
       catch (Exception localException5)
       {
       }
     }
     finally
     {
       try
       {
         rs.close(); } catch (Exception localException6) {
       }try { ps.close(); } catch (Exception localException7) {
       }try { rs_1.close(); } catch (Exception localException8) {
       }try { pstmt_1.close(); } catch (Exception localException9) {
       }try { con.close(); } catch (Exception localException10) {  }
     }
     return list;
   }
   public static ArrayList<GoodsLogBean> selectGoodsLogBak(int user_id, int startpage, int pageNUM, String date) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     PreparedStatement pstmt_1 = null;
     ResultSet rs_1 = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select b.*,a.name,a.id from xiyou_user_role as a,xiyou_log_goods_bak as b where b.user_id = a.id and b.user_id=? and to_days(b.creation_date)<=to_days(?) order by b.creation_date desc limit ?,?");
       ps.setInt(1, user_id);
       ps.setString(2, date);
       ps.setInt(3, startpage);
       ps.setInt(4, pageNUM);
       rs = ps.executeQuery();
       while (rs.next()) {
         GoodsLogBean goods = new GoodsLogBean();
         goods.setUser_id(rs.getInt("id"));
         goods.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         goods.setGoods_id(rs.getInt("goods_id"));
         goods.setType(rs.getInt("type"));
         goods.setCount(rs.getInt("count"));
         goods.setCreation_date(rs.getString("creation_date"));
         try {
           pstmt_1 = con
             .prepareStatement("SELECT name FROM xiyou_xiyou_ where id = " + 
             rs.getInt("goods_id"));
           rs_1 = pstmt_1.executeQuery();
           if (rs_1.next())
             goods.setGoods_name(Tools.getString_ISO_8859_1_to_gbk(rs_1.getString("name")));
         }
         catch (Exception ex)
         {
           ex.printStackTrace();
         }
         list.add(goods);
       }
     } catch (Exception e) {
       e.printStackTrace();
       try {
         rs.close(); } catch (Exception localException1) {
       }try { ps.close(); } catch (Exception localException2) {
       }try { rs_1.close(); } catch (Exception localException3) {
       }try { pstmt_1.close(); } catch (Exception localException4) {
       }try { con.close(); }
       catch (Exception localException5)
       {
       }
     }
     finally
     {
       try
       {
         rs.close(); } catch (Exception localException6) {
       }try { ps.close(); } catch (Exception localException7) {
       }try { rs_1.close(); } catch (Exception localException8) {
       }try { pstmt_1.close(); } catch (Exception localException9) {
       }try { con.close(); } catch (Exception localException10) {  }
     }
     return list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.LogDAO
 * JD-Core Version:    0.6.2
 */