 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class LockRoleBean
 {
   private int id;
   private int oplockroleid;
   private int opunlockroleid;
   private int lockroleid;
   private int type;
   private int time;
   private Date unlockdate;
   private Date lockdate;
   private String unlockinfo;
   private String lockinfo;
   private int state;
 
   public int getId()
   {
     return this.id;
   }
 
   public int getOplockroleid() {
     return this.oplockroleid;
   }
 
   public int getOpunlockroleid() {
     return this.opunlockroleid;
   }
 
   public int getLockroleid() {
     return this.lockroleid;
   }
 
   public int getType() {
     return this.type;
   }
 
   public int getTime() {
     return this.time;
   }
 
   public Date getUnlockdate() {
     return this.unlockdate;
   }
 
   public Date getLockdate() {
     return this.lockdate;
   }
 
   public String getUnlockinfo() {
     return this.unlockinfo;
   }
 
   public String getLockinfo() {
     return this.lockinfo;
   }
 
   public int getState() {
     return this.state;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public void setOplockroleid(int oplockroleid) {
     this.oplockroleid = oplockroleid;
   }
 
   public void setOpunlockroleid(int opunlockroleid) {
     this.opunlockroleid = opunlockroleid;
   }
 
   public void setLockroleid(int lockroleid) {
     this.lockroleid = lockroleid;
   }
 
   public void setType(int type) {
     this.type = type;
   }
 
   public void setTime(int time) {
     this.time = time;
   }
 
   public void setUnlockdate(Date unlockdate) {
     this.unlockdate = unlockdate;
   }
 
   public void setLockdate(Date lockdate) {
     this.lockdate = lockdate;
   }
 
   public void setUnlockinfo(String unlockinfo) {
     this.unlockinfo = unlockinfo;
   }
 
   public void setLockinfo(String lockinfo) {
     this.lockinfo = lockinfo;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.LockRoleBean
 * JD-Core Version:    0.6.2
 */