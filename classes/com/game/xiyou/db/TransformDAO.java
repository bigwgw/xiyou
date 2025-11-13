 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.TransformTQBean;
 import com.game.xiyou.logic.User;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 
 public class TransformDAO
 {
   public static String UPDATE_USER_ROLETYPE = "update xiyou_user_role set roletype=?,sex=?,header=?,lvl=?,exp=?,hp=?,hp_p=?,mp=?,mp_p=?,sp=?,sp_p=?,ap=?,ap_p=?,attpoint=?  where id = ?";
   public static String INSERT_CORTEGE_TRANSFER_LOGS = "insert into `xiyou_cortege_transfer_logs`(roleid,cortegeid,creation_date)values(?,?, now())";
   public static String SELECT_CORTEGE_TRANSFER_LOGS = "select * from `xiyou_cortege_transfer_logs` where roleid = ? and YEAR(creation_date) = YEAR(now()) and WEEK(creation_date,1)=WEEK(now(),1)";
 
   public static String UPDATE_CORTEGE_ROLETYPE = "update `xiyou_player_cortege` set roletype = ?,lvl=0,exp=0,attpoint=0,hp_p=0,mp_p=0,sp_p=0,ap_p=0,hp=0,mp=0,czl=czl+?  where id = ?";
   public static String DELETE_CORTEGE_SKILL = "delete from xiyou_cortege_skill where cortegeid = ?";
   public static String DELETE_USER_SKILL = "delete from xiyou_role_skill where roleid = ?";
   public static String UPDATE_PROFILE = "update xiyou_user_arming_profile set head = 0,neck = 0,left_hand = 0,right_hand = 0,body = 0,foot = 0 where user_id = ?";
 
   public static String UPDATE_HORSE_TRANSFORM = "update `xiyou_player_horse` set transform = ?,czl = czl+?,exp=0,lvl = 1,hp_p=1,mp_p=1,ap_p=1,sp_p=1 where id = ?";
 
   public static String INSERT_USE_TRANSFORM_TQ = "insert into xiyou_user_transform_tq(roleid,zztimes,lastexp,lastlvl,nowexp,nowlvl,gold,state,creation_date) values(?,?,?,?,?,?,?,0,now())";
 
   public static String IF_USER_TRANSFORM_TQ = "select * from xiyou_user_transform_tq where roleid=? and zztimes = ? and state = ?";
 
   public static String UPDATE_TRANSFORM_TQ_STATE = "update xiyou_user_transform_tq set state = ?,success_date = now() where roleid = ? and zztimes = ?";
 
   public static String DELETE_TRANSFORM_TQ_LOG = "delete from xiyou_user_transform_tq where roleid = ? and zztimes = ? and state = ?";
 
   public static String UPDATE_TRANSFORM_TQ_EXP = "update xiyou_user_transform_tq set nowexp = nowexp + ? where roleid = ? and zztimes = ? and state = 2";
 
   public static String UPDATE_TRANSFORM_TQ_LVL = "update xiyou_user_transform_tq set nowlvl = ? where roleid = ? and zztimes = ? and state = 2";
 
   public static String SELECT_USER_TRANSFORM_TQ = "select * from xiyou_user_transform_tq where roleid = ? and zztimes = ? and state = ?";
 
   public static String INSERT_USE_TRANSFORM_TQ_ERROR = "insert into xiyou_user_transform_tq_error(roleid,zztimes,type,exp,creation_date) values(?,?,?,?,now())";
 
   public static String SELECT_USER_TRANSFORM_TQ_LIST = "select * from xiyou_user_transform_tq where roleid = ?";
 
   public static boolean updateHorseTransform(int id, int transforum, float czl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_HORSE_TRANSFORM);
       pstmt.setInt(1, transforum);
       pstmt.setFloat(2, czl);
       pstmt.setInt(3, id);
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
 
   public static boolean deleteUserProfile(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_PROFILE);
       pstmt.setInt(1, roleid);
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
 
   public static boolean deleteUserSkill(int uid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_USER_SKILL);
       pstmt.setInt(1, uid);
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
 
   public static boolean deleteCortegeSkill(int cortegeid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_CORTEGE_SKILL);
       pstmt.setInt(1, cortegeid);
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
 
   public static int getPlayserThisWeekTransformCortege(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int cid = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CORTEGE_TRANSFER_LOGS);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         cid = rs.getInt("cortegeid");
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
     return cid;
   }
 
   public static boolean insertCortegeTransformLogs(int roleid, int cortegeid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_CORTEGE_TRANSFER_LOGS);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, cortegeid);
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
 
   public static boolean updateCortegeRoleType(int cid, int roletype, float inc_czl) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CORTEGE_ROLETYPE);
       pstmt.setInt(1, roletype);
       pstmt.setFloat(2, inc_czl);
       pstmt.setInt(3, cid);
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
 
   public static boolean updateRoleRoleType(int roleid, int roletype, int sex, int lvl, int exp, int hp, int hp_p, int mp, int mp_p, int sp, int sp_p, int ap, int ap_p, int attpoint, String header) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_USER_ROLETYPE);
       pstmt.setInt(1, roletype);
       pstmt.setInt(2, sex);
       pstmt.setString(3, header);
       pstmt.setInt(4, lvl);
       pstmt.setInt(5, exp);
       pstmt.setInt(6, hp);
       pstmt.setInt(7, hp_p);
       pstmt.setInt(8, mp);
       pstmt.setInt(9, mp_p);
       pstmt.setInt(10, sp);
       pstmt.setInt(11, sp_p);
       pstmt.setInt(12, ap);
       pstmt.setInt(13, ap_p);
       pstmt.setInt(14, attpoint);
       pstmt.setInt(15, roleid);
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
 
   public static ArrayList<String[]> getAllTransformRole(int index) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     ArrayList users = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT a.id,a.name,a.roletype,b.descr,b.creation_date FROM xiyou_user_role as a,(select * from xiyou_user_history where type=101 order by creation_date desc) as b where a.id=b.user_id and a.roletype>10 group by a.id order by b.creation_date desc limit ?,10;");
 
       pstmt.setInt(1, index);
       rs = pstmt.executeQuery();
 
       users = new ArrayList();
       while (rs.next()) {
         String[] role = new String[4];
         role[0] = rs.getInt(1);
         role[1] = Tools.getString_ISO_8859_1_to_gbk(rs
           .getString(2));
 
         int type = rs.getInt(3);
         String desc = Tools.getString_ISO_8859_1_to_gbk(rs
           .getString(4));
 
         switch (User.getTransformTimes(type)) {
         case 1:
           role[2] = ("一转: " + desc);
           break;
         case 2:
           role[2] = ("二转: " + desc);
           break;
         case 3:
           role[2] = ("三转: " + desc);
         }
 
         role[3] = rs.getString(5);
         users.add(role);
       }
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
     return users;
   }
 
   public static boolean insertUserTranformTQ(int roleid, int zztimes, int lastlvl, int lastexp, int gold)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_USE_TRANSFORM_TQ);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, zztimes);
       pstmt.setInt(3, lastexp);
       pstmt.setInt(4, lastlvl);
       pstmt.setInt(5, lastexp);
       pstmt.setInt(6, lastlvl);
       pstmt.setInt(7, gold);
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
 
   public static boolean ifUserTransformTQ(int roleid, int zztimes, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean flag = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(IF_USER_TRANSFORM_TQ);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, zztimes);
       pstmt.setInt(3, state);
       rs = pstmt.executeQuery();
       if (rs.next())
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
     return flag;
   }
 
   public static boolean updateTransformTQState(int roleid, int zztimes, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_TRANSFORM_TQ_STATE);
       pstmt.setInt(1, state);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, zztimes);
 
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
 
   public static boolean deleteUserTransformTQ(int roleid, int zztimes, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_TRANSFORM_TQ_LOG);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, zztimes);
       pstmt.setInt(3, state);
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
 
   public static boolean addTransformTQExp(int roleid, int zztimes, int exp)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_TRANSFORM_TQ_EXP);
       pstmt.setInt(1, exp);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, zztimes);
 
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
 
   public static boolean addTransformTQLvl(int roleid, int zztimes, int lvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_TRANSFORM_TQ_LVL);
       pstmt.setInt(1, lvl);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, zztimes);
 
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
 
   public static TransformTQBean getTransformTQUser(int roleid, int zztimes, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     TransformTQBean ttq = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_TRANSFORM_TQ);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, zztimes);
       pstmt.setInt(3, state);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         ttq = new TransformTQBean();
         ttq.setRoleid(rs.getInt("roleid"));
         ttq.setZztimes(rs.getInt("zztimes"));
         ttq.setLastlvl(rs.getInt("lastlvl"));
         ttq.setLastexp(rs.getInt("lastexp"));
         ttq.setNowexp(rs.getInt("nowexp"));
         ttq.setNowlvl(rs.getInt("nowlvl"));
         ttq.setGold(rs.getInt("gold"));
         ttq.setState(rs.getInt("state"));
         ttq.setCreation_date(rs.getDate("creation_date"));
         ttq.setSuccess_date(rs.getDate("success_date"));
       }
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
     return ttq;
   }
 
   public static boolean insertUserTranformTQERROR(int roleid, int zztimes, int type, int exp)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_USE_TRANSFORM_TQ_ERROR);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, zztimes);
       pstmt.setInt(3, type);
       pstmt.setInt(4, exp);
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
 
   public static ArrayList<TransformTQBean> getTransformTQList(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_TRANSFORM_TQ_LIST);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         TransformTQBean ttq = new TransformTQBean();
         ttq.setRoleid(rs.getInt("roleid"));
         ttq.setZztimes(rs.getInt("zztimes"));
         ttq.setLastlvl(rs.getInt("lastlvl"));
         ttq.setLastexp(rs.getInt("lastexp"));
         ttq.setNowexp(rs.getInt("nowexp"));
         ttq.setNowlvl(rs.getInt("nowlvl"));
         ttq.setGold(rs.getInt("gold"));
         ttq.setState(rs.getInt("state"));
         try {
           ttq.setCreation_date(sdf.parse(rs.getString("creation_date")));
           ttq.setSuccess_date(sdf.parse(rs.getString("success_date")));
         } catch (Exception e) {
           ttq.setCreation_date(rs.getDate("creation_date"));
           ttq.setSuccess_date(rs.getDate("success_date"));
         }
         list.add(ttq);
       }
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
     return list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.TransformDAO
 * JD-Core Version:    0.6.2
 */