 package com.game.xiyou.bean;
 
 public class FbCacheBean
 {
   private int cid;
   private int rid;
   private int fbid;
   private boolean restart = false;
 
   public boolean isRestart() {
     return this.restart;
   }
   public void setRestart(boolean restart) {
     this.restart = restart;
   }
   public int getCid() {
     return this.cid;
   }
   public void setCid(int cid) {
     this.cid = cid;
   }
   public int getRid() {
     return this.rid;
   }
   public void setRid(int rid) {
     this.rid = rid;
   }
   public int getFbid() {
     return this.fbid;
   }
   public void setFbid(int fbid) {
     this.fbid = fbid;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.FbCacheBean
 * JD-Core Version:    0.6.2
 */