 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class ChinaMobile_Pack extends BasePack
 {
   String send_address;
   String msg;
 
   public String getSend_address()
   {
     return this.send_address;
   }
 
   public void setSend_address(String sendAddress) {
     this.send_address = sendAddress;
   }
 
   public String getMsg() {
     return this.msg;
   }
 
   public void setMsg(String msg) {
     this.msg = msg;
   }
 
   public int encode(SkymobiBuffer out, boolean isUtf8)
   {
     int encode_pos = out.position();
 
     out.putPrefixedString(this.send_address, 1);
     out.putPrefixedString(this.msg, 1);
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.ChinaMobile_Pack
 * JD-Core Version:    0.6.2
 */