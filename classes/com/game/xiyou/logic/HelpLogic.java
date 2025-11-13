 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.HelpInfoBean;
 import com.game.xiyou.db.HelpDAO;
 import com.mag8.cache.engine.PermanentCache;
 import java.util.ArrayList;
 import java.util.Random;
 
 public class HelpLogic
 {
   private static Random rnd = new Random();
 
   public static HelpInfoBean getRndHelpInfoByLvl(int lvl)
   {
     if (lvl > 20) return null;
 
     HelpInfoBean bean = null;
 
     int db_lvl = lvl / 5 + 1;
 
     int r_int = rnd.nextInt(10);
 
     switch (db_lvl)
     {
     case 1:
       if (r_int < 5)
       {
         bean = getRndHelpInfo(db_lvl, 1);
       }
       else
       {
         bean = getRndHelpInfo(db_lvl, 2);
       }
       break;
     case 2:
       if (r_int < 4)
       {
         bean = getRndHelpInfo(db_lvl, 1);
       }
       else if (r_int < 8)
       {
         bean = getRndHelpInfo(db_lvl, 2);
       }
       else
       {
         bean = getRndHelpInfo(db_lvl, 3);
       }
       break;
     case 3:
       break;
     case 4:
     }
 
     return bean;
   }
 
   public static HelpInfoBean getRndHelpInfo(int lvl, int type)
   {
     ArrayList list = getHelpList(lvl, type);
 
     if ((list != null) && (list.size() > 0))
     {
       int r_int = rnd.nextInt(list.size());
 
       return (HelpInfoBean)list.get(r_int);
     }
 
     return null;
   }
 
   public static ArrayList<HelpInfoBean> getHelpList(int lvl, int type)
   {
     ArrayList list = null;
     String key = "SGgetHelpList|" + lvl + "|" + type;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = HelpDAO.getHelpList(lvl, type);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static HelpInfoBean getHelpByID(int id)
   {
     HelpInfoBean bean = null;
     String key = "SGgetHelpByID|" + id;
     if ((bean = (HelpInfoBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = HelpDAO.getHelpByID(id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.HelpLogic
 * JD-Core Version:    0.6.2
 */