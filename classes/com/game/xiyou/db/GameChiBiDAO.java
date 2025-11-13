 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.GameChiBiRnd;
 import com.game.xiyou.bean.GameChiBiRole;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class GameChiBiDAO
 {
   public static String SELECT_RND_RCD = "SELECT * FROM game_chibi_rnd ORDER BY rnd_num DESC";
   public static String SELECT_RND_RESULT = "SELECT result FROM game_chibi_rnd WHERE rnd_num = ?";
   public static String SELECT_RND_RESULT_TWO = "SELECT result_two FROM game_chibi_rnd WHERE rnd_num = ?";
   public static String SELECT_RND = "SELECT * FROM game_chibi_rnd ORDER BY rnd_num DESC LIMIT 1";
   public static String INSERT_RND_RCD = "INSERT INTO game_chibi_rnd(rnd_num, result_two,creation_time) VALUES (?,?, NOW())";
   public static String CLEAR_RND_RCD = "DELETE game_chibi_rnd";
   public static String UPDATE_RND_RCD = "UPDATE game_chibi_rnd SET result=?, bonus_gold_sum = ?, bonus_silver_sum = ? WHERE rnd_num = ?";
 
   public static String INSERT_EXP_REINFORCE = "INSERT INTO game_chibi_role(role_id,rnd_num,side,gold,silver,creation_time) VALUES (?,?,?,?,?,NOW())";
   public static String UPDATE_WAGER_RESULT_EXP = "UPDATE game_chibi_role SET bonus_gold = ?,bonus_silver = ?,award = 1 WHERE wager_id = ?";
   public static String UPDATE_USER_WAGER_RCD_EXP_BY_SIDE = "UPDATE game_chibi_role SET gold = gold + ?, silver = silver + ? WHERE wager_id = ?";
   public static String SELECT_USER_WAGER_RCD_BY_SIDE = "SELECT * FROM game_chibi_role WHERE role_id = ? AND rnd_num = ? AND side = ?";
 
   public static String SELECT_USER_WAGER_RCD_SIDE_BY_RND = "SELECT * FROM game_chibi_role WHERE role_id = ? AND rnd_num = ? ";
 
   public static String SELECT_USER_WAGER_RCD_BY_USER = "SELECT rnd_num, side, gold, bonus_gold,silver, bonus_silver,award,creation_time FROM game_chibi_role WHERE role_id = ? ORDER BY rnd_num DESC limit ?,50";
 
   public static String SELECT_USER_WAGER_RCD_BY_RND = "SELECT side, SUM(gold),bonus_gold,SUM(silver),bonus_silver FROM game_chibi_role WHERE role_id = ? AND rnd_num = ? GROUP BY side ORDER BY side";
   public static String SELECT_SIDE_SUPPLY = "SELECT side, SUM(gold),bonus_gold,SUM(silver),bonus_silver FROM game_chibi_role WHERE rnd_num = ? GROUP BY side ORDER BY SUM(silver) DESC";
   public static String SELECT_RND_WINNER = "SELECT wager_id, role_id, SUM(silver) FROM game_chibi_role WHERE side = ? AND rnd_num = ? GROUP BY role_id ORDER BY SUM(silver) DESC";
   public static String SELECT_USER_RNKING = "SELECT role_id, SUM(bonus_silver) FROM game_chibi_role GROUP BY role_id ORDER BY SUM(bonus_silver) DESC";
   public static String SELECT_USER_RNKING_BY_RND = "SELECT role_id, SUM(bonus_gold),SUM(bonus_silver) FROM game_chibi_role WHERE rnd_num = ? AND bonus_silver != 0 GROUP BY role_id ORDER BY SUM(bonus_silver) DESC";
 
   public static String SELECT_USER_BY_RNDNUM = "SELECT * FROM game_chibi_role WHERE  rnd_num = ?";
 
   public static String SELECT_USER_AWARD_EXP = "select * from game_chibi_role where award = 1 and role_id = ?";
 
   public static String UPDATE_USER_AWARD_EXP_STATE = "update game_chibi_role set award = 2 where wager_id = ?";
 
   public static void insertRnd(int iRndNum,int num)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(INSERT_RND_RCD);
       ps.setInt(1, iRndNum);
       ps.setInt(2, num);
       ps.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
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
 
   public static void clearRnd()
   {
     Connection con = null;
     PreparedStatement ps = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(CLEAR_RND_RCD);
       ps.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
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
 
   public static void updateRnd(int result, int goldsum,int expsum, int rndNum)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(UPDATE_RND_RCD);
       ps.setInt(1, result);
       ps.setInt(2, goldsum);
       ps.setInt(3, expsum);
       ps.setInt(4, rndNum);
       ps.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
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
 
   public static ArrayList<GameChiBiRnd> getRndList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList rndList = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_RND_RCD);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         GameChiBiRnd rnd = new GameChiBiRnd();
         rnd.setRndNum(rs.getInt(1));
         rnd.setResult(rs.getInt(2));
         rnd.setBonusGoldSum(rs.getInt(3));
         rnd.setBonusSilverSum(rs.getInt(4));
         rnd.setCreationTime(rs.getTimestamp(5));
 
         rndList.add(rnd);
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
 
     return rndList;
   }
 
   public static GameChiBiRnd getLastRnd()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     GameChiBiRnd rnd = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_RND);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         rnd = new GameChiBiRnd();
         rnd.setRndNum(rs.getInt(1));
         rnd.setResult(rs.getInt(2));
         rnd.setBonusGoldSum(rs.getInt(3));
         rnd.setBonusSilverSum(rs.getInt(4));
         rnd.setCreationTime(rs.getTimestamp(5));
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
 
     return rnd;
   }
 
   public static int getRndResult(int rndNum)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int result = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_RND_RESULT);
       pstmt.setInt(1, rndNum);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         result = rs.getInt(1);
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
 
     return result;
   }
   public static int getResult2(int rndNum)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int result = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_RND_RESULT_TWO);
       pstmt.setInt(1, rndNum);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         result = rs.getInt(1);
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
 
     return result;
   }
 
   public static void insertWagerRcd(int roleId, int iRndNum, int iSide, int iNum,int iNum2)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(INSERT_EXP_REINFORCE);
       ps.setInt(1, roleId);
       ps.setInt(2, iRndNum);
       ps.setInt(3, iSide);
       ps.setInt(4, iNum);
       ps.setInt(5, iNum2);
       ps.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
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
 
   public static void updateUserWagerRcdBySide(int wagerId, int iNum,int iNum2)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_USER_WAGER_RCD_EXP_BY_SIDE);
 
       pstmt.setInt(1, iNum);
       pstmt.setInt(2, iNum2);
       pstmt.setInt(3, wagerId);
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
 
   public static GameChiBiRole getUserWagerRcdBySide(int roleId, int iRndNum, int iSide)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     GameChiBiRole role = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_WAGER_RCD_BY_SIDE);
       pstmt.setInt(1, roleId);
       pstmt.setInt(2, iRndNum);
       pstmt.setInt(3, iSide);
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         role = new GameChiBiRole();
         role.setWagerId(rs.getInt(1));
         role.setRoleId(rs.getInt(2));
         role.setRndNum(rs.getInt(3));
         role.setSide(rs.getInt(4));
         role.setGold(rs.getInt(5));
         role.setSilver(rs.getInt(6));
         role.setBonusGold(rs.getInt(7));
         role.setBonusSilver(rs.getInt(8));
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
 
     return role;
   }
 
   public static ArrayList<GameChiBiRole> getUserWagerRcd(int roleId, int pageid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList List = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_WAGER_RCD_BY_USER);
       pstmt.setInt(1, roleId);
       pstmt.setInt(2, pageid);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         GameChiBiRole role = new GameChiBiRole();
         role.setRndNum(rs.getInt(1));
         role.setSide(rs.getInt(2));
         role.setGold(rs.getInt(3));
         role.setBonusGold(rs.getInt(4));
         role.setSilver(rs.getInt(5));
         role.setBonusSilver(rs.getInt(6));
         role.setAward(rs.getInt("award"));
         role.setCreation_date(rs.getTimestamp("creation_time"));
 
         List.add(role);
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
 
     return List;
   }
 
   public static ArrayList<GameChiBiRole> getUserRndWager(int roleId, int rndNum)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList List = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_WAGER_RCD_BY_RND);
       pstmt.setInt(1, roleId);
       pstmt.setInt(2, rndNum);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         GameChiBiRole role = new GameChiBiRole();
         role.setSide(rs.getInt(1));
         role.setGold(rs.getInt(2));
         role.setBonusGold(rs.getInt(3));
         role.setSilver(rs.getInt(4));
         role.setBonusSilver(rs.getInt(5));
 
         List.add(role);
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
 
     return List;
   }
 
   public static ArrayList<GameChiBiRole> getSideSupply(int rndNum)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList SupplyList = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SIDE_SUPPLY);
       pstmt.setInt(1, rndNum);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         GameChiBiRole role = new GameChiBiRole();
         role.setSide(rs.getInt(1));
         role.setGold(rs.getInt(2));
         role.setBonusGold(rs.getInt(3));
         role.setSilver(rs.getInt(4));
         role.setBonusSilver(rs.getInt(5));
 
         SupplyList.add(role);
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
 
     return SupplyList;
   }
 
   public static void updateWagerResult(int wagerId, int iNum,int iNum2) {
     Connection con = null;
     PreparedStatement ps = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(UPDATE_WAGER_RESULT_EXP);
 
       ps.setInt(1, iNum);
       ps.setInt(2, iNum2);
       ps.setInt(3, wagerId);
       ps.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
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
 
   public static ArrayList<GameChiBiRole> getRndWinner(int iSide, int iRndNum)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList List = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_RND_WINNER);
       pstmt.setInt(1, iSide);
       pstmt.setInt(2, iRndNum);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         GameChiBiRole role = new GameChiBiRole();
         role.setWagerId(rs.getInt(1));
         role.setRoleId(rs.getInt(2));
         role.setSilver(rs.getInt(3));
 
         List.add(role);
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
 
     return List;
   }
 
   public static ArrayList<GameChiBiRole> getUserByRndNum(int iRndNum)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList List = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_BY_RNDNUM);
       pstmt.setInt(1, iRndNum);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         GameChiBiRole role = new GameChiBiRole();
         role.setWagerId(rs.getInt("wager_id"));
         role.setRoleId(rs.getInt("role_id"));
         role.setGold(rs.getInt("gold"));
         role.setSilver(rs.getInt("silver"));
         role.setSide(rs.getInt("side"));
         List.add(role);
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
 
     return List;
   }
 
   public static GameChiBiRole getUserAwardSilver(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     GameChiBiRole role = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_AWARD_EXP);
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         role = new GameChiBiRole();
         role.setWagerId(rs.getInt("wager_id"));
         role.setRoleId(rs.getInt("role_id"));
         role.setGold(rs.getInt("gold"));
         role.setBonusGold(rs.getInt("bonus_gold"));
         role.setSilver(rs.getInt("silver"));
         role.setBonusSilver(rs.getInt("bonus_silver"));
         role.setAward(rs.getInt("award"));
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
 
     return role;
   }
 
   public static void updateUserAwardExpState(int wagerId)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(UPDATE_USER_AWARD_EXP_STATE);
       ps.setInt(1, wagerId);
       ps.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         ps.close();
       }
       catch (Exception localException1)
       {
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
       }
       catch (Exception localException3)
       {
       }
       try {
         con.close();
       }
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static ArrayList<GameChiBiRole> getUserRankingList() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList rankingList = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_RNKING);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         if (rs.getInt(2) != 0)
         {
           GameChiBiRole role = new GameChiBiRole();
           role.setRoleId(rs.getInt(1));
           role.setBonusSilver(rs.getInt(2));
 
           rankingList.add(role);
         }
       }
     }
     catch (Exception e) {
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
 
     return rankingList;
   }
 
   public static ArrayList<GameChiBiRole> getUserRndRankingList(int rndNum)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList rankingList = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_RNKING_BY_RND);
       pstmt.setInt(1, rndNum);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         GameChiBiRole role = new GameChiBiRole();
         role.setRoleId(rs.getInt(1));
         role.setBonusGold(rs.getInt(2));
         role.setBonusSilver(rs.getInt(3));
 
         rankingList.add(role);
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
 
     return rankingList;
   }
 
   public static int getUserWagerRcdSideByRND(int roleId, int iRndNum)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     GameChiBiRole role = null;
     int side = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_WAGER_RCD_SIDE_BY_RND);
       pstmt.setInt(1, roleId);
       pstmt.setInt(2, iRndNum);
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         side = rs.getInt("side");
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
 
     return side;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.GameChiBiDAO
 * JD-Core Version:    0.6.2
 */