 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class GM_Mail_Bean
 {
   int id = 0;
   int to_id = 0;
   String to_name = "";
 
   int from_id = 0;
   String from_name = "";
 
   Date creation_date = new Date();
 
   String body = "";
 
   int state = 0;
 
   int thing_type = 0;
 
   int thing_id = 0;
 
   String thing_name = "";
 
   int num = 0;
 
   int money = 0;
 
   public String getBody()
   {
     return this.body;
   }
 
   public void setBody(String body) {
     this.body = body;
   }
 
   public Date getCreation_date() {
     return this.creation_date;
   }
 
   public void setCreation_date(Date creation_date) {
     this.creation_date = creation_date;
   }
 
   public int getFrom_id() {
     return this.from_id;
   }
 
   public void setFrom_id(int from_id) {
     this.from_id = from_id;
   }
 
   public String getFrom_name() {
     return this.from_name;
   }
 
   public void setFrom_name(String from_name) {
     this.from_name = from_name;
   }
 
   public int getId() {
     return this.id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public int getMoney() {
     return this.money;
   }
 
   public void setMoney(int money) {
     this.money = money;
   }
 
   public int getNum() {
     return this.num;
   }
 
   public void setNum(int num) {
     this.num = num;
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
 
   public String getThing_name()
   {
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
 
   public int getTo_id() {
     return this.to_id;
   }
 
   public void setTo_id(int to_id) {
     this.to_id = to_id;
   }
 
   public String getTo_name() {
     return this.to_name;
   }
 
   public void setTo_name(String to_name) {
     this.to_name = to_name;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GM_Mail_Bean
 * JD-Core Version:    0.6.2
 */