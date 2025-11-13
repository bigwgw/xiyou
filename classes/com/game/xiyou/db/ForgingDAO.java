 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ArmingMaterial;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.ForgeArming;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class ForgingDAO
 {
   public static String SELECT_SITE_FORGING = "select a.price,b.* from xiyou_site_forge as a,game_arming as b where a.site_id = ? and a.arming_id = b.id and b.typeid = ?";
   public static String SELECT_ARMING_MATERIAL = "select a.num,b.* from xiyou_arming_material as a,game_goods as b where a.arming_id = ? and a.material_id = b.id";
   public static String SELECT_SITE_FORGING_ARMING = "select a.price,b.* from xiyou_site_forge as a,game_arming as b where a.site_id = ? and a.arming_id = ? and a.arming_id = b.id";
   public static final String SELECT_USER_ARMING_LIST_BY_TYPE = "select B.id,C.name,C.base_id from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and (C.type_id=? or C.type_id=? ) and C.level=?";
 
   public static ForgeArming getSiteForgeArming(int siteid, int armingid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ForgeArming bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_FORGING_ARMING);
       pstmt.setInt(1, siteid);
       pstmt.setInt(2, armingid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new ForgeArming();
         bean.setForgeprice(rs.getInt("a.price"));
         bean.setTypeid(rs.getInt("b.typeid"));
         bean.setArmingid(rs.getInt("b.id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setPic(rs.getString("b.pic"));
         bean.setMoney(rs.getInt("b.money"));
         bean.setGrade(rs.getInt("b.grade"));
         bean.setMoneytype(rs.getInt("b.moneytype"));
         bean.setAtt_increment(rs.getInt("b.att_increment"));
         bean.setLuck_increment(rs.getInt("b.luck_increment"));
         bean.setAgi_increment(rs.getInt("b.agi_increment"));
         bean.setRebackmoney(rs.getInt("b.rebackmoney"));
         bean.setHead_rec_increment(rs.getInt("b.head_rec_increment"));
         bean.setBody_rec_increment(rs.getInt("b.body_rec_increment"));
         bean.setFoot_rec_increment(rs.getInt("b.foot_rec_increment"));
         bean.setBasicarming(rs.getInt("b.basicarming"));
         bean.setMake_ran(rs.getInt("make_ran"));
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
 
   public static ArrayList<ArmingMaterial> getArmingMaterial(int armingid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ARMING_MATERIAL);
       pstmt.setInt(1, armingid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         ArmingMaterial bean = new ArmingMaterial();
         bean.setNum(rs.getInt("a.num"));
         bean.setTypeid(rs.getInt("b.typeid"));
         bean.setGoodsid(rs.getInt("b.id"));
         bean.setState(rs.getInt("b.state"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setPic(rs.getString("b.pic"));
         bean.setMoney(rs.getInt("b.money"));
         bean.setAgi(rs.getInt("b.agi"));
         bean.setHp(rs.getInt("b.hp"));
         bean.setItf(rs.getInt("b.itf"));
         bean.setReback_money(rs.getInt("b.reback_money"));
         bean.setAllowmount(rs.getInt("b.allowmount"));
         bean.setPic(rs.getString("b.pic"));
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
 
   public static ArrayList<ForgeArming> getSiteForgeArmingList(int siteid, int armingtype) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_FORGING);
       pstmt.setInt(1, siteid);
       pstmt.setInt(2, armingtype);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         ForgeArming bean = new ForgeArming();
         bean.setForgeprice(rs.getInt("a.price"));
         bean.setTypeid(rs.getInt("b.typeid"));
         bean.setArmingid(rs.getInt("b.id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setPic(rs.getString("b.pic"));
         bean.setMoney(rs.getInt("b.money"));
         bean.setGrade(rs.getInt("b.grade"));
         bean.setMoneytype(rs.getInt("b.moneytype"));
         bean.setAtt_increment(rs.getInt("b.att_increment"));
         bean.setLuck_increment(rs.getInt("b.luck_increment"));
         bean.setAgi_increment(rs.getInt("b.agi_increment"));
         bean.setRebackmoney(rs.getInt("b.rebackmoney"));
         bean.setHead_rec_increment(rs.getInt("b.head_rec_increment"));
         bean.setBody_rec_increment(rs.getInt("b.body_rec_increment"));
         bean.setFoot_rec_increment(rs.getInt("b.foot_rec_increment"));
         bean.setBasicarming(rs.getInt("b.basicarming"));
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
 
   public static ArrayList<Arming_Bean> getUserArmingListbyLevel(int type1, int type2, int level, int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.id,C.name,C.base_id from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and (C.type_id=? or C.type_id=? ) and C.level=?");
 
       pstmt.setInt(1, userid);
       pstmt.setInt(2, type1);
       pstmt.setInt(3, type2);
       pstmt.setInt(4, level);
 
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.ForgingDAO
 * JD-Core Version:    0.6.2
 */