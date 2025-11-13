 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.CortegeArming;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.db.CortegeArmingDAO;
 import com.game.xiyou.db.CortegeDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.io.PrintStream;
 import java.util.List;
 
 public class CortegeArmingLogic
 {
   public static void equip(int role_id, int cortege_id, int arming_id, int loc_id)
   {
     Arming_Bean arming = ArmingLogic.getArmingBeanByID(arming_id, role_id);
     if (arming == null)
     {
       System.out.println("CORTEGE ARMING DEBUG:equip:ArmingLogic.getArmingBeanByID failed.");
       return;
     }
 
     boolean bRet = CortegeArmingDAO.insertCortegeArming(cortege_id, arming.getId(), loc_id);
     if (!bRet)
     {
       System.out.println("CORTEGE ARMING DEBUG:equip:CortegeArmingDAO.insertCortegeArming failed.");
       return;
     }
 
     bRet = ArmingLogic.deleteRoleArming(role_id, arming_id);
     if (!bRet)
     {
       System.out.println("CORTEGE ARMING DEBUG:equip:ArmingLogic.deleteRoleArming failed.");
       return;
     }
 
     terminateCortegeArmingList(cortege_id);
     ArmingLogic.clearUserArmingBuf(role_id, arming_id);
   }
 
   public static void remove(int role_id, int cortege_id, int arming_id)
   {
     Arming_Bean arming = getCortegeArmingByAID(cortege_id, arming_id);
     if (arming == null)
     {
       return;
     }
 
     CortegeBean cortege = CortegeLogic.getMyCortege(role_id, cortege_id);
     if (cortege == null)
     {
       return;
     }
 
     CortegeDAO.updateCortegeZCD(cortege_id, 0);
     CortegeLogic.terminateCortege(cortege_id);
 
     boolean bRet = ArmingLogic.insertRoleArming(role_id, arming_id, arming.getWeight());
     if (!bRet)
     {
       System.out.println("CORTEGE ARMING DEBUG:remove:ArmingLogic.insertRoleArming failed.");
       return;
     }
 
     bRet = CortegeArmingDAO.deleteCortegeArming(arming_id);
     if (!bRet)
     {
       System.out.println("CORTEGE ARMING DEBUG:remove:CortegeArmingDAO.deleteCortegeArming failed. arming id = " + arming_id);
       return;
     }
 
     terminateCortegeArmingList(cortege_id);
     terminateCortegeArming(arming_id);
     ArmingLogic.clearUserArmingsBuf(role_id);
     ArmingLogic.clearUserArmingBuf(role_id, arming_id);
   }
 
   public static Arming_Bean getCortegeArmingByAID(int cortege_id, int arming_id)
   {
     List list = getCortegeArmingList(cortege_id);
     if (list == null)
     {
       return null;
     }
 
     for (Arming_Bean arming : list)
     {
       if (arming.getId() == arming_id)
       {
         return arming;
       }
     }
 
     return null;
   }
 
   public static Arming_Bean getCortegeArmingByLocID(int cortege_id, int loc_id)
   {
     List list = getCortegeArmingList(cortege_id);
     if (list == null)
     {
       return null;
     }
 
     for (Arming_Bean arming : list)
     {
       if (arming.getLoc_id() == loc_id)
       {
         return arming;
       }
     }
 
     return null;
   }
 
   public static void terminateCortegeArmingList(int cortege_id)
   {
     String key = "CortegeArmingList|" + cortege_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static List<Arming_Bean> getCortegeArmingList(int cortege_id)
   {
     List arming_list = null;
     String key = "CortegeArmingList|" + cortege_id;
 
     arming_list = (List)FluctuantCache.getInstance().getCacheObject(key);
     if (arming_list == null)
     {
       arming_list = CortegeArmingDAO.getCortegeArmingList(cortege_id);
       FluctuantCache.getInstance().putCacheObject(key, arming_list);
     }
 
     return arming_list;
   }
 
   public static void terminateCortegeArming(int arming_id)
   {
     String key = "CortegeArmingByID|" + arming_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static CortegeArming getCortegeArmingByID(int arming_id)
   {
     String key = "CortegeArmingByID|" + arming_id;
     CortegeArming arming = (CortegeArming)FluctuantCache.getInstance().getCacheObject(key);
 
     if (arming == null)
     {
       arming = CortegeArmingDAO.getCortegeArmingByAID(arming_id);
       FluctuantCache.getInstance().putCacheObject(key, arming);
     }
 
     return arming;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.CortegeArmingLogic
 * JD-Core Version:    0.6.2
 */