 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.AuctionBean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.CortegeJxBean;
 import com.game.xiyou.bean.MyAuctionBean;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.PubLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class PubDAO
 {
   public static String SELECT_NPC_INFO = "select * from xiyou_npc_attribute where type_id=1 and  sort=? and open_lvl<=? group by base_npc_id";
 
   public static String SELECT_NPC_INFO_BY_ID = "select id,roletype,name,descr,pic from xiyou_npc_attribute where id=?";
 
   public static String SELECT_NPC_INFO_BY_RND = "select id from xiyou_npc_attribute where type_id=1 and  sort=? and open_lvl<=? and id not in (1166,2071) order by rand() limit 0,1 ";
 
   public static String SELECT_ZHAOMU_NPC_INFO_BY_RND = "select id from xiyou_npc_attribute where name like '%" + Tools.getString_gbk_to_iso("元神") + "%' and  sort =?  and open_lvl<=?  order by rand() limit 0,1 ";
 
   public static String SELECT_NOW_AUCTION_BY_TYPE = "SELECT id,end_time,price,user_id,top_price FROM `xiyou_cortege_auction` where type=? and state=1 order by creation_date desc limit 0,1";
 
   public static String SELECT_USER_AUCTION_BID = "SELECT aid,user_id,price,creation_date,state FROM `xiyou_cortege_auction_bid` where aid=? and user_id=?";
 
   public static String SELECT_MAX_PRICE_BY_AID = "SELECT max(price) as mp FROM `xiyou_cortege_auction_bid` where aid=?";
 
   public static String INSERT_BID = "insert into xiyou_cortege_auction_bid (aid,user_id,price,creation_date,state)values(?,?,?,now(),1)";
 
   public static String UPDATE_BID_PRICE = "update xiyou_cortege_auction_bid set price=?,creation_date=now() where aid=? and user_id=? and state=1";
 
   public static String UPDATE_AUCTION_PRICE = "update xiyou_cortege_auction set top_price=?,user_id=? where id=? and state=1";
 
   public static String SELECT_BID_LOG_BY_ID = "select user_id,price,state from xiyou_cortege_auction_bid where  aid=?";
 
   public static String SELECT_MY_AUCTION_BY_UID = "select A.id,A.type,A.cortege_id,B.creation_date,B.state,B.price from  xiyou_cortege_auction as A,xiyou_cortege_auction_bid as B where  A.id=B.aid and B.user_id=? order by B.creation_date desc";
 
   public static String SELECT_CHECK_AUCTION = "select id,type,end_time,price,creation_date,user_id,top_price from xiyou_cortege_auction where state=1 and now()>end_time";
 
   public static String UPDATE_AUCTION = "update xiyou_cortege_auction  set state=?,cortege_id=? where id=?";
 
   public static String SELECT_LOSE_BID_BY_ID = "select user_id,price,state from xiyou_cortege_auction_bid where  aid=? and user_id<>? and state=1";
 
   public static String UPDATE_AUCTION_BID_STATE = "update xiyou_cortege_auction_bid  set state=? where aid=? and user_id=?";
 
   public static String INSERT_NEW_AUCTION = "insert into xiyou_cortege_auction  (type,price,top_price,state,creation_date,end_time)values(?,?,?,1,now(),";
 
   public static String INSERT_FJ_JX = "insert into xiyou_cortege_jx  (c_id,user_id,gid,creation_date)values(?,?,?,now())";
 
   public static String DEL_FJ_JX = "delete from xiyou_cortege_jx where c_id=?";
 
   public static String UPDATE_FJ_STATE_TO_JX = "update xiyou_player_cortege set state=5 ,pos=0 where id=?";
 
   public static String UPDATE_FJ_STATE_TO_ST = "update xiyou_player_cortege set state=? where id=?";
 
   public static String SELECT_JXFJ_LIST = "select B.id,B.name,B.lvl,A.creation_date,A.gid from xiyou_cortege_jx as A ,xiyou_player_cortege as B where A.user_id=? and   A.c_id=B.id and  B.state=5";
 
   public static String SELECT_JXFJ = "select gid from xiyou_cortege_jx where c_id=?";
 
   private static String UPDATE_CORTEGE = "update xiyou_player_cortege set npc_id=? ,roletype=? ,name=? ,hp_ini=?,mp_ini=?,ap_ini=?,sp_ini=?,hp_p=?,mp_p=?,ap_p=?,sp_p=?,hp=?,mp=?,czl=?,czl_ini=? where id=?";
 
   private static String UPDATE_CORTEGE_CX = "update xiyou_player_cortege set lvl=0,mqd=0,exp=0,attpoint=0,hp_p=0,mp_p=0,ap_p=0,sp_p=0,hp=?,mp=? where id=?";
 
   public static ArrayList<NPCBean> getZMFJList(int type, int order_type)
   {
     type++;
 
     ArrayList list = new ArrayList();
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       switch (order_type)
       {
       case 2:
         pstmt = con.prepareStatement(SELECT_NPC_INFO + " order by hp_ini_max desc ");
         break;
       case 3:
         pstmt = con.prepareStatement(SELECT_NPC_INFO + " order by mp_ini_max  desc ");
         break;
       case 4:
         pstmt = con.prepareStatement(SELECT_NPC_INFO + " order by ap_ini_max  desc ");
         break;
       case 5:
         pstmt = con.prepareStatement(SELECT_NPC_INFO + " order by sp_ini_max desc ");
         break;
       default:
         pstmt = con.prepareStatement(SELECT_NPC_INFO + " order by czl_ini_max desc ");
       }
 
       pstmt.setInt(1, type);
       pstmt.setInt(2, PubLogic.open_lvl);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         NPCBean bean = new NPCBean();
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
 
         bean.setBase_npc_id(rs.getInt("base_npc_id"));
 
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
 
   public static NPCBean getFJNPC_Sp(int nid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_NPC_INFO_BY_ID);
       pstmt.setInt(1, nid);
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         NPCBean bean = new NPCBean();
         bean.setNpcid(rs.getInt("id"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setPic(Tools.getString_ISO_8859_1_to_gbk(rs.getString("pic")));
 
         return bean;
       }
     } catch (Exception e) {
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
     return null;
   }
 
   public static int getRndNPCByType(int sort)
   {
     int rtn = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_NPC_INFO_BY_RND);
       pstmt.setInt(1, sort);
       pstmt.setInt(2, PubLogic.open_lvl);
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         rtn = rs.getInt("id");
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
     return rtn;
   }
 
   public static int getRndZhaoMuNPCByType(int sort)
   {
     int rtn = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_ZHAOMU_NPC_INFO_BY_RND);
       pstmt.setInt(1, sort);
       pstmt.setInt(2, PubLogic.open_lvl);
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         rtn = rs.getInt("id");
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
     return rtn;
   }
 
   public static AuctionBean getNowAuctionBean(int type)
   {
     AuctionBean ab = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_NOW_AUCTION_BY_TYPE);
       pstmt.setInt(1, type);
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         ab = new AuctionBean();
         ab.setId(rs.getInt("id"));
         ab.setEnd_time(rs.getTimestamp("end_time"));
         ab.setPrice(rs.getInt("price"));
         ab.setUser_id(rs.getInt("user_id"));
         ab.setTop_price(rs.getInt("top_price"));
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
     return ab;
   }
 
   public static MyAuctionBean getMyAuctionBean(int aid, int userid)
   {
     MyAuctionBean ab = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_USER_AUCTION_BID);
       pstmt.setInt(1, aid);
       pstmt.setInt(2, userid);
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         ab = new MyAuctionBean();
         ab.setId(rs.getInt("aid"));
         ab.setCj_user(rs.getInt("user_id"));
         ab.setCj_price(rs.getInt("price"));
         ab.setCj_date(rs.getTimestamp("creation_date"));
         ab.setCj_state(rs.getInt("state"));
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
     return ab;
   }
 
   public static int getMAXPrice(int aid)
   {
     int rtn = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MAX_PRICE_BY_AID);
       pstmt.setInt(1, aid);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         rtn = rs.getInt("mp");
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
     return rtn;
   }
 
   public static int do_jm(int aid, int userid, int price)
   {
     int rtn = 1;
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       MyAuctionBean mab = PubLogic.getMyAuctionBean(aid, userid);
 
       int y_p = 0;
 
       if (mab != null)
       {
         y_p = mab.getCj_price();
         pstmt = con.prepareStatement(UPDATE_BID_PRICE);
         pstmt.setInt(1, price);
         pstmt.setInt(2, aid);
         pstmt.setInt(3, userid);
       }
       else
       {
         pstmt = con.prepareStatement(INSERT_BID);
         pstmt.setInt(1, aid);
         pstmt.setInt(2, userid);
         pstmt.setInt(3, price);
       }
       pstmt.executeUpdate();
       pstmt.close();
 
       TempLogic.userAddGold(userid, -(price - y_p), 8, 0, 0);
 
       pstmt = con.prepareStatement(UPDATE_AUCTION_PRICE);
       pstmt.setInt(1, price);
       pstmt.setInt(2, userid);
       pstmt.setInt(3, aid);
       pstmt.executeUpdate();
 
       rtn = 1;
     }
     catch (Exception e) {
       e.printStackTrace();
       rtn = -5;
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
     return rtn;
   }
 
   public static ArrayList<MyAuctionBean> getBidLog(int aid)
   {
     ArrayList list = new ArrayList();
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_BID_LOG_BY_ID);
       pstmt.setInt(1, aid);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         MyAuctionBean bean = new MyAuctionBean();
         bean.setCj_user(rs.getInt("user_id"));
         bean.setCj_price(rs.getInt("price"));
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
 
   public static ArrayList<MyAuctionBean> getMyAuction(int userid)
   {
     ArrayList list = new ArrayList();
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_MY_AUCTION_BY_UID);
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         MyAuctionBean bean = new MyAuctionBean();
         bean.setId(rs.getInt("id"));
         bean.setType(rs.getInt("type"));
         bean.setCortege_id(rs.getInt("cortege_id"));
 
         bean.setCj_date(rs.getTimestamp("creation_date"));
 
         bean.setCj_state(rs.getInt("state"));
         bean.setCj_price(rs.getInt("price"));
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
 
   public static void checkAuctionsState()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CHECK_AUCTION);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int aid = rs.getInt("id");
         int type = rs.getInt("type");
         int win_userid = rs.getInt("user_id");
         int top_price = rs.getInt("top_price");
 
         if (win_userid > 0)
         {
           int npc_id = 0;
 
           if (type == 1)
           {
             npc_id = getRndNPCByType(2);
           }
           else if (type == 2)
           {
             npc_id = getRndNPCByType(3);
           }
           else if (type == 3)
           {
             npc_id = getRndNPCByType(4);
           }
 
           if (npc_id == 0) return;
 
           int cid = CortegeLogic.insertCortegeByLevel(win_userid, npc_id, 0, 3);
 
           if (!updateAuctionsState(aid, 0, cid)) return;
 
           UserRole wur = User.loadUserRole(win_userid);
           CortegeBean cb = CortegeLogic.getCortegeByID(cid);
 
           updateBidState(aid, win_userid, 2);
 
           updateUserBid(aid, win_userid, top_price, cb.getName(), wur);
 
           String u_name = wur.getName();
 
           ChatLogic.sendWordChat(u_name + "于招贤馆成功以" + top_price + "金竟募获得历史仙宠" + cb.getName());
         }
         else
         {
           updateAuctionsState(aid, 0, 0);
         }
 
         createNew_Auction(type);
 
         PubLogic.clearAuctionBuf2(aid, type);
       }
     } catch (Exception e) {
       e.printStackTrace();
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
       }
       catch (Exception localException9)
       {
       }
     }
     finally
     {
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
       catch (Exception localException12)
       {
       }
     }
   }
 
   public static boolean updateAuctionsState(int aid, int state, int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_AUCTION);
       pstmt.setInt(1, state);
       pstmt.setInt(2, cid);
       pstmt.setInt(3, aid);
 
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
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
 
   public static void updateUserBid(int aid, int win_userid, int top_price, String c_name, UserRole wur)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_LOSE_BID_BY_ID);
       pstmt.setInt(1, aid);
       pstmt.setInt(2, win_userid);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int user_id = rs.getInt("user_id");
         int price = rs.getInt("price");
 
         updateBidState(aid, user_id, 0);
 
         TempLogic.userAddGold(user_id, price, 8, 0, 0);
 
         if (wur != null)
         {
           ChatLogic.addPrivateChat(1000, "系统", user_id, "", wur.getName() + "已" + top_price + "金胜出本次竟募,获得历史仙宠" + c_name);
         }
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
       }
       catch (Exception localException6)
       {
       }
     }
   }
 
   public static boolean updateBidState(int aid, int user_id, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(UPDATE_AUCTION_BID_STATE);
       pstmt.setInt(1, state);
       pstmt.setInt(2, aid);
       pstmt.setInt(3, user_id);
 
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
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
 
   public static void createNew_Auction(int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     int price = 0;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       switch (type) {
       case 1:
         price = 598;
         pstmt = con.prepareStatement(INSERT_NEW_AUCTION + "ADDDATE(now(), INTERVAL 1 month))");
         break;
       case 2:
         price = 58;
         pstmt = con.prepareStatement(INSERT_NEW_AUCTION + "ADDDATE(now(), INTERVAL 1 week))");
         break;
       default:
         price = 9;
         pstmt = con.prepareStatement(INSERT_NEW_AUCTION + "ADDDATE(now(), INTERVAL 1 day))");
       }
 
       pstmt.setInt(1, type);
       pstmt.setInt(2, price);
       pstmt.setInt(3, price);
 
       pstmt.executeUpdate();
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
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static int do_FJjinxiu(int user_id, int cid, int gid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(INSERT_FJ_JX);
       pstmt.setInt(1, cid);
       pstmt.setInt(2, user_id);
       pstmt.setInt(3, gid);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement(UPDATE_FJ_STATE_TO_JX);
       pstmt.setInt(1, cid);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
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
 
   public static int updateStateST(int user_id, int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     int followCortege = CortegeLogic.getPlayerFollowCortegeNum(user_id);
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(UPDATE_FJ_STATE_TO_ST);
       pstmt.setInt(1, followCortege < 10 ? 0 : 2);
       pstmt.setInt(2, cid);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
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
     return followCortege < 10 ? 0 : 2;
   }
 
   public static int setNew_NPC(int cid, int npc_id, int roletype, String name, int hp_ini, int mp_ini, int ap_ini, int sp_ini, int hp_p, int mp_p, int ap_p, int sp_p, int hp, int mp, float czl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(UPDATE_CORTEGE);
 
       pstmt.setInt(1, npc_id);
       pstmt.setInt(2, roletype);
       pstmt.setString(3, Tools.getString_gbk_to_iso(name));
 
       pstmt.setInt(4, hp_ini);
       pstmt.setInt(5, mp_ini);
       pstmt.setInt(6, ap_ini);
       pstmt.setInt(7, sp_ini);
       pstmt.setInt(8, hp_p);
       pstmt.setInt(9, mp_p);
       pstmt.setInt(10, ap_p);
       pstmt.setInt(11, sp_p);
       pstmt.setInt(12, hp);
       pstmt.setInt(13, mp);
       pstmt.setFloat(14, czl);
       pstmt.setFloat(15, czl);
       pstmt.setFloat(16, cid);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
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
 
   public static int do_FJCX(int cid, int hp, int mp)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(UPDATE_CORTEGE_CX);
 
       pstmt.setInt(1, hp);
       pstmt.setInt(2, mp);
 
       pstmt.setInt(3, cid);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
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
 
   public static int del_JXInfo(int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(DEL_FJ_JX);
       pstmt.setInt(1, cid);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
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
 
   public static int getJXFJ_gid(CortegeBean cortege)
   {
     int rtn = 0;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_JXFJ);
       pstmt.setInt(1, cortege.getId());
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         rtn = rs.getInt("gid");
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
     return rtn;
   }
 
   public static ArrayList<CortegeJxBean> getJXFJList(int user_id)
   {
     ArrayList list = new ArrayList();
 
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_JXFJ_LIST);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         CortegeJxBean bean = new CortegeJxBean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setRoleid(user_id);
         bean.setJx_date(rs.getTimestamp("creation_date"));
         bean.setGid(rs.getInt("gid"));
         bean.setLvl(rs.getInt("lvl"));
 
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.PubDAO
 * JD-Core Version:    0.6.2
 */