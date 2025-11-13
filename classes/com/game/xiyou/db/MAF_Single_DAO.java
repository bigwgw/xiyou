 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MAF_Player;
 import com.game.xiyou.bean.UserRole;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.sql.Timestamp;
 import java.util.ArrayList;
 
 public class MAF_Single_DAO
 {
   private static final String INSERT_MASTER_PLAYER = "INSERT INTO d_game_maf_single_player(game_times, area_id, role_id, name, lvl, today_win_cnt, today_times, sum_win_cnt, sum_times, rank, lucky, awarded, lastupdatetime)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,NOW())";
   private static final String INSERT_MASTER_PLAYER_M = "INSERT INTO d_game_maf_single_player_m(game_times, area_id, role_id, name, lvl, today_win_cnt, today_times, sum_win_cnt, sum_times, rank, lucky, awarded, lastupdatetime)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,NOW())";
   private static final String SELECT_MASTER_RANKING_LIST = "SELECT * FROM `d_game_maf_single_player` WHERE game_times = ? ORDER BY sum_win_cnt DESC, lastupdatetime ASC";
   private static final String SELECT_MASTER_RANKING_LIST_M = "SELECT * FROM `d_game_maf_single_player_m` WHERE game_times = ? ORDER BY sum_win_cnt DESC, lastupdatetime ASC";
   private static final String SELECT_MASTER_WINNER_LIST = "SELECT * FROM `d_game_maf_single_player` WHERE game_times = ? AND sum_times <> 0 AND rank <> 0 ORDER BY rank";
   private static final String SELECT_MASTER_WINNER_LIST_M = "SELECT * FROM `d_game_maf_single_player_m` WHERE game_times = ? AND sum_times <> 0 AND rank <> 0 ORDER BY rank";
   private static final String SELECT_MASTER_CHAMPION_LIST = "SELECT * FROM `d_game_maf_single_player` WHERE rank = 1 ORDER BY game_times ASC";
 
   public static void insertMasterPlayer(int gameTimes, int game_mode, UserRole role)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       if (1 == game_mode)
       {
         pstmt = con.prepareStatement("INSERT INTO d_game_maf_single_player_m(game_times, area_id, role_id, name, lvl, today_win_cnt, today_times, sum_win_cnt, sum_times, rank, lucky, awarded, lastupdatetime)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,NOW())");
       }
       else
       {
         pstmt = con.prepareStatement("INSERT INTO d_game_maf_single_player(game_times, area_id, role_id, name, lvl, today_win_cnt, today_times, sum_win_cnt, sum_times, rank, lucky, awarded, lastupdatetime)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,NOW())");
       }
       pstmt.setInt(1, gameTimes);
       pstmt.setInt(2, SanGuoUtil.getSubAreaId());
       pstmt.setInt(3, role.getId());
 
       pstmt.setString(4, Tools.getString_gbk_to_iso(role.getName()));
       pstmt.setInt(5, role.getLvl());
 
       pstmt.setInt(6, 0);
       pstmt.setInt(7, 0);
 
       pstmt.setInt(8, 0);
       pstmt.setInt(9, 0);
 
       pstmt.setInt(10, 0);
       pstmt.setInt(11, 0);
       pstmt.setInt(12, 0);
       pstmt.executeUpdate();
 
       return;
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
 
   public static ArrayList<MAF_Player> getRankingList(int gameTimes, int game_mode)
   {
     int iCnt = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       if (1 == game_mode)
       {
         pstmt = con.prepareStatement("SELECT * FROM `d_game_maf_single_player_m` WHERE game_times = ? ORDER BY sum_win_cnt DESC, lastupdatetime ASC");
       }
       else
       {
         pstmt = con.prepareStatement("SELECT * FROM `d_game_maf_single_player` WHERE game_times = ? ORDER BY sum_win_cnt DESC, lastupdatetime ASC");
       }
       pstmt.setInt(1, gameTimes);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         iCnt++;
         MAF_Player user = new MAF_Player();
         user.setGameTimes(rs.getInt("game_times"));
         user.setSubAreaId(rs.getInt("area_id"));
         user.setId(rs.getInt("role_id"));
 
         user.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         user.setLvl(rs.getInt("lvl"));
 
         user.setToday_win_cnt(rs.getInt("today_win_cnt"));
         user.setToday_times(rs.getInt("today_times"));
 
         user.setSum_win_cnt(rs.getInt("sum_win_cnt"));
         user.setSum_times(rs.getInt("sum_times"));
 
         user.setOrder(iCnt);
         user.setLucky(rs.getInt("lucky"));
         user.setAwarded(rs.getInt("awarded"));
         list.add(user);
       }
 
       return list;
     }
     catch (Exception e)
     {
       e.printStackTrace();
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
 
     return null;
   }
 
   public static ArrayList<MAF_Player> getWinnerList(int gameTimes, int game_mode)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       if (1 == game_mode)
       {
         pstmt = con.prepareStatement("SELECT * FROM `d_game_maf_single_player_m` WHERE game_times = ? AND sum_times <> 0 AND rank <> 0 ORDER BY rank");
       }
       else
       {
         pstmt = con.prepareStatement("SELECT * FROM `d_game_maf_single_player` WHERE game_times = ? AND sum_times <> 0 AND rank <> 0 ORDER BY rank");
       }
       pstmt.setInt(1, gameTimes);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         MAF_Player user = new MAF_Player();
         user.setGameTimes(rs.getInt("game_times"));
         user.setSubAreaId(rs.getInt("area_id"));
         user.setId(rs.getInt("role_id"));
 
         user.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         user.setLvl(rs.getInt("lvl"));
 
         user.setToday_point(rs.getInt("today_point"));
         user.setToday_win_cnt(rs.getInt("today_win_cnt"));
         user.setToday_times(rs.getInt("today_times"));
 
         user.setSum_point(rs.getInt("sum_point"));
         user.setSum_win_cnt(rs.getInt("sum_win_cnt"));
         user.setSum_times(rs.getInt("sum_times"));
 
         user.setOrder(rs.getInt("rank"));
         user.setLucky(rs.getInt("lucky"));
         user.setAwarded(rs.getInt("awarded"));
         user.setLastUpdateTime(rs.getTimestamp("lastupdatetime").getTime());
         list.add(user);
       }
 
       return list;
     }
     catch (Exception e)
     {
       e.printStackTrace();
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
 
     return null;
   }
 
   public static ArrayList<MAF_Player> getChampionList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("SELECT * FROM `d_game_maf_single_player` WHERE rank = 1 ORDER BY game_times ASC");
 
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         MAF_Player user = new MAF_Player();
         user.setGameTimes(rs.getInt("game_times"));
         user.setSubAreaId(rs.getInt("area_id"));
         user.setId(rs.getInt("role_id"));
 
         user.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         user.setLvl(rs.getInt("lvl"));
 
         user.setToday_point(rs.getInt("today_point"));
         user.setToday_win_cnt(rs.getInt("today_win_cnt"));
         user.setToday_times(rs.getInt("today_times"));
 
         user.setSum_point(rs.getInt("sum_point"));
         user.setSum_win_cnt(rs.getInt("sum_win_cnt"));
         user.setSum_times(rs.getInt("sum_times"));
 
         user.setOrder(rs.getInt("rank"));
         user.setLucky(rs.getInt("lucky"));
         user.setAwarded(rs.getInt("awarded"));
         list.add(user);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       list = null;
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
     return list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.MAF_Single_DAO
 * JD-Core Version:    0.6.2
 */