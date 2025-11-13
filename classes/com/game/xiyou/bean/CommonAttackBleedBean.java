 package com.game.xiyou.bean;
 
 public class CommonAttackBleedBean
 {
   private int hurtHp;
   private int lastBout;
   private int doneBoutCount;
 
   public CommonAttackBleedBean(int hurtHp, int lastBout)
   {
     this.doneBoutCount = 1;
     this.hurtHp = hurtHp;
     this.lastBout = lastBout;
   }
 
   public void increateDoneBoutCount() {
     this.doneBoutCount += 1;
   }
 
   public int getHurtHp() {
     return this.hurtHp;
   }
 
   public int getLastBout()
   {
     return this.lastBout;
   }
 
   public int getDoneBoutCount() {
     return this.doneBoutCount;
   }
 
   public void setHurtHp(int hurtHp)
   {
     this.hurtHp = hurtHp;
   }
 
   public void setLastBout(int lastBout)
   {
     this.lastBout = lastBout;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.CommonAttackBleedBean
 * JD-Core Version:    0.6.2
 */