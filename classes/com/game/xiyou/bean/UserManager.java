 package com.game.xiyou.bean;
 
 public class UserManager
 {
   private UserRole userAtt;
   private long noncombatTimes = 0L;
   private long noncombatStart = System.currentTimeMillis();
   private String r;
   private boolean firstlogon;
   private int fromsiteid;
   private int siteid;
   private boolean fightshow = true;
   private long lastsendmailtime;
 
   public int getSiteid()
   {
     return this.siteid;
   }
 
   public UserRole getUserRole() {
     return this.userAtt;
   }
 
   public void initNoncombatSeconds()
   {
     this.noncombatTimes = 0L;
   }
 
   public void increaNoncombatTimes() {
     if (this.noncombatStart != 0L) {
       this.noncombatTimes = (this.noncombatTimes + System.currentTimeMillis() - this.noncombatStart);
       this.noncombatStart = 0L;
     }
   }
 
   public long getNoncombatSeconds() {
     return this.noncombatTimes;
   }
 
   public void initNoncombatStart()
   {
     this.noncombatStart = System.currentTimeMillis();
   }
 
   public String getR()
   {
     return this.r;
   }
 
   public boolean isFirstlogon() {
     return this.firstlogon;
   }
 
   public int getFromsiteid()
   {
     return this.fromsiteid;
   }
 
   public boolean isFightshow() {
     return this.fightshow;
   }
 
   public long getLastsendmailtime() {
     return this.lastsendmailtime;
   }
 
   public void setSiteid(int siteid) {
     this.fromsiteid = this.siteid;
     this.siteid = siteid;
   }
 
   public void setUserAtt(UserRole userAtt) {
     this.userAtt = userAtt;
   }
 
   public void setR(String r)
   {
     this.r = r;
   }
 
   public void setFirstlogon(boolean firstlogon) {
     this.firstlogon = firstlogon;
   }
 
   public void setFromsiteid(int fromsiteid)
   {
     this.fromsiteid = fromsiteid;
   }
 
   public void setFightshow(boolean fightshow) {
     this.fightshow = fightshow;
   }
 
   public void setLastsendmailtime(long lastsendmailtime) {
     this.lastsendmailtime = lastsendmailtime;
   }
 
   public int getRoleId() {
     if (this.userAtt != null) {
       return this.userAtt.getId();
     }
     return 0;
   }
 
   public int getLvl() {
     if (this.userAtt != null) {
       return this.userAtt.getLvl();
     }
     return 1;
   }
 
   public String getName() {
     if (this.userAtt != null) {
       return this.userAtt.getName();
     }
     return "";
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.UserManager
 * JD-Core Version:    0.6.2
 */