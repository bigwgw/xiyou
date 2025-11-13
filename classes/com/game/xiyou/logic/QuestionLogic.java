 package com.game.xiyou.logic;
 
 import com.game.xiyou.bean.QuestionBean;
 import com.game.xiyou.bean.QuestionTime;
 import com.game.xiyou.bean.RoleCount;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.QuestionDAO;
 import com.mag8.cache.engine.FluctuantCache;
 import com.mag8.cache.engine.PermanentCache;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.Random;
 
 public class QuestionLogic
 {
   public static boolean isAnswered(int role_id, int qid)
   {
     boolean flag = false;
 
     String key = "getAnswered|" + role_id;
     ArrayList list = null;
     if ((list = (ArrayList)PermanentCache.getInstance()
       .getCacheObject(key)) != null) {
       if (list != null) {
         for (int i = 0; i < list.size(); i++) {
           if (((Integer)list.get(i)).intValue() == qid) {
             flag = true;
           }
         }
       }
     }
 
     return flag;
   }
 
   public static ArrayList<Integer> getAnswered(int role_id, int qid) {
     ArrayList list = new ArrayList();
     String key = "getAnswered|" + role_id;
     if ((ArrayList)PermanentCache.getInstance().getCacheObject(
       key) == null)
     {
       list.add(Integer.valueOf(qid));
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     else {
       list.add(Integer.valueOf(qid));
       PermanentCache.getInstance().terminateCacheObject(key);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<Integer> selectJoinRole()
   {
     return QuestionDAO.selectJoinRoleDAO();
   }
 
   public static void updateQuestionState(int state, int qid)
   {
     QuestionDAO.updateQuestionStateDAO(state, qid);
   }
 
   public static void updateQuestion(String name, String answer, String error1, String error2, String error3, int difficulty, int qid)
   {
     QuestionDAO.updateQuestionDAO(name, answer, error1, error2, error3, 
       difficulty, qid);
   }
 
   public static void removeQuestion(int id)
   {
     QuestionDAO.deleteQuestionDAO(id);
   }
 
   public static ArrayList<QuestionBean> QueryQuestion(int difficulty)
   {
     return QuestionDAO.queryQuestionsDAO(difficulty);
   }
 
   public static QuestionBean getQuestionAnswer(int qid)
   {
     return QuestionDAO.getQuestionAnswerDAO(qid);
   }
 
   public static void saveAnswerinfo(int role_id, ArrayList<Object> list, int type)
   {
     String key = "saveAnswerinfo|" + role_id + "|" + type;
     if (type == 2) {
       PermanentCache.getInstance().terminateCacheObject(key);
       PermanentCache.getInstance().putCacheObject(key, list);
     }
     if (((type == 1) || (type == 3)) && 
       ((ArrayList)PermanentCache.getInstance()
       .getCacheObject(key) == null))
       PermanentCache.getInstance().putCacheObject(key, list);
   }
 
   public static ArrayList<Object> loadAnswerinfo(int role_id, int type)
   {
     String key = "saveAnswerinfo|" + role_id + "|" + type;
     ArrayList list = (ArrayList)
       PermanentCache.getInstance().getCacheObject(key);
     return list;
   }
 
   public static void clear(int role_id, int type)
   {
     String key = "saveAnswerinfo|" + role_id + "|" + type;
     PermanentCache.getInstance().terminateCacheObject(key);
   }
 
   public static int getUserAnswerItem(int role_id)
   {
     Integer count = Integer.valueOf(0);
     String key = "getUserAnswerItem|" + role_id;
     if ((count = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       count = Integer.valueOf(QuestionDAO.getAnsweredQuestionDAO(getCurrentlyId(), 
         role_id));
       FluctuantCache.getInstance().putCacheObject(key, count);
     }
     return count.intValue();
   }
 
   public static Date getNextTime()
   {
     Date date = new Date();
     date = QuestionDAO.reloadStartTimeDAO();
     return date;
   }
 
   public static void bonus()
   {
     Date nexttime = getNextTime();
     Date now = new Date();
     if (nexttime.before(now))
     {
       QuestionDAO.updateStartTimeDAO();
 
       ArrayList list = 
         QuestionDAO.getRoleCountDAO(getCurrentlyId());
       if ((list == null) || (list.size() < 1)) {
         return;
       }
       for (int i = 0; i < list.size(); i++) {
         TempLogic.userAddMoney(((RoleCount)list.get(i)).getRole_id(), ((RoleCount)list.get(i))
           .getCount() * 100, 58, 0, 0);
         ChatLogic.addPrivateChat(1000, "系统", ((RoleCount)list.get(i)).getRole_id(), 
           "", "恭喜您获得此次文试会积分" + 
           ((RoleCount)list.get(i)).getCount() + ",系统奖励您" + 
           ((RoleCount)list.get(i)).getCount() * 100 + "两银!");
       }
       ArrayList lll = selectJoinRole();
       for (int i = 0; i < lll.size(); i++) {
         String key = "getQuestions|" + lll.get(i) + "|" + 
           getCurrentlyId();
         String key1 = "getAnswered|" + lll.get(i);
         PermanentCache.getInstance().terminateCacheObject(key1);
         PermanentCache.getInstance().terminateCacheObject(key);
       }
       StringBuffer sb1 = new StringBuffer();
       StringBuffer sb2 = new StringBuffer();
       if (list.size() >= 4) {
         sb2.append("获得文试会第4");
       }
       if (list.size() >= 5) {
         sb2.append("至" + (list.size() > 13 ? 13 : list.size()));
       }
       if (list.size() >= 4) {
         sb2.append("名玩家:");
       }
       StringBuffer sb3 = new StringBuffer();
       sb3.append("获得文试会幸运奖玩家:");
       for (int i = 0; (i < 13) && (i < list.size()); i++)
       {
         if (i == 0) {
           TempLogic.userAddMoney(((RoleCount)list.get(i)).getRole_id(), 800000, 
             58, 0, 0);
           ChatLogic.addPrivateChat(1000, "系统", ((RoleCount)list.get(i))
             .getRole_id(), "", 
             Util.filterString("恭喜您获得文试会冠军,系统奖励您800000两银!"));
           sb1.append("文试会比赛结束,");
           sb1.append("冠军" + 
             User.loadUserRole(((RoleCount)list.get(i)).getRole_id())
             .getName() + "获得800000两银");
         }
 
         if (i == 1) {
           TempLogic.userAddMoney(((RoleCount)list.get(i)).getRole_id(), 500000, 
             58, 0, 0);
           ChatLogic.addPrivateChat(1000, "系统", ((RoleCount)list.get(i))
             .getRole_id(), "", 
             Util.filterString("恭喜您获得文试会亚军,系统奖励您500000两银!"));
           sb1.append(",亚军" + 
             User.loadUserRole(((RoleCount)list.get(i)).getRole_id())
             .getName() + "获得500000两银");
         }
 
         if (i == 2) {
           TempLogic.userAddMoney(((RoleCount)list.get(i)).getRole_id(), 300000, 
             58, 0, 0);
           ChatLogic.addPrivateChat(1000, "系统", ((RoleCount)list.get(i))
             .getRole_id(), "", 
             Util.filterString("恭喜您获得文试会季军,系统奖励您300000两银!"));
           sb1.append(",季军" + 
             User.loadUserRole(((RoleCount)list.get(i)).getRole_id())
             .getName() + "获得300000两银");
         }
 
         if ((i >= 3) && (i <= 12) && (i < list.size())) {
           TempLogic.userAddMoney(((RoleCount)list.get(i)).getRole_id(), 100000, 
             58, 0, 0);
           sb2.append(User.loadUserRole(((RoleCount)list.get(i)).getRole_id())
             .getName() + ",");
           ChatLogic.addPrivateChat(1000, "系统", ((RoleCount)list.get(i))
             .getRole_id(), "", "恭喜您获得文试会第" + (
             i + 1) + "名,系统奖励您100000两银!");
         }
       }
       if (list.size() >= 1) {
         sb1.append(".");
         ChatLogic.sendWordChat(sb1.toString());
       }
       if (list.size() >= 4) {
         if (list.size() >= 5) {
           sb2.append("每人");
         }
         sb2.append("获得100000两银.");
         ChatLogic.sendWordChat(sb2.toString());
       }
       int length = list.size();
       for (int i = 0; (i < 13) && (i < length); i++) {
         list.remove(0);
       }
 
       if (list.size() >= 1) {
         sb3.append("获得文试会幸运奖玩家:");
         int size = list.size();
         for (int i = 0; (i < 20) && (i < size); i++)
         {
           if (i >= list.size())
           {
             break;
           }
 
           int rand = (int)(Math.random() * (size > 20 ? 20 : size - 
             i));
           TempLogic.userAddMoney(((RoleCount)list.get(i)).getRole_id(), 50000, 58, 
             0, 0);
           sb3.append(User.loadUserRole(((RoleCount)list.get(i)).getRole_id())
             .getName() + ",");
           ChatLogic.addPrivateChat(1000, "系统", ((RoleCount)list.get(i))
             .getRole_id(), "", 
             Util.filterString("恭喜您获得文试会幸运奖,系统奖励您50000两银!"));
           list.remove(rand);
         }
 
         sb3.append("每人获得50000两银.");
         ChatLogic.sendWordChat(sb3.toString());
       }
 
       String key = "getNextTime";
       FluctuantCache.getInstance().terminateCacheObject(key);
       String key1 = "getQuestions";
       PermanentCache.getInstance().terminateCacheObject(key1);
       String key3 = "getstarttime";
       FluctuantCache.getInstance().terminateCacheObject(key3);
     }
   }
 
   public static String lefttime()
   {
     int bill = isRightTime();
     int time = 0;
     String msg = "";
     if (bill == 1) {
       QuestionTime bean = new QuestionTime();
       String key = "getstarttime";
       if ((bean = (QuestionTime)FluctuantCache.getInstance()
         .getCacheObject(key)) == null) {
         bean = QuestionDAO.isRightTimeDAO();
         FluctuantCache.getInstance().putCacheObject(key, bean);
       }
       long starttime = bean.getStarttime();
       long currentstart = System.currentTimeMillis() / 1000L;
       time = (int)(starttime + 1800L - currentstart);
 
       msg = "距离活动结束还有";
     } else if (bill == 2) {
       QuestionTime bean = new QuestionTime();
       String key = "getstarttime";
       if ((bean = (QuestionTime)FluctuantCache.getInstance()
         .getCacheObject(key)) == null) {
         bean = QuestionDAO.isRightTimeDAO();
         FluctuantCache.getInstance().putCacheObject(key, bean);
       }
       long starttime = bean.getStarttime();
       long currentstart = System.currentTimeMillis() / 1000L;
       time = (int)(starttime - currentstart);
 
       msg = "开始还有"; } else {
       if (bill == 3) {
         return "活动已结束,请期待下次活动";
       }
       return "";
     }
     int day = 0;
     int hour = 0;
     int minute = 0;
     int second = 0;
     if (time > 0) {
       second = time % 60;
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
     if (second != 0) {
       sb.append(second + "秒");
     }
     return sb.toString();
   }
 
   public static int isRightTime()
   {
     QuestionTime bean = new QuestionTime();
     String key = "getstarttime";
     if ((bean = (QuestionTime)FluctuantCache.getInstance().getCacheObject(
       key)) == null) {
       bean = QuestionDAO.isRightTimeDAO();
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
     long starttime = bean.getStarttime();
     long endtime = starttime + 1800L;
     long currenttime = System.currentTimeMillis() / 1000L;
     if ((currenttime > starttime) && (currenttime < endtime))
       return 1;
     if ((currenttime > starttime - 86400L) && 
       (currenttime <= starttime))
       return 2;
     if (currenttime > starttime + 1800L) {
       return 3;
     }
     return 0;
   }
 
   public static int answerQuestion(int role_id, String answer, int qid)
   {
     int flag = 0;
     QuestionBean bean = new QuestionBean();
     ArrayList list = getQuestions(role_id);
     for (int i = 0; i < list.size(); i++) {
       if (((QuestionBean)list.get(i)).getId() == qid) {
         bean = (QuestionBean)list.get(i);
       }
     }
     int rolenum = getUserAnswerItem(role_id);
     int sysnum = 50 < getQuestions(role_id).size() ? 50 : getQuestions(
       role_id).size();
 
     if ((bean != null) && (answer != null) && (bean.getRight() != null) && 
       (bean.getRight().equals(answer)))
     {
       flag = 1;
       QuestionDAO.insertAnswerLogDAO(getCurrentlyId(), qid, role_id, 1);
       boolean br = QuestionDAO.isCountDAO(getCurrentlyId(), role_id);
       if (br)
         QuestionDAO.updateAnswerCountDAO(getCurrentlyId(), role_id);
       else
         QuestionDAO.insertAnswerCountDAO(getCurrentlyId(), role_id);
     }
     else
     {
       QuestionDAO.insertAnswerLogDAO(getCurrentlyId(), qid, role_id, 0);
     }
     Integer count = Integer.valueOf(0);
     String key2 = "getUserAnswerItem|" + role_id;
     if ((count = (Integer)FluctuantCache.getInstance()
       .getCacheObject(key2)) == null) {
       count = Integer.valueOf(QuestionDAO.getAnsweredQuestionDAO(getCurrentlyId(), 
         role_id));
     }
     FluctuantCache.getInstance().terminateCacheObject(key2);
     FluctuantCache.getInstance().putCacheObject(key2, Integer.valueOf(count.intValue() + 1));
     String key = "getUserAnswerItem|" + role_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
     String key1 = "gethistoryBroad|" + getCurrentlyId();
     FluctuantCache.getInstance().terminateCacheObject(key1);
     return flag;
   }
 
   public static ArrayList<RoleCount> getBroad(int id)
   {
     if (id > getCurrentlyId()) {
       return null;
     }
     ArrayList list = null;
     String key = "gethistoryBroad|" + id;
     if ((list = (ArrayList)FluctuantCache.getInstance()
       .getCacheObject(key)) == null) {
       list = QuestionDAO.getRoleCountDAO(id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static QuestionBean getQuestion(int id, int role_id)
   {
     QuestionBean bean = new QuestionBean();
     ArrayList list = getQuestions(role_id);
 
     if (getUserAnswerItem(role_id) < 50) {
       bean = (QuestionBean)list.get(getUserAnswerItem(role_id));
     }
 
     return bean;
   }
 
   public static int getCurrentlyId()
   {
     QuestionTime bean = new QuestionTime();
     String key = "getstarttime";
     if ((bean = (QuestionTime)FluctuantCache.getInstance().getCacheObject(
       key)) == null) {
       bean = QuestionDAO.isRightTimeDAO();
       FluctuantCache.getInstance().putCacheObject(key, bean);
     }
 
     return bean.getId();
   }
 
   public static ArrayList<QuestionBean> getQuestions(int role_id)
   {
     ArrayList list1 = null;
     String key = "getQuestions|" + role_id + "|" + getCurrentlyId();
     if ((list1 = (ArrayList)PermanentCache.getInstance()
       .getCacheObject(key)) == null) {
       list1 = new ArrayList();
       ArrayList list = new ArrayList();
       ArrayList easy = QuestionDAO.getQuestionsDAO(1);
       ArrayList normal = QuestionDAO.getQuestionsDAO(2);
       ArrayList hard = QuestionDAO.getQuestionsDAO(3);
       for (int i = 0; (i < 20) && (i < easy.size()); i++) {
         list.add((QuestionBean)easy.get(i));
       }
       for (int j = 0; (j < 15) && (j < normal.size()); j++) {
         list.add((QuestionBean)normal.get(j));
       }
       for (int n = 0; (n < 15) && (n < hard.size()); n++) {
         list.add((QuestionBean)hard.get(n));
       }
 
       int size = list.size();
       for (int i = 0; (i < 50) && (i < size); i++) {
         int rand = (int)(Math.random() * ((50 > size ? size : 50) - i));
         list1.add((QuestionBean)list.get(rand));
         list.remove(rand);
       }
       PermanentCache.getInstance().putCacheObject(key, list1);
     }
     return list1;
   }
 
   public static ArrayList<QuestionBean> getEasyQuestions() {
     ArrayList easy = null;
     String key = "getEasyQuestions";
     if ((easy = (ArrayList)PermanentCache.getInstance().getCacheObject(key)) == null) {
       easy = QuestionDAO.getQuestionsDAO(1);
       PermanentCache.getInstance().putCacheObject(key, easy);
     }
     return easy;
   }
 
   public static QuestionBean getRandEasyQuestions() {
     ArrayList list = getEasyQuestions();
     return (QuestionBean)list.get(new Random().nextInt(list.size()));
   }
 
   public static void insertQuestion(String name, String right, String error1, String error2, String error3, int difficulty)
   {
     QuestionDAO.insertQuestionDAO(name, right, error1, error2, error3, 
       difficulty);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.logic.QuestionLogic
 * JD-Core Version:    0.6.2
 */