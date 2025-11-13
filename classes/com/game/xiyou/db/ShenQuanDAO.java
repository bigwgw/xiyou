 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ShenQuanBean;
 import com.game.xiyou.bean.ShenQuanLogBean;
 import com.game.xiyou.fight.ShenQuanManager;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class ShenQuanDAO
 {
   private static final String SELECTSET = "select * from xiyou_shenquan where state=0";
   private static final String INSERTSET = "insert into xiyou_shenquan(starttime, overtime) select DATE_ADD(starttime, INTERVAL 7 DAY),DATE_ADD(overtime, INTERVAL 7 DAY) from xiyou_shenquan where state = 1 order by id desc limit 1";
   private static final String UPDATESET = "update xiyou_shenquan set state=1 where state=0";
   private static final String SELECTUSERINFO = "select * from xiyou_shenquan_player_new where id=? and role_id=?";
   private static final String INSERTUSERINFO = "insert into xiyou_shenquan_player_new values(?, ?, ?, 5000, 0, 0, now(), 0, 0)";
   private static final String UPDATEUSERINFO = "update xiyou_shenquan_player_new set money = money + ?, win = win + ?, lose = lose + ?, draw = draw + ? ";
   private static final String SELECTUSERSORT = "select * from xiyou_shenquan_player_new where id = ? order by money desc, wtime asc";
   private static final String SELECTUSERSORTCLOSE = "select * from xiyou_shenquan_player_new where id = ? and win + lose + draw >= 10 order by money desc, wtime asc";
   private static final String UPDATECLOSEXZ = "update xiyou_shenquan_player_new set money=money+? where id=? and role_id=?";
   private static final String INSERTLOG = "insert into xiyou_shenquan_log(id, wager, role_id, rtype, defier_id, dtype, state, updatetime, isload) values(?, ?, ?, ?, 0, 0, 0, now(), 0)";
   private static final String SELECTCHALLENGE = "select a.*,b.role_name,b.win,b.lose from xiyou_shenquan_log a, xiyou_shenquan_player_new b where a.state = 0 and a.role_id=b.role_id and a.role_id != ? and a.id = b.id and a.id = ? order by wager desc,updatetime asc";
   private static final String SELECTCHALLENGELESS4 = "select a.*,b.role_name,b.win,b.lose from xiyou_shenquan_log a, xiyou_shenquan_player_new b where a.state = 0 and a.wager = 500 and a.role_id=b.role_id and a.role_id != ? and a.id = b.id and a.id = ? order by wager desc,updatetime asc";
   private static final String SELECTFIGHTED = "select role_id, defier_id from xiyou_shenquan_log where (role_id = ? or defier_id = ?) and state = 1 and id = ?";
   private static final String UPDATELOG = "update xiyou_shenquan_log set defier_id = ?, dtype = ?, state = ?, updatetime = now() where logid = ? and state = 0";
   private static final String SElECTMYJL = "select * from xiyou_shenquan_log where (role_id = ? or defier_id = ?) and id = ? and state = 1 order by updatetime desc";
   private static final String SELECTMYXZ = "select * from xiyou_shenquan_log where role_id = ? and id = ? and (state = 0 or state = 1) order by isload asc, state asc, updatetime desc";
   private static final String SELECTLOGBYLOGID = "select * from xiyou_shenquan_log where logid = ?";
   private static final String UPDATELOADED = "update xiyou_shenquan_log set isload = 1 where logid = ?";
   private static final String SELECTUNLOAD = "select logid from xiyou_shenquan_log where id = ? and role_id = ? and isload = 0 and state = 1";
   private static final String SELECTCLOSEXZ = "select sum(wager) as wager, role_id from xiyou_shenquan_log where state=0 and id=? group by role_id";
   private static final String UPDATECLOSECX = "update xiyou_shenquan_log set state = 2 where id = ? and state = 0";
   private static final String UPDATEPRIZESTATE = "update xiyou_shenquan_player_new set isprize = 1 where id = ? and role_id = ?";
 
   public static int isShenQuanOpen()
   {
     int flag = 0;
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_shenquan where state=0");
       rs = ps.executeQuery();
       while (rs.next())
         flag = 1;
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
     return flag;
   }
 
   public static HashMap<String, Object> selectSet()
   {
     HashMap map = new HashMap();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_shenquan where state=0");
       rs = ps.executeQuery();
       while (rs.next()) {
         map.put("id", Integer.valueOf(rs.getInt("id")));
         map.put("start", rs.getString("starttime"));
         map.put("end", rs.getString("overtime"));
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
     return map;
   }
 
   public static int insertSet()
   {
     Connection con = null;
     PreparedStatement ps = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_shenquan(starttime, overtime) select DATE_ADD(starttime, INTERVAL 7 DAY),DATE_ADD(overtime, INTERVAL 7 DAY) from xiyou_shenquan where state = 1 order by id desc limit 1");
       ps.executeUpdate();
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
     return 1;
   }
 
   public static int updateSet()
   {
     Connection con = null;
     PreparedStatement ps = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_shenquan set state=1 where state=0");
       ps.executeUpdate();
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
     return 1;
   }
 
   public static ArrayList<ShenQuanBean> selectUserInfo(int id, int roleid)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ShenQuanBean sq = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_shenquan_player_new where id=? and role_id=?");
       ps.setInt(1, id);
       ps.setInt(2, roleid);
       rs = ps.executeQuery();
       while (rs.next()) {
         sq = new ShenQuanBean();
         sq.setId(id);
         sq.setRoleid(roleid);
         sq.setRolename(Tools.getString_ISO_8859_1_to_gbk(rs.getString("role_name")));
         sq.setMoney(rs.getInt("money"));
         sq.setWin(rs.getInt("win"));
         sq.setLose(rs.getInt("lose"));
         sq.setWtime(rs.getString("wtime"));
         sq.setDraw(rs.getInt("draw"));
         sq.setIsprize(rs.getInt("isprize"));
         list.add(sq);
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
 
   public static int insertUserInfo(int id, int roleid, String rolename)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_shenquan_player_new values(?, ?, ?, 5000, 0, 0, now(), 0, 0)");
       ps.setInt(1, id);
       ps.setInt(2, roleid);
       ps.setString(3, Tools.getString_gbk_to_iso(rolename));
       ps.executeUpdate();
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
     return 1;
   }
 
   public static int updateUserInfo(int id, int roleid, int win, int lose, int money, int draw)
   {
     Connection con = null;
     PreparedStatement ps = null;
     String sql = "update xiyou_shenquan_player_new set money = money + ?, win = win + ?, lose = lose + ?, draw = draw + ? ";
     if (win == 1) {
       sql = sql + ", wtime=now() ";
     }
     sql = sql + " where id = " + id + " and role_id = " + roleid;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement(sql);
       ps.setInt(1, money);
       ps.setInt(2, win);
       ps.setInt(3, lose);
       ps.setInt(4, draw);
       ps.executeUpdate();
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
     return 1;
   }
 
   public static int updateBackXZ(int id, int roleid, int money)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_shenquan_player_new set money=money+? where id=? and role_id=?");
       ps.setInt(1, money);
       ps.setInt(2, id);
       ps.setInt(3, roleid);
       ps.executeUpdate();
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
     return 1;
   }
 
   public static ArrayList<ShenQuanBean> selectUserSort(int id)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ShenQuanBean sq = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_shenquan_player_new where id = ? order by money desc, wtime asc");
       ps.setInt(1, id);
       rs = ps.executeQuery();
       int i = 1;
       while (rs.next()) {
         sq = new ShenQuanBean();
         sq.setId(id);
         int rid = rs.getInt("role_id");
         sq.setRoleid(rid);
         sq.setRolename(Tools.getString_ISO_8859_1_to_gbk(rs.getString("role_name")));
         sq.setMoney(rs.getInt("money"));
         sq.setWin(rs.getInt("win"));
         sq.setLose(rs.getInt("lose"));
         sq.setDraw(rs.getInt("draw"));
         sq.setWtime(rs.getString("wtime"));
         sq.setIsprize(rs.getInt("isprize"));
 
         list.add(sq);
 
         ShenQuanManager.sorts.put(Integer.valueOf(rid), Integer.valueOf(i));
         i++;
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
 
   public static ArrayList<ShenQuanBean> selectUserSortClose(int id)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ShenQuanBean sq = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_shenquan_player_new where id = ? and win + lose + draw >= 10 order by money desc, wtime asc");
       ps.setInt(1, id);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         sq = new ShenQuanBean();
         sq.setId(id);
         sq.setRoleid(rs.getInt("role_id"));
         sq.setRolename(Tools.getString_ISO_8859_1_to_gbk(rs.getString("role_name")));
         sq.setMoney(rs.getInt("money"));
         sq.setWin(rs.getInt("win"));
         sq.setLose(rs.getInt("lose"));
         sq.setDraw(rs.getInt("draw"));
         sq.setWtime(rs.getString("wtime"));
         sq.setIsprize(rs.getInt("isprize"));
 
         list.add(sq);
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
 
   public static int insertLog(int id, int wager, int role_id, int rtype)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("insert into xiyou_shenquan_log(id, wager, role_id, rtype, defier_id, dtype, state, updatetime, isload) values(?, ?, ?, ?, 0, 0, 0, now(), 0)");
       ps.setInt(1, id);
       ps.setInt(2, wager);
       ps.setInt(3, role_id);
       ps.setInt(4, rtype);
       ps.executeUpdate();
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
     return 1;
   }
 
   public static ArrayList<Integer> selectfighted(int roleid, int id)
   {
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select role_id, defier_id from xiyou_shenquan_log where (role_id = ? or defier_id = ?) and state = 1 and id = ?");
       ps.setInt(1, roleid);
       ps.setInt(2, roleid);
       ps.setInt(3, id);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         int rid = rs.getInt("role_id");
         int did = rs.getInt("defier_id");
         if (rid != roleid) {
           list.add(Integer.valueOf(rid));
         }
         if (did != roleid)
           list.add(Integer.valueOf(did));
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
 
   public static ArrayList<ShenQuanLogBean> selectChallenge(int win, int roleid, int id)
   {
     ArrayList l = selectfighted(roleid, id);
     ArrayList list = new ArrayList();
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ShenQuanLogBean sq = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (win < 3)
         ps = con.prepareStatement("select a.*,b.role_name,b.win,b.lose from xiyou_shenquan_log a, xiyou_shenquan_player_new b where a.state = 0 and a.wager = 500 and a.role_id=b.role_id and a.role_id != ? and a.id = b.id and a.id = ? order by wager desc,updatetime asc");
       else {
         ps = con.prepareStatement("select a.*,b.role_name,b.win,b.lose from xiyou_shenquan_log a, xiyou_shenquan_player_new b where a.state = 0 and a.role_id=b.role_id and a.role_id != ? and a.id = b.id and a.id = ? order by wager desc,updatetime asc");
       }
       ps.setInt(1, roleid);
       ps.setInt(2, id);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         int otherwin = rs.getInt("win");
 
         if ((win <= otherwin) || (win >= 4))
         {
           if ((win <= 3) || (win >= 10) || 
             (rs.getInt("wager") == 500) || (win <= otherwin))
           {
             if (!l.contains(Integer.valueOf(rs.getInt("role_id"))))
             {
               sq = new ShenQuanLogBean();
               sq.setLogid(rs.getInt("logid"));
               sq.setId(rs.getInt("id"));
               sq.setRoleid(rs.getInt("role_id"));
               sq.setRolename(Tools.getString_ISO_8859_1_to_gbk(rs.getString("role_name")));
               sq.setWager(rs.getInt("wager"));
               sq.setRtype(rs.getInt("rtype"));
               sq.setWin(otherwin);
               sq.setLose(rs.getInt("lose"));
               sq.setUpdatetime(rs.getString("updatetime"));
               list.add(sq);
             }
           }
         }
       } } catch (Exception e) { e.printStackTrace();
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
 
   public static int updateLog(int defier_id, int dtype, int state, int logid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = -1;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_shenquan_log set defier_id = ?, dtype = ?, state = ?, updatetime = now() where logid = ? and state = 0");
       ps.setInt(1, defier_id);
       ps.setInt(2, dtype);
       ps.setInt(3, state);
       ps.setInt(4, logid);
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
 
   public static int updateLoaded(int logid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_shenquan_log set isload = 1 where logid = ?");
       ps.setInt(1, logid);
       ps.executeUpdate();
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
     return 1;
   }
 
   public static ArrayList<ShenQuanLogBean> selectMyjl(int roleid, int id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     ShenQuanLogBean sq = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_shenquan_log where (role_id = ? or defier_id = ?) and id = ? and state = 1 order by updatetime desc");
       ps.setInt(1, roleid);
       ps.setInt(2, roleid);
       ps.setInt(3, id);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         sq = new ShenQuanLogBean();
         sq.setId(id);
         sq.setRoleid(rs.getInt("role_id"));
         sq.setDefierid(rs.getInt("defier_id"));
         sq.setRtype(rs.getInt("rtype"));
         sq.setDtype(rs.getInt("dtype"));
         sq.setUpdatetime(rs.getString("updatetime"));
         sq.setWager(rs.getInt("wager"));
 
         list.add(sq);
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
       }
       catch (Exception localException6)
       {
       }
     }
     return list;
   }
 
   public static ArrayList<ShenQuanLogBean> selectMyxz(int roleid, int id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     ShenQuanLogBean sq = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_shenquan_log where role_id = ? and id = ? and (state = 0 or state = 1) order by isload asc, state asc, updatetime desc");
       ps.setInt(1, roleid);
       ps.setInt(2, id);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         sq = new ShenQuanLogBean();
         sq.setId(id);
         sq.setRoleid(rs.getInt("role_id"));
         sq.setDefierid(rs.getInt("defier_id"));
         sq.setRtype(rs.getInt("rtype"));
         sq.setDtype(rs.getInt("dtype"));
         sq.setUpdatetime(rs.getString("updatetime"));
         sq.setWager(rs.getInt("wager"));
         sq.setLogid(rs.getInt("logid"));
         sq.setState(rs.getInt("state"));
         sq.setIsload(rs.getInt("isload"));
         list.add(sq);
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
       }
       catch (Exception localException6)
       {
       }
     }
     return list;
   }
 
   public static ArrayList<ShenQuanLogBean> selectLogByLogid(int logid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     ShenQuanLogBean sq = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_shenquan_log where logid = ?");
       ps.setInt(1, logid);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         sq = new ShenQuanLogBean();
         sq.setId(rs.getInt("id"));
         sq.setRoleid(rs.getInt("role_id"));
         sq.setDefierid(rs.getInt("defier_id"));
         sq.setRtype(rs.getInt("rtype"));
         sq.setDtype(rs.getInt("dtype"));
         sq.setUpdatetime(rs.getString("updatetime"));
         sq.setWager(rs.getInt("wager"));
         sq.setLogid(rs.getInt("logid"));
         sq.setState(rs.getInt("state"));
         list.add(sq);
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
       }
       catch (Exception localException6)
       {
       }
     }
     return list;
   }
 
   public static ArrayList<Integer> selectUnloadCount(int id, int roleid)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select logid from xiyou_shenquan_log where id = ? and role_id = ? and isload = 0 and state = 1");
       ps.setInt(1, id);
       ps.setInt(2, roleid);
       rs = ps.executeQuery();
 
       while (rs.next())
         list.add(Integer.valueOf(rs.getInt("logid")));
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
       }
       catch (Exception localException6)
       {
       }
     }
     return list;
   }
 
   public static ArrayList<ShenQuanLogBean> selectBackXZ(int id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     ShenQuanLogBean sq = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select sum(wager) as wager, role_id from xiyou_shenquan_log where state=0 and id=? group by role_id");
       ps.setInt(1, id);
       rs = ps.executeQuery();
 
       while (rs.next()) {
         sq = new ShenQuanLogBean();
         sq.setRoleid(rs.getInt("role_id"));
         sq.setWager(rs.getInt("wager"));
         list.add(sq);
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
       }
       catch (Exception localException6)
       {
       }
     }
     return list;
   }
 
   public static int updateCloseCX(int id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_shenquan_log set state = 2 where id = ? and state = 0");
       ps.setInt(1, id);
       ps.executeUpdate();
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
     return 1;
   }
 
   public static int updateUserPrizeState(int id, int role_id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     int re = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("update xiyou_shenquan_player_new set isprize = 1 where id = ? and role_id = ?");
       ps.setInt(1, id);
       ps.setInt(2, role_id);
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
       }
       catch (Exception localException4) {
       }
     }
     return re;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.ShenQuanDAO
 * JD-Core Version:    0.6.2
 */