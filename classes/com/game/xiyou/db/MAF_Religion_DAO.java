 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MAF_Player;
 import com.game.xiyou.bean.MAF_Religion_Bean;
 import com.game.xiyou.bean.ReligionPair;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.sql.Timestamp;
 import java.util.ArrayList;
 import java.util.List;
 
 public class MAF_Religion_DAO
 {
   private static final String SELECT_RELIGION_LEADER = "SELECT A.* FROM `xiyou_user_role` AS A, `xiyou_religion_member` AS B WHERE B.r_id = ? AND B.`status` = 2 AND A.id = B.user_id";
   private static final String INSERT_MASTER_RELIGION = "INSERT INTO d_game_maf_religion(game_times, religion_type, area_id, religion_id, master_id, name, credit, descr, state, level, kang1, kang2, money, mem_count, set_kang1, set_kang2, forum_id, hyd, min_lvl, point, `order`, type_drew_flag)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);";
   private static final String INSERT_MASTER_RELIGION_M = "INSERT INTO d_game_maf_religion_m(game_times, religion_type, area_id, religion_id, master_id, name, credit, descr, state, level, kang1, kang2, money, mem_count, set_kang1, set_kang2, forum_id, hyd, min_lvl, point, `order`, type_drew_flag)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);";
   private static final String UPDATE_MASTER_RELIGOIN_STATE = "UPDATE `d_game_maf_religion` SET type_drew_flag = ? WHERE game_times = ? AND area_id = ? AND religion_id = ?";
   private static final String UPDATE_MASTER_RELIGOIN_STATE_M = "UPDATE `d_game_maf_religion_m` SET type_drew_flag = ? WHERE game_times = ? AND area_id = ? AND religion_id = ?";
   private static final String SELECT_MASTER_RELIGION = "SELECT * FROM d_game_maf_religion WHERE game_times = ? ORDER BY point DESC";
   private static final String SELECT_MASTER_RELIGION_M = "SELECT * FROM d_game_maf_religion_m WHERE game_times = ? ORDER BY point DESC";
   private static final String INSERT_MASTER_PLAYER = "INSERT INTO d_game_maf_religion_player(game_times, area_id, role_id, name, lvl, today_point, today_win_cnt, today_times, sum_point, sum_win_cnt, sum_times, religion_id, qualify, lastupdatetime)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,NOW())";
   private static final String INSERT_MASTER_PLAYER_M = "INSERT INTO d_game_maf_religion_player_m(game_times, area_id, role_id, name, lvl, today_point, today_win_cnt, today_times, sum_point, sum_win_cnt, sum_times, religion_id, qualify, lastupdatetime)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,NOW())";
   private static final String DELETE_MASTER_PLAYER_LIST = "DELETE FROM d_game_maf_religion_player WHERE game_times = ? AND area_id = ? AND religion_id = ?";
   private static final String DELETE_MASTER_PLAYER_LIST_M = "DELETE FROM d_game_maf_religion_player_m WHERE game_times = ? AND area_id = ? AND religion_id = ?";
   private static final String UPDATE_MASTER_PLAYER_QUALIFY = "UPDATE `d_game_maf_religion_player` SET qualify = ? WHERE game_times = ? AND area_id = ? AND role_id = ?";
   private static final String UPDATE_MASTER_PLAYER_QUALIFY_M = "UPDATE `d_game_maf_religion_player_m` SET qualify = ? WHERE game_times = ? AND area_id = ? AND role_id = ?";
   private static final String UPDATE_MASTER_PLAYER_AWARDED = "UPDATE `d_game_maf_religion_player` SET awarded = 1 WHERE game_times = ? AND area_id = ? AND role_id = ?";
   private static final String UPDATE_MASTER_PLAYER_AWARDED_M = "UPDATE `d_game_maf_religion_player_m` SET awarded = 1 WHERE game_times = ? AND area_id = ? AND role_id = ?";
   private static final String SELECT_MASTER_PLAYER = "SELECT * FROM d_game_maf_religion_player WHERE game_times = ? ORDER BY sum_win_cnt DESC";
   private static final String SELECT_MASTER_PLAYER_M = "SELECT * FROM d_game_maf_religion_player_m WHERE game_times = ? ORDER BY sum_win_cnt DESC";
   private static final String SELECT_MASTER_WINNER_LIST = "SELECT * FROM d_game_maf_religion WHERE game_times = ? AND `order` <> 0  ORDER BY religion_type, `order`;";
   private static final String SELECT_MASTER_WINNER_LIST_M = "SELECT * FROM d_game_maf_religion_m WHERE game_times = ? AND `order` <> 0  ORDER BY religion_type, `order`;";
   private static final String SELECT_MASTER_CHAMPION_LIST = "SELECT * FROM `d_game_maf_religion` WHERE religion_type = 1 AND `order` = 1 ORDER BY game_times ASC";
   private static final String UPDATE_MASTER_RELIGOIN_PAIR_STATE = "UPDATE `d_game_maf_religion_pair` SET drew_flag = ? WHERE game_times = ? AND turn_id = ? AND pair_type = ? AND pair_id = ?";
   private static final String SELECT_MASTER_RELIGOIN_PAIR = "SELECT * FROM `d_game_maf_religion_pair` WHERE game_times = ? ORDER BY turn_id, pair_type, pair_id";
   private static final String UPDATE_MASTER_RELIGOIN_PAIR_STATE_M = "UPDATE `d_game_maf_religion_pair_m` SET drew_flag = ? WHERE game_times = ? AND turn_id = ? AND pair_type = ? AND pair_id = ?";
   private static final String SELECT_MASTER_RELIGOIN_PAIR_M = "SELECT * FROM `d_game_maf_religion_pair_m` WHERE game_times = ? ORDER BY turn_id, pair_type, pair_id";
 
   public static MAF_Player getReligionLeader(int religion_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     MAF_Player bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT A.* FROM `xiyou_user_role` AS A, `xiyou_religion_member` AS B WHERE B.r_id = ? AND B.`status` = 2 AND A.id = B.user_id");
       pstmt.setInt(1, religion_id);
 
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         bean = new MAF_Player();
         bean.setReligionId(religion_id);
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
 
   public static void insertMasterReligionList(int game_times, int game_mode, List<MAF_Religion_Bean> list)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       if (1 == game_mode)
       {
         pstmt = con.prepareStatement("INSERT INTO d_game_maf_religion_m(game_times, religion_type, area_id, religion_id, master_id, name, credit, descr, state, level, kang1, kang2, money, mem_count, set_kang1, set_kang2, forum_id, hyd, min_lvl, point, `order`, type_drew_flag)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);");
       }
       else
       {
         pstmt = con.prepareStatement("INSERT INTO d_game_maf_religion(game_times, religion_type, area_id, religion_id, master_id, name, credit, descr, state, level, kang1, kang2, money, mem_count, set_kang1, set_kang2, forum_id, hyd, min_lvl, point, `order`, type_drew_flag)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?);");
       }
 
       for (MAF_Religion_Bean religion : list)
       {
         pstmt.setInt(1, game_times);
         pstmt.setInt(2, 3);
         pstmt.setInt(3, religion.getSubAreaId());
         pstmt.setInt(4, religion.getId());
         pstmt.setInt(5, religion.getMaster_id());
         pstmt.setString(6, Tools.getString_gbk_to_iso(religion.getName()));
         pstmt.setInt(7, religion.getCredit());
         pstmt.setString(8, Tools.getString_gbk_to_iso(religion.getDescr()));
         pstmt.setInt(9, religion.getState());
         pstmt.setInt(10, religion.getLevel());
         pstmt.setInt(11, religion.getKang1());
         pstmt.setInt(12, religion.getKang2());
         pstmt.setInt(13, religion.getMoney());
         pstmt.setInt(14, religion.getMem_count());
         pstmt.setInt(15, religion.getSet_kang1());
         pstmt.setInt(16, religion.getSet_kang2());
         pstmt.setInt(17, religion.getForum_id());
         pstmt.setInt(18, religion.getR_hyd());
         pstmt.setInt(19, religion.getMin_lvl());
         pstmt.setInt(20, 0);
         if (1 == game_mode)
         {
           pstmt.setInt(21, religion.getOrder());
         }
         else
         {
           pstmt.setInt(21, 0);
         }
         pstmt.setInt(22, 0);
 
         pstmt.executeUpdate();
       }
 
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
 
   public static void updateMasterReligionTypeDrew(int game_times, int game_mode, int area_id, int religion_id, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       if (1 == game_mode)
       {
         pstmt = con.prepareStatement("UPDATE `d_game_maf_religion_m` SET type_drew_flag = ? WHERE game_times = ? AND area_id = ? AND religion_id = ?");
       }
       else
       {
         pstmt = con.prepareStatement("UPDATE `d_game_maf_religion` SET type_drew_flag = ? WHERE game_times = ? AND area_id = ? AND religion_id = ?");
       }
 
       pstmt.setInt(1, state);
       pstmt.setInt(2, game_times);
       pstmt.setInt(3, area_id);
       pstmt.setInt(4, religion_id);
 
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
 
   public static List<MAF_Religion_Bean> getMasterReligionList(int gameTimes, int game_mode)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     List list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       if (1 == game_mode)
       {
         pstmt = con.prepareStatement("SELECT * FROM d_game_maf_religion_m WHERE game_times = ? ORDER BY point DESC");
       }
       else
       {
         pstmt = con.prepareStatement("SELECT * FROM d_game_maf_religion WHERE game_times = ? ORDER BY point DESC");
       }
       pstmt.setInt(1, gameTimes);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         MAF_Religion_Bean rel = new MAF_Religion_Bean();
 
         rel.setGameTimes(gameTimes);
         rel.setType(rs.getInt("religion_type"));
         rel.setSubAreaId(rs.getInt("area_id"));
         rel.setId(rs.getInt("religion_id"));
         rel.setMaster_id(rs.getInt("master_id"));
         rel.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         rel.setCredit(rs.getInt("credit"));
         rel.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         rel.setState(rs.getInt("state"));
         rel.setLevel(rs.getInt("level"));
         rel.setKang1(rs.getInt("kang1"));
         rel.setKang2(rs.getInt("kang2"));
         rel.setMoney(rs.getInt("money"));
         rel.setMem_count(rs.getInt("mem_count"));
         rel.setSet_kang1(rs.getInt("set_kang1"));
         rel.setSet_kang2(rs.getInt("set_kang2"));
         rel.setForum_id(rs.getInt("forum_id"));
         rel.setR_hyd(rs.getInt("hyd"));
         rel.setMin_lvl(rs.getInt("min_lvl"));
         rel.setPoint(rs.getInt("point"));
         rel.setOrder(rs.getInt("order"));
         rel.setType_drew_flag(rs.getInt("type_drew_flag"));
         list.add(rel);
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
 
   public static void insertMasterPlayerList(int game_times, int game_mode, List<MAF_Player> playerList)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       if (1 == game_mode)
       {
         pstmt = con.prepareStatement("INSERT INTO d_game_maf_religion_player_m(game_times, area_id, role_id, name, lvl, today_point, today_win_cnt, today_times, sum_point, sum_win_cnt, sum_times, religion_id, qualify, lastupdatetime)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,NOW())");
       }
       else
       {
         pstmt = con.prepareStatement("INSERT INTO d_game_maf_religion_player(game_times, area_id, role_id, name, lvl, today_point, today_win_cnt, today_times, sum_point, sum_win_cnt, sum_times, religion_id, qualify, lastupdatetime)VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,NOW())");
       }
 
       for (MAF_Player player : playerList)
       {
         pstmt.setInt(1, game_times);
         pstmt.setInt(2, SanGuoUtil.getSubAreaId());
         pstmt.setInt(3, player.getId());
 
         pstmt.setString(4, Tools.getString_gbk_to_iso(player.getName()));
         pstmt.setInt(5, player.getLvl());
 
         pstmt.setInt(6, 0);
         pstmt.setInt(7, 0);
         pstmt.setInt(8, 0);
 
         pstmt.setInt(9, 0);
         pstmt.setInt(10, 0);
         pstmt.setInt(11, 0);
 
         pstmt.setInt(12, player.getReligionId());
         pstmt.setInt(13, player.getQualify_status());
 
         pstmt.executeUpdate();
       }
 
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
 
   public static void truncateMasterPlayerListByReligion(int game_times, int game_mode, int area_id, int religion_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       if (1 == game_mode)
       {
         pstmt = con.prepareStatement("DELETE FROM d_game_maf_religion_player_m WHERE game_times = ? AND area_id = ? AND religion_id = ?");
       }
       else
       {
         pstmt = con.prepareStatement("DELETE FROM d_game_maf_religion_player WHERE game_times = ? AND area_id = ? AND religion_id = ?");
       }
 
       pstmt.setInt(1, game_times);
       pstmt.setInt(2, area_id);
       pstmt.setInt(3, religion_id);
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
 
   public static void updateMasterPlayerQualify(int game_times, int game_mode, int area_id, int role_id, int status)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       if (1 == game_mode)
       {
         pstmt = con.prepareStatement("UPDATE `d_game_maf_religion_player_m` SET qualify = ? WHERE game_times = ? AND area_id = ? AND role_id = ?");
       }
       else
       {
         pstmt = con.prepareStatement("UPDATE `d_game_maf_religion_player` SET qualify = ? WHERE game_times = ? AND area_id = ? AND role_id = ?");
       }
 
       pstmt.setInt(1, status);
       pstmt.setInt(2, game_times);
       pstmt.setInt(3, area_id);
       pstmt.setInt(4, role_id);
 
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
 
   public static void updateMasterPlayerAwarded(int gameTimes, int game_mode, int areaid, int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       if (1 == game_mode)
       {
         pstmt = con.prepareStatement("UPDATE `d_game_maf_religion_player_m` SET awarded = 1 WHERE game_times = ? AND area_id = ? AND role_id = ?");
       }
       else
       {
         pstmt = con.prepareStatement("UPDATE `d_game_maf_religion_player` SET awarded = 1 WHERE game_times = ? AND area_id = ? AND role_id = ?");
       }
       pstmt.setInt(1, gameTimes);
       pstmt.setInt(2, areaid);
       pstmt.setInt(3, roleid);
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
 
   public static ArrayList<MAF_Player> getMasterPlayerList(int gameTimes, int game_mode)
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
         pstmt = con.prepareStatement("SELECT * FROM d_game_maf_religion_player_m WHERE game_times = ? ORDER BY sum_win_cnt DESC");
       }
       else
       {
         pstmt = con.prepareStatement("SELECT * FROM d_game_maf_religion_player WHERE game_times = ? ORDER BY sum_win_cnt DESC");
       }
       pstmt.setInt(1, gameTimes);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         MAF_Player player = new MAF_Player();
 
         player.setSubAreaId(rs.getInt("area_id"));
         player.setReligionId(rs.getInt("religion_id"));
         player.setId(rs.getInt("role_id"));
 
         player.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         player.setLvl(rs.getInt("lvl"));
 
         player.setToday_point(rs.getInt("today_point"));
         player.setToday_win_cnt(rs.getInt("today_win_cnt"));
         player.setToday_times(rs.getInt("today_times"));
 
         player.setSum_point(rs.getInt("sum_point"));
         player.setSum_win_cnt(rs.getInt("sum_win_cnt"));
         player.setSum_times(rs.getInt("sum_times"));
 
         player.setQualify_status(rs.getInt("qualify"));
         player.setLucky(rs.getInt("lucky"));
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
 
   public static ArrayList<MAF_Religion_Bean> getWinnerList(int gameTimes, int game_mode)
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
         pstmt = con.prepareStatement("SELECT * FROM d_game_maf_religion_m WHERE game_times = ? AND `order` <> 0  ORDER BY religion_type, `order`;");
       }
       else
       {
         pstmt = con.prepareStatement("SELECT * FROM d_game_maf_religion WHERE game_times = ? AND `order` <> 0  ORDER BY religion_type, `order`;");
       }
 
       pstmt.setInt(1, gameTimes);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         MAF_Religion_Bean rel = new MAF_Religion_Bean();
 
         rel.setGameTimes(rs.getInt("game_times"));
         rel.setType(rs.getInt("religion_type"));
         rel.setSubAreaId(rs.getInt("area_id"));
         rel.setId(rs.getInt("religion_id"));
         rel.setMaster_id(rs.getInt("master_id"));
         rel.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         rel.setCredit(rs.getInt("credit"));
         rel.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         rel.setState(rs.getInt("state"));
         rel.setLevel(rs.getInt("level"));
 
         rel.setKang1(rs.getInt("kang1"));
         rel.setKang2(rs.getInt("kang2"));
 
         rel.setMoney(rs.getInt("money"));
         rel.setMem_count(rs.getInt("mem_count"));
 
         rel.setSet_kang1(rs.getInt("set_kang1"));
         rel.setSet_kang2(rs.getInt("set_kang2"));
 
         rel.setForum_id(rs.getInt("forum_id"));
         rel.setR_hyd(rs.getInt("hyd"));
         rel.setMin_lvl(rs.getInt("min_lvl"));
 
         rel.setPoint(rs.getInt("point"));
         rel.setOrder(rs.getInt("order"));
 
         list.add(rel);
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
 
   public static ArrayList<MAF_Religion_Bean> getChampionList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("SELECT * FROM `d_game_maf_religion` WHERE religion_type = 1 AND `order` = 1 ORDER BY game_times ASC");
 
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         MAF_Religion_Bean rel = new MAF_Religion_Bean();
 
         rel.setGameTimes(rs.getInt("game_times"));
         rel.setType(rs.getInt("religion_type"));
         rel.setSubAreaId(rs.getInt("area_id"));
         rel.setId(rs.getInt("religion_id"));
         rel.setUser_id(rs.getInt("master_id"));
 
         rel.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         rel.setCredit(rs.getInt("credit"));
         rel.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         rel.setState(rs.getInt("state"));
         rel.setLevel(rs.getInt("level"));
         rel.setKang1(rs.getInt("kang1"));
         rel.setKang2(rs.getInt("kang2"));
         rel.setMoney(rs.getInt("money"));
         rel.setMem_count(rs.getInt("mem_count"));
         rel.setSet_kang1(rs.getInt("set_kang1"));
         rel.setSet_kang2(rs.getInt("set_kang2"));
 
         rel.setForum_id(rs.getInt("forum_id"));
         rel.setR_hyd(rs.getInt("hyd"));
         rel.setMin_lvl(rs.getInt("min_lvl"));
 
         rel.setPoint(rs.getInt("point"));
         rel.setOrder(rs.getInt("order"));
 
         list.add(rel);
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
 
   public static void updateMasterReligionPairState(int game_times, int turn_id, int game_mode, int pair_type, int pair_id, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       if (1 == game_mode)
       {
         pstmt = con.prepareStatement("UPDATE `d_game_maf_religion_pair_m` SET drew_flag = ? WHERE game_times = ? AND turn_id = ? AND pair_type = ? AND pair_id = ?");
       }
       else
       {
         pstmt = con.prepareStatement("UPDATE `d_game_maf_religion_pair` SET drew_flag = ? WHERE game_times = ? AND turn_id = ? AND pair_type = ? AND pair_id = ?");
       }
       pstmt.setInt(1, state);
       pstmt.setInt(2, game_times);
       pstmt.setInt(3, turn_id);
       pstmt.setInt(4, pair_type);
       pstmt.setInt(5, pair_id);
 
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
 
   public static ArrayList<ReligionPair> getMasterReligionPairList(int gameTimes, int game_mode)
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
         pstmt = con.prepareStatement("SELECT * FROM `d_game_maf_religion_pair_m` WHERE game_times = ? ORDER BY turn_id, pair_type, pair_id");
       }
       else
       {
         pstmt = con.prepareStatement("SELECT * FROM `d_game_maf_religion_pair` WHERE game_times = ? ORDER BY turn_id, pair_type, pair_id");
       }
       pstmt.setInt(1, gameTimes);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         ReligionPair pair = new ReligionPair();
         pair.setPair_id(rs.getInt("pair_id"));
         pair.setPair_type(rs.getInt("pair_type"));
         pair.setGame_times(rs.getInt("game_times"));
         pair.setTurn_id(rs.getInt("turn_id"));
         pair.setSect1_area_id(rs.getInt("sect1_area_id"));
         pair.setSect1_id(rs.getInt("sect1_id"));
         pair.setSect2_area_id(rs.getInt("sect2_area_id"));
         pair.setSect2_id(rs.getInt("sect2_id"));
         pair.setWinner(rs.getInt("winner"));
         pair.setCreation_date(rs.getTimestamp("creation_date").getTime());
         pair.setDrew_flag(rs.getInt("drew_flag"));
         list.add(pair);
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.MAF_Religion_DAO
 * JD-Core Version:    0.6.2
 */