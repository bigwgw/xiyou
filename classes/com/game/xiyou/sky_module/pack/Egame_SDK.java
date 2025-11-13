 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class Egame_SDK extends BasePack
 {
   String trxid;
   int count;
 
   public int getCount()
   {
     return this.count;
   }
 
   public void setCount(int count) {
     this.count = count;
   }
 
   public String getTrxid() {
     return this.trxid;
   }
 
   public void setTrxid(String trxid) {
     this.trxid = trxid;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsignedShort(this.count);
 
     out.putPrefixedString(this.trxid, 1, getChar(isutf8));
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Egame_SDK
 * JD-Core Version:    0.6.2
 */