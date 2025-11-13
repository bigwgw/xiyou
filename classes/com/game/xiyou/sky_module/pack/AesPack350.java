 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class AesPack350 extends BasePack
 {
   short type = 0;
   String ram;
   String aseStr = "";
   short n = 0;
 
   public short getType() {
     return this.type;
   }
 
   public void setType(short type) {
     this.type = type;
   }
 
   public String getRam() {
     return this.ram;
   }
 
   public void setRam(String ram) {
     this.ram = ram;
   }
 
   public String getAseStr() {
     return this.aseStr;
   }
 
   public void setAseStr(String aseStr) {
     this.aseStr = aseStr;
   }
 
   public short getN() {
     return this.n;
   }
 
   public void setN(short n) {
     this.n = n;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putPrefixedString(this.ram, 1, getChar(isutf8));
     out.putUnsigned(this.type);
     out.putPrefixedString(this.aseStr, 1, getChar(isutf8));
     out.putUnsigned(this.n);
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.AesPack350
 * JD-Core Version:    0.6.2
 */