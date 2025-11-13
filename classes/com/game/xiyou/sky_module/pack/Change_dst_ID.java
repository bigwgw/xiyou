 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class Change_dst_ID extends BasePack
 {
   int new_dst_id;
   int act_id;
   int p1;
   int p2;
   int p3;
   int p4;
   int p5;
 
   public int getAct_id()
   {
     return this.act_id;
   }
 
   public void setAct_id(int act_id)
   {
     this.act_id = act_id;
   }
 
   public int getNew_dst_id()
   {
     return this.new_dst_id;
   }
 
   public void setNew_dst_id(int new_dst_id)
   {
     this.new_dst_id = new_dst_id;
   }
 
   public int getP1()
   {
     return this.p1;
   }
 
   public void setP1(int p1)
   {
     this.p1 = p1;
   }
 
   public int getP2()
   {
     return this.p2;
   }
 
   public void setP2(int p2)
   {
     this.p2 = p2;
   }
 
   public int getP3()
   {
     return this.p3;
   }
 
   public void setP3(int p3)
   {
     this.p3 = p3;
   }
 
   public int getP4()
   {
     return this.p4;
   }
 
   public void setP4(int p4)
   {
     this.p4 = p4;
   }
 
   public int getP5()
   {
     return this.p5;
   }
 
   public void setP5(int p5)
   {
     this.p5 = p5;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putInt(this.new_dst_id);
     out.putUnsignedShort(this.act_id);
     out.putInt(this.p1);
     out.putInt(this.p2);
     out.putInt(this.p3);
     out.putInt(this.p4);
     out.putInt(this.p5);
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Change_dst_ID
 * JD-Core Version:    0.6.2
 */