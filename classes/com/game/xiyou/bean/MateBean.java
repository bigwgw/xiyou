 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class MateBean
 {
   int mate_id = 0;
   int state = 0;
   int site = 0;
   int createUser = 0;
   String createUser_Name = "";
 
   Date creation_date = new Date();
   int use_goods_type;
 
   public int getMate_id()
   {
     return this.mate_id;
   }
   public void setMate_id(int mate_id) {
     this.mate_id = mate_id;
   }
   public int getSite() {
     return this.site;
   }
   public void setSite(int site) {
     this.site = site;
   }
   public int getState() {
     return this.state;
   }
   public void setState(int state) {
     this.state = state;
   }
 
   public int getCreateUser() {
     return this.createUser;
   }
   public void setCreateUser(int createUser) {
     this.createUser = createUser;
   }
   public Date getCreation_date() {
     return this.creation_date;
   }
   public void setCreation_date(Date creation_date) {
     this.creation_date = creation_date;
   }
   public String getCreateUser_Name() {
     return this.createUser_Name;
   }
   public void setCreateUser_Name(String createUser_Name) {
     this.createUser_Name = createUser_Name;
   }
   public void setUse_goods_type(int use_goods_type) {
     this.use_goods_type = use_goods_type;
   }
   public int getUse_goods_type() {
     return this.use_goods_type;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.MateBean
 * JD-Core Version:    0.6.2
 */