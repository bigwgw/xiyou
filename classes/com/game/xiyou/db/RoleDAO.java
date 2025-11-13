 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FightPowerBean;
 import com.game.xiyou.bean.LockRoleBean;
 import com.game.xiyou.bean.LockRoleSkyBean;
 import com.game.xiyou.bean.MainServerLogon;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.UC_date;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSetting;
 import com.game.xiyou.bean.WeiXinTokenBean;
 import com.game.xiyou.bean.WeiXinUserBean;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.sjgo5.forum.bean.UserBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Random;
 
 public class RoleDAO
 {
   public static final String UPDATE_MR_T_RID = "update  xiyou_user_role set mr_t_rid=? where id=? ";
   private static String UPDATE_USER_FF_STATE = "update user set ff_state = 1 where id = ?";
 
   private static String UPDATE_ADD_ROLE_PAY_COUNT = "update xiyou_user_role set p_pay_count = ? where id = ? ";
 
   private static String SLECT_ROLE_TYPE = "select * from xiyou_role_type where id = ?";
 
   private static String SLECT_ROLE_TYPE_LIST = "select * from xiyou_role_type where id < 10";
 
   public static String SELECT_USER_ROLE_BY_ID = "select * from xiyou_user_role where id = ?";
 
   public static String SELECT_USER_ROLE_NAME = "select id from xiyou_role_name where id = ?";
 
   public static String SELECT_USER_ALL_ROLE = "select * from xiyou_user_role where user_id = ?  order by pos asc";
 
   public static String SELECT_USER_ALL_ROLE_INFO = "select name from xiyou_role_last_logs as b,xiyou_site as c where c.id = b.site_id and  b.role_id =  ?";
 
   public static String INSERT_USER_ATT = "insert into `xiyou_user_role`(user_id,name,roletype,sex,homeplace,lvl,title,hp,hp_p,mp,mp_p,ap,ap_p,sp,sp_p,df,weight,attpoint,header,creation_date,x,y)values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),264,522)";
   private static final String SEARCH_NAME = "select user_id,name from xiyou_user_role where name like ? limit ?,?";
   private static final String SELECT_ROLE_NAME = "select name from xiyou_user_role where id = ?";
   private static final String SELECT_USER_LAST_ROLE = "select last_role from xiyou_user where user_id = ?";
   private static final String SELECT_USER_CONTENT = "select content from xiyou_user where user_id = ?";
   private static String SELECT_USER_ROLE = "select * from xiyou_user_role where id = ? and user_id = ?";
   private static final String INSERT_USER_LAST_INFO = "insert into xiyou_user(user_id,last_role,online,last_logon)values(?,?,?,now())";
   private static final String INSERT_USER_CONTENT = "insert into xiyou_user(user_id,content,last_logon)values(?,?,now())";
   private static final String UPDATE_USER_CONTENT = "update xiyou_user set content = ? where user_id = ?";
   private static final String UPDATE_USER_LAST_INFO = "update xiyou_user set online = ?,last_role = ?,last_logon = now() where user_id = ?";
   private static final String UPDATE_ROLE_LAST_INFO = "update xiyou_user_role set last_logon = now() where id = ?";
   private static final String SELECT_CHECK_DAY_FIRST_LOGON = "select (TO_DAYS(now())-TO_DAYS(last_logon)) as d  from xiyou_user_role where id = ?";
   private static final String SELECT_CHECK_DAY_FIRST_CREAT = "select (TO_DAYS(now())-TO_DAYS(creation_date)) as d  from xiyou_user_role where id = ?";
   private static final String UPDATE_ROLE_ADD_SUBS_TIMES = "update xiyou_user_role set jl_times = 1,sub_sinew=sub_sinew+? where id = ?";
   public static final String INCREATE_USER_MP_HP = "update xiyou_user_role set mp = mp + ?,hp = hp + ? where id = ?";
   private static final String UPDATE_ROLE_JL_TIMES = "update xiyou_user_role set jl_times = ? where id = ?";
   private static final String UPDATE_ROLE_NEW_ONLINE_JL_TIMES = "update xiyou_user_role set new_online_jl = ? where id = ?";
   private static final String UPDATE_ROLE_CLEAR_JL_TIME = "update xiyou_user_role set act_time_min=0,jl_times=0 ";
   private static final String UPDATE_ADD_USER_ACT_TIME = "update xiyou_user_role set act_time_min =act_time_min+? where id = ?";
   private static final String UPDATE_USER_ONLINE = "update xiyou_user set online = ?,last_logon_ip = ? where user_id = ?";
   private static final String UPDATE_USER_OUTLINE = "update xiyou_user set online = 0";
   private static final String SELECT_POWER_FIGHT_USER_LIST = "SELECT * FROM xiyou_power_fight WHERE TO_DAYS(creation_date)=TO_DAYS(NOW()) and roleid=?;";
   private static final String SELECT_RAND_POWER_FIGHT_USER_LIST = "SELECT * FROM xiyou_user_role WHERE (lvl-?)>=? AND (lvl-?)<=? ORDER BY RAND() LIMIT ?;";
   private static final String INSERT_POWER_FIGHT_USER = "insert into xiyou_power_fight (roleid,rival_roleid,rival_name,exp,power,lvl,fight,roletype,sex,fashion_flag,creation_date,vedio_id,fightMode,fightScene,bout) values(?,?,?,?,?,?,?,?,?,?,now(),-1,-1,-1,-1);";
   private static final String SELECT_POWER_FIGHT_USER = "select * from xiyou_power_fight where roleid=? and rival_roleid =?";
   private static final String UPDATE_POWER_FIGHT_USER_FIGHT_STATE = "update xiyou_power_fight set fight =? ,vedio_id=? where roleid=? and rival_roleid=? and to_days(creation_date)=to_days(now())";
   private static final String UPDATE_POWER_FIGHT_USER_VEDIO_INFO = "update xiyou_power_fight set fightMode =? ,fightScene=? ,bout=? where vedio_id=? and to_days(creation_date)=to_days(now())";
   private static final String INSERT_POWER_FIGHT_LOGS = "insert into xiyou_power_fight_logs()values(?,?,?,?,now())";
   private static String UPDATE_USER_ATT = "update xiyou_user_role set attpoint = ?,mp=?,hp=?,ap_p=?,sp_p=?,hp_p=?,mp_p=?,lvl=?,exp=?,silver = silver + ? where id = ?";
 
   private static String UPDATE_USER_ATT_1 = "update xiyou_user_role set lvl=?,exp=?,silver = silver + ?,upgrade_date=now() where id = ?";
 
   private static String UPDATE_USER_ATT_POINT = "update xiyou_user_role set attpoint = attpoint-?,ap_p=ap_p+?,sp_p=sp_p+?,hp_p=hp_p+?,mp_p=mp_p+? where id = ?";
 
   private static String UPDATE_USER_SHOWIMG = "update `xiyou_user_role` set showimg = ? where id = ?";
 
   public static String UPGRADE = "update xiyou_user_role set hp=?,mp=?,exp=?,lvl=?,attpoint = attpoint + ? where id = ?";
   public static final String DESCREATE_USER_ATTPOINT = "update xiyou_user_role set attpoint = attpoint - ? where id = ?";
   public static final String INCREATE_USER_ATTPOINT = "update xiyou_user_role set attpoint = attpoint + ? where id = ?";
   public static String UPDATE_USER = "update xiyou_user_role set hp = ?,mp = ?,silver = silver+?,exp = ? where id = ?";
 
   public static String UPDATE_USER2 = "update xiyou_user_role set hp = ?,mp = ?,silver = silver+?,exp = ?,sinew=?,today_fight_c=? where id = ?";
 
   public static String CLEAR_USER_PK_FLAG = "update xiyou_user_role set pk_flag = 0 where pk_flag <= ?";
 
   public static String SET_USER_PK_FLAG = "update xiyou_user_role set pk_flag = ? where id = ?";
 
   public static String INCREATE_USER_SKILL_NUM = "update xiyou_user_role set killnum = killnum + ? where id = ?";
 
   public static String UPDATE_USER_HP = "update xiyou_user_role set hp = ? where id = ?";
   public static final String DESCREATE_USER_HP = "update xiyou_user_role set hp = hp - ? where id = ?";
   public static final String INCREATE_USER_HP = "update xiyou_user_role set hp = hp + ? where id = ?";
   public static String UPDATE_USER_MP = "update xiyou_user_role set mp = ? where id = ?";
   public static final String DESCREATE_USER_MP = "update xiyou_user_role set mp = mp - ? where id = ?";
   public static final String INCREATE_USER_MP = "update xiyou_user_role set mp = mp + ? where id = ?";
   public static String UPDATE_USER_EXP = "update xiyou_user_role set exp = ? where id = ?";
   public static final String DESCREATE_USER_EXP = "update xiyou_user_role set exp = exp - ? where id = ?";
   public static final String INCREATE_USER_EXP = "update xiyou_user_role set exp = exp + ? where id = ?";
   public static final String INCREATE_USER_HYD = "update xiyou_user_role set hyd = hyd + ? where id = ? and hyd<100 ";
   public static final String SET_USER_HYD = "update xiyou_user_role set hyd = ? where id = ? ";
   public static String UPDATE_USER_LVL = "update xiyou_user_role set lvl = ? where id = ?";
 
   public static String UPDATE_USER_HOUSE = "update `xiyou_user_role` set house = ? where id = ?";
 
   public static String UPDATE_USER_HOMEPLACE = "update `xiyou_user_role` set homeplace = ? where id = ?";
   public static final String INCREATE_USER_HONOUR = "update xiyou_user_role set honour = honour + ? where id = ?";
   public static final String DESCREATE_USER_WEIGHT = "update xiyou_user_role set weight = weight - ? where id = ?";
   public static final String INCREATE_USER_WEIGHT = "update xiyou_user_role set weight = weight + ? where id = ?";
   public static final String DESCREATE_SILVER = "update xiyou_user_role set silver = silver-? where id = ?";
   public static final String INCREATE_SILVER = "update xiyou_user_role set silver = silver+? where id = ?";
   public static final String DESCREATE_GOLD = "update xiyou_user_role set gold = gold-? where id = ?";
   public static final String INCREATE_GOLD = "update xiyou_user_role set gold = gold+? where id = ?";
   public static String UPDATE_USER_DEFAULT_TACTICS_ATT = "update xiyou_user_role set default_att_tactics = ? where user_id = ?";
 
   public static String UPDATE_USER_DEFAULT_TACTICS_REC = "update xiyou_user_role set default_rec_tactics = ? where user_id = ?";
   private static final String SELECT_MY_ALL_ONLINE_FRIEND_COUNT = "select count(b.user_id) from `xiyou_user_friend` as a,xiyou_user as b where a.user_id = ? and a.state = 1 and a.friend_id = b.user_id and b.online = 1";
   private static String USER_ID_LOGIN = "select * from user where id = ? and password = ?";
 
   private static String USER_PHONE_LOGIN = "select * from user where phone = ? and password = ?";
 
   private static String SELECT_PLAYER_BEAN = "select * from user where id = ?";
 
   private static String SELECT_PLAYER_CREATION_DATE = "select creation_date from user where id = ?";
   private static final String SELECT_PLAYERBEAN_BY_SID = "SELECT b.* FROM  user_session as a,user as b where sid = ? and a.userid = b.id";
   private static final String SELECT_SID = "select sid from user_session where userid = ?";
   private static final String INSERT_SESSION = "insert into user_session(userid,sid,creation_date)values(?,?,now())";
   private static final String UPDATE_SESSION = "update user_session set sid = ? where userid = ?";
   private static final String DELETE_SESSION = "delete from user_session where userid = ?";
   private static final String UPDATE_LAST_INFO = "update user set last_loggon = ?,last_offline=? where id = ?";
   private static final String UPDATE_USER_CID = "update user set cid = ? where id = ?";
   private static final String UPDATE_ROLE_DEFAULT_ATTACK_TYPE = "update xiyou_user_role set default_attack_type = ? where id = ?";
   private static String OLD_USER_PHONE_LOGIN = "select * from old_user where phone = ? and password = ?";
 
   public static String OLD_SELECT_USER_ALL_ROLE = "select * from old_xiyou_user_role where user_id = ?";
 
   public static String UPDATE_BC_STATE = "update old_user set bcstate = 1,bcroleid = ?,bcmoney=? where id = ?";
   private static final String INSERT_DL_USER = "insert into user(dluserid,dlusername,cid,creation_date)values(?,?,?,now())";
   private static final String SELECT_DL_USER = "select * from user where dluserid = ?";
   private static final String SELECT_DL_USERNAME = "select dlusername from user as a,xiyou_user_role as b where b.id = ? and b.user_id = a.id";
   private static final String SELECT_MERCHANT_USER = "select * from user where merchant_user = ? ";
   private static final String INSERT_MERCHANT_USER = "insert into user(merchant_user,cid,mem,creation_date,ip)values(?,?,?,now(),?)";
   public static String UPDATE_ROLE_DEFAULT_HP_GOODS = "update xiyou_user_role set default_hp_goods = ? where id = ?";
 
   public static String UPDATE_ROLE_DEFAULT_MP_GOODS = "update xiyou_user_role set default_mp_goods = ? where id = ?";
   private static final String SELECT_MERCHANT_USER_BY_CID = "select * from user where merchant_user = ? and cid= ? ";
   public static String SELECT_ALL_LOCKUSER_FOR_SKY = "select c.merchant_user as id,a.lockdate as time,a.lockinfo as info from xiyou_lockuser as a,xiyou_user_role as b,user as c where a.lockroleid=b.id and b.user_id=c.id and a.type=1 and a.state=0 and a.lockdate>'2019-01-01 00:00:00'";
 
   public static String INSERT_LOCKUSER = "insert into xiyou_lockuser(oplockroleid,lockroleid,type,lockminute,lockdate,lockinfo)values(?,?,?,?,now(),?)";
 
   public static String SELECT_LOCKUSER = "select * from xiyou_lockuser where lockroleid = ? and state = ?";
 
   public static String UPDATE_LOCKUSER_STATE = "update xiyou_lockuser set state = 1,opunlockroleid=?,unlockdate=now(),unlockinfo=? where id = ? and (unix_timestamp()-unix_timestamp(lockdate))>10";
 
   public static String UPDATE_ALL_LOCKUSER_STATE = "update xiyou_lockuser set state = 1 where lockminute <> -1 and (unix_timestamp()-unix_timestamp(lockdate)) > (lockminute*60)";
 
   public static String SELECT_ALL_TIMEEND_LOCKUSER = "select * from xiyou_lockuser where state = 0 and lockminute <> -1 and (unix_timestamp()-unix_timestamp(lockdate)) > (lockminute*60)";
 
   public static String UPDATE_LOCKUSER = "update xiyou_lockuser set lockminute = ? where lockroleid = ? and state = 0 and type = ?";
   private static final String SELECT_MERCHANT_ID_BYID = "select merchant_user from user as a,xiyou_user_role as b where b.id = ? and b.user_id = a.id";
   private static final String SELECT_DLUSERNAME_BY_ID = "select dlusername from user where id = ?";
   public static final String INSERT_USER_BANK = "insert into user_bank(userid,gold)values(?,?)";
   public static final String INCREATE_USER_BANK_GOLD = "update user_bank set gold = gold + ? where userid = ?";
   public static final String DESCREATE_USER_BANK_GOLD = "update user_bank set gold = gold - ? where userid = ?";
   public static final String INSERT_ZLPYA_LOGS = "insert into user_zlpay_log(orderid,userid,money,creation_date)values(?,?,?,now())";
   public static final String INSERT_HDPYA_LOGS = "insert into user_hdpay_log(orderid,userid,money,creation_date)values(?,?,?,now())";
   public static final String INSERT_OKPAY_LOGS = "insert into user_okpay_log(okbillid1,okbillid2,userid,oknum,creation_date)values(?,?,?,?,now())";
   public static final String INSERT_HDSMS_LOGS = "insert into user_hdsms_log(orderid,mobile,userid,money,creation_date)values(?,?,?,?,now())";
   public static final String INSERT_HDWAPPAY_LOGS = "insert into user_hdwappay_log(orderid,userid,money,creation_date)values(?,?,?,now())";
   public static final String INSERT_MOTONG_PYA_LOGS = "insert into user_motongpay_log(orderid,userid,paytype,money,creation_date)values(?,?,?,?,now())";
   public static final String INSERT_SNOWFISH_SMSPAY_LOGS = "insert into snowfish_sms_logs(orderid,roleid,mobile,creation_date)values(?,?,?,now())";
   public static final String INSERT_BANK_LOGS = "insert into user_bank_log(userid,num,acttype,creation_date)values(?,?,?,now())";
   public static final String SELECT_BANK_BY_UID = "select * from user_bank where userid = ?";
   public static final String INSERT_POINT_LOGS = "insert into xiyou_point_logs values(?,?,?,?,now())";
   public static final String UPDATE_ROLE_ATT = "update xiyou_user_role set hp_p=hp_p-?,mp_p=mp_p-?,ap_p=ap_p-?,sp_p=sp_p-?,attpoint=attpoint+? where id=?";
   public static final String INSERT_UPGRADE_LOGS = "insert into user_upgrade_logs(roleid,curgrade,curexp,upgrade,upexp,uptype,attpoint,alreadyUp,creation_date)values(?,?,?,?,?,?,?,?,now())";
   public static final String SELECT_UPGRADE_LOGS = "select * from user_upgrade_logs where roleid = ? and upgrade = ?";
   public static final String SELECT_MAX_UPGRADE_LOGS = "select max(upgrade)as max_lvl from user_upgrade_logs where roleid = ?";
   public static final String UPDATE_ROLE_DISTINCTION = "update xiyou_user_role set distinction=? where id=?";
   public static final String SELECT_ROLES_DISTINCTIONSTANDARD = "select distinction from xiyou_user_distinction";
   public static final String UPDATE_ROLES_DISTINCTIONSTANDARD = "update xiyou_user_distinction set distinction=?";
   public static final String SELECT_ALLROLE = "select id,lvl from xiyou_user_role where lvl >= ?";
   public static final String SELECT_USER_SETTING = "select * from xiyou_player_setting where role_id = ?";
   public static final String INSERT_USER_SETTING = "insert into xiyou_player_setting(role_id,showimgmode,fightshowmode,menu_itme1,menu_itme2,menu_itme3)values(?,?,?,?,?,?)";
   public static final String UPDATE_SHOWIMGMODE = "update xiyou_player_setting set showimgmode = ? where role_id = ?";
   public static final String UPDATE_SHOWHELPMODE = "update xiyou_player_setting set showhelpmode = ? where role_id = ?";
   public static final String UPDATE_RECV_STRANGER_MESS = "update xiyou_player_setting set rec_stranger_mess = ? where role_id = ?";
   public static final String UPDATE_FIGHTSHOWMODE = "update xiyou_player_setting set fightshowmode = ? where role_id = ?";
   public static final String UPDATE_MENU_ITEM = "update xiyou_player_setting set menu_itme1 = ?,menu_itme2=? where role_id = ?";
   public static final String SELECT_USER_LVL_ATTPOINT = "SELECT (hp_p+mp_p+ap_p+sp_p+attpoint) - ?  FROM `xiyou_user_role` where id = ?";
   public static final String UPDATE_CLEAR_70UP_P_COUNT = "update xiyou_user_role set p_pay_count=0 where lvl>=70 and p_role>0 and p_pay_count>0 ";
   public static final String INSERT_USER_BLACKLIST = "insert into `xiyou_user_blacklist`(role_id,black_id)values(?,?)";
   public static final String SELECT_USER_BLACKLIST = "select * from xiyou_user_blacklist where role_id = ?";
   public static final String DELETE_USER_BLACK = "delete from xiyou_user_blacklist where role_id = ? and black_id = ?";
   public static final String DELETE_UPGRADE_LOGS = "delete from user_upgrade_logs where roleid = ?";
   public static final String DESCREATE_BALANCEGOLD = "update xiyou_bank_account_gold set gold = gold-? where user_id = ?";
   public static final String DESCREATE_BALANCESILVER = "update xiyou_bank_account set balance = balance-? where user_id = ?";
   private static final String SELECT_ALL_LOCKUSER = "select * from xiyou_lockuser order by lockdate desc limit ?,15";
   private static final String SELECT_LOCKUSER_BY_ROLEID = "select * from xiyou_lockuser where lockroleid = ?";
   public static final String INCREATE_SINEW = "update xiyou_user_role set sinew = sinew+? where id = ?";
   public static final String DESCREATE_SINEW = "update xiyou_user_role set sinew = sinew-? where id = ?";
   private static final String INSERT_BIRTHDAY_LOG = "insert into `xiyou_birthday_logs`(roleid,birthday,changed_birthday,changed_time)values(?,?,?,now())";
   private static final String MODIFY_USER_POINT = "update xiyou_user_role set attpoint = attpoint + ? ,hp_p = hp_p + ?,mp_p = mp_p + ?,ap_p = ap_p + ?,sp_p = sp_p + ? where id = ?";
   public static String INSERT_USER_TEMP = "insert into user_temp(id,ip,last_loggon) values(?,?,now())";
   public static String UPDATE_USER_TEMP = "update user_temp set ip = ?,last_loggon = now() where id = ?";
 
   public static String SELECT_USER_TEMP_BY_ID = "select * from user_temp where id = ?";
 
   public static String SELECT_USER_TEMP_IP_BY_ID = "select * from user_temp where id = ?";
 
   public static String CLEAR_USER_TEMP = "delete from user_temp where last_loggon < DATE_SUB(NOW(),INTERVAL 1 HOUR); ";
 
   public static String CLEAR_USER_TEMP_BY_ID = "delete from user_temp where id = ?";
 
   public static boolean deleteUpgradeLogs(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from user_upgrade_logs where roleid = ?");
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
 
   public static ArrayList<Integer> getPlayerBlackList(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_user_blacklist where role_id = ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("black_id")));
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
 
   public static boolean deleteUserBlack(int roleid, int blackid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_user_blacklist where role_id = ? and black_id = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, blackid);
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
 
   public static boolean insertUserBlack(int roleid, int blackid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into `xiyou_user_blacklist`(role_id,black_id)values(?,?)");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, blackid);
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
 
   public static boolean clear70UPPay_Count()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set p_pay_count=0 where lvl>=70 and p_role>0 and p_pay_count>0 ");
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
 
   public static boolean updateMenuItem(int roleid, int menu_itme1, int menu_itme2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_player_setting set menu_itme1 = ?,menu_itme2=? where role_id = ?");
       pstmt.setInt(1, menu_itme1);
       pstmt.setInt(2, menu_itme2);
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
 
   public static boolean updateFightShowMode(int roleid, int fightshowmode) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_player_setting set fightshowmode = ? where role_id = ?");
       pstmt.setInt(1, fightshowmode);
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
 
   public static boolean updateRecvStrangerMess(int roleid, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_player_setting set rec_stranger_mess = ? where role_id = ?");
       pstmt.setInt(1, state);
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
 
   public static boolean updateShowImgMode(int roleid, int showimgmode) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_player_setting set showimgmode = ? where role_id = ?");
       pstmt.setInt(1, showimgmode);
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
 
   public static boolean updateShowHelpMode(int roleid, int showhelpmode)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_player_setting set showhelpmode = ? where role_id = ?");
       pstmt.setInt(1, showhelpmode);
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
 
   public static boolean insertUserSetting(int roleid, int showimgmode, int fightshowmode, int menu_itme1, int menu_itme2, int menu_itme3)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_player_setting(role_id,showimgmode,fightshowmode,menu_itme1,menu_itme2,menu_itme3)values(?,?,?,?,?,?)");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, showimgmode);
       pstmt.setInt(3, fightshowmode);
       pstmt.setInt(4, menu_itme1);
       pstmt.setInt(5, menu_itme2);
       pstmt.setInt(6, menu_itme3);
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
 
   public static UserSetting getUserSetting(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserSetting bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_player_setting where role_id = ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new UserSetting();
         bean.setFightshowmode(rs.getInt("fightshowmode"));
         bean.setShowimgmode(rs.getInt("showimgmode"));
         bean.setShowhelpmode(rs.getInt("showhelpmode"));
 
         bean.setMenu_item1(rs.getInt("menu_itme1"));
         bean.setMenu_item2(rs.getInt("menu_itme2"));
         bean.setMenu_item3(rs.getInt("menu_itme3"));
 
         bean.setRecv_stranger_mess(rs.getInt("rec_stranger_mess"));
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
 
   public static ArrayList<UserRole> getAllRolesDAO(int standard) {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select id,lvl from xiyou_user_role where lvl >= ?");
       ps.setInt(1, standard);
       rs = ps.executeQuery();
       while (rs.next()) {
         UserRole bean = new UserRole();
         bean.setId(rs.getInt(1));
         bean.setLvl(rs.getInt(2));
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
 
   public static boolean playerAlreadyUpgradeLvl(int roleid, int lvl) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from user_upgrade_logs where roleid = ? and upgrade = ?");
       ps.setInt(1, roleid);
       ps.setInt(2, lvl);
       rs = ps.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
       e.printStackTrace();
       return true;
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
     return false;
   }
 
   public static int playerMaxUpgradeLvl(int roleid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select max(upgrade)as max_lvl from user_upgrade_logs where roleid = ?");
       ps.setInt(1, roleid);
       rs = ps.executeQuery();
       if (rs.next())
         return rs.getInt("max_lvl");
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
     catch (Exception localException12)
     {
     }
     return 0;
   }
 
   public static void updateDistinctionStandardDAO(int distinction)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_user_distinction set distinction=?");
       ps.setInt(1, distinction);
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
   }
 
   public static int getDistinctionStandardDAO() {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int standard = 150;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select distinction from xiyou_user_distinction");
       rs = ps.executeQuery();
       if (rs.next())
         standard = rs.getInt("distinction");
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
       }
       catch (Exception localException6) {
       }
     }
     return standard;
   }
 
   public static void redistributionDAO(int roleid, int hp_p, int mp_p, int ap_p, int sp_p, int att)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_user_role set hp_p=hp_p-?,mp_p=mp_p-?,ap_p=ap_p-?,sp_p=sp_p-?,attpoint=attpoint+? where id=?");
       ps.setInt(1, hp_p);
       ps.setInt(2, mp_p);
       ps.setInt(3, ap_p);
       ps.setInt(4, sp_p);
       ps.setInt(5, att);
       ps.setInt(6, roleid);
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
       catch (Exception localException4) {
       }
     }
   }
 
   public static boolean insertPointLogs(int roleid, int cache_point, int db_point, int assignPoint) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_point_logs values(?,?,?,?,now())");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, cache_point);
       pstmt.setInt(3, db_point);
       pstmt.setInt(4, assignPoint);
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
 
   public static int getUserBankMoney(int uid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int money = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from user_bank where userid = ?");
       pstmt.setInt(1, uid);
       rs = pstmt.executeQuery();
       if (rs.next())
         money = rs.getInt("gold");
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
     return money;
   }
 
   public static boolean insertBankLogs(int userid, int money, int acttype) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user_bank_log(userid,num,acttype,creation_date)values(?,?,?,now())");
       pstmt.setInt(1, userid);
       pstmt.setInt(2, money);
       pstmt.setInt(3, acttype);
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
 
   public static boolean descreateUserBankGold(int userid, int gold) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update user_bank set gold = gold - ? where userid = ?");
       pstmt.setInt(1, gold);
       pstmt.setInt(2, userid);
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
 
   public static boolean increateUserBankGold(int userid, int gold) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update user_bank set gold = gold + ? where userid = ?");
       pstmt.setInt(1, gold);
       pstmt.setInt(2, userid);
       int id = pstmt.executeUpdate();
       if (id > 0) {
         return true;
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return true;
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
 
   public static boolean insertUpgradeLogs(int roleid, int curgrade, int curexp, int upgrade, int upexp, int uptype, int attpoint, int alreadyUp)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user_upgrade_logs(roleid,curgrade,curexp,upgrade,upexp,uptype,attpoint,alreadyUp,creation_date)values(?,?,?,?,?,?,?,?,now())");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, curgrade);
       pstmt.setInt(3, curexp);
       pstmt.setInt(4, upgrade);
       pstmt.setInt(5, upexp);
       pstmt.setInt(6, uptype);
       pstmt.setInt(7, attpoint);
       pstmt.setInt(8, alreadyUp);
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
 
   public static boolean insertSnowFishSmspay(String orderid, int roleid, String mobile) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into snowfish_sms_logs(orderid,roleid,mobile,creation_date)values(?,?,?,now())");
       pstmt.setString(1, orderid);
       pstmt.setInt(2, roleid);
       pstmt.setString(3, mobile);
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
 
   public static boolean insertUserMoTongpay(String orderid, int userid, int paytype, int money) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user_motongpay_log(orderid,userid,paytype,money,creation_date)values(?,?,?,?,now())");
       pstmt.setString(1, orderid);
       pstmt.setInt(2, userid);
       pstmt.setInt(3, paytype);
       pstmt.setInt(4, money);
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
 
   public static boolean insertOKpay(String okbillid1, String okbillid2, int userid, int oknum)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user_okpay_log(okbillid1,okbillid2,userid,oknum,creation_date)values(?,?,?,?,now())");
       pstmt.setString(1, okbillid1);
       pstmt.setString(2, okbillid2);
       pstmt.setInt(3, userid);
       pstmt.setInt(4, oknum);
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
 
   public static boolean insertUserHdpay(String orderid, int userid, int money) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user_hdpay_log(orderid,userid,money,creation_date)values(?,?,?,now())");
       pstmt.setString(1, orderid);
       pstmt.setInt(2, userid);
       pstmt.setInt(3, money);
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
 
   public static boolean insertUserHdsms(String orderid, String mobile, int userid, int money) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user_hdsms_log(orderid,mobile,userid,money,creation_date)values(?,?,?,?,now())");
       pstmt.setString(1, orderid);
       pstmt.setString(2, mobile);
       pstmt.setInt(3, userid);
       pstmt.setInt(4, money);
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
 
   public static boolean insertUserHdwappay(String orderid, int userid, int money) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user_hdwappay_log(orderid,userid,money,creation_date)values(?,?,?,now())");
       pstmt.setString(1, orderid);
       pstmt.setInt(2, userid);
       pstmt.setInt(3, money);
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
 
   public static boolean insertUserZLpay(String orderid, int userid, int money) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user_zlpay_log(orderid,userid,money,creation_date)values(?,?,?,now())");
       pstmt.setString(1, orderid);
       pstmt.setInt(2, userid);
       pstmt.setInt(3, money);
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
 
   public static boolean insertUserBank(int userid, int gold) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user_bank(userid,gold)values(?,?)");
       pstmt.setInt(1, userid);
       pstmt.setInt(2, gold);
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
 
   public static boolean insertMerchantUser(String username, int cid, int active, String ip)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user(merchant_user,cid,mem,creation_date,ip)values(?,?,?,now(),?)");
       pstmt.setString(1, username);
       pstmt.setInt(2, cid);
       pstmt.setInt(3, active);
       pstmt.setString(4, ip);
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
 
   public static boolean updateMerchantUserMem(int mem, int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update user set mem = ? where id=?");
       pstmt.setInt(1, mem);
       pstmt.setInt(2, userid);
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
 
   public static boolean insertuserUCsid(UC_date date, int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into uc_user_sid(user_id,uc_id,uc_sid) values(?,?,?)");
       pstmt.setInt(1, userid);
       pstmt.setInt(2, date.getUcid());
       pstmt.setString(3, date.getUc_sid());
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
 
   public static boolean updateuserUCsid(UC_date date, int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update  uc_user_sid set uc_sid=? where user_id=? and uc_id=?");
       pstmt.setString(1, date.getUc_sid());
       pstmt.setInt(2, userid);
       pstmt.setInt(3, date.getUcid());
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
 
   public static UC_date selectUCsid(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UC_date uc = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("select * from uc_user_sid where user_id=? ");
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         uc = new UC_date();
         uc.setUcid(rs.getInt("uc_id"));
         uc.setUc_sid(rs.getString("uc_sid"));
         return uc;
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
 
   public static boolean insertMerchantUserForJava(String username, int cid, int mem)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user(merchant_user,cid,mem,creation_date,ip)values(?,?,?,now(),?)");
       pstmt.setString(1, username);
       pstmt.setInt(2, cid);
       pstmt.setInt(3, mem);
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
 
   public static UserBean merchantUserLogic(String userid, int cid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserBean ub = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from user where merchant_user = ? ");
       pstmt.setString(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         ub = new UserBean();
         ub.setId(rs.getInt("id"));
         ub.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         ub.setSex(rs.getInt("sex"));
         ub.setAge(rs.getInt("age"));
         ub.setPass(rs.getString("password"));
         ub.setPhone(rs.getString("phone"));
         ub.setV1(rs.getInt("active"));
         ub.setJf(rs.getInt("jf"));
         ub.setV2(rs.getInt("cid"));
         ub.setV3(rs.getInt("ff_state"));
         ub.setGrade(rs.getInt("grade"));
         ub.setIcon(rs.getString("icon"));
         ub.setInfo(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("intro")));
         ub.setLast_action(rs.getString("last_loggon"));
         ub.setMerchant_user(rs.getString("merchant_user"));
       }
     } catch (Exception e) {
       e.printStackTrace();
       ub = new UserBean();
       ub.setId(-9);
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
     return ub;
   }
 
   public static int getUserIdFromMainServerByMerchantUser(String merchantUser, int cid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from user where merchant_user = ? ");
       pstmt.setString(1, merchantUser);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getInt("id");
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
 
   public static ArrayList<LockRoleBean> getLockTimeEnd() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ALL_TIMEEND_LOCKUSER);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         LockRoleBean bean = new LockRoleBean();
         bean.setId(rs.getInt("id"));
         bean.setLockroleid(rs.getInt("lockroleid"));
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
 
   public static boolean updateLockUserMinute(int roleid, int type, int minute) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_LOCKUSER);
       pstmt.setInt(1, minute);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, type);
       int a = pstmt.executeUpdate();
       if (a > 0)
         return true;
     }
     catch (Exception e) {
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
     return false;
   }
 
   public static boolean updateLockState(int gm_id, int id, String unlockinfo) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_LOCKUSER_STATE);
       pstmt.setInt(1, gm_id);
       pstmt.setString(2, Tools.getString_gbk_to_iso(unlockinfo));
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
 
   public static boolean updateLockState() {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_ALL_LOCKUSER_STATE);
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
 
   public static ArrayList<LockRoleBean> getLockRoleBean(int lockroleid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_LOCKUSER);
       pstmt.setInt(1, lockroleid);
       pstmt.setInt(2, state);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         LockRoleBean bean = new LockRoleBean();
         bean.setId(rs.getInt("id"));
         bean.setLockdate(rs.getTimestamp("lockdate"));
         bean.setLockinfo(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("lockinfo")));
         bean.setLockroleid(rs.getInt("lockroleid"));
         bean.setOplockroleid(rs.getInt("oplockroleid"));
         bean.setOpunlockroleid(rs.getInt("opunlockroleid"));
         bean.setState(rs.getInt("state"));
         bean.setTime(rs.getInt("lockminute"));
         bean.setType(rs.getInt("type"));
         bean.setUnlockdate(rs.getTimestamp("unlockdate"));
         bean.setUnlockinfo(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("unlockinfo")));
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
 
   public static boolean insertLockUser(int oplockroleid, int lockroleid, int type, int time, String lockinfo)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_LOCKUSER);
       pstmt.setInt(1, oplockroleid);
       pstmt.setInt(2, lockroleid);
       pstmt.setInt(3, type);
       pstmt.setInt(4, time);
       pstmt.setString(5, Tools.getString_gbk_to_iso(lockinfo));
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
 
   public static boolean updateRoleDefaultHpGoods(int roleid, int gid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_ROLE_DEFAULT_HP_GOODS);
       pstmt.setInt(1, gid);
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
 
   public static boolean updateRoleDefaultMpGoods(int roleid, int gid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_ROLE_DEFAULT_MP_GOODS);
       pstmt.setInt(1, gid);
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
 
   public static String getDlUsernameFrom186(int roleid) {
     String merchantUser = getMerchantUserByRoleid(roleid);
     if ((merchantUser != null) && (merchantUser.length() > 0)) {
       Connection con = null;
       PreparedStatement pstmt = null;
       ResultSet rs = null;
       try {
         con = 
           DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
         pstmt = con.prepareStatement("select dlusername from user where id = ?");
         pstmt.setInt(1, Tools.getInt(merchantUser));
         rs = pstmt.executeQuery();
         if (rs.next())
           return Tools.getString_ISO_8859_1_to_gbk(rs.getString(1));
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
     }
     return "";
   }
 
   public static String getMerchantUserByRoleid(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select merchant_user from user as a,xiyou_user_role as b where b.id = ? and b.user_id = a.id");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getString(1);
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
     return "";
   }
 
   public static boolean inCreateRoleHpMp(int user_id, int hp, int mp) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set mp = mp + ?,hp = hp + ? where id = ?");
       pstmt.setInt(1, mp);
       pstmt.setInt(2, hp);
       pstmt.setInt(3, user_id);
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
 
   public static String getDlUsername(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select dlusername from user as a,xiyou_user_role as b where b.id = ? and b.user_id = a.id");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return Tools.getString_ISO_8859_1_to_gbk(rs.getString(1));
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
     return "";
   }
 
   public static boolean insertDLUser(int dluserid, String username) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user(dluserid,dlusername,cid,creation_date)values(?,?,?,now())");
       pstmt.setInt(1, dluserid);
       pstmt.setString(2, username);
       pstmt.setInt(3, 5);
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
 
   public static boolean update186UserffState2for1(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("update user set ff_state = 1 where id = ? and ff_state = 2");
       pstmt.setInt(1, userid);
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
 
   public static boolean update186UserffState0for2(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("update user set ff_state = 2 where id = ? and ff_state = 0");
       pstmt.setInt(1, userid);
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
 
   public static boolean updateUserffState(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_USER_FF_STATE);
       pstmt.setInt(1, userid);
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
 
   public static boolean updateBCstate(int userid, int bcroleid, int bcmoney) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_BC_STATE);
       pstmt.setInt(1, bcroleid);
       pstmt.setInt(2, bcmoney);
       pstmt.setInt(3, userid);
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
 
   public static boolean updateUserDefaultAttackType(int userid, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set default_attack_type = ? where id = ?");
       pstmt.setInt(1, type);
       pstmt.setInt(2, userid);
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
 
   public static boolean updateUserCid(int userid, int cid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update user set cid = ? where id = ?");
       pstmt.setInt(1, cid);
       pstmt.setInt(2, userid);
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
 
   public static boolean updateUserLastTime(int userid, String logon, String offline)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update user set last_loggon = ?,last_offline=? where id = ?");
       pstmt.setString(1, logon);
       pstmt.setString(2, offline);
       pstmt.setInt(3, userid);
       int a = pstmt.executeUpdate();
       if (a > 0)
         return true;
     }
     catch (Exception e) {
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
     return false;
   }
 
   public static UserBean getUserBeanByIdFrom186(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserBean ub = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_BEAN);
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         ub = new UserBean();
         ub.setId(rs.getInt("id"));
         ub.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         ub.setSex(rs.getInt("sex"));
         ub.setAge(rs.getInt("age"));
         ub.setPass(rs.getString("password"));
         ub.setPhone(rs.getString("phone"));
         ub.setV1(rs.getInt("active"));
         ub.setJf(rs.getInt("jf"));
         ub.setV2(rs.getInt("cid"));
         ub.setV3(rs.getInt("ff_state"));
         ub.setGrade(rs.getInt("grade"));
         ub.setIcon(rs.getString("icon"));
         ub.setInfo(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("intro")));
         ub.setLast_action(rs.getString("last_loggon"));
         ub.setMerchant_user(rs.getString("merchant_user"));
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
     return ub;
   }
 
   public static UserBean getUserBeanByMerFrom186(int id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserBean ub = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("select * from user where merchant_user = ?");
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         ub = new UserBean();
         ub.setId(rs.getInt("id"));
         ub.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         ub.setSex(rs.getInt("sex"));
         ub.setAge(rs.getInt("age"));
         ub.setPass(rs.getString("password"));
         ub.setPhone(rs.getString("phone"));
         ub.setV1(rs.getInt("active"));
         ub.setJf(rs.getInt("jf"));
         ub.setV2(rs.getInt("cid"));
         ub.setV3(rs.getInt("ff_state"));
         ub.setGrade(rs.getInt("grade"));
         ub.setIcon(rs.getString("icon"));
         ub.setInfo(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("intro")));
         ub.setLast_action(rs.getString("last_loggon"));
         ub.setMerchant_user(rs.getString("merchant_user"));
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
     return ub;
   }
 
   public static String getUserLoginTime(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_CREATION_DATE);
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getString(1);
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
     return "";
   }
 
   public static UserBean userLogic(String phone, String pass) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserBean ub = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(USER_PHONE_LOGIN);
       pstmt.setString(1, phone);
       pstmt.setString(2, pass);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         ub = new UserBean();
         ub.setId(rs.getInt("id"));
         ub.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         ub.setSex(rs.getInt("sex"));
         ub.setAge(rs.getInt("age"));
         ub.setPass(rs.getString("password"));
         ub.setPhone(rs.getString("phone"));
         ub.setV1(rs.getInt("active"));
         ub.setJf(rs.getInt("jf"));
         ub.setV2(rs.getInt("cid"));
         ub.setV3(rs.getInt("ff_state"));
         ub.setGrade(rs.getInt("grade"));
         ub.setIcon(rs.getString("icon"));
         ub.setInfo(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("intro")));
         ub.setLast_action(rs.getString("last_loggon"));
         ub.setMerchant_user(rs.getString("merchant_user"));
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
     return ub;
   }
 
   public static String getDlUserNameById(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_BEAN);
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next())
         return Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("dlusername"));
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
     return "";
   }
 
   public static UserBean userDlLogic(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserBean ub = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from user where dluserid = ?");
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         ub = new UserBean();
         ub.setId(rs.getInt("id"));
         ub.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         ub.setSex(rs.getInt("sex"));
         ub.setAge(rs.getInt("age"));
         ub.setPass(rs.getString("password"));
         ub.setPhone(rs.getString("phone"));
         ub.setV1(rs.getInt("active"));
         ub.setJf(rs.getInt("jf"));
         ub.setV2(rs.getInt("cid"));
         ub.setV3(rs.getInt("ff_state"));
         ub.setGrade(rs.getInt("grade"));
         ub.setIcon(rs.getString("icon"));
         ub.setInfo(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("intro")));
         ub.setLast_action(rs.getString("last_loggon"));
         ub.setMerchant_user(rs.getString("merchant_user"));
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
     return ub;
   }
 
   public static UserBean NCUserLogic(String phone, String pass)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserBean ub = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(OLD_USER_PHONE_LOGIN);
       pstmt.setString(1, phone);
       pstmt.setString(2, pass);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         ub = new UserBean();
         ub.setId(rs.getInt("id"));
         ub.setV1(rs.getInt("bcstate"));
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
     return ub;
   }
 
   public static boolean deleteSid(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from user_session where userid = ?");
       pstmt.setInt(1, userid);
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
 
   public static boolean updateSid(int userid, String sid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update user_session set sid = ? where userid = ?");
       pstmt.setString(1, sid);
       pstmt.setInt(2, userid);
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
 
   public static boolean insertSession(int userid, String sid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user_session(userid,sid,creation_date)values(?,?,now())");
       pstmt.setInt(1, userid);
       pstmt.setString(2, sid);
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
 
   public static String getSidByUserId(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String sid = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sid from user_session where userid = ?");
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next())
         sid = rs.getString("sid");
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
     return sid;
   }
 
   public static int getRoleUpLvlAttpoint(int roleid, int curLvlAttpoint) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT (hp_p+mp_p+ap_p+sp_p+attpoint) - ?  FROM `xiyou_user_role` where id = ?");
       pstmt.setInt(1, curLvlAttpoint);
       pstmt.setInt(2, roleid);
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
 
   public static String getRoleName(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select name from xiyou_user_role where id = ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return Tools.getString_ISO_8859_1_to_gbk(rs.getString(1));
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
     return "";
   }
 
   public static UserBean getUserBean(String sid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserBean ub = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT b.* FROM  user_session as a,user as b where sid = ? and a.userid = b.id");
       pstmt.setString(1, sid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         ub = new UserBean();
         ub.setId(rs.getInt("id"));
         ub.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         ub.setSex(rs.getInt("sex"));
         ub.setAge(rs.getInt("age"));
         ub.setPhone(rs.getString("phone"));
         ub.setV1(rs.getInt("active"));
         ub.setPass(rs.getString("password"));
         ub.setJf(rs.getInt("jf"));
         ub.setGrade(rs.getInt("grade"));
         ub.setV2(rs.getInt("cid"));
         ub.setV3(rs.getInt("ff_state"));
         ub.setIcon(rs.getString("icon"));
         ub.setInfo(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("intro")));
         ub.setLast_action(rs.getString("last_loggon"));
         ub.setMerchant_user(rs.getString("merchant_user"));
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
     return ub;
   }
 
   public static int getUserLastRole(int user_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int role = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select last_role from xiyou_user where user_id = ?");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         role = rs.getInt(1);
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
     return role;
   }
 
   public static String getUserContent(int user_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String a = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select content from xiyou_user where user_id = ?");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         a = Tools.getString_ISO_8859_1_to_gbk(rs.getString(1));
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
     return a;
   }
 
   public static boolean updateUserLastInfo(int userid, int role, int online) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user set online = ?,last_role = ?,last_logon = now() where user_id = ?");
       pstmt.setInt(1, online);
       pstmt.setInt(2, role);
       pstmt.setInt(3, userid);
       int a = pstmt.executeUpdate();
       if (a > 0)
         return true;
     }
     catch (Exception e) {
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
     return false;
   }
 
   public static boolean updateRoleLastInfo(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set last_logon = now() where id = ?");
       pstmt.setInt(1, role_id);
       int a = pstmt.executeUpdate();
       if (a > 0)
         return true;
     }
     catch (Exception e) {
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
     return false;
   }
 
   public static boolean addUserActTime(int role_id, int time)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set act_time_min =act_time_min+? where id = ?");
 
       pstmt.setInt(1, time);
       pstmt.setInt(2, role_id);
 
       int a = pstmt.executeUpdate();
       if (a > 0)
         return true;
     }
     catch (Exception e) {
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
     return false;
   }
 
   public static boolean clearUserJL_Times_And_Act_time()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set act_time_min=0,jl_times=0 ");
       int a = pstmt.executeUpdate();
       if (a > 0)
         return true;
     }
     catch (Exception e) {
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
     return false;
   }
 
   public static boolean updateUserAddSub_Sinew(int role_id, int sub_Sinew)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set jl_times = 1,sub_sinew=sub_sinew+? where id = ?");
       pstmt.setInt(1, sub_Sinew);
       pstmt.setInt(2, role_id);
       int a = pstmt.executeUpdate();
 
       if (a > 0)
         return true;
     }
     catch (Exception e) {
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
     return false;
   }
 
   public static boolean updateUserJL_Times(int role_id, int jl_times)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set jl_times = ? where id = ?");
       pstmt.setInt(1, jl_times);
       pstmt.setInt(2, role_id);
       int a = pstmt.executeUpdate();
 
       if (a > 0)
         return true;
     }
     catch (Exception e) {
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
     return false;
   }
 
   public static boolean updateUserOnline_JL(int role_id, int jl_times)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set new_online_jl = ? where id = ?");
       pstmt.setInt(1, jl_times);
       pstmt.setInt(2, role_id);
       int a = pstmt.executeUpdate();
 
       if (a > 0)
         return true;
     }
     catch (Exception e) {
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
     return false;
   }
 
   public static boolean isDayFirstLogon(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select (TO_DAYS(now())-TO_DAYS(last_logon)) as d  from xiyou_user_role where id = ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         if (rs.getInt("d") != 0) {
           return true;
         }
         return false;
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       try {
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
     }
     try
     {
       rs.close();
     } catch (Exception localException13) {
     }
     try {
       pstmt.close();
     } catch (Exception localException14) {
     }
     try {
       con.close();
     }
     catch (Exception localException15) {
     }
     return false;
   }
 
   public static boolean isCreatRoleDay(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select (TO_DAYS(now())-TO_DAYS(creation_date)) as d  from xiyou_user_role where id = ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         if (rs.getInt("d") == 0) {
           return true;
         }
         return false;
       }
     }
     catch (Exception e) {
       e.printStackTrace();
     } finally {
       try {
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
     }
     try
     {
       rs.close();
     } catch (Exception localException13) {
     }
     try {
       pstmt.close();
     } catch (Exception localException14) {
     }
     try {
       con.close();
     }
     catch (Exception localException15) {
     }
     return false;
   }
 
   public static boolean updateUserContent(int userid, String content) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user set content = ? where user_id = ?");
       pstmt.setString(1, Tools.getString_gbk_to_iso(content));
       pstmt.setInt(2, userid);
       if (pstmt.executeUpdate() > 0)
         return true;
     }
     catch (Exception e) {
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
     return false;
   }
 
   public static boolean insertUserContent(int userid, String content) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_user(user_id,content,last_logon)values(?,?,now())");
       pstmt.setInt(1, userid);
       pstmt.setString(2, Tools.getString_gbk_to_iso(content));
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
 
   public static boolean insertUserLastRole(int userid, int role, int online) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_user(user_id,last_role,online,last_logon)values(?,?,?,now())");
       pstmt.setInt(1, userid);
       pstmt.setInt(2, role);
       pstmt.setInt(3, online);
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
 
   public static boolean updateUserOnlineState(int userid, int state, String ip) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user set online = ?,last_logon_ip = ? where user_id = ?");
       pstmt.setInt(1, state);
       pstmt.setString(2, ip);
       pstmt.setInt(3, userid);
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
 
   public static boolean updateALLUserOutline() {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user set online = 0");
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
 
   public static boolean in_DesCreateRoleAtt(int user_id, int value, String sql) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, value);
       pstmt.setInt(2, user_id);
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
 
   public static boolean addRoleAttPoint(int roleid, int attpoint, int ap_p, int sp_p, int hp_p, int mp_p)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_USER_ATT_POINT);
       pstmt.setInt(1, attpoint);
       pstmt.setInt(2, ap_p);
       pstmt.setInt(3, sp_p);
       pstmt.setInt(4, hp_p);
       pstmt.setInt(5, mp_p);
       pstmt.setInt(6, roleid);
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
 
   public static boolean playerUpLvl(int roleid, int attpoint, int mp, int hp, int ap_p, int sp_p, int hp_p, int mp_p, int lvl, int exp, int silver)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_USER_ATT);
       pstmt.setInt(1, attpoint);
       pstmt.setInt(2, mp);
       pstmt.setInt(3, hp);
       pstmt.setInt(4, ap_p);
       pstmt.setInt(5, sp_p);
       pstmt.setInt(6, hp_p);
       pstmt.setInt(7, mp_p);
       pstmt.setInt(8, lvl);
       pstmt.setInt(9, exp);
       pstmt.setInt(10, silver);
       pstmt.setInt(11, roleid);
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
 
   public static boolean playerUpLvl(int roleid, int lvl, int exp, int silver)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_USER_ATT_1);
       pstmt.setInt(1, lvl);
       pstmt.setInt(2, exp);
       pstmt.setInt(3, silver);
       pstmt.setInt(4, roleid);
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
 
   public static boolean clearRolePkFlag(int MIN_PK_FLAG) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(CLEAR_USER_PK_FLAG);
       pstmt.setInt(1, MIN_PK_FLAG);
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
 
   public static boolean updateRoleAtt(int role_id, int hp, int mp, int exp, int incSilver, int sinew, int today_fight_c)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_USER2);
       pstmt.setInt(1, hp);
       pstmt.setInt(2, mp);
       pstmt.setInt(3, incSilver);
       pstmt.setInt(4, exp);
 
       pstmt.setInt(5, sinew);
       pstmt.setInt(6, today_fight_c);
 
       pstmt.setInt(7, role_id);
 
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
 
   public static boolean updateRoleAtt(int role_id, int hp, int mp, int exp, int incSilver)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_USER);
       pstmt.setInt(1, hp);
       pstmt.setInt(2, mp);
       pstmt.setInt(3, incSilver);
       pstmt.setInt(4, exp);
       pstmt.setInt(5, role_id);
 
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
 
   public static boolean updateRoleAtt(int user_id, int AttV, String sql) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, AttV);
       pstmt.setInt(2, user_id);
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
 
   public static boolean updatePayCount(int user_id, int p_count)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_ADD_ROLE_PAY_COUNT);
       pstmt.setInt(1, p_count);
       pstmt.setInt(2, user_id);
 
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
 
   public static boolean updateShowImg(int user_id, int mode)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_USER_SHOWIMG);
       pstmt.setInt(1, mode);
       pstmt.setInt(2, user_id);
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
 
   public static boolean upGrade(int user_id, int hp, int itf, int xp, int grade, int inc_attpoint)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPGRADE);
       pstmt.setInt(1, hp);
       pstmt.setInt(2, itf);
       pstmt.setInt(3, xp);
       pstmt.setInt(4, grade);
       pstmt.setInt(5, inc_attpoint);
       pstmt.setInt(6, user_id);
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
 
   public static boolean updateRoleHouse(int user_id, int houseid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_USER_HOUSE);
       pstmt.setInt(1, houseid);
       pstmt.setInt(2, user_id);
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
 
   public static boolean updateRoleHomePlace(int user_id, int homeplace) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_USER_HOMEPLACE);
       pstmt.setInt(1, homeplace);
       pstmt.setInt(2, user_id);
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
 
   public static ArrayList<UserBean> searchName(String name, int begin, int length)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select user_id,name from xiyou_user_role where name like ? limit ?,?");
       pstmt.setString(1, "%" + Tools.getString_gbk_to_iso(name) + "%");
       pstmt.setInt(2, begin * length);
       pstmt.setInt(3, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserBean sb = new UserBean();
         sb.setId(rs.getInt("user_id"));
         sb.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         list.add(sb);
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
 
   public static int getOnlinFrienCount(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int a = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(b.user_id) from `xiyou_user_friend` as a,xiyou_user as b where a.user_id = ? and a.state = 1 and a.friend_id = b.user_id and b.online = 1");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         a = rs.getInt(1);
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
     return a;
   }
 
   public static int createUserRole(int user_id, String name, int role, int sex, int homeplace, int lvl, int title, int hp, int hp_p, int mp, int mp_p, int ap, int ap_p, int sp, int sp_p, int df, int weight, int attpoint, int header)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_USER_ATT);
       pstmt.setInt(1, user_id);
       pstmt.setString(2, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(3, role);
       pstmt.setInt(4, sex);
       pstmt.setInt(5, homeplace);
       pstmt.setInt(6, lvl);
       pstmt.setInt(7, title);
       pstmt.setInt(8, hp);
       pstmt.setInt(9, hp_p);
       pstmt.setInt(10, mp);
       pstmt.setInt(11, mp_p);
       pstmt.setInt(12, ap);
       pstmt.setInt(13, ap_p);
       pstmt.setInt(14, sp);
       pstmt.setInt(15, sp_p);
       pstmt.setInt(16, df);
       pstmt.setInt(17, weight);
       pstmt.setInt(18, attpoint);
       pstmt.setInt(19, header);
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
 
   public static ArrayList<UserRole> getUserAllRole(int user_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_ALL_ROLE);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserRole bean = new UserRole();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setLvl(rs.getInt("lvl"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setArm_id(rs.getInt("arm_id"));
         bean.setModeid(rs.getInt("modeid"));
         bean.setHeader(rs.getInt("header"));
         bean.setPos(rs.getInt("pos"));
         bean.setGold(rs.getInt("gold"));
         bean.setSilver(rs.getInt("silver"));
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
 
   public static int getRoleNameCount(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_ROLE_NAME);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         id = rs.getInt("id");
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
     return id;
   }
 
   public static String getRoleSearchName(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String name = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select name from xiyou_role_name where id = ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         name = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
         return name;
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
 
   public static String getUserSite(int user_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String siteName = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_ALL_ROLE_INFO);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       while (rs.next())
         siteName = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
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
     return siteName;
   }
 
   public static ArrayList<UserRole> getNCUserAllRole(int user_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(OLD_SELECT_USER_ALL_ROLE);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserRole bean = new UserRole();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setLvl(rs.getInt("lvl"));
         bean.setRoletype(rs.getInt("roletype"));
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
 
   public static ArrayList<Role> getRoleTypeList() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SLECT_ROLE_TYPE_LIST);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         Role bean = new Role();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setPic(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("pic")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("descr")));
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
 
   public static Role getRoleType(int role) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Role bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SLECT_ROLE_TYPE);
       pstmt.setInt(1, role);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new Role();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setPic(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("pic")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("descr")));
         bean.setAp(rs.getInt("ap"));
         bean.setAp_c(rs.getFloat("ap_c"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setDsl(rs.getFloat("dsl"));
         bean.setFjl(rs.getFloat("fjl"));
         bean.setFsbjl(rs.getFloat("fsbjl"));
         bean.setFzl(rs.getFloat("fzl"));
         bean.setHp(rs.getInt("hp"));
         bean.setHp_c(rs.getFloat("hp_c"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setKd(rs.getFloat("kd"));
         bean.setKfjn(rs.getFloat("kfjn"));
         bean.setKfs(rs.getFloat("kfs"));
         bean.setKrl(rs.getFloat("krl"));
         bean.setKwb(rs.getFloat("kwb"));
         bean.setKwk(rs.getFloat("kwk"));
         bean.setKwldj(rs.getFloat("kwldj"));
         bean.setKxhp(rs.getFloat("kxhp"));
         bean.setKyh(rs.getFloat("kyh"));
         bean.setKll(rs.getFloat("kll"));
         bean.setLjl(rs.getFloat("ljl"));
         bean.setMp(rs.getInt("mp"));
         bean.setMp_c(rs.getFloat("mp_c"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setMzl(rs.getFloat("mzl"));
         bean.setSp(rs.getInt("sp"));
         bean.setSp_c(rs.getFloat("sp_c"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setWlbjl(rs.getFloat("wlbjl"));
         bean.setZml(rs.getFloat("zml"));
         bean.setKss(rs.getFloat("kss"));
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
     return bean;
   }
 
   public static UserRole getUserRole(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserRole bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_ROLE_BY_ID);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new UserRole();
 
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setAttpoint(rs.getInt("attpoint"));
         bean.setBag_grid(rs.getInt("bag_grid"));
         bean.setCorps(rs.getInt("corps"));
         bean.setCortege(rs.getInt("cortege"));
         bean.setDefault_skill(rs.getInt("default_skill"));
         bean.setDefault_skill_1(rs.getInt("default_skill_1"));
         bean.setDefault_attack_type(rs.getInt("default_attack_type"));
         bean.setDefault_hp_goods(rs.getInt("default_hp_goods"));
         bean.setDefault_mp_goods(rs.getInt("default_mp_goods"));
         bean.setCreation_date(rs.getString("creation_date"));
 
         bean.setCreation_date_t(rs.getTimestamp("creation_date"));
         bean.setPassword(rs.getString("password"));
         bean.setExp(rs.getInt("exp"));
         bean.setGold(rs.getInt("gold"));
         bean.setHomeplace(rs.getInt("homeplace"));
         bean.setSpouse(rs.getInt("spouse"));
         bean.setPk_flag(rs.getInt("pk_flag"));
         bean.setSkillnum(rs.getInt("killnum"));
         bean.setHonour(rs.getInt("honour"));
         bean.setHouse(rs.getInt("house"));
         bean.setHp(rs.getInt("hp"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setId(rs.getInt("id"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setMp(rs.getInt("mp"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setTitleName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("titlename")));
         bean.setHeader(rs.getInt("header"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setSex(rs.getInt("sex"));
         bean.setShowdilog(rs.getInt("showdilog"));
         bean.setShowimg(rs.getInt("showimg"));
         bean.setSilver(rs.getInt("silver"));
 
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setTitle(rs.getInt("title"));
         bean.setUserid(rs.getInt("user_id"));
         bean.setWeight(rs.getInt("weight"));
         bean.setRelive_site(rs.getInt("relive_site"));
         bean.setHyd(rs.getInt("hyd"));
         bean.setP_role_id(rs.getInt("p_role"));
         bean.setP_pay_count(rs.getInt("p_pay_count"));
         bean.setJl_times(rs.getInt("jl_times"));
 
         bean.setDay_last_act_time(rs.getInt("act_time_min"));
         bean.setSinew(rs.getInt("sinew"));
         bean.setSub_sinew(rs.getInt("sub_sinew"));
         bean.setToday_fight_c(rs.getInt("today_fight_c"));
         bean.setToday_get_sinew(rs.getInt("today_get_sinew"));
         bean.setToday_use_tld(rs.getInt("today_use_tld"));
          bean.setToday_use_swtld(rs.getInt("today_use_swtld"));
         bean.setToday_goods(rs.getInt("today_goods"));
         bean.setMr_t_rid(rs.getInt("mr_t_rid"));
 
         bean.setCharm(rs.getInt("charm"));
 
         bean.setArm_id(rs.getInt("arm_id"));
         bean.setModeid(rs.getInt("modeid"));
         bean.setNew_online_jl(rs.getInt("new_online_jl"));
         bean.setLast_logon(rs.getString("last_logon"));
 
         bean.setBs_switch(rs.getInt("bs_switch"));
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
 
   public static UserRole getUserRole(int user_id, int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserRole bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_ROLE);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new UserRole();
 
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setAttpoint(rs.getInt("attpoint"));
         bean.setBag_grid(rs.getInt("bag_grid"));
         bean.setCorps(rs.getInt("corps"));
         bean.setCortege(rs.getInt("cortege"));
         bean.setDefault_skill(rs.getInt("default_skill"));
         bean.setDefault_attack_type(rs.getInt("default_attack_type"));
         bean.setDefault_hp_goods(rs.getInt("default_hp_goods"));
         bean.setDefault_mp_goods(rs.getInt("default_mp_goods"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setExp(rs.getInt("exp"));
         bean.setGold(rs.getInt("gold"));
         bean.setHomeplace(rs.getInt("homeplace"));
         bean.setSpouse(rs.getInt("spouse"));
         bean.setHonour(rs.getInt("honour"));
         bean.setHouse(rs.getInt("house"));
         bean.setHp(rs.getInt("hp"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setId(rs.getInt("id"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setMp(rs.getInt("mp"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setTitleName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("titlename")));
         bean.setHeader(rs.getInt("header"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setSex(rs.getInt("sex"));
         bean.setShowdilog(rs.getInt("showdilog"));
         bean.setShowimg(rs.getInt("showimg"));
         bean.setSilver(rs.getInt("silver"));
         bean.setPk_flag(rs.getInt("pk_flag"));
 
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setTitle(rs.getInt("title"));
         bean.setUserid(rs.getInt("user_id"));
         bean.setWeight(rs.getInt("weight"));
         bean.setRelive_site(rs.getInt("relive_site"));
 
         bean.setDay_last_act_time(rs.getInt("act_time_min"));
         bean.setJl_times(rs.getInt("jl_times"));
 
         bean.setHyd(rs.getInt("hyd"));
 
         bean.setP_role_id(rs.getInt("p_role"));
         bean.setP_pay_count(rs.getInt("p_pay_count"));
         bean.setX(rs.getInt("x"));
         bean.setY(rs.getInt("y"));
 
         bean.setKillnum(rs.getInt("killnum"));
 
         bean.setArm_id(rs.getInt("arm_id"));
         bean.setModeid(rs.getInt("modeid"));
         bean.setSinew(rs.getInt("sinew"));
         bean.setSub_sinew(rs.getInt("sub_sinew"));
         bean.setToday_fight_c(rs.getInt("today_fight_c"));
         bean.setToday_get_sinew(rs.getInt("today_get_sinew"));
         bean.setToday_use_tld(rs.getInt("today_use_tld"));
		 bean.setToday_use_swtld(rs.getInt("today_use_swtld"));
         bean.setMr_t_rid(rs.getInt("mr_t_rid"));
         bean.setPower(rs.getInt("power"));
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
 
   public static void day_sinew()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set sub_sinew=sub_sinew+lvl/2 ,jl_times=-1 where DAYOFWEEK(now()) <> 2 and lvl>=15 and today_get_sinew=0 ");
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("update xiyou_user_role set today_fight_c=0,today_use_tld=0,today_use_swtld=0,today_get_sinew=0,act_time_min=0,today_goods=0 ");
       pstmt.executeUpdate();
 
       pstmt.close();
       pstmt = con.prepareStatement("update xiyou_user_role set jl_times=0 where jl_times>0");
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
 
   public static void week_sinew()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set sinew=0,sub_sinew=0");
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
 
   public static int do_get_sinew(int roleid, int sub_sinew, int add_sub_s)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set sinew=sinew+?,sub_sinew=0,today_get_sinew=? where id=?");
       pstmt.setInt(1, add_sub_s);
       pstmt.setInt(2, sub_sinew);
       pstmt.setInt(3, roleid);
       pstmt.executeUpdate();
 
       return 1;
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
 
   public static int do_add_sinew(int roleid, int add_sub_s)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set sinew=sinew+? where id=?");
       pstmt.setInt(1, add_sub_s);
       pstmt.setInt(2, roleid);
       pstmt.executeUpdate();
 
       return 1;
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
 
   public static int addRole_use_tlz(int roleid, int add_s)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set sinew=sinew+?,today_use_tld=today_use_tld+1 where id=?");
       pstmt.setInt(1, add_s);
       pstmt.setInt(2, roleid);
       pstmt.executeUpdate();
       return 1;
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
   public static int addRole_use_swtlz(int roleid, int add_s)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set sinew=sinew+?,today_use_swtld=today_use_swtld+1 where id=?");
       pstmt.setInt(1, add_s);
       pstmt.setInt(2, roleid);
       pstmt.executeUpdate();
       return 1;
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
 
   public static int addRole_use_tlz_not_tld(int roleid, int add_s)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set sinew=sinew+? where id=?");
       pstmt.setInt(1, add_s);
       pstmt.setInt(2, roleid);
       pstmt.executeUpdate();
       return 1;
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
 
   public static int addRole_today_goods(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set today_goods=today_goods+1 where id=?");
       pstmt.setInt(1, roleid);
       pstmt.executeUpdate();
       return 1;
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
 
   public static int update_mr_t_rid(int user_id, int mr_t_rid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update  xiyou_user_role set mr_t_rid=? where id=? ");
       pstmt.setInt(1, mr_t_rid);
       pstmt.setInt(2, user_id);
       pstmt.executeUpdate();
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
     return 1;
   }
 
   public static int update_user_name(int roleid, String name)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set name=? where id=?");
       pstmt.setString(1, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(2, roleid);
       pstmt.executeUpdate();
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
     return 1;
   }
 
   public static int update_user_name_for_search(int roleid, String name)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_role_name set name=? where id=?");
       pstmt.setString(1, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(2, roleid);
       pstmt.executeUpdate();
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
     return 1;
   }
 
   public static boolean updateRoleSceneShowNum(int roleid, int num)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set scene_show_num = " + num + " where id = " + roleid);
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
 
   public static String getFamilyName() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Random rnd = new Random();
     int rand = rnd.nextInt(336) + 1;
     String familyname = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_xing where id=" + rand);
       rs = pstmt.executeQuery();
       if (rs.next())
         familyname = Tools.getString_ISO_8859_1_to_gbk(rs.getString("xing"));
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
     return familyname;
   }
 
   public static String getName(int sex) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Random rnd = new Random();
     int rand = 0;
     if (sex == 1)
       rand = rnd.nextInt(446) + 1;
     else {
       rand = rnd.nextInt(290) + 447;
     }
     rnd.nextInt(336);
     String name = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_ming where id=" + rand);
       rs = pstmt.executeQuery();
       if (rs.next())
         name = Tools.getString_ISO_8859_1_to_gbk(rs.getString("ming"));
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
     if (name.equals("")) {
       name = getName(sex);
     }
     return name;
   }
 
   public static ArrayList<String> getFamilyNameTest() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Random rnd = new Random();
     String familyname = "";
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_xing ");
       rs = pstmt.executeQuery();
       while (rs.next())
         list.add(Tools.getString_ISO_8859_1_to_gbk(rs.getString("xing")));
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
     return list;
   }
 
   public static ArrayList<String> getNameTest(int sex)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Random rnd = new Random();
     int rand = 0;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_ming ");
       rs = pstmt.executeQuery();
       while (rs.next())
         list.add(Tools.getString_ISO_8859_1_to_gbk(rs.getString("ming")));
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
     return list;
   }
 
   public static boolean updateRolePos(int roleid, int pos) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set pos=? where id=?");
       pstmt.setInt(1, pos);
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
 
   public static void deleteRoleName(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_role_name where id = ?");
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
       } catch (Exception localException4) {
       }
     }
   }
 
   public static String getDK_token_by_main_uid_1002(int mid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("select access_token from xiyou_channel_dk_access where sg_main_uid=?");
       pstmt.setInt(1, mid);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return rs.getString("access_token");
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
 
   public static UserBean merchantUserLogicByCid(String userid, int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserBean ub = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from user where merchant_user = ? and cid= ? ");
       pstmt.setString(1, userid);
       pstmt.setInt(2, cid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         ub = new UserBean();
         ub.setId(rs.getInt("id"));
         ub.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         ub.setSex(rs.getInt("sex"));
         ub.setAge(rs.getInt("age"));
         ub.setPass(rs.getString("password"));
         ub.setPhone(rs.getString("phone"));
         ub.setV1(rs.getInt("active"));
         ub.setJf(rs.getInt("jf"));
         ub.setV2(rs.getInt("cid"));
         ub.setV3(rs.getInt("ff_state"));
         ub.setGrade(rs.getInt("grade"));
         ub.setIcon(rs.getString("icon"));
         ub.setInfo(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("intro")));
         ub.setLast_action(rs.getString("last_loggon"));
         ub.setMerchant_user(rs.getString("merchant_user"));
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
     return ub;
   }
 
   public static boolean updateDK_token_1002(int mid, int dk_id, String token, String user, String pwd)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
 
       pstmt = con.prepareStatement("delete from xiyou_channel_dk_access where sg_main_uid=?");
       pstmt.setInt(1, mid);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("insert into  xiyou_channel_dk_access values(?,?,?,?,?,now())");
       pstmt.setInt(1, mid);
       pstmt.setInt(2, dk_id);
       pstmt.setString(3, token);
       pstmt.setString(4, user);
       pstmt.setString(5, pwd);
 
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
 
   public static boolean setNewSite(int roleid, int site_id, int x, int y) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_role_last_logs set site_id=?,no_hd_scene_x=?,no_hd_scene_y=? where role_id=?");
       pstmt.setInt(1, site_id);
       pstmt.setInt(2, x);
       pstmt.setInt(3, y);
       pstmt.setInt(4, roleid);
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
 
   public static ArrayList<LockRoleBean> getLockRoleBeans(int roleid, int pageid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (roleid == 0) {
         pstmt = con.prepareStatement("select * from xiyou_lockuser order by lockdate desc limit ?,15");
         pstmt.setInt(1, 20 * pageid);
       } else {
         pstmt = con.prepareStatement("select * from xiyou_lockuser where lockroleid = ?");
         pstmt.setInt(1, roleid);
       }
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         LockRoleBean bean = new LockRoleBean();
         bean.setId(rs.getInt("id"));
         bean.setLockdate(rs.getTimestamp("lockdate"));
         bean.setLockinfo(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("lockinfo")));
         bean.setLockroleid(rs.getInt("lockroleid"));
         bean.setOplockroleid(rs.getInt("oplockroleid"));
         bean.setOpunlockroleid(rs.getInt("opunlockroleid"));
         bean.setState(rs.getInt("state"));
         bean.setTime(rs.getInt("lockminute"));
         bean.setType(rs.getInt("type"));
         bean.setUnlockdate(rs.getTimestamp("unlockdate"));
         bean.setUnlockinfo(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("unlockinfo")));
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
 
   public static ArrayList<LockRoleSkyBean> selectAllLockForSky()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con
         .prepareStatement(SELECT_ALL_LOCKUSER_FOR_SKY);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         LockRoleSkyBean bean = new LockRoleSkyBean();
         bean.setId(rs.getInt("id"));
         bean.setTime(rs.getString("time"));
         bean.setInfo(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("info")));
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
 
   public static int insertUserBirthdayLogs(int roleid, java.util.Date birthday, java.util.Date changedbirthday)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int i = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into `xiyou_birthday_logs`(roleid,birthday,changed_birthday,changed_time)values(?,?,?,now())");
       pstmt.setInt(1, roleid);
       pstmt.setDate(2, new java.sql.Date(birthday.getTime()));
       pstmt.setDate(3, new java.sql.Date(changedbirthday.getTime()));
 
       i = pstmt.executeUpdate();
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
       } catch (Exception localException4) {
       }
     }
     return i;
   }
 
   public static boolean insertuserYDRolePhone(String phone_str, String phone, int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into `xiyou_yd_role_phone` values(?,?,?)");
       pstmt.setInt(1, userid);
       pstmt.setString(2, phone_str);
       pstmt.setString(3, phone);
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
 
   public static boolean updateuserYDRolePhone(String phone_str, String phone, int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update  `xiyou_yd_role_phone`  set phone_str=?,phone=? where roleid=? ");
       pstmt.setString(1, phone_str);
       pstmt.setString(2, phone);
       pstmt.setInt(3, userid);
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
 
   public static String selectYDPhone(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String str = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("select * from `xiyou_yd_role_phone`  where userid=? ");
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next())
         str = rs.getString("phone_str");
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
     return str;
   }
 
   public static ArrayList<FightPowerBean> getPowerFightUserListByRoleid(int roleId)
   {
     ArrayList list = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_power_fight WHERE TO_DAYS(creation_date)=TO_DAYS(NOW()) and roleid=?;");
       pstmt.setInt(1, roleId);
       rs = pstmt.executeQuery();
       list = new ArrayList();
       while (rs.next()) {
         FightPowerBean user = new FightPowerBean();
         user.setRoleId(rs.getInt("rival_roleid"));
         user.setRoleName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("rival_name")));
         user.setWinExp(rs.getInt("exp"));
         user.setPower(rs.getInt("power"));
         user.setLvl(rs.getInt("lvl"));
         user.setRoleType(rs.getInt("roletype"));
         user.setFightResult(rs.getInt("fight"));
         user.setSex(rs.getInt("sex"));
         user.setFashion_flag(rs.getInt("fashion_flag"));
         String vedio_id = rs.getString("vedio_id");
         user.setVedioId(vedio_id);
         user.setFightMode(rs.getInt("fightMode"));
         user.setFightScene(rs.getInt("fightScene"));
         user.setBout(rs.getInt("bout"));
         list.add(user);
       }
     } catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       }
       catch (Exception localException1) {
       }
       try {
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
       catch (Exception localException4) {
       }
       try {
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
 
     return list;
   }
 
   public static ArrayList<FightPowerBean> getRandPowerFightUserByLvl(int lvl, int minLvl, int maxLvl, int count)
   {
     ArrayList users = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int exp = SanGuoLogic.getStandarExp(lvl);
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_user_role WHERE (lvl-?)>=? AND (lvl-?)<=? ORDER BY RAND() LIMIT ?;");
       pstmt.setInt(1, lvl);
       pstmt.setInt(2, minLvl);
       pstmt.setInt(3, lvl);
       pstmt.setInt(4, maxLvl);
       pstmt.setInt(5, count);
       rs = pstmt.executeQuery();
 
       users = new ArrayList();
       while (rs.next()) {
         FightPowerBean user = new FightPowerBean();
         user.setRoleId(rs.getInt("id"));
         user.setRoleName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         user.setLvl(rs.getInt("lvl"));
         int r_exp = (10 + (user.getLvl() - lvl) * 2) * exp;
         user.setWinExp(r_exp);
         user.setFightResult(0);
         user.setSex(rs.getInt("sex"));
         user.setRoleType(rs.getInt("roletype"));
         user.setFightMode(-1);
         user.setFightScene(-1);
         user.setBout(-1);
         user.setPower(rs.getInt("power"));
 
         users.add(user);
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
     return users;
   }
 
   public static int insertPowerFight(int roleid, ArrayList<FightPowerBean> list)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_power_fight (roleid,rival_roleid,rival_name,exp,power,lvl,fight,roletype,sex,fashion_flag,creation_date,vedio_id,fightMode,fightScene,bout) values(?,?,?,?,?,?,?,?,?,?,now(),-1,-1,-1,-1);");
       try
       {
         for (FightPowerBean bean : list) {
           pstmt.setInt(1, roleid);
           pstmt.setInt(2, bean.getRoleId());
           pstmt.setString(3, Tools.getString_gbk_to_iso(bean.getRoleName()));
           pstmt.setInt(4, bean.getWinExp());
           pstmt.setInt(5, bean.getPower());
           pstmt.setInt(6, bean.getLvl());
           pstmt.setInt(7, 0);
           pstmt.setInt(8, bean.getRoleType());
           pstmt.setInt(9, bean.getSex());
           pstmt.setInt(10, bean.getFashion_flag());
           pstmt.executeUpdate();
         }
       }
       catch (Exception e) {
         e.printStackTrace();
         return -1;
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -1;
     }
     finally
     {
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
     try
     {
       pstmt.close();
     }
     catch (Exception localException7)
     {
     }
     try
     {
       con.close();
     }
     catch (Exception localException8)
     {
     }
 
     return 1;
   }
 
   public static FightPowerBean getPowerFightUserByRoleid(int winer, int zlId, int fightResult, long vedioId) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     FightPowerBean user = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_power_fight where roleid=? and rival_roleid =?");
       pstmt.setInt(1, winer);
       pstmt.setInt(2, zlId);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         user = new FightPowerBean();
         user.setRoleId(rs.getInt("rival_roleid"));
         user.setRoleName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("rival_name")));
         user.setPower(rs.getInt("power"));
         user.setLvl(rs.getInt("lvl"));
         user.setWinExp(rs.getInt("exp"));
 
         pstmt = con.prepareStatement("update xiyou_power_fight set fight =? ,vedio_id=? where roleid=? and rival_roleid=? and to_days(creation_date)=to_days(now())");
         pstmt.setInt(1, fightResult);
         pstmt.setString(2, String.valueOf(vedioId));
         pstmt.setInt(3, winer);
         pstmt.setInt(4, zlId);
 
         int i = pstmt.executeUpdate();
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
     return user;
   }
 
   public static void savePowerFightInfo(int fightMode, int fightScene, int bout, long vedioId) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_power_fight set fightMode =? ,fightScene=? ,bout=? where vedio_id=? and to_days(creation_date)=to_days(now())");
       pstmt.setInt(1, fightMode);
       pstmt.setInt(2, fightScene);
       pstmt.setInt(3, bout);
       pstmt.setString(4, String.valueOf(vedioId));
 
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
       } catch (Exception localException4) {
       }
     }
   }
 
   public static int insertPowerFightLogs(int roleid, int rival_roleid, int winExp, int i) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_power_fight_logs()values(?,?,?,?,now())");
       try
       {
         pstmt.setInt(1, roleid);
         pstmt.setInt(2, rival_roleid);
         pstmt.setInt(3, i);
         pstmt.setInt(4, winExp);
         pstmt.executeUpdate();
       }
       catch (Exception e) {
         e.printStackTrace();
         return -1;
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -1;
     }
     finally
     {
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
     try
     {
       pstmt.close();
     }
     catch (Exception localException7)
     {
     }
     try
     {
       con.close();
     }
     catch (Exception localException8)
     {
     }
 
     return 1;
   }
 
   public static int updateRolePower(int roleId, int power)
   {
     String sql = "UPDATE xiyou_user_role SET power = ? WHERE id =?";
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("UPDATE xiyou_user_role SET power = ? WHERE id =?");
       try
       {
         pstmt.setInt(1, power);
         pstmt.setInt(2, roleId);
         pstmt.executeUpdate();
       }
       catch (Exception e) {
         e.printStackTrace();
         return -1;
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -1;
     }
     finally
     {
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
     return 1;
   }
 
   public static void insertUserIMEI(int userid, String IMEI, String phone, int cid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into `xiyou_user_imei` values(?,?,?,?,now())");
       pstmt.setInt(1, userid);
       pstmt.setString(2, IMEI);
       pstmt.setString(3, phone);
       pstmt.setInt(4, cid);
       pstmt.executeUpdate();
     }
     catch (Exception localException) {
       try {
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
 
   public static String selectUserIMEI(int userid, String IMEI, int cid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String str = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("select * from `xiyou_user_imei`  where userid=? and IMEI = ? and cid = ?");
       pstmt.setInt(1, userid);
       pstmt.setString(2, IMEI);
       pstmt.setInt(3, cid);
       rs = pstmt.executeQuery();
       if (rs.next())
         str = rs.getString("phone");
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
     return str;
   }
 
   public static boolean modifyUserPoint(int role_id, int attpoint, int hp_p, int mp_p, int ap_p, int sp_p)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set attpoint = attpoint + ? ,hp_p = hp_p + ?,mp_p = mp_p + ?,ap_p = ap_p + ?,sp_p = sp_p + ? where id = ?");
       pstmt.setInt(1, attpoint);
       pstmt.setInt(2, hp_p);
       pstmt.setInt(3, mp_p);
       pstmt.setInt(4, ap_p);
       pstmt.setInt(5, sp_p);
       pstmt.setInt(6, role_id);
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
 
   public static boolean updateUserLastLoggonTime(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("update user set last_loggon = now() where id = ?");
       pstmt.setInt(1, userid);
       int a = pstmt.executeUpdate();
       if (a > 0)
         return true;
     }
     catch (Exception e) {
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
     return false;
   }
 
   public static ArrayList<Integer> getCidList() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select DISTINCT(cid) from user");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         int cid = rs.getInt("cid");
         list.add(Integer.valueOf(cid));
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
 
   public static int getDay_Active_By_Cid(int cid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(id) from user where cid = ? and TO_DAYS(last_loggon) = (TO_DAYS(now())-1)");
       pstmt.setInt(1, cid);
       rs = pstmt.executeQuery();
       while (rs.next())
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
 
   public static boolean insertUserActiveByCid(int cid, int count)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     java.util.Date d = new java.util.Date(System.currentTimeMillis() - 86400000L);
     SimpleDateFormat sp = new SimpleDateFormat("yyyy-MM-dd");
     String day = sp.format(d);
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert xiyou_active_count_by_cid values(?,?,?)");
       pstmt.setInt(1, cid);
       pstmt.setString(2, day);
       pstmt.setInt(3, count);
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
 
   public static int addUserTemp(long userid, String ip)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_USER_TEMP);
       pstmt.setLong(1, userid);
       pstmt.setString(2, ip);
       re = pstmt.executeUpdate();
     } catch (Exception e) {
       try {
         try {
           pstmt.close();
         } catch (Exception localException1) {
         }
         try {
           con.close();
         } catch (Exception localException2) {
         }
         con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
         pstmt = con.prepareStatement(UPDATE_USER_TEMP);
         pstmt.setString(1, ip);
         pstmt.setLong(2, userid);
         re = pstmt.executeUpdate();
       }
       catch (Exception localException3)
       {
       }
       try {
         pstmt.close();
       } catch (Exception localException4) {
       }
       try {
         con.close();
       }
       catch (Exception localException5)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException6) {
       }
       try {
         con.close();
       } catch (Exception localException7) {
       }
     }
     return re;
   }
 
   public static MainServerLogon getUserIdFromMainServerTempForLogon(long userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MainServerLogon msl = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement(SELECT_USER_TEMP_BY_ID);
       pstmt.setLong(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         msl = new MainServerLogon();
         msl.setId(rs.getLong("id"));
         msl.setIp(rs.getString("ip"));
         msl.setLast_loggon(rs.getTimestamp("last_loggon"));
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
     return msl;
   }
 
   public static String getUserTempIp(long userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String re = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement(SELECT_USER_TEMP_BY_ID);
       pstmt.setLong(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next())
         re = rs.getString("ip");
     }
     catch (Exception localException)
     {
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
     return re;
   }
 
   public static void clearUserTemp()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(CLEAR_USER_TEMP);
       pstmt.executeUpdate();
     }
     catch (Exception localException)
     {
       try {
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
 
   public static void clearUserTempById(long userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(CLEAR_USER_TEMP_BY_ID);
       pstmt.setLong(1, userid);
       pstmt.executeUpdate();
     }
     catch (Exception localException)
     {
       try {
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
 
   public static int updateSkyUserActTime(long skyid, int month, int time)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     String sql = "update user_logon_record set month" + month + " = month" + month + "+ ? where skyid = ?";
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, time);
       pstmt.setLong(2, skyid);
       rtn = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       rtn = -9;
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
     return rtn;
   }
 
   public static int addSkyUserActTime(long skyid, int month, int time)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     String sql = "insert into user_logon_record(skyid,month" + month + ",creation_date) values(?,?,now())";
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(sql);
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, time);
       rtn = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       rtn = -9;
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
     return rtn;
   }
 
   public static WeiXinUserBean getWeiXinUserInfo(String userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     WeiXinUserBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_weixin_key where user_id=?");
       pstmt.setString(1, userid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new WeiXinUserBean();
         bean.setUserId(userid);
         bean.setOpenId(rs.getString("open_id"));
         bean.setSessionKey(rs.getString("session_key"));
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
 
   public static int addWeiXinUserInfo(long userid, String openid, String sessionKey) {
     Connection con = null;
     PreparedStatement pstmt = null;
     String sql = "INSERT INTO xiyou_weixin_key(user_id,open_id,session_key) VALUES(?,?,?)";
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(sql);
       pstmt.setLong(1, userid);
       pstmt.setString(2, openid);
       pstmt.setString(3, sessionKey);
       rtn = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       rtn = -9;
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
     return rtn;
   }
 
   public static int updateWeiXinUserInfo(long userid, String sessionKey) {
     Connection con = null;
     PreparedStatement pstmt = null;
     String sql = "update xiyou_weixin_key set session_key=? where user_id=?";
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, sessionKey);
       pstmt.setLong(2, userid);
       rtn = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       rtn = -9;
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
     return rtn;
   }
 
   public static int updateWeiXinToken(String token, long time) {
     Connection con = null;
     PreparedStatement pstmt = null;
     String sql = "update xiyou_weixin_token set access_token=?, expires_in=?";
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, token);
       pstmt.setLong(2, time);
       rtn = pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       rtn = -9;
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
     return rtn;
   }
 
   public static WeiXinTokenBean getWeiXinToken() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     WeiXinTokenBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_weixin_token");
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new WeiXinTokenBean();
         bean.setToken(rs.getString(1));
         bean.setTime(Long.parseLong(rs.getString(2)));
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.RoleDAO
 * JD-Core Version:    0.6.2
 */