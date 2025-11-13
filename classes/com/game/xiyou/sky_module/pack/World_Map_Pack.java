 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.bean.WorldMapBean;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class World_Map_Pack extends BasePack
 {
   int type = 0;
   String title = "";
   int option = 0;
   int map_element = 0;
   int mapid = 0;
   ArrayList<WorldMapBean> line = new ArrayList();
   ArrayList<WorldMapBean> list = new ArrayList();
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
     out.putUnsigned((short)this.type);
 
     if ((this.mapid == 0) || (this.mapid == 14))
       out.putInt(0);
     else {
       out.putInt(5190000 + this.mapid);
     }
 
     out.putPrefixedString(this.title, 1, getChar(isutf8));
 
     out.putUnsignedShort(this.option);
 
     out.putUnsignedShort(this.line.size());
 
     out.putUnsignedShort(this.list.size());
 
     for (int i = 0; i < this.line.size(); i++) {
       WorldMapBean bean = (WorldMapBean)this.line.get(i);
       out.putUnsignedShort(bean.getX1());
 
       out.putUnsignedShort(bean.getY1());
 
       out.putUnsignedShort(bean.getX2());
 
       out.putUnsignedShort(bean.getY2());
     }
 
     for (int i = 0; i < this.list.size(); i++) {
       WorldMapBean bean = (WorldMapBean)this.list.get(i);
       out.putUnsignedShort(bean.getSiteid());
 
       out.putUnsignedShort(bean.getX1());
 
       out.putUnsignedShort(bean.getY1());
 
       out.putUnsigned((short)bean.getState());
 
       out.putPrefixedString(bean.getName(), 1, getChar(isutf8));
 
       if (bean.getSite_info() == null)
         out.putPrefixedString("", 1, getChar(isutf8));
       else {
         out.putPrefixedString(bean.getSite_info(), 1, getChar(isutf8));
       }
 
     }
 
     return out.position() - encode_pos;
   }
 
   public ArrayList<WorldMapBean> getLine() {
     return this.line;
   }
 
   public void setLine(ArrayList<WorldMapBean> line) {
     this.line = line;
   }
 
   public ArrayList<WorldMapBean> getList() {
     return this.list;
   }
 
   public void setList(ArrayList<WorldMapBean> list) {
     this.list = list;
   }
 
   public int getOption() {
     return this.option;
   }
 
   public void setOption(int option) {
     this.option = option;
   }
 
   public int getMap_element() {
     return this.map_element;
   }
   public void setMap_element(int map_element) {
     this.map_element = map_element;
   }
   public String getTitle() {
     return this.title;
   }
   public void setTitle(String title) {
     this.title = title;
   }
   public int getType() {
     return this.type;
   }
   public void setType(int type) {
     this.type = type;
   }
 
   public int getMapid() {
     return this.mapid;
   }
 
   public void setMapid(int mapid) {
     this.mapid = mapid;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.World_Map_Pack
 * JD-Core Version:    0.6.2
 */