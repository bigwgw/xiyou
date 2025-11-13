 package com.game.xiyou.bean;
 
 public class ReligionBet
 {
   private int id;
   private int lid;
   private int role_id;
   private int religionA_id;
   private int religionB_id;
   private int bonus;
   private int Abet;
   private int Bbet;
   private int state;
   private double Aodds;
   private double Bodds;
 
   public ReligionBet()
   {
   }
 
   public ReligionBet(int id, int lid, int role_id, int religionA_id, int religionB_id, int bonus, int abet, int bbet, int state, double aodds, double bodds)
   {
     this.id = id;
     this.lid = lid;
     this.role_id = role_id;
     this.religionA_id = religionA_id;
     this.religionB_id = religionB_id;
     this.bonus = bonus;
     this.Abet = abet;
     this.Bbet = bbet;
     this.state = state;
     this.Aodds = aodds;
     this.Bodds = bodds;
   }
 
   public int getAbet() {
     return this.Abet;
   }
 
   public void setAbet(int abet) {
     this.Abet = abet;
   }
 
   public double getAodds() {
     return this.Aodds;
   }
 
   public void setAodds(double aodds) {
     this.Aodds = aodds;
   }
 
   public int getBbet() {
     return this.Bbet;
   }
 
   public void setBbet(int bbet) {
     this.Bbet = bbet;
   }
 
   public double getBodds() {
     return this.Bodds;
   }
 
   public void setBodds(double bodds) {
     this.Bodds = bodds;
   }
 
   public int getBonus() {
     return this.bonus;
   }
 
   public void setBonus(int bonus) {
     this.bonus = bonus;
   }
 
   public int getId() {
     return this.id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public int getLid() {
     return this.lid;
   }
 
   public void setLid(int lid) {
     this.lid = lid;
   }
 
   public int getReligionA_id() {
     return this.religionA_id;
   }
 
   public void setReligionA_id(int religionA_id) {
     this.religionA_id = religionA_id;
   }
 
   public int getReligionB_id() {
     return this.religionB_id;
   }
 
   public void setReligionB_id(int religionB_id) {
     this.religionB_id = religionB_id;
   }
 
   public int getRole_id() {
     return this.role_id;
   }
 
   public void setRole_id(int role_id) {
     this.role_id = role_id;
   }
 
   public int getState() {
     return this.state;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.ReligionBet
 * JD-Core Version:    0.6.2
 */