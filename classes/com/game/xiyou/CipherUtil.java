 package com.game.xiyou;
 
 public class CipherUtil
 {
   public static String encryptData(String encryptdata, String encryptkey)
     throws Exception
   {
     DESPlus desPlus = new DESPlus(encryptkey);
     return desPlus.encrypt(encryptdata);
   }
 
   public static String decryptData(String decryptdata, String decryptkey)
     throws Exception
   {
     DESPlus desPlus = new DESPlus(decryptkey);
     return desPlus.decrypt(decryptdata);
   }
 
   public static void main(String[] args) {
     try {
       String card = encryptData("000131552499", "123456789");
       pwd = encryptData("26930250", "123456789");
     }
     catch (Exception e)
     {
       String pwd;
       e.printStackTrace();
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.CipherUtil
 * JD-Core Version:    0.6.2
 */