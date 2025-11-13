 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class LoanAccBean
 {
   int role_id = 0;
   int credit = 0;
   int loan_gold = 0;
 
   int day = 0;
 
   Date loan_date = new Date();
 
   public int getCredit()
   {
     return this.credit;
   }
   public void setCredit(int credit) {
     this.credit = credit;
   }
   public Date getLoan_date() {
     return this.loan_date;
   }
   public void setLoan_date(Date loan_date) {
     this.loan_date = loan_date;
   }
 
   public int getLoan_gold()
   {
     if (this.day > 3)
     {
       int d = this.day - 3;
       if (d > 10) d = 10;
       return this.loan_gold * (100 + d) / 100;
     }
 
     return this.loan_gold;
   }
   public void setLoan_gold(int loan_gold) {
     this.loan_gold = loan_gold;
   }
   public int getRole_id() {
     return this.role_id;
   }
   public void setRole_id(int role_id) {
     this.role_id = role_id;
   }
   public int getDay() {
     return this.day;
   }
   public void setDay(int day) {
     this.day = day;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.LoanAccBean
 * JD-Core Version:    0.6.2
 */