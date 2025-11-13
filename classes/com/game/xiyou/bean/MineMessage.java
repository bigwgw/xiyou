 package com.game.xiyou.bean;
 
 public class MineMessage
 {
   private long timeid;
   private String message;
   String date;
 
   public String getDate()
   {
     return this.date;
   }
 
   public void setDate(String date) {
     this.date = date;
   }
 
   public void setTimeid(long timeid)
   {
     this.timeid = timeid;
   }
 
   public void setMessage(String message) {
     this.message = message;
   }
 
   public long getTimeid() {
     return this.timeid;
   }
 
   public String getMessage() {
     return this.message;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.MineMessage
 * JD-Core Version:    0.6.2
 */