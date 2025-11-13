 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class BankCardPay_SXH_Pack extends BasePack
 {
   private String orderid = "";
   private int state;
   private String account = "";
   private String address = "";
   private String cardid = "";
   private String name = "";
   private String mobile = "";
   private int amount;
   private String notifyurl = "";
   private int type;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.state);
     out.putPrefixedString(this.orderid, 1, getChar(true));
     out.putPrefixedString(this.account);
     out.putPrefixedString(this.address, 1, getChar(true));
     out.putPrefixedString(this.name, 1, getChar(true));
     out.putPrefixedString(this.cardid);
     out.putPrefixedString(this.mobile);
     out.putUnsignedShort(this.amount);
     out.putPrefixedString(this.notifyurl, 1, getChar(true));
     out.putUnsigned((short)this.type);
 
     return out.position() - encode_pos;
   }
 
   public String getOrderid() {
     return this.orderid;
   }
 
   public void setOrderid(String orderid) {
     this.orderid = orderid;
   }
 
   public int getState() {
     return this.state;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 
   public String getAccount() {
     return this.account;
   }
 
   public void setAccount(String account) {
     this.account = account;
   }
 
   public String getAddress() {
     return this.address;
   }
 
   public void setAddress(String address) {
     this.address = address;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public String getMobile() {
     return this.mobile;
   }
 
   public void setMobile(String mobile) {
     this.mobile = mobile;
   }
 
   public int getAmount() {
     return this.amount;
   }
 
   public void setAmount(int amount) {
     this.amount = amount;
   }
 
   public String getNotifyurl() {
     return this.notifyurl;
   }
 
   public void setNotifyurl(String notifyurl) {
     this.notifyurl = notifyurl;
   }
 
   public int getType() {
     return this.type;
   }
 
   public void setType(int type) {
     this.type = type;
   }
 
   public String getCardid() {
     return this.cardid;
   }
 
   public void setCardid(String cardid) {
     this.cardid = cardid;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.BankCardPay_SXH_Pack
 * JD-Core Version:    0.6.2
 */