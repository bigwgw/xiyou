 package com.game.xiyou.bean;
 
 import java.text.SimpleDateFormat;
 import java.util.Date;
 
 public class PawnBean
 {
   int role_id = 0;
   int thing_type = 0;
   int thing_id = 0;
   int gold = 0;
   String thing_name = "";
   int state = 0;
   int buy_roleid = 0;
   Date creation_date = new Date();
 
   public int getBuy_roleid()
   {
     return this.buy_roleid;
   }
   public void setBuy_roleid(int buy_roleid) {
     this.buy_roleid = buy_roleid;
   }
   public Date getCreation_date() {
     return this.creation_date;
   }
   public void setCreation_date(Date creation_date) {
     this.creation_date = creation_date;
   }
   public int getGold() {
     return this.gold;
   }
   public void setGold(int gold) {
     this.gold = gold;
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
   public int getThing_id() {
     return this.thing_id;
   }
   public void setThing_id(int thing_id) {
     this.thing_id = thing_id;
   }
   public String getThing_name() {
     return this.thing_name;
   }
   public void setThing_name(String thing_name) {
     this.thing_name = thing_name;
   }
   public int getThing_type() {
     return this.thing_type;
   }
   public void setThing_type(int thing_type) {
     this.thing_type = thing_type;
   }
 
   public String getDay()
   {
     SimpleDateFormat df = new SimpleDateFormat("dd日HH点mm分");
 
     return df.format(this.creation_date);
   }
 
   public String getTime()
   {
     SimpleDateFormat df = new SimpleDateFormat("HH:mm");
 
     return df.format(this.creation_date);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.PawnBean
 * JD-Core Version:    0.6.2
 */