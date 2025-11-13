 package com.game.xiyou.sky_module.pack;
 
 import com.skymobi.buffer.SkymobiBuffer;
 
 public class ShareGame_Pack extends BasePack
 {
   String share_id;
   String url;
   String content;
   String pic;
 
   public String getShare_id()
   {
     return this.share_id;
   }
 
   public void setShare_id(String share_id) {
     this.share_id = share_id;
   }
 
   public String getContent() {
     return this.content;
   }
 
   public void setContent(String content) {
     this.content = content;
   }
 
   public String getUrl() {
     return this.url;
   }
 
   public void setUrl(String url) {
     this.url = url;
   }
 
   public String getPic()
   {
     return this.pic;
   }
 
   public void setPic(String pic) {
     this.pic = pic;
   }
 
   public int encode(SkymobiBuffer out, boolean is_utf8) {
     int encode_pos = out.position();
     out.putPrefixedString(this.share_id, 1, getChar(is_utf8));
     out.putPrefixedString(this.url, 1, getChar(is_utf8));
     out.putPrefixedString(this.content, 1, getChar(is_utf8));
     out.putPrefixedString(this.pic, 1, getChar(is_utf8));
     return out.position() - encode_pos;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.pack.ShareGame_Pack
 * JD-Core Version:    0.6.2
 */