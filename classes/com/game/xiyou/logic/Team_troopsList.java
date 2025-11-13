 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.TeamBean;
 import java.util.Comparator;
 
 class Team_troopsList
   implements Comparator
 {
   public int compare(Object o1, Object o2)
   {
     TeamBean a1 = (TeamBean)o1;
     TeamBean a2 = (TeamBean)o2;
     return a2.getLvl() - a1.getLvl();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.Team_troopsList
 * JD-Core Version:    0.6.2
 */