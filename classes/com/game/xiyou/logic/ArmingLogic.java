 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.Armingsuit;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.User_Arming_Profile_Bean;
 import com.game.xiyou.db.ArmingDAO;
 import com.game.xiyou.db.ArmingShopDAO;
 import com.game.xiyou.db.GoodsDAO;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import java.util.ArrayList;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class ArmingLogic
 {
   private static Random rnd = new Random();
 
   private static int[] SELL_PRICES = { 0, 1000, 1900, 3600, 6800, 12800, 24000, 45000, 80000, 150000, 300000 };
 
   private static int[] STONE_SELL_PRICES = { 0, 1000, 1900, 3600, 6800, 12800, 24000, 45000, 80000, 150000, 300000 };
 
   public static Hashtable<Integer, Integer> xq_users = new Hashtable();
 
   private static String sell_arming = "";
 
   private static String zb_xq = "";
 
   public static void updateArmingUser(int fid, int toid, int aid, int atype)
   {
     ArmingDAO.updateArmingUser(aid, toid);
     GoodsDAO.updateUserWeight(toid);
     GoodsDAO.updateUserWeight(fid);
     clearUserArmingsBuf(toid, atype);
     clearUserArmingBuf(toid, aid);
     clearUserArmingsBuf(fid, atype);
     clearUserArmingBuf(fid, aid);
   }
 
   public static Hashtable<Integer, String> getUserTypesInfo(int user_id)
   {
     Hashtable ht = null;
     String key = "SGgetUserTypesInfo|" + user_id;
     if ((ht = (Hashtable)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ht = ArmingDAO.getUserTypesInfo(user_id);
       FluctuantCache.getInstance().putCacheObject(key, ht);
     }
     return ht;
   }
 
   public static Hashtable<Integer, Integer> getUserTypesInfoAll(int user_id)
   {
     Hashtable ht = null;
     String key = "SGgetUserTypesInfoAll|" + user_id;
     if ((ht = (Hashtable)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ht = ArmingDAO.getUserTypesInfoAll(user_id);
       FluctuantCache.getInstance().putCacheObject(key, ht);
     }
     return ht;
   }
 
   public static User_Arming_Profile_Bean getUserProfile(int user_id)
   {
     User_Arming_Profile_Bean pf = null;
     String key = "SGgetUserProfile|" + user_id;
     if ((pf = (User_Arming_Profile_Bean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       pf = ArmingDAO.getUserProfile(user_id);
       FluctuantCache.getInstance().putCacheObject(key, pf);
     }
     return pf;
   }
 
   public static ArrayList<Arming_Bean> getUserArmingList(int type, int user_id)
   {
     ArrayList abl = null;
     String key = "SGgetUserArmingList|" + type + "|" + user_id;
     if ((abl = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       abl = ArmingDAO.getUserArmingList(type, user_id);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static ArrayList<Arming_Bean> getUserArmingListALL(int user_id)
   {
     ArrayList abl = null;
     String key = "SGgetUserArmingListALL|" + user_id;
     if ((abl = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       abl = ArmingDAO.getUserArmingListALL(user_id);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static ArrayList<Integer> getUserArmingClassIdList(int user_id) {
     ArrayList abl = null;
     String key = "SGgetUserArmingClassIdList|" + user_id;
     if ((abl = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       abl = ArmingDAO.getUserArmingClassIdList(user_id);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static ArrayList<Arming_Bean> getUserPackArmingListALL(int user_id) {
     ArrayList abl = null;
     String key = "SGgetUserPackArmingListALL|" + user_id;
     if ((abl = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       abl = ArmingDAO.getUserPackArmingListALL(user_id);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static ArrayList<Arming_Bean> getInnUserArmingList(int user_id)
   {
     ArrayList abl = null;
     String key = "SGgetInnUserArmingList|" + user_id;
     if ((abl = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       abl = ArmingDAO.getUserArmingList(user_id);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static ArrayList<Arming_Bean> getInnSaveUserArmingList(int user_id) {
     ArrayList abl = null;
     String key = "getInnSaveUserArmingList|" + user_id;
     if ((abl = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       abl = ArmingDAO.getInnUserArmingList(user_id);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static Arming_Bean getArmingBeanByID(int aid, int user_id)
   {
     Arming_Bean ab = null;
     String key = "SGgetArmingBeanByID|" + aid + "|" + user_id;
     if ((ab = (Arming_Bean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ab = ArmingDAO.getArmingBeanByID(aid, user_id);
       if (ab == null) {
         ab = new Arming_Bean();
       }
       FluctuantCache.getInstance().putCacheObject(key, ab);
     }
     if ((ab != null) && (ab.getId() == 0)) {
       return null;
     }
     return ab;
   }
 
   public static Arming_Bean getArmingBeanByIDNoState(int aid, int user_id) {
     return ArmingDAO.getArmingBeanByIDNoState(aid, user_id);
   }
 
   public static Arming_Bean getInnArmingBeanByID(int aid, int user_id) {
     Arming_Bean ab = null;
     String key = "SGgetInnArmingBeanByID|" + aid + "|" + user_id;
     if ((ab = (Arming_Bean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ab = ArmingDAO.getInnArmingBeanByID(aid, user_id);
       FluctuantCache.getInstance().putCacheObject(key, ab);
     }
     return ab;
   }
 
   public static Arming_Bean getArmingBeanByID(int aid)
   {
     Arming_Bean ab = null;
     String key = "SGgetArmingBeanByID|" + aid;
     if ((ab = (Arming_Bean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ab = ArmingDAO.getArmingBeanByID(aid);
       FluctuantCache.getInstance().putCacheObject(key, ab);
     }
     return ab;
   }
 
   public static Arming_Bean getUserArmingByClassId(int class_id, int userid) {
     return ArmingDAO.getUserArmingByClassId(class_id, userid);
   }
 
   public static Arming_Bean getArmingClass(int class_id) {
     Arming_Bean ab = null;
     String key = "SGgetArmingClass|" + class_id;
     if ((ab = (Arming_Bean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       ab = ArmingDAO.getArmingClass(class_id);
       PermanentCache.getInstance().putCacheObject(key, ab);
     }
     return ab;
   }
 
   public static void unfixArming(int user_id, int type, String sid) {
     ArmingDAO.unfixArming(user_id, type);
 
     clearUserArmingProBuf(user_id);
 
     int hp = User.getMaxHp(sid) - User.getHp(sid);
     int mp = User.getMaxMp(sid) - User.getMp(sid);
 
     if (hp < 0) {
       User.increateRoleHp(user_id, hp);
     }
     if (mp < 0) {
       User.increateRoleMp(user_id, mp);
     }
 
     clearUserArmingsBuf(user_id, type);
   }
 
   public static int eqArming(int user_id, int type, int aid, String sid)
   {
     if (aid <= 0) {
       return 1;
     }
 
     Arming_Bean ab = getArmingBeanByID(aid, user_id);
 
     if (ab != null)
     {
       if (!checkEQ(user_id, ab, sid)) {
         return -1;
       }
 
       ArmingDAO.eqArming(user_id, ab.getType(), aid);
 
       clearUserArmingProBuf(user_id);
       clearUserArmingsBuf(user_id, type);
     }
 
     return 1;
   }
 
   public static boolean checkEQ(int user_id, Arming_Bean ab, String sid)
   {
     if (ab.getN_qx() > User.getHp_p(sid)) {
       return false;
     }
     if (ab.getN_jl() > User.getMp_p(sid)) {
       return false;
     }
     if (ab.getN_ll() > User.getAp_p(sid)) {
       return false;
     }
     if (ab.getN_mj() > User.getSp_p(sid)) {
       return false;
     }
     if (ab.getN_level() > User.getLvl(sid)) {
       return false;
     }
 
     return true;
   }
 
   public static int chuckArming(int user_id, int type, int aid)
   {
     int rtn = 0;
     if (aid <= 0) {
       return -1;
     }
 
     Arming_Bean ab = getArmingBeanByID(aid, user_id);
     if (ab != null) {
       ArmingDAO.chuckArming(user_id, aid);
       GoodsDAO.updateUserWeight(user_id);
       clearUserArmingsBuf(user_id, type);
       clearUserArmingBuf(user_id, aid);
       rtn = 1;
     } else {
       return -1;
     }
     return rtn;
   }
 
   public static int SaveUserArming(int user_id, int aid)
   {
     if (SanGuoUtil.SYS_IS_BUSY) return 100;
 
     if (aid <= 0) {
       return -1;
     }
 
     Arming_Bean ab = getArmingBeanByID(aid, user_id);
     if (ab != null) {
       ArmingDAO.updateArmingState(user_id, aid, 2);
       GoodsDAO.updateUserWeight(user_id);
       clearUserArmingsBuf(user_id, ab.getType());
       clearUserArmingBuf(user_id, aid);
     }
     return 1;
   }
 
   public static int pickUserArming(int user_id, int aid, int state, String sid) {
     int ret = 0;
     if (SanGuoUtil.SYS_IS_BUSY) return 100;
 
     if (aid <= 0) {
       return -1;
     }
     Arming_Bean ab = getInnArmingBeanByID(aid, user_id);
     if (ab != null) {
       ret = ArmingDAO.updateArmingStateForInn(user_id, aid, 1, sid);
       GoodsDAO.updateUserWeight(user_id);
       clearUserArmingsBuf(user_id, ab.getType());
       clearUserArmingBuf(user_id, aid);
     }
     return ret;
   }
 
   public static int pickUserArmingForHome(int user_id, int aid, int state, String sid)
   {
     int ret = 0;
     if (aid <= 0) {
       return -1;
     }
     Arming_Bean ab = getInnArmingBeanByID(aid, user_id);
     if (ab != null) {
       ret = ArmingDAO.updateArmingStateForHome(user_id, aid, 1, sid);
       GoodsDAO.updateUserWeight(user_id);
       clearUserArmingsBuf(user_id, ab.getType());
       clearUserArmingBuf(user_id, aid);
     }
     return ret;
   }
 
   public static int get_sell_price(int arming_lvl)
   {
     int r = (int)(SELL_PRICES[arming_lvl] * BankLogic.getBankRate());
 
     return r;
   }
 
   public static int get_stone_sell_price(int stone_lvl)
   {
     int r = (int)(STONE_SELL_PRICES[stone_lvl] * BankLogic.getBankRate());
 
     return r;
   }
 
   public static String do_sell_arming(Session ses, int aid, int type, int lvl)
   {
     synchronized (sell_arming) {
       String rtn = "装备成功出售";
       if (ses.getAttribute("LAST_SELL_ARMING_TIME") != null) {
         long time = ((Long)ses.getAttribute("LAST_SELL_ARMING_TIME")).longValue();
         if (System.currentTimeMillis() - time < 5000L) {
           return 5L - (System.currentTimeMillis() - time) / 1000L + "秒后才可继续出售装备!";
         }
       }
       int sell_price = get_sell_price(lvl);
       if (chuckArming(ses.getRoleid(), type, aid) == 1) {
         ses.setAttribute("LAST_SELL_ARMING_TIME", Long.valueOf(System.currentTimeMillis()));
         TempLogic.userAddMoney(ses.getRoleid(), sell_price, 4, 0, 0);
         rtn = "装备成功出售";
       } else {
         rtn = "装备不存在";
       }
 
       return rtn;
     }
   }
 
   public static String do_sell_stone(int s_id, Session ses, int lvl)
   {
     synchronized (ses.getRoleid().intern()) {
       String str = "";
       if (ses.getAttribute("LAST_SELL_STONE_TIME") != null) {
         long time = ((Long)ses.getAttribute("LAST_SELL_STONE_TIME")).longValue();
         if (System.currentTimeMillis() - time < 10000L) {
           return 10L - (System.currentTimeMillis() - time) / 1000L + "秒后才可继续出售宝石!";
         }
       }
       int sell_price = get_stone_sell_price(lvl);
       StoneBean stone = getStoneBeanByID(s_id, ses.getRoleid());
       if (stone != null) {
         if (chuckStone(ses.getRoleid(), s_id) == 1) {
           ArmingDAO.save_stone_log(ses.getRoleid(), s_id, stone.getLevel(), 31);
           ses.setAttribute("LAST_SELL_STONE_TIME", Long.valueOf(System.currentTimeMillis()));
           TempLogic.userAddMoney(ses.getRoleid(), sell_price, 3, 0, 0);
           str = "宝石成功出售";
         } else {
           str = "系统繁忙请稍后再试";
         }
       }
       else str = "宝石不存在!";
 
       return str;
     }
   }
 
   public static boolean isProfileArming(int aid, User_Arming_Profile_Bean uab)
   {
     if ((aid != uab.getBody()) && (aid != uab.getFoot()) && (aid != uab.getHead()) && 
       (aid != uab.getLeft_hand()) && (aid != uab.getNeck()) && (aid != uab.getRight_hand()))
     {
       return false;
     }
 
     return true;
   }
 
   public static void clearUserArmingProBuf(int user)
   {
     String key = "SGgetUserProfile|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserTypesInfo|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearUserArmingsBuf(int user, int type)
   {
     String key = "SGgetUserTypesInfo|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserTypesInfoAll|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserArmingList|" + type + "|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetArmingBeanByID|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserArmingList|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "getInnSaveUserArmingList|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserArmingListCanXQ|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetInnUserArmingList|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserArmingListALL|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserArmingClassIdList|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserPackArmingListALL|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearUserArmingBuf(int user, int aid)
   {
     String key = "SGgetArmingBeanByID|" + aid + "|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetArmingBeanByID|" + aid;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetInnArmingBeanByID|" + aid + "|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearUserArmingsBuf(int user) {
     String key = "SGgetUserTypesInfo|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserTypesInfoAll|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserArmingList|1|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserArmingList|2|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserArmingList|3|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserArmingList|4|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserArmingList|5|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "SGgetUserArmingList|6|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserArmingList|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserArmingListCanXQ|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetInnUserArmingList|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserArmingListALL|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserArmingClassIdList|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserPackArmingListALL|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetUserPackArmingListALL|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearUserHasBuyOrUpArmclass(int user, int lvl)
   {
     String key = "getUserHasBuyOrUpArmclass|" + user + "|" + lvl;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static Arming_Bean setRndAtt(Arming_Bean ab)
   {
     int base_id = ab.getBase_id();
     int type_id = ab.getType();
     int level = ab.getLevel();
     int i;
     if ((type_id == 1) && (base_id == 2)) {
       i = rnd.nextInt(3);
     }
     switch (i) {
     case 0:
       ab.setK_feng(level);
       break;
     case 1:
       ab.setK_luan(level);
       break;
     case 2:
       ab.setK_wei(level);
     default:
       break;
       int i;
       if ((type_id == 1) && ((base_id == 3) || (base_id == 4))) {
         i = rnd.nextInt(4);
       }
       switch (i) {
       case 0:
         ab.setK_fa(level);
         break;
       case 1:
         ab.setK_yao(level);
         break;
       case 2:
         ab.setK_du(level);
         break;
       case 3:
         ab.setK_ll(level);
       default:
         break;
         int i2;
         if ((type_id == 3) && (base_id == 5)) {
           int i = rnd.nextInt(4);
           i2 = rnd.nextInt(4);
           if (i == i2) {
             i2 = (i2 + 1) % 4;
           }
 
           switch (i) {
           case 0:
             ab.setN_qx(level * 10);
             break;
           case 1:
             ab.setN_jl(level * 10);
             break;
           case 2:
             ab.setN_ll(level * 10);
             break;
           case 3:
             ab.setN_mj(level * 10);
           }
         }
         switch (i2) {
         case 0:
           ab.setN_qx(level * 10);
           break;
         case 1:
           ab.setN_jl(level * 10);
           break;
         case 2:
           ab.setN_ll(level * 10);
           break;
         case 3:
           ab.setN_mj(level * 10);
         default:
           break;
           int i2;
           if ((type_id == 2) && (base_id == 5)) {
             int i = rnd.nextInt(4);
             i2 = rnd.nextInt(4);
             if (i == i2) {
               i2 = (i2 + 1) % 4;
             }
 
             switch (i) {
             case 0:
               ab.setN_qx(level * 10);
               break;
             case 1:
               ab.setN_jl(level * 10);
               break;
             case 2:
               ab.setN_ll(level * 10);
               break;
             case 3:
               ab.setN_mj(level * 10);
             }
           }
           switch (i2) {
           case 0:
             ab.setN_qx(level * 10);
             break;
           case 1:
             ab.setN_jl(level * 10);
             break;
           case 2:
             ab.setN_ll(level * 10);
             break;
           case 3:
             ab.setN_mj(level * 10);
           default:
             break;
 
             if (type_id == 6) {
               int i = rnd.nextInt(2);
 
               switch (i) {
               case 0:
                 ab.setA_mj(level * 10);
                 break;
               case 1:
                 ab.setSp(level * 10); } 
             }break;
           }break;
         }break;
       }break;
     }
     return ab;
   }
 
   public static ArrayList<StoneBean> getUserStoneList(int user_id)
   {
     ArrayList abl = null;
     String key = "getUserStoneList|" + user_id;
     if ((abl = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       abl = ArmingDAO.getUserStoneList(user_id);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static StoneBean getStoneBeanByID(int s_id, int user_id)
   {
     StoneBean ab = null;
     String key = "SGgetStoneBeanByID|" + s_id + "|" + user_id;
     if ((ab = (StoneBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ab = ArmingDAO.getStoneBeanByID(s_id, user_id);
       FluctuantCache.getInstance().putCacheObject(key, ab);
     }
     return ab;
   }
 
   public static StoneBean getStoneBeanByType(int type, int user_id, int level)
   {
     StoneBean ab = null;
     String key = "getStoneBeanByType|" + type + "|" + user_id + "|" + level;
     if ((ab = (StoneBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ab = ArmingDAO.getStoneBeanByType(type, user_id, level);
       FluctuantCache.getInstance().putCacheObject(key, ab);
     }
     return ab;
   }
 
   public static StoneBean getStoneBeanByID(int s_id)
   {
     StoneBean ab = null;
     String key = "SGgetStoneBeanByID|" + s_id;
     if ((ab = (StoneBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ab = ArmingDAO.getStoneBeanByID(s_id);
       FluctuantCache.getInstance().putCacheObject(key, ab);
     }
     return ab;
   }
 
   public static int chuckStone(int user_id, int s_id)
   {
     int rtn = ArmingDAO.chuckStone(user_id, s_id);
     clearUserStoneBuf(user_id, s_id);
     return rtn;
   }
 
   public static ArrayList<Arming_Bean> getUserArmingListCanXQ(int user_id)
   {
     ArrayList abl = null;
     String key = "SGgetUserArmingListCanXQ|" + user_id;
     if ((abl = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       abl = ArmingDAO.getUserArmingListCanXQ(user_id);
       FluctuantCache.getInstance().putCacheObject(key, abl);
     }
     return abl;
   }
 
   public static int do_xq(Arming_Bean a_bean, StoneBean s_bean, int user_id)
   {
     synchronized (zb_xq) {
       int rtn = 0;
       s_bean = getStoneBeanByID(s_bean.getId(), user_id);
       if (s_bean != null) {
         if (ifStoneHadBeenXQ(s_bean.getId()) == 1) {
           Integer times = (Integer)xq_users.get(Integer.valueOf(user_id));
           if (times != null) {
             xq_users.put(Integer.valueOf(user_id), Integer.valueOf(times.intValue() + 1));
             if (times.intValue() >= 2)
               RoleLogic.lockRoleLogon(1000, user_id, -1, "系统自动封号." + times + "卡宝石");
           }
           else {
             xq_users.put(Integer.valueOf(user_id), Integer.valueOf(1));
           }
           ArmingDAO.delUserStone(user_id, s_bean.getId());
           return -9;
         }
 
         if (ArmingDAO.delUserStone(user_id, s_bean.getId()) == 1)
         {
           rtn = ArmingDAO.xqStone(user_id, a_bean, s_bean);
           ArmingDAO.save_stone_log(user_id, s_bean.getId(), s_bean.getLevel(), 17);
         }
         clearUserArmingBuf(user_id, a_bean.getId());
         clearUserStoneBufByUser(user_id);
         clearUserStoneBuf(user_id, s_bean.getId());
         clearUserArmingsBuf(user_id);
 
         a_bean = getArmingBeanByID(a_bean.getId());
 
         if (isKStone(s_bean.getId()) > 2)
           RoleLogic.lockRoleLogon(1000, user_id, -1, "自动封号.卡宝石.试运行,如有误封请联系技术处理,hus添加2019-8-29.");
       }
       else {
         rtn = -9;
       }
 
       return rtn;
     }
   }
 
   public static ArrayList<Arming_Bean> KF_KStone()
   {
     return ArmingDAO.KF_KStone();
   }
 
   public static int isKStone(int s_id)
   {
     int num = 0;
     String key = "isKStone|" + s_id;
     if (FluctuantCache.getInstance().getCacheObject(key) == null) {
       num = ArmingDAO.isKStone(s_id);
       if (num > 2)
         FluctuantCache.getInstance().putCacheObject(key, Integer.valueOf(num));
     }
     else {
       num = ((Integer)FluctuantCache.getInstance().getCacheObject(key)).intValue();
     }
     return num;
   }
 
   public static int delUserStone(int stone_id, int user_id)
   {
     int rtn = 0;
 
     rtn = ArmingDAO.delUserStone(user_id, stone_id);
 
     clearUserStoneBufByUser(user_id);
     clearUserStoneBuf(user_id, stone_id);
     return rtn;
   }
 
   public static int do_xk(Arming_Bean a_bean, StoneBean s_bean, int xq, int user_id)
   {
     int rtn = 0;
 
     rtn = ArmingDAO.xkStone(a_bean, s_bean, xq, user_id);
 
     ArmingDAO.update_delStone(s_bean.getId());
 
     clearUserArmingBuf(user_id, a_bean.getId());
     clearUserStoneBufByUser(user_id);
     clearUserArmingsBuf(user_id);
 
     return rtn;
   }
 
   public static StoneBean create_stone_for_user(int user_id, int type, int level, int k_type, int log_type)
   {
     StoneBean rtn = null;
 
     int i = rnd.nextInt(3);
 
     int s_id = ArmingDAO.create_stone_for_user(type, level, k_type);
 
     if (s_id > 0) {
       ArmingDAO.userAddStone(user_id, s_id);
 
       rtn = getStoneBeanByID(s_id, user_id);
 
       ArmingDAO.save_stone_log(user_id, s_id, level, log_type);
     }
 
     clearUserStoneBufByUser(user_id);
 
     return rtn;
   }
 
   public static StoneBean create_stone_for_user(int user_id, int type, int level, int log_type)
   {
     StoneBean rtn = null;
 
     int i = rnd.nextInt(3);
     int k_type = StoneBean.CAN_K[type][i];
 
     int s_id = ArmingDAO.create_stone_for_user(type, level, k_type);
 
     if (s_id > 0) {
       ArmingDAO.userAddStone(user_id, s_id);
 
       rtn = getStoneBeanByID(s_id, user_id);
 
       ArmingDAO.save_stone_log(user_id, s_id, level, log_type);
     }
 
     clearUserStoneBufByUser(user_id);
 
     return rtn;
   }
 
   public static StoneBean create_Rnd_stone_for_user(int user_id, int level, int log_type)
   {
     StoneBean rtn = null;
 
     int i = rnd.nextInt(3);
 
     int rt = rnd.nextInt(StoneBean.TYPE_NAME.length - 1) + 1;
 
     int k_type = StoneBean.CAN_K[rt][i];
 
     int s_id = ArmingDAO.create_stone_for_user(rt, level, k_type);
 
     if (s_id > 0) {
       ArmingDAO.userAddStone(user_id, s_id);
 
       rtn = getStoneBeanByID(s_id, user_id);
 
       ArmingDAO.save_stone_log(user_id, s_id, level, log_type);
     }
 
     clearUserStoneBufByUser(user_id);
 
     return rtn;
   }
 
   public static void clearUserStoneBuf(int user, int s_id)
   {
     String key = "getUserStoneList|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetStoneBeanByID|" + s_id + "|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearUserStoneBufByUser(int user)
   {
     String key = "getUserStoneList|" + user;
     FluctuantCache.getInstance().terminateCacheObject(key);
     for (int i = 1; i < 15; i++)
       for (int j = 1; j < 30; j++)
         FluctuantCache.getInstance().terminateCacheObject("getStoneBeanByType|" + i + "|" + user + "|" + j);
   }
 
   public static void updateStoneUser(int fid, int toid, int sid, int atype)
   {
     ArmingDAO.updateStoneUser(toid, sid);
 
     GoodsDAO.updateUserWeight(toid);
     GoodsDAO.updateUserWeight(fid);
     clearUserArmingsBuf(toid, atype);
     clearUserArmingBuf(toid, sid);
     clearUserArmingsBuf(fid, atype);
     clearUserArmingBuf(fid, sid);
   }
 
   public static boolean insertRoleArming(int role_id, int arming_id, int weight)
   {
     int iRet = 0;
     iRet = ArmingShopDAO.add_User_Arming(arming_id, role_id, weight);
     if (iRet <= 0)
     {
       return false;
     }
 
     clearUserArmingsBuf(role_id);
     return true;
   }
 
   public static boolean deleteRoleArming(int role_id, int arming_id)
   {
     boolean bRet = true;
     bRet = ArmingDAO.deleteRoleArming(role_id, arming_id);
     clearUserArmingsBuf(role_id);
 
     return bRet;
   }
 
   public static Armingsuit getArmingSuit(int lvl) {
     Armingsuit suit = null;
     String key = "getArmingSuit|" + lvl;
     if ((suit = (Armingsuit)PermanentCache.getInstance().getCacheObject(key)) == null) {
       suit = ArmingDAO.getArmingSuitInfo(lvl);
       PermanentCache.getInstance().putCacheObject(key, suit);
     }
     return suit;
   }
 
   public static Armingsuit getUserHasBuyOrUpArmclass(int roleid, int lvl) {
     Armingsuit suit = null;
     String key = "getUserHasBuyOrUpArmclass|" + roleid + "|" + lvl;
     if ((suit = (Armingsuit)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       suit = ArmingDAO.getUserHasBuyOrUpArmclass(roleid, lvl);
       FluctuantCache.getInstance().putCacheObject(key, suit);
     }
     return suit;
   }
 
   public static ArrayList<Arming_Bean> getArmingSuitList(int roleid, int lvl) {
     ArrayList list = new ArrayList();
     Armingsuit bean = getArmingSuit(lvl);
     Armingsuit hasarm = getUserHasBuyOrUpArmclass(roleid, lvl);
     if (bean != null) {
       Arming_Bean arming = null;
       if (bean.getBody() > 0) {
         arming = getArmingClass(bean.getBody());
         if (arming != null) {
           arming.setBody(true);
           if ((hasarm != null) && (hasarm.getBody() > 0))
             arming.setCan_up_or_buy(true);
           else {
             arming.setCan_up_or_buy(false);
           }
           list.add(arming);
         }
       }
       if (bean.getFoot() > 0) {
         arming = getArmingClass(bean.getFoot());
         if (arming != null) {
           arming.setFoot(true);
           if ((hasarm != null) && (hasarm.getFoot() > 0))
             arming.setCan_up_or_buy(true);
           else {
             arming.setCan_up_or_buy(false);
           }
           list.add(arming);
         }
       }
       if (bean.getHead() > 0) {
         arming = getArmingClass(bean.getHead());
         if (arming != null) {
           arming.setHead(true);
           if ((hasarm != null) && (hasarm.getHead() > 0))
             arming.setCan_up_or_buy(true);
           else {
             arming.setCan_up_or_buy(false);
           }
           list.add(arming);
         }
       }
       if (bean.getLeft_hand() > 0) {
         arming = getArmingClass(bean.getLeft_hand());
         if (arming != null) {
           arming.setLeft_hand(true);
           if ((hasarm != null) && (hasarm.getLeft_hand() > 0))
             arming.setCan_up_or_buy(true);
           else {
             arming.setCan_up_or_buy(false);
           }
           list.add(arming);
         }
       }
       if (bean.getNeck() > 0) {
         arming = getArmingClass(bean.getNeck());
         if (arming != null) {
           arming.setNeck(true);
           if ((hasarm != null) && (hasarm.getNeck() > 0))
             arming.setCan_up_or_buy(true);
           else {
             arming.setCan_up_or_buy(false);
           }
           list.add(arming);
         }
       }
       if (bean.getRight_hand() > 0) {
         arming = getArmingClass(bean.getRight_hand());
         if (arming != null) {
           arming.setRight_hand(true);
           if ((hasarm != null) && (hasarm.getRight_hand() > 0))
             arming.setCan_up_or_buy(true);
           else {
             arming.setCan_up_or_buy(false);
           }
           list.add(arming);
         }
 
       }
 
     }
 
     return list;
   }
 
   public static int userArmingIsSuit(int roleid)
   {
     User_Arming_Profile_Bean arming = getUserProfile(roleid);
     Arming_Bean body = getArmingBeanByID(arming.getBody());
     Arming_Bean neck = getArmingBeanByID(arming.getNeck());
     Arming_Bean head = getArmingBeanByID(arming.getHead());
     Arming_Bean left_hand = getArmingBeanByID(arming.getLeft_hand());
     Arming_Bean right_hand = getArmingBeanByID(arming.getRight_hand());
     Arming_Bean foot = getArmingBeanByID(arming.getFoot());
     boolean ff = false;
     int lvl = 0;
     if ((body != null) && (neck != null) && (head != null) && (left_hand != null) && (right_hand != null) && (foot != null) && 
       (body.getLevel() == neck.getLevel()) && (neck.getLevel() == head.getLevel()) && (head.getLevel() == foot.getLevel()) && (foot.getLevel() == left_hand.getLevel()) && 
       (left_hand.getLevel() == right_hand.getLevel())) {
       Armingsuit suit = getArmingSuit(body.getLevel() - 1);
 
       if ((suit != null) && (suit.getBody() == body.getClass_id()) && (suit.getFoot() == foot.getClass_id()) && (suit.getLeft_hand() == left_hand.getClass_id()) && 
         (suit.getRight_hand() == right_hand.getClass_id()) && (suit.getHead() == head.getClass_id()) && 
         (suit.getNeck() == neck.getClass_id())) {
         ff = true;
         lvl = body.getLevel();
       }
 
     }
 
     return lvl;
   }
 
   public static boolean userArmingIsSuit(int armid, int lvl) {
     Armingsuit suit = getArmingSuit(lvl);
     if (lvl > 4) {
       return false;
     }
     if (suit.getBody() == armid) {
       return true;
     }
     if (suit.getNeck() == armid) {
       return true;
     }
     if (suit.getFoot() == armid) {
       return true;
     }
     if (suit.getLeft_hand() == armid) {
       return true;
     }
     if (suit.getRight_hand() == armid) {
       return true;
     }
     if (suit.getHead() == armid) {
       return true;
     }
 
     return false;
   }
 
   public static boolean userArmingIsInBody(int class_id, int roleid) {
     User_Arming_Profile_Bean arming = getUserProfile(roleid);
     if (arming.getBody() == class_id) {
       return true;
     }
     if (arming.getNeck() == class_id) {
       return true;
     }
     if (arming.getFoot() == class_id) {
       return true;
     }
     if (arming.getLeft_hand() == class_id) {
       return true;
     }
     if (arming.getRight_hand() == class_id) {
       return true;
     }
     if (arming.getHead() == class_id) {
       return true;
     }
 
     return false;
   }
 
   public static Arming_Bean ArmingSuitEffect(int lvl, int roleid) {
     Arming_Bean arm = null;
     if (userArmingIsSuit(roleid) > 0) {
       arm = new Arming_Bean();
       switch (lvl) {
       case 1:
         arm.setHp(200);
         arm.setDf(200);
         break;
       case 2:
         arm.setAp(300);
         arm.setDf(200);
         break;
       case 3:
         arm.setAp(300);
         arm.setDf(200);
         arm.setR_mz(10);
         break;
       case 4:
         arm.setAp(300);
         arm.setR_mz(10);
         arm.setR_bj(10);
         break;
       case 5:
         arm.setAp(300);
         arm.setR_mz(10);
         arm.setR_bj(10);
         arm.setR_zm(10);
         break;
       }
 
     }
 
     return arm;
   }
 
   public static int ifStoneHadBeenXQ(int s_id)
   {
     Integer rtn = null;
     String key = "ifStoneHadBeenXQ|" + s_id;
     if ((rtn = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       rtn = Integer.valueOf(ArmingDAO.ifStoneHadBeenXQ(s_id));
       FluctuantCache.getInstance().putCacheObject(key, rtn);
     }
     return rtn.intValue();
   }
 
   public static void clearXQCache(int s_id)
   {
     String key = "ifStoneHadBeenXQ|" + s_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.ArmingLogic
 * JD-Core Version:    0.6.2
 */