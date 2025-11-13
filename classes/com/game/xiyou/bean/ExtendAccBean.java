 package com.game.xiyou.bean;
 
 public class ExtendAccBean
 {
   private int role_id;
   private int money;
   private int gold;
   private int rmb;
   private int sum_money;
   private int sum_gold;
   private int sum_rmb;
   private int user_count;
 
   public int getGold()
   {
     return this.gold;
   }
 
   public void setGold(int gold) {
     this.gold = gold;
   }
 
   public int getMoney() {
     return this.money;
   }
 
   public void setMoney(int money) {
     this.money = money;
   }
 
   public int getRmb() {
     return this.rmb;
   }
 
   public String getRmbFormat()
   {
     String rtn = this.rmb;
     if (rtn.length() < 3)
     {
       for (int i = 0; i <= 3 - rtn.length(); i++)
       {
         rtn = "0" + rtn;
       }
     }
 
     rtn = rtn.substring(0, rtn.length() - 2) + "." + rtn.substring(rtn.length() - 2);
 
     return rtn;
   }
 
   public void setRmb(int rmb)
   {
     this.rmb = rmb;
   }
 
   public int getRole_id() {
     return this.role_id;
   }
 
   public void setRole_id(int role_id) {
     this.role_id = role_id;
   }
 
   public int getSum_gold() {
     return this.sum_gold;
   }
 
   public void setSum_gold(int sum_gold) {
     this.sum_gold = sum_gold;
   }
 
   public int getSum_money() {
     return this.sum_money;
   }
 
   public void setSum_money(int sum_money) {
     this.sum_money = sum_money;
   }
 
   public int getSum_rmb() {
     return this.sum_rmb;
   }
 
   public void setSum_rmb(int sum_rmb) {
     this.sum_rmb = sum_rmb;
   }
 
   public int getUser_count() {
     return this.user_count;
   }
 
   public void setUser_count(int user_count) {
     this.user_count = user_count;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.ExtendAccBean
 * JD-Core Version:    0.6.2
 */