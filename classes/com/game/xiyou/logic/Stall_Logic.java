 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.StallBean;
 import com.game.xiyou.bean.StallLogBean;
 import com.game.xiyou.bean.StallThingBean;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.db.ArmingDAO;
 import com.game.xiyou.db.ArmingShopDAO;
 import com.game.xiyou.db.CortegeDAO;
 import com.game.xiyou.db.StallDAO;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.List;
 
 public class Stall_Logic
 {
   private static String sync = "";
   public static String sync11 = "";
 
   public static ArrayList<StallThingBean> getSearchThings(String nr, int page)
   {
     if (nr.length() > 0)
     {
       return StallDAO.getSearchThings(nr, page);
     }
 
     return new ArrayList();
   }
 
   public static ArrayList<StallBean> getStallList(int otype, int style)
   {
     ArrayList list = null;
     String key = "SGgetStallList|" + otype + "|" + style;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = StallDAO.getStallList(otype, style);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static StallBean getStallBy_RoleID(int role_id)
   {
     StallBean stallB = null;
     String key = "getStallBy_RoleID|" + role_id;
     if ((stallB = (StallBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       stallB = StallDAO.getStallBy_RoleID(role_id);
 
       if (stallB == null)
       {
         stallB = new StallBean();
         stallB.setState(-9);
       }
       else
       {
         stallB.setThings(StallDAO.getStallThingsBy_RoleID(role_id));
       }
 
       FluctuantCache.getInstance().putCacheObject(key, stallB);
     }
 
     if ((stallB != null) && (stallB.getState() == -9))
     {
       return null;
     }
 
     return stallB;
   }
 
   public static StallBean CreatNewStall(int role_id, String name)
   {
     StallDAO.creatNewStall(role_id, name);
     clearUserStall(role_id);
 
     return getStallBy_RoleID(role_id);
   }
 
   public static int addNewStallThing(int lvl, int role_id, int pos, int type, int thing_id, int count, int money, int weight, String name)
   {
     if ((pos < 0) || (pos > 5))
     {
       return -9;
     }
 
     int r = StallDAO.addNewStallThing(role_id, pos, type, thing_id, count, money, lvl, weight, name);
     if (r == -9) {
       return -9;
     }
     StallDAO.updateStallType(role_id, 1, 0);
     StallDAO.updateStallState(role_id, 0);
     clearUserStall(role_id);
     clearStallList();
     return r;
   }
 
   public static int updateStallName(int role_id, String name)
   {
     int r = StallDAO.updateStallName(role_id, name);
     clearUserStall(role_id);
     clearStallList();
 
     return r;
   }
 
   public static int delStallThings(int role_id, int pos)
   {
     int r = StallDAO.delStallThings(role_id, pos);
     StallDAO.updateStallState(role_id, 0);
     StallDAO.updateStallType(role_id, 1, 0);
     clearUserStall(role_id);
     clearStallList();
 
     return r;
   }
 
   public static int delStallThingsForSell(int role_id, int pos)
   {
     int r = StallDAO.delStallThings(role_id, pos);
     clearUserStall(role_id);
     clearStallList();
 
     return r;
   }
 
   public static int descStallThingsForSell(int role_id, int pos, int num, int cWeight)
   {
     int r = StallDAO.descStallThings(role_id, pos, num, cWeight);
     clearUserStall(role_id);
     clearStallList();
 
     return r;
   }
 
   public static void checkStallNeedDel(int role_id)
   {
     int c = StallDAO.getStallThingsCountBy_RoleID(role_id);
     if (c == 0)
     {
       delStall(role_id);
     }
   }
 
   public static int delStall(int role_id)
   {
     int r = StallDAO.delStall(role_id);
     StallDAO.delStallALLThings(role_id);
     clearUserStall(role_id);
     clearStallList();
 
     return r;
   }
 
   public static int do_chutan(int role_id)
   {
     int r = StallDAO.updateStallState(role_id, 1);
     clearUserStall(role_id);
     clearStallList();
 
     return r;
   }
 
   public static int do_chutan_dabao(int role_id, int money)
   {
     int r = -9;
     if (money > 0)
     {
       r = StallDAO.updateStallType(role_id, 2, money);
     }
 
     StallDAO.updateStallState(role_id, 1);
 
     clearUserStall(role_id);
     clearStallList();
 
     return r;
   }
 
   public static void clearStallList()
   {
     String key = "";
     key = "SGgetStallList|0|0";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetStallList|0|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetStallList|1|0";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetStallList|1|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetStallList|2|0";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetStallList|2|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetStallList|3|0";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetStallList|3|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetStallList|4|0";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetStallList|4|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetStallList|5|0";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetStallList|5|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetStallList|6|0";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetStallList|6|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetStallList|7|0";
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetStallList|7|1";
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearUserStall(int role_id)
   {
     String key = "";
 
     key = "getStallBy_RoleID|" + role_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetStallLogList|" + role_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int do_stall_up(int role_id)
   {
     int r = StallDAO.do_stall_up(role_id);
     clearStallList();
     return r;
   }
 
   public static int update_price(int role_id, int pos, int money)
   {
     int r = StallDAO.update_price(role_id, pos, money);
 
     clearUserStall(role_id);
     return r;
   }
 
   public static int del_stall_things(int pos, Session ses)
   {
     synchronized (sync11) {
       int r = 0;
       StallBean myStall = getStallBy_RoleID(ses.getRoleid());
 
       if ((pos >= 0) && (pos < myStall.getThings().length))
       {
         StallThingBean stb = myStall.getThings()[pos];
         if (stb != null)
         {
           if (stb.getWeight() <= TempLogic.getUserSpace(ses.getSid()))
           {
             int d_rr = delStallThings(ses.getRoleid(), pos);
             if (d_rr == 1)
             {
               r = add_user_things(ses.getRoleid(), stb);
               myStall = getStallBy_RoleID(ses.getRoleid());
             }
             else
             {
               r = d_rr;
             }
           }
           else
           {
             r = -5;
           }
         }
       }
 
       return r;
     }
   }
 
   public static boolean del_stall_all_things(Session ses)
   {
     synchronized (sync11) {
       boolean hasError = false;
       StallBean myStall = getStallBy_RoleID(ses.getRoleid());
       for (int i = 0; i < myStall.getThings().length; i++)
       {
         StallThingBean stb = myStall.getThings()[i];
         if (stb != null)
         {
           int d_rr = delStallThings(ses.getRoleid(), i);
           if (d_rr == 1)
           {
             int r = 0;
 
             r = add_user_things(ses.getRoleid(), stb);
             myStall = getStallBy_RoleID(ses.getRoleid());
 
             if (r != 1)
             {
               hasError = true;
             }
           }
 
         }
 
       }
 
       return hasError;
     }
   }
 
   public static int add_user_things(int role_id, StallThingBean stB)
   {
     synchronized (sync) {
       int r = -9;
       switch (stB.getType()) {
       case 1:
         Goods_Bean goods = Goods_Logic.getGoodsInfo(stB.getThing_id());
         if (goods != null)
         {
           r = Goods_Logic.userAddGoods(role_id, stB.getThing_id(), stB.getCount(), 9);
         }
 
         break;
       case 2:
         Arming_Bean myarming = ArmingLogic.getArmingBeanByID(stB.getThing_id());
         if (myarming != null) {
           r = ArmingShopDAO.add_User_Arming(stB.getThing_id(), role_id, myarming.getWeight());
           ArmingLogic.clearUserArmingsBuf(role_id);
           ArmingLogic.clearUserArmingBuf(role_id, stB.getThing_id());
         }
         break;
       case 3:
         CortegeBean bean = CortegeLogic.getMyCortege(1000, stB.getThing_id());
         if (bean != null) {
           r = CortegeLogic.updateCortegeRoleID(1000, role_id, stB.getThing_id(), 2) ? 1 : -9;
         }
         break;
       case 5:
         StoneBean stonebean = ArmingLogic.getStoneBeanByID(stB.getThing_id());
         if (stonebean != null)
         {
           r = ArmingDAO.userAddStone(role_id, stB.getThing_id());
           ArmingLogic.clearUserStoneBufByUser(role_id);
 
           ArmingDAO.save_stone_log(role_id, stB.getThing_id(), stonebean.getLevel(), 33);
         }
         break;
       case 4:
       }
       return r;
     }
   }
 
   public static int add_user_things_for_buy(int role_id, StallThingBean stB)
   {
     synchronized (sync) {
       int r = -9;
       switch (stB.getType()) {
       case 1:
         Goods_Bean goods = Goods_Logic.getGoodsInfo(stB.getThing_id());
         if (goods != null)
         {
           r = Goods_Logic.userAddGoods(role_id, stB.getThing_id(), stB.getCount(), 9);
         }
 
         break;
       case 2:
         Arming_Bean myarming = ArmingLogic.getArmingBeanByID(stB.getThing_id());
         if (myarming != null) {
           r = ArmingShopDAO.add_User_Arming(stB.getThing_id(), role_id, myarming.getWeight());
           ArmingLogic.clearUserArmingsBuf(role_id);
           ArmingLogic.clearUserArmingBuf(role_id, stB.getThing_id());
         }
         break;
       case 3:
         CortegeBean bean = CortegeLogic.getMyCortege(1000, stB.getThing_id());
         if (bean != null)
         {
           if ((bean.getSort() < 4) && (bean.getLvl() >= 40))
           {
             CortegeDAO.updateCortegeZCD(bean.getId(), 0);
           }
 
           r = CortegeLogic.updateCortegeRoleID(1000, role_id, stB.getThing_id(), 2) ? 1 : -9;
         }
 
         break;
       case 5:
         StoneBean stonebean = ArmingLogic.getStoneBeanByID(stB.getThing_id());
         if (stonebean != null)
         {
           r = ArmingDAO.userAddStone(role_id, stB.getThing_id());
           ArmingLogic.clearUserStoneBufByUser(role_id);
 
           ArmingDAO.save_stone_log(role_id, stB.getThing_id(), stonebean.getLevel(), 18);
         }
         break;
       case 4:
       }
       return r;
     }
   }
 
   public static void add_pv(int role_id)
   {
     StallDAO.add_pv(role_id);
   }
 
   public static int add_cj_log(int sell_id, int buy_id, int thing_type, int thing_id, int money, int count, String buy_name, String thing_name)
   {
     return StallDAO.add_cj_log(sell_id, buy_id, thing_type, thing_id, money, count, buy_name, thing_name);
   }
 
   public static ArrayList<StallLogBean> getStallLogList(int sell_id)
   {
     ArrayList list = null;
     String key = "SGgetStallLogList|" + sell_id;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = StallDAO.getStallLogList(sell_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static String insertFavoriteStall(int role_id, StallBean stall)
   {
     String tmpStr = null;
 
     List stall_list = getFavoriteStallList(role_id);
     if (stall_list.size() >= 5)
     {
       tmpStr = "您的收藏已满，最多只可收藏5个摊位";
       return tmpStr;
     }
 
     for (StallBean cur_stall : stall_list)
     {
       if (cur_stall.getRole_id() == stall.getRole_id())
       {
         tmpStr = "您已经收藏过该摊位.";
         return tmpStr;
       }
     }
 
     StallDAO.insertFavoriteStall(role_id, stall);
     terminateFavoriteStallList(role_id);
     tmpStr = "您收藏了该摊位.";
     return tmpStr;
   }
 
   public static void deleteFavoriteStall(int role_id, int stall_id)
   {
     StallDAO.deleteFavoriteStall(role_id, stall_id);
     terminateFavoriteStallList(role_id);
   }
 
   public static void terminateFavoriteStallList(int role_id)
   {
     String key = "FavoriteStallList|" + role_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static List<StallBean> getFavoriteStallList(int role_id)
   {
     List list = null;
     String key = "FavoriteStallList|" + role_id;
     list = (List)FluctuantCache.getInstance().getCacheObject(key);
 
     if (list == null)
     {
       list = StallDAO.getFavoriteStallList(role_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<StallLogBean> getStallBuyLogList(int buy_id)
   {
     return StallDAO.getStallBuyLogList(buy_id);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.Stall_Logic
 * JD-Core Version:    0.6.2
 */