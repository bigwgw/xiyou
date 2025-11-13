 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.mtk.bean.Subarea_Info;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class Subarea_Pack extends BasePack
 {
   public ArrayList<Subarea_Info> list = new ArrayList();
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     for (Subarea_Info si : this.list)
     {
       out.putUnsigned((short)si.getId());
       out.putPrefixedString(si.getFull_name(), 1, getChar(isutf8));
       out.putUnsigned((short)si.getStyle());
       out.putUnsigned((short)si.getState());
 
       out.putUnsignedShort(si.getMod_dstid());
 
       out.putUnsigned((short)si.getR());
       out.putUnsigned((short)si.getG());
       out.putUnsigned((short)si.getB());
 
       out.putPrefixedString(si.getDescr(), 1, getChar(isutf8));
     }
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Subarea_Pack
 * JD-Core Version:    0.6.2
 */