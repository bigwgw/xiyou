 package com.game.xiyou.bean;
 
 public class PlayerPkWait
 {
   private int roleid;
   private long lastActive;
   private String sid;
   private int inviteRoleId;
   private int siteid;
   private int bet;
   private int state;
   private boolean sfbj;
   private boolean wsfbj;
 
   public boolean isWsfbj()
   {
     return this.wsfbj;
   }
 
   public void setWsfbj(boolean wsfbj) {
     this.wsfbj = wsfbj;
   }
 
   public int getRoleid() {
     return this.roleid;
   }
 
   public long getLastActive() {
     return this.lastActive;
   }
 
   public String getSid() {
     return this.sid;
   }
 
   public int getInviteRoleId() {
     return this.inviteRoleId;
   }
 
   public int getSiteid() {
     return this.siteid;
   }
 
   public int getBet() {
     return this.bet;
   }
 
   public int getState() {
     return this.state;
   }
 
   public boolean isSfbj()
   {
     return this.sfbj;
   }
 
   public void setRoleid(int roleid) {
     this.roleid = roleid;
   }
 
   public void setLastActive(long lastActive) {
     this.lastActive = lastActive;
   }
 
   public void setSid(String sid) {
     this.sid = sid;
   }
 
   public void setInviteRoleId(int inviteRoleId) {
     this.inviteRoleId = inviteRoleId;
   }
 
   public void setSiteid(int siteid) {
     this.siteid = siteid;
   }
 
   public void setBet(int bet) {
     this.bet = bet;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 
   public void setSfbj(boolean sfbj)
   {
     this.sfbj = sfbj;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.PlayerPkWait
 * JD-Core Version:    0.6.2
 */