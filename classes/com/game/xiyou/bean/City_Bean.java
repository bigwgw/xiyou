 package com.game.xiyou.bean;
 
 public class City_Bean
 {
   int site_id = 0;
   int citizen = 10;
   int limit = 100;
 
   public int getCitizen()
   {
     return this.citizen;
   }
   public void setCitizen(int citizen) {
     this.citizen = citizen;
   }
   public int getLimit() {
     return this.limit;
   }
   public void setLimit(int limit) {
     this.limit = limit;
   }
   public int getSite_id() {
     return this.site_id;
   }
   public void setSite_id(int site_id) {
     this.site_id = site_id;
   }
 
   public boolean canDJ()
   {
     if (this.citizen >= this.limit) {
       return false;
     }
     return true;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.City_Bean
 * JD-Core Version:    0.6.2
 */