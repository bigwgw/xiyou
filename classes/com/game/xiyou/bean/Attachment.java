 package com.game.xiyou.bean;
 
 public class Attachment
 {
   private int thingtype;
   private int thingid;
   private int num;
   private String name;
   private int money;
   private int state;
   private int mailid;
   private int f_uid;
   private int t_uid;
 
   public Attachment()
   {
   }
 
   public Attachment(int thingtype, int thingid, int num, String name, int money)
   {
     this.thingtype = thingtype;
     this.thingid = thingid;
     this.num = num;
     this.name = name;
     this.money = money;
   }
 
   public int getThingtype()
   {
     return this.thingtype;
   }
 
   public int getThingid() {
     return this.thingid;
   }
 
   public int getNum() {
     return this.num;
   }
 
   public String getName() {
     return this.name;
   }
 
   public int getMoney() {
     return this.money;
   }
 
   public int getState() {
     return this.state;
   }
 
   public int getMailid() {
     return this.mailid;
   }
 
   public int getF_uid() {
     return this.f_uid;
   }
 
   public int getT_uid() {
     return this.t_uid;
   }
 
   public void setThingtype(int thingtype)
   {
     this.thingtype = thingtype;
   }
 
   public void setThingid(int thingid) {
     this.thingid = thingid;
   }
 
   public void setNum(int num) {
     this.num = num;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public void setMoney(int money) {
     this.money = money;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 
   public void setMailid(int mailid) {
     this.mailid = mailid;
   }
 
   public void setF_uid(int f_uid) {
     this.f_uid = f_uid;
   }
 
   public void setT_uid(int t_uid) {
     this.t_uid = t_uid;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.Attachment
 * JD-Core Version:    0.6.2
 */