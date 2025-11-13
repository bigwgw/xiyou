 package com.game.xiyou.bean;
 
 import java.io.Serializable;
 
 public class FB_GM_BuffSkillBean
   implements Serializable
 {
   private static final long serialVersionUID = 1L;
   private int area_id;
   private String area_name;
   private String skillid;
   private String skill_name;
   private String effect;
 
   public int getArea_id()
   {
     return this.area_id;
   }
   public void setArea_id(int areaId) {
     this.area_id = areaId;
   }
   public String getArea_name() {
     return this.area_name;
   }
   public void setArea_name(String areaName) {
     this.area_name = areaName;
   }
   public String getSkillid() {
     return this.skillid;
   }
   public void setSkillid(String skillid) {
     this.skillid = skillid;
   }
   public String getSkill_name() {
     return this.skill_name;
   }
   public void setSkill_name(String skillName) {
     this.skill_name = skillName;
   }
   public String getEffect() {
     return this.effect;
   }
   public void setEffect(String effect) {
     this.effect = effect;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.FB_GM_BuffSkillBean
 * JD-Core Version:    0.6.2
 */