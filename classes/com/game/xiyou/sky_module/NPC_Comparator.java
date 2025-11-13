 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.bean.NPCBean;
 import java.util.Comparator;
 
 public class NPC_Comparator
   implements Comparator
 {
   public int compare(Object o1, Object o2)
   {
     NPCBean r1 = (NPCBean)o1;
     NPCBean r2 = (NPCBean)o2;
 
     if (r1.getAp() > 0)
     {
       return -1;
     }
     if (r2.getAp() > 0)
     {
       return 1;
     }
     if (r1.getType_id() == 2)
     {
       return -1;
     }
 
     if (r2.getType_id() == 2)
     {
       return 1;
     }
 
     return 0;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.NPC_Comparator
 * JD-Core Version:    0.6.2
 */