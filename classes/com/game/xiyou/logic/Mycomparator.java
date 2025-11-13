 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.FightBoutPlayerInfo;
 import java.util.Comparator;
 
 class Mycomparator
   implements Comparator
 {
   public int compare(Object o1, Object o2)
   {
     FightBoutPlayerInfo p1 = (FightBoutPlayerInfo)o1;
     FightBoutPlayerInfo p2 = (FightBoutPlayerInfo)o2;
     return p2.getSp() - p1.getSp();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.Mycomparator
 * JD-Core Version:    0.6.2
 */