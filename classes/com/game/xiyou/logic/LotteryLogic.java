 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.LotteryBean;
 import com.game.xiyou.bean.LotteryNum;
 import com.game.xiyou.db.LotteryDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Date;
 import java.util.HashSet;
 import java.util.Iterator;
 import java.util.Set;
 
 public class LotteryLogic
 {
   public static Integer getAllBets()
   {
     Integer count = null;
     String key = "getAllBets";
     if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       count = Integer.valueOf(0);
       Integer single = LotteryDAO.getAllBetsDAO(1);
       Integer three = LotteryDAO.getAllBetsDAO(3);
       Integer six = LotteryDAO.getAllBetsDAO(6);
       count = Integer.valueOf(single.intValue() + three.intValue() + six.intValue());
       FluctuantCache.getInstance().putCacheObject(key, count);
     }
     return count;
   }
 
   public static Integer ungetbonus(int role_id)
   {
     Integer count = Integer.valueOf(0);
     String key = "ungetbonus|" + role_id;
     if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       ArrayList single = 
         LotteryDAO.ungetbonusDAO(role_id, 1);
       ArrayList three = LotteryDAO.ungetbonusDAO(role_id, 3);
       ArrayList six = LotteryDAO.ungetbonusDAO(role_id, 6);
       count = Integer.valueOf(0);
       if ((single != null) && (single.size() > 0)) {
         count = Integer.valueOf(count.intValue() + single.size());
       }
       if ((three != null) && (three.size() > 0)) {
         count = Integer.valueOf(count.intValue() + three.size());
       }
       if ((six != null) && (six.size() > 0)) {
         count = Integer.valueOf(count.intValue() + six.size());
       }
       FluctuantCache.getInstance().putCacheObject(key, count);
     }
     return count;
   }
 
   public static String[] dismantle(String num)
   {
     String[] zz = new String[3];
     String a = num.substring(0, 1);
     String b = num.substring(1, 2);
     String c = num.substring(2, 3);
     zz[0] = a;
     zz[1] = b;
     zz[2] = c;
     return zz;
   }
 
   public static boolean eligibility(String num, int type)
   {
     boolean flag = false;
     String a = num.substring(0, 1);
     String b = num.substring(1, 2);
     String c = num.substring(2, 3);
     if ((!a.equals(b)) && (!b.equals(c)) && (!c.equals(a)) && (type == 6)) {
       flag = true;
     }
     if ((type == 3) && (a.equals(b)) && (!b.equals(c)))
       flag = true;
     else if ((type == 3) && (b.equals(c)) && (!a.equals(c)))
       flag = true;
     else if ((type == 3) && (a.equals(c)) && (!a.equals(b))) {
       flag = true;
     }
     return flag;
   }
 
   public static String combination(String[] a)
   {
     StringBuffer sb = new StringBuffer();
     if (a.length == 3) {
       sb.append(a[0]);
       sb.append(a[1]);
       sb.append(a[2]);
     }
     return sb.toString();
   }
 
   public static boolean Six(String num, String rolenum)
   {
     boolean flag = false;
     String[] b_1 = dismantle(rolenum);
     String[] b_2 = { b_1[0], b_1[2], b_1[1] };
     String[] b_3 = { b_1[1], b_1[0], b_1[2] };
     String[] b_4 = { b_1[1], b_1[2], b_1[0] };
     String[] b_5 = { b_1[2], b_1[1], b_1[0] };
     String[] b_6 = { b_1[2], b_1[0], b_1[1] };
     if ((num.equals(rolenum)) || (combination(b_2).equals(num)) || 
       (combination(b_3).equals(num)) || (combination(b_4).equals(num)) || 
       (combination(b_5).equals(num)) || (combination(b_6).equals(num))) {
       flag = true;
     }
     return flag;
   }
 
   public static boolean Three(String num, String rolenum)
   {
     boolean flag = false;
     String[] b = dismantle(rolenum);
     String[] b_1 = new String[3];
     String[] b_2 = new String[3];
     String[] b_3 = new String[3];
     if ((b[0].equals(b[1])) && (!b[0].equals(b[2]))) {
       b_1[0] = b[2];
       b_1[1] = b[0];
       b_1[2] = b[1];
       b_2[0] = b[0];
       b_2[1] = b[2];
       b_2[2] = b[1];
       b_3[0] = b[0];
       b_3[1] = b[1];
       b_3[2] = b[2];
     } else if ((b[0].equals(b[2])) && (!b[0].equals(b[1]))) {
       b_1[0] = b[1];
       b_1[1] = b[0];
       b_1[2] = b[2];
       b_2[0] = b[0];
       b_2[1] = b[1];
       b_2[2] = b[2];
       b_3[0] = b[0];
       b_3[1] = b[2];
       b_3[2] = b[1];
     } else if ((b[1].equals(b[2])) && (!b[0].equals(b[1]))) {
       b_1[0] = b[0];
       b_1[1] = b[1];
       b_1[2] = b[2];
       b_2[0] = b[1];
       b_2[1] = b[0];
       b_2[2] = b[2];
       b_3[0] = b[1];
       b_3[1] = b[2];
       b_3[2] = b[0];
     }
     if ((combination(b_1).equals(num)) || (combination(b_2).equals(num)) || 
       (combination(b_3).equals(num))) {
       flag = true;
     }
     return flag;
   }
 
   public static ArrayList<LotteryBean> getGoalRole(int type)
   {
     ArrayList list = null;
     String key = "getGoalRole|" + type;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = LotteryDAO.getGoalUserDAO(getLotteryId() - 1, type, 1);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static boolean getbonus(int role_id, int id, int lid, int type)
   {
     boolean flag = LotteryDAO.isgetbonusDAO(id, type);
     if (!flag) {
       LotteryDAO.updateHonoreeDAO(id, type);
       if (type == 1)
         TempLogic.userAddGold(role_id, 1088, 52, 0, 0);
       else if (type == 3)
         TempLogic.userAddGold(role_id, 388, 52, 0, 0);
       else if (type == 6) {
         TempLogic.userAddGold(role_id, 188, 52, 0, 0);
       }
       String key = "getRoleLottery|" + role_id + "|" + lid + "|" + type;
       String key1 = "ungetbonus|" + role_id;
       FluctuantCache.getInstance().terminateCacheObject(key);
       FluctuantCache.getInstance().terminateCacheObject(key1);
     }
     return flag;
   }
 
   public static ArrayList<LotteryBean> getRoleLottery(int role_id, int id, int type)
   {
     ArrayList list = null;
     String key = "getRoleLottery|" + role_id + "|" + id + "|" + type;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = LotteryDAO.getRoleLotteryDAO(role_id, id, type);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static void lottery(String num)
   {
     Set set = new HashSet();
     LotteryDAO.updateLotteryNumDAO(num);
     ArrayList single = LotteryDAO.getGoalUserDAO(
       getLotteryId(), 1, 0);
     ArrayList three = LotteryDAO.getGoalUserDAO(
       getLotteryId(), 3, 0);
     ArrayList six = LotteryDAO.getGoalUserDAO(getLotteryId(), 
       6, 0);
     StringBuffer SB_single = new StringBuffer();
     StringBuffer SB_three = new StringBuffer();
     StringBuffer SB_six = new StringBuffer();
 
     if ((single != null) && (single.size() > 0)) {
       SB_single.append("恭喜本届单选中奖者每注获得1088金砖:");
       int count = 0;
       for (int i = 0; i < single.size(); i++) {
         String rolenum = ((LotteryBean)single.get(i)).getNum();
         if (num.equals(rolenum)) {
           LotteryDAO.updateLotteryGoalDAO(((LotteryBean)single.get(i)).getId(), 1);
           SB_single.append(RoleLogic.getRoleName(((LotteryBean)single.get(i)).getRole_id()) + ".");
           count++;
           set.add(Integer.valueOf(((LotteryBean)single.get(i)).getRole_id()));
         } else {
           LotteryDAO.updateLotteryNoGoalDAO(((LotteryBean)single.get(i)).getId(), 1);
         }
       }
       if (count > 0) {
         ChatLogic.sendWordChat(SB_single.toString());
       }
     }
 
     if ((three != null) && (three.size() > 0) && (eligibility(num, 3))) {
       SB_three.append("恭喜获得本届组三共有");
       int count = 0;
       for (int i = 0; i < three.size(); i++) {
         String rolenum = ((LotteryBean)three.get(i)).getNum();
         if ((eligibility(rolenum, 3)) && (Three(num, rolenum))) {
           LotteryDAO.updateLotteryGoalDAO(((LotteryBean)three.get(i)).getId(), 3);
           count++;
           set.add(Integer.valueOf(((LotteryBean)three.get(i)).getRole_id()));
         } else {
           LotteryDAO.updateLotteryNoGoalDAO(((LotteryBean)three.get(i)).getId(), 3);
         }
       }
       SB_three.append(count + "注，总奖金" + count * 388 + "金砖");
       if (count > 0) {
         ChatLogic.sendWordChat(SB_three.toString());
       }
     }
 
     if ((six != null) && (six.size() > 0) && (eligibility(num, 6))) {
       SB_six.append("恭喜获得本届组选六共有");
       int count = 0;
       for (int i = 0; i < six.size(); i++) {
         String rolenum = ((LotteryBean)six.get(i)).getNum();
         if ((eligibility(rolenum, 6)) && (Six(num, rolenum))) {
           LotteryDAO.updateLotteryGoalDAO(((LotteryBean)six.get(i)).getId(), 6);
           count++;
           set.add(Integer.valueOf(((LotteryBean)six.get(i)).getRole_id()));
         } else {
           LotteryDAO.updateLotteryNoGoalDAO(((LotteryBean)six.get(i)).getId(), 6);
         }
       }
       SB_six.append(count + "注，总奖金" + count * 188 + "金砖");
       if (count > 0) {
         ChatLogic.sendWordChat(SB_six.toString());
       }
     }
     Iterator it = set.iterator();
     while (it.hasNext()) {
       Integer role_id = (Integer)it.next();
       ChatLogic.addPrivateChat(1000, "系统", role_id.intValue(), "", 
         Util.filterString("西游彩票组委会恭喜您中奖,请及时领取您的奖金!"));
     }
 
     LotteryDAO.insertLotteryDAO(LotteryDAO.getWeekDayDAO());
     String key1 = "getLotteryId";
     String key = "getAllLottery";
     FluctuantCache.getInstance().terminateCacheObject(key1);
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static ArrayList<LotteryNum> getAllLotteryNum()
   {
     ArrayList list = null;
     String key = "getAllLottery";
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = LotteryDAO.getAllLotteryNumDAO();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static int buyLottery(int role_id, String num, int type)
   {
     int count = LotteryDAO.getLotteryCountDAO(role_id, 1);
     count += LotteryDAO.getLotteryCountDAO(role_id, 3);
     count += LotteryDAO.getLotteryCountDAO(role_id, 6);
     boolean br = isBuyTime();
     if ((br) && (count < 10)) {
       LotteryDAO.insertLotteryBetDAO(role_id, num, type);
       TempLogic.userAddGold(role_id, -2, 52, 0, 0);
       String key = "getRoleLottery|" + role_id + "|" + getLotteryId() + 
         "|" + type;
       FluctuantCache.getInstance().terminateCacheObject(key);
       String key1 = "getAllBets";
       FluctuantCache.getInstance().terminateCacheObject(key1);
     }
     return count;
   }
 
   public static boolean isBuyTime()
   {
     boolean flag = true;
     LotteryNum bean = null;
     String key = "getLotteryId";
     if ((bean = (LotteryNum)FluctuantCache.getInstance().getCacheObject(
       key)) == null) {
       bean = LotteryDAO.getLotteryIdDAO();
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     Date d = new Date();
     Date a = bean.getTime();
     Date c = new Date(a.getTime() + 14400000L);
     if ((d.after(a)) && (d.before(c))) {
       flag = false;
     }
     return flag;
   }
 
   public static boolean isCheckTime()
   {
     boolean flag = false;
     Integer time = null;
     String key = "getWeekDay";
     if ((time = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       time = Integer.valueOf(LotteryDAO.getWeekDayDAO());
       FluctuantCache.getInstance().putCacheObject(key, time);
     }
     int hour = Calendar.getInstance().get(11);
     if (((time.intValue() == 2) || (time.intValue() == 4)) && (hour > 22) && (hour < 24)) {
       flag = true;
     }
     return flag;
   }
 
   public static String lefttime()
   {
     LotteryNum bean = null;
     String key = "getLotteryId";
     if ((bean = (LotteryNum)FluctuantCache.getInstance().getCacheObject(
       key)) == null) {
       bean = LotteryDAO.getLotteryIdDAO();
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     Date d = new Date();
     Date c = new Date(bean.getTime().getTime());
     int time = (int)(c.getTime() - d.getTime()) / 1000;
     String msg = "";
     if (time < 0) {
       msg = "武神斗即将开始,买码暂停.";
       return msg;
     }
     msg = "距离结束还有";
     int day = 0;
     int hour = 0;
     int minute = 0;
     if (time > 0) {
       int tempminute = time / 60;
       minute = tempminute % 60;
       int temphour = tempminute / 60;
       hour = temphour % 24;
       day = temphour / 24;
     }
     StringBuilder sb = new StringBuilder();
 
     sb.append(msg);
     if (day != 0) {
       sb.append(day + "天");
     }
     if (hour != 0) {
       sb.append(hour + "小时");
     }
     if (minute != 0) {
       sb.append(minute + "分");
     }
     return sb.toString();
   }
 
   public static int getLotteryId()
   {
     LotteryNum bean = null;
     String key = "getLotteryId";
     if ((bean = (LotteryNum)FluctuantCache.getInstance().getCacheObject(
       key)) == null) {
       bean = LotteryDAO.getLotteryIdDAO();
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean.getId();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.LotteryLogic
 * JD-Core Version:    0.6.2
 */