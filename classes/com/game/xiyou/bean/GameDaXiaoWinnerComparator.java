 package com.game.xiyou.bean;
 
 import java.util.Comparator;
 
 public class GameDaXiaoWinnerComparator
   implements Comparator
 {
   public int compare(Object o1, Object o2)
   {
     GameDaXiaoWinner winner1 = (GameDaXiaoWinner)o1;
     GameDaXiaoWinner winner2 = (GameDaXiaoWinner)o2;
     return winner2.getBonuse() - winner1.getBonuse();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GameDaXiaoWinnerComparator
 * JD-Core Version:    0.6.2
 */