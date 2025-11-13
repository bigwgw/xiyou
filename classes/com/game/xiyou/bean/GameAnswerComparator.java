 package com.game.xiyou.bean;
 
 import java.util.Comparator;
 
 public class GameAnswerComparator
   implements Comparator
 {
   public int compare(Object o1, Object o2)
   {
     GameAnswerUser user1 = (GameAnswerUser)o1;
     GameAnswerUser user2 = (GameAnswerUser)o2;
     int point1 = user1.getPoint();
     int point2 = user2.getPoint();
 
     if (point1 < point2)
     {
       return 1;
     }
     if (point1 == point2)
     {
       long lTime1 = 0L;
       long lTime2 = 0L;
 
       lTime1 = user1.getTimeByPoint(point1);
       lTime2 = user2.getTimeByPoint(point2);
 
       if (lTime1 < lTime2)
       {
         return 0;
       }
 
       return 1;
     }
 
     return 0;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GameAnswerComparator
 * JD-Core Version:    0.6.2
 */