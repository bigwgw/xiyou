 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class ChangeState_Pack extends BasePack
 {
   int new_State;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)0);
     out.putUnsigned((short)this.new_State);
 
     return out.position() - encode_pos;
   }
 
   public int getNew_State()
   {
     return this.new_State;
   }
 
   public void setNew_State(int new_State) {
     this.new_State = new_State;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.ChangeState_Pack
 * JD-Core Version:    0.6.2
 */