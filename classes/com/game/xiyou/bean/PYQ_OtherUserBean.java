 package com.game.xiyou.bean;
 
 public class PYQ_OtherUserBean
 {
   private long id;
   private int roleType;
   private int roleLvl;
   private String userName;
   private int sex;
   private int province;
   private int city;
   private String icon;
 
   public long getId()
   {
     return this.id;
   }
   public void setId(long id) {
     this.id = id;
   }
   public int getRoleType() {
     return this.roleType;
   }
   public void setRoleType(int roleType) {
     this.roleType = roleType;
   }
   public int getRoleLvl() {
     return this.roleLvl;
   }
   public void setRoleLvl(int roleLvl) {
     this.roleLvl = roleLvl;
   }
   public String getUserName() {
     return this.userName;
   }
   public void setUserName(String userName) {
     this.userName = userName;
   }
   public int getSex() {
     return this.sex;
   }
   public void setSex(int sex) {
     this.sex = sex;
   }
   public int getProvince() {
     return this.province;
   }
   public void setProvince(int province) {
     this.province = province;
   }
   public int getCity() {
     return this.city;
   }
   public void setCity(int city) {
     this.city = city;
   }
   public String getIcon() {
     return this.icon;
   }
   public void setIcon(String icon) {
     this.icon = icon;
   }
 
   public String getSexName() {
     String sexName = "女";
     if (this.sex == 1) {
       sexName = "男";
     }
     return sexName;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.PYQ_OtherUserBean
 * JD-Core Version:    0.6.2
 */