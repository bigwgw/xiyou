 package com.game.xiyou.bean;
 
 import java.text.SimpleDateFormat;
 import java.util.Date;
 
 public class MyAuctionBean extends AuctionBean
 {
   int cj_price = 0;
   int cj_user = 0;
   int cj_state = 0;
   Date cj_date = new Date();
 
   public Date getCj_date()
   {
     return this.cj_date;
   }
   public void setCj_date(Date cj_date) {
     this.cj_date = cj_date;
   }
   public int getCj_price() {
     return this.cj_price;
   }
   public void setCj_price(int cj_price) {
     this.cj_price = cj_price;
   }
   public int getCj_state() {
     return this.cj_state;
   }
   public void setCj_state(int cj_state) {
     this.cj_state = cj_state;
   }
   public int getCj_user() {
     return this.cj_user;
   }
   public void setCj_user(int cj_user) {
     this.cj_user = cj_user;
   }
 
   public String getCJ_TimeDateFormat()
   {
     SimpleDateFormat df = new SimpleDateFormat("M月d日 H:m");
 
     return df.format(this.cj_date);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.MyAuctionBean
 * JD-Core Version:    0.6.2
 */