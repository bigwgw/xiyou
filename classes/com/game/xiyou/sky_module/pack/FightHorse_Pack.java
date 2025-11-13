 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class FightHorse_Pack extends BasePack
 {
   int horse_1 = 0;
   int horse_2 = 0;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.horse_1);
     out.putUnsigned((short)this.horse_2);
 
     return out.position() - encode_pos;
   }
 
   public int getHorse_1()
   {
     return this.horse_1;
   }
 
   public void setHorse_1(int horse_1)
   {
     this.horse_1 = horse_1;
   }
 
   public int getHorse_2()
   {
     return this.horse_2;
   }
 
   public void setHorse_2(int horse_2)
   {
     this.horse_2 = horse_2;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.FightHorse_Pack
 * JD-Core Version:    0.6.2
 */