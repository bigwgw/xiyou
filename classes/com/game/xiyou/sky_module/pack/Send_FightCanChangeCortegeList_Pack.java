 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.SkillLogic;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class Send_FightCanChangeCortegeList_Pack extends BasePack
 {
   ArrayList<CortegeBean> list = new ArrayList();
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.list.size());
     for (CortegeBean bean : this.list)
     {
       out.putInt(bean.getId());
       out.putUnsignedShort(bean.getRoletype());
       out.putUnsigned((short)bean.getWood());
       out.putUnsigned((short)bean.getSex());
       out.putPrefixedString(bean.getName(), 1, getChar(isutf8));
 
       out.putUnsignedShort(bean.getLvl());
       out.putInt(Formulary.calcNpcMaxHp(0, bean.getLvl(), bean.getHp_p(), bean.getCzl(), bean.getHp_ini()));
       out.putInt(Formulary.calcNpcMaxMp(bean.getLvl(), bean.getMp_p(), bean.getCzl(), bean.getMp_ini()));
       out.putInt(bean.getHp());
 
       out.putInt(bean.getMp());
 
       out.putUnsignedShort(Formulary.calcNpcMaxSp(bean.getId(), bean.getCzl(), bean.getSp_p(), bean.getSp_ini()));
 
       out.putInt(bean.getHeader() + 110000);
 
       ArrayList cortegeSkillList = SkillLogic.getCortegeAllSkill(bean.getId());
       if ((cortegeSkillList != null) && (cortegeSkillList.size() > 0)) {
         for (UserSkill skill : cortegeSkillList) {
           out.putUnsigned((short)skill.getSkillid());
         }
         for (int i = 0; i < 4 - cortegeSkillList.size(); i++)
           out.putUnsigned((short)0);
       }
       else {
         out.putUnsigned((short)0);
         out.putUnsigned((short)0);
         out.putUnsigned((short)0);
         out.putUnsigned((short)0);
       }
 
     }
 
     return out.position() - encode_pos;
   }
 
   public ArrayList<CortegeBean> getList()
   {
     return this.list;
   }
 
   public void setList(ArrayList<CortegeBean> list)
   {
     this.list = new ArrayList(list);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Send_FightCanChangeCortegeList_Pack
 * JD-Core Version:    0.6.2
 */