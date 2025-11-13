 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class LockBean
 {
   private int role_id;
   private int id;
   private int type;
   private int state;
   private Date time;
 
   public LockBean()
   {
   }
 
   public LockBean(int role_id, int id, int type, int state, Date time)
   {
     this.role_id = role_id;
     this.id = id;
     this.type = type;
     this.state = state;
     this.time = time;
   }
 
   public int getId() {
     return this.id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public int getRole_id() {
     return this.role_id;
   }
 
   public void setRole_id(int role_id) {
     this.role_id = role_id;
   }
 
   public int getState() {
     return this.state;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 
   public Date getTime() {
     return this.time;
   }
 
   public void setTime(Date time) {
     this.time = time;
   }
 
   public int getType() {
     return this.type;
   }
 
   public void setType(int type) {
     this.type = type;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.LockBean
 * JD-Core Version:    0.6.2
 */