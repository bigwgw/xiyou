 package com.game.xiyou.mtk.bean;
 
 import java.util.Date;
 
 public class Gonggao_Info
 {
   int id;
   String title;
   String[] contentAR = new String[0];
   String content;
   int state;
   int type;
   boolean enb = false;
 
   Date start_date = null;
   Date end_date = null;
 
   public Date getEnd_date()
   {
     return this.end_date;
   }
 
   public void setEnd_date(Date end_date) {
     this.end_date = end_date;
   }
 
   public Date getStart_date() {
     return this.start_date;
   }
 
   public void setStart_date(Date start_date) {
     this.start_date = start_date;
   }
 
   public boolean isEnb() {
     return this.enb;
   }
 
   public void setEnb(boolean enb) {
     this.enb = enb;
   }
 
   public int getType() {
     return this.type;
   }
 
   public void setType(int type) {
     this.type = type;
   }
 
   public String[] getContentAR() {
     return this.contentAR;
   }
 
   public String getContent() {
     return this.content;
   }
 
   public void setContent(String content)
   {
     this.content = content;
     this.contentAR = content.split("///");
   }
 
   public int getId()
   {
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
   public String getTitle() {
     return this.title;
   }
   public void setTitle(String title) {
     this.title = title;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.mtk.bean.Gonggao_Info
 * JD-Core Version:    0.6.2
 */