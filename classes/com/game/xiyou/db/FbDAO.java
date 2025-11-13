 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FbCacheBean;
 import com.game.xiyou.bean.FbCaseBean;
 import com.game.xiyou.bean.FbCaseMission;
 import com.game.xiyou.bean.FbCasePlayerBean;
 import com.game.xiyou.bean.FbFinishBean;
 import com.game.xiyou.bean.FbJoinConBean;
 import com.game.xiyou.bean.FbLostBloodBean;
 import com.game.xiyou.bean.FbMainBean;
 import com.game.xiyou.bean.FbMissionBean;
 import com.game.xiyou.bean.FbMissionPrizeBean;
 import com.game.xiyou.bean.FbStealBean;
 import com.game.xiyou.bean.FbStealEventBean;
 import com.game.xiyou.bean.FightAIBean;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.TeamNpc;
 import com.game.xiyou.bean.UserSkill;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class FbDAO
 {
   public static HashMap<String, Object> selectBuff(int area_id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HashMap map = new HashMap();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_buff_site where area_id=?");
       ps.setInt(1, area_id);
       rs = ps.executeQuery();
       while (rs.next()) {
         map.put("id", Integer.valueOf(rs.getInt("id")));
         map.put("fbid", Integer.valueOf(rs.getInt("fbid")));
         map.put("area_id", Integer.valueOf(area_id));
         map.put("roletype", Integer.valueOf(rs.getInt("roletype")));
         map.put("random_num", Integer.valueOf(rs.getInt("random_num")));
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
     return map;
   }
 
   public static ArrayList<HashMap<String, Object>> selectSite(int id, int random_num)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     HashMap map = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_buff_site_detail where id=? order by rand() limit ?");
       ps.setInt(1, id);
       ps.setInt(2, random_num);
       rs = ps.executeQuery();
       while (rs.next()) {
         map = new HashMap();
         map.put("id", Integer.valueOf(id));
         map.put("bufftype", Integer.valueOf(rs.getInt("bufftype")));
         map.put("effect", Integer.valueOf(rs.getInt("effect")));
 
         list.add(map);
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
 
   public static HashMap<String, Object> selectSkill(int area_id, int skillid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HashMap map = new HashMap();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_buff_skill where area_id=? and skillid=?");
       ps.setInt(1, area_id);
       ps.setInt(2, skillid);
       rs = ps.executeQuery();
       while (rs.next()) {
         map.put("area_id", Integer.valueOf(area_id));
         map.put("effect", Integer.valueOf(rs.getInt("effect")));
         map.put("skillid", Integer.valueOf(rs.getInt("skillid")));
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
     return map;
   }
 
   public static NPCBean getAI(int bossid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     NPCBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_npc_attribute where id = ?");
       pstmt.setInt(1, bossid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new NPCBean();
         bean.setNpcid(rs.getInt("id"));
         bean.setType_id(rs.getInt("type_id"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setSort(rs.getInt("sort"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setPic(rs.getString("pic"));
         bean.setLvl(rs.getInt("lvl"));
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
         bean.setBase_npc_id(rs.getInt("base_npc_id"));
         bean.setSex(rs.getInt("sex"));
 
         bean.setOpen_lvl(rs.getInt("open_lvl"));
 
         bean.setHeader(rs.getInt("pic"));
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setAI(rs.getInt("AI"));
         bean.setRe_alive_time(rs.getInt("realivetime"));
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
 
   public static FightAIBean getBossKx(int npcid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     FightAIBean f = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_mission_npc_ability where npc_id=?");
       pstmt.setInt(1, npcid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         f = new FightAIBean();
         f.setId(rs.getInt("npc_id"));
         float dsl = rs.getFloat("dsl");
         f.setDsl((float)(dsl == 0.0F ? dsl : 0.2D));
         float fjl = rs.getFloat("fjl");
         f.setFjl((float)(fjl == 0.0F ? fjl : 0.2D));
         float fsbjl = rs.getFloat("fsbjl");
         f.setFsbjl((float)(fsbjl == 0.0F ? fsbjl : 0.2D));
         float fzl = rs.getFloat("fzl");
         f.setFzl((float)(fzl == 0.0F ? fzl : 0.2D));
         float kd = rs.getFloat("kd");
         f.setKd((float)(kd == 0.0F ? kd : 0.2D));
         float kfjn = rs.getFloat("kfjn");
         f.setKfjn((float)(kfjn == 0.0F ? kfjn : 0.2D));
         float kfs = rs.getFloat("kfs");
         f.setKfs((float)(kfs == 0.0F ? kfs : 0.2D));
         float krl = rs.getFloat("krl");
         f.setKrl((float)(krl == 0.0F ? krl : 0.2D));
         float kwb = rs.getFloat("kwb");
         f.setKwb((float)(kwb == 0.0F ? kwb : 0.2D));
         float kwk = rs.getFloat("kwk");
         f.setKwk((float)(kwk == 0.0F ? kwk : 0.2D));
         float kwldj = rs.getFloat("kwldj");
         f.setKwldj((float)(kwldj == 0.0F ? kwldj : 0.2D));
         float kxhp = rs.getFloat("kxhp");
         f.setKxhp((float)(kxhp == 0.0F ? kxhp : 0.2D));
         float kyh = rs.getFloat("kyh");
         f.setKyh((float)(kyh == 0.0F ? kyh : 0.2D));
         float kll = rs.getFloat("kll");
         f.setKll((float)(kll == 0.0F ? kll : 0.2D));
         float ljl = rs.getFloat("ljl");
         f.setLjl((float)(ljl == 0.0F ? ljl : 0.2D));
         float mzl = rs.getFloat("mzl");
         f.setMzl((float)(mzl == 0.0F ? mzl : 0.2D));
         float wlbjl = rs.getFloat("wlbjl");
         f.setWlbjl((float)(wlbjl == 0.0F ? wlbjl : 0.2D));
         float zml = rs.getFloat("zml");
         f.setZml((float)(zml == 0.0F ? zml : 0.2D));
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
     return f;
   }
 
   public static ArrayList<TeamNpc> getSoldiersList(int bossid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_mission_npc_soldiers where missionnpcid=?");
       pstmt.setInt(1, bossid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         TeamNpc npc = new TeamNpc();
         npc.setNpcid(rs.getInt("npcid"));
         npc.setNum(rs.getInt("num"));
 
         list.add(npc);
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
 
   public static ArrayList<UserSkill> getNpcSkillBySkillid(int npcid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     UserSkill bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select a.*,b.* from xiyou_mission_npc_skill as a,xiyou_skill as b where a.npcid = ? and a.skillid = b.id");
       pstmt.setInt(1, npcid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new UserSkill();
         bean.setSkillid(rs.getInt("a.skillid"));
         bean.setEffecttype(rs.getInt("a.effecttype"));
         bean.setGrade(rs.getInt("a.lvl"));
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
 
   public static ArrayList<Integer> getDifficulty(int npcid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_fb_boss_info where bossid=?");
       pstmt.setInt(1, npcid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         list.add(Integer.valueOf(rs.getInt("difficulty")));
         list.add(Integer.valueOf(rs.getInt("aiId")));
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
 
   public static FightAIBean getAIKx(int aiId)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     FightAIBean f = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_fight_ai where id=?");
       pstmt.setInt(1, aiId);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         f = new FightAIBean();
         f.setId(rs.getInt("id"));
         f.setAi_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("ai_name")));
         f.setAp_p(rs.getInt("ap_p"));
         f.setSp_p(rs.getInt("sp_p"));
         f.setHp_p(rs.getInt("hp_p"));
         f.setMp_p(rs.getInt("mp_p"));
 
         f.setDsl(rs.getFloat("dsl"));
         f.setFjl(rs.getFloat("fjl"));
         f.setFsbjl(rs.getFloat("fsbjl"));
         f.setFzl(rs.getFloat("fzl"));
         f.setKd(rs.getFloat("kd"));
         f.setKfjn(rs.getFloat("kfjn"));
         f.setKfs(rs.getFloat("kfs"));
         f.setKrl(rs.getFloat("krl"));
         f.setKwb(rs.getFloat("kwb"));
         f.setKwk(rs.getFloat("kwk"));
         f.setKwldj(rs.getFloat("kwldj"));
         f.setKxhp(rs.getFloat("kxhp"));
         f.setKyh(rs.getFloat("kyh"));
         f.setKll(rs.getFloat("kll"));
         f.setLjl(rs.getFloat("ljl"));
         f.setMzl(rs.getFloat("mzl"));
         f.setWlbjl(rs.getFloat("wlbjl"));
         f.setZml(rs.getFloat("zml"));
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
     return f;
   }
 
   public static FightAIBean getAIKxRand(int roletype)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     FightAIBean f = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_fight_ai where npc_type=? order by rand() limit 1");
       pstmt.setInt(1, roletype);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         f = new FightAIBean();
         f.setId(rs.getInt("id"));
         f.setAi_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("ai_name")));
         f.setAp_p(rs.getInt("ap_p"));
         f.setSp_p(rs.getInt("sp_p"));
         f.setHp_p(rs.getInt("hp_p"));
         f.setMp_p(rs.getInt("mp_p"));
 
         f.setDsl(rs.getFloat("dsl"));
         f.setFjl(rs.getFloat("fjl"));
         f.setFsbjl(rs.getFloat("fsbjl"));
         f.setFzl(rs.getFloat("fzl"));
         f.setKd(rs.getFloat("kd"));
         f.setKfjn(rs.getFloat("kfjn"));
         f.setKfs(rs.getFloat("kfs"));
         f.setKrl(rs.getFloat("krl"));
         f.setKwb(rs.getFloat("kwb"));
         f.setKwk(rs.getFloat("kwk"));
         f.setKwldj(rs.getFloat("kwldj"));
         f.setKxhp(rs.getFloat("kxhp"));
         f.setKyh(rs.getFloat("kyh"));
         f.setKll(rs.getFloat("kll"));
         f.setLjl(rs.getFloat("ljl"));
         f.setMzl(rs.getFloat("mzl"));
         f.setWlbjl(rs.getFloat("wlbjl"));
         f.setZml(rs.getFloat("zml"));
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
     return f;
   }
 
   public static ArrayList<FbMainBean> selectFbMainRand3()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     FbMainBean f = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_fb_main where isopen=1 order by rand() limit 3");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         f = new FbMainBean();
         f.setId(rs.getInt("id"));
         f.setType(rs.getInt("type"));
         f.setTime_limit(rs.getInt("time_limit"));
         f.setPlayers_limit(rs.getInt("players_limit"));
         f.setSite_id(rs.getInt("site_id"));
 
         list.add(f);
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
 
   public static ArrayList<FbMainBean> selectFbMain()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     FbMainBean f = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_fb_main where status=1");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         f = new FbMainBean();
         f.setId(rs.getInt("id"));
         f.setType(rs.getInt("type"));
         f.setTime_limit(rs.getInt("time_limit"));
         f.setPlayers_limit(rs.getInt("players_limit"));
         f.setLvl(rs.getInt("lvl"));
         f.setTitle(Tools.getString_ISO_8859_1_to_gbk(rs.getString("title")));
         f.setSite_id(rs.getInt("site_id"));
 
         list.add(f);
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
 
   public static ArrayList<Integer> selectAllFbMainSiteId()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select site_id from xiyou_fb_main");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         int site = rs.getInt("site_id");
 
         list.add(Integer.valueOf(site));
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
 
   public static FbMainBean selectFbMainByFbid(int fbid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     FbMainBean f = new FbMainBean();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_fb_main where id=?");
       pstmt.setInt(1, fbid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         f.setId(rs.getInt("id"));
         f.setType(rs.getInt("type"));
         f.setTime_limit(rs.getInt("time_limit"));
         f.setPlayers_limit(rs.getInt("players_limit"));
         f.setTitle(Tools.getString_ISO_8859_1_to_gbk(rs.getString("title")));
         f.setLvl(rs.getInt("lvl"));
         f.setSite_id(rs.getInt("site_id"));
         f.setIsopen(rs.getInt("isopen"));
         f.setX(rs.getInt("x"));
         f.setY(rs.getInt("y"));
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
     return f;
   }
 
   public static int ResetFbStatu()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_fb_main set status=0");
       re = pstmt.executeUpdate();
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
     return re;
   }
 
   public static int UpdateFbStatu(ArrayList<FbMainBean> list)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       String sql = "update xiyou_fb_main set status=1 where id in(";
       for (FbMainBean f : list) {
         sql = sql + f.getId() + ",";
       }
       sql = sql.substring(0, sql.length() - 1);
       sql = sql + ")";
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(sql);
       re = pstmt.executeUpdate();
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
     return re;
   }
 
   public static int insertFbCase(FbCaseBean fb)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int cid = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_fb_case(fb_id, room_name, lvl, pwd, start_date, end_date) values(?, ?, ?, ?, now(), now())");
       ps.setInt(1, fb.getFbid());
       ps.setString(2, Tools.getString_gbk_to_iso(fb.getRoomName()));
       ps.setInt(3, fb.getLvl());
       ps.setString(4, Tools.getString_gbk_to_iso(fb.getPwd()));
       ps.executeUpdate();
 
       ps = con.prepareStatement("select LAST_INSERT_ID()");
       rs = ps.executeQuery();
       if (rs.next())
         cid = rs.getInt(1);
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
     return cid;
   }
 
   public static int updateFbCase(String end, int cid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_fb_case set status=1, start_date=now(), end_date=? where id=?");
       ps.setString(1, end);
       ps.setInt(2, cid);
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
     return cid;
   }
 
   public static int updateFbCasePlayerGoon(int cid, int rid, int status)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_fb_case_player set status=?, isgoon=1 where case_id=? and role_id=?");
       ps.setInt(1, status);
       ps.setInt(2, cid);
       ps.setInt(3, rid);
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
     return cid;
   }
 
   public static int updateFbCasePlayerCloseCase(int rid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_fb_case_player set status=1 where role_id=? and status=2");
       ps.setInt(1, rid);
       re = ps.executeUpdate();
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
     return re;
   }
 
   public static int updateFbCaseEnd(int cid, int status, String time)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     String sql = "update xiyou_fb_case set status=? ";
     if (!time.equals("")) {
       sql = sql + ", success_time=now()";
     }
     sql = sql + " where id=? and status!=2";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(sql);
       ps.setInt(1, status);
       ps.setInt(2, cid);
       re = ps.executeUpdate();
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
     return re;
   }
 
   public static int updateFbCasePlayerEnd(int cid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_fb_case_player set status=1 where case_id=?");
       ps.setInt(1, cid);
       re = ps.executeUpdate();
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
     return re;
   }
 
   public static ArrayList<FbCaseBean> selectFbCase(int fb_id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FbCaseBean fb = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select a.*, b.num from xiyou_fb_case a,(select case_id, count(*) as num, status from xiyou_fb_case_player group by case_id) b where a.id=b.case_id and a.status<2 and a.fb_id=? order by a.status");
 
       ps.setInt(1, fb_id);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         fb = new FbCaseBean();
         fb.setCid(rs.getInt("id"));
         fb.setFbid(rs.getInt("fb_id"));
         fb.setLvl(rs.getInt("lvl"));
         fb.setPwd(Tools.getString_ISO_8859_1_to_gbk(rs.getString("pwd")));
         fb.setRoomName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("room_name")));
         fb.setStatus(rs.getInt("status"));
         fb.setNum(rs.getInt("num"));
 
         list.add(fb);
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
 
   public static FbCaseBean selectFbCaseGoon(int rid, int fbid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FbCaseBean fb = null;
     String sql = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       sql = "select a.* from xiyou_fb_case a,(select case_id, status from xiyou_fb_case_player where role_id=? and status=2) b where a.id=b.case_id and a.status=1";
 
       if (fbid != -1) {
         sql = sql + " and a.fb_id=?";
       }
       ps = con.prepareStatement(sql);
       ps.setInt(1, rid);
       if (fbid != -1) {
         ps.setInt(2, fbid);
       }
 
       rs = ps.executeQuery();
 
       while (rs.next()) {
         fb = new FbCaseBean();
         fb.setCid(rs.getInt("id"));
         fb.setFbid(rs.getInt("fb_id"));
         fb.setLvl(rs.getInt("lvl"));
         fb.setPwd(Tools.getString_ISO_8859_1_to_gbk(rs.getString("pwd")));
         fb.setRoomName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("room_name")));
         fb.setStatus(rs.getInt("status"));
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
     return fb;
   }
 
   public static FbCaseBean selectFbCaseByCid(int cid, int status)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FbCaseBean fb = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "select * from xiyou_fb_case where id=? and status=" + status;
       ps = con.prepareStatement(sql);
       ps.setInt(1, cid);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         fb = new FbCaseBean();
         fb.setCid(rs.getInt("id"));
         fb.setFbid(rs.getInt("fb_id"));
         fb.setLvl(rs.getInt("lvl"));
         fb.setPwd(Tools.getString_ISO_8859_1_to_gbk(rs.getString("pwd")));
         fb.setRoomName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("room_name")));
         fb.setStart(rs.getString("start_date"));
         fb.setSuccess(rs.getString("success_time"));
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
     return fb;
   }
 
   public static HashMap<Integer, FbCaseBean> selectAllFbCase(int status)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HashMap map = new HashMap();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "select * from xiyou_fb_case where status=" + status;
       ps = con.prepareStatement(sql);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         FbCaseBean fb = new FbCaseBean();
         fb.setCid(rs.getInt("id"));
         fb.setFbid(rs.getInt("fb_id"));
         fb.setLvl(rs.getInt("lvl"));
         fb.setPwd(Tools.getString_ISO_8859_1_to_gbk(rs.getString("pwd")));
         fb.setRoomName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("room_name")));
         fb.setStart(rs.getString("start_date"));
         fb.setEnd(rs.getString("end_date"));
         fb.setEndtime(SanGuoUtil.stringToLong(rs.getString("end_date")));
 
         map.put(Integer.valueOf(rs.getInt("id")), fb);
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
     return map;
   }
 
   public static ArrayList<Integer> selectFbCasePlayer(int cid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_case_player where case_id=? order by createdate");
       ps.setInt(1, cid);
       rs = ps.executeQuery();
 
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("role_id")));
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
 
   public static ArrayList<Integer> selectFbCasePlayer2(int cid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_case_player where case_id=? and status!=1");
       ps.setInt(1, cid);
       rs = ps.executeQuery();
 
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("role_id")));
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
 
   public static FbCasePlayerBean selectFbCasePlayerByRid(int rid, int status)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FbCasePlayerBean fb = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_case_player where role_id=? and status=?");
       ps.setInt(1, rid);
       ps.setInt(2, status);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         fb = new FbCasePlayerBean();
         fb.setCid(rs.getInt("case_id"));
         fb.setFid(rs.getInt("fb_id"));
         fb.setRid(rid);
         fb.setRname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("role_name")));
         fb.setScore(rs.getInt("score_sum"));
         fb.setSite_id(rs.getInt("site_id"));
         fb.setOrders(rs.getInt("orders"));
         fb.setStatus(status);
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
     return fb;
   }
 
   public static ArrayList<FbCasePlayerBean> selectFbCasePlayerByCid2(int cid)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FbCasePlayerBean fb = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_case_player where case_id=? order by score_sum desc");
       ps.setInt(1, cid);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         fb = new FbCasePlayerBean();
         fb.setCid(cid);
         fb.setFid(rs.getInt("fb_id"));
         fb.setRid(rs.getInt("role_id"));
         fb.setRname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("role_name")));
         fb.setScore(rs.getInt("score_sum"));
         fb.setSite_id(rs.getInt("site_id"));
         fb.setOrders(rs.getInt("orders"));
         fb.setStatus(rs.getInt("status"));
 
         list.add(fb);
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
       }
       catch (Exception localException6)
       {
       }
     }
     return list;
   }
 
   public static ArrayList<FbCasePlayerBean> selectFbCasePlayerByCid3(int cid)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FbCasePlayerBean fb = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_case_player where case_id=? and status=0 order by score_sum desc");
       ps.setInt(1, cid);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         fb = new FbCasePlayerBean();
         fb.setCid(cid);
         fb.setFid(rs.getInt("fb_id"));
         fb.setRid(rs.getInt("role_id"));
         fb.setRname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("role_name")));
         fb.setScore(rs.getInt("score_sum"));
         fb.setSite_id(rs.getInt("site_id"));
         fb.setOrders(rs.getInt("orders"));
         fb.setStatus(rs.getInt("status"));
 
         list.add(fb);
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
       }
       catch (Exception localException6)
       {
       }
     }
     return list;
   }
 
   public static ArrayList<FbCasePlayerBean> selectFbCasePlayerByCid4(int cid) {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FbCasePlayerBean fb = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_case_player where case_id=? order by score_sum desc");
       ps.setInt(1, cid);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         fb = new FbCasePlayerBean();
         fb.setCid(cid);
         fb.setFid(rs.getInt("fb_id"));
         fb.setRid(rs.getInt("role_id"));
         fb.setRname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("role_name")));
         fb.setScore(rs.getInt("score_sum"));
         fb.setSite_id(rs.getInt("site_id"));
         fb.setOrders(rs.getInt("orders"));
         fb.setStatus(rs.getInt("status"));
 
         list.add(fb);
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
       }
       catch (Exception localException6)
       {
       }
     }
     return list;
   }
 
   public static int insertFbCasePlayer(FbCasePlayerBean fb)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_fb_case_player(case_id, fb_id, role_id, role_name, createdate, site_id) values(?, ?, ?, ?, now(), ?)");
       ps.setInt(1, fb.getCid());
       ps.setInt(2, fb.getFid());
       ps.setInt(3, fb.getRid());
       ps.setString(4, Tools.getString_gbk_to_iso(fb.getRname()));
       ps.setInt(5, fb.getSite_id());
       re = ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static int deleteFbCasePlayer(int cid, int rid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("delete from xiyou_fb_case_player where case_id=? and role_id=?");
       ps.setInt(1, cid);
       ps.setInt(2, rid);
       re = ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static int deleteFbCasePlayer(int rid) {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("delete from xiyou_fb_case_player where role_id=? and status=0");
       ps.setInt(1, rid);
       re = ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static int deleteFbCasePlayer2(int rid) {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("delete from xiyou_fb_case_player where role_id=? and status=0 and orders=0");
       ps.setInt(1, rid);
       re = ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static int deleteFbCase(int cid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("delete from xiyou_fb_case where id=?");
       ps.setInt(1, cid);
       re = ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static int fbIsopen(int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(*) from xiyou_fb_case where id=? and status=1");
       pstmt.setInt(1, cid);
       rs = pstmt.executeQuery();
       while (rs.next())
         re = rs.getInt(1);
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
     return re;
   }
 
   public static int leftFbCasePlayer(int cid, int roleid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_fb_case_player set status=1 where case_id=? and role_id=?");
       ps.setInt(1, cid);
       ps.setInt(2, roleid);
       re = ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static FbJoinConBean selectFbJoinCon(int fbid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FbJoinConBean fb = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_join_con where fb_id=?");
       ps.setInt(1, fbid);
       rs = ps.executeQuery();
       while (rs.next()) {
         fb = new FbJoinConBean();
         fb.setFbid(fbid);
         fb.setContype(rs.getInt("con_type"));
         fb.setCon_id(rs.getInt("con_id"));
         fb.setCon_num(rs.getInt("con_num"));
         fb.setRecover(rs.getInt("recover"));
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
     return fb;
   }
 
   public static FbFinishBean selectFbBossList(int fbid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FbFinishBean fb = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select a.*,b.name from xiyou_fb_finish_con a, xiyou_npc_attribute b where fb_id=? and a.id=b.id and a.type=1");
       ps.setInt(1, fbid);
       rs = ps.executeQuery();
       while (rs.next()) {
         fb = new FbFinishBean();
         fb.setFb_id(fbid);
         fb.setType(rs.getInt("type"));
         fb.setId(rs.getInt("id"));
         fb.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         fb.setNum(rs.getInt("num"));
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
     return fb;
   }
 
   public static int selectRuningFb(int rid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int fbid = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select fb_id from xiyou_fb_case_player where role_id=? and status=2");
       ps.setInt(1, rid);
       rs = ps.executeQuery();
       while (rs.next())
         fbid = rs.getInt("fb_id");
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
     return fbid;
   }
 
   public static String selectFbType(int typeid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     String name = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select name from xiyou_fb_type where id=?");
       ps.setInt(1, typeid);
       rs = ps.executeQuery();
       while (rs.next())
         name = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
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
     return name;
   }
 
   public static int selectFbJoinNumToday(int rid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int num = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select count(*) as num from xiyou_fb_case_player where TO_DAYS(now()) = TO_DAYS(createdate) and role_id=?");
       ps.setInt(1, rid);
       rs = ps.executeQuery();
       while (rs.next())
         num = rs.getInt("num");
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
     return num;
   }
 
   public static ArrayList<Integer> selectSiteList()
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select site_id from xiyou_fb_main group by site_id");
       rs = ps.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("site_id")));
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
 
   public static ArrayList<Integer> selectUserByRid(int rid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select role_id from xiyou_fb_case_player b, (select case_id from xiyou_fb_case_player where role_id=? and status=0) a where b.case_id=a.case_id");
 
       ps.setInt(1, rid);
       rs = ps.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("role_id")));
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
 
   public static ArrayList<Integer> selectUserByCid(int cid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_case_player where case_id=?");
       ps.setInt(1, cid);
       rs = ps.executeQuery();
       while (rs.next()) {
         int rid = rs.getInt("role_id");
         list.add(Integer.valueOf(rid));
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
 
   public static int selectCidByRid(int rid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int cid = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select case_id from xiyou_fb_case_player where role_id=? and status!=1");
       ps.setInt(1, rid);
       rs = ps.executeQuery();
       while (rs.next())
         cid = rs.getInt("case_id");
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
     return cid;
   }
 
   public static int insertSorce(int cid, int rid, int npcid, int num, int score)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_fb_score_logs(case_id, role_id, npc_id, num, score) values(?, ?, ?, ?, ?)");
       ps.setInt(1, cid);
       ps.setInt(2, rid);
       ps.setInt(3, npcid);
       ps.setInt(4, num);
       ps.setInt(5, score);
 
       re = ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static ArrayList<Integer> selectSorceByNpcid(int npcid, int fbid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_score where npcid=? and fb_id=?");
       ps.setInt(1, npcid);
       ps.setInt(2, fbid);
       rs = ps.executeQuery();
       while (rs.next()) {
         list.add(Integer.valueOf(rs.getInt("score")));
         list.add(Integer.valueOf(rs.getInt("num")));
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
 
   public static int updatePlayCaseScore(int cid, int rid, int score)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_fb_case_player set score_sum=score_sum+? where case_id=? and role_id=?");
       ps.setInt(1, score);
       ps.setInt(2, cid);
       ps.setInt(3, rid);
 
       re = ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static int updatePlayerCase(int rid, int status)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_fb_case_player set status=? where role_id=? and status=0");
       ps.setInt(1, status);
       ps.setInt(2, rid);
       re = ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static int selectPlayerCaseLose(int rid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int num = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select count(*) as num from xiyou_fb_case_player where role_id=? and status=2");
       ps.setInt(1, rid);
       rs = ps.executeQuery();
       while (rs.next())
         num = rs.getInt("num");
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
     return num;
   }
 
   public static HashMap<Integer, FbCacheBean> selectAllGoonFb()
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HashMap map = new HashMap();
     FbCacheBean fb = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_case_player a, (select id from xiyou_fb_case where status=1) b where a.case_id=b.id and a.status=0");
 
       rs = ps.executeQuery();
       while (rs.next()) {
         fb = new FbCacheBean();
         fb.setCid(rs.getInt("case_id"));
         fb.setFbid(rs.getInt("fb_id"));
         fb.setRid(rs.getInt("role_id"));
         fb.setRestart(true);
         map.put(Integer.valueOf(rs.getInt("role_id")), fb);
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
     return map;
   }
 
   public static int selectPlayerCaseSite(int rid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int siteid = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select site_id  from xiyou_fb_case_player where role_id=? and status=2");
       ps.setInt(1, rid);
       rs = ps.executeQuery();
       while (rs.next())
         siteid = rs.getInt("site_id");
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
     return siteid;
   }
 
   public static int selectPlayerCaseSite(int rid, int cid) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int siteid = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select site_id  from xiyou_fb_case_player where case_id=? and role_id=?");
       ps.setInt(1, cid);
       ps.setInt(2, rid);
       rs = ps.executeQuery();
       while (rs.next())
         siteid = rs.getInt("site_id");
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
     return siteid;
   }
 
   public static int selectOutCount(int cid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int c = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select count(*) as num  from xiyou_fb_case_player where case_id=? and (isgoon=1 or status!=0)");
       ps.setInt(1, cid);
       rs = ps.executeQuery();
       while (rs.next())
         c = rs.getInt("num");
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
     return c;
   }
 
   public static int updateCaseEnd()
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_fb_case set status=3 where status<2");
 
       ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static int updateCasePlayerEnd()
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_fb_case_player set status=1 where status=0");
 
       ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static ArrayList<FbCasePlayerBean> selectFbPrize(int rid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     FbCasePlayerBean fc = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select b.*, c.title, b.awarded, b.achievement from xiyou_fb_case a,(select * from xiyou_fb_case_player where (awarded=0 or achievement=0) and role_id=? and status=0) b,xiyou_fb_main c where a.id=b.case_id and a.status=2 and b.fb_id=c.id");
 
       ps.setInt(1, rid);
 
       rs = ps.executeQuery();
       while (rs.next()) {
         fc = new FbCasePlayerBean();
         fc.setFid(rs.getInt("fb_id"));
         fc.setCid(rs.getInt("case_id"));
         fc.setOrders(rs.getInt("orders"));
         fc.setCreatedate(rs.getString("createdate"));
         fc.setTitle(Tools.getString_ISO_8859_1_to_gbk(rs.getString("title")));
         fc.setAwarded(rs.getInt("awarded"));
         fc.setAchievement(rs.getInt("achievement"));
         fc.setScore(rs.getInt("score_sum"));
         list.add(fc);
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
 
   public static ArrayList<FbFinishBean> selectFbPrizeType(int fbid, int lvl)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     FbFinishBean fc = null;
     int c = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_finish_prize where fb_id=? and prize_lvl=?");
       ps.setInt(1, fbid);
       if (lvl == 99)
         c = 1;
       else {
         c = lvl;
       }
       ps.setInt(2, c);
 
       rs = ps.executeQuery();
       while (rs.next()) {
         fc = new FbFinishBean();
         fc.setFb_id(rs.getInt("fb_id"));
         fc.setType(rs.getInt("prize_type"));
         fc.setId(rs.getInt("prize_id"));
         fc.setLvl(lvl);
         fc.setPrize_num_mix(rs.getInt("prize_num_min"));
         fc.setPrize_num_max(rs.getInt("prize_num_max"));
         fc.setPrize_goods_num(rs.getString("prize_goods_num"));
 
         list.add(fc);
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
 
   public static ArrayList<FbFinishBean> selectAllFbPrizeType(int fbid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     FbFinishBean fc = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_finish_prize where fb_id=? order by prize_lvl");
       ps.setInt(1, fbid);
 
       rs = ps.executeQuery();
 
       while (rs.next()) {
         fc = new FbFinishBean();
         fc.setFb_id(rs.getInt("fb_id"));
         fc.setType(rs.getInt("prize_type"));
         fc.setId(rs.getInt("prize_id"));
         fc.setLvl(rs.getInt("prize_lvl"));
         fc.setPrize_num_mix(rs.getInt("prize_num_min"));
         fc.setPrize_num_max(rs.getInt("prize_num_max"));
         fc.setPrize_goods_num(rs.getString("prize_goods_num"));
         list.add(fc);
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
 
   public static int updateFbPrize(int rid, int cid, int k)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "";
       if (k == 0) {
         sql = ", achievement=1";
       }
       ps = con.prepareStatement("update xiyou_fb_case_player set awarded=1" + sql + " where case_id=? and role_id=?");
       ps.setInt(1, cid);
       ps.setInt(2, rid);
 
       re = ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static int updateFbPrize2(int rid, int cid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_fb_case_player set achievement=1 where case_id=? and role_id=?");
       ps.setInt(1, cid);
       ps.setInt(2, rid);
 
       re = ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static int updateFbPrize(int rid) {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "";
 
       ps = con.prepareStatement("update xiyou_fb_case_player set awarded=1, achievement=1 where role_id=?");
       ps.setInt(1, rid);
 
       re = ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static ArrayList<Integer> selectFbCasePlayerByCid(int cid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select role_id from xiyou_fb_case_player where case_id=? and status!=1 order by createdate");
       ps.setInt(1, cid);
 
       rs = ps.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt(1)));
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
 
   public static int insertFbCaseMission(int c_id, int npc_id, int m_id, int m_state)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_fb_mission_state(case_id,npc_id,mission_id,mission_state)values(?,?,?,?)");
       ps.setInt(1, c_id);
       ps.setInt(2, npc_id);
       ps.setInt(3, m_id);
       ps.setInt(4, m_state);
       re = ps.executeUpdate();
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
     return re;
   }
 
   public static int updateFbCaseMission(int c_id, int m_id, int m_state, int roleid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_fb_mission_state set mission_state = ?,role_id = ? where case_id = ? and mission_id = ?");
       ps.setInt(1, m_state);
       ps.setInt(2, roleid);
       ps.setInt(3, c_id);
       ps.setInt(4, m_id);
       re = ps.executeUpdate();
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
     return re;
   }
 
   public static int updateFbCaseMission(int c_id, int m_id, int m_state, int npc_id, int role_id) {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_fb_mission_state set mission_state = " + m_state + ",npc_id = " + npc_id + ",role_id = " + role_id + " where case_id = " + c_id + " and mission_id = " + m_id);
 
       re = ps.executeUpdate();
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
     return re;
   }
 
   public static ArrayList<FbCaseMission> selectFbCaseMission(int c_id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_mission_state where case_id = ?");
       ps.setInt(1, c_id);
       rs = ps.executeQuery();
       while (rs.next()) {
         FbCaseMission c = new FbCaseMission();
         c.setMission_id(rs.getInt("mission_id"));
         c.setMission_state(rs.getInt("mission_state"));
         list.add(c);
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
 
   public static FbCaseMission selectFbCaseMission(int c_id, int mid) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FbCaseMission c = new FbCaseMission();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_mission_state where case_id = ? and mission_id = ?");
       ps.setInt(1, c_id);
       ps.setInt(2, mid);
       rs = ps.executeQuery();
       while (rs.next()) {
         c.setMission_id(rs.getInt("mission_id"));
         c.setMission_state(rs.getInt("mission_state"));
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
     return c;
   }
 
   public static int getCaseKillNpcNum(int c_id, int npcid) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select num from xiyou_fb_kill_npc_logs where case_id = ? and npc_id = ?");
       ps.setInt(1, c_id);
       ps.setInt(2, npcid);
       rs = ps.executeQuery();
       if (rs.next())
         count = rs.getInt("num");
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
     return count;
   }
 
   public static HashMap<Integer, FbMissionBean> selectFbMission(int fbid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HashMap map = new HashMap();
     FbMissionBean fb = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select mission_id, name, descr from xiyou_fb_mission a, (select * from mission) b where fb_id = ? and a.mission_id=b.id");
 
       ps.setInt(1, fbid);
       rs = ps.executeQuery();
       while (rs.next()) {
         fb = new FbMissionBean();
         fb.setMission_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         fb.setMission_descr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         map.put(Integer.valueOf(rs.getInt("mission_id")), fb);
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
     return map;
   }
 
   public static ArrayList<Integer> selectFbMissionIdFrist(int fbid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select mission_id from xiyou_fb_mission where fb_id=? and mission_type=0");
       ps.setInt(1, fbid);
       rs = ps.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("mission_id")));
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
 
   public static ArrayList<Integer> selectFbMissionIdSecond(int fbid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select mission_id from xiyou_fb_mission where fb_id=? and mission_type=1");
       ps.setInt(1, fbid);
       rs = ps.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("mission_id")));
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
 
   public static ArrayList<Integer> selectFbMissionId(int fbid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select mission_id from xiyou_fb_mission where fb_id=?");
       ps.setInt(1, fbid);
       rs = ps.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("mission_id")));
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
 
   public static HashMap<Integer, FbMissionBean> selectFbMissionState(int cid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HashMap map = new HashMap();
     FbMissionBean fb = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_mission_state where case_id = ?");
       ps.setInt(1, cid);
       rs = ps.executeQuery();
       while (rs.next()) {
         fb = new FbMissionBean();
         fb.setCase_id(cid);
         fb.setNpc_id(rs.getInt("npc_id"));
         fb.setMission_id(rs.getInt("mission_id"));
         fb.setMission_state(rs.getInt("mission_state"));
         fb.setRole_id(rs.getInt("role_id"));
 
         map.put(Integer.valueOf(fb.getMission_id()), fb);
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
     return map;
   }
 
   public static int selectKillNum(int cid, int npcid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int num = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select sum(num) as num from xiyou_fb_score_logs where case_id=? and npc_id=?");
       ps.setInt(1, cid);
       ps.setInt(2, npcid);
 
       rs = ps.executeQuery();
       while (rs.next())
       {
         num = rs.getInt(1);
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
     return num;
   }
 
   public static ArrayList<Integer> selectSortByScore(int cid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select role_id from xiyou_fb_case_player where case_id=? and status=0 order by score_sum desc");
       ps.setInt(1, cid);
       rs = ps.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("role_id")));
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
 
   public static int updatePlayerOrder(int order, int rid, int cid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_fb_case_player set orders = ? where case_id = ? and role_id = ?");
       ps.setInt(1, order);
       ps.setInt(2, cid);
       ps.setInt(3, rid);
       re = ps.executeUpdate();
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
     return re;
   }
 
   public static int selectKillNpcLog(int cid, int npcid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select num from xiyou_fb_kill_npc_logs where case_id=? and npc_id=?");
       ps.setInt(1, cid);
       ps.setInt(2, npcid);
       rs = ps.executeQuery();
       while (rs.next())
         re = rs.getInt(1);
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
     return re;
   }
 
   public static int insertKillNpcLog(int cid, int npcid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_fb_kill_npc_logs values(?,?,1)");
       ps.setInt(1, cid);
       ps.setInt(2, npcid);
       ps.executeUpdate();
     } catch (Exception e) {
       updateKillNpcLog(cid, npcid);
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
     return re;
   }
 
   public static int updateKillNpcLog(int cid, int npcid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_fb_kill_npc_logs set num=num+1 where case_id=? and npc_id=?");
       ps.setInt(1, cid);
       ps.setInt(2, npcid);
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
     return re;
   }
 
   public static void descCaseKillNpcNum(int c_id, int npcid, int num) {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_fb_kill_npc_logs set num = num - ? where case_id = ? and npc_id = ?");
       ps.setInt(1, num);
       ps.setInt(2, c_id);
       ps.setInt(3, npcid);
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
 
   public static long saveFinishTime(int rid, int fbid, long time)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     String sql1 = "select time from xiyou_fb_finish_time where role_id=? and fbid=?";
     String sql2 = "replace into xiyou_fb_finish_time(role_id, fbid, time) values(?, ?, ?);";
     int re = 0;
     long old = 0L;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(sql1);
       ps.setInt(1, rid);
       ps.setInt(2, fbid);
       rs = ps.executeQuery();
       while (rs.next()) {
         old = rs.getLong(1);
       }
 
       if ((time > 0L) && ((old > time) || (old == 0L))) {
         ps = con.prepareStatement(sql2);
         ps.setInt(1, rid);
         ps.setInt(2, fbid);
         ps.setLong(3, time);
         ps.executeUpdate();
 
         old = time;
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
     return old;
   }
 
   public static int selectSite(int rid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int siteid = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_case_player where role_id=? order by createdate desc limit 0,1");
       ps.setInt(1, rid);
       rs = ps.executeQuery();
       while (rs.next())
         siteid = rs.getInt("site_id");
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
     return siteid;
   }
 
   public static FbCasePlayerBean selectZBFbCase(int rid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FbCasePlayerBean fb = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_case a, xiyou_fb_case_player b where a.id=b.case_id and a.status=0 and b.role_id = ? and b.status=0");
       ps.setInt(1, rid);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         fb = new FbCasePlayerBean();
         fb.setCid(rs.getInt("id"));
         fb.setFid(rs.getInt("fb_id"));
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
     return fb;
   }
 
   public static int selectOpenSite(int cid, int siteid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_open_site where case_id=? and site_id=?");
       ps.setInt(1, cid);
       ps.setInt(2, siteid);
       rs = ps.executeQuery();
 
       while (rs.next())
         re = 1;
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
     return re;
   }
 
   public static int insertOpenSite(int cid, int siteid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_fb_open_site(case_id, site_id) values (?, ?)");
       ps.setInt(1, cid);
       ps.setInt(2, siteid);
       re = ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static ArrayList<Integer> selectAchievement(int rid, int fbid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     int type = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_me_achievement where role_id=? and fb_id=?");
       ps.setInt(1, rid);
       ps.setInt(2, fbid);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         type = rs.getInt("type");
 
         list.add(Integer.valueOf(type));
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
 
   public static int selectAchievementByType(int rid, int fbid, int type)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_me_achievement where role_id=? and fb_id=? and type=?");
       ps.setInt(1, rid);
       ps.setInt(2, fbid);
       ps.setInt(3, type);
 
       rs = ps.executeQuery();
 
       if (rs.next())
         re = 1;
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
     return re;
   }
 
   public static int insertAchievement(int rid, int type, int fbid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_fb_me_achievement(type, role_id, fb_id) values (?, ?, ?)");
       ps.setInt(1, type);
       ps.setInt(2, rid);
       ps.setInt(3, fbid);
       re = ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static HashMap<Integer, FbMissionPrizeBean> selectMissionPrize(int fbid, int mid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HashMap map = new HashMap();
     FbMissionPrizeBean fb = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_mission_prize where fbid=? and missionid=?");
       ps.setInt(1, fbid);
       ps.setInt(2, mid);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         fb = new FbMissionPrizeBean();
         fb.setFbid(rs.getInt("fbid"));
         fb.setMissionid(rs.getInt("missionid"));
         fb.setPrize(rs.getInt("prize"));
         fb.setType(rs.getInt("type"));
         fb.setLimitime(rs.getInt("limitime"));
         fb.setObj(rs.getInt("obj"));
         fb.setNpcid(rs.getInt("bossid"));
         map.put(Integer.valueOf(rs.getInt("missionid")), fb);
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
     return map;
   }
 
   public static int selectKillNpcUser(int cid, int npcid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select role_id from xiyou_fb_score_logs where case_id=? and npc_id=?");
       ps.setInt(1, cid);
       ps.setInt(2, npcid);
 
       rs = ps.executeQuery();
       while (rs.next())
       {
         re = rs.getInt(1);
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
     return re;
   }
 
   public static HashMap<Integer, FbLostBloodBean> selectLostBloodSite(int fbid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HashMap map = new HashMap();
     FbLostBloodBean fb = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_lost_blood_site where fbid=?");
       ps.setInt(1, fbid);
 
       rs = ps.executeQuery();
       while (rs.next()) {
         fb = new FbLostBloodBean();
         fb.setId(rs.getInt("id"));
         fb.setFbid(rs.getInt("fbid"));
         int siteid = rs.getInt("siteid");
         fb.setSiteid(siteid);
         fb.setMsg(Tools.getString_ISO_8859_1_to_gbk(rs.getString("msg")));
         fb.setMissionid(rs.getInt("missionid"));
         fb.setLost(rs.getInt("lost"));
         fb.setCompleteid(rs.getInt("completeid"));
         fb.setCompletemsg(Tools.getString_ISO_8859_1_to_gbk(rs.getString("completemsg")));
 
         map.put(Integer.valueOf(siteid), fb);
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
     return map;
   }
 
   public static ArrayList<FbLostBloodBean> selectLostBloodSiteList(int fbid) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     FbLostBloodBean fb = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_lost_blood_site where fbid=?");
       ps.setInt(1, fbid);
 
       rs = ps.executeQuery();
       while (rs.next()) {
         fb = new FbLostBloodBean();
         fb.setId(rs.getInt("id"));
         fb.setFbid(rs.getInt("fbid"));
         fb.setSiteid(rs.getInt("siteid"));
         fb.setMsg(Tools.getString_ISO_8859_1_to_gbk(rs.getString("msg")));
         fb.setMissionid(rs.getInt("missionid"));
         fb.setLost(rs.getInt("lost"));
         fb.setCompleteid(rs.getInt("completeid"));
         fb.setCompletemsg(Tools.getString_ISO_8859_1_to_gbk(rs.getString("completemsg")));
 
         list.add(fb);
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
 
   public static HashMap<Integer, String> selectSiteMsg(int fbid, int type)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HashMap map = new HashMap();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_lost_blood_site where fbid=?");
       ps.setInt(1, fbid);
 
       rs = ps.executeQuery();
       while (rs.next())
         if (type == 0)
           map.put(Integer.valueOf(rs.getInt("siteid")), Tools.getString_ISO_8859_1_to_gbk(rs.getString("msg")));
         else
           map.put(Integer.valueOf(rs.getInt("completeid")), Tools.getString_ISO_8859_1_to_gbk(rs.getString("completemsg")));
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
     return map;
   }
 
   public static HashMap<Integer, FightAIBean> selectFbNpcPointUp(int fbid, int npcid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HashMap map = new HashMap();
     FightAIBean fb = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_npc_point_up where fbid=? and npcid=?");
       ps.setInt(1, fbid);
       ps.setInt(2, npcid);
 
       rs = ps.executeQuery();
       while (rs.next()) {
         fb = new FightAIBean();
         fb.setId(rs.getInt("id"));
         fb.setFbid(fbid);
         fb.setNpcid(npcid);
         fb.setMissionid(rs.getInt("missionid"));
         fb.setAp_p(rs.getInt("ap"));
         fb.setDf_p(rs.getInt("df"));
         fb.setSp_p(rs.getInt("sp"));
         fb.setHp_p(rs.getInt("hp"));
         fb.setDsl(rs.getFloat("dsl"));
         fb.setFjl(rs.getFloat("fjl"));
         fb.setFsbjl(rs.getFloat("fsbjl"));
         fb.setFzl(rs.getFloat("fzl"));
         fb.setKd(rs.getFloat("kd"));
         fb.setKfjn(rs.getFloat("kfjn"));
         fb.setKfs(rs.getFloat("kfs"));
         fb.setKrl(rs.getFloat("krl"));
         fb.setKwb(rs.getFloat("kwb"));
         fb.setKwk(rs.getFloat("kwk"));
         fb.setKwldj(rs.getFloat("kwldj"));
         fb.setKxhp(rs.getFloat("kwldj"));
         fb.setKyh(rs.getFloat("kyh"));
         fb.setKll(rs.getFloat("kll"));
         fb.setLjl(rs.getFloat("ljl"));
         fb.setMzl(rs.getFloat("mzl"));
         fb.setWlbjl(rs.getFloat("wlbjl"));
         fb.setZml(rs.getFloat("zml"));
 
         map.put(Integer.valueOf(npcid), fb);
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
     return map;
   }
 
   public static int selectFightNumByFbid(int fbid, int rid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select count(*) as num from xiyou_fb_case a, xiyou_fb_case_player b where a.status=2 and a.id=b.case_id and a.fb_id=? and b.role_id=?");
       ps.setInt(1, fbid);
       ps.setInt(2, rid);
 
       rs = ps.executeQuery();
       while (rs.next())
         re = rs.getInt("num");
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
     return re;
   }
 
   public static int updateFbSwich(int fbid, int type)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_fb_main set isopen=? where id=?");
       ps.setInt(1, type);
       ps.setInt(2, fbid);
       re = ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static FbStealBean selectFbSteal(int fbid, int siteid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     FbStealBean fs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_steal where fbid=? and siteid=?");
       ps.setInt(1, fbid);
       ps.setInt(2, siteid);
 
       rs = ps.executeQuery();
       while (rs.next()) {
         fs = new FbStealBean();
         fs.setId(rs.getInt("id"));
         fs.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         fs.setFbid(fbid);
         fs.setSiteid(siteid);
         fs.setType(rs.getInt("type"));
         fs.setComplete(rs.getInt("complete"));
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
     return fs;
   }
 
   public static ArrayList<Integer> clearFbStealGoods(int fbid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_steal where fbid=? and type=0");
       ps.setInt(1, fbid);
 
       rs = ps.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("complete")));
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
 
   public static ArrayList<FbStealEventBean> selectFbStealEvent(int stealid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     FbStealEventBean fs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_steal_event where stealid=?");
       ps.setInt(1, stealid);
 
       rs = ps.executeQuery();
       while (rs.next()) {
         fs = new FbStealEventBean();
         fs.setId(rs.getInt("id"));
         fs.setStealid(rs.getInt("stealid"));
         fs.setType(rs.getInt("type"));
         fs.setNum(rs.getInt("num"));
         fs.setGid(rs.getInt("gid"));
         fs.setProS(rs.getInt("proS"));
         fs.setProE(rs.getInt("proE"));
         list.add(fs);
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
 
   public static int selectStealLog(int cid, int stealid, int type, int gid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_steal_log where cid=? and stealid=? and type=? and gid=?");
       ps.setInt(1, cid);
       ps.setInt(2, stealid);
       ps.setInt(3, type);
       ps.setInt(4, gid);
 
       rs = ps.executeQuery();
       if (rs.next())
         re = 1;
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
     return re;
   }
 
   public static int selectLastCid(int rid) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int cid = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select case_id from xiyou_fb_case_player where role_id=? order by createdate desc limit 1");
       ps.setInt(1, rid);
 
       rs = ps.executeQuery();
       if (rs.next())
         cid = rs.getInt("case_id");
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
     return cid;
   }
 
   public static int insertStealLog(int cid, int stealid, int roleid, int type, int gid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_fb_steal_log(cid, stealid, roleid, type, gid, createtime) values (?, ?, ?, ?, ?, now())");
       ps.setInt(1, cid);
       ps.setInt(2, stealid);
       ps.setInt(3, roleid);
       ps.setInt(4, type);
       ps.setInt(5, gid);
       re = ps.executeUpdate();
     }
     catch (Exception e) {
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
     return re;
   }
 
   public static int selectFbPrizeNumToday(int rid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int num = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select count(*) as num from xiyou_fb_prize_log where TO_DAYS(now()) = TO_DAYS(prize_date) and role_id=? and isawarded = 1");
       ps.setInt(1, rid);
       rs = ps.executeQuery();
       while (rs.next())
         num = rs.getInt("num");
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
     return num;
   }
 
   public static int getFBIDByMission(int mission_id) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int rtn = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_mission where mission_id = ?");
       ps.setInt(1, mission_id);
       rs = ps.executeQuery();
       if (rs.next())
         rtn = rs.getInt("fb_id");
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
     return rtn;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.FbDAO
 * JD-Core Version:    0.6.2
 */