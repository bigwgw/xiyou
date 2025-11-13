 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FightAIAttackDetail;
 import com.game.xiyou.bean.FightAIAttackTactics;
 import com.game.xiyou.bean.FightAIBean;
 import com.game.xiyou.bean.FightAITacticsPriority;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.UserSkill;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class FightAIDAO
 {
   public static String SELECT_AI_BY_NPC_ROLETYPE = "select * from xiyou_fight_ai where npc_type = ? and (npc_sex = ? or npc_sex = 2) order by rand() limit 1";
   public static String SELECT_AI_BY_NPC_ROLETYPE_SORT5 = "select * from xiyou_fight_ai where npc_type = 0 order by rand() limit 1";
   public static String SELECT_AI_ATTACK_TACTICS = "select * from xiyou_fight_ai_attack_tactics where ai_id = ?";
   public static String SELECT_AI_ATTACK_DETAIL = "select * from xiyou_fight_ai_attack_detail where attack_id = ?";
   public static String SELECT_AI_TACTICS_PRIORITY = "select * from xiyou_fight_ai_attack_priority where attack_tactics_id = ? order by lvl asc";
 
   public static String SELECT_RAND_NPC = "SELECT * FROM xiyou_npc_attribute where sort = ? and id <> 35 and id <> 829 and id <> 830 and id <> 2071 and id <> 20956 and id <> 1166 and id <> 796 order by rand() limit 1";
 
   public static String SELECT_RAND_NPC_BY_SORT_OPENLVL = "SELECT * FROM xiyou_npc_attribute where sort = ? and open_lvl = ? and id <> 35 and id <> 829 and id <> 830 order by rand() limit 1";
 
   public static String SELECT_SKILL_INFO = "select * from xiyou_skill where id = ?";
 
   public static UserSkill getSkillInfo(int skillid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserSkill bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SKILL_INFO);
       pstmt.setInt(1, skillid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new UserSkill();
         bean.setSkillid(rs.getInt("id"));
         bean.setTypeid(rs.getInt("typeid"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setShortname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("shortname")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setPic(rs.getString("pic"));
         bean.setEffect_side(rs.getInt("effect_side"));
         if ((bean.getId() == 6) || (bean.getId() == 7) || (bean.getId() == 15) || (bean.getId() == 16))
           bean.setEffect_side(1);
         else
           bean.setEffect_side(0);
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
 
   public static NPCBean getRandNpcBySort(int sort) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     NPCBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_RAND_NPC);
       pstmt.setInt(1, sort);
       rs = pstmt.executeQuery();
       if (rs.next()) {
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
 
   public static NPCBean getRandNpcBySort(int sort, int roletype) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     NPCBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_npc_attribute where sort = ? and roletype = ? order by rand() limit 1");
       pstmt.setInt(1, sort);
       pstmt.setInt(2, roletype);
       rs = pstmt.executeQuery();
       if (rs.next()) {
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
 
   public static NPCBean getRandNpcByID(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     NPCBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_npc_attribute where id = ?");
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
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
 
   public static FightAIBean getRandAiByNpcType(int npcType, int npcSex)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     FightAIBean f = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_AI_BY_NPC_ROLETYPE);
       pstmt.setInt(1, npcType);
       pstmt.setInt(2, npcSex);
       rs = pstmt.executeQuery();
       if (rs.next()) {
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
 
   public static FightAIBean getRandAiByNpcTypeSort5() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     FightAIBean f = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_AI_BY_NPC_ROLETYPE_SORT5);
       rs = pstmt.executeQuery();
       if (rs.next()) {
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
 
   public static FightAIBean getRandAiByID(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     FightAIBean f = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_fight_ai where id = " + id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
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
 
   public static FightAIBean getRandAiByNpcType(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     FightAIBean f = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_fight_ai where id = " + id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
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
 
   public static ArrayList<FightAIAttackTactics> getAIAttackTactics(int ai_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_AI_ATTACK_TACTICS);
       pstmt.setInt(1, ai_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightAIAttackTactics a = new FightAIAttackTactics();
         a.setId(rs.getInt("id"));
         a.setAttack_id(rs.getInt("attack_id"));
         a.setCon_type_id(rs.getInt("con_type_id"));
         a.setB_rand(rs.getInt("b_rand"));
         a.setE_rand(rs.getInt("e_rand"));
         list.add(a);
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
 
   public static ArrayList<FightAIAttackDetail> getAIAttackDetail(int attack_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_AI_ATTACK_DETAIL);
       pstmt.setInt(1, attack_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightAIAttackDetail a = new FightAIAttackDetail();
         a.setB_rand(rs.getInt("b_rand"));
         a.setE_rand(rs.getInt("e_rand"));
         a.setAttack_type(rs.getInt("attack_type"));
         a.setType_id(rs.getInt("type_id"));
         list.add(a);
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
 
   public static ArrayList<FightAITacticsPriority> getAITacticsPriority(int tactics_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_AI_TACTICS_PRIORITY);
       pstmt.setInt(1, tactics_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightAITacticsPriority a = new FightAITacticsPriority();
         a.setPriority_type_id(rs.getInt("priority_type_id"));
         a.setLvl(rs.getInt("lvl"));
         list.add(a);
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
 
   public static NPCBean getRandNpcBySortOpenLvl(int sort, int open_lvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     NPCBean bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_RAND_NPC_BY_SORT_OPENLVL);
       pstmt.setInt(1, sort);
       pstmt.setInt(2, open_lvl);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new NPCBean();
         bean.setNpcid(rs.getInt("id"));
         bean.setType_id(rs.getInt("type_id"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setSort(rs.getInt("sort"));
         bean.setOpen_lvl(rs.getInt("open_lvl"));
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.FightAIDAO
 * JD-Core Version:    0.6.2
 */