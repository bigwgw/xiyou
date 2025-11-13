 package com.game.xiyou.bean;
 
 import com.game.xiyou.logic.SkillLogic;
 
 public class SkillCount
 {
   private int id;
   private int count;
   private int curCount;
   private int grade;
   private int effecttype;
 
   public SkillCount(int id, int grade, int curCount, int effecttype)
   {
     this.id = id;
     this.grade = grade;
     this.curCount = curCount;
     this.effecttype = effecttype;
   }
 
   public int getId() {
     return this.id;
   }
 
   public int getCount() {
     return this.count;
   }
 
   public void increateCount(int a) {
     if (a + this.count + this.curCount <= SkillLogic.getSkillMaxSld(this.effecttype, this.grade))
       this.count += a;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.SkillCount
 * JD-Core Version:    0.6.2
 */