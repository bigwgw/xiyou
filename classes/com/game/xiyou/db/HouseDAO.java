 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.HouseBean;
 import com.game.xiyou.bean.MyArming;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.MyHouseBean;
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.SiteHouse;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HouseLogic;
 import com.game.xiyou.logic.InnLogic;
 import com.game.xiyou.logic.ReligionLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SchoolLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class HouseDAO
 {
   public static String SELECT_HOUSE_INFO = "select * from `xiyou_house` where id = ?";
   public static String SELECT_MY_HOUSE = "select a.*,b.* from xiyou_role_house as a,xiyou_house as b where a.id = ? and a.house_id = b.id";
   public static String SELECT_SITE_HOUSE = "select a.*,b.* from xiyou_site_house as a,xiyou_house as b where a.site_id = ? and a.house_id = b.id";
   public static String SELECT_SITE_HOUSE_INFO = "select a.*,b.* from xiyou_site_house as a,xiyou_house as b where a.site_id = ? and a.house_id = ? and a.house_id = b.id";
   public static String INCREATE_SITE_HOUSE_SALE = "update xiyou_site_house set sale = sale + ? where site_id = ? and house_id = ?";
 
   private static String SELECT_USER_HOUSE_GOODS_LIST = "select a.*,b.* from xiyou_role_house_goods as a,game_goods as b where a.role_id = ? and a.goodsid = b.id limit ?,?";
   private static String SELECT_USER_HOUSE_ARMING = "select a.*,b.* from xiyou_role_house_arming as a,game_arming as b where a.role_id = ? and a.armingid = b.id limit ?,?";
 
   public static String INCREATE_USER_HOUSE_GOODS = "update xiyou_role_house_goods set num = num+? where role_id = ? and goodsid = ?";
   private static String INSERT_USER_HOUSE_GOODS = "insert into xiyou_role_house_goods(role_id,typeid,goodsid,num)values(?,?,?,?)";
 
   private static String SELECT_USER_HOUSE_ALL_GOODS = "select * from xiyou_role_house_goods where role_id = ?";
   private static String SELECT_USER_HOUSE_ALL_ARMING = "select * from xiyou_role_house_arming where role_id = ?";
 
   public static String INSERT_INTO_USER_HOUSE_ARMING = "insert into xiyou_role_house_arming(role_id,typeid,armingid,num)values(?,?,?,?)";
   public static String INCREATE_USER_HOUSE_ARMING = "update xiyou_role_house_arming set num = num + ? where role_id = ? and armingid = ?";
 
   private static String SELECT_HOUSE_ARMING = "select * from xiyou_role_house_arming where role_id = ? and armingid = ?";
   public static String DESCREATE_USER_HOUSE_ARMING = "update xiyou_role_house_arming set num = num-? where role_id = ? and armingid = ?";
   public static String DELETE_USER_HOUSE_ARMING = "delete from xiyou_role_house_arming where role_id = ? and armingid = ? and num <= 0";
 
   private static String SELECT_HOUSE_GOODS = "select * from xiyou_role_house_goods where role_id = ? and goodsid = ?";
   public static String DESCREATE_USER_HOUSE_GOODS = "update xiyou_role_house_goods set num = num-? where role_id = ? and goodsid = ?";
   public static String DELETE_USER_HOUSE_GOODS = "delete from xiyou_role_house_goods where role_id = ? and goodsid = ? and num <= 0";
 
   public static String INSERT_RENEWHP_LOGS = "insert into xiyou_house_renewhp_log(user_id,house_id,date)values(?,?,now())";
   public static String SELECT_RENEWHP_LOGS_TODAY = "select * from xiyou_house_renewhp_log where user_id = ? and house_id = ? and dayofyear(date)=dayofyear(now())";
   public static String UPDATE_RENEWHP_LOGS = "update xiyou_house_renewhp_log set date = now() where  user_id = ? and house_id = ?";
 
   public static String INSERT_SKILL_XL = "insert into xiyou_house_skill(user_id,house_level,level,count,state,last_time,creation_date)values(?,?,?,?,1,?,now())";
 
   public static String SELECT_SKILL_XL_BY_USER = "select (last_time/100)-(UNIX_TIMESTAMP()-UNIX_TIMESTAMP(creation_date))/60 as t from `xiyou_house_skill` where user_id = ? and state=1";
 
   public static String SELECT_SKILL_XL_FOR_CHECK = "select user_id,house_level,level,count,state,last_time from `xiyou_house_skill` where state=1 and (UNIX_TIMESTAMP()-UNIX_TIMESTAMP(creation_date))/60>(last_time/100)  ";
 
   public static String DEL_SKILL_XL = "update xiyou_house_skill set state=2 where  user_id = ? ";
 
   public static String INSERT_YWT_XL = "insert into xiyou_house_ywt(user_id,house_level,level,count,state,time,c_id,creation_date)values(?,?,?,?,1,?,?,now())";
 
   public static String SELECT_YWT_XL_BY_USER = "select (time/100)-(UNIX_TIMESTAMP()-UNIX_TIMESTAMP(creation_date))/60 as t from `xiyou_house_ywt` where user_id = ? and state=1";
 
   public static String SELECT_YWT_XL_Cid_BY_USER = "select c_id from `xiyou_house_ywt` where user_id = ? and state=1";
 
   public static String SELECT_YWT_XL_FOR_CHECK = "select user_id,level,count,state,c_id from `xiyou_house_ywt` where state=1 and (UNIX_TIMESTAMP()-UNIX_TIMESTAMP(creation_date))/60>(time/100) ";
 
   public static String DEL_YWT_XL = "delete from xiyou_house_ywt where  user_id = ? ";
 
   public static String UPDATE_FJ_STATE_TO_XL = "update xiyou_player_cortege set state=? ,pos=0 where id=?";
 
   public static String INSERT_BARRACK_XL = "insert into xiyou_barrack_xl (user_id,lvl,count,state,last_time,creation_date)values(?,?,?,1,?,now())";
 
   public static String SELECT_BARRACK_XL_BY_USER = "select(count*3600-(UNIX_TIMESTAMP()-UNIX_TIMESTAMP(creation_date))) as t from `xiyou_barrack_xl` where user_id = ? and state=1";
 
   public static String SELECT_BARRACK_XL_BY_TODAY = "select user_id  from `xiyou_barrack_xl` where user_id = ? and to_days(creation_date)=to_days(now())";
 
   public static String SELECT_BARRACK_XL_FOR_CHECK = "select user_id,lvl,count,state,last_time from `xiyou_barrack_xl` where state=1 and count*3600<(UNIX_TIMESTAMP()-UNIX_TIMESTAMP(creation_date))";
 
   public static String END_BARRACK_XL = "update xiyou_barrack_xl set state=2,exp=? where  user_id = ? and state=1 ";
 
   public static String SELECT_BARRACK_XL_USER_LIST = "select A.user_id,B.name,B.lvl from `xiyou_barrack_xl` as A ,xiyou_user_role as B where A.state=1 and A.user_id=B.id limit 0,300";
 
   public static String SELECT_BARRACK_XL_END_USER_LIST = "select A.user_id,B.name,B.lvl,A.exp from `xiyou_barrack_xl` as A ,xiyou_user_role as B where A.state=2 and A.exp>0 and A.user_id=B.id order by update_time desc limit 0,10";
 
   public static String SELECT_GQ60_FJ_XF_COUNT = "select count(1)as cc from `xiyou_log_fjxf` where c_id=?  and to_days(creation_date)=to_days(now())";
 
   public static String INSERT_GQ60_FJ_XF_COUNT = "insert into xiyou_log_fjxf values(?,now())";
 
   public static boolean houseRenewHp(int user_id, int house_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_RENEWHP_LOGS_TODAY);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, house_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
       return true;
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
 
   public static boolean updateRenewHpLog(int user_id, int house_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_RENEWHP_LOGS);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, house_id);
       int a = pstmt.executeUpdate();
       if (a == 0)
         return false;
     }
     catch (Exception e) {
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
 
   public static boolean insertRenewHpLog(int user_id, int house_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_RENEWHP_LOGS);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, house_id);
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
 
   public static MyArming getMyHouseArming(int role_id, int armingid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MyArming bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_HOUSE_ARMING);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, armingid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new MyArming();
         bean.setTypeid(rs.getInt("typeid"));
         bean.setNum(rs.getInt("num"));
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
     return bean;
   }
 
   public static boolean deleteHouseArming(int role_id, int armingid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_USER_HOUSE_ARMING);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, armingid);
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
 
   public static boolean deleteHouseGoods(int role_id, int goodsid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_USER_HOUSE_GOODS);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, goodsid);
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
 
   public static boolean descreateHouseArming(int role_id, int armingid, int num) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DESCREATE_USER_HOUSE_ARMING);
       pstmt.setInt(1, num);
       pstmt.setInt(2, role_id);
       pstmt.setInt(3, armingid);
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
 
   public static boolean descreateHouseGoods(int role_id, int goodsid, int num) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DESCREATE_USER_HOUSE_GOODS);
       pstmt.setInt(1, num);
       pstmt.setInt(2, role_id);
       pstmt.setInt(3, goodsid);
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
 
   public static MyGoodsBean getMyGoods(int user_id, int goodsid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MyGoodsBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_HOUSE_GOODS);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, goodsid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new MyGoodsBean();
         bean.setRoleid(rs.getInt("role_id"));
         bean.setNum(rs.getInt("num"));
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
     return bean;
   }
 
   public static boolean insertUserHouseArming(int role_id, int typeid, int arming, int num) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_INTO_USER_HOUSE_ARMING);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, typeid);
       pstmt.setInt(3, arming);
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
 
   public static boolean increateUserHouseArming(int role_id, int armingid, int num) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INCREATE_USER_HOUSE_ARMING);
       pstmt.setInt(1, num);
       pstmt.setInt(2, role_id);
       pstmt.setInt(3, armingid);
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
 
   public static ArrayList<MyArming> getUserHouseAllArming(int user_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_HOUSE_ALL_ARMING);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MyArming bean = new MyArming();
         bean.setRoleid(rs.getInt("role_id"));
         bean.setTypeid(rs.getInt("typeid"));
         bean.setArmingid(rs.getInt("armingid"));
         bean.setNum(rs.getInt("num"));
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
 
   public static boolean updateUserHouseGoods(int role_id, int goodsid, int num)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INCREATE_USER_HOUSE_GOODS);
       pstmt.setInt(1, num);
       pstmt.setInt(2, role_id);
       pstmt.setInt(3, goodsid);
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
 
   public static boolean insertUserHouseGoods(int role_id, int typeid, int goodsid, int num) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_USER_HOUSE_GOODS);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, typeid);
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
 
   public static boolean increateSaleHouse(int siteid, int houseid, int num) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INCREATE_SITE_HOUSE_SALE);
       pstmt.setInt(1, num);
       pstmt.setInt(2, siteid);
       pstmt.setInt(3, houseid);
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
 
   public static SiteHouse getSiteHouseInfo(int site, int houseid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SiteHouse bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_HOUSE_INFO);
       pstmt.setInt(1, site);
       pstmt.setInt(2, houseid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SiteHouse();
         bean.setTotal(rs.getInt("a.total"));
         bean.setSale(rs.getInt("a.sale"));
         bean.setId(rs.getInt("b.id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setPic(rs.getString("b.pic"));
         bean.setMoney(rs.getInt("b.money"));
         bean.setMax_storage_num(rs.getInt("b.max_storage_num"));
         bean.setMax_cortege_num(rs.getInt("b.max_cortege_num"));
         bean.setRenewHp(rs.getInt("b.renew_hp"));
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
     return bean;
   }
 
   public static ArrayList<SiteHouse> getSiteAllHouse(int siteid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_HOUSE);
       pstmt.setInt(1, siteid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SiteHouse bean = new SiteHouse();
         bean.setTotal(rs.getInt("a.total"));
         bean.setSale(rs.getInt("a.sale"));
         bean.setId(rs.getInt("b.id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setPic(rs.getString("b.pic"));
         bean.setMoney(rs.getInt("b.money"));
         bean.setMax_storage_num(rs.getInt("b.max_storage_num"));
         bean.setMax_cortege_num(rs.getInt("b.max_cortege_num"));
         bean.setRenewHp(rs.getInt("b.renew_hp"));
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
 
   public static HouseBean getHouseInfo(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HouseBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_HOUSE_INFO);
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new HouseBean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setPic(rs.getString("pic"));
         bean.setMoney(rs.getInt("money"));
         bean.setMax_storage_num(rs.getInt("max_storage_num"));
         bean.setMax_cortege_num(rs.getInt("max_cortege_num"));
         bean.setRenewHp(rs.getInt("renew_hp"));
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
     return bean;
   }
 
   public static MyHouseBean getMyHouseInfo(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MyHouseBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MY_HOUSE);
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new MyHouseBean();
         bean.setMyhouseid(rs.getInt("a.id"));
         bean.setId(rs.getInt("b.id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setPic(rs.getString("b.pic"));
         bean.setMoney(rs.getInt("b.money"));
         bean.setMax_storage_num(rs.getInt("b.max_storage_num"));
         bean.setMax_cortege_num(rs.getInt("b.max_cortege_num"));
         bean.setRenewHp(rs.getInt("b.renew_hp"));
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
     return bean;
   }
 
   public static int do_skill_close_xl(int user_id, int lvl, int count, int house_lvl, int need_time)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_SKILL_XL);
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, house_lvl);
       pstmt.setInt(3, lvl);
       pstmt.setInt(4, count);
       pstmt.setInt(5, need_time * 100);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return 9;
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
 
   public static int getUserSkillXL_Last_time(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SKILL_XL_BY_USER);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         int rtn = rs.getInt("t");
         if (rtn < 1) rtn = 1;
         return rtn;
       }
     } catch (Exception e) {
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
     return -1;
   }
 
   public static void check_skill_task()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SKILL_XL_FOR_CHECK);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         int user_id = rs.getInt("user_id");
 
         int level = rs.getInt("level");
         int count = rs.getInt("count");
 
         Goods_Logic.userAddGoods(user_id, 131 + level - 1, count, 50);
 
         del_XL(user_id);
 
         HouseBean hb = InnLogic.getUserHouse(user_id);
         if (hb == null)
           ChatLogic.addPrivateChat(1000, "系统", user_id, "", "您的童子已经修炼灵珠成功。获得了" + count + "个" + level + "级灵珠");
         else {
           ChatLogic.addPrivateChat(1000, "系统", user_id, "", "您的" + hb.getName() + "已经修炼灵珠成功。获得了" + count + "个" + level + "级灵珠");
         }
 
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
 
   public static void del_XL(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DEL_SKILL_XL);
 
       pstmt.setInt(1, user_id);
 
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
 
   public static int do_ywt_close_xl(int user_id, int lvl, int count, int house_lvl, int need_time, int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_YWT_XL);
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, house_lvl);
       pstmt.setInt(3, lvl);
       pstmt.setInt(4, count);
       pstmt.setInt(5, need_time * 100);
       pstmt.setInt(6, cid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return 9;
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
 
   public static int getUserYWTXL_Last_time(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_YWT_XL_BY_USER);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         int r = rs.getInt("t");
 
         if (r < 1)
           r = 1;
         return r;
       }
     } catch (Exception e) {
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
     return -1;
   }
 
   public static int getUserYWTXL_cortegeid(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_YWT_XL_Cid_BY_USER);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         int r = rs.getInt("c_id");
 
         if (r < 1)
           r = 1;
         return r;
       }
     } catch (Exception e) {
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
     return -1;
   }
 
   public static void del_YWT_XL(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DEL_YWT_XL);
 
       pstmt.setInt(1, user_id);
 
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
 
   public static void check_ywt_task()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_YWT_XL_FOR_CHECK);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         int user_id = rs.getInt("user_id");
         int level = rs.getInt("level");
         int count = rs.getInt("count");
         int c_id = rs.getInt("c_id");
 
         Goods_Logic.userAddGoods(user_id, 147 + level - 1, count, 50);
 
         String goods_name = Goods_Logic.getGoodsInfo(147 + level - 1).getName();
 
         del_YWT_XL(user_id);
 
         updateStateST(user_id, c_id);
 
         HouseBean hb = InnLogic.getUserHouse(user_id);
         if (hb != null) {
           ChatLogic.addPrivateChat(1000, "系统", user_id, "", "您的" + hb.getName() + "已经帮您修炼金丹成功。获得了" + count + "个" + goods_name);
         }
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
 
   public static int update_FJ_state(int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(UPDATE_FJ_STATE_TO_XL);
       pstmt.setInt(1, 8);
       pstmt.setInt(2, cid);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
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
 
   public static int updateStateST(int user_id, int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     int followCortege = CortegeLogic.getPlayerFollowCortegeNum(user_id);
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(UPDATE_FJ_STATE_TO_XL);
       pstmt.setInt(1, followCortege < 10 ? 0 : 2);
       pstmt.setInt(2, cid);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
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
       catch (Exception localException4)
       {
       }
     }
 
     CortegeLogic.terminateCortegeList(user_id);
 
     return followCortege < 10 ? 0 : 2;
   }
 
   public static int do_barrack_xl(int user_id, int lvl, int hor)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_BARRACK_XL);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, lvl);
       pstmt.setInt(3, hor);
       pstmt.setInt(4, hor * 100);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return 9;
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
 
   public static int getUserBarrackXL_Last_time(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_BARRACK_XL_BY_USER);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         int lt = rs.getInt("t") / 60;
         if (lt < 1) lt = 1;
         return lt;
       }
     } catch (Exception e) {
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
     return -1;
   }
 
   public static boolean hasUserBarrackXL_TODAY(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_BARRACK_XL_BY_TODAY);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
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
 
   public static void check_Barrack_task()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_BARRACK_XL_FOR_CHECK);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         int user_id = rs.getInt("user_id");
         int lvl = rs.getInt("lvl");
         int count = rs.getInt("count");
 
         Session ses = Session.getSession(user_id);
 
         if ((ses == null) || (!User.isFight(ses.getSid())))
         {
           int exp = 0;
 
           int uu_count = 100;
           if (lvl > 70)
           {
             uu_count = 200;
           }
           else if (lvl > 40)
           {
             uu_count = 150;
           }
           else
           {
             uu_count = 100;
           }
 
           int add_exp = SanGuoLogic.getStandarExp(lvl) * uu_count;
           int jc = 0;
           if (count > 1)
           {
             jc = count - 1;
           }
 
           for (int i = 0; i < count; i++)
           {
             User.increateRoleExp(user_id, add_exp);
             User.reloadUserRole(user_id);
 
             exp += add_exp;
             User.playerUpgradeOffline(user_id);
             User.reloadUserRole(user_id);
           }
 
           int jc_exp = exp * jc / 100;
           if (jc_exp > 0)
           {
             User.increateRoleExp(user_id, jc_exp);
             User.reloadUserRole(user_id);
 
             exp += jc_exp;
             User.playerUpgradeOffline(user_id);
             User.reloadUserRole(user_id);
           }
 
           del_Barrack_XL(user_id, exp);
 
           ChatLogic.addPrivateChat(1000, "系统", user_id, "", "恭喜您在离恨天的" + count + "小时修炼完成.共获得" + exp + "经验值!");
 
           String name = "";
           UserRole ur = TempLogic.getUserRoleBuf(user_id);
 
           if (ur != null)
           {
             name = ur.getName();
           }
 
           if (count >= 5)
           {
             MyReligion_Bean mrb = ReligionLogic.getUserReligion(user_id);
             if ((mrb != null) && (mrb.getStatus() > 0) && (!name.equals("")))
             {
               ChatLogic.addReligionChat(mrb.getId(), 1000, "系统", name + "已完成离恨天的修炼,获得" + exp + "经验值");
             }
 
           }
 
           ArrayList list = SchoolLogic.getUserList_By_T(user_id);
           for (UserRole r_b : list)
           {
             if ((r_b != null) && (r_b.getLvl() < 30))
             {
               ChatLogic.addPrivateChat(1000, "系统", r_b.getId(), "", "您的师傅" + name + "已经完成在离恨天的修炼，获得" + exp + "经验值");
             }
 
           }
 
           try
           {
             if (ur.getMr_t_rid() > 0)
             {
               SchoolLogic.add_MR_T_SML_Exp(ur, exp);
             }
 
           }
           catch (Exception localException1)
           {
           }
 
           HouseLogic.clearXLUserList();
         }
 
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException2) {
       }
       try {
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
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException5) {
       }
       try {
         pstmt.close();
       } catch (Exception localException6) {
       }
       try {
         con.close();
       }
       catch (Exception localException7)
       {
       }
     }
   }
 
   public static void del_Barrack_XL(int user_id, int exp)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(END_BARRACK_XL);
 
       pstmt.setInt(1, exp);
       pstmt.setInt(2, user_id);
 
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
 
   public static ArrayList<UserRole> getXLUserList()
   {
     ArrayList list = new ArrayList();
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_BARRACK_XL_USER_LIST);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserRole ur = new UserRole();
         ur.setId(rs.getInt("user_id"));
         ur.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         ur.setLvl(rs.getInt("lvl"));
 
         list.add(ur);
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
     return list;
   }
 
   public static ArrayList<UserRole> getXL_end_UserList()
   {
     ArrayList list = new ArrayList();
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_BARRACK_XL_END_USER_LIST);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserRole ur = new UserRole();
         ur.setId(rs.getInt("user_id"));
         ur.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         ur.setLvl(rs.getInt("lvl"));
         ur.setExp(rs.getInt("exp"));
 
         list.add(ur);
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
     return list;
   }
 
   public static Integer getGQ60_UseXFBookCount(int c_id)
   {
     Integer count = new Integer(0);
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_GQ60_FJ_XF_COUNT);
       pstmt.setInt(1, c_id);
       rs = pstmt.executeQuery();
       while (rs.next())
         count = new Integer(rs.getInt("cc"));
     }
     catch (Exception e)
     {
       e.printStackTrace();
       count = Integer.valueOf(-1);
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
     return count;
   }
 
   public static Integer addUseXFBookCount(int c_id)
   {
     Integer count = new Integer(0);
 
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_GQ60_FJ_XF_COUNT);
       pstmt.setInt(1, c_id);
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
     return count;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.HouseDAO
 * JD-Core Version:    0.6.2
 */