 package com.game.xiyou.bean;
 
 import java.io.Serializable;
 
 public class FB_GM_BuffDetailBean
   implements Serializable
 {
   private static final long serialVersionUID = 1L;
   private int id;
   private int buffType;
   private int effect;
 
   public int getId()
   {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public int getBuffType() {
     return this.buffType;
   }
   public void setBuffType(int buffType) {
     this.buffType = buffType;
   }
   public int getEffect() {
     return this.effect;
   }
   public void setEffect(int effect) {
     this.effect = effect;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.FB_GM_BuffDetailBean
 * JD-Core Version:    0.6.2
 */