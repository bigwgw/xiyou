 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MAF_Cortege_Brief;
 import com.game.xiyou.bean.MAF_FightResult;
 import com.game.xiyou.bean.MAF_Player_Brief;
 import com.game.xiyou.bean.MatchSchedule;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.io.PrintStream;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.List;
 
 public class MAF_DAO
 {
   private static final String UPDATE_ARENA_SCHEDULE_STATE = "UPDATE `arena_schedule` SET state = ? WHERE match_id = ?";
   private static final String SELECT_ARENA_SCHEDULE = "SELECT *, UNIX_TIMESTAMP() AS srvtime FROM arena_schedule WHERE match_id=?";
   private static final String UPDATE_MASTER_SINGLE_PLAYER_AWARDED = "UPDATE `d_game_maf_single_player` SET awarded = 1 WHERE game_times = ? AND area_id = ? AND role_id = ?";
   private static final String UPDATE_MASTER_RELIGION_PLAYER_AWARDED = "UPDATE `d_game_maf_religion_player` SET awarded = 1 WHERE game_times = ? AND area_id = ? AND role_id = ?";
   private static final String UPDATE_MASTER_CHIBI_PLAYER_AWARDED = "UPDATE `d_game_maf_chibi_player` SET awarded = 1 WHERE game_times = ? AND area_id = ? AND role_id = ?";
   private static final String UPDATE_MASTER_SINGLE_PLAYER_AWARDED_M = "UPDATE `d_game_maf_single_player_m` SET awarded = 1 WHERE game_times = ? AND area_id = ? AND role_id = ?";
   private static final String UPDATE_MASTER_RELIGION_PLAYER_AWARDED_M = "UPDATE `d_game_maf_religion_player_m` SET awarded = 1 WHERE game_times = ? AND area_id = ? AND role_id = ?";
   private static final String UPDATE_MASTER_CHIBI_PLAYER_AWARDED_M = "UPDATE `d_game_maf_chibi_player_m` SET awarded = 1 WHERE game_times = ? AND area_id = ? AND role_id = ?";
   private static final String INSERT_MASTER_PLAYER_BRIEF = "INSERT INTO d_game_maf_player_brief(areaid, roleid, name, lvl, header, type, style, horse_name, horse_lvl, horse_transform, cortege1_name, cortege1_lvl, cortege1_style, cortege1_transform, cortege2_name, cortege2_lvl, cortege2_style, cortege2_transform, cortege3_name, cortege3_lvl, cortege3_style, cortege3_transform, player_transform)values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
   private static final String UPDATE_MASTER_PLAYER_BRIEF = "UPDATE d_game_maf_player_brief SET lvl = ?, header = ?, type = ?, style = ?, horse_name = ?, horse_lvl = ?, horse_transform = ?, cortege1_name = ?, cortege1_lvl = ?, cortege1_style = ?, cortege1_transform = ?, cortege2_name = ?, cortege2_lvl = ?, cortege2_style = ?, cortege2_transform = ?, cortege3_name = ?, cortege3_lvl = ?, cortege3_style = ?, cortege3_transform = ? WHERE areaid = ? AND roleid = ?";
   private static final String SELECT_MASTER_PLAYER_BRIEF = "SELECT * FROM d_game_maf_player_brief WHERE areaid = ? AND roleid = ?";
   private static final String SELECT_MASTER_SINGLE_FIGHT_LOG = "SELECT * FROM d_game_maf_single_fight_logs WHERE game_times = ? ORDER BY creation_date DESC";
   private static final String SELECT_MASTER_SINGLE_FIGHT_LOG_M = "SELECT * FROM d_game_maf_single_fight_logs_m WHERE game_times = ? ORDER BY creation_date DESC";
   private static final String SELECT_MASTER_RELIGION_FIGHT_LOG = "SELECT * FROM d_game_maf_religion_fight_logs WHERE game_times = ? ORDER BY creation_date DESC";
   private static final String SELECT_MASTER_RELIGION_FIGHT_LOG_M = "SELECT * FROM d_game_maf_religion_fight_logs_m WHERE game_times = ? ORDER BY creation_date DESC";
   private static final String SELECT_MASTER_CHIBI_FIGHT_LOG = "SELECT * FROM d_game_maf_chibi_fight_logs WHERE game_times = ? ORDER BY creation_date DESC";
   private static final String SELECT_MASTER_CHIBI_FIGHT_LOG_M = "SELECT * FROM d_game_maf_chibi_fight_logs_m WHERE game_times = ? ORDER BY creation_date DESC";
 
   public static void updateScheduleState(int match_id, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("UPDATE `arena_schedule` SET state = ? WHERE match_id = ?");
       pstmt.setInt(1, state);
       pstmt.setInt(2, match_id);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return;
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
   }
 
   public static MatchSchedule getArenaSchedule(int match_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MatchSchedule schedule = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("SELECT *, UNIX_TIMESTAMP() AS srvtime FROM arena_schedule WHERE match_id=?");
       pstmt.setInt(1, match_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         schedule = new MatchSchedule();
         schedule.setId(rs.getInt("match_id"));
         schedule.setTimes(rs.getInt("times"));
         schedule.setRnd(rs.getInt("round"));
         schedule.setState(rs.getInt("state"));
         schedule.setBegin(rs.getTimestamp("begin_time"));
         schedule.setEnd(rs.getTimestamp("end_time"));
         schedule.setServer(rs.getInt("server_id"));
         schedule.setDeviation(System.currentTimeMillis() - rs.getLong("srvtime") * 1000L);
         schedule.setGame_mode(rs.getInt("game_mode"));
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
     return schedule;
   }
 
   public static void updateMasterAwarded(int match_id, int gameTimes, int game_mode, int areaid, int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       if (1 == match_id)
       {
         if (game_mode == 1)
         {
           pstmt = con.prepareStatement("UPDATE `d_game_maf_single_player_m` SET awarded = 1 WHERE game_times = ? AND area_id = ? AND role_id = ?");
         }
         else
         {
           pstmt = con.prepareStatement("UPDATE `d_game_maf_single_player` SET awarded = 1 WHERE game_times = ? AND area_id = ? AND role_id = ?");
         }
       }
       else if (2 == match_id)
       {
         if (game_mode == 1)
         {
           pstmt = con.prepareStatement("UPDATE `d_game_maf_religion_player_m` SET awarded = 1 WHERE game_times = ? AND area_id = ? AND role_id = ?");
         }
         else
         {
           pstmt = con.prepareStatement("UPDATE `d_game_maf_religion_player` SET awarded = 1 WHERE game_times = ? AND area_id = ? AND role_id = ?");
         }
       }
       else if (3 == match_id)
       {
         if (game_mode == 1)
         {
           pstmt = con.prepareStatement("UPDATE `d_game_maf_chibi_player_m` SET awarded = 1 WHERE game_times = ? AND area_id = ? AND role_id = ?");
         }
         else
         {
           pstmt = con.prepareStatement("UPDATE `d_game_maf_chibi_player` SET awarded = 1 WHERE game_times = ? AND area_id = ? AND role_id = ?");
         }
       }
       else
       {
         System.out.println("MAF CLIENT DEBUG:MAF_DAO.updateAwarded:invalid input match id = " + match_id);
       }while (true) { return;
 
         pstmt.setInt(1, gameTimes);
         pstmt.setInt(2, areaid);
         pstmt.setInt(3, roleid);
         pstmt.executeUpdate();
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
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
   }
 
   public static void intsertMasterPlayerBrief(MAF_Player_Brief brief)
   {
     int iCnt = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("INSERT INTO d_game_maf_player_brief(areaid, roleid, name, lvl, header, type, style, horse_name, horse_lvl, horse_transform, cortege1_name, cortege1_lvl, cortege1_style, cortege1_transform, cortege2_name, cortege2_lvl, cortege2_style, cortege2_transform, cortege3_name, cortege3_lvl, cortege3_style, cortege3_transform, player_transform)values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
 
       pstmt.setInt(1, brief.getAreaId());
       pstmt.setInt(2, brief.getRoleId());
 
       pstmt.setString(3, Tools.getString_gbk_to_iso(brief.getName()));
       pstmt.setString(4, Tools.getString_gbk_to_iso(brief.getLvl()));
       pstmt.setString(5, Tools.getString_gbk_to_iso(brief.getHeader()));
       pstmt.setString(6, Tools.getString_gbk_to_iso(brief.getType()));
       pstmt.setString(7, Tools.getString_gbk_to_iso(brief.getFightStyle()));
       pstmt.setString(8, Tools.getString_gbk_to_iso(brief.getHorseName()));
       pstmt.setString(9, Tools.getString_gbk_to_iso(brief.getHorseLvl()));
       pstmt.setInt(10, brief.getHorse_transform());
 
       for (iCnt = 0; iCnt < 3; iCnt++)
       {
         if (brief.getCorteg(iCnt) == null)
         {
           pstmt.setString(iCnt * 4 + 11, "NULL");
           pstmt.setString(iCnt * 4 + 12, "NULL");
           pstmt.setString(iCnt * 4 + 13, "NULL");
           pstmt.setInt(iCnt * 4 + 14, 0);
         }
         else
         {
           pstmt.setString(iCnt * 4 + 11, Tools.getString_gbk_to_iso(brief.getCorteg(iCnt).getName()));
           pstmt.setString(iCnt * 4 + 12, Tools.getString_gbk_to_iso(brief.getCorteg(iCnt).getLvl()));
           pstmt.setString(iCnt * 4 + 13, Tools.getString_gbk_to_iso(brief.getCorteg(iCnt).getFightStyle()));
           pstmt.setInt(iCnt * 4 + 14, brief.getCorteg(iCnt).getTransform());
         }
       }
       pstmt.setInt(23, brief.getPlayer_transform());
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         pstmt.close();
       }
       catch (Exception localException1)
       {
       }
       try
       {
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
   }
 
   public static void intsertMasterPlayerBriefList(List<MAF_Player_Brief> brief_list)
   {
     int iCnt = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("INSERT INTO d_game_maf_player_brief(areaid, roleid, name, lvl, header, type, style, horse_name, horse_lvl, horse_transform, cortege1_name, cortege1_lvl, cortege1_style, cortege1_transform, cortege2_name, cortege2_lvl, cortege2_style, cortege2_transform, cortege3_name, cortege3_lvl, cortege3_style, cortege3_transform, player_transform)values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
 
       for (MAF_Player_Brief playerBrief : brief_list) {
         try {
           pstmt.setInt(1, playerBrief.getAreaId());
           pstmt.setInt(2, playerBrief.getRoleId());
 
           pstmt.setString(3, Tools.getString_gbk_to_iso(playerBrief.getName()));
           pstmt.setString(4, Tools.getString_gbk_to_iso(playerBrief.getLvl()));
           pstmt.setString(5, Tools.getString_gbk_to_iso(playerBrief.getHeader()));
           pstmt.setString(6, Tools.getString_gbk_to_iso(playerBrief.getType()));
           pstmt.setString(7, Tools.getString_gbk_to_iso(playerBrief.getFightStyle()));
           pstmt.setString(8, Tools.getString_gbk_to_iso(playerBrief.getHorseName()));
           pstmt.setString(9, Tools.getString_gbk_to_iso(playerBrief.getHorseLvl()));
           pstmt.setInt(10, playerBrief.getHorse_transform());
 
           for (iCnt = 0; iCnt < 3; iCnt++) {
             if (playerBrief.getCorteg(iCnt) == null) {
               pstmt.setString(iCnt * 4 + 11, "NULL");
               pstmt.setString(iCnt * 4 + 12, "NULL");
               pstmt.setString(iCnt * 4 + 13, "NULL");
               pstmt.setInt(iCnt * 4 + 14, 0);
             }
             else
             {
               pstmt.setString(iCnt * 4 + 11, Tools.getString_gbk_to_iso(playerBrief.getCorteg(iCnt).getName()));
               pstmt.setString(iCnt * 4 + 12, Tools.getString_gbk_to_iso(playerBrief.getCorteg(iCnt).getLvl()));
               pstmt.setString(iCnt * 4 + 13, Tools.getString_gbk_to_iso(playerBrief.getCorteg(iCnt).getFightStyle()));
               pstmt.setInt(iCnt * 4 + 14, playerBrief.getCorteg(iCnt).getTransform());
             }
           }
           pstmt.setInt(23, playerBrief.getPlayer_transform());
           pstmt.executeUpdate();
         } catch (Exception e) {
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
       }
       catch (Exception localException1)
       {
       }
       try
       {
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
   }
 
   public static void updateMasterPlayerBrief(MAF_Player_Brief playerBrief)
   {
     int iCnt = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("UPDATE d_game_maf_player_brief SET lvl = ?, header = ?, type = ?, style = ?, horse_name = ?, horse_lvl = ?, horse_transform = ?, cortege1_name = ?, cortege1_lvl = ?, cortege1_style = ?, cortege1_transform = ?, cortege2_name = ?, cortege2_lvl = ?, cortege2_style = ?, cortege2_transform = ?, cortege3_name = ?, cortege3_lvl = ?, cortege3_style = ?, cortege3_transform = ? WHERE areaid = ? AND roleid = ?");
 
       pstmt.setString(1, Tools.getString_gbk_to_iso(playerBrief.getLvl()));
       pstmt.setString(2, Tools.getString_gbk_to_iso(playerBrief.getHeader()));
       pstmt.setString(3, Tools.getString_gbk_to_iso(playerBrief.getType()));
       pstmt.setString(4, Tools.getString_gbk_to_iso(playerBrief.getFightStyle()));
       pstmt.setString(5, Tools.getString_gbk_to_iso(playerBrief.getHorseName()));
       pstmt.setString(6, Tools.getString_gbk_to_iso(playerBrief.getHorseLvl()));
       pstmt.setInt(7, playerBrief.getHorse_transform());
 
       for (iCnt = 0; iCnt < 3; iCnt++)
       {
         if (playerBrief.getCorteg(iCnt) == null)
         {
           pstmt.setString(iCnt * 4 + 8, "NULL");
           pstmt.setString(iCnt * 4 + 9, "NULL");
           pstmt.setString(iCnt * 4 + 10, "NULL");
           pstmt.setInt(iCnt * 4 + 11, 0);
         }
         else
         {
           pstmt.setString(iCnt * 4 + 8, Tools.getString_gbk_to_iso(playerBrief.getCorteg(iCnt).getName()));
           pstmt.setString(iCnt * 4 + 9, Tools.getString_gbk_to_iso(playerBrief.getCorteg(iCnt).getLvl()));
           pstmt.setString(iCnt * 4 + 10, Tools.getString_gbk_to_iso(playerBrief.getCorteg(iCnt).getFightStyle()));
           pstmt.setInt(iCnt * 4 + 11, playerBrief.getCorteg(iCnt).getTransform());
         }
       }
       pstmt.setInt(20, playerBrief.getAreaId());
       pstmt.setInt(21, playerBrief.getRoleId());
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         pstmt.close();
       }
       catch (Exception localException1)
       {
       }
       try
       {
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
   }
 
   public static MAF_Player_Brief getMasterPlayerBrief(int areaid, int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MAF_Player_Brief pb = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("SELECT * FROM d_game_maf_player_brief WHERE areaid = ? AND roleid = ?");
       pstmt.setInt(1, areaid);
       pstmt.setInt(2, roleid);
 
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         pb = new MAF_Player_Brief();
         pb.setAreaId(rs.getInt("areaid"));
         pb.setRoleId(rs.getInt("roleid"));
         pb.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         pb.setLvl(Tools.getString_ISO_8859_1_to_gbk(rs.getString("lvl")));
         pb.setHeader(Tools.getString_ISO_8859_1_to_gbk(rs.getString("header")));
         pb.setType(Tools.getString_ISO_8859_1_to_gbk(rs.getString("type")));
         pb.setFightStyle(Tools.getString_ISO_8859_1_to_gbk(rs.getString("style")));
         pb.setHorseName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("horse_name")));
         pb.setHorseLvl(Tools.getString_ISO_8859_1_to_gbk(rs.getString("horse_lvl")));
 
         MAF_Cortege_Brief cb = new MAF_Cortege_Brief();
         cb.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cortege1_name")));
         cb.setLvl(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cortege1_lvl")));
         cb.setFightStyle(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cortege1_style")));
         pb.setCorteg(0, cb);
 
         cb = new MAF_Cortege_Brief();
         cb.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cortege2_name")));
         cb.setLvl(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cortege2_lvl")));
         cb.setFightStyle(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cortege2_style")));
         pb.setCorteg(1, cb);
 
         cb = new MAF_Cortege_Brief();
         cb.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cortege3_name")));
         cb.setLvl(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cortege3_lvl")));
         cb.setFightStyle(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cortege3_style")));
         pb.setCorteg(2, cb);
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
     return pb;
   }
 
   public static ArrayList<MAF_FightResult> getMasterFightLog(int match_id, int gameTimes, int game_mode)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       if (match_id == 1)
       {
         if (game_mode == 1)
         {
           pstmt = con.prepareStatement("SELECT * FROM d_game_maf_single_fight_logs_m WHERE game_times = ? ORDER BY creation_date DESC");
         }
         else
         {
           pstmt = con.prepareStatement("SELECT * FROM d_game_maf_single_fight_logs WHERE game_times = ? ORDER BY creation_date DESC");
         }
       }
       else if (match_id == 2)
       {
         if (game_mode == 1)
         {
           pstmt = con.prepareStatement("SELECT * FROM d_game_maf_religion_fight_logs_m WHERE game_times = ? ORDER BY creation_date DESC");
         }
         else
         {
           pstmt = con.prepareStatement("SELECT * FROM d_game_maf_religion_fight_logs WHERE game_times = ? ORDER BY creation_date DESC");
         }
       }
       else if (match_id == 3)
       {
         if (game_mode == 1)
         {
           pstmt = con.prepareStatement("SELECT * FROM d_game_maf_chibi_fight_logs_m WHERE game_times = ? ORDER BY creation_date DESC");
         }
         else
         {
           pstmt = con.prepareStatement("SELECT * FROM d_game_maf_chibi_fight_logs WHERE game_times = ? ORDER BY creation_date DESC");
         }
       }
       else
       {
         System.out.println("MAF CLIENT DEBUG:MAF_Single_DAO.getMasterFightLog. invalid arena_id = " + match_id);
         return null;
       }
 
       pstmt.setInt(1, gameTimes);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         MAF_FightResult bean = new MAF_FightResult();
         bean.setTurn_id(rs.getInt("turn_id"));
 
         bean.setArea_id1(rs.getInt("area_id1"));
         if (match_id == 2)
         {
           bean.setReligion1(rs.getInt("religion_id1"));
         }
         bean.setP1(rs.getInt("p1"));
         bean.setName1(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name1")));
 
         bean.setArea_id2(rs.getInt("area_id2"));
         if (match_id == 2)
         {
           bean.setReligion2(rs.getInt("religion_id1"));
         }
         bean.setP2(rs.getInt("p2"));
         bean.setName2(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name2")));
 
         bean.setWinner(rs.getInt("winner"));
         bean.setPoint(rs.getInt("point"));
         list.add(bean);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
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
     finally
     {
       try
       {
         rs.close();
       }
       catch (Exception localException7)
       {
       }
       try
       {
         pstmt.close();
       }
       catch (Exception localException8)
       {
       }
       try
       {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     return list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.MAF_DAO
 * JD-Core Version:    0.6.2
 */