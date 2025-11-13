 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.SkillBean;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.db.SkillDAO;
 import com.game.xiyou.fight.FightAtt;
 import com.game.xiyou.fight.SkillEffect;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import java.util.ArrayList;
 import java.util.Random;
 
 public class SkillLogic
 {
   public static int EACH_COMMAND_SKILL_PRO_MAX = 6000;
   public static int COMMAND_SKILL_PRO_MAX = 30000;
   public static int EACH_HUAJING_SKILL_PRO_MAX = 20000;
 
   public static boolean transformSkill(FightAtt att, UserSkill skill)
   {
     if ((skill.getEffecttype() == SkillEffect.EFFECTTYPE_COMMAND) && (att.getLvl() >= 90) && (skill.getUseCount() >= 30000)) {
       if (att.getObjectType() == 1)
       {
         SkillDAO.updatePlayerSkillEffectType(att.getRoleid(), skill.getSkillid(), SkillEffect.EFFECTTYPE_HUAJING, 1, 1);
 
         terminateSGgetUserSkillCache(att.getRoleid(), skill.getSkillid());
 
         ChatLogic.addSystemMessage(att.getRoleid(), "恭喜您已经达到90级,且" + skill.getName() + "技能熟练度达到30000,技能自动领悟到化境阶段,威力获得大幅度提升.");
       } else if (att.getObjectType() == 2)
       {
         SkillDAO.updateCortegeSkillEffectType(att.getRoleid(), skill.getSkillid(), SkillEffect.EFFECTTYPE_HUAJING, 1, 1);
 
         terminateCortegeBySkillLid(att.getRoleid(), skill.getSkillid());
 
         ChatLogic.addSystemMessage(att.getMasterId(), "恭喜您的" + att.getName() + "仙宠已经达到90级,且" + skill.getName() + "技能熟练度达到30000,技能自动领悟到化境阶段,威力获得大幅度提升.");
       }
     } else if ((skill.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING) && (att.getLvl() >= 110) && (skill.getUseCount() >= 20000) && (skill.getGrade() == 1)) {
       if (att.getObjectType() == 1)
       {
         SkillDAO.updatePlayerSkillEffectType(att.getRoleid(), skill.getSkillid(), SkillEffect.EFFECTTYPE_HUAJING, 2, 1);
 
         terminateSGgetUserSkillCache(att.getRoleid(), skill.getSkillid());
 
         ChatLogic.addSystemMessage(att.getRoleid(), "恭喜您已经大于110级,且" + skill.getName() + "技能熟练度达到20000,技能自动领悟到化境2,威力获得大幅度提升.");
       }
       else {
         SkillDAO.updateCortegeSkillEffectType(att.getRoleid(), skill.getSkillid(), SkillEffect.EFFECTTYPE_HUAJING, 2, 1);
 
         terminateCortegeBySkillLid(att.getRoleid(), skill.getSkillid());
 
         ChatLogic.addSystemMessage(att.getMasterId(), "恭喜您的" + att.getName() + "仙宠已经大于110级,且" + skill.getName() + "技能熟练度达到20000,技能自动领悟到化境2,威力获得大幅度提升.");
       }
     } else if ((skill.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING) && (att.getLvl() >= 130) && (skill.getUseCount() >= 20000) && (skill.getGrade() == 2)) {
       if (att.getObjectType() == 1)
       {
         SkillDAO.updatePlayerSkillEffectType(att.getRoleid(), skill.getSkillid(), SkillEffect.EFFECTTYPE_HUAJING, 3, 1);
 
         terminateSGgetUserSkillCache(att.getRoleid(), skill.getSkillid());
 
         ChatLogic.addSystemMessage(att.getRoleid(), "恭喜您已经大于130级,且" + skill.getName() + "技能熟练度达到20000,技能自动领悟到化境3,威力获得大幅度提升.");
       }
       else {
         SkillDAO.updateCortegeSkillEffectType(att.getRoleid(), skill.getSkillid(), SkillEffect.EFFECTTYPE_HUAJING, 3, 1);
 
         terminateCortegeBySkillLid(att.getRoleid(), skill.getSkillid());
 
         ChatLogic.addSystemMessage(att.getMasterId(), "恭喜您的" + att.getName() + "仙宠已经大于130级,且" + skill.getName() + "技能熟练度达到20000,技能自动领悟到化境3,威力获得大幅度提升.");
       }
     }
 
     return false;
   }
 
   public static boolean increateCortegeSkillUseCount(int cortegeid, int skillid, int count) {
     terminateCortegeSkillL(cortegeid);
     terminateCortegeBySkillLid(cortegeid, skillid);
     return SkillDAO.increateCortegeSkillUseCount(cortegeid, skillid, count);
   }
 
   public static String increateCortegeSkill(int user_id, int cortegeid) {
     String ret = SkillDAO.increateCortegeSkill(user_id, cortegeid);
     terminateCortegeSkillL(cortegeid);
     return ret;
   }
   public static String increateCortegeSkillNew(int user_id, int cortegeid, int skillid) {
     String ret = SkillDAO.increateCortegeSkillNew(user_id, cortegeid, skillid);
     terminateCortegeSkillL(cortegeid);
     return ret;
   }
 
   public static String ChenageZhuanzhiCortegeRoleType(int user_id, int cortegeid) {
     String ret = SkillDAO.ChenageZhuanzhiCortegeRoleType(user_id, cortegeid);
     terminateCortegeSkillL(cortegeid);
     return ret;
   }
 
   public static String increateCortegeSkillByRole(int user_id, int cortegeid) {
     String ret = SkillDAO.increateCortegeSkillByRole(user_id, cortegeid);
     terminateCortegeSkillL(cortegeid);
     return ret;
   }
 
   public static String increateCortegeSecondSkill(int user_id, int cortegeid) {
     String ret = SkillDAO.increateCortegeSecondSkill(user_id, cortegeid);
     terminateCortegeSkillL(cortegeid);
     return ret;
   }
 
   public static String changeCortegeSkill(int user_id, int cortegeid) {
     String ret = SkillDAO.changeCortegeSkill(user_id, cortegeid);
     terminateCortegeSkillL(cortegeid);
     return ret;
   }
 
   public static String changeCortegeSkillByRole(int user_id, int cortegeid, int skillid) {
     String ret = SkillDAO.changeCortegeSkillByRole(user_id, cortegeid, skillid);
     terminateCortegeSkillL(cortegeid);
     return ret;
   }
 
   public static String upgradeCortegeSkill(int user_id, int cortegeid) {
     String ret = SkillDAO.upgradeCortegeSkill(user_id, cortegeid);
     terminateCortegeSkillL(cortegeid);
     return ret;
   }
 
   public static String upgradeCortegeSkillForSort5(int user_id, int cortegeid, int lvl) {
     String ret = SkillDAO.upgradeCortegeSkillForSort5(user_id, cortegeid, lvl);
     terminateCortegeSkillL(cortegeid);
     return ret;
   }
 
   public static String upgradeCortegeSkill2(int user_id, int cortegeid, int skillid) {
     String ret = SkillDAO.upgradeCortegeSkill2(user_id, cortegeid, skillid);
     terminateCortegeSkillL(cortegeid);
     return ret;
   }
 
   public static int getSkillMaxSld(int grade)
   {
     return getSkillMaxSld(SkillEffect.EFFECTTYPE_COMMAND, grade);
   }
 
   public static int getSkillMaxSld(int effecttype, int grade) {
     if (effecttype == SkillEffect.EFFECTTYPE_COMMAND)
       return EACH_COMMAND_SKILL_PRO_MAX * grade;
     if (effecttype == SkillEffect.EFFECTTYPE_HUAJING) {
       return EACH_HUAJING_SKILL_PRO_MAX;
     }
     return 0;
   }
 
   public static SkillBean getSkillInfo(int skillid)
   {
     SkillBean bean = null;
     String key = "SGgetSkillInfo|" + skillid;
     if ((bean = (SkillBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = SkillDAO.getSkillInfo(skillid);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static int[] getCortegeAllSkillId(int cid)
   {
     int[] a = (int[])null;
     String key = "getCortegeAllSkillId|" + cid;
     if ((a = (int[])FluctuantCache.getInstance().getCacheObject(key)) == null) {
       a = new int[2];
       ArrayList cortegeSkill = getCortegeAllSkill(cid);
       if (cortegeSkill != null) {
         int i = 0;
         for (UserSkill bean : cortegeSkill) {
           a[(i++)] = bean.getSkillid();
           if (i == 2) {
             break;
           }
         }
       }
       FluctuantCache.getInstance().putCacheObject(key, a);
     }
     return a;
   }
 
   public static void terminateCortegeSkill(int cid) {
     FluctuantCache.getInstance().terminateCacheObject("getCortegeSkillID|" + cid);
     FluctuantCache.getInstance().terminateCacheObject("getCortegeAllSkill|" + cid);
     FluctuantCache.getInstance().terminateCacheObject("getCortegeAllSkillId|" + cid);
   }
 
   public static ArrayList<UserSkill> getCortegeAllSkill(int cortegeid) {
     ArrayList list = null;
     String key = "getCortegeAllSkill|" + cortegeid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = SkillDAO.getCortegeAllSkill(cortegeid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static int getNomalCortegeSkillID(int cortegeid) {
     int id = 0;
     String key = "getNomalCortegeSkillID|" + cortegeid;
     if ((id = ((Integer)FluctuantCache.getInstance().getCacheObject(key)).intValue()) == 0) {
       id = SkillDAO.getNomalCortegeSkillID(cortegeid);
       FluctuantCache.getInstance().putCacheObject(key, Integer.valueOf(id));
     }
     return id;
   }
 
   public static UserSkill getCortegeSkillID(int cortegeid) {
     UserSkill bean = null;
     String key = "getCortegeSkillID|" + cortegeid;
     if ((bean = (UserSkill)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = SkillDAO.getCortegeSkillID(cortegeid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static boolean checkRoleSkillProficiency(int roleid, int skillid, int num)
   {
     return SkillDAO.checkRoleSkillProficiency(roleid, skillid, num);
   }
 
   public static UserSkill getCortegeSkillBySkillid(int cortegeid, int skillid)
   {
     UserSkill bean = null;
     String key = "getCortegeSkillBySkillid|" + cortegeid + "|" + skillid;
     if ((bean = (UserSkill)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = SkillDAO.getCortegeSkillBySkillid(cortegeid, skillid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static void terminateSGgetUserSkillCache(int roleid, int skillid) {
     FluctuantCache.getInstance().terminateCacheObject("SGgetUserSkillBySkillid|" + roleid + "|" + skillid);
     FluctuantCache.getInstance().terminateCacheObject("getRoleSkill|" + roleid + "|" + 0);
   }
 
   public static boolean increateUserSkillUseCount(int roleid, int skillid, int count) {
     terminateSGgetUserSkillCache(roleid, skillid);
     User.updateRolePower(Session.getSession(roleid));
     return SkillDAO.increateUserSkillUseCount(roleid, skillid, count);
   }
 
   public static UserSkill getNpcSkillBySkillid(int npcid, int skillid) {
     UserSkill bean = null;
     String key = "getNpcSkillBySkillid|" + npcid + "|" + skillid;
     if ((bean = (UserSkill)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = SkillDAO.getNpcSkillBySkillid(npcid, skillid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static UserSkill getUserSkillBySkillid(int roleid, int skillid) {
     UserSkill bean = null;
     String key = "SGgetUserSkillBySkillid|" + roleid + "|" + skillid;
     if ((bean = (UserSkill)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = SkillDAO.getUserSkillBySkillid(roleid, skillid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static boolean insertRoleSkill(int roleid, int skillid) {
     terminateSkillList(roleid);
 
     terminateSGgetUserSkillCache(roleid, skillid);
     return SkillDAO.insertRoleSkill(roleid, skillid);
   }
 
   public static boolean upgradeRoleSkill(int roleid, int skillid) {
     UserSkill us = getUserSkillBySkillid(roleid, skillid);
     if (us.getGrade() >= 5) return false;
     terminateSkillList(roleid);
 
     terminateSGgetUserSkillCache(roleid, skillid);
     return SkillDAO.upgradeRoleSkill(roleid, skillid);
   }
 
   public static ArrayList<UserSkill> getCortegeSkill(int cortegeid, int begin, int length) {
     ArrayList list = null;
     String key = "getCortegeSkill|" + cortegeid + "|" + begin + "|" + length;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = SkillDAO.getCortegeSkill(cortegeid, begin, length);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<SkillBean> getSkillListByRoleType(int typeid) {
     ArrayList list = null;
     String key = "getSkillListByRoleType|" + typeid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = SkillDAO.getSkilllistByRoleType(typeid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<SkillBean> getSkillListById(int typeid, int sex, int roletype)
   {
     ArrayList list = null;
     String key = "getSkillListById|" + typeid + "|" + sex + "|" + roletype;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = SkillDAO.getSkilllistById(typeid, sex, roletype);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void updateRoleDefaultSkill(int roleid, int skillid)
   {
     if (skillid != 6)
       updateRoleDefaultSkill(roleid, skillid, 1);
   }
 
   public static void updateRoleDefaultSkill(int roleid, int skillid, int defaut_order)
   {
     if (skillid != 6)
       if (defaut_order == 1)
         SkillDAO.updateRoleDefaultSkill(roleid, skillid, SkillDAO.UPDATE_ROLE_DEFAULT_SKILLL);
       else if (defaut_order == 2)
         SkillDAO.updateRoleDefaultSkill(roleid, skillid, SkillDAO.UPDATE_ROLE_DEFAULT_SKILLL_1);
   }
 
   public static ArrayList<UserSkill> getRoleSkill(int roleid, int begin, int length)
   {
     ArrayList list = null;
     String key = "getRoleSkill|" + roleid + "|" + begin;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = SkillDAO.getUserSkill(roleid, begin, length);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<UserSkill> getRoleSkillAll(int roleid)
   {
     ArrayList list = null;
     String key = "getRoleSkillAll|" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = SkillDAO.getUserSkillAll(roleid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void terminateSkillList(int roleid)
   {
     FluctuantCache.getInstance().terminateCacheObject("getRoleSkillAll|" + roleid);
     FluctuantCache.getInstance().terminateCacheObject("getRoleSkill|" + roleid + "|0");
     FluctuantCache.getInstance().terminateCacheObject("getRoleSkill|" + roleid + "|1");
     FluctuantCache.getInstance().terminateCacheObject("getRoleSkill|" + roleid + "|2");
     FluctuantCache.getInstance().terminateCacheObject("getRoleSkill|" + roleid + "|3");
     FluctuantCache.getInstance().terminateCacheObject("getRoleSkill|" + roleid + "|4");
     FluctuantCache.getInstance().terminateCacheObject("getRoleSkill|" + roleid + "|5");
   }
 
   public static void terminateCortegeSkillL(int cortegeid) {
     FluctuantCache.getInstance().terminateCacheObject("getCortegeSkillID|" + cortegeid);
     FluctuantCache.getInstance().terminateCacheObject("getCortegeAllSkill|" + cortegeid);
     FluctuantCache.getInstance().terminateCacheObject("getCortegeAllSkillId|" + cortegeid);
   }
 
   public static void terminateCortegeBySkillLid(int cortegeid, int skillid) {
     FluctuantCache.getInstance().terminateCacheObject("getCortegeSkillBySkillid|" + cortegeid + "|" + skillid);
   }
 
   public static boolean allowSkill(int roletype, int mp, int skilllvl, int useCount, int skilltype)
   {
     if (((roletype == 0) || (roletype % 10 == skilltype)) && (getSkillNeedMp(roletype, skilllvl, useCount) <= mp)) {
       return true;
     }
     return false;
   }
 
   public static boolean allowSkill_Huajing(int roletype, int mp, int skilltype, int useCount)
   {
     if (((roletype == 0) || (roletype % 10 == skilltype)) && (getHuaJingSkillNeedMp(roletype, 5, useCount) <= mp)) {
       return true;
     }
     return false;
   }
 
   public static boolean cortegeAllowSkill(int roletype, int mp, int skilllvl, int useCount) {
     if (getSkillNeedMp(roletype, skilllvl, useCount) <= mp) {
       return true;
     }
     return false;
   }
 
   public static boolean cortegeAllowSkill_Huajing(int roletype, int mp, int useCount) {
     if (getHuaJingSkillNeedMp(roletype, 5, useCount) <= mp) {
       return true;
     }
     return false;
   }
 
   public static int getHuaJingSkillNeedMp(int roletype, int skilllvl, int useCount) {
     int v = 0;
     switch (roletype % 10) {
     case 1:
       v = SanGuoUtil.floatToint(3900 + 1900 * useCount / 20000);
       break;
     case 2:
       v = SanGuoUtil.floatToint(4500 + 2200 * useCount / 20000);
       break;
     case 3:
       v = SanGuoUtil.floatToint(5000 + 2600 * useCount / 20000);
     }
 
     return v;
   }
 
   public static int getSkillNeedMp(int roletype, int skilllvl, int useCount) {
     int v = 0;
     switch (roletype % 10) {
     case 1:
       switch (skilllvl) {
       case 1:
         v = SanGuoUtil.floatToint(220 + 110 * useCount / 30000);
         break;
       case 2:
         v = SanGuoUtil.floatToint(500 + 250 * useCount / 30000);
         break;
       case 3:
         v = SanGuoUtil.floatToint(1100 + 550 * useCount / 30000);
         break;
       case 4:
         v = SanGuoUtil.floatToint(1700 + 850 * useCount / 30000);
         break;
       case 5:
         v = SanGuoUtil.floatToint(2800 + 1400 * useCount / 30000);
       }
 
       break;
     case 2:
       switch (skilllvl) {
       case 1:
         v = SanGuoUtil.floatToint(260 + 130 * useCount / 30000);
         break;
       case 2:
         v = SanGuoUtil.floatToint(600 + 300 * useCount / 30000);
         break;
       case 3:
         v = SanGuoUtil.floatToint(1200 + 600 * useCount / 30000);
         break;
       case 4:
         v = SanGuoUtil.floatToint(2000 + 1000 * useCount / 30000);
         break;
       case 5:
         v = SanGuoUtil.floatToint(3200 + 1600 * useCount / 30000);
       }
 
       break;
     case 3:
       switch (skilllvl) {
       case 1:
         v = SanGuoUtil.floatToint(300 + 150 * useCount / 30000);
         break;
       case 2:
         v = SanGuoUtil.floatToint(700 + 350 * useCount / 30000);
         break;
       case 3:
         v = SanGuoUtil.floatToint(1400 + 700 * useCount / 30000);
         break;
       case 4:
         v = SanGuoUtil.floatToint(2200 + 1100 * useCount / 30000);
         break;
       case 5:
         v = SanGuoUtil.floatToint(3600 + 1800 * useCount / 30000);
       }
 
       break;
     }
 
     return v;
   }
   public static int getRandomSkillId(int roletype, int sex) {
     int ret = 1;
     int randnum = new Random().nextInt(3);
     if (sex == 0) {
       if (roletype == 1) {
         if (randnum == 0) ret = 1;
         if (randnum == 1) ret = 15;
         if (randnum == 2) ret = 9;
       }
       if (roletype == 2) {
         if (randnum == 0) ret = 5;
         if (randnum == 1) ret = 6;
         if (randnum == 2) ret = 12;
       }
       if (roletype == 3) {
         if (randnum == 0) ret = 3;
         if (randnum == 1) ret = 8;
         if (randnum == 2) ret = 14;
       }
     }
     if (sex == 1) {
       if (roletype == 1) {
         if (randnum == 0) ret = 1;
         if (randnum == 1) ret = 15;
         if (randnum == 2) ret = 10;
       }
       if (roletype == 2) {
         if (randnum == 0) ret = 5;
         if (randnum == 1) ret = 6;
         if (randnum == 2) ret = 11;
       }
       if (roletype == 3) {
         if (randnum == 0) ret = 3;
         if (randnum == 1) ret = 8;
         if (randnum == 2) ret = 13;
       }
     }
 
     return ret;
   }
   public static int getSkillUseMaxCount(UserSkill skill, int lvl) {
     int usecount = skill.getUseCount();
     if ((lvl >= 1) && (lvl <= 29)) {
       if (usecount >= 6000) {
         usecount = 6000;
         skill.setGrade(1);
       }
     } else if ((lvl > 29) && (lvl <= 49)) {
       if (usecount >= 12000) {
         usecount = 12000;
         skill.setGrade(2);
       }
     } else if ((lvl > 49) && (lvl <= 69)) {
       if (usecount >= 18000) {
         usecount = 18000;
         skill.setGrade(3);
       }
     } else if ((lvl > 69) && (lvl <= 89)) {
       if (usecount >= 24000) {
         usecount = 24000;
         skill.setGrade(4);
       }
     }
     else if (usecount >= 30000) {
       usecount = 30000;
       skill.setGrade(5);
     }
 
     return usecount;
   }
 
   public static boolean change_fight_skill(ArrayList<UserSkill> skilist, int roleid) {
     if (SkillDAO.change_fight_skill(skilist, roleid)) {
       return true;
     }
     return false;
   }
 
   public static boolean deleteRoleSkill(int roleid, int skillid)
   {
     terminateSGgetUserSkillCache(roleid, skillid);
     terminateSkillList(roleid);
     return SkillDAO.deleteSkillBySkillid(roleid, skillid);
   }
 
   public static boolean deleteCortegeSkillBySkillid(int roleid, int skillid)
   {
     terminateCortegeBySkillLid(roleid, skillid);
     terminateCortegeSkillL(roleid);
     return SkillDAO.deleteCortegeSkillBySkillid(roleid, skillid);
   }
 
   public static UserSkill getFirstSkillInfo(int roleid) {
     UserSkill bean = null;
     String key = "SGgetFirstSkillInfo|" + roleid;
     if ((bean = (UserSkill)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = SkillDAO.getFirstSkillInfo(roleid);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static UserSkill getCortegeFirstSkillInfo(int cortegeid) {
     UserSkill bean = null;
     String key = "SGgetCortegeFirstSkillInfo|" + cortegeid;
     if ((bean = (UserSkill)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = SkillDAO.getCortegeFirstSkillInfo(cortegeid);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.SkillLogic
 * JD-Core Version:    0.6.2
 */