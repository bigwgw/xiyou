 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.City_Bean;
 import com.game.xiyou.bean.Official_Bean;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.YamenLogic;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class YamenDAO
 {
   public static final String INSERT_DENGJI = "insert into xiyou_official_info (user_id,site_id,official,parent,state,creation_date)values(?,?,0,?,0,now())";
   public static final String UPDATE_USER_HOME = "update xiyou_user_role set homeplace=? where id=? ";
   public static final String UPDATE_DENGJI = "update xiyou_official_info set official=1 where user_id=? and site_id=? ";
   public static final String UPDATE_OFFICIAL = "update xiyou_official_info set official=? where user_id=? ";
   public static final String SELECT_OFFICIAL_BY_USER = "select A.user_id,A.site_id,A.official,A.exploit,A.parent,A.state,A.creation_date,A.c_count,B.name as official_name,C.name from xiyou_official_info as A, xiyou_official_type as B,xiyou_user_role as C where A.official=B.id and A.user_id=? and A.user_id=C.id";
   public static final String SELECT_DIST_BY_SITE = "select B.district_id as dist  from `xiyou_site` as A ,`xiyou_site_area` as B where A.id=? and  A.area_id=B.id ";
   public static final String UPDATE_EXP = "update xiyou_official_info set exploit=exploit+? where user_id=?  ";
   public static final String UPDATE_EXP_TO_MAX = "update xiyou_official_info set exploit=? where user_id=? and exploit>? ";
   public static final String UPDATE_OFFICIAL_LVL = "update xiyou_official_info set official=? where user_id=?  ";
   public static final String SELECT_ALL_YAMEN_SITE = "select id  from `xiyou_site` where type_id=6 ";
   public static final String SELECT_TOP_OFFICIAL_BY_SITE = "select user_id,official,exploit,parent from xiyou_official_info where site_id=? and official>0 order by exploit desc,creation_date";
   public static final String UPDATE_OFFICIAL_WEEK_JIAN_EXP_GEL = "update xiyou_official_info set exploit=exploit*? where   (exploit-2000)<(c_count*100)  ";
   public static final String UPDATE_OFFICIAL_WEEK_JIAN_EXP_BIG = "update xiyou_official_info set exploit=exploit-1000 where   (exploit-2000)>=(c_count*100) ";
   public static final String SELECT_NEW_DJ_BY_SITE = "select user_id,parent,site_id from xiyou_official_info where state=0 ";
   public static final String UPDATE_OFFICIAL_TO_1 = "update xiyou_official_info set official=1 where site_id=? and official>0 ";
   public static final String UPDATE_DO_CIGUAN = "update xiyou_official_info set official=0,exploit=0 where user_id=? ";
   public static final String UPDATE_ADD_C_COUNT = "update xiyou_official_info set c_count=c_count+1 where user_id=? ";
   public static final String UPDATE_TS_C_COUNT = "update xiyou_official_info set c_count=c_count-1 where user_id=? ";
   public static final String SELECT_SEARCH = "select id  from `xiyou_user_role` where name=? ";
   public static final String INSERT_DJYJ = "insert into xiyou_official_djyj (add_user_id,p_user_id,site_id,creation_date,state)values(?,?,?,now(),0)";
   public static final String SELECT_MAX_DJYJ = "select max(id) as m  from `xiyou_official_djyj` ";
   public static final String SELECT_DJYJ_INFO = "select add_user_id,p_user_id,site_id from `xiyou_official_djyj` where id=? and state=0 ";
   public static final String DEL_DJYJ = "delete from xiyou_official_djyj where id=?";
   public static final String UPDATE_DOWN_PARENT = "update xiyou_official_info set parent=0  where parent=?";
   public static final String DEL_OFFICAL = "delete from xiyou_official_info where user_id=?";
   public static final String UPDATE_DEL_P_USER = "update xiyou_official_info set parent=0 where user_id=? and parent=?  ";
   public static final String SELECT_CITY_BEAN = "select citizen,limit_num from xiyou_site_limit where site_id=? ";
   public static final String UPDATE_CITY_CITIZEN = "update xiyou_site_limit set citizen=(select count(1) from xiyou_official_info where site_id=? ) where site_id=?";
   public static final String SELECT_CHECK_MON_OFFLINE = " SELECT A.user_id,A.site_id,A.parent,B.name   FROM xiyou_official_info as A , xiyou_user_role as B  where A.user_id=B.id and (TO_DAYS(now()) - TO_DAYS(B.last_logon))>31 and A.user_id not in (SELECT user_id FROM `xiyou_house` )";
 
   public static int addDengJi(int userid, int site, int p_user)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_official_info (user_id,site_id,official,parent,state,creation_date)values(?,?,0,?,0,now())");
 
       pstmt.setInt(1, userid);
       pstmt.setInt(2, site);
       pstmt.setInt(3, p_user);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("update xiyou_user_role set homeplace=? where id=? ");
 
       pstmt.setInt(1, site);
       pstmt.setInt(2, userid);
       pstmt.executeUpdate();
 
       update_citizen(site);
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
 
   public static int do_RenZhi(int userid, int site)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_official_info set official=1 where user_id=? and site_id=? ");
 
       pstmt.setInt(1, userid);
       pstmt.setInt(2, site);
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
 
   public static int set_official(int userid, int official)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_official_info set official=? where user_id=? ");
 
       pstmt.setInt(1, official);
       pstmt.setInt(2, userid);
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
 
   public static Official_Bean getUserOfficial(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Official_Bean bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.user_id,A.site_id,A.official,A.exploit,A.parent,A.state,A.creation_date,A.c_count,B.name as official_name,C.name from xiyou_official_info as A, xiyou_official_type as B,xiyou_user_role as C where A.official=B.id and A.user_id=? and A.user_id=C.id");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         bean = new Official_Bean();
         bean.setId(user_id);
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setSite_id(rs.getInt("site_id"));
         bean.setOfficial(rs.getInt("official"));
         bean.setExploit(rs.getInt("exploit"));
         bean.setParent(rs.getInt("parent"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getTimestamp("creation_date"));
         bean.setC_count(rs.getInt("c_count"));
 
         bean.setOfficial_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("official_name")));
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
 
   public static int add_Exploit(int userid, int exp)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_official_info set exploit=exploit+? where user_id=?  ");
 
       pstmt.setInt(1, exp);
       pstmt.setInt(2, userid);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("update xiyou_official_info set exploit=? where user_id=? and exploit>? ");
       pstmt.setInt(1, 50000);
       pstmt.setInt(2, userid);
       pstmt.setInt(3, 50000);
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
 
   public static int updatea_official_lvl(int userid, int official_lvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_official_info set official=? where user_id=?  ");
 
       pstmt.setInt(1, official_lvl);
       pstmt.setInt(2, userid);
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
 
   public static Integer getDistBySite(int site)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.district_id as dist  from `xiyou_site` as A ,`xiyou_site_area` as B where A.id=? and  A.area_id=B.id ");
       pstmt.setInt(1, site);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return new Integer(rs.getInt("dist"));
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
     return new Integer(1);
   }
 
   public static ArrayList<Integer> getAllYamen()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id  from `xiyou_site` where type_id=6 ");
       rs = pstmt.executeQuery();
 
       while (rs.next())
         list.add(new Integer(rs.getInt("id")));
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
 
   public static int week_Jian_Exp()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_official_info set exploit=exploit*? where   (exploit-2000)<(c_count*100)  ");
 
       pstmt.setFloat(1, 0.98F);
       pstmt.executeUpdate();
 
       pstmt.close();
       pstmt = con.prepareStatement("update xiyou_official_info set exploit=exploit-1000 where   (exploit-2000)>=(c_count*100) ");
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
 
   public static int delAllOfficialLvl(int site)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_official_info set official=1 where site_id=? and official>0 ");
 
       pstmt.setInt(1, site);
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
 
   public static int do_CiGuan(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_official_info set official=0,exploit=0 where user_id=? ");
 
       pstmt.setInt(1, user_id);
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
 
   public static ArrayList<Official_Bean> getTopOfficialBySite(int site)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select user_id,official,exploit,parent from xiyou_official_info where site_id=? and official>0 order by exploit desc,creation_date");
       pstmt.setInt(1, site);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Official_Bean ob = new Official_Bean();
 
         ob.setId(rs.getInt("user_id"));
         ob.setOfficial(rs.getInt("official"));
         ob.setExploit(rs.getInt("exploit"));
 
         list.add(ob);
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
 
   public static ArrayList<Official_Bean> getNewDJBySite()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select user_id,parent,site_id from xiyou_official_info where state=0 ");
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         Official_Bean ob = new Official_Bean();
         ob.setId(rs.getInt("user_id"));
         ob.setParent(rs.getInt("parent"));
         ob.setSite_id(rs.getInt("site_id"));
 
         list.add(ob);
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
 
   public static int add_C_Count(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_official_info set c_count=c_count+1 where user_id=? ");
 
       pstmt.setInt(1, user_id);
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
 
   public static int ts_C_Count(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_official_info set c_count=c_count-1 where user_id=? ");
 
       pstmt.setInt(1, user_id);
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
 
   public static int searchByName(String name)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int r = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id  from `xiyou_user_role` where name=? ");
       pstmt.setString(1, Tools.getString_gbk_to_iso(name));
       rs = pstmt.executeQuery();
 
       if (rs.next())
         r = rs.getInt("id");
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return 0;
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
     return r;
   }
 
   public static int saveDJYJ(int add_user, int userid, int site)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_official_djyj (add_user_id,p_user_id,site_id,creation_date,state)values(?,?,?,now(),0)");
       pstmt.setInt(1, add_user);
       pstmt.setInt(2, userid);
       pstmt.setInt(3, site);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("select max(id) as m  from `xiyou_official_djyj` ");
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         return rs.getInt("m");
       }
     }
     catch (Exception e)
     {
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
     catch (Exception localException12)
     {
     }
     return 0;
   }
 
   public static int[] getDJYJ_Info(int id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select add_user_id,p_user_id,site_id from `xiyou_official_djyj` where id=? and state=0 ");
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         int[] rtn = new int[3];
         rtn[0] = rs.getInt("add_user_id");
         rtn[1] = rs.getInt("p_user_id");
         rtn[2] = rs.getInt("site_id");
 
         return rtn;
       }
     }
     catch (Exception e)
     {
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
     catch (Exception localException12)
     {
     }
     return null;
   }
 
   public static int delDJYJ(int id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_official_djyj where id=?");
 
       pstmt.setInt(1, id);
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
 
   public static int del_Down_Parent(int id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_official_info set parent=0  where parent=?");
 
       pstmt.setInt(1, id);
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
 
   public static int del_Offical(int id, int site)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_official_info where user_id=?");
 
       pstmt.setInt(1, id);
       pstmt.executeUpdate();
 
       update_citizen(site);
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
 
   public static int del_parent(int userid, int p_user)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_official_info set parent=0 where user_id=? and parent=?  ");
 
       pstmt.setInt(1, userid);
       pstmt.setInt(2, p_user);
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
 
   public static City_Bean getCity_Bean(int site)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     City_Bean bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select citizen,limit_num from xiyou_site_limit where site_id=? ");
       pstmt.setInt(1, site);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         bean = new City_Bean();
         bean.setSite_id(site);
         bean.setCitizen(rs.getInt("citizen"));
         bean.setLimit(rs.getInt("limit_num"));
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
     return bean;
   }
 
   public static void update_citizen(int site)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     YamenLogic.clearCityBufBySite(site);
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_site_limit set citizen=(select count(1) from xiyou_official_info where site_id=? ) where site_id=?");
       pstmt.setInt(1, site);
       pstmt.setInt(2, site);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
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
 
   public static void check_offline_user()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" SELECT A.user_id,A.site_id,A.parent,B.name   FROM xiyou_official_info as A , xiyou_user_role as B  where A.user_id=B.id and (TO_DAYS(now()) - TO_DAYS(B.last_logon))>31 and A.user_id not in (SELECT user_id FROM `xiyou_house` )");
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         int userid = rs.getInt("user_id");
         int site_id = rs.getInt("site_id");
         int parent = rs.getInt("parent");
         String name = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
 
         if (parent > 0)
         {
           YamenLogic.add_Exploit(parent, -100);
 
           ts_C_Count(parent);
 
           ChatLogic.addPrivateChat(1000, "系统", parent, "", "您所引荐的用户" + name + "因长期未登陆被取消居民资格,您相应的功勋被扣减,请以后多与自己的居民互动,让他们投入到游戏乐趣避免居民流失.");
         }
 
         del_Offical(userid, site_id);
 
         ChatLogic.addPrivateChat(1000, "系统", userid, "", "因您长期未登陆被暂时取消居民资格,您可以再次受人邀请定居或自行到任何城市的官府申请定居.");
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
       catch (Exception localException6)
       {
       }
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.YamenDAO
 * JD-Core Version:    0.6.2
 */