 package com.game.xiyou.db;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MAF_SubArea;
 import com.sjgo5.wapportal.util.DbConnectionManager;
 import com.sjgo5.wapportal.util.Tools;
 import java.sql.Connection;
 import java.sql.PreparedStatement;
 import java.sql.ResultSet;
 import java.util.ArrayList;
 
 public class SubAreaDAO
 {
   public static String SELECT_SUBAREA = "SELECT * FROM sanguo_subarea";
 
   public static ArrayList<MAF_SubArea> getSubAreaList()
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     ArrayList list = new ArrayList();
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement(SELECT_SUBAREA);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         MAF_SubArea bean = new MAF_SubArea();
         bean.setAreaId(rs.getInt("area_id"));
         bean.setAreaName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("area_name")));
         bean.setAreaDBName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("area_db_name")));
 
         list.add(bean);
       }
       return list;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally
     {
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
 
   public static MAF_SubArea getMafSubAreaList(int areaid)
   {
     Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
 
     MAF_SubArea bean = null;
     try
     {
       con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
       pstmt = con.prepareStatement("SELECT * FROM sky_subarea where id = ?");
       pstmt.setInt(1, areaid);
       rs = pstmt.executeQuery();
 
       while (rs.next())
       {
         bean = new MAF_SubArea();
         bean.setAreaId(rs.getInt("id"));
         bean.setAreaName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("name")));
         bean.setAreaDBName(Tools.getString_ISO_8859_1_to_gbk(rs.getString("db")));
       }
 
       return bean;
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }
     finally
     {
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.db.SubAreaDAO
 * JD-Core Version:    0.6.2
 */