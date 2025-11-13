 package com.huawei.pay.callback.util;
 
 import java.util.Map;
 
 public abstract class CommonUtil
 {
   public static boolean rsaDoCheck(Map<String, Object> params, String sign, String publicKey)
   {
     String content = RSA.getSignData(params);
 
     return RSA.doCheck(content, sign, publicKey);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.huawei.pay.callback.util.CommonUtil
 * JD-Core Version:    0.6.2
 */