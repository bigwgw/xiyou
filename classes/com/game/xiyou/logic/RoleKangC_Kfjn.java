 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.Role;
 import java.util.Comparator;
 
 class RoleKangC_Kfjn
   implements Comparator
 {
   public int compare(Object o1, Object o2)
   {
     Role r1 = (Role)o1;
     Role r2 = (Role)o2;
 
     return (int)(r2.getKfjn() * 1000.0F - r1.getKfjn() * 1000.0F);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.RoleKangC_Kfjn
 * JD-Core Version:    0.6.2
 */