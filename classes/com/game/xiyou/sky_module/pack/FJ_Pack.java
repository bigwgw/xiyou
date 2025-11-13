 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.logic.Formulary;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class FJ_Pack extends BasePack
 {
   public ArrayList<CortegeBean> fj_list = new ArrayList();
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.fj_list.size());
 
     for (int i = 0; (i < 3) && (i < this.fj_list.size()); i++)
     {
       CortegeBean bean = (CortegeBean)this.fj_list.get(i);
       out.putInt(bean.getId());
 
       out.putFixupLengthString(bean.getName(), 1, getChar(isutf8));
 
       out.putUnsignedShort(bean.getLvl());
 
       out.putUnsigned((short)bean.getSex());
 
       out.putUnsignedShort(bean.getRoletype());
 
       out.putInt(bean.getHp());
 
       out.putInt(bean.getMp());
 
       int max_hp = Formulary.calcNpcMaxHp(0, bean.getLvl(), bean.getHp_p(), bean.getCzl(), bean.getHp_ini());
       out.putInt(max_hp);
       int max_mp = Formulary.calcNpcMaxMp(bean.getLvl(), bean.getMp_p(), bean.getCzl(), bean.getMp_ini());
       out.putInt(max_mp);
       int exp = bean.getExp();
       if (bean.getExp() < 0) exp = 1;
       out.putInt(exp);
       int pic = Integer.valueOf(bean.getPic()).intValue();
       out.putInt(pic);
       out.putInt(bean.getResourceid());
     }
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.FJ_Pack
 * JD-Core Version:    0.6.2
 */