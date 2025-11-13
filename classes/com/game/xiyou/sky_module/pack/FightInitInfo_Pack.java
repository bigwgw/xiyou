 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.mtk.bean.FightRoleInfo;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class FightInitInfo_Pack extends BasePack
 {
   int site_type;
   int fight_mode;
   String enemyName = "";
   String ownSideName = "";
   int[] fight_site;
   public boolean need_ch_ID;
   public ArrayList<FightRoleInfo> fRInfos = new ArrayList();
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.fight_mode);
 
     out.putUnsigned((short)this.site_type);
 
     if (this.fight_site != null) {
       out.putUnsigned((short)this.fight_site[0]);
       out.putUnsigned((short)this.fight_site[1]);
       out.putUnsigned((short)this.fight_site[2]);
       out.putUnsigned((short)this.fight_site[3]);
     } else {
       out.putUnsigned((short)0);
       out.putUnsigned((short)0);
       out.putUnsigned((short)0);
       out.putUnsigned((short)0);
     }
     if ((this.enemyName == null) || (this.enemyName.equals(""))) this.enemyName = "敌兵";
 
     out.putPrefixedString(this.ownSideName, 1, getChar(isutf8));
 
     out.putPrefixedString(this.enemyName, 1, getChar(isutf8));
 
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
 
       if (frInfo.getObj_type() == 1)
       {
         if (frInfo.getHasupdate() == 1) {
           out.putInt(frInfo.getModeid() + 2200000);
           out.putInt(0);
           out.putInt(frInfo.getHeader() + 100000);
         } else if (frInfo.getHasupdate() == 2) {
           out.putInt(2200315);
           out.putInt(0);
           out.putInt(frInfo.getHeader() + 100000);
         } else if (frInfo.getHasupdate() == 3) {
           out.putInt(2200316);
           out.putInt(0);
           out.putInt(frInfo.getHeader() + 100000);
         } else {
           out.putInt(frInfo.getModeid() + 2000000);
           out.putInt(frInfo.getArm_id() + 3000000);
           out.putInt(frInfo.getHeader() + 100000);
         }
       } else {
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
 
   public int[] getFight_site()
   {
     return this.fight_site;
   }
 
   public void setFight_site(int[] fightSite)
   {
     this.fight_site = fightSite;
   }
 
   public String getEnemyName()
   {
     return this.enemyName;
   }
 
   public void setEnemyName(String enemyName) {
     this.enemyName = enemyName;
     if (enemyName == null)
     {
       enemyName = "";
     }
   }
 
   public int getSite_type() {
     return this.site_type;
   }
 
   public void setSite_type(int site_type) {
     this.site_type = site_type;
   }
 
   public int getFight_mode()
   {
     return this.fight_mode;
   }
 
   public void setFight_mode(int fight_mode)
   {
     this.fight_mode = fight_mode;
   }
 
   public String getOwnSideName()
   {
     return this.ownSideName;
   }
 
   public void setOwnSideName(String ownSideName)
   {
     this.ownSideName = ownSideName;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.FightInitInfo_Pack
 * JD-Core Version:    0.6.2
 */