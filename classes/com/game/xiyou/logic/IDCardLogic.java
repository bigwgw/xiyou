 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.IDCardBean;
 import com.game.xiyou.db.IDCardDAO;
 import com.mag8.cache.engine.FluctuantCache;
 
 public class IDCardLogic
 {
   public static IDCardBean getIDCardBeanByUserid(int userid)
   {
     IDCardBean icb = null;
     String key = "getIDCardBeanByUserid|" + userid;
     if ((icb = (IDCardBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       icb = IDCardDAO.getIDCardBeanByUserid(userid);
       FluctuantCache.getInstance().putCacheObject(key, icb);
     }
     return icb;
   }
 
   public static Integer getIDCardDayByUserid(int userid)
   {
     Integer day = null;
     String key = "getIDCardDayByUserid|" + userid;
     if ((day = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       day = Integer.valueOf(IDCardDAO.getIDCardDayByUserid(userid));
       FluctuantCache.getInstance().putCacheObject(key, day);
     }
     return day;
   }
 
   public static void clearIDCardDayCache(int userid) {
     String key = "getIDCardDayByUserid|" + userid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static boolean checkIDCard(int userid) {
     if (!IDCardDAO.checkIDCardByUserid(userid)) {
       IDCardDAO.addIDCardCheck(userid);
     }
     return true;
   }
 
   public static Integer ifIDCardGetPrize(String idcard)
   {
     Integer flag = null;
     String key = "ifIDCardGetPrize|" + idcard;
     if ((flag = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       flag = Integer.valueOf(IDCardDAO.ifIDCardGetPrize(idcard));
       FluctuantCache.getInstance().putCacheObject(key, flag);
     }
     return flag;
   }
 
   public static void clearIDCardPrizeCache(String idcard)
   {
     String key = "ifIDCardGetPrize|" + idcard;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int selectIDCardUserNum(String idcard)
   {
     return IDCardDAO.selectIDCardUserNum(idcard);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.IDCardLogic
 * JD-Core Version:    0.6.2
 */