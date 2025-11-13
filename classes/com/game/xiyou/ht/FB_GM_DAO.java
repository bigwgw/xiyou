 package com.game.xiyou.ht;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FB_GM_Achievement;
 import com.game.xiyou.bean.FB_GM_BossInfoBean;
 import com.game.xiyou.bean.FB_GM_BuffBean;
 import com.game.xiyou.bean.FB_GM_BuffDetailBean;
 import com.game.xiyou.bean.FB_GM_BuffSkillBean;
 import com.game.xiyou.bean.FB_GM_FinishConBean;
 import com.game.xiyou.bean.FB_GM_FinishPrizeBean;
 import com.game.xiyou.bean.FB_GM_JoinConBean;
 import com.game.xiyou.bean.FB_GM_MainBean;
 import com.game.xiyou.bean.FB_GM_MissionBean;
 import com.game.xiyou.bean.FB_GM_SideMission_Prize;
 import com.game.xiyou.bean.FB_GM_SorceBean;
 import com.game.xiyou.bean.FB_GM_TypeBean;
 import com.game.xiyou.bean.FbDoorBean;
 import com.game.xiyou.bean.FbLostBloodBean;
 import com.game.xiyou.bean.FbMainBean;
 import com.game.xiyou.bean.FightAIBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.NpcAtt;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.SkillBean;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.db.FbDAO;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.sql.SQLException;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.List;
 
 public class FB_GM_DAO
 {
   private static Connection getConn()
   {
     return DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
   }
 
   private static void closeAllConn(Connection conn, PreparedStatement ps, ResultSet rs)
   {
     try
     {
       if (rs != null)
         rs.close();
     }
     catch (Exception localException)
     {
       try {
         if (ps != null)
           ps.close();
       }
       catch (Exception localException1)
       {
         try {
           if (conn == null) return;
           conn.close();
         }
         catch (Exception localException2)
         {
         }
       }
       finally
       {
         try
         {
           if (conn != null)
             conn.close();
         }
         catch (Exception localException3)
         {
         }
       }
       try
       {
         if (conn != null)
           conn.close();
       }
       catch (Exception localException4)
       {
       }
     }
     finally
     {
       try
       {
         if (ps != null)
           ps.close();
       }
       catch (Exception localException5)
       {
         try {
           if (conn != null)
             conn.close();
         }
         catch (Exception localException6)
         {
         }
       }
       finally
       {
         try
         {
           if (conn != null)
             conn.close();
         }
         catch (Exception localException7)
         {
         }
       }
     }
   }
 
   public static int insert_fb_main(String type, String status, String players_limit, String time_limit, String lvl, String title, String site_id)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int lastId = 0;
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("insert into  xiyou_fb_main(type,status,players_limit,time_limit,lvl,title,site_id) values (?,?,?,?,?,?,?)");
       ps.setString(1, type);
       ps.setString(2, status);
       ps.setString(3, players_limit);
       ps.setString(4, time_limit);
       ps.setString(5, lvl);
       ps.setString(6, title);
       ps.setString(7, site_id);
       ps.executeUpdate();
 
       ps = conn.prepareStatement("select LAST_INSERT_ID() as id");
       rs = ps.executeQuery();
       if (rs.next())
         lastId = rs.getInt("id");
     }
     catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return lastId;
   }
 
   public static void update_fb_main(String id, String type, String status, String players_limit, String time_limit, String lvl, String title, String site_id, String x, String y)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("update xiyou_fb_main set type=?,status=?,players_limit=?,time_limit=?,lvl=?,title=?,site_id=?,x=?,y=? where id=?");
       ps.setInt(1, Integer.parseInt(type));
       ps.setInt(2, Integer.parseInt(status));
       ps.setInt(3, Integer.parseInt(players_limit));
       ps.setInt(4, Integer.parseInt(time_limit));
       ps.setInt(5, Integer.parseInt(lvl));
       ps.setString(6, title);
       ps.setInt(7, Integer.parseInt(site_id));
       ps.setInt(8, Integer.parseInt(x));
       ps.setInt(9, Integer.parseInt(y));
       ps.setInt(10, Integer.parseInt(id));
       ps.executeUpdate();
     }
     catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
   }
 
   public static FB_GM_MainBean select_fb_mainById(String id)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
 
     FB_GM_MainBean mainBean = new FB_GM_MainBean();
     try {
       conn = getConn();
       ps = conn
         .prepareStatement("SELECT m.id as id,m.type as type,m.x,m.y,t.name as name,status,players_limit,time_limit,lvl,title,site_id FROM `xiyou_fb_main` as m,xiyou_fb_type as t where m.type = t.id and m.id = ?");
       ps.setInt(1, Integer.parseInt(id));
       rs = ps.executeQuery();
       while (rs.next()) {
         mainBean.setId(rs.getInt("id"));
         mainBean.setType(rs.getInt("type"));
         mainBean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         mainBean.setStatus(rs.getInt("status"));
         mainBean.setPlayers_limit(rs.getInt("players_limit"));
         mainBean.setTime_limit(rs.getInt("time_limit"));
         mainBean.setLvl(rs.getInt("lvl"));
         mainBean.setTitle(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("title")));
         mainBean.setSite_id(rs.getInt("site_id"));
         mainBean.setX(rs.getInt("x"));
         mainBean.setY(rs.getInt("y"));
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, null);
     }
     return mainBean;
   }
 
   public static void insert_fb_mission(String fb_id, String[] mission_id, int mission_type)
   {
     if (mission_id == null) {
       return;
     }
     Connection conn = null;
     PreparedStatement ps = null;
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("insert into xiyou_fb_mission(fb_id, mission_id, mission_type) values (?,?,?)");
 
       ps.setInt(1, Integer.parseInt(fb_id));
       ps.setInt(3, mission_type);
       for (String missionId : mission_id) {
         ps.setInt(2, Integer.parseInt(missionId));
         ps.execute();
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, null);
     }
   }
 
   public static void delete_fb_mission(String fb_id, int mission_type)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("delete from xiyou_fb_mission where fb_id = ? and mission_type=?");
 
       ps.setInt(1, Integer.parseInt(fb_id));
       ps.setInt(2, mission_type);
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, null);
     }
   }
 
   public static void update_fb_mission(String fb_id, String[] mission_id, int mission_type)
   {
     delete_fb_mission(fb_id, mission_type);
     insert_fb_mission(fb_id, mission_id, mission_type);
   }
 
   public static List<Integer> select_fb_mission(String fb_id, int mission_type)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     List sList = new ArrayList();
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("select fb_id, mission_id from xiyou_fb_mission where fb_id=? and mission_type=?");
 
       ps.setInt(1, Integer.parseInt(fb_id));
       ps.setInt(2, mission_type);
       rs = ps.executeQuery();
       while (rs.next()) {
         int temp = rs.getInt("mission_id");
         sList.add(Integer.valueOf(temp));
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return sList;
   }
 
   public static List<FB_GM_TypeBean> select_fb_mission()
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     List typeList = new ArrayList();
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("select a.mission_id ,b.name from xiyou_fb_mission as a,mission as b where a.mission_id = b.id");
       rs = ps.executeQuery();
       while (rs.next()) {
         FB_GM_TypeBean typeBean = new FB_GM_TypeBean();
         typeBean.setId(rs.getInt("a.mission_id"));
         typeBean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("b.name")));
         typeList.add(typeBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return typeList;
   }
 
   public static List<FB_GM_TypeBean> select_fb_type()
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     List typeList = new ArrayList();
     try
     {
       conn = getConn();
       ps = conn.prepareStatement("select id,name from xiyou_fb_type");
       rs = ps.executeQuery();
       while (rs.next()) {
         FB_GM_TypeBean typeBean = new FB_GM_TypeBean();
         typeBean.setId(rs.getInt("id"));
         typeBean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         typeList.add(typeBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return typeList;
   }
 
   public static List<FB_GM_MissionBean> select_mission()
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     List missionList = new ArrayList();
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("select id,name,descr,type,lvl from mission where type = 5");
       rs = ps.executeQuery();
       while (rs.next()) {
         FB_GM_MissionBean missionBean = new FB_GM_MissionBean();
         missionBean.setId(rs.getInt("id"));
         missionBean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         missionBean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("descr")));
         missionBean.setType(rs.getInt("type"));
         missionBean.setLvl(rs.getInt("lvl"));
         missionList.add(missionBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return missionList;
   }
 
   public static void delete_fb_main(int id)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     try {
       conn = getConn();
       ps = conn
         .prepareStatement("delete from xiyou_fb_main where id =?");
       ps.setInt(1, id);
       ps.executeUpdate();
       ps = conn.prepareStatement("delete from xiyou_fb_join_con where fb_id = ?");
       ps.setInt(1, id);
       ps.executeUpdate();
       ps = conn.prepareStatement("delete from xiyou_fb_finish_con where fb_id = ?");
       ps.setInt(1, id);
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, null);
     }
   }
 
   public static List<FB_GM_MainBean> select_fb_main()
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
 
     List mainList = new ArrayList();
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("SELECT m.id as id,m.type as type,status,players_limit,time_limit,lvl,title,site_id,n.name as name FROM `xiyou_fb_main` as m, xiyou_fb_type as n where m.type=n.id");
       rs = ps.executeQuery();
       while (rs.next()) {
         FB_GM_MainBean mainBean = new FB_GM_MainBean();
         mainBean.setId(rs.getInt("id"));
         mainBean.setType(rs.getInt("type"));
         mainBean.setStatus(rs.getInt("status"));
         mainBean.setPlayers_limit(rs.getInt("players_limit"));
         mainBean.setTime_limit(rs.getInt("time_limit"));
         mainBean.setLvl(rs.getInt("lvl"));
         mainBean.setTitle(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("title")));
         mainBean.setSite_id(rs.getInt("site_id"));
         mainBean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         mainList.add(mainBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, null);
     }
     return mainList;
   }
 
   public static List<NpcAtt> select_npc_att()
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
 
     List naList = new ArrayList();
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("select id,name from xiyou_npc_attribute where type_id=2 or type_id=1  order by id");
       rs = ps.executeQuery();
       while (rs.next()) {
         NpcAtt naBean = new NpcAtt();
         naBean.setId(rs.getInt("id"));
         naBean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         naList.add(naBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return naList;
   }
 
   public static List<NpcAtt> select_npc_att_typeAll() {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
 
     List naList = new ArrayList();
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("select id,name from xiyou_npc_attribute where type_id <> 3 order by id");
       rs = ps.executeQuery();
       while (rs.next()) {
         NpcAtt naBean = new NpcAtt();
         naBean.setId(rs.getInt("id"));
         naBean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         naList.add(naBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return naList;
   }
 
   public static List<Goods_Bean> select_goods()
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
 
     List goodsList = new ArrayList();
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("select id,name from xiyou_goods order by id");
       rs = ps.executeQuery();
       while (rs.next()) {
         Goods_Bean goodsBean = new Goods_Bean();
         goodsBean.setId(rs.getInt("id"));
         goodsBean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         goodsList.add(goodsBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return goodsList;
   }
 
   public static List<FB_GM_JoinConBean> select_fb_jion_con(String fb_id)
   {
     Connection conn = null;
     Connection conn2 = null;
     PreparedStatement ps = null;
     PreparedStatement ps2 = null;
     ResultSet rs = null;
     ResultSet rs2 = null;
 
     List fbjList = new ArrayList();
     try
     {
       conn = getConn();
       conn2 = getConn();
       ps = conn
         .prepareStatement("select * from xiyou_fb_join_con where fb_id=?");
       ps.setInt(1, Integer.parseInt(fb_id));
       rs = ps.executeQuery();
       while (rs.next()) {
         FB_GM_JoinConBean fbjBean = new FB_GM_JoinConBean();
         int con_id = rs.getInt("con_id");
         fbjBean.setCon_id(con_id);
         if (rs.getInt("con_type") == 3) {
           ps2 = conn2.prepareStatement("select id,name from xiyou_npc_attribute where id = ?");
           ps2.setInt(1, con_id);
           rs2 = ps2.executeQuery();
           if (rs2.next()) {
             fbjBean.setNpc_name(Tools.getString_ISO_8859_1_to_gbk(rs2.getString("name")));
             fbjBean.setNpc_id(rs2.getInt("id"));
           }
         }
         fbjBean.setId(rs.getInt("id"));
         fbjBean.setCon_type(rs.getInt("con_type"));
         fbjBean.setCon_num(rs.getInt("con_num"));
         fbjBean.setFb_id(rs.getInt("fb_id"));
         fbjList.add(fbjBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn2, ps2, rs2);
       closeAllConn(conn, ps, rs);
     }
     return fbjList;
   }
 
   public static void insert_fb_jion_con(String fb_id, String con_type, String con_id, String con_num, String recover)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("insert into xiyou_fb_join_con (fb_id,con_type,con_id,con_num,recover) values (?,?,?,?,?)");
       ps.setInt(1, Integer.parseInt(fb_id));
       ps.setInt(2, Integer.parseInt(con_type));
       ps.setInt(3, Integer.parseInt(con_id));
       ps.setInt(4, Integer.parseInt(con_num));
       ps.setInt(5, Integer.parseInt(recover));
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, null);
     }
   }
 
   public static void delete_fb_jion_con(String delId)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("delete from xiyou_fb_join_con where id = ?");
       ps.setInt(1, Integer.parseInt(delId));
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, null);
     }
   }
 
   public static List<FB_GM_FinishConBean> select_fb_finish_con(String fb_id)
   {
     Connection conn = null;
     Connection conn2 = null;
     PreparedStatement ps = null;
     PreparedStatement ps2 = null;
     ResultSet rs = null;
     ResultSet rs2 = null;
 
     List fcList = new ArrayList();
     try
     {
       conn = getConn();
       conn2 = getConn();
       ps = conn
         .prepareStatement("select * from xiyou_fb_finish_con where fb_id=?");
       ps.setInt(1, Integer.parseInt(fb_id));
       rs = ps.executeQuery();
       while (rs.next()) {
         FB_GM_FinishConBean fcBean = new FB_GM_FinishConBean();
         int fin_id = rs.getInt("id");
         fcBean.setFin_id(fin_id);
         if (rs.getInt("type") == 2) {
           ps2 = conn2.prepareStatement("select id,name from xiyou_goods where id = ?");
           ps2.setInt(1, fin_id);
           rs2 = ps2.executeQuery();
           if (rs2.next())
             fcBean.setGoods_Name(Tools.getString_ISO_8859_1_to_gbk(rs2.getString("name")));
         }
         else {
           ps2 = conn2.prepareStatement("select id,name from xiyou_npc_attribute where id = ?");
           ps2.setInt(1, fin_id);
           rs2 = ps2.executeQuery();
           if (rs2.next()) {
             fcBean.setNpc_Name(Tools.getString_ISO_8859_1_to_gbk(rs2.getString("name")));
           }
         }
 
         fcBean.setFin_type(rs.getInt("type"));
         fcBean.setFin_num(rs.getInt("num"));
         fcBean.setFb_id(rs.getInt("fb_id"));
         fcList.add(fcBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn2, ps2, rs2);
       closeAllConn(conn, ps, rs);
     }
     return fcList;
   }
 
   public static void insert_fb_finish_con(String fb_id, String fin_type, String fin_id, String fin_num)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("insert into xiyou_fb_finish_con (fb_id,type,id,num) values (?,?,?,?)");
       ps.setInt(1, Integer.parseInt(fb_id));
       ps.setInt(2, Integer.parseInt(fin_type));
       ps.setInt(3, Integer.parseInt(fin_id));
       ps.setInt(4, Integer.parseInt(fin_num));
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, null);
     }
   }
 
   public static void delete_fb_finish_con(String fb_id)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("delete from xiyou_fb_finish_con where fb_id = ?");
       ps.setInt(1, Integer.parseInt(fb_id));
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, null);
     }
   }
 
   public static List<FB_GM_SorceBean> select_fb_npc_sorce()
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     List sbList = new ArrayList();
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("select a.id as id,a.name as name,fb_id,mission_id,npcid,score,num from (select id,name from xiyou_npc_attribute where type_id=2 or type_id=1  order by id) as a left join xiyou_fb_score on a.id = npcid where a.id = npcid");
 
       rs = ps.executeQuery();
       while (rs.next())
       {
         FB_GM_SorceBean sorceBean = new FB_GM_SorceBean();
         sorceBean.setId(rs.getInt("id"));
         sorceBean.setFb_id(rs.getInt("fb_id"));
         sorceBean.setMission_id(rs.getInt("mission_id"));
         sorceBean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         sorceBean.setSorce(rs.getInt("score"));
         sorceBean.setNum(rs.getInt("num"));
         sbList.add(sorceBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return sbList;
   }
 
   public static void insert_fb_npc_sorce(String fbid, String missionid, String id, String sorce, String num)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int fb_id = Integer.parseInt(fbid);
     int mission_id = Integer.parseInt(missionid);
     int npcid = Integer.parseInt(id);
     if (sorce.equals("")) sorce = "0";
     int tSorce = Integer.parseInt(sorce);
     int tNum = Integer.parseInt(num);
     try
     {
       ps = conn.prepareStatement("insert into xiyou_fb_score (fb_id,mission_id,npcid,score,num) values (?,?,?,?,?)");
       ps.setInt(1, fb_id);
       ps.setInt(2, mission_id);
       ps.setInt(3, npcid);
       ps.setInt(4, tSorce);
       ps.setInt(5, tNum);
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
   }
 
   public static List<FB_GM_FinishPrizeBean> select_fb_finish_prize(String fb_id)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     Connection conn2 = null;
     PreparedStatement ps2 = null;
     ResultSet rs2 = null;
 
     List fpList = new ArrayList();
     try
     {
       conn = getConn();
       conn2 = getConn();
       ps = conn
         .prepareStatement("select * from xiyou_fb_finish_prize where fb_id=?");
       ps.setInt(1, Integer.parseInt(fb_id));
       rs = ps.executeQuery();
       while (rs.next()) {
         FB_GM_FinishPrizeBean fpBean = new FB_GM_FinishPrizeBean();
         fpBean.setId(rs.getInt("id"));
         fpBean.setFb_id(rs.getInt("fb_id"));
         int prize_id = rs.getInt("prize_id");
         if (rs.getInt("prize_type") == 3) {
           ps2 = conn2.prepareStatement("select id,name from xiyou_goods where id = ?");
           ps2.setInt(1, prize_id);
           rs2 = ps2.executeQuery();
           if (rs2.next()) {
             fpBean.setPrize_good_name(Tools.getString_ISO_8859_1_to_gbk(rs2.getString("name")));
           }
         }
         fpBean.setPrize_id(prize_id);
         fpBean.setPrize_lvl(rs.getInt("prize_lvl"));
         fpBean.setPrize_type(rs.getInt("prize_type"));
         fpBean.setPrize_num_max(rs.getInt("prize_num_max"));
         fpBean.setPrize_num_min(rs.getInt("prize_num_min"));
         fpBean.setPrize_goods_num(rs.getString("prize_goods_num"));
         fpList.add(fpBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return fpList;
   }
 
   public static void insert_fb_finish_prize(String fb_id, String prize_lvl, String prize_type, String prize_id, String prize_num_min, String prize_num_max, String prize_goods_num)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("insert into xiyou_fb_finish_prize (fb_id,prize_lvl,prize_type,prize_id,prize_num_min,prize_num_max,prize_goods_num) values (?,?,?,?,?,?,?)");
       ps.setInt(1, Integer.parseInt(fb_id));
       ps.setInt(2, Integer.parseInt(prize_lvl));
       ps.setInt(3, Integer.parseInt(prize_type));
       ps.setInt(4, Integer.parseInt(prize_id));
       ps.setInt(5, Integer.parseInt(prize_num_min));
       ps.setInt(6, Integer.parseInt(prize_num_max));
       ps.setString(7, prize_goods_num);
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, null);
     }
   }
 
   public static void delete_fb_finish_prize(String id)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("delete from xiyou_fb_finish_prize where id = ?");
       ps.setInt(1, Integer.parseInt(id));
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, null);
     }
   }
 
   public static List<FB_GM_BuffBean> select_fb_buff_site(String id)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     List buffList = new ArrayList();
 
     int tId = Integer.parseInt(id);
     int areaid = -1;
     try
     {
       conn = getConn();
       if (tId != -1) {
         ps = conn
           .prepareStatement("select b.id as id, fbid,b.area_id as area_id,name as area_name,roletype,random_num from xiyou_fb_buff_site as b,xiyou_site as s where b.area_id = s.id and b.id = ?");
         ps.setInt(1, tId);
       } else {
         ps = conn.prepareStatement("select b.id as id, fbid,b.area_id as area_id,name as area_name,roletype,random_num from xiyou_fb_buff_site as b,xiyou_site as s where b.area_id = s.id");
       }
       rs = ps.executeQuery();
       while (rs.next())
       {
         FB_GM_BuffBean buffBean;
         if (areaid != rs.getInt("area_id")) {
           FB_GM_BuffBean buffBean = new FB_GM_BuffBean();
           areaid = rs.getInt("area_id");
           buffBean.setId(rs.getInt("id"));
           buffBean.setArea_id(rs.getInt("area_id"));
           buffBean.setArea_name(rs.getString("area_name"));
           buffBean.setFbid(rs.getInt("fbid"));
           buffBean.setRandom_num(rs.getInt("random_num"));
           buffBean.setRoletype(rs.getInt("roletype"));
         } else {
           buffBean = (FB_GM_BuffBean)buffList.get(buffList.size() - 1);
           buffList.remove(buffList.size() - 1);
           buffBean.setId(buffBean.getId() + "," + rs.getInt("id"));
           buffBean.setRandom_num(buffBean.getRandom_num() + "," + rs.getInt("random_num"));
           buffBean.setRoletype(buffBean.getRoletype() + "," + rs.getInt("roletype"));
         }
         buffList.add(buffBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return buffList;
   }
 
   public static List<SiteBean> select_site()
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     List siteList = new ArrayList();
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("select id,name from xiyou_site");
       rs = ps.executeQuery();
       while (rs.next()) {
         SiteBean siteBean = new SiteBean();
         siteBean.setId(rs.getInt("id"));
         siteBean.setName(rs.getString("name"));
         siteList.add(siteBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return siteList;
   }
 
   public static List<SkillBean> select_skill()
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     List skillList = new ArrayList();
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("select id,name from xiyou_skill");
       rs = ps.executeQuery();
       while (rs.next()) {
         SkillBean skillBean = new SkillBean();
         skillBean.setSkillid(rs.getInt("id"));
         skillBean.setName(rs.getString("name"));
         skillList.add(skillBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return skillList;
   }
 
   public static void insert_fb_buff(String area_id, String roletype, String random_num)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("insert into xiyou_fb_buff_site (area_id,roletype,random_num) values (?,?,?)");
       ps.setInt(1, Integer.parseInt(area_id));
       ps.setInt(2, Integer.parseInt(roletype));
       ps.setInt(3, Integer.parseInt(random_num));
       ps.executeUpdate();
     }
     catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
   }
 
   public static void update_fb_buff(String id, String area_id, String roletype, String random_num)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("update xiyou_fb_buff_site set area_id=?,roletype=?,random_num=? where id=?");
       ps.setInt(1, Integer.parseInt(area_id));
       ps.setInt(2, Integer.parseInt(roletype));
       ps.setInt(3, Integer.parseInt(random_num));
       ps.setInt(4, Integer.parseInt(id));
       ps.executeUpdate();
     }
     catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
   }
 
   public static void delete_fb_buff(String id)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("delete from xiyou_fb_buff_site where id=?");
       ps.setInt(1, Integer.parseInt(id));
       ps.executeUpdate();
     }
     catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
   }
 
   public static List<FB_GM_BuffDetailBean> select_fb_buff_site_detail(int siteid)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     List bdList = new ArrayList();
     try
     {
       conn = getConn();
       ps = conn.prepareStatement("select b.* from xiyou_fb_buff_site a, xiyou_fb_buff_site_detail b where a.id=b.id and a.area_id=?");
       ps.setInt(1, siteid);
       rs = ps.executeQuery();
       while (rs.next()) {
         FB_GM_BuffDetailBean bdBean = new FB_GM_BuffDetailBean();
         bdBean.setId(rs.getInt("id"));
         bdBean.setBuffType(rs.getInt("bufftype"));
         bdBean.setEffect(rs.getInt("effect"));
         bdList.add(bdBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return bdList;
   }
 
   public static void delete_fb_buff_site_detail(String id, String buffType, String effect)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try
     {
       conn = getConn();
       ps = conn.prepareStatement("delete from xiyou_fb_buff_site_detail where id=? and bufftype=? and effect = ?");
       ps.setInt(1, Integer.parseInt(id));
       ps.setInt(2, Integer.parseInt(buffType));
       ps.setInt(3, Integer.parseInt(effect));
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
   }
 
   public static void insert_fb_buff_site_detail(String id, String buffType, String effect)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try
     {
       conn = getConn();
       ps = conn.prepareStatement("insert into xiyou_fb_buff_site_detail (id,bufftype,effect) values (?,?,?)");
       ps.setInt(1, Integer.parseInt(id));
       ps.setInt(2, Integer.parseInt(buffType));
       ps.setInt(3, Integer.parseInt(effect));
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
   }
 
   public static List<FB_GM_BuffSkillBean> select_fb_buff_skill()
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     List bsList = new ArrayList();
 
     int areaid = -1;
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("select b.area_id as area_id,s.name as area_name,skillid,k.name as skill_name,effect from xiyou_fb_buff_skill as b,xiyou_site as s,xiyou_skill as k where b.area_id = s.id and b.skillid = k.id order by area_id");
 
       rs = ps.executeQuery();
       while (rs.next())
       {
         FB_GM_BuffSkillBean bsBean;
         if (areaid != rs.getInt("area_id")) {
           FB_GM_BuffSkillBean bsBean = new FB_GM_BuffSkillBean();
           areaid = rs.getInt("area_id");
           bsBean.setArea_id(areaid);
           bsBean.setArea_name(rs.getString("area_name"));
           bsBean.setSkillid(rs.getInt("skillid"));
           bsBean.setSkill_name(rs.getString("skill_name"));
           bsBean.setEffect(rs.getInt("effect"));
         } else {
           bsBean = (FB_GM_BuffSkillBean)bsList.get(bsList.size() - 1);
           bsList.remove(bsList.size() - 1);
           bsBean.setSkillid(bsBean.getSkillid() + "," + rs.getInt("skillid"));
           bsBean.setSkill_name(bsBean.getSkill_name() + "," + rs.getString("skill_name"));
           bsBean.setEffect(bsBean.getEffect() + "," + rs.getInt("effect"));
         }
         bsList.add(bsBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return bsList;
   }
 
   public static void insert_fb_buff_skill(String area_Id, String skillid, String effect)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     try
     {
       conn = getConn();
       ps = conn.prepareStatement("insert into xiyou_fb_buff_skill (area_id,skillid,effect) values (?,?,?)");
       ps.setInt(1, Integer.parseInt(area_Id));
       ps.setInt(2, Integer.parseInt(skillid));
       ps.setInt(3, Integer.parseInt(effect));
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, null);
     }
   }
 
   public static void delete_fb_buff_skill(String area_Id, String skillid)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     try
     {
       conn = getConn();
       ps = conn.prepareStatement("delete from xiyou_fb_buff_skill where area_Id=? and skillid=?");
       ps.setInt(1, Integer.parseInt(area_Id));
       ps.setInt(2, Integer.parseInt(skillid));
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, null);
     }
   }
 
   public static void update_fb_npc_sorce(String fbid, String missionid, String id, String sorce, String num)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     Connection conn2 = null;
     PreparedStatement ps2 = null;
     ResultSet rs = null;
     int fb_id = Integer.parseInt(fbid);
     int mission_id = Integer.parseInt(missionid);
     int npcid = Integer.parseInt(id);
     if (sorce.equals("")) sorce = "0";
     int tSorce = Integer.parseInt(sorce);
     int tNum = Integer.parseInt(num);
     try
     {
       conn = getConn();
       conn2 = getConn();
       ps = conn
         .prepareStatement("select npcid from xiyou_fb_score where fb_id = ? and mission_id = ? and npcid = ? ");
       ps.setInt(1, fb_id);
       ps.setInt(2, mission_id);
       ps.setInt(3, npcid);
       rs = ps.executeQuery();
 
       if (rs.next())
       {
         ps2 = conn2.prepareStatement("update xiyou_fb_score set score = ?,num = ? where fb_id = ? and mission_id = ? and npcid = ?");
         ps2.setInt(1, tSorce);
         ps2.setInt(2, tNum);
         ps2.setInt(3, fb_id);
         ps2.setInt(4, mission_id);
         ps2.setInt(5, npcid);
         ps2.executeUpdate();
       } else {
         ps2 = conn2.prepareStatement("insert into xiyou_fb_score (fb_id , mission_id , npcid,score,num) values (?,?,?,?,?)");
         ps2.setInt(1, fb_id);
         ps2.setInt(2, mission_id);
         ps2.setInt(3, npcid);
         ps2.setInt(4, tSorce);
         ps2.setInt(5, tNum);
         ps2.executeUpdate();
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn2, ps2, null);
       closeAllConn(conn, ps, rs);
     }
   }
 
   public static List<FB_GM_BossInfoBean> select_fb_boss_info_list()
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     List bsList = new ArrayList();
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("select c.name, a.*, b.ai_name  from xiyou_fb_boss_info a,xiyou_fight_ai b, xiyou_npc_attribute c where a.aiId=b.id and c.id=a.bossid");
       rs = ps.executeQuery();
       while (rs.next()) {
         FB_GM_BossInfoBean bsBean = new FB_GM_BossInfoBean();
         bsBean.setAiId(rs.getInt("a.aiId"));
         bsBean.setAiname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("b.ai_name")));
         bsBean.setBossid(rs.getInt("a.bossid"));
         bsBean.setDifficulty(rs.getInt("a.difficulty"));
         bsBean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("c.name")));
         bsList.add(bsBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return bsList;
   }
 
   public static List<FightAIBean> select_fight_ai() {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     List aiList = new ArrayList();
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("select b.* from xiyou_npc_attribute a, xiyou_fight_ai b where a.roletype=b.npc_type");
       rs = ps.executeQuery();
       while (rs.next()) {
         FightAIBean aiBean = new FightAIBean();
         aiBean.setId(rs.getInt("id"));
         aiBean.setAi_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("ai_name")));
         aiList.add(aiBean);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return aiList;
   }
 
   public static String select_fb_name(int id)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     String str = "";
     try {
       conn = getConn();
       ps = conn
         .prepareStatement("select title from xiyou_fb_main  where id = ?");
       ps.setInt(1, id);
       rs = ps.executeQuery();
       if (rs.next())
         str = Tools.getString_ISO_8859_1_to_gbk(rs.getString("title"));
     }
     catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return str;
   }
 
   public static String select_mission_name(int id)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     String str = "";
     try {
       conn = getConn();
       ps = conn
         .prepareStatement("select name from mission where id = ?");
       ps.setInt(1, id);
       rs = ps.executeQuery();
       if (rs.next())
         str = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
     }
     catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return str;
   }
 
   public static int insertAchievement(int fbid, int type, String prize, String detailid, int prizetype, int gid, String region)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_fb_achievement(fbid, type, prize, detailid, prizetype, gid, region) values (?, ?, ?, ?, ?, ?, ?)");
       ps.setInt(1, fbid);
       ps.setInt(2, type);
       ps.setString(3, prize);
       ps.setString(4, detailid);
       ps.setInt(5, prizetype);
       ps.setInt(6, gid);
       ps.setString(7, region);
       re = ps.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return re;
   }
 
   public static int deleteAchievement(int id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("delete from xiyou_fb_achievement where id=?");
       ps.setInt(1, id);
       re = ps.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return re;
   }
 
   public static ArrayList<FB_GM_Achievement> selectAchievementByFbId(int fbid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_fb_achievement where fbid=?");
       ps.setInt(1, fbid);
       rs = ps.executeQuery();
       while (rs.next()) {
         FB_GM_Achievement fb = new FB_GM_Achievement();
         fb.setId(rs.getInt("id"));
         fb.setFbid(rs.getInt("fbid"));
         fb.setPrize(rs.getString("prize"));
         fb.setType(rs.getInt("type"));
         fb.setDetailid(rs.getString("detailid"));
         fb.setPrizetype(rs.getInt("prizetype"));
         fb.setGid(rs.getInt("gid"));
         fb.setRegion(rs.getString("region"));
 
         list.add(fb);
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
         ps.close();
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
         ps.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static int insertDoor(int fbid, int siteid, String name, int durable, int prize, int npcid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_fb_door(fbid, siteid, name, durable, prize, npcid) values (?, ?, ?, ?, ?, ?)");
       ps.setInt(1, fbid);
       ps.setInt(2, siteid);
       ps.setString(3, name);
       ps.setInt(4, durable);
       ps.setInt(5, prize);
       ps.setInt(6, npcid);
       ps.executeUpdate();
 
       ps = con.prepareStatement("select LAST_INSERT_ID();");
       rs = ps.executeQuery();
       while (rs.next())
         re = rs.getInt(1);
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
         ps.close();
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
         ps.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return re;
   }
 
   public static int insertDoorRelation(String doorids, int tosite, int portal)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_fb_door_tosite(doorids, tosite, portal) values (?, ?, ?)");
       ps.setString(1, Tools.getString_gbk_to_iso(doorids));
       ps.setInt(2, tosite);
       ps.setInt(3, portal);
 
       re = ps.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return re;
   }
 
   public static ArrayList<FbDoorBean> selectDoor()
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select a.*, b.title, c.doorids, c.tosite from xiyou_fb_door as a, xiyou_fb_main as b, xiyou_fb_door_tosite as c where a.fbid=b.id and a.id=c.portal");
       rs = ps.executeQuery();
       while (rs.next()) {
         FbDoorBean door = new FbDoorBean();
         door.setId(rs.getInt("id"));
         door.setFbid(rs.getInt("fbid"));
         door.setSiteid(rs.getInt("siteid"));
         door.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         door.setDurable(rs.getInt("durable"));
         door.setPrize(rs.getInt("prize"));
         door.setNpcid(rs.getInt("npcid"));
         door.setFbname(Tools.getString_ISO_8859_1_to_gbk(rs.getString("title")));
         door.setDoorids(Tools.getString_ISO_8859_1_to_gbk(rs.getString("doorids")));
         door.setTositeid(rs.getInt("tosite"));
         list.add(door);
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
         ps.close();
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
         ps.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static int deleteDoor(int doorid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("delete from xiyou_fb_door_tosite where portal=?");
       ps.setInt(1, doorid);
       re = ps.executeUpdate();
 
       ps = con.prepareStatement("delete from xiyou_fb_door where id=?");
       ps.setInt(1, doorid);
       re = ps.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return re;
   }
 
   public static int updateDoor(int doorid, String doorids)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       ps = con.prepareStatement("update xiyou_fb_door_tosite set doorids=? where portal=?");
       ps.setString(1, doorids);
       ps.setInt(2, doorid);
       re = ps.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
         ps.close();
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
         ps.close();
       } catch (Exception localException3) {
       }
       try {
         con.close();
       } catch (Exception localException4) {
       }
     }
     return re;
   }
 
   public static HashMap<Integer, String> select_fb_sidemission(int fb_id)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     HashMap map = new HashMap();
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("select b.* from xiyou_fb_mission a, mission b where a.fb_id=? and a.mission_type=1 and a.mission_id=b.id");
 
       ps.setInt(1, fb_id);
       rs = ps.executeQuery();
       while (rs.next())
         map.put(Integer.valueOf(rs.getInt("id")), Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
     }
     catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return map;
   }
 
   public static ArrayList<FB_GM_SideMission_Prize> select_fb_sidemission_prize(int fb_id)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     FB_GM_SideMission_Prize fb = null;
     try {
       conn = getConn();
       ps = conn
         .prepareStatement("select a.*,b.name from xiyou_fb_mission_prize a,mission b where a.fbid=? and a.missionid=b.id");
 
       ps.setInt(1, fb_id);
       rs = ps.executeQuery();
       while (rs.next()) {
         fb = new FB_GM_SideMission_Prize();
         fb.setFbid(fb_id);
         fb.setMissionid(rs.getInt("missionid"));
         fb.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         fb.setBossid(rs.getInt("bossid"));
         fb.setType(rs.getInt("type"));
         fb.setPrize(rs.getInt("prize"));
         fb.setLimitime(rs.getInt("limitime"));
         fb.setObj(rs.getInt("obj"));
 
         list.add(fb);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return list;
   }
 
   public static int insert_fb_sidemission_prize(int fb_id, int missionid, int prize, int type, int limitime, int bossid, int obj)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_fb_mission_prize (missionid,fbid,prize,type,limitime,bossid,obj) values(?,?,?,?,?,?,?)");
 
       ps.setInt(1, missionid);
       ps.setInt(2, fb_id);
       ps.setInt(3, prize);
       ps.setInt(4, type);
       ps.setInt(5, limitime);
       ps.setInt(6, bossid);
       ps.setInt(7, obj);
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
       try
       {
         ps.close();
       } catch (Exception localException) {
       }
       try {
         con.close();
       }
       catch (Exception localException1)
       {
       }
     }
     finally
     {
       try
       {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       } catch (Exception localException3) {
       }
     }
     return 1;
   }
 
   public static int delete_fb_sidemission_prize(int fb_id, int missionid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("delete from xiyou_fb_mission_prize where fbid=? and missionid=?");
 
       ps.setInt(1, fb_id);
       ps.setInt(2, missionid);
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
       try
       {
         ps.close();
       } catch (Exception localException) {
       }
       try {
         con.close();
       }
       catch (Exception localException1)
       {
       }
     }
     finally
     {
       try
       {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       } catch (Exception localException3) {
       }
     }
     return 1;
   }
 
   public static int insert_npc_point_up(FightAIBean fa)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_fb_npc_point_up(fbid,missionid,npcid,ap,df,sp,dsl,fjl,fsbjl,fzl,kd,kfjn,kfs,krl,kwb,kwk,kwldj,kxhp,kyh,kll,ljl,mzl,wlbjl,zml,hp) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
 
       ps.setInt(1, fa.getFbid());
       ps.setInt(2, fa.getMissionid());
       ps.setInt(3, fa.getNpcid());
       ps.setInt(4, fa.getAp_p());
       ps.setInt(5, fa.getDf_p());
       ps.setInt(6, fa.getSp_p());
       ps.setFloat(7, fa.getDsl());
       ps.setFloat(8, fa.getFjl());
       ps.setFloat(9, fa.getFsbjl());
       ps.setFloat(10, fa.getFzl());
       ps.setFloat(11, fa.getKd());
       ps.setFloat(12, fa.getKfjn());
       ps.setFloat(13, fa.getKfs());
       ps.setFloat(14, fa.getKrl());
       ps.setFloat(15, fa.getKwb());
       ps.setFloat(16, fa.getKwk());
       ps.setFloat(17, fa.getKwldj());
       ps.setFloat(18, fa.getKxhp());
       ps.setFloat(19, fa.getKyh());
       ps.setFloat(20, fa.getKll());
       ps.setFloat(21, fa.getLjl());
       ps.setFloat(22, fa.getMzl());
       ps.setFloat(23, fa.getWlbjl());
       ps.setFloat(24, fa.getZml());
       ps.setInt(25, fa.getHp_p());
 
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
       try
       {
         ps.close();
       } catch (Exception localException) {
       }
       try {
         con.close();
       }
       catch (Exception localException1)
       {
       }
     }
     finally
     {
       try
       {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       } catch (Exception localException3) {
       }
     }
     return 1;
   }
 
   public static int delete_npc_point_up(int id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("delete from xiyou_fb_npc_point_up where id=? ");
 
       ps.setInt(1, id);
 
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
       try
       {
         ps.close();
       } catch (Exception localException) {
       }
       try {
         con.close();
       }
       catch (Exception localException1)
       {
       }
     }
     finally
     {
       try
       {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       } catch (Exception localException3) {
       }
     }
     return 1;
   }
 
   public static ArrayList<FightAIBean> select_npc_point_up(int fb_id)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     FightAIBean fb = null;
     try {
       conn = getConn();
       ps = conn
         .prepareStatement("select * from xiyou_fb_npc_point_up where fbid = ?");
 
       ps.setInt(1, fb_id);
       rs = ps.executeQuery();
       while (rs.next()) {
         fb = new FightAIBean();
         fb.setId(rs.getInt("id"));
         fb.setFbid(fb_id);
         fb.setNpcid(rs.getInt("npcid"));
         fb.setMissionid(rs.getInt("missionid"));
         fb.setAp_p(rs.getInt("ap"));
         fb.setDf_p(rs.getInt("df"));
         fb.setSp_p(rs.getInt("sp"));
 
         list.add(fb);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return list;
   }
 
   public static ArrayList<FbLostBloodBean> select_fb_lost_blood(int fb_id)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     FbLostBloodBean fb = null;
     try {
       conn = getConn();
       ps = conn
         .prepareStatement("select * from xiyou_fb_lost_blood_site where fbid = ?");
 
       ps.setInt(1, fb_id);
       rs = ps.executeQuery();
       while (rs.next()) {
         fb = new FbLostBloodBean();
         fb.setId(rs.getInt("id"));
         fb.setFbid(fb_id);
         fb.setSiteid(rs.getInt("siteid"));
         fb.setMsg(Tools.getString_ISO_8859_1_to_gbk(rs.getString("msg")));
         fb.setMissionid(rs.getInt("missionid"));
         fb.setLost(rs.getInt("lost"));
         fb.setCompleteid(rs.getInt("completeid"));
         fb.setCompletemsg(Tools.getString_ISO_8859_1_to_gbk(rs.getString("completemsg")));
 
         list.add(fb);
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return list;
   }
 
   public static int insert_lost_blood(int fbid, int siteid, String msg, int missionid, int lost, int completeid, String completemsg)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_fb_lost_blood_site(fbid,siteid,msg,missionid,lost,completeid,completemsg) values(?,?,?,?,?,?,?)");
 
       ps.setInt(1, fbid);
       ps.setInt(2, siteid);
       ps.setString(3, msg);
       ps.setInt(4, missionid);
       ps.setInt(5, lost);
       ps.setInt(6, completeid);
       ps.setString(7, completemsg);
 
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
       try
       {
         ps.close();
       } catch (Exception localException) {
       }
       try {
         con.close();
       }
       catch (Exception localException1)
       {
       }
     }
     finally
     {
       try
       {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       } catch (Exception localException3) {
       }
     }
     return 1;
   }
 
   public static int delete_lost_blood(int id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("delete from xiyou_fb_lost_blood_site where id=? ");
 
       ps.setInt(1, id);
 
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
       try
       {
         ps.close();
       } catch (Exception localException) {
       }
       try {
         con.close();
       }
       catch (Exception localException1)
       {
       }
     }
     finally
     {
       try
       {
         ps.close();
       } catch (Exception localException2) {
       }
       try {
         con.close();
       } catch (Exception localException3) {
       }
     }
     return 1;
   }
 
   public static String getUserFbStatus(int roleid, int pageid)
   {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     String rtn = "";
     String str = "";
     String status = "";
     String orders = "";
     String awarded = "";
     String achievement = "";
     try {
       conn = getConn();
       ps = conn
         .prepareStatement("select a.*,b.role_id,b.role_name,b.score_sum,b.orders,b.status as state,b.awarded,b.achievement from xiyou_fb_case as a,xiyou_fb_case_player as b where a.id = b.case_id and a.fb_id = b.fb_id and b.role_id = ? order by a.start_date desc limit ?,10");
 
       ps.setInt(1, roleid);
       ps.setInt(2, pageid * 10);
       rs = ps.executeQuery();
       while (rs.next()) {
         switch (rs.getInt("state")) {
         case 0:
           if (rs.getInt("status") == 0)
             status = "准备中";
           else {
             status = "进行中";
           }
           break;
         case 1:
           status = "已结束";
           break;
         case 2:
           status = "已离开";
           break;
         default:
           status = "已结束";
         }
 
         if (rs.getInt("status") == 2)
           status = "已完成";
         else if (rs.getInt("status") == 3) {
           status = "已结束";
         }
         if (rs.getInt("orders") == 99)
           orders = "单人";
         else {
           orders = "组队";
         }
         if (rs.getInt("awarded") == 1)
           awarded = "已领";
         else {
           awarded = "未领";
         }
         if (rs.getInt("achievement") == 1)
           achievement = "已领";
         else {
           achievement = "未领";
         }
         if (rs.getString("success_time") == null) {
           awarded = "无";
           achievement = "无";
         }
         str = "<tr><td>" + rs.getInt("id") + "</td><td>" + Tools.getString_ISO_8859_1_to_gbk(rs.getString("room_name")) + "</td><td>" + FbDAO.selectFbMainByFbid(rs.getInt("fb_id")).getTitle() + "</td>" + 
           "<td>" + status + "</td><td>" + rs.getString("start_date") + "</td><td>" + rs.getString("end_date") + "</td><td>" + rs.getString("success_time") + "</td><td>" + rs.getInt("score_sum") + "</td>" + 
           "<td>" + orders + "</td><td>" + awarded + "</td><td>" + achievement + "</td></tr>";
         rtn = rtn + str;
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return rtn;
   }
   public static String getUserFbPrize(int role_id, int pageid) {
     Connection conn = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     String rtn = "";
     String str = "";
     String prize = "";
     String awarded = "";
     Goods_Bean goods = new Goods_Bean();
     StoneBean stone = new StoneBean();
     try {
       conn = getConn();
       ps = conn
         .prepareStatement("select * from xiyou_fb_prize_log where role_id = ? order by prize_date desc limit ?,10");
 
       ps.setInt(1, role_id);
       ps.setInt(2, pageid * 10);
       rs = ps.executeQuery();
       while (rs.next()) {
         switch (rs.getInt("prize_type")) {
         case 1:
           prize = rs.getInt("prize_num") + " 银两";
           break;
         case 2:
           prize = rs.getInt("prize_num") + " 金砖";
           break;
         case 3:
           prize = rs.getInt("prize_num") + " 经验";
           break;
         case 4:
           goods = Goods_Logic.getGoodsInfo(rs.getInt("prize_gid"));
           if (goods != null)
             prize = rs.getInt("prize_num") + "个" + goods.getName();
           else {
             prize = rs.getInt("prize_num") + "个物品(" + rs.getInt("prize_gid") + ")";
           }
           break;
         case 5:
           stone = ArmingLogic.getStoneBeanByID(rs.getInt("prize_gid"));
           if (stone != null)
             prize = rs.getInt("prize_num") + "个" + stone.getLevel() + "级" + stone.getName() + "(" + stone.getKang_Str() + ")";
           else {
             prize = rs.getInt("prize_num") + "个物品(" + rs.getInt("prize_gid") + ")";
           }
           break;
         case 6:
           goods = Goods_Logic.getGoodsInfo(rs.getInt("prize_gid"));
           if (goods != null)
             prize = rs.getInt("prize_num") + "个" + goods.getName();
           else {
             prize = rs.getInt("prize_num") + "个物品(" + rs.getInt("prize_gid") + ")";
           }
           break;
         default:
           prize = rs.getInt("prize_num") + "个物品(" + rs.getInt("prize_gid") + ")";
         }
 
         if (rs.getInt("isawarded") == 1)
           awarded = "副本奖励";
         else if (rs.getInt("isawarded") == 2) {
           awarded = "成就奖励";
         }
 
         str = "<tr><td>" + rs.getInt("id") + "</td><td>" + FbDAO.selectFbMainByFbid(rs.getInt("fb_id")).getTitle() + "</td>" + 
           "<td>" + awarded + "</td><td>" + prize + "</td><td>" + rs.getString("prize_date") + "</td></tr>";
         rtn = rtn + str;
       }
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, rs);
     }
     return rtn;
   }
 
   public static void clearFbPrizeLogs()
   {
     Connection conn = null;
     PreparedStatement ps = null;
     try
     {
       conn = getConn();
       ps = conn
         .prepareStatement("delete from xiyou_fb_prize_log where datediff(now(),prize_date)>30");
       ps.executeUpdate();
     } catch (SQLException e) {
       e.printStackTrace();
     } finally {
       closeAllConn(conn, ps, null);
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.ht.FB_GM_DAO
 * JD-Core Version:    0.6.2
 */