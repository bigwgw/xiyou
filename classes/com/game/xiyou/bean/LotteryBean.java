 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class LotteryBean
 {
   private int id;
   private int lid;
   private int role_id;
   private String num;
   private int bet;
   private int bonus;
   private int state;
   private Date time;
 
   public LotteryBean()
   {
   }
 
   public LotteryBean(int lid, int role_id, String num, int bet, int bonus, int state, Date time)
   {
     this.lid = lid;
     this.role_id = role_id;
     this.num = num;
     this.bet = bet;
     this.bonus = bonus;
     this.state = state;
     this.time = time;
   }
 
   public int getId() {
     return this.id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public int getLid() {
     return this.lid;
   }
 
   public void setLid(int lid) {
     this.lid = lid;
   }
 
   public int getRole_id() {
     return this.role_id;
   }
 
   public void setRole_id(int role_id) {
     this.role_id = role_id;
   }
 
   public String getNum() {
     return this.num;
   }
 
   public void setNum(String num) {
     this.num = num;
   }
 
   public int getBet() {
     return this.bet;
   }
 
   public void setBet(int bet) {
     this.bet = bet;
   }
 
   public int getBonus() {
     return this.bonus;
   }
 
   public void setBonus(int bonus) {
     this.bonus = bonus;
   }
 
   public int getState() {
     return this.state;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 
   public Date getTime() {
     return this.time;
   }
 
   public void setTime(Date time) {
     this.time = time;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.LotteryBean
 * JD-Core Version:    0.6.2
 */