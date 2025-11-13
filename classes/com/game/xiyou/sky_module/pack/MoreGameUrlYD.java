 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class MoreGameUrlYD extends BasePack
 {
   private int cid = 0;
 
   public int getCid() { return this.cid; }
 
   public void setCid(int cid) {
     this.cid = cid;
   }
 
   public int encode(SkymobiBuffer out, boolean isUtf8)
   {
     int encode_pos = out.position();
 
     out.putPrefixedString("", 1);
     if (this.cid == 357)
       out.putPrefixedString("http://www.fun139.com/common_open_buss.jsp?bussid=HLTY5&channelId=ydhl0014", 1);
     else if (this.cid == 194)
       out.putPrefixedString("http://hfxydf.17hf.cn/194/XYOL_ANDROID.apk", 1);
     else {
       out.putPrefixedString("http://game.10086.cn/a/", 1);
     }
 
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.MoreGameUrlYD
 * JD-Core Version:    0.6.2
 */