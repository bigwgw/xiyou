 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.User_Arming_Profile_Bean;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.ForgeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.manager.Session;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class ForgeDAO
 {
   public static final String SELECT_ARMING_LIST = "select class_id,name,roletype from xiyou_arming_class where type_id=? and base_id=? and is_lock=0 order by level ";
   public static final String SELECT_ARMING_DETAIL = "select * from xiyou_arming_class where class_id=?";
   public static final String INSERT_NEW_ARMING_OBJ = "insert into xiyou_arming (class_id,n_qx,n_jl,n_ll,n_mj,k_wl,k_xi,k_feng,k_luan,k_wei,k_fa,k_yao,k_du,k_ll,ap,df,hp,mp,sp,a_qx,a_jl,a_ll,a_mj,type_id,base_id,creation_date ,r_mz,r_bj,r_fj,r_zm,r_mf,r_fz,r_hb,n_level,wood)  values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?,?,?)";
   public static final String SELECT_MAX_ARMING_ID = "select max(id) as m from xiyou_arming ";
   public static final String INSERT_USER_ARMING = "insert into xiyou_user_arming (user_id,arming_id,weight,creation_date) values (?,?,?,now())";
   public static final String SELECT_USER_ARMING_LIST_BY_TYPE = "select B.id,C.name,C.base_id from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and (C.type_id=? or C.type_id=? ) and C.level=?";
   public static final String SELECT_USER_ARMING_LIST_BY_LEVLE = "select B.id,C.name,C.base_id,C.type_id from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and C.level=?";
 
   public static ArrayList<Arming_Bean> getArmingList(int type, int base)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select class_id,name,roletype from xiyou_arming_class where type_id=? and base_id=? and is_lock=0 order by level ");
 
       pstmt.setInt(1, type);
       pstmt.setInt(2, base);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("class_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setRoletype(rs.getInt("roletype"));
 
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
 
   public static Arming_Bean getArmingDetail(int id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from xiyou_arming_class where class_id=?");
 
       pstmt.setInt(1, id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("class_id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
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
 
   public static synchronized int forgeMergeArming(int first, int second, int action, int user_id, String sid)
   {
     Session ses = Session.getSession(sid);
     if (ses != null) {
       if (ses.getAttribute("forgeMergeArming") != null) {
         long lasttime = (System.currentTimeMillis() - ((Long)ses.getAttribute("forgeMergeArming")).longValue()) / 1000L;
         if (lasttime < 3L) {
           return -4;
         }
       }
       ses.setAttribute("forgeMergeArming", Long.valueOf(System.currentTimeMillis()));
       Goods_Bean mgb = Goods_Logic.getGoodsInfo(first);
       int type = 0;
       int price = ForgeLogic.getMergePrice(mgb.getLevel() + 1);
       if (TempLogic.getUserMoney(user_id) < price)
       {
         return -1;
       }
       if (Goods_Logic.getMyGoods(user_id, first) == null) {
         return -2;
       }
 
       if (action == 1) {
         MyGoodsBean mgb2 = Goods_Logic.getMyGoods(user_id, second);
         if (mgb == null) {
           return -2;
         }
         if (mgb2.getNum() < 2) {
           return -2;
         }
 
         if ((Goods_Logic.userAddGoods(user_id, first, -1, 20) == 1) && 
           (Goods_Logic.userAddGoods(user_id, second, -1, 20) == 1) && 
           (TempLogic.userAddMoney(user_id, 0 - price, 15, first + 1, 1) == 1))
           Goods_Logic.userAddGoods(user_id, first + 1, 1, 20);
         else
           return -2;
       }
       else
       {
         Arming_Bean bean = ArmingLogic.getArmingBeanByID(second, user_id);
         if (bean == null) {
           return -2;
         }
         type = bean.getType();
 
         if ((Goods_Logic.userAddGoods(user_id, first, -1, 20) == 1) && 
           (ArmingLogic.chuckArming(user_id, type, second) == 1) && 
           (TempLogic.userAddMoney(user_id, 0 - price, 15, first + 1, 1) == 1))
           Goods_Logic.userAddGoods(user_id, first + 1, 1, 20);
         else {
           return -2;
         }
 
       }
 
       return 1;
     }
     return -9;
   }
 
   public static int forgeMakeArming(int armingid, int count, int user_id, String sid, int wood)
   {
     Session ses = new Session(sid);
     if (ses == null) {
       return -4;
     }
     if (ses.getAttribute("LAST_MAKE_ARMING_TIME") != null) {
       long time = ((Long)ses.getAttribute("LAST_MAKE_ARMING_TIME")).longValue();
       if (System.currentTimeMillis() - time < 3000L) {
         return -4;
       }
 
     }
 
     Arming_Bean ab = ForgeLogic.getArmingDetail(armingid);
     int price = ForgeLogic.getForgePrice(ab.getLevel());
 
     int arminggoodsid = ForgeLogic.getForgeArmingGoods(ab);
 
     if (Goods_Logic.getMyGoods(user_id, arminggoodsid) == null)
     {
       return -1;
     }
     if (TempLogic.getUserSpace(sid) - 1 < ab.getWeight())
     {
       return -2;
     }
 
     if (TempLogic.getUserMoney(user_id) < price)
     {
       return -3;
     }
     if (ab.getType() != 4) {
       wood = -1;
     }
 
     int gr = Goods_Logic.userAddGoods(user_id, arminggoodsid, -1, 21);
     int r = -4;
     if (gr == 1)
     {
       if (TempLogic.userAddMoney(user_id, 0 - ForgeLogic.getForgePrice(ab.getLevel()), 19, armingid, 0) == 1) {
         ses.setAttribute("LAST_MAKE_ARMING_TIME", Long.valueOf(System.currentTimeMillis()));
         r = create_Arming_For_User(ab, count, user_id, wood);
         if (r < 0)
           return -4;
       }
       else
       {
         return -3;
       }
     }
     return r;
   }
 
   private static int create_Arming_For_User(Arming_Bean ab, int count, int user, int wood) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int new_id = 0;
 
     ab = ArmingLogic.setRndAtt(ab.clone());
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       for (int i = 0; i < count; i++) { pstmt = con.prepareStatement("insert into xiyou_arming (class_id,n_qx,n_jl,n_ll,n_mj,k_wl,k_xi,k_feng,k_luan,k_wei,k_fa,k_yao,k_du,k_ll,ap,df,hp,mp,sp,a_qx,a_jl,a_ll,a_mj,type_id,base_id,creation_date ,r_mz,r_bj,r_fj,r_zm,r_mf,r_fz,r_hb,n_level,wood)  values(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,now(),?,?,?,?,?,?,?,?,?)");
 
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
 
         pstmt.setInt(34, wood);
 
         int r = pstmt.executeUpdate();
         pstmt.close();
 
         if (r <= 0);
         do { return -1;
 
           pstmt = con.prepareStatement("select max(id) as m from xiyou_arming ");
           rs = pstmt.executeQuery();
 
           if (rs.next()) {
             new_id = rs.getInt("m");
           }
 
           rs.close();
           pstmt.close();
         }
         while (add_User_Arming(new_id, user, ab.getWeight()) < 0);
 
         GoodsDAO.saveLog_Arming(user, new_id, 2);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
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
     finally
     {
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
       catch (Exception localException9) {
       }
     }
     return new_id;
   }
 
   private static int add_User_Arming(int aid, int user, int weight)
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
         return -1;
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
     catch (Exception localException8) {
     }
     GoodsDAO.updateUserWeight(user);
 
     return 1;
   }
 
   public static ArrayList<Arming_Bean> getUserArmingListbyLevel(int type1, int type2, int level, int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     User_Arming_Profile_Bean pf = ArmingLogic.getUserProfile(userid);
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.id,C.name,C.base_id from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and (C.type_id=? or C.type_id=? ) and C.level=?");
 
       pstmt.setInt(1, userid);
       pstmt.setInt(2, type1);
       pstmt.setInt(3, type2);
       pstmt.setInt(4, level);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setBase_id(rs.getInt("base_id"));
 
         if ((bean.getId() != pf.getBody()) && (bean.getId() != pf.getFoot()) && (bean.getId() != pf.getHead()) && (bean.getId() != pf.getLeft_hand()) && (bean.getId() != pf.getNeck()) && 
           (bean.getId() != pf.getRight_hand()))
           list.add(bean);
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
 
   public static ArrayList<Arming_Bean> getUserArmingListbyLevel(int level, int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     User_Arming_Profile_Bean pf = ArmingLogic.getUserProfile(userid);
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.id,C.name,C.base_id,C.type_id from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and C.level=?");
 
       pstmt.setInt(1, userid);
       pstmt.setInt(2, level);
 
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setType(rs.getInt("type_id"));
 
         if ((bean.getId() != pf.getBody()) && (bean.getId() != pf.getFoot()) && (bean.getId() != pf.getHead()) && (bean.getId() != pf.getLeft_hand()) && (bean.getId() != pf.getNeck()) && 
           (bean.getId() != pf.getRight_hand()))
           list.add(bean);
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.ForgeDAO
 * JD-Core Version:    0.6.2
 */