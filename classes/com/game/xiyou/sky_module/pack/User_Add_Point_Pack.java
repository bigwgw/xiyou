 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.Formulary;
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class User_Add_Point_Pack extends BasePack
 {
   public int is_user;
   public CortegeBean cortege;
   public UserRole user;
   int rtn_act;
   int p1;
   int p2;
   int p3;
   int p4;
   int p5;
 
   public int getP1()
   {
     return this.p1;
   }
   public void setP1(int p1) {
     this.p1 = p1;
   }
   public int getP2() {
     return this.p2;
   }
   public void setP2(int p2) {
     this.p2 = p2;
   }
   public int getP3() {
     return this.p3;
   }
   public void setP3(int p3) {
     this.p3 = p3;
   }
   public int getP4() {
     return this.p4;
   }
   public void setP4(int p4) {
     this.p4 = p4;
   }
   public int getP5() {
     return this.p5;
   }
   public void setP5(int p5) {
     this.p5 = p5;
   }
   public int getRtn_act() {
     return this.rtn_act;
   }
   public void setRtn_act(int rtn_act) {
     this.rtn_act = rtn_act;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
     if (this.is_user != 0)
     {
       out.putInt(this.cortege.getId());
       out.putPrefixedString(this.cortege.getName(), 1, getChar(isutf8));
       out.putUnsignedShort(this.cortege.getRoletype());
       out.putUnsigned((short)this.cortege.getWood());
       out.putUnsigned((short)this.cortege.getLvl());
       out.putInt(this.cortege.getHeader() + 110000);
       if (this.cortege.getAttpoint() < 0)
         out.putUnsignedShort(0);
       else {
         out.putUnsignedShort(this.cortege.getAttpoint());
       }
       out.putUnsignedShort(this.cortege.getHp_p());
       out.putUnsignedShort(this.cortege.getAp_p());
       out.putUnsignedShort(this.cortege.getMp_p());
       out.putUnsignedShort(this.cortege.getSp_p());
       out.putPrefixedString(this.cortege.getPoint_type(), 1, getChar(isutf8));
       out.putInt(Formulary.calcNpcMaxHp(this.cortege.getId(), this.cortege.getLvl(), this.cortege.getHp_p(), this.cortege.getCzl(), this.cortege.getHp_ini()));
       out.putInt(Formulary.calcNpcMaxMp(this.cortege.getLvl(), this.cortege.getMp_p(), this.cortege.getCzl(), this.cortege.getMp_ini()));
       out.putInt(Formulary.calcNpcMaxAp(this.cortege.getId(), this.cortege.getLvl(), this.cortege.getAp_p(), this.cortege.getCzl(), this.cortege.getAp_ini()));
       out.putUnsignedShort(Formulary.calcNpcDf(this.cortege.getHp_p(), this.cortege.getLvl()));
       out.putUnsignedShort(Formulary.calcNpcMaxSp1(this.cortege.getId(), this.cortege.getCzl(), this.cortege.getSp_p(), this.cortege.getSp_ini()));
       out.putUnsignedShort(0);
     }
     else {
       out.putInt(0);
       out.putPrefixedString(this.user.getName(), 1, getChar(isutf8));
 
       out.putUnsignedShort(this.user.getRoletype());
 
       out.putUnsigned((short)this.user.getWood());
       out.putUnsigned((short)this.user.getLvl());
 
       out.putInt(this.user.getHeader() + 100000);
 
       if (this.user.getAttpoint() < 0)
         out.putUnsignedShort(0);
       else {
         out.putUnsignedShort(this.user.getAttpoint());
       }
 
       out.putUnsignedShort(this.user.getHp_p());
 
       out.putUnsignedShort(this.user.getAp_p());
 
       out.putUnsignedShort(this.user.getMp_p());
 
       out.putUnsignedShort(this.user.getSp_p());
 
       out.putPrefixedString(this.user.getPoint_type(), 1, getChar(isutf8));
 
       out.putInt(this.user.getMax_hp());
 
       out.putInt(this.user.getMax_mp());
 
       out.putInt(this.user.getAp());
 
       out.putUnsignedShort(this.user.getDf());
 
       out.putUnsignedShort(this.user.getSp());
 
       out.putUnsignedShort(this.user.getMax_weight());
     }
 
     out.putUnsignedShort(this.rtn_act);
     out.putInt(this.p1);
     out.putInt(this.p2);
     out.putInt(this.p3);
     out.putInt(this.p4);
     out.putInt(this.p5);
 
     return out.position() - encode_pos;
   }
   public int getIs_user() {
     return this.is_user;
   }
   public void setIs_user(int is_user) {
     this.is_user = is_user;
   }
   public CortegeBean getCortege() {
     return this.cortege;
   }
   public void setCortege(CortegeBean cortege) {
     this.cortege = cortege;
   }
   public UserRole getUser() {
     return this.user;
   }
   public void setUser(UserRole user) {
     this.user = user;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.User_Add_Point_Pack
 * JD-Core Version:    0.6.2
 */