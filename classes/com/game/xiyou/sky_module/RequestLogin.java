package com.game.xiyou.sky_module;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.game.xiyou.SanGuoUtil;
import com.sjgo5.wapportal.util.DbConnectionManager;

public class RequestLogin {
	public static int Login_YZ(String phone)
	{
		 Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     int rtn = 0;
	     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
	       pstmt = con.prepareStatement("SELECT phone FROM xiyou_login_yz WHERE phone=? ");
	       pstmt.setString(1, phone);
	       rs = pstmt.executeQuery();
	       if (rs.next()) {
	         rtn=1;
	       }else {
	    	   rtn=2;
	       }
	       pstmt.close();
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
	public static int Login_YZ_add(String phone)
	{
		 Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     int rtn = 0;
	     label202: 
	     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
	       pstmt = con.prepareStatement("SELECT phone FROM xiyou_login_yz WHERE phone=? ");
	       pstmt.setString(1, phone);
	       rs = pstmt.executeQuery();
	       if (rs.next()) {
	         rtn=2;
	       }else {
	    	   rtn=-1;
	       }
	       pstmt.close();
	       if(rtn==-1) {
		       pstmt = con.prepareStatement("INSERT INTO xiyou_login_yz (phone,add_time) VALUES(?,now()) ");
		       pstmt.setString(1, phone);
		       if (pstmt.executeUpdate() != 1) break label202;
		       rtn=1;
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
