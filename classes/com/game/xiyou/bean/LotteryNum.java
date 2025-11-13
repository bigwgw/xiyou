 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class LotteryNum
 {
   private int id;
   private String num;
   private Date time;
 
   public LotteryNum()
   {
   }
 
   public LotteryNum(String num, Date time)
   {
     this.num = num;
     this.time = time;
   }
 
   public int getId() {
     return this.id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public String getNum() {
     return this.num;
   }
 
   public void setNum(String num) {
     this.num = num;
   }
 
   public Date getTime() {
     return this.time;
   }
 
   public void setTime(Date time) {
     this.time = time;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.LotteryNum
 * JD-Core Version:    0.6.2
 */