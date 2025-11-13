 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.bean.UserRole;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class SiteUserList_pack extends BasePack
 {
   public ArrayList<UserRole> sulist = new ArrayList();
 
   private int length = 0;
 
   private int Num = 0;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putPrefixedString(((UserRole)this.sulist.get(0)).getName(), 1, getChar(isutf8));
 
     return out.position() - encode_pos;
   }
 
   public int getLength()
   {
     return this.length;
   }
 
   public void setLength(int length) {
     this.length = length;
   }
 
   public int getNum() {
     return this.Num;
   }
 
   public void setNum(int num) {
     this.Num = num;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.SiteUserList_pack
 * JD-Core Version:    0.6.2
 */