 package com.game.xiyou.bean;
 
 public class RequestDebugInfo
 {
   public int actId = 0;
   public long startTime = 0L;
   public long endTime = 0L;
   public String req = "";
   public boolean print = false;
   public String key = "";
 
   public String getKey() { return this.key; }
 
   public void setKey(String key) {
     this.key = key;
   }
   public boolean isPrint() {
     return this.print;
   }
   public void setPrint(boolean print) {
     this.print = print;
   }
   public int getActId() {
     return this.actId;
   }
   public void setActId(int actId) {
     this.actId = actId;
   }
   public long getStartTime() {
     return this.startTime;
   }
   public void setStartTime(long startTime) {
     this.startTime = startTime;
   }
   public long getEndTime() {
     return this.endTime;
   }
   public void setEndTime(long endTime) {
     this.endTime = endTime;
   }
   public String getReq() {
     return this.req;
   }
   public void setReq(String req) {
     this.req = req;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.RequestDebugInfo
 * JD-Core Version:    0.6.2
 */