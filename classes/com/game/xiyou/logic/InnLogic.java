 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.BindPhoneRole;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.HouseBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.PhoneBdLogs;
 import com.game.xiyou.bean.SiteArea;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.WorldMapBean;
 import com.game.xiyou.db.InnDAO;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class InnLogic
 {
   public static Hashtable<Integer, String> siteDescr = new Hashtable();
 
   private static String syn_jc = "";
 
   public static ArrayList<MyGoodsBean> getInnUserGoodsList(int userid, int type)
   {
     return InnDAO.getInnUserGoodsList(userid, type);
   }
   public static ArrayList<MyGoodsBean> getHomeGoodsList(int home_id, int type) {
     return InnDAO.getHomeGoodsList(home_id, type);
   }
 
   public static ArrayList<SiteArea> getAreaList(int areaid) {
     ArrayList list = null;
     String key = "getAreaList|" + areaid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = InnDAO.getSiteAreaList(areaid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static SiteArea getTargetSite(int areaid) {
     SiteArea bean = null;
     String key = "getRelateAreaList|" + areaid;
     if ((bean = (SiteArea)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = InnDAO.getTargetSite(areaid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static ArrayList<SiteBean> getSiteListByArea(int siteid)
   {
     ArrayList list = null;
     String key = "getSiteListByArea|" + siteid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = InnDAO.getSiteListByArea(siteid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static HouseBean getUserHouse(int user_id, int city_id) {
     HouseBean hb = null;
     String key = "getUserHouse|" + user_id + "|" + city_id;
     if ((hb = (HouseBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       hb = InnDAO.getUserHouse(user_id, city_id);
       if (hb == null) {
         hb = new HouseBean();
         hb.setId(-1000);
       }
       FluctuantCache.getInstance().putCacheObject(key, hb);
     }
     if ((hb != null) && (hb.getId() == -1000)) {
       return null;
     }
     return hb;
   }
 
   public static HouseBean getUserHouse(int user_id) {
     HouseBean hb = null;
     String key = "getUserHouse|" + user_id;
     if ((hb = (HouseBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       hb = InnDAO.getUserHouse(user_id);
       FluctuantCache.getInstance().putCacheObject(key, hb);
     }
 
     return hb;
   }
   public static HouseBean getHouseInfo(int home_id) {
     HouseBean hb = null;
     String key = "getHouseInfo|" + home_id;
     if ((hb = (HouseBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       hb = InnDAO.getHouseInfo(home_id);
       FluctuantCache.getInstance().putCacheObject(key, hb);
     }
     return hb;
   }
   public static ArrayList<WorldMapBean> getWorldMapInfo(int areaid) {
     ArrayList list = null;
     String key = "getWorldMapInfo|" + areaid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = InnDAO.getWorldMapInfo(areaid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
   public static String getWorldMapdesc(int siteid) {
     String str = null;
     String key = "getWorldMapdesc|" + siteid;
     if ((str = (String)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       str = InnDAO.getWorldMapdesc(siteid);
       FluctuantCache.getInstance().putCacheObject(key, str);
     }
     return str;
   }
   public static String[] getDistrictID(int siteid) {
     String[] str = new String[2];
     String key = "getDistrictID|" + siteid;
     if ((String[])FluctuantCache.getInstance().getCacheObject(key) == null) {
       str = InnDAO.getDistrictID(siteid);
       FluctuantCache.getInstance().putCacheObject(key, str);
     } else {
       str = (String[])FluctuantCache.getInstance().getCacheObject(key);
     }
     return str;
   }
 
   public static int buyHouse(int user_id, int city_id) {
     int ret = 0;
     if (SanGuoUtil.SYS_IS_BUSY) return 100;
 
     ret = InnDAO.buyHouse(city_id, user_id);
     clearUserHouseBuf(user_id, city_id);
     return ret;
   }
 
   public static int useHouse(int city_id, int home_id, int onwer_id, int user_id, String sid) {
     int ret = 0;
 
     ret = InnDAO.useHouse(home_id, user_id, sid);
     clearHouseBuf(home_id);
     clearUserHouseBuf(user_id, city_id);
     clearUserHouseBuf(onwer_id, city_id);
     return ret;
   }
 
   public static int upgradeHouse(int user_id, int city_id) {
     int ret = 0;
     if (SanGuoUtil.SYS_IS_BUSY) return 100;
 
     ret = InnDAO.upgradeHouse(city_id, user_id);
     clearUserHouseBuf(user_id, city_id);
     return ret;
   }
 
   public static int getCityHouseNum(int city_id) {
     return InnDAO.getCityHouseNum(city_id);
   }
 
   public static int saleHouse(int user_id, int city_id) {
     int ret = 0;
     ret = InnDAO.saleHouse(city_id, user_id);
     clearUserHouseBuf(user_id, city_id);
     return ret;
   }
   public static ArrayList<CortegeBean> getPlayerCortege(int user_id, int state) {
     ArrayList list = null;
     list = InnDAO.getPlayerCortege(user_id, state);
     return list;
   }
   public static ArrayList<CortegeBean> getPlayerSkillCortege(int user_id, int state) {
     ArrayList list = null;
     list = InnDAO.getPlayerSkillCortege(user_id, state);
     return list;
   }
   public static ArrayList<CortegeBean> getPlayerZhuanZhiCortege(int user_id, int state) {
     ArrayList list = null;
     list = InnDAO.getPlayerZhuanZhiCortege(user_id, state);
     return list;
   }
   public static ArrayList<CortegeBean> getPlayerCortege(int user_id, int state, int pos) {
     ArrayList list = null;
     list = InnDAO.getPlayerCortege(user_id, state, pos);
     return list;
   }
 
   public static int updateCortegeState(int id, int state, int user_id) {
     if (SanGuoUtil.SYS_IS_BUSY) return 100;
     CortegeBean bean = CortegeLogic.getMyCortege(user_id, id);
     if (bean == null) {
       return 0;
     }
     int ret = InnDAO.updateCortegeState(id, state);
     CortegeLogic.terminateCortegeList(user_id);
     return ret;
   }
 
   public static int updateInnUserGoods(int user_id, int goodsid, int count, int type, String sid, int is_bd)
   {
     synchronized (syn_jc) {
       if (SanGuoUtil.SYS_IS_BUSY)
         return 100;
       Session ses = Session.getSession(sid);
       long lastacttime = 0L;
       try {
         lastacttime = ((Long)ses.getAttribute("inntimestamp")).longValue(); } catch (Exception localException) {
       }
       if (System.currentTimeMillis() - lastacttime > 5000L) {
         ses.setAttribute("inntimestamp", Long.valueOf(System.currentTimeMillis()));
         int siteid = User.getUserCurSiteId(sid);
         return InnDAO.updateInnUserGoods(user_id, goodsid, count, type, siteid, is_bd);
       }
       return 101;
     }
   }
 
   public static int updateHomeUserGoods(int user_id, int home_id, int goodsid, int count, int type, String sid)
   {
     if (SanGuoUtil.SYS_IS_BUSY)
       return 100;
     Session ses = Session.getSession(sid);
     long lastacttime = 0L;
     try {
       lastacttime = ((Long)ses.getAttribute("inntimestamp")).longValue(); } catch (Exception localException) {
     }
     if (System.currentTimeMillis() - lastacttime > 5000L) {
       ses.setAttribute("inntimestamp", Long.valueOf(System.currentTimeMillis()));
       return InnDAO.updateHomeUserGoods(user_id, home_id, goodsid, count, type);
     }
     return 101;
   }
 
   public static void clearUserHouseBuf(int user_id, int city_id)
   {
     String key = "getUserHouse|" + user_id + "|" + city_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "getUserHouse|" + user_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
   public static void clearHouseBuf(int home_id) {
     String key = "getHouseInfo|" + home_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static String getSiteDescr(int siteid) {
     String descr = "";
     if ((siteDescr == null) || (siteDescr.size() == 0)) {
       siteDescr = InnDAO.getSiteDescr();
       if (siteDescr.get(Integer.valueOf(siteid)) == null)
         descr = "";
       else {
         descr = (String)siteDescr.get(Integer.valueOf(siteid));
       }
     }
     else if (siteDescr.get(Integer.valueOf(siteid)) == null) {
       descr = "";
     } else {
       descr = (String)siteDescr.get(Integer.valueOf(siteid));
     }
 
     return descr;
   }
 
   public static int updateInnUserGoods_Pick(int user_id, int goodsid, int count, int type)
   {
     return InnDAO.updateInnUserGoods_Pick(user_id, goodsid, count, type);
   }
 
   public static int reBackMailToUserInn(int user_id, int goodsid, int count, int type)
   {
     return InnDAO.reBackMailToUserInn(user_id, goodsid, count, type);
   }
 
   public static BindPhoneRole getBingingPhoneInfo(long skyId)
   {
     BindPhoneRole bean = null;
     String key = "getBingingPhoneInfo|" + skyId;
     if ((bean = (BindPhoneRole)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       bean = InnDAO.getBingingPhoneInfo(skyId);
       FluctuantCache.getInstance().getCacheObject(key);
     }
     return bean;
   }
 
   public static boolean toCompareValidation(BindPhoneRole bean, long skyId, String vaStr)
   {
     if ((bean != null) && (bean.getState() != 0) && 
       (bean.getValidation().equals(vaStr))) {
       boolean rtn = updateValidationState(skyId, 0);
       if (rtn) {
         return true;
       }
     }
 
     return false;
   }
   public static boolean updateValidationState(long skyId, int type) {
     clearBingingPhoneInfoCache(skyId);
     return InnDAO.updateValidationState(skyId, type);
   }
   public static void clearBingingPhoneInfoCache(long skyId) {
     String key = "getBingingPhoneInfo|" + skyId;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void updatephonelog(long skyid, String phone, int state) {
     InnDAO.updatephonelog(skyid, phone, state);
   }
 
   public static boolean deleteRolePhoneBinging(long skyId) {
     return InnDAO.deleteRolePhoneBinging(skyId);
   }
 
   public static boolean sendValidationMes(long skyId, int state, String phone, String password)
   {
     String validation = getValidation();
     String message = "";
     if (!password.equals(""))
       message = "您好！您的密码保护答案是" + password;
     else {
       switch (state) {
       case 1:
         message = "您好！您的验证码是" + validation + "，请到游戏里输入验证码完成首次有奖手机绑定";
         break;
       case 2:
         message = "您好！您的验证码是" + validation + "，请到游戏里输入验证码完成解除手机绑定";
         break;
       case 3:
         message = "您好！您的验证码是" + validation + "，请到游戏里输入验证码完成手机绑定";
         break;
       case 4:
         message = "您好！您的验证码是" + validation + "，请到游戏里输入验证码获取密码保护答案";
         break;
       case 5:
         message = "您好！您的验证码是" + validation + "，请到游戏里输入验证码进行修改密码";
         break;
       default:
         message = "";
       }
 
     }
 
     if ((!message.equals("")) && (phone != null) && (!phone.equals("")) && 
       (updatePhoneBDState(skyId, validation, state)) && (insertSendSms(message, phone) == 1)) {
       return true;
     }
 
     return false;
   }
 
   public static boolean updatePhoneBDState(long skyId, String validation, int type)
   {
     return InnDAO.updatePhoneBDState(skyId, validation, type);
   }
 
   public static String getValidation()
   {
     String a = new Random().nextInt(10);
     String b = new Random().nextInt(10);
     String c = new Random().nextInt(10);
     String d = new Random().nextInt(10);
     return a + b + c + d;
   }
 
   public static String getValidation2() {
     String a = new Random().nextInt(10);
     String b = new Random().nextInt(10);
     String c = new Random().nextInt(10);
     String d = new Random().nextInt(10);
     String e = new Random().nextInt(10);
     String f = new Random().nextInt(10);
     return a + b + c + d + e + f;
   }
 
   public static boolean isBdPhone(String phone) {
     return InnDAO.isBdPhone(phone);
   }
 
   public static boolean hasBingPhonelog(long skyId, String phone) {
     return InnDAO.hasBingPhonelog(skyId, phone);
   }
 
   public static int insertRolePhone(long skyId, String phone, String validation, int state, int statelog)
   {
     clearhasBindPhoneCache(skyId);
     clearBingingPhoneInfoCache(skyId);
     return InnDAO.insertRolePhone(skyId, phone, validation, state, statelog);
   }
   public static void clearhasBindPhoneCache(long skyId) {
     String key = "hasBingPhone|" + skyId;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int updateRoleTlzState(int roleid, int state, int type)
   {
     clearRoleTlzState(roleid);
     return InnDAO.updateRoleTlzState(roleid, state, type);
   }
 
   public static int updateShowOtherRoleHorseState(int roleid, int state)
   {
     clearRoleShowPlayerHorseState(roleid);
     return InnDAO.updateShowOtherRoleHorseState(roleid, state);
   }
 
   public static void clearRoleTlzState(int roleid)
   {
     String key = "getRoleTlzState|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearRoleShowPlayerHorseState(int roleid)
   {
     String key = "getRoleShowPlayerHorseState|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
   public static int[] getRoleShowPlayerHorseState(int roleid) {
     int[] inte = (int[])null;
     String key = "getRoleShowPlayerHorseState|" + roleid;
     if ((inte = (int[])FluctuantCache.getInstance().getCacheObject(key)) == null) {
       inte = InnDAO.getRoleShowPlayerHorseState(roleid);
       if (inte.length == 0) {
         inte[0] = 0;
         inte[1] = 1;
       }
       FluctuantCache.getInstance().putCacheObject(key, inte);
     }
     return inte;
   }
 
   public static int[] getRoleTlzState(int roleid)
   {
     int[] inte = (int[])null;
     String key = "getRoleTlzState|" + roleid;
     if ((inte = (int[])FluctuantCache.getInstance().getCacheObject(key)) == null) {
       inte = InnDAO.getRoleTlzState(roleid);
       if (inte.length == 0) {
         inte[0] = 0;
         inte[1] = 1;
       }
       FluctuantCache.getInstance().putCacheObject(key, inte);
     }
     return inte;
   }
 
   public static ArrayList<PhoneBdLogs> getBingingPhoneLogs(long skyid) {
     return InnDAO.getBingingPhoneLogs(skyid);
   }
 
   public static int insertSendSms(String message, String phone)
   {
     int num = 0;
     if (SanGuoUtil.sendPhone.get(phone) != null) {
       num = ((Integer)SanGuoUtil.sendPhone.get(phone)).intValue();
       if (num > 10) {
         return -99;
       }
     }
     int rtn = InnDAO.insertSendSms(message, phone);
     if (rtn == 1) {
       SanGuoUtil.sendPhone.put(phone, Integer.valueOf(++num));
       return 1;
     }
     return 0;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.InnLogic
 * JD-Core Version:    0.6.2
 */