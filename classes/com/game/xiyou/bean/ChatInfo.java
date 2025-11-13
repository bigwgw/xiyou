 package com.game.xiyou.bean;
 
 public class ChatInfo
 {
   private long lastchattime;
   private String lastchatconten;
   private int times;
   private long lastMinute;
 
   public ChatInfo()
   {
     this.lastchatconten = "";
   }
 
   public long getLastchattime() {
     return this.lastchattime;
   }
 
   public String getLastchatconten() {
     return this.lastchatconten;
   }
 
   public int getTimes() {
     return this.times;
   }
 
   public long getLastMinute() {
     return this.lastMinute;
   }
 
   public void setLastchattime(long lastchattime) {
     this.lastchattime = lastchattime;
   }
 
   public void setLastchatconten(String lastchatconten) {
     this.lastchatconten = lastchatconten;
   }
 
   public void setTimes(int times) {
     this.times = times;
   }
 
   public void setLastMinute(long lastMinute) {
     this.lastMinute = lastMinute;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.ChatInfo
 * JD-Core Version:    0.6.2
 */