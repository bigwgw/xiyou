 package com.huawei.pay.callback.util;
 
 import javax.crypto.Mac;
 import javax.crypto.SecretKey;
 import javax.crypto.spec.SecretKeySpec;
 
 public class HmacSHA1Encryption
 {
   private static final String MAC_NAME = "HmacSHA1";
   private static final String ENCODING = "UTF-8";
 
   public static String HmacSHA1Encrypt(String encryptText, String encryptKey)
     throws Exception
   {
     byte[] data = encryptKey.getBytes("UTF-8");
     SecretKey secretKey = new SecretKeySpec(data, "HmacSHA1");
     Mac mac = Mac.getInstance("HmacSHA1");
     mac.init(secretKey);
     byte[] text = encryptText.getBytes("UTF-8");
     byte[] digest = mac.doFinal(text);
     StringBuilder sBuilder = bytesToHexString(digest);
     return sBuilder.toString();
   }
 
   public static StringBuilder bytesToHexString(byte[] bytesArray) {
     if (bytesArray == null) {
       return null;
     }
     StringBuilder sBuilder = new StringBuilder();
     byte[] arrayOfByte = bytesArray; int j = bytesArray.length; for (int i = 0; i < j; i++) { byte b = arrayOfByte[i];
       String hv = String.format("%02x", new Object[] { Byte.valueOf(b) });
       sBuilder.append(hv);
     }
     return sBuilder;
   }
 
   public static String hmacSHA1Encrypt(byte[] encryptData, String encryptKey) throws Exception {
     byte[] data = encryptKey.getBytes("UTF-8");
     SecretKey secretKey = new SecretKeySpec(data, "HmacSHA1");
     Mac mac = Mac.getInstance("HmacSHA1");
     mac.init(secretKey);
     byte[] digest = mac.doFinal(encryptData);
     StringBuilder sBuilder = bytesToHexString(digest);
     return sBuilder.toString();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.huawei.pay.callback.util.HmacSHA1Encryption
 * JD-Core Version:    0.6.2
 */