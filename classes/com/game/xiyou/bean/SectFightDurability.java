 package com.game.xiyou.bean;
 
 public class SectFightDurability
 {
   private int cm;
   private int qz;
   private String attacker;
   private boolean cmAlreadyAttack;
   private boolean qzAlreadyAttack;
   private int tempCm;
   private int tempQz;
   boolean f;
   boolean b;
   private boolean entered;
   private boolean alreadyEnter;
 
   public SectFightDurability(int cm, int qz)
   {
     this.cm = cm;
     this.qz = qz;
     this.tempCm = cm;
     this.tempQz = qz;
   }
 
   public boolean checkCmPercent()
   {
     if ((!this.f) && (this.cm > 0) && (this.cm < this.tempCm * 0.2F)) {
       this.f = true;
       return true;
     }
     return false;
   }
 
   public boolean checkQzPercent()
   {
     if ((!this.b) && (this.qz > 0) && (this.qz < this.tempQz * 0.2F)) {
       this.b = true;
       return true;
     }
     return false;
   }
 
   public int getCm()
   {
     return this.cm;
   }
 
   public int getQz() {
     return this.qz;
   }
 
   public String getAttacker() {
     return this.attacker;
   }
 
   public boolean isCmAlreadyAttack()
   {
     return this.cmAlreadyAttack;
   }
 
   public boolean isQzAlreadyAttack() {
     return this.qzAlreadyAttack;
   }
 
   public boolean isEntered()
   {
     return this.entered;
   }
 
   public boolean isAlreadyEnter() {
     return this.alreadyEnter;
   }
 
   public void desCm(int v) {
     this.cm -= v;
     if (this.cm <= 0)
       this.cm = 0;
   }
 
   public void desQz(int v)
   {
     this.qz -= v;
     if (this.qz <= 0)
       this.qz = 0;
   }
 
   public void setAttacker(String attacker)
   {
     this.attacker = attacker;
   }
 
   public void setCmAlreadyAttack(boolean cmAlreadyAttack)
   {
     this.cmAlreadyAttack = cmAlreadyAttack;
   }
 
   public void setQzAlreadyAttack(boolean qzAlreadyAttack) {
     this.qzAlreadyAttack = qzAlreadyAttack;
   }
 
   public void setEntered(boolean entered)
   {
     this.entered = entered;
   }
 
   public void setAlreadyEnter(boolean alreadyEnter) {
     this.alreadyEnter = alreadyEnter;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.SectFightDurability
 * JD-Core Version:    0.6.2
 */