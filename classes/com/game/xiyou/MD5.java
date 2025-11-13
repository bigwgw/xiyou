 package com.game.xiyou;
 
 import java.io.FileInputStream;
 import java.security.MessageDigest;
 import java.security.PublicKey;
 import java.security.Signature;
 import java.security.cert.CertificateFactory;
 import java.security.cert.X509Certificate;
 import sun.misc.BASE64Decoder;
 
 public class MD5
 {
   private static final String[] hexDigits = { "0", "1", "2", "3", "4", "5", 
     "6", "7", "8", "9", "a", "b", "c", 
     "d", "e", "f" };
 
   public static String byteArrayToHexString(byte[] b)
   {
     StringBuffer resultSb = new StringBuffer();
     for (int i = 0; i < b.length; i++) {
       resultSb.append(byteToHexString(b[i]));
     }
     return resultSb.toString();
   }
 
   private static String byteToHexString(byte b) {
     int n = b;
     if (n < 0) {
       n += 256;
     }
     int d1 = n / 16;
     int d2 = n % 16;
     return hexDigits[d1] + hexDigits[d2];
   }
 
   public static String MD5Encode(String origin, String charsetName) {
     String resultString = null;
     try {
       resultString = new String(origin);
       MessageDigest md = MessageDigest.getInstance("MD5");
       resultString = byteArrayToHexString(md.digest(resultString.getBytes(charsetName)));
     } catch (Exception ex) {
       ex.printStackTrace();
     }
     return resultString;
   }
 
   public static String MD5Encode(String origin) {
     String resultString = null;
     try {
       resultString = new String(origin);
       MessageDigest md = MessageDigest.getInstance("MD5");
       resultString = byteArrayToHexString(md.digest(resultString.getBytes()));
     } catch (Exception ex) {
       ex.printStackTrace();
     }
     return resultString;
   }
 
   public static boolean veriSig(String certFile, String data, String sign)
   {
     try
     {
       CertificateFactory certificatefactory = CertificateFactory.getInstance("X.509");
       FileInputStream fin = new FileInputStream(certFile);
       X509Certificate certificate = (X509Certificate)certificatefactory.generateCertificate(fin);
       fin.close();
       byte[] sigedText = new BASE64Decoder().decodeBuffer(sign);
       byte[] updateData = data.getBytes("UTF-8");
       PublicKey pub = certificate.getPublicKey();
       Signature signature = Signature.getInstance("MD5withRSA");
       signature.initVerify(pub);
       signature.update(updateData);
       return signature.verify(sigedText);
     } catch (Exception e) {
       e.printStackTrace();
     }return false;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.MD5
 * JD-Core Version:    0.6.2
 */