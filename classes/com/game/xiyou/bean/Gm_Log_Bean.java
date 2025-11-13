 package com.game.xiyou.bean;
 
 import java.text.SimpleDateFormat;
 import java.util.Date;
 
 public class Gm_Log_Bean
 {
   int gm_id = 0;
   String gm_name = "";
   int type = 0;
   int user_id = 0;
   String user_name = "";
   String desc = "";
   int num = 0;
 
   Date creation_date = new Date();
 
   public Date getCreation_date() {
     return this.creation_date;
   }
 
   public void setCreation_date(Date creation_date) {
     this.creation_date = creation_date;
   }
 
   public String getDesc() {
     return this.desc;
   }
 
   public void setDesc(String desc) {
     this.desc = desc;
   }
 
   public int getGm_id() {
     return this.gm_id;
   }
 
   public void setGm_id(int gm_id) {
     this.gm_id = gm_id;
   }
 
   public int getNum() {
     return this.num;
   }
 
   public void setNum(int num) {
     this.num = num;
   }
 
   public int getType() {
     return this.type;
   }
 
   public void setType(int type) {
     this.type = type;
   }
 
   public int getUser_id() {
     return this.user_id;
   }
 
   public void setUser_id(int user_id) {
     this.user_id = user_id;
   }
 
   public String getUser_name() {
     return this.user_name;
   }
 
   public void setUser_name(String user_name) {
     this.user_name = user_name;
   }
 
   public String getGm_name() {
     return this.gm_name;
   }
 
   public void setGm_name(String gm_name) {
     this.gm_name = gm_name;
   }
 
   public String getTime()
   {
     SimpleDateFormat df = new SimpleDateFormat("MM月dd日 HH:mm");
 
     return df.format(this.creation_date);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.Gm_Log_Bean
 * JD-Core Version:    0.6.2
 */