 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.SanGuoUtil;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.io.PrintStream;
 
 public class CardPay_HYTC_Pack extends BasePack
 {
   String pay_id;
   int state = 0;
   String money;
   String cardpwd;
   String cardno;
   String cardtype;
 
   public String getCardpwd()
   {
     return this.cardpwd;
   }
 
   public void setCardpwd(String cardpwd) {
     this.cardpwd = cardpwd;
   }
 
   public String getCardno() {
     return this.cardno;
   }
 
   public void setCardno(String cardno) {
     this.cardno = cardno;
   }
 
   public String getCardtype() {
     return this.cardtype;
   }
 
   public void setCardtype(String cardtype) {
     this.cardtype = cardtype;
   }
 
   public int getState() {
     return this.state;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 
   public String getPay_id() {
     return this.pay_id;
   }
 
   public String getMoney() {
     return this.money;
   }
 
   public void setMoney(String money) {
     this.money = money;
   }
 
   public void setPay_id(String pay_id) {
     this.pay_id = pay_id;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8) {
     int encode_pos = out.position();
 
     out.putPrefixedString(this.pay_id, getChar(isutf8));
     out.putUnsignedShort(this.state);
 
     out.putPrefixedString(this.money, getChar(isutf8));
     out.putPrefixedString(this.cardpwd, getChar(isutf8));
     out.putPrefixedString(this.cardno, getChar(isutf8));
     out.putPrefixedString(this.cardtype, getChar(isutf8));
 
     if (SanGuoUtil.IS_DEBUG) System.out.println("下发的payid=" + this.pay_id);
     if (SanGuoUtil.IS_DEBUG) System.out.println("下发的state=" + this.state);
     if (SanGuoUtil.IS_DEBUG) System.out.println("下发的money=" + this.money);
     if (SanGuoUtil.IS_DEBUG) System.out.println("下发的cardpwd=" + this.cardpwd);
     if (SanGuoUtil.IS_DEBUG) System.out.println("下发的cardno=" + this.cardno);
     if (SanGuoUtil.IS_DEBUG) System.out.println("下发的cardtype=" + this.cardtype);
 
     return out.position() - encode_pos;
   }

public void setMoney(int amount) {
	// TODO Auto-generated method stub
	
}
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.CardPay_HYTC_Pack
 * JD-Core Version:    0.6.2
 */