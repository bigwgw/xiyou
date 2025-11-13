 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CityBean;
 import com.game.xiyou.bean.ProvinceBean;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 import java.util.List;
 
 public class PengyouDAO
 {
   private static final String SELECT_PROVINCE_LIST = "select * from dict_province where state = 1 ";
   private static final String SELECT_CITY_BY_PROVID = "select * from dict_city where provid = ? and  state = 1 ";
 
   public static List<ProvinceBean> getAllProvinceList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     List list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from dict_province where state = 1 ");
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         ProvinceBean bean = new ProvinceBean();
         bean.setProvid(rs.getInt("provid"));
         bean.setProvName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("provName")));
         list.add(bean);
       }
     } catch (Exception e) {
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
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 
   public static List<CityBean> getAllCityByProvid(int provid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     List list = new ArrayList();
     try {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("select * from dict_city where provid = ? and  state = 1 ");
       pstmt.setInt(1, provid);
       rs = pstmt.executeQuery();
       while (rs.next())
       {
         CityBean bean = new CityBean();
         bean.setProvid(rs.getInt("provid"));
         bean.setCityid(rs.getInt("cityid"));
         bean.setCityName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("cityName")));
         list.add(bean);
       }
     } catch (Exception e) {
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
       } catch (Exception localException6) {
       }
     }
     return list;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.PengyouDAO
 * JD-Core Version:    0.6.2
 */