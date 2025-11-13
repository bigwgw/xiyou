 package com.huawei.pay.callback.util;
 
 import java.security.KeyFactory;
 import java.security.PublicKey;
 import java.security.Signature;
 import java.security.spec.X509EncodedKeySpec;
 
 public class WandouRsa
 {
   public static final String WandouPublicKey = "MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCd95FnJFhPinpNiE/h4VA6bU1rzRa5+a25BxsnFX8TzquWxqDCoe4xG6QKXMXuKvV57tTRpzRo2jeto40eHKClzEgjx9lTYVb2RFHHFWio/YGTfnqIPTVpi7d7uHY+0FZ0lYL5LlW4E2+CQMxFOPRwfqGzMjs1SDlH7lVrLEVy6QIDAQAB";
   public static final String SIGN_ALGORITHMS = "SHA1WithRSA";
 
   public static boolean doCheck(String content, String sign)
   {
     try
     {
       KeyFactory keyFactory = KeyFactory.getInstance("RSA");
       byte[] encodedKey = Base64.decode("MIGfMA0GCSqGSIb3DQEBAQUAA4GNADCBiQKBgQCd95FnJFhPinpNiE/h4VA6bU1rzRa5+a25BxsnFX8TzquWxqDCoe4xG6QKXMXuKvV57tTRpzRo2jeto40eHKClzEgjx9lTYVb2RFHHFWio/YGTfnqIPTVpi7d7uHY+0FZ0lYL5LlW4E2+CQMxFOPRwfqGzMjs1SDlH7lVrLEVy6QIDAQAB");
       PublicKey pubKey = keyFactory.generatePublic(new X509EncodedKeySpec(encodedKey));
 
       Signature signature = Signature.getInstance("SHA1WithRSA");
 
       signature.initVerify(pubKey);
       signature.update(content.getBytes("utf-8"));
 
       return signature.verify(Base64.decode(sign));
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     return false;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.huawei.pay.callback.util.WandouRsa
 * JD-Core Version:    0.6.2
 */