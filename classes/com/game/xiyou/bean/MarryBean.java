 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class MarryBean
 {
   int user_id;
   int marry_user_id;
   int site_id;
   Date creation_date = new Date();
   int state = 0;
 
   String user_name = "";
   String marry_user_name = "";
 
   public Date getCreation_date()
   {
     return this.creation_date;
   }
   public void setCreation_date(Date creation_date) {
     this.creation_date = creation_date;
   }
   public int getMarry_user_id() {
     return this.marry_user_id;
   }
   public void setMarry_user_id(int marry_user_id) {
     this.marry_user_id = marry_user_id;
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
   public String getMarry_user_name() {
     return this.marry_user_name;
   }
   public void setMarry_user_name(String marry_user_name) {
     this.marry_user_name = marry_user_name;
   }
   public String getUser_name() {
     return this.user_name;
   }
   public void setUser_name(String user_name) {
     this.user_name = user_name;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.MarryBean
 * JD-Core Version:    0.6.2
 */