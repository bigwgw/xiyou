 package com.game.xiyou.logic;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.SanGuoKillBean;
 import com.game.xiyou.bean.SanGuoKillFujiangBean;
 import com.game.xiyou.bean.SanGuoKill_item;
 import com.game.xiyou.db.GameDAO;
 import com.game.xiyou.db.SanGuoKillDAO;
 import com.game.xiyou.fight.SanguoKillManager;
 import com.mag8.cache.engine.FluctuantCache;
 import java.text.ParseException;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Collections;
 import java.util.Date;
 import java.util.Hashtable;
 import java.util.List;
 
 public class SanGuoKillLogic
 {
   private static Hashtable fujiangname = new Hashtable();
 
   public static String getfujiangname(int gid)
   {
     int key = gid;
     String name = (String)fujiangname.get(Integer.valueOf(key));
     if ((name == null) || (name.equals(""))) {
       ArrayList list = getGeneralName();
       for (int i = 0; i < list.size(); i++) {
         fujiangname.put(Integer.valueOf(((SanGuoKillFujiangBean)list.get(i)).getGid()), ((SanGuoKillFujiangBean)list.get(i)).getGidname());
       }
       name = (String)fujiangname.get(Integer.valueOf(key));
     }
     return name;
   }
 
   private static ArrayList<SanGuoKillFujiangBean> getGeneralName() {
     String key = "getGeneralName";
     ArrayList sjfj = null;
     if ((sjfj = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       sjfj = SanGuoKillDAO.getGeneralName();
       FluctuantCache.getInstance().putCacheObject(key, sjfj);
     }
     return sjfj;
   }
 
   public static SanGuoKillBean getzhanji(int gameid, int turnid) {
     SanGuoKillBean bean = null;
     String key = "getzhangji|" + gameid + "|" + turnid;
     if ((bean = (SanGuoKillBean)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = SanGuoKillDAO.getzhanji(gameid, turnid);
       if (bean != null) {
         bean.setPlayname1_1(getfujiangname(bean.getPlay1_1()));
         bean.setPlayname1_2(getfujiangname(bean.getPlay1_2()));
         bean.setWinname1(getfujiangname(bean.getWin1()));
         bean.setPlayname2_1(getfujiangname(bean.getPlay2_1()));
         bean.setPlayname2_2(getfujiangname(bean.getPlay2_2()));
         bean.setWinname2(getfujiangname(bean.getWin2()));
         bean.setPlayname3_1(getfujiangname(bean.getPlay3_1()));
         bean.setPlayname3_2(getfujiangname(bean.getPlay3_2()));
         bean.setWinname3(getfujiangname(bean.getWin3()));
         bean.setPlayname4_1(getfujiangname(bean.getPlay4_1()));
         bean.setPlayname4_2(getfujiangname(bean.getPlay4_2()));
         bean.setWinname4(getfujiangname(bean.getWin4()));
       }
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static ArrayList<SanGuoKillBean> getGeneralMatch() {
     ArrayList sgkbean = null;
     String key = "getGeneralMatch";
     if ((sgkbean = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       sgkbean = SanGuoKillDAO.getGeneralMatch();
       FluctuantCache.getInstance().putCacheObject(key, sgkbean);
     }
     return sgkbean;
   }
 
   public static void clearGeneralMatch()
   {
     String key = "getGeneralMatch";
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static SanGuoKillBean getGeneralMatch(int turnid)
   {
     ArrayList list = getGeneralMatch();
     SanGuoKillBean bean = null;
     for (int i = 0; i < list.size(); i++) {
       if (((SanGuoKillBean)list.get(i)).getTurn_id() == turnid) {
         bean = (SanGuoKillBean)list.get(i);
         bean.setPlayname1_1(getfujiangname(bean.getPlay1_1()));
         bean.setPlayname1_2(getfujiangname(bean.getPlay1_2()));
         bean.setPlayname2_1(getfujiangname(bean.getPlay2_1()));
         bean.setPlayname2_2(getfujiangname(bean.getPlay2_2()));
         bean.setPlayname3_1(getfujiangname(bean.getPlay3_1()));
         bean.setPlayname3_2(getfujiangname(bean.getPlay3_2()));
         bean.setPlayname4_1(getfujiangname(bean.getPlay4_1()));
         bean.setPlayname4_2(getfujiangname(bean.getPlay4_2()));
       }
     }
     return bean;
   }
 
   public static ArrayList<SanGuoKillFujiangBean> getGeneralrand() {
     ArrayList randfu = null;
 
     randfu = SanGuoKillDAO.getGeneralrand();
 
     return randfu;
   }
 
   public static synchronized int insertXiYouKillMatch(ArrayList<SanGuoKillFujiangBean> randfujiang)
   {
     ArrayList Match = getGeneralMatch();
     int gameid = 0;
     if (Match.size() != 0) {
       return -1;
     }
     gameid = SanGuoKillDAO.getgameid();
     if (gameid < 0)
       gameid = 1;
     else {
       gameid++;
     }
 
     int play1_1 = 0;
     int play1_2 = 0;
     int play2_1 = 0;
     int play2_2 = 0;
     int play3_1 = 0;
     int play3_2 = 0;
     int play4_1 = 0;
     int play4_2 = 0;
 
     play1_1 = ((SanGuoKillFujiangBean)randfujiang.get(0)).getGid();
     play1_2 = ((SanGuoKillFujiangBean)randfujiang.get(1)).getGid();
     play2_1 = ((SanGuoKillFujiangBean)randfujiang.get(2)).getGid();
     play2_2 = ((SanGuoKillFujiangBean)randfujiang.get(3)).getGid();
     play3_1 = ((SanGuoKillFujiangBean)randfujiang.get(4)).getGid();
     play3_2 = ((SanGuoKillFujiangBean)randfujiang.get(5)).getGid();
     play4_1 = ((SanGuoKillFujiangBean)randfujiang.get(6)).getGid();
     play4_2 = ((SanGuoKillFujiangBean)randfujiang.get(7)).getGid();
 
     int r1 = SanGuoKillDAO.insertXiYouKillMatch(gameid, 1, play1_1, play1_2, 0, play2_1, play2_2, 0, play3_1, play3_2, 0, play4_1, play4_2, 0);
 
     List l = new ArrayList();
     for (int i = 0; i <= 7; i++)
     {
       l.add(Integer.valueOf(((SanGuoKillFujiangBean)randfujiang.get(i)).getGid()));
     }
     Collections.shuffle(l);
 
     play1_1 = ((Integer)l.get(0)).intValue();
     play1_2 = ((Integer)l.get(1)).intValue();
     play2_1 = ((Integer)l.get(2)).intValue();
     play2_2 = ((Integer)l.get(3)).intValue();
     play3_1 = ((Integer)l.get(4)).intValue();
     play3_2 = ((Integer)l.get(5)).intValue();
     play4_1 = ((Integer)l.get(6)).intValue();
     play4_2 = ((Integer)l.get(7)).intValue();
 
     play1_1 = ((SanGuoKillFujiangBean)randfujiang.get(0)).getGid();
     play1_2 = ((SanGuoKillFujiangBean)randfujiang.get(1)).getGid();
     play2_1 = ((SanGuoKillFujiangBean)randfujiang.get(2)).getGid();
     play2_2 = ((SanGuoKillFujiangBean)randfujiang.get(3)).getGid();
     play3_1 = ((SanGuoKillFujiangBean)randfujiang.get(4)).getGid();
     play3_2 = ((SanGuoKillFujiangBean)randfujiang.get(5)).getGid();
     play4_1 = ((SanGuoKillFujiangBean)randfujiang.get(6)).getGid();
     play4_2 = ((SanGuoKillFujiangBean)randfujiang.get(7)).getGid();
 
     List l1_1 = new ArrayList();
     l1_1.add(Integer.valueOf(play1_1));
     l1_1.add(Integer.valueOf(play1_2));
     Collections.shuffle(l1_1);
     int win1 = ((Integer)l1_1.get(0)).intValue();
 
     List l1_2 = new ArrayList();
     l1_2.add(Integer.valueOf(play2_1));
     l1_2.add(Integer.valueOf(play2_2));
     Collections.shuffle(l1_2);
     int win2 = ((Integer)l1_2.get(0)).intValue();
 
     List l1_3 = new ArrayList();
     l1_3.add(Integer.valueOf(play3_1));
     l1_3.add(Integer.valueOf(play3_2));
     Collections.shuffle(l1_3);
     int win3 = ((Integer)l1_3.get(0)).intValue();
 
     List l1_4 = new ArrayList();
     l1_4.add(Integer.valueOf(play4_1));
     l1_4.add(Integer.valueOf(play4_2));
     Collections.shuffle(l1_4);
     int win4 = ((Integer)l1_4.get(0)).intValue();
 
     r1 = SanGuoKillDAO.insertXiYouKillMatch(gameid, 2, play1_1, play1_2, win1, play2_1, play2_2, win2, play3_1, play3_2, win3, play4_1, play4_2, win4);
 
     play1_1 = win1;
     play1_2 = win2;
     play2_1 = win3;
     play2_2 = win4;
     play3_1 = ((Integer)l1_1.get(1)).intValue();
     play3_2 = ((Integer)l1_2.get(1)).intValue();
     play4_1 = ((Integer)l1_3.get(1)).intValue();
     play4_2 = ((Integer)l1_4.get(1)).intValue();
 
     List l2_1 = new ArrayList();
     l2_1.add(Integer.valueOf(play1_1));
     l2_1.add(Integer.valueOf(play1_2));
     Collections.shuffle(l2_1);
     win1 = ((Integer)l2_1.get(0)).intValue();
 
     List l2_2 = new ArrayList();
     l2_2.add(Integer.valueOf(play2_1));
     l2_2.add(Integer.valueOf(play2_2));
     Collections.shuffle(l2_2);
     win2 = ((Integer)l2_2.get(0)).intValue();
 
     List l2_3 = new ArrayList();
     l2_3.add(Integer.valueOf(play3_1));
     l2_3.add(Integer.valueOf(play3_2));
     Collections.shuffle(l2_3);
     win3 = ((Integer)l2_3.get(0)).intValue();
 
     List l2_4 = new ArrayList();
     l2_4.add(Integer.valueOf(play4_1));
     l2_4.add(Integer.valueOf(play4_2));
     Collections.shuffle(l2_4);
     win4 = ((Integer)l2_4.get(0)).intValue();
 
     int r2 = SanGuoKillDAO.insertXiYouKillMatch(gameid, 3, play1_1, play1_2, win1, play2_1, play2_2, win2, play3_1, play3_2, win3, play4_1, play4_2, win4);
 
     play1_1 = ((Integer)l2_1.get(0)).intValue();
     play1_2 = ((Integer)l2_2.get(0)).intValue();
     play2_1 = ((Integer)l2_1.get(1)).intValue();
     play2_2 = ((Integer)l2_2.get(1)).intValue();
 
     play3_1 = ((Integer)l2_3.get(0)).intValue();
     play3_2 = ((Integer)l2_4.get(0)).intValue();
     play4_1 = ((Integer)l2_3.get(1)).intValue();
     play4_2 = ((Integer)l2_4.get(1)).intValue();
 
     List l3_1 = new ArrayList();
     l3_1.add(Integer.valueOf(play1_1));
     l3_1.add(Integer.valueOf(play1_2));
     Collections.shuffle(l3_1);
     win1 = ((Integer)l3_1.get(0)).intValue();
 
     List l3_2 = new ArrayList();
     l3_2.add(Integer.valueOf(play2_1));
     l3_2.add(Integer.valueOf(play2_2));
     Collections.shuffle(l3_2);
     win2 = ((Integer)l3_2.get(0)).intValue();
 
     List l3_3 = new ArrayList();
     l3_3.add(Integer.valueOf(play3_1));
     l3_3.add(Integer.valueOf(play3_2));
     Collections.shuffle(l3_3);
     win3 = ((Integer)l3_3.get(0)).intValue();
 
     List l3_4 = new ArrayList();
     l3_4.add(Integer.valueOf(play4_1));
     l3_4.add(Integer.valueOf(play4_2));
     Collections.shuffle(l3_4);
     win4 = ((Integer)l3_4.get(0)).intValue();
 
     int r3 = SanGuoKillDAO.insertXiYouKillMatch(gameid, 4, play1_1, play1_2, win1, play2_1, play2_2, win2, play3_1, play3_2, win3, play4_1, play4_2, win4);
     clearGeneralMatch();
     if ((r1 == 1) && (r2 == 1) && (r3 == 1)) {
       return 1;
     }
     return -1;
   }
 
   public static SanGuoKill_item getGoldSilver(int gameid)
   {
     SanGuoKill_item Gold_silverbean = null;
     String key = "getGoldSilver|" + gameid;
     if ((Gold_silverbean = (SanGuoKill_item)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       Gold_silverbean = SanGuoKillDAO.SelectGoldSilverCount(gameid);
       FluctuantCache.getInstance().putCacheObject(key, Gold_silverbean);
     }
     return Gold_silverbean;
   }
 
   public static void cleargetGoldSivler(int gameid)
   {
     String key = "getGoldSilver|" + gameid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static ArrayList<SanGuoKill_item> getRoleGoldSilver(int gameid, int roleid) {
     ArrayList RoleGoldSilverList = null;
     String key = "getRoleGoldSilver|" + gameid + "|" + roleid;
     if ((RoleGoldSilverList = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       RoleGoldSilverList = SanGuoKillDAO.SelectRoleGoldSilverCount(gameid, roleid);
       FluctuantCache.getInstance().putCacheObject(key, RoleGoldSilverList);
     }
     return RoleGoldSilverList;
   }
 
   public static ArrayList<SanGuoKill_item> getRoleGoldSilverbytype(int gameid, int roleid, int type) {
     ArrayList RoleGoldSilverList = null;
     String key = "getRoleGoldSilverbytype|" + gameid + "|" + roleid + "|" + type;
     if ((RoleGoldSilverList = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       RoleGoldSilverList = SanGuoKillDAO.SelectRoleGoldSilverCountbytype(gameid, roleid, type);
       FluctuantCache.getInstance().putCacheObject(key, RoleGoldSilverList);
     }
     return RoleGoldSilverList;
   }
 
   public static void cleargetRoleGoldSilver(int gameid, int roleid)
   {
     String key = "getRoleGoldSilver|" + gameid + "|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static SanGuoKill_item getRoleGoldSilverCount(int gameid, int roleid, int gid) {
     SanGuoKill_item bean = null;
 
     bean = SanGuoKillDAO.getRoleGoldSilverCount(gameid, roleid, gid);
 
     return bean;
   }
 
   public static void cleargetRoleGoldSilverCount(int gameid, int roleid)
   {
     String key = "getRoleGoldSilverCount|" + gameid + "|" + roleid;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static ArrayList<SanGuoKill_item> getRoleList(int roleid, int pageid, int length)
   {
     ArrayList getRoleList = null;
     String key = "getRoleList|" + pageid + "|" + length;
     if ((getRoleList = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       getRoleList = SanGuoKillDAO.getRoleList(roleid, pageid, length);
       FluctuantCache.getInstance().putCacheObject(key, getRoleList);
     }
     return getRoleList;
   }
 
   public static void cleargetRoleList(int pageid, int length) {
     String key = "getRoleList|" + pageid + "|" + length;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
   public static ArrayList<SanGuoKill_item> getallgameid(int pageid, int length) {
     ArrayList list = null;
     String key = "getallgameid|" + pageid + "|" + length;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = SanGuoKillDAO.getallgameidstateis1(pageid, length);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<SanGuoKill_item> getlogs(int gamdid)
   {
     ArrayList RoleGoldSilverlogs = null;
     String key = "getGoldSivlerelistlogs|" + gamdid;
     if ((RoleGoldSilverlogs = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       RoleGoldSilverlogs = SanGuoKillDAO.getlogs(gamdid);
       FluctuantCache.getInstance().putCacheObject(key, RoleGoldSilverlogs);
     }
     return RoleGoldSilverlogs;
   }
 
   public static ArrayList<SanGuoKill_item> getReclogs(int type, int pageid, int length) {
     ArrayList list = null;
     String key = "getReclogs|" + type + "|" + pageid + "|" + length;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = SanGuoKillDAO.getrecgold_recsilverlogs(type, pageid, length);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static SanGuoKill_item getlog(int gameid)
   {
     SanGuoKill_item bean = null;
     String key = "getGoldSivlerelog|" + gameid;
     if ((bean = (SanGuoKill_item)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       bean = SanGuoKillDAO.getlog(gameid);
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     return bean;
   }
 
   public static ArrayList<SanGuoKill_item> getPrizeList(int gameid, int type, int pageid, int length) {
     ArrayList PrizeList = null;
     String key = "getPrizeList|" + gameid + "|" + type + "|" + pageid + "|" + length;
     if ((PrizeList = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       PrizeList = SanGuoKillDAO.getPrizeList(gameid, type, pageid, length);
       FluctuantCache.getInstance().putCacheObject(key, PrizeList);
     }
     return PrizeList;
   }
 
   public static float maxrate(int index) {
     if (index == 1) {
       return 0.3F;
     }
     if (index == 2) {
       return 0.08F;
     }
     if (index == 3) {
       return 0.3F;
     }
     if (index == 4) {
       return 0.2F;
     }
     if (index == 5) {
       return 0.08F;
     }
     if (index == 6) {
       return 0.03F;
     }
     return 0.3F;
   }
   public static float minrate(int index) {
     if (index == 1) {
       return 0.12F;
     }
     if (index == 2) {
       return 0.02F;
     }
     if (index == 3) {
       return 0.2F;
     }
     if (index == 4) {
       return 0.12F;
     }
     if (index == 5) {
       return 0.05F;
     }
     if (index == 6) {
       return 0.02F;
     }
     return 0.03F;
   }
   public static long getEachRoundPrize(int gameid, int turnid, int roleid, int type, int daxiao) {
     SanGuoKillBean bean = getzhanji(gameid, turnid + 1);
     Hashtable mingci = new Hashtable();
     if (turnid == 2) {
       mingci.put(Integer.valueOf(bean.getPlay1_1()), Integer.valueOf(1));
       mingci.put(Integer.valueOf(bean.getPlay1_2()), Integer.valueOf(1));
       mingci.put(Integer.valueOf(bean.getPlay2_1()), Integer.valueOf(1));
       mingci.put(Integer.valueOf(bean.getPlay2_2()), Integer.valueOf(1));
       mingci.put(Integer.valueOf(bean.getPlay3_1()), Integer.valueOf(2));
       mingci.put(Integer.valueOf(bean.getPlay3_2()), Integer.valueOf(2));
       mingci.put(Integer.valueOf(bean.getPlay4_1()), Integer.valueOf(2));
       mingci.put(Integer.valueOf(bean.getPlay4_2()), Integer.valueOf(2));
     }
     if (turnid == 3) {
       mingci.put(Integer.valueOf(bean.getPlay1_1()), Integer.valueOf(3));
       mingci.put(Integer.valueOf(bean.getPlay1_2()), Integer.valueOf(3));
       mingci.put(Integer.valueOf(bean.getPlay2_1()), Integer.valueOf(4));
       mingci.put(Integer.valueOf(bean.getPlay2_2()), Integer.valueOf(4));
       mingci.put(Integer.valueOf(bean.getPlay3_1()), Integer.valueOf(5));
       mingci.put(Integer.valueOf(bean.getPlay3_2()), Integer.valueOf(5));
       mingci.put(Integer.valueOf(bean.getPlay4_1()), Integer.valueOf(6));
       mingci.put(Integer.valueOf(bean.getPlay4_2()), Integer.valueOf(6));
     }
 
     SanGuoKill_item Gold_silverbean = getGoldSilver(gameid);
     int allgold = Gold_silverbean.getGold();
     int allsilver = Gold_silverbean.getSilver();
 
     ArrayList gidlist = getRoleGoldSilverbytype(gameid, roleid, type);
     long maxgold = 0L;
     long mingold = 0L;
     long maxsilver = 0L;
     long minsilver = 0L;
     for (int i = 0; i < gidlist.size(); i++) {
       SanGuoKill_item bean1 = (SanGuoKill_item)gidlist.get(i);
       long allgidgoldbygid = SanGuoKillDAO.getSumGoldbyGid(gameid, bean1.getG_id(), 1);
       long allgidsilverbygid = SanGuoKillDAO.getSumGoldbyGid(gameid, bean1.getG_id(), 0);
 
       if (bean1.getType() == 1)
       {
         long gidgold_byroleid = SanGuoKillDAO.getSumGoldbyRoleid_Gid(gameid, bean1.getUserid(), bean1.getG_id(), 1);
         if ((gidgold_byroleid > 0L) && (allgidgoldbygid > 0L))
         {
           if (((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue() == 1) {
             maxgold += ()(allgold * maxrate(((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue()) * (float)gidgold_byroleid / (float)allgidgoldbygid * 0.95D);
             mingold += ()(allgold * minrate(((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue()) * (float)gidgold_byroleid / (float)allgidgoldbygid);
           } else if (((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue() == 3) {
             maxgold += ()(allgold * maxrate(((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue()) * (float)gidgold_byroleid / (float)allgidgoldbygid * 0.95D);
             mingold += ()(allgold * minrate(((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue()) * (float)gidgold_byroleid / (float)allgidgoldbygid * 0.95D);
           } else if (((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue() == 4) {
             maxgold += ()(allgold * maxrate(((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue()) * (float)gidgold_byroleid / (float)allgidgoldbygid * 0.95D);
             mingold += ()(allgold * minrate(((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue()) * (float)gidgold_byroleid / (float)allgidgoldbygid);
           } else {
             maxgold += ()(allgold * maxrate(((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue()) * (float)gidgold_byroleid / (float)allgidgoldbygid);
             mingold += ()(allgold * minrate(((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue()) * (float)gidgold_byroleid / (float)allgidgoldbygid);
           }
         }
       }
       else {
         int gidsilver_byroleid = SanGuoKillDAO.getSumGoldbyRoleid_Gid(gameid, bean1.getUserid(), bean1.getG_id(), 0);
 
         if ((gidsilver_byroleid > 0) && (allgidsilverbygid > 0L)) {
           if (((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue() == 1) {
             maxsilver += ()(allsilver * maxrate(((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue()) * gidsilver_byroleid / (float)allgidsilverbygid * 0.95D);
             minsilver += ()(allsilver * minrate(((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue())) * gidsilver_byroleid / allgidsilverbygid;
           } else if (((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue() == 3) {
             maxsilver += ()(allsilver * maxrate(((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue()) * gidsilver_byroleid / (float)allgidsilverbygid * 0.95D);
             minsilver += ()(allsilver * minrate(((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue()) * gidsilver_byroleid / (float)allgidsilverbygid * 0.95D);
           } else if (((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue() == 4) {
             maxsilver += ()(allsilver * maxrate(((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue()) * gidsilver_byroleid / (float)allgidsilverbygid * 0.95D);
             minsilver += ()(allsilver * minrate(((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue())) * gidsilver_byroleid / allgidsilverbygid;
           } else {
             maxsilver += ()(allsilver * maxrate(((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue())) * gidsilver_byroleid / allgidsilverbygid;
             minsilver += ()(allsilver * minrate(((Integer)mingci.get(Integer.valueOf(bean1.getG_id()))).intValue())) * gidsilver_byroleid / allgidsilverbygid;
           }
         }
 
       }
 
     }
 
     if (type == 1) {
       if (daxiao == 1) {
         return maxgold;
       }
       return mingold;
     }
 
     if (daxiao == 1) {
       return maxsilver;
     }
     return minsilver;
   }
 
   public static int awardinit()
   {
     SanGuoKillBean bean = getGeneralMatch(4);
     int gameid = bean.getGame_id();
 
     int first_gid = bean.getWin1();
     int second_gid = bean.getPlay1_1() == bean.getWin1() ? bean.getPlay1_2() : bean.getPlay1_1();
     int third_gid = bean.getWin2();
     int fourth_gid = bean.getPlay2_1() == bean.getWin2() ? bean.getPlay2_2() : bean.getPlay2_1();
     int fifth_gid = bean.getWin3();
     int sixth_gid = bean.getPlay3_1() == bean.getWin3() ? bean.getPlay3_2() : bean.getPlay3_1();
     int seventh_gid = bean.getWin4();
     int Eighth_gid = bean.getPlay4_1() == bean.getWin4() ? bean.getPlay4_2() : bean.getPlay4_1();
 
     Hashtable mingci = new Hashtable();
     mingci.put(Integer.valueOf(first_gid), Integer.valueOf(1));
     mingci.put(Integer.valueOf(second_gid), Integer.valueOf(2));
     mingci.put(Integer.valueOf(third_gid), Integer.valueOf(3));
     mingci.put(Integer.valueOf(fourth_gid), Integer.valueOf(4));
     mingci.put(Integer.valueOf(fifth_gid), Integer.valueOf(5));
     mingci.put(Integer.valueOf(sixth_gid), Integer.valueOf(6));
     mingci.put(Integer.valueOf(seventh_gid), Integer.valueOf(7));
     mingci.put(Integer.valueOf(Eighth_gid), Integer.valueOf(8));
 
     SanGuoKill_item Gold_silverbean = getGoldSilver(gameid);
     int allgold = Gold_silverbean.getGold();
     int allsilver = Gold_silverbean.getSilver();
 
     award(gameid, first_gid, 1, allgold, allsilver);
     award(gameid, second_gid, 2, allgold, allsilver);
     award(gameid, third_gid, 3, allgold, allsilver);
     award(gameid, fourth_gid, 4, allgold, allsilver);
     award(gameid, fifth_gid, 5, allgold, allsilver);
     award(gameid, sixth_gid, 6, allgold, allsilver);
     award(gameid, seventh_gid, 7, allgold, allsilver);
     award(gameid, Eighth_gid, 8, allgold, allsilver);
 
     ArrayList list = getlogs(gameid);
     int Allgold = 0;
     int Allsilver = 0;
     for (int i = 0; i < list.size(); i++) {
       String mes = "第" + gameid + "届西游杀中您声援";
       ArrayList list1 = SanGuoKillDAO.getgid(gameid, ((SanGuoKill_item)list.get(i)).getUserid());
       for (int j = 0; j < list1.size(); j++) {
         mes = mes + getfujiangname(((SanGuoKill_item)list1.get(j)).getG_id()) + "获得第" + mingci.get(Integer.valueOf(((SanGuoKill_item)list1.get(j)).getG_id())) + "名,";
       }
       ChatLogic.addSystemMessage(((SanGuoKill_item)list.get(i)).getUserid(), mes + "您分享奖金" + (((SanGuoKill_item)list.get(i)).getRec_gold() == 0 ? "" : new StringBuilder(String.valueOf(((SanGuoKill_item)list.get(i)).getRec_gold())).append("金").toString()) + (((SanGuoKill_item)list.get(i)).getRec_sivler() == 0 ? "" : new StringBuilder(String.valueOf(((SanGuoKill_item)list.get(i)).getRec_sivler())).append("银").toString()) + ",祝您下次再获佳绩!");
       Allgold += ((SanGuoKill_item)list.get(i)).getRec_gold();
       Allsilver += ((SanGuoKill_item)list.get(i)).getRec_sivler();
     }
     if (Allgold + Allsilver / 300 > 1000) {
       ChatLogic.sendWordChat("第" + gameid + "届西游杀,共发出优胜奖" + Allgold + "金" + Allsilver + "银!");
     }
 
     return 1;
   }
 
   public static void award(int gameid, int gid, int rank, long allgold, long allsilver)
   {
     float rate = 0.0F;
     if (rank == 1) {
       rate = 0.3F;
     }
     if (rank == 2) {
       rate = 0.2F;
     }
     if (rank == 3) {
       rate = 0.2F;
     }
     if (rank == 4) {
       rate = 0.12F;
     }
     if (rank == 5) {
       rate = 0.08F;
     }
     if (rank == 6) {
       rate = 0.05F;
     }
     if (rank == 7) {
       rate = 0.03F;
     }
     if (rank == 8) {
       rate = 0.02F;
     }
 
     long gid_allgold = ()((float)allgold * rate);
     ArrayList listgold = SanGuoKillDAO.getRoleidbyGid(gameid, gid, 1);
     long allgidgoldbygid = SanGuoKillDAO.getSumGoldbyGid(gameid, gid, 1);
 
     for (int i = 0; i < listgold.size(); i++) {
       long gidgold_byroleid = SanGuoKillDAO.getSumGoldbyRoleid_Gid(gameid, ((SanGuoKill_item)listgold.get(i)).getUserid(), gid, 1);
 
       if ((gidgold_byroleid > 0L) && (allgidgoldbygid > 0L)) {
         long recgold = gid_allgold * gidgold_byroleid / allgidgoldbygid;
         if (rank < 4) {
           recgold = ()(recgold * 0.95D);
         }
         if (SanGuoKillDAO.check_xiyoukill_logs(gameid, ((SanGuoKill_item)listgold.get(i)).getUserid()) > 0)
           SanGuoKillDAO.update_sanuokill_logs(gameid, ((SanGuoKill_item)listgold.get(i)).getUserid(), 1, ((SanGuoKill_item)listgold.get(i)).getGold(), recgold);
         else {
           SanGuoKillDAO.insert_sanuokill_logs(gameid, ((SanGuoKill_item)listgold.get(i)).getUserid(), 1, ((SanGuoKill_item)listgold.get(i)).getGold(), recgold);
         }
         TempLogic.userAddGold(((SanGuoKill_item)listgold.get(i)).getUserid(), (int)recgold, 95, 0, 0);
         GameDAO.insert_daxiao_record(((SanGuoKill_item)listgold.get(i)).getUserid(), (int)recgold, 1);
       }
 
     }
 
     long gid_allSilver = ()((float)allsilver * rate);
     ArrayList listsivler = SanGuoKillDAO.getRoleidbyGid(gameid, gid, 0);
     long allgidsilverbygid = SanGuoKillDAO.getSumGoldbyGid(gameid, gid, 0);
 
     for (int i = 0; i < listsivler.size(); i++) {
       long gidsilver_byroleid = SanGuoKillDAO.getSumGoldbyRoleid_Gid(gameid, ((SanGuoKill_item)listsivler.get(i)).getUserid(), gid, 0);
 
       if ((gidsilver_byroleid > 0L) && (allgidsilverbygid > 0L)) {
         long recsilver = gid_allSilver * gidsilver_byroleid / allgidsilverbygid;
 
         if (rank < 4) {
           recsilver = ()(recsilver * 0.95D);
         }
 
         if (SanGuoKillDAO.check_xiyoukill_logs(gameid, ((SanGuoKill_item)listsivler.get(i)).getUserid()) > 0)
         {
           SanGuoKillDAO.update_sanuokill_logs(gameid, ((SanGuoKill_item)listsivler.get(i)).getUserid(), 0, ((SanGuoKill_item)listsivler.get(i)).getSilver(), recsilver);
         }
         else SanGuoKillDAO.insert_sanuokill_logs(gameid, ((SanGuoKill_item)listsivler.get(i)).getUserid(), 0, ((SanGuoKill_item)listsivler.get(i)).getSilver(), recsilver);
 
         TempLogic.userAddMoney(((SanGuoKill_item)listsivler.get(i)).getUserid(), (int)recsilver, 95, 0, 0);
         GameDAO.insert_daxiao_record(((SanGuoKill_item)listsivler.get(i)).getUserid(), (int)recsilver, 0);
       }
     }
   }
 
   public static void updatxiyoukillstate()
   {
     try {
       int type = 0;
       ArrayList Match = getGeneralMatch();
       SanGuoKillBean matchbean = null;
       if (Match.size() == 4)
       {
         matchbean = getGeneralMatch(1);
         type = 1;
       } else if (Match.size() == 3)
       {
         type = 2;
         matchbean = getGeneralMatch(2);
       } else if (Match.size() == 2)
       {
         type = 3;
         matchbean = getGeneralMatch(3);
       } else if (Match.size() == 1)
       {
         type = 4;
         matchbean = getGeneralMatch(4);
       } else if (Match.size() == 0)
       {
         if (!SanGuoUtil.has_xiyoukill)
         {
           return;
         }
         if (!SanguoKillManager.isOpen()) {
           SanguoKillManager.setSendMessage(false);
           return;
         }
         if ((SanguoKillManager.isOpen()) && (!SanguoKillManager.isSendMessage()))
         {
           SanguoKillManager.setSendMessage(true);
         }
         ArrayList Generalrand = getGeneralrand();
         if (Generalrand.size() == 8)
         {
           int r = insertXiYouKillMatch(Generalrand);
 
           if (r > 0) {
             matchbean = getGeneralMatch(1);
           }
         }
       }
 
       if (matchbean != null)
       {
         Calendar footcal = Calendar.getInstance();
         SimpleDateFormat footformatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
         String foottime = footformatter.format(footcal.getTime());
 
         SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
         Date date = null;
         try {
           date = df.parse(foottime);
         } catch (ParseException e1) {
           e1.printStackTrace();
         }
         Date now = null;
         try {
           now = df.parse(matchbean.getUpdatetime());
         } catch (ParseException e) {
           e.printStackTrace();
         }
         long l = now.getTime() - date.getTime();
         long day = l / 86400000L;
         long hour = l / 3600000L - day * 24L;
         long min = l / 60000L - day * 24L * 60L - hour * 60L;
         long s = l / 1000L - day * 24L * 60L * 60L - hour * 60L * 60L - min * 60L;
         hour += day * 24L;
 
         if ((min < 1L) && (s < 2L))
         {
           if (type == 4) {
             awardinit();
           }
 
           SanGuoKillDAO.check_xiyouskill_state(matchbean.getGame_id(), matchbean.getTurn_id());
 
           clearGeneralMatch();
         }
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     }
   }
 
   public static int getEndLeavingMin()
   {
     ArrayList Match = getGeneralMatch();
     SanGuoKillBean matchbean = null;
     int type = 0;
     if (Match.size() == 4)
     {
       matchbean = getGeneralMatch(1);
       type = 1;
     } else {
       return -1;
     }
 
     Calendar footcal = Calendar.getInstance();
     SimpleDateFormat footformatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
     String foottime = footformatter.format(footcal.getTime());
 
     SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
     Date date = null;
     try {
       date = df.parse(foottime);
     } catch (ParseException e1) {
       e1.printStackTrace();
     }
     Date now = null;
     try {
       now = df.parse(matchbean.getUpdatetime());
     } catch (ParseException e) {
       e.printStackTrace();
     }
     long l = now.getTime() - date.getTime();
     long day = l / 86400000L;
     long hour = l / 3600000L - day * 24L;
     long min = l / 60000L - day * 24L * 60L - hour * 60L;
     long s = l / 1000L - day * 24L * 60L * 60L - hour * 60L * 60L - min * 60L;
     hour += day * 24L;
     return (int)(min + 1L);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.SanGuoKillLogic
 * JD-Core Version:    0.6.2
 */