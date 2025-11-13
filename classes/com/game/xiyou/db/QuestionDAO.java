 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.QuestionBean;
 import com.game.xiyou.bean.QuestionTime;
 import com.game.xiyou.bean.RoleCount;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.Date;
 
 public class QuestionDAO
 {
   private static final String INSERT_QUESTION = "insert into xiyou_question(name,answer,error1,error2,error3,difficulty) values(?,?,?,?,?,?)";
   private static final String SELECT_QUESTION = "select * from xiyou_question where difficulty=? and state=0 order by rand()";
   private static final String INSERT_ANSWER_LOG = "insert into xiyou_question_log values(?,?,?,?,now())";
   private static final String INSERT_ANSWER_COUNT = "insert into xiyou_question_broad values(?,?,1,now())";
   private static final String UPDATE_ANSWER_COUNT = "update xiyou_question_broad set count=count+1,time=now() where id=? and role_id=?";
   private static final String SELECT_USER_ANSWERED = "select count(qid) from xiyou_question_log where id=? and role_id=?";
   private static final String SELECT_USER_ISCOUNT = "select * from xiyou_question_broad where id=? and role_id=?";
   private static final String SELECT_COUNT_BROAD = "select * from xiyou_question_broad where id=? order by count desc,time";
   private static final String SELECT_CURRENTLY_ID = "select id from xiyou_question_time";
   private static final String UPDATE_STARTTIME = "update xiyou_question_time set id=id+1,starttime=starttime+INTERVAL 1 WEEK";
   private static final String SELECT_STARTTIME = "select id,UNIX_TIMESTAMP(starttime) from xiyou_question_time";
   private static final String SELECT_LEFT_STARTTIME = "select UNIX_TIMESTAMP(starttime)-UNIX_TIMESTAMP(now()) from xiyou_question_time";
   private static final String SELECT_RELOAD_STARTTIME = "select starttime+INTERVAL 30 MINUTE from xiyou_question_time";
   private static final String SELECT_LEFT_ENDTIME = "select UNIX_TIMESTAMP(starttime+INTERVAL 30 MINUTE)-UNIX_TIMESTAMP(now()) from xiyou_question_time";
   private static final String SELECT_QUESTION_ANSWER = "select * from xiyou_question where id=?";
   private static final String SELECT_QUESTIONS = "select * from xiyou_question where difficulty=?";
   private static final String DELETE_QUESTION = "delete from xiyou_question where id=?";
   private static final String UPDATE_QUESTION = "update xiyou_question set name=?,answer=?,error1=?,error2=?,error3=?,difficulty=? where id=?";
   private static final String UPDATE_QUESTION_STATE = "update xiyou_question set state=? where id=?";
   private static final String SELECT_JOIN_ROLE = "SELECT distinct role_id FROM xiyou_question_log where id=(select id from xiyou_question_time)";
 
   public static ArrayList<Integer> selectJoinRoleDAO()
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("SELECT distinct role_id FROM xiyou_question_log where id=(select id from xiyou_question_time)");
       rs = ps.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt(1)));
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         ps.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static void updateQuestionStateDAO(int state, int qid) {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_question set state=? where id=?");
       ps.setInt(1, state);
       ps.setInt(2, qid);
       ps.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         ps.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4) {
       }
     }
   }
 
   public static void updateQuestionDAO(String name, String answer, String error1, String error2, String error3, int difficulty, int qid) {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_question set name=?,answer=?,error1=?,error2=?,error3=?,difficulty=? where id=?");
       ps.setString(1, Tools.getString_gbk_to_iso(name));
       ps.setString(2, Tools.getString_gbk_to_iso(answer));
       ps.setString(3, Tools.getString_gbk_to_iso(error1));
       ps.setString(4, Tools.getString_gbk_to_iso(error2));
       ps.setString(5, Tools.getString_gbk_to_iso(error3));
       ps.setInt(6, difficulty);
       ps.setInt(7, qid);
       ps.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         ps.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
   }
 
   public static void deleteQuestionDAO(int id) {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("delete from xiyou_question where id=?");
       ps.setInt(1, id);
       ps.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         ps.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
   }
 
   public static ArrayList<QuestionBean> queryQuestionsDAO(int difficulty) {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_question where difficulty=?");
       ps.setInt(1, difficulty);
       rs = ps.executeQuery();
       while (rs.next()) {
         QuestionBean bean = new QuestionBean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setRight(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("answer")));
         bean.setError1(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("error1")));
         bean.setError2(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("error2")));
         bean.setError3(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("error3")));
         bean.setDifficulty(rs.getInt("difficulty"));
         bean.setState(rs.getInt("state"));
         list.add(bean);
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         ps.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static QuestionBean getQuestionAnswerDAO(int qid)
   {
     QuestionBean bean = new QuestionBean();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_question where id=?");
       ps.setInt(1, qid);
       rs = ps.executeQuery();
       while (rs.next()) {
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setRight(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("answer")));
         bean.setError1(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("error1")));
         bean.setError2(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("error2")));
         bean.setError3(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("error3")));
         bean.setDifficulty(rs.getInt("difficulty"));
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         ps.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return bean;
   }
 
   public static int leftendTimeDAO()
   {
     int time = 0;
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select UNIX_TIMESTAMP(starttime+INTERVAL 30 MINUTE)-UNIX_TIMESTAMP(now()) from xiyou_question_time");
       rs = ps.executeQuery();
       while (rs.next())
         time = rs.getInt(1);
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         ps.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return time;
   }
 
   public static Date reloadStartTimeDAO()
   {
     Date date = new Date();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select starttime+INTERVAL 30 MINUTE from xiyou_question_time");
       rs = ps.executeQuery();
       while (rs.next())
         date = rs.getTimestamp(1);
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         ps.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return date;
   }
 
   public static int leftStartTimeDAO()
   {
     int lefttime = 0;
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select UNIX_TIMESTAMP(starttime)-UNIX_TIMESTAMP(now()) from xiyou_question_time");
       rs = ps.executeQuery();
       while (rs.next())
         lefttime = rs.getInt(1);
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         ps.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return lefttime;
   }
 
   public static QuestionTime isRightTimeDAO()
   {
     QuestionTime bean = new QuestionTime();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select id,UNIX_TIMESTAMP(starttime) from xiyou_question_time");
       rs = ps.executeQuery();
       while (rs.next()) {
         bean.setId(rs.getInt(1));
         bean.setStarttime(rs.getInt(2));
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         ps.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return bean;
   }
 
   public static void updateStartTimeDAO()
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_question_time set id=id+1,starttime=starttime+INTERVAL 1 WEEK");
       ps.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         ps.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static int getCurrentlyIdDAO()
   {
     int id = 0;
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select id from xiyou_question_time");
       rs = ps.executeQuery();
       while (rs.next())
         id = rs.getInt("id");
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         ps.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return id;
   }
 
   public static ArrayList<RoleCount> getRoleCountDAO(int id)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_question_broad where id=? order by count desc,time");
       ps.setInt(1, id);
       rs = ps.executeQuery();
       while (rs.next()) {
         RoleCount bean = new RoleCount();
         bean.setId(rs.getInt("id"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setCount(rs.getInt("count"));
         list.add(bean);
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         ps.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static boolean isCountDAO(int id, int role_id)
   {
     boolean flag = false;
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_question_broad where id=? and role_id=?");
       ps.setInt(1, id);
       ps.setInt(2, role_id);
       rs = ps.executeQuery();
       while (rs.next())
         flag = true;
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         ps.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return flag;
   }
 
   public static int getAnsweredQuestionDAO(int id, int role_id)
   {
     int count = 0;
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select count(qid) from xiyou_question_log where id=? and role_id=?");
       ps.setInt(1, id);
       ps.setInt(2, role_id);
       rs = ps.executeQuery();
       while (rs.next())
         count = rs.getInt(1);
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         ps.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return count;
   }
 
   public static boolean updateAnswerCountDAO(int id, int role_id)
   {
     boolean flag = false;
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_question_broad set count=count+1,time=now() where id=? and role_id=?");
       ps.setInt(1, id);
       ps.setInt(2, role_id);
       ps.executeUpdate();
       flag = true;
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         ps.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return flag;
   }
 
   public static boolean insertAnswerCountDAO(int id, int role_id)
   {
     boolean flag = false;
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_question_broad values(?,?,1,now())");
       ps.setInt(1, id);
       ps.setInt(2, role_id);
       ps.executeUpdate();
       flag = true;
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         ps.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return flag;
   }
 
   public static boolean insertAnswerLogDAO(int id, int qid, int role_id, int state)
   {
     boolean flag = false;
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_question_log values(?,?,?,?,now())");
       ps.setInt(1, id);
       ps.setInt(2, qid);
       ps.setInt(3, role_id);
       ps.setInt(4, state);
       ps.executeUpdate();
       flag = true;
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         ps.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return flag;
   }
 
   public static ArrayList<QuestionBean> getQuestionsDAO(int difficulty)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_question where difficulty=? and state=0 order by rand()");
       ps.setInt(1, difficulty);
       rs = ps.executeQuery();
       while (rs.next()) {
         QuestionBean bean = new QuestionBean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setRight(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("answer")));
         bean.setError1(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("error1")));
         bean.setError2(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("error2")));
         bean.setError3(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("error3")));
         bean.setDifficulty(rs.getInt("difficulty"));
         list.add(bean);
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         ps.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static void insertQuestionDAO(String name, String right, String error1, String error2, String error3, int difficulty)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_question(name,answer,error1,error2,error3,difficulty) values(?,?,?,?,?,?)");
       ps.setString(1, Tools.getString_gbk_to_iso(name));
       ps.setString(2, Tools.getString_gbk_to_iso(right));
       ps.setString(3, Tools.getString_gbk_to_iso(error1));
       ps.setString(4, Tools.getString_gbk_to_iso(error2));
       ps.setString(5, Tools.getString_gbk_to_iso(error3));
       ps.setInt(6, difficulty);
       ps.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
       } catch (Exception localException1) {
       }
       try {
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     finally
     {
       try
       {
         ps.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4)
       {
       }
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.QuestionDAO
 * JD-Core Version:    0.6.2
 */