 package com.yeepay.szf;
 
 import java.io.FileInputStream;
 import java.io.FileNotFoundException;
 import java.security.PublicKey;
 import java.security.Signature;
 import java.security.cert.CertificateFactory;
 import java.security.cert.X509Certificate;
 import sun.misc.BASE64Decoder;
 
 public class MerchantSignVerify
 {
   public static Boolean verify(String szfPublicPath, String md5String, String sign)
     throws FileNotFoundException
   {
     FileInputStream fin = new FileInputStream(szfPublicPath);
     try {
       CertificateFactory certificatefactory = CertificateFactory.getInstance("X.509");
       X509Certificate certificate = (X509Certificate)certificatefactory.generateCertificate(fin);
       fin.close();
 
       BASE64Decoder base64Decoder = new BASE64Decoder();
       byte[] sigedText = base64Decoder.decodeBuffer(sign);
       byte[] updateData = md5String.getBytes("UTF-8");
       PublicKey pub = certificate.getPublicKey();
       Signature signature = Signature.getInstance("MD5withRSA");
       signature.initVerify(pub);
       signature.update(updateData);
 
       return Boolean.valueOf(signature.verify(sigedText)); } catch (Exception e) {
     }
     return Boolean.valueOf(false);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.yeepay.szf.MerchantSignVerify
 * JD-Core Version:    0.6.2
 */