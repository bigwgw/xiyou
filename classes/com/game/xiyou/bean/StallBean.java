 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class StallBean
 {
   int thing_id = 0;
   int role_id = 0;
   String name = "";
   int state = 0;
   int type = 0;
   int thing_type = 0;
   int pv = 0;
   int money = 0;
   int single_money = 0;
   Date creation_date = new Date();
 
   StallThingBean[] things = new StallThingBean[5];
 
   String role_name = "";
   private int sex;
   private int roletype;
   private int lvl;
   private String header;
 
   public int getThing_id()
   {
     return this.thing_id;
   }
   public void setThing_id(int thingId) {
     this.thing_id = thingId;
   }
   public Date getCreation_date() {
     return this.creation_date;
   }
   public void setCreation_date(Date creation_date) {
     this.creation_date = creation_date;
   }
   public int getMoney() {
     return this.money;
   }
   public void setMoney(int money) {
     this.money = money;
   }
   public int getSingleMoney() {
     return this.single_money;
   }
   public void setSingleMoney(int money) {
     this.single_money = money;
   }
   public String getName() {
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
   }
   public int getPv() {
     return this.pv;
   }
   public void setPv(int pv) {
     this.pv = pv;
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
   public int getType() {
     return this.type;
   }
   public void setType(int type) {
     this.type = type;
   }
   public StallThingBean[] getThings() {
     return this.things;
   }
   public void setThings(StallThingBean[] things) {
     this.things = things;
   }
   public String getRole_name() {
     return this.role_name;
   }
 
   public int getSex() {
     return this.sex;
   }
 
   public int getRoletype() {
     return this.roletype;
   }
 
   public int getLvl() {
     return this.lvl;
   }
 
   public String getHeader() {
     return this.header;
   }
 
   public void setRole_name(String role_name) {
     this.role_name = role_name;
   }
 
   public void setSex(int sex) {
     this.sex = sex;
   }
 
   public void setRoletype(int roletype) {
     this.roletype = roletype;
   }
 
   public void setLvl(int lvl) {
     this.lvl = lvl;
   }
 
   public void setHeader(String header) {
     this.header = header;
   }
   public int getThing_type() {
     return this.thing_type;
   }
   public void setThing_type(int thingType) {
     this.thing_type = thingType;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.StallBean
 * JD-Core Version:    0.6.2
 */