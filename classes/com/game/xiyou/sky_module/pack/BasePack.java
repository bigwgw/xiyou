 package com.game.xiyou.sky_module.pack;
 
 import com.game.xiyou.SanGuoUtil;
 import com.skymobi.buffer.Charset;
 import com.skymobi.buffer.SkymobiBuffer;
 
 public abstract class BasePack
 {
   int act_id = 0;
 
   public int getAct_id() {
     return this.act_id;
   }
 
   public void setAct_id(int act_id) {
     this.act_id = act_id;
   }
 
   public Charset getChar(boolean isutf8) {
     Charset DEFAULT_CHARSET = Charset.GBK;
     if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC"))) {
       if (isutf8)
         DEFAULT_CHARSET = Charset.UTF_8;
       else
         DEFAULT_CHARSET = Charset.GBK;
     }
     else {
       DEFAULT_CHARSET = Charset.UTF_16BE;
     }
     return DEFAULT_CHARSET;
   }
 
   public abstract int encode(SkymobiBuffer paramSkymobiBuffer, boolean paramBoolean);
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.BasePack
 * JD-Core Version:    0.6.2
 */