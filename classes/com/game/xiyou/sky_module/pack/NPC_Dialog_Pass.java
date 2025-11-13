 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class NPC_Dialog_Pass extends BasePack
 {
   int type;
   int siteid;
   int x;
   int y;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.type);
 
     out.putInt(this.siteid);
 
     out.putUnsignedShort(this.x);
 
     out.putUnsignedShort(this.y);
 
     return out.position() - encode_pos;
   }
 
   public int getSiteid()
   {
     return this.siteid;
   }
 
   public void setSiteid(int siteid)
   {
     this.siteid = siteid;
   }
 
   public int getType()
   {
     return this.type;
   }
 
   public void setType(int type) {
     this.type = type;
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.NPC_Dialog_Pass
 * JD-Core Version:    0.6.2
 */