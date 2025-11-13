 package com.game.xiyou.fight;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ChiBiUser;
 import com.game.xiyou.bean.FightResult;
 import com.game.xiyou.bean.Jgdy2StageTimes;
 import com.game.xiyou.bean.Jgdy3StageObj;
 import com.game.xiyou.bean.JgdyActivityArea;
 import com.game.xiyou.bean.JgdyActivityFightLogs;
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.Religion_Bean;
 import com.game.xiyou.bean.SectPkUser;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.JgdyActivityDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.ReligionLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.Collections;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.Hashtable;
 import java.util.Iterator;
 
 public class JgdyActivity
 {
   public static int stage = 0;
   public static int turn = 0;
 
   private static JgdyActivityArea fightObj = null;
 
   private static Jgdy2StageTimes stage2Times = null;
   public static Hashtable fightedPlayer = new Hashtable();
   private static ArrayList<FightResult> fightlist = null;
   public static Hashtable sectOnlinPlayer = new Hashtable();
   private static Hashtable tempSession = new Hashtable();
   public static Hashtable lastFightTime = new Hashtable();
   public static final int WIN_TIMES_OUT = 6;
   public static final int FAIL_TIMES_OUT = 3;
   private static int state;
   public static final int READY_FIRST = 1;
   public static final int READY_SECOND = 2;
   public static final int READY_FINAL = 3;
   public static final int FIRST_FIGHTING_ENTER = 15;
   public static final int SECOND_FIGHTING_ENTER = 25;
   public static final int FINAL_FIGHTING_ENTER = 35;
   public static final int FIRST_FIGHTING = 16;
   public static final int SECOND_FIGHTING = 26;
   public static final int FINAL_FIGHTING = 36;
   public static final int END = 7;
   public static final int LIAN_JUN = 1;
   public static final int MENG_JUN = 0;
   public static Jgdy3StageObj stage3fight = null;
   private static Hashtable onlineSession = new Hashtable();
   private static Hashtable sideTemp = new Hashtable();
   private static Hashtable<String, Integer> fightLogs = new Hashtable();
   public static int MAX_FIGHT_NUM_SIDES = 3;
 
   public static int fightLastTime = 300;
   public static int enterlasttime = 10;
 
   private static boolean flag = false;
 
   public static String[] NAME = { "曹操", "夏侯惇", "夏侯渊", "张辽", "许褚", "张颌", "徐晃", "徐庶", "贾诩", "荀彧", "荀攸", "徐庶", "曹仁", "文聘", "曹真", "郭淮", "满宠", "于禁", "李典", "曹洪", "乐进", "曹彰", "曹丕", "钟繇", 
     "程昱", "臧霸", "夏侯尚", "夏侯德", "贾达", "曹休", "司马孚", "蒋济", "韩浩", "毛玠", "高柔", "典满", "王朗", "蒯越", "王肃", "郭奕", 
     "崔琰", "曹植", "丁仪", "曹熊", "朱灵", "孙礼", "牛金", "高柔", "张燕", "吕翔", "蒋干", "刘备", "关羽", "张飞", "赵云", "诸葛亮", "孙权", "周瑜", "甘宁", "吕蒙", "陆逊", "徐盛", "太史慈", "鲁肃", 
     "关平", "周仓", "廖化", "程普", "韩当", "周泰", "蒋钦", "黄盖", "张昭", "诸葛瑾", "凌统", "孙乾", "糜竺", "陈到", "刘封", "胡班", "糜芳", "简雍", "蒋钦", "丁奉", "潘璋", "朱然", "张承", "全琮", "孙皎", "陈武", 
     "吕范", "董袭", "朱治", "马忠", "宋谦", "李异" };
 
   private static Object lock = new Object();
 
   public static String getRandName()
   {
     return NAME[SanGuoUtil.getRan(NAME.length)];
   }
 
   public static void initFightTimes() {
     sideTemp.clear();
     fightLogs.clear();
     onlineSession.clear();
     terminateCacheObject();
     fightlist = null;
     sectOnlinPlayer.clear();
     fightedPlayer.clear();
     tempSession.clear();
     stage3fight = null;
     flag = false;
     fightObj = null;
     turn = 0;
     state = 0;
     stage = JgdyActivityDAO.getStage();
     if (stage == 1) {
       fightObj = JgdyActivityDAO.getJgdyActivityFightTime();
     } else if (stage == 2) {
       stage2Times = JgdyActivityDAO.getJgdy2StageFightTime();
       if (stage2Times != null) {
         turn = stage2Times.getTurn();
         state = stage2Times.getState();
       }
     } else if (stage == 3) {
       initStage3FightList();
     }
   }
 
   public static void changeState() {
     if (stage == 1) {
       if (isFightTime()) {
         if (System.currentTimeMillis() > fightObj.getFight_date().getTime() + fightLastTime * 1000 * 60) {
           ArrayList list = getJgdyReligionRank();
           JgdyActivityFightLogs bean = null;
           if (list.size() > 0) {
             bean = (JgdyActivityFightLogs)list.get(0);
             JgdyActivityDAO.updateFightEnd(fightObj.getId(), bean.getReligion(), bean.getReligionName());
             terminateCacheObject();
           }
           if (bean != null)
           {
             ArrayList religionMem = ReligionLogic.getMemList(bean.getReligion(), 0);
             for (MyReligion_Bean myReligionBean : religionMem) {
               int standarExp = SanGuoLogic.getStandarExp(myReligionBean.getUser_level()) * 500;
               User.increateRoleExp(myReligionBean.getUser_id(), standarExp);
               Session ses = Session.getSession(myReligionBean.getUser_id());
               if (ses != null) {
                 User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
               }
               ChatLogic.addSystemMessage(myReligionBean.getUser_id(), "您教派称霸" + fightObj.getName() + ",您获得" + standarExp + "经验.");
             }
             ChatLogic.sendWordChat(bean.getReligionName() + "军团在" + fightObj.getName() + "争夺战中获得霸主地位.");
           }
 
           if (fightObj.getId() == 4)
           {
             setJgdyStage(2);
 
             ArrayList list_1 = getJgdyActivityArea();
             JgdyActivityDAO.insert2StageMatching(1, ((JgdyActivityArea)list_1.get(0)).getOccupant(), ((JgdyActivityArea)list_1.get(3)).getOccupant());
             JgdyActivityDAO.insert2StageMatching(1, ((JgdyActivityArea)list_1.get(1)).getOccupant(), ((JgdyActivityArea)list_1.get(2)).getOccupant());
           }
 
           initFightTimes();
         }
 
       }
       else if ((fightObj != null) && (!flag) && (System.currentTimeMillis() > fightObj.getFight_date().getTime() - 600000L)) {
         JgdyActivityDAO.clearFightLogs();
         flag = true;
       }
     }
     else if (stage == 2) {
       switch (state) {
       case 1:
         if (System.currentTimeMillis() <= stage2Times.getTurn1Date().getTime()) break;
         updateStage2State(15);
 
         break;
       case 2:
         if (System.currentTimeMillis() <= stage2Times.getTurn2Date().getTime()) break;
         updateStage2State(25);
 
         break;
       case 15:
         initStage2FightList();
         if (System.currentTimeMillis() <= stage2Times.getTurn1Date().getTime() + enterlasttime * 60 * 1000) break;
         updateStage2State(16);
 
         break;
       case 25:
         initStage2FightList();
         if (System.currentTimeMillis() <= stage2Times.getTurn2Date().getTime() + enterlasttime * 60 * 1000) break;
         updateStage2State(26);
 
         break;
       case 16:
         initStage2FightList();
         if (System.currentTimeMillis() <= stage2Times.getTurn1Date().getTime() + fightLastTime * 1000 * 60)
           break;
         dealTimeOutWiner();
         updateStage2State(2);
 
         stage2Prize(JgdyActivityDAO.getStage2AllFightPlayer(1));
         updateStage2Turn(2);
         ArrayList list = getFightResult(1);
         if (list.size() == 2) {
           FightResult result1 = (FightResult)list.get(0);
           FightResult result2 = (FightResult)list.get(1);
 
           JgdyActivityDAO.insert2StageMatching(turn, result1.getWiner(), result2.getWiner());
 
           int failSectId = result1.getSect1() != result1.getWiner() ? result1.getSect1() : result1.getSect2();
           Religion_Bean failSect = ReligionLogic.getReligionInfo(failSectId);
           Religion_Bean winSect = ReligionLogic.getReligionInfo(result1.getWiner());
           JgdyActivityDAO.updateOccupantByOccupant(failSectId, result1.getWiner(), winSect.getName(), failSectId, failSect.getName(), 1);
           JgdyActivityDAO.updateOccupantByOccupant1(result1.getWiner(), failSectId, failSect.getName(), 1);
 
           failSectId = result2.getSect1() != result2.getWiner() ? result2.getSect1() : result2.getSect2();
           failSect = ReligionLogic.getReligionInfo(failSectId);
           winSect = ReligionLogic.getReligionInfo(result2.getWiner());
           JgdyActivityDAO.updateOccupantByOccupant(failSectId, result2.getWiner(), winSect.getName(), failSectId, failSect.getName(), 0);
           JgdyActivityDAO.updateOccupantByOccupant1(result2.getWiner(), failSectId, failSect.getName(), 0);
 
           stage2PrizeXfs(JgdyActivityDAO.getStage2SectFightPlayer(1, result1.getWiner()));
           stage2PrizeXfs(JgdyActivityDAO.getStage2SectFightPlayer(1, result2.getWiner()));
         }
         initFightTimes();
 
         break;
       case 26:
         initStage2FightList();
         if (System.currentTimeMillis() <= stage2Times.getTurn2Date().getTime() + fightLastTime * 1000 * 60)
           break;
         dealTimeOutWiner();
 
         stage2Prize(JgdyActivityDAO.getStage2AllFightPlayer(2));
 
         setJgdyStage(3);
         updateStage2State(7);
 
         ArrayList list = getFightResult(2);
         if (list.size() == 1) {
           FightResult result1 = (FightResult)list.get(0);
           JgdyActivityDAO.updateStage3Fight(result1.getWiner(), result1.getSect1() == result1.getWiner() ? result1.getSect2() : result1.getSect1());
 
           stage2PrizeXfs(JgdyActivityDAO.getStage2SectFightPlayer(2, result1.getWiner()));
         }
         initFightTimes();
       default:
         break;
       } } else if (stage == 3) {
       initStage3FightList();
       if (System.currentTimeMillis() > stage3fight.getFight_date().getTime() + fightLastTime * 1000 * 60) {
         if (getStage3SieWinTimes(stage3fight.getDahan_sect()) > getStage3SieWinTimes(stage3fight.getYizhou_sect()))
           JgdyActivityDAO.updateStage3FightWiner(stage3fight.getDahan_sect());
         else {
           JgdyActivityDAO.updateStage3FightWiner(stage3fight.getYizhou_sect());
         }
 
         stage3Priz();
         stage3PrizGold();
 
         setJgdyStage(6);
         initFightTimes();
       }
     }
   }
 
   public static void setJgdyStage(int s) {
     stage = s;
     JgdyActivityDAO.updateStage(s);
   }
 
   public static void stage3PrizGold() {
     Jgdy3StageObj result = JgdyActivityDAO.getJgdy3StageFightTime();
     if (result.getWinersect() > 0) {
       ArrayList list = JgdyActivityDAO.getStage3PlayerJfBySide(result.getWinersect());
       int i = 0;
       for (FightResult bean : list) {
         i++; if (i > 3) {
           break;
         }
         switch (i) {
         case 1:
           TempLogic.userAddGold(bean.getP1(), 1000, 61, 0, 0);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您,你的教派在建国大业活动中获胜,你获得第" + i + "名,奖励1000金砖");
           ChatLogic.sendWordChat(bean.getName1() + "建国大业活动中获得第" + i + "名,奖励1000金砖");
           break;
         case 2:
           TempLogic.userAddGold(bean.getP1(), 500, 61, 0, 0);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您,你的教派在建国大业活动中获胜,你获得第" + i + "名,奖励500金砖");
           ChatLogic.sendWordChat(bean.getName1() + "建国大业活动中获得第" + i + "名,奖励500金砖");
           break;
         case 3:
           TempLogic.userAddGold(bean.getP1(), 200, 61, 0, 0);
           ChatLogic.addSystemMessage(bean.getP1(), "恭喜您,你的教派在建国大业活动中获胜,你获得第" + i + "名,奖励200金砖");
           ChatLogic.sendWordChat(bean.getName1() + "建国大业活动中获得第" + i + "名,奖励200金砖");
         }
       }
     }
   }
 
   public static void stage3Priz()
   {
     ArrayList list = JgdyActivityDAO.getStage3PlayerJf();
     int i = 0;
     for (FightResult bean : list) {
       i++; if (i <= 30) {
         ChatLogic.addSystemMessage(bean.getP1(), "你在建国大业统一战,你排名第" + i + ",获得10本特级金丹");
         Goods_Logic.userAddGoods(bean.getP1(), 149, 10, 72);
       }
       if (bean.getWinnum() > 0) {
         Session ses = Session.getSession(bean.getP1());
         int lvl = 0;
         if (ses != null) {
           lvl = User.getLvl(ses.getSid());
         } else {
           UserRole info = User.loadUserRole(bean.getP1());
           if (info != null) {
             lvl = info.getLvl();
           }
         }
         int standarExp = SanGuoLogic.getStandarExp(lvl) * bean.getWinnum() * 10;
         User.increateRoleExp(bean.getP1(), standarExp);
         if (ses != null) {
           User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
         }
         ChatLogic.addSystemMessage(bean.getP1(), "您在参加建国大业统一战中获得" + bean.getWinnum() + "战功,得到" + standarExp + "经验.");
       }
     }
   }
 
   public static void stage2Prize(ArrayList<Integer> playerlist)
   {
     for (Integer id : playerlist) {
       ChatLogic.addSystemMessage(id.intValue(), "恭喜你在建国大业争霸中获得3级宝石一块");
       ArmingLogic.create_Rnd_stone_for_user(id.intValue(), 3, 13);
     }
   }
 
   public static void stage2PrizeXfs(ArrayList<Integer> playerlist)
   {
     int i = 0;
     for (Integer id : playerlist) {
       i++; if (i > 20) {
         break;
       }
       ChatLogic.addSystemMessage(id.intValue(), "你的教派在建国大业争霸中获胜,你排在前20名获得10本高级金丹");
       Goods_Logic.userAddGoods(id.intValue(), 148, 10, 72);
     }
   }
 
   public static ArrayList<FightResult> getStage3PlayerJf() {
     return JgdyActivityDAO.getStage3PlayerJf();
   }
 
   public static ArrayList<FightResult> getStage3PlayerJfBySide(int side) {
     return JgdyActivityDAO.getStage3PlayerJfBySide(side);
   }
 
   public static Enumeration getOnlineSessions() {
     return onlineSession.elements();
   }
 
   public static ArrayList<ChiBiUser> getWaitPlayer(int side) {
     ArrayList list = new ArrayList();
     for (Enumeration e = getOnlineSessions(); e.hasMoreElements(); ) {
       ChiBiUser user = (ChiBiUser)e.nextElement();
       if ((user != null) && (user.getSide() == side) && (!user.isFight())) {
         list.add(user);
       }
     }
 
     Collections.sort(list, new JgdyActivity.1());
 
     return list;
   }
 
   public static void increateStage3PlayerJf(int player, int inc_jf, String playername, int side) {
     if (!JgdyActivityDAO.increateChiBiPlayerFightJf(player, inc_jf))
       JgdyActivityDAO.insertChiBiFightPlayer(player, playername, inc_jf, side);
   }
 
   public static int getExpForWiner(int winerlvl, int failerlvl)
   {
     if (failerlvl - winerlvl >= 10) {
       return 2000;
     }
     return 1000;
   }
 
   public static int getExpForFailer() {
     return 500;
   }
 
   public static int getFailJf(int winerlvl, int failerlvl) {
     if (failerlvl - winerlvl >= 10) {
       return 2;
     }
     return 1;
   }
 
   public static int getWinJf(int failerD) {
     int jf = 0;
     switch (failerD) {
     case 0:
       jf = 1;
       break;
     case 1:
       jf = 5;
       break;
     case 2:
       jf = 3;
       break;
     case 3:
       jf = 2;
     }
 
     return jf;
   }
 
   public static void dealTimeOutWiner()
   {
     if (fightlist != null)
       for (FightResult bean : fightlist)
         if (bean.getWiner() == 0)
           makeWiner(bean);
   }
 
   public static void makeWiner(FightResult bean)
   {
     if (bean.getWiner() == 0) {
       int sect1wintimes = JgdyActivityDAO.getWinTimes(turn, bean.getSect1());
       int sect2wintimes = JgdyActivityDAO.getWinTimes(turn, bean.getSect2());
       int sect1count = getSectOnlineCount(bean.getSect1());
       int sect2count = getSectOnlineCount(bean.getSect2());
       int winSect = 0;
       if (sect1count == 0)
         winSect = bean.getSect2();
       else if (sect2count == 0)
         winSect = bean.getSect1();
       else if (sect1wintimes + sect1count > sect2wintimes + sect2count)
         winSect = bean.getSect1();
       else if (sect2wintimes + sect2count > sect1wintimes + sect1count) {
         winSect = bean.getSect2();
       }
       else if (sect1wintimes > sect2wintimes)
         winSect = bean.getSect1();
       else {
         winSect = bean.getSect2();
       }
 
       if (winSect > 0) {
         bean.setWiner(winSect);
         JgdyActivityDAO.updateSectWiner(turn, bean.getSect1(), bean.getSect2(), winSect);
       }
     }
   }
 
   public static void initStage3FightList()
   {
     if (stage3fight == null) {
       stage3fight = JgdyActivityDAO.getJgdy3StageFightTime();
       ArrayList arealist = getJgdyActivityArea();
       for (JgdyActivityArea area : arealist)
         if ((area.getOccupant() == stage3fight.getDahan_sect()) && (area.getDeputy_occupant() != 0))
           stage3fight.setDeputy_dahan_sect(area.getDeputy_occupant());
     }
   }
 
   public static void initStage2FightList()
   {
     if (fightlist == null) {
       ArrayList list = JgdyActivityDAO.getStage2Fight(turn);
       if (turn == 2)
       {
         Iterator localIterator2;
         for (Iterator localIterator1 = list.iterator(); localIterator1.hasNext(); 
           localIterator2.hasNext())
         {
           FightResult bean = (FightResult)localIterator1.next();
           ArrayList arealist = getJgdyActivityArea();
           localIterator2 = arealist.iterator(); continue; JgdyActivityArea area = (JgdyActivityArea)localIterator2.next();
           if ((bean.getSect1() == area.getOccupant()) && (area.getDeputy_occupant() != 0)) {
             bean.setDeputy_sect1(area.getDeputy_occupant());
             bean.setDeputy_name1(area.getDeputy_occupantname());
             bean.setSect1LianMengJunName(area.getLianjun() == 1 ? "联军" : "盟军");
           } else if ((bean.getSect2() == area.getOccupant()) && (area.getDeputy_occupant() != 0)) {
             bean.setDeputy_sect2(area.getDeputy_occupant());
             bean.setDeputy_name2(area.getDeputy_occupantname());
             bean.setSect2LianMengJunName(area.getLianjun() == 1 ? "联军" : "盟军");
           }
 
         }
 
       }
 
       fightlist = list;
     }
   }
 
   public static void updateStage2Turn(int s) {
     turn = s;
     JgdyActivityDAO.updateStage2Turn(s);
   }
 
   public static void updateStage2State(int s) {
     state = s;
     JgdyActivityDAO.updateStage2State(s);
   }
 
   public static int enterFight(String sid)
   {
     UserManager cache = User.getUserManagerCache(sid);
     SectPkUser user = null;
     if (cache != null) {
       if (tempSession.containsKey(Integer.valueOf(cache.getRoleId()))) {
         user = (SectPkUser)tempSession.get(Integer.valueOf(cache.getRoleId()));
       }
       if (user == null) {
         if (JgdyActivityDAO.getUserSectFailCount(cache.getRoleId(), turn) < 3) {
           if (JgdyActivityDAO.getUserSectWinCount(cache.getRoleId(), turn) < 6) {
             if (isEnterTime()) {
               if (User.getHp(sid) > 0) {
                 MyReligion_Bean bean = ReligionLogic.getUserReligion(cache.getRoleId());
                 if ((bean != null) && (bean.getStatus() > 0)) {
                   if (isSectFighting(bean.getId())) {
                     int sectid = getLianMengJunSectid(bean.getId());
                     if (sectid > 0) {
                       user = new SectPkUser();
                       user.setId(cache.getRoleId());
                       user.setGrade(cache.getLvl());
                       user.setName(cache.getName());
                       user.setSid(sid);
                       user.setSectid(sectid);
                       user.setPosition(0);
                       putSectOnline(user);
                       addSectPlayer(sectid, user);
                     }
                   } else {
                     return 9;
                   }
                 }
                 else return 8; 
               }
               else
               {
                 return 1;
               }
             }
             else return 5;
           }
           else
             return 13;
         }
         else {
           return 12;
         }
       }
       return user.isFight() ? 6 : 2;
     }
     return 7;
   }
 
   public static int getLianMengJunSectid(int sectid)
   {
     if (fightlist != null) {
       for (FightResult bean : fightlist) {
         if ((bean.getSect1() == sectid) || (bean.getSect2() == sectid))
           return sectid;
         if (bean.getDeputy_sect1() == sectid)
           return bean.getSect1();
         if (bean.getDeputy_sect2() == sectid) {
           return bean.getSect2();
         }
       }
     }
     return 0;
   }
 
   public static boolean isSectFighting(int sectid) {
     if (fightlist != null) {
       for (FightResult bean : fightlist) {
         if ((bean.getSect1() == sectid) || (bean.getSect2() == sectid) || (bean.getDeputy_sect1() == sectid) || (bean.getDeputy_sect2() == sectid)) {
           return true;
         }
       }
     }
     return false;
   }
 
   public static void addSectPlayer(int sectid, SectPkUser player) {
     Hashtable user = (Hashtable)sectOnlinPlayer.get(Integer.valueOf(sectid));
     if (user == null) {
       user = new Hashtable();
       user.put(Integer.valueOf(player.getId()), player);
       sectOnlinPlayer.put(Integer.valueOf(sectid), user);
     } else if (!user.containsKey(player)) {
       user.put(Integer.valueOf(player.getId()), player);
     }
   }
 
   public static void putSectOnline(SectPkUser user) {
     if (user != null) {
       user.setLastonlinetime(System.currentTimeMillis());
       tempSession.put(Integer.valueOf(user.getId()), user);
     }
   }
 
   public static boolean isFirstEnterTime() {
     if (state == 15) {
       return true;
     }
     return false;
   }
 
   public static ArrayList<FightResult> getFightResult(int turn) {
     return JgdyActivityDAO.getFightResult(turn);
   }
 
   public static String getFirstBeginFightingLeavingTime() {
     return SanGuoUtil.getLeavingTime(Util.formatTime(stage2Times.getTurn1Date().getTime() + enterlasttime * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));
   }
 
   public static String getSecondBeginFightLeavingTime() {
     return SanGuoUtil.getLeavingTime(Util.formatTime(stage2Times.getTurn2Date().getTime() + enterlasttime * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));
   }
 
   public static String getFinalBeginFightLeavingTime() {
     return SanGuoUtil.getLeavingTime(Util.formatTime(stage2Times.getTurn3Date().getTime() + enterlasttime * 60 * 1000, "yyyy-MM-dd HH:mm:ss"));
   }
 
   public static int getWinTimes(int winer_sect) {
     return JgdyActivityDAO.getWinTimes(turn, winer_sect);
   }
 
   public static int getSectOnlineCount(int sectid) {
     Hashtable user = (Hashtable)sectOnlinPlayer.get(Integer.valueOf(sectid));
     if (user != null) {
       return user.size();
     }
     return 0;
   }
 
   public static boolean isSecondEnterTime() {
     if (state == 25) {
       return true;
     }
     return false;
   }
 
   public static boolean isFinalEnterTime() {
     if (state == 35) {
       return true;
     }
     return false;
   }
 
   public static boolean isEnterTime() {
     if ((state == 15) || (state == 25) || (state == 35)) {
       return true;
     }
     return false;
   }
 
   public static int fightAct(String sid, int pkplayerid)
   {
     int state = 0;
     if (isFightTime()) {
       Session ses = Session.getSessionBySid(sid);
       if (ses != null)
       {
         if (JgdyActivityDAO.getPlayerPkCount(fightObj.getId(), ses.getRoleid()) < 20)
         {
           if (!JgdyActivityDAO.isPlayerAlreadyPk(fightObj.getId(), ses.getRoleid(), pkplayerid)) {
             if (User.getHp(sid) > 0) {
               if (!User.isFight(sid))
               {
                 Session pkPlayer = null;
                 if ((pkPlayer = Session.getSession(pkplayerid)) != null) {
                   PlayerPk fight = FightLogic.initPlayerJgdyZdPk(sid, pkPlayer.getSid());
                   if (fight != null)
                     state = 1;
                 }
                 else {
                   state = 2;
                 }
               } else {
                 state = 3;
               }
             }
             else state = 5;
           }
           else
             state = 6;
         }
         else
           state = 7;
       }
       else
         state = 8;
     }
     else {
       state = 9;
     }
     return state;
   }
 
   public static int fightAct1(int myid, int playerid)
   {
     synchronized (lock) {
       if (isFighting()) {
         SectPkUser myPkUser = getSectPkUser(myid);
         SectPkUser fightPkUser = getSectPkUser(playerid);
         if (myPkUser != null) {
           if (fightPkUser != null) {
             if ((myid != playerid) && (!myPkUser.isFight()) && (!fightPkUser.isFight()) && (getFightSectid(myPkUser.getSectid()) == fightPkUser.getSectid())) {
               if (myPkUser.getPosition() == fightPkUser.getPosition()) {
                 if (fightPkUser.getGrade() - myPkUser.getGrade() < 30) {
                   if (User.getHp(myPkUser.getSid()) == 0) {
                     RoleDAO.updateRoleAtt(myPkUser.getId(), User.getMaxHp(myPkUser.getSid()), User.getMaxMp(myPkUser.getSid()), User.getExp(myPkUser.getSid()), 0);
                     User.setCacheHp(myPkUser.getSid(), User.getMaxHp(myPkUser.getSid()));
                     User.setCacheMp(myPkUser.getSid(), User.getMaxMp(myPkUser.getSid()));
                   }
                   if (User.getHp(fightPkUser.getSid()) == 0) {
                     RoleDAO.updateRoleAtt(fightPkUser.getId(), User.getMaxHp(fightPkUser.getSid()), User.getMaxMp(fightPkUser.getSid()), User.getExp(fightPkUser.getSid()), 0);
                     User.setCacheHp(fightPkUser.getSid(), User.getMaxHp(fightPkUser.getSid()));
                     User.setCacheMp(fightPkUser.getSid(), User.getMaxMp(fightPkUser.getSid()));
                   }
                   PlayerPk fight = FightLogic.initPlayerJgdyZbPk(myPkUser.getSid(), fightPkUser.getSid());
                   if (fight != null)
                   {
                     JgdyActivityDAO.insertFightPlayer(turn, myPkUser.getSectid(), myPkUser.getId());
                     JgdyActivityDAO.insertFightPlayer(turn, fightPkUser.getSectid(), fightPkUser.getId());
                     myPkUser.setFight(true);
                     myPkUser.setFightuserName(fightPkUser.getName());
                     myPkUser.setFightuserId(fightPkUser.getId());
                     myPkUser.setLastonlinetime(System.currentTimeMillis());
                     fightPkUser.setFight(true);
                     fightPkUser.setFightuserName(myPkUser.getName());
                     fightPkUser.setFightuserId(myPkUser.getId());
                     fightPkUser.setLastonlinetime(System.currentTimeMillis());
                     addFightPlayer(myPkUser.getId());
                     addFightPlayer(fightPkUser.getId());
                     return 1;
                   }
                 } else {
                   return 3;
                 }
               }
               else return 9;
             }
             else
               return 2;
           }
           else
             return 8;
         }
         else
           return 6;
       }
       else {
         return 10;
       }
     }
     return 11;
   }
 
   public static int waitFight(String sid)
   {
     UserManager cache = User.getUserManagerCache(sid);
     ChiBiUser user = null;
     if (isStage3FightTime()) {
       if (cache != null) {
         if (onlineSession.containsKey(Integer.valueOf(cache.getRoleId()))) {
           user = (ChiBiUser)onlineSession.get(Integer.valueOf(cache.getRoleId()));
         }
         if (user != null) {
           user.setLastonlinetime(System.currentTimeMillis());
         } else {
           int fightCount = JgdyActivityDAO.getStage3PlayerFightCount(cache.getRoleId());
           if (fightCount < 30) {
             user = new ChiBiUser();
             user.setDistinction(cache.getUserRole().getDistinction());
             user.setId(cache.getRoleId());
             user.setGrade(cache.getLvl());
             MyReligion_Bean mySect = ReligionLogic.getUserReligion(cache.getRoleId());
             if ((mySect != null) && (stage3fight.isDaHan(mySect.getId())))
               user.setSide(stage3fight.getDahan_sect());
             else {
               user.setSide(stage3fight.getYizhou_sect());
             }
             user.setName(cache.getName());
             user.setRoletype(cache.getUserRole().getRoletype());
             user.setSid(sid);
             if (user.getDistinction() > 0) {
               user.setTempName(getRandName());
             }
             putStage3Online(user);
           } else {
             return 7;
           }
         }
         return user.isFight() ? 6 : 2;
       }
       return 3;
     }
 
     return 1;
   }
 
   public static int stage3FightAct(int myid, int playerid)
   {
     synchronized (lock) {
       if (isStage3FightTime()) {
         ChiBiUser myPkUser = getChiBiPkUser(myid);
         ChiBiUser fightPkUser = getChiBiPkUser(playerid);
         if ((myPkUser != null) && (fightPkUser != null) && (myid != playerid) && (!myPkUser.isFight()) && 
           (!fightPkUser.isFight()) && (myPkUser.getSide() != fightPkUser.getSide())) {
           if (fightPkUser.getGrade() - myPkUser.getGrade() < 30) {
             if (getFightNum(fightPkUser.getId(), myPkUser.getId()) < MAX_FIGHT_NUM_SIDES) {
               if (JgdyActivityDAO.getUserStage3FailCount(myPkUser.getId()) < 3) {
                 PlayerPk fight = FightLogic.initPlayerJgdyTyPk(myPkUser.getSid(), fightPkUser.getSid());
                 if (fight != null) {
                   myPkUser.setFight(true);
                   myPkUser.setFightuserName(fightPkUser.getName());
                   myPkUser.setFightuserId(fightPkUser.getId());
                   fightPkUser.setFight(true);
                   fightPkUser.setFightuserName(myPkUser.getName());
                   fightPkUser.setFightuserId(myPkUser.getId());
                   increateFightNum(fightPkUser.getId(), myPkUser.getId());
                   return 1;
                 }
               } else {
                 return 6;
               }
             }
             else return 5;
           }
           else {
             return 3;
           }
         }
       }
       return 2;
     }
   }
 
   public static ChiBiUser getChiBiPkUser(int roleid) {
     if (onlineSession.containsKey(Integer.valueOf(roleid))) {
       return (ChiBiUser)onlineSession.get(Integer.valueOf(roleid));
     }
     return null;
   }
 
   public static void increateFightNum(int p1, int p2) {
     if (fightLogs.containsKey(p1 + "|" + p2))
       fightLogs.put(p1 + "|" + p2, Integer.valueOf(((Integer)fightLogs.get(p1 + "|" + p2)).intValue() + 1));
     else if (fightLogs.containsKey(p2 + "|" + p1))
       fightLogs.put(p2 + "|" + p1, Integer.valueOf(((Integer)fightLogs.get(p2 + "|" + p1)).intValue() + 1));
     else
       fightLogs.put(p2 + "|" + p1, Integer.valueOf(1));
   }
 
   public static int getFightNum(int p1, int p2)
   {
     int num = 0;
     if (fightLogs.containsKey(p1 + "|" + p2))
       num = ((Integer)fightLogs.get(p1 + "|" + p2)).intValue();
     else if (fightLogs.containsKey(p2 + "|" + p1)) {
       num += ((Integer)fightLogs.get(p2 + "|" + p1)).intValue();
     }
     return num;
   }
 
   public static void putStage3Online(ChiBiUser user)
   {
     if (user != null) {
       user.setLastonlinetime(System.currentTimeMillis());
       onlineSession.put(Integer.valueOf(user.getId()), user);
     }
   }
 
   public static void addFightPlayer(int playerid)
   {
     if (!fightedPlayer.containsKey(Integer.valueOf(playerid)))
       fightedPlayer.put(Integer.valueOf(playerid), Integer.valueOf(playerid));
   }
 
   public static int getFightSectid(int sectid)
   {
     if (fightlist != null) {
       for (FightResult bean : fightlist) {
         if ((bean.getSect1() == sectid) || (bean.getDeputy_sect1() == sectid))
           return bean.getSect2();
         if ((bean.getSect2() == sectid) || (bean.getDeputy_sect2() == sectid)) {
           return bean.getSect1();
         }
       }
     }
     return 0;
   }
 
   public static String getSectLianMengJunName(int sectid) {
     if (fightlist != null) {
       for (FightResult bean : fightlist) {
         if ((bean.getSect1() == sectid) || (bean.getDeputy_sect1() == sectid))
           return bean.getSect1LianMengJunName();
         if ((bean.getSect2() == sectid) || (bean.getDeputy_sect2() == sectid)) {
           return bean.getSect2LianMengJunName();
         }
       }
     }
     return "";
   }
 
   public static boolean isFighting() {
     return (fightlist != null) && ((isFinalFighting()) || (isSecondFighting()) || (isFirstFighting()));
   }
 
   public static boolean isFinalFighting() {
     if (state == 36) {
       return true;
     }
     return false;
   }
 
   public static boolean isSecondFighting() {
     if (state == 26) {
       return true;
     }
     return false;
   }
 
   public static boolean isFirstFighting() {
     if (state == 16) {
       return true;
     }
     return false;
   }
 
   public static boolean isStage3FightTime() {
     if (stage3fight != null) {
       return System.currentTimeMillis() > stage3fight.getFight_date().getTime();
     }
     return false;
   }
 
   public static boolean isFightTime() {
     if (fightObj != null) {
       return System.currentTimeMillis() > fightObj.getFight_date().getTime();
     }
     return false;
   }
 
   public static int getStage3SieWinTimes(int winer_side) {
     return JgdyActivityDAO.getStage3SieWinTimes(winer_side);
   }
 
   public static boolean insertPlayerPkLogs(int actareaid, int player1, String name1, int player2, String name2, int winer) {
     return JgdyActivityDAO.insertPlayerPkLogs(actareaid, player1, name1, player2, name2, winer);
   }
 
   public static SectPkUser getSectPkUser(int roleid) {
     if (tempSession.containsKey(Integer.valueOf(roleid))) {
       return (SectPkUser)tempSession.get(Integer.valueOf(roleid));
     }
     return null;
   }
 
   public static JgdyActivityArea getFightObj() {
     return fightObj;
   }
 
   public static boolean increatePlyaerExploit(int playerid, int exploit) {
     return JgdyActivityDAO.increatePlyaerExploit(playerid, exploit);
   }
 
   public static boolean descreatePlyaerExploit(int playerid, int exploit) {
     return JgdyActivityDAO.descreatePlyaerExploit(playerid, exploit);
   }
 
   public static ArrayList<JgdyActivityFightLogs> getJgdyReligionRank() {
     return JgdyActivityDAO.getJgdyReligionRank();
   }
 
   public static boolean insertPlayerFightLogs(int religionid, int playerid, String playername) {
     return JgdyActivityDAO.insertPlayerFightLogs(religionid, playerid, playername);
   }
 
   public static int getJgdyActivityFightRank(int exploit) {
     return JgdyActivityDAO.getJgdyActivityFightRank(exploit);
   }
 
   public static JgdyActivityFightLogs getJgdyActivityFightLogsByUid(int playerid) {
     return JgdyActivityDAO.getJgdyActivityFightLogsByUid(playerid);
   }
 
   public static ArrayList<JgdyActivityFightLogs> getPlayerPkList(int playerid, int religion, int begin, int length) {
     return JgdyActivityDAO.getPlayerPkList(playerid, religion, begin, length);
   }
 
   public static boolean isReligionAllowFight(int religion) {
     ArrayList list = getJgdyActivityArea();
     for (JgdyActivityArea bean : list) {
       if (bean.getOccupant() == religion) {
         return false;
       }
     }
     return true;
   }
 
   public static void terminateCacheObject() {
     FluctuantCache.getInstance().terminateCacheObject("getJgdyActivityArea");
   }
 
   public static boolean isAllowEnterAdversary(int sectid)
   {
     Enumeration e = getSectOlinePlayer(sectid);
     if (e != null) {
       while (e.hasMoreElements()) {
         SectPkUser user = (SectPkUser)e.nextElement();
         if ((user != null) && (user.getPosition() == 0) && (!user.isFight())) {
           return false;
         }
       }
     }
     return true;
   }
 
   public static ArrayList<SectPkUser> getSectWaitPlayer(int sectid, int position) {
     ArrayList list = new ArrayList();
     Enumeration e = getSectOlinePlayer(sectid);
     if (e != null) {
       while (e.hasMoreElements()) {
         SectPkUser user = (SectPkUser)e.nextElement();
         if ((user != null) && (!user.isFight()) && (user.getPosition() == position)) {
           list.add(user);
         }
       }
     }
     return list;
   }
 
   public static ArrayList<SectPkUser> getSectFightingPlayer(int sectid, int position) {
     ArrayList list = new ArrayList();
     Enumeration e = getSectOlinePlayer(sectid);
     if (e != null) {
       while (e.hasMoreElements()) {
         SectPkUser user = (SectPkUser)e.nextElement();
         if ((user != null) && (user.isFight()) && (user.getPosition() == position)) {
           list.add(user);
         }
       }
     }
     return list;
   }
 
   public static int getSectPlayerCountInPosition(int sectid, int position) {
     int i = 0;
     Enumeration e = getSectOlinePlayer(sectid);
     if (e != null) {
       while (e.hasMoreElements()) {
         SectPkUser user = (SectPkUser)e.nextElement();
         if ((user != null) && (user.getPosition() == position)) {
           i++;
         }
       }
     }
     return i;
   }
 
   public static Enumeration getSectOlinePlayer(int sectid) {
     Hashtable user = (Hashtable)sectOnlinPlayer.get(Integer.valueOf(sectid));
     if (user != null) {
       return user.elements();
     }
     return null;
   }
 
   public static void removeSectPlayer(int sectid, int player) {
     Hashtable user = (Hashtable)sectOnlinPlayer.get(Integer.valueOf(sectid));
     if (user != null)
       user.remove(Integer.valueOf(player));
   }
 
   public static void setLastFightTime(int sectid)
   {
     lastFightTime.put(Integer.valueOf(sectid), Long.valueOf(System.currentTimeMillis()));
   }
 
   public static void terminateOnline(int key) {
     tempSession.remove(Integer.valueOf(key));
   }
 
   public static void terminateStage3Online(int key) {
     onlineSession.remove(Integer.valueOf(key));
   }
 
   public static ArrayList<JgdyActivityArea> getJgdyActivityArea() {
     ArrayList list = null;
     String key = "getJgdyActivityArea";
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = JgdyActivityDAO.getJgdyActivityArea();
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.JgdyActivity
 * JD-Core Version:    0.6.2
 */