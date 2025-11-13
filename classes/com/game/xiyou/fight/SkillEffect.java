 package com.game.xiyou.fight;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FightQueue;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.logic.SkillLogic;
 import java.util.ArrayList;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class SkillEffect
 {
   private static Random rd = new Random();
   public static int EFFECTTYPE_COMMAND = 0;
   public static int EFFECTTYPE_HUAJING = 1;
 
   public static String[] jnxg = { 
     "0", 
     "1级效果=对单一目标造成600-2600伤害<br/>2级效果=对单一目标造成1600-5600伤害<br/>3级效果=对单一目标造成2800-8800伤害<br/>4级效果=对单一目标造成4200-12200伤害<br/>5级效果=对单一目标造成6000-16000伤害<br/>化境效果:对单一目标造成伤害18000-25000<br/>注：熟练度越高威力越大，会受到“抗物理”抗性的抵抗降低伤害效果。", 
     "0", 
     "1级效果=对每个目标造成400-900伤害<br/>2级效果=对每个目标造成900-1900伤害<br/>3级效果=对每个目标造成1100-2600伤害<br/>4级效果=对每个目标造成2000-4000伤害<br/>5级效果=对每个目标造成2500-5000伤害<br/>3目标：3级技能，技能熟练度达到5000<br/>4目标：5级技能，技能熟练度达到15000<br/>化境效果:对每个目标造成6000-9000伤害<br/>注：熟练度越高威力越大，会受到“抗飞砂”抗性的影响降低伤害效果", 
     "0", 
     "1级效果=对每个目标的计策成功率60-66%<br/>2级效果=对每个目标的计策成功率60-72%<br/>3级效果=对每个目标的计策成功率60-78%<br/>4级效果=对每个目标的计策成功率60-84%<br/>5级效果=对每个目标的计策成功率60-90%<br/>化境效果:对每个目标的计策成功率100-110%<br/>2目标：2级技能，技能熟练度达到1500<br/>3目标：3级技能，技能熟练度达到5000<br/>注：熟练度越高越容易使敌人中计，会受到“抗围困”抗性的抵抗降低计策成功率。", 
     "1级效果=每目标可补充100-500气血值。<br/>2级效果=每目标可补充200-1800气血值。<br/>3级效果=每目标可补充300-3900气血值。<br/>4级效果=每目标可补充400-6800气血值。<br/>5级效果=每目标可补充500-10500气血值。<br/>化境效果:每目标可补充12000-15000气血值<br/>3目标：4级技能，技能熟练度达到5000<br/>注：所可以补充的气血值受所扣减的法力值量影响，熟练度越高扣减法力越多补充气血也越多，如自身法力值过低会使当前技能无法发挥最佳效果。", 
     "1级效果=攻击力提升110-116% <br/>2级效果=攻击力提升115-127%<br/>3级效果=攻击力提升120-138%<br/>4级效果=攻击力提升125-149%<br/>5级效果=攻击力提升130-160%<br/>化境效果:攻击力提升180-200%<br/>注：熟练度越高提升效果越明显", 
     "1级效果=对每个目标造成400-900伤害<br/>2级效果=对每个目标造成900-1900伤害<br/>3级效果=对每个目标造成1100-2600伤害<br/>4级效果=对每个目标造成2000-4000伤害<br/>5级效果=对每个目标造成2500-5000伤害<br/>化境效果:对每个目标造成6000-9000伤害<br/>3目标：3级技能，技能熟练度达到5000<br/>4目标：5级技能，技能熟练度达到15000<br/>注：熟练度越高威力越大，会受到“抗妖火”抗性的影响降低伤害效果", 
     "1级效果=可损耗目标17-21%的气血和法力值<br/>2级效果=可损耗目标19-27%的气血和法力值<br/>3级效果=可损耗目标21-33%的气血和法力值<br/>4级效果=可损耗目标23-39%的气血和法力值<br/>5级效果=可损耗目标25-45%的气血和法力值<br/>化境效果:可损耗目标47-50%的气血和法力值<br/>注：熟练度越高威力越大", 
     "1级效果=可损耗目标11-14%的气血和法力值<br/>2级效果=可损耗目标12-18%的气血和法力值<br/>3级效果=可损耗目标13-22%的气血和法力值<br/>4级效果=可损耗目标14-26%的气血和法力值<br/>5级效果=可损耗目标15-30%的气血和法力值<br/>化境效果:可损耗每目标31-33%的气血和法力值<br/>3目标：4级技能，技能熟练度达到10000<br/>注：熟练度越高威力越大", 
     "1级效果=计策成功率60-66% <br/>2级效果=计策成功率60-72%<br/>3级效果=计策成功率60-78%<br/>4级效果=计策成功率60-84%<br/>5级效果=计策成功率60-90%<br/>化境效果:对每个目标的计策成功率100-110%<br/>注：熟练度越高越容易使敌人中计，会受到“抗扰乱”抗性的抵抗降低计策成功率。", 
     "1级效果=计策成功率60-66% <br/>2级效果=计策成功率60-72%<br/>3级效果=计策成功率60-78%<br/>4级效果=计策成功率60-84%<br/>5级效果=计策成功率60-90%<br/>化境效果:对每个目标的计策成功率100-110%<br/>注：熟练度越高越容易使敌人中计，会受到“抗封锁”抗性的抵抗降低计策成功率。", 
     "1级效果=对单一目标造成600-1800伤害<br/>2级效果=对单一目标造成1600-4000伤害<br/>3级效果=对单一目标造成2800-6400伤害<br/>4级效果=对单一目标造成4200-9000伤害<br/>5级效果=对单一目标造成6000-12000伤害<br/>化境效果:对单一目标造成14000-20000伤害<br/>注：熟练度越高威力越大，会受到“抗雷霆”抗性的影响降低伤害效果。", 
     "1级效果=毒2回合，每回合对每目标造成200-450伤害<br/>2级效果=毒2回合，每回合对每目标造成450-950伤害<br/>3级效果=毒3回合，每回合对每目标造成550-1300伤害<br/>4级效果=毒3回合，每回合对每目标造成1000-2000伤害<br/>5级效果=毒3回合，每回合对每目标造成1250-2500伤害<br/>化境效果:每回合对每目标造成3000-4500伤害<br/>3目标：3级技能，技能熟练度达到5000<br/>4目标：5级技能，技能熟练度达到15000<br/>注：熟练度越高威力越大，会受到“抗毒术”抗性的影响降低伤害效果。", 
     "1级效果=使2目标获得200防御力附加1-3%抗物理和1-2%抗法术<br/>2级效果=使2目标获得400防御力附加1-6%抗物理和1-4%抗法术<br/>3级效果=使3目标获得600防御力附加1-9%抗物理和1-6%抗法术<br/>4级效果=使3目标获得800防御力附加1-12%抗物理和1-8%抗法术<br/>5级效果=使4目标获得1000防御力附加1-15%抗物理和1-10%抗法术<br/>化境效果=使4目标获得1000防御力附加15-20%抗物理和12-15%抗法术<br/>注：熟练度越高抗性越强，有效降低仙人技能成功率和妖魔的法术伤害。", 
     "1级效果=解除计策成功率30-38%<br/>2级效果=解除计策成功率30-46%<br/>3级效果=解除计策成功率30-54%<br/>4级效果=解除计策成功率30-62%<br/>5级效果=解除计策成功率30-70%<br/>化境效果=解除计策成功率75-80%<br/>注：熟练度越高越解除计策成功率就越高。", 
     "1级效果=对主目标造成600-1800伤害，其他目标受到400-900溅射伤害<br/>2级效果=对主目标造成1600-4000伤害，其他目标受到900-1900溅射伤害<br/>3级效果=对主目标造成2800-6400伤害，其他目标受到1100-2600溅射伤害<br/>4级效果=对主目标造成4200-9000伤害，其他目标受到2000-4000溅射伤害<br/>5级效果=对主目标造成6000-12000伤害，其他目标受到2500-5000溅射伤害<br/>化境效果=对主目标造成14000-20000伤害，其他目标受到6000-9000溅射伤害<br/>注：熟练度越高威力越大，会受到“抗雷霆”抗性的影响降低伤害效果。", 
     "1级效果=1目标，3回合，各目标成功率30-38% <br/>2级效果=2目标，3回合，各目标成功率30-46%<br/>3级效果=3目标，4回合，各目标成功率30-54%<br/>4级效果=4目标，4回合，各目标成功率30-62%<br/>5级效果=4目标，5回合，各目标成功率30-70%<br/>化境效果=4目标，5回合，各目标成功率75-80%<br/>化境2 =4目标，5回合，各目标成功率80-85%<br/>注：熟练度越高隐藏数据的成功率越高。", 
     "1级效果=1目标，3回合，各目标速度分别提升0-1.6%<br/>2级效果=2目标，3回合，各目标速度分别提升1.6-3.2%<br/>3级效果=2目标，4回合，各目标速度分别提升3.2-4.8%<br/>4级效果=3目标，4回合，各目标速度分别提升4.8-6.4%<br/>5级效果=4目标，5回合，各目标速度分别提升6.4-8%<br/>化境效果=4目标，5回合，各目标速度分别提升8-10%<br/>化境2=4目标，5回合，各目标速度分别提升10-12%" };
 
   public static void ws_Skill_1_ID1_Effect(UserSkill skill, FightAtt att, FightAtt rec)
   {
     FightAtt rec_fz = null;
     int hurt_fz = 0;
 
     att.increateSkillUseCount(skill);
     int count = 0;
     int useCount = 0;
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       count = getSkillUseMaxCount(skill, att);
       useCount = count;
     } else {
       useCount = skill.getUseCount() + att.getSkillUseCount(skill.getSkillid());
     }
 
     int descHp = useCount / 3;
     int hurtValue = 0;
     int descMp = 0;
     int ap = att.getAp();
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND)
     {
       descMp = SkillLogic.getSkillNeedMp(att.getBaseRoletype(), skill.getGrade(), useCount);
       switch (skill.getGrade())
       {
       case 1:
         hurtValue = SanGuoUtil.floatToint(600 + descHp + ap * 0.5F);
         break;
       case 2:
         hurtValue = SanGuoUtil.floatToint(1600 + descHp + ap * 0.5F);
         break;
       case 3:
         hurtValue = SanGuoUtil.floatToint(2800 + descHp + ap * 0.5F);
         break;
       case 4:
         hurtValue = SanGuoUtil.floatToint(4200 + descHp + ap * 0.5F);
         break;
       case 5:
         hurtValue = SanGuoUtil.floatToint(6000 + descHp + ap * 0.5F);
       default:
         break;
       }
     } else if (skill.getEffecttype() == EFFECTTYPE_HUAJING)
     {
       descMp = SkillLogic.getHuaJingSkillNeedMp(att.getBaseRoletype(), 5, useCount);
       switch (skill.getGrade())
       {
       case 1:
         hurtValue = SanGuoUtil.floatToint(17000.0F + 5000 * useCount / 20000.0F + ap * 0.5F);
         descHp = SanGuoUtil.floatToint(10000.0F + useCount / 20000.0F * 2500.0F);
         break;
       case 2:
         hurtValue = SanGuoUtil.floatToint(22000.0F + 5000 * useCount / 20000.0F + ap * 0.5F);
         descHp = SanGuoUtil.floatToint(12500.0F + useCount / 20000.0F * 2500.0F);
         break;
       case 3:
         hurtValue = SanGuoUtil.floatToint(27000.0F + 5000 * useCount / 20000.0F + ap * 0.5F);
         descHp = SanGuoUtil.floatToint(15000.0F + useCount / 20000.0F * 2500.0F);
         break;
       }
 
     }
 
     SkillLogic.transformSkill(att, skill);
     if (att.getHp() > 0.1F * att.getMaxHp())
     {
       int att_hp;
       if (att.getHp() < descHp)
       {
         int att_hp = att.getHp() - 1;
         att.descreateHp(att.getHp(), false);
         att.setHp(1);
       }
       else
       {
         att_hp = descHp;
         att.descreateHp(descHp, false);
       }
 
       att.descreateMp(descMp);
       if (hurtValue > 0)
       {
         att.isYongbing();
 
         hurtValue = SanGuoUtil.floatToint(hurtValue * (1.0F - rec.getKss()));
         if (hurtValue == 0)
         {
           hurtValue = 1;
         }
         float hurt = FightLogic.getWoodAttack(att, rec);
         if (hurt != 0.0F) {
           hurtValue = SanGuoUtil.floatToint((hurt + 1.0F) * hurtValue);
         }
         if (att.getUp_skill1() > 0.0F) {
           hurtValue = SanGuoUtil.floatToint(hurtValue * (1.0F + att.getUp_skill1()));
         }
         if ((att.isYongbing()) && (rec.isYuanshe())) {
           hurtValue = 1;
         }
 
         if (rec.getFanzhen() > 0.0F) {
           rec_fz = rec;
           hurt_fz = hurtValue;
         }
         if (hurtValue == 0) {
           hurtValue = 1;
         }
         rec.descreateHp(hurtValue, true);
         boolean checkSkillFz = checkSkillFz(rec, hurtValue);
         if (checkSkillFz)
         {
           if (hurtValue > 0)
           {
             att.descreateHp(hurtValue, false);
           }
         }
 
         ArrayList tmpA = new ArrayList();
         ArrayList tmpA1 = new ArrayList();
         tmpA.add(new int[] { att.getIndexID(), 0, -att_hp, -descMp });
         tmpA.add(new int[] { rec.getIndexID(), 0, -hurtValue });
         tmpA1.add(new int[] { att.getIndexID(), -hurtValue });
         FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill.getName(), "attobject" + skill.getName() + 
           "攻recobject" + hurtValue + "血", 1);
 
         if (checkSkillFz)
         {
           FightLogs.addLogs(att, rec, tmpA1, 14, skill.getSkillid(), skill.getName() + "(被反震)", "attobject" + skill.getName() + 
             "反震recobject" + att_hp + "血", 1);
         }
 
         if (!rec.isAlive())
         {
           FightLogs.addLogs(att, rec, null, 30, rec.getIndexID(), "", "recobject被打败", 1);
         }
       }
       if ((rec_fz != null) && (rec_fz.getFanzhen() > 0.0F)) {
         hurt_fz = SanGuoUtil.floatToint(rec_fz.getFanzhen() * hurt_fz);
         if (hurt_fz <= 0) {
           hurt_fz = 1;
         }
         att.descreateHp(hurt_fz, false);
         ArrayList tmpA = new ArrayList();
         tmpA.add(new int[] { att.getIndexID(), -hurt_fz });
 
         FightLogs.addLogs(rec_fz, att, tmpA, 14, 0, "天赋反震", "attobject反震recobject" + hurt_fz + "血", 1);
       }
 
     }
     else
     {
       FightLogs.addLogs(att, rec, null, 15, skill.getSkillid(), "气血不足，舍生失败", "气血不足10%,无法使用" + skill.getName(), 1);
     }
   }
 
   public static void ws_Skill_4_ID10_Effect(UserSkill skill, FightAtt att, FightAtt rec)
   {
     FightAtt rec_fz = null;
     int hurt_fz = 0;
     att.increateSkillUseCount(skill);
     int count = 0;
     int useCount = 0;
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       count = getSkillUseMaxCount(skill, att);
       useCount = count;
     } else {
       useCount = skill.getUseCount() + att.getSkillUseCount(skill.getSkillid());
     }
     int hurtHpValue = 0;
     int hurtMpValue = 0;
     int descMp = 0;
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND) {
       descMp = SkillLogic.getSkillNeedMp(att.getBaseRoletype(), skill
         .getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         hurtHpValue = 100 + SanGuoUtil.floatToint(rec.getHp() * (
           0.17F + useCount / 30000.0F * 0.2F + (att.getUp_skill10() > 0.0F ? att.getUp_skill10() : 0.0F)));
         hurtMpValue = 100 + SanGuoUtil.floatToint(rec.getMp() * (
           0.17F + useCount / 30000.0F * 0.2F + (att.getUp_skill10() > 0.0F ? att.getUp_skill10() : 0.0F)));
         break;
       case 2:
         hurtHpValue = 200 + SanGuoUtil.floatToint(rec.getHp() * (
           0.19F + useCount / 30000.0F * 0.2F + (att.getUp_skill10() > 0.0F ? att.getUp_skill10() : 0.0F)));
         hurtMpValue = 200 + SanGuoUtil.floatToint(rec.getMp() * (
           0.19F + useCount / 30000.0F * 0.2F + (att.getUp_skill10() > 0.0F ? att.getUp_skill10() : 0.0F)));
         break;
       case 3:
         hurtHpValue = 300 + SanGuoUtil.floatToint(rec.getHp() * (
           0.21F + useCount / 30000.0F * 0.2F + (att.getUp_skill10() > 0.0F ? att.getUp_skill10() : 0.0F)));
         hurtMpValue = 300 + SanGuoUtil.floatToint(rec.getMp() * (
           0.21F + useCount / 30000.0F * 0.2F + (att.getUp_skill10() > 0.0F ? att.getUp_skill10() : 0.0F)));
         break;
       case 4:
         hurtHpValue = 400 + SanGuoUtil.floatToint(rec.getHp() * (
           0.23F + useCount / 30000.0F * 0.2F + (att.getUp_skill10() > 0.0F ? att.getUp_skill10() : 0.0F)));
         hurtMpValue = 400 + SanGuoUtil.floatToint(rec.getMp() * (
           0.23F + useCount / 30000.0F * 0.2F + (att.getUp_skill10() > 0.0F ? att.getUp_skill10() : 0.0F)));
         break;
       case 5:
         hurtHpValue = 500 + SanGuoUtil.floatToint(rec.getHp() * (
           0.25F + useCount / 30000.0F * 0.2F + (att.getUp_skill10() > 0.0F ? att.getUp_skill10() : 0.0F)));
         hurtMpValue = 500 + SanGuoUtil.floatToint(rec.getMp() * (
           0.25F + useCount / 30000.0F * 0.2F + (att.getUp_skill10() > 0.0F ? att.getUp_skill10() : 0.0F)));
       default:
         break;
       } } else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       descMp = SkillLogic.getHuaJingSkillNeedMp(att.getBaseRoletype(), 5, 
         useCount);
       switch (skill.getGrade()) {
       case 1:
         hurtHpValue = 600 + SanGuoUtil.floatToint(rec.getHp() * (
           0.47F + 0.03F * useCount / 20000.0F + (att.getUp_skill10() > 0.0F ? att.getUp_skill10() : 0.0F)));
         hurtMpValue = 600 + SanGuoUtil.floatToint(rec.getMp() * (
           0.47F + 0.03F * useCount / 20000.0F + (att.getUp_skill10() > 0.0F ? att.getUp_skill10() : 0.0F)));
         break;
       case 2:
         hurtHpValue = 800 + SanGuoUtil.floatToint(rec.getHp() * (
           0.5F + 0.03F * useCount / 20000.0F + (att.getUp_skill10() > 0.0F ? att.getUp_skill10() : 0.0F)));
         hurtMpValue = 800 + SanGuoUtil.floatToint(rec.getMp() * (
           0.5F + 0.03F * useCount / 20000.0F + (att.getUp_skill10() > 0.0F ? att.getUp_skill10() : 0.0F)));
         break;
       case 3:
         hurtHpValue = 1000 + SanGuoUtil.floatToint(rec.getHp() * (
           0.53F + 0.03F * useCount / 20000.0F + (att.getUp_skill10() > 0.0F ? att.getUp_skill10() : 0.0F)));
         hurtMpValue = 1000 + SanGuoUtil.floatToint(rec.getMp() * (
           0.53F + 0.03F * useCount / 20000.0F + (att.getUp_skill10() > 0.0F ? att.getUp_skill10() : 0.0F)));
         break;
       }
 
     }
 
     SkillLogic.transformSkill(att, skill);
 
     att.descreateMp(descMp);
     float hurt = 0.0F;
     if (hurtHpValue > 0) {
       hurt = FightLogic.getWoodAttack(att, rec);
       if (hurt != 0.0F) {
         hurtHpValue = SanGuoUtil.floatToint((hurt + 1.0F) * hurtHpValue);
       }
       hurtHpValue = SanGuoUtil.floatToint(hurtHpValue * (1.0F - rec.getKxhp()));
       if (hurtHpValue <= 0) {
         hurtHpValue = 1;
       }
       if ((att.isYongbing()) && (rec.isYuanshe())) {
         hurtHpValue = 1;
       }
       if (rec.getFanzhen() > 0.0F) {
         rec_fz = rec;
         hurt_fz = hurtHpValue;
       }
       if (hurtHpValue == 0) {
         hurtHpValue = 1;
       }
       rec.descreateHp(hurtHpValue, true);
     }
     if (hurtMpValue > 0) {
       hurtMpValue = SanGuoUtil.floatToint(hurtMpValue * (1.0F - rec.getKxhp()));
       if (hurtMpValue <= 0) {
         hurtMpValue = 1;
       }
 
       if ((att.isYongbing()) && (rec.isYuanshe())) {
         hurtMpValue = 1;
       }
       rec.descreateMp(hurtMpValue);
     }
 
     ArrayList tmpA = new ArrayList();
 
     tmpA.add(new int[] { rec.getIndexID(), 0, -hurtHpValue, -hurtMpValue });
 
     FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill
       .getName(), "attobject" + skill.getName() + "攻recobject" + 
       hurtHpValue + "血," + hurtMpValue + "法", 1);
     if ((rec_fz != null) && (rec_fz.getFanzhen() > 0.0F)) {
       hurt_fz = SanGuoUtil.floatToint(rec_fz.getFanzhen() * hurt_fz);
       if (hurt_fz <= 0) {
         hurt_fz = 1;
       }
       att.descreateHp(hurt_fz, false);
       tmpA = new ArrayList();
       tmpA.add(new int[] { att.getIndexID(), -hurt_fz });
 
       FightLogs.addLogs(rec_fz, att, tmpA, 14, 0, "天赋反震", "attobject反震recobject" + hurt_fz + "血", 1);
     }
 
     if (!rec.isAlive())
       FightLogs.addLogs(att, rec, null, 30, rec.getIndexID(), "", 
         "recobject被打败", 1);
   }
 
   public static void ws_Skill_5_ID9_Effect(UserSkill skill, FightAtt att, FightAtt rec)
   {
     FightAtt rec_fz = null;
     int hurt_fz = 0;
     att.increateSkillUseCount(skill);
     int count = 0;
     int useCount = 0;
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       count = getSkillUseMaxCount(skill, att);
       useCount = count;
     } else {
       useCount = skill.getUseCount() + att.getSkillUseCount(skill.getSkillid());
     }
     int hurtHpValue = 0;
     int hurtMpValue = 0;
     int attackNum = 0;
     int descMp = 0;
     int nomalHurt = 0;
     float persent = 0.0F;
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND) {
       descMp = SkillLogic.getSkillNeedMp(att.getBaseRoletype(), skill
         .getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 2;
         persent = 0.11F + useCount / 30000.0F * 0.15F + (att.getUp_skill9() > 0.0F ? att.getUp_skill9() : 0.0F);
         nomalHurt = 50;
         break;
       case 2:
         attackNum = 2;
         persent = 0.12F + useCount / 30000.0F * 0.15F + (att.getUp_skill9() > 0.0F ? att.getUp_skill9() : 0.0F);
         nomalHurt = 100;
         break;
       case 3:
         attackNum = 2;
         persent = 0.13F + useCount / 30000.0F * 0.15F + (att.getUp_skill9() > 0.0F ? att.getUp_skill9() : 0.0F);
         nomalHurt = 150;
         break;
       case 4:
         if (useCount >= 10000)
           attackNum = 3;
         else {
           attackNum = 2;
         }
         persent = 0.14F + useCount / 30000.0F * 0.15F + (att.getUp_skill9() > 0.0F ? att.getUp_skill9() : 0.0F);
         nomalHurt = 200;
         break;
       case 5:
         if (useCount >= 10000)
           attackNum = 3;
         else {
           attackNum = 2;
         }
         nomalHurt = 250;
         persent = 0.15F + useCount / 30000.0F * 0.15F + (att.getUp_skill9() > 0.0F ? att.getUp_skill9() : 0.0F);
       default:
         break;
       } } else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       descMp = SkillLogic.getHuaJingSkillNeedMp(att.getBaseRoletype(), 5, 
         useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 3;
         persent = 0.31F + 0.02F * useCount / 20000.0F + (att.getUp_skill9() > 0.0F ? att.getUp_skill9() : 0.0F);
         nomalHurt = 300;
         break;
       case 2:
         attackNum = 3;
         persent = 0.33F + 0.02F * useCount / 20000.0F + (att.getUp_skill9() > 0.0F ? att.getUp_skill9() : 0.0F);
         nomalHurt = 400;
         break;
       case 3:
         attackNum = 3;
         persent = 0.35F + 0.02F * useCount / 20000.0F + (att.getUp_skill9() > 0.0F ? att.getUp_skill9() : 0.0F);
         nomalHurt = 500;
         break;
       }
 
     }
 
     SkillLogic.transformSkill(att, skill);
 
     if (att.getObjectType() == 0) {
       attackNum = 1;
     }
 
     att.descreateMp(descMp);
     String r = "";
     int c = 0;
     int d = 0;
     int e = 0;
     hurtHpValue = SanGuoUtil.floatToint(rec.getHp() * persent) + nomalHurt;
     float hurt = FightLogic.getWoodAttack(att, rec);
     if (hurtHpValue > 0) {
       if (hurt != 0.0F) {
         hurtHpValue = SanGuoUtil.floatToint((hurt + 1.0F) * hurtHpValue);
       }
       hurtHpValue = SanGuoUtil.floatToint(hurtHpValue * (1.0F - rec.getKxhp()));
       if (hurtHpValue <= 0) {
         hurtHpValue = 1;
       }
       if ((att.isYongbing()) && (rec.isYuanshe())) {
         hurtHpValue = 1;
       }
       if (rec.getFanzhen() > 0.0F) {
         rec_fz = rec;
         hurt_fz = hurtHpValue;
       }
       if (hurtHpValue == 0) {
         hurtHpValue = 1;
       }
       rec.descreateHp(hurtHpValue, true);
     }
     hurtMpValue = SanGuoUtil.floatToint(rec.getMp() * persent) + nomalHurt;
     if (hurtMpValue > 0) {
       hurtMpValue = SanGuoUtil.floatToint(hurtMpValue * (1.0F - rec.getKxhp()));
       if (hurtMpValue <= 0) {
         hurtMpValue = 1;
       }
       if ((att.isYongbing()) && (rec.isYuanshe())) {
         hurtMpValue = 1;
       }
       rec.descreateMp(hurtMpValue);
     }
     if (!rec.isAlive()) {
       r = r + rec.getName() + "被打败";
     }
     c++;
     d += hurtHpValue;
     e += hurtMpValue;
     ArrayList tmpA = new ArrayList();
 
     int[] tmp = { rec.getIndexID(), 0, -hurtHpValue, -hurtMpValue };
     tmpA.add(tmp);
     if (rec.getObjectType() == 0) {
       att.setAttObject(rec.getQueueKey());
     }
     if (attackNum > 1) {
       FightBase fight = att.getFightManager();
       int[] queue = fight.getFightqueueindex();
       ArrayList fightqueues = fight.getFightqueue();
       int k = 0;
 
       for (int i = queue.length - 1; i >= 0; i--)
       {
         FightQueue fightqueue = (FightQueue)fightqueues.get(queue[i]);
         if ((fightqueue != null) && 
           ((fightqueue.getType() != 1) || 
           (fightqueue
           .getKey() != att.getRoleid())) && 
           ((fightqueue.getType() != 2) || 
           (fightqueue
           .getKey() != att.getRoleid())) && 
           (fightqueue.getKey() != att.getAttObject())) {
           FightAtt otherRec = null;
 
           if ((att.getFightManager().getFightMode() == 2) || 
             (att.getFightManager().getFightMode() == 3)) {
             if (fightqueue.getType() == 1)
               otherRec = (FightAtt)fight.getPlayers().get(
                 Integer.valueOf(fightqueue.getKey()));
             else if (fightqueue.getType() == 2) {
               otherRec = (FightAtt)fight.getCorteges().get(
                 Integer.valueOf(fightqueue.getKey()));
             }
             if ((otherRec != null) && 
               (otherRec.getObjectSide() == att
               .getObjectSide())) {
               otherRec = null;
             }
           }
           else if (fightqueue.getType() == 0) {
             otherRec = (FightAtt)fight.getNpcs().get(
               fightqueue.getKey());
           }
 
           if ((otherRec != null) && (otherRec.isAlive())) {
             c++;
             hurtHpValue = SanGuoUtil.floatToint(otherRec
               .getHp() * 
               persent) + nomalHurt;
             hurtMpValue = SanGuoUtil.floatToint(otherRec
               .getMp() * 
               persent) + nomalHurt;
             d += hurtHpValue;
             e += hurtMpValue;
             if (hurtHpValue <= 0) {
               hurtHpValue = 1;
             }
             if (hurtMpValue <= 0) {
               hurtMpValue = 1;
             }
             if (hurtHpValue > 0) {
               hurt = FightLogic.getWoodAttack(att, otherRec);
               if (hurt != 0.0F) {
                 hurtHpValue = SanGuoUtil.floatToint((hurt + 1.0F) * hurtHpValue);
               }
               if ((att.isYongbing()) && (otherRec.isYuanshe())) {
                 hurtHpValue = 1;
               }
               if (otherRec.getFanzhen() > 0.0F) {
                 rec_fz = otherRec;
                 hurt_fz = hurtHpValue;
               }
               if (hurtHpValue == 0) {
                 hurtHpValue = 1;
               }
               otherRec.descreateHp(hurtHpValue, true);
             }
             if (hurtMpValue > 0) {
               if ((att.isYongbing()) && (otherRec.isYuanshe())) {
                 hurtMpValue = 1;
               }
               otherRec.descreateMp(hurtMpValue);
             }
 
             tmp = new int[] { otherRec.getIndexID(), 
               0, -hurtHpValue, -hurtMpValue };
             tmpA.add(tmp);
 
             if (!otherRec.isAlive()) {
               if (r.length() > 0) {
                 r = r + "<br/>";
               }
               r = r + otherRec.getName() + "被打败";
             }
             k++; if (k == attackNum - 1)
             {
               break;
             }
           }
         }
       }
     }
 
     FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill
       .getName(), "attobject" + skill.getName() + "命中" + c + "目标,共伤" + 
       d + "血," + e + "法", 1);
 
     FightLogs.addLogs(att, null, null, 30, 0, "", r, 1);
     if ((rec_fz != null) && (rec_fz.getFanzhen() > 0.0F)) {
       hurt_fz = SanGuoUtil.floatToint(rec_fz.getFanzhen() * hurt_fz);
       if (hurt_fz <= 0) {
         hurt_fz = 1;
       }
       att.descreateHp(hurt_fz, false);
       tmpA = new ArrayList();
       tmpA.add(new int[] { att.getIndexID(), -hurt_fz });
 
       FightLogs.addLogs(rec_fz, att, tmpA, 14, 0, "天赋反震", "attobject反震recobject" + hurt_fz + "血", 1);
     }
   }
 
   public static void ws_lbwb(UserSkill skill, FightAtt att, FightAtt rec)
   {
     att.increateSkillUseCount(skill);
     int count = 0;
     int useCount = 0;
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       count = getSkillUseMaxCount(skill, att);
       useCount = count;
     } else {
       useCount = skill.getUseCount() + att.getSkillUseCount(skill.getSkillid());
     }
     int attackNum = 0;
     int lastBout = 0;
     float f = 0.0F;
     int descMp = 0;
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND) {
       descMp = SkillLogic.getSkillNeedMp(att.getBaseRoletype(), skill
         .getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 1;
         lastBout = 3;
         f = 1.0F + useCount / 30000.0F * 0.08F;
         break;
       case 2:
         if (useCount > 1500)
           attackNum = 2;
         else {
           attackNum = 1;
         }
         lastBout = 3;
         f = 1.0F + useCount / 30000.0F * 0.08F;
         break;
       case 3:
         if (useCount > 1500)
           attackNum = 2;
         else {
           attackNum = 1;
         }
         lastBout = 4;
         f = 1.0F + useCount / 30000.0F * 0.08F;
         break;
       case 4:
         if (useCount > 5000)
           attackNum = 3;
         else if (useCount > 1500)
           attackNum = 2;
         else {
           attackNum = 1;
         }
         lastBout = 4;
         f = 1.0F + useCount / 30000.0F * 0.08F;
         break;
       case 5:
         if (useCount > 15000)
           attackNum = 4;
         else if (useCount > 5000)
           attackNum = 3;
         else if (useCount > 1500)
           attackNum = 2;
         else {
           attackNum = 1;
         }
         lastBout = 5;
         f = 1.0F + useCount / 30000.0F * 0.08F;
       default:
         break;
       } } else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       descMp = SkillLogic.getHuaJingSkillNeedMp(att.getBaseRoletype(), 
         skill.getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 4;
         lastBout = 5;
         f = 1.08F + 0.02F * useCount / 20000.0F;
         break;
       case 2:
         attackNum = 4;
         lastBout = 5;
         f = 1.1F + 0.02F * useCount / 20000.0F;
         break;
       case 3:
         attackNum = 4;
         lastBout = 5;
         f = 1.12F + 0.02F * useCount / 20000.0F;
         break;
       }
 
     }
 
     ArrayList tmpA = new ArrayList();
 
     SkillLogic.transformSkill(att, skill);
 
     if (att.getObjectType() == 0) {
       attackNum = 1;
     }
 
     att.descreateMp(descMp);
     rec.setSkillIncrSp(f);
     rec.setSkillApMulLastBout(lastBout - 1);
     rec.setLbwb(true);
     rec.getFightManager().changeQueueSp(rec.getObjectType(), rec.getRoleid(), rec.getSp());
     int[] tmp = { rec.getIndexID(), 32 };
     tmpA.add(tmp);
     if (rec.getObjectType() == 0) {
       att.setAttObject(rec.getQueueKey());
     }
     if (attackNum > 1) {
       FightBase fight = att.getFightManager();
       int[] queue = fight.getFightqueueindex();
       ArrayList fightqueues = fight.getFightqueue();
       int k = 0;
       FightAtt otherRec = null;
       for (int i = queue.length - 1; i >= 0; i--) {
         FightQueue fightqueue = (FightQueue)fightqueues.get(queue[i]);
         if ((fightqueue != null) && 
           (fightqueue.getType() != 0)) {
           if ((fightqueue.getType() == 1) && (
             (att.getAttObjectType() != 1) || 
             (fightqueue
             .getKey() != rec.getRoleid())))
           {
             otherRec = (FightAtt)fight.getPlayers().get(
               Integer.valueOf(fightqueue.getKey()));
             if ((otherRec != null) && 
               (!otherRec.isLuan()) && 
               (!otherRec.isSmcgLock()) && 
               (otherRec.getObjectSide() == att
               .getObjectSide()) && (otherRec.isAlive())) {
               otherRec.setSkillIncrSp(f);
               otherRec.setSkillApMulLastBout(lastBout - 1);
               otherRec.setLbwb(true);
               otherRec.getFightManager().changeQueueSp(otherRec.getObjectType(), otherRec.getRoleid(), otherRec.getSp());
               tmp = new int[] { otherRec.getIndexID(), 32 };
               tmpA.add(tmp);
               k++; if (k == attackNum - 1)
                 break;
             }
           }
           else if ((fightqueue.getType() == 2) && (
             (att.getAttObjectType() != 2) || 
             (fightqueue
             .getKey() != att.getAttObject()))) {
             otherRec = (FightAtt)fight.getCorteges().get(
               Integer.valueOf(fightqueue.getKey()));
 
             if ((otherRec != null) && 
               (!otherRec.isLuan()) && 
               (!otherRec.isSmcgLock()) && 
               (otherRec.getObjectSide() == att
               .getObjectSide()) && (otherRec.isAlive())) {
               otherRec.setSkillIncrSp(f);
               otherRec.setSkillApMulLastBout(lastBout - 1);
               otherRec.setLbwb(true);
               otherRec.getFightManager().changeQueueSp(otherRec.getObjectType(), otherRec.getRoleid(), otherRec.getSp());
               tmp = new int[] { otherRec.getIndexID(), 32 };
               tmpA.add(tmp);
               k++; if (k == attackNum - 1)
               {
                 break;
               }
             }
           }
         }
       }
     }
     FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill.getName(), 
       "attobject提高本方成员速度", 1);
     att.getFightManager().queueReSort();
   }
 
   public static void wr_adcc(UserSkill skill, FightAtt att, FightAtt rec)
   {
     att.increateSkillUseCount(skill);
     int count = 0;
     int useCount = 0;
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       count = getSkillUseMaxCount(skill, att);
       useCount = count;
     } else {
       useCount = skill.getUseCount() + att.getSkillUseCount(skill.getSkillid());
     }
     int attackNum = 0;
     int lastBout = 0;
     int gl = 0;
     int descMp = 0;
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND) {
       descMp = SkillLogic.getSkillNeedMp(att.getBaseRoletype(), skill
         .getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 1;
         lastBout = 3;
         gl = SanGuoUtil.floatToint(30.0F + useCount / 30000.0F * 25.0F);
         break;
       case 2:
         attackNum = 2;
         lastBout = 3;
         gl = SanGuoUtil.floatToint(30.0F + useCount / 30000.0F * 25.0F);
         break;
       case 3:
         attackNum = 3;
         lastBout = 4;
         gl = SanGuoUtil.floatToint(30.0F + useCount / 30000.0F * 25.0F);
         break;
       case 4:
         if (useCount > 5000)
           attackNum = 3;
         else {
           attackNum = 2;
         }
         lastBout = 4;
         gl = SanGuoUtil.floatToint(30.0F + useCount / 30000.0F * 25.0F);
         break;
       case 5:
         if (useCount > 15000)
           attackNum = 4;
         else {
           attackNum = 2;
         }
         lastBout = 5;
         gl = SanGuoUtil.floatToint(30.0F + useCount / 30000.0F * 25.0F);
       default:
         break;
       } } else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       descMp = SkillLogic.getHuaJingSkillNeedMp(att.getBaseRoletype(), 
         skill.getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 4;
         lastBout = 5;
         gl = SanGuoUtil.floatToint(60.0F + useCount / 20000.0F * 5.0F);
         break;
       case 2:
         attackNum = 4;
         lastBout = 5;
         gl = SanGuoUtil.floatToint(65.0F + useCount / 20000.0F * 5.0F);
         break;
       case 3:
         attackNum = 4;
         lastBout = 5;
         gl = SanGuoUtil.floatToint(85.0F + useCount / 20000.0F * 5.0F);
         break;
       }
 
     }
 
     ArrayList tmpA = new ArrayList();
 
     SkillLogic.transformSkill(att, skill);
 
     if (att.getObjectType() == 0) {
       attackNum = 1;
     }
 
     int mp_p = att.getMp_p();
     if (mp_p >= 320) {
       mp_p = 320;
     }
     int add = SanGuoUtil.floatToint(20.0F * (mp_p / 320.0F));
     gl += add;
     att.descreateMp(descMp);
     int[] tmp;
     if (SanGuoUtil.getRan(100) < gl) {
       rec.setAdccskill(true);
       rec.setAdccskillBoutCount(0);
       rec.setAdccskillBout(lastBout - 1);
       int[] tmp = { rec.getIndexID(), 64 };
       tmpA.add(tmp);
     } else {
       tmp = new int[] { rec.getIndexID() };
       tmpA.add(tmp);
     }
     if (attackNum > 1) {
       FightBase fight = att.getFightManager();
       int[] queue = fight.getFightqueueindex();
       ArrayList fightqueues = fight.getFightqueue();
       int k = 0;
       FightAtt otherRec = null;
       for (int i = 0; i < queue.length; i++) {
         FightQueue fightqueue = (FightQueue)fightqueues.get(queue[i]);
         if ((fightqueue != null) && 
           (fightqueue.getType() != 0)) {
           if ((fightqueue.getType() == 1) && (
             (att.getAttObjectType() != 1) || 
             (fightqueue
             .getKey() != att.getAttObject())))
           {
             otherRec = (FightAtt)fight.getPlayers().get(
               Integer.valueOf(fightqueue.getKey()));
             if ((otherRec != null) && 
               (otherRec.getObjectSide() == att
               .getObjectSide()) && (otherRec.isAlive())) {
               if (SanGuoUtil.getRan(100) < gl) {
                 otherRec.setAdccskill(true);
                 otherRec.setAdccskillBoutCount(0);
                 otherRec.setAdccskillBout(lastBout - 1);
                 tmp = new int[] { otherRec.getIndexID(), 64 };
 
                 tmpA.add(tmp);
               } else {
                 tmp = new int[] { rec.getIndexID() };
                 tmpA.add(tmp);
               }
               k++; if (k == attackNum - 1)
                 break;
             }
           }
           else if ((fightqueue.getType() == 2) && (
             (att.getAttObjectType() != 2) || 
             (fightqueue
             .getKey() != att.getAttObject()))) {
             otherRec = (FightAtt)fight.getCorteges().get(
               Integer.valueOf(fightqueue.getKey()));
 
             if ((otherRec != null) && 
               (otherRec.getObjectSide() == att
               .getObjectSide()) && (otherRec.isAlive())) {
               if (SanGuoUtil.getRan(100) < gl) {
                 otherRec.setAdccskill(true);
                 otherRec.setAdccskillBoutCount(0);
                 otherRec.setAdccskillBout(lastBout - 1);
                 tmp = new int[] { otherRec.getIndexID(), 64 };
 
                 tmpA.add(tmp);
               } else {
                 tmp = new int[] { otherRec.getIndexID() };
 
                 tmpA.add(tmp);
               }
               k++; if (k == attackNum - 1)
               {
                 break;
               }
             }
           }
         }
       }
     }
     FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill.getName(), 
       "attobject使用暗度陈仓隐藏自己部分战斗数据", 1);
   }
 
   public static void ws_Skill_3_ID7_Effect(UserSkill skill, FightAtt att, FightAtt rec)
   {
     att.increateSkillUseCount(skill);
     int count = 0;
     int useCount = 0;
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       count = getSkillUseMaxCount(skill, att);
       useCount = count;
     } else {
       useCount = skill.getUseCount() + att.getSkillUseCount(skill.getSkillid());
     }
     int attackNum = 0;
     int lastBout = 0;
     float f = 0.0F;
     float a = 0.0F;
     float b = 0.0F;
     int descMp = 0;
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND) {
       descMp = SkillLogic.getSkillNeedMp(att.getBaseRoletype(), skill
         .getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 1;
         lastBout = 3;
         f = 1.1F + useCount / 30000 * 0.3F;
         a = 0.15F * (useCount / 30000.0F);
         b = 0.1F * (useCount / 30000.0F);
         break;
       case 2:
         if (useCount > 1500)
           attackNum = 2;
         else {
           attackNum = 1;
         }
         lastBout = 3;
         f = 1.15F + useCount / 30000 * 0.3F;
         a = 0.15F * (useCount / 30000.0F);
         b = 0.1F * (useCount / 30000.0F);
         break;
       case 3:
         if (useCount > 1500)
           attackNum = 2;
         else {
           attackNum = 1;
         }
         lastBout = 4;
         f = 1.2F + useCount / 30000 * 0.3F;
         a = 0.15F * (useCount / 30000.0F);
         b = 0.1F * (useCount / 30000.0F);
         break;
       case 4:
         if (useCount > 5000)
           attackNum = 3;
         else if (useCount > 1500)
           attackNum = 2;
         else {
           attackNum = 1;
         }
         lastBout = 4;
         f = 1.25F + useCount / 30000 * 0.3F;
         a = 0.15F * (useCount / 30000.0F);
         b = 0.1F * (useCount / 30000.0F);
         break;
       case 5:
         if (useCount > 15000)
           attackNum = 4;
         else if (useCount > 5000)
           attackNum = 3;
         else if (useCount > 1500)
           attackNum = 2;
         else {
           attackNum = 1;
         }
         lastBout = 5;
         f = 1.3F + useCount / 30000.0F * 0.3F;
         a = 0.15F * (useCount / 30000.0F);
         b = 0.1F * (useCount / 30000.0F);
       default:
         break;
       } } else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       descMp = SkillLogic.getHuaJingSkillNeedMp(att.getBaseRoletype(), 5, 
         useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 4;
         lastBout = 5;
         f = 1.8F + 0.2F * useCount / 20000.0F;
         a = 0.15F * (useCount / 20000.0F);
         b = 0.1F * (useCount / 20000.0F);
         break;
       case 2:
         attackNum = 4;
         lastBout = 5;
         f = 2.0F + 0.2F * useCount / 20000.0F;
         a = 0.15F * (useCount / 20000.0F);
         b = 0.1F * (useCount / 20000.0F);
         break;
       case 3:
         attackNum = 4;
         lastBout = 5;
         f = 2.0F + 0.2F * useCount / 20000.0F;
         a = 0.15F * (useCount / 20000.0F);
         b = 0.1F * (useCount / 20000.0F);
         break;
       }
 
     }
 
     SkillLogic.transformSkill(att, skill);
 
     if (att.getObjectType() == 0) {
       attackNum = 1;
     }
 
     ArrayList tmpA = new ArrayList();
 
     att.descreateMp(descMp);
     rec.setSkillIncrAp(f);
     rec.setSkillApMulLastBout(lastBout - 1);
     rec.setMzl_skill(a);
     rec.setWlbjl_skill(a);
     rec.setFzl_skill(a);
     rec.setZml_skill(b);
     rec.setUseSkill7(true);
 
     int[] tmp = { rec.getIndexID(), 4 };
     tmpA.add(tmp);
     if (rec.getObjectType() == 0) {
       att.setAttObject(rec.getQueueKey());
     }
     if (attackNum > 1) {
       FightBase fight = att.getFightManager();
       int[] queue = fight.getFightqueueindex();
       ArrayList fightqueues = fight.getFightqueue();
       int k = 0;
       FightAtt otherRec = null;
       for (int i = queue.length - 1; i >= 0; i--)
       {
         FightQueue fightqueue = (FightQueue)fightqueues.get(queue[i]);
         if ((fightqueue != null) && 
           (fightqueue.getType() != 0)) {
           if ((fightqueue.getType() == 1) && (
             (att.getAttObjectType() != 1) || 
             (fightqueue
             .getKey() != rec.getRoleid())))
           {
             otherRec = (FightAtt)fight.getPlayers().get(
               Integer.valueOf(fightqueue.getKey()));
             if ((otherRec != null) && 
               (otherRec.getObjectSide() == att
               .getObjectSide())) {
               otherRec.setSkillIncrAp(f);
               otherRec.setSkillApMulLastBout(lastBout - 1);
               otherRec.setMzl_skill(a);
               otherRec.setWlbjl_skill(a);
               otherRec.setFzl_skill(a);
               otherRec.setZml_skill(b);
 
               tmp = new int[] { otherRec.getIndexID(), 4 };
               tmpA.add(tmp);
 
               otherRec.setUseSkill7(true);
               k++; if (k == attackNum - 1) {
                 break;
               }
             }
           }
           else if ((fightqueue.getType() == 2) && (
             (att.getAttObjectType() != 2) || 
             (fightqueue
             .getKey() != att.getAttObject()))) {
             otherRec = (FightAtt)fight.getCorteges().get(
               Integer.valueOf(fightqueue.getKey()));
 
             if ((otherRec != null) && 
               (otherRec.getObjectSide() == att
               .getObjectSide())) {
               otherRec.setSkillIncrAp(f);
               otherRec.setSkillApMulLastBout(lastBout - 1);
               otherRec.setMzl_skill(a);
               otherRec.setWlbjl_skill(a);
               otherRec.setFzl_skill(a);
               otherRec.setZml_skill(b);
               otherRec.setUseSkill7(true);
 
               tmp = new int[] { otherRec.getIndexID(), 4 };
               tmpA.add(tmp);
 
               k++; if (k == attackNum - 1)
               {
                 break;
               }
             }
           }
         }
       }
 
     }
 
     FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill
       .getName(), "attobject强化本方成员物理战斗能力", 1);
   }
 
   public static void ws_Skill_6_ID15_Effect(UserSkill skill, FightAtt att, FightAtt rec)
   {
     att.increateSkillUseCount(skill);
     int count = 0;
     int useCount = 0;
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       count = getSkillUseMaxCount(skill, att);
       useCount = count;
     } else {
       useCount = skill.getUseCount() + att.getSkillUseCount(skill.getSkillid());
     }
     int attackNum = 0;
     int lastBout = 0;
     int f = 0;
     float a = 0.0F;
     float b = 0.0F;
     int descMp = 0;
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND) {
       descMp = SkillLogic.getSkillNeedMp(att.getBaseRoletype(), skill
         .getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         if (useCount > 1500)
           attackNum = 2;
         else {
           attackNum = 1;
         }
         lastBout = 3;
         f = 200;
         a = 0.15F * (useCount / 30000.0F);
         b = 0.1F * (useCount / 30000.0F);
         break;
       case 2:
         if (useCount > 1500)
           attackNum = 2;
         else {
           attackNum = 1;
         }
         lastBout = 3;
         f = 400;
         a = 0.15F * (useCount / 30000.0F);
         b = 0.1F * (useCount / 30000.0F);
         break;
       case 3:
         if (useCount > 5000)
           attackNum = 3;
         else if (useCount > 1500)
           attackNum = 2;
         else {
           attackNum = 1;
         }
         lastBout = 3;
         f = 600;
         a = 0.15F * (useCount / 30000.0F);
         b = 0.1F * (useCount / 30000.0F);
         break;
       case 4:
         if (useCount > 5000)
           attackNum = 3;
         else if (useCount > 1500)
           attackNum = 2;
         else {
           attackNum = 1;
         }
         lastBout = 4;
         f = 800;
         a = 0.15F * (useCount / 30000.0F);
         b = 0.1F * (useCount / 30000.0F);
         break;
       case 5:
         if (useCount > 15000)
           attackNum = 4;
         else if (useCount > 5000)
           attackNum = 3;
         else if (useCount > 1500)
           attackNum = 2;
         else {
           attackNum = 1;
         }
         lastBout = 5;
         f = 1000;
         a = 0.15F * (useCount / 30000.0F);
         b = 0.1F * (useCount / 30000.0F);
       default:
         break;
       } } else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       descMp = SkillLogic.getHuaJingSkillNeedMp(att.getBaseRoletype(), 5, 
         useCount);
       switch (skill.getGrade())
       {
       case 1:
         attackNum = 4;
         lastBout = 5;
         f = 1500;
         a = 0.05F * (useCount / 20000.0F) + 0.15F;
         b = 0.03F * (useCount / 20000.0F) + 0.12F;
         break;
       case 2:
         attackNum = 4;
         lastBout = 5;
         f = 2000;
         a = 0.05F * (useCount / 20000.0F) + 0.2F;
         b = 0.03F * (useCount / 20000.0F) + 0.15F;
         break;
       case 3:
         attackNum = 4;
         lastBout = 5;
         f = 2500;
         a = 0.05F * (useCount / 20000.0F) + 0.25F;
         b = 0.03F * (useCount / 20000.0F) + 0.18F;
         break;
       }
 
     }
 
     SkillLogic.transformSkill(att, skill);
 
     if (att.getObjectType() == 0) {
       attackNum = 1;
     }
     if (a < 0.01F) {
       a = 0.01F;
     }
     if (b < 0.01F) {
       b = 0.01F;
     }
 
     ArrayList tmpA = new ArrayList();
 
     att.descreateMp(descMp);
     rec.setKwldj_skill(a);
     rec.setDf_skill(f);
     rec.setKrl_skill(b);
     rec.setKwk_skill(b);
     rec.setKfjn_skill(b);
     rec.setKfs_skill(b);
     rec.setKyh_skill(b);
     rec.setKll_skill(b);
     rec.setKd_skill(b);
     rec.setKss_skill(a);
     rec.setGrjtskillBout(lastBout - 1);
     rec.setGrjtskillBoutCount(0);
     rec.setGrjtskill(true);
 
     int[] tmp = { rec.getIndexID(), 128 };
     tmpA.add(tmp);
     if (rec.getObjectType() == 0) {
       att.setAttObject(rec.getQueueKey());
     }
     if (attackNum > 1) {
       FightBase fight = att.getFightManager();
       int[] queue = fight.getFightqueueindex();
       ArrayList fightqueues = fight.getFightqueue();
       int k = 0;
       FightAtt otherRec = null;
       for (int i = queue.length - 1; i >= 0; i--)
       {
         FightQueue fightqueue = (FightQueue)fightqueues.get(queue[i]);
         if ((fightqueue != null) && 
           (fightqueue.getType() != 0)) {
           if ((fightqueue.getType() == 1) && (
             (att.getAttObjectType() != 1) || 
             (fightqueue
             .getKey() != att.getAttObject())))
           {
             otherRec = (FightAtt)fight.getPlayers().get(
               Integer.valueOf(fightqueue.getKey()));
             if ((otherRec != null) && 
               (otherRec.getObjectSide() == att
               .getObjectSide()) && (otherRec.isAlive())) {
               otherRec.setKwldj_skill(a);
               otherRec.setDf_skill(f);
               otherRec.setKrl_skill(b);
               otherRec.setKwk_skill(b);
               otherRec.setKfjn_skill(b);
               otherRec.setKfs_skill(b);
               otherRec.setKyh_skill(b);
               otherRec.setKll_skill(b);
               otherRec.setKd_skill(b);
               rec.setKss_skill(a);
               otherRec.setGrjtskillBout(lastBout - 1);
               otherRec.setGrjtskillBoutCount(0);
               otherRec.setGrjtskill(true);
 
               tmp = new int[] { otherRec.getIndexID(), 128 };
               tmpA.add(tmp);
 
               k++; if (k == attackNum - 1)
                 break;
             }
           }
           else if ((fightqueue.getType() == 2) && (
             (att.getAttObjectType() != 2) || 
             (fightqueue
             .getKey() != att.getAttObject()))) {
             otherRec = (FightAtt)fight.getCorteges().get(
               Integer.valueOf(fightqueue.getKey()));
 
             if ((otherRec != null) && 
               (otherRec.getObjectSide() == att
               .getObjectSide()) && (otherRec.isAlive())) {
               otherRec.setKwldj_skill(a);
               otherRec.setDf_skill(f);
               otherRec.setKrl_skill(b);
               otherRec.setKwk_skill(b);
               otherRec.setKfjn_skill(b);
               otherRec.setKfs_skill(b);
               otherRec.setKyh_skill(b);
               otherRec.setKll_skill(b);
               otherRec.setKd_skill(b);
               rec.setKss_skill(a);
               otherRec.setGrjtskillBout(lastBout - 1);
               otherRec.setGrjtskillBoutCount(0);
               otherRec.setGrjtskill(true);
 
               tmp = new int[] { otherRec.getIndexID(), 128 };
               tmpA.add(tmp);
 
               k++; if (k == attackNum - 1)
               {
                 break;
               }
             }
           }
         }
       }
     }
     FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill
       .getName(), "attobject使用固若金汤,提高" + 
       SanGuoUtil.floatToint(a * 100.0F) + "%物理抗性和" + 
       SanGuoUtil.floatToint(b * 100.0F) + "%法术抗性", 1);
   }
 
   public static void yr_Skill_1_ID3_Effect(UserSkill skill, FightAtt att, FightAtt rec)
   {
     FightAtt rec_fz = null;
     int hurt_fz = 0;
 
     att.increateSkillUseCount(skill);
     int count = 0;
     int useCount = 0;
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       count = getSkillUseMaxCount(skill, att);
       useCount = count;
     } else {
       useCount = skill.getUseCount() + att.getSkillUseCount(skill.getSkillid());
     }
     int hurtValue = 0;
     int attackNum = 0;
     int descMp = 0;
     int fzHurtHp = 0;
     int fzHurtHp2 = 0;
     int skillHurtValue = 0;
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND) {
       descMp = SkillLogic.getSkillNeedMp(att.getBaseRoletype(), skill
         .getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 2;
         hurtValue = 
           SanGuoUtil.floatToint(400.0F + 2500 * useCount / 30000.0F);
         break;
       case 2:
         attackNum = 2;
         hurtValue = 
           SanGuoUtil.floatToint(900.0F + 2500 * useCount / 30000.0F);
         break;
       case 3:
         if (useCount > 5000)
           attackNum = 3;
         else {
           attackNum = 2;
         }
         hurtValue = 
           SanGuoUtil.floatToint(1100.0F + 2500 * useCount / 30000.0F);
         break;
       case 4:
         if (useCount > 5000)
           attackNum = 3;
         else {
           attackNum = 2;
         }
         hurtValue = 
           SanGuoUtil.floatToint(2000.0F + 2500 * useCount / 30000.0F);
         break;
       case 5:
         if (useCount > 15000)
           attackNum = 4;
         else if (useCount > 5000)
           attackNum = 3;
         else {
           attackNum = 2;
         }
         hurtValue = 
           SanGuoUtil.floatToint(2500.0F + 2500 * useCount / 30000.0F);
       default:
         break;
       } } else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       descMp = SkillLogic.getHuaJingSkillNeedMp(att.getBaseRoletype(), 5, 
         useCount);
       switch (skill.getGrade())
       {
       case 1:
         attackNum = 4;
         hurtValue = 
           SanGuoUtil.floatToint(5500.0F + 2500 * useCount / 20000.0F);
         break;
       case 2:
         attackNum = 4;
         hurtValue = 
           SanGuoUtil.floatToint(8000.0F + 2500 * useCount / 20000.0F);
         break;
       case 3:
         attackNum = 4;
         hurtValue = 
           SanGuoUtil.floatToint(12500.0F + 2500 * useCount / 20000.0F);
         break;
       }
 
     }
 
     SkillLogic.transformSkill(att, skill);
 
     if (att.getObjectType() == 0) {
       attackNum = 1;
     }
 
     if ((att.getFashubaoji() > 0.0F) && (rd.nextInt(100) <= att.getFashubaoji() * 100.0F) && 
       (att.getMp() >= descMp * 2)) {
       descMp *= 2;
       hurtValue *= 2;
       att.setCaster_baoji(true);
     }
 
     att.descreateMp(descMp);
     ArrayList tmpA = new ArrayList();
 
     boolean isfsbj = isFsBjl(att);
     float hurt = 0.0F;
     hurt = FightLogic.getWoodAttack(att, rec);
     int mp_p = att.getMp_p();
     if (mp_p >= 320) {
       mp_p = 320;
     }
     hurtValue = SanGuoUtil.floatToint((mp_p / 320.0F * 0.2F + 1.0F) * hurtValue);
     if (isfsbj) {
       hurtValue = SanGuoUtil.floatToint(hurtValue * 1.5F);
     }
 
     if (hurtValue > 0) {
       String r = "";
       int realHurtValue = 0;
       int c = 0;
       int d = 0;
       float kfs = 0.0F;
       kfs = rec.getKfs();
 
       if (kfs > 0.0F)
         realHurtValue = SanGuoUtil.floatToint((1.0F - kfs) * hurtValue);
       else {
         realHurtValue = hurtValue;
       }
       if (hurt != 0.0F) {
         realHurtValue = SanGuoUtil.floatToint((hurt + 1.0F) * realHurtValue);
       }
       if ((att.isYongbing()) && (rec.isYuanshe())) {
         realHurtValue = 1;
       }
       if (realHurtValue > rec.getHp())
       {
         skillHurtValue = rec.getHp();
       }
       if (att.getUp_skill3() > 0.0F) {
         realHurtValue = SanGuoUtil.floatToint(realHurtValue * (1.0F + att.getUp_skill3()));
       }
       if (att.getMoshang() > 0.0F)
       {
         realHurtValue = SanGuoUtil.floatToint(realHurtValue * (1.0F + att.getMoshang()));
       }
 
       if (rec.getFanzhen() > 0.0F) {
         rec_fz = rec;
         hurt_fz = realHurtValue;
       }
       if (realHurtValue == 0) {
         realHurtValue = 1;
       }
       rec.descreateHp(realHurtValue, true);
 
       if (checkSkillFz(rec, realHurtValue))
       {
         if (skillHurtValue > 0)
         {
           fzHurtHp += skillHurtValue;
         }
         else
         {
           fzHurtHp += realHurtValue;
         }
       }
 
       if (!rec.isAlive()) {
         r = r + rec.getName() + "被打败";
       }
       int[] tmp = { rec.getIndexID(), 0, -realHurtValue };
       tmpA.add(tmp);
 
       ArrayList tmpB = new ArrayList();
       boolean fslj = false;
       if (att.getFslj() * 100.0F > new Random().nextInt(100)) {
         fslj = true;
         if (att.getMp() > descMp) {
           att.descreateMp(descMp);
           if (rec.isAlive()) {
             if (realHurtValue > rec.getHp())
             {
               skillHurtValue = rec.getHp();
             }
             rec.descreateHp(realHurtValue, true);
             if (checkSkillFz(rec, realHurtValue))
             {
               if (skillHurtValue > 0)
               {
                 fzHurtHp2 += skillHurtValue;
               }
               else
               {
                 fzHurtHp2 += realHurtValue;
               }
             }
             tmp = new int[] { rec.getIndexID(), 0, -realHurtValue };
             tmpB.add(tmp);
           }
         }
       }
 
       c++;
       d += realHurtValue;
       if (rec.getObjectType() == 0) {
         att.setAttObject(rec.getQueueKey());
       }
       if (attackNum > 1) {
         FightBase fight = att.getFightManager();
         int[] queue = fight.getFightqueueindex();
         ArrayList fightqueues = fight.getFightqueue();
         int k = 0;
         for (int i = queue.length - 1; i >= 0; i--) {
           skillHurtValue = 0;
           realHurtValue = 0;
           FightQueue fightqueue = (FightQueue)fightqueues.get(queue[i]);
           if ((fightqueue != null) && 
             ((fightqueue.getType() != 1) || 
             (fightqueue
             .getKey() != att.getRoleid())) && 
             ((fightqueue.getType() != 2) || 
             (fightqueue
             .getKey() != att.getRoleid())) && 
             (fightqueue.getKey() != att.getAttObject())) {
             FightAtt otherRec = null;
 
             if ((att.getFightManager().getFightMode() == 2) || 
               (att.getFightManager().getFightMode() == 3)) {
               if (fightqueue.getType() == 1)
                 otherRec = 
                   (FightAtt)fight.getPlayers()
                   .get(Integer.valueOf(fightqueue.getKey()));
               else if (fightqueue.getType() == 2) {
                 otherRec = 
                   (FightAtt)fight.getCorteges()
                   .get(Integer.valueOf(fightqueue.getKey()));
               }
               if ((otherRec != null) && 
                 (otherRec.getObjectSide() == att
                 .getObjectSide())) {
                 otherRec = null;
               }
             }
             else if (fightqueue.getType() == 0) {
               otherRec = (FightAtt)fight.getNpcs().get(
                 fightqueue.getKey());
             }
 
             if ((otherRec != null) && (otherRec.isAlive())) {
               kfs = otherRec.getKfs();
               if (kfs > 0.0F)
                 realHurtValue = 
                   SanGuoUtil.floatToint((1.0F - kfs) * hurtValue);
               else {
                 realHurtValue = hurtValue;
               }
               c++;
               hurt = FightLogic.getWoodAttack(att, otherRec);
               if (hurt != 0.0F) {
                 realHurtValue = SanGuoUtil.floatToint((hurt + 1.0F) * realHurtValue);
               }
               if (att.getUp_skill3() > 0.0F) {
                 realHurtValue = SanGuoUtil.floatToint(realHurtValue * (1.0F + att.getUp_skill3()));
               }
               if (att.getMoshang() > 0.0F)
               {
                 realHurtValue = SanGuoUtil.floatToint(realHurtValue * (1.0F + att.getMoshang()));
               }
 
               int[] tmp2 = { otherRec.getIndexID(), 
                 0, -realHurtValue };
               tmpA.add(tmp2);
 
               if ((fslj) && 
                 (otherRec.isAlive())) {
                 if (realHurtValue > rec.getHp())
                 {
                   skillHurtValue = rec.getHp();
                 }
                 if (otherRec.getFanzhen() > 0.0F) {
                   rec_fz = otherRec;
                   hurt_fz = realHurtValue;
                 }
                 otherRec.descreateHp(realHurtValue, true);
                 if (checkSkillFz(otherRec, realHurtValue))
                 {
                   if (skillHurtValue > 0)
                   {
                     fzHurtHp2 += skillHurtValue;
                   }
                   else
                   {
                     fzHurtHp2 += realHurtValue;
                   }
                 }
 
                 tmp2 = new int[] { otherRec.getIndexID(), 0, -realHurtValue };
                 tmpB.add(tmp2);
               }
 
               d += realHurtValue;
               if (realHurtValue > rec.getHp())
               {
                 skillHurtValue = rec.getHp();
               }
               if ((att.isYongbing()) && (otherRec.isYuanshe())) {
                 realHurtValue = 1;
               }
               if (otherRec.getFanzhen() > 0.0F) {
                 rec_fz = otherRec;
                 hurt_fz = realHurtValue;
               }
               if (realHurtValue == 0) {
                 realHurtValue = 1;
               }
               otherRec.descreateHp(realHurtValue, true);
               if (checkSkillFz(otherRec, realHurtValue))
               {
                 if (skillHurtValue > 0)
                 {
                   fzHurtHp += skillHurtValue;
                 }
                 else
                 {
                   fzHurtHp += realHurtValue;
                 }
               }
 
               if (!otherRec.isAlive()) {
                 if (r.length() > 0) {
                   r = r + "<br/>";
                 }
                 r = r + otherRec.getName() + "被打败";
               }
               k++; if (k == attackNum - 1)
               {
                 break;
               }
             }
           }
         }
       }
       ArrayList tmpA1 = new ArrayList();
       ArrayList tmpB1 = new ArrayList();
       if (fzHurtHp > 0)
       {
         att.descreateHp(fzHurtHp, false);
         int[] fz3 = { att.getIndexID(), -fzHurtHp };
         tmpA1.add(fz3);
       }
       if (fzHurtHp2 > 0)
       {
         att.descreateHp(fzHurtHp, false);
         int[] fz3 = { att.getIndexID(), -fzHurtHp2 };
         tmpB1.add(fz3);
       }
       if (isfsbj) {
         FightLogs.addLogs(att, rec, tmpA, 20, skill.getSkillid(), skill
           .getName() + "(暴)", "attobject" + skill.getName() + "法术暴击" + c + 
           "目标,共伤" + SanGuoUtil.floatToint(d / 1.5F) + "+" + (
           d - SanGuoUtil.floatToint(d / 1.5F)) + "血", 
           1);
         if (fzHurtHp > 0)
         {
           FightLogs.addLogs(att, rec, tmpA1, 14, skill.getSkillid(), skill.getName() + "(暴)(被反震)", "attobject" + skill.getName() + "反震" + fzHurtHp + "血", 1);
         }
 
         if (tmpB.size() > 0) {
           FightLogs.addLogs(att, rec, tmpB, 20, skill.getSkillid(), "法术连击(暴)", 
             "attobject(法术连击)" + skill.getName() + "法术暴击" + c + 
             "目标,共伤" + SanGuoUtil.floatToint(d / 1.5F) + "+" + (
             d - SanGuoUtil.floatToint(d / 1.5F)) + "血", 
             1);
           if (fzHurtHp2 > 0)
           {
             FightLogs.addLogs(att, rec, tmpB1, 14, skill.getSkillid(), "法术连击(暴)(被反震)", "attobject" + skill.getName() + "反震" + fzHurtHp + "血", 1);
           }
         }
       }
       else {
         FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill
           .getName(), "attobject" + skill.getName() + "命中" + c + 
           "目标,共伤" + d + "血", 1);
         if (fzHurtHp > 0)
         {
           FightLogs.addLogs(att, rec, tmpA1, 14, skill.getSkillid(), skill.getName() + "(被反震)", "attobject" + skill.getName() + "反震" + fzHurtHp + "血", 1);
         }
 
         if (tmpB.size() > 0) {
           FightLogs.addLogs(att, rec, tmpB, 2, skill.getSkillid(), "法术连击", 
             "attobject(法术连击)" + skill.getName() + "命中" + c + 
             "目标,共伤" + d + "血", 1);
           if (fzHurtHp2 > 0)
           {
             FightLogs.addLogs(att, rec, tmpB1, 14, skill.getSkillid(), "法术连击(被反震)", "attobject" + skill.getName() + "反震" + fzHurtHp + "血", 1);
           }
         }
       }
 
       FightLogs.addLogs(att, null, null, 30, 0, "", r, 1);
       if ((rec_fz != null) && (rec_fz.getFanzhen() > 0.0F)) {
         hurt_fz = SanGuoUtil.floatToint(rec_fz.getFanzhen() * hurt_fz);
         if (hurt_fz <= 0) {
           hurt_fz = 1;
         }
         att.descreateHp(hurt_fz, false);
         tmpA = new ArrayList();
         tmpA.add(new int[] { att.getIndexID(), -hurt_fz });
 
         FightLogs.addLogs(rec_fz, att, tmpA, 14, 0, "天赋反震", "attobject反震recobject" + hurt_fz + "血", 1);
       }
     }
   }
 
   public static void yr_Skill_3_ID8_Effect(UserSkill skill, FightAtt att, FightAtt rec)
   {
     FightAtt rec_fz = null;
     int hurt_fz = 0;
 
     att.increateSkillUseCount(skill);
     int count = 0;
     int useCount = 0;
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       count = getSkillUseMaxCount(skill, att);
       useCount = count;
     } else {
       useCount = skill.getUseCount() + att.getSkillUseCount(skill.getSkillid());
     }
     int hurtValue = 0;
     int attackNum = 0;
     int descMp = 0;
     int fzHurtHp = 0;
     int fzHurtHp2 = 0;
     int skillHurtValue = 0;
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND) {
       descMp = SkillLogic.getSkillNeedMp(att.getBaseRoletype(), skill
         .getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 2;
         hurtValue = 
           SanGuoUtil.floatToint(400.0F + 2500 * useCount / 30000.0F);
         break;
       case 2:
         attackNum = 2;
         hurtValue = 
           SanGuoUtil.floatToint(900.0F + 2500 * useCount / 30000.0F);
         break;
       case 3:
         if (useCount > 5000)
           attackNum = 3;
         else {
           attackNum = 2;
         }
         hurtValue = 
           SanGuoUtil.floatToint(1100.0F + 2500 * useCount / 30000.0F);
         break;
       case 4:
         if (useCount > 5000)
           attackNum = 3;
         else {
           attackNum = 2;
         }
         hurtValue = 
           SanGuoUtil.floatToint(2000.0F + 2500 * useCount / 30000.0F);
         break;
       case 5:
         if (useCount > 15000)
           attackNum = 4;
         else if (useCount > 5000)
           attackNum = 3;
         else {
           attackNum = 2;
         }
         hurtValue = 
           SanGuoUtil.floatToint(2500.0F + 2500 * useCount / 30000.0F);
       default:
         break;
       } } else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       descMp = SkillLogic.getHuaJingSkillNeedMp(att.getBaseRoletype(), 5, 
         useCount);
       switch (skill.getGrade())
       {
       case 1:
         attackNum = 4;
         hurtValue = 
           SanGuoUtil.floatToint(5500.0F + 2500 * useCount / 20000.0F);
         break;
       case 2:
         attackNum = 4;
         hurtValue = 
           SanGuoUtil.floatToint(8000.0F + 2500 * useCount / 20000.0F);
         break;
       case 3:
         attackNum = 4;
         hurtValue = 
           SanGuoUtil.floatToint(12000.0F + 3000 * useCount / 20000.0F);
         break;
       }
 
     }
 
     SkillLogic.transformSkill(att, skill);
 
     if (att.getObjectType() == 0) {
       attackNum = 1;
     }
 
     if ((att.getFashubaoji() > 0.0F) && (rd.nextInt(100) <= att.getFashubaoji() * 100.0F) && 
       (att.getMp() >= descMp * 2)) {
       descMp *= 2;
       hurtValue *= 2;
     }
 
     att.descreateMp(descMp);
     ArrayList tmpA = new ArrayList();
 
     boolean isfsbj = isFsBjl(att);
     int mp_p = att.getMp_p();
     if (mp_p >= 320) {
       mp_p = 320;
     }
     int mainhurt = hurtValue;
     hurtValue = SanGuoUtil.floatToint((mp_p / 320.0F * 0.2F + 1.0F) * hurtValue);
     if (isfsbj) {
       hurtValue = SanGuoUtil.floatToint(hurtValue * 1.5F);
     }
 
     if (hurtValue > 0) {
       String r = "";
       int realHurtValue = 0;
       int c = 0;
       int d = 0;
       float kyh = 0.0F;
       kyh = rec.getKyh();
 
       if (kyh > 0.0F)
         realHurtValue = SanGuoUtil.floatToint((1.0F - kyh) * hurtValue);
       else {
         realHurtValue = hurtValue;
       }
       float hurt = FightLogic.getWoodAttack(att, rec);
       if (hurt != 0.0F) {
         realHurtValue = SanGuoUtil.floatToint((hurt + 1.0F) * realHurtValue);
       }
       if ((att.isYongbing()) && (rec.isYuanshe())) {
         realHurtValue = 1;
       }
       if (realHurtValue > rec.getHp())
       {
         skillHurtValue = rec.getHp();
       }
       if (att.getUp_skill8() > 0.0F) {
         realHurtValue = SanGuoUtil.floatToint(realHurtValue * (1.0F + att.getUp_skill8()));
       }
       if (att.getMoshang() > 0.0F)
       {
         realHurtValue = SanGuoUtil.floatToint(realHurtValue * (1.0F + att.getMoshang()));
       }
 
       if (rec.getFanzhen() > 0.0F) {
         rec_fz = rec;
         hurt_fz = realHurtValue;
       }
       if (realHurtValue == 0) {
         realHurtValue = 1;
       }
       rec.descreateHp(realHurtValue, true);
       if (checkSkillFz(rec, realHurtValue))
       {
         if (skillHurtValue > 0)
         {
           fzHurtHp += skillHurtValue;
         }
         else
         {
           fzHurtHp += realHurtValue;
         }
       }
       int[] tmp = { rec.getIndexID(), 0, -realHurtValue };
       tmpA.add(tmp);
 
       ArrayList tmpB = new ArrayList();
       boolean fslj = false;
       int rnd = new Random().nextInt(100);
       if (att.getFslj() * 100.0F > rnd) {
         fslj = true;
         if (att.getMp() > descMp) {
           att.descreateMp(descMp);
           if (rec.isAlive()) {
             if (realHurtValue > rec.getHp())
             {
               skillHurtValue = rec.getHp();
             }
             rec.descreateHp(realHurtValue, true);
             if (checkSkillFz(rec, realHurtValue))
             {
               if (skillHurtValue > 0)
               {
                 fzHurtHp2 += skillHurtValue;
               }
               else
               {
                 fzHurtHp2 += realHurtValue;
               }
             }
             tmp = new int[] { rec.getIndexID(), 0, -realHurtValue };
             tmpB.add(tmp);
           }
         }
       }
 
       if (rec.getObjectType() == 0) {
         att.setAttObject(rec.getQueueKey());
       }
 
       if (!rec.isAlive()) {
         r = r + rec.getName() + "被打败";
       }
       c++;
       d += realHurtValue;
       if (attackNum > 1) {
         FightBase fight = att.getFightManager();
         int[] queue = fight.getFightqueueindex();
         ArrayList fightqueues = fight.getFightqueue();
         int k = 0;
         for (int i = queue.length - 1; i >= 0; i--) {
           skillHurtValue = 0;
           realHurtValue = 0;
           FightQueue fightqueue = (FightQueue)fightqueues.get(queue[i]);
           if ((fightqueue != null) && 
             ((fightqueue.getType() != 1) || 
             (fightqueue
             .getKey() != att.getRoleid())) && 
             ((fightqueue.getType() != 2) || 
             (fightqueue
             .getKey() != att.getRoleid())) && 
             (fightqueue.getKey() != att.getAttObject())) {
             FightAtt otherRec = null;
 
             if ((att.getFightManager().getFightMode() == 2) || 
               (att.getFightManager().getFightMode() == 3)) {
               if (fightqueue.getType() == 1)
                 otherRec = 
                   (FightAtt)fight.getPlayers()
                   .get(Integer.valueOf(fightqueue.getKey()));
               else if (fightqueue.getType() == 2) {
                 otherRec = 
                   (FightAtt)fight.getCorteges()
                   .get(Integer.valueOf(fightqueue.getKey()));
               }
               if ((otherRec != null) && 
                 (otherRec.getObjectSide() == att
                 .getObjectSide())) {
                 otherRec = null;
               }
             }
             else if (fightqueue.getType() == 0) {
               otherRec = (FightAtt)fight.getNpcs().get(
                 fightqueue.getKey());
             }
 
             if ((otherRec != null) && (otherRec.isAlive())) {
               kyh = otherRec.getKyh();
               if (kyh > 0.0F)
                 realHurtValue = 
                   SanGuoUtil.floatToint((1.0F - kyh) * hurtValue);
               else {
                 realHurtValue = hurtValue;
               }
               c++;
               hurt = FightLogic.getWoodAttack(att, otherRec);
               if (hurt != 0.0F) {
                 realHurtValue = SanGuoUtil.floatToint((hurt + 1.0F) * realHurtValue);
               }
               if (att.getUp_skill8() > 0.0F) {
                 realHurtValue = SanGuoUtil.floatToint(realHurtValue * (1.0F + att.getUp_skill8()));
               }
               if (att.getMoshang() > 0.0F)
               {
                 realHurtValue = SanGuoUtil.floatToint(realHurtValue * (1.0F + att.getMoshang()));
               }
 
               int[] tmp2 = { otherRec.getIndexID(), 
                 0, -realHurtValue };
               tmpA.add(tmp2);
 
               if ((fslj) && 
                 (otherRec.isAlive())) {
                 if (realHurtValue > rec.getHp())
                 {
                   skillHurtValue = rec.getHp();
                 }
                 if (otherRec.getFanzhen() > 0.0F) {
                   rec_fz = otherRec;
                   hurt_fz = realHurtValue;
                 }
                 otherRec.descreateHp(realHurtValue, true);
                 if (checkSkillFz(otherRec, realHurtValue))
                 {
                   if (skillHurtValue > 0)
                   {
                     fzHurtHp2 += skillHurtValue;
                   }
                   else
                   {
                     fzHurtHp2 += realHurtValue;
                   }
                 }
                 tmp2 = new int[] { otherRec.getIndexID(), 0, -realHurtValue };
                 tmpB.add(tmp2);
               }
 
               d += realHurtValue;
               if ((att.isYongbing()) && (otherRec.isYuanshe())) {
                 realHurtValue = 1;
               }
               if (realHurtValue > rec.getHp())
               {
                 skillHurtValue = rec.getHp();
               }
               if (otherRec.getFanzhen() > 0.0F) {
                 rec_fz = otherRec;
                 hurt_fz = realHurtValue;
               }
               if (realHurtValue == 0) {
                 realHurtValue = 1;
               }
               otherRec.descreateHp(realHurtValue, true);
               if (checkSkillFz(otherRec, realHurtValue))
               {
                 if (skillHurtValue > 0)
                 {
                   fzHurtHp += skillHurtValue;
                 }
                 else
                 {
                   fzHurtHp += realHurtValue;
                 }
               }
               if (!otherRec.isAlive()) {
                 if (r.length() > 0) {
                   r = r + "<br/>";
                 }
                 r = r + otherRec.getName() + "被打败";
               }
               k++; if (k == attackNum - 1)
               {
                 break;
               }
             }
           }
         }
       }
       ArrayList tmpA1 = new ArrayList();
       ArrayList tmpB1 = new ArrayList();
       if (fzHurtHp > 0)
       {
         att.descreateHp(fzHurtHp, false);
         int[] fz3 = { att.getIndexID(), -fzHurtHp };
         tmpA1.add(fz3);
       }
       if (fzHurtHp2 > 0)
       {
         att.descreateHp(fzHurtHp2, false);
         int[] fz3 = { att.getIndexID(), -fzHurtHp2 };
         tmpB1.add(fz3);
       }
       if (isfsbj) {
         FightLogs.addLogs(att, rec, tmpA, 20, skill.getSkillid(), skill
           .getName() + "(暴)", "attobject" + skill.getName() + "法术暴击" + c + 
           "目标,共伤" + SanGuoUtil.floatToint(d / 1.5F) + "+" + (
           d - SanGuoUtil.floatToint(d / 1.5F)) + "血", 
           1);
         if (fzHurtHp > 0)
         {
           FightLogs.addLogs(att, rec, tmpA1, 14, skill.getSkillid(), skill.getName() + "(爆)(被反震)", "attobject" + skill.getName() + "反震" + fzHurtHp + "血", 1);
         }
 
         if (tmpB.size() > 0) {
           FightLogs.addLogs(att, rec, tmpB, 20, skill.getSkillid(), "法术连击(暴)", 
             "attobject(法术连击)" + skill.getName() + "法术暴击" + c + 
             "目标,共伤" + SanGuoUtil.floatToint(d / 1.5F) + "+" + (
             d - SanGuoUtil.floatToint(d / 1.5F)) + "血", 
             1);
           if (fzHurtHp2 > 0)
           {
             FightLogs.addLogs(att, rec, tmpB1, 14, skill.getSkillid(), "法术连击(暴)(被反震)", "attobject" + skill.getName() + "反震" + fzHurtHp + "血", 1);
           }
         }
       } else {
         FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill
           .getName(), "attobject" + skill.getName() + "命中" + c + 
           "目标,共伤" + d + "血", 1);
 
         if (fzHurtHp > 0)
         {
           FightLogs.addLogs(att, rec, tmpA1, 14, skill.getSkillid(), skill.getName() + "(被反震)", "attobject" + skill.getName() + "反震" + fzHurtHp + "血", 1);
         }
 
         if (tmpB.size() > 0) {
           FightLogs.addLogs(att, rec, tmpB, 2, skill.getSkillid(), "法术连击", 
             "attobject(法术连击)" + skill.getName() + "命中" + c + 
             "目标,共伤" + d + "血", 1);
           if (fzHurtHp2 > 0)
           {
             FightLogs.addLogs(att, rec, tmpB1, 14, skill.getSkillid(), "法术连击(被反震)", "attobject" + skill.getName() + "反震" + fzHurtHp + "血", 1);
           }
         }
 
       }
 
       FightLogs.addLogs(att, null, null, 30, 0, "", r, 1);
     }
 
     if ((rec_fz != null) && (rec_fz.getFanzhen() > 0.0F)) {
       hurt_fz = SanGuoUtil.floatToint(rec_fz.getFanzhen() * hurt_fz);
       if (hurt_fz <= 0) {
         hurt_fz = 1;
       }
       att.descreateHp(hurt_fz, false);
       tmpA = new ArrayList();
       tmpA.add(new int[] { att.getIndexID(), -hurt_fz });
 
       FightLogs.addLogs(rec_fz, att, tmpA, 14, 0, "天赋反震", "attobject反震recobject" + hurt_fz + "血", 1);
     }
   }
 
   public static void yr_Skill_4_ID13_Effect(UserSkill skill, FightAtt att, FightAtt rec)
   {
     FightAtt rec_fz = null;
     int hurt_fz = 0;
 
     att.increateSkillUseCount(skill);
     int count = 0;
     int useCount = 0;
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       count = getSkillUseMaxCount(skill, att);
       useCount = count;
     } else {
       useCount = skill.getUseCount() + att.getSkillUseCount(skill.getSkillid());
     }
     int hurtValue = 0;
     int descMp = 0;
     int skillHurtValue = 0;
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND) {
       descMp = SkillLogic.getSkillNeedMp(att.getBaseRoletype(), skill
         .getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         hurtValue = 
           SanGuoUtil.floatToint(600.0F + 6000 * useCount / 30000.0F);
         break;
       case 2:
         hurtValue = 
           SanGuoUtil.floatToint(1600.0F + 6000 * useCount / 30000.0F);
         break;
       case 3:
         hurtValue = 
           SanGuoUtil.floatToint(2800.0F + 6000 * useCount / 30000.0F);
         break;
       case 4:
         hurtValue = 
           SanGuoUtil.floatToint(4200.0F + 6000 * useCount / 30000.0F);
         break;
       case 5:
         hurtValue = 
           SanGuoUtil.floatToint(6000.0F + 6000 * useCount / 30000.0F);
       default:
         break;
       } } else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       descMp = SkillLogic.getHuaJingSkillNeedMp(att.getBaseRoletype(), 5, 
         useCount);
       switch (skill.getGrade()) {
       case 1:
         hurtValue = 
           SanGuoUtil.floatToint(13000.0F + 5000 * useCount / 20000.0F);
         break;
       case 2:
         hurtValue = 
           SanGuoUtil.floatToint(17000.0F + 6000 * useCount / 20000.0F);
         break;
       case 3:
         hurtValue = 
           SanGuoUtil.floatToint(21000.0F + 7000 * useCount / 20000.0F);
         break;
       }
 
     }
 
     SkillLogic.transformSkill(att, skill);
 
     if ((att.getFashubaoji() > 0.0F) && (rd.nextInt(100) <= att.getFashubaoji() * 100.0F) && 
       (att.getMp() >= descMp * 2)) {
       descMp *= 2;
       hurtValue *= 2;
     }
 
     att.descreateMp(descMp);
 
     ArrayList tmpA = new ArrayList();
     ArrayList tmpA1 = new ArrayList();
     ArrayList tmpB1 = new ArrayList();
 
     if ((att.getXuanmu() > 0.0F) && (rd.nextInt(100) <= att.getXuanmu() * 100.0F)) {
       rec.setStop_one_bout_xuanmu(true);
     }
 
     boolean isfsbj = isFsBjl(att);
     int mp_p = att.getMp_p();
     if (mp_p >= 320) {
       mp_p = 320;
     }
     hurtValue = SanGuoUtil.floatToint((mp_p / 320.0F * 0.2F + 1.0F) * hurtValue);
     if (isfsbj) {
       hurtValue = SanGuoUtil.floatToint(hurtValue * 1.5F);
     }
     if (hurtValue > 0) {
       float kll = 0.0F;
       kll = rec.getKll();
       if (kll > 0.0F) {
         hurtValue = SanGuoUtil.floatToint((1.0F - kll) * hurtValue);
       }
       float hurt = FightLogic.getWoodAttack(att, rec);
       if (hurt != 0.0F) {
         hurtValue = SanGuoUtil.floatToint((hurt + 1.0F) * hurtValue);
       }
       if ((att.isYongbing()) && (rec.isYuanshe())) {
         hurtValue = 1;
       }
       if (att.getUp_skill13() > 0.0F) {
         hurtValue = SanGuoUtil.floatToint(hurtValue * (1.0F + att.getUp_skill13()));
       }
       if (att.getMoshang() > 0.0F)
       {
         hurtValue = SanGuoUtil.floatToint(hurtValue * (1.0F + att.getMoshang()));
       }
 
       if (hurtValue > rec.getHp())
       {
         skillHurtValue = rec.getHp();
       }
       if (rec.getFanzhen() > 0.0F) {
         rec_fz = rec;
         hurt_fz = hurtValue;
       }
       if (hurtValue == 0) {
         hurtValue = 1;
       }
       rec.descreateHp(hurtValue, true);
       boolean checkSkillFz = checkSkillFz(rec, hurtValue);
       if (checkSkillFz)
       {
         if (skillHurtValue > 0)
         {
           att.descreateHp(skillHurtValue, false);
           int[] fzHurtValue = { att.getIndexID(), -skillHurtValue };
           tmpA1.add(fzHurtValue);
         }
         else
         {
           att.descreateHp(hurtValue, false);
           int[] fzHurtValue = { att.getIndexID(), -hurtValue };
           tmpA1.add(fzHurtValue);
         }
       }
       int[] tmp;
       int[] tmp;
       if (rec.isStop_one_bout_xuanmu())
         tmp = new int[] { rec.getIndexID(), 512, -hurtValue };
       else {
         tmp = new int[] { rec.getIndexID(), 0, -hurtValue };
       }
       tmpA.add(tmp);
 
       ArrayList tmpB = new ArrayList();
       boolean fslj = false;
 
       if (att.getFslj() * 100.0F > new Random().nextInt(100)) {
         fslj = true;
         if (att.getMp() > descMp) {
           att.descreateMp(descMp);
           if (rec.isAlive()) {
             if (hurtValue > rec.getHp())
             {
               skillHurtValue = rec.getHp();
             }
             rec.descreateHp(hurtValue, true);
             checkSkillFz = checkSkillFz(rec, hurtValue);
             if (checkSkillFz)
             {
               if (skillHurtValue > 0)
               {
                 att.descreateHp(skillHurtValue, false);
                 int[] fzHurtValue = { att.getIndexID(), 0, -skillHurtValue };
                 tmpB1.add(fzHurtValue);
               }
               else
               {
                 att.descreateHp(hurtValue, false);
                 int[] fzHurtValue = { att.getIndexID(), 0, -hurtValue };
                 tmpB1.add(fzHurtValue);
               }
             }
 
             if (rec.isStop_one_bout_xuanmu())
               tmp = new int[] { rec.getIndexID(), 512, -hurtValue };
             else {
               tmp = new int[] { rec.getIndexID(), 0, -hurtValue };
             }
             tmpB.add(tmp);
           }
         }
       }
 
       if (isfsbj) {
         FightLogs.addLogs(att, rec, tmpA, 20, skill.getSkillid(), skill
           .getName() + "(暴)", "attobject" + skill.getName() + 
           "法术暴击recobject" + 
           SanGuoUtil.floatToint(hurtValue / 1.5F) + "+" + (
           hurtValue - SanGuoUtil.floatToint(hurtValue / 1.5F)) + 
           "血", 1);
 
         if (checkSkillFz)
         {
           if (skillHurtValue > 0)
           {
             FightLogs.addLogs(att, rec, tmpA1, 14, skill.getSkillid(), skill
               .getName() + "(爆)(被反震)", "attobject" + skill.getName() + 
               "反震recobject" + skillHurtValue + "血", 1);
           }
           else
           {
             FightLogs.addLogs(att, rec, tmpA1, 14, skill.getSkillid(), skill
               .getName() + "(暴)(被反震)", "attobject" + skill.getName() + 
               "反震recobject" + hurtValue + "血", 1);
           }
         }
         if (tmpB.size() > 0) {
           FightLogs.addLogs(att, rec, tmpB, 20, skill.getSkillid(), "法术连击(暴)", 
             "attobject(法术连击)" + skill.getName() + 
             "法术暴击recobject" + 
             SanGuoUtil.floatToint(hurtValue / 1.5F) + "+" + (
             hurtValue - SanGuoUtil.floatToint(hurtValue / 1.5F)) + 
             "血", 1);
           if (checkSkillFz)
           {
             if (skillHurtValue > 0)
             {
               FightLogs.addLogs(att, rec, tmpB1, 14, skill.getSkillid(), "法术连击(暴)(被反震)", "attobject" + skill.getName() + 
                 "反震recobject" + skillHurtValue + "血", 1);
             }
             else
             {
               FightLogs.addLogs(att, rec, tmpB1, 14, skill.getSkillid(), "法术连击(暴)(被反震)", "attobject" + skill.getName() + 
                 "反震recobject" + hurtValue + "血", 1);
             }
           }
         }
       }
       else
       {
         FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill
           .getName(), "attobject" + skill.getName() + 
           "攻击recobject" + hurtValue + "血", 1);
         if (checkSkillFz)
         {
           if (skillHurtValue > 0)
           {
             FightLogs.addLogs(att, rec, tmpA1, 14, skill.getSkillid(), skill.getName() + "(被反震)", "attobject" + skill.getName() + "反震recobject" + skillHurtValue + "血", 1);
           }
           else
           {
             FightLogs.addLogs(att, rec, tmpA1, 14, skill.getSkillid(), skill.getName() + "(被反震)", "attobject" + skill.getName() + "反震recobject" + hurtValue + "血", 1);
           }
         }
 
         if (tmpB.size() > 0) {
           FightLogs.addLogs(att, rec, tmpB, 2, skill.getSkillid(), "法术连击", 
             "attobject(法术连击)" + skill.getName() + 
             "攻击recobject" + hurtValue + "血", 1);
 
           if (checkSkillFz)
           {
             if (skillHurtValue > 0)
             {
               FightLogs.addLogs(att, rec, tmpB1, 14, skill.getSkillid(), "法术连击(被反震)", "attobject" + skill.getName() + "反震recobject" + skillHurtValue + "血", 1);
             }
             else
             {
               FightLogs.addLogs(att, rec, tmpB1, 14, skill.getSkillid(), "法术连击(被反震)", "attobject" + skill.getName() + "反震recobject" + hurtValue + "血", 1);
             }
           }
         }
       }
 
       if ((rec_fz != null) && (rec_fz.getFanzhen() > 0.0F)) {
         hurt_fz = SanGuoUtil.floatToint(rec_fz.getFanzhen() * hurt_fz);
         if (hurt_fz <= 0) {
           hurt_fz = 1;
         }
         att.descreateHp(hurt_fz, false);
         tmpA = new ArrayList();
         tmpA.add(new int[] { att.getIndexID(), -hurt_fz });
 
         FightLogs.addLogs(rec_fz, att, tmpA, 14, 0, "天赋反震", "attobject反震recobject" + hurt_fz + "血", 1);
       }
 
       if (!rec.isAlive())
         FightLogs.addLogs(att, rec, null, 30, rec.getIndexID(), "", 
           "recobject被打败", 1);
     }
   }
 
   public static void yr_Skill_6_ID17_Effect(UserSkill skill, FightAtt att, FightAtt rec)
   {
     att.increateSkillUseCount(skill);
     int count = 0;
     int useCount = 0;
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       count = getSkillUseMaxCount(skill, att);
       useCount = count;
     } else {
       useCount = skill.getUseCount() + att.getSkillUseCount(skill.getSkillid());
     }
     int maint_hurt = 0;
     int other_hurt = 0;
     int descMp = 0;
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND) {
       descMp = SkillLogic.getSkillNeedMp(att.getBaseRoletype(), skill
         .getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         maint_hurt = 
           SanGuoUtil.floatToint(600.0F + 6000 * useCount / 30000.0F);
         other_hurt = 
           SanGuoUtil.floatToint(400.0F + 2500 * useCount / 30000.0F);
         break;
       case 2:
         maint_hurt = 
           SanGuoUtil.floatToint(1600.0F + 6000 * useCount / 30000.0F);
         other_hurt = 
           SanGuoUtil.floatToint(900.0F + 2500 * useCount / 30000.0F);
         break;
       case 3:
         maint_hurt = 
           SanGuoUtil.floatToint(2800.0F + 6000 * useCount / 30000.0F);
         other_hurt = 
           SanGuoUtil.floatToint(1100.0F + 2500 * useCount / 30000.0F);
         break;
       case 4:
         maint_hurt = 
           SanGuoUtil.floatToint(4200.0F + 6000 * useCount / 30000.0F);
         other_hurt = 
           SanGuoUtil.floatToint(2000.0F + 2500 * useCount / 30000.0F);
         break;
       case 5:
         maint_hurt = 
           SanGuoUtil.floatToint(6000.0F + 6000 * useCount / 30000.0F);
         other_hurt = 
           SanGuoUtil.floatToint(2500.0F + 2500 * useCount / 30000.0F);
       default:
         break;
       } } else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       descMp = SkillLogic.getHuaJingSkillNeedMp(att.getBaseRoletype(), 5, 
         useCount);
       switch (skill.getGrade()) {
       case 1:
         maint_hurt = 
           SanGuoUtil.floatToint(13000.0F + 5000 * useCount / 20000.0F);
         other_hurt = 
           SanGuoUtil.floatToint(5500.0F + 2500 * useCount / 20000.0F);
         break;
       case 2:
         maint_hurt = 
           SanGuoUtil.floatToint(17000.0F + 6000 * useCount / 20000.0F);
         other_hurt = 
           SanGuoUtil.floatToint(7500.0F + 3000 * useCount / 20000.0F);
         break;
       case 3:
         maint_hurt = 
           SanGuoUtil.floatToint(22000.0F + 6000 * useCount / 20000.0F);
         other_hurt = 
           SanGuoUtil.floatToint(10500.0F + 3000 * useCount / 20000.0F);
         break;
       }
 
     }
 
     SkillLogic.transformSkill(att, skill);
 
     if ((att.getFashubaoji() > 0.0F) && (rd.nextInt(100) <= att.getFashubaoji() * 100.0F) && 
       (att.getMp() >= descMp * 2)) {
       descMp *= 2;
       maint_hurt *= 2;
       other_hurt *= 2;
     }
 
     att.descreateMp(descMp);
     int mp_p = att.getMp_p();
     if (mp_p >= 320) {
       mp_p = 320;
     }
     maint_hurt = SanGuoUtil.floatToint((mp_p / 320.0F * 0.2F + 1.0F) * maint_hurt);
     other_hurt = SanGuoUtil.floatToint((mp_p / 320.0F * 0.2F + 1.0F) * other_hurt);
     att.setHtmdSkillAttacker(maint_hurt, other_hurt, rec.getIndexID(), rec
       .getObjectType());
     rec.setHtmd_main_subject(true);
     att.setIskill(true);
 
     ArrayList tmpA = new ArrayList();
 
     int[] tmp = { rec.getIndexID(), 4 };
     tmpA.add(tmp);
 
     FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill
       .getName(), "attobject对recobject使用石破惊天,3回合后法术引爆", 
       1);
   }
 
   public static void yr_Skill_5_ID14_Effect(UserSkill skill, FightAtt att, FightAtt rec)
   {
     FightAtt rec_fz = null;
     int hurt_fz = 0;
 
     att.increateSkillUseCount(skill);
     int count = 0;
     int useCount = 0;
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       count = getSkillUseMaxCount(skill, att);
       useCount = count;
     } else {
       useCount = skill.getUseCount() + att.getSkillUseCount(skill.getSkillid());
     }
     int attackNum = 0;
     int lastBout = 0;
     int hurtValue = 0;
     int descMp = 0;
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND) {
       descMp = SkillLogic.getSkillNeedMp(att.getBaseRoletype(), skill
         .getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         hurtValue = 
           SanGuoUtil.floatToint(200.0F + 1250 * useCount / 30000.0F);
         attackNum = 2;
         lastBout = 2;
         break;
       case 2:
         hurtValue = 
           SanGuoUtil.floatToint(450.0F + 1250 * useCount / 30000.0F);
         attackNum = 2;
         lastBout = 2;
         break;
       case 3:
         hurtValue = 
           SanGuoUtil.floatToint(550.0F + 1250 * useCount / 30000.0F);
         attackNum = 3;
         lastBout = 3;
         break;
       case 4:
         hurtValue = 
           SanGuoUtil.floatToint(1000.0F + 1250 * useCount / 30000.0F);
         if (useCount > 5000)
           attackNum = 3;
         else {
           attackNum = 2;
         }
         lastBout = 3;
         break;
       case 5:
         hurtValue = 
           SanGuoUtil.floatToint(1250.0F + 1250 * useCount / 30000.0F);
         if (useCount > 15000)
           attackNum = 4;
         else if (useCount > 5000)
           attackNum = 3;
         else {
           attackNum = 2;
         }
         lastBout = 3;
       default:
         break;
       } } else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       descMp = SkillLogic.getHuaJingSkillNeedMp(att.getBaseRoletype(), 5, 
         useCount);
       switch (skill.getGrade()) {
       case 1:
         hurtValue = 
           SanGuoUtil.floatToint(3000.0F + 1250 * useCount / 20000.0F);
         attackNum = 4;
         lastBout = 3;
         break;
       case 2:
         hurtValue = 
           SanGuoUtil.floatToint(4500.0F + 1500 * useCount / 20000.0F);
         attackNum = 4;
         lastBout = 3;
         break;
       case 3:
         hurtValue = 
           SanGuoUtil.floatToint(6000.0F + 1500 * useCount / 20000.0F);
         attackNum = 4;
         lastBout = 3;
         break;
       }
 
     }
 
     SkillLogic.transformSkill(att, skill);
 
     if (att.getObjectType() == 0) {
       attackNum = 1;
     }
 
     if ((att.getFashubaoji() > 0.0F) && (rd.nextInt(100) <= att.getFashubaoji() * 100.0F) && 
       (att.getMp() >= descMp * 2)) {
       descMp *= 2;
       hurtValue *= 2;
     }
 
     att.descreateMp(descMp);
 
     ArrayList tmpA = new ArrayList();
 
     boolean isfsbj = isFsBjl(att);
     int mp_p = att.getMp_p();
     if (mp_p >= 320) {
       mp_p = 320;
     }
     float hurt = 0.0F;
     hurt = FightLogic.getWoodAttack(att, rec);
     hurtValue = SanGuoUtil.floatToint((mp_p / 320.0F * 0.2F + 1.0F) * hurtValue);
     if (isfsbj) {
       hurtValue = SanGuoUtil.floatToint(hurtValue * 1.5F);
     }
     int c = 0; int d = 0;
     int realHurtValue = 0;
     realHurtValue = SanGuoUtil.floatToint((1.0F - rec.getKd()) * hurtValue);
     if (hurt != 0.0F) {
       realHurtValue = SanGuoUtil.floatToint((hurt + 1.0F) * realHurtValue);
     }
     if (att.getUp_skill14() > 0.0F) {
       realHurtValue = SanGuoUtil.floatToint(realHurtValue * (1.0F + att.getUp_skill14()));
     }
     if ((att.isYongbing()) && (rec.isYuanshe())) {
       realHurtValue = 1;
     }
     if ((att.getDu_feng() > 0.0F) && (rd.nextInt(100) <= att.getDu_feng() * 100.0F)) {
       rec.smcgInit();
       rec.setSmcgLock(true);
       rec.setSmcgLockBout(2);
     }
     rec.setWgjd(realHurtValue, lastBout + 1);
     if (rec.getFanzhen() > 0.0F) {
       rec_fz = rec;
       hurt_fz = realHurtValue;
     }
     if (realHurtValue == 0) {
       realHurtValue = 1;
     }
     rec.descreateHp(realHurtValue, true);
     d += realHurtValue;
 
     int[] tmp = { rec.getIndexID(), 16, -realHurtValue };
     tmpA.add(tmp);
     if (rec.getObjectType() == 0) {
       att.setAttObject(rec.getQueueKey());
     }
     c++;
     if (attackNum > 1) {
       FightBase fight = att.getFightManager();
       int[] queue = fight.getFightqueueindex();
       ArrayList fightqueues = fight.getFightqueue();
       int k = 0;
       for (int i = queue.length - 1; i >= 0; i--)
       {
         FightQueue fightqueue = (FightQueue)fightqueues.get(queue[i]);
         if ((fightqueue != null) && 
           ((fightqueue.getType() != 1) || 
           (fightqueue
           .getKey() != att.getRoleid())) && 
           ((fightqueue.getType() != 2) || 
           (fightqueue
           .getKey() != att.getRoleid())) && 
           (fightqueue.getKey() != att.getAttObject())) {
           FightAtt otherRec = null;
 
           if ((att.getFightManager().getFightMode() == 2) || 
             (att.getFightManager().getFightMode() == 3)) {
             if (fightqueue.getType() == 1)
               otherRec = (FightAtt)fight.getPlayers().get(
                 Integer.valueOf(fightqueue.getKey()));
             else if (fightqueue.getType() == 2) {
               otherRec = (FightAtt)fight.getCorteges().get(
                 Integer.valueOf(fightqueue.getKey()));
             }
             if ((otherRec != null) && 
               (otherRec.getObjectSide() == att
               .getObjectSide())) {
               otherRec = null;
             }
           }
           else if (fightqueue.getType() == 0) {
             otherRec = (FightAtt)fight.getNpcs().get(
               fightqueue.getKey());
           }
 
           if ((otherRec != null) && (otherRec.isAlive())) {
             realHurtValue = SanGuoUtil.floatToint((1.0F - otherRec
               .getKd()) * 
               hurtValue);
             if (hurt != 0.0F) {
               realHurtValue = SanGuoUtil.floatToint((hurt + 1.0F) * realHurtValue);
             }
             if (att.getUp_skill14() > 0.0F) {
               realHurtValue = SanGuoUtil.floatToint(realHurtValue * (1.0F + att.getUp_skill14()));
             }
             if ((att.isYongbing()) && (otherRec.isYuanshe())) {
               realHurtValue = 1;
             }
             otherRec.setWgjd(realHurtValue, lastBout + 1);
             if (otherRec.getFanzhen() > 0.0F) {
               rec_fz = otherRec;
               hurt_fz = realHurtValue;
             }
             if (realHurtValue == 0) {
               realHurtValue = 1;
             }
             otherRec.descreateHp(realHurtValue, true);
             d += realHurtValue;
 
             tmp = new int[] { otherRec.getIndexID(), 16, 
               -realHurtValue };
             tmpA.add(tmp);
 
             c++;
             k++; if (k == attackNum - 1)
             {
               break;
             }
           }
         }
       }
     }
 
     if (isfsbj)
       FightLogs.addLogs(att, rec, tmpA, 20, skill.getSkillid(), skill
         .getName() + "(暴)", "attobject" + skill.getName() + "法术暴击" + c + 
         "目标,共伤" + SanGuoUtil.floatToint(d / 1.5F) + "+" + (
         d - SanGuoUtil.floatToint(d / 1.5F)) + "血", 
         1);
     else {
       FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill
         .getName(), "attobject" + skill.getName() + "命中" + c + 
         "目标,共伤" + d + "血", 1);
     }
     if ((rec_fz != null) && (rec_fz.getFanzhen() > 0.0F)) {
       hurt_fz = SanGuoUtil.floatToint(rec_fz.getFanzhen() * hurt_fz);
       if (hurt_fz <= 0) {
         hurt_fz = 1;
       }
       att.descreateHp(hurt_fz, false);
       tmpA = new ArrayList();
       tmpA.add(new int[] { att.getIndexID(), -hurt_fz });
 
       FightLogs.addLogs(rec_fz, att, tmpA, 14, 0, "天赋反震", "attobject反震recobject" + hurt_fz + "血", 1);
     }
   }
 
   public static void wr_Skill_1_ID5_Effect(UserSkill skill, FightAtt att, FightAtt rec)
   {
     att.increateSkillUseCount(skill);
     int count = 0;
     int useCount = 0;
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       count = getSkillUseMaxCount(skill, att);
       useCount = count;
     } else {
       useCount = skill.getUseCount() + att.getSkillUseCount(skill.getSkillid());
     }
     int attackNum = 0;
     int lastBout = 0;
     float sxjl = 0.0F;
     int descMp = 0;
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND) {
       descMp = SkillLogic.getSkillNeedMp(att.getBaseRoletype(), skill
         .getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 1;
         sxjl = 0.2F;
         lastBout = 3;
         break;
       case 2:
         if (useCount > 1500)
           attackNum = 2;
         else {
           attackNum = 1;
         }
         sxjl = 0.1F;
         lastBout = 4;
         break;
       case 3:
         if (useCount > 5000)
           attackNum = 3;
         else {
           attackNum = 2;
         }
         sxjl = 0.0F;
         lastBout = 4;
         break;
       case 4:
         if (useCount > 5000)
           attackNum = 3;
         else {
           attackNum = 2;
         }
         sxjl = -0.1F;
         lastBout = 5;
         break;
       case 5:
         if (useCount > 5000)
           attackNum = 3;
         else {
           attackNum = 2;
         }
         sxjl = -0.2F;
         lastBout = 5;
       default:
         break;
       } } else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       descMp = SkillLogic.getHuaJingSkillNeedMp(att.getBaseRoletype(), 5, 
         useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 3;
         lastBout = 5;
         sxjl = -0.2F;
         break;
       case 2:
         attackNum = 3;
         lastBout = 5;
         sxjl = -0.2F;
         break;
       case 3:
         attackNum = 3;
         lastBout = 5;
         sxjl = -0.2F;
         break;
       }
 
     }
 
     SkillLogic.transformSkill(att, skill);
 
     if (att.getObjectType() == 0) {
       attackNum = 1;
     }
 
     if (att.getXiankong() > 0.0F) {
       descMp *= 2;
     }
     att.descreateMp(descMp);
 
     ArrayList tmpA = new ArrayList();
 
     int c = 0;
     int[] tmp;
     if ((is_wr_Skill_1_Mz(skill, att, rec)) && (!rec.isLuan()) && (!rec.isSmcgLock())) {
       rec.setLock(true);
       if (att.getXianshang() > 0.0F)
       {
         rec.setXshurt(rec.getMaxHp() * att.getXianshang());
       }
       rec.setLockBout(lastBout - 1);
       rec.setHdwlsxjl(sxjl);
       c++;
 
       int[] tmp = { rec.getIndexID(), 2 };
       tmpA.add(tmp);
     }
     else {
       tmp = new int[] { rec.getIndexID() };
       tmpA.add(tmp);
     }
     if (rec.getObjectType() == 0) {
       att.setAttObject(rec.getQueueKey());
     }
     if (attackNum > 1) {
       FightBase fight = att.getFightManager();
       int[] queue = fight.getFightqueueindex();
       ArrayList fightqueues = fight.getFightqueue();
       int k = 0;
 
       for (int i = queue.length - 1; i >= 0; i--)
       {
         FightQueue fightqueue = (FightQueue)fightqueues.get(queue[i]);
         if ((fightqueue != null) && 
           ((fightqueue.getType() != 1) || 
           (fightqueue
           .getKey() != att.getRoleid())) && 
           ((fightqueue.getType() != 2) || 
           (fightqueue
           .getKey() != att.getRoleid())) && 
           (fightqueue.getKey() != att.getAttObject())) {
           FightAtt otherRec = null;
 
           if ((att.getFightManager().getFightMode() == 2) || 
             (att.getFightManager().getFightMode() == 3)) {
             if (fightqueue.getType() == 1)
               otherRec = (FightAtt)fight.getPlayers().get(
                 Integer.valueOf(fightqueue.getKey()));
             else if (fightqueue.getType() == 2) {
               otherRec = (FightAtt)fight.getCorteges().get(
                 Integer.valueOf(fightqueue.getKey()));
             }
             if ((otherRec != null) && 
               (otherRec.getObjectSide() == att
               .getObjectSide())) {
               otherRec = null;
             }
           }
           else if (fightqueue.getType() == 0) {
             otherRec = (FightAtt)fight.getNpcs().get(
               fightqueue.getKey());
           }
 
           if ((otherRec != null) && (otherRec.isAlive())) {
             if ((is_wr_Skill_1_Mz(skill, att, otherRec)) && (!otherRec.isLuan()) && (!otherRec.isSmcgLock())) {
               otherRec.setLock(true);
               if (att.getXianshang() > 0.0F)
               {
                 otherRec.setXshurt(otherRec.getMaxHp() * att.getXianshang());
               }
               otherRec.setLockBout(lastBout - 1);
               otherRec.setHdwlsxjl(sxjl);
               c++;
 
               tmp = new int[] { otherRec.getIndexID(), 2 };
               tmpA.add(tmp);
             } else {
               tmp = new int[] { otherRec.getIndexID() };
               tmpA.add(tmp);
             }
             k++; if (k == attackNum - 1)
             {
               break;
             }
           }
         }
       }
     }
     FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill
       .getName(), "attobject" + skill.getName() + "命中" + c + "目标", 
       1);
   }
 
   public static void wr_Skill_2_ID6_Effect(UserSkill skill, FightAtt att, FightAtt rec)
   {
     att.increateSkillUseCount(skill);
     int count = 0;
     int useCount = 0;
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       count = getSkillUseMaxCount(skill, att);
       useCount = count;
     } else {
       useCount = skill.getUseCount() + att.getSkillUseCount(skill.getSkillid());
     }
     int attackNum = 0;
     int getHp = 0;
 
     int needMp = useCount / 3;
     int descMp = 0;
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND) {
       descMp = SkillLogic.getSkillNeedMp(att.getBaseRoletype(), skill
         .getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 2;
         getHp = 
           SanGuoUtil.floatToint(100.0F + needMp * useCount / 30000.0F);
         break;
       case 2:
         attackNum = 2;
         getHp = 
           SanGuoUtil.floatToint(200.0F + needMp * useCount / 30000.0F);
         break;
       case 3:
         attackNum = 2;
         getHp = 
           SanGuoUtil.floatToint(300.0F + needMp * useCount / 30000.0F);
         break;
       case 4:
         if (useCount > 1500)
           attackNum = 3;
         else {
           attackNum = 2;
         }
         getHp = 
           SanGuoUtil.floatToint(400.0F + needMp * useCount / 30000.0F);
         break;
       case 5:
         if (useCount > 5000)
           attackNum = 3;
         else {
           attackNum = 2;
         }
         getHp = 
           SanGuoUtil.floatToint(500.0F + needMp * useCount / 30000.0F);
       default:
         break;
       } } else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       needMp = 10000;
       descMp = SkillLogic.getHuaJingSkillNeedMp(att.getBaseRoletype(), 5, 
         useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 3;
         getHp = 
           SanGuoUtil.floatToint(12000.0F + 3000.0F * useCount / 20000.0F);
         break;
       case 2:
         attackNum = 3;
         getHp = 
           SanGuoUtil.floatToint(15000.0F + 3000.0F * useCount / 20000.0F);
         break;
       case 3:
         attackNum = 3;
         getHp = SanGuoUtil.floatToint(18000.0F + 3000.0F * useCount / 20000.0F);
         break;
       }
 
     }
 
     SkillLogic.transformSkill(att, skill);
 
     if (att.getObjectType() == 0) {
       attackNum = 1;
     }
 
     att.descreateMp(descMp);
     int descMpSum = descMp;
 
     if (att.getMp() < needMp) {
       needMp = att.getMp();
       descMpSum += att.getMp();
       att.descreateMp(att.getMp());
     } else {
       att.descreateMp(needMp);
     }
 
     rec.increateHp(getHp);
 
     ArrayList tmpA = new ArrayList();
     int[] tmp = { att.getIndexID(), 0, 0, -descMpSum };
     tmpA.add(tmp);
 
     tmp = new int[] { rec.getIndexID(), 0, getHp };
     tmpA.add(tmp);
     if (rec.getObjectType() == 0) {
       att.setAttObject(rec.getQueueKey());
     }
     if (attackNum > 1) {
       FightBase fight = att.getFightManager();
       int[] queue = fight.getFightqueueindex();
       ArrayList fightqueues = fight.getFightqueue();
       int k = 0;
       FightAtt otherRec = null;
       for (int i = queue.length - 1; i >= 0; i--)
       {
         FightQueue fightqueue = (FightQueue)fightqueues.get(queue[i]);
         if ((fightqueue != null) && 
           (fightqueue.getType() != 0)) {
           if ((fightqueue.getType() == 1) && (
             (att.getAttObjectType() != 1) || 
             (fightqueue
             .getKey() != rec.getRoleid())))
           {
             otherRec = (FightAtt)fight.getPlayers().get(
               Integer.valueOf(fightqueue.getKey()));
             if ((otherRec != null) && 
               (otherRec.getObjectSide() == att
               .getObjectSide()) && (otherRec.isAlive())) {
               otherRec.increateHp(getHp);
 
               tmp = new int[] { otherRec.getIndexID(), 0, getHp };
 
               tmpA.add(tmp);
 
               k++; if (k == attackNum - 1)
                 break;
             }
           }
           else if ((fightqueue.getType() == 2) && (
             (att.getAttObjectType() != 2) || 
             (fightqueue
             .getKey() != att.getAttObject()))) {
             otherRec = (FightAtt)fight.getCorteges().get(
               Integer.valueOf(fightqueue.getKey()));
 
             if ((otherRec != null) && 
               (otherRec.getObjectSide() == att
               .getObjectSide()) && (otherRec.isAlive())) {
               otherRec.increateHp(getHp);
 
               tmp = new int[] { otherRec.getIndexID(), 
                 0, 0, getHp };
               tmpA.add(tmp);
 
               k++; if (k == attackNum - 1)
               {
                 break;
               }
             }
           }
         }
       }
     }
     FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill
       .getName(), "attobject成功救援" + attackNum + "目标,共补" + 
       attackNum * getHp + "血", 1);
   }
 
   public static void wr_Skill_4_ID11_Effect(UserSkill skill, FightAtt att, FightAtt rec)
   {
     att.increateSkillUseCount(skill);
     int count = 0;
     int useCount = 0;
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       count = getSkillUseMaxCount(skill, att);
       useCount = count;
     } else {
       useCount = skill.getUseCount() + att.getSkillUseCount(skill.getSkillid());
     }
     int attackNum = 0;
     int lastBout = 0;
     float sxjl = 0.0F;
     int descMp = 0;
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND) {
       descMp = SkillLogic.getSkillNeedMp(att.getBaseRoletype(), skill
         .getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 1;
         lastBout = 3;
         sxjl = 0.2F;
         break;
       case 2:
         attackNum = 1;
         lastBout = 3;
         sxjl = 0.1F;
         break;
       case 3:
         attackNum = 1;
         lastBout = 4;
         sxjl = 0.0F;
         break;
       case 4:
         attackNum = 1;
         lastBout = 4;
         sxjl = -0.1F;
         break;
       case 5:
         attackNum = 1;
         lastBout = 5;
         sxjl = -0.2F;
       default:
         break;
       } } else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       descMp = SkillLogic.getHuaJingSkillNeedMp(att.getBaseRoletype(), 5, 
         useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 1;
         lastBout = 5;
         sxjl = -0.2F;
         break;
       case 2:
         attackNum = 1;
         lastBout = 5;
         sxjl = -0.2F;
         break;
       case 3:
         attackNum = 1;
         lastBout = 5;
         sxjl = -0.2F;
         break;
       }
 
     }
 
     SkillLogic.transformSkill(att, skill);
 
     if (att.getObjectType() == 0) {
       attackNum = 1;
     }
 
     if (att.getXiankong() > 0.0F) {
       descMp *= 2;
     }
     att.descreateMp(descMp);
 
     ArrayList tmpA = new ArrayList();
 
     int c = 0;
     int[] tmp;
     if (is_wr_Skill_4_Mz(skill, att, rec)) {
       rec.setLuan(true);
       if (att.getXianshang() > 0.0F)
       {
         rec.setXshurt(rec.getMaxHp() * att.getXianshang());
       }
       rec.setLuanBout(lastBout - 1);
       rec.setSxjl(sxjl);
       c++;
 
       int[] tmp = { rec.getIndexID(), 8 };
       tmpA.add(tmp);
     }
     else {
       c++;
       tmp = new int[] { rec.getIndexID() };
       tmpA.add(tmp);
     }
     if (rec.getObjectType() == 0) {
       att.setAttObject(rec.getQueueKey());
     }
     if (attackNum > 1) {
       FightBase fight = att.getFightManager();
       int[] queue = fight.getFightqueueindex();
       ArrayList fightqueues = fight.getFightqueue();
       int k = 0;
       for (int i = queue.length - 1; i >= 0; i--)
       {
         FightQueue fightqueue = (FightQueue)fightqueues.get(queue[i]);
         if ((fightqueue != null) && 
           ((fightqueue.getType() != 1) || 
           (fightqueue
           .getKey() != att.getRoleid())) && 
           ((fightqueue.getType() != 2) || 
           (fightqueue
           .getKey() != att.getRoleid())) && 
           (fightqueue.getKey() != rec.getRoleid())) {
           FightAtt otherRec = null;
 
           if ((att.getFightManager().getFightMode() == 2) || 
             (att.getFightManager().getFightMode() == 3)) {
             if (fightqueue.getType() == 1)
               otherRec = (FightAtt)fight.getPlayers().get(
                 Integer.valueOf(fightqueue.getKey()));
             else if (fightqueue.getType() == 2) {
               otherRec = (FightAtt)fight.getCorteges().get(
                 Integer.valueOf(fightqueue.getKey()));
             }
             if ((otherRec != null) && 
               (otherRec.getObjectSide() == att
               .getObjectSide())) {
               otherRec = null;
             }
           }
           else if (fightqueue.getType() == 0) {
             otherRec = (FightAtt)fight.getNpcs().get(
               fightqueue.getKey());
           }
 
           if ((otherRec != null) && (otherRec.isAlive())) {
             if (is_wr_Skill_4_Mz(skill, att, otherRec)) {
               otherRec.setLuan(true);
               if (att.getXianshang() > 0.0F)
               {
                 otherRec.setXshurt(otherRec.getMaxHp() * att.getXianshang());
               }
               otherRec.setLuanBout(lastBout - 1);
               otherRec.setSxjl(sxjl);
 
               tmp = new int[] { otherRec.getIndexID(), 8 };
               tmpA.add(tmp);
 
               c++;
             } else {
               tmp = new int[] { otherRec.getIndexID() };
               tmpA.add(tmp);
               c++;
             }
             k++; if (k == attackNum - 1)
             {
               break;
             }
           }
         }
       }
     }
     FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill
       .getName(), "attobject" + skill.getName() + "命中" + c + "目标", 
       1);
   }
 
   public static void wr_Skill_5_ID12_Effect(UserSkill skill, FightAtt att, FightAtt rec)
   {
     att.increateSkillUseCount(skill);
     int count = 0;
     int useCount = 0;
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       count = getSkillUseMaxCount(skill, att);
       useCount = count;
     } else {
       useCount = skill.getUseCount() + att.getSkillUseCount(skill.getSkillid());
     }
     int attackNum = 0;
     int lastBout = 0;
     float sxjl = 0.0F;
     int descMp = 0;
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND) {
       descMp = SkillLogic.getSkillNeedMp(att.getBaseRoletype(), skill
         .getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 1;
         lastBout = 3;
         sxjl = -0.1F;
         break;
       case 2:
         attackNum = 1;
         lastBout = 3;
         sxjl = -0.2F;
         break;
       case 3:
         attackNum = 1;
         lastBout = 4;
         sxjl = -0.3F;
         break;
       case 4:
         attackNum = 1;
         lastBout = 4;
         sxjl = -0.4F;
         break;
       case 5:
         attackNum = 1;
         lastBout = 5;
         sxjl = -0.5F;
       default:
         break;
       } } else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       descMp = SkillLogic.getHuaJingSkillNeedMp(att.getBaseRoletype(), 5, 
         useCount);
       switch (skill.getGrade()) {
       case 1:
         attackNum = 1;
         lastBout = 5;
         sxjl = -0.5F;
         break;
       case 2:
         attackNum = 1;
         lastBout = 5;
         sxjl = -0.2F;
         break;
       case 3:
         attackNum = 1;
         lastBout = 5;
         sxjl = -0.2F;
         break;
       }
 
     }
 
     SkillLogic.transformSkill(att, skill);
 
     if (att.getObjectType() == 0) {
       attackNum = 1;
     }
 
     if (att.getXiankong() > 0.0F) {
       descMp *= 2;
     }
     att.descreateMp(descMp);
 
     ArrayList tmpA = new ArrayList();
 
     int c = 0;
     int[] tmp;
     if (is_wr_Skill_5_Mz(skill, att, rec)) {
       rec.setSmcgLock(true);
       rec.setSmcgLockBout(lastBout - 1);
       rec.setSmcgsxjl(sxjl);
       c++;
 
       int[] tmp = { rec.getIndexID(), 1 };
       tmpA.add(tmp);
     }
     else {
       c++;
       tmp = new int[] { rec.getIndexID() };
       tmpA.add(tmp);
     }
     if (rec.getObjectType() == 0) {
       att.setAttObject(rec.getQueueKey());
     }
     if (attackNum > 1) {
       FightBase fight = att.getFightManager();
       int[] queue = fight.getFightqueueindex();
       ArrayList fightqueues = fight.getFightqueue();
       int k = 0;
       for (int i = queue.length - 1; i >= 0; i--)
       {
         FightQueue fightqueue = (FightQueue)fightqueues.get(queue[i]);
         if ((fightqueue != null) && 
           ((fightqueue.getType() != 1) || 
           (fightqueue
           .getKey() != att.getRoleid())) && 
           ((fightqueue.getType() != 2) || 
           (fightqueue
           .getKey() != att.getRoleid())) && 
           (fightqueue.getKey() != rec.getRoleid())) {
           FightAtt otherRec = null;
 
           if ((att.getFightManager().getFightMode() == 2) || 
             (att.getFightManager().getFightMode() == 3)) {
             if (fightqueue.getType() == 1)
               otherRec = (FightAtt)fight.getPlayers().get(
                 Integer.valueOf(fightqueue.getKey()));
             else if (fightqueue.getType() == 2) {
               otherRec = (FightAtt)fight.getCorteges().get(
                 Integer.valueOf(fightqueue.getKey()));
             }
             if ((otherRec != null) && 
               (otherRec.getObjectSide() == att
               .getObjectSide())) {
               otherRec = null;
             }
           }
           else if (fightqueue.getType() == 0) {
             otherRec = (FightAtt)fight.getNpcs().get(
               fightqueue.getKey());
           }
 
           if ((otherRec != null) && (otherRec.isAlive())) {
             if (is_wr_Skill_5_Mz(skill, att, otherRec)) {
               otherRec.setSmcgLock(true);
               otherRec.setSmcgLockBout(lastBout - 1);
               otherRec.setSmcgsxjl(sxjl);
               c++;
               tmp = new int[] { otherRec.getIndexID(), 1 };
               tmpA.add(tmp);
             } else {
               c++;
               tmp = new int[] { otherRec.getIndexID(), 1 };
               tmpA.add(tmp);
             }
             k++; if (k == attackNum - 1)
             {
               break;
             }
           }
         }
       }
     }
     FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill
       .getName(), "attobject" + skill.getName() + "命中" + c + "目标", 
       1);
   }
 
   public static void wr_Skill_6_ID16_Effect(UserSkill skill, FightAtt att, FightAtt rec)
   {
     att.increateSkillUseCount(skill);
     int count = 0;
     int useCount = 0;
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       count = getSkillUseMaxCount(skill, att);
       useCount = count;
     } else {
       useCount = skill.getUseCount() + att.getSkillUseCount(skill.getSkillid());
     }
     int gl = 0;
     int descMp = 0;
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND) {
       descMp = SkillLogic.getSkillNeedMp(att.getBaseRoletype(), skill
         .getGrade(), useCount);
       switch (skill.getGrade()) {
       case 1:
         gl = SanGuoUtil.floatToint(25.0F + useCount / 30000.0F * 25.0F);
         break;
       case 2:
         gl = SanGuoUtil.floatToint(25.0F + useCount / 30000.0F * 25.0F);
         break;
       case 3:
         gl = SanGuoUtil.floatToint(25.0F + useCount / 30000.0F * 25.0F);
         break;
       case 4:
         gl = SanGuoUtil.floatToint(25.0F + useCount / 30000.0F * 25.0F);
         break;
       case 5:
         gl = SanGuoUtil.floatToint(25.0F + useCount / 30000.0F * 25.0F);
       default:
         break;
       } } else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       descMp = SkillLogic.getHuaJingSkillNeedMp(att.getBaseRoletype(), 5, 
         useCount);
       switch (skill.getGrade()) {
       case 1:
         gl = SanGuoUtil.floatToint(55.0F + useCount / 20000.0F * 5.0F);
         break;
       case 2:
         gl = SanGuoUtil.floatToint(60.0F + useCount / 20000.0F * 5.0F);
         break;
       case 3:
         gl = SanGuoUtil.floatToint(65.0F + useCount / 20000.0F * 5.0F);
         break;
       }
 
     }
 
     SkillLogic.transformSkill(att, skill);
 
     att.descreateMp(descMp);
 
     ArrayList tmpA = new ArrayList();
 
     int mp_p = att.getMp_p();
     if (mp_p >= 320) {
       mp_p = 320;
     }
     int add = SanGuoUtil.floatToint(20.0F * (mp_p / 320.0F));
     gl += add;
     if (SanGuoUtil.getRan(100) < gl)
     {
       rec.smcgInit();
       rec.lockInit();
       rec.luanInit();
 
       int[] tmp = { rec.getIndexID() };
       tmpA.add(tmp);
 
       FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill
         .getName(), "attobject使用金蝉脱壳成功解除" + rec.getName() + "中计状态", 
         1);
     }
     else {
       FightLogs.addLogs(att, rec, tmpA, 2, skill.getSkillid(), skill
         .getName(), "attobject使用金蝉脱壳计策失败未能解救目标", 1);
     }
   }
 
   private static boolean is_wr_Skill_1_Mz(UserSkill skill, FightAtt att, FightAtt rec)
   {
     int useCount = skill.getUseCount() + 
       att.getSkillUseCount(skill.getSkillid());
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       useCount = getSkillUseMaxCount(skill, att);
     }
     int mzl = 0;
     int mp_p = att.getMp_p();
     if (mp_p > 320) {
       mp_p = 320;
     }
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND)
       switch (skill.getGrade()) {
       case 1:
         mzl = SanGuoUtil.floatToint(50.0F + useCount / 30000.0F * 25.0F + att.getXiankong() - 
           rec.getKwk() * 100.0F + 20 * (mp_p / 320));
         break;
       case 2:
         mzl = SanGuoUtil.floatToint(50.0F + useCount / 30000.0F * 25.0F + att.getXiankong() - 
           rec.getKwk() * 100.0F + 20 * (mp_p / 320));
         break;
       case 3:
         mzl = SanGuoUtil.floatToint(50.0F + useCount / 30000.0F * 25.0F + att.getXiankong() - 
           rec.getKwk() * 100.0F + 20 * (mp_p / 320));
         break;
       case 4:
         mzl = SanGuoUtil.floatToint(50.0F + useCount / 30000.0F * 25.0F + att.getXiankong() - 
           rec.getKwk() * 100.0F + 20 * (mp_p / 320));
         break;
       case 5:
         mzl = SanGuoUtil.floatToint(50.0F + useCount / 30000.0F * 25.0F + att.getXiankong() - 
           rec.getKwk() * 100.0F + 20 * (mp_p / 320));
       default:
         break;
       }
     else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       switch (skill.getGrade()) {
       case 1:
         mzl = SanGuoUtil.floatToint(80.0F + 10.0F * useCount / 20000.0F + att.getXiankong() - 
           rec.getKwk() * 100.0F + 20 * (mp_p / 320));
         break;
       case 2:
         mzl = SanGuoUtil.floatToint(90.0F + 10.0F * useCount / 20000.0F + att.getXiankong() - 
           rec.getKwk() * 100.0F + 20 * (mp_p / 320));
         break;
       case 3:
         mzl = SanGuoUtil.floatToint(100.0F + 10.0F * useCount / 20000.0F + att.getXiankong() - 
           rec.getKwk() * 100.0F);
         break;
       }
 
     }
 
     if (SanGuoUtil.getRan(100) < mzl) {
       return true;
     }
     return false;
   }
 
   private static boolean is_wr_Skill_4_Mz(UserSkill skill, FightAtt att, FightAtt rec)
   {
     int useCount = skill.getUseCount() + 
       att.getSkillUseCount(skill.getSkillid());
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       useCount = getSkillUseMaxCount(skill, att);
     }
     int mzl = 0;
     int mp_p = att.getMp_p();
     if (mp_p > 320) {
       mp_p = 320;
     }
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND)
       switch (skill.getGrade()) {
       case 1:
         mzl = SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F + att.getXiankong() - 
           rec.getKrl() * 100.0F + 20 * (mp_p / 320));
         break;
       case 2:
         mzl = SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F + att.getXiankong() - 
           rec.getKrl() * 100.0F + 20 * (mp_p / 320));
         break;
       case 3:
         mzl = SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F + att.getXiankong() - 
           rec.getKrl() * 100.0F + 20 * (mp_p / 320));
         break;
       case 4:
         mzl = SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F + att.getXiankong() - 
           rec.getKrl() * 100.0F + 20 * (mp_p / 320));
         break;
       case 5:
         mzl = SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F + att.getXiankong() - 
           rec.getKrl() * 100.0F + 20 * (mp_p / 320));
       default:
         break;
       }
     else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       switch (skill.getGrade()) {
       case 1:
         mzl = SanGuoUtil.floatToint(90.0F + 10.0F * useCount / 20000.0F + att.getXiankong() - 
           rec.getKrl() * 100.0F + 20 * (mp_p / 320) * 100);
         break;
       case 2:
         mzl = SanGuoUtil.floatToint(100.0F + 10.0F * useCount / 20000.0F + att.getXiankong() - 
           rec.getKrl() * 100.0F + 20 * (mp_p / 320));
         break;
       case 3:
         mzl = SanGuoUtil.floatToint(110.0F + 20.0F * useCount / 20000.0F + att.getXiankong() - 
           rec.getKrl() * 100.0F);
         break;
       }
 
     }
 
     if (SanGuoUtil.getRan(100) < mzl) {
       return true;
     }
     return false;
   }
 
   private static boolean is_wr_Skill_5_Mz(UserSkill skill, FightAtt att, FightAtt rec)
   {
     int useCount = skill.getUseCount() + 
       att.getSkillUseCount(skill.getSkillid());
     if ((att.getObjectType() == 2) && (att.getSort() == 5)) {
       useCount = getSkillUseMaxCount(skill, att);
     }
     int mzl = 0;
     int mp_p = att.getMp_p();
     if (mp_p > 320) {
       mp_p = 320;
     }
     if (skill.getEffecttype() == EFFECTTYPE_COMMAND)
       switch (skill.getGrade()) {
       case 1:
         mzl = SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F + att.getXiankong() - 
           rec.getKfjn() * 100.0F + 20 * (mp_p / 320));
         break;
       case 2:
         mzl = SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F + att.getXiankong() - 
           rec.getKfjn() * 100.0F + 20 * (mp_p / 320));
         break;
       case 3:
         mzl = SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F + att.getXiankong() - 
           rec.getKfjn() * 100.0F + 20 * (mp_p / 320));
         break;
       case 4:
         mzl = SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F + att.getXiankong() - 
           rec.getKfjn() * 100.0F + 20 * (mp_p / 320));
         break;
       case 5:
         mzl = SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F + att.getXiankong() - 
           rec.getKfjn() * 100.0F + 20 * (mp_p / 320));
       default:
         break;
       }
     else if (skill.getEffecttype() == EFFECTTYPE_HUAJING) {
       switch (skill.getGrade()) {
       case 1:
         mzl = SanGuoUtil.floatToint(90.0F + 10.0F * useCount / 20000.0F + att.getXiankong() - 
           rec.getKfjn() * 100.0F + 20 * (mp_p / 320));
         break;
       case 2:
         mzl = SanGuoUtil.floatToint(100.0F + 10.0F * useCount / 20000.0F + att.getXiankong() - 
           rec.getKfjn() * 100.0F);
         break;
       case 3:
         mzl = SanGuoUtil.floatToint(110.0F + 10.0F * useCount / 20000.0F + att.getXiankong() - 
           rec.getKfjn() * 100.0F);
         break;
       }
 
     }
 
     if (SanGuoUtil.getRan(100) < mzl) {
       return true;
     }
     return false;
   }
 
   public static String getCurSkillEffect(int skillid, int grade, int useCount, int roletype, int mp)
   {
     return getCurSkillEffect(skillid, grade, useCount, 0, roletype, mp);
   }
 
   public static String getCurSkillEffect(int skillid, int grade, int useCount, int effecttype, int roletype, int mp)
   {
     String str = "";
     int value = 0;
     float f = 0.0F;
     switch (skillid) {
     case 1:
       int descHp = useCount / 3;
       if (effecttype == EFFECTTYPE_COMMAND)
         switch (grade) {
         case 1:
           value = SanGuoUtil.floatToint(600 + descHp);
           break;
         case 2:
           value = SanGuoUtil.floatToint(1600 + descHp);
           break;
         case 3:
           value = SanGuoUtil.floatToint(2800 + descHp);
           break;
         case 4:
           value = SanGuoUtil.floatToint(4200 + descHp);
           break;
         case 5:
           value = SanGuoUtil.floatToint(6000 + descHp);
         default:
           break;
         }
       else if (effecttype == EFFECTTYPE_HUAJING) {
         switch (grade) {
         case 1:
           value = 
             SanGuoUtil.floatToint(17000.0F + 5000 * useCount / 20000.0F);
           break;
         case 2:
           value = 
             SanGuoUtil.floatToint(22000.0F + 5000 * useCount / 20000.0F);
           break;
         case 3:
           value = 
             SanGuoUtil.floatToint(27000.0F + 5000 * useCount / 20000.0F);
         }
       }
 
       str = String.valueOf(value);
       break;
     case 3:
       if (effecttype == EFFECTTYPE_COMMAND)
         switch (grade) {
         case 1:
           value = 
             SanGuoUtil.floatToint(400.0F + 2500 * useCount / 30000.0F);
           break;
         case 2:
           value = 
             SanGuoUtil.floatToint(900.0F + 2500 * useCount / 30000.0F);
           break;
         case 3:
           value = 
             SanGuoUtil.floatToint(1100.0F + 2500 * useCount / 30000.0F);
           break;
         case 4:
           value = 
             SanGuoUtil.floatToint(2000.0F + 2500 * useCount / 30000.0F);
           break;
         case 5:
           value = 
             SanGuoUtil.floatToint(2500.0F + 2500 * useCount / 30000.0F);
         default:
           break;
         }
       else if (effecttype == EFFECTTYPE_HUAJING) {
         switch (grade)
         {
         case 1:
           value = 
             SanGuoUtil.floatToint(5500.0F + 2500 * useCount / 20000.0F);
           break;
         case 2:
           value = 
             SanGuoUtil.floatToint(8000.0F + 2500 * useCount / 20000.0F);
           break;
         case 3:
           value = SanGuoUtil.floatToint(12000.0F + 3000 * useCount / 20000.0F);
         }
       }
 
       str = String.valueOf(value);
       break;
     case 19:
       if (effecttype == EFFECTTYPE_COMMAND)
         switch (grade) {
         case 1:
           f = useCount / 30000.0F * 0.08F;
           break;
         case 2:
           f = useCount / 30000.0F * 0.08F;
           break;
         case 3:
           f = useCount / 30000.0F * 0.08F;
           break;
         case 4:
           f = useCount / 30000.0F * 0.08F;
           break;
         case 5:
           f = useCount / 30000.0F * 0.08F;
         default:
           break;
         }
       else if (effecttype == EFFECTTYPE_HUAJING) {
         switch (grade) {
         case 1:
           f = (float)(0.08D + 0.02D * useCount / 20000.0D);
           break;
         case 2:
           f = (float)(0.1D + 0.02D * useCount / 20000.0D);
           break;
         case 3:
           f = (float)(0.12D + 0.02D * useCount / 20000.0D);
         }
       }
 
       str = String.valueOf((int)(f * 100.0F)) + "%";
       break;
     case 6:
       if (effecttype == EFFECTTYPE_COMMAND)
         switch (grade) {
         case 1:
           f = SanGuoUtil.floatToint(30.0F + useCount / 30000.0F * 25.0F);
           break;
         case 2:
           f = SanGuoUtil.floatToint(30.0F + useCount / 30000.0F * 25.0F);
           break;
         case 3:
           f = SanGuoUtil.floatToint(30.0F + useCount / 30000.0F * 25.0F);
           break;
         case 4:
           f = SanGuoUtil.floatToint(30.0F + useCount / 30000.0F * 25.0F);
           break;
         case 5:
           f = SanGuoUtil.floatToint(30.0F + useCount / 30000.0F * 25.0F);
         default:
           break;
         }
       else if (effecttype == EFFECTTYPE_HUAJING) {
         switch (grade) {
         case 1:
           f = SanGuoUtil.floatToint(60.0F + useCount / 20000.0F * 5.0F);
           break;
         case 2:
           f = SanGuoUtil.floatToint(65.0F + useCount / 20000.0F * 5.0F);
           break;
         case 3:
           f = SanGuoUtil.floatToint(85.0F + useCount / 20000.0F * 5.0F);
         }
       }
 
       str = f + "%";
       break;
     case 5:
       if (effecttype == EFFECTTYPE_COMMAND)
         switch (grade) {
         case 1:
           f = 
             SanGuoUtil.floatToint(50.0F + useCount / 30000.0F * 25.0F - 0.0F);
           break;
         case 2:
           f = 
             SanGuoUtil.floatToint(50.0F + useCount / 30000.0F * 25.0F - 0.0F);
           break;
         case 3:
           f = 
             SanGuoUtil.floatToint(50.0F + useCount / 30000.0F * 25.0F - 0.0F);
           break;
         case 4:
           f = 
             SanGuoUtil.floatToint(50.0F + useCount / 30000.0F * 25.0F - 0.0F);
           break;
         case 5:
           f = 
             SanGuoUtil.floatToint(50.0F + useCount / 30000.0F * 25.0F - 0.0F);
         default:
           break;
         }
       else if (effecttype == EFFECTTYPE_HUAJING) {
         switch (grade)
         {
         case 1:
           f = 
             SanGuoUtil.floatToint(80.0F + 10.0F * useCount / 20000.0F - 0.0F);
           break;
         case 2:
           f = 
             SanGuoUtil.floatToint(90.0F + 10.0F * useCount / 20000.0F - 0.0F);
           break;
         case 3:
           f = SanGuoUtil.floatToint(100.0F + 10.0F * useCount / 20000.0F - 0.0F);
         }
       }
 
       str = f + "%";
       break;
     case 18:
       int needMp = useCount / 3;
       if (needMp > mp) {
         needMp = mp;
       }
       if (effecttype == EFFECTTYPE_COMMAND)
         switch (grade) {
         case 1:
           value = 
             SanGuoUtil.floatToint(100.0F + needMp * useCount / 30000.0F);
           break;
         case 2:
           value = 
             SanGuoUtil.floatToint(200.0F + needMp * useCount / 30000.0F);
           break;
         case 3:
           value = 
             SanGuoUtil.floatToint(300.0F + needMp * useCount / 30000.0F);
           break;
         case 4:
           value = 
             SanGuoUtil.floatToint(400.0F + needMp * useCount / 30000.0F);
           break;
         case 5:
           value = 
             SanGuoUtil.floatToint(500.0F + needMp * useCount / 30000.0F);
         default:
           break;
         }
       else if (effecttype == EFFECTTYPE_HUAJING) {
         switch (grade) {
         case 1:
           value = 
             SanGuoUtil.floatToint(12000.0F + 3000.0F * useCount / 20000.0F);
           break;
         case 2:
           value = 
             SanGuoUtil.floatToint(15000.0F + 3000.0F * useCount / 20000.0F);
           break;
         case 3:
           value = 
             SanGuoUtil.floatToint(18000.0F + 3000.0F * useCount / 20000.0F);
         }
       }
 
       str = String.valueOf(value) + "%";
       break;
     case 7:
       if (effecttype == EFFECTTYPE_COMMAND)
         switch (grade) {
         case 1:
           f = 1.0F + useCount / 30000.0F * 0.08F;
           break;
         case 2:
           f = 1.0F + useCount / 30000.0F * 0.08F;
           break;
         case 3:
           f = 1.0F + useCount / 30000.0F * 0.08F;
           break;
         case 4:
           f = 1.0F + useCount / 30000.0F * 0.08F;
           break;
         case 5:
           f = 1.0F + useCount / 30000.0F * 0.08F;
         default:
           break;
         }
       else if (effecttype == EFFECTTYPE_HUAJING) {
         switch (grade) {
         case 1:
           f = 1.08F + 0.02F * useCount / 20000.0F;
           break;
         case 2:
           f = 1.1F + 0.02F * useCount / 20000.0F;
           break;
         case 3:
           f = 1.12F + 0.2F * useCount / 20000.0F;
         }
       }
 
       str = String.valueOf((int)(f * 100.0F)) + "%";
       break;
     case 8:
       if (effecttype == EFFECTTYPE_COMMAND)
         switch (grade) {
         case 1:
           value = 
             SanGuoUtil.floatToint(400.0F + 2500 * useCount / 30000.0F);
           break;
         case 2:
           value = 
             SanGuoUtil.floatToint(900.0F + 2500 * useCount / 30000.0F);
           break;
         case 3:
           value = 
             SanGuoUtil.floatToint(1100.0F + 2500 * useCount / 30000.0F);
           break;
         case 4:
           value = 
             SanGuoUtil.floatToint(2000.0F + 2500 * useCount / 30000.0F);
           break;
         case 5:
           value = 
             SanGuoUtil.floatToint(2500.0F + 2500 * useCount / 30000.0F);
         default:
           break;
         }
       else if (effecttype == EFFECTTYPE_HUAJING) {
         switch (grade)
         {
         case 1:
           value = 
             SanGuoUtil.floatToint(5500.0F + 2500 * useCount / 20000.0F);
           break;
         case 2:
           value = 
             SanGuoUtil.floatToint(8000.0F + 2500 * useCount / 20000.0F);
           break;
         case 3:
           value = 
             SanGuoUtil.floatToint(12000.0F + 3000 * useCount / 20000.0F);
         }
       }
 
       str = String.valueOf(value);
       break;
     case 10:
       if (effecttype == EFFECTTYPE_COMMAND)
         switch (grade) {
         case 1:
           f = 0.17F + useCount / 30000.0F * 0.2F;
           break;
         case 2:
           f = 0.19F + useCount / 30000.0F * 0.2F;
           break;
         case 3:
           f = 0.21F + useCount / 30000.0F * 0.2F;
           break;
         case 4:
           f = 0.23F + useCount / 30000.0F * 0.2F;
           break;
         case 5:
           f = 0.25F + useCount / 30000.0F * 0.2F;
         default:
           break;
         }
       else if (effecttype == EFFECTTYPE_HUAJING) {
         switch (grade)
         {
         case 1:
           f = 0.47F + useCount / 20000.0F * 0.03F;
           break;
         case 2:
           f = 0.5F + useCount / 20000.0F * 0.03F;
           break;
         case 3:
           f = 0.53F + useCount / 20000.0F * 0.03F;
         }
 
       }
 
       str = String.valueOf((int)(f * 100.0F)) + "%";
       break;
     case 9:
       if (effecttype == EFFECTTYPE_COMMAND)
         switch (grade) {
         case 1:
           f = 0.11F + useCount / 30000.0F * 0.15F;
           break;
         case 2:
           f = 0.12F + useCount / 30000.0F * 0.15F;
           break;
         case 3:
           f = 0.13F + useCount / 30000.0F * 0.15F;
           break;
         case 4:
           f = 0.14F + useCount / 30000.0F * 0.15F;
           break;
         case 5:
           f = 0.15F + useCount / 30000.0F * 0.15F;
         default:
           break;
         }
       else if (effecttype == EFFECTTYPE_HUAJING) {
         switch (grade) {
         case 1:
           f = 0.31F + useCount / 20000.0F * 0.02F;
           break;
         case 2:
           f = 0.33F + useCount / 20000.0F * 0.02F;
           break;
         case 3:
           f = 0.35F + useCount / 20000.0F * 0.02F;
         }
       }
 
       str = String.valueOf((int)(f * 100.0F)) + "%";
       break;
     case 11:
       if (effecttype == EFFECTTYPE_COMMAND)
         switch (grade) {
         case 1:
           f = 
             SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F - 0.0F);
           break;
         case 2:
           f = 
             SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F - 0.0F);
           break;
         case 3:
           f = 
             SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F - 0.0F);
           break;
         case 4:
           f = 
             SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F - 0.0F);
           break;
         case 5:
           f = 
             SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F - 0.0F);
         default:
           break;
         }
       else if (effecttype == EFFECTTYPE_HUAJING) {
         switch (grade) {
         case 1:
           f = 
             SanGuoUtil.floatToint(90.0F + 10.0F * useCount / 20000.0F - 0.0F);
           break;
         case 2:
           f = 
             SanGuoUtil.floatToint(100.0F + 10.0F * useCount / 20000.0F - 0.0F);
           break;
         case 3:
           f = 
             SanGuoUtil.floatToint(110.0F + 10.0F * useCount / 20000.0F - 0.0F);
         }
       }
 
       str = f + "%";
       break;
     case 12:
       if (effecttype == EFFECTTYPE_COMMAND)
         switch (grade) {
         case 1:
           f = 
             SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F - 0.0F);
           break;
         case 2:
           f = 
             SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F - 0.0F);
           break;
         case 3:
           f = 
             SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F - 0.0F);
           break;
         case 4:
           f = 
             SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F - 0.0F);
           break;
         case 5:
           f = 
             SanGuoUtil.floatToint(60.0F + useCount / 30000.0F * 25.0F - 0.0F);
         default:
           break;
         }
       else if (effecttype == EFFECTTYPE_HUAJING) {
         switch (grade) {
         case 1:
           f = 
             SanGuoUtil.floatToint(90.0F + 10.0F * useCount / 20000.0F - 0.0F);
           break;
         case 2:
           f = 
             SanGuoUtil.floatToint(100.0F + 10.0F * useCount / 20000.0F - 0.0F);
           break;
         case 3:
           f = 
             SanGuoUtil.floatToint(110.0F + 10.0F * useCount / 20000.0F - 0.0F);
         }
       }
 
       str = f + "%";
       break;
     case 13:
       if (effecttype == EFFECTTYPE_COMMAND)
         switch (grade) {
         case 1:
           value = 
             SanGuoUtil.floatToint(600.0F + 6000 * useCount / 30000.0F);
           break;
         case 2:
           value = 
             SanGuoUtil.floatToint(1600.0F + 6000 * useCount / 30000.0F);
           break;
         case 3:
           value = 
             SanGuoUtil.floatToint(2800.0F + 6000 * useCount / 30000.0F);
           break;
         case 4:
           value = 
             SanGuoUtil.floatToint(4200.0F + 6000 * useCount / 30000.0F);
           break;
         case 5:
           value = 
             SanGuoUtil.floatToint(6000.0F + 6000 * useCount / 30000.0F);
         default:
           break;
         }
       else if (effecttype == EFFECTTYPE_HUAJING) {
         switch (grade) {
         case 1:
           value = 
             SanGuoUtil.floatToint(13000.0F + 5000 * useCount / 20000.0F);
           break;
         case 2:
           value = 
             SanGuoUtil.floatToint(17000.0F + 6000 * useCount / 20000.0F);
           break;
         case 3:
           value = 
             SanGuoUtil.floatToint(21000.0F + 7000 * useCount / 20000.0F);
         }
       }
 
       str = String.valueOf(value);
       break;
     case 14:
       if (effecttype == EFFECTTYPE_COMMAND)
         switch (grade) {
         case 1:
           value = 
             SanGuoUtil.floatToint(200.0F + 1250 * useCount / 30000.0F);
           break;
         case 2:
           value = 
             SanGuoUtil.floatToint(450.0F + 1250 * useCount / 30000.0F);
           break;
         case 3:
           value = 
             SanGuoUtil.floatToint(550.0F + 1250 * useCount / 30000.0F);
           break;
         case 4:
           value = 
             SanGuoUtil.floatToint(1000.0F + 1250 * useCount / 30000.0F);
           break;
         case 5:
           value = 
             SanGuoUtil.floatToint(1250.0F + 1250 * useCount / 30000.0F);
         default:
           break;
         }
       else if (effecttype == EFFECTTYPE_HUAJING) {
         switch (grade) {
         case 1:
           value = 
             SanGuoUtil.floatToint(3000.0F + 1500 * useCount / 20000.0F);
           break;
         case 2:
           value = 
             SanGuoUtil.floatToint(4500.0F + 1500 * useCount / 20000.0F);
           break;
         case 3:
           value = 
             SanGuoUtil.floatToint(6000.0F + 1500 * useCount / 20000.0F);
         }
       }
 
       str = String.valueOf(value);
       break;
     case 15:
       if (effecttype == EFFECTTYPE_COMMAND)
         switch (grade) {
         case 1:
           f = SanGuoUtil.floatToint(15.0F * (useCount / 30000.0F));
           break;
         case 2:
           f = SanGuoUtil.floatToint(15.0F * (useCount / 30000.0F));
           break;
         case 3:
           f = SanGuoUtil.floatToint(15.0F * (useCount / 30000.0F));
           break;
         case 4:
           f = SanGuoUtil.floatToint(15.0F * (useCount / 30000.0F));
           break;
         case 5:
           f = SanGuoUtil.floatToint(15.0F * (useCount / 30000.0F));
         default:
           break;
         }
       else if (effecttype == EFFECTTYPE_HUAJING) {
         switch (grade) {
         case 1:
           f = SanGuoUtil.floatToint(15.0F + useCount / 20000.0F * 5.0F);
           break;
         case 2:
           f = SanGuoUtil.floatToint(20.0F + useCount / 20000.0F * 5.0F);
           break;
         case 3:
           f = SanGuoUtil.floatToint(35.0F + useCount / 20000.0F * 5.0F);
         }
       }
 
       str = f + "%";
       break;
     case 16:
       if (effecttype == EFFECTTYPE_COMMAND)
         switch (grade) {
         case 1:
           f = SanGuoUtil.floatToint(25.0F + useCount / 30000.0F * 25.0F);
           break;
         case 2:
           f = SanGuoUtil.floatToint(25.0F + useCount / 30000.0F * 25.0F);
           break;
         case 3:
           f = SanGuoUtil.floatToint(25.0F + useCount / 30000.0F * 25.0F);
           break;
         case 4:
           f = SanGuoUtil.floatToint(25.0F + useCount / 30000.0F * 25.0F);
           break;
         case 5:
           f = SanGuoUtil.floatToint(25.0F + useCount / 30000.0F * 25.0F);
         default:
           break;
         }
       else if (effecttype == EFFECTTYPE_HUAJING) {
         switch (grade) {
         case 1:
           f = SanGuoUtil.floatToint(55.0F + useCount / 20000.0F * 5.0F);
           break;
         case 2:
           f = SanGuoUtil.floatToint(60.0F + useCount / 20000.0F * 5.0F);
           break;
         case 3:
           f = SanGuoUtil.floatToint(65.0F + useCount / 20000.0F * 5.0F);
         }
       }
 
       str = f + "%";
       break;
     case 17:
       if (effecttype == EFFECTTYPE_COMMAND)
         switch (grade) {
         case 1:
           value = 
             SanGuoUtil.floatToint(600.0F + 6000 * useCount / 30000.0F);
           break;
         case 2:
           value = 
             SanGuoUtil.floatToint(1600.0F + 6000 * useCount / 30000.0F);
           break;
         case 3:
           value = 
             SanGuoUtil.floatToint(2800.0F + 6000 * useCount / 30000.0F);
           break;
         case 4:
           value = 
             SanGuoUtil.floatToint(4200.0F + 6000 * useCount / 30000.0F);
           break;
         case 5:
           value = 
             SanGuoUtil.floatToint(6000.0F + 6000 * useCount / 30000.0F);
         default:
           break;
         }
       else if (effecttype == EFFECTTYPE_HUAJING) {
         switch (grade) {
         case 1:
           value = 
             SanGuoUtil.floatToint(13000.0F + 5000 * useCount / 20000.0F);
           break;
         case 2:
           value = 
             SanGuoUtil.floatToint(17000.0F + 6000 * useCount / 20000.0F);
           break;
         case 3:
           value = 
             SanGuoUtil.floatToint(21000.0F + 7000 * useCount / 20000.0F);
         }
       }
 
       str = String.valueOf(value);
     case 2:
     case 4:
     }return str;
   }
 
   private static boolean isFsBjl(FightAtt att)
   {
     boolean bj = false;
     int rand = rd.nextInt(100) + 1;
     int b = SanGuoUtil.floatToint(att.getFsbjl() * 100.0F);
     if (b > 100)
       bj = true;
     else if (rand < b) {
       bj = true;
     }
     return bj;
   }
 
   public static int getCurSkillHurtV(int skillid, int grade, int useCount, int effecttype, int recHp, int ap)
   {
     int value = 0;
     switch (skillid)
     {
     case 1:
       int descHp = useCount / 3;
       if (effecttype == EFFECTTYPE_COMMAND)
       {
         switch (grade)
         {
         case 1:
           value = SanGuoUtil.floatToint(600 + descHp + ap * 0.5F);
           break;
         case 2:
           value = SanGuoUtil.floatToint(1600 + descHp + ap * 0.5F);
           break;
         case 3:
           value = SanGuoUtil.floatToint(2800 + descHp + ap * 0.5F);
           break;
         case 4:
           value = SanGuoUtil.floatToint(4200 + descHp + ap * 0.5F);
           break;
         case 5:
           value = SanGuoUtil.floatToint(6000 + descHp + ap * 0.5F);
         default:
           break;
         }
       }
       else if (effecttype == EFFECTTYPE_HUAJING)
       {
         switch (grade)
         {
         case 1:
           value = SanGuoUtil.floatToint(18000.0F + 7000 * useCount / 20000.0F + ap * 0.5F);
           break;
         case 2:
           value = SanGuoUtil.floatToint(25000.0F + 7000 * useCount / 20000.0F + ap * 0.5F);
           break;
         case 3:
           value = SanGuoUtil.floatToint(32000.0F + 7000 * useCount / 20000.0F + ap * 0.5F);
         }
 
       }
 
       break;
     case 3:
       if (effecttype == EFFECTTYPE_COMMAND)
       {
         switch (grade)
         {
         case 1:
           value = SanGuoUtil.floatToint(400.0F + 2500 * useCount / 30000.0F);
           break;
         case 2:
           value = SanGuoUtil.floatToint(900.0F + 2500 * useCount / 30000.0F);
           break;
         case 3:
           value = SanGuoUtil.floatToint(1100.0F + 2500 * useCount / 30000.0F);
           break;
         case 4:
           value = SanGuoUtil.floatToint(2000.0F + 2500 * useCount / 30000.0F);
           break;
         case 5:
           value = SanGuoUtil.floatToint(2500.0F + 2500 * useCount / 30000.0F);
         default:
           break;
         }
       }
       else if (effecttype == EFFECTTYPE_HUAJING)
       {
         switch (grade)
         {
         case 1:
           value = SanGuoUtil.floatToint(6000.0F + 3000 * useCount / 20000.0F);
           break;
         case 2:
           value = SanGuoUtil.floatToint(9000.0F + 3000 * useCount / 20000.0F);
           break;
         case 3:
           value = SanGuoUtil.floatToint(12000.0F + 3000 * useCount / 20000.0F);
         }
       }
 
       break;
     case 5:
       break;
     case 6:
       break;
     case 7:
       break;
     case 8:
       if (effecttype == EFFECTTYPE_COMMAND)
       {
         switch (grade)
         {
         case 1:
           value = SanGuoUtil.floatToint(400.0F + 2500 * useCount / 30000.0F);
           break;
         case 2:
           value = SanGuoUtil.floatToint(900.0F + 2500 * useCount / 30000.0F);
           break;
         case 3:
           value = SanGuoUtil.floatToint(1100.0F + 2500 * useCount / 30000.0F);
           break;
         case 4:
           value = SanGuoUtil.floatToint(2000.0F + 2500 * useCount / 30000.0F);
           break;
         case 5:
           value = SanGuoUtil.floatToint(2500.0F + 2500 * useCount / 30000.0F);
         default:
           break;
         }
       }
       else if (effecttype == EFFECTTYPE_HUAJING)
       {
         switch (grade)
         {
         case 1:
           value = SanGuoUtil.floatToint(6000.0F + 3000 * useCount / 20000.0F);
           break;
         case 2:
           value = SanGuoUtil.floatToint(9000.0F + 3000 * useCount / 20000.0F);
           break;
         case 3:
           value = SanGuoUtil.floatToint(12000.0F + 3000 * useCount / 20000.0F);
         }
       }
 
       break;
     case 9:
       if (effecttype == EFFECTTYPE_COMMAND)
       {
         switch (grade)
         {
         case 1:
           value = SanGuoUtil.floatToint(recHp * (0.17F + useCount / 30000.0F * 0.2F)) + 100;
           break;
         case 2:
           value = SanGuoUtil.floatToint(recHp * (0.19F + useCount / 30000.0F * 0.2F)) + 200;
           break;
         case 3:
           value = SanGuoUtil.floatToint(recHp * (0.21F + useCount / 30000.0F * 0.2F)) + 300;
           break;
         case 4:
           value = SanGuoUtil.floatToint(recHp * (0.23F + useCount / 30000.0F * 0.2F)) + 400;
           break;
         case 5:
           value = SanGuoUtil.floatToint(recHp * (0.25F + useCount / 30000.0F * 0.2F)) + 500;
         default:
           break;
         }
       }
       else if (effecttype == EFFECTTYPE_HUAJING)
       {
         switch (grade)
         {
         case 1:
           value = SanGuoUtil.floatToint(recHp * (0.47F + 0.03F * useCount / 20000.0F)) + 600;
           break;
         case 2:
           value = SanGuoUtil.floatToint(recHp * (0.5F + 0.04F * useCount / 20000.0F)) + 600;
         }
       }
 
       break;
     case 10:
       if (effecttype == EFFECTTYPE_COMMAND)
       {
         switch (grade)
         {
         case 1:
           value = SanGuoUtil.floatToint(recHp * (0.11F + useCount / 30000.0F * 0.15F)) + 50;
           break;
         case 2:
           value = SanGuoUtil.floatToint(recHp * (0.12F + useCount / 30000.0F * 0.15F)) + 100;
           break;
         case 3:
           value = SanGuoUtil.floatToint(recHp * (0.13F + useCount / 30000.0F * 0.15F)) + 150;
           break;
         case 4:
           value = SanGuoUtil.floatToint(recHp * (0.14F + useCount / 30000.0F * 0.15F)) + 200;
           break;
         case 5:
           value = SanGuoUtil.floatToint(recHp * (0.15F + useCount / 30000.0F * 0.15F)) + 250;
         default:
           break;
         }
       }
       else if (effecttype == EFFECTTYPE_HUAJING)
       {
         switch (grade)
         {
         case 1:
           value = SanGuoUtil.floatToint(recHp * (0.31F + 0.02F * useCount / 20000.0F)) + 300;
           break;
         case 2:
           value = SanGuoUtil.floatToint(recHp * (0.33F + 0.02F * useCount / 20000.0F)) + 300;
         }
       }
 
       break;
     case 11:
       break;
     case 12:
       break;
     case 13:
       if (effecttype == EFFECTTYPE_COMMAND)
       {
         switch (grade)
         {
         case 1:
           value = SanGuoUtil.floatToint(600.0F + 6000 * useCount / 30000.0F);
           break;
         case 2:
           value = SanGuoUtil.floatToint(1600.0F + 6000 * useCount / 30000.0F);
           break;
         case 3:
           value = SanGuoUtil.floatToint(2800.0F + 6000 * useCount / 30000.0F);
           break;
         case 4:
           value = SanGuoUtil.floatToint(4200.0F + 6000 * useCount / 30000.0F);
           break;
         case 5:
           value = SanGuoUtil.floatToint(6000.0F + 6000 * useCount / 30000.0F);
         default:
           break;
         }
       }
       else if (effecttype == EFFECTTYPE_HUAJING)
       {
         switch (grade)
         {
         case 1:
           value = SanGuoUtil.floatToint(14000.0F + 6000 * useCount / 20000.0F);
           break;
         case 2:
           value = SanGuoUtil.floatToint(20000.0F + 6000 * useCount / 20000.0F);
           break;
         case 3:
           value = SanGuoUtil.floatToint(26000.0F + 6000 * useCount / 20000.0F);
         }
       }
 
       break;
     case 14:
       if (effecttype == EFFECTTYPE_COMMAND)
       {
         switch (grade)
         {
         case 1:
           value = SanGuoUtil.floatToint(200.0F + 1250 * useCount / 30000.0F);
           break;
         case 2:
           value = SanGuoUtil.floatToint(450.0F + 1250 * useCount / 30000.0F);
           break;
         case 3:
           value = SanGuoUtil.floatToint(550.0F + 1250 * useCount / 30000.0F);
           break;
         case 4:
           value = SanGuoUtil.floatToint(1000.0F + 1250 * useCount / 30000.0F);
           break;
         case 5:
           value = SanGuoUtil.floatToint(1250.0F + 1250 * useCount / 30000.0F);
         default:
           break;
         }
       }
       else if (effecttype == EFFECTTYPE_HUAJING)
       {
         switch (grade)
         {
         case 1:
           value = SanGuoUtil.floatToint(3000.0F + 1500 * useCount / 30000.0F);
           break;
         case 2:
           value = SanGuoUtil.floatToint(4500.0F + 1500 * useCount / 30000.0F);
           break;
         case 3:
           value = SanGuoUtil.floatToint(6000.0F + 1500 * useCount / 30000.0F);
         }
       }
 
       break;
     case 15:
       break;
     case 16:
       break;
     case 17:
       if (effecttype == EFFECTTYPE_COMMAND)
       {
         switch (grade)
         {
         case 1:
           value = SanGuoUtil.floatToint(600.0F + 6000 * useCount / 30000.0F);
           break;
         case 2:
           value = SanGuoUtil.floatToint(1600.0F + 6000 * useCount / 30000.0F);
           break;
         case 3:
           value = SanGuoUtil.floatToint(2800.0F + 6000 * useCount / 30000.0F);
           break;
         case 4:
           value = SanGuoUtil.floatToint(4200.0F + 6000 * useCount / 30000.0F);
           break;
         case 5:
           value = SanGuoUtil.floatToint(6000.0F + 6000 * useCount / 30000.0F);
         default:
           break;
         }
       }
       else if (effecttype == EFFECTTYPE_HUAJING)
       {
         switch (grade)
         {
         case 1:
           value = SanGuoUtil.floatToint(14000.0F + 6000 * useCount / 20000.0F);
           break;
         case 2:
           value = SanGuoUtil.floatToint(20000.0F + 6000 * useCount / 20000.0F);
           break;
         case 3:
           value = SanGuoUtil.floatToint(26000.0F + 6000 * useCount / 20000.0F);
         }
       }
 
       break;
     case 2:
     case 4:
     case 18:
     }
     return value;
   }
 
   public static int getSkillUseMaxCount(UserSkill skill, FightAtt att)
   {
     int usecount = skill.getUseCount();
     int lvl = att.getLvl();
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
 
   public static boolean checkSkillFz(FightAtt rec, int hurtHp)
   {
     if ((!rec.isSmcgLock()) && (!rec.isLock()) && (FightLogic.isFz(rec)) && (hurtHp > 0)) {
       return true;
     }
 
     return false;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.SkillEffect
 * JD-Core Version:    0.6.2
 */