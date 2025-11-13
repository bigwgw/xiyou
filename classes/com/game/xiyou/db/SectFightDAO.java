 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FightResult;
 import com.game.xiyou.bean.MAF_Player;
 import com.game.xiyou.bean.MAF_Religion_Bean;
 import com.game.xiyou.bean.Religion_Bean;
 import com.game.xiyou.bean.SectFight;
 import com.game.xiyou.bean.SectQualifyBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class SectFightDAO
 {
   private static String UPDATE_FIGHT_STATE = "update sect_fight set state = ? where id = ?";
   private static String UPDATE_FIGHT_STATE1 = "update sect_fight set state = ?,turnid = ? where id = ?";
   private static String SELECT_LAST_FIGHT = "select * from sect_fight order by id desc limit 1";
   private static String INSERT_FIGHT = "insert into `sect_fight`(applytime,firstfighttime,secondfighttime,finalfighttime,create_date) select DATE_ADD(applytime, INTERVAL 7 DAY),DATE_ADD(firstfighttime, INTERVAL 7 DAY),DATE_ADD(secondfighttime, INTERVAL 7 DAY),DATE_ADD(finalfighttime, INTERVAL 7 DAY),now() from sect_fight order by id desc limit 1";
 
   private static String SELECT_LAST_FIGHT_ORDER = "select fight_order from sect_fight_apply_temp where fightid = ? order by fight_order desc limit 1";
 
   private static String INSERT_APPLY_SECT = "insert into sect_fight_apply_temp(fightid,sectid,userid,fight_order,creation_date)values(?,?,?,?,now())";
   private static String SELECT_FIGHT_APPLY = "select * from sect_fight_apply_temp where fightid = ? order by fight_order asc";
   private static String SELECT_FIGHT_APPLY_1 = "SELECT a.*,b.name FROM `sect_fight_apply_temp` as a,xiyou_religion as b where a.fightid = ? and a.sectid = b.id order by a.fight_order asc";
   private static String SELECT_FIGHT_APPLY_COUNT = "select count(*) from sect_fight_apply_temp where fightid = ?";
   private static String SELECT_FIGHT_APPLY_BY_SECTID = "select * from sect_fight_apply_temp where fightid = ? and sectid = ?";
 
   private static String INSERT_FIGHT_MATCHING = "insert into sect_fight_matching(fightid,turnid,sectid1,sectid2,winer,creation_date)values(?,?,?,?,?,now())";
   private static String SELECT_FIGHT_MATCHING = "select * from sect_fight_matching where fightid = ? and turnid = ?";
   private static String SELECT_FIGHT_SECT = "SELECT winer FROM `sect_fight_matching` where fightid = ? and turnid = ?";
   private static String SELECT_FIGHT_SECT1 = "SELECT * FROM `sect_fight_matching` where fightid = ? and turnid = ?";
   private static String SELECT_FIGHT_SECT2 = "SELECT * FROM `sect_fight_matching` where (sectid1=? or sectid2=?) and turnid=?";
   private static String UPDATE_WINER = "update sect_fight_matching set winer = ? where fightid = ? and turnid = ? and sectid1 = ? and sectid2 = ?";
 
   public static String SELECT_SECT_FIGHT = "select * from sect_fight_logs where fightid = ? and turnid = ? and (player1 = ? or player2 = ?) order by creation_date desc";
   public static String INSERT_SECT_PLAYER_FIGHT_LOGS = "insert into sect_fight_logs(fightid,turnid,player1,name1,player2,name2,winer,winer_sect,creation_date)values(?,?,?,?,?,?,?,?,now())";
 
   public static String INSERT_SECT_FIGHT_PLAYER = "insert into sect_fight_player(fightid,turnid,sectid,playerid)values(?,?,?,?)";
   public static String SELECT_WIN_TIMES = "select count(*) from `sect_fight_logs` where fightid = ? and turnid = ? and winer_sect = ?";
   public static String SELECT_PLAYER_WINTIMES_OF_WEEK = "select *,count(winer) as num from `sect_fight_logs` where fightid = ? and winer_sect = ? group by winer order by num desc";
   public static String SELECT_FIGHT_ID = "select id from sect_fight order by id desc limit 2";
   public static String SELECT_FIGHT_LOGS = "select *,count(*) as num from sect_fight_logs where fightid = ? and turnid = ? and winer_sect = ? group by winer order by num desc";
 
   public static String SELECT_ZGS_SECT_WINTIMES_COUNT = "select sum(wintimes) from sect_qualification_contestt_logs where sect_fightid = ? and sectid = ?";
   public static String SELECT_ZGS_LAST_WIN = "select * from sect_qualification_contestt_logs where contestid = ? order by wintimes desc,lastupdatetime asc";
   public static String SELECT_LAST_ZGS = "select * from sect_qualification_contest where state <> 2 order by starttime asc limit 1";
   public static String SELECT_SECT_QUALIFY_BY_ID = "select * from sect_qualification_contest where id = ?";
   private static String UPDATE_SECTQUALIFY_STATE = "update sect_qualification_contest set state = ? where id = ?";
   private static String INSERT_SECTQUALIFY = "insert into `sect_qualification_contest`(sect_fightid,starttime,create_date) select ?,DATE_ADD(starttime, INTERVAL 7 DAY),now() from sect_qualification_contest where id = ?";
   private static String INCREATE_SECTQUALIF_WINTIMES = "update sect_qualification_contestt_logs set wintimes = wintimes + 1,lastupdatetime = now() where contestid = ? and sectid = ?";
   private static String INSERT_INTO_CONTET_LOGS = "insert into sect_qualification_contestt_logs(contestid,sectid,sectname,applyuserid,sect_fightid,creation_date)values(?,?,?,?,?,now())";
   private static String INSERT_INTO_APPLY = "insert into sect_qualification_contestt_apply()values()";
   public static String SELECT_ZGS_SECT_APPLY = "select sectid from sect_qualification_contestt_apply where fightid = ?";
   public static String INSERT_APPLY = "insert into sect_qualification_contestt_apply(fightid,sectid,userid,creation_date)values(?,?,?,now())";
   public static String INSERT_SECT_QUALIFY_PLAYER_FIGHT_LOGS = "insert into sect_qualification_contest_player(contestid,player1,name1,player2,name2,winer,winer_sect,creation_date)values(?,?,?,?,?,?,?,now())";
   public static String SELECT_SECT_QUALIFY_FIGHT = "select * from sect_qualification_contest_player where contestid = ? and (player1 = ? or player2 = ?) order by creation_date desc";
   public static String SELECT_SECT_QUALIFY_FIGHT_LIST = "select *,count(winer) as wintimes from sect_qualification_contest_player where contestid = ? and winer_sect = ? group by winer order by wintimes desc limit ?,?";
 
   public static String SELECT_SECT_CREDIT_COUNT = "select credit from sect_qualification_sect_credit_log WHERE fightid = ? and sect = ?";
   public static String INSERT_INTO_SECT_CREDIT = "insert into sect_qualification_sect_credit_log(fightid,sect,credit)values(?,?,?)";
   public static String INCREATE_SECT_CREDIT_COUNT = "update sect_qualification_sect_credit_log set credit = credit + ? where fightid = ? and sect = ?";
 
   public static String SELECT_SECT_MONTH_REL_RANK = "SELECT b.*, COUNT(*) as point FROM `sect_fight_logs` AS a, `xiyou_religion` AS b WHERE YEAR(a.creation_date) = ? AND MONTH(a.creation_date) = ? AND a.winer_sect = b.id GROUP BY a.winer_sect ORDER BY point DESC;";
   public static String SELECT_SECT_MONTH_PLAYER_RANK = "SELECT b.*,COUNT(*) as point FROM `sect_fight_logs` AS a, `xiyou_user_role` AS b WHERE a.winer_sect = ? AND YEAR(a.creation_date) = ? AND MONTH(a.creation_date) = ? AND a.winer = b.id GROUP BY a.winer ORDER BY point DESC;";
 
   public static boolean increateSectCredit(int fightid, int sect, int invc)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INCREATE_SECT_CREDIT_COUNT);
       pstmt.setInt(1, invc);
       pstmt.setInt(2, fightid);
       pstmt.setInt(3, sect);
       if (pstmt.executeUpdate() > 0)
       {
         return true;
       }
     }
     catch (Exception e)
     {
       return false;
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
     try
     {
       pstmt.close();
     }
     catch (Exception localException7)
     {
     }
     try
     {
       con.close();
     }
     catch (Exception localException8)
     {
     }
 
     return false;
   }
 
   public static boolean insertSectCredit(int fightid, int sect, int credit)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_INTO_SECT_CREDIT);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, sect);
       pstmt.setInt(3, credit);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       return false;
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
     return true;
   }
 
   public static int getSectCreditCount(int fightid, int sectid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SECT_CREDIT_COUNT);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, sectid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         count = rs.getInt(1);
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
     return count;
   }
 
   public static ArrayList<FightResult> getQualifyFightLogsByRoleid(int contestid, int sect, int begin, int length)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SECT_QUALIFY_FIGHT_LIST);
       pstmt.setInt(1, contestid);
       pstmt.setInt(2, sect);
       pstmt.setInt(3, begin * length);
       pstmt.setInt(4, length);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         FightResult bean = new FightResult();
         bean.setP1(rs.getInt("player1"));
         bean.setP2(rs.getInt("player2"));
         bean.setName1(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name1")));
         bean.setName2(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name2")));
         bean.setWiner(rs.getInt("winer"));
         bean.setWinnum(rs.getInt("wintimes"));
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
 
   public static int getUserSectQualifyFailCount(int roleid, int contestid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SECT_QUALIFY_FIGHT);
       pstmt.setInt(1, contestid);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, roleid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         if (rs.getInt("winer") != roleid)
         {
           count++;
         }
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
     return count;
   }
 
   public static int getUserSectQualifyWinCount(int roleid, int contestid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SECT_QUALIFY_FIGHT);
       pstmt.setInt(1, contestid);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, roleid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         if (rs.getInt("winer") == roleid)
         {
           count++;
         }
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
     return count;
   }
 
   public static boolean insertSectQualifyPlayerFightLogs(int contestid, int player1, String name1, int player2, String name2, int winer, int winer_sect)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_SECT_QUALIFY_PLAYER_FIGHT_LOGS);
       pstmt.setInt(1, contestid);
       pstmt.setInt(2, player1);
       pstmt.setString(3, Tools.getString_gbk_to_iso(name1));
       pstmt.setInt(4, player2);
       pstmt.setString(5, Tools.getString_gbk_to_iso(name2));
       pstmt.setInt(6, winer);
       pstmt.setInt(7, winer_sect);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       return false;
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
     return true;
   }
 
   public static int getQuailyWinTimesByFightID(int fightid, int sectid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ZGS_SECT_WINTIMES_COUNT);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, sectid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         count = rs.getInt(1);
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
     return count;
   }
 
   public static ArrayList<Integer> getSectQualifyApplyList(int fightid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ZGS_SECT_APPLY);
       pstmt.setInt(1, fightid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         list.add(Integer.valueOf(rs.getInt("sectid")));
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
     return list;
   }
 
   public static boolean insertSectQualifyLogs(int contestid, int sectid, String setname, int applyuserid, int sect_fightid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_INTO_CONTET_LOGS);
       pstmt.setInt(1, contestid);
       pstmt.setInt(2, sectid);
       pstmt.setString(3, Tools.getString_gbk_to_iso(setname));
       pstmt.setInt(4, applyuserid);
       pstmt.setInt(5, sect_fightid);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return false;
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
     return true;
   }
 
   public static boolean increateSectQualifyWinTimes(int contestid, int sectid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INCREATE_SECTQUALIF_WINTIMES);
       pstmt.setInt(1, contestid);
       pstmt.setInt(2, sectid);
       int a = pstmt.executeUpdate();
       if (a > 0)
       {
         return true;
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return false;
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
     try
     {
       pstmt.close();
     }
     catch (Exception localException7)
     {
     }
     try
     {
       con.close();
     }
     catch (Exception localException8)
     {
     }
 
     return false;
   }
 
   public static void insertSectQualify(int fightid, int contestid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_SECTQUALIFY);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, contestid);
       pstmt.executeUpdate();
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
   }
 
   public static boolean updateSectQualifyState(int contestid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_SECTQUALIFY_STATE);
       pstmt.setInt(1, state);
       pstmt.setInt(2, contestid);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return false;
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
     return true;
   }
 
   public static SectFight getSectQualifyByID(int id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SectFight bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SECT_QUALIFY_BY_ID);
       pstmt.setInt(1, id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new SectFight();
         bean.setId(rs.getInt("id"));
         bean.setTurnid(rs.getInt("sect_fightid"));
         bean.setState(rs.getInt("state"));
         bean.setFirstfighttime(rs.getTimestamp("starttime"));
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
     return bean;
   }
 
   public static SectFight getLastSectQualify()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SectFight bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_LAST_ZGS);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new SectFight();
         bean.setId(rs.getInt("id"));
         bean.setTurnid(rs.getInt("sect_fightid"));
         bean.setState(rs.getInt("state"));
         bean.setFirstfighttime(rs.getTimestamp("starttime"));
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
     return bean;
   }
 
   public static ArrayList<SectQualifyBean> getSectQualifyBean(int contestid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ZGS_LAST_WIN);
       pstmt.setInt(1, contestid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         SectQualifyBean bean = new SectQualifyBean();
         bean.setApplyuserid(rs.getInt("applyuserid"));
         bean.setContestid(rs.getInt("contestid"));
         bean.setSect_fightid(rs.getInt("sect_fightid"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setLastupdatetime(rs.getString("lastupdatetime"));
         bean.setSectid(rs.getInt("sectid"));
         bean.setSectname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("sectname")));
         bean.setWintimes(rs.getInt("wintimes"));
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
 
   public static ArrayList<FightResult> getFightLogsByRoleid(int fightid, int turnid, int player)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SECT_FIGHT);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, turnid);
       pstmt.setInt(3, player);
       pstmt.setInt(4, player);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         FightResult bean = new FightResult();
         bean.setP1(rs.getInt("player1"));
         bean.setP2(rs.getInt("player2"));
         bean.setName1(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name1")));
         bean.setName2(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name2")));
         bean.setWiner(rs.getInt("winer"));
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
 
   public static ArrayList<FightResult> getFightLogs(int fightid, int turnid, int sect)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_FIGHT_LOGS);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, turnid);
       pstmt.setInt(3, sect);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         FightResult bean = new FightResult();
         bean.setP1(rs.getInt("player1"));
         bean.setP2(rs.getInt("player2"));
         bean.setName1(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name1")));
         bean.setName2(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name2")));
         bean.setWiner(rs.getInt("winer"));
         bean.setWinnum(rs.getInt("num"));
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
 
   public static ArrayList<FightResult> getPlayerSectWintimesOfWeek(int fightid, int sect)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_WINTIMES_OF_WEEK);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, sect);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         FightResult bean = new FightResult();
         bean.setP1(rs.getInt("player1"));
         bean.setP2(rs.getInt("player2"));
         bean.setName1(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name1")));
         bean.setName2(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name2")));
         bean.setWiner(rs.getInt("winer"));
         bean.setWinnum(rs.getInt("num"));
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
 
   public static int getWinTimes(int fightid, int turnid, int winer_sect)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_WIN_TIMES);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, turnid);
       pstmt.setInt(3, winer_sect);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         id = rs.getInt(1);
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
     return id;
   }
 
   public static int getLastFightId()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_FIGHT_ID);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         id = rs.getInt(1);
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
     return id;
   }
 
   public static ArrayList<Religion_Bean> getApplyScet1(int fightid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_FIGHT_APPLY_1);
       pstmt.setInt(1, fightid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         Religion_Bean bean = new Religion_Bean();
         bean.setId(rs.getInt("sectid"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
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
 
   public static int getUserSectFailCount(int roleid, int fightid, int turnid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SECT_FIGHT);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, turnid);
       pstmt.setInt(3, roleid);
       pstmt.setInt(4, roleid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         if (rs.getInt("winer") != roleid)
         {
           count++;
         }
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
     return count;
   }
 
   public static int getUserSectWinCount(int roleid, int fightid, int turnid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int count = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SECT_FIGHT);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, turnid);
       pstmt.setInt(3, roleid);
       pstmt.setInt(4, roleid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         if (rs.getInt("winer") == roleid)
         {
           count++;
         }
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
     return count;
   }
 
   public static int insertFight()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int fightid = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_FIGHT);
       pstmt.executeUpdate();
       pstmt = con.prepareStatement("select LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         fightid = rs.getInt(1);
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
     return fightid;
   }
 
   public static boolean insertFightPlayer(int fightid, int turnid, int sectid, int player)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_SECT_FIGHT_PLAYER);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, turnid);
       pstmt.setInt(3, sectid);
       pstmt.setInt(4, player);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       return false;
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
     return true;
   }
 
   public static boolean insertPlayerFightLogs(int fightid, int turnid, int player1, String name1, int player2, String name2, int winer, int winer_sect)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_SECT_PLAYER_FIGHT_LOGS);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, turnid);
       pstmt.setInt(3, player1);
       pstmt.setString(4, Tools.getString_gbk_to_iso(name1));
       pstmt.setInt(5, player2);
       pstmt.setString(6, Tools.getString_gbk_to_iso(name2));
       pstmt.setInt(7, winer);
       pstmt.setInt(8, winer_sect);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       return false;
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
     return true;
   }
 
   public static boolean updateSectWiner(int fightid, int turnid, int sectid1, int sectid2, int winer)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_WINER);
       pstmt.setInt(1, winer);
       pstmt.setInt(2, fightid);
       pstmt.setInt(3, turnid);
       pstmt.setInt(4, sectid1);
       pstmt.setInt(5, sectid2);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return false;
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
     return true;
   }
 
   public static boolean insertFightMatching(int fightid, int turnid, int sectid1, int sectid2, int winer)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_FIGHT_MATCHING);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, turnid);
       pstmt.setInt(3, sectid1);
       pstmt.setInt(4, sectid2);
       pstmt.setInt(5, winer);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       return false;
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
     return true;
   }
 
   public static boolean insertSectQualifyApply(int fightid, int sectid, int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_APPLY);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, sectid);
       pstmt.setInt(3, userid);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       return false;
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
     return true;
   }
 
   public static boolean insertApplySect(int fightid, int sectid, int userid, int order)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_APPLY_SECT);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, sectid);
       pstmt.setInt(3, userid);
       pstmt.setInt(4, order);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       return false;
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
     return true;
   }
 
   public static boolean updateFightState(int fightid, int state, int turnid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_FIGHT_STATE1);
       pstmt.setInt(1, state);
       pstmt.setInt(2, turnid);
       pstmt.setInt(3, fightid);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return false;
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
     return true;
   }
 
   public static boolean updateFightState(int fightid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_FIGHT_STATE);
       pstmt.setInt(1, state);
       pstmt.setInt(2, fightid);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       return false;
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
     return true;
   }
 
   public static ArrayList<FightResult> getFightResult(int fightid, int turnid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_FIGHT_SECT1);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, turnid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         FightResult bean = new FightResult();
         bean.setSect1(rs.getInt("sectid1"));
         bean.setSect2(rs.getInt("sectid2"));
         bean.setWiner(rs.getInt("winer"));
         bean.setTurnid(rs.getInt("turnid"));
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
 
   public static boolean selectFightSect(int sect, int turnid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_FIGHT_SECT2);
       pstmt.setInt(1, sect);
       pstmt.setInt(2, sect);
       pstmt.setInt(3, turnid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return true;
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
     try
     {
       rs.close();
     }
     catch (Exception localException10)
     {
     }
     try
     {
       pstmt.close();
     }
     catch (Exception localException11)
     {
     }
     try
     {
       con.close();
     }
     catch (Exception localException12)
     {
     }
 
     return false;
   }
 
   public static ArrayList<Integer> getFightSect(int fightid, int turnid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_FIGHT_SECT);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, turnid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         list.add(Integer.valueOf(rs.getInt(1)));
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
     return list;
   }
 
   public static boolean sectAllowFight(int fightid, int sectid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_FIGHT_APPLY_BY_SECTID);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, sectid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return true;
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return true;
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
     try
     {
       rs.close();
     }
     catch (Exception localException10)
     {
     }
     try
     {
       pstmt.close();
     }
     catch (Exception localException11)
     {
     }
     try
     {
       con.close();
     }
     catch (Exception localException12)
     {
     }
 
     return false;
   }
 
   public static ArrayList<Integer> getApplyScet(int fightid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_FIGHT_APPLY);
       pstmt.setInt(1, fightid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         list.add(Integer.valueOf(rs.getInt("sectid")));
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
     return list;
   }
 
   public static SectFight getLastFight()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SectFight bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_LAST_FIGHT);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new SectFight();
         bean.setId(rs.getInt("id"));
         bean.setTurnid(rs.getInt("turnid"));
         bean.setState(rs.getInt("state"));
         bean.setApplytime(rs.getTimestamp("applytime"));
         bean.setFirstfighttime(rs.getTimestamp("firstfighttime"));
         bean.setSecondfighttime(rs.getTimestamp("secondfighttime"));
         bean.setFinalfighttime(rs.getTimestamp("finalfighttime"));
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
     return bean;
   }
 
   public static int getLastFightOrder(int fightid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_LAST_FIGHT_ORDER);
       pstmt.setInt(1, fightid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return rs.getInt(1);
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
     try
     {
       rs.close();
     }
     catch (Exception localException10)
     {
     }
     try
     {
       pstmt.close();
     }
     catch (Exception localException11)
     {
     }
     try
     {
       con.close();
     }
     catch (Exception localException12)
     {
     }
 
     return 0;
   }
 
   public static int getFightApply(int fightid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_FIGHT_APPLY_COUNT);
       pstmt.setInt(1, fightid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return rs.getInt(1);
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
     try
     {
       rs.close();
     }
     catch (Exception localException10)
     {
     }
     try
     {
       pstmt.close();
     }
     catch (Exception localException11)
     {
     }
     try
     {
       con.close();
     }
     catch (Exception localException12)
     {
     }
 
     return 0;
   }
 
   public static ArrayList<MAF_Religion_Bean> getSectRankListByMonth(int year, int month)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SECT_MONTH_REL_RANK);
       pstmt.setInt(1, year);
       pstmt.setInt(2, month);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         MAF_Religion_Bean bean = new MAF_Religion_Bean();
         bean.setId(rs.getInt("id"));
         bean.setMaster_id(rs.getInt("user_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setCredit(rs.getInt("credit"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setState(rs.getInt("state"));
         bean.setLevel(rs.getInt("level"));
         bean.setKang1(rs.getInt("kang1"));
         bean.setKang2(rs.getInt("kang2"));
         bean.setMoney(rs.getInt("money"));
         bean.setMem_count(rs.getInt("mem_count"));
         bean.setSet_kang1(rs.getInt("set_kang1"));
         bean.setSet_kang2(rs.getInt("set_kang2"));
         bean.setForum_id(rs.getInt("forum_id"));
         bean.setR_hyd(rs.getInt("hyd"));
         bean.setMin_lvl(rs.getInt("min_lvl"));
 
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
 
   public static ArrayList<MAF_Player> getSectPlayerRankListByMonth(int sectid, int year, int month)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SECT_MONTH_PLAYER_RANK);
       pstmt.setInt(1, sectid);
       pstmt.setInt(2, year);
       pstmt.setInt(3, month);
 
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         MAF_Player bean = new MAF_Player();
         bean.setReligionId(sectid);
         bean.setId(rs.getInt("id"));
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
         bean.setShowdilog(rs.getInt("showdilog"));
         bean.setAttpoint(rs.getInt("attpoint"));
         bean.setPk_flag(rs.getInt("pk_flag"));
         bean.setBag_grid(rs.getInt("bag_grid"));
         bean.setCreation_date_t(rs.getTimestamp("creation_date"));
         bean.setLast_logon(rs.getString("last_logon"));
         bean.setAct_time_min(rs.getInt("act_time_min"));
         bean.setJl_times(rs.getInt("jl_times"));
         bean.setDefault_attack_type(rs.getInt("default_attack_type"));
         bean.setDefault_hp_goods(rs.getInt("default_hp_goods"));
         bean.setDefault_mp_goods(rs.getInt("default_mp_goods"));
         bean.setHyd(rs.getInt("hyd"));
         bean.setSum_win_cnt(rs.getInt("point"));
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.SectFightDAO
 * JD-Core Version:    0.6.2
 */