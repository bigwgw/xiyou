 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ArmingIncAttValueTemp;
 import com.game.xiyou.bean.FightPowerBean;
 import com.game.xiyou.bean.LockRoleBean;
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.TransFormSkillBean;
 import com.game.xiyou.bean.UC_date;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSetting;
 import com.game.xiyou.bean.WeiXinTokenBean;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.db.MTK_TransformDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import com.sjgo5.forum.Util;
 import com.sjgo5.forum.bean.UserBean;
 import java.util.ArrayList;
 import java.util.Date;
 
 public class RoleLogic
 {
   private static String syn_tlz = "";
 
   public static int getRoleUpLvlAttpoint(int roleid, int curLvlAttpoint)
   {
     return RoleDAO.getRoleUpLvlAttpoint(roleid, curLvlAttpoint);
   }
 
   public static boolean updateMenuItem(int roleid, int menu_itme1, int menu_itme2) {
     return RoleDAO.updateMenuItem(roleid, menu_itme1, menu_itme2);
   }
 
   public static boolean updateFightShowMode(int roleid, int fightshowmode) {
     return RoleDAO.updateFightShowMode(roleid, fightshowmode);
   }
 
   public static boolean updateShowImgMode(int roleid, int showimgmode) {
     return RoleDAO.updateShowImgMode(roleid, showimgmode);
   }
 
   public static boolean updateShowHelpMode(int roleid, int showhelpmode)
   {
     return RoleDAO.updateShowHelpMode(roleid, showhelpmode);
   }
 
   public static boolean insertUserSetting(int roleid, int showimgmode, int fightshowmode, int menu_itme1, int menu_itme2, int menu_itme3)
   {
     return RoleDAO.insertUserSetting(roleid, showimgmode, fightshowmode, menu_itme1, menu_itme2, menu_itme3);
   }
 
   public static UserSetting getUserSetting(int roleid) {
     UserSetting bean = RoleDAO.getUserSetting(roleid);
     if (bean == null) {
       insertUserSetting(roleid, 0, 0, 1, 2, 3);
       bean = new UserSetting();
       bean.setFightshowmode(0);
       bean.setShowimgmode(0);
       bean.setShowhelpmode(1);
       bean.setMenu_item1(1);
       bean.setMenu_item2(2);
       bean.setMenu_item3(3);
     }
     return bean;
   }
 
   public static int getUserBankMoney(int uid)
   {
     return RoleDAO.getUserBankMoney(uid);
   }
 
   public static boolean bankSaveGoldLogs(int userid, int money) {
     return RoleDAO.insertBankLogs(userid, money, 0);
   }
 
   public static boolean bankTakeGoldLogs(int userid, int money) {
     return RoleDAO.insertBankLogs(userid, money, 1);
   }
 
   public static boolean updateLockState(int gm_id, int id, int roleid, String unlockinfo)
   {
     FluctuantCache.getInstance().terminateCacheObject("getLockRoleBean|" + roleid);
     return RoleDAO.updateLockState(gm_id, id, unlockinfo);
   }
 
   public static String getUserLoginTime(int id) {
     return RoleDAO.getUserLoginTime(id);
   }
 
   public static UserBean getUserBeanByIdFrom186(int id) {
     UserBean bean = null;
     String key = "getUserBeanByIdFrom186|" + id;
     if ((bean = (UserBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = RoleDAO.getUserBeanByIdFrom186(id);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static UserBean getUserBeanByMerFrom186(int id) {
     UserBean bean = null;
     String key = "getUserBeanByMerFrom186|" + id;
     if ((bean = (UserBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = RoleDAO.getUserBeanByMerFrom186(id);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static void updateLockState() {
     ArrayList list = RoleDAO.getLockTimeEnd();
     for (LockRoleBean bean : list) {
       FluctuantCache.getInstance().terminateCacheObject("getLockRoleBean|" + bean.getLockroleid());
     }
     RoleDAO.updateLockState();
   }
 
   public static ArrayList<LockRoleBean> getLockRoleBean(int roleid)
   {
     ArrayList list = null;
     String key = "getLockRoleBean|" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = RoleDAO.getLockRoleBean(roleid, 0);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static boolean allowChat(int roleid)
   {
     ArrayList list = getLockRoleBean(roleid);
     for (LockRoleBean bean : list) {
       if (bean.getType() == 2) {
         return false;
       }
     }
     return true;
   }
 
   public static LockRoleBean getLockChatInfo(int roleid) {
     ArrayList list = getLockRoleBean(roleid);
     for (LockRoleBean bean : list) {
       if (bean.getType() == 2) {
         return bean;
       }
     }
     return null;
   }
 
   public static LockRoleBean getLockLogonInfo(int roleid) {
     ArrayList list = getLockRoleBean(roleid);
     for (LockRoleBean bean : list) {
       if (bean.getType() == 1) {
         return bean;
       }
     }
     return null;
   }
 
   public static boolean isDelete(int roleid)
   {
     ArrayList list = getLockRoleBean(roleid);
     for (LockRoleBean bean : list) {
       if (bean.getType() == 5) {
         return true;
       }
     }
     return false;
   }
 
   public static boolean allowLogon(int roleid)
   {
     ArrayList list = getLockRoleBean(roleid);
     for (LockRoleBean bean : list) {
       if (bean.getType() == 1) {
         return false;
       }
     }
     return true;
   }
 
   public static boolean allowFight(int roleid)
   {
     ArrayList list = getLockRoleBean(roleid);
     for (LockRoleBean bean : list) {
       if (bean.getType() == 3) {
         return false;
       }
     }
     return true;
   }
 
   public static LockRoleBean getLockFightInfo(int roleid)
   {
     ArrayList list = getLockRoleBean(roleid);
     for (LockRoleBean bean : list) {
       if (bean.getType() == 3) {
         return bean;
       }
     }
     return null;
   }
 
   public static String getLockEndTime(Date lockDate, int lockminute) {
     return SanGuoUtil.getLeavingTime(Util.formatTime(lockDate.getTime() + lockminute * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));
   }
 
   public static void deleteRole(int lockroleid, String lockinfo)
   {
     FluctuantCache.getInstance().terminateCacheObject("getLockRoleBean|" + lockroleid);
     Session ses = Session.getSession(lockroleid);
     if (ses != null) {
       User.clearRoleCacheUserOffLine(ses);
       ses.removeAttribute(SanGuoUtil.USER_MANAGER);
     }
     if (!RoleDAO.updateLockUserMinute(lockroleid, 5, -1))
       RoleDAO.insertLockUser(1000, lockroleid, 5, -1, lockinfo);
   }
 
   public static void lockRoleLogon(int oplockroleid, int lockroleid, int time, String lockinfo)
   {
     FluctuantCache.getInstance().terminateCacheObject("getLockRoleBean|" + lockroleid);
     Session ses = Session.getSession(lockroleid);
     if (ses != null) {
       User.clearRoleCacheUserOffLine(ses);
       ses.removeAttribute(SanGuoUtil.USER_MANAGER);
     }
     if (!RoleDAO.updateLockUserMinute(lockroleid, 1, time))
       RoleDAO.insertLockUser(oplockroleid, lockroleid, 1, time, lockinfo);
   }
 
   public static void lockRoleFight(int oplockroleid, int lockroleid, int time, String lockinfo)
   {
     FluctuantCache.getInstance().terminateCacheObject("getLockRoleBean|" + lockroleid);
     if (!RoleDAO.updateLockUserMinute(lockroleid, 3, time))
       RoleDAO.insertLockUser(oplockroleid, lockroleid, 3, time, lockinfo);
   }
 
   public static boolean lockRoleChat(int oplockroleid, int lockroleid, int time, String lockinfo)
   {
     FluctuantCache.getInstance().terminateCacheObject("getLockRoleBean|" + lockroleid);
     return RoleDAO.insertLockUser(oplockroleid, lockroleid, 2, time, lockinfo);
   }
 
   public static boolean isMyBlackList(int myid, int roleid) {
     ArrayList list = getPlayerBlackList(myid);
     for (Integer id : list) {
       if (id.intValue() == roleid) {
         return true;
       }
     }
     return false;
   }
 
   public static boolean deleteUserBlack(int roleid, int blackid) {
     FluctuantCache.getInstance().terminateCacheObject("getPlayerBlackList|" + roleid);
     return RoleDAO.deleteUserBlack(roleid, blackid);
   }
 
   public static boolean insertUserBlack(int roleid, int blackid) {
     FluctuantCache.getInstance().terminateCacheObject("getPlayerBlackList|" + roleid);
     return RoleDAO.insertUserBlack(roleid, blackid);
   }
 
   public static ArrayList<Integer> getPlayerBlackList(int roleid) {
     ArrayList list = null;
     String key = "getPlayerBlackList|" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = RoleDAO.getPlayerBlackList(roleid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static boolean insertDLUser(int dluserid, String username) {
     return RoleDAO.insertDLUser(dluserid, username);
   }
 
   public static boolean insertMerchantUser(String username, int cid) {
     return RoleDAO.insertMerchantUser(username, cid, 0, "");
   }
 
   public static boolean insertMerchantUser(String username, int cid, int mem)
   {
     return RoleDAO.insertMerchantUser(username, cid, mem, "");
   }
 
   public static boolean insertMerchantUserForJava(String username, int cid, int mem, String ip) {
     return RoleDAO.insertMerchantUser(username, cid, mem, ip);
   }
 
   public static boolean insertuserUCsid(UC_date date, int userid) {
     return RoleDAO.insertuserUCsid(date, userid);
   }
 
   public static boolean updateuserUCsid(UC_date date, int userid) {
     return RoleDAO.updateuserUCsid(date, userid);
   }
 
   public static UC_date selectUCsid(int userid) {
     return RoleDAO.selectUCsid(userid);
   }
 
   public static int getUserIdFromMainServerByMerchantUser(String merchantUser, int cid) {
     return RoleDAO.getUserIdFromMainServerByMerchantUser(merchantUser, cid);
   }
 
   public static UserBean merchantUserLogic(String userid, int cid) {
     return RoleDAO.merchantUserLogic(userid, cid);
   }
 
   public static UserBean userDlLogic(int userid) {
     return RoleDAO.userDlLogic(userid);
   }
 
   public static boolean update186UserffState2for1(int userid_186) {
     return RoleDAO.update186UserffState2for1(userid_186);
   }
 
   public static boolean update186UserffState0for2(int userid_186) {
     return RoleDAO.update186UserffState0for2(userid_186);
   }
 
   public static boolean updateUserffState(int userid) {
     return RoleDAO.updateUserffState(userid);
   }
 
   public static boolean updateBCstate(int userid, int bcroleid, int bcmoney) {
     return RoleDAO.updateBCstate(userid, bcroleid, bcmoney);
   }
 
   public static ArrayList<UserRole> getNCUserAllRole(int user_id) {
     return RoleDAO.getNCUserAllRole(user_id);
   }
 
   public static ArrayList<UserRole> getUserAllRole(int user_id) {
     return RoleDAO.getUserAllRole(user_id);
   }
 
   public static ArrayList<Integer> getRoleName(ArrayList<UserRole> list) {
     ArrayList listNames = new ArrayList();
     for (UserRole roles : list) {
       int id = RoleDAO.getRoleNameCount(roles.getId());
       listNames.add(Integer.valueOf(id));
     }
     return listNames;
   }
 
   public static String getUserSite(int user_id) {
     return RoleDAO.getUserSite(user_id);
   }
 
   public static void updateUserLastInfo(int userid, int role, int online) {
     if (!RoleDAO.updateUserLastInfo(userid, role, online))
       RoleDAO.insertUserLastRole(userid, role, online);
   }
 
   public static void updateUserContent(int userid, String content)
   {
     if (!RoleDAO.updateUserContent(userid, content)) {
       RoleDAO.insertUserContent(userid, content);
     }
     terminateCacheUserContent(userid);
   }
 
   public static void insertUserContent(int userid, String content) {
     RoleDAO.insertUserContent(userid, content);
   }
 
   public static boolean updateUserDefaultAttackType(int userid, int type) {
     return RoleDAO.updateUserDefaultAttackType(userid, type);
   }
 
   public static boolean updateUserLastInfo(int role_id)
   {
     return RoleDAO.updateRoleLastInfo(role_id);
   }
 
   public static boolean addUserActTime(int role_id, int time)
   {
     return RoleDAO.addUserActTime(role_id, time);
   }
 
   public static boolean isDayFirstLogon(int role_id)
   {
     return RoleDAO.isDayFirstLogon(role_id);
   }
 
   public static boolean isCreatRoleDay(int role_id) {
     return RoleDAO.isCreatRoleDay(role_id);
   }
 
   public static boolean updateUserAddSub_Sinew(int role_id, int sub_Sinew)
   {
     return RoleDAO.updateUserAddSub_Sinew(role_id, sub_Sinew);
   }
 
   public static boolean updateUserJL_Times(int role_id, int jl_times)
   {
     return RoleDAO.updateUserJL_Times(role_id, jl_times);
   }
 
   public static boolean clearUserJL_Times_And_Act_time()
   {
     return RoleDAO.clearUserJL_Times_And_Act_time();
   }
 
   public static boolean updateUserOnline_JL(int role_id, int jl_times)
   {
     return RoleDAO.updateUserOnline_JL(role_id, jl_times);
   }
 
   public static String getRoleName(int roleid)
   {
     String name = null;
     String key = "MTKgetRoleName|" + roleid;
     name = (String)FluctuantCache.getInstance().getCacheObject(key);
     if ((name == null) || (name.equals(""))) {
       name = RoleDAO.getRoleName(roleid);
       FluctuantCache.getInstance().putCacheObject(key, name);
     }
 
     return name;
   }
 
   public static void setUserOffLine(int userid, String ip) {
     RoleDAO.updateUserOnlineState(userid, 0, ip);
   }
 
   public static boolean updateALLUserOutline() {
     return RoleDAO.updateALLUserOutline();
   }
 
   public static UserBean NCUserLogic(String phone, String pass) {
     return RoleDAO.NCUserLogic(phone, pass);
   }
 
   public static void terminateCacheUserContent(int userid) {
     FluctuantCache.getInstance().terminateCacheObject("getUserContent|" + userid);
   }
 
   public static String getUserContent(int user_id) {
     String content = null;
     String key = "getUserContent|" + user_id;
     if ((content = (String)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       content = RoleDAO.getUserContent(user_id);
       FluctuantCache.getInstance().putCacheObject(key, content);
     }
     return content;
   }
 
   public static Role getRoleType(int role) {
     Role bean = null;
     String key = "getRoleType|" + role;
     if ((bean = (Role)PermanentCache.getInstance().getCacheObject(key)) == null) {
       bean = RoleDAO.getRoleType(role);
       PermanentCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static ArmingIncAttValueTemp getRoleOtherFightAtt(int roleid)
   {
     ArmingIncAttValueTemp incAtttemp = User.getUserArmingIncAttValue(roleid);
 
     MyReligion_Bean rb = ReligionLogic.getUserReligion(roleid);
     if ((rb != null) && (rb.getKang1() > 0) && (rb.getKang1_Point() > 0))
     {
       switch (rb.getKang1()) {
       case 1:
         incAtttemp.incK_wl(rb.getKang1_Point() / 100.0F);
         break;
       case 2:
         incAtttemp.incK_xi(rb.getKang1_Point() / 100.0F);
         break;
       case 3:
         incAtttemp.incK_feng(rb.getKang1_Point() / 100.0F);
         break;
       case 4:
         incAtttemp.incK_luan(rb.getKang1_Point() / 100.0F);
         break;
       case 5:
         incAtttemp.incK_wei(rb.getKang1_Point() / 100.0F);
         break;
       case 6:
         incAtttemp.incK_fa(rb.getKang1_Point() / 100.0F);
         break;
       case 7:
         incAtttemp.incK_yao(rb.getKang1_Point() / 100.0F);
         break;
       case 8:
         incAtttemp.incK_du(rb.getKang1_Point() / 100.0F);
         break;
       case 9:
         incAtttemp.incK_ll(rb.getKang1_Point() / 100.0F);
         break;
       case 10:
         incAtttemp.incK_ss(rb.getKang1_Point() / 100.0F);
       }
     }
 
     if ((rb != null) && (rb.getKang2() > 0) && (rb.getKang2_Point() > 0))
     {
       switch (rb.getKang2()) {
       case 1:
         incAtttemp.incK_wl(rb.getKang2_Point() / 100.0F);
         break;
       case 2:
         incAtttemp.incK_xi(rb.getKang2_Point() / 100.0F);
         break;
       case 3:
         incAtttemp.incK_feng(rb.getKang2_Point() / 100.0F);
         break;
       case 4:
         incAtttemp.incK_luan(rb.getKang2_Point() / 100.0F);
         break;
       case 5:
         incAtttemp.incK_wei(rb.getKang2_Point() / 100.0F);
         break;
       case 6:
         incAtttemp.incK_fa(rb.getKang2_Point() / 100.0F);
         break;
       case 7:
         incAtttemp.incK_yao(rb.getKang2_Point() / 100.0F);
         break;
       case 8:
         incAtttemp.incK_du(rb.getKang2_Point() / 100.0F);
         break;
       case 9:
         incAtttemp.incK_ll(rb.getKang2_Point() / 100.0F);
         break;
       case 10:
         incAtttemp.incK_ss(rb.getKang2_Point() / 100.0F);
       }
 
     }
 
     if (User.loadUserRole(roleid).getRoletype() > 10) {
       ArrayList list = MTK_TransformDAO.getTransformUserSkill(roleid);
       for (int i = 0; i < list.size(); i++) {
         TransFormSkillBean bean = (TransFormSkillBean)list.get(i);
         switch (bean.getSkillid()) {
         case 1:
           incAtttemp.incK_ss(bean.getProp_point() / 100.0F);
           break;
         case 15:
           incAtttemp.incK_wl(bean.getProp_point() / 100.0F);
           break;
         case 9:
           incAtttemp.incK_xi(bean.getProp_point() / 100.0F);
           break;
         case 10:
           incAtttemp.incK_xi(bean.getProp_point() / 100.0F);
           break;
         case 5:
           incAtttemp.incK_wei(bean.getProp_point() / 100.0F);
           break;
         case 11:
           incAtttemp.incK_luan(bean.getProp_point() / 100.0F);
           break;
         case 12:
           incAtttemp.incK_feng(bean.getProp_point() / 100.0F);
           break;
         case 16:
           incAtttemp.incK_wei(bean.getProp_point() / 100.0F);
           incAtttemp.incK_feng(bean.getProp_point() / 100.0F);
           incAtttemp.incK_luan(bean.getProp_point() / 100.0F);
           break;
         case 3:
           incAtttemp.incK_fa(bean.getProp_point() / 100.0F);
           break;
         case 8:
           incAtttemp.incK_yao(bean.getProp_point() / 100.0F);
           break;
         case 13:
           incAtttemp.incK_ll(bean.getProp_point() / 100.0F);
           break;
         case 14:
           incAtttemp.incK_du(bean.getProp_point() / 100.0F);
           break;
         case 17:
           incAtttemp.incK_fa(bean.getProp_point() / 100.0F);
           incAtttemp.incK_yao(bean.getProp_point() / 100.0F);
           incAtttemp.incK_ll(bean.getProp_point() / 100.0F);
           incAtttemp.incK_du(bean.getProp_point() / 100.0F);
         case 2:
         case 4:
         case 6:
         case 7:
         }
       }
     }
     return incAtttemp;
   }
 
   public static ArrayList<Role> getRoleTypeList() {
     ArrayList list = null;
     String key = "getRoleTypeList";
     if ((list = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       list = RoleDAO.getRoleTypeList();
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static boolean insertPointLogs(int roleid, int cache_point, int db_point, int assignPoint) {
     return RoleDAO.insertPointLogs(roleid, cache_point, db_point, assignPoint);
   }
 
   public static void addRoleAttPoint(int roleid, int attpoint, int ap_p, int sp_p, int hp_p, int mp_p) {
     RoleDAO.addRoleAttPoint(roleid, attpoint, ap_p, sp_p, hp_p, mp_p);
     User.reloadUserRole(roleid);
   }
 
   public static boolean playerAlreadyUpgradeLvl(int roleid, int lvl) {
     return RoleDAO.playerAlreadyUpgradeLvl(roleid, lvl);
   }
 
   public static int playerMaxUpgradeLvl(int roleid)
   {
     Integer mlvl = null;
     String key = "playerMaxUpgradeLvl|" + roleid;
     if ((mlvl = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       mlvl = Integer.valueOf(RoleDAO.playerMaxUpgradeLvl(roleid));
       FluctuantCache.getInstance().putCacheObject(key, mlvl);
     }
     return mlvl.intValue();
   }
 
   public static void clearMaxUpgradeLvlBuf(int roleid) {
     String key = "playerMaxUpgradeLvl|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void insertUpgradeLogs(int roleid, int curgrade, int curexp, int upgrade, int uptype, int attpoint, int alreadyUp)
   {
     RoleDAO.insertUpgradeLogs(roleid, curgrade, curexp, upgrade, 0, uptype, attpoint, alreadyUp);
   }
 
   public static boolean playerUpLvl(int roleid, int attpoint, int mp, int hp, int ap_p, int sp_p, int hp_p, int mp_p, int lvl, int exp, int silver)
   {
     return RoleDAO.playerUpLvl(roleid, attpoint, mp, hp, ap_p, sp_p, hp_p, mp_p, lvl, exp, silver);
   }
 
   public static boolean playerUpLvl(int roleid, int lvl, int exp, int silver) {
     return RoleDAO.playerUpLvl(roleid, lvl, exp, silver);
   }
 
   public static int getBc(int lvl) {
     int money = 0;
     if (lvl > 30) {
       money += (lvl - 30) * 20;
       lvl = 30;
     }
     if (lvl > 20) {
       money += (lvl - 20) * 10;
       lvl = 20;
     }
     if (lvl > 10) {
       money += (lvl - 10) * 5;
       lvl = 10;
     }
     if (lvl >= 5) {
       money += lvl * 2;
     }
     return money;
   }
 
   public static void day_sinew()
   {
     RoleDAO.day_sinew();
   }
 
   public static void week_sinew()
   {
     RoleDAO.week_sinew();
   }
 
   public static int do_get_sinew(String sid, int roleid)
   {
     synchronized (syn_tlz)
     {
       UserRole ur = User.getUserManagerCache(sid).getUserRole();
 
       int limit_s = 200;
 
       if (ur.getLvl() > 20)
       {
         limit_s += (ur.getLvl() - 20) / 10 * 30;
       }
 
       int add_sub_s = ur.getSub_sinew();
 
       if ((SanGuoUtil.DUB_tlz) || (FunctionSettingLogic.getHDStateFromMaster(115)))
       {
         add_sub_s *= 2;
       }
 
       if (add_sub_s + ur.getSinew() > limit_s)
       {
         add_sub_s = limit_s - ur.getSinew();
       }
 
       int r = RoleDAO.do_get_sinew(roleid, ur.getSub_sinew(), add_sub_s);
       if (r > 0)
       {
         ur.setToday_get_sinew(add_sub_s);
         ur.setSinew(ur.getSinew() + add_sub_s);
         ur.setSub_sinew(0);
 
         return add_sub_s;
       }
 
       return -9;
     }
   }
   public static String getRandomName(int sex) {
     ArrayList arrayList = new ArrayList();
     String family_name;
     String name;
     do { family_name = "";
       name = "";
       family_name = RoleDAO.getFamilyName();
       name = RoleDAO.getName(sex);
       if ((name == null) || (name.equals(""))) {
         name = RoleDAO.getName(sex);
       }
       arrayList.add(family_name + name); }
     while (SanGuoLogic.existUserName(family_name + name));
 
     return (String)arrayList.get(arrayList.size() - 1);
   }
 
   public static UserBean merchantUserLogicByCid(String userid, int cid)
   {
     return RoleDAO.merchantUserLogicByCid(userid, cid);
   }
 
   public static void deleteRoleName(int userid)
   {
     RoleDAO.deleteRoleName(userid);
   }
 
   public static ArrayList<FightPowerBean> getPowerFightUserListByRoleid(int roleId)
   {
     ArrayList list = null;
     String key = "XYgetPowerFightUserListByRoleid" + roleId;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = RoleDAO.getPowerFightUserListByRoleid(roleId);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void clearPowerFightUserListBuf(int roleId) {
     String key = "XYgetPowerFightUserListByRoleid" + roleId;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static String selectUserIMEI(int userid, int cid, String IMEI) {
     String ph = null;
     String key = "selectUserIMEI|" + userid + "|" + IMEI + "|" + cid;
     if ((ph = (String)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ph = RoleDAO.selectUserIMEI(userid, IMEI, cid);
       FluctuantCache.getInstance().putCacheObject(key, ph);
     }
     return ph;
   }
 
   public static String selectMainUserID(int roleid) {
     String merid = null;
     String key = "selectMainUserID|" + roleid;
     if ((merid = (String)PermanentCache.getInstance().getCacheObject(key)) == null) {
       merid = RoleDAO.getMerchantUserByRoleid(roleid);
       PermanentCache.getInstance().putCacheObject(key, merid);
     }
     return merid;
   }
 
   public static void terminateCachegetRoleType(int role) {
     String key = "getRoleType|" + role;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static ArrayList<Integer> getCidList() {
     ArrayList list = null;
     String key = "getCidList|";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = RoleDAO.getCidList();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
   public static int getMerchantUserByRoleid(int roleid) {
     int mer_user = 0;
     String mer_user_tmp = "";
     String key = "MerchantUserByRoleid|" + roleid;
     if (FluctuantCache.getInstance().getCacheObject(key) == null) {
       mer_user_tmp = RoleDAO.getMerchantUserByRoleid(roleid);
       if (!mer_user_tmp.equals("")) {
         mer_user = Integer.valueOf(mer_user_tmp).intValue();
         FluctuantCache.getInstance().putCacheObject(key, Integer.valueOf(mer_user));
       }
     } else {
       mer_user = ((Integer)FluctuantCache.getInstance().getCacheObject(key)).intValue();
     }
     return mer_user;
   }
 
   public static WeiXinTokenBean getWeiXinToken() {
     WeiXinTokenBean bean = null;
     String key = "getWeiXinToken";
     if ((bean = (WeiXinTokenBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = RoleDAO.getWeiXinToken();
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static int updateWeiXinToken(String token, long time) {
     String key = "getWeiXinToken";
     FluctuantCache.getInstance().terminateCacheObject(key);
     return RoleDAO.updateWeiXinToken(token, time);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.RoleLogic
 * JD-Core Version:    0.6.2
 */