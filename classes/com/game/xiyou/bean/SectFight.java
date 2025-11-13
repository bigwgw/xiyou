 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class SectFight
 {
   private int id;
   private int state;
   private Date applytime;
   private Date firstfighttime;
   private Date secondfighttime;
   private Date finalfighttime;
   private int turnid;
 
   public int getId()
   {
     return this.id;
   }
 
   public int getState() {
     return this.state;
   }
 
   public Date getApplytime() {
     return this.applytime;
   }
 
   public Date getFirstfighttime() {
     return this.firstfighttime;
   }
 
   public Date getSecondfighttime() {
     return this.secondfighttime;
   }
 
   public Date getFinalfighttime() {
     return this.finalfighttime;
   }
 
   public int getTurnid() {
     return this.turnid;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 
   public void setApplytime(Date applytime) {
     this.applytime = applytime;
   }
 
   public void setFirstfighttime(Date firstfighttime) {
     this.firstfighttime = firstfighttime;
   }
 
   public void setSecondfighttime(Date secondfighttime) {
     this.secondfighttime = secondfighttime;
   }
 
   public void setFinalfighttime(Date finalfighttime) {
     this.finalfighttime = finalfighttime;
   }
 
   public void setTurnid(int turnid) {
     this.turnid = turnid;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.SectFight
 * JD-Core Version:    0.6.2
 */