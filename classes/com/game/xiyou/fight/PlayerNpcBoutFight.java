 package com.game.xiyou.fight;
 
 import com.game.xiyou.bean.FightQueue;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.NpcSkill;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.User;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import java.util.Iterator;
 import java.util.Random;
 
 public class PlayerNpcBoutFight extends FightBase
 {
   private ArrayList<FightAtt> npcs;
   boolean isOver = false;
 
   public PlayerNpcBoutFight(int site, int fightMode)
   {
     super(site, fightMode);
     this.npcs = new ArrayList();
   }
 
   public void addNpc(FightAtt npc) {
     this.npcs.add(npc);
     npc.setFightManager(this);
   }
 
   public void addAiNpc(FightAtt npc, int side)
   {
     this.npcs.add(npc);
     npc.setObjectSide(side);
     npc.setFightManager(this);
   }
 
   public boolean startFighting()
   {
     try
     {
       for (Integer userid : this.playerid) {
         FightAtt player = (FightAtt)this.players.get(userid);
         if (!player.isFlee())
         {
           if (!isPlayerAttack(userid.intValue())) {
             return false;
           }
         }
       }
 
       for (Integer id : this.cortegeid) {
         FightAtt cortege = (FightAtt)this.corteges.get(id);
         if ((cortege != null) && (!cortege.isFlee()) && (cortege.isAlive()))
         {
           if (!isCortegeAttack(id.intValue())) {
             return false;
           }
 
         }
 
       }
 
       FightLogs.remove(this.players, this.key);
       this.fighting = true;
       Object npc;
       for (int i = 0; i < this.npcs.size(); i++) {
         npc = (FightAtt)this.npcs.get(i);
         if ((!((FightAtt)npc).isAlive()) && (((FightAtt)npc).isFight())) {
           ((FightAtt)npc).setFight(false);
         }
         else if (((FightAtt)npc).isAINpc())
         {
           int[] a = FightAI.attackAI((FightAtt)npc, this.players, this.corteges);
           ((FightAtt)npc).setAttObjectType(a[1]);
           ((FightAtt)npc).setAttObject(a[0]);
           ((FightAtt)npc).setAttType(a[2]);
           ((FightAtt)npc).setAttId(a[3]);
         }
         else {
           ((FightAtt)npc).clearLastdesHp();
 
           if ((((FightAtt)npc).isFight()) && (!((FightAtt)npc).isLock())) {
             int objectTypeRand = 1;
             if ((isPlayerAlive()) && (isCortegeAlive())) {
               if (rd.nextInt(100) + 1 < 50)
                 objectTypeRand = 2;
             }
             else if (isCortegeAlive()) {
               objectTypeRand = 2;
             }
             if (objectTypeRand == 1) {
               ((FightAtt)npc).setAttObjectType(1);
               ((FightAtt)npc).setAttObject(((Integer)this.playerid.get(rd.nextInt(this.playerid.size()))).intValue());
             } else {
               ((FightAtt)npc).setAttObjectType(2);
               ((FightAtt)npc).setAttObject(((Integer)this.cortegeid.get(rd.nextInt(this.cortegeid.size()))).intValue());
             }
 
             if ((((FightAtt)npc).getNpcSkillList() != null) && (((FightAtt)npc).getNpcSkillList().size() > 0)) {
               int r = rd.nextInt(100);
               if (r < 33) {
                 ((FightAtt)npc).setAttType(1);
               } else {
                 ((FightAtt)npc).setAttType(2);
                 r = rd.nextInt(100);
                 for (NpcSkill skill : ((FightAtt)npc).getNpcSkillList()) {
                   if ((r > skill.getBran()) && (r <= skill.getEran())) {
                     ((FightAtt)npc).setAttId(skill.getSkillid());
                     break;
                   }
                   ((FightAtt)npc).setAttType(1);
                 }
               }
             }
             else {
               ((FightAtt)npc).setAttType(1);
             }
 
             if ((this.isFirstMissionNpcFight) && 
               (((FightAtt)npc).getRoleid() == 493)) {
               if (this.bout == 0) {
                 ((FightAtt)npc).setAttObjectType(2);
                 ((FightAtt)npc).setAttObject(546);
                 ((FightAtt)npc).setAttType(1);
               } else if (this.bout == 1) {
                 ((FightAtt)npc).setAttObjectType(2);
                 ((FightAtt)npc).setAttObject(547);
                 ((FightAtt)npc).setAttType(1);
               }
             }
 
           }
 
         }
 
       }
 
       if (this.isFirstMissionNpcFight) {
         for (npc = this.cortegeid.iterator(); ((Iterator)npc).hasNext(); ) { Integer id = (Integer)((Iterator)npc).next();
           FightAtt cortege = (FightAtt)this.corteges.get(id);
           if ((cortege != null) && (!cortege.isFlee()) && (cortege.isAlive())) {
             if (cortege.getRoleid() == 546) {
               cortege.setAttObjectType(0);
               cortege.setAttObject(0);
               cortege.setAttType(2);
               cortege.setAttId(8);
             } else if (cortege.getRoleid() == 547) {
               cortege.setAttObjectType(0);
               cortege.setAttObject(0);
               cortege.setAttType(2);
               cortege.setAttId(1);
             } else if (cortege.getRoleid() == 573) {
               cortege.setAttObjectType(0);
               cortege.setAttObject(0);
               cortege.setAttType(2);
               cortege.setAttId(8);
             } else if (cortege.getRoleid() == 505) {
               cortege.setAttObjectType(0);
               cortege.setAttObject(0);
               int rand = rd.nextInt(100);
               if (rand < 40) {
                 cortege.setAttType(2);
                 cortege.setAttId(1);
               } else {
                 cortege.setAttType(1);
               }
             }
           }
 
         }
 
       }
 
       FightLogic.playerVsNpcBoutFight(this);
 
       init();
 
       for (Enumeration e = this.corteges.elements(); e.hasMoreElements(); ) {
         FightAtt cFAtt = (FightAtt)e.nextElement();
 
         if (cFAtt.getCan_change() == 1) {
           if (cFAtt.isHas_change()) {
             cFAtt.setChange_bout();
         if(cFAtt!=null)
             cFAtt.setWill_change(0);
           }
           else if (cFAtt.getChange_count() < 3) {
             float can_change = FightLogic.Shape_changed(cFAtt);
             if ((can_change > 0.0F) && 
               (rd.nextInt(100) <= can_change * 100.0F))
             {
               cFAtt.setHas_change(true);
               cFAtt.setChange_bout();
               cFAtt.setChange_count();
               setHaschange(1);
               cFAtt.setWill_change(1);
               cFAtt.setOver_change(false);
             }
           }
 
         }
 
         if (cFAtt.isOver_change()) {
           setHaschange(1);
           cFAtt.setWill_change(0);
           cFAtt.setOver_change(false);
         }
 
       }
 
       for (int i = 0; i < this.npcs.size(); i++) {
         npc = (FightAtt)this.npcs.get(i);
         if ((((FightAtt)npc).isAlive()) || (!((FightAtt)npc).isFight()))
         {
           if (((FightAtt)npc).isLock()) {
             ((FightAtt)npc).increateLockedBoutCount();
           }
           if (((FightAtt)npc).isLuan()) {
             ((FightAtt)npc).increateLuanedBoutCount();
           }
           if (((FightAtt)npc).isSmcgLock()) {
             ((FightAtt)npc).increateSmcgLockedBoutCount();
           }
           if (((FightAtt)npc).isGrjtskill()) {
             ((FightAtt)npc).increateGrjtBoutCount();
           }
           if (((FightAtt)npc).isHtmd_attacker()) {
             ((FightAtt)npc).increateHtmdSkillBoutCount();
           }
           if (((FightAtt)npc).isNo_caster()) {
             ((FightAtt)npc).increateNo_casterBoutCount();
           }
 
           if (((FightAtt)npc).isAdccskill()) {
             ((FightAtt)npc).increateAdccBoutCount();
           }
           if (((FightAtt)npc).isLiJie()) {
             ((FightAtt)npc).increateLjBoutCount();
           }
 
           ((FightAtt)npc).increateWgjdCount();
 
           ((FightAtt)npc).increateBleedCount();
 
           ((FightAtt)npc).descreateSkillApMulLastBout();
         }
 
       }
 
       for ( npc = this.playerid.iterator(); ((Iterator)npc).hasNext(); ) { Integer userid = (Integer)((Iterator)npc).next();
         FightAtt att = (FightAtt)this.players.get(userid);
 
         if (att.isLock()) {
           att.increateLockedBoutCount();
         }
         if (att.isLuan()) {
           att.increateLuanedBoutCount();
         }
         if (att.isSmcgLock()) {
           att.increateSmcgLockedBoutCount();
         }
         if (att.isGrjtskill()) {
           att.increateGrjtBoutCount();
         }
         if (att.isHtmd_attacker()) {
           att.increateHtmdSkillBoutCount();
         }
 
         if (att.isNo_caster()) {
           att.increateNo_casterBoutCount();
         }
 
         if (att.isAdccskill()) {
           att.increateAdccBoutCount();
         }
         if (att.isLiJie()) {
           att.increateLjBoutCount();
         }
 
         att.increateWgjdCount();
 
         att.increateBleedCount();
 
         att.descreateSkillApMulLastBout();
 
         att.clearLastdesHp();
       }
 
       for (npc = this.cortegeid.iterator(); ((Iterator)npc).hasNext(); ) { Integer cortege = (Integer)((Iterator)npc).next();
         FightAtt cortegeAtt = (FightAtt)this.corteges.get(cortege);
 
         if (cortegeAtt.isLock()) {
           cortegeAtt.increateLockedBoutCount();
         }
         if (cortegeAtt.isLuan()) {
           cortegeAtt.increateLuanedBoutCount();
         }
         if (cortegeAtt.isSmcgLock()) {
           cortegeAtt.increateSmcgLockedBoutCount();
         }
         if (cortegeAtt.isGrjtskill()) {
           cortegeAtt.increateGrjtBoutCount();
         }
         if (cortegeAtt.isHtmd_attacker()) {
           cortegeAtt.increateHtmdSkillBoutCount();
         }
 
         if (cortegeAtt.isNo_caster()) {
           cortegeAtt.increateNo_casterBoutCount();
         }
 
         if (cortegeAtt.isAdccskill()) {
           cortegeAtt.increateAdccBoutCount();
         }
         if (cortegeAtt.isLiJie()) {
           cortegeAtt.increateLjBoutCount();
         }
 
         cortegeAtt.increateWgjdCount();
 
         cortegeAtt.increateBleedCount();
 
         cortegeAtt.descreateSkillApMulLastBout();
 
         cortegeAtt.clearLastdesHp();
       }
 
       if (isFigthboutOver())
       {
         if (isPkMissionNpc())
           for (int i = 0; i < this.npcs.size(); i++) {
              npc = (FightAtt)this.npcs.get(i);
             NPCBean bean = NPCLogic.getSiteMissionNpcById(this.site, ((FightAtt) npc).getRoleid());
             if ((bean != null) && 
               (bean.getMission_npc_live_type() != 0))
             {
               if ((bean.getMission_npc_live_type() == 1) && 
                 (!((FightAtt) npc).isAlive()) && (!bean.isFail())) {
                 bean.setFail(true);
                 bean.setFailtime();
               }
             }
           }
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     return true;
   }
 
   public void addSortQueue()
   {
     this.fightqueue = new ArrayList();
     FightAtt npc;
     for (int i = 0; i < this.npcs.size(); i++) {
       npc = (FightAtt)this.npcs.get(i);
       if ((npc != null) && (npc.isAlive()) && (npc.isFight()))
       {
         FightQueue queue = new FightQueue();
         queue.setType(npc.getObjectType());
         queue.setKey(i);
         npc.setQueueKey(i);
         queue.setSp(npc.getSp() + rd.nextInt(10));
         this.fightqueue.add(queue);
       }
     }
 
     for (Integer userid : this.playerid) {
       FightAtt att = (FightAtt)this.players.get(userid);
 
       if ((att != null) && (att.isFight()) && (!att.isFlee()) && (!att.isLock())) {
         FightQueue queue = new FightQueue();
         queue.setType(att.getObjectType());
         queue.setKey(userid.intValue());
         queue.setSp(att.getSp() + rd.nextInt(10));
         this.fightqueue.add(queue);
       }
     }
 
     for (Integer cortege : this.cortegeid) {
       FightAtt cortegeAtt = (FightAtt)this.corteges.get(cortege);
 
       if ((cortegeAtt != null) && (cortegeAtt.isFight()) && (cortegeAtt.isAlive()) && (!cortegeAtt.isFlee())) {
         FightQueue queue = new FightQueue();
         queue.setType(cortegeAtt.getObjectType());
         queue.setKey(cortege.intValue());
         queue.setSp(cortegeAtt.getSp() + rd.nextInt(10));
         this.fightqueue.add(queue);
       }
     }
 
     sort(this.fightqueue);
   }
 
   public boolean isNpcFail() {
     boolean a = true;
     for (FightAtt att : this.npcs) {
       if ((att != null) && (att.isAlive())) {
         a = false;
         break;
       }
     }
     return a;
   }
 
   public void setFightBoutOver() {
     if ((!this.isOver) && (
       (isForceOver()) || ((!isPlayerAlive()) && (!isCortegeAlive())) || (isNpcFail()) || (isPlayerFlee())))
       this.isOver = true;
   }
 
   public boolean isFigthboutOver()
   {
     return this.isOver;
   }
 
   public FightAtt getNpc(int index)
   {
     return (FightAtt)this.npcs.get(index);
   }
 
   public FightAtt getRandOppSide(int my_side) {
     if ((isFightend()) || (this.fighting)) {
       return null;
     }
 
     Random rnd = new Random();
     int r = rnd.nextInt(this.npcs.size());
     return (FightAtt)this.npcs.get(r);
   }
 
   public void checkTimeOut()
   {
     if ((this.npcs.size() > 0) && (getMarginTime() < 0L) && (!this.fighting) && (!isFightend())) {
       for (int i = 0; i < this.playerid.size(); i++) {
         int userid = ((Integer)this.playerid.get(i)).intValue();
         FightAtt player = (FightAtt)this.players.get(Integer.valueOf(userid));
 
         if ((player.isFight()) && (!player.isFlee()) && (!isPlayerAttack(userid)))
         {
           setPlayerAttack(userid, rd.nextInt(this.npcs.size()), 0, 1, 0);
         }
       }
       for (int i = 0; i < this.cortegeid.size(); i++) {
         int cortege = ((Integer)this.cortegeid.get(i)).intValue();
         FightAtt att = (FightAtt)this.corteges.get(Integer.valueOf(cortege));
         if ((att.isAlive()) && (!isCortegeAttack(att.getRoleid()))) {
           setCortegeAttack(att.getMasterId(), rd.nextInt(this.npcs.size()), 0, 1, 0);
         }
       }
     }
     if ((getMarginTime() < -25L) || (this.npcs.size() <= 0))
       setForceOver(true);
   }
 
   public void setFastFightAttack(int roleid)
   {
     if ((!this.fighting) && (!isFightend())) {
       boolean fight = false;
 
       FightAtt temp = getPlayer(roleid);
       if (temp.getDefaultAttackType() == 1) {
         fight = setPlayerAttack(roleid, gerRandAliveNpcIndex(), 0, 1, 0);
       } else if (temp.getDefaultAttackType() == 2) {
         int[] defaultuseskillid = User.getDefaultSkill(temp.getAtt());
         UserSkill skillbean = SkillLogic.getUserSkillBySkillid(roleid, defaultuseskillid[0]);
         if ((skillbean != null) && (temp != null) && (SkillLogic.getSkillNeedMp(temp.getBaseRoletype(), skillbean.getGrade(), skillbean.getUseCount()) <= temp.getMp())) {
           if (skillbean.getEffect_side() == 1) {
             int[] index = gerRandAliveMySideIndex();
             fight = setPlayerAttack(roleid, index[1], index[0], 2, defaultuseskillid[0]);
           } else {
             fight = setPlayerAttack(roleid, gerRandAliveNpcIndex(), 0, 2, defaultuseskillid[0]);
           }
         }
         else fight = setPlayerAttack(roleid, gerRandAliveNpcIndex(), 0, 1, 0);
 
       }
 
       while (!fight) {
         temp = getTurnCortege(roleid);
         if (temp == null) break;
         if (temp.getDefaultAttackType() == 1) {
           fight = setCortegeAttack(temp.getMasterId(), gerRandAliveNpcIndex(), 0, 1, 0); } else {
           if (temp.getDefaultAttackType() != 2) break;
           UserSkill skillbean = SkillLogic.getCortegeSkillID(temp.getRoleid());
 
           if ((skillbean != null) && (SkillLogic.getSkillNeedMp(temp.getBaseRoletype(), skillbean.getGrade(), skillbean.getUseCount()) <= temp.getMp())) {
             if (skillbean.getEffect_side() == 1) {
               int[] index = gerRandAliveMySideIndex();
               fight = setCortegeAttack(temp.getMasterId(), index[1], index[0], 2, skillbean.getSkillid());
             } else {
               fight = setCortegeAttack(temp.getMasterId(), gerRandAliveNpcIndex(), 0, 2, skillbean.getSkillid());
             }
           }
           else fight = setCortegeAttack(temp.getMasterId(), gerRandAliveNpcIndex(), 0, 1, 0);
         }
       }
     }
     System.out.println("自动战斗+"+roleid);
   }
 
   public int gerRandAliveNpcIndex()
   {
     int index = -1;
     FightAtt rec = null;
     for (int i = 0; i < 5; i++) {
       index = rd.nextInt(this.npcs.size());
       rec = (FightAtt)this.npcs.get(index);
       if ((rec != null) && (rec.isAlive())) {
         break;
       }
     }
     return index;
   }
 
   public int[] gerRandAliveMySideIndex() {
     int[] index = new int[2];
     int aa = rd.nextInt(2);
     if (this.corteges.size() == 0) {
       aa = 0;
     }
     if (aa == 0) {
       for (int i = 0; i < this.playerid.size(); i++) {
         int userid = ((Integer)this.playerid.get(i)).intValue();
         FightAtt player = (FightAtt)this.players.get(Integer.valueOf(userid));
         if ((player != null) && (player.isAlive())) {
           index[0] = 1;
           index[1] = userid;
           break;
         }
       }
     }
     if (((aa == 1) || (index[1] == 0)) && 
       (this.corteges.size() > 0)) {
       for (int i = 0; i < 50; i++) {
         int id = rd.nextInt(this.corteges.size());
         FightAtt cortege = (FightAtt)this.corteges.get(Integer.valueOf(id));
         if ((cortege != null) && (cortege.isAlive())) {
           index[0] = 2;
           index[1] = id;
           break;
         }
       }
     }
 
     return index;
   }
 
   public boolean allowCatch() {
     int k = 0;
     for (FightAtt att : this.npcs) {
       if (att.isAlive()) {
         k++; if (k > 1) {
           return false;
         }
       }
     }
     return true;
   }
 
   public ArrayList getNpcs() {
     return this.npcs;
   }
 
   public String getMissionNpcName() {
     if (isPkMissionNpc()) {
       for (int i = 0; i < this.npcs.size(); i++) {
         FightAtt npc = (FightAtt)this.npcs.get(i);
         if (npc != null) {
           return npc.getName();
         }
       }
     }
     return "";
   }
 
   public int getMissionNpcId() {
     if (isPkMissionNpc()) {
       for (int i = 0; i < this.npcs.size(); i++) {
         FightAtt npc = (FightAtt)this.npcs.get(i);
         if (npc != null) {
           return npc.getRoleid();
         }
       }
     }
     return 0;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.PlayerNpcBoutFight
 * JD-Core Version:    0.6.2
 */