 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.CortegeCimelia;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.TalentBean;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.PubLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.User;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.math.BigDecimal;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.text.DecimalFormat;
 import java.util.ArrayList;
 import java.util.Date;
 
 public class CortegeDAO
 {
   private static String UPDATE_CORTEGE_ROLEID_ALL = "update `xiyou_player_cortege` set role_id=?,pos = 0 where id = ? and state in (0,2)";
 
   private static String SELECT_PLAYER_CORTEGE_BY_ID_ONLY = "select ROUND(a.czl, 2) as czlr, a.*,b.sort,b.pic,b.descr,b.base_npc_id,b.wood,b.sex,b.upgrade_npc_id from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.id = ? and a.npc_id = b.id ";
 
   private static String SELECT_PLAYER_CORTEGE_BY_ID = "select ROUND(a.czl, 2) as czlr,a.*,b.sort,b.pic,b.descr,b.base_npc_id,b.wood,b.h_img_id,b.sex from xiyou_player_cortege as a,xiyou_npc_attribute as b  where a.id = ? and a.npc_id = b.id";
 
   private static String SELECT_PLAYER_CORTEGE_BY_ID_RID = "select ROUND(a.czl, 2) as czlr,a.*,b.sort,b.pic,b.descr,b.base_npc_id,b.h_img_id,b.wood,b.upgrade_npc_id,b.sex from xiyou_player_cortege as a,xiyou_npc_attribute as b  where a.id = ? and a.role_id = ? and a.npc_id = b.id ";
 
   private static String SELECT_PLAYER_CORTEGE = "select ROUND(a.czl, 2) as czlr,a.*,b.sort,b.pic,b.descr,b.base_npc_id,b.h_img_id,b.wood from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id = ? and a.state = 0 and a.npc_id = b.id  order by a.pos desc,a.mqd desc";
 
   private static String SELECT_PLAYER_CORTEGE_BY_NPCID = "select ROUND(a.czl, 2) as czlr,a.*,b.sort,b.pic,b.descr,b.base_npc_id,b.h_img_id,b.wood from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id = ? and (b.base_npc_id = ? or b.id=?) and a.state = 0 and a.npc_id = b.id  order by a.pos desc,a.mqd desc";
 
   private static String SELECT_PLAYER_FIGHT_CORTEGE = "select ROUND(a.czl, 2) as czlr,a.*,b.sort,b.pic,b.descr,b.base_npc_id,b.h_img_id,b.AI,b.wood,b.upgrade_npc_id from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id = ? and a.state = 0 and a.pos <>0 and a.npc_id = b.id  order by a.pos desc";
 
   private static String SELECT_PLAYER_FIGHT_CORTEGE_ID = "select count(a.id) from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id = ? and a.state = 0 and a.pos <>0 and a.npc_id = b.id  and a.hp>1 ";
 
   private static String SELECT_PLAYER_FOLLOW_CORTEGE = "select ROUND(a.czl, 2) as czlr,a.*,b.sort,b.pic,b.descr,b.base_npc_id from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id = ? and a.state = 0 and a.pos = 0 and a.npc_id = b.id ";
 
   private static String SELECT_PLAYER_FOLLOW_CORTEGE_COUNT = "select count(id) from xiyou_player_cortege where role_id = ? and state = 0";
 
   private static String SELECT_PLAYER_CORTEGE_COUNT = "select count(id) from xiyou_player_cortege where role_id = ?";
 
   private static String INSERT_YANQING_LOGS = "insert into xiyou_cortege_yanqinglogs(roleid,cid,creation_date)values(?,?,now())";
 
   private static String SELECT_YANQING_LOGS = "select cid from xiyou_cortege_yanqinglogs where roleid = ? and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())";
 
   private static String SELECT_YANQING_COUNT = "select count(*) from xiyou_cortege_yanqinglogs where roleid = ? and cid = ? and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())";
 
   private static String INCREATE_CORTEGE_MP_HP = "update xiyou_player_cortege set mp=mp+?,hp=hp+? where id = ?";
 
   private static String SELECT_PLAYER_CORTEGE2 = "select ROUND(a.czl, 2) as czlr,a.*,b.sort,b.pic,b.descr,b.base_npc_id,b.wood from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id = ? and a.state = 0 and a.npc_id = b.id  and b.sort=? order by a.id desc";
 
   private static String SELECT_PLAYER_FOLLOW_CORTEGE_BY_SORT = "select ROUND(a.czl, 2) as czlr,a.*,b.sort,b.pic,b.descr,b.base_npc_id,b.wood from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id = ? and a.state = 0 and a.npc_id = b.id  and b.sort=? and a.pos = 0 order by a.id desc";
 
   private static String UPDATE_CORTEGE1 = "update xiyou_player_cortege set hp = ? and mp = ?,mqd = ? where id = ?";
 
   private static String UPDATE_CORTEGE2 = "update xiyou_player_cortege set attpoint = ?,mp=?,hp=?,ap_p=?,sp_p=?,hp_p=?,mp_p=?,lvl=?,exp=?,mqd = ? where id = ?";
 
   private static String UPDATE_CORTEGE3 = "update xiyou_player_cortege set mp=?,hp=?,exp=?,mqd = ? where id = ?";
 
   private static String INSERT_CORTEGE = "insert into xiyou_player_cortege(role_id,npc_id,roletype,name,lvl,exp,zcd,mqd,attpoint,hp_ini,mp_ini,ap_ini,sp_ini,hp_p,mp_p,ap_p,sp_p,hp,mp,czl,czl_ini,state,creation_date)values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now())";
 
   private static String UPDATE_PLAYER_CORTEGE = "update `xiyou_user_role` set cortege =? where id = ?";
 
   private static String UPDATE_CORTEGE_ATT_POINT = "update `xiyou_player_cortege` set attpoint = attpoint-?,ap_p=ap_p+?,sp_p=sp_p+?,hp_p=hp_p+?,mp_p=mp_p+? where id = ?";
 
   private static String DELETE_CORTEGE = "delete from xiyou_player_cortege where id = ? and role_id = ?";
 
   private static String UPDATE_CORTEGE_INI = "update xiyou_player_cortege set hp_ini=?,mp_ini=?,ap_ini=?,sp_ini=?,czl=?,hp=?,mp=? where id = ?";
 
   private static String UPDATE_CORTEGE_ZCD = "update xiyou_player_cortege set zcd=? where id = ?";
 
   private static String UPDATE_CORTEGE_MQD = "update xiyou_player_cortege set mqd=? where id = ?";
 
   private static String UPDATE_CORTEGE_LVL = "update xiyou_player_cortege set lvl=? where id = ?";
 
   private static String UPDATE_CORTEGE_DEFAUT_ATTACK_TYPE = "update xiyou_player_cortege set default_attack_type = ? where id = ?";
 
   private static String SELECT_BEST_INFO = " SELECT ROUND(max(A.czl),2) as czl,max(A.hp_ini) as hp,max(A.mp_ini) as mp,max(A.ap_ini) as ap,max(A.sp_ini) as sp,B.sort,A.lvl FROM  `xiyou_player_cortege` as A , xiyou_npc_attribute  as B where A.npc_id=B.id and B.base_npc_id =?";
 
   private static String SELECT_ZHEN_CORTEGE_INFO = " SELECT A.id,A.role_id,A.name from `xiyou_player_cortege`  as A ,`xiyou_npc_best` as B where A.id=B.best_id and B.id =?";
 
   private static String SELECT_ZHEN_CORTEGE_ID = " SELECT best_id from `xiyou_npc_best` where id =?";
 
   private static String SELECT_TALENT = " select b.*,c.* from xiyou_talent as b,xiyou_npc_talent as c where  c.talent_id = b.id and c.npc_id=?";
 
   private static String SELECT_ALL_BASE_NPC_ID = "SELECT id FROM `xiyou_npc_attribute` where type_id=0 or id in(1839,1841,1843,1845,1847,1849,1867,1869,1871,1873,1875,1877)";
 
   private static String SELECT_ALL_NPC_TYPE1_ID = "SELECT id FROM `xiyou_npc_attribute` where type_id=1";
 
   private static String SELECT_BESTCORTEGE_BY_NPC_ID = "SELECT A.*,B.wood FROM `xiyou_player_cortege` as A, xiyou_npc_attribute as B where  A.npc_id=B.id and   (B.base_npc_id=? or B.id=?)  and A.role_id>1005   order by ROUND(A.czl,2) desc,A.hp_ini desc, A.mp_ini desc,A.ap_ini desc ,A.sp_ini desc ,(A.lvl+ (A.roletype > 10)*100)  desc ,A.mqd desc limit 0,1";
 
   private static String UPDATE_ZHEN_CORTEGE = "update xiyou_npc_best set best_id=? where id = ?";
 
   private static String INSERT_ZHEN_CORTEGE = "insert into xiyou_npc_best (id,best_id)values(?,?)";
 
   private static String UPDATE_DAY_ZCD = "update `xiyou_player_cortege` as a,xiyou_npc_attribute as b set a.zcd=a.zcd-5 where state=0 and zcd>0 and b.sort<>5 and b.id=a.npc_id";
 
   private static String UPDATE_DAY_ZCD_Z = "update `xiyou_player_cortege` set zcd=0 where zcd<0";
 
   private static String UPDATE_CORTEGE_ROLEID = "update `xiyou_player_cortege` set role_id=?,pos = 0 where id = ? and state=0";
 
   private static String UPDATE_CORTEGE_ROLEID_BY_NPCBASEID = "update xiyou_player_cortege as a,xiyou_npc_attribute  as b set a.role_id=?,a.pos = 0,a.mqd=0 where a.role_id = ? and a.state =0 and a.npc_id = b.id and b.base_npc_id = ?";
 
   private static String SELECT_CORTEGE_BY_BASE_ID = "select a.id,a.npc_id,b.name from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id = ? and a.state =0 and a.npc_id = b.id and b.base_npc_id = ?";
 
   private static String SELECT_CORTEGE_BY_BASE_ID_2 = "select a.id,a.npc_id,b.name,a.lvl from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id = ? and a.state =0 and a.npc_id = b.id and b.base_npc_id = ?";
 
   private static String SELECT_CORTEGE_BOOK_LIST = "select A.id,A.name,B.num,A.descr from xiyou_goods as A,xiyou_user_goods as B where A.id=B.goodsid and B.user_id=? and A.state=1 ";
 
   private static String INSERT_CORTEGE_BOOK = "insert into xiyou_cortege_cimelia values(?,?,?,?,?,?,?)";
 
   private static String DELETE_CORTEGE_BOOK = "delete from xiyou_cortege_cimelia where loc_id=? and cortege_id=?";
 
   private static String SELECT_CORTEGE_BOOK = "select * from xiyou_cortege_cimelia where cortege_id=? ";
 
   private static String UPDATE_CORTEGE_BOOK_COMBINATION = "update xiyou_cortege_cimelia set limit_chapter=? where loc_id=? and cortege_id=?";
 
   private static String UPDATE_CORTEGE_BOOK_LEARN = "update xiyou_cortege_cimelia set current_chapter=? ,current_value=?,limit_value=? where loc_id=? and cortege_id=?";
 
   private static String SELECT_USER_ISEXIST_BOOK = "select * from xiyou_user_goods where user_id=? and goodsid=?";
   public static final String UPDATE_CORTEGE_ATT = "update xiyou_player_cortege set hp_p=hp_p-?,mp_p=mp_p-?,ap_p=ap_p-?,sp_p=sp_p-?,attpoint=attpoint+? where id=?";
   private static String INSERT_CORTEGE_ZS_LOG = "insert into xiyou_log_fj_zs(from_user,to_user,c_id,creation_date,type)values(?,?,?,now(),?)";
 
   private static String SELECT_C1166_2DAY = "select id,role_id,npc_id from xiyou_player_cortege where npc_id in(1166,2071) and TO_DAYS(now())-TO_DAYS(creation_date)>=2 ";
 
   private static String SELECT_ROLE_SHANHAIJING_NPC_INFO = "select a.id,a.descr,a.h_img_id,a.base_npc_id,a.sort,a.name,a.czl_ini_max,a.czl_ini_min,a.hp_ini_min,a.hp_ini_max,a.mp_ini_min,a.mp_ini_max,a.sp_ini_max,a.sp_ini_min,a.ap_ini_min,a.ap_ini_max,b.npc_id,b.lvl from xiyou_npc_attribute as a,xiyou_npc_list as b,xiyou_npc_role_list as c where a.id=b.npc_id and c.npc_id=a.id and a.sort=? and c.role_id=? ";
 
   private static String SELECT_SHANHAIJING_NPC_INFO = "select a.id,a.descr,a.h_img_id,a.base_npc_id,a.sort,a.name,a.czl_ini_max,a.czl_ini_min,b.npc_id,b.lvl from xiyou_npc_attribute as a,xiyou_npc_list as b where a.id=b.npc_id and a.sort=? and a.open_lvl <= ? ";
   public static final String INSERT_UPGRADE_LOGS = "insert into cortege_upgrade_logs(cortegeid,curgrade,curexp,upgrade,upexp,uptype,creation_date)values(?,?,?,?,?,?,now())";
   private static String UPDATE_CORTEGE_XIDIAN = "update xiyou_player_cortege set hp_p=?,mp_p=?,ap_p=?,sp_p=?,attpoint=? where id = ?";
 
   private static String UPDATE_CORTEGE_POS = "update xiyou_player_cortege set pos = ? where id = ? and role_id = ? and state = 0";
   public static final String MODIFY_CORTEGE_POINT = "update xiyou_player_cortege set attpoint = attpoint + ? ,hp_p = hp_p + ?,mp_p = mp_p + ?,ap_p = ap_p + ?,sp_p = sp_p + ? where id = ?";
   private static final String SELECT_ZHEN_CORTEGES_ID = "SELECT * from `xiyou_npc_best`";
 
   public static boolean insertUpgradeLogs(int cortegeid, int curgrade, int curexp, int upgrade, int upexp, int uptype)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into cortege_upgrade_logs(cortegeid,curgrade,curexp,upgrade,upexp,uptype,creation_date)values(?,?,?,?,?,?,now())");
       pstmt.setInt(1, cortegeid);
       pstmt.setInt(2, curgrade);
       pstmt.setInt(3, curexp);
       pstmt.setInt(4, upgrade);
       pstmt.setInt(5, upexp);
       pstmt.setInt(6, uptype);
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
   public static int getCortegeBooksCount(int cortege_id) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select count(1) from xiyou_cortege_cimelia where cortege_id=?");
       ps.setInt(1, cortege_id);
       rs = ps.executeQuery();
       if (rs.next())
         return rs.getInt(1);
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
         ps.close();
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
       ps.close();
     } catch (Exception localException11) {
     }
     try {
       con.close();
     }
     catch (Exception localException12) {
     }
     return 0;
   }
   public static void check_1166_2DAY() {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(SELECT_C1166_2DAY);
       rs = ps.executeQuery();
       while (rs.next())
       {
         int c_id = rs.getInt("id");
         int role_id = rs.getInt("role_id");
         int i = rs.getInt("npc_id");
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
       }
       catch (Exception localException6)
       {
       }
     }
   }
 
   public static void redistributionDAO(int id, int hp_p, int mp_p, int ap_p, int sp_p, int att)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_player_cortege set hp_p=hp_p-?,mp_p=mp_p-?,ap_p=ap_p-?,sp_p=sp_p-?,attpoint=attpoint+? where id=?");
       ps.setInt(1, hp_p);
       ps.setInt(2, mp_p);
       ps.setInt(3, ap_p);
       ps.setInt(4, sp_p);
       ps.setInt(5, att);
       ps.setInt(6, id);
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
 
   public static boolean CortegerLearnBookDAO(int current_chapter, int current_value, int limit_value, int loc_id, int cortege_id)
   {
     boolean br = false;
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(UPDATE_CORTEGE_BOOK_LEARN);
       ps.setInt(1, current_chapter);
       ps.setInt(2, current_value);
       ps.setInt(3, limit_value);
       ps.setInt(4, loc_id);
       ps.setInt(5, cortege_id);
       ps.executeUpdate();
       br = true;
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
     return br;
   }
 
   public static boolean updateCortegeRoleIDALL(int roleid, int cortegeid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CORTEGE_ROLEID_ALL);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, cortegeid);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return false;
     }
     finally
     {
       try
       {
         pstmt.close();
       }
       catch (Exception localException3)
       {
       }
       try
       {
         con.close();
       }
       catch (Exception localException4)
       {
       }
     }
     return true;
   }
 
   public static boolean isexist(int user_id, int letter_id)
   {
     boolean flag = false;
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(SELECT_USER_ISEXIST_BOOK);
       ps.setInt(1, user_id);
       ps.setInt(2, letter_id);
       rs = ps.executeQuery();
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
 
   public static boolean CortegeCombinBookDAO(int limit_chapter, int loc_id, int cortege_id, int limit_value)
   {
     boolean flag = false;
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (limit_value != 0)
       {
         ps = con
           .prepareStatement("update xiyou_cortege_cimelia set limit_chapter=?,current_value=?,limit_value=? where loc_id=? and cortege_id=?");
         ps.setInt(1, limit_chapter);
         ps.setInt(2, 0);
         ps.setInt(3, limit_value);
         ps.setInt(4, loc_id);
         ps.setInt(5, cortege_id);
       } else {
         ps = con
           .prepareStatement("update xiyou_cortege_cimelia set limit_chapter=? where loc_id=? and cortege_id=?");
         ps.setInt(1, limit_chapter);
         ps.setInt(2, loc_id);
         ps.setInt(3, cortege_id);
       }
 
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
 
   public static ArrayList<CortegeCimelia> getCortegeBooksDAO(int cortege_id, int loc_id)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (loc_id == 0) {
         ps = con.prepareStatement(SELECT_CORTEGE_BOOK);
         ps.setInt(1, cortege_id);
       } else {
         ps = con.prepareStatement(SELECT_CORTEGE_BOOK + "and loc_id=?");
         ps.setInt(1, cortege_id);
         ps.setInt(2, loc_id);
       }
       rs = ps.executeQuery();
       while (rs.next()) {
         CortegeCimelia bean = new CortegeCimelia();
         bean.setLoc_id(rs.getInt("loc_id"));
         bean.setCortege_id(rs.getInt("cortege_id"));
         bean.setBook_id(rs.getInt("book_id"));
         bean.setCurrent_chapter(rs.getInt("current_chapter"));
         bean.setLimit_chapter(rs.getInt("limit_chapter"));
         bean.setCurrent_value(rs.getInt("current_value"));
         bean.setLimit_value(rs.getInt("limit_value"));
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
 
   public static boolean RemoveBookDAO(int loc_id, int cortege_id)
   {
     boolean br = false;
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(DELETE_CORTEGE_BOOK);
       ps.setInt(1, loc_id);
       ps.setInt(2, cortege_id);
       ps.executeUpdate();
       br = true;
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
     return br;
   }
 
   public static boolean EquipBookDAO(int loc_id, int cortege_id, int book_id, int limit_chapter)
   {
     boolean flag = false;
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(INSERT_CORTEGE_BOOK);
       ps.setInt(1, loc_id);
       ps.setInt(2, cortege_id);
       ps.setInt(3, book_id);
       ps.setInt(4, 0);
       ps.setInt(5, limit_chapter);
       ps.setInt(6, 0);
       ps.setInt(7, 20);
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
 
   public static boolean insertSHJprize(int roleid, int type) {
     boolean flag = false;
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_npc_role values(?,?,?,?)");
       ps.setInt(1, roleid);
       if (type == 1) {
         ps.setInt(2, 1);
         ps.setInt(3, 0);
         ps.setInt(4, 0);
       } else if (type == 2) {
         ps.setInt(2, 0);
         ps.setInt(3, 1);
         ps.setInt(4, 0);
       } else if (type == 3) {
         ps.setInt(2, 0);
         ps.setInt(3, 0);
         ps.setInt(4, 1);
       }
       ps.executeUpdate();
     } catch (Exception e) {
       updateSHJprize(roleid, type);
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
 
   public static boolean updateSHJprize(int roleid, int type) {
     boolean flag = false;
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 1)
         ps = con.prepareStatement("update xiyou_npc_role set bonus1 = bonus1+1 where role_id=?");
       else if (type == 2)
         ps = con.prepareStatement("update xiyou_npc_role set bonus2 = bonus2+1 where role_id=?");
       else if (type == 3) {
         ps = con.prepareStatement("update xiyou_npc_role set bonus3 = bonus3+1 where role_id=?");
       }
       ps.setInt(1, roleid);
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
     return flag;
   }
 
   public static ArrayList<MyGoodsBean> getUserBooksList(int user_id, int minnum, int maxnum)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if ((minnum == 0) || (maxnum == 0)) {
         pstmt = con.prepareStatement(SELECT_CORTEGE_BOOK_LIST + 
           "and B.goodsid between 160 and 240");
         pstmt.setInt(1, user_id);
       } else {
         pstmt = con.prepareStatement(SELECT_CORTEGE_BOOK_LIST + 
           "and (B.goodsid between ? and ?)");
         pstmt.setInt(1, user_id);
         pstmt.setInt(2, minnum);
         pstmt.setInt(3, maxnum);
       }
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         MyGoodsBean bean = new MyGoodsBean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setNum(rs.getInt("num"));
         bean.setDescr(rs.getString("descr"));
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
 
   public static boolean updateCortegePos(int cortegeid, int roleid, int pos)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CORTEGE_POS);
       pstmt.setInt(1, pos);
       pstmt.setInt(2, cortegeid);
       pstmt.setInt(3, roleid);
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
 
   public static int getPlayerFollowCortegeNum(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_FOLLOW_CORTEGE_COUNT);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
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
 
   public static int getPlayerCortegeNum(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_CORTEGE_COUNT);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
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
 
   public static CortegeBean getCortegeByNpcBaseId(int roleid, int base_npc_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     CortegeBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CORTEGE_BY_BASE_ID);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, base_npc_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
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
 
   public static boolean updateCortegeRoleIDByNPCBaseId(int from_roleid, int to_roleid, int npcbaseID) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CORTEGE_ROLEID_BY_NPCBASEID);
       pstmt.setInt(1, to_roleid);
       pstmt.setInt(2, from_roleid);
       pstmt.setInt(3, npcbaseID);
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
 
   public static boolean updateCortegeRoleID(int roleid, int cortegeid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CORTEGE_ROLEID);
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
 
   public static boolean addCortegeZS_Log(int from_id, int to_id, int cortegeid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_CORTEGE_ZS_LOG);
 
       pstmt.setInt(1, from_id);
       pstmt.setInt(2, to_id);
       pstmt.setInt(3, cortegeid);
       pstmt.setInt(4, type);
 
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
 
   public static CortegeBean getCortegeByID2(int cotegeid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     CortegeBean bean = null;
 
     label825: 
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_CORTEGE_BY_ID);
       pstmt.setInt(1, cotegeid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setRoleid(rs.getInt("role_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setPic(rs.getString("pic"));
 
         bean.setSex(rs.getInt("sex"));
 
         bean.setMp(rs.getInt("mp"));
 
         bean.setHp(rs.getInt("hp"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_ini(rs.getInt("hp_ini"));
         bean.setAp_ini(rs.getInt("ap_ini"));
         bean.setSp_ini(rs.getInt("sp_ini"));
         bean.setMp_ini(rs.getInt("mp_ini"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setZcd(rs.getInt("zcd"));
         bean.setMqd(rs.getInt("mqd"));
         bean.setSort(rs.getInt("sort"));
         bean.setAttpoint(rs.getInt("attpoint"));
         bean.setCzl(rs.getFloat("czlr"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setNpc_base_id(rs.getInt("base_npc_id"));
 
         int baseid = 0;
         if (rs.getInt("base_npc_id") == 0)
           baseid = rs.getInt("npc_id");
         else {
           baseid = rs.getInt("base_npc_id");
         }
         int best_id = CortegeLogic.getBestCortegeID(baseid);
         CortegeBean best_bean = null;
         if ((best_id != rs.getInt("id")) && (bean.getLvl() >= User.getFJLvlLimit(bean.getRoletype())))
         {
           best_bean = CortegeLogic.getCortegeByID_Buf(best_id);
         }
 
         if (best_id != rs.getInt("id")) {
           if (bean.getLvl() < User.getFJLvlLimit(bean.getRoletype())) break label825; if (best_bean != null)
             if ((bean.getCzl() < add(best_bean.getCzl(), -0.05F)) || 
               (bean.getHp_ini() < best_bean.getHp_ini()) || (bean.getMp_ini() < best_bean.getMp_ini()) || 
               (bean.getAp_ini() < best_bean.getAp_ini()) || (bean.getSp_ini() < best_bean.getSp_ini()) || 
               (bean.getLvl() < best_bean.getLvl()) || (bean.getMqd() < best_bean.getMqd()) || (
               User.getTransformTimes(best_bean.getRoletype()) != User.getTransformTimes(bean.getRoletype()))) break label825;
         } else {
           bean.setZhen(true);
           bean.setCzl(add(rs.getFloat("czlr"), 0.05F));
           bean.setName("(真)" + Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         }
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       }
       catch (Exception localException1)
       {
       }
       try
       {
         pstmt.close();
       }
       catch (Exception localException2)
       {
       }
       try
       {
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
       catch (Exception localException4)
       {
       }
       try
       {
         pstmt.close();
       }
       catch (Exception localException5)
       {
       }
       try
       {
         con.close();
       }
       catch (Exception localException6)
       {
       }
     }
     return bean;
   }
 
   public static boolean deleteCortege(int roleid, int cortegeid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_CORTEGE);
       pstmt.setInt(1, cortegeid);
       pstmt.setInt(2, roleid);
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
 
   public static boolean addCortegeAttPoint(int cortegeid, int attpoint, int ap_p, int sp_p, int hp_p, int mp_p)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CORTEGE_ATT_POINT);
       pstmt.setInt(1, attpoint);
       pstmt.setInt(2, ap_p);
       pstmt.setInt(3, sp_p);
       pstmt.setInt(4, hp_p);
       pstmt.setInt(5, mp_p);
       pstmt.setInt(6, cortegeid);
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
 
   public static int insertCortege(int role_id, int npc_id, int roletype, String name, int lvl, int exp, int zcd, int mqd, int attpoint, int hp_ini, int mp_ini, int ap_ini, int sp_ini, int hp_p, int mp_p, int ap_p, int sp_p, int hp, int mp, float czl, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_CORTEGE);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, npc_id);
       pstmt.setInt(3, roletype);
       pstmt.setString(4, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(5, lvl);
       pstmt.setInt(6, exp);
       pstmt.setInt(7, zcd);
       pstmt.setInt(8, mqd);
       pstmt.setInt(9, attpoint);
       pstmt.setInt(10, hp_ini);
       pstmt.setInt(11, mp_ini);
       pstmt.setInt(12, ap_ini);
       pstmt.setInt(13, sp_ini);
       pstmt.setInt(14, hp_p);
       pstmt.setInt(15, mp_p);
       pstmt.setInt(16, ap_p);
       pstmt.setInt(17, sp_p);
       pstmt.setInt(18, hp);
       pstmt.setInt(19, mp);
       pstmt.setFloat(20, czl);
       pstmt.setFloat(21, czl);
       pstmt.setFloat(22, state);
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
 
   public static boolean insertCortegeYanQing(int roleid, int cortegeid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_YANQING_LOGS);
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
 
   public static int cortegeYanQingToday(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_YANQING_LOGS);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getInt(1);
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
     return 0;
   }
 
   public static int cortegeYanQingCountToday(int roleid, int cid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_YANQING_COUNT);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, cid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getInt(1);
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
     return 0;
   }
 
   public static boolean updateCortegeAtt(int cortegeid, int mp, int hp, int exp, int mqd)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CORTEGE3);
       pstmt.setInt(1, mp);
       pstmt.setInt(2, hp);
       pstmt.setInt(3, exp);
       pstmt.setInt(4, mqd);
       pstmt.setInt(5, cortegeid);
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
   public static boolean updateCortegePic(int cortegeid, int base_cortegeid, int lvl) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int piclvl = 0;
     ResultSet rs = null;
     ResultSet rs2 = null;
     ResultSet rs3 = null;
 
     int newid = 0;
     try {
       if (lvl < 20) piclvl = 1;
       if ((lvl >= 20) && (lvl < 50)) piclvl = 2;
       if (lvl >= 50) piclvl = 3;
 
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_npc_list where lvl>0 and npc_id=" + base_cortegeid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         if (rs.getInt("lvl") > piclvl) {
           newid = rs.getInt("id") - (rs.getInt("lvl") - piclvl);
         }
         if (rs.getInt("lvl") < piclvl) {
           newid = rs.getInt("id") + (piclvl - rs.getInt("lvl"));
         }if (rs.getInt("lvl") != piclvl); } else {
         return false;
       }pstmt = con.prepareStatement("select npc_id from xiyou_npc_list where id=" + newid);
       rs2 = pstmt.executeQuery();
       if (rs2.next())
       {
         pstmt = con.prepareStatement("update xiyou_player_cortege set npc_id=" + rs2.getInt("npc_id") + " where id=" + cortegeid);
         pstmt.executeUpdate();
 
         pstmt = con.prepareStatement("select name from xiyou_npc_attribute where id=" + rs2.getInt("npc_id"));
         rs3 = pstmt.executeQuery();
         if (rs3.next()) {
           pstmt = con.prepareStatement("update xiyou_player_cortege set name='" + rs3.getString("name") + "' where id=" + cortegeid);
           pstmt.executeUpdate();
         }
         return true;
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException7) {
       }
       try {
         con.close();
       }
       catch (Exception localException8)
       {
       }
     }
     try
     {
       pstmt.close();
     } catch (Exception localException9) {
     }
     try {
       con.close();
     }
     catch (Exception localException10) {
     }
     return true;
   }
 
   public static boolean updateCortegeSkill(int user_id, int cortegeid, int lvl) {
     Connection con = null;
     PreparedStatement pstmt = null;
     CortegeBean cb = getCortegeByID(cortegeid);
     UserSkill us = SkillLogic.getCortegeSkillID(cortegeid);
     String str = "";
     try
     {
       if ((lvl >= 20) && (us == null)) {
         int skillid = SkillLogic.getRandomSkillId(cb.getRoletype(), cb.getSex());
 
         SkillLogic.increateCortegeSkillNew(user_id, cortegeid, skillid);
       } else if ((lvl == 35) && (us != null)) {
         if (us.getUseCount() < 2500) {
           SkillLogic.increateCortegeSkillUseCount(cortegeid, us.getSkillid(), 1500);
         }
         str = SkillLogic.upgradeCortegeSkillForSort5(user_id, cortegeid, lvl);
       } else if ((lvl == 50) && (us != null)) {
         if (us.getUseCount() < 4500) {
           SkillLogic.increateCortegeSkillUseCount(cortegeid, us.getSkillid(), 2000);
         }
         str = SkillLogic.upgradeCortegeSkillForSort5(user_id, cortegeid, lvl);
       } else if ((lvl == 70) && (us != null)) {
         if (us.getUseCount() < 7000) {
           SkillLogic.increateCortegeSkillUseCount(cortegeid, us.getSkillid(), 2500);
         }
         str = SkillLogic.upgradeCortegeSkillForSort5(user_id, cortegeid, lvl);
       } else if ((lvl == 90) && (us != null)) {
         if (us.getUseCount() < 10000) {
           SkillLogic.increateCortegeSkillUseCount(cortegeid, us.getSkillid(), 3000);
         }
         str = SkillLogic.upgradeCortegeSkillForSort5(user_id, cortegeid, lvl);
       }
       str = SkillLogic.upgradeCortegeSkillForSort5(user_id, cortegeid, lvl);
       if (str.indexOf("成功升级") == -1) {
         return false;
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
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
     return true;
   }
 
   public static boolean cortegeUpLvl(int cortegeid, int attpoint, int mp, int hp, int ap_p, int sp_p, int hp_p, int mp_p, int lvl, int exp, int mqd)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CORTEGE2);
       pstmt.setInt(1, attpoint);
       pstmt.setInt(2, mp);
       pstmt.setInt(3, hp);
       pstmt.setInt(4, ap_p);
       pstmt.setInt(5, sp_p);
       pstmt.setInt(6, hp_p);
       pstmt.setInt(7, mp_p);
       pstmt.setInt(8, lvl);
       pstmt.setInt(9, exp);
       pstmt.setInt(10, mqd);
       pstmt.setInt(11, cortegeid);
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
 
   public static boolean updateCortegeAtt(int id, int hp, int mp, int mqd) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CORTEGE1);
       pstmt.setInt(1, hp);
       pstmt.setInt(2, mp);
       pstmt.setInt(3, mqd);
       pstmt.setInt(4, id);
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
 
   public static boolean updateTalentLvl(int cid, int lvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_npc_talent set lvl=? where npc_id=?");
       pstmt.setInt(1, lvl);
       pstmt.setInt(2, cid);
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
 
   public static ArrayList<CortegeBean> getPlayerAllCortege(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_CORTEGE);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setNpc_base_id(rs.getInt("base_npc_id"));
         bean.setRoleid(rs.getInt("role_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("descr")));
         bean.setHeader(rs.getInt("pic"));
 
         bean.setMp(rs.getInt("mp"));
 
         bean.setHp(rs.getInt("hp"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_ini(rs.getInt("hp_ini"));
         bean.setAp_ini(rs.getInt("ap_ini"));
         bean.setSp_ini(rs.getInt("sp_ini"));
         bean.setMp_ini(rs.getInt("mp_ini"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setZcd(rs.getInt("zcd"));
         bean.setMqd(rs.getInt("mqd"));
         bean.setSort(rs.getInt("sort"));
         bean.setAttpoint(rs.getInt("attpoint"));
         if (rs.getInt("sort") == 5) {
           if (rs.getInt("lvl") < 20) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.2F) * 100.0F) / 100.0F)).floatValue());
           }
           if ((rs.getInt("lvl") >= 20) && (rs.getInt("lvl") < 50)) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.1F) * 100.0F) / 100.0F)).floatValue());
           }
           if (rs.getInt("lvl") >= 50) {
             bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
           }
         }
         else
         {
           bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
         }bean.setRoletype(rs.getInt("roletype"));
         bean.setPos(rs.getInt("pos"));
         bean.setDefault_attack_type(rs.getInt("default_attack_type"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setResourceid(rs.getInt("b.h_img_id"));
         bean.setWood(rs.getInt("wood"));
 
         int baseid = 0;
         if (rs.getInt("base_npc_id") == 0)
           baseid = rs.getInt("npc_id");
         else {
           baseid = rs.getInt("base_npc_id");
         }
         int best_id = CortegeLogic.getBestCortegeID(baseid);
         CortegeBean best_bean = null;
         if ((best_id != rs.getInt("id")) && (bean.getLvl() >= 100))
         {
           best_bean = CortegeLogic.getCortegeByID_Buf(best_id);
         }
 
         if ((best_id == rs.getInt("id")) || (
           (bean.getLvl() >= User.getFJLvlLimit(bean.getRoletype())) && (best_bean != null) && 
           (bean.getCzl() >= add(best_bean.getCzl(), -0.05F)) && 
           (bean.getHp_ini() >= best_bean.getHp_ini()) && (bean.getMp_ini() >= best_bean.getMp_ini()) && 
           (bean.getAp_ini() >= best_bean.getAp_ini()) && (bean.getSp_ini() >= best_bean.getSp_ini()) && 
           (bean.getLvl() >= best_bean.getLvl()) && (bean.getMqd() >= best_bean.getMqd()) && (
           User.getTransformTimes(best_bean.getRoletype()) == User.getTransformTimes(bean.getRoletype())))) {
           bean.setZhen(true);
           bean.setCzl(add(bean.getCzl(), 
             0.05F));
           bean.setName("真-" + 
             Tools.getString_ISO_8859_1_to_gbk(rs
             .getString("name")));
         }
 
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
 
   public static ArrayList<CortegeBean> getPlayerCortegeBynpcid(int roleid, int npcid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_CORTEGE_BY_NPCID);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, npcid);
       pstmt.setInt(3, npcid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setNpc_base_id(rs.getInt("base_npc_id"));
         bean.setRoleid(rs.getInt("role_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("descr")));
         bean.setHeader(rs.getInt("pic"));
 
         bean.setMp(rs.getInt("mp"));
 
         bean.setHp(rs.getInt("hp"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_ini(rs.getInt("hp_ini"));
         bean.setAp_ini(rs.getInt("ap_ini"));
         bean.setSp_ini(rs.getInt("sp_ini"));
         bean.setMp_ini(rs.getInt("mp_ini"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setZcd(rs.getInt("zcd"));
         bean.setMqd(rs.getInt("mqd"));
         bean.setSort(rs.getInt("sort"));
         bean.setAttpoint(rs.getInt("attpoint"));
         if (rs.getInt("sort") == 5) {
           if (rs.getInt("lvl") < 20) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.2F) * 100.0F) / 100.0F)).floatValue());
           }
           if ((rs.getInt("lvl") >= 20) && (rs.getInt("lvl") < 50)) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.1F) * 100.0F) / 100.0F)).floatValue());
           }
           if (rs.getInt("lvl") >= 50) {
             bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
           }
         }
         else
         {
           bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
         }bean.setRoletype(rs.getInt("roletype"));
         bean.setPos(rs.getInt("pos"));
         bean.setDefault_attack_type(rs.getInt("default_attack_type"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setResourceid(rs.getInt("b.h_img_id"));
         bean.setWood(rs.getInt("wood"));
 
         int baseid = 0;
         if (rs.getInt("base_npc_id") == 0)
           baseid = rs.getInt("npc_id");
         else {
           baseid = rs.getInt("base_npc_id");
         }
         int best_id = CortegeLogic.getBestCortegeID(baseid);
         CortegeBean best_bean = null;
         if ((best_id != rs.getInt("id")) && (bean.getLvl() >= 100))
         {
           best_bean = CortegeLogic.getCortegeByID_Buf(best_id);
         }
 
         if ((best_id == rs.getInt("id")) || (
           (bean.getLvl() >= User.getFJLvlLimit(bean.getRoletype())) && (best_bean != null) && 
           (bean.getCzl() >= add(best_bean.getCzl(), -0.05F)) && 
           (bean.getHp_ini() >= best_bean.getHp_ini()) && (bean.getMp_ini() >= best_bean.getMp_ini()) && 
           (bean.getAp_ini() >= best_bean.getAp_ini()) && (bean.getSp_ini() >= best_bean.getSp_ini()) && 
           (bean.getLvl() >= best_bean.getLvl()) && (bean.getMqd() >= best_bean.getMqd()) && (
           User.getTransformTimes(best_bean.getRoletype()) == User.getTransformTimes(bean.getRoletype())))) {
           bean.setZhen(true);
           bean.setCzl(add(bean.getCzl(), 
             0.05F));
           bean.setName("真-" + 
             Tools.getString_ISO_8859_1_to_gbk(rs
             .getString("name")));
         }
 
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
 
   public static ArrayList<CortegeBean> getPlayerAllCortegeBySort(int roleid, int sort)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_CORTEGE2);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, sort);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setRoleid(rs.getInt("role_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("descr")));
         bean.setHeader(rs.getInt("pic"));
 
         bean.setMp(rs.getInt("mp"));
 
         bean.setHp(rs.getInt("hp"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_ini(rs.getInt("hp_ini"));
         bean.setAp_ini(rs.getInt("ap_ini"));
         bean.setSp_ini(rs.getInt("sp_ini"));
         bean.setMp_ini(rs.getInt("mp_ini"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setZcd(rs.getInt("zcd"));
         bean.setMqd(rs.getInt("mqd"));
         bean.setSort(rs.getInt("sort"));
         bean.setAttpoint(rs.getInt("attpoint"));
         if (rs.getInt("sort") == 5) {
           if (rs.getInt("lvl") < 20) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.2F) * 100.0F) / 100.0F)).floatValue());
           }
           if ((rs.getInt("lvl") >= 20) && (rs.getInt("lvl") < 50)) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.1F) * 100.0F) / 100.0F)).floatValue());
           }
           if (rs.getInt("lvl") >= 50) {
             bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
           }
         }
         else
         {
           bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
         }
         bean.setRoletype(rs.getInt("roletype"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setWood(rs.getInt("wood"));
         int baseid = 0;
         if (rs.getInt("base_npc_id") == 0)
           baseid = rs.getInt("npc_id");
         else {
           baseid = rs.getInt("base_npc_id");
         }
         int best_id = CortegeLogic.getBestCortegeID(baseid);
         CortegeBean best_bean = null;
         if ((best_id != rs.getInt("id")) && (bean.getLvl() >= 100))
         {
           best_bean = CortegeLogic.getCortegeByID_Buf(best_id);
         }
 
         if ((best_id == rs.getInt("id")) || (
           (bean.getLvl() >= User.getFJLvlLimit(bean.getRoletype())) && (best_bean != null) && 
           (bean.getCzl() >= add(best_bean.getCzl(), -0.05F)) && 
           (bean.getHp_ini() >= best_bean.getHp_ini()) && (bean.getMp_ini() >= best_bean.getMp_ini()) && 
           (bean.getAp_ini() >= best_bean.getAp_ini()) && (bean.getSp_ini() >= best_bean.getSp_ini()) && 
           (bean.getLvl() >= best_bean.getLvl()) && (bean.getMqd() >= best_bean.getMqd()) && (
           User.getTransformTimes(best_bean.getRoletype()) == User.getTransformTimes(bean.getRoletype())))) {
           bean.setZhen(true);
           bean.setCzl(add(bean.getCzl(), 
             0.05F));
           bean.setName("真-" + 
             Tools.getString_ISO_8859_1_to_gbk(rs
             .getString("name")));
         }
 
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
 
   public static ArrayList<CortegeBean> getPlayerFollowCortegeBySort(int roleid, int sort)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_FOLLOW_CORTEGE_BY_SORT);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, sort);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setRoleid(rs.getInt("role_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("descr")));
         bean.setHeader(rs.getInt("pic"));
 
         bean.setMp(rs.getInt("mp"));
 
         bean.setHp(rs.getInt("hp"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_ini(rs.getInt("hp_ini"));
         bean.setAp_ini(rs.getInt("ap_ini"));
         bean.setSp_ini(rs.getInt("sp_ini"));
         bean.setMp_ini(rs.getInt("mp_ini"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setZcd(rs.getInt("zcd"));
         bean.setMqd(rs.getInt("mqd"));
         bean.setSort(rs.getInt("sort"));
         bean.setAttpoint(rs.getInt("attpoint"));
         if (rs.getInt("sort") == 5) {
           if (rs.getInt("lvl") < 20) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.2F) * 100.0F) / 100.0F)).floatValue());
           }
           if ((rs.getInt("lvl") >= 20) && (rs.getInt("lvl") < 50)) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.1F) * 100.0F) / 100.0F)).floatValue());
           }
           if (rs.getInt("lvl") >= 50) {
             bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
           }
         }
         else
         {
           bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
         }
         bean.setRoletype(rs.getInt("roletype"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setWood(rs.getInt("wood"));
         int baseid = 0;
         if (rs.getInt("base_npc_id") == 0)
           baseid = rs.getInt("npc_id");
         else {
           baseid = rs.getInt("base_npc_id");
         }
         int best_id = CortegeLogic.getBestCortegeID(baseid);
         CortegeBean best_bean = null;
         if ((best_id != rs.getInt("id")) && (bean.getLvl() >= 100))
         {
           best_bean = CortegeLogic.getCortegeByID_Buf(best_id);
         }
 
         if ((best_id == rs.getInt("id")) || (
           (bean.getLvl() >= User.getFJLvlLimit(bean.getRoletype())) && (best_bean != null) && 
           (bean.getCzl() >= add(best_bean.getCzl(), -0.05F)) && 
           (bean.getHp_ini() >= best_bean.getHp_ini()) && (bean.getMp_ini() >= best_bean.getMp_ini()) && 
           (bean.getAp_ini() >= best_bean.getAp_ini()) && (bean.getSp_ini() >= best_bean.getSp_ini()) && 
           (bean.getLvl() >= best_bean.getLvl()) && (bean.getMqd() >= best_bean.getMqd()) && (
           User.getTransformTimes(best_bean.getRoletype()) == User.getTransformTimes(bean.getRoletype())))) {
           bean.setZhen(true);
           bean.setCzl(add(bean.getCzl(), 
             0.05F));
           bean.setName("真-" + 
             Tools.getString_ISO_8859_1_to_gbk(rs
             .getString("name")));
         }
 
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
 
   public static ArrayList<CortegeBean> getshanhaijing(int roleid, int sort, int order_type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       switch (order_type)
       {
       case 1:
         pstmt = con.prepareStatement(SELECT_ROLE_SHANHAIJING_NPC_INFO + " order by b.lvl desc,czl_ini_max desc");
         break;
       case 2:
         pstmt = con.prepareStatement(SELECT_ROLE_SHANHAIJING_NPC_INFO + " order by hp_ini_max  desc");
         break;
       case 3:
         pstmt = con.prepareStatement(SELECT_ROLE_SHANHAIJING_NPC_INFO + " order by mp_ini_max  desc");
         break;
       case 4:
         pstmt = con.prepareStatement(SELECT_ROLE_SHANHAIJING_NPC_INFO + " order by ap_ini_max desc");
         break;
       case 5:
         pstmt = con.prepareStatement(SELECT_ROLE_SHANHAIJING_NPC_INFO + " order by sp_ini_max  desc");
         break;
       default:
         pstmt = con.prepareStatement(SELECT_ROLE_SHANHAIJING_NPC_INFO + " order by b.id,b.lvl  desc");
       }
 
       pstmt.setInt(1, sort);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setSort(rs.getInt("sort"));
         if (bean.getSort() == 5) {
           if (bean.getLvl() == 1) {
             bean.setMax_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_max") - 0.2F)).floatValue());
             bean.setMin_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_min") - 0.2F)).floatValue());
           } else if (bean.getLvl() == 2) {
             bean.setMax_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_max") - 0.1F)).floatValue());
             bean.setMin_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_min") - 0.1F)).floatValue());
           } else {
             bean.setMax_czl(rs.getFloat("czl_ini_max"));
             bean.setMin_czl(rs.getFloat("czl_ini_min"));
           }
         }
         else {
           bean.setMax_czl(rs.getFloat("czl_ini_max"));
           bean.setMin_czl(rs.getFloat("czl_ini_min"));
         }
         bean.setMax_ap(rs.getInt("ap_ini_max"));
         bean.setMax_hp(rs.getInt("hp_ini_max"));
         bean.setMax_mp(rs.getInt("mp_ini_max"));
         bean.setMax_sp(rs.getInt("sp_ini_max"));
 
         bean.setMin_ap(rs.getInt("ap_ini_min"));
         bean.setMin_hp(rs.getInt("hp_ini_min"));
         bean.setMin_mp(rs.getInt("mp_ini_min"));
         bean.setMin_sp(rs.getInt("sp_ini_min"));
 
         bean.setUntake(0);
         list.add(bean);
       }
 
       pstmt.close();
       rs.close();
 
       pstmt = con.prepareStatement(SELECT_SHANHAIJING_NPC_INFO + " order by a.id,b.lvl ");
       pstmt.setInt(1, sort);
       pstmt.setInt(2, PubLogic.open_lvl);
       rs = pstmt.executeQuery();
       ArrayList<CortegeBean> baselist = new ArrayList(list);
       while (rs.next()) {
         boolean conti = false;
         if ((baselist != null) && (baselist.size() > 0)) {
           for (CortegeBean cb : baselist) {
             if (cb.getId() == rs.getInt("id")) {
               conti = true;
             }
           }
         }
         if (!conti)
         {
           CortegeBean bean = new CortegeBean();
           bean.setId(rs.getInt("id"));
           bean.setNpc_id(rs.getInt("npc_id"));
           bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
             .getString("name")));
           bean.setLvl(rs.getInt("lvl"));
           bean.setSort(rs.getInt("sort"));
           if (bean.getSort() == 5) {
             if (bean.getLvl() == 1) {
               bean.setMax_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_max") - 0.2F)).floatValue());
               bean.setMin_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_min") - 0.2F)).floatValue());
             } else if (bean.getLvl() == 2) {
               bean.setMax_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_max") - 0.1F)).floatValue());
               bean.setMin_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_min") - 0.1F)).floatValue());
             } else {
               bean.setMax_czl(rs.getFloat("czl_ini_max"));
               bean.setMin_czl(rs.getFloat("czl_ini_min"));
             }
           } else {
             bean.setMax_czl(rs.getFloat("czl_ini_max"));
             bean.setMin_czl(rs.getFloat("czl_ini_min"));
           }
 
           bean.setResourceid(rs.getInt("h_img_id"));
           bean.setUntake(1);
           list.add(bean);
         }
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
 
   public static ArrayList<CortegeBean> getshanhaijing(int roleid, int sort)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ROLE_SHANHAIJING_NPC_INFO);
 
       pstmt.setInt(1, sort);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setLvl(rs.getInt("lvl"));
         bean.setSort(rs.getInt("sort"));
         if (bean.getSort() == 5) {
           if (bean.getLvl() == 1) {
             bean.setMax_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_max") - 0.2F)).floatValue());
             bean.setMin_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_min") - 0.2F)).floatValue());
           } else if (bean.getLvl() == 2) {
             bean.setMax_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_max") - 0.1F)).floatValue());
             bean.setMin_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_min") - 0.1F)).floatValue());
           } else {
             bean.setMax_czl(rs.getFloat("czl_ini_max"));
             bean.setMin_czl(rs.getFloat("czl_ini_min"));
           }
         } else {
           bean.setMax_czl(rs.getFloat("czl_ini_max"));
           bean.setMin_czl(rs.getFloat("czl_ini_min"));
         }
 
         bean.setUntake(0);
         list.add(bean);
       }
 
       pstmt.close();
       rs.close();
 
       pstmt = con.prepareStatement(SELECT_SHANHAIJING_NPC_INFO);
 
       pstmt.setInt(1, sort);
       pstmt.setInt(2, PubLogic.open_lvl);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setLvl(rs.getInt("lvl"));
         bean.setSort(rs.getInt("sort"));
         if (bean.getSort() == 5) {
           if (bean.getLvl() == 1) {
             bean.setMax_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_max") - 0.2F)).floatValue());
             bean.setMin_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_min") - 0.2F)).floatValue());
           } else if (bean.getLvl() == 2) {
             bean.setMax_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_max") - 0.1F)).floatValue());
             bean.setMin_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_min") - 0.1F)).floatValue());
           } else {
             bean.setMax_czl(rs.getFloat("czl_ini_max"));
             bean.setMin_czl(rs.getFloat("czl_ini_min"));
           }
         } else {
           bean.setMax_czl(rs.getFloat("czl_ini_max"));
           bean.setMin_czl(rs.getFloat("czl_ini_min"));
         }
 
         bean.setUntake(1);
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
 
   public static ArrayList<CortegeBean> getNPCinfo(int npcid, int lvl, int sort) {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (sort == 5) {
         pstmt = con.prepareStatement("select id from xiyou_npc_list where npc_id=?");
         pstmt.setInt(1, npcid);
         rs = pstmt.executeQuery();
         if (rs.next()) {
           id = rs.getInt("id");
         }
 
         pstmt.close();
         rs.close();
 
         pstmt = con.prepareStatement("select a.id,a.base_npc_id,b.npc_id,a.name,a.descr,a.pic,a.ap_ini_max,a.czl_ini_max,a.hp_ini_max,a.mp_ini_max,a.sp_ini_max,a.ap_ini_min,a.czl_ini_min,a.hp_ini_min,a.mp_ini_min,a.sp_ini_min,a.sort,b.lvl  from xiyou_npc_attribute as a, xiyou_npc_list as b where b.npc_id=a.id and (b.id=? or b.id=? or b.id=?) order by b.lvl");
 
         if (lvl == 3) {
           pstmt.setInt(1, id);
           pstmt.setInt(2, id - 1);
           pstmt.setInt(3, id - 2);
         } else if (lvl == 2) {
           pstmt.setInt(1, id);
           pstmt.setInt(2, id + 1);
           pstmt.setInt(3, id - 1);
         } else {
           pstmt.setInt(1, id);
           pstmt.setInt(2, id + 1);
           pstmt.setInt(3, id + 2);
         }
       } else {
         pstmt = con.prepareStatement("select a.id,a.base_npc_id,b.npc_id,a.name,a.descr,a.pic,a.ap_ini_max,a.czl_ini_max,a.hp_ini_max,a.mp_ini_max,a.sp_ini_max,a.ap_ini_min,a.czl_ini_min,a.hp_ini_min,a.mp_ini_min,a.sp_ini_min,a.sort,b.lvl  from xiyou_npc_attribute as a, xiyou_npc_list as b where b.npc_id=a.id and a.id=?  order by b.lvl");
 
         pstmt.setInt(1, npcid);
       }
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         if (rs.getInt("base_npc_id") == 0)
           bean.setNpc_base_id(rs.getInt("npc_id"));
         else {
           bean.setNpc_base_id(rs.getInt("base_npc_id"));
         }
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("descr")));
         bean.setLvl(rs.getInt("lvl"));
         bean.setHeader(rs.getInt("pic"));
         bean.setMax_ap(rs.getInt("ap_ini_max"));
         bean.setMax_hp(rs.getInt("hp_ini_max"));
         bean.setMax_mp(rs.getInt("mp_ini_max"));
         bean.setMax_sp(rs.getInt("sp_ini_max"));
         bean.setMin_ap(rs.getInt("ap_ini_min"));
         bean.setMin_hp(rs.getInt("hp_ini_min"));
         bean.setMin_mp(rs.getInt("mp_ini_min"));
         bean.setMin_sp(rs.getInt("sp_ini_min"));
         bean.setSort(rs.getInt("sort"));
         if (bean.getSort() == 5) {
           if (bean.getLvl() == 1) {
             bean.setMax_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_max") - 0.2F)).floatValue());
             bean.setMin_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_min") - 0.2F)).floatValue());
           } else if (bean.getLvl() == 2) {
             bean.setMax_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_max") - 0.1F)).floatValue());
             bean.setMin_czl(Float.valueOf(new DecimalFormat("#.00").format(rs.getFloat("czl_ini_min") - 0.1F)).floatValue());
           } else {
             bean.setMax_czl(rs.getFloat("czl_ini_max"));
             bean.setMin_czl(rs.getFloat("czl_ini_min"));
           }
         } else {
           bean.setMax_czl(rs.getFloat("czl_ini_max"));
           bean.setMin_czl(rs.getFloat("czl_ini_min"));
         }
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
 
   public static int getPlayerFightCortegeID(int roleid)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_FIGHT_CORTEGE_ID);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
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
     return count;
   }
 
   public static int getPrizeType(int roleid, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_npc_role where role_id=?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         if (type == 1)
           count = rs.getInt("bonus1");
         else if (type == 2)
           count = rs.getInt("bonus2");
         else if (type == 3)
           count = rs.getInt("bonus3");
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
     return count;
   }
 
   public static ArrayList<CortegeBean> getPlayerFightCortege(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_FIGHT_CORTEGE);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setRoleid(rs.getInt("role_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("descr")));
         bean.setHeader(rs.getInt("pic"));
 
         bean.setMp(rs.getInt("mp"));
 
         bean.setHp(rs.getInt("hp"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_ini(rs.getInt("hp_ini"));
         bean.setAp_ini(rs.getInt("ap_ini"));
         bean.setSp_ini(rs.getInt("sp_ini"));
         bean.setMp_ini(rs.getInt("mp_ini"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setZcd(rs.getInt("zcd"));
         bean.setMqd(rs.getInt("mqd"));
         bean.setSort(rs.getInt("sort"));
         bean.setAttpoint(rs.getInt("attpoint"));
         bean.setNpc_base_id(rs.getInt("base_npc_id"));
 
         if (rs.getInt("sort") == 5) {
           if (rs.getInt("lvl") < 20) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.2F) * 100.0F) / 100.0F)).floatValue());
           }
           if ((rs.getInt("lvl") >= 20) && (rs.getInt("lvl") < 50)) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.1F) * 100.0F) / 100.0F)).floatValue());
           }
           if (rs.getInt("lvl") >= 50) {
             bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
           }
         }
         else
         {
           bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
         }
         bean.setRoletype(rs.getInt("roletype"));
         bean.setPos(rs.getInt("pos"));
         bean.setDefault_attack_type(rs.getInt("default_attack_type"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setWood(rs.getInt("wood"));
         bean.setUpgrade_npc_id(rs.getInt("upgrade_npc_id"));
         int baseid = 0;
         if (rs.getInt("base_npc_id") == 0)
           baseid = rs.getInt("npc_id");
         else {
           baseid = rs.getInt("base_npc_id");
         }
         int best_id = CortegeLogic.getBestCortegeID(baseid);
         CortegeBean best_bean = null;
         if ((best_id != rs.getInt("id")) && (bean.getLvl() >= 100))
         {
           best_bean = CortegeLogic.getCortegeByID_Buf(best_id);
         }
 
         if ((best_id == rs.getInt("id")) || (
           (bean.getLvl() >= User.getFJLvlLimit(bean.getRoletype())) && (best_bean != null) && 
           (bean.getCzl() >= add(best_bean.getCzl(), -0.05F)) && 
           (bean.getHp_ini() >= best_bean.getHp_ini()) && (bean.getMp_ini() >= best_bean.getMp_ini()) && 
           (bean.getAp_ini() >= best_bean.getAp_ini()) && (bean.getSp_ini() >= best_bean.getSp_ini()) && 
           (bean.getLvl() >= best_bean.getLvl()) && (bean.getMqd() >= best_bean.getMqd()) && (
           User.getTransformTimes(best_bean.getRoletype()) == User.getTransformTimes(bean.getRoletype())))) {
           bean.setZhen(true);
           bean.setCzl(add(bean.getCzl(), 
             0.05F));
           bean.setName("真-" + 
             Tools.getString_ISO_8859_1_to_gbk(rs
             .getString("name")));
         }
 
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
 
   public static ArrayList<CortegeBean> getPlayerFollowCortege(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_FOLLOW_CORTEGE);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setRoleid(rs.getInt("role_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("descr")));
         bean.setHeader(rs.getInt("pic"));
 
         bean.setMp(rs.getInt("mp"));
 
         bean.setHp(rs.getInt("hp"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_ini(rs.getInt("hp_ini"));
         bean.setAp_ini(rs.getInt("ap_ini"));
         bean.setSp_ini(rs.getInt("sp_ini"));
         bean.setMp_ini(rs.getInt("mp_ini"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setZcd(rs.getInt("zcd"));
         bean.setMqd(rs.getInt("mqd"));
         bean.setSort(rs.getInt("sort"));
         bean.setAttpoint(rs.getInt("attpoint"));
         if (rs.getInt("sort") == 5) {
           if (rs.getInt("lvl") < 20) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.2F) * 100.0F) / 100.0F)).floatValue());
           }
           if ((rs.getInt("lvl") >= 20) && (rs.getInt("lvl") < 50)) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.1F) * 100.0F) / 100.0F)).floatValue());
           }
           if (rs.getInt("lvl") >= 50) {
             bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
           }
         }
         else
         {
           bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
         }
         bean.setRoletype(rs.getInt("roletype"));
         bean.setPos(rs.getInt("pos"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setWood(rs.getInt("wood"));
         int baseid = 0;
         if (rs.getInt("base_npc_id") == 0)
           baseid = rs.getInt("npc_id");
         else {
           baseid = rs.getInt("base_npc_id");
         }
         int best_id = CortegeLogic.getBestCortegeID(baseid);
         CortegeBean best_bean = null;
         if ((best_id != rs.getInt("id")) && (bean.getLvl() >= 100))
         {
           best_bean = CortegeLogic.getCortegeByID_Buf(best_id);
         }
 
         if ((best_id == rs.getInt("id")) || (
           (bean.getLvl() >= User.getFJLvlLimit(bean.getRoletype())) && (best_bean != null) && 
           (bean.getCzl() >= add(best_bean.getCzl(), -0.05F)) && 
           (bean.getHp_ini() >= best_bean.getHp_ini()) && (bean.getMp_ini() >= best_bean.getMp_ini()) && 
           (bean.getAp_ini() >= best_bean.getAp_ini()) && (bean.getSp_ini() >= best_bean.getSp_ini()) && 
           (bean.getLvl() >= best_bean.getLvl()) && (bean.getMqd() >= best_bean.getMqd()) && (
           User.getTransformTimes(best_bean.getRoletype()) == User.getTransformTimes(bean.getRoletype())))) {
           bean.setZhen(true);
           bean.setCzl(add(bean.getCzl(), 
             0.05F));
           bean.setName("真-" + 
             Tools.getString_ISO_8859_1_to_gbk(rs
             .getString("name")));
         }
 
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
 
   public static CortegeBean getCortege(int cotegeid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     CortegeBean bean = null;
 
     label1097: 
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_CORTEGE_BY_ID);
       pstmt.setInt(1, cotegeid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setRoleid(rs.getInt("role_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("descr")));
         bean.setHeader(rs.getInt("pic"));
 
         bean.setMp(rs.getInt("mp"));
 
         bean.setHp(rs.getInt("hp"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_ini(rs.getInt("hp_ini"));
         bean.setAp_ini(rs.getInt("ap_ini"));
         bean.setSp_ini(rs.getInt("sp_ini"));
         bean.setMp_ini(rs.getInt("mp_ini"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setZcd(rs.getInt("zcd"));
         bean.setMqd(rs.getInt("mqd"));
         bean.setSort(rs.getInt("sort"));
         bean.setPos(rs.getInt("pos"));
         bean.setSex(rs.getInt("sex"));
         bean.setState(rs.getInt("state"));
 
         bean.setAttpoint(rs.getInt("attpoint"));
 
         if (rs.getInt("sort") == 5) {
           if (rs.getInt("lvl") < 20) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.2F) * 100.0F) / 100.0F)).floatValue());
           }
           if ((rs.getInt("lvl") >= 20) && (rs.getInt("lvl") < 50)) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.1F) * 100.0F) / 100.0F)).floatValue());
           }
           if (rs.getInt("lvl") >= 50) {
             bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
           }
         }
         else
         {
           bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
         }
         bean.setRoletype(rs.getInt("roletype"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setNpc_base_id(rs.getInt("base_npc_id"));
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setWood(rs.getInt("wood"));
 
         int baseid = 0;
         if (rs.getInt("base_npc_id") == 0)
           baseid = rs.getInt("npc_id");
         else {
           baseid = rs.getInt("base_npc_id");
         }
         int best_id = CortegeLogic.getBestCortegeID(baseid);
         CortegeBean best_bean = null;
         if ((best_id != rs.getInt("id")) && (bean.getLvl() >= 100))
         {
           best_bean = CortegeLogic.getCortegeByID_Buf(best_id);
         }
 
         if (best_id != rs.getInt("id")) {
           if (bean.getLvl() < User.getFJLvlLimit(bean.getRoletype())) break label1097; if (best_bean != null)
             if ((bean.getCzl() < add(best_bean.getCzl(), -0.05F)) || 
               (bean.getHp_ini() < best_bean.getHp_ini()) || (bean.getMp_ini() < best_bean.getMp_ini()) || 
               (bean.getAp_ini() < best_bean.getAp_ini()) || (bean.getSp_ini() < best_bean.getSp_ini()) || 
               (bean.getLvl() < best_bean.getLvl()) || (bean.getMqd() < best_bean.getMqd()) || (
               User.getTransformTimes(best_bean.getRoletype()) != User.getTransformTimes(bean.getRoletype()))) break label1097; 
         } else { bean.setZhen(true);
           bean.setCzl(add(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F, 
             0.05F));
           bean.setName("真-" + 
             Tools.getString_ISO_8859_1_to_gbk(rs
             .getString("name"))); }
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
     return bean;
   }
 
   public static CortegeBean getMyCortege(int roleid, int cotegeid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     CortegeBean bean = null;
 
     label1200: 
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_CORTEGE_BY_ID_RID);
       pstmt.setInt(1, cotegeid);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setRoleid(rs.getInt("role_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("descr")));
         bean.setHeader(rs.getInt("pic"));
 
         bean.setMp(rs.getInt("mp"));
 
         bean.setHp(rs.getInt("hp"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_ini(rs.getInt("hp_ini"));
         bean.setAp_ini(rs.getInt("ap_ini"));
         bean.setSp_ini(rs.getInt("sp_ini"));
         bean.setMp_ini(rs.getInt("mp_ini"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setZcd(rs.getInt("zcd"));
         bean.setMqd(rs.getInt("mqd"));
         bean.setSort(rs.getInt("sort"));
         bean.setPos(rs.getInt("pos"));
 
         bean.setState(rs.getInt("state"));
         bean.setSex(rs.getInt("sex"));
 
         bean.setAttpoint(rs.getInt("attpoint"));
         if (rs.getInt("sort") == 5) {
           if (rs.getInt("lvl") < 20) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.2F) * 100.0F) / 100.0F)).floatValue());
           }
           if ((rs.getInt("lvl") >= 20) && (rs.getInt("lvl") < 50)) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.1F) * 100.0F) / 100.0F)).floatValue());
           }
           if (rs.getInt("lvl") >= 50) {
             bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
           }
         }
         else
         {
           bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
         }
         bean.setRoletype(rs.getInt("roletype"));
         bean.setCreation_date(rs.getString("creation_date"));
 
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setWood(rs.getInt("wood"));
 
         bean.setCreation_date_time(rs.getTimestamp("creation_date"));
 
         if (rs.getInt("base_npc_id") == 0)
           bean.setNpc_base_id(rs.getInt("npc_id"));
         else {
           bean.setNpc_base_id(rs.getInt("base_npc_id"));
         }
 
         int baseid = 0;
         if (rs.getInt("base_npc_id") == 0)
           baseid = rs.getInt("npc_id");
         else {
           baseid = rs.getInt("base_npc_id");
         }
         int best_id = CortegeLogic.getBestCortegeID(baseid);
         bean.setUpgrade_npc_id(rs.getInt("upgrade_npc_id"));
         CortegeBean best_bean = null;
         if ((best_id != rs.getInt("id")) && (bean.getLvl() >= 100))
         {
           best_bean = CortegeLogic.getCortegeByID_Buf(best_id);
         }
 
         if (best_id != rs.getInt("id")) {
           if (bean.getLvl() < User.getFJLvlLimit(bean.getRoletype())) break label1200; if (best_bean != null)
             if ((bean.getCzl() < add(best_bean.getCzl(), -0.05F)) || 
               (bean.getHp_ini() < best_bean.getHp_ini()) || (bean.getMp_ini() < best_bean.getMp_ini()) || 
               (bean.getAp_ini() < best_bean.getAp_ini()) || (bean.getSp_ini() < best_bean.getSp_ini()) || 
               (bean.getLvl() < best_bean.getLvl()) || (bean.getMqd() < best_bean.getMqd()) || (
               User.getTransformTimes(best_bean.getRoletype()) != User.getTransformTimes(bean.getRoletype()))) break label1200; 
         } else { bean.setZhen(true);
           bean.setCzl(add(bean.getCzl(), 
             0.05F));
           bean.setName("真-" + 
             Tools.getString_ISO_8859_1_to_gbk(rs
             .getString("name"))); }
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
     return bean;
   }
 
   public static CortegeBean getCortegeByID(int cotegeid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     CortegeBean bean = null;
 
     label1098: 
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_CORTEGE_BY_ID_ONLY);
       pstmt.setInt(1, cotegeid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setRoleid(rs.getInt("role_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("descr")));
         bean.setHeader(rs.getInt("pic"));
 
         bean.setMp(rs.getInt("mp"));
 
         bean.setHp(rs.getInt("hp"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_ini(rs.getInt("hp_ini"));
         bean.setAp_ini(rs.getInt("ap_ini"));
         bean.setSp_ini(rs.getInt("sp_ini"));
         bean.setMp_ini(rs.getInt("mp_ini"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setZcd(rs.getInt("zcd"));
         bean.setMqd(rs.getInt("mqd"));
         bean.setSort(rs.getInt("sort"));
         bean.setSex(rs.getInt("sex"));
         bean.setAttpoint(rs.getInt("attpoint"));
         bean.setUpgrade_npc_id(rs.getInt("upgrade_npc_id"));
 
         if (rs.getInt("sort") == 5) {
           if (rs.getInt("lvl") < 20) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.2F) * 100.0F) / 100.0F)).floatValue());
           }
           if ((rs.getInt("lvl") >= 20) && (rs.getInt("lvl") < 50)) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czlr") - 0.1F) * 100.0F) / 100.0F)).floatValue());
           }
           if (rs.getInt("lvl") >= 50) {
             bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
           }
         }
         else
         {
           bean.setCzl(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F);
         }
         bean.setRoletype(rs.getInt("roletype"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setWood(rs.getInt("wood"));
         if (rs.getInt("base_npc_id") == 0)
           bean.setNpc_base_id(rs.getInt("npc_id"));
         else {
           bean.setNpc_base_id(rs.getInt("base_npc_id"));
         }
         int baseid = 0;
         if (rs.getInt("base_npc_id") == 0)
           baseid = rs.getInt("npc_id");
         else {
           baseid = rs.getInt("base_npc_id");
         }
         int best_id = CortegeLogic.getBestCortegeID(baseid);
         CortegeBean best_bean = null;
         if ((best_id != rs.getInt("id")) && (bean.getLvl() >= 100))
         {
           best_bean = CortegeLogic.getCortegeByID_Buf(best_id);
         }
 
         if (best_id != rs.getInt("id")) {
           if (bean.getLvl() < User.getFJLvlLimit(bean.getRoletype())) break label1098; if (best_bean != null)
             if ((bean.getCzl() < add(best_bean.getCzl(), -0.05F)) || 
               (bean.getHp_ini() < best_bean.getHp_ini()) || (bean.getMp_ini() < best_bean.getMp_ini()) || 
               (bean.getAp_ini() < best_bean.getAp_ini()) || (bean.getSp_ini() < best_bean.getSp_ini()) || 
               (bean.getLvl() < best_bean.getLvl()) || (bean.getMqd() < best_bean.getMqd()) || (
               User.getTransformTimes(best_bean.getRoletype()) != User.getTransformTimes(bean.getRoletype()))) break label1098; 
         } else { bean.setZhen(true);
           bean.setCzl(add(Math.round(rs.getFloat("czlr") * 100.0F) / 100.0F, 
             0.05F));
           bean.setName("真-" + 
             Tools.getString_ISO_8859_1_to_gbk(rs
             .getString("name"))); }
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
     return bean;
   }
 
   public static boolean updateCortegeInti(CortegeBean cortegebean)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     int hp = Formulary.calcNpcMaxHp(cortegebean.getId(), cortegebean.getLvl(), cortegebean
       .getHp_p(), cortegebean.getCzl(), cortegebean.getHp_ini());
     int mp = Formulary.calcNpcMaxMp(cortegebean.getLvl(), cortegebean
       .getMp_p(), cortegebean.getCzl(), cortegebean.getMp_ini());
 
     if (cortegebean.getHp() > hp) {
       cortegebean.setHp(hp);
     }
     if (cortegebean.getMp() > mp) {
       cortegebean.setMp(mp);
     }
 
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CORTEGE_INI);
       pstmt.setInt(1, cortegebean.getHp_ini());
       pstmt.setInt(2, cortegebean.getMp_ini());
       pstmt.setInt(3, cortegebean.getAp_ini());
       pstmt.setInt(4, cortegebean.getSp_ini());
 
       if (cortegebean.isZhen())
         pstmt.setFloat(5, add(cortegebean.getCzl(), 
           -0.05F));
       else {
         pstmt.setFloat(5, cortegebean.getCzl());
       }
 
       pstmt.setInt(6, cortegebean.getHp());
       pstmt.setInt(7, cortegebean.getMp());
       pstmt.setInt(8, cortegebean.getId());
 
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
 
   public static boolean updateCortegeLvl(int cid, int lvl) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CORTEGE_LVL);
       pstmt.setInt(1, lvl);
       pstmt.setInt(2, cid);
 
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
 
   public static boolean updateCortegeDefaultAttackType(int cid, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CORTEGE_DEFAUT_ATTACK_TYPE);
       pstmt.setInt(1, type);
       pstmt.setInt(2, cid);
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
 
   public static boolean updateCortegeZCD(int cid, int zcd)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CORTEGE_ZCD);
       pstmt.setInt(1, zcd);
       pstmt.setInt(2, cid);
 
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
 
   public static boolean updateCortegeMqd(int cid, int mqd)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CORTEGE_MQD);
       pstmt.setInt(1, mqd);
       pstmt.setInt(2, cid);
 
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
 
   public static int getBestCortegeID(int npc_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_ZHEN_CORTEGE_ID);
       pstmt.setInt(1, npc_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getInt("best_id");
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
 
   public static CortegeBean getBestCortegeInfo(int base_npc_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     CortegeBean bean = new CortegeBean();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_ZHEN_CORTEGE_INFO);
       pstmt.setInt(1, base_npc_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean.setId(rs.getInt("id"));
         bean.setRoleid(rs.getInt("role_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
       }
 
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement(SELECT_BEST_INFO);
       pstmt.setInt(1, base_npc_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         if (rs.getInt("sort") == 5) {
           if (rs.getInt("lvl") < 20) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czl") - 0.2F) * 100.0F) / 100.0F)).floatValue());
           }
           if ((rs.getInt("lvl") >= 20) && (rs.getInt("lvl") < 50)) {
             bean.setCzl(Float.valueOf(new DecimalFormat("#.00").format(Math.round((rs.getFloat("czl") - 0.1F) * 100.0F) / 100.0F)).floatValue());
           }
           if (rs.getInt("lvl") >= 50) {
             bean.setCzl(Math.round(rs.getFloat("czl") * 100.0F) / 100.0F);
           }
         }
         else
         {
           bean.setCzl(Math.round(rs.getFloat("czl") * 100.0F) / 100.0F);
         }
         bean.setHp_ini(rs.getInt("hp"));
         bean.setMp_ini(rs.getInt("mp"));
         bean.setAp_ini(rs.getInt("ap"));
         bean.setSp_ini(rs.getInt("sp"));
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
       catch (Exception localException6) {
       }
     }
     return bean;
   }
 
   public static void check_Zhen()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_ALL_BASE_NPC_ID);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         int id = rs.getInt("id");
 
         int best_id = CortegeLogic.getBestCortegeID(id);
 
         check_Zhen_By_NPCID(id, best_id);
 
         CortegeLogic.clearBF_BestCortegeID(id);
       }
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement(SELECT_ALL_NPC_TYPE1_ID);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         int id = rs.getInt("id");
 
         CortegeLogic.clearBF_BestCortegeID(id);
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
 
   public static void check_Zhen_By_NPCID(int base_npc_id, int best_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     label465: 
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_BESTCORTEGE_BY_NPC_ID);
       pstmt.setInt(1, base_npc_id);
       pstmt.setInt(2, base_npc_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         int id = rs.getInt("id");
         if (best_id == id) break label465;
         CortegeBean old_C_Bean = 
           CortegeLogic.getCortegeByID(best_id);
         CortegeBean new_C_Bean = CortegeLogic.getCortegeByID(id);
 
         if ((old_C_Bean != null) && (new_C_Bean != null) && 
           (add(old_C_Bean.getCzl(), -0.05F) == new_C_Bean.getCzl()) && 
           (old_C_Bean.getHp_ini() == new_C_Bean.getHp_ini()) && 
           (old_C_Bean.getMp_ini() == new_C_Bean.getMp_ini()) && 
           (old_C_Bean.getAp_ini() == new_C_Bean.getAp_ini()) && 
           (old_C_Bean.getSp_ini() == new_C_Bean.getSp_ini()) && 
           (old_C_Bean.getLvl() == new_C_Bean.getLvl()) && 
           (old_C_Bean.getMqd() == new_C_Bean.getMqd()))
         {
           break label465;
         }
 
         if (new_C_Bean != null) { if (new_C_Bean.getRoleid() == 1000)
             break label465;
           if (!addZhenCortege(base_npc_id, id))
           {
             updateZhenCortege(base_npc_id, id);
           }
 
           String new_r_name = RoleLogic.getRoleName(new_C_Bean.getRoleid());
 
           ChatLogic.addPrivateChat(1000, "系统", new_C_Bean
             .getRoleid(), "", "目前您的仙宠" + 
             new_C_Bean.getName() + "数据是系统最优，恭喜您仙宠获得真" + 
             new_C_Bean.getName() + "称号并随称号获得0.05成长率");
 
           if ((old_C_Bean != null) && (old_C_Bean.isZhen())) {
             ChatLogic.addPrivateChat(1000, "系统", old_C_Bean
               .getRoleid(), "", "玩家" + 
               new_r_name + "的仙宠" + new_C_Bean.getName() + 
               "超越您仙宠成为系统最优数据，您" + old_C_Bean.getName() + 
               "的“真称号”取消并减少伴随称号的0.05成长性");
           }
 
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
 
   public static boolean updateZhenCortege(int npcid, int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_ZHEN_CORTEGE);
       pstmt.setInt(1, cid);
       pstmt.setInt(2, npcid);
 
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
       catch (Exception localException4)
       {
       }
     }
     CortegeLogic.clearBF_BestCortegeID(npcid);
 
     return true;
   }
 
   public static boolean addZhenCortege(int npcid, int cid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_ZHEN_CORTEGE);
       pstmt.setInt(1, npcid);
       pstmt.setInt(2, cid);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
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
 
   public static boolean addTalent(int cid, int talentid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_npc_talent values(?,?,1,0,now())");
       pstmt.setInt(1, cid);
       pstmt.setInt(2, talentid);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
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
 
   public static boolean updateDAY_ZCD()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_DAY_ZCD);
 
       pstmt.executeUpdate();
 
       pstmt.close();
       pstmt = con.prepareStatement(UPDATE_DAY_ZCD_Z);
 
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
 
   public static float add(float v1, float v2)
   {
     BigDecimal b1 = new BigDecimal(v1);
 
     BigDecimal b2 = new BigDecimal(v2);
 
     return b1.add(b2).floatValue();
   }
 
   public static TalentBean getTalent(int npc_id, int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     TalentBean bean = new TalentBean();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_TALENT);
       pstmt.setInt(1, cid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new TalentBean();
         bean.setTalent_id(rs.getInt("talent_id"));
         bean.setTalent_lvl(rs.getInt("lvl"));
         bean.setTalent_exp(rs.getInt("exp"));
         bean.setTalent_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
       }
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement("select h_img_id,name,pic from xiyou_npc_attribute where id=?");
       pstmt.setInt(1, npc_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setHeader(rs.getInt("pic"));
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
     return bean;
   }
   public static int addSHJroleCortege(int roleid, int npcid, int sort) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean flag = false;
     boolean ff = false;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_npc_role_list as a,xiyou_npc_list as b where b.npc_id=a.npc_id and a.npc_id=? and a.role_id=?");
       pstmt.setInt(1, npcid);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         flag = true;
         id = -1;
         return -1;
       }
       rs.close();
       pstmt.close();
       pstmt = con.prepareStatement("select * from xiyou_npc_list where  npc_id=? ");
       pstmt.setInt(1, npcid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         ff = true;
       }
       if (!ff) {
         return -3;
       }
       if ((!flag) && (ff)) {
         rs.close();
         pstmt.close();
         pstmt = con.prepareStatement("insert into xiyou_npc_role_list values(?,?,?,now())");
         pstmt.setInt(1, roleid);
         pstmt.setInt(2, npcid);
         pstmt.setInt(3, sort);
         pstmt.executeUpdate();
         id = 1;
       }
     } catch (Exception e) {
       e.printStackTrace();
       return -2;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException7) {
       }
       try {
         con.close();
       }
       catch (Exception localException8)
       {
       }
     }
     try
     {
       pstmt.close();
     } catch (Exception localException9) {
     }
     try {
       con.close();
     }
     catch (Exception localException10) {
     }
     return id;
   }
 
   public static boolean selectNpcRoleList(int roleid, int npcid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean ff = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from xiyou_npc_role_list where role_id=? and  npc_id=?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, npcid);
       rs = pstmt.executeQuery();
       while (rs.next())
         ff = true;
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
     return ff;
   }
 
   public static ArrayList<int[]> getNPCmodeInfo() {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select a.h_img_id,a.pic from xiyou_npc_attribute as a,xiyou_npc_list as b where a.id=b.npc_id and a.base_npc_id = 0 and (a.sort = 5 or a.sort = 4 or a.sort =  3) order by h_img_id");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         int[] aa = new int[2];
         aa[0] = rs.getInt("a.h_img_id");
         aa[1] = rs.getInt("pic");
         list.add(aa);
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
     return list;
   }
 
   public static ArrayList<CortegeBean> getUserCortegeSort3(int roleid) {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select b.id, a.wood, b.name, b.lvl from xiyou_npc_attribute as a, xiyou_player_cortege as b where a.id = b.npc_id and (a.sort = 3 OR a.sort = 2)  and b.state = 0 and b.role_id = ? order by b.lvl desc");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setLvl(rs.getInt("lvl"));
         bean.setWood(rs.getInt("wood"));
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
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static boolean addTalentExp(int exp, int npc_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_npc_talent set exp = exp + ? where npc_id=?");
       pstmt.setInt(1, exp);
       pstmt.setInt(2, npc_id);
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
 
   public static boolean increateCortegeMpHp(int cortegeid, int incmp, int inchp) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INCREATE_CORTEGE_MP_HP);
       pstmt.setInt(1, incmp);
       pstmt.setInt(2, inchp);
       pstmt.setInt(3, cortegeid);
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
 
   public static int getAllSort4Cortege() {
     int count = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(a.id) as r from xiyou_player_cortege as a,xiyou_npc_attribute as b,xiyou_user_role as  c where a.npc_id=b.id and b.sort=4 and a.role_id=c.id and c.hyd>0");
       rs = pstmt.executeQuery();
       while (rs.next())
         count = rs.getInt("r");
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
       catch (Exception localException6) {
       }
     }
     return count;
   }
 
   public static String isAllreadyAdd(int roleid, int npcid)
   {
     String ff = "false";
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_npc_role_list where role_id=? and npc_id=?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, npcid);
       rs = pstmt.executeQuery();
       while (rs.next())
         ff = "true";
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
       catch (Exception localException6) {
       }
     }
     return ff;
   }
 
   public static ArrayList<CortegeBean> getAllCortegeByNpcBaseId(int roleid, int base_npc_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CORTEGE_BY_BASE_ID_2);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, base_npc_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
 
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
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
 
   public static ArrayList<Integer> getAllHDhasSendCortegeRoleForMonth() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select roleid from `xiyou_huodong_send_cortege` where to_days(now())-to_days(creation_date)<=30");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         int id = rs.getInt("roleid");
         if (id != 0)
           list.add(Integer.valueOf(id));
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
 
   public static Date getHDhasSendCortegeRoleForLast() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Date date = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select creation_date from `xiyou_huodong_send_cortege` order by creation_date desc");
       rs = pstmt.executeQuery();
       if (rs.next()) {
         date = rs.getTimestamp("creation_date");
         return date;
       }
     } catch (Exception e) {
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
 
   public static boolean checkHDSendCortegeRole(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Date date = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_huodong_send_cortege` where roleid=? and state=1");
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
 
   public static boolean insertLuckeyUserGetCortege(int roleid) {
     boolean flag = false;
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into `xiyou_huodong_send_cortege`  values(?,0,1,now(),now())");
       ps.setInt(1, roleid);
       ps.executeUpdate();
       flag = true;
       FluctuantCache.getInstance().terminateCacheObject("getHDhasSendCortegeRoleForLast|1");
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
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
 
   public static boolean updateLuckeyUserGetCortege(int roleid, int cortegeid) {
     boolean flag = false;
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update `xiyou_huodong_send_cortege`  set cortegeid=?,update_time=now(),state=-1 where roleid=? and state=1");
       ps.setInt(1, cortegeid);
       ps.setInt(2, roleid);
       ps.executeUpdate();
       flag = true;
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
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
 
   public static boolean deleteLuckeyUserUnGetCortege() {
     boolean flag = false;
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("delete from `xiyou_huodong_send_cortege`  where cortegeid=0 and state<>-1");
       ps.executeUpdate();
       flag = true;
       FluctuantCache.getInstance().terminateCacheObject("getHDhasSendCortegeRoleForLast|1");
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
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
 
   public static boolean updateCortegeXiDian(int cortege_lvl, int cortegeid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CORTEGE_XIDIAN);
       pstmt.setInt(1, cortege_lvl);
       pstmt.setInt(2, cortege_lvl);
       pstmt.setInt(3, cortege_lvl);
       pstmt.setInt(4, cortege_lvl);
       pstmt.setInt(5, cortege_lvl * 4);
       pstmt.setInt(6, cortegeid);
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
 
   public static boolean modifyCortegePoint(int cid, int attpoint, int hp_p, int mp_p, int ap_p, int sp_p)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_player_cortege set attpoint = attpoint + ? ,hp_p = hp_p + ?,mp_p = mp_p + ?,ap_p = ap_p + ?,sp_p = sp_p + ? where id = ?");
       pstmt.setInt(1, attpoint);
       pstmt.setInt(2, hp_p);
       pstmt.setInt(3, mp_p);
       pstmt.setInt(4, ap_p);
       pstmt.setInt(5, sp_p);
       pstmt.setInt(6, cid);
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
 
   public static ArrayList<int[]> getBestCortegesIDFromSubArea(String dbname)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList bestCorteges = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * from `xiyou_npc_best`");
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         int[] cortege = new int[2];
         cortege[0] = rs.getInt("id");
         cortege[1] = rs.getInt("best_id");
         bestCorteges.add(cortege);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       }
       catch (Exception localException1)
       {
       }
       try
       {
         pstmt.close();
       }
       catch (Exception localException2)
       {
       }
       try
       {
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
       catch (Exception localException4)
       {
       }
       try
       {
         pstmt.close();
       }
       catch (Exception localException5)
       {
       }
       try
       {
         con.close();
       }
       catch (Exception localException6)
       {
       }
     }
 
     return bestCorteges;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.CortegeDAO
 * JD-Core Version:    0.6.2
 */