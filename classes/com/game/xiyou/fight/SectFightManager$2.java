 package com.game.xiyou.fight;
 
 import com.game.xiyou.bean.SectPkUser;
 import java.util.Comparator;
 
 class SectFightManager$2
   implements Comparator
 {
   public int compare(Object op1, Object op2)
   {
     SectPkUser p1 = (SectPkUser)op1;
     SectPkUser p2 = (SectPkUser)op2;
     if ((p1 != null) && (p2 != null))
     {
       return p1.getShowRankId() - p2.getShowRankId() > 0 ? 1 : -1;
     }
     return 0;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.SectFightManager.2
 * JD-Core Version:    0.6.2
 */