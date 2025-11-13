 package com.game.xiyou.bean;
 
 public class TacticsProfile
 {
   private int tacticsid;
   private int attType;
   private int attId;
   private int id;
 
   public TacticsProfile()
   {
   }
 
   public TacticsProfile(int atttype, int attid)
   {
     this.attType = atttype;
     this.attId = attid;
   }
 
   public int getTacticsid() {
     return this.tacticsid;
   }
 
   public int getAttType() {
     return this.attType;
   }
 
   public int getAttId() {
     return this.attId;
   }
 
   public int getId() {
     return this.id;
   }
 
   public void setTacticsid(int tacticsid) {
     this.tacticsid = tacticsid;
   }
 
   public void setAttType(int attType) {
     this.attType = attType;
   }
 
   public void setAttId(int attId) {
     this.attId = attId;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.TacticsProfile
 * JD-Core Version:    0.6.2
 */