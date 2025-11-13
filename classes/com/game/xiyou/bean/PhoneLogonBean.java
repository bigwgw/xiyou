 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class PhoneLogonBean
 {
   private long userid;
   private String phone;
   private int area_id;
   private int user;
   private int role_id;
   private String role_name;
   private int role_type;
   private int role_lvl;
   private String password;
   private Date last_logon;
   private Date change_date;
   private Date creation_date;
 
   public long getUserid()
   {
     return this.userid;
   }
   public void setUserid(long userid) {
     this.userid = userid;
   }
   public String getPhone() {
     return this.phone;
   }
   public void setPhone(String phone) {
     this.phone = phone;
   }
   public int getArea_id() {
     return this.area_id;
   }
   public void setArea_id(int area_id) {
     this.area_id = area_id;
   }
   public int getUser() {
     return this.user;
   }
   public void setUser(int user) {
     this.user = user;
   }
   public int getRole_id() {
     return this.role_id;
   }
   public void setRole_id(int role_id) {
     this.role_id = role_id;
   }
   public String getRole_name() {
     return this.role_name;
   }
   public void setRole_name(String role_name) {
     this.role_name = role_name;
   }
   public int getRole_type() {
     return this.role_type;
   }
   public void setRole_type(int role_type) {
     this.role_type = role_type;
   }
   public int getRole_lvl() {
     return this.role_lvl;
   }
   public void setRole_lvl(int role_lvl) {
     this.role_lvl = role_lvl;
   }
   public String getPassword() {
     return this.password;
   }
   public void setPassword(String password) {
     this.password = password;
   }
   public Date getLast_logon() {
     return this.last_logon;
   }
   public void setLast_logon(Date last_logon) {
     this.last_logon = last_logon;
   }
   public Date getChange_date() {
     return this.change_date;
   }
   public void setChange_date(Date change_date) {
     this.change_date = change_date;
   }
   public Date getCreation_date() {
     return this.creation_date;
   }
   public void setCreation_date(Date creation_date) {
     this.creation_date = creation_date;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.PhoneLogonBean
 * JD-Core Version:    0.6.2
 */