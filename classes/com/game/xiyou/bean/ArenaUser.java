 package com.game.xiyou.bean;
 
 public class ArenaUser extends UserInfo
 {
   private long lastonlinetime;
   private boolean fight;
   private String sid;
   private boolean randMatch;
 
   public long getLastonlinetime()
   {
     return this.lastonlinetime;
   }
 
   public boolean isFight() {
     return this.fight;
   }
 
   public String getSid() {
     return this.sid;
   }
 
   public boolean isRandMatch() {
     return this.randMatch;
   }
 
   public void setLastonlinetime(long lastonlinetime) {
     this.lastonlinetime = lastonlinetime;
   }
 
   public void setFight(boolean fight) {
     this.fight = fight;
   }
 
   public void setSid(String sid) {
     this.sid = sid;
   }
 
   public void setRandMatch(boolean randMatch) {
     this.randMatch = randMatch;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.ArenaUser
 * JD-Core Version:    0.6.2
 */