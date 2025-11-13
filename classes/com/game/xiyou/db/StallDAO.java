 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.StallBean;
 import com.game.xiyou.bean.StallLogBean;
 import com.game.xiyou.bean.StallThingBean;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.SiteLogic;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class StallDAO
 {
   public static final String SELECT_STALL_LIST = "select xiyou_user_stall.role_id,xiyou_user_stall.name as tname,xiyou_user_stall.type,xiyou_user_stall.state,xiyou_user_stall.money,xiyou_user_stall.pv,xiyou_user_stall.creation_date,xiyou_user_role.name,xiyou_user_role.sex,xiyou_user_role.lvl,xiyou_user_role.roletype,xiyou_user_role.header from xiyou_user_stall,xiyou_user_role where xiyou_user_stall.state=1  and xiyou_user_stall.role_id =xiyou_user_role.id ";
   public static final String SELECT_STALL_ITEM_LIST_BY_TYPE = "select A.*,B.state,B.type from xiyou_user_stall_things as A,xiyou_user_stall as B   ";
   public static final String SELECT_STALL_ITEM_LIST_BY_TYPE2 = "select A.*,B.state,B.type from xiyou_user_stall_things as A,xiyou_user_stall as B,xiyou_goods as C   ";
   public static final String SELECT_STALL_BY_ROLE_ID = "select A.role_id,A.name,A.type,A.state,A.money,A.pv,A.creation_date,B.name as role_name from xiyou_user_stall as A,xiyou_user_role as B where A.role_id=? and A.role_id=B.id ";
   public static final String UPDATE_STALL_UP_BY_ROLE_ID = "update xiyou_user_stall set creation_date=now(),pv=pv+100 where role_id=? ";
   public static final String UPDATE_STALL_ADD_PV = "update xiyou_user_stall set pv=pv+1 where role_id=? ";
   public static final String DESC_STALL_THINGS = "update xiyou_user_stall_things set count = count- ? ,weight = weight - ? where role_id=? and position=?";
   public static final String INSERT_STALL = "insert into xiyou_user_stall (role_id,name,state,creation_date)values(?,?,0,now());";
   public static final String SELECT_STALL_THINGS_BY_ROLE_ID = "select role_id,position,single_money,thing_type,thing_id,money,count,weight,lvl  from xiyou_user_stall_things where role_id=? ";
   public static final String SELECT_STALL_THINGS_COUNT_BY_ROLE_ID = "select count(1) as c  from xiyou_user_stall_things where role_id=? ";
   public static final String DEL_STALL_THINGS = "delete from  xiyou_user_stall_things where role_id=? and position=?";
   public static final String UPDATE_MONEY_STALL_THINGS = "update  xiyou_user_stall_things set single_money=? where role_id=? and position=?";
   public static final String DEL_STALL = "delete from  xiyou_user_stall where role_id=? ";
   public static final String DEL_STALL_ALL_THINGS = "delete from  xiyou_user_stall_things where role_id=? ";
   public static final String UPDATE_STALL_NAME = "update xiyou_user_stall set name=? where role_id=? ";
   public static final String UPDATE_STALL_STATE_BY_ROLE_ID = "update xiyou_user_stall set state=? where role_id=? ";
   public static final String UPDATE_STALL_TYPE_BY_ROLE_ID = "update xiyou_user_stall set type=?,money=? where role_id=? ";
   public static final String SELECT_STALL_THINGS_BY_POS = "select thing_id,money,count  from xiyou_user_stall_things where role_id=? and position=? ";
   public static final String INSERT_STALL_THINGS = "insert into xiyou_user_stall_things (role_id,position,thing_type,thing_id,single_money,count,weight,name,lvl)values(?,?,?,?,?,?,?,?,?)";
   public static final String INSERT_STALL_CJ_LOG = "insert into xiyou_user_stall_log (sell_user_id,buy_user_id,thing_type,thing_id,money,count,buy_name,thing_name,creation_date) values (?,?,?,?,?,?,?,?,now())";
   public static final String SELECT_STALL_LOG_LIST = "select sell_user_id,buy_user_id,thing_type,thing_id,money,count,buy_name,thing_name,creation_date from xiyou_user_stall_log where sell_user_id=? order by creation_date desc limit 0,100 ";
   public static final String SELECT_SEARCH_THING_LIST = "select A.role_id,A.position,A.thing_type,A.thing_id,A.single_money,A.count,A.weight,A.name,B.type,B.money from xiyou_user_stall_things as A, xiyou_user_stall as B  where A.role_id=B.role_id and B.state=1 and (A.money>0 or A.single_money>0) and A.name like ? order by B.type asc,A.single_money asc limit ?,200 ";
   public static final String INSERT_FAVORITE_STALL = "INSERT INTO xiyou_role_favorite_stall (role_id, stall_id, stall_name) VALUES(?,?,?)";
   public static final String DELETE_FAVORITE_STALL = "DELETE FROM xiyou_role_favorite_stall WHERE role_id = ? AND stall_id = ?";
   public static final String SELECT_FAVORITE_STALL = "SELECT * FROM xiyou_role_favorite_stall WHERE role_id = ?";
   public static final String SELECT_STALL_BUY_LOG_LIST = "select sell_user_id,buy_user_id,thing_type,thing_id,money,count,buy_name,thing_name,creation_date from xiyou_user_stall_log where buy_user_id=? order by creation_date desc limit 0,100 ";
 
   public static ArrayList<StallBean> getStallList(int otype, int style)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       String str = "";
       if (style == 0)
         str = "order by  A.single_money  desc";
       else {
         str = "order by  A.single_money ";
       }
 
       switch (otype) {
       case 1:
         pstmt = con.prepareStatement("select A.*,B.state,B.type from xiyou_user_stall_things as A,xiyou_user_stall as B    where A.role_id = B.role_id and B.state=1 and A.thing_id < 38 " + str);
         break;
       case 2:
         pstmt = con.prepareStatement("select A.*,B.state,B.type from xiyou_user_stall_things as A,xiyou_user_stall as B    where A.role_id = B.role_id and B.state=1 and  A.thing_type = 1 and A.thing_id>81 and (A.name like '%" + 
           Tools.getString_gbk_to_iso("丹") + "%' or A.name like '%" + Tools.getString_gbk_to_iso("珠") + "%') and A.thing_id <>263 " + str);
         break;
       case 3:
         pstmt = con.prepareStatement("select A.*,B.state,B.type from xiyou_user_stall_things as A,xiyou_user_stall as B    where A.role_id = B.role_id and B.state=1 and  A.thing_type = 3  " + str);
         break;
       case 4:
         pstmt = con.prepareStatement("select A.*,B.state,B.type from xiyou_user_stall_things as A,xiyou_user_stall as B    where A.role_id = B.role_id and B.state=1 and  A.thing_type = 2  " + str);
         break;
       case 5:
         pstmt = con.prepareStatement("select A.*,B.state,B.type from xiyou_user_stall_things as A,xiyou_user_stall as B    where A.role_id = B.role_id and B.state=1 and  A.thing_type = 1 and A.thing_id>37 and A.thing_id<68 " + str);
         break;
       case 6:
         pstmt = con.prepareStatement("select A.*,B.state,B.type from xiyou_user_stall_things as A,xiyou_user_stall as B    where A.role_id = B.role_id and B.state=1 and  A.thing_type = 5 " + str);
         break;
       case 7:
         pstmt = con.prepareStatement("select A.*,B.state,B.type from xiyou_user_stall_things as A,xiyou_user_stall as B    where A.role_id = B.role_id and B.state=1 and  A.thing_type = 1 and A.thing_id>67 " + str);
         break;
       default:
         pstmt = con.prepareStatement("select xiyou_user_stall.role_id,xiyou_user_stall.name as tname,xiyou_user_stall.type,xiyou_user_stall.state,xiyou_user_stall.money,xiyou_user_stall.pv,xiyou_user_stall.creation_date,xiyou_user_role.name,xiyou_user_role.sex,xiyou_user_role.lvl,xiyou_user_role.roletype,xiyou_user_role.header from xiyou_user_stall,xiyou_user_role where xiyou_user_stall.state=1  and xiyou_user_stall.role_id =xiyou_user_role.id  order by creation_date desc ");
       }
 
       rs = pstmt.executeQuery();
 
       if (otype == 0)
         while (rs.next()) {
           StallBean stallB = new StallBean();
 
           stallB.setRole_id(rs.getInt("role_id"));
           stallB.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("tname")));
           stallB.setType(rs.getInt("type"));
           stallB.setState(rs.getInt("state"));
           stallB.setMoney(rs.getInt("money"));
           stallB.setPv(rs.getInt("pv"));
           stallB.setCreation_date(rs.getTimestamp("creation_date"));
           stallB.setRole_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
           stallB.setLvl(rs.getInt("lvl"));
           stallB.setSex(rs.getInt("sex"));
           stallB.setRoletype(rs.getInt("roletype"));
           stallB.setHeader(rs.getString("header"));
           if (SiteLogic.getUserWhere(stallB.getRole_id()) != null)
           {
             list.add(stallB);
           }
         }
       else {
         while (rs.next())
         {
          
           StallBean stallB = new StallBean();
 
           stallB.setRole_id(rs.getInt("role_id"));
           stallB.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
           stallB.setPv(rs.getInt("count"));
           stallB.setMoney(rs.getInt("money"));
           stallB.setSingleMoney(rs.getInt("single_money"));
           stallB.setType(rs.getInt("type"));
           stallB.setThing_type(rs.getInt("thing_type"));
           stallB.setLvl(rs.getInt("lvl"));
           stallB.setThing_id(rs.getInt("thing_id"));
           if (SiteLogic.getUserWhere(stallB.getRole_id()) != null)
           {
             list.add(stallB);
           }
 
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
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static StallBean getStallBy_RoleID(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.role_id,A.name,A.type,A.state,A.money,A.pv,A.creation_date,B.name as role_name from xiyou_user_stall as A,xiyou_user_role as B where A.role_id=? and A.role_id=B.id ");
       pstmt.setInt(1, role_id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         StallBean stallB = new StallBean();
 
         stallB.setRole_id(rs.getInt("role_id"));
         stallB.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         stallB.setType(rs.getInt("type"));
         stallB.setState(rs.getInt("state"));
         stallB.setMoney(rs.getInt("money"));
         stallB.setPv(rs.getInt("pv"));
         stallB.setCreation_date(rs.getTimestamp("creation_date"));
         stallB.setRole_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("role_name")));
 
         return stallB;
       }
 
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
     catch (Exception localException12)
     {
     }
     return null;
   }
 
   public static StallThingBean[] getStallThingsBy_RoleID(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     StallThingBean[] things = new StallThingBean[5];
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select role_id,position,single_money,thing_type,thing_id,money,count,weight,lvl  from xiyou_user_stall_things where role_id=? ");
       pstmt.setInt(1, role_id);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         StallThingBean stB = new StallThingBean();
 
         int position = rs.getInt("position");
         stB.setType(rs.getInt("thing_type"));
         stB.setThing_id(rs.getInt("thing_id"));
         stB.setCount(rs.getInt("count"));
         stB.setSingleMoney(rs.getInt("single_money"));
         stB.setMoney(rs.getInt("money"));
         stB.setWeight(rs.getInt("weight"));
         stB.setLvl(rs.getInt("lvl"));
 
         switch (stB.getType()) {
         case 1:
           Goods_Bean goods = Goods_Logic.getGoodsInfo(stB.getThing_id());
           if (goods != null)
           {
             stB.setThing_name(goods.getName());
           }
 
           break;
         case 2:
           Arming_Bean myarming = ArmingLogic.getArmingBeanByID(stB.getThing_id());
           if (myarming != null) {
             stB.setThing_name(myarming.getName());
           }
           break;
         case 3:
           CortegeBean bean = CortegeLogic.getCortegeByID(stB.getThing_id());
 
           if (bean != null)
           {
             stB.setThing_type(com.game.xiyou.Constant.roleyname[(bean.getRoletype() % 10)]);
             stB.setThing_name(bean.getName());
           }
           break;
         case 5:
           StoneBean stonebean = ArmingLogic.getStoneBeanByID(stB.getThing_id());
           if (stonebean != null) {
             stB.setThing_name(stonebean.getName());
           }
 
           break;
         case 4:
         }
 
         if ((position >= 0) && (position < things.length))
         {
           things[position] = stB;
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
       catch (Exception localException6) {
       }
     }
     return things;
   }
 
   public static int getStallThingsCountBy_RoleID(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select count(1) as c  from xiyou_user_stall_things where role_id=? ");
       pstmt.setInt(1, role_id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         return rs.getInt("c");
       }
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
     catch (Exception localException12)
     {
     }
     return 0;
   }
 
   public static int creatNewStall(int role_id, String name)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_user_stall (role_id,name,state,creation_date)values(?,?,0,now());");
       pstmt.setInt(1, role_id);
       pstmt.setString(2, Tools.getString_gbk_to_iso(name));
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
     finally {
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
 
   public static int addNewStallThing(int role_id, int pos, int type, int thing_id, int count, int money, int lvl, int weight, String name)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_user_stall_things (role_id,position,thing_type,thing_id,single_money,count,weight,name,lvl)values(?,?,?,?,?,?,?,?,?)");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, pos);
       pstmt.setInt(3, type);
       pstmt.setInt(4, thing_id);
       pstmt.setInt(5, money);
       pstmt.setInt(6, count);
       pstmt.setInt(7, weight);
       pstmt.setString(8, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(9, lvl);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
     finally {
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
 
   public static int delStall(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("delete from  xiyou_user_stall where role_id=? ");
       pstmt.setInt(1, role_id);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
     finally {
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
 
   public static int delStallALLThings(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("delete from  xiyou_user_stall_things where role_id=? ");
       pstmt.setInt(1, role_id);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
     finally {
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
 
   public static int delStallThings(int role_id, int pos)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select thing_id,money,count  from xiyou_user_stall_things where role_id=? and position=? ");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, pos);
       rs = pstmt.executeQuery();
 
       if (!rs.next())
       {
         return -9;
       }
 
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement("delete from  xiyou_user_stall_things where role_id=? and position=?");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, pos);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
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
     catch (Exception localException12)
     {
     }
     return 1;
   }
 
   public static int update_price(int role_id, int pos, int money)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update  xiyou_user_stall_things set single_money=? where role_id=? and position=?");
 
       pstmt.setInt(1, money);
       pstmt.setInt(2, role_id);
       pstmt.setInt(3, pos);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
     finally {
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
 
   public static int updateStallState(int role_id, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_user_stall set state=? where role_id=? ");
 
       pstmt.setInt(1, state);
       pstmt.setInt(2, role_id);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
     finally {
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
 
   public static int updateStallType(int role_id, int type, int money)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_user_stall set type=?,money=? where role_id=? ");
 
       pstmt.setInt(1, type);
       pstmt.setInt(2, money);
       pstmt.setInt(3, role_id);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
     finally {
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
 
   public static int updateStallName(int role_id, String name)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_user_stall set name=? where role_id=? ");
 
       pstmt.setString(1, Tools.getString_gbk_to_iso(name));
       pstmt.setInt(2, role_id);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
     finally {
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
 
   public static int do_stall_up(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_user_stall set creation_date=now(),pv=pv+100 where role_id=? ");
       pstmt.setInt(1, role_id);
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
     finally {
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
 
   public static void add_pv(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_user_stall set pv=pv+1 where role_id=? ");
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
       catch (Exception localException4)
       {
       }
     }
   }
 
   public static int add_cj_log(int sell_id, int buy_id, int thing_type, int thing_id, int money, int count, String buy_name, String thing_name)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_user_stall_log (sell_user_id,buy_user_id,thing_type,thing_id,money,count,buy_name,thing_name,creation_date) values (?,?,?,?,?,?,?,?,now())");
       pstmt.setInt(1, sell_id);
       pstmt.setInt(2, buy_id);
       pstmt.setInt(3, thing_type);
       pstmt.setInt(4, thing_id);
       pstmt.setInt(5, money);
       pstmt.setInt(6, count);
       pstmt.setString(7, Tools.getString_gbk_to_iso(buy_name));
       pstmt.setString(8, Tools.getString_gbk_to_iso(thing_name));
 
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
     finally {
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
 
   public static ArrayList<StallLogBean> getStallLogList(int sell_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select sell_user_id,buy_user_id,thing_type,thing_id,money,count,buy_name,thing_name,creation_date from xiyou_user_stall_log where sell_user_id=? order by creation_date desc limit 0,100 ");
       pstmt.setInt(1, sell_id);
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         StallLogBean slB = new StallLogBean();
 
         slB.setSell_id(rs.getInt("sell_user_id"));
         slB.setBuy_id(rs.getInt("buy_user_id"));
         slB.setThing_type(rs.getInt("thing_type"));
         slB.setThing_id(rs.getInt("thing_id"));
         slB.setMoney(rs.getInt("money"));
         slB.setCount(rs.getInt("count"));
         slB.setBuy_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("buy_name")));
         slB.setThing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("thing_name")));
 
         slB.setCreation_date(rs.getTimestamp("creation_date"));
 
         list.add(slB);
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
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static ArrayList<StallThingBean> getSearchThings(String nr, int page)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.role_id,A.position,A.thing_type,A.thing_id,A.single_money,A.count,A.weight,A.name,B.type,B.money from xiyou_user_stall_things as A, xiyou_user_stall as B  where A.role_id=B.role_id and B.state=1 and (A.money>0 or A.single_money>0) and A.name like ? order by B.type asc,A.single_money asc limit ?,200 ");
       pstmt.setString(1, "%" + Tools.getString_gbk_to_iso(nr) + "%");
       pstmt.setInt(2, page * 10);
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         StallThingBean stB = new StallThingBean();
 
         stB.setStall_id(rs.getInt("role_id"));
         stB.setType(rs.getInt("thing_type"));
         stB.setThing_id(rs.getInt("thing_id"));
         stB.setSingleMoney(rs.getInt("single_money"));
         stB.setMoney(rs.getInt("money"));
         stB.setCount(rs.getInt("count"));
         stB.setWeight(rs.getInt("weight"));
         stB.setPosition(rs.getInt("position"));
         stB.setThing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         stB.setCsType(rs.getInt("type"));
 
         list.add(stB);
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
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static void insertFavoriteStall(int role_id, StallBean stall)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("INSERT INTO xiyou_role_favorite_stall (role_id, stall_id, stall_name) VALUES(?,?,?)");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, stall.getRole_id());
       pstmt.setString(3, Tools.getString_gbk_to_iso(stall.getName()));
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
 
   public static void deleteFavoriteStall(int role_id, int stall_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("DELETE FROM xiyou_role_favorite_stall WHERE role_id = ? AND stall_id = ?");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, stall_id);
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
 
   public static ArrayList<StallBean> getFavoriteStallList(int role_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_role_favorite_stall WHERE role_id = ?");
       pstmt.setInt(1, role_id);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         StallBean stall = new StallBean();
         stall.setRole_id(rs.getInt("stall_id"));
         stall.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("stall_name")));
         list.add(stall);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return null;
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
 
   public static int descStallThings(int role_id, int pos, int num, int cWeight)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select thing_id,money,count  from xiyou_user_stall_things where role_id=? and position=? ");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, pos);
       rs = pstmt.executeQuery();
 
       if (!rs.next()) {
         return -9;
       }
 
       rs.close();
       pstmt.close();
 
       pstmt = con.prepareStatement("update xiyou_user_stall_things set count = count- ? ,weight = weight - ? where role_id=? and position=?");
       pstmt.setInt(1, num);
       pstmt.setInt(2, cWeight);
       pstmt.setInt(3, role_id);
       pstmt.setInt(4, pos);
       pstmt.executeUpdate();
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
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
     catch (Exception localException12)
     {
     }
     return 1;
   }
 
   public static ArrayList<StallThingBean> getStallCortegeList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.*,B.state,B.type from xiyou_user_stall_things as A,xiyou_user_stall as B    where A.role_id = B.role_id and B.state=1 and A.thing_type = 3 order by B.type asc,A.single_money asc");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         StallThingBean stB = new StallThingBean();
 
         stB.setStall_id(rs.getInt("role_id"));
         stB.setType(rs.getInt("thing_type"));
         stB.setThing_id(rs.getInt("thing_id"));
         stB.setSingleMoney(rs.getInt("single_money"));
         stB.setMoney(rs.getInt("money"));
         stB.setCount(rs.getInt("count"));
         stB.setWeight(rs.getInt("weight"));
         stB.setPosition(rs.getInt("position"));
         stB.setThing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         stB.setCsType(rs.getInt("type"));
         list.add(stB);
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
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static ArrayList<StallThingBean> getPackStallCortegeList(int page)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.*,B.state,B.type from xiyou_user_stall_things as A,xiyou_user_stall as B    where A.role_id = B.role_id and B.state=1 and B.type=2 and A.thing_type = 3 order by A.single_money asc limit ?,200 ");
       pstmt.setInt(1, page * 10);
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         StallThingBean stB = new StallThingBean();
 
         stB.setStall_id(rs.getInt("role_id"));
         stB.setType(rs.getInt("thing_type"));
         stB.setThing_id(rs.getInt("thing_id"));
         stB.setSingleMoney(rs.getInt("single_money"));
         stB.setMoney(rs.getInt("money"));
         stB.setCount(rs.getInt("count"));
         stB.setWeight(rs.getInt("weight"));
         stB.setPosition(rs.getInt("position"));
         stB.setThing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         stB.setCsType(rs.getInt("type"));
         list.add(stB);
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
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static ArrayList<StallLogBean> getStallBuyLogList(int sell_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select sell_user_id,buy_user_id,thing_type,thing_id,money,count,buy_name,thing_name,creation_date from xiyou_user_stall_log where buy_user_id=? order by creation_date desc limit 0,100 ");
       pstmt.setInt(1, sell_id);
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         StallLogBean slB = new StallLogBean();
 
         slB.setSell_id(rs.getInt("sell_user_id"));
         slB.setBuy_id(rs.getInt("buy_user_id"));
         slB.setThing_type(rs.getInt("thing_type"));
         slB.setThing_id(rs.getInt("thing_id"));
         slB.setMoney(rs.getInt("money"));
         slB.setCount(rs.getInt("count"));
         slB.setBuy_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("buy_name")));
         slB.setThing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("thing_name")));
 
         slB.setCreation_date(rs.getTimestamp("creation_date"));
 
         list.add(slB);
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
       catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static ArrayList<StallThingBean> getStallArmList() {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.*,B.state,B.type from xiyou_user_stall_things as A,xiyou_user_stall as B    where A.role_id = B.role_id and B.state=1 and A.thing_type = 2 union select A.*,B.state,B.type from xiyou_user_stall_things as A,xiyou_user_stall as B    where A.role_id = B.role_id and B.state=1 and A.thing_type = 5 order by type asc, single_money asc");
 
       rs = pstmt.executeQuery();
       while (rs.next()) {
         StallThingBean stB = new StallThingBean();
 
         stB.setStall_id(rs.getInt("role_id"));
         stB.setType(rs.getInt("thing_type"));
         stB.setThing_id(rs.getInt("thing_id"));
         stB.setSingleMoney(rs.getInt("single_money"));
         stB.setMoney(rs.getInt("money"));
         stB.setCount(rs.getInt("count"));
         stB.setWeight(rs.getInt("weight"));
         stB.setPosition(rs.getInt("position"));
         stB.setThing_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         stB.setCsType(rs.getInt("type"));
 
         list.add(stB);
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
       catch (Exception localException6) {
       }
     }
     return list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.StallDAO
 * JD-Core Version:    0.6.2
 */