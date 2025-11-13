 package com.game.xiyou.bean;
 
 import com.game.xiyou.SanGuoUtil;
 
 public class HDSwitchBean
 {
   private int id;
   private String name;
   private int state;
   private int day1;
   private int day2;
   private int npcid;
   private int lvl;
 
   public int getId()
   {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public String getName() {
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
   }
   public int getState() {
     return this.state;
   }
   public void setState(int state) {
     this.state = state;
   }
   public int getDay1() {
     return this.day1;
   }
   public void setDay1(int day1) {
     this.day1 = day1;
   }
   public int getDay2() {
     return this.day2;
   }
   public void setDay2(int day2) {
     this.day2 = day2;
   }
   public int getNpcid() {
     return this.npcid;
   }
   public void setNpcid(int npcid) {
     this.npcid = npcid;
   }
   public int getLvl() {
     return this.lvl;
   }
   public void setLvl(int lvl) {
     this.lvl = lvl;
   }
 
   public boolean isOpen() {
     if (this.npcid > 0) {
       if (this.day1 <= this.day2) {
         if (((this.state == 1) && (SanGuoUtil.DAY_OF_MONTH >= this.day1) && (SanGuoUtil.DAY_OF_MONTH <= this.day2)) || (
           (this.state == 1) && (this.day1 == 0) && (this.day2 == 0))) {
           return true;
         }
       }
       else if (((this.state == 1) && ((SanGuoUtil.DAY_OF_MONTH >= this.day1) || (SanGuoUtil.DAY_OF_MONTH <= this.day2))) || (
         (this.state == 1) && (this.day1 == 0) && (this.day2 == 0))) {
         return true;
       }
     }
     else
     {
       return false;
     }
     return false;
   }
 
   public boolean ifCanGetPrize()
   {
     if ((SanGuoUtil.HOUR >= 6) && (SanGuoUtil.HOUR <= 23) && (!SanGuoUtil.SYS_IS_BUSY)) {
       return true;
     }
 
     return false;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.HDSwitchBean
 * JD-Core Version:    0.6.2
 */