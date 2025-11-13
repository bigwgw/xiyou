 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.ArmingShopLogic;
 import com.game.xiyou.logic.BdSilverLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.manager.Session;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.Hashtable;
 import java.util.Random;
 
 public class ArmingShopDAO
 {
   public static final String SELECT_SH_COUNT = "select count(1) as c from xiyou_shop_sh_arming where site=? and state=1";
   public static final String SELECT_SHOP_ARMING_LIST = "select A.arming_class_id,A.price,B.name,B.base_id  from xiyou_shop_arming as A , xiyou_arming_class as B where A.arming_class_id=B.class_id and A.site=? and B.type_id=? and B.is_lock<>1 order by roletype,base_id ,level ";
   public static final String SELECT_SHOP_ARMING_CLASS_INFO = "select A.arming_class_id,A.price,B.descr,B.name,B.base_id,B.type_id,B.weight,B.level,B.n_qx,B.n_jl,B.n_ll,B.n_mj ,B.n_level,B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.pic,B.wood  from xiyou_shop_arming as A , xiyou_arming_class as B where A.arming_class_id=B.class_id and A.arming_class_id=? and A.site=? ";
   public static final String INSERT_NEW_ARMING_OBJ = "insert into xiyou_arming (class_id,n_qx,n_jl,n_ll,n_mj,k_wl,k_xi,k_feng,k_luan,k_wei,k_fa,k_yao,k_du,k_ll,ap,df,hp,mp,sp,a_qx,a_jl,a_ll,a_mj,type_id,base_id,creation_date ,r_mz,r_bj,r_fj,r_zm,r_mf,r_fz,r_hb ,n_level,wood  )  values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?,?,?)";
   public static final String SELECT_MAX_ARMING_ID = "select max(id) as m from xiyou_arming ";
   public static final String INSERT_USER_ARMING = "insert into xiyou_user_arming (user_id,arming_id,weight,creation_date) values (?,?,?,now())";
   public static final String SELECT_SH_TYPE_INFO = "select B.type_id ,count(B.id) as count from xiyou_shop_sh_arming as A,xiyou_arming as B   where A.arming_id =B.id and  A.site=? and A.state=1 group by B.type_id ";
   public static final String SELECT_SH_ARMING_LIST_ODR_LEVEL = "select C.id,A.price,A.user_id,B.name,B.level,B.type_id,B.base_id ,A.id as sh_id from xiyou_shop_sh_arming as A , xiyou_arming_class as B  , xiyou_arming as C where A.arming_id=C.id and  C.class_id=B.class_id  and A.site=? and C.type_id=? and A.state=1 order by B.level desc ";
   public static final String SELECT_SH_ARMING_LIST_ODR_PRICE = "select   C.id,A.price,A.user_id,B.name,B.level,B.type_id,B.base_id ,A.id as sh_id from xiyou_shop_sh_arming as A , xiyou_arming_class as B  , xiyou_arming as C where A.arming_id=C.id and  C.class_id=B.class_id  and A.site=? and C.type_id=? and A.state=1 order by A.price ";
   public static final String SELECT_SH_ARMING_INFO = "select A.arming_id, A.price,A.user_id,C.name,C.weight,C.descr,C.type_id,C.base_id,C.pic,B.n_qx,B.n_jl,B.n_ll,B.n_mj,B.n_level ,B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.ap,B.df,B.hp,B.sp,B.mp,B.a_qx,B.a_jl,B.a_ll,B.a_mj ,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.wood,C.level ,B.xq_1,B.xq_2,B.xq_3   from  xiyou_shop_sh_arming as A, xiyou_arming as B, xiyou_arming_class as C where A.id=? and A.arming_id=B.id and B.class_id=C.class_id and A.state=1 ";
   public static final String SELECT_SH_ARMING_LOG_INFO = "select A.arming_id, A.price,A.user_id,A.state,C.name,C.weight,C.descr,C.type_id,C.base_id,C.pic,B.n_qx,B.n_jl,B.n_ll,B.n_mj,B.n_level ,B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj ,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.xq_1,B.xq_2,B.xq_3,B.wood     from  xiyou_shop_sh_arming as A, xiyou_arming as B, xiyou_arming_class as C where A.id=? and A.arming_id=B.id and B.class_id=C.class_id  ";
   public static final String UPDATESH_ARMING_STATE = "update xiyou_shop_sh_arming set state=? , update_date=now() where id=?";
   public static final String CREATE_SH_ARMING = "insert into xiyou_shop_sh_arming (arming_id,site,price,user_id,creation_date,state,update_date)values(?,?,?,?,now(),1,now())";
   public static final String DELETE_USER_ARMING = "delete from  xiyou_user_arming where arming_id=? and user_id=?";
   public static final String SELECT_USER_SH_ARMING_LIST_LOG = "select C.id,A.price,A.user_id,B.name,B.level,B.type_id,B.base_id ,A.id as sh_id,A.creation_date,A.state  from xiyou_shop_sh_arming as A , xiyou_arming_class as B  , xiyou_arming as C where A.arming_id=C.id and  C.class_id=B.class_id  and  A.site=? and A.user_id=? and A.state=1  ";
   public static final String SELECT_CHECK_WEEK_SELL = "select id,arming_id,user_id  from xiyou_shop_sh_arming  where TO_DAYS(now())-TO_DAYS(creation_date)>7 and state=1  ";
 
   public static int getShopShCount(int site)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select count(1) as c from xiyou_shop_sh_arming where site=? and state=1");
       pstmt.setInt(1, site);
       rs = pstmt.executeQuery();
 
       if (rs.next())
         return rs.getInt("c");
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
 
   public static ArrayList<Arming_Bean> getShopArmingList(int type, int site)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.arming_class_id,A.price,B.name,B.base_id  from xiyou_shop_arming as A , xiyou_arming_class as B where A.arming_class_id=B.class_id and A.site=? and B.type_id=? and B.is_lock<>1 order by roletype,base_id ,level ");
 
       pstmt.setInt(1, site);
       pstmt.setInt(2, type);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("arming_class_id"));
 
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setPrice(rs.getInt("price"));
 
         bean.setBase_id(rs.getInt("base_id"));
 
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
 
   public static Arming_Bean getShopArmingClassBean(int id, int site_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.arming_class_id,A.price,B.descr,B.name,B.base_id,B.type_id,B.weight,B.level,B.n_qx,B.n_jl,B.n_ll,B.n_mj ,B.n_level,B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.pic,B.wood  from xiyou_shop_arming as A , xiyou_arming_class as B where A.arming_class_id=B.class_id and A.arming_class_id=? and A.site=? ");
 
       pstmt.setInt(1, id);
       pstmt.setInt(2, site_id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("arming_class_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setPrice(rs.getInt("price"));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setType(rs.getInt("type_id"));
         bean.setWeight(rs.getInt("weight"));
         bean.setLevel(rs.getInt("level"));
         bean.setDesc(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setPic(Tools.getString_ISO_8859_1_to_gbk(rs.getString("pic")));
 
         bean.setN_qx(rs.getInt("n_qx"));
         bean.setN_jl(rs.getInt("n_jl"));
         bean.setN_ll(rs.getInt("n_ll"));
         bean.setN_mj(rs.getInt("n_mj"));
         bean.setN_level(rs.getInt("n_level"));
 
         bean.setK_wl(rs.getInt("k_wl"));
         bean.setK_xi(rs.getInt("k_xi"));
         bean.setK_feng(rs.getInt("k_feng"));
         bean.setK_luan(rs.getInt("k_luan"));
         bean.setK_wei(rs.getInt("k_wei"));
         bean.setK_fa(rs.getInt("k_fa"));
         bean.setK_yao(rs.getInt("k_yao"));
         bean.setK_du(rs.getInt("k_du"));
 
         bean.setAp(rs.getInt("ap"));
         bean.setDf(rs.getInt("df"));
         bean.setHp(rs.getInt("hp"));
         bean.setMp(rs.getInt("mp"));
         bean.setSp(rs.getInt("sp"));
 
         bean.setA_qx(rs.getInt("a_qx"));
         bean.setA_jl(rs.getInt("a_jl"));
         bean.setA_ll(rs.getInt("a_ll"));
         bean.setA_mj(rs.getInt("a_mj"));
 
         bean.setR_mz(rs.getInt("r_mz"));
 
         bean.setR_bj(rs.getInt("r_bj"));
         bean.setR_fj(rs.getInt("r_fj"));
         bean.setR_zm(rs.getInt("r_zm"));
         bean.setR_mf(rs.getInt("r_mf"));
         bean.setR_fz(rs.getInt("r_fz"));
         bean.setR_hb(rs.getInt("r_hb"));
 
         bean.setWood(rs.getInt("wood"));
 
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
 
   public static String buy_Shop_Arming(int armingid, int user_id, int count, int site_id, String sid, int type)
   {
     String str = "";
 
     Arming_Bean ab = ArmingShopLogic.getShopArmingClassBean(armingid, site_id);
     boolean has_dhj = false;
 
     if (TempLogic.getUserSpace(sid) < ab.getWeight() * count)
     {
       return "您的负重不够无法携带想要购买的物品";
     }
 
     int need_dhj = 0;
     if (ab.getLevel() == 1)
     {
       need_dhj = 291;
     }
     else if (ab.getLevel() == 2)
     {
       need_dhj = 292;
     }
     else if (ab.getLevel() == 3)
     {
       need_dhj = 293;
     }
 
     if (need_dhj > 0)
     {
       MyGoodsBean mgb = Goods_Logic.getMyGoods(user_id, need_dhj);
       if ((mgb != null) && (mgb.getNum() > 0))
       {
         has_dhj = true;
       }
 
     }
 
     if (count < 1)
       return "购买数量错误，请返回重新输入";
     if (count == 1) {
       if (!has_dhj)
       {
         if (type == 2) {
           if (BdSilverLogic.getUserBinDingMoney(user_id) < ab.getPrice() * count)
             return "您的绑定银数量不足，请返回重新输入";
         }
         else if (TempLogic.getUserMoney(user_id) < ab.getPrice() * count)
           return "您的资金不足，请返回重新输入";
       }
     }
     else if (has_dhj) {
       if (type == 2) {
         if (BdSilverLogic.getUserBinDingMoney(user_id) < ab.getPrice() * (count - 1))
           return "您的绑定银数量不足，请返回重新输入";
       }
       else if (TempLogic.getUserMoney(user_id) < ab.getPrice() * (count - 1)) {
         return "您的资金不足，请返回重新输入";
       }
 
     }
     else if (type == 2) {
       if (BdSilverLogic.getUserBinDingMoney(user_id) < ab.getPrice() * count)
         return "您的绑定银数量不足，请返回重新输入";
     }
     else if (TempLogic.getUserMoney(user_id) < ab.getPrice() * count) {
       return "您的资金不足，请返回重新输入";
     }
 
     int r = -1;
     if (type == 2)
       r = create_BinDing_Arming_For_User(ab, count, user_id, 1, has_dhj);
     else {
       r = create_Arming_For_User(ab, count, user_id, 1);
     }
 
     if (r < 0)
     {
       return "系统忙请稍后再试!";
     }
 
     if (has_dhj)
     {
       if (count > 1)
       {
         if (type == 2) {
           BdSilverLogic.userAddBdSliver(user_id, -ab.getPrice() * (count - 1), 2, armingid, count - 1);
           str = "您已成功以" + ab.getPrice() * (count - 1) + "两购买了" + (count - 1) + "个" + ab.getName() + "。您还剩下绑定银" + BdSilverLogic.getUserBinDingMoney(user_id) + "两，并使用装备兑换卷兑换获得一个" + ab.getName();
         } else {
           TempLogic.userAddMoney(user_id, -ab.getPrice() * (count - 1), 2, armingid, count - 1);
           str = "您已成功以" + ab.getPrice() * (count - 1) + "两购买了" + (count - 1) + "个" + ab.getName() + "。您还剩下" + TempLogic.getUserMoney(user_id) + "两，并使用装备兑换卷兑换获得一个" + ab.getName();
         }
       }
       else
       {
         str = "您已成功使用装备兑换卷兑换获得一个" + ab.getName();
       }
 
       Goods_Logic.userAddGoods(user_id, need_dhj, -1, 2);
     }
     else if (type == 2) {
       BdSilverLogic.userAddBdSliver(user_id, -ab.getPrice() * count, 2, armingid, count);
       str = "您已成功以" + ab.getPrice() * count + "两购买了" + count + "个" + ab.getName() + "。您还剩下绑定银" + BdSilverLogic.getUserBinDingMoney(user_id) + "两";
     } else {
       TempLogic.userAddMoney(user_id, -ab.getPrice() * count, 2, armingid, count);
       str = "您已成功以" + ab.getPrice() * count + "两购买了" + count + "个" + ab.getName() + "。您还剩下" + TempLogic.getUserMoney(user_id) + "两";
     }
 
     return str;
   }
 
   public static synchronized int create_Arming_For_User(Arming_Bean ab_class, int count, int user, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     int new_id = -1;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       for (int i = 0; i < count; i++)
       {
         Arming_Bean ab = ArmingLogic.setRndAtt(ab_class.clone());
         pstmt = con.prepareStatement("insert into xiyou_arming (class_id,n_qx,n_jl,n_ll,n_mj,k_wl,k_xi,k_feng,k_luan,k_wei,k_fa,k_yao,k_du,k_ll,ap,df,hp,mp,sp,a_qx,a_jl,a_ll,a_mj,type_id,base_id,creation_date ,r_mz,r_bj,r_fj,r_zm,r_mf,r_fz,r_hb ,n_level,wood  )  values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?,?,?)");
 
         pstmt.setInt(1, ab.getId());
         pstmt.setInt(2, ab.getN_qx());
         pstmt.setInt(3, ab.getN_jl());
         pstmt.setInt(4, ab.getN_ll());
         pstmt.setInt(5, ab.getN_mj());
 
         pstmt.setInt(6, ab.getK_wl());
         pstmt.setInt(7, ab.getK_xi());
         pstmt.setInt(8, ab.getK_feng());
         pstmt.setInt(9, ab.getK_luan());
         pstmt.setInt(10, ab.getK_wei());
         pstmt.setInt(11, ab.getK_fa());
         pstmt.setInt(12, ab.getK_yao());
         pstmt.setInt(13, ab.getK_du());
         pstmt.setInt(14, ab.getK_ll());
 
         pstmt.setInt(15, ab.getAp());
         pstmt.setInt(16, ab.getDf());
         pstmt.setInt(17, ab.getHp());
         pstmt.setInt(18, ab.getMp());
         pstmt.setInt(19, ab.getSp());
 
         pstmt.setInt(20, ab.getA_qx());
         pstmt.setInt(21, ab.getA_jl());
         pstmt.setInt(22, ab.getA_ll());
         pstmt.setInt(23, ab.getA_mj());
 
         pstmt.setInt(24, ab.getType());
         pstmt.setInt(25, ab.getBase_id());
 
         pstmt.setInt(26, ab.getR_mz());
 
         pstmt.setInt(27, ab.getR_bj());
         pstmt.setInt(28, ab.getR_fj());
         pstmt.setInt(29, ab.getR_zm());
         pstmt.setInt(30, ab.getR_mf());
         pstmt.setInt(31, ab.getR_fz());
         pstmt.setInt(32, ab.getR_hb());
         pstmt.setInt(33, ab.getN_level());
         if (ab.getType() == 4) {
           if ((ab.getId() != 548) && (ab.getId() != 554) && (ab.getId() != 560) && (ab.getId() != 566) && (ab.getId() != 572))
             ab.setWood(new Random().nextInt(5));
           else {
             ab.setWood(ab_class.getWood());
           }
         }
         pstmt.setInt(34, ab.getWood());
         int r = pstmt.executeUpdate();
         pstmt.close();
 
         if (r <= 0)
         {
           return -1;
         }
 
         pstmt = con.prepareStatement("select max(id) as m from xiyou_arming ");
         rs = pstmt.executeQuery();
 
         if (rs.next())
         {
           new_id = rs.getInt("m");
         }
 
         rs.close();
         pstmt.close();
 
         String sid = Session.getSession(user).getSid();
 
         if (add_User_Arming(new_id, user, ab_class.getWeight()) < 0)
         {
           return -1;
         }
 
         GoodsDAO.saveLog_Arming(user, new_id, type);
       }
 
     }
     catch (Exception e)
     {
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
       catch (Exception localException12) {
       }
     }
     return new_id;
   }
 
   public static int add_User_Arming(int aid, int user, int weight)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_user_arming (user_id,arming_id,weight,creation_date) values (?,?,?,now())");
 
       pstmt.setInt(1, user);
       pstmt.setInt(2, aid);
       pstmt.setInt(3, weight);
 
       int r = pstmt.executeUpdate();
 
       if (r <= 0)
       {
         return -1;
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally {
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
     catch (Exception localException8)
     {
     }
 
     GoodsDAO.updateUserWeight(user);
 
     return 1;
   }
 
   public static Hashtable<Integer, String> getSHTypesInfo(int site_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Hashtable ht = new Hashtable();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.type_id ,count(B.id) as count from xiyou_shop_sh_arming as A,xiyou_arming as B   where A.arming_id =B.id and  A.site=? and A.state=1 group by B.type_id ");
       pstmt.setInt(1, site_id);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         int type = rs.getInt("type_id");
         int count = rs.getInt("count");
         String name = ArmingShopLogic.type_names[(type - 1)];
 
         ht.put(new Integer(type), name + "(" + count + "件)");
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
     return ht;
   }
 
   public static ArrayList<Arming_Bean> getSHArmingList(int type, int site, int odr)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       if (odr == 1)
       {
         pstmt = con.prepareStatement("select   C.id,A.price,A.user_id,B.name,B.level,B.type_id,B.base_id ,A.id as sh_id from xiyou_shop_sh_arming as A , xiyou_arming_class as B  , xiyou_arming as C where A.arming_id=C.id and  C.class_id=B.class_id  and A.site=? and C.type_id=? and A.state=1 order by A.price ");
       }
       else
       {
         pstmt = con.prepareStatement("select C.id,A.price,A.user_id,B.name,B.level,B.type_id,B.base_id ,A.id as sh_id from xiyou_shop_sh_arming as A , xiyou_arming_class as B  , xiyou_arming as C where A.arming_id=C.id and  C.class_id=B.class_id  and A.site=? and C.type_id=? and A.state=1 order by B.level desc ");
       }
 
       pstmt.setInt(1, site);
       pstmt.setInt(2, type);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setPrice(rs.getInt("price"));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setType(rs.getInt("type_id"));
         bean.setLevel(rs.getInt("level"));
         bean.setSh_id(rs.getInt("sh_id"));
 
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
 
   public static Arming_Bean getSHArmingBean(int id, int site_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.arming_id, A.price,A.user_id,C.name,C.weight,C.descr,C.type_id,C.base_id,C.pic,B.n_qx,B.n_jl,B.n_ll,B.n_mj,B.n_level ,B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.ap,B.df,B.hp,B.sp,B.mp,B.a_qx,B.a_jl,B.a_ll,B.a_mj ,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.wood,C.level ,B.xq_1,B.xq_2,B.xq_3   from  xiyou_shop_sh_arming as A, xiyou_arming as B, xiyou_arming_class as C where A.id=? and A.arming_id=B.id and B.class_id=C.class_id and A.state=1 ");
 
       pstmt.setInt(1, id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("arming_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDesc(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setPic(Tools.getString_ISO_8859_1_to_gbk(rs.getString("pic")));
         bean.setUser_id(rs.getInt("user_id"));
         bean.setPrice(rs.getInt("price"));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setType(rs.getInt("type_id"));
         bean.setWeight(rs.getInt("weight"));
         bean.setLevel(rs.getInt("level"));
 
         bean.setN_qx(rs.getInt("n_qx"));
         bean.setN_jl(rs.getInt("n_jl"));
         bean.setN_ll(rs.getInt("n_ll"));
         bean.setN_mj(rs.getInt("n_mj"));
         bean.setN_level(rs.getInt("n_level"));
 
         bean.setK_wl(rs.getInt("k_wl"));
         bean.setK_xi(rs.getInt("k_xi"));
         bean.setK_feng(rs.getInt("k_feng"));
         bean.setK_luan(rs.getInt("k_luan"));
         bean.setK_wei(rs.getInt("k_wei"));
         bean.setK_fa(rs.getInt("k_fa"));
         bean.setK_yao(rs.getInt("k_yao"));
         bean.setK_du(rs.getInt("k_du"));
 
         bean.setAp(rs.getInt("ap"));
         bean.setDf(rs.getInt("df"));
         bean.setHp(rs.getInt("hp"));
         bean.setMp(rs.getInt("mp"));
         bean.setSp(rs.getInt("sp"));
 
         bean.setA_qx(rs.getInt("a_qx"));
         bean.setA_jl(rs.getInt("a_jl"));
         bean.setA_ll(rs.getInt("a_ll"));
         bean.setA_mj(rs.getInt("a_mj"));
         bean.setSh_id(id);
 
         bean.setR_mz(rs.getInt("r_mz"));
 
         bean.setR_bj(rs.getInt("r_bj"));
         bean.setR_fj(rs.getInt("r_fj"));
         bean.setR_zm(rs.getInt("r_zm"));
         bean.setR_mf(rs.getInt("r_mf"));
         bean.setR_fz(rs.getInt("r_fz"));
         bean.setR_hb(rs.getInt("r_hb"));
 
         bean.setXq_1(rs.getInt("xq_1"));
         bean.setXq_2(rs.getInt("xq_2"));
         bean.setXq_3(rs.getInt("xq_3"));
 
         bean.setWood(rs.getInt("wood"));
 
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
 
   public static Arming_Bean getSHArmingLogBean(int id, int site_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.arming_id, A.price,A.user_id,A.state,C.name,C.weight,C.descr,C.type_id,C.base_id,C.pic,B.n_qx,B.n_jl,B.n_ll,B.n_mj,B.n_level ,B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj ,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.xq_1,B.xq_2,B.xq_3,B.wood     from  xiyou_shop_sh_arming as A, xiyou_arming as B, xiyou_arming_class as C where A.id=? and A.arming_id=B.id and B.class_id=C.class_id  ");
 
       pstmt.setInt(1, id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("arming_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setDesc(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setUser_id(rs.getInt("user_id"));
         bean.setPrice(rs.getInt("price"));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setType(rs.getInt("type_id"));
         bean.setWeight(rs.getInt("weight"));
         bean.setPic(Tools.getString_ISO_8859_1_to_gbk(rs.getString("pic")));
 
         bean.setN_qx(rs.getInt("n_qx"));
         bean.setN_jl(rs.getInt("n_jl"));
         bean.setN_ll(rs.getInt("n_ll"));
         bean.setN_mj(rs.getInt("n_mj"));
         bean.setN_level(rs.getInt("n_level"));
 
         bean.setK_wl(rs.getInt("k_wl"));
         bean.setK_xi(rs.getInt("k_xi"));
         bean.setK_feng(rs.getInt("k_feng"));
         bean.setK_luan(rs.getInt("k_luan"));
         bean.setK_wei(rs.getInt("k_wei"));
         bean.setK_fa(rs.getInt("k_fa"));
         bean.setK_yao(rs.getInt("k_yao"));
         bean.setK_du(rs.getInt("k_du"));
 
         bean.setAp(rs.getInt("ap"));
         bean.setDf(rs.getInt("df"));
         bean.setHp(rs.getInt("hp"));
         bean.setMp(rs.getInt("mp"));
         bean.setSp(rs.getInt("sp"));
 
         bean.setA_qx(rs.getInt("a_qx"));
         bean.setA_jl(rs.getInt("a_jl"));
         bean.setA_ll(rs.getInt("a_ll"));
         bean.setA_mj(rs.getInt("a_mj"));
         bean.setSh_id(id);
 
         bean.setR_mz(rs.getInt("r_mz"));
 
         bean.setR_bj(rs.getInt("r_bj"));
         bean.setR_fj(rs.getInt("r_fj"));
         bean.setR_zm(rs.getInt("r_zm"));
         bean.setR_mf(rs.getInt("r_mf"));
         bean.setR_fz(rs.getInt("r_fz"));
         bean.setR_hb(rs.getInt("r_hb"));
 
         bean.setXq_1(rs.getInt("xq_1"));
         bean.setXq_2(rs.getInt("xq_2"));
         bean.setXq_3(rs.getInt("xq_3"));
 
         bean.setWood(rs.getInt("wood"));
 
         bean.setState(rs.getInt("state"));
 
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
 
   public static String buy_SH_Arming(int shid, int user_id, int site_id, String sid)
   {
     String str = "";
 
     Arming_Bean ab = ArmingShopLogic.getSHArmingBean(shid, site_id);
 
     if (ab == null)
     {
       return "您查询的装备已不存在，请返回";
     }
 
     if (TempLogic.getUserSpace(sid) < ab.getWeight())
     {
       return "您的无法携带想要购买的物品，请返回";
     }
 
     if (TempLogic.getUserMoney(user_id) < ab.getPrice())
     {
       return "您的资金不足，请返回";
     }
 
     int r = update_SH_Arming_State(shid, 2);
     if (r < 1)
     {
       return "系统忙请稍后再试 !";
     }
 
     r = add_User_Arming(ab.getId(), user_id, ab.getWeight());
 
     if (r < 0)
     {
       return "系统忙请稍后再试!";
     }
 
     TempLogic.userAddMoney(user_id, -ab.getPrice(), 7, ab.getId(), 1);
     TempLogic.userAddMoney(ab.getUser_id(), (int)(ab.getPrice() * 0.95F), 7, ab.getId(), 1);
 
     str = "您已成功以" + ab.getPrice() + "两购买了1个" + ab.getName() + "。您还剩下" + TempLogic.getUserMoney(user_id) + "两";
 
     ChatLogic.addPrivateChat(1000, "系统", ab.getUser_id(), "", "您寄售的" + ab.getName() + "已" + ab.getPrice() + "两的价格成功出售.");
 
     GoodsDAO.saveLog_Arming(user_id, ab.getId(), 6);
 
     ArmingShopLogic.clearSHBuf(ab.getType(), site_id);
     ArmingShopLogic.clearSHBufByUser(site_id, ab.getUser_id());
     return str;
   }
 
   private static int update_SH_Arming_State(int shid, int state)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_shop_sh_arming set state=? , update_date=now() where id=?");
 
       pstmt.setInt(1, state);
       pstmt.setInt(2, shid);
 
       int r = pstmt.executeUpdate();
 
       return r;
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return 0;
   }
 
   public static String sell_SH_Arming(int aid, int user_id, int price, int site)
   {
     String str = "";
 
     if (price < 1)
     {
       return "您输入价格错误";
     }
 
     if (TempLogic.getUserMoney(user_id) < 300)
     {
       return "您身上的银两不足缴纳寄售费";
     }
 
     Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid, user_id);
 
     if (ab == null)
     {
       return "您选择的装备不存在，请返回";
     }
 
     int r = create_SH_Arming(aid, user_id, price, site);
 
     if (r < 1)
     {
       return "系统忙请稍后再试 !";
     }
 
     de_User_Arming(ab.getId(), user_id);
 
     TempLogic.userAddMoney(user_id, -300, 8, aid, 1);
 
     str = "您已成功以" + price + "两寄售了1个" + ab.getName();
 
     ArmingShopLogic.clearSHBuf(ab.getType(), site);
     return str;
   }
 
   private static int create_SH_Arming(int aid, int user_id, int price, int site)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_shop_sh_arming (arming_id,site,price,user_id,creation_date,state,update_date)values(?,?,?,?,now(),1,now())");
 
       pstmt.setInt(1, aid);
       pstmt.setInt(2, site);
       pstmt.setInt(3, price);
       pstmt.setInt(4, user_id);
 
       int r = pstmt.executeUpdate();
 
       return r;
     }
     catch (Exception e) {
       e.printStackTrace();
     }
     finally {
       try {
         pstmt.close();
       } catch (Exception localException5) {
       }
       try {
         con.close();
       } catch (Exception localException6) {
       }
     }
     return 0;
   }
 
   public static int de_User_Arming(int aid, int user)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("delete from  xiyou_user_arming where arming_id=? and user_id=?");
 
       pstmt.setInt(1, aid);
       pstmt.setInt(2, user);
 
       int r = pstmt.executeUpdate();
 
       if (r <= 0)
       {
         return -1;
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -1;
     }
     finally {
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
     catch (Exception localException8)
     {
     }
 
     GoodsDAO.updateUserWeight(user);
 
     ArmingLogic.clearUserArmingBuf(user, aid);
     ArmingLogic.clearUserArmingsBuf(user);
     return 1;
   }
 
   public static ArrayList<Arming_Bean> getUserSHArmingLogList(int site, int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select C.id,A.price,A.user_id,B.name,B.level,B.type_id,B.base_id ,A.id as sh_id,A.creation_date,A.state  from xiyou_shop_sh_arming as A , xiyou_arming_class as B  , xiyou_arming as C where A.arming_id=C.id and  C.class_id=B.class_id  and  A.site=? and A.user_id=? and A.state=1  ");
 
       pstmt.setInt(1, site);
       pstmt.setInt(2, userid);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setPrice(rs.getInt("price"));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setType(rs.getInt("type_id"));
         bean.setLevel(rs.getInt("level"));
         bean.setSh_id(rs.getInt("sh_id"));
         bean.setCreation_date(rs.getTimestamp("creation_date"));
         bean.setState(rs.getInt("state"));
 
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
 
   public static String cancel_shc_sell(int shid, int user_id, int site)
   {
     String str = "";
 
     Arming_Bean ab = ArmingShopLogic.getSHArmingBean(shid, user_id);
 
     if (ab == null)
     {
       return "您选择的寄售装备不存在，请返回";
     }
 
     int r = update_SH_Arming_State(shid, 3);
 
     if (r < 1)
     {
       return "系统忙请稍后再试 !";
     }
 
     add_User_Arming(ab.getId(), user_id, ab.getWeight());
 
     str = "您已成功撤销" + ab.getName() + "的寄售";
 
     ArmingShopLogic.clearSHBuf(ab.getType(), site);
     return str;
   }
 
   public static void check_sh_sell_arming()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id,arming_id,user_id  from xiyou_shop_sh_arming  where TO_DAYS(now())-TO_DAYS(creation_date)>7 and state=1  ");
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int id = rs.getInt("id");
         int arming_id = rs.getInt("arming_id");
         int user_id = rs.getInt("user_id");
         Arming_Bean ab = ArmingLogic.getArmingBeanByID(arming_id);
         if (ab != null)
         {
           int r = update_SH_Arming_State(id, 3);
 
           if (r > -1)
           {
             add_User_Arming(arming_id, user_id, ab.getWeight());
             ArmingLogic.SaveUserArming(user_id, arming_id);
             ChatLogic.addPrivateChat(1000, "系统", user_id, "", "您在武器店中寄售的" + ab.getName() + "由于一周内没有售出,寄售已撤销,装备已发往您馆驿中的仓库");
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
       }
       catch (Exception localException6)
       {
       }
     }
   }
 
   public static String buy_Arming_suit(int armingid, int user_id, int count, String sid)
   {
     String str = "";
 
     Arming_Bean ab = ArmingLogic.getArmingClass(armingid);
     boolean has_dhj = false;
 
     if (ab == null) {
       return "操作错误，请您正常游戏";
     }
     if (!ArmingLogic.userArmingIsSuit(ab.getId(), ab.getLevel() - 1)) {
       return "操作错误，请您正常游戏";
     }
 
     if (TempLogic.getUserSpace(sid) < ab.getWeight() * count)
     {
       return "您的负重不够无法携带想要购买的物品";
     }
 
     int price = 98;
 
     if (count == 1) {
       if (Goods_Logic.getUserGoodsCount(user_id, 416) > 0) {
         price /= 2;
         if (TempLogic.getUserGold(user_id) < price) {
           return "您的资金不足，请返回重新输入";
         }
       }
       else if (TempLogic.getUserGold(user_id) < price) {
         return "您的资金不足，请返回重新输入";
       }
     }
     else {
       return "购买数量错误，请返回重新输入";
     }
 
     int r = create_Arming_For_User(ab, count, user_id, 1);
     if (r < 0)
     {
       return "系统忙请稍后再试!";
     }
 
     ArmingDAO.updateUserAlreadyHaveArmingClassID(user_id, ab.getType(), ab.getId(), ab.getLevel() - 1);
     ArmingLogic.clearUserHasBuyOrUpArmclass(user_id, ab.getLevel() - 1);
     if (price == 49) {
       Goods_Logic.userAddGoods(user_id, 416, -1, 4);
     }
     TempLogic.userAddGold(user_id, -price, 100, ab.getId(), count - 1);
     if (price == 49)
       str = "您已成功以" + price + "金砖购买了" + count + "个原价98金砖的" + ab.getName() + "。您还剩下" + TempLogic.getUserGold(user_id) + "金砖";
     else {
       str = "您已成功以" + price + "金砖购买了" + count + "个" + ab.getName() + "。您还剩下" + TempLogic.getUserGold(user_id) + "金砖";
     }
 
     return str;
   }
 
   public static String lvlup_Arming_suit(int uparmingclassid, int user_id, int count, String sid, int oldarmid, int lvl) {
     String str = "";
 
     Arming_Bean upab = ArmingLogic.getArmingClass(uparmingclassid);
     Arming_Bean myab = ArmingLogic.getArmingBeanByID(oldarmid, user_id);
     if (myab == null) {
       return "系统错误，请稍后再次尝试";
     }
     if (!ArmingLogic.userArmingIsSuit(myab.getClass_id(), myab.getLevel() - 1)) {
       return "操作错误，请您正常游戏";
     }
 
     if ((upab.getLevel() - 1 != lvl) || (oldarmid == 0)) {
       return "系统错误，请稍后再次尝试";
     }
     if (!ArmingLogic.userArmingIsSuit(upab.getId(), upab.getLevel() - 1)) {
       return "操作错误，请您正常游戏";
     }
 
     boolean has_dhj = false;
 
     int price = 0;
 
     if (upab.getLevel() == 2)
       price = 198;
     else if (upab.getLevel() == 3)
       price = 398;
     else if (upab.getLevel() == 4)
       price = 598;
     else if (upab.getLevel() == 5) {
       price = 998;
     }
 
     if (price == 0) {
       return "系统错误，请稍后再次尝试";
     }
 
     if (TempLogic.getUserSpace(sid) < upab.getWeight() * count)
     {
       return "您的负重不足,请到童子处存放您的多余的物品";
     }
 
     if (count == 1)
     {
       if (TempLogic.getUserGold(user_id) < price) {
         return "您的资金不足！";
       }
     }
     else {
       return "购买数量错误，请返回重新输入";
     }
 
     boolean can = ArmingLogic.userArmingIsInBody(myab.getId(), user_id);
     if (can) {
       ArmingLogic.unfixArming(user_id, myab.getType(), sid);
     }
     ArmingLogic.chuckArming(user_id, myab.getType(), myab.getId());
 
     int r = create_Arming_For_User(upab, count, user_id, 1);
     if (r < 0)
     {
       return "系统忙请稍后再试!";
     }
 
     ArmingDAO.updateUserAlreadyHaveArmingClassID(user_id, upab.getType(), upab.getId(), upab.getLevel() - 1);
     ArmingLogic.clearUserHasBuyOrUpArmclass(user_id, upab.getLevel() - 1);
     TempLogic.userAddGold(user_id, -price, 101, uparmingclassid, count);
     str = "您已花费" + price + "金砖升级了" + myab.getName() + "为" + upab.getName() + "。您还剩下" + TempLogic.getUserGold(user_id) + "金砖";
 
     return str;
   }
 
   private static int create_BinDing_Arming_For_User(Arming_Bean ab_class, int count, int user, int type, boolean has_dhj)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     int new_id = -1;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       for (int i = 0; i < count; i++)
       {
         Arming_Bean ab = ArmingLogic.setRndAtt(ab_class.clone());
         pstmt = con.prepareStatement("insert into xiyou_arming (class_id,n_qx,n_jl,n_ll,n_mj,k_wl,k_xi,k_feng,k_luan,k_wei,k_fa,k_yao,k_du,k_ll,ap,df,hp,mp,sp,a_qx,a_jl,a_ll,a_mj,type_id,base_id,creation_date ,r_mz,r_bj,r_fj,r_zm,r_mf,r_fz,r_hb ,n_level,wood  )  values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?,?,?)");
 
         pstmt.setInt(1, ab.getId());
         pstmt.setInt(2, ab.getN_qx());
         pstmt.setInt(3, ab.getN_jl());
         pstmt.setInt(4, ab.getN_ll());
         pstmt.setInt(5, ab.getN_mj());
 
         pstmt.setInt(6, ab.getK_wl());
         pstmt.setInt(7, ab.getK_xi());
         pstmt.setInt(8, ab.getK_feng());
         pstmt.setInt(9, ab.getK_luan());
         pstmt.setInt(10, ab.getK_wei());
         pstmt.setInt(11, ab.getK_fa());
         pstmt.setInt(12, ab.getK_yao());
         pstmt.setInt(13, ab.getK_du());
         pstmt.setInt(14, ab.getK_ll());
 
         pstmt.setInt(15, ab.getAp());
         pstmt.setInt(16, ab.getDf());
         pstmt.setInt(17, ab.getHp());
         pstmt.setInt(18, ab.getMp());
         pstmt.setInt(19, ab.getSp());
 
         pstmt.setInt(20, ab.getA_qx());
         pstmt.setInt(21, ab.getA_jl());
         pstmt.setInt(22, ab.getA_ll());
         pstmt.setInt(23, ab.getA_mj());
 
         pstmt.setInt(24, ab.getType());
         pstmt.setInt(25, ab.getBase_id());
 
         pstmt.setInt(26, ab.getR_mz());
 
         pstmt.setInt(27, ab.getR_bj());
         pstmt.setInt(28, ab.getR_fj());
         pstmt.setInt(29, ab.getR_zm());
         pstmt.setInt(30, ab.getR_mf());
         pstmt.setInt(31, ab.getR_fz());
         pstmt.setInt(32, ab.getR_hb());
         pstmt.setInt(33, ab.getN_level());
         if (ab.getType() == 4) {
           if ((ab.getId() != 548) && (ab.getId() != 554) && 
             (ab.getId() != 560) && (ab.getId() != 566) && 
             (ab.getId() != 572))
             ab.setWood(new Random().nextInt(5));
           else {
             ab.setWood(ab_class.getWood());
           }
         }
         pstmt.setInt(34, ab.getWood());
         int r = pstmt.executeUpdate();
         pstmt.close();
 
         if (r <= 0)
         {
           return -1;
         }
 
         pstmt = con.prepareStatement("select max(id) as m from xiyou_arming ");
         rs = pstmt.executeQuery();
 
         if (rs.next()) {
           new_id = rs.getInt("m");
         }
 
         rs.close();
         pstmt.close();
 
         String sid = Session.getSession(user).getSid();
 
         if (add_User_Arming(new_id, user, ab_class.getWeight()) < 0) {
           return -1;
         }
 
         GoodsDAO.saveLog_Arming(user, new_id, type);
 
         if ((!has_dhj) || (i != 0)) {
           BdSilverLogic.updateGoodsToBinDing(BdSilverLogic.BD_ARMING, new_id);
         }
       }
 
     }
     catch (Exception e)
     {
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
       catch (Exception localException12) {
       }
     }
     return new_id;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.ArmingShopDAO
 * JD-Core Version:    0.6.2
 */