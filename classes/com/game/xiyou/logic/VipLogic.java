 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.VIPUserPrizeState;
 import com.game.xiyou.bean.VipRoleGetCortege;
 import com.game.xiyou.bean.VipRoleGetPrize;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.db.VipDAO;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import java.util.ArrayList;
 
 public class VipLogic
 {
   public static VipRoleInfo getUserVipInfo(int roleid)
   {
     VipRoleInfo vip = null;
     int viplvl = 0;
     if (getUserVIPLevel(roleid) != null) {
       viplvl = getUserVIPLevel(roleid).getLevel();
     }
     if ((viplvl == 0) && (getUserVIPGold(roleid).intValue() == 0)) {
       return null;
     }
     vip = new VipRoleInfo();
     vip.setLevel(viplvl);
 
     if (getUserVIPGold(roleid).intValue() != 0) {
       if (vip == null) {
         vip = new VipRoleInfo();
       }
       vip.setGold(getUserVIPGold(roleid).intValue());
     }
     if (getUserHpBag(roleid) != null) {
       VipRoleInfo hpbag = getUserHpBag(roleid);
       vip.setCreate_addhp_date(hpbag.getCreate_addhp_date());
       vip.setAddhp_day(hpbag.getAddhp_day());
     }
 
     return vip;
   }
 
   public static void upOrCreateVipRoleInfo(int roleid, int gold)
   {
     gold /= 100;
     if (gold > 0) {
       VipDAO.updateVipRoleAddGold(roleid, gold);
     }
     VipRoleInfo vip = getUserVipInfo(roleid);
     int viplvl = 0;
     if (vip != null) {
       viplvl = vip.getLevel();
     }
     int vipgold = getUserVIPGold(roleid).intValue();
     int newlvl = getUserPayGoldtoVIPLvl(vipgold);
     boolean success = false;
     if (newlvl > SanGuoUtil.VIP_LVL_LIMIT) {
       newlvl = SanGuoUtil.VIP_LVL_LIMIT;
     }
     if ((newlvl > viplvl) && (newlvl > 0))
     {
       success = VipDAO.addVipLevelLog(roleid, viplvl, newlvl);
     }
 
     if ((!success) && (newlvl == 0) && (viplvl == 0) && (gold > 0)) {
       VipDAO.addVipLevelLog(roleid, viplvl, newlvl);
       success = true;
     }
     if (success)
     {
       int prizelvl = 0;
       if (newlvl > viplvl)
         for (int i = 0; i < newlvl - viplvl + 1; i++) {
           prizelvl = viplvl + i;
           sendUserVIPGoods(prizelvl, roleid);
         }
       else if ((newlvl == 0) && (viplvl == 0) && (gold > 0)) {
         sendUserVIPGoods(0, roleid);
       }
       AccomplishmentLogic.updateAccomplishment(roleid, 6, 0, 0);
     }
   }
 
   public static void checkNeedkUpOrCreateVipRole(int roleid)
   {
     VipRoleInfo vip = getUserVipInfo(roleid);
     int viplvl = 0;
     int vipgold = getUserVIPGold(roleid).intValue();
     if (vipgold == 0) {
       return;
     }
     if (vip != null) {
       viplvl = vip.getLevel();
     } else {
       FluctuantCache.getInstance().terminateCacheObject("getUserVIPLevel|" + roleid);
       vip = getUserVipInfo(roleid);
       if (vip != null)
         viplvl = vip.getLevel();
       else {
         viplvl = 0;
       }
     }
     int newlvl = getUserPayGoldtoVIPLvl(vipgold);
     boolean success = false;
     if (newlvl > SanGuoUtil.VIP_LVL_LIMIT) {
       newlvl = SanGuoUtil.VIP_LVL_LIMIT;
     }
     if (newlvl == 0)
     {
       VIPUserPrizeState prize = getUserVIPPrizeState(roleid);
       if (((newlvl != viplvl) || (vipgold != 0)) && ((vipgold <= 0) || (prize == null) || (prize.getLvl0() != 1)) && (
         (prize == null) || (prize.getRoleid() == roleid)));
     }
     else if (viplvl >= newlvl) {
       return;
     }
 
     if ((newlvl > viplvl) && (newlvl > 0))
     {
       success = VipDAO.addVipLevelLog(roleid, viplvl, newlvl);
     }
 
     if ((!success) && (newlvl == 0) && (viplvl == 0) && (vipgold > 0)) {
       VipDAO.addVipLevelLog(roleid, viplvl, newlvl);
       success = true;
     }
     if (success)
     {
       int prizelvl = 0;
       if (newlvl > viplvl)
         for (int i = 0; i < newlvl - viplvl + 1; i++) {
           prizelvl = viplvl + i;
 
           sendUserVIPGoods(prizelvl, roleid);
         }
       else if ((newlvl == 0) && (viplvl == 0) && (vipgold > 0))
         sendUserVIPGoods(0, roleid);
     }
   }
 
   public static int getUserPayGoldtoVIPLvl(int gold)
   {
     int viplvl = 0;
     if ((gold >= 1) && (gold < 50))
       viplvl = 0;
     else if ((gold >= 50) && (gold < 100))
       viplvl = 1;
     else if ((gold >= 100) && (gold < 200))
       viplvl = 2;
     else if ((gold >= 200) && (gold < 500))
       viplvl = 3;
     else if ((gold >= 500) && (gold < 1000))
       viplvl = 4;
     else if ((gold >= 1000) && (gold < 2000))
       viplvl = 5;
     else if ((gold >= 2000) && (gold < 4000))
       viplvl = 6;
     else if ((gold >= 4000) && (gold < 10000))
       viplvl = 7;
     else if (gold >= 10000) {
       viplvl = 8;
     }
     return viplvl;
   }
 
   public static int getUserAddHPBagDay(int gold) {
     int day = 3;
     if (gold > 1)
       day = 3;
     else if (gold > 50)
       day = 3;
     else if (gold > 100)
       day = 3;
     else if (gold > 200)
       day = 3;
     else if (gold > 500)
       day = 3;
     else if (gold > 1000) {
       day = 15;
     }
     return day;
   }
 
   public static String sendUserVIPGoods(int lvl, int roleid)
   {
     String str = "";
     VIPUserPrizeState prize = getUserVIPPrizeState(roleid);
 
     if ((lvl == 0) && ((prize == null) || ((prize != null) && (prize.getLvl0() != 1)))) {
       boolean suc = VipDAO.insertOrUpdateUserVipPrize(roleid, lvl);
       if (suc)
       {
         VipDAO.addVipRoleAddHpBag(roleid, 3);
         int[][] addgoods = { { 412, 10 } };
         VipDAO.insertVipUplvlprize(roleid, lvl, addgoods);
         ChatLogic.addSystemMessage(roleid, "恭喜您成为vip用户，相应奖励可到VIP说明页面领取，功能已自动生效");
         Session.getSession(roleid).setAttribute("updateviplvl", Integer.valueOf(1));
       }
     }
     if ((lvl == 1) && (prize != null) && (prize.getLvl1() != 1)) {
       boolean suc = VipDAO.insertOrUpdateUserVipPrize(roleid, lvl);
       if (suc)
       {
         VipRoleInfo hpbag = getUserHpBag(roleid);
         if (hpbag.getAddHptime() == 0)
           VipDAO.updateVipRoleAddHpBagInfo(roleid, 3);
         else {
           VipDAO.addVipRoleAddHpBag(roleid, 3);
         }
         int[][] addgoods = { { 412, 30 }, { 416, 3 } };
         VipDAO.insertVipUplvlprize(roleid, lvl, addgoods);
         ChatLogic.addSystemMessage(roleid, "恭喜您！成功升级到vip1，相应奖励可到VIP说明页面领取，功能已自动生效");
         Session.getSession(roleid).setAttribute("updateviplvl", Integer.valueOf(1));
       }
     }
     if ((lvl == 2) && (prize != null) && (prize.getLvl2() != 1)) {
       boolean suc = VipDAO.insertOrUpdateUserVipPrize(roleid, lvl);
       if (suc)
       {
         VipRoleInfo hpbag = getUserHpBag(roleid);
         if (hpbag.getAddHptime() == 0)
           VipDAO.updateVipRoleAddHpBagInfo(roleid, 3);
         else {
           VipDAO.addVipRoleAddHpBag(roleid, 3);
         }
         int[][] addgoods = { { 413, 50 }, { 416, 3 } };
         VipDAO.insertVipUplvlprize(roleid, lvl, addgoods);
         VipDAO.updateOrInsertVipRoleGetCortege(roleid, 0, 4, 0, FunctionSettingLogic.getSetting(4), lvl, true);
 
         ChatLogic.addSystemMessage(roleid, "恭喜您！成功升级到vip2，相应奖励可到VIP说明页面领取，功能已自动生效");
         Session.getSession(roleid).setAttribute("updateviplvl", Integer.valueOf(1));
       }
     }
     if ((lvl == 3) && (prize != null) && (prize.getLvl3() != 1)) {
       boolean suc = VipDAO.insertOrUpdateUserVipPrize(roleid, lvl);
       if (suc)
       {
         VipRoleInfo hpbag = getUserHpBag(roleid);
         if (hpbag.getAddHptime() == 0)
           VipDAO.updateVipRoleAddHpBagInfo(roleid, 3);
         else {
           VipDAO.addVipRoleAddHpBag(roleid, 3);
         }
 
         int[][] addgoods = { { 414, 100 }, { 418, 20 } };
         VipDAO.insertVipUplvlprize(roleid, lvl, addgoods);
 
         VipDAO.updateOrInsertVipRoleGetCortege(roleid, 0, 4, 0, FunctionSettingLogic.getSetting(4), lvl, true);
 
         ChatLogic.addSystemMessage(roleid, "恭喜您！成功升级到vip3，相应奖励可到VIP说明页面领取，功能已自动生效");
         Session.getSession(roleid).setAttribute("updateviplvl", Integer.valueOf(1));
       }
     }
     if ((lvl == 4) && (prize != null) && (prize.getLvl4() != 1)) {
       boolean suc = VipDAO.insertOrUpdateUserVipPrize(roleid, lvl);
       if (suc)
       {
         VipRoleInfo hpbag = getUserHpBag(roleid);
         if (hpbag.getAddHptime() == 0)
           VipDAO.updateVipRoleAddHpBagInfo(roleid, 3);
         else {
           VipDAO.addVipRoleAddHpBag(roleid, 3);
         }
 
         int[][] addgoods = { { 414, 100 }, { 418, 20 }, { 387, 1 } };
         VipDAO.insertVipUplvlprize(roleid, lvl, addgoods);
 
         VipDAO.updateOrInsertVipRoleGetCortege(roleid, 0, 3, 0, 1, lvl, true);
 
         ChatLogic.addSystemMessage(roleid, "恭喜您！成功升级到vip4，相应奖励可到VIP说明页面领取，功能已自动生效");
         Session.getSession(roleid).setAttribute("updateviplvl", Integer.valueOf(1));
       }
     }
     if ((lvl == 5) && (prize != null) && (prize.getLvl5() != 1)) {
       boolean suc = VipDAO.insertOrUpdateUserVipPrize(roleid, lvl);
       if (suc)
       {
         VipRoleInfo hpbag = getUserHpBag(roleid);
         if (hpbag.getAddHptime() == 0)
           VipDAO.updateVipRoleAddHpBagInfo(roleid, 15);
         else {
           VipDAO.addVipRoleAddHpBag(roleid, 15);
         }
 
         int[][] addgoods = { { 415, 100 }, { 418, 20 }, { 257, 1 }, { 420, 1 } };
         VipDAO.insertVipUplvlprize(roleid, lvl, addgoods);
         VipDAO.updateOrInsertVipRoleGetCortege(roleid, 0, 3, 1, 2, lvl, true);
 
         ChatLogic.addSystemMessage(roleid, "恭喜您！成功升级到vip5，相应奖励可到VIP说明页面领取，功能已自动生效");
         Session.getSession(roleid).setAttribute("updateviplvl", Integer.valueOf(1));
       }
     }
     if ((lvl == 6) && (prize != null) && (prize.getLvl6() != 1)) {
       boolean suc = VipDAO.insertOrUpdateUserVipPrize(roleid, lvl);
       if (suc)
       {
         VipRoleInfo hpbag = getUserHpBag(roleid);
         if (hpbag.getAddHptime() == 0)
           VipDAO.updateVipRoleAddHpBagInfo(roleid, 15);
         else {
           VipDAO.addVipRoleAddHpBag(roleid, 15);
         }
         int[][] addgoods = { { 415, 100 }, { 418, 20 }, { 257, 1 } };
         VipDAO.insertVipUplvlprize(roleid, lvl, addgoods);
         ArmingLogic.create_Rnd_stone_for_user(roleid, 10, 15);
         VipDAO.updateOrInsertVipRoleGetCortege(roleid, 0, 3, 1, 3, lvl, true);
 
         ChatLogic.addSystemMessage(roleid, "恭喜您！成功升级到vip6，相应奖励可到VIP说明页面领取，功能已自动生效");
         Session.getSession(roleid).setAttribute("updateviplvl", Integer.valueOf(1));
       }
     }
 
     if ((lvl == 7) && (prize != null) && (prize.getLvl7() != 1)) {
       boolean suc = VipDAO.insertOrUpdateUserVipPrize(roleid, lvl);
       if (suc)
       {
         VipRoleInfo hpbag = getUserHpBag(roleid);
         if (hpbag.getAddHptime() == 0)
           VipDAO.updateVipRoleAddHpBagInfo(roleid, 15);
         else {
           VipDAO.addVipRoleAddHpBag(roleid, 15);
         }
         int[][] addgoods = { { 415, 100 }, { 418, 50 }, { 257, 1 }, { 459, 1 } };
         VipDAO.insertVipUplvlprize(roleid, lvl, addgoods);
         ArmingLogic.create_Rnd_stone_for_user(roleid, 10, 15);
         VipDAO.updateOrInsertVipRoleGetCortege(roleid, 0, 3, 1, 4, lvl, true);
 
         ChatLogic.addSystemMessage(roleid, "恭喜您！成功升级到vip7，相应奖励可到VIP说明页面领取，功能已自动生效");
         Session.getSession(roleid).setAttribute("updateviplvl", Integer.valueOf(1));
       }
     }
 
     if ((lvl == 8) && (prize != null) && (prize.getLvl8() != 1)) {
       boolean suc = VipDAO.insertOrUpdateUserVipPrize(roleid, lvl);
       if (suc)
       {
         VipRoleInfo hpbag = getUserHpBag(roleid);
         if (hpbag.getAddHptime() == 0)
           VipDAO.updateVipRoleAddHpBagInfo(roleid, 15);
         else {
           VipDAO.addVipRoleAddHpBag(roleid, 15);
         }
         int[][] addgoods = { { 415, 100 }, { 418, 50 }, { 257, 1 }, { 459, 1 }, { 460, 1 } };
         VipDAO.insertVipUplvlprize(roleid, lvl, addgoods);
         ArmingLogic.create_Rnd_stone_for_user(roleid, 10, 15);
         VipDAO.updateOrInsertVipRoleGetCortege(roleid, 0, 3, 1, 5, lvl, true);
 
         ChatLogic.addSystemMessage(roleid, "恭喜您！成功升级到vip8，相应奖励可到VIP说明页面领取，功能已自动生效");
         Session.getSession(roleid).setAttribute("updateviplvl", Integer.valueOf(1));
       }
 
     }
 
     return "";
   }
 
   public static VipRoleInfo getUserVIPLevel(int user_id)
   {
     VipRoleInfo vip = null;
     String key = "getUserVIPLevel|" + user_id;
     if ((vip = (VipRoleInfo)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       vip = VipDAO.getUserVIPLevel(user_id);
       FluctuantCache.getInstance().putCacheObject(key, vip);
     }
     return vip;
   }
 
   public static Integer getUserVIPGold(int user_id)
   {
     int lvl = 0;
     lvl = VipDAO.getUserVIPGold(user_id);
     return Integer.valueOf(lvl);
   }
 
   public static VIPUserPrizeState getUserVIPPrizeState(int user_id)
   {
     VIPUserPrizeState prize = null;
     String key = "getUserVIPPrizeState|" + user_id;
     if ((prize = (VIPUserPrizeState)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       prize = VipDAO.getUserVIPPrizeState(user_id);
       FluctuantCache.getInstance().putCacheObject(key, prize);
     }
     return prize;
   }
 
   public static VipRoleGetCortege getUserVIPGetCortege(int user_id) {
     VipRoleGetCortege bean = null;
     String key = "getUserVIPGetCortege|" + user_id;
     if ((bean = (VipRoleGetCortege)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = VipDAO.getUserVIPGetCortege(user_id);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static VipRoleGetCortege getUserVIPGetCortege(int user_id, int viplvl) {
     VipRoleGetCortege bean = null;
     String key = "getUserVIPGetCortege|" + user_id + "|" + viplvl;
     if ((bean = (VipRoleGetCortege)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = VipDAO.getUserVIPGetCortege(user_id, viplvl);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static VipRoleGetCortege getUserVIPGetCortege(int user_id, int choose, int openlvl) {
     VipRoleGetCortege bean = null;
     String key = "getUserVIPGetCortege|" + user_id + "|" + choose + "|" + openlvl;
     if ((bean = (VipRoleGetCortege)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = VipDAO.getUserVIPGetCortege(user_id, choose, openlvl);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static ArrayList<Integer> getAllPayGoldVIPUser() {
     ArrayList list = null;
     String key = "getAllPayGoldVIPUser|1";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = VipDAO.getAllPayGoldVIPUser();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static VipRoleInfo getUserHpBag(int roleid) {
     VipRoleInfo hpbag = null;
     String key = "getUserHpBag|" + roleid;
     if ((hpbag = (VipRoleInfo)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       hpbag = VipDAO.getUserHpBag(roleid);
       FluctuantCache.getInstance().putCacheObject(key, hpbag);
     }
     return hpbag;
   }
 
   public static int[] getVipCount() {
     int[] cc = (int[])null;
     String key = "getVipCount|";
     if ((cc = (int[])PermanentCache.getInstance().getCacheObject(key)) == null) {
       cc = VipDAO.getVipCount();
       PermanentCache.getInstance().putCacheObject(key, cc);
     }
     return cc;
   }
 
   public static VipRoleGetPrize getUserCanGetVipPrize(int roleid, int viplvl) {
     VipRoleGetPrize prize = null;
     String key = "getUserCanGetVipPrize|" + roleid + "|" + viplvl;
     if ((prize = (VipRoleGetPrize)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       prize = VipDAO.getUserCanGetVipPrize(roleid, viplvl);
       FluctuantCache.getInstance().putCacheObject(key, prize);
     }
     return prize;
   }
 
   public static int getRoleVipLvlByRoleid(int roleid)
   {
     VipRoleInfo vip = null;
     Session sess = Session.getSession(roleid);
     if (sess != null) {
       Integer vip_lvl = (Integer)sess.getAttribute("sg_vip_role_info");
       if ((vip_lvl == null) || (vip_lvl.intValue() == -2) || (vip_lvl.intValue() == -3)) {
         vip = VipDAO.getUserVIPLevel(sess.getRoleid());
         if (vip != null) {
           vip_lvl = Integer.valueOf(vip.getLevel());
           if (vip_lvl.intValue() > SanGuoUtil.VIP_LVL_LIMIT)
             vip_lvl = Integer.valueOf(SanGuoUtil.VIP_LVL_LIMIT);
         }
         else {
           vip_lvl = Integer.valueOf(-1);
         }
         sess.removeAttribute("sg_vip_role_info");
         sess.setAttribute("sg_vip_role_info", vip_lvl);
       }
       return vip_lvl.intValue();
     }
     int viplvl = 0;
     vip = getUserVIPLevel(roleid);
     if (vip != null) {
       if (viplvl > SanGuoUtil.VIP_LVL_LIMIT)
         viplvl = SanGuoUtil.VIP_LVL_LIMIT;
     }
     else {
       viplvl = -1;
     }
     return viplvl;
   }
 
   public static int getForgingMaxStoneLvl(int vip_lvl)
   {
     int lvl = 6;
     switch (vip_lvl) {
     case 6:
       lvl = 7;
       break;
     case 7:
       lvl = 8;
       break;
     case 8:
       lvl = 9;
       break;
     }
 
     return lvl;
   }
 
   public static int getUserCanGetVipRename(int roleid)
   {
     int re = 0;
     String key = "getUserCanGetVipRename|" + roleid;
     if (FluctuantCache.getInstance().getCacheObject(key) == null) {
       re = VipDAO.getUserCanGetVipRename(roleid);
       FluctuantCache.getInstance().putCacheObject(key, Integer.valueOf(re));
     } else {
       re = ((Integer)FluctuantCache.getInstance().getCacheObject(key)).intValue();
     }
     return re;
   }
 
   public static int insertUserGetVipRename(int roleid)
   {
     String key = "getUserCanGetVipRename|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
     return VipDAO.insertUserGetVipRename(roleid);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.VipLogic
 * JD-Core Version:    0.6.2
 */