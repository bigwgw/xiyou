 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class Fight_With_NPC_Automatic extends BasePack
 {
   int state;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.state);
 
     return out.position() - encode_pos;
   }
 
   public int getState() {
     return this.state;
   }
   public void setState(int state) {
     this.state = state;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Fight_With_NPC_Automatic
 * JD-Core Version:    0.6.2
 */