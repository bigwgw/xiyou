 package com.game.xiyou.bean;
 
 public class CortegeCimelia
 {
   private int loc_id;
   private int cortege_id;
   private int book_id;
   private int current_chapter;
   private int limit_chapter;
   private int current_value;
   private int limit_value;
 
   public CortegeCimelia()
   {
   }
 
   public CortegeCimelia(int loc_id, int cortege_id, int book_id, int current_chapter, int limit_chapter, int current_value, int limit_value)
   {
     this.loc_id = loc_id;
     this.cortege_id = cortege_id;
     this.book_id = book_id;
     this.current_chapter = current_chapter;
     this.limit_chapter = limit_chapter;
     this.current_value = current_value;
     this.limit_value = limit_value;
   }
 
   public int getBook_id() {
     return this.book_id;
   }
 
   public void setBook_id(int book_id) {
     this.book_id = book_id;
   }
 
   public int getCortege_id() {
     return this.cortege_id;
   }
 
   public void setCortege_id(int cortege_id) {
     this.cortege_id = cortege_id;
   }
 
   public int getCurrent_chapter() {
     return this.current_chapter;
   }
 
   public void setCurrent_chapter(int current_chapter) {
     this.current_chapter = current_chapter;
   }
 
   public int getCurrent_value() {
     return this.current_value;
   }
 
   public void setCurrent_value(int current_value) {
     this.current_value = current_value;
   }
 
   public int getLimit_chapter() {
     return this.limit_chapter;
   }
 
   public void setLimit_chapter(int limit_chapter) {
     this.limit_chapter = limit_chapter;
   }
 
   public int getLimit_value() {
     return this.limit_value;
   }
 
   public void setLimit_value(int limit_value) {
     this.limit_value = limit_value;
   }
 
   public int getLoc_id() {
     return this.loc_id;
   }
 
   public void setLoc_id(int loc_id) {
     this.loc_id = loc_id;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.CortegeCimelia
 * JD-Core Version:    0.6.2
 */