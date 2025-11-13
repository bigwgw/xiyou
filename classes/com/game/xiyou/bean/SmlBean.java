 package com.game.xiyou.bean;
 
 import java.text.SimpleDateFormat;
 import java.util.Date;
 
 public class SmlBean
 {
   int rid;
   int t_rid;
   int exp;
   int s1;
   int s2;
   int s3;
   int s4;
   int s5;
   Date creation_date;
 
   public Date getCreation_date()
   {
     return this.creation_date;
   }
   public void setCreation_date(Date creation_date) {
     this.creation_date = creation_date;
   }
   public int getExp() {
     return this.exp;
   }
   public void setExp(int exp) {
     this.exp = exp;
   }
   public int getS1() {
     return this.s1;
   }
   public void setS1(int s1) {
     this.s1 = s1;
   }
   public int getS2() {
     return this.s2;
   }
   public void setS2(int s2) {
     this.s2 = s2;
   }
   public int getS3() {
     return this.s3;
   }
   public void setS3(int s3) {
     this.s3 = s3;
   }
   public int getS4() {
     return this.s4;
   }
   public void setS4(int s4) {
     this.s4 = s4;
   }
   public int getS5() {
     return this.s5;
   }
   public void setS5(int s5) {
     this.s5 = s5;
   }
   public int getT_rid() {
     return this.t_rid;
   }
   public void setT_rid(int t_rid) {
     this.t_rid = t_rid;
   }
 
   public String getTimeS()
   {
     SimpleDateFormat df = new SimpleDateFormat("d-HH:mm");
     return df.format(this.creation_date);
   }
   public int getRid() {
     return this.rid;
   }
   public void setRid(int rid) {
     this.rid = rid;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.SmlBean
 * JD-Core Version:    0.6.2
 */