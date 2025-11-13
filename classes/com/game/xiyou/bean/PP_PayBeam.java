 package com.game.xiyou.bean;
 
 public class PP_PayBeam
 {
   long pp_orderid = 0L;
   String sg_orderid = "";
   String s_pp_orderid = "";
   int id = 0;
   int amount = 0;
   long pp_userid = 0L;
   int cid = 0;
   int cardtype = 0;
 
   public int getCardtype()
   {
     return this.cardtype;
   }
   public void setCardtype(int cardtype) {
     this.cardtype = cardtype;
   }
   public int getCid() {
     return this.cid;
   }
   public void setCid(int cid) {
     this.cid = cid;
   }
   public int getAmount() {
     return this.amount;
   }
   public void setAmount(int amount) {
     this.amount = amount;
   }
   public long getPp_orderid() {
     return this.pp_orderid;
   }
   public void setPp_orderid(long pp_orderid) {
     this.pp_orderid = pp_orderid;
   }
   public long getPp_userid() {
     return this.pp_userid;
   }
   public void setPp_userid(long pp_userid) {
     this.pp_userid = pp_userid;
   }
   public String getSg_orderid() {
     return this.sg_orderid;
   }
   public void setSg_orderid(String sg_orderid) {
     this.sg_orderid = sg_orderid;
   }
   public int getId() {
     return this.id;
   }
   public void setId(int id) {
     this.id = id;
   }
   public String getS_pp_orderid() {
     return this.s_pp_orderid;
   }
   public void setS_pp_orderid(String s_pp_orderid) {
     this.s_pp_orderid = s_pp_orderid;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.PP_PayBeam
 * JD-Core Version:    0.6.2
 */