 package com.yeepay;
 
 import java.util.ResourceBundle;
 
 public class Configuration_new
 {
   private static Object lock = new Object();
   private static Configuration_new config = null;
   private static ResourceBundle rb = null;
   private static final String CONFIG_FILE = "merchantInfo_new";
 
   private Configuration_new()
   {
     rb = ResourceBundle.getBundle("merchantInfo_new");
   }
 
   public static Configuration_new getInstance() {
     synchronized (lock) {
       if (config == null) {
         config = new Configuration_new();
       }
     }
     return config;
   }
 
   public String getValue(String key) {
     return rb.getString(key);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.yeepay.Configuration_new
 * JD-Core Version:    0.6.2
 */