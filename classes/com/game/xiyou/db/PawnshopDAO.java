 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.PawnBean;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.PawnshopLogic;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class PawnshopDAO
 {
   public static final String SELECT_PAWN_LIST = "select role_id,thing_type,thing_id,gold,thing_name,state,buy_roleid,creation_date from xiyou_user_pawn where state=1 order by creation_date desc";
   public static final String SELECT_PAWN_BY_ROLEID = "select role_id,thing_type,thing_id,gold,thing_name,state,buy_roleid,creation_date from xiyou_user_pawn where role_id=? order by creation_date desc";
   public static final String INSERT_PAWN = "insert into xiyou_user_pawn (role_id,state,creation_date)values(?,0,now());";
   public static final String UPDATE_PAWN_CLEAR_THING = "update xiyou_user_pawn set thing_id=0,thing_type=0,thing_name='' where role_id=? ";
   public static final String UPDATE_PAWN_STATE = "update xiyou_user_pawn set state=? where role_id=? ";
   public static final String UPDATE_PAWN_JISHOU = "update xiyou_user_pawn set gold=? ,state=1 ,creation_date=now() where role_id=? ";
   public static final String UPDATE_PAWN_THING = "update xiyou_user_pawn set thing_type=?,thing_id=?,thing_name=? where role_id=? ";
   public static final String INSERT_PAWN_BARGAIN = "insert into xiyou_user_pawn_bargain (sell_user_id,buy_user_id,thing_type,thing_id,thing_name,gold,state,creation_date)values(?,?,?,?,?,?,0,now())";
   public static final String DELETE_PAWN = "delete from xiyou_user_pawn where state=1 and role_id=?";
   public static final String DELETE_PAWN_B = "delete from xiyou_user_pawn where state=2 and role_id=?";
   public static final String SELECT_PAWN_TIMEOUT = "select role_id from xiyou_user_pawn where state=1 and UNIX_TIMESTAMP(creation_date)+86400<UNIX_TIMESTAMP()";
   public static final String UPDATE_PAWN_BARGAIN_STATE = "update xiyou_user_pawn_bargain set state=? where sell_user_id=? and buy_user_id=? and thing_id=? and state=0";
   public static final String SELECT_PAWN_AUTO_BARGAIN = "select sell_user_id,buy_user_id from xiyou_user_pawn_bargain where state=0 and UNIX_TIMESTAMP(creation_date)+600<UNIX_TIMESTAMP()";
   public static final String UPDATE_PAWN_BUY_USER = "update xiyou_user_pawn set buy_roleid=? where role_id=? and state=0";
   public static final String UPDATE_CLEAR_PAWN_BUY_USER = "update xiyou_user_pawn set buy_roleid=0 where role_id=? and state=0";
   public static final String SELECT_HAS_PAY_1000G = "SELECT sum(money) as s FROM xiyou_pay where userid=? and state=1 and paytype<>2 ";
   public static final String SELECT_PAWN_BARGAIN_BY_ROLEID = "select * from xiyou_user_pawn_bargain where sell_user_id= ? or buy_user_id = ? order by creation_date desc";
 
   public static boolean check_User_Has_Pay_1000g(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT sum(money) as s FROM xiyou_pay where userid=? and state=1 and paytype<>2 ");
       pstmt.setInt(1, role_id);
 
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         int s = rs.getInt("s");
 
         if (s >= 1000)
         {
           return true;
         }
 
         return false;
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return false;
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
     catch (Exception localException15)
     {
     }
     return false;
   }
 
   public static ArrayList<PawnBean> getPawnList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select role_id,thing_type,thing_id,gold,thing_name,state,buy_roleid,creation_date from xiyou_user_pawn where state=1 order by creation_date desc");
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         PawnBean pawnB = new PawnBean();
 
         pawnB.setRole_id(rs.getInt("role_id"));
         pawnB.setThing_type(rs.getInt("thing_type"));
         pawnB.setThing_id(rs.getInt("thing_id"));
         pawnB.setGold(rs.getInt("gold"));
         pawnB.setThing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("thing_name")));
         pawnB.setState(rs.getInt("state"));
         pawnB.setBuy_roleid(rs.getInt("buy_roleid"));
         pawnB.setCreation_date(rs.getTimestamp("creation_date"));
 
         list.add(pawnB);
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
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static PawnBean getPawnBy_RoleID(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select role_id,thing_type,thing_id,gold,thing_name,state,buy_roleid,creation_date from xiyou_user_pawn where role_id=? order by creation_date desc");
       pstmt.setInt(1, role_id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         PawnBean pawnB = new PawnBean();
 
         pawnB.setRole_id(rs.getInt("role_id"));
         pawnB.setThing_type(rs.getInt("thing_type"));
         pawnB.setThing_id(rs.getInt("thing_id"));
         pawnB.setGold(rs.getInt("gold"));
         pawnB.setThing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("thing_name")));
         pawnB.setState(rs.getInt("state"));
         pawnB.setBuy_roleid(rs.getInt("buy_roleid"));
         pawnB.setCreation_date(rs.getTimestamp("creation_date"));
 
         return pawnB;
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
 
   public static int creatNewPawn(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_user_pawn (role_id,state,creation_date)values(?,0,now());");
       pstmt.setInt(1, role_id);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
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
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int delPawnThings(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_pawn set thing_id=0,thing_type=0,thing_name='' where role_id=? ");
 
       pstmt.setInt(1, role_id);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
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
       }
       catch (Exception localException6) {
       }
     }
     return 1;
   }
 
   public static int addNewPawnThing(int role_id, int thing_type, int thing_id, String name)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_pawn set thing_type=?,thing_id=?,thing_name=? where role_id=? ");
 
       pstmt.setInt(1, thing_type);
       pstmt.setInt(2, thing_id);
       pstmt.setString(3, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(4, role_id);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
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
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int updatePawnState(int role_id, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_user_pawn set state=? where role_id=? ");
 
       pstmt.setInt(1, state);
       pstmt.setInt(2, role_id);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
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
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int insert_pawn_bargain(int buy_user_id, PawnBean pawnBean)
   {
     if (pawnBean == null) return -9;
 
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_user_pawn_bargain (sell_user_id,buy_user_id,thing_type,thing_id,thing_name,gold,state,creation_date)values(?,?,?,?,?,?,0,now())");
 
       pstmt.setInt(1, pawnBean.getRole_id());
       pstmt.setInt(2, buy_user_id);
       pstmt.setInt(3, pawnBean.getThing_type());
       pstmt.setInt(4, pawnBean.getThing_id());
       pstmt.setString(5, Tools.getString_gbk_to_iso(pawnBean.getThing_name()));
       pstmt.setInt(6, pawnBean.getGold());
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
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
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int do_jishou(int role_id, int gold)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_user_pawn set gold=? ,state=1 ,creation_date=now() where role_id=? ");
 
       pstmt.setInt(1, gold);
       pstmt.setInt(2, role_id);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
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
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int do_pawn_cancel(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("delete from xiyou_user_pawn where state=1 and role_id=?");
 
       pstmt.setInt(1, role_id);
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
       } catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int do_pawn_B_cancel(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("delete from xiyou_user_pawn where state=2 and role_id=?");
 
       pstmt.setInt(1, role_id);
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
       } catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static void check_pawn_timeout()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select role_id from xiyou_user_pawn where state=1 and UNIX_TIMESTAMP(creation_date)+86400<UNIX_TIMESTAMP()");
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         int pawn_id = rs.getInt("role_id");
 
         PawnshopLogic.pawn_do_cancel(pawn_id);
 
         ChatLogic.addPrivateChat(1000, "系统", pawn_id, "", "您寄售的商品由于24小时内没有人购买,已被自动撤销.");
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
 
   public static void auto_finish_bargain()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select sell_user_id,buy_user_id from xiyou_user_pawn_bargain where state=0 and UNIX_TIMESTAMP(creation_date)+600<UNIX_TIMESTAMP()");
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         int pawn_id = rs.getInt("sell_user_id");
         int buy_id = rs.getInt("buy_user_id");
 
         PawnshopLogic.finish_pawn_bargain(pawn_id, buy_id);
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
 
   public static int update_pawn_bargain_state(int buy_id, int sell_id, int thing_id, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_user_pawn_bargain set state=? where sell_user_id=? and buy_user_id=? and thing_id=? and state=0");
 
       pstmt.setInt(1, state);
       pstmt.setInt(2, sell_id);
       pstmt.setInt(3, buy_id);
       pstmt.setInt(4, thing_id);
 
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
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int set_pawn_buy_user(int pawn_id, int buy_user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_user_pawn set buy_roleid=? where role_id=? and state=0");
 
       pstmt.setInt(1, buy_user_id);
       pstmt.setInt(2, pawn_id);
 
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
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int del_Buy_user(int pawn_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_user_pawn set buy_roleid=0 where role_id=? and state=0");
 
       pstmt.setInt(1, pawn_id);
 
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
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static ArrayList getPawnBargainBy_RoleID(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from xiyou_user_pawn_bargain where sell_user_id= ? or buy_user_id = ? order by creation_date desc");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, role_id);
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         ArrayList tmplist = new ArrayList();
 
         tmplist.add(Integer.valueOf(rs.getInt("sell_user_id")));
         tmplist.add(Integer.valueOf(rs.getInt("buy_user_id")));
         tmplist.add(Integer.valueOf(rs.getInt("thing_id")));
         tmplist.add(Tools.getString_ISO_8859_1_to_gbk(rs.getString("thing_name")));
         tmplist.add(Integer.valueOf(rs.getInt("gold")));
         tmplist.add(rs.getString("creation_date"));
         list.add(tmplist);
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
       catch (Exception localException6) {
       }
     }
     return list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.PawnshopDAO
 * JD-Core Version:    0.6.2
 */