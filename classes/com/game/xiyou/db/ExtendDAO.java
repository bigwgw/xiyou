 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ExtendAccBean;
 import com.game.xiyou.bean.ExtendBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class ExtendDAO
 {
   public static final String SELECT_EXT_LIST_BY_P_USER = "select m_user_id,psw,role_id,p_role_id,state,phone,creation_date from xiyou_extend where p_role_id=? ";
   public static final String SELECT_EXT_USER_LIST_BY_P_USER = "select id,name,lvl from xiyou_user_role where p_role=? and lvl>=30 order by lvl desc";
   public static final String SELECT_EXT_BY_USER = "select m_user_id,psw,role_id,p_role_id,state from xiyou_extend where m_user_id=? ";
   public static final String SELECT_EXT_BY_USER_FOR_FIRST_LOGON = "select m_user_id,psw,role_id,p_role_id,state from xiyou_extend where m_user_id=? and role_id=0 ";
   public static final String SELECT_EXT_ACC_BY_USER = "select role_id,money,gold,rmb,sum_money,sum_gold,sum_rmb,creation_date from xiyou_extend_acc where role_id=? ";
   public static final String INSERT_INTO_EXTEND = "insert into xiyou_extend (m_user_id,phone,psw,p_role_id,creation_date) values (?,?,?,?,now()) ";
   public static final String INSERT_INTO_EXTEND_ACC = "insert into xiyou_extend_acc(role_id,creation_date) values (?,now()) ";
   public static final String DEL_EXTEND = "delete from xiyou_extend where role_id=? and p_role_id=? ";
   public static final String UPDATE_P_ROLE = "update xiyou_user_role set p_role=? where id=? ";
   public static final String UPDATE_EXTEND_ROLE = "update xiyou_extend set role_id=?,m_user_id=? ,creation_date=now() where m_user_id=? and p_role_id=? ";
   public static final String UPDATE_CLEAR_P_ROLE = "update xiyou_user_role set p_role=0 where id=? ";
   public static final String UPDATE_ADD_EXT_ACC_GOLD = "update xiyou_extend_acc set gold=gold+? where role_id=? ";
   public static final String UPDATE_ADD_EXT_ACC_RMB = "update xiyou_extend_acc set rmb=rmb+? where role_id=? ";
   public static final String UPDATE_ADD_EXT_ACC_GOLD_S = "update xiyou_extend_acc set gold=gold+?,sum_gold=sum_gold+?  where role_id=? ";
   public static final String UPDATE_ADD_EXT_ACC_RMB_S = "update xiyou_extend_acc set rmb=rmb+?,sum_rmb=sum_rmb+? where role_id=? ";
   public static final String INSERT_EXTEND_ACC_LOG = "insert into xiyou_extend_acc_log(role_id,type,money,ext_role,descr,creation_date) values (?,?,?,?,?,now()) ";
   public static final String SELECT_TOP_LIST_BY_GOLD = "select A.role_id,A.sum_gold,A.sum_rmb,B.name  from xiyou_extend_acc as A , xiyou_user_role as B where A.role_id=B.id and A.sum_gold>0  order by A.sum_gold desc limit 0,100 ";
   public static final String SELECT_TOP_LIST_BY_RMB = "select A.role_id,A.sum_gold,A.sum_rmb,B.name  from xiyou_extend_acc as A , xiyou_user_role as B where A.role_id=B.id and A.sum_rmb>0  order by A.sum_rmb desc limit 0,100";
 
   public static ArrayList<UserRole> getTOPExtendUserList(int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 1)
       {
         pstmt = con.prepareStatement("select A.role_id,A.sum_gold,A.sum_rmb,B.name  from xiyou_extend_acc as A , xiyou_user_role as B where A.role_id=B.id and A.sum_rmb>0  order by A.sum_rmb desc limit 0,100");
       }
       else
       {
         pstmt = con.prepareStatement("select A.role_id,A.sum_gold,A.sum_rmb,B.name  from xiyou_extend_acc as A , xiyou_user_role as B where A.role_id=B.id and A.sum_gold>0  order by A.sum_gold desc limit 0,100 ");
       }
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserRole bean = new UserRole();
         bean.setId(rs.getInt("role_id"));
         bean.setExp(rs.getInt("sum_rmb"));
         bean.setGold(rs.getInt("sum_gold"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
 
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
 
   public static int add_Extend_Acc_Log(int role_id, int ext_role, int type, int money, int desc)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_extend_acc_log(role_id,type,money,ext_role,descr,creation_date) values (?,?,?,?,?,now()) ");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, type);
       pstmt.setInt(3, money);
       pstmt.setInt(4, ext_role);
       pstmt.setInt(5, desc);
 
       pstmt.executeUpdate();
 
       return 1;
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return -9;
   }
 
   public static int add_Extend_Acc_Gold(int role_id, int gold)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (gold > 0)
       {
         pstmt = con.prepareStatement("update xiyou_extend_acc set gold=gold+?,sum_gold=sum_gold+?  where role_id=? ");
         pstmt.setInt(1, gold);
         pstmt.setInt(2, gold);
         pstmt.setInt(3, role_id);
       }
       else
       {
         pstmt = con.prepareStatement("update xiyou_extend_acc set gold=gold+? where role_id=? ");
         pstmt.setInt(1, gold);
         pstmt.setInt(2, role_id);
       }
 
       pstmt.executeUpdate();
 
       return 1;
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return -9;
   }
 
   public static int add_Extend_Acc_RMB(int role_id, int rmb)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (rmb > 0)
       {
         pstmt = con.prepareStatement("update xiyou_extend_acc set rmb=rmb+?,sum_rmb=sum_rmb+? where role_id=? ");
         pstmt.setInt(1, rmb);
         pstmt.setInt(2, rmb);
         pstmt.setInt(3, role_id);
       }
       else
       {
         pstmt = con.prepareStatement("update xiyou_extend_acc set rmb=rmb+? where role_id=? ");
         pstmt.setInt(1, rmb);
         pstmt.setInt(2, role_id);
       }
 
       pstmt.executeUpdate();
 
       return 1;
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return -9;
   }
 
   public static int delExtend(int user_id, int p_user_id, int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("delete from xiyou_extend where role_id=? and p_role_id=? ");
 
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, p_user_id);
 
       pstmt.executeUpdate();
 
       if (role_id == 0)
       {
         SanGuoLogic.deleteUser(user_id);
       }
       else
       {
         pstmt.close();
 
         pstmt = con.prepareStatement("update xiyou_user_role set p_role=0 where id=? ");
 
         pstmt.setInt(1, role_id);
 
         pstmt.executeUpdate();
       }
 
       return 1;
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return -9;
   }
 
   public static int delExtendForLvlUp(int role_id, int p_user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("delete from xiyou_extend where role_id=? and p_role_id=? ");
 
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, p_user_id);
 
       pstmt.executeUpdate();
 
       return 1;
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return -9;
   }
 
   public static int setRole_P_User(int p_user_id, int user_id, int m_user_id, int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_user_role set p_role=? where id=? ");
 
       pstmt.setInt(1, p_user_id);
       pstmt.setInt(2, role_id);
 
       pstmt.executeUpdate();
 
       pstmt.close();
 
       pstmt = con.prepareStatement("update xiyou_extend set role_id=?,m_user_id=? ,creation_date=now() where m_user_id=? and p_role_id=? ");
 
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, user_id);
       pstmt.setInt(3, m_user_id);
       pstmt.setInt(4, p_user_id);
 
       pstmt.executeUpdate();
 
       return 1;
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return -9;
   }
 
   public static int addExtendManager(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_extend_acc(role_id,creation_date) values (?,now()) ");
 
       pstmt.setInt(1, user_id);
 
       pstmt.executeUpdate();
 
       return 1;
     }
     catch (Exception localException2)
     {
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return -9;
   }
 
   public static int addExtend(int user_id, String phone, int psw, int p_user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_extend (m_user_id,phone,psw,p_role_id,creation_date) values (?,?,?,?,now()) ");
 
       pstmt.setInt(1, user_id);
       pstmt.setString(2, phone);
       pstmt.setInt(3, psw);
       pstmt.setInt(4, p_user_id);
 
       pstmt.executeUpdate();
 
       return 1;
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return -9;
   }
 
   public static ArrayList<ExtendBean> getExtendList(int p_user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select m_user_id,psw,role_id,p_role_id,state,phone,creation_date from xiyou_extend where p_role_id=? ");
 
       pstmt.setInt(1, p_user_id);
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         ExtendBean bean = new ExtendBean();
         bean.setUser_id(rs.getInt("m_user_id"));
         bean.setPsw(rs.getInt("psw"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setP_role_id(rs.getInt("p_role_id"));
         bean.setState(rs.getInt("state"));
         bean.setPhone(Tools.getString_ISO_8859_1_to_gbk(rs.getString("phone")));
         bean.setCreation_date(rs.getTimestamp("creation_date"));
 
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
 
   public static ExtendBean getExtendByUserID(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select m_user_id,psw,role_id,p_role_id,state from xiyou_extend where m_user_id=? ");
 
       pstmt.setInt(1, user_id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         ExtendBean bean = new ExtendBean();
         bean.setUser_id(rs.getInt("m_user_id"));
         bean.setPsw(rs.getInt("psw"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setP_role_id(rs.getInt("p_role_id"));
         bean.setState(rs.getInt("state"));
 
         return bean;
       }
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
     return null;
   }
 
   public static ExtendBean getExtendByUserIDForFirstLogon(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select m_user_id,psw,role_id,p_role_id,state from xiyou_extend where m_user_id=? and role_id=0 ");
 
       pstmt.setInt(1, user_id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         ExtendBean bean = new ExtendBean();
         bean.setUser_id(rs.getInt("m_user_id"));
         bean.setPsw(rs.getInt("psw"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setP_role_id(rs.getInt("p_role_id"));
         bean.setState(rs.getInt("state"));
 
         return bean;
       }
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
     return null;
   }
 
   public static ExtendAccBean getExtendAcc(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select role_id,money,gold,rmb,sum_money,sum_gold,sum_rmb,creation_date from xiyou_extend_acc where role_id=? ");
 
       pstmt.setInt(1, user_id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         ExtendAccBean bean = new ExtendAccBean();
 
         bean.setRole_id(rs.getInt("role_id"));
         bean.setMoney(rs.getInt("money"));
         bean.setGold(rs.getInt("gold"));
         bean.setRmb(rs.getInt("rmb"));
         bean.setSum_money(rs.getInt("sum_money"));
         bean.setSum_gold(rs.getInt("sum_gold"));
         bean.setSum_rmb(rs.getInt("sum_rmb"));
 
         return bean;
       }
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
     return null;
   }
 
   public static ArrayList<UserRole> getMyExtendUserList(int p_user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id,name,lvl from xiyou_user_role where p_role=? and lvl>=30 order by lvl desc");
 
       pstmt.setInt(1, p_user_id);
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserRole bean = new UserRole();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setLvl(rs.getInt("lvl"));
 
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.ExtendDAO
 * JD-Core Version:    0.6.2
 */