 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MissionNpc;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.NpcDropGoods;
 import com.game.xiyou.bean.NpcSkill;
 import com.game.xiyou.bean.NpcSort;
 import com.game.xiyou.bean.PickNpc;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.SiteNPC;
 import com.game.xiyou.bean.TeamNpc;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class NPCDAO
 {
   public static String SELECT_TEAM_NPC_LIST = "select a.*,b.name from xiyou_npc_team_member as a,xiyou_npc_attribute as b where a.teamid = ? and a.npcid = b.id";
   private static String SELECT_SITE_NPC_INIT = "select a.*,b.* from xiyou_site_npc_new as a,xiyou_npc_attribute as b where a.npc_id = b.id and a.site_id = ? ";
   private static String SELECT_FIGHT_NPC_INFO = "select a.*,b.* from xiyou_site_npc_new as a,xiyou_npc_attribute as b where a.npc_id = b.id and a.id = ? ";
   private static String SELECT_SITE_MISSION_NPC_INIT = "select a.*,b.* from xiyou_site_npc_init as a,xiyou_npc_attribute as b where a.npc_id = b.id and a.site_id = ? ";
   private static String SELECT_SITE_NPC_INFO = "select a.*,b.* from xiyou_site_npc_init as a,xiyou_npc_attribute as b where a.npc_id = b.id and a.site_id = ? and a.npc_id = ?";
   private static String SELECT_SITE_NPC_INIT_FOR_TEAM = "select a.*,b.* from xiyou_site_npc_init as a,xiyou_npc_attribute as b where a.type_id=2 and a.npc_id = b.id and a.site_id = ?";
 
   private static String SELECT_ALL_MISSION_NPC = "select * from xiyou_site_mission_npc";
   private static String SELECT_MISSION_NPC_SKILL = "select * from xiyou_mission_npc_skill where npcid = ?";
   private static String SELECT_MISSION_NPC_SOLDIERS = "select * from `xiyou_mission_npc_soldiers` where missionnpcid = ?";
   private static String SELECT_PICK_NPC_GOODS = "select * from `xiyou_npc_pick_goods` as a ,xiyou_site_npc_new as b where b.id = ? and a.npc_id=b.npc_id";
 
   public static String SELECT_NPC_INFO = "select * from xiyou_npc_attribute where id = ? ";
   public static String SELECT_NPC_INFO_BY_BASE = "select * from xiyou_npc_attribute where base_npc_id = ? ";
   public static String SELECT_NPC_ATT = "select * from xiyou_npc_role_type where id = ?";
   public static String SELECT_NPC_SORT = "select * from xiyou_npc_sort where id = ? ";
   public static String SELECT_MISSION_NPC_ATT = "select * from xiyou_mission_npc_ability where npc_id = ?";
   public static String SELECT_MISSION_NPC_INFO = "select xiyou_site_npc_init.*,xiyou_npc_attribute.name,xiyou_npc_attribute.pic from xiyou_site_npc_init,xiyou_npc_attribute where  xiyou_site_npc_init.npc_id = xiyou_npc_attribute.id and xiyou_site_npc_init.npc_id=?";
   public static String SELECT_MISSION_NPC_INFO2 = "select xiyou_site_npc_new.*,xiyou_npc_attribute.name,xiyou_npc_attribute.pic from xiyou_site_npc_new,xiyou_npc_attribute where  xiyou_site_npc_new.npc_id = xiyou_npc_attribute.id and xiyou_site_npc_new.npc_id=?";
 
   public static String SELECT_MISSION_NPC_INFO_BY_ID = "select xiyou_site_npc_init.*,xiyou_npc_attribute.name,xiyou_npc_attribute.pic from xiyou_site_npc_init,xiyou_npc_attribute where  xiyou_site_npc_init.npc_id = xiyou_npc_attribute.id and xiyou_site_npc_init.npc_id=? and xiyou_site_npc_init.site_id=?";
   public static String SELECT_MISSION_NPC_INFO2_BY_ID = "select xiyou_site_npc_new.*,xiyou_npc_attribute.name,xiyou_npc_attribute.pic from xiyou_site_npc_new,xiyou_npc_attribute where  xiyou_site_npc_new.npc_id = xiyou_npc_attribute.id and xiyou_site_npc_new.npc_id=? and xiyou_site_npc_new.site_id=?";
   public static String SELECT_MISSION_NPC_INFO3 = "select xiyou_site_mission_npc.*,xiyou_npc_attribute.name,xiyou_npc_attribute.pic from xiyou_site_mission_npc,xiyou_npc_attribute where  xiyou_site_mission_npc.npcid = xiyou_npc_attribute.id and xiyou_site_mission_npc.npcid=?";
   public static String UPDATE_MISSION_NPC_LIVE = "update xiyou_site_mission_npc set live = ? where npcid = ?";
   public static String SELECT_MISSION_NPC_INFO_BOSS = "select xiyou_site_mission_npc.*,xiyou_npc_attribute.name,xiyou_npc_attribute.pic,xiyou_npc_attribute.header from xiyou_site_mission_npc,xiyou_npc_attribute where  xiyou_site_mission_npc.npcid = xiyou_npc_attribute.id and xiyou_site_mission_npc.npcid=?";
   public static String SELECT_NPC_DROP_GOODS = "select * from xiyou_site_npc_new where id=?";
 
   public static void updateMissionNpcLive(int npcid, int live)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_MISSION_NPC_LIVE);
       pstmt.setInt(1, live);
       pstmt.setInt(2, npcid);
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
 
   public static NpcDropGoods getDropGoods(int teamid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     NpcDropGoods drop = new NpcDropGoods();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_NPC_DROP_GOODS);
       pstmt.setInt(1, teamid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         drop.setDrop_id(rs.getInt("drop_id"));
         drop.setDrop_type(rs.getInt("drop_type"));
         drop.setDrop_rand(rs.getInt("drop_rand"));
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
       } catch (Exception localException2) {
       }
       try {
         rs.close();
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
       } catch (Exception localException5) {
       }
       try {
         rs.close();
       } catch (Exception localException6) {
       }
     }
     return drop;
   }
 
   public static String[] selectRoundNpc()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String[] aa = (String[])null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT name,h_img_id FROM xiyou_npc_attribute where sort=5 ORDER BY RAND() LIMIT 1   ");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         aa = new String[2];
         aa[0] = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
         aa[1] =  Integer.toString(rs.getInt("h_img_id"));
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
       } catch (Exception localException2) {
       }
       try {
         rs.close();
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
       } catch (Exception localException5) {
       }
       try {
         rs.close();
       } catch (Exception localException6) {
       }
     }
     return aa;
   }
 
   public static ArrayList<SiteNPC> getSiteNpcBuildList(int site_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(
         "select xiyou_building.prompt,xiyou_building.AI,xiyou_building.resourceid,xiyou_building.id,xiyou_building.pic,xiyou_building.name,xiyou_building.header,xiyou_site_building.x,xiyou_site_building.y,xiyou_site_building.fx,xiyou_building.descr from xiyou_building,xiyou_site_building where xiyou_site_building.build_id=xiyou_building.id and xiyou_site_building.site_id=" + 
         site_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SiteNPC bean = new SiteNPC();
         bean.setNpcid(rs.getInt("id"));
         bean.setPic(rs.getString("pic"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString(
           "name")));
         bean.setX(rs.getInt("x"));
         bean.setY(rs.getInt("y"));
         bean.setHeader(rs.getInt("header"));
         bean.setFx(rs.getInt("fx"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString(
           "descr")));
         bean.setPrompt(rs.getInt("prompt"));
         bean.setAI(rs.getInt("AI"));
         bean.setResourceid(rs.getInt("resourceid"));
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
 
   public static SiteNPC getSiteNpcBuildById(int site_id, int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SiteNPC bean = new SiteNPC();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(
         "select xiyou_building.prompt,xiyou_building.AI,xiyou_building.resourceid,xiyou_building.id,xiyou_building.pic,xiyou_building.name,xiyou_building.header,xiyou_site_building.x,xiyou_site_building.y,xiyou_site_building.fx,xiyou_building.descr from xiyou_building,xiyou_site_building where xiyou_site_building.build_id=xiyou_building.id and xiyou_site_building.site_id=" + 
         site_id + " and xiyou_building.id=" + id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean.setNpcid(rs.getInt("id"));
         bean.setPic(rs.getString("pic"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString(
           "name")));
         bean.setX(rs.getInt("x"));
         bean.setY(rs.getInt("y"));
         bean.setHeader(rs.getInt("header"));
         bean.setFx(rs.getInt("fx"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString(
           "descr")));
         bean.setPrompt(rs.getInt("prompt"));
         bean.setAI(rs.getInt("AI"));
         bean.setResourceid(rs.getInt("resourceid"));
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
 
   public static ArrayList<TeamNpc> getMissionNpcSoldiers(int npcid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MISSION_NPC_SOLDIERS);
       pstmt.setInt(1, npcid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         TeamNpc bean = new TeamNpc();
         bean.setNpcid(rs.getInt("npcid"));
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
 
   public static ArrayList<NpcSkill> getMissionNpcSkillId(int npcid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MISSION_NPC_SKILL);
       pstmt.setInt(1, npcid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         NpcSkill bean = new NpcSkill();
         bean.setSkillid(rs.getInt("skillid"));
         bean.setBran(rs.getInt("bran"));
         bean.setEran(rs.getInt("eran"));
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
 
   public static ArrayList<PickNpc> getPickNpc(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PICK_NPC_GOODS);
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         PickNpc bean = new PickNpc();
         bean.setCount(rs.getInt("count"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setType(rs.getInt("type"));
         bean.setGoods_id(rs.getInt("goods_id"));
         list.add(bean);
       }
     } catch (Exception e) {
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
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static ArrayList<MissionNpc> getAllMissionNpc() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ALL_MISSION_NPC);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MissionNpc bean = new MissionNpc();
         bean.setAreaid(rs.getInt("areaid"));
         bean.setNpcid(rs.getInt("npcid"));
         bean.setSceneid(rs.getInt("sceneid"));
         bean.setX(rs.getInt("x"));
         bean.setY(rs.getInt("y"));
         bean.setType(rs.getInt("type"));
         bean.setFx(rs.getInt("fx"));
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
 
   public static SiteNPC getMissionNpcInfo(int npc_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SiteNPC bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MISSION_NPC_INFO);
       pstmt.setInt(1, npc_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SiteNPC();
         bean.setSiteid(rs.getInt("site_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setX(rs.getInt("x"));
         bean.setY(rs.getInt("y"));
 
         bean.setPic(rs.getString("pic"));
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
 
   public static SiteNPC getMissionNpcInfo2(int npc_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SiteNPC bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MISSION_NPC_INFO2);
       pstmt.setInt(1, npc_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SiteNPC();
         bean.setSiteid(rs.getInt("site_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setX(rs.getInt("x"));
         bean.setY(rs.getInt("y"));
 
         bean.setPic(rs.getString("pic"));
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
 
   public static SiteNPC getSiteNpcInfoById(int npc_id, int siteid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SiteNPC bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MISSION_NPC_INFO_BY_ID);
       pstmt.setInt(1, npc_id);
       pstmt.setInt(2, siteid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SiteNPC();
         bean.setSiteid(rs.getInt("site_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setX(rs.getInt("x"));
         bean.setY(rs.getInt("y"));
 
         bean.setPic(rs.getString("pic"));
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
 
   public static SiteNPC getSiteNpcInfoById2(int npc_id, int siteid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SiteNPC bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MISSION_NPC_INFO2_BY_ID);
       pstmt.setInt(1, npc_id);
       pstmt.setInt(2, siteid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SiteNPC();
         bean.setSiteid(rs.getInt("site_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setX(rs.getInt("x"));
         bean.setY(rs.getInt("y"));
 
         bean.setPic(rs.getString("pic"));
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
 
   public static SiteNPC getMissionNpcInfo3(int npc_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SiteNPC bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MISSION_NPC_INFO3);
       pstmt.setInt(1, npc_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SiteNPC();
         bean.setSiteid(rs.getInt("sceneid"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setX(rs.getInt("x"));
         bean.setY(rs.getInt("y"));
 
         bean.setPic(rs.getString("pic"));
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
 
   public static NpcSort getNpcSort(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     NpcSort bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_NPC_SORT);
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new NpcSort();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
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
 
   public static ArrayList<NPCBean> getSHJnpcid(int sort) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     int npc_id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if ((sort == 3) || (sort == 4)) {
         pstmt = con.prepareStatement("select id,base_npc_id from xiyou_npc_attribute where sort = ? and name like '%" + Tools.getString_gbk_to_iso("元神") + "%'  and open_lvl<=?");
         pstmt.setInt(1, sort);
         pstmt.setInt(2, FunctionSettingLogic.getSetting(4));
         rs = pstmt.executeQuery();
         while (rs.next()) {
           NPCBean npc = new NPCBean();
           npc.setNpcid(rs.getInt("id"));
           npc.setBase_npc_id(rs.getInt("base_npc_id"));
           list.add(npc);
         }
       } else {
         pstmt = con.prepareStatement("select npc_id from xiyou_npc_list where sort = ?");
         pstmt.setInt(1, sort);
         rs = pstmt.executeQuery();
         while (rs.next()) {
           NPCBean npc = new NPCBean();
           npc.setNpcid(rs.getInt("id"));
           list.add(npc);
         }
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
 
   public static ArrayList<NPCBean> getVIPnpcid(int sort, int openlvl) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     int npc_id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if ((sort == 3) || (sort == 4)) {
         pstmt = con.prepareStatement("select id,base_npc_id from xiyou_npc_attribute where sort = ? and name like '%" + Tools.getString_gbk_to_iso("元神") + "%'  and open_lvl<=?");
         pstmt.setInt(1, sort);
         pstmt.setInt(2, openlvl);
         rs = pstmt.executeQuery();
         while (rs.next()) {
           NPCBean npc = new NPCBean();
           npc.setNpcid(rs.getInt("id"));
           npc.setBase_npc_id(rs.getInt("base_npc_id"));
           list.add(npc);
         }
       } else {
         pstmt = con.prepareStatement("select npc_id from xiyou_npc_list where sort = ?");
         pstmt.setInt(1, sort);
         rs = pstmt.executeQuery();
         while (rs.next()) {
           NPCBean npc = new NPCBean();
           npc.setNpcid(rs.getInt("id"));
           list.add(npc);
         }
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
 
   public static ArrayList<Integer> getRoleSHJnpcidForSort(int sort, int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     int npc_id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select npc_id from xiyou_npc_role_list where sort = ? and role_id= ?");
       pstmt.setInt(1, sort);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         npc_id = rs.getInt("npc_id");
         list.add(Integer.valueOf(npc_id));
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
 
   public static ArrayList<NPCBean> getNpcinfo(int sort)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     NPCBean bean = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (sort == 5)
         pstmt = con.prepareStatement("select b.* from xiyou_npc_list as a,xiyou_npc_attribute as b where a.sort = ? and a.npc_id = b.base_npc_id");
       else {
         pstmt = con.prepareStatement("select b.* from xiyou_npc_list as a,xiyou_npc_attribute as b where a.sort = ? and a.npc_id = b.base_npc_id   and b.name like '%" + Tools.getString_gbk_to_iso("元神") + "%'");
       }
       pstmt.setInt(1, sort);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new NPCBean();
         bean.setNpcid(rs.getInt("id"));
         bean.setType_id(rs.getInt("type_id"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setSort(rs.getInt("sort"));
 
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setLvl(rs.getInt("lvl"));
         bean.setAttackType(rs.getInt("attack_type"));
 
         bean.setAp(rs.getInt("ap"));
         bean.setHp(rs.getInt("hp"));
         bean.setSp(rs.getInt("sp"));
         bean.setMp(rs.getInt("mp"));
         bean.setCzl(rs.getFloat("czl"));
 
         bean.setAp_ini_min(rs.getInt("ap_ini_min"));
         bean.setHp_ini_min(rs.getInt("hp_ini_min"));
         bean.setSp_ini_min(rs.getInt("sp_ini_min"));
         bean.setMp_ini_min(rs.getInt("mp_ini_min"));
         bean.setCzl_ini_min(rs.getFloat("czl_ini_min"));
 
         bean.setAp_ini_max(rs.getInt("ap_ini_max"));
         bean.setHp_ini_max(rs.getInt("hp_ini_max"));
         bean.setSp_ini_max(rs.getInt("sp_ini_max"));
         bean.setMp_ini_max(rs.getInt("mp_ini_max"));
         bean.setCzl_ini_max(rs.getFloat("czl_ini_max"));
 
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
 
         bean.setOpen_lvl(rs.getInt("open_lvl"));
 
         bean.setBase_npc_id(rs.getInt("base_npc_id"));
         bean.setHeader(rs.getInt("pic"));
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setRe_alive_time(rs.getInt("realivetime"));
 
         bean.setSex(rs.getInt("sex"));
         bean.setWood(rs.getInt("wood"));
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
 
   public static Role getNpcRoleType(int role) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Role bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_NPC_ATT);
       pstmt.setInt(1, role);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new Role();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setDsl(rs.getFloat("dsl"));
         bean.setFjl(rs.getFloat("fjl"));
         bean.setFsbjl(rs.getFloat("fsbjl"));
         bean.setFzl(rs.getFloat("fzl"));
         bean.setKd(rs.getFloat("kd"));
         bean.setKll(rs.getFloat("kll"));
         bean.setKfjn(rs.getFloat("kfjn"));
         bean.setKfs(rs.getFloat("kfs"));
         bean.setKrl(rs.getFloat("krl"));
         bean.setKwb(rs.getFloat("kwb"));
         bean.setKwk(rs.getFloat("kwk"));
         bean.setKwldj(rs.getFloat("kwldj"));
         bean.setKxhp(rs.getFloat("kxhp"));
         bean.setKyh(rs.getFloat("kyh"));
         bean.setLjl(rs.getFloat("ljl"));
         bean.setMzl(rs.getFloat("mzl"));
         bean.setWlbjl(rs.getFloat("wlbjl"));
         bean.setZml(rs.getFloat("zml"));
         bean.setKss(rs.getFloat("kss"));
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
 
   public static Role getMissionNpcAtt(int npc_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Role bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MISSION_NPC_ATT);
       pstmt.setInt(1, npc_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new Role();
         bean.setDsl(rs.getFloat("dsl"));
         bean.setFjl(rs.getFloat("fjl"));
         bean.setFsbjl(rs.getFloat("fsbjl"));
         bean.setFzl(rs.getFloat("fzl"));
         bean.setKd(rs.getFloat("kd"));
         bean.setKfjn(rs.getFloat("kfjn"));
         bean.setKfs(rs.getFloat("kfs"));
         bean.setKrl(rs.getFloat("krl"));
         bean.setKwb(rs.getFloat("kwb"));
         bean.setKwk(rs.getFloat("kwk"));
         bean.setKwldj(rs.getFloat("kwldj"));
         bean.setKxhp(rs.getFloat("kxhp"));
         bean.setKyh(rs.getFloat("kyh"));
         bean.setLjl(rs.getFloat("ljl"));
         bean.setMzl(rs.getFloat("mzl"));
         bean.setWlbjl(rs.getFloat("wlbjl"));
         bean.setZml(rs.getFloat("zml"));
         bean.setKll(rs.getFloat("kll"));
         bean.setKss(rs.getFloat("kss"));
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
 
   public static ArrayList<TeamNpc> getTeamNpcList(int teamid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_TEAM_NPC_LIST);
       pstmt.setInt(1, teamid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         TeamNpc bean = new TeamNpc();
         bean.setNpcid(rs.getInt("npcid"));
         bean.setNum(rs.getInt("num"));
         bean.setShow_b_rand(rs.getInt("show_b_rand"));
         bean.setShow_e_rand(rs.getInt("show_e_rand"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         list.add(bean);
       }
     } catch (Exception e) {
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
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static ArrayList<NPCBean> getYuanShenNpc(int sort) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select id from xiyou_npc_attribute where name like '%" + Tools.getString_gbk_to_iso("元神") + "%' and  sort =?  and open_lvl<=?");
       pstmt.setInt(1, sort);
       pstmt.setInt(2, FunctionSettingLogic.getSetting(4));
       rs = pstmt.executeQuery();
       while (rs.next()) {
         NPCBean bean = new NPCBean();
         bean.setNpcid(rs.getInt("id"));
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
 
   public static ArrayList<NPCBean> getJinXianGuanNpc(int sort, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     NPCBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_npc_attribute where name like '%" + Tools.getString_gbk_to_iso("元神") + "%' and  sort =?  and open_lvl<=? order by open_lvl desc,id desc");
       pstmt.setInt(1, sort);
       pstmt.setInt(2, state);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new NPCBean();
         bean.setNpcid(rs.getInt("id"));
         bean.setType_id(rs.getInt("type_id"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setSort(rs.getInt("sort"));
 
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
 
         bean.setLvl(rs.getInt("lvl"));
         bean.setAttackType(rs.getInt("attack_type"));
 
         bean.setAp(rs.getInt("ap"));
         bean.setHp(rs.getInt("hp"));
         bean.setSp(rs.getInt("sp"));
         bean.setMp(rs.getInt("mp"));
         bean.setCzl(rs.getFloat("czl"));
 
         bean.setAp_ini_min(rs.getInt("ap_ini_min"));
         bean.setHp_ini_min(rs.getInt("hp_ini_min"));
         bean.setSp_ini_min(rs.getInt("sp_ini_min"));
         bean.setMp_ini_min(rs.getInt("mp_ini_min"));
         bean.setCzl_ini_min(rs.getFloat("czl_ini_min"));
 
         bean.setAp_ini_max(rs.getInt("ap_ini_max"));
         bean.setHp_ini_max(rs.getInt("hp_ini_max"));
         bean.setSp_ini_max(rs.getInt("sp_ini_max"));
         bean.setMp_ini_max(rs.getInt("mp_ini_max"));
         bean.setCzl_ini_max(rs.getFloat("czl_ini_max"));
 
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
 
         bean.setOpen_lvl(rs.getInt("open_lvl"));
 
         bean.setBase_npc_id(rs.getInt("base_npc_id"));
         bean.setHeader(rs.getInt("pic"));
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setAI(rs.getInt("AI"));
         bean.setRe_alive_time(rs.getInt("realivetime"));
         bean.setSex(rs.getInt("sex"));
         bean.setWood(rs.getInt("wood"));
         bean.setXulie(rs.getInt("b_img_id"));
         if (bean.getBase_npc_id() == 0) {
           bean.setBase_npc_id(bean.getNpcid());
         }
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
 
   public static ArrayList<NPCBean> getJinXianGuanNpc2(int sort, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     NPCBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_npc_attribute where name like '%" + Tools.getString_gbk_to_iso("元神") + "%' and  sort =?  and open_lvl=? order by open_lvl desc,id desc");
       pstmt.setInt(1, sort);
       pstmt.setInt(2, state);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new NPCBean();
         bean.setNpcid(rs.getInt("id"));
         bean.setType_id(rs.getInt("type_id"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setSort(rs.getInt("sort"));
 
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
 
         bean.setLvl(rs.getInt("lvl"));
         bean.setAttackType(rs.getInt("attack_type"));
 
         bean.setAp(rs.getInt("ap"));
         bean.setHp(rs.getInt("hp"));
         bean.setSp(rs.getInt("sp"));
         bean.setMp(rs.getInt("mp"));
         bean.setCzl(rs.getFloat("czl"));
 
         bean.setAp_ini_min(rs.getInt("ap_ini_min"));
         bean.setHp_ini_min(rs.getInt("hp_ini_min"));
         bean.setSp_ini_min(rs.getInt("sp_ini_min"));
         bean.setMp_ini_min(rs.getInt("mp_ini_min"));
         bean.setCzl_ini_min(rs.getFloat("czl_ini_min"));
 
         bean.setAp_ini_max(rs.getInt("ap_ini_max"));
         bean.setHp_ini_max(rs.getInt("hp_ini_max"));
         bean.setSp_ini_max(rs.getInt("sp_ini_max"));
         bean.setMp_ini_max(rs.getInt("mp_ini_max"));
         bean.setCzl_ini_max(rs.getFloat("czl_ini_max"));
 
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
 
         bean.setOpen_lvl(rs.getInt("open_lvl"));
 
         bean.setBase_npc_id(rs.getInt("base_npc_id"));
         bean.setHeader(rs.getInt("pic"));
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setAI(rs.getInt("AI"));
         bean.setRe_alive_time(rs.getInt("realivetime"));
         bean.setSex(rs.getInt("sex"));
         bean.setWood(rs.getInt("wood"));
         bean.setXulie(rs.getInt("b_img_id"));
         if (bean.getBase_npc_id() == 0) {
           bean.setBase_npc_id(bean.getNpcid());
         }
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
 
   public static ArrayList<SiteNPC> getSiteNPCInitList_ForTeam(int site_id, int lvl) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_NPC_INIT_FOR_TEAM);
       pstmt.setInt(1, site_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SiteNPC bean = new SiteNPC();
         bean.setSiteid(rs.getInt("a.site_id"));
         bean.setType_id(rs.getInt("b.type_id"));
         bean.setNum(rs.getInt("a.num"));
         bean.setB_rand(rs.getInt("a.b_rand"));
         bean.setE_rand(rs.getInt("a.e_rand"));
 
         bean.setX(rs.getInt("a.x"));
         bean.setY(rs.getInt("a.y"));
 
         bean.setNpcid(rs.getInt("b.id"));
         bean.setRoletype(rs.getInt("b.roletype"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setHeader(rs.getInt("b.pic"));
         bean.setPic(rs.getString("b.pic"));
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setAI(rs.getInt("b.AI"));
         bean.setLvl(rs.getInt("b.lvl"));
         bean.setFx(rs.getInt("fx"));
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
 
   public static SiteNPC getSiteNPCInfo(int site_id, int npc_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SiteNPC bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_NPC_INFO);
       pstmt.setInt(1, site_id);
       pstmt.setInt(2, npc_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SiteNPC();
         bean.setId(rs.getInt("a.id"));
         bean.setSiteid(rs.getInt("a.site_id"));
         bean.setType_id(rs.getInt("a.type_id"));
         bean.setNum(rs.getInt("a.num"));
         bean.setB_rand(rs.getInt("a.b_rand"));
         bean.setE_rand(rs.getInt("a.e_rand"));
         bean.setNpcid(rs.getInt("b.id"));
         bean.setHp(rs.getInt("b.hp"));
         bean.setRoletype(rs.getInt("b.roletype"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setHeader(rs.getInt("b.pic"));
         bean.setLvl(rs.getInt("b.lvl"));
         bean.setResourceid(rs.getInt("b.h_img_id"));
         bean.setType_id(rs.getInt("b.type_id"));
         bean.setX(rs.getInt("a.x"));
         bean.setY(rs.getInt("a.y"));
         bean.setBase_npc_id(rs.getInt("b.base_npc_id"));
         bean.setOpen_lvl(rs.getInt("b.open_lvl"));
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
 
   public static ArrayList<SiteNPC> getSiteNPCInitList(int site_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_NPC_INIT);
       pstmt.setInt(1, site_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SiteNPC bean = new SiteNPC();
         bean.setSiteid(rs.getInt("a.site_id"));
         bean.setType_id(rs.getInt("a.type"));
         bean.setId(rs.getInt("id"));
 
         bean.setRand(rs.getInt("a.rand"));
         bean.setMission_id(rs.getInt("a.mission_id"));
         bean.setX(rs.getInt("a.x"));
         bean.setY(rs.getInt("a.y"));
         bean.setNpcid(rs.getInt("a.npc_id"));
         bean.setNpcid(rs.getInt("b.id"));
         bean.setRoletype(rs.getInt("b.roletype"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setHeader(rs.getInt("b.pic"));
         bean.setLvl(rs.getInt("b.lvl"));
 
         bean.setFx(rs.getInt("a.face"));
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setAI(rs.getInt("AI"));
         bean.setStart_state(rs.getInt("a.start_state"));
         bean.setEnd_state(rs.getInt("a.end_state"));
         bean.setXulie(rs.getInt("b_img_id"));
         list.add(bean);
       }
     } catch (Exception e) {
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
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static SiteNPC getFightNPCInfo(int site_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SiteNPC bean = new SiteNPC();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_FIGHT_NPC_INFO);
       pstmt.setInt(1, site_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean.setSiteid(rs.getInt("a.site_id"));
         bean.setType_id(rs.getInt("a.type"));
         bean.setId(rs.getInt("id"));
 
         bean.setRand(rs.getInt("a.rand"));
         bean.setMission_id(rs.getInt("a.mission_id"));
         bean.setX(rs.getInt("a.x"));
         bean.setY(rs.getInt("a.y"));
         bean.setNpcid(rs.getInt("a.npc_id"));
         bean.setNpcid(rs.getInt("b.id"));
         bean.setRoletype(rs.getInt("b.roletype"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setHeader(rs.getInt("b.pic"));
         bean.setLvl(rs.getInt("b.lvl"));
 
         bean.setFx(rs.getInt("a.face"));
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setAI(rs.getInt("AI"));
         bean.setStart_state(rs.getInt("a.start_state"));
         bean.setEnd_state(rs.getInt("a.end_state"));
       }
     } catch (Exception e) {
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
       } catch (Exception localException6) {
       }
     }
     return bean;
   }
 
   public static ArrayList<SiteNPC> getSiteMissionNPCInitList(int site_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_MISSION_NPC_INIT);
       pstmt.setInt(1, site_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SiteNPC bean = new SiteNPC();
         bean.setSiteid(rs.getInt("a.site_id"));
         bean.setId(rs.getInt("id"));
         bean.setB_rand(rs.getInt("a.b_rand"));
         bean.setE_rand(rs.getInt("a.e_rand"));
         bean.setX(rs.getInt("a.x"));
         bean.setY(rs.getInt("a.y"));
         bean.setType_id(rs.getInt("b.type_id"));
         bean.setNpcid(rs.getInt("b.id"));
         bean.setRoletype(rs.getInt("b.roletype"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setHeader(rs.getInt("b.pic"));
         bean.setLvl(rs.getInt("b.lvl"));
 
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setAI(rs.getInt("AI"));
         bean.setXulie(rs.getInt("b_img_id"));
 
         bean.setFx(rs.getInt("a.fx"));
         list.add(bean);
       }
     } catch (Exception e) {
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
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static SiteNPC getMissionNpcInfoBoss(int npc_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SiteNPC bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MISSION_NPC_INFO_BOSS);
       pstmt.setInt(1, npc_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SiteNPC();
         bean.setSiteid(rs.getInt("sceneid"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setX(rs.getInt("x"));
         bean.setY(rs.getInt("y"));
         bean.setHeader(rs.getInt("header"));
         bean.setPic(rs.getString("pic"));
 
         bean.setFx(rs.getInt("fx"));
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
 
   public static NPCBean getNpcInfo(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     NPCBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_NPC_INFO);
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new NPCBean();
         bean.setNpcid(rs.getInt("id"));
         bean.setType_id(rs.getInt("type_id"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setSort(rs.getInt("sort"));
 
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
 
         bean.setLvl(rs.getInt("lvl"));
         bean.setAttackType(rs.getInt("attack_type"));
 
         bean.setAp(rs.getInt("ap"));
         bean.setHp(rs.getInt("hp"));
         bean.setSp(rs.getInt("sp"));
         bean.setMp(rs.getInt("mp"));
         bean.setCzl(rs.getFloat("czl"));
 
         bean.setAp_ini_min(rs.getInt("ap_ini_min"));
         bean.setHp_ini_min(rs.getInt("hp_ini_min"));
         bean.setSp_ini_min(rs.getInt("sp_ini_min"));
         bean.setMp_ini_min(rs.getInt("mp_ini_min"));
         bean.setCzl_ini_min(rs.getFloat("czl_ini_min"));
 
         bean.setAp_ini_max(rs.getInt("ap_ini_max"));
         bean.setHp_ini_max(rs.getInt("hp_ini_max"));
         bean.setSp_ini_max(rs.getInt("sp_ini_max"));
         bean.setMp_ini_max(rs.getInt("mp_ini_max"));
         bean.setCzl_ini_max(rs.getFloat("czl_ini_max"));
 
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
 
         bean.setOpen_lvl(rs.getInt("open_lvl"));
 
         bean.setBase_npc_id(rs.getInt("base_npc_id"));
         bean.setHeader(rs.getInt("pic"));
         bean.setBest_id(CortegeLogic.getBestCortegeID(id));
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setAI(rs.getInt("AI"));
         bean.setRe_alive_time(rs.getInt("realivetime"));
 
         bean.setSex(rs.getInt("sex"));
         bean.setWood(rs.getInt("wood"));
         bean.setXulie(rs.getInt("b_img_id"));
         if (bean.getBase_npc_id() == 0)
           bean.setBase_npc_id(bean.getNpcid());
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
 
   public static NPCBean getNpcInfoByBase(int id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     NPCBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_NPC_INFO_BY_BASE);
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new NPCBean();
         bean.setNpcid(rs.getInt("id"));
         bean.setType_id(rs.getInt("type_id"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setSort(rs.getInt("sort"));
 
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
 
         bean.setLvl(rs.getInt("lvl"));
         bean.setAttackType(rs.getInt("attack_type"));
 
         bean.setAp(rs.getInt("ap"));
         bean.setHp(rs.getInt("hp"));
         bean.setSp(rs.getInt("sp"));
         bean.setMp(rs.getInt("mp"));
         bean.setCzl(rs.getFloat("czl"));
 
         bean.setAp_ini_min(rs.getInt("ap_ini_min"));
         bean.setHp_ini_min(rs.getInt("hp_ini_min"));
         bean.setSp_ini_min(rs.getInt("sp_ini_min"));
         bean.setMp_ini_min(rs.getInt("mp_ini_min"));
         bean.setCzl_ini_min(rs.getFloat("czl_ini_min"));
 
         bean.setAp_ini_max(rs.getInt("ap_ini_max"));
         bean.setHp_ini_max(rs.getInt("hp_ini_max"));
         bean.setSp_ini_max(rs.getInt("sp_ini_max"));
         bean.setMp_ini_max(rs.getInt("mp_ini_max"));
         bean.setCzl_ini_max(rs.getFloat("czl_ini_max"));
 
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
 
         bean.setOpen_lvl(rs.getInt("open_lvl"));
 
         bean.setBase_npc_id(rs.getInt("base_npc_id"));
         bean.setHeader(rs.getInt("pic"));
         bean.setBest_id(CortegeLogic.getBestCortegeID(id));
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setAI(rs.getInt("AI"));
         bean.setRe_alive_time(rs.getInt("realivetime"));
 
         bean.setSex(rs.getInt("sex"));
         bean.setWood(rs.getInt("wood"));
         bean.setXulie(rs.getInt("b_img_id"));
         if (bean.getBase_npc_id() == 0)
           bean.setBase_npc_id(bean.getNpcid());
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
 
   public static int getUserPickPeento(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_pick_peento`  where roleid=?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt("count");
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
     return count;
   }
 
   public static boolean updateUserPickPeento(int roleid, int count)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean find = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_pick_peento`  where roleid=?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         rs.close();
         pstmt.close();
         pstmt = con.prepareStatement("update `xiyou_pick_peento`  set count=? where roleid=?");
         pstmt.setInt(1, count);
         pstmt.setInt(2, roleid);
         pstmt.executeUpdate();
         find = true;
       }
       if (!find) {
         rs.close();
         pstmt.close();
         pstmt = con.prepareStatement("insert into `xiyou_pick_peento`  values(?,?)");
         pstmt.setInt(1, roleid);
         pstmt.setInt(2, count);
         pstmt.executeUpdate();
       }
     } catch (Exception e) {
       e.printStackTrace();
       return false;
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
     return true;
   }
 
   public static void updateSetUserPickPeentoZero()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `xiyou_pick_peento`  set count=0 ");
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
 
   public static boolean insertUserAlsoPick(int roleid, int npcid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into `xiyou_user_also_pick` values(?,?) ");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, npcid);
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
 
   public static ArrayList<Integer> getUserAlsoPick(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_user_also_pick`  where roleid=?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("id")));
     }
     catch (Exception e) {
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
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static int useIdGetNpcid(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_site_npc_new`  where id=?");
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getInt("npc_id");
     }
     catch (Exception e) {
       e.printStackTrace();
       return 0;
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
 
   public static boolean deleteUserAlsoPick(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from `xiyou_user_also_pick` where roleid=? ");
       pstmt.setInt(1, roleid);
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
 
   public static NPCBean getJinXianGuanNpcInfo(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     NPCBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_NPC_INFO);
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new NPCBean();
         bean.setNpcid(rs.getInt("id"));
         bean.setType_id(rs.getInt("type_id"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setSort(rs.getInt("sort"));
 
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
 
         bean.setLvl(rs.getInt("lvl"));
         bean.setAttackType(rs.getInt("attack_type"));
 
         bean.setAp(rs.getInt("ap"));
         bean.setHp(rs.getInt("hp"));
         bean.setSp(rs.getInt("sp"));
         bean.setMp(rs.getInt("mp"));
         bean.setCzl(rs.getFloat("czl"));
 
         bean.setAp_ini_min(rs.getInt("ap_ini_min"));
         bean.setHp_ini_min(rs.getInt("hp_ini_min"));
         bean.setSp_ini_min(rs.getInt("sp_ini_min"));
         bean.setMp_ini_min(rs.getInt("mp_ini_min"));
         bean.setCzl_ini_min(rs.getFloat("czl_ini_min"));
 
         bean.setAp_ini_max(rs.getInt("ap_ini_max"));
         bean.setHp_ini_max(rs.getInt("hp_ini_max"));
         bean.setSp_ini_max(rs.getInt("sp_ini_max"));
         bean.setMp_ini_max(rs.getInt("mp_ini_max"));
         bean.setCzl_ini_max(rs.getFloat("czl_ini_max"));
 
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
 
         bean.setOpen_lvl(rs.getInt("open_lvl"));
 
         bean.setBase_npc_id(rs.getInt("base_npc_id"));
         bean.setHeader(rs.getInt("pic"));
         bean.setBest_id(CortegeLogic.getBestCortegeID(id));
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setAI(rs.getInt("AI"));
         bean.setRe_alive_time(rs.getInt("realivetime"));
 
         bean.setSex(rs.getInt("sex"));
         bean.setWood(rs.getInt("wood"));
         bean.setXulie(rs.getInt("b_img_id"));
         if (bean.getBase_npc_id() == 0) {
           bean.setBase_npc_id(bean.getNpcid());
         }
         bean.setResourceid(rs.getInt("h_img_id"));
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.NPCDAO
 * JD-Core Version:    0.6.2
 */