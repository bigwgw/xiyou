 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class Automatic_Routing_Pack extends BasePack
 {
   public int x;
   public int y;
   public int zuoqi;
   public int needFight;
 
   public int getNeedFight()
   {
     return this.needFight;
   }
 
   public void setNeedFight(int needFight)
   {
     this.needFight = needFight;
   }
 
   public int getZuoqi()
   {
     return this.zuoqi;
   }
 
   public void setZuoqi(int zuoqi)
   {
     this.zuoqi = zuoqi;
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
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsignedShort(this.x);
 
     out.putUnsignedShort(this.y);
 
     out.putInt(this.zuoqi);
     out.putUnsigned((short)this.needFight);
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Automatic_Routing_Pack
 * JD-Core Version:    0.6.2
 */