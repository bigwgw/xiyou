 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class FightIsRecord_Pack extends BasePack
 {
   int fight_record_state;
 
   public int getFight_record_state()
   {
     return this.fight_record_state;
   }
 
   public void setFight_record_state(int fight_record_state) {
     this.fight_record_state = fight_record_state;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8) {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.fight_record_state);
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.FightIsRecord_Pack
 * JD-Core Version:    0.6.2
 */