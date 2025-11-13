 package com.game.xiyou.util;
 
 import java.io.UnsupportedEncodingException;
 import java.security.MessageDigest;
 
 public class MD5_Lenovo
 {
   public static final String md5Digest(String res)
   {
     if ((res == null) || ("".equals(res))) {
       return null;
     }
     char[] hexDigits = { '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f' };
     try
     {
       strTemp = res.getBytes("UTF-8");
     }
     catch (UnsupportedEncodingException e1)
     {
       byte[] strTemp;
       return null;
     }
     try
     {
       byte[] strTemp;
       MessageDigest mdTemp = MessageDigest.getInstance("MD5");
       mdTemp.update(strTemp);
       byte[] md = mdTemp.digest();
       int j = md.length;
       char[] str = new char[j * 2];
       int k = 0;
       for (int i = 0; i < j; i++) {
         byte byte0 = md[i];
         str[(k++)] = hexDigits[(byte0 >>> 4 & 0xF)];
         str[(k++)] = hexDigits[(byte0 & 0xF)];
       }
       return new String(str);
     } catch (Exception e) {
     }
     return null;
   }
 
   public static final byte[] md5SrcDigest(String res)
   {
     if ((res == null) || ("".equals(res))) {
       return null;
     }
     byte[] strTemp = res.getBytes();
     try {
       MessageDigest mdTemp = MessageDigest.getInstance("MD5");
       mdTemp.update(strTemp);
       return mdTemp.digest();
     } catch (Exception e) {
     }
     return null;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.util.MD5_Lenovo
 * JD-Core Version:    0.6.2
 */