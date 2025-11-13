package com.game.xiyou.sky_module;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import com.game.xiyou.SanGuoUtil;
import com.game.xiyou.bean.HDNpcBean;
import com.game.xiyou.bean.TitleBean;
import com.game.xiyou.bean.UserRole;
import com.game.xiyou.db.GoodsDAO;
import com.game.xiyou.db.RoleDAO;
import com.game.xiyou.logic.ChatLogic;
import com.game.xiyou.logic.Goods_Logic;
import com.game.xiyou.logic.HDLogic;
import com.game.xiyou.logic.TempLogic;
import com.game.xiyou.logic.TitleLogic;
import com.game.xiyou.logic.User;
import com.game.xiyou.manager.Session;
import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
import com.sjgo5.forum.Util;
import com.sjgo5.wapportal.util.DbConnectionManager;

public class RequestXianshihuodong {

	 public static int xianshi_chongji(SanguoRequest req, SanguoResponse rps, Session ses)
	 {
		 GLN_Page_Pack gpPack = new GLN_Page_Pack();
		 
	     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
	     String str = null;
	     String msg;
	     int gid = req.getP1();
	     int state = req.getP2();
	     int hd_id=1;
	     int user_id=ses.getUserId();
	     boolean flag = true;
	 
	     gpPack.setPage_id(5006);
	 
	     gpPack.setPage_type(1);
	 
	     gpPack.setTitle("限时冲级");
	 
	     gpPack.setImgId(0);
	 
	     gpPack.setPage_style(2);
	 
	     gpPack.setRtn_p1(4);
	     gpPack.setRtn_p2(0);
	     gpPack.setRtn_p3(0);
	     gpPack.setRtn_p4(0);
	     gpPack.setRtn_p5(0);
	     
	     gpibean = new GLN_Page_Item_Bean();
	     gpibean.setType(80);
	     gpibean.setContent("110290");
	     gpibean.setIs_NewLine(1);
	     gpPack.list.add(gpibean);
	     if(state==0) {
	     gpibean = new GLN_Page_Item_Bean();
	     gpibean.setType(10);
	     gpibean.setContent("新服冲级活动，活动时间结束时，排行最一可获得稀有金仙自选奖励哦！注：一个账号只能报名一个角色！");
	     gpibean.setIs_NewLine(1);
	     gpPack.list.add(gpibean);
	     gpibean = new GLN_Page_Item_Bean();
	     gpibean.setType(17);
	     gpibean.setContent("注：一个账号只能报名一个角色！且只有报名角色可以领取奖励");
	     gpibean.setIs_NewLine(1);
	     gpPack.list.add(gpibean);
	     
	     if(is_start(hd_id)==true && is_end(hd_id)==false)
	     {
	    	 long s_time=get_hd_time(hd_id,2);
	    	 str =SanGuoUtil.getLeavingTime(Util.formatTime(s_time, "yyyy-MM-dd HH:mm:ss"));
	    	 final TitleBean tb = TitleLogic.getUserRate(ses.getRoleid(), ses.getUserRole());
	    	 gpibean = new GLN_Page_Item_Bean();
	         gpibean.setType(15);
	         gpibean.setContent("距离活动结束还有"+str);
	         gpibean.setIs_NewLine(1);
	         gpPack.list.add(gpibean);
	         int role=baoming_cha(hd_id,user_id);
	         if (role>0) {
	        final UserRole user = TempLogic.getUserRoleBuf(role);
	         int lvl=user.getLvl();
	         gpibean = new GLN_Page_Item_Bean();
	         gpibean.setType(16);
	         gpibean.setContent("您当前报名角色的等级："+user.getName()+" "+lvl+"级");
	         gpibean.setIs_NewLine(1);
	         gpPack.list.add(gpibean);
	         int paiming=paiming(hd_id,user_id);
	        if(paiming>=0) {
	         gpibean = new GLN_Page_Item_Bean();
	         gpibean.setType(16);
	         gpibean.setContent("目前排名  第"+(paiming+1));
	         gpibean.setIs_NewLine(1);
	         gpPack.list.add(gpibean);
	         }else {
	        	 gpibean = new GLN_Page_Item_Bean();
		         gpibean.setType(16);
		         gpibean.setContent("排名错误");
		         gpibean.setIs_NewLine(1);
		         gpPack.list.add(gpibean);
	         }
	        if(role==ses.getRoleid()) {
	         gpibean = new GLN_Page_Item_Bean();
		     gpibean.setType(65);
		     gpibean.setContent("刷新等级");
		     gpibean.setAct_id(5008);
		     gpibean.setIs_NewLine(1);
		     gpPack.list.add(gpibean);
		     }
	          }
	           else {
	        	 gpibean = new GLN_Page_Item_Bean();
	  	         gpibean.setType(10);
	  	         gpibean.setContent("您还未报名");
	  	         gpibean.setIs_NewLine(1);
	  	         gpPack.list.add(gpibean);
	  	         
	  	         gpibean = new GLN_Page_Item_Bean();
	  	         gpibean.setType(65);
	  	         gpibean.setContent("我要报名");
	  	         gpibean.setAct_id(5007);
	  	         gpibean.setIs_NewLine(1);
	  	         gpPack.list.add(gpibean);
	           }
	         
	     }else if(is_end(hd_id)==true){
	    	 int role=baoming_cha(hd_id,user_id);
	    	 gpibean = new GLN_Page_Item_Bean();
		     gpibean.setType(10);
		     gpibean.setContent("活动已结束。");
		     gpibean.setIs_NewLine(1);
		     gpPack.list.add(gpibean);
		     if(role>0) {
		    	 final UserRole user = TempLogic.getUserRoleBuf(role);
		    	 int lvl=user.getLvl();
		         gpibean = new GLN_Page_Item_Bean();
		         gpibean.setType(16);
		         gpibean.setContent("您报名角色的等级："+user.getName()+" "+lvl+"级");
		         gpibean.setIs_NewLine(1);
		         gpPack.list.add(gpibean);
		         int paiming=paiming(hd_id,user_id);
		        if(paiming>=0) {
		         gpibean = new GLN_Page_Item_Bean();
		         gpibean.setType(16);
		         gpibean.setContent("排名  第"+(paiming+1));
		         gpibean.setIs_NewLine(1);
		         gpPack.list.add(gpibean);
		         }else {
		        	 gpibean = new GLN_Page_Item_Bean();
			         gpibean.setType(16);
			         gpibean.setContent("排名错误");
			         gpibean.setIs_NewLine(1);
			         gpPack.list.add(gpibean);
		         }
		        if(role==ses.getRoleid()) {
		        	if(lingqu_cha(hd_id,user_id,ses.getRoleid())==0) {
		        gpibean = new GLN_Page_Item_Bean();
	  	         gpibean.setType(65);
	  	         gpibean.setContent("领取排名奖励");
	  	         gpibean.setAct_id(5009);
	  	         gpibean.setIs_NewLine(1);
	  	         gpPack.list.add(gpibean);
		        }else {
		        gpibean = new GLN_Page_Item_Bean();
		         gpibean.setType(16);
		         gpibean.setContent("已领取");
		         gpibean.setIs_NewLine(1);
		         gpPack.list.add(gpibean);
		         }
		        }
		     }
	    	 
	     }else if(is_start(hd_id)==false){
	    	 long s_time=get_hd_time(hd_id,1);
	    	 str=SanGuoUtil.getLeavingTime(Util.formatTime(s_time, "yyyy-MM-dd HH:mm:ss"));
	    	 gpibean = new GLN_Page_Item_Bean();
		     gpibean.setType(10);
		     gpibean.setContent("距离活动开始还有"+str+"。");
		     gpibean.setIs_NewLine(1);
		     gpPack.list.add(gpibean);
	     }
	     gpibean = new GLN_Page_Item_Bean();
	     gpibean.setType(62);
	     gpibean.setContent("刷新");
	     gpibean.setAct_id(5006);
	     gpibean.setIs_NewLine(1);
	     gpPack.list.add(gpibean);
	     
	     gpibean = new GLN_Page_Item_Bean();
	     gpibean.setType(62);
	     gpibean.setContent("查看排行");
	     gpibean.setAct_id(1192);
	     gpibean.setP1(1);
	     gpibean.setIs_NewLine(0);
	     gpPack.list.add(gpibean);
	     
	     gpibean = new GLN_Page_Item_Bean();
	     gpibean.setType(62);
	     gpibean.setContent("奖励说明");
	     gpibean.setAct_id(5006);
	     gpibean.setP2(2);
	     gpibean.setIs_NewLine(1);
	     gpPack.list.add(gpibean);
	     }else if(state==2) {
	    	 int actid=147;
	    	 HDNpcBean bean = HDLogic.getHDNpcInfoById(actid);
	    	 gpibean = new GLN_Page_Item_Bean();
		     gpibean.setType(17);
		     gpibean.setContent(bean.getDescr());
		     gpibean.setIs_NewLine(1);
		     gpPack.list.add(gpibean);
	     }
	     
	     if (flag)
	     {
	    	 rps.bufHT.put(Integer.valueOf(600), gpPack);
	     }
		 return 1;
	 }
	 public static int xianshi_chongji_jl(SanguoRequest req, SanguoResponse rps, Session ses)
	 {
	 	int lvl=User.getLvl(ses.getRoleid());
	 	int user_id=ses.getUserId();
	 	int role_id=ses.getRoleid();
	 	int hd_id=147;
	 	int pm,type;
	 	int rtn=baoming_cha(hd_id,user_id);
	 	if(rtn>0 && rtn==ses.getRoleid()) {
	 		pm=paiming(hd_id,user_id)+1;
	 		switch(pm) {
	 		case 1:
	 			type=1;
	 			break;
	 		case 2:
	 			type=2;
	 			break;
	 		case 3:
	 			type=3;
	 			break;
	 		case 4:
	 			type=4;
	 			break;
	 		case 5:
	 			type=5;
	 			break;
	 		case 6:
	 			type=6;
	 			break;
	 		case 7:
	 			type=7;
	 			break;
	 		case 8:
	 			type=8;
	 			break;
	 		case 9:
	 			type=9;
	 			break;
	 		case 10:
	 			type=10;
	 			break;
	 			default :
	 			type=pm;
	 			break;
	 		}
	 		if(type>0) {
	 		    jiangli_lingqu(req,rps,ses,type);
	 		}
	 		return 1;
	 	}else {
	 		RequestProcess.sendMsgBox(rps, "没有您的报名信息，领取失败！");
	 		return 1;
	 	}
	 }
public static int jiangli_lingqu(SanguoRequest req, SanguoResponse rps, Session ses,int type) {
	
	int role_id=ses.getRoleid();
	int wupin_id = 0;
	int jz = 0;
	int yl = 0;
	int num = 0;
	int hd_id=147;
	int user_id=ses.getUserId();
	String str;
	int rtn=lingqu_set(hd_id,user_id,role_id);
	 UserRole ur = User.reloadUserRole(ses.getRoleid());
	
	 if(rtn==1) {
	if(type==1) {
		wupin_id=499;
		jz=10000;
		num=1;
		str="恭喜您获得排名第一奖励：第6批自选金仙*1、金砖*10000！";
	} else if(type==2) {
		wupin_id=500;
		jz=8000;
		num=1;
		str="恭喜您获得排名第二奖励：第3批自选金仙*1、金砖*8000！";
	}else if(type==3) {
		wupin_id=500;
		jz=5000;
		num=1;
		str="恭喜您获得排名第三奖励：第3批自选金仙*1、金砖*5000！";
	}else if(type==4) {
		wupin_id=447;
		num=10;
		yl=500000;
		str="恭喜您获得排名第四奖励：封神榜*10、银两*500000！";
	}else if(type==5) {
		wupin_id=447;
		num=10;
		yl=500000;
		str="恭喜您获得排名第五奖励：封神榜*10、银两*500000！";
	}else if(type>5&&type<11) {
		wupin_id=447;
		num=5;
		yl=200000;
		str="恭喜您获得排名前十奖励：封神榜*5、银两*200000！";
	}else {
		yl=50000;
		str="恭喜您获得排名参与奖：银两*50000！";
	}
	if(wupin_id>0 && num >0) {
		Goods_Logic.userAddGoods(ses.getRoleid(), wupin_id, num, 147);
	}
	if(jz>0) {
		 TempLogic.userAddGold(ses.getRoleid(),jz, 2, 0, 0);
	}
	if(yl>0) {
		RoleDAO.updateRoleAtt(ses.getRoleid(), yl, "update xiyou_user_role set silver = silver + ? where id = ?");
		GoodsDAO.saveLog_Money(ses.getRoleid(), yl,5,0,0, ur.getSilver());
	}
	if(str!=null) {
	ChatLogic.addSystemMessage(ses.getRoleid(), str);
	RequestProcess.sendMsgBox(rps, "领取成功");
	}else {
	RequestProcess.sendMsgBox(rps, "领取失败");
	}
	}else{
		RequestProcess.sendMsgBox(rps, "您已经领取过了");
	}
	return 1;
}
public static int lingqu_cha(int hd_id ,int user_id,int role_id)
{
	 Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT state FROM xiyou_chongji_log WHERE user_id = ? AND role_id=? ");
       pstmt.setInt(1, user_id);
       pstmt.setInt(2, role_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         rtn=rs.getInt("state");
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
public static int lingqu_set(int hd_id,int user_id,int role_id)
{
Connection con = null;
PreparedStatement pstmt = null;
ResultSet rs = null;
int rtn = 0;
try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
  pstmt = con.prepareStatement("SELECT user_id,role_id,state FROM xiyou_chongji_log WHERE user_id = ? AND role_id=?");
  pstmt.setInt(1, user_id);
  pstmt.setInt(2, role_id);
  rs=pstmt.executeQuery();
  if (rs.next()) {
    rtn=rs.getInt("state");
    if(rtn==1) {
    	rtn=-1;
    }else rtn=1;
  }
  pstmt.close();
  if (rtn > 0) {
      pstmt = con.prepareStatement("UPDATE xiyou_chongji_log SET state =1 WHERE user_id = ? AND role_id=?");
      pstmt.setInt(1, user_id);
      pstmt.setInt(2, role_id);
     if(pstmt.executeUpdate()!=1) {
    	 rtn=-2;
     }else rtn=1;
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
public static int xianshi_chongji_sx(SanguoRequest req, SanguoResponse rps, Session ses)
{
	int lvl=User.getLvl(ses.getRoleid());
	int user_id=ses.getUserId();
	int role_id=ses.getRoleid();
	int hd_id=147;
	 long lastacttime = 0L;
     try {
       lastacttime = ((Long)ses.getAttribute("hd_chongji_sx_time")).longValue();
     } catch (Exception localException2) {
     }
     if (System.currentTimeMillis() - lastacttime < 60000L) {
         RequestProcess.sendMsgBox(rps, "十分钟可以刷新一次，请稍后");
         return 1;
       }
    ses.setAttribute("hd_chongji_sx_time", Long.valueOf(System.currentTimeMillis()));
	int rtn=set_chongji_lv(hd_id,user_id,role_id,lvl);
	if(rtn==1) {
		RequestProcess.sendMsgBox(rps, "刷新成功！");
		return 1;
	}else {
		RequestProcess.sendMsgBox(rps, "刷新失败！");
		return 1;
	}
}
public static int xianshi_chongji_bm(SanguoRequest req, SanguoResponse rps, Session ses)
{
	int lvl=User.getLvl(ses.getRoleid());
	int user_id=ses.getUserId();
	int role_id=ses.getRoleid();
	int hd_id=147;
	if(lvl<10) {
		RequestProcess.sendMsgBox(rps, "10级以上的玩家才可以报名参加哦！");
		return 1;
	}
	int rtn=baoming_ing(hd_id,user_id,role_id,0,lvl);
	if(rtn==1) {
		RequestProcess.sendMsgBox(rps, "恭喜您报名成功！加油冲级吧！");
		return 1;
	}else {
		RequestProcess.sendMsgBox(rps, "您同账号下已有角色报名！");
		return 1;
	}
}
public static int set_chongji_lv(int hd_id ,int user_id,int role_id,int lvl)
{
	 Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("UPDATE xiyou_chongji_log SET level=?,update_time=now() WHERE user_id = ? AND role_id=?");
       pstmt.setInt(1, lvl);
       pstmt.setInt(2, user_id);
       pstmt.setInt(3, role_id);
       if (pstmt.executeUpdate() != 1) {
         rtn=0;
       }else {
    	rtn=1;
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
public static int paiming(int hd_id ,int user_id)
{
	 Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT user_id,level FROM xiyou_chongji_log WHERE user_id = ? ");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         rtn=rs.getInt("level");
       }else {
    	rtn=0;
       }
       pstmt.close();
       if (rtn > 0) {
           pstmt = con.prepareStatement("SELECT COUNT(*) AS count FROM xiyou_chongji_log WHERE level > ?");
           pstmt.setInt(1, rtn);
           rs = pstmt.executeQuery();
           if (rs.next()) {
               rtn=rs.getInt("count");
             }else {
          	rtn=-1;
             }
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
public static int baoming_cha(int hd_id ,int user_id)
{
	 Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT user_id,role_id FROM xiyou_chongji_log WHERE user_id = ? ");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         rtn=rs.getInt("role_id");
       }else {
    	rtn=-1;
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
public static int baoming_ing(int hd_id ,int user_id,int role_id,int state,int lvl)
{
	 Connection con = null;
     PreparedStatement pstmt = null;
     ResultSet rs = null;
     int rtn = 0;
     label202: 
     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
       pstmt = con.prepareStatement("SELECT user_id,state FROM xiyou_chongji_log WHERE user_id = ? ");
       pstmt.setInt(1, user_id);
       rs = pstmt.executeQuery();
       if (rs.next()) {
         rtn=-1;
       }else {
    	   rtn=0;
       }
       pstmt.close();
 
       if (rtn == 0) {
         pstmt = con.prepareStatement("INSERT INTO xiyou_chongji_log (user_id,role_id,level,update_time) VALUES(?,?,?,now())");
         pstmt.setInt(1, user_id);
         pstmt.setInt(2, role_id);
         pstmt.setInt(3, lvl);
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
	 
	 
	 
private static boolean is_start(int hd_id) {
		long start;
		start=get_hd_time(hd_id,1);
		if(System.currentTimeMillis()>start) {
		return true;
		}
		return false;
}
private static boolean is_end(int hd_id) {
	long end;
	end=get_hd_time(hd_id,2);
	if(System.currentTimeMillis()>end) {
	return true;
	}
	return false;
}
public static long get_hd_time(int hd_id ,int type)
	   {
	     Connection con = null;
	     PreparedStatement pstmt = null;
	     ResultSet rs = null;
	     long rtn = 0;
	 
	     if(type==1) {
	     try {
	       con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
	       pstmt = con.prepareStatement("SELECT start_time FROM xiyou_xianshi_hd WHERE id = ? ");
	       pstmt.setInt(1, hd_id);
	       rs = pstmt.executeQuery();
	       if (rs.next()) {
	    	   Timestamp timestamp = rs.getTimestamp("start_time");
	    	    rtn = timestamp.getTime();
	       }else {
	    	   rtn=-1;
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
	   }else if(type==2) {
			     try { con = DbConnectionManager.getConnection(SanGuoUtil.DB_NAME);
			     pstmt = con.prepareStatement("SELECT end_time FROM xiyou_xianshi_hd WHERE id = ? ");
			       pstmt.setInt(1, hd_id);
			       rs = pstmt.executeQuery();
			       if (rs.next()) {
			    	   Timestamp timestamp = rs.getTimestamp("end_time");
			    	    rtn = timestamp.getTime();
			       }else {
			    	   rtn=-1;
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
