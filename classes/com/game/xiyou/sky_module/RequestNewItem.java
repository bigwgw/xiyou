package com.game.xiyou.sky_module;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Random;

import com.game.xiyou.SanGuoUtil;
import com.game.xiyou.bean.CortegeBean;
import com.game.xiyou.bean.MyGoodsBean;
import com.game.xiyou.bean.UserRole;
import com.game.xiyou.bean.VipRoleInfo;
import com.game.xiyou.db.CortegeDAO;
import com.game.xiyou.db.GoodsDAO;
import com.game.xiyou.db.PubDAO;
import com.game.xiyou.db.RoleDAO;
import com.game.xiyou.db.VipDAO;
import com.game.xiyou.logic.BdSilverLogic;
import com.game.xiyou.logic.ChatLogic;
import com.game.xiyou.logic.CortegeLogic;
import com.game.xiyou.logic.Goods_Logic;
import com.game.xiyou.logic.User;
import com.game.xiyou.logic.VipLogic;
import com.game.xiyou.manager.Session;
import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
import com.sjgo5.wapportal.util.DbConnectionManager;
import com.sjgo5.wapportal.util.Tools;

public class RequestNewItem {
	   private static Random rnd = new Random();
	   
	   
	   public static String SELECT_SUIJI_JINXIAN = "select id from xiyou_npc_attribute where name like '%" + Tools.getString_gbk_to_iso("元神") + "%' and  sort =?  and open_lvl=?  order by rand() limit 0,1 ";
	
	   
	   public static int open_suiji_jinxian_3(SanguoRequest req, SanguoResponse rps, Session ses) {
		int r1=req.getP1();
		int role_id=ses.getRoleid();
		if(r1==502) {
			 MyGoodsBean mgb = Goods_Logic.getMyGoods(role_id, r1);
		     if ((mgb == null) || (mgb.getNum() == 0)) {
		    	RequestProcess.sendMsgBox(rps, "您没有这个道具。");
		       return -1;
		     }
		     if (Goods_Logic.userAddGoods(role_id, r1, -1, 53) == 1) {
		    	 int r_int = rnd.nextInt(100);
		    	 if(r_int>50) {
		    		  int npc_id =get_suiji_jinxian_502(3,2);
		              int rtn = CortegeLogic.insertCortegeByLevel(role_id, npc_id, 0, 2);
		              if (rtn > 0)
		              {
		                CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), rtn);
		                String tx = "";
		                if(cb!=null) {
		                	RequestProcess.sendMsgBox_Type5(rps, "恭喜您抽取到了金仙："+cb.getName()+"元神！","确定",1055,4,0,0,0,0);
		                	 ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您使用了一个随机金仙礼盒,获得了"+cb.getName()+"元神.");
		                	 return 1;
		                }
		              }
		    	 }else {
		    		 int npc_id =get_suiji_jinxian_502(3,4);
		              int rtn = CortegeLogic.insertCortegeByLevel(role_id, npc_id, 0, 2);
		              if (rtn > 0)
		              {
		                CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), rtn);
		                String tx = "";
		                if(cb!=null) {
		                	RequestProcess.sendMsgBox_Type5(rps, "恭喜您抽取到了金仙："+cb.getName()+"元神！","确定",1055,4,0,0,0,0);
		                	 ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您使用了一个随机金仙礼盒,获得了"+cb.getName()+"元神.");
		                	 return 1;
		                }
		              }
		    	 }
		    	 
		     }else {
		    	 RequestProcess.sendMsgBox_Type5(rps, "您没有这个道具了！","确定",1055,4,0,0,0,0);
            	 return 1;
		     }
		}else {
			RequestProcess.sendMsgBox(rps, "使用出错，请稍后再试。");
		       return -1;
		}
		return 1;
	}
	   
	   public static int use_qiankun_hp(SanguoRequest req, SanguoResponse rps, Session ses) {
			int r1=req.getP1();
			int role_id=ses.getRoleid();
			if(r1==513) {
				 MyGoodsBean mgb = Goods_Logic.getMyGoods(role_id, r1);
			     if ((mgb == null) || (mgb.getNum()+mgb.getBd_num()<=0)) {
			    	RequestProcess.sendMsgBox(rps, "您没有这个道具。");
			       return -1;
			     }
			     if (mgb.getBd_num() > 0)
			           BdSilverLogic.userAddBinDingGoods(ses.getRoleid(), 513, -1, 2);
			         else
			           Goods_Logic.userAddGoods(ses.getRoleid(), 513, -1, 2);
			   
			    	 VipRoleInfo hpbag = VipLogic.getUserHpBag(role_id);
			    	 if (hpbag==null||hpbag.getAddHptime() == 0) {
			             VipDAO.updateVipRoleAddHpBagInfo(role_id, 1);
			    	 }
			           else {
			             VipDAO.addVipRoleAddHpBag(role_id, 1);
			           }
			                	RequestProcess.sendMsgBox_Type5(rps, "您的乾坤血包使用时间增加了1天","确定",1055,4,0,0,0,0);
			                	
			                	 return 1;
			}else if(r1==514) {
				 MyGoodsBean mgb = Goods_Logic.getMyGoods(role_id, r1);
			     if ((mgb == null) || (mgb.getNum()+mgb.getBd_num()<=0)) {
			    	RequestProcess.sendMsgBox(rps, "您没有这个道具。");
			       return -1;
			     }
			     if (mgb.getBd_num() > 0)
			           BdSilverLogic.userAddBinDingGoods(ses.getRoleid(), 514, -1, 2);
			         else
			           Goods_Logic.userAddGoods(ses.getRoleid(), 514, -1, 2);
			    	 VipRoleInfo hpbag = VipLogic.getUserHpBag(role_id);
			    	 if (hpbag==null||hpbag.getAddHptime() == 0) {
			             VipDAO.updateVipRoleAddHpBagInfo(role_id, 7);
			    	 }
			           else {
			             VipDAO.addVipRoleAddHpBag(role_id, 7);
			           }
			                	RequestProcess.sendMsgBox_Type5(rps, "您的乾坤血包使用时间增加了7天","确定",1055,4,0,0,0,0);
			                	 return 1;
			}else if(r1==515) {
				 MyGoodsBean mgb = Goods_Logic.getMyGoods(role_id, r1);
			     if ((mgb == null) || (mgb.getNum()+mgb.getBd_num()<=0)) {
			    	RequestProcess.sendMsgBox(rps, "您没有这个道具。");
			       return -1;
			     }
			     if (mgb.getBd_num() > 0)
			           BdSilverLogic.userAddBinDingGoods(ses.getRoleid(), 515, -1, 2);
			         else
			           Goods_Logic.userAddGoods(ses.getRoleid(), 515, -1, 2);
			    	 VipRoleInfo hpbag = VipLogic.getUserHpBag(role_id);
			    	 if (hpbag==null||hpbag.getAddHptime() == 0) {
			             VipDAO.updateVipRoleAddHpBagInfo(role_id, 30);
			    	 }
			           else {
			             VipDAO.addVipRoleAddHpBag(role_id, 30);
			           }
			                	RequestProcess.sendMsgBox_Type5(rps, "您的乾坤血包使用时间增加了30天","确定",1055,4,0,0,0,0);
			                	 return 1;
			}else {
				RequestProcess.sendMsgBox(rps, "使用出错，请稍后再试。");
			       return -1;
			}
		}
	

	public static int send_swtld(SanguoRequest req, SanguoResponse rps, Session ses) {
		   int r1=req.getP1();
			int role_id=ses.getRoleid();
			UserRole ur = User.getUserManagerCache(ses.getSid()).getUserRole();
			if(r1==504) {
				 MyGoodsBean mgb = Goods_Logic.getMyGoods(role_id, r1);
			     if ((mgb == null) || (mgb.getNum() == 0)) {
			    	RequestProcess.sendMsgBox(rps, "您没有这个道具。");
			       return -1;
			     }
			     if(ur.getToday_use_swtld()>=2) {
			    	 RequestProcess.sendMsgBox(rps, "神武强体丹每天只能使用2次。");
			    	 return 1;
			     }
			     if (Goods_Logic.userAddGoods(role_id, r1, -1, 53) == 1) {
			    	 int r = RoleDAO.addRole_use_swtlz(role_id, 100);
			         if (r == 1)
			         {
			        	 ur.setSinew(ur.getSinew() + 100);
			           ur.setToday_use_swtld(ur.getToday_use_swtld() + 1);
			           RequestProcess.sendMsgBox_Type5(rps, "使用成功，体力值增加100！","确定",1055,4,0,0,0,0);
		            	 return 1;
			         }
			    	 
			     }else {
			    	 RequestProcess.sendMsgBox_Type5(rps, "您没有这个道具了！","确定",1055,4,0,0,0,0);
	            	 return 1;
			     }
			}else {
				RequestProcess.sendMsgBox(rps, "使用出错，请稍后再试。");
			       return -1;
			}
			return 1;
	   }
	

	   
	    private static int get_suiji_jinxian_502(int sort, int open_lv) {
		 Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     int rtn = 0;
	     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
	       pstmt = con.prepareStatement(SELECT_SUIJI_JINXIAN);
	       pstmt.setInt(1, sort);
	       pstmt.setInt(2, open_lv);
	       rs = pstmt.executeQuery();
	       if (rs.next())
	       {
	         rtn = rs.getInt("id");
	       }else {
	    	   rtn=-1;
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

		   public static int use_tianfu_box(SanguoRequest req, SanguoResponse rps, Session ses)
		   {
		     GLN_Page_Pack gpPack = new GLN_Page_Pack();
		 
		     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
		     String str = null;
		     int gid = req.getP1();
		     int state = req.getP2();
		     int role_id=ses.getRoleid();
		     boolean flag = true;
		 
		     gpPack.setPage_id(5002);
		 
		     gpPack.setPage_type(1);
		 
		     gpPack.setTitle("");
		 
		     gpPack.setImgId(0);
		 
		     gpPack.setPage_style(2);
		 
		     gpPack.setRtn_act_id(1055);
		 
		     gpPack.setRtn_p1(4);
		     gpPack.setRtn_p2(0);
		     gpPack.setRtn_p3(0);
		     gpPack.setRtn_p4(0);
		     gpPack.setRtn_p5(0);
		 
		     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
		     if(state==10) {
		    	 if ((gid == 517) && (mgb != null)&& (mgb.getNum()>=10)) {
		    		 if (Goods_Logic.userAddGoods(role_id, gid, -10, 53) == 1) {
		    			 for(int i=0;i<10;i++) {
		    				 int r_int = 1+rnd.nextInt(4);
		    				 if(r_int==1) {
		    					 Goods_Logic.userAddGoods(role_id, 362, 1, 53);
		    				 }else if(r_int==2) {
		    					 Goods_Logic.userAddGoods(role_id, 363, 1, 53);
		    				 }else if(r_int==3) {
		    					 Goods_Logic.userAddGoods(role_id, 364, 1, 53);
		    				 }else if(r_int==4) {
		    					 Goods_Logic.userAddGoods(role_id, 365, 1, 53);
		    				 }else if(r_int==5) {
		    					 Goods_Logic.userAddGoods(role_id, 366, 1, 53);
		    				 }
		    			 }
		    			 RequestProcess.sendMsgBox(rps, "使用'天赋丹宝箱*10'成功！");
		    		 }
		    	 }else {
		    		 RequestProcess.sendMsgBox_Type5(rps, "您的天赋丹宝箱不足10个！","确定",1055,4,0,0,0,0);
	            	 return 1;
		    	 }
		     }else if ((gid == 517) && (mgb != null)) {
		    	   if (Goods_Logic.userAddGoods(role_id, gid, -1, 53) == 1) {
				    	 int r_int = 1+rnd.nextInt(4);
				    	 if(r_int==1) {
				    		 int rtn = Goods_Logic.userAddGoods(role_id, 362, 1, 53);
				              if (rtn > 0)
				              {
				                	  str= "恭喜您获得天赋丹(金)*1！";
				              }
				    	 }else  if(r_int==2) {
				    		 int rtn = Goods_Logic.userAddGoods(role_id, 363, 1, 53);
				              if (rtn > 0)
				              {
				            	  str= "恭喜您获得天赋丹(木)*1！";
				              }
				    	 }else  if(r_int==3) {
				    		 int rtn = Goods_Logic.userAddGoods(role_id, 364, 1, 53);
				              if (rtn > 0)
				              {
				            	  str= "恭喜您获得天赋丹(水)*1！";
				              }
				    	 }else  if(r_int==4) {
				    		 int rtn = Goods_Logic.userAddGoods(role_id, 365, 1, 53);
				              if (rtn > 0)
				              {
				            	  str= "恭喜您获得天赋丹(火)*1！";
				              }
				    	 }else  if(r_int==5) {
				    		 int rtn = Goods_Logic.userAddGoods(role_id, 366, 1, 53);
				              if (rtn > 0)
				              {
				            	  str= "恭喜您获得天赋丹(土)*1！";
				              }
				    	 }
				    	 
				     }else {
				    	 RequestProcess.sendMsgBox_Type5(rps, "您没有这个道具了！","确定",1055,4,0,0,0,0);
		            	 return 1;
				     }
		       }
		       else if (gid != 517) {
		         RequestProcess.sendMsgBox(rps, "使用'天赋丹宝箱'出错了，请稍后再尝试");
		       } else {
		         RequestProcess.sendMsgBox_Type5(rps, "您没有'天赋丹宝箱'了","确定",1055,4,0,0,0,0);
            	 return 1;
		       }
		       if(str != null) {
		       gpibean = new GLN_Page_Item_Bean();
		       gpibean.setType(10);
		       gpibean.setContent(str);
		       gpibean.setIs_NewLine(1);
		       gpPack.list.add(gpibean);
		       gpibean = new GLN_Page_Item_Bean();
		       gpibean.setType(53);
		       gpibean.setContent("打开10个");
		       gpibean.setP1(517);
		       gpibean.setP2(10);
		       gpibean.setAct_id(5002);
		       gpibean.setIs_NewLine(1);
		       gpPack.list.add(gpibean);
		       }
		     if (flag)
		     {
		    	 rps.bufHT.put(Integer.valueOf(600), gpPack);
		     }
		     return 1;
		   }


	
}

