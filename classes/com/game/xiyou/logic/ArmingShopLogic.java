 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.db.ArmingShopDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.Hashtable;
 
 public class ArmingShopLogic
 {
   public static final String[] type_names = { "头盔", "武器", "铠甲", "项饰", "护腕", "战靴" };
   public static final String[] base_names = { "", "力", "气", "法", "敏", "均", "级" };
 
   public static int getShopShCount(int site)
   {
     String key = "SGgetShopShCount|" + site;
     Integer count;
     if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       count = Integer.valueOf(ArmingShopDAO.getShopShCount(site));
       FluctuantCache.getInstance().putCacheObject(key, count);
     }
 
     return count.intValue();
   }
 
   public static ArrayList<Arming_Bean> getShopArmingList(int type, int site)
   {
     ArrayList list = null;
     String key = "SGgetShopArmingList|" + type + "|" + site;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = ArmingShopDAO.getShopArmingList(type, site);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static Arming_Bean getShopArmingClassBean(int id, int site_id)
   {
     Arming_Bean ab = null;
     String key = "SGgetShopArmingClassBean|" + id + "|" + site_id;
     if ((ab = (Arming_Bean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ab = ArmingShopDAO.getShopArmingClassBean(id, site_id);
       FluctuantCache.getInstance().putCacheObject(key, ab);
     }
     return ab;
   }
 
   public static Hashtable<Integer, String> getSHTypesInfo(int site_id)
   {
     Hashtable ht = null;
     String key = "SGgetSHTypesInfo|" + site_id;
     if ((ht = (Hashtable)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ht = ArmingShopDAO.getSHTypesInfo(site_id);
       FluctuantCache.getInstance().putCacheObject(key, ht);
     }
     return ht;
   }
 
   public static ArrayList<Arming_Bean> getSHArmingList(int type, int site, int odr)
   {
     ArrayList list = null;
     String key = "SGgetSHArmingList|" + type + "|" + site + "|" + odr;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = ArmingShopDAO.getSHArmingList(type, site, odr);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static Arming_Bean getSHArmingBean(int id, int site_id)
   {
     Arming_Bean ab = null;
     String key = "SGgetSHArmingBean|" + id + "|" + site_id;
     if ((ab = (Arming_Bean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ab = ArmingShopDAO.getSHArmingBean(id, site_id);
       FluctuantCache.getInstance().putCacheObject(key, ab);
     }
     return ab;
   }
 
   public static Arming_Bean getSHArmingLogBean(int id, int site_id)
   {
     Arming_Bean ab = null;
     String key = "SGgetSHArmingLogBean|" + id + "|" + site_id;
     if ((ab = (Arming_Bean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ab = ArmingShopDAO.getSHArmingLogBean(id, site_id);
       FluctuantCache.getInstance().putCacheObject(key, ab);
     }
     return ab;
   }
 
   public static String buy_Shop_Arming(int armingid, int user_id, int count, int site, String sid, int type)
   {
     String rtn = ArmingShopDAO.buy_Shop_Arming(armingid, user_id, count, site, sid, type);
 
     ArmingLogic.clearUserArmingsBuf(user_id);
 
     return rtn;
   }
 
   public static String buy_SH_Arming(int shid, int user_id, int site, String sid)
   {
     String rtn = ArmingShopDAO.buy_SH_Arming(shid, user_id, site, sid);
 
     ArmingLogic.clearUserArmingsBuf(user_id);
 
     return rtn;
   }
 
   public static String sell_SH_Arming(int aid, int user_id, int price, int site)
   {
     String rtn = ArmingShopDAO.sell_SH_Arming(aid, user_id, price, site);
 
     ArmingLogic.clearUserArmingsBuf(user_id);
     clearSHBufByUser(site, user_id);
     return rtn;
   }
 
   public static String cancel_shc_sell(int shid, int user_id, int site)
   {
     String rtn = ArmingShopDAO.cancel_shc_sell(shid, user_id, site);
 
     ArmingLogic.clearUserArmingsBuf(user_id);
     clearSHBufByUser(site, user_id);
     return rtn;
   }
 
   public static ArrayList<Arming_Bean> getUserSHArmingLogList(int site, int user_id)
   {
     ArrayList list = null;
     String key = "SGgetUserSHArmingLogList|" + site + "|" + user_id;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = ArmingShopDAO.getUserSHArmingLogList(site, user_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void check_sh_sell_arming()
   {
     ArmingShopDAO.check_sh_sell_arming();
   }
 
   public static void clearSHBufByUser(int site, int user_id)
   {
     String key = "SGgetUserSHArmingLogList|" + site + "|" + user_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearSHBuf(int type, int site)
   {
     String key = "SGgetShopShCount|" + site;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetSHTypesInfo|" + site;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetSHArmingList|" + type + "|" + site + "|0";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetSHArmingList|" + type + "|" + site + "|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static String buy_Arming_suit(int armingid, int user_id, int count, String sid) {
     String rtn = ArmingShopDAO.buy_Arming_suit(armingid, user_id, count, sid);
 
     ArmingLogic.clearUserArmingsBuf(user_id);
 
     return rtn;
   }
 
   public static String lvlup_Arming_suit(int armingid, int user_id, int count, String sid, int oldarmid, int lvl)
   {
     String rtn = ArmingShopDAO.lvlup_Arming_suit(armingid, user_id, count, sid, oldarmid, lvl);
 
     ArmingLogic.clearUserArmingsBuf(user_id);
 
     return rtn;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.ArmingShopLogic
 * JD-Core Version:    0.6.2
 */