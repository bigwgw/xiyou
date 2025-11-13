 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class AppleStorePay_pack extends BasePack
 {
   String ssid = null;
 
   public String getSsid() {
     return this.ssid;
   }
 
   public void setSsid(String ssid)
   {
     this.ssid = ssid;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     if (this.ssid == null) return 0;
     int encode_pos = out.position();
 
     out.putPrefixedString(this.ssid, 1);
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.AppleStorePay_pack
 * JD-Core Version:    0.6.2
 */