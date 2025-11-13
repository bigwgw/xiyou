package com.game.xiyou.sky_module;


import java.util.Timer;
import java.util.TimerTask;

import com.game.xiyou.SanGuoUtil;
import com.game.xiyou.bean.HDNpcBean;
import com.game.xiyou.bean.TitleBean;
import com.game.xiyou.bean.UserRole;
import com.game.xiyou.bean.VipRoleInfo;
import com.game.xiyou.bean.YearBean;
import com.game.xiyou.db.TitleDAO;
import com.game.xiyou.logic.ChatLogic;
import com.game.xiyou.logic.Goods_Logic;
import com.game.xiyou.logic.HDLogic;
import com.game.xiyou.logic.TempLogic;
import com.game.xiyou.logic.TitleLogic;
import com.game.xiyou.logic.User;
import com.game.xiyou.logic.VipLogic;
import com.game.xiyou.manager.Session;
import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
import com.sjgo5.forum.Util;
import com.sjgo5.wapportal.util.DbConnectionManager;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.Calendar;

public class RequestDaysign {
	
	 public static int user_daysign(SanguoRequest req, SanguoResponse rps, Session ses)
	 {
		 GLN_Page_Pack gpPack = new GLN_Page_Pack();
		 
	     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
	     String str = null;
	     String msg;
	     int gid = req.getP1();
	     int state = req.getP2();
	     int hd_id=1;
	     int user_id=ses.getUserId();
	     long ds_time=ses.getdaysign();
	     boolean flag = true;
	     final UserRole ur = User.getUserManagerCache(ses.getSid()).getUserRole();
	     gpPack.setPage_id(5020);
	 
	     gpPack.setPage_type(1);
	 
	     gpPack.setTitle("每日签到");
	 
	     gpPack.setImgId(0);
	 
	     gpPack.setPage_style(2);
	 
	     gpPack.setRtn_p1(4);
	     gpPack.setRtn_p2(0);
	     gpPack.setRtn_p3(0);
	     gpPack.setRtn_p4(0);
	     gpPack.setRtn_p5(0);
	     
	     gpibean = new GLN_Page_Item_Bean();
	     gpibean.setType(80);
	     gpibean.setContent("110103");
	     gpibean.setIs_NewLine(1);
	     gpPack.list.add(gpibean);
	     if(state==0) {
	     gpibean = new GLN_Page_Item_Bean();
	     gpibean.setType(10);
	     gpibean.setContent("每日签到获取资源！不支持补签哦");
	     gpibean.setIs_NewLine(1);
	     gpPack.list.add(gpibean);
	     
	     gpibean = new GLN_Page_Item_Bean();
	     gpibean.setType(17);
	     gpibean.setContent("您已签到："+select_user_allsign(ses.getRoleid())+"天");
	     gpibean.setIs_NewLine(1);
	     gpPack.list.add(gpibean);
	     if(select_user_daysign_ing(ses.getRoleid())==quest_day()&&
	    		 (System.currentTimeMillis()-select_user_daysign_date(ses.getRoleid())<86400000L)) {
	     gpibean = new GLN_Page_Item_Bean();
	     gpibean.setType(17);
	     gpibean.setContent("明日可获得奖励："+quest_daysign_gift(select_user_daysign(ses.getRoleid()),ur.getLvl()));
	     gpibean.setIs_NewLine(1);
	     gpPack.list.add(gpibean);
	     }else {
	    	 gpibean = new GLN_Page_Item_Bean();
		     gpibean.setType(17);
		     gpibean.setContent("今日可获得奖励："+quest_daysign_gift(select_user_daysign(ses.getRoleid()),ur.getLvl()));
		     gpibean.setIs_NewLine(1);
		     gpPack.list.add(gpibean);
	     }
	     gpibean = new GLN_Page_Item_Bean();
	     gpibean.setType(17);
	     gpibean.setContent("(vip5玩家签到双倍奖励)");
	     gpibean.setIs_NewLine(1);
	     gpPack.list.add(gpibean);
	     UserRole ur1 = User.getUserManagerCache(req.getSid()).getUserRole();
	     gpibean = new GLN_Page_Item_Bean();
	     gpibean.setType(16);
	     gpibean.setContent("在线半小时：");
	     gpibean.setIs_NewLine(1);
	     gpPack.list.add(gpibean);
	     
	     if(ur1.getJl_times()>0) {
	    	 gpibean = new GLN_Page_Item_Bean();
		     gpibean.setType(16);
		     gpibean.setContent("已完成");
		     gpibean.setIs_NewLine(0);
		     gpPack.list.add(gpibean);
	     }else {
	    	 gpibean = new GLN_Page_Item_Bean();
		     gpibean.setType(10);
		     gpibean.setContent("未完成");
		     gpibean.setIs_NewLine(0);
		     gpPack.list.add(gpibean);
	     }
	     
	     gpibean = new GLN_Page_Item_Bean();
	     gpibean.setType(16);
	     gpibean.setContent("体力值战斗10次：");
	     gpibean.setIs_NewLine(1);
	     gpPack.list.add(gpibean);
	     YearBean bean = TitleLogic.getUserYear(ses.getRoleid(), 0, 0);
	       if (bean == null) {
	         bean = new YearBean();
	       }
	     if(bean.getFight()>=0) {
	    	 gpibean = new GLN_Page_Item_Bean();
		     gpibean.setType(10);
		     gpibean.setContent("未完成");
		     gpibean.setIs_NewLine(0);
		     gpPack.list.add(gpibean);
	     }else {
	    	 gpibean = new GLN_Page_Item_Bean();
		     gpibean.setType(16);
		     gpibean.setContent("已完成");
		     gpibean.setIs_NewLine(0);
		     gpPack.list.add(gpibean);
	    	
	     }
	     if(select_user_daysign_ing(ses.getRoleid())==quest_day()&&
	    		 (System.currentTimeMillis()-select_user_daysign_date(ses.getRoleid())<86400000L)) {
	    	 gpibean = new GLN_Page_Item_Bean();
		     gpibean.setType(16);
		     gpibean.setContent("今日已签到");
		     gpibean.setIs_NewLine(1);
		     gpPack.list.add(gpibean);
	     }else {
	    	  gpibean = new GLN_Page_Item_Bean();
		         gpibean.setType(65);
		         gpibean.setContent("签到");
		         gpibean.setAct_id(5020);
		         gpibean.setP2(1);
		         gpibean.setIs_NewLine(1);
		         gpPack.list.add(gpibean);
	     }
	     }else if(state==1) {
	    	  str=day_sign(req,rps,ses);
	    	  RequestProcess.sendMsgBox_Type5(rps, str,"确定",5020,0,0,0,0,0);
	    	  return 1;
	     }
	     if (flag)
	     {
	    	 rps.bufHT.put(Integer.valueOf(600), gpPack);
	     }
		 return 1;
	 }
	 private static String day_sign(SanguoRequest req, SanguoResponse rps, Session ses) {
		String str=null;
		String gift=null;
		int gift_id=0;
		int roleid=ses.getRoleid();
		 VipRoleInfo vip = VipLogic.getUserVipInfo(roleid);
		 UserRole ur1 = User.getUserManagerCache(req.getSid()).getUserRole();
		int day=select_user_daysign(roleid)+1;
		 if(select_user_daysign_ing(ses.getRoleid())==quest_day()&&
	    		 (System.currentTimeMillis()-select_user_daysign_date(ses.getRoleid())<86400000L)) {
			 str="您今日已经签到过了。";
			 return str;
		 }
		 YearBean bean = TitleLogic.getUserYear(ses.getRoleid(), 0, 0);
	       if (bean == null) {
	         bean = new YearBean();
	       }
	     if(bean.getFight()>=0) {
	    	 str="您还未完成今日体力值战斗任务。";
			 return str;
	     }
	     if(ur1.getJl_times()<0) {
	    	 str="您还未完成今日在线半小时任务。";
			 return str;
	     }
		if(day==1) {
			if(vip!=null&&vip.getLevel()>=8) {
				Goods_Logic.userAddGoods(roleid, 496, 30, 147);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得钱袋子x10，vip8用户已额外赠送钱袋子x20");
			}
			else if(vip!=null&&vip.getLevel()>=5) {
				Goods_Logic.userAddGoods(roleid, 496, 20, 147);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得钱袋子x10，vip5用户已额外赠送钱袋子x10");
			}else {
				Goods_Logic.userAddGoods(roleid, 496, 10, 147);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得钱袋子x10");
			}
		}else if(day==2) {
			if(vip!=null&&vip.getLevel()>=5) {
				Goods_Logic.userAddGoods(roleid, 151, 4, 147);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得强体丹[绑]x2，vip5用户已额外赠送强体丹[绑]x2");
			}else {
				Goods_Logic.userAddGoods(roleid, 151, 2, 147);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得强体丹[绑]x2");
			}
			
		}
		else if(day==3) {
			if(vip!=null&&vip.getLevel()>=8) {
				Goods_Logic.userAddGoods(roleid, 508, 15, 147);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得一级灵珠[绑]x5，vip8用户已额外赠送一级灵珠[绑]x10");
			}
			else if(vip!=null&&vip.getLevel()>=5) {
				Goods_Logic.userAddGoods(roleid, 508, 10, 147);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得一级灵珠[绑]x5，vip5用户已额外赠送一级灵珠[绑]x5");
			}else {
				Goods_Logic.userAddGoods(roleid, 508, 5, 147);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得一级灵珠[绑]x5");
			}
		}else if(day==4) {
			if(vip!=null&&vip.getLevel()>=8) {
				Goods_Logic.userAddGoods(roleid, 488, 15, 147);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得初级坐骑丹[绑]x5，vip8用户已额外赠送初级坐骑丹[绑]x10");
			}
			else if(vip!=null&&vip.getLevel()>=5) {
				Goods_Logic.userAddGoods(roleid, 488, 10, 147);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得初级坐骑丹[绑]x5，vip5用户已额外赠送初级坐骑丹[绑]x5");
			}else {
				Goods_Logic.userAddGoods(roleid, 488, 5, 147);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得初级坐骑丹[绑]x5");
			}
		}
		else if(day==5) {
			if(ur1.getLvl()<=40) {
				gift_id=505;
				gift="初级仙宠金丹[绑]x5";
			}else if(ur1.getLvl()<=70) {
				gift_id=506;
				gift="高级仙宠金丹[绑]x5";
			}else if(ur1.getLvl()>70) {
				gift_id=507;
				gift="特级仙宠金丹[绑]x5";
			}
			if(vip!=null&&vip.getLevel()>=8) {
				Goods_Logic.userAddGoods(roleid, gift_id, 15, 147);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得"+gift+"，vip8用户已额外赠送"+gift+","+gift);
			}
			else if(vip!=null&&vip.getLevel()>=5) {
				Goods_Logic.userAddGoods(roleid, gift_id, 10, 147);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得"+gift+"，vip5用户已额外赠送"+gift);
			}else {
				Goods_Logic.userAddGoods(roleid, gift_id, 5, 147);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得"+gift);
			}
		}else if(day==6) {
			if(vip!=null&&vip.getLevel()>=8) {
				TempLogic.userAddGold(ses.getRoleid(),600, 2, 0, 0);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得金砖x200，vip8用户已额外赠送金砖x400");
			}
			else if(vip!=null&&vip.getLevel()>=5) {
				TempLogic.userAddGold(ses.getRoleid(),400, 2, 0, 0);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得金砖x200，vip5用户已额外赠送金砖x200");
			}else {
				TempLogic.userAddGold(ses.getRoleid(),200, 2, 0, 0);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得金砖x200");
			}
		}
		else if(day==7) {
			if(vip!=null&&vip.getLevel()>=8) {
				Goods_Logic.userAddGoods(roleid, 432, 3, 147);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得唤神符x1，vip8用户已额外赠送唤神符x2");
			}
			else if(vip!=null&&vip.getLevel()>=5) {
				Goods_Logic.userAddGoods(roleid, 432, 2, 147);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得唤神符x1，vip5用户已额外赠送唤神符x1");
			}else {
				Goods_Logic.userAddGoods(roleid, 432, 1, 147);
				str="签到成功！请查看系统信息。";
				ChatLogic.addSystemMessage(roleid, "您已成功签到，获得唤神符x1");
			}
		}
		add_user_daysign(roleid);
		return str;
	}
	public static String quest_daysign_gift(int day,int lvl)
	 {
		 String str=null;
		 switch(day) {
		 case 0:
			 str="钱袋子x10";
		     break;
		 case 1:
			 str="强体丹[绑]x2";
			 break;
		 case 2:
			 str="一级灵珠[绑]x5";
			 break;
		 case 3:
			 str="初级坐骑丹[绑]x5";
			 break;
			
		 case 4:
			 if(lvl<=40)
				 str="初级仙宠金丹[绑]x5";
				 if(lvl<=70)
					 str="高级仙宠金丹[绑]x5";
				 if(lvl>70)
					 str="特级仙宠金丹[绑]x5";
				 break;
		 case 5:
			 str="金砖x200";
			 break;
		 case 6:
			 str="唤神符x1";
			 break;
		 }
		 return str;
	 }
	public static int quest_day() {
        Calendar calendar = Calendar.getInstance();
        int dayOfWeek = calendar.get(Calendar.DAY_OF_WEEK);
        return dayOfWeek;
    }
    private static int select_user_daysign(int role_id) {
		 Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     int rtn = 0;
	     String riqi=null;
	     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
	       pstmt = con.prepareStatement("select day_sign from xiyou_user_daysign where role_id=?");
	       pstmt.setInt(1, role_id);
	       rs = pstmt.executeQuery();
	       if (rs.next())
	       {
	         rtn = rs.getInt("day_sign");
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
    private static int select_user_daysign_ing(int role_id) {
		 Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     int rtn = 0;
	     String riqi=null;
	     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
	       pstmt = con.prepareStatement("select day_sign_ing from xiyou_user_daysign where role_id=?");
	       pstmt.setInt(1, role_id);
	       rs = pstmt.executeQuery();
	       if (rs.next())
	       {
	         rtn = rs.getInt("day_sign_ing");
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
    private static long select_user_daysign_date(int role_id) {
		 Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     long rtn = 0;
	     String riqi=null;
	     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
	       pstmt = con.prepareStatement("select signdate_time from xiyou_user_daysign where role_id=?");
	       pstmt.setInt(1, role_id);
	       rs = pstmt.executeQuery();
	       if (rs.next())
	       {
	    	   Timestamp timestamp = rs.getTimestamp("signdate_time");
	    	    rtn = timestamp.getTime();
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
    private static int select_user_allsign(int role_id) {
		 Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     int rtn = 0;
	     String riqi=null;
	     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
	       pstmt = con.prepareStatement("select all_sign from xiyou_user_daysign where role_id=?");
	       pstmt.setInt(1, role_id);
	       rs = pstmt.executeQuery();
	       if (rs.next())
	       {
	         rtn = rs.getInt("all_sign");
	       }else {
	    	   rtn=-1;
	       }
	       pstmt.close();
	       if (rtn == -1) {
	           pstmt = con.prepareStatement("INSERT INTO xiyou_user_daysign SET day_sign =0,all_sign=0, role_id = ? ,signdate_time=now(),day_sign_ing=0");
	           pstmt.setInt(1, role_id);
	          if(pstmt.executeUpdate()!=1) {
	         	 rtn=-2;
	          }else rtn=0;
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
    private static int add_user_daysign(int role_id) {
		 Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     int rtn = 0;
	     String riqi=null;
	     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
	       pstmt = con.prepareStatement("select day_sign from xiyou_user_daysign where role_id=?");
	       pstmt.setInt(1, role_id);
	       rs = pstmt.executeQuery();
	       if (rs.next())
	       {
	         rtn = rs.getInt("day_sign");
	       }else {
	    	   rtn=-1;
	       }
	       pstmt.close();
	       if (rtn != -1) {
	    	   if(rtn==6) {
	    		   pstmt = con.prepareStatement("UPDATE xiyou_user_daysign SET day_sign =0, all_sign =all_sign+1, signdate_time=now(), day_sign_ing=? WHERE role_id = ?");
	    	   }else {
	           pstmt = con.prepareStatement("UPDATE xiyou_user_daysign SET day_sign =day_sign+1, all_sign =all_sign+1, signdate_time=now(), day_sign_ing=? WHERE role_id = ? ");
	    	   }
	           pstmt.setInt(1, quest_day());
	           pstmt.setInt(2, role_id);
	          if(pstmt.executeUpdate()!=1) {
	         	 rtn=-2;
	          }else rtn=2;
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
