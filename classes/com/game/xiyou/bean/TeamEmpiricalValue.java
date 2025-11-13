 package com.game.xiyou.bean;
 
 public class TeamEmpiricalValue
 {
   private int id;
   private int Value;
   private String date;
 
   public int getId()
   {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public int getValue() {
     return this.Value;
   }
   public void setValue(int value) {
     this.Value = value;
   }
   public TeamEmpiricalValue(int Value, String date) {
     this.Value = Value;
     this.date = date;
   }
   public String getDate() {
     return this.date;
   }
   public void setDate(String date) {
     this.date = date;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.TeamEmpiricalValue
 * JD-Core Version:    0.6.2
 */