 package com.game.xiyou.bean;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Collections;
 import java.util.Comparator;
 import java.util.Date;
 import java.util.GregorianCalendar;
 
 public class GameAnswer
 {
   private static int match_id;
   private static long startTime;
   private static long endTime;
   private static long secondTimer5;
   private static boolean initFlag = false;
   private static boolean messageFlag = false;
   private static boolean runningFlag = true;
   private static MatchSchedule schedule;
   private static Object userListLock = new Object();
   private static Object easyListLock = new Object();
   private static Object midListLock = new Object();
   private static Object hardListLock = new Object();
   private static Object rankingListLock = new Object();
   private static ArrayList<GameAnswerUser> rankingList = new ArrayList();
   private static ArrayList<GameAnswerUser> userList = new ArrayList();
   private static ArrayList<GameAnswerQuestion> easyQuestionList;
   private static ArrayList<GameAnswerQuestion> midQuestionList;
   private static ArrayList<GameAnswerQuestion> hardQuestionList;
 
   public static void init()
   {
     if (initFlag)
     {
       return;
     }
 
     schedule = getGameAnswerSchedule(6);
     if (schedule == null)
     {
       return;
     }
 
     setMatchId(schedule.getId());
     setStartTime(schedule.getBegin().getTime());
     setEndTime(schedule.getEnd().getTime());
     initQuestion();
     secondTimer5 = System.currentTimeMillis() + 5000L;
 
     initFlag = true;
   }
 
   public static void run()
   {
     if (!isMatchStart())
     {
       return;
     }
 
     sendMessage();
     runningFlag = true;
 
     if (System.currentTimeMillis() > secondTimer5)
     {
       sortRankingList();
       secondTimer5 += 5000L;
     }
 
     if (isMatchEnd())
     {
       matchSettle();
       matchReset();
       return;
     }
   }
 
   public static void resetSchedule()
   {
     schedule = getGameAnswerSchedule(5);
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
 
   public static long getStartTime()
   {
     return startTime;
   }
 
   public static void setStartTime(long bTime)
   {
     startTime = bTime;
   }
 
   public static long getEndTime()
   {
     return endTime;
   }
 
   public static void setEndTime(long bTime)
   {
     endTime = bTime;
   }
 
   public static boolean isMatchStart()
   {
     if ((System.currentTimeMillis() < startTime) || (0L == startTime))
     {
       return false;
     }
 
     return true;
   }
 
   public static boolean isMatchEnd()
   {
     if ((0L != startTime) && (0L != endTime) && (System.currentTimeMillis() > startTime) && (System.currentTimeMillis() > endTime))
     {
       return true;
     }
 
     return false;
   }
 
   public static boolean isMatchRunning()
   {
     return runningFlag;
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
 
   public static boolean isStartMonth()
   {
     Calendar b = new GregorianCalendar();
 
     b.setTimeInMillis(startTime);
     if ((Calendar.getInstance().get(1) == b.get(1)) && (Calendar.getInstance().get(2) == b.get(2)))
     {
       return true;
     }
 
     return false;
   }
 
   public static String getStartLeavingTime()
   {
     String str = new String();
 
     if (isMatchStart())
     {
       str = "活动正在进行";
     }
     else
     {
       str = "开始还有:" + SanGuoUtil.getLeavingTime(Util.formatTime(startTime, "yyyy-MM-dd HH:mm:ss"));
     }
     return str;
   }
 
   public static void matchSettle()
   {
     int iCounter = 0;
     int iRoleId = 0;
     boolean flag1 = false;
     boolean flag2 = false;
     String str1 = new String("");
     String str2 = new String("");
     String str3 = new String("");
 
     ArrayList list = getFinalRankingList();
 
     clearGameAnswerRankingRecord();
     if ((list == null) || (list.size() == 0))
     {
       return;
     }
 
     str1 = "第" + schedule.getTimes() + "届'文曲星'活动圆满结束,";
     str2 = "恭喜";
     str3 = "恭喜";
 
     for (GameAnswerUser curUser : list)
     {
       iRoleId = curUser.getRoleId();
       String ur_name = TempLogic.getUserName(iRoleId);
       iCounter++;
       if (1 == iCounter)
       {
         TempLogic.userAddMoney(iRoleId, 800000, 58, 1, 1);
         ChatLogic.addSystemMessage(iRoleId, "恭喜您在第" + schedule.getTimes() + "届'文曲星'活动中获得冠军,得到800000银两奖励,您真是西游的文坛巨匠!");
         str1 = str1 + "恭喜" + ur_name + "获得冠军得到800000银两奖励,";
         updateGameAnswerRankingRecord(curUser, iCounter);
       }
       else if (2 == iCounter)
       {
         TempLogic.userAddMoney(iRoleId, 500000, 58, 1, 1);
         ChatLogic.addSystemMessage(iRoleId, "恭喜您在第" + schedule.getTimes() + "届'文曲星'活动中获得亚军,得到500000银两奖励,您真是西游的文坛强人!");
         str1 = str1 + ur_name + "获得亚军得到500000银两奖励,";
         updateGameAnswerRankingRecord(curUser, iCounter);
       }
       else if (3 == iCounter)
       {
         TempLogic.userAddMoney(iRoleId, 300000, 58, 1, 1);
         ChatLogic.addSystemMessage(iRoleId, "恭喜您在第" + schedule.getTimes() + "届'文曲星'活动中获得季军,得到300000银两奖励,您真是西游的文坛高手!");
         str1 = str1 + ur_name + "获得季军得到300000银两奖励!";
         updateGameAnswerRankingRecord(curUser, iCounter);
       }
       else if ((iCounter >= 4) && (iCounter <= 13))
       {
         TempLogic.userAddMoney(iRoleId, 100000, 58, 1, 1);
         ChatLogic.addSystemMessage(iRoleId, "恭喜您在第" + schedule.getTimes() + "届'文曲星'活动中获得第" + iCounter + "名,得到100000银两奖励,请您再接再厉!");
         str2 = str2 + ur_name + ",";
         updateGameAnswerRankingRecord(curUser, iCounter);
         flag1 = true;
       }
       else if ((iCounter >= 14) && (iCounter <= 33))
       {
         TempLogic.userAddMoney(iRoleId, 50000, 58, 1, 1);
         ChatLogic.addSystemMessage(iRoleId, "恭喜您在第" + schedule.getTimes() + "届博学文试中获得鼓励奖,得到50000银两奖励,下次一定再来参赛哦!");
         str3 = str3 + ur_name + ",";
         updateGameAnswerRankingRecord(curUser, iCounter);
         flag2 = true;
       }
       else
       {
         int curUserPoint = curUser.getPoint();
         TempLogic.userAddMoney(iRoleId, curUserPoint * 100, 58, 1, 1);
         ChatLogic.addSystemMessage(iRoleId, "您在第" + schedule.getTimes() + "届'文曲星'活动中答对" + curUserPoint + "题,获得" + 100 * curUserPoint + "银两奖励,下次一定再来参赛哦!");
       }
     }
     str2 = str2 + "获得4到13名,分别获得100000银两!";
     str3 = str3 + "获得14到33名,分别获得鼓励奖50000银两!";
 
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
 
   public static void matchReset()
   {
     updateGameAnswerSchedule(match_id);
 
     match_id = 0;
     startTime = 0L;
     endTime = 0L;
     secondTimer5 = 0L;
     initFlag = false;
     messageFlag = false;
     runningFlag = false;
 
     clearUserList();
     clearEasyList();
     clearMidList();
     clearHardList();
   }
 
   public static void matchResetWithoutTime()
   {
     match_id = 0;
     startTime = 0L;
     endTime = 0L;
     initFlag = false;
     messageFlag = false;
     runningFlag = false;
 
     clearUserList();
     clearEasyList();
     clearMidList();
     clearHardList();
   }
 
   public static void sendMessage()
   {
     if (messageFlag)
     {
       return;
     }
 
     messageFlag = true;
   }
 
   public static GameAnswerUser addUser(int roleId)
   {
     GameAnswerUser user = new GameAnswerUser();
 
     user.setRoleId(roleId);
     user.initUserQuestionList();
 
     synchronized (userListLock)
     {
       userList.add(user);
     }
     return user;
   }
 
   public static GameAnswerUser getUser(int roleId)
   {
     GameAnswerUser user = null;
     synchronized (userListLock)
     {
       for (GameAnswerUser curUser : userList)
       {
         if (roleId == curUser.getRoleId())
         {
           user = curUser;
         }
       }
     }
 
     return user;
   }
 
   public static void sortRankingList()
   {
     clearRankingList();
     synchronized (rankingListLock)
     {
       synchronized (userListLock)
       {
         rankingList.addAll(userList);
       }
 
       Comparator comp = new GameAnswerPointComparator();
       Collections.sort(rankingList, comp);
     }
   }
 
   public static void sortFinalRankingList()
   {
     clearRankingList();
     synchronized (rankingListLock)
     {
       synchronized (userListLock)
       {
         rankingList.addAll(userList);
       }
 
       Comparator comp = new GameAnswerComparator();
       Collections.sort(rankingList, comp);
     }
   }
 
   public static void clearRankingList()
   {
     synchronized (rankingListLock)
     {
       rankingList.clear();
     }
   }
 
   public static void clearUserList()
   {
     synchronized (userListLock)
     {
       userList.clear();
     }
   }
 
   public static int getUserRanking(int roleId)
   {
     int iCounter = 0;
 
     synchronized (rankingListLock)
     {
       for (GameAnswerUser user : rankingList)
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
 
   public static ArrayList<GameAnswerUser> getCurRankingList()
   {
     ArrayList rtnList = new ArrayList();
 
     synchronized (rankingListLock)
     {
       rtnList.addAll(rankingList);
     }
 
     return rtnList;
   }
 
   public static ArrayList<GameAnswerUser> getFinalRankingList()
   {
     ArrayList rtnList = new ArrayList();
 
     sortFinalRankingList();
     synchronized (rankingListLock)
     {
       rtnList.addAll(rankingList);
     }
 
     return rtnList;
   }
 
   public static void initQuestion()
   {
     easyQuestionList = SanGuoDAO.getQuestionList(1);
     midQuestionList = SanGuoDAO.getQuestionList(2);
     hardQuestionList = SanGuoDAO.getQuestionList(3);
   }
 
   public static ArrayList<GameAnswerQuestion> getEasyQuestions(int maxNum)
   {
     int count = 0;
     ArrayList tmpList = new ArrayList();
     ArrayList rtnList = new ArrayList();
 
     synchronized (easyListLock)
     {
       tmpList.addAll(easyQuestionList);
     }
 
     for (count = 0; count < maxNum; count++)
     {
       int rand = (int)(tmpList.size() * Math.random());
       GameAnswerQuestion question = new GameAnswerQuestion();
 
       question = (GameAnswerQuestion)tmpList.get(rand);
       rtnList.add(question);
       tmpList.remove(rand);
     }
 
     tmpList.clear();
     return rtnList;
   }
 
   public static void clearEasyList()
   {
     synchronized (easyListLock)
     {
       easyQuestionList.clear();
     }
   }
 
   public static ArrayList<GameAnswerQuestion> getMidQuestions(int maxNum)
   {
     int count = 0;
     ArrayList tmpList = new ArrayList();
     ArrayList rtnList = new ArrayList();
 
     synchronized (midListLock)
     {
       tmpList.addAll(midQuestionList);
     }
 
     for (count = 0; count < maxNum; count++)
     {
       int rand = (int)(tmpList.size() * Math.random());
       GameAnswerQuestion question = new GameAnswerQuestion();
 
       question = (GameAnswerQuestion)tmpList.get(rand);
       rtnList.add(question);
       tmpList.remove(rand);
     }
 
     tmpList.clear();
     return rtnList;
   }
 
   public static void clearMidList()
   {
     synchronized (midListLock)
     {
       midQuestionList.clear();
     }
   }
 
   public static ArrayList<GameAnswerQuestion> getHardQuestions(int maxNum)
   {
     int count = 0;
     ArrayList tmpList = new ArrayList();
     ArrayList rtnList = new ArrayList();
 
     synchronized (hardListLock)
     {
       tmpList.addAll(hardQuestionList);
     }
 
     for (count = 0; count < maxNum; count++)
     {
       int rand = (int)(tmpList.size() * Math.random());
       GameAnswerQuestion question = new GameAnswerQuestion();
 
       question = (GameAnswerQuestion)tmpList.get(rand);
       rtnList.add(question);
       tmpList.remove(rand);
     }
 
     tmpList.clear();
     return rtnList;
   }
 
   public static void clearHardList()
   {
     synchronized (hardListLock)
     {
       hardQuestionList.clear();
     }
   }
 
   public static MatchSchedule getGameAnswerSchedule(int match_id)
   {
     return SanGuoDAO.getArenaSchedule(match_id);
   }
 
   public static void updateGameAnswerSchedule(int match_id)
   {
     SanGuoDAO.updateArenaScheduleByWeek(match_id, 1);
   }
 
   public static ArrayList<GameAnswerUser> getGameAnswerRankingRecord()
   {
     return SanGuoDAO.getGameAnswerRecord();
   }
 
   public static void updateGameAnswerRankingRecord(GameAnswerUser user, int num)
   {
     SanGuoDAO.updateGameAnswerRanking(user, num);
   }
 
   public static void clearGameAnswerRankingRecord()
   {
     SanGuoDAO.clearGameAnswerRanking();
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.bean.GameAnswer
 * JD-Core Version:    0.6.2
 */