 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class FunctionSetting
 {
   private int id;
   private String name;
   private int state;
   private Date time;
 
   public FunctionSetting()
   {
   }
 
   public FunctionSetting(int id, String name, int state, Date time)
   {
     this.id = id;
     this.name = name;
     this.state = state;
     this.time = time;
   }
 
   public int getId() {
     return this.id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.FunctionSetting
 * JD-Core Version:    0.6.2
 */