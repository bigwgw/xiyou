 package com.game.xiyou.fight;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FightQueue;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.TempLogic;
 import java.util.ArrayList;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class CortegePk extends FightBase
 {
   public CortegePk(int site, int fightMode)
   {
     super(site, fightMode);
   }
 
   public boolean startFighting()
   {
     for (Integer id : this.cortegeid) {
       FightAtt cortege = (FightAtt)this.corteges.get(id);
       if ((!cortege.isFlee()) && (cortege != null) && (cortege.isAlive()))
       {
         if (!isCortegeAttack(id.intValue())) {
           return false;
         }
       }
     }
 
     FightLogs.remove(this.players, this.key);
     this.fighting = true;
 
     this.fightqueue = new ArrayList();
 
     for (Integer cortege : this.cortegeid) {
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
       if (cortegeAtt.isLiJie()) {
         cortegeAtt.increateLjBoutCount();
       }
 
       cortegeAtt.increateWgjdCount();
 
       cortegeAtt.descreateSkillApMulLastBout();
       if ((cortegeAtt != null) && (cortegeAtt.isFight()) && (cortegeAtt.isAlive()) && (!cortegeAtt.isFlee()) && (!cortegeAtt.isLock())) {
         FightQueue queue = new FightQueue();
         queue.setType(cortegeAtt.getObjectType());
         queue.setKey(cortege.intValue());
         queue.setSp(cortegeAtt.getSp() + rd.nextInt(10));
         this.fightqueue.add(queue);
       }
       cortegeAtt.clearLastdesHp();
     }
 
     sort(this.fightqueue);
 
     FightLogic.cortegesVsCortegesFight(this);
 
     init();
     return true;
   }
 
   public void init()
   {
     for (int i = 0; i < this.cortegeid.size(); i++) {
       int id = ((Integer)this.cortegeid.get(i)).intValue();
       FightAtt cortege = (FightAtt)this.corteges.get(Integer.valueOf(id));
       if (cortege == null) {
         this.cortegeid.remove(i);
         this.cortegeside.remove(i);
         i--;
       } else if (!cortege.isAlive()) {
         if (cortege.getRelive() > 0.0F) {
           int addhp = SanGuoUtil.floatToint(cortege.getMaxHp() * 0.1F * (cortege.getRelive() / 100.0F));
           cortege.increateHp(addhp);
         } else {
           this.cortegeAttack.remove(Integer.valueOf(id));
           this.cortegeid.remove(i);
           this.cortegeside.remove(i);
           this.corteges.remove(Integer.valueOf(id));
         }
         i--;
       } else if (cortege.isDelete()) {
         this.cortegeAttack.remove(Integer.valueOf(id));
         this.cortegeid.remove(i);
         this.cortegeside.remove(i);
         this.corteges.remove(Integer.valueOf(id));
         i--;
       }
     }
     this.playerAttack.clear();
     this.cortegeAttack.clear();
     this.fightqueue = null;
     this.fightqueueindex = null;
     this.fighting = false;
     setLastFightTime();
     if (this.bout > 99) {
       setForceOver(true);
     }
     if (isFigthboutOver()) {
       FightAtt att = getPlayer(this.leadPlayer1);
       if (this.bet > 0) {
         if ((att != null) && (att.isAlive()) && (!att.isFlee()))
         {
           TempLogic.userAddMoney(this.leadPlayer1, 2 * this.bet, 50, 0, 0);
           if (att != null) {
             FightLogs.addLogs(att, null, null, 31, 0, "", "attobject赢得赌注" + this.bet + "银两", 1);
             if (this.bet >= 10000)
               ChatLogic.sendWordChat(att.getName() + "在武神斗中赢得" + this.bet + "银两");
           }
         }
         else if (((att = getPlayer(this.leadPlayer2)) != null) && (att.isAlive()) && (!att.isFlee()))
         {
           TempLogic.userAddMoney(this.leadPlayer2, 2 * this.bet, 50, 0, 0);
           att = getPlayer(this.leadPlayer2);
           if (att != null) {
             FightLogs.addLogs(att, null, null, 31, 0, "", "attobject赢得赌注" + this.bet + "银两", 1);
             if (this.bet >= 10000) {
               ChatLogic.sendWordChat(att.getName() + "在武神斗中赢得" + this.bet + "银两");
             }
           }
         }
       }
     }
     addlogs();
   }
 
   public boolean isFigthboutOver()
   {
     return (isForceOver()) || (isSideFail());
   }
 
   public boolean isSideFail()
   {
     boolean a = true; boolean b = true;
     for (int i = 0; i < 2; i++) {
       a = true;
       b = true;
 
       for (Integer cortege : this.cortegeid) {
         FightAtt att = (FightAtt)this.corteges.get(cortege);
         if ((att != null) && (att.getObjectSide() == i) && (att.isAlive())) {
           b = false;
           break;
         }
       }
       if ((a) && (b)) {
         return true;
       }
     }
     return false;
   }
 
   public boolean setCortegeAttack(FightAtt cortege, int attObject, int attObjectType, int atttype, int attid) {
     if ((!this.fighting) && (!isFightend())) {
       if (cortege != null) {
         cortege.setAttObjectType(attObjectType);
         cortege.setAttObject(attObject);
         cortege.setAttType(atttype);
         cortege.setAttId(attid);
         this.cortegeAttack.put(Integer.valueOf(cortege.getRoleid()), Boolean.valueOf(true));
       }
 
       return startFighting();
     }
     return false;
   }
 
   public void checkTimeOut() {
     if ((getMarginTime() < 0L) && (!this.fighting) && (!isFightend())) {
       for (int i = 0; i < this.cortegeid.size(); i++) {
         int cortege = ((Integer)this.cortegeid.get(i)).intValue();
         FightAtt att = (FightAtt)this.corteges.get(Integer.valueOf(cortege));
         if ((att.isAlive()) && (!isCortegeAttack(att.getRoleid()))) {
           int id = getRandCortegeAttObject(att.getObjectSide());
           if (id > 0) {
             setCortegeAttack(att, id, 2, 1, 0);
           }
         }
       }
     }
     if (getMarginTime() < -5L)
       setForceOver(true);
   }
 
   public void setFastFightAttack(int roleid)
   {
   }
 
   public boolean isFightend()
   {
     return !isCortegeAlive();
   }
 
   public int getRandCortegeAttObject(int side) {
     for (Integer id : this.cortegeid) {
       FightAtt cortege = (FightAtt)this.corteges.get(id);
       if ((cortege.getObjectSide() != side) && (cortege.isAlive())) {
         return id.intValue();
       }
     }
     return -1;
   }
 
   public void addSortQueue()
   {
   }
 
   public boolean isMyTurn(int userid) {
     return false;
   }
 
   public boolean isNpcFail() {
     return false;
   }
   public void addNpc(FightAtt npc) {
   }
 
   public ArrayList getNpcs() {
     return null;
   }
 
   public boolean allowCatch() {
     return false;
   }
 
   public int gerRandAliveNpcIndex() {
     return -1;
   }
 
   public FightAtt getNpc(int index) {
     return null;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.CortegePk
 * JD-Core Version:    0.6.2
 */