 package com.game.xiyou.fight;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FightAIAttackDetail;
 import com.game.xiyou.bean.FightAIAttackTactics;
 import com.game.xiyou.bean.FightAIBean;
 import com.game.xiyou.bean.FightAICortegeBean;
 import com.game.xiyou.bean.FightAITacticsPriority;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.db.FightAIDAO;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import java.util.Iterator;
 
 public class FightAI
 {
   public static final int CR_SORT_ID = 5;
   public static final int YC_SORT_ID = 4;
   public static final int JC_SORT_ID = 3;
   public static final int AINPC_ID = 200000000;
   public static int npctype = 1;
   public static int aiid = 7;
   public static int t_lvl = 1;
 
   public static ArrayList<FightAICortegeBean> getTreasureAINpcList(int player_lvl, int treasure_Lvl)
   {
     int ai_lvl = 1;
     int rand = SanGuoUtil.getRan(100) + 1;
     ArrayList sort_num = new ArrayList();
     switch (treasure_Lvl)
     {
     case 1:
       ai_lvl = 1;
       sort_num.add(new int[] { 4, 1 });
       sort_num.add(new int[] { 5, 1 });
       break;
     case 2:
       if (rand < 50)
       {
         ai_lvl = 1;
       }
       else
       {
         ai_lvl = 2;
       }
       sort_num.add(new int[] { 4, 1 });
       sort_num.add(new int[] { 5, 2 });
       break;
     case 3:
       if (rand < 40)
       {
         ai_lvl = 1;
       }
       else
       {
         ai_lvl = 2;
       }
       sort_num.add(new int[] { 4, 2 });
       sort_num.add(new int[] { 5, 2 });
       break;
     case 4:
       if (rand < 40)
       {
         ai_lvl = 1;
       }
       else
       {
         ai_lvl = 2;
       }
 
       sort_num.add(new int[] { 3, 1 });
       sort_num.add(new int[] { 4, 3 });
       break;
     case 5:
     case 6:
       if (rand < 40)
       {
         ai_lvl = 1;
       }
       else if (rand < 80)
       {
         ai_lvl = 2;
       }
       else
       {
         ai_lvl = 3;
       }
       sort_num.add(new int[] { 3, 2 });
       sort_num.add(new int[] { 4, 2 });
       break;
     case 7:
     case 8:
       if (rand < 55)
       {
         ai_lvl = 2;
       }
       else if (rand < 95)
       {
         ai_lvl = 3;
       }
       else
       {
         ai_lvl = 4;
       }
       sort_num.add(new int[] { 3, 3 });
       sort_num.add(new int[] { 4, 1 });
       break;
     case 9:
     case 10:
       if (rand < 40)
       {
         ai_lvl = 2;
       }
       else if (rand < 90)
       {
         ai_lvl = 3;
       }
       else
       {
         ai_lvl = 4;
       }
       sort_num.add(new int[] { 3, 4 });
     }
 
     return initAiNpcList(player_lvl, ai_lvl, sort_num);
   }
 
   public static ArrayList<FightAICortegeBean> getTreasureWBNpcList(int player_lvl)
   {
     int ai_lvl = 1;
     int rand = SanGuoUtil.getRan(100) + 1;
     ArrayList sort_num = new ArrayList();
     if (rand < 40)
     {
       ai_lvl = 1;
     }
     else
     {
       ai_lvl = 2;
     }
     sort_num.add(new int[] { 4, 2 });
     sort_num.add(new int[] { 5, 2 });
     return initWbNpcList(player_lvl, ai_lvl, sort_num);
   }
 
   public static FightAICortegeBean initAiNpc(int id, int ai_lvl, int npc_lvl, NPCBean model, FightAIBean ai)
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
     mp = Formulary.calcNpcMaxMp(npc_lvl, mp_p, czl, mp_ini);
 
     FightAICortegeBean bean = new FightAICortegeBean();
     bean.setAiBean(ai);
     bean.setId(id++);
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
 
     ArrayList tactics = getAIAttackTactics(ai.getId());
     Iterator localIterator2;
     for (Iterator localIterator1 = tactics.iterator(); localIterator1.hasNext(); 
       localIterator2.hasNext())
     {
       FightAIAttackTactics t = (FightAIAttackTactics)localIterator1.next();
 
       ArrayList attackDetails = getAIAttackDetail(t.getAttack_id());
       localIterator2 = attackDetails.iterator(); continue; FightAIAttackDetail attackDetail = (FightAIAttackDetail)localIterator2.next();
 
       if (attackDetail.getAttack_type() == 2)
       {
         UserSkill base_info = getFightAISkillInfo(attackDetail.getType_id());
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
         int stand_useCount = SkillLogic.getSkillMaxSld(skill.getEffecttype(), skill.getGrade());
         switch (ai_lvl)
         {
         case 1:
           skill.setUseCount(SanGuoUtil.floatToint(stand_useCount * 0.4F));
           break;
         case 2:
           skill.setUseCount(SanGuoUtil.floatToint(stand_useCount * 0.6F));
           break;
         case 3:
           skill.setUseCount(SanGuoUtil.floatToint(stand_useCount * 0.8F));
           break;
         case 4:
           skill.setUseCount(stand_useCount);
         }
 
         bean.addAiNpcSkill(skill);
       }
     }
 
     return bean;
   }
 
   private static ArrayList<FightAICortegeBean> initAiNpcList(int player_lvl, int ai_lvl, ArrayList<int[]> sort_num)
   {
     System.out.println("AI LOGS:初始化AI NPC战斗属性 ai_lvl=" + ai_lvl);
     ArrayList npcList = new ArrayList();
     int id = 200000000;
     int npc_num;
     for (Iterator localIterator = sort_num.iterator(); localIterator.hasNext(); 
       npc_num > 0)
     {
       int[] a = (int[])localIterator.next();
 
       int npc_sort = a[0];
       npc_num = a[1];
       int npc_lvl = getAINpcLvl(ai_lvl, player_lvl);
       continue;
 
       NPCBean npc = FightAIDAO.getRandNpcBySort(npc_sort);
       if (npc != null)
       {
         FightAIBean ai = getRandAiByNpcType(npc.getSort(), npc.getRoletype(), npc.getSex());
         if (ai != null)
         {
           FightAICortegeBean bean = initAiNpc(id++, ai_lvl, npc_lvl, npc, ai);
           npcList.add(bean);
         }
       }
       npc_num--;
     }
 
     return npcList;
   }
 
   private static ArrayList<FightAICortegeBean> initWbNpcList(int player_lvl, int ai_lvl, ArrayList<int[]> sort_num)
   {
     ArrayList npcList = new ArrayList();
     int id = 200000000;
     int npc_lvl = getWBNpcLvl(player_lvl);
     int npc_num;
     for (Iterator localIterator = sort_num.iterator(); localIterator.hasNext(); 
       npc_num > 0)
     {
       int[] a = (int[])localIterator.next();
 
       int npc_sort = a[0];
       npc_num = a[1];
 
       continue;
 
       NPCBean npc = FightAIDAO.getRandNpcBySort(npc_sort);
       if (npc != null)
       {
         FightAIBean ai = getRandAiByNpcType(npc.getSort(), npc.getRoletype(), npc.getSex());
         if (ai != null)
         {
           FightAICortegeBean bean = initAiNpc(id++, ai_lvl, npc_lvl, npc, ai);
           npcList.add(bean);
         }
       }
       npc_num--;
     }
 
     return npcList;
   }
 
   public static ArrayList<FightAICortegeBean> getTreasureAINpcList_Debug(int player_lvl)
   {
     return getTreasureAINpcList(player_lvl, t_lvl);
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
 
   private static int getAINpcLvl(int ai_lvl, int player_lvl)
   {
     int npc_lvl = 0;
     switch (ai_lvl)
     {
     case 1:
       npc_lvl = SanGuoUtil.getRan(11) - 5 + player_lvl;
       break;
     case 2:
       npc_lvl = SanGuoUtil.getRan(6) + 5 + player_lvl;
       break;
     case 3:
       npc_lvl = SanGuoUtil.getRan(11) + 10 + player_lvl;
       break;
     case 4:
       npc_lvl = SanGuoUtil.getRan(21) + 10 + player_lvl;
       break;
     default:
       npc_lvl = SanGuoUtil.getRan(31) + 10 + player_lvl;
     }
 
     return npc_lvl;
   }
 
   private static int getWBNpcLvl(int user_lvl)
   {
     int npc_lvl = 0;
     int ri_npc_lv = SanGuoUtil.getRan(100);
     System.out.println("ri_npc_lv=" + ri_npc_lv);
     if ((user_lvl >= 30) && (user_lvl <= 45)) {
       if (ri_npc_lv < 50)
         npc_lvl = user_lvl - 10;
       else if (ri_npc_lv < 85)
         npc_lvl = user_lvl - 5;
       else
         npc_lvl = user_lvl;
     }
     else if ((user_lvl > 45) && (user_lvl <= 60)) {
       if (ri_npc_lv < 50)
         npc_lvl = user_lvl - 5;
       else if (ri_npc_lv < 85)
         npc_lvl = user_lvl;
       else
         npc_lvl = user_lvl + 5;
     }
     else if (user_lvl > 60) {
       if (ri_npc_lv < 50)
         npc_lvl = user_lvl;
       else if (ri_npc_lv < 85)
         npc_lvl = user_lvl + 5;
       else {
         npc_lvl = user_lvl + 10;
       }
     }
     return npc_lvl;
   }
 
   public static int[] attackAI(FightAtt attacker, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges)
   {
     int[] attack = new int[4];
 
     if ((attacker != null) && (attacker.getAiId() > 0))
     {
       ArrayList tactics = getAIAttackTactics(attacker.getAiId());
       for (FightAIAttackTactics t : tactics)
       {
         int rand = SanGuoUtil.getRan(100);
 
         if (checkCon(rand, t, attacker, players, corteges))
         {
           ArrayList attackDetails = getAIAttackDetail(t.getAttack_id());
           int rand_1 = SanGuoUtil.getRan(100);
           Hashtable except = null;
           for (FightAIAttackDetail attackDetail : attackDetails)
           {
             if (((attackDetail.getB_rand() == 0) && (attackDetail.getE_rand() == 0)) || (
               (rand_1 >= attackDetail.getB_rand()) && (rand_1 <= attackDetail.getE_rand())))
             {
               except = null;
 
               if (attackDetail.getAttack_type() == 2)
               {
                 if (attackDetail.getType_id() == 11)
                 {
                   except = attacker.getFightManager().aiBoutChdjObject;
                 }
                 else if (attackDetail.getType_id() == 12)
                 {
                   except = attacker.getFightManager().aiBoutSmcgObject;
                 }
               }
               else if ((attackDetail.getAttack_type() == 3) || (attackDetail.getAttack_type() == 4))
               {
                 except = attacker.getFightManager().aiBoutUseGoodsObject;
               }
 
               int[] object = aiPriorityAttackObject(t, attackDetail, attacker, players, corteges, except);
               if ((object != null) && (object[0] != 0) && (object[1] != 0))
               {
                 attack[0] = object[0];
                 attack[1] = object[1];
                 attack[2] = attackDetail.getAttack_type();
                 attack[3] = attackDetail.getType_id();
 
                 return attack;
               }
             }
           }
         }
       }
     }
 
     int[] object = getRandObjectByOtherSide(attacker.getObjectSide(), players, corteges);
     attack[0] = object[0];
     attack[1] = object[1];
     attack[2] = 1;
     attack[3] = 0;
 
     return attack;
   }
 
   private static int[] aiPriorityAttackObject(FightAIAttackTactics t, FightAIAttackDetail attackDetail, FightAtt attacker, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges, Hashtable<String, String> except)
   {
     ArrayList prioritys = getAITacticsPriority(t.getId());
     int[] a = (int[])null;
     for (FightAITacticsPriority priority : prioritys)
     {
       switch (priority.getPriority_type_id())
       {
       case 1:
         a = priority_1(attacker, attackDetail, players, corteges);
         break;
       case 2:
         a = priority_2(attacker, players, corteges);
         break;
       case 3:
         a = priority_3(attacker, players, corteges);
         break;
       case 4:
         a = priority_4(attacker, players, corteges);
         break;
       case 5:
         a = priority_5(attacker, players, corteges, except);
         break;
       case 6:
         a = priority_6(attacker, players, corteges, except);
         break;
       case 7:
         if ((attackDetail.getAttack_type() == 3) || (attackDetail.getAttack_type() == 4))
         {
           a = priority_7(attacker, attackDetail, players, corteges, except);
         }
         break;
       case 8:
         a = priority_8(attacker, players, corteges);
       }
 
       if ((a != null) && (a[0] != 0) && (a[1] != 0))
       {
         break;
       }
     }
 
     if ((a == null) || (a[0] == 0) || (a[1] == 0))
     {
       if (attackDetail.getAttack_type() == 1)
       {
         a = getRandObjectByOtherSide(attacker.getObjectSide(), players, corteges);
       }
       else if (attackDetail.getAttack_type() == 2)
       {
         UserSkill bean = getFightAISkillInfo(attackDetail.getType_id());
         if (bean != null)
         {
           if (bean.getEffect_side() == 1)
           {
             a = getRandObjectByMySide(attacker.getObjectSide(), players, corteges);
           }
           else
           {
             a = getRandObjectByOtherSide(attacker.getObjectSide(), players, corteges);
           }
         }
       }
       else if ((attackDetail.getAttack_type() == 3) || (attackDetail.getAttack_type() == 4))
       {
         a = getRandObjectByMySide(attacker.getObjectSide(), players, corteges);
       }
     }
 
     if ((except != null) && (a != null) && (a[0] != 0) && (a[1] != 0))
     {
       except.put(a[0] + "|" + a[1], "");
     }
     return a;
   }
 
   public static UserSkill getFightAISkillInfo(int skillid)
   {
     UserSkill laBean = null;
     String key = "getFightAISkillInfo|" + skillid;
     if ((laBean = (UserSkill)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       laBean = FightAIDAO.getSkillInfo(skillid);
       FluctuantCache.getInstance().putCacheObject(key, laBean);
     }
     return laBean;
   }
 
   private static int[] getRandObjectByMySide(int objectSide, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges)
   {
     FightAtt temp = null;
     int[] a = new int[2];
     ArrayList object = new ArrayList();
     for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && (temp.getObjectSide() == objectSide))
       {
         object.add(new int[] { temp.getRoleid(), 2 });
       }
     }
     for (Enumeration e = players.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (!temp.isFlee()) && (temp.getObjectSide() == objectSide))
       {
         object.add(new int[] { temp.getRoleid(), 1 });
       }
     }
     if (object.size() > 0)
     {
       a = (int[])object.get(SanGuoUtil.getRan(object.size()));
     }
     return a;
   }
 
   private static int[] getRandObjectByOtherSide(int objectSide, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges)
   {
     FightAtt temp = null;
     int[] a = new int[2];
     ArrayList object = new ArrayList();
     for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && (temp.getObjectSide() != objectSide))
       {
         object.add(new int[] { temp.getRoleid(), 2 });
       }
     }
     for (Enumeration e = players.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (!temp.isFlee()) && (temp.getObjectSide() != objectSide))
       {
         object.add(new int[] { temp.getRoleid(), 1 });
       }
     }
     if (object.size() > 0)
     {
       a = (int[])object.get(SanGuoUtil.getRan(object.size()));
     }
     return a;
   }
 
   private static int[] priority_1(FightAtt attacker, FightAIAttackDetail attackDetail, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges)
   {
     int hurt = 0;
     FightAtt temp = null;
     switch (attackDetail.getAttack_type())
     {
     case 1:
       for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
       {
         temp = (FightAtt)e.nextElement();
         if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
           (temp.getObjectSide() != attacker.getObjectSide()))
         {
           hurt = Formulary.getHurtValue(Formulary.getAttValue(attacker.getAp(), attacker.getSkillApMul(), 
             false), Formulary.getRecValue(temp.getDf(), 0.0F), temp.getKwldj(), attacker.getCtl());
           if (hurt >= temp.getHp())
           {
             return new int[] { temp.getRoleid(), 2 };
           }
         }
       }
       for (Enumeration e = players.elements(); e.hasMoreElements(); )
       {
         temp = (FightAtt)e.nextElement();
         if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
           (temp.getObjectSide() != attacker.getObjectSide()))
         {
           hurt = Formulary.getHurtValue(Formulary.getAttValue(attacker.getAp(), attacker.getSkillApMul(), 
             false), Formulary.getRecValue(temp.getDf(), 0.0F), temp.getKwldj(), attacker.getCtl());
           if (hurt >= temp.getHp())
           {
             return new int[] { temp.getRoleid(), 1 };
           }
         }
       }
       break;
     case 2:
       UserSkill skill = attacker.getAiNpcSkill(attackDetail.getType_id());
       if (skill != null)
       {
         for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
         {
           temp = (FightAtt)e.nextElement();
           if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
             (temp.getObjectSide() != attacker.getObjectSide()))
           {
             hurt = SkillEffect.getCurSkillHurtV(attackDetail.getType_id(), skill.getGrade(), skill
               .getUseCount(), skill.getEffecttype(), temp.getHp(), attacker.getAp());
             if (hurt >= temp.getHp())
             {
               return new int[] { temp.getRoleid(), 2 };
             }
           }
         }
         for (Enumeration e = players.elements(); e.hasMoreElements(); )
         {
           temp = (FightAtt)e.nextElement();
           if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
             (temp.getObjectSide() != attacker.getObjectSide()))
           {
             hurt = SkillEffect.getCurSkillHurtV(attackDetail.getType_id(), skill.getGrade(), skill
               .getUseCount(), skill.getEffecttype(), temp.getHp(), attacker.getAp());
             if (hurt >= temp.getHp())
             {
               return new int[] { temp.getRoleid(), 1 };
             }
           }
         }
       }
       break;
     }
     return null;
   }
 
   private static int[] priority_2(FightAtt attacker, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges)
   {
     FightAtt temp = null;
     int[] a = new int[2];
     int sp = 0;
     for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if (temp.getSp() > sp)
         {
           sp = temp.getSp();
           a[0] = temp.getRoleid();
           a[1] = 2;
         }
       }
     }
     for (Enumeration e = players.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if (temp.getSp() > sp)
         {
           sp = temp.getSp();
           a[0] = temp.getRoleid();
           a[1] = 1;
         }
       }
     }
     return a;
   }
 
   private static int[] priority_3(FightAtt attacker, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges)
   {
     FightAtt temp = null;
     int[] a = new int[2];
     int hp = 0;
     for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if (temp.getHp() > hp)
         {
           hp = temp.getHp();
           a[0] = temp.getRoleid();
           a[1] = 2;
         }
       }
     }
     for (Enumeration e = players.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if (temp.getHp() > hp)
         {
           hp = temp.getHp();
           a[0] = temp.getRoleid();
           a[1] = 1;
         }
       }
     }
     return a;
   }
 
   private static int[] priority_4(FightAtt attacker, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges)
   {
     FightAtt temp = null;
     int[] a = new int[2];
     int sp = 0;
     for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() == attacker.getObjectSide()))
       {
         if (temp.getSp() > sp)
         {
           sp = temp.getSp();
           a[0] = temp.getRoleid();
           a[1] = 2;
         }
       }
     }
     for (Enumeration e = players.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() == attacker.getObjectSide()))
       {
         if (temp.getSp() > sp)
         {
           sp = temp.getSp();
           a[0] = temp.getRoleid();
           a[1] = 1;
         }
       }
     }
     return a;
   }
 
   private static int[] priority_5(FightAtt attacker, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges, Hashtable<String, String> except)
   {
     FightAtt temp = null;
     int[] a = new int[2];
     int sp = 0;
     for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if ((!temp.isLock()) && (!temp.isLuan()) && (!temp.isSmcgLock()) && (temp.getBaseRoletype() == 2))
         {
           if ((except == null) || (!except.containsKey(temp.getRoleid() + "|" + temp.getObjectType())))
           {
             if (temp.getSp() > sp)
             {
               sp = temp.getSp();
               a[0] = temp.getRoleid();
               a[1] = 2;
             }
           }
         }
       }
     }
     for (Enumeration e = players.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if ((!temp.isLock()) && (!temp.isLuan()) && (!temp.isSmcgLock()) && (temp.getBaseRoletype() == 2))
         {
           if ((except == null) || (!except.containsKey(temp.getRoleid() + "|" + temp.getObjectType())))
           {
             if (temp.getSp() > sp)
             {
               sp = temp.getSp();
               a[0] = temp.getRoleid();
               a[1] = 1;
             }
           }
         }
       }
     }
     return a;
   }
 
   private static int[] priority_6(FightAtt attacker, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges, Hashtable<String, String> except)
   {
     FightAtt temp = null;
     int[] a = new int[2];
     int sp = 0;
     for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if ((!temp.isLock()) && (!temp.isLuan()) && (!temp.isSmcgLock()))
         {
           if ((except == null) || (!except.containsKey(temp.getRoleid() + "|" + temp.getObjectType())))
           {
             if ((temp.getSp() < sp) || (sp == 0))
             {
               sp = temp.getSp();
               a[0] = temp.getRoleid();
               a[1] = 2;
             }
           }
         }
       }
     }
     for (Enumeration e = players.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if ((!temp.isLock()) && (!temp.isLuan()) && (!temp.isSmcgLock()))
         {
           if ((except == null) || (!except.containsKey(temp.getRoleid() + "|" + temp.getObjectType())))
           {
             if ((temp.getSp() < sp) || (sp == 0))
             {
               sp = temp.getSp();
               a[0] = temp.getRoleid();
               a[1] = 1;
             }
           }
         }
       }
     }
     return a;
   }
 
   private static int[] priority_7(FightAtt attacker, FightAIAttackDetail attackDetail, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges, Hashtable<String, String> except)
   {
     FightAtt temp = null;
     int[] a = new int[2];
     if (attackDetail.getAttack_type() == 3)
     {
       int hp = 0;
       for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
       {
         temp = (FightAtt)e.nextElement();
         if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
           (temp.getObjectSide() == attacker.getObjectSide()))
         {
           if ((except == null) || (!except.containsKey(temp.getRoleid() + "|" + temp.getObjectType())))
           {
             if ((temp.getMaxHp() - temp.getHp() > hp) || (hp == 0))
             {
               hp = temp.getMaxHp() - temp.getHp();
               a[0] = temp.getRoleid();
               a[1] = 2;
             }
           }
         }
       }
       for (Enumeration e = players.elements(); e.hasMoreElements(); )
       {
         temp = (FightAtt)e.nextElement();
         if ((temp != null) && (temp.isFight()) && (!temp.isFlee()) && (temp.getObjectSide() == attacker.getObjectSide()))
         {
           if ((except == null) || (!except.containsKey(temp.getRoleid() + "|" + temp.getObjectType())))
           {
             if ((temp.getMaxHp() - temp.getHp() > hp) || (hp == 0))
             {
               hp = temp.getMaxHp() - temp.getHp();
               a[0] = temp.getRoleid();
               a[1] = 1;
             }
           }
         }
       }
     } else if (attackDetail.getAttack_type() == 4)
     {
       ArrayList object = new ArrayList();
       for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
       {
         temp = (FightAtt)e.nextElement();
         if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
           (temp.getObjectSide() == attacker.getObjectSide()))
         {
           if ((except == null) || (!except.containsKey(temp.getRoleid() + "|" + temp.getObjectType())))
           {
             object.add(new int[] { temp.getRoleid(), 2 });
           }
         }
       }
       for (Enumeration e = players.elements(); e.hasMoreElements(); )
       {
         temp = (FightAtt)e.nextElement();
         if ((temp != null) && (temp.isFight()) && (!temp.isFlee()) && (temp.getObjectSide() == attacker.getObjectSide()))
         {
           if ((except == null) || (!except.containsKey(temp.getRoleid() + "|" + temp.getObjectType())))
           {
             object.add(new int[] { temp.getRoleid(), 1 });
           }
         }
       }
       if (object.size() > 0)
       {
         a = (int[])object.get(SanGuoUtil.getRan(object.size()));
       }
     }
 
     if ((a == null) || (a[0] == 0) || (a[1] == 0))
     {
       ArrayList object = new ArrayList();
       for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
       {
         temp = (FightAtt)e.nextElement();
         if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
           (temp.getObjectSide() == attacker.getObjectSide()))
         {
           object.add(new int[] { temp.getRoleid(), 2 });
         }
       }
       for (Enumeration e = players.elements(); e.hasMoreElements(); )
       {
         temp = (FightAtt)e.nextElement();
         if ((temp != null) && (temp.isFight()) && (!temp.isFlee()) && (temp.getObjectSide() == attacker.getObjectSide()))
         {
           object.add(new int[] { temp.getRoleid(), 1 });
         }
       }
       if (object.size() > 0)
       {
         a = (int[])object.get(SanGuoUtil.getRan(object.size()));
       }
     }
     return a;
   }
 
   private static int[] priority_8(FightAtt attacker, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges)
   {
     FightAtt temp = null;
     int[] a = new int[2];
     for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() == attacker.getObjectSide()))
       {
         if ((temp.isLock()) || (temp.isLuan()) || (temp.isSmcgLock()))
         {
           a[0] = temp.getRoleid();
           a[1] = 2;
           return a;
         }
       }
     }
     for (Enumeration e = players.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() == attacker.getObjectSide()))
       {
         if ((temp.isLock()) || (temp.isLuan()) || (temp.isSmcgLock()))
         {
           a[0] = temp.getRoleid();
           a[1] = 1;
           return a;
         }
       }
     }
     return a;
   }
 
   private static boolean checkCon(int rand, FightAIAttackTactics t, FightAtt attacker, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges)
   {
     switch (t.getCon_type_id())
     {
     case 1:
       if (((t.getB_rand() == 0) && (t.getE_rand() == 0)) || ((rand >= t.getB_rand()) && (rand <= t.getE_rand())))
       {
         return true;
       }
     case 11:
       return checkCon_11(attacker, players, corteges);
     case 12:
       return checkCon_12(attacker, players, corteges);
     case 13:
       return checkCon_13(attacker, players, corteges);
     case 14:
       return checkCon_14(attacker, players, corteges);
     case 15:
       return checkCon_15(attacker, players, corteges);
     case 2:
     case 3:
     case 4:
     case 5:
     case 6:
     case 7:
     case 8:
     case 9:
     case 10: } return false;
   }
 
   private static boolean checkCon_11(FightAtt attacker, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges)
   {
     FightAtt temp = null;
     int count = 0;
     for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if ((!temp.isLock()) && (!temp.isAdccskill()) && (!temp.isLuan()) && (!temp.isSmcgLock()))
         {
           count++;
         }
       }
     }
     for (Enumeration e = players.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if ((!temp.isLock()) && (!temp.isAdccskill()) && (!temp.isLuan()) && (!temp.isSmcgLock()))
         {
           count++;
         }
       }
     }
     if ((count >= 3) && (!attacker.getFightManager().aiUsedHDWL))
     {
       attacker.getFightManager().aiUsedHDWL = true;
       return true;
     }
     return false;
   }
 
   private static boolean checkCon_12(FightAtt attacker, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges)
   {
     FightAtt temp = null;
     for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if (!temp.isLuan())
         {
           return true;
         }
       }
     }
     for (Enumeration e = players.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if (!temp.isLuan())
         {
           return true;
         }
       }
     }
     return false;
   }
 
   private static boolean checkCon_15(FightAtt attacker, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges)
   {
     FightAtt temp = null;
     for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if (!temp.isSmcgLock())
         {
           return true;
         }
       }
     }
     for (Enumeration e = players.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if (!temp.isSmcgLock())
         {
           return true;
         }
       }
     }
     return false;
   }
 
   private static boolean checkCon_13(FightAtt attacker, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges)
   {
     FightAtt temp = null;
 
     for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if ((!temp.isLock()) && (!temp.isLuan()) && (!temp.isSmcgLock()))
         {
           return false;
         }
       }
     }
     for (Enumeration e = players.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if ((!temp.isLock()) && (!temp.isLuan()) && (!temp.isSmcgLock()))
         {
           return false;
         }
       }
     }
 
     for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() == attacker.getObjectSide()))
       {
         if ((temp.isLock()) || (temp.isLuan()) || (temp.isSmcgLock()))
         {
           return true;
         }
       }
     }
     for (Enumeration e = players.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() == attacker.getObjectSide()))
       {
         if ((temp.isLock()) || (temp.isLuan()) || (temp.isSmcgLock()))
         {
           return true;
         }
       }
     }
     return false;
   }
 
   private static boolean checkCon_14(FightAtt attacker, Hashtable<Integer, FightAtt> players, Hashtable<Integer, FightAtt> corteges)
   {
     FightAtt temp = null;
 
     for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if ((!temp.isLock()) && (!temp.isLuan()) && (!temp.isSmcgLock()))
         {
           return false;
         }
       }
     }
     for (Enumeration e = players.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() != attacker.getObjectSide()))
       {
         if ((!temp.isLock()) && (!temp.isLuan()) && (!temp.isSmcgLock()))
         {
           return false;
         }
       }
     }
 
     for (Enumeration e = corteges.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() == attacker.getObjectSide()))
       {
         if ((temp.isLock()) || (temp.isLuan()) || (temp.isSmcgLock()))
         {
           return false;
         }
       }
     }
     for (Enumeration e = players.elements(); e.hasMoreElements(); )
     {
       temp = (FightAtt)e.nextElement();
       if ((temp != null) && (temp.isFight()) && (temp.isAlive()) && (!temp.isFlee()) && 
         (temp.getObjectSide() == attacker.getObjectSide()))
       {
         if ((temp.isLock()) || (temp.isLuan()) || (temp.isSmcgLock()))
         {
           return false;
         }
       }
     }
     return true;
   }
 
   public static FightAIBean getRandAiByNpcType(int npcSort, int npcType, int npcSex)
   {
     if (npcSort == 5)
     {
       return FightAIDAO.getRandAiByNpcTypeSort5();
     }
 
     return FightAIDAO.getRandAiByNpcType(npcType, npcSex);
   }
 
   private static ArrayList<FightAIAttackTactics> getAIAttackTactics(int ai_id)
   {
     ArrayList list = null;
     String key = "getAIAttackTactics|" + ai_id;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null)
     {
       list = FightAIDAO.getAIAttackTactics(ai_id);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   private static ArrayList<FightAIAttackDetail> getAIAttackDetail(int attack_id)
   {
     ArrayList list = null;
     String key = "getAIAttackDetail|" + attack_id;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null)
     {
       list = FightAIDAO.getAIAttackDetail(attack_id);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   private static ArrayList<FightAITacticsPriority> getAITacticsPriority(int tactics_id)
   {
     ArrayList list = null;
     String key = "getAITacticsPriority|" + tactics_id;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null)
     {
       list = FightAIDAO.getAITacticsPriority(tactics_id);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<FightAICortegeBean> getAINpcList_Debug(int player_lvl)
   {
     ArrayList sort_num = new ArrayList();
 
     sort_num.add(new int[] { 350, 1 });
     sort_num.add(new int[] { 350, 1 });
     sort_num.add(new int[] { 367, 1 });
     sort_num.add(new int[] { 829, 1 });
 
     ArrayList npcList = new ArrayList();
     int id = 200000000;
     int npc_num;
     for (Iterator localIterator1 = sort_num.iterator(); localIterator1.hasNext(); 
       npc_num > 0)
     {
       int[] a = (int[])localIterator1.next();
 
       int npc_id = a[0];
       npc_num = a[1];
       int npc_lvl = SanGuoUtil.getRan(11) - 5 + player_lvl;
       continue;
 
       NPCBean npc = FightAIDAO.getRandNpcByID(npc_id);
       if (npc != null)
       {
         FightAIBean ai = FightAIDAO.getRandAiByID(aiid);
         if (ai != null)
         {
           int hp_p = npc_lvl; int ap_p = npc_lvl; int sp_p = npc_lvl; int mp_p = npc_lvl; int hp_ini = 0; int ap_ini = 0; int sp_ini = 0; int mp_ini = 0; int hp = 0; int mp = 0;
           float czl = 0.0F;
           int pointV = npc_lvl * 8 / 2;
 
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
           if (npc.getCzl_ini_max() - npc.getCzl_ini_min() > 0.0F)
           {
             int temp = SanGuoUtil.getRan(SanGuoUtil.floatToint((npc.getCzl_ini_max() - npc
               .getCzl_ini_min()) * 100.0F));
             czl = npc.getCzl_ini_min() + temp / 100.0F;
           }
           hp_ini = SanGuoUtil.getRan(npc.getHp_ini_max() - npc.getHp_ini_min() + 1) + 
             npc.getHp_ini_min();
           ap_ini = SanGuoUtil.getRan(npc.getAp_ini_max() - npc.getAp_ini_min() + 1) + 
             npc.getAp_ini_min();
           sp_ini = SanGuoUtil.getRan(npc.getSp_ini_max() - npc.getSp_ini_min() + 1) + 
             npc.getSp_ini_min();
           mp_ini = SanGuoUtil.getRan(npc.getMp_ini_max() - npc.getMp_ini_min() + 1) + 
             npc.getMp_ini_min();
           hp = Formulary.calcNpcMaxHp(npc_lvl, hp_p, czl, hp_ini);
           mp = Formulary.calcNpcMaxMp(npc_lvl, mp_p, czl, mp_ini);
 
           FightAICortegeBean bean = new FightAICortegeBean();
           bean.setAiBean(ai);
           bean.setId(id++);
           bean.setLvl(npc_lvl);
 
           bean.setName(npc.getName());
           bean.setRoletype(npc.getRoletype());
 
           bean.setSort(npc.getSort());
           bean.setPic(npc.getPic());
           bean.setNpc_base_id(npc.getBase_npc_id());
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
 
           ArrayList tactics = getAIAttackTactics(ai.getId());
           Iterator localIterator3;
           for (Iterator localIterator2 = tactics.iterator(); localIterator2.hasNext(); 
             localIterator3.hasNext())
           {
             FightAIAttackTactics t = (FightAIAttackTactics)localIterator2.next();
 
             ArrayList attackDetails = getAIAttackDetail(t.getAttack_id());
             localIterator3 = attackDetails.iterator(); continue; FightAIAttackDetail attackDetail = (FightAIAttackDetail)localIterator3.next();
 
             if (attackDetail.getAttack_type() == 2)
             {
               UserSkill base_info = getFightAISkillInfo(attackDetail.getType_id());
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
               int stand_useCount = SkillLogic.getSkillMaxSld(skill.getEffecttype(), skill
                 .getGrade());
               skill.setUseCount(SanGuoUtil.floatToint(stand_useCount * 0.4F));
               bean.addAiNpcSkill(skill);
             }
 
           }
 
           npcList.add(bean);
         }
       }
       npc_num--;
     }
 
     return npcList;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.FightAI
 * JD-Core Version:    0.6.2
 */