 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class Official_Bean extends Role
 {
   int site_id = 0;
   int official = 0;
   String official_name = "";
   int exploit = 0;
   int parent = 0;
   int state = 0;
   Date creation_date = new Date();
   int c_count = 0;
 
   public Date getCreation_date()
   {
     return this.creation_date;
   }
   public void setCreation_date(Date creation_date) {
     this.creation_date = creation_date;
   }
   public int getExploit() {
     return this.exploit;
   }
   public void setExploit(int exploit) {
     this.exploit = exploit;
   }
   public int getOfficial() {
     return this.official;
   }
   public void setOfficial(int official) {
     this.official = official;
   }
   public int getParent() {
     return this.parent;
   }
   public void setParent(int parent) {
     this.parent = parent;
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
   public String getOfficial_name() {
     return this.official_name;
   }
   public void setOfficial_name(String official_name) {
     this.official_name = official_name;
   }
   public int getC_count() {
     return this.c_count;
   }
   public void setC_count(int c_count) {
     this.c_count = c_count;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.Official_Bean
 * JD-Core Version:    0.6.2
 */