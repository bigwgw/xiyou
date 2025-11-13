 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class VipRoleInfo
 {
   private int roleid;
   private int level;
   private Date level1_date = new Date(7, 1, 1);
   private Date level2_date = new Date(7, 1, 1);
   private Date level3_date = new Date(7, 1, 1);
   private Date level4_date = new Date(7, 1, 1);
   private Date level5_date = new Date(7, 1, 1);
   private Date level6_date = new Date(7, 1, 1);
   private Date level7_date = new Date(7, 1, 1);
   private Date level8_date = new Date(7, 1, 1);
   private Date level9_date = new Date(7, 1, 1);
   private Date level10_date = new Date(7, 1, 1);
   private Date create_addhp_date = new Date(7, 1, 1);
   private int addhp_day = 0;
   private int gold;
 
   public String getAddHptimeStr()
   {
     long t = this.addhp_day * 60 * 24 - (new Date().getTime() - this.create_addhp_date.getTime()) / 1000L / 60L;
     if (t > 0L)
     {
       int d = (int)t / 1440;
       int h = (int)t % 1440 / 60;
       int m = (int)t % 60;
 
       String rtn = d + "天" + h + "小时" + m + "分钟";
       return rtn;
     }
 
     return "-";
   }
 
   public int getAddHptime()
   {
     long t = this.addhp_day * 60 * 24 - (new Date().getTime() - this.create_addhp_date.getTime()) / 1000L / 60L;
     if (t <= 0L)
     {
       return 0;
     }
     return 1;
   }
 
   public int getRoleid() {
     return this.roleid;
   }
 
   public void setRoleid(int roleid) {
     this.roleid = roleid;
   }
 
   public int getLevel() {
     return this.level;
   }
 
   public void setLevel(int level) {
     this.level = level;
   }
 
   public Date getLevel1_date() {
     return this.level1_date;
   }
 
   public void setLevel1_date(Date level1Date) {
     this.level1_date = level1Date;
   }
 
   public Date getLevel2_date() {
     return this.level2_date;
   }
 
   public void setLevel2_date(Date level2Date) {
     this.level2_date = level2Date;
   }
 
   public Date getLevel3_date() {
     return this.level3_date;
   }
 
   public void setLevel3_date(Date level3Date) {
     this.level3_date = level3Date;
   }
 
   public Date getLevel4_date() {
     return this.level4_date;
   }
 
   public void setLevel4_date(Date level4Date) {
     this.level4_date = level4Date;
   }
 
   public Date getLevel5_date() {
     return this.level5_date;
   }
 
   public void setLevel5_date(Date level5Date) {
     this.level5_date = level5Date;
   }
 
   public Date getLevel6_date() {
     return this.level6_date;
   }
 
   public void setLevel6_date(Date level6Date) {
     this.level6_date = level6Date;
   }
 
   public Date getLevel7_date() {
     return this.level7_date;
   }
 
   public void setLevel7_date(Date level7Date) {
     this.level7_date = level7Date;
   }
 
   public Date getLevel8_date() {
     return this.level8_date;
   }
 
   public void setLevel8_date(Date level8Date) {
     this.level8_date = level8Date;
   }
 
   public Date getLevel9_date() {
     return this.level9_date;
   }
 
   public void setLevel9_date(Date level9Date) {
     this.level9_date = level9Date;
   }
 
   public Date getLevel10_date() {
     return this.level10_date;
   }
 
   public void setLevel10_date(Date level10Date) {
     this.level10_date = level10Date;
   }
 
   public Date getCreate_addhp_date() {
     return this.create_addhp_date;
   }
 
   public void setCreate_addhp_date(Date createAddhpDate) {
     this.create_addhp_date = createAddhpDate;
   }
 
   public int getAddhp_day() {
     return this.addhp_day;
   }
 
   public void setAddhp_day(int addhpDay) {
     this.addhp_day = addhpDay;
   }
 
   public int getGold() {
     return this.gold;
   }
 
   public void setGold(int gold) {
     this.gold = gold;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.VipRoleInfo
 * JD-Core Version:    0.6.2
 */