 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.MAF_SubArea;
 import com.game.xiyou.db.SubAreaDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.Collections;
 import java.util.List;
 
 public class SubAreaLogic
 {
   private static boolean bInitFlag = false;
   private static List<MAF_SubArea> list = Collections.synchronizedList(new ArrayList());
 
   public static boolean getInitFlag()
   {
     return bInitFlag;
   }
 
   public static void setInitFlag(boolean flag)
   {
     bInitFlag = flag;
   }
 
   public static void loadSubArea()
   {
     if (bInitFlag)
     {
       return;
     }
 
     List tmpList = SubAreaDAO.getSubAreaList();
     synchronized (list)
     {
       list.clear();
       list.addAll(tmpList);
     }
   }
 
   public static void clearSubArea()
   {
     synchronized (list)
     {
       list.clear();
     }
   }
 
   public static MAF_SubArea getSubArea(int area_id)
   {
     synchronized (list)
     {
       for (MAF_SubArea area : list)
       {
         if (area.getAreaId() == area_id)
         {
           return area;
         }
       }
     }
 
     return null;
   }
 
   public static int getSubAreaCnt()
   {
     synchronized (list)
     {
       return list.size();
     }
   }
 
   public static String getSubAreaName(int area_id)
   {
     MAF_SubArea area = getSubArea(area_id);
     if (area == null)
     {
       return null;
     }
 
     return area.getAreaName();
   }
 
   public static String getMafSubAreaName(int area_id)
   {
     MAF_SubArea area = getMafSubAreaList(area_id);
     if (area == null)
     {
       return null;
     }
 
     return area.getAreaName();
   }
 
   public static MAF_SubArea getMafSubAreaList(int area_id) {
     MAF_SubArea prize = null;
     String key = "getMafSubAreaList|" + area_id;
     if ((prize = (MAF_SubArea)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       prize = SubAreaDAO.getMafSubAreaList(area_id);
       FluctuantCache.getInstance().putCacheObject(key, prize);
     }
     return prize;
   }
 
   public static String getSubAreaDBName(int area_id)
   {
     MAF_SubArea area = getSubArea(area_id);
     if (area == null)
     {
       return null;
     }
 
     return area.getAreaDBName();
   }
 
   public static String getSubAreaConStrById(int area_id)
   {
     String strDBName = getSubAreaDBName(area_id);
     if (strDBName == null)
     {
       return null;
     }
 
     return "jdbc/" + strDBName;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.SubAreaLogic
 * JD-Core Version:    0.6.2
 */