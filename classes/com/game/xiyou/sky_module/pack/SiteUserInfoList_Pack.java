 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.SiteUserInfo;
 import com.game.xiyou.bean.UserRole;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class SiteUserInfoList_Pack extends BasePack
 {
   public ArrayList<UserRole> sulist = new ArrayList();
   public ArrayList<SiteUserInfo> siteinfo = new ArrayList();
   private int length = 0;
 
   private int Num = 0;
   private int cln_ver = 0;
   private int cid = 0;
   private int show_player_horse = 0;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
     if (this.sulist.size() < this.length) {
       out.putUnsigned((short)this.siteinfo.size());
     }
     else {
       out.putUnsigned((short)getLength());
     }
 
     for (int i = 0; (i < getLength()) && (i < this.siteinfo.size()); i++)
     {
       SiteUserInfo bean = (SiteUserInfo)this.siteinfo.get(i);
       out.putInt(bean.getRoleid());
 
       out.putPrefixedString(bean.getName(), 1, getChar(isutf8));
 
       out.putUnsigned((short)7);
       out.putUnsigned((short)bean.getLvl());
 
       out.putUnsigned((short)bean.getSex());
 
       out.putUnsignedShort(bean.getRoletype());
 
       if (bean.getModeid() == 0) {
         bean.setModeid(1);
       }
       if (bean.getArm_id() == 0) {
         bean.setArm_id(0);
       }
       if (bean.getMymode() > 0)
       {
         out.putInt(bean.getModeid() + 2200000);
         out.putInt(0);
         out.putInt(0);
       }
       else {
         out.putInt(bean.getModeid() + 2000000);
         out.putInt(bean.getArm_id() + 3000000);
         if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC"))) {
           if ((getCid() >= 100) && (getCid() < 1000) && (getCln_ver() >= 127)) {
             if (getShow_player_horse() == 0)
               out.putInt(bean.getZuoqi());
             else
               out.putInt(0);
           }
           else
             out.putInt(0);
         }
         else {
           out.putInt(0);
         }
 
       }
 
       out.putInt(bean.getState());
       out.putUnsignedShort(bean.getX());
 
       out.putUnsignedShort(bean.getY());
     }
 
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
 
   public int getCln_ver() {
     return this.cln_ver;
   }
 
   public void setCln_ver(int clnVer) {
     this.cln_ver = clnVer;
   }
 
   public int getCid() {
     return this.cid;
   }
 
   public void setCid(int cid) {
     this.cid = cid;
   }
 
   public int getShow_player_horse() {
     return this.show_player_horse;
   }
 
   public void setShow_player_horse(int showPlayerHorse) {
     this.show_player_horse = showPlayerHorse;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.SiteUserInfoList_Pack
 * JD-Core Version:    0.6.2
 */