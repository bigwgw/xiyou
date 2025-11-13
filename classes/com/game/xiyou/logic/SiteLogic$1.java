 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.SiteUserInfo;
 import java.util.Comparator;
 import java.util.Hashtable;
 
 class SiteLogic$1
   implements Comparator
 {
   public int compare(Object op1, Object op2)
   {
     SiteUserInfo p1 = (SiteUserInfo)SiteLogic.userSiteInfo.get((Integer)op1);
     SiteUserInfo p2 = (SiteUserInfo)SiteLogic.userSiteInfo.get((Integer)op2);
     if ((p1 != null) && (p2 != null))
     {
       return p1.getLastActionTime() - p2.getLastActionTime() > 0L ? 1 : -1;
     }
     return 0;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.SiteLogic.1
 * JD-Core Version:    0.6.2
 */