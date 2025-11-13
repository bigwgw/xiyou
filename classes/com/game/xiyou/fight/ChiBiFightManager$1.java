 package com.game.xiyou.fight;
 
 import com.game.xiyou.bean.ChiBiUser;
 import java.util.Comparator;
 
 class ChiBiFightManager$1
   implements Comparator
 {
   public int compare(Object op1, Object op2)
   {
     ChiBiUser p1 = (ChiBiUser)op1;
     ChiBiUser p2 = (ChiBiUser)op2;
 
     return p2.getGrade() - p1.getGrade();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.ChiBiFightManager.1
 * JD-Core Version:    0.6.2
 */