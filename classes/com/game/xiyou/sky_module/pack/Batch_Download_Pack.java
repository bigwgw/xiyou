 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class Batch_Download_Pack extends BasePack
 {
   private int id;
   private String name;
   private ArrayList<String> list = new ArrayList();
   private ArrayList<String> plist = new ArrayList();
   private ArrayList<String> mlist = new ArrayList();
   private ArrayList<String> flist = new ArrayList();
   private int type = 0;
   private int state = 0;
   private String desc = "";
 
   public int encode(SkymobiBuffer out, boolean isutf8) {
     int encode_pos = out.position();
 
     out.putPrefixedString(this.name, 1, getChar(isutf8));
     out.putPrefixedString(this.desc, 1, getChar(isutf8));
     out.putInt(this.id);
     out.putUnsignedShort(this.list.size() + this.plist.size() + this.mlist.size() + this.flist.size());
     if (this.type != 0) {
       for (int i = 0; i < this.plist.size(); i++) {
         out.putPrefixedString((String)this.plist.get(i) + ".xyp", 1, getChar(isutf8));
       }
 
       for (int i = 0; i < this.mlist.size(); i++) {
         out.putPrefixedString((String)this.mlist.get(i) + ".xya", 1, getChar(isutf8));
       }
 
       for (int i = 0; i < this.flist.size(); i++) {
         out.putPrefixedString((String)this.flist.get(i), 1, getChar(isutf8));
       }
 
       for (int i = 0; i < this.list.size(); i++) {
         if (this.state == 0) {
           if (i < this.list.size() - 1) {
             out.putPrefixedString((String)this.list.get(i) + ".xyp", 1, getChar(isutf8));
           }
           if (i == this.list.size() - 1)
             out.putPrefixedString((String)this.list.get(i) + ".xym", 1);
         }
         else if (this.state == 1) {
           if (i < this.list.size() - 2) {
             out.putPrefixedString((String)this.list.get(i) + ".xyp", 1, getChar(isutf8));
           }
           if ((i == this.list.size() - 2) || (i == this.list.size() - 1))
             out.putPrefixedString((String)this.list.get(i) + ".xym", 1, getChar(isutf8));
         }
         else {
           if (i < this.list.size() - 3) {
             out.putPrefixedString((String)this.list.get(i) + ".xyp", 1, getChar(isutf8));
           }
           if ((i == this.list.size() - 2) || (i == this.list.size() - 1) || (i == this.list.size() - 3))
             out.putPrefixedString((String)this.list.get(i) + ".xym", 1, getChar(isutf8));
         }
       }
     }
     else
     {
       for (int i = 0; i < this.mlist.size(); i++) {
         out.putPrefixedString((String)this.mlist.get(i) + ".xya", 1, getChar(isutf8));
       }
       for (int i = 0; i < this.plist.size(); i++) {
         out.putPrefixedString((String)this.plist.get(i) + ".xyp", 1, getChar(isutf8));
       }
     }
 
     return out.position() - encode_pos;
   }
 
   public int getId() {
     return this.id;
   }
 
   public void setId(int id) {
     this.id = id;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public ArrayList<String> getList() {
     return this.list;
   }
 
   public void setList(ArrayList<String> list) {
     this.list = list;
   }
 
   public int getType() {
     return this.type;
   }
 
   public void setType(int type) {
     this.type = type;
   }
 
   public ArrayList<String> getPlist() {
     return this.plist;
   }
 
   public void setPlist(ArrayList<String> plist) {
     this.plist = plist;
   }
 
   public ArrayList<String> getMlist() {
     return this.mlist;
   }
 
   public void setMlist(ArrayList<String> mlist) {
     this.mlist = mlist;
   }
 
   public ArrayList<String> getFlist() {
     return this.flist;
   }
 
   public void setFlist(ArrayList<String> flist) {
     this.flist = flist;
   }
 
   public int getState() {
     return this.state;
   }
 
   public void setState(int state) {
     this.state = state;
   }
 
   public String getDesc() {
     return this.desc;
   }
 
   public void setDesc(String desc) {
     this.desc = desc;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Batch_Download_Pack
 * JD-Core Version:    0.6.2
 */