 package com.game.xiyou.bean;
 
 public class AttPointTemp
 {
   private int ap_p;
   private int sp_p;
   private int hp_p;
   private int mp_p;
   private int assignP;
   private int allP;
 
   public AttPointTemp(int allP)
   {
     this.allP = allP;
   }
 
   public int getAp_p() {
     return this.ap_p;
   }
 
   public int getSp_p() {
     return this.sp_p;
   }
 
   public int getHp_p() {
     return this.hp_p;
   }
 
   public int getMp_p() {
     return this.mp_p;
   }
 
   public int getAssignP() {
     return this.assignP;
   }
 
   public void addAp_p(int ap_p) {
     if (this.assignP + ap_p <= this.allP) {
       this.ap_p += ap_p;
       this.assignP += ap_p;
     }
   }
 
   public void addSp_p(int sp_p) {
     if (this.assignP + sp_p <= this.allP) {
       this.sp_p += sp_p;
       this.assignP += sp_p;
     }
   }
 
   public void addHp_p(int hp_p) {
     if (this.assignP + hp_p <= this.allP) {
       this.hp_p += hp_p;
       this.assignP += hp_p;
     }
   }
 
   public void addMp_p(int mp_p) {
     if (this.assignP + mp_p <= this.allP) {
       this.mp_p += mp_p;
       this.assignP += mp_p;
     }
   }
 
   public void descAp_p(int ap_p) {
     if (this.ap_p >= ap_p) {
       this.ap_p -= ap_p;
       this.assignP -= ap_p;
     }
   }
 
   public void descSp_p(int sp_p) {
     if (this.sp_p >= sp_p) {
       this.sp_p -= sp_p;
       this.assignP -= sp_p;
     }
   }
 
   public void descHp_p(int hp_p) {
     if (this.hp_p >= hp_p) {
       this.hp_p -= hp_p;
       this.assignP -= hp_p;
     }
   }
 
   public void descMp_p(int mp_p) {
     if (this.mp_p >= mp_p) {
       this.mp_p -= mp_p;
       this.assignP -= mp_p;
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.AttPointTemp
 * JD-Core Version:    0.6.2
 */