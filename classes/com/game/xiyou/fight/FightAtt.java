 package com.game.xiyou.fight;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CommonAttackBleedBean;
 import com.game.xiyou.bean.HtmdSkillBean;
 import com.game.xiyou.bean.NpcSkill;
 import com.game.xiyou.bean.SkillCount;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.bean.WgjdBean;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.TransformLogic;
 import com.game.xiyou.logic.User;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class FightAtt
 {
   private static Random rnd = new Random();
   private int indexID;
   private int sceneid;
   private int aiId;
   private Hashtable<Integer, UserSkill> aiNpcSkill = new Hashtable();
 
   private int change_bout = 0;
   private int change_count = 0;
   private int can_change = 0;
   private boolean over_change = false;
   private int will_change = 0;
   private String sid;
   private UserRole att;
   private FightBase fightManager;
   private int maxHp;
   private int up_maxHp;
   private int maxMp;
   private int up_maxMp;
   private int sp;
   private int up_sp;
   private int ap;
   private int up_ap;
   private int df;
   private int up_df;
   private int hasupdate;
   private boolean yuanshe = false;
   private boolean yongbing = false;
   private boolean lingpai = false;
   private boolean playerCortege = true;
 
   private int mp_p = 0;
   private float skillMpMul;
   private float skillSpMul;
   private float skillApMul;
   private float skillHpMul;
   private float mzl;
   private float ljl;
   private float wlbjl;
   private float fjl;
   private float zml;
   private float fsbjl;
   private float fzl;
   private float dsl;
   private float ctl;
   private float kwldj;
   private float kxhp;
   private float krl;
   private float kwb;
   private float kwk;
   private float kfjn;
   private float kfs;
   private float kyh;
   private float kd;
   private float kll;
   private float kss;
   private float mzl_arming;
   private float ljl_arming;
   private float wlbjl_arming;
   private float fjl_arming;
   private float zml_arming;
   private float fsbjl_arming;
   private float fzl_arming;
   private float dsl_arming;
   private float kwldj_arming;
   private float kxhp_arming;
   private float krl_arming;
   private float kwb_arming;
   private float kwk_arming;
   private float kfjn_arming;
   private float kfs_arming;
   private float kyh_arming;
   private float kd_arming;
   private float kll_arming;
   private float kss_arming;
   private int lj_count_arming;
   private float mzl_skill;
   private float ljl_skill;
   private float wlbjl_skill;
   private float fjl_skill;
   private float zml_skill;
   private float fsbjl_skill;
   private float fzl_skill;
   private float dsl_skill;
   private float kwldj_skill;
   private float kxhp_skill;
   private float krl_skill;
   private float kwb_skill;
   private float kwk_skill;
   private float kfjn_skill;
   private float kfs_skill;
   private float kyh_skill;
   private float kd_skill;
   private float kll_skill;
   private float kss_skill;
   private int df_skill;
   private int wood = 0;
   private int sex;
   private String img_h = "";
   private String img_b = "";
   private String img_f = "";
   private boolean iskill;
   private int horse = 0;
   private int modeid;
   private int arm_id;
   private int resourceid;
   private int up_resourceid;
   private int header = 0;
   private int up_header = 0;
   private int base_npc_id = 0;
   private int uphpcount;
   private int upmpcount;
   private boolean has_change = false;
   private int honour;
   private int incMoney;
   private Hashtable skilluseCount;
   private int bout;
   private int bout2;
   private int objectSide;
   public static int WE = 0;
   public static int ENEMY = 1;
   public static final int NPC = 0;
   public static final int PLAYER = 1;
   public static final int CORTEGE = 2;
   private int objectType;
   int attType;
   int attId;
   private int attObject;
   private int attObjectType;
   public static final int COMMMON_ATT = 1;
   public static final int SKILL_ATT = 2;
   public static final int USE_GOODS = 3;
   public static final int FLEE_ATT = 4;
   public static final int DEFEND_ATT = 5;
   public static final int CATCH_NPC = 6;
   public static final int CALL_CORTEGE = 7;
   public static final int CHANGE_CORTEGE = 8;
   private int talent_lvl;
   private int talent_id = 0;
   private String talent_name;
   private float talent_effect;
   private float ignore_df;
   private float up_attack;
   private float disabled_ap;
   private float fslj;
   private float huti;
   private float transfer_hurt;
   private float bleed;
   private float suck_hp;
   private float suck_mp;
   private float up_skill8;
   private float up_skill3;
   private float relive;
   private float jinfa;
   private boolean no_caster;
   private int no_casterBout;
   private int no_casterBoutCount;
   private int choose_mode;
   private int old_choose_mode;
   private float xuanyun;
   private float xuanmu;
   private boolean stop_one_bout_xuanmu;
   private boolean stop_one_bout_xuanyun;
   private float fashubaoji;
   private boolean caster_baoji;
   private float fanzhen;
   private float attack_fengyin;
   private float up_skill14;
   private float xiankong;
   private float heji;
   private boolean caster_heji;
   private float shuangji;
   private boolean caster_shuangji;
   private float up_skill10;
   private float attack_hunluan;
   private boolean caster_attack_hunluan;
   private float moshang;
   private float xianshang;
   private float xshurt;
   private float zhiliao;
   private float lijie;
   private boolean isLiJie;
   private int ljBout;
   private int ljBoutCount;
   private int ljsp;
   private float shifa;
   private float xuanshang;
   private float up_skill9;
   private float up_skill13;
   private float up_skill1;
   private float wu_du;
   private float du_feng;
   ArrayList<CommonAttackBleedBean> attack_bleed = null;
   private FightAtt other;
   private float disabled_count = 0.0F;
   private float dis_ap = 0.0F;
   private int cortegeid;
   private int masterId;
   private String masterName;
   private int mqd;
   private boolean fight;
   private boolean flee;
   private int mulDf;
   private int firstCortegeid;
   private boolean delete;
   private int lastdesHp;
   private int npcsort;
   private boolean useSkill7;
   private int skillApMulLastBout;
   private boolean lbwb;
   private int loseExp = 0;
   private int getExp = 0;
   private boolean lock;
   private int lockBout;
   private int lockedBoutCount;
   private float hdwlsxjl;
   private boolean luan;
   private int luanBout;
   private int luanedBoutCount;
   private float sxjl;
   private boolean smcglock;
   private int smcglockBout;
   private int smcglockedBoutCount;
   private float smcgSxjl;
   private boolean grjtskill;
   private int grjtskillBout;
   private int grjtskillBoutCount;
   private boolean adccskill;
   private int adccskillBout;
   private int adccskillBoutCount;
   ArrayList<HtmdSkillBean> htmdSkill = null;
   private boolean htmd_main_subject;
   ArrayList<WgjdBean> wgjdskill = null;
 
   ArrayList<NpcSkill> npcSkillList = null;
 
   private boolean isMercenary = false;
   private UserSkill mercenary_skill = null;
 
   private int upgrade_npc_id = 0;
 
   public boolean canDelete = false;
   private boolean playerDegrade = false;
 
   public int queueKey = 0;
   private int zlId;
 
   public void dealFightEnd()
   {
     if (this.has_change) {
       this.change_bout = 4;
       this.att.setHp(Math.round(this.att.getHp() * (this.maxHp * 1.0F / this.up_maxHp)));
       this.att.setMp(Math.round(this.att.getMp() * (this.maxMp * 1.0F / this.up_maxMp)));
       setHas_change(false);
       setOver_change(true);
       this.attack_bleed = null;
     }
   }
 
   public int getZlId() {
     return this.zlId;
   }
 
   public void setZlId(int zlId) {
     this.zlId = zlId;
   }
 
   public int getQueueKey() {
     return this.queueKey;
   }
 
   public void setQueueKey(int queueKey) {
     this.queueKey = queueKey;
   }
 
   public FightAtt(UserRole att, int objectType) {
     this.att = att;
     this.objectType = objectType;
     this.bout = 0;
     this.attType = 1;
     this.fight = true;
     this.skilluseCount = new Hashtable();
   }
 
   public int getHasupdate() {
     return this.hasupdate;
   }
 
   public void setHasupdate(int hasupdate) {
     this.hasupdate = hasupdate;
   }
 
   public int getRoleid() {
     return this.att.getId();
   }
 
   public int getUpgrade_npc_id() {
     return this.att.getUpgrade_npc_id();
   }
 
   public void descreateSkillApMulLastBout() {
     if ((this.skillApMulLastBout > 0) && 
       (--this.skillApMulLastBout == 0)) {
       this.skillApMul = 0.0F;
       this.mzl_skill = 0.0F;
       this.wlbjl_skill = 0.0F;
       this.fzl_skill = 0.0F;
       this.zml_skill = 0.0F;
       this.useSkill7 = false;
       this.lbwb = false;
     }
   }
 
   public String getName()
   {
     if (this.has_change) {
       return this.att.getUp_name();
     }
     return this.att.getName();
   }
 
   public String getNomal_Name() {
     return this.att.getName();
   }
   public int getSinew() {
     return this.att.getSinew();
   }
 
   public int getToday_fight_c() {
     return this.att.getToday_fight_c();
   }
 
   public int getRoletype() {
     return this.att.getRoletype();
   }
 
   public int getBaseRoletype() {
     return this.att.getBaseRoletype();
   }
 
   public void setExp(int exp) {
     this.att.setExp(exp);
   }
 
   public int getExp() {
     return this.att.getExp();
   }
 
   public int getPkFlag() {
     return this.att.getPk_flag();
   }
 
   public int getLvl() {
     return this.att.getLvl();
   }
 
   public int getHp() {
     if (this.has_change) {
       if (this.change_bout > 3) {
         this.change_bout = 0;
         setHas_change(false);
         setOver_change(true);
         if (this.uphpcount == 1) {
           this.att.setHp(Math.round(this.att.getHp() * (this.maxHp * 1.0F / this.up_maxHp)));
           this.uphpcount += 1;
         }
       }
       else if (this.uphpcount == 0) {
         this.att.setHp(Math.round(this.att.getHp() * (this.up_maxHp * 1.0F / this.maxHp)));
         this.uphpcount += 1;
       }
     }
 
     if (this.uphpcount == 2) {
       this.uphpcount = 0;
     }
     return this.att.getHp();
   }
 
   public int getMp() {
     if (this.has_change) {
       if (this.change_bout > 3) {
         this.change_bout = 0;
         setHas_change(false);
         setOver_change(true);
         if (this.upmpcount == 1) {
           this.att.setMp(Math.round(this.att.getMp() * (this.maxMp * 1.0F / this.up_maxMp)));
           this.upmpcount += 1;
         }
       }
       else if (this.upmpcount == 0) {
         this.att.setMp(Math.round(this.att.getMp() * (this.up_maxMp * 1.0F / this.maxMp)));
         this.upmpcount += 1;
       }
     }
 
     if (this.upmpcount == 2) {
       this.upmpcount = 0;
     }
     return this.att.getMp();
   }
 
   public int getAp()
   {
     if (this.has_change) {
       if (this.disabled_count > 0.0F) {
         this.disabled_count -= 1.0F;
         if (this.disabled_count == 0.0F) {
           this.dis_ap = 0.0F;
         }
         return SanGuoUtil.floatToint(this.up_ap * (1.0F - this.disabled_ap));
       }
       return this.up_ap;
     }
     if (this.disabled_count > 0.0F) {
       this.disabled_count -= 1.0F;
       if (this.disabled_count == 0.0F) {
         this.dis_ap = 0.0F;
       }
       return SanGuoUtil.floatToint(this.ap * (1.0F - this.disabled_ap));
     }
     return this.ap;
   }
 
   public void setDefaultAttackType(int type)
   {
     this.att.setDefault_attack_type(type);
   }
 
   public int getDefaultAttackType() {
     return this.att.getDefault_attack_type();
   }
 
   public int getSpouse() {
     return this.att.getSpouse();
   }
 
   public boolean isBoy() {
     return this.att.isBoy();
   }
 
   public int getSp() {
     int newSp = 0;
     if (this.has_change) {
       newSp = this.up_sp;
       if (this.skillSpMul > 0.0F) {
         newSp = Math.round(this.up_sp * this.skillSpMul);
       }
       if (this.ljsp > 0) {
         newSp -= this.ljsp;
       }
       return newSp;
     }
     newSp = this.sp;
     if (this.skillSpMul > 0.0F) {
       newSp = Math.round(this.sp * this.skillSpMul);
     }
     if (this.ljsp > 0)
     {
       newSp -= this.ljsp;
     }
     return newSp;
   }
 
   public int getDf()
   {
     if (this.has_change) {
       if (this.mulDf > 0) {
         return this.mulDf * this.up_df + this.df_skill;
       }
       return this.up_df + this.df_skill;
     }
 
     if (this.mulDf > 0) {
       return this.mulDf * this.df + this.df_skill;
     }
     return this.df + this.df_skill;
   }
 
   public int getHonour()
   {
     return this.honour;
   }
 
   public void setHonour(int honour) {
     this.honour = honour;
   }
 
   public void descreateMp(int descreateV) {
     this.att.setMp(this.att.getMp() - descreateV);
     if (this.att.getMp() < 0)
       this.att.setMp(0);
   }
 
   public void descreateHp(int descreateV, boolean direct)
   {
     if (isLock()) {
       setLock(false);
       setLockBout(0);
       setXshurt(0.0F);
     }
 
     int desmp = 0;
     int deshp = descreateV;
     if ((getHuti() > 0.0F) && (direct) && (deshp > 1)) {
       desmp = SanGuoUtil.floatToint(deshp * this.huti);
       if (desmp > getMp()) {
         deshp -= getMp();
         desmp = getMp();
       } else {
         deshp -= desmp;
       }
     }
     if ((getTransfer_hurt() > 0.0F) && (direct) && (deshp > 1)) {
       Hashtable players = getFightManager().getPlayers();
       ArrayList<FightAtt> npcs = getFightManager().getNpcs();
       Hashtable corteges = getFightManager().getCorteges();
       ArrayList list = new ArrayList();
       FightAtt rec = null;
       for (Enumeration e = players.elements(); e.hasMoreElements(); ) {
         FightAtt player = null;
         player = (FightAtt)e.nextElement();
         if ((player.getRoleid() != getRoleid()) && (player.isAlive()))
           list.add(player);
       }
       FightAtt cortege;
       for (Enumeration e = corteges.elements(); e.hasMoreElements(); ) {
         cortege = null;
         cortege = (FightAtt)e.nextElement();
         if ((cortege.getRoleid() != getRoleid()) && (cortege.isAlive())) {
           list.add(cortege);
         }
       }
       if (npcs != null) {
         for (FightAtt npc : npcs) {
           if ((npc.getIndexID() != getIndexID()) && (npc.isAlive())) {
             list.add(npc);
           }
         }
       }
       int id = rnd.nextInt(list.size());
       rec = (FightAtt)list.get(id);
       int otherdeshp = 0;
       otherdeshp = SanGuoUtil.floatToint(descreateV * this.transfer_hurt);
       deshp = descreateV - otherdeshp;
       rec.descreateHp(otherdeshp, false);
       if (getOther() == null) {
         setOther(rec);
       }
       if (descreateV == otherdeshp) {
         deshp = 1;
       }
     }
     this.att.setHp(this.att.getHp() - deshp);
     if (desmp != 0) {
       descreateMp(desmp);
     }
     this.lastdesHp += -deshp;
     if (this.att.getHp() < 0)
       this.att.setHp(0);
   }
 
   public int[] getHutides(int descreateV)
   {
     int[] aa = new int[2];
     int desmp = 0;
     int deshp = descreateV;
     if (getHuti() > 0.0F) {
       desmp = SanGuoUtil.floatToint(deshp * this.huti);
       if (desmp > this.att.getMp()) {
         deshp -= this.att.getMp();
         desmp = this.att.getMp();
         deshp -= desmp;
       } else {
         deshp -= desmp;
       }
     }
     aa[0] = deshp;
     aa[1] = desmp;
     return aa;
   }
 
   public void setHpFull() {
     this.att.setHp(this.maxHp);
   }
 
   public void setMpFull() {
     this.att.setMp(this.maxMp);
   }
 
   public void increateMp(int increateV) {
     this.att.setMp(this.att.getMp() + increateV);
     if (this.has_change) {
       if (this.att.getMp() > this.up_maxMp)
       {
         this.att.setMp(this.up_maxMp);
       }
     }
     else if (this.att.getMp() > this.maxMp)
     {
       this.att.setMp(this.maxMp);
     }
   }
 
   public void increateOnePkFlag()
   {
     this.att.setPk_flag(this.att.getPk_flag() + 1);
     if (this.att.getPk_flag() > 5)
       this.att.setPk_flag(5);
   }
 
   public void descreateOnePkFlag()
   {
     this.att.setPk_flag(this.att.getPk_flag() - 1);
     if (this.att.getPk_flag() < -5)
       this.att.setPk_flag(-5);
   }
 
   public void increateHp(int increateV)
   {
     this.att.setHp(this.att.getHp() + increateV);
     this.lastdesHp += increateV;
     if (this.has_change) {
       if (this.att.getHp() > this.up_maxHp)
       {
         this.att.setHp(this.up_maxHp);
       }
     }
     else if (this.att.getHp() > this.maxHp)
     {
       this.att.setHp(this.maxHp);
     }
   }
 
   public void setHp(int v)
   {
     this.att.setHp(v);
   }
 
   public void setHpZero() {
     setHp(0);
   }
 
   public void increateExp(int increateExp)
   {
     if ((SanGuoUtil.TRANSFORM_TQ) && (this.att.getLvl() >= User.getPlayerLvlLimit(this.att.getId(), this.att.getRoletype())))
     {
       TransformLogic.addTransformTQExp(this.att.getId(), this.att.getRoletype(), increateExp);
     }
     else if (((getLvl() < SanGuoUtil.ROLE_LVL_LIMIT) && (getLvl() < SanGuoUtil.ROLE_SET_LVL_LIMIT)) || (this.att.getRoletype() > 10))
     {
       this.att.setExp(this.att.getExp() + increateExp);
     }
   }
 
   public void increateCortegeExp(int increateExp) { if (getLvl() < User.getFJLvlLimit(this.att.getRoletype()))
       this.att.setExp(this.att.getExp() + increateExp);
   }
 
   public void descreateExp(int descreateV)
   {
     this.loseExp += descreateV;
     this.att.setExp(this.att.getExp() - descreateV);
     if (this.att.getExp() < 0)
       this.att.setExp(0);
   }
 
   public int getLoseExp()
   {
     return this.loseExp;
   }
 
   public int getAttType() {
     return this.attType;
   }
 
   public int getAttId() {
     return this.attId;
   }
 
   public void setMaxHp(int maxHp) {
     this.maxHp = maxHp;
   }
 
   public void setAp(int ap) {
     this.ap = ap;
   }
 
   public void setMaxMp(int maxMp) {
     this.maxMp = maxMp;
   }
 
   public void setSp(int sp) {
     this.sp = sp;
   }
 
   public void setDF(int df) {
     this.df = df;
   }
 
   public void setFlee(boolean flee) {
     this.flee = flee;
   }
 
   public void setSkillIncrAp(float skillApMul) {
     this.skillApMul = skillApMul;
   }
 
   public void setSkillIncrHp(float skillHpMul) {
     this.skillHpMul = skillHpMul;
   }
 
   public void setSkillIncrMp(float skillMpMul) {
     this.skillMpMul = skillMpMul;
   }
 
   public void setSkillIncrSp(float skillSpMul) {
     this.skillSpMul = skillSpMul;
   }
 
   public void setZml_skill(float zml_skill) {
     this.zml_skill = zml_skill;
   }
 
   public void setZml(float zml) {
     this.zml = zml;
   }
 
   public void setWlbjl_skill(float wlbjl_skill) {
     this.wlbjl_skill = wlbjl_skill;
   }
 
   public void incWlbjl_arming(float wlbjl_arming) {
     this.wlbjl_arming += wlbjl_arming;
   }
 
   public void setWlbjl(float wlbjl) {
     this.wlbjl = wlbjl;
   }
 
   public void setMzl_skill(float mzl_skill) {
     this.mzl_skill = mzl_skill;
   }
 
   public void incMzl_arming(float mzl_arming) {
     this.mzl_arming += mzl_arming;
   }
 
   public void incWood(int wood) {
     this.wood = wood;
   }
 
   public void setMzl(float mzl) {
     this.mzl = mzl;
   }
 
   public void setLjl_skill(float ljl_skill) {
     this.ljl_skill = ljl_skill;
   }
 
   public void incLjl_arming(float ljl_arming) {
     this.ljl_arming += ljl_arming;
   }
 
   public void setLjl(float ljl) {
     this.ljl = ljl;
   }
 
   public void setKyh_skill(float kyh_skill) {
     this.kyh_skill = kyh_skill;
   }
 
   public void incKyh_arming(float kyh_arming) {
     this.kyh_arming += kyh_arming;
   }
 
   public void setKyh(float kyh) {
     this.kyh = kyh;
   }
 
   public void setKxhp_skill(float kxhp_skill) {
     this.kxhp_skill = kxhp_skill;
   }
 
   public void incKxhp_arming(float kxhp_arming) {
     this.kxhp_arming += kxhp_arming;
   }
 
   public void setKxhp(float kxhp) {
     this.kxhp = kxhp;
   }
 
   public void setKwldj_skill(float kwldj_skill) {
     this.kwldj_skill = kwldj_skill;
   }
 
   public void incKwldj_arming(float kwldj_arming) {
     this.kwldj_arming += kwldj_arming;
   }
 
   public void setKwldj(float kwldj) {
     this.kwldj = kwldj;
   }
 
   public void setKwk_skill(float kwk_skill) {
     this.kwk_skill = kwk_skill;
   }
 
   public void incKwk_arming(float kwk_arming) {
     this.kwk_arming += kwk_arming;
   }
 
   public void setKwk(float kwk) {
     this.kwk = kwk;
   }
 
   public void setKwb_skill(float kwb_skill) {
     this.kwb_skill = kwb_skill;
   }
 
   public void incKwb_arming(float kwb_arming) {
     this.kwb_arming += kwb_arming;
   }
 
   public void setKwb(float kwb) {
     this.kwb = kwb;
   }
 
   public void setKrl_skill(float krl_skill) {
     this.krl_skill = krl_skill;
   }
 
   public void incKrl_arming(float krl_arming) {
     this.krl_arming += krl_arming;
   }
 
   public void setKrl(float krl) {
     this.krl = krl;
   }
 
   public void setKfs_skill(float kfs_skill) {
     this.kfs_skill = kfs_skill;
   }
 
   public void incKfs_arming(float kfs_arming) {
     this.kfs_arming += kfs_arming;
   }
 
   public void setKfs(float kfs) {
     this.kfs = kfs;
   }
 
   public void setKfjn_skill(float kfjn_skill) {
     this.kfjn_skill = kfjn_skill;
   }
 
   public void incKfjn_arming(float kfjn_arming) {
     this.kfjn_arming += kfjn_arming;
   }
 
   public void setKfjn(float kfjn) {
     this.kfjn = kfjn;
   }
 
   public void setKd_skill(float kd_skill) {
     this.kd_skill = kd_skill;
   }
 
   public void incKd_arming(float kd_arming) {
     this.kd_arming += kd_arming;
   }
 
   public void incKll_arming(float kll_arming) {
     this.kll_arming += kll_arming;
   }
 
   public void incKss_arming(float kss_arming) {
     this.kss_arming += kss_arming;
   }
 
   public void setKd(float kd) {
     this.kd = kd;
   }
 
   public void setFzl_skill(float fzl_skill) {
     this.fzl_skill = fzl_skill;
   }
 
   public void incFzl_arming(float fzl_arming) {
     this.fzl_arming += fzl_arming;
   }
 
   public void setFzl(float fzl) {
     this.fzl = fzl;
   }
 
   public void setFsbjl_skill(float fsbjl_skill) {
     this.fsbjl_skill = fsbjl_skill;
   }
 
   public void incFsbjl_arming(float fsbjl_arming) {
     this.fsbjl_arming += fsbjl_arming;
   }
 
   public void setFsbjl(float fsbjl) {
     this.fsbjl = fsbjl;
   }
 
   public void setFjl_skill(float fjl_skill) {
     this.fjl_skill = fjl_skill;
   }
 
   public void incFjl_arming(float fjl_arming) {
     this.fjl_arming += fjl_arming;
   }
 
   public void incZml_arming(float zml_arming) {
     this.zml_arming += zml_arming;
   }
 
   public void setFjl(float fjl) {
     this.fjl = fjl;
   }
 
   public void setDsl_skill(float dsl_skill) {
     this.dsl_skill = dsl_skill;
   }
 
   public void incDsl_arming(float dsl_arming) {
     this.dsl_arming += dsl_arming;
   }
 
   public void setDsl(float dsl) {
     this.dsl = dsl;
   }
 
   public void setCtl(float ctl) {
     this.ctl = ctl;
   }
 
   public void setAttId(int attId) {
     this.attId = attId;
   }
 
   public void setAttType(int attType) {
     this.attType = attType;
   }
 
   public void setAttObject(int attObject) {
     this.attObject = attObject;
   }
 
   public void setSid(String sid) {
     this.sid = sid;
   }
 
   public void setIncMoney(int incMoney) {
     this.incMoney = incMoney;
   }
 
   public void setCortegeid(int cortegeid) {
     this.cortegeid = cortegeid;
   }
 
   public void setAttObjectType(int attObjectType) {
     this.attObjectType = attObjectType;
   }
 
   public void setFight(boolean fight) {
     this.fight = fight;
   }
 
   public void setMasterId(int masterId) {
     this.masterId = masterId;
   }
 
   public void setMqd(int mqd) {
     this.mqd = mqd;
   }
 
   public void setFightManager(FightBase fightManager) {
     this.fightManager = fightManager;
   }
 
   public void setMasterName(String masterName) {
     this.masterName = masterName;
   }
 
   public int[] getWgjdHurtHp()
   {
     int[] v = new int[2];
     int aa = 0;
     int lastbout = 0;
     if (this.wgjdskill != null)
     {
       for (WgjdBean bean : this.wgjdskill)
       {
         aa += bean.getHurtHp();
         lastbout = bean.getLastBout();
       }
       v[0] = aa;
       v[1] = lastbout;
     }
     return v;
   }
 
   public boolean isWgjd()
   {
     if (this.wgjdskill != null)
     {
       return true;
     }
     return false;
   }
 
   public void increateWgjdCount()
   {
     if (this.wgjdskill != null)
     {
       for (int i = 0; i < this.wgjdskill.size(); i++)
       {
         WgjdBean bean = (WgjdBean)this.wgjdskill.get(i);
         bean.increateDoneBoutCount();
         if (bean.getDoneBoutCount() > bean.getLastBout())
         {
           this.wgjdskill.remove(i);
           i--;
         }
       }
       if (this.wgjdskill.size() == 0)
       {
         this.wgjdskill = null;
       }
     }
   }
 
   public void setWgjd(int hurtV, int lastBout)
   {
     if (this.wgjdskill == null)
     {
       this.wgjdskill = new ArrayList();
     }
     this.wgjdskill.add(new WgjdBean(hurtV, lastBout));
   }
 
   public void newWgjdskill()
   {
     if (this.wgjdskill != null)
     {
       this.wgjdskill = new ArrayList();
     }
   }
 
   public void setSmcgLock(boolean lock)
   {
     if (lock)
     {
       luanInit();
       lockInit();
     }
     this.smcglock = lock;
   }
 
   public void setSmcgLockBout(int skill5lock) {
     this.smcglockBout = skill5lock;
   }
 
   public void setLock(boolean lock) {
     this.lock = lock;
   }
 
   public void setLockBout(int lockBout) {
     this.lockBout = lockBout;
   }
 
   public void setLuanBout(int luanBout) {
     this.luanBout = luanBout;
   }
 
   public void setMulDf(int mulDf) {
     this.mulDf = mulDf;
   }
 
   public void setDelete(boolean delete) {
     this.delete = delete;
   }
 
   public void setObjectSide(int objectSide) {
     this.objectSide = objectSide;
   }
 
   public void setNpcsort(int npcsort) {
     this.npcsort = npcsort;
   }
 
   public void setSkillApMulLastBout(int skillApMulLastBout) {
     this.skillApMulLastBout = skillApMulLastBout;
   }
 
   public void setUseSkill7(boolean useSkill7) {
     this.useSkill7 = useSkill7;
   }
   public void setLbwb(boolean lbwb) {
     this.lbwb = lbwb;
   }
   public void setLuan(boolean luan) {
     if (luan)
     {
       smcgInit();
       lockInit();
     }
     this.luan = luan;
   }
 
   public void setSxjl(float sxjl) {
     this.sxjl = sxjl;
   }
 
   public void setHdwlsxjl(float hdwlsxjl) {
     this.hdwlsxjl = hdwlsxjl;
   }
 
   public void setKll(float kll) {
     this.kll = kll;
   }
 
   public void setKll_skill(float kll_skill) {
     this.kll_skill = kll_skill;
   }
 
   public void setKss_skill(float kss_skill) {
     this.kss_skill = kss_skill;
   }
 
   public void setNpcSkillList(ArrayList<NpcSkill> npcSkillList) {
     this.npcSkillList = npcSkillList;
   }
 
   public void setDf_skill(int df_skill) {
     this.df_skill = df_skill;
   }
 
   public void setGrjtskill(boolean grjtskill) {
     this.grjtskill = grjtskill;
   }
 
   public void setGrjtskillBout(int grjtskillBout) {
     this.grjtskillBout = grjtskillBout;
   }
 
   public void setGrjtskillBoutCount(int grjtskillBoutCount) {
     this.grjtskillBoutCount = grjtskillBoutCount;
   }
 
   public void setHtmd_main_subject(boolean htmd_main_subject) {
     this.htmd_main_subject = htmd_main_subject;
   }
 
   public boolean isHtmd_main_subject() {
     return this.htmd_main_subject;
   }
 
   public void setSmcgsxjl(float smcgsxjl) {
     this.smcgSxjl = smcgsxjl;
   }
 
   public void changeCortegeid(int cortegeid) {
     if (this.firstCortegeid == 0) {
       this.firstCortegeid = cortegeid;
     }
     this.cortegeid = cortegeid;
   }
 
   public void increateLuanedBoutCount() {
     this.luanedBoutCount += 1;
     if (this.luanedBoutCount > this.luanBout) {
       luanInit();
     }
     else
     {
       luanSxjl();
     }
   }
 
   public void luanSxjl()
   {
     int a = SanGuoUtil.floatToint((getKrl() + this.sxjl) * 100.0F);
     if (SanGuoUtil.getRan(100) <= a)
       luanInit();
   }
 
   public void luanInit()
   {
     setLuan(false);
     setLuanBout(0);
     setSxjl(0.0F);
     this.luanedBoutCount = 0;
     setXshurt(0.0F);
   }
 
   public void increateGrjtBoutCount() {
     this.grjtskillBoutCount += 1;
     if (this.grjtskillBoutCount > this.grjtskillBout) {
       this.grjtskill = false;
       this.grjtskillBoutCount = 0;
       this.grjtskillBout = 0;
       setKwldj_skill(0.0F);
       setKrl_skill(0.0F);
       setKwk_skill(0.0F);
       setKfjn_skill(0.0F);
       setKfs_skill(0.0F);
       setKyh_skill(0.0F);
       setKll_skill(0.0F);
       setKd_skill(0.0F);
       setDf_skill(0);
       setKss_skill(0.0F);
     }
   }
 
   public void clearGrjtInit() {
     this.grjtskill = false;
     this.grjtskillBoutCount = 0;
     this.grjtskillBout = 0;
     setKwldj_skill(0.0F);
     setKrl_skill(0.0F);
     setKwk_skill(0.0F);
     setKfjn_skill(0.0F);
     setKfs_skill(0.0F);
     setKyh_skill(0.0F);
     setKll_skill(0.0F);
     setKd_skill(0.0F);
     setDf_skill(0);
     setKss_skill(0.0F);
   }
 
   public void increateSmcgLockedBoutCount() {
     this.smcglockedBoutCount += 1;
     if (this.smcglockedBoutCount > this.smcglockBout) {
       smcgInit();
     }
     else
     {
       smcgSxjl();
     }
   }
 
   public void smcgSxjl() {
     int a = SanGuoUtil.floatToint((getKfjn() + this.smcgSxjl) * 100.0F);
     if (SanGuoUtil.getRan(100) <= a)
       smcgInit();
   }
 
   public void smcgInit()
   {
     setSmcgLock(false);
     setSmcgLockBout(0);
     setSmcgsxjl(0.0F);
     this.smcglockedBoutCount = 0;
   }
 
   public void increateLockedBoutCount() {
     this.lockedBoutCount += 1;
     if (this.lockedBoutCount > this.lockBout) {
       lockInit();
     }
     else
     {
       hdwlSxjl();
     }
   }
 
   public void lockInit() {
     setLock(false);
     setLockBout(0);
     setHdwlsxjl(0.0F);
     this.lockedBoutCount = 0;
     setXshurt(0.0F);
   }
 
   public void hdwlSxjl() {
     int a = SanGuoUtil.floatToint((getKfjn() + this.hdwlsxjl) * 100.0F);
     if (SanGuoUtil.getRan(100) <= a) {
       setLock(false);
       setLockBout(0);
       setHdwlsxjl(0.0F);
       this.lockedBoutCount = 0;
       setXshurt(0.0F);
     }
   }
 
   public void increateMqd(int increV) {
     if (this.mqd + increV > 200000)
       this.mqd = 200000;
     else
       this.mqd += increV;
   }
 
   public void increateSkillUseCount(UserSkill skill)
   {
     if (this.skilluseCount.containsKey(Integer.valueOf(skill.getSkillid()))) {
       ((SkillCount)this.skilluseCount.get(Integer.valueOf(skill.getSkillid()))).increateCount(1);
     } else {
       SkillCount a = new SkillCount(skill.getSkillid(), skill.getGrade(), skill.getUseCount(), skill.getEffecttype());
       a.increateCount(1);
       this.skilluseCount.put(Integer.valueOf(skill.getSkillid()), a);
     }
   }
 
   public int getSkillUseCount(int skill) {
     if (this.skilluseCount.containsKey(Integer.valueOf(skill))) {
       return ((SkillCount)this.skilluseCount.get(Integer.valueOf(skill))).getCount();
     }
     return 0;
   }
 
   public void clearAllSkillType()
   {
     lockInit();
     luanInit();
     smcgInit();
     clearGrjtInit();
     AdccInit();
     this.htmdSkill = null;
     this.wgjdskill = null;
     this.attack_bleed = null;
   }
 
   public boolean isAlive()
   {
     if (this.att.getHp() > 0) {
       return true;
     }
     return false;
   }
 
   public Enumeration getSkillList()
   {
     return this.skilluseCount.elements();
   }
 
   public int getBout() {
     return this.bout;
   }
 
   public String getSid() {
     return this.sid;
   }
 
   public int getMaxMp() {
     if (this.has_change) {
       return this.up_maxMp;
     }
     return this.maxMp;
   }
 
   public int getMaxHp()
   {
     if (this.has_change) {
       return this.up_maxHp;
     }
     return this.maxHp;
   }
 
   public boolean isFlee()
   {
     return this.flee;
   }
 
   public float getDsl() {
     return this.dsl + this.dsl_arming + this.dsl_skill;
   }
 
   public float getCtl()
   {
     return this.ctl;
   }
 
   public float getFjl() {
     return this.fjl + this.fjl_arming + this.fjl_skill;
   }
 
   public float getFzl() {
     return this.fzl + this.fzl_arming + this.fzl_skill;
   }
 
   public float getKd() {
     if (this.kd + this.kd_arming + this.kd_skill > 1.0F) {
       return 1.0F;
     }
     return this.kd + this.kd_arming + this.kd_skill;
   }
 
   public float getKfjn() {
     if (this.kfjn + this.kfjn_arming + this.kfjn_skill > 1.0F) {
       return 1.0F;
     }
     return this.kfjn + this.kfjn_arming + this.kfjn_skill;
   }
 
   public float getKll() {
     if (this.kll + this.kll_arming + this.kll_skill > 1.0F) {
       return 1.0F;
     }
     return this.kll + this.kll_arming + this.kll_skill;
   }
 
   public float getKss() {
     if (this.kss + this.kss_arming + this.kss_skill > 1.0F) {
       return 1.0F;
     }
     return this.kss + this.kss_arming + this.kss_skill;
   }
 
   public float getKfs() {
     if (this.kfs + this.kfs_arming + this.kfs_skill > 1.0F) {
       return 1.0F;
     }
     return this.kfs + this.kfs_arming + this.kfs_skill;
   }
 
   public float getKrl() {
     if (this.krl + this.krl_arming + this.krl_skill > 1.0F) {
       return 1.0F;
     }
     return this.krl + this.krl_arming + this.krl_skill;
   }
 
   public float getKwb() {
     if (this.kwb + this.kwb_arming + this.kwb_skill > 1.0F) {
       return 1.0F;
     }
     return this.kwb + this.kwb_arming + this.kwb_skill;
   }
 
   public float getKwk() {
     if (this.kwk + this.kwk_arming + this.kwk_skill > 1.0F) {
       return 1.0F;
     }
     return this.kwk + this.kwk_arming + this.kwk_skill;
   }
 
   public float getKwldj() {
     if (this.kwldj + this.kwldj_arming + this.kwldj_skill > 1.0F) {
       return 1.0F;
     }
     return this.kwldj + this.kwldj_arming + this.kwldj_skill;
   }
 
   public float getKxhp() {
     if (this.kxhp + this.kxhp_arming + this.kxhp_skill > 1.0F) {
       return 1.0F;
     }
     return this.kxhp + this.kxhp_arming + this.kxhp_skill;
   }
 
   public float getKyh() {
     if (this.kyh + this.kyh_arming + this.kyh_skill > 1.0F) {
       return 1.0F;
     }
     return this.kyh + this.kyh_arming + this.kyh_skill;
   }
 
   public float getLjl() {
     return this.ljl + this.ljl_arming + this.ljl_skill;
   }
 
   public float getMzl() {
     return this.mzl + this.mzl_arming + this.mzl_skill;
   }
 
   public float getWlbjl() {
     return this.wlbjl + this.wlbjl_arming + this.wlbjl_skill;
   }
 
   public float getZml() {
     return this.zml + this.zml_arming + this.zml_skill;
   }
 
   public float getFsbjl() {
     return this.fsbjl + this.fsbjl_arming + this.fsbjl_skill;
   }
 
   public float getSkillSpMul() {
     return this.skillSpMul;
   }
 
   public float getSkillMpMul() {
     return this.skillMpMul;
   }
 
   public float getSkillHpMul() {
     return this.skillHpMul;
   }
 
   public float getSkillApMul() {
     return this.skillApMul;
   }
 
   public int getAttObject() {
     return this.attObject;
   }
 
   public int getIncMoney() {
     return this.incMoney;
   }
 
   public int getCortegeid() {
     return this.cortegeid;
   }
 
   public int getObjectType() {
     return this.objectType;
   }
 
   public int getAttObjectType() {
     return this.attObjectType;
   }
 
   public boolean isFight()
   {
     return this.fight;
   }
 
   public int getMasterId() {
     return this.masterId;
   }
 
   public int getMqd() {
     return this.mqd;
   }
 
   public FightBase getFightManager() {
     return this.fightManager;
   }
 
   public String getMasterName() {
     return this.masterName;
   }
 
   public boolean isSmcgLock() {
     return this.smcglock;
   }
 
   public int getSmcgLockBout() {
     return this.smcglockBout;
   }
 
   public boolean isLock() {
     return this.lock;
   }
 
   public int getLockBout() {
     return this.lockBout;
   }
 
   public int getLuanedBoutCount() {
     return this.luanedBoutCount;
   }
 
   public int getSmcgLockedBoutCount() {
     return this.smcglockedBoutCount;
   }
 
   public int getLockedBoutCount() {
     return this.lockedBoutCount;
   }
 
   public int getFirstCortegeid() {
     return this.firstCortegeid;
   }
 
   public boolean isDelete() {
     return this.delete;
   }
 
   public int getObjectSide() {
     return this.objectSide;
   }
 
   public void clearLastdesHp() {
     this.lastdesHp = 0;
   }
 
   public UserRole getAtt() {
     return this.att;
   }
 
   public int getNpcsort() {
     return this.npcsort;
   }
 
   public boolean isUseSkill7() {
     return this.useSkill7;
   }
   public boolean isLbwb() {
     return this.lbwb;
   }
   public boolean isLuan() {
     return this.luan;
   }
 
   public float getSxjl() {
     return this.sxjl;
   }
 
   public float getHdwlsxjl() {
     return this.hdwlsxjl;
   }
 
   public ArrayList<NpcSkill> getNpcSkillList() {
     return this.npcSkillList;
   }
 
   public int getDf_skill() {
     return this.df_skill;
   }
 
   public boolean isGrjtskill() {
     return this.grjtskill;
   }
 
   public int getGrjtskillBout() {
     return this.grjtskillBout;
   }
 
   public int getGrjtskillBoutCount() {
     return this.grjtskillBoutCount;
   }
 
   public float getSmcgsxjl() {
     return this.smcgSxjl;
   }
 
   public String getLastdesHp() {
     if (this.lastdesHp < 0)
       return String.valueOf(this.lastdesHp);
     if (this.lastdesHp > 0) {
       return "+" + this.lastdesHp;
     }
     return "";
   }
 
   public void setHtmdSkillAttacker(int main_subject_hurt, int other_subject_hurt, int main_subject, int main_subject_type)
   {
     if (this.htmdSkill == null) {
       this.htmdSkill = new ArrayList();
     }
     this.htmdSkill.add(new HtmdSkillBean(main_subject_hurt, other_subject_hurt, main_subject, main_subject_type));
   }
 
   public boolean isHtmd_attacker()
   {
     if (this.htmdSkill != null) {
       return true;
     }
     return false;
   }
 
   public HtmdSkillBean getHtmdSkillStart() {
     if (this.htmdSkill != null) {
       for (int i = 0; i < this.htmdSkill.size(); i++) {
         HtmdSkillBean bean = (HtmdSkillBean)this.htmdSkill.get(i);
         if ((bean != null) && 
           (bean.isStart())) {
           return bean;
         }
       }
     }
 
     return null;
   }
 
   public void increateHtmdSkillBoutCount() {
     if (this.htmdSkill != null) {
       for (int i = 0; i < this.htmdSkill.size(); i++) {
         HtmdSkillBean bean = (HtmdSkillBean)this.htmdSkill.get(i);
         if (bean != null) {
           if (!bean.isStart()) {
             bean.increateBoutCount();
             if (bean.getBout_count() >= 3)
               bean.setStart(true);
           }
           else {
             this.htmdSkill.remove(i);
             i--;
           }
         }
       }
       if (this.htmdSkill.size() == 0)
         this.htmdSkill = null;
     }
   }
 
   public void nextBout()
   {
     this.bout += 1;
   }
 
   public boolean isPlayer() {
     if (this.objectType == 1) {
       return true;
     }
     return false;
   }
 
   public int getIndexID() {
     return this.indexID;
   }
 
   public void setIndexID(int indexID) {
     this.indexID = indexID;
   }
 
   public int getSex() {
     return this.sex;
   }
 
   public void setSex(int sex) {
     this.sex = sex;
   }
 
   public String getImg_b() {
     return this.img_b;
   }
 
   public void setImg_b(String img_b) {
     this.img_b = img_b;
   }
 
   public String getImg_f() {
     return this.img_f;
   }
 
   public void setImg_f(String img_f) {
     this.img_f = img_f;
   }
 
   public String getImg_h() {
     return this.img_h;
   }
 
   public void setImg_h(String img_h) {
     this.img_h = img_h;
   }
   public void setAdccskill(boolean adccskill) {
     this.adccskill = adccskill;
   }
   public void increateAdccBoutCount() {
     this.adccskillBoutCount += 1;
     if (this.adccskillBoutCount > this.adccskillBout) {
       this.adccskillBoutCount = 0;
       this.adccskillBout = 0;
       this.adccskill = false;
     }
   }
 
   public void AdccInit() {
     this.adccskillBoutCount = 0;
     this.adccskillBout = 0;
     this.adccskill = false;
   }
 
   public boolean isAdccskill() {
     return this.adccskill;
   }
   public void setAdccskillBout(int adccskillBout) {
     this.adccskillBout = adccskillBout;
   }
 
   public void setAdccskillBoutCount(int adccskillBoutCount)
   {
     this.adccskillBoutCount = adccskillBoutCount;
   }
 
   public int getModeid() {
     return this.modeid;
   }
 
   public void setModeid(int modeid) {
     this.modeid = modeid;
   }
 
   public int getResourceid() {
     if (this.has_change) {
       return this.up_resourceid;
     }
     return this.resourceid;
   }
 
   public void setResourceid(int resourceid)
   {
     this.resourceid = resourceid;
   }
 
   public int getArm_id() {
     return this.arm_id;
   }
 
   public void setArm_id(int arm_id) {
     this.arm_id = arm_id;
   }
 
   public boolean isIskill() {
     return this.iskill;
   }
 
   public void setIskill(boolean iskill) {
     this.iskill = iskill;
   }
 
   public int getWood() {
     return this.wood;
   }
 
   public void setWood(int wood) {
     this.wood = wood;
   }
 
   public int getLj_count_arming() {
     return this.lj_count_arming;
   }
 
   public void setLj_count_arming(int lj_count_arming) {
     this.lj_count_arming = lj_count_arming;
   }
 
   public boolean isHas_change() {
     return this.has_change;
   }
 
   public void setHas_change(boolean has_change) {
     this.has_change = has_change;
   }
 
   public void setUp_ap(int up_ap) {
     this.up_ap = up_ap;
   }
 
   public void setUp_df(int up_df) {
     this.up_df = up_df;
   }
 
   public void setUp_sp(int up_sp) {
     this.up_sp = up_sp;
   }
 
   public void setUp_maxHp(int up_maxHp) {
     this.up_maxHp = up_maxHp;
   }
 
   public void setUp_maxMp(int up_maxMp) {
     this.up_maxMp = up_maxMp;
   }
 
   public int getChange_bout() {
     return this.change_bout;
   }
 
   public void setChange_bout() {
     this.change_bout += 1;
   }
 
   public float getCzl() {
     return this.att.getCzl();
   }
 
   public int getHp_p() {
     return this.att.getHp_p();
   }
 
   public int getHp_ini() {
     return this.att.getHp_ini();
   }
 
   public int getChange_count() {
     return this.change_count;
   }
 
   public void setChange_count() {
     this.change_count += 1;
   }
 
   public int getBout2() {
     return this.bout2;
   }
 
   public void setBout2(int bout2) {
     this.bout2 = bout2;
   }
 
   public void setBout(int bout) {
     this.bout = bout;
   }
 
   public void setUp_resourceid(int up_resourceid) {
     this.up_resourceid = up_resourceid;
   }
 
   public boolean isOver_change() {
     return this.over_change;
   }
 
   public void setOver_change(boolean over_change) {
     this.over_change = over_change;
   }
 
   public int getTalent_id() {
     return this.talent_id;
   }
 
   public void setTalent_id(int talent_id) {
     this.talent_id = talent_id;
   }
 
   public int getTalent_lvl() {
     return this.talent_lvl;
   }
 
   public void setTalent_lvl(int talent_lvl) {
     this.talent_lvl = talent_lvl;
   }
 
   public String getTalent_name() {
     return this.talent_name;
   }
 
   public void setTalent_name(String talent_name) {
     this.talent_name = talent_name;
   }
 
   public void setTalent_effect(float talent_effect) {
     this.talent_effect = talent_effect;
   }
 
   public float getTalent_effect(int talent_id) {
     this.talent_effect = 0.0F;
 
     return this.talent_effect;
   }
 
   public int getNPCid()
   {
     return this.att.getNpc_id();
   }
 
   public int getCan_change() {
     return this.can_change;
   }
 
   public void setCan_change(int can_change) {
     this.can_change = can_change;
   }
 
   public int getSort() {
     return this.att.getSort();
   }
 
   public boolean isCanDelete() {
     return this.canDelete;
   }
 
   public void setCanDelete(boolean canDelete) {
     this.canDelete = canDelete;
   }
 
   public void setKss(float kss) {
     this.kss = kss;
   }
 
   public int getMp_p() {
     return this.mp_p;
   }
 
   public void setMp_p(int mp_p) {
     this.mp_p = mp_p;
   }
 
   public int getHeader() {
     if (this.has_change) {
       return this.up_header;
     }
     return this.att.getHeader();
   }
 
   public void setHeader(int header)
   {
     this.header = header;
   }
 
   public void setUp_header(int up_header) {
     this.up_header = up_header;
   }
 
   public float getDisabled_count() {
     return this.disabled_count;
   }
 
   public void setDisabled_count(float disabledCount) {
     this.disabled_count = disabledCount;
   }
 
   public float getDis_ap() {
     return this.dis_ap;
   }
 
   public void setDis_ap(float disAp) {
     this.dis_ap = disAp;
   }
 
   public void setIgnore_df(float ignoreDf)
   {
     this.ignore_df = ignoreDf;
   }
 
   public void setUp_attack(float upAttack) {
     this.up_attack = upAttack;
   }
 
   public void setDisabled_ap(float disabledAp) {
     this.disabled_ap = disabledAp;
   }
 
   public void setFslj(float fslj) {
     this.fslj = fslj;
   }
 
   public void setHuti(float huti) {
     this.huti = huti;
   }
 
   public void setTransfer_hurt(float transferHurt) {
     this.transfer_hurt = transferHurt;
   }
 
   public float getFslj() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.fslj;
     }
     return 0.0F;
   }
 
   public float getHuti() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.huti;
     }
     return 0.0F;
   }
 
   public float getTransfer_hurt() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.transfer_hurt;
     }
     return 0.0F;
   }
 
   public float getIgnore_df() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.ignore_df;
     }
     return 0.0F;
   }
 
   public float getUp_attack() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.up_attack;
     }
     return 0.0F;
   }
 
   public float getDisabled_ap() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.disabled_ap;
     }
     return 0.0F;
   }
 
   public int getWill_change() {
     return this.will_change;
   }
 
   public void setWill_change(int willChange) {
     this.will_change = willChange;
   }
 
   public int getUphpcount() {
     return this.uphpcount;
   }
 
   public void setUphpcount(int uphpcount) {
     this.uphpcount = uphpcount;
   }
 
   public int getUpmpcount() {
     return this.upmpcount;
   }
 
   public void setUpmpcount(int upmpcount) {
     this.upmpcount = upmpcount;
   }
 
   public FightAtt getOther() {
     return this.other;
   }
 
   public void setOther(FightAtt other) {
     this.other = other;
   }
 
   public boolean isMercenary()
   {
     return this.isMercenary;
   }
 
   public void setMercenary(boolean flag)
   {
     this.isMercenary = flag;
   }
 
   public UserSkill getMercenarySkill()
   {
     return this.mercenary_skill;
   }
 
   public void setMercenarySkill(UserSkill m_s)
   {
     this.mercenary_skill = m_s;
   }
 
   public boolean isYuanshe()
   {
     return this.yuanshe;
   }
 
   public void setYuanshe(boolean yuanshe) {
     this.yuanshe = yuanshe;
   }
 
   public boolean isYongbing() {
     return this.yongbing;
   }
 
   public void setYongbing(boolean yongbing) {
     this.yongbing = yongbing;
   }
 
   public float getKss_arming() {
     return this.kss_arming;
   }
 
   public float getKss_skill() {
     return this.kss_skill;
   }
 
   public float getRole_Kss() {
     return this.kss_skill;
   }
 
   public int getBase_npc_id() {
     return this.att.getBase_npc_id();
   }
 
   public boolean isLingpai() {
     return this.lingpai;
   }
 
   public void setLingpai(boolean lingpai) {
     this.lingpai = lingpai;
   }
   public boolean isPlayerDegrade() {
     return this.playerDegrade;
   }
   public void setPlayerDegrade(boolean playerDegrade) {
     this.playerDegrade = playerDegrade;
   }
   public float getBleed() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.bleed;
     }
     return 0.0F;
   }
 
   public void setBleed(float bleed) {
     this.bleed = bleed;
   }
 
   public float getSuck_hp() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.suck_hp;
     }
     return 0.0F;
   }
 
   public void setSuck_hp(float suckHp) {
     this.suck_hp = suckHp;
   }
 
   public float getSuck_mp() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.suck_mp;
     }
     return 0.0F;
   }
 
   public void setSuck_mp(float suckMp) {
     this.suck_mp = suckMp;
   }
 
   public float getUp_skill8() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.up_skill8;
     }
     return 0.0F;
   }
 
   public void setUp_skill8(float upSkill8) {
     this.up_skill8 = upSkill8;
   }
 
   public float getUp_skill3() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.up_skill3;
     }
     return 0.0F;
   }
 
   public void setRelive(float relive) {
     this.relive = relive;
   }
 
   public float getRelive() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.relive;
     }
     return 0.0F;
   }
 
   public void setUp_skill3(float upSkill3) {
     this.up_skill3 = upSkill3;
   }
 
   public void setCommon_Attack_bleed(int hurtV, int lastBout)
   {
     if (this.attack_bleed == null)
     {
       this.attack_bleed = new ArrayList();
     }
     this.attack_bleed.add(new CommonAttackBleedBean(hurtV, lastBout));
   }
 
   public void newAttack_Bleed()
   {
     if (this.attack_bleed != null)
     {
       this.attack_bleed = new ArrayList();
     }
   }
 
   public int[] getBleedHurtHp()
   {
     int[] v = new int[2];
     int aa = 0;
     int lastbout = 0;
     if (this.attack_bleed != null)
     {
       for (CommonAttackBleedBean bean : this.attack_bleed)
       {
         aa += bean.getHurtHp();
         lastbout = bean.getLastBout();
       }
       v[0] = aa;
       v[1] = lastbout;
     }
     return v;
   }
 
   public void increateBleedCount()
   {
     if (this.attack_bleed != null)
     {
       for (int i = 0; i < this.attack_bleed.size(); i++)
       {
         CommonAttackBleedBean bean = (CommonAttackBleedBean)this.attack_bleed.get(i);
         bean.increateDoneBoutCount();
         if (bean.getDoneBoutCount() > bean.getLastBout())
         {
           this.attack_bleed.remove(i);
           i--;
         }
       }
       if (this.attack_bleed.size() == 0)
       {
         this.attack_bleed = null;
       }
     }
   }
 
   public boolean isZLRole()
   {
     return this.zlId > 0;
   }
 
   public boolean isPlayerCortege() {
     return this.playerCortege;
   }
 
   public void setPlayerCortege(boolean playerCortege) {
     this.playerCortege = playerCortege;
   }
 
   public int getSceneid() {
     return this.sceneid;
   }
 
   public void setSceneid(int sceneid) {
     this.sceneid = sceneid;
   }
 
   public int getAiId()
   {
     return this.aiId;
   }
 
   public void setAiId(int aiId)
   {
     this.aiId = aiId;
   }
 
   public void setAiNpcSkill(Hashtable<Integer, UserSkill> aiNpcSkill)
   {
     this.aiNpcSkill = aiNpcSkill;
   }
 
   public UserSkill getAiNpcSkill(int skillid)
   {
     if (this.aiNpcSkill.containsKey(Integer.valueOf(skillid)))
     {
       return (UserSkill)this.aiNpcSkill.get(Integer.valueOf(skillid));
     }
     return null;
   }
 
   public boolean isAINpc()
   {
     return this.aiId > 0;
   }
 
   public boolean isAINpcLeader()
   {
     if (!isAINpc())
     {
       return false;
     }
 
     if (getMasterId() > 0)
     {
       return false;
     }
 
     return true;
   }
 
   public int getHorse() {
     return this.horse;
   }
 
   public void setHorse(int horse) {
     this.horse = horse;
   }
 
   public void setJinfa(float jinfa) {
     this.jinfa = jinfa;
   }
 
   public float getJinfa() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.jinfa;
     }
     return 0.0F;
   }
 
   public void setXuanmu(float xuanmu) {
     this.xuanmu = xuanmu;
   }
 
   public float getXuanmu() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.xuanmu;
     }
     return 0.0F;
   }
 
   public void setFashubaoji(float fashubaoji) {
     this.fashubaoji = fashubaoji;
   }
 
   public float getFashubaoji() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.fashubaoji;
     }
     return 0.0F;
   }
 
   public void setFanzhen(float fanzhen) {
     this.fanzhen = fanzhen;
   }
 
   public float getFanzhen() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.fanzhen;
     }
     return 0.0F;
   }
 
   public void setAttack_fengyin(float attackFengyin) {
     this.attack_fengyin = attackFengyin;
   }
 
   public float getAttack_fengyin() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.attack_fengyin;
     }
     return 0.0F;
   }
 
   public void setXuanyun(float xuanyun) {
     this.xuanyun = xuanyun;
   }
 
   public float getXuanyun() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.xuanyun;
     }
     return 0.0F;
   }
 
   public void setUp_skill14(float upSkill14) {
     this.up_skill14 = upSkill14;
   }
 
   public float getUp_skill14() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.up_skill14;
     }
     return 0.0F;
   }
 
   public void setXiankong(float xiankong) {
     this.xiankong = xiankong;
   }
 
   public float getXiankong() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.xiankong;
     }
     return 0.0F;
   }
 
   public void setHeji(float heji) {
     this.heji = heji;
   }
 
   public float getHeji() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.heji;
     }
     return 0.0F;
   }
 
   public void setShuangji(float shuangji) {
     this.shuangji = shuangji;
   }
 
   public float getShuangji() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.shuangji;
     }
     return 0.0F;
   }
 
   public void setUp_skill10(float upSkill10) {
     this.up_skill10 = upSkill10;
   }
 
   public float getUp_skill10() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.up_skill10;
     }
     return 0.0F;
   }
 
   public void setAttack_hunluan(float attackHunluan) {
     this.attack_hunluan = attackHunluan;
   }
 
   public float getAttack_hunluan() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.attack_hunluan;
     }
     return 0.0F;
   }
 
   public boolean isCaster_heji() {
     return this.caster_heji;
   }
 
   public void setCaster_heji(boolean casterHeji) {
     this.caster_heji = casterHeji;
   }
 
   public boolean isCaster_shuangji() {
     return this.caster_shuangji;
   }
 
   public void setCaster_shuangji(boolean casterShuangji) {
     this.caster_shuangji = casterShuangji;
   }
 
   public boolean isCaster_attack_hunluan() {
     return this.caster_attack_hunluan;
   }
 
   public void setCaster_attack_hunluan(boolean casterAttackHunluan) {
     this.caster_attack_hunluan = casterAttackHunluan;
   }
 
   public boolean isNo_caster() {
     return this.no_caster;
   }
 
   public void setNo_caster(boolean noCaster) {
     this.no_caster = noCaster;
   }
 
   public int getNo_casterBout() {
     return this.no_casterBout;
   }
 
   public void setNo_casterBout(int noCasterBout) {
     this.no_casterBout = noCasterBout;
   }
 
   public int getNo_casterBoutCount() {
     return this.no_casterBoutCount;
   }
 
   public void setNo_casterBoutCount(int noCasterBoutCount) {
     this.no_casterBoutCount = noCasterBoutCount;
   }
 
   public void increateNo_casterBoutCount() {
     this.no_casterBoutCount += 1;
     if (this.no_casterBoutCount > this.no_casterBout)
       No_casterInit();
   }
 
   public void No_casterInit()
   {
     setNo_caster(false);
     setNo_casterBout(0);
     setChoose_mode(getOld_choose_mode());
     this.no_casterBoutCount = 0;
   }
 
   public boolean isStop_one_bout_xuanmu() {
     return this.stop_one_bout_xuanmu;
   }
 
   public void setStop_one_bout_xuanmu(boolean stopOneBoutXuanmu) {
     this.stop_one_bout_xuanmu = stopOneBoutXuanmu;
   }
 
   public boolean isStop_one_bout_xuanyun() {
     return this.stop_one_bout_xuanyun;
   }
 
   public void setStop_one_bout_xuanyun(boolean stopOneBoutXuanyun) {
     this.stop_one_bout_xuanyun = stopOneBoutXuanyun;
   }
 
   public boolean isCaster_baoji() {
     return this.caster_baoji;
   }
 
   public void setCaster_baoji(boolean casterBaoji) {
     this.caster_baoji = casterBaoji;
   }
 
   public int getChoose_mode() {
     return this.choose_mode;
   }
 
   public void setChoose_mode(int chooseMode) {
     this.choose_mode = chooseMode;
   }
 
   public int getOld_choose_mode() {
     return this.old_choose_mode;
   }
 
   public void setOld_choose_mode(int oldChooseMode) {
     this.old_choose_mode = oldChooseMode;
   }
 
   public float getMoshang() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.moshang;
     }
     return 0.0F;
   }
 
   public void setMoshang(float moshang) {
     this.moshang = moshang;
   }
 
   public float getXianshang() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.xianshang;
     }
     return 0.0F;
   }
 
   public void setXianshang(float xianshang) {
     this.xianshang = xianshang;
   }
 
   public float getXshurt()
   {
     return this.xshurt;
   }
 
   public void setXshurt(float xshurt) {
     this.xshurt = xshurt;
   }
 
   public float getZhiliao() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.zhiliao;
     }
     return 0.0F;
   }
 
   public void setZhiliao(float zhiliao) {
     this.zhiliao = zhiliao;
   }
 
   public float getLijie() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.lijie;
     }
     return 0.0F;
   }
 
   public void setLijie(float lijie) {
     this.lijie = lijie;
   }
 
   public boolean isLiJie() {
     return this.isLiJie;
   }
 
   public void setLiJie(boolean isLiJie) {
     this.isLiJie = isLiJie;
   }
 
   public int getLjBout() {
     return this.ljBout;
   }
 
   public void setLjBout(int ljBout) {
     this.ljBout = ljBout;
   }
 
   public int getLjBoutCount() {
     return this.ljBoutCount;
   }
 
   public void setLjBoutCount(int ljBoutCount) {
     this.ljBoutCount = ljBoutCount;
   }
 
   public int getLjsp() {
     return this.ljsp;
   }
 
   public void setLjsp(int ljsp) {
     this.ljsp = ljsp;
   }
 
   public void increateLjBoutCount() {
     this.ljBoutCount += 1;
     if (this.ljBoutCount > this.ljBout)
       ljInit();
   }
 
   public void ljInit()
   {
     setLiJie(false);
     setLjBout(0);
     setLjsp(0);
 
     this.ljBoutCount = 0;
   }
 
   public float getShifa() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.shifa;
     }
     return 0.0F;
   }
 
   public void setShifa(float shifa) {
     this.shifa = shifa;
   }
 
   public float getXuanshang()
   {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.xuanshang;
     }
     return 0.0F;
   }
 
   public void setXuanshang(float xuanshang) {
     this.xuanshang = xuanshang;
   }
 
   public void setUp_skill9(float upSkill9)
   {
     this.up_skill9 = upSkill9;
   }
 
   public float getUp_skill9() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.up_skill9;
     }
     return 0.0F;
   }
   public void setUp_skill13(float upSkill13) {
     this.up_skill13 = upSkill13;
   }
 
   public float getUp_skill13() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.up_skill13;
     }
     return 0.0F;
   }
   public void setUp_skill1(float upSkill1) {
     this.up_skill1 = upSkill1;
   }
 
   public float getUp_skill1() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.up_skill1;
     }
     return 0.0F;
   }
 
   public float getWu_du() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.wu_du;
     }
     return 0.0F;
   }
 
   public void setWu_du(float wu_du) {
     this.wu_du = wu_du;
   }
 
   public float getDu_feng() {
     if ((this.has_change) && (this.talent_lvl != 0)) {
       return this.du_feng;
     }
     return 0.0F;
   }
 
   public void setDu_feng(float du_feng) {
     this.du_feng = du_feng;
   }
 
   public void updateCortegeLvl() {
     if (SanGuoLogic.getLvlByCurExp(this.att.getExp()) > this.att.getLvl())
       this.att.setLvl(SanGuoLogic.getLvlByCurExp(this.att.getExp()));
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.FightAtt
 * JD-Core Version:    0.6.2
 */