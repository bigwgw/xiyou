 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class Find_Mission_NPC extends BasePack
 {
   public int x;
   public int y;
   public int state;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsignedShort(this.x);
     out.putUnsignedShort(this.y);
     out.putUnsigned((short)this.state);
 
     return out.position() - encode_pos;
   }
 
   public int getState()
   {
     return this.state;
   }
 
   public void setState(int state)
   {
     this.state = state;
   }
 
   public int getX()
   {
     return this.x;
   }
 
   public void setX(int x)
   {
     this.x = x;
   }
 
   public int getY()
   {
     return this.y;
   }
 
   public void setY(int y)
   {
     this.y = y;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Find_Mission_NPC
 * JD-Core Version:    0.6.2
 */