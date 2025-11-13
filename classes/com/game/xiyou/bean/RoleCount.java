 package com.game.xiyou.bean;
 
 public class RoleCount
 {
   private int id;
   private int role_id;
   private int count;
   private String time;
 
   public RoleCount()
   {
   }
 
   public RoleCount(int id, int role_id, int count, String time)
   {
     this.id = id;
     this.role_id = role_id;
     this.count = count;
     this.time = time;
   }
 
   public int getCount() {
     return this.count;
   }
 
   public void setCount(int count) {
     this.count = count;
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
 
   public String getTime() {
     return this.time;
   }
 
   public void setTime(String time) {
     this.time = time;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.RoleCount
 * JD-Core Version:    0.6.2
 */