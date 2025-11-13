 package com.game.xiyou.bean;
 
 import java.util.Comparator;
 
 public class GameChiBiGoldComparator
   implements Comparator
 {
   public int compare(Object o1, Object o2)
   {
     GameChiBiRole role1 = (GameChiBiRole)o1;
     GameChiBiRole role2 = (GameChiBiRole)o2;
 
     return role2.getExp() - role1.getExp();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GameChiBiGoldComparator
 * JD-Core Version:    0.6.2
 */