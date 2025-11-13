 package com.game.xiyou.bean;
 
 public class FightQueue
 {
   private int type;
   private int key;
   private int sp;
   private boolean done;
   private String objectFlag;
 
   public boolean isDone()
   {
     return this.done;
   }
 
   public void setDone(boolean done) {
     this.done = done;
   }
 
   public String getObjectFlag() {
     return this.objectFlag;
   }
 
   public void setObjectFlag(String objectFlag) {
     this.objectFlag = objectFlag;
   }
 
   public int getType() {
     return this.type;
   }
 
   public int getKey() {
     return this.key;
   }
 
   public int getSp() {
     return this.sp;
   }
 
   public void setType(int type) {
     this.type = type;
   }
 
   public void setKey(int key) {
     this.key = key;
   }
 
   public void setSp(int sp) {
     this.sp = sp;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.FightQueue
 * JD-Core Version:    0.6.2
 */