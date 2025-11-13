 package com.game.xiyou.bean;
 
 public class PriPointTemp
 {
   private int ap_p;
   private int sp_p;
   private int hp_p;
   private int mp_p;
   private int left_p;
   private int change_lvl;
   private int real_lvl;
   private float change_czl;
   private float real_czl;
 
   public PriPointTemp(int ap_p, int sp_p, int hp_p, int mp_p, int left_p, int change_lvl, int real_lvl, float change_czl, float real_czl)
   {
     this.ap_p = ap_p;
     this.sp_p = sp_p;
     this.hp_p = hp_p;
     this.mp_p = mp_p;
     this.left_p = left_p;
     this.change_lvl = change_lvl;
     this.real_lvl = real_lvl;
     this.change_czl = change_czl;
     this.real_czl = real_czl;
   }
 
   public float getChange_czl() {
     return this.change_czl;
   }
 
   public float getReal_czl() {
     return this.real_czl;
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
 
   public int getLeftP() {
     return this.left_p;
   }
 
   public int getChangeLvlP() {
     return this.change_lvl;
   }
 
   public void addAp_p(int ap_p)
   {
     if (this.left_p - ap_p >= 0) {
       this.ap_p += ap_p;
       this.left_p -= ap_p;
     } else {
       this.ap_p += this.left_p;
       this.left_p = 0;
     }
   }
 
   public void addSp_p(int sp_p) {
     if (this.left_p - sp_p >= 0) {
       this.sp_p += sp_p;
       this.left_p -= sp_p;
     } else {
       this.sp_p += this.left_p;
       this.left_p = 0;
     }
   }
 
   public void addHp_p(int hp_p) {
     if (this.left_p - hp_p >= 0) {
       this.hp_p += hp_p;
       this.left_p -= hp_p;
     } else {
       this.hp_p += this.left_p;
       this.left_p = 0;
     }
   }
 
   public void addMp_p(int mp_p) {
     if (this.left_p - mp_p >= 0) {
       this.mp_p += mp_p;
       this.left_p -= mp_p;
     } else {
       this.mp_p += this.left_p;
       this.left_p = 0;
     }
   }
 
   public void addlvl_p(int lvl_p) {
     this.ap_p += lvl_p;
     this.sp_p += lvl_p;
     this.hp_p += lvl_p;
     this.mp_p += lvl_p;
     this.left_p += lvl_p * 4;
     this.change_lvl += lvl_p;
   }
 
   public void addczl_p(float czl) {
     this.change_czl += czl;
   }
 
   public void descczl_p(float czl) {
     this.change_czl -= czl;
   }
 
   public void descAp_p(int ap_p)
   {
     if (this.ap_p - ap_p >= this.real_lvl + this.change_lvl) {
       this.ap_p -= ap_p;
       this.left_p += ap_p;
     } else {
       this.left_p += this.ap_p - (this.real_lvl + this.change_lvl);
       this.ap_p = (this.real_lvl + this.change_lvl);
     }
   }
 
   public void descSp_p(int sp_p) {
     if (this.sp_p - sp_p >= this.real_lvl + this.change_lvl) {
       this.sp_p -= sp_p;
       this.left_p += sp_p;
     } else {
       this.left_p += this.sp_p - (this.real_lvl + this.change_lvl);
       this.sp_p = (this.real_lvl + this.change_lvl);
     }
   }
 
   public void descHp_p(int hp_p) {
     if (this.hp_p - hp_p >= this.real_lvl + this.change_lvl) {
       this.hp_p -= hp_p;
       this.left_p += hp_p;
     } else {
       this.left_p += this.hp_p - (this.real_lvl + this.change_lvl);
       this.hp_p = (this.real_lvl + this.change_lvl);
     }
   }
 
   public void descMp_p(int mp_p) {
     if (this.mp_p - mp_p >= this.real_lvl + this.change_lvl) {
       this.mp_p -= mp_p;
       this.left_p += mp_p;
     } else {
       this.left_p += this.mp_p - (this.real_lvl + this.change_lvl);
       this.mp_p = (this.real_lvl + this.change_lvl);
     }
   }
 
   public void desclvl_p(int lvl_p)
   {
     if (this.left_p - lvl_p * 4 >= 0) {
       this.left_p -= lvl_p * 4;
       this.ap_p -= lvl_p;
       this.hp_p -= lvl_p;
       this.mp_p -= lvl_p;
       this.sp_p -= lvl_p;
       this.change_lvl -= lvl_p;
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.PriPointTemp
 * JD-Core Version:    0.6.2
 */