 package com.game.xiyou.bean;
 
 import java.io.Serializable;
 
 public class PYQ_GamePlayerInfo
   implements Serializable
 {
   private long id;
   private int rolePfId;
   private long gameId;
   private int roleAreaId;
   private int roleId;
   private int roleLvl;
   private String userName;
   private int sex;
   private int age;
   private String icon;
   private int province;
   private int city;
   private boolean isOnline;
   private long updateAddressDate;
   private int roleType;
   private String phone;
   private String password;
 
   public int getRoleType()
   {
     return this.roleType;
   }
   public void setRoleType(int roleType) {
     this.roleType = roleType;
   }
   public long getUpdateAddressDate() {
     return this.updateAddressDate;
   }
   public void setUpdateAddressDate(long updateAddressDate) {
     this.updateAddressDate = updateAddressDate;
   }
   public long getId() {
     return this.id;
   }
   public void setId(long id) {
     this.id = id;
   }
   public int getRolePfId() {
     return this.rolePfId;
   }
   public void setRolePfId(int rolePfId) {
     this.rolePfId = rolePfId;
   }
   public long getGameId() {
     return this.gameId;
   }
   public void setGameId(long gameId) {
     this.gameId = gameId;
   }
 
   public int getRoleAreaId() {
     return this.roleAreaId;
   }
   public void setRoleAreaId(int roleAreaId) {
     this.roleAreaId = roleAreaId;
   }
   public int getRoleId() {
     return this.roleId;
   }
   public void setRoleId(int roleId) {
     this.roleId = roleId;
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
 
   public String getSexName() {
     String sexName = "女";
     if (this.sex == 1) {
       sexName = "男";
     }
     return sexName;
   }
   public int getAge() {
     return this.age;
   }
   public void setAge(int age) {
     this.age = age;
   }
   public String getIcon() {
     return this.icon;
   }
   public void setIcon(String icon) {
     this.icon = icon;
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
   public boolean isOnline() {
     return this.isOnline;
   }
   public void setOnline(boolean isOnline) {
     this.isOnline = isOnline;
   }
   public String getPhone() {
     return this.phone;
   }
   public void setPhone(String phone) {
     this.phone = phone;
   }
   public String getPassword() {
     return this.password;
   }
   public void setPassword(String password) {
     this.password = password;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.PYQ_GamePlayerInfo
 * JD-Core Version:    0.6.2
 */