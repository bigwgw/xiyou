 package com.game.xiyou.mtk.bean;
 
 import java.text.SimpleDateFormat;
 import java.util.Date;
 
 public class GuaGuaKaLog
 {
   long sky_id;
   int subarea_id;
   String subarea_name;
   int role_id;
   String role_name;
   Date date;
   int card_type;
 
   public int getCard_type()
   {
     return this.card_type;
   }
 
   public void setCard_type(int card_type) {
     this.card_type = card_type;
   }
 
   public Date getDate() {
     return this.date;
   }
 
   public void setDate(Date date) {
     this.date = date;
   }
 
   public int getRole_id() {
     return this.role_id;
   }
 
   public void setRole_id(int role_id) {
     this.role_id = role_id;
   }
 
   public String getRole_name() {
     return this.role_name;
   }
 
   public void setRole_name(String role_name) {
     this.role_name = role_name;
   }
 
   public long getSky_id() {
     return this.sky_id;
   }
 
   public void setSky_id(long sky_id) {
     this.sky_id = sky_id;
   }
 
   public long getSubarea_id() {
     return this.subarea_id;
   }
 
   public void setSubarea_id(int subarea_id) {
     this.subarea_id = subarea_id;
   }
 
   public String getSubarea_name() {
     return this.subarea_name;
   }
 
   public void setSubarea_name(String subarea_name) {
     this.subarea_name = subarea_name;
   }
 
   public String getTimeS()
   {
     SimpleDateFormat df = new SimpleDateFormat("d-HH:mm");
 
     return df.format(this.date);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.mtk.bean.GuaGuaKaLog
 * JD-Core Version:    0.6.2
 */