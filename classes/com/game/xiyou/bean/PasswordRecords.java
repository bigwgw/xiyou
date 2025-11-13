 package com.game.xiyou.bean;
 
 public class PasswordRecords
 {
   private int roleid;
   private String password;
   private String changedTime;
 
   public PasswordRecords()
   {
   }
 
   public PasswordRecords(int roleid, String password, String changedTime)
   {
     this.roleid = roleid;
     this.password = password;
     this.changedTime = changedTime;
   }
 
   public int getRoleid() {
     return this.roleid;
   }
 
   public void setRoleid(int roleid) {
     this.roleid = roleid;
   }
 
   public String getPassword() {
     return this.password;
   }
 
   public void setPassword(String password) {
     this.password = password;
   }
 
   public String getChangedTime() {
     return this.changedTime;
   }
 
   public void setChangedTime(String changedTime) {
     this.changedTime = changedTime;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.PasswordRecords
 * JD-Core Version:    0.6.2
 */