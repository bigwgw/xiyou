 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class MainServerLogon
 {
   private long id;
   private String ip;
   private Date last_loggon;
 
   public long getId()
   {
     return this.id;
   }
   public void setId(long id) {
     this.id = id;
   }
   public String getIp() {
     return this.ip;
   }
   public void setIp(String ip) {
     this.ip = ip;
   }
   public Date getLast_loggon() {
     return this.last_loggon;
   }
   public void setLast_loggon(Date last_loggon) {
     this.last_loggon = last_loggon;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.MainServerLogon
 * JD-Core Version:    0.6.2
 */