 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.mtk.bean.FightRoleInfo;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class FightChaneRole_Pack extends BasePack
 {
   public ArrayList<FightRoleInfo> fRInfos = new ArrayList();
   public boolean need_ch_ID;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.fRInfos.size());
     for (FightRoleInfo frInfo : this.fRInfos)
     {
       int index_id = frInfo.getIndexID();
       if (this.need_ch_ID)
       {
         if (index_id > 3)
         {
           index_id -= 4;
         }
         else
         {
           index_id += 4;
         }
       }
 
       out.putUnsigned((short)index_id);
 
       out.putUnsignedShort(frInfo.getRoletype());
       out.putUnsigned((short)frInfo.getSex());
       out.putUnsigned((short)frInfo.getWood());
       out.putUnsignedShort(frInfo.getState());
       out.putPrefixedString(frInfo.getName(), 1, getChar(isutf8));
 
       out.putUnsignedShort(frInfo.getLvl());
       out.putInt(frInfo.getMaxHp());
       out.putInt(frInfo.getMaxMp());
       out.putInt(frInfo.getHp());
 
       out.putInt(frInfo.getMp());
 
       out.putUnsigned((short)frInfo.getSpeed());
       if (frInfo.getObj_type() == 1) {
         if (frInfo.getHasupdate() == 1) {
           out.putInt(frInfo.getModeid() + 2200000);
           out.putInt(0);
           out.putInt(frInfo.getHeader() + 100000);
         } else {
           out.putInt(frInfo.getModeid() + 2000000);
           out.putInt(frInfo.getArm_id() + 3000000);
           out.putInt(frInfo.getHeader() + 100000);
         }
 
       }
       else
       {
         out.putInt(frInfo.getModeid() + 2200000);
         out.putInt(frInfo.getArm_id());
         out.putInt(frInfo.getHeader() + 110000);
       }
 
       out.putUnsigned((short)frInfo.getSkill_1());
       out.putUnsigned((short)frInfo.getSkill_2());
       out.putUnsigned((short)frInfo.getSkill_3());
       out.putUnsigned((short)frInfo.getSkill_4());
 
       out.putUnsigned((short)frInfo.getObj_type());
       out.putInt(frInfo.getRole_id());
     }
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.FightChaneRole_Pack
 * JD-Core Version:    0.6.2
 */