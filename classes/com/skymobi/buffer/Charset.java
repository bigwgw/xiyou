 package com.skymobi.buffer;
 
 import java.io.UnsupportedEncodingException;
 
 public enum Charset
 {
   UTF_8("UTF-8"), 
   GBK("GBK"), 
   UTF_16("UTF-16"), 
   US_ASCII("US-ASCII");
 
   public final String encoding;
 
   private Charset(String encoding) {
     this.encoding = encoding;
   }
 
   public byte[] toBytes(String text) {
     try {
       return text.getBytes(this.encoding);
     } catch (UnsupportedEncodingException e) {
       throw new RuntimeException(e);
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.skymobi.buffer.Charset
 * JD-Core Version:    0.6.2
 */