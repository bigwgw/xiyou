 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.bean.NPCBean;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class NpcList_Pack extends BasePack
 {
   private int length = 0;
 
   public ArrayList<NPCBean> npclist = new ArrayList();
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
     out.putUnsigned((short)getLength());
 
     for (int i = 0; i < this.npclist.size(); i++)
     {
       NPCBean bean = (NPCBean)this.npclist.get(i);
       out.putInt(bean.getNpcid());
 
       out.putPrefixedString(bean.getName(), 1, getChar(isutf8));
 
       out.putUnsignedShort(bean.getType_id());
 
       out.putInt(bean.getAp() + 5000000);
 
       out.putUnsignedShort(bean.getX());
 
       out.putUnsignedShort(bean.getY());
 
       if ((bean.getNpcid() >= 10738) && (bean.getNpcid() <= 10747)) {
         if ((bean.getNpcid() == 10740) || (bean.getNpcid() == 10741))
           out.putInt(bean.getResourceid() + 1700000);
         else
           out.putInt(bean.getResourceid() + 1600000);
       }
       else {
         out.putInt(bean.getResourceid() + 2200000);
       }
 
       out.putInt(0);
       out.putUnsigned((short)bean.getXulie());
       if (bean.getHeader() == 0)
         out.putInt(0);
       else {
         out.putInt(110000 + bean.getHeader());
       }
 
       out.putPrefixedString(bean.getContent(), 2, getChar(isutf8));
 
       out.putUnsigned((short)bean.getAI());
 
       out.putUnsigned((short)bean.getFx());
 
       out.putUnsigned((short)bean.getFly_type());
     }
 
     return out.position() - encode_pos;
   }
 
   public int getLength()
   {
     return this.length;
   }
 
   public void setLength(int length)
   {
     this.length = length;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.NpcList_Pack
 * JD-Core Version:    0.6.2
 */