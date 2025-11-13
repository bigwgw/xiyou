 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.GoodsDAO;
 import com.mag8.cache.engine.FluctuantCache;
 
 public class TempLogic
 {
   public static int userAddMoney(int rid, int money, int type, int gid, int count)
   {
     if (money > 0)
     {
       if (User.increateRoleSilver(rid, money))
       {
         if (((money >= 1000) || (type < 3)) && (rid > 1000))
         {
           GoodsDAO.saveLog_Money(rid, money, type, gid, count, getUserMoney(rid));
         }
         clearUserMoneyFS(rid);
         AccomplishmentLogic.updateAccomplishment(rid, 21, 0, getUserMoney(rid));
         return 1;
       }
 
       clearUserMoneyFS(rid);
       return -1;
     }
 
     if (money < 0)
     {
       if (User.descreateRoleSilver(rid, -money))
       {
         GoodsDAO.saveLog_Money(rid, money, type, gid, count, getUserMoney(rid));
 
         clearUserMoneyFS(rid);
         return 1;
       }
 
       clearUserMoneyFS(rid);
       return -1;
     }
 
     clearUserMoneyFS(rid);
 
     return 1;
   }
 
   public static int userAddGold(int rid, int gold, int type, int gid, int count)
   {
     if (gold > 0)
     {
       if (User.increateRoleGold(rid, gold))
       {
         GoodsDAO.saveLog_Gold(rid, gold, type, gid, count, getUserGold(rid));
         clearUserGoldFS(rid);
         AccomplishmentLogic.updateAccomplishment(rid, 22, 0, getUserGold(rid));
         return 1;
       }
 
       clearUserGoldFS(rid);
       return -1;
     }
 
     if (gold < 0)
     {
       if (User.descreateRoleGold(rid, -gold))
       {
         GoodsDAO.saveLog_Gold(rid, gold, type, gid, count, getUserGold(rid));
         clearUserGoldFS(rid);
         return 1;
       }
 
       clearUserGoldFS(rid);
       return -1;
     }
 
     clearUserGoldFS(rid);
     return 0;
   }
 
   public static int getUserMoney(int rid)
   {
     return User.getRoleMoney(rid);
   }
 
   public static int getUserGold(int rid)
   {
     return User.getRoleGold(rid);
   }
 
   public static int getUserMoneyForSite(int rid)
   {
     String key = "SGgetUserMoneyFS|" + rid;
     Integer money;
     if ((money = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       money = new Integer(User.getRoleMoney(rid));
       FluctuantCache.getInstance().putCacheObject(key, money);
     }
 
     return money.intValue();
   }
 
   public static int getUserGoldForSite(int rid)
   {
     String key = "SGgetUserGoldFS|" + rid;
     Integer gold;
     if ((gold = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       gold = new Integer(User.getRoleGold(rid));
       FluctuantCache.getInstance().putCacheObject(key, gold);
     }
 
     return gold.intValue();
   }
 
   public static void clearUserMoneyFS(int rid)
   {
     String key = "SGgetUserMoneyFS|" + rid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearUserGoldFS(int rid)
   {
     String key = "SGgetUserGoldFS|" + rid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int getUserSpace(String sid)
   {
     if (User.getMaxWeight(sid) - User.getWeight(sid) < 0) {
       return 0;
     }
     return User.getMaxWeight(sid) - User.getWeight(sid);
   }
 
   public static String getUserName(int rid)
   {
     return RoleLogic.getRoleName(rid);
   }
 
   public static UserRole getUserRoleBuf(int rid)
   {
     UserRole role = null;
 
     String key = "SGgetUserRoleBuf|" + rid;
     if ((role = (UserRole)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       role = User.loadUserRole(rid);
       FluctuantCache.getInstance().putCacheObject(key, role);
     }
 
     return role;
   }
 
   public static int getD11BackGoldNum(int roleid, String start, String end)
   {
     return GoodsDAO.getD11BackGoldNum(roleid, start, end);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.TempLogic
 * JD-Core Version:    0.6.2
 */