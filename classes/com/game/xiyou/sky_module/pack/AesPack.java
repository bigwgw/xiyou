 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class AesPack extends BasePack
 {
   short type = 0;
   String aseStr = "";
 
   public short getType() {
     return this.type;
   }
 
   public void setType(short type) {
     this.type = type;
   }
 
   public String getAseStr() {
     return this.aseStr;
   }
 
   public void setAseStr(String aseStr) {
     this.aseStr = aseStr;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned(this.type);
     out.putPrefixedString(this.aseStr, 1, getChar(isutf8));
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.AesPack
 * JD-Core Version:    0.6.2
 */