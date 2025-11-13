 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class StrangerMsgBean
 {
   private int roleid;
   private int message_set;
   private Date creation_date;
 
   public int getRoleid()
   {
     return this.roleid;
   }
   public int getSet() {
     return this.message_set;
   }
   public Date getDate() {
     return this.creation_date;
   }
 
   public void setRoleid(int roleid) {
     this.roleid = roleid;
   }
   public void setSet(int message_set) {
     this.message_set = message_set;
   }
   public void setDate(Date creation_date) {
     this.creation_date = creation_date;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.StrangerMsgBean
 * JD-Core Version:    0.6.2
 */