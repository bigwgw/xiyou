 package com.skymobi.exception;
 
 public class SkymobiException extends Exception
 {
   public SkymobiException(String message)
   {
     super(message);
   }
 
   public SkymobiException(String message, Throwable cause) {
     super(message, cause);
   }
 
   public SkymobiException(Throwable cause) {
     super(cause);
   }
 
   protected SkymobiException(String message, Throwable cause, boolean enableSuppression, boolean writableStackTrace) {
     super(message, cause, enableSuppression, writableStackTrace);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.skymobi.exception.SkymobiException
 * JD-Core Version:    0.6.2
 */