 package com.game.xiyou.bean;
 
 public class PhoneBdLogs
 {
   private long skyid;
   private String phone;
   private long create_time;
 
   public long getSkyid()
   {
     return this.skyid;
   }
 
   public void setSkyid(long skyid) {
     this.skyid = skyid;
   }
 
   public String getPhone() {
     return this.phone;
   }
 
   public void setPhone(String phone) {
     this.phone = phone;
   }
 
   public long getCreate_time() {
     return this.create_time;
   }
 
   public void setCreate_time(long createTime) {
     this.create_time = createTime;
   }
 
   public PhoneBdLogs()
   {
   }
 
   public PhoneBdLogs(long skyid, String phone, long createTime)
   {
     this.skyid = skyid;
     this.phone = phone;
     this.create_time = createTime;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.PhoneBdLogs
 * JD-Core Version:    0.6.2
 */