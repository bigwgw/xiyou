 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class USER_Pack extends BasePack
 {
   private String phone;
   private String password;
 
   public String getPhone()
   {
     return this.phone;
   }
   public void setPhone(String phone) {
     this.phone = phone;
   }
   public String getPassword() {
     return this.password;
   }
   public void setPassword(String password) {
     this.password = password;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
     out.putPrefixedString(this.phone, 1, getChar(isutf8));
     out.putPrefixedString(this.password, 1, getChar(isutf8));
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.USER_Pack
 * JD-Core Version:    0.6.2
 */