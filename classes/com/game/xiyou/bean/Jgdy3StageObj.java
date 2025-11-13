 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class Jgdy3StageObj
 {
   private int dahan_sect;
   private int yizhou_sect;
   private Date fight_date;
   private int deputy_dahan_sect;
   private int winersect;
 
   public boolean isDaHan(int sectid)
   {
     return (sectid == this.dahan_sect) || (sectid == this.deputy_dahan_sect);
   }
 
   public int getDahan_sect()
   {
     return this.dahan_sect;
   }
 
   public int getYizhou_sect()
   {
     return this.yizhou_sect;
   }
 
   public Date getFight_date() {
     return this.fight_date;
   }
 
   public int getDeputy_dahan_sect() {
     return this.deputy_dahan_sect;
   }
 
   public int getWinersect() {
     return this.winersect;
   }
 
   public void setDahan_sect(int dahan_sect)
   {
     this.dahan_sect = dahan_sect;
   }
 
   public void setYizhou_sect(int yizhou_sect)
   {
     this.yizhou_sect = yizhou_sect;
   }
 
   public void setFight_date(Date fight_date) {
     this.fight_date = fight_date;
   }
 
   public void setDeputy_dahan_sect(int deputy_dahan_sect) {
     this.deputy_dahan_sect = deputy_dahan_sect;
   }
 
   public void setWinersect(int winersect) {
     this.winersect = winersect;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.Jgdy3StageObj
 * JD-Core Version:    0.6.2
 */