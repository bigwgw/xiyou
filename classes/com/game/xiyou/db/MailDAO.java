 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Attachment;
 import com.game.xiyou.bean.MailBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class MailDAO
 {
   private static String SELECT_UNREAD_MAIL_COUNT = "select count(id) from xiyou_mail where to_uid = ? and state = 0 and tdelete=0";
   private static String SELECT_READED_MAIL_COUNT = "select count(id) from xiyou_mail where to_uid = ? and state = 1 and tdelete=0";
   private static String SELECT_SENDED_MAIL_COUNT = "select count(id) from xiyou_mail where from_uid = ? and fdelete=0";
   private static String INSERT_MAIL = "insert into xiyou_mail(from_uid,to_uid,body,creation_date)values(?,?,?,now())";
   private static String INSERT_MAIL_APPACHMENT = "insert into xiyou_mail_attachment(mail_id,thing_type,thing_id,num,money)values(?,?,?,?,?)";
 
   private static String SELECT_RECIVED_MAIL_LIST = "select a.*,b.name from xiyou_mail as a,xiyou_user_role as b where a.to_uid = ? and a.state = ? and a.tdelete=0 and a.from_uid = b.id order by a.creation_date desc limit ?,?";
 
   private static String SELECT_SENDED_MAIL_LIST = "select a.*,b.name from xiyou_mail as a,xiyou_user_role as b where a.from_uid = ? and a.fdelete=0 and a.to_uid = b.id order by a.creation_date desc limit ?,?";
   private static String SELECT_ALL_SENDED_MAIL = "select * from xiyou_mail where from_uid = ? and fdelete=0";
 
   public static String UPDATE_RECIVED_MAIL_DELETE = "update xiyou_mail set tdelete = 1 where id = ? and to_uid = ?";
   public static String UPDATE_SENDED_MAIL_DELETE = "update xiyou_mail set fdelete = 1 where id = ? and from_uid = ?";
   public static String UPDATE_MAIL_READED = "update xiyou_mail set state = 1 where id = ? and to_uid = ?";
 
   private static String SELECT_RECIVED_MAIL = "select a.*,b.name from xiyou_mail as a,xiyou_user_role as b where a.id = ? and a.to_uid = ? and a.tdelete=0 and a.from_uid = b.id";
   private static String SELECT_SENDED_MAIL = "select a.*,b.name from xiyou_mail as a,xiyou_user_role as b where a.id = ? and a.from_uid = ? and a.fdelete=0 and a.to_uid = b.id";
   private static String SELECT_MAIL_ATTACHMENT = "select * from `xiyou_mail_attachment` where mail_id = ?";
 
   public static String UPDATE_ALL_RECIVED_MAIL_DELETE = "update xiyou_mail set tdelete = 1 where to_uid = ? and state = ? and tdelete = 0";
   public static String UPDATE_ALL_SENDED_MAIL_DELETE = "update xiyou_mail set fdelete = 1 where from_uid = ? and fdelete = 0";
 
   public static String SELECT_ATTACHMENT = "select * from xiyou_mail_attachment where mail_id = ? and thing_type = ? and thing_id = ?";
   public static String UPDATE_ATTACHMENT_STATE = "update xiyou_mail_attachment set state = 1 where mail_id = ? and thing_type = ? and thing_id = ?";
   public static String DELETE_APPACHMENT = "delete from xiyou_mail_attachment where mail_id = ? and thing_type = ? and thing_id = ?";
   public static String DELETE_MAIL_ALL_APPACHMENT = "delete from xiyou_mail_attachment where mail_id = ? and state = 0";
 
   public static String SELECT_OUT_TIME_ATTACHMENT = "SELECT b.id,b.from_uid,b.to_uid,a.thing_type,a.thing_id,a.num,a.money,a.state FROM `xiyou_mail_attachment` as a,xiyou_mail as b where a.state = 0 and a.mail_id = b.id and (unix_timestamp()-unix_timestamp(b.creation_date)) > (10*60)";
 
   public static ArrayList<Attachment> getOutTimeAttachment() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_OUT_TIME_ATTACHMENT);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         Attachment bean = new Attachment();
         bean.setMailid(rs.getInt("id"));
         bean.setF_uid(rs.getInt("from_uid"));
         bean.setT_uid(rs.getInt("to_uid"));
         bean.setState(rs.getInt("state"));
         bean.setMoney(rs.getInt("money"));
         bean.setNum(rs.getInt("num"));
         bean.setThingid(rs.getInt("thing_id"));
         bean.setThingtype(rs.getInt("thing_type"));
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
         pstmt.close();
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
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static ArrayList<MailBean> getAllSendMail(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ALL_SENDED_MAIL);
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MailBean bean = new MailBean();
         bean.setId(rs.getInt("id"));
         bean.setFromid(rs.getInt("from_uid"));
         bean.setToid(rs.getInt("to_uid"));
         bean.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("body")));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(Tools.getString_ISO_8859_1_to_gbk(rs.getString("creation_date")));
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
         pstmt.close();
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
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static boolean deleteMailAllAttachment(int mailid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int a = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_MAIL_ALL_APPACHMENT);
       pstmt.setInt(1, mailid);
       a = pstmt.executeUpdate();
       if (a > 0)
         return true;
     }
     catch (Exception e) {
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6)
       {
       }
     }
     try
     {
       pstmt.close();
     } catch (Exception localException7) {
     }
     try {
       con.close();
     }
     catch (Exception localException8) {
     }
     return false;
   }
 
   public static boolean deleteMailAttachment(int mailid, int thingtype, int thingid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_APPACHMENT);
       pstmt.setInt(1, mailid);
       pstmt.setInt(2, thingtype);
       pstmt.setInt(3, thingid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean setAttachmentTaked(int mailid, int thingtype, int thingid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_ATTACHMENT_STATE);
       pstmt.setInt(1, mailid);
       pstmt.setInt(2, thingtype);
       pstmt.setInt(3, thingid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static Attachment getMailAttachment(int mailid, int thingtype, int thingid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Attachment bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ATTACHMENT);
       pstmt.setInt(1, mailid);
       pstmt.setInt(2, thingtype);
       pstmt.setInt(3, thingid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new Attachment();
         bean.setState(rs.getInt("state"));
         bean.setMoney(rs.getInt("money"));
         bean.setNum(rs.getInt("num"));
         bean.setThingid(rs.getInt("thing_id"));
         bean.setThingtype(rs.getInt("thing_type"));
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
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
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return bean;
   }
 
   public static ArrayList<Attachment> getMailAttachment(int mail_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MAIL_ATTACHMENT);
       pstmt.setInt(1, mail_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         Attachment bean = new Attachment();
         bean.setState(rs.getInt("state"));
         bean.setMoney(rs.getInt("money"));
         bean.setNum(rs.getInt("num"));
         bean.setThingid(rs.getInt("thing_id"));
         bean.setThingtype(rs.getInt("thing_type"));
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
         pstmt.close();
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
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static MailBean getSendMailDetail(int id, int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MailBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SENDED_MAIL);
       pstmt.setInt(1, id);
       pstmt.setInt(2, userid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new MailBean();
         bean.setId(rs.getInt("id"));
         bean.setFromid(rs.getInt("from_uid"));
         bean.setToid(rs.getInt("to_uid"));
         bean.setTousername(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("body")));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(Tools.getString_ISO_8859_1_to_gbk(rs.getString("creation_date")));
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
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
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return bean;
   }
 
   public static MailBean getReciveMailDetail(int id, int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MailBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_RECIVED_MAIL);
       pstmt.setInt(1, id);
       pstmt.setInt(2, userid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new MailBean();
         bean.setId(rs.getInt("id"));
         bean.setFromid(rs.getInt("from_uid"));
         bean.setFromusername(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setToid(rs.getInt("to_uid"));
         bean.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("body")));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(Tools.getString_ISO_8859_1_to_gbk(rs.getString("creation_date")));
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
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
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return bean;
   }
 
   public static boolean deleteAllSendedMail(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_ALL_SENDED_MAIL_DELETE);
       pstmt.setInt(1, userid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean deleteAllReciveMail(int userid, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_ALL_RECIVED_MAIL_DELETE);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, state);
       pstmt.executeUpdate();
     } catch (Exception e) {
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean updateMail(int mailid, int userid, String sql) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int a = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, mailid);
       pstmt.setInt(2, userid);
       a = pstmt.executeUpdate();
       if (a > 0)
         return true;
     }
     catch (Exception e) {
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6)
       {
       }
     }
     try
     {
       pstmt.close();
     } catch (Exception localException7) {
     }
     try {
       con.close();
     }
     catch (Exception localException8) {
     }
     return false;
   }
 
   public static ArrayList<MailBean> getSendMail(int userid, int begin, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SENDED_MAIL_LIST);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, begin * length);
       pstmt.setInt(3, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MailBean bean = new MailBean();
         bean.setId(rs.getInt("id"));
         bean.setFromid(rs.getInt("from_uid"));
         bean.setToid(rs.getInt("to_uid"));
         bean.setTousername(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("body")));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(Tools.getString_ISO_8859_1_to_gbk(rs.getString("creation_date")));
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
         pstmt.close();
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
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static ArrayList<MailBean> getReciveMail(int userid, int state, int begin, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_RECIVED_MAIL_LIST);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, state);
       pstmt.setInt(3, begin * length);
       pstmt.setInt(4, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MailBean bean = new MailBean();
         bean.setId(rs.getInt("id"));
         bean.setFromid(rs.getInt("from_uid"));
         bean.setFromusername(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setToid(rs.getInt("to_uid"));
         bean.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("body")));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(Tools.getString_ISO_8859_1_to_gbk(rs.getString("creation_date")));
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
         pstmt.close();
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
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static boolean insertIntoMailAppachment(int mail_id, int thing_type, int thing_id, int num, int money) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_MAIL_APPACHMENT);
       pstmt.setInt(1, mail_id);
       pstmt.setInt(2, thing_type);
       pstmt.setInt(3, thing_id);
       pstmt.setInt(4, num);
       pstmt.setInt(5, money);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static int insertIntoMail(int from_uid, int to_uid, String body) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_MAIL);
       pstmt.setInt(1, from_uid);
       pstmt.setInt(2, to_uid);
       pstmt.setString(3, Tools.getString_gbk_to_iso(body));
       pstmt.executeUpdate();
       pstmt = con.prepareStatement("select LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next())
         id = rs.getInt(1);
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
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
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return id;
   }
 
   public static int getSendedMailCount(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int c = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SENDED_MAIL_COUNT);
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next())
         c = rs.getInt(1);
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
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
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return c;
   }
 
   public static int getReadedMailCount(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int c = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_READED_MAIL_COUNT);
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next())
         c = rs.getInt(1);
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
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
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return c;
   }
 
   public static int getUnReadMailCount(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int c = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_UNREAD_MAIL_COUNT);
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next())
         c = rs.getInt(1);
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException1) {
       }
       try {
         pstmt.close();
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
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return c;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.MailDAO
 * JD-Core Version:    0.6.2
 */