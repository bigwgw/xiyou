 package com.game.xiyou.mtk.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ClnVersionBean;
 import com.game.xiyou.bean.LotteryMTKBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.User_gold_volume;
 import com.game.xiyou.bean.VoteCountBean;
 import com.game.xiyou.bean.ZNQ_JQBean;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.Gonggao_Info;
 import com.game.xiyou.mtk.bean.GuaGuaKaLog;
 import com.game.xiyou.mtk.bean.GuaGuaKa_Info;
 import com.game.xiyou.mtk.bean.Subarea_Info;
 import com.game.xiyou.mtk.bean.YDCard_Info;
 import com.game.xiyou.mtk.bean.YXHD_Bean;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Hashtable;
 import java.util.Random;
 import java.util.Vector;
 
 public class MTK_DAO
 {
   private static String SELECT_SITE_IMG_TYPE = "select fightscene from `xiyou_site` where id=?";
   private static String SELECT_NPC_SEX = "select sex from `xiyou_npc_attribute` where id=?";
 
   private static String SELECT_NPC_FTG_IMG = "select h_img_id,b_img_id,f_img_id from `xiyou_npc_attribute` where id=?";
 
   private static String SELECT_SUBAREA = "SELECT id,name,style,mod_dstid,state,r,g,b ,descr,order_lvl,ol_limit FROM `xiyou_sky_subarea_info` where state>=0 order by order_lvl ";
   private static String Common_SELECT_SUBAREA = "SELECT id,name,style,url,state,r,g,b ,descr,order_lvl,ol_limit FROM `xiyou_sky_subarea_info` where state>=0 order by order_lvl ";
   private static String UPDATE_SUBAREA = "update xiyou_sky_subarea_info set descr=? ,order_lvl=? ,ol_limit=? ,state=? where id=?";
 
   private static String SELECT_USER_LAST_SUBAREA = "SELECT subarea_id FROM `xiyou_sky_subarea_access` where sky_id=? order by last_access desc limit 0,1";
 
   private static String DEL_USR_SUBAREA = "delete from xiyou_sky_subarea_access where sky_id=? and subarea_id=? ";
 
   private static String INSERT_USER_SUBAREA = "insert into `xiyou_sky_subarea_access` (sky_id,subarea_id,user_id,last_access)values(?,?,?,now())";
 
   private static String SELECT_SUBAREA_ONLINE = "SELECT A.count,A.sub_id from   `xiyou_online_logs`    as A, (SELECT sub_id,max(creation_date ) as m FROM `xiyou_online_logs`  group by sub_id )as B where A.sub_id=B.sub_id and  A.creation_date=B.m and A.count>5";
 
   private static String SELECT_GONGGAO_INFO = " SELECT id,title,content,state FROM `xiyou_mtk_gonggao` where state>0 order by state desc,id desc limit 0,30";
 
   private static String INSERT_GONGGAO_INFO = " insert into `xiyou_mtk_gonggao` (title,content,state,creation_date)values(?,?,2,now()) ";
 
   private static String DEL_GONGGAO_INFO = " update `xiyou_mtk_gonggao` set state=-1 where id=? ";
 
   private static String DEL_GONGGAO_INFO_MASTER = " update `sanguo_mtk_gonggao_master` set state=-1 where id=? ";
 
   private static String UPDATE_GONGGAO_INFO = " update `xiyou_mtk_gonggao` set title=?,content=?,state=? where id=? ";
 
   private static String UPDATE_GONGGAO_INFO_MASTER = " update `sanguo_mtk_gonggao_master` set title=?,content=?,state=?,type=?,start_date=?,end_date=? where id=? ";
 
   private static String SELECT_GONGGAO_INFO_MASTER = " SELECT id,title,content,state,now()<end_date as c,type,start_date,end_date FROM `sanguo_mtk_gonggao_master` where state>0 and now()>start_date and (areaid = ? or areaid = 0) order by state desc,id desc limit 0,50";
 
   private static String SELECT_GONGGAO_INFO_MASTER_ALL = " SELECT id,title,content,state,now()<end_date as c,type,start_date,end_date FROM `sanguo_mtk_gonggao_master` where state>0 and now()>start_date and areaid >= 0 order by state desc,id desc limit 0,50";
 
   private static String INSERT_GONGGAO_INFO_MASTER = " insert into `sanguo_mtk_gonggao_master` (title,content,state,type,start_date,end_date,areaid,creation_date)values(?,?,2,?,?,?,?,now()) ";
 
   private static String SELECT_GONGLUE_INFO = " SELECT id,title,content,state FROM `xiyou_mtk_gonglue` where state>0 order by state desc,id desc limit 0,30";
 
   private static String INSERT_GONGLUE_INFO = " insert into `xiyou_mtk_gonglue` (title,content,state,creation_date)values(?,?,2,now()) ";
 
   private static String DEL_GONGLUE_INFO = " update `xiyou_mtk_gonglue` set state=-1 where id=? ";
 
   private static String UPDATE_GONGLUE_INFO = " update `xiyou_mtk_gonglue` set title=?,content=?,state=? where id=? ";
 
   private static String INSERT_TODAY_CARD = " insert into xiyou_today_card  (user_id,cardnum,cardpwd,creation_date)values(?,?,?,now())";
 
   private static String SEL_TODAY_CARD = " select user_id from  xiyou_today_card  where user_id=?  and cardnum=? and cardpwd=? ";
 
   private static String DEL_TODAY_CARD = " delete from  xiyou_today_card  where user_id=?  and cardnum=? and cardpwd=? ";
 
   private static String UPDATE_TODAY_CARD_STATE = " update xiyou_today_card  set state=? where user_id=?  and cardnum=? and cardpwd=? ";
 
   private static String SEL_CARD_INFOS = "select card_type,card_amount,gold,earning from xiyou_card_info ";
 
   private static String SEL_USER_FEAST_LOGS = "select role_id from xiyou_user_feast_logs where role_id=? and feast_id=? and day=? and type=? ";
 
   private static String INSERT_USER_FEAST_LOGS = "insert into xiyou_user_feast_logs (role_id,feast_id,day,type,creation_date)values(?,?,?,?,now()) ";
 
   private static String SEL_USER_DAY_PAY = "select sum(rmb) as s from xiyou_pay where state=1 and userid=? and to_days(creation_date)=to_days(now()) ";
 
   private static String SEL_USER_ATF_DAY_PAY = "select sum(rmb) as s from xiyou_pay where state=1 and userid=? and to_days(creation_date)<to_days(now()) ";
 
   private static String INSERT_GGK_LOG = "insert into sky_guaguaka_get_logs (sky_id,subarea_id,subarea_name,role_id,role_name,type,creation_date)  values( ?,?,?,?,?,?,now()) ";
 
   private static String INSERT_GGK_INFO = "insert into xiyou_sky_guaguaka (role_id,card_type,num,state,creation_date) values (?,?,?,0,now())";
 
   private static String SEL_GGK_LOG_BY_SKYID = "select * from sky_guaguaka_get_logs where sky_id=?";
 
   private static String SEL_GGK_INFO_BY_ROLEID = "select * from xiyou_sky_guaguaka where role_id=?";
 
   private static String UPDATE_GGK_STATE = "update xiyou_sky_guaguaka set state=? where role_id=?";
 
   private static String SEL_GGK_TOP3_LIST = "select * from xiyou_sky_guaguaka where state>0 order by num desc limit 0,3";
 
   private static String SEL_GGK_TOP10_LIST_FOR_HT = "select * from xiyou_sky_guaguaka order by num desc limit 0,10";
 
   private static String SEL_ZQHD_BM_TYPE = " select type from xiyou_user_zqhd_bm where role_id=? ";
 
   private static String ADD_ZQHD_BM = " insert into xiyou_user_zqhd_bm (role_id,type,creation_date)values(?,?,now()) ";
 
   private static String SEL_ZQHD_GETCARDLIST = " select * from sanguo_hd_zq_card order by creation_date desc limit 0,50 ";
 
   private static String SEL_ZQHD_GETCARD_BY_SKYID = " select type from sanguo_hd_zq_card where skyid=? ";
 
   private static String SEL_ZQHD_COUNT_BY_TYPE = " select count(1) as c from sanguo_hd_zq_card where type=? ";
 
   private static String ADD_ZQHD_CARD = "insert into sanguo_hd_zq_card (skyid,subareaid,subareaname,roleid,name,type,state,creation_date)values(?,?,?,?,?,?,0,now()) ";
 
   private static String SEL_ZQHD_GETCARDLIST_COUNT = " select count(1) as c from sanguo_hd_zq_card ";
 
   private static String SEL_ZQHD_GETCARDLIST_COUNT_TYPE = " select type,count(1) as c from sanguo_hd_zq_card group by type";
 
   private static String SEL_ZQCARD_INFO = " select * from sanguo_hd_zq_card where skyid=? and subareaid=? and roleid=? ";
 
   private static String UPDATE_ZQCARD_STATE = " update sanguo_hd_zq_card set state=? where skyid=? and subareaid=? and roleid=? ";
 
   private static String ADD_ZQHD_HELP = "insert into sanguo_hd_zq_help (skyid,subareaid,subareaname,roleid,name,content,creation_date)values(?,?,?,?,?,?,now()) ";
 
   private static String SEL_ZQCARD_MSG = " select * from sanguo_hd_zq_msg where subareaid=? and state=0";
 
   private static String UPDATE_ZQ_MSG_STATE = " update sanguo_hd_zq_msg set state=? where id=? ";
 
   private static String SEL_ZQCARD_INFO_BY_SKYID = " select * from sanguo_hd_zq_card where skyid=?";
 
   private static String SEL_CZ_CARD_INFO = " select * from sanguo_cz_card where skyid=? and subareaid=? and roleid=? ";
 
   private static String SEL_GET_CZ_CARD_BY_SKYID = " select skyid from sanguo_cz_card where skyid=? ";
 
   private static String ADD_CZ_CARD = "insert into sanguo_cz_card (skyid,subareaid,subareaname,roleid,name,type,state,creation_date)values(?,?,?,?,?,?,0,now()) ";
 
   private static String ADD_CZ_CARD_HELP = "insert into sanguo_cz_card_help (skyid,subareaid,subareaname,roleid,name,content,creation_date)values(?,?,?,?,?,?,now()) ";
 
   private static String UPDATE_CZ_CARD_STATE = " update sanguo_cz_card set state=? where skyid=? and subareaid=? and roleid=? ";
 
   private static String SEL_MASTER_HAS_GET_FREE_LOTTERY = "select skyid from sanguo_lottery_free where skyid=?";
 
   private static String ADD_LOTTERY = "insert into xiyou_lottery_info  (roleid,state,type,creation_date)values(?,?,?,now())";
 
   private static String ADD_MASTERLOTTERY_FREE = "insert into sanguo_lottery_free  (skyid,creation_date)values(?,now())";
 
   private static String ADD_MASTER_LOTTERY_COUNT = "update sanguo_lottery_count set count=count-? where day=?";
 
   private static String SEL_MASTER_LOTTERY_COUNT = "select * from sanguo_lottery_count where day=?";
 
   private static String SEL_USER_LOTTERY_INFO = "select * from xiyou_lottery_info where roleid=? and (type=? or state<0) order by state , id desc ";
 
   private static String UPDATE_25LOTTERY = "update xiyou_lottery_info set state=0,type=? where roleid=? and state=-1";
 
   private static String SEL_LOTTERY_INFO_BY_ID = "select * from xiyou_lottery_info where id=? and roleid = ?";
 
   private static String UPDATE_LOTTERY_STATE_AND_NR = "update xiyou_lottery_info set state=?,nr=? where id=?";
 
   private static String SEL_STATE0_LOTTERY_LIST = "select * from xiyou_lottery_info where state=0";
 
   private static String ADD_MASTER_LOTTERY_MSG = "insert into sanguo_lottery_msg  (subid,subname,l_id,roleid,type,nr,name,creation_date)values(?,?,?,?,?,?,?,now())";
 
   private static String SEL_MASTER_LOTTERY_MSG = "select * from sanguo_lottery_msg where type=? order by creation_date desc limit 0,100";
 
   private static String ADD_MASTER_LOTTERY_SJ = "insert into sanguo_lottery_sj  (type,subid,subname,roleid,name,creation_date)values(?,?,?,?,?,now())";
 
   private static String SEL_MASTER_LOTTERY_SJ_COUNT = "select count(1) as c from sanguo_lottery_sj where type=?";
 
   private static String SEL_MASTER_CARD_COUNT = "select count(1) as c from sanguo_cz_card where type=?";
 
   private static String SEL_K_CARD_1 = "  select * from  sanguo_hd_zq_card  where state=1 and subareaid=? order by creation_date desc";
 
   private static String UPDATE_K_CARD_STATE_TO_2 = "  update  sanguo_hd_zq_card set state=2 where skyid=? ";
 
   private static String INSERT_ONLINE_2H = " insert into xiyou_log_online2h (roleid,day,creation_date)values(?,?,now())";
 
   private static String SELECT_ONLINE_2H_DAYS = " select count(1) as c from xiyou_log_online2h where roleid=?";
 
   private static String SELECT_ONLINE_2H_LIST = " select day from xiyou_log_online2h where roleid=? ";
 
   private static String INSERT_ONLINE_1H = " insert into xiyou_log_online1h (roleid,day,creation_date)values(?,?,now())";
 
   private static String SELECT_ONLINE_1H_DAYS = " select count(1) as c from xiyou_log_online1h where roleid=?";
 
   private static String SELECT_ONLINE_1H_LIST = " select day from xiyou_log_online1h where roleid=? ";
 
   private static String SELECT_HD_PRESENT_TYPE = " select state from xiyou_hd_present_logs where roleid=? and type=?";
 
   private static String INSERT_HD_PRESENT_LOG = " insert into xiyou_hd_present_logs (roleid,type,state,creation_date)values(?,?,?,now())";
 
   private static String INSERT_IOS_ORDER = "insert into `xiyou_pay_ios` (receipt_data,ssid,creation_date,roleid,subid,cid,iosid)values(?,?,now(),?,?,?,?)";
   private static String SEL_IOS_ORDER_MAX = "select max(order_id)as m from xiyou_pay_ios";
   private static String UPDATE_IOS_STATE = "update `xiyou_pay_ios`set state=? where order_id=?";
   private static String SEL_IOS_PAY_ID_BY_RDATA = "select order_id from `xiyou_pay_ios` where iosid=?";
 
   private static Random rnd = new Random();
 
   private static String SEL_YXHD_INFO_BY_SKYID = " select * from sanguo_yxhd_info where skyid=? ";
 
   private static String ADD_YXHD_BM = " insert into sanguo_yxhd_info (skyid,sub_id,sub_name,roleid,name,state,creation_date)values(?,?,?,?,?,0,now()) ";
 
   private static String SEL_YXHD_FREE_CARD_ID = " select count(1) as c from sanguo_yxhd_card";
 
   private static String INSERT_YXHD_CARD = "insert into sanguo_yxhd_card (skyid,sub_id,roleid,phone,state,creation_date) values (?,?,?,?,1,now())";
 
   private static String UPDATE_YXHD_INFO_STATE = "update sanguo_yxhd_info set state=?  where  skyid=? ";
 
   private static String SEL_YXHD_CARD_BY_SKYID = " select id from sanguo_yxhd_card where skyid=?";
 
   private static String SEL_YXHD_CARD_LAST_NUM = " select count(1) as c from sanguo_yxhd_card where skyid>0";
 
   private static String SEL_YXHD_CARD_INFO = " select * from sanguo_yxhd_card where skyid=?";
 
   private static String SEL_YXHD_CARD_INFO_FOR_PWD = " select *,(now()-creation_date)>10000 as b from sanguo_yxhd_card where skyid=?";
 
   private static String SEL_YXHD_CARD_JH_COUNT = " select count(1) as c from sanguo_yxhd_card where state=2";
 
   private static String UPDATE_YXHD_CARD_STATE = " update sanguo_yxhd_card set state=?,creation_date=now() where skyid=?";
 
   private static String SEL_SKY_CZCARD_INFO = " select * from sanguo_sky_cz_card where skyid=? and roleid=? and money=? and hd_id=?";
 
   private static String UPDATE_SKY_CARD_STATE_PHONE = " update sanguo_sky_cz_card set state=?,phone=? ,creation_date=now() where skyid=? and roleid=? and money=? and hd_id=?";
 
   private static String INSERT_SKY_CARD = "insert into sanguo_sky_cz_card (skyid,sub_id,roleid,money,hd_id,name,sub_name,state,creation_date) values (?,?,?,?,?,?,?,0,now())";
 
   private static String INSERT_jq = "insert into xiyou_one_zn_jq (roleid,create_date) values (?,now())";
 
   private static String sel_jqstate = " select state from  xiyou_one_zn_jq where jqid=? ";
 
   private static String SEL_ZNQ_award = " select * from  xiyou_one_zn_jq where roleid=? ";
 
   private static String SEL_jqnum_by_roleid = " select count(*) as count from  xiyou_one_zn_jq where roleid=? ";
 
   private static String check_award_bygid = " select count(*) as count from  sanguo_one_zn_mainarea_award where awardid=? ";
 
   private static String check_role_is_award = " select count(*) as count from  sanguo_one_zn_mainarea_award where subid = ? and  roleid=? and awardid=? ";
 
   private static String select_jqnum = " select count(*) as count from  xiyou_one_zn_jq ";
 
   private static String sel_mainarea_jqnum = " select * from  sanguo_one_zn_jqnum where subid=?  ";
   private static String update_mainarea_jqnum = " update sanguo_one_zn_jqnum  set jqnum = ? where subid=?  ";
   private static String insert_mainarea_jqnum = " insert into  sanguo_one_zn_jqnum (subid,jqnum) values(?,?) ";
 
   private static String update_subaeara_award = " update  xiyou_one_zn_jq  set state =1,awardid=? ,update_date=now()  where roleid=? and jqid=?";
 
   private static String insert_mainarea_award = " insert into  sanguo_one_zn_mainarea_award (skyid,subid,subname,roleid,rolename,awardid,creation_date) values (?,?,?,?,?,?,now()) ";
 
   private static String select_mainarea_award = " select * from sanguo_one_zn_mainarea_award  order by creation_date desc ";
 
   private static String select_mainarea_award_orderby_awardid = " select * from sanguo_one_zn_mainarea_award where awardid>0  order by awardid in (317,318,319) desc,awardid ";
 
   private static String get_mainarea_jqnum = " select sum(jqnum) as count from  sanguo_one_zn_jqnum ";
 
   private static String update_hd_state = " update  sky_temp5  set  roleid=? ,subid=?, state=? ,updatetime=now()  where skyid=? ";
 
   public static int getDayPayCount(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SEL_USER_DAY_PAY);
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn = rs.getInt("s");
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
     return new Integer(rtn).intValue();
   }
 
   public static int getAftDayPayCount(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SEL_USER_ATF_DAY_PAY);
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn = rs.getInt("s");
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
     return new Integer(rtn).intValue();
   }
 
   public static int add_User_Feast_log(int role, int feast_id, int day, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_USER_FEAST_LOGS);
 
       pstmt.setInt(1, role);
       pstmt.setInt(2, feast_id);
       pstmt.setInt(3, day);
       pstmt.setInt(4, type);
 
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
       } catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static boolean add_User_gold_Volume(int role, int state, int gold)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into `xiyou_user_add_gold_volume` values(?,now(),?,?)");
 
       pstmt.setInt(1, role);
       pstmt.setInt(2, state);
       pstmt.setInt(3, gold);
 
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
 
   public static boolean update_User_gold_Volume(int role)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update  `xiyou_user_add_gold_volume` set gold = 0 where roleid=?");
 
       pstmt.setInt(1, role);
 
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
 
   public static User_gold_volume select_User_gold_Volume(int role, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     User_gold_volume bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_user_add_gold_volume` where roleid=? and state=?");
 
       pstmt.setInt(1, role);
       pstmt.setInt(2, state);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         bean = new User_gold_volume();
         bean.setState(rs.getInt("state"));
         bean.setAdd_date(rs.getTimestamp("add_date"));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setGold(rs.getInt("gold"));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return bean;
   }
 
   public static boolean get_User_Feast_log(int role, int feast_id, int day, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SEL_USER_FEAST_LOGS);
       pstmt.setInt(1, role);
       pstmt.setInt(2, feast_id);
       pstmt.setInt(3, day);
       pstmt.setInt(4, type);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return true;
     }
     catch (Exception e) {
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
     catch (Exception localException12)
     {
     }
 
     return false;
   }
 
   public static Hashtable<Integer, int[]> getCard_list_from_DB()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Hashtable card_infos = new Hashtable();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SEL_CARD_INFOS);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         int[] val = new int[2];
 
         Integer key = Integer.valueOf(rs.getInt("card_type") * 100000 + rs.getInt("card_amount"));
 
         val[0] = rs.getInt("gold");
         val[1] = rs.getInt("earning");
 
         card_infos.put(key, val);
       }
 
       return card_infos;
     } catch (Exception e) {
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
       catch (Exception localException9) {
       }
     }
     return null;
   }
 
   public static int updateSubarea_info(int id, String descr, int order_lvl, int ol_limit, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement(UPDATE_SUBAREA);
       pstmt.setString(1, Tools.getString_gbk_to_iso(descr));
       pstmt.setInt(2, order_lvl);
       pstmt.setInt(3, ol_limit);
       pstmt.setInt(4, state);
       pstmt.setInt(5, id);
       pstmt.executeUpdate();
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
     return 1;
   }
 
   public static int updateGonggao(int id, String title, String content, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_GONGGAO_INFO);
       pstmt.setString(1, Tools.getString_gbk_to_iso(title));
       pstmt.setString(2, Tools.getString_gbk_to_iso(content));
       pstmt.setInt(3, state);
       pstmt.setInt(4, id);
 
       pstmt.executeUpdate();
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
     return 1;
   }
 
   public static int updateGonggao_master(int id, String title, String content, int state, int type, String start_date, String end_date)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(UPDATE_GONGGAO_INFO_MASTER);
       pstmt.setString(1, Tools.getString_gbk_to_iso(title));
       pstmt.setString(2, Tools.getString_gbk_to_iso(content));
       pstmt.setInt(3, state);
       pstmt.setInt(4, type);
       pstmt.setString(5, start_date);
       pstmt.setString(6, end_date);
 
       pstmt.setInt(7, id);
 
       pstmt.executeUpdate();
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
     return 1;
   }
 
   public static int delGonggao(int id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DEL_GONGGAO_INFO);
       pstmt.setInt(1, id);
       pstmt.executeUpdate();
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
     return 1;
   }
 
   public static int delGonggao_master(int id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(DEL_GONGGAO_INFO_MASTER);
       pstmt.setInt(1, id);
       pstmt.executeUpdate();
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
     return 1;
   }
 
   public static int insertGonggao(String title, String content)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_GONGGAO_INFO);
       pstmt.setString(1, Tools.getString_gbk_to_iso(title));
       pstmt.setString(2, Tools.getString_gbk_to_iso(content));
 
       pstmt.executeUpdate();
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
     return 1;
   }
 
   public static int insertGonggao_master(String title, String content, String start_date, String end_date, int type, int areaid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(INSERT_GONGGAO_INFO_MASTER);
       pstmt.setString(1, Tools.getString_gbk_to_iso(title));
       pstmt.setString(2, Tools.getString_gbk_to_iso(content));
 
       pstmt.setInt(3, type);
       pstmt.setString(4, start_date);
       pstmt.setString(5, end_date);
       pstmt.setInt(6, areaid);
 
       pstmt.executeUpdate();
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
     return 1;
   }
 
   public static int updateGonglue(int id, String title, String content, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_GONGLUE_INFO);
       pstmt.setString(1, Tools.getString_gbk_to_iso(title));
       pstmt.setString(2, Tools.getString_gbk_to_iso(content));
       pstmt.setInt(3, state);
       pstmt.setInt(4, id);
 
       pstmt.executeUpdate();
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
     return 1;
   }
 
   public static int delGonglue(int id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DEL_GONGLUE_INFO);
       pstmt.setInt(1, id);
       pstmt.executeUpdate();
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
     return 1;
   }
 
   public static int insertGonglue(String title, String content)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_GONGLUE_INFO);
       pstmt.setString(1, Tools.getString_gbk_to_iso(title));
       pstmt.setString(2, Tools.getString_gbk_to_iso(content));
 
       pstmt.executeUpdate();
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
     return 1;
   }
 
   public static ArrayList<Gonggao_Info> getGonggaoList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_GONGGAO_INFO);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Gonggao_Info si = new Gonggao_Info();
         si.setId(rs.getInt("id"));
         si.setTitle(Tools.getString_ISO_8859_1_to_gbk(rs.getString("title")));
         si.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         si.setState(rs.getInt("state"));
 
         list.add(si);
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
 
   public static ArrayList<Gonggao_Info> getGonggaoList_Master()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SELECT_GONGGAO_INFO_MASTER);
       pstmt.setInt(1, SanGuoUtil.getSubAreaId());
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Gonggao_Info si = new Gonggao_Info();
         si.setId(rs.getInt("id"));
         si.setTitle(Tools.getString_ISO_8859_1_to_gbk(rs.getString("title")));
         si.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         si.setState(rs.getInt("state"));
         if (rs.getInt("c") == 1)
         {
           si.setEnb(true);
         }
         si.setType(rs.getInt("type"));
 
         si.setStart_date(rs.getTimestamp("start_date"));
         si.setEnd_date(rs.getTimestamp("end_date"));
 
         list.add(si);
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
 
   public static ArrayList<Gonggao_Info> getGonggaoList_Master_All()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SELECT_GONGGAO_INFO_MASTER_ALL);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Gonggao_Info si = new Gonggao_Info();
         si.setId(rs.getInt("id"));
         si.setTitle(Tools.getString_ISO_8859_1_to_gbk(rs.getString("title")));
         si.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         si.setState(rs.getInt("state"));
         if (rs.getInt("c") == 1)
         {
           si.setEnb(true);
         }
         si.setType(rs.getInt("type"));
 
         si.setStart_date(rs.getTimestamp("start_date"));
         si.setEnd_date(rs.getTimestamp("end_date"));
 
         list.add(si);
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
 
   public static ArrayList<Gonggao_Info> getGonglueList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_GONGLUE_INFO);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Gonggao_Info si = new Gonggao_Info();
         si.setId(rs.getInt("id"));
         si.setTitle(Tools.getString_ISO_8859_1_to_gbk(rs.getString("title")));
         si.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         si.setState(rs.getInt("state"));
 
         list.add(si);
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
 
   public static Hashtable<Integer, Integer> getSubareaOnlineCountHT()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Hashtable ht = new Hashtable();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement(SELECT_SUBAREA_ONLINE);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         ht.put(new Integer(rs.getInt("sub_id")), new Integer(rs.getInt("count")));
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
     return ht;
   }
 
   public static ArrayList<Subarea_Info> getSubareaInfo()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement(SELECT_SUBAREA);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Subarea_Info si = new Subarea_Info();
         si.setId(rs.getInt("id"));
         si.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         si.setState(rs.getInt("state"));
         si.setStyle(rs.getInt("style"));
 
         si.setMod_dstid(rs.getInt("mod_dstid"));
 
         si.setR(rs.getInt("r"));
         si.setG(rs.getInt("g"));
         si.setB(rs.getInt("b"));
 
         si.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
 
         si.setOrder_lvl(rs.getInt("order_lvl"));
 
         si.setOl_limit(rs.getInt("ol_limit"));
 
         list.add(si);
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
 
   public static ArrayList<Subarea_Info> getSubareaAllInfo()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("SELECT id,name,style,mod_dstid,state,r,g,b ,descr,order_lvl,ol_limit FROM `xiyou_sky_subarea_info`  order by order_lvl");
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Subarea_Info si = new Subarea_Info();
         si.setId(rs.getInt("id"));
         si.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         si.setState(rs.getInt("state"));
         si.setStyle(rs.getInt("style"));
 
         si.setMod_dstid(rs.getInt("mod_dstid"));
 
         si.setR(rs.getInt("r"));
         si.setG(rs.getInt("g"));
         si.setB(rs.getInt("b"));
 
         si.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
 
         si.setOrder_lvl(rs.getInt("order_lvl"));
 
         si.setOl_limit(rs.getInt("ol_limit"));
 
         list.add(si);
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
 
   public static ArrayList<Subarea_Info> common_getSubareaInfo()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement(Common_SELECT_SUBAREA);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Subarea_Info si = new Subarea_Info();
         si.setId(rs.getInt("id"));
         si.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         si.setState(rs.getInt("state"));
         si.setStyle(rs.getInt("style"));
 
         si.setUrl(Tools.getString_ISO_8859_1_to_gbk(rs.getString("url")));
 
         si.setR(rs.getInt("r"));
         si.setG(rs.getInt("g"));
         si.setB(rs.getInt("b"));
 
         si.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
 
         si.setOrder_lvl(rs.getInt("order_lvl"));
 
         si.setOl_limit(rs.getInt("ol_limit"));
 
         list.add(si);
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
 
   public static Integer getUserLastSub(long sky_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement(SELECT_USER_LAST_SUBAREA);
       pstmt.setLong(1, sky_id);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return new Integer(rs.getInt("subarea_id"));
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
     return new Integer(-1);
   }
 
   public static void setUser_Sub_Logon(long sky_id, int sub_id, int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
 
       pstmt = con.prepareStatement(DEL_USR_SUBAREA);
       pstmt.setLong(1, sky_id);
       pstmt.setInt(2, sub_id);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement(INSERT_USER_SUBAREA);
       pstmt.setLong(1, sky_id);
       pstmt.setInt(2, sub_id);
       pstmt.setInt(3, user_id);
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
 
   public static Integer getSiteImgType(int siteid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_IMG_TYPE);
       pstmt.setInt(1, siteid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         int img_type = 0;
 
         img_type = rs.getInt("fightscene");
 
         return new Integer(img_type);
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
 
   public static int getNPC_sex(int npc_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_NPC_SEX);
       pstmt.setInt(1, npc_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return rs.getInt("sex");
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
     return 1;
   }
 
   public static String[] getNPC_FTG_IMG(int npc_id)
   {
     String[] rtn = { "", "", "" };
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_NPC_FTG_IMG);
       pstmt.setInt(1, npc_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         int img_h = rs.getInt("h_img_id");
         int img_b = rs.getInt("b_img_id");
         int img_f = rs.getInt("f_img_id");
 
         String img_h_s = "";
         String img_b_s = "";
         String img_f_s = "";
 
         if (img_h > 0)
         {
           img_h_s = "h_" + img_h + ".sgp";
         }
 
         if (img_b > 0)
         {
           img_b_s = "b_" + img_b + ".sgp";
         }
 
         if (img_f > 0)
         {
           img_f_s = "f_" + img_f + ".sgp";
         }
 
         return new String[] { img_h_s, img_b_s, img_f_s };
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
     return rtn;
   }
 
   public static int add_guaguaka_log(long sky_id, Session ses)
   {
     int card_type = 0;
     int user_lvl = User.getLvl(ses.getSid());
 
     int rnd_int = rnd.nextInt(100);
 
     int card_num = 10000;
 
     if (user_lvl < 20)
     {
       if (rnd_int < 2)
       {
         card_type = 0;
       }
       else if (rnd_int < 4)
       {
         card_type = 1;
       }
       else if (rnd_int < 6)
       {
         card_type = 2;
       }
       else if (rnd_int < 8)
       {
         card_type = 3;
       }
       else if (rnd_int < 10)
       {
         card_type = 4;
       } else if (rnd_int < 12)
       {
         card_type = 5;
       } else if (rnd_int < 17)
       {
         card_type = 6;
       } else if (rnd_int < 27)
       {
         card_type = 7;
       }
       else if (rnd_int < 29)
       {
         card_type = 8;
       }
       else if (rnd_int < 34)
       {
         card_type = 9;
       }
       else if (rnd_int < 42)
       {
         card_type = 10;
       }
       else if (rnd_int < 52)
       {
         card_type = 11;
       }
       else if (rnd_int < 67)
       {
         card_type = 12;
       }
       else if (rnd_int < 69)
       {
         card_type = 13;
       }
       else if (rnd_int < 71)
       {
         card_type = 14;
       }
       else if (rnd_int < 74)
       {
         card_type = 15;
       }
       else if (rnd_int < 78)
       {
         card_type = 16;
       }
       else if (rnd_int < 83)
       {
         card_type = 17;
       }
       else if (rnd_int < 91)
       {
         card_type = 18;
       }
       else
       {
         card_type = 19;
       }
 
     }
     else if (rnd_int < 3)
     {
       card_type = 5;
     }
     else if (rnd_int < 8)
     {
       card_type = 6;
     }
     else if (rnd_int < 18)
     {
       card_type = 7;
     }
     else if (rnd_int < 21)
     {
       card_type = 8;
     }
     else if (rnd_int < 25)
     {
       card_type = 9;
     }
     else if (rnd_int < 30)
     {
       card_type = 10;
     }
     else if (rnd_int < 36)
     {
       card_type = 11;
     }
     else if (rnd_int < 46)
     {
       card_type = 12;
     } else if (rnd_int < 48)
     {
       card_type = 15;
     } else if (rnd_int < 53)
     {
       card_type = 16;
     }
     else if (rnd_int < 63)
     {
       card_type = 17;
     }
     else if (rnd_int < 78)
     {
       card_type = 18;
     }
     else {
       card_type = 19;
     }
 
     switch (card_type)
     {
     case 0:
       rnd_int = rnd.nextInt(10000);
       card_num = 10000 + rnd_int;
       break;
     case 1:
       rnd_int = rnd.nextInt(10000);
       card_num = 10000 + rnd_int;
       break;
     case 2:
       rnd_int = rnd.nextInt(10000);
       card_num = 10000 + rnd_int;
       break;
     case 3:
       rnd_int = rnd.nextInt(10000);
       card_num = 10000 + rnd_int;
       break;
     case 4:
       rnd_int = rnd.nextInt(10000);
       card_num = 10000 + rnd_int;
       break;
     case 5:
       rnd_int = rnd.nextInt(10000);
       card_num = 10000 + rnd_int;
       break;
     case 6:
       rnd_int = rnd.nextInt(10000);
       card_num = 10000 + rnd_int;
       break;
     case 7:
       rnd_int = rnd.nextInt(10000);
       card_num = 20000 + rnd_int;
       break;
     case 8:
       rnd_int = rnd.nextInt(10000);
       card_num = 10000 + rnd_int;
       break;
     case 9:
       rnd_int = rnd.nextInt(10000);
       card_num = 15000 + rnd_int;
       break;
     case 10:
       rnd_int = rnd.nextInt(10000);
       card_num = 15000 + rnd_int;
       break;
     case 11:
       rnd_int = rnd.nextInt(10000);
       card_num = 15000 + rnd_int;
       break;
     case 12:
       rnd_int = rnd.nextInt(10000);
       card_num = 20000 + rnd_int;
       break;
     case 13:
       rnd_int = rnd.nextInt(10000);
       card_num = 20000 + rnd_int;
       break;
     case 14:
       rnd_int = rnd.nextInt(10000);
       card_num = 20000 + rnd_int;
       break;
     case 15:
       rnd_int = rnd.nextInt(15000);
       card_num = 20000 + rnd_int;
       break;
     case 16:
       rnd_int = rnd.nextInt(15000);
       card_num = 20000 + rnd_int;
       break;
     case 17:
       rnd_int = rnd.nextInt(15000);
       card_num = 20000 + rnd_int;
       break;
     case 18:
       rnd_int = rnd.nextInt(15000);
       card_num = 20000 + rnd_int;
       break;
     case 19:
       rnd_int = rnd.nextInt(15000);
       card_num = 20000 + rnd_int;
     }
 
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(INSERT_GGK_LOG);
       pstmt.setLong(1, sky_id);
       pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
       pstmt.setString(3, Tools.getString_gbk_to_iso(SanGuoUtil.getSubarea_Name()));
       pstmt.setInt(4, ses.getRoleid());
       pstmt.setString(5, Tools.getString_gbk_to_iso(User.getRoleName(ses.getSid())));
       pstmt.setInt(6, card_type);
       pstmt.executeUpdate();
 
       pstmt.close();
       con.close();
 
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_GGK_INFO);
       pstmt.setInt(1, ses.getRoleid());
       pstmt.setInt(2, card_type);
       pstmt.setInt(3, card_num);
 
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
     return card_type;
   }
 
   public static int add_guaguaka_for_bukaHT(int role_id, int card_type)
   {
     int rnd_int = rnd.nextInt(100);
 
     int card_num = 10000;
 
     switch (card_type)
     {
     case 0:
       rnd_int = rnd.nextInt(10000);
       card_num = 10000 + rnd_int;
       break;
     case 1:
       rnd_int = rnd.nextInt(10000);
       card_num = 10000 + rnd_int;
       break;
     case 2:
       rnd_int = rnd.nextInt(10000);
       card_num = 10000 + rnd_int;
       break;
     case 3:
       rnd_int = rnd.nextInt(10000);
       card_num = 10000 + rnd_int;
       break;
     case 4:
       rnd_int = rnd.nextInt(10000);
       card_num = 20000 + rnd_int;
       break;
     case 5:
       rnd_int = rnd.nextInt(10000);
       card_num = 10000 + rnd_int;
       break;
     case 6:
       rnd_int = rnd.nextInt(10000);
       card_num = 15000 + rnd_int;
       break;
     case 7:
       rnd_int = rnd.nextInt(10000);
       card_num = 15000 + rnd_int;
       break;
     case 8:
       rnd_int = rnd.nextInt(10000);
       card_num = 15000 + rnd_int;
       break;
     case 9:
       rnd_int = rnd.nextInt(10000);
       card_num = 20000 + rnd_int;
       break;
     case 10:
       rnd_int = rnd.nextInt(10000);
       card_num = 20000 + rnd_int;
       break;
     case 11:
       rnd_int = rnd.nextInt(10000);
       card_num = 20000 + rnd_int;
       break;
     case 12:
       rnd_int = rnd.nextInt(15000);
       card_num = 20000 + rnd_int;
       break;
     case 13:
       rnd_int = rnd.nextInt(15000);
       card_num = 20000 + rnd_int;
       break;
     case 14:
       rnd_int = rnd.nextInt(15000);
       card_num = 20000 + rnd_int;
       break;
     case 15:
       rnd_int = rnd.nextInt(15000);
       card_num = 20000 + rnd_int;
     }
 
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_GGK_INFO);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, card_type);
       pstmt.setInt(3, card_num);
 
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
       catch (Exception localException4) {
       }
     }
     MTK_Logic.clearggk_info(role_id);
     return card_type;
   }
 
   public static GuaGuaKaLog get_guaguaka_log(long sky_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_GGK_LOG_BY_SKYID);
       pstmt.setLong(1, sky_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         GuaGuaKaLog ggkl = new GuaGuaKaLog();
         ggkl.setSky_id(rs.getLong("sky_id"));
         ggkl.setSubarea_id(rs.getInt("subarea_id"));
         ggkl.setSubarea_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("subarea_name")));
         ggkl.setRole_id(rs.getInt("role_id"));
         ggkl.setRole_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("role_name")));
         ggkl.setCard_type(rs.getInt("type"));
         ggkl.setDate(rs.getTimestamp("creation_date"));
 
         return ggkl;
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
 
   public static GuaGuaKa_Info get_guaguaka_info(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SEL_GGK_INFO_BY_ROLEID);
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         GuaGuaKa_Info ggk = new GuaGuaKa_Info();
         ggk.setRole_id(rs.getInt("role_id"));
         ggk.setCard_type(rs.getInt("card_type"));
         ggk.setNum(rs.getInt("num"));
         ggk.setState(rs.getInt("state"));
 
         return ggk;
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
 
   public static int update_ggk_state(int role_id, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_GGK_STATE);
       pstmt.setInt(1, state);
       pstmt.setInt(2, role_id);
 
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
 
   public static ArrayList<GuaGuaKa_Info> get_ggk_list()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SEL_GGK_TOP3_LIST);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         GuaGuaKa_Info ggk = new GuaGuaKa_Info();
         ggk.setRole_id(rs.getInt("role_id"));
         ggk.setCard_type(rs.getInt("card_type"));
         ggk.setNum(rs.getInt("num"));
         ggk.setState(rs.getInt("state"));
 
         UserRole ur = TempLogic.getUserRoleBuf(ggk.getRole_id());
         ggk.setName(ur.getName());
 
         list.add(ggk);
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
 
   public static ArrayList<GuaGuaKa_Info> get_ggk_list_For_ht()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SEL_GGK_TOP10_LIST_FOR_HT);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         GuaGuaKa_Info ggk = new GuaGuaKa_Info();
         ggk.setRole_id(rs.getInt("role_id"));
         ggk.setCard_type(rs.getInt("card_type"));
         ggk.setNum(rs.getInt("num"));
         ggk.setState(rs.getInt("state"));
 
         UserRole ur = TempLogic.getUserRoleBuf(ggk.getRole_id());
         ggk.setName(ur.getName());
 
         list.add(ggk);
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
 
   public static int get_zqhd_bm_type_ByRoleid(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SEL_ZQHD_BM_TYPE);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return rs.getInt("type");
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
 
   public static int add_zqhd_bm(int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(ADD_ZQHD_BM);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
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
 
   public static ArrayList<GuaGuaKaLog> get_zqhd_cardGetList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_ZQHD_GETCARDLIST);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         GuaGuaKaLog ggk = new GuaGuaKaLog();
         ggk.setSky_id(rs.getLong("skyid"));
         ggk.setSubarea_id(rs.getInt("subareaid"));
         ggk.setSubarea_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("subareaname")));
 
         ggk.setRole_id(rs.getInt("roleid"));
         ggk.setRole_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
 
         ggk.setDate(rs.getTimestamp("creation_date"));
 
         list.add(ggk);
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
 
   public static boolean check_has_getCard_by_SKYID(long skyid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_ZQHD_GETCARD_BY_SKYID);
       pstmt.setLong(1, skyid);
       rs = pstmt.executeQuery();
 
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
 
   public static boolean check_zqCard_count_By_type(int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int c = 500;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_ZQHD_COUNT_BY_TYPE);
       pstmt.setLong(1, type);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         c = rs.getInt("c");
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
       }
       catch (Exception localException6)
       {
       }
     }
     if (c < 500) {
       return true;
     }
     return false;
   }
 
   public static int add_ZQ_Card(long skyid, int roleid, String name, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(ADD_ZQHD_CARD);
 
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, SanGuoUtil.getSubAreaId());
       pstmt.setString(3, Tools.getString_gbk_to_iso(SanGuoUtil.getSubarea_Name()));
       pstmt.setInt(4, roleid);
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(6, type);
 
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
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int getZQCARD_COUNT()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int c = 0;
 
     label159: 
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_ZQHD_GETCARDLIST_COUNT);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         c = rs.getInt("c");
 
         if (c <= 60)
           break label159;
         c = c * 2 + c % 2;
 
         if (c <= 3000)
           break label159;
         c = 3000;
       }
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
       }
       catch (Exception localException6) {
       }
     }
     return c;
   }
 
   public static int[] getZQCARD_COUNT_Type()
   {
     int[] rtn = new int[6];
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int c = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_ZQHD_GETCARDLIST_COUNT_TYPE);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int type = rs.getInt("type");
         c = rs.getInt("c");
         if ((type > 0) && (type < 6))
         {
           if (c > 60)
           {
             rtn[type] = (c * 2 + c % 2);
             if (rtn[type] > 1000)
             {
               rtn[type] = 1000;
             }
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
     return rtn;
   }
 
   public static YDCard_Info getZQCard_info(long skyid, int roleid)
   {
     YDCard_Info rtn = null;
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int c = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_ZQCARD_INFO);
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
       pstmt.setInt(3, roleid);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn = new YDCard_Info();
         rtn.setState(rs.getInt("state"));
         rtn.setCardnum(rs.getString("cardnum"));
         rtn.setCardpwd(rs.getString("cardpwd"));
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
     return rtn;
   }
 
   public static int update_ZQCard_state(long skyid, int roleid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int c = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(UPDATE_ZQCARD_STATE);
       pstmt.setLong(1, state);
       pstmt.setLong(2, skyid);
       pstmt.setInt(3, SanGuoUtil.SUBAREA_ID);
       pstmt.setInt(4, roleid);
 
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
 
   public static int add_ZQ_Help(long skyid, int roleid, String name, String content)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(ADD_ZQHD_HELP);
 
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, SanGuoUtil.getSubAreaId());
       pstmt.setString(3, Tools.getString_gbk_to_iso(SanGuoUtil.getSubarea_Name()));
       pstmt.setInt(4, roleid);
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
       pstmt.setString(6, Tools.getString_gbk_to_iso(content));
 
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
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static void check_ZQHD_msg()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int c = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_ZQCARD_MSG);
       pstmt.setInt(1, SanGuoUtil.SUBAREA_ID);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int id = rs.getInt("id");
         int roleid = rs.getInt("roleid");
         String content = Tools.getString_ISO_8859_1_to_gbk(rs.getString("content"));
 
         ChatLogic.addPrivateChat(1000, "系统", roleid, "", content);
 
         update_ZQHD_msg_state(id, 1);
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
 
   public static int update_ZQHD_msg_state(int id, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(UPDATE_ZQ_MSG_STATE);
       pstmt.setInt(1, state);
       pstmt.setInt(2, id);
 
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
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static GuaGuaKaLog getZQ_info_By_Skyid(long skyid)
   {
     GuaGuaKaLog rtn = null;
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_ZQCARD_INFO_BY_SKYID);
       pstmt.setLong(1, skyid);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn = new GuaGuaKaLog();
         rtn.setSky_id(rs.getLong("skyid"));
         rtn.setSubarea_id(rs.getInt("subareaid"));
         rtn.setRole_id(rs.getInt("roleid"));
 
         rtn.setSubarea_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("subareaname")));
         rtn.setRole_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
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
     return rtn;
   }
 
   public static int update_CZ_Card_state(long skyid, int roleid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int c = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(UPDATE_CZ_CARD_STATE);
       pstmt.setLong(1, state);
       pstmt.setLong(2, skyid);
       pstmt.setInt(3, SanGuoUtil.getSubAreaId());
       pstmt.setInt(4, roleid);
 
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
 
   public static YDCard_Info getCZCard_info(long skyid, int roleid)
   {
     YDCard_Info rtn = null;
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int c = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_CZ_CARD_INFO);
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, SanGuoUtil.getSubAreaId());
       pstmt.setInt(3, roleid);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn = new YDCard_Info();
         rtn.setState(rs.getInt("state"));
         rtn.setCardnum(rs.getString("cardnum"));
         rtn.setCardpwd(rs.getString("cardpwd"));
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
     return rtn;
   }
 
   public static int add_CZ_Card(long skyid, int roleid, String name, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(ADD_CZ_CARD);
 
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, SanGuoUtil.getSubAreaId());
       pstmt.setString(3, Tools.getString_gbk_to_iso(SanGuoUtil.getSubarea_Name()));
       pstmt.setInt(4, roleid);
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(6, type);
 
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
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static boolean check_has_getCZCard_by_SKYID(long skyid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_GET_CZ_CARD_BY_SKYID);
       pstmt.setLong(1, skyid);
       rs = pstmt.executeQuery();
 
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
 
   public static int add_CZCrad_Help(long skyid, int roleid, String name, String content)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(ADD_CZ_CARD_HELP);
 
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, SanGuoUtil.getSubAreaId());
       pstmt.setString(3, Tools.getString_gbk_to_iso(SanGuoUtil.getSubarea_Name()));
       pstmt.setInt(4, roleid);
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
       pstmt.setString(6, Tools.getString_gbk_to_iso(content));
 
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
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static boolean has_Get_Free_Lottery(long skyid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_MASTER_HAS_GET_FREE_LOTTERY);
       pstmt.setLong(1, skyid);
       rs = pstmt.executeQuery();
 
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
 
   public static int add_User_Lottery(int roleid, int state, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(ADD_LOTTERY);
 
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, state);
       pstmt.setInt(3, type);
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
 
   public static int add_User_Lottery_Free(long skyid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(ADD_MASTERLOTTERY_FREE);
       pstmt.setLong(1, skyid);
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
 
   public static int update_master_lottery_count(int count, int day)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(ADD_MASTER_LOTTERY_COUNT);
       pstmt.setInt(1, count);
       pstmt.setInt(2, day);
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
 
   public static int get_master_lottery_count(int day)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_MASTER_LOTTERY_COUNT);
       pstmt.setInt(1, day);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return rs.getInt("count");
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
 
   public static ArrayList<LotteryMTKBean> getUserLotteryList(int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SEL_USER_LOTTERY_INFO);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         LotteryMTKBean bean = new LotteryMTKBean();
 
         bean.setId(rs.getInt("id"));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setState(rs.getInt("state"));
         bean.setNr(rs.getInt("nr"));
         bean.setType(rs.getInt("type"));
 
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
 
   public static int update_25lottery(int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_25LOTTERY);
       pstmt.setInt(1, type);
       pstmt.setInt(2, roleid);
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
 
   public static LotteryMTKBean getLotteryInfo(int role_id, int id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     LotteryMTKBean bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SEL_LOTTERY_INFO_BY_ID);
       pstmt.setInt(1, id);
       pstmt.setInt(2, role_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new LotteryMTKBean();
 
         bean.setId(rs.getInt("id"));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setState(rs.getInt("state"));
         bean.setNr(rs.getInt("nr"));
         bean.setType(rs.getInt("type"));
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
 
   public static int update_lottery_state_and_NR(int id, int state, int nr)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_LOTTERY_STATE_AND_NR);
       pstmt.setInt(1, state);
       pstmt.setInt(2, nr);
       pstmt.setInt(3, id);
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
 
   public static ArrayList<LotteryMTKBean> get_State0_LotteryList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SEL_STATE0_LOTTERY_LIST);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         LotteryMTKBean bean = new LotteryMTKBean();
 
         bean.setId(rs.getInt("id"));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setState(rs.getInt("state"));
         bean.setNr(rs.getInt("nr"));
         bean.setType(rs.getInt("type"));
 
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
 
   public static int add_master_lottery_msg(int l_id, int nr, int roleid, String name, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(ADD_MASTER_LOTTERY_MSG);
 
       pstmt.setInt(1, SanGuoUtil.SUBAREA_ID);
       pstmt.setString(2, Tools.getString_gbk_to_iso(SanGuoUtil.SUBAREA_NAME));
       pstmt.setInt(3, l_id);
       pstmt.setInt(4, roleid);
       pstmt.setInt(5, type);
       pstmt.setInt(6, nr);
       pstmt.setString(7, Tools.getString_gbk_to_iso(name));
 
       pstmt.executeUpdate();
 
       MTK_Logic.clear_MasterLotteryMsgs_Buf();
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
 
   public static ArrayList<String[]> getMasterLotteryMsgs(int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     SimpleDateFormat df = new SimpleDateFormat("HH:mm ");
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_MASTER_LOTTERY_MSG);
       pstmt.setInt(1, type);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         String name = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
         int subid = rs.getInt("subid");
         String subname = Tools.getString_ISO_8859_1_to_gbk(rs.getString("subname"));
         int nr = rs.getInt("nr");
         String time = df.format(rs.getTimestamp("creation_date"));
 
         String msg = time + name + (subid == SanGuoUtil.SUBAREA_ID ? "" : new StringBuilder("(").append(subname).append(")").toString());
         String msg2 = "获得" + LotteryMTKBean.nr_name[nr];
 
         String[] n = new String[2];
         n[0] = msg;
         n[1] = msg2;
 
         list.add(n);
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
 
   public static int add_master_lottery_sj(int roleid, String name, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(ADD_MASTER_LOTTERY_SJ);
 
       pstmt.setInt(1, type);
       pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
       pstmt.setString(3, Tools.getString_gbk_to_iso(SanGuoUtil.SUBAREA_NAME));
       pstmt.setInt(4, roleid);
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
 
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
 
   public static int getMasterSJ_count(int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_MASTER_LOTTERY_SJ_COUNT);
       pstmt.setInt(1, type);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         rtn = rs.getInt("c");
       }
     } catch (Exception e) {
       e.printStackTrace();
       return 99;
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
 
   public static int getMasterCard_count(int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_MASTER_CARD_COUNT);
       pstmt.setInt(1, type);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         rtn = rs.getInt("c");
       }
     } catch (Exception e) {
       e.printStackTrace();
       return 9999;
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
 
   public static int process_K_Card_FF()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_K_CARD_1);
       pstmt.setInt(1, SanGuoUtil.SUBAREA_ID);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         int roleid = rs.getInt("roleid");
         long skyid = rs.getLong("skyid");
         process_K_Card_FF_by_roleid(roleid, skyid);
       }
     }
     catch (Exception e)
     {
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
     return 1;
   }
 
   public static void process_K_Card_FF_by_roleid(int roleid, long skyid)
   {
     ChatLogic.addPrivateChat(1000, "系统", roleid, "", "恭喜您在本次冲级大赛中名列前茅,率先达到35级!现已获得2000K币奖励!祝您游戏开心!");
 
     Goods_Logic.userAddGoods(roleid, 290, -2, 90);
 
     update_K_card_state(skyid);
   }
 
   public static int update_K_card_state(long skyid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(UPDATE_K_CARD_STATE_TO_2);
       pstmt.setLong(1, skyid);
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
       } catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static int save_online2H(int roleid, int day)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_ONLINE_2H);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, day);
       pstmt.executeUpdate();
 
       MTK_Logic.clear_online2H_days_buf(roleid);
     }
     catch (Exception e) {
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
 
   public static int get_online2H_days(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ONLINE_2H_DAYS);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         return rs.getInt("c");
       }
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
 
   public static Vector<Integer> get_online2H_list(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Vector c = new Vector();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ONLINE_2H_LIST);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
 
       while (rs.next())
         c.add(new Integer(rs.getInt("day")));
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
     return c;
   }
 
   public static int save_online1H(int roleid, int day)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_ONLINE_1H);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, day);
       pstmt.executeUpdate();
 
       MTK_Logic.clear_online2H_days_buf(roleid);
     }
     catch (Exception e) {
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
 
   public static int get_online1H_days(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ONLINE_1H_DAYS);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         return rs.getInt("c");
       }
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
 
   public static Vector<Integer> get_online1H_list(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Vector c = new Vector();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ONLINE_1H_LIST);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
 
       while (rs.next())
         c.add(new Integer(rs.getInt("day")));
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
     return c;
   }
 
   public static boolean exHD_PresentByRoleid(int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_HD_PRESENT_TYPE);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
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
 
   public static boolean add_HD_Present_logs(int roleid, int type, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_HD_PRESENT_LOG);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, type);
       pstmt.setInt(3, state);
       pstmt.executeUpdate();
 
       MTK_Logic.clear_exHD_PresentByRoleid(roleid, type);
     }
     catch (Exception e) {
       e.printStackTrace();
       return true;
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
     return false;
   }
 
   public static YXHD_Bean get_yxhd_bm_state_BySKYID(long skyid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_YXHD_INFO_BY_SKYID);
       pstmt.setLong(1, skyid);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         YXHD_Bean bean = new YXHD_Bean();
 
         bean.setSub_id(rs.getInt("sub_id"));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setSub_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("sub_name")));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setState(rs.getInt("state"));
 
         return bean;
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
 
   public static int add_yxhd_bm_info(int roleid, String name, long skyid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(ADD_YXHD_BM);
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
       pstmt.setString(3, Tools.getString_gbk_to_iso(SanGuoUtil.SUBAREA_NAME));
       pstmt.setInt(4, roleid);
       pstmt.setString(5, Tools.getString_gbk_to_iso(name));
 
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
 
   public static int get_yxhd_card(int roleid, long skyid, String phone)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int c = 0;
     int r = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_YXHD_FREE_CARD_ID);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         c = rs.getInt("c");
       }
       if (c >= 27500)
       {
         return -5;
       }
 
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement(INSERT_YXHD_CARD);
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
       pstmt.setInt(3, roleid);
       pstmt.setString(4, phone);
 
       pstmt.executeUpdate();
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
 
   public static int has_yxhd_card(long skyid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_YXHD_CARD_BY_SKYID);
       pstmt.setLong(1, skyid);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         return -3;
       }
 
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
 
   public static int update_yxhd_bm_state(long skyid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(UPDATE_YXHD_INFO_STATE);
 
       pstmt.setInt(1, state);
       pstmt.setLong(2, skyid);
 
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
 
   public static int get_yxhd_last_card()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_YXHD_CARD_LAST_NUM);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         return 27500 - rs.getInt("c");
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
     catch (Exception localException12) {
     }
     return 0;
   }
 
   public static YDCard_Info getYXHD_Card_info(long skyid, int roleid)
   {
     YDCard_Info rtn = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int c = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_YXHD_CARD_INFO);
       pstmt.setLong(1, skyid);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn = new YDCard_Info();
         rtn.setState(rs.getInt("state"));
         rtn.setCardnum(rs.getString("cardnum"));
         rtn.setCardpwd(rs.getString("cardpwd"));
         rtn.setSkyid(skyid);
         rtn.setRoleid(rs.getInt("roleid"));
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
     return rtn;
   }
 
   public static int getYXHD_Card_JH_count()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int c = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_YXHD_CARD_JH_COUNT);
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return rs.getInt("c");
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
 
     return c;
   }
 
   public static YDCard_Info getYXHD_Card_info_for_PWD(long skyid, int roleid)
   {
     YDCard_Info rtn = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int c = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_YXHD_CARD_INFO_FOR_PWD);
       pstmt.setLong(1, skyid);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn = new YDCard_Info();
         rtn.setState(rs.getInt("state"));
         rtn.setCardnum(rs.getString("cardnum"));
         rtn.setCardpwd(rs.getString("cardpwd"));
         rtn.setSkyid(skyid);
         rtn.setRoleid(rs.getInt("roleid"));
         rtn.setType(rs.getInt("b"));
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
       catch (Exception localException6)
       {
       }
     }
     return rtn;
   }
 
   public static int update_yxhd_card_state(long skyid, int roleid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int c = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(UPDATE_YXHD_CARD_STATE);
       pstmt.setInt(1, state);
       pstmt.setLong(2, skyid);
 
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
 
   public static YDCard_Info getSKY_Card_info(long skyid, int roleid, int money)
   {
     YDCard_Info rtn = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int c = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_SKY_CZCARD_INFO);
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, money);
       pstmt.setInt(4, SanGuoUtil.SKY_CZ_CARD_HD_ID);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn = new YDCard_Info();
         rtn.setState(rs.getInt("state"));
         rtn.setCardnum(rs.getString("cardnum"));
         rtn.setCardpwd(rs.getString("cardpwd"));
         rtn.setSkyid(skyid);
         rtn.setRoleid(rs.getInt("roleid"));
         rtn.setPhone(rs.getString("phone"));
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
     return rtn;
   }
 
   public static int update_SKY_card_state_phone(long skyid, int roleid, int money, int state, String phone_nums)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int c = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(UPDATE_SKY_CARD_STATE_PHONE);
       pstmt.setInt(1, state);
       pstmt.setString(2, phone_nums);
       pstmt.setLong(3, skyid);
       pstmt.setInt(4, roleid);
       pstmt.setInt(5, money);
       pstmt.setInt(6, SanGuoUtil.SKY_CZ_CARD_HD_ID);
 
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
 
   public static int add_SKY_card(int roleid, long skyid, int money, String name)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
 
       pstmt = con.prepareStatement(INSERT_SKY_CARD);
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
       pstmt.setInt(3, roleid);
       pstmt.setInt(4, money);
       pstmt.setInt(5, SanGuoUtil.SKY_CZ_CARD_HD_ID);
       pstmt.setString(6, Tools.getString_gbk_to_iso(name));
       pstmt.setString(7, Tools.getString_gbk_to_iso(SanGuoUtil.SUBAREA_NAME));
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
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
     return 1;
   }
 
   public static int add_jq(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_jq);
       pstmt.setInt(1, roleid);
       pstmt.executeUpdate();
     } catch (Exception e) {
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
     return 1;
   }
 
   public static int getStateByjqid(int jqid)
   {
     int state = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(sel_jqstate);
       pstmt.setInt(1, jqid);
       rs = pstmt.executeQuery();
       if (rs.next())
         state = rs.getInt("state");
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
     return state;
   }
 
   public static ArrayList<ZNQ_JQBean> getznq_award(int roleid)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ZNQ_JQBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SEL_ZNQ_award);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new ZNQ_JQBean();
         bean.setJqid(rs.getInt("jqid"));
         bean.setRoleid(roleid);
         bean.setAwardid(rs.getInt("awardid"));
         bean.setState(rs.getInt("state"));
         bean.setCreate_date(Tools.getString_ISO_8859_1_to_gbk(rs.getString("create_date")));
         bean.setUpdate_date(Tools.getString_ISO_8859_1_to_gbk(rs.getString("update_date")));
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
 
   public static int SEL_jqnum_by_roleid(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SEL_jqnum_by_roleid);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt("count");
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
 
   public static int check_good_is_award(int gid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(check_award_bygid);
       pstmt.setInt(1, gid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt("count");
     }
     catch (Exception e) {
       e.printStackTrace();
       return 3000;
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
     return count;
   }
 
   public static int check_role_is_award(int subid, int roleid, int awardid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(check_role_is_award);
       pstmt.setInt(1, subid);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, awardid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt("count");
     }
     catch (Exception e) {
       e.printStackTrace();
       return 2;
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
     return count;
   }
 
   public static int select_jqnum()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(select_jqnum);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt("count");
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
     return count;
   }
 
   public static int update_mainarea_jq(int subid, int num)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     PreparedStatement pstmt1 = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(sel_mainarea_jqnum);
       pstmt.setInt(1, subid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         pstmt1 = con.prepareStatement(update_mainarea_jqnum);
         pstmt1.setInt(1, num);
         pstmt1.setInt(2, subid);
         pstmt1.executeUpdate();
       } else {
         pstmt1 = con.prepareStatement(insert_mainarea_jqnum);
         pstmt1.setInt(1, subid);
         pstmt1.setInt(2, num);
         pstmt1.executeUpdate();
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
         pstmt1.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       }
       catch (Exception localException6) {
       }
     }
     return 1;
   }
 
   public static int update_subarea_award(int roleid, int jqid, int awardid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(update_subaeara_award);
       pstmt.setLong(1, awardid);
       pstmt.setInt(2, roleid);
       pstmt.setLong(3, jqid);
       pstmt.executeUpdate();
     } catch (Exception e) {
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
       }
       catch (Exception localException6) {
       }
     }
     return 1;
   }
 
   public static int insert_mainarea_award(long skyid, int subid, String subname, int roleid, String rolename, int awardid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(insert_mainarea_award);
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, subid);
       pstmt.setString(3, Tools.getString_gbk_to_iso(subname));
       pstmt.setInt(4, roleid);
       pstmt.setString(5, Tools.getString_gbk_to_iso(rolename));
       pstmt.setInt(6, awardid);
       pstmt.executeUpdate();
     } catch (Exception e) {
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
       }
       catch (Exception localException6) {
       }
     }
     return 1;
   }
 
   public static ArrayList<ZNQ_JQBean> select_mainarea_award()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ZNQ_JQBean bean = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(select_mainarea_award);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new ZNQ_JQBean();
         bean.setAwardid(rs.getInt("awardid"));
         bean.setSubid(rs.getInt("subid"));
         bean.setSubname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("subname")));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setRolename(Tools.getString_ISO_8859_1_to_gbk(rs.getString("rolename")));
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
 
   public static ArrayList<ZNQ_JQBean> select_mainarea_award_orderby_awardid()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ZNQ_JQBean bean = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(select_mainarea_award_orderby_awardid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new ZNQ_JQBean();
         bean.setAwardid(rs.getInt("awardid"));
         bean.setSubid(rs.getInt("subid"));
         bean.setSubname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("subname")));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setRolename(Tools.getString_ISO_8859_1_to_gbk(rs.getString("rolename")));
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
 
   public static int get_mainarea_jqnum()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(get_mainarea_jqnum);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt("count");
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
     return count;
   }
 
   public static ArrayList<ZNQ_JQBean> get_main_area_awardinfo(String time)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ZNQ_JQBean bean = null;
 
     String SEL_mainarea_awardinfo = "select * from sanguo_one_zn_mainarea_award  WHERE TO_DAYS(NOW()) - TO_DAYS(creation_date) <1 and creation_date >'" + time + "' order by creation_date desc";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_mainarea_awardinfo);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new ZNQ_JQBean();
         bean.setAwardid(rs.getInt("awardid"));
         bean.setSubid(rs.getInt("subid"));
         bean.setSubname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("subname")));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setRolename(Tools.getString_ISO_8859_1_to_gbk(rs.getString("rolename")));
         bean.setCreate_date(Tools.getString_ISO_8859_1_to_gbk(rs.getString("creation_date")));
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
 
   public static int get_hd_state(long skyid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int state = -1;
     String SEL_mainarea_awardinfo = "select * from sky_temp5 where skyid =? ";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_mainarea_awardinfo);
       pstmt.setLong(1, skyid);
       rs = pstmt.executeQuery();
       if (rs.next())
         state = rs.getInt("state");
     }
     catch (Exception e) {
       e.printStackTrace();
       return -1;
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
     return state;
   }
 
   public static int update_hd_state(long skyid, int roleid, int subid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(update_hd_state);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, subid);
       pstmt.setInt(3, state);
       pstmt.setLong(4, skyid);
       pstmt.executeUpdate();
     } catch (Exception e) {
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
       }
       catch (Exception localException6) {
       }
     }
     return 1;
   }
 
   public static ArrayList<VoteCountBean> getVoteCount()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     String getVoteCount = "select * from sanguo_votecount order by time desc ";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(getVoteCount);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         VoteCountBean bean = new VoteCountBean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setTime(rs.getInt("time"));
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
 
   public static int updateVoteCount(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     String updateVoteCount = "update   sanguo_votecount  set time=time+1 where id =?";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(updateVoteCount);
       pstmt.setInt(1, id);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return -1;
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
   public static int insertVote(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     String insertVoteCount = "insert into  xiyou_vote_state values(?,1)";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(insertVoteCount);
       pstmt.setInt(1, roleid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return -1;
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
 
   public static boolean is_Vote(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean n = false;
     String is_vote = "select * from  xiyou_vote_state where roleid=?";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(is_vote);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         n = true;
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
     return n;
   }
 
   public static Integer GetFeastPresentCount(int roleid, int month, int day, int gid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int time = 20000;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select num from xiyou_user_feast_present_logs where roleid= ? and  month=?  and day=?  and gid=? ");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, month);
       pstmt.setInt(3, day);
       pstmt.setInt(4, gid);
       rs = pstmt.executeQuery();
       if (rs.next())
         time = rs.getInt("num");
       else
         time = 0;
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
     return Integer.valueOf(time);
   }
 
   public static Integer GetFeastPresentUseCount(int roleid, int month, int day, int gid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int time = 20000;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select Use_time from xiyou_user_feast_present_logs where roleid= ? and  month=?  and day=?  and gid=? ");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, month);
       pstmt.setInt(3, day);
       pstmt.setInt(4, gid);
       rs = pstmt.executeQuery();
       if (rs.next())
         time = rs.getInt("Use_time");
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
     return Integer.valueOf(time);
   }
 
   public static Integer UpdateFeastPresentUseCount(int roleid, int month, int day, int gid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_feast_present_logs set Use_time=Use_time+1 ,update_date =now() where roleid=" + roleid + " and  month=" + month + "  and day=" + day + " and gid=" + gid);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, month);
       pstmt.setInt(3, day);
       pstmt.setInt(4, gid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       Integer localInteger = Integer.valueOf(-1); return localInteger;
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
     return Integer.valueOf(1);
   }
 
   public static Integer insertFeastPresentLogs(int roleid, int month, int day, int gid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select num from xiyou_user_feast_present_logs where roleid= ? and  month=?  and day=?  and gid=? ");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, month);
       pstmt.setInt(3, day);
       pstmt.setInt(4, gid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         pstmt = con.prepareStatement("update xiyou_user_feast_present_logs set num=num+1 ,update_date =now() where roleid=" + roleid + " and  month=" + month + "  and day=" + day + " and gid=" + gid);
         pstmt.executeUpdate();
       } else {
         pstmt = con.prepareStatement("insert into xiyou_user_feast_present_logs  values(" + roleid + "," + month + "," + day + "," + gid + ",1,0,now(),now())");
         pstmt.executeUpdate();
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       Integer localInteger = Integer.valueOf(-1); return localInteger;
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
     return Integer.valueOf(1);
   }
 
   public static int check_ios_paylogs(String iosid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ClnVersionBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SEL_IOS_PAY_ID_BY_RDATA);
       pstmt.setString(1, iosid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return 1;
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
 
   public static int insert_IOS_order(String data, String ssid, int roleid, int subid, String iosid)
   {
     return insert_IOS_order(data, ssid, roleid, subid, 0, iosid);
   }
 
   public static synchronized int insert_IOS_order(String data, String ssid, int roleid, int subid, int cid, String iosid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_IOS_ORDER);
       pstmt.setString(1, data);
       pstmt.setString(2, ssid);
       pstmt.setInt(3, roleid);
       pstmt.setInt(4, subid);
       pstmt.setInt(5, cid);
       pstmt.setString(6, iosid);
       pstmt.executeUpdate();
 
       pstmt.close();
 
       pstmt = con.prepareStatement(SEL_IOS_ORDER_MAX);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn = rs.getInt("m");
       }
 
       return rtn;
     }
     catch (Exception e) {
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
       catch (Exception localException9) {
       }
     }
     return -9;
   }
 
   public static int update_IOS_order_state(int oid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_IOS_STATE);
       pstmt.setInt(1, state);
       pstmt.setInt(2, oid);
 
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.mtk.db.MTK_DAO
 * JD-Core Version:    0.6.2
 */