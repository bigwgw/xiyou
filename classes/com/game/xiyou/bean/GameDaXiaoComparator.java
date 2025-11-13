 package com.game.xiyou.bean;
 
 import java.util.Comparator;
 
 public class GameDaXiaoComparator
   implements Comparator
 {
   public int compare(Object o1, Object o2)
   {
     GameDaXiaoUser user1 = (GameDaXiaoUser)o1;
     GameDaXiaoUser user2 = (GameDaXiaoUser)o2;
 
     return new Double(user2.getHip()).compareTo(new Double(user1.getHip()));
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GameDaXiaoComparator
 * JD-Core Version:    0.6.2
 */