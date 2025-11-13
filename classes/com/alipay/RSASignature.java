 package com.alipay;
 
 import com.game.xiyou.util.Base64;
 import java.io.ByteArrayInputStream;
 import java.io.ByteArrayOutputStream;
 import java.io.InputStream;
 import java.security.KeyFactory;
 import java.security.PrivateKey;
 import java.security.PublicKey;
 import java.security.Signature;
 import java.security.spec.PKCS8EncodedKeySpec;
 import java.security.spec.X509EncodedKeySpec;
 import javax.crypto.Cipher;
 
 public class RSASignature
 {
   public static final String SIGN_ALGORITHMS = "SHA1WithRSA";
 
   public static String decrypt(String content, String key)
     throws Exception
   {
     PrivateKey prikey = getPrivateKey(key);
 
     Cipher cipher = Cipher.getInstance("RSA");
     cipher.init(2, prikey);
 
     InputStream ins = new ByteArrayInputStream(Base64.decode(content));
     ByteArrayOutputStream writer = new ByteArrayOutputStream();
 
     byte[] buf = new byte[''];
     int bufl;
     while ((bufl = ins.read(buf)) != -1)
     {
       int bufl;
       byte[] block = (byte[])null;
 
       if (buf.length == bufl) {
         block = buf;
       } else {
         block = new byte[bufl];
         for (int i = 0; i < bufl; i++) {
           block[i] = buf[i];
         }
       }
 
       writer.write(cipher.doFinal(block));
     }
 
     return new String(writer.toByteArray(), "utf-8");
   }
 
   public static PrivateKey getPrivateKey(String key)
     throws Exception
   {
     byte[] keyBytes = Base64.decode(key);
 
     PKCS8EncodedKeySpec keySpec = new PKCS8EncodedKeySpec(keyBytes);
 
     KeyFactory keyFactory = KeyFactory.getInstance("RSA");
 
     PrivateKey privateKey = keyFactory.generatePrivate(keySpec);
 
     return privateKey;
   }
 
   public static String sign(String content, String privateKey)
   {
     String charset = "utf-8";
     try
     {
       PKCS8EncodedKeySpec priPKCS8 = new PKCS8EncodedKeySpec(Base64.decode(privateKey));
       KeyFactory keyf = KeyFactory.getInstance("RSA");
       PrivateKey priKey = keyf.generatePrivate(priPKCS8);
 
       Signature signature = 
         Signature.getInstance("SHA1WithRSA");
 
       signature.initSign(priKey);
       signature.update(content.getBytes(charset));
 
       byte[] signed = signature.sign();
 
       return Base64.encode(signed);
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
 
     return null;
   }
 
   public static boolean doCheck(String content, String sign, String publicKey)
   {
     try
     {
       KeyFactory keyFactory = KeyFactory.getInstance("RSA");
       byte[] encodedKey = Base64.decode(publicKey);
       PublicKey pubKey = keyFactory.generatePublic(new X509EncodedKeySpec(encodedKey));
 
       Signature signature = 
         Signature.getInstance("SHA1WithRSA");
 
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.alipay.RSASignature
 * JD-Core Version:    0.6.2
 */