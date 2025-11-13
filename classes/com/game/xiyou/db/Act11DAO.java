 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.DuelBean;
 import com.game.xiyou.bean.FightResult;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class Act11DAO
 {
   public static String INSERT_DUEL_FIGHT = "insert into xiyou_act11_logs(duelid,player1,name1,player2,name2,winer,winexp,descr,creation_date)values(?,?,?,?,?,?,?,?,now())";
   public static String SELECT_DUEL_PLAYER_WINCOUNT = "select count(*) as wincount from `xiyou_duel_logs` where duelid = ? and winer = ?";
   public static String SELECT_DUEL_LOGS = "SELECT * FROM `xiyou_duel_logs` where duelid = ? order by creation_date desc limit ?,?";
   public static String SELECT_DUEL_PLAYER_LOGS = "SELECT * FROM xiyou_act11_logs where duelid = ? and (player1 = ? or player2 = ?)";
 
   public static String SELECT_DUEL = "select * from xiyou_act11 where state = 0 order by starttime asc limit 1";
 
   public static DuelBean getDuelTime() { Connection con = null;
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
     return time; }
 
   public static int getUserDuelFailCount(int roleid, int duelid)
   {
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
 
   public static int getPlayerDuelWinInfo(int duelid, int winer)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_DUEL_PLAYER_WINCOUNT);
       pstmt.setInt(1, duelid);
       pstmt.setInt(2, winer);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getInt("wincount");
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
 
   public static boolean insertDuelFight(int duelid, int p1, String n1, int p2, String n2, int winer, int winexp, String descr)
   {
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.Act11DAO
 * JD-Core Version:    0.6.2
 */