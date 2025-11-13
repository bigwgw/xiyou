 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class General_Pack extends BasePack
 {
   int[] p = null;
 
   public void setPar(int[] p)
   {
     this.p = p;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     if ((this.p == null) || (this.p.length == 0))
     {
       return 0;
     }
 
     int encode_pos = out.position();
 
     for (int i = 0; i < this.p.length; i++)
     {
       out.putUnsignedShort(this.p[i]);
     }
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.General_Pack
 * JD-Core Version:    0.6.2
 */