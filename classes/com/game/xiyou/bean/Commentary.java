 package com.game.xiyou.bean;
 
 public class Commentary
 {
   private int id;
   private int role_id;
   private String commentary;
   private int hot;
 
   public Commentary()
   {
   }
 
   public Commentary(int role_id, String commentary, int hot)
   {
     this.role_id = role_id;
     this.commentary = commentary;
     this.hot = hot;
   }
 
   public String getCommentary() {
     return this.commentary;
   }
 
   public void setCommentary(String commentary) {
     this.commentary = commentary;
   }
 
   public int getHot() {
     return this.hot;
   }
 
   public void setHot(int hot) {
     this.hot = hot;
   }
 
   public int getId() {
     return this.id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public int getRole_id() {
     return this.role_id;
   }
 
   public void setRole_id(int role_id) {
     this.role_id = role_id;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.Commentary
 * JD-Core Version:    0.6.2
 */