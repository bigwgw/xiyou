 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.CortegeArming;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.sql.Timestamp;
 import java.util.ArrayList;
 
 public class CortegeArmingDAO
 {
   public static final String INSERT_CORTEGE_ARMING = "INSERT INTO xiyou_cortege_arming(arming_id, cid, loc_id, state, creation_date)VALUES(?, ?, ?, 0, now())";
   public static final String DELETE_CORTEGE_ARMING = "DELETE FROM xiyou_cortege_arming WHERE arming_id=?";
   public static final String SELECT_CORTEGE_ARMING_BY_AID = "SELECT * FROM xiyou_cortege_arming WHERE arming_id = ?";
   public static final String SELECT_CORTEGE_ARMING_LIST = "SELECT B.id,A.loc_id,C.name,C.type_id,C.base_id,C.pic,C.descr,C.level,C.weight,B.class_id,B.n_qx,B.n_jl,B.n_ll,B.n_mj,B.n_level, B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.k_ll,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.xq_1,B.xq_2,B.xq_3,B.c_user,C.is_lock,B.is_bd FROM xiyou_cortege_arming as A,xiyou_arming as B ,xiyou_arming_class as C WHERE A.cid=? AND A.arming_id=B.id AND B.class_id=C.class_id";
   public static final String SELECT_CORTEGE_ARMING_BY_ID = "SELECT B.id,C.name,C.type_id,C.base_id,C.pic,C.descr,C.level,C.weight,B.class_id,B.n_qx,B.n_jl,B.n_ll,B.n_mj,B.n_level, B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.k_ll,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.xq_1,B.xq_2,B.xq_3,B.c_user,C.is_lock,B.is_bd FROM xiyou_cortege_arming as A,xiyou_arming as B ,xiyou_arming_class as C WHERE A.cid=? AND A.arming_id=B.id AND B.class_id=C.class_id AND B.id=? ";
   public static final String SELECT_CORTEGE_ARMING_LIST_CAN_XQ = "SELECT B.id,C.name,C.base_id,C.level,C.type_id from xiyou_cortege_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and (B.xq_1=0 or B.xq_2=0 or B.xq_3=0 )and A.cid in(select id from xiyou_player_cortege where role_id = ?) and A.arming_id=B.id and B.class_id=C.class_id order  by C.level";
   public static final String SELECT_CORTEGE_ARMING_COUNT = "select count(1) from xiyou_cortege_arming where cid = ?";
 
   public static int getCortegeArmingCount(int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("select count(1) from xiyou_cortege_arming where cid = ?");
       pstmt.setInt(1, cid);
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         return rs.getInt(1);
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -1;
     }
     finally
     {
       try
       {
         rs.close();
       }
       catch (Exception localException7)
       {
       }
       try
       {
         pstmt.close();
       }
       catch (Exception localException8)
       {
       }
       try
       {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       rs.close();
     }
     catch (Exception localException10)
     {
     }
     try
     {
       pstmt.close();
     }
     catch (Exception localException11)
     {
     }
     try
     {
       con.close();
     }
     catch (Exception localException12)
     {
     }
 
     return 0;
   }
 
   public static boolean insertCortegeArming(int cortege_id, int arming_id, int loc_id)
   {
     Connection con = null;
     PreparedStatement ps = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       ps = con.prepareStatement("INSERT INTO xiyou_cortege_arming(arming_id, cid, loc_id, state, creation_date)VALUES(?, ?, ?, 0, now())");
       ps.setInt(1, arming_id);
       ps.setInt(2, cortege_id);
       ps.setInt(3, loc_id);
       ps.executeUpdate();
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
         ps.close();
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
 
   public static boolean deleteCortegeArming(int aid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("DELETE FROM xiyou_cortege_arming WHERE arming_id=?");
       pstmt.setInt(1, aid);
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
 
   public static CortegeArming getCortegeArmingByAID(int aid)
   {
     CortegeArming bean = null;
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT * FROM xiyou_cortege_arming WHERE arming_id = ?");
       pstmt.setInt(1, aid);
 
       rs = pstmt.executeQuery();
       if (rs.next())
       {
         bean = new CortegeArming();
         bean.setArming_id(rs.getInt("arming_id"));
         bean.setCortege_id(rs.getInt("cid"));
         bean.setLoc_id(rs.getInt("loc_id"));
         bean.setState(rs.getInt("state"));
         bean.setCreation_date(rs.getTimestamp("creation_date").getTime());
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
 
     return bean;
   }
 
   public static Arming_Bean getCortegeArmingBeanByID(int aid, int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT B.id,C.name,C.type_id,C.base_id,C.pic,C.descr,C.level,C.weight,B.class_id,B.n_qx,B.n_jl,B.n_ll,B.n_mj,B.n_level, B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.k_ll,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.xq_1,B.xq_2,B.xq_3,B.c_user,C.is_lock,B.is_bd FROM xiyou_cortege_arming as A,xiyou_arming as B ,xiyou_arming_class as C WHERE A.cid=? AND A.arming_id=B.id AND B.class_id=C.class_id AND B.id=? ");
       pstmt.setInt(1, cid);
       pstmt.setInt(2, aid);
 
       rs = pstmt.executeQuery();
       if (rs.next())
       {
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
 
         bean.setXq_1(rs.getInt("xq_1"));
         bean.setXq_2(rs.getInt("xq_2"));
         bean.setXq_3(rs.getInt("xq_3"));
 
         bean.setC_user(rs.getInt("c_user"));
 
         bean.setIs_lock(rs.getInt("is_lock"));
         bean.setBd_arming(rs.getInt("is_bd"));
 
         if (bean.getBd_arming() == 1) {
           bean.setName(bean.getName() + "[绑]");
         }
 
         return bean;
       }
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally
     {
       try
       {
         rs.close();
       }
       catch (Exception localException7)
       {
       }
       try
       {
         pstmt.close();
       }
       catch (Exception localException8)
       {
       }
       try
       {
         con.close();
       }
       catch (Exception localException9)
       {
       }
     }
     try
     {
       rs.close();
     }
     catch (Exception localException10)
     {
     }
     try
     {
       pstmt.close();
     }
     catch (Exception localException11)
     {
     }
     try
     {
       con.close();
     }
     catch (Exception localException12)
     {
     }
 
     return null;
   }
 
   public static ArrayList<Arming_Bean> getCortegeArmingList(int cid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT B.id,A.loc_id,C.name,C.type_id,C.base_id,C.pic,C.descr,C.level,C.weight,B.class_id,B.n_qx,B.n_jl,B.n_ll,B.n_mj,B.n_level, B.k_wl,B.k_xi,B.k_feng,B.k_luan,B.k_wei,B.k_fa,B.k_yao,B.k_du,B.k_ll,B.ap,B.df,B.hp,B.mp,B.sp,B.a_qx,B.a_jl,B.a_ll,B.a_mj,B.r_mz,B.r_bj,B.r_fj,B.r_zm,B.r_mf,B.r_fz,B.r_hb,B.xq_1,B.xq_2,B.xq_3,B.c_user,C.is_lock,B.is_bd FROM xiyou_cortege_arming as A,xiyou_arming as B ,xiyou_arming_class as C WHERE A.cid=? AND A.arming_id=B.id AND B.class_id=C.class_id");
       pstmt.setInt(1, cid);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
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
 
         bean.setXq_1(rs.getInt("xq_1"));
         bean.setXq_2(rs.getInt("xq_2"));
         bean.setXq_3(rs.getInt("xq_3"));
 
         bean.setC_user(rs.getInt("c_user"));
 
         bean.setIs_lock(rs.getInt("is_lock"));
         bean.setLoc_id(rs.getInt("loc_id"));
 
         bean.setBd_arming(rs.getInt("is_bd"));
 
         if (bean.getBd_arming() == 1) {
           bean.setName(bean.getName() + "[绑]");
         }
 
         list.add(bean);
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
 
   public static ArrayList<Arming_Bean> getCortegeArmingListCanXQ(int user_id)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT B.id,C.name,C.base_id,C.level,C.type_id from xiyou_cortege_arming as A,xiyou_arming as B ,xiyou_arming_class as C where A.state=1 and (B.xq_1=0 or B.xq_2=0 or B.xq_3=0 )and A.cid in(select id from xiyou_player_cortege where role_id = ?) and A.arming_id=B.id and B.class_id=C.class_id order  by C.level");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         Arming_Bean bean = new Arming_Bean();
         bean.setId(rs.getInt("id"));
         bean.setName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setBase_id(rs.getInt("base_id"));
         bean.setLevel(rs.getInt("level"));
         bean.setType(rs.getInt("type_id"));
         list.add(bean);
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.CortegeArmingDAO
 * JD-Core Version:    0.6.2
 */