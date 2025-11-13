 package com.game.xiyou.bean;
 
 public class MissionNpc extends NPCBean
 {
   private int areaid;
   private int lastsite;
   private boolean fight;
   private long failTime;
   private int sceneid;
   private int type;
 
   public int getAreaid()
   {
     return this.areaid;
   }
 
   public int getLastsite() {
     return this.lastsite;
   }
 
   public boolean isFight() {
     return this.fight;
   }
 
   public long getFailTime()
   {
     return this.failTime;
   }
 
   public int getSceneid() {
     return this.sceneid;
   }
 
   public int getType() {
     return this.type;
   }
 
   public void setAreaid(int areaid) {
     this.areaid = areaid;
   }
 
   public void setLastsite(int lastsite) {
     this.lastsite = lastsite;
   }
 
   public void setFight(boolean fight) {
     this.fight = fight;
   }
 
   public void setFailTime(long failTime)
   {
     this.failTime = failTime;
   }
 
   public void setSceneid(int sceneid) {
     this.sceneid = sceneid;
   }
 
   public void setType(int type) {
     this.type = type;
   }
 
   public boolean isFail() {
     return getHp() <= 0;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.MissionNpc
 * JD-Core Version:    0.6.2
 */