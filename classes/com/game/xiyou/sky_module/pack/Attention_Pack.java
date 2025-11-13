 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class Attention_Pack extends BasePack
 {
   int time = 0;
   String nr = "";
 
   public String getNr() {
     return this.nr;
   }
 
   public void setNr(String nr)
   {
     this.nr = nr;
   }
 
   public int getTime()
   {
     return this.time;
   }
 
   public void setTime(int time)
   {
     this.time = time;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsignedShort(this.time);
 
     out.putPrefixedString(this.nr, 1, getChar(isutf8));
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Attention_Pack
 * JD-Core Version:    0.6.2
 */