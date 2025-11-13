 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class SKY_Show_IM extends BasePack
 {
   short type = 0;
 
   public int getType() {
     return this.type;
   }
 
   public void setType(short type) {
     this.type = type;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned(this.type);
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.SKY_Show_IM
 * JD-Core Version:    0.6.2
 */