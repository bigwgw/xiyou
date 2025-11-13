 package com.game.xiyou.bean;
 
 public class UserSkill extends SkillBean
 {
   private int id;
   private int grade;
   private int useCount;
   private int useCount_fb;
   private String date;
   private int effect_side;
   private int effecttype;
 
   public int getGrade()
   {
     return this.grade;
   }
 
   public int getUseCount() {
     return this.useCount;
   }
 
   public String getDate() {
     return this.date;
   }
 
   public int getEffect_side() {
     return this.effect_side;
   }
 
   public int getEffecttype()
   {
     return this.effecttype;
   }
 
   public void setGrade(int grade) {
     this.grade = grade;
   }
 
   public void setUseCount(int useCount) {
     this.useCount = useCount;
   }
 
   public void setDate(String date) {
     this.date = date;
   }
 
   public void setEffect_side(int effect_side) {
     this.effect_side = effect_side;
   }
 
   public void setEffecttype(int effecttype)
   {
     this.effecttype = effecttype;
   }
 
   public int getId() {
     return this.id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public int getUseCount_fb() {
     return this.useCount_fb;
   }
 
   public void setUseCount_fb(int useCountFb) {
     this.useCount_fb = useCountFb;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.UserSkill
 * JD-Core Version:    0.6.2
 */