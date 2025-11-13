 package com.game.xiyou.bean;
 
 import java.text.SimpleDateFormat;
 import java.util.Date;
 
 public class GM_Msg
 {
   int case_id;
   int is_send;
   String message;
   Date creation_date;
 
   public int getCaseId()
   {
     return this.case_id;
   }
   public void setCaseId(int case_id) {
     this.case_id = case_id;
   }
   public Date getCreationDate() {
     return this.creation_date;
   }
 
   public String getCreationTimeMDHM() {
     SimpleDateFormat df = new SimpleDateFormat("MM月dd日 HH:mm");
     return df.format(this.creation_date);
   }
 
   public String getCreationTimeHM() {
     SimpleDateFormat df = new SimpleDateFormat("HH:mm");
     return df.format(this.creation_date);
   }
 
   public void setCreationDate(Date creation_date) {
     this.creation_date = creation_date;
   }
   public int getIsSend() {
     return this.is_send;
   }
   public void setIsSend(int is_send) {
     this.is_send = is_send;
   }
   public String getMessage() {
     return this.message;
   }
   public void setMessage(String message) {
     this.message = message;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GM_Msg
 * JD-Core Version:    0.6.2
 */