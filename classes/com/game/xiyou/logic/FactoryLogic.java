 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.Factory_Bean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.db.FactoryDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.Hashtable;
 import java.util.Vector;
 
 public class FactoryLogic
 {
   public static ArrayList<Factory_Bean> getFacListBySite(int site, int user_id)
   {
     ArrayList list = null;
     String key = "SGgetFacListBySite|" + site + "|" + user_id;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = FactoryDAO.getFacListBySite(site, user_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static Factory_Bean getFactoryBean(int id, int user_id, int site)
   {
     Factory_Bean bean = null;
     String key = "SGgetFactoryBean|" + id + "|" + user_id + "|" + site;
     if ((bean = (Factory_Bean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = FactoryDAO.getFactoryBean(id, user_id, site);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
 
     return bean;
   }
 
   public static ArrayList<Goods_Bean> getFacGoodsList(int f_id, int user_id)
   {
     ArrayList list = null;
     String key = "SGgetFacGoodsList|" + f_id + "|" + user_id;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = FactoryDAO.getFacGoodsList(f_id, user_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static void setGoodsPrice(int id, int user_id, int aj, int aj_id, int sell_site, int shop_type)
   {
     FactoryDAO.setGoodsPrice(id, user_id, aj, aj_id);
     int price = getFacGoodsPrice(id, user_id, aj_id);
 
     FactoryDAO.fcOrder(sell_site, user_id, aj_id, shop_type);
 
     FactoryDAO.setOrderGoodsPrice(sell_site, user_id, aj_id, price);
 
     clearFacGoodsLisetBuf(id, user_id);
   }
 
   public static ArrayList<Goods_Bean> getCanC_GoodsList(int type)
   {
     ArrayList list = null;
     String key = "SGgetCanC_GoodsListt|" + type;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = FactoryDAO.getCanC_GoodsList(type);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static Vector<Integer> getYZ_Goods_list(int id, int user_id)
   {
     Vector v = FactoryDAO.getYZ_Goods_list(id, user_id);
 
     return v;
   }
 
   public static Hashtable<Integer, Integer> getZS_Goods_Count(int id, int user_id, int shop_type)
   {
     return FactoryDAO.getZS_Goods_Count(id, user_id, shop_type);
   }
 
   public static void addGoods(int f_id, int user_id, int addid, int price)
   {
     FactoryDAO.addGoods(f_id, user_id, addid, price);
     clearFacGoodsLisetBuf(f_id, user_id);
   }
 
   public static void delGoods(int f_id, int user_id, int addid)
   {
     FactoryDAO.delGoods(f_id, user_id, addid);
     clearFacGoodsLisetBuf(f_id, user_id);
   }
 
   public static void doDhGoods(Factory_Bean bean, int sell_site_id, int user_id, int goods_id, int price, int count, int shop_type)
   {
     Goods_Bean g_bean = Goods_Logic.getGoodsInfo(goods_id);
     if ((g_bean != null) && (bean != null))
     {
       if (g_bean.getPoint() <= bean.getPoint())
       {
         FactoryDAO.doDhGoods(sell_site_id, user_id, goods_id, price, count, shop_type);
 
         FactoryDAO.updatePoint(bean.getId(), user_id, -g_bean.getPoint());
 
         clearFacBuf(bean.getId(), user_id, bean.getSite());
       }
     }
   }
 
   public static int getFacGoodsPrice(int f_id, int user_id, int goods_id)
   {
     Integer price = null;
     String key = "SGgetFacGoodsPrice|" + f_id + "|" + user_id + "|" + goods_id;
     if ((price = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       price = new Integer(FactoryDAO.getFacGoodsPrice(f_id, user_id, goods_id));
       FluctuantCache.getInstance().putCacheObject(key, price);
     }
 
     return price.intValue();
   }
 
   public static void clearFacGoodsLisetBuf(int f_id, int user_id)
   {
     String key = "SGgetFacGoodsList|" + f_id + "|" + user_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearFacBuf(int id, int user_id, int site)
   {
     String key = "SGgetFactoryBean|" + id + "|" + user_id + "|" + site;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.FactoryLogic
 * JD-Core Version:    0.6.2
 */