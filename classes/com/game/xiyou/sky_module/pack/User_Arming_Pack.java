 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.bean.Arming_Bean;
 import com.skymobi.buffer.SkymobiBuffer;
 import java.util.ArrayList;
 
 public class User_Arming_Pack extends BasePack
 {
   String name;
   int roletype;
   int lvl;
   int header;
   int attpoint;
   int hp;
   int mp;
   int ap;
   int df;
   int sp;
   int weight;
   int rtn_act;
   int p1;
   int p2;
   int p3;
   int p4;
   int p5;
   public ArrayList<Arming_Bean> list = new ArrayList();
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
     out.putPrefixedString(this.name, 1, getChar(isutf8));
 
     out.putUnsignedShort(this.roletype);
 
     out.putUnsigned((short)this.lvl);
 
     out.putUnsignedShort(this.hp);
 
     out.putUnsignedShort(this.mp);
 
     out.putUnsignedShort(this.ap);
 
     out.putUnsignedShort(this.df);
 
     out.putUnsignedShort(this.sp);
 
     out.putUnsignedShort(this.weight);
 
     out.putUnsignedShort(this.rtn_act);
     out.putInt(this.p1);
     out.putInt(this.p2);
     out.putInt(this.p3);
     out.putInt(this.p4);
     out.putInt(this.p5);
     for (Arming_Bean bean : this.list) {
       out.putUnsigned((short)bean.getIs_use());
 
       out.putInt(bean.getId());
 
       out.putPrefixedString(bean.getName(), 1, getChar(isutf8));
 
       int type = 0;
       if (bean.getType() == 1)
         type = 0;
       else if (bean.getType() == 6)
         type = 5;
       else if (bean.getType() == 2)
         type = 4;
       else if (bean.getType() == 3)
         type = 3;
       else if (bean.getType() == 4)
         type = 1;
       else if (bean.getType() == 5) {
         type = 2;
       }
       out.putUnsigned((short)type);
 
       out.putInt(300000 + Integer.valueOf(bean.getPic()).intValue());
       out.putUnsigned((short)bean.getLevel());
 
       out.putUnsigned((short)bean.getWeight());
 
       out.putPrefixedString(bean.getXG(), 1, getChar(isutf8));
 
       out.putPrefixedString(bean.getDesc(), 2, getChar(isutf8));
 
       int xq = 0;
       if (bean.getXq_1() != 0) {
         xq = 1;
       }
       if (bean.getXq_2() != 0) {
         xq += 2;
       }
       if (bean.getXq_3() != 0) {
         xq += 4;
       }
 
       out.putUnsigned((short)xq);
     }
 
     return out.position() - encode_pos;
   }
 
   public int getAp()
   {
     return this.ap;
   }
 
   public void setAp(int ap) {
     this.ap = ap;
   }
 
   public int getAttpoint() {
     return this.attpoint;
   }
 
   public void setAttpoint(int attpoint) {
     this.attpoint = attpoint;
   }
 
   public int getDf() {
     return this.df;
   }
 
   public void setDf(int df) {
     this.df = df;
   }
 
   public int getHeader() {
     return this.header;
   }
 
   public void setHeader(int header) {
     this.header = header;
   }
 
   public int getHp() {
     return this.hp;
   }
 
   public void setHp(int hp) {
     this.hp = hp;
   }
 
   public ArrayList<Arming_Bean> getList() {
     return this.list;
   }
 
   public void setList(ArrayList<Arming_Bean> list) {
     this.list = list;
   }
 
   public int getLvl() {
     return this.lvl;
   }
 
   public void setLvl(int lvl) {
     this.lvl = lvl;
   }
 
   public int getMp() {
     return this.mp;
   }
 
   public void setMp(int mp) {
     this.mp = mp;
   }
 
   public String getName() {
     return this.name;
   }
 
   public void setName(String name) {
     this.name = name;
   }
 
   public int getRoletype() {
     return this.roletype;
   }
 
   public void setRoletype(int roletype) {
     this.roletype = roletype;
   }
 
   public int getSp() {
     return this.sp;
   }
 
   public void setSp(int sp) {
     this.sp = sp;
   }
 
   public int getWeight() {
     return this.weight;
   }
 
   public void setWeight(int weight) {
     this.weight = weight;
   }
 
   public int getP1() {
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.User_Arming_Pack
 * JD-Core Version:    0.6.2
 */