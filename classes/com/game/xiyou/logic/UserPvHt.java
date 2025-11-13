 package com.game.xiyou.logic;
 
 import java.util.Enumeration;
 import java.util.Hashtable;
 
 public class UserPvHt
 {
   public static int TEN_MIN_MAX_HT_2H = 10000;
   public static long CHECK_TIME_2H = 7200000L;
 
   public static long lastCheckTime_2H = System.currentTimeMillis();
 
   public static int TEN_MIN_MAX_HT_4H = 18000;
   public static long CHECK_TIME_4H = 14400000L;
 
   public static long lastCheckTime_4H = System.currentTimeMillis();
 
   public static int TEN_MIN_MAX_HT_12H = 45000;
   public static long CHECK_TIME_12H = 43200000L;
 
   public static long lastCheckTime_12H = System.currentTimeMillis();
 
   public static Hashtable<Integer, Integer> pv_ht_2h = new Hashtable();
   public static Hashtable<Integer, Integer> pv_ht_4h = new Hashtable();
   public static Hashtable<Integer, Integer> pv_ht_12h = new Hashtable();
 
   public static void execute()
   {
     if (System.currentTimeMillis() - lastCheckTime_2H > CHECK_TIME_2H)
     {
       for (Enumeration e = pv_ht_2h.keys(); e.hasMoreElements(); ) {
         Integer roleid = (Integer)e.nextElement();
         Integer ht = (Integer)pv_ht_2h.get(roleid);
         if (ht.intValue() > TEN_MIN_MAX_HT_2H) {
           RoleLogic.lockRoleFight(1000, roleid.intValue(), 120, "您因使用外挂或辅助软件被禁止战斗以示警告,如多次警告无效会进行封号,共建公平游戏环境从你我做起.");
         }
       }
 
       pv_ht_2h.clear();
       lastCheckTime_2H = System.currentTimeMillis();
     }
     if (System.currentTimeMillis() - lastCheckTime_4H > CHECK_TIME_4H)
     {
       for (Enumeration e = pv_ht_4h.keys(); e.hasMoreElements(); ) {
         Integer roleid = (Integer)e.nextElement();
         Integer ht = (Integer)pv_ht_4h.get(roleid);
         if (ht.intValue() > TEN_MIN_MAX_HT_4H) {
           RoleLogic.lockRoleFight(1000, roleid.intValue(), 300, "您因使用外挂或辅助软件被禁止战斗以示警告,如多次警告无效会进行封号,共建公平游戏环境从你我做起.");
         }
       }
 
       pv_ht_4h.clear();
       lastCheckTime_4H = System.currentTimeMillis();
     }
     if (System.currentTimeMillis() - lastCheckTime_12H > CHECK_TIME_12H)
     {
       for (Enumeration e = pv_ht_12h.keys(); e.hasMoreElements(); ) {
         Integer roleid = (Integer)e.nextElement();
         Integer ht = (Integer)pv_ht_12h.get(roleid);
         if (ht.intValue() > TEN_MIN_MAX_HT_12H) {
           RoleLogic.lockRoleFight(1000, roleid.intValue(), 600, "您因使用外挂或辅助软件被禁止战斗以示警告,如多次警告无效会进行封号,共建公平游戏环境从你我做起.");
         }
       }
 
       pv_ht_12h.clear();
       lastCheckTime_12H = System.currentTimeMillis();
     }
   }
 
   public static Enumeration getHtRoleKey() {
     return pv_ht_2h.keys();
   }
 
   public static int getRoleHt(int roleid) {
     if (pv_ht_2h.containsKey(Integer.valueOf(roleid))) {
       return ((Integer)pv_ht_2h.get(Integer.valueOf(roleid))).intValue();
     }
     return 0;
   }
 
   public static void increateHt(int roleid) {
     if (pv_ht_2h.containsKey(Integer.valueOf(roleid)))
       pv_ht_2h.put(Integer.valueOf(roleid), Integer.valueOf(((Integer)pv_ht_2h.get(Integer.valueOf(roleid))).intValue() + 1));
     else {
       pv_ht_2h.put(Integer.valueOf(roleid), Integer.valueOf(1));
     }
     if (pv_ht_4h.containsKey(Integer.valueOf(roleid)))
       pv_ht_4h.put(Integer.valueOf(roleid), Integer.valueOf(((Integer)pv_ht_4h.get(Integer.valueOf(roleid))).intValue() + 1));
     else {
       pv_ht_4h.put(Integer.valueOf(roleid), Integer.valueOf(1));
     }
     if (pv_ht_12h.containsKey(Integer.valueOf(roleid)))
       pv_ht_12h.put(Integer.valueOf(roleid), Integer.valueOf(((Integer)pv_ht_12h.get(Integer.valueOf(roleid))).intValue() + 1));
     else
       pv_ht_12h.put(Integer.valueOf(roleid), Integer.valueOf(1));
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.UserPvHt
 * JD-Core Version:    0.6.2
 */