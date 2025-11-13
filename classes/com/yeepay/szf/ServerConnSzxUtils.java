 package com.yeepay.szf;
 
 import java.io.PrintStream;
 
 public class ServerConnSzxUtils
 {
   public static String getDesEncryptBase64String(String cardMoney, String cardSn, String cardPwd, String desKey)
   {
     System.out.println("DES String:" + cardMoney + "@" + cardSn + "@" + cardPwd);
     String desString;
     try
     {
       desString = DES.encode(cardMoney + "@" + cardSn + "@" + cardPwd, desKey);
     }
     catch (Exception e)
     {
       String desString;
       e.printStackTrace();
       desString = "";
     }
     return desString;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.yeepay.szf.ServerConnSzxUtils
 * JD-Core Version:    0.6.2
 */