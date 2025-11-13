 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.FightVideoTapeBean;
 import com.game.xiyou.db.FightDAO;
 import com.game.xiyou.db.FightVideoTapeDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 
 public class FightVideoTapeLogic
 {
   public static ArrayList<FightVideoTapeBean> SELECT_FightVideoTape_RecommendList()
   {
     ArrayList list = null;
     String key = "SELECT_FightVideoTape_RecommendList";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = FightVideoTapeDAO.SELECT_FightVideoTape_RecommendList();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
   public static void terminateSELECT_FightVideoTape_RecommendList() {
     String key = "SELECT_FightVideoTape_RecommendList";
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int SELECT_Recommend(int fightid) {
     Integer count = Integer.valueOf(0);
     String key = "SELECT_Recommend|" + fightid;
     if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       count = Integer.valueOf(FightVideoTapeDAO.SELECT_Recommend(fightid));
       FluctuantCache.getInstance().putCacheObject(key, count);
     }
     return count.intValue();
   }
   public static void terminateSELECT_Recommend(int fightid) {
     String key = "SELECT_Recommend|" + fightid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int SELECT_FightVideo_IS_Opne(int roleid) {
     Integer count = Integer.valueOf(0);
     String key = "SELECT_FightVideo_IS_Opne|" + roleid;
     if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       count = Integer.valueOf(FightDAO.selectVideoState(roleid));
       FluctuantCache.getInstance().putCacheObject(key, count);
     }
     return count.intValue();
   }
   public static void terminateSELECT_FightVideo_IS_Opne(int roleid) {
     String key = "SELECT_FightVideo_IS_Opne|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static FightVideoTapeBean SELECT_FIGHTVIDEOTAPE_INFO(int fightid)
   {
     FightVideoTapeBean bean = null;
     String key = "SELECT_FIGHTVIDEOTAPE_INFO |" + fightid;
     if ((bean = (FightVideoTapeBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = FightVideoTapeDAO.SELECT_FIGHTVIDEOTAPE_INFO(fightid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static FightVideoTapeBean SELECT_FIGHTVIDEOTAPE_INTRO(int roleid, int fightid)
   {
     FightVideoTapeBean bean = null;
     String key = "SELECT_FIGHTVIDEOTAPE_INTRO |" + roleid + "|" + fightid;
     if ((bean = (FightVideoTapeBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = FightVideoTapeDAO.SELECT_FIGHTVIDEOTAPE_INTRO(fightid, roleid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static void terminateSELECT_FIGHTVIDEOTAPE_INTRO(int roleid, int fightid)
   {
     String key = "SELECT_FIGHTVIDEOTAPE_INTRO |" + roleid + "|" + fightid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static ArrayList<FightVideoTapeBean> selectUserActivityMovie(int roleid, int site_type, int fight_index_id) {
     ArrayList list = null;
     String key = "selectUserActivityMovie |" + roleid + "|" + site_type;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = FightDAO.selectUserActivityMovie(roleid, site_type, fight_index_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     FluctuantCache.getInstance().terminateCacheObject(key);
     return list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.FightVideoTapeLogic
 * JD-Core Version:    0.6.2
 */