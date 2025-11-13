 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.BankLogBean;
 import com.game.xiyou.bean.VIPCardBean;
 import com.game.xiyou.db.VIPCardDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import java.util.ArrayList;
 
 public class VIPCardLogic
 {
   public static final int VIP_COUNT = 12;
   public static final int VIP_TQ_GOLD = 10;
 
   public static boolean checkHasVIPCard(int user_id)
   {
     Boolean has = null;
     String key = "SGcheckHasVIPCard|" + user_id;
     if ((has = (Boolean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       has = Boolean.valueOf(VIPCardDAO.checkHasVIPCard(user_id));
       PermanentCache.getInstance().putCacheObject(key, has);
     }
     return has.booleanValue();
   }
 
   public static void day_do_tq()
   {
     VIPCardDAO.day_do_tq();
   }
 
   public static int do_tq(int user_id)
   {
     VIPCardBean bean = getVIPCardInfo(user_id);
     if (bean != null)
     {
       return VIPCardDAO.do_tq(bean);
     }
 
     return -3;
   }
 
   public static ArrayList<BankLogBean> getVIP_logs(int user_id)
   {
     ArrayList list = null;
     String key = "SGgetVIP_logs|" + user_id;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = VIPCardDAO.getVIP_logs(user_id);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static VIPCardBean getVIPCardInfo(int user_id)
   {
     VIPCardBean bean = null;
     String key = "SGgetVIPCardInfo|" + user_id;
     if ((bean = (VIPCardBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = VIPCardDAO.getVIPCardInfo(user_id);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static void clearBufByUser(int userid)
   {
     String key = "SGcheckHasVIPCard|" + userid;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetVIPCardInfo|" + userid;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetVIP_logs|" + userid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.VIPCardLogic
 * JD-Core Version:    0.6.2
 */