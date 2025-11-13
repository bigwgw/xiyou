 package com.game.xiyou.logic;
 
 import com.game.xiyou.HDUtil;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ActTimeBean;
 import com.game.xiyou.bean.BindPhoneRole;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.HDNpcBean;
 import com.game.xiyou.bean.HDNpcInfoBean;
 import com.game.xiyou.bean.HDPhoneBean;
 import com.game.xiyou.bean.HDPhoneFlow;
 import com.game.xiyou.bean.HDPlayerBless;
 import com.game.xiyou.bean.HDPrizeBean;
 import com.game.xiyou.bean.HDRewardBean;
 import com.game.xiyou.bean.HDSwitchBean;
 import com.game.xiyou.bean.HD_User_Bean;
 import com.game.xiyou.bean.HD_User_Log;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.PayBackGoldBean;
 import com.game.xiyou.bean.PhoneValidation;
 import com.game.xiyou.bean.SF_TD_RelationBean;
 import com.game.xiyou.bean.TPMainBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.HDDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.hd.HD;
 import com.game.xiyou.hd.HD.CJSendPhone;
 import com.game.xiyou.hd.HD.CJSendPhoneFlow;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.manager.TaskThread;
 import com.game.xiyou.mtk.bean.GuaGuaKa_Info;
 import com.game.xiyou.mtk.bean.YDCard_Info;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.pay.PayDAO;
 import com.game.xiyou.sky_module.RequestActivity;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import com.sjgo5.forum.Util;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class HDLogic
 {
   private static Hashtable<Integer, Long> activityNPCFight = new Hashtable();
 
   public static long FREE_KBCARD_CHECK_TIME = 0L;
   public static int FREE_KBCARD_CHECK_COUNT = 0;
   private static final int RECHARGE_REWARDS_SUM = 10000;
   public static final int CJ_TYPE = 394;
   public static long FREE_MPCARD_CHECK_TIME = 0L;
   public static int FREE_MPCARD_CHECK_COUNT = 0;
   public static final int CJ_MP_CARD = 395;
   public static long FREE_SEND_GOLD_TIME = 0L;
   public static int FREE_SEND_GOLD_COUNT = 0;
   public static Object lock = new Object();
 
   public static long FREE_JINQUAN_CHECK_TIME = 0L;
   public static int FREE_JINQUAN_CHECK_COUNT = 0;
 
   private static String npc_list_switch = "";
 
   private static String npc_switch = "";
 
   public static long FREE_PHONE_CHECK_TIME = 0L;
   public static int APPLY_PHONE_PLAYER_NUM = 0;
 
   public static Object object = new Object();
 
   public static int getAll_KB_Card_Count()
   {
     if (System.currentTimeMillis() - FREE_KBCARD_CHECK_TIME > 10000L)
     {
       int lastCount = HDDAO.getAll_KB_Card_Count();
       if (lastCount == -1) {
         return -1;
       }
       FREE_KBCARD_CHECK_TIME = System.currentTimeMillis();
       if (lastCount >= 3000) {
         return 0;
       }
       FREE_KBCARD_CHECK_COUNT = lastCount * 3 + lastCount / 3;
     }
     return 10000 - FREE_KBCARD_CHECK_COUNT;
   }
 
   public static int getAll_MP_Card_Count() {
     if (System.currentTimeMillis() - FREE_MPCARD_CHECK_TIME > 10000L)
     {
       int lastCount = HDDAO.getAll_MP_Card_Count();
 
       FREE_MPCARD_CHECK_TIME = System.currentTimeMillis();
       if (lastCount > 1600)
         FREE_MPCARD_CHECK_COUNT = lastCount * 2 - 1600;
       else {
         FREE_MPCARD_CHECK_COUNT = lastCount;
       }
     }
     return FREE_MPCARD_CHECK_COUNT;
   }
 
   public static YDCard_Info getMP_Card_info(long skyid, int roleid)
   {
     YDCard_Info bean = null;
 
     String key = "MTK_getMP_Card_info|" + skyid + "|" + roleid;
     if ((bean = (YDCard_Info)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       bean = HDDAO.getMP_Card_info(skyid, roleid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static int do_GetFree_MP_Card(long skyid, int roleid, String name)
   {
     int rtn = -9;
 
     int r = HDDAO.do_GetFree_MP_Card(skyid, roleid, name);
     if (r == 1)
     {
       rtn = r;
       String key = "MTK_getMP5_Card_info|" + skyid + "|" + roleid;
       FluctuantCache.getInstance().terminateCacheObject(key);
 
       key = "MTK_getFree_MP5_Card|" + skyid;
 
       PermanentCache.getInstance().putCacheObject(key, new Boolean(true));
 
       ChatLogic.addPrivateChat(1000, "系统", roleid, "", "恭喜您成功打开了冲级奖励5元冒泡卡,请尽快使用.");
     }
 
     return rtn;
   }
 
   public static int getAll_JinQuan_Card_Count()
   {
     if (System.currentTimeMillis() - FREE_JINQUAN_CHECK_TIME > 10000L)
     {
       int lastCount = HDDAO.getAll_JINQUAN_Card_Count();
 
       FREE_JINQUAN_CHECK_TIME = System.currentTimeMillis();
       FREE_JINQUAN_CHECK_COUNT = lastCount;
     }
     return FREE_JINQUAN_CHECK_COUNT;
   }
 
   public static YDCard_Info getJinQuan_Card_info(long skyid, int roleid)
   {
     YDCard_Info bean = null;
 
     String key = "getJinQuan_Card_info|" + skyid + "|" + roleid;
     if ((bean = (YDCard_Info)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       bean = HDDAO.getJinQuan_Card_info(skyid, roleid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static int do_GetFree_JinQuan_Card(long skyid, int roleid, String name)
   {
     int rtn = -9;
     int r = HDDAO.do_GetFree_JinQuan_Card(skyid, roleid, name);
     if (r == 1)
     {
       rtn = r;
       String key = "getJinQuan_Card_info|" + skyid + "|" + roleid;
       FluctuantCache.getInstance().terminateCacheObject(key);
       ChatLogic.addPrivateChat(1000, "系统", roleid, "", "恭喜您成功打开了冲级奖励10元汉风券,请尽快使用.");
     }
 
     return rtn;
   }
 
   public static int getJinQuan_card_pay_state(int roleid, String cardnum)
   {
     return HDDAO.getMP_card_pay_state(roleid, cardnum);
   }
 
   public static boolean isJoinCJActivity(int roleid)
   {
     Boolean bool = null;
     String key = "isJoinCJActivity|" + roleid;
     if ((bool = (Boolean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bool = HDDAO.isJoinCJActivity(roleid);
       FluctuantCache.getInstance().putCacheObject(key, bool);
     }
     return bool.booleanValue();
   }
 
   public static int standarExp_50(int roleid)
   {
     Session ses = Session.getSession(roleid);
     int standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 50;
 
     User.increateRoleExp(ses.getRoleid(), standarExp);
     User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
 
     User.reloadUserRole(ses.getRoleid());
     User.playerUpgradeOffline(ses.getRoleid());
     User.reloadUserRole(ses.getRoleid());
     return standarExp;
   }
 
   public static int insertkey(int roleid, int type) {
     int key = Integer.parseInt(SanGuoUtil.getRandDigit(4));
     int r = HDDAO.is_key(key);
     if (r == 1)
       r = -1;
     else {
       r = HDDAO.insert_key(roleid, key, type);
     }
 
     return r;
   }
 
   public static int send_serial(int roleid) {
     MyGoodsBean mgb = null;
     mgb = Goods_Logic.getMyGoods(roleid, 338);
     int key1 = 0;
     key1 = HDDAO.getkey(roleid);
     if ((mgb == null) && 
       (key1 <= 0) && 
       (!PayDAO.exitPresentByRoleid(roleid, 337)))
     {
       PayDAO.insertPresentLogs(roleid, "", 337);
       Goods_Logic.userAddGoods(roleid, 338, 1, 90);
       String content = "恭喜您得到一个推广令,请到社区发放推广号让好友进入西游并加入本区,你将有可能得到金砖奖励!";
       ChatLogic.addSystemMessage(roleid, content);
     }
 
     return 1;
   }
 
   public static int insert_master_apprentice_relation(int shifuid, int tudiid)
   {
     if (User.loadUserRole(tudiid).getLvl() <= 10) {
       SF_TD_RelationBean bean = getRelation(shifuid, tudiid);
       if ((bean != null) && (bean.getState() == 0))
       {
         updateRelation(shifuid, tudiid, 1);
         clearRelationBuf(shifuid, tudiid);
       } else if (bean == null) {
         insertRelation(shifuid, tudiid, 1);
         clearRelationBuf(shifuid, tudiid);
       }
     }
     return 1;
   }
 
   public static int delete_master_apprentice_relation(int shifuid, int tudiid)
   {
     SF_TD_RelationBean bean = getRelation(shifuid, tudiid);
     if (bean != null) {
       updateRelation(shifuid, tudiid, 0);
       clearRelationBuf(shifuid, tudiid);
     }
 
     return 1;
   }
 
   public static SF_TD_RelationBean getRelation(int shifuid, int tudiid)
   {
     SF_TD_RelationBean bean = null;
     String key = "SGgetRelation|" + shifuid + "|" + tudiid;
     if ((bean = (SF_TD_RelationBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = HDDAO.getRelation(shifuid, tudiid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static int insertRelation(int shifuid, int tudiid, int state) {
     return HDDAO.insertRelation(shifuid, tudiid, state);
   }
 
   public static int updateRelation(int shifuid, int tudiid, int state) {
     return HDDAO.updateRelation(shifuid, tudiid, state);
   }
 
   public static void clearRelationBuf(int shifuid, int tudiid) {
     String key = "SGgetRelation|" + shifuid + "|" + tudiid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int updateRelationReward(int shifuid, int tudiid, int reward) {
     return HDDAO.updateRelationReward(shifuid, tudiid, reward);
   }
 
   public static int teacher_festival_reward(int shifuid, int tudiid)
   {
     SF_TD_RelationBean bean = HDDAO.getRelation(shifuid, tudiid);
     if ((User.loadUserRole(tudiid).getLvl() >= 30) && 
       (bean != null) && (bean.getReward() == 0)) {
       int rtn = updateRelationReward(shifuid, tudiid, 1);
       clearRelationBuf(shifuid, tudiid);
       if (rtn == 1) {
         TempLogic.userAddGold(shifuid, 1000, 61, 0, 0);
         ChatLogic.sendWordChat("恭喜" + User.loadUserRole(shifuid).getName() + "在教师节带新人活动中,获得额外的师徒奖励1000金砖!");
       }
       return 1;
     }
 
     return 0;
   }
 
   public static HD_User_Bean getHDUserInfoBySkyID(long skyid)
   {
     String key = "getHDUserInfoBySkyID|" + skyid;
     HD_User_Bean bean = null;
     if ((bean = (HD_User_Bean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       bean = HDDAO.getHDUserInfoBySkyID(skyid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static void cleargetHDUserInfoBySkyID(long skyId)
   {
     String key = "getHDUserInfoBySkyID|" + skyId;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static boolean exitHDPresentBySkyID(long skyId, int type)
   {
     return HDDAO.exitHDPresentBySkyID(skyId, type);
   }
 
   public static HD_User_Log getHDUserInfoBySkyIDAndType(long skyId, int type)
   {
     String key = "getHDUserInfoBySkyIDAndType|" + skyId + "|" + type;
     HD_User_Log bean = null;
     if ((bean = (HD_User_Log)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       bean = HDDAO.getHDUserInfoBySkyIDAndType(skyId, type);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static void cleargetHDUserInfoBySkyIDAndType(long skyId, int type)
   {
     String key = "getHDUserInfoBySkyIDAndType|" + skyId + "|" + type;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int insert_HD_Presert_logs(long skyId, int roleid, String name, int type)
   {
     cleargetHDUserInfoBySkyIDAndType(skyId, type);
     return HDDAO.insert_HD_Presert_logs(skyId, roleid, name, type);
   }
 
   public static boolean has_GetFree_MP_Card(long skyid)
   {
     return HDDAO.getFree_MP_Card(skyid).booleanValue();
   }
 
   public static int getMP_card_pay_state(int roleid, String cardnum)
   {
     return HDDAO.getMP_card_pay_state(roleid, cardnum);
   }
 
   public static void clearPlayerBlessing(int roleid)
   {
     String key = "";
     key = "getBlessMessage|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "getAllPlayerBlessingList";
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static boolean insert_player_blessing(int roleid, String name, String content)
   {
     clearPlayerBlessing(roleid);
     return HDDAO.insert_player_blessing(roleid, name, content);
   }
 
   public static void sendBlessMesToWorld()
   {
     HDDAO.sendBlessMesToWorld();
   }
 
   public static HDPlayerBless getBlessMessage(int roleid)
   {
     String key = "getBlessMessage|" + roleid;
     HDPlayerBless bean = null;
     if ((bean = (HDPlayerBless)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       bean = HDDAO.getBlessMessage(roleid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static ArrayList<HDPlayerBless> getAllPlayerBlessingList()
   {
     ArrayList list = null;
     String key = "getAllPlayerBlessingList";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = HDDAO.getAllPlayerBlessingList();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static long getPlayerBlessingTime(int roleid)
   {
     return HDDAO.getPlayerBlessingTime(roleid);
   }
 
   public static ArrayList<Integer> getHDAreaIdList(int id, int state)
   {
     String key = "getHDAreaIdList|" + id + "|" + state;
     ArrayList list = null;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = HDDAO.getHDAreaIdList(id, state);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<HDNpcInfoBean> getFunctionStateList(int siteid)
   {
     String key = "getFunctionStateList|" + siteid;
     ArrayList list = null;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       synchronized (npc_list_switch) {
         if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) != null) {
           return list;
         }
         list = HDDAO.getFunctionStateList(siteid);
         FluctuantCache.getInstance().putCacheObject(key, list);
       }
     }
     return list;
   }
 
   public static boolean isGetReward(int roleid, int type)
   {
     return getPlayerRewardLogs(roleid, type);
   }
 
   public static int updatePlayerConvertGold(int roleid, int surplus, int type, int month, int day, int id)
   {
     clearPlayerRewardLog(roleid, id);
     clearPlayerRewardLog(roleid, type, id);
     return HDDAO.updatePlayerConvertGold(roleid, surplus, type, month, day, id);
   }
 
   public static void clearPlayerRewardLog(int roleid, int type, int aid)
   {
     String key = "getPlayerReward|" + roleid + "|" + type + "|" + aid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int insertActivityBonus(int roleid, int gold, int type)
   {
     if (gold <= 0) {
       gold = 1;
     }
     int month = SanGuoUtil.MONTH + 1;
     int day = SanGuoUtil.DAY_OF_MONTH;
     clearPlayerRewardLog(roleid, type);
     return HDDAO.insertActivityBonus(roleid, gold, month, day, type);
   }
 
   public static int insertCortegeActivityBonus(int cid, int gold, int type)
   {
     if (gold <= 0) {
       gold = 1;
     }
     int month = SanGuoUtil.MONTH + 1;
     int day = SanGuoUtil.DAY_OF_MONTH;
     clearCortegeRewardLog(cid, type);
     return HDDAO.insertCortegeActivityBonus(cid, gold, month, day, type);
   }
 
   public static int getCortegeRewardLogsToday(int cid, int type)
   {
     Integer count = null;
     String key = "getCortegeRewardLogsToday|" + cid + "|" + type;
     if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       count = Integer.valueOf(HDDAO.getCortegeRewardLogsToday(cid, type));
       FluctuantCache.getInstance().putCacheObject(key, count);
     }
     return count.intValue();
   }
 
   public static void clearCortegeRewardLog(int cid, int type) {
     String key = "";
     key = "getCortegeRewardLogsToday|" + cid + "|" + type;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearPlayerRewardLog(int roleid, int type)
   {
     String key = "";
     key = "getRewardLogs|" + roleid + "|" + type;
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "getPlayerActivityRewardLogs|" + roleid + "|" + type;
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "getPlayerRewardLogsToday|" + roleid + "|" + type;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int getPlayerReward(int roleid, int type, int aid)
   {
     String key = "getPlayerReward|" + roleid + "|" + type + "|" + aid;
     Integer inte = null;
     if ((inte = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       inte = Integer.valueOf(HDDAO.getPlayerReward(roleid, type, aid));
       FluctuantCache.getInstance().putCacheObject(key, inte);
     }
     return inte.intValue();
   }
 
   public static int getPlayerActivityRewardLogs(int roleid, int type)
   {
     Integer count = null;
     String key = "getPlayerActivityRewardLogs|" + roleid + "|" + type;
     if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       count = Integer.valueOf(HDDAO.getPlayerRewardLogs(roleid, type));
       FluctuantCache.getInstance().putCacheObject(key, count);
     }
     return count.intValue();
   }
 
   public static boolean getPlayerRewardLogs(int roleid, int type)
   {
     int count = HDDAO.getPlayerRewardLogs(roleid, type);
     if ((count >= 1) || (count < 0)) {
       return true;
     }
     return false;
   }
 
   public static HDRewardBean getRewardLogs(int roleid, int type)
   {
     String key = "getRewardLogs|" + roleid + "|" + type;
     HDRewardBean bean = null;
     if ((bean = (HDRewardBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       bean = HDDAO.getRewardLogs(roleid, type);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static int getPlayerRewardLogsToday(int roleid, int type)
   {
     Integer count = null;
     String key = "getPlayerRewardLogsToday|" + roleid + "|" + type;
     if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       count = Integer.valueOf(HDDAO.getPlayerRewardLogsToday(roleid, type));
       FluctuantCache.getInstance().putCacheObject(key, count);
     }
     return count.intValue();
   }
 
   public static HDPrizeBean getHDPrize(int type, int act_id)
   {
     String key = "getHDPrize|" + type + "|" + act_id;
     HDPrizeBean bean = null;
     if ((bean = (HDPrizeBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       bean = HDDAO.getHDPrize(type, act_id);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static HDPrizeBean getHDPrizeByActID(int actid)
   {
     String key = "getHDPrizeByActID|" + actid;
     HDPrizeBean hp = null;
     if ((hp = (HDPrizeBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       hp = HDDAO.getHDPrizeByIDOrActID(actid, "select * from xiyou_hd_prize where act_id = ? and status = 1");
       FluctuantCache.getInstance().putCacheObject(key, hp);
     }
     return hp;
   }
 
   public static HDNpcInfoBean getHDNpcInfoByNpcSiteid(int npcid, int siteid)
   {
     String key = "getHDNpcInfoByNpcSiteid|" + npcid + "|" + siteid;
     HDNpcInfoBean bean = null;
     if ((bean = (HDNpcInfoBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       bean = HDDAO.getHDNpcInfoByNpcSiteid(npcid, siteid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static HDSwitchBean getHDSwitchByID(int id)
   {
     String key = "getHDSwitchByID|" + id;
     HDSwitchBean bean = null;
     if ((bean = (HDSwitchBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       bean = HDDAO.getHDSwitchByID(id);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static HDNpcBean getHDNpcInfoById(int id)
   {
     String key = "getHDNpcInfoById|" + id;
     HDNpcBean bean = null;
     if ((SanGuoUtil.HOUR == 0) && (SanGuoUtil.MINUTE < 1)) {
       FluctuantCache.getInstance().terminateCacheObject(key);
     }
     if ((bean = (HDNpcBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       synchronized (npc_switch) {
         if ((bean = (HDNpcBean)FluctuantCache.getInstance().getCacheObject(key)) != null) {
           return bean;
         }
         bean = HDDAO.getHDNpcInfoById(id);
         FluctuantCache.getInstance().putCacheObject(key, bean);
       }
     }
     return bean;
   }
 
   public static ArrayList<HDPrizeBean> getHDPrizeList(int act_id)
   {
     String key = "getHDPrizeList|" + act_id;
     ArrayList list = null;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = HDDAO.getHDPrizeList(act_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void insert_hd_reward(int roleid, UserRole user, int gold, int paytype)
   {
     try
     {
       if (user != null)
       {
         int month = 0;
         int day = 0;
         if (TaskThread.now_date != null)
         {
           day = SanGuoUtil.DAY_OF_MONTH;
           month = SanGuoUtil.MONTH + 1;
 
           if (FunctionSettingLogic.getHDStateFromMaster(2)) {
             int paycount = PayDAO.getPayCountAfter20090123(roleid);
             if (paycount == 1) {
               ArrayList<HDPrizeBean> list = getHDPrizeList(2);
               if ((list != null) && (list.size() > 0)) {
                 for (HDPrizeBean bean : list) {
                   int gid = bean.getGid();
                   int count = bean.getCount();
                   int lvl = user.getLvl();
 
                   boolean paySuc = compare(lvl, gold, bean);
                   if (paySuc)
                   {
                     Goods_Bean goodsBean = Goods_Logic.getGoodsInfo(gid);
                     if ((goodsBean != null) && 
                       (MTK_Logic.GetFeastPresentCount(roleid, month, day, gid).intValue() < 1))
                     {
                       int rtn = MTK_Logic.insertFeastPresentLogs(roleid, month, day, gid);
                       if (rtn == 1)
                       {
                         String str = goodsBean.getName() + count + HDUtil.lc_name[bean.getCtype()];
                         Goods_Logic.userAddGoods(roleid, gid, count, 25);
                         ChatLogic.addSystemMessage(roleid, bean.getName() + "恭喜您首次充值成功额外获得系统赠送的" + str);
                       }
                     }
                   }
                 }
               }
             }
 
           }
 
           if (FunctionSettingLogic.getHDStateFromMaster(1)) {
             int rtn = insertActivityBonus(roleid, gold, 1);
             if (rtn >= 0)
             {
               String name = HDUtil.getHDName(1);
               ChatLogic.addSystemMessage(roleid, "今日充值送奖励哦！赶快来刘家村,高老庄,东海找" + name + "查看您的奖励！如果当日不领取，次日将要作废哦！");
             }
 
           }
 
           if (FunctionSettingLogic.getHDStateFromMaster(146)) {
             int rtn = insertActivityBonus(roleid, gold, 146);
             if (rtn >= 0)
             {
               String name = HDUtil.getHDName(146);
               ChatLogic.addSystemMessage(roleid, "今日充值送奖励哦！赶快来刘家村,高老庄,东海找" + name + "查看您的奖励！如果当日不领取，次日将要作废哦！");
             }
           }
           try {
             if (FunctionSettingLogic.getHDStateFromMaster(19)) {
               cz_send_gold_award(roleid, user, gold, paytype);
             }
           }
           catch (Exception localException1)
           {
           }
 
           if ((FunctionSettingLogic.getHDStateFromMaster(30)) && 
             (gold >= 3000) && (user.getLvl() >= 30) && 
             (MTK_Logic.GetFeastPresentCount(roleid, month, day, 384).intValue() < 1)) {
             int rtn = MTK_Logic.insertFeastPresentLogs(roleid, month, day, 384);
             rtn = MTK_Logic.insertFeastPresentLogs(roleid, month, day, 384);
             if (rtn == 1) {
               Goods_Logic.userAddGoods(roleid, 384, 2, 25);
               ChatLogic.addSystemMessage(roleid, "恭喜您充值超过三千金砖,获得两个“通天符”，可享受免费炼丹两次的机会!");
             }
 
           }
 
           if ((FunctionSettingLogic.getHDStateFromMaster(83)) && 
             (gold >= 1000)) {
             Session session = Session.getSession(user.getId());
             if ((session != null) && (session.getCid() == 10)) {
               int rtn = HDDAO.add315ChouJiangNum(roleid, 83);
               if (rtn == 1) {
                 ChatLogic.addSystemMessage(roleid, "今日每次充值都可以获得一次抽奖机会，快去刘家村,高老庄,东海找抽奖使者吧，大奖在等着你哦！");
               }
             }
 
           }
 
           if (RequestActivity.isNewAreaCJPrizeOpen())
             HDDAO.insertNewAreaCZPrize(roleid, gold);
         }
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     }
   }
 
   public static void cz_send_gold_award(int roleid, UserRole ur, int gold, int paytype)
   {
     int aid = 19;
     if (FunctionSettingLogic.getHDStateFromMaster(aid)) {
       HDPrizeBean pb = getHDPrizeByActID(aid);
       if ((pb.getPaytype() == 0) || (paytype == pb.getPaytype())) {
         int rtn = HDUtil.addHDReward(pb, aid, ur, gold);
         if (rtn == 1) {
           int sendgold = 0;
           if (gold < 3000)
           {
             int randnum = new Random().nextInt(100);
             if (randnum <= 40)
             {
               sendgold = 100;
             }
             else if (randnum <= 65)
             {
               sendgold = 200;
             }
             else if (randnum <= 85)
             {
               sendgold = 300;
             }
             else if (randnum <= 95)
             {
               sendgold = 500;
             }
             else if (randnum <= 100)
             {
               sendgold = 1000;
             }
           }
           else
           {
             int randnum = new Random().nextInt(200);
             if (randnum <= 70)
             {
               sendgold = 100;
             }
             else if (randnum <= 120)
             {
               sendgold = 200;
             }
             else if (randnum <= 160)
             {
               sendgold = 300;
             }
             else if (randnum <= 180)
             {
               sendgold = 500;
             }
             else if (randnum <= 190)
             {
               sendgold = 1000;
             }
             else if (randnum <= 196)
             {
               sendgold = 2000;
             }
             else if (randnum <= 199)
             {
               sendgold = 5000;
             }
             else if (randnum == 200)
             {
               sendgold = 10000;
             }
           }
           if ((roleid > 0) && (sendgold > 0))
           {
             insertActivityBonus(roleid, 1, 19);
             int addgold = TempLogic.userAddGold(roleid, sendgold, 51, 0, 0);
             if (addgold == 1)
             {
               ChatLogic.addSystemMessage(roleid, "恭喜您在本次活动中获得系统随机赠送的" + sendgold + "金砖");
               if (sendgold >= 1000)
               {
                 ChatLogic.sendWordChat("玩家" + ur.getName() + "在本次充值活动中额外获得系统奖励的'" + sendgold + "金砖',让我们一起来恭喜他吧!");
               }
             }
           }
         }
       }
     }
   }
 
   public static boolean compare(int roleLvl, int gold, HDPrizeBean bean)
   {
     if ((roleLvl >= bean.getLvl()) && (gold >= bean.getGold()) && (bean.getCount() > 0) && (bean.getGid() > 0)) {
       return true;
     }
     return false;
   }
 
   public static ActTimeBean getActMatchTime(int actid, int day) {
     ActTimeBean mb = null;
     String key = "getActMatchTime|" + actid;
     if ((mb = (ActTimeBean)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       mb = HDDAO.getActMatchTime(actid, day);
       FluctuantCache.getInstance().putCacheObject(key, mb);
     }
     return mb;
   }
 
   public static void updateActTime(int actid, String start, String end)
   {
     FluctuantCache.getInstance().terminateCacheObject("getActMatchTimeById|" + actid);
     HDDAO.updateActTime(actid, start, end);
   }
 
   public static ActTimeBean getActMatchTimeById(int actid)
   {
     ActTimeBean mb = null;
     String key = "getActMatchTimeById|" + actid;
     if ((mb = (ActTimeBean)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       mb = HDDAO.getActMatchTime(actid);
       FluctuantCache.getInstance().putCacheObject(key, mb);
     }
     return mb;
   }
 
   public static int getLastGoldCount(int day) {
     if (System.currentTimeMillis() - FREE_SEND_GOLD_TIME > 10000L)
     {
       FREE_SEND_GOLD_TIME = System.currentTimeMillis();
       FREE_SEND_GOLD_COUNT = HDDAO.getLastGoldCount(HDUtil.FREE_SEND_GOLD_TIMER, day);
     }
     return FREE_SEND_GOLD_COUNT;
   }
 
   public static String formatTime(long time, String format) {
     SimpleDateFormat footformatter = new SimpleDateFormat(format);
     String time_str = footformatter.format(new Date(time));
     return time_str;
   }
 
   public static void GGK_KJ() {
     if (FunctionSettingLogic.getHDStateFromMaster(10))
     {
       int month = 0;
       int day = 0;
       int hour_s = 0;
       int hour_e = 0;
 
       ActTimeBean timeBean = getActMatchTimeById(10);
       if (timeBean != null) {
         month = Integer.parseInt(Util.formatTime(timeBean.getStarttime().getTime(), "MM"));
         day = Integer.parseInt(Util.formatTime(timeBean.getStarttime().getTime(), "dd"));
         hour_s = Integer.parseInt(Util.formatTime(timeBean.getStarttime().getTime(), "HH"));
         hour_e = Integer.parseInt(Util.formatTime(timeBean.getEndtime().getTime(), "HH"));
       }
 
       if ((SanGuoUtil.MONTH + 1 == month) && (SanGuoUtil.DAY_OF_MONTH == day))
       {
         if ((!SanGuoUtil.SKY_ZNQ_KJING) && (SanGuoUtil.HOUR == hour_s))
         {
           SanGuoUtil.SKY_ZNQ_KJING = true;
         }
         else if (SanGuoUtil.HOUR >= hour_e)
         {
           if (SanGuoUtil.SKY_ZNQ_KJING)
           {
             SanGuoUtil.SKY_ZNQ_KJING = false;
             ArrayList list = MTK_Logic.get_ggk_list();
             String tmp_str = "";
             if ((list != null) && (list.size() >= 3))
             {
               for (int i = 0; i < 3; i++)
               {
                 GuaGuaKa_Info bean = (GuaGuaKa_Info)list.get(i);
                 if (!tmp_str.equals(""))
                 {
                   tmp_str = tmp_str + ",";
                 }
                 tmp_str = tmp_str + bean.getName() + "(ID:" + bean.getRole_id() + ")获得" + com.game.xiyou.sky_module.RequestGuaguaka.prizes_name[bean.getCard_type()];
 
                 ChatLogic.addPrivateChat(1000, "系统", bean.getRole_id(), "", "恭喜您的幸运号码进入前3名获得兑奖资格,您可以联系客服兑换您刮刮卡上的奖品.");
               }
             }
 
             ChatLogic.sendWordChat("刮刮卡活动结束,恭喜幸运号码最高的三位玩家为:" + tmp_str + "!");
           }
 
           SanGuoUtil.SKY_ZNQ_KJED = true;
           SanGuoUtil.SKY_ZNQ_KJING = false;
         }
 
       }
       else if ((SanGuoUtil.MONTH + 1 == month) && (SanGuoUtil.DAY_OF_MONTH > day) && (SanGuoUtil.DAY_OF_MONTH < day + 3))
       {
         SanGuoUtil.SKY_ZNQ_KJED = true;
         SanGuoUtil.SKY_ZNQ_KJING = false;
       }
     }
   }
 
   public static boolean hasGetFreeGold(long skyid)
   {
     return HDDAO.hasGetFreeGold(skyid);
   }
   public static void clearGetFreeGoldBrickByRoleid(int role_id) {
     String key = "hasGetFreeGoldBrickByRoleid|" + role_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int hasGetFreeGoldBrickByRoleid(int role_id)
   {
     Integer rtn = null;
     String key = "hasGetFreeGoldBrickByRoleid|" + role_id;
     if ((rtn = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       String skyid = RoleDAO.getMerchantUserByRoleid(role_id);
       if ((skyid != null) && (skyid.length() > 1)) {
         if (HDDAO.hasGetFreeGold(Long.parseLong(skyid))) {
           rtn = Integer.valueOf(1);
           FluctuantCache.getInstance().putCacheObject(key, rtn);
         } else {
           rtn = Integer.valueOf(0);
         }
       }
       else rtn = Integer.valueOf(1);
     }
 
     return rtn.intValue();
   }
 
   public static int hasGetFreeGoldBrickBySkyid(long skyid) {
     boolean flag = true;
     Integer rtn = null;
     String key = "hasGetFreeGoldBrickBySkyid|" + skyid;
     if ((rtn = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       if (HDDAO.hasGetFreeGold(skyid)) {
         rtn = Integer.valueOf(1);
         FluctuantCache.getInstance().putCacheObject(key, rtn);
       }
       else {
         rtn = Integer.valueOf(0);
       }
     }
     return rtn.intValue();
   }
   public static void clearGetFreeGoldBrickCacheBySkyid(long skyid) {
     String key = "hasGetFreeGoldBrickBySkyid|" + skyid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static String[] getFreeGoldUserInfo(long skyid)
   {
     String key = "getFreeGoldUserInfo|" + skyid;
     String[] userinfo = (String[])null;
     if ((userinfo = (String[])FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       userinfo = HDDAO.getFreeGoldUserInfo(skyid);
       FluctuantCache.getInstance().putCacheObject(key, userinfo);
     }
     return userinfo;
   }
 
   public static int do_GetFree_Gold_Brick(long skyid, int roleid, String name, int hor, int day)
   {
     if ((hor >= RequestActivity.send_gold_begin_hour_time) && (hor <= RequestActivity.send_gold_end_hour_time))
     {
       int rtn = -9;
       if ((HDUtil.FREE_SEND_GOLD_GET_TIMES_NEW[HDUtil.FREE_SEND_GOLD_TIMER]) >= RequestActivity.send_gold_avg_num)
       {
         return -2;
       }
 
       rtn = HDDAO.do_GetFree_Gold_Brick(skyid, roleid, name, day);
       if (rtn == 1)
       {
         clearGetFreeGoldBrickByRoleid(roleid);
         clearGetFreeGoldBrickCacheBySkyid(skyid);
         TempLogic.userAddGold(roleid, 1000, 61, 0, 1);
         HDUtil.FREE_SEND_GOLD_GET_TIMES_NEW[HDUtil.FREE_SEND_GOLD_TIMER] += 1;
         ChatLogic.addPrivateChat(1000, "系统", roleid, "", "散财童子降金雨!恭喜您免费获得1000金砖.");
         ChatLogic.sendWordChat("散财童子降金雨！恭喜玩家" + name + "(id:" + roleid + ")免费获得1000金砖！");
       }
 
       return rtn;
     }
 
     return 3;
   }
 
   public static ArrayList<String> get_gold_list_today_time(int date, int day)
   {
     ArrayList list = null;
     String key = "get_gold_list_today_time|" + day + "|" + date;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = HDDAO.get_gold_list_today(date, day);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static HDPrizeBean getHDPrizeByID(int id)
   {
     String key = "getHDPrizeByID|" + id;
     HDPrizeBean hp = null;
     if ((hp = (HDPrizeBean)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       hp = HDDAO.getHDPrizeByIDOrActID(id, "select * from xiyou_hd_prize where id = ? ");
       FluctuantCache.getInstance().putCacheObject(key, hp);
     }
     return hp;
   }
 
   public static boolean isAddCortegeExpGoods(int gid)
   {
     Boolean bool = null;
     String key = "isAddCortegeExpGoods|" + gid;
     if ((bool = (Boolean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bool = Boolean.valueOf(false);
       if (HDDAO.getGoodsType(gid) == 1) {
         bool = Boolean.valueOf(true);
       }
       FluctuantCache.getInstance().putCacheObject(key, bool);
     }
     return bool.booleanValue();
   }
 
   private static String addPayPrizeToPlayer(int prizeid, UserRole user)
   {
     HDPrizeBean pb = HDDAO.getPayPrizeNum(prizeid);
     if ((pb != null) && (pb.getCount() > 0) && 
       (HDDAO.updatePayPrizeIDCount(prizeid))) {
       boolean addprize = HDDAO.insertPayPrizeRoleInfo(user, prizeid);
       if (addprize) {
         if ((prizeid == 2) || (prizeid == 3)) {
           ChatLogic.addSystemMessage(user.getId(), "恭喜您在本次活动中,获得" + prizeid + "等奖奖品'" + pb.getName() + "',继续充值可能再获得1等奖哦");
           return "恭喜您在本次活动中,获得" + prizeid + "等奖奖品'" + pb.getName() + "',继续充值可能再获得1等奖哦";
         }
         int gid = 0;
         if (prizeid == 4)
           gid = 88;
         else if (prizeid == 5) {
           gid = 87;
         }
         if (gid > 0) {
           Goods_Logic.userAddGoods(user.getId(), gid, 1, 90);
           ChatLogic.addSystemMessage(user.getId(), "恭喜您在本次活动中,获得" + prizeid + "等奖奖品'" + pb.getName() + "',继续充值可能再获得1,2,3等奖哦");
           return "恭喜您在本次活动中,获得" + prizeid + "等奖奖品'" + pb.getName() + "',继续充值可能再获得1,2,3等奖哦!";
         }
       }
 
     }
 
     return "非常遗憾,您没有获得奖励!";
   }
 
   private static int getPrizeID(int type)
   {
     int randnum = new Random().nextInt(100);
     int prizeid = 0;
     if ((type == 2) || (type == 3))
       type = 6;
     else if ((type == 4) || (type == 5)) {
       type = 7;
     }
     switch (type) {
     case 0:
       if (randnum == 0)
       {
         prizeid = 2;
       } else if (randnum == 1)
         prizeid = 3;
       else if (randnum < 11)
         prizeid = 4;
       else if (randnum < 100) {
         prizeid = 5;
       }
       break;
     case 6:
       if (randnum < 10)
         prizeid = 4;
       else if (randnum < 100) {
         prizeid = 5;
       }
       break;
     case 7:
       if (randnum == 0)
         prizeid = 2;
       else if (randnum == 1) {
         prizeid = 3;
       }
       break;
     }
 
     return prizeid;
   }
 
   public static String pay_send_prize(UserRole user)
   {
     synchronized (lock) {
       if (user == null) {
         return "系统繁忙，请稍后再试";
       }
 
       if (HDDAO.getUser315ChouJiangNum(user.getId(), 83) < 1) {
         return "对不起,您目前没有抽奖资格,继续充值可以获得抽奖机会!";
       }
 
       int updateNum = HDDAO.updateUser315ChouJiangNum(user.getId(), 83);
       if (updateNum != 1) {
         return "非常遗憾,您没有获得奖励!";
       }
       StringBuffer buffer = new StringBuffer();
       int prizeid = getPrizeID(0);
       if (prizeid > 0) {
         int rtn = HDDAO.getRolePayPrize(user.getId(), prizeid);
         if (rtn < 0) {
           return "非常遗憾,您没有获得奖励!";
         }
         if (rtn == 1) {
           int prizeid1 = getPrizeID(prizeid);
           if (prizeid1 > 0) {
             int rtn1 = HDDAO.getRolePayPrize(user.getId(), prizeid1);
             if ((rtn1 == 1) || (rtn < 0)) {
               return "非常遗憾,您没有获得奖励!";
             }
             buffer.append(addPayPrizeToPlayer(prizeid1, user));
           } else {
             return "非常遗憾,您没有获得奖励!";
           }
         } else {
           buffer.append(addPayPrizeToPlayer(prizeid, user));
         }
       }
       return buffer.toString();
     }
   }
 
   public static int getUser315ChouJiangNum(int roleid, int type)
   {
     String key = "getUser315ChouJiangNum|" + roleid + "|" + type;
     Integer num = null;
     if ((num = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       num = Integer.valueOf(HDDAO.getUser315ChouJiangNum(roleid, type));
       FluctuantCache.getInstance().putCacheObject(key, num);
     }
     return num.intValue();
   }
 
   public static ArrayList<String> get_315_HD_User_List()
   {
     ArrayList list = null;
     String key = "get_315_HD_User_List";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = HDDAO.get_315_HD_User_List();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
 
     return list;
   }
 
   public static String insertPlayerPhone(Integer skyId, Session ses, String phone)
   {
     if ((phone == null) || (phone.equals(" "))) {
       return "手机号码不能为空";
     }
     if ((phone.length() == 0) || (phone.length() < 11) || (phone.length() > 11) || (phone.indexOf(" ") == 1)) {
       return "请输入11位正确的手机号码";
     }
     if (ses == null) {
       return "网络连接错误,请重新登陆";
     }
 
     int roleid = ses.getRoleid();
     try
     {
       Integer.parseInt(phone.trim().substring(0, phone.length() - 4));
     } catch (Exception e) {
       return "请输入正确的数字";
     }
 
     if (User.getLvl(roleid) < 40) {
       return "40级以上绑定手机号的玩家可输入手机号报名参与本次高清智能手机大奖活动,亲,您还不快快升级!";
     }
 
     HDPhoneBean hpBean = HDDAO.getRolePhoneInfoBySkyid(skyId);
     if (hpBean != null) {
       return "您账号下" + hpBean.getSub_name() + "区的角色" + hpBean.getName() + "(" + hpBean.getRole_id() + ")" + "尾数为" + hpBean.getPhone().substring(hpBean.getPhone().length() - 4, hpBean.getPhone().length()) + "的手机号已经成功报名了哦,请去该区参加赢手机大奖活动";
     }
 
     BindPhoneRole bean = InnLogic.getBingingPhoneInfo(skyId.intValue());
     if (bean == null) {
       return "entryPhone";
     }
     if (bean.getState() != 0) {
       return "entryPhone";
     }
     if (!phone.equals(bean.getPhone())) {
       return "您报名的手机号和绑定的手机号不符，如果您已经更换了手机号，为了您帐号安全，建议您更换绑定的手机号码";
     }
 
     if (HDDAO.getPlayerInfoByPhone(phone)) {
       return "对不起,该手机号已经报名过!";
     }
 
     String name = User.getRoleName(ses.getSid());
     if (name.equals("")) {
       return "系统繁忙,请稍后再试";
     }
 
     int rtn = HDDAO.addRolePhone(skyId, roleid, name, phone);
     if (rtn == 1) {
       APPLY_PHONE_PLAYER_NUM += 1;
       ChatLogic.addSystemMessage(roleid, "您成功报名,祝福您能在本次活动中赢得手机大奖哦!");
       return "您成功报名,希望您能在本次活动中赢得手机大奖哦!";
     }
     return "系统繁忙,请稍后再试";
   }
 
   public static int getApplyPhoneRoleNum()
   {
     if (System.currentTimeMillis() - FREE_PHONE_CHECK_TIME > 10000L)
     {
       APPLY_PHONE_PLAYER_NUM = HDDAO.APPLY_PHONE_PLAYER_NUM();
       FREE_PHONE_CHECK_TIME = System.currentTimeMillis();
     }
     return APPLY_PHONE_PLAYER_NUM;
   }
 
   public static HDPhoneBean getRolePhoneInfoByRoleid(int roleid)
   {
     HDPhoneBean bean = null;
     String key = "getRolePhoneInfoByRoleid|" + roleid;
     if ((bean = (HDPhoneBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = HDDAO.getRolePhoneInfoByRoleid(roleid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static String send_award(Session ses, int skyid)
   {
     int hor = Integer.parseInt(Util.formatTime(new Date().getTime(), "HH"));
 
     if (hor != 21) {
       return "开奖时间为晚上21点";
     }
     int roleid = ses.getRoleid();
 
     HDPhoneBean hpBean = HDDAO.getRolePhoneInfoByRoleid(roleid);
     if (hpBean == null) {
       return "您没有资格参与本次抽奖活动";
     }
     if (hpBean.getState() == 1) {
       return "您已经抽奖了,谢谢参与！";
     }
     if (HDDAO.updatePhonePlayerState(roleid)) {
       if (SanGuoUtil.getRan(1000) < 4)
       {
         if (!HDDAO.getCurSubZJPlayerBySubid())
         {
           int num = HDDAO.getPhonePirzeCount();
           if (num > 0) {
             String name = null;
             try {
               name = User.getRoleName(ses.getSid());
             } catch (Exception e) {
               e.printStackTrace();
             }
             if ((name != null) && (!name.equals(""))) {
               String message = "";
               synchronized (lock) {
                 if (HDDAO.updatePhonePrizeNum() == 1) {
                   int num1 = HDDAO.getPhonePirzeCount();
                   if ((num1 >= 0) && 
                     (HDDAO.insertZJMessage(skyid, roleid, name, hpBean.getPhone(), message) == 1)) {
                     ChatLogic.addSystemMessage(roleid, "恭喜您参加手机抽奖活动,获得高清手机一部,请联系客服领取高清手机.");
                     ChatLogic.sendWordChat("玩家" + name + "(" + roleid + ")参加了手机抽奖活动,获得高清手机一部,真是气死我了");
                     return "恭喜您参加手机抽奖活动,获得高清手机一部,请联系客服领取高清手机！";
                   }
                 }
               }
             }
           }
 
         }
 
       }
 
       TempLogic.userAddGold(roleid, 100, 61, 0, 0);
       ChatLogic.addSystemMessage(roleid, "非常遗憾，您没有抽中手机大奖，但抽到100金砖！感谢您参与本次抽奖！");
       return "非常遗憾，您没有抽中手机大奖，但抽到100金砖！感谢您参与本次抽奖！";
     }
 
     return "非常遗憾,您没有中奖";
   }
 
   public static ArrayList<String[]> getPlayerMasterPhoneMsgs()
   {
     ArrayList list = null;
     String key = "HD_get_phone_player_list";
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = HDDAO.getPlayerMasterPhoneMsgs();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static HDPhoneBean getCJRoleInfoBysgUserid(long sg_userid)
   {
     HDPhoneBean bean = null;
     String key = "getCJRoleInfoBysgUserid|" + sg_userid;
     if ((bean = (HDPhoneBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = HDDAO.getCJRoleInfoBysgUserid(sg_userid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static boolean getCJRoleInfoByRoleid(int roleid)
   {
     return HDDAO.getCJRoleInfoByRoleid(roleid);
   }
 
   public static int updatePhoneState(long sg_userid, int state)
   {
     FluctuantCache.getInstance().terminateCacheObject("getCJRoleInfoBysgUserid|" + sg_userid);
     return HDDAO.updatePhoneState(sg_userid, state);
   }
 
   public static int getAllHuaFeiCount() {
       if (System.currentTimeMillis() - HD.CJSendPhone.FREE_HUAFEI_CHECK_TIME > 10000L) {
           final int lastCount = HDDAO.getAllHuaFeiCount();
           HD.CJSendPhone.FREE_HUAFEI_CHECK_TIME = System.currentTimeMillis();
           if (lastCount >= 1000) {
               HD.CJSendPhone.FREE_HUAFEI_CHECK_COUNT = 0;
           }
           else {
               HD.CJSendPhone.FREE_HUAFEI_CHECK_COUNT = 1000 - lastCount;
           }
       }
       return HD.CJSendPhone.FREE_HUAFEI_CHECK_COUNT;
   }
 
   public static String getPhoneMessage(Session ses, String phone, long sgUserid)
   {
     if (ses == null) {
       return "网络连接错误,请重新登陆";
     }
 
     String str = checkEntryPhone(phone);
     if (str != null) {
       return str;
     }
 
     PhoneValidation myPhone = (PhoneValidation)HD.validations.get(Integer.valueOf(ses.getRoleid()));
     if ((myPhone != null) && (System.currentTimeMillis() - myPhone.getSave_time() < 600000L)) {
       return "短信已发送至您的手机，请耐心等待";
     }
 
     HDPhoneBean hpBean = HDDAO.getCJRoleInfoBysgUserid(sgUserid);
     if (hpBean != null) {
       return "您账号下" + hpBean.getSub_name() + "区的角色" + hpBean.getName() + "(" + hpBean.getRole_id() + ")" + "尾数为" + hpBean.getPhone().substring(hpBean.getPhone().length() - 4, hpBean.getPhone().length()) + "的手机号已经成功报名了哦,请去该区参加赢手机大奖活动";
     }
 
     if (HDDAO.isGetCjPhonePrize(phone)) {
       return "该手机号已经获得过奖励！";
     }
     String validation = InnLogic.getValidation();
 
     String message = "您好！您的验证码是" + validation + "，请到游戏里输入验证码";
     int rtn = InnLogic.insertSendSms(message, phone);
     if (rtn == 1) {
       HD.validations.remove(Integer.valueOf(ses.getRoleid()));
 
       PhoneValidation bean = new PhoneValidation();
       bean.setPhone(phone);
       bean.setNumber(validation);
       bean.setSave_time(System.currentTimeMillis());
       HD.validations.put(Integer.valueOf(ses.getRoleid()), bean);
       return "短信码将会在2分钟之内发送至您的手机,请在活动使者处输入您收到的短信码！";
     }if (rtn == -99) {
       return "超过每日发送上限.";
     }
     return "系统繁忙,请稍后再试";
   }
 
   public static String checkEntryPhone(String phone)
   {
     if ((phone == null) || (phone.equals(" "))) {
       return "手机号码不能为空";
     }
     if ((phone.length() == 0) || (phone.length() != 11) || (phone.indexOf(" ") == 1))
       return "请输入11位正确的手机号码";
     try
     {
       Integer.parseInt(phone.trim().substring(0, phone.length() - 4));
     } catch (Exception e) {
       return "请输入正确的数字";
     }
     return null;
   }
 
   public static ArrayList<ActTimeBean> getActMatchTimeListById(int actid, int state)
   {
     ArrayList tbList = null;
     String key = "getActMatchTimeListById|" + actid + "|" + state;
     if ((tbList = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       tbList = HDDAO.getActMatchTimeListById(actid, state);
       FluctuantCache.getInstance().putCacheObject(key, tbList);
     }
     return tbList;
   }
 
   public static void clearActivityGoods() {
     ArrayList<Integer> list = HDDAO.getClearGoodsId();
     if (list.size() > 0)
       for (Integer id : list) {
         Goods_Bean gb = Goods_Logic.getGoodsInfo(id.intValue());
         if ((gb != null) && (gb.getType() == 4)) {
           try {
             HDDAO.clearInnGoods(id.intValue(), gb.getName());
           } catch (Exception e) {
             e.printStackTrace();
             continue;
           }
           try {
             HDDAO.clearGoods(id.intValue(), gb.getName());
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
       }
   }
 
   public static int showActivityPic(int roleid)
   {
     int hasupdate = 0;
     if (FunctionSettingLogic.getHDStateFromMaster(41))
       hasupdate = 2;
     else if (FunctionSettingLogic.getHDStateFromMaster(43)) {
       hasupdate = 3;
     }
     if ((hasupdate > 0) && (getPlayerActivityRewardLogs(roleid, 4) > 0)) {
       return hasupdate;
     }
     return 0;
   }
 
   public static boolean canFightWithActivityNpc(int roleid)
   {
     boolean bool = true;
     if ((activityNPCFight != null) && (activityNPCFight.containsKey(Integer.valueOf(roleid)))) {
       long time = ((Long)activityNPCFight.get(Integer.valueOf(roleid))).longValue();
       if (System.currentTimeMillis() - time < 5000L) {
         bool = false;
       }
     }
     return bool;
   }
 
   public static void putFightActivityNpcTime(int roleid) {
     activityNPCFight.remove(Integer.valueOf(roleid));
     activityNPCFight.put(Integer.valueOf(roleid), Long.valueOf(System.currentTimeMillis()));
   }
 
   public static int getPresentState(int roleid, int gid)
   {
     return HDDAO.getPresentState(roleid, gid);
   }
 
   public static String sendNewPlayerPresent(long sg_userid, int roleid, String name, String id)
   {
     if (id == null) {
       return "请输入正确的兑换码";
     }
     if ((id.length() == 0) || (id.length() < 6) || (id.indexOf(" ") == 1)) {
       return "请输入正确的兑换码";
     }
 
     if (name.equals("")) {
       return "系统繁忙,请稍后再试";
     }
 
     if (User.getLvl(roleid) > 10) {
       return "10级以下玩家才能领取礼包哦!";
     }
 
     int gid = 0;
     boolean isnNewSub = false;
     if (SanGuoUtil.NEW_PLAYER_GIFTBAG) {
       isnNewSub = true;
     }
     if (!isnNewSub) {
       gid = HDDAO.getNewPlayerPresentGid(id);
       if (gid <= 0)
         return "很抱歉，您输入的兑换码错误，请重新输入";
     }
     else
     {
       gid = 465;
     }
     Goods_Bean bean = Goods_Logic.getGoodsInfo(gid);
     if (bean == null) {
       return "对不起,没有该物品,请您稍后再试.";
     }
     if (!isnNewSub) {
       int rtn = HDDAO.sendPlayerPresentById(sg_userid, roleid, name, id);
       if (rtn == 1) {
         if (HDDAO.insertNewPlayerPresentLog(roleid, gid)) {
           Goods_Logic.userAddGoods(roleid, gid, 1, 90);
 
           ChatLogic.addSystemMessage(roleid, "恭喜您成功领取了一份" + bean.getName());
           return "恭喜您成功领取了一份" + bean.getName();
         }
         return "您已经成功领取过了哦";
       }
 
       return "系统繁忙,请稍后再试";
     }
 
     if (HDDAO.insertNewPlayerPresentLog(roleid, gid)) {
       Goods_Logic.userAddGoods(roleid, gid, 1, 90);
 
       ChatLogic.addSystemMessage(roleid, "恭喜您成功领取了一份" + bean.getName());
       return "恭喜您成功领取了一份" + bean.getName();
     }
     return "您已经成功领取过了哦";
   }
 
   public static boolean getNewPlayerPresentBySg_Userid(int sgUserid)
   {
     return HDDAO.getNewPlayerPresentBySg_Userid(sgUserid);
   }
 
   public static ArrayList<Integer> getHDCidList(int actid) {
     ArrayList list = null;
     String key = "HD_getHDCidList|" + actid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = HDDAO.getHDCidList(actid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static int getStandarExp(int gid, CortegeBean cb) {
     int add_exp = 0;
     if ((gid == 147) && (cb.getLvl() >= 0) && (cb.getLvl() < 41)) {
       if (cb.getSort() == 4)
         add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 150;
       else {
         add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 100;
       }
     }
     else if ((gid == 148) && (cb.getLvl() > 40) && (cb.getLvl() < 71)) {
       if (cb.getSort() == 4)
         add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 225;
       else
         add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 150;
     }
     else if ((gid == 149) && (cb.getLvl() > 70) && (cb.getLvl() < User.getFJLvlLimit(cb.getRoletype()))) {
       if (cb.getSort() == 4)
         add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 300;
       else {
         add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 200;
       }
     }
     return add_exp;
   }
 
   public static String useCortegeBook(String sid, int roleId, int cid, int gid)
   {
     String str = "";
     Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
     if (gb == null) {
       return "不合法的参数";
     }
 
     synchronized (object) {
       int count = getPlayerRewardLogsToday(roleId, 125);
       if ((count < 0) || (count >= 20)) {
         return "每天最多能使用20次仙宠金丹";
       }
       int c_count = getCortegeRewardLogsToday(cid, 125);
       if ((c_count < 0) || (c_count >= 20)) {
         return "该仙宠每天最多能使用20次仙宠金丹";
       }
 
       int gold = 0;
       if (gid == 147)
         gold = 60;
       else if (gid == 148)
         gold = 80;
       else if (gid == 149)
         gold = 100;
       else {
         return "不合法的参数";
       }
       if (gold > TempLogic.getUserGold(roleId)) {
         return "您的金砖不够，需要" + gold + "金砖";
       }
 
       CortegeBean cb = CortegeLogic.getMyCortege(roleId, cid);
       if (cb == null) {
         return "仙宠不存在";
       }
 
       int r = 0;
       int cb_lvl = cb.getLvl();
       int user_lvl = User.getLvl(sid);
       int add_exp = 0;
       int lvl_up = 0;
 
       if ((User.getTransformTimes(User.getRoleType(sid)) == 0) && (cb_lvl >= user_lvl + 10))
       {
         r = 11;
       }
       else if (User.isFight(sid))
       {
         r = 21;
       }
       else if (cb.getLvl() >= User.getFJLvlLimit(cb.getRoletype()))
       {
         r = 22;
       }
       else
       {
         add_exp = getStandarExp(gid, cb) * 5;
 
         if (add_exp <= 0) {
           return "不需要加经验";
         }
 
         cb.setExp(cb.getExp() + add_exp);
 
         int hp = cb.getHp(); int mp = cb.getMp();
 
         int lvl = SanGuoLogic.getLvlByCurExp(cb.getExp());
         if ((User.getTransformTimes(User.getRoleType(sid)) == 0) && (lvl > user_lvl + 10)) {
           cb.setExp(cb.getExp() - add_exp);
           r = 11;
         } else {
           if (lvl > cb.getLvl())
           {
             int newLvlpoint = lvl * 8;
 
             int curpoint = cb.getHp_p() + cb.getMp_p() + cb.getAp_p() + cb.getSp_p() + cb.getAttpoint();
             if (newLvlpoint > curpoint) {
               lvl_up = lvl - cb.getLvl();
               int haspoint = newLvlpoint - curpoint;
 
               hp = Formulary.calcNpcMaxHp(cb.getId(), cb.getLvl() + 1, cb.getHp_p() + 1, cb.getCzl(), cb.getHp_ini());
               mp = Formulary.calcNpcMaxMp(cb.getLvl() + 1, cb.getMp_p() + 1, cb.getCzl(), cb.getMp_ini());
 
               int upLvl = lvl - cb.getLvl();
               for (int i = 0; i < upLvl; i++)
               {
                 if (haspoint >= 8) {
                   cb.setAttpoint(cb.getAttpoint() + 4);
                   cb.setAp_p(cb.getAp_p() + 1);
                   cb.setSp_p(cb.getSp_p() + 1);
                   cb.setHp_p(cb.getHp_p() + 1);
                   cb.setMp_p(cb.getMp_p() + 1);
                   haspoint -= 8;
                 } else if (haspoint > 0) {
                   cb.setAttpoint(cb.getAttpoint() + haspoint);
                   cb.setAp_p(cb.getAp_p());
                   cb.setSp_p(cb.getSp_p());
                   cb.setHp_p(cb.getHp_p());
                   cb.setMp_p(cb.getMp_p());
                   haspoint = 0;
                 }
 
                 if (cb.getMqd() + 100 > 200000)
                 {
                   cb.setMqd(200000);
                 }
                 else
                 {
                   cb.setMqd(cb.getMqd() + 100);
                 }
               }
             }
           }
 
           int rtn = TempLogic.userAddGold(roleId, -gold, 6, gid, 0);
           if (rtn != 1) {
             return "系统错误";
           }
           insertActivityBonus(roleId, 1, 125);
           insertCortegeActivityBonus(cid, 1, 125);
           count++;
           CortegeLogic.cortegeUpLvl(cb.getId(), cb.getAttpoint(), mp, hp, cb.getAp_p(), cb.getSp_p(), cb.getHp_p(), cb.getMp_p(), lvl, cb.getExp(), cb.getMqd());
 
           CortegeLogic.terminateCortegeList(roleId);
           r = 1;
         }
       }
 
       if (r == 1)
       {
         if (lvl_up > 0)
         {
           str = "购买成功,仙宠" + cb.getName() + "增加经验值" + add_exp + ",级别提升" + lvl_up + "级,消耗了" + gold + "金砖,剩余" + (20 - count) + "次";
         }
         else
         {
           str = "购买成功,仙宠" + cb.getName() + "增加经验值" + add_exp + ",消耗了" + gold + "金砖,剩余" + (20 - count) + "次";
         }
       } else {
         if (r == 5)
         {
           return "您所选择的仙宠与仙宠金丹不对应";
         }
         if (r == 11)
         {
           return "您所选择的仙宠已高于您10级,不能再使用仙宠金丹";
         }
         if (r == 21)
         {
           return "战斗中无法使用物品";
         }
         if (r == 22)
         {
           return "您所选择的仙宠已经是最高级了，不能再使用仙宠金丹了";
         }
       }
     }
     return str;
   }
 
   public static HDPhoneFlow getMyPhoneFlow(long sg_userid) {
     HDPhoneFlow bean = null;
     String key = "getMyPhoneFlow|" + sg_userid;
     if ((bean = (HDPhoneFlow)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = HDDAO.getMyPhoneFlow(sg_userid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static int getAllPhoneFlowCount()
   {
     if (System.currentTimeMillis() - HD.CJSendPhoneFlow.FREE_FLOW_CHECK_COUNT > 10000L)
     {
       int lastCount = HDDAO.getAllPhoneFlowCount();
 
       HD.CJSendPhoneFlow.FREE_FLOW_CHECK_TIME = System.currentTimeMillis();
       if (lastCount >= 1000)
         HD.CJSendPhoneFlow.FREE_FLOW_CHECK_COUNT = 0;
       else {
         HD.CJSendPhoneFlow.FREE_FLOW_CHECK_COUNT = 1000 - lastCount;
       }
     }
     return HD.CJSendPhoneFlow.FREE_FLOW_CHECK_COUNT;
   }
   public static int isCanGetPhoneLogonPrize(long sg_userid) {
     Integer rtn = null;
     String key = "isCanGetPhoneLogonPrize|" + sg_userid;
     if ((rtn = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       rtn = Integer.valueOf(HDDAO.isCanGetPhoneLogonPrize(sg_userid));
       if ((rtn.intValue() == 1) || (rtn.intValue() == 0)) {
         FluctuantCache.getInstance().putCacheObject(key, rtn);
       }
     }
     return rtn.intValue();
   }
   public static void clearGetPhoneLogonPrizeCache(long sg_userid) {
     String key = "isCanGetPhoneLogonPrize|" + sg_userid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static ArrayList<String> selectPayBackGoldSetting()
   {
     ArrayList list = null;
     String key = "HD_openPayBackGold";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = HDDAO.selectPayBackGoldSetting();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void insertPayBackGoldSetting(int index, String starttime, String endtime)
   {
     HDDAO.replacePayBackGoldSetting(index, starttime, endtime);
     FluctuantCache.getInstance().terminateCacheObject("HD_openPayBackGold");
   }
 
   public static ArrayList<PayBackGoldBean> selectPayBackGoldCard(int roleid)
   {
     ArrayList list = null;
     String key = "HD_selectPayBackGoldCard|" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = HDDAO.selectPayBackGoldCard(roleid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static PayBackGoldBean selectPayBackGoldCardById(int id, int roleid)
   {
     return HDDAO.selectPayBackGoldCardById(id, roleid);
   }
 
   public static int insertPayBackGoldCard(int roleid, int pay, int gold, int type)
   {
     int re = HDDAO.insertPayBackGoldCard(roleid, pay, gold);
     FluctuantCache.getInstance().terminateCacheObject("HD_selectPayBackGoldCard|" + roleid);
     FluctuantCache.getInstance().terminateCacheObject("HD_selectPayBackGoldAllNumByRid|" + roleid);
     FluctuantCache.getInstance().terminateCacheObject("getUserGoldLogsByType|" + roleid + "|" + type);
     return re;
   }
 
   public static void deletePayBackGoldCard()
   {
     HDDAO.deletePayBackGoldCard();
     HDDAO.deletePayBackGoldCardLogs();
     HDDAO.deleteGBGLogs();
   }
 
   public static int selectPayBackGoldAllNumByRid(int roleid)
   {
     String key = "HD_selectPayBackGoldAllNumByRid|" + roleid;
     Integer num = null;
     if ((num = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       num = Integer.valueOf(HDDAO.selectPayBackGoldAllNumByRid(roleid));
       FluctuantCache.getInstance().putCacheObject(key, num);
     }
     return num.intValue();
   }
 
   public static int getUserGoldLogsByType(int roleid, int type)
   {
     String key = "getUserGoldLogsByType|" + roleid + "|" + type;
     Integer num = null;
     if ((num = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       num = Integer.valueOf(HDDAO.getUserGoldLogsByType(roleid, type));
       FluctuantCache.getInstance().putCacheObject(key, num);
     }
     return num.intValue();
   }
 
   public static ArrayList<String> getGoldCardCountList()
   {
     return HDDAO.getGoldCardCountList();
   }
 
   public static int updatePayBackGoldCardState(int id, int roleid)
   {
     int re = HDDAO.updatePayBackGoldCardState(id, roleid);
     FluctuantCache.getInstance().terminateCacheObject("HD_selectPayBackGoldCard|" + roleid);
     return re;
   }
 
   public static int insertPayBackGoldCardLOG(int cardid, int roleid, int pay, int gold)
   {
     return HDDAO.insertPayBackGoldCardLOG(cardid, roleid, pay, gold);
   }
 
   public static ArrayList<PayBackGoldBean> selectPayBackCardNumList()
   {
     return HDDAO.selectPayBackCardNumList();
   }
 
   public static int getUserPayAllRMBNum(int roleid, String startTime, String endTime)
   {
     return HDDAO.getUserPayAllRMBNum(roleid, startTime, endTime) / 100;
   }
 
   public static int getUserChangeSum(int roleid)
   {
     return HDDAO.getUserChangeSum(roleid);
   }
 
   public static PayBackGoldBean selectPayBackGoldCardToday(int roleid)
   {
     return HDDAO.selectPayBackGoldCardToday(roleid);
   }
 
   public static int selectTpLogsByRid(int rid)
   {
     String key = "selectTpLogsByRid|" + rid;
     Integer num = null;
     if ((num = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       num = Integer.valueOf(HDDAO.selectTpLogsByRid(rid));
       FluctuantCache.getInstance().putCacheObject(key, num);
     }
     return num.intValue();
   }
 
   public static int insertTpLogs(int rid)
   {
     HDDAO.insertTpLogs(rid);
     FluctuantCache.getInstance().terminateCacheObject("selectTpLogsByRid|" + rid);
     return 1;
   }
 
   public static ArrayList<TPMainBean> selectTpMain(int type)
   {
     String key = "selectTpMain|" + type;
     ArrayList list = null;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       list = HDDAO.selectTpMain(type);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static int updateTpMain(int id)
   {
     HDDAO.updateTpMain(id);
     FluctuantCache.getInstance().terminateCacheObject("selectTpMain|0");
     FluctuantCache.getInstance().terminateCacheObject("selectTpMain|1");
     return 1;
   }
 
   public static ArrayList<TPMainBean> selectSubareaList()
   {
     return HDDAO.selectSubareaList();
   }
 
   public static TPMainBean selectSubareaTPWin(int state)
   {
     return HDDAO.selectSubareaTPWin(state);
   }
 
   public static int updateSubareaStateByState(int newState, int oldState)
   {
     return HDDAO.updateSubareaStateByState(newState, oldState);
   }
 
   public static int updateSubareaStateByID(int id, int state)
   {
     return HDDAO.updateSubareaStateByID(id, state);
   }
   public static int updateSubareaStateByID65(int id, int state) {
     return HDDAO.updateSubareaStateByID(id, state);
   }
 
   public static int insertTpMain(int id, String name)
   {
     HDDAO.insertTpMain(id, name);
     FluctuantCache.getInstance().terminateCacheObject("selectTpMain|0");
     FluctuantCache.getInstance().terminateCacheObject("selectTpMain|1");
     return 1;
   }
 
   public static void clearTpMain()
   {
     HDDAO.clearTpMain();
     FluctuantCache.getInstance().terminateCacheObject("selectTpMain|0");
     FluctuantCache.getInstance().terminateCacheObject("selectTpMain|1");
   }
 
   public static void deleteTpMainById(int id)
   {
     HDDAO.deleteTpMainById(id);
     FluctuantCache.getInstance().terminateCacheObject("selectTpMain|0");
     FluctuantCache.getInstance().terminateCacheObject("selectTpMain|1");
   }
 
   public static void clearTpLogs()
   {
     HDDAO.clearTpLogs();
   }
 
   public static int addUpdateGamePrize(long skyid)
   {
     FluctuantCache.getInstance().terminateCacheObject("selectUpGame");
     FluctuantCache.getInstance().terminateCacheObject("selectUpdateGamePrize|" + skyid);
     return HDDAO.addUpdateGamePrize(skyid);
   }
 
   public static int selectUpGame()
   {
     String key = "selectUpGame";
     Integer n = null;
     if ((n = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       n = Integer.valueOf(HDDAO.selectUpGame());
       FluctuantCache.getInstance().putCacheObject(key, n);
     }
     return n.intValue();
   }
 
   public static int selectUpdateGamePrize(long skyid)
   {
     String key = "selectUpdateGamePrize|" + skyid;
     Integer n = null;
     if ((n = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null)
     {
       n = Integer.valueOf(HDDAO.selectUpdateGamePrize(skyid));
       FluctuantCache.getInstance().putCacheObject(key, n);
     }
     return n.intValue();
   }
 
   public static int insertGBGLogs(int roleid, int gold)
   {
     FluctuantCache.getInstance().terminateCacheObject("selectGBGLogs|" + roleid);
     return HDDAO.insertGBGLogs(roleid, gold);
   }
 
   public static int selectGBGLogs(int roleid)
   {
     int re = 0;
     String key = "selectGBGLogs|" + roleid;
     if (FluctuantCache.getInstance().getCacheObject(key) == null) {
       re = Integer.parseInt(Integer.toString(HDDAO.selectGBGLogs(roleid)));
       FluctuantCache.getInstance().putCacheObject(key, Integer.valueOf(re));
     } else {
       re = ((Integer)FluctuantCache.getInstance().getCacheObject(key)).intValue();
     }
     return re;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.HDLogic
 * JD-Core Version:    0.6.2
 */