 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.VIPUserPrizeState;
 import com.game.xiyou.bean.VipRoleGetCortege;
 import com.game.xiyou.bean.VipRoleGetPrize;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class VipDAO
 {
   public static void updateVipRoleAddGold(int roleid, int gold)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       try
       {
         pstmt = con.prepareStatement("insert into `xiyou_vip_role_gold` values(?,0,now(),now())");
         pstmt.setInt(1, roleid);
         pstmt.executeUpdate();
         pstmt.close();
         PermanentCache.getInstance().terminateCacheObject("getVipCount|");
       }
       catch (Exception localException1)
       {
       }
       pstmt = con.prepareStatement("update xiyou_vip_role_gold set gold=gold+?,update_time=now() where roleid=? ");
       pstmt.setInt(1, gold);
       pstmt.setInt(2, roleid);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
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
         pstmt.close();
       } catch (Exception localException4) {
       }
       try {
         con.close();
       }
       catch (Exception localException5)
       {
       }
     }
   }
 
   public static boolean addVipLevelLog(int user_id, int oldlvl, int newlvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     boolean re = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       try
       {
         pstmt = con.prepareStatement("insert into `xiyou_vip_role_level`(roleid,level) values(?,0)");
         pstmt.setInt(1, user_id);
         pstmt.executeUpdate();
         pstmt.close();
       }
       catch (Exception localException1) {
       }
       if (newlvl > oldlvl) {
         String sql = "update xiyou_vip_role_level set ";
         String str = "";
         for (int i = 0; i < newlvl - oldlvl; i++) {
           int lvl = oldlvl + i + 1;
           if (i == 0)
             str = str + " level" + lvl + "_date = now()";
           else {
             str = str + "," + " level" + lvl + "_date = now()";
           }
         }
         str = str + ",level = ? ";
         sql = sql + str + " where roleid=?";
         pstmt = con.prepareStatement(sql);
         pstmt.setInt(1, newlvl);
         pstmt.setInt(2, user_id);
         int id = pstmt.executeUpdate();
         if (id > 0) {
           re = true;
         }
       }
       FluctuantCache.getInstance().terminateCacheObject("getUserVIPLevel|" + user_id);
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException4) {
       }
       try {
         con.close();
       } catch (Exception localException5) {
       }
     }
     return re;
   }
 
   public static void addVipRoleAddHpBag(int user_id, int day)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       try
       {
         pstmt = con.prepareStatement("insert into `xiyou_vip_role_addhp_bag`(roleid,create_date) values(?,now())");
         pstmt.setInt(1, user_id);
         pstmt.executeUpdate();
         pstmt.close();
       }
       catch (Exception localException1)
       {
       }
       pstmt = con.prepareStatement(" update xiyou_vip_role_addhp_bag set use_bag_day = use_bag_day + ? where roleid=?");
       pstmt.setInt(1, day);
       pstmt.setInt(2, user_id);
       pstmt.executeUpdate();
       FluctuantCache.getInstance().terminateCacheObject("getUserHpBag|" + user_id);
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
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
         pstmt.close();
       } catch (Exception localException4) {
       }
       try {
         con.close();
       }
       catch (Exception localException5)
       {
       }
     }
   }
 
   public static void insertVipUplvlprize(int user_id, int viplvl, int[][] goods)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     if (goods.length > 0)
       try {
         con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
         String sql = "insert into `xiyou_role_has_vip_prize`(roleid,viplvl";
         String a = "";
         String b = "";
         for (int i = 0; i < goods.length; i++) {
           int[] gid = goods[i];
           a = a + ",gid" + gid[0];
           b = b + ",?";
         }
         sql = sql + a + ",create_date) values(?,?" + b + ",now())";
 
         pstmt = con.prepareStatement(sql);
         pstmt.setInt(1, user_id);
         pstmt.setInt(2, viplvl);
         for (int i = 0; i < goods.length; i++) {
           pstmt.setInt(i + 3, goods[i][1]);
         }
         pstmt.executeUpdate();
         FluctuantCache.getInstance().terminateCacheObject("getUserCanGetVipPrize|" + user_id + "|" + viplvl);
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
           con.close();
         }
         catch (Exception localException4)
         {
         }
       }
   }
 
   public static void updateVipRoleAddHpBagInfo(int user_id, int day)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" update xiyou_vip_role_addhp_bag set use_bag_day = ?,create_date=now() where roleid=?");
       pstmt.setInt(1, day);
       pstmt.setInt(2, user_id);
       pstmt.executeUpdate();
       FluctuantCache.getInstance().terminateCacheObject("getUserHpBag|" + user_id);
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
 
   public static VipRoleInfo getUserVIPLevel(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     VipRoleInfo vip = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from `xiyou_vip_role_level`  where roleid=? ");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         vip = new VipRoleInfo();
         vip.setLevel(rs.getInt("level"));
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
     return vip;
   }
 
   public static VipRoleInfo getUserHpBag(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     VipRoleInfo vip = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" select * from `xiyou_vip_role_addhp_bag`  where roleid=? ");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         vip = new VipRoleInfo();
         vip.setAddhp_day(rs.getInt("use_bag_day"));
         vip.setCreate_addhp_date(rs.getTimestamp("create_date"));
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
     return vip;
   }
 
   public static int[] getVipCount()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int[] count = new int[1];
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" select count(roleid) from `xiyou_vip_role_gold` ");
       rs = pstmt.executeQuery();
       if (rs.next())
         count[0] = rs.getInt(1);
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return null;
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
     return count;
   }
 
   public static int getMaxVIPLevel()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int lvl = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" select * from `xiyou_vip_role_level`  order by level desc");
       rs = pstmt.executeQuery();
       if (rs.next())
         lvl = rs.getInt("level");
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
     return lvl;
   }
 
   public static int getUserVIPGold(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int gold = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" select * from `xiyou_vip_role_gold`  where roleid=? ");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         gold = rs.getInt("gold");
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
     return gold;
   }
 
   public static boolean insertOrUpdateUserVipPrize(int roleid, int lvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       try
       {
         pstmt = con.prepareStatement("insert into `xiyou_vip_role_get_prize`(roleid,create_date) values(?,now())");
         pstmt.setInt(1, roleid);
         pstmt.executeUpdate();
         pstmt.close();
       }
       catch (Exception localException1) {
       }
       String sql = "update xiyou_vip_role_get_prize set level" + lvl + "=1 where roleid=?";
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, roleid);
       pstmt.executeUpdate();
       FluctuantCache.getInstance().terminateCacheObject("getUserVIPPrizeState|" + roleid);
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException4) {
       }
       try {
         con.close();
       } catch (Exception localException5) {
       }
     }
     return true;
   }
 
   public static VIPUserPrizeState getUserVIPPrizeState(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     VIPUserPrizeState prize = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" select * from `xiyou_vip_role_get_prize`  where roleid=? ");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         prize = new VIPUserPrizeState();
         prize.setRoleid(rs.getInt("roleid"));
         prize.setLvl0(rs.getInt("level0"));
         prize.setLvl1(rs.getInt("level1"));
         prize.setLvl2(rs.getInt("level2"));
         prize.setLvl3(rs.getInt("level3"));
         prize.setLvl4(rs.getInt("level4"));
         prize.setLvl5(rs.getInt("level5"));
         prize.setLvl6(rs.getInt("level6"));
         prize.setLvl7(rs.getInt("level7"));
         prize.setLvl8(rs.getInt("level8"));
         prize.setLvl9(rs.getInt("level9"));
         prize.setLvl10(rs.getInt("level10"));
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
     return prize;
   }
 
   public static boolean updateOrInsertVipRoleGetCortege(int roleid, int cortegeid, int sort, int choose, int choose_openlvl, int viplvl, boolean insert)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     boolean ff = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (insert) {
         try {
           pstmt = con.prepareStatement("insert into `xiyou_vip_role_get_cortege` values(?,?,0,?,0,?,?,now(),now())");
           pstmt.setInt(1, roleid);
           pstmt.setInt(2, viplvl);
           pstmt.setInt(3, sort);
           pstmt.setInt(4, choose);
           pstmt.setInt(5, choose_openlvl);
           pstmt.executeUpdate();
           ff = true;
         } catch (Exception e) {
           ff = false;
         }
       }
       if (cortegeid > 0) {
         pstmt = con.prepareStatement("update xiyou_vip_role_get_cortege set cortegeid=?,update_time=now(),state=1 where roleid=? and viplvl = ?");
         pstmt.setInt(1, cortegeid);
         pstmt.setInt(2, roleid);
         pstmt.setInt(3, viplvl);
         pstmt.executeUpdate();
         FluctuantCache.getInstance().terminateCacheObject("getUserVIPGetCortege|" + roleid);
         FluctuantCache.getInstance().terminateCacheObject("getUserVIPGetCortege|" + roleid + "|" + viplvl);
       }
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
       } catch (Exception localException4) {
       }
     }
     return ff;
   }
 
   public static VipRoleGetCortege getUserVIPGetCortege(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     VipRoleGetCortege bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" select * from `xiyou_vip_role_get_cortege`  where roleid=? ");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new VipRoleGetCortege();
         bean.setChoose(rs.getInt("choose"));
         bean.setViplvl(rs.getInt("viplvl"));
         bean.setChoose_openlvl(rs.getInt("choose_openlvl"));
         bean.setCortegeid(rs.getInt("cortegeid"));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setSort(rs.getInt("sort"));
         bean.setState(rs.getInt("state"));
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
     return bean;
   }
 
   public static VipRoleGetCortege getUserVIPGetCortege(int user_id, int viplvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     VipRoleGetCortege bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" select * from `xiyou_vip_role_get_cortege`  where roleid=? and viplvl=?");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, viplvl);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new VipRoleGetCortege();
         bean.setChoose(rs.getInt("choose"));
         bean.setViplvl(rs.getInt("viplvl"));
         bean.setChoose_openlvl(rs.getInt("choose_openlvl"));
         bean.setCortegeid(rs.getInt("cortegeid"));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setSort(rs.getInt("sort"));
         bean.setState(rs.getInt("state"));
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
     return bean;
   }
 
   public static VipRoleGetCortege getUserVIPGetCortege(int user_id, int choose, int openlvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     VipRoleGetCortege bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" select * from `xiyou_vip_role_get_cortege`  where roleid=? and choose=? and choose_openlvl>=? and cortegeid =0 order by viplvl");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, choose);
       pstmt.setInt(3, openlvl);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new VipRoleGetCortege();
         bean.setChoose(rs.getInt("choose"));
         bean.setViplvl(rs.getInt("viplvl"));
         bean.setChoose_openlvl(rs.getInt("choose_openlvl"));
         bean.setCortegeid(rs.getInt("cortegeid"));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setSort(rs.getInt("sort"));
         bean.setState(rs.getInt("state"));
         FluctuantCache.getInstance().terminateCacheObject("getUserVIPGetCortege|" + user_id + "|" + choose + "|" + openlvl);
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
     return bean;
   }
 
   public static VipRoleGetCortege getUserVIPGetCortege(int user_id, int choose, int openlvl, int viplvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     VipRoleGetCortege bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" select * from `xiyou_vip_role_get_cortege`  where roleid=? and choose=? and choose_openlvl>=? and cortegeid =0 and viplvl=?");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, choose);
       pstmt.setInt(3, openlvl);
       pstmt.setInt(4, viplvl);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new VipRoleGetCortege();
         bean.setChoose(rs.getInt("choose"));
         bean.setViplvl(rs.getInt("viplvl"));
         bean.setChoose_openlvl(rs.getInt("choose_openlvl"));
         bean.setCortegeid(rs.getInt("cortegeid"));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setSort(rs.getInt("sort"));
         bean.setState(rs.getInt("state"));
         FluctuantCache.getInstance().terminateCacheObject("getUserVIPGetCortege|" + user_id + "|" + choose + "|" + openlvl);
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
     return bean;
   }
 
   public static ArrayList<Integer> getAllPayGoldVIPUser()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" select * from `xiyou_vip_role_gold`  where gold > 0");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         int id = rs.getInt("roleid");
         if (id > 0)
           list.add(Integer.valueOf(id));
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
 
   public static VipRoleGetPrize getUserCanGetVipPrize(int roleid, int viplvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     VipRoleGetPrize prize = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" select * from `xiyou_role_has_vip_prize`  where roleid=? and viplvl = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, viplvl);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         prize = new VipRoleGetPrize();
         prize.setRoleid(rs.getInt("roleid"));
         prize.setViplvl(rs.getInt("viplvl"));
         prize.setGid412(rs.getInt("gid412"));
         prize.setGid413(rs.getInt("gid413"));
         prize.setGid414(rs.getInt("gid414"));
         prize.setGid415(rs.getInt("gid415"));
         prize.setGid416(rs.getInt("gid416"));
         prize.setGid418(rs.getInt("gid418"));
         prize.setGid419(rs.getInt("gid419"));
         prize.setGid420(rs.getInt("gid420"));
         prize.setGid257(rs.getInt("gid257"));
         prize.setGid387(rs.getInt("gid387"));
         prize.setGid459(rs.getInt("gid459"));
         prize.setGid460(rs.getInt("gid460"));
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
     return prize;
   }
 
   public static boolean updateVipUplvlprizeCount(int user_id, int viplvl, int gid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "update `xiyou_role_has_vip_prize` set gid" + gid + "=0 where roleid=? and viplvl = ?";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, viplvl);
       pstmt.executeUpdate();
 
       FluctuantCache.getInstance().terminateCacheObject("getUserCanGetVipPrize|" + user_id + "|" + viplvl);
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
       }
       catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean check_maxviplvl_update_for4()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     VipRoleInfo vip = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from `xiyou_vip_create_day`  where to_days(now()) - to_days(creation_date) >=4 and  to_days(now()) - to_days(creation_date) <10 and state=0 ");
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return false;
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
 
   public static boolean check_maxviplvl_update_for5()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from `xiyou_vip_create_day`  where to_days(now()) - to_days(creation_date) >=10  and state=1 ");
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return false;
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
 
   public static boolean updateVipCreateDayState()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "update xiyou_vip_create_day set state=state+1";
 
       pstmt = con.prepareStatement(sql);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return false;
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
     return true;
   }
 
   public static int getUserCanGetVipRename(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_vip_role_get_rename` where roleid = ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         re = 1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return 1;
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
     return re;
   }
 
   public static int insertUserGetVipRename(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "insert into xiyou_vip_role_get_rename values(?,now())";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, roleid);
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
       } catch (Exception localException4) {
       }
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.VipDAO
 * JD-Core Version:    0.6.2
 */