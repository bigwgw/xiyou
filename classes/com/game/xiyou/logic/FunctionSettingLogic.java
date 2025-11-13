 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FunctionNpcInfoSetting;
 import com.game.xiyou.bean.FunctionSetting;
 import com.game.xiyou.bean.FunctionState;
 import com.game.xiyou.db.FunctionSettingDAO;
 import com.game.xiyou.db.ShenQuanDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import java.util.ArrayList;
 import java.util.List;
 
 public class FunctionSettingLogic
 {
   private static String function_switch = "";
   private static String npc_switch = "";
 
   public static void intiSetting()
   {
     SanGuoUtil.client_ver = getSetting(0);
 
     HouseLogic.Has_Barrack_XL_BJ = isOpen(2);
 
     Goods_Logic.Has_scBoy = isOpen(3);
 
     PubLogic.open_lvl = getSetting(4);
 
     HouseLogic.Has_Barrack_XL_ZM_BJ = isOpen(5);
 
     PubLogic.yqfj_BJ = isOpen(6);
 
     ChatLogic.Chat_Timeout = getSetting(7);
 
     ChatLogic.Chat_NeedLvl = getSetting(110);
 
     ChatLogic.Chat_lvl_limit = getSetting(111);
 
     SanGuoUtil.CAN_ZZ_ROLE = isOpen(112);
     int tmp_l = getSetting(11);
     if (tmp_l >= 30)
     {
       SanGuoUtil.ROLE_LVL_LIMIT = getSetting(11);
     }
 
     int tmp_l2 = getSetting(9);
     if (tmp_l2 >= 30)
     {
       SanGuoUtil.ROLE_SET_LVL_LIMIT = getSetting(9);
     }
 
     SanGuoUtil.hasZhuan = isOpen(10);
     int online_count = getSetting(12);
 
     if (online_count > 200)
     {
       SanGuoUtil.SUB_AREA_ONLINE_LIMIT = online_count;
     }
 
     SanGuoUtil.has_suipian = isOpen(61);
 
     SanGuoUtil.has_NEWPLAYER_HELP = isOpen(13);
 
     SanGuoUtil.has_NEWPLAYER_ATTENTION = isOpen(14);
 
     SanGuoUtil.has_SEND_FEED = isOpen(15);
 
     SanGuoUtil.has_horse_train_half_price = isOpen(16);
 
     SanGuoUtil.has_gsds = isOpen(25);
 
     SanGuoUtil.VIP_LVL_LIMIT = getSetting(17);
 
     SanGuoUtil.JINQUAN = isOpen(56);
 
     SanGuoUtil.bingingPhone = isOpen(57);
 
     SanGuoUtil.has_horse = isOpen(18);
 
     SanGuoUtil.has_MAF_Single = isOpen(19);
 
     SanGuoUtil.has_MAF_Religion = isOpen(20);
 
     SanGuoUtil.religion_invite = isOpen(60);
 
     SanGuoUtil.MONEY_CHECK = isOpen(106);
 
     SanGuoUtil.MONEY_CONTROL = isOpen(107);
 
     com.game.xiyou.fight.ShenQuanManager.shenquankg = isShenQuanOpen();
 
     SanGuoUtil.NEW_PLAYER_GIFTBAG = isOpen(43);
 
     SanGuoUtil.TRANSFORM_TQ = isOpen(109);
 
     SanGuoUtil.ydmm_huafei = isOpen(113);
 
     SanGuoUtil.has_yj = isOpen(114);
 
     SanGuoUtil.WBZS = isOpen(116);
 
     SanGuoUtil.NEW_AREA_CZ_PRIZE = isOpen(117);
 
     SanGuoUtil.has_bank_999 = isOpen(118);
 
     SanGuoUtil.has_UPGAME = isOpen(119);
   }
 
   public static boolean isShenQuanOpen()
   {
     boolean flag = false;
     String key = "getShenQuanState";
     Integer a = null;
     if ((a = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       a = Integer.valueOf(ShenQuanDAO.isShenQuanOpen());
       FluctuantCache.getInstance().putCacheObject(key, a);
     }
     if (a.intValue() == 1) {
       flag = true;
     }
     return flag;
   }
 
   public static ArrayList<FunctionSetting> getSettingList() {
     String key = "getSettingList";
     ArrayList list = null;
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = FunctionSettingDAO.getFunctionSettingList();
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static FunctionSetting getSettingFromList(int id)
   {
     ArrayList list = getSettingList();
     FunctionSetting bean = null;
     if ((list != null) && (list.size() > 0)) {
       for (FunctionSetting f_bean : list) {
         if (f_bean.getId() == id) {
           return f_bean;
         }
       }
 
     }
 
     return bean;
   }
 
   public static int getSetting(int id)
   {
     String key = "getFunctionState|" + id;
     FunctionSetting bean = new FunctionSetting();
     if ((bean = (FunctionSetting)PermanentCache.getInstance().getCacheObject(key)) == null)
     {
       bean = getSettingFromList(id);
       PermanentCache.getInstance().getCacheObject(key);
     }
     if (bean == null)
     {
       return 0;
     }
 
     return bean.getState();
   }
 
   public static boolean isOpen(int id)
   {
     boolean flag = false;
 
     if (getSetting(id) == 1)
     {
       flag = true;
     }
     return flag;
   }
 
   public static void addFunctionSetting(int id, String name)
   {
     FunctionSettingDAO.insertFunctionDAO(id, name);
   }
 
   public static void changeFunctionState(int state, int id)
   {
     FunctionSettingDAO.updateFunctionStateDAO(state, id);
     String key = "getFunctionState|" + id;
     PermanentCache.getInstance().terminateCacheObject(key);
   }
 
   public static boolean getHDStateFromMaster(int id)
   {
     Boolean bool = null;
     String key = "getHDStateFromMaster|" + id;
     if ((SanGuoUtil.HOUR == 0) && (SanGuoUtil.MINUTE < 1)) {
       FluctuantCache.getInstance().terminateCacheObject(key);
     }
     if ((bool = (Boolean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       synchronized (function_switch) {
         if ((bool = (Boolean)FluctuantCache.getInstance().getCacheObject(key)) != null) {
           return bool.booleanValue();
         }
         bool = Boolean.valueOf(FunctionSettingDAO.getHDStateFromMaster(id));
         FluctuantCache.getInstance().putCacheObject(key, bool);
       }
     }
     return bool.booleanValue();
   }
 
   public static void clearHDStateFromMaster(int id)
   {
     String key = "getHDStateFromMaster|" + id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static FunctionState getHDSwitchInfo(int id)
   {
     String key = "getHDSwitchInfo|" + id;
     FunctionState bean = null;
     if ((bean = (FunctionState)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       bean = FunctionSettingDAO.getHDSwitchInfo(id);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static FunctionNpcInfoSetting getHDNpcInfoFromMaster(int npcid)
   {
     String key = "getHDNpcInfoFromMaster|" + npcid;
     if (SanGuoUtil.MINUTE < 1) {
       FluctuantCache.getInstance().terminateCacheObject(key);
     }
     FunctionNpcInfoSetting bean = null;
     if ((bean = (FunctionNpcInfoSetting)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       synchronized (npc_switch) {
         if ((bean = (FunctionNpcInfoSetting)FluctuantCache.getInstance().getCacheObject(key)) != null) {
           return bean;
         }
         bean = FunctionSettingDAO.getHDNpcInfoFromMaster(npcid);
         FluctuantCache.getInstance().putCacheObject(key, bean);
       }
     }
     return bean;
   }
 
   public static List<Integer> getFunctionTestUserList(int act_id)
   {
     String key = "getFunctionTestUserList|" + act_id;
     List list = null;
     if ((list = (List)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = FunctionSettingDAO.getFunctionTestUserList(act_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static boolean isFunctionTestUser(int act_id, int roleid) {
     List list = getFunctionTestUserList(act_id);
     boolean bool = false;
     for (Integer integer : list) {
       if (roleid == integer.intValue()) {
         bool = true;
         break;
       }
     }
     return bool;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.FunctionSettingLogic
 * JD-Core Version:    0.6.2
 */