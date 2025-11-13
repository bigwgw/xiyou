 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class ExtendBean
 {
   private int user_id;
   private int psw;
   private int p_role_id;
   private int role_id;
   private int state;
   private String phone;
   private Date creation_date;
 
   public int getCreate_days()
   {
     long ll = new Date().getTime() - this.creation_date.getTime();
 
     ll /= 1000L;
 
     int rr = (int)(ll / 86400L);
 
     return rr;
   }
 
   public Date getCreation_date()
   {
     return this.creation_date;
   }
 
   public void setCreation_date(Date creation_date)
   {
     this.creation_date = creation_date;
   }
 
   public String getPhone() {
     return this.phone;
   }
 
   public void setPhone(String phone) {
     this.phone = phone;
   }
 
   public int getP_role_id() {
     return this.p_role_id;
   }
 
   public void setP_role_id(int p_role_id) {
     this.p_role_id = p_role_id;
   }
 
   public int getPsw() {
     return this.psw;
   }
 
   public void setPsw(int psw) {
     this.psw = psw;
   }
 
   public int getRole_id() {
     return this.role_id;
   }
 
   public void setRole_id(int role_id) {
     this.role_id = role_id;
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.ExtendBean
 * JD-Core Version:    0.6.2
 */