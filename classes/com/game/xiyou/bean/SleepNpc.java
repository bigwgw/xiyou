 package com.game.xiyou.bean;
 
 public class SleepNpc
 {
   private int sitenpcid;
   private int sleeptime;
   private long beginsleep;
   private int npcid;
   private int siteid;
 
   public SleepNpc(int siteid, int sitenpcid, int npcid, int sleeptime)
   {
     this.siteid = siteid;
     this.sitenpcid = sitenpcid;
     this.sleeptime = sleeptime;
     this.npcid = npcid;
     this.beginsleep = System.currentTimeMillis();
   }
 
   public int getSitenpcid() {
     return this.sitenpcid;
   }
 
   public int getSleeptime() {
     return this.sleeptime;
   }
 
   public long getBeginsleep() {
     return this.beginsleep;
   }
 
   public void setNpcid(int npcid) {
     this.npcid = npcid;
   }
 
   public void setSiteid(int siteid) {
     this.siteid = siteid;
   }
 
   public int getNpcid() {
     return this.npcid;
   }
 
   public int getSiteid() {
     return this.siteid;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.SleepNpc
 * JD-Core Version:    0.6.2
 */