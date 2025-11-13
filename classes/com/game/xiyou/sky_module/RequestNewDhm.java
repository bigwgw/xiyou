package com.game.xiyou.sky_module;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import com.game.xiyou.SanGuoUtil;
import com.game.xiyou.bean.UserRole;
import com.game.xiyou.db.GoodsDAO;
import com.game.xiyou.db.RoleDAO;
import com.game.xiyou.logic.ChatLogic;
import com.game.xiyou.logic.Goods_Logic;
import com.game.xiyou.logic.TempLogic;
import com.game.xiyou.logic.User;
import com.game.xiyou.manager.Session;
import com.sjgo5.wapportal.util.DbConnectionManager;

public class RequestNewDhm {
	public static String send_fuli_duihuanma(Session ses,String duihuanma) {
		String rtn="";
		int r=0;
		if(duihuanma=="G7UqYf2a")
		{
			r=get_fuli_lingqu(ses.getUserId(),duihuanma);
			if(r==0) rtn="系统错误，请联系管理员。";
			if(r==2)rtn="您已经使用过这个福利码了。";
			if(r==1) {
				Goods_Logic.userAddGoods(ses.getRoleid(), 488, 50, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 151, 10, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 496, 30, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 506, 50, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 453, 3, 8);
				ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您使用福利码成功，获得初级坐骑丹【绑】*50、强体丹【绑】*10、钱袋子*30、高级宠丹*50、灵符*3，感谢您的支持。");
				rtn="兑换成功，请查看系统信息！。";
			}
           return rtn;
		}
		//1...
		if(duihuanma=="n0XmyX9D")
		{
			r=get_fuli_lingqu(ses.getUserId(),duihuanma);
			if(r==0) rtn="系统错误，请联系管理员。";
			if(r==2)rtn="您已经使用过这个福利码了。";
			if(r==1) {
				Goods_Logic.userAddGoods(ses.getRoleid(), 488, 50, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 151, 10, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 496, 30, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 506, 50, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 517, 60, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 156, 1, 8);
				ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您使用福利码成功，获得初级坐骑丹【绑】*50、强体丹【绑】*10、钱袋子*30、高级宠丹*50、天赋丹宝箱60、奇珍灵石*1，感谢您的支持。");
				rtn="兑换成功，请查看系统信息！。";
			}
           return rtn;
		}
		//2...
		if(duihuanma=="8P88J4GD")
		{
			r=get_fuli_lingqu(ses.getUserId(),duihuanma);
			if(r==0) rtn="系统错误，请联系管理员。";
			if(r==2)rtn="您已经使用过这个福利码了。";
			if(r==1) {
				Goods_Logic.userAddGoods(ses.getRoleid(), 488, 70, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 151, 15, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 496, 40, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 507, 60, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 517, 90, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 156, 2, 8);
				ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您使用福利码成功，获得初级坐骑丹【绑】*70、强体丹【绑】*15、钱袋子*40、特级宠丹*60、天赋丹宝箱*90、奇珍灵石*2，感谢您的支持。");
				rtn="兑换成功，请查看系统信息！。";
			}
           return rtn;
		}
		//3...
		if(duihuanma=="PzX3VLCU")
		{
			r=get_fuli_lingqu(ses.getUserId(),duihuanma);
			if(r==0) rtn="系统错误，请联系管理员。";
			if(r==2)rtn="您已经使用过这个福利码了。";
			if(r==1) {
				Goods_Logic.userAddGoods(ses.getRoleid(), 488, 80, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 151, 20, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 496, 50, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 507, 70, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 517, 100, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 156, 3, 8);
				ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您使用福利码成功，获得初级坐骑丹【绑】*80、强体丹【绑】*20、钱袋子*50、特级宠丹*70、天赋丹宝箱*100、奇珍灵石*3，感谢您的支持。");
				rtn="兑换成功，请查看系统信息！。";
			}
           return rtn;
		}
		//4...
		
		if(duihuanma=="Uk0jSV5X")
		{
			UserRole ur = User.reloadUserRole(ses.getRoleid());
			r=get_fuli_lingqu(ses.getUserId(),duihuanma);
			if(r==0) rtn="系统错误，请联系管理员。";
			if(r==2)rtn="您已经使用过这个福利码了。";
			if(r==1) {
				Goods_Logic.userAddGoods(ses.getRoleid(), 488, 70, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 151, 15, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 496, 40, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 506, 60, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 453, 6, 8);
				ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您使用福利码成功，获得初级坐骑丹【绑】*70、强体丹【绑】*15、钱袋子*40、高级宠丹*60、灵符*6，感谢您的支持。");
				rtn="兑换成功，请查看系统信息！。";
			}
           return rtn;
		}
		if(duihuanma=="MCa6mtRT")
		{
			r=get_fuli_lingqu(ses.getUserId(),duihuanma);
			if(r==0) rtn="系统错误，请联系管理员。";
			if(r==2)rtn="您已经使用过这个福利码了。";
			if(r==1) {
				Goods_Logic.userAddGoods(ses.getRoleid(), 488, 80, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 151, 20, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 496, 50, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 506, 70, 8);
				Goods_Logic.userAddGoods(ses.getRoleid(), 453, 9, 8);
				ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您使用福利码成功，获得初级坐骑丹【绑】*80、强体丹【绑】*20、钱袋子*50、高级宠丹*70、灵符*9，感谢您的支持。");
				rtn="兑换成功，请查看系统信息！。";
			}
           return rtn;
		}
		return rtn;
	}
	 private static int get_fuli_lingqu(int user_id,String dhm) {
		 Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     int rtn = 0;
	     label202: 
	     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
	       pstmt = con.prepareStatement("SELECT state from game_fuli_dhm where user_id = ? AND dhm = ? ");
	       pstmt.setInt(1, user_id);
	       pstmt.setString(2, dhm);
	       rs = pstmt.executeQuery();
	       if (rs.next())
	       {
	         rtn = rs.getInt("state");
	         if(rtn>=1) {
	        	 rtn=2;
	        	 return rtn;
	         }else {
	        	 rtn=0;
	         }
	       }else {
	    	   rtn=0;
	       }
	       pstmt.close();
	  	 
	       if (rtn == 0) {
	         pstmt = con.prepareStatement("insert into game_fuli_dhm(user_id,dhm,state,update_time)values (?,?,?,now())");
	         pstmt.setInt(1, user_id);
	         pstmt.setString(2, dhm);
	         pstmt.setInt(3, 1);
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
