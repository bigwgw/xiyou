 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.Official_Bean;
 import com.game.xiyou.bean.ReligionInviteLog;
 import com.game.xiyou.bean.ReligionInviteMinssion;
 import com.game.xiyou.bean.Religion_Bean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.AccomplishmentLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.ReligionLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.TitleLogic;
 import com.game.xiyou.logic.YamenLogic;
 import com.sjgo5.forum.Util;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.io.PrintStream;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.sql.Timestamp;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 
 public class ReligionDAO
 {
   public static final String SELECT_CHECK_NAME = "select id from xiyou_religion where name=? and state>0";
   public static final String INSERT_RELIGION = "insert into xiyou_religion (user_id,name,descr,state,level,creation_date)values(?,?,?,1,1,now()) ";
   public static final String SELECT_NEW_ID = "select max(id) as m from xiyou_religion";
   public static final String INSERT_MEM = "insert into xiyou_religion_member (user_id,r_id,status,district,kang1,kang2,creation_date)values(?,?,?,?,?,?,now()) ";
   public static final String DEL_MEM_SQ = "delete from xiyou_religion_member where user_id=? ";
   public static final String UPDATE_MEM_LEAVE = "update xiyou_religion_member set status=-1 , creation_date=now() where user_id=? ";
   public static final String UPDATE_CLEAR_3DAY_MEM_LEAVE = "delete from xiyou_religion_member where  status=-1 and to_days(now())-to_days(creation_date)>2";
   public static final String UPDATE_MEM_ZW = "update xiyou_religion_member set status=? where user_id=? and r_id=? ";
   public static final String DEL_RELIGION = "update xiyou_religion set state=0 where r_id=? ";
   public static final String UPDATE_MEM_SQ_ADD = "update xiyou_religion_member set status=1 where user_id=? and r_id=? ";
   public static final String UPDATE_REL_STATE_CG = "update xiyou_religion set state=2,money=? where id=? ";
   public static final String SELECT_NEW_MASTER = "select user_id from xiyou_religion_member where r_id=? order by  status=3  desc ,status=4 desc ,status=5 desc , present desc  limit 0,1";
   public static final String SELECT_REL_LIST = "select id,name,credit,level,mem_count,hyd from xiyou_religion where state>0 ";
   public static final String UPDATE_REL_MEM_COUNT = "update xiyou_religion set mem_count=(select count(1) from xiyou_religion_member where r_id=? and status>0) where  id=? ";
   public static final String UPDATE_REL_HYD = "update xiyou_religion set hyd=(select sum(A.hyd) from xiyou_user_role as A ,xiyou_religion_member as B where A.id=B.user_id and B.status>0 and B.r_id=?) where id=?";
   public static final String SELECT_REL_BY_USER = "select A.id,A.name,A.credit,A.level,A.mem_count,A.descr,A.min_lvl,B.kang1,B.kang2,A.forum_id,  B.status,B.present,B.user_id,B.district,C.name as u_name,C.sex,B.r_money from xiyou_religion as A, xiyou_religion_member as B,xiyou_user_role as C where A.id=B.r_id and B.user_id=? and B.user_id=C.id";
   public static final String SELECT_REL_BY_ID = "select id,name,credit,descr,state,level,kang1,kang2,money,mem_count,user_id,set_kang1,set_kang2,forum_id,hyd,min_lvl from xiyou_religion  where id=? and state>0";
   public static final String UPDATE_JIAOYI = "update xiyou_religion set descr=? where id=?";
   public static final String SELECT_ZHUN_MEM_LIST = "select A.user_id,B.name,B.sex from xiyou_religion_member as A,xiyou_user_role as B where A.user_id=B.id and A.status=0 and A.r_id=?";
   public static final String SELECT_MEM_LIST = "select A.user_id,B.name,B.sex,B.hyd,A.district,A.present,A.status,A.r_id,B.lvl,C.name as r_name  from xiyou_religion_member as A,xiyou_user_role as B,xiyou_religion as C where A.user_id=B.id and A.status>0 and A.r_id=? and A.r_id=C.id order by status=2 desc,status=3 desc,status=4 desc ,status=5 desc, status=6 desc,present desc";
   public static final String SELECT_MEM_LIST_DISTINCTION = "select A.user_id,B.name,B.sex,B.hyd,A.district,A.present,A.status,A.r_id,B.lvl,C.name as r_name  from xiyou_religion_member as A,xiyou_user_role as B,xiyou_religion as C where A.user_id=B.id and A.status>0 and A.r_id=? and A.r_id=C.id and B.lvl between ? and ?+9 order by status=2 desc,status=3 desc,status=4 desc ,status=5 desc, status=6 desc,present desc";
   public static final String SELECT_MEM_LIST_DIST = "select A.user_id,B.name,B.sex,B.hyd,A.status,A.district,A.present,A.status,A.r_id,B.lvl,C.name as r_name  from xiyou_religion_member as A,xiyou_user_role as B,xiyou_religion as C where A.user_id=B.id and (A.status=1 or A.status=5) and A.r_id=? and A.district=? and A.r_id=C.id order by status=2 desc,status=3 desc,status=4 desc  ,status=5 desc, status=6 desc,present desc";
   public static final String SELECT_DIST_NAME = "select name from xiyou_site_district where id=? ";
   public static final String UPDATE_MEM_GX = "update xiyou_religion_member set present=present+? where user_id=? and r_id=? ";
   public static final String UPDATE_REL_MONEY = "update xiyou_religion set money=money+? where id=? ";
   public static final String INSERT_GX_LOG = "insert into  xiyou_religion_coin_log (user_id,r_id,money,creation_date)values(?,?,?,now())";
   public static final String SELECT_MEM_BY_STATUS = "select user_id from xiyou_religion_member where r_id=? and status=? ";
   public static final String SELECT_MEM_BY_STATUS_DIST = "select user_id from xiyou_religion_member where r_id=? and status=? and district=? ";
   public static final String UPDATE_REL_KANG1 = "update xiyou_religion set kang1=? where id=? ";
   public static final String UPDATE_REL_KANG2 = "update xiyou_religion set kang2=? where id=? ";
   public static final String UPDATE_REL_MEM_KANG1 = "update xiyou_religion_member set kang1=? where user_id=? ";
   public static final String UPDATE_REL_MEM_KANG2 = "update xiyou_religion_member set kang2=? where user_id=? ";
   public static final String UPDATE_REL_TMP_KANG1 = "update xiyou_religion set set_kang1=? where id=? ";
   public static final String UPDATE_REL_TMP_KANG2 = "update xiyou_religion set set_kang2=? where id=? ";
   public static final String INSERT_LOG = "insert into xiyou_religion_log (r_id,type,descr,creation_date)values(?,?,?,now())";
   public static final String SELECT_LOGS = "select type,descr,creation_date from xiyou_religion_log where r_id=? order by id desc limit 0,500";
   public static final String UPDATE_REL_WEEK_MONEY = "update xiyou_religion set money=money*0.99 where money>0 and state>1";
   public static final String UPDATE_REL_WEEK_CREDIT = "update xiyou_religion set credit=credit*0.99 where credit>300 and state>1";
   public static final String UPDATE_MEM_WEEK_P = "update xiyou_religion_member set present=present*0.99 where present>0 and state>0";
   public static final String SELECT_CHECK_24H_NEW = "select id,user_id from xiyou_religion where state=1 and TIMESTAMPADD(DAY,1,creation_date)<now()";
   public static final String DEL_REL_MEM_BY_REL = "delete from xiyou_religion_member where r_id=? ";
   public static final String DEL_COIN_LOG_MEM_BY_REL = "delete from xiyou_religion_coin_log where r_id=? ";
   public static final String DEL_LOG_MEM_BY_REL = "delete from xiyou_religion_log where r_id=? ";
   public static final String DEL_REL_BY_ID = "delete from xiyou_religion where id=? ";
   public static final String UPDATE_REL_STATE_DEL = "update  xiyou_religion set state=0 where id=? ";
   public static final String UPDATE_REL_WEEK_KANG_UPDATE = "update xiyou_religion set kang1=set_kang1 ,kang2=set_kang2 where  kang1<>set_kang1 or kang2<>set_kang2";
   public static final String SELECT_CHECK_MONEY = "select id,money from xiyou_religion where state>1";
   public static final String UPDATE_REL_FL_MONEY = "update xiyou_religion set money=money-? where id=?";
   public static final String UPDATE_REL_MEM_R_MONEY = "update xiyou_religion_member set r_money=?,act_time = now() where r_id=? and user_id=?";
   public static final String UPDATE_MEM_DIST = "update xiyou_religion_member set district=?,status=? where user_id=? ";
   public static final String SELECT_JY_COUNT = "select count(1) as c from xiyou_religion_member where r_id=? and status=6";
   public static final String UPDATE_REL_LEVEL_UP = "update xiyou_religion set level=? where id=? ";
   public static final String UPDATE_REL_CREDIT = "update  xiyou_religion set credit=credit+? where id=? ";
   public static final String UPDATE_REL_FORUMID = "update  xiyou_religion set forum_id=? where id=? ";
   public static final String SELECT_FIGHT_USER = "select playerid as c from sect_fight_player where fightid=? and turnid=? and sectid=?";
   public static final String SELECT_OFFLINE_MASTER = "SELECT A.user_id,A.r_id,B.name FROM xiyou_religion_member as A , xiyou_user_role as B where A.status=2 and A.user_id=B.id and (TO_DAYS(now())-TO_DAYS(B.last_logon))>8 ";
   public static final String INSERT_MEM_NEW = "insert into xiyou_religion_sq (user_id,r_id,state,creation_date)values(?,?,0,now()) ";
   public static final String SELECT_ZHUN_MEM_LIST_NEW = "select A.user_id,A.type,B.name,B.sex from xiyou_religion_sq as A,xiyou_user_role as B where A.user_id=B.id  and A.r_id=?";
   public static final String DEL_MEM_SQ_NEW = "delete from xiyou_religion_sq where user_id=? and r_id=? ";
   public static final String DEL_MEM_ALL_SQ_NEW = "delete from xiyou_religion_sq where user_id=? ";
   public static final String SELECT_SQ_MEM = "select user_id  from xiyou_religion_sq where user_id=? and r_id=? ";
   public static final String UPDATE_MIN_LVL = "update  xiyou_religion set min_lvl=? where id=? ";
   private static final String SELECT_REL_BY_STR = "select a.id,a.user_id,a.name from xiyou_religion as a where a.state > 0 and a.name like ? order by a.hyd limit 0,? ";
   private static final String INSERT_RELIGION_INVITE_MINSSION = "insert into religion_invite_mission() values(?,?,?,?,?,?,?,?,now())";
   private static final String UPDATE_RELIGION_INVITE_MINSSION_BY_ID = "update religion_invite_mission set leader_id=?,min_lvl=?,money=?,total_num=?,pay_type=?,num=?,state=? ,creation_date=now() where religion_id=?";
   private static final String SELECT_RELIGION_INVITE_MISSION = "select * from religion_invite_mission where religion_id = ?";
   private static final String DEL_RELIGION_INVITE_MINSSION = "update religion_invite_mission set state= 2 where religion_id=?";
   private static final String INSERT_RELIGION_INVITE_LOG = "insert into religion_invite_log(religion_id,religion_name,role_id,invite_id,invite_name,state,money,creation_date) values(?,?,?,?,?,?,?,now())";
   private static final String SELECT_RELIGION_INVITE_LOG = "select * from religion_invite_log where role_id=? and state =1 ";
   private static final String DEL_INVITE_INFO = "delete from religion_invite_log where id=?";
   private static final String UPDATE_INVITE_LOG = "update religion_invite_log set state =? where id=?";
   private static final String UPDATE_SQ_TYPE = "update xiyou_religion_sq set type=? where r_id=? and user_id=?";
   private static final String SELECT_RELIGION_INVITE_LOG_BY_ID = "select * from religion_invite_log where id=?";
   private static final String DEL_INVITE_INFO_BY_RELIGION = "delete from religion_invite_log where religion_id=? ";
   private static final String DEL_ALL_INVITE_LOG = "delete from religion_invite_log where role_id =?";
   private static final String SELECT_RELIGION_INVITE_SETTING = "select * from religion_invite_setting where role_id=?";
   private static final String INSERT_RELIGION_INVITE_SETTING = "insert into religion_invite_setting(role_id,creation_date,state) values(?,now(),1)";
   private static final String UPDATE_RELIGION_INVITE_SETTING = "update religion_invite_setting set creation_date=now() ,state =1 where role_id=?";
   private static final String SELECT_RELIGION_INVITE_SETTING_USEFULL = "select * from religion_invite_setting where role_id=? and HOUR(timediff( now(),creation_date))<=72 and state=1";
   private static final String UPDATE_RELIGION_INVITE_SETTING_STATE = "update religion_invite_setting set  state =0 where role_id=?";
   private static final String SELECT_LAST_INVITE_LOG = "select * from religion_invite_log where invite_id=? and role_id=? order by creation_date desc limit 1";
   public static final String SELECT_MANAGER = "select B.user_id from xiyou_religion as A ,xiyou_religion_member as B where B.r_id = ? and B.r_id = A.id and B.status>1 && B.status<5";
   public static final String SELECT_GZ_MEM_LIST = "select * from xiyou_religion_member where r_id = ? and status > 1 and status < 6";
 
   public static ArrayList<MyReligion_Bean> getReligionManagerInfo(int rid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select B.user_id from xiyou_religion as A ,xiyou_religion_member as B where B.r_id = ? and B.r_id = A.id and B.status>1 && B.status<5");
 
       pstmt.setInt(1, rid);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         MyReligion_Bean bean = new MyReligion_Bean();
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
 
   public static boolean checkName(String name)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select id from xiyou_religion where name=? and state>0");
       pstmt.setString(1, Tools.getString_gbk_to_iso(name));
       rs = pstmt.executeQuery();
       if (rs.next())
         return false;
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
     return true;
   }
 
   public static int create_religion(int user_id, String name, String jy, MyReligion_Bean mrb)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int new_id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_religion (user_id,name,descr,state,level,creation_date)values(?,?,?,1,1,now()) ");
 
       pstmt.setInt(1, user_id);
       pstmt.setString(2, Tools.getString_gbk_to_iso(name));
       pstmt.setString(3, Tools.getString_gbk_to_iso(jy));
       pstmt.executeUpdate();
 
       pstmt.close();
 
       pstmt = con.prepareStatement("select max(id) as m from xiyou_religion");
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         new_id = rs.getInt("m");
       }
 
       int dist = 1;
       if (YamenLogic.getUserOfficial(user_id) != null) {
         dist = YamenLogic.getDistBySite(YamenLogic.getUserOfficial(
           user_id).getSite_id());
       }
 
       if (mrb != null) {
         delete_mem(user_id);
       }
 
       add_mem(new_id, user_id, 2, dist);
     }
     catch (Exception e) {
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
     return new_id;
   }
 
   public static int add_mem(int rid, int user_id, int status, int area)
   {
     Religion_Bean bean = ReligionLogic.getReligionInfo(rid);
 
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_religion_member (user_id,r_id,status,district,kang1,kang2,creation_date)values(?,?,?,?,?,?,now()) ");
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, rid);
       pstmt.setInt(3, status);
       pstmt.setInt(4, area);
 
       pstmt.setInt(5, bean.getKang1());
       pstmt.setInt(6, bean.getKang2());
 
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
 
   public static int setMin_lvl(int rid, int min_lvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update  xiyou_religion set min_lvl=? where id=? ");
 
       pstmt.setInt(1, min_lvl);
       pstmt.setInt(2, rid);
 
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
 
   public static int add_mem_new(int rid, int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_religion_sq (user_id,r_id,state,creation_date)values(?,?,0,now()) ");
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, rid);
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
 
   public static int delete_mem(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_religion_member where user_id=? ");
 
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
 
   public static int delete_mem_new(int user_id, int r_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_religion_sq where user_id=? and r_id=? ");
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, r_id);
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
 
   public static int delete_all_sq_new(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_religion_sq where user_id=? ");
 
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
 
   public static int leave_mem(int user_id, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_religion_member set status=-1 , creation_date=now() where user_id=? ");
 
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
 
   public static int check_leave_mem_3day()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_religion_member where  status=-1 and to_days(now())-to_days(creation_date)>2");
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
 
   public static int update_REL_MEM_COUNT(int r_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_religion set mem_count=(select count(1) from xiyou_religion_member where r_id=? and status>0) where  id=? ");
 
       pstmt.setInt(1, r_id);
       pstmt.setInt(2, r_id);
       pstmt.executeUpdate();
 
       ReligionLogic.clearReligionBufByID(r_id);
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
 
   public static int update_REL_HYD(int r_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_religion set hyd=(select sum(A.hyd) from xiyou_user_role as A ,xiyou_religion_member as B where A.id=B.user_id and B.status>0 and B.r_id=?) where id=?");
 
       pstmt.setInt(1, r_id);
       pstmt.setInt(2, r_id);
       pstmt.executeUpdate();
 
       ReligionLogic.clearReligionBufByID(r_id);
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
 
   public static int auto_set_new_Master(int id, int old_master)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select user_id from xiyou_religion_member where r_id=? order by  status=3  desc ,status=4 desc ,status=5 desc , present desc  limit 0,1");
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
 
       if ((rs.next()) && (rs.getInt("user_id") != old_master))
       {
         rm_zw(rs.getInt("user_id"), id, 2);
         MyReligion_Bean mrb = ReligionLogic.getUserReligion(rs
           .getInt("user_id"));
         save_Log(id, 1, mrb.getUser_name() + "被自动任命为新任" + 
           mrb.getLeadTit());
 
         TitleLogic.increateUserTitleForReligion(rs.getInt("user_id"), 
           mrb.getName() + mrb.getLeadTit());
 
         ReligionLogic.clearReligionBufByUser(rs.getInt("user_id"));
 
         return rs.getInt("user_id");
       }
 
       del_Rel(id);
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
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
     return 1;
   }
 
   public static int rm_zw(int user_id, int r_id, int status)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_religion_member set status=? where user_id=? and r_id=? ");
 
       pstmt.setInt(1, status);
       pstmt.setInt(2, user_id);
       pstmt.setInt(3, r_id);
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
 
   public static int do_gx(int user_id, int r_id, int money)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_religion_member set present=present+? where user_id=? and r_id=? ");
       pstmt.setInt(1, money);
       pstmt.setInt(2, user_id);
       pstmt.setInt(3, r_id);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("update xiyou_religion set money=money+? where id=? ");
       pstmt.setInt(1, money);
       pstmt.setInt(2, r_id);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("insert into  xiyou_religion_coin_log (user_id,r_id,money,creation_date)values(?,?,?,now())");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, r_id);
       pstmt.setInt(3, money);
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
 
   public static int add_money(int r_id, int money) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_religion set money=money+? where id=? ");
       pstmt.setInt(1, money);
       pstmt.setInt(2, r_id);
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
 
   public static int do_level_up(int r_id, int level)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_religion set level=? where id=? ");
       pstmt.setInt(1, level);
       pstmt.setInt(2, r_id);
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
 
   public static int do_add_mem(int user_id, int r_id, int managerID)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     MyReligion_Bean rb = ReligionLogic.getUserReligion(user_id);
     if (rb == null) {
       return -5;
     }
     if (r_id != rb.getId())
       return -6;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_religion_member set status=1 where user_id=? and r_id=? ");
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, r_id);
 
       pstmt.executeUpdate();
 
       update_REL_MEM_COUNT(r_id);
       update_REL_HYD(r_id);
 
       String manager_name = "";
       MyReligion_Bean mur = ReligionLogic.getUserReligion(managerID);
       if (mur != null) {
         manager_name = mur.getUser_name();
       }
 
       ChatLogic.addPrivateChat(1000, "系统", user_id, "", 
         Util.filterString(manager_name + "批准您加入" + rb.getName() + 
         "，您可以点击'派'察看您的教派"));
 
       Religion_Bean bean = ReligionLogic.getReligionInfo(r_id);
 
       mur = ReligionLogic.getUserReligion(bean.getUser_id());
       if (mur != null) {
         manager_name = mur.getUser_name();
       }
 
       TitleLogic.increateUserTitleForReligionNormal(user_id, bean
         .getName());
 
       if (bean.getState() == 1)
       {
         if (bean.getMem_count() >= 10)
         {
           create_REL_CG(r_id);
           save_Log(r_id, 1, "教派正式成立");
 
           TitleLogic.increateUserHistory(bean.getUser_id(), 1, 
             manager_name + "成立了教派:" + mur.getName());
 
           TitleLogic.increateUserTitleForReligion(bean.getUser_id(), 
             mur.getName() + bean.getLeadTit());
 
           ChatLogic.sendWordChat(bean.getName() + "教派正式成立");
 
           push_all_mem_create_scu(r_id);
         }
 
       }
 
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
 
   public static int do_add_mem_new(int user_id, int r_id, int managerID)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     if (!hasMemSq(user_id, r_id)) {
       return -77;
     }
     try
     {
       Religion_Bean bean = ReligionLogic.getReligionInfo(r_id);
 
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_religion_member (user_id,r_id,status,district,kang1,kang2,creation_date)values(?,?,?,?,?,?,now()) ");
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, r_id);
       pstmt.setInt(3, 1);
       pstmt.setInt(4, 1);
       pstmt.setInt(5, bean.getKang1());
       pstmt.setInt(6, bean.getKang2());
 
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("delete from xiyou_religion_sq where user_id=? ");
       pstmt.setInt(1, user_id);
 
       pstmt.executeUpdate();
       pstmt.close();
 
       update_REL_MEM_COUNT(r_id);
       update_REL_HYD(r_id);
 
       String manager_name = "";
       MyReligion_Bean mur = ReligionLogic.getUserReligion(managerID);
       if (mur != null) {
         manager_name = mur.getUser_name();
       }
 
       ChatLogic.addPrivateChat(1000, "系统", user_id, "", manager_name + "批准您加入" + mur.getName() + 
         "，您可以点击'功能'项中'教派'察看您的教派信息");
 
       mur = ReligionLogic.getUserReligion(bean.getUser_id());
       if (mur != null) {
         manager_name = mur.getUser_name();
       }
 
       TitleLogic.increateUserTitleForReligionNormal(user_id, bean
         .getName());
 
       if (bean.getState() == 1)
       {
         if (bean.getMem_count() >= 10)
         {
           create_REL_CG(r_id);
           save_Log(r_id, 1, "教派正式成立");
 
           TitleLogic.increateUserHistory(mur.getUser_id(), 1, 
             manager_name + "成立了教派:" + mur.getName());
 
           TitleLogic.increateUserTitleForReligion(mur.getUser_id(), 
             mur.getName() + bean.getLeadTit());
 
           ChatLogic.sendWordChat(bean.getName() + "教派正式成立");
 
           push_all_mem_create_scu(r_id);
         }
 
       }
 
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
 
   public static boolean hasMemSq(int user_id, int rid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select user_id  from xiyou_religion_sq where user_id=? and r_id=? ");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, rid);
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         return true;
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
     catch (Exception localException12)
     {
     }
     return false;
   }
 
   public static void push_all_mem_create_scu(int rid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.user_id,B.name,B.sex,B.hyd,A.district,A.present,A.status,A.r_id,B.lvl,C.name as r_name  from xiyou_religion_member as A,xiyou_user_role as B,xiyou_religion as C where A.user_id=B.id and A.status>0 and A.r_id=? and A.r_id=C.id order by status=2 desc,status=3 desc,status=4 desc ,status=5 desc, status=6 desc,present desc");
       pstmt.setInt(1, rid);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         if (rs.getInt("status") == 2)
         {
           ChatLogic.addPrivateChat(1000, "系统", rs.getInt("user_id"), 
             "", "您的教派创建成功，可以点击[功能]项的[教派]管理您的教派");
           AccomplishmentLogic.updateAccomplishment(rs.getInt("user_id"), 9, 0, 0);
         }
         else {
           ChatLogic.addPrivateChat(1000, "系统", rs.getInt("user_id"), 
             "", "您加入的教派创建成功，可以点击[功能]项的[教派]查看您的教派");
         }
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
 
   public static int create_REL_CG(int r_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_religion set state=2,money=? where id=? ");
 
       int money = 0;
       money = 500000;
 
       pstmt.setInt(1, money);
       pstmt.setInt(2, r_id);
 
       pstmt.executeUpdate();
 
       ReligionLogic.clearReligionBufByID(r_id);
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
 
   public static ArrayList<Religion_Bean> getReligionList(int type, int isMem)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String orderStr = "";
       if (isMem == 1)
         switch (type) {
         case 1:
           orderStr = " order by  mem_count desc";
           break;
         case 2:
           orderStr = " order by  hyd desc";
           break;
         case 3:
           orderStr = " order by  credit desc";
         default:
           break;
         }
       else switch (type) {
         case 1:
           orderStr = " order by state, mem_count ";
           break;
         case 2:
           orderStr = " order by state, hyd desc";
           break;
         case 3:
           orderStr = " order by state, credit desc";
         }
 
 
       pstmt = con.prepareStatement("select id,name,credit,level,mem_count,hyd from xiyou_religion where state>0 " + orderStr);
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         Religion_Bean bean = new Religion_Bean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setCredit(rs.getInt("credit"));
         bean.setLevel(rs.getInt("level"));
         bean.setR_hyd(rs.getInt("hyd"));
 
         bean.setMem_count(rs.getInt("mem_count"));
 
         ReligionLogic.setMaster_Info_to_Bean(bean);
 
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
 
   public static MyReligion_Bean getUserReligion(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MyReligion_Bean bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.id,A.name,A.credit,A.level,A.mem_count,A.descr,A.min_lvl,B.kang1,B.kang2,A.forum_id,  B.status,B.present,B.user_id,B.district,C.name as u_name,C.sex,B.r_money from xiyou_religion as A, xiyou_religion_member as B,xiyou_user_role as C where A.id=B.r_id and B.user_id=? and B.user_id=C.id");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         bean = new MyReligion_Bean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setCredit(rs.getInt("credit"));
         bean.setLevel(rs.getInt("level"));
         bean.setMem_count(rs.getInt("mem_count"));
         bean.setPresent(rs.getInt("present"));
         bean.setStatus(rs.getInt("status"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("descr")));
 
         bean.setKang1(rs.getInt("kang1"));
         bean.setKang2(rs.getInt("kang2"));
 
         bean.setMin_lvl(rs.getInt("min_lvl"));
 
         bean.setForum_id(rs.getInt("forum_id"));
 
         bean.setDistrict(rs.getInt("district"));
 
         bean.setUser_id(rs.getInt("user_id"));
         bean.setUser_name(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("u_name")));
         bean.setSex(rs.getInt("sex"));
 
         bean.setR_money(rs.getInt("r_money"));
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
 
   public static Religion_Bean getReligionInfo(int rid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Religion_Bean bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id,name,credit,descr,state,level,kang1,kang2,money,mem_count,user_id,set_kang1,set_kang2,forum_id,hyd,min_lvl from xiyou_religion  where id=? and state>0");
       pstmt.setInt(1, rid);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         bean = new Religion_Bean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setCredit(rs.getInt("credit"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("descr")));
         bean.setState(rs.getInt("state"));
         bean.setLevel(rs.getInt("level"));
         bean.setKang1(rs.getInt("kang1"));
         bean.setKang2(rs.getInt("kang2"));
         bean.setSet_kang1(rs.getInt("set_kang1"));
         bean.setSet_kang2(rs.getInt("set_kang2"));
 
         bean.setMin_lvl(rs.getInt("min_lvl"));
 
         bean.setForum_id(rs.getInt("forum_id"));
 
         bean.setMoney(rs.getInt("money"));
         bean.setMem_count(rs.getInt("mem_count"));
 
         bean.setR_hyd(rs.getInt("hyd"));
 
         bean.setUser_id(rs.getInt("user_id"));
 
         ReligionLogic.setMaster_Info_to_Bean(bean);
       }
     }
     catch (Exception e)
     {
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
 
   public static int updateJiaoYi(int rid, String jy)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_religion set descr=? where id=?");
 
       pstmt.setString(1, Tools.getString_gbk_to_iso(jy));
       pstmt.setInt(2, rid);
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
 
   public static ArrayList<UserRole> getZhunMem(int rid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select A.user_id,B.name,B.sex from xiyou_religion_member as A,xiyou_user_role as B where A.user_id=B.id and A.status=0 and A.r_id=?");
       pstmt.setInt(1, rid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserRole bean = new UserRole();
         bean.setId(rs.getInt("user_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setSex(rs.getInt("sex"));
 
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
 
   public static ArrayList<UserRole> getZhunMem_new(int rid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select A.user_id,A.type,B.name,B.sex from xiyou_religion_sq as A,xiyou_user_role as B where A.user_id=B.id  and A.r_id=?");
       pstmt.setInt(1, rid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserRole bean = new UserRole();
         bean.setId(rs.getInt("user_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setSex(rs.getInt("sex"));
         bean.setSq_type(rs.getInt("type"));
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
 
   public static ArrayList<MyReligion_Bean> getMemListDistinctionDAO(int rid, int lvl)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select A.user_id,B.name,B.sex,B.hyd,A.district,A.present,A.status,A.r_id,B.lvl,C.name as r_name  from xiyou_religion_member as A,xiyou_user_role as B,xiyou_religion as C where A.user_id=B.id and A.status>0 and A.r_id=? and A.r_id=C.id and B.lvl between ? and ?+9 order by status=2 desc,status=3 desc,status=4 desc ,status=5 desc, status=6 desc,present desc");
       ps.setInt(1, rid);
       ps.setInt(2, lvl);
       ps.setInt(3, lvl);
       rs = ps.executeQuery();
       while (rs.next()) {
         MyReligion_Bean bean = new MyReligion_Bean();
         bean.setId(rs.getInt("r_id"));
         bean.setUser_id(rs.getInt("user_id"));
         bean.setUser_name(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setSex(rs.getInt("sex"));
         bean.setStatus(rs.getInt("status"));
         bean.setPresent(rs.getInt("present"));
         bean.setDistrict(rs.getInt("district"));
         bean.setUser_level(rs.getInt("lvl"));
         bean.setHyd(rs.getInt("hyd"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("r_name")));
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
 
   public static ArrayList<MyReligion_Bean> getMemList(int rid, int dist)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (dist > 0) {
         pstmt = con.prepareStatement("select A.user_id,B.name,B.sex,B.hyd,A.status,A.district,A.present,A.status,A.r_id,B.lvl,C.name as r_name  from xiyou_religion_member as A,xiyou_user_role as B,xiyou_religion as C where A.user_id=B.id and (A.status=1 or A.status=5) and A.r_id=? and A.district=? and A.r_id=C.id order by status=2 desc,status=3 desc,status=4 desc  ,status=5 desc, status=6 desc,present desc");
         pstmt.setInt(1, rid);
         pstmt.setInt(2, dist);
       } else {
         pstmt = con.prepareStatement("select A.user_id,B.name,B.sex,B.hyd,A.district,A.present,A.status,A.r_id,B.lvl,C.name as r_name  from xiyou_religion_member as A,xiyou_user_role as B,xiyou_religion as C where A.user_id=B.id and A.status>0 and A.r_id=? and A.r_id=C.id order by status=2 desc,status=3 desc,status=4 desc ,status=5 desc, status=6 desc,present desc");
         pstmt.setInt(1, rid);
       }
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         MyReligion_Bean bean = new MyReligion_Bean();
         bean.setId(rs.getInt("r_id"));
         bean.setUser_id(rs.getInt("user_id"));
         bean.setUser_name(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setSex(rs.getInt("sex"));
         bean.setStatus(rs.getInt("status"));
         bean.setPresent(rs.getInt("present"));
         bean.setDistrict(rs.getInt("district"));
         bean.setUser_level(rs.getInt("lvl"));
         bean.setHyd(rs.getInt("hyd"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("r_name")));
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
     if (list.size() == 0) {
       return null;
     }
     return list;
   }
 
   public static ArrayList<MyReligion_Bean> getGZMemList(int rid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_religion_member where r_id = ? and status > 1 and status < 6");
       pstmt.setInt(1, rid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MyReligion_Bean bean = new MyReligion_Bean();
         bean.setId(rs.getInt("r_id"));
         bean.setUser_id(rs.getInt("user_id"));
         bean.setStatus(rs.getInt("status"));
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
 
   public static int getMemByStatus(int r_id, int status, int dist)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (status == 5)
       {
         pstmt = con.prepareStatement("select user_id from xiyou_religion_member where r_id=? and status=? and district=? ");
         pstmt.setInt(1, r_id);
         pstmt.setInt(2, status);
         pstmt.setInt(3, dist);
       } else {
         pstmt = con.prepareStatement("select user_id from xiyou_religion_member where r_id=? and status=? ");
         pstmt.setInt(1, r_id);
         pstmt.setInt(2, status);
       }
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return rs.getInt("user_id");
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
     catch (Exception localException12) {
     }
     return 0;
   }
 
   public static int set_tmp_kang(int r_id, int type, int kang)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 1)
       {
         pstmt = con.prepareStatement("update xiyou_religion set set_kang1=? where id=? ");
         pstmt.setInt(1, kang);
         pstmt.setInt(2, r_id);
       }
       else {
         pstmt = con.prepareStatement("update xiyou_religion set set_kang2=? where id=? ");
         pstmt.setInt(1, kang);
         pstmt.setInt(2, r_id);
       }
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return 0;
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
     return 0;
   }
 
   public static int set_kang(int r_id, int type, int kang)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 1)
       {
         pstmt = con.prepareStatement("update xiyou_religion set kang1=? where id=? ");
         pstmt.setInt(1, kang);
         pstmt.setInt(2, r_id);
       }
       else {
         pstmt = con.prepareStatement("update xiyou_religion set kang2=? where id=? ");
         pstmt.setInt(1, kang);
         pstmt.setInt(2, r_id);
       }
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return 0;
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
     return 0;
   }
 
   public static int set_mem_kang(int user_id, int type, int kang)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 1)
       {
         pstmt = con.prepareStatement("update xiyou_religion_member set kang1=? where user_id=? ");
         pstmt.setInt(1, kang);
         pstmt.setInt(2, user_id);
       }
       else {
         pstmt = con.prepareStatement("update xiyou_religion_member set kang2=? where user_id=? ");
         pstmt.setInt(1, kang);
         pstmt.setInt(2, user_id);
       }
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return 0;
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
     return 0;
   }
 
   public static void save_Log(int r_id, int type, String descr)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_religion_log (r_id,type,descr,creation_date)values(?,?,?,now())");
       pstmt.setInt(1, r_id);
       pstmt.setInt(2, type);
       pstmt.setString(3, Tools.getString_gbk_to_iso(descr));
 
       pstmt.executeUpdate();
 
       ReligionLogic.clearReligionLogBufByID(r_id);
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
 
   public static ArrayList<String> get_Logs(int r_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select type,descr,creation_date from xiyou_religion_log where r_id=? order by id desc limit 0,500");
 
       pstmt.setInt(1, r_id);
       rs = pstmt.executeQuery();
 
       SimpleDateFormat df = new SimpleDateFormat("MM月dd日:");
       while (rs.next()) {
         String str = "";
         Date time = rs.getTimestamp("creation_date");
         str = df.format(time);
 
         str = str + Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr"));
 
         list.add(str);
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
 
   public static boolean do_Week()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_religion set kang1=set_kang1 ,kang2=set_kang2 where  kang1<>set_kang1 or kang2<>set_kang2");
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("update xiyou_religion set credit=credit*0.99 where credit>300 and state>1");
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("update xiyou_religion set money=money*0.99 where money>0 and state>1");
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("update xiyou_religion_member set present=present*0.99 where present>0 and state>0");
       pstmt.executeUpdate();
       pstmt.close();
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
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static void check_Rel_money_del()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id,money from xiyou_religion where state>1");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int id = rs.getInt("id");
         int money = rs.getInt("money");
 
         if (money > 0)
         {
           ArrayList list = getGZMemList(id);
           if (list != null) {
             for (int i = 0; i < list.size(); i++) {
               MyReligion_Bean mrb = (MyReligion_Bean)list.get(i);
               if (mrb.getStatus() == 2)
               {
                 updateREL_Mem_R_Money(mrb.getId(), 
                   mrb.getUser_id(), 50000);
               }
               else if ((mrb.getStatus() == 3) || (mrb.getStatus() == 4))
               {
                 updateREL_Mem_R_Money(mrb.getId(), 
                   mrb.getUser_id(), 20000);
               }
               else if (mrb.getStatus() == 5)
               {
                 updateREL_Mem_R_Money(mrb.getId(), 
                   mrb.getUser_id(), 10000);
               }
             }
           }
           else
             System.out.println("list is null of religion " + id);
         }
         else
         {
           del_Rel(rs.getInt("id"));
         }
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
 
   public static int updateREL_Mem_R_Money(int rid, int user_id, int money)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_religion_member set r_money=?,act_time = now() where r_id=? and user_id=?");
       pstmt.setInt(1, money);
       pstmt.setInt(2, rid);
       pstmt.setInt(3, user_id);
       pstmt.executeUpdate();
       return money;
     } catch (Exception e) {
       e.printStackTrace();
     } finally {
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
 
   public static void updateREL_Money_KouChu(int rid, int fl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_religion set money=money-? where id=?");
       pstmt.setInt(1, fl);
       pstmt.setInt(2, rid);
       pstmt.executeUpdate();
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
 
   public static void check24h_new_rel()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id,user_id from xiyou_religion where state=1 and TIMESTAMPADD(DAY,1,creation_date)<now()");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         int id = rs.getInt("id");
         int user_id = rs.getInt("user_id");
 
         del_new_rel(id);
         if (create_REL_USE_Stoken(user_id))
           Goods_Logic.userAddGoods(user_id, 400, 1, 111);
         else {
           TempLogic.userAddMoney(user_id, 500000, 
             20, 0, 0);
         }
 
         ChatLogic.addPrivateChat(1000, "系统", user_id, "", 
           Util.filterString("您的教派24小时内加入人数不足10人，创建失败，银两自动退回"));
 
         ReligionLogic.clearReligionBufByID(id);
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
 
   private static boolean create_REL_USE_Stoken(int userId) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList beanList = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from xiyou_log_goods where user_id=? and to_days(now())-to_days(creation_date)=1 and goods_id =400 and count=-1");
       pstmt.setInt(1, userId);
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
 
   public static void del_new_rel(int r_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("delete from xiyou_religion_member where r_id=? ");
       pstmt.setInt(1, r_id);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("delete from xiyou_religion_coin_log where r_id=? ");
       pstmt.setInt(1, r_id);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("delete from xiyou_religion_log where r_id=? ");
       pstmt.setInt(1, r_id);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("delete from xiyou_religion where id=? ");
       pstmt.setInt(1, r_id);
       pstmt.executeUpdate();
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
 
   public static void del_Rel(int r_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.user_id,B.name,B.sex,B.hyd,A.district,A.present,A.status,A.r_id,B.lvl,C.name as r_name  from xiyou_religion_member as A,xiyou_user_role as B,xiyou_religion as C where A.user_id=B.id and A.status>0 and A.r_id=? and A.r_id=C.id order by status=2 desc,status=3 desc,status=4 desc ,status=5 desc, status=6 desc,present desc");
       pstmt.setInt(1, r_id);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         ReligionLogic.clearReligionBufByUser(rs.getInt("user_id"));
       }
 
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement("delete from xiyou_religion_member where r_id=? ");
       pstmt.setInt(1, r_id);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("update  xiyou_religion set state=0 where id=? ");
       pstmt.setInt(1, r_id);
       pstmt.executeUpdate();
 
       ReligionLogic.clearReligionBufByID(r_id);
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
 
   public static String getDisName(int dist)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select name from xiyou_site_district where id=? ");
       pstmt.setInt(1, dist);
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         return Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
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
 
   public static int updateMemDist(int user_id, int dist, int status)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_religion_member set district=?,status=? where user_id=? ");
 
       pstmt.setInt(1, dist);
       pstmt.setInt(2, status);
       pstmt.setInt(3, user_id);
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
 
   public static int getJY_Count(int r_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(1) as c from xiyou_religion_member where r_id=? and status=6");
       pstmt.setInt(1, r_id);
 
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return rs.getInt("c");
       }
     } catch (Exception e) {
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
 
   public static boolean update_credit(int r_id, int credit)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update  xiyou_religion set credit=credit+? where id=? ");
       pstmt.setInt(1, credit);
       pstmt.setInt(2, r_id);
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
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean update_forumId(int r_id, int forum_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update  xiyou_religion set forum_id=? where id=? ");
       pstmt.setInt(1, forum_id);
       pstmt.setInt(2, r_id);
       pstmt.executeUpdate();
 
       ReligionLogic.clearReligionBufByID(r_id);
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
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static ArrayList<MyReligion_Bean> getFight_Mem_List(int fight_id, int turn_id, int rid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select playerid as c from sect_fight_player where fightid=? and turnid=? and sectid=?");
 
       pstmt.setInt(1, fight_id);
       pstmt.setInt(2, turn_id);
       pstmt.setInt(3, rid);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         MyReligion_Bean bean = new MyReligion_Bean();
         bean.setId(rid);
         bean.setUser_id(rs.getInt("c"));
         list.add(bean);
       }
     } catch (Exception e) {
       e.printStackTrace();
       ArrayList localArrayList1 = list; return localArrayList1;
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
 
   public static void check_offline_master()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT A.user_id,A.r_id,B.name FROM xiyou_religion_member as A , xiyou_user_role as B where A.status=2 and A.user_id=B.id and (TO_DAYS(now())-TO_DAYS(B.last_logon))>8 ");
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         int user_id = rs.getInt("user_id");
         int r_id = rs.getInt("r_id");
         String user_name = Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name"));
 
         Religion_Bean rb = ReligionLogic.getReligionInfo(r_id);
 
         if (rb != null) {
           rm_zw(user_id, r_id, 1);
           TitleLogic.deleteUserTitle(user_id, 1000);
           TitleLogic.increateUserTitleForReligionNormal(user_id, rb
             .getName());
 
           ChatLogic.addPrivateChat(1000, "系统", user_id, "", 
             Util.filterString("因您1周未上线," + rb.getName() + 
             "处于失控状态,因此由其他成员接管教派,您成为普通教众."));
 
           save_Log(r_id, 1, rb.getLeadTit() + user_name + 
             "因失职退位让贤");
 
           int new_master = auto_set_new_Master(r_id, 
             user_id);
 
           ChatLogic.addPrivateChat(1000, "系统", new_master, "", 
             Util.filterString("因教主" + user_name + "1周未上线," + 
             rb.getName() + 
             "处于失控状态,现您临危继任教主,期待您可力挽狂澜."));
         }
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
 
   public static ArrayList<Religion_Bean> getSearchReligion(String nr, int page)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList beanList = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select a.id,a.user_id,a.name from xiyou_religion as a where a.state > 0 and a.name like ? order by a.hyd limit 0,? ");
       pstmt.setString(1, "%" + Tools.getString_gbk_to_iso(nr) + "%");
       pstmt.setInt(2, page * 10);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         Religion_Bean bean = new Religion_Bean();
         bean = new Religion_Bean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setUser_id(rs.getInt("user_id"));
 
         beanList.add(bean);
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
     return beanList;
   }
 
   public static boolean checkUserSQ(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList beanList = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from xiyou_religion_sq where user_id=?");
       pstmt.setInt(1, roleid);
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
 
   public static int getTokenCounts()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select count(*) from xiyou_present_logs where type=9");
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt("count(*)");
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
     return count;
   }
 
   public static int insertReligionInviteMinssion(ReligionInviteMinssion bean)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int r = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into religion_invite_mission() values(?,?,?,?,?,?,?,?,now())");
       pstmt.setInt(1, bean.getReligion_id());
       pstmt.setInt(2, bean.getLeader_id());
       pstmt.setInt(3, bean.getMin_lvl());
       pstmt.setInt(4, bean.getMoney());
       pstmt.setInt(5, bean.getTotal_num());
       pstmt.setInt(6, bean.getPay_type());
       pstmt.setInt(7, 0);
       pstmt.setInt(8, bean.getState());
       r = pstmt.executeUpdate();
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
       catch (Exception localException4) {
       }
     }
     return r;
   }
 
   public static int delReligionInviteMinssion(int religion_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int r = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update religion_invite_mission set state= 2 where religion_id=?");
       pstmt.setInt(1, religion_id);
       r = pstmt.executeUpdate();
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
       } catch (Exception localException4) {
       }
     }
     return r;
   }
 
   public static void insertInviteLog(int roleid, int invite_id, int money, int r_id, String r_name, String invite_name) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int r = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into religion_invite_log(religion_id,religion_name,role_id,invite_id,invite_name,state,money,creation_date) values(?,?,?,?,?,?,?,now())");
       pstmt.setInt(1, r_id);
       pstmt.setString(2, Tools.getString_gbk_to_iso(r_name));
       pstmt.setInt(3, roleid);
       pstmt.setInt(4, invite_id);
       pstmt.setString(5, Tools.getString_gbk_to_iso(invite_name));
       pstmt.setInt(6, 1);
       pstmt.setInt(7, money);
       r = pstmt.executeUpdate();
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
       catch (Exception localException4) {
       }
     }
   }
 
   public static ArrayList<ReligionInviteLog> getInviteLogByRoleid(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from religion_invite_log where role_id=? and state =1 ");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         ReligionInviteLog bean = new ReligionInviteLog();
         bean.setReligion_id(rs.getInt("religion_id"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setInvite_id(rs.getInt("invite_id"));
         bean.setState(rs.getInt("state"));
         bean.setMoney(rs.getInt("money"));
         bean.setCreation_date(rs.getTimestamp("creation_date").toString());
         bean.setReligion_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("religion_name")));
         bean.setInvite_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("invite_name")));
         bean.setId(rs.getInt("id"));
         list.add(bean);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       }
       catch (Exception localException1) {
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
       }
       catch (Exception localException4) {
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
 
   public static int do_invite_mem_new(int user_id, int r_id, int managerID, int invite_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       Religion_Bean bean = ReligionLogic.getReligionInfo(r_id);
 
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_religion_member (user_id,r_id,status,district,kang1,kang2,creation_date)values(?,?,?,?,?,?,now()) ");
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, r_id);
       pstmt.setInt(3, 1);
       pstmt.setInt(4, 1);
       pstmt.setInt(5, bean.getKang1());
       pstmt.setInt(6, bean.getKang2());
 
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("delete from xiyou_religion_sq where user_id=? ");
       pstmt.setInt(1, user_id);
 
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("delete from religion_invite_log where role_id =?");
       pstmt.setInt(1, user_id);
 
       pstmt.executeUpdate();
       pstmt.close();
 
       update_REL_MEM_COUNT(r_id);
       update_REL_HYD(r_id);
 
       String manager_name = "";
       MyReligion_Bean mur = ReligionLogic.getUserReligion(managerID);
       if (mur != null) {
         manager_name = mur.getUser_name();
       }
 
       ChatLogic.addPrivateChat(1000, "系统", user_id, "", "受" + RoleLogic.getRoleName(invite_id) + "邀请,您已经加入" + bean.getName() + ",您可以点击'功能'项中'教派'查看您的教派信息");
 
       mur = ReligionLogic.getUserReligion(bean.getUser_id());
       if (mur != null) {
         manager_name = mur.getUser_name();
       }
 
       TitleLogic.increateUserTitleForReligionNormal(user_id, bean
         .getName());
 
       if (bean.getState() == 1)
       {
         if (bean.getMem_count() >= 10)
         {
           create_REL_CG(r_id);
           save_Log(r_id, 1, "教派正式成立");
 
           TitleLogic.increateUserHistory(mur.getUser_id(), 1, 
             manager_name + "成立了教派:" + mur.getName());
 
           TitleLogic.increateUserTitleForReligion(mur.getUser_id(), 
             mur.getName() + bean.getLeadTit());
 
           ChatLogic.sendWordChat(bean.getName() + "教派正式成立");
 
           push_all_mem_create_scu(r_id);
         }
       }
 
     }
     catch (Exception e)
     {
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
 
   public static void deleteInviteInfo(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from religion_invite_log where id=?");
       pstmt.setInt(1, id);
       pstmt.executeUpdate();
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
       } catch (Exception localException4) {
       }
     }
   }
 
   public static void updateInviteState(int id, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int r = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update religion_invite_log set state =? where id=?");
       pstmt.setInt(1, state);
       pstmt.setInt(2, id);
       r = pstmt.executeUpdate();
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
       catch (Exception localException4) {
       }
     }
   }
 
   public static void updateSqType(int id, int r_id, int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int r = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_religion_sq set type=? where r_id=? and user_id=?");
       pstmt.setInt(1, id);
       pstmt.setInt(2, r_id);
       pstmt.setInt(3, role_id);
       r = pstmt.executeUpdate();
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
       catch (Exception localException4) {
       }
     }
   }
 
   public static ReligionInviteLog getReligionInviteLog(int log_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ReligionInviteLog bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from religion_invite_log where id=?");
       pstmt.setInt(1, log_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new ReligionInviteLog();
         bean.setReligion_id(rs.getInt("religion_id"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setInvite_id(rs.getInt("invite_id"));
         bean.setState(rs.getInt("state"));
         bean.setMoney(rs.getInt("money"));
         bean.setCreation_date(rs.getTimestamp("creation_date").toString());
         bean.setReligion_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("religion_name")));
         bean.setInvite_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("invite_name")));
         bean.setId(rs.getInt("id"));
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       }
       catch (Exception localException1) {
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
       }
       catch (Exception localException4) {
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
 
   public static void deleteInviteLog(int r_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from religion_invite_log where religion_id=? ");
       pstmt.setInt(1, r_id);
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
 
   public static int getInviteSettingInfo(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int r = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from religion_invite_setting where role_id=?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         r = 1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       }
       catch (Exception localException1) {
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
       }
       catch (Exception localException4) {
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
 
   public static void insertReligionInviteSetting(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int r = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into religion_invite_setting(role_id,creation_date,state) values(?,now(),1)");
       pstmt.setInt(1, roleid);
       r = pstmt.executeUpdate();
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
 
   public static void updateReligionInviteSetting(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int r = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update religion_invite_setting set creation_date=now() ,state =1 where role_id=?");
       pstmt.setInt(1, roleid);
       r = pstmt.executeUpdate();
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
       } catch (Exception localException4) {
       }
     }
   }
 
   public static int getSetting(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int r = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from religion_invite_setting where role_id=? and HOUR(timediff( now(),creation_date))<=72 and state=1");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         r = 1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       }
       catch (Exception localException1) {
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
       }
       catch (Exception localException4) {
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
 
   public static void updateReligionInviteState(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int r = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update religion_invite_setting set  state =0 where role_id=?");
       pstmt.setInt(1, roleid);
       r = pstmt.executeUpdate();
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
 
   public static ReligionInviteLog getRoleLastLog(int invite_id, int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ReligionInviteLog bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from religion_invite_log where invite_id=? and role_id=? order by creation_date desc limit 1");
       pstmt.setInt(1, invite_id);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new ReligionInviteLog();
         bean.setReligion_id(rs.getInt("religion_id"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setInvite_id(rs.getInt("invite_id"));
         bean.setState(rs.getInt("state"));
         bean.setMoney(rs.getInt("money"));
         bean.setCreation_date(rs.getTimestamp("creation_date").toString());
         bean.setReligion_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("religion_name")));
         bean.setInvite_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("invite_name")));
         bean.setId(rs.getInt("id"));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       }
       catch (Exception localException1) {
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
       }
       catch (Exception localException4) {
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
 
   public static ReligionInviteMinssion getReligionInviteMinssion(int r_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ReligionInviteMinssion bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from religion_invite_mission where religion_id = ?");
       pstmt.setInt(1, r_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new ReligionInviteMinssion();
         bean.setReligion_id(rs.getInt("religion_id"));
         bean.setLeader_id(rs.getInt("leader_id"));
         bean.setMin_lvl(rs.getInt("min_lvl"));
         bean.setTotal_num(rs.getInt("total_num"));
         bean.setMoney(rs.getInt("money"));
         bean.setPay_type(rs.getInt("pay_type"));
         bean.setNum(rs.getInt("num"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getTimestamp("creation_date").toString());
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       }
       catch (Exception localException1) {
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
       }
       catch (Exception localException4) {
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
 
   public static int updateReligionInviteMinssion(ReligionInviteMinssion bean) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int r = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update religion_invite_mission set leader_id=?,min_lvl=?,money=?,total_num=?,pay_type=?,num=?,state=? ,creation_date=now() where religion_id=?");
       pstmt.setInt(1, bean.getLeader_id());
       pstmt.setInt(2, bean.getMin_lvl());
       pstmt.setInt(3, bean.getMoney());
       pstmt.setInt(4, bean.getTotal_num());
       pstmt.setInt(5, bean.getPay_type());
       pstmt.setInt(6, bean.getNum());
       pstmt.setInt(7, bean.getState());
       pstmt.setInt(8, bean.getReligion_id());
       r = pstmt.executeUpdate();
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
       catch (Exception localException4) {
       }
     }
     return r;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.ReligionDAO
 * JD-Core Version:    0.6.2
 */