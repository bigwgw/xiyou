 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.LockBean;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.db.LockDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 
 public class LockLogic
 {
   public static boolean isExist(int cid, ArrayList<Integer> list)
   {
     boolean flag = false;
     for (int i = 0; i < list.size(); i++) {
       if (cid == ((Integer)list.get(i)).intValue()) {
         flag = true;
       }
     }
     return flag;
   }
 
   public static String remindmsg(int role_id)
   {
     return null;
   }
 
   public static void remindRole(int roleid)
   {
     int time = LockDAO.remindUserDAO(roleid);
     int day = 0;
     int hour = 0;
     int minute = 0;
     int second = 0;
     StringBuffer sb = new StringBuffer();
     Date password = new Date(time * 1000L);
     Date now = new Date();
     Date modify = new Date((time - 864000) * 1000L);
     SimpleDateFormat sdf = new SimpleDateFormat("yyyy年MM月dd日HH:mm:ss");
     if (password.after(now)) {
       String msg = "您于" + sdf.format(modify) + "修改过物品锁，离新密码生效还有";
       sb.append(msg);
       int left = time - (int)(now.getTime() / 1000L);
       second = left % 60;
       int tempminute = left / 60;
       minute = tempminute % 60;
       int temphour = tempminute / 60;
       hour = temphour % 24;
       day = temphour / 24;
       if (day != 0) {
         sb.append(day + "天");
       }
       if (hour != 0) {
         sb.append(hour + "小时");
       }
       if (minute != 0) {
         sb.append(minute + "分钟");
       }
       if (second != 0) {
         sb.append(second + "秒");
       }
       sb.append("，生效前您可以使用旧密码进行操作。");
       ChatLogic.addPrivateChat(1000, "系统", roleid, "", sb.toString());
     }
   }
 
   public static void settingPassword(String password, int roleid)
   {
     LockDAO.insertPasswordDAO(password, roleid);
   }
 
   public static void modifyPassword(String password, int roleid)
   {
     LockDAO.newPasswordtakeeffectDAO(roleid);
     LockDAO.modifyPasswordDAO(password, roleid);
   }
 
   public static void cancelmondify(int roleid)
   {
     LockDAO.cancelmondifyDAO(roleid);
   }
 
   public static void settingLock(int roleid, int aid, int cid, int bid)
   {
     int balance = TempLogic.getUserGold(roleid);
     if (balance >= 5) {
       int type = 0;
       if ((aid != 0) && (cid == 0) && (bid == 0)) {
         type = 2;
         LockDAO.addgoodsDAO(roleid, aid, type);
         LockDAO.recordLog(roleid, aid, type, 1);
       } else if ((aid == 0) && (cid != 0) && (bid == 0)) {
         type = 1;
         LockDAO.addgoodsDAO(roleid, cid, type);
         LockDAO.recordLog(roleid, cid, type, 1);
       } else if ((aid == 0) && (cid == 0) && (bid != 0)) {
         type = 3;
         LockDAO.addgoodsDAO(roleid, bid, type);
         LockDAO.recordLog(roleid, bid, type, 1);
       }
       String key = "getLockList|" + roleid;
       FluctuantCache.getInstance().terminateCacheObject(key);
       TempLogic.userAddGold(roleid, -5, 38, 0, 0);
     }
   }
 
   public static int unchain(int roleid, int aid, int cid, int bid, String password)
   {
     Role bean = LockDAO.getRolePasswordDAO(roleid);
     if (bean.getFlag() == 1) {
       if (!bean.getPassword().equals(bean.getTemppassword())) {
         LockDAO.newPasswordtakeeffectDAO(roleid);
       }
       if (!bean.getPassword().equals(password))
         return 1;
     }
     else if ((bean.getFlag() == 0) && 
       (!bean.getTemppassword().equals(password))) {
       return 1;
     }
 
     int type = 0;
     if ((aid != 0) && (cid == 0) && (bid == 0)) {
       type = 2;
       LockDAO.unchainDAO(roleid, aid, type);
       LockDAO.recordLog(roleid, aid, type, 2);
     }
     if ((aid == 0) && (cid == 0) && (bid != 0)) {
       type = 3;
       LockDAO.unchainDAO(roleid, bid, type);
       LockDAO.recordLog(roleid, bid, type, 2);
     }
     if ((aid == 0) && (cid != 0) && (bid == 0)) {
       type = 1;
       LockDAO.unchainDAO(roleid, cid, type);
       LockDAO.recordLog(roleid, cid, type, 2);
     }
     String key = "getLockList|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
     return 2;
   }
 
   public static boolean isLock(int roleid)
   {
     Boolean rtn = null;
     String key = "MTKRoleIsLock|" + roleid;
     if ((rtn = (Boolean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       rtn = new Boolean(LockDAO.isRoleLockedDAO(roleid));
       FluctuantCache.getInstance().putCacheObject(key, rtn);
     }
 
     return LockDAO.isRoleLockedDAO(roleid);
   }
 
   public static boolean ismodifiedpassword(int roleid)
   {
     boolean flag = false;
     Role bean = LockDAO.getRolePasswordDAO(roleid);
     if ((!bean.getPassword().equals(bean.getTemppassword())) && 
       (bean.getFlag() == 0)) {
       flag = true;
     }
     return flag;
   }
 
   public static ArrayList<Integer> getCortegeList(int roleid)
   {
     return LockDAO.getCortegesDAO(roleid);
   }
 
   public static ArrayList<Integer> getArming(int roleid)
   {
     return LockDAO.getArmingDAO(roleid);
   }
 
   public static boolean isPay(int roleid)
   {
     return LockDAO.isPayDAO(roleid);
   }
 
   public static boolean isLock(int roleid, int id, int type)
   {
     boolean flag = false;
     ArrayList list = null;
     String key = "getLockList|" + roleid;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = LockDAO.isLockedDAO(roleid);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     if ((list != null) && (list.size() > 0)) {
       for (int i = 0; i < list.size(); i++) {
         LockBean bean = (LockBean)list.get(i);
         if ((bean.getId() == id) && (bean.getType() == type)) {
           flag = true;
         }
       }
     }
     return flag;
   }
 
   public static boolean updateVerifyPassword(int roleid, String password_verify_title, String password_verify)
   {
     return LockDAO.updateVerifyPassword(roleid, password_verify_title, password_verify);
   }
 
   public static Role getVerifyPassword(int roleid)
   {
     Role bean = LockDAO.getRolePasswordDAO(roleid);
     return bean;
   }
 
   public static boolean hasVerifyPassword(int roleid)
   {
     boolean flag = false;
     Role bean = LockDAO.getRolePasswordDAO(roleid);
     if (bean.getPassword_verify().length() > 0) {
       flag = true;
     }
     return flag;
   }
 
   public static ArrayList<Integer> getStone(int roleid)
   {
     return LockDAO.getStoneDAO(roleid);
   }
 
   public static boolean equalPasswd(int roleid, String password)
   {
     Role bean = LockDAO.getRolePasswordDAO(roleid);
     if ((password == null) || (password.equals("")))
       return false;
     if (bean.getFlag() == 1)
     {
       if (!bean.getPassword().equals(bean.getTemppassword()))
         LockDAO.newPasswordtakeeffectDAO(roleid);
       if (!bean.getPassword().equals(password)) {
         return false;
       }
       return true;
     }
     if (bean.getFlag() == 0)
     {
       if (!bean.getTemppassword().equals(password)) {
         return false;
       }
       return true;
     }
 
     return false;
   }
 
   public static void settingPasswordLogs(String password, int roleid)
   {
     LockDAO.insertPasswordLogsDAO(password, roleid);
   }
 
   public static boolean needCheckWithdrawalLock(int roleid)
   {
     Boolean rtn = null;
     String key = "MTKRoleCheckWithdrawalLock|" + roleid;
     if ((rtn = (Boolean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       rtn = new Boolean(LockDAO.hasWithdrawalLockDAO(roleid));
       FluctuantCache.getInstance().putCacheObject(key, rtn);
     }
     return rtn.booleanValue();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.LockLogic
 * JD-Core Version:    0.6.2
 */