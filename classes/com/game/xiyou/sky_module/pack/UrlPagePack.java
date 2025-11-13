 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class UrlPagePack extends BasePack
 {
   public static final String url = "https://www.tmall.com/?ali_trackid=2:mm_26632258_3504122_48284354:1601259724_294_104290630&clk1=aea4abf47e6bf18e5fb092eacd687bb0&upsid=aea4abf47e6bf18e5fb092eacd687bb0&bxsign=tbklP102Kc4PTYxsfcSbvA3ExL6edXGBA7E4DM5mJ3xdgGI9FpLF2WX3PyQvsu3u6Hxw+v11xGaz8CPvMGv116cEUEjd4WCjYLYN4eb7MblSrE=";
 
   public int encode(SkymobiBuffer out, boolean isutf8)
   {
     int encode_pos = out.position();
     out.putPrefixedString("https://www.tmall.com/?ali_trackid=2:mm_26632258_3504122_48284354:1601259724_294_104290630&clk1=aea4abf47e6bf18e5fb092eacd687bb0&upsid=aea4abf47e6bf18e5fb092eacd687bb0&bxsign=tbklP102Kc4PTYxsfcSbvA3ExL6edXGBA7E4DM5mJ3xdgGI9FpLF2WX3PyQvsu3u6Hxw+v11xGaz8CPvMGv116cEUEjd4WCjYLYN4eb7MblSrE=", 2, getChar(isutf8));
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.UrlPagePack
 * JD-Core Version:    0.6.2
 */