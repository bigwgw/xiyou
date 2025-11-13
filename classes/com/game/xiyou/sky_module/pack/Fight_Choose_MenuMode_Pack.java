 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class Fight_Choose_MenuMode_Pack extends BasePack
 {
   int type = 0;
   public boolean newpack = false;
   public int choose_mode_0;
   public int choose_mode_1;
   public int choose_mode_2;
   public int choose_mode_3;
 
   public int getChoose_mode_0()
   {
     return this.choose_mode_0;
   }
 
   public void setChoose_mode_0(int chooseMode_0) {
     this.choose_mode_0 = chooseMode_0;
   }
 
   public int getChoose_mode_1() {
     return this.choose_mode_1;
   }
 
   public void setChoose_mode_1(int chooseMode_1) {
     this.choose_mode_1 = chooseMode_1;
   }
 
   public int getChoose_mode_2() {
     return this.choose_mode_2;
   }
 
   public void setChoose_mode_2(int chooseMode_2) {
     this.choose_mode_2 = chooseMode_2;
   }
 
   public int getChoose_mode_3() {
     return this.choose_mode_3;
   }
 
   public void setChoose_mode_3(int chooseMode_3) {
     this.choose_mode_3 = chooseMode_3;
   }
 
   public int getType() {
     return this.type;
   }
 
   public void setType(int type) {
     this.type = type;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8) {
     int encode_pos = out.position();
     if (this.newpack) {
       out.putUnsignedShort(this.choose_mode_0);
       out.putUnsignedShort(this.choose_mode_1);
       out.putUnsignedShort(this.choose_mode_2);
       out.putUnsignedShort(this.choose_mode_3);
     }
     else {
       out.putUnsignedShort(this.type);
     }
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Fight_Choose_MenuMode_Pack
 * JD-Core Version:    0.6.2
 */