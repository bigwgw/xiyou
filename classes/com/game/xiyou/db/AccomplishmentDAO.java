 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.AccomplishmentBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class AccomplishmentDAO
 {
   public static final String SELECT_USER_ACCPOINT = "select * from user_accomplishment_point where id=?";
   public static final String INSERT_USER_ACCPOINT = "insert into user_accomplishment_point(id,point,creation_date,update_date) values(?,0,now(),now())";
   public static final String UPDATE_USER_ACCPOINT = "update user_accomplishment_point set point = point + ? ,update_date = now() where id=?";
   public static final String SELECT_SUM_POINT = "select sum(point) from xiyou_accomplishment";
   public static final String SELECT_SANGUO_ACC = "select * from xiyou_accomplishment where id=?";
   public static final String SELECT_ACC = "select * from xiyou_accomplishment where pre_type = ? order by id";
   public static final String SELECT_USER_ACCPOINT_PH = "select A.*,B.name from user_accomplishment_point as A,xiyou_user_role as B where A.id=B.id and A.point < ? order by A.point desc,A.update_date limit 50";
   public static final String SELECT_USER_ACCPOINT_RANNUM = "select * from user_accomplishment_point where point < ? and point > ?";
   public static final String SELECT_USER_ACCLIST = "select * from user_accomplishment as A,xiyou_accomplishment as B where A.userid=? and A.state=? and A.accid=B.id order by B.point";
   public static final String UPDATE_USER_ACC = "update user_accomplishment set state = ?,check_state = ?,num = ?,tmp_id=?,update_date=now() where userid=? and accid=?";
   public static final String INSERT_USER_ACC = "insert into user_accomplishment(userid,accid,num,check_state,state,update_date,creation_date) values(?,?,0,0,0,now(),now())";
 
   public static ArrayList<AccomplishmentBean> getUserAccPointList(int max)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     AccomplishmentBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select A.*,B.name from user_accomplishment_point as A,xiyou_user_role as B where A.id=B.id and A.point < ? order by A.point desc,A.update_date limit 50");
       pstmt.setInt(1, max);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new AccomplishmentBean();
         bean.setUserid(rs.getInt("A.id"));
         bean.setCreation_date(rs.getString("A.creation_date"));
         bean.setUserPoint(rs.getInt("A.point"));
         bean.setUserName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("B.name")));
         bean.setReach_creation_date(rs.getString("A.update_date"));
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
 
   public static void newAcc(int userid, int preconditionType)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_accomplishment where pre_type = ? order by id");
       pstmt.setInt(1, preconditionType);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         int id = rs.getInt("id");
         pstmt = con.prepareStatement("insert into user_accomplishment(userid,accid,num,check_state,state,update_date,creation_date) values(?,?,0,0,0,now(),now())");
         pstmt.setInt(1, userid);
         pstmt.setInt(2, id);
         pstmt.executeUpdate();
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
       }
       catch (Exception localException6) {
       }
     }
   }
 
   public static AccomplishmentBean getSanguoAccBean(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     AccomplishmentBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_accomplishment where id=?");
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new AccomplishmentBean();
         bean.setId(rs.getInt("id"));
         bean.setAchName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setAchType(rs.getInt("type"));
         bean.setBonus(rs.getInt("bonus"));
         bean.setBonusType(rs.getInt("bonus_type"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setPoint(rs.getInt("point"));
         bean.setPrecondition(rs.getInt("pre"));
         bean.setPreconditionType(rs.getInt("pre_type"));
         bean.setReachNum(rs.getInt("num"));
         bean.setReachPushAchId(rs.getInt("reach_push_id"));
         bean.setReachType(rs.getInt("reach_type"));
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
 
   public static int getSumAccPoint()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int sum = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(point) from xiyou_accomplishment");
       rs = pstmt.executeQuery();
       if (rs.next())
         sum = rs.getInt(1);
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
     return sum;
   }
 
   public static AccomplishmentBean getUserAccPoint(int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     AccomplishmentBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from user_accomplishment_point where id=?");
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new AccomplishmentBean();
         bean.setUserid(userid);
         bean.setUserPoint(rs.getInt("point"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setAch_update_date(rs.getString("update_date"));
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
 
   public static int getUserAccPointRan(int mypoint, int max) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int num = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from user_accomplishment_point where point < ? and point > ?");
       pstmt.setInt(1, max);
       pstmt.setInt(2, mypoint);
       rs = pstmt.executeQuery();
       if (rs.next())
         num = rs.getInt(1);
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
     return num;
   }
 
   public static void insertUserAccPoint(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user_accomplishment_point(id,point,creation_date,update_date) values(?,0,now(),now())");
       pstmt.setInt(1, userid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         pstmt.close();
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
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4) {
       }
     }
   }
 
   public static void updateUserAccPoint(int userid, int num) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update user_accomplishment_point set point = point + ? ,update_date = now() where id=?");
       pstmt.setInt(1, num);
       pstmt.setInt(2, userid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         pstmt.close();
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
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4) {
       }
     }
   }
 
   public static ArrayList<AccomplishmentBean> getUserAccList(int userid, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     AccomplishmentBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from user_accomplishment as A,xiyou_accomplishment as B where A.userid=? and A.state=? and A.accid=B.id order by B.point");
       pstmt.setInt(1, userid);
       pstmt.setInt(2, state);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new AccomplishmentBean();
 
         bean.setCheckState(rs.getInt("A.check_state"));
         bean.setState(rs.getInt("A.state"));
         bean.setUserid(userid);
         bean.setCreation_date(rs.getString("A.creation_date"));
         bean.setAch_update_date(rs.getString("A.update_date"));
         bean.setAch_update_date_obj(rs.getDate("A.update_date"));
         bean.setNum(rs.getInt("A.num"));
         bean.setTmpId(rs.getInt("A.tmp_id"));
 
         bean.setId(rs.getInt("B.id"));
         bean.setAchName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("B.name")));
         bean.setAchType(rs.getInt("B.type"));
         bean.setBonus(rs.getInt("B.bonus"));
         bean.setBonusType(rs.getInt("B.bonus_type"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("B.descr")));
         bean.setPoint(rs.getInt("B.point"));
         bean.setPrecondition(rs.getInt("B.pre"));
         bean.setPreconditionType(rs.getInt("B.pre_type"));
         bean.setReachNum(rs.getInt("B.num"));
         bean.setReachPushAchId(rs.getInt("B.reach_push_id"));
         bean.setReachType(rs.getInt("B.reach_type"));
 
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
 
   public static void updateUserAcc(int userid, int accid, int state, int checkState, int num, int tmpId) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update user_accomplishment set state = ?,check_state = ?,num = ?,tmp_id=?,update_date=now() where userid=? and accid=?");
       pstmt.setInt(1, state);
       pstmt.setInt(2, checkState);
       pstmt.setInt(3, num);
       pstmt.setInt(4, tmpId);
       pstmt.setInt(5, userid);
       pstmt.setInt(6, accid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         pstmt.close();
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
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4) {
       }
     }
   }
 
   public static void insertUserAcc(int userid, int accid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user_accomplishment(userid,accid,num,check_state,state,update_date,creation_date) values(?,?,0,0,0,now(),now())");
       pstmt.setInt(1, userid);
       pstmt.setInt(2, accid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         pstmt.close();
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
         pstmt.close();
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.AccomplishmentDAO
 * JD-Core Version:    0.6.2
 */