 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class ActTimeBean
 {
   private int id;
   private int act_id;
   private int state;
   private Date starttime;
   private Date endtime;
   private Date logontime;
   private String name;
   private String desc;
   private int day;
 
   public int getId()
   {
     return this.id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public int getAct_id() {
     return this.act_id;
   }
 
   public void setAct_id(int actId) {
     this.act_id = actId;
   }
 
   public int getState() {
     return this.state;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 
   public Date getStarttime() {
     return this.starttime;
   }
 
   public void setStarttime(Date starttime) {
     this.starttime = starttime;
   }
 
   public Date getEndtime() {
     return this.endtime;
   }
 
   public void setEndtime(Date endtime) {
     this.endtime = endtime;
   }
 
   public Date getLogontime() {
     return this.logontime;
   }
 
   public void setLogontime(Date logontime) {
     this.logontime = logontime;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public String getDesc() {
     return this.desc;
   }
 
   public void setDesc(String desc) {
     this.desc = desc;
   }
 
   public int getDay() {
     return this.day;
   }
 
   public void setDay(int day) {
     this.day = day;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.ActTimeBean
 * JD-Core Version:    0.6.2
 */