 package com.game.xiyou.fight;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.GameDaXiaoComparator;
 import com.game.xiyou.bean.GameDaXiaoRcd;
 import com.game.xiyou.bean.GameDaXiaoRnd;
 import com.game.xiyou.bean.GameDaXiaoUser;
 import com.game.xiyou.bean.GameDaXiaoWager;
 import com.game.xiyou.bean.GameDaXiaoWinner;
 import com.game.xiyou.bean.GameDaXiaoWinnerComparator;
 import com.game.xiyou.bean.MatchSchedule;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Collections;
 import java.util.Comparator;
 import java.util.Date;
 import java.util.GregorianCalendar;
 
 public class GameDaXiao
 {
   private static int match_id;
   private static long startTime = -1L;
   private static long endTime;
   private static long curRndEndTime;
   private static boolean initFlag = false;
   private static boolean messageFlag = false;
   private static MatchSchedule schedule;
   private static Object roundListLock = new Object();
   private static Object userListLock = new Object();
   private static Object winnerListLock = new Object();
   private static ArrayList<GameDaXiaoRnd> roundList = new ArrayList();
   private static ArrayList<GameDaXiaoUser> userList = new ArrayList();
   private static ArrayList<GameDaXiaoWinner> winnerList = new ArrayList();
 
   public static void init()
   {
     if (initFlag)
     {
       return;
     }
 
     schedule = getGameDaXiaoSchedule(5);
     if ((schedule == null) || (schedule.getId() == 0))
     {
       return;
     }
 
     setMatchId(schedule.getId());
     setStartTime(schedule.getBegin().getTime());
     setEndTime(schedule.getEnd().getTime());
 
     addRound();
 
     initFlag = true;
   }
 
   public static void run()
   {
     if (!isStart())
     {
       return;
     }
 
     sendMessage();
 
     if (!isRndEnd())
     {
       return;
     }
 
     rndSettle();
 
     if (getRndListSize() >= 30)
     {
       matchSettle();
       resetMatch();
       return;
     }
 
     addRound();
   }
 
   public static void resetSchedule()
   {
     schedule = getGameDaXiaoSchedule(5);
     if ((schedule == null) || (schedule.getId() == 0))
     {
       return;
     }
 
     setMatchId(schedule.getId());
     setStartTime(schedule.getBegin().getTime());
     setEndTime(schedule.getEnd().getTime());
   }
 
   public static int getMatchID()
   {
     return match_id;
   }
 
   public static void setMatchId(int id)
   {
     match_id = id;
   }
 
   public static int getCurMatchTime()
   {
     return schedule.getTimes();
   }
 
   public static long getStartTime()
   {
     return startTime;
   }
 
   public static boolean isStart()
   {
     if ((System.currentTimeMillis() < startTime) || (0L == startTime) || (schedule == null) || (schedule.getId() == 0))
     {
       return false;
     }
 
     return true;
   }
 
   public static boolean isStartDate()
   {
     Calendar b = new GregorianCalendar();
 
     b.setTimeInMillis(startTime);
     if ((Calendar.getInstance().get(1) == b.get(1)) && (Calendar.getInstance().get(2) == b.get(2)) && 
       (Calendar.getInstance().get(5) == b.get(5)))
     {
       return true;
     }
 
     return false;
   }
 
   public static String getStartLeavingTime()
   {
     String str = new String();
 
     if (isStart())
     {
       str = "活动正在进行,请30级后再来";
     }
     else
     {
       str = "开始还有:" + SanGuoUtil.getLeavingTime(Util.formatTime(startTime, "yyyy-MM-dd HH:mm:ss"));
     }
     return str;
   }
 
   public static void setStartTime(long bTime)
   {
     startTime = bTime;
   }
 
   public static boolean isMatchEnd()
   {
     if ((0L != startTime) && (System.currentTimeMillis() > endTime))
     {
       return true;
     }
     return false;
   }
 
   public static void setEndTime(long bTime)
   {
     endTime = bTime;
   }
 
   public static void matchSettle()
   {
     int iCounter = 0;
     int iRoleId = 0;
     int iHips = 0;
     int iTimes = schedule.getTimes();
     boolean flag1 = false;
     boolean flag2 = false;
     String str1 = new String("");
     String str2 = new String("");
     String str3 = new String("");
 
     ArrayList<GameDaXiaoUser> list = getFinalRankingList();
     if ((list == null) || (list.size() == 0))
     {
       return;
     }
 
     clearGameDaXiaoRanking();
     str1 = "第" + iTimes + "届赌神大赛活动圆满结束,";
     str2 = "恭喜";
     str3 = "恭喜";
 
     for (GameDaXiaoUser curUser : list)
     {
       iRoleId = curUser.getRoleId();
       String ur_name = TempLogic.getUserName(iRoleId);
       iHips = curUser.getHip();
       iCounter++;
       if (1 == iCounter)
       {
         TempLogic.userAddMoney(iRoleId, 1000000, 59, 1, 1);
         ChatLogic.addSystemMessage(iRoleId, "恭喜您在第" + iTimes + "届赌神大赛活动中获得冠军,得到1000000银两奖励,您真是西游的赌坛英雄!");
         str1 = str1 + "恭喜" + ur_name + "获得冠军得到1000000银两奖励,";
         updateGameDaXiaoRanking(curUser);
       }
       else if (2 == iCounter)
       {
         TempLogic.userAddMoney(iRoleId, 800000, 59, 1, 1);
         ChatLogic.addSystemMessage(iRoleId, "恭喜您在第" + iTimes + "届赌神大赛活动中获得亚军,得到800000银两奖励,您真是西游的赌坛强人!");
         str1 = str1 + ur_name + "获得亚军得到800000银两奖励,";
         updateGameDaXiaoRanking(curUser);
       }
       else if (3 == iCounter)
       {
         TempLogic.userAddMoney(iRoleId, 500000, 59, 1, 1);
         ChatLogic.addSystemMessage(iRoleId, "恭喜您在第" + iTimes + "届赌神大赛活动中获得季军,得到500000银两奖励,您真是西游的赌坛高手!");
         str1 = str1 + ur_name + "获得季军得到500000银两奖励!";
         updateGameDaXiaoRanking(curUser);
       }
       else if ((iCounter >= 4) && (iCounter <= 20))
       {
         TempLogic.userAddMoney(iRoleId, 200000, 59, 1, 1);
         ChatLogic.addSystemMessage(iRoleId, "恭喜您在第" + iTimes + "届赌神大赛活动中获得第" + iCounter + "名,得到200000银两奖励,请您再接再厉!");
         str2 = str2 + ur_name + ",";
         updateGameDaXiaoRanking(curUser);
         flag1 = true;
       }
       else if ((iCounter >= 21) && (iCounter <= 50))
       {
         TempLogic.userAddMoney(iRoleId, 100000, 59, 1, 1);
         ChatLogic.addSystemMessage(iRoleId, "恭喜您在第" + iTimes + "届赌神大赛活动中获得鼓励奖,得到100000银两奖励,下次一定再来参赛哦!");
         str3 = str3 + ur_name + ",";
         updateGameDaXiaoRanking(curUser);
         flag2 = true;
       }
       else if (iHips > 0)
       {
         User.increateRoleExp(iRoleId, iHips);
         Session ses = Session.getSession(iRoleId);
         if (ses != null)
         {
           String sid = ses.getSid();
           User.setCacheExp(sid, User.getExp(sid) + iHips);
         }
         ChatLogic.addSystemMessage(iRoleId, "您在第" + iTimes + "届赌神大赛活动中参与活动达到10局,剩余筹码转换为" + iHips + "经验奖励给您,下次一定再来参赛哦!");
       }
     }
 
     str2 = str2 + "获得4到20名,分别获得200000银两!";
     str3 = str3 + "获得21到50名,分别获得鼓励奖100000银两!";
 
     if (flag2)
     {
       ChatLogic.sendWordChat(str3);
     }
     if (flag1)
     {
       ChatLogic.sendWordChat(str2);
     }
 
     ChatLogic.sendWordChat(str1);
   }
 
   public static void resetMatch()
   {
     updateGameDaXiaoState(match_id);
     match_id = 0;
     startTime = -1L;
     endTime = 0L;
     curRndEndTime = 0L;
     initFlag = false;
     messageFlag = false;
     schedule = null;
 
     clearRndList();
     cleareWinnerList();
     init();
 
     saveGameDaXiaoWagerRcd();
     clearUserList();
   }
 
   public static GameDaXiaoRnd getRound(int num)
   {
     if ((getRndListSize() < 1) || (num < 1))
     {
       return null;
     }
     GameDaXiaoRnd round;
     synchronized (roundListLock)
     {
       round = (GameDaXiaoRnd)roundList.get(num - 1);
     }
     return round;
   }
 
   public static int getRndListSize()
   {
     int size = 0;
 
     synchronized (roundListLock)
     {
       size = roundList.size();
     }
     return size;
   }
 
   public static String getRoundEndLeavingTime()
   {
     if ((curRndEndTime < System.currentTimeMillis()) || (curRndEndTime - System.currentTimeMillis() < 10000L))
     {
       return null;
     }
     return SanGuoUtil.getLeavingTime(Util.formatTime(curRndEndTime, "yyyy-MM-dd HH:mm:ss"));
   }
 
   public static boolean isRndEnd()
   {
     if (System.currentTimeMillis() > curRndEndTime)
     {
       return true;
     }
 
     return false;
   }
 
   public static void addRound()
   {
     GameDaXiaoRnd newRound = new GameDaXiaoRnd();
     newRound.setRndNum(getRndListSize());
     newRound.dicing();
     synchronized (roundListLock)
     {
       roundList.add(newRound);
     }
 
     if (0L == curRndEndTime)
     {
       curRndEndTime = startTime;
     }
     curRndEndTime += 120000L;
   }
 
   public static void clearRndList()
   {
     synchronized (roundListLock)
     {
       roundList.clear();
     }
   }
 
   public static void rndSettle()
   {
     int wagerBonues = 0;
     int totalBonues = 0;
     int roundBonues = 0;
     boolean xiaoFlag = false;
     boolean daFlag = false;
     boolean danFlag = false;
     boolean shuangFlag = false;
     boolean baoziFlag = false;
     GameDaXiaoRnd round = getRound(getRndListSize());
 
     cleareWinnerList();
     synchronized (userListLock)
     {
       for (GameDaXiaoUser user : userList)
       {
         for (GameDaXiaoWager curWager : user.getWagerList())
         {
           if (round.getRndNum() == curWager.getRndNum())
           {
             wagerBonues = curWager.wagerSettle(round.getDice1(), round.getDice2(), round.getDice3());
             if (wagerBonues > 0)
             {
               totalBonues += wagerBonues;
               switch (curWager.getType())
               {
               case 1:
                 xiaoFlag = true;
                 break;
               case 2:
                 daFlag = true;
                 break;
               case 3:
                 danFlag = true;
                 break;
               case 4:
                 shuangFlag = true;
                 break;
               case 5:
                 baoziFlag = true;
                 break;
               }
 
               wagerBonues = 0;
             }
           }
         }
         if (totalBonues > 0)
         {
           GameDaXiaoWinner winner = new GameDaXiaoWinner();
           winner.setRoleId(user.getRoleId());
           winner.setRoleName(TempLogic.getUserName(user.getRoleId()));
           winner.setBonuse((int)(totalBonues * 0.95D));
           if (xiaoFlag)
             winner.setXiao();
           if (daFlag)
             winner.setDa();
           if (danFlag)
             winner.setDan();
           if (shuangFlag)
             winner.setShuang();
           if (baoziFlag)
             winner.setBaozi();
           synchronized (winnerListLock)
           {
             winnerList.add(winner);
           }
 
           user.addHip((int)(totalBonues * 0.95D));
           roundBonues += (int)(totalBonues * 0.95D);
 
           totalBonues = 0;
           xiaoFlag = false;
           daFlag = false;
           danFlag = false;
           shuangFlag = false;
           baoziFlag = false;
         }
       }
     }
     round.setRndBonues(roundBonues);
     round.setRndEnd();
 
     sortUserList();
     sortWinnerList();
   }
 
   public static GameDaXiaoUser getUser(int roleId)
   {
     synchronized (userListLock)
     {
       for (GameDaXiaoUser user : userList)
       {
         if (roleId == user.getRoleId())
         {
           return user;
         }
       }
     }
     return null;
   }
 
   public static void addUser(int roleId)
   {
     GameDaXiaoUser user = new GameDaXiaoUser();
 
     user.setRoleId(roleId);
     user.addHip(5000);
     synchronized (userListLock)
     {
       userList.add(user);
     }
   }
 
   public static void clearUserList()
   {
     synchronized (userListLock)
     {
       userList.clear();
     }
   }
 
   public static int getUserHip(int roleId)
   {
     GameDaXiaoUser user = getUser(roleId);
     if (user == null)
     {
       return 0;
     }
 
     return user.getHip();
   }
 
   public static void sortUserList()
   {
     synchronized (userListLock)
     {
       Comparator comp = new GameDaXiaoComparator();
       Collections.sort(userList, comp);
     }
   }
 
   public static void sortWinnerList()
   {
     synchronized (winnerListLock)
     {
       Comparator comp = new GameDaXiaoWinnerComparator();
       Collections.sort(winnerList, comp);
     }
   }
 
   public static int getUserRanking(int roleId)
   {
     int iCounter = 0;
 
     sortUserList();
     synchronized (userListLock)
     {
       for (GameDaXiaoUser user : userList)
       {
         iCounter++;
         if (user.getRoleId() == roleId)
         {
           break;
         }
       }
     }
 
     return iCounter;
   }
 
   public static ArrayList<GameDaXiaoUser> getCurRankingList()
   {
     int iCounter = 0;
     ArrayList rtnList = new ArrayList();
 
     sortUserList();
     synchronized (userListLock)
     {
       for (GameDaXiaoUser curUser : userList)
       {
         iCounter++;
         rtnList.add(curUser);
         if (iCounter >= 50)
         {
           break;
         }
       }
     }
 
     return rtnList;
   }
 
   public static ArrayList<GameDaXiaoUser> getFinalRankingList()
   {
     ArrayList rtnList = new ArrayList();
 
     sortUserList();
     synchronized (userListLock)
     {
       for (GameDaXiaoUser curUser : userList)
       {
         if (curUser.getWageredRndCnt() >= 10)
         {
           rtnList.add(curUser);
         }
       }
       Comparator comp = new GameDaXiaoComparator();
       Collections.sort(rtnList, comp);
     }
 
     return rtnList;
   }
 
   public static ArrayList<GameDaXiaoWager> getWagerRcdList(int roleId)
   {
     GameDaXiaoUser user = getUser(roleId);
     if (user == null)
     {
       return null;
     }
 
     return user.getWagerList();
   }
 
   public static void cleareWinnerList()
   {
     synchronized (winnerListLock)
     {
       winnerList.clear();
     }
   }
 
   public static ArrayList<GameDaXiaoWinner> getWinnerList()
   {
     int iCounter = 0;
     ArrayList rtnList = new ArrayList();
 
     synchronized (winnerListLock)
     {
       rtnList.addAll(winnerList);
     }
 
     return rtnList;
   }
 
   public static ArrayList<GameDaXiaoRnd> getRsltRcdList()
   {
     ArrayList rtnList = new ArrayList();
 
     synchronized (roundListLock)
     {
       for (GameDaXiaoRnd round : roundList)
       {
         rtnList.add(0, round);
       }
     }
     return rtnList;
   }
 
   public static void wager(int roleId, int type, int bet)
   {
     if ((bet == 0) || (type < 1) || (type > 5) || (roleId == 0))
     {
       return;
     }
 
     GameDaXiaoUser user = getUser(roleId);
     GameDaXiaoRnd round = getRound(getRndListSize());
     if ((user == null) || (round == null))
     {
       return;
     }
 
     GameDaXiaoWager wager = new GameDaXiaoWager();
     wager.setRoleId(roleId);
     wager.setType(type);
     wager.setWager(bet);
     wager.setRndNum(round.getRndNum());
     user.addWager(wager);
 
     user.decreaseHip(bet);
 
     round.addWagerSum(type, bet);
   }
 
   public static void sendMessage()
   {
     if (messageFlag)
     {
       return;
     }
 
     ChatLogic.broadcastOnlinePlayer(30, 200, "'赌神大赛'活动开始,您已获赠5000筹码,欢迎进入'擂台'赢取幸运大奖.");
     messageFlag = true;
   }
 
   public static MatchSchedule getGameDaXiaoSchedule(int match_id)
   {
     return SanGuoDAO.getArenaSchedule(match_id);
   }
 
   public static void updateGameDaXiaoState(int match_id)
   {
     SanGuoDAO.updateArenaScheduleByWeek(match_id, 1);
   }
 
   public static ArrayList<GameDaXiaoUser> getGameDaXiaoRecord()
   {
     return SanGuoDAO.getGameDaXiaoRecord();
   }
 
   public static void updateGameDaXiaoRanking(GameDaXiaoUser user)
   {
     SanGuoDAO.updateGameDaXiaoRanking(user);
   }
 
   public static void clearGameDaXiaoRanking()
   {
     SanGuoDAO.clearGameDaXiaoRanking();
   }
 
   public static void clearGameDaXiaoWagerRcd()
   {
     SanGuoDAO.clearGameDaXiaoWagerRcd();
   }
 
   public static GameDaXiaoRcd getLastWagerRcd(int roleId)
   {
     return SanGuoDAO.getGameDaXiaoWagerRcd(roleId);
   }
 
   public static void saveGameDaXiaoWagerRcd()
   {
     int iTimes = 0;
     clearGameDaXiaoWagerRcd();
 
     synchronized (userListLock)
     {
       for (GameDaXiaoUser user : userList)
       {
         iTimes = user.getWageredRndCnt();
         SanGuoDAO.insertGameDaXiaoWagerRcd(user.getRoleId(), iTimes, user.getHip());
         iTimes = 0;
       }
     }
   }
 
   public static void setCurRndEndTimeZero()
   {
     curRndEndTime = 0L;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.fight.GameDaXiao
 * JD-Core Version:    0.6.2
 */