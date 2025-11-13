 package com.game.xiyou.bean;
 
 import java.text.SimpleDateFormat;
 import java.util.Date;
 
 public class GM_Msg_Case
 {
   int id;
   int gm_id;
   int user_id;
   String user_name;
   String content;
   int state;
   int score;
   int has_new;
   Date creation_date;
 
   public String getContent()
   {
     return this.content;
   }
   public void setContent(String content) {
     this.content = content;
   }
   public Date getCreation_date() {
     return this.creation_date;
   }
   public void setCreation_date(Date creation_date) {
     this.creation_date = creation_date;
   }
   public int getGm_id() {
     return this.gm_id;
   }
   public void setGm_id(int gm_id) {
     this.gm_id = gm_id;
   }
   public int getHas_new() {
     return this.has_new;
   }
   public void setHas_new(int has_new) {
     this.has_new = has_new;
   }
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public int getScore() {
     return this.score;
   }
   public void setScore(int score) {
     this.score = score;
   }
   public int getState() {
     return this.state;
   }
   public void setState(int state) {
     this.state = state;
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
 
   public String getTime()
   {
     SimpleDateFormat df = new SimpleDateFormat("MM月dd日 HH:mm");
 
     return df.format(this.creation_date);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GM_Msg_Case
 * JD-Core Version:    0.6.2
 */