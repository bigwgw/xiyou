 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.DialogAction;
 import com.game.xiyou.bean.DialogFinishCon;
 import com.game.xiyou.bean.DialogPrize;
 import com.game.xiyou.bean.DialogReply;
 import com.game.xiyou.bean.MissionBean;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.NpcDialog;
 import com.game.xiyou.bean.NpcDialogPass;
 import com.game.xiyou.bean.PathHelp;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.SiteMissionDialog;
 import com.game.xiyou.bean.SiteNPC;
 import com.game.xiyou.bean.SkillBean;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.UserInfo;
 import com.game.xiyou.bean.UserMission;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.fight.FbManager;
 import com.game.xiyou.fight.JgdyActivity;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.Mission;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.manager.Session;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.Random;
 
 public class MissionDAO
 {
   private static String SELECT_NPC_MISSION = "select a.*,b.* from mission_npc as a,mission as b where a.npc_id = ? and a.mission_id = b.id";
   private static String SELECT_NPC_MISSION_DIALOG = "select * from npc_dialog where npc_id = ? and mission_id = ? and (role_id = 0 or role_id = ?)";
   private static String SELECT_DIALOG_ACTION = "select * from npc_dialog_action where dialog_id = ?";
   private static String SELECT_DIALOG_ACTION1 = "select * from npc_dialog_action where dialog_id = ? and role_id=?";
   private static String SELECT_DIALOG_REPLY = "select * from npc_dialog_reply_con where dialog_id = ?";
 
   private static String SELECT_MISSION = "select a.*,b.* from mission_npc as a,mission as b where a.mission_id = ? and a.mission_id = b.id";
 
   private static String UPDATE_DIALOG_ACTIOIN_FINISH_CON = "UPDATE npc_dialog_action_finish_con set event_id = ? where dialog_id = ? and type_id = ?";
   private static String SELECT_DIALOG_ACTIOIN_FINISH_CON = "select * from npc_dialog_action_finish_con where dialog_id = ?";
   private static String SELECT_DIALOG_ACTIOIN_FINISH_PRIZE = "select * from npc_dialog_action_finish_prize where dialog_id = ?";
   private static String SELECT_DIALOG_ACTIOIN_PROCESS_PRIZE = "select * from npc_dialog_action_process_prize where dialog_id = ?";
 
   private static String SELECT_SITE_DIALOG_ACTIOIN_FINISH_CON = "select * from site_dialog_action_finish_con where dialog_id = ?";
   private static String SELECT_SITE_DIALOG_ACTIOIN_FINISH_PRIZE = "select * from site_dialog_action_finish_prize where dialog_id = ?";
   private static String SELECT_SITE_MISSION_DIALOG = "select * from mission_site_dialog where site_id = ?";
 
   private static String SELECT_USER_MISSION_BY_MID_STATE = "select user_id from user_mission_state where mission_id = ? and mission_state = ?";
   private static String SELECT_PATH_HELP = "select * from xiyou_path_help where mission_id=? and state=?";
   private static String SELECT_USER_ALL_MISSION1 = "select * from user_mission_state where user_id = ?";
   private static String SELECT_USER_MISSION1 = "select * from user_mission_state where user_id = ? and npc_id = ? and mission_id = ?";
   private static String SELECT_USER_MISSION_STATE = "select * from user_mission_state where user_id = ? and mission_id = ?";
   private static String UDPATE_USER_MISSION_STATE = "update user_mission_state set mission_state = ?,npc_id=? where user_id = ? and mission_id = ?";
   private static String UDPATE_USER_MISSION_STATE1 = "update user_mission_state set mission_state = ? where user_id = ? and mission_id = ?";
   private static String INSERT_USER_MISSION_STATE = "insert into user_mission_state(user_id,mission_id,mission_state,npc_id)values(?,?,?,?)";
 
   private static String SELECT_USER_ALL_UNDONE_MISSION = "select a.mission_state,b.* from user_mission_state as a,mission as b where a.user_id = ? and a.mission_state > 0 and a.mission_id = b.id";
   private static String SELECT_MISSION_INFO = "select * from mission where id = ?";
 
   public static String SELECT_STATE_DIALOG = "select * from npc_dialog where mission_id = ? and start_state_id = ? and end_state_id = ?";
   public static String SELECT_STATE_DIALOG_BY_ROLEID = "select * from npc_dialog where mission_id = ? and start_state_id = ? and end_state_id = ? and role_id=?";
   public static String SELECT_SITE_STATE_DIALOG = "select * from site_dialog where mission_id = ? and start_state_id = ? and end_state_id = ?";
 
   public static String SELECT_SITE_DIALOG = "select * from site_dialog where site_id = ?";
   private static String SELECT_SITE_DIALOG_REPLY = "select * from site_dialog_reply where dialog_id = ?";
   private static String DELETE_USER_MISSION = "delete from `user_mission_state` where mission_id = ?";
   private static String DELETE_USER_MISSION_BY_UID = "delete from `user_mission_state` where user_id = ? and mission_id = ?";
 
   private static String INSERT_NPC_DIALOG_BY_ROLE = "insert into npc_dialog(npc_id,mission_id,start_state_id,end_state_id,descr,role_id,message)values(?,?,?,?,?,?,?)";
   private static String INSERT_NPC_DIALOG_ACTION_BY_ROLE = "insert into npc_dialog_action(dialog_id,content,shownpcname,next_state_id,fail_content,role_id)values(?,?,1,?,?,?)";
   private static String INSERT_NPC_DIALOG_PRIZE_CON = "insert into npc_dialog_action_finish_prize (dialog_id,prize_type,prize_event_id,prize_num) values(?,?,?,?)";
 
   private static String INSERT_NPC_DIALOG_REPLY_ACTION_BY_ROLE = "insert into npc_dialog_reply_con(dialog_id,content,next_state_id) values(?,?,?)";
   private static String INSERT_NPC_DIALOG_ACTION_FINISH_CON = "insert into npc_dialog_action_finish_con (dialog_id,type_id,event_id,want,num) values(?,?,?,1,?)";
 
   public static String ADD_DIALOG_PRIZE_LOG = "insert npc_dialog_prize_log(role_id,mission_id,dialog_id,prize_type,prize_event_id,request_count,creation_date) values(?,?,?,?,?,1,now())";
 
   public static String IF_DIALOG_PRIZED = "select * from npc_dialog_prize_log where role_id=? and dialog_id=? and prize_type=? and prize_event_id=?";
 
   public static String GET_DIALOG_PRIZE_REQUEST_COUNT = "select * from npc_dialog_prize_log where role_id=? and dialog_id=? and prize_type=? and prize_event_id=?";
 
   public static String UPDATE_DIALOG_PRIZE_LOG = "update npc_dialog_prize_log set request_count = request_count + 1 where role_id=? and dialog_id=? and prize_type=? and prize_event_id=?";
 
   public static String GET_MISSIONID_BY_DIALOGID = "select * from npc_dialog where id = ?";
 
   public static String CLEAR_DIALOG_PRIZE_LOG_BY_MISSIONID = "delete from npc_dialog_prize_log where role_id = ? and mission_id = ?";
 
   public static String DELETE_DIALOG_PRIZE_LOG_BY_MISSIONID = "delete from npc_dialog_prize_log where role_id = ? ";
 
   public static boolean deleteUserMission(int user_id, int missionid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_USER_MISSION_BY_UID);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, missionid);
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
 
   public static boolean deleteAllUserMission(int missionid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_USER_MISSION);
       pstmt.setInt(1, missionid);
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
 
   public static ArrayList<DialogReply> getSiteDialogReply(int dialogid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_DIALOG_REPLY);
       pstmt.setInt(1, dialogid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         DialogReply bean = new DialogReply();
         bean.setReplyid(rs.getInt("reply_id"));
         bean.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         bean.setNextState(rs.getInt("next_state_id"));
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
 
   public static ArrayList<NpcDialog> getSiteDialog(int site_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_DIALOG);
       pstmt.setInt(1, site_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         NpcDialog bean = new NpcDialog();
         bean.setId(rs.getInt("id"));
         bean.setMissionId(rs.getInt("mission_id"));
         bean.setStart_state(rs.getInt("start_state_id"));
         bean.setEnd_state(rs.getInt("end_state_id"));
         bean.setNext_state_id(rs.getInt("next_state_id"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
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
 
   public static NpcDialog getSiteStateDialog(int missionid, int startstate) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     NpcDialog bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_STATE_DIALOG);
       pstmt.setInt(1, missionid);
       pstmt.setInt(2, startstate);
       pstmt.setInt(3, startstate);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new NpcDialog();
         bean.setId(rs.getInt("id"));
         bean.setMissionId(rs.getInt("mission_id"));
         bean.setStart_state(rs.getInt("start_state_id"));
         bean.setEnd_state(rs.getInt("end_state_id"));
         bean.setNext_state_id(rs.getInt("next_state_id"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("word")));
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
 
   public static NpcDialog getStateDialog(int missionid, int startstate, int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     NpcDialog bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_STATE_DIALOG_BY_ROLEID);
       pstmt.setInt(1, missionid);
       pstmt.setInt(2, startstate);
       pstmt.setInt(3, startstate);
       pstmt.setInt(4, role_id);
 
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new NpcDialog();
         bean.setId(rs.getInt("id"));
         bean.setMissionId(rs.getInt("mission_id"));
         bean.setState_finish_message(Tools.getString_ISO_8859_1_to_gbk(
           rs.getString("message")));
         bean.setStart_state(rs.getInt("start_state_id"));
         bean.setEnd_state(rs.getInt("end_state_id"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString(
           "descr")));
         bean.setNpcid(rs.getInt("npc_id"));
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
 
   public static NpcDialog getStateDialog1(int missionid, int startstate) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     NpcDialog bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_STATE_DIALOG);
       pstmt.setInt(1, missionid);
       pstmt.setInt(2, startstate);
       pstmt.setInt(3, startstate);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new NpcDialog();
         bean.setId(rs.getInt("id"));
         bean.setMissionId(rs.getInt("mission_id"));
         bean.setState_finish_message(Tools.getString_ISO_8859_1_to_gbk(rs.getString("message")));
         bean.setStart_state(rs.getInt("start_state_id"));
         bean.setEnd_state(rs.getInt("end_state_id"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setNpcid(rs.getInt("npc_id"));
         if ((bean.getDescr() != null) && (!bean.getDescr().equals("")))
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
     return bean;
   }
 
   public static NpcDialog getStateDialog(int missionid, int startstate) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     NpcDialog bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_STATE_DIALOG);
       pstmt.setInt(1, missionid);
       pstmt.setInt(2, startstate);
       pstmt.setInt(3, startstate);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new NpcDialog();
         bean.setId(rs.getInt("id"));
         bean.setMissionId(rs.getInt("mission_id"));
         bean.setState_finish_message(Tools.getString_ISO_8859_1_to_gbk(rs.getString("message")));
         bean.setStart_state(rs.getInt("start_state_id"));
         bean.setEnd_state(rs.getInt("end_state_id"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setNpcid(rs.getInt("npc_id"));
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
 
   public static MissionBean getMissionInfo(int id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MissionBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MISSION_INFO);
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new MissionBean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setType(rs.getInt("type"));
         bean.setBonus(Tools.getString_ISO_8859_1_to_gbk(rs.getString("bonus")));
         bean.setStory(Tools.getString_ISO_8859_1_to_gbk(rs.getString("story")));
         bean.setPic(rs.getInt("pic"));
         bean.setBoss(rs.getInt("boss"));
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
 
   public static ArrayList<UserMission> getUserAllMission(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_ALL_MISSION1);
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserMission bean = new UserMission();
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setMissionid(rs.getInt("mission_id"));
         bean.setMissionstate(rs.getInt("mission_state"));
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
 
   public static PathHelp getAllPathHelp(int missionid, int mission_state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     PathHelp bean = new PathHelp();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PATH_HELP);
       pstmt.setInt(1, missionid);
       pstmt.setInt(2, mission_state);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean.setMissionid(rs.getInt("mission_id"));
         bean.setState(rs.getInt("state"));
         bean.setSite1(rs.getInt("site1"));
         bean.setSite2(rs.getInt("site2"));
         bean.setSite3(rs.getInt("site3"));
         bean.setX1(rs.getInt("x1"));
         bean.setX2(rs.getInt("x2"));
         bean.setX3(rs.getInt("x3"));
         bean.setY1(rs.getInt("y1"));
         bean.setY2(rs.getInt("y2"));
         bean.setY3(rs.getInt("y3"));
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
 
   public static UserMission getUserMission(int userid, int npcid, int missionid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserMission bean = new UserMission();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_MISSION1);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, npcid);
       pstmt.setInt(3, missionid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setMissionid(rs.getInt("mission_id"));
         bean.setMissionstate(rs.getInt("mission_state"));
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
 
   public static ArrayList<UserInfo> getUserByMissionState(int mid, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_MISSION_BY_MID_STATE);
       pstmt.setInt(1, mid);
       pstmt.setInt(2, state);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserInfo bean = new UserInfo();
         bean.setId(rs.getInt("user_id"));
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
 
   public static ArrayList<UserMission> getUserAllUnDoneMission(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_ALL_UNDONE_MISSION);
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserMission bean = new UserMission();
         bean.setMissionid(rs.getInt("id"));
         bean.setMissionstate(rs.getInt("mission_state"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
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
 
   public static ArrayList<UserMission> getUserAllUnDoneMission1(int userid, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 0)
         pstmt = con.prepareStatement(SELECT_USER_ALL_UNDONE_MISSION + " and  b.type=0  and a.mission_state>0");
       else if (type == 1)
         pstmt = con.prepareStatement(SELECT_USER_ALL_UNDONE_MISSION + " and  (b.type=4 or b.type=2 or b.type=1) and a.mission_state>0 order by b.type");
       else if (type == 4) {
         pstmt = con.prepareStatement("select a.mission_state,b.* from user_mission_state as a,mission as b where a.user_id = ? and a.mission_id = b.id and b.type=4  order by b.id");
       }
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserMission bean = new UserMission();
         bean.setMissionid(rs.getInt("id"));
         bean.setMissionstate(rs.getInt("mission_state"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setType(rs.getInt("b.type"));
         bean.setPic(rs.getInt("b.pic"));
         bean.setBoss(rs.getInt("b.boss"));
         list.add(bean);
       }
       ArrayList listbase = new ArrayList(list);
 
       if (type == 4) {
         pstmt = con.prepareStatement("select * from mission where type=4 order by id");
       }
       rs = pstmt.executeQuery();
       while (rs.next()) {
         boolean add = true;
         for (UserMission bean : listbase) {
           if (rs.getInt("id") == bean.getMissionid()) {
             add = false;
             break;
           }
         }
         if (add) {
           UserMission bean = new UserMission();
           bean.setMissionid(rs.getInt("id"));
           bean.setMissionstate(0);
           bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
           bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
           bean.setType(rs.getInt("type"));
 
           bean.setPic(rs.getInt("pic"));
           bean.setBoss(rs.getInt("boss"));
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
 
   public static boolean updateUserMission(int userid, int missionid, int missionstate) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UDPATE_USER_MISSION_STATE1);
       pstmt.setInt(1, missionstate);
       pstmt.setInt(2, userid);
       pstmt.setInt(3, missionid);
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
 
   public static boolean updatePaohuanMissionState(int missionid, int missionstate) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update user_mission_state set mission_state = ? where mission_id=?");
       pstmt.setInt(1, missionstate);
       pstmt.setInt(2, missionid);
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
 
   public static boolean updateFinishConEventId(int dialog_id, int type, int event_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_DIALOG_ACTIOIN_FINISH_CON);
       pstmt.setInt(1, event_id);
       pstmt.setInt(2, dialog_id);
       pstmt.setInt(3, type);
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
 
   public static boolean updateUserMission(int userid, int missionid, int missionstate, int npc_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UDPATE_USER_MISSION_STATE);
       pstmt.setInt(1, missionstate);
       pstmt.setInt(2, npc_id);
       pstmt.setInt(3, userid);
       pstmt.setInt(4, missionid);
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
 
   public static boolean insertUserMission(int userid, int missionid, int missionstate, int npc_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_USER_MISSION_STATE);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, missionid);
       pstmt.setInt(3, missionstate);
       pstmt.setInt(4, npc_id);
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
 
   public static UserMission getUserMission(int userid, int missionid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserMission bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_MISSION_STATE);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, missionid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new UserMission();
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setMissionid(rs.getInt("mission_id"));
         bean.setMissionstate(rs.getInt("mission_state"));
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
 
   public static UserMission getUserMissionForNPC555(int userid, int missionid, int missionstate)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     UserMission bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from user_mission_state where user_id=? and mission_id = ? and mission_state = ?");
       pstmt.setInt(1, userid);
       pstmt.setInt(2, missionid);
       pstmt.setInt(3, missionstate);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new UserMission();
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setMissionid(rs.getInt("mission_id"));
         bean.setMissionstate(rs.getInt("mission_state"));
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
 
   public static ArrayList<DialogFinishCon> getSiteFinishDialogCon(int dialogid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_DIALOG_ACTIOIN_FINISH_CON);
       pstmt.setInt(1, dialogid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         DialogFinishCon bean = new DialogFinishCon();
         bean.setEventid(rs.getInt("event_id"));
         bean.setTypeid(rs.getInt("type_id"));
         bean.setWant(rs.getInt("want"));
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
 
   public static ArrayList<SiteMissionDialog> getSiteMissionDialog(int siteid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_MISSION_DIALOG);
       pstmt.setInt(1, siteid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SiteMissionDialog bean = new SiteMissionDialog();
         bean.setMission_id(rs.getInt("mission_id"));
         bean.setSite_id(rs.getInt("site_id"));
         bean.setStart_state(rs.getInt("start_state"));
         bean.setEnd_state(rs.getInt("end_state"));
         bean.setDialog(Tools.getString_ISO_8859_1_to_gbk(rs.getString("dialog")));
         bean.setType(rs.getInt("type") + 1);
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
 
   public static ArrayList<DialogFinishCon> getFinishDialogCon(int dialogid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_DIALOG_ACTIOIN_FINISH_CON);
       pstmt.setInt(1, dialogid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         DialogFinishCon bean = new DialogFinishCon();
         bean.setEventid(rs.getInt("event_id"));
         bean.setTypeid(rs.getInt("type_id"));
         bean.setWant(rs.getInt("want"));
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
 
   public static ArrayList<DialogPrize> getSiteDialogFinishPrize(int dialogid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_DIALOG_ACTIOIN_FINISH_PRIZE);
       pstmt.setInt(1, dialogid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         DialogPrize bean = new DialogPrize();
         bean.setPrizeevent(rs.getInt("prize_event_id"));
         bean.setPrizetype(rs.getInt("prize_type"));
         bean.setPrizenum(rs.getInt("prize_num"));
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
 
   public static ArrayList<DialogPrize> getDialogFinishPrize(int dialogid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_DIALOG_ACTIOIN_FINISH_PRIZE);
       pstmt.setInt(1, dialogid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         DialogPrize bean = new DialogPrize();
         bean.setPrizeevent(rs.getInt("prize_event_id"));
         bean.setPrizetype(rs.getInt("prize_type"));
         bean.setPrizenum(rs.getInt("prize_num"));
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
 
   public static ArrayList<DialogPrize> getDialogProcessPrize(int dialogid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_DIALOG_ACTIOIN_PROCESS_PRIZE);
       pstmt.setInt(1, dialogid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         DialogPrize bean = new DialogPrize();
         bean.setPrizeevent(rs.getInt("prize_event_id"));
         bean.setPrizetype(rs.getInt("prize_type"));
         bean.setPrizenum(rs.getInt("prize_num"));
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
 
   public static ArrayList<DialogReply> getDialogReply(int dialogid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_DIALOG_REPLY);
       pstmt.setInt(1, dialogid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         DialogReply bean = new DialogReply();
         bean.setReplyid(rs.getInt("reply_id"));
         bean.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         bean.setNextState(rs.getInt("next_state_id"));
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
 
   public static DialogAction getDialogAction(int dialogid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     DialogAction bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_DIALOG_ACTION);
       pstmt.setInt(1, dialogid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new DialogAction();
         bean.setDialogid(rs.getInt("dialog_id"));
         bean.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         bean.setUndoContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("fail_content")));
         bean.setNextState(rs.getInt("next_state_id"));
         bean.setShownpcname(rs.getInt("shownpcname"));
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
 
   public static DialogAction getDialogAction1(int dialogid, int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     DialogAction bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_DIALOG_ACTION1);
       pstmt.setInt(1, dialogid);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new DialogAction();
         bean.setDialogid(rs.getInt("dialog_id"));
         bean.setContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("content")));
         bean.setUndoContent(Tools.getString_ISO_8859_1_to_gbk(rs.getString("fail_content")));
         bean.setNextState(rs.getInt("next_state_id"));
         bean.setShownpcname(rs.getInt("shownpcname"));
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
 
   public static ArrayList<NpcDialog> getNpcDialog(int npcid, int missionid, int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_NPC_MISSION_DIALOG);
       pstmt.setInt(1, npcid);
       pstmt.setInt(2, missionid);
       pstmt.setInt(3, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         NpcDialog bean = new NpcDialog();
         bean.setId(rs.getInt("id"));
         bean.setMissionId(rs.getInt("mission_id"));
         bean.setStart_state(rs.getInt("start_state_id"));
         bean.setEnd_state(rs.getInt("end_state_id"));
         bean.setFly_id(rs.getInt("fly_id"));
         bean.setFly_type_in(rs.getInt("fly_type_in"));
         bean.setFly_type_out(rs.getInt("fly_type_out"));
         bean.setNpcid(rs.getInt("npc_id"));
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
 
   public static ArrayList<Integer> getNpcFLy() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from npc_dialog where (fly_type_in >0 or fly_type_out>0)");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         int id = rs.getInt("npc_id");
         list.add(Integer.valueOf(id));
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
 
   public static ArrayList<MissionBean> getNpcMission(int npcid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_NPC_MISSION);
       pstmt.setInt(1, npcid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MissionBean bean = new MissionBean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         if (FbManager.OPEN_FB)
           bean.setType(rs.getInt("b.type"));
         else {
           bean.setType(rs.getInt("type"));
         }
         bean.setDialog(Tools.getString_ISO_8859_1_to_gbk(rs.getString(
           "dialog")));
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
 
   public static ArrayList<MissionBean> getMission(int missionid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MISSION);
       pstmt.setInt(1, missionid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         MissionBean bean = new MissionBean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setType(rs.getInt("type"));
         bean.setDialog(Tools.getString_ISO_8859_1_to_gbk(rs.getString(
           "dialog")));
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
 
   public static int getRandArming(int type, int level) {
     int armingid = 0;
     int randnum = 0;
 
     if (type == 1) {
       if (level == 2) {
         randnum = new Random().nextInt(4);
         if (randnum == 0) {
           armingid = 133;
         }
         if (randnum == 1) {
           armingid = 143;
         }
         if (randnum == 2) {
           armingid = 153;
         }
         if (randnum == 3) {
           armingid = 163;
         }
       }
       if (level == 3) {
         randnum = new Random().nextInt(4);
         if (randnum == 0) {
           armingid = 134;
         }
         if (randnum == 1) {
           armingid = 144;
         }
         if (randnum == 2) {
           armingid = 154;
         }
         if (randnum == 3) {
           armingid = 164;
         }
       }
       if (level == 4) {
         randnum = new Random().nextInt(4);
         if (randnum == 0) {
           armingid = 135;
         }
         if (randnum == 1) {
           armingid = 145;
         }
         if (randnum == 2) {
           armingid = 155;
         }
         if (randnum == 3) {
           armingid = 165;
         }
       }
       if (level == 5) {
         randnum = new Random().nextInt(4);
         if (randnum == 0) {
           armingid = 136;
         }
         if (randnum == 1) {
           armingid = 146;
         }
         if (randnum == 2) {
           armingid = 156;
         }
         if (randnum == 3) {
           armingid = 166;
         }
       }
     }
 
     if (type == 2) {
       if (level == 2) {
         randnum = new Random().nextInt(5);
         if (randnum == 0) {
           armingid = 7;
         }
         if (randnum == 1) {
           armingid = 16;
         }
         if (randnum == 2) {
           armingid = 25;
         }
         if (randnum == 3) {
           armingid = 34;
         }
         if (randnum == 4) {
           armingid = 43;
         }
       }
       if (level == 3) {
         randnum = new Random().nextInt(5);
         if (randnum == 0) {
           armingid = 8;
         }
         if (randnum == 1) {
           armingid = 17;
         }
         if (randnum == 2) {
           armingid = 26;
         }
         if (randnum == 3) {
           armingid = 35;
         }
         if (randnum == 4) {
           armingid = 44;
         }
       }
       if (level == 4) {
         randnum = new Random().nextInt(5);
         if (randnum == 0) {
           armingid = 9;
         }
         if (randnum == 1) {
           armingid = 18;
         }
         if (randnum == 2) {
           armingid = 27;
         }
         if (randnum == 3) {
           armingid = 36;
         }
         if (randnum == 4) {
           armingid = 45;
         }
       }
       if (level == 5) {
         randnum = new Random().nextInt(5);
         if (randnum == 0) {
           armingid = 10;
         }
         if (randnum == 1) {
           armingid = 19;
         }
         if (randnum == 2) {
           armingid = 28;
         }
         if (randnum == 3) {
           armingid = 37;
         }
         if (randnum == 4) {
           armingid = 46;
         }
       }
     }
 
     if (type == 3) {
       if (level == 2) {
         randnum = new Random().nextInt(5);
         if (randnum == 0) {
           armingid = 83;
         }
         if (randnum == 1) {
           armingid = 93;
         }
         if (randnum == 2) {
           armingid = 103;
         }
         if (randnum == 3) {
           armingid = 113;
         }
         if (randnum == 4) {
           armingid = 123;
         }
       }
       if (level == 3) {
         randnum = new Random().nextInt(5);
         if (randnum == 0) {
           armingid = 84;
         }
         if (randnum == 1) {
           armingid = 94;
         }
         if (randnum == 2) {
           armingid = 104;
         }
         if (randnum == 3) {
           armingid = 114;
         }
         if (randnum == 4) {
           armingid = 124;
         }
       }
       if (level == 4) {
         randnum = new Random().nextInt(5);
         if (randnum == 0) {
           armingid = 85;
         }
         if (randnum == 1) {
           armingid = 95;
         }
         if (randnum == 2) {
           armingid = 105;
         }
         if (randnum == 3) {
           armingid = 115;
         }
         if (randnum == 4) {
           armingid = 125;
         }
       }
       if (level == 5) {
         randnum = new Random().nextInt(5);
         if (randnum == 0) {
           armingid = 86;
         }
         if (randnum == 1) {
           armingid = 96;
         }
         if (randnum == 2) {
           armingid = 106;
         }
         if (randnum == 3) {
           armingid = 116;
         }
         if (randnum == 4) {
           armingid = 126;
         }
       }
     }
 
     if (type == 4) {
       if (level == 2) {
         armingid = 73;
       }
       if (level == 3) {
         armingid = 74;
       }
       if (level == 4) {
         armingid = 75;
       }
       if (level == 5) {
         armingid = 76;
       }
     }
 
     if (type == 5) {
       if (level == 2) {
         armingid = 63;
       }
       if (level == 3) {
         armingid = 64;
       }
       if (level == 4) {
         armingid = 65;
       }
       if (level == 5) {
         armingid = 66;
       }
     }
 
     if (type == 6) {
       if (level == 2) {
         armingid = 53;
       }
       if (level == 3) {
         armingid = 54;
       }
       if (level == 4) {
         armingid = 55;
       }
       if (level == 5) {
         armingid = 56;
       }
     }
 
     return armingid;
   }
 
   public static String getFBBonus(int role_id, int fbid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Arming_Bean ab = null;
     Arming_Bean acb = null;
     int armingid = 0;
     int armingClassid = 0;
     StoneBean sb = null;
     String str = new String();
     int randlvl = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (fbid == 1)
       {
         armingClassid = getRandArming(2, 3);
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 3;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 3;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 3;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         ArmingLogic.clearUserArmingsBuf(role_id, ab.getType());
         str = "恭喜您获得了一个镶嵌满3颗宝石的" + ab.getName();
 
         String user_name = RoleLogic.getRoleName(role_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "在打圣兽的任务中得到镶嵌满3颗宝石的" + ab.getName());
       }
       if (fbid == 2)
       {
         armingClassid = getRandArming(3, 3);
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 3;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 3;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 3;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         ArmingLogic.clearUserArmingsBuf(role_id, ab.getType());
         str = "恭喜您获得了一个镶嵌满3颗宝石的" + ab.getName();
 
         String user_name = RoleLogic.getRoleName(role_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "在打圣兽的任务中得到镶嵌满3颗宝石的" + ab.getName());
       }
       if (fbid == 3)
       {
         armingClassid = getRandArming(1, 3);
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 3;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 3;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 3;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         ArmingLogic.clearUserArmingsBuf(role_id, ab.getType());
         str = "恭喜您获得了一个镶嵌满3颗宝石的" + ab.getName();
 
         String user_name = RoleLogic.getRoleName(role_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "在打圣兽的任务中得到镶嵌满3颗宝石的" + ab.getName());
       }
       if (fbid == 4)
       {
         armingClassid = getRandArming(6, 3);
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 3;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 3;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 3;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         ArmingLogic.clearUserArmingsBuf(role_id, ab.getType());
         str = "恭喜您获得了一个镶嵌满3颗宝石的" + ab.getName();
 
         String user_name = RoleLogic.getRoleName(role_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "在打圣兽的任务中得到镶嵌满3颗宝石的" + ab.getName());
       }
       if (fbid == 5)
       {
         armingClassid = getRandArming(2, 4);
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 4;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 4;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 4;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         ArmingLogic.clearUserArmingsBuf(role_id, ab.getType());
         str = "恭喜您获得了一个镶嵌满3颗宝石的" + ab.getName();
 
         String user_name = RoleLogic.getRoleName(role_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "在打圣兽的任务中得到镶嵌满3颗宝石的" + ab.getName());
       }
       if (fbid == 6)
       {
         armingClassid = getRandArming(3, 4);
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 4;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 4;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 4;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         ArmingLogic.clearUserArmingsBuf(role_id, ab.getType());
         str = "恭喜您获得了一个镶嵌满3颗宝石的" + ab.getName();
 
         String user_name = RoleLogic.getRoleName(role_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "在打圣兽的任务中得到镶嵌满3颗宝石的" + ab.getName());
       }
       if (fbid == 7)
       {
         armingClassid = getRandArming(1, 4);
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 4;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 4;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 4;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         ArmingLogic.clearUserArmingsBuf(role_id, ab.getType());
         str = "恭喜您获得了一个镶嵌满3颗宝石的" + ab.getName();
 
         String user_name = RoleLogic.getRoleName(role_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "在打圣兽的任务中得到镶嵌满3颗宝石的" + ab.getName());
       }
 
       if (fbid == 8)
       {
         armingClassid = getRandArming(6, 4);
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 4;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 4;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 4;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         ArmingLogic.clearUserArmingsBuf(role_id, ab.getType());
         str = "恭喜您获得了一个镶嵌满3颗宝石的" + ab.getName();
 
         String user_name = RoleLogic.getRoleName(role_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "在打圣兽的任务中得到镶嵌满3颗宝石的" + ab.getName());
       }
       if (fbid == 9)
       {
         armingClassid = getRandArming(2, 5);
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 5;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 5;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 5;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         ArmingLogic.clearUserArmingsBuf(role_id, ab.getType());
         str = "恭喜您获得了一个镶嵌满3颗宝石的" + ab.getName();
 
         String user_name = RoleLogic.getRoleName(role_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "在打圣兽的任务中得到镶嵌满3颗宝石的" + ab.getName());
       }
       if (fbid == 10)
       {
         armingClassid = getRandArming(3, 5);
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 5;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 5;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 5;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         ArmingLogic.clearUserArmingsBuf(role_id, ab.getType());
         str = "恭喜您获得了一个镶嵌满3颗宝石的" + ab.getName();
 
         String user_name = RoleLogic.getRoleName(role_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "在打圣兽的任务中得到镶嵌满3颗宝石的" + ab.getName());
       }
       if (fbid == 11)
       {
         armingClassid = getRandArming(1, 5);
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 5;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 5;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 5;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         ArmingLogic.clearUserArmingsBuf(role_id, ab.getType());
         str = "恭喜您获得了一个镶嵌满3颗宝石的" + ab.getName();
 
         String user_name = RoleLogic.getRoleName(role_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "在打圣兽的任务中得到镶嵌满3颗宝石的" + ab.getName());
       }
 
       if (fbid == 12)
       {
         armingClassid = getRandArming(6, 5);
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 5;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 5;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         randlvl = new Random().nextInt(3) + 5;
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, randlvl, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         ArmingLogic.clearUserArmingsBuf(role_id, ab.getType());
         str = "恭喜您获得了一个镶嵌满3颗宝石的" + ab.getName();
 
         String user_name = RoleLogic.getRoleName(role_id);
         ChatLogic.sendWordChat("恭喜" + user_name + "在打圣兽的任务中得到镶嵌满3颗宝石的" + ab.getName());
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
     return str;
   }
 
   public static String getFBBonusExt(int role_id, int fbid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ResultSet rs2 = null;
     Arming_Bean ab = null;
     Arming_Bean acb = null;
     int armingid = 0;
     int armingClassid = 0;
     StoneBean sb = null;
     String str = new String();
     int randnum = 0;
     int randlvl = 0;
 
     label6363: 
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (fbid == 101) {
         armingClassid = 183;
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 5, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
         str = str + "获得镶嵌1颗宝石的" + ab.getName();
 
         armingClassid = 184;
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 5, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
         str = str + "," + ab.getName();
 
         armingClassid = 185;
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 5, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
         str = str + "和" + ab.getName();
 
         ArmingLogic.clearUserArmingsBuf(role_id, ab.getType());
       }
 
       if (fbid == 105) {
         armingClassid = 186;
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 6, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
         str = str + "获得镶嵌1颗宝石的" + ab.getName();
 
         armingClassid = 187;
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 6, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
         str = str + "," + ab.getName();
 
         armingClassid = 188;
         acb = ArmingLogic.getArmingClass(armingClassid);
         armingid = ArmingShopDAO.create_Arming_For_User(acb, 1, role_id, 6);
         ab = ArmingLogic.getArmingBeanByID(armingid);
 
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 6, 16);
         ArmingLogic.do_xq(ab, sb, role_id);
         ab = ArmingLogic.getArmingBeanByID(armingid);
         str = str + "和" + ab.getName();
 
         ArmingLogic.clearUserArmingsBuf(role_id, ab.getType());
       }
 
       if (fbid == 102) {
         randnum = new Random().nextInt(4);
         if (randnum == 0) {
           Goods_Logic.userAddGoods(role_id, 68, 1, 60);
           str = "完成10环任务,奖励您一个收妖银葫";
         }
         if (randnum == 1) {
           Goods_Logic.userAddGoods(role_id, 82, 1, 60);
           str = "完成10环任务,奖励您一个强体丹";
         }
 
         if (randnum == 2) {
           Goods_Logic.userAddGoods(role_id, 79, 1, 60);
           str = "完成10环任务,奖励您一个微光之钥";
         }
 
         if (randnum == 3) {
           Goods_Logic.userAddGoods(role_id, 157, 1, 60);
           str = "完成10环任务,奖励您一个原石宝锤";
         }
       }
 
       if (fbid == 103) {
         randnum = new Random().nextInt(4);
         if (randnum == 0) {
           TempLogic.userAddGold(role_id, 200, 43, 1, 1);
           str = "完成20环任务,奖励您200金砖";
         }
 
         if (randnum == 1) {
           Goods_Logic.userAddGoods(role_id, 82, 1, 60);
           str = "完成20环任务,奖励您一个强体丹";
         }
 
         if (randnum == 2) {
           Goods_Logic.userAddGoods(role_id, 80, 1, 60);
           str = "完成20环任务,奖励您一个星光之钥";
         }
 
         if (randnum == 3) {
           Goods_Logic.userAddGoods(role_id, 158, 1, 60);
           str = "完成20环任务,奖励您一个精石宝锤";
         }
       }
 
       if (fbid == 104) {
         randnum = new Random().nextInt(4);
         if (randnum == 0) {
           TempLogic.userAddGold(role_id, 500, 43, 1, 1);
           str = "完成30环任务,奖励您500金砖";
         }
 
         if (randnum == 1) {
           Goods_Logic.userAddGoods(role_id, 69, 1, 60);
           str = "完成30环任务,奖励您一个收仙金葫";
         }
 
         if (randnum == 2) {
           Goods_Logic.userAddGoods(role_id, 81, 1, 60);
           str = "完成30环任务,奖励您一个月光之钥";
         }
 
         if (randnum == 3) {
           Goods_Logic.userAddGoods(role_id, 159, 1, 60);
           str = "完成30环任务,奖励您一个灵石宝锤";
         }
       }
 
       if (fbid == 105) {
         Goods_Logic.userAddGoods(role_id, 87, 1, 61);
         str = "恭喜您获得一个微光宝盒";
         randnum = new Random().nextInt(100);
         if (randnum < 50) {
           Goods_Logic.userAddGoods(role_id, 88, 1, 61);
           str = str + ",一个星光宝盒";
         }
         randnum = new Random().nextInt(100);
         if (randnum < 30) {
           Goods_Logic.userAddGoods(role_id, 89, 1, 61);
           str = str + ",一个月光宝盒";
         }
         Goods_Logic.userAddGoods(role_id, 154, 1, 61);
         str = str + ",一个奇珍原石";
         randnum = new Random().nextInt(100);
         if (randnum < 50) {
           Goods_Logic.userAddGoods(role_id, 155, 1, 61);
           str = str + ",一个奇珍精石";
         }
         randnum = new Random().nextInt(100);
         if (randnum < 30) {
           Goods_Logic.userAddGoods(role_id, 156, 1, 61);
           str = str + ",一个奇珍零石";
         }
         randnum = new Random().nextInt(100);
         if (randnum < 20) {
           Goods_Logic.userAddGoods(role_id, 264, 1, 61);
           str = str + ",一个初级金丹优惠券";
         }
         randnum = new Random().nextInt(100);
         if (randnum < 15) {
           Goods_Logic.userAddGoods(role_id, 265, 1, 61);
           str = str + ",一个高级金丹优惠券";
         }
         randnum = new Random().nextInt(100);
         if (randnum < 10) {
           Goods_Logic.userAddGoods(role_id, 266, 1, 61);
           str = str + ",一个特级金丹优惠券";
         }
         randnum = new Random().nextInt(100);
         if (randnum < 20) {
           Goods_Logic.userAddGoods(role_id, 267, 1, 61);
           str = str + ",一个3级灵珠优惠券";
         }
         randnum = new Random().nextInt(100);
         if (randnum < 15) {
           Goods_Logic.userAddGoods(role_id, 268, 1, 61);
           str = str + ",一个4级灵珠优惠券";
         }
         randnum = new Random().nextInt(100);
         if (randnum < 10) {
           Goods_Logic.userAddGoods(role_id, 269, 1, 61);
           str = str + ",一个5级灵珠优惠券";
         }
 
       }
 
       if (fbid == 108)
       {
         pstmt = con.prepareStatement("select * from xiyou_site_mission_npc  where npcid=2219 and live=1 ");
         rs = pstmt.executeQuery();
         if (rs.next()) {
           pstmt = con.prepareStatement("update xiyou_site_mission_npc set live=0 where npcid=2219");
           pstmt.executeUpdate();
 
           sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 7, 16);
           str = "恭喜您第一个杀掉浪人并回来告诉我,奖励您7级" + sb.getName() + "一个";
 
           String user_name = RoleLogic.getRoleName(role_id);
           ChatLogic.sendWordChat("恭喜" + user_name + "在本轮中第一个杀掉浪人,获得7级" + sb.getName());
           pstmt = con.prepareStatement("update user_mission_state set mission_state=5 where mission_id=295  and user_id <>" + role_id);
           pstmt.executeUpdate();
 
           pstmt = con.prepareStatement("select user_id from user_mission_state  where mission_id=295");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + rs.getString(1));
           }
         }
       }
 
       if (fbid == 109) {
         pstmt = con.prepareStatement("select * from xiyou_site_mission_npc  where npcid=2221 and live=1 ");
         rs = pstmt.executeQuery();
         if (rs.next()) {
           pstmt = con.prepareStatement("update xiyou_site_mission_npc set live=0 where npcid=2221");
           pstmt.executeUpdate();
 
           sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 8, 16);
           str = "恭喜您第一个杀掉武士并回来告诉我,奖励您8级" + sb.getName() + "一个";
 
           String user_name = RoleLogic.getRoleName(role_id);
           ChatLogic.sendWordChat("恭喜" + user_name + "在本轮中第一个杀掉武士,获得8级" + sb.getName());
           pstmt = con.prepareStatement("update user_mission_state set mission_state=8 where mission_id=296 and user_id <>" + role_id);
           pstmt.executeUpdate();
 
           pstmt = con.prepareStatement("select user_id from user_mission_state  where mission_id=296");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + rs.getString(1));
           }
         }
       }
 
       if (fbid == 110) {
         pstmt = con.prepareStatement("select * from xiyou_site_mission_npc  where npcid=2223 and live=1 ");
         rs = pstmt.executeQuery();
         if (rs.next()) {
           pstmt = con.prepareStatement("update xiyou_site_mission_npc set live=0 where npcid=2223");
           pstmt.executeUpdate();
 
           sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 9, 16);
           str = "恭喜您第一个杀掉大名并回来告诉我,奖励您9级" + sb.getName() + "一个";
 
           String user_name = RoleLogic.getRoleName(role_id);
           ChatLogic.sendWordChat("恭喜" + user_name + "在本轮中第一个杀掉大名,获得9级" + sb.getName());
           pstmt = con.prepareStatement("update user_mission_state set mission_state=8 where mission_id=297 and user_id <>" + role_id);
           pstmt.executeUpdate();
           pstmt = con.prepareStatement("select user_id from user_mission_state  where mission_id=297");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + rs.getString(1));
           }
         }
 
       }
 
       if (fbid == 111) {
         pstmt = con.prepareStatement("select * from xiyou_site_mission_npc  where npcid=2226 and live=1 ");
         rs = pstmt.executeQuery();
         if (rs.next()) {
           pstmt = con.prepareStatement("update xiyou_site_mission_npc set live=0 where npcid=2226");
           pstmt.executeUpdate();
 
           sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 10, 16);
           str = "恭喜您第一个杀掉幕府将军并回来告诉我,奖励您10级" + sb.getName() + "一个";
 
           String user_name = RoleLogic.getRoleName(role_id);
           ChatLogic.sendWordChat("恭喜" + user_name + "在本轮中第一个杀掉幕府将军,获得10级" + sb.getName());
           pstmt = con.prepareStatement("update user_mission_state set mission_state=8 where mission_id=298 and user_id <>" + role_id);
           pstmt.executeUpdate();
           pstmt = con.prepareStatement("select user_id from user_mission_state  where mission_id=298");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + rs.getString(1));
           }
         }
 
       }
 
       if (fbid == 112) {
         pstmt = con.prepareStatement("select * from xiyou_site_mission_npc  where npcid=2227 and live=1 ");
         rs = pstmt.executeQuery();
         if (rs.next()) {
           pstmt = con.prepareStatement("update xiyou_site_mission_npc set live=0 where npcid=2227");
           pstmt.executeUpdate();
 
           int goodsid = 0;
           randnum = new Random().nextInt(9);
           if (randnum == 0) {
             goodsid = 169;
           }
           if (randnum == 1) {
             goodsid = 179;
           }
           if (randnum == 2) {
             goodsid = 189;
           }
           if (randnum == 3) {
             goodsid = 199;
           }
           if (randnum == 4) {
             goodsid = 209;
           }
           if (randnum == 5) {
             goodsid = 219;
           }
           if (randnum == 6) {
             goodsid = 229;
           }
           if (randnum == 7) {
             goodsid = 229;
           }
           if (randnum == 8) {
             goodsid = 239;
           }
 
           str = "恭喜您第一个杀掉了今天的天皇,您真是为国争光阿,奖励您10级古书一本";
           Goods_Logic.userAddGoods(role_id, goodsid, 1, 777);
 
           String user_name = RoleLogic.getRoleName(role_id);
           ChatLogic.sendWordChat("恭喜" + user_name + "在本轮中第一个杀掉天皇,抢夺10级古书一本,他真是我们的民族英雄啊!");
           pstmt = con.prepareStatement("update user_mission_state set mission_state=6 where mission_id=299 and user_id <>" + role_id);
           pstmt.executeUpdate();
           pstmt = con.prepareStatement("select user_id from user_mission_state  where mission_id=299");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + rs.getString(1));
           }
         }
 
       }
 
       if ((fbid >= 113) && (fbid <= 120)) {
         pstmt = con.prepareStatement(
           "select  xiyou_religion_member.r_id,xiyou_religion.name,xiyou_user_role.name from xiyou_user_role,xiyou_religion_member,xiyou_religion where xiyou_user_role.id=xiyou_religion_member.user_id and xiyou_religion_member.r_id=xiyou_religion.id and xiyou_user_role.id=" + 
           role_id);
         rs = pstmt.executeQuery();
         if (rs.next()) {
           pstmt = con.prepareStatement("select occupant from jgdy_activity_area");
           rs2 = pstmt.executeQuery();
           while (rs2.next()) {
             if (rs.getInt(1) == rs2.getInt(1)) {
               return "您的教派已经占领一片区域,您不能再获得建国大业功勋了!请一定协助本派继续完成统一大业";
             }
           }
 
           if (!JgdyActivity.isFightTime()) {
             return "现在已经过了活动时间,不能再获得建国大业功勋了!";
           }
 
           int gx = 0;
           if (fbid == 113) {
             gx = 20;
           }
           if (fbid == 114) {
             gx = 30;
           }
           if (fbid == 115) {
             gx = 40;
           }
           if (fbid == 116) {
             gx = 60;
           }
           if (fbid == 117) {
             gx = 70;
           }
           if (fbid == 118) {
             gx = 70;
           }
           if (fbid == 119) {
             gx = 120;
           }
           if (fbid == 120) {
             gx = 180;
           }
           if (fbid == 120) {
             Goods_Logic.userAddGoods(role_id, 87, 1, 61);
             str = "恭喜您获得一个微光宝盒";
             randnum = new Random().nextInt(100);
             if (randnum < 50) {
               Goods_Logic.userAddGoods(role_id, 88, 1, 61);
               str = str + ",一个星光宝盒";
             }
             randnum = new Random().nextInt(100);
             if (randnum < 30) {
               Goods_Logic.userAddGoods(role_id, 89, 1, 61);
               str = str + ",一个月光宝盒";
             }
             Goods_Logic.userAddGoods(role_id, 154, 1, 61);
             str = str + ",一个奇珍原石";
             randnum = new Random().nextInt(100);
             if (randnum < 50) {
               Goods_Logic.userAddGoods(role_id, 155, 1, 61);
               str = str + ",一个奇珍精石";
             }
             randnum = new Random().nextInt(100);
             if (randnum < 30) {
               Goods_Logic.userAddGoods(role_id, 156, 1, 61);
               str = str + ",一个奇珍灵石";
             }
             randnum = new Random().nextInt(100);
             if (randnum < 20) {
               Goods_Logic.userAddGoods(role_id, 264, 1, 61);
               str = str + ",一个初级金丹优惠券";
             }
             randnum = new Random().nextInt(100);
             if (randnum < 15) {
               Goods_Logic.userAddGoods(role_id, 265, 1, 61);
               str = str + ",一个高级金丹优惠券";
             }
             randnum = new Random().nextInt(100);
             if (randnum < 10) {
               Goods_Logic.userAddGoods(role_id, 266, 1, 61);
               str = str + ",一个特级金丹优惠券";
             }
             randnum = new Random().nextInt(100);
             if (randnum < 20) {
               Goods_Logic.userAddGoods(role_id, 267, 1, 61);
               str = str + ",一个3级灵珠优惠券";
             }
             randnum = new Random().nextInt(100);
             if (randnum < 15) {
               Goods_Logic.userAddGoods(role_id, 268, 1, 61);
               str = str + ",一个4级灵珠优惠券";
             }
             randnum = new Random().nextInt(100);
             if (randnum < 10) {
               Goods_Logic.userAddGoods(role_id, 269, 1, 61);
               str = str + ",一个5级灵珠优惠券";
             }
 
           }
 
           pstmt = con.prepareStatement("select * from jgdy_activity_fight_logs where playerid=" + role_id);
           rs2 = pstmt.executeQuery();
 
           if (rs2.next()) {
             pstmt = con.prepareStatement("update jgdy_activity_fight_logs set exploit= exploit+" + gx + " where playerid=" + role_id);
             pstmt.executeUpdate();
           }
           else
           {
             pstmt = con.prepareStatement("insert into jgdy_activity_fight_logs(religionid,playerid,playername,exploit) values(" + rs.getString(1) + "," + role_id + ",'" + 
               Tools.getString_gbk_to_iso(JgdyActivity.getRandName()) + "'," + gx + ")");
             pstmt.executeUpdate();
           }
           str = str + "恭喜您为" + Tools.getString_ISO_8859_1_to_gbk(rs.getString(2)) + "赢得了" + gx + "点建国大业功勋!,继续努力为本派征服中国加油吧!";
         }
       }
       if (fbid == 121)
       {
         if (getMission_fb_bonustime(fbid) >= 1) {
           pstmt = con.prepareStatement("update user_mission_state set mission_state=17 where mission_id=307 and mission_state in (4,5) and user_id <>" + role_id);
 
           pstmt.executeUpdate();
 
           pstmt = con.prepareStatement("select user_id from user_mission_state  where mission_id=307");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + rs.getString(1));
           }
         }
         newMission_fb_bonustime(fbid, role_id);
 
         randnum = new Random().nextInt(100);
         if (randnum < 15) {
           sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 1, 16);
           str = "恭喜您额外获得1颗1级" + sb.getName();
         }
       }
       if (fbid == 122)
       {
         if (getMission_fb_bonustime(fbid) >= 1) {
           pstmt = con.prepareStatement("update user_mission_state set mission_state=18 where mission_id=307 and mission_state in (10,11) and user_id <>" + role_id);
           pstmt.executeUpdate();
           pstmt = con.prepareStatement("select user_id from user_mission_state  where mission_id=307");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + rs.getString(1));
           }
 
         }
 
         newMission_fb_bonustime(fbid, role_id);
 
         randnum = new Random().nextInt(100);
         if (randnum < 15) {
           sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 1, 16);
           str = "恭喜您额外获得1颗1级" + sb.getName();
         }
       }
 
       if (fbid == 123)
       {
         if (getMission_fb_bonustime(fbid) >= 1) {
           pstmt = con.prepareStatement("update user_mission_state set mission_state=19 where mission_id=307 and mission_state in (15,16) and user_id <>" + role_id);
           pstmt.executeUpdate();
           pstmt = con.prepareStatement("select user_id from user_mission_state  where mission_id=307");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + rs.getString(1));
           }
         }
         newMission_fb_bonustime(fbid, role_id);
 
         randnum = new Random().nextInt(100);
         if (randnum < 15) {
           sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 1, 16);
           str = "恭喜您额外获得1颗1级" + sb.getName();
         }
       }
 
       if (fbid == 124)
       {
         if (getMission_fb_bonustime(fbid) >= 1) {
           pstmt = con.prepareStatement("update user_mission_state set mission_state=20 where mission_id=308 and mission_state in(5,6) and user_id <>" + role_id);
           pstmt.executeUpdate();
           pstmt = con.prepareStatement("select user_id from user_mission_state  where mission_id=308");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + rs.getString(1));
           }
         }
         newMission_fb_bonustime(fbid, role_id);
 
         randnum = new Random().nextInt(100);
         if (randnum < 20) {
           sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 1, 16);
           str = "恭喜您额外获得1颗1级" + sb.getName();
         }
       }
 
       if (fbid == 125) {
         if (getMission_fb_bonustime(fbid) >= 1) {
           pstmt = con.prepareStatement("update user_mission_state set mission_state=21 where mission_id=308 and mission_state in (13,14) and user_id <>" + role_id);
           pstmt.executeUpdate();
           pstmt = con.prepareStatement("select user_id from user_mission_state  where mission_id=308");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + rs.getString(1));
           }
         }
         newMission_fb_bonustime(fbid, role_id);
 
         randnum = new Random().nextInt(100);
         if (randnum < 20) {
           sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 1, 16);
           str = "恭喜您额外获得1颗1级" + sb.getName();
         }
       }
       if (fbid == 126) {
         if (getMission_fb_bonustime(fbid) >= 1) {
           pstmt = con.prepareStatement("update user_mission_state set mission_state=22 where mission_id=308 and mission_state in (18,19) and user_id <>" + role_id);
           pstmt.executeUpdate();
           pstmt = con.prepareStatement("select user_id from user_mission_state  where mission_id=308");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + rs.getString(1));
           }
         }
         newMission_fb_bonustime(fbid, role_id);
 
         randnum = new Random().nextInt(100);
         if (randnum < 20) {
           sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 1, 16);
           str = "恭喜您额外获得1颗1级" + sb.getName();
         }
       }
 
       if (fbid == 127)
       {
         if (getMission_fb_bonustime(fbid) >= 1) {
           pstmt = con.prepareStatement("update user_mission_state set mission_state=18 where mission_id=309 and mission_state in (7,8) and user_id <>" + role_id);
           pstmt.executeUpdate();
           pstmt = con.prepareStatement("select user_id from user_mission_state  where mission_id=309");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + rs.getString(1));
           }
         }
 
         newMission_fb_bonustime(fbid, role_id);
 
         randnum = new Random().nextInt(100);
         if (randnum < 25) {
           sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 1, 16);
           str = "恭喜您额外获得1颗1级" + sb.getName();
         }
       }
 
       if (fbid == 128)
       {
         if (getMission_fb_bonustime(fbid) >= 1) {
           pstmt = con.prepareStatement("update user_mission_state set mission_state=19 where mission_id=309 and mission_state in (12,13) and user_id <>" + role_id);
           pstmt.executeUpdate();
           pstmt = con.prepareStatement("select user_id from user_mission_state  where mission_id=309");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + rs.getString(1));
           }
         }
 
         newMission_fb_bonustime(fbid, role_id);
 
         randnum = new Random().nextInt(100);
         if (randnum < 25) {
           sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 1, 16);
           str = "恭喜您额外获得1颗1级" + sb.getName();
         }
       }
 
       if (fbid == 129)
       {
         if (getMission_fb_bonustime(fbid) >= 1) {
           pstmt = con.prepareStatement("update user_mission_state set mission_state=20 where mission_id=309 and mission_state in (16,17) and user_id <>" + role_id);
           pstmt.executeUpdate();
           pstmt = con.prepareStatement("select user_id from user_mission_state  where mission_id=309");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + rs.getString(1));
           }
         }
 
         newMission_fb_bonustime(fbid, role_id);
 
         randnum = new Random().nextInt(100);
         if (randnum < 25) {
           sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 1, 16);
           str = "恭喜您额外获得1颗1级" + sb.getName();
         }
       }
       if (fbid == 130)
       {
         if (getMission_fb_bonustime(fbid) >= 1) {
           pstmt = con.prepareStatement("update user_mission_state set mission_state=18 where mission_id=310 and mission_state in (4,5) and user_id <>" + role_id);
           pstmt.executeUpdate();
           pstmt = con.prepareStatement("select user_id from user_mission_state  where mission_id=310");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + rs.getString(1));
           }
         }
 
         newMission_fb_bonustime(fbid, role_id);
 
         randnum = new Random().nextInt(100);
         if (randnum < 30) {
           sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 1, 16);
           str = "恭喜您额外获得1颗1级" + sb.getName();
         }
       }
       if (fbid == 131)
       {
         if (getMission_fb_bonustime(fbid) >= 1) {
           pstmt = con.prepareStatement("update user_mission_state set mission_state=19 where mission_id=310 and mission_state in (9,10) and user_id <>" + role_id);
           pstmt.executeUpdate();
           pstmt = con.prepareStatement("select user_id from user_mission_state  where mission_id=310");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + rs.getString(1));
           }
         }
 
         newMission_fb_bonustime(fbid, role_id);
 
         randnum = new Random().nextInt(100);
         if (randnum < 30) {
           sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 1, 16);
           str = "恭喜您额外获得1颗1级" + sb.getName();
         }
       }
       if (fbid == 132)
       {
         if (getMission_fb_bonustime(fbid) >= 1) {
           pstmt = con.prepareStatement("update user_mission_state set mission_state=20 where mission_id=310 and mission_state in (16,17) and user_id <>" + role_id);
           pstmt.executeUpdate();
           pstmt = con.prepareStatement("select user_id from user_mission_state  where mission_id=310");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             FluctuantCache.getInstance().terminateCacheObject("getUserAllMission|" + rs.getString(1));
           }
         }
 
         newMission_fb_bonustime(fbid, role_id);
 
         randnum = new Random().nextInt(100);
         if (randnum < 30) {
           sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 1, 16);
           str = "恭喜您额外获得1颗1级" + sb.getName();
         }
       }
       if (fbid == 200)
       {
         Session ses = Session.getSession(role_id);
         int roletype = User.getUserRole(ses.getSid()).getRoletype();
         SkillBean bean = new SkillBean();
         if (roletype == 1) {
           SkillLogic.insertRoleSkill(role_id, 1);
           bean = SkillLogic.getSkillInfo(1);
         } else if (roletype == 3) {
           SkillLogic.insertRoleSkill(role_id, 3);
           bean = SkillLogic.getSkillInfo(3);
         } else if (roletype == 2) {
           SkillLogic.insertRoleSkill(role_id, 5);
           bean = SkillLogic.getSkillInfo(5);
         }
 
         sb = ArmingLogic.create_Rnd_stone_for_user(role_id, 1, 16);
         str = "恭喜您获得" + bean.getName() + "技能";
       }
 
       if (fbid == 201) {
         Session ses = Session.getSession(role_id);
         int roletype = User.getUserRole(ses.getSid()).getRoletype();
         if (roletype == 1) {
           Arming_Bean ab1 = ArmingLogic.getArmingClass(527);
           if (ab1 != null) { if (TempLogic.getUserSpace(ses.getSid()) < ab1.getWeight()) break label6363;
             int a_id = ArmingShopDAO.create_Arming_For_User(ab1, 1, role_id, 6);
             ArmingDAO.eqArming(role_id, ab1.getType(), a_id);
             ArmingLogic.clearUserArmingProBuf(role_id);
             ArmingLogic.clearUserArmingsBuf(role_id, ab1.getType());
             str = "恭喜您获得" + ab1.getName() + "一件"; break label6363; }
         }
         else if (roletype == 3) {
           Arming_Bean ab1 = ArmingLogic.getArmingClass(528);
           if (ab1 != null) { if (TempLogic.getUserSpace(ses.getSid()) < ab1.getWeight()) break label6363;
             int a_id = ArmingShopDAO.create_Arming_For_User(ab1, 1, role_id, 6);
             ArmingDAO.eqArming(role_id, ab1.getType(), a_id);
             ArmingLogic.clearUserArmingProBuf(role_id);
             ArmingLogic.clearUserArmingsBuf(role_id, ab1.getType());
             str = "恭喜您获得" + ab1.getName() + "一件"; break label6363; }
         } else {
           if (roletype != 2) break label6363;
           Arming_Bean ab1 = ArmingLogic.getArmingClass(529);
           if (ab1 != null) { if (TempLogic.getUserSpace(ses.getSid()) < ab1.getWeight()) break label6363;
             int a_id = ArmingShopDAO.create_Arming_For_User(ab1, 1, role_id, 6);
             ArmingDAO.eqArming(role_id, ab1.getType(), a_id);
             ArmingLogic.clearUserArmingProBuf(role_id);
             ArmingLogic.clearUserArmingsBuf(role_id, ab1.getType());
             str = "恭喜您获得" + ab1.getName() + "一件"; }
         }
       }
     } catch (Exception e)
     {
       e.printStackTrace();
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
       catch (Exception localException9)
       {
       }
     }
     finally
     {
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
       } catch (Exception localException12) {
       }
     }
     return str;
   }
 
   public static int getMission_fb_bonustime(int fbid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int ret = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select count(*) from xiyou_mission_fb_bonus where fbid=" + fbid);
       rs = pstmt.executeQuery();
       if (rs.next())
         ret = rs.getInt(1);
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
     return ret;
   }
 
   public static int newMission_fb_bonustime(int fbid, int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int ret = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_mission_fb_bonus(fbid,roleid,creation_date) values(" + fbid + "," + roleid + ",now())");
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
     return ret;
   }
   public static int deleteMission_fb_bonustime() {
     Connection con = null;
     PreparedStatement pstmt = null;
     int ret = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("delete from xiyou_mission_fb_bonus ");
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
     return ret;
   }
 
   public static NpcDialogPass getNPCDialogPass(int dialogid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     NpcDialogPass dia = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from npc_dialog_pass where dialog_id=" + dialogid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         dia = new NpcDialogPass();
         dia.setDialog_id(rs.getInt("dialog_id"));
         dia.setReply_id(rs.getInt("reply_id"));
         dia.setType(rs.getInt("type"));
         dia.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         dia.setX(rs.getInt("x"));
         dia.setY(rs.getInt("y"));
         dia.setSite_id(rs.getInt("site_id"));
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
     return dia;
   }
 
   public static void insertNPCDialogByRole(int roleid, int npc_id, int missionid, int start_state_id, int end_state_id, String descr, int next_state_id, String content, String failcontent, int prize_type, int prize_event_id, int prize_num, int finish_type, int finish_event_id, int finish_num, String message)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     label578: 
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_NPC_DIALOG_BY_ROLE);
       pstmt.setInt(1, npc_id);
       pstmt.setInt(2, missionid);
       pstmt.setInt(3, start_state_id);
       pstmt.setInt(4, end_state_id);
       pstmt.setString(5, Tools.getString_gbk_to_iso(descr));
       pstmt.setInt(6, roleid);
       pstmt.setString(7, Tools.getString_gbk_to_iso(message));
 
       pstmt.executeUpdate();
       pstmt = con.prepareStatement("select LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next()) {
         pstmt = con.prepareStatement(INSERT_NPC_DIALOG_ACTION_BY_ROLE);
         pstmt.setInt(1, rs.getInt(1));
         pstmt.setString(2, 
           Tools.getString_gbk_to_iso(content));
         pstmt.setInt(3, next_state_id);
         pstmt.setString(4, Tools.getString_gbk_to_iso(failcontent));
         pstmt.setInt(5, roleid);
         pstmt.executeUpdate();
         pstmt = con.prepareStatement(
           INSERT_NPC_DIALOG_REPLY_ACTION_BY_ROLE);
         pstmt.setInt(1, rs.getInt(1));
         pstmt.setString(2, Tools.getString_gbk_to_iso("好的"));
         pstmt.setInt(3, next_state_id);
         pstmt.executeUpdate();
         if (prize_type > 0) {
           pstmt = con.prepareStatement(INSERT_NPC_DIALOG_PRIZE_CON);
           pstmt.setInt(1, rs.getInt(1));
           pstmt.setInt(2, prize_type);
           pstmt.setInt(3, prize_event_id);
           pstmt.setInt(4, prize_num);
           pstmt.executeUpdate();
         }
         if (finish_type > 0) {
           pstmt = con.prepareStatement(
             INSERT_NPC_DIALOG_ACTION_FINISH_CON);
           pstmt.setInt(1, rs.getInt(1));
           pstmt.setInt(2, finish_type);
           pstmt.setInt(3, finish_event_id);
           pstmt.setInt(4, finish_num);
           pstmt.executeUpdate();
           if (finish_type != 3) break label578;
           if (!Mission.isPlayerCurMissionKillNpc(roleid, finish_event_id, missionid)) {
             pstmt = con.prepareStatement(
               "delete from xiyou_player_kill_npc_logs where user_id=" + 
               roleid + " and npc_id=" + finish_event_id);
             pstmt.executeUpdate();
           }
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
 
   public static void insertNPCDialogByRole(int roleid, int npc_id, int missionid, int start_state_id, int end_state_id, String descr, int next_state_id, String content, String failcontent, int prize_type, int prize_event_id, int prize_num, int finish_type, int finish_event_id, int finish_num, int prize_type2, int prize_event_id2, int prize_num2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     label647: 
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_NPC_DIALOG_BY_ROLE);
       pstmt.setInt(1, npc_id);
       pstmt.setInt(2, missionid);
       pstmt.setInt(3, start_state_id);
       pstmt.setInt(4, end_state_id);
       pstmt.setString(5, Tools.getString_gbk_to_iso(descr));
       pstmt.setInt(6, roleid);
       pstmt.setString(7, "");
       pstmt.executeUpdate();
       pstmt = con.prepareStatement("select LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next()) {
         pstmt = con.prepareStatement(INSERT_NPC_DIALOG_ACTION_BY_ROLE);
         pstmt.setInt(1, rs.getInt(1));
         pstmt.setString(2, 
           Tools.getString_gbk_to_iso(content));
         pstmt.setInt(3, next_state_id);
         pstmt.setString(4, Tools.getString_gbk_to_iso(failcontent));
         pstmt.setInt(5, roleid);
         pstmt.executeUpdate();
         pstmt = con.prepareStatement(
           INSERT_NPC_DIALOG_REPLY_ACTION_BY_ROLE);
         pstmt.setInt(1, rs.getInt(1));
         pstmt.setString(2, Tools.getString_gbk_to_iso("好的"));
         pstmt.setInt(3, next_state_id);
         pstmt.executeUpdate();
         if (prize_type > 0) {
           pstmt = con.prepareStatement(INSERT_NPC_DIALOG_PRIZE_CON);
           pstmt.setInt(1, rs.getInt(1));
           pstmt.setInt(2, prize_type);
           pstmt.setInt(3, prize_event_id);
           pstmt.setInt(4, prize_num);
           pstmt.executeUpdate();
         }
         if (prize_type2 > 0) {
           pstmt = con.prepareStatement(INSERT_NPC_DIALOG_PRIZE_CON);
           pstmt.setInt(1, rs.getInt(1));
           pstmt.setInt(2, prize_type2);
           pstmt.setInt(3, prize_event_id2);
           pstmt.setInt(4, prize_num2);
           pstmt.executeUpdate();
         }
 
         if (finish_type > 0) {
           pstmt = con.prepareStatement(
             INSERT_NPC_DIALOG_ACTION_FINISH_CON);
           pstmt.setInt(1, rs.getInt(1));
           pstmt.setInt(2, finish_type);
           pstmt.setInt(3, finish_event_id);
           pstmt.setInt(4, finish_num);
           pstmt.executeUpdate();
           if (finish_type != 3) break label647;
           if (!Mission.isPlayerCurMissionKillNpc(roleid, finish_event_id, missionid)) {
             pstmt = con.prepareStatement(
               "delete from xiyou_player_kill_npc_logs where user_id=" + 
               roleid + " and npc_id=" + finish_event_id);
             pstmt.executeUpdate();
           }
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
 
   public static String createPaohuan5(int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ResultSet rs2 = null;
 
     String str = new String();
     String dialog = new String();
     NPCBean npc = null;
     SiteBean site = null;
     int from_npc = 0;
     String from_descr = new String();
     try {
       UserRole ur = User.loadUserRole(role_id);
       if (ur.getLvl() < 10) {
         return "我这儿有份报酬丰厚的跑环任务,等你到10级再来找我吧";
       }
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(
         "select * from user_mission_state where  mission_id in (34,52,53) and user_id=" + 
         role_id);
       rs = pstmt.executeQuery();
       int havehuan = 0;
       while (rs.next()) {
         if (rs.getInt("mission_id") == 34) {
           if (rs.getInt("mission_state") == -1)
             deletePaohuan5(role_id);
           else {
             havehuan = 1;
           }
         }
 
         if (rs.getInt("mission_id") == 52) {
           if (rs.getInt("mission_state") == -1)
             deletePaohuan10(role_id);
           else {
             havehuan = 2;
           }
         }
 
         if (rs.getInt("mission_id") == 53) {
           if (rs.getInt("mission_state") == -1)
             deletePaohuan30(role_id);
           else {
             havehuan = 3;
           }
         }
       }
 
       if (havehuan > 0) {
         switch (havehuan) {
         case 1:
           return "您正在进行五环任务,不能领取新的跑环任务";
         case 2:
           return "您正在进行十环任务,不能领取新的跑环任务";
         case 3:
           return "您正在进行三十环任务,不能领取新的跑环任务";
         }
 
       }
 
       pstmt = con.prepareStatement(
         "select time1 from mission_time where  role_id=" + role_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         VipRoleInfo vip = VipLogic.getUserVipInfo(role_id);
         int maxcount = 3;
         if (vip != null) {
           if (vip.getLevel() >= 4) {
             maxcount = 4;
           }
           if (vip.getLevel() >= 5) {
             maxcount = 5;
           }
           if (vip.getLevel() >= 6) {
             maxcount = 6;
           }
         }
         if (rs.getInt(1) >= maxcount) {
           String str1 = "您今天已经进行过" + maxcount + "次跑环任务了,请明天再来领吧！"; return str1;
         }
         pstmt = con.prepareStatement(
           "update mission_time  set time1=time1+1 where  role_id=" + 
           role_id);
         pstmt.executeUpdate();
       }
       else {
         pstmt = con.prepareStatement(
           "insert into mission_time(role_id,time1) values(" + 
           role_id + ",1)");
         pstmt.executeUpdate();
       }
 
       pstmt = con.prepareStatement("select mission_npc.npc_id,xiyou_site_npc_init.site_id from mission_npc,xiyou_site_npc_init where mission_npc.npc_id=xiyou_site_npc_init.npc_id and  mission_npc.mission_id=34 order by  rand()");
       rs = pstmt.executeQuery();
       pstmt = con.prepareStatement(
         "select dialog from npc_dialog_paohuan where type=1 order by  rand()");
       rs2 = pstmt.executeQuery();
       if (rs.next())
       {
         npc = NPCLogic.getNpcInfo(rs.getInt("npc_id"));
         site = SiteLogic.getSiteInfo(rs.getInt("site_id"));
         if (rs2.next()) {
           dialog = Tools.getString_ISO_8859_1_to_gbk(rs2.getString(
             "dialog"));
           dialog = dialog.replaceAll("npc", 
             "<" + npc.getName() + 
             ">");
           dialog = dialog.replaceAll("site", 
             "<" + site.getName() + 
             ">");
           str = dialog + "(1/5)";
         }
 
         from_npc = npc.getNpcid();
         from_descr = "找到<" + site.getName() + 
           ">的<" + 
           npc.getName() + ">(1/5)";
         insertUserMission(role_id, 34, 1, npc.getNpcid());
       }
 
       if (rs.next())
       {
         npc = NPCLogic.getNpcInfo(rs.getInt("npc_id"));
         site = SiteLogic.getSiteInfo(rs.getInt("site_id"));
         if (rs2.next()) {
           dialog = Tools.getString_ISO_8859_1_to_gbk(rs2.getString(
             "dialog"));
           dialog = dialog.replaceAll("npc", 
             "<" + npc.getName() + 
             ">");
           dialog = dialog.replaceAll("site", 
             "<" + site.getName() + 
             ">");
           dialog = dialog + "(2/5)";
           insertNPCDialogByRole(role_id, from_npc, 34, 1, 1, 
             from_descr, 2, dialog, "", 4, 0, 40, 
             0, 0, 0, 12, 1, 1);
         }
         from_npc = npc.getNpcid();
         from_descr = "找到<" + site.getName() + 
           ">的<" + 
           npc.getName() + ">(2/5)";
       }
       if (rs.next())
       {
         npc = NPCLogic.getNpcInfo(rs.getInt("npc_id"));
         site = SiteLogic.getSiteInfo(rs.getInt("site_id"));
         if (rs2.next()) {
           dialog = Tools.getString_ISO_8859_1_to_gbk(rs2.getString(
             "dialog"));
           dialog = dialog.replaceAll("npc", 
             "<" + npc.getName() + 
             ">");
           dialog = dialog.replaceAll("site", 
             "<" + site.getName() + 
             ">");
           dialog = dialog + "(3/5)";
           insertNPCDialogByRole(role_id, from_npc, 34, 2, 2, 
             from_descr, 3, dialog, "", 4, 0, 50, 
             0, 0, 0, 12, 1, 1);
         }
         from_npc = npc.getNpcid();
         from_descr = "找到<" + site.getName() + 
           ">的<" + 
           npc.getName() + ">(3/5)";
       }
       if (rs.next())
       {
         npc = NPCLogic.getNpcInfo(rs.getInt("npc_id"));
         site = SiteLogic.getSiteInfo(rs.getInt("site_id"));
         if (rs2.next()) {
           dialog = Tools.getString_ISO_8859_1_to_gbk(rs2.getString(
             "dialog"));
           dialog = dialog.replaceAll("npc", 
             "<" + npc.getName() + 
             ">");
           dialog = dialog.replaceAll("site", 
             "<" + site.getName() + 
             ">");
           dialog = dialog + "(4/5)";
 
           insertNPCDialogByRole(role_id, from_npc, 34, 3, 3, 
             from_descr, 4, dialog, "", 4, 0, 60, 
             0, 0, 0, 12, 1, 1);
         }
         from_npc = npc.getNpcid();
         from_descr = "找到<" + site.getName() + 
           ">的<" + 
           npc.getName() + ">(4/5)";
       }
       if (rs.next())
       {
         npc = NPCLogic.getNpcInfo(rs.getInt("npc_id"));
         site = SiteLogic.getSiteInfo(rs.getInt("site_id"));
         if (rs2.next()) {
           dialog = Tools.getString_ISO_8859_1_to_gbk(rs2.getString(
             "dialog"));
           dialog = dialog.replaceAll("npc", 
             "<" + npc.getName() + 
             ">");
           dialog = dialog.replaceAll("site", 
             "<" + site.getName() + 
             ">");
           dialog = dialog + "(5/5)";
 
           insertNPCDialogByRole(role_id, from_npc, 34, 4, 4, 
             from_descr, 5, dialog, "", 4, 0, 70, 
             0, 0, 0, 12, 1, 1);
         }
         from_npc = npc.getNpcid();
         from_descr = "找到<" + site.getName() + 
           ">的<" + 
           npc.getName() + ">(5/5)";
       }
 
       int prize_type = 0;
       int prize_event_id = 0;
       int prize_num = 0;
 
       int randnum = new Random().nextInt(100);
       if (randnum < 60) {
         prize_type = 4;
         prize_num = 200;
       } else if ((randnum >= 60) && (randnum < 90)) {
         prize_type = 12;
         prize_num = 5;
       }
       else {
         prize_type = 2;
         prize_num = 1;
 
         int randnum2 = new Random().nextInt(3);
         if (randnum2 == 0)
           prize_event_id = 38;
         else if (randnum2 == 1)
           prize_event_id = 48;
         else {
           prize_event_id = 58;
         }
       }
 
       insertNPCDialogByRole(role_id, from_npc, 34, 5, 5, 
         from_descr, -1, "恭喜您完成跑五环任务!如果您成为vip可多几次跑环次数，详细内容请查看vip说明", "", 
         prize_type, prize_event_id, prize_num, 0, 0, 
         0, "");
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException16) {
       }
       try {
         pstmt.close();
       } catch (Exception localException17) {
       }
       try {
         con.close();
       }
       catch (Exception localException18)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException19) {
       }
       try {
         pstmt.close();
       } catch (Exception localException20) {
       }
       try {
         con.close();
       }
       catch (Exception localException21)
       {
       }
     }
     return str;
   }
 
   public static String deletePaohuan5(int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ResultSet rs2 = null;
 
     String str = new String();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(
         "delete from user_mission_state  where mission_id=34 and user_id=" + 
         role_id);
       pstmt.executeUpdate();
       pstmt = con.prepareStatement(
         "select id from npc_dialog  where mission_id=34 and role_id=" + 
         role_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         pstmt = con.prepareStatement(
           "delete from npc_dialog_action  where dialog_id=" + 
           rs.getInt("id"));
         pstmt.executeUpdate();
         pstmt = con.prepareStatement(
           "delete from npc_dialog_reply_con  where dialog_id=" + 
           rs.getInt("id"));
         pstmt.executeUpdate();
       }
 
       pstmt = con.prepareStatement(
         "delete from npc_dialog  where mission_id=34 and role_id=" + 
         role_id);
       pstmt.executeUpdate();
 
       str = "您取消了跑五环任务!";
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
     return str;
   }
 
   public static String createPaohuan10(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ResultSet rs2 = null;
 
     String str = new String();
     String dialog = new String();
     NPCBean npc = null;
     SiteBean site = null;
     SiteNPC newnpc = new SiteNPC();
 
     int from_npc = 0;
     String from_descr = new String();
     try {
       ArrayList list = new ArrayList();
       ArrayList dialoglist1 = new ArrayList();
       ArrayList dialoglist2 = new ArrayList();
       UserRole ur = User.loadUserRole(role_id);
 
       if (ur.getLvl() < 15) {
         return "我这儿有份报酬丰厚的跑环任务,您到15级再来找我吧";
       }
 
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(
         "select * from user_mission_state where  mission_id in (34,52,53) and user_id=" + 
         role_id);
       rs = pstmt.executeQuery();
       int havehuan = 0;
       while (rs.next()) {
         if (rs.getInt("mission_id") == 34) {
           if (rs.getInt("mission_state") == -1)
             deletePaohuan5(role_id);
           else {
             havehuan = 1;
           }
         }
 
         if (rs.getInt("mission_id") == 52) {
           if (rs.getInt("mission_state") == -1)
             deletePaohuan10(role_id);
           else {
             havehuan = 2;
           }
         }
 
         if (rs.getInt("mission_id") == 53) {
           if (rs.getInt("mission_state") == -1)
             deletePaohuan30(role_id);
           else {
             havehuan = 3;
           }
         }
       }
 
       if (havehuan > 0) {
         switch (havehuan) {
         case 1:
           return "您正在进行五环任务,不能领取新的跑环任务";
         case 2:
           return "您正在进行十环任务,不能领取新的跑环任务";
         case 3:
           return "您正在进行三十环任务,不能领取新的跑环任务";
         }
 
       }
 
       pstmt = con.prepareStatement(
         "select time1 from mission_time where  role_id=" + role_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         VipRoleInfo vip = VipLogic.getUserVipInfo(role_id);
         int maxcount = 3;
         if (vip != null) {
           if (vip.getLevel() >= 4) {
             maxcount = 4;
           }
           if (vip.getLevel() >= 5) {
             maxcount = 5;
           }
           if (vip.getLevel() >= 6) {
             maxcount = 6;
           }
         }
         if (rs.getInt(1) >= maxcount) {
           String str1 = "您今天已经进行过" + maxcount + "次跑环任务了,请明天再来领吧！"; return str1;
         }
         pstmt = con.prepareStatement(
           "update mission_time  set time1=time1+1 where  role_id=" + 
           role_id);
         pstmt.executeUpdate();
       }
       else {
         pstmt = con.prepareStatement(
           "insert into mission_time(role_id,time1) values(" + 
           role_id + ",1)");
         pstmt.executeUpdate();
       }
 
       pstmt = con.prepareStatement("select mission_npc.npc_id,xiyou_site_npc_init.site_id from mission_npc,xiyou_site_npc_init where mission_npc.npc_id=xiyou_site_npc_init.npc_id and  mission_npc.mission_id=52 order by  rand()");
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         npc = NPCLogic.getNpcInfo(rs.getInt("npc_id"));
         site = SiteLogic.getSiteInfo(rs.getInt("site_id"));
         SiteNPC bean = new SiteNPC();
         bean.setNpcid(rs.getInt("npc_id"));
         bean.setName(npc.getName());
         bean.setSiteid(rs.getInt("site_id"));
         bean.setDescr(site.getName());
         list.add(bean);
       }
       pstmt = con.prepareStatement(
         "select dialog from npc_dialog_paohuan where type=1 order by  rand()");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         dialoglist1.add(Tools.getString_ISO_8859_1_to_gbk(rs.getString(
           "dialog")));
       }
       pstmt = con.prepareStatement(
         "select dialog from npc_dialog_paohuan where type=2 order by  rand()");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         dialoglist2.add(Tools.getString_ISO_8859_1_to_gbk(rs.getString(
           "dialog")));
       }
 
       ArrayList newlist = new ArrayList();
       int randnum = 0;
       int prenum = 0;
       int count = 0;
       while (count < 10) {
         count++;
         randnum = new Random().nextInt(list.size());
         do
         {
           randnum = new Random().nextInt(list.size());
 
           if (count != 1) break; 
         }while ((((SiteNPC)list.get(randnum)).getNpcid() == 251) || 
           (((SiteNPC)list.get(randnum)).getNpcid() == 309));
 
         while (randnum == prenum) {
           randnum = new Random().nextInt(list.size());
         }
         newlist.add((SiteNPC)list.get(randnum));
         prenum = randnum;
       }
       int prize_type = 0;
       int prize_event_id = 0;
       int prize_num = 0;
 
       for (int i = 0; i < newlist.size(); i++) {
         newnpc = (SiteNPC)newlist.get(i);
 
         randnum = new Random().nextInt(dialoglist1.size());
         dialog = (String)dialoglist1.get(randnum);
         dialog = dialog.replaceAll("npc", 
           "<" + newnpc.getName() + 
           ">");
 
         dialog = dialog.replaceAll("site", 
           "<" + newnpc.getDescr() + 
           ">");
 
         if (i == 0) {
           str = dialog;
           insertUserMission(role_id, 52, 1, newnpc.getNpcid());
           from_npc = newnpc.getNpcid();
           from_descr = "找到<" + newnpc.getDescr() + 
             ">的<" + 
             newnpc.getName() + ">(1/10)";
         } else {
           prize_type = 4;
           dialog = dialog + "(" + (i + 1) + "/10)";
           insertNPCDialogByRole(role_id, from_npc, 52, i, i, 
             from_descr, i + 1, dialog, 
             "还没有完成要求吗?", prize_type, 
             prize_event_id, 
             getPaoHuanSilver(i, 2), 0, 0, 0, 12, 1, 1);
           from_npc = newnpc.getNpcid();
           from_descr = "找到<" + newnpc.getDescr() + 
             ">的<" + 
             newnpc.getName() + ">(" + (i + 1) + "/10)";
         }
 
       }
 
       int randnum2 = new Random().nextInt(100);
       if (randnum < 50) {
         prize_type = 4;
         prize_num = 600;
       } else if ((randnum >= 50) && (randnum < 80)) {
         prize_type = 12;
         prize_num = 10;
       } else if ((randnum >= 80) && (randnum < 85))
       {
         prize_type = 2;
         prize_num = 1;
 
         randnum2 = new Random().nextInt(3);
         if (randnum2 == 0)
           prize_event_id = 38;
         else if (randnum2 == 1)
           prize_event_id = 48;
         else {
           prize_event_id = 58;
         }
 
       }
       else
       {
         prize_type = 2;
         prize_num = 1;
 
         randnum2 = new Random().nextInt(3);
         if (randnum2 == 0)
           prize_event_id = 39;
         else if (randnum2 == 1)
           prize_event_id = 49;
         else {
           prize_event_id = 59;
         }
 
       }
 
       randnum = new Random().nextInt(dialoglist2.size());
       dialog = (String)dialoglist2.get(randnum);
       dialog = dialog.replaceAll("npc", "<龙虾>");
 
       insertNPCDialogByRole(role_id, from_npc, 52, 10, 10, 
         from_descr, 11, dialog, 
         "还没有完成要求吗", 
         4, 0, 
         getPaoHuanSilver(10, 2), 0, 0, 0, "");
       insertNPCDialogByRole(role_id, from_npc, 52, 11, 11, 
         "打败10个<龙虾>(最后一环)", -1, "辛苦你了,恭喜您完成了十环任务!如果您成为vip可多几次跑环次数，详细内容请查看vip说明", 
         "您还没有打败10个<龙虾>哦!", 
         prize_type, prize_event_id, 
         prize_num, 3, 144, 10, "您已经打败了10个龙虾,快去交10环任务吧!");
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException16) {
       }
       try {
         pstmt.close();
       } catch (Exception localException17) {
       }
       try {
         con.close();
       }
       catch (Exception localException18)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException19) {
       }
       try {
         pstmt.close();
       } catch (Exception localException20) {
       }
       try {
         con.close();
       } catch (Exception localException21) {
       }
     }
     return str;
   }
 
   public static void deleteMissionTime()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ResultSet rs2 = null;
 
     String str = new String();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update mission_time  set time1=0");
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
 
   public static String createPaohuan30(int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ResultSet rs2 = null;
 
     String str = new String();
     String dialog = new String();
     NPCBean npc = null;
     SiteBean site = null;
     SiteNPC newnpc = new SiteNPC();
 
     int from_npc = 0;
     String from_descr = new String();
     try {
       ArrayList list = new ArrayList();
       ArrayList list2 = new ArrayList();
 
       ArrayList dialoglist1 = new ArrayList();
       ArrayList dialoglist2 = new ArrayList();
       UserRole ur = User.loadUserRole(role_id);
 
       if (ur.getLvl() < 15) {
         return "我这儿有份报酬丰厚的走镖任务,你到25级再来找我吧";
       }
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(
         "select * from user_mission_state where  mission_id in (34,52,53) and user_id=" + 
         role_id);
       rs = pstmt.executeQuery();
       int havehuan = 0;
       while (rs.next()) {
         if (rs.getInt("mission_id") == 34) {
           if (rs.getInt("mission_state") == -1)
             deletePaohuan5(role_id);
           else {
             havehuan = 1;
           }
         }
 
         if (rs.getInt("mission_id") == 52) {
           if (rs.getInt("mission_state") == -1)
             deletePaohuan10(role_id);
           else {
             havehuan = 2;
           }
         }
 
         if (rs.getInt("mission_id") == 53) {
           if (rs.getInt("mission_state") == -1)
             deletePaohuan30(role_id);
           else {
             havehuan = 3;
           }
         }
       }
 
       if (havehuan > 0) {
         switch (havehuan) {
         case 1:
           return "您正在进行五环任务,不能领取新的跑环任务";
         case 2:
           return "您正在进行十环任务,不能领取新的跑环任务";
         case 3:
           return "您正在进行三十环任务,不能领取新的跑环任务";
         }
       }
 
       pstmt = con.prepareStatement(
         "select time1 from mission_time where  role_id=" + role_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         VipRoleInfo vip = VipLogic.getUserVipInfo(role_id);
         int maxcount = 3;
         if (vip != null) {
           if (vip.getLevel() >= 4) {
             maxcount = 4;
           }
           if (vip.getLevel() >= 5) {
             maxcount = 5;
           }
           if (vip.getLevel() >= 6) {
             maxcount = 6;
           }
         }
         if (rs.getInt(1) >= maxcount) {
           return "您今天已经进行过3次跑环任务了,请明天再来领吧！";
         }
         pstmt = con.prepareStatement(
           "update mission_time  set time1=time1+1 where  role_id=" + 
           role_id);
         pstmt.executeUpdate();
       }
       else {
         pstmt = con.prepareStatement(
           "insert into mission_time(role_id,time1) values(" + 
           role_id + ",1)");
         pstmt.executeUpdate();
       }
 
       pstmt = con.prepareStatement(
         "select dialog from npc_dialog_paohuan where type=1 order by  rand()");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         dialoglist1.add(Tools.getString_ISO_8859_1_to_gbk(rs.getString(
           "dialog")));
       }
       pstmt = con.prepareStatement(
         "select dialog from npc_dialog_paohuan where type=2 order by  rand()");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         dialoglist2.add(Tools.getString_ISO_8859_1_to_gbk(rs.getString(
           "dialog")));
       }
 
       pstmt = con.prepareStatement("select mission_npc.npc_id,xiyou_site_npc_init.site_id,mission_npc.level from mission_npc,xiyou_site_npc_init where mission_npc.npc_id=xiyou_site_npc_init.npc_id and  mission_npc.mission_id=53 order by  rand()");
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         npc = NPCLogic.getNpcInfo(rs.getInt("npc_id"));
         site = SiteLogic.getSiteInfo(rs.getInt("site_id"));
         SiteNPC bean = new SiteNPC();
         bean.setNpcid(rs.getInt("npc_id"));
         bean.setName(npc.getName());
         bean.setSiteid(rs.getInt("site_id"));
         bean.setDescr(site.getName());
         String level = new String();
         level = rs.getString("level");
         if (level.substring(0, 1).equals("1")) {
           list.add(bean);
         }
 
       }
 
       ArrayList newlist = new ArrayList();
       int randnum = 0;
       int prenum = 0;
       int count = 0;
       while (count < 15) {
         count++;
         randnum = new Random().nextInt(list.size());
 
         while (randnum == prenum) {
           randnum = new Random().nextInt(list.size());
         }
         newlist.add((SiteNPC)list.get(randnum));
         prenum = randnum;
       }
 
       pstmt = con.prepareStatement("select mission_npc.npc_id,xiyou_site_npc_init.site_id,mission_npc.level from mission_npc,xiyou_site_npc_init where mission_npc.npc_id=xiyou_site_npc_init.npc_id and  mission_npc.mission_id=53 order by  rand()");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         npc = NPCLogic.getNpcInfo(rs.getInt("npc_id"));
         site = SiteLogic.getSiteInfo(rs.getInt("site_id"));
         SiteNPC bean = new SiteNPC();
         bean.setNpcid(rs.getInt("npc_id"));
         bean.setName(npc.getName());
         bean.setSiteid(rs.getInt("site_id"));
         bean.setDescr(site.getName());
         String level = new String();
         level = rs.getString("level");
         if (level.substring(1, 2).equals("1")) {
           list2.add(bean);
         }
       }
       count = 0;
       while (count < 15) {
         count++;
         randnum = new Random().nextInt(list2.size());
         while (randnum == prenum) {
           randnum = new Random().nextInt(list2.size());
         }
         newlist.add((SiteNPC)list2.get(randnum));
         prenum = randnum;
       }
 
       int prize_type = 0;
       int prize_event_id = 0;
       int prize_num = 0;
       int needcortege = 0;
       int needstone = 0;
       NPCBean cortegenpc = null;
 
       randnum = new Random().nextInt(dialoglist2.size());
       String dialog_daren = (String)dialoglist2.get(randnum);
       dialog_daren = dialog_daren.replaceAll("npc", "[c=00ff00]士兵[/c]");
 
       String dialog_zhaoxiang = new String();
       randnum = new Random().nextInt(9);
       switch (randnum) {
       case 0:
         needcortege = 93;
         break;
       case 1:
         needcortege = 94;
         break;
       case 2:
         needcortege = 97;
         break;
       case 3:
         needcortege = 101;
         break;
       case 4:
         needcortege = 102;
         break;
       case 5:
         needcortege = 103;
         break;
       case 6:
         needcortege = 218;
         break;
       case 7:
         needcortege = 219;
         break;
       case 8:
         needcortege = 220;
       }
 
       int npc_daren = 0;
       int npc_zhaoxiang = 0;
       int npc_baoshi = 0;
       for (int i = 0; i < newlist.size(); i++) {
         newnpc = (SiteNPC)newlist.get(i);
 
         randnum = new Random().nextInt(dialoglist1.size());
         dialog = (String)dialoglist1.get(randnum);
         dialog = dialog.replaceAll("npc", 
           "<" + newnpc.getName() + 
           ">");
 
         dialog = dialog.replaceAll("site", 
           "<" + newnpc.getDescr() + 
           ">");
 
         if (i == 0) {
           str = dialog;
           insertUserMission(role_id, 53, 1, newnpc.getNpcid());
           from_npc = newnpc.getNpcid();
           from_descr = "找到<" + newnpc.getDescr() + 
             ">的<" + 
             newnpc.getName() + ">(1/30)";
         } else if ((i > 0) && (i < 10)) {
           prize_type = 4;
           insertNPCDialogByRole(role_id, from_npc, 53, i, i, 
             from_descr, i + 1, dialog, 
             "还没有完成要求吗?", 
             prize_type, prize_event_id, 
             getPaoHuanSilver(i, 3), 0, 0, 0, 12, 1, 1);
           from_npc = newnpc.getNpcid();
           from_descr = "找到<" + newnpc.getDescr() + 
             ">的<" + 
             newnpc.getName() + ">(" + (i + 1) + "/30)";
         }
         else if (i == 10)
         {
           insertNPCDialogByRole(role_id, from_npc, 53, 10, 10, 
             from_descr, 11, 
             "你终于来了!帮我消灭5个<混混>吧!", 
             "还没有完成要求吗", 
             0, 0, 
             0, 0, 0, 0, "");
 
           insertNPCDialogByRole(role_id, from_npc, 53, 11, 11, 
             "打败5个<混混>(10/30)", 12, 
             "辛苦你了,混混们还是很狡猾的!" + dialog, 
             "您还没有打败5个<混混>哦,加油吧!", 
             prize_type, prize_event_id, 
             getPaoHuanSilver(i, 3), 3, 325, 5, "您已经打败了5个混混,快去交任务吧!");
 
           from_npc = newnpc.getNpcid();
           from_descr = "找到<" + newnpc.getDescr() + 
             ">的<" + 
             newnpc.getName() + ">";
         }
         else if ((i > 10) && (i < 20))
         {
           prize_type = 4;
           insertNPCDialogByRole(role_id, from_npc, 53, i + 1, i + 1, 
             from_descr, i + 2, dialog, 
             "还没有完成要求吗?", 
             prize_type, prize_event_id, 
             getPaoHuanSilver(i, 3), 0, 0, 0, "");
           from_npc = newnpc.getNpcid();
           from_descr = "找到<" + newnpc.getDescr() + 
             ">的<" + 
             newnpc.getName() + ">(" + (i + 1) + "/30)";
         }
         else if (i == 20) {
           prize_type = 4;
           cortegenpc = NPCLogic.getNpcInfo(needcortege);
           insertNPCDialogByRole(role_id, from_npc, 53, 21, 21, 
             from_descr, 22, "你终于来了!帮我消灭掉5个龙虾吧!", 
             "还没有完成要求吗?", 
             0, 0, 
             0, 0, 0, 0, "");
 
           insertNPCDialogByRole(role_id, from_npc, 53, 22, 22, 
             "打败5个<龙虾>(20/30)", 23, "哈,您真行,龙虾还是很厉害的!" + dialog, 
             "您还没有打败5个<龙虾>哦,加油吧!", 
             prize_type, prize_event_id, 
             getPaoHuanSilver(i, 3), 3, 
             144, 5, "您已经打败了5个龙虾,快去交任务吧!");
 
           from_npc = newnpc.getNpcid();
           from_descr = "找到<" + newnpc.getDescr() + 
             ">的<" + 
             newnpc.getName() + ">";
         }
         else if (i > 20) {
           prize_type = 4;
           insertNPCDialogByRole(role_id, from_npc, 53, i + 2, i + 2, 
             from_descr, i + 3, dialog, 
             "还没有完成要求吗?", 
             prize_type, prize_event_id, 
             getPaoHuanSilver(i, 3), 0, 0, 0, "");
           from_npc = newnpc.getNpcid();
           from_descr = "找到<" + newnpc.getDescr() + 
             ">的<" + 
             newnpc.getName() + ">(" + (i + 1) + "/30)";
         }
 
       }
 
       randnum = new Random().nextInt(100);
       if (randnum < 45) {
         prize_type = 4;
         prize_num = 2000;
       } else if ((randnum >= 45) && (randnum < 65)) {
         prize_type = 12;
         prize_num = 30;
       } else if ((randnum >= 65) && (randnum < 80)) {
         int randnum3 = new Random().nextInt(3);
 
         prize_type = 2;
         prize_event_id = (randnum3 + 3) * 10 + 9;
         prize_num = 1;
       } else if ((randnum >= 80) && (randnum < 85)) {
         int randnum3 = new Random().nextInt(3);
 
         prize_type = 2;
         prize_event_id = (randnum3 + 3) * 10 + 10;
         prize_num = 1;
       } else if ((randnum >= 85) && (randnum < 90)) {
         int randnum3 = new Random().nextInt(3);
 
         prize_type = 13;
         prize_num = 50;
       } else if ((randnum >= 90) && (randnum < 93))
       {
         prize_type = 2;
         prize_event_id = 131;
         prize_num = 1;
       }
       else if ((randnum >= 93) && (randnum < 96))
       {
         prize_type = 2;
         prize_event_id = 79;
         prize_num = 1;
       }
       else if ((randnum >= 96) && (randnum < 98))
       {
         prize_type = 2;
         prize_event_id = 68;
         prize_num = 1;
       }
       else {
         prize_type = 2;
         prize_event_id = 157;
         prize_num = 1;
       }
 
       insertNPCDialogByRole(role_id, from_npc, 53, 32, 32, 
         from_descr, 33, "帮我干掉黄风岭的5个狼妖吧,这是最后的考验", 
         "还没有完成要求吗?", 
         0, 0, 
         0, 0, 0, 0, "");
 
       insertNPCDialogByRole(role_id, from_npc, 53, 33, 33, 
         "打败5个<狼妖>(最后一环)!", -1, "你终于消灭了5个<狼妖>!恭喜您完成三十环任务!如果您成为vip可多几次跑环次数，详细内容请查看vip说明", 
         "您还没有打败黄风岭的5个<狼妖>哦,加油吧!!", 
         prize_type, prize_event_id, 
         prize_num, 3, 133, 5, "您已经打败了5个狼妖,快去交30环任务吧!");
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
       } catch (Exception localException16) {
       }
       try {
         pstmt.close();
       } catch (Exception localException17) {
       }
       try {
         con.close();
       }
       catch (Exception localException18)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException19) {
       }
       try {
         pstmt.close();
       } catch (Exception localException20) {
       }
       try {
         con.close();
       } catch (Exception localException21) {
       }
     }
     return str;
   }
 
   public static int getPaoHuanSilver(int num, int type) {
     int silver = 0;
     if (type == 1) {
       if (num == 1)
         silver = 100;
       else {
         silver = 100 + (num - 1) * 40;
       }
     }
     if (type == 2) {
       if (num == 1)
         silver = 100;
       else {
         silver = 100 + (num - 1) * 40;
       }
     }
     if (type == 3) {
       if (num == 1)
         silver = 100;
       else if ((num > 1) && (num <= 10))
         silver = 100 + (num - 1) * 40;
       else if ((num > 10) && (num <= 20))
         silver = 460 + (num - 10) * 30;
       else if ((num > 20) && (num <= 29)) {
         silver = 760 + (num - 20) * 20;
       }
 
     }
 
     return silver;
   }
 
   public static String deletePaohuan10(int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ResultSet rs2 = null;
 
     String str = new String();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(
         "delete from user_mission_state  where mission_id=52 and user_id=" + 
         role_id);
       pstmt.executeUpdate();
       pstmt = con.prepareStatement(
         "select id from npc_dialog  where mission_id=52 and role_id=" + 
         role_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         pstmt = con.prepareStatement(
           "delete from npc_dialog_action  where dialog_id=" + 
           rs.getInt("id"));
         pstmt.executeUpdate();
         pstmt = con.prepareStatement(
           "delete from npc_dialog_reply_con  where dialog_id=" + 
           rs.getInt("id"));
         pstmt.executeUpdate();
         pstmt = con.prepareStatement(
           "delete from npc_dialog_action_finish_con   where dialog_id=" + 
           rs.getInt("id"));
         pstmt.executeUpdate();
         pstmt = con.prepareStatement(
           "delete from npc_dialog_action_finish_prize   where dialog_id=" + 
           rs.getInt("id"));
         pstmt.executeUpdate();
       }
       pstmt = con.prepareStatement(
         "delete from npc_dialog  where mission_id=52 and role_id=" + 
         role_id);
       pstmt.executeUpdate();
 
       str = "您放弃了十环任务！";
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
     return str;
   }
 
   public static String deletePaohuan30(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ResultSet rs2 = null;
 
     String str = new String();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(
         "delete from user_mission_state  where mission_id=53 and user_id=" + 
         role_id);
       pstmt.executeUpdate();
       pstmt = con.prepareStatement(
         "select id from npc_dialog  where mission_id=53 and role_id=" + 
         role_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         pstmt = con.prepareStatement(
           "delete from npc_dialog_action  where dialog_id=" + 
           rs.getInt("id"));
         pstmt.executeUpdate();
         pstmt = con.prepareStatement(
           "delete from npc_dialog_reply_con  where dialog_id=" + 
           rs.getInt("id"));
         pstmt.executeUpdate();
         pstmt = con.prepareStatement(
           "delete from npc_dialog_action_finish_con   where dialog_id=" + 
           rs.getInt("id"));
         pstmt.executeUpdate();
         pstmt = con.prepareStatement(
           "delete from npc_dialog_action_finish_prize   where dialog_id=" + 
           rs.getInt("id"));
         pstmt.executeUpdate();
       }
 
       pstmt = con.prepareStatement(
         "delete from npc_dialog  where mission_id=53 and role_id=" + 
         role_id);
       pstmt.executeUpdate();
 
       str = "您放弃了三十环任务！";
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
     return str;
   }
 
   public static String deletePaohuan(int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ResultSet rs2 = null;
 
     String str = new String();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(
         "select * from user_mission_state where  mission_id in (34,52,53) and mission_state>0 and user_id=" + 
         role_id);
       rs = pstmt.executeQuery();
       str = "您没有正在进行的跑环任务可以放弃";
       int havehuan = 0;
       while (rs.next()) {
         if (rs.getInt("mission_id") == 34) {
           deletePaohuan5(role_id);
           havehuan = 1;
         }
         if (rs.getInt("mission_id") == 52) {
           deletePaohuan10(role_id);
           havehuan = 2;
         }
         if (rs.getInt("mission_id") == 53) {
           deletePaohuan30(role_id);
           havehuan = 3;
         }
       }
       if (havehuan > 0) {
         switch (havehuan) {
         case 1:
           str = "您放弃了正在进行五环任务";
           break;
         case 2:
           str = "您放弃了正在进行的十环任务";
           break;
         case 3:
           str = "您放弃了正在进行的三十环任务";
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
       } catch (Exception localException6) {
       }
     }
     return str;
   }
   public static String getStoneName(int type) {
     String name = new String();
     switch (type) {
     case 1:
       name = "钻石";
       break;
     case 2:
       name = "绿宝石";
       break;
     case 3:
       name = "红宝石";
       break;
     case 4:
       name = "蓝宝石";
       break;
     case 5:
       name = "猫眼石";
       break;
     case 6:
       name = "水晶";
       break;
     case 7:
       name = "玛瑙";
       break;
     case 8:
       name = "白玉";
       break;
     case 9:
       name = "琥珀";
       break;
     case 10:
       name = "翡翠";
       break;
     case 11:
       name = "珍珠";
       break;
     case 12:
       name = "天珠";
     }
 
     return name;
   }
 
   public static boolean deleteUserMission(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from `user_mission_state` where user_id = ? and mission_id <> 1  and mission_id  <>17");
       pstmt.setInt(1, user_id);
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
 
   public static MissionBean getMissionInfoByDialogid(int id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MissionBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select a.* from  mission as a,npc_dialog as b where b.id = ? and a.id = b.mission_id");
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new MissionBean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("descr")));
         if (FbManager.OPEN_FB)
           bean.setType(rs.getInt("type"));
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
 
   public static boolean addDialogPrizeLog(int role_id, int mission_id, int dialog_id, int prize_type, int prize_event_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(ADD_DIALOG_PRIZE_LOG);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, mission_id);
       pstmt.setInt(3, dialog_id);
       pstmt.setInt(4, prize_type);
       pstmt.setInt(5, prize_event_id);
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
 
   public static boolean ifDialogPrized(int role_id, int dialog_id, int prize_type, int prize_event_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean flag = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(IF_DIALOG_PRIZED);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, dialog_id);
       pstmt.setInt(3, prize_type);
       pstmt.setInt(4, prize_event_id);
       rs = pstmt.executeQuery();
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
         pstmt.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         rs.close();
       } catch (Exception localException4) {
       }
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return flag;
   }
 
   public static int getDialogPrizeRequestCount(int role_id, int dialog_id, int prize_type, int prize_event_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(GET_DIALOG_PRIZE_REQUEST_COUNT);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, dialog_id);
       pstmt.setInt(3, prize_type);
       pstmt.setInt(4, prize_event_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt("request_count");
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
 
   public static boolean updateDialogPrizeLog(int role_id, int dialog_id, int prize_type, int prize_event_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_DIALOG_PRIZE_LOG);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, dialog_id);
       pstmt.setInt(3, prize_type);
       pstmt.setInt(4, prize_event_id);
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
 
   public static int getMissionIDByDialogID(int dialog_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int mission_id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(GET_MISSIONID_BY_DIALOGID);
       pstmt.setInt(1, dialog_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         mission_id = rs.getInt("mission_id");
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
     return mission_id;
   }
 
   public static boolean clearDialogPrizeLogByMissionID(int role_id, int mission_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(CLEAR_DIALOG_PRIZE_LOG_BY_MISSIONID);
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, mission_id);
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
 
   public static boolean deleteDialogPrizeLogByMissionID(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_DIALOG_PRIZE_LOG_BY_MISSIONID);
       pstmt.setInt(1, role_id);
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.MissionDAO
 * JD-Core Version:    0.6.2
 */