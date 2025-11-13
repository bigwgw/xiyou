 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class HelpBox_Pack extends BasePack
 {
   int type = 1;
   int site_type = 1;
   int box_x = 0;
   int box_y = 0;
   int box_w = 0;
   int box_h = 0;
   String text = "";
   int act_id = 0;
   int act_p1 = 0;
   int act_p2 = 0;
   int act_p3 = 0;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.type);
     out.putUnsigned((short)this.site_type);
 
     out.putUnsignedShort(this.box_x);
     out.putUnsignedShort(this.box_y);
     out.putUnsignedShort(this.box_w);
     out.putUnsignedShort(this.box_h);
 
     out.putPrefixedString(this.text, 1, getChar(isutf8));
 
     out.putUnsignedShort(this.act_id);
     out.putInt(this.act_p1);
     out.putInt(this.act_p2);
     out.putInt(this.act_p3);
 
     return out.position() - encode_pos;
   }
 
   public int getAct_id()
   {
     return this.act_id;
   }
 
   public void setAct_id(int act_id)
   {
     this.act_id = act_id;
   }
 
   public int getAct_p1()
   {
     return this.act_p1;
   }
 
   public void setAct_p1(int act_p1)
   {
     this.act_p1 = act_p1;
   }
 
   public int getAct_p2()
   {
     return this.act_p2;
   }
 
   public void setAct_p2(int act_p2)
   {
     this.act_p2 = act_p2;
   }
 
   public int getAct_p3()
   {
     return this.act_p3;
   }
 
   public void setAct_p3(int act_p3)
   {
     this.act_p3 = act_p3;
   }
 
   public int getBox_h()
   {
     return this.box_h;
   }
 
   public void setBox_h(int box_h)
   {
     this.box_h = box_h;
   }
 
   public int getBox_w()
   {
     return this.box_w;
   }
 
   public void setBox_w(int box_w)
   {
     this.box_w = box_w;
   }
 
   public int getBox_x()
   {
     return this.box_x;
   }
 
   public void setBox_x(int box_x)
   {
     this.box_x = box_x;
   }
 
   public int getBox_y()
   {
     return this.box_y;
   }
 
   public void setBox_y(int box_y)
   {
     this.box_y = box_y;
   }
 
   public int getSite_type()
   {
     return this.site_type;
   }
 
   public void setSite_type(int site_type)
   {
     this.site_type = site_type;
   }
 
   public String getText()
   {
     return this.text;
   }
 
   public void setText(String text)
   {
     this.text = text;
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.HelpBox_Pack
 * JD-Core Version:    0.6.2
 */