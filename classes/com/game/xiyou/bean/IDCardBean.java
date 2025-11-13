 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class IDCardBean
 {
   private int userid;
   private String name;
   private String idcard;
   private int age;
   private int award;
   private Date change_date;
   private Date creation_date;
 
   public long getUserid()
   {
     return this.userid;
   }
   public void setUserid(int userid) {
     this.userid = userid;
   }
   public String getName() {
     return this.name;
   }
   public void setName(String name) {
     this.name = name;
   }
   public String getIdcard() {
     return this.idcard;
   }
   public void setIdcard(String idcard) {
     this.idcard = idcard;
   }
   public int getAge() {
     return this.age;
   }
   public void setAge(int age) {
     this.age = age;
   }
 
   public int getAward() {
     return this.award;
   }
   public void setAward(int award) {
     this.award = award;
   }
   public Date getChange_date() {
     return this.change_date;
   }
   public void setChange_date(Date change_date) {
     this.change_date = change_date;
   }
   public Date getCreation_date() {
     return this.creation_date;
   }
   public void setCreation_date(Date creation_date) {
     this.creation_date = creation_date;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.IDCardBean
 * JD-Core Version:    0.6.2
 */