 package com.game.xiyou.bean;
 
 import java.io.Serializable;
 
 public class FB_GM_SorceBean
   implements Serializable
 {
   private static final long serialVersionUID = 1L;
   private int id;
   private int fb_id;
   private int mission_id;
   private String name;
   private int sorce;
   private int num;
 
   public int getId()
   {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public int getFb_id() {
     return this.fb_id;
   }
   public void setFb_id(int fbId) {
     this.fb_id = fbId;
   }
   public int getMission_id() {
     return this.mission_id;
   }
   public void setMission_id(int missionId) {
     this.mission_id = missionId;
   }
   public String getName() {
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
   }
   public int getSorce() {
     return this.sorce;
   }
   public void setSorce(int sorce) {
     this.sorce = sorce;
   }
   public int getNum() {
     return this.num;
   }
   public void setNum(int num) {
     this.num = num;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.FB_GM_SorceBean
 * JD-Core Version:    0.6.2
 */