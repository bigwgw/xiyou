 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class HelpTxt_Pack extends BasePack
 {
   int state = 0;
   String txt = "";
   int npcid = 0;
 
   public int getNpcid() {
     return this.npcid;
   }
 
   public void setNpcid(int npcid)
   {
     this.npcid = npcid;
   }
 
   public int getState()
   {
     return this.state;
   }
 
   public void setState(int state)
   {
     this.state = state;
   }
 
   public String getTxt()
   {
     return this.txt;
   }
 
   public void setTxt(String txt)
   {
     this.txt = txt;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.state);
     out.putInt(this.npcid);
     out.putPrefixedString(this.txt, 1, getChar(isutf8));
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.HelpTxt_Pack
 * JD-Core Version:    0.6.2
 */