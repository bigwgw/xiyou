 package com.game.xiyou.mtk.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.TransFormSkillBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class MTK_TransformDAO
 {
   public static String SELECT_USER_SKILL = "select a.* , b.name  from xiyou_role_skill  as a ,xiyou_skill as b   where  a.roleid = ? and  a.skillid = b.id ";
 
   public static String INSERT_INTO_USER_SKILL = "insert into xiyou_transform_role_skill(roleid,skillid,skillname,roletype,proficiency,prop_point,creation_date)values(?,?,?,?,?,?,now())";
 
   public static String SELECT_TRANSFORM_USER_SKILL = "select *  from xiyou_transform_role_skill where roleid = ?";
 
   public static String SELECT_TRANSFORM_USER_SKILL_BY_RoleidAndSkillid = "select *  from xiyou_transform_role_skill where roleid = ? and skillid=? and roletype=?";
 
   public static String UPDATE_SKILL_PROFICIENCYL = "update  xiyou_transform_role_skill set proficiency =proficiency+? ,prop_point=? where  roleid=? and skillid=? and roletype=?";
 
   public static String INSERT_INTO_CORTEGE_SKILL = "insert into xiyou_transform_cortege_skill(cortegeid,cortegename,skillid,skillname,roletype,proficiency,prop_point,creation_date)values(?,?,?,?,?,?,?,now())";
 
   public static String SELECT_TRANSFORM_cortege_SKILL = "select *  from xiyou_transform_cortege_skill where roleid = ?";
 
   public static String SELECT_TRANSFORM_Cortege_info_BY_id = "select *  from xiyou_transform_cortege_skill where cortegeid = ? ";
 
   public static String SELECT_TRANSFORM_Cortege_SKILL_BY_CortegeidAndSkillid = "select *  from xiyou_transform_cortege_skill where cortegeid = ? and skillid=? and roletype=?";
 
   public static String SELECT_TRANSFORM_Cortege_ALLSKILL_BY_roleid = "select a.id,a.role_id,a.roletype,a.name as cortegename, b.skillid,b.lvl ,b.proficiency ,b.effecttype,c.name as skillname from xiyou_player_cortege as a , xiyou_cortege_skill   as  b,xiyou_skill  as c where a.role_id= ?  and  b.cortegeid = a.id  and b.skillid=c.id  and  (b.lvl>=5 or b.effecttype >0)";
 
   public static String SELECT_TRANSFORM_CortegeSkillidinfo_ByCortegeidAndSkillid = "select a.*,b.name  from xiyou_cortege_skill  as a,xiyou_skill   as b where a.cortegeid = ?  and a.skillid=? and a.skillid=b.id  ";
 
   public static String UPDATE_CortegeSKILL_PROFICIENCYL = "update  xiyou_transform_cortege_skill set proficiency =proficiency+? ,prop_point=? where  cortegeid=? and skillid=? and roletype=?";
 
   public static String SELECT_TRANSFORM_CORTEGE_SKILL = "select *  from xiyou_transform_cortege_skill where cortegeid = ?";
 
   private static String SELECT_PLAYER_CORTEGE_BY_ID = "select roletype  from xiyou_player_cortege  where id = ? ";
 
   public static ArrayList<TransFormSkillBean> getUserSkill(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     TransFormSkillBean bean = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_SKILL);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new TransFormSkillBean();
         bean.setSkillid(rs.getInt("skillid"));
         bean.setEffecttype(rs.getInt("effecttype"));
         bean.setSkillname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setProficiency(rs.getInt("proficiency"));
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
 
   public static boolean insertRoleSkill(int roleid, int skillid, String skillname, int roletype, int proficiency, int prop_point)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_INTO_USER_SKILL);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, skillid);
       pstmt.setString(3, Tools.getString_gbk_to_iso(skillname));
       pstmt.setInt(4, roletype);
       pstmt.setInt(5, proficiency);
       pstmt.setInt(6, prop_point);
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
 
   public static ArrayList<TransFormSkillBean> getTransformUserSkill(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     TransFormSkillBean bean = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_TRANSFORM_USER_SKILL);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new TransFormSkillBean();
         bean.setRoleid(roleid);
         bean.setSkillid(rs.getInt("skillid"));
         bean.setSkillname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("skillname")));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setProficiency(rs.getInt("proficiency"));
         bean.setProp_point(rs.getInt("prop_point"));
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
 
   public static TransFormSkillBean getSkillidinfoByRoleidAndSkillid(int roleid, int skillid, int roletype)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     TransFormSkillBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_TRANSFORM_USER_SKILL_BY_RoleidAndSkillid);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, skillid);
       pstmt.setInt(3, roletype);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new TransFormSkillBean();
         bean.setRoleid(roleid);
         bean.setSkillid(rs.getInt("skillid"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setProficiency(rs.getInt("proficiency"));
         bean.setProp_point(rs.getInt("prop_point"));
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
 
   public static boolean updateSkill_proficiency(int roleid, int skillid, int proficiency, int point, int roletype)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_SKILL_PROFICIENCYL);
       pstmt.setInt(1, proficiency);
       pstmt.setInt(2, point);
       pstmt.setInt(3, roleid);
       pstmt.setInt(4, skillid);
       pstmt.setInt(5, roletype);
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
 
   public static boolean InsertCortegeSkill(int cortegeid, String cortegename, int skillid, String skillname, int roletype, int proficiency, int prop_point)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_INTO_CORTEGE_SKILL);
       pstmt.setInt(1, cortegeid);
       pstmt.setString(2, Tools.getString_gbk_to_iso(cortegename));
       pstmt.setInt(3, skillid);
       pstmt.setString(4, Tools.getString_gbk_to_iso(skillname));
       pstmt.setInt(5, roletype);
       pstmt.setInt(6, proficiency);
       pstmt.setInt(7, prop_point);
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
       }
       catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static ArrayList<TransFormSkillBean> getTransformCortegeSkill(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     TransFormSkillBean bean = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_TRANSFORM_cortege_SKILL);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new TransFormSkillBean();
         bean.setRoleid(roleid);
         bean.setCortegeid(rs.getInt("cortegeid"));
         bean.setCortegename(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cortegename")));
         bean.setSkillid(rs.getInt("skillid"));
         bean.setSkillname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("skillname")));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setProficiency(rs.getInt("proficiency"));
         bean.setProp_point(rs.getInt("prop_point"));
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
 
   public static ArrayList<TransFormSkillBean> getTransformCortegeinfoByid(int Cortegeid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_TRANSFORM_Cortege_info_BY_id);
       pstmt.setInt(1, Cortegeid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         TransFormSkillBean bean = new TransFormSkillBean();
         bean.setCortegeid(rs.getInt("cortegeid"));
         bean.setCortegename(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cortegename")));
         bean.setSkillid(rs.getInt("skillid"));
         bean.setSkillname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("skillname")));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setProficiency(rs.getInt("proficiency"));
         bean.setProp_point(rs.getInt("prop_point"));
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
 
   public static TransFormSkillBean getTransformCortegeSkillByCortegeidAndSkillid(int Cortegeid, int skillid, int roletype)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     TransFormSkillBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_TRANSFORM_Cortege_SKILL_BY_CortegeidAndSkillid);
       pstmt.setInt(1, Cortegeid);
       pstmt.setInt(2, skillid);
       pstmt.setInt(3, roletype);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new TransFormSkillBean();
 
         bean.setCortegeid(rs.getInt("cortegeid"));
         bean.setCortegename(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cortegename")));
         bean.setSkillid(rs.getInt("skillid"));
         bean.setSkillname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("skillname")));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setProficiency(rs.getInt("proficiency"));
         bean.setProp_point(rs.getInt("prop_point"));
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
 
   public static ArrayList<TransFormSkillBean> getCortegeALLSkillByRoleid(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     TransFormSkillBean bean = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_TRANSFORM_Cortege_ALLSKILL_BY_roleid);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new TransFormSkillBean();
         bean.setRoleid(rs.getInt("role_id"));
         bean.setCortegeid(rs.getInt("id"));
         bean.setCortegename(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cortegename")));
         bean.setSkillid(rs.getInt("skillid"));
         bean.setSkillname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("skillname")));
         bean.setLvl(rs.getInt("lvl"));
         bean.setEffecttype(rs.getInt("effecttype"));
         bean.setProficiency(rs.getInt("proficiency"));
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
 
   public static TransFormSkillBean getCortegeSkillidinfoByCortegeidAndSkillid(int Cortegeid, int skillid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     TransFormSkillBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_TRANSFORM_CortegeSkillidinfo_ByCortegeidAndSkillid);
       pstmt.setInt(1, Cortegeid);
       pstmt.setInt(2, skillid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new TransFormSkillBean();
         bean.setCortegeid(rs.getInt("cortegeid"));
         bean.setSkillid(rs.getInt("skillid"));
         bean.setEffecttype(rs.getInt("effecttype"));
         bean.setSkillname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setProficiency(rs.getInt("proficiency"));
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
 
   public static boolean update_CortegeSkill_proficiency(int cortegeid, int skillid, int proficiency, int point, int roletype)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CortegeSKILL_PROFICIENCYL);
       pstmt.setInt(1, proficiency);
       pstmt.setInt(2, point);
       pstmt.setInt(3, cortegeid);
       pstmt.setInt(4, skillid);
       pstmt.setInt(5, roletype);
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
 
   public static ArrayList<TransFormSkillBean> getTransformCortegeSkillbycortegeid(int cortegeid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     TransFormSkillBean bean = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_TRANSFORM_CORTEGE_SKILL);
       pstmt.setInt(1, cortegeid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new TransFormSkillBean();
 
         bean.setSkillid(rs.getInt("skillid"));
         bean.setSkillname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("skillname")));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setProficiency(rs.getInt("proficiency"));
         bean.setProp_point(rs.getInt("prop_point"));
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
 
   public static int getCortegeByID(int cotegeid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int Cortegetype = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_CORTEGE_BY_ID);
       pstmt.setInt(1, cotegeid);
       rs = pstmt.executeQuery();
       if (rs.next())
         Cortegetype = rs.getInt("roletype");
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
     return Cortegetype;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.mtk.db.MTK_TransformDAO
 * JD-Core Version:    0.6.2
 */