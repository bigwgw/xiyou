 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class MsgBox_Pack extends BasePack
 {
   String text = "";
   String but_name = "";
   String but_c_name = "";
   int mtype = 0;
   short type = 1;
   int img_id;
   int act_id = 0;
   int p1;
   int p2;
   int p3;
   int p4;
   int p5;
   int act_c_id = 0;
   int c_p1;
   int c_p2;
   int c_p3;
   int c_p4;
   int c_p5;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsignedShort(this.mtype);
     out.putUnsigned(this.type);
     out.putPrefixedString(this.text, 2, getChar(isutf8));
     out.putPrefixedString(this.but_name, 1, getChar(isutf8));
 
     out.putUnsignedShort(this.act_id);
 
     out.putInt(getP1());
     out.putInt(getP2());
     out.putInt(getP3());
     out.putInt(getP4());
     out.putInt(getP5());
 
     out.putPrefixedString(this.but_c_name, 1, getChar(isutf8));
 
     out.putUnsignedShort(this.act_c_id);
 
     out.putInt(getC_p1());
     out.putInt(getC_p2());
     out.putInt(getC_p3());
     out.putInt(getC_p4());
     out.putInt(getC_p5());
 
     out.putInt(this.img_id);
 
     return out.position() - encode_pos;
   }
 
   public int getAct_id()
   {
     return this.act_id;
   }
   public void setAct_id(int act_id) {
     this.act_id = act_id;
   }
   public int getP1() {
     return this.p1;
   }
   public void setP1(int p1) {
     this.p1 = p1;
   }
   public int getP2() {
     return this.p2;
   }
   public void setP2(int p2) {
     this.p2 = p2;
   }
   public int getP3() {
     return this.p3;
   }
   public void setP3(int p3) {
     this.p3 = p3;
   }
   public int getP4() {
     return this.p4;
   }
   public void setP4(int p4) {
     this.p4 = p4;
   }
   public int getP5() {
     return this.p5;
   }
   public void setP5(int p5) {
     this.p5 = p5;
   }
   public String getText() {
     return this.text;
   }
   public void setText(String text) {
     this.text = text;
   }
   public short getType() {
     return this.type;
   }
   public void setType(short type) {
     this.type = type;
   }
 
   public String getBut_name()
   {
     return this.but_name;
   }
 
   public void setBut_name(String but_name)
   {
     this.but_name = but_name;
   }
 
   public int getAct_c_id()
   {
     return this.act_c_id;
   }
 
   public void setAct_c_id(int act_c_id)
   {
     this.act_c_id = act_c_id;
   }
 
   public String getBut_c_name()
   {
     return this.but_c_name;
   }
 
   public void setBut_c_name(String but_c_name)
   {
     this.but_c_name = but_c_name;
   }
 
   public int getC_p1()
   {
     return this.c_p1;
   }
 
   public void setC_p1(int c_p1)
   {
     this.c_p1 = c_p1;
   }
 
   public int getC_p2()
   {
     return this.c_p2;
   }
 
   public void setC_p2(int c_p2)
   {
     this.c_p2 = c_p2;
   }
 
   public int getC_p3()
   {
     return this.c_p3;
   }
 
   public void setC_p3(int c_p3)
   {
     this.c_p3 = c_p3;
   }
 
   public int getC_p4()
   {
     return this.c_p4;
   }
 
   public void setC_p4(int c_p4)
   {
     this.c_p4 = c_p4;
   }
 
   public int getC_p5()
   {
     return this.c_p5;
   }
 
   public void setC_p5(int c_p5)
   {
     this.c_p5 = c_p5;
   }
 
   public int getImg_id()
   {
     return this.img_id;
   }
 
   public void setImg_id(int img_id)
   {
     this.img_id = img_id;
   }
 
   public int getMtype()
   {
     return this.mtype;
   }
 
   public void setMtype(int mtype)
   {
     this.mtype = mtype;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.MsgBox_Pack
 * JD-Core Version:    0.6.2
 */