 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.mtk.logic.MTK_TransformLogic;
 import java.util.Random;
 
 public class Formulary
 {
   private static Random rd = new Random();
 
   public static int calcMaxSp(int roleid, int P, float G, int armingV)
   {
     if (roleid > 0) {
       G = MTK_TransformLogic.getSp(roleid, G);
     }
 
     return SanGuoUtil.floatToint((10 + P) * G + armingV);
   }
 
   public static int calcMaxHp(int roleid, int lvl, int P, float G, int initV, int armingV)
   {
     int E = SanGuoUtil.floatToint((100 - lvl) / 5);
     if (roleid > 0) {
       G = MTK_TransformLogic.getHp(roleid, G);
     }
     return SanGuoUtil.floatToint((lvl + E) * P * G + initV + armingV);
   }
 
   public static int calcMaxMp(int lvl, int P, float G, int initV, int armingV)
   {
     int E = SanGuoUtil.floatToint((100 - lvl) / 5);
     return SanGuoUtil.floatToint((lvl + E) * P * G + initV + armingV);
   }
 
   public static int calcMaxAp(int roleid, int lvl, int P, float G, int initV, int armingV)
   {
     if (roleid > 0) {
       G = MTK_TransformLogic.getAp(roleid, G);
     }
 
     int E = SanGuoUtil.floatToint((100 - lvl) / 5);
     return SanGuoUtil.floatToint((lvl + E) * P * G / 5.0F + initV + armingV);
   }
 
   public static int calcHorseAp(int lvl, int ap_ini, int ap_p, float czl)
   {
     return SanGuoUtil.floatToint((ap_ini * 0.7F + ap_p) * lvl * czl / 5.0F + ap_ini);
   }
 
   public static int calcHorseHp(int lvl, int hp_ini, int hp_p, float czl) {
     return SanGuoUtil.floatToint((hp_ini * 0.7F + hp_p) * lvl * czl + hp_ini);
   }
 
   public static int calcHorseMp(int lvl, int mp_ini, int mp_p, float czl) {
     return SanGuoUtil.floatToint((mp_ini * 0.7F + mp_p) * lvl * czl + mp_ini);
   }
 
   public static int calcHorseSp(int sp_ini, int sp_p, float czl) {
     return SanGuoUtil.floatToint((sp_ini + sp_p) * czl);
   }
 
   public static int calcNpcMaxSp1(int cid, float G, int P, int initV)
   {
     if (cid > 0) {
       G = MTK_TransformLogic.getCortegeSp(cid, G);
     }
     int v = SanGuoUtil.floatToint((initV + P) * G);
     return v;
   }
 
   public static int calcNpcMaxSp(int cid, float G, int P, int initV) {
     if (cid > 0) {
       G = MTK_TransformLogic.getCortegeSp(cid, G);
     }
     int v = SanGuoUtil.floatToint((initV + P) * G);
     UserSkill skillbean = SkillLogic.getCortegeSkillID(cid);
     if ((skillbean != null) && ((skillbean.getSkillid() == 6) || (skillbean.getSkillid() == 11) || (skillbean.getSkillid() == 12) || (skillbean.getSkillid() == 5) || (skillbean.getSkillid() == 16))) {
       v = SanGuoUtil.floatToint(v * 0.9F);
     }
 
     return v;
   }
 
   public static int calcNpcDf(int hp_p, int lvl)
   {
     int a = 0;
     if (lvl <= 10)
       a = 15;
     else if (lvl <= 30)
       a = 20;
     else if (lvl <= 50)
       a = 25;
     else if (lvl <= 70)
       a = 30;
     else {
       a = 35;
     }
     return hp_p * 2 + a;
   }
 
   public static int calcNpcMaxHp(int cid, int lvl, int hp_p, float czl, int hp_ini)
   {
     if (cid > 0) {
       czl = MTK_TransformLogic.getCortegeHp(cid, czl);
     }
     int v = SanGuoUtil.floatToint(czl * lvl * hp_p + 0.7F * czl * lvl * hp_ini + hp_ini);
 
     return v;
   }
 
   public static int calcNpcMaxHp(int lvl, int hp_p, float czl, int hp_ini)
   {
     int v = SanGuoUtil.floatToint(czl * lvl * hp_p + 0.7F * czl * lvl * hp_ini + hp_ini);
 
     return v;
   }
 
   public static int calcMercenaryMaxHp(int lvl, int hp_p, float czl, int hp_ini)
   {
     return SanGuoUtil.floatToint(czl * lvl * hp_p + 0.7F * czl * lvl * hp_ini + hp_ini);
   }
 
   public static int calcNpcMaxMp(int lvl, int mp_p, float czl, int mp_ini)
   {
     return SanGuoUtil.floatToint(czl * lvl * mp_p + 0.7F * czl * lvl * mp_ini + mp_ini);
   }
 
   public static int calcNpcMaxAp(int lvl, int ap_p, float czl, int ap_ini)
   {
     int v = SanGuoUtil.floatToint(0.2F * czl * lvl * ap_p + 0.14F * czl * lvl * ap_ini + ap_ini);
     return v;
   }
 
   public static int calcMercenaryMaxSp(float G, int P, int initV)
   {
     return SanGuoUtil.floatToint((initV + P) * G);
   }
 
   public static int calcNpcMaxAp(int cid, int lvl, int ap_p, float czl, int ap_ini)
   {
     if (cid > 0) {
       czl = MTK_TransformLogic.getCortegeAp(cid, czl);
     }
     int v = SanGuoUtil.floatToint(0.2F * czl * lvl * ap_p + 0.14F * czl * lvl * ap_ini + ap_ini);
 
     return v;
   }
 
   public static int getAttValue(int ap, float skillMul, boolean bj)
   {
     int aa = SanGuoUtil.floatToint(2 * ap * 0.1F);
     if (aa <= 0) {
       aa = 2;
     }
     int reaLAttValue = SanGuoUtil.floatToint(ap - ap * 0.1F) + rd.nextInt(aa);
 
     if (skillMul > 0.0F) {
       reaLAttValue = SanGuoUtil.floatToint(reaLAttValue * skillMul);
     }
 
     if (bj) {
       reaLAttValue = SanGuoUtil.floatToint(reaLAttValue * 1.5F);
     }
     return reaLAttValue;
   }
 
   public static int getRecValue(int df, float talent_effect)
   {
     return SanGuoUtil.floatToint(df * (1.0F - talent_effect));
   }
 
   public static int getHurtValue(int attValue, int recValue, float wlkx, float wlct)
   {
     int v = 0;
     if (wlct > wlkx)
       v = SanGuoUtil.floatToint(attValue - recValue);
     else {
       v = SanGuoUtil.floatToint((attValue - recValue) * (1.0F + wlct - wlkx));
     }
     if (v <= 0) {
       v = 1;
     }
     return v;
   }
 
   public static int getPlayerWinExp(int playerLvl, int npcLvl, int standartExp, int npcnum)
   {
     int exp = 0;
     if (playerLvl == 0)
       exp = 20;
     else if (npcLvl - playerLvl > 5)
       exp = SanGuoUtil.floatToint((playerLvl + 5) / playerLvl * (standartExp * 0.5F) + standartExp * 0.1F * npcnum);
     else if (playerLvl - npcLvl > 10)
       exp = rd.nextInt(10) + 1;
     else {
       exp = SanGuoUtil.floatToint(standartExp * 0.4F + (npcLvl - playerLvl) * standartExp * 0.05F + standartExp * 0.15F * npcnum);
     }
     if (exp == 0) {
       exp = rd.nextInt(10) + 1;
     }
     return exp;
   }
 
   public static int getFightFailExp(int playerUpLvlExp)
   {
     return SanGuoUtil.floatToint(playerUpLvlExp * 0.02F);
   }
 
   public static int getPkFailExp(int playerUpLvlExp)
   {
     return SanGuoUtil.floatToint(playerUpLvlExp * ((rd.nextInt(21) + 10) / 100.0F));
   }
 
   public static float getMzl(float mzl, float dsl, float talent_effect)
   {
     return mzl - dsl * (1.0F - talent_effect);
   }
 
   public static int getNextLvlNeedExpCount(int roleCurLvl)
   {
     float exp = 0.0F;
     for (int i = 1; i <= roleCurLvl; i++) {
       if (i == 1)
         exp = 1.0F;
       else {
         exp += SanGuoLogic.getUpLvlExp(i - 1);
       }
     }
     return SanGuoUtil.floatToint(exp);
   }
 
   public static int getLvlByCurExp(int curExp)
   {
     float exp = 0.0F;
     for (int i = 1; i <= 141; i++) {
       if (i == 1)
         exp = 0.0F;
       else {
         exp += SanGuoLogic.getUpLvlExp(i - 1);
       }
       if (exp > curExp)
         return i - 1;
       if (i - 1 >= 140) {
         return 140;
       }
     }
     return 0;
   }
 
   public static int getLvlByTalentExp(int taExp) {
     float exp = 0.0F;
     for (int i = 1; i <= 161; i++) {
       if (i == 1)
         exp = 0.0F;
       else {
         exp += SanGuoLogic.getUpTalentLvlExp(i - 1);
       }
       if (exp > taExp) {
         return i - 1;
       }
     }
     return 0;
   }
 
   public static int getUpdateNeedExp(int roleCurLvl)
   {
     float exp = 0.0F;
     for (int i = 0; i <= roleCurLvl; i++) {
       if ((i == 1) || (i == 0))
         exp = 100.0F;
       else if (i <= 10)
         exp += 150.0F;
       else if (i <= 20)
         exp = (exp + 500.0F) * 1.1F;
       else if (i <= 30)
         exp = (exp + 1000.0F) * 1.1F;
       else if (i <= 40)
         exp *= 1.1F;
       else if (i <= 100)
         exp *= 1.06F;
       else {
         exp *= 1.05F;
       }
     }
     return SanGuoUtil.floatToint(exp);
   }
 
   public static int getTalentUpdateNeedExp(int talentLvl)
   {
     float exp = 0.0F;
     for (int i = 1; i <= talentLvl; i++) {
       if (i == 1)
         exp = 100.0F;
       else if ((i <= 20) && (i >= 2))
         exp *= 1.1F;
       else if ((i <= 100) && (i >= 21))
         exp *= 1.01F;
       else if ((i <= 120) && (i >= 101))
         exp *= 1.1F;
       else if ((i <= 160) && (i >= 121)) {
         exp *= 1.01F;
       }
     }
     return SanGuoUtil.floatToint(exp);
   }
 
   public static int getFightNum(int roleCurLvl)
   {
     float num = 0.0F;
     for (int i = 0; i <= roleCurLvl; i++) {
       if ((i == 0) || (i == 1))
         num = 2.0F;
       else if (i <= 10)
         num += 3.0F;
       else if (i <= 20)
         num = (num + 10.0F) * 1.05F;
       else if (i <= 30)
         num = (num + 20.0F) * 1.05F;
       else if (i <= 100)
         num *= 1.05F;
       else {
         num *= 1.04F;
       }
     }
     return SanGuoUtil.floatToint(num);
   }
 
   public static int getStandarExp(int roleCurLvl) {
     if (roleCurLvl >= 0) {
       return getUpdateNeedExp(roleCurLvl) / getFightNum(roleCurLvl);
     }
     return 0;
   }
 
   public static int getUplLvlJlMoney(int roleCurLvl)
   {
     float money = 0.0F;
     for (int i = 1; i <= roleCurLvl; i++) {
       if (i == 1)
         money = 300.0F;
       else if (i <= 10)
         money += 10.0F;
       else if (i <= 20)
         money += 20.0F;
       else if (i <= 30)
         money += 30.0F;
       else if (i <= 40)
         money += 50.0F;
       else if (i <= 50)
         money += 100.0F;
       else if (i <= 60)
         money += 150.0F;
       else if (i <= 70)
         money += 200.0F;
       else if (i <= 80)
         money += 300.0F;
       else if (i <= 90)
         money += 450.0F;
       else {
         money += 500.0F;
       }
     }
     return SanGuoUtil.floatToint(money);
   }
 
   public static int getWinMoney(int roleCurLvl, int npcLvl)
   {
     int money = 0;
     if ((roleCurLvl - npcLvl > 5) || (roleCurLvl <= 10))
       money = 0;
     else if (roleCurLvl <= 20)
       money = 40;
     else if (roleCurLvl <= 30)
       money = 60;
     else if (roleCurLvl <= 40) {
       money = 80;
     }
     else
     {
       money = 100;
     }
 
     return money;
   }
 
   public static int getCatchMzl(int npcCurHp, int npcMaxHp, int playerLvl, int npcLvl, boolean jjl)
   {
     int mzl = 0;
     mzl = SanGuoUtil.floatToint((0.1F + (1 - npcCurHp / npcMaxHp) * 0.2F + 0.2F * (playerLvl - npcLvl) / 100.0F) * 100.0F);
     if (jjl) {
       mzl += 100;
     }
     return mzl;
   }
 
   public static int calcMercenaryMaxAp(int lvl, int ap_p, float czl, int ap_ini)
   {
     int v = SanGuoUtil.floatToint(0.2F * czl * lvl * ap_p + 0.14F * czl * lvl * ap_ini + ap_ini);
     return v;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.Formulary
 * JD-Core Version:    0.6.2
 */