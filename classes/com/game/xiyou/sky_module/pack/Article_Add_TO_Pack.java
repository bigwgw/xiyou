 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class Article_Add_TO_Pack extends BasePack
 {
   int type = 0;
   int id = 0;
   String descr = "";
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.type);
     out.putInt(this.id);
     out.putPrefixedString(this.descr, 1, getChar(isutf8));
 
     return out.position() - encode_pos;
   }
 
   public String getDescr()
   {
     return this.descr;
   }
 
   public void setDescr(String descr)
   {
     this.descr = descr;
   }
 
   public int getId()
   {
     return this.id;
   }
 
   public void setId(int id)
   {
     this.id = id;
   }
 
   public int getType()
   {
     return this.type;
   }
 
   public void setType(int type)
   {
     this.type = type;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Article_Add_TO_Pack
 * JD-Core Version:    0.6.2
 */