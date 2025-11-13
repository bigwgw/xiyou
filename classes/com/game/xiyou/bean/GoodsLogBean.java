 package com.game.xiyou.bean;
 
 public class GoodsLogBean
 {
   private int user_id;
   private int goods_id;
   private String goods_name;
   private String name;
   private int count;
   private int type;
   private String creation_date;
 
   public String getCreation_date()
   {
     return this.creation_date;
   }
   public void setCreation_date(String creation_date) {
     this.creation_date = creation_date;
   }
   public int getCount() {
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
   public String getGoods_name() {
     return this.goods_name;
   }
   public void setGoods_name(String goods_name) {
     this.goods_name = goods_name;
   }
   public String getName() {
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GoodsLogBean
 * JD-Core Version:    0.6.2
 */