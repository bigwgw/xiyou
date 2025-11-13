 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.db.ForgeDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 
 public class ForgeLogic
 {
   public static ArrayList<Arming_Bean> getArmingList(int type, int base)
   {
     ArrayList list = null;
     String key = "getArmingList|" + type + "|" + base;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = ForgeDAO.getArmingList(type, base);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static Arming_Bean getArmingDetail(int id)
   {
     Arming_Bean ab = null;
     String key = "getArmingDetail|" + id;
     if ((ab = (Arming_Bean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ab = ForgeDAO.getArmingDetail(id);
       FluctuantCache.getInstance().putCacheObject(key, ab);
     }
     return ab;
   }
 
   public static Arming_Bean getForgeSecondGoods(int user_id, int firstid)
   {
     Arming_Bean ab = null;
     String key = "getForgeSecondGoods|" + user_id;
     if ((ab = (Arming_Bean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ab = ForgeDAO.getArmingDetail(user_id);
       FluctuantCache.getInstance().putCacheObject(key, ab);
     }
     return ab;
   }
 
   public static int forgeMakeArming(int armingid, int count, int user_id, String sid, int wood)
   {
     if (SanGuoUtil.SYS_IS_BUSY) return -100;
     int rtn = ForgeDAO.forgeMakeArming(armingid, count, user_id, sid, wood);
     ArmingLogic.clearUserArmingsBuf(user_id);
     return rtn;
   }
 
   public static int forgeMergeArming(int first, int second, int action, int user_id, String sid) {
     if (SanGuoUtil.SYS_IS_BUSY) return 100;
 
     int rtn = ForgeDAO.forgeMergeArming(first, second, action, user_id, sid);
     ArmingLogic.clearUserArmingsBuf(user_id);
     return rtn;
   }
 
   public static int getForgePrice(int level)
   {
     int price = 0;
     if (level == 1) {
       price = 100;
     }
     if (level == 2) {
       price = 200;
     }
     if (level == 3) {
       price = 400;
     }
     if (level == 4) {
       price = 700;
     }
     if (level == 5) {
       price = 1100;
     }
     if (level == 6) {
       price = 1600;
     }
     if (level == 7) {
       price = 2200;
     }
     if (level == 8) {
       price = 2900;
     }
     if (level == 9) {
       price = 3700;
     }
     if (level == 10) {
       price = 4600;
     }
     return price;
   }
 
   public static int getMergePrice(int level) {
     int price = 0;
     if (level == 2) {
       price = 100;
     }
     if (level == 3) {
       price = 200;
     }
     if (level == 4) {
       price = 400;
     }
     if (level == 5) {
       price = 800;
     }
     if (level == 6) {
       price = 1600;
     }
     if (level == 7) {
       price = 3200;
     }
     if (level == 8) {
       price = 6400;
     }
     if (level == 9) {
       price = 12800;
     }
     if (level == 10) {
       price = 25600;
     }
     return price;
   }
 
   public static int getForgeArmingGoods(Arming_Bean ab) {
     int goodsid = 0;
     if ((ab.getType() == 2) || (ab.getType() == 3)) {
       goodsid = 38 + ab.getLevel() - 1;
     }
 
     if ((ab.getType() == 1) || (ab.getType() == 6)) {
       goodsid = 48 + ab.getLevel() - 1;
     }
 
     if ((ab.getType() == 4) || (ab.getType() == 5)) {
       goodsid = 58 + ab.getLevel() - 1;
     }
 
     return goodsid;
   }
 
   public static ArrayList<Arming_Bean> getUserArmingListbyLevel(int level, int userid) {
     return ForgeDAO.getUserArmingListbyLevel(level, userid);
   }
 
   public static ArrayList<Arming_Bean> getUserArmingListbyLevel(int type1, int type2, int level, int user_id) {
     ArrayList abl = null;
 
     abl = ForgeDAO.getUserArmingListbyLevel(type1, type2, level, user_id);
 
     return abl;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.ForgeLogic
 * JD-Core Version:    0.6.2
 */