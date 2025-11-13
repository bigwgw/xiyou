 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MateBean;
 import com.game.xiyou.bean.MateMemBean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.MateLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class MateDAO
 {
   public static final String SELECT_MATE_MEM_BY_USER = "select A.id,A.creator_id,A.site,A.state,A.creation_date,A.use_goods_type,C.name as u_name from xiyou_mate as A, xiyou_mate_mem as B ,xiyou_user_role as C where A.id=B.mate_id and B.user_id=? and B.user_id=C.id";
   public static final String SELECT_MATE_BY_ID = "select A.id,A.creator_id,A.site,A.state,A.creation_date,C.name as u_name from xiyou_mate as A ,xiyou_user_role as C where  A.id=? and A.creator_id=C.id";
   public static final String SELECT_FRD_MATES = "select A.id,A.creator_id,A.site,A.state,A.creation_date,B.name from xiyou_mate as A ,xiyou_user_role as B,xiyou_user_friend as C,xiyou_mate_yq as D where A.id=D.mate_id and C.user_id=? and D.user_id=C.user_id and A.state=0 and A.site=?  and C.friend_id=A.creator_id and B.id=A.creator_id group by id";
   public static final String SELECT_MATE_MEM_LIST_BY_ID = "select A.name as mate_name,A.id,A.creator_id,A.site,A.state,A.creation_date,B.user_id ,C.name as u_name from xiyou_mate as A, xiyou_mate_mem as B ,xiyou_user_role as C where A.id=B.mate_id and A.id=? and B.user_id=C.id";
   public static final String INSERT_MATE = "insert into xiyou_mate (creator_id,site,name,state,creation_date,use_goods_type)values(?,?,?,0,now(),?)";
   public static final String SELECT_MAX_MATE_ID = "select max(id) as m from xiyou_mate where site=?";
   public static final String INSERT_MATE_MEM = "insert into xiyou_mate_mem (user_id,mate_id)values(?,?)";
   public static final String DEL_MATE_MEM = "delete from xiyou_mate_mem where mate_id=?";
   public static final String DEL_MATE = "delete from xiyou_mate where id=?";
   public static final String DEL_MATE_MEM_BY_ID = "delete from xiyou_mate_mem where mate_id=? and user_id=?";
   public static final String DEL_USER_TITLE = "delete xiyou_user_title where user_id=? and title_id=?";
   public static final String UPDATE_MATE_STATE = "update xiyou_mate set state=? where id=?";
   public static final String DEL_MATE_YQ = "delete from xiyou_mate_yq  where mate_id=?";
   public static final String SELECT_CHECK_FRD = "select hyd from xiyou_user_friend where user_id=? and friend_id=? and state=1";
   public static final String SELECT_FRDS = "select A.friend_id,B.name from xiyou_user_friend as A,xiyou_user_role as B where A.user_id=? and A.state=1 and A.hyd>=? and A.friend_id=B.id ";
   public static final String INSERT_MATE_YQ = "insert into xiyou_mate_yq (user_id,mate_id)values(?,?)";
   public static final String SELECT_FRDS_FOR_PUSH = " select friend_id from xiyou_user_friend where user_id=? and state=1";
   public static final String SELECT_CHECK_YQ = "SELECT user_id FROM `xiyou_mate_yq` where user_id=? and mate_id=?";
   public static final String INSERT_MATE_QUIT = "insert into xiyou_mate_quit (user_id,mate_id,creation_date,fd_count)values(?,?,now(),0)";
   public static final String SELECT_QUIT = "SELECT fd_count FROM `xiyou_mate_quit` where user_id=? and mate_id=?";
   public static final String INSERT_QUIT_TP = "insert into xiyou_mate_quit_tp (user_id,mate_id,q_user_id,type)values(?,?,?,?)";
   public static final String UPDATE_QUIT_FD = "update  xiyou_mate_quit set fd_count=fd_count+1 where user_id=? and mate_id=?";
   public static final String DELETE_QUIT_TP = "delete from xiyou_mate_quit_tp where q_user_id=? and mate_id=?";
   public static final String DELETE_QUIT = "delete from xiyou_mate_quit where user_id=? and mate_id=?";
   public static final String SELECT_QUIT_TP = "SELECT type FROM `xiyou_mate_quit_tp` where user_id=? and mate_id=? and q_user_id=? ";
   public static final String SELECT_QUIT_TIMEOUT = "SELECT user_id,mate_id FROM `xiyou_mate_quit` where  ADDDATE(creation_date, INTERVAL 1 day)<now()  ";
   public static final String SELECT_CHECK_STATE_0 = "SELECT id FROM `xiyou_mate` where  state=0 and ADDDATE(creation_date, INTERVAL 1 day)<now()  ";
   public static final String SELECT_MATE_NAME = "select * from xiyou_mate where name = ?";
 
   public static MateMemBean getMateMemBeanByUserID(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MateMemBean bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.id,A.creator_id,A.site,A.state,A.creation_date,A.use_goods_type,C.name as u_name from xiyou_mate as A, xiyou_mate_mem as B ,xiyou_user_role as C where A.id=B.mate_id and B.user_id=? and B.user_id=C.id");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         bean = new MateMemBean();
         bean.setMate_id(rs.getInt("id"));
         bean.setCreateUser(rs.getInt("creator_id"));
         bean.setSite(rs.getInt("site"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getTimestamp("creation_date"));
         bean.setUser_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("u_name")));
         bean.setUse_goods_type(rs.getInt("use_goods_type"));
         bean.setUser_id(user_id);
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
     return bean;
   }
 
   public static MateBean getMateBeanByID(int mid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MateBean bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.id,A.creator_id,A.site,A.state,A.creation_date,C.name as u_name from xiyou_mate as A ,xiyou_user_role as C where  A.id=? and A.creator_id=C.id");
       pstmt.setInt(1, mid);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         bean = new MateBean();
         bean.setMate_id(rs.getInt("id"));
         bean.setCreateUser(rs.getInt("creator_id"));
         bean.setSite(rs.getInt("site"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getTimestamp("creation_date"));
         bean.setCreateUser_Name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("u_name")));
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
     return bean;
   }
 
   public static ArrayList<MateMemBean> getMateMemList(int mate_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.name as mate_name,A.id,A.creator_id,A.site,A.state,A.creation_date,B.user_id ,C.name as u_name from xiyou_mate as A, xiyou_mate_mem as B ,xiyou_user_role as C where A.id=B.mate_id and A.id=? and B.user_id=C.id");
       pstmt.setInt(1, mate_id);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         MateMemBean bean = new MateMemBean();
         bean.setMate_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("mate_name")));
         bean.setMate_id(rs.getInt("id"));
         bean.setCreateUser(rs.getInt("creator_id"));
         bean.setSite(rs.getInt("site"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getTimestamp("creation_date"));
         bean.setUser_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("u_name")));
         bean.setUser_id(rs.getInt("user_id"));
 
         list.add(bean);
       }
     } catch (Exception e) {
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
 
   public static int create_Mate(int user_id, int site, String name, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = -9;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_mate (creator_id,site,name,state,creation_date,use_goods_type)values(?,?,?,0,now(),?)");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, site);
       pstmt.setString(3, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(4, type);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("select max(id) as m from xiyou_mate where site=?");
       pstmt.setInt(1, site);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         id = rs.getInt("m");
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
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
     return id;
   }
 
   public static int addMateMem(int user_id, int mate_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_mate_mem (user_id,mate_id)values(?,?)");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, mate_id);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
     finally {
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
 
   public static int cancelMate(int mate_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_mate_mem where mate_id=?");
       pstmt.setInt(1, mate_id);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("delete from xiyou_mate where id=?");
       pstmt.setInt(1, mate_id);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("delete from xiyou_mate_yq  where mate_id=?");
       pstmt.setInt(1, mate_id);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
     finally {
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
 
   public static int startMate(int mate_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_mate set state=? where id=?");
       pstmt.setInt(1, 1);
       pstmt.setInt(2, mate_id);
       pstmt.executeUpdate();
 
       pstmt.close();
 
       pstmt = con.prepareStatement("delete from xiyou_mate_yq  where mate_id=?");
       pstmt.setInt(1, mate_id);
       pstmt.executeUpdate();
 
       ArrayList list = MateLogic.getMateMemList(mate_id);
       pushMateInfo(mate_id, list);
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
     finally {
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
     return 1;
   }
 
   private static void pushMateInfo(int mate_id, ArrayList<MateMemBean> list)
   {
     ArrayList push_ed = new ArrayList();
     String msg = "";
 
     for (int i = 0; i < list.size(); i++)
     {
       msg = msg + ((MateMemBean)list.get(i)).getUser_name() + ",";
     }
     msg = msg.substring(0, msg.length() - 1);
     String site_name = "";
     site_name = SiteLogic.getSiteInfo(((MateMemBean)list.get(1)).getSite()).getName();
 
     msg = msg + "在" + site_name + "义结金兰";
 
     for (int i = 0; i < list.size(); i++)
     {
       pushMateFrds(((MateMemBean)list.get(i)).getUser_id(), msg, push_ed);
     }
   }
 
   public static void pushMateFrds(int user_id, String msg, ArrayList<Integer> push_ed)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" select friend_id from xiyou_user_friend where user_id=? and state=1");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         if (!push_ed.contains(new Integer(rs.getInt("friend_id"))))
         {
           ChatLogic.addPrivateChat(1000, "系统", rs.getInt("friend_id"), "", msg);
           push_ed.add(new Integer(rs.getInt("friend_id")));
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
       }
       catch (Exception localException6)
       {
       }
     }
   }
 
   public static int quitMate(int mate_id, int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_mate_mem where mate_id=? and user_id=?");
       pstmt.setInt(1, mate_id);
       pstmt.setInt(2, user_id);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
     finally {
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
     return 1;
   }
 
   public static boolean checkFrd(int c_user, int a_user)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean rtn = false;
 
     label164: 
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select hyd from xiyou_user_friend where user_id=? and friend_id=? and state=1");
       pstmt.setInt(1, c_user);
       pstmt.setInt(2, a_user);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         if (rs.getInt("hyd") < 1000)
           break label164;
         rtn = true;
       }
     } catch (Exception e)
     {
       e.printStackTrace();
       return false;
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
     return rtn;
   }
 
   public static int getFrdHYD(int c_user, int a_user)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean rtn = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select hyd from xiyou_user_friend where user_id=? and friend_id=? and state=1");
       pstmt.setInt(1, c_user);
       pstmt.setInt(2, a_user);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getInt("hyd");
     }
     catch (Exception e) {
       e.printStackTrace();
       return 0;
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
 
   public static boolean checkFrdYQ(int user, int m_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean rtn = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT user_id FROM `xiyou_mate_yq` where user_id=? and mate_id=?");
       pstmt.setInt(1, user);
       pstmt.setInt(2, m_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         rtn = true;
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return false;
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
     return rtn;
   }
 
   public static ArrayList<MateBean> getMatesByFrd(int a_user, int site_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.id,A.creator_id,A.site,A.state,A.creation_date,B.name from xiyou_mate as A ,xiyou_user_role as B,xiyou_user_friend as C,xiyou_mate_yq as D where A.id=D.mate_id and C.user_id=? and D.user_id=C.user_id and A.state=0 and A.site=?  and C.friend_id=A.creator_id and B.id=A.creator_id group by id");
       pstmt.setInt(1, a_user);
       pstmt.setInt(2, site_id);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         MateBean bean = new MateBean();
         bean.setMate_id(rs.getInt("id"));
         bean.setCreateUser(rs.getInt("creator_id"));
         bean.setSite(rs.getInt("site"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getTimestamp("creation_date"));
         bean.setCreateUser_Name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
 
         list.add(bean);
       }
     } catch (Exception e) {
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
 
   public static ArrayList<UserRole> getFrdByUser(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.friend_id,B.name from xiyou_user_friend as A,xiyou_user_role as B where A.user_id=? and A.state=1 and A.hyd>=? and A.friend_id=B.id ");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, 1000);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         UserRole bean = new UserRole();
         bean.setId(rs.getInt("friend_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
 
         list.add(bean);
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
 
   public static int addYQ(int mate_id, int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_mate_yq (user_id,mate_id)values(?,?)");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, mate_id);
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
       } catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int addMemQuit(int mate_id, int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_mate_quit (user_id,mate_id,creation_date,fd_count)values(?,?,now(),0)");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, mate_id);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
     finally {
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
 
   public static int getFDQuitCount(int mate_id, int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT fd_count FROM `xiyou_mate_quit` where user_id=? and mate_id=?");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, mate_id);
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         return rs.getInt("fd_count");
       }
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
     return -1;
   }
 
   public static int addQuitTP(int mate_id, int user_id, int q_user, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_mate_quit_tp (user_id,mate_id,q_user_id,type)values(?,?,?,?)");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, mate_id);
       pstmt.setInt(3, q_user);
       pstmt.setInt(4, type);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
     finally {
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
 
   public static int addQuitFD(int mate_id, int q_user)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update  xiyou_mate_quit set fd_count=fd_count+1 where user_id=? and mate_id=?");
       pstmt.setInt(1, q_user);
       pstmt.setInt(2, mate_id);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
     finally {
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
 
   public static int del_Quit(int mate_id, int q_user)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_mate_quit_tp where q_user_id=? and mate_id=?");
       pstmt.setInt(1, q_user);
       pstmt.setInt(2, mate_id);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("delete from xiyou_mate_quit where user_id=? and mate_id=?");
       pstmt.setInt(1, q_user);
       pstmt.setInt(2, mate_id);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
     finally {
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
 
   public static boolean has_Quit_TP(int mate_id, int user_id, int q_user) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT type FROM `xiyou_mate_quit_tp` where user_id=? and mate_id=? and q_user_id=? ");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, mate_id);
       pstmt.setInt(3, q_user);
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         return true;
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return false;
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
 
   public static void check_quit()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT user_id,mate_id FROM `xiyou_mate_quit` where  ADDDATE(creation_date, INTERVAL 1 day)<now()  ");
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         int mate_id = rs.getInt("mate_id");
         int user_id = rs.getInt("user_id");
 
         del_Quit(mate_id, user_id);
 
         if (MateLogic.getMateMemList(mate_id).size() < 2)
         {
           cancelMate(mate_id);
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
       }
       catch (Exception localException6)
       {
       }
     }
   }
 
   public static void check_Mate_state0()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT id FROM `xiyou_mate` where  state=0 and ADDDATE(creation_date, INTERVAL 1 day)<now()  ");
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         int mate_id = rs.getInt("id");
 
         cancelMate(mate_id);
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
   }
 
   public static boolean isMateNameExist(String name) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_mate where name = ?");
       pstmt.setString(1, Tools.getString_gbk_to_iso(name));
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
       e.printStackTrace();
       return false;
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.MateDAO
 * JD-Core Version:    0.6.2
 */