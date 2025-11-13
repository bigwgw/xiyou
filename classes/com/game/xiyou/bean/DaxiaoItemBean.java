 package com.game.xiyou.bean;
 
 import java.text.SimpleDateFormat;
 import java.util.Date;
 
 public class DaxiaoItemBean
 {
   private int id;
   private int game_id;
   private String descr;
   private Date creation_date = new Date();
 
   public int getId() {
     return this.id;
   }
 
   public int getGame_id() {
     return this.game_id;
   }
 
   public String getDescr() {
     return this.descr;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public void setGame_id(int game_id) {
     this.game_id = game_id;
   }
 
   public void setDescr(String descr) {
     this.descr = descr;
   }
 
   public String getCreation_date() {
     SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
     return df.format(this.creation_date);
   }
 
   public void setCreation_date(Date creationDate) {
     this.creation_date = creationDate;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.DaxiaoItemBean
 * JD-Core Version:    0.6.2
 */