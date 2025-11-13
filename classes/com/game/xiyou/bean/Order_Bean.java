 package com.game.xiyou.bean;
 
 import java.text.SimpleDateFormat;
 import java.util.Date;
 
 public class Order_Bean
 {
   int id = 0;
   int order_id = 0;
   int user_id = 0;
   int site_id = 0;
   int goods_id = 0;
   int count = 0;
   int price = 0;
   int state = 0;
   int cj_count = 0;
   int day = 0;
   int can_cancel = 0;
 
   String goods_name = "";
 
   int shop_type = 0;
 
   Date creation_date = new Date();
 
   public int getCount()
   {
     return this.count;
   }
   public void setCount(int count) {
     this.count = count;
   }
   public int getGoods_id() {
     return this.goods_id;
   }
   public void setGoods_id(int goods_id) {
     this.goods_id = goods_id;
   }
   public int getOrder_id() {
     return this.order_id;
   }
   public void setOrder_id(int order_id) {
     this.order_id = order_id;
   }
   public int getPrice() {
     return this.price;
   }
   public void setPrice(int price) {
     this.price = price;
   }
 
   public int getSite_id() {
     return this.site_id;
   }
   public void setSite_id(int site_id) {
     this.site_id = site_id;
   }
   public int getState() {
     return this.state;
   }
   public void setState(int state) {
     this.state = state;
   }
   public int getUser_id() {
     return this.user_id;
   }
   public void setUser_id(int user_id) {
     this.user_id = user_id;
   }
 
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
 
   public void setDay(int day) {
     this.day = day;
   }
   public int getCj_count() {
     return this.cj_count;
   }
   public void setCj_count(int cj_count) {
     this.cj_count = cj_count;
   }
   public int getCan_cancel() {
     return this.can_cancel;
   }
   public void setCan_cancel(int can_cancel) {
     this.can_cancel = can_cancel;
   }
   public String getGoods_name() {
     return this.goods_name;
   }
   public void setGoods_name(String goods_name) {
     this.goods_name = goods_name;
   }
   public int getShop_type() {
     return this.shop_type;
   }
   public void setShop_type(int shop_type) {
     this.shop_type = shop_type;
   }
   public Date getCreation_date() {
     return this.creation_date;
   }
   public void setCreation_date(Date creation_date) {
     this.creation_date = creation_date;
   }
 
   public int getDay()
   {
     SimpleDateFormat df = new SimpleDateFormat("dd");
 
     return Integer.parseInt(df.format(this.creation_date));
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.Order_Bean
 * JD-Core Version:    0.6.2
 */