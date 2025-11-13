 package com.game.xiyou.logic;
 
 import com.game.xiyou.db.FbAchievementDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 
 public class FbAchievementLogic
 {
   public static int completeCount(int fbid, int rid, int cid)
   {
     return FbAchievementDAO.completeCount(fbid, rid, cid);
   }
 
   public static ArrayList<Integer> killNpc(int cid, int rid)
   {
     return FbAchievementDAO.killNpc(cid, rid);
   }
 
   public static int allScore(int cid)
   {
     return FbAchievementDAO.allScore(cid);
   }
 
   public static int oneScore(int cid, int rid)
   {
     return FbAchievementDAO.oneScore(cid, rid);
   }
 
   public static int notOut(int cid)
   {
     return FbAchievementDAO.notOut(cid);
   }
 
   public static int timeLimit(int cid, int s)
   {
     return FbAchievementDAO.timeLimit(cid, s);
   }
 
   public static ArrayList<Integer> selectDetailid(int fbid, int type)
   {
     return FbAchievementDAO.selectDetailid(fbid, type);
   }
 
   public static String selectAchievementPrize(int fbid, int type)
   {
     String re = "";
     String key = "selectAchievementPrize|" + fbid + "|" + type;
     if (FluctuantCache.getInstance().getCacheObject(key) == null)
     {
       re = FbAchievementDAO.selectAchievementPrize(fbid, type);
       FluctuantCache.getInstance().putCacheObject(key, re);
     } else {
       re = FluctuantCache.getInstance().getCacheObject(key);
     }
     return re;
   }
 
   public static String selectAchievementDetail(int fbid, int type)
   {
     String re = "";
     String key = "selectAchievementDetail|" + fbid + "|" + type;
     if (FluctuantCache.getInstance().getCacheObject(key) == null)
     {
       re = FbAchievementDAO.selectAchievementDetail(fbid, type);
       FluctuantCache.getInstance().putCacheObject(key, re);
     } else {
       re = FluctuantCache.getInstance().getCacheObject(key);
     }
     return re;
   }
 
   public static ArrayList<Integer> selectAchievementCount(int fbid)
   {
     ArrayList list = null;
     String key = "selectAchievementCount|" + fbid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FbAchievementDAO.selectAchievementCount(fbid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.FbAchievementLogic
 * JD-Core Version:    0.6.2
 */