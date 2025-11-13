 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.Armingsuit;
 import com.game.xiyou.bean.Attachment;
 import com.game.xiyou.bean.Commentary;
 import com.game.xiyou.bean.CommentaryVote;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.CortegeCimelia;
 import com.game.xiyou.bean.HorseBean;
 import com.game.xiyou.bean.HouseBean;
 import com.game.xiyou.bean.HousePractice;
 import com.game.xiyou.bean.JinQuanBean;
 import com.game.xiyou.bean.LoanAccBean;
 import com.game.xiyou.bean.LockRoleBean;
 import com.game.xiyou.bean.MigrationFriendRelation;
 import com.game.xiyou.bean.MigrationMate;
 import com.game.xiyou.bean.MigrationMateMem;
 import com.game.xiyou.bean.MigrationRolePair;
 import com.game.xiyou.bean.MigrationTSRelation;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.Official_Bean;
 import com.game.xiyou.bean.Order_Bean;
 import com.game.xiyou.bean.PawnBargain;
 import com.game.xiyou.bean.PawnBean;
 import com.game.xiyou.bean.PlayerMercenary;
 import com.game.xiyou.bean.Religion_Bean;
 import com.game.xiyou.bean.SHJ_role_list;
 import com.game.xiyou.bean.SmlBean;
 import com.game.xiyou.bean.StallThingBean;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.TalentBean;
 import com.game.xiyou.bean.TitleBean;
 import com.game.xiyou.bean.TrainRcd;
 import com.game.xiyou.bean.TransFormSkillBean;
 import com.game.xiyou.bean.TransformTQBean;
 import com.game.xiyou.bean.UserMission;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.bean.User_Arming_Profile_Bean;
 import com.game.xiyou.bean.VIPUserPrizeState;
 import com.game.xiyou.bean.VipRoleBag;
 import com.game.xiyou.bean.VipRoleGetCortege;
 import com.game.xiyou.bean.VipRoleGetPrize;
 import com.game.xiyou.bean.VipRoleGold;
 import com.game.xiyou.bean.VipRoleLevel;
 import com.game.xiyou.bean.YearBean;
 import com.game.xiyou.bean.shj_prize;
 import com.game.xiyou.logic.HistoryBean;
 import com.game.xiyou.mtk.bean.GuaGuaKa_Info;
 import com.game.xiyou.pay.bean.PayDetail;
 import com.sjgo5.forum.bean.UserBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.io.PrintStream;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.sql.Timestamp;
 import java.util.ArrayList;
 import java.util.Hashtable;
 import java.util.List;
 
 public class MigrationDAO
 {
   private static final String INSERT_USER = "INSERT INTO user(merchant_user,cid,creation_date)values(?,?,now())";
   private static final String SELECT_USER = "SELECT * FROM user WHERE cid = ? AND merchant_user = ?";
   private static final String SELECT_USER_HYTC = "SELECT * FROM user WHERE merchant_user = ?";
   private static final String SELECT_USER_BY_ROLEID = "SELECT A.id, A.user_id, B.merchant_user FROM xiyou_user_role AS A, user AS B WHERE A.id = ? AND A.user_id = B.id";
   private static final String SELECT_USER_BY_ROLEID_HYTC = "SELECT A.id, A.user_id, B.merchant_user,B.cid FROM xiyou_user_role AS A, user AS B WHERE A.id = ? AND A.user_id = B.id";
   private static final String SELECT_USER_ROLE_BY_LASTLOGON = "SELECT * FROM xiyou_user_role WHERE to_days(last_logon) >= to_days(?) ORDER BY id";
   private static final String INSERT_USER_ROLE = "INSERT INTO `xiyou_user_role` (`user_id`,`roletype`,`name`,`header`,`titlename`,`silver`,`gold`,`sex`,`relive_site`,`homeplace`,`exp`,`lvl`,`title`,`hp`,`hp_p`,`mp`,`mp_p`,`ap`,`ap_p`,`sp`,`sp_p`,`df`,`weight`,`cortege`,`spouse`,`default_skill`,`honour`,`corps`,`house`,`showimg`,`showdilog`,`showhelp`,`attpoint`,`pk_flag`,`bag_grid`,`creation_date`, `last_logon`, `act_time_min`,`jl_times`,`default_attack_type`,`default_hp_goods`,`default_mp_goods`,`hyd`,`wb_count`, `lastsysmessid`,`password`,`temppassword`,`password_verify_title`,`password_verify`,`password_time`, `distinction`, `p_pay_count`,`p_role`,`default_skill_1`,`killnum`,`sinew`,`sub_sinew`,`today_fight_c`, `today_use_tld`, `today_goods`, `today_get_sinew`, `mr_t_rid`, `charm`, `new_online_jl`, `modeid`, `arm_id`,`bs_switch`, `bd_silver`, `upgrade_date`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
   private static final String UPDATE_USER_ROLE_HOME = "UPDATE xiyou_user_role SET homeplace = ? WHERE id = ?";
   private static final String SELECT_USER_ALL_ROLE = "SELECT * FROM xiyou_user_role WHERE user_id = ?";
   private static final String SELECT_USER_ROLE_BY_ID = "SELECT * FROM xiyou_user_role WHERE id = ?";
   private static final String INSERT_ROLE_HISTORY_LIST = "INSERT INTO xiyou_user_history(user_id,type,descr,creation_date) values(?,?,?,?)";
   private static final String SELECT_ROLE_HISTORY_LIST = "SELECT * FROM xiyou_user_history where user_id = ?";
   public static final String INSERT_ROLE_TRANSFORM_SKILL_LIST = "INSERT INTO xiyou_transform_role_skill(roleid, skillid, skillname, roletype, proficiency, prop_point, creation_date) VALUES(?,?,?,?,?,?,?)";
   public static final String SELECT_ROLE_TRANSFORM_SKILL_LIST = "SELECT * FROM xiyou_transform_role_skill WHERE roleid = ?";
   public static final String INSERT_ROLE_HOUSE_PRACTICE = "INSERT INTO xiyou_house_skill(user_id, house_level, level, count, state, last_time, creation_date) VALUES(?,?,?,?,?,?,?)";
   public static final String SELECT_ROLE_HOUSE_PRACTICE = "SELECT * FROM xiyou_house_skill WHERE user_id = ? AND state = 1";
   private static final String INSERT_ROLE_SKILL = "INSERT INTO xiyou_role_skill(roleid,skillid,effecttype,lvl,proficiency,creation_date)VALUES(?,?,?,?,?,?)";
   private static final String INSERT_ARMING_INFO = "INSERT INTO `xiyou_arming` (`class_id`,`n_qx`,`n_jl`,`n_ll`,`n_mj`,`n_level`,`k_wl`,`k_xi`,`k_feng`,`k_luan`,`k_wei`,`k_fa`,`k_yao`,`k_du`,`k_ll`,`ap`,`df`,`hp`,`mp`,`sp`,`a_qx`,`a_jl`,`a_ll`,`a_mj`,`r_mz`,`r_lj`,`r_bj`,`r_fj`,`r_zm`,`r_mf`,`r_fz`,`r_hb`,`type_id`,`base_id`,`xq_1`,`xq_2`,`xq_3`,`c_user`,`creation_date`,k_ss,wood,is_bd) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
   private static final String INSERT_ROLE_ARMING = "INSERT INTO xiyou_user_arming (user_id, arming_id, state, creation_date, weight) VALUES (?,?,?,?,?)";
   private static final String SELECT_ROLE_ARMING = "SELECT a.*,b.* FROM xiyou_user_arming AS a, xiyou_arming AS b WHERE a.user_id = ? AND a.arming_id = b.id";
   private static final String INSERT_ROLE_ARMING_PROFILE = "INSERT INTO xiyou_user_arming_profile (user_id) VALUES (?)";
   private static final String UPDATE_ROLE_ARMING_PROFILE_HEAD = "UPDATE xiyou_user_arming_profile SET head = ? WHERE user_id = ?";
   private static final String UPDATE_ROLE_ARMING_PROFILE_NECK = "UPDATE xiyou_user_arming_profile SET neck = ? WHERE user_id = ?";
   private static final String UPDATE_ROLE_ARMING_PROFILE_LEFT_HAND = "UPDATE xiyou_user_arming_profile SET left_hand = ? WHERE user_id = ?";
   private static final String UPDATE_ROLE_ARMING_PROFILE_RIGHT_HAND = "UPDATE xiyou_user_arming_profile SET right_hand = ? WHERE user_id = ?";
   private static final String UPDATE_ROLE_ARMING_PROFILE_BODY = "UPDATE xiyou_user_arming_profile SET body = ? WHERE user_id = ?";
   private static final String UPDATE_ROLE_ARMING_PROFILE_FOOT = "UPDATE xiyou_user_arming_profile SET foot = ? WHERE user_id = ?";
   private static final String SELECT_ROLE_ARMING_PROFILE = "SELECT * FROM xiyou_user_arming_profile WHERE user_id = ?";
   private static final String INSERT_CORTEGE_ARMING_LIST = "INSERT INTO xiyou_cortege_arming (arming_id, cid, loc_id, state, creation_date) VALUES (?,?,?,?,?)";
   private static final String INSERT_ROLE_STONE = "INSERT INTO xiyou_user_stone (s_id,user_id,state,creation_date)VALUES(?,?,1,now())";
   private static final String INSERT_STONE = "INSERT INTO xiyou_stone (type,k_type,level,creation_date)VALUES(?,?,?,now())";
   private static final String INSERT_ROLE_GOODS = "INSERT INTO xiyou_user_goods(user_id,typeid,goodsid,num,state,bd_num)VALUES(?,?,?,?,?,?)";
   private static final String SELECT_ROLE_GOODS = "SELECT * FROM xiyou_user_goods WHERE user_id = ?";
   private static final String SELECT_ROLE_HORSE = "SELECT * FROM xiyou_player_horse WHERE role_id = ?";
   private static final String INSERT_ROLE_HORSE = "INSERT INTO `xiyou_player_horse`(role_id,exp,lvl,hp_p,mp_p,ap_p,sp_p,state,horse_type,czl,creation_date,transform)VALUES(?,?,?,?,?,?,?,?,?,?,?,?)";
   private static final String INSERT_ROLE_INN_GOODS = "INSERT INTO xiyou_inn_user_goods(user_id,goods_id,count,bd_count)VALUES(?,?,?,?)";
   private static final String SELECT_ROLE_INN_GOODS = "SELECT * FROM xiyou_inn_user_goods WHERE user_id = ?";
   private static final String INSERT_ROLE_CORTEGE = "INSERT INTO `xiyou_player_cortege` (`role_id`,`npc_id`,`roletype`,`name`,`lvl`,`exp`,`zcd`,`mqd`,`attpoint`,`hp_ini`,`mp_ini`,`ap_ini`,`sp_ini`,`hp_p`,`mp_p`,`ap_p`,`sp_p`,`hp`,`mp`,`czl`,`czl_ini`,`state`,`creation_date`,`pos`,`default_attack_type`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
   private static final String SELECT_ROLE_CORTEGE = "SELECT * FROM xiyou_player_cortege WHERE role_id = ?";
   private static final String INSERT_CORTEGE_SKILL = "INSERT INTO xiyou_cortege_skill(cortegeid,skillid,type,lvl,effecttype,proficiency,creation_date)VALUES(?,?,?,?,?,?,?)";
   private static final String SELECT_CORTEGE_SKILL = "SELECT * FROM xiyou_cortege_skill WHERE cortegeid = ?";
   private static final String INSERT_CORTEGE_CIMELIA = "INSERT INTO xiyou_cortege_cimelia(loc_id,cortege_id,book_id,current_chapter,limit_chapter,current_value,limit_value)VALUES(?,?,?,?,?,?,?)";
   private static final String SELECT_CORTEGE_CIMELIA = "SELECT * FROM xiyou_cortege_cimelia WHERE cortege_id = ?";
   public static final String INSERT_CORTEGE_TRANSFORM_SKILL_LIST = "INSERT INTO xiyou_transform_cortege_skill(cortegeid, cortegename, skillid, skillname, roletype, proficiency, prop_point, creation_date) VALUES(?,?,?,?,?,?,?,?)";
   public static final String SELECT_CORTEGE_TRANSFORM_SKILL_LIST = "SELECT * FROM xiyou_transform_cortege_skill WHERE cortegeid = ?";
   public static final String INSERT_CORTEGE_HOUSE_PRACTICE = "INSERT INTO xiyou_house_ywt(user_id, house_level, level, count, state, time, c_id, creation_date) VALUES(?,?,?,?,?,?,?,?)";
   public static final String SELECT_CORTEGE_HOUSE_PRACTICE = "SELECT * FROM xiyou_house_ywt WHERE c_id = ?";
   private static final String SELECT_OFFICIAL = "SELECT * FROM xiyou_official_info WHERE user_id = ?";
   private static final String INSERT_OFFICIAL = "INSERT INTO xiyou_official_info(user_id,site_id,official,exploit,parent,state,c_count,creation_date)VALUES(?,?,?,?,?,?,?,now())";
   private static final String INSERT_ROLE_HOUSE = "INSERT INTO xiyou_house(city_id,level,usetime,status,user_id,creation_date)VALUES(?,?,?,?,?,now())";
   private static final String SELECT_ROLE_HOUSE = "SELECT * FROM xiyou_house where user_id = ?";
   private static final String INSERT_COMMENTARY = "INSERT INTO xiyou_user_commentary(role_id,commentary,hot)VALUES(?,?,?)";
   private static final String SELECT_COMMENTARY_LIST = "SELECT * FROM xiyou_user_commentary";
   private static final String INSERT_COMMENTARY_VOTE_LIST = "INSERT INTO xiyou_user_commentary_vote(id,role_id)VALUES(?,?)";
   private static final String SELECT_COMMENTARY_VOTE_LIST = "SELECT * FROM xiyou_user_commentary_vote where id = ?";
   private static final String INSERT_ROLE_PAIR = "INSERT INTO xiyou_migration_role_pair(local_role_id, target_role_id)VALUES(?,?)";
   private static final String SELECT_ROLE_PAIR_LIST = "SELECT * FROM xiyou_migration_role_pair";
   private static final String INSERT_FRIEND_RELATION = "INSERT INTO xiyou_user_friend(user_id, friend_id, hyd, state, creation_date)VALUES(?,?,?,?,?)";
   private static final String SELECT_FRIEND_RELATION_LIST = "SELECT * FROM xiyou_user_friend WHERE state = 1 and user_id = ?";
   private static final String UPDATE_ROLE_SPOUSE_MR = "UPDATE xiyou_user_role SET spouse = ?,mr_t_rid = ? WHERE id = ?";
   private static final String UPDATE_ROLE_MR_T_RID = "UPDATE xiyou_user_role SET mr_t_rid = ? WHERE id = ?";
   private static final String INSERT_TS_RELATION = "INSERT INTO xiyou_shitu(user_id, t_user_id, state, creation_date)VALUES(?,?,?,?)";
   private static final String SELECT_TS_RELATION_LIST = "SELECT * FROM xiyou_shitu WHERE state >= 0";
   private static final String INSERT_SML = "INSERT INTO xiyou_shitu_sml(t_rid, exp, s1, s2, s3, s4, s5)VALUES(?,?,?,?,?,?,?)";
   private static final String SELECT_SML = "SELECT * FROM xiyou_shitu_sml";
   private static final String INSERT_SML_ADD_LOG = "INSERT INTO xiyou_shitu_sml_add_logs(rid, exp, s1, s2, s3, s4, s5, creation_date)VALUES(?,?,?,?,?,?,?,?)";
   private static final String SELECT_SML_ADD_LOG = "SELECT * FROM xiyou_shitu_sml_add_logs";
   private static final String INSERT_SML_LOG = "INSERT INTO xiyou_shitu_sml_logs(rid, t_rid, exp, s1, s2, s3, s4, s5, creation_date)VALUES(?,?,?,?,?,?,?,?,?)";
   private static final String SELECT_SML_LOG = "SELECT * FROM xiyou_shitu_sml_logs";
   private static final String INSERT_MATE_LIST = "INSERT INTO xiyou_mate(creator_id, site, state, name, creation_date,use_goods_type)VALUES(?,?,?,?,?,?)";
   private static final String SELECT_MATE_LIST = "SELECT * FROM xiyou_mate";
   private static final String INSERT_MATE_MEM_LIST = "INSERT INTO xiyou_mate_mem(user_id, mate_id)VALUES(?,?)";
   private static final String SELECT_MATE_MEM_LIST = "SELECT * FROM xiyou_mate_mem WHERE mate_id = ?";
   private static final String INSERT_RELIGION = "INSERT INTO xiyou_religion (user_id, name, credit, descr, state, level, kang1, kang2, money, mem_count, set_kang1, set_kang2, forum_id, hyd, min_lvl, creation_date)values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now())";
   private static final String SELECT_RELIGION_BY_NAME = "SELECT * FROM xiyou_religion WHERE name = ?";
   private static final String SELECT_RELIGION_LIST = "SELECT * FROM xiyou_religion WHERE state = 2";
   private static final String INSERT_RELIGION_MEM = "INSERT INTO xiyou_religion_member(user_id, r_id, status, state, present, creation_date, district, act_time, r_money, kang1, kang2)VALUES(?,?,?,?,?,NOW(),?,NOW(),?,?,?)";
   private static final String SELECT_RELIGION_MEM_LIST = "SELECT * FROM xiyou_religion_member WHERE r_id = ?";
   private static final String SELECT_MAIL_ATTACHMENT = "SELECT B.from_uid, B.to_uid, A.mail_id, A.thing_type, A.thing_id, A.num, A.money, A.state FROM `xiyou_mail_attachment` AS A, `xiyou_mail` AS B WHERE A.mail_id = B.id AND A.state = 0;";
   private static final String INSERT_ROLE_BANK_SLIVER_ACCOUNT = "INSERT INTO xiyou_bank_account(user_id, balance, update_time) VALUES(?, ?, NOW())";
   private static final String INSERT_ROLE_BANK_GOLD_ACCOUNT = "INSERT INTO xiyou_bank_account_gold(user_id, gold, update_time) VALUES(?, ?, NOW())";
   private static final String INSERT_ROLE_LOAN = "INSERT INTO xiyou_user_loan(role_id, credit, loan, creation_date) VALUES(?, ?, ?, ?)";
   private static final String SELECT_ROLE_LOAN = "SELECT * FROM xiyou_user_loan";
   private static final String INSERT_LOCK = "INSERT INTO xiyou_user_lock VALUES(?,?,?)";
   private static final String INSERT_BARRACK_XL_USER_LIST = "INSERT INTO xiyou_barrack_xl (user_id, lvl, count, state, last_time, exp, creation_date, update_time)VALUES(?,?,?,?,?,?,?,?)";
   private static final String SELECT_BARRACK_XL_USER_LIST = "SELECT * FROM `xiyou_barrack_xl` WHERE state=1";
   private static final String INSERT_PLAYER_MERCENARY_LIST = "INSERT INTO xiyou_player_mercenary(role_id, npc_id, state, creation_date, expire_date)VALUES(?,?,?,?,?)";
   private static final String SELECT_PLAYER_MERCENARY_LIST = "SELECT * FROM xiyou_player_mercenary";
   private static final String INSERT_PLAYER_MISSION_LIST = "INSERT INTO user_mission_state(user_id, npc_id, mission_id, mission_state)VALUES(?,?,?,?)";
   private static final String SELECT_PLAYER_MISSION_LIST = "SELECT * FROM user_mission_state";
   private static final String SELECT_PLAYER_MISSION_LIST_BY_UID = "SELECT * FROM user_mission_state where user_id = ?";
   private static final String SELECT_PAWN_BARGAIN = "SELECT * FROM xiyou_user_pawn_bargain WHERE state=0";
   private static final String SELECT_PAWN_LIST = "SELECT * FROM xiyou_user_pawn WHERE state=1";
   private static final String SELECT_STALL_GOODS_LIST = "SELECT * FROM xiyou_user_stall_things";
   private static final String INSERT_PAY_LOG_LIST = "INSERT INTO xiyou_pay(userid, money, rmb, paytype, trxid, cardnum, cardpassword, userphone, state, display, creation_date, cid, name,main_userid)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
   private static final String INSERT_PAY_LOG_LIST_YDMM = "INSERT INTO xiyou_pay(userid, money, rmb, paytype, trxid, cardnum, cardpassword, userphone, state, display, creation_date, cid, name)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";
   private static final String INSERT_PAY_LOG_LIST_SKY = "INSERT INTO xiyou_pay(userid, money, rmb, paytype, trxid, cardnum, cardpassword, userphone, state, display, creation_date, cid, name)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)";
   private static final String SELECT_PAY_LOG_LIST = "SELECT * FROM xiyou_pay where userid = ? and state = 1";
   private static final String INSERT_BUY_GOLD_ORDER_LIST = "INSERT INTO xiyou_gold_order_buy (user_id, count, price, creation_date, state, cj_count) VALUES(?,?,?,?,?,?)";
   private static final String SELECT_BUY_GOLD_ORDER_LIST = "SELECT * FROM xiyou_gold_order_buy WHERE state < 2";
   private static final String INSERT_SELL_GOLD_ORDER_LIST = "INSERT INTO xiyou_gold_order_sell (user_id, count, price, creation_date, state, cj_count) VALUES(?,?,?,?,?,?)";
   private static final String SELECT_SELL_GOLD_ORDER_LIST = "SELECT * FROM xiyou_gold_order_sell WHERE state < 2";
   private static final String INSERT_ROLE_TITLE_LIST = "INSERT INTO xiyou_user_title (title_id, titlename, titletype, titlecatalog, status, user_id, creation_date) VALUES(?,?,?,?,?,?,?)";
   private static final String SELECT_ROLE_TITLE_LIST = "SELECT * FROM xiyou_user_title where user_id = ?";
   private static final String INSERT_ROLE_ARMING_SUIT = "INSERT INTO xiyou_user_already_have_arming_suit(roleid, head, neck, left_hand, right_hand, body, foot, level) VALUES(?,?,?,?,?,?,?,?)";
   public static String INSERT_USE_TRANSFORM_TQ = "insert into xiyou_user_transform_tq(roleid,zztimes,lastexp,lastlvl,nowexp,nowlvl,gold,state,creation_date,success_date) values(?,?,?,?,?,?,?,?,?,?)";
   public static String SELECT_USER_TRANSFORM_TQ_LIST = "select * from xiyou_user_transform_tq where roleid= ? order by roleid";
 
   public static int insertUser(String conStr, int channel_id, String channel_user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO user(merchant_user,cid,creation_date)values(?,?,now())");
       pstmt.setString(1, channel_user_id);
       pstmt.setInt(2, channel_id);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return 1;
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
     return 0;
   }
 
   public static boolean searchRoleName(String conStr, String name) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("SELECT id FROM xiyou_user_role where name = '" + Tools.getString_gbk_to_iso(name) + "'");
       rs = pstmt.executeQuery();
       if (rs.next())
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
 
   public static UserBean getUser(String conStr, int channel_id, String channel_user_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserBean ub = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("SELECT * FROM user WHERE cid = ? AND merchant_user = ?");
       pstmt.setInt(1, channel_id);
       pstmt.setString(2, channel_user_id);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         ub = new UserBean();
         ub.setId(rs.getInt("id"));
         ub.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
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
         ub.setInfo(Tools.getString_ISO_8859_1_to_gbk(rs.getString("intro")));
         ub.setLast_action(rs.getString("last_loggon"));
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
       }
       catch (Exception localException6) {
       }
     }
     return ub;
   }
 
   public static UserBean getUser_HYTC(String conStr, int channel_id, String channel_user_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserBean ub = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("SELECT * FROM user WHERE merchant_user = ?");
       pstmt.setString(1, channel_user_id);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         ub = new UserBean();
         ub.setId(rs.getInt("id"));
         ub.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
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
         ub.setInfo(Tools.getString_ISO_8859_1_to_gbk(rs.getString("intro")));
         ub.setLast_action(rs.getString("last_loggon"));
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
       }
       catch (Exception localException6) {
       }
     }
     return ub;
   }
 
   public static UserBean getUser(String conStr, int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserBean ub = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("SELECT A.id, A.user_id, B.merchant_user FROM xiyou_user_role AS A, user AS B WHERE A.id = ? AND A.user_id = B.id");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         ub = new UserBean();
         ub.setId(rs.getInt("user_id"));
         ub.setMerchant_user(rs.getString("merchant_user"));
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
       }
       catch (Exception localException6) {
       }
     }
     return ub;
   }
 
   public static UserBean getUser_HYTC(String conStr, int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserBean ub = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("SELECT A.id, A.user_id, B.merchant_user,B.cid FROM xiyou_user_role AS A, user AS B WHERE A.id = ? AND A.user_id = B.id");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         ub = new UserBean();
         ub.setId(rs.getInt("user_id"));
         ub.setMerchant_user(rs.getString("merchant_user"));
         ub.setV1(rs.getInt("cid"));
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
       }
       catch (Exception localException6) {
       }
     }
     return ub;
   }
 
   public static int insertUserRole(String conStr, int user_id, UserRole role) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO `xiyou_user_role` (`user_id`,`roletype`,`name`,`header`,`titlename`,`silver`,`gold`,`sex`,`relive_site`,`homeplace`,`exp`,`lvl`,`title`,`hp`,`hp_p`,`mp`,`mp_p`,`ap`,`ap_p`,`sp`,`sp_p`,`df`,`weight`,`cortege`,`spouse`,`default_skill`,`honour`,`corps`,`house`,`showimg`,`showdilog`,`showhelp`,`attpoint`,`pk_flag`,`bag_grid`,`creation_date`, `last_logon`, `act_time_min`,`jl_times`,`default_attack_type`,`default_hp_goods`,`default_mp_goods`,`hyd`,`wb_count`, `lastsysmessid`,`password`,`temppassword`,`password_verify_title`,`password_verify`,`password_time`, `distinction`, `p_pay_count`,`p_role`,`default_skill_1`,`killnum`,`sinew`,`sub_sinew`,`today_fight_c`, `today_use_tld`, `today_goods`, `today_get_sinew`, `mr_t_rid`, `charm`, `new_online_jl`, `modeid`, `arm_id`,`bs_switch`, `bd_silver`, `upgrade_date`,`today_use_swtld`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
 
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, role.getRoletype());
       pstmt.setString(3, Tools.getString_gbk_to_iso(role.getName()));
       pstmt.setInt(4, role.getHeader());
       pstmt.setString(5, Tools.getString_gbk_to_iso(role.getTitleName()));
 
       pstmt.setInt(6, role.getSilver());
       pstmt.setInt(7, role.getGold());
       pstmt.setInt(8, role.getSex());
       pstmt.setInt(9, role.getRelive_site());
       pstmt.setInt(10, role.getHomeplace());
 
       pstmt.setInt(11, role.getExp());
       pstmt.setInt(12, role.getLvl());
       pstmt.setInt(13, role.getTitle());
 
       pstmt.setInt(14, role.getHp());
       pstmt.setInt(15, role.getHp_p());
       pstmt.setInt(16, role.getMp());
       pstmt.setInt(17, role.getMp_p());
       pstmt.setInt(18, 0);
       pstmt.setInt(19, role.getAp_p());
       pstmt.setInt(20, 0);
       pstmt.setInt(21, role.getSp_p());
 
       pstmt.setInt(22, 0);
       pstmt.setInt(23, role.getWeight());
       pstmt.setInt(24, role.getCortege());
       pstmt.setInt(25, role.getSpouse());
 
       pstmt.setInt(26, role.getDefault_skill());
       pstmt.setInt(27, role.getHonour());
       pstmt.setInt(28, role.getCorps());
       pstmt.setInt(29, role.getHouse());
       pstmt.setInt(30, role.getShowimg());
 
       pstmt.setInt(31, role.getShowdilog());
       pstmt.setInt(32, 0);
       pstmt.setInt(33, role.getAttpoint());
       pstmt.setInt(34, role.getPk_flag());
       pstmt.setInt(35, role.getBag_grid());
 
       pstmt.setString(36, role.getCreation_date());
       pstmt.setString(37, role.getLast_logon());
       pstmt.setInt(38, role.getAct_time_min());
       pstmt.setInt(39, role.getJl_times());
       pstmt.setInt(40, role.getDefault_attack_type());
 
       pstmt.setInt(41, role.getDefault_hp_goods());
       pstmt.setInt(42, role.getDefault_mp_goods());
       pstmt.setInt(43, role.getHyd());
       pstmt.setInt(44, role.getWb_count());
       pstmt.setInt(45, 0);
 
       pstmt.setString(46, role.getPassword());
       pstmt.setString(47, role.getTemppassword());
       pstmt.setString(48, Tools.getString_gbk_to_iso(role.getPassword_verify_title()));
       pstmt.setString(49, Tools.getString_gbk_to_iso(role.getPassword_verify()));
       pstmt.setString(50, role.getPassword_time());
       pstmt.setInt(51, role.getDistinction());
       pstmt.setInt(52, role.getP_pay_count());
 
       pstmt.setInt(53, role.getP_role_id());
       pstmt.setInt(54, role.getDefault_skill_1());
       pstmt.setInt(55, role.getKillnum());
       pstmt.setInt(56, role.getSinew());
       pstmt.setInt(57, role.getSub_sinew());
 
       pstmt.setInt(58, role.getToday_fight_c());
       pstmt.setInt(59, role.getToday_use_tld());
       pstmt.setInt(60, role.getToday_goods());
       pstmt.setInt(61, role.getToday_get_sinew());
       pstmt.setInt(62, role.getMr_t_rid());
 
       pstmt.setInt(63, role.getCharm());
       pstmt.setInt(64, role.getNew_online_jl());
       pstmt.setInt(65, role.getModeid());
       pstmt.setInt(66, role.getArm_id());
 
       pstmt.setInt(67, role.getBs_switch());
       pstmt.setInt(68, role.getBd_silver());
       pstmt.setString(69, role.getUpgrade_date());
       pstmt.setInt(70, role.getToday_use_swtld());
 
       pstmt.executeUpdate();
 
       pstmt = con.prepareStatement("SELECT LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next())
         id = rs.getInt(1);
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
       }
       catch (Exception localException6) {
       }
     }
     return id;
   }
 
   public static boolean updateRoleHomeplace(String dbname, int target_role_id, int homeplace) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(dbname);
       pstmt = con.prepareStatement("UPDATE xiyou_user_role SET homeplace = ? WHERE id = ?");
       pstmt.setInt(1, homeplace);
       pstmt.setInt(2, target_role_id);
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
 
   public static ArrayList<UserRole> getUserAllRole(String conStr, int user_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_user_role WHERE user_id = ?");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserRole bean = new UserRole();
 
         bean.setId(rs.getInt("id"));
         bean.setUserid(rs.getInt("user_id"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setHeader(rs.getInt("header"));
 
         bean.setTitleName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("titlename")));
         bean.setSilver(rs.getInt("sliver"));
         bean.setGold(rs.getInt("gold"));
         bean.setSex(rs.getInt("sex"));
         bean.setRelive_site(rs.getInt("relive_site"));
 
         bean.setHomeplace(rs.getInt("homeplace"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setTitle(rs.getInt("title"));
         bean.setHp(rs.getInt("hp"));
 
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp(rs.getInt("mp"));
         bean.setMp_p(rs.getInt("mp_p"));
 
         bean.setAp_p(rs.getInt("ap_p"));
 
         bean.setSp_p(rs.getInt("sp_p"));
 
         bean.setWeight(rs.getInt("weight"));
         bean.setCortege(rs.getInt("cortege"));
 
         bean.setSpouse(rs.getInt("spouse"));
         bean.setDefault_skill(rs.getInt("default_skill"));
         bean.setHonour(rs.getInt("honour"));
         bean.setCorps(rs.getInt("corps"));
         bean.setHouse(rs.getInt("house"));
 
         bean.setShowimg(rs.getInt("showimg"));
         bean.setShowdilog(rs.getInt("showDilog"));
 
         bean.setAttpoint(rs.getInt("attpoint"));
         bean.setPk_flag(rs.getInt("pk_flag"));
 
         bean.setBag_grid(rs.getInt("bag_grid"));
         bean.setCreation_date_t(rs.getDate("creation_date"));
         bean.setLast_logon(rs.getDate("last_logon").toString());
         bean.setAct_time_min(rs.getInt("act_time_min"));
         bean.setJl_times(rs.getInt("jl_times"));
 
         bean.setDefault_attack_type(rs.getInt("default_attack_type"));
         bean.setDefault_hp_goods(rs.getInt("default_hp_goods"));
         bean.setDefault_mp_goods(rs.getInt("default_mp_goods"));
         bean.setHyd(rs.getInt("hyd"));
         bean.setWb_count(rs.getInt("wb_count"));
 
         bean.setPassword(Tools.getString_ISO_8859_1_to_gbk(rs.getString("password")));
         bean.setTemppassword(Tools.getString_ISO_8859_1_to_gbk(rs.getString("temppassword")));
         bean.setPassword_time(rs.getDate("password_time").toString());
         bean.setDistinction(rs.getInt("distinction"));
 
         bean.setP_pay_count(rs.getInt("p_pay_count"));
         bean.setP_role_id(rs.getInt("p_role"));
         bean.setDefault_skill_1(rs.getInt("default_skill_1"));
         bean.setKillnum(rs.getInt("killnum"));
         bean.setSinew(rs.getInt("sinew"));
 
         bean.setSub_sinew(rs.getInt("sub_sinew"));
         bean.setToday_fight_c(rs.getInt("today_fight_c"));
         bean.setToday_use_tld(rs.getInt("today_use_tld"));
		 bean.setToday_use_swtld(rs.getInt("today_use_swtld"));
         bean.setToday_goods(rs.getInt("today_goods"));
         bean.setToday_get_sinew(rs.getInt("today_get_sinew"));
 
         bean.setMr_t_rid(rs.getInt("mr_t_rid"));
         bean.setCharm(rs.getInt("charm"));
         bean.setNew_online_jl(rs.getInt("new_online_jl"));
 
         bean.setModeid(rs.getInt("modeid"));
         bean.setArm_id(rs.getInt("arm_id"));
 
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
 
   public static List<UserRole> getAllRoleByLastLogon(String date) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     List list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_user_role WHERE to_days(last_logon) >= to_days(?) ORDER BY id");
       pstmt.setString(1, date);
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserRole bean = new UserRole();
         bean.setId(rs.getInt("id"));
         bean.setUserid(rs.getInt("user_id"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setHeader(rs.getInt("header"));
 
         bean.setTitleName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("titlename")));
         bean.setSilver(rs.getInt("silver"));
         bean.setGold(rs.getInt("gold"));
         bean.setSex(rs.getInt("sex"));
         bean.setRelive_site(rs.getInt("relive_site"));
 
         bean.setHomeplace(rs.getInt("homeplace"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setTitle(rs.getInt("title"));
         bean.setHp(rs.getInt("hp"));
 
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp(rs.getInt("mp"));
         bean.setMp_p(rs.getInt("mp_p"));
 
         bean.setAp_p(rs.getInt("ap_p"));
 
         bean.setSp_p(rs.getInt("sp_p"));
 
         bean.setWeight(rs.getInt("weight"));
         bean.setCortege(rs.getInt("cortege"));
 
         bean.setSpouse(rs.getInt("spouse"));
         bean.setDefault_skill(rs.getInt("default_skill"));
         bean.setHonour(rs.getInt("honour"));
         bean.setCorps(rs.getInt("corps"));
         bean.setHouse(rs.getInt("house"));
 
         bean.setShowimg(rs.getInt("showimg"));
         bean.setShowdilog(rs.getInt("showDilog"));
 
         bean.setAttpoint(rs.getInt("attpoint"));
         bean.setPk_flag(rs.getInt("pk_flag"));
 
         bean.setBag_grid(rs.getInt("bag_grid"));
         bean.setCreation_date(rs.getDate("creation_date").toString());
         bean.setLast_logon(rs.getDate("last_logon").toString());
         bean.setAct_time_min(rs.getInt("act_time_min"));
         bean.setJl_times(rs.getInt("jl_times"));
 
         bean.setDefault_attack_type(rs.getInt("default_attack_type"));
         bean.setDefault_hp_goods(rs.getInt("default_hp_goods"));
         bean.setDefault_mp_goods(rs.getInt("default_mp_goods"));
         bean.setHyd(rs.getInt("hyd"));
         bean.setWb_count(rs.getInt("wb_count"));
 
         bean.setPassword(Tools.getString_ISO_8859_1_to_gbk(rs.getString("password")));
         bean.setTemppassword(Tools.getString_ISO_8859_1_to_gbk(rs.getString("temppassword")));
         bean.setPassword_verify_title(Tools.getString_ISO_8859_1_to_gbk(rs.getString("password_verify_title")));
         bean.setPassword_verify(Tools.getString_ISO_8859_1_to_gbk(rs.getString("password_verify")));
         bean.setPassword_time(rs.getDate("password_time").toString());
         bean.setDistinction(rs.getInt("distinction"));
 
         bean.setP_pay_count(rs.getInt("p_pay_count"));
         bean.setP_role_id(rs.getInt("p_role"));
         bean.setDefault_skill_1(rs.getInt("default_skill_1"));
         bean.setKillnum(rs.getInt("killnum"));
         bean.setSinew(rs.getInt("sinew"));
 
         bean.setSub_sinew(rs.getInt("sub_sinew"));
         bean.setToday_fight_c(rs.getInt("today_fight_c"));
         bean.setToday_use_tld(rs.getInt("today_use_tld"));
		 bean.setToday_use_swtld(rs.getInt("today_use_swtld"));
         bean.setToday_goods(rs.getInt("today_goods"));
         bean.setToday_get_sinew(rs.getInt("today_get_sinew"));
 
         bean.setMr_t_rid(rs.getInt("mr_t_rid"));
         bean.setCharm(rs.getInt("charm"));
         bean.setNew_online_jl(rs.getInt("new_online_jl"));
 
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
 
   public static List<Integer> getAllRoleIdByLastLogon(String date) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     List list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT id FROM xiyou_user_role WHERE to_days(last_logon) >= to_days(?) or lvl >= 15 ORDER BY id");
       pstmt.setString(1, date);
 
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
 
   public static UserRole getRoleById(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserRole bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_user_role WHERE id = ?");
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new UserRole();
         bean.setId(rs.getInt("id"));
         bean.setUserid(rs.getInt("user_id"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setHeader(rs.getInt("header"));
 
         bean.setTitleName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("titlename")));
         bean.setSilver(rs.getInt("silver"));
         bean.setGold(rs.getInt("gold"));
         bean.setSex(rs.getInt("sex"));
         bean.setRelive_site(rs.getInt("relive_site"));
 
         bean.setHomeplace(rs.getInt("homeplace"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setTitle(rs.getInt("title"));
         bean.setHp(rs.getInt("hp"));
 
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp(rs.getInt("mp"));
         bean.setMp_p(rs.getInt("mp_p"));
 
         bean.setAp_p(rs.getInt("ap_p"));
 
         bean.setSp_p(rs.getInt("sp_p"));
 
         bean.setWeight(rs.getInt("weight"));
         bean.setCortege(rs.getInt("cortege"));
 
         bean.setSpouse(rs.getInt("spouse"));
         bean.setDefault_skill(rs.getInt("default_skill"));
         bean.setHonour(rs.getInt("honour"));
         bean.setCorps(rs.getInt("corps"));
         bean.setHouse(rs.getInt("house"));
 
         bean.setShowimg(rs.getInt("showimg"));
         bean.setShowdilog(rs.getInt("showDilog"));
 
         bean.setAttpoint(rs.getInt("attpoint"));
         bean.setPk_flag(rs.getInt("pk_flag"));
 
         bean.setBag_grid(rs.getInt("bag_grid"));
         bean.setCreation_date(rs.getDate("creation_date").toString());
         bean.setLast_logon(rs.getDate("last_logon").toString());
         bean.setAct_time_min(rs.getInt("act_time_min"));
         bean.setJl_times(rs.getInt("jl_times"));
 
         bean.setDefault_attack_type(rs.getInt("default_attack_type"));
         bean.setDefault_hp_goods(rs.getInt("default_hp_goods"));
         bean.setDefault_mp_goods(rs.getInt("default_mp_goods"));
         bean.setHyd(rs.getInt("hyd"));
         bean.setWb_count(rs.getInt("wb_count"));
 
         bean.setPassword(Tools.getString_ISO_8859_1_to_gbk(rs.getString("password")));
         bean.setTemppassword(Tools.getString_ISO_8859_1_to_gbk(rs.getString("temppassword")));
         bean.setPassword_verify_title(Tools.getString_ISO_8859_1_to_gbk(rs.getString("password_verify_title")));
         bean.setPassword_verify(Tools.getString_ISO_8859_1_to_gbk(rs.getString("password_verify")));
         bean.setPassword_time(rs.getDate("password_time").toString());
         bean.setDistinction(rs.getInt("distinction"));
 
         bean.setP_pay_count(rs.getInt("p_pay_count"));
         bean.setP_role_id(rs.getInt("p_role"));
         bean.setDefault_skill_1(rs.getInt("default_skill_1"));
         bean.setKillnum(rs.getInt("killnum"));
         bean.setSinew(rs.getInt("sinew"));
 
         bean.setSub_sinew(rs.getInt("sub_sinew"));
         bean.setToday_fight_c(rs.getInt("today_fight_c"));
         bean.setToday_use_tld(rs.getInt("today_use_tld"));
		 bean.setToday_use_swtld(rs.getInt("today_use_swtld"));
         bean.setToday_goods(rs.getInt("today_goods"));
         bean.setToday_get_sinew(rs.getInt("today_get_sinew"));
 
         bean.setMr_t_rid(rs.getInt("mr_t_rid"));
         bean.setCharm(rs.getInt("charm"));
         bean.setNew_online_jl(rs.getInt("new_online_jl"));
         bean.setModeid(rs.getInt("modeid"));
         bean.setArm_id(rs.getInt("arm_id"));
 
         bean.setBd_silver(rs.getInt("bd_silver"));
         bean.setBs_switch(rs.getInt("bs_switch"));
         bean.setUpgrade_date(rs.getDate("upgrade_date").toString());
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
 
   public static boolean insertRoleSkill(String conStr, int role_id, UserSkill user_skill) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_role_skill(roleid,skillid,effecttype,lvl,proficiency,creation_date)VALUES(?,?,?,?,?,?)");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, user_skill.getSkillid());
       pstmt.setInt(3, user_skill.getEffecttype());
       pstmt.setInt(4, user_skill.getGrade());
       pstmt.setInt(5, user_skill.getUseCount());
       pstmt.setString(6, user_skill.getDate());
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
 
   public static int insertStone(String conStr, StoneBean stone) {
     int id = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_stone (type,k_type,level,creation_date)VALUES(?,?,?,now())");
       pstmt.setInt(1, stone.getType());
       pstmt.setInt(2, stone.getK_type());
       pstmt.setInt(3, stone.getRealLevel());
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("select LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next())
         id = rs.getInt(1);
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
       }
       catch (Exception localException6) {
       }
     }
     return id;
   }
 
   public static boolean insertRoleStone(String conStr, int role_id, int s_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_user_stone (s_id,user_id,state,creation_date)VALUES(?,?,1,now())");
       pstmt.setInt(1, s_id);
       pstmt.setInt(2, role_id);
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
 
   public static int insertArmingInfo(String conStr, Arming_Bean arming, int xq_1, int xq_2, int xq_3) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int aid = 0;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO `xiyou_arming` (`class_id`,`n_qx`,`n_jl`,`n_ll`,`n_mj`,`n_level`,`k_wl`,`k_xi`,`k_feng`,`k_luan`,`k_wei`,`k_fa`,`k_yao`,`k_du`,`k_ll`,`ap`,`df`,`hp`,`mp`,`sp`,`a_qx`,`a_jl`,`a_ll`,`a_mj`,`r_mz`,`r_lj`,`r_bj`,`r_fj`,`r_zm`,`r_mf`,`r_fz`,`r_hb`,`type_id`,`base_id`,`xq_1`,`xq_2`,`xq_3`,`c_user`,`creation_date`,k_ss,wood,is_bd) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
 
       pstmt.setInt(1, arming.getClass_id());
       pstmt.setInt(2, arming.getN_qx());
       pstmt.setInt(3, arming.getN_jl());
       pstmt.setInt(4, arming.getN_ll());
       pstmt.setInt(5, arming.getN_mj());
       pstmt.setInt(6, arming.getN_level());
       pstmt.setInt(7, arming.getK_wl());
       pstmt.setInt(8, arming.getK_xi());
 
       pstmt.setInt(9, arming.getK_feng());
       pstmt.setInt(10, arming.getK_luan());
       pstmt.setInt(11, arming.getK_wei());
       pstmt.setInt(12, arming.getK_fa());
       pstmt.setInt(13, arming.getK_yao());
       pstmt.setInt(14, arming.getK_du());
       pstmt.setInt(15, arming.getK_ll());
       pstmt.setInt(16, arming.getAp());
 
       pstmt.setInt(17, arming.getDf());
       pstmt.setInt(18, arming.getHp());
       pstmt.setInt(19, arming.getMp());
       pstmt.setInt(20, arming.getSp());
       pstmt.setInt(21, arming.getA_qx());
       pstmt.setInt(22, arming.getA_jl());
       pstmt.setInt(23, arming.getA_ll());
       pstmt.setInt(24, arming.getA_mj());
       pstmt.setInt(25, arming.getR_mz());
       pstmt.setInt(26, arming.getR_lj());
 
       pstmt.setInt(27, arming.getR_bj());
       pstmt.setInt(28, arming.getR_fj());
       pstmt.setInt(29, arming.getR_zm());
       pstmt.setInt(30, arming.getR_mf());
       pstmt.setInt(31, arming.getR_fz());
       pstmt.setInt(32, arming.getR_hb());
       pstmt.setInt(33, arming.getType());
       pstmt.setInt(34, arming.getBase_id());
 
       pstmt.setInt(35, xq_1);
       pstmt.setInt(36, xq_2);
       pstmt.setInt(37, xq_3);
       pstmt.setInt(38, 0);
       pstmt.setString(39, arming.getCreateDate());
       pstmt.setInt(40, arming.getK_ss());
       pstmt.setInt(41, arming.getWood());
 
       pstmt.setInt(42, arming.getBd_arming());
       pstmt.executeUpdate();
 
       pstmt = con.prepareStatement("select LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next())
         aid = rs.getInt(1);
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
     return aid;
   }
 
   public static int insertRoleArming(String conStr, Arming_Bean arming) {
     int iRet = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_user_arming (user_id, arming_id, state, creation_date, weight) VALUES (?,?,?,?,?)");
       pstmt.setInt(1, arming.getUser_id());
       pstmt.setInt(2, arming.getId());
       pstmt.setInt(3, arming.getState());
       java.sql.Date date = new java.sql.Date(arming.getCreation_date().getTime());
       pstmt.setDate(4, date);
       pstmt.setInt(5, arming.getWeight());
 
       iRet = pstmt.executeUpdate();
       if (iRet <= 0)
         return iRet;
     }
     catch (Exception e)
     {
       int i;
       e.printStackTrace();
       return iRet;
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
     catch (Exception localException8)
     {
     }
     return iRet;
   }
 
   public static ArrayList<Arming_Bean> getRoleArmingList(int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT a.*,b.* FROM xiyou_user_arming AS a, xiyou_arming AS b WHERE a.user_id = ? AND a.arming_id = b.id");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
         bean.setUser_id(role_id);
         bean.setId(rs.getInt("id"));
         bean.setState(rs.getInt("state"));
 
         bean.setClass_id(rs.getInt("class_id"));
         bean.setN_qx(rs.getInt("n_qx"));
         bean.setN_jl(rs.getInt("n_jl"));
         bean.setN_ll(rs.getInt("n_ll"));
         bean.setN_mj(rs.getInt("n_mj"));
         bean.setN_level(rs.getInt("n_level"));
 
         bean.setK_wl(rs.getInt("k_wl"));
         bean.setK_xi(rs.getInt("k_xi"));
         bean.setK_feng(rs.getInt("k_feng"));
         bean.setK_luan(rs.getInt("k_luan"));
         bean.setK_wei(rs.getInt("k_wei"));
         bean.setK_fa(rs.getInt("k_fa"));
         bean.setK_yao(rs.getInt("k_yao"));
         bean.setK_du(rs.getInt("k_du"));
         bean.setK_ll(rs.getInt("k_ll"));
         bean.setK_ss(rs.getInt("k_ss"));
 
         bean.setAp(rs.getInt("ap"));
         bean.setDf(rs.getInt("df"));
         bean.setHp(rs.getInt("hp"));
         bean.setMp(rs.getInt("mp"));
         bean.setSp(rs.getInt("sp"));
 
         bean.setA_qx(rs.getInt("a_qx"));
         bean.setA_jl(rs.getInt("a_jl"));
         bean.setA_ll(rs.getInt("a_ll"));
         bean.setA_mj(rs.getInt("a_mj"));
 
         bean.setR_mz(rs.getInt("r_mz"));
 
         bean.setR_lj(rs.getInt("r_lj"));
         bean.setR_bj(rs.getInt("r_bj"));
         bean.setR_fj(rs.getInt("r_fj"));
 
         bean.setR_zm(rs.getInt("r_zm"));
         bean.setR_mf(rs.getInt("r_mf"));
         bean.setR_fz(rs.getInt("r_fz"));
         bean.setR_hb(rs.getInt("r_hb"));
 
         bean.setType(rs.getInt("type_id"));
         bean.setBase_id(rs.getInt("base_id"));
 
         bean.setXq_1(rs.getInt("xq_1"));
         bean.setXq_2(rs.getInt("xq_2"));
         bean.setXq_3(rs.getInt("xq_3"));
 
         bean.setC_user(rs.getInt("c_user"));
         java.util.Date date = new java.util.Date(rs.getTimestamp("creation_date").getTime());
         bean.setCreation_date(date);
         bean.setWeight(rs.getInt("weight"));
         bean.setWood(rs.getInt("wood"));
 
         bean.setBd_arming(rs.getInt("is_bd"));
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
 
   public static boolean insertRoleGoods(String dbname, int role_id, MyGoodsBean good) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(dbname);
       pstmt = con.prepareStatement("INSERT INTO xiyou_user_goods(user_id,typeid,goodsid,num,state,bd_num)VALUES(?,?,?,?,?,?)");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, good.getType());
       pstmt.setInt(3, good.getId());
       pstmt.setInt(4, good.getNum());
       pstmt.setInt(5, good.getState());
       pstmt.setInt(6, good.getBd_num());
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
 
   public static ArrayList<MyGoodsBean> getRoleGoods(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_user_goods WHERE user_id = ?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MyGoodsBean bean = new MyGoodsBean();
         bean.setId(rs.getInt("goodsid"));
         bean.setType(rs.getInt("typeid"));
         bean.setNum(rs.getInt("num"));
         bean.setState(rs.getInt("state"));
         bean.setBd_num(rs.getInt("bd_num"));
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
 
   public static void insertRoleHorse(String conStr, int role_id, HorseBean horse) {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       ps = con.prepareStatement("INSERT INTO `xiyou_player_horse`(role_id,exp,lvl,hp_p,mp_p,ap_p,sp_p,state,horse_type,czl,creation_date,transform)VALUES(?,?,?,?,?,?,?,?,?,?,?,?)");
       ps.setInt(1, role_id);
       ps.setInt(2, horse.getExp());
       ps.setInt(3, horse.getLvl());
       ps.setInt(4, horse.getHp_p());
       ps.setInt(5, horse.getMp_p());
       ps.setInt(6, horse.getAp_p());
       ps.setInt(7, horse.getSp_p());
       ps.setInt(8, horse.getState());
       ps.setInt(9, horse.getHorse_type());
       ps.setFloat(10, horse.getCzl());
       ps.setString(11, horse.getCreation_date());
       ps.setInt(12, horse.getTransform());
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
 
   public static ArrayList<HorseBean> getRoleHorseList(int role_id) {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("SELECT * FROM xiyou_player_horse WHERE role_id = ?");
       ps.setInt(1, role_id);
       rs = ps.executeQuery();
       while (rs.next()) {
         HorseBean bean = new HorseBean();
         bean.setId(rs.getInt("id"));
         bean.setHorse_type(rs.getInt("horse_type"));
         bean.setRole_id(rs.getInt("role_id"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setCzl(rs.getFloat("czl"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setTransform(rs.getInt("transform"));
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
 
   public static boolean insertRoleInnGoods(String conStr, int role_id, MyGoodsBean good) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_inn_user_goods(user_id,goods_id,count,bd_count)VALUES(?,?,?,?)");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, good.getId());
       pstmt.setInt(3, good.getNum());
       pstmt.setInt(4, good.getBd_num());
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
 
   public static ArrayList<MyGoodsBean> getRoleInnGoods(int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_inn_user_goods WHERE user_id = ?");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MyGoodsBean bean = new MyGoodsBean();
         bean.setId(rs.getInt("goods_id"));
         bean.setNum(rs.getInt("count"));
         bean.setBd_num(rs.getInt("bd_count"));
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
 
   public static int insertRoleCortege(String conStr, int role_id, CortegeBean bean) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO `xiyou_player_cortege` (`role_id`,`npc_id`,`roletype`,`name`,`lvl`,`exp`,`zcd`,`mqd`,`attpoint`,`hp_ini`,`mp_ini`,`ap_ini`,`sp_ini`,`hp_p`,`mp_p`,`ap_p`,`sp_p`,`hp`,`mp`,`czl`,`czl_ini`,`state`,`creation_date`,`pos`,`default_attack_type`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, bean.getNpc_id());
       pstmt.setInt(3, bean.getRoletype());
       pstmt.setString(4, Tools.getString_gbk_to_iso(bean.getName()));
       pstmt.setInt(5, bean.getLvl());
       pstmt.setInt(6, bean.getExp());
       pstmt.setInt(7, bean.getZcd());
       pstmt.setInt(8, bean.getMqd());
       pstmt.setInt(9, bean.getAttpoint());
       pstmt.setInt(10, bean.getHp_ini());
       pstmt.setInt(11, bean.getMp_ini());
       pstmt.setInt(12, bean.getAp_ini());
       pstmt.setInt(13, bean.getSp_ini());
       pstmt.setInt(14, bean.getHp_p());
       pstmt.setInt(15, bean.getMp_p());
       pstmt.setInt(16, bean.getAp_p());
       pstmt.setInt(17, bean.getSp_p());
       pstmt.setInt(18, bean.getHp());
       pstmt.setInt(19, bean.getMp());
       pstmt.setFloat(20, bean.getCzl());
       pstmt.setFloat(21, bean.getCzl());
       pstmt.setFloat(22, bean.getState());
       pstmt.setString(23, bean.getCreation_date());
       pstmt.setInt(24, bean.getPos());
       pstmt.setInt(25, bean.getDefault_attack_type());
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
 
   public static ArrayList<CortegeBean> getRoleCortegeList(int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_player_cortege WHERE role_id = ?");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setRoleid(rs.getInt("role_id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setState(rs.getInt("state"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setExp(rs.getInt("exp"));
         bean.setZcd(rs.getInt("zcd"));
         bean.setMqd(rs.getInt("mqd"));
         bean.setAttpoint(rs.getInt("attpoint"));
         bean.setHp_ini(rs.getInt("hp_ini"));
         bean.setAp_ini(rs.getInt("ap_ini"));
         bean.setSp_ini(rs.getInt("sp_ini"));
         bean.setMp_ini(rs.getInt("mp_ini"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp(rs.getInt("hp"));
         bean.setMp(rs.getInt("mp"));
         bean.setCzl(rs.getFloat("czl"));
         bean.setPos(rs.getInt("pos"));
         bean.setDefault_attack_type(rs.getInt("default_attack_type"));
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
 
   public static boolean insertCortegeSkill(String conStr, int cortege_id, UserSkill skill) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_cortege_skill(cortegeid,skillid,type,lvl,effecttype,proficiency,creation_date)VALUES(?,?,?,?,?,?,?)");
       pstmt.setInt(1, cortege_id);
       pstmt.setInt(2, skill.getSkillid());
       pstmt.setInt(3, skill.getTypeid());
       pstmt.setInt(4, skill.getGrade());
       pstmt.setInt(5, skill.getEffecttype());
       pstmt.setInt(6, skill.getUseCount());
       pstmt.setString(7, skill.getDate());
       pstmt.executeUpdate();
     } catch (Exception e) {
       return false;
     } finally {
       try {
         pstmt.close();
       }
       catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static ArrayList<UserSkill> getCortegeSkill(int cortegeid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_cortege_skill WHERE cortegeid = ?");
       pstmt.setInt(1, cortegeid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserSkill bean = new UserSkill();
         bean.setSkillid(rs.getInt("skillid"));
         bean.setEffecttype(rs.getInt("effecttype"));
         bean.setGrade(rs.getInt("lvl"));
         bean.setTypeid(rs.getInt("type"));
         bean.setDate(rs.getString("creation_date"));
         bean.setUseCount(rs.getInt("proficiency"));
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
 
   public static boolean insertCortegeCimelia(String dbname, int cortege_id, CortegeCimelia cimelia) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(dbname);
       pstmt = con.prepareStatement("INSERT INTO xiyou_cortege_cimelia(loc_id,cortege_id,book_id,current_chapter,limit_chapter,current_value,limit_value)VALUES(?,?,?,?,?,?,?)");
       pstmt.setInt(1, cimelia.getLoc_id());
       pstmt.setInt(2, cortege_id);
       pstmt.setInt(3, cimelia.getBook_id());
       pstmt.setInt(4, cimelia.getCurrent_chapter());
       pstmt.setInt(5, cimelia.getLimit_chapter());
       pstmt.setInt(6, cimelia.getCurrent_value());
       pstmt.setInt(7, cimelia.getLimit_value());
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
 
   public static ArrayList<CortegeCimelia> getCortegeBooks(int cortege_id) {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("SELECT * FROM xiyou_cortege_cimelia WHERE cortege_id = ?");
       ps.setInt(1, cortege_id);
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
       return null;
     } finally {
       try {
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
 
   public static boolean insertRoleOfficial(String dbname, int role_id, Official_Bean official) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(dbname);
       pstmt = con.prepareStatement("INSERT INTO xiyou_official_info(user_id,site_id,official,exploit,parent,state,c_count,creation_date)VALUES(?,?,?,?,?,?,?,now())");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, official.getSite_id());
       pstmt.setInt(3, official.getId());
       pstmt.setInt(4, official.getExploit());
       pstmt.setInt(5, official.getParent());
       pstmt.setInt(6, official.getState());
       pstmt.setInt(7, official.getC_count());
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
 
   public static Official_Bean getRoleOfficial(int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Official_Bean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_official_info WHERE user_id = ?");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new Official_Bean();
         bean.setSite_id(rs.getInt("site_id"));
         bean.setOfficial(rs.getInt("official"));
         bean.setExploit(rs.getInt("exploit"));
         bean.setParent(rs.getInt("parent"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getTimestamp("creation_date"));
         bean.setC_count(rs.getInt("c_count"));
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
 
   public static boolean insertRoleHouse(String conStr, int role_id, int site_id, HouseBean role_house) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_house(city_id,level,usetime,status,user_id,creation_date)VALUES(?,?,?,?,?,now())");
       pstmt.setInt(1, role_house.getSiteId());
       pstmt.setInt(2, role_house.getLevel());
       pstmt.setInt(3, role_house.getUsetime());
       pstmt.setInt(4, role_house.getStatus());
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
 
   public static HouseBean getRoleHouse(int role_id) {
     HouseBean hb = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_house where user_id = ?");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         hb = new HouseBean();
         hb.setId(rs.getInt("id"));
         hb.setLevel(rs.getInt("level"));
         hb.setStatus(rs.getInt("status"));
         hb.setSiteId(rs.getInt("city_id"));
         hb.setUsetime(rs.getInt("usetime"));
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
     return hb;
   }
 
   public static void insertFriendRelationList(String conStr, List<MigrationFriendRelation> relation_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_user_friend(user_id, friend_id, hyd, state, creation_date)VALUES(?,?,?,?,?)");
 
       for (MigrationFriendRelation relation : relation_list)
         if ((relation.getRole_id() != 0) && (relation.getFriend_id() != 0))
         {
           try
           {
             pstmt.setInt(1, relation.getRole_id());
             pstmt.setInt(2, relation.getFriend_id());
             pstmt.setInt(3, relation.getHyd());
             pstmt.setInt(4, relation.getState());
 
             java.sql.Date d = new java.sql.Date(relation.getCreation_date());
             pstmt.setDate(5, d);
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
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
 
   public static List<MigrationFriendRelation> getFriendRelationList(int role_id) {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List relation_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_user_friend WHERE state = 1 and user_id = ?");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         MigrationFriendRelation relation = new MigrationFriendRelation();
         relation.setRole_id(rs.getInt("user_id"));
         relation.setFriend_id(rs.getInt("friend_id"));
         relation.setHyd(rs.getInt("hyd"));
         relation.setState(rs.getInt("state"));
         relation.setCreation_date(rs.getTimestamp("creation_date").getTime());
 
         relation_list.add(relation);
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
       }
       catch (Exception localException6) {
       }
     }
     return relation_list;
   }
 
   public static void insertTSRelationList(String conStr, List<MigrationTSRelation> relation_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_shitu(user_id, t_user_id, state, creation_date)VALUES(?,?,?,?)");
 
       for (MigrationTSRelation relation : relation_list)
         if ((relation.getStudent_id() != 0) && (relation.getTeacher_id() != 0))
         {
           try
           {
             pstmt.setInt(1, relation.getStudent_id());
             pstmt.setInt(2, relation.getTeacher_id());
             pstmt.setInt(3, relation.getState());
 
             java.sql.Date d = new java.sql.Date(relation.getCreation_date());
             pstmt.setDate(4, d);
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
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
 
   public static List<MigrationTSRelation> getTSRelationList() {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List relation_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_shitu WHERE state >= 0");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         MigrationTSRelation relation = new MigrationTSRelation();
         relation.setStudent_id(rs.getInt("user_id"));
         relation.setTeacher_id(rs.getInt("t_user_id"));
         relation.setState(rs.getInt("state"));
         relation.setCreation_date(rs.getTimestamp("creation_date").getTime());
 
         relation_list.add(relation);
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
       }
       catch (Exception localException6) {
       }
     }
     return relation_list;
   }
 
   public static int insertReligion(String conStr, Religion_Bean religion) {
     int religion_id = 0;
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_religion (user_id, name, credit, descr, state, level, kang1, kang2, money, mem_count, set_kang1, set_kang2, forum_id, hyd, min_lvl, creation_date)values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now())");
 
       pstmt.setInt(1, religion.getUser_id());
       pstmt.setString(2, Tools.getString_gbk_to_iso(religion.getName()));
       pstmt.setInt(3, religion.getCredit());
       pstmt.setString(4, Tools.getString_gbk_to_iso(religion.getDescr()));
       pstmt.setInt(5, religion.getState());
       pstmt.setInt(6, religion.getLevel());
       pstmt.setInt(7, religion.getKang1());
       pstmt.setInt(8, religion.getKang2());
       pstmt.setInt(9, religion.getMoney());
       pstmt.setInt(10, religion.getMem_count());
       pstmt.setInt(11, religion.getSet_kang1());
       pstmt.setInt(12, religion.getSet_kang2());
       pstmt.setInt(13, religion.getForum_id());
       pstmt.setInt(14, religion.getR_hyd());
       pstmt.setInt(15, religion.getMin_lvl());
       pstmt.executeUpdate();
 
       pstmt = con.prepareStatement("SELECT LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next())
         religion_id = rs.getInt(1);
     }
     catch (Exception e) {
       e.printStackTrace();
       return 0;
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
     return religion_id;
   }
 
   public static void insertReligionList(String conStr, List<Religion_Bean> religion_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_religion (user_id, name, credit, descr, state, level, kang1, kang2, money, mem_count, set_kang1, set_kang2, forum_id, hyd, min_lvl, creation_date)values(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, now())");
 
       for (Religion_Bean religion : religion_list) {
         pstmt.setInt(1, religion.getUser_id());
         pstmt.setString(2, Tools.getString_gbk_to_iso(religion.getName()));
         pstmt.setInt(3, religion.getCredit());
         pstmt.setString(4, Tools.getString_gbk_to_iso(religion.getDescr()));
         pstmt.setInt(5, religion.getState());
         pstmt.setInt(6, religion.getLevel());
         pstmt.setInt(7, religion.getKang1());
         pstmt.setInt(8, religion.getKang2());
         pstmt.setInt(9, religion.getMoney());
         pstmt.setInt(10, religion.getMem_count());
         pstmt.setInt(11, religion.getSet_kang1());
         pstmt.setInt(12, religion.getSet_kang2());
         pstmt.setInt(13, religion.getForum_id());
         pstmt.setInt(14, religion.getR_hyd());
         pstmt.setInt(15, religion.getMin_lvl());
 
         pstmt.executeUpdate();
       }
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
 
   public static Religion_Bean getReligionByName(String conStr, String religion_name) {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     Religion_Bean religion = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_religion WHERE name = ?");
       pstmt.setString(1, Tools.getString_gbk_to_iso(religion_name));
 
       rs = pstmt.executeQuery();
       if (rs.next()) {
         religion = new Religion_Bean();
         religion.setId(rs.getInt("id"));
         religion.setUser_id(rs.getInt("user_id"));
         religion.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         religion.setCredit(rs.getInt("credit"));
         religion.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         religion.setState(rs.getInt("state"));
         religion.setLevel(rs.getInt("level"));
         religion.setKang1(rs.getInt("kang1"));
         religion.setKang2(rs.getInt("kang2"));
         religion.setMoney(rs.getInt("money"));
         religion.setMem_count(rs.getInt("mem_count"));
         religion.setSet_kang1(rs.getInt("set_kang1"));
         religion.setSet_kang2(rs.getInt("set_kang2"));
         religion.setForum_id(rs.getInt("forum_id"));
         religion.setR_hyd(rs.getInt("hyd"));
         religion.setMin_lvl(rs.getInt("min_lvl"));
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
       }
       catch (Exception localException6) {
       }
     }
     return religion;
   }
 
   public static List<Religion_Bean> getReligionList() {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List religion_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_religion WHERE state = 2");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Religion_Bean religion = new Religion_Bean();
         religion.setId(rs.getInt("id"));
         religion.setUser_id(rs.getInt("user_id"));
         religion.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         religion.setCredit(rs.getInt("credit"));
         religion.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         religion.setState(rs.getInt("state"));
         religion.setLevel(rs.getInt("level"));
         religion.setKang1(rs.getInt("kang1"));
         religion.setKang2(rs.getInt("kang2"));
         religion.setMoney(rs.getInt("money"));
         religion.setMem_count(rs.getInt("mem_count"));
         religion.setSet_kang1(rs.getInt("set_kang1"));
         religion.setSet_kang2(rs.getInt("set_kang2"));
         religion.setForum_id(rs.getInt("forum_id"));
         religion.setR_hyd(rs.getInt("hyd"));
         religion.setMin_lvl(rs.getInt("min_lvl"));
 
         religion_list.add(religion);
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
       }
       catch (Exception localException6) {
       }
     }
     return religion_list;
   }
 
   public static void insertReligionMemList(String conStr, List<MyReligion_Bean> religion_mem_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_religion_member(user_id, r_id, status, state, present, creation_date, district, act_time, r_money, kang1, kang2)VALUES(?,?,?,?,?,NOW(),?,NOW(),?,?,?)");
 
       for (MyReligion_Bean religion_mem : religion_mem_list)
         if (religion_mem.getUser_id() != 0)
         {
           try
           {
             pstmt.setInt(1, religion_mem.getUser_id());
             pstmt.setInt(2, religion_mem.getId());
             pstmt.setInt(3, religion_mem.getStatus());
             pstmt.setInt(4, religion_mem.getState());
             pstmt.setInt(5, religion_mem.getPresent() * 100);
             pstmt.setInt(6, religion_mem.getDistrict());
             pstmt.setInt(7, religion_mem.getR_money());
             pstmt.setInt(8, religion_mem.getKang1());
             pstmt.setInt(9, religion_mem.getKang2());
 
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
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
 
   public static List<MyReligion_Bean> getReligionMemList(int religion_id) {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List religion_mem_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_religion_member WHERE r_id = ?");
       pstmt.setInt(1, religion_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         MyReligion_Bean religion_mem = new MyReligion_Bean();
         religion_mem.setUser_id(rs.getInt("user_id"));
         religion_mem.setId(rs.getInt("r_id"));
         religion_mem.setStatus(rs.getInt("status"));
         religion_mem.setState(rs.getInt("state"));
         religion_mem.setPresent(rs.getInt("present"));
         religion_mem.setDistrict(rs.getInt("district"));
         religion_mem.setR_money(rs.getInt("r_money"));
         religion_mem.setKang1(rs.getInt("kang1"));
         religion_mem.setKang2(rs.getInt("kang2"));
 
         religion_mem_list.add(religion_mem);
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
       }
       catch (Exception localException6) {
       }
     }
     return religion_mem_list;
   }
 
   public static void updateRoleSpouseMr(String conStr, int role_id, int spouse_target_id, int mr_target_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("UPDATE xiyou_user_role SET spouse = ?,mr_t_rid = ? WHERE id = ?");
       pstmt.setInt(1, spouse_target_id);
       pstmt.setInt(2, mr_target_id);
       pstmt.setInt(3, role_id);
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
 
   public static void updateRoleMr_t_rid(String conStr, int role_id, int mr_target_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("UPDATE xiyou_user_role SET mr_t_rid = ? WHERE id = ?");
       pstmt.setInt(1, mr_target_id);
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
 
   public static void insertRolePair(int local_role_id, int target_role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("INSERT INTO xiyou_migration_role_pair(local_role_id, target_role_id)VALUES(?,?)");
       pstmt.setInt(1, local_role_id);
       pstmt.setInt(2, target_role_id);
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
 
   public static Hashtable getRolePairList()
   {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     Hashtable role_pair_list = new Hashtable();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_migration_role_pair");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MigrationRolePair pair = new MigrationRolePair();
         pair.setLocal_role_id(rs.getInt("local_role_id"));
         pair.setTarget_role_id(rs.getInt("target_role_id"));
         role_pair_list.put(Integer.valueOf(rs.getInt("local_role_id")), pair);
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
       }
       catch (Exception localException6) {
       }
     }
     return role_pair_list;
   }
   public static ArrayList<Attachment> getMailAttachment() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT B.from_uid, B.to_uid, A.mail_id, A.thing_type, A.thing_id, A.num, A.money, A.state FROM `xiyou_mail_attachment` AS A, `xiyou_mail` AS B WHERE A.mail_id = B.id AND A.state = 0;");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Attachment bean = new Attachment();
 
         bean.setF_uid(rs.getInt("from_uid"));
         bean.setT_uid(rs.getInt("to_uid"));
 
         bean.setMailid(rs.getInt("mail_id"));
         bean.setThingtype(rs.getInt("thing_type"));
         bean.setThingid(rs.getInt("thing_id"));
         bean.setNum(rs.getInt("num"));
         bean.setMoney(rs.getInt("money"));
         bean.setState(rs.getInt("state"));
 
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
 
   public static boolean insertRoleBankSliverAccount(String conStr, int role_id, int balance) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_bank_account(user_id, balance, update_time) VALUES(?, ?, NOW())");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, balance);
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
 
   public static boolean insertRoleBankGoldAccount(String conStr, int role_id, int gold) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_bank_account_gold(user_id, gold, update_time) VALUES(?, ?, NOW())");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, gold);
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
 
   public static void insertLock(String conStr, int roleid, int id, int type)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       ps = con.prepareStatement("INSERT INTO xiyou_user_lock VALUES(?,?,?)");
       ps.setInt(1, roleid);
       ps.setInt(2, id);
       ps.setInt(3, type);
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
 
   public static int insertTrainingRoleList(String conStr, List<TrainRcd> train_list)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_barrack_xl (user_id, lvl, count, state, last_time, exp, creation_date, update_time)VALUES(?,?,?,?,?,?,?,?)");
 
       for (TrainRcd tr : train_list)
         if (tr.getRole_id() != 0)
         {
           try
           {
             pstmt.setInt(1, tr.getRole_id());
             pstmt.setInt(2, tr.getRole_lvl());
             pstmt.setInt(3, tr.getCount());
             pstmt.setInt(4, tr.getState());
             pstmt.setInt(5, tr.getLast_time());
             pstmt.setInt(6, tr.getExp());
             pstmt.setString(7, tr.getCreation_date());
             pstmt.setString(8, tr.getUpdate_time());
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
     } catch (Exception e) {
       e.printStackTrace();
       return 1;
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
     return 0;
   }
 
   public static ArrayList<TrainRcd> getTrainingRoleList()
   {
     ArrayList list = new ArrayList();
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM `xiyou_barrack_xl` WHERE state=1");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         TrainRcd tr = new TrainRcd();
         tr.setRole_id(rs.getInt("user_id"));
         tr.setRole_lvl(rs.getInt("lvl"));
         tr.setCount(rs.getInt("count"));
         tr.setState(rs.getInt("state"));
         tr.setLast_time(rs.getInt("last_time"));
         tr.setExp(rs.getInt("exp"));
         tr.setCreation_date(rs.getTimestamp("creation_date").toString());
         tr.setUpdate_time(rs.getTimestamp("update_time").toString());
 
         list.add(tr);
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
 
   public static int insertPlayerMercenaryList(String conStr, List<PlayerMercenary> player_mercenary_list)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_player_mercenary(role_id, npc_id, state, creation_date, expire_date)VALUES(?,?,?,?,?)");
 
       for (PlayerMercenary pm : player_mercenary_list)
         if (pm.getRoleid() != 0)
         {
           try
           {
             pstmt.setInt(1, pm.getRoleid());
             pstmt.setInt(2, pm.getNpcid());
             pstmt.setInt(3, pm.getState());
             pstmt.setString(4, pm.getCreation_date());
             pstmt.setString(5, pm.getExpire_date());
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
     } catch (Exception e) {
       e.printStackTrace();
       return 1;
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
     return 0;
   }
 
   public static ArrayList<PlayerMercenary> getPlayerMercenaryList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_player_mercenary");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         PlayerMercenary pm = new PlayerMercenary();
         pm.setRoleid(rs.getInt("role_id"));
         pm.setNpcid(rs.getInt("npc_id"));
         pm.setState(rs.getInt("state"));
         pm.setCreation_date(rs.getString("creation_date"));
         pm.setExpire_date(rs.getString("expire_date"));
         list.add(pm);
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
 
   public static int insertPlayerMissionList(String conStr, List<UserMission> player_mission_list)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO user_mission_state(user_id, npc_id, mission_id, mission_state)VALUES(?,?,?,?)");
 
       for (UserMission um : player_mission_list)
         if (um.getId() != 0)
         {
           try
           {
             pstmt.setInt(1, um.getId());
             pstmt.setInt(2, um.getNpc_id());
             pstmt.setInt(3, um.getMissionid());
             pstmt.setInt(4, um.getMissionstate());
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
     } catch (Exception e) {
       e.printStackTrace();
       return 1;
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
     return 0;
   }
 
   public static int insertPlayerLockuserList(String conStr, List<LockRoleBean> player_lockuser_list)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("insert into xiyou_lockuser(oplockroleid,lockroleid,type,lockminute,lockdate,lockinfo)values(?,?,?,?,now(),?)");
 
       for (LockRoleBean um : player_lockuser_list)
         if (um.getLockroleid() != 0)
         {
           try
           {
             pstmt.setInt(1, um.getOplockroleid());
             pstmt.setInt(2, um.getLockroleid());
             pstmt.setInt(3, 5);
             pstmt.setInt(4, -1);
             pstmt.setString(5, Tools.getString_gbk_to_iso(um.getLockinfo()));
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
     } catch (Exception e) {
       e.printStackTrace();
       return 1;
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
     return 0;
   }
 
   public static ArrayList<UserMission> getPlayerMissionList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM user_mission_state");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         UserMission um = new UserMission();
         um.setId(rs.getInt("user_id"));
         um.setNpc_id(rs.getInt("npc_id"));
         um.setMissionid(rs.getInt("mission_id"));
         um.setMissionstate(rs.getInt("mission_state"));
         list.add(um);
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
   public static ArrayList<UserMission> getPlayerMissionList(int uid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM user_mission_state where user_id = ?");
       pstmt.setInt(1, uid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserMission um = new UserMission();
         um.setId(rs.getInt("user_id"));
         um.setNpc_id(rs.getInt("npc_id"));
         um.setMissionid(rs.getInt("mission_id"));
         um.setMissionstate(rs.getInt("mission_state"));
         list.add(um);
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
 
   public static ArrayList<LockRoleBean> getPlayerLockuserList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_lockuser where type = 5 or (type =1 and state =0)");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         LockRoleBean um = new LockRoleBean();
         um.setOplockroleid(rs.getInt("oplockroleid"));
         um.setLockroleid(rs.getInt("lockroleid"));
         um.setLockinfo(Tools.getString_ISO_8859_1_to_gbk(rs.getString("lockinfo")));
         list.add(um);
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
 
   public static List<PawnBargain> getPawnBargainList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     List bargain_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_user_pawn_bargain WHERE state=0");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         PawnBargain bargain = new PawnBargain();
         bargain.setSell_user_id(rs.getInt("sell_user_id"));
         bargain.setBuy_user_id(rs.getInt("buy_user_id"));
         bargain.setThing_id(rs.getInt("thing_id"));
         bargain.setThing_type(rs.getInt("thing_type"));
         bargain.setThing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("thing_name")));
         bargain.setGold(rs.getInt("gold"));
         bargain.setState(rs.getInt("state"));
         bargain.setCreation_date(rs.getString("creation_date"));
         bargain_list.add(bargain);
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
       }
       catch (Exception localException6) {
       }
     }
     return bargain_list;
   }
 
   public static ArrayList<PawnBean> getPawnList() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_user_pawn WHERE state=1");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         PawnBean pawn = new PawnBean();
         pawn.setRole_id(rs.getInt("role_id"));
         pawn.setThing_type(rs.getInt("thing_type"));
         pawn.setThing_id(rs.getInt("thing_id"));
         pawn.setGold(rs.getInt("gold"));
         pawn.setThing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("thing_name")));
         pawn.setState(rs.getInt("state"));
         pawn.setBuy_roleid(rs.getInt("buy_roleid"));
         pawn.setCreation_date(rs.getTimestamp("creation_date"));
         list.add(pawn);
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
 
   public static ArrayList<StallThingBean> getStallThingList() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_user_stall_things");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         StallThingBean thing = new StallThingBean();
         thing.setRole_id(rs.getInt("role_id"));
         thing.setPosition(rs.getInt("position"));
         thing.setType(rs.getInt("thing_type"));
         thing.setThing_id(rs.getInt("thing_id"));
         thing.setCount(rs.getInt("count"));
         thing.setMoney(rs.getInt("money"));
         thing.setThing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         thing.setWeight(rs.getInt("weight"));
         thing.setLvl(rs.getInt("lvl"));
         list.add(thing);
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
 
   public static int insertMate(String conStr, MigrationMate mate) {
     int mate_id = 0;
     Connection con = null;
     ResultSet rs = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_mate(creator_id, site, state, name, creation_date,use_goods_type)VALUES(?,?,?,?,?,?)");
 
       pstmt.setInt(1, mate.getCreator_id());
       pstmt.setInt(2, mate.getSite());
       pstmt.setInt(3, mate.getState());
       pstmt.setString(4, mate.getName());
       java.sql.Date d = new java.sql.Date(mate.getCreation_date());
       pstmt.setDate(5, d);
       pstmt.setInt(6, mate.getUse_goods_type());
       pstmt.executeUpdate();
 
       pstmt = con.prepareStatement("SELECT LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next())
         mate_id = rs.getInt(1);
     }
     catch (Exception e) {
       e.printStackTrace();
       return 0;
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
     return mate_id;
   }
 
   public static List<MigrationMate> getMateList() {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List mate_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_mate");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         MigrationMate mate = new MigrationMate();
         mate.setId(rs.getInt("id"));
         mate.setCreator_id(rs.getInt("creator_id"));
         mate.setSite(rs.getInt("site"));
         mate.setState(rs.getInt("state"));
         mate.setName(rs.getString("name"));
         mate.setCreation_date(rs.getTimestamp("creation_date").getTime());
         mate.setUse_goods_type(rs.getInt("use_goods_type"));
         mate_list.add(mate);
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
       }
       catch (Exception localException6) {
       }
     }
     return mate_list;
   }
 
   public static void insertMateMemList(String conStr, List<MigrationMateMem> mate_mem_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_mate_mem(user_id, mate_id)VALUES(?,?)");
 
       for (MigrationMateMem mate_mem : mate_mem_list)
         if (mate_mem.getRole_id() != 0)
         {
           try
           {
             pstmt.setInt(1, mate_mem.getRole_id());
             pstmt.setInt(2, mate_mem.getMate_id());
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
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
 
   public static List<MigrationMateMem> getMateMemList(int mate_id) {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List mate_mem_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_mate_mem WHERE mate_id = ?");
       pstmt.setInt(1, mate_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         MigrationMateMem mate_mem = new MigrationMateMem();
         mate_mem.setRole_id(rs.getInt("user_id"));
         mate_mem.setMate_id(rs.getInt("mate_id"));
 
         mate_mem_list.add(mate_mem);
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
       }
       catch (Exception localException6) {
       }
     }
     return mate_mem_list;
   }
 
   public static int insertCommentary(String conStr, Commentary commentary) {
     int commentary_id = 0;
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_user_commentary(role_id,commentary,hot)VALUES(?,?,?)");
 
       pstmt.setInt(1, commentary.getRole_id());
       pstmt.setString(2, commentary.getCommentary());
       pstmt.setInt(3, commentary.getHot());
       pstmt.executeUpdate();
 
       pstmt = con.prepareStatement("SELECT LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next())
         commentary_id = rs.getInt(1);
     }
     catch (Exception e) {
       e.printStackTrace();
       return 0;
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
     return commentary_id;
   }
 
   public static List<Commentary> getCommentaryList() {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List commentary_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_user_commentary");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Commentary commentary = new Commentary();
         commentary.setId(rs.getInt("id"));
         commentary.setRole_id(rs.getInt("role_id"));
         commentary.setCommentary(rs.getString("commentary"));
         commentary.setHot(rs.getInt("hot"));
 
         commentary_list.add(commentary);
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
       }
       catch (Exception localException6) {
       }
     }
     return commentary_list;
   }
 
   public static void insertCommentaryVoteList(String conStr, List<CommentaryVote> vote_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_user_commentary_vote(id,role_id)VALUES(?,?)");
 
       for (CommentaryVote vote : vote_list)
         if (vote.getRole_id() != 0)
         {
           try
           {
             pstmt.setInt(1, vote.getCommentary_id());
             pstmt.setInt(2, vote.getRole_id());
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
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
 
   public static List<CommentaryVote> getCommentaryVoteList(int commentary_id) {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List vote_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_user_commentary_vote where id = ?");
       pstmt.setInt(1, commentary_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         CommentaryVote vote = new CommentaryVote();
         vote.setCommentary_id(rs.getInt("id"));
         vote.setRole_id(rs.getInt("role_id"));
 
         vote_list.add(vote);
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
       }
       catch (Exception localException6) {
       }
     }
     return vote_list;
   }
 
   public static void insertPayLogList(String conStr, List<PayDetail> pay_log_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC"))) {
         if (SanGuoUtil.getSubAreaId() > 2000)
           pstmt = con.prepareStatement("INSERT INTO xiyou_pay(userid, money, rmb, paytype, trxid, cardnum, cardpassword, userphone, state, display, creation_date, cid, name)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)");
         else
           pstmt = con.prepareStatement("INSERT INTO xiyou_pay(userid, money, rmb, paytype, trxid, cardnum, cardpassword, userphone, state, display, creation_date, cid, name,main_userid)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
       }
       else {
         pstmt = con.prepareStatement("INSERT INTO xiyou_pay(userid, money, rmb, paytype, trxid, cardnum, cardpassword, userphone, state, display, creation_date, cid, name)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?)");
       }
 
       for (PayDetail pay : pay_log_list)
         if (pay.getUserid() != 0)
         {
           try
           {
             pstmt.setInt(1, pay.getUserid());
             pstmt.setInt(2, pay.getMoney());
             pstmt.setInt(3, pay.getRmb());
             pstmt.setInt(4, pay.getPaytype());
             pstmt.setString(5, pay.getTrxid());
             pstmt.setString(6, pay.getCardnum());
             pstmt.setString(7, pay.getCardpasswrod());
             pstmt.setString(8, pay.getPhone());
             pstmt.setInt(9, pay.getState());
             pstmt.setInt(10, pay.getDisplay());
             pstmt.setString(11, pay.getCreation_date());
             pstmt.setInt(12, pay.getCid());
             pstmt.setString(13, pay.getName());
             if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC")) && 
               (SanGuoUtil.getSubAreaId() < 2000)) {
               pstmt.setString(14, pay.getMain_userid());
             }
 
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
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
 
   public static List<PayDetail> getPayLogList(int role_id) {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List pay_log_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_pay where userid = ? and state = 1");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         PayDetail pay = new PayDetail();
         pay.setId(rs.getInt("id"));
         pay.setUserid(rs.getInt("userid"));
         pay.setMoney(rs.getInt("money"));
         pay.setRmb(rs.getInt("rmb"));
         pay.setPaytype(rs.getInt("paytype"));
         pay.setTrxid(rs.getString("trxid"));
         pay.setCardnum(rs.getString("cardnum"));
         pay.setCardpasswrod(rs.getString("cardpassword"));
         pay.setPhone(rs.getString("userphone"));
         pay.setState(rs.getInt("state"));
         pay.setDisplay(rs.getInt("display"));
         pay.setCreation_date(rs.getString("creation_date"));
         pay.setCid(rs.getInt("cid"));
         pay.setName(rs.getString("name"));
         if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC")) && 
           (SanGuoUtil.getSubAreaId() < 2000)) {
           pay.setMain_userid(rs.getString("main_userid"));
         }
 
         pay_log_list.add(pay);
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
       }
       catch (Exception localException6) {
       }
     }
     return pay_log_list;
   }
 
   public static void insertCortegeArmingList(String conStr, List<Arming_Bean> arming_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_cortege_arming (arming_id, cid, loc_id, state, creation_date) VALUES (?,?,?,?,?)");
 
       for (Arming_Bean arming : arming_list) {
         pstmt.setInt(1, arming.getId());
         pstmt.setInt(2, arming.getUser_id());
         pstmt.setInt(3, arming.getLoc_id());
         pstmt.setInt(4, arming.getState());
 
         java.sql.Date date = new java.sql.Date(arming.getCreation_date().getTime());
         pstmt.setDate(5, date);
         pstmt.executeUpdate();
       }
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
 
   public static void insertCortegeTransformSkillList(String conStr, List<TransFormSkillBean> skill_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_transform_cortege_skill(cortegeid, cortegename, skillid, skillname, roletype, proficiency, prop_point, creation_date) VALUES(?,?,?,?,?,?,?,?)");
 
       for (TransFormSkillBean skill : skill_list) {
         pstmt.setInt(1, skill.getCortegeid());
         pstmt.setString(2, Tools.getString_gbk_to_iso(skill.getCortegename()));
         pstmt.setInt(3, skill.getSkillid());
         pstmt.setString(4, Tools.getString_gbk_to_iso(skill.getSkillname()));
         pstmt.setInt(5, skill.getRoletype());
         pstmt.setInt(6, skill.getProficiency());
         pstmt.setInt(7, skill.getProp_point());
         pstmt.setString(8, skill.getCreation_date());
         pstmt.executeUpdate();
       }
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
 
   public static void insertCortegeTransformTalen(String conStr, int cid, TalentBean talent) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("insert into xiyou_npc_talent values(?,?,?,?,now())");
 
       pstmt.setInt(1, cid);
       pstmt.setInt(2, talent.getTalent_id());
       pstmt.setInt(3, talent.getTalent_lvl());
       pstmt.setInt(4, talent.getTalent_exp());
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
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
 
   public static List<TransFormSkillBean> getCortegeTransformSkillList(int cortege_id) {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List skill_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_transform_cortege_skill WHERE cortegeid = ?");
       pstmt.setInt(1, cortege_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         TransFormSkillBean skill = new TransFormSkillBean();
         skill.setCortegeid(rs.getInt("cortegeid"));
         skill.setCortegename(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cortegename")));
         skill.setSkillid(rs.getInt("skillid"));
         skill.setSkillname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("skillname")));
         skill.setRoletype(rs.getInt("roletype"));
         skill.setProficiency(rs.getInt("proficiency"));
         skill.setProp_point(rs.getInt("prop_point"));
         skill.setCreation_date(rs.getString("creation_date"));
         skill_list.add(skill);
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
       }
       catch (Exception localException6) {
       }
     }
     return skill_list;
   }
 
   public static TalentBean getCortegeTransformTalentList(int cid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     TalentBean bean = new TalentBean();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from xiyou_npc_talent where  npc_id=?");
       pstmt.setInt(1, cid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new TalentBean();
         bean.setTalent_npcid(rs.getInt("npc_id"));
         bean.setTalent_id(rs.getInt("talent_id"));
         bean.setTalent_lvl(rs.getInt("lvl"));
         bean.setTalent_exp(rs.getInt("exp"));
       }
       rs.close();
       pstmt.close();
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
     return bean;
   }
 
   public static void insertRoleTransformSkillList(String conStr, List<TransFormSkillBean> skill_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_transform_role_skill(roleid, skillid, skillname, roletype, proficiency, prop_point, creation_date) VALUES(?,?,?,?,?,?,?)");
 
       for (TransFormSkillBean skill : skill_list) {
         pstmt.setInt(1, skill.getRoleid());
         pstmt.setInt(2, skill.getSkillid());
         pstmt.setString(3, Tools.getString_gbk_to_iso(skill.getSkillname()));
         pstmt.setInt(4, skill.getRoletype());
         pstmt.setInt(5, skill.getProficiency());
         pstmt.setInt(6, skill.getProp_point());
         pstmt.setString(7, skill.getCreation_date());
         pstmt.executeUpdate();
       }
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
 
   public static List<TransFormSkillBean> getRoleTransformSkillList(int role_id) {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List skill_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_transform_role_skill WHERE roleid = ?");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         TransFormSkillBean skill = new TransFormSkillBean();
         skill.setRoleid(rs.getInt("roleid"));
         skill.setSkillid(rs.getInt("skillid"));
         skill.setSkillname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("skillname")));
         skill.setRoletype(rs.getInt("roletype"));
         skill.setProficiency(rs.getInt("proficiency"));
         skill.setProp_point(rs.getInt("prop_point"));
         skill.setCreation_date(rs.getString("creation_date"));
         skill_list.add(skill);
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
       }
       catch (Exception localException6) {
       }
     }
     return skill_list;
   }
 
   public static void insertCortegeHousePractice(String conStr, HousePractice practice) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_house_ywt(user_id, house_level, level, count, state, time, c_id, creation_date) VALUES(?,?,?,?,?,?,?,?)");
 
       pstmt.setInt(1, practice.getUser_id());
       pstmt.setInt(2, practice.getHouse_lvl());
       pstmt.setInt(3, practice.getLevel());
       pstmt.setInt(4, practice.getCount());
       pstmt.setInt(5, practice.getState());
       pstmt.setInt(6, practice.getTime());
       pstmt.setInt(7, practice.getC_id());
       pstmt.setString(8, practice.getCreation_date());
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
 
   public static HousePractice getCortegeHousePractice(int cortege_id) {
     HousePractice practice = null;
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_house_ywt WHERE c_id = ?");
       pstmt.setInt(1, cortege_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         practice = new HousePractice();
         practice.setUser_id(rs.getInt("user_id"));
         practice.setHouse_lvl(rs.getInt("house_level"));
         practice.setLevel(rs.getInt("level"));
         practice.setCount(rs.getInt("count"));
         practice.setState(rs.getInt("state"));
         practice.setTime(rs.getInt("time"));
         practice.setC_id(rs.getInt("c_id"));
         practice.setCreation_date(rs.getString("creation_date"));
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
       }
       catch (Exception localException6) {
       }
     }
     return practice;
   }
 
   public static void insertRoleHousePractice(String conStr, HousePractice practice) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_house_skill(user_id, house_level, level, count, state, last_time, creation_date) VALUES(?,?,?,?,?,?,?)");
 
       pstmt.setInt(1, practice.getUser_id());
       pstmt.setInt(2, practice.getHouse_lvl());
       pstmt.setInt(3, practice.getLevel());
       pstmt.setInt(4, practice.getCount());
       pstmt.setInt(5, practice.getState());
       pstmt.setInt(6, practice.getTime());
       pstmt.setString(7, practice.getCreation_date());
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
 
   public static void insertRoleArmingSuit(String conStr, Armingsuit suit) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_user_already_have_arming_suit(roleid, head, neck, left_hand, right_hand, body, foot, level) VALUES(?,?,?,?,?,?,?,?)");
 
       pstmt.setInt(1, suit.getRoleid());
       pstmt.setInt(2, suit.getHead());
       pstmt.setInt(3, suit.getNeck());
       pstmt.setInt(4, suit.getLeft_hand());
       pstmt.setInt(5, suit.getRight_hand());
       pstmt.setInt(6, suit.getBody());
       pstmt.setInt(7, suit.getFoot());
       pstmt.setInt(8, suit.getLevel());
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
 
   public static HousePractice getRoleHousePractice(int cortege_id) {
     HousePractice practice = null;
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_house_skill WHERE user_id = ? AND state = 1");
       pstmt.setInt(1, cortege_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         practice = new HousePractice();
         practice.setUser_id(rs.getInt("user_id"));
         practice.setHouse_lvl(rs.getInt("house_level"));
         practice.setLevel(rs.getInt("level"));
         practice.setCount(rs.getInt("count"));
         practice.setState(rs.getInt("state"));
         practice.setTime(rs.getInt("last_time"));
         practice.setCreation_date(rs.getString("creation_date"));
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
       }
       catch (Exception localException6) {
       }
     }
     return practice;
   }
 
   public static VipRoleGold getRoleVIPGold(int role_id) {
     VipRoleGold vip = null;
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_vip_role_gold where roleid=?");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         vip = new VipRoleGold();
         vip.setGold(rs.getInt("gold"));
         vip.setCreation_date(rs.getString("creation_date"));
         vip.setUpdate_time(rs.getString("update_time"));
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
       }
       catch (Exception localException6) {
       }
     }
     return vip;
   }
 
   public static VipRoleLevel getRoleVIPlevel(int role_id) {
     VipRoleLevel vip = null;
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_vip_role_level`  where roleid=?");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         vip = new VipRoleLevel();
         vip.setLevel(rs.getInt("level"));
         vip.setLevel1_date(rs.getString("level1_date"));
         vip.setLevel2_date(rs.getString("level2_date"));
         vip.setLevel3_date(rs.getString("level3_date"));
         vip.setLevel4_date(rs.getString("level4_date"));
         vip.setLevel5_date(rs.getString("level5_date"));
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
       }
       catch (Exception localException6) {
       }
     }
     return vip;
   }
 
   public static VipRoleBag getRoleVIPBag(int role_id) {
     VipRoleBag vip = null;
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_vip_role_addhp_bag`   where roleid=?");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         vip = new VipRoleBag();
         vip.setUse_bag_day(rs.getInt("use_bag_day"));
         vip.setCreation_date(rs.getString("create_date"));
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
       }
       catch (Exception localException6) {
       }
     }
     return vip;
   }
 
   public static VIPUserPrizeState getRoleVIPPrizeState(int role_id) {
     VIPUserPrizeState prize = null;
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_vip_role_get_prize`  where roleid=?");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         prize = new VIPUserPrizeState();
         prize.setRoleid(rs.getInt("roleid"));
         prize.setLvl0(rs.getInt("level0"));
         prize.setLvl1(rs.getInt("level1"));
         prize.setLvl2(rs.getInt("level2"));
         prize.setLvl3(rs.getInt("level3"));
         prize.setLvl4(rs.getInt("level4"));
         prize.setLvl5(rs.getInt("level5"));
         prize.setLvl6(rs.getInt("level6"));
         prize.setLvl7(rs.getInt("level7"));
         prize.setLvl8(rs.getInt("level8"));
         prize.setLvl9(rs.getInt("level9"));
         prize.setLvl10(rs.getInt("level10"));
         prize.setCreation_date(rs.getString("create_date"));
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
       }
       catch (Exception localException6) {
       }
     }
     return prize;
   }
 
   public static ArrayList<VipRoleGetPrize> getRoleVIPGetPrize(int role_id) {
     VipRoleGetPrize prize = null;
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_role_has_vip_prize`  where roleid=?");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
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
         prize.setGid387(rs.getInt("gid459"));
         prize.setGid387(rs.getInt("gid460"));
         prize.setCreate_date(rs.getString("create_date"));
         list.add(prize);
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
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static ArrayList<VipRoleGetCortege> getRoleVipGetCortege(int role_id) {
     VipRoleGetCortege bean = null;
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" select * from `xiyou_vip_role_get_cortege`  where roleid=? ");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new VipRoleGetCortege();
         bean.setChoose(rs.getInt("choose"));
         bean.setViplvl(rs.getInt("viplvl"));
         bean.setChoose_openlvl(rs.getInt("choose_openlvl"));
         bean.setCortegeid(rs.getInt("cortegeid"));
         bean.setRoleid(rs.getInt("roleid"));
         bean.setSort(rs.getInt("sort"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setUpdate_time(rs.getString("update_time"));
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
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static int insertVipRoleGetCortege(String conStr, VipRoleGetCortege vip, int new_cid) {
     int id = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("insert into `xiyou_vip_role_get_cortege`  values(?,?,?,?,?,?,?,?,?)");
       pstmt.setInt(1, vip.getRoleid());
       pstmt.setInt(2, vip.getViplvl());
       pstmt.setInt(3, new_cid);
       pstmt.setInt(4, vip.getSort());
       pstmt.setInt(5, vip.getState());
       pstmt.setInt(6, vip.getChoose());
       pstmt.setInt(7, vip.getChoose_openlvl());
       pstmt.setString(8, vip.getCreation_date());
       pstmt.setString(9, vip.getUpdate_time());
       pstmt.executeUpdate();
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
       }
       catch (Exception localException6) {
       }
     }
     return id;
   }
 
   public static ArrayList<Armingsuit> getRoleArmingSuitlist(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     Armingsuit suit = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from `xiyou_user_already_have_arming_suit` where roleid=?");
 
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         suit = new Armingsuit();
         suit.setHead(rs.getInt("head"));
         suit.setNeck(rs.getInt("neck"));
         suit.setLeft_hand(rs.getInt("left_hand"));
         suit.setRight_hand(rs.getInt("right_hand"));
         suit.setBody(rs.getInt("body"));
         suit.setFoot(rs.getInt("foot"));
         suit.setRoleid(rs.getInt("roleid"));
         suit.setLevel(rs.getInt("level"));
         list.add(suit);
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
 
   public static void insertRoleHistoryList(String conStr, List<HistoryBean> event_list)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_user_history(user_id,type,descr,creation_date) values(?,?,?,?)");
 
       for (HistoryBean evnet : event_list)
         if (evnet.getRole_id() != 0)
         {
           try
           {
             pstmt.setInt(1, evnet.getRole_id());
             pstmt.setInt(2, evnet.getType());
             pstmt.setString(3, Tools.getString_gbk_to_iso(evnet.getDescr()));
             pstmt.setString(4, evnet.getCreation_date());
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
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
 
   public static void insertRoleVIPGold(String conStr, VipRoleGold vip) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("insert into xiyou_vip_role_gold values(?,?,?,?)");
 
       pstmt.setInt(1, vip.getRoleid());
       pstmt.setInt(2, vip.getGold());
       pstmt.setString(3, vip.getCreation_date());
       pstmt.setString(4, vip.getUpdate_time());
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
 
   public static void insertRoleVIPLevel(String conStr, VipRoleLevel vip) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("insert into xiyou_vip_role_level(roleid,level,level1_date,level2_date,level3_date,level4_date,level5_date) values(?,?,?,?,?,?,?)");
 
       pstmt.setInt(1, vip.getRoleid());
       pstmt.setInt(2, vip.getLevel());
       pstmt.setString(3, vip.getLevel1_date());
       pstmt.setString(4, vip.getLevel2_date());
       pstmt.setString(5, vip.getLevel3_date());
       pstmt.setString(6, vip.getLevel4_date());
       pstmt.setString(7, vip.getLevel5_date());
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
 
   public static void insertRoleVIPBag(String conStr, VipRoleBag vip) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("insert into `xiyou_vip_role_addhp_bag`  values(?,?,?)");
 
       pstmt.setInt(1, vip.getRoleid());
       pstmt.setInt(2, vip.getUse_bag_day());
       pstmt.setString(3, vip.getCreation_date());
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
 
   public static void insertRoleVIPPrizeState(String conStr, VIPUserPrizeState vip) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("insert into xiyou_vip_role_get_prize(roleid,level0,level1,level2,level3,level4,level5,create_date) values(?,?,?,?,?,?,?,?)");
 
       pstmt.setInt(1, vip.getRoleid());
       pstmt.setInt(2, vip.getLvl0());
       pstmt.setInt(3, vip.getLvl1());
       pstmt.setInt(4, vip.getLvl2());
       pstmt.setInt(5, vip.getLvl3());
       pstmt.setInt(6, vip.getLvl4());
       pstmt.setInt(7, vip.getLvl5());
       pstmt.setString(8, vip.getCreation_date());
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
 
   public static void insertRoleVIPGetPrize(String conStr, VipRoleGetPrize vip) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("insert into xiyou_role_has_vip_prize  values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
 
       pstmt.setInt(1, vip.getRoleid());
       pstmt.setInt(2, vip.getViplvl());
       pstmt.setInt(3, vip.getGid412());
       pstmt.setInt(4, vip.getGid413());
       pstmt.setInt(5, vip.getGid414());
       pstmt.setInt(6, vip.getGid415());
       pstmt.setInt(7, vip.getGid416());
       pstmt.setInt(8, vip.getGid418());
       pstmt.setInt(9, vip.getGid419());
       pstmt.setInt(10, vip.getGid420());
       pstmt.setInt(11, vip.getGid257());
       pstmt.setInt(12, vip.getGid387());
       pstmt.setInt(13, vip.getGid459());
       pstmt.setInt(14, vip.getGid460());
       pstmt.setString(15, vip.getCreate_date());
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
 
   public static List<HistoryBean> getRoleHistoryList(int role_id) {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List event_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_user_history where user_id = ?");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         HistoryBean evnet = new HistoryBean();
         evnet.setId(rs.getInt("id"));
         evnet.setRole_id(rs.getInt("user_id"));
         evnet.setType(rs.getInt("type"));
         evnet.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         evnet.setCreation_date(rs.getString("creation_date"));
         event_list.add(evnet);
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
       }
       catch (Exception localException6) {
       }
     }
     return event_list;
   }
 
   public static void insertBuyGoldOrderList(String conStr, List<Order_Bean> order_list)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_gold_order_buy (user_id, count, price, creation_date, state, cj_count) VALUES(?,?,?,?,?,?)");
 
       for (Order_Bean order : order_list)
         if (order.getUser_id() != 0)
         {
           try
           {
             pstmt.setInt(1, order.getUser_id());
             pstmt.setInt(2, order.getCount());
             pstmt.setInt(3, order.getPrice());
 
             Timestamp time = new Timestamp(order.getCreation_date().getTime());
             pstmt.setTimestamp(4, time);
 
             pstmt.setInt(5, order.getState());
             pstmt.setInt(6, order.getCj_count());
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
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
 
   public static List<Order_Bean> getBuyGoldOrderList() {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List order_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_gold_order_buy WHERE state < 2");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Order_Bean order = new Order_Bean();
         order.setId(rs.getInt("id"));
         order.setUser_id(rs.getInt("user_id"));
         order.setCount(rs.getInt("count"));
         order.setPrice(rs.getInt("price"));
         order.setCreation_date(rs.getTimestamp("creation_date"));
         order.setState(rs.getInt("state"));
         order.setCj_count(rs.getInt("cj_count"));
         order_list.add(order);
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
       }
       catch (Exception localException6) {
       }
     }
     return order_list;
   }
 
   public static void insertSellGoldOrderList(String conStr, List<Order_Bean> order_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_gold_order_sell (user_id, count, price, creation_date, state, cj_count) VALUES(?,?,?,?,?,?)");
 
       for (Order_Bean order : order_list)
         if (order.getUser_id() != 0)
         {
           try
           {
             pstmt.setInt(1, order.getUser_id());
             pstmt.setInt(2, order.getCount());
             pstmt.setInt(3, order.getPrice());
 
             Timestamp time = new Timestamp(order.getCreation_date().getTime());
             pstmt.setTimestamp(4, time);
 
             pstmt.setInt(5, order.getState());
             pstmt.setInt(6, order.getCj_count());
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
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
 
   public static List<Order_Bean> getSellGoldOrderList() {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List order_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_gold_order_sell WHERE state < 2");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Order_Bean order = new Order_Bean();
         order.setId(rs.getInt("id"));
         order.setUser_id(rs.getInt("user_id"));
         order.setCount(rs.getInt("count"));
         order.setPrice(rs.getInt("price"));
         order.setCreation_date(rs.getTimestamp("creation_date"));
         order.setState(rs.getInt("state"));
         order.setCj_count(rs.getInt("cj_count"));
         order_list.add(order);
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
       }
       catch (Exception localException6) {
       }
     }
     return order_list;
   }
 
   public static void insertRoleTitleList(String conStr, List<TitleBean> role_title_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_user_title (title_id, titlename, titletype, titlecatalog, status, user_id, creation_date) VALUES(?,?,?,?,?,?,?)");
 
       for (TitleBean role_title : role_title_list)
         if (role_title.getUser_id() != 0)
         {
           try
           {
             pstmt.setInt(1, role_title.getId());
             pstmt.setString(2, Tools.getString_gbk_to_iso(role_title.getTitlename()));
             pstmt.setInt(3, role_title.getTitletype());
             pstmt.setInt(4, role_title.getTitlecatalog());
             pstmt.setInt(5, role_title.getStatus());
             pstmt.setInt(6, role_title.getUser_id());
             pstmt.setString(7, role_title.getCreation_date());
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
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
 
   public static List<TitleBean> getRoleTitleList(int role_id) {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List role_title_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_user_title where user_id = ?");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         TitleBean role_tilte = new TitleBean();
         role_tilte.setId(rs.getInt("title_id"));
         role_tilte.setTitlename(Tools.getString_ISO_8859_1_to_gbk(rs.getString("titlename")));
         role_tilte.setTitletype(rs.getInt("titletype"));
         role_tilte.setTitlecatalog(rs.getInt("titlecatalog"));
         role_tilte.setStatus(rs.getInt("status"));
         role_tilte.setUser_id(rs.getInt("user_id"));
         role_tilte.setCreation_date(rs.getString("creation_date"));
         role_title_list.add(role_tilte);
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
       }
       catch (Exception localException6) {
       }
     }
     return role_title_list;
   }
 
   public static void insertRoleLoanList(String conStr, List<LoanAccBean> role_loan_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_user_loan(role_id, credit, loan, creation_date) VALUES(?, ?, ?, ?)");
 
       for (LoanAccBean role_loan : role_loan_list)
         if (role_loan.getRole_id() != 0)
         {
           try
           {
             pstmt.setInt(1, role_loan.getRole_id());
             pstmt.setInt(2, role_loan.getCredit());
             pstmt.setInt(3, role_loan.getLoan_gold());
             java.sql.Date date = new java.sql.Date(role_loan.getLoan_date().getTime());
             pstmt.setDate(4, date);
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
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
 
   public static List<LoanAccBean> getRoleLoanList() {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List role_loan_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_user_loan");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         LoanAccBean role_loan = new LoanAccBean();
         role_loan.setRole_id(rs.getInt("role_id"));
         role_loan.setCredit(rs.getInt("credit"));
         role_loan.setLoan_gold(rs.getInt("loan"));
         role_loan.setLoan_date(rs.getTimestamp("creation_date"));
         role_loan_list.add(role_loan);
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
       }
       catch (Exception localException6) {
       }
     }
     return role_loan_list;
   }
 
   public static void insertSMLList(String conStr, List<SmlBean> sml_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_shitu_sml(t_rid, exp, s1, s2, s3, s4, s5)VALUES(?,?,?,?,?,?,?)");
 
       for (SmlBean sml : sml_list)
         if (sml.getT_rid() != 0)
         {
           try
           {
             pstmt.setInt(1, sml.getT_rid());
             pstmt.setInt(2, sml.getExp());
             pstmt.setInt(3, sml.getS1());
             pstmt.setInt(4, sml.getS2());
             pstmt.setInt(5, sml.getS3());
             pstmt.setInt(6, sml.getS4());
             pstmt.setInt(7, sml.getS5());
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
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
 
   public static List<SmlBean> getSMLList() {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List sml_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_shitu_sml");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         SmlBean sml = new SmlBean();
         sml.setT_rid(rs.getInt("t_rid"));
         sml.setExp(rs.getInt("exp"));
         sml.setS1(rs.getInt("s1"));
         sml.setS2(rs.getInt("s2"));
         sml.setS3(rs.getInt("s3"));
         sml.setS4(rs.getInt("s4"));
         sml.setS5(rs.getInt("s5"));
         sml_list.add(sml);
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
       }
       catch (Exception localException6) {
       }
     }
     return sml_list;
   }
 
   public static void insertSMLLogList(String conStr, List<SmlBean> sml_log_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_shitu_sml_logs(rid, t_rid, exp, s1, s2, s3, s4, s5, creation_date)VALUES(?,?,?,?,?,?,?,?,?)");
 
       for (SmlBean sml_log : sml_log_list)
         if (sml_log.getRid() != 0)
         {
           try
           {
             pstmt.setInt(1, sml_log.getRid());
             pstmt.setInt(2, sml_log.getT_rid());
             pstmt.setInt(3, sml_log.getExp());
             pstmt.setInt(4, sml_log.getS1());
             pstmt.setInt(5, sml_log.getS2());
             pstmt.setInt(6, sml_log.getS3());
             pstmt.setInt(7, sml_log.getS4());
             pstmt.setInt(8, sml_log.getS5());
             java.sql.Date date = new java.sql.Date(sml_log.getCreation_date().getTime());
             pstmt.setDate(9, date);
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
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
 
   public static List<SmlBean> getSMLLogList() {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List sml_log_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_shitu_sml_logs");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         SmlBean sml_log = new SmlBean();
         sml_log.setRid(rs.getInt("rid"));
         sml_log.setT_rid(rs.getInt("t_rid"));
         sml_log.setExp(rs.getInt("exp"));
         sml_log.setS1(rs.getInt("s1"));
         sml_log.setS2(rs.getInt("s2"));
         sml_log.setS3(rs.getInt("s3"));
         sml_log.setS4(rs.getInt("s4"));
         sml_log.setS5(rs.getInt("s5"));
         sml_log.setCreation_date(rs.getTimestamp("creation_date"));
         sml_log_list.add(sml_log);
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
       }
       catch (Exception localException6) {
       }
     }
     return sml_log_list;
   }
 
   public static void insertSMLAddLogList(String conStr, List<SmlBean> sml_add_log_list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_shitu_sml_add_logs(rid, exp, s1, s2, s3, s4, s5, creation_date)VALUES(?,?,?,?,?,?,?,?)");
 
       for (SmlBean sml_add_log : sml_add_log_list) {
         pstmt.setInt(1, sml_add_log.getRid());
         pstmt.setInt(3, sml_add_log.getExp());
         pstmt.setInt(4, sml_add_log.getS1());
         pstmt.setInt(5, sml_add_log.getS2());
         pstmt.setInt(6, sml_add_log.getS3());
         pstmt.setInt(7, sml_add_log.getS4());
         pstmt.setInt(8, sml_add_log.getS5());
         java.sql.Date date = new java.sql.Date(sml_add_log.getCreation_date().getTime());
         pstmt.setDate(9, date);
         pstmt.executeUpdate();
       }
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
 
   public static List<SmlBean> getSMLAddLogList() {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List sml_add_log_list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_shitu_sml_add_logs");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         SmlBean sml_add_log = new SmlBean();
         sml_add_log.setRid(rs.getInt("rid"));
         sml_add_log.setExp(rs.getInt("exp"));
         sml_add_log.setS1(rs.getInt("s1"));
         sml_add_log.setS2(rs.getInt("s2"));
         sml_add_log.setS3(rs.getInt("s3"));
         sml_add_log.setS4(rs.getInt("s4"));
         sml_add_log.setS5(rs.getInt("s5"));
         sml_add_log.setCreation_date(rs.getTimestamp("creation_date"));
         sml_add_log_list.add(sml_add_log);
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
       }
       catch (Exception localException6) {
       }
     }
     return sml_add_log_list;
   }
 
   public static void insertRoleArmingProfile(String conStr, int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_user_arming_profile (user_id) VALUES (?)");
       pstmt.setInt(1, role_id);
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
 
   public static void updateRoleArmingProfileHead(String conStr, int role_id, int arming_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("UPDATE xiyou_user_arming_profile SET head = ? WHERE user_id = ?");
       pstmt.setInt(1, arming_id);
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
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static void updateRoleArmingProfileNeck(String conStr, int role_id, int arming_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("UPDATE xiyou_user_arming_profile SET neck = ? WHERE user_id = ?");
       pstmt.setInt(1, arming_id);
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
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static void updateRoleArmingProfileLeftHand(String conStr, int role_id, int arming_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("UPDATE xiyou_user_arming_profile SET left_hand = ? WHERE user_id = ?");
       pstmt.setInt(1, arming_id);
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
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static void updateRoleArmingProfileRightHand(String conStr, int role_id, int arming_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("UPDATE xiyou_user_arming_profile SET right_hand = ? WHERE user_id = ?");
       pstmt.setInt(1, arming_id);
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
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static void updateRoleArmingProfileBody(String conStr, int role_id, int arming_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("UPDATE xiyou_user_arming_profile SET body = ? WHERE user_id = ?");
       pstmt.setInt(1, arming_id);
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
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static void updateRoleArmingProfileFoot(String conStr, int role_id, int arming_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("UPDATE xiyou_user_arming_profile SET foot = ? WHERE user_id = ?");
       pstmt.setInt(1, arming_id);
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
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static User_Arming_Profile_Bean getRoleArmingProfile(String conStr, int role_id) {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     User_Arming_Profile_Bean arming_profile = null;
     try
     {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_user_arming_profile WHERE user_id = ?");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         arming_profile = new User_Arming_Profile_Bean();
         arming_profile.setUser_id(rs.getInt("user_id"));
         arming_profile.setHead(rs.getInt("head"));
         arming_profile.setNeck(rs.getInt("neck"));
         arming_profile.setLeft_hand(rs.getInt("left_hand"));
         arming_profile.setRight_hand(rs.getInt("right_hand"));
         arming_profile.setBody(rs.getInt("body"));
         arming_profile.setFoot(rs.getInt("foot"));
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
       }
       catch (Exception localException6) {
       }
     }
     return arming_profile;
   }
 
   public static YearBean getRolexiuxing(int userid) {
     YearBean yb = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_year_role where role_id=" + userid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         yb = new YearBean();
         yb.setYear(rs.getInt("year"));
         yb.setRole_id(rs.getInt("role_id"));
         yb.setFight(rs.getInt("fight"));
         yb.setOnline(rs.getInt("online"));
         yb.setWabao(rs.getInt("wabao"));
         yb.setQiaobao(rs.getInt("qiaobao"));
         yb.setHuodong(rs.getInt("huodong"));
         yb.setXiaodan(rs.getInt("xiandan"));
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
       }
       catch (Exception localException4) {
       }
     }
     return yb;
   }
 
   public static boolean insertRoleYear(String conStr, YearBean roleyear) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("insert into xiyou_year_role values(?,?,?,?,?,?,?,?)");
       pstmt.setInt(1, roleyear.getRole_id());
       pstmt.setInt(2, roleyear.getOnline());
       pstmt.setInt(3, roleyear.getFight());
       pstmt.setInt(4, roleyear.getWabao());
       pstmt.setInt(5, roleyear.getQiaobao());
       pstmt.setInt(6, roleyear.getHuodong());
       pstmt.setInt(7, roleyear.getXiandan());
       pstmt.setInt(8, roleyear.getYear());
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
 
   public static shj_prize getRoleshanhaijingPrize(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     shj_prize shj = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_npc_role where role_id=?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         shj = new shj_prize();
         shj.setRoleid(roleid);
         shj.setBonus1(rs.getInt("bonus1"));
         shj.setBonus2(rs.getInt("bonus2"));
         shj.setBonus3(rs.getInt("bonus3"));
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
       }
       catch (Exception localException6) {
       }
     }
     return shj;
   }
 
   public static boolean insertRoleSHJPrize(String conStr, shj_prize shj)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("insert into xiyou_npc_role values(?,?,?,?)");
       pstmt.setInt(1, shj.getRoleid());
       pstmt.setInt(2, shj.getBonus1());
       pstmt.setInt(3, shj.getBonus2());
       pstmt.setInt(4, shj.getBonus3());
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
 
   public static ArrayList<SHJ_role_list> getRoleshanhaijing(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_npc_role_list where role_id=?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SHJ_role_list shj = new SHJ_role_list();
         shj.setRoleid(roleid);
         shj.setNpc_id(rs.getInt("npc_id"));
         shj.setSort(rs.getInt("sort"));
         list.add(shj);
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
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static boolean insertRoleSHJ(String conStr, SHJ_role_list shj)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("insert into xiyou_npc_role_list values(?,?,?,now())");
       pstmt.setInt(1, shj.getRoleid());
       pstmt.setInt(2, shj.getNpc_id());
       pstmt.setInt(3, shj.getSort());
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
 
   public static void updateUserGoldCardInfo(int newAreaId, List<JinQuanBean> roleJinquan)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("update goldcard_info set sub_id = ?,userId = ? where id = ?");
 
       for (JinQuanBean jinquan : roleJinquan)
         if (jinquan.getUserid() != 0)
         {
           try
           {
             pstmt.setInt(1, newAreaId);
             pstmt.setInt(2, jinquan.getUserid());
             pstmt.setInt(3, Tools.getInt(jinquan.getOrderId()));
             pstmt.executeUpdate();
           } catch (Exception e) {
             e.printStackTrace();
           }
         }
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
 
   public static List<JinQuanBean> getGoldCardInfo(int areaid)
   {
     ResultSet rs = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     List user_jinquan = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select id,userId from goldcard_info where sub_id = ?");
       pstmt.setInt(1, areaid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         JinQuanBean jinQuan = new JinQuanBean();
         jinQuan.setOrderId(rs.getString("id"));
         jinQuan.setUserid(rs.getInt("userId"));
         user_jinquan.add(jinQuan);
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
       }
       catch (Exception localException6) {
       }
     }
     return user_jinquan;
   }
 
   public static boolean insertUserTranformTQ(String dbname, int roleid, TransformTQBean ttq)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(dbname);
       pstmt = con.prepareStatement(INSERT_USE_TRANSFORM_TQ);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, ttq.getZztimes());
       pstmt.setInt(3, ttq.getLastexp());
       pstmt.setInt(4, ttq.getLastlvl());
       pstmt.setInt(5, ttq.getNowexp());
       pstmt.setInt(6, ttq.getNowlvl());
       pstmt.setInt(7, ttq.getGold());
       pstmt.setInt(8, ttq.getState());
       java.sql.Date date = new java.sql.Date(ttq.getCreation_date().getTime());
       pstmt.setDate(9, date);
       java.sql.Date date2 = new java.sql.Date(ttq.getSuccess_date().getTime());
       pstmt.setDate(10, date2);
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
 
   public static ArrayList<TransformTQBean> getTransformTQList(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_TRANSFORM_TQ_LIST);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         TransformTQBean ttq = new TransformTQBean();
         ttq.setRoleid(rs.getInt("roleid"));
         ttq.setZztimes(rs.getInt("zztimes"));
         ttq.setLastlvl(rs.getInt("lastlvl"));
         ttq.setLastexp(rs.getInt("lastexp"));
         ttq.setNowexp(rs.getInt("nowexp"));
         ttq.setNowlvl(rs.getInt("nowlvl"));
         ttq.setGold(rs.getInt("gold"));
         ttq.setState(rs.getInt("state"));
         ttq.setCreation_date(rs.getDate("creation_date"));
         ttq.setSuccess_date(rs.getDate("success_date"));
         list.add(ttq);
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
 
   public static List<GuaGuaKa_Info> getRoleGuaGuaInfoList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     List list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_sky_guaguaka");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         GuaGuaKa_Info bean = new GuaGuaKa_Info();
         bean.setRole_id(rs.getInt("role_id"));
         bean.setCard_type(rs.getInt("card_type"));
         bean.setNum(rs.getInt("num"));
         bean.setState(rs.getInt("state"));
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
 
   public static void insertRoleGuaGuaKaInfo(String conStr, List<GuaGuaKa_Info> list) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(conStr);
       pstmt = con.prepareStatement("INSERT INTO xiyou_sky_guaguaka(role_id,card_type,num,state,creation_date)VALUES(?,?,?,?,'now()')");
       for (GuaGuaKa_Info bean : list) {
         try {
           pstmt.setInt(1, bean.getRole_id());
           pstmt.setInt(2, bean.getCard_type());
           pstmt.setInt(3, bean.getNum());
           pstmt.setInt(4, bean.getState());
           pstmt.executeUpdate();
         } catch (Exception e) {
           System.out.println("insertRoleGuaGuaKaInfo Exception:roleid = " + bean.getRole_id());
           e.printStackTrace();
         }
       }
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.MigrationDAO
 * JD-Core Version:    0.6.2
 */