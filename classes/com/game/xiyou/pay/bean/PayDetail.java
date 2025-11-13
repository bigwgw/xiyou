 package com.game.xiyou.pay.bean;
 
 public class PayDetail
 {
   private long id;
   private int userid;
   private int money;
   private int rmb;
   private int paytype;
   private String trxid;
   private String cardnum;
   private String cardpasswrod;
   private int state;
   private int display;
   private String creation_date;
   private String phone;
   private int cid;
   private String name;
   private String main_userid;
 
   public String getName()
   {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public int getCid() {
     return this.cid;
   }
 
   public void setCid(int cid) {
     this.cid = cid;
   }
 
   public long getId() {
     return this.id;
   }
 
   public int getUserid() {
     return this.userid;
   }
 
   public int getMoney() {
     return this.money;
   }
 
   public int getRmb() {
     return this.rmb;
   }
 
   public int getPaytype() {
     return this.paytype;
   }
 
   public String getTrxid() {
     return this.trxid;
   }
 
   public String getCardnum() {
     return this.cardnum;
   }
 
   public String getCardpasswrod() {
     return this.cardpasswrod;
   }
 
   public int getState() {
     return this.state;
   }
 
   public int getDisplay() {
     return this.display;
   }
 
   public String getCreation_date() {
     return this.creation_date;
   }
 
   public String getPhone()
   {
     return this.phone;
   }
 
   public void setId(long id) {
     this.id = id;
   }
 
   public void setUserid(int userid) {
     this.userid = userid;
   }
 
   public void setMoney(int money) {
     this.money = money;
   }
 
   public void setRmb(int rmb) {
     this.rmb = rmb;
   }
 
   public void setPaytype(int paytype) {
     this.paytype = paytype;
   }
 
   public void setTrxid(String trxid) {
     this.trxid = trxid;
   }
 
   public void setCardnum(String cardnum) {
     this.cardnum = cardnum;
   }
 
   public void setCardpasswrod(String cardpasswrod) {
     this.cardpasswrod = cardpasswrod;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 
   public void setDisplay(int display) {
     this.display = display;
   }
 
   public void setCreation_date(String creation_date) {
     this.creation_date = creation_date;
   }
 
   public void setPhone(String phone)
   {
     this.phone = phone;
   }
 
   public String getMain_userid() {
     return this.main_userid;
   }
 
   public void setMain_userid(String mainUserid) {
     this.main_userid = mainUserid;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.pay.bean.PayDetail
 * JD-Core Version:    0.6.2
 */