 package com.game.xiyou.bean;
 
 public class TeamMember
 {
   private int id;
   private String name;
   private int grade;
   private boolean fight;
   private int sex;
   private int roletype;
   private int value;
   private int othervalue;
   private int captainvalue;
 
   public int getCaptainvalue()
   {
     return this.captainvalue;
   }
 
   public void setCaptainvalue(int captainvalue) {
     this.captainvalue = captainvalue;
   }
 
   public int getOthervalue() {
     return this.othervalue;
   }
 
   public void setOthervalue(int othervalue) {
     this.othervalue = othervalue;
   }
 
   public int getValue() {
     return this.value;
   }
 
   public void setValue(int value) {
     this.value = value;
   }
 
   public TeamMember(int id, String name, int grade, int sex, int roletype)
   {
     this.id = id;
     this.name = name;
     this.grade = grade;
     this.sex = sex;
     this.roletype = roletype;
   }
 
   public int getId() {
     return this.id;
   }
 
   public String getName() {
     return this.name;
   }
 
   public int getGrade() {
     return this.grade;
   }
 
   public boolean isFight() {
     return this.fight;
   }
 
   public int getSex() {
     return this.sex;
   }
 
   public int getRoletype() {
     return this.roletype;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public void setGrade(int grade) {
     this.grade = grade;
   }
 
   public void setFight(boolean fight) {
     this.fight = fight;
   }
 
   public void setSex(int sex) {
     this.sex = sex;
   }
 
   public void setRoletype(int roletype) {
     this.roletype = roletype;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.TeamMember
 * JD-Core Version:    0.6.2
 */