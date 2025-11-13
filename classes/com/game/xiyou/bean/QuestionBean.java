 package com.game.xiyou.bean;
 
 public class QuestionBean
 {
   private int id;
   private String name;
   private String right;
   private String error1;
   private String error2;
   private String error3;
   private int difficulty;
   private int state;
 
   public int getState()
   {
     return this.state;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 
   public QuestionBean(String name, String right, String error1, String error2, String error3, int difficulty, int state)
   {
     this.name = name;
     this.right = right;
     this.error1 = error1;
     this.error2 = error2;
     this.error3 = error3;
     this.difficulty = difficulty;
     this.state = state;
   }
 
   public QuestionBean()
   {
   }
 
   public int getDifficulty()
   {
     return this.difficulty;
   }
 
   public void setDifficulty(int difficulty) {
     this.difficulty = difficulty;
   }
 
   public String getError1() {
     return this.error1;
   }
 
   public void setError1(String error1) {
     this.error1 = error1;
   }
 
   public String getError2() {
     return this.error2;
   }
 
   public void setError2(String error2) {
     this.error2 = error2;
   }
 
   public String getError3() {
     return this.error3;
   }
 
   public void setError3(String error3) {
     this.error3 = error3;
   }
 
   public int getId() {
     return this.id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public String getRight() {
     return this.right;
   }
 
   public void setRight(String right) {
     this.right = right;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.QuestionBean
 * JD-Core Version:    0.6.2
 */