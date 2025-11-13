 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.BindPhoneRole;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.HouseBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.PhoneBdLogs;
 import com.game.xiyou.bean.SiteArea;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.WorldMapBean;
 import com.game.xiyou.logic.BdSilverLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HospitalLogic;
 import com.game.xiyou.logic.InnLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.sql.Timestamp;
 import java.util.ArrayList;
 import java.util.Hashtable;
 
 public class InnDAO
 {
   public static final String SELECT_AREA_LIST = "select id,name,corps,state,pic from xiyou_site_area where state=1 order by id ";
   public static final String SELECT_CITY_LIST_BY_AREA = "select * from xiyou_site where area_id=? and (type_id=6 or type_id=1)";
   public static final String SELECT_TARGET_SITE = "select * from xiyou_site where id=? ";
   public static final String SELECT_RELATE_AREA_LIST = "select xiyou_site_area.main_site_id,xiyou_site.name,xiyou_area_relate.descr,xiyou_area_relate.relate_area_id,xiyou_site_area.name from xiyou_site_area,xiyou_area_relate,xiyou_site where xiyou_site_area.id=xiyou_area_relate.relate_area_id and xiyou_site_area.main_site_id=xiyou_site.id and xiyou_area_relate.area_id=?";
   public static final String SELECT_PLAYER_CORTEGE = "select a.*,b.sort,b.h_img_id from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id = ? and a.state = ? and a.npc_id = b.id order by a.creation_date desc ";
   public static final String SELECT_PLAYER_CORTEGE_POS = "select a.*,b.sort,b.h_img_id from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id = ? and a.state = ? and a.pos =? and a.npc_id = b.id order by a.creation_date desc ";
   public static final String SELECT_PLAYER_CORTEGE_LVL = "select a.*,b.sort from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id =?  and a.state = ?  and a.lvl>9 and b.sort<5 and a.npc_id = b.id order by a.creation_date desc ";
   public static final String SELECT_PLAYER_CORTEGE_ZHUANZHI = "select a.*,b.sort from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id =?  and a.state = ?  and a.roletype>10 and b.sort<5 and a.npc_id = b.id order by a.creation_date desc ";
   public static final String UPDATE_CORTEGE_STATE = " update xiyou_player_cortege set state=?,pos=0,creation_date=now() where id=?";
   public static final String INSERT_GOODS_LOGS = "insert into xiyou_log_goods(user_id,goods_id,count,type,creation_date)values(?,?,?,?,now())";
   public static final String INSERT_USER_GOODS_LOG = " insert into xiyou_inn_user_goods_log(user_id,goods_id,count,type,creation_date) values(?,?,?,?,now())";
   public static final String SELECT_INN_USER_GOODS = "select * from xiyou_inn_user_goods where user_id=? and goods_id=?";
   public static final String SELECT_HOME_GOODS = "select * from xiyou_home_goods where home_id=? and goods_id=?";
   public static final String INSERT_USER_GOODS = "insert into xiyou_inn_user_goods(user_id,goods_id,count) values(?,?,?)";
   public static final String INSERT_HOME_GOODS = "insert into xiyou_home_goods(home_id,goods_id,count) values(?,?,?)";
   public static final String UPDATE_USER_GOODS = "update xiyou_inn_user_goods set count=count+? where user_id=? and goods_id=?";
   public static final String UPDATE_HOME_GOODS = "update xiyou_home_goods set count=count+? where home_id=? and goods_id=?";
   public static final String SELECT_SAVE_USER_GOODS = "";
   public static final String SELECT_INN_GOODS_LIST_BY_TYPE = "select A.id,A.name,A.type,A.pic,A.weight,B.count,B.bd_count from xiyou_goods as A,xiyou_inn_user_goods as B where A.id=B.goods_id and B.user_id=? and A.state=1 ";
   public static final String SELECT_HOME_GOODS_LIST_BY_TYPE = "select A.id,A.name,A.type,B.count from xiyou_goods as A,xiyou_home_goods as B where A.id=B.goods_id and B.home_id=? and A.state=1 ";
   public static final String SELECT_USER_ARMING_LIST_BY_TYPE = "select B.id,C.name,C.base_id from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and a.state=? ";
   public static final String INSERT_HOUSE = "insert into xiyou_house(city_id,level,status,user_id,creation_date) values(?,1,1,?,now())";
   public static final String SELECT_USER_HOUSE = " select * from xiyou_house where user_id=? and city_id=?";
   public static final String CHECK_USER_HOUSE = " select * from xiyou_house where user_id=? ";
   public static final String SELECT_HOUSE_INFO = " select * from xiyou_house where id=?";
   public static final String UPGRADE_USER_HOUSE = " update xiyou_house set level=level+1 where user_id=? and city_id=?";
   public static final String DELETE_USER_HOUSE = " delete from  xiyou_house  where user_id=? and city_id=?";
   public static final String USE_HOUSE = " update xiyou_house set usetime=usetime+1 where id=?";
   public static final String SELECT_WORLD_MAP_INFO = " select * from xiyou_world_map_info  where  region =? order by  x1,y1";
   public static final String SELECT_DISTRICT_BY_AREA = " select b.district_id,b.name from xiyou_site as a,xiyou_site_area as b where a.area_id=b.id and a.id=?";
   private static final String SELECT_PHONEBD_LOGS = "select phone,creation_date from xiyou_phone_bd_role_log where skyid =? order by creation_date desc";
 
   public static String getHouseName(int level)
   {
     String str = "";
     if (level == 1) {
       str = "童子";
     }
     if (level == 2) {
       str = "道童";
     }
     if (level == 3) {
       str = "金童";
     }
     if (level == 4) {
       str = "灵童";
     }
     if (level == 5) {
       str = "仙童";
     }
 
     return str;
   }
 
   public static int getHousePrice(int level) {
     int price = 0;
 
     if (SanGuoUtil.isTK()) {
       if (level == 1) {
         price = 1980;
       }
       if (level == 2) {
         price = 2980;
       }
       if (level == 3) {
         price = 3980;
       }
       if (level == 4) {
         price = 4980;
       }
       if (level == 5) {
         price = 5980;
       }
       return price;
     }
 
     if (level == 1) {
       price = 198;
     }
     if (level == 2) {
       price = 298;
     }
     if (level == 3) {
       price = 398;
     }
     if (level == 4) {
       price = 498;
     }
     if (level == 5) {
       price = 598;
     }
 
     return price;
   }
 
   public static HouseBean getUserHouse(int user_id, int city_id)
   {
     HouseBean hb = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" select * from xiyou_house where user_id=? and city_id=?");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, city_id);
 
       rs = pstmt.executeQuery();
       if (rs.next()) {
         hb = new HouseBean();
         hb.setId(rs.getInt("id"));
         hb.setLevel(rs.getInt("level"));
         hb.setName(getHouseName(rs.getInt("level")));
         hb.setStatus(rs.getInt("status"));
         hb.setSiteId(rs.getInt("city_id"));
         hb.setUser_id(rs.getInt("user_id"));
         hb.setUsetime(rs.getInt("usetime"));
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
       } catch (Exception localException6) {
       }
     }
     return hb;
   }
 
   public static HouseBean getUserHouse(int user_id)
   {
     HouseBean hb = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" select * from xiyou_house where user_id=? ");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         hb = new HouseBean();
         hb.setId(rs.getInt("id"));
         hb.setLevel(rs.getInt("level"));
         hb.setName(getHouseName(rs.getInt("level")));
         hb.setStatus(rs.getInt("status"));
         hb.setSiteId(rs.getInt("city_id"));
         hb.setUser_id(rs.getInt("user_id"));
         hb.setUsetime(rs.getInt("usetime"));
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
       } catch (Exception localException6) {
       }
     }
     return hb;
   }
 
   public static HouseBean getHouseInfo(int home_id)
   {
     HouseBean hb = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" select * from xiyou_house where id=?");
       pstmt.setInt(1, home_id);
 
       rs = pstmt.executeQuery();
       if (rs.next()) {
         hb = new HouseBean();
         hb.setId(rs.getInt("id"));
         hb.setLevel(rs.getInt("level"));
         hb.setName(getHouseName(rs.getInt("level")));
         hb.setStatus(rs.getInt("status"));
         hb.setSiteId(rs.getInt("city_id"));
         hb.setUser_id(rs.getInt("user_id"));
         hb.setUsetime(rs.getInt("usetime"));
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
       } catch (Exception localException6) {
       }
     }
     return hb;
   }
 
   public static int getCityHouseNum(int city_id)
   {
     HouseBean hb = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(*) from xiyou_house where  city_id=" + city_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getInt(1);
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
     return 0;
   }
 
   public static int buyHouse(int city_id, int user_id)
   {
     int ret = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     int home_p = 198;
     if (SanGuoUtil.isTK()) {
       home_p = 1980;
     }
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (TempLogic.getUserGold(user_id) < home_p)
       {
         return -1;
       }
       pstmt = con.prepareStatement(" select * from xiyou_house where user_id=? and city_id=?");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, city_id);
 
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return -2;
       }
       pstmt = con.prepareStatement("insert into xiyou_house(city_id,level,status,user_id,creation_date) values(?,1,1,?,now())");
       pstmt.setInt(1, city_id);
       pstmt.setInt(2, user_id);
       pstmt.executeUpdate();
 
       TempLogic.userAddGold(user_id, 0 - home_p, 7, 1, 1);
       return ret;
     }
     catch (Exception e) {
       e.printStackTrace();
       return -1;
     } finally {
       try {
         rs.close();
       } catch (Exception localException13) {
       }
       try {
         pstmt.close();
       } catch (Exception localException14) {
       }
       try {
         con.close();
       } catch (Exception localException15) {
       }
     }
   }
 
   public static int useHouse(int home_id, int user_id, String sid) {
     int ret = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       HouseBean hb = InnLogic.getHouseInfo(home_id);
       if (hb.getUsetime() >= hb.getLevel()) {
         return -2;
       }
 
       HospitalLogic.cure_do(user_id, sid);
 
       ArrayList list = CortegeLogic.getPlayerAllCortege(user_id);
       for (int i = 0; i < list.size(); i++) {
         CortegeBean bean = (CortegeBean)list.get(i);
         HospitalLogic.cure_FJ_do(user_id, bean.getId());
       }
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" update xiyou_house set usetime=usetime+1 where id=?");
       pstmt.setInt(1, home_id);
       pstmt.executeUpdate();
       return 1;
     }
     catch (Exception e) {
       e.printStackTrace();
       return -1;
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
       } catch (Exception localException12) {
       }
     }
   }
 
   public static void reloadHouse() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_house  set usetime=0");
       pstmt.executeUpdate();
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
       }
       catch (Exception localException6) {
       }
     }
   }
 
   public static int upgradeHouse(int city_id, int user_id) {
     int ret = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       HouseBean hb = InnLogic.getUserHouse(user_id);
       if (hb.getLevel() == 5) {
         return -2;
       }
       if (hb != null) {
         if (TempLogic.getUserGold(user_id) < getHousePrice(hb.getLevel() + 1))
         {
           return -1;
         }
         pstmt = con.prepareStatement(" update xiyou_house set level=level+1 where user_id=? and city_id=?");
         pstmt.setInt(1, user_id);
         pstmt.setInt(2, hb.getSiteId());
         pstmt.executeUpdate();
         TempLogic.userAddGold(user_id, 0 - getHousePrice(hb.getLevel() + 1), 7, 1, 1);
       }
       return ret;
     } catch (Exception e) {
       e.printStackTrace();
       return -1;
     } finally {
       try {
         rs.close();
       } catch (Exception localException13) {
       }
       try {
         pstmt.close();
       } catch (Exception localException14) {
       }
       try {
         con.close();
       } catch (Exception localException15) {
       }
     }
   }
 
   public static int saleHouse(int city_id, int user_id) {
     int ret = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       HouseBean hb = InnLogic.getUserHouse(user_id);
       if (hb == null) {
         return -1;
       }
 
       pstmt = con.prepareStatement(" delete from  xiyou_house  where user_id=? and city_id=?");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, city_id);
       pstmt.executeUpdate();
       int salegold = 0;
 
       if (SanGuoUtil.isTK()) {
         if (hb.getLevel() == 1) {
           salegold = 1500;
         }
         if (hb.getLevel() == 2) {
           salegold = 4000;
         }
         if (hb.getLevel() == 3) {
           salegold = 7500;
         }
         if (hb.getLevel() == 4) {
           salegold = 12000;
         }
         if (hb.getLevel() == 5)
           salegold = 17500;
       }
       else {
         if (hb.getLevel() == 1) {
           salegold = 150;
         }
         if (hb.getLevel() == 2) {
           salegold = 400;
         }
         if (hb.getLevel() == 3) {
           salegold = 750;
         }
         if (hb.getLevel() == 4) {
           salegold = 1200;
         }
         if (hb.getLevel() == 5) {
           salegold = 1750;
         }
       }
 
       TempLogic.userAddGold(user_id, salegold, 17, 1, 1);
 
       return ret;
     } catch (Exception e) {
       e.printStackTrace();
       return -1;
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
       } catch (Exception localException12) {
       }
     }
   }
 
   public static ArrayList<Arming_Bean> getInnUserArmingList(int state, int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.id,C.name,C.base_id from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and a.state=? ");
 
       pstmt.setInt(1, userid);
       pstmt.setInt(2, state);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setBase_id(rs.getInt("base_id"));
 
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
 
   public static ArrayList<MyGoodsBean> getInnUserGoodsList(int userid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 1)
         pstmt = con.prepareStatement("select A.id,A.name,A.type,A.pic,A.weight,B.count,B.bd_count from xiyou_goods as A,xiyou_inn_user_goods as B where A.id=B.goods_id and B.user_id=? and A.state=1  and (A.type>0 and A.type<4)");
       else if (type == 5) {
         pstmt = con.prepareStatement("select A.id,A.name,A.type,A.pic,A.weight,B.count,B.bd_count from xiyou_goods as A,xiyou_inn_user_goods as B where A.id=B.goods_id and B.user_id=? and A.state=1  and (A.type>4 and A.type<7)");
       }
       else if (type == 4) {
         pstmt = con.prepareStatement("select A.id,A.name,A.type,A.pic,A.weight,B.count,B.bd_count from xiyou_goods as A,xiyou_inn_user_goods as B where A.id=B.goods_id and B.user_id=? and A.state=1  and (A.type=4 or A.type=7 or A.type=8)");
       }
 
       pstmt.setInt(1, userid);
 
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         MyGoodsBean bean = new MyGoodsBean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setType(rs.getInt("type"));
         bean.setNum(rs.getInt("count"));
         bean.setPic(rs.getInt("pic"));
         bean.setWeight(rs.getInt("weight"));
         bean.setBd_num(rs.getInt("bd_count"));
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
 
   public static ArrayList<MyGoodsBean> getHomeGoodsList(int home_id, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 1)
         pstmt = con.prepareStatement("select A.id,A.name,A.type,B.count from xiyou_goods as A,xiyou_home_goods as B where A.id=B.goods_id and B.home_id=? and A.state=1  and (A.type>0 and A.type<4)");
       else if (type == 5) {
         pstmt = con.prepareStatement("select A.id,A.name,A.type,B.count from xiyou_goods as A,xiyou_home_goods as B where A.id=B.goods_id and B.home_id=? and A.state=1  and (A.type>4 and A.type<7)");
       }
       else if (type == 4) {
         pstmt = con.prepareStatement("select A.id,A.name,A.type,B.count from xiyou_goods as A,xiyou_home_goods as B where A.id=B.goods_id and B.home_id=? and A.state=1  and (A.type=4 or A.type=7 or A.type=8)");
       }
 
       pstmt.setInt(1, home_id);
 
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         MyGoodsBean bean = new MyGoodsBean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setType(rs.getInt("type"));
         bean.setNum(rs.getInt("count"));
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
 
   public static int updateInnUserGoods(int user_id, int goodsid, int count, int type, int siteid, int is_bd)
   {
     int desgoodsresult = 0;
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       if (SanGuoUtil.SYS_IS_BUSY) {
         return 100;
       }
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 1) {
         if (is_bd == 99)
           desgoodsresult = BdSilverLogic.userAddBinDingGoods(user_id, goodsid, 0 - count, 7);
         else {
           desgoodsresult = Goods_Logic.userAddGoods(user_id, goodsid, 0 - count, 7);
         }
         if (desgoodsresult != 1) {
           return 101;
         }
       }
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
         if (is_bd == 99)
           pstmt = con.prepareStatement("update xiyou_inn_user_goods set bd_count=bd_count+? where user_id=? and goods_id=?");
         else {
           pstmt = con.prepareStatement("update xiyou_inn_user_goods set count=count+? where user_id=? and goods_id=?");
         }
         if (type == 1)
           pstmt.setInt(1, count);
         else {
           pstmt.setInt(1, 0 - count);
         }
 
         pstmt.setInt(2, user_id);
         pstmt.setInt(3, goodsid);
         pstmt.executeUpdate();
         if (type == 2) {
           if (rs.getInt("count") + rs.getInt("bd_count") - count == 0) {
             pstmt = con.prepareStatement("delete from xiyou_inn_user_goods where user_id=" + user_id + " and goods_id=" + goodsid);
             pstmt.executeUpdate();
           }
           if (is_bd == 99)
             BdSilverLogic.userAddBinDingGoods(user_id, goodsid, count, 8);
           else
             Goods_Logic.userAddGoods(user_id, goodsid, count, 8);
         }
       }
       else {
         if (is_bd == 99)
           pstmt = con.prepareStatement("insert into xiyou_inn_user_goods(user_id,goods_id,bd_count) values(?,?,?)");
         else {
           pstmt = con.prepareStatement("insert into xiyou_inn_user_goods(user_id,goods_id,count) values(?,?,?)");
         }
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
     finally
     {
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
       } catch (Exception localException12) {
       }
     }
     return 1;
   }
 
   public static int clearInnUserGoods(int user_id, int goodsid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_inn_user_goods where user_id=" + user_id + " and goods_id=" + goodsid);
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
 
   public static int updateHomeUserGoods(int user_id, int home_id, int goodsid, int count, int type)
   {
     int desgoodsresult = 0;
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 1) {
         desgoodsresult = Goods_Logic.userAddGoods(user_id, goodsid, 0 - count, 51);
 
         if (desgoodsresult != 1) {
           return 101;
         }
       }
 
       pstmt = con.prepareStatement("select * from xiyou_home_goods where home_id=? and goods_id=?");
       pstmt.setInt(1, home_id);
       pstmt.setInt(2, goodsid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         pstmt = con.prepareStatement("update xiyou_home_goods set count=count+? where home_id=? and goods_id=?");
         if (type == 1)
           pstmt.setInt(1, count);
         else {
           pstmt.setInt(1, 0 - count);
         }
         pstmt.setInt(2, home_id);
         pstmt.setInt(3, goodsid);
         pstmt.executeUpdate();
         if (type == 2) {
           if (rs.getInt("count") - count == 0) {
             pstmt = con.prepareStatement("delete from xiyou_home_goods where home_id=" + home_id + " and goods_id=" + goodsid);
             pstmt.executeUpdate();
           }
 
           Goods_Logic.userAddGoods(user_id, goodsid, count, 52);
         }
       } else {
         pstmt = con.prepareStatement("insert into xiyou_home_goods(home_id,goods_id,count) values(?,?,?)");
         pstmt.setInt(1, home_id);
         pstmt.setInt(2, goodsid);
         pstmt.setInt(3, count);
         pstmt.executeUpdate();
       }
     }
     catch (Exception e) {
       e.printStackTrace();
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
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         pstmt.close();
       } catch (Exception localException8) {
       }
       try {
         con.close();
       } catch (Exception localException9) {
       }
     }
     return 1;
   }
 
   public static int updateCortegeState(int id, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" update xiyou_player_cortege set state=?,pos=0,creation_date=now() where id=?");
       pstmt.setInt(1, state);
       pstmt.setInt(2, id);
       pstmt.executeUpdate();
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
 
   public static ArrayList<CortegeBean> getPlayerCortege(int user_id, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int cortege = 0;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select a.*,b.sort,b.h_img_id from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id = ? and a.state = ? and a.npc_id = b.id order by a.creation_date desc ");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, state);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
 
         bean.setRoleid(rs.getInt("role_id"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setMp(rs.getInt("mp"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setHp(rs.getInt("hp"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setZcd(rs.getInt("zcd"));
         bean.setMqd(rs.getInt("mqd"));
         bean.setAttpoint(rs.getInt("attpoint"));
         bean.setCzl(rs.getFloat("czl"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setSort(rs.getInt("sort"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setHp_ini(rs.getInt("hp_ini"));
         bean.setAp_ini(rs.getInt("ap_ini"));
         bean.setSp_ini(rs.getInt("sp_ini"));
         bean.setMp_ini(rs.getInt("mp_ini"));
         if (bean.getId() != cortege)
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
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static ArrayList<CortegeBean> getPlayerCortege(int user_id, int state, int pos) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int cortege = 0;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select a.*,b.sort,b.h_img_id from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id = ? and a.state = ? and a.pos =? and a.npc_id = b.id order by a.creation_date desc ");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, state);
       pstmt.setInt(3, pos);
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
 
         bean.setRoleid(rs.getInt("role_id"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setMp(rs.getInt("mp"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setHp(rs.getInt("hp"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setZcd(rs.getInt("zcd"));
         bean.setMqd(rs.getInt("mqd"));
         bean.setAttpoint(rs.getInt("attpoint"));
         bean.setCzl(rs.getFloat("czl"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setSort(rs.getInt("sort"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setHp_ini(rs.getInt("hp_ini"));
         bean.setAp_ini(rs.getInt("ap_ini"));
         bean.setSp_ini(rs.getInt("sp_ini"));
         bean.setMp_ini(rs.getInt("mp_ini"));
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
 
   public static ArrayList<CortegeBean> getPlayerSkillCortege(int user_id, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int cortege = 0;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select a.*,b.sort from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id =?  and a.state = ?  and a.lvl>9 and b.sort<5 and a.npc_id = b.id order by a.creation_date desc ");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, state);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
 
         bean.setRoleid(rs.getInt("role_id"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setMp(rs.getInt("mp"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setHp(rs.getInt("hp"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setZcd(rs.getInt("zcd"));
         bean.setMqd(rs.getInt("mqd"));
         bean.setAttpoint(rs.getInt("attpoint"));
         bean.setCzl(rs.getFloat("czl"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setSort(rs.getInt("sort"));
         bean.setCreation_date(rs.getString("creation_date"));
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
 
   public static ArrayList<CortegeBean> getPlayerZhuanZhiCortege(int user_id, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int cortege = 0;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select a.*,b.sort from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id =?  and a.state = ?  and a.roletype>10 and b.sort<5 and a.npc_id = b.id order by a.creation_date desc ");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, state);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
 
         bean.setRoleid(rs.getInt("role_id"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setMp(rs.getInt("mp"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setHp(rs.getInt("hp"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setZcd(rs.getInt("zcd"));
         bean.setMqd(rs.getInt("mqd"));
         bean.setAttpoint(rs.getInt("attpoint"));
         bean.setCzl(rs.getFloat("czl"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setSort(rs.getInt("sort"));
         bean.setCreation_date(rs.getString("creation_date"));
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
 
   public static ArrayList<SiteArea> getSiteAreaList(int areaid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id,name,corps,state,pic from xiyou_site_area where state=1 order by id ");
 
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         SiteArea bean = new SiteArea();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setCorps(rs.getInt("corps"));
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
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static ArrayList<SiteBean> getSiteListByArea(int areaid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from xiyou_site where area_id=? and (type_id=6 or type_id=1)");
       pstmt.setInt(1, areaid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         SiteBean bean = new SiteBean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setArea_id(rs.getInt("area_id"));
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
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static SiteArea getTargetSite(int siteid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SiteArea bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from xiyou_site where id=? ");
       pstmt.setInt(1, siteid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         bean = new SiteArea();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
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
       } catch (Exception localException6) {
       }
     }
     return bean;
   }
 
   public static ArrayList<WorldMapBean> getWorldMapInfo(int areaid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" select * from xiyou_world_map_info  where  region =? order by  x1,y1");
       pstmt.setInt(1, areaid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         WorldMapBean bean = new WorldMapBean();
         bean.setMapid(rs.getInt("region"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setType(rs.getInt("type"));
         bean.setX1(rs.getInt("x1"));
         bean.setY1(rs.getInt("y1"));
         bean.setX2(rs.getInt("x2"));
         bean.setY2(rs.getInt("y2"));
         bean.setState(rs.getInt("state"));
         bean.setSiteid(rs.getInt("siteid"));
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
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static String getWorldMapdesc(int siteid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String str = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from `xiyou_batch_download_desc`  where id=?");
       pstmt.setInt(1, siteid);
       rs = pstmt.executeQuery();
       while (rs.next())
         str = Tools.getString_ISO_8859_1_to_gbk(rs.getString("desc"));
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
     return str;
   }
 
   public static String[] getDistrictID(int siteid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String[] str = new String[2];
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" select b.district_id,b.name from xiyou_site as a,xiyou_site_area as b where a.area_id=b.id and a.id=?");
       pstmt.setInt(1, siteid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         str[0] = rs.getInt("district_id");
         str[1] = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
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
       } catch (Exception localException6) {
       }
     }
     return str;
   }
 
   public static Hashtable<Integer, String> getSiteDescr()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Hashtable descr = new Hashtable();
     int siteid = 0;
     String sitedescr = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select id,descr from xiyou_site");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         siteid = rs.getInt("id");
         sitedescr = Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr"));
         descr.put(Integer.valueOf(siteid), sitedescr);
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
       } catch (Exception localException6) {
       }
     }
     return descr;
   }
 
   public static int updateInnUserGoods_Pick(int user_id, int goodsid, int count, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" insert into xiyou_inn_user_goods_log(user_id,goods_id,count,type,creation_date) values(?,?,?,?,now())");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, goodsid);
       pstmt.setInt(3, count);
       pstmt.setInt(4, 3);
       pstmt.executeUpdate();
       pstmt = con.prepareStatement("select * from xiyou_inn_user_goods where user_id=? and goods_id=?");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, goodsid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         pstmt = con.prepareStatement("update xiyou_inn_user_goods set count=count+? where user_id=? and goods_id=?");
         pstmt.setInt(1, count);
         pstmt.setInt(2, user_id);
         pstmt.setInt(3, goodsid);
         pstmt.executeUpdate();
       } else {
         pstmt = con.prepareStatement("insert into xiyou_inn_user_goods(user_id,goods_id,count) values(?,?,?)");
         pstmt.setInt(1, user_id);
         pstmt.setInt(2, goodsid);
         pstmt.setInt(3, count);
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
       } catch (Exception localException6) {
       }
     }
     return 1;
   }
 
   public static int reBackMailToUserInn(int user_id, int goodsid, int count, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_log_goods(user_id,goods_id,count,type,creation_date)values(?,?,?,?,now())");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, goodsid);
       pstmt.setInt(3, count);
       pstmt.setInt(4, type);
       pstmt.executeUpdate();
 
       pstmt = con.prepareStatement("insert into xiyou_log_goods(user_id,goods_id,count,type,creation_date)values(?,?,?,?,now())");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, goodsid);
       pstmt.setInt(3, -count);
       pstmt.setInt(4, 111);
       pstmt.executeUpdate();
 
       pstmt = con.prepareStatement("select * from xiyou_inn_user_goods where user_id=? and goods_id=?");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, goodsid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         pstmt = con.prepareStatement("update xiyou_inn_user_goods set count=count+? where user_id=? and goods_id=?");
         pstmt.setInt(1, count);
         pstmt.setInt(2, user_id);
         pstmt.setInt(3, goodsid);
         pstmt.executeUpdate();
       } else {
         pstmt = con.prepareStatement("insert into xiyou_inn_user_goods(user_id,goods_id,count) values(?,?,?)");
         pstmt.setInt(1, user_id);
         pstmt.setInt(2, goodsid);
         pstmt.setInt(3, count);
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
       } catch (Exception localException6) {
       }
     }
     return 1;
   }
 
   public static BindPhoneRole getBingingPhoneInfo(long skyId) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     BindPhoneRole bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       ps = con.prepareStatement("select * from xiyou_phone_bd_role where skyid = ?");
       ps.setLong(1, skyId);
       rs = ps.executeQuery();
       if (rs.next()) {
         bean = new BindPhoneRole();
         bean.setSkyid(rs.getLong("skyid"));
         bean.setPhone(rs.getString("phone"));
         bean.setValidation(rs.getString("validation"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getTimestamp("creation_date").getTime());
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
 
   public static boolean updateValidationState(long skyId, int type) {
     int rtn = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("update xiyou_phone_bd_role set state = ? where skyid = ?");
       pstmt.setInt(1, type);
       pstmt.setLong(2, skyId);
       rtn = pstmt.executeUpdate();
       if (rtn == 1)
         return true;
     }
     catch (Exception e) {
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
     return false;
   }
 
   public static void updatephonelog(long skyid, String phone, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("update xiyou_phone_bd_role_log set state = ? where skyid = ? and phone = ?");
       pstmt.setInt(1, state);
       pstmt.setLong(2, skyid);
       pstmt.setString(3, phone);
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
 
   public static boolean deleteRolePhoneBinging(long skyId)
   {
     int ret = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("delete from xiyou_phone_bd_role where skyid = ?");
       pstmt.setLong(1, skyId);
       ret = pstmt.executeUpdate();
       if (ret == 1) {
         pstmt = con.prepareStatement("delete from xiyou_phone_bd_role_log where skyid = ? and state = 0");
         pstmt.setLong(1, skyId);
         pstmt.executeUpdate();
         InnLogic.clearBingingPhoneInfoCache(skyId);
         return true;
       }
     } catch (Exception e) {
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
     return false;
   }
 
   public static int insertSendSms(String message, String phone) {
     int ret = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("insert into `cln_sms_send` (message , phone , creation_date) values (? ,? ,now())");
       pstmt.setString(1, Tools.getString_gbk_to_iso(message));
       pstmt.setString(2, phone);
       ret = pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -1;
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
     return ret;
   }
 
   public static boolean updatePhoneBDState(long skyId, String validation, int type) {
     int rtn = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("update xiyou_phone_bd_role set state = ? , validation = ? where skyid = ?");
       pstmt.setInt(1, type);
       pstmt.setString(2, validation);
       pstmt.setLong(3, skyId);
       rtn = pstmt.executeUpdate();
       if (rtn == 1)
         return true;
     }
     catch (Exception e) {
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
     return false;
   }
 
   public static boolean isBdPhone(String phone) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select id from xiyou_phone_bd_role where phone = ?");
       pstmt.setString(1, phone);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e)
     {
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
 
   public static int getPlayerBPhoneCount(long skyId) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 1;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select count(id) from xiyou_phone_bd_role_log where skyid = ? ");
       pstmt.setLong(1, skyId);
       rs = pstmt.executeQuery();
       if (rs.next())
         rtn = rs.getInt(1);
     }
     catch (Exception e) {
       rtn = -1;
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
     return rtn;
   }
 
   public static boolean hasBingPhonelog(long skyId, String phone) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select id from xiyou_phone_bd_role_log where skyid = ? and phone = ?");
       pstmt.setLong(1, skyId);
       pstmt.setString(2, phone);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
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
     catch (Exception localException12) {
     }
     return false;
   }
 
   public static int insertRolePhone(long skyId, String phone, String validation, int state, int statelog) {
     int ret = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("insert into `xiyou_phone_bd_role` (skyid , phone , validation , state , creation_date) values (?     , ?     , ?          , ?     ,  now())");
 
       pstmt.setLong(1, skyId);
       pstmt.setString(2, phone);
       pstmt.setString(3, validation);
       pstmt.setInt(4, state);
       ret = pstmt.executeUpdate();
       if ((ret == 1) && (statelog == 1)) {
         pstmt = con.prepareStatement("insert into `xiyou_phone_bd_role_log` (skyid , phone,state, creation_date) values (? , ? ,? ,now())");
         pstmt.setLong(1, skyId);
         pstmt.setString(2, phone);
         pstmt.setInt(3, 0);
         ret = pstmt.executeUpdate();
       }
     } catch (Exception e) {
       e.printStackTrace();
       return -1;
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
     return ret;
   }
 
   public static int updateRoleTlzState(int roleid, int state, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select state from xiyou_user_tlz_state  where roleid = " + roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         if (type == 0)
           pstmt = con.prepareStatement("update xiyou_user_tlz_state set state = ? , creation_date = now() where roleid =  ?");
         else {
           pstmt = con.prepareStatement("update xiyou_user_tlz_state set state" + type + " = ? , creation_date = now() where roleid =  ?");
         }
 
         pstmt.setInt(1, state);
         pstmt.setInt(2, roleid);
         rtn = pstmt.executeUpdate();
       } else {
         pstmt = con.prepareStatement("insert into xiyou_user_tlz_state (roleid , state , creation_date) values (? , ? , now())");
         pstmt.setInt(1, roleid);
         pstmt.setInt(2, state);
         rtn = pstmt.executeUpdate();
       }
     }
     catch (Exception e) {
       rtn = -1;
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
     return rtn;
   }
 
   public static int[] getRoleTlzState(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int[] info = new int[2];
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select state ,state1 from xiyou_user_tlz_state where roleid = " + roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         info[0] = rs.getInt("state");
         info[1] = rs.getInt("state1");
       }
     }
     catch (Exception e)
     {
       info[0] = 0;
       info[1] = 1;
       try
       {
         rs.close();
       }
       catch (Exception localException1) {
       }
       try {
         pstmt.close();
       }
       catch (Exception localException2) {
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
       }
       catch (Exception localException4) {
       }
       try {
         pstmt.close();
       }
       catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return info;
   }
 
   public static int updateShowOtherRoleHorseState(int roleid, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select state from xiyou_user_show_horse_state  where roleid = " + roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         pstmt = con.prepareStatement("update xiyou_user_show_horse_state set state = ? , creation_date = now() where roleid =  ?");
 
         pstmt.setInt(1, state);
         pstmt.setInt(2, roleid);
         rtn = pstmt.executeUpdate();
       } else {
         pstmt = con.prepareStatement("insert into xiyou_user_show_horse_state (roleid , state , creation_date) values (? , ? , now())");
         pstmt.setInt(1, roleid);
         pstmt.setInt(2, state);
         rtn = pstmt.executeUpdate();
       }
     }
     catch (Exception e) {
       rtn = -1;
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
     return rtn;
   }
 
   public static int[] getRoleShowPlayerHorseState(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int[] info = new int[2];
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select state  from xiyou_user_show_horse_state where roleid = " + roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         info[0] = rs.getInt("state");
       }
     }
     catch (Exception e)
     {
       info[0] = 0;
       info[1] = 1;
       try
       {
         rs.close();
       }
       catch (Exception localException1) {
       }
       try {
         pstmt.close();
       }
       catch (Exception localException2) {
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
       }
       catch (Exception localException4) {
       }
       try {
         pstmt.close();
       }
       catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return info;
   }
 
   public static ArrayList<PhoneBdLogs> getBingingPhoneLogs(long skyid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList phoneBdLogs = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select phone,creation_date from xiyou_phone_bd_role_log where skyid =? order by creation_date desc");
       pstmt.setLong(1, skyid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         PhoneBdLogs phoneBdLog = new PhoneBdLogs();
         phoneBdLog.setSkyid(skyid);
         phoneBdLog.setPhone(rs.getString("phone"));
         phoneBdLog.setCreate_time(rs.getTimestamp("creation_date").getTime());
         phoneBdLogs.add(phoneBdLog);
       }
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
     return phoneBdLogs;
   }
 
   public static long getSgUserIdByPhone(String phone)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     long sg_userId = 0L;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select skyid from xiyou_phone_bd_role where phone =  ?");
       pstmt.setString(1, phone);
       rs = pstmt.executeQuery();
       if (rs.next())
         sg_userId = rs.getLong("skyid");
     }
     catch (Exception e) {
       sg_userId = -1L;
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
     return sg_userId;
   }
 
   public static String[] getUserAccountByMerchatuser(long skyid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String[] strings = (String[])null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("select * from user where id = ?");
       pstmt.setLong(1, skyid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         strings = new String[2];
         strings[0] = rs.getString("phone");
         strings[1] = rs.getString("password");
       }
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
     return strings;
   }
 
   public static void insertPwdLog(long skyid, String phone) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("insert into user_pwd_log(skyid,phone,creation_date) values(?,?,now())");
       pstmt.setLong(1, skyid);
       pstmt.setString(2, phone);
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
       catch (Exception localException4) {
       }
     }
   }
 
   public static int getUserUpdateTimes(String phone) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select count(*) from user_pwd_log where phone = ? and TO_DAYS(now())= TO_DAYS(creation_date)");
       pstmt.setString(1, phone);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt("count(*)");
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
     return count;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.InnDAO
 * JD-Core Version:    0.6.2
 */