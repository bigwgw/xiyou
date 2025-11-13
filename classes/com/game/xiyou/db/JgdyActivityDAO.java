 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FightResult;
 import com.game.xiyou.bean.Jgdy2StageTimes;
 import com.game.xiyou.bean.Jgdy3StageObj;
 import com.game.xiyou.bean.JgdyActivityArea;
 import com.game.xiyou.bean.JgdyActivityFightLogs;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class JgdyActivityDAO
 {
   private static final String UPDATE_STAGE = "update jgdy_activity set stage = ?";
   private static final String SELECT_FIGHT_TURN = "SELECT stage FROM `jgdy_activity` where state = 0";
   private static final String SELECT_FIGHT_TIMES = "select * from jgdy_activity_area where state = 0 order by fight_date asc limit 1";
   private static final String SELECT_ACTIVITYAREA = "select * from jgdy_activity_area order by id asc";
   private static final String UPDATE_STATE = "update jgdy_activity_area set occupant = ?,occupantname = ?,state = 1 where id = ?";
   private static final String UPDATE_STATE_BY_OCCUPANT = "update jgdy_activity_area set occupant = ?,occupantname = ?,deputy_occupant=?,deputy_occupantname=?,lianjun=? where occupant = ?";
   private static final String UPDATE_STATE_BY_OCCUPANT_1 = "update jgdy_activity_area set deputy_occupant=?,deputy_occupantname=?,lianjun=? where occupant = ?";
   private static final String DELETE_FIGHT_LOGS = "delete from jgdy_activity_fight_logs";
   private static final String SELECT_FIGHT_LOGS = "select * from jgdy_activity_fight_logs where playerid = ?";
   private static final String SELECT_PLYAER_FIGHT_RANK = "select count(playerid) from jgdy_activity_fight_logs where exploit > ?";
   private static final String SELECT_RELIGION_RANK = "SELECT a.religionid,b.name as religion_name,sum(a.exploit) as exploit_sum FROM `jgdy_activity_fight_logs` as a,xiyou_religion as b where a.religionid = b.id group by a.religionid order by exploit_sum desc";
   private static final String SELECT_PK_PLAYER_LIST = "select * From jgdy_activity_fight_logs where playerid <> ? and religionid <> ? and exploit > 10 order by exploit desc limit ?,?";
   private static final String SELECT_PLAYER_PK_COUNT = "SELECT count(actareaid) FROM jgdy_activity_pk_logs where actareaid = ? and (player1 = ? or player2 = ?)";
   private static final String PLAYER_ALREADY_PK = "SELECT * FROM jgdy_activity_pk_logs where actareaid = ? and player1 = ? and player2 = ?";
   private static final String INCREATE_PLAYER_EXPLOIT = "update `jgdy_activity_fight_logs`  set exploit = exploit + ? where playerid = ?";
   private static final String DESCREATE_PLAYER_EXPLOIT = "update `jgdy_activity_fight_logs`  set exploit = exploit - ? where playerid = ?";
   private static final String INSERT_PLAYER_PK_LOGS = "insert into jgdy_activity_pk_logs(actareaid,player1,name1,player2,name2,winer,creation_date)values(?,?,?,?,?,?,now())";
   private static final String INSERT_PLAYER_FIGHT_LOGS = "insert into `jgdy_activity_fight_logs`(religionid,playerid,playername,exploit)values(?,?,?,0)";
   private static final String SELECT_2STAGE_FIGHTTIMES = "SELECT * FROM `jgdy_activity_2stage`";
   private static String SELECT_2STAGE_FIGHT = "SELECT * FROM `jgdy_activity_2stage_matching` where turn = ?";
   private static final String INSERT_2STAGE_MATCHING = "insert into jgdy_activity_2stage_matching(turn,sectid1,sectid2)values(?,?,?)";
   private static final String UPDATE_2STAGE_TURN = "update jgdy_activity_2stage set turn = ?";
   private static final String UPDATE_2STAGE_STATE = "update jgdy_activity_2stage set state = ?";
   public static String SELECT_SECT_FIGHT = "select * from jgdy_activity_2stage_fight_logs where turn = ? and (player1 = ? or player2 = ?) order by creation_date desc";
   public static String INSERT_SECT_PLAYER_FIGHT_LOGS = "insert into jgdy_activity_2stage_fight_logs(turn,player1,name1,player2,name2,winer,winer_sect,creation_date)values(?,?,?,?,?,?,?,now())";
   public static String INSERT_SECT_FIGHT_PLAYER = "insert into jgdy_activity_2stage_fight_player(turn,sectid,playerid)values(?,?,?)";
   private static String SELECT_FIGHT_SECT1 = "SELECT * FROM `jgdy_activity_2stage_matching` where turn = ?";
   private static String UPDATE_WINER = "update jgdy_activity_2stage_matching set winer = ? where turn = ? and sectid1 = ? and sectid2 = ?";
   public static String SELECT_WIN_TIMES = "select count(*) from `jgdy_activity_2stage_fight_logs` where turn = ? and winer_sect = ?";
 
   public static String SELECT_SECT_PLAYER = "select * From jgdy_activity_2stage_fight_player where turn = ?";
 
   public static String SELECT_SECT_PLAYER_BY_SECTID = "SELECT winer,count(winer) as winnum FROM jgdy_activity_2stage_fight_logs where turn = ? and winer_sect = ? group by winer order by winnum desc";
 
   private static String SELECT_STAGE3_FIGHT_PLYAER_JF = "SELECT * FROM `jgdy_activity_3stage_fight_player` order by jf desc,lastupdatetime asc";
   private static String SELECT_STAGE3_FIGHT_PLYAER_JF_BY_SIDE = "SELECT * FROM `jgdy_activity_3stage_fight_player` where side = ? order by jf desc,lastupdatetime asc";
   private static String SELECT_STAGE3_FIGHT = "SELECT * FROM `jgdy_activity_3stage`";
   private static String UPDATE_STAGE3_FIGHT = "update jgdy_activity_3stage set dahan_sect = ?,yizhou_sect = ?";
   private static String UPDATE_STAGE3_FIGHT_WINER = "update jgdy_activity_3stage set winsect = ?";
   public static String SELECT_CHIBI_WIN_TIMES = "select sum(jf) from jgdy_activity_3stage_fight_player where side = ?";
   public static String SELECT_CHIBI_FIGHT_COUNT = "SELECT count(*) FROM `jgdy_activity_3stage_fight_logs` where player1 = ? or player2 = ?";
 
   public static String UPDATE_CHIBI_PLAYER_FIGHT_JF = "update jgdy_activity_3stage_fight_player set jf = jf + ?,lastupdatetime=now() where playerid = ?";
   public static String INSERT_CHIBI_FIGHT_PLAYER = "insert into jgdy_activity_3stage_fight_player(playerid,jf,playername,side)values(?,?,?,?)";
   public static String INSERT_CHIBI_FIGHT = "insert into jgdy_activity_3stage_fight_logs(player1,name1,player2,name2,winer,winer_side,jf,fail_jf,creation_date)values(?,?,?,?,?,?,?,?,now())";
   public static String SELECT_STAGE3_FIGHT_LOGS = "select * from jgdy_activity_3stage_fight_logs where player1 = ? or player2 = ? order by creation_date desc";
 
   public static boolean insertStage3PkFight(int p1, String n1, int p2, String n2, int winer, int winer_side, int jf, int fail_jf)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_CHIBI_FIGHT);
       pstmt.setInt(1, p1);
       pstmt.setString(2, Tools.getString_gbk_to_iso(n1));
       pstmt.setInt(3, p2);
       pstmt.setString(4, Tools.getString_gbk_to_iso(n2));
       pstmt.setInt(5, winer);
       pstmt.setInt(6, winer_side);
       pstmt.setInt(7, jf);
       pstmt.setInt(8, fail_jf);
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
 
   public static boolean insertChiBiFightPlayer(int player, String playername, int jf, int side) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_CHIBI_FIGHT_PLAYER);
       pstmt.setInt(1, player);
       pstmt.setInt(2, jf);
       pstmt.setString(3, Tools.getString_gbk_to_iso(playername));
       pstmt.setInt(4, side);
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
 
   public static boolean increateChiBiPlayerFightJf(int player, int inc_jf) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_CHIBI_PLAYER_FIGHT_JF);
       pstmt.setInt(1, inc_jf);
       pstmt.setInt(2, player);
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
 
   public static int getStage3PlayerFightCount(int playerid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CHIBI_FIGHT_COUNT);
       pstmt.setInt(1, playerid);
       pstmt.setInt(2, playerid);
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
 
   public static int getStage3SieWinTimes(int winer_side) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CHIBI_WIN_TIMES);
       pstmt.setInt(1, winer_side);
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
 
   public static Jgdy3StageObj getJgdy3StageFightTime() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Jgdy3StageObj bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_STAGE3_FIGHT);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new Jgdy3StageObj();
         bean.setDahan_sect(rs.getInt("dahan_sect"));
         bean.setYizhou_sect(rs.getInt("yizhou_sect"));
         bean.setFight_date(rs.getTimestamp("fight_date"));
         bean.setWinersect(rs.getInt("winsect"));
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
 
   public static boolean updateStage3FightWiner(int winsect) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_STAGE3_FIGHT_WINER);
       pstmt.setInt(1, winsect);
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
 
   public static boolean updateStage3Fight(int dahan_sect, int yizhou_sect) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_STAGE3_FIGHT);
       pstmt.setInt(1, dahan_sect);
       pstmt.setInt(2, yizhou_sect);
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
 
   public static ArrayList<FightResult> getStage3PlayerJfBySide(int side) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_STAGE3_FIGHT_PLYAER_JF_BY_SIDE);
       pstmt.setInt(1, side);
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
 
   public static ArrayList<Integer> getStage2AllFightPlayer(int turn) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SECT_PLAYER);
       pstmt.setInt(1, turn);
       rs = pstmt.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("playerid")));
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
 
   public static ArrayList<Integer> getStage2SectFightPlayer(int turn, int sectid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SECT_PLAYER_BY_SECTID);
       pstmt.setInt(1, turn);
       pstmt.setInt(2, sectid);
       rs = pstmt.executeQuery();
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("winer")));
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
 
   public static ArrayList<FightResult> getStage3PlayerJf() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_STAGE3_FIGHT_PLYAER_JF);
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
 
   public static boolean insertPlayerFightLogs(int turnid, int player1, String name1, int player2, String name2, int winer, int winer_sect) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_SECT_PLAYER_FIGHT_LOGS);
       pstmt.setInt(1, turnid);
       pstmt.setInt(2, player1);
       pstmt.setString(3, Tools.getString_gbk_to_iso(name1));
       pstmt.setInt(4, player2);
       pstmt.setString(5, Tools.getString_gbk_to_iso(name2));
       pstmt.setInt(6, winer);
       pstmt.setInt(7, winer_sect);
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
 
   public static int getWinTimes(int turnid, int winer_sect) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_WIN_TIMES);
       pstmt.setInt(1, turnid);
       pstmt.setInt(2, winer_sect);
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
 
   public static boolean updateSectWiner(int turnid, int sectid1, int sectid2, int winer) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_WINER);
       pstmt.setInt(1, winer);
       pstmt.setInt(2, turnid);
       pstmt.setInt(3, sectid1);
       pstmt.setInt(4, sectid2);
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
 
   public static ArrayList<FightResult> getFightResult(int turn) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_FIGHT_SECT1);
       pstmt.setInt(1, turn);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightResult bean = new FightResult();
         bean.setTurnid(rs.getInt("turn"));
         bean.setSect1(rs.getInt("sectid1"));
         bean.setSect2(rs.getInt("sectid2"));
         bean.setWiner(rs.getInt("winer"));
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
 
   public static boolean insertFightPlayer(int turn, int sectid, int player) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_SECT_FIGHT_PLAYER);
       pstmt.setInt(1, turn);
       pstmt.setInt(2, sectid);
       pstmt.setInt(3, player);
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
 
   public static int getUserSectFailCount(int roleid, int turnid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SECT_FIGHT);
       pstmt.setInt(1, turnid);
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
 
   public static int getUserStage3FailCount(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_STAGE3_FIGHT_LOGS);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, roleid);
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
 
   public static int getUserSectWinCount(int roleid, int turnid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SECT_FIGHT);
       pstmt.setInt(1, turnid);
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
 
   public static ArrayList<FightResult> getStage2Fight(int turnid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_2STAGE_FIGHT);
       pstmt.setInt(1, turnid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightResult bean = new FightResult();
         bean.setSect1(rs.getInt("sectid1"));
         bean.setSect2(rs.getInt("sectid2"));
         bean.setWiner(rs.getInt("winer"));
         bean.setTurnid(rs.getInt("turn"));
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
 
   public static Jgdy2StageTimes getJgdy2StageFightTime() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Jgdy2StageTimes bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM `jgdy_activity_2stage`");
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new Jgdy2StageTimes();
         bean.setTurn(rs.getInt("turn"));
         bean.setState(rs.getInt("state"));
         bean.setTurn1Date(rs.getTimestamp("turn1_date"));
         bean.setTurn2Date(rs.getTimestamp("turn2_date"));
         bean.setTurn3Date(rs.getTimestamp("turn3_date"));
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
 
   public static boolean insert2StageMatching(int turn, int sectid1, int sectid2) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into jgdy_activity_2stage_matching(turn,sectid1,sectid2)values(?,?,?)");
       pstmt.setInt(1, turn);
       pstmt.setInt(2, sectid1);
       pstmt.setInt(3, sectid2);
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
 
   public static boolean isPlayerAlreadyPk(int actareaid, int p1, int p2) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM jgdy_activity_pk_logs where actareaid = ? and player1 = ? and player2 = ?");
       pstmt.setInt(1, actareaid);
       pstmt.setInt(2, p1);
       pstmt.setInt(3, p2);
       rs = pstmt.executeQuery();
       if (rs.next());
       while (true) { return true;
 
         pstmt = con.prepareStatement("SELECT * FROM jgdy_activity_pk_logs where actareaid = ? and player1 = ? and player2 = ?");
         pstmt.setInt(1, actareaid);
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
 
   public static int getStage() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT stage FROM `jgdy_activity` where state = 0");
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
 
   public static int getPlayerPkCount(int actareaid, int playerid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT count(actareaid) FROM jgdy_activity_pk_logs where actareaid = ? and (player1 = ? or player2 = ?)");
       pstmt.setInt(1, actareaid);
       pstmt.setInt(2, playerid);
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
 
   public static boolean insertPlayerPkLogs(int actareaid, int player1, String name1, int player2, String name2, int winer) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into jgdy_activity_pk_logs(actareaid,player1,name1,player2,name2,winer,creation_date)values(?,?,?,?,?,?,now())");
       pstmt.setInt(1, actareaid);
       pstmt.setInt(2, player1);
       pstmt.setString(3, Tools.getString_gbk_to_iso(name1));
       pstmt.setInt(4, player2);
       pstmt.setString(5, Tools.getString_gbk_to_iso(name2));
       pstmt.setInt(6, winer);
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
 
   public static ArrayList<JgdyActivityFightLogs> getPlayerPkList(int playerid, int religion, int begin, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * From jgdy_activity_fight_logs where playerid <> ? and religionid <> ? and exploit > 10 order by exploit desc limit ?,?");
       pstmt.setInt(1, playerid);
       pstmt.setInt(2, religion);
       pstmt.setInt(3, begin * length);
       pstmt.setInt(4, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         JgdyActivityFightLogs bean = new JgdyActivityFightLogs();
         bean.setReligion(rs.getInt("religionid"));
         bean.setPlayerid(rs.getInt("playerid"));
         bean.setExploit(rs.getInt("exploit"));
         bean.setPlayername(Tools.getString_ISO_8859_1_to_gbk(rs.getString("playername")));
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
 
   public static boolean increatePlyaerExploit(int playerid, int exploit) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `jgdy_activity_fight_logs`  set exploit = exploit + ? where playerid = ?");
       pstmt.setInt(1, exploit);
       pstmt.setInt(2, playerid);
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
 
   public static boolean descreatePlyaerExploit(int playerid, int exploit) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `jgdy_activity_fight_logs`  set exploit = exploit - ? where playerid = ?");
       pstmt.setInt(1, exploit);
       pstmt.setInt(2, playerid);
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
 
   public static boolean insertPlayerFightLogs(int religionid, int playerid, String playername) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into `jgdy_activity_fight_logs`(religionid,playerid,playername,exploit)values(?,?,?,0)");
       pstmt.setInt(1, religionid);
       pstmt.setInt(2, playerid);
       pstmt.setString(3, Tools.getString_gbk_to_iso(playername));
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
 
   public static boolean clearFightLogs() {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from jgdy_activity_fight_logs");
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
 
   public static boolean updateStage2State(int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update jgdy_activity_2stage set state = ?");
       pstmt.setInt(1, state);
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
 
   public static boolean updateStage2Turn(int turn) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update jgdy_activity_2stage set turn = ?");
       pstmt.setInt(1, turn);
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
 
   public static boolean updateStage(int stage) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update jgdy_activity set stage = ?");
       pstmt.setInt(1, stage);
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
 
   public static boolean updateFightEnd(int id, int occupant, String occupantname) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update jgdy_activity_area set occupant = ?,occupantname = ?,state = 1 where id = ?");
       pstmt.setInt(1, occupant);
       pstmt.setString(2, Tools.getString_gbk_to_iso(occupantname));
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
 
   public static boolean updateOccupantByOccupant(int failoccupant, int occupant, String occupantname, int deputy_occupant, String deputy_occupantname, int lianjun) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update jgdy_activity_area set occupant = ?,occupantname = ?,deputy_occupant=?,deputy_occupantname=?,lianjun=? where occupant = ?");
       pstmt.setInt(1, occupant);
       pstmt.setString(2, Tools.getString_gbk_to_iso(occupantname));
       pstmt.setInt(3, deputy_occupant);
       pstmt.setString(4, Tools.getString_gbk_to_iso(deputy_occupantname));
       pstmt.setInt(5, lianjun);
       pstmt.setInt(6, failoccupant);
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
 
   public static boolean updateOccupantByOccupant1(int occupant, int deputy_occupant, String deputy_occupantname, int lianjun) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update jgdy_activity_area set deputy_occupant=?,deputy_occupantname=?,lianjun=? where occupant = ?");
       pstmt.setInt(1, deputy_occupant);
       pstmt.setString(2, Tools.getString_gbk_to_iso(deputy_occupantname));
       pstmt.setInt(3, lianjun);
       pstmt.setInt(4, occupant);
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
 
   public static ArrayList<JgdyActivityFightLogs> getJgdyReligionRank() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT a.religionid,b.name as religion_name,sum(a.exploit) as exploit_sum FROM `jgdy_activity_fight_logs` as a,xiyou_religion as b where a.religionid = b.id group by a.religionid order by exploit_sum desc");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         JgdyActivityFightLogs bean = new JgdyActivityFightLogs();
         bean.setReligion(rs.getInt("religionid"));
         bean.setExploit(rs.getInt("exploit_sum"));
         bean.setReligionName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("religion_name")));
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
 
   public static int getJgdyActivityFightRank(int exploit) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(playerid) from jgdy_activity_fight_logs where exploit > ?");
       pstmt.setInt(1, exploit);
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
 
   public static JgdyActivityFightLogs getJgdyActivityFightLogsByUid(int playerid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     JgdyActivityFightLogs bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from jgdy_activity_fight_logs where playerid = ?");
       pstmt.setInt(1, playerid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new JgdyActivityFightLogs();
         bean.setReligion(rs.getInt("religionid"));
         bean.setPlayerid(rs.getInt("playerid"));
         bean.setPlayername(Tools.getString_ISO_8859_1_to_gbk(rs.getString("playername")));
         bean.setExploit(rs.getInt("exploit"));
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
 
   public static JgdyActivityArea getJgdyActivityFightTime() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     JgdyActivityArea bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from jgdy_activity_area where state = 0 order by fight_date asc limit 1");
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new JgdyActivityArea();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setOccupant(rs.getInt("occupant"));
         bean.setOccupantname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("occupantname")));
         bean.setDeputy_occupant(rs.getInt("deputy_occupant"));
         bean.setDeputy_occupantname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("deputy_occupantname")));
         bean.setFight_date(rs.getTimestamp("fight_date"));
         bean.setLianjun(rs.getInt("lianjun"));
         bean.setState(rs.getInt("state"));
         bean.setSiteid(rs.getInt("siteid"));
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
 
   public static ArrayList<JgdyActivityArea> getJgdyActivityArea()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from jgdy_activity_area order by id asc");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         JgdyActivityArea bean = new JgdyActivityArea();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setOccupant(rs.getInt("occupant"));
         bean.setOccupantname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("occupantname")));
         bean.setDeputy_occupant(rs.getInt("deputy_occupant"));
         bean.setDeputy_occupantname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("deputy_occupantname")));
         bean.setFight_date(rs.getTimestamp("fight_date"));
         bean.setLianjun(rs.getInt("lianjun"));
         bean.setState(rs.getInt("state"));
         bean.setSiteid(rs.getInt("siteid"));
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.JgdyActivityDAO
 * JD-Core Version:    0.6.2
 */