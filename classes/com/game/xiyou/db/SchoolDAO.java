 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.BaiShiBean;
 import com.game.xiyou.bean.SmlBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.SchoolLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class SchoolDAO
 {
   public static final String INSERT_SHITU = "insert into xiyou_shitu (user_id,t_user_id,creation_date)values(?,?,now()) ";
   public static final String DEL_SHITU = "update  xiyou_shitu set state=-1 where user_id=?";
   public static final String DO_CS_MR = "update  xiyou_shitu set state=2 where user_id=? and state>=0";
   public static final String SEL_BS_DATE = "select (TO_DAYS(now())-TO_DAYS(creation_date)) as d from xiyou_shitu where user_id=? and state <> -1";
   public static final String SEL_BS_STATE = "select state  from xiyou_shitu where user_id=?";
   public static final String SEL_SML_INFO = "select * from xiyou_shitu_sml where t_rid=?";
   public static final String SEL_SML_MRGX_LOGS = "select * from xiyou_shitu_sml_logs where t_rid=?";
   public static final String SEL_YDAYS_SUM_INFO = "select sum(exp) as exp,sum(s1) as s1,sum(s2) as s2,sum(s3) as s3,sum(s4) as s4,sum(s5) as s5 from xiyou_shitu_sml_add_logs where rid=? and TO_DAYS(now())-1=TO_DAYS(creation_date)";
   public static final String INSERT_SML_INFO = "insert into xiyou_shitu_sml (t_rid,exp,s1,s2,s3,s4,s5)values(?,?,?,?,?,?,? )";
   public static final String INSERT_SML_LOGS = "insert into xiyou_shitu_sml_logs (rid,t_rid,exp,s1,s2,s3,s4,s5,creation_date)values(?,?,?,?,?,?,?,?,now() )";
   public static final String INSERT_SML_ADD_LOGS = "insert into xiyou_shitu_sml_add_logs (rid,exp,s1,s2,s3,s4,s5,creation_date)values(?,?,?,?,?,?,?,now() )";
   public static final String UPDATE_INCEART_SML_INFO = "update xiyou_shitu_sml set exp=exp+?,s1=s1+?,s2=s2+?,s3=s3+?,s4=s4+?,s5=s5+? where t_rid=?";
   public static final String SELECT_TEACH_ID_BY_USER = "select t_user_id from xiyou_shitu where user_id=? and state>=0 ";
   public static final String SELECT_TD_COUNT_ID_BY_USER = "select count(1) as c from xiyou_shitu where t_user_id=? and state=0";
   public static final String SELECT_TD_BY_SF = "select B.id,B.sex,B.name,B.lvl,B.titlename,B.roletype from xiyou_shitu as A , xiyou_user_role as B where A.t_user_id=? and A.user_id=B.id and A.state=0";
   public static final String SELECT_MR_COUNT_ID_BY_USER = "select count(1) as c from xiyou_shitu where t_user_id=? and state=2";
   public static final String SELECT_MR_BY_SF = "select B.id,B.sex,B.name,B.lvl,B.titlename from xiyou_shitu as A , xiyou_user_role as B where A.t_user_id=? and A.user_id=B.id and A.state=2";
   private static String INSERT_INTO_FRIEND = "insert into xiyou_user_friend(user_id,friend_id,state,creation_date)values(?,?,1,now())";
   public static final String SELECT_BAISHITIE_0 = "select A.user_id,A.content,B.name,B.titlename,B.lvl from xiyou_school_bs as A,xiyou_user_role as B where A.user_id=B.id order by A.creation_date desc";
   public static final String SELECT_BAISHITIE_1 = "select A.user_id,A.content,B.name,B.titlename,B.lvl from xiyou_school_st as A,xiyou_user_role as B where A.user_id=B.id order by A.creation_date desc";
   public static final String SELECT_BAISHITIE_BY_USER_0 = "select A.user_id,A.content,B.name,B.titlename,B.lvl,C.name as typename from xiyou_school_bs as A,xiyou_user_role as B,xiyou_role_type as C where A.user_id=B.id and A.user_id=? and B.roletype=C.id";
   public static final String SELECT_BAISHITIE_BY_USER_1 = "select A.user_id,A.content,B.name,B.titlename,B.lvl,C.name as typename from xiyou_school_st as A,xiyou_user_role as B,xiyou_role_type as C where A.user_id=B.id and A.user_id=? and B.roletype=C.id ";
   private static String INSERT_INTO_BST = "insert into xiyou_school_bs(user_id,content,creation_date)values(?,?,now())";
   private static String INSERT_INTO_STT = "insert into xiyou_school_st(user_id,content,creation_date)values(?,?,now())";
 
   private static String UPDATE_BST = "update xiyou_school_bs set content=?,creation_date=now() where user_id=?";
 
   private static String UPDATE_STT = "update xiyou_school_st set content=?,creation_date=now() where user_id=?";
 
   private static String INSERT_INTO_BST_RP = "insert into xiyou_school_bs_rp(user_id,t_user_id,creation_date)values(?,?,now())";
   private static String INSERT_INTO_STT_RP = "insert into xiyou_school_st_rp(user_id,s_user_id,creation_date)values(?,?,now())";
 
   private static String DEL_BST_RP_BY_RPUSER = "delete from xiyou_school_bs_rp where user_id=?";
   private static String DEL_STT_RP_BY_RPUSER = "delete from xiyou_school_st_rp where user_id=?";
 
   private static String DEL_BST_RP_BY_TIE = "delete from xiyou_school_bs_rp where t_user_id=?";
   private static String DEL_STT_RP_BY_TIE = "delete from xiyou_school_st_rp where s_user_id=?";
 
   private static String DEL_BST_RP_BY_RPUSER_AND_TIE = "delete from xiyou_school_bs_rp where user_id=? and t_user_id=? ";
   private static String DEL_STT_RP_BY_RPUSER_AND_TIE = "delete from xiyou_school_st_rp where user_id=? and s_user_id=? ";
   public static final String SELECT_BST_RP_TIE = "select A.user_id,B.name,B.titlename,B.lvl from xiyou_school_bs_rp as A,xiyou_user_role as B where A.user_id=B.id and A.t_user_id=? order by A.creation_date desc ";
   public static final String SELECT_STT_RP_TIE = "select A.user_id,B.name,B.titlename,B.lvl from xiyou_school_st_rp as A,xiyou_user_role as B where A.user_id=B.id and A.s_user_id=? order by A.creation_date desc ";
   private static String DEL_BST = "delete from xiyou_school_bs where user_id=?";
   private static String DEL_STT = "delete from xiyou_school_st where user_id=?";
   public static final String SELECT_HAS_RP_BST = "select user_id from xiyou_school_bs_rp where user_id=? and t_user_id=?";
   public static final String SELECT_HAS_RP_STT = "select user_id from xiyou_school_st_rp where user_id=? and s_user_id=?";
   public static final String SELECT_TODAY_HAS_ST = "select t_user_id from xiyou_shitu where t_user_id=? and state<2 and TO_DAYS(now())=TO_DAYS(creation_date)";
   public static final String SELECT_IS_TODAY_BS = "select t_user_id from xiyou_shitu where user_id=? and t_user_id=? and state=0 and TO_DAYS(now())=TO_DAYS(creation_date)";
 
   public static int do_FB_BST(int user_id, String content, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 0)
       {
         pstmt = con.prepareStatement(INSERT_INTO_BST);
       }
       else
       {
         pstmt = con.prepareStatement(INSERT_INTO_STT);
       }
 
       pstmt.setInt(1, user_id);
       pstmt.setString(2, Tools.getString_gbk_to_iso(content));
 
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int do_Update_BST(int user_id, String content, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 0)
       {
         pstmt = con.prepareStatement(UPDATE_BST);
       }
       else
       {
         pstmt = con.prepareStatement(UPDATE_STT);
       }
 
       pstmt.setString(1, Tools.getString_gbk_to_iso(content));
       pstmt.setInt(2, user_id);
 
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int do_RP(int user_id, int t_s_user_id, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 0)
       {
         pstmt = con.prepareStatement(INSERT_INTO_BST_RP);
       }
       else
       {
         pstmt = con.prepareStatement(INSERT_INTO_STT_RP);
       }
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, t_s_user_id);
       pstmt.executeUpdate();
     }
     catch (Exception localException)
     {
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
     return 1;
   }
 
   public static int del_RP_By_RpUSERandTID(int user_id, int t_user, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 0)
       {
         pstmt = con.prepareStatement(DEL_BST_RP_BY_RPUSER_AND_TIE);
       }
       else
       {
         pstmt = con.prepareStatement(DEL_STT_RP_BY_RPUSER_AND_TIE);
       }
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, t_user);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int del_RP_By_RpUSER(int user_id, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 0)
       {
         pstmt = con.prepareStatement(DEL_BST_RP_BY_RPUSER);
       }
       else
       {
         pstmt = con.prepareStatement(DEL_STT_RP_BY_RPUSER);
       }
 
       pstmt.setInt(1, user_id);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int del_RP_By_RpTIE(int t_id, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 0)
       {
         pstmt = con.prepareStatement(DEL_BST_RP_BY_TIE);
       }
       else
       {
         pstmt = con.prepareStatement(DEL_STT_RP_BY_TIE);
       }
 
       pstmt.setInt(1, t_id);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     } finally {
       try {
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
     SchoolLogic.clearRPBuf(t_id, type);
 
     return 1;
   }
 
   public static int del_TIE(int user_id, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     del_RP_By_RpTIE(user_id, type);
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 0)
       {
         pstmt = con.prepareStatement(DEL_BST);
       }
       else
       {
         pstmt = con.prepareStatement(DEL_STT);
       }
 
       pstmt.setInt(1, user_id);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4) {
       }
     }
     SchoolLogic.clearBufByUser(user_id, type);
 
     return 1;
   }
 
   public static int do_bs(int user_id, int t_user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int oper_mk = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_shitu (user_id,t_user_id,creation_date)values(?,?,now()) ");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, t_user_id);
       oper_mk = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return -9;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4) {
       }
     }
     return oper_mk;
   }
 
   public static int do_cs(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int oper_mk = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update  xiyou_shitu set state=-1 where user_id=?");
       pstmt.setInt(1, user_id);
       oper_mk = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return -9;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4) {
       }
     }
     return oper_mk;
   }
 
   public static int do_cs_to_MR(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int oper_mk = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update  xiyou_shitu set state=2 where user_id=? and state>=0");
       pstmt.setInt(1, user_id);
       oper_mk = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return -9;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4) {
       }
     }
     return oper_mk;
   }
 
   public static Integer getUserTeacher(int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Integer r = new Integer(0);
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select t_user_id from xiyou_shitu where user_id=? and state>=0 ");
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next())
         r = new Integer(rs.getInt("t_user_id"));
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
     return r;
   }
 
   public static int getUserTD_Count(int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int r = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(1) as c from xiyou_shitu where t_user_id=? and state=0");
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next())
         r = rs.getInt("c");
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
     return r;
   }
 
   public static int getUserMR_Count(int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int r = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(1) as c from xiyou_shitu where t_user_id=? and state=2");
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next())
         r = rs.getInt("c");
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
     return r;
   }
 
   public static ArrayList<UserRole> getUserList_By_T(int t_userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select B.id,B.sex,B.name,B.lvl,B.titlename,B.roletype from xiyou_shitu as A , xiyou_user_role as B where A.t_user_id=? and A.user_id=B.id and A.state=0");
       pstmt.setInt(1, t_userid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserRole bean = new UserRole();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setTitleName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("titlename")));
         bean.setLvl(rs.getInt("lvl"));
         bean.setSex(rs.getInt("sex"));
         bean.setRoletype(rs.getInt("roletype"));
         list.add(bean);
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
 
   public static ArrayList<UserRole> getMRList_By_T(int t_userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select B.id,B.sex,B.name,B.lvl,B.titlename from xiyou_shitu as A , xiyou_user_role as B where A.t_user_id=? and A.user_id=B.id and A.state=2");
       pstmt.setInt(1, t_userid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserRole bean = new UserRole();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setTitleName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("titlename")));
         bean.setLvl(rs.getInt("lvl"));
         bean.setSex(rs.getInt("sex"));
 
         list.add(bean);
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
 
   public static boolean insertFriend(int userid, int friendid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_INTO_FRIEND);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, friendid);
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
 
   public static ArrayList<BaiShiBean> getBaiShiList(int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 0)
       {
         pstmt = con.prepareStatement("select A.user_id,A.content,B.name,B.titlename,B.lvl from xiyou_school_bs as A,xiyou_user_role as B where A.user_id=B.id order by A.creation_date desc");
       }
       else
       {
         pstmt = con.prepareStatement("select A.user_id,A.content,B.name,B.titlename,B.lvl from xiyou_school_st as A,xiyou_user_role as B where A.user_id=B.id order by A.creation_date desc");
       }
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         BaiShiBean bean = new BaiShiBean();
         bean.setId(rs.getInt("user_id"));
         bean.setUserid(rs.getInt("user_id"));
         bean.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setTitleName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("titlename")));
         bean.setLvl(rs.getInt("lvl"));
 
         list.add(bean);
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
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static BaiShiBean getBaiShiByUser(int user_id, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 0)
       {
         pstmt = con.prepareStatement("select A.user_id,A.content,B.name,B.titlename,B.lvl,C.name as typename from xiyou_school_bs as A,xiyou_user_role as B,xiyou_role_type as C where A.user_id=B.id and A.user_id=? and B.roletype=C.id");
       }
       else
       {
         pstmt = con.prepareStatement("select A.user_id,A.content,B.name,B.titlename,B.lvl,C.name as typename from xiyou_school_st as A,xiyou_user_role as B,xiyou_role_type as C where A.user_id=B.id and A.user_id=? and B.roletype=C.id ");
       }
 
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         BaiShiBean bean = new BaiShiBean();
         bean.setId(rs.getInt("user_id"));
         bean.setUserid(rs.getInt("user_id"));
         bean.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setTitleName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("titlename")));
         bean.setLvl(rs.getInt("lvl"));
         bean.setOfficialname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("typename")));
 
         if (SiteLogic.getUserWhere(bean.getId()) != null)
         {
           return bean;
         }
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
 
   public static ArrayList<UserRole> getTIE_RP_TIE(int t_id, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 0)
       {
         pstmt = con.prepareStatement("select A.user_id,B.name,B.titlename,B.lvl from xiyou_school_bs_rp as A,xiyou_user_role as B where A.user_id=B.id and A.t_user_id=? order by A.creation_date desc ");
       }
       else
       {
         pstmt = con.prepareStatement("select A.user_id,B.name,B.titlename,B.lvl from xiyou_school_st_rp as A,xiyou_user_role as B where A.user_id=B.id and A.s_user_id=? order by A.creation_date desc ");
       }
       pstmt.setInt(1, t_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserRole bean = new UserRole();
         bean.setId(rs.getInt("user_id"));
         bean.setUserid(rs.getInt("user_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setTitleName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("titlename")));
         bean.setLvl(rs.getInt("lvl"));
 
         if ((type == 1) || (SiteLogic.getUserWhere(bean.getId()) != null))
         {
           list.add(bean);
         }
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
 
   public static boolean hasRP(int user_id, int t_user, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 0)
       {
         pstmt = con.prepareStatement("select user_id from xiyou_school_bs_rp where user_id=? and t_user_id=?");
       }
       else
       {
         pstmt = con.prepareStatement("select user_id from xiyou_school_st_rp where user_id=? and s_user_id=?");
       }
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, t_user);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally {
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
     return false;
   }
 
   public static int getBS_Days(int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int r = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select (TO_DAYS(now())-TO_DAYS(creation_date)) as d from xiyou_shitu where user_id=? and state <> -1");
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next())
         r = rs.getInt("d");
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
     return r;
   }
 
   public static int getBS_State(int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int r = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select state  from xiyou_shitu where user_id=?");
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next())
         r = rs.getInt("state");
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
     return r;
   }
 
   public static SmlBean get_MR_yday_info(int rid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SmlBean sml = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(exp) as exp,sum(s1) as s1,sum(s2) as s2,sum(s3) as s3,sum(s4) as s4,sum(s5) as s5 from xiyou_shitu_sml_add_logs where rid=? and TO_DAYS(now())-1=TO_DAYS(creation_date)");
       pstmt.setInt(1, rid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         sml = new SmlBean();
         sml.setExp(rs.getInt("exp"));
         sml.setS1(rs.getInt("s1"));
         sml.setS2(rs.getInt("s2"));
         sml.setS3(rs.getInt("s3"));
         sml.setS4(rs.getInt("s4"));
         sml.setS5(rs.getInt("s5"));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
     } finally {
       try {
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
     return sml;
   }
 
   public static SmlBean get_SML_info(int t_rid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SmlBean sml = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_shitu_sml where t_rid=?");
       pstmt.setInt(1, t_rid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         sml = new SmlBean();
         sml.setT_rid(t_rid);
         sml.setExp(rs.getInt("exp"));
         sml.setS1(rs.getInt("s1"));
         sml.setS2(rs.getInt("s2"));
         sml.setS3(rs.getInt("s3"));
         sml.setS4(rs.getInt("s4"));
         sml.setS5(rs.getInt("s5"));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
     } finally {
       try {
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
     return sml;
   }
 
   public static int insert_MR_T_SML_info(int t_rid, int exp, int s1, int s2, int s3, int s4, int s5)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_shitu_sml (t_rid,exp,s1,s2,s3,s4,s5)values(?,?,?,?,?,?,? )");
       pstmt.setInt(1, t_rid);
       pstmt.setInt(2, exp);
       pstmt.setInt(3, s1);
       pstmt.setInt(4, s2);
       pstmt.setInt(5, s3);
       pstmt.setInt(6, s4);
       pstmt.setInt(7, s5);
 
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
 
   public static int inceart_MR_T_SML_info(int t_rid, int exp, int s1, int s2, int s3, int s4, int s5)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_shitu_sml set exp=exp+?,s1=s1+?,s2=s2+?,s3=s3+?,s4=s4+?,s5=s5+? where t_rid=?");
 
       pstmt.setInt(1, exp);
       pstmt.setInt(2, s1);
       pstmt.setInt(3, s2);
       pstmt.setInt(4, s3);
       pstmt.setInt(5, s4);
       pstmt.setInt(6, s5);
       pstmt.setInt(7, t_rid);
 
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
 
   public static int insert_MR_T_SML_Logs(int rid, int t_rid, int exp, int s1, int s2, int s3, int s4, int s5)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_shitu_sml_logs (rid,t_rid,exp,s1,s2,s3,s4,s5,creation_date)values(?,?,?,?,?,?,?,?,now() )");
       pstmt.setInt(1, rid);
       pstmt.setInt(2, t_rid);
       pstmt.setInt(3, exp);
       pstmt.setInt(4, s1);
       pstmt.setInt(5, s2);
       pstmt.setInt(6, s3);
       pstmt.setInt(7, s4);
       pstmt.setInt(8, s5);
 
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
 
   public static int insert_SML_Add_Logs(int rid, int exp, int s1, int s2, int s3, int s4, int s5)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_shitu_sml_add_logs (rid,exp,s1,s2,s3,s4,s5,creation_date)values(?,?,?,?,?,?,?,now() )");
       pstmt.setInt(1, rid);
       pstmt.setInt(2, exp);
       pstmt.setInt(3, s1);
       pstmt.setInt(4, s2);
       pstmt.setInt(5, s3);
       pstmt.setInt(6, s4);
       pstmt.setInt(7, s5);
 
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
 
   public static ArrayList<SmlBean> get_SML_MRGX_List(int t_rid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_shitu_sml_logs where t_rid=?");
       pstmt.setInt(1, t_rid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SmlBean sml = new SmlBean();
 
         sml = new SmlBean();
         sml.setT_rid(t_rid);
         sml.setRid(rs.getInt("rid"));
         sml.setExp(rs.getInt("exp"));
         sml.setS1(rs.getInt("s1"));
         sml.setS2(rs.getInt("s2"));
         sml.setS3(rs.getInt("s3"));
         sml.setS4(rs.getInt("s4"));
         sml.setS5(rs.getInt("s5"));
         sml.setCreation_date(rs.getTimestamp("creation_date"));
 
         list.add(sml);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
     } finally {
       try {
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
 
   public static boolean get_today_has_st(int t_userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select t_user_id from xiyou_shitu where t_user_id=? and state<2 and TO_DAYS(now())=TO_DAYS(creation_date)");
       pstmt.setInt(1, t_userid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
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
     return false;
   }
 
   public static boolean is_today_BS(int t_userid, int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select t_user_id from xiyou_shitu where user_id=? and t_user_id=? and state=0 and TO_DAYS(now())=TO_DAYS(creation_date)");
       pstmt.setInt(1, userid);
       pstmt.setInt(2, t_userid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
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
     return false;
   }
 
   public static int selectRoleGetTDTLZPrizecount(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean find = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_role_get_td_tlz_prize`   where roleid=?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         return rs.getInt("count");
       }
 
       rs.close();
       pstmt.close();
       pstmt = con.prepareStatement("insert into `xiyou_role_get_td_tlz_prize`   values(?,0)");
       pstmt.setInt(1, roleid);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -1;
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
     return 0;
   }
 
   public static boolean updateRoleGetTDTLZPrizeCount(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `xiyou_role_get_td_tlz_prize` set count=count+1 where roleid=?");
 
       pstmt.setInt(1, roleid);
 
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static int day_clear_role_get_td_tlz_prize_count() {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `xiyou_role_get_td_tlz_prize` set count=0");
 
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       }
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.SchoolDAO
 * JD-Core Version:    0.6.2
 */