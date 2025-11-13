 package com.game.xiyou;
 
 import java.security.cert.CertificateException;
 import java.security.cert.X509Certificate;
 import javax.net.ssl.X509TrustManager;
 
 class HttpUtils$2
   implements X509TrustManager
 {
   private X509Certificate[] certificates;
 
   public void checkClientTrusted(X509Certificate[] certificates, String authType)
     throws CertificateException
   {
     if (this.certificates == null)
       this.certificates = certificates;
   }
 
   public void checkServerTrusted(X509Certificate[] ax509certificate, String s)
     throws CertificateException
   {
     if (this.certificates == null)
       this.certificates = ax509certificate;
   }
 
   public X509Certificate[] getAcceptedIssuers()
   {
     return null;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.HttpUtils.2
 * JD-Core Version:    0.6.2
 */