 package com.game.xiyou.bean;
 
 public class QuestionTime
 {
   private int id;
   private long starttime;
 
   public QuestionTime()
   {
   }
 
   public QuestionTime(int id, long starttime)
   {
     this.id = id;
     this.starttime = starttime;
   }
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public long getStarttime() {
     return this.starttime;
   }
   public void setStarttime(long starttime) {
     this.starttime = starttime;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.QuestionTime
 * JD-Core Version:    0.6.2
 */