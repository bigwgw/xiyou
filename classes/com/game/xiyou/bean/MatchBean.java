 package com.game.xiyou.bean;
 
 public class MatchBean
 {
   private int match_id;
   private int role_id;
   private int point;
   private int rate;
   private String starttime;
   private String endtime;
 
   public int getMatch_id()
   {
     return this.match_id;
   }
 
   public int getRole_id() {
     return this.role_id;
   }
 
   public int getPoint() {
     return this.point;
   }
 
   public int getRate() {
     return this.rate;
   }
 
   public String getStarttime() {
     return this.starttime;
   }
 
   public String getEndtime() {
     return this.endtime;
   }
 
   public void setMatch_id(int match_id) {
     this.match_id = match_id;
   }
 
   public void setRole_id(int role_id) {
     this.role_id = role_id;
   }
 
   public void setPoint(int point) {
     this.point = point;
   }
 
   public void setRate(int rate) {
     this.rate = rate;
   }
 
   public void setStarttime(String starttime) {
     this.starttime = starttime;
   }
 
   public void setEndtime(String endtime) {
     this.endtime = endtime;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.MatchBean
 * JD-Core Version:    0.6.2
 */