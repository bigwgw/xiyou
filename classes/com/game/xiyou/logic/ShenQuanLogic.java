 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.ShenQuanBean;
 import com.game.xiyou.bean.ShenQuanLogBean;
 import com.game.xiyou.db.ShenQuanDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class ShenQuanLogic
 {
   public static HashMap<String, Object> selectSet()
   {
     return ShenQuanDAO.selectSet();
   }
 
   public static int insertSet()
   {
     return ShenQuanDAO.insertSet();
   }
 
   public static int updateSet()
   {
     return ShenQuanDAO.updateSet();
   }
 
   public static ArrayList<ShenQuanBean> selectUserInfo(int id, int roleid)
   {
     ArrayList list = null;
     String key = "shenquan|user|" + roleid + "|" + id;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = ShenQuanDAO.selectUserInfo(id, roleid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static int insertUserInfo(int id, int roleid, String rolename)
   {
     FluctuantCache.getInstance().terminateCacheObject("shenquan|user|" + roleid + "|" + id);
     FluctuantCache.getInstance().terminateCacheObject("shenquan|sort" + id);
     return ShenQuanDAO.insertUserInfo(id, roleid, rolename);
   }
 
   public static int updateUserInfo(int id, int roleid, int win, int lose, int money, int draw)
   {
     FluctuantCache.getInstance().terminateCacheObject("shenquan|user|" + roleid + "|" + id);
     FluctuantCache.getInstance().terminateCacheObject("shenquan|sort" + id);
     return ShenQuanDAO.updateUserInfo(id, roleid, win, lose, money, draw);
   }
 
   public static ArrayList<ShenQuanBean> selectUserSort(int id)
   {
     ArrayList list = null;
     String key = "shenquan|sort" + id;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = ShenQuanDAO.selectUserSort(id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<ShenQuanBean> selectUserSortClose(int id)
   {
     return ShenQuanDAO.selectUserSortClose(id);
   }
 
   public static ArrayList<ShenQuanBean> selectUserSortClose2(int id)
   {
     ArrayList list = null;
     String key = "shenquan|c";
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = ShenQuanDAO.selectUserSortClose(id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static int insertLog(int id, int wager, int roleid, int rtype)
   {
     FluctuantCache.getInstance().terminateCacheObject("shenquan|jl");
     FluctuantCache.getInstance().terminateCacheObject("shenquan|xz" + roleid);
     return ShenQuanDAO.insertLog(id, wager, roleid, rtype);
   }
 
   public static int updateLog(int defier_id, int dtype, int state, int logid, int roleid)
   {
     FluctuantCache.getInstance().terminateCacheObject("shenquan|jl");
     FluctuantCache.getInstance().terminateCacheObject("shenquan|xz" + roleid);
     FluctuantCache.getInstance().terminateCacheObject("shenquan|count" + roleid);
     return ShenQuanDAO.updateLog(defier_id, dtype, state, logid);
   }
 
   public static ArrayList<ShenQuanLogBean> selectChallenge(int win, int roleid, int id)
   {
     return ShenQuanDAO.selectChallenge(win, roleid, id);
   }
 
   public static ArrayList<ShenQuanLogBean> selectMyjl(int roleid, int id)
   {
     ArrayList list = null;
     String key = "shenquan|jl";
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = ShenQuanDAO.selectMyjl(roleid, id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<ShenQuanLogBean> selectMyxz(int roleid, int id)
   {
     ArrayList list = null;
     String key = "shenquan|xz" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = ShenQuanDAO.selectMyxz(roleid, id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<ShenQuanLogBean> selectLogByLogid(int logid)
   {
     return ShenQuanDAO.selectLogByLogid(logid);
   }
 
   public static int updateLoaded(int logid, int roleid)
   {
     FluctuantCache.getInstance().terminateCacheObject("shenquan|count" + roleid);
     FluctuantCache.getInstance().terminateCacheObject("shenquan|xz" + roleid);
     return ShenQuanDAO.updateLoaded(logid);
   }
 
   public static ArrayList<Integer> selectUnloadCount(int id, int roleid)
   {
     ArrayList list = null;
     String key = "shenquan|count" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = ShenQuanDAO.selectUnloadCount(id, roleid);
     }
     return list;
   }
 
   public static ArrayList<ShenQuanLogBean> selectBackXZ(int id)
   {
     return ShenQuanDAO.selectBackXZ(id);
   }
 
   public static int updateCloseCX(int id)
   {
     return ShenQuanDAO.updateCloseCX(id);
   }
 
   public static int updateBackXZ(int id, int roleid, int money)
   {
     FluctuantCache.getInstance().terminateCacheObject("shenquan|sort");
     return ShenQuanDAO.updateBackXZ(id, roleid, money);
   }
 
   public static int cq(int type1, int type2)
   {
     switch (type1) {
     case 1:
       if (type2 == 1) {
         return 2;
       }
       if (type2 == 2) {
         return 0;
       }
       if (type2 == 3) {
         return 1;
       }
 
       break;
     case 2:
       if (type2 == 1) {
         return 1;
       }
       if (type2 == 2) {
         return 2;
       }
       if (type2 == 3) {
         return 0;
       }
       break;
     case 3:
       if (type2 == 1) {
         return 0;
       }
       if (type2 == 2) {
         return 1;
       }
       if (type2 == 3) {
         return 2;
       }
 
       break;
     }
 
     return -1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.ShenQuanLogic
 * JD-Core Version:    0.6.2
 */