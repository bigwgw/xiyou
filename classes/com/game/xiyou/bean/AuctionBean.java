 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class AuctionBean
 {
   int id = 0;
   Date end_time = new Date();
   int type = 3;
   int price = 0;
 
   int user_id = 0;
   int top_price = 0;
 
   int cortege_id = 0;
 
   int state = 0;
 
   public Date getEnd_time() {
     return this.end_time;
   }
 
   public void setEnd_time(Date end_time) {
     this.end_time = end_time;
   }
 
   public int getId() {
     return this.id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public int getPrice() {
     return this.price;
   }
 
   public void setPrice(int price) {
     this.price = price;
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
 
   public int getUser_id() {
     return this.user_id;
   }
 
   public void setUser_id(int user_id) {
     this.user_id = user_id;
   }
 
   public int getCortege_id() {
     return this.cortege_id;
   }
 
   public void setCortege_id(int cortege_id) {
     this.cortege_id = cortege_id;
   }
 
   public int getTop_price() {
     return this.top_price;
   }
 
   public void setTop_price(int top_price) {
     this.top_price = top_price;
   }
 
   public String getJSTime_Str()
   {
     int t = (int)(this.end_time.getTime() - new Date().getTime()) / 1000 / 60;
     int h = t / 60;
     int m = t % 60;
 
     return h + "小时" + m + "分";
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.AuctionBean
 * JD-Core Version:    0.6.2
 */