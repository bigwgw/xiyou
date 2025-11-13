 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.mtk.bean.Msg_New_Type;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class MsgBox_New_Pack extends BasePack
 {
   ArrayList<Msg_New_Type> list = new ArrayList();
   String text = "";
   String but_name = "";
   String but_c_name = "";
   int mtype = 0;
   short type = 1;
   int img_id = 0;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsignedShort(this.mtype);
     out.putUnsigned(this.type);
     out.putPrefixedString(this.text, 2, getChar(isutf8));
 
     out.putUnsignedShort(this.list.size());
     for (Msg_New_Type bean : this.list)
     {
       out.putPrefixedString(bean.getButton_name(), 1, getChar(isutf8));
 
       out.putUnsignedShort(bean.getAct_id());
 
       out.putInt(bean.getP1());
       out.putInt(bean.getP2());
       out.putInt(bean.getP3());
       out.putInt(bean.getP4());
       out.putInt(bean.getP5());
     }
 
     out.putInt(this.img_id);
 
     return out.position() - encode_pos;
   }
 
   public ArrayList<Msg_New_Type> getList()
   {
     return this.list;
   }
 
   public void setList(ArrayList<Msg_New_Type> list)
   {
     this.list = new ArrayList(list);
   }
 
   public int getAct_id()
   {
     return this.act_id;
   }
   public void setAct_id(int act_id) {
     this.act_id = act_id;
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
 
   public String getBut_c_name()
   {
     return this.but_c_name;
   }
 
   public void setBut_c_name(String but_c_name)
   {
     this.but_c_name = but_c_name;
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.MsgBox_New_Pack
 * JD-Core Version:    0.6.2
 */