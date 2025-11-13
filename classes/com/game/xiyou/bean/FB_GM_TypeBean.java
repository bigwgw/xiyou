 package com.game.xiyou.bean;
 
 import java.io.Serializable;
 
 public class FB_GM_TypeBean
   implements Serializable
 {
   private static final long serialVersionUID = 1L;
   private int id;
   private String name;
 
   public int getId()
   {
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.FB_GM_TypeBean
 * JD-Core Version:    0.6.2
 */