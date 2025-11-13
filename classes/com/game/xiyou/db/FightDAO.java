 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.BoutLogs;
 import com.game.xiyou.bean.FightBoutLog;
 import com.game.xiyou.bean.FightBoutLogs;
 import com.game.xiyou.bean.FightBoutPlayerInfo;
 import com.game.xiyou.bean.FightPlayerPK;
 import com.game.xiyou.bean.FightVideoTapeBean;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.fight.ArenaSessionManager;
 import com.game.xiyou.fight.ChiBiFightManager;
 import com.game.xiyou.fight.FightAtt;
 import com.game.xiyou.fight.FightBase;
 import com.game.xiyou.fight.SectFightManager;
 import com.game.xiyou.logic.SkillLogic;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.Hashtable;
 
 public class FightDAO
 {
   public static boolean insertComment(int roleid, String name, int fightid, String content)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_movie_comment(role_id,name,fightid,content,creation_date) values(?,?,?,?,now())");
       pstmt.setInt(1, roleid);
       pstmt.setString(2, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(3, fightid);
       pstmt.setString(4, Tools.getString_gbk_to_iso(content));
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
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
     return true;
   }
 
   public static ArrayList<int[]> selectFightCount(int fightid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int[] aa = (int[])null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select id,index_id from xiyou_fight_rec_player_info where fightid=?");
       pstmt.setInt(1, fightid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         aa = new int[2];
         aa[0] = rs.getInt(1);
         aa[1] = rs.getInt(2);
         list.add(aa);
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
 
   public static ArrayList<int[]> selectChangeBoutCount(int fightid, int bout) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int[] aa = (int[])null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select id,index_id from xiyou_fight_rec_boutlog_info where fightid=? and bout=?");
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, bout);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         aa = new int[2];
 
         aa[0] = rs.getInt(1);
         aa[1] = rs.getInt(2);
         list.add(aa);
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
 
   public static FightBoutPlayerInfo selectLostFJ(int fightid, int bout, int index_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     FightBoutPlayerInfo fpk = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_fight_rec_boutlog_info where fightid=? and bout=1 and index_id=? ");
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, index_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         fpk = new FightBoutPlayerInfo();
         fpk.setFightid(rs.getInt("fightid"));
         fpk.setId(rs.getInt("id"));
         fpk.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         fpk.setMaxhp(rs.getInt("maxhp"));
         fpk.setMaxmp(rs.getInt("maxmp"));
         fpk.setHp(rs.getInt("hp"));
         fpk.setMp(rs.getInt("mp"));
         fpk.setSp(rs.getInt("sp"));
         fpk.setState(rs.getInt("state"));
         fpk.setSex(rs.getInt("sex"));
         fpk.setRole_type(rs.getInt("roletype"));
         fpk.setIndex_id(rs.getInt("index_id"));
         fpk.setObj_type(rs.getInt("obj_type"));
         fpk.setSkill_1(rs.getInt("skill_1"));
         fpk.setSkill_2(rs.getInt("skill_2"));
         fpk.setSkill_3(rs.getInt("skill_3"));
         fpk.setSkill_4(rs.getInt("skill_4"));
         fpk.setObj_type(rs.getInt("obj_type"));
         fpk.setBout(rs.getInt("bout"));
         fpk.setModeid(rs.getInt("modeid"));
         fpk.setArm_id(rs.getInt("arm_id"));
         fpk.setWood(rs.getInt("wood"));
         fpk.setHeader(rs.getInt("header"));
         fpk.setHasupdate(rs.getInt("hasupdate"));
         fpk.setLvl(rs.getInt("lvl"));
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
       } catch (Exception localException2) {
       }
       try {
         rs.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException4) {
       }
       try {
         con.close();
       } catch (Exception localException5) {
       }
       try {
         rs.close();
       }
       catch (Exception localException6) {
       }
     }
     return fpk;
   }
 
   public static int selectVideoState(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int state = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from  xiyou_movie_videotape where role_id=?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next())
         state = rs.getInt("state");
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
     return state;
   }
 
   public static ArrayList<FightVideoTapeBean> selectVideotape()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select a.count,b.leadplayer1,b.leadplayer1_name,b.leadplayer2,b.leadplayer2_name,a.fightid  from  xiyou_fit_video_rec as a,xiyou_fight_rec_pk as b where a.fightid=b.fightid order by a.count desc limit 0,100");
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         FightVideoTapeBean bean = new FightVideoTapeBean();
         bean.setFightid(rs.getInt("fightid"));
         bean.setLeadplayer1(rs.getInt("leadplayer1"));
         bean.setLeadplayer2(rs.getInt("leadplayer2"));
         bean.setLeadplayer1_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("leadplayer1_name")));
         bean.setLeadplayer2_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("leadplayer2_name")));
         bean.setCount(rs.getInt("count"));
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
 
   public static int selectUserFavNum(int roleid, int fav)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(*) as count from xiyou_user_movie where role_id=? and fav=? ");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, fav);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt("count");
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
 
   public static String selectCreation_time(int roleid, int n)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     String time = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select creation_date from xiyou_user_movie where role_id= ?  order by fav desc ,creation_date  desc  limit ?,1 ");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, n - 1);
       rs = pstmt.executeQuery();
       if (rs.next())
         time = rs.getString("creation_date");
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
     return time;
   }
 
   public static int DeleteUserCol(int roleid, String time) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from xiyou_user_movie  where fav =0 and role_id =? and creation_date <=? ");
       pstmt.setInt(1, roleid);
       pstmt.setString(2, time);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return 0;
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
 
     return 1;
   }
 
   public static ArrayList<FightVideoTapeBean> selectUserCollist(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select a.fav, a.creation_date,b.leadplayer1,b.leadplayer1_name,b.leadplayer2,b.leadplayer2_name,a.fightid  from  xiyou_user_movie as a,xiyou_fight_rec_pk as b where  a.role_id= ? and  a.fightid=b.fightid order by a.fav desc,a.creation_date desc ");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightVideoTapeBean bean = new FightVideoTapeBean();
         bean.setFightid(rs.getInt("fightid"));
         bean.setLeadplayer1(rs.getInt("leadplayer1"));
         bean.setLeadplayer2(rs.getInt("leadplayer2"));
         bean.setLeadplayer1_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("leadplayer1_name")));
         bean.setLeadplayer2_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("leadplayer2_name")));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setFav(rs.getInt("fav"));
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
 
   public static ArrayList<FightVideoTapeBean> selectUserActivityMovie(int roleid, int site_type, int fight_index_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_fight_rec_pk where (leadplayer1 = ? or leadplayer2 = ?) and site_type=? and fight_index_id=?  order by fight_date desc");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, site_type);
       pstmt.setInt(4, fight_index_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightVideoTapeBean bean = new FightVideoTapeBean();
         bean.setFightid(rs.getInt("fightid"));
         bean.setLeadplayer1(rs.getInt("leadplayer1"));
         bean.setLeadplayer2(rs.getInt("leadplayer2"));
         bean.setLeadplayer1_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("leadplayer1_name")));
         bean.setLeadplayer2_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("leadplayer2_name")));
         bean.setCreation_date(rs.getString("fight_date"));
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
 
   public static ArrayList<FightVideoTapeBean> selectUserActivityMovieByYearMonth(int roleid, int site_type, int year, int month)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_fight_rec_pk where (leadplayer1 = ? or leadplayer2 = ?) and site_type=? and  YEAR(fight_date) = ? AND MONTH(fight_date) = ? order by fight_date desc");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, site_type);
       pstmt.setInt(4, year);
       pstmt.setInt(5, month);
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightVideoTapeBean bean = new FightVideoTapeBean();
         bean.setFightid(rs.getInt("fightid"));
         bean.setLeadplayer1(rs.getInt("leadplayer1"));
         bean.setLeadplayer2(rs.getInt("leadplayer2"));
         bean.setLeadplayer1_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("leadplayer1_name")));
         bean.setLeadplayer2_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("leadplayer2_name")));
         bean.setCreation_date(rs.getString("fight_date"));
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
 
   public static boolean insertIsVideotape(int roleid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int sa = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_movie_videotape where role_id=?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         pstmt = con.prepareStatement("update xiyou_movie_videotape set state=? where role_id=?");
         pstmt.setInt(1, state);
         pstmt.setInt(2, roleid);
         pstmt.executeUpdate();
         sa = 1;
       }
       if (sa != 1) {
         pstmt = con.prepareStatement("insert into xiyou_movie_videotape values(?,?)");
         pstmt.setInt(1, roleid);
         pstmt.setInt(2, state);
         pstmt.executeUpdate();
       }
     } catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
       try {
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
     return true;
   }
 
   public static ArrayList<String[]> selectComment(int fightid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from  xiyou_movie_comment where fightid=? order by creation_date desc");
       pstmt.setInt(1, fightid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         String[] str = new String[3];
         str[0] = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
         str[1] = Tools.getString_ISO_8859_1_to_gbk(rs.getString("content"));
         str[2] = rs.getInt("role_id");
         list.add(str);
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
 
   public static FightVideoTapeBean SelectUserColByRoleidFightid(int fightid, int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     FightVideoTapeBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from  xiyou_user_movie where fightid=? and role_id=?");
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new FightVideoTapeBean();
         bean.setFav(rs.getInt("fav"));
         bean.setRoleid(roleid);
         bean.setFightid(fightid);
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
     return bean;
   }
 
   public static int selectUserMovieByRoleid(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(fightid) as n from  xiyou_user_movie where  role_id=? ");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         return rs.getInt("n");
     }
     catch (Exception e) {
       e.printStackTrace();
       return 30;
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
     return 30;
   }
 
   public static int insertUserMovie(int roleid, int fightid, int type, int from_roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_user_movie(role_id,fightid,type,from_roleid,creation_date) values(?,?,?,?,now())");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, fightid);
       pstmt.setInt(3, type);
       pstmt.setInt(4, from_roleid);
       pstmt.executeUpdate();
     } catch (Exception e) {
       e.printStackTrace();
       return 0;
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
     return 1;
   }
 
   public static int selectMaxBout(int fightid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int maxbout = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select max(bout) from  xiyou_fight_rec_boutlog where fightid=? ");
       pstmt.setInt(1, fightid);
       rs = pstmt.executeQuery();
       while (rs.next())
         maxbout = rs.getInt(1);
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
     return maxbout;
   }
 
   public static int insertIntoPlayerFightInfo(FightBase fight, int fightid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int id = 0;
     Hashtable players = fight.getPlayers();
     Hashtable corteges = fight.getCorteges();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       con.setAutoCommit(false);
       pstmt = con.prepareStatement("insert into xiyou_fight_rec_player_info(fightid,id,maxhp,maxmp,hp,mp,sp,name,state,sex,roletype,index_id,skill_1,skill_2,skill_3,skill_4,obj_type,sp_str,horse,wood,arm_id,modeid,header,hasupdate,lvl) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
       for (Enumeration e = players.elements(); e.hasMoreElements(); ) {
         FightAtt player = (FightAtt)e.nextElement();
         int state = 0;
         int Skill_1 = 0;
         int Skill_2 = 0;
         int Skill_3 = 0;
         int Skill_4 = 0;
 
         pstmt.setInt(1, fightid);
         pstmt.setInt(2, player.getRoleid());
         pstmt.setInt(3, player.getMaxHp());
         pstmt.setInt(4, player.getMaxMp());
         pstmt.setInt(5, player.getHp());
         pstmt.setInt(6, player.getMp());
         pstmt.setInt(7, player.getSp());
         pstmt.setString(8, Tools.getString_gbk_to_iso(player.getName()));
         if (player.isSmcgLock()) {
           state |= 1;
         }
         if (player.isLock()) {
           state |= 2;
         }
         if (player.isUseSkill7()) {
           state |= 4;
         }
         if (player.isLuan()) {
           state |= 8;
         }
         if (player.isWgjd()) {
           state |= 16;
         }
         if (player.isLbwb()) {
           state |= 32;
         }
         if (player.isAdccskill()) {
           state |= 64;
         }
         pstmt.setInt(9, state);
         pstmt.setInt(10, player.getSex());
         pstmt.setInt(11, player.getRoletype());
         pstmt.setInt(12, player.getIndexID());
 
         ArrayList skill_list = SkillLogic.getRoleSkill(player.getRoleid(), 0, 5);
         for (UserSkill uskill : skill_list)
         {
           if (Skill_1 == 0)
           {
             Skill_1 = uskill.getSkillid();
           }
           else if (Skill_2 == 0)
           {
             Skill_2 = uskill.getSkillid();
           }
           else if (Skill_3 == 0)
           {
             Skill_3 = uskill.getSkillid();
           }
           else if (Skill_4 == 0)
           {
             Skill_4 = uskill.getSkillid();
           }
         }
         pstmt.setInt(13, Skill_1);
         pstmt.setInt(14, Skill_2);
         pstmt.setInt(15, Skill_3);
         pstmt.setInt(16, Skill_4);
         pstmt.setInt(17, player.getObjectType());
 
         int s_i = fight.getQueuePos(1, player.getRoleid());
         switch (s_i)
         {
         case 1:
           pstmt.setString(18, "1");
 
           break;
         case 2:
           pstmt.setString(18, "2");
 
           break;
         case 3:
           pstmt.setString(18, "3");
 
           break;
         case 4:
           pstmt.setString(18, "4");
 
           break;
         case 5:
           pstmt.setString(18, "5");
 
           break;
         case 6:
           pstmt.setString(18, "6");
 
           break;
         case 7:
           pstmt.setString(18, "7");
 
           break;
         case 8:
           pstmt.setString(18, "8");
 
           break;
         case 9:
           pstmt.setString(18, "9");
 
           break;
         case 10:
           pstmt.setString(18, "10");
         }
 
         pstmt.setInt(19, player.getHorse());
         pstmt.setInt(20, player.getWood());
         pstmt.setInt(21, player.getArm_id());
         pstmt.setInt(22, player.getModeid());
         pstmt.setInt(23, player.getHeader());
         pstmt.setInt(24, player.getHasupdate());
         pstmt.setInt(25, player.getLvl());
         pstmt.addBatch();
       }
       for (Enumeration e = corteges.elements(); e.hasMoreElements(); ) {
         FightAtt cortege = (FightAtt)e.nextElement();
         int state = 0;
         int Skill_1 = 0;
         int Skill_2 = 0;
         int Skill_3 = 0;
         int Skill_4 = 0;
         pstmt.setInt(1, fightid);
         pstmt.setInt(2, cortege.getRoleid());
         pstmt.setInt(3, cortege.getMaxHp());
         pstmt.setInt(4, cortege.getMaxMp());
         pstmt.setInt(5, cortege.getHp());
         pstmt.setInt(6, cortege.getMp());
         pstmt.setInt(7, cortege.getSp());
         pstmt.setString(8, Tools.getString_gbk_to_iso(cortege.getName()));
         if (cortege.isSmcgLock()) {
           state |= 1;
         }
         if (cortege.isLock()) {
           state |= 2;
         }
         if (cortege.isUseSkill7()) {
           state |= 4;
         }
         if (cortege.isLuan()) {
           state |= 8;
         }
         if (cortege.isWgjd()) {
           state |= 16;
         }
         if (cortege.isLbwb()) {
           state |= 32;
         }
         if (cortege.isAdccskill()) {
           state |= 64;
         }
         pstmt.setInt(9, state);
         pstmt.setInt(10, cortege.getSex());
         pstmt.setInt(11, cortege.getRoletype());
         pstmt.setInt(12, cortege.getIndexID());
 
         ArrayList skill_list = SkillLogic.getRoleSkill(cortege.getRoleid(), 0, 5);
         for (UserSkill uskill : skill_list)
         {
           if (Skill_1 == 0)
           {
             Skill_1 = uskill.getSkillid();
           }
           else if (Skill_2 == 0)
           {
             Skill_2 = uskill.getSkillid();
           }
           else if (Skill_3 == 0)
           {
             Skill_3 = uskill.getSkillid();
           }
           else if (Skill_4 == 0)
           {
             Skill_4 = uskill.getSkillid();
           }
         }
         pstmt.setInt(13, Skill_1);
         pstmt.setInt(14, Skill_2);
         pstmt.setInt(15, Skill_3);
         pstmt.setInt(16, Skill_4);
         pstmt.setInt(17, cortege.getObjectType());
 
         int s_i = fight.getQueuePos(2, cortege.getRoleid());
         switch (s_i)
         {
         case 1:
           pstmt.setString(18, "1");
 
           break;
         case 2:
           pstmt.setString(18, "2");
 
           break;
         case 3:
           pstmt.setString(18, "3");
 
           break;
         case 4:
           pstmt.setString(18, "4");
 
           break;
         case 5:
           pstmt.setString(18, "5");
 
           break;
         case 6:
           pstmt.setString(18, "6");
 
           break;
         case 7:
           pstmt.setString(18, "7");
 
           break;
         case 8:
           pstmt.setString(18, "8");
 
           break;
         case 9:
           pstmt.setString(18, "9");
 
           break;
         case 10:
           pstmt.setString(18, "10");
         }
 
         pstmt.setInt(19, 0);
         pstmt.setInt(20, cortege.getWood());
         pstmt.setInt(21, cortege.getArm_id());
         pstmt.setInt(22, cortege.getResourceid());
         pstmt.setInt(23, cortege.getHeader());
         pstmt.setInt(24, cortege.getHasupdate());
         pstmt.setInt(25, cortege.getLvl());
         pstmt.addBatch();
       }
       pstmt.executeBatch();
       con.commit();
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
     return id;
   }
 
   public static int insertPlayerPk(FightBase fight)
   {
     int id = 0;
     int Num = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int site_type = 0;
     boolean need_ch_ID = false;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_fight_rec_pk(site_type,fight_mode,need_ch_ID,leadplayer1,leadplayer1_name,leadplayer1_cortege1,leadplayer1_cortege2,leadplayer1_cortege3,leadplayer2,leadplayer2_name,leadplayer2_cortege1,leadplayer2_cortege2,leadplayer2_cortege3,fight_date,fight_index_id) values(?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?)");
       Hashtable players = fight.getPlayers();
       Hashtable corteges = fight.getCorteges();
       int player1 = fight.getLeadPlayer1();
       int player2 = fight.getLeadPlayer2();
       ArrayList list1 = new ArrayList();
       ArrayList list2 = new ArrayList();
       for (Enumeration e = corteges.elements(); e.hasMoreElements(); ) {
         FightAtt cortege = (FightAtt)e.nextElement();
 
         if (cortege.getMasterId() == player1) {
           list1.add(Integer.valueOf(cortege.getRoleid()));
         }
         if (cortege.getMasterId() == player2) {
           list2.add(Integer.valueOf(cortege.getRoleid()));
         }
       }
       if (fight.isChiBi())
       {
         site_type = 9;
         Num = ChiBiFightManager.getChiBiFightid();
       }
       else if (fight.isArenaPk())
       {
         site_type = 20;
         Num = ArenaSessionManager.getArenaid();
       }
       else if (fight.isDuel())
       {
         site_type = 20;
       }
       else if (fight.isSectPk())
       {
         site_type = 8;
         Num = SectFightManager.getFightId();
       }
       else if (fight.isPlunder())
       {
         site_type = 12;
       }
       pstmt.setInt(1, site_type);
       pstmt.setInt(2, fight.getFightMode());
       if (fight.getPlayerSide(player1) != 0)
       {
         need_ch_ID = true;
         pstmt.setInt(3, 0);
       } else {
         pstmt.setInt(3, 1);
       }
       pstmt.setInt(4, player1);
       pstmt.setString(5, Tools.getString_gbk_to_iso(((FightAtt)players.get(Integer.valueOf(player1))).getName()));
       int size1 = list1.size();
       if (size1 == 3) {
         pstmt.setInt(6, ((Integer)list1.get(0)).intValue());
         pstmt.setInt(7, ((Integer)list1.get(1)).intValue());
         pstmt.setInt(8, ((Integer)list1.get(2)).intValue());
       } else if (size1 == 2) {
         pstmt.setInt(6, ((Integer)list1.get(0)).intValue());
         pstmt.setInt(7, ((Integer)list1.get(1)).intValue());
         pstmt.setInt(8, 0);
       } else if (size1 == 1) {
         pstmt.setInt(6, ((Integer)list1.get(0)).intValue());
         pstmt.setInt(7, 0);
         pstmt.setInt(8, 0);
       } else {
         pstmt.setInt(6, 0);
         pstmt.setInt(7, 0);
         pstmt.setInt(8, 0);
       }
       pstmt.setInt(9, player2);
       pstmt.setString(10, Tools.getString_gbk_to_iso(((FightAtt)players.get(Integer.valueOf(player2))).getName()));
       int size2 = list2.size();
       if (size2 == 3) {
         pstmt.setInt(11, ((Integer)list2.get(0)).intValue());
         pstmt.setInt(12, ((Integer)list2.get(1)).intValue());
         pstmt.setInt(13, ((Integer)list2.get(2)).intValue());
       } else if (size2 == 2) {
         pstmt.setInt(11, ((Integer)list2.get(0)).intValue());
         pstmt.setInt(12, ((Integer)list2.get(1)).intValue());
         pstmt.setInt(13, 0);
       } else if (size2 == 1) {
         pstmt.setInt(11, ((Integer)list2.get(0)).intValue());
         pstmt.setInt(12, 0);
         pstmt.setInt(13, 0);
       } else {
         pstmt.setInt(11, 0);
         pstmt.setInt(12, 0);
         pstmt.setInt(13, 0);
       }
       pstmt.setInt(14, Num);
 
       pstmt.executeUpdate();
       pstmt = con.prepareStatement("select LAST_INSERT_ID()");
       rs = pstmt.executeQuery();
       if (rs.next())
         id = rs.getInt(1);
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
       }
       catch (Exception localException6) {
       }
     }
     return id;
   }
 
   public static int insertBoutFightInfo(FightBase fight, FightBoutLogs logs, int fightid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Hashtable players = fight.getPlayers();
     Hashtable corteges = fight.getCorteges();
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       con.setAutoCommit(false);
       pstmt = con.prepareStatement("insert into xiyou_fight_rec_boutlog_info(fightid,id,maxhp,maxmp,hp,mp,sp,name,state,sex,roletype,index_id,skill_1,skill_2,skill_3,skill_4,obj_type,bout,sp_str,wood,arm_id,modeid,header,hasupdate,lvl) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
       for (Enumeration e = players.elements(); e.hasMoreElements(); ) {
         FightAtt player = (FightAtt)e.nextElement();
         int state = 0;
         int Skill_1 = 0;
         int Skill_2 = 0;
         int Skill_3 = 0;
         int Skill_4 = 0;
         pstmt.setInt(1, fight.getFightid());
         pstmt.setInt(2, player.getRoleid());
         pstmt.setInt(3, player.getMaxHp());
         pstmt.setInt(4, player.getMaxMp());
         pstmt.setInt(5, player.getHp());
         pstmt.setInt(6, player.getMp());
         pstmt.setInt(7, player.getSp());
         pstmt.setString(8, Tools.getString_gbk_to_iso(player.getName()));
         if (player.isSmcgLock()) {
           state |= 1;
         }
         if (player.isLock()) {
           state |= 2;
         }
         if (player.isUseSkill7()) {
           state |= 4;
         }
         if (player.isLuan()) {
           state |= 8;
         }
         if (player.isWgjd()) {
           state |= 16;
         }
         if (player.isLbwb()) {
           state |= 32;
         }
         if (player.isAdccskill()) {
           state |= 64;
         }
         pstmt.setInt(9, state);
         pstmt.setInt(10, player.getSex());
         pstmt.setInt(11, player.getRoletype());
         pstmt.setInt(12, player.getIndexID());
         ArrayList skill_list = SkillLogic.getRoleSkill(player.getRoleid(), 0, 5);
         for (UserSkill uskill : skill_list)
         {
           if (Skill_1 == 0)
           {
             Skill_1 = uskill.getSkillid();
           }
           else if (Skill_2 == 0)
           {
             Skill_2 = uskill.getSkillid();
           }
           else if (Skill_3 == 0)
           {
             Skill_3 = uskill.getSkillid();
           }
           else if (Skill_4 == 0)
           {
             Skill_4 = uskill.getSkillid();
           }
         }
         pstmt.setInt(13, Skill_1);
         pstmt.setInt(14, Skill_2);
         pstmt.setInt(15, Skill_3);
         pstmt.setInt(16, Skill_4);
         pstmt.setInt(17, player.getObjectType());
         pstmt.setInt(18, logs.getBout());
 
         int s_i = fight.getQueuePos(1, player.getRoleid());
         switch (s_i)
         {
         case 1:
           pstmt.setString(19, "1");
 
           break;
         case 2:
           pstmt.setString(19, "2");
 
           break;
         case 3:
           pstmt.setString(19, "3");
 
           break;
         case 4:
           pstmt.setString(19, "4");
 
           break;
         case 5:
           pstmt.setString(19, "5");
 
           break;
         case 6:
           pstmt.setString(19, "6");
 
           break;
         case 7:
           pstmt.setString(19, "7");
 
           break;
         case 8:
           pstmt.setString(19, "8");
 
           break;
         case 9:
           pstmt.setString(19, "9");
 
           break;
         case 10:
           pstmt.setString(19, "10");
         }
 
         pstmt.setInt(20, player.getWood());
         pstmt.setInt(21, player.getArm_id());
         pstmt.setInt(22, player.getModeid());
         pstmt.setInt(23, player.getHeader());
         pstmt.setInt(24, player.getHasupdate());
         pstmt.setInt(25, player.getLvl());
         pstmt.addBatch();
       }
       for (Enumeration e = corteges.elements(); e.hasMoreElements(); ) {
         FightAtt cortege = (FightAtt)e.nextElement();
         int state = 0;
         int Skill_1 = 0;
         int Skill_2 = 0;
         int Skill_3 = 0;
         int Skill_4 = 0;
         pstmt.setInt(1, fight.getFightid());
         pstmt.setInt(2, cortege.getRoleid());
         pstmt.setInt(3, cortege.getMaxHp());
         pstmt.setInt(4, cortege.getMaxMp());
         pstmt.setInt(5, cortege.getHp());
         pstmt.setInt(6, cortege.getMp());
         pstmt.setInt(7, cortege.getSp());
         pstmt.setString(8, Tools.getString_gbk_to_iso(cortege.getName()));
         if (cortege.isSmcgLock()) {
           state |= 1;
         }
         if (cortege.isLock()) {
           state |= 2;
         }
         if (cortege.isUseSkill7()) {
           state |= 4;
         }
         if (cortege.isLuan()) {
           state |= 8;
         }
         if (cortege.isWgjd()) {
           state |= 16;
         }
         if (cortege.isLbwb()) {
           state |= 32;
         }
         if (cortege.isAdccskill()) {
           state |= 64;
         }
         pstmt.setInt(9, state);
         pstmt.setInt(10, cortege.getSex());
         pstmt.setInt(11, cortege.getRoletype());
         pstmt.setInt(12, cortege.getIndexID());
         ArrayList skill_list = SkillLogic.getRoleSkill(cortege.getRoleid(), 0, 5);
         for (UserSkill uskill : skill_list)
         {
           if (Skill_1 == 0)
           {
             Skill_1 = uskill.getSkillid();
           }
           else if (Skill_2 == 0)
           {
             Skill_2 = uskill.getSkillid();
           }
           else if (Skill_3 == 0)
           {
             Skill_3 = uskill.getSkillid();
           }
           else if (Skill_4 == 0)
           {
             Skill_4 = uskill.getSkillid();
           }
         }
         pstmt.setInt(13, Skill_1);
         pstmt.setInt(14, Skill_2);
         pstmt.setInt(15, Skill_3);
         pstmt.setInt(16, Skill_4);
         pstmt.setInt(17, cortege.getObjectType());
         pstmt.setInt(18, logs.getBout());
         int s_i = fight.getQueuePos(2, cortege.getRoleid());
         switch (s_i)
         {
         case 1:
           pstmt.setString(19, "1");
 
           break;
         case 2:
           pstmt.setString(19, "2");
 
           break;
         case 3:
           pstmt.setString(19, "3");
 
           break;
         case 4:
           pstmt.setString(19, "4");
 
           break;
         case 5:
           pstmt.setString(19, "5");
 
           break;
         case 6:
           pstmt.setString(19, "6");
 
           break;
         case 7:
           pstmt.setString(19, "7");
 
           break;
         case 8:
           pstmt.setString(19, "8");
 
           break;
         case 9:
           pstmt.setString(19, "9");
 
           break;
         case 10:
           pstmt.setString(19, "10");
         }
 
         pstmt.setInt(20, cortege.getWood());
         pstmt.setInt(21, cortege.getArm_id());
         pstmt.setInt(22, cortege.getResourceid());
         pstmt.setInt(23, cortege.getHeader());
         pstmt.setInt(24, cortege.getHasupdate());
         pstmt.setInt(25, cortege.getLvl());
         pstmt.addBatch();
       }
       pstmt.executeBatch();
       con.commit();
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
     return id;
   }
 
   public static ArrayList<FightPlayerPK> getFightID()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_fight_rec_pk order by fightid desc");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightPlayerPK playerpk = new FightPlayerPK();
         playerpk.setLeadplayer1_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("leadplayer1_name")));
         playerpk.setLeadplayer2_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("leadplayer2_name")));
         playerpk.setFightid(rs.getInt("fightid"));
         list.add(playerpk);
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
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static boolean insertIntoFight(FightBoutLogs logs, int fightid, ArrayList<BoutLogs> list)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       con.setAutoCommit(false);
       pstmt = con.prepareStatement("insert into xiyou_fight_rec_boutlog(id,fightid,att_id,att_name,att_obj,att_masterid,att_mastername,att_indexid,rec_id,rec_name,rec_obj,rec_masterid,rec_mastername,rec_indexid,changatt,act_type,act_att,act_att_name,type,wood,talent,talent_name,bout) values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)");
 
       for (int k = 0; k < list.size(); k++)
       {
         if ((list.get(k) != null) && ((((BoutLogs)list.get(k)).getRecName() != null) || ((((BoutLogs)list.get(k)).getAct_type() == 7) && (((BoutLogs)list.get(k)).getRecName() == null)) || (
           (((BoutLogs)list.get(k)).getAct_type() == 8) && (((BoutLogs)list.get(k)).getRecName() == null))) && (((BoutLogs)list.get(k)).getAttName() != null)) {
           pstmt.setInt(1, k);
           pstmt.setInt(2, fightid);
           if (((BoutLogs)list.get(k)).getAttObjectType() == 2) {
             pstmt.setInt(3, ((BoutLogs)list.get(k)).getAttId());
             pstmt.setString(4, Tools.getString_gbk_to_iso(((BoutLogs)list.get(k)).getAttName()));
             pstmt.setInt(5, ((BoutLogs)list.get(k)).getAttObjectType());
             pstmt.setInt(6, ((BoutLogs)list.get(k)).getAttMasterId());
             pstmt.setString(7, Tools.getString_gbk_to_iso(((BoutLogs)list.get(k)).getAttMasterName()));
           } else {
             pstmt.setInt(3, ((BoutLogs)list.get(k)).getAttId());
             pstmt.setString(4, Tools.getString_gbk_to_iso(((BoutLogs)list.get(k)).getAttName()));
             pstmt.setInt(5, ((BoutLogs)list.get(k)).getAttObjectType());
             pstmt.setInt(6, 0);
             pstmt.setString(7, "");
           }
           pstmt.setInt(8, ((BoutLogs)list.get(k)).getAttIndexID());
           if (((BoutLogs)list.get(k)).getRecObjectType() == 2) {
             pstmt.setInt(9, ((BoutLogs)list.get(k)).getRecId());
             pstmt.setString(10, Tools.getString_gbk_to_iso(((BoutLogs)list.get(k)).getRecName()));
             pstmt.setInt(11, ((BoutLogs)list.get(k)).getRecObjectType());
             pstmt.setInt(12, ((BoutLogs)list.get(k)).getRecMasterId());
             pstmt.setString(13, Tools.getString_gbk_to_iso(((BoutLogs)list.get(k)).getRecMasterName()));
           } else {
             pstmt.setInt(9, ((BoutLogs)list.get(k)).getRecId());
             pstmt.setString(10, Tools.getString_gbk_to_iso(((BoutLogs)list.get(k)).getRecName() == null ? "" : ((BoutLogs)list.get(k)).getRecName()));
             pstmt.setInt(11, ((BoutLogs)list.get(k)).getRecObjectType());
             pstmt.setInt(12, 0);
             pstmt.setString(13, "");
           }
           pstmt.setInt(14, ((BoutLogs)list.get(k)).getRecIndexID());
           StringBuffer sb = new StringBuffer();
           if ((((BoutLogs)list.get(k)).getRoleAttChang() == null) || (((BoutLogs)list.get(k)).getRoleAttChang().size() < 1)) {
             pstmt.setString(15, "");
           } else {
             for (int i = 0; i < ((BoutLogs)list.get(k)).getRoleAttChang().size(); i++) {
               int[] aa = (int[])((BoutLogs)list.get(k)).getRoleAttChang().get(i);
               for (int j = 0; j < aa.length; j++) {
                 sb.append(aa[j]);
                 if (aa.length - 1 != j) {
                   sb.append(",");
                 }
               }
               if (((BoutLogs)list.get(k)).getRoleAttChang().size() - 1 != i) {
                 sb.append(",");
               }
             }
 
             pstmt.setString(15, sb.toString());
           }
           pstmt.setInt(16, ((BoutLogs)list.get(k)).getAct_type());
           pstmt.setInt(17, ((BoutLogs)list.get(k)).getAct_att());
           pstmt.setString(18, Tools.getString_gbk_to_iso(((BoutLogs)list.get(k)).getAct_att_name()));
           pstmt.setInt(19, ((BoutLogs)list.get(k)).getType());
           pstmt.setInt(20, ((BoutLogs)list.get(k)).getWood());
           pstmt.setInt(21, ((BoutLogs)list.get(k)).getTalent());
           pstmt.setString(22, Tools.getString_gbk_to_iso(((BoutLogs)list.get(k)).getTalent_name()));
           pstmt.setInt(23, logs.getBout());
           pstmt.addBatch();
         }
       }
 
       pstmt.executeBatch();
       con.commit();
     } catch (Exception e) {
       e.printStackTrace();
       return false;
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
     return true;
   }
   public static ArrayList<FightPlayerPK> selectPlayerPK(int fightid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select a.site_type,a.fight_mode,a.need_ch_ID,b.* from xiyou_fight_rec_pk as a,xiyou_fight_rec_player_info as b where b.fightid=a.fightid and a.fightid=?");
       pstmt.setInt(1, fightid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         FightPlayerPK fpk = new FightPlayerPK();
         fpk.setFightid(rs.getInt("fightid"));
         fpk.setId(rs.getInt("id"));
         fpk.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         fpk.setMaxhp(rs.getInt("maxhp"));
         fpk.setMaxmp(rs.getInt("maxmp"));
         fpk.setHp(rs.getInt("hp"));
         fpk.setMp(rs.getInt("mp"));
         fpk.setSp(rs.getInt("sp"));
         fpk.setSp_str(rs.getString("sp_str") != null ? rs.getString("sp_str") : "");
         fpk.setState(rs.getInt("state"));
         fpk.setSex(rs.getInt("sex"));
         fpk.setSite_type(rs.getInt("site_type"));
         fpk.setRoletype(rs.getInt("roletype"));
         fpk.setFight_mode(rs.getInt("fight_mode"));
         fpk.setNeed_ch_ID(rs.getInt("need_ch_ID"));
         fpk.setIndex_id(rs.getInt("index_id"));
         fpk.setObj_type(rs.getInt("obj_type"));
         fpk.setSkill_1(rs.getInt("skill_1"));
         fpk.setSkill_2(rs.getInt("skill_2"));
         fpk.setSkill_3(rs.getInt("skill_3"));
         fpk.setSkill_4(rs.getInt("skill_4"));
         fpk.setObj_type(rs.getInt("obj_type"));
         fpk.setHorse(rs.getInt("horse"));
         fpk.setModeid(rs.getInt("modeid"));
         fpk.setArm_id(rs.getInt("arm_id"));
         fpk.setWood(rs.getInt("wood"));
         fpk.setHeader(rs.getInt("header"));
         fpk.setHasupdate(rs.getInt("hasupdate"));
         fpk.setLvl(rs.getInt("lvl"));
         list.add(fpk);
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
       } catch (Exception localException2) {
       }
       try {
         rs.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException4) {
       }
       try {
         con.close();
       } catch (Exception localException5) {
       }
       try {
         rs.close();
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
   public static ArrayList<FightBoutLog> selectFightBoutInfo(int fightid, int bout) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_fight_rec_boutlog where fightid=? and bout=? order by id");
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, bout);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightBoutLog fpk = new FightBoutLog();
         fpk.setAct_att(rs.getInt("act_att"));
         fpk.setAct_att_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("act_att_name")));
         fpk.setAtt_id(rs.getInt("att_id"));
         fpk.setAtt_masterid(rs.getInt("att_masterid"));
         fpk.setAtt_mastername(Tools.getString_ISO_8859_1_to_gbk(rs.getString("att_mastername")));
         fpk.setAtt_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("att_name")));
         fpk.setAtt_obj(rs.getInt("att_obj"));
         fpk.setAct_type(rs.getInt("act_type"));
         fpk.setChangatt(rs.getString("changatt"));
         fpk.setType(rs.getInt("type"));
         fpk.setRec_id(rs.getInt("rec_id"));
         fpk.setRec_masterid(rs.getInt("rec_masterid"));
         fpk.setRec_obj(rs.getInt("rec_obj"));
         fpk.setAtt_indexid(rs.getInt("att_indexid"));
         fpk.setRec_indexid(rs.getInt("rec_indexid"));
         fpk.setRec_mastername(Tools.getString_ISO_8859_1_to_gbk(rs.getString("rec_mastername")));
         fpk.setRec_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("rec_name")));
         fpk.setTalent_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("talent_name")));
         fpk.setTalent(rs.getInt("talent"));
         fpk.setWood(rs.getInt("wood"));
         list.add(fpk);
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
       } catch (Exception localException2) {
       }
       try {
         rs.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException4) {
       }
       try {
         con.close();
       } catch (Exception localException5) {
       }
       try {
         rs.close();
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
   public static ArrayList<FightBoutPlayerInfo> selectFightBoutPlayerInfo(int fightid, int bout) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_fight_rec_boutlog_info where fightid=? and bout=?");
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, bout);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightBoutPlayerInfo fpk = new FightBoutPlayerInfo();
         fpk.setFightid(rs.getInt("fightid"));
         fpk.setId(rs.getInt("id"));
         fpk.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         fpk.setMaxhp(rs.getInt("maxhp"));
         fpk.setMaxmp(rs.getInt("maxmp"));
         fpk.setHp(rs.getInt("hp"));
         fpk.setMp(rs.getInt("mp"));
         fpk.setSp(rs.getInt("sp"));
         fpk.setState(rs.getInt("state"));
         fpk.setSex(rs.getInt("sex"));
         fpk.setRole_type(rs.getInt("roletype"));
         fpk.setIndex_id(rs.getInt("index_id"));
         fpk.setObj_type(rs.getInt("obj_type"));
         fpk.setSkill_1(rs.getInt("skill_1"));
         fpk.setSkill_2(rs.getInt("skill_2"));
         fpk.setSkill_3(rs.getInt("skill_3"));
         fpk.setSkill_4(rs.getInt("skill_4"));
         fpk.setObj_type(rs.getInt("obj_type"));
         fpk.setBout(rs.getInt("bout"));
         fpk.setSp_str(rs.getString("sp_str"));
         fpk.setModeid(rs.getInt("modeid"));
         fpk.setArm_id(rs.getInt("arm_id"));
         fpk.setWood(rs.getInt("wood"));
         fpk.setHeader(rs.getInt("header"));
         fpk.setHasupdate(rs.getInt("hasupdate"));
         fpk.setLvl(rs.getInt("lvl"));
         list.add(fpk);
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
       } catch (Exception localException2) {
       }
       try {
         rs.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException4) {
       }
       try {
         con.close();
       } catch (Exception localException5) {
       }
       try {
         rs.close();
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static ArrayList<FightBoutPlayerInfo> selectFightrec_player_info(int fightid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_fight_rec_player_info where fightid=? ");
       pstmt.setInt(1, fightid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         FightBoutPlayerInfo fpk = new FightBoutPlayerInfo();
         fpk.setFightid(rs.getInt("fightid"));
         fpk.setId(rs.getInt("id"));
         fpk.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         fpk.setMaxhp(rs.getInt("maxhp"));
         fpk.setMaxmp(rs.getInt("maxmp"));
         fpk.setHp(rs.getInt("hp"));
         fpk.setMp(rs.getInt("mp"));
         fpk.setSp(rs.getInt("sp"));
         fpk.setState(rs.getInt("state"));
         fpk.setSex(rs.getInt("sex"));
         fpk.setRole_type(rs.getInt("roletype"));
         fpk.setIndex_id(rs.getInt("index_id"));
         fpk.setObj_type(rs.getInt("obj_type"));
         fpk.setSkill_1(rs.getInt("skill_1"));
         fpk.setSkill_2(rs.getInt("skill_2"));
         fpk.setSkill_3(rs.getInt("skill_3"));
         fpk.setSkill_4(rs.getInt("skill_4"));
         fpk.setObj_type(rs.getInt("obj_type"));
         fpk.setSp_str(rs.getString("sp_str"));
         fpk.setModeid(rs.getInt("modeid"));
         fpk.setArm_id(rs.getInt("arm_id"));
         fpk.setWood(rs.getInt("wood"));
         fpk.setHeader(rs.getInt("header"));
         fpk.setHasupdate(rs.getInt("hasupdate"));
         fpk.setLvl(rs.getInt("lvl"));
         list.add(fpk);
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
       } catch (Exception localException2) {
       }
       try {
         rs.close();
       }
       catch (Exception localException3)
       {
       }
     }
     finally
     {
       try
       {
         pstmt.close();
       } catch (Exception localException4) {
       }
       try {
         con.close();
       } catch (Exception localException5) {
       }
       try {
         rs.close();
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
   public static boolean selectFightWin(int fightid, int bout) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from  `xiyou_fight_rec_boutlog`  as a,`xiyou_fight_rec_boutlog_info`as b  where a.fightid=b.fightid and a.bout=? and a.bout=b.bout and  a.fightid=? and a.att_id=b.id and a.att_indexid>5 and b.hp>0");
       pstmt.setInt(1, bout);
       pstmt.setInt(2, fightid);
       rs = pstmt.executeQuery();
       if (rs.next())
         return true;
     }
     catch (Exception e)
     {
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException7) {
       }
       try {
         con.close();
       } catch (Exception localException8) {
       }
       try {
         rs.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       pstmt.close();
     } catch (Exception localException10) {
     }
     try {
       con.close();
     } catch (Exception localException11) {
     }
     try {
       rs.close();
     }
     catch (Exception localException12)
     {
     }
     return false;
   }
 
   public static int SetUserFav(int roleid, int fightid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update  xiyou_user_movie set fav=1 where role_id =? and fightid=? ");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, fightid);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return 0;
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
 
     return 1;
   }
 
   public static int CancleUserFav(int roleid, int fightid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update  xiyou_user_movie set fav=0 where role_id =? and fightid=?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, fightid);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return 0;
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
 
     return 1;
   }
 
   public static boolean updateChangeRoleIndex(int fightid, int bout, int id, int indexid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update `xiyou_fight_rec_boutlog_info` set index_id=?  where fightid=? and bout=? and id=?");
       pstmt.setInt(1, indexid);
       pstmt.setInt(2, fightid);
       pstmt.setInt(3, bout);
       pstmt.setInt(4, id);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       return false;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException4) {
       }
       try {
         con.close();
       } catch (Exception localException5) {
       }
       try {
         rs.close();
       }
       catch (Exception localException6) {
       }
     }
     return false;
   }
 
   public static ArrayList<FightBoutPlayerInfo> getindex(int fightid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     FightBoutPlayerInfo bean1 = null;
     FightBoutPlayerInfo bean2 = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (fightid > 0) {
         pstmt = con.prepareStatement("select  distinct (id) ,fightid,bout ,index_id  from xiyou_fight_rec_boutlog_info where  index_id =0 and fightid =? group by fightid,id  order by fightid   ");
         pstmt.setInt(1, fightid);
       } else {
         pstmt = con.prepareStatement("select  distinct (id) ,fightid,bout ,index_id  from xiyou_fight_rec_boutlog_info where  index_id =0 group by fightid,id  order by fightid   ");
       }
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean2 = new FightBoutPlayerInfo();
         bean2.setFightid(rs.getInt("fightid"));
         bean2.setId(rs.getInt("id"));
         bean2.setIndex_id(rs.getInt("index_id"));
         bean2.setBout(rs.getInt("bout"));
         list.add(bean2);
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
 
   public static FightBoutPlayerInfo getindexid2(FightBoutPlayerInfo ff) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     FightBoutPlayerInfo bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select index_id from xiyou_fight_rec_boutlog_info where id=? and fightid=? order by fightid,bout");
       pstmt.setInt(1, ff.getId());
       pstmt.setInt(2, ff.getFightid());
       rs = pstmt.executeQuery();
       while (rs.next())
         if (ff.getIndex_id() != rs.getInt("index_id")) {
           ff.setIndex_id(rs.getInt("index_id"));
           bean = ff;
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.FightDAO
 * JD-Core Version:    0.6.2
 */