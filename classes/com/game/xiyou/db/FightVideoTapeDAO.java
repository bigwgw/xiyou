 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FightVideoTapeBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class FightVideoTapeDAO
 {
   public static String Insert_FightVideoTape_Recommendlogs = "insert into  xiyou_fit_video_rec_logs(fightid,role_id) values(?,?)";
   public static String SELECT_FightVideoTape_Recommendlogs = "select * from   xiyou_fit_video_rec_logs  where fightid=? and  role_id=? ";
 
   public static String SELECT_FightVideoTape_Recommendlist = "select * from   xiyou_fit_video_rec order by count desc ";
   public static String SELECT_Recommend = "select * from   xiyou_fit_video_rec  where fightid=?  ";
   public static String Update_Recommend = "update xiyou_fit_video_rec set count=count +1  where fightid=?  ";
   public static String Insert_Recommend = "insert into xiyou_fit_video_rec values(?,1)  ";
 
   public static int Insert_FightVideoTape_Recommendlogs(int roleid, int fightid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rs = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(Insert_FightVideoTape_Recommendlogs);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, roleid);
       pstmt.executeUpdate();
       rs = 1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         pstmt.close();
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
         pstmt.close();
         con.close(); } catch (Exception localException2) {
       }
     }
     return rs;
   }
 
   public static int UPDATE_FightVideoTape_Recommend(int roleid, int fightid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_Recommend);
       pstmt.setInt(1, fightid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         pstmt = con.prepareStatement(Update_Recommend);
         pstmt.setInt(1, fightid);
         pstmt.executeUpdate();
       } else {
         pstmt = con.prepareStatement(Insert_Recommend);
         pstmt.setInt(1, fightid);
         pstmt.executeUpdate();
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
         pstmt.close();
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
         rs.close();
         pstmt.close();
         con.close();
       }
       catch (Exception localException2) {
       }
     }
     return 1;
   }
 
   public static boolean is_Recommend(int roleid, int fightid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     boolean rtn = false;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_FightVideoTape_Recommendlogs);
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, roleid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         rtn = true;
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
         pstmt.close();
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
         rs.close();
         pstmt.close();
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     return rtn;
   }
 
   public static int SELECT_Recommend(int fightid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_Recommend);
       pstmt.setInt(1, fightid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         rtn = rs.getInt("count");
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
         pstmt.close();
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
         rs.close();
         pstmt.close();
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     return rtn;
   }
 
   public static ArrayList<FightVideoTapeBean> SELECT_FightVideoTape_RecommendList() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     FightVideoTapeBean bean = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_FightVideoTape_Recommendlist);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         bean = new FightVideoTapeBean();
         bean.setFightid(rs.getInt("fightid"));
         bean.setCount(rs.getInt("count"));
         list.add(bean);
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         rs.close();
         pstmt.close();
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
         rs.close();
         pstmt.close();
         con.close();
       }
       catch (Exception localException2)
       {
       }
     }
     return list;
   }
   public static FightVideoTapeBean SELECT_FIGHTVIDEOTAPE_INFO(int fightid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     FightVideoTapeBean bean = new FightVideoTapeBean();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_fight_rec_pk  where fightid=?");
       pstmt.setInt(1, fightid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean.setFightid(rs.getInt("fightid"));
         bean.setLeadplayer1(rs.getInt("leadplayer1"));
         bean.setLeadplayer2(rs.getInt("leadplayer2"));
         bean.setLeadplayer1_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("leadplayer1_name")));
         bean.setLeadplayer2_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("leadplayer2_name")));
         bean.setCreation_date(rs.getString("fight_date"));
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
       }
       catch (Exception localException6)
       {
       }
     }
     return bean;
   }
 
   public static FightVideoTapeBean SELECT_FIGHTVIDEOTAPE_INTRO(int fightid, int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int maxbout = 0;
     FightVideoTapeBean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from  xiyou_user_movie where fightid=? and role_id=? ");
       pstmt.setInt(1, fightid);
       pstmt.setInt(2, role_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new FightVideoTapeBean();
         bean.setFightid(fightid);
         bean.setRoleid(role_id);
         bean.setIntro(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("intro")));
         bean.setType(rs.getInt("type"));
         bean.setFromroleid(rs.getInt("from_roleid"));
         bean.setCreation_date(rs.getString("creation_date"));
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
 
   public static int Update_FightVideoTape_INTRO(int roleid, int fightid, String intro)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rts = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_movie set intro =? where \trole_id=? and fightid=?");
       pstmt.setString(1, Tools.getString_gbk_to_iso(intro));
       pstmt.setInt(2, roleid);
       pstmt.setInt(3, fightid);
       pstmt.executeUpdate();
       rts = 1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         pstmt.close();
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
         pstmt.close();
         con.close(); } catch (Exception localException2) {
       }
     }
     return rts;
   }
 
   public static int DeleteUserCol(int roleid, int fightid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rs = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from  xiyou_user_movie   where \trole_id=? and fightid=?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, fightid);
       pstmt.executeUpdate();
       rs = 1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         pstmt.close();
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
         pstmt.close();
         con.close(); } catch (Exception localException2) {
       }
     }
     return rs;
   }
 
   public static int DeleteUserColList(int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rs = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("delete from  xiyou_user_movie   where role_id=? ");
       pstmt.setInt(1, roleid);
       pstmt.executeUpdate();
       rs = 1;
     }
     catch (Exception e)
     {
       e.printStackTrace();
       try
       {
         pstmt.close();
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
         pstmt.close();
         con.close(); } catch (Exception localException2) {
       }
     }
     return rs;
   }
 
   public static int getfightid(int role_id, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int fightid = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select fightid from  xiyou_user_movie where role_id =? and type=? order by creation_date desc limit 0,1 ;");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
       if (rs.next())
         return fightid = rs.getInt("fightid");
     }
     catch (Exception e) {
       e.printStackTrace();
       return 0;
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
     return fightid;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.FightVideoTapeDAO
 * JD-Core Version:    0.6.2
 */