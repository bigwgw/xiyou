 package com.game.xiyou.fight;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FbCacheBean;
 import com.game.xiyou.bean.FbCaseBean;
 import com.game.xiyou.bean.FbCaseMission;
 import com.game.xiyou.bean.FbCasePlayerBean;
 import com.game.xiyou.bean.FbFinishBean;
 import com.game.xiyou.bean.FbLostBloodBean;
 import com.game.xiyou.bean.FbPrizeBean;
 import com.game.xiyou.bean.FightAIAttackDetail;
 import com.game.xiyou.bean.FightAIAttackTactics;
 import com.game.xiyou.bean.FightAIBean;
 import com.game.xiyou.bean.FightAICortegeBean;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.RoleLastLog;
 import com.game.xiyou.bean.TeamNpc;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.db.FbDAO;
 import com.game.xiyou.db.FbLogDAO;
 import com.game.xiyou.db.FightAIDAO;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.FbAchievementLogic;
 import com.game.xiyou.logic.FbLogic;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.HashMap;
 import java.util.Iterator;
 import java.util.Random;
 import java.util.Set;
 
 public class FbManager
 {
   public static final int AINPC_ID = 200000000;
   public static boolean OPEN_FB = true;
   public static final int fbStart = 9;
   public static boolean b = false;
   public static final int chat_rid = 700;
   public static final long chat_time = 300000L;
   public static final int gid = 34;
   public static final HashMap<Integer, String> keys = new HashMap();
 
   public static final ArrayList<Integer> keyids = new ArrayList();
 
   public static HashMap<Integer, FbCacheBean> usermap = new HashMap();
 
   public static HashMap<String, Integer> fightboss = new HashMap();
 
   public static HashMap<Integer, FbCaseBean> fightcase = new HashMap();
 
   public static HashMap<Integer, FbLostBloodBean> lostbloods = new HashMap();
 
   public static HashMap<Integer, ArrayList<Integer>> msg = new HashMap();
 
   public static HashMap<Integer, ArrayList<Integer>> msgdoor = new HashMap();
 
   public static HashMap<Integer, ArrayList<Integer>> steals = new HashMap();
 
   public static HashMap<Integer, Integer> stealfight = new HashMap();
 
   public static HashMap<Integer, String> getKeys()
   {
     if (keys.size() == 0) {
       keys.put(Integer.valueOf(942), "366,367");
       keys.put(Integer.valueOf(949), "368");
       keys.put(Integer.valueOf(921), "364");
       keys.put(Integer.valueOf(922), "364");
     }
 
     return keys;
   }
 
   public static ArrayList<Integer> getKeyIds()
   {
     keyids.size();
 
     return keyids;
   }
 
   public static FightAtt changePlayerFightAtt(FightAtt att, int areaid)
   {
     att.setSceneid(areaid);
 
     HashMap map = FbLogic.selectBuff(areaid);
     if ((map.size() == 0) || (map.get("roletype") == null) || 
       (map.get("random_num") == null)) {
       return att;
     }
 
     int zytype = att.getBaseRoletype();
 
     int roletype = Integer.parseInt(map.get("roletype"));
     if ((roletype.indexOf(zytype) < 0) && (roletype != 0)) {
       return att;
     }
 
     int random_num = Integer.parseInt(map.get("random_num"));
 
     ArrayList sitelist = FbLogic.selectSite(Integer.parseInt(map.get("id")), random_num);
     if ((sitelist == null) || (sitelist.size() == 0)) {
       return att;
     }
 
     for (HashMap sitemap : sitelist) {
       if ((sitemap != null) && (sitemap.size() > 0)) {
         int bufftype = Integer.parseInt(sitemap.get("bufftype"));
         if (bufftype > 0) {
           float effect = Float.parseFloat(sitemap.get("effect"));
           if (effect > 0.0F) {
             float per = 0.0F;
             if (bufftype > 2)
               per = effect / 100.0F;
             else {
               per = (100.0F + effect) / 100.0F;
             }
             switch (bufftype) {
             case 1:
               att.setAp((int)Math.floor(att.getAp() * per));
               break;
             case 2:
               att.setDF((int)Math.floor(att.getDf() * per));
               break;
             case 3:
               att.setMzl(att.getMzl() + per);
               break;
             case 4:
               att.setLjl(att.getLjl() + per);
               break;
             case 5:
               att.setWlbjl(att.getWlbjl() + per);
               break;
             case 6:
               att.setZml(att.getZml() + per);
               break;
             case 7:
               att.setDsl(att.getDsl() + per);
               break;
             case 8:
               att.setFjl(att.getFjl() + per);
               break;
             case 9:
               att.setFzl(att.getFzl() + per);
               break;
             case 10:
               att.setFsbjl(att.getFsbjl() + per);
               break;
             case 11:
               att.setKwldj(att.getKwldj() + per);
               break;
             case 12:
               att.setKwk(att.getKwk() + per);
               break;
             case 13:
               att.setKrl(att.getKrl() + per);
               break;
             case 14:
               att.setKfjn(att.getKfjn() + per);
               break;
             case 15:
               att.setKfs(att.getKfs() + per);
               break;
             case 16:
               att.setKyh(att.getKyh() + per);
               break;
             case 17:
               att.setKll(att.getKll() + per);
               break;
             case 18:
               att.setKd(att.getKd() + per);
             }
           }
 
         }
 
       }
 
     }
 
     return att;
   }
 
   public static void skillbuff(FightAtt att, UserSkill skill)
   {
     int skillid = skill.getSkillid();
 
     HashMap map = FbLogic.selectSkill(att.getSceneid(), skillid);
     if ((map == null) || (map.size() == 0)) {
       skill.setUseCount_fb(0);
       return;
     }
 
     float effect = Float.parseFloat(map.get("effect"));
     float per = effect / 100.0F;
 
     if (per == 0.0F) {
       skill.setUseCount_fb(0);
     }
     skill.setUseCount_fb((int)Math.floor(skill.getUseCount() * per));
   }
 
   private static int getAINpcLvl(int difficult, int player_lvl)
   {
     int npc_lvl = 0;
     switch (difficult)
     {
     case 0:
       npc_lvl = SanGuoUtil.getRan(6) + player_lvl - 10;
       break;
     case 1:
       npc_lvl = SanGuoUtil.getRan(11) - 5 + player_lvl;
       break;
     case 2:
       npc_lvl = SanGuoUtil.getRan(6) + 5 + player_lvl;
       break;
     case 3:
       npc_lvl = SanGuoUtil.getRan(11) + 10 + player_lvl;
       break;
     default:
       npc_lvl = SanGuoUtil.getRan(21) + 10 + player_lvl;
     }
 
     return npc_lvl;
   }
 
   public static UserSkill updateSkill(int ai_lvl, UserSkill skill, int difficult)
   {
     skill.setEffecttype(SkillEffect.EFFECTTYPE_COMMAND);
     if ((ai_lvl < 20) && (ai_lvl >= 10)) {
       skill.setGrade(1);
       skill.setUseCount(getUseCount(difficult, 6000));
     } else if (ai_lvl < 30) {
       skill.setGrade(2);
       skill.setUseCount(getUseCount(difficult, 12000));
     } else if (ai_lvl < 50) {
       skill.setGrade(3);
       skill.setUseCount(getUseCount(difficult, 18000));
     } else if (ai_lvl < 70) {
       skill.setGrade(4);
       skill.setUseCount(getUseCount(difficult, 24000));
     } else if (ai_lvl < 90) {
       skill.setGrade(5);
       skill.setUseCount(getUseCount(difficult, 30000));
     } else if (ai_lvl < 110) {
       skill.setEffecttype(SkillEffect.EFFECTTYPE_HUAJING);
       skill.setGrade(1);
       skill.setUseCount(getUseCount(difficult, 20000));
     } else if (ai_lvl >= 110) {
       skill.setEffecttype(SkillEffect.EFFECTTYPE_HUAJING);
       skill.setGrade(2);
       skill.setUseCount(getUseCount(difficult, 20000));
     }
 
     return skill;
   }
 
   private static int getUseCount(int difficult, int useCount)
   {
     switch (difficult)
     {
     case 0:
       useCount = SanGuoUtil.floatToint(useCount * 0.4F);
       break;
     case 1:
       useCount = SanGuoUtil.floatToint(useCount * 0.6F);
       break;
     case 2:
       useCount = SanGuoUtil.floatToint(useCount * 0.8F);
       break;
     case 3:
       break;
     }
 
     return useCount;
   }
 
   public static ArrayList<FightAICortegeBean> getFBAINpcList(int bossid, int player_lvl)
   {
     ArrayList npcList = new ArrayList();
 
     ArrayList list = FbLogic.getDifficulty(bossid);
     int diff = ((Integer)list.get(0)).intValue();
 
     NPCBean npc = FbLogic.getAI(bossid);
     if (npc == null)
     {
       return npcList;
     }
 
     FightAIBean ai = FbLogic.getBossKx(bossid);
     ai.setId(((Integer)list.get(1)).intValue());
     if (ai == null)
     {
       return npcList;
     }
 
     ArrayList skills = FbLogic.getNpcSkillBySkillid(bossid);
     FightAICortegeBean bean = new FightAICortegeBean();
     bean.setAiBean(ai);
     bean.setId(npc.getNpcid());
     bean.setLvl(npc.getLvl());
     bean.setName(npc.getName());
     bean.setSex(npc.getSex());
     bean.setRoletype(npc.getRoletype());
     bean.setSort(npc.getSort());
     bean.setPic(npc.getPic());
     bean.setNpc_base_id(npc.getBase_npc_id());
     bean.setZcd(100);
     bean.setMqd(200000);
     bean.setExp(SanGuoLogic.getCurLvlNeedExpCount(npc.getLvl()));
     bean.setMp(99999);
     bean.setHp(npc.getHp());
     bean.setHp_p(npc.getHp_p());
     bean.setSp_p(npc.getSp());
     bean.setAp_p(npc.getAp());
     bean.setAp_ini(0);
     bean.setSp_ini(0);
     bean.setCzl(npc.getCzl());
     bean.setOpen_lvl(npc.getOpen_lvl());
     bean.setResourceid(npc.getResourceid());
     bean.setWood(npc.getWood());
 
     ArrayList tactics = FightAIDAO.getAIAttackTactics(ai.getId());
     Iterator localIterator2;
     for (Iterator localIterator1 = tactics.iterator(); localIterator1.hasNext(); 
       localIterator2.hasNext())
     {
       FightAIAttackTactics t = (FightAIAttackTactics)localIterator1.next();
 
       ArrayList attackDetails = FightAIDAO.getAIAttackDetail(t.getAttack_id());
       localIterator2 = attackDetails.iterator(); continue; attackDetail = (FightAIAttackDetail)localIterator2.next();
 
       if (attackDetail.getAttack_type() == 2)
       {
         UserSkill base_info = FightAI.getFightAISkillInfo(attackDetail.getType_id());
         UserSkill skill = new UserSkill();
         skill.setSkillid(attackDetail.getType_id());
         skill.setName(base_info.getName());
         skill.setDescr(base_info.getDescr());
         skill.setTypeid(base_info.getTypeid());
         skill.setEffect_side(base_info.getEffect_side());
         if (npc.getLvl() < 20)
         {
           skill.setEffecttype(SkillEffect.EFFECTTYPE_COMMAND);
           skill.setGrade(1);
         }
         else if (npc.getLvl() < 30)
         {
           skill.setEffecttype(SkillEffect.EFFECTTYPE_COMMAND);
           skill.setGrade(2);
         }
         else if (npc.getLvl() < 50)
         {
           skill.setEffecttype(SkillEffect.EFFECTTYPE_COMMAND);
           skill.setGrade(3);
         }
         else if (npc.getLvl() < 70)
         {
           skill.setEffecttype(SkillEffect.EFFECTTYPE_COMMAND);
           skill.setGrade(4);
         }
         else if (npc.getLvl() < 90)
         {
           skill.setEffecttype(SkillEffect.EFFECTTYPE_COMMAND);
           skill.setGrade(5);
         }
         else if (npc.getLvl() < 110)
         {
           skill.setEffecttype(SkillEffect.EFFECTTYPE_HUAJING);
           skill.setGrade(1);
         }
         else
         {
           skill.setEffecttype(SkillEffect.EFFECTTYPE_HUAJING);
           skill.setGrade(2);
         }
         skill.setUseCount(3000 * skill.getGrade());
 
         bean.addAiNpcSkill(skill);
       }
 
     }
 
     npcList.add(bean);
 
     boolean isRand = isRandAI(((Integer)list.get(0)).intValue());
 
     ArrayList soldiers = FbLogic.getSoldiersList(bossid);
     if (soldiers == null)
     {
       return npcList;
     }
     int num;
     int i;
     for (FightAIAttackDetail attackDetail = soldiers.iterator(); attackDetail.hasNext(); 
       i < num)
     {
       TeamNpc t = (TeamNpc)attackDetail.next();
       int npcid = t.getNpcid();
       num = t.getNum();
 
       list = FbLogic.getDifficulty(npcid);
       npc = FbLogic.getAI(npcid);
       NPCBean n = npc;
 
       n.setLvl(getAINpcLvl(diff, player_lvl));
       if (isRand)
         ai = FbLogic.getAIKx(((Integer)list.get(1)).intValue());
       else {
         ai = FightAIDAO.getRandAiByNpcType(npc.getRoletype(), npc.getSex());
       }
 
       i = 0; continue;
       bean = initAiNpc(npcid, diff, n.getLvl(), npc, ai);
       npcList.add(bean);
 
       i++;
     }
 
     return npcList;
   }
 
   public static FightAICortegeBean initAiNpc(int id, int difficult, int npc_lvl, NPCBean model, FightAIBean ai)
   {
     float czl = 0.0F;
     int pointV = npc_lvl * 8 / 2;
     int hp_p = npc_lvl; int ap_p = npc_lvl; int sp_p = npc_lvl; int mp_p = npc_lvl;
     int hp_ini = 0; int ap_ini = 0; int sp_ini = 0; int mp_ini = 0; int hp = 0; int mp = 0;
 
     if ((ai.getAp_p() == 0) && (ai.getHp_p() == 0) && (ai.getMp_p() == 0) && (ai.getSp_p() == 0))
     {
       while (pointV-- > 0)
       {
         switch (SanGuoUtil.getRan(4))
         {
         case 0:
           hp_p++;
           break;
         case 1:
           ap_p++;
           break;
         case 2:
           sp_p++;
           break;
         case 3:
           mp_p++;
         }
       }
 
     }
     else
     {
       hp_p += pointV * ai.getHp_p() / 4;
       sp_p += pointV * ai.getSp_p() / 4;
       mp_p += pointV * ai.getMp_p() / 4;
       ap_p += pointV * ai.getAp_p() / 4;
     }
 
     if (model.getCzl_ini_max() - model.getCzl_ini_min() > 0.0F)
     {
       int temp = SanGuoUtil.getRan(
         SanGuoUtil.floatToint((model.getCzl_ini_max() - model.getCzl_ini_min()) * 100.0F));
       czl = model.getCzl_ini_min() + temp / 100.0F;
     }
 
     hp_ini = SanGuoUtil.getRan(model.getHp_ini_max() - model.getHp_ini_min() + 1) + model.getHp_ini_min();
     ap_ini = SanGuoUtil.getRan(model.getAp_ini_max() - model.getAp_ini_min() + 1) + model.getAp_ini_min();
     sp_ini = SanGuoUtil.getRan(model.getSp_ini_max() - model.getSp_ini_min() + 1) + model.getSp_ini_min();
     mp_ini = SanGuoUtil.getRan(model.getMp_ini_max() - model.getMp_ini_min() + 1) + model.getMp_ini_min();
 
     hp = Formulary.calcNpcMaxHp(npc_lvl, hp_p, czl, hp_ini);
     mp = 99999;
 
     FightAICortegeBean bean = new FightAICortegeBean();
     bean.setAiBean(ai);
     bean.setId(id);
     bean.setLvl(npc_lvl);
     bean.setName(getAINpcName(model.getRoletype(), npc_lvl));
     bean.setSex(model.getSex());
     bean.setRoletype(model.getRoletype());
     bean.setSort(model.getSort());
     bean.setPic(model.getPic());
     bean.setNpc_base_id(model.getBase_npc_id());
     bean.setZcd(100);
     bean.setMqd(200000);
     bean.setExp(SanGuoLogic.getCurLvlNeedExpCount(npc_lvl));
     bean.setMp(mp);
     bean.setHp(hp);
     bean.setSp_p(sp_p);
     bean.setHp_p(hp_p);
     bean.setMp_p(mp_p);
     bean.setAp_p(ap_p);
     bean.setHp_ini(hp_ini);
     bean.setAp_ini(ap_ini);
     bean.setSp_ini(sp_ini);
     bean.setMp_ini(mp_ini);
     bean.setCzl(czl);
     bean.setOpen_lvl(model.getOpen_lvl());
 
     ArrayList tactics = FightAIDAO.getAIAttackTactics(ai.getId());
     Iterator localIterator2;
     for (Iterator localIterator1 = tactics.iterator(); localIterator1.hasNext(); 
       localIterator2.hasNext())
     {
       FightAIAttackTactics t = (FightAIAttackTactics)localIterator1.next();
 
       ArrayList attackDetails = FightAIDAO.getAIAttackDetail(t.getAttack_id());
       localIterator2 = attackDetails.iterator(); continue; FightAIAttackDetail attackDetail = (FightAIAttackDetail)localIterator2.next();
 
       if (attackDetail.getAttack_type() == 2)
       {
         UserSkill base_info = FightAI.getFightAISkillInfo(attackDetail.getType_id());
         UserSkill skill = new UserSkill();
         skill.setSkillid(attackDetail.getType_id());
         skill.setName(base_info.getName());
         skill.setDescr(base_info.getDescr());
         skill.setTypeid(base_info.getTypeid());
         skill.setEffect_side(base_info.getEffect_side());
         if (npc_lvl < 20)
         {
           skill.setEffecttype(SkillEffect.EFFECTTYPE_COMMAND);
           skill.setGrade(1);
         }
         else if (npc_lvl < 30)
         {
           skill.setEffecttype(SkillEffect.EFFECTTYPE_COMMAND);
           skill.setGrade(2);
         }
         else if (npc_lvl < 50)
         {
           skill.setEffecttype(SkillEffect.EFFECTTYPE_COMMAND);
           skill.setGrade(3);
         }
         else if (npc_lvl < 70)
         {
           skill.setEffecttype(SkillEffect.EFFECTTYPE_COMMAND);
           skill.setGrade(4);
         }
         else if (npc_lvl < 90)
         {
           skill.setEffecttype(SkillEffect.EFFECTTYPE_COMMAND);
           skill.setGrade(5);
         }
         else if (npc_lvl < 110)
         {
           skill.setEffecttype(SkillEffect.EFFECTTYPE_HUAJING);
           skill.setGrade(1);
         }
         else
         {
           skill.setEffecttype(SkillEffect.EFFECTTYPE_HUAJING);
           skill.setGrade(2);
         }
         skill.setUseCount(3000 * skill.getGrade());
 
         bean.addAiNpcSkill(skill);
       }
 
     }
 
     return bean;
   }
 
   public static boolean isRandAI(int difficult)
   {
     boolean b = false;
     int rand = SanGuoUtil.getRan(100) + 1;
 
     switch (difficult)
     {
     case 0:
       if (rand <= 30) {
         b = true;
       }
       break;
     case 1:
       if (rand <= 40) {
         b = true;
       }
       break;
     case 2:
       if (rand <= 50) {
         b = true;
       }
       break;
     case 3:
       if (rand <= 60) {
         b = true;
       }
       break;
     case 4:
       if (rand <= 70) {
         b = true;
       }
       break;
     }
 
     return b;
   }
 
   private static String getAINpcName(int roleType, int npc_lvl)
   {
     String name = "";
     switch (roleType)
     {
     case 1:
       if (npc_lvl <= 30)
       {
         name = "锐士";
       }
       else if (npc_lvl <= 50)
       {
         name = "偏将";
       }
       else if (npc_lvl <= 70)
       {
         name = "骁将";
       }
       else if (npc_lvl <= 90)
       {
         name = "先锋";
       }
       else if (npc_lvl <= 110)
       {
         name = "猛将";
       }
       else if (npc_lvl <= 130)
       {
         name = "大将";
       }
       else if (npc_lvl <= 150)
       {
         name = "大帅";
       }
       else
       {
         name = "大都督";
       }
       break;
     case 2:
       if (npc_lvl <= 30)
       {
         name = "师爷";
       }
       else if (npc_lvl <= 50)
       {
         name = "主簿";
       }
       else if (npc_lvl <= 70)
       {
         name = "长史";
       }
       else if (npc_lvl <= 90)
       {
         name = "御史";
       }
       else if (npc_lvl <= 110)
       {
         name = "谋士";
       }
       else if (npc_lvl <= 130)
       {
         name = "祭酒";
       }
       else if (npc_lvl <= 150)
       {
         name = "军师";
       }
       else
       {
         name = "大鸿胪";
       }
       break;
     case 3:
       if (npc_lvl <= 30)
       {
         name = "隐士";
       }
       else if (npc_lvl <= 50)
       {
         name = "半仙";
       }
       else if (npc_lvl <= 70)
       {
         name = "术士";
       }
       else if (npc_lvl <= 90)
       {
         name = "法师";
       }
       else if (npc_lvl <= 110)
       {
         name = "大师";
       }
       else if (npc_lvl <= 130)
       {
         name = "仙师";
       }
       else if (npc_lvl <= 150)
       {
         name = "天师";
       }
       else
       {
         name = "大祭司";
       }
       break;
     }
     return name;
   }
 
   public static boolean isOpen(long time)
   {
     boolean b = false;
 
     int begin = 9;
     int end = 24;
 
     ArrayList list = FbLogic.selectFbMain();
     if (list == null) {
       return b;
     }
 
     Calendar calendar = Calendar.getInstance();
 
     if ((calendar.get(11) >= begin) && (calendar.get(11) < end)) {
       b = true;
     }
 
     return b;
   }
 
   public static void initFb()
   {
     FbLogic.ResetFbStatu();
 
     ArrayList list = FbLogic.selectFbMainRand3();
 
     FbLogic.UpdateFbStatu(list);
   }
 
   public static boolean chickCaseEnd(int rid)
   {
     if ((usermap.size() != 0) && (fightcase.size() != 0)) {
       if (usermap.get(Integer.valueOf(rid)) == null) {
         return false;
       }
       int cid = ((FbCacheBean)usermap.get(Integer.valueOf(rid))).getCid();
 
       if (fightcase.get(Integer.valueOf(cid)) == null) {
         return false;
       }
       long end = ((FbCaseBean)fightcase.get(Integer.valueOf(cid))).getEndtime();
 
       if (System.currentTimeMillis() > end) {
         try {
           fightboss.remove(Integer.valueOf(cid));
           steals.remove(Integer.valueOf(cid));
           msg.remove(Integer.valueOf(cid));
           msgdoor.remove(Integer.valueOf(cid));
           FbLogic.updateFbCaseEnd(cid, 3, "", ((FbCacheBean)usermap.get(Integer.valueOf(rid))).getFbid());
         } catch (Exception e) {
           e.printStackTrace();
         }
         try {
           FbLogic.updateFbCasePlayerEnd(cid);
         } catch (Exception e) {
           e.printStackTrace();
         }
         return true;
       }
     }
     return false;
   }
 
   public static String sendPrize(ArrayList<FbFinishBean> list, int rid, int type, Session ses)
   {
     String str = "";
     Random rnd = new Random();
     int jv = rnd.nextInt(101);
     if (jv == 0) {
       jv = 1;
     }
     for (FbFinishBean ff : list) {
       if ((ff.getPrize_num_mix() <= jv) && (ff.getPrize_num_max() >= jv)) {
         String prize = ff.getPrize_goods_num();
         int n = 0;
         if (prize.split("-").length > 1) {
           n = rnd.nextInt(Integer.parseInt(prize.split("-")[1]) - Integer.parseInt(prize.split("-")[0]) + 1) + 
             Integer.parseInt(prize.split("-")[0]);
         }
         else {
           n = Integer.parseInt(prize);
         }
 
         switch (ff.getType()) {
         case 1:
           if (type == 1) {
             if (ff.getLvl() == 99) {
               n *= 2;
             }
             TempLogic.userAddMoney(rid, n, 125, 0, 1);
 
             FbLogDAO.insertFbPrizeLogBySubarea(ff.getFb_id(), ses.getRoleid(), 1, 1, n, 0);
           }
           str = "银两/" + n;
           break;
         case 2:
           if (type == 1) {
             if (ff.getLvl() == 99) {
               n *= 2;
             }
             TempLogic.userAddGold(rid, n, 126, 0, 1);
 
             FbLogDAO.insertFbPrizeLogBySubarea(ff.getFb_id(), ses.getRoleid(), 1, 2, n, 0);
           }
           str = "金砖/" + n;
           break;
         case 3:
           int standarExp = 0;
           if (type == 1) {
             if (ff.getLvl() == 99) {
               n *= 2;
             }
             standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * n;
             User.increateRoleExp(ses.getRoleid(), standarExp);
             User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
 
             FbLogDAO.insertFbPrizeLogBySubarea(ff.getFb_id(), ses.getRoleid(), 1, 3, standarExp, 0);
           }
           str = "倍经验/" + n;
           if (standarExp <= 0) break;
           str = "倍标准" + str;
 
           break;
         case 4:
           int[] L1 = { 38, 48, 58 };
           int num = 1;
           if (type == 1) {
             String[] nums = ff.getPrize_goods_num().split("-");
             int mix = 0;
             int max = 0;
 
             if (nums.length > 1) {
               mix = Integer.parseInt(nums[0]);
               max = Integer.parseInt(nums[1]);
               if (mix > max) {
                 mix = max;
                 max = Integer.parseInt(nums[0]);
               }
             }
 
             if (ff.getLvl() == 99) {
               num *= 2;
             }
 
             int t = rnd.nextInt(3);
             int gid = L1[t] + n - 1;
 
             Goods_Logic.userAddGoods(ses.getRoleid(), gid, num, 115);
 
             FbLogDAO.insertFbPrizeLogBySubarea(ff.getFb_id(), ses.getRoleid(), 1, 4, num, gid);
           }
           str = "级矿石*" + num + "/" + n;
           break;
         case 5:
           break;
         default:
           break;
         }
       }
     }
     return str;
   }
 
   public static int sendPrizeLvl(int order)
   {
     int re = 3;
     switch (order) {
     case 1:
       re = 1;
       break;
     case 2:
       re = 2;
       break;
     case 99:
       re = 99;
       break;
     default:
       re = 3;
     }
 
     return re;
   }
 
   public static void insertFbCaseMission(int c_id, int npc_id, int m_id, int m_state)
   {
     FbDAO.insertFbCaseMission(c_id, npc_id, m_id, m_state);
   }
   public static int getCaseKillNpcNum(int c_id, int npcid) {
     return FbDAO.getCaseKillNpcNum(c_id, npcid);
   }
   public static boolean updateFbCaseMission(int c_id, int m_id, int m_state, int roleid) {
     FluctuantCache.getInstance().terminateCacheObject("selectFbCaseMission|" + c_id + "|" + m_id);
     if (FbDAO.updateFbCaseMission(c_id, m_id, m_state, roleid) > 0) {
       return true;
     }
     return false;
   }
   public static boolean updateFbCaseMission(int c_id, int m_id, int m_state, int npc_id, int roleid) {
     FluctuantCache.getInstance().terminateCacheObject("selectFbCaseMission|" + c_id + "|" + m_id);
     if (FbDAO.updateFbCaseMission(c_id, m_id, m_state, npc_id, roleid) > 0) {
       return true;
     }
     return false;
   }
   public static ArrayList<FbCaseMission> selectFbCaseMission(int c_id) {
     ArrayList list = null;
     String key = "selectFbCaseMission|" + c_id;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = FbDAO.selectFbCaseMission(c_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static boolean isDoingFb(int roleid) {
     if (usermap.containsKey(Integer.valueOf(roleid))) {
       return true;
     }
     return false;
   }
 
   public static void fbChat()
   {
     for (Iterator localIterator1 = fightcase.keySet().iterator(); localIterator1.hasNext(); ) { int key = ((Integer)localIterator1.next()).intValue();
       FbCaseBean fbc = (FbCaseBean)fightcase.get(Integer.valueOf(key));
       long c = fbc.getEndtime() - System.currentTimeMillis();
       Iterator localIterator2;
       if ((c > 300000L) && (c % 300000L > 292000L) && (c % 300000L < 308000L)) {
         ArrayList li = FbLogic.selectFbCasePlayerByCid(key);
         for (localIterator2 = li.iterator(); localIterator2.hasNext(); ) { int rid = ((Integer)localIterator2.next()).intValue();
           if (usermap.get(Integer.valueOf(rid)) == null) {
             break;
           }
           Session ses = Session.getSession(rid);
           if ((ses != null) && (User.getUserCurSiteId(ses.getSid()) != 0)) {
             int siteid = User.getUserCurSiteId(ses.getSid());
             int m = (int)(c / 60000L);
             int s = (int)(c / 1000L % 60L);
             ChatLogic.addAreaChat(siteid, rid, "系统", "剩余时间:" + m + "分" + s + "秒");
             break;
           } }
       }
       else if ((c <= 360000L) && (c % 120000L > 112000L) && (c % 120000L < 128000L)) {
         ArrayList li = FbLogic.selectFbCasePlayerByCid(key);
         for (localIterator2 = li.iterator(); localIterator2.hasNext(); ) { int rid = ((Integer)localIterator2.next()).intValue();
           if (usermap.get(Integer.valueOf(rid)) == null) {
             break;
           }
           Session ses = Session.getSession(rid);
           if ((ses != null) && (User.getUserCurSiteId(ses.getSid()) != 0)) {
             int siteid = User.getUserCurSiteId(ses.getSid());
             int m = (int)(c / 60000L);
             int s = (int)(c / 1000L % 60L);
             ChatLogic.addAreaChat(siteid, rid, "系统", "剩余时间:" + m + "分" + s + "秒");
             break;
           }
         }
       }
     }
   }
 
   public static void checkTimeOver()
   {
     ArrayList removelist = new ArrayList();
 
     for (Iterator localIterator1 = fightcase.keySet().iterator(); localIterator1.hasNext(); ) { int key = ((Integer)localIterator1.next()).intValue();
       FbCaseBean fbc = (FbCaseBean)fightcase.get(Integer.valueOf(key));
 
       if (System.currentTimeMillis() > fbc.getEndtime())
       {
         FbLogic.updateFbCaseEnd(key, 3, "", fbc.getFbid());
         msg.remove(Integer.valueOf(key));
         msgdoor.remove(Integer.valueOf(key));
         fightboss.remove(Integer.valueOf(key));
         steals.remove(Integer.valueOf(key));
         removelist.add(Integer.valueOf(key));
 
         FbLogic.updateFbCasePlayerEnd(key);
         ArrayList li = FbLogic.selectFbCasePlayer(key);
         for (Iterator localIterator2 = li.iterator(); localIterator2.hasNext(); ) { int rid = ((Integer)localIterator2.next()).intValue();
           FluctuantCache.getInstance().terminateCacheObject("selectRuningFb|" + rid);
 
           int c = FbDAO.selectLastCid(rid);
           if (c == key)
           {
             int siteid = FbLogic.selectPlayerCaseSite(rid, key);
 
             Session ses = Session.getSession(rid);
             RoleLastLog sitelog = SanGuoDAO.getRoleLastLogs(rid);
             if (sitelog.getFromside2() == 0) {
               User.getUserHomePlace(ses.getSid());
             }
             SanGuoDAO.updateRoleSite(rid, siteid, siteid, 0);
             if (ses != null) {
               UserManager cache = User.getUserManagerCache(ses.getSid());
               cache.setSiteid(siteid);
 
               ses.setAttribute("fbd", "99/" + key);
             }
           }
         }
       }
     }
 
     for (localIterator1 = removelist.iterator(); localIterator1.hasNext(); ) { int key = ((Integer)localIterator1.next()).intValue();
       fightcase.remove(Integer.valueOf(key));
     }
   }
 
   public static HashMap<Integer, Integer> selectAchievement(int rid, int fbid, int cid)
   {
     ArrayList list = FbLogic.selectAchievement(rid, fbid);
     HashMap map = new HashMap();
     ArrayList li = null;
     int re = 0;
     int count = 0;
     int num = 0;
     ArrayList chievements = FbAchievementLogic.selectAchievementCount(fbid);
     for (Iterator localIterator1 = chievements.iterator(); localIterator1.hasNext(); ) { int i = ((Integer)localIterator1.next()).intValue();
       if (!list.contains(Integer.valueOf(i))) {
         switch (i) {
         case 1:
           map.put(Integer.valueOf(1), Integer.valueOf(0));
           re = FbAchievementLogic.completeCount(fbid, rid, cid);
           if (re > 0) {
             map.put(Integer.valueOf(1), Integer.valueOf(1));
             num++;
           }
           break;
         case 2:
           ArrayList kills = FbAchievementLogic.killNpc(cid, rid);
           ArrayList needs = FbAchievementLogic.selectDetailid(fbid, 2);
           re = 1;
           for (Iterator localIterator2 = needs.iterator(); localIterator2.hasNext(); ) { int npcid = ((Integer)localIterator2.next()).intValue();
             if (!kills.contains(Integer.valueOf(npcid))) {
               re = 0;
             }
             if (re == 1) {
               num++;
             }
           }
           map.put(Integer.valueOf(2), Integer.valueOf(re));
           break;
         case 3:
           re = FbAchievementLogic.notOut(cid);
           if (re == 0) {
             map.put(Integer.valueOf(3), Integer.valueOf(1));
             num++;
           }
           else {
             map.put(Integer.valueOf(3), Integer.valueOf(0));
           }
           break;
         case 4:
           li = FbAchievementLogic.selectDetailid(fbid, 4);
           if (li.size() != 0) {
             count = ((Integer)li.get(0)).intValue();
             re = FbAchievementLogic.completeCount(fbid, rid, cid);
             if (re >= count) {
               map.put(Integer.valueOf(4), Integer.valueOf(1));
               num++;
             }
             else {
               map.put(Integer.valueOf(4), Integer.valueOf(0));
             }
           }
           break;
         case 5:
           li = FbAchievementLogic.selectDetailid(fbid, 5);
           if (li.size() != 0) {
             int time = ((Integer)li.get(0)).intValue();
             re = FbAchievementLogic.timeLimit(cid, time * 60);
             map.put(Integer.valueOf(5), Integer.valueOf(re));
             if (re == 1) {
               num++;
             }
           }
           break;
         case 6:
           li = FbLogic.selectFbCasePlayer(cid);
           if (li.size() == 1) {
             map.put(Integer.valueOf(6), Integer.valueOf(1));
             num++;
           }
           else {
             map.put(Integer.valueOf(6), Integer.valueOf(0));
           }
           break;
         case 7:
           li = FbAchievementLogic.selectDetailid(fbid, 7);
           if (li.size() != 0) {
             count = ((Integer)li.get(0)).intValue();
             re = FbAchievementLogic.allScore(cid);
             if (re >= count) {
               map.put(Integer.valueOf(7), Integer.valueOf(1));
               num++;
             }
             else {
               map.put(Integer.valueOf(7), Integer.valueOf(0));
             }
           }
           break;
         case 8:
           li = FbAchievementLogic.selectDetailid(fbid, 8);
           if (li.size() != 0) {
             count = ((Integer)li.get(0)).intValue();
             re = FbAchievementLogic.oneScore(cid, rid);
             if (re >= count) {
               map.put(Integer.valueOf(8), Integer.valueOf(1));
               num++;
             }
             else {
               map.put(Integer.valueOf(8), Integer.valueOf(0));
             }
           }
           break;
         case 9:
           ArrayList kills2 = FbAchievementLogic.killNpc(cid, rid);
           li = FbAchievementLogic.selectDetailid(fbid, 9);
           if (li.size() != 0) {
             int npcid = ((Integer)li.get(0)).intValue();
             if (kills2.contains(Integer.valueOf(npcid))) {
               map.put(Integer.valueOf(9), Integer.valueOf(1));
               num++;
             }
             else {
               map.put(Integer.valueOf(9), Integer.valueOf(0));
             }
           }
           break;
         case 10:
           li = FbAchievementLogic.selectDetailid(fbid, 10);
           if (li.size() != 0) {
             count = ((Integer)li.get(0)).intValue();
             re = FbAchievementLogic.allScore(cid);
             if (re >= count) {
               map.put(Integer.valueOf(10), Integer.valueOf(1));
               num++;
             }
             else {
               map.put(Integer.valueOf(10), Integer.valueOf(0));
             }
           }
           break;
         }
       }
 
     }
 
     map.put(Integer.valueOf(-1), Integer.valueOf(num));
     return map;
   }
 
   public static String selectAchievementName(int type, int fbid)
   {
     String str = "";
     String re = "";
     switch (type) {
     case 1:
       str = "首次完成此副本";
       break;
     case 2:
       str = "单人击败全部BOSS";
       break;
     case 3:
       str = "队伍无人阵亡";
       break;
     case 4:
       re = FbAchievementLogic.selectAchievementDetail(fbid, type);
       str = "完成此副本" + re + "次";
       break;
     case 5:
       re = FbAchievementLogic.selectAchievementDetail(fbid, type);
       str = re + "分钟内完成副本";
       break;
     case 6:
       str = "单人通关副本";
       break;
     case 7:
       re = FbAchievementLogic.selectAchievementDetail(fbid, type);
       str = "队伍总战功达到" + re;
       break;
     case 8:
       re = FbAchievementLogic.selectAchievementDetail(fbid, type);
       str = "单人战功达到" + re;
       break;
     case 9:
       re = FbAchievementLogic.selectAchievementDetail(fbid, type);
       NPCBean npc = NPCLogic.getNpcInfo(Integer.parseInt(re));
       str = "击败" + npc.getName();
       break;
     case 10:
       re = FbAchievementLogic.selectAchievementDetail(fbid, type);
       str = "单人战功达到" + re;
       break;
     case 11:
       re = FbAchievementLogic.selectAchievementDetail(fbid, type);
       NPCBean npc = NPCLogic.getNpcInfo(Integer.parseInt(re));
       str = "击败" + npc.getName();
       break;
     case 12:
       re = FbAchievementLogic.selectAchievementDetail(fbid, type);
       NPCBean npc = NPCLogic.getNpcInfo(Integer.parseInt(re));
       str = "击败" + npc.getName();
       break;
     }
 
     return str;
   }
 
   public static void lostBloodSite()
   {
     for (Iterator localIterator = lostbloods.keySet().iterator(); localIterator.hasNext(); ) { int rid = ((Integer)localIterator.next()).intValue();
       Session ses = Session.getSession(rid);
 
       FbLostBloodBean lb = (FbLostBloodBean)lostbloods.get(Integer.valueOf(rid));
       if (usermap.containsKey(Integer.valueOf(rid)))
       {
         FbCaseMission mission = FbLogic.selectFbCaseMission(((FbCacheBean)usermap.get(Integer.valueOf(rid))).getCid(), lb.getMissionid());
         UserManager cache = User.getUserManagerCache(ses.getSid());
 
         if ((cache.getSiteid() != lb.getSiteid()) || (mission.getMission_state() == -1) || (mission.getMission_state() == 1000)) {
           lostbloods.remove(Integer.valueOf(rid));
         }
         else if (!User.isFight(ses.getSid())) {
           int hp = User.getHp(ses.getSid());
           int maxhp = User.getMaxHp(ses.getSid());
           int re = hp - (int)Math.ceil(maxhp * (lb.getLost() * 0.01F));
           if (re <= 0) {
             re = 1;
           }
           User.setCacheHp(ses.getSid(), re);
         }
       } }
   }
 
   public static FightAtt npcPointUp(FightAtt att, FightAIBean ai)
   {
     att.setAp(att.getAp() + ai.getAp_p());
     att.setDF(att.getDf() + ai.getDf_p());
     att.setSp(att.getSp() + ai.getSp_p());
     att.setHp(att.getHp() + ai.getHp_p());
 
     att.setDsl(att.getDsl() + ai.getDsl());
 
     att.setFjl(att.getFjl() + ai.getFjl());
 
     att.setFsbjl(att.getFsbjl() + ai.getFsbjl());
 
     att.setFzl(att.getFzl() + ai.getFzl());
 
     att.setKd(att.getKd() + ai.getKd());
 
     att.setKfjn(att.getKfjn() + ai.getKfjn());
 
     att.setKfs(att.getKfs() + ai.getKfs());
 
     att.setKrl(att.getKrl() + ai.getKrl());
 
     att.setKwb(att.getKwb() + ai.getKwb());
 
     att.setKwk(att.getKwk() + ai.getKwk());
 
     att.setKwldj(att.getKwldj() + ai.getKwldj());
 
     att.setKxhp(att.getKxhp() + ai.getKxhp());
 
     att.setKyh(att.getKyh() + ai.getKyh());
 
     att.setKll(att.getKll() + ai.getKll());
 
     att.setLjl(att.getLjl() + ai.getLjl());
 
     att.setMzl(att.getMzl() + ai.getMzl());
 
     att.setWlbjl(att.getWlbjl() + ai.getWlbjl());
 
     att.setZml(att.getZml() + ai.getZml());
     return att;
   }
   public static void insertFbDateLog() {
     ArrayList caselist = FbLogDAO.selectFbCase();
     int fcid;
     try {
       for (FbCaseBean fb : caselist) {
         fcid = 0;
         if (fb.getStatus() == 2) {
           fcid = fb.getCid();
         }
         FbLogDAO.insertFbCaseLogJoin(fb.getFbid(), SanGuoUtil.getSubAreaId(), fb.getCid(), fcid, fb.getStart());
       }
     } catch (Exception e) {
       e.printStackTrace();
     }
 
     ArrayList playlist = FbLogDAO.selectFbCasePlayer();
     int fplayer;
     try
     {
       for (FbCasePlayerBean players : playlist) {
         fplayer = 0;
         int prizelvl = 0;
         if (players.getStatus() == 2) {
           fplayer = players.getRid();
           prizelvl = players.getOrders();
         }
         FbLogDAO.insertFbCasePlayerLog(players.getFid(), SanGuoUtil.getSubAreaId(), players.getRid(), fplayer, prizelvl, players.getCreatedate());
       }
     } catch (Exception e) {
       e.printStackTrace();
     }
 
     ArrayList prizelist = FbLogDAO.selectFbPrize();
     try {
       for (FbPrizeBean prize : prizelist)
         FbLogDAO.insertFbPrizeLog(prize);
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     try
     {
       int hufu = FbLogDAO.selectFbHufu();
       FbLogDAO.insertFbHufuLog(hufu);
     } catch (Exception e) {
       e.printStackTrace();
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.FbManager
 * JD-Core Version:    0.6.2
 */