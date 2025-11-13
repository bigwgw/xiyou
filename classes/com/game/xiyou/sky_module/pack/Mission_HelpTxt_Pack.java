 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 import java.io.PrintStream;
 
 public class Mission_HelpTxt_Pack extends BasePack
 {
   String txt = "";
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putPrefixedString(this.txt, 1, getChar(isutf8));
     System.out.println(" Mission_HelpTxt_Pack   =   " + this.txt);
 
     return out.position() - encode_pos;
   }
   public String getTxt() {
     return this.txt;
   }
   public void setTxt(String txt) {
     this.txt = txt;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.Mission_HelpTxt_Pack
 * JD-Core Version:    0.6.2
 */