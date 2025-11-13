 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class FightState_Pack extends BasePack
 {
   int type;
   int sec;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.type);
     out.putUnsignedShort(this.sec);
 
     return out.position() - encode_pos;
   }
 
   public int getSec()
   {
     return this.sec;
   }
   public void setSec(int sec) {
     this.sec = sec;
   }
   public int getType() {
     return this.type;
   }
   public void setType(int type) {
     this.type = type;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.FightState_Pack
 * JD-Core Version:    0.6.2
 */