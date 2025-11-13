 package com.game.xiyou.logic;
 
 import java.util.Calendar;
 import java.util.Date;
 
 public class DateUtil
 {
   public static int dayOfWeek(Date date)
   {
     Calendar aCalendar = Calendar.getInstance();
 
     aCalendar.setTime(date);
 
     int x = aCalendar.get(7);
     return x;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.DateUtil
 * JD-Core Version:    0.6.2
 */