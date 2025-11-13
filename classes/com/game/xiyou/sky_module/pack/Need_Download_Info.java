 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class Need_Download_Info extends BasePack
 {
   public int need_update;
   public String update_name = "";
   public ArrayList<String> info = new ArrayList();
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putInt(this.need_update);
     out.putPrefixedString(this.update_name, 1, getChar(isutf8));
 
     return out.position() - encode_pos;
   }
 
   public ArrayList<String> getInfo() {
     return this.info;
   }
   public void setInfo(ArrayList<String> info) {
     this.info = info;
   }
   public int getNeed_update() {
     return this.need_update;
   }
   public void setNeed_update(int needUpdate) {
     this.need_update = needUpdate;
   }
   public String getUpdate_name() {
     return this.update_name;
   }
   public void setUpdate_name(String updateName) {
     this.update_name = updateName;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Need_Download_Info
 * JD-Core Version:    0.6.2
 */