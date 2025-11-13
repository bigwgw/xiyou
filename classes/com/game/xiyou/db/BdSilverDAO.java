 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.logic.BdSilverLogic;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 
 public class BdSilverDAO
 {
   private static final String DESCREATE_BINDING_SILVER = "update xiyou_user_role set bd_silver = bd_silver - ? where id =?";
   private static final String INCREATE_BINDING_SILVER = "update xiyou_user_role set bd_silver = bd_silver +? where id = ?";
   private static final String INSERT_BD_MONEY_LOGS = "insert into xiyou_log_bd_money(user_id,money,type,goods_id,count,surplus_money,creation_date)values(?,?,?,?,?,?,now())";
   private static final String INSERT_USER_BINDING_GOODS = "insert into xiyou_user_goods(user_id,typeid,goodsid,bd_num,state,num)values(?,?,?,?,1,0)";
   public static String INCREATE_USER_BD_GOODS = "update xiyou_user_goods set bd_num = bd_num+? where user_id = ? and goodsid = ?";
   public static String DELETE_USER_BD_GOODS = "delete from xiyou_user_goods where user_id = ? and goodsid = ? and (bd_num+num)<=?";
   private static final String UPDATE_USER_GOODS_NUM_J = "update xiyou_user_goods set bd_num = bd_num-? where user_id = ? and goodsid = ? and  bd_num>=?";
 
   public static boolean increateRoleBindingSilver(int userid, int money)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set bd_silver = bd_silver +? where id = ?");
       pstmt.setInt(1, money);
       pstmt.setInt(2, userid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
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
     return true;
   }
 
   public static boolean descreateRoleBinDingSilver(int userid, int money)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set bd_silver = bd_silver - ? where id =?");
       pstmt.setInt(1, money);
       pstmt.setInt(2, userid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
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
     return true;
   }
 
   public static int getUserBinDingMoney(int rid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int money = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(RoleDAO.SELECT_USER_ROLE_BY_ID);
       pstmt.setInt(1, rid);
       rs = pstmt.executeQuery();
       if (rs.next())
         money = rs.getInt("bd_silver");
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
       } catch (Exception localException6) {
       }
     }
     return money;
   }
 
   public static boolean saveLog_BdSilver(int rid, int money, int type, int gid, int count, int surplus_money)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_log_bd_money(user_id,money,type,goods_id,count,surplus_money,creation_date)values(?,?,?,?,?,?,now())");
       pstmt.setInt(1, rid);
       pstmt.setInt(2, money);
       pstmt.setInt(3, type);
       pstmt.setInt(4, gid);
       pstmt.setInt(5, count);
       pstmt.setInt(6, surplus_money);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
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
     return true;
   }
 
   public static void updateGoodsToBinDing(int type, int goodsid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == BdSilverLogic.BD_GOODS)
         pstmt = con
           .prepareStatement("update xiyou_user_goods set is_bd = 1 where goodsid =?");
       else if (type == BdSilverLogic.BD_STONE)
         pstmt = con
           .prepareStatement("update xiyou_stone set is_bd = 1 where id =?");
       else if (type == BdSilverLogic.BD_ARMING)
         pstmt = con
           .prepareStatement("update xiyou_arming set is_bd = 1 where id =?");
       else if (type == BdSilverLogic.BD_CORTEGE) {
         pstmt = con
           .prepareStatement("update xiyou_player_cortege set is_bd = 1 where id =?");
       }
       pstmt.setInt(1, goodsid);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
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
 
   public static boolean insertUserBinDingGoods(int user_id, int type, int goodsid, int num)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_user_goods(user_id,typeid,goodsid,bd_num,state,num)values(?,?,?,?,1,0)");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, type);
       pstmt.setInt(3, goodsid);
       pstmt.setInt(4, num);
       pstmt.executeUpdate();
     } catch (Exception e) {
       return false;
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
     return true;
   }
 
   public static boolean updateUserBinDingGoods(int user_id, int goodsid, int num, String sql)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, num);
       pstmt.setInt(2, user_id);
       pstmt.setInt(3, goodsid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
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
     return true;
   }
 
   public static boolean deleteUserBinDingGoods(int role_id, int goodsid, int count)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_USER_BD_GOODS);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, goodsid);
       pstmt.setInt(3, count);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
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
     return true;
   }
 
   public static boolean updateUserGoodsJ(int user_id, int goodsid, int num)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_goods set bd_num = bd_num-? where user_id = ? and goodsid = ? and  bd_num>=?");
       pstmt.setInt(1, num);
       pstmt.setInt(2, user_id);
       pstmt.setInt(3, goodsid);
       pstmt.setInt(4, num);
       int r = pstmt.executeUpdate();
 
       if (r == 0)
         return false;
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return false;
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
     catch (Exception localException8) {
     }
     return true;
   }
 
   public static void updateUserBySwitch(int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set bs_switch =? where id =?");
       pstmt.setInt(1, type);
       pstmt.setInt(2, roleid);
       r = pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       int r;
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.BdSilverDAO
 * JD-Core Version:    0.6.2
 */