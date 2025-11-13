 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class FJ_Map_Pack extends BasePack
 {
   public ArrayList<CortegeBean> fj_list = new ArrayList();
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     if (this.fj_list.size() > 3)
       out.putUnsigned((short)3);
     else {
       out.putUnsigned((short)this.fj_list.size());
     }
     for (int i = 0; (i < 3) && (i < this.fj_list.size()); i++)
     {
       CortegeBean bean = (CortegeBean)this.fj_list.get(i);
       out.putInt(bean.getId());
       out.putPrefixedString(bean.getName(), 1, getChar(isutf8));
 
       out.putUnsignedShort(bean.getLvl());
       out.putUnsigned((short)bean.getSex());
       out.putUnsigned((short)bean.getWood());
       out.putUnsignedShort(bean.getRoletype());
       out.putInt(bean.getHp());
       out.putInt(bean.getMp());
       out.putInt(Formulary.calcNpcMaxHp(bean.getId(), bean.getLvl(), bean.getHp_p(), bean.getCzl(), bean.getHp_ini()));
       out.putInt(Formulary.calcNpcMaxMp(bean.getLvl(), bean.getHp_p(), bean.getCzl(), bean.getHp_ini()));
       int exp = bean.getExp();
       if (bean.getExp() < 0) exp = 1;
       exp = SanGuoLogic.getNextLvlNeedExpCount(bean.getLvl()) - bean.getExp();
       out.putInt(exp);
       int header = bean.getHeader();
 
       out.putInt(header + 110000);
       out.putInt(bean.getResourceid() + 2200000);
     }
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.FJ_Map_Pack
 * JD-Core Version:    0.6.2
 */