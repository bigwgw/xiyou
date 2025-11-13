 package com.game.xiyou.bean;
 
 import java.text.SimpleDateFormat;
 import java.util.Date;
 
 public class GameChiBiRole
 {
   private int wagerId;
   private int roleId;
   private int rndNum;
   private int side;
   private int gold;
   private int silver;
   private int bonusSilver;
   private int bonusGold;
   private int award;
   private Date creation_time = new Date();
 
   public int getWagerId()
   {
     return this.wagerId;
   }
 
   public void setWagerId(int wagerId)
   {
     this.wagerId = wagerId;
   }
 
   public int getRoleId()
   {
     return this.roleId;
   }
 
   public void setRoleId(int roleId)
   {
     this.roleId = roleId;
   }
 
   public int getRndNum()
   {
     return this.rndNum;
   }
 
   public void setRndNum(int rndNum)
   {
     this.rndNum = rndNum;
   }
 
   public int getSide()
   {
     return this.side;
   }
 
   public void setSide(int side)
   {
     this.side = side;
   }
 
   public int getSilver()
   {
     return this.silver;
   }
 
   public void setSilver(int silver) {
     this.silver = silver;
   }
   
   public int getGold()
   {
     return this.gold;
   }
 
   public void setGold(int gold) {
     this.gold = gold;
   }
 
   public int getBonusSilver() {
     return this.bonusSilver;
   }
 
   public void setBonusSilver(int bonusSilver) {
     this.bonusSilver = bonusSilver;
   }
   public int getBonusGold() {
	     return this.bonusGold;
   }
	 
   public void setBonusGold(int bonusGold) {
	     this.bonusGold = bonusGold;
   }
   public int getAward()
   {
     return this.award;
   }
 
   public void setAward(int award) {
     this.award = award;
   }
 
   public String getCreation_date()
   {
     SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
     return df.format(this.creation_time);
   }
 
   public void setCreation_date(Date creationDate) {
     this.creation_time = creationDate;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GameChiBiRole
 * JD-Core Version:    0.6.2
 */