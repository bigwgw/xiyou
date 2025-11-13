 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class User_gold_volume
 {
   private int state;
   private int roleid;
   private int gold;
   private Date add_date;
 
   public int getState()
   {
     return this.state;
   }
   public void setState(int state) {
     this.state = state;
   }
   public int getGold() {
     return this.gold;
   }
   public void setGold(int gold) {
     this.gold = gold;
   }
   public Date getAdd_date() {
     return this.add_date;
   }
   public void setAdd_date(Date addDate) {
     this.add_date = addDate;
   }
   public int getRoleid() {
     return this.roleid;
   }
   public void setRoleid(int roleid) {
     this.roleid = roleid;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.User_gold_volume
 * JD-Core Version:    0.6.2
 */