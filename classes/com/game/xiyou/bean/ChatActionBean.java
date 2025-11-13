 package com.game.xiyou.bean;
 
 public class ChatActionBean
 {
   private int id;
   private String name;
   private String description;
   private int send_role_id;
   private int receive_role_id;
 
   public int getReceive_role_id()
   {
     return this.receive_role_id;
   }
 
   public void setReceive_role_id(int receive_role_id) {
     this.receive_role_id = receive_role_id;
   }
 
   public int getSend_role_id() {
     return this.send_role_id;
   }
 
   public void setSend_role_id(int send_role_id) {
     this.send_role_id = send_role_id;
   }
 
   public String getDescription()
   {
     return this.description;
   }
 
   public void setDescription(String description) {
     this.description = description;
   }
 
   public int getId() {
     return this.id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.ChatActionBean
 * JD-Core Version:    0.6.2
 */