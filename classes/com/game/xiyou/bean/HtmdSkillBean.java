 package com.game.xiyou.bean;
 
 public class HtmdSkillBean
 {
   private boolean start;
   private int main_subject;
   private int main_subject_type;
   private int main_subject_hurt_value;
   private int other_subject_hurt_value;
   private int bout_count;
 
   public HtmdSkillBean(int main_subject_hurt, int other_subject_hurt, int main_subject, int main_subject_type)
   {
     this.main_subject = main_subject;
     this.main_subject_type = main_subject_type;
     this.main_subject_hurt_value = main_subject_hurt;
     this.other_subject_hurt_value = other_subject_hurt;
     this.bout_count = 0;
   }
 
   public boolean isStart() {
     return this.start;
   }
 
   public int getMain_subject() {
     return this.main_subject;
   }
 
   public int getMain_subject_type() {
     return this.main_subject_type;
   }
 
   public int getMain_subject_hurt_value() {
     return this.main_subject_hurt_value;
   }
 
   public int getOther_subject_hurt_value() {
     return this.other_subject_hurt_value;
   }
 
   public int getBout_count() {
     return this.bout_count;
   }
 
   public void setStart(boolean start)
   {
     this.start = start;
   }
 
   public void setMain_subject(int main_subject) {
     this.main_subject = main_subject;
   }
 
   public void setMain_subject_type(int main_subject_type) {
     this.main_subject_type = main_subject_type;
   }
 
   public void setMain_subject_hurt_value(int main_subject_hurt_value) {
     this.main_subject_hurt_value = main_subject_hurt_value;
   }
 
   public void setOther_subject_hurt_value(int other_subject_hurt_value) {
     this.other_subject_hurt_value = other_subject_hurt_value;
   }
 
   public void increateBoutCount() {
     this.bout_count += 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.HtmdSkillBean
 * JD-Core Version:    0.6.2
 */