 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.LibaoBean;
 import com.game.xiyou.bean.SkillBean;
 import com.game.xiyou.bean.TitleBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.YearBean;
 import com.game.xiyou.db.TitleDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import java.util.ArrayList;
 
 public class TitleLogic
 {
   public static byte[] rateSyn = new byte[1];
 
   public static ArrayList<TitleBean> getUserTitleList(int user_id)
   {
     return TitleDAO.getUserTitleList(user_id);
   }
 
   public static TitleBean getUserTitleByCatalog(int user_id, int catalog_id) {
     return TitleDAO.getUserTitleByCatalog(user_id, catalog_id);
   }
 
   public static TitleBean getUserRate(int user_id, UserRole role) {
     TitleBean tb = null;
     String key = "getUserRate|" + user_id;
     if ((tb = (TitleBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       tb = TitleDAO.getUserRate(user_id, role);
       FluctuantCache.getInstance().putCacheObject(key, tb);
     }
     return tb;
   }
 
   public static TitleBean getUserYearRate(int user_id, YearBean year) {
     TitleBean tb = null;
     String key = "getUserRate|" + user_id;
     if ((tb = (TitleBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       tb = TitleDAO.getUserYearRate(user_id, year);
       FluctuantCache.getInstance().putCacheObject(key, tb);
     }
     return tb;
   }
 
   public static boolean increateUserTitleForBrother(int user_id, String title) {
     if (TitleDAO.increateUserTitleForBrother(user_id, title)) {
       User.reloadUserRole(user_id);
       clearUserTitle(user_id);
       clearUserHistory(user_id);
       return true;
     }
     return false;
   }
 
   public static int getUserLvlRate(int user_id) {
     Integer lvl_r = null;
     String key = "getUserLvlRate|" + user_id;
     if ((lvl_r = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       lvl_r = TitleDAO.getUserLvlRate(user_id);
 
       FluctuantCache.getInstance().putCacheObject(key, lvl_r);
     }
     return lvl_r.intValue();
   }
 
   public static int getRateByLvl(int lvl)
   {
     Integer lvl_r = null;
     String key = "getRateByLvl|" + lvl;
     if ((lvl_r = (Integer)PermanentCache.getInstance().getCacheObject(key)) == null) {
       lvl_r = TitleDAO.getRateByLvl(lvl);
       PermanentCache.getInstance().putCacheObject(key, lvl_r);
     }
     return lvl_r.intValue();
   }
 
   public static int getRateByYear(int year) {
     Integer lvl_r = null;
     String key = "getRateByLvl|" + year;
     if ((lvl_r = (Integer)PermanentCache.getInstance().getCacheObject(key)) == null) {
       lvl_r = TitleDAO.getRateByYear(year);
       PermanentCache.getInstance().putCacheObject(key, lvl_r);
     }
     return lvl_r.intValue();
   }
 
   public static int getRateByHyd_sex0(int hyd) {
     Integer c_r = null;
     String key = "getRateByHyd_sex0|" + hyd;
     if ((c_r = (Integer)PermanentCache.getInstance().getCacheObject(key)) == null) {
       c_r = TitleDAO.getRateByHyd_sex0(hyd);
       PermanentCache.getInstance().putCacheObject(key, c_r);
     }
     return c_r.intValue();
   }
 
   public static int getRateByCF_W(int money) {
     Integer c_r = null;
     String key = "getRateByCF_W|" + money;
     if ((c_r = (Integer)PermanentCache.getInstance().getCacheObject(key)) == null) {
       c_r = TitleDAO.getRateByCF_W(money);
       PermanentCache.getInstance().putCacheObject(key, c_r);
     }
     return c_r.intValue();
   }
 
   public static ArrayList<CortegeBean> getUserCortegeRate(int type)
   {
     synchronized (rateSyn) {
       ArrayList list = null;
       String key = "getUserCortegeRate|" + type;
       if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
         list = TitleDAO.getUserCortegeRate(type);
         PermanentCache.getInstance().putCacheObject(key, list);
       }
       return list;
     }
   }
 
   public static ArrayList<UserRole> getUserKangXingRate(int type) {
     ArrayList list = null;
     String key = "getUserKangXingRate|" + type;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = TitleDAO.getUserKangXingRate(type);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
   public static ArrayList<UserRole> getUserJapanRate(int type) {
     ArrayList list = null;
     String key = "getUserJapanRate|" + type;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = TitleDAO.getUserJapanRate(type);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static CortegeBean getUserCortegeRatePos(int user_id) {
     CortegeBean bean = null;
     String key = "getUserCortegeRatePos|" + user_id;
     if ((bean = (CortegeBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = TitleDAO.getUserCortegeRatePos(user_id);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static boolean haveTitle(int user_id, int title_id) {
     return TitleDAO.haveTitle(user_id, title_id);
   }
 
   public static ArrayList<LibaoBean> getLibaoRate(int user_id) {
     return TitleDAO.getLibaoRate(user_id);
   }
 
   public static LibaoBean getUserLibao(int user_id, int lvl) {
     return TitleDAO.getUserLibao(user_id, lvl);
   }
 
   public static LibaoBean getUserYueBing(int user_id, int lvl) {
     return TitleDAO.getUserYueBing(user_id, lvl);
   }
 
   public static String getUserYueBingBonus(int user_id, int type, int lvl) {
     return TitleDAO.getUserYueBingBonus(user_id, type, lvl);
   }
   public static String useGuaGuaKa(int user_id) {
     return TitleDAO.useGuaGuaKa(user_id);
   }
 
   public static String getFirstBonus(int user_id, int type)
   {
     if (SanGuoUtil.isTK()) {
       return TitleDAO.getFirstBonus_TK(user_id, type);
     }
     return TitleDAO.getFirstBonus(user_id, type);
   }
 
   public static String getPayBonus(int user_id, int type)
   {
     if (SanGuoUtil.isTK()) {
       return TitleDAO.getPayBonus_TK(user_id, type);
     }
     return TitleDAO.getPayBonus(user_id, type);
   }
 
   public static String getLibaoBonus(int user_id, int lvl, int type)
   {
     return TitleDAO.getLibaoBonus(user_id, lvl, type);
   }
 
   public static ArrayList<UserRole> getUserRateListByLvl() {
     ArrayList list = null;
     String key = "getUserRateListByLvl|";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = TitleDAO.getUserRateListByLvl();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<UserRole> getUserRateList(int type) {
     ArrayList list = null;
     String key = "getUserRateList|" + type;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = TitleDAO.getUserRateList(type);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static String getTitleName(int title_id) {
     String str = new String();
     String key = "getTitleName|" + title_id;
     if ((str = (String)PermanentCache.getInstance().getCacheObject(key)) == null) {
       str = TitleDAO.getTitleName(title_id);
       PermanentCache.getInstance().putCacheObject(key, str);
     }
     return str;
   }
 
   public static ArrayList<HistoryBean> getUserHistoryList(int user_id) {
     ArrayList list = null;
     String key = "getUserHistoryList|" + user_id;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = TitleDAO.getUserHistoryList(user_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static boolean increateUserTitleForReligion(int user_id, String title) {
     if (TitleDAO.increateUserTitleForReligion(user_id, title)) {
       User.reloadUserRole(user_id);
       clearUserTitle(user_id);
       clearUserHistory(user_id);
       return true;
     }
     return false;
   }
 
   public static boolean increateUserTitleForReligionNormal(int user_id, String title) {
     if (TitleDAO.increateUserTitleForReligionNormal(user_id, title)) {
       User.reloadUserRole(user_id);
       clearUserTitle(user_id);
       clearUserHistory(user_id);
       return true;
     }
     return false;
   }
 
   public static boolean deleteUserTitle(int user_id, int title_id) {
     if (TitleDAO.deleteUserTitleForReligion(user_id, title_id)) {
       User.reloadUserRole(user_id);
       clearUserTitle(user_id);
       return true;
     }
     return false;
   }
 
   public static boolean increateUserTitle(int user_id, int title_id)
   {
     if (TitleDAO.increateUserTitle(user_id, title_id)) {
       User.reloadUserRole(user_id);
       clearUserTitle(user_id);
       clearUserHistory(user_id);
       return true;
     }
     return false;
   }
 
   public static boolean addUserYear(int user_id, int type, int year)
   {
     TitleDAO.addUserYear(user_id, type, year);
     return true;
   }
 
   public static YearBean getUserYear(int user_id, int type, int year) {
     YearBean yb = TitleDAO.getUserYear(user_id);
     return yb;
   }
 
   public static ArrayList<YearBean> getUserYearList()
   {
     ArrayList list = null;
     String key = "getUserYearList|1";
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = TitleDAO.getUserYearList();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static YearBean getUserYear(int roleid)
   {
     YearBean bean = null;
     String key = "getUserYear|" + roleid;
     if ((bean = (YearBean)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = TitleDAO.getUserYear1(roleid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static boolean checkUserYear(int user_id, int year)
   {
     TitleBean tb = getUserTitleByCatalog(user_id, 1);
     if (tb == null) return false;
     int roletype = 1;
     if ((tb.getId() > 13) && (tb.getId() < 27)) roletype = 2;
     if (tb.getId() >= 27) roletype = 3;
     if (getTitleIdByYear(roletype, year) > tb.getId()) {
       increateUserTitle(user_id, getTitleIdByYear(roletype, year));
     }
     return true;
   }
 
   public static boolean changeUserTitle(int user_id, int title_id)
   {
     if (TitleDAO.changeUserTitle(user_id, title_id)) {
       User.reloadUserRole(user_id);
       clearUserTitle(user_id);
       return true;
     }
     return false;
   }
 
   public static boolean emptyUserTitle(int user_id, int title_id)
   {
     if (TitleDAO.emptyUserTitle(user_id, title_id)) {
       User.reloadUserRole(user_id);
       clearUserTitle(user_id);
       return true;
     }
     return false;
   }
 
   public static boolean increateUserHistory(int user_id, int type, String history)
   {
     if (TitleDAO.increateUserHistory(user_id, type, history)) {
       clearUserHistory(user_id);
       return true;
     }
     return false;
   }
 
   public static void clearUserTitle(int user_id)
   {
     String key = "getUserRate|" + user_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
     key = "getUserLvlRate|" + user_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearUserHistory(int user_id)
   {
     String key = "getUserHistoryList|" + user_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clearUserCortegeRate() {
     String key = "getUserCortegeRate|1";
     PermanentCache.getInstance().terminateCacheObject(key);
     key = "getUserYearList|1";
     PermanentCache.getInstance().terminateCacheObject(key);
   }
 
   public static String updateUserSkillForTeach(int user_id, int skillid)
   {
     String str = TitleDAO.updateUserSkillForTeach(user_id, skillid);
     SkillLogic.terminateSGgetUserSkillCache(user_id, skillid);
     return str;
   }
 
   public static String updateCortegeSkillForTeach(int user_id, int cortege_id, int skillid) {
     String str = TitleDAO.updateCortegeSkillForTeach(user_id, cortege_id, skillid);
     SkillLogic.terminateCortegeBySkillLid(cortege_id, skillid);
     return str;
   }
 
   public static ArrayList<SkillBean> getUserSkillForTeach(int user_id, int level)
   {
     ArrayList list = null;
 
     list = TitleDAO.getUserSkillForTeach(user_id, level);
 
     return list;
   }
 
   public static void clearUserSkillForTeach(int user_id, int level) {
     String key = "getUserSkillForTeach|" + user_id + "|" + level;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int getTitleIdByYear(int roletype, int year)
   {
     int titleid = 1;
     roletype %= 10;
     if ((year >= 60) && (year < 100)) {
       if (roletype == 1) titleid = 1;
       if (roletype == 2) titleid = 14;
       if (roletype == 3) titleid = 27;
     }
     else if ((year >= 100) && (year < 300)) {
       if (roletype == 1) titleid = 2;
       if (roletype == 2) titleid = 15;
       if (roletype == 3) titleid = 28;
     }
     else if ((year >= 300) && (year < 1000)) {
       if (roletype == 1) titleid = 3;
       if (roletype == 2) titleid = 16;
       if (roletype == 3) titleid = 29;
 
     }
     else if ((year >= 1000) && (year < 2000)) {
       if (roletype == 1) titleid = 4;
       if (roletype == 2) titleid = 17;
       if (roletype == 3) titleid = 30;
 
     }
     else if ((year >= 2000) && (year < 3000)) {
       if (roletype == 1) titleid = 5;
       if (roletype == 2) titleid = 18;
       if (roletype == 3) titleid = 31;
 
     }
     else if ((year >= 3000) && (year < 4000)) {
       if (roletype == 1) titleid = 6;
       if (roletype == 2) titleid = 19;
       if (roletype == 3) titleid = 32;
 
     }
     else if ((year >= 4000) && (year < 5000)) {
       if (roletype == 1) titleid = 7;
       if (roletype == 2) titleid = 20;
       if (roletype == 3) titleid = 33;
 
     }
     else if ((year >= 5000) && (year < 6000)) {
       if (roletype == 1) titleid = 8;
       if (roletype == 2) titleid = 21;
       if (roletype == 3) titleid = 34;
 
     }
     else if ((year >= 6000) && (year < 7000)) {
       if (roletype == 1) titleid = 9;
       if (roletype == 2) titleid = 22;
       if (roletype == 3) titleid = 35;
 
     }
     else if ((year >= 7000) && (year < 8000)) {
       if (roletype == 1) titleid = 10;
       if (roletype == 2) titleid = 23;
       if (roletype == 3) titleid = 36;
 
     }
     else if ((year >= 8000) && (year < 9000)) {
       if (roletype == 1) titleid = 11;
       if (roletype == 2) titleid = 24;
       if (roletype == 3) titleid = 37;
 
     }
     else if ((year >= 9000) && (year < 9999)) {
       if (roletype == 1) titleid = 12;
       if (roletype == 2) titleid = 25;
       if (roletype == 3) titleid = 38; 
     }
     else
     {
       if (roletype == 1) titleid = 13;
       if (roletype == 2) titleid = 26;
       if (roletype == 3) titleid = 39;
     }
 
     return titleid;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.TitleLogic
 * JD-Core Version:    0.6.2
 */