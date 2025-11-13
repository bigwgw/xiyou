 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.FightHelperDropBean;
 import com.game.xiyou.bean.FightHelperLogsBean;
 import com.game.xiyou.bean.FightHelperTryBean;
 import com.game.xiyou.db.FightHelpDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 
 public class FightHelperLogic
 {
   public static FightHelperTryBean selectFightTry(int roleid)
   {
     FightHelperTryBean bean = null;
     String key = "selectFightTry|" + roleid;
     if ((bean = (FightHelperTryBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = FightHelpDAO.selectFightTry(roleid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static int insertFightTry(int roleid)
   {
     FluctuantCache.getInstance().terminateCacheObject("selectFightTry|" + roleid);
     return FightHelpDAO.insertFightTry(roleid);
   }
 
   public static int updateFightTry(int roleid)
   {
     FluctuantCache.getInstance().terminateCacheObject("selectFightTry|" + roleid);
     return FightHelpDAO.updateFightTry(roleid);
   }
 
   public static void clearFightTry()
   {
     FluctuantCache.getInstance().terminate();
     FightHelpDAO.clearFightTry();
   }
 
   public static FightHelperLogsBean selectFightLogs(int roleid, int day)
   {
     FightHelperLogsBean bean = null;
     String key = "selectFightLogs|" + roleid + "|" + day;
     if ((bean = (FightHelperLogsBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = FightHelpDAO.selectFightLogs(roleid, day);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static int insertFightLogs(int roleid, int fight_count, int day)
   {
     String key = "selectFightLogs|" + roleid + "|" + day;
     FluctuantCache.getInstance().terminateCacheObject(key);
     return FightHelpDAO.insertFightLogs(roleid, fight_count, day);
   }
 
   public static int updateFightLogs(int roleid, int day, int fight_cout)
   {
     String key = "selectFightLogs|" + roleid + "|" + day;
     FluctuantCache.getInstance().terminateCacheObject(key);
     return FightHelpDAO.updateFightLogs(roleid, day, fight_cout);
   }
 
   public static ArrayList<FightHelperLogsBean> selectFightLogsOrderBy20(int day)
   {
     return FightHelpDAO.selectFightLogsOrderBy20(day);
   }
 
   public static void clearFightLogs()
   {
     FightHelpDAO.clearFightLogs();
     FightHelpDAO.clearFightCortegeLogs();
     FluctuantCache.getInstance().terminate();
   }
 
   public static ArrayList<FightHelperDropBean> selectFightDrop(int roleid)
   {
     ArrayList list = null;
     String key = "selectFightDrop|" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = FightHelpDAO.selectFightDrop(roleid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static int insertFightDrop(int roleid, String descr)
   {
     FluctuantCache.getInstance().terminateCacheObject("selectFightDrop|" + roleid);
     return FightHelpDAO.insertFightDrop(roleid, descr);
   }
 
   public static void clearFightDrop()
   {
     FluctuantCache.getInstance().terminate();
     FightHelpDAO.clearFightDrop();
   }
 
   public static FightHelperLogsBean selectFightCortegeLogs(int cortegeid, int day)
   {
     FightHelperLogsBean bean = null;
     String key = "selectFightCortegeLogs|" + cortegeid + "|" + day;
     if ((bean = (FightHelperLogsBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = FightHelpDAO.selectFightCortegeLogs(cortegeid, day);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static int insertFightCortegeLogs(int cortegeid, int fight_count, int day)
   {
     String key = "insertFightCortegeLogs|" + cortegeid + "|" + day;
     FluctuantCache.getInstance().terminateCacheObject(key);
     return FightHelpDAO.insertFightCortegeLogs(cortegeid, fight_count, day);
   }
 
   public static int updateFightCortegeLogs(int cortegeid, int day, int fight_cout)
   {
     String key = "updateFightCortegeLogs|" + cortegeid + "|" + day;
     FluctuantCache.getInstance().terminateCacheObject(key);
     return FightHelpDAO.updateFightCortegeLogs(cortegeid, day, fight_cout);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.FightHelperLogic
 * JD-Core Version:    0.6.2
 */