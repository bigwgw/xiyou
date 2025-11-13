 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.Armingsuit;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.User_Arming_Profile_Bean;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.Hashtable;
 
 public class ArmingDAO
 {
   public static final String UPDATE_ARMIN_USER = "update xiyou_user_arming set user_id = ? where arming_id = ?";
   public static final String SELECT_USER_PROFILE = "select head,neck,left_hand,right_hand,body,foot from xiyou_user_arming_profile where user_id=? ";
   public static final String SELECT_USER_TYPE_INFO = "select B.type_id,count(B.id) as count  from xiyou_user_arming as A , xiyou_arming as B  where A.state=1 and A.user_id=? and  A.arming_id=B.id  group by B.type_id ";
   public static final String SELECT_USER_ARMING_LIST_BY_TYPE = "select B.id,C.name,C.base_id,C.level  from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and C.type_id=? order  by C.level desc";
   public static final String SELECT_USER_ARMING_LIST = "select B.id,C.name,C.class_id,C.base_id,C.level,C.is_lock,C.pic,C.descr, B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.k_ll,B.k_ss,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj,B.r_mz,B.r_bj,B.lj_count,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.r_lj,B.xq_1,B.xq_2,B.xq_3 ,B.is_bd from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id order  by C.level";
   public static final String SELECT_USER_PACK_ARMING_LIST = "select B.*,C.* from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id order  by C.type_id,C.level";
   public static final String SELECT_INN_USER_ARMING_LIST = "select B.id,C.name,C.base_id,C.level,C.pic from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=2 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id order  by C.level desc";
   public static final String SELECT_USER_ARMING_BY_ID = "select B.id,C.name,C.type_id,C.base_id,C.pic,C.descr,C.level,C.weight,B.class_id,B.n_qx,B.n_jl,B.n_ll,B.n_mj,B.n_level, B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.k_ll,B.k_ss,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.r_lj,B.lj_count,B.xq_1,B.xq_2,B.xq_3,B.c_user,B.wood,C.is_lock ,B.is_bd  from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and B.id=? ";
   public static final String SELECT_USER_ARMING_BY_ID_NO_STATE = "select B.id,C.name,C.type_id,C.base_id,C.pic,C.descr,C.level,C.weight,B.n_qx,B.n_jl,B.n_ll,B.n_mj,B.n_level, B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.k_ll,B.k_ss,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.lj_count ,B.xq_1,B.xq_2,B.xq_3,B.wood   from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where  A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and B.id=? ";
   public static final String SELECT_INN_USER_ARMING_BY_ID = "select B.id,C.name,C.type_id,C.base_id,C.pic,C.descr,C.level,C.weight,B.n_qx,B.n_jl,B.n_ll,B.n_mj,B.n_level, B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.k_ll,B.k_ss,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj,B.r_lj,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.lj_count,B.xq_1,B.xq_2,B.xq_3,B.wood    from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=2 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and B.id=? ";
   public static final String SELECT_USER_ARMING_BY_ID_2 = "select B.id,C.name,C.type_id,C.base_id,C.pic,C.descr,C.level,C.weight,B.class_id,B.n_qx,B.n_jl,B.n_ll,B.n_mj,B.n_level,B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.k_ll,B.k_ss,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_lj,B.lj_count,B.r_hb ,B.xq_1,B.xq_2,B.xq_3,B.wood ,B.c_user from xiyou_arming as B ,xiyou_arming_class as C where B.class_id=C.class_id and B.id=? ";
   public static final String INSERT_INTO_USER_PROFILE = "insert into xiyou_user_arming_profile (user_id)values(?) ";
   public static final String UPDATE_USER_PROFILE_1 = "update xiyou_user_arming_profile set ";
   public static final String UPDATE_USER_PROFILE_2 = " where user_id=? ";
   public static final String DEL_USER_ARMING = " delete from xiyou_user_arming   where user_id=? and arming_id=? ";
   public static final String DEL_ARMING = " delete from xiyou_arming   where id=? ";
   public static final String UPDATE_USER_ARMING_STATE = "update xiyou_user_arming  set state=? where arming_id=?";
   public static final String SELECT_ARMING_CLASS = "select * from `xiyou_arming_class` where class_id = ?";
   public static final String GET_USER_ARMING_BY_CLASSID = "select B.id,B.type_id,C.name,C.base_id from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and C.class_id=?";
   public static final String SELECT_USER_STONE_LIST_BY_UID = "select A.id,A.type,A.k_type,A.level  from xiyou_stone as A ,xiyou_user_stone as B where B.user_id=? and B.s_id=A.id order  by A.level desc";
   public static final String SELECT_USER_STONE_BY_ID = "select A.id,A.type,A.k_type,A.level  from xiyou_stone as A ,xiyou_user_stone as B where B.user_id=? and B.s_id=? and B.s_id=A.id ";
   public static final String SELECT_USER_STONE_BY_TYPE = "select A.id,A.type,A.k_type,A.level  from xiyou_stone as A ,xiyou_user_stone as B where B.user_id=? and  A.type=? and A.level = ? and B.s_id=A.id";
   public static final String SELECT_STONE_BY_ID = "select id,type,k_type,level  from xiyou_stone where id=? ";
   public static final String DEL_USER_STONE = " delete from xiyou_user_stone   where user_id=? and s_id=? ";
   public static final String DEL_STONE = " delete from xiyou_stone   where id=? ";
   public static final String UPDATE_DEL_STONE = "update xiyou_stone set state=3 where id=? ";
   public static final String SELECT_USER_ARMING_LIST_CAN_XQ = "select B.id,C.name,C.base_id,C.level,C.type_id,C.class_id from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and (B.xq_1=0 or B.xq_2=0 or B.xq_3=0 )and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id order  by C.level";
   public static final String UPDATE_ARMIN_FOR_XQ = "update xiyou_arming set user_id = ? where arming_id = ?";
   public static final String INSERT_STONE = "insert into xiyou_stone (type,k_type,level,creation_date)values(?,?,?,now())";
   public static final String SELECT_STONE_MAXID = "select max(id) as m from xiyou_stone";
   public static final String INSERT_STONE_LOG = "insert into xiyou_log_stone (user_id,s_id,lvl,log_type,creation_date)values(?,?,?,?,now())";
   public static final String IF_STONE_HAD_BEEN_XQ = "select * from xiyou_log_stone where s_id = ? and log_type = 17";
   public static final String SELECT_STONE_LOG = "select a.user_id,a.s_id,a.lvl,a.log_type,b.name,a.creation_date from xiyou_log_stone as a ,xiyou_log_stone_type as b  where a.user_id = ? and a.log_type = b.type order by a.creation_date desc limit ?,15";
   public static final String INSERT_USER_STONE = "insert into xiyou_user_stone (s_id,user_id,state,creation_date)values(?,?,1,now())";
   private static final String INSERT_ARMING_ZB_LOG = "insert into xiyou_log_zb_zs(from_user,to_user,c_id,creation_date,type,managerid)values(?,?,?,now(),?,1)";
   private static final String SELECT_ARMING_ZS_LOG = "SELECT * from xiyou_log_zb_zs where c_id = ? order by creation_date desc";
   private static final String INSERT_ARMING_STONE_LOG = "insert into xiyou_log_bs_zs(from_user,to_user,s_id,creation_date,type)values(?,?,?,now(),?)";
   private static final String SELECT_ARMING_STONE_LOG = "SELECT * from xiyou_log_bs_zs where s_id = ? order by creation_date desc";
   public static final String UPDATE_STONE_USER = "update xiyou_user_stone set user_id = ? where s_id = ?";
   public static final String SELECT_CHECK_STONE_XQ = "select xq_1,xq_2,xq_3 from xiyou_arming where xq_1=? and xq_1=xq_2";
   public static final String SELECT_CHECK_KA_STONE = "select a.id,c_user,name,xq_1,xq_2,xq_3,a.creation_date from xiyou_arming as a,xiyou_user_role as b where xq_1>0 and xq_1=xq_2 and c_user=b.id  order by creation_date desc limit 0,100";
 
   public static Arming_Bean getUserArmingByClassId(int class_id, int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Arming_Bean bean = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select B.id,B.type_id,C.name,C.base_id from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and C.class_id=?");
       pstmt.setInt(1, userid);
       pstmt.setInt(2, class_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         bean = new Arming_Bean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setType(rs.getInt("type_id"));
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
 
   public static Arming_Bean getArmingClass(int class_id) {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select * from `xiyou_arming_class` where class_id = ?");
       pstmt.setInt(1, class_id);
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
         bean.setK_ll(rs.getInt("k_ll"));
         bean.setK_ss(rs.getInt("k_ss"));
 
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
 
         bean.setLj_count(rs.getInt("lj_count"));
         bean.setR_lj(rs.getInt("r_lj"));
 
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
 
   public static void updateArmingUser(int aid, int roleid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_arming set user_id = ? where arming_id = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, aid);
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
 
   public static Hashtable<Integer, String> getUserTypesInfo(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Hashtable ht = new Hashtable();
 
     User_Arming_Profile_Bean pf = ArmingLogic.getUserProfile(user_id);
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.type_id,count(B.id) as count  from xiyou_user_arming as A , xiyou_arming as B  where A.state=1 and A.user_id=? and  A.arming_id=B.id  group by B.type_id ");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int type = rs.getInt("type_id");
         int count = rs.getInt("count");
         String name = com.game.xiyou.logic.ArmingShopLogic.type_names[(type - 1)];
 
         switch (type) {
         case 1:
           if (pf.getHead() > 0) {
             count--;
           }
           break;
         case 2:
           if (pf.getRight_hand() > 0) {
             count--;
           }
           break;
         case 3:
           if (pf.getBody() > 0) {
             count--;
           }
           break;
         case 4:
           if (pf.getNeck() > 0) {
             count--;
           }
           break;
         case 5:
           if (pf.getLeft_hand() > 0) {
             count--;
           }
           break;
         case 6:
           if (pf.getFoot() > 0) {
             count--;
           }
           break;
         }
 
         if (count > 0)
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
 
   public static Hashtable<Integer, Integer> getUserTypesInfoAll(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     Hashtable ht = new Hashtable();
 
     User_Arming_Profile_Bean pf = ArmingLogic.getUserProfile(user_id);
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.type_id,count(B.id) as count  from xiyou_user_arming as A , xiyou_arming as B  where A.state=1 and A.user_id=? and  A.arming_id=B.id  group by B.type_id ");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         int type = rs.getInt("type_id");
         int count = rs.getInt("count");
         String name = com.game.xiyou.logic.ArmingShopLogic.type_names[(type - 1)];
 
         if (count > 0)
           ht.put(new Integer(type), new Integer(count));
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
 
   public static User_Arming_Profile_Bean getUserProfile(int user_id)
   {
     User_Arming_Profile_Bean pf = new User_Arming_Profile_Bean();
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select head,neck,left_hand,right_hand,body,foot from xiyou_user_arming_profile where user_id=? ");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       if (rs.next())
       {
         pf.setHead(rs.getInt("head"));
         pf.setNeck(rs.getInt("neck"));
         pf.setLeft_hand(rs.getInt("left_hand"));
         pf.setRight_hand(rs.getInt("right_hand"));
         pf.setBody(rs.getInt("body"));
         pf.setFoot(rs.getInt("foot"));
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
     return pf;
   }
 
   public static ArrayList<Arming_Bean> getUserArmingList(int type, int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.id,C.name,C.base_id,C.level  from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and C.type_id=? order  by C.level desc");
 
       pstmt.setInt(1, userid);
       pstmt.setInt(2, type);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setLevel(rs.getInt("level"));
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
 
   public static ArrayList<Arming_Bean> getUserArmingListALL(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       User_Arming_Profile_Bean pf = ArmingLogic.getUserProfile(user_id);
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.id,C.name,C.class_id,C.base_id,C.level,C.is_lock,C.pic,C.descr, B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.k_ll,B.k_ss,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj,B.r_mz,B.r_bj,B.lj_count,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.r_lj,B.xq_1,B.xq_2,B.xq_3 ,B.is_bd from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id order  by C.level");
 
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setLevel(rs.getInt("level"));
         bean.setClass_id(rs.getInt("class_id"));
 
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
 
   public static ArrayList<Arming_Bean> getUserPackArmingListALL(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.*,C.* from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id order  by C.type_id,C.level");
 
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setType(rs.getInt("C.type_id"));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setPic(rs.getString("pic"));
         bean.setDesc(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setLevel(rs.getInt("level"));
         bean.setWeight(rs.getInt("weight"));
         bean.setN_qx(rs.getInt("n_qx"));
         bean.setN_jl(rs.getInt("n_jl"));
         bean.setN_ll(rs.getInt("n_ll"));
         bean.setN_mj(rs.getInt("n_mj"));
         bean.setN_level(rs.getInt("n_level"));
 
         bean.setClass_id(rs.getInt("class_id"));
 
         bean.setK_wl(rs.getInt("k_wl"));
         bean.setK_xi(rs.getInt("k_xi"));
         bean.setK_feng(rs.getInt("k_feng"));
         bean.setK_luan(rs.getInt("k_luan"));
         bean.setK_wei(rs.getInt("k_wei"));
         bean.setK_fa(rs.getInt("k_fa"));
         bean.setK_yao(rs.getInt("k_yao"));
         bean.setK_du(rs.getInt("k_du"));
         bean.setK_ll(rs.getInt("k_ll"));
         bean.setK_ss(rs.getInt("k_ss"));
 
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
 
         bean.setLj_count(rs.getInt("lj_count"));
         bean.setR_lj(rs.getInt("r_lj"));
 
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
 
         bean.setC_user(rs.getInt("c_user"));
 
         bean.setIs_lock(rs.getInt("is_lock"));
         bean.setBd_arming(rs.getInt("is_bd"));
 
         if (bean.getBd_arming() == 1) {
           bean.setName(bean.getName() + "[绑]");
         }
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
 
   public static ArrayList<Arming_Bean> getUserArmingList(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       User_Arming_Profile_Bean pf = ArmingLogic.getUserProfile(user_id);
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.id,C.name,C.class_id,C.base_id,C.level,C.is_lock,C.pic,C.descr, B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.k_ll,B.k_ss,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj,B.r_mz,B.r_bj,B.lj_count,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.r_lj,B.xq_1,B.xq_2,B.xq_3 ,B.is_bd from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id order  by C.level");
 
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setLevel(rs.getInt("level"));
         bean.setIs_lock(rs.getInt("is_lock"));
         bean.setPic(rs.getString("pic"));
         bean.setDesc(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
 
         bean.setK_wl(rs.getInt("k_wl"));
         bean.setK_xi(rs.getInt("k_xi"));
         bean.setK_feng(rs.getInt("k_feng"));
         bean.setK_luan(rs.getInt("k_luan"));
         bean.setK_wei(rs.getInt("k_wei"));
         bean.setK_fa(rs.getInt("k_fa"));
         bean.setK_yao(rs.getInt("k_yao"));
         bean.setK_du(rs.getInt("k_du"));
         bean.setK_ll(rs.getInt("k_ll"));
         bean.setK_ss(rs.getInt("k_ss"));
 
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
 
         bean.setLj_count(rs.getInt("lj_count"));
         bean.setR_lj(rs.getInt("r_lj"));
 
         bean.setR_bj(rs.getInt("r_bj"));
         bean.setR_fj(rs.getInt("r_fj"));
 
         bean.setR_zm(rs.getInt("r_zm"));
         bean.setR_mf(rs.getInt("r_mf"));
         bean.setR_fz(rs.getInt("r_fz"));
         bean.setR_hb(rs.getInt("r_hb"));
 
         bean.setXq_1(rs.getInt("xq_1"));
         bean.setXq_2(rs.getInt("xq_2"));
         bean.setXq_3(rs.getInt("xq_3"));
 
         bean.setBd_arming(rs.getInt("is_bd"));
 
         if (bean.getBd_arming() == 1) {
           bean.setName(bean.getName() + "[绑]");
         }
 
         if ((bean.getId() != pf.getBody()) && (bean.getId() != pf.getFoot()) && (bean.getId() != pf.getHead()) && (bean.getId() != pf.getLeft_hand()) && (bean.getId() != pf.getNeck()) && 
           (bean.getId() != pf.getRight_hand()))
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
 
   public static ArrayList<Arming_Bean> getInnUserArmingList(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       User_Arming_Profile_Bean pf = ArmingLogic.getUserProfile(user_id);
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.id,C.name,C.base_id,C.level,C.pic from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=2 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id order  by C.level desc");
 
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setLevel(rs.getInt("level"));
         bean.setPic(rs.getString("pic"));
         if ((bean.getId() != pf.getBody()) && (bean.getId() != pf.getFoot()) && (bean.getId() != pf.getHead()) && (bean.getId() != pf.getLeft_hand()) && (bean.getId() != pf.getNeck()) && 
           (bean.getId() != pf.getRight_hand()))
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
 
   public static Arming_Bean getArmingBeanByID(int aid, int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.id,C.name,C.type_id,C.base_id,C.pic,C.descr,C.level,C.weight,B.class_id,B.n_qx,B.n_jl,B.n_ll,B.n_mj,B.n_level, B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.k_ll,B.k_ss,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.r_lj,B.lj_count,B.xq_1,B.xq_2,B.xq_3,B.c_user,B.wood,C.is_lock ,B.is_bd  from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and B.id=? ");
 
       pstmt.setInt(1, userid);
       pstmt.setInt(2, aid);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setType(rs.getInt("type_id"));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setPic(rs.getString("pic"));
         bean.setDesc(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setLevel(rs.getInt("level"));
         bean.setWeight(rs.getInt("weight"));
         bean.setN_qx(rs.getInt("n_qx"));
         bean.setN_jl(rs.getInt("n_jl"));
         bean.setN_ll(rs.getInt("n_ll"));
         bean.setN_mj(rs.getInt("n_mj"));
         bean.setN_level(rs.getInt("n_level"));
 
         bean.setClass_id(rs.getInt("class_id"));
 
         bean.setK_wl(rs.getInt("k_wl"));
         bean.setK_xi(rs.getInt("k_xi"));
         bean.setK_feng(rs.getInt("k_feng"));
         bean.setK_luan(rs.getInt("k_luan"));
         bean.setK_wei(rs.getInt("k_wei"));
         bean.setK_fa(rs.getInt("k_fa"));
         bean.setK_yao(rs.getInt("k_yao"));
         bean.setK_du(rs.getInt("k_du"));
         bean.setK_ll(rs.getInt("k_ll"));
         bean.setK_ss(rs.getInt("k_ss"));
 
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
 
         bean.setLj_count(rs.getInt("lj_count"));
         bean.setR_lj(rs.getInt("r_lj"));
         bean.setR_bj(rs.getInt("r_bj"));
         bean.setR_fj(rs.getInt("r_fj"));
 
         bean.setR_zm(rs.getInt("r_zm"));
         bean.setR_mf(rs.getInt("r_mf"));
         bean.setR_fz(rs.getInt("r_fz"));
         bean.setR_hb(rs.getInt("r_hb"));
         bean.setR_lj(rs.getInt("r_lj"));
 
         bean.setXq_1(rs.getInt("xq_1"));
         bean.setXq_2(rs.getInt("xq_2"));
         bean.setXq_3(rs.getInt("xq_3"));
 
         bean.setC_user(rs.getInt("c_user"));
 
         bean.setIs_lock(rs.getInt("is_lock"));
 
         bean.setBd_arming(rs.getInt("is_bd"));
 
         if (bean.getBd_arming() == 1) {
           bean.setName(bean.getName() + "[绑]");
         }
 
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
 
   public static Arming_Bean getArmingBeanByIDNoState(int aid, int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.id,C.name,C.type_id,C.base_id,C.pic,C.descr,C.level,C.weight,B.n_qx,B.n_jl,B.n_ll,B.n_mj,B.n_level, B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.k_ll,B.k_ss,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.lj_count ,B.xq_1,B.xq_2,B.xq_3,B.wood   from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where  A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and B.id=? ");
 
       pstmt.setInt(1, userid);
       pstmt.setInt(2, aid);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setType(rs.getInt("type_id"));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setPic(rs.getString("pic"));
         bean.setDesc(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setLevel(rs.getInt("level"));
         bean.setWeight(rs.getInt("weight"));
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
         bean.setK_ll(rs.getInt("k_ll"));
         bean.setK_ss(rs.getInt("k_ss"));
 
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
 
         bean.setLj_count(rs.getInt("lj_count"));
         bean.setR_lj(rs.getInt("r_lj"));
 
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
 
   public static Arming_Bean getInnArmingBeanByID(int aid, int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.id,C.name,C.type_id,C.base_id,C.pic,C.descr,C.level,C.weight,B.n_qx,B.n_jl,B.n_ll,B.n_mj,B.n_level, B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.k_ll,B.k_ss,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj,B.r_lj,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.lj_count,B.xq_1,B.xq_2,B.xq_3,B.wood    from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=2 and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id and B.id=? ");
 
       pstmt.setInt(1, userid);
       pstmt.setInt(2, aid);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setType(rs.getInt("type_id"));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setPic(rs.getString("pic"));
         bean.setDesc(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setLevel(rs.getInt("level"));
         bean.setWeight(rs.getInt("weight"));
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
         bean.setK_ll(rs.getInt("k_ll"));
         bean.setK_ss(rs.getInt("k_ss"));
 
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
 
         bean.setLj_count(rs.getInt("lj_count"));
         bean.setR_lj(rs.getInt("r_lj"));
 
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
 
   public static Arming_Bean getArmingBeanByID(int aid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.id,C.name,C.type_id,C.base_id,C.pic,C.descr,C.level,C.weight,B.class_id,B.n_qx,B.n_jl,B.n_ll,B.n_mj,B.n_level,B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.k_ll,B.k_ss,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_lj,B.lj_count,B.r_hb ,B.xq_1,B.xq_2,B.xq_3,B.wood ,B.c_user from xiyou_arming as B ,xiyou_arming_class as C where B.class_id=C.class_id and B.id=? ");
 
       pstmt.setInt(1, aid);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setType(rs.getInt("type_id"));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setPic(rs.getString("pic"));
         bean.setDesc(Tools.getString_ISO_8859_1_to_gbk(rs.getString("descr")));
         bean.setLevel(rs.getInt("level"));
         bean.setWeight(rs.getInt("weight"));
         bean.setN_qx(rs.getInt("n_qx"));
         bean.setN_jl(rs.getInt("n_jl"));
         bean.setN_ll(rs.getInt("n_ll"));
         bean.setN_mj(rs.getInt("n_mj"));
         bean.setN_level(rs.getInt("n_level"));
 
         bean.setClass_id(rs.getInt("class_id"));
 
         bean.setK_wl(rs.getInt("k_wl"));
         bean.setK_xi(rs.getInt("k_xi"));
         bean.setK_feng(rs.getInt("k_feng"));
         bean.setK_luan(rs.getInt("k_luan"));
         bean.setK_wei(rs.getInt("k_wei"));
         bean.setK_fa(rs.getInt("k_fa"));
         bean.setK_yao(rs.getInt("k_yao"));
         bean.setK_du(rs.getInt("k_du"));
         bean.setK_ll(rs.getInt("k_ll"));
         bean.setK_ss(rs.getInt("k_ss"));
 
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
 
         bean.setLj_count(rs.getInt("lj_count"));
         bean.setR_lj(rs.getInt("r_lj"));
 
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
         bean.setC_user(rs.getInt("c_user"));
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
 
   public static void unfixArming(int user_id, int type)
   {
     if ((type <= 0) || (type > 6)) {
       return;
     }
 
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       String armStr = "head";
       switch (type) {
       case 1:
         armStr = "head";
         break;
       case 2:
         armStr = "right_hand";
         break;
       case 3:
         armStr = "body";
         break;
       case 4:
         armStr = "neck";
         break;
       case 5:
         armStr = "left_hand";
         break;
       case 6:
         armStr = "foot";
       }
 
       pstmt = con.prepareStatement("update xiyou_user_arming_profile set " + armStr + "=0 " + " where user_id=? ");
       pstmt.setInt(1, user_id);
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
 
   public static void eqArming(int user_id, int type, int aid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       String armStr = "head";
       switch (type) {
       case 1:
         armStr = "head";
         break;
       case 2:
         armStr = "right_hand";
         break;
       case 3:
         armStr = "body";
         break;
       case 4:
         armStr = "neck";
         break;
       case 5:
         armStr = "left_hand";
         break;
       case 6:
         armStr = "foot";
       }
 
       try
       {
         pstmt = con.prepareStatement("insert into xiyou_user_arming_profile (user_id)values(?) ");
         pstmt.setInt(1, user_id);
         pstmt.executeUpdate();
       }
       catch (Exception localException1)
       {
       }
       pstmt = con.prepareStatement("update xiyou_user_arming_profile set " + armStr + "=" + aid + " where user_id=? ");
       pstmt.setInt(1, user_id);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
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
         pstmt.close();
       } catch (Exception localException4) {
       }
       try {
         con.close();
       }
       catch (Exception localException5)
       {
       }
     }
   }
 
   public static void chuckArming(int user_id, int aid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" delete from xiyou_user_arming   where user_id=? and arming_id=? ");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, aid);
       pstmt.executeUpdate();
 
       pstmt.close();
       pstmt = con.prepareStatement(" delete from xiyou_arming   where id=? ");
       pstmt.setInt(1, aid);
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
 
   public static int updateArmingStateForInn(int user_id, int aid, int state, String sid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       Arming_Bean ab = ArmingLogic.getInnArmingBeanByID(aid, user_id);
       if (TempLogic.getUserSpace(sid) < ab.getWeight())
       {
         return -2;
       }
       if (TempLogic.getUserMoney(user_id) < 100)
       {
         return -3;
       }
       pstmt = con.prepareStatement("update xiyou_user_arming  set state=? where arming_id=?");
       pstmt.setInt(1, state);
       pstmt.setInt(2, aid);
       pstmt.executeUpdate();
       TempLogic.userAddMoney(user_id, -100, 5, aid, 1);
 
       return 1;
     } catch (Exception e) {
       e.printStackTrace();
       return -1;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException9) {
       }
       try {
         con.close();
       }
       catch (Exception localException10)
       {
       }
     }
   }
 
   public static int updateArmingStateForHome(int user_id, int aid, int state, String sid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       Arming_Bean ab = ArmingLogic.getInnArmingBeanByID(aid, user_id);
       if (TempLogic.getUserSpace(sid) < ab.getWeight())
       {
         return -2;
       }
       pstmt = con.prepareStatement("update xiyou_user_arming  set state=? where arming_id=?");
       pstmt.setInt(1, state);
       pstmt.setInt(2, aid);
       pstmt.executeUpdate();
       return 1;
     } catch (Exception e) {
       e.printStackTrace();
       return -1;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException7) {
       }
       try {
         con.close();
       }
       catch (Exception localException8)
       {
       }
     }
   }
 
   public static int updateArmingStateForHouse(int user_id, int aid, int state, String sid) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid, user_id);
       if (TempLogic.getUserSpace(sid) < ab.getWeight())
       {
         return -2;
       }
       if (TempLogic.getUserMoney(user_id) < 200)
       {
         return -3;
       }
 
       pstmt = con.prepareStatement("update xiyou_user_arming  set state=? where arming_id=?");
       pstmt.setInt(1, state);
       pstmt.setInt(2, aid);
       pstmt.executeUpdate();
       return 1;
     } catch (Exception e) {
       e.printStackTrace();
       return -1;
     } finally {
       try {
         pstmt.close();
       } catch (Exception localException9) {
       }
       try {
         con.close();
       }
       catch (Exception localException10)
       {
       }
     }
   }
 
   public static void updateArmingState(int user_id, int aid, int state) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_arming  set state=? where arming_id=?");
       pstmt.setInt(1, state);
       pstmt.setInt(2, aid);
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
 
   public static ArrayList<StoneBean> getUserStoneList(int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.id,A.type,A.k_type,A.level  from xiyou_stone as A ,xiyou_user_stone as B where B.user_id=? and B.s_id=A.id order  by A.level desc");
 
       pstmt.setInt(1, userid);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         StoneBean bean = new StoneBean();
         bean.setId(rs.getInt("id"));
         bean.setType(rs.getInt("type"));
         bean.setK_type(rs.getInt("k_type"));
         bean.setLevel(rs.getInt("level"));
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
 
   public static StoneBean getStoneBeanByID(int s_id, int userid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.id,A.type,A.k_type,A.level  from xiyou_stone as A ,xiyou_user_stone as B where B.user_id=? and B.s_id=? and B.s_id=A.id ");
 
       pstmt.setInt(1, userid);
       pstmt.setInt(2, s_id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         StoneBean bean = new StoneBean();
         bean.setId(rs.getInt("id"));
         bean.setType(rs.getInt("type"));
         bean.setK_type(rs.getInt("k_type"));
         bean.setLevel(rs.getInt("level"));
 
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
 
   public static StoneBean getStoneBeanByType(int type, int userid, int level)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select A.id,A.type,A.k_type,A.level  from xiyou_stone as A ,xiyou_user_stone as B where B.user_id=? and  A.type=? and A.level = ? and B.s_id=A.id");
 
       pstmt.setInt(1, userid);
       pstmt.setInt(2, type);
       pstmt.setInt(3, level);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         StoneBean bean = new StoneBean();
         bean.setId(rs.getInt("id"));
         bean.setType(rs.getInt("type"));
         bean.setK_type(rs.getInt("k_type"));
         bean.setLevel(rs.getInt("level"));
 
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
 
   public static StoneBean getStoneBeanByID(int s_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select id,type,k_type,level  from xiyou_stone where id=? ");
 
       pstmt.setInt(1, s_id);
 
       rs = pstmt.executeQuery();
 
       if (rs.next()) {
         StoneBean bean = new StoneBean();
         bean.setId(rs.getInt("id"));
         bean.setType(rs.getInt("type"));
         bean.setK_type(rs.getInt("k_type"));
         bean.setLevel(rs.getInt("level"));
 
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
 
   public static int chuckStone(int user_id, int s_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" delete from xiyou_user_stone   where user_id=? and s_id=? ");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, s_id);
       rtn = pstmt.executeUpdate();
 
       pstmt.close();
       pstmt = con.prepareStatement(" delete from xiyou_stone   where id=? ");
       pstmt.setInt(1, s_id);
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
       } catch (Exception localException4) {
       }
     }
     return rtn;
   }
 
   public static int delUserStone(int user_id, int s_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement(" delete from xiyou_user_stone   where user_id=? and s_id=? ");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, s_id);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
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
     ArmingLogic.clearUserStoneBuf(user_id, s_id);
     return 1;
   }
 
   public static void update_delStone(int s_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("update xiyou_stone set state=3 where id=? ");
       pstmt.setInt(1, s_id);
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
 
   public static int xqStone(int user_id, Arming_Bean a_bean, StoneBean s_bean)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       String tmp_xq_str = "";
       String tmp_where_str = "";
       if (a_bean.getXq_1() == 0) {
         tmp_xq_str = " xq_1 = ? ";
         tmp_where_str = " xq_1=0 ";
       } else if (a_bean.getXq_2() == 0) {
         tmp_xq_str = " xq_2 = ? ";
         tmp_where_str = " xq_2=0 ";
       } else if (a_bean.getXq_3() == 0) {
         tmp_xq_str = " xq_3 = ? ";
         tmp_where_str = " xq_3=0 ";
       } else {
         return -9;
       }
 
       String k_f_s = StoneBean.K_TYPE_F_NAME[s_bean.getK_type()];
       String tmp_str = k_f_s + "=" + k_f_s + "+" + s_bean.getK_Val();
 
       String sql = "update xiyou_arming set " + tmp_str + "," + tmp_xq_str + " ,c_user=" + user_id + "  where id = ? and " + tmp_where_str;
 
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, s_bean.getId());
       pstmt.setInt(2, a_bean.getId());
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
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
     catch (Exception localException8)
     {
     }
     return 1;
   }
 
   public static int xkStone(Arming_Bean a_bean, StoneBean s_bean, int xq, int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       String tmp_xq_str = "";
       if (xq == 1)
         tmp_xq_str = " xq_1 = 0 ";
       else if (xq == 2)
         tmp_xq_str = " xq_2 = 0 ";
       else if (xq == 3)
         tmp_xq_str = " xq_3 = 0 ";
       else {
         return -9;
       }
 
       String k_f_s = StoneBean.K_TYPE_F_NAME[s_bean.getK_type()];
       String tmp_str = k_f_s + "=" + k_f_s + "-" + s_bean.getK_Val();
 
       String sql = "update xiyou_arming set " + tmp_str + "," + tmp_xq_str + " ,c_user=" + user_id + "  where id = ?";
 
       pstmt = con.prepareStatement(sql);
       pstmt.setInt(1, a_bean.getId());
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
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
     catch (Exception localException8)
     {
     }
     return 1;
   }
 
   public static synchronized int create_stone_for_user(int type, int level, int k_type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int s_id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_stone (type,k_type,level,creation_date)values(?,?,?,now())");
       pstmt.setInt(1, type);
       pstmt.setInt(2, k_type);
       pstmt.setInt(3, level);
       pstmt.executeUpdate();
       pstmt.close();
 
       pstmt = con.prepareStatement("select max(id) as m from xiyou_stone");
       rs = pstmt.executeQuery();
       if (rs.next())
         s_id = rs.getInt("m");
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return 0;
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
     return s_id;
   }
 
   public static void save_stone_log(int user_id, int stone_id, int lvl, int log_type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     int s_id = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_log_stone (user_id,s_id,lvl,log_type,creation_date)values(?,?,?,?,now())");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, stone_id);
       pstmt.setInt(3, lvl);
       pstmt.setInt(4, log_type);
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
 
   public static int ifStoneHadBeenXQ(int s_id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     int rtn = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select * from xiyou_log_stone where s_id = ? and log_type = 17");
       ps.setInt(1, s_id);
       rs = ps.executeQuery();
       if (rs.next())
         rtn = 1;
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
     return rtn;
   }
 
   public static ArrayList getStoneLog(int user_id, int pageid)
   {
     String rtn = "";
     Connection con = null;
     PreparedStatement ps = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("select a.user_id,a.s_id,a.lvl,a.log_type,b.name,a.creation_date from xiyou_log_stone as a ,xiyou_log_stone_type as b  where a.user_id = ? and a.log_type = b.type order by a.creation_date desc limit ?,15");
       ps.setInt(1, user_id);
       ps.setInt(2, pageid * 15);
       rs = ps.executeQuery();
       while (rs.next()) {
         ArrayList tmplist = new ArrayList();
         tmplist.add(Integer.valueOf(rs.getInt("user_id")));
         tmplist.add(Integer.valueOf(rs.getInt("s_id")));
         tmplist.add(Integer.valueOf(rs.getInt("lvl")));
         tmplist.add(Integer.valueOf(rs.getInt("log_type")));
         tmplist.add(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         tmplist.add(rs.getString("creation_date"));
         list.add(tmplist);
       }
     } catch (Exception e) {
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
 
   public static int userAddStone(int user_id, int s_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("insert into xiyou_user_stone (s_id,user_id,state,creation_date)values(?,?,1,now())");
       pstmt.setInt(1, s_id);
       pstmt.setInt(2, user_id);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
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
     return 1;
   }
 
   public static ArrayList<Arming_Bean> getUserArmingListCanXQ(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       User_Arming_Profile_Bean pf = ArmingLogic.getUserProfile(user_id);
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select B.id,C.name,C.base_id,C.level,C.type_id,C.class_id from xiyou_user_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and (B.xq_1=0 or B.xq_2=0 or B.xq_3=0 )and A.user_id=? and A.arming_id=B.id and B.class_id=C.class_id order  by C.level");
 
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
 
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setLevel(rs.getInt("level"));
         bean.setType(rs.getInt("type_id"));
         bean.setClass_id(rs.getInt("class_id"));
 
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
 
   public static boolean addArming_Log(int from_id, int to_id, int aid, int type)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_log_zb_zs(from_user,to_user,c_id,creation_date,type,managerid)values(?,?,?,now(),?,1)");
 
       pstmt.setInt(1, from_id);
       pstmt.setInt(2, to_id);
       pstmt.setInt(3, aid);
       pstmt.setInt(4, type);
 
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
 
   public static ArrayList getArmingZS_Log(int zbid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * from xiyou_log_zb_zs where c_id = ? order by creation_date desc");
       pstmt.setInt(1, zbid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         ArrayList tmplist = new ArrayList();
         tmplist.add(rs.getDate("creation_date"));
         tmplist.add(Integer.valueOf(rs.getInt("from_user")));
         tmplist.add(Integer.valueOf(rs.getInt("to_user")));
         tmplist.add(Integer.valueOf(rs.getInt("managerid")));
         list.add(tmplist);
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
 
   public static ArrayList getArmingStone_Log(int bsid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * from xiyou_log_bs_zs where s_id = ? order by creation_date desc");
       pstmt.setInt(1, bsid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         ArrayList tmplist = new ArrayList();
         tmplist.add(rs.getDate("creation_date"));
         tmplist.add(Integer.valueOf(rs.getInt("from_user")));
         tmplist.add(Integer.valueOf(rs.getInt("to_user")));
         tmplist.add(Integer.valueOf(rs.getInt("managerid")));
         list.add(tmplist);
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
 
   public static void updateStoneUser(int roleid, int sid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("update xiyou_user_stone set user_id = ? where s_id = ?");
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, sid);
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
 
   public static boolean addStone_Log(int from_id, int to_id, int sid, int type) {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("insert into xiyou_log_bs_zs(from_user,to_user,s_id,creation_date,type)values(?,?,?,now(),?)");
 
       pstmt.setInt(1, from_id);
       pstmt.setInt(2, to_id);
       pstmt.setInt(3, sid);
       pstmt.setInt(4, type);
 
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
 
   public static boolean deleteRoleArming(int role_id, int arming_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement(" delete from xiyou_user_arming   where user_id=? and arming_id=? ");
       pstmt.setInt(1, role_id);
       pstmt.setInt(2, arming_id);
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
 
   public static Armingsuit getArmingSuitInfo(int lvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     Armingsuit suit = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from `xiyou_arming_class_suit` where level = ?");
 
       pstmt.setInt(1, lvl);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         suit = new Armingsuit();
         suit.setSuit_name(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         suit.setHead(rs.getInt("head"));
         suit.setNeck(rs.getInt("neck"));
         suit.setLeft_hand(rs.getInt("left_hand"));
         suit.setRight_hand(rs.getInt("right_hand"));
         suit.setBody(rs.getInt("body"));
         suit.setFoot(rs.getInt("foot"));
         suit.setDescr(Tools.getString_ISO_8859_1_to_gbk(rs.getString("effect")));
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
     return suit;
   }
 
   public static Armingsuit getUserHasBuyOrUpArmclass(int roleid, int lvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     Armingsuit suit = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select * from `xiyou_user_already_have_arming_suit` where roleid=? and level = ?");
 
       pstmt.setInt(1, roleid);
       pstmt.setInt(2, lvl);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         suit = new Armingsuit();
         suit.setHead(rs.getInt("head"));
         suit.setNeck(rs.getInt("neck"));
         suit.setLeft_hand(rs.getInt("left_hand"));
         suit.setRight_hand(rs.getInt("right_hand"));
         suit.setBody(rs.getInt("body"));
         suit.setFoot(rs.getInt("foot"));
         suit.setRoleid(rs.getInt("roleid"));
         suit.setLevel(rs.getInt("level"));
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
     return suit;
   }
 
   public static ArrayList<Integer> getUserArmingClassIdList(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       User_Arming_Profile_Bean pf = ArmingLogic.getUserProfile(user_id);
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       pstmt = con.prepareStatement("select b.class_id from xiyou_user_arming as a,xiyou_arming as b where a.arming_id = b.id and a.user_id=?");
 
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         int id = rs.getInt("class_id");
 
         if (id != 0) {
           list.add(Integer.valueOf(id));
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
 
   public static void updateUserAlreadyHaveArmingClassID(int user_id, int type, int aid, int lvl)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
 
       String armStr = "head";
       switch (type) {
       case 1:
         armStr = "head";
         break;
       case 2:
         armStr = "right_hand";
         break;
       case 3:
         armStr = "body";
         break;
       case 4:
         armStr = "neck";
         break;
       case 5:
         armStr = "left_hand";
         break;
       case 6:
         armStr = "foot";
       }
 
       try
       {
         pstmt = con.prepareStatement("insert into `xiyou_user_already_have_arming_suit`(roleid,level) values(?,?)");
         pstmt.setInt(1, user_id);
         pstmt.setInt(2, lvl);
         pstmt.executeUpdate();
       }
       catch (Exception localException1)
       {
       }
       pstmt = con.prepareStatement("update xiyou_user_already_have_arming_suit set " + armStr + "=" + aid + " where roleid=? and level=?");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, lvl);
       pstmt.executeUpdate();
     }
     catch (Exception e) {
       e.printStackTrace();
       try
       {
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
         pstmt.close();
       } catch (Exception localException4) {
       }
       try {
         con.close();
       }
       catch (Exception localException5)
       {
       }
     }
   }
 
   public static int isKStone(int s_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int num = 0;
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select xq_1,xq_2,xq_3 from xiyou_arming where xq_1=? and xq_1=xq_2");
       pstmt.setInt(1, s_id);
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         if (rs.getInt(1) == s_id) {
           num++;
         }
         if (rs.getInt(2) == s_id) {
           num++;
         }
         if (rs.getInt(3) == s_id)
           num++;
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
     return num;
   }
 
   public static ArrayList<Arming_Bean> KF_KStone()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select a.id,c_user,name,xq_1,xq_2,xq_3,a.creation_date from xiyou_arming as a,xiyou_user_role as b where xq_1>0 and xq_1=xq_2 and c_user=b.id  order by creation_date desc limit 0,100");
       rs = pstmt.executeQuery();
 
       while (rs.next()) {
         Arming_Bean bean = new Arming_Bean();
         bean.setId(rs.getInt(1));
         bean.setC_user(rs.getInt(2));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString(3)));
         bean.setXq_1(rs.getInt(4));
         bean.setXq_2(rs.getInt(5));
         bean.setXq_3(rs.getInt(6));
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
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.ArmingDAO
 * JD-Core Version:    0.6.2
 */