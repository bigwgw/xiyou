 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.HorseBean;
 import com.game.xiyou.bean.HorseType;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class HorseDAO
 {
   public static String PLAYER_HORSE_UPGRADE = "update xiyou_player_horse set lvl = ?,hp_p= lvl,mp_p=lvl,sp_p=lvl,ap_p=lvl where role_id = ? and id = ?";
   public static String UPDATE_PLAYER_HORSE_STATE_BY_RID = "update xiyou_player_horse set state = ? where role_id = ? and id = ?";
   public static String UPDATE_PLAYER_ALL_HORSE_STATE_BY_RID = "update xiyou_player_horse set state = ? where role_id = ?";
   public static String INCREATE_PLAYER_HORSE_EXP = "update xiyou_player_horse set exp = exp + ? where role_id = ? and id = ?";
   public static String UPDATE_PLYAER_HORSE_TYPE = "update xiyou_player_horse set horse_type = ? where role_id = ? and id = ?";
 
   public static String SELECT_PLAYER_HORSE_BY_STATE = "select a.*,b.name,b.img,b.typeid,b.descr from xiyou_player_horse as a,xiyou_horse as b where a.role_id = ? and a.state = ? and a.horse_type = b.id";
   public static String SELECT_PLAYER_HORSE_BY_ID = "select a.*,b.name,b.img,b.typeid,b.descr from xiyou_player_horse as a,xiyou_horse as b where a.role_id = ? and a.id = ? and a.horse_type = b.id";
   public static String SELECT_PLAYER_ALL_HORSE = "select a.*,b.name,b.img,b.typeid,b.descr from xiyou_player_horse as a,xiyou_horse as b where a.role_id = ? and a.horse_type = b.id";
 
   public static String SELECT_PLAYER_HORSE_BY_HORSETYPE = "select a.*,b.name,b.img,b.typeid,b.descr,b.role_type from xiyou_player_horse as a,xiyou_horse as b where a.role_id = ? and a.horse_type = ? and a.horse_type = b.id";
 
   public static String SELECT_PLAYER_VIP_HORSE = "select a.*,b.name,b.img,b.typeid,b.descr,b.role_type from xiyou_player_horse as a,xiyou_horse as b where a.role_id = ? and b.typeid = 2 and a.horse_type = b.id ";
   public static String SELECT_HORSE_TYPE_BY_ID = "select * from xiyou_horse where id = ?";
   public static String SELECT_HORSE_ALL_TYPE = "select * from xiyou_horse where typeid=? ORDER BY id";
   public static String SELECT_HORSE_ALL_TYPE1 = "select * from xiyou_horse ORDER BY id";
   public static String SELECT_HORSE_TYPE_BY_TYPEID = "select * from xiyou_horse where typeid = ?";
   public static String SELECT_HORSE_BY_ID = "select a.*,b.name,b.img,b.typeid,b.descr from xiyou_player_horse as a,xiyou_horse as b where a.id = ? and a.horse_type = b.id";
 
   public static String INSERT_PLAYER_HORSE = "insert into `xiyou_player_horse`(role_id,exp,lvl,hp_p,mp_p,ap_p,sp_p,state,horse_type,czl,creation_date)values(?,?,?,?,?,?,?,?,?,?,now())";
   public static String INSERT_HORSE_TRAINING_LOGS = "insert into xiyou_horse_training_logs(roleid,horseid,creation_date)values(?,?,now())";
   public static String SELECT_HORSE_TRAINING_COUNT = "select count(*) from xiyou_horse_training_logs where roleid = ? and horseid = ? and to_days(creation_date)=to_days(now())";
 
   public static int getHorseTrainingCount(int roleid, int horseid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(SELECT_HORSE_TRAINING_COUNT);
       ps.setInt(1, roleid);
       ps.setInt(2, horseid);
       rs = ps.executeQuery();
       if (rs.next())
         return rs.getInt(1);
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       try {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         ps.close();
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
       ps.close();
     } catch (Exception localException11) {
     }
     try {
       con.close();
     }
     catch (Exception localException12) {
     }
     return 0;
   }
 
   public static void insertHorseTrainingLogs(int roleid, int horseid) {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(INSERT_HORSE_TRAINING_LOGS);
       ps.setInt(1, roleid);
       ps.setInt(2, horseid);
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
       } catch (Exception localException4) {
       }
     }
   }
 
   public static ArrayList<HorseType> getHorseTypeByTypeid(int typeid) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(SELECT_HORSE_TYPE_BY_TYPEID);
       ps.setInt(1, typeid);
       rs = ps.executeQuery();
       while (rs.next()) {
         HorseType bean = new HorseType();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setImg(rs.getString("img"));
         bean.setHp_ini(rs.getInt("hp"));
         bean.setSp_ini(rs.getInt("sp"));
         bean.setAp_ini(rs.getInt("ap"));
         bean.setMp_ini(rs.getInt("mp"));
         bean.setCzl_ini(rs.getFloat("czl"));
         bean.setTypeid(rs.getInt("typeid"));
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
 
   public static ArrayList<HorseType> getHorseTypeList(int type)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(SELECT_HORSE_ALL_TYPE);
       ps.setInt(1, type);
       rs = ps.executeQuery();
       while (rs.next()) {
         HorseType bean = new HorseType();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setImg(rs.getString("img"));
         bean.setHp_ini(rs.getInt("hp"));
         bean.setSp_ini(rs.getInt("sp"));
         bean.setAp_ini(rs.getInt("ap"));
         bean.setMp_ini(rs.getInt("mp"));
         bean.setCzl_ini(rs.getFloat("czl"));
         bean.setTypeid(rs.getInt("typeid"));
         bean.setRole_type(rs.getInt("role_type"));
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
 
   public static ArrayList<HorseType> getHorseTypeList()
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(SELECT_HORSE_ALL_TYPE1);
       rs = ps.executeQuery();
       while (rs.next()) {
         HorseType bean = new HorseType();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setImg(rs.getString("img"));
         bean.setHp_ini(rs.getInt("hp"));
         bean.setSp_ini(rs.getInt("sp"));
         bean.setAp_ini(rs.getInt("ap"));
         bean.setMp_ini(rs.getInt("mp"));
         bean.setCzl_ini(rs.getFloat("czl"));
         bean.setTypeid(rs.getInt("typeid"));
         bean.setRole_type(rs.getInt("role_type"));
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
 
   public static HorseType getHorseType(int id) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HorseType bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(SELECT_HORSE_TYPE_BY_ID);
       ps.setInt(1, id);
       rs = ps.executeQuery();
       if (rs.next()) {
         bean = new HorseType();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setImg(rs.getString("img"));
         bean.setHp_ini(rs.getInt("hp"));
         bean.setSp_ini(rs.getInt("sp"));
         bean.setAp_ini(rs.getInt("ap"));
         bean.setMp_ini(rs.getInt("mp"));
         bean.setRole_type(rs.getInt("role_type"));
         bean.setCzl_ini(rs.getFloat("czl"));
         bean.setTypeid(rs.getInt("typeid"));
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
 
   public static ArrayList<HorseBean> getMyHorse(int roleid) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(SELECT_PLAYER_ALL_HORSE);
       ps.setInt(1, roleid);
       rs = ps.executeQuery();
       while (rs.next()) {
         HorseBean bean = new HorseBean();
         bean.setId(rs.getInt("id"));
         bean.setHorse_type(rs.getInt("horse_type"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setCzl(rs.getInt("czl"));
         bean.setState(rs.getInt("state"));
         bean.setTransform(rs.getInt("transform"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setTypeid(rs.getInt("typeid"));
         bean.setImg(rs.getString("img"));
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
 
   public static ArrayList<HorseBean> getMyHorseByState(int roleid, int state) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(SELECT_PLAYER_HORSE_BY_STATE);
       ps.setInt(1, roleid);
       ps.setInt(2, state);
       rs = ps.executeQuery();
       while (rs.next()) {
         HorseBean bean = new HorseBean();
         bean.setId(rs.getInt("id"));
         bean.setHorse_type(rs.getInt("horse_type"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setCzl(rs.getFloat("czl"));
         bean.setState(rs.getInt("state"));
         bean.setTransform(rs.getInt("transform"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setTypeid(rs.getInt("typeid"));
         bean.setImg(rs.getString("img"));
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
 
   public static HorseBean getMyHorseById(int roleid, int horseid) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HorseBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(SELECT_PLAYER_HORSE_BY_ID);
       ps.setInt(1, roleid);
       ps.setInt(2, horseid);
       rs = ps.executeQuery();
       if (rs.next()) {
         bean = new HorseBean();
         bean.setId(rs.getInt("id"));
         bean.setHorse_type(rs.getInt("horse_type"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setCzl(rs.getFloat("czl"));
         bean.setState(rs.getInt("state"));
         bean.setTransform(rs.getInt("transform"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setTypeid(rs.getInt("typeid"));
         bean.setImg(rs.getString("img"));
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
 
   public static HorseBean getHorseById(int horseid) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HorseBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(SELECT_HORSE_BY_ID);
       ps.setInt(1, horseid);
       rs = ps.executeQuery();
       if (rs.next()) {
         bean = new HorseBean();
         bean.setId(rs.getInt("id"));
         bean.setHorse_type(rs.getInt("horse_type"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setCzl(rs.getFloat("czl"));
         bean.setState(rs.getInt("state"));
         bean.setTransform(rs.getInt("transform"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setTypeid(rs.getInt("typeid"));
         bean.setImg(rs.getString("img"));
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
 
   public static HorseBean getMyHorseByHorseType(int roleid, int horsetype) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HorseBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(SELECT_PLAYER_HORSE_BY_HORSETYPE);
       ps.setInt(1, roleid);
       ps.setInt(2, horsetype);
       rs = ps.executeQuery();
       while (rs.next()) {
         bean = new HorseBean();
         bean.setId(rs.getInt("id"));
         bean.setHorse_type(rs.getInt("horse_type"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setCzl(rs.getFloat("czl"));
         bean.setState(rs.getInt("state"));
         bean.setTransform(rs.getInt("transform"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setTypeid(rs.getInt("typeid"));
         bean.setImg(rs.getString("img"));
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
 
   public static HorseBean getMyVIPHorse(int roleid) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HorseBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(SELECT_PLAYER_VIP_HORSE);
       ps.setInt(1, roleid);
       rs = ps.executeQuery();
       while (rs.next()) {
         bean = new HorseBean();
         bean.setId(rs.getInt("id"));
         bean.setHorse_type(rs.getInt("horse_type"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setCzl(rs.getFloat("czl"));
         bean.setState(rs.getInt("state"));
         bean.setTransform(rs.getInt("transform"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setTypeid(rs.getInt("typeid"));
         bean.setImg(rs.getString("img"));
         bean.setRole_type(rs.getInt("role_type"));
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
 
   public static void increateHorseExp(int roleid, int horseid, int exp) {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(INCREATE_PLAYER_HORSE_EXP);
       ps.setInt(1, exp);
       ps.setInt(2, roleid);
       ps.setInt(3, horseid);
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
       } catch (Exception localException4) {
       }
     }
   }
 
   public static void updateHorseType(int roleid, int horseid, int type) {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(UPDATE_PLYAER_HORSE_TYPE);
       ps.setInt(1, type);
       ps.setInt(2, roleid);
       ps.setInt(3, horseid);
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
       } catch (Exception localException4) {
       }
     }
   }
 
   public static void updateHorseState(int roleid, int state) {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(UPDATE_PLAYER_ALL_HORSE_STATE_BY_RID);
       ps.setInt(1, state);
       ps.setInt(2, roleid);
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
       } catch (Exception localException4) {
       }
     }
   }
 
   public static void horseUpgrade(int roleid, int horseid, int lvl) {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(PLAYER_HORSE_UPGRADE);
       ps.setInt(1, lvl);
       ps.setInt(2, roleid);
       ps.setInt(3, horseid);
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
       } catch (Exception localException4) {
       }
     }
   }
 
   public static void updateHorseState(int roleid, int id, int state) {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(UPDATE_PLAYER_HORSE_STATE_BY_RID);
       ps.setInt(1, state);
       ps.setInt(2, roleid);
       ps.setInt(3, id);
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
       } catch (Exception localException4) {
       }
     }
   }
 
   public static void insertHorse(int roleid, int exp, int lvl, int hp_p, int mp_p, int ap_p, int sp_p, int state, int horse_type, float czl) {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(INSERT_PLAYER_HORSE);
       ps.setInt(1, roleid);
       ps.setInt(2, exp);
       ps.setInt(3, lvl);
       ps.setInt(4, hp_p);
       ps.setInt(5, mp_p);
       ps.setInt(6, ap_p);
       ps.setInt(7, sp_p);
       ps.setInt(8, state);
       ps.setInt(9, horse_type);
       ps.setFloat(10, czl);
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
 
   public static boolean getMyShenShouHorse(int roleid, int typeid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select count(a.id) from xiyou_player_horse as a,xiyou_horse as b where a.horse_type = b.id and a.role_id=? and b.typeid=?");
       ps.setInt(1, roleid);
       ps.setInt(2, typeid);
       rs = ps.executeQuery();
       if (rs.next()) {
         if (rs.getInt(1) >= 4) {
           return false;
         }
         return true;
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         rs.close();
       } catch (Exception localException10) {
       }
       try {
         ps.close();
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
       ps.close();
     } catch (Exception localException14) {
     }
     try {
       con.close();
     }
     catch (Exception localException15) {
     }
     return true;
   }
 
   public static ArrayList<Integer> getMyShenShouTypeid(int roleid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select b.id from xiyou_player_horse as a,xiyou_horse as b where a.horse_type = b.id and a.role_id=? and b.typeid=3");
       ps.setInt(1, roleid);
       rs = ps.executeQuery();
       while (rs.next()) {
         int id = rs.getInt("b.id");
         if (id > 0)
           list.add(Integer.valueOf(id));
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
     return list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.HorseDAO
 * JD-Core Version:    0.6.2
 */