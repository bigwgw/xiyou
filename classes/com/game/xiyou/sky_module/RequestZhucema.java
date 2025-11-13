package com.game.xiyou.sky_module;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.game.xiyou.SanGuoUtil;
import com.sjgo5.wapportal.util.DbConnectionManager;

public class RequestZhucema {

	public static int yanzheng(int yzm) {
		 Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     int rtn = -1;
	     label202: 
	     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
	       pstmt = con.prepareStatement("SELECT state FROM game_zhucema WHERE zcm=?");
	       pstmt.setString(1, String.valueOf(yzm));
	       rs = pstmt.executeQuery();
	       if (rs.next()) {
	         rtn = rs.getInt("state");
	       }
	       pstmt.close();
	  	 
	       if (rtn == 0) {
	         pstmt = con.prepareStatement("UPDATE game_zhucema SET state = 1,update_time = now() WHERE zcm = ?");
	         pstmt.setString(1,String.valueOf(yzm));
	         if (pstmt.executeUpdate() != 1) break label202;
	         rtn = 2;
	       }
	     }
	     
	     
	     catch (Exception e)
	     {
	       e.printStackTrace();
	     }
	     finally
	     {
	       closeDBConnect(con, pstmt, rs);
	     }
	     return rtn;
	   
	}
	 public static void closeDBConnect(Connection con, PreparedStatement pstmt, ResultSet rs)
	   {
	     try
	     {
	       if (rs != null)
	         rs.close();
	     }
	     catch (Exception localException) {
	     }
	     try {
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

}
