 package com.game.xiyou.bean;
 
 public class Goods_Bean
 {
   private int id;
   private String name;
   private int price;
   private int level;
   private int type;
   private int buy_price;
   private int hs_price;
   private int add_hp;
   private int add_mp;
   private int add_hp_rate;
   private int add_mp_rate;
   private int state;
   private int weight;
   private String descr = "";
 
   private int point = 10;
   private int can_create = 1;
 
   private int pic = 0;
   private int att = 0;
 
   private int present = 0;
 
   public int getAdd_hp() {
     return this.add_hp;
   }
   public void setAdd_hp(int add_hp) {
     this.add_hp = add_hp;
   }
   public int getAdd_hp_rate() {
     return this.add_hp_rate;
   }
   public void setAdd_hp_rate(int add_hp_rate) {
     this.add_hp_rate = add_hp_rate;
   }
   public int getAdd_mp() {
     return this.add_mp;
   }
   public void setAdd_mp(int add_mp) {
     this.add_mp = add_mp;
   }
   public int getAdd_mp_rate() {
     return this.add_mp_rate;
   }
   public void setAdd_mp_rate(int add_mp_rate) {
     this.add_mp_rate = add_mp_rate;
   }
   public int getBuy_price() {
     return this.buy_price;
   }
   public void setBuy_price(int buy_price) {
     this.buy_price = buy_price;
   }
 
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public int getHs_price() {
     return this.hs_price;
   }
   public void setHs_price(int hs_price) {
     this.hs_price = hs_price;
   }
   public int getLevel() {
     return this.level;
   }
   public void setLevel(int level) {
     this.level = level;
   }
   public String getName() {
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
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
   public int getWeight() {
     return this.weight;
   }
   public void setWeight(int weight) {
     this.weight = weight;
   }
   public String getDescr() {
     return this.descr;
   }
   public void setDescr(String descr) {
     this.descr = descr;
   }
   public int getCan_create() {
     return this.can_create;
   }
   public void setCan_create(int can_create) {
     this.can_create = can_create;
   }
   public int getPoint() {
     return this.point;
   }
   public void setPoint(int point) {
     this.point = point;
   }
   public int getAtt() {
     return this.att;
   }
   public void setAtt(int att) {
     this.att = att;
   }
 
   public int getPic() {
     return this.pic;
   }
   public void setPic(int pic) {
     this.pic = pic;
   }
   public int getPresent() {
     return this.present;
   }
   public void setPresent(int present) {
     this.present = present;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.Goods_Bean
 * JD-Core Version:    0.6.2
 */