 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.AllyBean;
 import com.game.xiyou.bean.ArenaTime;
 import com.game.xiyou.bean.ArmingBean;
 import com.game.xiyou.bean.ArmingIncAttValueTemp;
 import com.game.xiyou.bean.BatchDownload;
 import com.game.xiyou.bean.Contacts;
 import com.game.xiyou.bean.CorpsBean;
 import com.game.xiyou.bean.DuelBean;
 import com.game.xiyou.bean.FightResult;
 import com.game.xiyou.bean.GM_Deal_Msg;
 import com.game.xiyou.bean.GM_Msg;
 import com.game.xiyou.bean.GM_Msg_Case;
 import com.game.xiyou.bean.GameAnswerQuestion;
 import com.game.xiyou.bean.GameAnswerUser;
 import com.game.xiyou.bean.GameDaXiaoRcd;
 import com.game.xiyou.bean.GameDaXiaoUser;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.HD_send_cortege;
 import com.game.xiyou.bean.HouseBean;
 import com.game.xiyou.bean.LastPunlder;
 import com.game.xiyou.bean.LushuBean;
 import com.game.xiyou.bean.LvlInit;
 import com.game.xiyou.bean.MAF_Player;
 import com.game.xiyou.bean.MapPosBean;
 import com.game.xiyou.bean.MatchSchedule;
 import com.game.xiyou.bean.MyArming;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.NPCFailEvent;
 import com.game.xiyou.bean.OffMessage;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.RoleLastLog;
 import com.game.xiyou.bean.SiteArea;
 import com.game.xiyou.bean.SiteArming;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.SiteGoodsCon;
 import com.game.xiyou.bean.SitePlunder;
 import com.game.xiyou.bean.SiteSkill;
 import com.game.xiyou.bean.SkillGradeProfile;
 import com.game.xiyou.bean.SubAreaBean;
 import com.game.xiyou.bean.UserInfo;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.User;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.io.PrintStream;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 
 public class SanGuoDAO
 {
   private static String UPDATE_ROLE_CUR_XY = "update xiyou_role_last_logs set no_hd_scene_x=?,no_hd_scene_y=? where role_id=?";
   private static String SELECT_ROLE_LAST_LOGS = "select * from xiyou_role_last_logs where role_id = ?";
   private static String INSERT_ROLE_CUR_SITE = "insert into xiyou_role_last_logs(role_id,site_id,from_site,from_site2)values(?,?,?,?)";
   private static String UPDATE_ROLE_CUR_SITE2 = "update xiyou_role_last_logs set site_id = ?,from_site = ?,from_site2=? where role_id = ?";
   private static String UPDATE_ROLE_CUR_SITE = "update xiyou_role_last_logs set site_id = ?,from_site = ? where role_id = ?";
   private static String INSERT_ROLE_STEP_SITE_LOG = "insert into xiyou_user_step_log(user_id,from_site_id,to_site_Id,type,creation_date)values(?,?,?,?,now())";
 
   private static String SELECT_LVL_INIT = "select * from xiyou_grade_init where lvl = ?";
   private static String SELECT_SITE = "select A.*,B.district_id from xiyou_site as A,xiyou_site_area as B where A.id = ? and A.open = 0 and A.area_id = B.id";
 
   private static String SELECT_SITE_LEVEL = "select id,level from xiyou_site where id=?";
 
   private static String SELECT_USER_HOUSE_SITE = "select * from xiyou_role_house where role_id = ? and id = ?";
   private static String INSERT_USER_HOUSE = "insert into xiyou_role_house(role_id,house_id,site_id,creation_date)values(?,?,?,now())";
 
   private static String SELECT_CORPS = "select * from xiyou_corps where id = ?";
 
   public static String SELECT_SKILL_GRADE_PROFILE = "select * from game_skill_grade_profile where skillid = ? and grade = ?";
 
   private static String SELECT_USER_GOODS_LIST = "select a.*,b.* from xiyou_user_goods as a,xiyou_goods as b where a.role_id = ? and a.goodsid = b.id limit ?,?";
   private static String SELECT_USER_ALL_GOODS = "select * from xiyou_user_goods where role_id = ?";
 
   public static String SELECT_USER_ARMING_LUNK_SUM_IN_USE_BY_TYPEID = "select sum(b.luck_increment) from game_user_arming as a,game_arming as b where a.state = 1 and a.user_id = ? and a.typeid = ? and a.armingid = b.id";
 
   public static String SELECT_USER_ARMING_AGI_SUM_IN_USE_BY_TYPEID = "select sum(b.agi_increment) from game_user_arming as a,game_arming as b where a.state = 1 and a.user_id = ? and a.typeid = ? and a.armingid = b.id";
 
   public static String SELECT_SITE_ARMING = "select a.*,b.* from xiyou_site_arming as a,game_arming as b where a.site_id = ? and a.type_id=? and a.arming_id = b.id limit ?,?";
   public static String SELECT_SITE_ARMING_INFO = "select a.*,b.* from xiyou_site_arming as a,game_arming as b where a.site_id = ? and a.arming_id = ? and a.arming_id = b.id";
   public static String SELECT_ARMING_INFO = "select * from game_arming where id = ?";
 
   public static String SELECT_SITE_SKILL = "select a.*,b.* from xiyou_site_skill as a,game_skill as b where a.site_id = ? and a.type_id=? and a.skill_id = b.id limit ?,?";
   public static String SELECT_SITE_SKILL_INFO = "select a.*,b.* from xiyou_site_skill as a,game_skill as b where a.site_id = ? and a.skill_id = ? and a.skill_id = b.id";
 
   public static String PLAYER_KILL_NPC_NUM = "select num from xiyou_player_kill_npc_logs where user_id = ? and npc_id = ?";
   public static String INSERT_PLAYER_KILL_NPC_LOGS = "insert into xiyou_player_kill_npc_logs(user_id,npc_id,num)values(?,?,?)";
   public static String INCREATE_PLAYER_KILL_NPC_NUM = "update xiyou_player_kill_npc_logs set num = num + ? where user_id = ? and npc_id = ?";
   public static String DESCREATE_PLAYER_KILL_NPC_NUM = "update xiyou_player_kill_npc_logs set num = num - ? where user_id = ? and npc_id = ?";
   public static String DESCREATE_PLAYER_KILL_ACT_NPC_NUM = "update xiyou_player_kill_npc_logs set num = 0 where user_id = ? and npc_id = ?";
   public static String DELETE_PLAYER_KILL_NPC = "delete from xiyou_player_kill_npc_logs where user_id = ? and npc_id = ?";
 
   public static String PLAYER_USE_KOE_COUNT = "select usecount from xiyou_player_use_hoe_logs where user_id = ? and goods_id = ?";
   public static String INSERT_PLAYER_USE_DOE_LOGS = "insert into xiyou_player_use_hoe_logs(user_id,goods_id,usecount)values(?,?,?)";
   public static String INCREATE_PLAYER_USE_DOE_COUNT = "update xiyou_player_use_hoe_logs set usecount = usecount + ? where user_id = ? and goods_id = ?";
   public static String DELETE_USE_KOE_LOGS = "delete from xiyou_player_use_hoe_logs where user_id = ? and goods_id = ?";
 
   private static String SELECT_SITE_GOODS_CON = "select * from xiyou_site_goods_con where site_id = ?";
   private static String SELECT_USER_BAG_ARMING = "select a.*,b.* from game_user_arming as a,game_arming as b where a.user_id = ? and a.armingid = b.id limit ?,?";
 
   private static String INSERT_INTO_FRIEND = "insert into xiyou_user_friend(user_id,friend_id,state,creation_date)values(?,?,0,now())";
   private static String INSERT_INTO_FRIEND_STATE_1 = "insert into xiyou_user_friend(user_id,friend_id,state,creation_date)values(?,?,1,now())";
   private static String UPDATE_FRIEND_STATE = "update xiyou_user_friend set state = 1 where user_id = ? and friend_id = ?";
   private static String INCREATE_FRIEND_HYD = "update xiyou_user_friend set hyd = hyd + ? where user_id = ? and friend_id = ?";
 
   private static String CLEAR_FRIEND_HYD = "update xiyou_user_friend set hyd = 0 where user_id = ? and friend_id = ?";
 
   private static String DELETE_ADD_FRIEND = "delete from xiyou_user_friend where user_id = ? and friend_id = ? and state = 0";
 
   private static String DELETE_FRIEND = "update xiyou_user_friend set state = 2 where user_id = ? and friend_id = ? and state = 1";
   private static String IS_DELETE_FRIEND = "select * from xiyou_user_friend where user_id = ? and friend_id = ? and state = 2";
   private static final String SELECT_MY_ALL_FRIEND = "select a.*,b.name,b.lvl,b.sex from `xiyou_user_friend` as a,xiyou_user_role as b where a.user_id = ? and a.state = 1 and a.friend_id = b.id order by a.hyd desc";
   private static final String SELECT_RECENT_CONTACTS = "SELECT * FROM xiyou_user_recent WHERE user_id = ? ORDER BY creation_date LIMIT 30";
   private static final String CLEAR_RECENT_CONTACTS = "DELETE FROM xiyou_user_recent WHERE user_id = ?";
   private static final String INSERT_RECENT_CONTACTS = "INSERT INTO xiyou_user_recent(user_id, contacts_id, creation_date)values(?,?,NOW())";
   public static String SELECT_WIN_HONOUR = "select * from game_pk_honour_value where wingrade = ?";
 
   private static String SELECT_ARENA_MONTH_FIGHT_DETAIL = "SELECT * FROM `xiyou_arena_fight_logs` where (player1 = ? or player2 = ?) and YEAR(creation_date) = YEAR(now()) and month(creation_date)=month(now()) order by creation_date desc limit ?,?";
   private static String SELECT_ARENA_FIGHT_DETAIL = "SELECT * FROM `xiyou_arena_fight_logs` where arenaid = ? and (player1 = ? or player2 = ?) order by creation_date desc limit ?,?";
   private static String SELECT_ARENA_WINCOUNT = "SELECT * FROM `xiyou_arena_player` where arenaid = ? order by jf desc,lastupdatetime asc limit ?,?";
   private static String SELECT_ARENA_WINCOUNT1 = "SELECT * FROM `xiyou_arena_player` where arenaid = ? order by jf desc,lastupdatetime asc";
   private static String SELECT_ARENA_PLAYER_WINCOUNT = "SELECT * FROM `xiyou_arena_player` where arenaid = ? and playerid = ?";
   private static String UDPATE_ARENA_FINISH = "update xiyou_arena set state = 1 where id = ?";
 
   private static String INSERT_AREA = "insert into xiyou_arena(starttime,create_date) select DATE_ADD(starttime, INTERVAL 7 DAY),now() from xiyou_arena where state = 1 order by starttime desc limit 1";
   public static String INSERT_AREA_FIGHT = "insert into xiyou_arena_fight_logs(arenaid,player1,name1,player2,name2,winer,jf,creation_date)values(?,?,?,?,?,?,?,now())";
   public static String INSERT_ARENA_FIGHT_PLAYER = "insert into xiyou_arena_player(arenaid,playerid,playername,num)values(?,?,?,?)";
   public static String UPDATE_ARENA_FIGHT_TIMES = "update xiyou_arena_player set times = times + 1 where arenaid = ? and playerid = ?";
   public static String SELECT_ARENA_LIST = "select * from xiyou_arena where state =1 order by id desc limit ?,?";
   public static String SELECT_ARENA = "select * from xiyou_arena where state = 0 order by starttime asc limit 1";
   public static String SELECT_RAND_PLAYER = "select * from `xiyou_arena_player` where arenaid = ? and times >= 3 order by rand() limit 20";
   public static String SELECT_ARENA_FIGHT_COUNT = "SELECT count(1) FROM `xiyou_arena_fight_logs` where arenaid =? and (player1 = ? or player2 = ?)";
   public static String SELECT_ARENA_FIGHT_COUNT3 = "select count(player1) as count,player1 as player from xiyou_arena_fight_logs where arenaid = ? group by player1";
   public static String SELECT_ARENA_FIGHT_COUNT3_2 = "select count(player2) as count,player2 as player from xiyou_arena_fight_logs where arenaid = ? group by player2";
   public static String UPDATE_PLAYER_FIGHT_JF = "update xiyou_arena_player set jf = jf + ?,lastupdatetime=now() where arenaid = ? and playerid = ?";
   public static String UPDATE_PLAYER_FIGHT_JF_1 = "update xiyou_arena_player set jf = jf + ? where arenaid = ? and playerid = ?";
 
   public static String SELECT_MONTH_JF = "select *,sum(jf) as jfcount from xiyou_arena_player where YEAR(lastupdatetime) = ? and month(lastupdatetime) = ? group by playerid order by jfcount desc,lastupdatetime asc";
 
   public static String SELECT_CHIBI_FIGHT_COUNT = "SELECT count(*) FROM `xiyou_chibi_logs` where fightid =? and (player1 = ? or player2 = ?)";
   public static String SELECT_CHIBI_FIGHT_COUNT3 = "select count(player1) as count,player1 as player from xiyou_chibi_logs where fightid=? group by player1";
   public static String SELECT_CHIBI_FIGHT_COUNT3_2 = "select count(player2) as count,player2 as player from xiyou_chibi_logs where fightid=? group by player2";
   public static String UPDATE_CHIBI_PLAYER_FIGHT_JF = "update xiyou_chibi_player set jf = jf + ?,lastupdatetime=now() where fightid = ? and playerid = ?";
   public static String INSERT_CHIBI_FIGHT_PLAYER = "insert into xiyou_chibi_player(fightid,playerid,jf,playername,side)values(?,?,?,?,?)";
   public static String INSERT_CHIBI_FIGHT = "insert into xiyou_chibi_logs(fightid,player1,name1,player2,name2,winer,winer_side,jf,fail_jf,creation_date)values(?,?,?,?,?,?,?,?,?,now())";
   private static String SELECT_CHIBI_FIGHT_PLYAER_JF = "SELECT * FROM `xiyou_chibi_player` where fightid = ? order by jf desc,lastupdatetime asc";
   public static String SELECT_CHIBI_WIN_TIMES = "select count(*) from xiyou_chibi_logs where fightid = ? and winer_side = ?";
 
   public static String SELECT_CHIBI_SIDE_PLAYER_LOGS = "select *,count(winer) as wintimes from xiyou_chibi_logs where fightid = ? and winer_side = ? group by winer order by wintimes desc limit ?,?";
   public static String SELECT_CHIBI_PLYAER_FIGHT_LOGS = "SELECT * FROM `xiyou_chibi_logs` where fightid = ? and (player1 = ? or player2 = ?) order by creation_date desc limit ?,?";
   public static String SELECT_CHIBI_FIGHT_TIME = "select * from xiyou_chibi where state = 0 order by starttime asc limit 1";
   private static String UDPATE_CHIBI_FINISH = "update `xiyou_chibi` set state = 1 where id = ?";
 
   private static String INSERT_CHIBI_TIME = "insert into xiyou_chibi(starttime,create_date) select DATE_ADD(starttime, INTERVAL 7 DAY),now() from xiyou_chibi where state = 1 order by starttime desc limit 1";
   public static String SELECT_FIGHT_RESULT = "select * from xiyou_chibi_player  where fightid = ? order by jf desc,lastupdatetime asc limit ?,?";
   public static String SELECT_FIGHT_RESULT_BY_SIDE = "select * from xiyou_chibi_player  where fightid = ? and side = ? order by jf desc,lastupdatetime";
 
   public static String SELECT_DUEL = "select * from xiyou_duel where state = 0 order by starttime asc limit 1";
   private static String UDPATE_DUEL_FINISH = "update xiyou_duel set state = 1 where id = ?";
 
   private static String INSERT_DUEL = "insert into xiyou_duel(starttime,create_date) select DATE_ADD(starttime, INTERVAL 1 DAY),now() from xiyou_duel where state = 1 order by starttime desc limit 1";
   public static String INSERT_DUEL_FIGHT = "insert into xiyou_duel_logs(duelid,player1,name1,player2,name2,winer,winexp,descr,creation_date)values(?,?,?,?,?,?,?,?,now())";
   public static String SELECT_DUEL_PLAYER_WINCOUNT = "select count(*) as wincount,sum(winexp) as winexp from `xiyou_duel_logs` where duelid = ? and winer = ?";
   public static String SELECT_DUEL_LOGS = "SELECT * FROM `xiyou_duel_logs` where duelid = ? order by creation_date desc limit ?,?";
   public static String SELECT_DUEL_PLAYER_LOGS = "SELECT * FROM xiyou_duel_logs where duelid = ? and (player1 = ? or player2 = ?)";
 
   public static String INSERT_PLUNDER_PK_FIGHT = "insert into plunder_pk_fight(player1,name1,player2,name2,winer,plunderid,creation_date)values(?,?,?,?,?,?,now())";
   public static String INSERT_PLUNDER = "insert into plunder(begin_date)values(now())";
   public static String SELECT_LAST_PLUNDER = "select * from plunder order by id desc limit 1";
   public static String SELECT_SITE_PLUNDER = "select * from plunder_site_treasure where siteid = ? and npc_id = ?";
   public static String SELECT_ALL_SITE_PLUNDER = "select * from plunder_site_treasure";
   public static String CLEAR_WINTIMES = "update plunder_site_treasure set wintimes = 0";
   public static String INCREATE_WINTIMES = "update plunder_site_treasure set wintimes = wintimes + 1 where siteid = ? and npc_id = ?";
   public static String SELECT_PLUNDER_FIGHT_FAIL = "select * from plunder_pk_fight where plunderid = ? and (player1 = ? or player2 = ?)";
   public static String SELECT_PLUNDER_FIGHT_WIN_TIMES = "select count(*) from plunder_pk_fight where plunderid = ? and winer = ?";
 
   public static String SELECT_TREASURE_ARMING = "select * from game_arming where moneytype = 1 and state =0 order by id desc limit ?,?";
   public static String INSERT_TRADE_LOGS = "insert into xiyou_trade_logs(userid,opuserid,tradetype,moneytype,money,creation_date)values(?,?,?,?,?,now())";
   public static String SELECT_SITE_AREA = "select * from xiyou_site_area where id = ?";
 
   public static String SELECT_LAST_ROLE = "select role_id from xiyou_user_last_role where user_id = ?";
   public static String SELECT_WIN_SITE_EVENT = "select * from `xiyou_pk_win_site_event` where site_id = ?";
 
   private static String SELECT_TASK_LT = "select abs(WEEK(now(),5)-WEEK(task_last_time_week,5)) as c, DAYOFWEEK(now()) dayweek from  `xiyou_manager_task` ";
   private static String SELECT_TASK_MONTH = "select abs(month(now())-month(task_last_time_month)) as c from  `xiyou_manager_task` ";
 
   private static String UPDATE_TASK_TIME = "update xiyou_manager_task set task_last_time_week=now()";
   private static String UPDATE_TASK_MONTH_TIME = "update xiyou_manager_task set task_last_time_month=now()";
 
   private static String SELECT_TASK_LT_DAY_H5 = " select task_last_time_day_h5 from `xiyou_manager_task` where (TO_DAYS(now())>TO_DAYS(task_last_time_day_h5)) and (CURTIME() + 0)-40000>0 ";
   private static String UPDATE_TASK_TIME_DAY_H5 = "update xiyou_manager_task set task_last_time_day_h5=now()";
 
   private static String SELECT_TASK_LT_DAY = "select (TO_DAYS(now())-TO_DAYS(task_last_time)) as c from  `xiyou_manager_task` ";
 
   private static String UPDATE_TASK_TIME_DAY = "update xiyou_manager_task set task_last_time=now()";
 
   private static String SELECT_TASK_LT_MIN = "SELECT  (now()+0)- (task_last_time_min+0)>500 as c  from xiyou_manager_task ";
 
   private static String UPDATE_TASK_TIME_MIN = "update xiyou_manager_task set task_last_time_min=now()";
 
   private static String SELECT_TASK_LT_1H = "SELECT  (now()+0)- (task_last_time_1h+0)>6000 as c  from xiyou_manager_task ";
   private static String UPDATE_TASK_TIME_1H = "update xiyou_manager_task set task_last_time_1h=now()";
 
   private static String SELECT_TASK_LT_30MIN = "SELECT  (now()+0)- (task_last_time_30min+0)>3000 as c  from xiyou_manager_task ";
 
   private static String UPDATE_TASK_TIME_30MIN = "update xiyou_manager_task set task_last_time_30min=now()";
   private static final String SEARCH_NAME = "select id,name from xiyou_role_name where name like ? ";
   private static final String SELECT_ALL_ROLE = "select id from xiyou_user_role";
   private static final String SELECT_ROLE_BY_NAME = "select id from xiyou_user_role where name = ?";
   private static final String UPDATE_USER_USERNAME = "update user set phone = ? where phone = ? and password = ?";
   private static final String UPDATE_USER_PASSWORD = "update user set password = ? where id = ? and password = ?";
   private static final String INSERT_FIGHT_LOGS = "insert into fight_logs(player1,player2,type,win,bet,creation_date)values(?,?,?,?,?,now())";
   private static final String APPLY_ACCOUNT = "SELECT b.* FROM  forum_session as a,forum_user as b where sid = ? and a.userid = b.id";
   private static final String SELECT_USER_BY_PHONE = "select * from user where phone = ?";
   private static final String INSERT_ACCOUNT = "insert into user(phone,password)values(?,?)";
   private static final String INSERT_MESSAGE = "insert into xiyou_user_message(from_rid,from_username,to_rid,to_username,message,offmessage,creation_date)values(?,?,?,?,?,?,now())";
   private static final String SELECT_MESSAGE = "select * from xiyou_user_message where (to_rid = ? and from_rid = ?) or (to_rid = ? and from_rid = ?) order by creation_date asc";
   private static final String UPDATE_MESSAGE_OFF_STATE = "update xiyou_user_message set offmessage = 0 where to_rid = ? and offmessage = 1";
   private static final String DELETE_MESSAGE = "delete from xiyou_user_message where to_rid = ?";
   private static final String DELETE_KEFU_OFFMESSAGE = "delete from xiyou_user_message where from_rid = ? and to_rid = ?";
   private static final String SELECT_OFFMESSAGE = "select from_rid,from_username,to_rid,to_username,message,offmessage,creation_date from xiyou_user_message where to_rid = ? and offmessage = 1 order by creation_date desc";
   private static final String CLEAR_USER_KILLNUM = "update xiyou_user_role set killnum = 0 where killnum > 0";
   public static final String INSERT_SYSTEM_MESSAGE = "insert into xiyou_system_message(message,creation_date)values(?,now())";
   public static final String SELECT_SYSTEM_MESSAGE = "select * from xiyou_system_message where id > ? and (dayofmonth(now()) - dayofmonth(creation_date)) < 4";
   public static final String SELECT_LAST_SYSTEM_MESSAGE_ID = "select id from xiyou_system_message order by id desc limit 1";
   public static final String UPDATE_USER_LAST_MESSAGE_ID = "update xiyou_user_role set lastsysmessid = ? where id = ?";
   public static final String SELECT_USER_LAST_MESSAGE_ID = "select lastsysmessid from xiyou_user_role where id = ?";
   private static final String INSERT_USER_FOR_ELSE = "insert into user(phone,password,ip,cid,active,creation_date)values(?,?,?,?,?,now())";
   private static final String INSERT_USER = "insert into user(phone,password,ip,cid,active,merchant_user,creation_date)values(?,?,?,?,?,?,now())";
   private static final String INSERT_USER_FOR_JAVA = "insert into user(phone,password,ip,cid,active,mem,creation_date,intro)values(?,?,?,?,?,?,now(),?)";
   private static final String SELECT_TEMP_REGISTER_INDEX = "SELECT temp_register_index FROM `xiyou_manager_task`";
   private static final String SELECT_WAPPUSHPAY_INDEX = "SELECT wappushpayindex FROM `xiyou_manager_task`";
   private static final String INCREATE_TEMP_REGISTER_INDEX = "UPDATE xiyou_manager_task set temp_register_index = temp_register_index + 1";
   private static final String INCREATE_WAPPUSHPAY_INDEX = "UPDATE xiyou_manager_task set wappushpayindex = wappushpayindex + 1";
   private static final String BIND_USER_PHONE = "update user set phone = ?,active = 1 where id = ?";
   private static final String DELETE_USER_BY_ID = "delete from user where id = ?";
   private static final String SELECT_ALLY = "SELECT * FROM `xiyou_ally` WHERE id = ?";
   public static final String SELECT_USER_SMS_COUNT = "select count(id) from xiyou_pay where payphone = ? and YEAR(creation_date) = YEAR(now()) and month(creation_date) = month(now()) and paytype = 3";
   public static final String SELECT_USER_SMS_COUNT_TODAYS = "select count(id) from xiyou_pay where payphone = ? and to_days(creation_date) = to_days(now()) and paytype = 3";
   public static final String SELECT_USER_PUSH_COUNT = "select count(*) from xiyou_wappushpay_log where misc_mid = ? and YEAR(creation_date) = YEAR(now()) and month(creation_date) = month(now())";
   public static final String INSERT_PUSH_LOGS = "insert into xiyou_wappushpay_log(misc_mid,phone,creation_date)values(?,?,now())";
   public static final String SELECT_USER_PUSH_COUNT_BY_PHONE = "select count(*) from xiyou_wappushpay_log where phone = ? and YEAR(creation_date) = YEAR(now()) and month(creation_date) = month(now())";
   private static final String SELECT_UNDEAL_MSG_LIST = "select * from sanguo_gm_deal_message where synstate=0 order by creation_date desc";
   private static final String SELECT_MYUNDEAL_MSG_LIST = "select * from sanguo_gm_deal_message where from_rid = ? order by creation_date desc";
   private static final String SELECT_MYCASE_LIST = "select * from `sanguo_gm_msg` where user_id = ? and state < 2 order by creation_date desc";
   private static final String SELECT_MYDEALING_CASE_LIST = "select * from `sanguo_gm_msg` where user_id = ? and state < 2 and score=0 order by creation_date desc";
   private static final String SELECT_FINISH_STATE = "select state from `sanguo_gm_msg` where id = ? ";
   private static final String INSERT_QUEST_TO_UNDEAL = "insert into sanguo_gm_deal_message (from_rid,from_username,message_title,message,creation_date)values(?,?,?,?,now())";
   private static final String INSERT_QUEST_TO_DEAL = "insert into sanguo_gm_msg_list (case_id,is_send,message,creation_date)values(?,0,?,now())";
   private static final String UPDATE_DEALED_QUEST = "update sanguo_gm_msg set state = 2 where id = ?";
   private static final String UPDATE_DEALING_QUEST = "update sanguo_gm_msg set score=100 ,state = 0 where id = ?";
   private static final String DELETE_UNDEALED_QUEST_BY_ID = "delete from sanguo_gm_deal_message where id = ?";
   private static final String SELECT_DEALED_QUEST = "select * from `sanguo_gm_msg_list` where case_id = ? order by creation_date desc";
   private static final String SELECT_MYCASE = "select * from `sanguo_gm_msg` where id = ?";
   private static final String HAS_CASE_COMMENT_IN_10MIN = "SELECT count(*) as count FROM `sanguo_gm_msg` where user_id = ? and gm_id = ? and score = ? and UNIX_TIMESTAMP(NOW())<UNIX_TIMESTAMP(update_date)+600 ";
   private static final String UPDATE_CASE_COMMENT = "update sanguo_gm_msg set score = ? where id = ?";
   private static final String INSERT_KEFU_CASE_SCORE = "insert into sanguo_kefu_case_score(score,caseid,send_oracle,creation_date)values(?,?,0,now())";
   private static final String UPDATE_CASE_HASNEW = "update sanguo_gm_msg set has_new = 1 where id = ?";
   private static final String SELECT_NEWQUEST_SYNSTATE = "select `synstate` from `sanguo_gm_deal_message` where id = ?";
   private static String UPDATE_DAY_ROLE_HYD = "update xiyou_user_role set hyd=hyd-5 where hyd>=5 and (to_days(now())-to_days(last_logon))>1";
   public static final String SELECT_SUBAREA_BY_PAYFLAG = "select * from `xiyou_subarea` where payflag = ?";
   public static final String SELECT_SUBAREA_BY_ID = "select * from `xiyou_subarea` where id = ?";
   public static String SELECT_ARENA_FIGHT = "select * from `xiyou_arena_fight_logs` where arenaid = ? and (player1 = ? or player2 = ?) and to_days(creation_date)=to_days(now())";
   public static String SELECT_AREAND_FIGHT_LOGS = "SELECT * FROM xiyou_arena_fight_logs where arenaid = ? and player1 = ? and player2 = ?  and to_days(creation_date)=to_days(now())";
 
   public static final String[] DAY_H5_DEL = { 
     "update xiyou_gold_order_buy set state = 0,cj_count=0 where user_id = 1000", 
     "delete from xiyou_kill_match   where to_days(now())-to_days(createtime)>30  ", 
     "delete from xiyou_kill_logs  where to_days(now())-to_days(createtime)>30 ", 
     "delete from xiyou_kill_item  where to_days(now())-to_days(createtime)>30", 
     "DELETE FROM game_chibi_rnd WHERE to_days(now())-to_days(creation_time) > 7", 
     "DELETE FROM game_chibi_role WHERE to_days(now())-to_days(creation_time) > 7", 
     "delete from xiyou_log_gsds", 
     "delete from xiyou_log_arming where to_days(now())-to_days(creation_date)>7", 
     "delete from xiyou_log_fj where to_days(now())-to_days(creation_date)>7", 
     "delete from xiyou_log_fj_zs where to_days(now())-to_days(creation_date)>7", 
     "insert into `xiyou_log_gold_bak` select * from xiyou_log_gold where to_days(now())-to_days(creation_date)>30", 
     "delete from xiyou_log_gold where to_days(now())-to_days(creation_date)>30", 
     "delete from xiyou_log_goods where to_days(now())-to_days(creation_date)>7", 
     "insert into `xiyou_log_money_bak` select * from xiyou_log_money where to_days(now())-to_days(creation_date)>7", 
     "delete from xiyou_log_money where to_days(now())-to_days(creation_date)>7", 
     "delete from xiyou_log_scboy where to_days(now())-to_days(creation_date)>7", 
     "delete from xiyou_log_stone where to_days(now())-to_days(creation_date)>30", 
     "delete from xiyou_log_gold_bak where to_days(now())-to_days(creation_date)>60", 
     "delete from xiyou_log_money_bak where to_days(now())-to_days(creation_date)>60", 
     "delete from xiyou_log_stone where to_days(now())-to_days(creation_date)>30", 
     "delete from xiyou_barrack_xl where to_days(now())-to_days(creation_date)>10", 
     "delete from  xiyou_pay where state=0 and to_days(now())-to_days(creation_date)>90", 
     "delete from xiyou_bourse_order_sell_goods where  (state=3 or state=2) and to_days(now())-to_days(creation_date)>10", 
     "delete from xiyou_bourse_order_buy_goods where  (state=3 or state=2) and to_days(now())-to_days(creation_date)>10", 
     "delete from xiyou_user_friend where  state = 2 and to_days(now())-to_days(creation_date)>2 ", 
     "insert into `xiyou_role_name` select id,name,creation_date from xiyou_user_role where to_days(now())-to_days(creation_date)=1 and name<>'西游新手'", 
     "delete from `xiyou_hd_player_blessing` where (to_days(now())-to_days(creation_date))>30", 
     "delete from xiyou_gold_order_buy where  (state=3 or state=2) and to_days(now())-to_days(creation_date)>20", 
     "delete from xiyou_gold_order_sell where  (state=3 or state=2) and to_days(now())-to_days(creation_date)>20", 
     "delete from sanguo_gm_deal_message where synstate='1' and to_days(now())-to_days(creation_date)>10", 
     "delete from xiyou_bank_account_log where to_days(now())-to_days(creation_date)>30", 
     "delete from xiyou_bank_account_gold_log where to_days(now())-to_days(creation_date)>30", 
     "delete from xiyou_user_stall_log where to_days(now())-to_days(creation_date)>60", 
     "delete from  xiyou_shitu where to_days(now())-to_days(creation_date)>30 and state<0 ", 
     "update `xiyou_user_role` set attpoint=attpoint+(lvl*8 -(hp_p+mp_p+ap_p+sp_p+attpoint)) where (hp_p+mp_p+ap_p+sp_p+attpoint)<lvl*8 ", 
     "update  xiyou_user_role   set name=REPLACE(name,'&amp;','&') where name like '%&amp;%'", 
     "update  xiyou_user_role   set name=REPLACE(name,'&apos;',',') where name like '%&apos;%'", 
     "update  xiyou_user_role   set sinew=0 where sinew<0 ", 
     "update xiyou_player_cortege set mqd=0 where mqd<0", 
     "update `xiyou_player_cortege`  set attpoint=attpoint+(lvl*8- (hp_p+mp_p+ap_p+sp_p+attpoint)) where (hp_p+mp_p+ap_p+sp_p+attpoint)<lvl*8 ", 
     "delete FROM xiyou_user_message where   message like '%<img src=%' ", 
     "delete FROM xiyou_user_message where  to_days(now())-to_days(creation_date)>30 ", 
     "delete FROM xiyou_user_message where  to_days(now())-to_days(creation_date)>3 and from_rid=1000 ", 
     "delete from fight_logs where to_days(now())-to_days(creation_date)>15", 
     "delete FROM xiyou_mail   where to_days(now())-to_days(creation_date)>10 ", 
     "delete FROM xiyou_mail_attachment  where mail_id not in (select id from xiyou_mail )", 
     "delete from game_shitou where to_days(now())-to_days(creation_date)>15", 
     "delete from xiyou_system_message where to_days(now())-to_days(creation_date)>7", 
     "delete from xiyou_shitu_sml_add_logs where to_days(now())-to_days(creation_date)>2", 
     "delete from xiyou_shitu_sml_logs where to_days(now())-to_days(creation_date)>2", 
     "update xiyou_user_goods set num=1 where goodsid=283 and num>2 ", 
     "delete from xiyou_user_step_log where to_days(now())-to_days(creation_date)>7 ", 
     "update `xiyou_player_cortege` as A ,xiyou_user_role as B set A.pos=0 where A.pos>0 and A.role_id=B.id and A.lvl-10>B.lvl", 
     "delete from xiyou_hd_player_blessing where (to_days(now())-to_days(creation_date))>30", 
     "delete from xiyou_hd_reward_logs where to_days(now())-to_days(creation_date)>30", 
     "delete from xiyou_hd_reward_fj_logs where to_days(now())-to_days(creation_date)>30", 
     "delete from sanguo_gm_deal_message where synstate='1' and to_days(now())-to_days(creation_date)>10", 
     "    DROP table   movie_tmp2 ; ", 
     "    DROP table   movie_tmp; ", 
     "    DROP table xiyou_fight_rec_player_info_temp    ; ", 
     "    DROP table xiyou_fight_rec_boutlog_info_temp ; ", 
     "    DROP table xiyou_fight_rec_boutlog_temp   ; ", 
     "    DROP table xiyou_fight_rec_pk_temp   ; ", 
     "    DROP table xiyou_movie_comment_temp    ; ", 
     "    DROP table xiyou_fit_video_rec_temp    ; ", 
     "    DROP table xiyou_fit_video_rec_logs_temp  ; ", 
     "CREATE table  movie_tmp2 as   select   fightid   from   xiyou_user_movie  ;", 
     "insert into movie_tmp2 ( SELECT fightid FROM  xiyou_fight_rec_pk where to_days(now())-to_days(fight_date)<2);", 
     "CREATE table  movie_tmp (fightid  int,primary  key(fightid  )) as   select   distinct(fightid) as fightid   from   movie_tmp2 ;", 
     " CREATE TABLE `xiyou_fight_rec_boutlog_temp` (    `id` int(20) NOT NULL DEFAULT '0',    `fightid` int(11) NOT NULL,    `att_id` int(11) NOT NULL DEFAULT '0',    `att_name` varchar(20) NOT NULL DEFAULT '',    `att_obj` int(11) NOT NULL DEFAULT '0',    `att_masterid` int(11) NOT NULL DEFAULT '0',    `att_mastername` varchar(20) NOT NULL DEFAULT '',    `att_indexid` int(11) NOT NULL DEFAULT '0',     `rec_id` int(11) NOT NULL DEFAULT '0',    `rec_name` varchar(20) NOT NULL DEFAULT '',     `rec_obj` int(11) NOT NULL DEFAULT '0',    `rec_masterid` int(11) NOT NULL DEFAULT '0',    `rec_mastername` varchar(20) NOT NULL DEFAULT '',    `rec_indexid` int(11) NOT NULL DEFAULT '0',    `changatt` varchar(200) NOT NULL DEFAULT '',     `act_type` int(11) NOT NULL DEFAULT '0',    `act_att` int(11) NOT NULL DEFAULT '0',     `act_att_name` varchar(20) NOT NULL DEFAULT '',    `type` int(11) NOT NULL DEFAULT '0',    `wood` int(11) NOT NULL DEFAULT '0',    `talent` int(11) NOT NULL DEFAULT '0',    `talent_name` varchar(20) NOT NULL DEFAULT '',    `bout` int(11) NOT NULL DEFAULT '0',    KEY `ff` (`fightid`,`bout`)    ) ENGINE=MyISAM DEFAULT CHARSET=latin1; ", 
     "  CREATE TABLE `xiyou_fight_rec_boutlog_info_temp` (     `fightid` int(11) NOT NULL,     `id` int(11) NOT NULL DEFAULT '0',     `maxhp` int(11) NOT NULL DEFAULT '0',     `maxmp` int(11) NOT NULL DEFAULT '0',     `hp` int(11) NOT NULL DEFAULT '0',     `mp` int(11) NOT NULL DEFAULT '0',     `name` varchar(30) NOT NULL DEFAULT '',     `state` int(11) NOT NULL DEFAULT '0',     `sex` int(11) NOT NULL DEFAULT '0',     `roletype` int(11) NOT NULL DEFAULT '0',     `index_id` int(11) NOT NULL DEFAULT '0',     `skill_1` int(11) NOT NULL DEFAULT '0',     `skill_2` int(11) NOT NULL DEFAULT '0',     `skill_3` int(11) NOT NULL DEFAULT '0',     `skill_4` int(11) NOT NULL DEFAULT '0',      `obj_type` int(11) NOT NULL DEFAULT '0',     `bout` int(11) NOT NULL DEFAULT '0',     `sp` int(11) DEFAULT NULL,     `sp_str` varchar(5) DEFAULT NULL,     `wood` int(11) NOT NULL DEFAULT '0',     `arm_id` int(11) NOT NULL DEFAULT '0',     `modeid` int(11) NOT NULL DEFAULT '0',     `header` int(11) NOT NULL DEFAULT '0',     `hasupdate` int(11) NOT NULL DEFAULT '0',     `lvl` int(11) NOT NULL DEFAULT '0',     KEY `ff` (`fightid`,`bout`)    ) ENGINE=MyISAM DEFAULT CHARSET=latin1; ", 
     " CREATE TABLE `xiyou_fight_rec_pk_temp` (      `fightid` int(11) NOT NULL AUTO_INCREMENT,      `site_type` int(11) NOT NULL DEFAULT '0',      `fight_mode` int(11) NOT NULL DEFAULT '0',     `need_ch_ID` int(11) NOT NULL DEFAULT '0',      `leadplayer1` int(11) NOT NULL DEFAULT '0',      `leadplayer1_name` varchar(30) NOT NULL DEFAULT '',      `leadplayer1_cortege1` int(11) NOT NULL DEFAULT '0',       `leadplayer1_cortege2` int(11) NOT NULL DEFAULT '0',      `leadplayer1_cortege3` int(11) NOT NULL DEFAULT '0',      `leadplayer2` int(11) NOT NULL DEFAULT '0',      `leadplayer2_name` varchar(30) NOT NULL DEFAULT '',      `leadplayer2_cortege1` int(11) NOT NULL DEFAULT '0',      `leadplayer2_cortege2` int(11) NOT NULL DEFAULT '0',       `leadplayer2_cortege3` int(11) NOT NULL DEFAULT '0',      `fight_date` datetime NOT NULL DEFAULT '2011-05-01 00:00:00',      `fight_index_id` int(11) DEFAULT '0',      PRIMARY KEY (`fightid`),      KEY `ff` (`fightid`)    ) ENGINE=MyISAM AUTO_INCREMENT=852095 DEFAULT CHARSET=latin1; ", 
     "  CREATE TABLE `xiyou_fight_rec_player_info_temp` (      `fightid` int(11) NOT NULL,      `id` int(11) NOT NULL DEFAULT '0',      `maxhp` int(11) NOT NULL DEFAULT '0',     `maxmp` int(11) NOT NULL DEFAULT '0',     `hp` int(11) NOT NULL DEFAULT '0',     `mp` int(11) NOT NULL DEFAULT '0',     `name` varchar(30) NOT NULL DEFAULT '',     `state` int(11) NOT NULL DEFAULT '0',     `sex` int(11) NOT NULL DEFAULT '0',     `roletype` int(11) NOT NULL DEFAULT '0',     `index_id` int(11) NOT NULL DEFAULT '0',     `skill_1` int(11) NOT NULL DEFAULT '0',     `skill_2` int(11) NOT NULL DEFAULT '0',     `skill_3` int(11) NOT NULL DEFAULT '0',     `skill_4` int(11) NOT NULL DEFAULT '0',     `obj_type` int(11) NOT NULL DEFAULT '0',     `sp` int(11) DEFAULT NULL,     `sp_str` varchar(5) DEFAULT NULL,     `horse` int(11) DEFAULT NULL,     `wood` int(11) NOT NULL DEFAULT '0',     `arm_id` int(11) NOT NULL DEFAULT '0',     `modeid` int(11) NOT NULL DEFAULT '0',     `header` int(11) NOT NULL DEFAULT '0',     `hasupdate` int(11) NOT NULL DEFAULT '0',     `lvl` int(11) NOT NULL DEFAULT '0',     KEY `ff` (`fightid`,`id`)   ) ENGINE=MyISAM DEFAULT CHARSET=latin1; ", 
     "  CREATE TABLE `xiyou_fit_video_rec_temp` (      `fightid` int(11) NOT NULL DEFAULT '0',       `count` int(11) NOT NULL DEFAULT '0'     ) ENGINE=MyISAM DEFAULT CHARSET=latin1; ", 
     "    CREATE TABLE `xiyou_fit_video_rec_logs_temp` (       `role_id` int(11) NOT NULL DEFAULT '0',        `fightid` int(11) NOT NULL DEFAULT '0',        KEY `a` (`role_id`)      ) ENGINE=MyISAM DEFAULT CHARSET=latin1; ", 
     "     CREATE TABLE `xiyou_movie_comment_temp` (        `role_id` int(11) NOT NULL DEFAULT '0',        `name` varchar(100) NOT NULL DEFAULT '',        `fightid` int(11) NOT NULL DEFAULT '0',        `content` varchar(100) NOT NULL DEFAULT '',        `creation_date` datetime NOT NULL DEFAULT '2007-01-01 00:00:00',       KEY `a` (`role_id`)      ) ENGINE=MyISAM DEFAULT CHARSET=latin1; ", 
     "  insert into  xiyou_fight_rec_player_info_temp ( select  *  from   xiyou_fight_rec_player_info   where    fightid  in( select   fightid   from   movie_tmp )) ; ", 
     "    insert into  xiyou_fight_rec_boutlog_info_temp  (select  *  from   xiyou_fight_rec_boutlog_info   where    fightid  in( select   fightid   from   movie_tmp )) ; ", 
     "    insert into  xiyou_fight_rec_boutlog_temp   (select  *  from   xiyou_fight_rec_boutlog   where    fightid  in( select   fightid   from   movie_tmp )) ; ", 
     "    insert into  xiyou_fight_rec_pk_temp   (select  *  from   xiyou_fight_rec_pk   where    fightid  in( select   fightid   from   movie_tmp )) ; ", 
     "    insert into  xiyou_movie_comment_temp  (select  *  from   xiyou_movie_comment   where    fightid  in( select   fightid   from   movie_tmp )) ; ", 
     "    insert into  xiyou_fit_video_rec_temp   (select  *  from   xiyou_fit_video_rec   where    fightid  in( select   fightid   from   movie_tmp )) ; ", 
     "    insert into  xiyou_fit_video_rec_logs_temp  (select  *  from   xiyou_fit_video_rec_logs   where    fightid  in( select   fightid   from   movie_tmp ))  ; ", 
     "    truncate   xiyou_fight_rec_player_info; ", 
     "    truncate   xiyou_fight_rec_boutlog_info; ", 
     "    truncate   xiyou_fight_rec_boutlog; ", 
     "    truncate  xiyou_fight_rec_pk; ", 
     "    truncate   xiyou_movie_comment; ", 
     "    truncate  xiyou_fit_video_rec; ", 
     "   truncate  xiyou_fit_video_rec_logs; ", 
     "    ALTER  TABLE  xiyou_fight_rec_player_info  MODIFY fightid int(11) NOT NULL; ", 
     "    ALTER  TABLE  xiyou_fight_rec_boutlog_info  MODIFY fightid int(11)  NOT NULL; ", 
     "    ALTER  TABLE  xiyou_fight_rec_boutlog  MODIFY fightid int(11) NOT NULL; ", 
     "    ALTER  TABLE  xiyou_fight_rec_pk  MODIFY fightid int(11)  NOT NULL AUTO_INCREMENT; ", 
     "    ALTER  TABLE  xiyou_movie_comment  MODIFY fightid int(11) NOT NULL DEFAULT '0'; ", 
     "    ALTER  TABLE  xiyou_fit_video_rec  MODIFY fightid int(11) NOT NULL DEFAULT '0'; ", 
     "    ALTER  TABLE  xiyou_fit_video_rec_logs  MODIFY fightid int(11) NOT NULL DEFAULT '0'; ", 
     "   insert into  xiyou_fight_rec_player_info   (select  *  from   xiyou_fight_rec_player_info_temp )   ; ", 
     "    insert into   xiyou_fight_rec_boutlog_info (select  *  from   xiyou_fight_rec_boutlog_info_temp) ; ", 
     "    insert into   xiyou_fight_rec_boutlog\t    (select  *  from   xiyou_fight_rec_boutlog_temp )  ; ", 
     "   insert into   xiyou_fight_rec_pk\t    (select  *  from   xiyou_fight_rec_pk_temp )  ; ", 
     "    insert into   xiyou_movie_comment\t    (select  *  from   xiyou_movie_comment_temp )   ; ", 
     "    insert into   xiyou_fit_video_rec\t   (select  *  from   xiyou_fit_video_rec_temp)    ; ", 
     "    insert into   xiyou_fit_video_rec_logs     (select  *  from   xiyou_fit_video_rec_logs_temp ) ; ", 
     "    DROP table   movie_tmp2 ; ", 
     "    DROP table   movie_tmp; ", 
     "    DROP table xiyou_fight_rec_player_info_temp    ; ", 
     "    DROP table xiyou_fight_rec_boutlog_info_temp ; ", 
     "    DROP table xiyou_fight_rec_boutlog_temp   ; ", 
     "    DROP table xiyou_fight_rec_pk_temp   ; ", 
     "    DROP table xiyou_movie_comment_temp    ; ", 
     "    DROP table xiyou_fit_video_rec_temp    ; ", 
     "    DROP table xiyou_fit_video_rec_logs_temp  ; " };
 
   public static String SELECT_GAME_DAXIAO_MAXID = "select id from  xiyou_daxiao where state=1 order by id desc limit 0,1";
 
   public static String DEL_GAME_DAXIAO_DATA = "delete FROM xiyou_daxiao where id<?";
 
   public static String DEL_GAME_DAXIAO_ITEM = "delete FROM xiyou_daxiao_item where game_id<?";
 
   public static String UPDATE_LAST_ACCESS_AREA = "update xiyou_user set last_access_subarea = ? where user_id = ?";
   private static final String SELECT_USER_LAST_ACCESS_AREA = "select last_access_subarea from xiyou_user where user_id = ?";
   private static final String SELECT_TOP200_ROLE = "select id,name,roletype from xiyou_user_role order by LENGTH(roletype) desc,lvl desc limit 0,600 ";
   public static final String SELECT_ACT1_DB = "SELECT * FROM `xiyou_act1_db` where coding = ? and active = 0";
   public static final String SELECT_ACT1_BY_USER = "select * from xiyou_act1_db where roleid = ? and active_type = ?";
   public static final String UPDATE_ACT1 = "update xiyou_act1_db set roleid = ?,active = 1,active_type = ?,active_date = now() where coding = ?";
   public static final String SELECT_RAND_CODING = "select * from `xiyou_act1_db` where active = 0 order by rand() limit 1";
   public static final String INSERT_ENMITY = "insert into xiyou_user_enmity(role_id,enmity,creation_date)values(?,?,now())";
   public static final String DELETE_ENMITY = "delete from xiyou_user_enmity where role_id = ? and enmity = ?";
   public static final String SELECT_ENMITY_DETAIL = "select a.enmity,b.name,b.lvl,b.pk_flag from `xiyou_user_enmity` as a,xiyou_user_role as b where a.role_id = ? and a.enmity = b.id order by a.creation_date desc";
   public static final String INSERT_BUYJINGSHU_LOGS = "insert into xiyou_temple_buyjingshu_logs(roleid,gid,creation_date)values(?,?,now())";
   public static final String SELECT_BUYJINGSHU_TIMES = "select count(*) from xiyou_temple_buyjingshu_logs where roleid = ? and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())";
   public static final String INSERT_TEMPLE_BUYGOODS_LOGS = "insert into xiyou_temple_buygoods_logs(roleid,gid,creation_date)values(?,?,now())";
   public static final String SELECT_TEMPLE_BUYGOODS_TIMES = "select count(*) from xiyou_temple_buygoods_logs where roleid = ? and gid = ?";
   public static final String SELECT_CHECK_USER_POINT = "SELECT id,user_id,lvl,hp_p,mp_p,ap_p,sp_p,attpoint FROM `xiyou_user_role`  where (hp_p< lvl or mp_p<lvl or ap_p<lvl or sp_p<lvl )";
   public static final String SELECT_CHECK_FJ_POINT = "SELECT id,role_id,lvl,name,hp_p,mp_p,ap_p,sp_p ,attpoint FROM `xiyou_player_cortege` where (hp_p< lvl or mp_p<lvl or ap_p<lvl or sp_p<lvl ) ";
   public static final String[] POINT_TYPE = { "attpoint", "hp_p", "mp_p", "ap_p", "sp_p" };
   public static final String INSERT_ONLINE_LOGS = "insert into xiyou_online_logs(count,sub_id,creation_date)values(?,?,now())";
   public static final String SELECT_TONGJI_PAIHANG = "SELECT id,lvl,name,pk_flag FROM xiyou_user_role where pk_flag > 2 order by pk_flag desc limit ?,?";
   public static final String DELETE_GOODS_RANK_TEMP = "delete from xiyou_goods_rank_temp";
   public static final String INSERT_GOODS_RANK_TEMP1 = "insert into xiyou_goods_rank_temp (select user_id,goodsid,num from xiyou_user_goods where goodsid = ? and user_id <> 1000 order by num desc limit 0,50)";
   public static final String INSERT_GOODS_RANK_TEMP2 = "insert into xiyou_goods_rank_temp (select user_id,goods_id,count from xiyou_inn_user_goods where goods_id = ? order by count desc limit 0,50)";
   public static final String SELECT_GOODS_RANK = "select a.roleid,b.name,sum(a.num) as count from xiyou_goods_rank_temp as a,xiyou_user_role as b where a.goodsid = ? and a.roleid = b.id group by a.roleid order by count desc";
   private static final String CHECK_ARMING_PROFILE_1 = "SELECT A.user_id,C.id FROM xiyou_user_arming_profile as A,xiyou_user_role as B,xiyou_arming as C where A.user_id=B.id and A.";
   private static final String CHECK_ARMING_PROFILE_2 = "=C.id and ( C.n_level>B.lvl) ;";
   private static final String[] arming_profile_types = { "head", "neck", "left_hand", "right_hand", "body", "foot" };
   private static final String UPDATE_ARMING_PROFILE_1 = "update xiyou_user_arming_profile set ";
   private static final String UPDATE_ARMING_PROFILE_2 = "=0 where user_id=? ";
   private static final String CHECK_USER_FJ_BY_LVL = "update `xiyou_player_cortege` as A ,xiyou_user_role as B set A.pos=0 where A.pos>0 and A.role_id=B.id and A.lvl-10>B.lvl";
   private static final String[] CHECK_FJ_POS_COUNT_SQLS = { "SELECT A.role_id,count(A.id) as c  FROM `xiyou_player_cortege`  as A  , xiyou_user_role as B where A.pos>0 and A.state=0 and  A.role_id=B.id and B.lvl<20 group by A.role_id having c>1;", 
     "SELECT A.role_id,count(A.id) as c  FROM `xiyou_player_cortege`  as A  , xiyou_user_role as B where A.pos>0 and A.state=0 and  A.role_id=B.id and B.lvl<40 group by A.role_id having c>2;", 
     "SELECT A.role_id,count(A.id) as c  FROM `xiyou_player_cortege`  as A  , xiyou_user_role as B where A.pos>0 and A.state=0 and  A.role_id=B.id group by A.role_id having c>3;" };
   private static final String CLEAR_POS_FJ_BY_ROLE_ID = "update xiyou_player_cortege set pos=0 where role_id=?";
   private static final String CHECK_DAXIAO_STATE = "select id from xiyou_daxiao where state=0";
   private static final String ADD_DAXIAO_NEW_STATE = "insert into xiyou_daxiao (creation_date)values(now())";
   public static final String SELECT_CHARM_RANK = "SELECT Y.user_id, X.sex, sum(Y.hyd) as hyd FROM xiyou_user_friend Y,xiyou_user_role B,xiyou_user_role as X WHERE Y.hyd>0 and Y.user_id = X.id and B.id=Y.friend_id and B.sex<>X.sex and X.sex=0 group by Y.user_id";
   public static final String UPDATE_CHARM_RANK = "UPDATE xiyou_user_role SET charm = ? WHERE id = ?";
   public static final String UPDATE_CHARM_CLEAR = "UPDATE xiyou_user_role SET charm = 0 WHERE sex = 0";
   public static String SELECT_ARENA_SCHEDULE = "select * from arena_schedule where match_id=?";
   public static String UPDATE_ARENA_SCHEDULE_DAY = "update arena_schedule set begin_time = DATE_ADD(begin_time, INTERVAL ? DAY), end_time = DATE_ADD(end_time, INTERVAL ? DAY), state = 0,times = times+1 where match_id = ?";
   public static String UPDATE_ARENA_SCHEDULE_WEEK = "update arena_schedule set begin_time = DATE_ADD(begin_time, INTERVAL ? WEEK), end_time = DATE_ADD(end_time, INTERVAL ? WEEK), state = 0,times = times+1 where match_id = ?";
   public static String UPDATE_ARENA_SCHEDULE_MONTH = "update arena_schedule set begin_time = DATE_ADD(begin_time, INTERVAL ? MONTH), end_time = DATE_ADD(end_time, INTERVAL ? MONTH), state = 0,times = times+1 where match_id = ?";
   public static String UPDATE_ARENA_SCHEDULE_YEAR = "update arena_schedule set begin_time = DATE_ADD(begin_time, INTERVAL ? YEAR), end_time = DATE_ADD(end_time, INTERVAL ? YEAR), state = 0,times = times+1 where match_id = ?";
 
   public static String SELECT_GAME_DAXIAO_RECORD = "SELECT * FROM game_daxiao_winner WHERE hip != 0 ORDER BY LENGTH(hip)desc,hip desc";
   public static String INSERT_GAME_DAXIAO_WINNER = "insert into game_daxiao_winner(role_id,hip)values(?,?)";
   public static String CLEAR_GAME_DAXIAO_WINNER = "delete from game_daxiao_winner";
   public static String SELECT_GAME_DAXIAO_WAGER_RECORD = "SELECT * FROM game_daxiao_wagerrec WHERE role_id = ?";
   public static String INSERT_GAME_DAXIAO_WAGER_RECORD = "insert into game_daxiao_wagerrec(role_id,rnd,hip)values(?,?,?)";
   public static String CLEAR_GAME_DAXIAO_WAGER_RECORD = "delete from game_daxiao_wagerrec";
 
   public static String SELECT_GAME_ANSWER_QUESTION = "SELECT * FROM sanguo_question WHERE difficulty=?";
   public static String SELECT_GAME_ANSWER_RECORD = "SELECT * FROM game_answer_winner ORDER BY num ASC";
   public static String INSERT_GAME_ANSWER_WINNER = "insert into game_answer_winner(role_id,point,num)values(?,?,?)";
   public static String CLEAR_GAME_ANSWER_WINNER = "delete from game_answer_winner";
 
   public static String SELECT_YXHD_ROLE_LIST = "SELECT roleid FROM `sanguo_yxhd_card` where state=3 and sub_id=?";
   private static final String SELECT_SITE_RAND_POS_BY_SITEID = "select * from xiyou_site_pos as a,xiyou_site_pos_connect as b where a.siteid=? and a.id=b.e_pos_id order by rand() limit 1";
   private static final String SELECT_USER_BY_PHONE_AND_PASS = "select * from user where phone = ? and password = ?";
 
   public static ArrayList<MyGoodsBean> getGoodsRank(int goodsid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select a.roleid,b.name,sum(a.num) as count from xiyou_goods_rank_temp as a,xiyou_user_role as b where a.goodsid = ? and a.roleid = b.id group by a.roleid order by count desc");
       pstmt.setInt(1, goodsid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MyGoodsBean bean = new MyGoodsBean();
         bean.setRoleid(rs.getInt("roleid"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setNum(rs.getInt("count"));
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
 
   public static boolean insertGoodsRankTemp(int goodsid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_goods_rank_temp");
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("insert into xiyou_goods_rank_temp (select user_id,goodsid,num from xiyou_user_goods where goodsid = ? and user_id <> 1000 order by num desc limit 0,50)");
       pstmt.setInt(1, goodsid);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("insert into xiyou_goods_rank_temp (select user_id,goods_id,count from xiyou_inn_user_goods where goods_id = ? order by count desc limit 0,50)");
       pstmt.setInt(1, goodsid);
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
 
   public static ArrayList<UserInfo> getTongJiList(int begin, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT id,lvl,name,pk_flag FROM xiyou_user_role where pk_flag > 2 order by pk_flag desc limit ?,?");
       pstmt.setInt(1, begin * length);
       pstmt.setInt(2, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserInfo sb = new UserInfo();
         sb.setId(rs.getInt("id"));
         sb.setGrade(rs.getInt("lvl"));
         sb.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         sb.setPk_flag(rs.getInt("pk_flag"));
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
 
   public static boolean clearKillNum() {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set killnum = 0 where killnum > 0");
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
 
   public static boolean insertOlineLogs(int count) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("insert into xiyou_online_logs(count,sub_id,creation_date)values(?,?,now())");
       pstmt.setInt(1, count);
       pstmt.setInt(2, SanGuoUtil.SUBAREA_ID);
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
 
   public static void check_user_point()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT id,user_id,lvl,hp_p,mp_p,ap_p,sp_p,attpoint FROM `xiyou_user_role`  where (hp_p< lvl or mp_p<lvl or ap_p<lvl or sp_p<lvl )");
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         int id = rs.getInt("id");
         int lvl = rs.getInt("lvl");
 
         int hp_p = rs.getInt("hp_p");
         int mp_p = rs.getInt("mp_p");
         int ap_p = rs.getInt("ap_p");
         int sp_p = rs.getInt("sp_p");
         int attpoint = rs.getInt("attpoint");
 
         int maxPointType = 0;
         int maxPoint = attpoint;
         if (hp_p - lvl > maxPoint) {
           maxPointType = 1;
           maxPoint = hp_p - lvl;
         }
 
         if (mp_p - lvl > maxPoint) {
           maxPointType = 2;
           maxPoint = mp_p - lvl;
         }
 
         if (ap_p - lvl > maxPoint) {
           maxPointType = 3;
           maxPoint = ap_p - lvl;
         }
 
         if (sp_p - lvl > maxPoint) {
           maxPointType = 4;
           maxPoint = sp_p - lvl;
         }
 
         if (hp_p < lvl) {
           if (lvl - hp_p <= maxPoint) {
             int val = lvl - hp_p;
 
             update_set_user_point(id, 1, maxPointType, val);
           }
 
         }
         else if (mp_p < lvl) {
           if (lvl - mp_p <= maxPoint) {
             int val = lvl - mp_p;
 
             update_set_user_point(id, 2, maxPointType, val);
           }
 
         }
         else if (ap_p < lvl) {
           if (lvl - ap_p <= maxPoint) {
             int val = lvl - ap_p;
 
             update_set_user_point(id, 3, maxPointType, val);
           }
 
         }
         else if ((sp_p < lvl) && 
           (lvl - sp_p <= maxPoint)) {
           int val = lvl - sp_p;
 
           update_set_user_point(id, 4, maxPointType, val);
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
 
   public static void check_fj_point()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT id,role_id,lvl,name,hp_p,mp_p,ap_p,sp_p ,attpoint FROM `xiyou_player_cortege` where (hp_p< lvl or mp_p<lvl or ap_p<lvl or sp_p<lvl ) ");
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         int id = rs.getInt("id");
         int lvl = rs.getInt("lvl");
 
         int hp_p = rs.getInt("hp_p");
         int mp_p = rs.getInt("mp_p");
         int ap_p = rs.getInt("ap_p");
         int sp_p = rs.getInt("sp_p");
         int attpoint = rs.getInt("attpoint");
 
         int maxPointType = 0;
         int maxPoint = attpoint;
         if (hp_p - lvl > maxPoint) {
           maxPointType = 1;
           maxPoint = hp_p - lvl;
         }
 
         if (mp_p - lvl > maxPoint) {
           maxPointType = 2;
           maxPoint = mp_p - lvl;
         }
 
         if (ap_p - lvl > maxPoint) {
           maxPointType = 3;
           maxPoint = ap_p - lvl;
         }
 
         if (sp_p - lvl > maxPoint) {
           maxPointType = 4;
           maxPoint = sp_p - lvl;
         }
 
         if (hp_p < lvl) {
           if (lvl - hp_p <= maxPoint) {
             int val = lvl - hp_p;
 
             update_set_fj_point(id, 1, maxPointType, val);
           }
 
         }
         else if (mp_p < lvl) {
           if (lvl - mp_p <= maxPoint) {
             int val = lvl - mp_p;
 
             update_set_fj_point(id, 2, maxPointType, val);
           }
 
         }
         else if (ap_p < lvl) {
           if (lvl - ap_p <= maxPoint) {
             int val = lvl - ap_p;
 
             update_set_fj_point(id, 3, maxPointType, val);
           }
 
         }
         else if ((sp_p < lvl) && 
           (lvl - sp_p <= maxPoint)) {
           int val = lvl - sp_p;
 
           update_set_fj_point(id, 4, maxPointType, val);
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
 
   public static void update_set_user_point(int id, int type1, int type2, int val)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       String sql = "update `xiyou_user_role` set " + POINT_TYPE[type1] + "=" + POINT_TYPE[type1] + "+?, " + POINT_TYPE[type2] + "=" + POINT_TYPE[type2] + "-?  where id=?";
 
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, val);
       pstmt.setInt(2, val);
       pstmt.setInt(3, id);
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
 
   public static void update_set_fj_point(int id, int type1, int type2, int val)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       String sql = "update `xiyou_player_cortege` set " + POINT_TYPE[type1] + "=" + POINT_TYPE[type1] + "+?, " + POINT_TYPE[type2] + "=" + POINT_TYPE[type2] + "-?  where id=?";
 
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, val);
       pstmt.setInt(2, val);
       pstmt.setInt(3, id);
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
 
   public static int getPlayerTempleBuyGoodsTimes(int roleid, int gid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(*) from xiyou_temple_buygoods_logs where roleid = ? and gid = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, gid);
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
 
   public static int getPlayerBuyJingShuTimes(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(*) from xiyou_temple_buyjingshu_logs where roleid = ? and YEAR(creation_date) = YEAR(now()) and dayofyear(creation_date)=dayofyear(now())");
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
 
   public static boolean insertTeampleBuyGoodsLogs(int roleid, int gid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_temple_buygoods_logs(roleid,gid,creation_date)values(?,?,now())");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, gid);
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
 
   public static boolean insertBuyJingShuLogs(int roleid, int gid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_temple_buyjingshu_logs(roleid,gid,creation_date)values(?,?,now())");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, gid);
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
 
   public static ArrayList<UserInfo> getMyAllEnmity(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select a.enmity,b.name,b.lvl,b.pk_flag from `xiyou_user_enmity` as a,xiyou_user_role as b where a.role_id = ? and a.enmity = b.id order by a.creation_date desc");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserInfo sb = new UserInfo();
         sb.setId(rs.getInt("enmity"));
         sb.setGrade(rs.getInt("lvl"));
         sb.setPk_flag(rs.getInt("pk_flag"));
         sb.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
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
 
   public static boolean deletePlayerEnmity(int roleid, int enmity)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_user_enmity where role_id = ? and enmity = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, enmity);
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
 
   public static boolean insertPlayerEnmity(int roleid, int enmity) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_user_enmity(role_id,enmity,creation_date)values(?,?,now())");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, enmity);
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
 
   public static int getUserDuelFailCount(int roleid, int duelid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_DUEL_PLAYER_LOGS);
       pstmt.setInt(1, duelid);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, roleid);
       rs = pstmt.executeQuery();
       while (rs.next())
         if (rs.getInt("winer") != roleid)
           count++;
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
     return count;
   }
 
   public static boolean updateAct(int roleid, int active_type, String coding) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_act1_db set roleid = ?,active = 1,active_type = ?,active_date = now() where coding = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, active_type);
       pstmt.setString(3, coding);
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
 
   public static String getUserCoding(int roleid, int active_type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String coding = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_act1_db where roleid = ? and active_type = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, active_type);
       rs = pstmt.executeQuery();
       if (rs.next())
         coding = rs.getString("coding");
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
     return coding;
   }
 
   public static String getRandCoding() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String coding = "";
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_act1_db` where active = 0 order by rand() limit 1");
       rs = pstmt.executeQuery();
       if (rs.next())
         coding = rs.getString("coding");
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
     return coding;
   }
 
   public static boolean allowUserGet(int roleid, int active_type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_act1_db where roleid = ? and active_type = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, active_type);
       rs = pstmt.executeQuery();
       if (rs.next())
         return false;
     }
     catch (Exception e) {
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
 
   public static boolean isValidCoding(String coding) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM `xiyou_act1_db` where coding = ? and active = 0");
       pstmt.setString(1, coding);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e) {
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
 
   public static ArrayList<Role> getRoleLvlTOP200ForKangRank()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select id,name,roletype from xiyou_user_role order by LENGTH(roletype) desc,lvl desc limit 0,600 ");
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         Role bean = new Role();
         Role rt = RoleLogic.getRoleType(rs.getInt("roletype"));
 
         bean.setKwldj(rt.getKwldj());
         bean.setKxhp(rt.getKxhp());
         bean.setKwk(rt.getKwk());
 
         bean.setKrl(rt.getKrl());
         bean.setKfjn(rt.getKfjn());
         bean.setKfs(rt.getKfs());
         bean.setKyh(rt.getKyh());
         bean.setKll(rt.getKll());
         bean.setKd(rt.getKd());
         bean.setKss(rt.getKss());
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setRoletype(rs.getInt("roletype"));
 
         ArmingIncAttValueTemp incAtttemp = RoleLogic.getRoleOtherFightAtt(rs.getInt("id"));
 
         bean.setKwldj(SanGuoLogic.addf(bean.getKwldj(), incAtttemp.getK_wl()));
         bean.setKxhp(SanGuoLogic.addf(bean.getKxhp(), incAtttemp.getK_xi()));
         bean.setKwk(SanGuoLogic.addf(bean.getKwk(), incAtttemp.getK_wei()));
         bean.setKrl(SanGuoLogic.addf(bean.getKrl(), incAtttemp.getK_luan()));
         bean.setKfjn(SanGuoLogic.addf(bean.getKfjn(), incAtttemp.getK_feng()));
         bean.setKfs(SanGuoLogic.addf(bean.getKfs(), incAtttemp.getK_fa()));
         bean.setKyh(SanGuoLogic.addf(bean.getKyh(), incAtttemp.getK_yao()));
         bean.setKll(SanGuoLogic.addf(bean.getKll(), incAtttemp.getK_ll()));
         bean.setKd(SanGuoLogic.addf(bean.getKd(), incAtttemp.getK_du()));
         bean.setKss(SanGuoLogic.addf(bean.getKss(), incAtttemp.getK_ss()));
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
 
   public static int getUserLastAccessArea(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select last_access_subarea from xiyou_user where user_id = ?");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         id = rs.getInt(1);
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
     return id;
   }
 
   public static boolean updateLastAccessArea(int userid, int subarea) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_LAST_ACCESS_AREA);
       pstmt.setInt(1, subarea);
       pstmt.setInt(2, userid);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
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
 
   public static SubAreaBean getSubAreaById(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SubAreaBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_subarea` where id = ?");
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SubAreaBean();
         bean.setId(rs.getInt("id"));
         bean.setIp(rs.getString("ip"));
         bean.setKey(rs.getString("key"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setPayflag(rs.getString("payflag"));
         bean.setDomain(rs.getString("domain"));
         bean.setSubareaurl(rs.getString("subareaurl"));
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
 
   public static SubAreaBean getSubAreaByPayflag(String payflag) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SubAreaBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_subarea` where payflag = ?");
       pstmt.setString(1, payflag);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SubAreaBean();
         bean.setId(rs.getInt("id"));
         bean.setIp(rs.getString("ip"));
         bean.setKey(rs.getString("key"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setPayflag(rs.getString("payflag"));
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
 
   public static boolean insertWapPushPay(String miscmid, String phone) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_wappushpay_log(misc_mid,phone,creation_date)values(?,?,now())");
       pstmt.setString(1, miscmid);
       pstmt.setString(2, phone);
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
 
   public static boolean insertSystemMessage(String message) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_system_message(message,creation_date)values(?,now())");
       pstmt.setString(1, Tools.getString_gbk_to_iso(message));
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
 
   public static int getUserSmsCount(String phone) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(id) from xiyou_pay where payphone = ? and YEAR(creation_date) = YEAR(now()) and month(creation_date) = month(now()) and paytype = 3");
       pstmt.setString(1, phone);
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
 
   public static int getUserSmsCountTodays(String phone) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(id) from xiyou_pay where payphone = ? and to_days(creation_date) = to_days(now()) and paytype = 3");
       pstmt.setString(1, phone);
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
 
   public static int getUserPushCountByPhone(String phone) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(*) from xiyou_wappushpay_log where phone = ? and YEAR(creation_date) = YEAR(now()) and month(creation_date) = month(now())");
       pstmt.setString(1, phone);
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
 
   public static int getUserPushCount(String miscmid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(*) from xiyou_wappushpay_log where misc_mid = ? and YEAR(creation_date) = YEAR(now()) and month(creation_date) = month(now())");
       pstmt.setString(1, miscmid);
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
 
   public static AllyBean getAllyBean(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     AllyBean bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("SELECT * FROM `xiyou_ally` WHERE id = ?");
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new AllyBean();
         bean.setId(id);
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setUrl(rs.getString("url"));
         bean.setLogin_type(rs.getInt("login_type"));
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
 
   public static boolean deleteUser(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from user where id = ?");
       pstmt.setInt(1, id);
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
 
   public static boolean bindUserPhone(int userid, String phone) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update user set phone = ?,active = 1 where id = ?");
       pstmt.setString(1, phone);
       pstmt.setInt(2, userid);
       pstmt.executeUpdate();
       System.out.println("mima--------------bindUserPhone:" + userid + "|" + phone);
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
 
   public static int getTempRegisterIndex() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT temp_register_index FROM `xiyou_manager_task`");
       rs = pstmt.executeQuery();
       if (rs.next()) {
         id = rs.getInt(1);
         pstmt = con.prepareStatement("UPDATE xiyou_manager_task set temp_register_index = temp_register_index + 1");
         pstmt.executeUpdate();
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
     return id;
   }
 
   public static int getWapPushIndexFrom186() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT wappushpayindex FROM `xiyou_manager_task`");
       rs = pstmt.executeQuery();
       if (rs.next()) {
         id = rs.getInt(1);
         pstmt = con.prepareStatement("UPDATE xiyou_manager_task set wappushpayindex = wappushpayindex + 1");
         pstmt.executeUpdate();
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
     return id;
   }
 
   public static boolean insertUser(String phone, String password, String ip, int cid, int active) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       if (SanGuoUtil.IS_DEBUG) System.out.println("phone" + phone);
       if (SanGuoUtil.IS_DEBUG) System.out.println("password" + password);
       if (SanGuoUtil.IS_DEBUG) System.out.println("ip" + ip);
       if (SanGuoUtil.IS_DEBUG) System.out.println("cid" + cid);
       if (SanGuoUtil.IS_DEBUG) System.out.println("active" + active);
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user(phone,password,ip,cid,active,merchant_user,creation_date)values(?,?,?,?,?,?,now())");
       if (SanGuoUtil.IS_DEBUG) System.out.println("INSERT_USERinsert into user(phone,password,ip,cid,active,merchant_user,creation_date)values(?,?,?,?,?,?,now())");
       pstmt.setString(1, phone);
       pstmt.setString(2, password);
       pstmt.setString(3, ip);
       pstmt.setInt(4, cid);
       pstmt.setInt(5, active);
       pstmt.setInt(6, 1);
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
 
   public static boolean insertUser_For_Else(String phone, String password, String ip, int cid, int active)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user(phone,password,ip,cid,active,creation_date)values(?,?,?,?,?,now())");
       pstmt.setString(1, phone);
       pstmt.setString(2, password);
       pstmt.setString(3, ip);
       pstmt.setInt(4, cid);
       pstmt.setInt(5, active);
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
 
   public static boolean insertUser_For_Java(String phone, String password, String ip, int cid, int active, int mem, String intro) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user(phone,password,ip,cid,active,mem,creation_date,intro)values(?,?,?,?,?,?,now(),?)");
       pstmt.setString(1, phone);
       pstmt.setString(2, password);
       pstmt.setString(3, ip);
       pstmt.setInt(4, cid);
       pstmt.setInt(5, active);
       pstmt.setInt(6, mem);
       if (intro == null)
         pstmt.setString(7, "");
       else {
         pstmt.setString(7, intro);
       }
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
 
   public static boolean insertUserFromMainServer(String phone, String password, String ip, int cid, int active) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user(phone,password,ip,cid,active,merchant_user,creation_date)values(?,?,?,?,?,?,now())");
       pstmt.setString(1, phone);
       pstmt.setString(2, password);
       pstmt.setString(3, ip);
       pstmt.setInt(4, cid);
       pstmt.setInt(5, active);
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
 
   public static boolean isUserPlunderFail(int plunderid, int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLUNDER_FIGHT_FAIL);
       pstmt.setInt(1, plunderid);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         if ((rs.getInt("player1") == roleid) && (rs.getInt("winer") != roleid));
         while ((rs.getInt("player2") == roleid) && (rs.getInt("winer") != roleid)) {
           return true;
         }
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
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
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException7) {
       }
       try {
         pstmt.close();
       } catch (Exception localException8) {
       }
       try {
         con.close();
       } catch (Exception localException9) {
       }
     }
     return false;
   }
 
   public static int getPlunderWinTimes(int plunderid, int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLUNDER_FIGHT_WIN_TIMES);
       pstmt.setInt(1, plunderid);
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
 
   public static int getUserLastSysMessId(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select lastsysmessid from xiyou_user_role where id = ?");
       pstmt.setInt(1, roleid);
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
 
   public static int getSystemMessageLastId() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select id from xiyou_system_message order by id desc limit 1");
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
 
   public static ArrayList<OffMessage> getSystemMessage(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_system_message where id > ? and (dayofmonth(now()) - dayofmonth(creation_date)) < 4");
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         OffMessage om = new OffMessage();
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
 
   public static ArrayList<OffMessage> getMyMessage(int roleid, int fuserid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_user_message where (to_rid = ? and from_rid = ?) or (to_rid = ? and from_rid = ?) order by creation_date asc");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, fuserid);
       pstmt.setInt(3, fuserid);
       pstmt.setInt(4, roleid);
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
 
   public static ArrayList<OffMessage> getMyOffMessage(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select from_rid,from_username,to_rid,to_username,message,offmessage,creation_date from xiyou_user_message where to_rid = ? and offmessage = 1 order by creation_date desc");
       pstmt.setInt(1, roleid);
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
 
   public static boolean updateUserLastSysMessageId(int uid, int mid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_role set lastsysmessid = ? where id = ?");
       pstmt.setInt(1, mid);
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
 
   public static boolean deleteKeFuOffMessage(int from_rid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_user_message where from_rid = ? and to_rid = ?");
       pstmt.setInt(1, from_rid);
       pstmt.setInt(2, 1001);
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
 
   public static boolean updateMessageOffState(int to_rid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_message set offmessage = 0 where to_rid = ? and offmessage = 1");
       pstmt.setInt(1, to_rid);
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
 
   public static boolean deleteOffMessage(int to_rid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_user_message where to_rid = ?");
       pstmt.setInt(1, to_rid);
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
 
   public static boolean insertMessage(int from_rid, String from_username, int to_rid, String to_username, String message, int offmessage) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_user_message(from_rid,from_username,to_rid,to_username,message,offmessage,creation_date)values(?,?,?,?,?,?,now())");
       pstmt.setInt(1, from_rid);
       pstmt.setString(2, Tools.getString_gbk_to_iso(from_username));
       pstmt.setInt(3, to_rid);
       pstmt.setString(4, Tools.getString_gbk_to_iso(to_username));
       pstmt.setString(5, Tools.getString_gbk_to_iso(message));
       pstmt.setInt(6, offmessage);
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
 
   public static int getUidByPhone(String phone) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from user where phone = ?");
       pstmt.setString(1, phone);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getInt("id");
     }
     catch (Exception e) {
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
 
   public static int getUidByPhoneAndPass(String phone, String pass)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from user where phone = ? and password = ?");
       pstmt.setString(1, phone);
       pstmt.setString(2, pass);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getInt("id");
     }
     catch (Exception e) {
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
 
   public static int getUidByPhoneFromMainServer(String phone)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from user where phone = ?");
       pstmt.setString(1, phone);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getInt("id");
     }
     catch (Exception e) {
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
 
   public static boolean createAccount(String phone, String pass)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into user(phone,password)values(?,?)");
       pstmt.setString(1, phone);
       pstmt.setString(2, pass);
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
 
   public static UserInfo getUserInfoFromFJ(String sid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserInfo ub = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.FU_JIA_DB_NAME);
       pstmt = con.prepareStatement("SELECT b.* FROM  forum_session as a,forum_user as b where sid = ? and a.userid = b.id");
       pstmt.setString(1, sid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         ub = new UserInfo();
         ub.setId(rs.getInt("id"));
         ub.setPhone(rs.getString("phone"));
         ub.setPass(rs.getString("password"));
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
 
   public static ArrayList<NPCFailEvent> getPKNPCWinEvent(int site_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_WIN_SITE_EVENT);
       pstmt.setInt(1, site_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         NPCFailEvent bean = new NPCFailEvent();
         bean.setEvent_type(rs.getInt("event_type"));
         bean.setEvent_id(rs.getInt("event_id"));
         bean.setNum(rs.getInt("num"));
         bean.setB_ran(rs.getInt("b_ran"));
         bean.setE_ran(rs.getInt("e_ran"));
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
 
   public static int getUserIdByName(String name) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select id from xiyou_user_role where name = ?");
       pstmt.setString(1, Tools.getString_gbk_to_iso(name));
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
 
   public static SiteArea getSiteArea(int areaid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SiteArea bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_AREA);
       pstmt.setInt(1, areaid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SiteArea();
         bean.setCorps(rs.getInt("corps"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setPic(Tools.getString_ISO_8859_1_to_gbk(rs.getString("pic")));
 
         bean.setMain_site_id(rs.getInt("main_site_id"));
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
 
   public static boolean insertTradeLogs(int user_id, int opuserid, int tradetype, int moneytype, int money) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_TRADE_LOGS);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, opuserid);
       pstmt.setInt(3, tradetype);
       pstmt.setInt(4, moneytype);
       pstmt.setInt(5, money);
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
 
   public static ArrayList<ArmingBean> getTreasureArming(int begin, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_TREASURE_ARMING);
       pstmt.setInt(1, begin * length);
       pstmt.setInt(2, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         ArmingBean bean = new ArmingBean();
         bean.setArmingid(rs.getInt("id"));
         bean.setTypeid(rs.getInt("typeid"));
         bean.setState(rs.getInt("state"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setPic(rs.getString("pic"));
         bean.setWeight(rs.getInt("weight"));
         bean.setMoney(rs.getInt("money"));
         bean.setGrade(rs.getInt("grade"));
         bean.setMoneytype(rs.getInt("moneytype"));
         bean.setAtt_increment(rs.getInt("att_increment"));
         bean.setLuck_increment(rs.getInt("luck_increment"));
         bean.setAgi_increment(rs.getInt("agi_increment"));
         bean.setRebackmoney(rs.getInt("rebackmoney"));
         bean.setHead_rec_increment(rs.getInt("head_rec_increment"));
         bean.setBody_rec_increment(rs.getInt("body_rec_increment"));
         bean.setFoot_rec_increment(rs.getInt("foot_rec_increment"));
         bean.setBasicarming(rs.getInt("basicarming"));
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
 
   public static boolean increatePlayerFightJf_1(int arenaid, int player, int inc_jf)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_PLAYER_FIGHT_JF_1);
       pstmt.setInt(1, inc_jf);
       pstmt.setInt(2, arenaid);
       pstmt.setInt(3, player);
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
 
   public static boolean increateChiBiPlayerFightJf(int fightid, int player, int inc_jf) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CHIBI_PLAYER_FIGHT_JF);
       pstmt.setInt(1, inc_jf);
       pstmt.setInt(2, fightid);
       pstmt.setInt(3, player);
       int a = pstmt.executeUpdate();
       if (a == 0)
         return false;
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
     return true;
   }
 
   public static boolean increatePlayerFightJf(int arenaid, int player, int inc_jf) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_PLAYER_FIGHT_JF);
       pstmt.setInt(1, inc_jf);
       pstmt.setInt(2, arenaid);
       pstmt.setInt(3, player);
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
 
   public static boolean updateAreaPlayerTimes(int arenaid, int player) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_ARENA_FIGHT_TIMES);
       pstmt.setInt(1, arenaid);
       pstmt.setInt(2, player);
       int a = pstmt.executeUpdate();
       if (a == 0)
         return false;
     }
     catch (Exception e) {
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
 
   public static boolean insertChiBiFightPlayer(int fightid, int player, String playername, int jf, int side) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_CHIBI_FIGHT_PLAYER);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, player);
       pstmt.setInt(3, jf);
       pstmt.setString(4, Tools.getString_gbk_to_iso(playername));
       pstmt.setInt(5, side);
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
 
   public static boolean insertArenaFightPlayer(int arenaid, int player, String playername, int num) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_ARENA_FIGHT_PLAYER);
       pstmt.setInt(1, arenaid);
       pstmt.setInt(2, player);
       pstmt.setString(3, Tools.getString_gbk_to_iso(playername));
       pstmt.setInt(4, num);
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
 
   public static ArrayList<FightResult> getDuelFightLogs(int duelid, int begin, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_DUEL_LOGS);
       pstmt.setInt(1, duelid);
       pstmt.setInt(2, begin * length);
       pstmt.setInt(3, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightResult bean = new FightResult();
         bean.setP1(rs.getInt("player1"));
         bean.setP2(rs.getInt("player2"));
         bean.setName1(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name1")));
         bean.setName2(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name2")));
         bean.setWiner(rs.getInt("winer"));
         bean.setWinexp(rs.getInt("winexp"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setCreation_date(rs.getString("creation_date"));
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
 
   public static ArrayList<FightResult> getArenaFightMonthDetail(int player, int begin, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ARENA_MONTH_FIGHT_DETAIL);
       pstmt.setInt(1, player);
       pstmt.setInt(2, player);
       pstmt.setInt(3, begin * length);
       pstmt.setInt(4, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightResult bean = new FightResult();
         bean.setP1(rs.getInt("player1"));
         bean.setP2(rs.getInt("player2"));
         bean.setName1(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name1")));
         bean.setName2(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name2")));
         bean.setWiner(rs.getInt("winer"));
         bean.setWinnum(rs.getInt("jf"));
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
 
   public static ArrayList<FightResult> getChiBiPlayerFightLogsDetail(int fightid, int player, int begin, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CHIBI_PLYAER_FIGHT_LOGS);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, player);
       pstmt.setInt(3, player);
       pstmt.setInt(4, begin * length);
       pstmt.setInt(5, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightResult bean = new FightResult();
         bean.setP1(rs.getInt("player1"));
         bean.setP2(rs.getInt("player2"));
         bean.setName1(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name1")));
         bean.setName2(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name2")));
         bean.setWiner(rs.getInt("winer"));
         bean.setWinnum(rs.getInt("jf"));
         bean.setFail_jf(rs.getInt("fail_jf"));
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
 
   public static ArrayList<FightResult> getArenaFightDetail(int arenaid, int player, int begin, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ARENA_FIGHT_DETAIL);
       pstmt.setInt(1, arenaid);
       pstmt.setInt(2, player);
       pstmt.setInt(3, player);
       pstmt.setInt(4, begin * length);
       pstmt.setInt(5, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightResult bean = new FightResult();
         bean.setP1(rs.getInt("player1"));
         bean.setP2(rs.getInt("player2"));
         bean.setName1(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name1")));
         bean.setName2(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name2")));
         bean.setWiner(rs.getInt("winer"));
         bean.setWinnum(rs.getInt("jf"));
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
 
   public static MapPosBean getPosBeanByEid(String pos) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MapPosBean posbean = new MapPosBean();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select xiyou_site_pos.x,xiyou_site_pos.y, xiyou_site_pos.siteid,xiyou_site.level from xiyou_site_pos,xiyou_site_pos_connect,xiyou_site where xiyou_site_pos.id=xiyou_site_pos_connect.e_pos_id and xiyou_site.id= xiyou_site_pos.siteid and xiyou_site_pos_connect.b_pos_id=" + pos);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         posbean.setX(rs.getInt(1));
         posbean.setY(rs.getInt(2));
         posbean.setMapid(rs.getInt(3));
         posbean.setB_lvl(rs.getInt(4));
       }
     } catch (Exception e) {
       e.printStackTrace();
       MapPosBean localMapPosBean1 = posbean; return localMapPosBean1;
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
     return posbean;
   }
 
   public static ArrayList<MapPosBean> getPosBeanBySiteid(int siteid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_site_pos as a,xiyou_site_pos_connect as b where a.id=b.b_pos_id and b.b_site=?");
       pstmt.setInt(1, siteid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MapPosBean posbean = new MapPosBean();
         posbean.setX(rs.getInt("x"));
         posbean.setY(rs.getInt("y"));
         posbean.setMapid(rs.getInt("e_site"));
         posbean.setE_lvl(rs.getInt("e_lvl"));
         posbean.setB_pos_id(rs.getInt("b_pos_id"));
         list.add(posbean);
       }
     } catch (Exception e) {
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
     return list;
   }
 
   public static ArrayList<String[]> getRandArenaPlayer(int arenaid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_RAND_PLAYER);
       pstmt.setInt(1, arenaid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         String[] a = new String[2];
         a[0] = rs.getString("playerid");
         a[1] = Tools.getString_ISO_8859_1_to_gbk(rs.getString("playername"));
         list.add(a);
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
 
   public static ArrayList<ArenaTime> getArenaTimeList(int begin, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ARENA_LIST);
       pstmt.setInt(1, begin * length);
       pstmt.setInt(2, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         ArenaTime time = new ArenaTime();
         time.setId(rs.getInt("id"));
         time.setBegin(rs.getTimestamp("starttime"));
         list.add(time);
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
 
   public static FightResult getAreanWinCount(int arenaid, int playerid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     FightResult bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ARENA_PLAYER_WINCOUNT);
       pstmt.setInt(1, arenaid);
       pstmt.setInt(2, playerid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new FightResult();
         bean.setP1(rs.getInt("playerid"));
         bean.setName1(Tools.getString_ISO_8859_1_to_gbk(rs.getString("playername")));
         bean.setWinnum(rs.getInt("jf"));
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
 
   public static ArrayList<FightResult> getArenaPlayerMonthWin(int year, int month) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MONTH_JF);
       pstmt.setInt(1, year);
       pstmt.setInt(2, month);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightResult bean = new FightResult();
         bean.setP1(rs.getInt("playerid"));
         bean.setName1(Tools.getString_ISO_8859_1_to_gbk(rs.getString("playername")));
         bean.setWinnum(rs.getInt("jfcount"));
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
 
   public static int getChiBiSieWinTimes(int fightid, int winer_side) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CHIBI_WIN_TIMES);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, winer_side);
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
 
   public static ArrayList<FightResult> getChiBiResultBySide(int fightid, int side) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_FIGHT_RESULT_BY_SIDE);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, side);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightResult bean = new FightResult();
         bean.setP1(rs.getInt("playerid"));
         bean.setName1(Tools.getString_ISO_8859_1_to_gbk(rs.getString("playername")));
         bean.setWinnum(rs.getInt("jf"));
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
 
   public static ArrayList<FightResult> getChiBiResult(int fightid, int begin, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_FIGHT_RESULT);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, begin * length);
       pstmt.setInt(3, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightResult bean = new FightResult();
         bean.setP1(rs.getInt("playerid"));
         bean.setName1(Tools.getString_ISO_8859_1_to_gbk(rs.getString("playername")));
         bean.setWinnum(rs.getInt("jf"));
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
 
   public static ArrayList<FightResult> getChiBiPlayerJf(int fightid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CHIBI_FIGHT_PLYAER_JF);
       pstmt.setInt(1, fightid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightResult bean = new FightResult();
         bean.setP1(rs.getInt("playerid"));
         bean.setName1(Tools.getString_ISO_8859_1_to_gbk(rs.getString("playername")));
         bean.setWinnum(rs.getInt("jf"));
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
 
   public static ArrayList<FightResult> getAreanWin(int arenaid, int begin, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ARENA_WINCOUNT);
       pstmt.setInt(1, arenaid);
       pstmt.setInt(2, begin * length);
       pstmt.setInt(3, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightResult bean = new FightResult();
         bean.setP1(rs.getInt("playerid"));
         bean.setName1(Tools.getString_ISO_8859_1_to_gbk(rs.getString("playername")));
         bean.setWinnum(rs.getInt("jf"));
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
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static boolean updateRolePostion(int role_id, int x, int y) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_ROLE_CUR_XY);
       pstmt.setInt(1, x);
       pstmt.setInt(2, y);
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
 
   public static FightResult getArenaOrder(int arenaid, int playerid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     FightResult result = new FightResult();
     int order = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ARENA_WINCOUNT1);
       pstmt.setInt(1, arenaid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         order++;
         if (rs.getInt("playerid") == playerid) {
           result.setOrder(order);
           result.setWinnum(rs.getInt("jf"));
           result.setNum(rs.getInt("num"));
           break;
         }
       }
       if (result.getOrder() == 0) {
         result.setOrder(order);
         result.setWinnum(0);
         result.setNum(-1);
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
     return result;
   }
 
   public static int getArenaFightFailCount(int roleid, int arenaid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ARENA_FIGHT);
       pstmt.setInt(1, arenaid);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, roleid);
       rs = pstmt.executeQuery();
       while (rs.next())
         if (rs.getInt("winer") != roleid)
           count++;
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
     return count;
   }
 
   public static int getArenaFightWinCount(int roleid, int arenaid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ARENA_FIGHT);
       pstmt.setInt(1, arenaid);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, roleid);
       rs = pstmt.executeQuery();
       while (rs.next())
         if (rs.getInt("winer") == roleid)
           count++;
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
     return count;
   }
 
   public static int getChiBiPlayerFightCount(int fightid, int playerid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CHIBI_FIGHT_COUNT);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, playerid);
       pstmt.setInt(3, playerid);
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
 
   public static ArrayList<HD_send_cortege> getChiBiPlayerFightCount3(int fightid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HD_send_cortege hd = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CHIBI_FIGHT_COUNT3);
       pstmt.setInt(1, fightid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         hd = new HD_send_cortege();
         hd.setCount(rs.getInt("count"));
         hd.setRoleid(rs.getInt("player"));
         list.add(hd);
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
 
   public static ArrayList<HD_send_cortege> getChiBiPlayerFightCount3_2(int fightid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HD_send_cortege hd = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CHIBI_FIGHT_COUNT3_2);
       pstmt.setInt(1, fightid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         hd = new HD_send_cortege();
         hd.setCount(rs.getInt("count"));
         hd.setRoleid(rs.getInt("player"));
         list.add(hd);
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
 
   public static int getArenaPlayerFightCount(int arenaid, int playerid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ARENA_FIGHT_COUNT);
       pstmt.setInt(1, arenaid);
       pstmt.setInt(2, playerid);
       pstmt.setInt(3, playerid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt(1);
     }
     catch (Exception e) {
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
     return count;
   }
 
   public static ArrayList<HD_send_cortege> getArenaPlayerFightCount3(int arenaid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HD_send_cortege hd = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ARENA_FIGHT_COUNT3);
       pstmt.setInt(1, arenaid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         hd = new HD_send_cortege();
         hd.setCount(rs.getInt("count"));
         hd.setRoleid(rs.getInt("player"));
         list.add(hd);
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
 
   public static ArrayList<HD_send_cortege> getArenaPlayerFightCount3_2(int arenaid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HD_send_cortege hd = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ARENA_FIGHT_COUNT3_2);
       pstmt.setInt(1, arenaid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         hd = new HD_send_cortege();
         hd.setCount(rs.getInt("count"));
         hd.setRoleid(rs.getInt("player"));
         list.add(hd);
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
 
   public static ArenaTime getChiBiTime() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArenaTime time = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CHIBI_FIGHT_TIME);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         time = new ArenaTime();
         time.setId(rs.getInt("id"));
         time.setBegin(rs.getTimestamp("starttime"));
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
     return time;
   }
 
   public static ArenaTime getArenaTime() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArenaTime time = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ARENA);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         time = new ArenaTime();
         time.setId(rs.getInt("id"));
         time.setBegin(rs.getTimestamp("starttime"));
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
     return time;
   }
 
   public static DuelBean getDuelTime() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     DuelBean time = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_DUEL);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         time = new DuelBean();
         time.setId(rs.getInt("id"));
         time.setBegin(rs.getTimestamp("starttime"));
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
     return time;
   }
 
   public static int[] getPlayerDuelWinInfo(int duelid, int winer) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int[] info = new int[2];
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_DUEL_PLAYER_WINCOUNT);
       pstmt.setInt(1, duelid);
       pstmt.setInt(2, winer);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         info[0] = rs.getInt("wincount");
         info[1] = rs.getInt("winexp");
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
     return info;
   }
 
   public static boolean isPlayerArenaFight(int arenaid, int p1, int p2) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_AREAND_FIGHT_LOGS);
       pstmt.setInt(1, arenaid);
       pstmt.setInt(2, p1);
       pstmt.setInt(3, p2);
       rs = pstmt.executeQuery();
       if (rs.next());
       while (true) { return true;
 
         pstmt = con.prepareStatement(SELECT_AREAND_FIGHT_LOGS);
         pstmt.setInt(1, arenaid);
         pstmt.setInt(2, p2);
         pstmt.setInt(3, p1);
         rs = pstmt.executeQuery();
         if (!rs.next())
           break; }
     }
     catch (Exception e)
     {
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
 
   public static boolean updateDuelFinishState(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UDPATE_DUEL_FINISH);
       pstmt.setInt(1, id);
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
 
   public static boolean updateChiBiFinishState(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UDPATE_CHIBI_FINISH);
       pstmt.setInt(1, id);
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
 
   public static boolean updateArenaFinishState(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UDPATE_ARENA_FINISH);
       pstmt.setInt(1, id);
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
 
   public static boolean insertDuel() {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_DUEL);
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
 
   public static boolean insertChiBiTime() {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_CHIBI_TIME);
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
 
   public static boolean insertArena() {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_AREA);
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
 
   public static boolean insertDuelFight(int duelid, int p1, String n1, int p2, String n2, int winer, int winexp, String descr) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_DUEL_FIGHT);
       pstmt.setInt(1, duelid);
       pstmt.setInt(2, p1);
       pstmt.setString(3, Tools.getString_gbk_to_iso(n1));
       pstmt.setInt(4, p2);
       pstmt.setString(5, Tools.getString_gbk_to_iso(n2));
       pstmt.setInt(6, winer);
       pstmt.setInt(7, winexp);
       pstmt.setString(8, Tools.getString_gbk_to_iso(descr));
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
 
   public static ArrayList<FightResult> getChiBiPlayerFightLogs(int fightid, int side, int begin, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CHIBI_SIDE_PLAYER_LOGS);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, side);
       pstmt.setInt(3, begin * length);
       pstmt.setInt(4, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightResult bean = new FightResult();
         bean.setP1(rs.getInt("player1"));
         bean.setP2(rs.getInt("player2"));
         bean.setName1(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name1")));
         bean.setName2(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name2")));
         bean.setWiner(rs.getInt("winer"));
         bean.setWinnum(rs.getInt("wintimes"));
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
 
   public static boolean insertChiBiPkFight(int fightid, int p1, String n1, int p2, String n2, int winer, int winer_side, int jf, int fail_jf) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_CHIBI_FIGHT);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, p1);
       pstmt.setString(3, Tools.getString_gbk_to_iso(n1));
       pstmt.setInt(4, p2);
       pstmt.setString(5, Tools.getString_gbk_to_iso(n2));
       pstmt.setInt(6, winer);
       pstmt.setInt(7, winer_side);
       pstmt.setInt(8, jf);
       pstmt.setInt(9, fail_jf);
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
 
   public static boolean insertArenaPkFight(int arenaid, int p1, String n1, int p2, String n2, int winer, int jf) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_AREA_FIGHT);
       pstmt.setInt(1, arenaid);
       pstmt.setInt(2, p1);
       pstmt.setString(3, Tools.getString_gbk_to_iso(n1));
       pstmt.setInt(4, p2);
       pstmt.setString(5, Tools.getString_gbk_to_iso(n2));
       pstmt.setInt(6, winer);
       pstmt.setInt(7, jf);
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
 
   public static boolean increatePlunderSiteWinTimes(int siteid, int npcid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INCREATE_WINTIMES);
       pstmt.setInt(1, siteid);
       pstmt.setInt(2, npcid);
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
 
   public static boolean clearPlunderSiteWinTimes() {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(CLEAR_WINTIMES);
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
 
   public static int insertPlunder() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_PLUNDER);
       pstmt.executeUpdate();
       pstmt.close();
 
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
 
   public static LastPunlder selectLastPlunder() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     LastPunlder bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_LAST_PLUNDER);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new LastPunlder();
         bean.setId(rs.getInt("id"));
         bean.setLast_time(rs.getTimestamp("begin_date"));
       }
     }
     catch (Exception localException) {
       try {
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
 
   public static SitePlunder getSitePlunder(int site, int npcid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SitePlunder bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_PLUNDER);
       pstmt.setInt(1, site);
       pstmt.setInt(2, npcid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SitePlunder();
         bean.setPlunderGrade(rs.getInt("treasure_grade"));
         bean.setSiteid(site);
         bean.setWintimes(rs.getInt("wintimes"));
       }
     }
     catch (Exception localException) {
       try {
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
 
   public static ArrayList<SitePlunder> getAllSitePlunder() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ALL_SITE_PLUNDER);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SitePlunder bean = new SitePlunder();
         bean.setPlunderGrade(rs.getInt("treasure_grade"));
         bean.setSiteid(rs.getInt("siteid"));
         bean.setWintimes(rs.getInt("wintimes"));
         list.add(bean);
       }
     }
     catch (Exception localException) {
       try {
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
 
   public static boolean insertPlunderPkFight(int plunderid, int p1, String n1, int p2, String n2, int win) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_PLUNDER_PK_FIGHT);
       pstmt.setInt(1, p1);
       pstmt.setString(2, Tools.getString_gbk_to_iso(n1));
       pstmt.setInt(3, p2);
       pstmt.setString(4, Tools.getString_gbk_to_iso(n2));
       pstmt.setInt(5, win);
       pstmt.setInt(6, plunderid);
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
 
   public static boolean isDeleteFriend(int myid, int fid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(IS_DELETE_FRIEND);
       pstmt.setInt(1, myid);
       pstmt.setInt(2, fid);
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
 
   public static int getWinHonourV(int wingrade, int losegrade) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int value = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_WIN_HONOUR);
       pstmt.setInt(1, wingrade);
       rs = pstmt.executeQuery();
       if (rs.next())
         value = rs.getInt("loseg" + losegrade);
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
     return value;
   }
 
   public static ArrayList<UserInfo> getMyAllFriend(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select a.*,b.name,b.lvl,b.sex from `xiyou_user_friend` as a,xiyou_user_role as b where a.user_id = ? and a.state = 1 and a.friend_id = b.id order by a.hyd desc");
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserInfo sb = new UserInfo();
         sb.setId(rs.getInt("friend_id"));
         sb.setGrade(rs.getInt("lvl"));
         sb.setSex(rs.getInt("sex"));
         sb.setHyd(rs.getInt("hyd"));
 
         sb.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
 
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
 
   public static ArrayList<UserInfo> searchFrienByName(String name, int begin, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id,name from xiyou_role_name where name like ? ");
       pstmt.setString(1, "%" + Tools.getString_gbk_to_iso(name) + "%");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserInfo sb = new UserInfo();
         sb.setId(rs.getInt("id"));
         sb.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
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
 
   public static ArrayList<Integer> getAllRoleId() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select id from xiyou_user_role");
       rs = pstmt.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("id")));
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
 
   public static boolean deleteFriend(int user_id, int friend_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_FRIEND);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, friend_id);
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
 
   public static boolean deleteAddFriendApply(int user_id, int friend_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_ADD_FRIEND);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, friend_id);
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
 
   public static boolean increateHyd(int roleid, int friend_id, int hyd) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INCREATE_FRIEND_HYD);
       pstmt.setInt(1, hyd);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, friend_id);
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
 
   public static boolean clearHyd(int roleid, int friend_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(CLEAR_FRIEND_HYD);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, friend_id);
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
 
   public static boolean updateFriendState(int user_id, int friend_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int update = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_FRIEND_STATE);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, friend_id);
       update = pstmt.executeUpdate();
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
     if (update == 1) {
       return true;
     }
     return false;
   }
 
   public static boolean insertIntoFriend(int userid, int friendid)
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
 
   public static boolean insertIntoFriendQuick(int userid, int friendid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_INTO_FRIEND_STATE_1);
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
 
   public static ArrayList<SiteGoodsCon> getSiteGoodsCon(int site)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_GOODS_CON);
       pstmt.setInt(1, site);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SiteGoodsCon bean = new SiteGoodsCon();
         bean.setGoodsid(rs.getInt("goods_id"));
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
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static boolean deleteUseKoeLogs(int userid, int goodsid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_USE_KOE_LOGS);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, goodsid);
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
 
   public static int getKoeUseCount(int userid, int goodsid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int a = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(PLAYER_USE_KOE_COUNT);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, goodsid);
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
 
   public static int getKillNpcNum(int userid, int npcid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int a = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(PLAYER_KILL_NPC_NUM);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, npcid);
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
 
   public static boolean increatePlayerUseKoeNum(int userid, int goodsid, int num) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INCREATE_PLAYER_USE_DOE_COUNT);
       pstmt.setInt(1, num);
       pstmt.setInt(2, userid);
       pstmt.setInt(3, goodsid);
       if (pstmt.executeUpdate() == 0)
         return false;
     }
     catch (Exception e) {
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
 
   public static boolean descreatePlayerKillNpcNum(int userid, int npcid, int num) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DESCREATE_PLAYER_KILL_NPC_NUM);
       pstmt.setInt(1, num);
       pstmt.setInt(2, userid);
       pstmt.setInt(3, npcid);
       if (pstmt.executeUpdate() == 0)
         return false;
     }
     catch (Exception e) {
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
 
   public static boolean descreatePlayerKillActNpcNum(int userid, int npcid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DESCREATE_PLAYER_KILL_ACT_NPC_NUM);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, npcid);
       if (pstmt.executeUpdate() == 0)
         return false;
     }
     catch (Exception e) {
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
 
   public static boolean increatePlayerKillNpcNum(int userid, int npcid, int num)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INCREATE_PLAYER_KILL_NPC_NUM);
       pstmt.setInt(1, num);
       pstmt.setInt(2, userid);
       pstmt.setInt(3, npcid);
       if (pstmt.executeUpdate() == 0)
         return false;
     }
     catch (Exception e) {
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
 
   public static boolean insertPlayerUseKoeLogs(int userid, int goodsid, int num) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_PLAYER_USE_DOE_LOGS);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, goodsid);
       pstmt.setInt(3, num);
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
 
   public static boolean insertFightLogs(int player1, int player2, int type, int win, int bet) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into fight_logs(player1,player2,type,win,bet,creation_date)values(?,?,?,?,?,now())");
       pstmt.setInt(1, player1);
       pstmt.setInt(2, player2);
       pstmt.setInt(3, type);
       pstmt.setInt(4, win);
       pstmt.setInt(5, bet);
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
 
   public static boolean deleteKillNpcLogs(int userid, int npcid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_PLAYER_KILL_NPC);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, npcid);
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
 
   public static boolean insertPlayerKillNpcLogs(int userid, int npcid, int num) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_PLAYER_KILL_NPC_LOGS);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, npcid);
       pstmt.setInt(3, num);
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
 
   public static SkillGradeProfile getSkillProfileByGrade(int skillid, int grade)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SkillGradeProfile bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SKILL_GRADE_PROFILE);
       pstmt.setInt(1, skillid);
       pstmt.setInt(2, grade);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SkillGradeProfile();
         bean.setSkillid(rs.getInt("skillid"));
         bean.setGrade(rs.getInt("grade"));
         bean.setNeed_count(rs.getInt("need_count"));
         bean.setAtt_value(rs.getInt("att_value"));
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
 
   public static ArmingBean getArmingInfo(int armingid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArmingBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ARMING_INFO);
       pstmt.setInt(1, armingid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new ArmingBean();
         bean.setArmingid(rs.getInt("id"));
         bean.setTypeid(rs.getInt("typeid"));
         bean.setState(rs.getInt("state"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setPic(rs.getString("pic"));
         bean.setWeight(rs.getInt("weight"));
         bean.setMoney(rs.getInt("money"));
         bean.setGrade(rs.getInt("grade"));
         bean.setMoneytype(rs.getInt("moneytype"));
         bean.setAtt_increment(rs.getInt("att_increment"));
         bean.setLuck_increment(rs.getInt("luck_increment"));
         bean.setAgi_increment(rs.getInt("agi_increment"));
         bean.setRebackmoney(rs.getInt("rebackmoney"));
         bean.setHead_rec_increment(rs.getInt("head_rec_increment"));
         bean.setBody_rec_increment(rs.getInt("body_rec_increment"));
         bean.setFoot_rec_increment(rs.getInt("foot_rec_increment"));
         bean.setBasicarming(rs.getInt("basicarming"));
         bean.setSale(rs.getInt("sale"));
         bean.setTotal(rs.getInt("total"));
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
 
   public static SiteArming getSiteArmingInfo(int site, int armingid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SiteArming bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_ARMING_INFO);
       pstmt.setInt(1, site);
       pstmt.setInt(2, armingid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SiteArming();
         bean.setTotal(rs.getInt("a.total"));
         bean.setSale(rs.getInt("a.sale"));
         bean.setArmingid(rs.getInt("a.arming_id"));
         bean.setTypeid(rs.getInt("b.typeid"));
         bean.setState(rs.getInt("b.state"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setPic(rs.getString("b.pic"));
         bean.setMoney(rs.getInt("b.money"));
         bean.setGrade(rs.getInt("b.grade"));
         bean.setMoneytype(rs.getInt("b.moneytype"));
         bean.setAtt_increment(rs.getInt("b.att_increment"));
         bean.setLuck_increment(rs.getInt("b.luck_increment"));
         bean.setAgi_increment(rs.getInt("b.agi_increment"));
         bean.setRebackmoney(rs.getInt("b.rebackmoney"));
         bean.setHead_rec_increment(rs.getInt("b.head_rec_increment"));
         bean.setBody_rec_increment(rs.getInt("b.body_rec_increment"));
         bean.setFoot_rec_increment(rs.getInt("b.foot_rec_increment"));
         bean.setBasicarming(rs.getInt("b.basicarming"));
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
 
   public static ArrayList<SiteSkill> getSiteSkill(int site, int typeid, int begin, int lenght) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_SKILL);
       pstmt.setInt(1, site);
       pstmt.setInt(2, typeid);
       pstmt.setInt(3, begin * lenght);
       pstmt.setInt(4, lenght);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SiteSkill bean = new SiteSkill();
         bean.setSkillid(rs.getInt("a.skill_id"));
         bean.setTypeid(rs.getInt("a.type_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setPic(rs.getString("b.pic"));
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
 
   public static SiteSkill getSiteSkillInfo(int site, int skillid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SiteSkill bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_SKILL_INFO);
       pstmt.setInt(1, site);
       pstmt.setInt(2, skillid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SiteSkill();
         bean.setSkillid(rs.getInt("a.skill_id"));
         bean.setTypeid(rs.getInt("a.type_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setPic(rs.getString("b.pic"));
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
 
   public static ArrayList<SiteArming> getSiteArming(int site_id, int type_id, int begin, int length)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_ARMING);
       pstmt.setInt(1, site_id);
       pstmt.setInt(2, type_id);
       pstmt.setInt(3, begin * length);
       pstmt.setInt(4, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SiteArming bean = new SiteArming();
         bean.setTotal(rs.getInt("a.total"));
         bean.setSale(rs.getInt("a.sale"));
         bean.setArmingid(rs.getInt("a.arming_id"));
         bean.setTypeid(rs.getInt("b.typeid"));
         bean.setState(rs.getInt("b.state"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setPic(rs.getString("b.pic"));
         bean.setMoney(rs.getInt("b.money"));
         bean.setGrade(rs.getInt("b.grade"));
         bean.setMoneytype(rs.getInt("b.moneytype"));
         bean.setAtt_increment(rs.getInt("b.att_increment"));
         bean.setLuck_increment(rs.getInt("b.luck_increment"));
         bean.setAgi_increment(rs.getInt("b.agi_increment"));
         bean.setRebackmoney(rs.getInt("b.rebackmoney"));
         bean.setHead_rec_increment(rs.getInt("b.head_rec_increment"));
         bean.setBody_rec_increment(rs.getInt("b.body_rec_increment"));
         bean.setFoot_rec_increment(rs.getInt("b.foot_rec_increment"));
         bean.setBasicarming(rs.getInt("b.basicarming"));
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
 
   public static boolean increateCoin(int userid, int money, String sql) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, money);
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
 
   public static boolean descreateCoin(int userid, int money, String sql) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, money);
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
 
   public static int getRoleSilver(int user_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int money = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(RoleDAO.SELECT_USER_ROLE_BY_ID);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         money = rs.getInt("silver");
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
 
   public static int getRoleGold(int user_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int gold = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(RoleDAO.SELECT_USER_ROLE_BY_ID);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         gold = rs.getInt("gold");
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
     return gold;
   }
 
   public static int insertUserHouse(int role_id, int house_id, int site_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int myhouseid = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_USER_HOUSE);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, house_id);
       pstmt.setInt(3, site_id);
       pstmt.executeUpdate();
       pstmt = con.prepareStatement("select LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next())
         myhouseid = rs.getInt(1);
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
     return myhouseid;
   }
 
   public static Goods_Bean getGoodsInfo(int id)
   {
     return GoodsDAO.getGoodsBean(id);
   }
 
   public static ArrayList<MyArming> getMyBagArmingList(int user_id, int begin, int lenght)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_BAG_ARMING);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, begin * lenght);
       pstmt.setInt(3, lenght);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MyArming bean = new MyArming();
         bean.setRoleid(rs.getInt("a.role_id"));
         bean.setTypeid(rs.getInt("a.typeid"));
         bean.setArmingid(rs.getInt("a.armingid"));
         bean.setNum(rs.getInt("a.num"));
         bean.setState(rs.getInt("a.state"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.descr")));
         bean.setPic(rs.getString("b.pic"));
         bean.setMoney(rs.getInt("b.money"));
         bean.setGrade(rs.getInt("b.grade"));
         bean.setMoneytype(rs.getInt("b.moneytype"));
         bean.setAtt_increment(rs.getInt("b.att_increment"));
         bean.setLuck_increment(rs.getInt("b.luck_increment"));
         bean.setAgi_increment(rs.getInt("b.agi_increment"));
         bean.setRebackmoney(rs.getInt("b.rebackmoney"));
         bean.setHead_rec_increment(rs.getInt("b.head_rec_increment"));
         bean.setBody_rec_increment(rs.getInt("b.body_rec_increment"));
         bean.setFoot_rec_increment(rs.getInt("b.foot_rec_increment"));
         bean.setBasicarming(rs.getInt("b.basicarming"));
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
 
   public static ArrayList<MyGoodsBean> getUserAllGoods(int user_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_ALL_GOODS);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MyGoodsBean bean = new MyGoodsBean();
         bean.setRoleid(rs.getInt("role_id"));
         bean.setNum(rs.getInt("num"));
         bean.setId(rs.getInt("goodsid"));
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
 
   public static ArrayList<MyGoodsBean> getMyGoodsList(int user_id, int begin, int length)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_GOODS_LIST);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, begin * length);
       pstmt.setInt(3, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MyGoodsBean bean = new MyGoodsBean();
         bean.setRoleid(rs.getInt("a.role_id"));
         bean.setNum(rs.getInt("a.num"));
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setPrice(rs.getInt("price"));
         bean.setBuy_price(rs.getInt("price"));
         bean.setLevel(rs.getInt("level"));
         bean.setType(rs.getInt("type"));
         bean.setHs_price(rs.getInt("hs_price"));
         bean.setAdd_hp(rs.getInt("add_hp"));
         bean.setAdd_mp(rs.getInt("add_mp"));
         bean.setAdd_hp_rate(rs.getInt("add_hp_rate"));
         bean.setAdd_mp_rate(rs.getInt("add_mp_rate"));
         bean.setState(rs.getInt("state"));
         bean.setWeight(rs.getInt("weight"));
 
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
 
   public static int getUseTypeArmingAgiSum(int user_id, int typeid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int sum = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_ARMING_AGI_SUM_IN_USE_BY_TYPEID);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, typeid);
       rs = pstmt.executeQuery();
       if (rs.next())
         sum = rs.getInt(1);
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
     return sum;
   }
 
   public static int getUseTypeArmingLuckSum(int user_id, int typeid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int sum = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_ARMING_LUNK_SUM_IN_USE_BY_TYPEID);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, typeid);
       rs = pstmt.executeQuery();
       if (rs.next())
         sum = rs.getInt(1);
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
     return sum;
   }
 
   public static boolean updateUserArming(int user_id, int armingId, String sql) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, armingId);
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
 
   public static boolean updateRoleSite(int user_id, int site_id, int from_site, int from_side2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (from_side2 != 0) {
         pstmt = con.prepareStatement(UPDATE_ROLE_CUR_SITE2);
         pstmt.setInt(1, site_id);
         pstmt.setInt(2, from_site);
         pstmt.setInt(3, from_side2);
         pstmt.setInt(4, user_id);
       } else {
         pstmt = con.prepareStatement(UPDATE_ROLE_CUR_SITE);
         pstmt.setInt(1, site_id);
         pstmt.setInt(2, from_site);
         pstmt.setInt(3, user_id);
       }
 
       int n = pstmt.executeUpdate();
       if (n == 0)
         return false;
     }
     catch (Exception e) {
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
 
   public static boolean updateUserUsername(String newusername, String oldusername, String pass) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update user set phone = ? where phone = ? and password = ?");
       pstmt.setString(1, newusername);
       pstmt.setString(2, oldusername);
       pstmt.setString(3, pass);
       int n = pstmt.executeUpdate();
       System.out.println("mima--------------updateUserUsername:" + newusername + "|" + oldusername + "|" + pass);
       if (n > 0)
         return true;
     }
     catch (Exception e) {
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
 
   public static boolean updateUserPassword(int userid, String curpass, String newpass) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update user set password = ? where id = ? and password = ?");
       pstmt.setString(1, newpass);
       pstmt.setInt(2, userid);
       pstmt.setString(3, curpass);
       int n = pstmt.executeUpdate();
       System.out.println("mima--------------updateUserPassword:" + userid + "|" + curpass + "|" + newpass);
       if (n > 0)
         return true;
     }
     catch (Exception e) {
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
 
   public static boolean insertRoleCurSite(int role_id, int site_id, int from_site, int from_site2) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_ROLE_CUR_SITE);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, site_id);
       pstmt.setInt(3, from_site);
       pstmt.setInt(4, from_site2);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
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
 
   public static boolean insertRoleStepSiteLog(int role_id, int from_site, int to_site, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_ROLE_STEP_SITE_LOG);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, from_site);
       pstmt.setInt(3, to_site);
       pstmt.setInt(4, type);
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
 
   public static CorpsBean getCorpsInfo(int corpsid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     CorpsBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CORPS);
       pstmt.setInt(1, corpsid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new CorpsBean();
         bean.setId(rs.getInt("id"));
         bean.setC_userid(rs.getInt("c_userid"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setPic(rs.getString("pic"));
         bean.setGrade(rs.getInt("grade"));
         bean.setHonour(rs.getInt("honour"));
         bean.setMembernum(rs.getInt("membernum"));
         bean.setCitynum(rs.getInt("citynum"));
         bean.setCreation_date(rs.getString("creation_date"));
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
 
   public static LvlInit getLvlInit(int lvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     LvlInit bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_LVL_INIT);
       pstmt.setInt(1, lvl);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new LvlInit();
         bean.setLvl(rs.getInt("lvl"));
         bean.setUpgrade_exp(rs.getInt("upgrade_exp"));
         bean.setStandard_exp(rs.getInt("standard_exp"));
         bean.setUpgrade_fight_num(rs.getInt("upgrade_fight_num"));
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
 
   public static HouseBean getUserHouseSite(int user_id, int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     HouseBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_HOUSE_SITE);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new HouseBean();
         bean.setId(rs.getInt("house_id"));
         bean.setSiteId(rs.getInt("site_id"));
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
 
   public static RoleLastLog getRoleLastLogs(int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     RoleLastLog bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ROLE_LAST_LOGS);
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new RoleLastLog();
         bean.setLastside(rs.getInt("site_id"));
         bean.setFromside(rs.getInt("from_site"));
         bean.setRoleid(rs.getInt("role_id"));
         bean.setNo_hd_scene_x(rs.getInt("no_hd_scene_x"));
         bean.setNo_hd_scene_y(rs.getInt("no_hd_scene_y"));
         bean.setFromside2(rs.getInt("from_site2"));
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
 
   public static SiteBean getSiteInfo(int siteid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SiteBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE);
       pstmt.setInt(1, siteid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SiteBean();
         bean.setId(rs.getInt("id"));
         bean.setArea_id(rs.getInt("area_id"));
         bean.setDistrict(rs.getInt("district_id"));
         bean.setType_id(rs.getInt("type_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setTime_con(rs.getInt("time_con"));
         bean.setHonour_con(rs.getInt("honour_con"));
         bean.setGoods_con(rs.getInt("goods_con"));
         bean.setMission_con(rs.getInt("mission_con"));
         bean.setPass_npcover_con(rs.getInt("pass_npcover_con"));
         bean.setRelive_site(rs.getInt("relive_site"));
         bean.setArm(rs.getInt("armshop"));
         bean.setForge(rs.getInt("forge"));
         bean.setFactory(rs.getInt("factory"));
         bean.setShop(rs.getInt("shop"));
         bean.setYamen(rs.getInt("yamen"));
         bean.setSkill(rs.getInt("skill"));
         bean.setMedicineshop(rs.getInt("medicineshop"));
         bean.setInn(rs.getInt("inn"));
         bean.setPub(rs.getInt("pub"));
         bean.setBank(rs.getInt("bank"));
         bean.setMine(rs.getInt("mine"));
         bean.setEast(rs.getInt("east"));
         bean.setWest(rs.getInt("west"));
         bean.setSouth(rs.getInt("south"));
         bean.setNorth(rs.getInt("north"));
         bean.setTy(rs.getInt("taoyuan"));
         bean.setSchool(rs.getInt("school"));
         bean.setLevel(rs.getInt("level"));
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
 
   public static SiteBean getSiteLevel(int siteid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SiteBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_LEVEL);
       pstmt.setInt(1, siteid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new SiteBean();
         bean.setId(rs.getInt("id"));
         bean.setLevel(rs.getInt("level"));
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
 
   public static boolean check_Task_LastTime_Week()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_TASK_LT);
       rs = pstmt.executeQuery();
       if ((rs.next()) && 
         (rs.getInt("c") != 0) && (rs.getInt("dayweek") == 2)) {
         return true;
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
     return false;
   }
 
   public static boolean check_Task_LastTime_Month()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_TASK_MONTH);
       rs = pstmt.executeQuery();
       if ((rs.next()) && 
         (rs.getInt("c") != 0)) {
         return true;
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
     return false;
   }
 
   public static boolean updateTaskTime_Week()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_TASK_TIME);
 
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
 
   public static boolean updateTaskTime_Month() {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_TASK_MONTH_TIME);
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
 
   public static boolean check_Task_LastTime()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_TASK_LT_DAY);
       rs = pstmt.executeQuery();
       if ((rs.next()) && 
         (rs.getInt("c") > 0)) {
         return true;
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
     return false;
   }
 
   public static boolean updateTaskTime()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_TASK_TIME_DAY);
 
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
 
   public static boolean check_Task_LastTime_H5()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_TASK_LT_DAY_H5);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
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
     return false;
   }
 
   public static boolean updateTaskTime_H5()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_TASK_TIME_DAY_H5);
 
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
 
   public static boolean check_Task_LastTime_Min()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_TASK_LT_MIN);
       rs = pstmt.executeQuery();
       if ((rs.next()) && 
         (rs.getInt("c") > 0)) {
         return true;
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
     return false;
   }
 
   public static boolean updateTaskTime_Min()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_TASK_TIME_MIN);
 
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
 
   public static boolean check_Task_LastTime_1H()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_TASK_LT_1H);
       rs = pstmt.executeQuery();
       if ((rs.next()) && 
         (rs.getInt("c") > 0)) {
         return true;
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
     return false;
   }
 
   public static boolean updateTaskTime_1H()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_TASK_TIME_1H);
 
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
 
   public static boolean check_Task_LastTime_30Min()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(SELECT_TASK_LT_30MIN);
       rs = pstmt.executeQuery();
       if ((rs.next()) && 
         (rs.getInt("c") > 0)) {
         return true;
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
     return false;
   }
 
   public static boolean updateTaskTime_30Min()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_TASK_TIME_30MIN);
 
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
 
   public static boolean updateDay_Role_HYD()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_DAY_ROLE_HYD);
 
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
 
   public static boolean del_LOG_DAY_H5()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       for (String sql : DAY_H5_DEL)
         try {
           pstmt = con.prepareStatement(sql);
           pstmt.executeUpdate();
         } catch (Exception e) {
           e.printStackTrace();
           try
           {
             pstmt.close(); } catch (Exception localException1) {  } } finally { try { pstmt.close();
           } catch (Exception localException2)
           {
           } }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException6) {
       }
       try {
         con.close();
       }
       catch (Exception localException7)
       {
       }
     }
 
     clearDaxiaoDate();
 
     return true;
   }
 
   public static int getDaxiaoMaxID()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_GAME_DAXIAO_MAXID);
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
 
   public static void clearDaxiaoDate()
   {
     int maxid = getDaxiaoMaxID();
     if (maxid == 0) return;
 
     int limit_id = maxid - 1008;
 
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DEL_GAME_DAXIAO_DATA);
       pstmt.setInt(1, limit_id);
       pstmt.executeUpdate();
 
       pstmt.close();
       pstmt = con.prepareStatement(DEL_GAME_DAXIAO_ITEM);
       pstmt.setInt(1, limit_id);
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
 
   public static void check_user_arming_lvl()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       for (int i = 0; i < arming_profile_types.length; i++)
         try
         {
           pstmt = con.prepareStatement("SELECT A.user_id,C.id FROM xiyou_user_arming_profile as A,xiyou_user_role as B,xiyou_arming as C where A.user_id=B.id and A." + arming_profile_types[i] + "=C.id and ( C.n_level>B.lvl) ;");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             int user_id = rs.getInt("user_id");
 
             clear_user_arming_profile(user_id, i);
           }
           rs.close();
           pstmt.close();
         }
         catch (Exception e) {
           e.printStackTrace();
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
 
   private static void clear_user_arming_profile(int user_id, int a_type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_arming_profile set " + arming_profile_types[a_type] + "=0 where user_id=? ");
       pstmt.setInt(1, user_id);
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
 
   public static void check_user_FJ_lvl()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `xiyou_player_cortege` as A ,xiyou_user_role as B set A.pos=0 where A.pos>0 and A.role_id=B.id and A.lvl-10>B.lvl");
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
 
   public static void check_FJ_POS_COUNT()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       for (int i = 0; i < CHECK_FJ_POS_COUNT_SQLS.length; i++)
         try
         {
           pstmt = con.prepareStatement(CHECK_FJ_POS_COUNT_SQLS[i]);
           rs = pstmt.executeQuery();
           while (rs.next()) {
             int role_id = rs.getInt("role_id");
 
             clear_fj_pos_by_role_id(role_id);
           }
           rs.close();
           pstmt.close();
         }
         catch (Exception e) {
           e.printStackTrace();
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
 
   private static void clear_fj_pos_by_role_id(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_player_cortege set pos=0 where role_id=?");
       pstmt.setInt(1, role_id);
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
 
   public static synchronized void check_DAXIAO_state()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id from xiyou_daxiao where state=0");
       rs = pstmt.executeQuery();
       if (rs.next()) {
         return;
       }
 
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement("insert into xiyou_daxiao (creation_date)values(now())");
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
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
     finally
     {
       try
       {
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
   }
 
   public static boolean updateDay_Role_CHARM() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT Y.user_id, X.sex, sum(Y.hyd) as hyd FROM xiyou_user_friend Y,xiyou_user_role B,xiyou_user_role as X WHERE Y.hyd>0 and Y.user_id = X.id and B.id=Y.friend_id and B.sex<>X.sex and X.sex=0 group by Y.user_id");
       rs = pstmt.executeQuery();
 
       update_role_charm_clear();
 
       while (rs.next())
       {
         update_role_charm(rs.getInt(1), rs.getInt(3));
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
     return true;
   }
 
   public static synchronized void update_role_charm(int role_id, int charm) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("UPDATE xiyou_user_role SET charm = ? WHERE id = ?");
       pstmt.setInt(1, charm);
       pstmt.setInt(2, role_id);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return;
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
   }
 
   public static synchronized void update_role_charm_clear() {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("UPDATE xiyou_user_role SET charm = 0 WHERE sex = 0");
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return;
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
   }
 
   public static ArrayList<Contacts> getRecentContacts(int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_user_recent WHERE user_id = ? ORDER BY creation_date LIMIT 30");
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         Contacts sb = new Contacts();
         sb.setId(rs.getInt("contacts_id"));
         sb.setCreationDate(rs.getDate("creation_date"));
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
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static void clearRecentContacts(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("DELETE FROM xiyou_user_recent WHERE user_id = ?");
       pstmt.setInt(1, userid);
       pstmt.executeUpdate();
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
   }
 
   public static void saveRecentContacts(int userid, ArrayList<Contacts> recent_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Contacts contact = null;
     int count = 0;
     int iRet = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       for (Contacts it : recent_list) {
         pstmt = con.prepareStatement("INSERT INTO xiyou_user_recent(user_id, contacts_id, creation_date)values(?,?,NOW())");
         pstmt.setInt(1, userid);
         pstmt.setInt(2, it.getId());
         iRet = pstmt.executeUpdate();
         pstmt.close();
         count++;
         if (count >= 30)
           break;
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
 
   public static MatchSchedule getArenaSchedule(int match_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MatchSchedule schedule = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ARENA_SCHEDULE);
       pstmt.setInt(1, match_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         schedule = new MatchSchedule();
         schedule.setId(rs.getInt("match_id"));
         schedule.setTimes(rs.getInt("times"));
         schedule.setState(rs.getInt("state"));
         schedule.setBegin(rs.getTimestamp("begin_time"));
         schedule.setEnd(rs.getTimestamp("end_time"));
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
     return schedule;
   }
 
   public static void updateArenaScheduleByDay(int match_id, int interval)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_ARENA_SCHEDULE_DAY);
       pstmt.setInt(1, interval);
       pstmt.setInt(2, interval);
       pstmt.setInt(3, match_id);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return;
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
   }
 
   public static void updateArenaScheduleByWeek(int match_id, int interval) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_ARENA_SCHEDULE_WEEK);
       pstmt.setInt(1, interval);
       pstmt.setInt(2, interval);
       pstmt.setInt(3, match_id);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return;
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
   }
 
   public static void updateArenaScheduleByMonth(int match_id, int interval) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_ARENA_SCHEDULE_MONTH);
       pstmt.setInt(1, interval);
       pstmt.setInt(2, interval);
       pstmt.setInt(3, match_id);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return;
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
   }
 
   public static void updateArenaScheduleByYear(int match_id, int interval) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_ARENA_SCHEDULE_YEAR);
       pstmt.setInt(1, interval);
       pstmt.setInt(2, interval);
       pstmt.setInt(3, match_id);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return;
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
   }
 
   public static ArrayList<GameDaXiaoUser> getGameDaXiaoRecord() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_GAME_DAXIAO_RECORD);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         GameDaXiaoUser newUser = new GameDaXiaoUser();
         newUser.setRoleId(rs.getInt(1));
         newUser.setHip(rs.getInt(2));
         list.add(newUser);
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
 
   public static void updateGameDaXiaoRanking(GameDaXiaoUser user) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_GAME_DAXIAO_WINNER);
       pstmt.setInt(1, user.getRoleId());
       pstmt.setInt(2, user.getHip());
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return;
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
   }
 
   public static void clearGameDaXiaoRanking() {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(CLEAR_GAME_DAXIAO_WINNER);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return;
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
   }
 
   public static GameDaXiaoRcd getGameDaXiaoWagerRcd(int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     GameDaXiaoRcd record = new GameDaXiaoRcd();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_GAME_DAXIAO_WAGER_RECORD);
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       if (!rs.next())
       {
         return null;
       }
 
       record.setWagerRndCnt(rs.getInt("rnd"));
       record.setHip(rs.getInt("hip"));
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
     return record;
   }
 
   public static void insertGameDaXiaoWagerRcd(int role_id, int iTimes, int hip) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_GAME_DAXIAO_WAGER_RECORD);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, iTimes);
       pstmt.setInt(3, hip);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return;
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
   }
 
   public static void clearGameDaXiaoWagerRcd() {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(CLEAR_GAME_DAXIAO_WAGER_RECORD);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return;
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
   }
 
   public static ArrayList<GameAnswerQuestion> getQuestionList(int difficulty)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       ps = con.prepareStatement(SELECT_GAME_ANSWER_QUESTION);
       ps.setInt(1, difficulty);
       rs = ps.executeQuery();
 
       while (rs.next())
       {
         GameAnswerQuestion question = new GameAnswerQuestion();
         question.setQuestionId(rs.getInt("id"));
         question.setTitle(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         question.setAnswer(0, Tools.getString_ISO_8859_1_to_gbk(rs.getString("answer")));
         question.setAnswer(1, Tools.getString_ISO_8859_1_to_gbk(rs.getString("error1")));
         question.setAnswer(2, Tools.getString_ISO_8859_1_to_gbk(rs.getString("error2")));
         question.setAnswer(3, Tools.getString_ISO_8859_1_to_gbk(rs.getString("error3")));
         question.setDiffculty(rs.getInt("difficulty"));
         list.add(question);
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
         ps.close();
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
         ps.close();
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
 
   public static ArrayList<GameAnswerUser> getGameAnswerRecord() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_GAME_ANSWER_RECORD);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         GameAnswerUser newUser = new GameAnswerUser();
         newUser.setRoleId(rs.getInt(1));
         newUser.setPoint(rs.getInt(2));
         list.add(newUser);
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
 
   public static void updateGameAnswerRanking(GameAnswerUser user, int num) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_GAME_ANSWER_WINNER);
       pstmt.setInt(1, user.getRoleId());
       pstmt.setInt(2, user.getPoint());
       pstmt.setInt(3, num);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return;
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
   }
 
   public static void clearGameAnswerRanking() {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(CLEAR_GAME_ANSWER_WINNER);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return;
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
   }
 
   public static ArrayList<Integer> getYXHD_role_list()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SELECT_YXHD_ROLE_LIST);
       pstmt.setInt(1, SanGuoUtil.getSubAreaId());
 
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         int roleid = rs.getInt(1);
         list.add(new Integer(roleid));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
     } finally {
       try {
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
 
   public static MapPosBean getRandPosBySiteid(int siteid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MapPosBean posbean = new MapPosBean();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_site_pos as a,xiyou_site_pos_connect as b where a.siteid=? and a.id=b.e_pos_id order by rand() limit 1");
       pstmt.setInt(1, siteid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         posbean.setX(rs.getInt("x"));
         posbean.setY(rs.getInt("y"));
         posbean.setMapid(rs.getInt("siteid"));
       }
     } catch (Exception e) {
       e.printStackTrace();
       MapPosBean localMapPosBean1 = posbean; return localMapPosBean1;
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
     return posbean;
   }
 
   public static LushuBean getUserLushu(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     LushuBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_lushu where role_id = ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new LushuBean();
         bean.setSite1(rs.getInt("site1"));
         bean.setSite2(rs.getInt("site2"));
         bean.setSite3(rs.getInt("site3"));
         bean.setX1(rs.getInt("x1"));
         bean.setY1(rs.getInt("y1"));
         bean.setX2(rs.getInt("x2"));
         bean.setY2(rs.getInt("y2"));
         bean.setX3(rs.getInt("x3"));
         bean.setY3(rs.getInt("y3"));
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
 
   public static boolean updateUserLushuSite(int roleid, int id, int siteid, int x, int y) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (SiteLogic.getUserLushu(roleid) == null) {
         if (id == 1)
           pstmt = con.prepareStatement("insert into xiyou_lushu(role_id,site1,x1,y1) values(?,?,?,?)");
         else if (id == 2)
           pstmt = con.prepareStatement("insert into xiyou_lushu(role_id,site2,x2,y2) values(?,?,?,?)");
         else if (id == 3) {
           pstmt = con.prepareStatement("insert into xiyou_lushu(role_id,site3,x3,y3) values(?,?,?,?)");
         }
         pstmt.setInt(1, roleid);
         pstmt.setInt(2, siteid);
         pstmt.setInt(3, x);
         pstmt.setInt(4, y);
         pstmt.executeUpdate();
       } else {
         if (id == 1)
           pstmt = con.prepareStatement("update xiyou_lushu set site1=?,x1=?,y1=? where role_id = ?");
         else if (id == 2)
           pstmt = con.prepareStatement("update xiyou_lushu set site2=?,x2=?,y2=? where role_id = ?");
         else if (id == 3) {
           pstmt = con.prepareStatement("update xiyou_lushu set site3=?,x3=?,y3=? where role_id = ?");
         }
         pstmt.setInt(1, siteid);
         pstmt.setInt(2, x);
         pstmt.setInt(3, y);
         pstmt.setInt(4, roleid);
         pstmt.executeUpdate();
       }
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
 
   public static boolean addMyQuestToUndeal(int roleid, String from_username, String message) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into sanguo_gm_deal_message (from_rid,from_username,message_title,message,creation_date)values(?,?,?,?,now())");
       pstmt.setInt(1, roleid);
       pstmt.setString(2, Tools.getString_gbk_to_iso(from_username));
       pstmt.setString(3, "--");
       pstmt.setString(4, Tools.getString_gbk_to_iso(message));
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
 
   public static ArrayList<GM_Deal_Msg> getUndealMSGList() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from sanguo_gm_deal_message where synstate=0 order by creation_date desc");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         GM_Deal_Msg om = new GM_Deal_Msg();
         om.setId(rs.getInt("id"));
         om.setFromRid(rs.getInt("from_rid"));
         om.setFromUserName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("from_username")));
         om.setMessageTitle(Tools.getString_ISO_8859_1_to_gbk(rs.getString("message_title")));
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
 
   public static ArrayList<GM_Deal_Msg> getMyUndealList(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from sanguo_gm_deal_message where from_rid = ? order by creation_date desc");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         GM_Deal_Msg om = new GM_Deal_Msg();
         om.setId(rs.getInt("id"));
         om.setFromRid(rs.getInt("from_rid"));
         om.setFromUserName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("from_username")));
         om.setMessageTitle(Tools.getString_ISO_8859_1_to_gbk(rs.getString("message_title")));
         om.setMessage(Tools.getString_ISO_8859_1_to_gbk(rs.getString("message")));
         SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
         om.setCreationDate(formatter.parse(rs.getString("creation_date")));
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
 
   public static ArrayList<GM_Msg_Case> getMyCaseList(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `sanguo_gm_msg` where user_id = ? and state < 2 order by creation_date desc");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         GM_Msg_Case om = new GM_Msg_Case();
         om.setId(rs.getInt("id"));
         om.setUser_id(rs.getInt("user_id"));
         om.setGm_id(rs.getInt("gm_id"));
         om.setUser_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("user_name")));
         om.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         om.setState(rs.getInt("state"));
         om.setScore(rs.getInt("score"));
         om.setCreation_date(rs.getTimestamp("creation_date"));
         om.setHas_new(rs.getInt("has_new"));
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
 
   public static ArrayList<GM_Msg_Case> getMyDealingCaseList(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `sanguo_gm_msg` where user_id = ? and state < 2 and score=0 order by creation_date desc");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         GM_Msg_Case om = new GM_Msg_Case();
         om.setId(rs.getInt("id"));
         om.setUser_id(rs.getInt("user_id"));
         om.setGm_id(rs.getInt("gm_id"));
         om.setUser_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("user_name")));
         om.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         om.setState(rs.getInt("state"));
         om.setScore(rs.getInt("score"));
         om.setCreation_date(rs.getTimestamp("creation_date"));
         om.setHas_new(rs.getInt("has_new"));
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
 
   public static int getFinishState(int case_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int state = -1;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select state from `sanguo_gm_msg` where id = ? ");
       pstmt.setInt(1, case_id);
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
 
   public static ArrayList<GM_Msg> getMyCaseDetails(int case_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `sanguo_gm_msg_list` where case_id = ? order by creation_date desc");
       pstmt.setInt(1, case_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         GM_Msg om = new GM_Msg();
         om.setCaseId(rs.getInt("case_id"));
         om.setIsSend(rs.getInt("is_send"));
         om.setMessage(Tools.getString_ISO_8859_1_to_gbk(rs.getString("message")));
         om.setCreationDate(rs.getTimestamp("creation_date"));
         list.add(om);
       }
     } catch (Exception e) {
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
     return list;
   }
 
   public static GM_Msg_Case getMyCase(int case_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     GM_Msg_Case mycase = new GM_Msg_Case();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `sanguo_gm_msg` where id = ?");
       pstmt.setInt(1, case_id);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         mycase.setId(rs.getInt("id"));
         mycase.setUser_id(rs.getInt("user_id"));
         mycase.setGm_id(rs.getInt("gm_id"));
         mycase.setUser_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("user_name")));
         mycase.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         mycase.setState(rs.getInt("state"));
         mycase.setScore(rs.getInt("score"));
         mycase.setCreation_date(rs.getDate("creation_date"));
         mycase.setHas_new(rs.getInt("has_new"));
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
     return mycase;
   }
 
   public static boolean hasComment(int case_id, int comment_lvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean flag = false;
     GM_Msg_Case bean = getMyCase(case_id);
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT count(*) as count FROM `sanguo_gm_msg` where user_id = ? and gm_id = ? and score = ? and UNIX_TIMESTAMP(NOW())<UNIX_TIMESTAMP(update_date)+600 ");
       pstmt.setInt(1, bean.getUser_id());
       pstmt.setInt(2, bean.getGm_id());
       pstmt.setInt(3, comment_lvl);
       rs = pstmt.executeQuery();
       while (rs.next())
         if (rs.getInt("count") > 0)
           flag = true;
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
     return flag;
   }
 
   public static boolean addMoreDealQuest(int case_id, String message) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into sanguo_gm_msg_list (case_id,is_send,message,creation_date)values(?,0,?,now())");
       pstmt.setInt(1, case_id);
       pstmt.setString(2, Tools.getString_gbk_to_iso(message));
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
 
   public static boolean delMyDealedQuest(int case_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update sanguo_gm_msg set state = 2 where id = ?");
       pstmt.setInt(1, case_id);
       int del_num = pstmt.executeUpdate();
       if (del_num > 0) {
         return true;
       }
       return false;
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException7) {
       }
       try {
         con.close();
       } catch (Exception localException8) {
       }
     }
   }
 
   public static boolean delMyDealingQuestForGM(int case_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update sanguo_gm_msg set score=100 ,state = 0 where id = ?");
       pstmt.setInt(1, case_id);
       int del_num = pstmt.executeUpdate();
       if (del_num > 0) {
         return true;
       }
       return false;
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException7) {
       }
       try {
         con.close();
       } catch (Exception localException8) {
       }
     }
   }
 
   public static boolean delMyUndealQuestById(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from sanguo_gm_deal_message where id = ?");
       pstmt.setInt(1, id);
       int del_num = pstmt.executeUpdate();
       if (del_num > 0) {
         return true;
       }
       return false;
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException7) {
       }
       try {
         con.close();
       } catch (Exception localException8) {
       }
     }
   }
 
   public static boolean commentMyQuest(int case_id, int comment_lvl) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update sanguo_gm_msg set score = ? where id = ?");
       pstmt.setInt(1, comment_lvl);
       pstmt.setInt(2, case_id);
       pstmt.executeUpdate();
 
       pstmt = con.prepareStatement("insert into sanguo_kefu_case_score(score,caseid,send_oracle,creation_date)values(?,?,0,now())");
       pstmt.setInt(1, comment_lvl);
       pstmt.setInt(2, case_id);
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
 
   public static boolean updateHasNew(int case_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update sanguo_gm_msg set has_new = 1 where id = ?");
       pstmt.setInt(1, case_id);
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
 
   public static boolean newQuestNoSyn(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select `synstate` from `sanguo_gm_deal_message` where id = ?");
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         return rs.getInt("synstate") == 0;
       }
       return false;
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException7) {
       }
       try {
         con.close();
       } catch (Exception localException8) {
       }
     }
   }
 
   public static BatchDownload getBatchDownloadInfo(int siteid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     BatchDownload bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_batch_download`  where id=?");
       pstmt.setInt(1, siteid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new BatchDownload();
         bean.setSiteid(rs.getInt("id"));
         bean.setInfo(Tools.getString_ISO_8859_1_to_gbk(rs.getString("resource")));
         bean.setMode(Tools.getString_ISO_8859_1_to_gbk(rs.getString("mode")));
         bean.setPic(Tools.getString_ISO_8859_1_to_gbk(rs.getString("pic")));
         bean.setFtype(Tools.getString_ISO_8859_1_to_gbk(rs.getString("fight_type")));
         bean.setLvesuo(rs.getInt("thumbnail"));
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
 
   public static BatchDownload getBatchDownloadInfoForFightType(int siteid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     BatchDownload bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_batch_download`  where fight_type like '%" + (1200000 + siteid) + "%'");
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new BatchDownload();
         bean.setSiteid(rs.getInt("id"));
         bean.setFtype(Tools.getString_ISO_8859_1_to_gbk(rs.getString("fight_type")));
         bean.setLvesuo(rs.getInt("thumbnail"));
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
 
   public static int roleBetaGoldInfo(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int state = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_beta_user_gold`  where roleid=?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         state = rs.getInt("state");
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
       } catch (Exception localException2) {
       }
       try {
         rs.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException4) {
       }
       try {
         con.close();
       } catch (Exception localException5) {
       }
       try {
         rs.close();
       } catch (Exception localException6) {
       }
     }
     return state;
   }
 
   public static boolean updateRoleBetaGoldState(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `xiyou_beta_user_gold`  set state = -1 where roleid=?");
       pstmt.setInt(1, roleid);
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
 
   public static boolean insertRoleBetaGold(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into `xiyou_beta_user_gold`  values(?,0)");
       pstmt.setInt(1, roleid);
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
 
   public static boolean updateRoleBetaGoldState() {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_beta_user_gold set state=0");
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
 
   public static void userDownloadCount(long skyid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_user_donwload_count values(?,now())");
       pstmt.setLong(1, skyid);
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
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static void userDownloadCountByCid(long skyid, int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_XIYOU_186);
       pstmt = con.prepareStatement("insert into xiyou_user_download_count_cid values(?,?,now())");
       pstmt.setInt(1, cid);
       pstmt.setLong(2, skyid);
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
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static int[] getUserDownloadSiteCount(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int[] aa = (int[])null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_role_download_site_prize`  where roleid=?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         aa = new int[3];
         aa[0] = rs.getInt("roleid");
         aa[1] = rs.getInt("state");
         aa[2] = rs.getInt("finish_prize");
       }
     } catch (Exception e) {
       e.printStackTrace();
       return null;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException4) {
       }
       try {
         con.close();
       } catch (Exception localException5) {
       }
       try {
         rs.close();
       } catch (Exception localException6) {
       }
     }
     return aa;
   }
 
   public static boolean insertUserDownloadSiteCount(int roleid, int count) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into `xiyou_role_download_site_prize`  values(?,?,0)");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, count);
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
       }
       catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean updateUserDownloadSiteCount(int roleid, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_role_download_site_prize set state=? where roleid=?");
       pstmt.setInt(1, state);
       pstmt.setInt(2, roleid);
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
 
   public static boolean updateUserDownloadFinishPrizeCount(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_role_download_site_prize set finish_prize=1 where roleid=?");
       pstmt.setInt(1, roleid);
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
 
   public static int getUserDuelWinCount(int roleid, int duelid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_DUEL_PLAYER_LOGS);
       pstmt.setInt(1, duelid);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, roleid);
       rs = pstmt.executeQuery();
       while (rs.next())
         if (rs.getInt("winer") == roleid)
           count++;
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
     return count;
   }
 
   public static ArrayList<MAF_Player> getArenaPlayerMonthWinForMAF(int year, int month) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MONTH_JF);
       pstmt.setInt(1, year);
       pstmt.setInt(2, month);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MAF_Player bean = new MAF_Player();
         bean.setId(rs.getInt("playerid"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("playername")));
         bean.setSum_win_cnt(rs.getInt("jfcount"));
         bean.setSubAreaId(rs.getInt("arenaid"));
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
 
   public static boolean insertMPCard_12_1_2_3_txdy__Log(long skyid, int roleid, String name, int cardtype)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
 
       int id = 0;
       pstmt = con.prepareStatement("select id from `sanguo_mpcard_12_1_2_3_txdy` where state = 0 and cardtype = ? order by id asc limit 1");
       pstmt.setInt(1, cardtype);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         id = rs.getInt("id");
         pstmt = con.prepareStatement("update sanguo_mpcard_12_1_2_3_txdy set sky_id = ?, sub_id = ?, role_id = ?, sub_name = ?, name = ?, state = 1,update_date = now() where id = ?");
         pstmt.setString(1, String.valueOf(skyid));
         pstmt.setInt(2, SanGuoUtil.getSubAreaId());
         pstmt.setInt(3, roleid);
         pstmt.setString(4, Tools.getString_gbk_to_iso(SanGuoUtil.getSubarea_Name()));
         pstmt.setString(5, Tools.getString_gbk_to_iso(name));
         pstmt.setInt(6, id);
         pstmt.executeUpdate();
         return true;
       }
     } catch (Exception e) {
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
 
   public static ArrayList<String[]> getRandChiBiPlayerTop50(int fightid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_chibi_player` where fightid = ? and playerid in( select winer from xiyou_chibi_logs where fightid=?) order by rand()");
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, fightid);
       rs = pstmt.executeQuery();
       int i = 0;
       while (rs.next())
       {
         if (User.loadUserRole(rs.getInt("playerid")).getLvl() >= 45) {
           String[] a = new String[2];
           a[0] = rs.getString("playerid");
           a[1] = Tools.getString_ISO_8859_1_to_gbk(rs.getString("playername"));
           list.add(a);
           i++;
         }
         if (i >= 50)
           break;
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
 
   public static ArrayList<String[]> getRandChiBiPlayerOtherTop50(int fightid, ArrayList<Integer> roleid_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       StringBuffer sb = new StringBuffer();
       int i = 1;
       for (Integer r : roleid_list) {
         if (i < roleid_list.size()) {
           sb.append(r);
           sb.append(",");
         } else {
           sb.append(r);
         }
         i++;
       }
       pstmt = con.prepareStatement("select * from `xiyou_chibi_player` where fightid = ? and playerid not in(" + sb.toString() + ") order by rand() limit ?");
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, 50 - roleid_list.size());
       rs = pstmt.executeQuery();
       while (rs.next()) {
         String[] a = new String[2];
         a[0] = rs.getString("playerid");
         a[1] = Tools.getString_ISO_8859_1_to_gbk(rs.getString("playername"));
         list.add(a);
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
 
   public static ArrayList<String[]> getRandArenaPlayerTop50(int arenaid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_arena_player` where arenaid = ? and playerid in( select winer from xiyou_arena_fight_logs where arenaid=?) order by rand()");
       pstmt.setInt(1, arenaid);
       pstmt.setInt(2, arenaid);
       rs = pstmt.executeQuery();
       int i = 0;
       while (rs.next())
       {
         if (User.loadUserRole(rs.getInt("playerid")).getLvl() >= 45)
         {
           String[] a = new String[2];
           a[0] = rs.getString("playerid");
           a[1] = Tools.getString_ISO_8859_1_to_gbk(rs.getString("playername"));
           list.add(a);
           i++;
           if (i >= 50) break;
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
 
   public static ArrayList<String[]> getRandArenaPlayerOtherTop50(int arenaid, ArrayList<Integer> roleid_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       StringBuffer sb = new StringBuffer();
       int i = 1;
       for (Integer r : roleid_list) {
         if (i < roleid_list.size()) {
           sb.append(r);
           sb.append(",");
         } else {
           sb.append(r);
         }
         i++;
       }
       pstmt = con.prepareStatement("select * from `xiyou_arena_player` where arenaid = ? and playerid not in(" + sb.toString() + ") order by rand() limit ?");
       pstmt.setInt(1, arenaid);
       pstmt.setInt(2, 50 - roleid_list.size());
       rs = pstmt.executeQuery();
       while (rs.next()) {
         String[] a = new String[2];
         a[0] = rs.getString("playerid");
         a[1] = Tools.getString_ISO_8859_1_to_gbk(rs.getString("playername"));
         list.add(a);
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
   public static int deleteSmsLog() {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rtn = -1;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("delete from cln_sms_send where to_days(now())-to_days(creation_date)>7 ");
       rtn = pstmt.executeUpdate();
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
     return rtn;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.SanGuoDAO
 * JD-Core Version:    0.6.2
 */