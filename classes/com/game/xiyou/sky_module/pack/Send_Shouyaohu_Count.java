 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class Send_Shouyaohu_Count extends BasePack
 {
   int count1;
   int count2;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.count1);
     out.putUnsigned((short)this.count2);
 
     return out.position() - encode_pos;
   }
 
   public int getCount1() {
     return this.count1;
   }
 
   public void setCount1(int count1) {
     this.count1 = count1;
   }
 
   public int getCount2() {
     return this.count2;
   }
 
   public void setCount2(int count2) {
     this.count2 = count2;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Send_Shouyaohu_Count
 * JD-Core Version:    0.6.2
 */