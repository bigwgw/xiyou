 package com.huawei.pay.callback.util;
 
 import java.security.KeyFactory;
 import java.security.PrivateKey;
 import java.security.PublicKey;
 import java.security.Signature;
 import java.security.spec.PKCS8EncodedKeySpec;
 import java.security.spec.X509EncodedKeySpec;
 import java.util.ArrayList;
 import java.util.Collections;
 import java.util.List;
 import java.util.Map;
 
 public class RSA
 {
   public static final String SIGN_ALGORITHMS = "SHA1WithRSA";
 
   public static String sign(String content, String privateKey)
   {
     String charset = "utf-8";
     try
     {
       PKCS8EncodedKeySpec priPKCS8 = new PKCS8EncodedKeySpec(Base64.decode(privateKey));
       KeyFactory keyf = KeyFactory.getInstance("RSA");
       PrivateKey priKey = keyf.generatePrivate(priPKCS8);
 
       Signature signature = Signature.getInstance("SHA1WithRSA");
 
       signature.initSign(priKey);
       signature.update(content.getBytes(charset));
 
       byte[] signed = signature.sign();
 
       return Base64.encode(signed);
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     return "";
   }
 
   public static boolean doCheck(String content, String sign, String publicKey)
   {
     try
     {
       KeyFactory keyFactory = KeyFactory.getInstance("RSA");
       byte[] encodedKey = Base64.decode(publicKey);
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
 
   public static String getSignData(Map<String, Object> params)
   {
     StringBuffer content = new StringBuffer();
 
     List keys = new ArrayList(params.keySet());
     Collections.sort(keys);
 
     for (int i = 0; i < keys.size(); i++)
     {
       String key = (String)keys.get(i);
       if (!"sign".equals(key))
       {
         String value = (String)params.get(key);
         if (value != null)
         {
           content.append((i == 0 ? "" : "&") + key + "=" + value);
         }
         else
         {
           content.append((i == 0 ? "" : "&") + key + "=");
         }
       }
     }
     return content.toString();
   }
 
   public static String getNoSortSignData(Map<String, Object> params)
   {
     StringBuffer content = new StringBuffer();
 
     List keys = new ArrayList(params.keySet());
 
     for (int i = 0; i < keys.size(); i++)
     {
       String key = (String)keys.get(i);
       if (!"sign".equals(key))
       {
         String value = (String)params.get(key);
         if (value != null)
         {
           content.append((i == 0 ? "" : "&") + key + "=" + value);
         }
         else
         {
           content.append((i == 0 ? "" : "&") + key + "=");
         }
       }
     }
     return content.toString();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.huawei.pay.callback.util.RSA
 * JD-Core Version:    0.6.2
 */