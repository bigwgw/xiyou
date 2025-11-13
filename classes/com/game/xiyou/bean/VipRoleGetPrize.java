 package com.game.xiyou.bean;
 
 public class VipRoleGetPrize
 {
   private int roleid;
   private int viplvl;
   private int gid412;
   private int gid413;
   private int gid414;
   private int gid415;
   private int gid416;
   private int gid418;
   private int gid419;
   private int gid420;
   private int gid257;
   private int gid387;
   private int gid459;
   private int gid460;
   private String create_date;
 
   public int getGid459()
   {
     return this.gid459;
   }
   public void setGid459(int gid459) {
     this.gid459 = gid459;
   }
   public int getGid460() {
     return this.gid460;
   }
   public void setGid460(int gid460) {
     this.gid460 = gid460;
   }
   public int getGid387() {
     return this.gid387;
   }
   public void setGid387(int gid387) {
     this.gid387 = gid387;
   }
 
   public int getPrizeCount(int gid) {
     int count = 0;
     if (gid == 412)
       count = this.gid412;
     else if (gid == 412)
       count = this.gid412;
     else if (gid == 413)
       count = this.gid413;
     else if (gid == 414)
       count = this.gid414;
     else if (gid == 415)
       count = this.gid415;
     else if (gid == 416)
       count = this.gid416;
     else if (gid == 418)
       count = this.gid418;
     else if (gid == 419)
       count = this.gid419;
     else if (gid == 420)
       count = this.gid420;
     else if (gid == 257)
       count = this.gid257;
     else if (gid == 387)
       count = this.gid387;
     else if (gid == 459)
       count = this.gid459;
     else if (gid == 460) {
       count = this.gid460;
     }
 
     return count;
   }
   public int getRoleid() {
     return this.roleid;
   }
   public void setRoleid(int roleid) {
     this.roleid = roleid;
   }
   public int getViplvl() {
     return this.viplvl;
   }
   public void setViplvl(int viplvl) {
     this.viplvl = viplvl;
   }
   public int getGid412() {
     return this.gid412;
   }
   public void setGid412(int gid412) {
     this.gid412 = gid412;
   }
   public int getGid413() {
     return this.gid413;
   }
   public void setGid413(int gid413) {
     this.gid413 = gid413;
   }
   public int getGid414() {
     return this.gid414;
   }
   public void setGid414(int gid414) {
     this.gid414 = gid414;
   }
   public int getGid415() {
     return this.gid415;
   }
   public void setGid415(int gid415) {
     this.gid415 = gid415;
   }
   public int getGid416() {
     return this.gid416;
   }
   public void setGid416(int gid416) {
     this.gid416 = gid416;
   }
   public int getGid418() {
     return this.gid418;
   }
   public void setGid418(int gid418) {
     this.gid418 = gid418;
   }
   public int getGid419() {
     return this.gid419;
   }
   public void setGid419(int gid419) {
     this.gid419 = gid419;
   }
   public int getGid420() {
     return this.gid420;
   }
   public void setGid420(int gid420) {
     this.gid420 = gid420;
   }
   public int getGid257() {
     return this.gid257;
   }
   public void setGid257(int gid257) {
     this.gid257 = gid257;
   }
   public String getCreate_date() {
     return this.create_date;
   }
   public void setCreate_date(String createDate) {
     this.create_date = createDate;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.VipRoleGetPrize
 * JD-Core Version:    0.6.2
 */