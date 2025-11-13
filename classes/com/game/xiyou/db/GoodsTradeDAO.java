 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.GoodsTradeBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class GoodsTradeDAO
 {
   public static final String SELECT_Trade_Mine = "select * from xiyou_goods_trade where sell_roleid=? and state=? ";
   public static final String SELECT_Trade_Withme = "select * from xiyou_goods_trade where buy_roleid=? and state=? ";
   public static final String SELECT_Trade = "select * from xiyou_goods_trade where (sell_roleid=? or buy_roleid=? ) and  (state!=20 and state!=21 and state!=22)    order by id desc";
   public static final String SELECT_Tradehistrory = "select * from xiyou_goods_trade where (sell_roleid=? or buy_roleid=? ) and  ( state=20 or state=21 or state=22)  order by id desc";
   public static final String SELECT_tradeinfo = "select * from xiyou_goods_trade where id=?";
   public static final String INSERT_new_trade = "insert into xiyou_goods_trade (sell_roleid,sell_thing_id,sell_thing_type,sell_thing_name,sell_thing_num,sell_silver,sell_content,buy_roleid,creation_date,update_date)values(?,?,?,?,?,?,?,?,now(),now())";
   public static final String INSERT_trade_log = "insert into xiyou_goods_trade_log (user_id,tradeid,state,creation_date)values(?,?,?,now())";
   public static final String update_trade_state = "update xiyou_goods_trade set state=? ,update_date=now()  where id=?";
   public static final String update_Recvive_trade = "update xiyou_goods_trade set buy_thing_id=?,buy_thing_type=?,buy_thing_name=?,buy_thing_num=?,buy_silver=?, state=? ,update_date=now()  where id=?";
   public static final String select_success_trade = "select * from xiyou_goods_trade where state =2 or state =0 or  state =1 ";
   public static final String INSERT_USER_GOODS_LOG = " insert into xiyou_inn_user_goods_log(user_id,goods_id,count,type,creation_date) values(?,?,?,?,now())";
   public static final String SELECT_INN_USER_GOODS = "select * from xiyou_inn_user_goods where user_id=? and goods_id=?";
   public static final String INSERT_USER_GOODS = "insert into xiyou_inn_user_goods(user_id,goods_id,count) values(?,?,?)";
   public static final String UPDATE_USER_GOODS = "update xiyou_inn_user_goods set count=count+? where user_id=? and goods_id=?";
   public static final String SELECT_SellTrade = "select * from xiyou_goods_trade where sell_roleid=?  order by creation_date desc  ";
   public static final String SELECT_BuyTrade = " select * from xiyou_goods_trade where Buy_roleid=?  order by creation_date desc  ";
 
   public static ArrayList<GoodsTradeBean> getnotfinishedtrade(int userid)
   {
     ArrayList list = null;
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_goods_trade where (sell_roleid=? or buy_roleid=? ) and  (state!=20 and state!=21 and state!=22)    order by id desc");
       ps.setInt(1, userid);
       ps.setInt(2, userid);
       rs = ps.executeQuery();
       while (rs.next()) {
         GoodsTradeBean bean = new GoodsTradeBean();
         bean.setId(rs.getInt("id"));
         bean.setBuy_roleid(String.valueOf(rs.getInt("buy_roleid")));
         bean.setBuy_silver(rs.getInt("buy_silver"));
         bean.setBuy_thing_id(rs.getInt("buy_thing_id"));
         bean.setBuy_thing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("buy_thing_name")));
         bean.setBuy_thing_num(rs.getInt("buy_thing_num"));
         bean.setBuy_thing_type(rs.getInt("buy_thing_type"));
         bean.setState(rs.getInt("state"));
         bean.setSell_roleid(String.valueOf(rs.getInt("sell_roleid")));
         bean.setSell_silver(rs.getInt("sell_silver"));
         bean.setSell_thing_id(rs.getInt("sell_thing_id"));
         bean.setSell_thing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("sell_thing_name")));
         bean.setSell_thing_num(rs.getInt("sell_thing_num"));
         bean.setSell_thing_type(rs.getInt("sell_thing_type"));
 
         bean.setCreation_date(rs.getTimestamp("creation_date"));
         bean.setUpdate_date(rs.getString("update_date"));
 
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
 
   public static ArrayList<GoodsTradeBean> gettradehistory(int userid)
   {
     ArrayList list = null;
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_goods_trade where (sell_roleid=? or buy_roleid=? ) and  ( state=20 or state=21 or state=22)  order by id desc");
       ps.setInt(1, userid);
       ps.setInt(2, userid);
       rs = ps.executeQuery();
       while (rs.next()) {
         GoodsTradeBean bean = new GoodsTradeBean();
         bean.setId(rs.getInt("id"));
         bean.setBuy_roleid(String.valueOf(rs.getInt("buy_roleid")));
         bean.setBuy_silver(rs.getInt("buy_silver"));
         bean.setBuy_thing_id(rs.getInt("buy_thing_id"));
         bean.setBuy_thing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("buy_thing_name")));
         bean.setBuy_thing_num(rs.getInt("buy_thing_num"));
         bean.setBuy_thing_type(rs.getInt("buy_thing_type"));
         bean.setState(rs.getInt("state"));
         bean.setSell_roleid(String.valueOf(rs.getInt("sell_roleid")));
         bean.setSell_silver(rs.getInt("sell_silver"));
         bean.setSell_thing_id(rs.getInt("sell_thing_id"));
         bean.setSell_thing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("sell_thing_name")));
         bean.setSell_thing_num(rs.getInt("sell_thing_num"));
         bean.setSell_thing_type(rs.getInt("sell_thing_type"));
 
         bean.setCreation_date(rs.getTimestamp("creation_date"));
         bean.setUpdate_date(rs.getString("update_date"));
 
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
 
   public static GoodsTradeBean gettradeinfo(int tradeid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     GoodsTradeBean bean = new GoodsTradeBean();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_goods_trade where id=?");
       ps.setInt(1, tradeid);
       rs = ps.executeQuery();
       while (rs.next())
       {
         bean.setId(rs.getInt("id"));
         bean.setBuy_roleid(String.valueOf(rs.getInt("buy_roleid")));
         bean.setBuy_silver(rs.getInt("buy_silver"));
         bean.setBuy_thing_id(rs.getInt("buy_thing_id"));
         bean.setBuy_thing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("buy_thing_name")));
         bean.setBuy_thing_num(rs.getInt("buy_thing_num"));
         bean.setBuy_thing_type(rs.getInt("buy_thing_type"));
         bean.setState(rs.getInt("state"));
         bean.setSell_roleid(String.valueOf(rs.getInt("sell_roleid")));
         bean.setSell_silver(rs.getInt("sell_silver"));
         bean.setSell_thing_id(rs.getInt("sell_thing_id"));
         bean.setSell_thing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("sell_thing_name")));
         bean.setSell_thing_num(rs.getInt("sell_thing_num"));
         bean.setSell_thing_type(rs.getInt("sell_thing_type"));
         bean.setSell_content(Tools.getString_ISO_8859_1_to_gbk(rs.getString("sell_content")));
 
         bean.setCreation_date(rs.getTimestamp("creation_date"));
         bean.setUpdate_date(rs.getString("update_date"));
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
     return bean;
   }
 
   public static int send_trade(int userid, int thingid, int thingtype, String thingname, int thingnum, int silver, String content, int buyroleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_goods_trade (sell_roleid,sell_thing_id,sell_thing_type,sell_thing_name,sell_thing_num,sell_silver,sell_content,buy_roleid,creation_date,update_date)values(?,?,?,?,?,?,?,?,now(),now())");
       pstmt.setInt(1, userid);
       pstmt.setInt(2, thingid);
       pstmt.setInt(3, thingtype);
       pstmt.setString(4, Tools.getString_gbk_to_iso(thingname));
       pstmt.setInt(5, thingnum);
       pstmt.setInt(6, silver);
       pstmt.setString(7, Tools.getString_gbk_to_iso(content));
       pstmt.setInt(8, buyroleid);
 
       pstmt.executeUpdate();
 
       pstmt = con.prepareStatement("select LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next())
         id = rs.getInt(1);
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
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
     return id;
   }
 
   public static int insert_trade_log(int userid, int tradeid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_goods_trade_log (user_id,tradeid,state,creation_date)values(?,?,?,now())");
       pstmt.setInt(1, userid);
       pstmt.setInt(2, tradeid);
       pstmt.setInt(3, state);
       pstmt.executeUpdate();
     } catch (Exception e) {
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
 
   public static int update_trade_state(int tradeid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_goods_trade set state=? ,update_date=now()  where id=?");
       pstmt.setInt(1, state);
       pstmt.setInt(2, tradeid);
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
 
   public static int update_Recvive_trade(int tradeid, int state, int thingid, int thingtype, String thingname, int thingnum, int silver)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_goods_trade set buy_thing_id=?,buy_thing_type=?,buy_thing_name=?,buy_thing_num=?,buy_silver=?, state=? ,update_date=now()  where id=?");
       pstmt.setInt(1, thingid);
       pstmt.setInt(2, thingtype);
       pstmt.setString(3, Tools.getString_gbk_to_iso(thingname));
       pstmt.setInt(4, thingnum);
       pstmt.setInt(5, silver);
       pstmt.setInt(6, state);
       pstmt.setInt(7, tradeid);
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
 
   public static ArrayList<GoodsTradeBean> get_success_trade()
   {
     ArrayList list = null;
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_goods_trade where state =2 or state =0 or  state =1 ");
       rs = ps.executeQuery();
       while (rs.next()) {
         GoodsTradeBean bean = new GoodsTradeBean();
         bean.setId(rs.getInt("id"));
         bean.setBuy_roleid(String.valueOf(rs.getInt("buy_roleid")));
         bean.setBuy_silver(rs.getInt("buy_silver"));
         bean.setBuy_thing_id(rs.getInt("buy_thing_id"));
         bean.setBuy_thing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("buy_thing_name")));
         bean.setBuy_thing_num(rs.getInt("buy_thing_num"));
         bean.setBuy_thing_type(rs.getInt("buy_thing_type"));
         bean.setState(rs.getInt("state"));
         bean.setSell_roleid(String.valueOf(rs.getInt("sell_roleid")));
         bean.setSell_silver(rs.getInt("sell_silver"));
         bean.setSell_thing_id(rs.getInt("sell_thing_id"));
         bean.setSell_thing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("sell_thing_name")));
         bean.setSell_thing_num(rs.getInt("sell_thing_num"));
         bean.setSell_thing_type(rs.getInt("sell_thing_type"));
 
         bean.setCreation_date(rs.getTimestamp("creation_date"));
         bean.setUpdate_date(rs.getString("update_date"));
 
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
 
   public static int updateInnUserGoods(int user_id, int goodsid, int count, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" insert into xiyou_inn_user_goods_log(user_id,goods_id,count,type,creation_date) values(?,?,?,?,now())");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, goodsid);
       pstmt.setInt(3, count);
       pstmt.setInt(4, type);
       pstmt.executeUpdate();
       pstmt = con.prepareStatement("select * from xiyou_inn_user_goods where user_id=? and goods_id=?");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, goodsid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         pstmt = con.prepareStatement("update xiyou_inn_user_goods set count=count+? where user_id=? and goods_id=?");
         if (type == 1) {
           pstmt.setInt(1, count);
         }
 
         pstmt.setInt(2, user_id);
         pstmt.setInt(3, goodsid);
         pstmt.executeUpdate();
       }
       else
       {
         pstmt = con.prepareStatement("insert into xiyou_inn_user_goods(user_id,goods_id,count) values(?,?,?)");
         pstmt.setInt(1, user_id);
         pstmt.setInt(2, goodsid);
         pstmt.setInt(3, count);
         pstmt.executeUpdate();
       }
     } catch (Exception e) {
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
     return 1;
   }
 
   public static ArrayList<GoodsTradeBean> get_trade(int userid, int type)
   {
     ArrayList list = null;
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 1) {
         ps = con.prepareStatement("select * from xiyou_goods_trade where sell_roleid=?  order by creation_date desc  ");
       }
       if (type == 2) {
         ps = con.prepareStatement(" select * from xiyou_goods_trade where Buy_roleid=?  order by creation_date desc  ");
       }
       ps.setInt(1, userid);
       rs = ps.executeQuery();
       while (rs.next()) {
         GoodsTradeBean bean = new GoodsTradeBean();
         bean.setId(rs.getInt("id"));
         bean.setBuy_roleid(String.valueOf(rs.getInt("buy_roleid")));
         bean.setBuy_silver(rs.getInt("buy_silver"));
         bean.setBuy_thing_id(rs.getInt("buy_thing_id"));
         bean.setBuy_thing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("buy_thing_name")));
         bean.setBuy_thing_num(rs.getInt("buy_thing_num"));
         bean.setBuy_thing_type(rs.getInt("buy_thing_type"));
         bean.setState(rs.getInt("state"));
         bean.setSell_roleid(String.valueOf(rs.getInt("sell_roleid")));
         bean.setSell_silver(rs.getInt("sell_silver"));
         bean.setSell_thing_id(rs.getInt("sell_thing_id"));
         bean.setSell_thing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("sell_thing_name")));
         bean.setSell_thing_num(rs.getInt("sell_thing_num"));
         bean.setSell_thing_type(rs.getInt("sell_thing_type"));
 
         bean.setCreation_date(rs.getTimestamp("creation_date"));
         bean.setUpdate_date(rs.getString("update_date"));
 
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.GoodsTradeDAO
 * JD-Core Version:    0.6.2
 */