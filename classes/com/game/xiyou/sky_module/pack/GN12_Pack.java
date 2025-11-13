 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.mtk.bean.GN_Item_Bean;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class GN12_Pack extends BasePack
 {
   public ArrayList<GN_Item_Bean> list = new ArrayList();
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     for (GN_Item_Bean bean : this.list)
     {
       out.putUnsignedShort(bean.getId());
       out.putPrefixedString(bean.getName(), 1, getChar(isutf8));
       out.putUnsignedShort(bean.getF_id());
       out.putUnsigned((short)bean.getType());
       out.putUnsignedShort(bean.getAct_id());
       out.putInt(bean.getP1());
       out.putInt(bean.getP2());
       out.putInt(bean.getP3());
       out.putInt(bean.getP4());
       out.putInt(bean.getP5());
     }
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.GN12_Pack
 * JD-Core Version:    0.6.2
 */