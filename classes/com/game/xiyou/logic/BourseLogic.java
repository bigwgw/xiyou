 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.OrderBargainBean;
 import com.game.xiyou.bean.Order_Bean;
 import com.game.xiyou.bean.Order_Stat_Bean;
 import com.game.xiyou.db.GoodsDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.Hashtable;
 
 public class BourseLogic
 {
   public static Hashtable<Integer, Integer> Site_Buy_Price_hast = new Hashtable();
   public static final int SYS_ID = 1000;
   public static final int SYS_ORDER_MIN_COUNT = 150000;
   public static final int SYS_ORDER_DIS_COUNT = 100000;
   public static final float SYS_TAX = 0.95F;
 
   public static ArrayList<Goods_Bean> getShopGoodsList(int type, int site, int shop_type)
   {
     ArrayList list = null;
     String key = "SGgetShopGoodsList|" + type + "|" + site + "|" + shop_type;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = GoodsDAO.getShopGoodsList(type, site, shop_type);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     if (list != null)
     {
       for (int i = 0; i < list.size(); i++)
       {
         Goods_Bean bean = (Goods_Bean)list.get(i);
         int id = bean.getId();
         Integer bp = (Integer)Site_Buy_Price_hast.get(new Integer(site * 10000 + id));
         if (bp != null)
         {
           bean.setBuy_price(bp.intValue());
           list.set(i, bean);
         }
       }
 
     }
 
     return list;
   }
 
   public static Goods_Bean getGoodsBean(int goodsid, int site)
   {
     Goods_Bean bean = null;
     String key = "SGgetGoodsBean|" + goodsid;
     if ((bean = (Goods_Bean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = GoodsDAO.getGoodsBean(goodsid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
 
     if (bean != null)
     {
       int id = bean.getId();
       Integer bp = (Integer)Site_Buy_Price_hast.get(new Integer(site * 10000 + goodsid));
       if (bp != null)
       {
         bean.setBuy_price(bp.intValue());
       }
 
     }
 
     return bean;
   }
 
   public static int[] getGoodsLowPrice_Coutn(int goodsid, int site)
   {
     int[] rtn = new int[2];
 
     ArrayList list = getOrderStatInfoList(goodsid, site);
     boolean hasS = false;
     for (int i = 0; i < list.size(); i++)
     {
       Order_Stat_Bean ob = (Order_Stat_Bean)list.get(i);
       if (ob.getType() == 1)
       {
         if (ob.getPrice() > 0)
         {
           Site_Buy_Price_hast.put(Integer.valueOf(site * 10000 + goodsid), Integer.valueOf(ob.getPrice()));
         }
         return new int[] { ob.getPrice(), ob.getCount() };
       }
 
     }
 
     return rtn;
   }
 
   public static ArrayList<Order_Stat_Bean> getOrderStatInfoList(int gid, int site)
   {
     ArrayList list = null;
 
     String key = "SGgetOrderStatInfoList|" + gid + "|" + site;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = GoodsDAO.getOrderStatInfoList(gid, site);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static ArrayList<Order_Bean> getMyOrderList(int uid, int type, int site, int shop_type)
   {
     ArrayList list = null;
 
     String key = "SGgetMyOrderList|" + uid + "|" + type + "|" + site + "|" + shop_type;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = GoodsDAO.getMyOrderList(uid, type, site, shop_type);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static ArrayList<Order_Bean> getMyOrderFarmList(int uid, int site, int shop_type)
   {
     ArrayList list = null;
 
     String key = "SGgetMyOrderFarmList|" + uid + "|" + site + "|" + shop_type;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = GoodsDAO.getMyOrderFarmList(uid, site, shop_type);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static ArrayList<Order_Bean> getOrderList(int gid, int site, int price, int otype)
   {
     return GoodsDAO.getOrderList(gid, site, price, otype);
   }
 
   public static Order_Bean getFarmOrderTGInfo(int uid, int site, int goodsid)
   {
     return GoodsDAO.getFarmOrderTGInfo(uid, site, goodsid);
   }
 
   public static Order_Bean getOrderBean(int order_id, int type)
   {
     Order_Bean bean = null;
 
     String key = "SGgetOrderBean|" + order_id + "|" + type;
     if ((bean = (Order_Bean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = GoodsDAO.getOrderBean(order_id, type);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
 
     return bean;
   }
 
   public static ArrayList<OrderBargainBean> getOrderCJList(int orderid, int type)
   {
     ArrayList list = null;
 
     String key = "SGgetOrderCJList|" + orderid + "|" + type;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = GoodsDAO.getOrderCJList(orderid, type);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static boolean can_Buy_Goods(int gid, int site)
   {
     String a = null;
     String key = "SGcan_Buy_Goods|" + gid + "|" + site;
     if ((a = (String)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       a = GoodsDAO.can_Buy_Goods(gid, site) ? "1" : "0";
       FluctuantCache.getInstance().putCacheObject(key, a);
     }
     if ((a != null) && (a.equals("1")))
     {
       return true;
     }
 
     return false;
   }
 
   public static String direct_buy(int user_id, int site, int gid, int count, int user_money)
   {
     String rtn = "";
 
     if (user_money < 0) return "您的资金不足.";
 
     if (can_Buy_Goods(gid, site))
     {
       rtn = GoodsDAO.direct_buy(user_id, site, gid, count, user_money);
     }
     else
     {
       return "所选商品不存在.";
     }
     return rtn;
   }
 
   public static int cancel_Order(int user_id, int order_id, int type)
   {
     int rtn = GoodsDAO.cancel_Order(user_id, order_id, type);
 
     return rtn;
   }
 
   public static int create_order(int user_id, int site, int gid, int count, int price, int type, int can_cancel, int shop_type, int weight, String sid)
   {
     int rtn = 0;
 
     if (type == 2)
     {
       if (Goods_Logic.getUserGoodsCount(user_id, gid) < count)
       {
         return -2;
       }
 
     }
     else if (can_Buy_Goods(gid, site))
     {
       if ((TempLogic.getUserMoney(user_id) < price * count) || (price * count < 0))
       {
         return -1;
       }
 
       if ((TempLogic.getUserSpace(sid) < weight * count) && (weight > 0))
       {
         return -3;
       }
     }
     else
     {
       return -1;
     }
 
     rtn = GoodsDAO.create_order(user_id, site, gid, count, price, type, can_cancel, shop_type);
 
     return rtn;
   }
 
   public static ArrayList<MyGoodsBean> getUserSellGoodsList(int userid, int shop_type, int site)
   {
     ArrayList list = null;
     String key = "SGgetUserSellGoodsList|" + userid + "|" + site + "|" + shop_type;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = GoodsDAO.getUserSellGoodsList(userid, shop_type, site);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     if (list != null)
     {
       for (int i = 0; i < list.size(); i++)
       {
         MyGoodsBean bean = (MyGoodsBean)list.get(i);
         int id = bean.getId();
         Integer bp = (Integer)Site_Buy_Price_hast.get(new Integer(site * 10000 + id));
         if (bp != null)
         {
           bean.setBuy_price(bp.intValue());
           list.set(i, bean);
         }
       }
 
     }
 
     return list;
   }
 
   public static boolean hasFarmOrder(int user_id, int site, int shop_type)
   {
     return GoodsDAO.hasFarmOrder(user_id, site, shop_type);
   }
 
   public static void day_Check_Sys_Order()
   {
     GoodsDAO.day_Check_Sys_Order();
   }
 
   public static void clearOrderBuf(int gid, int site)
   {
     String key = "SGgetOrderStatInfoList|" + gid + "|" + site;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearOrderBufByOid(int order_id)
   {
     String key = "SGgetOrderBean|" + order_id + "|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetOrderBean|" + order_id + "|2";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetOrderCJList|" + order_id + "|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetOrderCJList|" + order_id + "|2";
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearOrderBufByUser(int uid, int site, int shop_type)
   {
     String key = "SGgetMyOrderList|" + uid + "|1|" + site + "|" + shop_type;
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetMyOrderList|" + uid + "|2|" + site + "|" + shop_type;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserSellGoodsList|" + uid + "|" + site + "|" + shop_type;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.BourseLogic
 * JD-Core Version:    0.6.2
 */