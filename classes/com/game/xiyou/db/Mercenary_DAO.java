 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.NPCMercenary;
 import com.game.xiyou.bean.PlayerMercenary;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class Mercenary_DAO
 {
   private static String SELECT_PLAYER_MERCENARY = "select *,UNIX_TIMESTAMP(expire_date)-UNIX_TIMESTAMP(now()) as second From xiyou_player_mercenary where role_id = ?";
   private static String SELECT_PLAYER_MERCENARY_BY_FIGHTING = "select *,UNIX_TIMESTAMP(expire_date)-UNIX_TIMESTAMP(now()) as second From xiyou_player_mercenary where role_id = ? and state = 2";
   private static String SELECT_PLAYER_MERCENARY_BY_NPCID = "select *,UNIX_TIMESTAMP(expire_date)-UNIX_TIMESTAMP(now()) as second From xiyou_player_mercenary where role_id = ? and npc_id = ?";
 
   private static String INSERT_PLAYER_MERCENARY = "insert into xiyou_player_mercenary(role_id,npc_id,state,creation_date,expire_date)values(?,?,1,now(),DATE_ADD(now(), INTERVAL 10 DAY))";
   private static String DELETE_PLAYER_MERCENARY = "delete from xiyou_player_mercenary where role_id = ? and npc_id = ?";
   private static String UPDATE_PLAYER_MERCENARY_STATE = "update xiyou_player_mercenary set state = ? where role_id = ? and npc_id = ?";
   private static String SELECT_EXPIRE_MERCENARY = "select * from xiyou_player_mercenary where UNIX_TIMESTAMP(expire_date)-UNIX_TIMESTAMP(now()) < 0";
   private static String DELETE_EXPIRE_MERCENARY = "delete from xiyou_player_mercenary where UNIX_TIMESTAMP(expire_date)-UNIX_TIMESTAMP(now()) < 0";
 
   private static String SELECT_NPC_MERCENARY_LIST = "SELECT a.*,b.* FROM `xiyou_npc_mercenary` as a,xiyou_npc_attribute as b where a.need_lvl = ? and a.npc_id = b.id order by b.id asc";
   private static String SELECT_NPC_MERCENARY_BYNPCID = "SELECT a.*,b.* FROM `xiyou_npc_mercenary` as a,xiyou_npc_attribute as b where a.npc_id = ? and a.npc_id = b.id";
 
   public static ArrayList<NPCMercenary> getNpcMercenaryByLvl(int need_lvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_NPC_MERCENARY_LIST);
       pstmt.setInt(1, need_lvl);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         NPCMercenary bean = new NPCMercenary();
         bean.setAttack_b(rs.getInt("attack_b"));
         bean.setAttack_e(rs.getInt("attack_e"));
         bean.setGoods_b(rs.getInt("goods_b"));
         bean.setGoods_e(rs.getInt("goods_e"));
         bean.setSkill_b(rs.getInt("skill_b"));
         bean.setSkill_e(rs.getInt("skill_e"));
 
         bean.setNpcid(rs.getInt("id"));
         bean.setType_id(rs.getInt("type_id"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setSort(rs.getInt("sort"));
 
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setPic(rs.getString("pic"));
         bean.setPic(rs.getString("h_img_id"));
         bean.setLvl(rs.getInt("lvl"));
 
         bean.setHeader(rs.getInt("pic"));
         bean.setAp(rs.getInt("ap"));
         bean.setHp(rs.getInt("hp"));
         bean.setSp(rs.getInt("sp"));
         bean.setMp(rs.getInt("mp"));
         bean.setCzl(rs.getFloat("czl"));
 
         bean.setResourceid(rs.getInt("h_img_id"));
 
         bean.setAp_ini_min(rs.getInt("ap_ini_min"));
         bean.setHp_ini_min(rs.getInt("hp_ini_min"));
         bean.setSp_ini_min(rs.getInt("sp_ini_min"));
         bean.setMp_ini_min(rs.getInt("mp_ini_min"));
         bean.setCzl_ini_min(rs.getFloat("czl_ini_min"));
 
         bean.setAp_ini_max(rs.getInt("ap_ini_max"));
         bean.setHp_ini_max(rs.getInt("hp_ini_max"));
         bean.setSp_ini_max(rs.getInt("sp_ini_max"));
         bean.setMp_ini_max(rs.getInt("mp_ini_max"));
         bean.setCzl_ini_max(rs.getFloat("czl_ini_max"));
 
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
 
         bean.setOpen_lvl(rs.getInt("open_lvl"));
 
         bean.setBase_npc_id(rs.getInt("base_npc_id"));
 
         bean.setRe_alive_time(rs.getInt("realivetime"));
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
 
   public static NPCMercenary getNpcMercenaryByNpcId(int npcid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     NPCMercenary bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_NPC_MERCENARY_BYNPCID);
       pstmt.setInt(1, npcid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new NPCMercenary();
         bean.setNeed_lvl(rs.getInt("need_lvl"));
         bean.setGold(rs.getInt("gold"));
         bean.setAttack_b(rs.getInt("attack_b"));
         bean.setAttack_e(rs.getInt("attack_e"));
         bean.setGoods_b(rs.getInt("goods_b"));
         bean.setGoods_e(rs.getInt("goods_e"));
         bean.setSkill_b(rs.getInt("skill_b"));
         bean.setSkill_e(rs.getInt("skill_e"));
 
         bean.setNpcid(rs.getInt("id"));
         bean.setType_id(rs.getInt("type_id"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setSort(rs.getInt("sort"));
 
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setPic(rs.getString("pic"));
         bean.setLvl(rs.getInt("lvl"));
 
         bean.setAp(rs.getInt("ap"));
         bean.setHp(rs.getInt("hp"));
         bean.setSp(rs.getInt("sp"));
         bean.setMp(rs.getInt("mp"));
         bean.setCzl(rs.getFloat("czl"));
 
         bean.setHeader(rs.getInt("pic"));
         bean.setResourceid(rs.getInt("h_img_id"));
 
         bean.setAp_ini_min(rs.getInt("ap_ini_min"));
         bean.setHp_ini_min(rs.getInt("hp_ini_min"));
         bean.setSp_ini_min(rs.getInt("sp_ini_min"));
         bean.setMp_ini_min(rs.getInt("mp_ini_min"));
         bean.setCzl_ini_min(rs.getFloat("czl_ini_min"));
 
         bean.setAp_ini_max(rs.getInt("ap_ini_max"));
         bean.setHp_ini_max(rs.getInt("hp_ini_max"));
         bean.setSp_ini_max(rs.getInt("sp_ini_max"));
         bean.setMp_ini_max(rs.getInt("mp_ini_max"));
         bean.setCzl_ini_max(rs.getFloat("czl_ini_max"));
 
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
 
         bean.setHeader(rs.getInt("pic"));
         bean.setResourceid(rs.getInt("h_img_id"));
         bean.setOpen_lvl(rs.getInt("open_lvl"));
 
         bean.setBase_npc_id(rs.getInt("base_npc_id"));
 
         bean.setRe_alive_time(rs.getInt("realivetime"));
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
 
   public static boolean updatePlayerMercenaryState(int roleid, int npcid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_PLAYER_MERCENARY_STATE);
 
       pstmt.setInt(1, state);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, npcid);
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
 
   public static boolean deletePlayerMercenary(int roleid, int npcid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_PLAYER_MERCENARY);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, npcid);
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
 
   public static boolean deleteExpireMercenary()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DELETE_EXPIRE_MERCENARY);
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
 
   public static boolean insertPlayerMercenary(int roleid, int npcid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_PLAYER_MERCENARY);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, npcid);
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
 
   public static PlayerMercenary getPlayerMercenaryFightingNpcInfo(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     PlayerMercenary bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_MERCENARY_BY_FIGHTING);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new PlayerMercenary();
         bean.setNpcid(rs.getInt("npc_id"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setSurplusSecond(rs.getInt("second"));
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
 
   public static PlayerMercenary getPlayerMercenaryByNpcId(int roleid, int npcid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     PlayerMercenary bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_MERCENARY_BY_NPCID);
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, npcid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new PlayerMercenary();
         bean.setNpcid(rs.getInt("npc_id"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setSurplusSecond(rs.getInt("second"));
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
 
   public static ArrayList<PlayerMercenary> getPlayerMercenaryNpcInfo(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_PLAYER_MERCENARY);
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         PlayerMercenary bean = new PlayerMercenary();
         bean.setNpcid(rs.getInt("npc_id"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setSurplusSecond(rs.getInt("second"));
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
 
   public static ArrayList<PlayerMercenary> getExpireMercenary()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_EXPIRE_MERCENARY);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         PlayerMercenary bean = new PlayerMercenary();
         bean.setRoleid(rs.getInt("role_id"));
         bean.setNpcid(rs.getInt("npc_id"));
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.Mercenary_DAO
 * JD-Core Version:    0.6.2
 */