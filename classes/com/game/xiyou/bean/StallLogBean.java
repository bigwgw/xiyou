 package com.game.xiyou.bean;
 
 import java.text.SimpleDateFormat;
 import java.util.Date;
 
 public class StallLogBean
 {
   int sell_id;
   int buy_id;
   int thing_type;
   int thing_id;
   int money;
   int count;
   String buy_name;
   String thing_name;
   Date creation_date = new Date();
 
   public Date getCreation_date()
   {
     return this.creation_date;
   }
   public void setCreation_date(Date creation_date) {
     this.creation_date = creation_date;
   }
   public int getBuy_id() {
     return this.buy_id;
   }
   public void setBuy_id(int buy_id) {
     this.buy_id = buy_id;
   }
   public String getBuy_name() {
     return this.buy_name;
   }
   public void setBuy_name(String buy_name) {
     this.buy_name = buy_name;
   }
   public int getCount() {
     return this.count;
   }
   public void setCount(int count) {
     this.count = count;
   }
   public int getMoney() {
     return this.money;
   }
   public void setMoney(int money) {
     this.money = money;
   }
   public int getSell_id() {
     return this.sell_id;
   }
   public void setSell_id(int sell_id) {
     this.sell_id = sell_id;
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
 
   public String getTimeDateFormat()
   {
     SimpleDateFormat df = new SimpleDateFormat("dd日 HH:mm");
 
     return df.format(this.creation_date);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.StallLogBean
 * JD-Core Version:    0.6.2
 */