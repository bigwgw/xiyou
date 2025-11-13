 package com.game.xiyou.bean;
 
 import java.text.SimpleDateFormat;
 import java.util.Date;
 
 public class OrderBargainBean
 {
   int buy_order_id = 0;
   int sell_order_id = 0;
   int goods_id = 0;
   int count = 0;
   Date creation_date = new Date();
   int site_id = 0;
   int price = 0;
   int sell_user_id = 0;
   int buy_user_id = 0;
 
   public int getBuy_order_id()
   {
     return this.buy_order_id;
   }
   public void setBuy_order_id(int buy_order_id) {
     this.buy_order_id = buy_order_id;
   }
   public int getCount() {
     return this.count;
   }
   public void setCount(int count) {
     this.count = count;
   }
   public Date getCreation_date() {
     return this.creation_date;
   }
   public void setCreation_date(Date creation_date) {
     this.creation_date = creation_date;
   }
   public int getGoods_id() {
     return this.goods_id;
   }
   public void setGoods_id(int goods_id) {
     this.goods_id = goods_id;
   }
   public int getPrice() {
     return this.price;
   }
   public void setPrice(int price) {
     this.price = price;
   }
   public int getSell_order_id() {
     return this.sell_order_id;
   }
   public void setSell_order_id(int sell_order_id) {
     this.sell_order_id = sell_order_id;
   }
   public int getSite_id() {
     return this.site_id;
   }
   public void setSite_id(int site_id) {
     this.site_id = site_id;
   }
 
   public String getTimeDateFormat()
   {
     SimpleDateFormat df = new SimpleDateFormat("dd日 HH:mm");
 
     return df.format(this.creation_date);
   }
   public int getBuy_user_id() {
     return this.buy_user_id;
   }
   public void setBuy_user_id(int buy_user_id) {
     this.buy_user_id = buy_user_id;
   }
   public int getSell_user_id() {
     return this.sell_user_id;
   }
   public void setSell_user_id(int sell_user_id) {
     this.sell_user_id = sell_user_id;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.OrderBargainBean
 * JD-Core Version:    0.6.2
 */