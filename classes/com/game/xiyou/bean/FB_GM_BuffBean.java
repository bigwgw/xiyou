 package com.game.xiyou.bean;
 
 import java.io.Serializable;
 
 public class FB_GM_BuffBean
   implements Serializable
 {
   private static final long serialVersionUID = 1L;
   private String id;
   private int fbid;
   private int area_id;
   private String area_name;
   private String roletype;
   private String random_num;
 
   public String getId()
   {
     return this.id;
   }
   public void setId(String id) {
     this.id = id;
   }
   public int getFbid() {
     return this.fbid;
   }
   public void setFbid(int fbid) {
     this.fbid = fbid;
   }
   public int getArea_id() {
     return this.area_id;
   }
   public void setArea_id(int areaId) {
     this.area_id = areaId;
   }
   public String getRoletype() {
     return this.roletype;
   }
   public void setRoletype(String roletype) {
     this.roletype = roletype;
   }
   public String getRandom_num() {
     return this.random_num;
   }
   public void setRandom_num(String randomNum) {
     this.random_num = randomNum;
   }
   public String getArea_name() {
     return this.area_name;
   }
   public void setArea_name(String areaName) {
     this.area_name = areaName;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.FB_GM_BuffBean
 * JD-Core Version:    0.6.2
 */