 package com.game.xiyou.bean;
 
 import java.util.Comparator;
 
 public class GameAnswerPointComparator
   implements Comparator
 {
   public int compare(Object o1, Object o2)
   {
     GameAnswerUser user1 = (GameAnswerUser)o1;
     GameAnswerUser user2 = (GameAnswerUser)o2;
     int point1 = user1.getPoint();
     int point2 = user2.getPoint();
 
     return point2 - point1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GameAnswerPointComparator
 * JD-Core Version:    0.6.2
 */