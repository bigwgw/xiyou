 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.db.BdSilverDAO;
 import com.game.xiyou.db.GoodsDAO;
 import com.mag8.cache.engine.FluctuantCache;
 
 public class BdSilverLogic
 {
   public static int BD_GOODS = 1;
   public static int BD_STONE = 2;
   public static int BD_CORTEGE = 3;
   public static int BD_ARMING = 4;
 
   public static int userAddBdSliver(int rid, int money, int type, int gid, int count)
   {
     if (money > 0)
     {
       if (increateRoleBindingSilver(rid, money)) {
         if (((money >= 1000) || (type < 3)) && (rid > 1000)) {
           BdSilverDAO.saveLog_BdSilver(rid, money, type, gid, count, getUserBinDingMoney(rid));
         }
         clearUserBinDingMoney(rid);
         return 1;
       }
 
       return -1;
     }
 
     if (money < 0)
     {
       if (descreateRoleBinDingSilver(rid, -money)) {
         if (((money <= -1000) || (type < 3)) && (rid > 1000)) {
           BdSilverDAO.saveLog_BdSilver(rid, money, type, gid, count, getUserBinDingMoney(rid));
         }
         clearUserBinDingMoney(rid);
         return 1;
       }
       return -1;
     }
 
     return 1;
   }
 
   public static int getUserBinDingMoney(int rid)
   {
     String key = "SGgetUserBinDingMoney|" + rid;
     Integer money;
     if ((money = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       money = Integer.valueOf(BdSilverDAO.getUserBinDingMoney(rid));
       FluctuantCache.getInstance().putCacheObject(key, money);
     }
     return money.intValue();
   }
 
   public static void clearUserBinDingMoney(int user_id) {
     String key = "SGgetUserBinDingMoney|" + user_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   private static boolean increateRoleBindingSilver(int rid, int money)
   {
     return BdSilverDAO.increateRoleBindingSilver(rid, money);
   }
 
   private static boolean descreateRoleBinDingSilver(int rid, int money)
   {
     return BdSilverDAO.descreateRoleBinDingSilver(rid, money);
   }
 
   public static void updateGoodsToBinDing(int type, int goodsid)
   {
     BdSilverDAO.updateGoodsToBinDing(type, goodsid);
   }
 
   public static int userAddBinDingGoods(int uid, int gid, int count, int type)
   {
     String key = "SGuserAddGoods|" + uid + "|" + gid + "|" + count;
     if ((count > 0) && ((type == 31) || (type == 52)))
     {
       Long lTime = null;
       if ((lTime = (Long)FluctuantCache.getInstance().getCacheObject(key)) != null)
       {
         if (System.currentTimeMillis() - lTime.longValue() < 3000L)
         {
           return -1;
         }
       }
     }
 
     if ((gid != 126) && (gid != 127) && (gid != 150)) {
       if (count > 0) {
         increateUserBinDingGoods(uid, gid, count);
 
         FluctuantCache.getInstance().putCacheObject(key, 
           new Long(System.currentTimeMillis()));
       }
       else if (count < 0) {
         MyGoodsBean mgb = GoodsDAO.getMyGoods(uid, gid);
 
         if (mgb == null) {
           return -1;
         }
 
         if (mgb.getBd_num() + mgb.getNum() == -count)
         {
           if (!BdSilverDAO.deleteUserBinDingGoods(uid, gid, -count)) {
             return -1;
           }
 
         }
         else if (mgb.getBd_num() <= 0) {
           GoodsDAO.deleteUserGoods(uid, gid, -count);
           GoodsDAO.saveErr_Log_Goods(uid, gid, count, 
             mgb.getNum() + mgb.getBd_num());
           Goods_Logic.clearUserGoods(uid);
           Goods_Logic.clearUserGoodsByID(uid, gid); } else {
           if (mgb.getBd_num() < -count)
           {
             GoodsDAO.saveErr_Log_Goods(uid, gid, count, 
               mgb.getBd_num());
             Goods_Logic.clearUserGoods(uid);
             Goods_Logic.clearUserGoodsByID(uid, gid);
             return -1;
           }if (!BdSilverDAO.updateUserGoodsJ(uid, gid, -count)) {
             Goods_Logic.clearUserGoods(uid);
             Goods_Logic.clearUserGoodsByID(uid, gid);
             return -1;
           }
 
         }
 
       }
 
       GoodsDAO.saveLog_Goods(uid, gid, count, type);
       if ((gid >= 362) && (gid <= 366) && (count == 1)) {
         key = "getUserLogGoods|" + uid;
         FluctuantCache.getInstance().terminateCacheObject(key);
       }
       if ((gid >= 448) && (type == 6)) {
         key = "getUserSuiPianLog|" + uid + "|" + 0;
         FluctuantCache.getInstance().terminateCacheObject(key);
 
         key = "getUserSuiPianLog|" + uid + "|" + 1;
         FluctuantCache.getInstance().terminateCacheObject(key);
       }
 
       GoodsDAO.updateUserWeight(uid);
       Goods_Logic.clearUserGoods(uid);
       Goods_Logic.clearUserGoodsByID(uid, gid);
     }
 
     return 1;
   }
 
   public static void increateUserBinDingGoods(int user_id, int goodsid, int num) {
     Goods_Bean goods = Goods_Logic.getGoodsInfo(goodsid);
     if ((goods != null) && 
       (!BdSilverDAO.insertUserBinDingGoods(user_id, goods.getType(), goodsid, 
       num)))
       BdSilverDAO.updateUserBinDingGoods(user_id, goodsid, num, 
         BdSilverDAO.INCREATE_USER_BD_GOODS);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.BdSilverLogic
 * JD-Core Version:    0.6.2
 */