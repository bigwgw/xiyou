 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.SkillBean;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.Random;
 
 public class SkillDAO
 {
   public static String INSERT_INTO_USER_SKILL = "insert into xiyou_role_skill(roleid,skillid,creation_date)values(?,?,now())";
   public static String UPGRADE_USER_SKILL = "update xiyou_role_skill set lvl=lvl+1 where roleid=? and skillid=? ";
 
   public static String SELECT_USER_SKILL = "select a.*,b.* from xiyou_role_skill as a,xiyou_skill as b where a.roleid = ? and a.skillid = b.id order by a.priority limit ?,?";
   public static String SELECT_USER_SKILL_ALL = "select a.*,b.* from xiyou_role_skill as a,xiyou_skill as b where a.roleid = ? and a.skillid = b.id order by a.creation_date ";
 
   public static String SELECT_USER_SKILL_BY_SKILLID = "select a.*,b.* from xiyou_role_skill as a,xiyou_skill as b where a.roleid = ? and a.skillid = ? and a.skillid = b.id";
   public static String SELECT_SKILL_INFO = "select * from xiyou_skill where id = ?";
   public static String SELECT_SKILL_LIST_BY_ROLETYPE = "select * from xiyou_skill where typeid = ? order by id";
 
   public static String INCREATE_USER_SKILL_USECOUNT = "update xiyou_role_skill set proficiency = proficiency + ? where roleid = ? and skillid = ?";
   public static String UPDATE_USER_SKILL_EFFECTTYPE = "update xiyou_role_skill set effecttype = ?,lvl=?,proficiency=? where roleid = ? and skillid = ?";
   public static String UPDATE_ROLE_DEFAULT_SKILLL = "update xiyou_user_role set default_skill = ? where id = ?";
   public static String UPDATE_ROLE_DEFAULT_SKILLL_1 = "update xiyou_user_role set default_skill_1 = ? where id = ?";
 
   public static String INSERT_INTO_CORTEGE_SKILL = "insert into xiyou_cortege_skill(cortegeid,skillid,type,lvl,proficiency,creation_date) values(?,?,?,?,?,now())";
   public static String SELECT_CORTEGE_SKILL = "select a.*,b.* from xiyou_cortege_skill as a,xiyou_skill as b where a.cortegeid = ? and a.skillid = b.id order by a.creation_date desc limit ?,?";
   public static String SELECT_CORTEGE_SKILL_BY_SKILLID = "select a.*,b.* from xiyou_cortege_skill as a,xiyou_skill as b where a.cortegeid = ? and a.skillid = ? and a.skillid = b.id";
   public static String INCREATE_CORTEGE_SKILL_USECOUNT = "update xiyou_cortege_skill set proficiency = proficiency + ? where cortegeid = ? and skillid = ?";
   public static String UPDATE_CORTEGE_SKILL_EFFECTTYPE = "update xiyou_cortege_skill set effecttype = ?,lvl=?,proficiency=? where cortegeid = ? and skillid = ?";
 
   public static String SELECT_CORTEGE_SKILL_ID = "select a.*,b.* from xiyou_cortege_skill as a,xiyou_skill as b where a.cortegeid = ? and a.skillid = b.id order by a.creation_date ";
 
   public static String SELECT_NOMAL_CORTEGE_SKILL_ID = "select skillid from xiyou_cortege_skill where cortegeid=? ";
 
   public static String INCREATE_CORTEGE_SKILL_FOR_SORT5 = "insert into xiyou_cortege_skill(cortegeid,skillid,type,lvl,proficiency,creation_date) values(?,?,?,1,1000,now())";
   public static String INCREATE_CORTEGE_SKILL = "insert into xiyou_cortege_skill(cortegeid,skillid,type,lvl,proficiency,creation_date) values(?,?,?,1,0,now())";
 
   public static String CHANGE_CORTEGE_SKILL = "update  xiyou_cortege_skill set skillid=? ,lvl=1 ,proficiency=0,creation_date=now() where cortegeid=? ";
   public static String CHANGE_CORTEGE_SKILL2 = "update  xiyou_cortege_skill set skillid=? ,lvl=1 ,proficiency=0,creation_date=now() where cortegeid=? and skillid=?";
 
   public static String UPGRADE_CORTEGE_SKILL = "update  xiyou_cortege_skill set lvl=lvl+1 where cortegeid=?";
   public static String UPGRADE_CORTEGE_SKILL2 = "update  xiyou_cortege_skill set lvl=lvl+1 where cortegeid=? and skillid=?";
 
   public static String SELECT_NPC_SKILL_BY_SKILLID = "select a.*,b.* from xiyou_mission_npc_skill as a,xiyou_skill as b where a.npcid = ? and a.skillid = ? and a.skillid = b.id";
 
   public static String DELETE_USER_SKILL = "delete from xiyou_role_skill where roleid=? and skillid=?";
 
   public static String DELETE_CORTEGE_SKILL = "delete from xiyou_cortege_skill where cortegeid=? and skillid=?";
 
   public static String SELECT_USER_FIRST_SKILL = "select a.*,b.* from xiyou_role_skill as a,xiyou_skill as b where a.roleid = ? and a.skillid = b.id order by a.creation_date  limit 1";
   public static String SELECT_CORTEGE_FIRST_SKILL = "select a.*,b.* from xiyou_cortege_skill as a,xiyou_skill as b where a.cortegeid = ? and a.skillid = b.id order by a.creation_date  limit 1";
 
   public static boolean updatePlayerSkillEffectType(int roleid, int skillid, int effecttype, int lvl, int proficiency)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_USER_SKILL_EFFECTTYPE);
       pstmt.setInt(1, effecttype);
       pstmt.setInt(2, lvl);
       pstmt.setInt(3, proficiency);
       pstmt.setInt(4, roleid);
       pstmt.setInt(5, skillid);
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
 
   public static boolean updateCortegeSkillEffectType(int cortegeid, int skillid, int effecttype, int lvl, int proficiency) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CORTEGE_SKILL_EFFECTTYPE);
       pstmt.setInt(1, effecttype);
       pstmt.setInt(2, lvl);
       pstmt.setInt(3, proficiency);
       pstmt.setInt(4, cortegeid);
       pstmt.setInt(5, skillid);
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
 
   public static boolean updateRoleDefaultSkill(int roleid, int skillid, String sql) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, skillid);
       pstmt.setInt(2, roleid);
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
 
   public static boolean checkRoleSkillProficiency(int roleid, int skillid, int num) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_role_skill where roleid=" + roleid + " and skillid=" + skillid + " and proficiency>=" + num);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         return true;
       }
       return false;
     }
     catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException7) {
       }
       try {
         con.close();
       } catch (Exception localException8) {
       }
     }
   }
 
   public static boolean increateCortegeSkillUseCount(int cortegeid, int skillid, int count) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INCREATE_CORTEGE_SKILL_USECOUNT);
       pstmt.setInt(1, count);
       pstmt.setInt(2, cortegeid);
       pstmt.setInt(3, skillid);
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
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static UserSkill getCortegeSkillBySkillid(int cortegeid, int skillid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserSkill bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CORTEGE_SKILL_BY_SKILLID);
       pstmt.setInt(1, cortegeid);
       pstmt.setInt(2, skillid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new UserSkill();
         bean.setSkillid(rs.getInt("a.skillid"));
         bean.setEffecttype(rs.getInt("a.effecttype"));
         bean.setGrade(rs.getInt("a.lvl"));
         bean.setDate(rs.getString("a.creation_date"));
         bean.setUseCount(rs.getInt("a.proficiency"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setTypeid(rs.getInt("b.typeid"));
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
 
   public static UserSkill getCortegeSkillID(int cortegeid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserSkill bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CORTEGE_SKILL_ID);
       pstmt.setInt(1, cortegeid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new UserSkill();
         bean.setSkillid(rs.getInt("a.skillid"));
         bean.setEffecttype(rs.getInt("a.effecttype"));
         bean.setGrade(rs.getInt("a.lvl"));
         bean.setDate(rs.getString("a.creation_date"));
         bean.setUseCount(rs.getInt("a.proficiency"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setTypeid(rs.getInt("b.typeid"));
         bean.setEffect_side(rs.getInt("b.effect_side"));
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
 
   public static ArrayList<UserSkill> getCortegeAllSkill(int cortegeid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CORTEGE_SKILL_ID);
       pstmt.setInt(1, cortegeid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserSkill bean = new UserSkill();
         bean.setSkillid(rs.getInt("a.skillid"));
         bean.setEffecttype(rs.getInt("a.effecttype"));
         bean.setGrade(rs.getInt("a.lvl"));
         bean.setDate(rs.getString("a.creation_date"));
         bean.setUseCount(rs.getInt("a.proficiency"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setTypeid(rs.getInt("b.typeid"));
         bean.setEffect_side(rs.getInt("b.effect_side"));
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
 
   public static int getNomalCortegeSkillID(int cortegeid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_NOMAL_CORTEGE_SKILL_ID);
       pstmt.setInt(1, cortegeid);
       rs = pstmt.executeQuery();
       if (rs.next())
         id = rs.getInt("skillid");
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
     return id;
   }
 
   public static ArrayList<UserSkill> getCortegeSkill(int cortegeid, int begin, int lenght) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CORTEGE_SKILL);
       pstmt.setInt(1, cortegeid);
       pstmt.setInt(2, begin * lenght);
       pstmt.setInt(3, lenght);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserSkill bean = new UserSkill();
         bean.setSkillid(rs.getInt("a.skillid"));
         bean.setEffecttype(rs.getInt("a.effecttype"));
         bean.setGrade(rs.getInt("a.lvl"));
         bean.setDate(rs.getString("a.creation_date"));
         bean.setUseCount(rs.getInt("a.proficiency"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setTypeid(rs.getInt("b.typeid"));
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
 
   public static SkillBean getSkillInfo(int skillid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SkillBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SKILL_INFO);
       pstmt.setInt(1, skillid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SkillBean();
         bean.setSkillid(rs.getInt("id"));
         bean.setTypeid(rs.getInt("typeid"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setShortname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("shortname")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setPic(rs.getString("pic"));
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
 
   public static ArrayList<SkillBean> getSkilllistByRoleType(int typeid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     SkillBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SKILL_LIST_BY_ROLETYPE);
       pstmt.setInt(1, typeid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new SkillBean();
         bean.setSkillid(rs.getInt("id"));
         bean.setTypeid(rs.getInt("typeid"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setPic(rs.getString("pic"));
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
 
   public static ArrayList<SkillBean> getSkilllistById(int typeid, int sex, int roletype)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     SkillBean bean = null;
     String sql = new String();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if ((typeid == 1) && (sex == 1)) {
         if (roletype > 10)
           sql = "select * from xiyou_skill where id in(1,7,10)";
         else {
           sql = "select * from xiyou_skill where id in(1,15,10)";
         }
       }
       if ((typeid == 1) && (sex == 0)) {
         if (roletype > 10)
           sql = "select * from xiyou_skill where id in(1,7,9)";
         else {
           sql = "select * from xiyou_skill where id in(1,15,9)";
         }
       }
       if ((typeid == 2) && (sex == 1)) {
         if (roletype > 10)
           sql = "select * from xiyou_skill where id in(5,16,11)";
         else {
           sql = "select * from xiyou_skill where id in(5,6,11)";
         }
       }
       if ((typeid == 2) && (sex == 0)) {
         if (roletype > 10)
           sql = "select * from xiyou_skill where id in(5,16,12)";
         else {
           sql = "select * from xiyou_skill where id in(5,6,12)";
         }
       }
       if ((typeid == 3) && (sex == 1)) {
         sql = "select * from xiyou_skill where id in(8,3,13)";
       }
 
       if ((typeid == 3) && (sex == 0)) {
         sql = "select * from xiyou_skill where id in(8,3,14)";
       }
       pstmt = con.prepareStatement(sql);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new SkillBean();
         bean.setSkillid(rs.getInt("id"));
         bean.setTypeid(rs.getInt("typeid"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setPic(rs.getString("pic"));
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
 
   public static String ChenageZhuanzhiCortegeRoleType(int user_id, int cortegeid) {
     Connection con = null;
     String str = new String();
     PreparedStatement pstmt = null;
     CortegeBean cortege = CortegeLogic.getMyCortege(user_id, cortegeid);
     if (cortege == null) {
       return "您没有这个仙宠!";
     }
     if (cortege.getRoletype() < 10)
       return "您的仙宠不是转职仙宠,不能换职业!";
     try
     {
       int newroletype = 0;
       String newrolename = new String();
       if (cortege.getRoletype() == 11) {
         newroletype = 12;
         newrolename = "仙人";
       }
       if (cortege.getRoletype() == 12) {
         newroletype = 13;
         newrolename = "妖魔";
       }
       if (cortege.getRoletype() == 13) {
         newroletype = 11;
         newrolename = "佛门";
       }
       if (cortege.getRoletype() == 21) {
         newroletype = 22;
         newrolename = "仙人";
       }
       if (cortege.getRoletype() == 22) {
         newroletype = 23;
         newrolename = "妖魔";
       }
       if (cortege.getRoletype() == 23) {
         newroletype = 21;
         newrolename = "佛门";
       }
       if (cortege.getRoletype() == 31) {
         newroletype = 32;
         newrolename = "仙人";
       }
       if (cortege.getRoletype() == 32) {
         newroletype = 33;
         newrolename = "妖魔";
       }
       if (cortege.getRoletype() == 33) {
         newroletype = 31;
         newrolename = "佛门";
       }
 
       if (cortege.getRoletype() == 111) {
         newroletype = 112;
         newrolename = "仙人";
       }
       if (cortege.getRoletype() == 112) {
         newroletype = 113;
         newrolename = "妖魔";
       }
       if (cortege.getRoletype() == 113) {
         newroletype = 111;
         newrolename = "佛门";
       }
       if (cortege.getRoletype() == 121) {
         newroletype = 122;
         newrolename = "仙人";
       }
       if (cortege.getRoletype() == 122) {
         newroletype = 123;
         newrolename = "妖魔";
       }
       if (cortege.getRoletype() == 123) {
         newroletype = 121;
         newrolename = "佛门";
       }
       if (cortege.getRoletype() == 131) {
         newroletype = 132;
         newrolename = "仙人";
       }
       if (cortege.getRoletype() == 132) {
         newroletype = 133;
         newrolename = "妖魔";
       }
       if (cortege.getRoletype() == 133) {
         newroletype = 131;
         newrolename = "佛门";
       }
 
       if (cortege.getRoletype() == 211) {
         newroletype = 212;
         newrolename = "仙人";
       }
       if (cortege.getRoletype() == 212) {
         newroletype = 213;
         newrolename = "妖魔";
       }
       if (cortege.getRoletype() == 213) {
         newroletype = 211;
         newrolename = "佛门";
       }
       if (cortege.getRoletype() == 221) {
         newroletype = 222;
         newrolename = "仙人";
       }
       if (cortege.getRoletype() == 222) {
         newroletype = 223;
         newrolename = "妖魔";
       }
       if (cortege.getRoletype() == 223) {
         newroletype = 221;
         newrolename = "佛门";
       }
       if (cortege.getRoletype() == 231) {
         newroletype = 232;
         newrolename = "仙人";
       }
       if (cortege.getRoletype() == 232) {
         newroletype = 233;
         newrolename = "妖魔";
       }
       if (cortege.getRoletype() == 233) {
         newroletype = 231;
         newrolename = "佛门";
       }
       if (cortege.getRoletype() == 311) {
         newroletype = 312;
         newrolename = "仙人";
       }
       if (cortege.getRoletype() == 312) {
         newroletype = 313;
         newrolename = "妖魔";
       }
       if (cortege.getRoletype() == 313) {
         newroletype = 311;
         newrolename = "佛门";
       }
       if (cortege.getRoletype() == 321) {
         newroletype = 322;
         newrolename = "仙人";
       }
       if (cortege.getRoletype() == 322) {
         newroletype = 323;
         newrolename = "妖魔";
       }
       if (cortege.getRoletype() == 323) {
         newroletype = 321;
         newrolename = "佛门";
       }
       if (cortege.getRoletype() == 331) {
         newroletype = 332;
         newrolename = "仙人";
       }
       if (cortege.getRoletype() == 332) {
         newroletype = 333;
         newrolename = "妖魔";
       }
       if (cortege.getRoletype() == 333) {
         newroletype = 331;
         newrolename = "佛门";
       }
 
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_player_cortege  set roletype=" + newroletype + " where id=" + cortegeid);
       pstmt.executeUpdate();
       pstmt = con.prepareStatement("delete from xiyou_cortege_skill   where cortegeid=" + cortegeid);
       pstmt.executeUpdate();
       return "您的仙宠已经成功转换成" + newrolename + "职业!";
     }
     catch (Exception e)
     {
       String str1;
       e.printStackTrace();
       return str;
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
   }
 
   public static String increateCortegeSkill(int user_id, int cortegeid)
   {
     Connection con = null;
     String str = new String();
     PreparedStatement pstmt = null;
     CortegeBean cortege = CortegeLogic.getMyCortege(user_id, cortegeid);
     if (cortege == null) {
       return "您没有这个仙宠!";
     }
     if (cortege.getLvl() < 10) {
       return "您的仙宠不到10级,不能学习战斗技能!";
     }
     UserSkill skillbean = getCortegeSkillID(cortege.getId());
     if (skillbean != null) {
       return "您的仙宠已经学到" + skillbean.getName() + "了!";
     }
 
     int sort = cortege.getSort();
     if (sort == 5) {
       return "普通仙宠不能学习技能!";
     }
 
     int skillnum = 0;
     int randnum = new Random().nextInt(9) + 1;
     if (cortege.getSex() == 0) {
       if (randnum == 1) {
         skillnum = 1;
       }
       if (randnum == 2) {
         skillnum = 3;
       }
       if (randnum == 3) {
         skillnum = 5;
       }
       if (randnum == 4) {
         skillnum = 6;
       }
       if (randnum == 5) {
         skillnum = 15;
       }
       if (randnum == 6) {
         skillnum = 8;
       }
       if (randnum == 7) {
         skillnum = 9;
       }
       if (randnum == 8) {
         skillnum = 12;
       }
       if (randnum == 9)
         skillnum = 14;
     }
     else {
       if (randnum == 1) {
         skillnum = 1;
       }
       if (randnum == 2) {
         skillnum = 3;
       }
       if (randnum == 3) {
         skillnum = 5;
       }
       if (randnum == 4) {
         skillnum = 6;
       }
       if (randnum == 5) {
         skillnum = 15;
       }
       if (randnum == 6) {
         skillnum = 8;
       }
       if (randnum == 7) {
         skillnum = 10;
       }
       if (randnum == 8) {
         skillnum = 11;
       }
       if (randnum == 9) {
         skillnum = 13;
       }
     }
 
     SkillBean sb = getSkillInfo(skillnum);
     String rolestr = new String();
     if (sb.getTypeid() == 1) {
       rolestr = "他现在的职业是佛门";
     }
     if (sb.getTypeid() == 2) {
       rolestr = "此技能会有降低仙宠战斗速度10%的负面效果,他现在的职业是仙人";
     }
     if (sb.getTypeid() == 3) {
       rolestr = "他现在的职业是妖魔";
     }
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (cortege.getSort() == 5)
         pstmt = con.prepareStatement(INCREATE_CORTEGE_SKILL_FOR_SORT5);
       else {
         pstmt = con.prepareStatement(INCREATE_CORTEGE_SKILL);
       }
       pstmt.setInt(1, cortegeid);
       pstmt.setInt(2, skillnum);
       pstmt.setInt(3, 1);
       pstmt.executeUpdate();
       pstmt = con.prepareStatement("update xiyou_player_cortege  set roletype=" + sb.getTypeid() + " where id=" + cortegeid);
       pstmt.executeUpdate();
       SkillLogic.terminateCortegeBySkillLid(cortegeid, skillnum);
       return "您的仙宠" + cortege.getName() + "成功学到了[" + sb.getName() + "]," + rolestr + ",以后在战斗中使用会增加熟练度!";
     }
     catch (Exception e)
     {
       String str1;
       e.printStackTrace();
       return str;
     } finally {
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
 
   public static String increateCortegeSkillNew(int user_id, int cortegeid, int skillid) {
     Connection con = null;
     String str = new String();
     PreparedStatement pstmt = null;
     CortegeBean cortege = CortegeLogic.getMyCortege(user_id, cortegeid);
     if (cortege == null) {
       return "您没有这个仙宠!";
     }
     if (cortege.getLvl() < 10) {
       return "您的仙宠不到10级,不能学习战斗技能!";
     }
     UserSkill skillbean = getCortegeSkillID(cortege.getId());
     if (skillbean != null) {
       return "您的仙宠已经学到" + skillbean.getName() + "了!";
     }
 
     SkillBean sb = getSkillInfo(skillid);
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (cortege.getSort() == 5)
         pstmt = con.prepareStatement(INCREATE_CORTEGE_SKILL_FOR_SORT5);
       else {
         pstmt = con.prepareStatement(INCREATE_CORTEGE_SKILL);
       }
       pstmt.setInt(1, cortegeid);
       pstmt.setInt(2, skillid);
       pstmt.setInt(3, 1);
       pstmt.executeUpdate();
 
       SkillLogic.terminateCortegeBySkillLid(cortegeid, skillid);
       return "您的仙宠" + cortege.getName() + "成功学到了[" + sb.getName() + "],以后在战斗中使用会增加熟练度!";
     }
     catch (Exception e)
     {
       String str1;
       e.printStackTrace();
       return str;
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
   }
 
   public static String increateCortegeSkillByRole(int user_id, int cortegeid) {
     Connection con = null;
     String str = new String();
     PreparedStatement pstmt = null;
     CortegeBean cortege = CortegeLogic.getMyCortege(user_id, cortegeid);
     if (cortege == null) {
       return "您没有这个仙宠!";
     }
     if (cortege.getLvl() < 10) {
       return "您的仙宠不到10级,不能学习战斗技能!";
     }
     if (cortege.getRoletype() < 10) {
       return "您的仙宠不是转职仙宠,请重新选择!";
     }
 
     int randnum = 0;
     int skillnum = 0;
     int role = cortege.getRoletype() % 10;
     ArrayList list = SkillLogic.getCortegeAllSkill(cortege.getId());
     if (cortege.getRoletype() < 10) {
       if (list.size() >= 1)
         return "您的仙宠已经拥有1个战斗技能了,不能学习新的技能了!";
     }
     else if (cortege.getRoletype() < 100) {
       if (list.size() >= 2) {
         return "您的转职仙宠已经拥有2个战斗技能了,不能学习新的技能了!";
       }
     }
     else if (list.size() >= 3) {
       return "您的转职仙宠已经拥有3个战斗技能了,不能学习新的技能了!";
     }
 
     if (list.size() == 1) {
       UserSkill us = (UserSkill)list.get(0);
       if (cortege.getSex() == 0) {
         if (role == 1) {
           while ((skillnum == us.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 1;
             if (randnum == 2)
               skillnum = 7;
             if (randnum == 3)
               skillnum = 9;
             if (randnum == 4)
               skillnum = 15;
           }
         }
         if (role == 3) {
           while ((skillnum == us.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 3;
             if (randnum == 2)
               skillnum = 8;
             if (randnum == 3)
               skillnum = 14;
             if (randnum == 4)
               skillnum = 17;
           }
         }
         if (role == 2)
           while ((skillnum == us.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 5;
             if (randnum == 2)
               skillnum = 6;
             if (randnum == 3)
               skillnum = 12;
             if (randnum == 4)
               skillnum = 16;
           }
       }
       else
       {
         if (role == 1) {
           while ((skillnum == us.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 1;
             if (randnum == 2)
               skillnum = 7;
             if (randnum == 3)
               skillnum = 10;
             if (randnum == 4)
               skillnum = 15;
           }
         }
         if (role == 3) {
           while ((skillnum == us.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 3;
             if (randnum == 2)
               skillnum = 8;
             if (randnum == 3)
               skillnum = 13;
             if (randnum == 4)
               skillnum = 17;
           }
         }
         if (role == 2) {
           while ((skillnum == us.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 5;
             if (randnum == 2)
               skillnum = 6;
             if (randnum == 3)
               skillnum = 11;
             if (randnum == 4) {
               skillnum = 16;
             }
           }
         }
       }
     }
 
     if (list.size() == 2) {
       UserSkill us = (UserSkill)list.get(0);
       if (cortege.getSex() == 0) {
         if (role == 1) {
           while ((skillnum == us.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 1;
             if (randnum == 2)
               skillnum = 7;
             if (randnum == 3)
               skillnum = 9;
             if (randnum == 4)
               skillnum = 15;
           }
         }
         if (role == 3) {
           while ((skillnum == us.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 3;
             if (randnum == 2)
               skillnum = 8;
             if (randnum == 3)
               skillnum = 14;
             if (randnum == 4)
               skillnum = 17;
           }
         }
         if (role == 2)
           while ((skillnum == us.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 5;
             if (randnum == 2)
               skillnum = 6;
             if (randnum == 3)
               skillnum = 12;
             if (randnum == 4)
               skillnum = 16;
           }
       }
       else
       {
         if (role == 1) {
           while ((skillnum == us.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 1;
             if (randnum == 2)
               skillnum = 7;
             if (randnum == 3)
               skillnum = 10;
             if (randnum == 4)
               skillnum = 15;
           }
         }
         if (role == 3) {
           while ((skillnum == us.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 3;
             if (randnum == 2)
               skillnum = 8;
             if (randnum == 3)
               skillnum = 13;
             if (randnum == 4)
               skillnum = 17;
           }
         }
         if (role == 2) {
           while ((skillnum == us.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 5;
             if (randnum == 2)
               skillnum = 6;
             if (randnum == 3)
               skillnum = 11;
             if (randnum == 4)
               skillnum = 16;
           }
         }
       }
       us1 = (UserSkill)list.get(1);
       if (cortege.getSex() == 0) {
         if (role == 1) {
           while ((skillnum == us1.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 1;
             if (randnum == 2)
               skillnum = 7;
             if (randnum == 3)
               skillnum = 9;
             if (randnum == 4)
               skillnum = 15;
           }
         }
         if (role == 3) {
           while ((skillnum == us1.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 3;
             if (randnum == 2)
               skillnum = 8;
             if (randnum == 3)
               skillnum = 14;
             if (randnum == 4)
               skillnum = 17;
           }
         }
         if (role == 2)
           while ((skillnum == us1.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 5;
             if (randnum == 2)
               skillnum = 6;
             if (randnum == 3)
               skillnum = 12;
             if (randnum == 4)
               skillnum = 16;
           }
       }
       else
       {
         if (role == 1) {
           while ((skillnum == us1.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 1;
             if (randnum == 2)
             {
               skillnum = 7;
             }if (randnum == 3)
               skillnum = 10;
             if (randnum == 4)
               skillnum = 15;
           }
         }
         if (role == 3) {
           while ((skillnum == us1.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 3;
             if (randnum == 2)
               skillnum = 8;
             if (randnum == 3)
               skillnum = 13;
             if (randnum == 4)
               skillnum = 17;
           }
         }
         if (role == 2) {
           while ((skillnum == us1.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 5;
             if (randnum == 2)
               skillnum = 6;
             if (randnum == 3)
               skillnum = 11;
             if (randnum == 4) {
               skillnum = 16;
             }
           }
         }
       }
 
     }
 
     if (list.size() == 0) {
       if (cortege.getSex() == 0) {
         if (role == 1) {
           randnum = new Random().nextInt(4) + 1;
           if (randnum == 1)
             skillnum = 1;
           if (randnum == 2)
             skillnum = 7;
           if (randnum == 3)
             skillnum = 9;
           if (randnum == 4)
             skillnum = 15;
         }
         if (role == 3) {
           randnum = new Random().nextInt(4) + 1;
           if (randnum == 1)
             skillnum = 3;
           if (randnum == 2)
             skillnum = 8;
           if (randnum == 3)
             skillnum = 14;
           if (randnum == 4)
             skillnum = 17;
         }
         if (role == 2) {
           randnum = new Random().nextInt(4) + 1;
           if (randnum == 1)
             skillnum = 5;
           if (randnum == 2)
             skillnum = 6;
           if (randnum == 3)
             skillnum = 12;
           if (randnum == 4)
             skillnum = 16;
         }
       }
       else {
         if (role == 1) {
           randnum = new Random().nextInt(4) + 1;
           if (randnum == 1)
             skillnum = 1;
           if (randnum == 2)
             skillnum = 7;
           if (randnum == 3)
             skillnum = 10;
           if (randnum == 4)
             skillnum = 15;
         }
         if (role == 3) {
           randnum = new Random().nextInt(4) + 1;
           if (randnum == 1)
             skillnum = 3;
           if (randnum == 2)
             skillnum = 8;
           if (randnum == 3)
             skillnum = 13;
           if (randnum == 4)
             skillnum = 17;
         }
         if (role == 2) {
           randnum = new Random().nextInt(4) + 1;
           if (randnum == 1)
             skillnum = 5;
           if (randnum == 2)
             skillnum = 6;
           if (randnum == 3)
             skillnum = 11;
           if (randnum == 4) {
             skillnum = 16;
           }
         }
       }
     }
     try
     {
       SkillBean sb = getSkillInfo(skillnum);
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (cortege.getSort() == 5)
         pstmt = con.prepareStatement(INCREATE_CORTEGE_SKILL_FOR_SORT5);
       else {
         pstmt = con.prepareStatement(INCREATE_CORTEGE_SKILL);
       }
       pstmt.setInt(1, cortegeid);
       pstmt.setInt(2, skillnum);
       pstmt.setInt(3, 1);
       pstmt.executeUpdate();
 
       SkillLogic.terminateCortegeBySkillLid(cortegeid, randnum);
 
       return "您的转职仙宠" + cortege.getName() + "成功学到了[" + sb.getName() + "],以后在战斗中使用会增加熟练度!";
     }
     catch (Exception e)
     {
       String str1;
       e.printStackTrace();
       return str;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close(); } catch (Exception localException6) {
       }
     }
     throw us1;
   }
 
   public static String increateCortegeSecondSkill(int user_id, int cortegeid)
   {
     Connection con = null;
     String str = new String();
     PreparedStatement pstmt = null;
     CortegeBean cortege = CortegeLogic.getMyCortege(user_id, cortegeid);
     if (cortege == null) {
       return "您没有这个仙宠!";
     }
     if (cortege.getLvl() < 10) {
       return "您的仙宠不到10级,不能学习战斗技能!";
     }
     int is2zhuan = User.getTransformTimes(cortege.getRoletype());
     if (is2zhuan == 0) {
       return "您的仙宠没有转职,不能学习第二个技能!";
     }
 
     UserSkill skillbean = getCortegeSkillID(cortege.getId());
 
     int skillnum = 0;
     int randnum = 0;
     while ((skillnum == skillbean.getSkillid()) || (skillnum == 0)) {
       randnum = new Random().nextInt(9) + 1;
       if (cortege.getSex() == 0) {
         if (randnum == 1) {
           skillnum = 1;
         }
         if (randnum == 2) {
           skillnum = 3;
         }
         if (randnum == 3) {
           skillnum = 5;
         }
         if (randnum == 4) {
           skillnum = 6;
         }
         if (randnum == 5) {
           skillnum = 7;
         }
         if (randnum == 6) {
           skillnum = 8;
         }
         if (randnum == 7) {
           skillnum = 9;
         }
         if (randnum == 8) {
           skillnum = 12;
         }
         if (randnum == 9)
           skillnum = 14;
       }
       else {
         if (randnum == 1) {
           skillnum = 1;
         }
         if (randnum == 2) {
           skillnum = 3;
         }
         if (randnum == 3) {
           skillnum = 5;
         }
         if (randnum == 4) {
           skillnum = 6;
         }
         if (randnum == 5) {
           skillnum = 7;
         }
         if (randnum == 6) {
           skillnum = 8;
         }
         if (randnum == 7) {
           skillnum = 10;
         }
         if (randnum == 8) {
           skillnum = 11;
         }
         if (randnum == 9) {
           skillnum = 13;
         }
       }
     }
 
     SkillBean sb = getSkillInfo(skillnum);
     String rolestr = new String();
     if (sb.getTypeid() == 1) {
       rolestr = "他现在的职业是佛门";
     }
     if (sb.getTypeid() == 2) {
       rolestr = "此技能会有降低仙宠战斗速度10%的负面效果,他现在的职业是仙人";
     }
     if (sb.getTypeid() == 3) {
       rolestr = "他现在的职业是妖魔";
     }
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (cortege.getSort() == 5)
         pstmt = con.prepareStatement(INCREATE_CORTEGE_SKILL_FOR_SORT5);
       else {
         pstmt = con.prepareStatement(INCREATE_CORTEGE_SKILL);
       }
       pstmt.setInt(1, cortegeid);
       pstmt.setInt(2, skillnum);
       pstmt.setInt(3, 1);
       pstmt.executeUpdate();
       pstmt = con.prepareStatement("update xiyou_player_cortege  set roletype=" + sb.getTypeid() + " where id=" + cortegeid);
       pstmt.executeUpdate();
       SkillLogic.terminateCortegeBySkillLid(cortegeid, skillnum);
       return "您的仙宠" + cortege.getName() + "成功学到了[" + sb.getName() + "]," + rolestr + ",以后在战斗中使用会增加熟练度!";
     }
     catch (Exception e)
     {
       String str1;
       e.printStackTrace();
       return str;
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
   }
 
   public static boolean insertCortegeSkill(int cortegeid, int skillid, int type, int lvl, int pro)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_INTO_CORTEGE_SKILL);
       pstmt.setInt(1, cortegeid);
       pstmt.setInt(2, skillid);
       pstmt.setInt(3, type);
       pstmt.setInt(4, lvl);
       pstmt.setInt(5, pro);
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
 
   public static String changeCortegeSkill(int user_id, int cortegeid)
   {
     int need_gold = 5;
     if (SanGuoUtil.isTK()) {
       need_gold = 50;
     }
 
     Connection con = null;
     String str = new String();
     PreparedStatement pstmt = null;
     int skillid = 0;
     if (TempLogic.getUserGold(user_id) < need_gold) {
       return "您没有" + need_gold + "个金砖,不能重新学习技能!";
     }
     CortegeBean cortege = CortegeLogic.getMyCortege(user_id, cortegeid);
     if (cortege == null) {
       return "您没有这个仙宠!";
     }
     if (cortege.getLvl() < 10) {
       return "您的仙宠不到10级,不能学习战斗技能!";
     }
     UserSkill skillbean = getCortegeSkillID(cortege.getId());
     if (skillbean != null) {
       skillid = skillbean.getSkillid();
     }
 
     int skillnum = 0;
     while ((skillnum == 0) || (skillnum == skillid)) {
       int randnum = new Random().nextInt(9) + 1;
       if (cortege.getSex() == 0) {
         if (randnum == 1) {
           skillnum = 1;
         }
         if (randnum == 2) {
           skillnum = 3;
         }
         if (randnum == 3) {
           skillnum = 5;
         }
         if (randnum == 4) {
           skillnum = 6;
         }
         if (randnum == 5) {
           skillnum = 15;
         }
         if (randnum == 6) {
           skillnum = 8;
         }
         if (randnum == 7) {
           skillnum = 9;
         }
         if (randnum == 8) {
           skillnum = 12;
         }
         if (randnum == 9)
           skillnum = 14;
       }
       else {
         if (randnum == 1) {
           skillnum = 1;
         }
         if (randnum == 2) {
           skillnum = 3;
         }
         if (randnum == 3) {
           skillnum = 5;
         }
         if (randnum == 4) {
           skillnum = 6;
         }
         if (randnum == 5) {
           skillnum = 15;
         }
         if (randnum == 6) {
           skillnum = 8;
         }
         if (randnum == 7) {
           skillnum = 10;
         }
         if (randnum == 8) {
           skillnum = 11;
         }
         if (randnum == 9) {
           skillnum = 13;
         }
       }
     }
 
     SkillBean sb = getSkillInfo(skillnum);
     String rolestr = new String();
     if (sb.getTypeid() == 1) {
       rolestr = "他现在的职业是佛门";
     }
     if (sb.getTypeid() == 2) {
       rolestr = "此技能会有降低仙宠战斗速度10%的负面效果,他现在的职业是仙人";
     }
     if (sb.getTypeid() == 3)
       rolestr = "他现在的职业是妖魔";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(CHANGE_CORTEGE_SKILL);
       pstmt.setInt(1, skillnum);
       pstmt.setInt(2, cortegeid);
       pstmt.executeUpdate();
 
       pstmt = con.prepareStatement("update xiyou_player_cortege  set roletype=" + sb.getTypeid() + " where id=" + cortegeid);
       pstmt.executeUpdate();
       TempLogic.userAddGold(user_id, 0 - need_gold, 17, 0, 0);
       SkillLogic.terminateCortegeBySkillLid(cortegeid, skillnum);
       return "您的仙宠" + cortege.getName() + "成功重新学到了[" + sb.getName() + "]," + rolestr + ",以后在战斗中使用会增加熟练度!";
     }
     catch (Exception e)
     {
       String str1;
       e.printStackTrace();
       return str;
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
   }
 
   public static String changeCortegeSkillByRole(int user_id, int cortegeid, int old_skillid)
   {
     int need_gold = 5;
     if (SanGuoUtil.isTK()) {
       need_gold = 50;
     }
 
     Connection con = null;
     String str = new String();
     PreparedStatement pstmt = null;
     int skillid = 0;
     if (TempLogic.getUserGold(user_id) < need_gold) {
       return "您没有" + need_gold + "个金砖,不能重新学习技能!";
     }
     CortegeBean cortege = CortegeLogic.getMyCortege(user_id, cortegeid);
     if (cortege == null) {
       return "您没有这个仙宠!";
     }
     if (cortege.getLvl() < 10) {
       return "您的仙宠不到10级,不能学习战斗技能!";
     }
     ArrayList list = SkillLogic.getCortegeAllSkill(cortege.getId());
     int role = cortege.getRoletype() % 10;
     int skillnum = 0;
     UserSkill us3;
     if (list.size() == 2) {
       UserSkill us = (UserSkill)list.get(0);
       UserSkill us2 = (UserSkill)list.get(1);
       int randnum = new Random().nextInt(3) + 1;
       if (cortege.getSex() == 0) {
         if (role == 1) {
           while ((skillnum == us.getSkillid()) || (skillnum == us2.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 1;
             if (randnum == 2)
               skillnum = 7;
             if (randnum == 3)
               skillnum = 9;
             if (randnum == 4)
               skillnum = 15;
           }
         }
         if (role == 3) {
           while ((skillnum == us.getSkillid()) || (skillnum == us2.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 3;
             if (randnum == 2)
               skillnum = 8;
             if (randnum == 3)
               skillnum = 14;
             if (randnum == 4)
               skillnum = 17;
           }
         }
         if (role == 2) {
           while ((skillnum == us.getSkillid()) || (skillnum == us2.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 5;
             if (randnum == 2)
               skillnum = 6;
             if (randnum == 3)
               skillnum = 12;
             if (randnum == 4)
               skillnum = 16;
           }
         }
       }
       else
       {
         if (role == 1) {
           while ((skillnum == us.getSkillid()) || (skillnum == us2.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 1;
             if (randnum == 2)
               skillnum = 7;
             if (randnum == 3)
               skillnum = 10;
             if (randnum == 4)
               skillnum = 15;
           }
         }
         if (role == 3) {
           while ((skillnum == us.getSkillid()) || (skillnum == us2.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 3;
             if (randnum == 2)
               skillnum = 8;
             if (randnum == 3)
               skillnum = 13;
             if (randnum == 4)
               skillnum = 17;
           }
         }
         if (role == 2)
           while ((skillnum == us.getSkillid()) || (skillnum == us2.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(4) + 1;
             if (randnum == 1)
               skillnum = 5;
             if (randnum == 2)
               skillnum = 6;
             if (randnum == 3)
               skillnum = 11;
             if (randnum == 4)
               skillnum = 16;
           }
       }
     }
     else if (list.size() == 3) {
       UserSkill us = (UserSkill)list.get(0);
       us2 = (UserSkill)list.get(1);
       us3 = (UserSkill)list.get(2);
       int randnum = new Random().nextInt(3) + 1;
       if (cortege.getSex() == 0) {
         if (role == 1) {
           while ((skillnum == us.getSkillid()) || (skillnum == us2.getSkillid()) || (skillnum == us3.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(5) + 1;
             if (randnum == 1)
               skillnum = 1;
             if (randnum == 2)
               skillnum = 7;
             if (randnum == 3)
               skillnum = 9;
             if (randnum == 4) {
               skillnum = 15;
             }
           }
         }
         if (role == 3) {
           while ((skillnum == us.getSkillid()) || (skillnum == us2.getSkillid()) || (skillnum == us3.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(5) + 1;
             if (randnum == 1)
               skillnum = 3;
             if (randnum == 2)
               skillnum = 8;
             if (randnum == 3)
               skillnum = 14;
             if (randnum == 4) {
               skillnum = 17;
             }
           }
         }
         if (role == 2) {
           while ((skillnum == us.getSkillid()) || (skillnum == us2.getSkillid()) || (skillnum == us3.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(5) + 1;
             if (randnum == 1)
               skillnum = 5;
             if (randnum == 2)
               skillnum = 6;
             if (randnum == 3)
               skillnum = 12;
             if (randnum == 4) {
               skillnum = 16;
             }
           }
         }
       }
       else
       {
         if (role == 1) {
           while ((skillnum == us.getSkillid()) || (skillnum == us2.getSkillid()) || (skillnum == us3.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(5) + 1;
             if (randnum == 1)
               skillnum = 1;
             if (randnum == 2)
               skillnum = 7;
             if (randnum == 3)
               skillnum = 10;
             if (randnum == 4)
               skillnum = 15;
           }
         }
         if (role == 3) {
           while ((skillnum == us.getSkillid()) || (skillnum == us2.getSkillid()) || (skillnum == us3.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(5) + 1;
             if (randnum == 1)
               skillnum = 3;
             if (randnum == 2)
               skillnum = 8;
             if (randnum == 3)
               skillnum = 13;
             if (randnum == 4)
               skillnum = 17;
           }
         }
         if (role == 2) {
           while ((skillnum == us.getSkillid()) || (skillnum == us2.getSkillid()) || (skillnum == us3.getSkillid()) || (skillnum == 0)) {
             randnum = new Random().nextInt(5) + 1;
             if (randnum == 1)
               skillnum = 5;
             if (randnum == 2)
               skillnum = 6;
             if (randnum == 3)
               skillnum = 11;
             if (randnum == 4) {
               skillnum = 16;
             }
           }
         }
       }
 
     }
 
     try
     {
       SkillBean sb = getSkillInfo(skillnum);
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(CHANGE_CORTEGE_SKILL2);
       pstmt.setInt(1, skillnum);
       pstmt.setInt(2, cortegeid);
       pstmt.setInt(3, old_skillid);
       pstmt.executeUpdate();
       TempLogic.userAddGold(user_id, 0 - need_gold, 17, 0, 0);
       SkillLogic.terminateCortegeBySkillLid(cortegeid, skillnum);
       return "您的转职仙宠" + cortege.getName() + "成功重新学到了[" + sb.getName() + "],以后在战斗中使用会增加熟练度!";
     } catch (Exception e) {
       e.printStackTrace();
       return str;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close(); } catch (Exception localException6) {
       }
     }
     throw us2;
   }
 
   public static String upgradeCortegeSkill(int user_id, int cortegeid)
   {
     int need_gold = 5;
     if (SanGuoUtil.isTK()) {
       need_gold = 50;
     }
 
     Connection con = null;
     String str = new String();
     PreparedStatement pstmt = null;
 
     CortegeBean cortege = CortegeLogic.getMyCortege(user_id, cortegeid);
     if (cortege == null) {
       return "您没有这个仙宠!";
     }
 
     UserSkill skillbean = getCortegeSkillID(cortege.getId());
     if (skillbean == null) {
       return "您的仙宠没有技能可以升级!";
     }
     if (skillbean.getGrade() == 1) {
       if (cortege.getLvl() < 20) {
         return cortege.getName() + "还没有到20级,不能升级二级技能!";
       }
       if (skillbean.getUseCount() < 500) {
         return cortege.getName() + "的" + skillbean.getName() + "技能熟练度还没有到500,不能升级二级技能!";
       }
     }
     if (skillbean.getGrade() == 2) {
       if (cortege.getLvl() < 30) {
         return cortege.getName() + "还没有到30级,不能升级三级技能!";
       }
       if (skillbean.getUseCount() < 1500) {
         return cortege.getName() + "的" + skillbean.getName() + "技能熟练度还没有到1500,不能升级三级技能!";
       }
     }
     if (skillbean.getGrade() == 3) {
       if (cortege.getLvl() < 50) {
         return cortege.getName() + "还没有到50级,不能升级四级技能!";
       }
       if (skillbean.getUseCount() < 5000) {
         return cortege.getName() + "的" + skillbean.getName() + "技能熟练度还没有到5000,不能升级四级技能!";
       }
     }
     if (skillbean.getGrade() == 4) {
       if (cortege.getLvl() < 70) {
         return cortege.getName() + "还没有到70级,不能升级五级技能!";
       }
       if (skillbean.getUseCount() < 15000) {
         return cortege.getName() + "的" + skillbean.getName() + "技能熟练度还没有到15000,不能升级五级技能!";
       }
     }
     if (skillbean.getGrade() == 5)
       return cortege.getName() + "的" + skillbean.getName() + "技能已经是顶级了!";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPGRADE_CORTEGE_SKILL);
       pstmt.setInt(1, cortegeid);
       pstmt.executeUpdate();
 
       SkillLogic.terminateCortegeBySkillLid(cortegeid, skillbean.getSkillid());
 
       return "您的仙宠" + cortege.getName() + "成功升级了[" + skillbean.getName() + "]技能到" + (skillbean.getGrade() + 1) + "级!";
     }
     catch (Exception e)
     {
       String str1;
       e.printStackTrace();
       return str;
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
   }
 
   public static String upgradeCortegeSkill2(int user_id, int cortegeid, int skillid) {
     int need_gold = 5;
     if (SanGuoUtil.isTK()) {
       need_gold = 50;
     }
 
     Connection con = null;
     String str = new String();
     PreparedStatement pstmt = null;
 
     CortegeBean cortege = CortegeLogic.getMyCortege(user_id, cortegeid);
     if (cortege == null) {
       return "您没有这个仙宠!";
     }
 
     if (TempLogic.getUserGold(user_id) < need_gold) {
       return "您没有" + need_gold + "个金砖,不能升级仙宠技能!";
     }
 
     UserSkill skillbean = getCortegeSkillBySkillid(cortege.getId(), skillid);
 
     if (skillbean == null) {
       return "您的仙宠没有这个技能可以升级!";
     }
     if (skillbean.getEffecttype() == 1) {
       return "您的仙宠" + cortege.getName() + "已经是化境技能,不能在技能学校进行升级了!";
     }
     if (skillbean.getGrade() == 1) {
       if (cortege.getLvl() < 20) {
         return cortege.getName() + "还没有到20级,不能升级二级技能!";
       }
       if (skillbean.getUseCount() < 500) {
         return cortege.getName() + "的" + skillbean.getName() + "技能熟练度还没有到500,不能升级二级技能!";
       }
     }
     if (skillbean.getGrade() == 2) {
       if (cortege.getLvl() < 30) {
         return cortege.getName() + "还没有到30级,不能升级三级技能!";
       }
       if (skillbean.getUseCount() < 1500) {
         return cortege.getName() + "的" + skillbean.getName() + "技能熟练度还没有到1500,不能升级三级技能!";
       }
     }
     if (skillbean.getGrade() == 3) {
       if (cortege.getLvl() < 50) {
         return cortege.getName() + "还没有到50级,不能升级四级技能!";
       }
       if (skillbean.getUseCount() < 5000) {
         return cortege.getName() + "的" + skillbean.getName() + "技能熟练度还没有到5000,不能升级四级技能!";
       }
     }
     if (skillbean.getGrade() == 4) {
       if (cortege.getLvl() < 70) {
         return cortege.getName() + "还没有到70级,不能升级五级技能!";
       }
       if (skillbean.getUseCount() < 15000) {
         return cortege.getName() + "的" + skillbean.getName() + "技能熟练度还没有到15000,不能升级五级技能!";
       }
     }
     if (skillbean.getGrade() == 5)
       return cortege.getName() + "的" + skillbean.getName() + "技能已经是顶级了!";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPGRADE_CORTEGE_SKILL2);
       pstmt.setInt(1, cortegeid);
       pstmt.setInt(2, skillid);
 
       pstmt.executeUpdate();
       TempLogic.userAddGold(user_id, 0 - need_gold, 17, 0, 0);
       SkillLogic.terminateCortegeBySkillLid(cortegeid, skillbean.getSkillid());
 
       return "您的仙宠" + cortege.getName() + "成功升级了[" + skillbean.getName() + "]技能到" + (skillbean.getGrade() + 1) + "级!";
     }
     catch (Exception e)
     {
       String str1;
       e.printStackTrace();
       return str;
     } finally {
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
 
   public static boolean increateUserSkillUseCount(int userid, int skillid, int count) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INCREATE_USER_SKILL_USECOUNT);
       pstmt.setInt(1, count);
       pstmt.setInt(2, userid);
       pstmt.setInt(3, skillid);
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
 
   public static boolean insertRoleSkill(int user_id, int skillid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_INTO_USER_SKILL);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, skillid);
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
       }
       catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean upgradeRoleSkill(int user_id, int skillid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPGRADE_USER_SKILL);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, skillid);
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
       }
       catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static UserSkill getNpcSkillBySkillid(int npcid, int skillid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserSkill bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_NPC_SKILL_BY_SKILLID);
       pstmt.setInt(1, npcid);
       pstmt.setInt(2, skillid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new UserSkill();
         bean.setSkillid(rs.getInt("a.skillid"));
         bean.setEffecttype(rs.getInt("a.effecttype"));
         bean.setGrade(rs.getInt("a.lvl"));
         bean.setUseCount(rs.getInt("a.proficiency"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setTypeid(rs.getInt("b.typeid"));
         bean.setEffect_side(rs.getInt("b.effect_side"));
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
 
   public static UserSkill getUserSkillBySkillid(int userid, int skillid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserSkill bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_SKILL_BY_SKILLID);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, skillid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new UserSkill();
         bean.setSkillid(rs.getInt("a.skillid"));
         bean.setEffecttype(rs.getInt("a.effecttype"));
         bean.setGrade(rs.getInt("a.lvl"));
         bean.setDate(rs.getString("a.creation_date"));
         bean.setUseCount(rs.getInt("a.proficiency"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setTypeid(rs.getInt("b.typeid"));
         bean.setEffect_side(rs.getInt("b.effect_side"));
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
 
   public static ArrayList<UserSkill> getUserSkill(int userid, int begin, int lenght) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_SKILL);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, begin * lenght);
       pstmt.setInt(3, lenght);
       rs = pstmt.executeQuery();
       int id = 1;
       while (rs.next()) {
         UserSkill bean = new UserSkill();
         bean.setSkillid(rs.getInt("a.skillid"));
         bean.setEffecttype(rs.getInt("a.effecttype"));
         bean.setGrade(rs.getInt("a.lvl"));
         bean.setDate(rs.getString("a.creation_date"));
         bean.setUseCount(rs.getInt("a.proficiency"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setTypeid(rs.getInt("b.typeid"));
         bean.setId(id);
         id++;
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
 
   public static ArrayList<UserSkill> getUserSkillAll(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_SKILL_ALL);
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserSkill bean = new UserSkill();
         bean.setSkillid(rs.getInt("a.skillid"));
         bean.setEffecttype(rs.getInt("a.effecttype"));
         bean.setGrade(rs.getInt("a.lvl"));
         bean.setDate(rs.getString("a.creation_date"));
         bean.setUseCount(rs.getInt("a.proficiency"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setTypeid(rs.getInt("b.typeid"));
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
 
   public static boolean change_fight_skill(ArrayList<UserSkill> skilist, int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       con.setAutoCommit(false);
       pstmt = con.prepareStatement("update xiyou_role_skill set priority=? where roleid=? and skillid=?");
       for (int i = 0; i < skilist.size(); i++) {
         UserSkill bean = (UserSkill)skilist.get(i);
         pstmt.setInt(1, bean.getId());
         pstmt.setInt(2, roleid);
         pstmt.setInt(3, bean.getSkillid());
         pstmt.addBatch();
       }
       pstmt.executeBatch();
       con.commit();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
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
     return true;
   }
 
   public static String upgradeCortegeSkillForSort5(int user_id, int cortegeid, int lvl)
   {
     int need_gold = 5;
     if (SanGuoUtil.isTK()) {
       need_gold = 50;
     }
 
     Connection con = null;
     String str = new String();
     PreparedStatement pstmt = null;
 
     CortegeBean cortege = CortegeLogic.getMyCortege(user_id, cortegeid);
     if (cortege == null) {
       return "您没有这个仙宠!";
     }
 
     UserSkill skillbean = getCortegeSkillID(cortege.getId());
     if (skillbean == null) {
       return "您的仙宠没有技能可以升级!";
     }
     if (skillbean.getGrade() == 1) {
       if (lvl < 30) {
         return cortege.getName() + "还没有到30级,不能升级二级技能!";
       }
       if (skillbean.getUseCount() < 500) {
         return cortege.getName() + "的" + skillbean.getName() + "技能熟练度还没有到500,不能升级二级技能!";
       }
     }
     if (skillbean.getGrade() == 2) {
       if (lvl < 50) {
         return cortege.getName() + "还没有到50级,不能升级三级技能!";
       }
       if (skillbean.getUseCount() < 1500) {
         return cortege.getName() + "的" + skillbean.getName() + "技能熟练度还没有到1500,不能升级三级技能!";
       }
     }
     if (skillbean.getGrade() == 3) {
       if (lvl < 70) {
         return cortege.getName() + "还没有到70级,不能升级四级技能!";
       }
       if (skillbean.getUseCount() < 5000) {
         return cortege.getName() + "的" + skillbean.getName() + "技能熟练度还没有到5000,不能升级四级技能!";
       }
     }
     if (skillbean.getGrade() == 4) {
       if (lvl < 90) {
         return cortege.getName() + "还没有到90级,不能升级五级技能!";
       }
       if (skillbean.getUseCount() < 10000) {
         return cortege.getName() + "的" + skillbean.getName() + "技能熟练度还没有到10000,不能升级五级技能!";
       }
     }
     if (skillbean.getGrade() == 5)
       return cortege.getName() + "的" + skillbean.getName() + "技能已经是顶级了!";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPGRADE_CORTEGE_SKILL);
       pstmt.setInt(1, cortegeid);
       pstmt.executeUpdate();
 
       SkillLogic.terminateCortegeBySkillLid(cortegeid, skillbean.getSkillid());
 
       return "您的仙宠" + cortege.getName() + "成功升级了[" + skillbean.getName() + "]技能到" + (skillbean.getGrade() + 1) + "级!";
     }
     catch (Exception e)
     {
       String str1;
       e.printStackTrace();
       return str;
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
   }
 
   public static boolean deleteSkillBySkillid(int userid, int skillid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_USER_SKILL);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, skillid);
       if (pstmt.executeUpdate() > 0)
         return true;
     }
     catch (Exception e) {
       e.printStackTrace();
       return false;
     }
     finally {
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
 
   public static boolean deleteCortegeSkillBySkillid(int cid, int skillid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_CORTEGE_SKILL);
       pstmt.setInt(1, cid);
       pstmt.setInt(2, skillid);
       if (pstmt.executeUpdate() > 0)
         return true;
     }
     catch (Exception e) {
       e.printStackTrace();
       return false;
     }
     finally {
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
 
   public static UserSkill getFirstSkillInfo(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserSkill bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_FIRST_SKILL);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new UserSkill();
         bean.setSkillid(rs.getInt("a.skillid"));
         bean.setEffecttype(rs.getInt("a.effecttype"));
         bean.setGrade(rs.getInt("a.lvl"));
         bean.setDate(rs.getString("a.creation_date"));
         bean.setUseCount(rs.getInt("a.proficiency"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setTypeid(rs.getInt("b.typeid"));
         bean.setEffect_side(rs.getInt("b.effect_side"));
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       }
       catch (Exception localException1)
       {
       }
       try
       {
         pstmt.close();
       }
       catch (Exception localException2)
       {
       }
       try
       {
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
       catch (Exception localException4)
       {
       }
       try
       {
         pstmt.close();
       }
       catch (Exception localException5)
       {
       }
       try
       {
         con.close();
       }
       catch (Exception localException6)
       {
       }
     }
     return bean;
   }
 
   public static UserSkill getCortegeFirstSkillInfo(int cortegeid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserSkill bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CORTEGE_FIRST_SKILL);
       pstmt.setInt(1, cortegeid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new UserSkill();
         bean.setSkillid(rs.getInt("a.skillid"));
         bean.setEffecttype(rs.getInt("a.effecttype"));
         bean.setGrade(rs.getInt("a.lvl"));
         bean.setDate(rs.getString("a.creation_date"));
         bean.setUseCount(rs.getInt("a.proficiency"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setTypeid(rs.getInt("b.typeid"));
         bean.setEffect_side(rs.getInt("b.effect_side"));
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       }
       catch (Exception localException1)
       {
       }
       try
       {
         pstmt.close();
       }
       catch (Exception localException2)
       {
       }
       try
       {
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
       catch (Exception localException4)
       {
       }
       try
       {
         pstmt.close();
       }
       catch (Exception localException5)
       {
       }
       try
       {
         con.close();
       }
       catch (Exception localException6)
       {
       }
     }
     return bean;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.SkillDAO
 * JD-Core Version:    0.6.2
 */