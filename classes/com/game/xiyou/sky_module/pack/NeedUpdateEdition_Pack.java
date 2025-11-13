 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class NeedUpdateEdition_Pack extends BasePack
 {
   String url = "";
   int exit = 0;
   String msg = "";
   int ver = 0;
 
   public String getUrl()
   {
     return this.url;
   }
 
   public void setUrl(String url)
   {
     this.url = url;
   }
 
   public int getExit()
   {
     return this.exit;
   }
 
   public void setExit(int exit)
   {
     this.exit = exit;
   }
 
   public String getMsg()
   {
     return this.msg;
   }
 
   public void setMsg(String msg)
   {
     this.msg = msg;
   }
 
   public int getVer()
   {
     return this.ver;
   }
 
   public void setVer(int ver)
   {
     this.ver = ver;
   }
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
 
     out.putUnsigned((short)this.exit);
     out.putPrefixedString(this.msg, 1, getChar(isutf8));
     out.putPrefixedString(this.url, 1, getChar(isutf8));
     out.putInt(this.ver);
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.NeedUpdateEdition_Pack
 * JD-Core Version:    0.6.2
 */