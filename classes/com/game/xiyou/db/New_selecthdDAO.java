package com.game.xiyou.db;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.game.xiyou.SanGuoUtil;
import com.sjgo5.wapportal.util.DbConnectionManager;
import com.sjgo5.wapportal.util.Tools;

public class New_selecthdDAO {

	public static int addPlayerHdlingqu(int hd_id, int roleid, int type)
	   {
	     Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     int rtn = 0;
	 
	     label202: 
	     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
	       pstmt = con.prepareStatement("SELECT hd_id, user_id, hd_type FROM xiyou_hd_lingqu_fuli WHERE hd_type = ? AND user_id = ? AND hd_id=?");
	       pstmt.setInt(1, type);
	       pstmt.setInt(2, roleid);
	       pstmt.setInt(3, hd_id);
	       rs = pstmt.executeQuery();
	       if (rs.next()) {
	         rtn = -1;
	       }
	       pstmt.close();
	 
	       if (rtn == 0) {
	         pstmt = con.prepareStatement("insert into xiyou_hd_lingqu_fuli(hd_id, user_id,hd_type, update_time)values (?,?,?,now())");
	         pstmt.setInt(1, hd_id);
	         pstmt.setInt(2, roleid);
	         pstmt.setInt(3, type);
	         if (pstmt.executeUpdate() != 1) break label202;
	         rtn = 1;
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
	public static int selectPlayerHdlingqu(int hd_id, int roleid, int type)
	   {
	     Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     int rtn = 0;
	     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
	       pstmt = con.prepareStatement("SELECT hd_id, user_id, hd_type FROM xiyou_hd_lingqu_fuli WHERE hd_type = ? AND user_id = ? AND hd_id=?");
	       pstmt.setInt(1, type);
	       pstmt.setInt(2, roleid);
	       pstmt.setInt(3, hd_id);
	       rs = pstmt.executeQuery();
	       if (rs.next()) {
	         rtn = 1;
	       }else {
	    	   rtn = -1;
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
	public static int use_duihuanma_pay(int roleid, String dhm)
	   {
		 Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     int rtn = 0;
	     int type=1;
	     label202: 
	     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
	       pstmt = con.prepareStatement("SELECT card_pay_number,state FROM game_pay_dhm WHERE card_pay_number = ? ");
	       pstmt.setString(1, dhm);
	       rs = pstmt.executeQuery();
	       if (rs.next()) {
	         if(rs.getInt("state")>0) {
	        	 rtn=-1;
	         }else {
	         rtn=0;
	         }
	       }else {
	    	   rtn=-1;
	       }
	       pstmt.close();
	 
	       if (rtn == 0) {
	         pstmt = con.prepareStatement("UPDATE game_pay_dhm SET state = 1,cid = ? ,update_time = now() WHERE card_pay_number = ?");
	         pstmt.setInt(1, roleid);
	         pstmt.setString(2, dhm);
	         if (pstmt.executeUpdate() != 1) break label202;
	         rtn = 1;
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
	public static int get_pay_duihuanma_money(String dhm)
	   {
	     Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     int rtn = 0;
	     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_SKY_MASTER);
	       pstmt = con.prepareStatement("SELECT money FROM game_pay_dhm WHERE card_pay_number = ? AND state = 1 ");
	       pstmt.setString(1, dhm);
	       rs = pstmt.executeQuery();
	       if (rs.next()) {
	         rtn = rs.getInt("money");
	       }else {
	    	   rtn = -1;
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
