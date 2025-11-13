 package com.game.xiyou.fight;
 
 import com.game.xiyou.bean.ShenQuanBean;
 import com.game.xiyou.bean.ShenQuanLogBean;
 import com.game.xiyou.db.ShenQuanDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.ShenQuanLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import java.io.PrintStream;
 import java.text.ParseException;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.HashMap;
 
 public class ShenQuanManager
 {
     private static int id;
     private static long beginTime;
     private static long endTime;
     private static long time;
     private static boolean sendMessage;
     public static HashMap<Integer, Long> challenge;
     public static HashMap<Integer, Integer> sorts;
     public static boolean shenquankg;
     
     static {
         ShenQuanManager.time = 60L;
         ShenQuanManager.challenge = new HashMap<Integer, Long>();
         ShenQuanManager.sorts = new HashMap<Integer, Integer>();
         ShenQuanManager.shenquankg = true;
     }
     
     public static void init() {
         ShenQuanManager.id = 0;
         ShenQuanManager.beginTime = 0L;
         ShenQuanManager.endTime = 0L;
         ShenQuanManager.sendMessage = false;
         ShenQuanManager.challenge.clear();
         ShenQuanManager.sorts.clear();
     }
     
     public static void run() {
         if (ShenQuanManager.shenquankg) {
             try {
                 if (isUpdateTime()) {
                     try {
                         final HashMap<String, Object> map = (HashMap<String, Object>)ShenQuanLogic.selectSet();
                         final long start = stringToLong(new StringBuilder().append(map.get("start")).toString());
                         final long end = stringToLong(new StringBuilder().append(map.get("end")).toString());
                         final int id = Integer.parseInt(new StringBuilder().append(map.get("id")).toString());
                         setBeginTime(start);
                         setEndTime(end);
                         setId(id);
                     }
                     catch (Exception e) {
                         e.printStackTrace();
                     }
                 }
                 if (isClose() && !isUpdateTime()) {
                     final int id2 = getId();
                     final ArrayList<ShenQuanLogBean> sqlist = (ArrayList<ShenQuanLogBean>)ShenQuanLogic.selectBackXZ(id2);
                     for (final ShenQuanLogBean sq : sqlist) {
                         try {
                             ShenQuanLogic.updateBackXZ(id2, sq.getRoleid(), sq.getWager());
                         }
                         catch (Exception e2) {
                             e2.printStackTrace();
                         }
                     }
                     ShenQuanLogic.updateSet();
                     ShenQuanLogic.insertSet();
                     init();
                     final ArrayList<ShenQuanBean> li = (ArrayList<ShenQuanBean>)ShenQuanLogic.selectUserSortClose(id2);
                     String name1 = "";
                     String name2 = "";
                     String name3 = "";
                     System.out.println("//////////////////////////////////神拳//////////////////////////////////////////////////////");
                     System.out.println("time:" + System.currentTimeMillis());
                     for (int i = 0; i < li.size(); ++i) {
                         try {
                             System.out.println("名次" + (i + 1) + " " + li.get(i).getRolename() + "(id:" + li.get(i).getRoleid() + ")");
                             System.out.print(" 筹码:" + li.get(i).getMoney());
                         }
                         catch (Exception e3) {
                             e3.printStackTrace();
                         }
                         if (i + 1 == 1 && li.get(i).getIsprize() == 0) {
                             name1 = String.valueOf(li.get(i).getRolename()) + "(id:" + li.get(i).getRoleid() + ")";
                             ShenQuanDAO.updateUserPrizeState(id2, li.get(i).getRoleid());
                             TempLogic.userAddMoney(li.get(i).getRoleid(), 1000000, 122, 0, 1);
                             ChatLogic.addSystemMessage(li.get(i).getRoleid(), "恭喜您参加妙手神拳活动取得第一名,获得奖励1000000银两");
                         }
                         else if (i + 1 == 2 && li.get(i).getIsprize() == 0) {
                             name2 = "," + li.get(i).getRolename() + "(id:" + li.get(i).getRoleid() + ")";
                             ShenQuanDAO.updateUserPrizeState(id2, li.get(i).getRoleid());
                             TempLogic.userAddMoney(li.get(i).getRoleid(), 800000, 122, 0, 1);
                             ChatLogic.addSystemMessage(li.get(i).getRoleid(), "恭喜您参加妙手神拳活动取得第二名,获得奖励800000银两");
                         }
                         else if (i + 1 == 3 && li.get(i).getIsprize() == 0) {
                             name3 = "," + li.get(i).getRolename() + "(id:" + li.get(i).getRoleid() + ")";
                             ShenQuanDAO.updateUserPrizeState(id2, li.get(i).getRoleid());
                             TempLogic.userAddMoney(li.get(i).getRoleid(), 500000, 122, 0, 1);
                             ChatLogic.addSystemMessage(li.get(i).getRoleid(), "恭喜您参加妙手神拳活动取得第三名,获得奖励500000银两");
                         }
                         else if (i + 1 >= 4 && i + 1 <= 20 && li.get(i).getIsprize() == 0) {
                             ShenQuanDAO.updateUserPrizeState(id2, li.get(i).getRoleid());
                             TempLogic.userAddMoney(li.get(i).getRoleid(), 200000, 122, 0, 1);
                             ChatLogic.addSystemMessage(li.get(i).getRoleid(), "恭喜您参加妙手神拳活动取得第" + (i + 1) + "名,获得奖励200000银两");
                         }
                         else if (i + 1 >= 21 && i + 1 <= 50 && li.get(i).getIsprize() == 0) {
                             ShenQuanDAO.updateUserPrizeState(id2, li.get(i).getRoleid());
                             TempLogic.userAddMoney(li.get(i).getRoleid(), 50000, 122, 0, 1);
                             ChatLogic.addSystemMessage(li.get(i).getRoleid(), "恭喜您参加妙手神拳活动取得第" + (i + 1) + "名,获得奖励50000银两");
                         }
                         else if (li.get(i).getMoney() > 0 && li.get(i).getIsprize() == 0) {
                             ShenQuanDAO.updateUserPrizeState(id2, li.get(i).getRoleid());
                             User.increateRoleExp(li.get(i).getRoleid(), li.get(i).getMoney());
                             final Session sess = Session.getSession(li.get(i).getRoleid());
                             if (sess == null) {
                                 User.increateRoleExp(li.get(i).getRoleid(), li.get(i).getMoney());
                             }
                             else {
                                 User.setCacheExp(sess.getSid(), User.getExp(sess.getSid()) + li.get(i).getMoney());
                                 User.playerUpgrade(sess.getSid());
                             }
                             ChatLogic.addSystemMessage(li.get(i).getRoleid(), "您参加妙手神拳活动取得第" + (i + 1) + "名,获得奖励" + li.get(i).getMoney() + "经验");
                         }
                     }
                     ChatLogic.sendWordChat("本届妙手神拳活动已结束,前三名分别是" + name1 + name2 + name3 + ",未能获取大奖的玩家可关注下次活动,祝大家好运!");
                     ShenQuanLogic.updateCloseCX(id2);
                     FluctuantCache.getInstance().terminateCacheObject("shenquan|sort");
                     FluctuantCache.getInstance().terminateCacheObject("shenquan|jl");
                 }
                 if (isOpen() && !isSendMessage()) {
                     ChatLogic.sendWordChat("'妙手神拳大会'已经开放.");
                     setSendMessage(true);
                 }
             }
             catch (Exception e) {
                 e.printStackTrace();
             }
         }
     }
     
     public static boolean isSendMessage() {
         return ShenQuanManager.sendMessage;
     }
     
     public static void setSendMessage(final boolean sendMessage) {
         ShenQuanManager.sendMessage = sendMessage;
     }
     
     public static int getId() {
         return ShenQuanManager.id;
     }
     
     public static void setId(final int id) {
         ShenQuanManager.id = id;
     }
     
     public static long getBeginTime() {
         return ShenQuanManager.beginTime;
     }
     
     public static void setBeginTime(final long beginTime) {
         ShenQuanManager.beginTime = beginTime;
     }
     
     public static long getEndTime() {
         return ShenQuanManager.endTime;
     }
     
     public static void setEndTime(final long endTime) {
         ShenQuanManager.endTime = endTime;
     }
     
     public static boolean isOpen() {
         return ShenQuanManager.beginTime < System.currentTimeMillis() && System.currentTimeMillis() < ShenQuanManager.endTime && ShenQuanManager.id > 0;
     }
     
     public static boolean isClose() {
         return System.currentTimeMillis() > ShenQuanManager.endTime;
     }
     
     public static boolean isUpdateTime() {
         return ShenQuanManager.beginTime == 0L;
     }
     
     public static long stringToLong(final String time) {
         final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
         long lTime = 0L;
         try {
             final Date dt2 = sdf.parse(time);
             lTime = dt2.getTime();
         }
         catch (ParseException e) {
             e.printStackTrace();
         }
         return lTime;
     }
 }
