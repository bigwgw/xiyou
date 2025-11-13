 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.SanGuoUtil;
 import com.skymobi.buffer.SkymobiBuffer;
 import com.skymobi.service.currency.MerchantSigner;
 
 public class CardPay_Pack extends BasePack
 {
   long skyid;
   String p_orderID;
   String p_productId;
   String p_productName;
   String p_cardNum;
   String p_cardPasswd;
   int cardType;
   int amount;
   static final String SH_ID = "11162";
   static final String SH_PWD = "#hkj12dfek";
 
   public int getAmount()
   {
     return this.amount;
   }
 
   public void setAmount(int amount)
   {
     this.amount = amount;
   }
 
   public int getCardType()
   {
     return this.cardType;
   }
 
   public void setCardType(int cardType)
   {
     this.cardType = cardType;
   }
 
   public String getP_cardNum() {
     return this.p_cardNum;
   }
 
   public void setP_cardNum(String num)
   {
     this.p_cardNum = num;
   }
 
   public String getP_cardPasswd()
   {
     return this.p_cardPasswd;
   }
 
   public void setP_cardPasswd(String passwd)
   {
     this.p_cardPasswd = passwd;
   }
 
   public String getP_orderID()
   {
     return this.p_orderID;
   }
 
   public void setP_orderID(String p_orderid)
   {
     this.p_orderID = p_orderid;
   }
 
   public long getSkyid()
   {
     return this.skyid;
   }
 
   public void setSkyid(long skyid)
   {
     this.skyid = skyid;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     MerchantSigner ms = new MerchantSigner();
 
     String sig = ms.getSignature("#hkj12dfek", new Object[] { 
       "merchantId", "11162", 
       "appId", "479985", 
       "instanceID", Integer.valueOf(SanGuoUtil.SAMPLE_DST_ID), 
       "appName", "xyol", 
       "skyId", Long.valueOf(this.skyid), 
       "orderId", this.p_orderID, 
       "reserved1", "", 
       "reserved2", "", 
       "reserved3", "" });
 
     out.putInt(479985);
     out.putInt((int)this.skyid);
 
     out.putPrefixedString("xyol", 1, getChar(isutf8));
     out.putPrefixedString("11162", 1, getChar(isutf8));
     out.putPrefixedString(sig, 1, getChar(isutf8));
 
     out.putUnsignedShort(SanGuoUtil.SAMPLE_DST_ID);
     out.putPrefixedString(this.p_orderID, 1, getChar(isutf8));
     out.putPrefixedString(this.p_cardNum, 1, getChar(isutf8));
     out.putPrefixedString(this.p_cardPasswd, 1, getChar(isutf8));
     out.putInt(this.cardType);
     out.putPrefixedString(this.amount, 1, getChar(isutf8));
 
     return out.position() - encode_pos;
   }

public void setSkyid(Object skyId2) {
	// TODO Auto-generated method stub
	
}
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.CardPay_Pack
 * JD-Core Version:    0.6.2
 */