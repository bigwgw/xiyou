 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.bean.InfoShow;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class Info_Show_Pack extends BasePack
 {
   public ArrayList<InfoShow> list = new ArrayList();
 
   public int encode(SkymobiBuffer out, boolean isutf8) {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.list.size());
     for (int i = 0; i < this.list.size(); i++) {
       InfoShow info = new InfoShow();
       info = (InfoShow)this.list.get(i);
       out.putUnsignedShort(info.getId());
       out.putUnsigned((short)info.getIsUser());
       out.putPrefixedString(info.getContent(), 1, getChar(isutf8));
       out.putUnsigned((short)info.getType());
       out.putUnsigned((short)info.getStyle());
       out.putUnsignedShort(info.getAct_id());
       out.putInt(info.getP1());
       out.putInt(info.getP2());
       out.putInt(info.getP3());
       out.putInt(info.getP4());
       out.putInt(info.getP5());
     }
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Info_Show_Pack
 * JD-Core Version:    0.6.2
 */