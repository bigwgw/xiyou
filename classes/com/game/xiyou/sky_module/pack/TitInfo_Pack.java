 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class TitInfo_Pack extends BasePack
 {
   int state;
   int info_id;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.state);
 
     out.putUnsignedInt(this.info_id);
 
     return out.position() - encode_pos;
   }
 
   public int getInfo_id()
   {
     return this.info_id;
   }
 
   public void setInfo_id(int info_id)
   {
     this.info_id = info_id;
   }
 
   public int getState()
   {
     return this.state;
   }
 
   public void setState(int state)
   {
     this.state = state;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.TitInfo_Pack
 * JD-Core Version:    0.6.2
 */