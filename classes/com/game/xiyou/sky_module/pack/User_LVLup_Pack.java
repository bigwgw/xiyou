 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class User_LVLup_Pack extends BasePack
 {
   int lvl;
   int lvl2;
   int hp;
   int mp;
   int ap;
   int df;
   int sp;
   int weight;
   String content;
   String button;
   int act;
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.lvl);
 
     out.putUnsigned((short)this.lvl2);
 
     out.putUnsignedShort(this.hp);
 
     out.putUnsignedShort(this.mp);
 
     out.putUnsignedShort(this.ap);
 
     out.putUnsignedShort(this.df);
 
     out.putUnsignedShort(this.sp);
 
     out.putUnsignedShort(this.weight);
 
     out.putPrefixedString(this.content, 1, getChar(isutf8));
     out.putPrefixedString(this.button, 1, getChar(isutf8));
     out.putUnsignedShort(this.act);
 
     return out.position() - encode_pos;
   }
 
   public int getAct() {
     return this.act;
   }
   public void setAct(int act) {
     this.act = act;
   }
   public int getAp() {
     return this.ap;
   }
   public void setAp(int ap) {
     this.ap = ap;
   }
   public String getContent() {
     return this.content;
   }
   public void setContent(String content) {
     this.content = content;
   }
   public int getDf() {
     return this.df;
   }
   public void setDf(int df) {
     this.df = df;
   }
   public int getHp() {
     return this.hp;
   }
   public void setHp(int hp) {
     this.hp = hp;
   }
   public int getLvl() {
     return this.lvl;
   }
   public void setLvl(int lvl) {
     this.lvl = lvl;
   }
   public int getLvl2() {
     return this.lvl2;
   }
   public void setLvl2(int lvl2) {
     this.lvl2 = lvl2;
   }
   public int getMp() {
     return this.mp;
   }
   public void setMp(int mp) {
     this.mp = mp;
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
 
   public String getButton() {
     return this.button;
   }
 
   public void setButton(String button) {
     this.button = button;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.User_LVLup_Pack
 * JD-Core Version:    0.6.2
 */