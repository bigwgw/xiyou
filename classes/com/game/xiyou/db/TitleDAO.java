 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.LibaoBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.SkillBean;
 import com.game.xiyou.bean.TitleBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.bean.YearBean;
 import com.game.xiyou.logic.AccomplishmentLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HistoryBean;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.TitleLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.VipLogic;
 import com.mag8.cache.engine.PermanentCache;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.math.BigDecimal;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Random;
 
 public class TitleDAO
 {
   public static String SELECT_TITLE_LIST_BY_USER = "select * from xiyou_user_title where user_id=? and status>0 order by creation_date desc";
   public static String SELECT_HISTORY_LIST_BY_USER = "select * from xiyou_user_history where user_id=?   order by id desc";
   public static String SELECT_TITLE_BY_USER_BY_ID = "select * from xiyou_user_title where user_id=? and title_id=? ";
   public static String SELECT_TITLE_NAME_BY_ID = "select name from xiyou_title where id=? ";
 
   public static String SELECT_TITLE_BY_ID = "select * from xiyou_title where id=?";
   public static String INSERT_USER_TITLE = "insert into xiyou_user_title(title_id,titlename,titletype,titlecatalog,status,user_id,creation_date) values(?,?,?,?,?,?,now())";
   public static String UPDATE_USER_TITLE = "update xiyou_user_role set title=?,titlename=? where id=?";
   public static String INSERT_USER_HISTORY = "insert into xiyou_user_history(user_id,type,descr,creation_date) values(?,?,?,now())";
   public static String UPDATE_USER_TITLE_STATUS = " update xiyou_user_title set status=? where status=? and user_id=?";
   public static String CHANGE_USER_TITLE_STATUS = " update xiyou_user_title set status=2 where title_id=? and user_id=?";
   public static String DEL_USER_TITLE = "delete from xiyou_user_title where user_id=? and title_id=?";
 
   public static String SELECT_USER_BROTHER_TITLE = "select * from xiyou_user_title where title_id=2000 and user_id=?";
   public static String SELECT_USER_MARRY_TITLE = "select * from xiyou_user_title where title_id=3000 and user_id=?";
   public static String UPDATE_USER_BROTHER_TITLE = " update xiyou_user_title set titlename=?,titletype=1,status=2 where title_id=2000 and user_id=?";
 
   public static String DELETE_USER_TITLE = " delete from xiyou_user_title where user_id=? and title_id=?";
   public static String SELECT_USER_REGILION_TITLE = "select * from xiyou_user_title where title_id=1000 and user_id=?";
   public static String UPDATE_USER_REGILION_TITLE = " update xiyou_user_title set titlename=? where title_id=1000 and user_id=?";
   public static String SELECT_SITE_LIST_BY_AREA = " select * from xiyou_site where area_id=? and type_id =2";
 
   public static String SELECT_CONNECT_SITE_LIST_BY_SITEID = " select xiyou_site_pos_connect.*,xiyou_site_pos.x,xiyou_site_pos.y from xiyou_site_pos_connect,xiyou_site_pos where  xiyou_site_pos_connect.b_pos_Id=xiyou_site_pos.id and  xiyou_site_pos_connect.b_site=? order by e_site";
 
   public static String CLEAR_PLAYER_TITLE = "delete from xiyou_user_title WHERE titlecatalog = ?";
 
   public static ArrayList<UserRole> getUserRateList(int type) { Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 1) {
         try {
           pstmt = con.prepareStatement("select id,name,lvl,roletype from xiyou_user_role where hyd > 30 and lvl >= 140 order by lvl desc,upgrade_date limit 0,200");
           rs = pstmt.executeQuery();
           while (rs.next()) {
             UserRole bean = new UserRole();
             bean.setId(rs.getInt(1));
             bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString(2)));
             bean.setLvl(rs.getInt(3));
             bean.setRoletype(rs.getInt(4));
             list.add(bean);
           }
         } catch (Exception localException1) {  }
 
         int last = 200 - list.size();
         if (last > 0) {
           pstmt = con.prepareStatement("select id,name,lvl,roletype from xiyou_user_role where hyd > 30 and lvl < 140 order by lvl desc,exp desc limit 0," + last);
           rs = pstmt.executeQuery();
           while (rs.next()) {
             UserRole bean = new UserRole();
             bean.setId(rs.getInt(1));
             bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString(2)));
             bean.setLvl(rs.getInt(3));
             bean.setRoletype(rs.getInt(4));
             list.add(bean);
           }
         }
       }
       if (type == 2) {
         pstmt = con.prepareStatement("select  id,name,gold,silver  from xiyou_user_role where hyd > 30 order by gold desc limit 0,200");
         rs = pstmt.executeQuery();
         while (rs.next()) {
           UserRole bean = new UserRole();
           bean.setId(rs.getInt(1));
           bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString(2)));
           bean.setGold(rs.getInt(3));
           bean.setSilver(rs.getInt(4));
           list.add(bean);
         }
       }
       if (type == 3)
       {
         pstmt = con.prepareStatement("select id,name,killnum from xiyou_user_role where killnum > 0  and  hyd > 30 order by killnum desc limit 0,200");
         rs = pstmt.executeQuery();
         while (rs.next()) {
           UserRole bean = new UserRole();
           bean.setId(rs.getInt(1));
           bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString(2)));
           bean.setKillnum(rs.getInt(3));
           list.add(bean);
         }
       }
       if (type == 4) {
         pstmt = con.prepareStatement("select xiyou_daxiao_record.user_id,xiyou_user_role.name,xiyou_user_title.titlename,xiyou_daxiao_record.weekrecord from xiyou_daxiao_record,xiyou_user_title,xiyou_user_role where xiyou_user_title.titlecatalog=5 and xiyou_daxiao_record.user_id=xiyou_user_title.user_id and xiyou_user_role.id=xiyou_daxiao_record.user_id and xiyou_user_title.status>0 and xiyou_user_role.hyd > 30  order by xiyou_daxiao_record.weekrecord desc limit 0,200");
         rs = pstmt.executeQuery();
         while (rs.next()) {
           UserRole bean = new UserRole();
           bean.setId(rs.getInt(1));
           bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString(2)));
           bean.setExploit(rs.getInt(4));
           bean.setOfficialname(Tools.getString_ISO_8859_1_to_gbk(rs.getString(3)));
           list.add(bean);
         }
       }
 
       if (type == 5) {
         pstmt = con.prepareStatement("select id,name,hyd,charm from xiyou_user_role where sex = 0 and hyd >30 order by charm desc,hyd desc limit 100");
         rs = pstmt.executeQuery();
         while (rs.next()) {
           UserRole bean = new UserRole();
           bean.setId(rs.getInt(1));
           bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString(2)));
           bean.setHyd(rs.getInt(3));
           bean.setCharm(rs.getInt(4));
           list.add(bean);
         }
       }
 
       if (type == 6) {
         pstmt = con.prepareStatement("SELECT id,`name`,lvl,roletype,sex,power FROM xiyou_user_role ORDER BY power DESC,lvl desc limit 1000");
         rs = pstmt.executeQuery();
         while (rs.next()) {
           UserRole bean = new UserRole();
           bean.setId(rs.getInt("id"));
           bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
           bean.setLvl(rs.getInt("lvl"));
           bean.setRoletype(rs.getInt("roletype"));
           bean.setSex(rs.getInt("sex"));
           bean.setPower(rs.getInt("power"));
           list.add(bean);
         }
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return null;
     } finally {
       try {
         rs.close();
       } catch (Exception localException5) {
       }
       try {
         pstmt.close();
       } catch (Exception localException6) {
       }
       try {
         con.close();
       }
       catch (Exception localException7) {
       }
     }
     return list; }
 
   public static ArrayList<UserRole> getUserRateListByLvl()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from xiyou_user_role where hyd > 30 order by exp desc limit 0,200");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserRole bean = new UserRole();
 
         bean.setId(rs.getInt("id"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setHeader(rs.getInt("header"));
         bean.setSex(rs.getInt("sex"));
         bean.setTitle(rs.getInt("title"));
         bean.setUserid(rs.getInt("user_id"));
         bean.setArm_id(rs.getInt("arm_id"));
         bean.setModeid(rs.getInt("modeid"));
         bean.setRoletype(rs.getInt("roletype"));
 
         list.add(bean);
       }
       pstmt.close();
       rs.close();
       if (list.size() == 0) {
         pstmt = con.prepareStatement("select * from xiyou_user_role order by exp desc limit 0,200");
         rs = pstmt.executeQuery();
         while (rs.next()) {
           UserRole bean = new UserRole();
 
           bean.setId(rs.getInt("id"));
           bean.setLvl(rs.getInt("lvl"));
           bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
           bean.setHeader(rs.getInt("header"));
           bean.setSex(rs.getInt("sex"));
           bean.setTitle(rs.getInt("title"));
           bean.setUserid(rs.getInt("user_id"));
           bean.setArm_id(rs.getInt("arm_id"));
           bean.setModeid(rs.getInt("modeid"));
           bean.setRoletype(rs.getInt("roletype"));
 
           list.add(bean);
         }
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
       }
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static void deletUserTitle(int user_id, int mate_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(DEL_USER_TITLE);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, mate_id);
       pstmt.executeQuery();
     }
     catch (Exception localException)
     {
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
         con.close(); } catch (Exception localException4) {
       }
     }
   }
 
   public static boolean increateUserTitleForBrother(int user_id, String title) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(UPDATE_USER_TITLE_STATUS);
       pstmt.setInt(1, 1);
       pstmt.setInt(2, 2);
       pstmt.setInt(3, user_id);
       pstmt.executeUpdate();
       pstmt = con.prepareStatement(SELECT_USER_BROTHER_TITLE);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         pstmt = con.prepareStatement(UPDATE_USER_BROTHER_TITLE);
         pstmt.setString(1, Tools.getString_gbk_to_iso(title));
         pstmt.setInt(2, user_id);
         pstmt.executeUpdate();
       } else {
         pstmt = con.prepareStatement(INSERT_USER_TITLE);
         pstmt.setInt(1, 2000);
         pstmt.setString(2, Tools.getString_gbk_to_iso(title));
         pstmt.setInt(3, 1);
         pstmt.setInt(4, 2000);
         pstmt.setInt(5, 2);
         pstmt.setInt(6, user_id);
         pstmt.executeUpdate();
       }
       pstmt = con.prepareStatement(UPDATE_USER_TITLE);
       pstmt.setInt(1, 1);
       pstmt.setString(2, Tools.getString_gbk_to_iso(title));
       pstmt.setInt(3, user_id);
       pstmt.executeUpdate();
 
       increateUserHistory(user_id, 1, "获得" + title + "称号");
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
       } catch (Exception localException4) {
       }
     }
     return true;
   }
   public static ArrayList<SiteBean> getSiteListByArea(int area_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_SITE_LIST_BY_AREA);
       pstmt.setInt(1, area_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SiteBean bean = new SiteBean();
         bean.setId(rs.getInt("id"));
         list.add(bean);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return list;
   }
 
   public static ArrayList<LibaoBean> getLibaoRate(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(
         "select xiyou_user_role.id,xiyou_user_role.name,xiyou_user_role.lvl from xiyou_user_role,xiyou_libao where xiyou_libao.role_id=xiyou_user_role.id order by  xiyou_user_role.lvl desc");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         LibaoBean bean = new LibaoBean();
         bean.setRoleid(rs.getInt(1));
         bean.setRolename(Tools.getString_ISO_8859_1_to_gbk(rs.getString(2)));
         bean.setLvl(rs.getInt(3));
         list.add(bean);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return list;
   }
 
   public static LibaoBean getUserLibao(int userid, int lvl) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     LibaoBean lb = new LibaoBean();
 
     label355: 
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_libao where role_id=" + userid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         lb.setRoleid(userid);
         lb.setType1(rs.getInt("type1"));
         lb.setType2(rs.getInt("type2"));
         lb.setType3(rs.getInt("type3"));
         lb.setType4(rs.getInt("type4"));
         lb.setType5(rs.getInt("type5"));
         lb.setType6(rs.getInt("type6"));
         lb.setType7(rs.getInt("type7"));
         lb.setType8(rs.getInt("type8"));
         pstmt = con.prepareStatement("select count(*) from xiyou_user_role,xiyou_libao where xiyou_libao.role_id=xiyou_user_role.id  and xiyou_user_role.lvl>" + lvl);
         rs = pstmt.executeQuery();
         if (rs.next()) {
           lb.setRate(rs.getInt(1) + 1); break label355;
         }
       }
       else {
         pstmt = con.prepareStatement("insert into  xiyou_libao(role_id) values(" + userid + ")");
         pstmt.executeUpdate();
         lb.setRoleid(userid);
       }
     } catch (Exception e)
     {
       e.printStackTrace();
       return null;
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
     return lb;
   }
 
   public static LibaoBean getUserYueBing(int userid, int lvl) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     LibaoBean lb = new LibaoBean();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_yuebing where  role_id=" + userid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         lb.setRoleid(userid);
         lb.setType1(rs.getInt("bonus1"));
         lb.setType2(rs.getInt("bonus2"));
         lb.setType3(rs.getInt("bonus3"));
         lb.setType4(rs.getInt("bonus4"));
       } else {
         pstmt = con.prepareStatement("insert into  xiyou_yuebing(role_id) values(" + userid + ")");
         pstmt.executeUpdate();
         lb.setRoleid(userid);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return lb;
   }
 
   public static String getUserYueBingBonus(int userid, int type, int lvl) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     LibaoBean lb = new LibaoBean();
     String str = new String();
     try {
       lb = getUserYueBing(userid, lvl);
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 1) {
         if (lvl < 50) {
           return "您还没有到50级,不能领取重阳糕哦!";
         }
         if (lb.getType1() == 1) {
           return "您已经领取过重阳糕了,祝您重阳节愉快!";
         }
         pstmt = con.prepareStatement("update  xiyou_yuebing set bonus1=1 where  role_id=" + userid);
         pstmt.executeUpdate();
         Goods_Logic.userAddGoods(userid, 273, 1, 86);
         str = "恭喜您领到一块重阳节重阳糕!食用后会增加100次战斗经验!祝您重阳节愉快";
       }
 
       if (type == 2) {
         if (lb.getType2() == 1) {
           return "您已经领取过枣泥重阳糕了,祝您重阳节愉快!";
         }
         if (SanGuoUtil.isTK())
           pstmt = con.prepareStatement(
             "select * from xiyou_pay  where state=1 and money>=3000 and money<=4000 and confirm_date>'2009-10-26' and confirm_date<'2009-10-27' and userid=" + 
             userid);
         else {
           pstmt = con.prepareStatement(
             "select * from xiyou_pay  where state=1 and money>=300 and money<=400 and confirm_date>'2009-10-26' and confirm_date<'2009-10-27' and userid=" + 
             userid);
         }
         rs = pstmt.executeQuery();
         if (rs.next()) {
           pstmt = con.prepareStatement("update  xiyou_yuebing set bonus2=1 where  role_id=" + userid);
           pstmt.executeUpdate();
           Goods_Logic.userAddGoods(userid, 274, 1, 86);
           str = "恭喜您领到一块重阳节枣泥重阳糕!食用后会增加1000次战斗经验!祝您重阳节愉快";
         } else {
           if (SanGuoUtil.isTK()) {
             return "您今天还没有一次性分配3000金砖,不能领取枣泥月饼哦";
           }
           return "您今天还没有充值30卡或者一次性分配300金砖,不能领取枣泥重阳糕哦";
         }
 
       }
 
       if (type == 3) {
         if (lb.getType3() == 1) {
           return "您已经领取过精品重阳糕了,祝您重阳节愉快!";
         }
         if (SanGuoUtil.isTK()) {
           pstmt = con.prepareStatement(
             "select * from xiyou_pay  where state=1 and money>=5000 and money<=6000 and confirm_date>'2009-10-26' and confirm_date<'2009-10-27' and userid=" + 
             userid);
         }
         else {
           pstmt = con.prepareStatement("select * from xiyou_pay  where state=1 and money>=500 and money<=600 and confirm_date>'2009-10-26' and confirm_date<'2009-10-27' and userid=" + 
             userid);
         }
         rs = pstmt.executeQuery();
         if (rs.next()) {
           pstmt = con.prepareStatement("update  xiyou_yuebing set bonus3=1 where  role_id=" + userid);
           pstmt.executeUpdate();
           Goods_Logic.userAddGoods(userid, 275, 1, 86);
           str = "恭喜您领到一块重阳节精品重阳糕!食用后会增加1000次战斗经验!祝您重阳节愉快";
         } else {
           if (SanGuoUtil.isTK()) {
             return "您今天还没有一次性分配5000金砖,不能领取枣泥月饼哦";
           }
           return "您今天还没有充值50卡或者一次性分配500金砖,不能领取精品重阳糕哦";
         }
       }
 
       if (type == 4) {
         if (lb.getType4() == 1) {
           return "您已经领取过贡品重阳糕了,祝您重阳节愉快!";
         }
         if (SanGuoUtil.isTK()) {
           pstmt = con.prepareStatement(
             "select * from xiyou_pay  where state=1 and money>=10000 and money<=12000 and confirm_date>'2009-10-26' and confirm_date<'2009-10-27' and userid=" + 
             userid);
         }
         else {
           pstmt = con.prepareStatement("select * from xiyou_pay  where state=1 and money>=1000 and money<=1200 and confirm_date>'2009-10-26' and confirm_date<'2009-10-27' and userid=" + 
             userid);
         }
         rs = pstmt.executeQuery();
         if (rs.next()) {
           pstmt = con.prepareStatement("update  xiyou_yuebing set bonus4=1 where  role_id=" + userid);
           pstmt.executeUpdate();
           Goods_Logic.userAddGoods(userid, 276, 1, 86);
           str = "恭喜您领到一块重阳节贡品重阳糕!食用后会增加1000次战斗经验!祝您重阳节愉快";
         } else {
           if (SanGuoUtil.isTK()) {
             return "您今天还没有一次性分配10000金砖,不能领取贡品重阳糕哦";
           }
           return "您今天还没有充值100卡或者一次性分配1000金砖,不能领取贡品重阳糕哦";
         }
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return null;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException25) {
       }
       try {
         con.close();
       }
       catch (Exception localException26)
       {
       }
     }
     try
     {
       pstmt.close();
     } catch (Exception localException27) {
     }
     try {
       con.close();
     }
     catch (Exception localException28) {
     }
     return str;
   }
 
   public static String useGuaGuaKa(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ResultSet rs2 = null;
     ResultSet rs3 = null;
 
     String str = new String();
     try {
       int rmb = 0;
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       MyGoodsBean mgb = Goods_Logic.getMyGoods(userid, 277);
       if (mgb != null)
         rmb = 30;
       mgb = Goods_Logic.getMyGoods(userid, 278);
       if (mgb != null)
         rmb = 50;
       mgb = Goods_Logic.getMyGoods(userid, 279);
       if (mgb != null)
         rmb = 100;
       if (rmb == 0) return "您还没有充值刮刮卡,赶快去城池里面去领取吧!";
 
       pstmt = con.prepareStatement("select * from xiyou_guaguaka where state=0 and now()>begin_time and now()<end_time");
       rs = pstmt.executeQuery();
       if (!rs.next()) {
         return "还没有到充值刮刮卡刮开时间哦,请晚上8点到8点半之间刮开,看哪个玩家的数字大,就可以获得同等面值的充值卡哦!";
       }
 
       pstmt = con.prepareStatement("select * from xiyou_guaguaka_item where id=" + rs.getInt("id") + " and role_id=" + userid);
       rs2 = pstmt.executeQuery();
       String str1;
       if (rs2.next()) {
         return "您的充值刮刮卡已经刮开,幸运数字是" + rs2.getInt("num") + ",请耐心等待活动结束,看哪个玩家的数字大,就可以获得同等面值的充值卡哦!";
       }
 
       int randnum = new Random().nextInt(100000) + 2000;
       pstmt = con.prepareStatement("insert into xiyou_guaguaka_item(id,role_id,rmb,num,creation_date) values(" + rs.getInt("id") + "," + userid + "," + rmb + "," + randnum + ",now())");
       pstmt.executeUpdate();
 
       pstmt = con.prepareStatement("select * from xiyou_guaguaka_item where id=" + rs.getInt("id") + " order by num desc");
       rs3 = pstmt.executeQuery();
       if ((rs3.next()) && 
         (rs3.getInt("role_id") == userid))
       {
         String user_name = RoleLogic.getRoleName(userid);
         ChatLogic.sendWordChat("恭喜" + user_name + "在今晚的充值刮刮卡活动中刮出幸运数字" + randnum + ",目前暂时领先!");
       }
 
       return "您的充值刮刮卡已经刮开,幸运数字是" + randnum + ",请耐心等待活动结束,看哪个玩家的数字大,就可以获得同等面值的充值卡哦!";
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return null;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException11) {
       }
       try {
         con.close(); } catch (Exception localException12) {
       }
     }
   }
 
   public static String getFirstBonus(int userid, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ResultSet rs2 = null;
     ResultSet rs3 = null;
 
     String str = new String();
     try {
       UserRole user = User.loadUserRole(userid);
       if (user.getLvl() < 30) {
         return "您还没到30级,不能领取本次活动的首次充值奖励哦!";
       }
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from xiyou_pay_bonus where type=" + type + " and roleid=" + userid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         if (type == 1) return "您已经领取了首次短信充值奖励了!";
         if (type == 2) return "您已经领取了首次30元充值奖励了!";
         if (type == 3) return "您已经领取了首次50充值奖励了!";
         if (type == 4) return "您已经领取了首次100充值奖励了!";
       }
 
       if (type == 1) {
         pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and (paytype=3 or money<100 and cid=601)  and confirm_date>'2009-11-09' and userid=" + userid);
         rs = pstmt.executeQuery();
         if (rs.next()) {
           pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and (paytype=3 or money<100 and cid=601)  and confirm_date<'2009-11-09' and userid=" + userid);
           rs2 = pstmt.executeQuery();
           if (rs2.next()) {
             return "您已经不是第一次充值短信和分配金砖了,不能领取首次短信充值奖励,请再试下其它奖励吧!";
           }
 
           Goods_Logic.userAddGoods(userid, 280, 1, 12);
           pstmt = con.prepareStatement("insert into xiyou_pay_bonus(payid,type,roleid,creation_date) values(" + rs.getInt("id") + "," + type + "," + userid + ",now())");
           pstmt.executeUpdate();
           return "恭喜您获得首次充值短信和分配金砖的一个红包奖励!";
         }
 
         return "您还没有再本次活动中充值短信或者分配金砖!";
       }
 
       if (type == 2) {
         pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and (rmb=30 or money>=300 and money<400 and cid=601)  and confirm_date>'2009-11-09' and userid=" + userid);
         rs = pstmt.executeQuery();
         if (rs.next()) {
           pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and (rmb=30 or money>=300 and money<400 and cid=601)  and confirm_date<'2009-11-09' and userid=" + userid);
           rs2 = pstmt.executeQuery();
           if (rs2.next()) {
             return "您已经不是第一次充值30元卡了,不能领取首次30元充值奖励,请再试下其它奖励吧!";
           }
 
           Goods_Logic.userAddGoods(userid, 280, 5, 12);
           pstmt = con.prepareStatement("insert into xiyou_pay_bonus(payid,type,roleid,creation_date) values(" + rs.getInt("id") + "," + type + "," + userid + ",now())");
           pstmt.executeUpdate();
           return "恭喜您获得首次30元充值的5个红包奖励!";
         }
 
         return "您还没有再本次活动中充值30元卡!";
       }
 
       if (type == 3) {
         pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and (rmb=50 or money>=500 and money<=600 and cid=601)  and confirm_date>'2009-11-09' and userid=" + userid);
         rs = pstmt.executeQuery();
         if (rs.next()) {
           pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and (rmb=50 or money>=500 and money<=600 and cid=601)  and confirm_date<'2009-11-09' and userid=" + userid);
           rs2 = pstmt.executeQuery();
           if (rs2.next()) {
             return "您已经不是第一次充值50元卡了,不能领取首次50元充值奖励,请再试下其它奖励吧!";
           }
           Goods_Logic.userAddGoods(userid, 280, 10, 12);
           pstmt = con.prepareStatement("insert into xiyou_pay_bonus(payid,type,roleid,creation_date) values(" + rs.getInt("id") + "," + type + "," + userid + ",now())");
           pstmt.executeUpdate();
           return "恭喜您获得首次50元充值的10个红包奖励!";
         }
 
         return "您还没有再本次活动中充值50元卡!";
       }
 
       if (type == 4) {
         pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and (rmb=100 or money>=1000 and money<=1200 and cid=601)  and confirm_date>'2009-11-09' and userid=" + userid);
         rs = pstmt.executeQuery();
         if (rs.next()) {
           pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and (rmb=100 or money>=1000 and money<=1200 and cid=601)  and confirm_date<'2009-11-09' and userid=" + userid);
           rs2 = pstmt.executeQuery();
           if (rs2.next()) {
             return "您已经不是第一次充值100元卡了,不能领取首次100元充值奖励,请再试下其它奖励吧!";
           }
           Goods_Logic.userAddGoods(userid, 280, 20, 12);
           pstmt = con.prepareStatement("insert into xiyou_pay_bonus(payid,type,roleid,creation_date) values(" + rs.getInt("id") + "," + type + "," + userid + ",now())");
           pstmt.executeUpdate();
           return "恭喜您获得首次100元充值的20个红包奖励!";
         }
 
         return "您还没有在本次活动中充值100元卡!";
       }
 
       return str;
     } catch (Exception e) {
       e.printStackTrace();
       return null;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException39) {
       }
       try {
         con.close(); } catch (Exception localException40) {
       }
     }
   }
 
   public static String getFirstBonus_TK(int userid, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ResultSet rs2 = null;
     ResultSet rs3 = null;
 
     String str = new String();
     try {
       UserRole user = User.loadUserRole(userid);
       if (user.getLvl() < 30) {
         return "您还没到30级,不能领取本次活动的首次充值奖励哦!";
       }
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from xiyou_pay_bonus where type=" + type + " and roleid=" + userid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         if (type == 1) return "您已经领取了首次分配金砖奖励了!";
         if (type == 2) return "您已经领取了首次分配3000金砖奖励了!";
         if (type == 3) return "您已经领取了首次分配5000金砖奖励了!";
         if (type == 4) return "您已经领取了首次分配9000金砖奖励了!";
       }
 
       if (type == 1) {
         pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and money<1000  and confirm_date>'2009-11-09' and userid=" + userid);
         rs = pstmt.executeQuery();
         if (rs.next()) {
           pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and money<1000 and confirm_date<'2009-11-09' and userid=" + userid);
           rs2 = pstmt.executeQuery();
           if (rs2.next()) {
             return "您已经不是第一次分配金砖了,请再试下其它奖励吧!";
           }
 
           Goods_Logic.userAddGoods(userid, 280, 1, 12);
           pstmt = con.prepareStatement("insert into xiyou_pay_bonus(payid,type,roleid,creation_date) values(" + rs.getInt("id") + "," + type + "," + userid + ",now())");
           pstmt.executeUpdate();
           return "恭喜您获得首次分配金砖奖励的一个红包奖励!";
         }
 
         return "您还没有在本次活动中首次分配金砖!";
       }
 
       if (type == 2) {
         pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and  money>=3000 and money<4000 and confirm_date>'2009-11-09' and userid=" + userid);
         rs = pstmt.executeQuery();
         if (rs.next()) {
           pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and  money>=3000 and money<4000   and confirm_date<'2009-11-09' and userid=" + userid);
           rs2 = pstmt.executeQuery();
           if (rs2.next()) {
             return "您已经不是第一次首次分配金砖3000奖励,请再试下其它奖励吧!";
           }
 
           Goods_Logic.userAddGoods(userid, 280, 5, 12);
           pstmt = con.prepareStatement("insert into xiyou_pay_bonus(payid,type,roleid,creation_date) values(" + rs.getInt("id") + "," + type + "," + userid + ",now())");
           pstmt.executeUpdate();
           return "恭喜您获得首次分配3000金砖的5个红包奖励!";
         }
 
         return "您还没有在本次活动中首次分配3000金砖!";
       }
 
       if (type == 3) {
         pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and  money>=5000 and money<=6000 and  confirm_date>'2009-11-09' and userid=" + userid);
         rs = pstmt.executeQuery();
         if (rs.next()) {
           pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and  money>=5000 and money<=6000   and confirm_date<'2009-11-09' and userid=" + userid);
           rs2 = pstmt.executeQuery();
           if (rs2.next()) {
             return "您已经不是第一次分配5000金砖了,请再试下其它奖励吧!";
           }
           Goods_Logic.userAddGoods(userid, 280, 10, 12);
           pstmt = con.prepareStatement("insert into xiyou_pay_bonus(payid,type,roleid,creation_date) values(" + rs.getInt("id") + "," + type + "," + userid + ",now())");
           pstmt.executeUpdate();
           return "恭喜您获得首次分配5000金砖的10个红包奖励!";
         }
 
         return "您还没有在本次活动中首次分配5000金砖!";
       }
 
       if (type == 4) {
         pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and  money>=9000  and confirm_date>'2009-11-09' and userid=" + userid);
         rs = pstmt.executeQuery();
         if (rs.next()) {
           pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and  money>=9000   and confirm_date<'2009-11-09' and userid=" + userid);
           rs2 = pstmt.executeQuery();
           if (rs2.next()) {
             return "您已经不是第一次分配9000金砖了,请再试下其它奖励吧!";
           }
           Goods_Logic.userAddGoods(userid, 280, 20, 12);
           pstmt = con.prepareStatement("insert into xiyou_pay_bonus(payid,type,roleid,creation_date) values(" + rs.getInt("id") + "," + type + "," + userid + ",now())");
           pstmt.executeUpdate();
           return "恭喜您获得首次分配9000金砖的20个红包奖励!";
         }
 
         return "您还没有在本次活动中首次分配9000金砖!";
       }
 
       return str;
     } catch (Exception e) {
       e.printStackTrace();
       return null;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException39) {
       }
       try {
         con.close();
       } catch (Exception localException40) {
       }
     }
   }
 
   public static String getPayBonus(int userid, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ResultSet rs2 = null;
     ResultSet rs3 = null;
 
     String str = new String();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 11) {
         pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and (rmb=30 or money>=300 and money<=360 and cid=601)  and confirm_date>'2009-11-09' and userid=" + userid + " and id not in (select payid from xiyou_pay_bonus where type>10 and roleid=" + userid + ")");
         rs = pstmt.executeQuery();
         if (rs.next()) {
           Goods_Logic.userAddGoods(userid, 281, 1, 12);
           pstmt = con.prepareStatement("insert into xiyou_pay_bonus(payid,type,roleid,creation_date) values(" + rs.getInt("id") + "," + type + "," + userid + ",now())");
           pstmt.executeUpdate();
           return "恭喜您获得30元充值的1个幸运奖券奖励!中奖率100%，多充多得，多抽多得，惊喜大奖等着您啊！";
         }
 
         return "您还没有在本次活动中充值30元卡!不能获得1个幸运奖券奖励!幸运奖券中奖率100%，多充多得，多抽多得，惊喜大奖等着您啊！";
       }
 
       if (type == 12) {
         pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and (rmb=50 or money>=500 and money<=600 and cid=601)  and confirm_date>'2009-11-09' and userid=" + userid + " and id not in (select payid from xiyou_pay_bonus where type>10 and roleid=" + userid + ")");
         rs = pstmt.executeQuery();
         if (rs.next()) {
           Goods_Logic.userAddGoods(userid, 281, 2, 12);
           pstmt = con.prepareStatement("insert into xiyou_pay_bonus(payid,type,roleid,creation_date) values(" + rs.getInt("id") + "," + type + "," + userid + ",now())");
           pstmt.executeUpdate();
           return "恭喜您获得50元充值的2个幸运奖券奖励!中奖率100%，多充多得，多抽多得，惊喜大奖等着您啊！";
         }
 
         return "您还没有在本次活动中充值50元卡!不能获得2个幸运奖券奖励!幸运奖券中奖率100%，多充多得，多抽多得，惊喜大奖等着您啊！";
       }
 
       if (type == 13) {
         pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and (rmb=100 or money>=1000 and money<=1200 and cid=601)  and confirm_date>'2009-11-09' and userid=" + userid + 
           " and id not in (select payid from xiyou_pay_bonus where type>10 and roleid=" + userid + ")");
         rs = pstmt.executeQuery();
         if (rs.next()) {
           Goods_Logic.userAddGoods(userid, 281, 5, 12);
           pstmt = con.prepareStatement("insert into xiyou_pay_bonus(payid,type,roleid,creation_date) values(" + rs.getInt("id") + "," + type + "," + userid + ",now())");
           pstmt.executeUpdate();
           return "恭喜您获得100元充值的5个幸运奖券奖励!中奖率100%，多充多得，多抽多得，惊喜大奖等着您啊！";
         }
         return "您还没有在本次活动中充100元卡!不能获得5个幸运奖券奖励!幸运奖券中奖率100%，多充多得，多抽多得，惊喜大奖等着您啊！";
       }
 
       return str;
     } catch (Exception e) {
       e.printStackTrace();
       return null;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException17) {
       }
       try {
         con.close(); } catch (Exception localException18) {
       }
     }
   }
 
   public static String getPayBonus_TK(int userid, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ResultSet rs2 = null;
     ResultSet rs3 = null;
 
     String str = new String();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (type == 11) {
         pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and money>=3000 and money<=3600  and confirm_date>'2009-11-09' and userid=" + userid + " and id not in (select payid from xiyou_pay_bonus where type>10 and roleid=" + userid + ")");
         rs = pstmt.executeQuery();
         if (rs.next()) {
           Goods_Logic.userAddGoods(userid, 281, 1, 12);
           pstmt = con.prepareStatement("insert into xiyou_pay_bonus(payid,type,roleid,creation_date) values(" + rs.getInt("id") + "," + type + "," + userid + ",now())");
           pstmt.executeUpdate();
           return "恭喜您获得30元充值的1个幸运奖券奖励!中奖率100%，多充多得，多抽多得，惊喜大奖等着您啊！";
         }
 
         return "您还没有在本次活动中充值30元卡!不能获得1个幸运奖券奖励!幸运奖券中奖率100%，多充多得，多抽多得，惊喜大奖等着您啊！";
       }
 
       if (type == 12) {
         pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and  money>=5000 and money<=6000  and confirm_date>'2009-11-09' and userid=" + userid + " and id not in (select payid from xiyou_pay_bonus where type>10 and roleid=" + userid + ")");
         rs = pstmt.executeQuery();
         if (rs.next()) {
           Goods_Logic.userAddGoods(userid, 281, 2, 12);
           pstmt = con.prepareStatement("insert into xiyou_pay_bonus(payid,type,roleid,creation_date) values(" + rs.getInt("id") + "," + type + "," + userid + ",now())");
           pstmt.executeUpdate();
           return "恭喜您获得50元充值的2个幸运奖券奖励!中奖率100%，多充多得，多抽多得，惊喜大奖等着您啊！";
         }
 
         return "您还没有在本次活动中充值50元卡!不能获得2个幸运奖券奖励!幸运奖券中奖率100%，多充多得，多抽多得，惊喜大奖等着您啊！";
       }
 
       if (type == 13) {
         pstmt = con.prepareStatement("select * from xiyou_pay where state=1 and  money>=9000   and confirm_date>'2009-11-09' and userid=" + userid + 
           " and id not in (select payid from xiyou_pay_bonus where type>10 and roleid=" + userid + ")");
         rs = pstmt.executeQuery();
         if (rs.next()) {
           Goods_Logic.userAddGoods(userid, 281, 5, 12);
           pstmt = con.prepareStatement("insert into xiyou_pay_bonus(payid,type,roleid,creation_date) values(" + rs.getInt("id") + "," + type + "," + userid + ",now())");
           pstmt.executeUpdate();
           return "恭喜您获得100元充值的5个幸运奖券奖励!中奖率100%，多充多得，多抽多得，惊喜大奖等着您啊！";
         }
         return "您还没有在本次活动中充100元卡!不能获得5个幸运奖券奖励!幸运奖券中奖率100%，多充多得，多抽多得，惊喜大奖等着您啊！";
       }
 
       return str;
     } catch (Exception e) {
       e.printStackTrace();
       return null;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException17) {
       }
       try {
         con.close();
       } catch (Exception localException18) {
       }
     }
   }
 
   public static int updateGuaGuaKa() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ResultSet rs2 = null;
     ResultSet rs3 = null;
 
     String str = new String();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from xiyou_guaguaka where state=0 and now()>end_time");
       rs = pstmt.executeQuery();
       if (rs.next()) {
         pstmt = con.prepareStatement("select * from xiyou_guaguaka_item where id=" + rs.getInt("id") + " order by num desc");
         rs2 = pstmt.executeQuery();
         if (rs2.next()) {
           int winuserid = rs2.getInt("role_id");
           UserRole user = User.loadUserRole(winuserid);
           ChatLogic.sendWordChat("恭喜" + user.getName() + "在今晚的充值刮刮卡活动中刮出最大幸运数字" + rs2.getInt("num") + ",获得" + rs2.getInt("rmb") + "元充值卡一张!");
           pstmt = con.prepareStatement("update xiyou_guaguaka set state=1,bonus=" + rs2.getInt("rmb") + ",role_id=" + winuserid + " where id=" + rs.getInt("id"));
           pstmt.executeUpdate();
           if (rs2.getInt("rmb") == 30) {
             ChatLogic.addSystemMessage(winuserid, "恭喜您获得30元充值卡大奖，您可以联系客服兑换价值50元的金砖或者领取30元充值卡一张");
           }
           if (rs2.getInt("rmb") == 50) {
             ChatLogic.addSystemMessage(winuserid, "恭喜您获得50元充值卡大奖，您可以联系客服兑换价值80元的金砖或者领取50元充值卡一张");
           }
           if (rs2.getInt("rmb") == 100) {
             ChatLogic.addSystemMessage(winuserid, "恭喜您获得100元充值卡大奖，您可以联系客服兑换价值150元的金砖或者领取100元充值卡一张");
           }
 
           Calendar footcal = Calendar.getInstance();
           SimpleDateFormat footformatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
           footcal.add(10, 24);
           String nextstarttime = footformatter.format(footcal.getTime());
           String nextendtime = footformatter.format(footcal.getTime());
           nextstarttime = nextstarttime.substring(0, 10) + " 20:00:00";
           nextendtime = nextendtime.substring(0, 10) + " 20:30:00";
           pstmt = con.prepareStatement("insert into xiyou_guaguaka(begin_time,end_time) values('" + nextstarttime + "','" + nextendtime + "')");
           pstmt.executeUpdate();
         }
 
       }
 
     }
     catch (Exception e)
     {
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
   public static int deleteGuaGuaKa() {
     Connection con = null;
     PreparedStatement pstmt = null;
 
     String str = new String();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("delete from  xiyou_user_goods where goodsid in (277,278,279)");
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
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
   public static String getLibaoBonus(int userid, int lvl, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String str = new String();
     try {
       LibaoBean lb = getUserLibao(userid, lvl);
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (type == 1) {
         if (lvl < 10)
           return "您还没到10级,不能领取这个级别的奖励"; if (lb.getType1() != 1);
       }do {
         do { do { do { do { do { do { return "这个级别的奖励您已经领取过了";
                     pstmt = con.prepareStatement("update xiyou_libao set type1=1 where role_id=" + userid);
                     str = "成功领取了2个强体丹!";
                     Goods_Logic.userAddGoods(userid, 151, 2, 81);
 
                     if (type != 2) break;
                     if (lvl < 15)
                       return "您还没到15级,不能领取这个级别的奖励"; }
                   while (lb.getType2() == 1);
 
                   pstmt = con.prepareStatement("update xiyou_libao set type2=1 where role_id=" + userid);
                   str = "成功领取了5个强体丹!";
                   Goods_Logic.userAddGoods(userid, 151, 5, 81);
 
                   if (type != 3) break;
                   if (lvl < 20)
                     return "您还没到20级,不能领取这个级别的奖励"; }
                 while (lb.getType3() == 1);
 
                 pstmt = con.prepareStatement("update xiyou_libao set type3=1 where role_id=" + userid);
                 str = "成功领取了3个将军令!";
                 Goods_Logic.userAddGoods(userid, 153, 3, 81);
 
                 if (type != 4) break;
                 if (lvl < 25)
                   return "您还没到25级,不能领取这个级别的奖励"; }
               while (lb.getType4() == 1);
 
               pstmt = con.prepareStatement("update xiyou_libao set type4=1 where role_id=" + userid);
               str = "成功领取了1个大将军令!";
               Goods_Logic.userAddGoods(userid, 272, 1, 81);
 
               if (type != 5) break;
               if (lvl < 30)
                 return "您还没到30级,不能领取这个级别的奖励"; }
             while (lb.getType5() == 1);
 
             pstmt = con.prepareStatement("update xiyou_libao set type5=1 where role_id=" + userid);
             str = "成功领取了白银10万两!";
             TempLogic.userAddMoney(userid, 100000, 81, 1, 1);
 
             if (type != 6) break;
             if (lvl < 40)
               return "您还没到40级,不能领取这个级别的奖励"; }
           while (lb.getType6() == 1);
 
           pstmt = con.prepareStatement("update xiyou_libao set type6=1 where role_id=" + userid);
           str = "成功领取了价值10元的1个易容装!";
           Goods_Logic.userAddGoods(userid, 127, 1, 81);
 
           if (type != 7) break;
           if (lvl < 50)
             return "您还没到50级,不能领取这个级别的奖励"; }
         while (lb.getType7() == 1);
 
         pstmt = con.prepareStatement("update xiyou_libao set type7=1 where role_id=" + userid);
         str = "成功领取了价值30元的200金砖和高级新法书10本!";
         TempLogic.userAddGold(userid, 200, 81, 1, 1);
         Goods_Logic.userAddGoods(userid, 148, 10, 81);
 
         if (type != 8) break;
         if (lvl < 60)
           return "您还没到60级,不能领取这个级别的奖励"; 
       }
       while (lb.getType8() == 1);
 
       pstmt = con.prepareStatement("update xiyou_libao set type8=1 where role_id=" + userid);
       str = "成功领取了价值60元的500金砖和五级技能书10本!";
       TempLogic.userAddGold(userid, 500, 81, 1, 1);
       Goods_Logic.userAddGoods(userid, 135, 10, 81);
 
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException21) {
       }
       try {
         con.close();
       }
       catch (Exception localException22)
       {
       }
     }
     try
     {
       pstmt.close();
     } catch (Exception localException23) {
     }
     try {
       con.close();
     }
     catch (Exception localException24) {
     }
     return str;
   }
 
   public static String getTitleYear(int titleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String year = new String();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_year_role where  titleid=" + titleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         year = rs.getString("year");
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return null;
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
     return year;
   }
   public static TitleBean getUserTitleByCatalog(int userid, int catalog_id) {
     TitleBean tb = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_user_title where status>0 and user_id=" + userid + " and titlecatalog=" + catalog_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         tb = new TitleBean();
         tb.setId(rs.getInt("title_id"));
         tb.setTitlename(Tools.getString_ISO_8859_1_to_gbk(rs.getString("titlename")));
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return tb;
   }
 
   public static YearBean getUserYear(int userid)
   {
     YearBean yb = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_year_role where role_id=" + userid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         yb = new YearBean();
         yb.setYear(rs.getInt("year"));
         yb.setRole_id(rs.getInt("role_id"));
         yb.setFight(rs.getInt("fight"));
         yb.setOnline(rs.getInt("online"));
         yb.setWabao(rs.getInt("wabao"));
         yb.setQiaobao(rs.getInt("qiaobao"));
         yb.setHuodong(rs.getInt("huodong"));
         TitleBean tb = getUserTitleByCatalog(userid, 1);
 
         if (tb != null)
           yb.setName(tb.getTitlename());
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return yb;
   }
 
   public static YearBean getUserYear1(int userid)
   {
     YearBean yb = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_year_role where role_id=" + userid);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         yb = new YearBean();
         yb.setYear(rs.getInt("year"));
         yb.setRole_id(rs.getInt("role_id"));
         yb.setFight(rs.getInt("fight"));
         yb.setOnline(rs.getInt("online"));
         yb.setWabao(rs.getInt("wabao"));
         yb.setQiaobao(rs.getInt("qiaobao"));
         yb.setHuodong(rs.getInt("huodong"));
         TitleBean localTitleBean = getUserTitleByCatalog(userid, 1);
       }
     } catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return yb;
   }
 
   public static ArrayList<YearBean> getUserYearList() {
     YearBean yb = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select a.year,a.role_id,b.name,b.roletype from xiyou_year_role as a,xiyou_user_role as b where a.role_id=b.id order by year desc limit 0,200");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         yb = new YearBean();
         yb.setYear(rs.getInt("year"));
         yb.setRole_id(rs.getInt("role_id"));
         yb.setRoletype(rs.getInt("roletype"));
         yb.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         list.add(yb);
       }
     } catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return list;
   }
 
   public static void clearUserYear() {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_year_role set online=0,fight=0,wabao=0,qiaobao=0,huodong=0,xiandan=0");
       pstmt.executeUpdate();
     } catch (Exception e) {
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
       } catch (Exception localException4) {
       }
     }
   }
 
   public static void createUserYear(int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_year_role(role_id) values(" + role_id + ")");
       pstmt.executeUpdate();
     } catch (Exception e) {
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
   }
 
   public static ArrayList<TitleBean> getUserTitleList(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_TITLE_LIST_BY_USER);
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         TitleBean bean = new TitleBean();
         bean.setUser_id(rs.getInt("user_id"));
         bean.setId(rs.getInt("title_id"));
         bean.setTitlename(Tools.getString_ISO_8859_1_to_gbk(rs.getString("titlename")));
         bean.setStatus(rs.getInt("status"));
         bean.setTitletype(rs.getInt("titletype"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setTitlecatalog(rs.getInt("titlecatalog"));
         list.add(bean);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return list;
   }
 
   public static boolean haveTitle(int userid, int title_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_TITLE_BY_USER_BY_ID);
       pstmt.setInt(1, userid);
       pstmt.setInt(2, title_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         return true;
       }
       return false;
     }
     catch (Exception e) {
       e.printStackTrace();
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
     }
   }
 
   public static String getTitleName(int title_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String str = new String();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_TITLE_NAME_BY_ID);
       pstmt.setInt(1, title_id);
       rs = pstmt.executeQuery();
       if (rs.next())
         str = Tools.getString_ISO_8859_1_to_gbk(rs.getString("name"));
     }
     catch (Exception e)
     {
       e.printStackTrace();
       String str1 = str; return str1;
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
     return str;
   }
 
   public static ArrayList<HistoryBean> getUserHistoryList(int userid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_HISTORY_LIST_BY_USER);
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         HistoryBean bean = new HistoryBean();
         bean.setId(rs.getInt("id"));
         bean.setType(rs.getInt("type"));
         bean.setCreation_date(rs.getString("creation_date"));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         list.add(bean);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return list;
   }
 
   public static boolean increateUserTitle(int user_id, int title_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_TITLE_BY_ID);
       pstmt.setInt(1, title_id);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         pstmt = con.prepareStatement(UPDATE_USER_TITLE_STATUS);
         pstmt.setInt(1, 1);
         pstmt.setInt(2, 2);
         pstmt.setInt(3, user_id);
         pstmt.executeUpdate();
 
         pstmt = con.prepareStatement(INSERT_USER_TITLE);
         pstmt.setInt(1, title_id);
         pstmt.setString(2, rs.getString("name"));
         pstmt.setInt(3, rs.getInt("type"));
         pstmt.setInt(4, rs.getInt("catalog_id"));
         pstmt.setInt(5, 2);
         pstmt.setInt(6, user_id);
         pstmt.executeUpdate();
         if (rs.getInt("catalog_id") < 100) {
           pstmt = con.prepareStatement("update xiyou_user_title set status=0 where user_id=" + user_id + " and title_id < " + title_id + " and titlecatalog=" + rs.getInt("catalog_id"));
           pstmt.executeUpdate();
         }
         pstmt = con.prepareStatement(UPDATE_USER_TITLE);
         pstmt.setInt(1, rs.getInt("type"));
         pstmt.setString(2, rs.getString("name"));
         pstmt.setInt(3, user_id);
         pstmt.executeUpdate();
 
         increateUserHistory(user_id, 1, "获得" + Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")) + "称号");
       }
     }
     catch (Exception e)
     {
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
 
   public static boolean deleteUserTitleForReligion(int user_id, int title_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(DELETE_USER_TITLE);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, title_id);
       pstmt.executeUpdate();
 
       pstmt = con.prepareStatement(UPDATE_USER_TITLE);
       pstmt.setInt(1, 1);
       pstmt.setString(2, "");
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
 
   public static boolean changeUserTitle(int user_id, int title_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(UPDATE_USER_TITLE_STATUS);
       pstmt.setInt(1, 1);
       pstmt.setInt(2, 2);
       pstmt.setInt(3, user_id);
       pstmt.executeUpdate();
       pstmt = con.prepareStatement(CHANGE_USER_TITLE_STATUS);
       pstmt.setInt(1, title_id);
       pstmt.setInt(2, user_id);
       pstmt.executeUpdate();
       pstmt = con.prepareStatement("select titletype,titlename from xiyou_user_title where user_id=" + user_id + " and title_id=" + title_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         pstmt = con.prepareStatement(UPDATE_USER_TITLE);
         pstmt.setInt(1, rs.getInt(1));
         pstmt.setString(2, rs.getString(2));
         pstmt.setInt(3, user_id);
         pstmt.executeUpdate();
       }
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
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean addUserYear(int role_id, int type, int year)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     String sql = new String();
     VipRoleInfo vip = VipLogic.getUserVipInfo(role_id);
     if (vip != null) {
       if (vip.getLevel() == 6) {
         year = SanGuoUtil.floatToint(year * 1.2F);
       }
       if (vip.getLevel() == 7) {
         year = SanGuoUtil.floatToint(year * 1.4F);
       }
       if (vip.getLevel() == 8) {
         year = SanGuoUtil.floatToint(year * 1.6F);
       }
     }
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from xiyou_year_role where role_id=" + role_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         int sumyear = rs.getInt("year");
         if (type == 1) if (rs.getInt("online") + year <= 8); do {
           do { do { do { do { return false;
                   sql = "update xiyou_year_role set online=online+" + year + ",year=year+" + year + " where role_id=" + role_id;
                   sumyear += year;
 
                   if (type != 2) break; }
                 while (rs.getInt("fight") == -1);
                 sql = "update xiyou_year_role set year=year+" + year + " where role_id=" + role_id;
                 sumyear += year;
 
                 if (type != 3) break; }
               while (rs.getInt("wabao") == 1);
               sql = "update xiyou_year_role set wabao=1,year=year+" + year + " where role_id=" + role_id;
               sumyear += year;
 
               if (type != 4) break; }
             while (rs.getInt("qiaobao") == 1);
             sql = "update xiyou_year_role set qiaobao=1,year=year+" + year + " where role_id=" + role_id;
             sumyear += year;
 
             if (type != 5) break; }
           while (rs.getInt("huodong") == 1);
           sql = "update xiyou_year_role set huodong=1,year=year+" + year + " where role_id=" + role_id;
           sumyear += year;
 
           if (type != 6) break; 
         }while (rs.getInt("xiandan") == 10);
         sql = "update xiyou_year_role set xiandan=10,year=year+" + year + " where role_id=" + role_id;
         sumyear += year;
 
         if (type == 7) {
           sql = "update xiyou_year_role set year=year+100 where role_id=" + role_id;
           sumyear += year;
         }
         pstmt = con.prepareStatement(sql);
         pstmt.executeUpdate();
         TitleLogic.checkUserYear(role_id, sumyear);
         if (type == 1) {
           PermanentCache.getInstance().terminateCacheObject("getUserYear|" + role_id);
         }
         if (year > 0)
           AccomplishmentLogic.updateAccomplishment(role_id, 31, 0, 0);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return false;
     } finally {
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
     return true;
   }
 
   public static boolean emptyUserTitle(int user_id, int title_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(UPDATE_USER_TITLE_STATUS);
       pstmt.setInt(1, 1);
       pstmt.setInt(2, 2);
       pstmt.setInt(3, user_id);
       pstmt.executeUpdate();
       pstmt = con.prepareStatement(UPDATE_USER_TITLE);
       pstmt.setInt(1, 1);
       pstmt.setString(2, "");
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
 
   public static boolean increateUserTitleForReligion(int user_id, String title)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(UPDATE_USER_TITLE_STATUS);
       pstmt.setInt(1, 1);
       pstmt.setInt(2, 2);
       pstmt.setInt(3, user_id);
       pstmt.executeUpdate();
       pstmt = con.prepareStatement(SELECT_USER_REGILION_TITLE);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         pstmt = con.prepareStatement(UPDATE_USER_REGILION_TITLE);
         pstmt.setString(1, Tools.getString_gbk_to_iso(title));
         pstmt.setInt(2, user_id);
         pstmt.executeUpdate();
       } else {
         pstmt = con.prepareStatement(INSERT_USER_TITLE);
         pstmt.setInt(1, 1000);
         pstmt.setString(2, Tools.getString_gbk_to_iso(title));
         pstmt.setInt(3, 2);
         pstmt.setInt(4, 1000);
         pstmt.setInt(5, 2);
         pstmt.setInt(6, user_id);
         pstmt.executeUpdate();
       }
       pstmt = con.prepareStatement(UPDATE_USER_TITLE);
       pstmt.setInt(1, 2);
       pstmt.setString(2, Tools.getString_gbk_to_iso(title));
       pstmt.setInt(3, user_id);
       pstmt.executeUpdate();
 
       increateUserHistory(user_id, 1, "获得" + title + "称号");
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
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean increateUserTitleForReligionNormal(int user_id, String title) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(UPDATE_USER_TITLE_STATUS);
       pstmt.setInt(1, 1);
       pstmt.setInt(2, 2);
       pstmt.setInt(3, user_id);
       pstmt.executeUpdate();
       pstmt = con.prepareStatement(SELECT_USER_REGILION_TITLE);
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         pstmt = con.prepareStatement(UPDATE_USER_REGILION_TITLE);
         pstmt.setString(1, Tools.getString_gbk_to_iso(title));
         pstmt.setInt(2, user_id);
         pstmt.executeUpdate();
       } else {
         pstmt = con.prepareStatement(INSERT_USER_TITLE);
         pstmt.setInt(1, 1000);
         pstmt.setString(2, Tools.getString_gbk_to_iso(title));
         pstmt.setInt(3, 1);
         pstmt.setInt(4, 1000);
         pstmt.setInt(5, 2);
         pstmt.setInt(6, user_id);
         pstmt.executeUpdate();
       }
       pstmt = con.prepareStatement(UPDATE_USER_TITLE);
       pstmt.setInt(1, 1);
       pstmt.setString(2, Tools.getString_gbk_to_iso(title));
       pstmt.setInt(3, user_id);
       pstmt.executeUpdate();
 
       increateUserHistory(user_id, 1, "获得" + title + "称号");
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
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static boolean increateUserHistory(int user_id, int type, String history) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(INSERT_USER_HISTORY);
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, type);
       pstmt.setString(3, Tools.getString_gbk_to_iso(history));
       pstmt.executeUpdate();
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
       } catch (Exception localException4) {
       }
     }
     return true;
   }
 
   public static TitleBean getUserRate(int user_id, UserRole role) {
     Connection con = null;
     PreparedStatement pstmt = null;
     TitleBean tb = new TitleBean();
     tb.setUser_id(user_id);
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       UserRole ub = User.loadUserRole(user_id);
 
       ArrayList list = TitleLogic.getUserRateList(1);
       int lvl_r = 0;
       int tmp = 0;
       for (UserRole ur : list)
       {
         tmp++;
         if (ur.getId() == user_id)
         {
           lvl_r = tmp;
         }
       }
 
       if (lvl_r == 0)
       {
         lvl_r = TitleLogic.getRateByLvl(role.getLvl());
       }
 
       tb.setLevelrate(lvl_r);
 
       list = TitleLogic.getUserRateList(2);
       int cf_r = 0;
       tmp = 0;
       for (UserRole ur : list)
       {
         tmp++;
         if (ur.getId() == user_id)
         {
           cf_r = tmp;
         }
       }
 
       if (cf_r == 0)
       {
         cf_r = TitleLogic.getRateByCF_W((ub.getGold() + ub.getSilver() / 1000) / 200);
       }
 
       tb.setMoneyrate(cf_r);
 
       pstmt = con.prepareStatement("select exploit from xiyou_official_info where user_id=" + user_id);
       rs = pstmt.executeQuery();
       int exploit = 0;
       if (rs.next()) {
         exploit = rs.getInt("exploit");
       }
       pstmt = con.prepareStatement("select count(1)  from xiyou_official_info,xiyou_official_type,xiyou_user_role where xiyou_official_info.user_id=xiyou_user_role.id and xiyou_official_info.official=xiyou_official_type.id and xiyou_official_info.exploit>" + 
         exploit);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         tb.setOfficialrate(rs.getInt(1) + 1);
         tb.setStatus(exploit);
       }
 
       pstmt = con.prepareStatement("select weekrecord from xiyou_daxiao_record where user_id=" + user_id);
       int myrecord = 0;
       rs = pstmt.executeQuery();
       if (rs.next()) {
         myrecord = rs.getInt("weekrecord");
       }
       pstmt = con.prepareStatement("select count(1)  from xiyou_daxiao_record where weekrecord>" + myrecord);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         tb.setGamblerate(rs.getInt(1) + 1);
         tb.setTitletype(myrecord);
       }
 
       list = TitleLogic.getUserRateList(5);
       int charm_r = 0;
       tmp = 0;
       for (UserRole ur : list)
       {
         tmp++;
         if (ur.getId() == user_id)
         {
           charm_r = tmp;
         }
       }
 
       if (charm_r == 0)
       {
         charm_r = TitleLogic.getRateByHyd_sex0(role.getHyd());
       }
 
       tb.setHydrate(charm_r);
 
       list = TitleLogic.getUserRateList(6);
       int power_r = 0;
       tmp = 0;
       for (UserRole ur : list)
       {
         tmp++;
         if (ur.getId() == user_id)
         {
           power_r = tmp;
           break;
         }
       }
 
       tb.setPowerrate(power_r);
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return null;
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
     return tb;
   }
 
   public static TitleBean getUserYearRate(int user_id, YearBean year)
   {
     TitleBean tb = new TitleBean();
     tb.setUser_id(user_id);
     try
     {
       ArrayList list = TitleLogic.getUserYearList();
       int lvl_r = 0;
       int tmp = 0;
       for (YearBean ye : list)
       {
         tmp++;
         if (ye.getRole_id() == user_id)
         {
           lvl_r = tmp;
         }
       }
 
       if (lvl_r == 0)
       {
         lvl_r = TitleLogic.getRateByYear(year.getYear());
       }
 
       tb.setLevelrate(lvl_r);
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return null;
     }
 
     return tb;
   }
 
   public static ArrayList<SiteBean> getSiteConectBySiteid(int site_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(SELECT_CONNECT_SITE_LIST_BY_SITEID);
       pstmt.setInt(1, site_id);
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SiteBean bean = new SiteBean();
         bean.setId(rs.getInt("b_site"));
         bean.setArea_id(rs.getInt("e_site"));
         bean.setX(rs.getInt("x"));
         bean.setY(rs.getInt("y"));
         list.add(bean);
       }
       return list;
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
     } finally {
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
 
   public static Integer getUserLvlRate(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Integer lvl_r = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       UserRole ub = User.loadUserRole(user_id);
       pstmt = con.prepareStatement("select count(*) from xiyou_user_role  where exp>" + ub.getExp());
       rs = pstmt.executeQuery();
       if (rs.next())
         lvl_r = new Integer(rs.getInt(1) + 1);
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return lvl_r;
   }
 
   public static Integer getRateByLvl(int lvl) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Integer lvl_r = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(1) from xiyou_user_role  where lvl>" + lvl);
       rs = pstmt.executeQuery();
       if (rs.next())
         lvl_r = new Integer(rs.getInt(1) + 1);
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return lvl_r;
   }
 
   public static Integer getRateByYear(int year) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Integer lvl_r = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(1) from xiyou_year_role  where year>" + year);
       rs = pstmt.executeQuery();
       if (rs.next())
         lvl_r = new Integer(rs.getInt(1) + 1);
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return lvl_r;
   }
 
   public static Integer getRateByHyd_sex0(int hyd) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Integer hyd_r = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(1) from xiyou_user_role where sex=0 and hyd>?");
       pstmt.setInt(1, hyd);
       rs = pstmt.executeQuery();
       if (rs.next())
         hyd_r = new Integer(rs.getInt(1) + 1);
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return hyd_r;
   }
 
   public static Integer getRateByCF_W(int money)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Integer m_r = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(1) from xiyou_user_role  where (gold+silver/1000)/200 >?");
       pstmt.setInt(1, money / 100);
       rs = pstmt.executeQuery();
       if (rs.next())
         m_r = new Integer(rs.getInt(1) + 1);
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return m_r;
   }
 
   public static ArrayList<CortegeBean> getUserCortegeRate(int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ArrayList list = new ArrayList();
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select ROUND(a.czl, 2) as czlr,a.*,b.sort,b.pic,b.descr,b.base_npc_id,c.id as roleid, c.name as rolename from (select A.* from (SELECT x.* FROM xiyou_player_cortege as x, xiyou_npc_attribute as y  where x.state=0 and x.npc_id=y.id and y.sort<5 order by x.lvl desc) as A group by A.role_id order by lvl desc) as a,xiyou_npc_attribute as b,xiyou_user_role as c where c.id=a.role_id and c.hyd>30 and b.sort<5  and a.npc_id = b.id  order by a.lvl desc");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         CortegeBean bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setRoleid(rs.getInt("role_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("rolename")));
         bean.setPic(rs.getString("pic"));
 
         bean.setMp(rs.getInt("mp"));
 
         bean.setHp(rs.getInt("hp"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_ini(rs.getInt("hp_ini"));
         bean.setAp_ini(rs.getInt("ap_ini"));
         bean.setSp_ini(rs.getInt("sp_ini"));
         bean.setMp_ini(rs.getInt("mp_ini"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setZcd(rs.getInt("zcd"));
         bean.setMqd(rs.getInt("mqd"));
         bean.setSort(rs.getInt("sort"));
         bean.setAttpoint(rs.getInt("attpoint"));
         bean.setCzl(rs.getFloat("czlr"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setPos(rs.getInt("pos"));
         bean.setDefault_attack_type(rs.getInt("default_attack_type"));
         bean.setCreation_date(rs.getString("creation_date"));
 
         int baseid = 0;
         if (rs.getInt("base_npc_id") == 0)
           baseid = rs.getInt("npc_id");
         else {
           baseid = rs.getInt("base_npc_id");
         }
         int best_id = CortegeLogic.getBestCortegeID(baseid);
         if (best_id == rs.getInt("id")) {
           bean.setZhen(true);
           bean.setCzl(add(rs.getFloat("czlr"), 
             0.05F));
           bean.setName("(真)" + 
             Tools.getString_ISO_8859_1_to_gbk(rs
             .getString("name")));
         }
 
         list.add(bean);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return null;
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
     return list;
   }
 
   public static CortegeBean getUserCortegeRatePos(int user_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     CortegeBean bean = null;
     ResultSet rs = null;
 
     label603: 
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select ROUND(a.czl, 2) as czlr,a.*,b.sort,b.pic,b.descr,b.base_npc_id from xiyou_player_cortege as a,xiyou_npc_attribute as b where a.role_id =" + user_id + 
         " and b.sort<5 and a.npc_id = b.id  order by a.lvl desc");
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new CortegeBean();
         bean.setId(rs.getInt("id"));
         bean.setNpc_id(rs.getInt("npc_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
         bean.setPic(rs.getString("pic"));
 
         bean.setMp(rs.getInt("mp"));
 
         bean.setHp(rs.getInt("hp"));
         bean.setSp_p(rs.getInt("sp_p"));
         bean.setHp_p(rs.getInt("hp_p"));
         bean.setMp_p(rs.getInt("mp_p"));
         bean.setAp_p(rs.getInt("ap_p"));
         bean.setHp_ini(rs.getInt("hp_ini"));
         bean.setAp_ini(rs.getInt("ap_ini"));
         bean.setSp_ini(rs.getInt("sp_ini"));
         bean.setMp_ini(rs.getInt("mp_ini"));
         bean.setExp(rs.getInt("exp"));
         bean.setLvl(rs.getInt("lvl"));
         bean.setZcd(rs.getInt("zcd"));
         bean.setMqd(rs.getInt("mqd"));
         bean.setSort(rs.getInt("sort"));
         bean.setAttpoint(rs.getInt("attpoint"));
         bean.setCzl(rs.getFloat("czlr"));
         bean.setRoletype(rs.getInt("roletype"));
         bean.setPos(rs.getInt("pos"));
         bean.setDefault_attack_type(rs.getInt("default_attack_type"));
         bean.setCreation_date(rs.getString("creation_date"));
 
         int baseid = 0;
         if (rs.getInt("base_npc_id") == 0)
           baseid = rs.getInt("npc_id");
         else {
           baseid = rs.getInt("base_npc_id");
         }
         int best_id = CortegeLogic.getBestCortegeID(baseid);
         if (best_id != rs.getInt("id")) break label603;
         bean.setZhen(true);
         bean.setCzl(add(rs.getFloat("czlr"), 
           0.05F));
         bean.setName("(真)" + 
           Tools.getString_ISO_8859_1_to_gbk(rs
           .getString("name")));
       }
 
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return null;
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
     return bean;
   }
 
   public static ArrayList<UserRole> getUserKangXingRate(int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ArrayList list = new ArrayList();
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserRole bean = new UserRole();
 
         list.add(bean);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return null;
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
     return list;
   }
 
   public static ArrayList<UserRole> getUserJapanRate(int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ArrayList list = new ArrayList();
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select  u.id,u.name,g.num from xiyou_user_goods as g,xiyou_user_role as u where g.user_id=u.id and g.goodsid=270 order by g.num desc");
       rs = pstmt.executeQuery();
       while (rs.next()) {
         UserRole bean = new UserRole();
         bean.setId(rs.getInt(1));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString(2)));
         bean.setLvl(rs.getInt(3));
         list.add(bean);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return list;
   }
 
   public static float add(float v1, float v2)
   {
     BigDecimal b1 = new BigDecimal(v1);
 
     BigDecimal b2 = new BigDecimal(v2);
 
     return b1.add(b2).floatValue();
   }
 
   public static String updateUserSkillForTeach(int user_id, int skillid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int addcount = 1000;
 
     int count = getTeachCount(user_id, 0);
     if (count < 0)
     {
       return "系统忙,请稍后再试";
     }
     if (count >= 10)
     {
       return "您今日已学习了10次,到达学习次数上限";
     }
 
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       UserSkill skill = SkillLogic.getUserSkillBySkillid(user_id, skillid);
       if ((skill.getGrade() == 1) && (skill.getEffecttype() == 0)) if (TempLogic.getUserGold(user_id) >= 250); String str;
       do {
         do { return "您没有250金砖交学费哦!";
 
           if (skill.getUseCount() >= 6000) {
             return "您的1级技能" + skill.getName() + "熟练度已经满了,不能再继续学习了!";
           }
           if (skill.getUseCount() + 1000 >= 6000) {
             addcount = 6000 - skill.getUseCount();
           }
           TempLogic.userAddGold(user_id, -250, 93, 0, 0);
 
           if ((skill.getGrade() != 2) || (skill.getEffecttype() != 0)) break; }
         while (TempLogic.getUserGold(user_id) < 250);
 
         if (skill.getUseCount() >= 12000) {
           return "您的2级技能" + skill.getName() + "熟练度已经满了,不能再继续学习了!";
         }
         if (skill.getUseCount() + 1000 >= 12000) {
           addcount = 12000 - skill.getUseCount();
         }
         TempLogic.userAddGold(user_id, -250, 93, 0, 0);
 
         if ((skill.getGrade() != 3) || (skill.getEffecttype() != 0)) break; 
       }while (TempLogic.getUserGold(user_id) < 250);
 
       if (skill.getUseCount() >= 18000) {
         return "您的3级技能" + skill.getName() + "熟练度已经满了,不能再继续学习了!";
       }
       if (skill.getUseCount() + 1000 >= 18000) {
         addcount = 18000 - skill.getUseCount();
       }
       TempLogic.userAddGold(user_id, -250, 93, 0, 0);
 
       if ((skill.getGrade() == 4) && (skill.getEffecttype() == 0)) {
         if (TempLogic.getUserGold(user_id) < 320) {
           return "您没有320金砖交学费哦!";
         }
         if (skill.getUseCount() >= 24000) {
           return "您的4级技能" + skill.getName() + "熟练度已经满了,不能再继续学习了!";
         }
         if (skill.getUseCount() + 1000 >= 24000) {
           addcount = 24000 - skill.getUseCount();
         }
         TempLogic.userAddGold(user_id, -320, 93, 0, 0);
       }
 
       if ((skill.getGrade() == 5) && (skill.getEffecttype() == 0)) if (TempLogic.getUserGold(user_id) >= 400); do {
         do {
           do { return "您没有400金砖交学费哦!";
 
             if (skill.getUseCount() >= 30000) {
               return "您的5级技能" + skill.getName() + "熟练度已经满了,不能再继续学习了!";
             }
             if (skill.getUseCount() + 1000 >= 30000) {
               addcount = 30000 - skill.getUseCount();
             }
             TempLogic.userAddGold(user_id, -400, 93, 0, 0);
 
             if ((skill.getGrade() != 1) || (skill.getEffecttype() != 1)) break; }
           while (TempLogic.getUserGold(user_id) < 400);
 
           if (skill.getUseCount() >= 20000) {
             return "您的化境1级技能" + skill.getName() + "熟练度已经满了,不能再继续学习了!";
           }
           if (skill.getUseCount() + 1000 >= 20000) {
             addcount = 20000 - skill.getUseCount();
           }
           TempLogic.userAddGold(user_id, -400, 93, 0, 0);
 
           if ((skill.getGrade() != 2) || (skill.getEffecttype() != 1)) break; 
         }while (TempLogic.getUserGold(user_id) < 400);
 
         if (skill.getUseCount() >= 20000) {
           return "您的化境2级技能" + skill.getName() + "熟练度已经满了,不能再继续学习了!";
         }
         if (skill.getUseCount() + 1000 >= 20000) {
           addcount = 20000 - skill.getUseCount();
         }
         TempLogic.userAddGold(user_id, -400, 93, 0, 0);
 
         if ((skill.getGrade() != 3) || (skill.getEffecttype() != 1)) break; 
       }while (TempLogic.getUserGold(user_id) < 400);
 
       if (skill.getUseCount() >= 20000) {
         return "您的化境3级技能" + skill.getName() + "熟练度已经满了,不能再继续学习了!";
       }
       if (skill.getUseCount() + 1000 >= 20000) {
         addcount = 20000 - skill.getUseCount();
       }
       TempLogic.userAddGold(user_id, -400, 93, 0, 0);
 
       pstmt = con.prepareStatement(
         "update xiyou_role_skill set proficiency=proficiency+" + 
         addcount + " where roleid=" + user_id + " and skillid=" + 
         skillid);
       pstmt.executeUpdate();
 
       addTeachLog(user_id, 0);
 
       return "经过和菩提老祖的学习,您的技能" + skill.getName() + "的熟练度提高了" + addcount + 
         "!";
     }
     catch (Exception e) {
       e.printStackTrace();
       return "";
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException27) {
       }
       try {
         con.close();
       }
       catch (Exception localException28)
       {
       }
     }
   }
 
   public static ArrayList<SkillBean> getUserSkillForTeach(int user_id, int level)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       if (level == 6)
         pstmt = con.prepareStatement("select xiyou_role_skill.*,xiyou_skill.name from xiyou_role_skill,xiyou_skill where xiyou_role_skill.skillid=xiyou_skill.id  and  xiyou_role_skill.effecttype=1 and xiyou_role_skill.roleid=" + 
           user_id);
       else {
         pstmt = con.prepareStatement("select xiyou_role_skill.*,xiyou_skill.name from xiyou_role_skill,xiyou_skill where xiyou_role_skill.skillid=xiyou_skill.id  and xiyou_role_skill.effecttype=0 and xiyou_role_skill.lvl=" + 
           level + 
           "  and xiyou_role_skill.roleid=" + 
           user_id);
       }
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SkillBean bean = new SkillBean();
         bean.setShortname("自身");
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString(
           "name")));
         bean.setDescr(rs.getString("lvl") + "级,熟练度(" + 
           rs.getString("proficiency") + ")");
         bean.setSkillid(rs.getInt("skillid"));
         bean.setTypeid(rs.getInt("effecttype"));
         list.add(bean);
       }
       if (level == 6)
         pstmt = con.prepareStatement("select xiyou_player_cortege.name,xiyou_skill.name,xiyou_cortege_skill.lvl,xiyou_cortege_skill.proficiency,xiyou_cortege_skill.effecttype ,xiyou_cortege_skill.skillid,xiyou_cortege_skill.cortegeid  from xiyou_player_cortege,xiyou_cortege_skill,xiyou_skill where xiyou_player_cortege.id=xiyou_cortege_skill.cortegeid and xiyou_cortege_skill.skillid=xiyou_skill.id and  xiyou_cortege_skill.effecttype=1 and xiyou_player_cortege.state=0  and xiyou_player_cortege.role_id=" + 
           user_id);
       else {
         pstmt = con.prepareStatement("select xiyou_player_cortege.name,xiyou_skill.name,xiyou_cortege_skill.lvl,xiyou_cortege_skill.proficiency,xiyou_cortege_skill.effecttype ,xiyou_cortege_skill.skillid ,xiyou_cortege_skill.cortegeid from xiyou_player_cortege,xiyou_cortege_skill,xiyou_skill where xiyou_player_cortege.id=xiyou_cortege_skill.cortegeid and xiyou_cortege_skill.skillid=xiyou_skill.id  and xiyou_cortege_skill.effecttype=0 and xiyou_player_cortege.state=0   and xiyou_cortege_skill.lvl=" + 
           level + 
           " and xiyou_player_cortege.role_id=" + 
           user_id);
       }
       rs = pstmt.executeQuery();
       while (rs.next()) {
         SkillBean bean = new SkillBean();
         bean.setShortname(Tools.getString_ISO_8859_1_to_gbk(rs
           .getString(1)));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString(2)));
         bean.setDescr(rs.getString("lvl") + "级,熟练度(" + 
           rs.getString("proficiency") + ")");
         bean.setSkillid(rs.getInt("skillid"));
         bean.setTypeid(rs.getInt("effecttype"));
         bean.setPic(rs.getString("cortegeid"));
 
         list.add(bean);
       }
     }
     catch (Exception e) {
       e.printStackTrace();
       return null;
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
     return list;
   }
 
   public static String updateCortegeSkillForTeach(int user_id, int cortege_id, int skillid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int addcount = 1000;
 
     int count = getTeachCountByCID(cortege_id);
     if (count < 0)
     {
       return "系统忙,请稍后再试";
     }
     if (count >= 10)
     {
       return "您的仙宠今日已学习了10次,到达学习次数上限";
     }
 
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       UserSkill skill = SkillLogic.getCortegeSkillBySkillid(cortege_id, 
         skillid);
       if ((skill.getGrade() == 1) && (skill.getEffecttype() == 0)) if (TempLogic.getUserGold(user_id) >= 250); String str;
       do {
         do { return "您没有250金砖交学费哦!";
 
           if (skill.getUseCount() >= 6000) {
             return "您的1级技能" + skill.getName() + "熟练度已经满了,不能再继续学习了!";
           }
           if (skill.getUseCount() + 1000 >= 6000) {
             addcount = 6000 - skill.getUseCount();
           }
           TempLogic.userAddGold(user_id, -250, 93, 0, 0);
 
           if ((skill.getGrade() != 2) || (skill.getEffecttype() != 0)) break; }
         while (TempLogic.getUserGold(user_id) < 320);
 
         if (skill.getUseCount() >= 12000) {
           return "您的2级技能" + skill.getName() + "熟练度已经满了,不能再继续学习了!";
         }
         if (skill.getUseCount() + 1000 >= 12000) {
           addcount = 12000 - skill.getUseCount();
         }
         TempLogic.userAddGold(user_id, -250, 93, 0, 0);
 
         if ((skill.getGrade() != 3) || (skill.getEffecttype() != 0)) break; 
       }while (TempLogic.getUserGold(user_id) < 250);
 
       if (skill.getUseCount() >= 18000) {
         return "您的3级技能" + skill.getName() + "熟练度已经满了,不能再继续学习了!";
       }
       if (skill.getUseCount() + 1000 >= 18000) {
         addcount = 18000 - skill.getUseCount();
       }
       TempLogic.userAddGold(user_id, -250, 93, 0, 0);
 
       if ((skill.getGrade() == 4) && (skill.getEffecttype() == 0)) {
         if (TempLogic.getUserGold(user_id) < 320) {
           return "您没有320金砖交学费哦!";
         }
         if (skill.getUseCount() >= 24000) {
           return "您的4级技能" + skill.getName() + "熟练度已经满了,不能再继续学习了!";
         }
         if (skill.getUseCount() + 1000 >= 24000) {
           addcount = 24000 - skill.getUseCount();
         }
         TempLogic.userAddGold(user_id, -320, 93, 0, 0);
       }
 
       if ((skill.getGrade() == 5) && (skill.getEffecttype() == 0)) if (TempLogic.getUserGold(user_id) >= 400); do {
         do {
           do { return "您没有400金砖交学费哦!";
 
             if (skill.getUseCount() >= 30000) {
               return "您的5级技能" + skill.getName() + "熟练度已经满了,不能再继续学习了!";
             }
             if (skill.getUseCount() + 1000 >= 30000) {
               addcount = 30000 - skill.getUseCount();
             }
             TempLogic.userAddGold(user_id, -400, 93, 0, 0);
 
             if ((skill.getGrade() != 1) || (skill.getEffecttype() != 1)) break; }
           while (TempLogic.getUserGold(user_id) < 400);
 
           if (skill.getUseCount() >= 20000) {
             return "您的化境1级技能" + skill.getName() + "熟练度已经满了,不能再继续学习了!";
           }
           if (skill.getUseCount() + 1000 >= 20000) {
             addcount = 20000 - skill.getUseCount();
           }
           TempLogic.userAddGold(user_id, -400, 93, 0, 0);
 
           if ((skill.getGrade() != 2) || (skill.getEffecttype() != 1)) break; 
         }while (TempLogic.getUserGold(user_id) < 400);
 
         if (skill.getUseCount() >= 20000) {
           return "您的化境2级技能" + skill.getName() + "熟练度已经满了,不能再继续学习了!";
         }
         if (skill.getUseCount() + 1000 >= 20000) {
           addcount = 20000 - skill.getUseCount();
         }
         TempLogic.userAddGold(user_id, -400, 93, 0, 0);
 
         if ((skill.getGrade() != 3) || (skill.getEffecttype() != 1)) break; 
       }while (TempLogic.getUserGold(user_id) < 400);
 
       if (skill.getUseCount() >= 20000) {
         return "您的化境3级技能" + skill.getName() + "熟练度已经满了,不能再继续学习了!";
       }
       if (skill.getUseCount() + 1000 >= 20000) {
         addcount = 20000 - skill.getUseCount();
       }
       TempLogic.userAddGold(user_id, -400, 93, 0, 0);
 
       pstmt = con.prepareStatement(
         "update xiyou_cortege_skill  set proficiency=proficiency+" + 
         addcount + " where cortegeid=" + cortege_id + 
         " and skillid=" + skillid);
       pstmt.executeUpdate();
 
       addTeachLog(user_id, cortege_id);
 
       return "经过和菩提老祖的学习,您的仙宠技能" + skill.getName() + "的熟练度提高了" + addcount + 
         "!";
     }
     catch (Exception e) {
       e.printStackTrace();
       return "";
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException27) {
       }
       try {
         con.close();
       }
       catch (Exception localException28)
       {
       }
     }
   }
 
   public static int getTeachCount(int role_id, int cid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int count = 0;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(1) as c from xiyou_log_gsds where roleid=? and cid=?");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, cid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt("c");
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -1;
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
       }
       catch (Exception localException6) {
       }
     }
     return count;
   }
 
   public static int getTeachCountByCID(int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int count = 0;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(1) as c from xiyou_log_gsds where  cid=?");
       pstmt.setInt(1, cid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt("c");
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -1;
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
       }
       catch (Exception localException6) {
       }
     }
     return count;
   }
 
   public static int addTeachLog(int role_id, int cid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int count = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_log_gsds values (?,?,now())");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, cid);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -1;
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
     return count;
   }
 
   public static int addUserFightCount(int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_year_role(role_id) values (?)");
       pstmt.setInt(1, role_id);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       id = getDayUserFight(role_id);
       if ((id < 10) && (id >= 0)) {
         boolean ff = updateUserFightCount(role_id);
         if (ff) {
           id++;
         }
       }
       if (id >= 10) {
         addUserYear(role_id, 2, 1);
         updateUserFightCountZero(role_id);
       }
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
       } catch (Exception localException4) {
       }
     }
     if (id > 10) {
       id = 10;
     }
     return id;
   }
 
   public static int getDayUserFight(int roleid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     int count = 0;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select fight from xiyou_year_role where  role_id=?");
       pstmt.setInt(1, roleid);
       rs = pstmt.executeQuery();
       if (rs.next())
         count = rs.getInt("fight");
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -1;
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
       }
       catch (Exception localException6) {
       }
     }
     return count;
   }
 
   public static boolean updateUserFightCount(int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_year_role set fight=fight+1 where role_id=?");
       pstmt.setInt(1, role_id);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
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
 
   public static void updateUserFightCountZero(int role_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_year_role set fight=-1 where role_id=?");
       pstmt.setInt(1, role_id);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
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
   }
 
   public static void clearPlayerTitle(int catalog_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(CLEAR_PLAYER_TITLE);
       pstmt.setInt(1, catalog_id);
 
       pstmt.executeUpdate();
     } catch (Exception e) {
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.TitleDAO
 * JD-Core Version:    0.6.2
 */