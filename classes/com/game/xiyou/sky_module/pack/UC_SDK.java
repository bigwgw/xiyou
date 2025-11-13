 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class UC_SDK extends BasePack
 {
   String trxid;
 
   public String getTrxid()
   {
     return this.trxid;
   }
 
   public void setTrxid(String trxid) {
     this.trxid = trxid;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putPrefixedString(this.trxid, 1, getChar(isutf8));
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.UC_SDK
 * JD-Core Version:    0.6.2
 */