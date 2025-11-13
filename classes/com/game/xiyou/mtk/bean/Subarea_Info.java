 package com.game.xiyou.mtk.bean;
 
 public class Subarea_Info
 {
   int id = 1;
   String name = "";
   String full_name = "";
   int style = 2;
   int state = 0;
   int mod_dstid;
   String descr = "";
 
   int ol_count = 0;
 
   int order_lvl = 10;
 
   int ol_limit = 1000;
   int r;
   int g;
   int b;
   String url;
 
   public String getUrl()
   {
     return this.url;
   }
   public void setUrl(String url) {
     this.url = url;
   }
   public int getMod_dstid() {
     return this.mod_dstid;
   }
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public String getName() {
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
   }
 
   public void setMod_dstid(int mod_dstid) {
     this.mod_dstid = mod_dstid;
   }
   public int getState() {
     return this.state;
   }
   public void setState(int state) {
     this.state = state;
   }
   public int getStyle() {
     return this.style;
   }
   public void setStyle(int style) {
     this.style = style;
   }
   public int getB() {
     return this.b;
   }
   public void setB(int b) {
     this.b = b;
   }
   public int getG() {
     return this.g;
   }
   public void setG(int g) {
     this.g = g;
   }
   public int getR() {
     return this.r;
   }
   public void setR(int r) {
     this.r = r;
   }
   public String getDescr() {
     return this.descr;
   }
   public void setDescr(String descr) {
     this.descr = descr;
   }
   public int getOl_count() {
     return this.ol_count;
   }
   public void setOl_count(int ol_count) {
     this.ol_count = ol_count;
   }
   public String getFull_name() {
     return this.full_name;
   }
   public void setFull_name(String full_name) {
     this.full_name = full_name;
   }
   public int getOrder_lvl() {
     return this.order_lvl;
   }
   public void setOrder_lvl(int order_lvl) {
     this.order_lvl = order_lvl;
   }
   public int getOl_limit() {
     return this.ol_limit;
   }
   public void setOl_limit(int ol_limit) {
     this.ol_limit = ol_limit;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.mtk.bean.Subarea_Info
 * JD-Core Version:    0.6.2
 */