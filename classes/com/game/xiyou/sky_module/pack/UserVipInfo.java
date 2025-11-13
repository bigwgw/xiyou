 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class UserVipInfo extends BasePack
 {
   private int viplvl = 0;
   private int isvip = 0;
 
   public int getViplvl() {
     return this.viplvl;
   }
 
   public void setViplvl(int viplvl) {
     this.viplvl = viplvl;
   }
 
   public int getIsvip() {
     return this.isvip;
   }
 
   public void setIsvip(int isvip) {
     this.isvip = isvip;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.isvip);
     out.putUnsigned((short)this.viplvl);
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.UserVipInfo
 * JD-Core Version:    0.6.2
 */