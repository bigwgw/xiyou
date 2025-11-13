 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class GoodsTradeBean
 {
   private int id;
   private String sell_roleid;
   private int sell_thing_id;
   private int sell_thing_type;
   private String sell_thing_name;
   private int sell_thing_num;
   private int sell_silver;
   private String sell_content;
   private int state;
   private String buy_roleid;
   private int buy_thing_id;
   private int buy_thing_type;
   private String buy_thing_name;
   private int buy_thing_num;
   private int buy_silver;
   private Date creation_date;
   private String update_date;
 
   public String getBuy_roleid()
   {
     return this.buy_roleid;
   }
   public void setBuy_roleid(String buy_roleid) {
     this.buy_roleid = buy_roleid;
   }
   public int getBuy_silver() {
     return this.buy_silver;
   }
   public void setBuy_silver(int buy_silver) {
     this.buy_silver = buy_silver;
   }
   public int getBuy_thing_id() {
     return this.buy_thing_id;
   }
   public void setBuy_thing_id(int buy_thing_id) {
     this.buy_thing_id = buy_thing_id;
   }
   public String getBuy_thing_name() {
     return this.buy_thing_name;
   }
   public void setBuy_thing_name(String buy_thing_name) {
     this.buy_thing_name = buy_thing_name;
   }
   public int getBuy_thing_num() {
     return this.buy_thing_num;
   }
   public void setBuy_thing_num(int buy_thing_num) {
     this.buy_thing_num = buy_thing_num;
   }
   public int getBuy_thing_type() {
     return this.buy_thing_type;
   }
   public void setBuy_thing_type(int buy_thing_type) {
     this.buy_thing_type = buy_thing_type;
   }
   public Date getCreation_date() {
     return this.creation_date;
   }
   public void setCreation_date(Date creation_date) {
     this.creation_date = creation_date;
   }
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public String getSell_roleid() {
     return this.sell_roleid;
   }
   public void setSell_roleid(String sell_roleid) {
     this.sell_roleid = sell_roleid;
   }
   public int getSell_silver() {
     return this.sell_silver;
   }
   public void setSell_silver(int sell_silver) {
     this.sell_silver = sell_silver;
   }
   public int getSell_thing_id() {
     return this.sell_thing_id;
   }
   public void setSell_thing_id(int sell_thing_id) {
     this.sell_thing_id = sell_thing_id;
   }
   public String getSell_thing_name() {
     return this.sell_thing_name;
   }
   public void setSell_thing_name(String sell_thing_name) {
     this.sell_thing_name = sell_thing_name;
   }
   public int getSell_thing_num() {
     return this.sell_thing_num;
   }
   public void setSell_thing_num(int sell_thing_num) {
     this.sell_thing_num = sell_thing_num;
   }
   public int getSell_thing_type() {
     return this.sell_thing_type;
   }
   public void setSell_thing_type(int sell_thing_type) {
     this.sell_thing_type = sell_thing_type;
   }
   public int getState() {
     return this.state;
   }
   public void setState(int state) {
     this.state = state;
   }
   public String getUpdate_date() {
     return this.update_date;
   }
   public void setUpdate_date(String update_date) {
     this.update_date = update_date;
   }
   public String getSell_content() {
     return this.sell_content;
   }
   public void setSell_content(String sell_content) {
     this.sell_content = sell_content;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GoodsTradeBean
 * JD-Core Version:    0.6.2
 */