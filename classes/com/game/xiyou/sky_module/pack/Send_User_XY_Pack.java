 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class Send_User_XY_Pack extends BasePack
 {
   private int x;
   private int y;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsignedShort(this.x);
     out.putUnsignedShort(this.y);
 
     return out.position() - encode_pos;
   }
 
   public int getX()
   {
     return this.x;
   }
   public void setX(int x) {
     this.x = x;
   }
   public int getY() {
     return this.y;
   }
   public void setY(int y) {
     this.y = y;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Send_User_XY_Pack
 * JD-Core Version:    0.6.2
 */