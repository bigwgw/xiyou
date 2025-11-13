 package com.game.xiyou.bean;
 
 import java.util.Date;
 
 public class VIPCardBean
 {
   int user_id = 0;
   int state = 0;
   int last_count = 0;
   int all_count = 0;
   int all_gold = 0;
 
   int can_tq = 0;
 
   Date next_time = null;
   Date creation_time = null;
 
   public int getAll_count()
   {
     return this.all_count;
   }
   public void setAll_count(int all_count) {
     this.all_count = all_count;
   }
   public int getAll_gold() {
     return this.all_gold;
   }
   public void setAll_gold(int all_gold) {
     this.all_gold = all_gold;
   }
   public Date getCreation_time() {
     return this.creation_time;
   }
   public void setCreation_time(Date creation_time) {
     this.creation_time = creation_time;
   }
   public int getLast_count() {
     return this.last_count;
   }
   public void setLast_count(int last_count) {
     this.last_count = last_count;
   }
   public Date getNext_time() {
     return this.next_time;
   }
   public void setNext_time(Date next_time) {
     this.next_time = next_time;
   }
   public int getState() {
     return this.state;
   }
   public void setState(int state) {
     this.state = state;
   }
   public int getUser_id() {
     return this.user_id;
   }
   public void setUser_id(int user_id) {
     this.user_id = user_id;
   }
   public int getCan_tq() {
     return this.can_tq;
   }
   public void setCan_tq(int can_tq) {
     this.can_tq = can_tq;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.VIPCardBean
 * JD-Core Version:    0.6.2
 */