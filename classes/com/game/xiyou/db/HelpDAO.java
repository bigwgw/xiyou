 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.HelpInfoBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.fight.FightBase;
 import com.game.xiyou.fight.FightSessionManager;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.Hashtable;
 
 public class HelpDAO
 {
   public static int set_ff_state_STEP_ID = 11;
   public static final String SELECT_NEW_HELP_STATE = "SELECT state FROM `xiyou_new_help` where role_id=? ";
   public static final String INSERT_NEW_HELP = "insert into `xiyou_new_help` (role_id,state,creation_date)values(?,?,now())";
   public static final String UPDATE_NEW_HELP_STATE = "update `xiyou_new_help` set state=? where role_id=?";
   public static Hashtable<Integer, Integer> new_users = new Hashtable();
   public static final String SELECT_NEW_ROLE_STATE = "SELECT state FROM `xiyou_new_role_logon` where user_id=? and role_id=? ";
   public static final String INSERT_NEW_ROLE = "insert into `xiyou_new_role_logon` (user_id,role_id,state,creation_date)values(?,0,1,now())";
   public static final String UPDATE_NEW_ROLE_STATE = "update `xiyou_new_role_logon` set state=? where user_id=? and role_id=? ";
   public static final String UPDATE_NEW_ROLE_ROLEID_F = "update `xiyou_new_role_logon` set role_id=? where user_id=? and role_id=0 ";
   public static final String UPDATE_NEW_ROLE_SEX = "update `xiyou_user_role` set sex=? where id=? ";
   public static final String UPDATE_NEW_ROLE_TYPE = "update `xiyou_user_role` set roletype=? where id=? ";
   public static final String UPDATE_ROLE_VER = "update `xiyou_user_role` set ver=? where id=? ";
   public static final String UPDATE_FF_STATE = "update `user` set ff_state=1 where id=? and ff_state=0 ";
   public static final String SELECT_ROLE_SEX_TYPE = "SELECT sex,roletype from xiyou_user_role where id=?";
   public static final String UPDATE_ROLE_ICON = "update `xiyou_user_role` set modeid=? where id=? ";
   public static final String UPDATE_ROLE_ICON2 = "update `xiyou_user_role` set modeid=?,header=?,arm_id=? where id=? ";
   public static final String SELECT_STATE_TJ = "SELECT state,count(1) as c from xiyou_new_role_logon where to_days(creation_date)=to_days(now()) group by state order by state ";
   public static final String SELECT_HELP_INFO_BY_LVL_TYPE = "SELECT id,type,lvl,title,content  from xiyou_help_info where  lvl=? and type=? and state=1 ";
   public static final String SELECT_HELP_INFO_BY_ID = "SELECT id,type,lvl,title,content  from xiyou_help_info where  id=? and state=1 ";
   public static final String INSERT_INTO_HELP_INFO = "insert into xiyou_help_info (type,lvl,title,content,state)values (?,?,?,?,1) ";
   public static Hashtable<Integer, Integer> new_roles = new Hashtable();
 
   public static int addHelpInfo(String title, String content, int lvl, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_help_info (type,lvl,title,content,state)values (?,?,?,?,1) ");
 
       pstmt.setInt(1, type);
       pstmt.setInt(2, lvl);
       pstmt.setString(3, Tools.getString_gbk_to_iso("title"));
       pstmt.setString(4, Tools.getString_gbk_to_iso("content"));
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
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
     return 1;
   }
 
   public static ArrayList<HelpInfoBean> getHelpList(int lvl, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT id,type,lvl,title,content  from xiyou_help_info where  lvl=? and type=? and state=1 ");
 
       pstmt.setInt(1, lvl);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         HelpInfoBean bean = new HelpInfoBean();
         bean.setId(rs.getInt("id"));
         bean.setType(rs.getInt("type"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setTitle(Tools.getString_ISO_8859_1_to_gbk(rs.getString("title")));
         bean.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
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
 
   public static HelpInfoBean getHelpByID(int id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT id,type,lvl,title,content  from xiyou_help_info where  id=? and state=1 ");
 
       pstmt.setInt(1, id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         HelpInfoBean bean = new HelpInfoBean();
         bean.setId(rs.getInt("id"));
         bean.setType(rs.getInt("type"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setTitle(Tools.getString_ISO_8859_1_to_gbk(rs.getString("title")));
         bean.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
 
         return bean;
       }
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
       try {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         pstmt.close();
       } catch (Exception localException8) {
       }
       try {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       rs.close();
     } catch (Exception localException10) {
     }
     try {
       pstmt.close();
     } catch (Exception localException11) {
     }
     try {
       con.close();
     }
     catch (Exception localException12) {
     }
     return null;
   }
 
   public static int getUserHelpState(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT state FROM `xiyou_new_help` where role_id=? ");
 
       pstmt.setInt(1, user_id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         return rs.getInt("state");
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     } finally {
       try {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         pstmt.close();
       } catch (Exception localException8) {
       }
       try {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       rs.close();
     } catch (Exception localException10) {
     }
     try {
       pstmt.close();
     } catch (Exception localException11) {
     }
     try {
       con.close();
     }
     catch (Exception localException12)
     {
     }
     return 0;
   }
 
   public static boolean saveHelpState(int uid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into `xiyou_new_help` (role_id,state,creation_date)values(?,?,now())");
       pstmt.setInt(1, uid);
       pstmt.setInt(2, state);
 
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
 
   public static boolean updateHelpState(int uid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `xiyou_new_help` set state=? where role_id=?");
 
       pstmt.setInt(1, state);
       pstmt.setInt(2, uid);
 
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
 
   public static int getUserNewRoleState(int user_id, int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT state FROM `xiyou_new_role_logon` where user_id=? and role_id=? ");
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, role_id);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         return rs.getInt("state");
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     } finally {
       try {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         pstmt.close();
       } catch (Exception localException8) {
       }
       try {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       rs.close();
     } catch (Exception localException10) {
     }
     try {
       pstmt.close();
     } catch (Exception localException11) {
     }
     try {
       con.close();
     }
     catch (Exception localException12)
     {
     }
     return 0;
   }
 
   public static boolean add_New_Role_Logon(int uid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into `xiyou_new_role_logon` (user_id,role_id,state,creation_date)values(?,0,1,now())");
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
 
   public static boolean updateNew_Role_State(int uid, int role_id, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `xiyou_new_role_logon` set state=? where user_id=? and role_id=? ");
 
       pstmt.setInt(1, state);
       pstmt.setInt(2, uid);
       pstmt.setInt(3, role_id);
 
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
 
   public static boolean updateNew_Role_ID(int uid, int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `xiyou_new_role_logon` set role_id=? where user_id=? and role_id=0 ");
 
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, uid);
 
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
 
   public static int creation_role(String name, String sid)
   {
     int rtn = -9;
 
     int roletype = 1;
     int sex = 1;
     int icon = 1;
 
     Session ses = Session.getSessionBySid(sid);
 
     if (ses != null) {
       String message = "";
 
       int roleid = 0;
 
       int home_site = SanGuoUtil.getHomePlace();
 
       ArrayList rolelist = RoleLogic.getUserAllRole(ses.getUserId());
       ArrayList fightBases = new ArrayList();
       for (UserRole ur : rolelist) {
         FightBase fight = FightSessionManager.getBoutFight(FightSessionManager.getPlayerFightKey(ur.getId()));
         if (fight != null) {
           fightBases.add(fight);
         }
       }
 
       if (fightBases.size() > 0)
         rtn = -4;
       else if ((roleid = User.createUserRole(ses.getUserId(), name, roletype, sex, home_site, icon, ses.getCid())) > 0) {
         if (User.getUserManagerCache(ses.getSid(), roleid) == null)
         {
           rtn = -9;
         }
         else {
           User.setUserFirstLogon(sid, true);
           rtn = roleid;
 
           User.reloadUserRole(sid);
         }
 
       }
       else
       {
         rtn = -5;
       }
 
       return rtn;
     }
     rtn = -9;
 
     return rtn;
   }
 
   public static boolean update_Role_Sex(int role_id, int sex)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     if (role_id < 1) return false;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `xiyou_user_role` set sex=? where id=? ");
 
       pstmt.setInt(1, sex);
       pstmt.setInt(2, role_id);
 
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
 
   public static boolean update_Role_Type(int role_id, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     if (role_id < 1) return false;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `xiyou_user_role` set roletype=? where id=? ");
 
       pstmt.setInt(1, type);
       pstmt.setInt(2, role_id);
 
       pstmt.executeUpdate();
 
       pstmt.close();
 
       pstmt = con.prepareStatement("SELECT sex,roletype from xiyou_user_role where id=?");
 
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         int sex = rs.getInt("sex");
         int roletype = rs.getInt("roletype");
 
         String iconStr = com.game.xiyou.Constant.roleIcon[roletype][sex][0];
         update_Role_Icon(role_id, 1);
       }
 
     }
     catch (Exception e)
     {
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
 
   public static boolean update_Role_Ver(int role_id, int ver)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     if (role_id < 1) return false;
     if (ver == 0) return false;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `xiyou_user_role` set ver=? where id=? ");
 
       pstmt.setInt(1, ver);
       pstmt.setInt(2, role_id);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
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
 
   public static boolean update_Role_Icon(int role_id, int modeid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     if (role_id < 1) return false;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `xiyou_user_role` set modeid=? where id=? ");
 
       pstmt.setInt(1, modeid);
       pstmt.setInt(2, role_id);
 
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
 
   public static boolean update_Role_Icon2(int role_id, int modeid, int header, int arm_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     if (role_id < 1) return false;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `xiyou_user_role` set modeid=?,header=?,arm_id=? where id=? ");
 
       pstmt.setInt(1, modeid);
       pstmt.setInt(2, header);
       pstmt.setInt(3, arm_id);
       pstmt.setInt(4, role_id);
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
 
   public static void change_DF_Icon(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     if (role_id < 1) return;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT sex,roletype from xiyou_user_role where id=?");
 
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         int sex = rs.getInt("sex");
         int roletype = rs.getInt("roletype");
 
         String iconStr = com.game.xiyou.Constant.roleIcon[roletype][sex][0];
         update_Role_Icon(role_id, 1);
       }
     }
     catch (Exception e) {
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
 
   public static boolean update_ff_state0for1_for_sky(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     if (user_id < 1) return false;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `user` set ff_state=1 where id=? and ff_state=0 ");
 
       pstmt.setInt(1, user_id);
 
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
 
   public static boolean update_ff_state2for1(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     if (user_id < 1) return false;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `user` set ff_state=1 where id=? and ff_state=2 ");
 
       pstmt.setInt(1, user_id);
 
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
 
   public static boolean update_ff_state0for2(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     if (user_id < 1) return false;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `user` set ff_state=2 where id=? and ff_state=0 ");
 
       pstmt.setInt(1, user_id);
 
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
 
   public static String getStateTJ()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT state,count(1) as c from xiyou_new_role_logon where to_days(creation_date)=to_days(now()) group by state order by state ");
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int state = rs.getInt("state");
         int c = rs.getInt("c");
 
         rtn = rtn + state + ":" + c + "<br/>";
       }
     }
     catch (Exception e)
     {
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
     return rtn;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.HelpDAO
 * JD-Core Version:    0.6.2
 */