 package com.game.xiyou.bean;
 
 import java.text.DateFormat;
 import java.text.SimpleDateFormat;
 import java.util.Date;
 
 public class GM_Deal_Msg
 {
   int id;
   int from_rid;
   String from_username;
   String message_title;
   String message;
   Date creation_date;
 
   public int getID()
   {
     return this.id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public int getFromRid()
   {
     return this.from_rid;
   }
 
   public void setFromRid(int from_rid) {
     this.from_rid = from_rid;
   }
 
   public String getFromUserName()
   {
     return this.from_username;
   }
   public void setFromUserName(String from_username) {
     this.from_username = from_username;
   }
 
   public String getMessageTitle() {
     return this.message_title;
   }
   public void setMessageTitle(String message_title) {
     this.message_title = message_title;
   }
 
   public String getMessage() {
     return this.message;
   }
   public void setMessage(String message) {
     this.message = message;
   }
   public Date getCreationDate() {
     return this.creation_date;
   }
   public String getCreationTime() {
     DateFormat format = new SimpleDateFormat("HH时mm分");
     return format.format(this.creation_date);
   }
 
   public void setCreationDate(Date creation_date) {
     this.creation_date = creation_date;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GM_Deal_Msg
 * JD-Core Version:    0.6.2
 */