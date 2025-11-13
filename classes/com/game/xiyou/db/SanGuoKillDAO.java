 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.SanGuoKillBean;
 import com.game.xiyou.bean.SanGuoKillFujiangBean;
 import com.game.xiyou.bean.SanGuoKill_item;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class SanGuoKillDAO
 {
   public static final String SELECT_Match = " select * from  xiyou_kill_match where state=0 ";
   public static final String zhanji = " select * from  xiyou_kill_match where game_id=? and turn_id=?";
   public static final String SELECT_fujiang_list = " select gid  ,name from  xiyou_kill_fujiang";
   public static final String SELECT_Generalrand8 = "SELECT * FROM xiyou_kill_fujiang ORDER BY rand() LIMIT 8";
   public static final String getgameid = "select game_id from xiyou_kill_match  order by game_id  desc limit 0,1";
   public static final String getallgameid = "select game_id from xiyou_kill_match group by game_id  order by game_id desc limit ?,?";
   public static final String getallgameidbystate = "select game_id from xiyou_kill_match where  state=1  and turn_id=4   group by game_id  order by game_id desc limit ?,?";
   private static final String INSERT_XiYouKill_MACTH1 = "insert into xiyou_kill_match  values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, DATE_ADD(now(), INTERVAL 7 MINUTE), now() )";
   private static final String INSERT_XiYouKill_MACTH2 = "insert into xiyou_kill_match  values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, DATE_ADD(now(), INTERVAL 8 MINUTE), now() )";
   private static final String INSERT_XiYouKill_MACTH3 = "insert into xiyou_kill_match  values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, DATE_ADD(now(), INTERVAL 9 MINUTE), now() )";
   private static final String INSERT_XiYouKill_MACTH4 = "insert into xiyou_kill_match  values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, DATE_ADD(now(), INTERVAL 10 MINUTE),now() )";
   private static final String update_XiYouMatchState = "update  xiyou_kill_match  set state=?,updatetime=now() where game_id=? and turn_id=? ";
   private static final String SelectGoldSilver = "select sum(gold) as gold,sum(silver) as silver from xiyou_kill_item where game_id=?";
   private static final String getRoleGoldSilver = "select sum(gold) as gold,sum(silver) as silver from xiyou_kill_item where game_id=? and role_id=? and gid=?";
   private static final String SelectRceGoldSilver = "select * from xiyou_kill_logs  where game_id=?";
   private static final String SelectRceGoldSilverByGameid = "select sum(gold) as gold,sum(silver) as silver ,sum(rec_silver) as rec_silver,sum(rec_gold) as rec_gold from xiyou_kill_logs where game_id=? ";
   private static final String SelectRoleGoldSilver = "select role_id,gold,silver,gid ,type from xiyou_kill_item where game_id=? and role_id=? order by createtime desc";
   private static final String getRolelist = "select game_id,role_id from xiyou_kill_item  where role_id=? group by game_id order by game_id desc limit ?,? ";
   private static final String getAllGoldSilver = "select *  from xiyou_kill_item limit ?,? ";
   private static final String CHECK_XiYouKill_STATE = "select game_id from xiyou_kill_match where state=0 and game_id=? and turn_id=?";
   private static final String UPDATE_XiYouKill_NEW_STATE = "update xiyou_kill_match set state=1,updatetime=now() where game_id=? and turn_id=? ";
   private static final String checkxiyou_item = "select game_id from xiyou_kill_item where game_id=? and role_id=? and type=? and gid=?";
   private static final String insert_XiYouKill_gold = "  INSERT INTO xiyou_kill_item   values(?,?,?,1,?,0,now()) ";
   private static final String insert_XiYouKill_silver = "INSERT INTO xiyou_kill_item   values(?,?,?,0,0,?,now()) ";
   private static final String update_XiYouKill_gold = "update xiyou_kill_item set gold=gold+?  where game_id=? and  role_id=? and gid=? and type=? ";
   private static final String update_XiYouKill_silver = "update xiyou_kill_item set silver=silver+?  where game_id=? and  role_id=? and gid=? and type=?  ";
   private static final String SelectRoleGoldbytype = "select role_id,gold,silver,gid ,type from xiyou_kill_item where game_id=? and role_id=? and   type =1  order by createtime desc";
   private static final String SelectRoleSilverbytype = "select role_id,gold,silver,gid ,type from xiyou_kill_item where game_id=? and role_id=? and type =0 order by createtime desc";
   private static final String getgoldlogs = " select role_id ,sum(rec_gold)   as rec_gold   from xiyou_kill_logs where  rec_gold >0     group by role_id order by rec_gold desc limit ?,?";
   private static final String getsilverlos = "select role_id ,sum(rec_silver) as rec_silver from xiyou_kill_logs where  rec_silver  >0  group by role_id order by rec_silver desc limit ?,?";
   private static final String getgidbygameid_role_id = "select gid from xiyou_kill_item where game_id=? and role_id=? group by gid";
   private static final String SelectRceGoldByGameid = "select role_id,rec_gold from xiyou_kill_logs where game_id=? and rec_gold>0  order by rec_gold desc limit ?,?";
   private static final String SelectRceSilverByGameid = "select role_id,rec_silver from xiyou_kill_logs where game_id=? and rec_silver>0 order by rec_silver desc limit ?,? ";
   private static final String SelectGoldCountbyGid = "select count(*) as count from xiyou_kill_item  where game_id =? And gid=? and gold>0 ";
   private static final String SelectSilverCountbyGid = "select count(*) as count from xiyou_kill_item  where game_id =? And gid=? and silver>0 ";
   private static final String Select_Golde_Roleid_byGid = "select * from xiyou_kill_item  where game_id =? And gid=? and gold>0 ";
   private static final String Select_Silver_Roleid_byGid = "select * from xiyou_kill_item  where game_id =? And gid=? and silver>0 ";
   private static final String checkxiyou_logs = "select game_id from xiyou_kill_logs where game_id=? and role_id=?";
   private static final String insert_XiYouKill_goldlogs = "insert into xiyou_kill_logs(game_id,role_id,gold,rec_gold ,createtime)  values(?,?,?,?,now()) ";
   private static final String insert_XiYouKill_silverlogs = "insert into xiyou_kill_logs(game_id,role_id,silver,rec_silver ,createtime)  values(?,?,?,?,now()) ";
   private static final String update_XiYouKill_goldlogs = "update xiyou_kill_logs set gold=gold+?,rec_gold =rec_gold+? where game_id=? and role_id=? ";
   private static final String update_XiYouKill_silverlogs = "update xiyou_kill_logs  set silver=silver+?,rec_silver=rec_silver+?  where game_id=? and role_id=? ";
   private static final String getSumGoldbyRoleid_Gid = "select sum(gold) as money from xiyou_kill_item  where game_id =? and  role_id=? And gid=?  ";
   private static final String getSumsilverbyRoleid_Gid = "select sum(silver) as money from xiyou_kill_item  where game_id =? and  role_id=? And gid=?";
   private static final String getSumGoldbyGid = "select sum(gold) as money from xiyou_kill_item  where game_id =?  And gid=?  ";
   private static final String getSumSilverbyGid = "select sum(silver) as money from xiyou_kill_item  where game_id =? And gid=?";
 
   public static ArrayList<SanGuoKillBean> getGeneralMatch()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" select * from  xiyou_kill_match where state=0 ");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SanGuoKillBean bean = new SanGuoKillBean();
         bean.setGame_id(rs.getInt("game_id"));
         bean.setTurn_id(rs.getInt("turn_id"));
         bean.setPlay1_1(rs.getInt("play1_1"));
         bean.setPlay1_2(rs.getInt("play1_2"));
         bean.setPlay2_1(rs.getInt("play2_1"));
         bean.setPlay2_2(rs.getInt("play2_2"));
         bean.setPlay3_1(rs.getInt("play3_1"));
         bean.setPlay3_2(rs.getInt("play3_2"));
         bean.setPlay4_1(rs.getInt("play4_1"));
         bean.setPlay4_2(rs.getInt("play4_2"));
         bean.setWin1(rs.getInt("win1"));
         bean.setWin2(rs.getInt("win2"));
         bean.setWin3(rs.getInt("win3"));
         bean.setWin4(rs.getInt("win4"));
         bean.setUpdatetime(rs.getString("updatetime"));
         bean.setCreatetime(rs.getString("createtime"));
 
         list.add(bean);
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
 
   public static SanGuoKillBean getzhanji(int gameid, int turnid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SanGuoKillBean bean = new SanGuoKillBean();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" select * from  xiyou_kill_match where game_id=? and turn_id=?");
       pstmt.setInt(1, gameid);
       pstmt.setInt(2, turnid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean.setGame_id(rs.getInt("game_id"));
         bean.setTurn_id(rs.getInt("turn_id"));
         bean.setPlay1_1(rs.getInt("play1_1"));
         bean.setPlay1_2(rs.getInt("play1_2"));
         bean.setPlay2_1(rs.getInt("play2_1"));
         bean.setPlay2_2(rs.getInt("play2_2"));
         bean.setPlay3_1(rs.getInt("play3_1"));
         bean.setPlay3_2(rs.getInt("play3_2"));
         bean.setPlay4_1(rs.getInt("play4_1"));
         bean.setPlay4_2(rs.getInt("play4_2"));
         bean.setWin1(rs.getInt("win1"));
         bean.setWin2(rs.getInt("win2"));
         bean.setWin3(rs.getInt("win3"));
         bean.setWin4(rs.getInt("win4"));
         bean.setState(rs.getInt("state"));
         bean.setUpdatetime(rs.getString("updatetime"));
         bean.setCreatetime(rs.getString("createtime"));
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
 
   public static int getgameid()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select game_id from xiyou_kill_match  order by game_id  desc limit 0,1");
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getInt("game_id");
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
     catch (Exception localException12) {
     }
     return -1;
   }
 
   public static ArrayList<SanGuoKillFujiangBean> getGeneralName()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" select gid  ,name from  xiyou_kill_fujiang");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SanGuoKillFujiangBean bean = new SanGuoKillFujiangBean();
         bean.setGid(rs.getInt("gid"));
         bean.setGidname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         list.add(bean);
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
 
   public static ArrayList<SanGuoKillFujiangBean> getGeneralrand()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_kill_fujiang ORDER BY rand() LIMIT 8");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SanGuoKillFujiangBean bean = new SanGuoKillFujiangBean();
         bean.setGid(rs.getInt("gid"));
         bean.setGidname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         list.add(bean);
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
 
   public static int insertXiYouKillMatch(int gameid, int turn_id, int play1_1, int play1_2, int win1, int play2_1, int play2_2, int win2, int play3_1, int play3_2, int win3, int play4_1, int play4_2, int win4)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (turn_id == 1)
         pstmt = con.prepareStatement("insert into xiyou_kill_match  values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, DATE_ADD(now(), INTERVAL 7 MINUTE), now() )");
       else if (turn_id == 2)
         pstmt = con.prepareStatement("insert into xiyou_kill_match  values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, DATE_ADD(now(), INTERVAL 8 MINUTE), now() )");
       else if (turn_id == 3)
         pstmt = con.prepareStatement("insert into xiyou_kill_match  values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, DATE_ADD(now(), INTERVAL 9 MINUTE), now() )");
       else if (turn_id == 4) {
         pstmt = con.prepareStatement("insert into xiyou_kill_match  values (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?, DATE_ADD(now(), INTERVAL 10 MINUTE),now() )");
       }
 
       pstmt.setInt(1, gameid);
       pstmt.setInt(2, turn_id);
       pstmt.setInt(3, play1_1);
       pstmt.setInt(4, play1_2);
       pstmt.setInt(5, win1);
       pstmt.setInt(6, play2_1);
       pstmt.setInt(7, play2_2);
       pstmt.setInt(8, win2);
       pstmt.setInt(9, play3_1);
       pstmt.setInt(10, play3_2);
       pstmt.setInt(11, win3);
       pstmt.setInt(12, play4_1);
       pstmt.setInt(13, play4_2);
       pstmt.setInt(14, win4);
       pstmt.setInt(15, 0);
 
       int r = pstmt.executeUpdate();
 
       if (r <= 0)
         return -1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally {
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
     return 1;
   }
 
   public static int update_XiYouMatchState(int gameid, int turnid, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update  xiyou_kill_match  set state=?,updatetime=now() where game_id=? and turn_id=? ");
       pstmt.setInt(1, state);
       pstmt.setInt(2, gameid);
       pstmt.setInt(3, turnid);
       pstmt.executeUpdate();
     } catch (Exception e) {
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
       catch (Exception localException4) {
       }
     }
     return 1;
   }
 
   public static SanGuoKill_item SelectGoldSilverCount(int gameid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SanGuoKill_item bean = new SanGuoKill_item();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(gold) as gold,sum(silver) as silver from xiyou_kill_item where game_id=?");
       pstmt.setInt(1, gameid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean.setGame_id(gameid);
         bean.setGold(rs.getInt("gold"));
         bean.setSilver(rs.getInt("silver"));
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
 
   public static SanGuoKill_item getRoleGoldSilverCount(int gameid, int roleid, int gid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SanGuoKill_item bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(gold) as gold,sum(silver) as silver from xiyou_kill_item where game_id=? and role_id=? and gid=?");
       pstmt.setInt(1, gameid);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, gid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new SanGuoKill_item();
         bean.setGame_id(gameid);
         bean.setUserid(roleid);
         bean.setGold(rs.getInt("gold"));
         bean.setSilver(rs.getInt("silver"));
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
 
   public static ArrayList<SanGuoKill_item> SelectRoleGoldSilverCount(int gameid, int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select role_id,gold,silver,gid ,type from xiyou_kill_item where game_id=? and role_id=? order by createtime desc");
       pstmt.setInt(1, gameid);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SanGuoKill_item bean = new SanGuoKill_item();
         bean.setGame_id(gameid);
         bean.setG_id(rs.getInt("gid"));
         bean.setUserid(rs.getInt("role_id"));
         bean.setGold(rs.getInt("gold"));
         bean.setSilver(rs.getInt("silver"));
         bean.setType(rs.getInt("type"));
         list.add(bean);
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
 
   public static ArrayList<SanGuoKill_item> SelectRoleGoldSilverCountbytype(int gameid, int roleid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 1)
         pstmt = con.prepareStatement("select role_id,gold,silver,gid ,type from xiyou_kill_item where game_id=? and role_id=? and   type =1  order by createtime desc");
       else {
         pstmt = con.prepareStatement("select role_id,gold,silver,gid ,type from xiyou_kill_item where game_id=? and role_id=? and type =0 order by createtime desc");
       }
       pstmt.setInt(1, gameid);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SanGuoKill_item bean = new SanGuoKill_item();
         bean.setGame_id(gameid);
         bean.setG_id(rs.getInt("gid"));
         bean.setUserid(rs.getInt("role_id"));
         bean.setGold(rs.getInt("gold"));
         bean.setSilver(rs.getInt("silver"));
         bean.setType(rs.getInt("type"));
         list.add(bean);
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
 
   public static ArrayList<SanGuoKill_item> getRoleList(int roleid, int pageid, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select game_id,role_id from xiyou_kill_item  where role_id=? group by game_id order by game_id desc limit ?,? ");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, pageid * length);
       pstmt.setInt(3, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SanGuoKill_item bean = new SanGuoKill_item();
         bean.setGame_id(rs.getInt("game_id"));
         bean.setUserid(rs.getInt("role_id"));
         list.add(bean);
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
 
   public static ArrayList<SanGuoKill_item> getgameid(int pageid, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select game_id from xiyou_kill_match group by game_id  order by game_id desc limit ?,?");
       pstmt.setInt(1, pageid * length);
       pstmt.setInt(2, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SanGuoKill_item bean = new SanGuoKill_item();
         bean.setGame_id(rs.getInt("game_id"));
         list.add(bean);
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
 
   public static ArrayList<SanGuoKill_item> getallgameidstateis1(int pageid, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select game_id from xiyou_kill_match where  state=1  and turn_id=4   group by game_id  order by game_id desc limit ?,?");
       pstmt.setInt(1, pageid * length);
       pstmt.setInt(2, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SanGuoKill_item bean = new SanGuoKill_item();
         bean.setGame_id(rs.getInt("game_id"));
         list.add(bean);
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
 
   public static ArrayList<SanGuoKill_item> getGoldSilver_list(int pageid, int length) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select *  from xiyou_kill_item limit ?,? ");
       pstmt.setInt(1, pageid * length);
       pstmt.setInt(2, length);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SanGuoKill_item bean = new SanGuoKill_item();
         bean.setGame_id(rs.getInt("game_id"));
         bean.setUserid(rs.getInt("role_id"));
         bean.setG_id(rs.getInt("gid"));
         bean.setGold(rs.getInt("gold"));
         bean.setSilver(rs.getInt("silver"));
         bean.setType(rs.getInt("type"));
         list.add(bean);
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
 
   public static ArrayList<SanGuoKill_item> getlogs(int gameid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_kill_logs  where game_id=?");
       pstmt.setInt(1, gameid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SanGuoKill_item bean = new SanGuoKill_item();
         bean.setGame_id(rs.getInt("game_id"));
         bean.setUserid(rs.getInt("role_id"));
         bean.setGold(rs.getInt("gold"));
         bean.setSilver(rs.getInt("silver"));
         bean.setRec_gold(rs.getInt("rec_gold"));
         bean.setRec_sivler(rs.getInt("rec_silver"));
         list.add(bean);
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
 
   public static ArrayList<SanGuoKill_item> getrecgold_recsilverlogs(int type, int pageid, int length)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 1) {
         pstmt = con.prepareStatement(" select role_id ,sum(rec_gold)   as rec_gold   from xiyou_kill_logs where  rec_gold >0     group by role_id order by rec_gold desc limit ?,?");
         pstmt.setInt(1, pageid * length);
         pstmt.setInt(2, length);
       } else {
         pstmt = con.prepareStatement("select role_id ,sum(rec_silver) as rec_silver from xiyou_kill_logs where  rec_silver  >0  group by role_id order by rec_silver desc limit ?,?");
         pstmt.setInt(1, pageid * length);
         pstmt.setInt(2, length);
       }
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SanGuoKill_item bean = new SanGuoKill_item();
         bean.setUserid(rs.getInt("role_id"));
         if (type == 1)
           bean.setRec_gold(rs.getInt("rec_gold"));
         else {
           bean.setRec_sivler(rs.getInt("rec_silver"));
         }
         list.add(bean);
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
 
   public static SanGuoKill_item getlog(int gameid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     SanGuoKill_item bean = new SanGuoKill_item();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select sum(gold) as gold,sum(silver) as silver ,sum(rec_silver) as rec_silver,sum(rec_gold) as rec_gold from xiyou_kill_logs where game_id=? ");
       pstmt.setInt(1, gameid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         bean.setGame_id(gameid);
         bean.setGold(rs.getInt("gold"));
         bean.setSilver(rs.getInt("silver"));
         bean.setRec_gold(rs.getInt("rec_gold"));
         bean.setRec_sivler(rs.getInt("rec_silver"));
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
 
   public static ArrayList<SanGuoKill_item> getgid(int gameid, int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select gid from xiyou_kill_item where game_id=? and role_id=? group by gid");
       pstmt.setInt(1, gameid);
       pstmt.setInt(2, role_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SanGuoKill_item bean = new SanGuoKill_item();
         bean.setGame_id(gameid);
         bean.setUserid(role_id);
         bean.setG_id(rs.getInt("gid"));
         list.add(bean);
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
 
   public static synchronized void check_xiyouskill_state(int gameid, int turnid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select game_id from xiyou_kill_match where state=0 and game_id=? and turn_id=?");
       pstmt.setInt(1, gameid);
       pstmt.setInt(2, turnid);
       rs = pstmt.executeQuery();
       if (!rs.next()) {
         return;
       }
 
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement("update xiyou_kill_match set state=1,updatetime=now() where game_id=? and turn_id=? ");
       pstmt.setInt(1, gameid);
       pstmt.setInt(2, turnid);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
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
   }
 
   public static int check_xiyouitem(int gameid, int roleid, int type, int gid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select game_id from xiyou_kill_item where game_id=? and role_id=? and type=? and gid=?");
       pstmt.setInt(1, gameid);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, type);
       pstmt.setInt(4, gid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return 1;
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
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
     return -1;
   }
 
   public static int intsert_xiyoukill_item(int gameid, int roleid, int gid, int type, int money) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 1)
         pstmt = con.prepareStatement("  INSERT INTO xiyou_kill_item   values(?,?,?,1,?,0,now()) ");
       else {
         pstmt = con.prepareStatement("INSERT INTO xiyou_kill_item   values(?,?,?,0,0,?,now()) ");
       }
 
       pstmt.setInt(1, gameid);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, gid);
       pstmt.setInt(4, money);
       int r = pstmt.executeUpdate();
 
       if (r <= 0)
         return -1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally {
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
     return 1;
   }
 
   public static int update_xiyoukill_item(int gameid, int roleid, int gid, int type, int money) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 1)
         pstmt = con.prepareStatement("update xiyou_kill_item set gold=gold+?  where game_id=? and  role_id=? and gid=? and type=? ");
       else {
         pstmt = con.prepareStatement("update xiyou_kill_item set silver=silver+?  where game_id=? and  role_id=? and gid=? and type=?  ");
       }
 
       pstmt.setInt(1, money);
       pstmt.setInt(2, gameid);
       pstmt.setInt(3, roleid);
       pstmt.setInt(4, gid);
       pstmt.setInt(5, type);
 
       int r = pstmt.executeUpdate();
 
       if (r <= 0)
         return -1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally {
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
     return 1;
   }
 
   public static ArrayList<SanGuoKill_item> getPrizeList(int gameid, int type, int pageid, int length)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 1)
         pstmt = con.prepareStatement("select role_id,rec_gold from xiyou_kill_logs where game_id=? and rec_gold>0  order by rec_gold desc limit ?,?");
       else {
         pstmt = con.prepareStatement("select role_id,rec_silver from xiyou_kill_logs where game_id=? and rec_silver>0 order by rec_silver desc limit ?,? ");
       }
 
       pstmt.setInt(1, gameid);
       pstmt.setInt(2, pageid * length);
       pstmt.setInt(3, length);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         SanGuoKill_item bean = new SanGuoKill_item();
 
         bean.setGame_id(gameid);
         bean.setUserid(rs.getInt("role_id"));
         if (type == 1)
           bean.setRec_gold(rs.getInt("rec_gold"));
         else {
           bean.setRec_sivler(rs.getInt("rec_silver"));
         }
 
         list.add(bean);
       }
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
       catch (Exception localException4) {
       }
     }
     return list;
   }
 
   public static int getCountbyGId(int game_id, int gid, int type)
   {
     int count = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 1) {
         pstmt = con.prepareStatement("select count(*) as count from xiyou_kill_item  where game_id =? And gid=? and gold>0 ");
         pstmt.setInt(1, game_id);
         pstmt.setInt(2, gid);
       } else {
         pstmt = con.prepareStatement("select count(*) as count from xiyou_kill_item  where game_id =? And gid=? and silver>0 ");
         pstmt.setInt(1, game_id);
         pstmt.setInt(2, gid);
       }
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
         count = new Integer(rs.getInt("count")).intValue();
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
 
   public static ArrayList<SanGuoKill_item> getRoleidbyGid(int game_id, int gid, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 1) {
         pstmt = con.prepareStatement("select * from xiyou_kill_item  where game_id =? And gid=? and gold>0 ");
         pstmt.setInt(1, game_id);
         pstmt.setInt(2, gid);
       } else {
         pstmt = con.prepareStatement("select * from xiyou_kill_item  where game_id =? And gid=? and silver>0 ");
         pstmt.setInt(1, game_id);
         pstmt.setInt(2, gid);
       }
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         SanGuoKill_item bean = new SanGuoKill_item();
         bean.setGame_id(rs.getInt("game_id"));
         bean.setUserid(rs.getInt("role_id"));
         bean.setType(rs.getInt("type"));
         bean.setG_id(rs.getInt("gid"));
         if (type == 1)
           bean.setGold(rs.getInt("gold"));
         else {
           bean.setSilver(rs.getInt("silver"));
         }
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
 
   public static int check_xiyoukill_logs(int gameid, int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select game_id from xiyou_kill_logs where game_id=? and role_id=?");
       pstmt.setInt(1, gameid);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return 1;
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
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
     return -1;
   }
 
   public static int insert_sanuokill_logs(int gameid, int roleid, int type, long money, long rec_money)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 1)
         pstmt = con.prepareStatement("insert into xiyou_kill_logs(game_id,role_id,gold,rec_gold ,createtime)  values(?,?,?,?,now()) ");
       else {
         pstmt = con.prepareStatement("insert into xiyou_kill_logs(game_id,role_id,silver,rec_silver ,createtime)  values(?,?,?,?,now()) ");
       }
 
       pstmt.setInt(1, gameid);
       pstmt.setInt(2, roleid);
       pstmt.setLong(3, money);
       pstmt.setLong(4, rec_money);
       int r = pstmt.executeUpdate();
 
       if (r <= 0)
         return -1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally {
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
     return 1;
   }
 
   public static int update_sanuokill_logs(int gameid, int roleid, int type, long money, long rec_money)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 1)
         pstmt = con.prepareStatement("update xiyou_kill_logs set gold=gold+?,rec_gold =rec_gold+? where game_id=? and role_id=? ");
       else {
         pstmt = con.prepareStatement("update xiyou_kill_logs  set silver=silver+?,rec_silver=rec_silver+?  where game_id=? and role_id=? ");
       }
 
       pstmt.setLong(1, money);
       pstmt.setLong(2, rec_money);
       pstmt.setInt(3, gameid);
       pstmt.setInt(4, roleid);
       int r = pstmt.executeUpdate();
 
       if (r <= 0)
         return -1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally {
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
     return 1;
   }
 
   public static int getSumGoldbyRoleid_Gid(int game_id, int role_id, int gid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 1) {
         pstmt = con.prepareStatement("select sum(gold) as money from xiyou_kill_item  where game_id =? and  role_id=? And gid=?  ");
         pstmt.setInt(1, game_id);
         pstmt.setInt(2, role_id);
         pstmt.setInt(3, gid);
       } else {
         pstmt = con.prepareStatement("select sum(silver) as money from xiyou_kill_item  where game_id =? and  role_id=? And gid=?");
         pstmt.setInt(1, game_id);
         pstmt.setInt(2, role_id);
         pstmt.setInt(3, gid);
       }
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return rs.getInt("money");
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
     return -1;
   }
 
   public static int getSumGoldbyGid(int game_id, int gid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 1) {
         pstmt = con.prepareStatement("select sum(gold) as money from xiyou_kill_item  where game_id =?  And gid=?  ");
         pstmt.setInt(1, game_id);
         pstmt.setInt(2, gid);
       } else {
         pstmt = con.prepareStatement("select sum(silver) as money from xiyou_kill_item  where game_id =? And gid=?");
         pstmt.setInt(1, game_id);
         pstmt.setInt(2, gid);
       }
 
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return rs.getInt("money");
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
     return -1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.SanGuoKillDAO
 * JD-Core Version:    0.6.2
 */