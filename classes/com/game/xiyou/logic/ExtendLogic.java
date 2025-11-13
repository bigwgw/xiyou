 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ExtendAccBean;
 import com.game.xiyou.bean.ExtendBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.ExtendDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 
 public class ExtendLogic
 {
   public static final int MAX_EXTEND_COUNT = 5;
 
   public static ExtendAccBean getExtendAcc(int user_id)
   {
     ExtendAccBean eaBean = ExtendDAO.getExtendAcc(user_id);
 
     if (eaBean != null)
     {
       ArrayList list = getMyExtendUserList(user_id);
 
       if (list != null)
       {
         eaBean.setUser_count(list.size());
       }
     }
 
     return eaBean;
   }
 
   public static ArrayList<UserRole> getMyExtendUserList(int p_user_id)
   {
     ArrayList list = null;
 
     String key = "SGgetMyExtendUserList|" + p_user_id;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = ExtendDAO.getMyExtendUserList(p_user_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ExtendBean getExtendByUserID(int user_id)
   {
     return ExtendDAO.getExtendByUserID(user_id);
   }
 
   public static ExtendBean getExtendByUserIDForFirstLogon(int m_user_id)
   {
     return ExtendDAO.getExtendByUserIDForFirstLogon(m_user_id);
   }
 
   public static int setRole_P_User(int p_user_id, int user_id, int m_user_id, int role_id)
   {
     int r = ExtendDAO.setRole_P_User(p_user_id, user_id, m_user_id, role_id);
     clearExtendList(p_user_id);
     return r;
   }
 
   public static int delExtendForLvlUp(int role_id, int p_role_id)
   {
     return ExtendDAO.delExtendForLvlUp(role_id, p_role_id);
   }
 
   public static int delExtend(int user_id, int p_user_id, int role_id)
   {
     int r = ExtendDAO.delExtend(user_id, p_user_id, role_id);
 
     clearExtendList(p_user_id);
 
     return r;
   }
 
   public static int checkExtendCount(int p_user_id)
   {
     ArrayList list = getExtendList(p_user_id);
 
     int e_count = 0;
 
     if (list != null)
     {
       e_count = list.size();
     }
 
     if (e_count < 5)
     {
       int nc = 5 - e_count;
       for (int i = 0; i < nc; i++)
       {
         addExtendU(p_user_id);
       }
 
       ExtendDAO.addExtendManager(p_user_id);
 
       clearExtendList(p_user_id);
     }
 
     return 1;
   }
 
   public static synchronized int addExtendU(int p_user_id)
   {
     int area_No = SanGuoUtil.SUBAREA_ID;
 
     String phone = "SG" + SanGuoUtil.getRandDigit(6);
     int cc = 0;
 
     while (SanGuoLogic.phoneExistFromMainServer(phone))
     {
       phone = "SG" + SanGuoUtil.getRandDigit(6);
       cc++;
       if (cc > 5)
       {
         return 0;
       }
 
     }
 
     if (SanGuoUtil.isMainServer())
     {
       if (!SanGuoLogic.insertUser(phone, "1111", "", 414, 2))
       {
         return 0;
       }
 
     }
     else if (area_No == 3)
     {
       if (!SanGuoLogic.insertUserFromMainServer(phone, "1111", "", 419, 2))
       {
         return 0;
       }
     }
     else if (area_No == 1)
     {
       if (!SanGuoLogic.insertUserFromMainServer(phone, "1111", "", 415, 2))
       {
         return 0;
       }
 
     }
     else if (area_No == 7)
     {
       if (!SanGuoLogic.insertUserFromMainServer(phone, "1111", "", 420, 2))
       {
         return 0;
       }
 
     }
     else if (area_No == 6)
     {
       if (!SanGuoLogic.insertUserFromMainServer(phone, "1111", "", 450, 2))
       {
         return 0;
       }
 
     }
     else if (area_No == 8)
     {
       if (!SanGuoLogic.insertUserFromMainServer(phone, "1111", "", 1052, 2))
       {
         return 0;
       }
 
     }
     else if (area_No == 9)
     {
       if (!SanGuoLogic.insertUserFromMainServer(phone, "1111", "", 1053, 2))
       {
         return 0;
       }
 
     }
     else if (area_No == 10)
     {
       if (!SanGuoLogic.insertUserFromMainServer(phone, "1111", "", 1054, 2))
       {
         return 0;
       }
 
     }
 
     int new_id = SanGuoLogic.getUidByPhoneFromMainServer(phone);
 
     int r = ExtendDAO.addExtend(new_id, phone, 1111, p_user_id);
 
     if (r == 1)
     {
       return new_id;
     }
 
     return 0;
   }
 
   public static ArrayList<ExtendBean> getExtendList(int p_user_id)
   {
     ArrayList list = null;
 
     String key = "SGgetExtendList|" + p_user_id;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = ExtendDAO.getExtendList(p_user_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void clearExtendList(int p_user_id)
   {
     String key = "";
 
     key = "SGgetExtendList|" + p_user_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int add_Extend_Acc_Gold(int role_id, int ext_role, int gold, int lvl)
   {
     if (gold == 0) return 1;
 
     int r = ExtendDAO.add_Extend_Acc_Gold(role_id, gold);
 
     if (r == 1)
     {
       ExtendDAO.add_Extend_Acc_Log(role_id, ext_role, 1, gold, lvl);
     }
 
     String ext_name = "";
     UserRole eUr = TempLogic.getUserRoleBuf(ext_role);
     if (eUr != null)
     {
       ext_name = eUr.getName();
     }
     ChatLogic.addPrivateChat(1000, "系统", role_id, "", 
       "您推广的玩家[" + ext_name + "](ID:" + ext_role + ")升到" + lvl + "级,您获得奖励" + gold + "金砖,已打入您的推广帐户.");
 
     return r;
   }
 
   public static int add_Extend_Acc_RMB(int role_id, int ext_role, int rmb, int pay_rmb)
   {
     if (rmb == 0) return 1;
 
     int r = ExtendDAO.add_Extend_Acc_RMB(role_id, rmb);
 
     if (r == 1)
     {
       ExtendDAO.add_Extend_Acc_Log(role_id, ext_role, 2, rmb, pay_rmb);
 
       String ext_name = "";
       UserRole eUr = TempLogic.getUserRoleBuf(ext_role);
       if (eUr != null)
       {
         ext_name = eUr.getName();
       }
       if ((ext_role > 0) && (rmb >= 0))
       {
         ChatLogic.addPrivateChat(1000, "系统", role_id, "", 
           "您推广的玩家" + ext_name + "(ID:" + ext_role + ")充值消费,您获得现金提成" + rmb / 100.0F + "元,已经打入您的推广帐户.");
       }
 
     }
 
     return r;
   }
 
   public static ArrayList<UserRole> getTOPExtendUserList(int type)
   {
     ArrayList list = null;
 
     String key = "SGgetTOPExtendUserList|" + type;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = ExtendDAO.getTOPExtendUserList(type);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static String getRmbFormat(int rmb)
   {
     String rtn = rmb;
     if (rtn.length() < 3)
     {
       for (int i = 0; i <= 3 - rtn.length(); i++)
       {
         rtn = "0" + rtn;
       }
     }
 
     rtn = rtn.substring(0, rtn.length() - 2) + "." + rtn.substring(rtn.length() - 2);
 
     return rtn;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.ExtendLogic
 * JD-Core Version:    0.6.2
 */