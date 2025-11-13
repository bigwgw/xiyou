 package com.yeepay;
 
 import org.apache.commons.logging.Log;
 import org.apache.commons.logging.LogFactory;
 
 public class LogUtils_new
 {
   private static Log log = LogFactory.getLog(LogUtils_new.class);
 
   public static void debug(String msg) {
     log.debug(msg);
   }
 
   public static void error(String msg, Throwable e) {
     log.error(msg, e);
   }
 
   public static void info(String msg) {
     log.error(msg);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.yeepay.LogUtils_new
 * JD-Core Version:    0.6.2
 */