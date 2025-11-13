 package com.game.xiyou.bean;
 
 import java.text.SimpleDateFormat;
 import java.util.Date;
 
 public class BankLogBean
 {
   int money;
   int bank_money;
   int type;
   Date creation_date;
 
   public int getBank_money()
   {
     return this.bank_money;
   }
   public void setBank_money(int bank_money) {
     this.bank_money = bank_money;
   }
   public Date getCreation_date() {
     return this.creation_date;
   }
   public void setCreation_date(Date creation_date) {
     this.creation_date = creation_date;
   }
   public int getMoney() {
     return this.money;
   }
   public void setMoney(int money) {
     this.money = money;
   }
   public int getType() {
     return this.type;
   }
   public void setType(int type) {
     this.type = type;
   }
 
   public String getTime()
   {
     SimpleDateFormat df = new SimpleDateFormat("M月d日HH:mm");
 
     return df.format(this.creation_date);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.BankLogBean
 * JD-Core Version:    0.6.2
 */