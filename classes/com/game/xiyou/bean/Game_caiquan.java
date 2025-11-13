 package com.game.xiyou.bean;
 
 public class Game_caiquan
 {
   private int id;
   private int type;
   private String name;
   private int user_id;
   private int state;
   private int bet;
   private int value;
   private int answer_user_id;
   private int count;
   private String time;
   private int wintime;
   private int money;
 
   public Game_caiquan()
   {
   }
 
   public int getMoney()
   {
     return this.money;
   }
 
   public void setMoney(int money) {
     this.money = money;
   }
 
   public int getWintime() {
     return this.wintime;
   }
 
   public void setWintime(int wintime) {
     this.wintime = wintime;
   }
 
   public int getAnswer_user_id() {
     return this.answer_user_id;
   }
 
   public void setAnswer_user_id(int answer_user_id) {
     this.answer_user_id = answer_user_id;
   }
 
   public int getBet() {
     return this.bet;
   }
 
   public void setBet(int bet) {
     this.bet = bet;
   }
 
   public int getId() {
     return this.id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public int getState() {
     return this.state;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 
   public String getTime() {
     return this.time;
   }
 
   public void setTime(String time) {
     this.time = time;
   }
 
   public int getType() {
     return this.type;
   }
 
   public void setType(int type) {
     this.type = type;
   }
 
   public int getUser_id() {
     return this.user_id;
   }
 
   public void setUser_id(int user_id) {
     this.user_id = user_id;
   }
 
   public int getValue() {
     return this.value;
   }
 
   public void setValue(int value) {
     this.value = value;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public Game_caiquan(int type, String name, int user_id, int state, int bet, int value, int answer_user_id, int count, String time, int wintime, int money)
   {
     this.type = type;
     this.name = name;
     this.user_id = user_id;
     this.state = state;
     this.bet = bet;
     this.value = value;
     this.answer_user_id = answer_user_id;
     this.count = count;
     this.time = time;
     this.wintime = wintime;
     this.money = money;
   }
 
   public int getCount() {
     return this.count;
   }
 
   public void setCount(int count) {
     this.count = count;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.Game_caiquan
 * JD-Core Version:    0.6.2
 */