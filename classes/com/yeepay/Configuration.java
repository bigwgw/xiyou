 package com.yeepay;
 
 import java.util.ResourceBundle;
 
 public class Configuration
 {
   private static Object lock = new Object();
   private static Configuration config = null;
   private static ResourceBundle rb = null;
   private static final String CONFIG_FILE = "merchantInfo";
 
   private Configuration()
   {
     rb = ResourceBundle.getBundle("merchantInfo");
   }
 
   public static Configuration getInstance() {
     synchronized (lock) {
       if (config == null) {
         config = new Configuration();
       }
     }
     return config;
   }
 
   public String getValue(String key) {
     return rb.getString(key);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.yeepay.Configuration
 * JD-Core Version:    0.6.2
 */