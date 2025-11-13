 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MAF_Player;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.sql.Timestamp;
 import java.util.ArrayList;
 
 public class MAF_ChiBi_DAO
 {
   private static final String SELECT_MASTER_CHIBI_PLAYER_LIST = "SELECT * FROM d_game_maf_chibi_player WHERE game_times = ? and rank <> 0 ORDER BY rank, sum_point DESC, lastupdatetime";
   private static final String SELECT_MASTER_CHIBI_PLAYER_LIST_M = "SELECT * FROM d_game_maf_chibi_player_m WHERE game_times = ? and rank <> 0 ORDER BY rank, sum_point DESC, lastupdatetime";
 
   public static ArrayList<MAF_Player> getMasterPlayerList(int gameTimes, int game_mode)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       if (game_mode == 1)
       {
         pstmt = con.prepareStatement("SELECT * FROM d_game_maf_chibi_player_m WHERE game_times = ? and rank <> 0 ORDER BY rank, sum_point DESC, lastupdatetime");
       }
       else
       {
         pstmt = con.prepareStatement("SELECT * FROM d_game_maf_chibi_player WHERE game_times = ? and rank <> 0 ORDER BY rank, sum_point DESC, lastupdatetime");
       }
 
       pstmt.setInt(1, gameTimes);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         MAF_Player player = new MAF_Player();
 
         player.setGameTimes(gameTimes);
         player.setSubAreaId(rs.getInt("area_id"));
         player.setId(rs.getInt("role_id"));
 
         player.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         player.setLvl(rs.getInt("lvl"));
 
         player.setToday_point(rs.getInt("today_point"));
         player.setToday_win_cnt(rs.getInt("today_win_cnt"));
         player.setToday_times(rs.getInt("today_times"));
 
         player.setSum_point(rs.getInt("sum_point"));
         player.setSum_win_cnt(rs.getInt("sum_win_cnt"));
         player.setSum_times(rs.getInt("sum_times"));
 
         player.setLucky(rs.getInt("award_type"));
         player.setOrder(rs.getInt("rank"));
         player.setAwarded(rs.getInt("awarded"));
         player.setLastUpdateTime(rs.getTimestamp("lastupdatetime").getTime());
 
         list.add(player);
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.MAF_ChiBi_DAO
 * JD-Core Version:    0.6.2
 */