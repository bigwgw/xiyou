 package com.game.xiyou.bean;
 
 import java.io.Serializable;
 
 public class FB_GM_FinishPrizeBean
   implements Serializable
 {
   private static final long serialVersionUID = 1L;
   private int id;
   private int fb_id;
   private int prize_lvl;
   private int prize_type;
   private int prize_id;
   private String prize_good_name;
   private int prize_num_max;
   private int prize_num_min;
   private String prize_goods_num;
 
   public String getPrize_goods_num()
   {
     return this.prize_goods_num;
   }
   public void setPrize_goods_num(String prizeGoodsNum) {
     this.prize_goods_num = prizeGoodsNum;
   }
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public int getFb_id() {
     return this.fb_id;
   }
   public void setFb_id(int fbId) {
     this.fb_id = fbId;
   }
   public int getPrize_lvl() {
     return this.prize_lvl;
   }
   public void setPrize_lvl(int prizeLvl) {
     this.prize_lvl = prizeLvl;
   }
   public int getPrize_type() {
     return this.prize_type;
   }
   public void setPrize_type(int prizeType) {
     this.prize_type = prizeType;
   }
   public int getPrize_id() {
     return this.prize_id;
   }
   public void setPrize_id(int prizeId) {
     this.prize_id = prizeId;
   }
   public int getPrize_num_max() {
     return this.prize_num_max;
   }
   public void setPrize_num_max(int prizeNumMax) {
     this.prize_num_max = prizeNumMax;
   }
   public int getPrize_num_min() {
     return this.prize_num_min;
   }
   public void setPrize_num_min(int prizeNumMin) {
     this.prize_num_min = prizeNumMin;
   }
   public String getPrize_good_name() {
     return this.prize_good_name;
   }
   public void setPrize_good_name(String prizeGoodName) {
     this.prize_good_name = prizeGoodName;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.FB_GM_FinishPrizeBean
 * JD-Core Version:    0.6.2
 */