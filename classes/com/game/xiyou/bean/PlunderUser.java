 package com.game.xiyou.bean;
 
 public class PlunderUser
 {
   private long lastonlinetime;
   private boolean fight;
   private String sid;
   private int id;
   private int grade;
   private String name;
   private int site;
   private int plunderGrade;
   private int npcid;
 
   public int getNpcid()
   {
     return this.npcid;
   }
 
   public void setNpcid(int npcid) {
     this.npcid = npcid;
   }
 
   public long getLastonlinetime() {
     return this.lastonlinetime;
   }
 
   public boolean isFight() {
     return this.fight;
   }
 
   public String getSid() {
     return this.sid;
   }
 
   public int getId() {
     return this.id;
   }
 
   public int getGrade() {
     return this.grade;
   }
 
   public String getName() {
     return this.name;
   }
 
   public int getSite() {
     return this.site;
   }
 
   public int getPlunderGrade() {
     return this.plunderGrade;
   }
 
   public void setLastonlinetime(long lastonlinetime) {
     this.lastonlinetime = lastonlinetime;
   }
 
   public void setFight(boolean fight) {
     this.fight = fight;
   }
 
   public void setSid(String sid) {
     this.sid = sid;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public void setGrade(int grade) {
     this.grade = grade;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public void setSite(int site) {
     this.site = site;
   }
 
   public void setPlunderGrade(int plunderGrade) {
     this.plunderGrade = plunderGrade;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.PlunderUser
 * JD-Core Version:    0.6.2
 */