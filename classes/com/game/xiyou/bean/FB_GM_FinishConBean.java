 package com.game.xiyou.bean;
 
 import java.io.Serializable;
 
 public class FB_GM_FinishConBean
   implements Serializable
 {
   private static final long serialVersionUID = 1L;
   private int id;
   private int fin_type;
   private int fb_id;
   private int fin_id;
   private String npc_Name;
   private String goods_Name;
   private int fin_num;
 
   public String getGoods_Name()
   {
     return this.goods_Name;
   }
   public void setGoods_Name(String goodsName) {
     this.goods_Name = goodsName;
   }
 
   public String getNpc_Name() {
     return this.npc_Name;
   }
   public void setNpc_Name(String npcName) {
     this.npc_Name = npcName;
   }
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public int getFin_type() {
     return this.fin_type;
   }
   public void setFin_type(int finType) {
     this.fin_type = finType;
   }
   public int getFb_id() {
     return this.fb_id;
   }
   public void setFb_id(int fbId) {
     this.fb_id = fbId;
   }
   public int getFin_id() {
     return this.fin_id;
   }
   public void setFin_id(int finId) {
     this.fin_id = finId;
   }
   public int getFin_num() {
     return this.fin_num;
   }
   public void setFin_num(int finNum) {
     this.fin_num = finNum;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.FB_GM_FinishConBean
 * JD-Core Version:    0.6.2
 */