 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.FbDoorBean;
 import com.game.xiyou.db.FbDoorDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class FbDoorLogic
 {
   public static FbDoorBean selectDoor(int fbid, int siteid)
   {
     FbDoorBean door = null;
     String key = "selectDoor|" + fbid + "|" + siteid;
     if ((door = (FbDoorBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       door = FbDoorDAO.selectDoor(fbid, siteid);
       FluctuantCache.getInstance().putCacheObject(key, door);
     }
     return door;
   }
 
   public static FbDoorBean selectDoorByDoorId(int id)
   {
     FbDoorBean door = null;
     String key = "selectDoorByDoorId|" + id;
     if ((door = (FbDoorBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       door = FbDoorDAO.selectDoorByDoorId(id);
       FluctuantCache.getInstance().putCacheObject(key, door);
     }
     return door;
   }
 
   public static FbDoorBean selectDoorLog(int cid, int doorid)
   {
     FbDoorBean door = null;
     String key = "selectDoorLog|" + cid + "|" + doorid;
     if ((door = (FbDoorBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       door = FbDoorDAO.selectDoorLog(cid, doorid);
       FluctuantCache.getInstance().putCacheObject(key, door);
     }
     return door;
   }
 
   public static ArrayList<Integer> selectDoorLogByCid(int cid)
   {
     ArrayList door = null;
     String key = "selectDoorLogByCid|" + cid;
     if ((door = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       door = FbDoorDAO.selectDoorLogByCid(cid);
       FluctuantCache.getInstance().putCacheObject(key, door);
     }
     return door;
   }
 
   public static int insertDoorLog(int cid, int doorid, int durable)
   {
     FluctuantCache.getInstance().terminateCacheObject("selectDoorLogByCid|" + cid);
     FluctuantCache.getInstance().terminateCacheObject("selectDoorLog|" + cid + "|" + doorid);
     return FbDoorDAO.insertDoorLog(cid, doorid, durable);
   }
 
   public static int updateDoorLog(int cid, int doorid)
   {
     FluctuantCache.getInstance().terminateCacheObject("selectDoorLogByCid|" + cid);
     FluctuantCache.getInstance().terminateCacheObject("selectDoorLog|" + cid + "|" + doorid);
     return FbDoorDAO.updateDoorLog(cid, doorid);
   }
 
   public static HashMap<Integer, FbDoorBean> selectDoorToSite()
   {
     HashMap door = null;
     String key = "selectDoorToSite";
     if ((door = (HashMap)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       door = FbDoorDAO.selectDoorToSite();
       FluctuantCache.getInstance().putCacheObject(key, door);
     }
     return door;
   }
 
   public static FbDoorBean selectDoorToSiteByDoorId(int doorid)
   {
     FbDoorBean door = null;
     String key = "selectDoorToSiteByDoorId|" + doorid;
     if ((door = (FbDoorBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       door = FbDoorDAO.selectDoorToSiteByDoorId(doorid);
       FluctuantCache.getInstance().putCacheObject(key, door);
     }
     return door;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.FbDoorLogic
 * JD-Core Version:    0.6.2
 */