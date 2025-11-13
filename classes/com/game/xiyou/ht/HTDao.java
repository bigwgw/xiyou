 package com.game.xiyou.ht;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.Edition_version;
 import com.game.xiyou.bean.GM_Mail_Bean;
 import com.game.xiyou.bean.GM_Msg;
 import com.game.xiyou.bean.GM_Msg_Case;
 import com.game.xiyou.bean.Gm_Log_Bean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.OffMessage;
 import com.game.xiyou.bean.Order_Bean;
 import com.game.xiyou.bean.PasswordRecords;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.UserMission;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.VipRoleGetCortege;
 import com.game.xiyou.bean.VipRoleGetPrize;
 import com.game.xiyou.db.ArmingDAO;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.YDCard_Info;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.forum.bean.UserBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.io.PrintStream;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.Hashtable;
 
 public class HTDao
 {
   public static String DB_NAME_33 = "jdbc/fj";
   public static final String UPDATE_USER_CID = " update user set cid=0 where id=? and phone <>'' ";
   public static final String UPDATE_USER_PHONE = " update user set phone=?,password=? where id=?  ";
   public static final String SELECT_USER_PHONE_PWD_FOR_MAIN = "SELECT  phone,password,cid,merchant_user  FROM user where id=?";
   public static final String SELECT_CASE_SCORE_TJ = "SELECT  score,count(1) as c FROM sanguo_gm_msg   where gm_id=? and  month(now())=month(update_date) and year(now())=year(update_date) group by score ";
   public static final String SELECT_DAY_CZ_LIST = "SELECT A.user_id, B.name,sum(A.gold) as g  FROM xiyou_log_gold  as A ,xiyou_user_role as B where A.type<5 and A.user_id=B.id and to_days(now())=to_days(A.creation_date) group by A.user_id order by g desc";
   public static final String SELECT_ARMINGCLASS_BY_TYPE = "select class_id,name,level from xiyou_arming_class where type_id=? order by class_id";
   public static final String SELECT_PAY_LOG = "SELECT  money,rmb,paytype,payphone,state,creation_date,confirm_date,cardnum,cid,cardpassword FROM xiyou_pay where userid=? order by creation_date desc  limit ?,50";
   public static final String SELECT_BANK_ORDER = "SELECT id,user_id,count,price,creation_date,(count-cj_count)*price as s from xiyou_gold_order_buy  where user_id=? and state<2 order by id desc  limit ?,50";
   public static final String SELECT_PAY_LOG_BY_CARDNUM = "SELECT  userid,rmb,payphone,state,creation_date,confirm_date FROM xiyou_pay where paytype=1 and cardnum = ? order by creation_date desc ";
   public static final String SELECT_ROLE_SID = "select B.sid from xiyou_user_role as A , user_session as B where A.id=? and A.user_id=B.userid ";
   public static final String SELECT_CHECK_GM_PW = "select id from sanguo_gm_info where user=? and pwd=? ";
   public static final String SELECT_GM_LVL = "select lvl from sanguo_gm_info where id=? ";
   public static final String INSERT_GM_LOG = "insert into xiyou_gm_log (gm_id,creation_date,type,user_id,user_name,descr,num,area,descr_type,namepass)values(?,now(),?,?,?,?,?,?,?,?)";
   public static final String INSERT_GM_LOG_TO_MASTER = "insert into sanguo_gm_log (gm_id,creation_date,type,user_id,user_name,descr,num,subarea_id,descr_type)values(?,now(),?,?,?,?,?,?,?)";
   public static final String SEL_GM_GOLD_PR = "select gold from sanguo_gm_info where id=?";
   public static final String DES_GM_GOLD_PR = "update sanguo_gm_info set gold=gold-? where id=?";
   public static final String SELECT_GM_LOG_BY_TYPE = "SELECT gm_id,creation_date,type,user_id,user_name,descr,num from xiyou_gm_log where type =? and area=? order by  creation_date desc limit ?,100";
   private static final String SELECT_USER_MESSAGE = "select from_rid,to_rid,offmessage,from_username,to_username,message,creation_date from xiyou_user_message where (to_rid = ? and from_rid>1000) or from_rid = ? order by creation_date desc limit ?,15";
   private static final String SELECT_USER_MAIL_THINGS_F = "SELECT A.id,A.from_uid,A.to_uid,A.body,A.state,A.creation_date,B.money,B.num,B.thing_type,B.thing_id FROM xiyou_mail as A, xiyou_mail_attachment as B   where A.id=B.mail_id and A.from_uid=? order by A.creation_date desc limit ?,15 ";
   private static final String SELECT_USER_MAIL_THINGS_S = "SELECT A.id,A.from_uid,A.to_uid,A.body,A.state,A.creation_date,B.money,B.num,B.thing_type,B.thing_id FROM xiyou_mail as A, xiyou_mail_attachment as B   where A.id=B.mail_id and  A.to_uid=? order by A.creation_date desc limit ?,15 ";
   private static final String SELECT_USER_MISSION = "select user_id,id,mission_state,name,npc_id from user_mission_state as A,mission as B where   A.mission_id=B.id and  A.user_id=? ";
   private static final String UPDATE_ROLE_NAME = "update xiyou_user_role set name=? where id=?";
   public static final String INSERT_GM_CASE = "insert into sanguo_gm_msg (user_id,gm_id,user_name,content,state,creation_date)values(?,?,?,?,1,now())";
   private static final String SELECT_GM_CASE = "select id,user_id,gm_id,user_name,content,state,score,creation_date,has_new from sanguo_gm_msg where state>0 and gm_id=? order by id";
   private static final String SELECT_GM_CASE_ID_BY_USERID = "select id from sanguo_gm_msg where state>0 and gm_id=? and user_id=?";
   private static final String SELECT_GM_CASE_ID_BY_USERID_ONLY = "select id from sanguo_gm_msg where state>0 and  user_id=? and gm_id=? ";
   private static final String SELECT_GM_MSG_LIST = "select case_id,is_send,message,creation_date from sanguo_gm_msg_list where case_id=? order by creation_date desc ";
   private static final String INSERT_INTO_GM_MSG = "insert into sanguo_gm_msg_list (case_id,is_send,message,creation_date)values(?,?,?,now())";
   private static final String INSERT_INTO_GM_MSG2 = "insert into sanguo_gm_msg_list (case_id,is_send,message,creation_date,synstate)values(?,?,?,now(),?)";
   private static final String UPDATE_GM_CASE_HAS_NEW = "update sanguo_gm_msg set has_new=? where id=?";
   private static final String UPDATE_GM_CASE_STATE = "update sanguo_gm_msg set state=? where id=?";
   private static final String UPDATE_GM_CASE_SCORE = "update sanguo_gm_msg set score=? where id=? and score=0";
   private static final String INSERT_GM_TS = "insert xiyou_gm_ts (case_id,role_id,role_name,content,creation_date)values(?,?,?,?,now()) ";
   private static final String SELECT_GM_TS_LIST = "select A.id,A.case_id,A.role_id,A.content,A.creation_date,A.state,B.gm_id,A.role_name from xiyou_gm_ts as A ,sanguo_gm_msg as B   where A.state=1 and A.case_id=B.id order by A.creation_date desc limit ?,30";
   public static final String SELECT_CHECK_PW = "select ally_id from shop_ally_info where username=? and password=? ";
   public static final String SELECT_ALLY = "SELECT id,name FROM `xiyou_ally` order by id";
   public static final String SELECT_ZCTJ_CJYH = "SELECT count(1) as r FROM `user` where creation_date>? and creation_date<? ";
   public static final String SELECT_USER_GOLD = "SELECT sum(gold) as r FROM `xiyou_user_role`  ";
   public static final String SELECT_ZCTJ_JRYX = "SELECT count(1) as s FROM `user`where creation_date>? and creation_date<? and ff_state>0   ";
   public static final String SELECT_ZCTJ_PV = "SELECT count(1) as p FROM `league_page_log` where  creation_date>? and creation_date<? ";
   public static final String SELECT_ZCTJ_JRYX_2 = "SELECT count(1) as s FROM `user`where creation_date>? and creation_date<? and ff_state=1";
   public static final String SELECT_ZCTJ_CJYH_PH = "SELECT count(1) as c,B.id,B.name FROM `user` as A,xiyou_ally as B where A.cid=B.id and A.creation_date>? and A.creation_date<?  group by A.cid order by c desc";
   public static final String SELECT_ZCTJ_JRYX_PH = "SELECT count(1) as c,B.id,B.name FROM `user` as A,xiyou_ally as B where A.cid=B.id and A.ff_state=1 and  A.creation_date>? and A.creation_date<?  group by A.cid order by c desc ";
   public static final String SELECT_ZCTJ_PV_PH = "select W.id,W.name,W.p,W.j,Z.c from (select X.c as p,Y.c as j ,X.id,X.name from (SELECT count(1) as c,B.id,B.name FROM `league_page_log` as A,xiyou_ally as B  where A.pageid=B.id  and  A.creation_date>? and A.creation_date<? group by A.pageid order by c desc) as X left join (SELECT count(1) as c,B.id,B.name FROM `user` as A,xiyou_ally as B where A.cid=B.id and A.creation_date>? and A.creation_date<?   group by A.cid order by c desc ) as Y on X.id=Y.id  ) as W left join (SELECT count(1) as c,B.id,B.name FROM `user` as A,xiyou_ally as B where A.cid=B.id and A.ff_state=1 and  A.creation_date>? and A.creation_date<?   group by A.cid order by c desc ) as Z on W.id=Z.id order by id";
   public static final String SELECT_ZCTJ_PV_PH_OTHER = "select W.id,W.name,W.p,W.j,Z.c from (select X.c as p,Y.c as j ,X.id,X.name from (SELECT 0 as c,B.id,B.name FROM xiyou_ally as B) as X left join (SELECT count(1) as c,B.id,B.name FROM `user` as A,xiyou_ally as B where A.cid=B.id and A.creation_date>? and A.creation_date<?   group by A.cid order by c desc ) as Y on X.id=Y.id  ) as W left join (SELECT count(1) as c,B.id,B.name FROM `user` as A,xiyou_ally as B where A.cid=B.id and A.ff_state=1 and  A.creation_date>? and A.creation_date<?   group by A.cid order by c desc ) as Z on W.id=Z.id order by id";
   public static final String SELECT_ZCTJ_CJYH_0 = "SELECT count(1) as c FROM `user` where creation_date>? and creation_date<? and cid=0 ";
   public static final String SELECT_ZCTJ_JRYX_0 = "SELECT count(1) as c FROM `user` where creation_date>? and creation_date<? and cid=0 and ff_state=1 ";
   public static final String SELECT_HYYH_ZS = "SELECT count(A.id) as r,count(distinct A.user_id) as u  FROM xiyou_user_role  as A, user as B where A.user_id=B.id ";
   public static final String SELECT_HYYH_HYYH = "SELECT count(A.id) as r,count(distinct A.user_id) as u  FROM xiyou_user_role  as A, user as B where A.user_id=B.id and A.last_logon>? ";
   public static final String SELECT_HYYH_LVL_PH = "SELECT lvl ,count(1) as c FROM `xiyou_user_role` where last_logon>? group by FLOOR(lvl) ";
   public static final String SELECT_HYYH_CH_PH = "SELECT C.id,C.name,count(A.id) as r,count(distinct A.user_id) as u  FROM xiyou_user_role  as A, user as B,xiyou_ally as C where A.user_id=B.id and B.cid=C.id and A.last_logon>? group by B.cid";
   public static final String SELECT_LSYH_LSYH = "SELECT count(A.id) as r,count(distinct A.user_id) as u  FROM xiyou_user_role  as A, user as B where A.user_id=B.id and A.last_logon<? ";
   public static final String SELECT_LSYH_LVL_PH = "SELECT lvl ,count(1) as c FROM `xiyou_user_role` where last_logon<? group by FLOOR(lvl) ";
   public static final String SELECT_LSYH_TYPE_PH = "SELECT B.name ,A.sex,count(A.id) as c FROM `xiyou_user_role` as A , `xiyou_role_type` as B  where last_logon<? and A.roletype=B.id group by  A.roletype,A.sex  order by c desc";
   public static final String SELECT_CZTJ = "SELECT paytype,sum(rmb) as rmb,sum(money) as gold,count(distinct userid) as user  FROM `xiyou_pay` where state=1 and (paytype>0 )  and creation_date>? and creation_date<? AAA group by paytype ";
   public static final String SELECT_CZTJ_CH_PH = "SELECT B.id,B.name,sum(A.rmb) as rmb,sum(A.money) as gold  FROM `xiyou_pay` as A,xiyou_ally as B where A.state=1 and A.creation_date>? and A.creation_date<? and A.cid=B.id group by A.cid ";
   public static final String SELECT_CZTJ_CH_0 = "SELECT sum(rmb) as rmb,sum(money) as gold  FROM `xiyou_pay`  where state=1 and (paytype>0 ) and creation_date>? and creation_date<? and cid=0  ";
   public static final String SELECT_CZTJ_CZSB_LIST = "SELECT B.id,B.name,A.rmb,A.userid,A.cardnum,A.cardpassword ,A.creation_date FROM `xiyou_pay` as A,xiyou_ally as B where A.state=0 and A.creation_date>? and A.creation_date<? and A.cid=B.id ";
   public static final String SELECT_XFTJ_SLIVER = "SELECT sum(money) as s FROM `xiyou_log_money` where  creation_date>? and creation_date<? and type in (1,2,5,6,8,19,20,22,23,24,26,31,32)";
   public static final String SELECT_XFTJ_GOLD = "SELECT sum(gold) as s FROM `xiyou_log_gold` where  creation_date>? and creation_date<? and type in (6,7,9,10,11,17,20,22,25)";
   public static final String SELECT_XFTJ_DC_SLIVER = "SELECT sum(money) as s FROM `xiyou_log_money` where  creation_date>? and creation_date<? and type in (15,16)";
   public static final String SELECT_XFTJ_DC_GOLD = "SELECT sum(gold) as s FROM `xiyou_log_gold` where  creation_date>? and creation_date<? and type in (15,16)";
   public static final String SELECT_XFTJ_GOODS_GOLD = "SELECT B.id,B.name,  sum(A.count) as c FROM `xiyou_log_gold` as A ,xiyou_goods as B where  A.goods_id>0 and A.goods_id=B.id and  A.creation_date>? and A.creation_date<? and A.type in (6) group by B.id order by c desc";
   public static final String SELECT_XFTJ_GOODS_SILVER = "SELECT B.id,B.name,  sum(A.count) as c FROM `xiyou_log_money` as A ,xiyou_goods as B where  A.goods_id>0 and A.goods_id=B.id and  A.creation_date>? and A.creation_date<? and A.type in (1) group by B.id order by c desc";
   public static final String SELECT_JZ_ORDER_BUY_ALL = "SELECT sum((count-cj_count)) as s FROM xiyou_gold_order_buy  where state<2 and user_id not in (1000)  ";
   public static final String SELECT_JZ_ORDER_SELL_ALL = "SELECT sum(count-cj_count) as s FROM xiyou_gold_order_sell where state<2 and user_id not in (1000) ";
   public static final String SELECT_JZ_ORDER_BUY = "SELECT sum((count-cj_count)) as s FROM xiyou_gold_order_buy  where state<2 and user_id not in (1000) and  creation_date>? and creation_date<? ";
   public static final String SELECT_JZ_ORDER_SELL = "SELECT sum(count-cj_count) as s FROM xiyou_gold_order_sell where state<2 and user_id not in (1000) and  creation_date>? and creation_date<? ";
   public static final String SELECT_JZ_CJ = "SELECT sum(count) as c,sum(count*price) as m FROM xiyou_gold_order_bargain  where  creation_date>? and creation_date<? ";
   public static final String SELECT_JZ_ORDER_BUY_LIST = "SELECT user_id,sum(count) as c,sum(cj_count) as cj FROM xiyou_gold_order_buy  where state<3 and user_id not in (1000) and  creation_date>? and creation_date<?  group by user_id order by cj desc";
   public static final String SELECT_JZ_ORDER_SELL_LIST = "SELECT user_id,sum(count) as c,sum(cj_count) as cj FROM xiyou_gold_order_sell  where state<3 and user_id not in (1000) and  creation_date>? and creation_date<?  group by user_id order by cj desc";
   public static final String SELECT_JJ_GOLD = "SELECT B.name,sum(A.gold) as s from xiyou_log_gold as A, xiyou_log_type as B where   B.is_gold=1 and B.type=A.type and A.type<>5 and creation_date>? and creation_date<? group by A.type order by  s desc";
   public static final String SELECT_JJ_SILVER = "SELECT B.name,sum(A.money) as s from xiyou_log_money as A, xiyou_log_type as B where   B.is_gold=0 and B.type=A.type and  creation_date>? and creation_date<? group by A.type order by  s desc";
   public static final String SELECT_JJ_GOLD_TOP = "SELECT A.user_id,B.name,A.gold as s,A.creation_date from xiyou_log_gold as A, xiyou_log_type as B where   B.is_gold=1 and B.type=A.type  and A.type<>5 and  creation_date>? and creation_date<? order by abs(s) desc limit 0,100 ";
   public static final String SELECT_JJ_SILVER_TOP = "SELECT A.user_id,B.name,A.money as s,A.creation_date from xiyou_log_money as A, xiyou_log_type as B where   B.is_gold=0 and B.type=A.type and  creation_date>? and creation_date<? order by abs(s) desc limit 0,100 ";
   public static final String SELECT_GOODS_BYL = "select * from xiyou_ht_goods_log where TO_DAYS(creation_date)=TO_DAYS(?)";
   public static final String SELECT_ARMING_BYL = "select * from xiyou_ht_arming_log where TO_DAYS(creation_date)=TO_DAYS(?)";
   public static final String SELECT_STONE_BYL = "select * from xiyou_ht_stone_log where TO_DAYS(creation_date)=TO_DAYS(?)";
   public static final String SELECT_FJ_BYL = "select * from xiyou_ht_fj_log where TO_DAYS(creation_date)=TO_DAYS(?)";
   public static final String SELECT_LVL_CH = "SELECT A.lvl ,count(A.id) as c FROM `xiyou_user_role` as A ,`user` as B where A.user_id=B.id and B.cid=? group by FLOOR(A.lvl) ";
   public static final String SELECT_LVL_CH_ALL = "SELECT lvl ,count(1) as c FROM `xiyou_user_role`   group by FLOOR(lvl) ";
   public static final String SELECT_ROLE_LOG_GOLD = "SELECT B.name,A.gold,A.goods_id,A.count,A.surplus_gold,A.creation_date from xiyou_log_gold as A, xiyou_log_type as B where   B.is_gold=1 and B.type=A.type and  A.user_id=?  order by  A.creation_date desc limit ?,100";
   public static final String SELECT_ROLE_LOG_MONEY = "SELECT B.name,A.money,A.goods_id,A.count,A.surplus_money,A.creation_date from xiyou_log_money as A, xiyou_log_type as B where   B.is_gold=0 and B.type=A.type and  A.user_id=?  order by  A.creation_date desc limit ?,100";
   public static final String SELECT_ROLE_LOG_BD_MONEY = "SELECT B.name,A.money,A.goods_id,A.count,A.surplus_money,A.creation_date from xiyou_log_bd_money as A, xiyou_log_type as B where   B.is_gold=0 and B.type=A.type and  A.user_id=?  order by  A.creation_date desc limit ?,100";
   public static final String SELECT_ROLE_LOG_GOODS = "SELECT A.goods_id,A.count,A.creation_date,B.name ,C.name as typename from xiyou_log_goods as A, xiyou_goods as B ,xiyou_log_goods_type as C where  A.type=C.type and  A.user_id=? and A.goods_id=B.id order by  A.creation_date desc limit ?,100";
   public static final String SELECT_ALLY_ONLINE = "SELECT cid,count as c ,HOUR(creation_date) as h  from `xiyou_ally_online_log` where cid=? and to_days(creation_date)=to_days(?) ";
   public static final String SELECT_ALL_ALLY_ONLINE = "SELECT sum(count) as c,HOUR(creation_date) as h  from `xiyou_ally_online_log` where to_days(creation_date)=to_days(?) group by h ";
   public static final String SELECT_PJFF_ARPU_ALL_ALLY = "SELECT sum(rmb)/count(1)  as ff_rmb,sum(money)/count(1)  as ff_gold, sum(rmb)/?  as zx_rmb ,sum(money)/?  as zx_gold FROM `xiyou_pay` where state=1 and (paytype>0 )  and to_days(creation_date)=to_days(?)";
   public static final String SELECT_PJFF_ARPU = "SELECT sum(rmb)/count(1)  as ff_rmb,sum(money)/count(1)  as ff_gold, sum(rmb)/?  as zx_rmb ,sum(money)/?  as zx_gold FROM `xiyou_pay` where state=1 and (paytype>0 )  and to_days(creation_date)=to_days(?) and cid=? ";
   public static final String SELECT_SKY_CZ_LIST = " SELECT B.merchant_user, A.rmb, A.creation_date FROM xiyou_pay as A , user as B,xiyou_user_role as C  where A.state=1 and A.userid=C.id and C.user_id=B.id and A.creation_date>? and A.creation_date<? ";
   public static final String INSERT_XX_LOG = "insert into xiyou_xx_log(role_id,url)values(?,?)";
   public static final String INSERT_WG_LOG = "insert into xiyou_log_wg(role_id,ip,ua,creation_date)values(?,?,?,now())";
   private static final String SELECT_USER_SYS_MESSAGE = "select from_rid,to_rid,offmessage,from_username,to_username,message,creation_date from xiyou_user_message where (to_rid = ? and from_rid=?) or (to_rid = ? and from_rid=?) order by creation_date desc limit ?,15";
   private static final String SELECT_USER_PWD_REC = "select roleid,password,changed_time from xiyou_password_logs where roleid = ? order by changed_time desc limit ?,15";
   private static final String SELECT_USER_CONTACT_ROLE = "select from_rid,from_username,to_rid from xiyou_user_message where to_rid = ? and from_rid>1000 and to_days(now() )-to_days(creation_date)<=30  group by from_rid order by creation_date desc limit ?,15";
   private static final String SELECT_USER_CONTACT_MESSAGE = "select from_rid,to_rid,offmessage,from_username,to_username,message,creation_date from xiyou_user_message where (to_rid = ? and from_rid=?) or (to_rid = ? and from_rid=?)order by creation_date desc limit ?,15";
   private static String SEL_ZQHD_HELP = "  select * from  sanguo_hd_zq_help  where state=0 order by id desc";
 
   private static String SEL_ZQHD_SQ = "  select * from  sanguo_hd_zq_card  where state=1 order by creation_date desc";
 
   private static String UPDATE_ZQ_MSG_STATE = "update sanguo_hd_zq_card set state=2 ,cardnum=?,cardpwd=?  where skyid=? ";
 
   private static String ADD_ZQCARD_MSG = " insert into  sanguo_hd_zq_msg (skyid,subareaid,roleid,content,state,creation_date) values(?,?,?,?,0,now()) ";
 
   private static String SEL_ZQHD_SQ_2 = "  select * from  sanguo_hd_zq_card  where state=2 order by creation_date desc";
 
   private static String SEL_ZQHD_SQ_0 = "  select * from  sanguo_hd_zq_card  where state=0 order by creation_date desc";
 
   private static String SEL_CZCARD_HELP = "  select * from  sanguo_cz_card_help  where state=0 order by id desc";
 
   private static String UPDATE_CZ_MSG_STATE = "update sanguo_cz_card set state=2 ,cardnum=?,cardpwd=?  where skyid=? ";
 
   private static String ADD_CZCARD_MSG = " insert into  sanguo_cz_msg (skyid,subareaid,roleid,content,state,creation_date) values(?,?,?,?,0,now()) ";
 
   private static String SEL_CZ_SQ = "  select * from  sanguo_cz_card  where state=1 order by creation_date desc";
 
   private static String SEL_CZ_SQ_2 = "  select * from  sanguo_cz_card  where state=2 order by creation_date desc";
 
   private static String SEL_MASTER_SJ_LIST = "  select * from  sanguo_lottery_sj order by id desc";
 
   static int new_gmmsg_count = 0;
   static long gmmsg_last_update = 0L;
 
   public static String getSelAlly(int scid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "<SELECT NAME='scid'><option value='0'>全部渠道</option>";
 
     if (scid == 0)
     {
       rtn = "<SELECT NAME='scid'><option value='0' selected >全部渠道</option>";
     }
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
 
       pstmt = con.prepareStatement("SELECT id,name FROM `xiyou_ally` order by id");
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         if (scid == rs.getInt("id"))
         {
           rtn = rtn + "<option value='" + rs.getInt("id") + "'  selected >" + rs.getInt("id") + ":" + Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")) + "</option>";
         }
         else
         {
           rtn = rtn + "<option value='" + rs.getInt("id") + "'>" + rs.getInt("id") + ":" + Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")) + "</option>";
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
       catch (Exception localException6) {
       }
     }
     rtn = rtn + "</SELECT>";
 
     return rtn;
   }
 
   public static String getSelectAllyForCid(int scid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
 
     if (scid == 0)
     {
       rtn = "";
     }
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
 
       pstmt = con.prepareStatement("SELECT name FROM `xiyou_ally` where id = ?");
       pstmt.setInt(1, scid);
       rs = pstmt.executeQuery();
 
       while (rs.next())
         rtn = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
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
 
   public static UserBean getUserByMerchantUserId(int m_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserBean userBean = new UserBean();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
 
       pstmt = con.prepareStatement("select * from user where merchant_user=?");
       pstmt.setInt(1, m_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int cid = rs.getInt("cid");
         String phone = null;
         String pass = null;
 
         switch (cid) {
         case 1003:
         case 1004:
         case 1005:
           phone = "无";
           pass = "无";
           break;
         default:
           phone = Tools.getString_ISO_8859_1_to_gbk(rs.getString("phone"));
           pass = Tools.getString_ISO_8859_1_to_gbk(rs.getString("password"));
         }
         userBean.setId(rs.getInt("id"));
         userBean.setPhone(phone);
         userBean.setPass(pass);
         userBean.setV2(cid);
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
     return userBean;
   }
 
   public static UserBean getUserByPhonePassByIdInMain(int id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserBean userBean = new UserBean();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
 
       pstmt = con.prepareStatement("select * from user where id=?");
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int cid = rs.getInt("cid");
         String phone = null;
         String pass = null;
 
         switch (cid) {
         case 1003:
         case 1004:
         case 1009:
           phone = "无";
           pass = "无";
           break;
         case 1005:
         case 1006:
         case 1007:
         case 1008:
         default:
           phone = Tools.getString_ISO_8859_1_to_gbk(rs.getString("phone"));
           pass = Tools.getString_ISO_8859_1_to_gbk(rs.getString("password"));
         }
         userBean.setId(rs.getInt("id"));
         userBean.setPhone(phone);
         userBean.setPass(pass);
         userBean.setV2(cid);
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
     return userBean;
   }
 
   public static int[] getReg_TJ(int scid, String date1, String date2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int[] rtn = new int[3];
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "SELECT count(1) as r FROM `user` where creation_date>? and creation_date<? ";
       if (scid > 0) sql = sql + " and cid=" + scid;
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[0] = rs.getInt("r");
       }
 
       rs.close();
       pstmt.close();
 
       sql = "SELECT count(1) as s FROM `user`where creation_date>? and creation_date<? and ff_state>0   ";
       if (scid > 0) sql = sql + " and cid=" + scid;
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[1] = rs.getInt("s");
       }
 
       rs.close();
       pstmt.close();
 
       sql = "SELECT count(1) as p FROM `league_page_log` where  creation_date>? and creation_date<? ";
       if (scid > 0) sql = sql + " and pageid=" + scid;
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[2] = rs.getInt("p");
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
 
   public static int getUsergold(int scid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int gold = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "SELECT sum(gold) as r FROM `xiyou_user_role`  ";
       if (scid > 0) sql = sql + " and cid=" + scid;
 
       pstmt = con.prepareStatement(sql);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         gold = rs.getInt("r");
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
     return gold;
   }
 
   public static int[] getHyyh_ZJS(int scid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int[] rtn = new int[2];
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "SELECT count(A.id) as r,count(distinct A.user_id) as u  FROM xiyou_user_role  as A, user as B where A.user_id=B.id ";
       if (scid > 0) sql = sql + " and B.cid=" + scid;
 
       pstmt = con.prepareStatement(sql);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[0] = rs.getInt("u");
         rtn[1] = rs.getInt("r");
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
     return rtn;
   }
 
   public static int getLSYH_LSYH(int scid, String date)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "SELECT count(A.id) as r,count(distinct A.user_id) as u  FROM xiyou_user_role  as A, user as B where A.user_id=B.id and A.last_logon<? ";
       if (scid > 0) sql = sql + " and B.cid=" + scid;
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn = rs.getInt("u");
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
 
   public static String getLSYH_LVL_ph(String date1)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT lvl ,count(1) as c FROM `xiyou_user_role` where last_logon<? group by FLOOR(lvl) ");
       pstmt.setString(1, date1);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
         rtn = rtn + "<TR><TD>" + rs.getInt("lvl") + "</TD><TD>" + rs.getInt("c") + "</TD></TR>";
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
 
   public static String getLSYH_TYPE_ph(String date1)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT B.name ,A.sex,count(A.id) as c FROM `xiyou_user_role` as A , `xiyou_role_type` as B  where last_logon<? and A.roletype=B.id group by  A.roletype,A.sex  order by c desc");
       pstmt.setString(1, date1);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
         rtn = rtn + "<TR><TD>" + (rs.getInt("sex") == 1 ? "男" : "女") + "</TD><TD>" + Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")) + "</TD><TD>" + rs.getInt("c") + "</TD></TR>";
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
 
   public static int getHyyh_HYYH(int scid, String date)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "SELECT count(A.id) as r,count(distinct A.user_id) as u  FROM xiyou_user_role  as A, user as B where A.user_id=B.id and A.last_logon>? ";
       if (scid > 0) sql = sql + " and B.cid=" + scid;
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn = rs.getInt("u");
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
 
   public static String getHYYH_LVL_ph(String date1)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT lvl ,count(1) as c FROM `xiyou_user_role` where last_logon>? group by FLOOR(lvl) ");
       pstmt.setString(1, date1);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
         rtn = rtn + "<TR><TD>" + rs.getInt("lvl") + "</TD><TD>" + rs.getInt("c") + "</TD></TR>";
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
 
   public static String getHYYH_CH_ph(String date1)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT C.id,C.name,count(A.id) as r,count(distinct A.user_id) as u  FROM xiyou_user_role  as A, user as B,xiyou_ally as C where A.user_id=B.id and B.cid=C.id and A.last_logon>? group by B.cid");
       pstmt.setString(1, date1);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
         rtn = rtn + "<TR><TD>" + rs.getInt("id") + "</TD><TD>" + Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")) + "</TD><TD>" + rs.getInt("u") + "</TD><TD>" + rs.getInt("r") + "</TD></TR>";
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
 
   public static String getReg_ph(String date1, String date2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT count(1) as c,B.id,B.name FROM `user` as A,xiyou_ally as B where A.cid=B.id and A.creation_date>? and A.creation_date<?  group by A.cid order by c desc");
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       while (rs.next())
         rtn = rtn + "<TR><TD>" + rs.getInt("id") + "</TD><TD>" + Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")) + "</TD><TD>" + rs.getInt("c") + "</TD></TR>";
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
 
   public static String getPlay_ph(String date1, String date2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT count(1) as c,B.id,B.name FROM `user` as A,xiyou_ally as B where A.cid=B.id and A.ff_state=1 and  A.creation_date>? and A.creation_date<?  group by A.cid order by c desc ");
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       while (rs.next())
         rtn = rtn + "<TR><TD>" + rs.getInt("id") + "</TD><TD>" + Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")) + "</TD><TD>" + rs.getInt("c") + "</TD></TR>";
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
 
   public static int[] getZCTJ_0(String date1, String date2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int[] rtn = new int[2];
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT count(1) as c FROM `user` where creation_date>? and creation_date<? and cid=0 ");
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[0] = rs.getInt("c");
       }
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement("SELECT count(1) as c FROM `user` where creation_date>? and creation_date<? and cid=0 and ff_state=1 ");
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn[1] = rs.getInt("c");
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
 
   public static String getZCTJ_ph(String date1, String date2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
 
     int[] i0 = getZCTJ_0(date1, date2);
 
     rtn = rtn + "<TR><TD>0</TD><TD>首页</TD><TD>-</TD><TD>" + i0[0] + "</TD><TD>" + i0[1] + "</TD></TR>";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select W.id,W.name,W.p,W.j,Z.c from (select X.c as p,Y.c as j ,X.id,X.name from (SELECT count(1) as c,B.id,B.name FROM `league_page_log` as A,xiyou_ally as B  where A.pageid=B.id  and  A.creation_date>? and A.creation_date<? group by A.pageid order by c desc) as X left join (SELECT count(1) as c,B.id,B.name FROM `user` as A,xiyou_ally as B where A.cid=B.id and A.creation_date>? and A.creation_date<?   group by A.cid order by c desc ) as Y on X.id=Y.id  ) as W left join (SELECT count(1) as c,B.id,B.name FROM `user` as A,xiyou_ally as B where A.cid=B.id and A.ff_state=1 and  A.creation_date>? and A.creation_date<?   group by A.cid order by c desc ) as Z on W.id=Z.id order by id");
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       pstmt.setString(3, date1);
       pstmt.setString(4, date2);
       pstmt.setString(5, date1);
       pstmt.setString(6, date2);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         rtn = rtn + "<TR><TD>" + rs.getInt("id") + "</TD><TD>" + Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")) + "</TD><TD>" + rs.getInt("p") + "</TD><TD>" + rs.getInt("j") + "</TD><TD>" + rs.getInt("c") + "</TD></TR>";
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
 
   public static String getCZTJ(int scid, String date1, String date2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "SELECT paytype,sum(rmb) as rmb,sum(money) as gold,count(distinct userid) as user  FROM `xiyou_pay` where state=1 and (paytype>0 )  and creation_date>? and creation_date<? AAA group by paytype ";
 
       if (scid > 0)
         sql = sql.replaceAll("AAA", " and cid=" + scid + " ");
       else {
         sql = sql.replaceAll("AAA", " ");
       }
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       int s_rmb = 0;
       int s_gold = 0;
       int s_user = 0;
       while (rs.next()) {
         int payT = rs.getInt("paytype");
         int rmb = rs.getInt("rmb");
         int gold = rs.getInt("gold");
         int user = rs.getInt("user");
         String payName = "";
 
         switch (payT) {
         case 1:
           payName = "兑换";
           break;
         case 10:
           payName = "神州行";
           break;
         case 11:
           payName = "盛大卡";
           break;
         case 12:
           payName = "征途卡";
           break;
         case 14:
           payName = "QQ卡";
           break;
         case 16:
           payName = "联通卡";
           break;
         case 21:
           payName = "电信卡";
           break;
         default:
           payName = "其他";
         }
 
         if ((scid != 5) || (payT != 3))
         {
           rtn = rtn + "<TR><TD>" + payName + "</TD><TD>" + rmb + "</TD><TD>" + gold + "</TD><TD>" + user + "</TD></TR>";
 
           s_rmb += rmb;
           s_gold += gold;
           s_user += user;
         }
 
       }
 
       rtn = rtn + "<TR><TD>总和:</TD><TD>" + s_rmb + "</TD><TD>" + s_gold + "</TD><TD>" + s_user + "</TD></TR>";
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
 
   public static String getCZTJ_CH_PH(String date1, String date2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT sum(rmb) as rmb,sum(money) as gold  FROM `xiyou_pay`  where state=1 and (paytype>0 ) and creation_date>? and creation_date<? and cid=0  ");
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         int rmb = rs.getInt("rmb");
         int gold = rs.getInt("gold");
 
         rtn = rtn + "<TR><TD>0</TD><TD>首页</TD><TD>" + rmb + "</TD><TD>" + gold + "</TD></TR>";
       }
 
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement("SELECT B.id,B.name,sum(A.rmb) as rmb,sum(A.money) as gold  FROM `xiyou_pay` as A,xiyou_ally as B where A.state=1 and A.creation_date>? and A.creation_date<? and A.cid=B.id group by A.cid ");
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int cid = rs.getInt("id");
         int rmb = rs.getInt("rmb");
         int gold = rs.getInt("gold");
         String payName = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
 
         rtn = rtn + "<TR><TD>" + cid + "</TD><TD>" + payName + "</TD><TD>" + rmb + "</TD><TD>" + gold + "</TD></TR>";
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
 
   public static String getCZTJ_CZSB_list(String date1, String date2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "SELECT B.id,B.name,A.rmb,A.userid,A.cardnum,A.cardpassword ,A.creation_date FROM `xiyou_pay` as A,xiyou_ally as B where A.state=0 and A.creation_date>? and A.creation_date<? and A.cid=B.id ";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int userid = rs.getInt("userid");
         String cardnum = rs.getString("cardnum");
         String cardpassword = rs.getString("cardpassword");
         int rmb = rs.getInt("rmb");
         Date date = rs.getTimestamp("creation_date");
         String cName = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
 
         rtn = rtn + "<TR><TD>" + userid + "</TD><TD>" + cardnum + "</TD><TD>" + cardpassword + "</TD><TD>" + rmb + "</TD><TD>" + date + "</TD><TD>" + cName + "</TD></TR>";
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
 
   public static int[] getXFTJ(String date1, String date2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int[] rtn = new int[4];
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "SELECT sum(gold) as s FROM `xiyou_log_gold` where  creation_date>? and creation_date<? and type in (6,7,9,10,11,17,20,22,25)";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[0] = rs.getInt("s");
       }
 
       rs.close();
       pstmt.close();
 
       sql = "SELECT sum(money) as s FROM `xiyou_log_money` where  creation_date>? and creation_date<? and type in (1,2,5,6,8,19,20,22,23,24,26,31,32)";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[1] = rs.getInt("s");
       }
 
       rs.close();
       pstmt.close();
 
       sql = "SELECT sum(money) as s FROM `xiyou_log_money` where  creation_date>? and creation_date<? and type in (1,2,5,6,8,19,20,22,23,24,26,31,32)";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[1] = rs.getInt("s");
       }
 
       rs.close();
       pstmt.close();
 
       sql = "SELECT sum(gold) as s FROM `xiyou_log_gold` where  creation_date>? and creation_date<? and type in (15,16)";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[2] = rs.getInt("s");
       }
 
       rs.close();
       pstmt.close();
 
       sql = "SELECT sum(money) as s FROM `xiyou_log_money` where  creation_date>? and creation_date<? and type in (15,16)";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[3] = rs.getInt("s");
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
 
   public static String getXFTJ_GOODS_GOLD(String date1, String date2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "SELECT B.id,B.name,  sum(A.count) as c FROM `xiyou_log_gold` as A ,xiyou_goods as B where  A.goods_id>0 and A.goods_id=B.id and  A.creation_date>? and A.creation_date<? and A.type in (6) group by B.id order by c desc";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int userid = rs.getInt("id");
         String gName = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
         int c = rs.getInt("c");
 
         rtn = rtn + "<TR><TD>" + userid + "</TD><TD>" + gName + "</TD><TD>" + c + "</TD></TR>";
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
 
   public static String getXFTJ_GOODS_SILVER(String date1, String date2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "SELECT B.id,B.name,  sum(A.count) as c FROM `xiyou_log_money` as A ,xiyou_goods as B where  A.goods_id>0 and A.goods_id=B.id and  A.creation_date>? and A.creation_date<? and A.type in (1) group by B.id order by c desc";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int userid = rs.getInt("id");
         String gName = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
         int c = rs.getInt("c");
 
         rtn = rtn + "<TR><TD>" + userid + "</TD><TD>" + gName + "</TD><TD>" + c + "</TD></TR>";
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
 
   public static int[] getJZ_order_data(String date1, String date2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int[] rtn = new int[6];
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "SELECT sum((count-cj_count)) as s FROM xiyou_gold_order_buy  where state<2 and user_id not in (1000)  ";
 
       pstmt = con.prepareStatement(sql);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[0] = rs.getInt("s");
       }
 
       rs.close();
       pstmt.close();
 
       sql = "SELECT sum(count-cj_count) as s FROM xiyou_gold_order_sell where state<2 and user_id not in (1000) ";
 
       pstmt = con.prepareStatement(sql);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[1] = rs.getInt("s");
       }
 
       rs.close();
       pstmt.close();
 
       sql = "SELECT sum((count-cj_count)) as s FROM xiyou_gold_order_buy  where state<2 and user_id not in (1000) and  creation_date>? and creation_date<? ";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[2] = rs.getInt("s");
       }
 
       rs.close();
       pstmt.close();
 
       sql = "SELECT sum(count-cj_count) as s FROM xiyou_gold_order_sell where state<2 and user_id not in (1000) and  creation_date>? and creation_date<? ";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[3] = rs.getInt("s");
       }
 
       rs.close();
       pstmt.close();
 
       sql = "SELECT sum(count) as c,sum(count*price) as m FROM xiyou_gold_order_bargain  where  creation_date>? and creation_date<? ";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[4] = rs.getInt("c");
         rtn[5] = rs.getInt("m");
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
 
   public static String getJZ_order_list(int type, String date1, String date2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "SELECT user_id,sum(count) as c,sum(cj_count) as cj FROM xiyou_gold_order_buy  where state<3 and user_id not in (1000) and  creation_date>? and creation_date<?  group by user_id order by cj desc";
       if (type == 1)
       {
         sql = "SELECT user_id,sum(count) as c,sum(cj_count) as cj FROM xiyou_gold_order_sell  where state<3 and user_id not in (1000) and  creation_date>? and creation_date<?  group by user_id order by cj desc";
       }
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int userid = rs.getInt("user_id");
         int c = rs.getInt("c");
         int cj = rs.getInt("cj");
         rtn = rtn + "<TR><TD>" + userid + "</TD><TD>" + c + "</TD><TD>" + cj + "</TD></TR>";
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
 
   public static String getJJ_data(int type, String date1, String date2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "SELECT B.name,sum(A.gold) as s from xiyou_log_gold as A, xiyou_log_type as B where   B.is_gold=1 and B.type=A.type and A.type<>5 and creation_date>? and creation_date<? group by A.type order by  s desc";
       if (type == 1)
       {
         sql = "SELECT B.name,sum(A.money) as s from xiyou_log_money as A, xiyou_log_type as B where   B.is_gold=0 and B.type=A.type and  creation_date>? and creation_date<? group by A.type order by  s desc";
       }
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
       long sum = 0L;
       while (rs.next()) {
         String tName = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
         long s = rs.getLong("s");
 
         if (type == 1)
         {
           rtn = rtn + "<TR><TD>" + tName + "</TD><TD>" + s / 10000L + "</TD></TR>";
         }
         else
         {
           rtn = rtn + "<TR><TD>" + tName + "</TD><TD>" + s + "</TD></TR>";
         }
         sum += s;
       }
 
       if (type == 1)
       {
         rtn = rtn + "<TR><TD>合计:</TD><TD>" + sum / 10000L + "</TD></TR>";
       }
       else
       {
         rtn = rtn + "<TR><TD>合计:</TD><TD>" + sum + "</TD></TR>";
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
 
   public static String getJJ_Top(int type, String date1, String date2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "SELECT A.user_id,B.name,A.gold as s,A.creation_date from xiyou_log_gold as A, xiyou_log_type as B where   B.is_gold=1 and B.type=A.type  and A.type<>5 and  creation_date>? and creation_date<? order by abs(s) desc limit 0,100 ";
       if (type == 1)
       {
         sql = "SELECT A.user_id,B.name,A.money as s,A.creation_date from xiyou_log_money as A, xiyou_log_type as B where   B.is_gold=0 and B.type=A.type and  creation_date>? and creation_date<? order by abs(s) desc limit 0,100 ";
       }
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int userid = rs.getInt("user_id");
         String tName = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
         int s = rs.getInt("s");
         Date time = rs.getTimestamp("creation_date");
 
         rtn = rtn + "<TR><TD>" + userid + "</TD><TD>" + tName + "</TD><TD>" + s + "</TD><TD>" + time + "</TD></TR>";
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
 
   public static String getGoodsBYL_data(int type, String date)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "select * from xiyou_ht_goods_log where TO_DAYS(creation_date)=TO_DAYS(?)";
       rtn = "<Tr><Td>物品ID</Td><Td>物品名称</Td><Td>保有量</Td></Tr>";
 
       if (type == 1)
       {
         sql = "select * from xiyou_ht_arming_log where TO_DAYS(creation_date)=TO_DAYS(?)";
         rtn = "<Tr><Td>装备ID</Td><Td>装备名称</Td><Td>等级</Td><Td>保有量</Td></Tr>";
       }
       else if (type == 2)
       {
         sql = "select * from xiyou_ht_stone_log where TO_DAYS(creation_date)=TO_DAYS(?)";
         rtn = "<Tr><Td>宝石Type</Td><Td>宝石名称</Td><Td>等级</Td><Td>保有量</Td></Tr>";
       }
       else if (type == 3)
       {
         sql = "select * from xiyou_ht_fj_log where TO_DAYS(creation_date)=TO_DAYS(?)";
         rtn = "<Tr><Td>副将名称</Td><Td>类型</Td><Td>保有量</Td></Tr>";
       }
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         if (type == 1)
         {
           int id = rs.getInt("id");
           String tName = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
           int level = rs.getInt("level");
           int num = rs.getInt("num");
           rtn = rtn + "<TR><TD>" + id + "</TD><TD>" + tName + "</TD><TD>" + level + "</TD><TD>" + num + "</TD></TR>";
         }
         else if (type == 2)
         {
           int stype = rs.getInt("type");
           String tName = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
           int level = rs.getInt("level");
           int num = rs.getInt("num");
           rtn = rtn + "<TR><TD>" + stype + "</TD><TD>" + tName + "</TD><TD>" + level + "</TD><TD>" + num + "</TD></TR>";
         }
         else if (type == 3)
         {
           String tName = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
           int sort = rs.getInt("sort");
           String ss = "常人";
           switch (sort) {
           case 1:
             ss = "国士";
             break;
           case 2:
             ss = "帅才";
             break;
           case 3:
             ss = "将才";
             break;
           case 4:
             ss = "英才";
             break;
           case 5:
             ss = "常人";
             break;
           default:
             ss = "?:" + sort;
           }
 
           int num = rs.getInt("num");
 
           rtn = rtn + "<TR><TD>" + tName + "</TD><TD>" + ss + "</TD><TD>" + num + "</TD></TR>";
         }
         else
         {
           int id = rs.getInt("id");
           String tName = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
           int num = rs.getInt("num");
           rtn = rtn + "<TR><TD>" + id + "</TD><TD>" + tName + "</TD><TD>" + num + "</TD></TR>";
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
       catch (Exception localException6) {
       }
     }
     return rtn;
   }
 
   public static int check_password(String user, String pw)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     if ((user == null) || (pw == null)) return -1;
     try
     {
       con = DbConnectionManager.getConnection(DB_NAME_33);
       String sql = "select ally_id from shop_ally_info where username=? and password=? ";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, user);
       pstmt.setString(2, pw);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         int cid = rs.getInt("ally_id");
 
         return cid;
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
     return -1;
   }
 
   public static String getLVL_ch(int scid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (scid == 0)
       {
         pstmt = con.prepareStatement("SELECT lvl ,count(1) as c FROM `xiyou_user_role`   group by FLOOR(lvl) ");
       }
       else
       {
         pstmt = con.prepareStatement("SELECT A.lvl ,count(A.id) as c FROM `xiyou_user_role` as A ,`user` as B where A.user_id=B.id and B.cid=? group by FLOOR(A.lvl) ");
         pstmt.setInt(1, scid);
       }
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
         rtn = rtn + "<TR><TD>" + rs.getInt("lvl") + "</TD><TD>" + rs.getInt("c") + "</TD></TR>";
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
 
   public static String getUser_Log_gold(int role_id, int pageid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT B.name,A.gold,A.goods_id,A.count,A.surplus_gold,A.creation_date from xiyou_log_gold as A, xiyou_log_type as B where   B.is_gold=1 and B.type=A.type and  A.user_id=?  order by  A.creation_date desc limit ?,100");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, pageid * 100);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         String tName = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
         int gold = rs.getInt("gold");
         int goods_id = rs.getInt("goods_id");
         int count = rs.getInt("count");
         int surplus_gold = rs.getInt("surplus_gold");
         String time = rs.getString("creation_date");
 
         rtn = rtn + "<TR><TD>" + tName + "</TD><TD>" + gold + "</TD><TD>" + time + "</TD><TD>" + goods_id + "</TD><TD>" + count + "</TD><TD>" + surplus_gold + "</TD></TR>";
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
     return rtn;
   }
 
   public static String getUser_Log_money(int role_id, int pageid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT B.name,A.money,A.goods_id,A.count,A.surplus_money,A.creation_date from xiyou_log_money as A, xiyou_log_type as B where   B.is_gold=0 and B.type=A.type and  A.user_id=?  order by  A.creation_date desc limit ?,100");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, pageid * 100);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         String tName = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
         int gold = rs.getInt("money");
         int goods_id = rs.getInt("goods_id");
         int count = rs.getInt("count");
         String time = rs.getString("creation_date");
 
         int surplus_money = rs.getInt("A.surplus_money");
 
         rtn = rtn + "<TR><TD>" + tName + "</TD><TD>" + gold + "</TD><TD>" + time + "</TD><TD>" + goods_id + "</TD><TD>" + count + "</TD><TD>" + surplus_money + "</TD></TR>";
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
     return rtn;
   }
 
   public static String getUser_Log_Bd_money(int role_id, int pageid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT B.name,A.money,A.goods_id,A.count,A.surplus_money,A.creation_date from xiyou_log_bd_money as A, xiyou_log_type as B where   B.is_gold=0 and B.type=A.type and  A.user_id=?  order by  A.creation_date desc limit ?,100");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, pageid * 100);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         String tName = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
         int gold = rs.getInt("money");
         int goods_id = rs.getInt("goods_id");
         int count = rs.getInt("count");
         String time = rs.getString("creation_date");
 
         int surplus_money = rs.getInt("A.surplus_money");
 
         rtn = rtn + "<TR><TD>" + tName + "</TD><TD>" + gold + "</TD><TD>" + time + "</TD><TD>" + goods_id + "</TD><TD>" + count + "</TD><TD>" + surplus_money + "</TD></TR>";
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
     return rtn;
   }
 
   public static String getUser_Log_goods(int role_id, int pageid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT A.goods_id,A.count,A.creation_date,B.name ,C.name as typename from xiyou_log_goods as A, xiyou_goods as B ,xiyou_log_goods_type as C where  A.type=C.type and  A.user_id=? and A.goods_id=B.id order by  A.creation_date desc limit ?,100");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, pageid * 100);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         String gName = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
         int goods_id = rs.getInt("goods_id");
         int count = rs.getInt("count");
         String time = rs.getString("creation_date");
         String type = Tools.getString_ISO_8859_1_to_gbk(rs.getString("typename"));
 
         rtn = rtn + "<TR><TD>" + goods_id + "</TD><TD>" + gName + "</TD><TD>" + count + "</TD><TD>" + time + "</TD><TD>" + type + "</TD></TR>";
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
     return rtn;
   }
 
   public static String getUser_vip_goods_state(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     VipRoleGetPrize prize = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from `xiyou_role_has_vip_prize`  where roleid=?");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         prize = new VipRoleGetPrize();
         prize.setRoleid(rs.getInt("roleid"));
         prize.setViplvl(rs.getInt("viplvl"));
         prize.setGid412(rs.getInt("gid412"));
         prize.setGid413(rs.getInt("gid413"));
         prize.setGid414(rs.getInt("gid414"));
         prize.setGid415(rs.getInt("gid415"));
         prize.setGid416(rs.getInt("gid416"));
         prize.setGid418(rs.getInt("gid418"));
         prize.setGid419(rs.getInt("gid419"));
         prize.setGid420(rs.getInt("gid420"));
         prize.setGid257(rs.getInt("gid257"));
         prize.setGid387(rs.getInt("gid387"));
 
         rtn = rtn + "<TR><TD>" + prize.getViplvl() + "</TD><TD>" + prize.getGid412() + "</TD><TD>" + prize.getGid413() + "</TD><TD>" + prize.getGid414() + "</TD><TD>" + prize.getGid415() + 
           "</TD><TD>" + prize.getGid416() + "</TD><TD>" + prize.getGid418() + "</TD><TD>" + prize.getGid387() + "</TD><TD>" + prize.getGid420() + "</TD>" + 
           "<TD>" + prize.getGid257() + "</TD></TR>";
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
     return rtn;
   }
 
   public static String getUser_vip_cortege_state(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     VipRoleGetCortege bean = null;
     String state = "未领取";
     String choose = "不可选";
     String sort = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from `xiyou_vip_role_get_cortege`   where roleid=?");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         bean = new VipRoleGetCortege();
         bean.setChoose(rs.getInt("choose"));
         bean.setViplvl(rs.getInt("viplvl"));
         bean.setChoose_openlvl(rs.getInt("choose_openlvl"));
         bean.setCortegeid(rs.getInt("cortegeid"));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setSort(rs.getInt("sort"));
         bean.setState(rs.getInt("state"));
         String create_date = rs.getString("creation_date");
         String update_date = rs.getString("update_time");
         if (bean.getState() == 1) {
           state = "领取";
         } else {
           state = "未领取";
           update_date = "";
         }
         if (bean.getChoose() == 1)
           choose = "可选";
         else {
           choose = "不可选";
         }
         if (bean.getSort() == 4) {
           sort = "散仙";
         }
         if (bean.getSort() == 3) {
           sort = "金仙";
         }
         String name = "";
         if ((bean.getState() == 1) && (bean.getCortegeid() != 0)) {
           CortegeBean cor = CortegeLogic.getCortegeByID(bean.getCortegeid());
           if (cor != null) {
             name = cor.getName();
           }
         }
         rtn = rtn + "<TR><TD>" + bean.getViplvl() + "</TD><TD>" + state + "</TD><TD>" + bean.getCortegeid() + "</TD><TD>" + name + "</TD><TD>" + sort + 
           "</TD><TD>" + create_date + "</TD><TD>" + update_date + "</TD></TR>";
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
     return rtn;
   }
 
   public static String getZXYH(int scid, String date)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       int aa = 0;
       int ii = 0;
       int max = 0;
 
       if (scid > 0)
       {
         pstmt = con.prepareStatement("SELECT cid,count as c ,HOUR(creation_date) as h  from `xiyou_ally_online_log` where cid=? and to_days(creation_date)=to_days(?) ");
         pstmt.setInt(1, scid);
         pstmt.setString(2, date);
       }
       else
       {
         pstmt = con.prepareStatement("SELECT sum(count) as c,HOUR(creation_date) as h  from `xiyou_ally_online_log` where to_days(creation_date)=to_days(?) group by h ");
         pstmt.setString(1, date);
       }
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         int hour = rs.getInt("h");
         int count = rs.getInt("c");
         ii++;
         aa += count;
 
         if (count > max) max = count;
 
         rtn = rtn + "<TR><TD>" + hour + "</TD><TD>" + count + "</TD></TR>";
       }
 
       if (ii > 0)
       {
         rtn = rtn + "<TR><TD>平均</TD><TD>" + aa / ii + "</TD></TR>";
       }
       if (max > 0)
       {
         rtn = rtn + "<TR><TD>最高</TD><TD>" + max + "</TD></TR>";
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
 
   public static String getARPU(int scid, String date)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       int aa = 0;
       int ii = 0;
       int max = 0;
 
       if (scid > 0)
       {
         pstmt = con.prepareStatement("SELECT cid,count as c ,HOUR(creation_date) as h  from `xiyou_ally_online_log` where cid=? and to_days(creation_date)=to_days(?) ");
         pstmt.setInt(1, scid);
         pstmt.setString(2, date);
       }
       else
       {
         pstmt = con.prepareStatement("SELECT sum(count) as c,HOUR(creation_date) as h  from `xiyou_ally_online_log` where to_days(creation_date)=to_days(?) group by h ");
         pstmt.setString(1, date);
       }
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         int hour = rs.getInt("h");
         int count = rs.getInt("c");
         ii++;
         aa += count;
 
         if (count > max) max = count;
 
       }
 
       rs.close();
       pstmt.close();
 
       if (scid > 0)
       {
         pstmt = con.prepareStatement("SELECT sum(rmb)/count(1)  as ff_rmb,sum(money)/count(1)  as ff_gold, sum(rmb)/?  as zx_rmb ,sum(money)/?  as zx_gold FROM `xiyou_pay` where state=1 and (paytype>0 )  and to_days(creation_date)=to_days(?) and cid=? ");
         pstmt.setFloat(1, aa / ii);
         pstmt.setFloat(2, aa / ii);
         pstmt.setInt(3, scid);
         pstmt.setString(4, date);
       }
       else
       {
         pstmt = con.prepareStatement("SELECT sum(rmb)/count(1)  as ff_rmb,sum(money)/count(1)  as ff_gold, sum(rmb)/?  as zx_rmb ,sum(money)/?  as zx_gold FROM `xiyou_pay` where state=1 and (paytype>0 )  and to_days(creation_date)=to_days(?)");
         pstmt.setFloat(1, aa / ii);
         pstmt.setFloat(2, aa / ii);
         pstmt.setString(3, date);
       }
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         float ff_rmb = rs.getFloat("ff_rmb");
         float ff_gold = rs.getFloat("ff_gold");
         float zx_rmb = rs.getFloat("zx_rmb");
         float zx_gold = rs.getFloat("zx_gold");
 
         rtn = rtn + "<TR><TD>在线ARPU</TD><TD>" + ff_rmb + "</TD><TD>" + ff_gold + "</TD></TR>";
         rtn = rtn + "<TR><TD>付费ARPU</TD><TD>" + zx_rmb + "</TD><TD>" + zx_gold + "</TD></TR>";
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
 
   public static void save_xx_log(int role_id, String url)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_xx_log(role_id,url)values(?,?)");
       pstmt.setInt(1, role_id);
       pstmt.setString(2, url);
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
 
   public static int check_gm_password(String user, String pw)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     if ((user == null) || (pw == null)) return -1;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       String sql = "select id from sanguo_gm_info where user=? and pwd=? ";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, user);
       pstmt.setString(2, pw);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         int id = rs.getInt("id");
 
         return id;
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
     return -1;
   }
 
   public static int get_gm_lvl(int gm_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     if (gm_id <= 0) return 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       String sql = "select lvl from sanguo_gm_info where id=? ";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, gm_id);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         int id = rs.getInt("lvl");
 
         return id;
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
     return -1;
   }
 
   public static void add_gm_log(int gm_id, int type, int user_id, String user_name, String desc, int num, int desc_type, String namepass)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "insert into xiyou_gm_log (gm_id,creation_date,type,user_id,user_name,descr,num,area,descr_type,namepass)values(?,now(),?,?,?,?,?,?,?,?)";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, gm_id);
       pstmt.setInt(2, type);
       pstmt.setInt(3, user_id);
       pstmt.setString(4, Tools.getString_gbk_to_iso(user_name));
       pstmt.setString(5, Tools.getString_gbk_to_iso(desc));
       pstmt.setInt(6, num);
       pstmt.setInt(7, getArea());
       pstmt.setInt(8, desc_type);
       pstmt.setString(9, Tools.getString_gbk_to_iso(namepass));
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
       catch (Exception localException4) {
       }
     }
     if (type == 1)
     {
       add_gm_log_to_master(gm_id, type, user_id, user_name, desc, num, desc_type);
     }
   }
 
   public static void add_gm_log_to_master(int gm_id, int type, int user_id, String user_name, String desc, int num, int desc_type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       String sql = "insert into sanguo_gm_log (gm_id,creation_date,type,user_id,user_name,descr,num,subarea_id,descr_type)values(?,now(),?,?,?,?,?,?,?)";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, gm_id);
       pstmt.setInt(2, type);
       pstmt.setInt(3, user_id);
       pstmt.setString(4, Tools.getString_gbk_to_iso(user_name));
       pstmt.setString(5, Tools.getString_gbk_to_iso(desc));
       pstmt.setInt(6, num);
       pstmt.setInt(7, SanGuoUtil.SUBAREA_ID);
       pstmt.setInt(8, desc_type);
 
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
 
   public static int getGold_PR_from_master(int gm_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int gold_pr = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
 
       pstmt = con.prepareStatement("select gold from sanguo_gm_info where id=?");
       pstmt.setInt(1, gm_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         gold_pr = rs.getInt("gold");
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
     return gold_pr;
   }
 
   public static void desGold_PR_from_master(int gm_id, int count)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
 
       pstmt = con.prepareStatement("update sanguo_gm_info set gold=gold-? where id=?");
       pstmt.setInt(1, count);
       pstmt.setInt(2, gm_id);
 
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
 
   public static int getArea()
   {
     String ip = SanGuoUtil.IP.substring(SanGuoUtil.IP.length() - 3, SanGuoUtil.IP.length());
     ip = ip.replaceAll("\\.", "");
     int area = 0;
     try {
       int atid = 1;
       atid = Integer.parseInt(SanGuoUtil.AREA_THREAD_ID);
 
       area = Integer.parseInt(ip);
       area += atid * 1000;
     } catch (Exception e) {
       e.printStackTrace();
     }
     return area;
   }
 
   public static ArrayList<Gm_Log_Bean> getGmLogByType(int type, int pageid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT gm_id,creation_date,type,user_id,user_name,descr,num from xiyou_gm_log where type =? and area=? order by  creation_date desc limit ?,100");
       pstmt.setInt(1, type);
       pstmt.setInt(2, getArea());
       pstmt.setInt(3, pageid * 100);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Gm_Log_Bean bean = new Gm_Log_Bean();
         bean.setGm_id(rs.getInt("gm_id"));
 
         bean.setCreation_date(rs.getTimestamp("creation_date"));
         bean.setType(rs.getInt("type"));
         bean.setUser_id(rs.getInt("user_id"));
         bean.setUser_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("user_name")));
         bean.setDesc(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setNum(rs.getInt("num"));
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
 
   public static ArrayList<OffMessage> getUserMessage(int roleid, int pageid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select from_rid,to_rid,offmessage,from_username,to_username,message,creation_date from xiyou_user_message where (to_rid = ? and from_rid>1000) or from_rid = ? order by creation_date desc limit ?,15");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, pageid * 15);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         OffMessage om = new OffMessage();
         om.setFrom_rid(rs.getInt("from_rid"));
         om.setTo_rid(rs.getInt("to_rid"));
         om.setOffmessage(rs.getInt("offmessage"));
         om.setFrom_username(Tools.getString_ISO_8859_1_to_gbk(rs.getString("from_username")));
         om.setTo_username(Tools.getString_ISO_8859_1_to_gbk(rs.getString("to_username")));
         om.setMessage(Tools.getString_ISO_8859_1_to_gbk(rs.getString("message")));
         om.setCreation_date(Tools.getString_ISO_8859_1_to_gbk(rs.getString("creation_date")));
         list.add(om);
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
 
   public static ArrayList<OffMessage> getUserSystemMessage(int roleid, int pageid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select from_rid,to_rid,offmessage,from_username,to_username,message,creation_date from xiyou_user_message where (to_rid = ? and from_rid=?) or (to_rid = ? and from_rid=?) order by creation_date desc limit ?,15");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, 1000);
       pstmt.setInt(3, 1000);
       pstmt.setInt(4, roleid);
       pstmt.setInt(5, pageid * 15);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         OffMessage om = new OffMessage();
         om.setFrom_rid(rs.getInt("from_rid"));
         om.setTo_rid(rs.getInt("to_rid"));
         om.setOffmessage(rs.getInt("offmessage"));
         om.setFrom_username(Tools.getString_ISO_8859_1_to_gbk(rs.getString("from_username")));
         om.setTo_username(Tools.getString_ISO_8859_1_to_gbk(rs.getString("to_username")));
         om.setMessage(Tools.getString_ISO_8859_1_to_gbk(rs.getString("message")));
         om.setCreation_date(Tools.getString_ISO_8859_1_to_gbk(rs.getString("creation_date")));
         list.add(om);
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
 
   public static ArrayList<PasswordRecords> getUserPasswordRecords(int roleid, int pageid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select roleid,password,changed_time from xiyou_password_logs where roleid = ? order by changed_time desc limit ?,15");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, pageid * 15);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         PasswordRecords records = new PasswordRecords();
         records.setRoleid(rs.getInt("roleid"));
         records.setPassword(Tools.getString_ISO_8859_1_to_gbk(rs.getString("password")));
         records.setChangedTime(Tools.getString_ISO_8859_1_to_gbk(rs.getString("changed_time")));
         list.add(records);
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
 
   public static ArrayList<GM_Mail_Bean> getUserMail_Buf_f(int roleid, int pageid, String rolename)
   {
     ArrayList list = null;
     String key = "SGgetUserMail_Buf_f|" + roleid + "|" + pageid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = getUserMail_f(roleid, pageid, rolename);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<GM_Mail_Bean> getUserMail_Buf_s(int roleid, int pageid, String rolename)
   {
     ArrayList list = null;
     String key = "SGgetUserMail_Buf_s|" + roleid + "|" + pageid;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = getUserMail_s(roleid, pageid, rolename);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<GM_Mail_Bean> getUserMail_f(int roleid, int pageid, String rolename)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT A.id,A.from_uid,A.to_uid,A.body,A.state,A.creation_date,B.money,B.num,B.thing_type,B.thing_id FROM xiyou_mail as A, xiyou_mail_attachment as B   where A.id=B.mail_id and A.from_uid=? order by A.creation_date desc limit ?,15 ");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, pageid * 15);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         GM_Mail_Bean mb = new GM_Mail_Bean();
         mb.setId(rs.getInt("id"));
         mb.setFrom_id(rs.getInt("from_uid"));
         mb.setTo_id(rs.getInt("to_uid"));
 
         if (mb.getFrom_id() == roleid)
         {
           mb.setFrom_name(rolename);
 
           UserRole tuser = TempLogic.getUserRoleBuf(mb.getTo_id());
           if (tuser != null)
           {
             mb.setTo_name(tuser.getName());
           }
 
         }
         else
         {
           mb.setTo_name(rolename);
 
           UserRole fuser = TempLogic.getUserRoleBuf(mb.getFrom_id());
           if (fuser != null)
           {
             mb.setFrom_name(fuser.getName());
           }
 
         }
 
         mb.setCreation_date(rs.getTimestamp("creation_date"));
         mb.setBody(Tools.getString_ISO_8859_1_to_gbk(rs.getString("body")));
         mb.setState(rs.getInt("state"));
         mb.setMoney(rs.getInt("money"));
         mb.setNum(rs.getInt("num"));
 
         mb.setThing_type(rs.getInt("thing_type"));
         mb.setThing_id(rs.getInt("thing_id"));
 
         switch (mb.getThing_type())
         {
         case 0:
           mb.setThing_name("银两");
 
           break;
         case 1:
           Goods_Bean gb = Goods_Logic.getGoodsInfo(mb.getThing_id());
           if (gb != null)
           {
             mb.setThing_name(gb.getName());
           }
 
           break;
         case 2:
           Arming_Bean ab = ArmingLogic.getArmingBeanByID(mb.getThing_id());
           if (ab != null)
           {
             mb.setThing_name(ab.getName());
           }
           break;
         case 3:
           mb.setThing_name("副将");
 
           break;
         case 4:
           mb.setThing_name("??");
 
           break;
         case 5:
           StoneBean ss = ArmingLogic.getStoneBeanByID(mb.getThing_id());
           if (ss != null)
           {
             mb.setThing_name(ss.getName());
           }
 
           break;
         }
 
         list.add(mb);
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
 
   public static ArrayList<GM_Mail_Bean> getUserMail_s(int roleid, int pageid, String rolename)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT A.id,A.from_uid,A.to_uid,A.body,A.state,A.creation_date,B.money,B.num,B.thing_type,B.thing_id FROM xiyou_mail as A, xiyou_mail_attachment as B   where A.id=B.mail_id and  A.to_uid=? order by A.creation_date desc limit ?,15 ");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, pageid * 15);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         GM_Mail_Bean mb = new GM_Mail_Bean();
         mb.setId(rs.getInt("id"));
         mb.setFrom_id(rs.getInt("from_uid"));
         mb.setTo_id(rs.getInt("to_uid"));
 
         if (mb.getFrom_id() == roleid)
         {
           mb.setFrom_name(rolename);
 
           UserRole tuser = TempLogic.getUserRoleBuf(mb.getTo_id());
           if (tuser != null)
           {
             mb.setTo_name(tuser.getName());
           }
 
         }
         else
         {
           mb.setTo_name(rolename);
 
           UserRole fuser = TempLogic.getUserRoleBuf(mb.getFrom_id());
           if (fuser != null)
           {
             mb.setFrom_name(fuser.getName());
           }
 
         }
 
         mb.setCreation_date(rs.getTimestamp("creation_date"));
         mb.setBody(Tools.getString_ISO_8859_1_to_gbk(rs.getString("body")));
         mb.setState(rs.getInt("state"));
         mb.setMoney(rs.getInt("money"));
         mb.setNum(rs.getInt("num"));
 
         mb.setThing_type(rs.getInt("thing_type"));
         mb.setThing_id(rs.getInt("thing_id"));
 
         switch (mb.getThing_type())
         {
         case 0:
           mb.setThing_name("银两");
 
           break;
         case 1:
           Goods_Bean gb = Goods_Logic.getGoodsInfo(mb.getThing_id());
           if (gb != null)
           {
             mb.setThing_name(gb.getName());
           }
 
           break;
         case 2:
           Arming_Bean ab = ArmingLogic.getArmingBeanByID(mb.getThing_id());
           if (ab != null)
           {
             mb.setThing_name(ab.getName());
           }
           break;
         case 3:
           mb.setThing_name("副将");
 
           break;
         case 4:
           mb.setThing_name("??");
 
           break;
         case 5:
           StoneBean ss = ArmingLogic.getStoneBeanByID(mb.getThing_id());
           if (ss != null)
           {
             mb.setThing_name(ss.getName());
           }
 
           break;
         }
 
         list.add(mb);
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
 
   public static ArrayList<UserMission> getUserMission(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select user_id,id,mission_state,name,npc_id from user_mission_state as A,mission as B where   A.mission_id=B.id and  A.user_id=? ");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         UserMission om = new UserMission();
         om.setId(rs.getInt("id"));
         om.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         om.setMissionstate(rs.getInt("mission_state"));
         om.setNpc_id(rs.getInt("npc_id"));
 
         list.add(om);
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
 
   public static int updateRoleName(int roleid, String name)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set name=? where id=?");
       pstmt.setString(1, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(2, roleid);
       pstmt.executeUpdate();
 
       User.reloadUserRole(roleid);
       String key = "SGgetUserRoleBuf|" + roleid;
       FluctuantCache.getInstance().terminateCacheObject(key);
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
 
   public static void add_gm_case(int gm_id, int user_id, String user_name, String content)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "insert into sanguo_gm_msg (user_id,gm_id,user_name,content,state,creation_date)values(?,?,?,?,1,now())";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, gm_id);
       pstmt.setString(3, Tools.getString_gbk_to_iso(user_name));
       pstmt.setString(4, Tools.getString_gbk_to_iso(content));
 
       pstmt.executeUpdate();
 
       clear_User_CASE(user_id, gm_id);
       clear_GM_CASE(gm_id, user_id);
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
 
   public static ArrayList<GM_Msg_Case> getNewGMCaseList_Buf(int gm_id) {
     ArrayList list = null;
     list = getGMCaseList(gm_id);
     return list;
   }
 
   public static int new_add_gm_case(int gm_id, int user_id, String user_name, String content)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "insert into sanguo_gm_msg (user_id,gm_id,user_name,content,state,creation_date)values(?,?,?,?,1,now())";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, gm_id);
       pstmt.setString(3, Tools.getString_gbk_to_iso(user_name));
       pstmt.setString(4, Tools.getString_gbk_to_iso(content));
       pstmt.executeUpdate();
       pstmt = con.prepareStatement("select LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next()) {
         id = rs.getInt(1);
       }
       clear_User_CASE(user_id, gm_id);
       clear_GM_CASE(gm_id, user_id);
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
     return id;
   }
 
   public static int getGM_CaseID_By_UserId(int gm_id, int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select id from sanguo_gm_msg where state>0 and gm_id=? and user_id=?");
       pstmt.setInt(1, gm_id);
       pstmt.setInt(2, user_id);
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
 
   public static int getGM_CaseID_By_UserId_Only(int user_id, int gm_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select id from sanguo_gm_msg where state>0 and  user_id=? and gm_id=? ");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, gm_id);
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
 
   public static int getGM_CaseID_By_UserId_Only_Buf(int user_id, int gm_id)
   {
     Integer case_id = null;
     String key = "SGgetGM_CaseID_By_UserId_Only_Buf|" + user_id + "|" + gm_id;
     if ((case_id = (Integer)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       case_id = new Integer(getGM_CaseID_By_UserId_Only(user_id, gm_id));
       FluctuantCache.getInstance().putCacheObject(key, case_id);
     }
     return case_id.intValue();
   }
 
   public static ArrayList<GM_Msg_Case> getGMCaseList_Buf(int gm_id)
   {
     ArrayList list = null;
     String key = "SGgetGMCaseList_Buf|" + gm_id;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = getGMCaseList(gm_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<GM_Msg_Case> getGMCaseList(int gm_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select id,user_id,gm_id,user_name,content,state,score,creation_date,has_new from sanguo_gm_msg where state>0 and gm_id=? order by id");
       pstmt.setInt(1, gm_id);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         GM_Msg_Case gmc = new GM_Msg_Case();
         gmc.setId(rs.getInt("id"));
         gmc.setUser_id(rs.getInt("user_id"));
         gmc.setGm_id(rs.getInt("gm_id"));
         gmc.setUser_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("user_name")));
         gmc.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         gmc.setState(rs.getInt("state"));
         gmc.setScore(rs.getInt("score"));
         gmc.setCreation_date(rs.getTimestamp("creation_date"));
         gmc.setHas_new(rs.getInt("has_new"));
 
         list.add(gmc);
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
 
   public static ArrayList<GM_Msg> getGM_Msg_Buf(int case_id)
   {
     ArrayList list = null;
     String key = "SGgetGM_Msg_Buf|" + case_id;
     if ((list = (ArrayList)FluctuantCache.getInstance().getCacheObject(key)) == null) {
       list = getGM_Msg(case_id);
       FluctuantCache.getInstance().putCacheObject(key, list);
     }
     return list;
   }
 
   public static ArrayList<GM_Msg> getNewGM_Msg_Buf(int case_id) {
     ArrayList list = null;
     list = getGM_Msg(case_id);
     return list;
   }
 
   public static GM_Msg_Case getGM_Msg_Case_By_ID(int gm_id, int case_id)
   {
     GM_Msg_Case rtn = null;
 
     ArrayList list = getGMCaseList_Buf(gm_id);
     for (GM_Msg_Case gmc : list)
     {
       if (gmc.getId() == case_id)
       {
         rtn = gmc;
         break;
       }
 
     }
 
     return rtn;
   }
 
   public static ArrayList<GM_Msg> getGM_Msg(int case_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select case_id,is_send,message,creation_date from sanguo_gm_msg_list where case_id=? order by creation_date desc ");
       pstmt.setInt(1, case_id);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         GM_Msg om = new GM_Msg();
         om.setCaseId(rs.getInt("case_id"));
         om.setIsSend(rs.getInt("is_send"));
         om.setMessage(Tools.getString_ISO_8859_1_to_gbk(rs.getString("message")));
         om.setCreationDate(rs.getTimestamp("creation_date"));
         list.add(om);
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
 
   public static int add_GM_Case_Msg(int gm_id, int case_id, int is_send, String message)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into sanguo_gm_msg_list (case_id,is_send,message,creation_date)values(?,?,?,now())");
       pstmt.setInt(1, case_id);
       pstmt.setInt(2, is_send);
       pstmt.setString(3, Tools.getString_gbk_to_iso(message));
 
       pstmt.executeUpdate();
 
       clear_GM_CASE(gm_id, case_id);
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
       }
       catch (Exception localException4)
       {
       }
     }
     clear_GM_CASE(gm_id, case_id);
 
     return 1;
   }
 
   public static int add_GM_Case_Msg(int gm_id, int case_id, int is_send, String message, int synstate)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into sanguo_gm_msg_list (case_id,is_send,message,creation_date,synstate)values(?,?,?,now(),?)");
       pstmt.setInt(1, case_id);
       pstmt.setInt(2, is_send);
       pstmt.setString(3, Tools.getString_gbk_to_iso(message));
       pstmt.setInt(4, synstate);
 
       pstmt.executeUpdate();
 
       clear_GM_CASE(gm_id, case_id);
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
       }
       catch (Exception localException4)
       {
       }
     }
     clear_GM_CASE(gm_id, case_id);
 
     return 1;
   }
 
   public static void update_Case_Has_New(int case_id, int gm_id, int has_new)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update sanguo_gm_msg set has_new=? where id=?");
       pstmt.setInt(1, has_new);
       pstmt.setInt(2, case_id);
       pstmt.executeUpdate();
 
       clear_GM_CASE(gm_id, case_id);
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
 
   public static void close_Case(int case_id, int gm_id, int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update sanguo_gm_msg set state=? where id=?");
       pstmt.setInt(1, 0);
       pstmt.setInt(2, case_id);
       pstmt.executeUpdate();
 
       clear_GM_CASE(gm_id, case_id);
       clear_User_CASE(user_id, gm_id);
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
 
   public static void clear_GM_CASE(int gm_id, int case_id)
   {
     String key = "SGgetGMCaseList_Buf|" + gm_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
 
     key = "SGgetGM_Msg_Buf|" + case_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clear_User_CASE(int user_id, int gm_id)
   {
     String key = "SGgetGM_CaseID_By_UserId_Only_Buf|" + user_id + "|" + gm_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static void clear_GM_CASE_SCORE(int gm_id)
   {
     String key = "SGgetGM_CASE_SCORE|" + gm_id;
     FluctuantCache.getInstance().terminateCacheObject(key);
   }
 
   public static int[] getGM_CASE_SCORE(int gm_id)
   {
     int[] rtn = (int[])null;
     String key = "SGgetGM_CASE_SCORE|" + gm_id;
     if ((rtn = (int[])FluctuantCache.getInstance().getCacheObject(key)) == null) {
       rtn = getGM_CASE_SCORE_db(gm_id);
       FluctuantCache.getInstance().putCacheObject(key, rtn);
     }
     return rtn;
   }
 
   public static int[] getGM_CASE_SCORE_db(int gm_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     int[] rtn = new int[4];
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT  score,count(1) as c FROM sanguo_gm_msg   where gm_id=? and  month(now())=month(update_date) and year(now())=year(update_date) group by score ");
       pstmt.setInt(1, gm_id);
       rs = pstmt.executeQuery();
       while (rs.next())
         if (rs.getInt("score") < 4)
           rtn[rs.getInt("score")] = rs.getInt("c");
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
     return rtn;
   }
 
   public static void update_Case_PJ(int case_id, int pj)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update sanguo_gm_msg set score=? where id=? and score=0");
       pstmt.setInt(1, pj);
       pstmt.setInt(2, case_id);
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
 
   public static void add_TS(int case_id, int role_id, String name, String content)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert xiyou_gm_ts (case_id,role_id,role_name,content,creation_date)values(?,?,?,?,now()) ");
       pstmt.setInt(1, case_id);
       pstmt.setInt(2, role_id);
       pstmt.setString(3, Tools.getString_gbk_to_iso(name));
       pstmt.setString(4, Tools.getString_gbk_to_iso(content));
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
 
   public static ArrayList<GM_Msg_Case> getTS_List(int page)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select A.id,A.case_id,A.role_id,A.content,A.creation_date,A.state,B.gm_id,A.role_name from xiyou_gm_ts as A ,sanguo_gm_msg as B   where A.state=1 and A.case_id=B.id order by A.creation_date desc limit ?,30");
       pstmt.setInt(1, page * 30);
 
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         GM_Msg_Case om = new GM_Msg_Case();
 
         om.setId(rs.getInt("id"));
         om.setScore(rs.getInt("case_id"));
         om.setGm_id(rs.getInt("gm_id"));
         om.setUser_id(rs.getInt("role_id"));
         om.setUser_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("role_name")));
         om.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         om.setCreation_date(rs.getTimestamp("creation_date"));
         list.add(om);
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
 
   public static String getRole_sid(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     String sid = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select B.sid from xiyou_user_role as A , user_session as B where A.id=? and A.user_id=B.userid ");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         sid = Tools.getString_ISO_8859_1_to_gbk(rs.getString("sid"));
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
     return sid;
   }
 
   public static String getUserPay(int role_id, int pageid, int gm_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT  money,rmb,paytype,payphone,state,creation_date,confirm_date,cardnum,cid,cardpassword FROM xiyou_pay where userid=? order by creation_date desc  limit ?,50");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, pageid * 50);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         int money = rs.getInt("money");
         int rmb = rs.getInt("rmb");
         int paytype = rs.getInt("paytype");
         String payphone = Tools.getString_ISO_8859_1_to_gbk(rs.getString("payphone"));
         int state = rs.getInt("state");
         String time = rs.getString("creation_date");
         String cardnum = rs.getString("cardnum");
         String cardpwd = rs.getString("cardpassword");
         String ally = "";
         String ss = "";
         if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC"))) {
           int cid = rs.getInt("cid");
           ally = getSelectAllyForCid(cid) == "" ? cid : getSelectAllyForCid(cid);
           ss = "官方";
           if (SanGuoUtil.isSDK_channel(cid)) {
             ss = "非官方";
           }
         }
         String type_name = "";
 
         switch (paytype)
         {
         case 1:
           type_name = "兑换";
           break;
         case 10:
           type_name = "神州行";
           break;
         case 11:
           type_name = "盛大卡";
           break;
         case 12:
           type_name = "征途卡";
           break;
         case 14:
           type_name = "QQ卡";
           break;
         case 16:
           type_name = "联通卡";
           break;
         case 21:
           type_name = "电信卡";
           break;
         case 88:
           type_name = "支付宝";
           break;
         default:
           type_name = "其他";
         }
 
         if ((gm_id == 5) || (gm_id == 61))
           rtn = rtn + "<TR><TD>" + money + "</TD><TD>" + rmb + "</TD><TD>" + type_name + "</TD><TD>" + cardnum + "</TD><TD>" + cardpwd + "</TD><TD>" + payphone + "</TD><TD>" + state + "</TD><TD>" + ss + "</TD><TD>" + ally + "</TD><TD>" + time + "</TD></TR>";
         else {
           rtn = rtn + "<TR><TD>" + money + "</TD><TD>" + rmb + "</TD><TD>" + type_name + "</TD><TD>" + cardnum + "</TD><TD>" + payphone + "</TD><TD>" + state + "</TD><TD>" + ss + "</TD><TD>" + ally + "</TD><TD>" + time + "</TD></TR>";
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
       catch (Exception localException6) {
       }
     }
     return rtn;
   }
 
   public static ArrayList<Order_Bean> getUserBankOrder(int role_id, int pageid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT id,user_id,count,price,creation_date,(count-cj_count)*price as s from xiyou_gold_order_buy  where user_id=? and state<2 order by id desc  limit ?,50");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, pageid * 50);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Order_Bean o_bean = new Order_Bean();
 
         int id = rs.getInt("id");
         int count = rs.getInt("count");
         int price = rs.getInt("price");
         int s = rs.getInt("s");
         String time = rs.getString("creation_date");
 
         o_bean.setId(id);
         o_bean.setCount(count);
         o_bean.setPrice(price);
         o_bean.setGoods_id(s);
         o_bean.setGoods_name(time);
 
         list.add(o_bean);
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
     return list;
   }
 
   public static String getCardnumPay(String cardnum)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("SELECT  userid,rmb,payphone,state,creation_date,confirm_date FROM xiyou_pay where paytype=1 and cardnum = ? order by creation_date desc ");
       pstmt.setString(1, cardnum);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         int userid = rs.getInt("userid");
         int rmb = rs.getInt("rmb");
         int state = rs.getInt("state");
         String time = rs.getString("creation_date");
 
         rtn = rtn + "<TR><TD><a href='user_info.jsp?role_id=" + userid + "'>" + userid + "</a></TD><TD>" + rmb + "</TD><TD>" + cardnum + "</TD><TD>" + state + "</TD><TD>" + time + "</TD></TR>";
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
 
   public static String getArmingClassByType(int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String nr = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select class_id,name,level from xiyou_arming_class where type_id=? order by class_id");
       pstmt.setInt(1, type);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int class_id = rs.getInt("class_id");
         String name = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
         int level = rs.getInt("level");
 
         nr = nr + "<option value='" + class_id + "'>(" + level + ")" + name + "</option>";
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
     return nr;
   }
 
   public static StoneBean create_stone_for_user(int user_id, int type, int level, int k_type, int log_type)
   {
     StoneBean rtn = null;
 
     int s_id = ArmingDAO.create_stone_for_user(type, level, k_type);
 
     if (s_id > 0) {
       ArmingDAO.userAddStone(user_id, s_id);
 
       rtn = ArmingLogic.getStoneBeanByID(s_id, user_id);
 
       ArmingDAO.save_stone_log(user_id, s_id, level, log_type);
     }
 
     ArmingLogic.clearUserStoneBufByUser(user_id);
 
     return rtn;
   }
 
   public static int chang_CID_By_Uid_Loc(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" update user set cid=0 where id=? and phone <>'' ");
       pstmt.setInt(1, user_id);
       pstmt.executeUpdate();
 
       return 1;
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
       catch (Exception localException9) {
       }
     }
     return -9;
   }
 
   public static int chang_CID_By_Uid_Main(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" update user set cid=0 where id=? and phone <>'' ");
       pstmt.setInt(1, user_id);
       pstmt.executeUpdate();
 
       return 1;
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
       catch (Exception localException9) {
       }
     }
     return -9;
   }
 
   public static int update_Phone_By_Uid_Loc(int user_id, String phone, String pwd)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" update user set phone=?,password=? where id=?  ");
       pstmt.setString(1, phone);
       pstmt.setString(2, pwd);
       pstmt.setInt(3, user_id);
       pstmt.executeUpdate();
       System.out.println("mima--------------update_Phone_By_Uid_Loc:" + user_id + "|" + phone + "|" + pwd);
       return 1;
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
       catch (Exception localException9) {
       }
     }
     return -9;
   }
 
   public static int update_Phone_By_Uid_Main(int user_id, String phone, String pwd)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" update user set phone=?,password=? where id=?  ");
       pstmt.setString(1, phone);
       pstmt.setString(2, pwd);
       pstmt.setInt(3, user_id);
       pstmt.executeUpdate();
       return 1;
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
       catch (Exception localException9) {
       }
     }
     return -9;
   }
 
   public static String[] getPhone_Pwd_By_Uid_loc(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String[] rtn = new String[4];
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT  phone,password,cid,merchant_user  FROM user where id=?");
       pstmt.setInt(1, user_id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         rtn[0] = Tools.getString_ISO_8859_1_to_gbk(rs.getString("phone"));
         rtn[1] = Tools.getString_ISO_8859_1_to_gbk(rs.getString("password"));
         rtn[2] = rs.getInt("cid");
         rtn[3] = Tools.getString_ISO_8859_1_to_gbk(rs.getString("merchant_user"));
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
     return rtn;
   }
 
   public static String[] getPhone_Pwd_By_Uid_main(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String[] rtn = new String[4];
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT  phone,password,cid,merchant_user  FROM user where id=?");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         rtn[0] = Tools.getString_ISO_8859_1_to_gbk(rs.getString("phone"));
         rtn[1] = Tools.getString_ISO_8859_1_to_gbk(rs.getString("password"));
         rtn[2] = rs.getInt("cid");
         rtn[3] = Tools.getString_ISO_8859_1_to_gbk(rs.getString("merchant_user"));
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
     return rtn;
   }
 
   public static int do_chang_cid(int user_id, String phone, String pwd)
   {
     String[] ppw = getPhone_Pwd_By_Uid_loc(user_id);
 
     if ((ppw[3] == null) || (ppw[3].equals("")))
     {
       if ((ppw[0] == null) || (ppw[0].equals("")))
       {
         update_Phone_By_Uid_Loc(user_id, phone, pwd);
       }
 
       chang_CID_By_Uid_Loc(user_id);
 
       return 1;
     }
 
     int mid = 0;
     try {
       mid = Integer.parseInt(ppw[3]);
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     if (mid > 0)
     {
       String[] ppw_m = getPhone_Pwd_By_Uid_main(mid);
 
       if ((ppw_m[0] == null) || (ppw_m[0].equals("")))
       {
         update_Phone_By_Uid_Main(user_id, phone, pwd);
       }
 
       chang_CID_By_Uid_Main(mid);
       chang_CID_By_Uid_Loc(user_id);
 
       return 1;
     }
 
     return 9;
   }
 
   public static String[] getPhone_By_Uid(int user_id)
   {
     String[] ppw = getPhone_Pwd_By_Uid_loc(user_id);
 
     if ((ppw[3] == null) || (ppw[3].equals("")))
     {
       return ppw;
     }
 
     int mid = 0;
     try {
       mid = Integer.parseInt(ppw[3]);
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     if (mid > 0)
     {
       String[] ppw_m = getPhone_Pwd_By_Uid_main(mid);
 
       return ppw_m;
     }
 
     return null;
   }
 
   public static ArrayList<String[]> getDay_Pay_List()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList rtn = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT A.user_id, B.name,sum(A.gold) as g  FROM xiyou_log_gold  as A ,xiyou_user_role as B where A.type<5 and A.user_id=B.id and to_days(now())=to_days(A.creation_date) group by A.user_id order by g desc");
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         String[] tmp = new String[3];
         tmp[0] = rs.getInt("user_id");
         tmp[1] = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
         tmp[2] = rs.getInt("g");
 
         rtn.add(tmp);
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
     return rtn;
   }
 
   public static String getSKY_Day_Pay_List(String date1, String date2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String rtn = "";
     int s_rmb = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" SELECT B.merchant_user, A.rmb, A.creation_date FROM xiyou_pay as A , user as B,xiyou_user_role as C  where A.state=1 and A.userid=C.id and C.user_id=B.id and A.creation_date>? and A.creation_date<? ");
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         String sky_id = rs.getLong("merchant_user");
         int rmb = rs.getInt("rmb");
         String rq = rs.getString("creation_date");
 
         rtn = rtn + "<TR><TD>" + sky_id + "</TD><TD>" + rmb + "</TD><TD>" + rq + "</TD></TR>";
 
         s_rmb += rmb;
       }
 
       rtn = rtn + "<TR><TD>总和:</TD><TD>" + s_rmb + "</TD><TD>-</TD></TR>";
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
     return rtn;
   }
 
   public static void check_WG()
   {
     Hashtable ip_ses_HT = new Hashtable();
 
     for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
       Session sess = (Session)e.nextElement();
       if (sess != null) {
         String ip = sess.getIp();
         if (ip != null)
         {
           if (ip_ses_HT.containsKey(ip))
           {
             Integer val = (Integer)ip_ses_HT.get(ip);
             val = Integer.valueOf(val.intValue() + 1);
             ip_ses_HT.put(ip, val);
           }
           else
           {
             ip_ses_HT.put(ip, Integer.valueOf(1));
           }
 
         }
 
       }
 
     }
 
     Enumeration keys = ip_ses_HT.keys();
     while (keys.hasMoreElements())
     {
       String ip = (String)keys.nextElement();
       if (SanGuoUtil.isPcAccess(ip))
       {
         Integer val = (Integer)ip_ses_HT.get(ip);
         if (val.intValue() > 3)
         {
           for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
             Session sess = (Session)e.nextElement();
             if (sess != null) {
               String sip = sess.getIp();
               if ((sip != null) && (sip.equals(ip)))
               {
                 addWG_Log(sess.getRoleid(), ip, sess.getUa());
               }
             }
           }
         }
       }
     }
   }
 
   public static void addWG_Log(int user_id, String ip, String ua)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     if (ua == null) ua = "";
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_log_wg(role_id,ip,ua,creation_date)values(?,?,?,now())");
       pstmt.setInt(1, user_id);
       pstmt.setString(2, ip);
       pstmt.setString(3, ua);
 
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
 
   public static ArrayList<GM_Msg_Case> get_ZQHD_msg_For_HD()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_ZQHD_HELP);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         GM_Msg_Case ggk = new GM_Msg_Case();
         ggk.setId(rs.getInt("id"));
         ggk.setGm_id(rs.getInt("subareaid"));
         ggk.setUser_id(rs.getInt("roleid"));
         ggk.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         ggk.setCreation_date(rs.getTimestamp("creation_date"));
 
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
 
   public static ArrayList<YDCard_Info> get_ZQHD_Card_1()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_ZQHD_SQ);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         YDCard_Info ggk = new YDCard_Info();
         ggk.setSkyid(rs.getLong("skyid"));
         ggk.setSubareaid(rs.getInt("subareaid"));
         ggk.setRoleid(rs.getInt("roleid"));
         ggk.setType(rs.getInt("type"));
 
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
 
   public static ArrayList<YDCard_Info> get_ZQHD_Card_2()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_ZQHD_SQ_2);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         YDCard_Info ggk = new YDCard_Info();
         ggk.setSkyid(rs.getLong("skyid"));
         ggk.setSubareaid(rs.getInt("subareaid"));
         ggk.setRoleid(rs.getInt("roleid"));
         ggk.setType(rs.getInt("type"));
         ggk.setCardnum(rs.getString("cardnum"));
         ggk.setCardpwd(rs.getString("cardpwd"));
 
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
 
   public static ArrayList<YDCard_Info> get_ZQHD_Card_0()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_ZQHD_SQ_0);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         YDCard_Info ggk = new YDCard_Info();
         ggk.setSkyid(rs.getLong("skyid"));
         ggk.setSubareaid(rs.getInt("subareaid"));
         ggk.setRoleid(rs.getInt("roleid"));
         ggk.setType(rs.getInt("type"));
         ggk.setCardnum(rs.getString("cardnum"));
         ggk.setCardpwd(rs.getString("cardpwd"));
 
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
 
   public static int set_ZQHD_Card_PW(long skyid, String cardnum, String cardpwd)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(UPDATE_ZQ_MSG_STATE);
       pstmt.setString(1, cardnum);
       pstmt.setString(2, cardpwd);
       pstmt.setLong(3, skyid);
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
 
   public static int add_ZQHD_msg(long skyid, int sub_id, int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(ADD_ZQCARD_MSG);
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, sub_id);
       pstmt.setInt(3, roleid);
       pstmt.setString(4, Tools.getString_gbk_to_iso("您的充值卡密码已经发出,请在物品页面查看."));
 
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
 
   public static ArrayList<GM_Msg_Case> get_Master_SJ_list()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_MASTER_SJ_LIST);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         GM_Msg_Case ggk = new GM_Msg_Case();
         ggk.setId(rs.getInt("id"));
         ggk.setGm_id(rs.getInt("subid"));
         ggk.setUser_id(rs.getInt("roleid"));
         ggk.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         ggk.setCreation_date(rs.getTimestamp("creation_date"));
         ggk.setState(rs.getInt("type"));
 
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
 
   public static ArrayList<YDCard_Info> get_CZ_Card_1()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_CZ_SQ);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         YDCard_Info ggk = new YDCard_Info();
         ggk.setSkyid(rs.getLong("skyid"));
         ggk.setSubareaid(rs.getInt("subareaid"));
         ggk.setRoleid(rs.getInt("roleid"));
         ggk.setType(rs.getInt("type"));
 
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
 
   public static ArrayList<YDCard_Info> get_CZ_Card_2()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_CZ_SQ_2);
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         YDCard_Info ggk = new YDCard_Info();
         ggk.setSkyid(rs.getLong("skyid"));
         ggk.setSubareaid(rs.getInt("subareaid"));
         ggk.setRoleid(rs.getInt("roleid"));
         ggk.setType(rs.getInt("type"));
         ggk.setCardnum(rs.getString("cardnum"));
         ggk.setCardpwd(rs.getString("cardpwd"));
 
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
 
   public static ArrayList<GM_Msg_Case> get_CZCARD_msg_For_HD()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SEL_CZCARD_HELP);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         GM_Msg_Case ggk = new GM_Msg_Case();
         ggk.setId(rs.getInt("id"));
         ggk.setGm_id(rs.getInt("subareaid"));
         ggk.setUser_id(rs.getInt("roleid"));
         ggk.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         ggk.setCreation_date(rs.getTimestamp("creation_date"));
 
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
 
   public static int set_CZ_Card_PW(long skyid, String cardnum, String cardpwd)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(UPDATE_CZ_MSG_STATE);
       pstmt.setString(1, cardnum);
       pstmt.setString(2, cardpwd);
       pstmt.setLong(3, skyid);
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
 
   public static int add_CZCARD_msg(long skyid, int sub_id, int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(ADD_CZCARD_MSG);
       pstmt.setLong(1, skyid);
       pstmt.setInt(2, sub_id);
       pstmt.setInt(3, roleid);
       pstmt.setString(4, Tools.getString_gbk_to_iso("您的充值卡密码已经发出,请在物品页面查看."));
 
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
 
   public static synchronized int get_New_GMmsg_count()
   {
     if (System.currentTimeMillis() - gmmsg_last_update > 5000L)
     {
       new_gmmsg_count = SanGuoLogic.getMyOffMessage(1001).size();
       gmmsg_last_update = System.currentTimeMillis();
     }
 
     return new_gmmsg_count;
   }
 
   public static int[] getReg_TJ_2(int scid, String date1, String date2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int[] rtn = new int[4];
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String sql = "SELECT count(1) as r FROM `user` where creation_date>? and creation_date<? ";
       if (scid > 0) sql = sql + " and cid=" + scid;
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[0] = rs.getInt("r");
       }
 
       rs.close();
       pstmt.close();
 
       sql = "SELECT count(1) as s FROM `user`where creation_date>? and creation_date<? and ff_state>0   ";
       if (scid > 0) sql = sql + " and cid=" + scid;
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[1] = rs.getInt("s");
       }
 
       rs.close();
       pstmt.close();
 
       sql = "SELECT count(1) as p FROM `league_page_log` where  creation_date>? and creation_date<? ";
       if (scid > 0) sql = sql + " and pageid=" + scid;
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[2] = rs.getInt("p");
       }
 
       sql = "SELECT count(1) as s FROM `user`where creation_date>? and creation_date<? and ff_state=1";
       if (scid > 0) sql = sql + " and cid=" + scid;
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, date1);
       pstmt.setString(2, date2);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         rtn[3] = rs.getInt("s");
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
 
   public static ArrayList<OffMessage> getUserContactRole(int roleid, int pageid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select from_rid,from_username,to_rid from xiyou_user_message where to_rid = ? and from_rid>1000 and to_days(now() )-to_days(creation_date)<=30  group by from_rid order by creation_date desc limit ?,15");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, pageid * 15);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         OffMessage om = new OffMessage();
         om.setFrom_rid(rs.getInt("from_rid"));
         om.setTo_rid(rs.getInt("to_rid"));
         om.setFrom_username(Tools.getString_ISO_8859_1_to_gbk(rs.getString("from_username")));
         list.add(om);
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
 
   public static ArrayList<OffMessage> getUserContactMessage(int from_rid, int roleid, int pageid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select from_rid,to_rid,offmessage,from_username,to_username,message,creation_date from xiyou_user_message where (to_rid = ? and from_rid=?) or (to_rid = ? and from_rid=?)order by creation_date desc limit ?,15");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, from_rid);
       pstmt.setInt(3, from_rid);
       pstmt.setInt(4, roleid);
       pstmt.setInt(5, 15 * pageid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         OffMessage om = new OffMessage();
         om.setFrom_rid(rs.getInt("from_rid"));
         om.setTo_rid(rs.getInt("to_rid"));
         om.setOffmessage(rs.getInt("offmessage"));
         om.setFrom_username(Tools.getString_ISO_8859_1_to_gbk(rs.getString("from_username")));
         om.setTo_username(Tools.getString_ISO_8859_1_to_gbk(rs.getString("to_username")));
         om.setMessage(Tools.getString_ISO_8859_1_to_gbk(rs.getString("message")));
         om.setCreation_date(Tools.getString_ISO_8859_1_to_gbk(rs.getString("creation_date")));
         list.add(om);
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
 
   public static Edition_version getEdition_version(int terrace, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Edition_version ed = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_edition_version_logs where terrace=? and state=?");
       pstmt.setInt(1, terrace);
       pstmt.setInt(2, state);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         ed = new Edition_version();
         ed.setEdition(rs.getInt("terrace"));
         ed.setState(rs.getInt("state"));
         ed.setVersion(rs.getInt("version"));
         ed.setMsg(Tools.getString_ISO_8859_1_to_gbk(rs.getString("msg")));
         ed.setUrl(Tools.getString_ISO_8859_1_to_gbk(rs.getString("url")));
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
     return ed;
   }
 
   public static void insert_sky_master_chinamobile_log(String phone, String cpServiceId, String consumeCode, String orderid, String translDO, String versionld, int status) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       String sql = "insert into `china_mobile_buy_tools_log`  values(?,?,?,?,?,?,now())";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setString(1, phone);
       pstmt.setString(2, cpServiceId);
       pstmt.setString(3, consumeCode);
       pstmt.setInt(4, status);
       pstmt.setString(5, orderid);
       pstmt.setString(6, translDO);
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.ht.HTDao
 * JD-Core Version:    0.6.2
 */