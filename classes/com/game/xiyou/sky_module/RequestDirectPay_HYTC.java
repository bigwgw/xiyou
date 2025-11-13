 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.HttpUtils;
 import com.game.xiyou.MidasUtils;
 import com.game.xiyou.SanGuoUtil;
import com.game.xiyou.bean.UserRole;
import com.game.xiyou.bean.VersionInfo;
 import com.game.xiyou.bean.WeiXinTokenBean;
 import com.game.xiyou.bean.WeiXinUserBean;
import com.game.xiyou.db.GoodsDAO;
import com.game.xiyou.db.New_selecthdDAO;
import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
import com.game.xiyou.logic.Goods_Logic;
import com.game.xiyou.logic.IDCardLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.Subarea_Info;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.mtk.logic.xyLogin_Logic;
 import com.game.xiyou.pay.PayDAO;
 import com.game.xiyou.pay.PayUtil;
 import com.game.xiyou.pay.bean.PayDetail;
 import com.game.xiyou.sky_module.pack.AliPay_Pack;
 import com.game.xiyou.sky_module.pack.CardPay_HYTC_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.game.xiyou.sky_module.pack.New_692_Pay_Pack;
 import com.game.xiyou.sky_module.pack.ZFBKey_Pack;
 import com.sjgo5.forum.bean.UserBean;
 import java.io.IOException;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.Collections;
 import java.util.HashMap;
 import java.util.List;
 import java.util.Map;
 import java.util.Map.Entry;
 import java.util.Random;
 import java.util.TreeMap;
 import net.sf.json.JSONObject;
 import org.apache.commons.codec.digest.DigestUtils;
 import org.apache.http.client.ClientProtocolException;
 import org.apache.http.client.methods.CloseableHttpResponse;
 import org.apache.http.client.methods.HttpPost;
 import org.apache.http.conn.ClientConnectionManager;
 import org.apache.http.entity.ByteArrayEntity;
 import org.apache.http.impl.client.DefaultHttpClient;
 import org.apache.http.params.HttpConnectionParams;
 import org.apache.http.params.HttpParams;
 import org.apache.http.util.EntityUtils;
 import org.dom4j.Document;
 import org.dom4j.DocumentHelper;
 import org.dom4j.Element;
 
 public class RequestDirectPay_HYTC
 {
   private static String LEASE_PAYCODE100 = "30000287752901";
   private static String LEASE_PAYCODE1000 = "30000287752904";
   private static String LEASE_PAYCODE2000 = "30000287752905";
   private static String LEASE_PAYCODE300 = "30000287752902";
   private static String LEASE_PAYCODE3000 = "30000287752906";
   private static String LEASE_PAYCODE500 = "30000287752903";
 
   public static int send_dPay_end_page(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     new GLN_Page_Item_Bean();
     gpPack.setPage_id(3006);
     gpPack.setPage_type(1);
     gpPack.setTitle("购买金砖");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(3001);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("如没有弹出失败提示框,说明您的充值信息已提交,正在处理中,请耐心等待.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     gpibean2.setType(15);
     gpibean2.setContent("您可以继续游戏,充值成功后会自动为您增加金砖并同时在系统消息中提醒您查看. （如果5分钟后金砖没有增加或未收到系统消息,请重新充值.）");
     gpibean2.setIs_NewLine(1);
     gpPack.list.add(gpibean2);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_CID_charging_mode(SanguoRequest req, SanguoResponse rps, Session ses) {
    if (req.getCid() == 999) {
       RequestProcess.sendMsgBox(rps, "请升级最新版的客户端");
       return 1;
     }if (req.getCid() == 998) {
       RequestDirectPay.send_apple_store(req, rps, ses);
       return 1;
     }if (req.getCid() == 989) {
       req.setP1(70);
       send_dPay_sel_page(req, rps, ses);
       return 1;
     }
     int usercid = ses.getCid();
     int version = req.getP1();
     String dhm=null;
     String str=null;
     if(version==1) {
    	 dhm=req.getP_str1();
    	 str=send_duihuanma_key(ses,dhm);
    	 RequestProcess.sendMsgBox(rps, str);
    	 return 1;
     }
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     new GLN_Page_Item_Bean();
     gpPack.setPage_id(1198);
     gpPack.setPage_type(1);
     gpPack.setTitle("兑换码");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(0);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     GLN_Page_Item_Bean gpibean3 = new GLN_Page_Item_Bean();
     gpibean3.setType(10);
     gpibean3.setContent("请输入兑换码:");
     gpibean3.setIs_NewLine(1);
     gpPack.list.add(gpibean3);
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
	 gpibean.setContent("");
     gpibean.setP1(21);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("确定");
     gpibean.setAct_id(1198);
     gpibean.setP1(1);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
     GLN_Page_Item_Bean gpibean19 = new GLN_Page_Item_Bean();
     gpibean19.setType(20);
     gpibean19.setContent("拥有金砖后您可以购买各种宝物,享受离恨天自动训练,挖宝等功能,使您在西游的世界中尽情驰骋.");
     gpibean19.setIs_NewLine(1);
     gpPack.list.add(gpibean19);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
   
   public static String send_duihuanma_key(Session ses,String duihuanma)
   {
	   String str=null;
	   int rtn,money;
	   long time=System.currentTimeMillis();
	  if ((ses == null) || (SanGuoUtil.SYS_IS_BUSY)) {
	       return "系统繁忙,请稍后再试.";
	     }
	     if (User.isFight(ses.getSid())) {
	       return "您有一场战斗正在进行中,不能使用娱乐场功能.";
	    }
	     if(duihuanma.substring(0, 8).equals("G7UqYf2a")) {
	    	 if(User.getLvl(ses.getRoleid())<45) {
	    		 str="您还没有达到45级，无法领取此兑换码！";
	    		 return str;
	    	 }
	    	 duihuanma="G7UqYf2a";
    		 str=RequestNewDhm.send_fuli_duihuanma(ses, duihuanma);
    		 return str;
    	 }
	     if(duihuanma.substring(0, 8).equals("Uk0jSV5X")) {
	    	 if(User.getLvl(ses.getRoleid())<60) {
	    		 str="您还没有达到60级，无法领取此兑换码！";
	    		 return str;
	    	 }
	    	 duihuanma="Uk0jSV5X";
    		 str=RequestNewDhm.send_fuli_duihuanma(ses, duihuanma);
    		 return str;
    	 }
	     if(duihuanma.substring(0, 8).equals("MCa6mtRT")) {
	    	 if(User.getLvl(ses.getRoleid())<75) {
	    		 str="您还没有达到75级，无法领取此兑换码！";
	    		 return str;
	    	 }
	    	 duihuanma="MCa6mtRT";
    		 str=RequestNewDhm.send_fuli_duihuanma(ses, duihuanma);
    		 return str;
    	 } 
//111
	     
	     if(duihuanma.substring(0, 8).equals("n0XmyX9D")) {
	    	 if(User.getLvl(ses.getRoleid())<80) {
	    		 str="您还没有达到80级，无法领取此兑换码！";
	    		 return str;
	    	 }
	    	 duihuanma="n0XmyX9D";
    		 str=RequestNewDhm.send_fuli_duihuanma(ses, duihuanma);
    		 return str;
    	 } if(duihuanma.substring(0, 8).equals("8P88J4GD")) {
	    	 if(User.getLvl(ses.getRoleid())<90) {
	    		 str="您还没有达90级，无法领取此兑换码！";
	    		 return str;
	    	 }
	    	 duihuanma="8P88J4GD";
    		 str=RequestNewDhm.send_fuli_duihuanma(ses, duihuanma);
    		 return str;
    	 } if(duihuanma.substring(0, 8).equals("PzX3VLCU")) {
	    	 if(User.getLvl(ses.getRoleid())<100) {
	    		 str="您还没有达到100级，无法领取此兑换码！";
	    		 return str;
	    	 }
	    	 duihuanma="PzX3VLCU";
    		 str=RequestNewDhm.send_fuli_duihuanma(ses, duihuanma);
    		 return str;
    	 }
	     if ((ses.getRoleid() == 0) ||(duihuanma ==null) ||(duihuanma.length()<21))
	     {
	       str = "您的输入有误,请重新输入";
	       return str;
	     }
	     rtn=New_selecthdDAO.use_duihuanma_pay(ses.getRoleid(), duihuanma);
	     if(rtn==-1) {
	    	 str="兑换码不存在或已使用";
	     }else if(rtn==1){
	    	 money=New_selecthdDAO.get_pay_duihuanma_money(duihuanma);
	    	 if(money==1) {
	    		 if(Goods_Logic.userAddGoods(ses.getRoleid(), 515, 1, 53) == 1) {
	    			 str= "感谢您的赞助，获得乾坤血包30天[绑]*1！";
	                 ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜!您获得了乾坤血包30天[绑]*1,祝您在游戏愉快.");
	    		 }
	    		 return str;
	    	 }
	    	 if(money>0) {
	    		UserRole ur = User.reloadUserRole(ses.getRoleid());
          	   TempLogic.userAddGold(ses.getRoleid(),money*100, 2, 0, 0);
          	   PayUtil.skyPayPresent(ses.getRoleid(),money*100);
               str= "感谢您的赞助，获得"+money*100+"金砖！";
               ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜!您提交的赞助已经确认,获得了"+money*100+"金砖,祝您在游戏愉快.");
				PayDAO.insertIOS_Pay(ses.getRoleid(),money*100, money, 9000, time+"-ios-"+ses.getRoleid()+"-"+money, 1, "1",1) ;
               GoodsDAO.saveLog_Gold(ses.getRoleid(), money*100,8,0,0, ur.getGold());
	    	 }else {
	    		 str="系统错误，请联系管理员。";
	    	 }
	     }
     return str;
   }
   public static int sendZFB_Key(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     rps.bufHT.put(Integer.valueOf(3005), new ZFBKey_Pack());
     return 1;
   }
   
   public static int send_CID_charging_mode_szf(SanguoRequest req, SanguoResponse rps, Session ses) {
     if ((req.getCid() < 980) && (req.getCid() > 989) && (SanGuoUtil.getMerId() == 7) && (FunctionSettingLogic.getHDStateFromMaster(136)) && (req.getSg_userid() > 6582888L) && (IDCardLogic.getIDCardBeanByUserid(RoleLogic.getMerchantUserByRoleid(ses.getRoleid())) == null)) {
       RequestIDCard.send_idcard_page(req, rps, ses);
       return 1;
     }if (req.getCid() == 999) {
       RequestProcess.sendMsgBox(rps, "请升级最新版的客户端");
       return 1;
     }if (req.getCid() == 998) {
       RequestDirectPay.send_apple_store(req, rps, ses);
       return 1;
     }
     int cid = ses.getCid();
     int version = req.getP5();
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     new GLN_Page_Item_Bean();
     gpPack.setPage_id(1198);
     gpPack.setPage_type(1);
     gpPack.setTitle("购买金砖");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(0);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (req.getCid() == 988) {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("小游戏暂时不支持苹果充值.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return 1;
     }
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     gpibean2.setType(10);
     gpibean2.setContent("您现在拥有:");
     gpibean2.setIs_NewLine(1);
     gpPack.list.add(gpibean2);
     GLN_Page_Item_Bean gpibean3 = new GLN_Page_Item_Bean();
     gpibean3.setType(15);
     gpibean3.setContent(new StringBuilder().append(String.valueOf(TempLogic.getUserGold(ses.getRoleid()))).append("金砖").toString());
     gpibean3.setIs_NewLine(2);
     gpPack.list.add(gpibean3);
     GLN_Page_Item_Bean gpibean4 = new GLN_Page_Item_Bean();
     gpibean4.setType(10);
     gpibean4.setContent("请选择支付方式:");
     gpibean4.setIs_NewLine(1);
     gpPack.list.add(gpibean4);
     if (Integer.parseInt(req.getCln_ver()) < 355) {
       GLN_Page_Item_Bean gpibean5 = new GLN_Page_Item_Bean();
       gpibean5.setType(52);
       gpibean5.setContent("支付宝充值   ");
       gpibean5.setAct_id(0);
       gpibean5.setIs_NewLine(1);
       gpPack.list.add(gpibean5);
       GLN_Page_Item_Bean gpibean6 = new GLN_Page_Item_Bean();
       gpibean6.setType(10);
       gpibean6.setContent("因支付宝安全升级，当前版本不能使用支付宝，请到官网17hf.cn下载最新安装包");
       gpibean6.setIs_NewLine(1);
       gpPack.list.add(gpibean6);
     } else if ((req.getCid() >= 100) && (req.getCid() < 1000) && (version >= 127) && (req.getCid() != 119) && (req.getCid() != 291) && (req.getCid() != 359) && (req.getCid() != 988)) {
       GLN_Page_Item_Bean gpibean7 = new GLN_Page_Item_Bean();
       gpibean7.setType(53);
       gpibean7.setContent("支付宝充值   ");
       gpibean7.setAct_id(3100);
       gpibean7.setP1(88);
       gpibean7.setP5(version);
       gpibean7.setIs_NewLine(1);
       gpPack.list.add(gpibean7);
       sendZFB_Key(req, rps, ses);
     }
     GLN_Page_Item_Bean gpibean8 = new GLN_Page_Item_Bean();
     gpibean8.setType(53);
     gpibean8.setContent("移动卡充值 ");
     gpibean8.setAct_id(3100);
     gpibean8.setP1(10);
     gpibean8.setP5(version);
     gpibean8.setIs_NewLine(1);
     gpPack.list.add(gpibean8);
     GLN_Page_Item_Bean gpibean9 = new GLN_Page_Item_Bean();
     gpibean9.setType(53);
     gpibean9.setContent("联通卡充值   ");
     gpibean9.setAct_id(3100);
     gpibean9.setP1(16);
     gpibean9.setP5(version);
     gpibean9.setIs_NewLine(1);
     gpPack.list.add(gpibean9);
     GLN_Page_Item_Bean gpibean10 = new GLN_Page_Item_Bean();
     gpibean10.setType(53);
     gpibean10.setContent("电信卡充值   ");
     gpibean10.setAct_id(3100);
     gpibean10.setP1(21);
     gpibean10.setP5(version);
     gpibean10.setIs_NewLine(1);
     gpPack.list.add(gpibean10);
     if (SanGuoUtil.isHFCid(ses.getCid())) {
       GLN_Page_Item_Bean gpibean11 = new GLN_Page_Item_Bean();
       gpibean11.setType(59);
       gpibean11.setContent("汉风游戏流量回馈");
       gpibean11.setIs_NewLine(1);
       gpibean11.setAct_id(6350);
       gpPack.list.add(gpibean11);
     }
     GLN_Page_Item_Bean gpibean12 = new GLN_Page_Item_Bean();
     gpibean12.setType(20);
     gpibean12.setContent("拥有金砖后您可以购买各种宝物,享受离恨天自动训练,挖宝等功能,使您在西游的世界中尽情驰骋.");
     gpibean12.setIs_NewLine(1);
     gpPack.list.add(gpibean12);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_dPay_sel_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try {
       int i = ses.getCid();
     } catch (Exception e) {
       e.printStackTrace();
     }
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     new GLN_Page_Item_Bean();
     int card_type = req.getP1();
     int phone_type = req.getP2();
     int p5 = req.getP5();
     gpPack.setPage_id(3100);
     gpPack.setPage_type(1);
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     if (card_type == 70)
       gpPack.setRtn_act_id(0);
     else if ((SanGuoUtil.getAppname() == null) || (!SanGuoUtil.getAppname().equals("HYTC")))
       gpPack.setRtn_act_id(3001);
     else {
       gpPack.setRtn_act_id(1198);
     }
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请选择面值:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     if ((card_type == 10) || (card_type == 16) || (card_type == 21)) {
       int gold_cunt = MTK_Logic.getCard_info(card_type, 10000)[0];
       GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
       gpibean2.setType(53);
       gpibean2.setContent(new StringBuilder().append("100元卡得").append(gold_cunt).append("金砖").toString());
       gpibean2.setAct_id(3102);
       gpibean2.setP2(100);
       gpibean2.setP1(card_type);
       gpibean2.setIs_NewLine(1);
       gpPack.list.add(gpibean2);
       int gold_cunt2 = MTK_Logic.getCard_info(card_type, 5000)[0];
       GLN_Page_Item_Bean gpibean3 = new GLN_Page_Item_Bean();
       gpibean3.setType(53);
       gpibean3.setContent(new StringBuilder().append("50元卡得").append(gold_cunt2).append("金砖  ").toString());
       gpibean3.setAct_id(3102);
       gpibean3.setP2(50);
       gpibean3.setP1(card_type);
       gpibean3.setIs_NewLine(1);
       gpPack.list.add(gpibean3);
       if (card_type == 16) {
         int gold_cunt3 = MTK_Logic.getCard_info(card_type, 3000)[0];
         GLN_Page_Item_Bean gpibean4 = new GLN_Page_Item_Bean();
         gpibean4.setType(53);
         gpibean4.setContent(new StringBuilder().append("30元卡得").append(gold_cunt3).append("金砖  ").toString());
         gpibean4.setAct_id(3102);
         gpibean4.setP2(30);
         gpibean4.setP1(card_type);
         gpibean4.setIs_NewLine(1);
         gpPack.list.add(gpibean4);
         int gold_cunt4 = MTK_Logic.getCard_info(card_type, 2000)[0];
         GLN_Page_Item_Bean gpibean5 = new GLN_Page_Item_Bean();
         gpibean5.setType(53);
         gpibean5.setContent(new StringBuilder().append("20元卡得").append(gold_cunt4).append("金砖  ").toString());
         gpibean5.setAct_id(3102);
         gpibean5.setP2(20);
         gpibean5.setP1(card_type);
         gpibean5.setIs_NewLine(1);
         gpPack.list.add(gpibean5);
       }
       if (card_type == 10) {
         int gold_cunt5 = MTK_Logic.getCard_info(card_type, 2000)[0];
         GLN_Page_Item_Bean gpibean6 = new GLN_Page_Item_Bean();
         gpibean6.setType(53);
         gpibean6.setContent(new StringBuilder().append("20元卡得").append(gold_cunt5).append("金砖  ").toString());
         gpibean6.setAct_id(3102);
         gpibean6.setP2(20);
         gpibean6.setP1(card_type);
         gpibean6.setIs_NewLine(1);
         gpPack.list.add(gpibean6);
         int gold_cunt6 = MTK_Logic.getCard_info(card_type, 1000)[0];
         GLN_Page_Item_Bean gpibean7 = new GLN_Page_Item_Bean();
         gpibean7.setType(53);
         gpibean7.setContent(new StringBuilder().append("10元卡得").append(gold_cunt6).append("金砖  ").toString());
         gpibean7.setAct_id(3102);
         gpibean7.setP2(10);
         gpibean7.setP1(card_type);
         gpibean7.setIs_NewLine(1);
         gpPack.list.add(gpibean7);
       }
     } else if (card_type == 88) {
       GLN_Page_Item_Bean gpibean8 = new GLN_Page_Item_Bean();
       gpibean8.setType(53);
       gpibean8.setContent("10元兑换1000金砖");
       gpibean8.setAct_id(3006);
       gpibean8.setIs_NewLine(1);
       gpibean8.setP1(1000);
       gpibean8.setP2(10);
       gpibean8.setP3(88);
       gpPack.list.add(gpibean8);
       GLN_Page_Item_Bean gpibean9 = new GLN_Page_Item_Bean();
       gpibean9.setType(53);
       gpibean9.setContent("20元兑换2000金砖");
       gpibean9.setAct_id(3006);
       gpibean9.setIs_NewLine(1);
       gpibean9.setP1(2000);
       gpibean9.setP2(20);
       gpibean9.setP3(88);
       gpPack.list.add(gpibean9);
       GLN_Page_Item_Bean gpibean10 = new GLN_Page_Item_Bean();
       gpibean10.setType(53);
       gpibean10.setContent("50元兑换5000金砖");
       gpibean10.setAct_id(3006);
       gpibean10.setIs_NewLine(1);
       gpibean10.setP1(5000);
       gpibean10.setP2(50);
       gpibean10.setP3(88);
       gpPack.list.add(gpibean10);
       GLN_Page_Item_Bean gpibean11 = new GLN_Page_Item_Bean();
       gpibean11.setType(53);
       gpibean11.setContent("100元兑换10000金砖");
       gpibean11.setAct_id(3006);
       gpibean11.setIs_NewLine(1);
       gpibean11.setP1(10000);
       gpibean11.setP2(100);
       gpibean11.setP3(88);
       gpPack.list.add(gpibean11);
       GLN_Page_Item_Bean gpibean12 = new GLN_Page_Item_Bean();
       gpibean12.setType(53);
       gpibean12.setContent("500元兑换50000金砖");
       gpibean12.setAct_id(3006);
       gpibean12.setIs_NewLine(1);
       gpibean12.setP1(50000);
       gpibean12.setP2(500);
       gpibean12.setP3(88);
       gpPack.list.add(gpibean12);
     } else if (card_type == 77) {
       GLN_Page_Item_Bean gpibean13 = new GLN_Page_Item_Bean();
       gpibean13.setType(53);
       gpibean13.setContent("10元兑换1000金砖");
       gpibean13.setAct_id(3006);
       gpibean13.setIs_NewLine(1);
       gpibean13.setP1(1000);
       gpibean13.setP2(10);
       gpibean13.setP3(88);
       gpPack.list.add(gpibean13);
       GLN_Page_Item_Bean gpibean14 = new GLN_Page_Item_Bean();
       gpibean14.setType(53);
       gpibean14.setContent("20元兑换2000金砖");
       gpibean14.setAct_id(3006);
       gpibean14.setIs_NewLine(1);
       gpibean14.setP1(2000);
       gpibean14.setP2(20);
       gpibean14.setP3(77);
       gpPack.list.add(gpibean14);
       GLN_Page_Item_Bean gpibean15 = new GLN_Page_Item_Bean();
       gpibean15.setType(53);
       gpibean15.setContent("50元兑换5000金砖");
       gpibean15.setAct_id(3006);
       gpibean15.setIs_NewLine(1);
       gpibean15.setP1(5000);
       gpibean15.setP2(50);
       gpibean15.setP3(77);
       gpPack.list.add(gpibean15);
       GLN_Page_Item_Bean gpibean16 = new GLN_Page_Item_Bean();
       gpibean16.setType(53);
       gpibean16.setContent("100元兑换10000金砖");
       gpibean16.setAct_id(3006);
       gpibean16.setIs_NewLine(1);
       gpibean16.setP1(10000);
       gpibean16.setP2(100);
       gpibean16.setP3(77);
       gpPack.list.add(gpibean16);
       GLN_Page_Item_Bean gpibean17 = new GLN_Page_Item_Bean();
       gpibean17.setType(53);
       gpibean17.setContent("500元兑换50000金砖");
       gpibean17.setAct_id(3006);
       gpibean17.setIs_NewLine(1);
       gpibean17.setP1(50000);
       gpibean17.setP2(500);
       gpibean17.setP3(77);
       gpPack.list.add(gpibean17);
     } else if (card_type == 70) {
       gpPack.setRtn_act_id(0);
       GLN_Page_Item_Bean gpibean18 = new GLN_Page_Item_Bean();
       gpibean18.setType(12);
       gpibean18.setContent("小游戏暂不支持苹果充值");
       gpibean18.setIs_NewLine(1);
       gpPack.list.add(gpibean18);
       if (phone_type == 0) {
         GLN_Page_Item_Bean gpibean19 = new GLN_Page_Item_Bean();
         gpibean19.setType(53);
         gpibean19.setContent("1元兑换100金砖");
         gpibean19.setAct_id(3006);
         gpibean19.setIs_NewLine(1);
         gpibean19.setP1(100);
         gpibean19.setP2(1);
         gpibean19.setP3(70);
         gpPack.list.add(gpibean19);
         GLN_Page_Item_Bean gpibean20 = new GLN_Page_Item_Bean();
         gpibean20.setType(53);
         gpibean20.setContent("8元兑换800金砖");
         gpibean20.setAct_id(3006);
         gpibean20.setIs_NewLine(1);
         gpibean20.setP1(800);
         gpibean20.setP2(1);
         gpibean20.setP3(70);
         gpPack.list.add(gpibean20);
         GLN_Page_Item_Bean gpibean21 = new GLN_Page_Item_Bean();
         gpibean21.setType(53);
         gpibean21.setContent("25元兑换2500金砖");
         gpibean21.setAct_id(3006);
         gpibean21.setIs_NewLine(1);
         gpibean21.setP1(2500);
         gpibean21.setP2(1);
         gpibean21.setP3(70);
         gpPack.list.add(gpibean21);
         GLN_Page_Item_Bean gpibean22 = new GLN_Page_Item_Bean();
         gpibean22.setType(53);
         gpibean22.setContent("50元兑换5000金砖");
         gpibean22.setAct_id(3006);
         gpibean22.setIs_NewLine(1);
         gpibean22.setP1(5000);
         gpibean22.setP2(1);
         gpibean22.setP3(70);
         gpPack.list.add(gpibean22);
         GLN_Page_Item_Bean gpibean23 = new GLN_Page_Item_Bean();
         gpibean23.setType(53);
         gpibean23.setContent("98元兑换9800金砖");
         gpibean23.setAct_id(3006);
         gpibean23.setIs_NewLine(1);
         gpibean23.setP1(9800);
         gpibean23.setP2(1);
         gpibean23.setP3(70);
         gpPack.list.add(gpibean23);
         GLN_Page_Item_Bean gpibean24 = new GLN_Page_Item_Bean();
         gpibean24.setType(53);
         gpibean24.setContent("198元兑换19800金砖");
         gpibean24.setAct_id(3006);
         gpibean24.setIs_NewLine(1);
         gpibean24.setP1(19800);
         gpibean24.setP2(1);
         gpibean24.setP3(70);
         gpPack.list.add(gpibean24);
       }
     }
     GLN_Page_Item_Bean gpibean25 = new GLN_Page_Item_Bean();
     gpibean25.setType(99);
     gpibean25.setContent("");
     gpibean25.setIs_NewLine(1);
     gpPack.list.add(gpibean25);
     if ((card_type == 10) || (card_type == 16) || (card_type == 21) || (card_type == 1) || (card_type == 5) || (card_type == 13)) {
       GLN_Page_Item_Bean gpibean26 = new GLN_Page_Item_Bean();
       gpibean26.setType(12);
       gpibean26.setContent(new StringBuilder().append("温馨提示：请选择与您充值卡实际面额相符的选项进行充值。如果选择错误将会造成支付失败，且该充值卡作废。\n\r例如：您的充值卡面额为50元，请选择“50元卡得").append(MTK_Logic.getCard_info(card_type, 5000)[0]).append("金砖”这一选项进行充值。").toString());
       gpibean26.setIs_NewLine(1);
       gpPack.list.add(gpibean26);
       GLN_Page_Item_Bean gpibean27 = new GLN_Page_Item_Bean();
       gpibean27.setType(10);
       gpibean27.setContent(" ");
       gpibean27.setIs_NewLine(1);
       gpPack.list.add(gpibean27);
     }
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_HYTC_CID_dPay_input_Card_id(SanguoRequest req, SanguoResponse rps, Session ses) {
     int usercid = 0;
     try {
       usercid = ses.getCid();
     } catch (Exception e) {
       e.printStackTrace();
     }
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     new GLN_Page_Item_Bean();
     int count = req.getP2();
     int card_type = req.getP1();
     gpPack.setPage_id(3102);
     gpPack.setPage_type(1);
     if (usercid == 605) {
       if (card_type == 10) {
         if (SanGuoUtil.has_pay_szf)
           gpPack.setTitle("移动卡充值");
         else
           gpPack.setTitle("神州行卡充值");
       }
       else if (card_type == 16)
         gpPack.setTitle("联通卡充值");
       else if (card_type == 21) {
         gpPack.setTitle("电信卡充值");
       }
     }
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1198);
     gpPack.setRtn_p1(card_type);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (card_type != 10) {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(12);
       gpibean.setContent(new StringBuilder().append("卡面值：").append(count).append("元").toString());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     gpibean2.setType(10);
     gpibean2.setContent("请输入卡序号:");
     gpibean2.setIs_NewLine(1);
     gpPack.list.add(gpibean2);
     GLN_Page_Item_Bean gpibean3 = new GLN_Page_Item_Bean();
     if (card_type == 11)
       gpibean3.setType(30);
     else {
       gpibean3.setType(35);
     }
     gpibean3.setContent("");
     gpibean3.setP1(21);
     gpibean3.setIs_NewLine(1);
     gpPack.list.add(gpibean3);
     GLN_Page_Item_Bean gpibean4 = new GLN_Page_Item_Bean();
     gpibean4.setType(10);
     gpibean4.setContent("请输入卡密码:");
     gpibean4.setIs_NewLine(1);
     gpPack.list.add(gpibean4);
     GLN_Page_Item_Bean gpibean5 = new GLN_Page_Item_Bean();
     gpibean5.setType(35);
     gpibean5.setContent("");
     gpibean5.setP1(21);
     gpibean5.setIs_NewLine(1);
     gpPack.list.add(gpibean5);
     GLN_Page_Item_Bean gpibean6 = new GLN_Page_Item_Bean();
     gpibean6.setType(53);
     gpibean6.setContent(" 确定 ");
     gpibean6.setAct_id(661);
     gpibean6.setP1(card_type);
     gpibean6.setP2(count);
     gpibean6.setIs_NewLine(1);
     gpPack.list.add(gpibean6);
     GLN_Page_Item_Bean gpibean7 = new GLN_Page_Item_Bean();
     gpibean7.setType(10);
     gpibean7.setContent(" ");
     gpibean7.setIs_NewLine(1);
     gpPack.list.add(gpibean7);
     GLN_Page_Item_Bean gpibean8 = new GLN_Page_Item_Bean();
     gpibean8.setType(99);
     gpibean8.setContent("");
     gpibean8.setIs_NewLine(1);
     gpPack.list.add(gpibean8);
     if ((card_type == 10) || (card_type == 16) || (card_type == 21)) {
       GLN_Page_Item_Bean gpibean9 = new GLN_Page_Item_Bean();
       gpibean9.setType(12);
       gpibean9.setContent("温馨提示：请正确输入卡号和密码，如果错误将无法正常充值金砖。");
       gpibean9.setIs_NewLine(1);
       gpPack.list.add(gpibean9);
       GLN_Page_Item_Bean gpibean10 = new GLN_Page_Item_Bean();
       gpibean10.setType(15);
       gpibean10.setContent("注：当前金砖充值比例为1:100，例如 10元可充1000金砖。");
       gpibean10.setIs_NewLine(1);
       gpPack.list.add(gpibean10);
     }
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int pay_page_1002(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     new GLN_Page_Item_Bean();
     gpPack.setPage_id(3090);
     gpPack.setPage_type(1);
     gpPack.setTitle("购买金砖");
     gpPack.setPage_style(3);
     gpPack.setImgId(0);
     if (SanGuoUtil.CLN_CARD_PAY)
       gpPack.setRtn_act_id(1198);
     else {
       gpPack.setRtn_act_id(0);
     }
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     int k_count = ChannelPassport.getKB1002(req, ses);
     int g_count = TempLogic.getUserGold(ses.getRoleid());
     String now_k2 = new StringBuilder().append(String.valueOf(k_count)).append("酷币").toString();
     String now_k;
	if (k_count >= 100) {
       now_k = new StringBuilder().append(String.valueOf(now_k2.substring(0, now_k2.length() - 4))).append(".").append(now_k2.substring(now_k2.length() - 4)).toString();
     }
     else
     {
       
       if (k_count >= 10) {
         now_k = new StringBuilder().append("0.").append(now_k2).toString();
       }
       else
       {
        
         if (k_count > 0)
           now_k = new StringBuilder().append("0.0").append(now_k2).toString();
         else
           now_k = "0酷币"; 
       }
     }
     String now_g = new StringBuilder().append(String.valueOf(g_count)).append("金砖").toString();
     if (k_count < 0) {
       now_k = "您现在拥有0酷币";
       RequestProcess.sendMsgBox(rps, "平台繁忙,酷币查询失败,请尝试其他充值方式.");
     }
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您现在拥有:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     gpibean2.setType(10);
     gpibean2.setContent(now_k);
     gpibean2.setIs_NewLine(1);
     gpPack.list.add(gpibean2);
     GLN_Page_Item_Bean gpibean3 = new GLN_Page_Item_Bean();
     gpibean3.setType(15);
     gpibean3.setContent(now_g);
     gpibean3.setIs_NewLine(2);
     gpPack.list.add(gpibean3);
     GLN_Page_Item_Bean gpibean4 = new GLN_Page_Item_Bean();
     gpibean4.setType(10);
     gpibean4.setContent("兑换说明:");
     gpibean4.setIs_NewLine(1);
     gpPack.list.add(gpibean4);
     GLN_Page_Item_Bean gpibean5 = new GLN_Page_Item_Bean();
     gpibean5.setType(20);
     gpibean5.setContent("1酷币可兑换100金砖");
     gpibean5.setIs_NewLine(1);
     gpPack.list.add(gpibean5);
     GLN_Page_Item_Bean gpibean6 = new GLN_Page_Item_Bean();
     gpibean6.setType(10);
     gpibean6.setContent("输入兑换数量:");
     gpibean6.setIs_NewLine(1);
     gpPack.list.add(gpibean6);
     GLN_Page_Item_Bean gpibean7 = new GLN_Page_Item_Bean();
     gpibean7.setType(35);
     gpibean7.setContent("10");
     gpibean7.setP1(5);
     gpibean7.setIs_NewLine(0);
     gpPack.list.add(gpibean7);
     GLN_Page_Item_Bean gpibean8 = new GLN_Page_Item_Bean();
     gpibean8.setType(10);
     gpibean8.setContent("酷币");
     gpibean8.setIs_NewLine(0);
     gpPack.list.add(gpibean8);
     GLN_Page_Item_Bean gpibean9 = new GLN_Page_Item_Bean();
     gpibean9.setType(53);
     gpibean9.setContent("兑换金砖");
     gpibean9.setIs_NewLine(1);
     gpibean9.setAct_id(3091);
     gpibean9.setP1(k_count);
     gpPack.list.add(gpibean9);
     GLN_Page_Item_Bean gpibean10 = new GLN_Page_Item_Bean();
     gpibean10.setType(99);
     gpibean10.setContent("");
     gpibean10.setIs_NewLine(1);
     gpPack.list.add(gpibean10);
     GLN_Page_Item_Bean gpibean11 = new GLN_Page_Item_Bean();
     gpibean11.setType(20);
     gpibean11.setContent("拥有金砖后您可以购买各种宝物,享受教军场自动训练,挖宝等功能,使您在西游的世界中尽情驰骋");
     gpibean11.setIs_NewLine(1);
     gpPack.list.add(gpibean11);
     GLN_Page_Item_Bean gpibean12 = new GLN_Page_Item_Bean();
     gpibean12.setType(99);
     gpibean12.setContent("");
     gpibean12.setIs_NewLine(1);
     gpPack.list.add(gpibean12);
     GLN_Page_Item_Bean gpibean13 = new GLN_Page_Item_Bean();
     gpibean13.setType(12);
     gpibean13.setContent("如果无法充值,请尝试其他充值方式.");
     gpibean13.setIs_NewLine(1);
     gpPack.list.add(gpibean13);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int pay_do_1002(SanguoRequest req, SanguoResponse rps, Session ses) {
     int amount = 0;
     int k_count = ChannelPassport.getKB1002(req, ses);
     if (req.getP_str1() != null) {
       try {
         amount = Integer.parseInt(req.getP_str1().trim()) * 100;
       } catch (Exception e) {
         e.printStackTrace();
       }
     }
     int max = 20000;
     if (User.getLvl(ses.getRoleid()) < 30) {
       max = 5000;
     }
     if ((amount <= 0) || (amount > k_count)) {
       if (amount > k_count) {
         RequestProcess.sendMsgBox(rps, "您没有足够的酷币可以兑换,请访问duoku.baidu.com/game进行酷币充值或尝试其他充值方式");
         return 1;
       }
       RequestProcess.sendMsgBox(rps, "您输入的酷币数量错误,请重新输入");
       return 1;
     }if (PayDAO.getGoldCountDay(ses.getRoleid()) + amount < max) {
       long billid = PayDAO.insertPay(ses.getRoleid(), amount / 100, 1, "", "");
       if (billid > 0L) {
         int r = ChannelPassport.do_pay_KB1002(req, ses, amount);
         if (r > 0) {
           int gold = r;
           TempLogic.userAddGold(ses.getRoleid(), gold, 2, 0, 0);
           PayDAO.updateOrder(billid, 1, "", gold, 0, 1009, "", gold / 100);
           PayDAO.updatTxid(billid, new StringBuilder().append(String.valueOf(SanGuoUtil.SUBAREA_ID)).append("A").append(billid).toString());
           send_CID_charging_mode(req, rps, ses);
           RequestProcess.sendMsgBox(rps, new StringBuilder().append("恭喜您成功兑换").append(gold).append("金砖!").toString());
           MTK_Logic.clearDayPayCountBuf(ses.getRoleid());
           return 1;
         }if (r == -2) {
           send_dPay_sel_page(req, rps, ses);
           RequestProcess.sendMsgBox(rps, "兑换失败,单次兑换数量过大.");
           return 1;
         }
         send_dPay_sel_page(req, rps, ses);
         RequestProcess.sendMsgBox(rps, "兑换失败,请您稍后再试");
         return 1;
       }
 
       send_dPay_sel_page(req, rps, ses);
       RequestProcess.sendMsgBox(rps, "兑换失败,请您稍后再试");
       return 1;
     }
 
     send_dPay_sel_page(req, rps, ses);
     RequestProcess.sendMsgBox(rps, "输入数量超出今日酷币兑换限额,您可以尝试其他兑换方式或明天继续兑换.");
     return 1;
   }
 
   public static int send_egame_pay_choose_pay_money(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int usercid = 0;
     try {
       usercid = ses.getCid();
     } catch (Exception e) {
       e.printStackTrace();
     }
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     new GLN_Page_Item_Bean();
     int card_type = req.getP1();
     gpPack.setPage_id(74);
     gpPack.setPage_type(1);
     gpPack.setTitle("选择预充值金额");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(0);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("电信爱游戏的玩家请注意,短信和话费充值已关闭,请勿选择.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     gpibean2.setType(10);
     gpibean2.setContent("请选择面值:");
     gpibean2.setIs_NewLine(1);
     gpPack.list.add(gpibean2);
     int gold_cunt = MTK_Logic.getCard_info(card_type, 10000)[0];
     GLN_Page_Item_Bean gpibean3 = new GLN_Page_Item_Bean();
     gpibean3.setType(53);
     gpibean3.setContent(new StringBuilder().append("100元卡得").append(gold_cunt).append("金砖").toString());
     gpibean3.setAct_id(73);
     gpibean3.setP2(100);
     gpibean3.setIs_NewLine(1);
     gpPack.list.add(gpibean3);
     int gold_cunt2 = MTK_Logic.getCard_info(card_type, 5000)[0];
     GLN_Page_Item_Bean gpibean4 = new GLN_Page_Item_Bean();
     gpibean4.setType(53);
     gpibean4.setContent(new StringBuilder().append("50元卡得").append(gold_cunt2).append("金砖  ").toString());
     gpibean4.setAct_id(73);
     gpibean4.setP2(50);
     gpibean4.setIs_NewLine(1);
     gpPack.list.add(gpibean4);
     int gold_cunt3 = MTK_Logic.getCard_info(card_type, 3000)[0];
     GLN_Page_Item_Bean gpibean5 = new GLN_Page_Item_Bean();
     gpibean5.setType(53);
     gpibean5.setContent(new StringBuilder().append("30元卡得").append(gold_cunt3).append("金砖  ").toString());
     gpibean5.setAct_id(73);
     gpibean5.setP2(30);
     gpibean5.setIs_NewLine(1);
     gpPack.list.add(gpibean5);
     int gold_cunt4 = MTK_Logic.getCard_info(card_type, 2000)[0];
     GLN_Page_Item_Bean gpibean6 = new GLN_Page_Item_Bean();
     gpibean6.setType(53);
     gpibean6.setContent(new StringBuilder().append("20元卡得").append(gold_cunt4).append("金砖  ").toString());
     gpibean6.setAct_id(73);
     gpibean6.setP2(20);
     gpibean6.setIs_NewLine(1);
     gpPack.list.add(gpibean6);
     int gold_cunt5 = MTK_Logic.getCard_info(card_type, 1000)[0];
     GLN_Page_Item_Bean gpibean7 = new GLN_Page_Item_Bean();
     gpibean7.setType(53);
     gpibean7.setContent(new StringBuilder().append("10元卡得").append(gold_cunt5).append("金砖  ").toString());
     gpibean7.setAct_id(73);
     gpibean7.setP2(10);
     gpibean7.setIs_NewLine(1);
     gpPack.list.add(gpibean7);
     if (usercid == 119) {
       GLN_Page_Item_Bean gpibean8 = new GLN_Page_Item_Bean();
       gpibean8.setType(12);
       gpibean8.setContent("敬告：即日起本版本暂停短代(话费)支付兑换金砖，请玩家在支付方式中勿选择短代(话费)，否则将无法成功兑换金砖. ");
       gpibean8.setIs_NewLine(1);
       gpPack.list.add(gpibean8);
     }
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_yd_pay_mode(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     new GLN_Page_Item_Bean();
     gpPack.setPage_id(3001);
     gpPack.setPage_type(1);
     gpPack.setTitle("购买道具");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(0);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     String str = new StringBuilder().append("\t").append(TempLogic.getUserGold(ses.getRoleid())).append("金砖").toString();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("1元=100金砖");
     gpibean.setAct_id(15003);
     gpibean.setP1(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     gpibean2.setType(53);
     gpibean2.setContent("2元=200金砖");
     gpibean2.setAct_id(15003);
     gpibean2.setP1(2);
     gpibean2.setIs_NewLine(1);
     gpPack.list.add(gpibean2);
     GLN_Page_Item_Bean gpibean3 = new GLN_Page_Item_Bean();
     gpibean3.setType(53);
     gpibean3.setContent("3元=300金砖");
     gpibean3.setAct_id(15003);
     gpibean3.setP1(3);
     gpibean3.setIs_NewLine(1);
     gpPack.list.add(gpibean3);
     GLN_Page_Item_Bean gpibean4 = new GLN_Page_Item_Bean();
     gpibean4.setType(53);
     gpibean4.setContent("4元=400金砖");
     gpibean4.setAct_id(15003);
     gpibean4.setP1(4);
     gpibean4.setIs_NewLine(1);
     gpPack.list.add(gpibean4);
     GLN_Page_Item_Bean gpibean5 = new GLN_Page_Item_Bean();
     gpibean5.setType(53);
     gpibean5.setContent("5元=500金砖");
     gpibean5.setAct_id(15003);
     gpibean5.setP1(5);
     gpibean5.setIs_NewLine(1);
     gpPack.list.add(gpibean5);
     GLN_Page_Item_Bean gpibean6 = new GLN_Page_Item_Bean();
     gpibean6.setType(53);
     gpibean6.setContent("6元=600金砖");
     gpibean6.setAct_id(15003);
     gpibean6.setP1(6);
     gpibean6.setIs_NewLine(1);
     gpPack.list.add(gpibean6);
     GLN_Page_Item_Bean gpibean7 = new GLN_Page_Item_Bean();
     gpibean7.setType(53);
     gpibean7.setContent("8元=800金砖");
     gpibean7.setAct_id(15003);
     gpibean7.setP1(8);
     gpibean7.setIs_NewLine(1);
     gpPack.list.add(gpibean7);
     GLN_Page_Item_Bean gpibean8 = new GLN_Page_Item_Bean();
     gpibean8.setType(53);
     gpibean8.setContent("10元=1000金砖");
     gpibean8.setAct_id(15003);
     gpibean8.setP1(10);
     gpibean8.setIs_NewLine(1);
     gpPack.list.add(gpibean8);
     GLN_Page_Item_Bean gpibean9 = new GLN_Page_Item_Bean();
     gpibean9.setType(53);
     gpibean9.setContent("12元=1200金砖");
     gpibean9.setAct_id(15003);
     gpibean9.setP1(12);
     gpibean9.setIs_NewLine(1);
     gpPack.list.add(gpibean9);
     GLN_Page_Item_Bean gpibean10 = new GLN_Page_Item_Bean();
     gpibean10.setType(53);
     gpibean10.setContent("15元=1500金砖");
     gpibean10.setAct_id(15003);
     gpibean10.setP1(15);
     gpibean10.setIs_NewLine(1);
     gpPack.list.add(gpibean10);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_bddk_pay_choose_pay_money(SanguoRequest req, SanguoResponse rps, Session ses) {
     try {
       int i = ses.getCid();
     } catch (Exception e) {
       e.printStackTrace();
     }
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     new GLN_Page_Item_Bean();
     int card_type = req.getP1();
     gpPack.setPage_id(74);
     gpPack.setPage_type(1);
     gpPack.setTitle("选择预充值金额");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(0);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (User.getLvl(ses.getRoleid()) >= 50) {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请选择金额:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       int gold_cunt = MTK_Logic.getCard_info(card_type, 10000)[0];
       GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
       gpibean2.setType(53);
       gpibean2.setContent(new StringBuilder().append("100元卡得").append(gold_cunt).append("金砖").toString());
       gpibean2.setAct_id(73);
       gpibean2.setP2(100);
       gpibean2.setIs_NewLine(1);
       gpPack.list.add(gpibean2);
       int gold_cunt2 = MTK_Logic.getCard_info(card_type, 5000)[0];
       GLN_Page_Item_Bean gpibean3 = new GLN_Page_Item_Bean();
       gpibean3.setType(53);
       gpibean3.setContent(new StringBuilder().append("50元卡得").append(gold_cunt2).append("金砖  ").toString());
       gpibean3.setAct_id(73);
       gpibean3.setP2(50);
       gpibean3.setIs_NewLine(1);
       gpPack.list.add(gpibean3);
       int gold_cunt3 = MTK_Logic.getCard_info(card_type, 3000)[0];
       GLN_Page_Item_Bean gpibean4 = new GLN_Page_Item_Bean();
       gpibean4.setType(53);
       gpibean4.setContent(new StringBuilder().append("30元卡得").append(gold_cunt3).append("金砖  ").toString());
       gpibean4.setAct_id(73);
       gpibean4.setP2(30);
       gpibean4.setIs_NewLine(1);
       gpPack.list.add(gpibean4);
       int gold_cunt4 = MTK_Logic.getCard_info(card_type, 2000)[0];
       GLN_Page_Item_Bean gpibean5 = new GLN_Page_Item_Bean();
       gpibean5.setType(53);
       gpibean5.setContent(new StringBuilder().append("20元卡得").append(gold_cunt4).append("金砖  ").toString());
       gpibean5.setAct_id(73);
       gpibean5.setP2(20);
       gpibean5.setIs_NewLine(1);
       gpPack.list.add(gpibean5);
       int gold_cunt5 = MTK_Logic.getCard_info(card_type, 1000)[0];
       GLN_Page_Item_Bean gpibean6 = new GLN_Page_Item_Bean();
       gpibean6.setType(53);
       gpibean6.setContent(new StringBuilder().append("10元卡得").append(gold_cunt5).append("金砖  ").toString());
       gpibean6.setAct_id(73);
       gpibean6.setP2(10);
       gpibean6.setIs_NewLine(1);
       gpPack.list.add(gpibean6);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     } else {
       RequestProcess.sendMsgBox(rps, "您还未达到50级,无法充值.请努力升级吧^-^");
     }
     return 1;
   }
 
   public static int send_HYTC_CID_dPay_input_bank_info(SanguoRequest req, SanguoResponse rps, Session ses) {
     try {
       int i = ses.getCid();
     } catch (Exception e) {
       e.printStackTrace();
     }
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     new GLN_Page_Item_Bean();
     int p2 = req.getP2();
     gpPack.setPage_id(3102);
     gpPack.setPage_type(1);
     gpPack.setTitle("银联卡");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1198);
     gpPack.setRtn_p1(30);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("银行卡卡号:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     gpibean2.setType(35);
     gpibean2.setContent("");
     gpibean2.setP1(25);
     gpibean2.setIs_NewLine(1);
     gpPack.list.add(gpibean2);
     GLN_Page_Item_Bean gpibean3 = new GLN_Page_Item_Bean();
     gpibean3.setType(10);
     gpibean3.setContent("开户姓名:");
     gpibean3.setIs_NewLine(1);
     gpPack.list.add(gpibean3);
     GLN_Page_Item_Bean gpibean4 = new GLN_Page_Item_Bean();
     gpibean4.setType(30);
     gpibean4.setContent("");
     gpibean4.setP1(20);
     gpibean4.setIs_NewLine(1);
     gpPack.list.add(gpibean4);
     GLN_Page_Item_Bean gpibean5 = new GLN_Page_Item_Bean();
     gpibean5.setType(10);
     gpibean5.setContent("身份证号:");
     gpibean5.setIs_NewLine(1);
     gpPack.list.add(gpibean5);
     GLN_Page_Item_Bean gpibean6 = new GLN_Page_Item_Bean();
     gpibean6.setType(30);
     gpibean6.setContent("");
     gpibean6.setP1(20);
     gpibean6.setIs_NewLine(1);
     gpPack.list.add(gpibean6);
     GLN_Page_Item_Bean gpibean7 = new GLN_Page_Item_Bean();
     gpibean7.setType(10);
     gpibean7.setContent("开户银行所在地:");
     gpibean7.setIs_NewLine(1);
     gpPack.list.add(gpibean7);
     GLN_Page_Item_Bean gpibean8 = new GLN_Page_Item_Bean();
     gpibean8.setType(30);
     gpibean8.setContent("");
     gpibean8.setP1(100);
     gpibean8.setIs_NewLine(1);
     gpPack.list.add(gpibean8);
     GLN_Page_Item_Bean gpibean9 = new GLN_Page_Item_Bean();
     gpibean9.setType(10);
     gpibean9.setContent("手机号码:");
     gpibean9.setIs_NewLine(1);
     gpPack.list.add(gpibean9);
     GLN_Page_Item_Bean gpibean10 = new GLN_Page_Item_Bean();
     gpibean10.setType(35);
     gpibean10.setContent("");
     gpibean10.setP1(20);
     gpibean10.setIs_NewLine(1);
     gpPack.list.add(gpibean10);
     GLN_Page_Item_Bean gpibean11 = new GLN_Page_Item_Bean();
     gpibean11.setType(10);
     gpibean11.setContent("面额:");
     gpibean11.setIs_NewLine(1);
     gpPack.list.add(gpibean11);
     GLN_Page_Item_Bean gpibean12 = new GLN_Page_Item_Bean();
     gpibean12.setType(35);
     gpibean12.setContent("20");
     gpibean12.setP1(30);
     gpibean12.setIs_NewLine(1);
     gpPack.list.add(gpibean12);
     GLN_Page_Item_Bean gpibean13 = new GLN_Page_Item_Bean();
     gpibean13.setType(10);
     gpibean13.setContent("支持30/50/100/200元。");
     gpibean13.setIs_NewLine(1);
     gpPack.list.add(gpibean13);
     GLN_Page_Item_Bean gpibean14 = new GLN_Page_Item_Bean();
     gpibean14.setType(53);
     gpibean14.setContent(" 确定 ");
     gpibean14.setAct_id(665);
     gpibean14.setP1(30);
     gpibean14.setIs_NewLine(1);
     gpPack.list.add(gpibean14);
     GLN_Page_Item_Bean gpibean15 = new GLN_Page_Item_Bean();
     gpibean15.setType(10);
     gpibean15.setContent("请确保您的");
     gpibean15.setIs_NewLine(1);
     gpPack.list.add(gpibean15);
     GLN_Page_Item_Bean gpibean16 = new GLN_Page_Item_Bean();
     gpibean16.setType(22);
     gpibean16.setContent("手机号码与银行预留的一致");
     gpibean16.setIs_NewLine(0);
     gpPack.list.add(gpibean16);
     GLN_Page_Item_Bean gpibean17 = new GLN_Page_Item_Bean();
     gpibean17.setType(10);
     gpibean17.setContent("请确保您的");
     gpibean17.setIs_NewLine(1);
     gpPack.list.add(gpibean17);
     GLN_Page_Item_Bean gpibean18 = new GLN_Page_Item_Bean();
     gpibean18.setType(22);
     gpibean18.setContent("银行卡内有足够的金额，");
     gpibean18.setIs_NewLine(0);
     gpPack.list.add(gpibean18);
     GLN_Page_Item_Bean gpibean19 = new GLN_Page_Item_Bean();
     gpibean19.setType(10);
     gpibean19.setContent("否则将无法成功充值");
     gpibean19.setIs_NewLine(0);
     gpPack.list.add(gpibean19);
     GLN_Page_Item_Bean gpibean20 = new GLN_Page_Item_Bean();
     gpibean20.setType(10);
     gpibean20.setContent("为确保您的资金安全，银行卡");
     gpibean20.setIs_NewLine(1);
     gpPack.list.add(gpibean20);
     GLN_Page_Item_Bean gpibean21 = new GLN_Page_Item_Bean();
     gpibean21.setType(22);
     gpibean21.setContent("每日充值限额为300元，每月充值限额为2000元");
     gpibean21.setIs_NewLine(0);
     gpPack.list.add(gpibean21);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_HYTC_CID_dPay_input_bank_info_second(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     new GLN_Page_Item_Bean();
     int p2 = req.getP2();
     String info = req.getP_str1();
     System.out.println(new StringBuilder().append("info=").append(info).toString());
     gpPack.setPage_id(3102);
     gpPack.setPage_type(1);
     gpPack.setTitle("银联卡");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1198);
     gpPack.setRtn_p1(30);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (info != null) {
       String[] str = info.split("&");
       String account = str[0];
       String name = str[1];
       String cardid = str[2];
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("银行卡卡号:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
       gpibean2.setType(10);
       gpibean2.setContent(account);
       gpibean2.setIs_NewLine(1);
       gpPack.list.add(gpibean2);
       GLN_Page_Item_Bean gpibean3 = new GLN_Page_Item_Bean();
       gpibean3.setType(10);
       gpibean3.setContent("开户姓名:");
       gpibean3.setIs_NewLine(1);
       gpPack.list.add(gpibean3);
       GLN_Page_Item_Bean gpibean4 = new GLN_Page_Item_Bean();
       gpibean4.setType(10);
       gpibean4.setContent(name);
       gpibean4.setIs_NewLine(1);
       gpPack.list.add(gpibean4);
       GLN_Page_Item_Bean gpibean5 = new GLN_Page_Item_Bean();
       gpibean5.setType(10);
       gpibean5.setContent("身份证号:");
       gpibean5.setIs_NewLine(1);
       gpPack.list.add(gpibean5);
       GLN_Page_Item_Bean gpibean6 = new GLN_Page_Item_Bean();
       gpibean6.setType(10);
       gpibean6.setContent(cardid);
       gpibean6.setIs_NewLine(1);
       gpPack.list.add(gpibean6);
       GLN_Page_Item_Bean gpibean7 = new GLN_Page_Item_Bean();
       gpibean7.setType(10);
       gpibean7.setContent("手机号码:");
       gpibean7.setIs_NewLine(1);
       gpPack.list.add(gpibean7);
       GLN_Page_Item_Bean gpibean8 = new GLN_Page_Item_Bean();
       gpibean8.setType(35);
       gpibean8.setContent("");
       gpibean8.setP1(20);
       gpibean8.setIs_NewLine(1);
       gpPack.list.add(gpibean8);
       GLN_Page_Item_Bean gpibean9 = new GLN_Page_Item_Bean();
       gpibean9.setType(10);
       gpibean9.setContent("面额:");
       gpibean9.setIs_NewLine(1);
       gpPack.list.add(gpibean9);
       GLN_Page_Item_Bean gpibean10 = new GLN_Page_Item_Bean();
       gpibean10.setType(35);
       gpibean10.setContent("");
       gpibean10.setP1(20);
       gpibean10.setIs_NewLine(1);
       gpPack.list.add(gpibean10);
       GLN_Page_Item_Bean gpibean11 = new GLN_Page_Item_Bean();
       gpibean11.setType(10);
       gpibean11.setContent("支持30/50/100/200元。");
       gpibean11.setIs_NewLine(1);
       gpPack.list.add(gpibean11);
       GLN_Page_Item_Bean gpibean12 = new GLN_Page_Item_Bean();
       gpibean12.setType(53);
       gpibean12.setContent(" 确定 ");
       gpibean12.setAct_id(666);
       gpibean12.setP1(30);
       gpibean12.setIs_NewLine(1);
       gpPack.list.add(gpibean12);
       GLN_Page_Item_Bean gpibean13 = new GLN_Page_Item_Bean();
       gpibean13.setType(10);
       gpibean13.setContent("请确保您的");
       gpibean13.setIs_NewLine(1);
       gpPack.list.add(gpibean13);
       GLN_Page_Item_Bean gpibean14 = new GLN_Page_Item_Bean();
       gpibean14.setType(22);
       gpibean14.setContent("手机号码与银行预留的一致");
       gpibean14.setIs_NewLine(0);
       gpPack.list.add(gpibean14);
       GLN_Page_Item_Bean gpibean15 = new GLN_Page_Item_Bean();
       gpibean15.setType(10);
       gpibean15.setContent("请确保您的");
       gpibean15.setIs_NewLine(1);
       gpPack.list.add(gpibean15);
       GLN_Page_Item_Bean gpibean16 = new GLN_Page_Item_Bean();
       gpibean16.setType(22);
       gpibean16.setContent("银行卡内有足够的金额，");
       gpibean16.setIs_NewLine(0);
       gpPack.list.add(gpibean16);
       GLN_Page_Item_Bean gpibean17 = new GLN_Page_Item_Bean();
       gpibean17.setType(10);
       gpibean17.setContent("否则将无法成功充值");
       gpibean17.setIs_NewLine(0);
       gpPack.list.add(gpibean17);
       GLN_Page_Item_Bean gpibean18 = new GLN_Page_Item_Bean();
       gpibean18.setType(10);
       gpibean18.setContent("为确保您的资金安全，银行卡");
       gpibean18.setIs_NewLine(1);
       gpPack.list.add(gpibean18);
       GLN_Page_Item_Bean gpibean19 = new GLN_Page_Item_Bean();
       gpibean19.setType(22);
       gpibean19.setContent("每日充值限额为300元，每月充值限额为2000元");
       gpibean19.setIs_NewLine(0);
       gpPack.list.add(gpibean19);
       GLN_Page_Item_Bean gpibean20 = new GLN_Page_Item_Bean();
       gpibean20.setType(76);
       gpibean20.setContent("更换银行卡卡号");
       gpibean20.setAct_id(667);
       gpibean20.setP1(30);
       gpibean20.setIs_NewLine(1);
       gpPack.list.add(gpibean20);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return 1;
     }
     RequestProcess.sendMsgBox(rps, "系统繁忙，请稍后再试");
     return 1;
   }
 
   public static int WRLSCOIN_EXCHANGE_DO(SanguoRequest req, SanguoResponse rps, Session ses) throws IOException
   {
     String spbill_create_ip = null;
     int usercid = 0;
     try {
       usercid = ses.getCid();
     } catch (Exception e) {
       e.printStackTrace();
     }
     int card_type = 0;
     try {
       card_type = req.getP3();
     } catch (Exception e2) {
       e2.printStackTrace();
     }
     int new_cid = updateCid(usercid);
     if (new_cid != usercid) {
       usercid = new_cid;
     }
     if (card_type != 88) {
       if (card_type == 77) {
         try {
           int gold = req.getP1();
           int rmb = req.getP2();
           if ((gold < 1000) || (rmb < 10)) {
             RequestProcess.sendMsgBox(rps, "参数错误，请返回重试");
             return 1;
           }int cln_cid;
           try {
             cln_cid = req.getCid();
           }
           catch (Exception e3)
           {
             
             cln_cid = usercid;
           }
           int billid = (int)PayDAO.insertPayForYDMM(ses.getRoleid(), rmb, card_type, "", new StringBuilder(String.valueOf(usercid)).toString(), cln_cid, System.currentTimeMillis());
           if (billid > 0) {
             String randomStr = new StringBuilder().append("000000000").append(new Random().nextInt(1000000000)).toString();
             String orderid = new StringBuilder().append(String.valueOf(SanGuoUtil.SUBAREA_ID)).append("A").append(billid).append("A").append(String.valueOf(randomStr.substring(randomStr.length() - 10, randomStr.length()))).toString();
             PayDAO.updatTxid(billid, orderid);
             String notify_url = new StringBuilder().append(String.valueOf(SanGuoUtil.weixin_callback_url_zy)).append("callback_zy.jsp").toString();
             String nonce_str = new StringBuilder(String.valueOf(System.currentTimeMillis())).toString();
             String body = new StringBuilder().append("兑换").append(gold).append("金砖").toString();
             String out_trade_no = orderid;
             int total_fee = rmb * 100;
             try {
               spbill_create_ip = req.getUser_ip();
             } catch (Exception localException1) {
             }
             String sign_tmp = new StringBuilder().append("appid=").append(SanGuoUtil.wx_zy_appid).append("&body=").append(body).append("&mch_id=").append(SanGuoUtil.wx_zy_mchid).append("&nonce_str=").append(nonce_str).append("&notify_url=").append(notify_url).append("&out_trade_no=").append(out_trade_no).append("&spbill_create_ip=").append(spbill_create_ip).append("&total_fee=").append(total_fee).append("&trade_type=APP&key=").append(SanGuoUtil.wx_zy_key).toString();
             System.out.println(new StringBuilder().append("sign_tmp====").append(sign_tmp).toString());
             String sign = com.game.xiyou.MD5.MD5Encode(sign_tmp, "UTF-8").toUpperCase();
             HashMap<String, Object> hashMap = new HashMap();
             hashMap.put("appid", SanGuoUtil.wx_zy_appid);
             hashMap.put("body", body);
             hashMap.put("mch_id", SanGuoUtil.wx_zy_mchid);
             hashMap.put("nonce_str", nonce_str);
             hashMap.put("notify_url", notify_url);
             hashMap.put("out_trade_no", out_trade_no);
             hashMap.put("spbill_create_ip", spbill_create_ip);
             hashMap.put("total_fee", new StringBuilder(String.valueOf(total_fee)).toString());
             hashMap.put("trade_type", "APP");
             hashMap.put("sign", sign);
             StringBuilder sb = new StringBuilder("<xml>");
             for (Map.Entry<String, Object> para : hashMap.entrySet()) {
               sb.append(String.format("<%s><![CDATA[%s]]></%s>", new Object[] { para.getKey(), para.getValue(), para.getKey() }));
             }
             sb.append("</xml>");
             String return_code = "";
             String result_code = "";
             String return_msg = "";
             Element rootElement = null;
             String responseStr = doPostUtf8("https://api.mch.weixin.qq.com/pay/unifiedorder", sb.toString());
             System.out.println(new StringBuilder().append("WXpay get prepayId url:https://api.mch.weixin.qq.com/pay/unifiedorder   para=").append(sb.toString()).toString());
             System.out.println(new StringBuilder().append("WXpay get prepayId result:").append(responseStr).toString());
             try {
               rootElement = DocumentHelper.parseText(responseStr).getRootElement();
               return_code = rootElement.elementText("return_code");
               return_msg = rootElement.elementText("return_msg");
               System.out.println(new StringBuilder().append(String.valueOf(return_code)).append("/").append(return_msg).toString());
               if (return_code.equals("SUCCESS"))
                 result_code = rootElement.elementText("result_code");
             }
             catch (Exception e5) {
               System.out.println(new StringBuilder().append("Error YDMM WXpay get prepayId。  responseStr=").append(responseStr).toString());
               e5.printStackTrace();
             }
             if ((!return_code.equals("SUCCESS")) || (!result_code.equals("SUCCESS"))) {
               RequestProcess.sendMsgBox(rps, new StringBuilder().append("兑换金砖失败！原因：").append(return_msg).toString());
               return 1;
             }
             String prepayId = rootElement.elementText("prepay_id");
             String nonce_str2 = new StringBuilder(String.valueOf(System.currentTimeMillis())).toString();
             String time_sec = new StringBuilder(String.valueOf(System.currentTimeMillis() / 1000L)).toString();
             PayDAO.updateOrder_cardnum(billid, prepayId, "");
             RequestDirectPay.send_dPay_end_page(req, rps, ses);
             AliPay_Pack pay_pack = new AliPay_Pack();
             pay_pack.setState(3);
             pay_pack.setPay_id(prepayId);
             pay_pack.setMoney(time_sec);
             pay_pack.setCardpwd(nonce_str2);
             pay_pack.setCardtype(SanGuoUtil.wx_zy_mchid);
             HashMap hashMap2 = new HashMap();
             hashMap2.put("appid", SanGuoUtil.wx_zy_appid);
             hashMap2.put("partnerid", SanGuoUtil.wx_zy_mchid);
             hashMap2.put("prepayid", prepayId);
             hashMap2.put("noncestr", nonce_str2);
             hashMap2.put("timestamp", time_sec);
             hashMap2.put("package", "Sign=WXPay");
             pay_pack.setCardno(createWeiXinAppSign(hashMap2, SanGuoUtil.wx_zy_key));
             rps.bufHT.put(Integer.valueOf(691), pay_pack);
           } else {
             RequestProcess.sendMsgBox(rps, "兑换金砖失败");
           }
         } catch (Exception e6) {
           e6.printStackTrace();
           RequestProcess.sendMsgBox(rps, "兑换金砖失败");
         }
       } else if (card_type == 70) {
         int amt = req.getP1();
         AliPay_Pack pay_pack2 = new AliPay_Pack();
         pay_pack2.setState(SanGuoUtil.wxsgame_isSandbox);
         pay_pack2.setPay_id(SanGuoUtil.wxsgame_offer_id);
         pay_pack2.setMoney(new StringBuilder(String.valueOf(amt)).toString());
         pay_pack2.setCardpwd("1");
         pay_pack2.setCardtype("1");
         pay_pack2.setCardno("1");
         rps.bufHT.put(Integer.valueOf(691), pay_pack2);
       }
       return 1;
     }if (SanGuoUtil.isSDK_channel(req.getCid())) {
       RequestProcess.sendMsgBox(rps, "当前客户端不支持使用支付宝.");
       return 1;
     }if ((usercid == 8507) || (usercid == 8508) || (usercid == 2068) || (usercid == 2098)) {
       RequestProcess.sendMsgBox(rps, "当前版本暂时不支持使用支付宝。");
       return 1;
     }
     int gold2 = req.getP1();
     int rmb2 = req.getP2();
     if ((gold2 < 1000) || (rmb2 < 10)) {
       RequestProcess.sendMsgBox(rps, "参数错误，请返回重试");
       return 1;
     }
     int billid2 = (int)PayDAO.insertPayForJava(ses.getRoleid(), rmb2, 88, "", "", usercid);
     if (billid2 > 0) {
       String randomStr2 = new StringBuilder().append("000000000").append(new Random().nextInt(1000000000)).toString();
       String orderid2 = new StringBuilder().append(String.valueOf(SanGuoUtil.SUBAREA_ID)).append("A").append(billid2).append("A").append(String.valueOf(randomStr2.substring(randomStr2.length() - 10, randomStr2.length()))).toString();
       PayDAO.updatTxid(billid2, orderid2);
       RequestDirectPay.send_dPay_end_page(req, rps, ses);
       AliPay_Pack pay_pack3 = new AliPay_Pack();
       pay_pack3.setState(2);
       pay_pack3.setPay_id(orderid2);
       pay_pack3.setMoney(new StringBuilder().append(String.valueOf(rmb2)).append(".00").toString());
       pay_pack3.setCardpwd(new StringBuilder().append("西游兑换").append(gold2).append("金砖").toString());
       if (req.getCid() == 194)
         pay_pack3.setCardno(SanGuoUtil.alipay_callback_url_YDMM);
       else if (Integer.valueOf(req.getCln_ver()).intValue() >= 211)
         pay_pack3.setCardno(SanGuoUtil.alipay_callback_url2_new);
       else {
         pay_pack3.setCardno(SanGuoUtil.alipay_callback_url2);
       }
       if (SanGuoUtil.getZFBKey() == 0)
         pay_pack3.setCardtype("2021002129677400");
       else {
         pay_pack3.setCardtype("2021002129677400");
       }
       rps.bufHT.put(Integer.valueOf(692), pay_pack3);
     } else {
       RequestProcess.sendMsgBox(rps, "兑换金砖失败");
     }
     return 1;
   }
 
   public static int WRLSCOIN_EXCHANGE_DO1(SanguoRequest req, SanguoResponse rps, Session ses)
     throws IOException
   {
     String spbill_create_ip = null;
     int usercid = 0;
     try {
       usercid = ses.getCid();
     } catch (Exception e) {
       e.printStackTrace();
     }
     int card_type = 0;
     try {
       card_type = req.getP3();
     } catch (Exception e2) {
       e2.printStackTrace();
     }
     if (card_type == 88) {
       if ((req.getCln_ver() == null ? 0 : Integer.parseInt(req.getCln_ver())) < 200) {
         RequestProcess.sendMsgBox(rps, "当前版本不持支支付宝充值,请更新您的版本");
         return 1;
       }
       int gold = req.getP1();
       int rmb = req.getP2();
       int billid = (int)PayDAO.insertPayForYDMM(ses.getRoleid(), rmb, 88, "", "", usercid, System.currentTimeMillis());
       if (billid > 0) {
         String randomStr = new StringBuilder().append("000000000").append(new Random().nextInt(1000000000)).toString();
         String orderid = new StringBuilder().append(String.valueOf(SanGuoUtil.SUBAREA_ID)).append("A").append(billid).append("A").append(String.valueOf(randomStr.substring(randomStr.length() - 10, randomStr.length()))).toString();
         PayDAO.updatTxid(billid, orderid);
         RequestDirectPay.send_dPay_end_page(req, rps, ses);
         AliPay_Pack pay_pack = new AliPay_Pack();
         pay_pack.setState(2);
         pay_pack.setPay_id(orderid);
         pay_pack.setMoney(new StringBuilder().append(String.valueOf(rmb)).append(".00").toString());
         pay_pack.setCardpwd(new StringBuilder().append("汉风西游OL:兑换").append(gold).append("金砖").toString());
         if ((req.getCid() == 927) || (req.getCid() == 937))
           pay_pack.setCardno(SanGuoUtil.alipay_callback_url_YDMM_new);
         else {
           pay_pack.setCardno(SanGuoUtil.alipay_callback_url_YDMM);
         }
         pay_pack.setCardtype("2088901264757995");
         rps.bufHT.put(Integer.valueOf(693), pay_pack);
       } else {
         RequestProcess.sendMsgBox(rps, "兑换金砖失败");
       }
       return 1;
     }if (card_type == 99) { try { int gold2 = req.getP1();
         int rmb2 = req.getP2();
         int cln_cid;
         try { cln_cid = req.getCid(); }
         catch (Exception e3)
         {
           cln_cid = usercid;
         }
         int billid2 = (int)PayDAO.insertPayForYDMM(ses.getRoleid(), rmb2, 99, "", new StringBuilder(String.valueOf(usercid)).toString(), cln_cid, System.currentTimeMillis());
         if (billid2 > 0) {
           String randomStr2 = new StringBuilder().append("000000000").append(new Random().nextInt(1000000000)).toString();
           String orderid2 = new StringBuilder().append(String.valueOf(SanGuoUtil.SUBAREA_ID)).append("A").append(billid2).append("A").append(String.valueOf(randomStr2.substring(randomStr2.length() - 10, randomStr2.length()))).toString();
           PayDAO.updatTxid(billid2, orderid2);
           String app_id = "wx9c16a7ec28d7f1ea";
           String app_key = "Manlewangluo20210226longningzi66";
           String mch_id = "1606772656";
           String notify_url = SanGuoUtil.weixin_callback_url_YDMM;
           if ((req.getCln_ver() != null) && (Integer.valueOf(req.getCln_ver()).intValue() > 230)) {
             app_id = "wx9c16a7ec28d7f1ea";
             app_key = "Manlewangluo20210226longningzi66";
             mch_id = "1606772656";
             notify_url = SanGuoUtil.weixin_callback_url_YDMM231;
           }
           String nonce_str = new StringBuilder(String.valueOf(System.currentTimeMillis())).toString();
           String body = new StringBuilder().append("兑换").append(gold2).append("金砖").toString();
           String out_trade_no = orderid2;
           int total_fee = rmb2 * 100;
           try {
             spbill_create_ip = req.getUser_ip();
           } catch (Exception localException1) {
           }
           String sign_tmp = new StringBuilder().append("appid=").append(app_id).append("&body=").append(body).append("&mch_id=").append(mch_id).append("&nonce_str=").append(nonce_str).append("&notify_url=").append(notify_url).append("&out_trade_no=").append(out_trade_no).append("&spbill_create_ip=").append(spbill_create_ip).append("&total_fee=").append(total_fee).append("&trade_type=APP&key=").append(app_key).toString();
           System.out.println(new StringBuilder().append("sign_tmp====").append(sign_tmp).toString());
           String sign = com.game.xiyou.MD5.MD5Encode(sign_tmp, "UTF-8").toUpperCase();
           HashMap<String, Object> hashMap = new HashMap();
           hashMap.put("appid", app_id);
           hashMap.put("body", body);
           hashMap.put("mch_id", mch_id);
           hashMap.put("nonce_str", nonce_str);
           hashMap.put("notify_url", notify_url);
           hashMap.put("out_trade_no", out_trade_no);
           hashMap.put("spbill_create_ip", spbill_create_ip);
           hashMap.put("total_fee", new StringBuilder(String.valueOf(total_fee)).toString());
           hashMap.put("trade_type", "APP");
           hashMap.put("sign", sign);
           StringBuilder sb = new StringBuilder("<xml>");
           for (Map.Entry<String, Object> para : hashMap.entrySet()) {
             sb.append(String.format("<%s><![CDATA[%s]]></%s>", new Object[] { para.getKey(), para.getValue(), para.getKey() }));
           }
           sb.append("</xml>");
           String return_code = "";
           String result_code = "";
           String return_msg = "";
           Element rootElement = null;
           String responseStr = doPostUtf8("https://api.mch.weixin.qq.com/pay/unifiedorder", sb.toString());
           System.out.println(new StringBuilder().append("WXpay get prepayId url:https://api.mch.weixin.qq.com/pay/unifiedorder   para=").append(sb.toString()).toString());
           System.out.println(new StringBuilder().append("WXpay get prepayId result:").append(responseStr).toString());
           try {
             rootElement = DocumentHelper.parseText(responseStr).getRootElement();
             return_code = rootElement.elementText("return_code");
             return_msg = rootElement.elementText("return_msg");
             if (return_code.equals("SUCCESS"))
               result_code = rootElement.elementText("result_code");
           }
           catch (Exception e5) {
             System.out.println(new StringBuilder().append("Error YDMM WXpay get prepayId。  responseStr=").append(responseStr).toString());
             e5.printStackTrace();
           }
           if ((!return_code.equals("SUCCESS")) || (!result_code.equals("SUCCESS"))) {
             RequestProcess.sendMsgBox(rps, new StringBuilder().append("兑换金砖失败！原因：").append(return_msg).toString());
             return 1;
           }
           String prepayId = rootElement.elementText("prepay_id");
           String nonce_str2 = new StringBuilder(String.valueOf(System.currentTimeMillis())).toString();
           String time_sec = new StringBuilder(String.valueOf(System.currentTimeMillis() / 1000L)).toString();
           PayDAO.updateOrder_cardnum(billid2, prepayId, "");
           RequestDirectPay.send_dPay_end_page(req, rps, ses);
           AliPay_Pack pay_pack2 = new AliPay_Pack();
           pay_pack2.setState(3);
           pay_pack2.setPay_id(prepayId);
           pay_pack2.setMoney(time_sec);
           pay_pack2.setCardpwd(nonce_str2);
           pay_pack2.setCardtype(mch_id);
           HashMap hashMap2 = new HashMap();
           hashMap2.put("appid", app_id);
           hashMap2.put("partnerid", mch_id);
           hashMap2.put("prepayid", prepayId);
           hashMap2.put("noncestr", nonce_str2);
           hashMap2.put("timestamp", time_sec);
           hashMap2.put("package", "Sign=WXPay");
           pay_pack2.setCardno(createWeiXinAppSign(hashMap2, app_key));
           rps.bufHT.put(Integer.valueOf(693), pay_pack2);
         } else {
           RequestProcess.sendMsgBox(rps, "兑换金砖失败");
         }
       } catch (Exception e6) {
         e6.printStackTrace();
         RequestProcess.sendMsgBox(rps, "兑换金砖失败");
       }
       return 1;
     }
     if (card_type == 70) {
       int amt = req.getP1();
       if (req.getP2() == 0) {
         RequestProcess.sendMsgBox(rps, req.getP_str1());
         return 1;
       }
       String appid = SanGuoUtil.wxsgame_appid;
       String secret = SanGuoUtil.wxsgame_secret;
       String app_key2 = SanGuoUtil.wxsgame_app_key;
       String offer_id = SanGuoUtil.wxsgame_offer_id;
       long currentTimeMillis = System.currentTimeMillis() / 1000L;
       String access_token = "";
       WeiXinUserBean bean = RoleDAO.getWeiXinUserInfo(ses.getUserBean().getMerchant_user());
       if (bean == null) {
         RequestProcess.sendMsgBox(rps, "用户信息错误，请重新登陆");
         return 1;
       }
       String openid = bean.getOpenId();
       int bill_no = (int)PayDAO.insertPayForYDMM(ses.getRoleid(), amt / 100, card_type, "", "0", 0, System.currentTimeMillis());
       WeiXinTokenBean tokenBean = RoleLogic.getWeiXinToken();
       if (tokenBean != null) {
         access_token = tokenBean.getToken();
       }
       if ((tokenBean == null) || (tokenBean.getTime() < System.currentTimeMillis())) {
         String responseStr2 = doPostUtf8(new StringBuilder().append("https://api.weixin.qq.com/cgi-bin/token?grant_type=client_credential&appid=").append(appid).append("&secret=").append(secret).toString(), "");
         try {
           JSONObject json = JSONObject.fromObject(responseStr2);
           if (!json.containsKey("errcode")) {
             access_token = json.getString("access_token");
             RoleLogic.updateWeiXinToken(access_token, Integer.parseInt(json.getString("expires_in")) * 1000 + System.currentTimeMillis() - 60000L);
           } else if (json.getInt("errcode") != 0) {
             RequestProcess.sendMsgBox(rps, new StringBuilder().append("兑换金砖失败！原因：").append(json.getString("errmsg")).toString());
             return 1;
           }
         } catch (Exception e7) {
           System.out.println(new StringBuilder().append("1Error WXsGamePay get prepayId。  responseStr=").append(responseStr2).toString());
           e7.printStackTrace();
           return 1;
         }
       }
       JSONObject params = new JSONObject();
       params.put("openid", openid);
       params.put("appid", appid);
       params.put("offer_id", offer_id);
       params.put("ts", Long.valueOf(System.currentTimeMillis() / 1000L));
       params.put("zone_id", "1");
       params.put("pf", "android");
       params.put("amt", Integer.valueOf(amt));
       params.put("bill_no", new StringBuilder().append("No_").append(bill_no).toString());
       params.put("secret", app_key2);
       params.put("method", "pay");
       params.put("sig", MidasUtils.getSig(params));
       params.put("access_token", access_token);
       params.put("session_key", bean.getSessionKey());
       params.put("mp_sig", MidasUtils.getMpSig(params));
       String responseStr3 = HttpUtils.sendHttpPost4(new StringBuilder().append(String.valueOf(SanGuoUtil.wxsgame_url)).append(access_token).toString(), MidasUtils.removeParams(params));
       System.out.println(responseStr3.toString());
       try {
         JSONObject json2 = JSONObject.fromObject(responseStr3);
         if ((json2.containsKey("errcode")) && (json2.getInt("errcode") != 0)) {
           RequestProcess.sendMsgBox(rps, new StringBuilder().append("兑换金砖失败！原因：").append(json2.getString("errmsg")).toString());
           return 1;
         }
       } catch (Exception e8) {
         System.out.println(new StringBuilder().append("2Error WXsGamePay get prepayId。  responseStr=").append(responseStr3).toString());
         e8.printStackTrace();
       }
       PayDAO.updateOrder_saveCid(bill_no, 1, "成功", amt, 0, "", amt / 100);
       TempLogic.userAddGold(ses.getRoleid(), amt, 2, 0, 0);
       String content = new StringBuilder().append("恭喜!您提交的充值信息已经确认,成功为您充值了").append(amt).append("金砖,祝您在游戏愉快.").toString();
       ChatLogic.addSystemMessage(ses.getRoleid(), content);
       RequestProcess.sendMsgBox(rps, content);
       PayUtil.skyPayPresent(ses.getRoleid(), amt);
     }
     return 1;
   }
 
   public static String createWeiXinAppSign(Map<String, String> packageParams, String signKey)
   {
     new TreeMap().putAll(packageParams);
     List<String> keys = new ArrayList(packageParams.keySet());
     Collections.sort(keys);
     StringBuffer toSign = new StringBuffer();
     for (String key : keys) {
       String value = (String)packageParams.get(key);
       if ((value != null) && (!"".equals(value)) && (!"sign".equals(key)) && (!"key".equals(key))) {
         toSign.append(new StringBuilder().append(String.valueOf(key)).append("=").append(value).append("&").toString());
       }
     }
     toSign.append(new StringBuilder().append("key=").append(signKey).toString());
     return DigestUtils.md5Hex(toSign.toString()).toUpperCase();
   }
 
   public static String doPostUtf8(String url, String body)
   {
     String retStr = "";
     DefaultHttpClient httpclient = null;
     try {
       DefaultHttpClient httpclient2 = new DefaultHttpClient();
       HttpPost httppost;
	try {
         HttpParams params = httpclient2.getParams();
         HttpConnectionParams.setConnectionTimeout(params, 10000);
         HttpConnectionParams.setSoTimeout(params, 10000);
         httppost = new HttpPost(url);
       }
       catch (IllegalStateException e6)
       {
         Throwable e2 = e6;
         httpclient = httpclient2;
         e2.printStackTrace();
         try {
           httpclient.getConnectionManager().closeExpiredConnections();
           return retStr;
         } catch (Exception e7) {
           return retStr;
         }
       } catch (Exception e8) {
         Throwable e = e8;
         httpclient = httpclient2;
         e.printStackTrace();
         try {
           httpclient.getConnectionManager().closeExpiredConnections();
           return retStr;
         } catch (Exception e9) {
           return retStr;
         }
       } catch (Throwable th2) {
         Throwable th = th2;
         httpclient = httpclient2;
         httpclient.getConnectionManager().closeExpiredConnections();
         throw new RuntimeException(th);
       }
       try {
         httppost.setHeader("Content-Type", "application/x-www-form-urlencoded");
         httppost.setEntity(new ByteArrayEntity(body.getBytes("UTF-8")));
         String retStr2 = new String(EntityUtils.toString(httpclient2.execute(httppost).getEntity(), "UTF-8"));
         try {
           httpclient2.getConnectionManager().shutdown();
           try {
             httpclient2.getConnectionManager().closeExpiredConnections();
             DefaultHttpClient defaultHttpClient = httpclient2;
             HttpPost httpPost = httppost;
             return retStr2;
           } catch (Exception e10) {
             DefaultHttpClient defaultHttpClient2 = httpclient2;
             HttpPost httpPost2 = httppost;
             return retStr2;
           }
         } catch (IllegalStateException e13) {
           Throwable e2 = e13;
           httpclient = httpclient2;
           HttpPost httpPost5 = httppost;
           retStr = retStr2;
           e2.printStackTrace();
           httpclient.getConnectionManager().closeExpiredConnections();
           return retStr;
         } catch (Exception e14) {
           Throwable e = e14;
           httpclient = httpclient2;
           HttpPost httpPost6 = httppost;
           retStr = retStr2;
           e.printStackTrace();
           httpclient.getConnectionManager().closeExpiredConnections();
           return retStr;
         } catch (Throwable th3) {
           Throwable th = th3;
           httpclient = httpclient2;
           HttpPost httpPost7 = httppost;
           String str = retStr2;
           httpclient.getConnectionManager().closeExpiredConnections();
           throw th;
         }
       } catch (ClientProtocolException e15) {
         Throwable e = e15;
         httpclient = httpclient2;
         HttpPost httpPost8 = httppost;
         e.printStackTrace();
         httpclient.getConnectionManager().closeExpiredConnections();
         return retStr;
       } catch (IOException e16) {
         Throwable e1 = e16;
         httpclient = httpclient2;
         HttpPost httpPost9 = httppost;
         e1.printStackTrace();
         httpclient.getConnectionManager().closeExpiredConnections();
         return retStr;
       } catch (IllegalStateException e17) {
         Throwable e2 = e17;
         httpclient = httpclient2;
         HttpPost httpPost10 = httppost;
         e2.printStackTrace();
         httpclient.getConnectionManager().closeExpiredConnections();
         return retStr;
       } catch (Exception e18) {
         Throwable e = e18;
         httpclient = httpclient2;
         HttpPost httpPost11 = httppost;
         e.printStackTrace();
         httpclient.getConnectionManager().closeExpiredConnections();
         return retStr;
       }
       catch (Throwable th4)
       {
        
         Throwable th = th4;
         httpclient = httpclient2;
         HttpPost httpPost12 = httppost;
         httpclient.getConnectionManager().closeExpiredConnections();
         throw new RuntimeException(th);
       }
     } catch (IllegalStateException e21) {
       Throwable e2 = e21;
       e2.printStackTrace();
       httpclient.getConnectionManager().closeExpiredConnections();
       return retStr;
     } catch (Exception e22) {
       Throwable e = e22;
       e.printStackTrace();
       httpclient.getConnectionManager().closeExpiredConnections();
     }return retStr;
   }
 
   public static int send_yidong_mm_pay_choose_money_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int i = 0;
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     new GLN_Page_Item_Bean();
     gpPack.setPage_id(3025);
     gpPack.setPage_type(1);
     gpPack.setTitle("金砖充值");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1120);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(22);
     gpibean.setContent("金砖充值");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     gpibean2.setType(22);
     gpibean2.setContent("(电话:4008123877)");
     gpibean2.setIs_NewLine(1);
     gpPack.list.add(gpibean2);
     GLN_Page_Item_Bean gpibean3 = new GLN_Page_Item_Bean();
     gpibean3.setType(22);
     gpibean3.setContent("请选择套餐：");
     gpibean3.setIs_NewLine(1);
     gpPack.list.add(gpibean3);
     if (req.getCln_ver() != null) {
       i = Integer.parseInt(req.getCln_ver());
     }
     if ((i >= 200) && ((req.getCid() == 357) || (req.getCid() == 907) || (req.getCid() == 917) || (req.getCid() == 927) || (req.getCid() == 937))) {
       GLN_Page_Item_Bean gpibean4 = new GLN_Page_Item_Bean();
       gpibean4.setType(53);
       gpibean4.setContent("500元充值50000金砖");
       gpibean4.setAct_id(3025);
       gpibean4.setP1(500);
       gpibean4.setIs_NewLine(1);
       gpPack.list.add(gpibean4);
       GLN_Page_Item_Bean gpibean5 = new GLN_Page_Item_Bean();
       gpibean5.setType(53);
       gpibean5.setContent("100元充值10000金砖");
       gpibean5.setAct_id(3025);
       gpibean5.setP1(100);
       gpibean5.setIs_NewLine(1);
       gpPack.list.add(gpibean5);
       GLN_Page_Item_Bean gpibean6 = new GLN_Page_Item_Bean();
       gpibean6.setType(53);
       gpibean6.setContent("50元充值5000金砖");
       gpibean6.setAct_id(3025);
       gpibean6.setP1(50);
       gpibean6.setIs_NewLine(1);
       gpPack.list.add(gpibean6);
       GLN_Page_Item_Bean gpibean7 = new GLN_Page_Item_Bean();
       gpibean7.setType(53);
       gpibean7.setContent("20元充值2000金砖");
       gpibean7.setAct_id(3025);
       gpibean7.setP1(20);
       gpibean7.setIs_NewLine(1);
       gpPack.list.add(gpibean7);
       GLN_Page_Item_Bean gpibean8 = new GLN_Page_Item_Bean();
       gpibean8.setType(53);
       gpibean8.setContent("10元充值1000金砖");
       gpibean8.setAct_id(3025);
       gpibean8.setP1(10);
       gpibean8.setIs_NewLine(1);
       gpPack.list.add(gpibean8);
       GLN_Page_Item_Bean gpibean9 = new GLN_Page_Item_Bean();
       gpibean9.setType(53);
       gpibean9.setContent("5元充值500金砖");
       gpibean9.setAct_id(3025);
       gpibean9.setP1(5);
       gpibean9.setIs_NewLine(1);
       gpPack.list.add(gpibean9);
       GLN_Page_Item_Bean gpibean10 = new GLN_Page_Item_Bean();
       gpibean10.setType(53);
       gpibean10.setContent("3元充值300金砖");
       gpibean10.setAct_id(3025);
       gpibean10.setP1(3);
       gpibean10.setIs_NewLine(1);
       gpPack.list.add(gpibean10);
       GLN_Page_Item_Bean gpibean11 = new GLN_Page_Item_Bean();
       gpibean11.setType(53);
       gpibean11.setContent("1元充值100金砖");
       gpibean11.setAct_id(3025);
       gpibean11.setP1(1);
       gpibean11.setIs_NewLine(1);
       gpPack.list.add(gpibean11);
     }
     GLN_Page_Item_Bean gpibean12 = new GLN_Page_Item_Bean();
     gpibean12.setType(15);
     gpibean12.setContent("注：当前金砖充值比例为1:100，例如 10元可充1000金砖。");
     gpibean12.setIs_NewLine(1);
     gpPack.list.add(gpibean12);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_yidong_mm_pay_choose_paytype_page(SanguoRequest req, SanguoResponse rps, Session ses) {
     int i = 0;
     int mny = req.getP1();
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     new GLN_Page_Item_Bean();
     gpPack.setPage_id(3025);
     gpPack.setPage_type(1);
     gpPack.setTitle("金砖充值");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1120);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(22);
     gpibean.setContent("金砖充值");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     gpibean2.setType(22);
     gpibean2.setContent("(电话:4008123877)");
     gpibean2.setIs_NewLine(1);
     gpPack.list.add(gpibean2);
     GLN_Page_Item_Bean gpibean3 = new GLN_Page_Item_Bean();
     gpibean3.setType(22);
     gpibean3.setContent("请选择套餐：");
     gpibean3.setIs_NewLine(1);
     gpPack.list.add(gpibean3);
     GLN_Page_Item_Bean gpibean4 = new GLN_Page_Item_Bean();
     gpibean4.setType(10);
     gpibean4.setContent(new StringBuilder().append("当前选择充值金额为：").append(mny).append("元").toString());
     gpibean4.setIs_NewLine(1);
     gpPack.list.add(gpibean4);
     GLN_Page_Item_Bean gpibean5 = new GLN_Page_Item_Bean();
     gpibean5.setType(15);
     gpibean5.setContent("请选择一种支付方式");
     gpibean5.setIs_NewLine(1);
     gpPack.list.add(gpibean5);
     if (req.getCln_ver() != null) {
       i = Integer.parseInt(req.getCln_ver());
     }
     if ((i >= 200) && (SanGuoUtil.ydmm_zhifubao) && ((req.getCid() == 357) || (req.getCid() == 907) || (req.getCid() == 917) || (req.getCid() == 927) || (req.getCid() == 937)))
     {
       if ((req.getCln_ver() != null) && (Integer.parseInt(req.getCln_ver()) >= 211) && (Integer.parseInt(req.getCln_ver()) != 320)) {
         GLN_Page_Item_Bean gpibean7 = new GLN_Page_Item_Bean();
         gpibean7.setType(53);
         gpibean7.setContent("微信");
         gpibean7.setAct_id(3007);
         gpibean7.setIs_NewLine(1);
         gpibean7.setP1(mny * 100);
         gpibean7.setP2(mny);
         gpibean7.setP3(99);
         gpPack.list.add(gpibean7);
       }
     }
     GLN_Page_Item_Bean gpibean8 = new GLN_Page_Item_Bean();
     gpibean8.setType(15);
     gpibean8.setContent("注：当前金砖充值比例为1:100，例如 10元可充1000金砖。");
     gpibean8.setIs_NewLine(1);
     gpPack.list.add(gpibean8);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_yidong_mm_pay_do(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     int amount = req.getP1();
     gpPack.setPage_id(3026);
     gpPack.setPage_type(1);
     gpPack.setTitle("金砖充值");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(3025);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (!SanGuoUtil.ydmm_huafei) {
       RequestProcess.sendMsgBox(rps, "此功能暂未开放,敬请期待.");
       return 1;
     }if (((PayDAO.getYDMMDayPayCount(ses.getRoleid()) >= 5) || (PayDAO.getPayCountDay(ses.getRoleid()) >= 100)) && (!PayUtil.getDayPayDteMore30min(ses.getRoleid()))) {
       RequestProcess.sendMsgBox(rps, "亲,您今天已经充值了不少话费了,为了您的话费单着想,今天后续的充值需要等待一段时间才能继续充值.支付宝方式不受限制,详询游戏内客服");
       return 1;
     }if (PayDAO.getPayCountDay(ses.getRoleid()) >= 200) {
       RequestProcess.sendMsgBox(rps, "亲,您的当日话费支付已经超限,请明天再继续充值或者也可以用支付宝继续充值.");
       return 1;
     }
     String PAYCODE = LEASE_PAYCODE100;
     int rmb = 0;
     if (amount == 1) {
       PAYCODE = LEASE_PAYCODE100;
       rmb = 1;
     } else if (amount == 3) {
       PAYCODE = LEASE_PAYCODE300;
       rmb = 3;
     } else if (amount == 5) {
       PAYCODE = LEASE_PAYCODE500;
       rmb = 5;
     } else if (amount == 10) {
       PAYCODE = LEASE_PAYCODE1000;
       rmb = 10;
     } else if (amount == 20) {
       PAYCODE = LEASE_PAYCODE2000;
       rmb = 20;
     } else if (amount == 30) {
       PAYCODE = LEASE_PAYCODE3000;
       rmb = 30;
     }
     long billid = PayDAO.insertPayForYDMM(ses.getRoleid(), rmb, 0, "0", "0", req.getCid());
     String orderid = "";
     if (billid > 0L) {
       orderid = new StringBuilder().append(String.valueOf(SanGuoUtil.SUBAREA_ID)).append("A").append(billid).toString();
       PayDAO.updatTxid(billid, orderid);
     }
     CardPay_HYTC_Pack pay_pack = new CardPay_HYTC_Pack();
     if ((req.getCid() == 917) || (req.getCid() == 927) || (req.getCid() == 937)) {
       pay_pack.setState(1);
       pay_pack.setPay_id(new StringBuilder(String.valueOf(SanGuoUtil.SUBAREA_ID)).toString());
       pay_pack.setMoney(PAYCODE);
       pay_pack.setCardpwd(orderid);
       pay_pack.setCardno("");
       pay_pack.setCardtype("");
     } else {
       pay_pack.setState(1);
       pay_pack.setPay_id("");
       pay_pack.setMoney(PAYCODE);
       pay_pack.setCardpwd("");
       pay_pack.setCardno("");
       pay_pack.setCardtype("");
     }
     rps.bufHT.put(Integer.valueOf(692), pay_pack);
     return 1;
   }
 
   public static int send_yidong_mm_pay_insert(String tradeID, String paycode, Session ses)
   {
     int rmb = 0;
     if (paycode.equals(LEASE_PAYCODE100))
       rmb = 1;
     else if (paycode.equals(LEASE_PAYCODE300))
       rmb = 3;
     else if (paycode.equals(LEASE_PAYCODE500))
       rmb = 5;
     else if (paycode.equals(LEASE_PAYCODE1000)) {
       rmb = 10;
     }
     long billid = PayDAO.insertPayForYDMM(ses.getRoleid(), rmb * 100 / 100, 357, "0", "0", 357, System.currentTimeMillis());
     if (billid == 0L) {
       return 0;
     }
     if (!PayDAO.updatTxid(billid, tradeID)) {
       PayDAO.updatTxid(billid, new StringBuilder().append(String.valueOf(tradeID)).append("-").append(billid).toString());
     }
     return 1;
   }
 
   public static int send_yidong_mm_pay_callback(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     int rmb = 0;
     int state = req.getP1();
     String orderid = req.getP_str1();
     String paycode = req.getP_str2();
     String tradeID = req.getP_str3();
     System.out.println(new StringBuilder().append("callback state=").append(state).toString());
     System.out.println(new StringBuilder().append("callback orderid=").append(orderid).toString());
     System.out.println(new StringBuilder().append("callback paycode=").append(paycode).toString());
     System.out.println(new StringBuilder().append("callback tradeID=").append(tradeID).toString());
     if (paycode.equals(LEASE_PAYCODE100)) {
       rmb = 1;
     }
     else if (paycode.equals(LEASE_PAYCODE300)) {
       rmb = 3;
     }
     else if (paycode.equals(LEASE_PAYCODE500)) {
       rmb = 5;
     }
     else if (paycode.equals(LEASE_PAYCODE1000)) {
       rmb = 10;
     }
     else if (paycode.equals(LEASE_PAYCODE2000)) {
       rmb = 20;
     }
     else if (paycode.equals(LEASE_PAYCODE3000)) {
       rmb = 30;
     }
 
     int gold = rmb * 100;
     gpPack.setPage_id(3027);
     gpPack.setPage_type(1);
     gpPack.setTitle("金砖充值");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(0);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (PayDAO.getPayByTrxid(tradeID) == null) {
       int insert_mk = send_yidong_mm_pay_insert(tradeID, paycode, ses);
       PayDetail orderInfo = PayDAO.getPayByTrxid(tradeID);
       if ((insert_mk == 0) || (orderInfo == null)) {
         System.out.println(new StringBuilder().append("callback tradeID=").append(tradeID).append("  insert fail!!!!!").toString());
         return 0;
       }
     }
     if ((req.getCid() == 917) || (req.getCid() == 927) || (req.getCid() == 937)) {
       send_dPay_end_page(req, rps, ses);
       if (PayDAO.getPayByTrxid(tradeID) == null)
         RequestProcess.sendMsgBox(rps, "服务器忙,请您稍后再试");
     }
     else {
       int oper_ret = ChannelPassport.process_ydmm_oper_order(tradeID);
       PayDetail orderInfo2 = PayDAO.getPayByTrxid(tradeID);
       int gold2 = rmb * 100;
       send_dPay_end_page(req, rps, ses);
       if ((oper_ret != 1) || (orderInfo2.getState() != 0)) {
         PayDAO.updateOrder(orderInfo2.getId(), -1, "失败", 0, 0, 357, orderid, gold2 / 100);
         RequestProcess.sendMsgBox(rps, "兑换失败,请您稍后再试");
       } else if (gold2 <= 0) {
         PayDAO.updateOrder(orderInfo2.getId(), -1, "失败", 0, 0, 357, orderid, gold2 / 100);
         RequestProcess.sendMsgBox(rps, "兑换失败,请您稍后再试");
       } else if (PayDAO.updateOrder(orderInfo2.getId(), 1, "成功", gold2, 0, 357, orderid, gold2 / 100)) {
         TempLogic.userAddGold(ses.getRoleid(), gold2, 2, 0, 0);
         PayUtil.skyPayPresent(ses.getRoleid(), gold2);
         ChatLogic.addSystemMessage(ses.getRoleid(), new StringBuilder().append("恭喜您成功消费").append(rmb).append("元,获得").append(gold2).append("金砖.").toString());
       }
     }
     return 1;
   }
 
   public static int send_yidong_mm_pay_init(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     int rmb = 0;
     long billid = 0L;
     String tradeID = req.getP_str1();
     String paycode = req.getP_str2();
     System.out.println(new StringBuilder().append("init tradeID=").append(tradeID).toString());
     System.out.println(new StringBuilder().append("init paycode=").append(paycode).toString());
     if (paycode.equals(LEASE_PAYCODE100))
       rmb = 1;
     else if (paycode.equals(LEASE_PAYCODE300))
       rmb = 3;
     else if (paycode.equals(LEASE_PAYCODE500))
       rmb = 5;
     else if (paycode.equals(LEASE_PAYCODE1000))
       rmb = 10;
     else if (paycode.equals(LEASE_PAYCODE2000))
       rmb = 20;
     else if (paycode.equals(LEASE_PAYCODE3000)) {
       rmb = 30;
     }
     int gold = rmb * 100;
     gpPack.setPage_id(3028);
     gpPack.setPage_type(1);
     gpPack.setTitle("金砖充值");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(0);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (PayDAO.getPayByTrxid(tradeID) == null) {
       billid = PayDAO.insertPayForYDMM(ses.getRoleid(), gold / 100, 0, "0", "0", 357);
     }
     if (billid == 0L) {
       return 0;
     }
     if (!PayDAO.updatTxid(billid, tradeID)) {
       PayDAO.updatTxid(billid, new StringBuilder().append(String.valueOf(tradeID)).append("-").append(billid).toString());
     }
     return 1;
   }
 
   public static int send_new_360_pay_page(SanguoRequest req, SanguoResponse rps, Session ses) {
     if (req.getCid() == 356) {
       RequestProcess.sendMsgBox(rps, "操作失败");
     } else {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
       new GLN_Page_Item_Bean();
       gpPack.setPage_id(3025);
       gpPack.setPage_type(1);
       gpPack.setTitle("金砖充值");
       gpPack.setImgId(0);
       gpPack.setPage_style(3);
       gpPack.setRtn_act_id(1120);
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(12);
       gpibean.setContent("选择充值类型:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
       gpibean2.setType(53);
       gpibean2.setContent("1元充值100金砖");
       gpibean2.setAct_id(3029);
       gpibean2.setP1(1);
       gpibean2.setIs_NewLine(1);
       gpPack.list.add(gpibean2);
       GLN_Page_Item_Bean gpibean3 = new GLN_Page_Item_Bean();
       gpibean3.setType(53);
       gpibean3.setContent("10元充值1000金砖");
       gpibean3.setAct_id(3029);
       gpibean3.setP1(10);
       gpibean3.setIs_NewLine(1);
       gpPack.list.add(gpibean3);
       GLN_Page_Item_Bean gpibean4 = new GLN_Page_Item_Bean();
       gpibean4.setType(53);
       gpibean4.setContent("30元充值3000金砖");
       gpibean4.setAct_id(3029);
       gpibean4.setP1(30);
       gpibean4.setIs_NewLine(1);
       gpPack.list.add(gpibean4);
       GLN_Page_Item_Bean gpibean5 = new GLN_Page_Item_Bean();
       gpibean5.setType(53);
       gpibean5.setContent("50元充值5000金砖");
       gpibean5.setAct_id(3029);
       gpibean5.setP1(50);
       gpibean5.setIs_NewLine(1);
       gpPack.list.add(gpibean5);
       GLN_Page_Item_Bean gpibean6 = new GLN_Page_Item_Bean();
       gpibean6.setType(53);
       gpibean6.setContent("100元充值10000金砖");
       gpibean6.setAct_id(3029);
       gpibean6.setP1(100);
       gpibean6.setIs_NewLine(1);
       gpPack.list.add(gpibean6);
       GLN_Page_Item_Bean gpibean7 = new GLN_Page_Item_Bean();
       gpibean7.setType(53);
       gpibean7.setContent("500元充值50000金砖");
       gpibean7.setAct_id(3029);
       gpibean7.setP1(500);
       gpibean7.setIs_NewLine(1);
       gpPack.list.add(gpibean7);
       if (req.getCid() != 356) {
         GLN_Page_Item_Bean gpibean8 = new GLN_Page_Item_Bean();
         gpibean8.setType(53);
         gpibean8.setContent("自定义金额充值");
         gpibean8.setAct_id(3029);
         gpibean8.setP1(0);
         gpibean8.setIs_NewLine(1);
         gpPack.list.add(gpibean8);
       }
       GLN_Page_Item_Bean gpibean9 = new GLN_Page_Item_Bean();
       gpibean9.setType(99);
       gpibean9.setContent("");
       gpibean9.setIs_NewLine(1);
       gpPack.list.add(gpibean9);
       GLN_Page_Item_Bean gpibean10 = new GLN_Page_Item_Bean();
       gpibean10.setType(15);
       gpibean10.setContent("注：当前金砖充值比例为1:100，例如 10元可充1000金砖。");
       gpibean10.setIs_NewLine(1);
       gpPack.list.add(gpibean10);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_new_360_pay_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if (req.getCid() == 356) {
       RequestProcess.sendMsgBox(rps, "操作失败");
       return 1;
     }
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     int amount = req.getP1();
     gpPack.setPage_id(3026);
     gpPack.setPage_type(1);
     gpPack.setTitle("金砖充值");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(3025);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     String merchantUserByRoleid = RoleDAO.getMerchantUserByRoleid(ses.getRoleid());
     if (req.getCid() != ses.getCid()) {
       send_CID_charging_mode(req, rps, ses);
       return 1;
     }
     int cid = ses.getCid();
     if ((cid == 356) || (cid == 366)) {
       if ((cid == 356) || (cid == 366)) {
         if (User.getLvl(ses.getRoleid()) >= 50) {
           int money = PayDAO.getPayCountMonth(ses.getRoleid());
           if (money + amount > 200) {
             RequestProcess.sendMsgBox(rps, new StringBuilder().append("充值失败.您在本月已经充值了").append(money * 100).append("金砖,还能再充值").append(20000 - money * 100).append("金砖").toString());
             return 1;
           }
         } else {
           RequestProcess.sendMsgBox(rps, "为保持游戏纯真乐趣，不建议早期充值.充值功能50级以后才会开启");
           return 1;
         }
       }
       long billid = PayDAO.insertPayForJava(ses.getRoleid(), amount, cid, "", "", cid);
       if (billid > 0L) {
         String randomStr = new StringBuilder().append("000000000").append(new Random().nextInt(1000000000)).toString();
         String orderid = new StringBuilder().append(String.valueOf(SanGuoUtil.SUBAREA_ID)).append("A").append(billid).append("A").append(String.valueOf(randomStr.substring(randomStr.length() - 10, randomStr.length()))).toString();
         PayDAO.updatTxid(billid, orderid);
         RequestDirectPay.send_dPay_end_page(req, rps, ses);
         if ((billid <= 0L) || (orderid.length() <= 0)) {
           RequestProcess.sendMsgBox(rps, "服务器忙,请稍后再试");
         } else {
           CardPay_HYTC_Pack pay_pack = new CardPay_HYTC_Pack();
           if (cid == 356) {
             pay_pack.setState(1);
             pay_pack.setPay_id(orderid);
             pay_pack.setMoney(new StringBuilder(String.valueOf(amount)).toString());
             String str;
            
             if (amount == 0)
               str = "1元=100金砖";
             else {
               str = new StringBuilder().append(String.valueOf(amount * 100)).append("金砖").toString();
             }
             pay_pack.setCardpwd(str);
             pay_pack.setCardno("");
             pay_pack.setCardtype("100");
           } else {
             pay_pack.setState(1);
             pay_pack.setPay_id(orderid);
             pay_pack.setMoney(new StringBuilder(String.valueOf(amount)).toString());
             pay_pack.setCardpwd("");
             pay_pack.setCardno("http://hfxy.17hf.cn/xiyou_main/jsp/porta/360/callback.jsp");
             pay_pack.setCardtype("100");
           }
           rps.bufHT.put(Integer.valueOf(692), pay_pack);
         }
       }
       return 1;
     }
     send_CID_charging_mode(req, rps, ses);
     return 1;
   }
 
   public static int send_mumayi_pay_page(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     new GLN_Page_Item_Bean();
     gpPack.setPage_id(3025);
     gpPack.setPage_type(1);
     gpPack.setTitle("金砖充值");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1120);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("选择充值类型:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     gpibean2.setType(53);
     gpibean2.setContent("10元充值1000金砖");
     gpibean2.setAct_id(692);
     gpibean2.setP1(10);
     gpibean2.setIs_NewLine(1);
     gpPack.list.add(gpibean2);
     GLN_Page_Item_Bean gpibean3 = new GLN_Page_Item_Bean();
     gpibean3.setType(53);
     gpibean3.setContent("30元充值3000金砖");
     gpibean3.setAct_id(692);
     gpibean3.setP1(30);
     gpibean3.setIs_NewLine(1);
     gpPack.list.add(gpibean3);
     GLN_Page_Item_Bean gpibean4 = new GLN_Page_Item_Bean();
     gpibean4.setType(53);
     gpibean4.setContent("50元充值5000金砖");
     gpibean4.setAct_id(692);
     gpibean4.setP1(50);
     gpibean4.setIs_NewLine(1);
     gpPack.list.add(gpibean4);
     GLN_Page_Item_Bean gpibean5 = new GLN_Page_Item_Bean();
     gpibean5.setType(53);
     gpibean5.setContent("100元充值10000金砖");
     gpibean5.setAct_id(692);
     gpibean5.setP1(100);
     gpibean5.setIs_NewLine(1);
     gpPack.list.add(gpibean5);
     GLN_Page_Item_Bean gpibean6 = new GLN_Page_Item_Bean();
     gpibean6.setType(53);
     gpibean6.setContent("500元充值50000金砖");
     gpibean6.setAct_id(692);
     gpibean6.setP1(500);
     gpibean6.setIs_NewLine(1);
     gpPack.list.add(gpibean6);
     GLN_Page_Item_Bean gpibean7 = new GLN_Page_Item_Bean();
     gpibean7.setType(15);
     gpibean7.setContent("注：当前金砖充值比例为1:100，例如 10元可充1000金砖。");
     gpibean7.setIs_NewLine(1);
     gpPack.list.add(gpibean7);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_mumayi_pay_do(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     int amount = req.getP1();
     gpPack.setPage_id(3026);
     gpPack.setPage_type(1);
     gpPack.setTitle("金砖充值");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(3025);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (req.getCid() != ses.getCid()) {
       send_CID_charging_mode(req, rps, ses);
       return 1;
     }
     int cid = ses.getCid();
     if ((cid == 908) || (cid == 955) || (cid == 946)) {
       if ((cid == 955) || (cid == 946)) {
         if ((User.getLvl(ses.getRoleid()) >= 50) || ((cid == 946) && (User.getLvl(ses.getRoleid()) >= 60))) {
           int money = PayDAO.getPayCountMonth(ses.getRoleid());
           if (money + amount > 200) {
             RequestProcess.sendMsgBox(rps, new StringBuilder().append("充值失败.您在本月已经充值了").append(money * 100).append("金砖,还能再充值").append(20000 - money * 100).append("金砖").toString());
             return 1;
           }
         } else {
           RequestProcess.sendMsgBox(rps, "为保持游戏纯真乐趣，不建议早期充值.充值功能50级以后才会开启");
           return 1;
         }
       }
       long billid = PayDAO.insertPayForJava(ses.getRoleid(), amount, cid, "", "", req.getCid());
       if (billid > 0L) {
         String randomStr = new StringBuilder().append("000000000").append(new Random().nextInt(1000000000)).toString();
         String orderid = new StringBuilder().append(String.valueOf(SanGuoUtil.SUBAREA_ID)).append("A").append(billid).append("A").append(String.valueOf(randomStr.substring(randomStr.length() - 10, randomStr.length()))).toString();
         PayDAO.updatTxid(billid, orderid);
         RequestDirectPay.send_dPay_end_page(req, rps, ses);
         if ((billid <= 0L) || (orderid.length() <= 0)) {
           RequestProcess.sendMsgBox(rps, "服务器忙,请稍后再试");
         } else if (cid == 951) {
           int payname = 6;
           if (amount == 10)
             payname = 1;
           else if (amount == 30)
             payname = 2;
           else if (amount == 50)
             payname = 3;
           else if (amount == 100)
             payname = 4;
           else if (amount == 500) {
             payname = 5;
           }
           CardPay_HYTC_Pack pay_pack = new CardPay_HYTC_Pack();
           pay_pack.setState(1);
           pay_pack.setPay_id(orderid);
           pay_pack.setMoney(new StringBuilder(String.valueOf(amount)).toString());
           pay_pack.setCardpwd(new StringBuilder().append(String.valueOf(amount * 100)).append("金").toString());
           pay_pack.setCardno("http://hfxy.17hf.cn/xiyou_main/jsp/porta/lenovo/callback.jsp");
           pay_pack.setCardtype(new StringBuilder().append(payname).toString());
           rps.bufHT.put(Integer.valueOf(692), pay_pack);
         } else if ((cid <= 950) && (cid >= 947)) {
           New_692_Pay_Pack pay_pack2 = new New_692_Pay_Pack();
           pay_pack2.setState(1);
           pay_pack2.setPay_id(orderid);
           pay_pack2.setMoney(new StringBuilder(String.valueOf(amount)).toString());
           pay_pack2.setCardpwd(new StringBuilder().append(String.valueOf(amount * 100)).append("金").toString());
           pay_pack2.setCardno("");
           pay_pack2.setCardtype("");
           pay_pack2.setPartner(new StringBuilder().append("S").append(SanGuoUtil.getSubarea_Name()).toString());
           rps.bufHT.put(Integer.valueOf(692), pay_pack2);
         } else if (cid == 908) {
           int product_id = 1;
           if (amount == 10)
             product_id = 1;
           else if (amount == 30)
             product_id = 2;
           else if (amount == 50)
             product_id = 3;
           else if (amount == 100)
             product_id = 4;
           else if (amount == 500) {
             product_id = 5;
           }
           String time = new StringBuilder().append(System.currentTimeMillis()).toString();
           String md5 = new StringBuilder().append("app_id=1951545&buy_amount=1&cp_order_id=").append(orderid).append("&create_time=").append(time).append("&pay_type=").append(0).append("&product_body=订单信息&product_id=").append(product_id).append("&product_per_price=").append(amount).append(".0&product_subject=购买1个").append(amount * 100).append("金砖&product_unit=个&total_price=").append(amount).append(".0&uid=").append(req.getStr_userid().replace("AD_MZ:", "")).append("&user_info=:ePoFqRHytYf0PHik7jcMYDAkOFV2kAUC").toString();
           System.out.println(new StringBuilder().append("  md5  =  ").append(md5).toString());
           String sign = "";
           try {
             sign = com.game.xiyou.util.MD5.hexMD5(md5);
           } catch (Exception localException) {
           }
           New_692_Pay_Pack pay_pack3 = new New_692_Pay_Pack();
           pay_pack3.setState(1);
           pay_pack3.setPay_id(orderid);
           pay_pack3.setMoney(new StringBuilder().append(String.valueOf(amount)).append(".0").toString());
           pay_pack3.setCardpwd(new StringBuilder().append("购买1个").append(amount * 100).append("金砖").toString());
           pay_pack3.setCardno(time);
           pay_pack3.setCardtype(new StringBuilder(String.valueOf(product_id)).toString());
           pay_pack3.setPartner(sign);
           rps.bufHT.put(Integer.valueOf(692), pay_pack3);
         } else if (cid == 955) {
           if (orderid.length() < 20) {
             orderid = new StringBuilder().append(String.valueOf(orderid)).append("0000000000".substring(0, 20 - orderid.length())).toString();
           }
           New_692_Pay_Pack pay_pack4 = new New_692_Pay_Pack();
           pay_pack4.setState(1);
           pay_pack4.setPay_id(orderid);
           pay_pack4.setMoney(new StringBuilder(String.valueOf(amount)).toString());
           pay_pack4.setCardpwd(new StringBuilder().append(String.valueOf(amount * 100)).append("金").toString());
           pay_pack4.setCardno("");
           pay_pack4.setCardtype("");
           pay_pack4.setPartner(SanGuoUtil.getSubarea_Name());
           rps.bufHT.put(Integer.valueOf(692), pay_pack4);
         } else if (cid == 946) {
           New_692_Pay_Pack pay_pack5 = new New_692_Pay_Pack();
           pay_pack5.setState(1);
           pay_pack5.setPay_id(orderid);
           pay_pack5.setMoney(new StringBuilder(String.valueOf(amount * 100)).toString());
           pay_pack5.setCardpwd(new StringBuilder().append(String.valueOf(amount * 100)).append("金").toString());
           pay_pack5.setCardno("");
           pay_pack5.setCardtype("");
           pay_pack5.setPartner(new StringBuilder().append(String.valueOf(amount * 100)).append("金").toString());
           rps.bufHT.put(Integer.valueOf(692), pay_pack5);
         } else {
           CardPay_HYTC_Pack pay_pack6 = new CardPay_HYTC_Pack();
           pay_pack6.setState(1);
           pay_pack6.setPay_id(orderid);
           pay_pack6.setMoney(new StringBuilder(String.valueOf(amount)).toString());
           pay_pack6.setCardpwd(new StringBuilder().append(String.valueOf(amount * 100)).append("金").toString());
           pay_pack6.setCardno("");
           pay_pack6.setCardtype("");
           rps.bufHT.put(Integer.valueOf(692), pay_pack6);
         }
       }
       return 1;
     }
     send_CID_charging_mode(req, rps, ses);
     return 1;
   }
 
   public static int updateCid(int cid) {
     int new_cid = cid;
     if ((cid == 257) || (cid == 289) || (cid == 340) || (cid == 277) || (cid == 405) || (cid == 388) || (cid == 262) || (cid == 154) || (cid == 110) || (cid == 287) || (cid == 260) || (cid == 503) || (cid == 513) || (cid == 215) || (cid == 301) || (cid == 186) || (cid == 506) || (cid == 490) || (cid == 256) || (cid == 184) || (cid == 233) || (cid == 533) || (cid == 953) || ((cid >= 947) && (cid <= 950)) || (cid == 951) || (cid == 952) || (cid == 954) || (cid == 956) || (cid == 11) || (cid == 356) || (cid == 291)) {
       return 100;
     }
     return new_cid;
   }
 
   public static int send_weixin_pay_choose_money_page(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     new GLN_Page_Item_Bean();
     gpPack.setPage_id(3030);
     gpPack.setPage_type(1);
     gpPack.setTitle("金砖充值");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1120);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if ((req.getCid() > 979) && (req.getCid() < 990)) {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("500元充值50000金砖");
       gpibean.setAct_id(3030);
       gpibean.setP1(500);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
       gpibean2.setType(53);
       gpibean2.setContent("100元充值10000金砖");
       gpibean2.setAct_id(3030);
       gpibean2.setP1(100);
       gpibean2.setIs_NewLine(1);
       gpPack.list.add(gpibean2);
       GLN_Page_Item_Bean gpibean3 = new GLN_Page_Item_Bean();
       gpibean3.setType(53);
       gpibean3.setContent("50元充值5000金砖");
       gpibean3.setAct_id(3030);
       gpibean3.setP1(50);
       gpibean3.setIs_NewLine(1);
       gpPack.list.add(gpibean3);
       GLN_Page_Item_Bean gpibean4 = new GLN_Page_Item_Bean();
       gpibean4.setType(53);
       gpibean4.setContent("20元充值2000金砖");
       gpibean4.setAct_id(3030);
       gpibean4.setP1(20);
       gpibean4.setIs_NewLine(1);
       gpPack.list.add(gpibean4);
       GLN_Page_Item_Bean gpibean5 = new GLN_Page_Item_Bean();
       gpibean5.setType(53);
       gpibean5.setContent("10元充值1000金砖");
       gpibean5.setAct_id(3030);
       gpibean5.setP1(10);
       gpibean5.setIs_NewLine(1);
       gpPack.list.add(gpibean5);
       GLN_Page_Item_Bean gpibean6 = new GLN_Page_Item_Bean();
       gpibean6.setType(53);
       gpibean6.setContent("5元充值500金砖");
       gpibean6.setAct_id(3030);
       gpibean6.setP1(5);
       gpibean6.setIs_NewLine(1);
       gpPack.list.add(gpibean6);
       GLN_Page_Item_Bean gpibean7 = new GLN_Page_Item_Bean();
       gpibean7.setType(53);
       gpibean7.setContent("3元充值300金砖");
       gpibean7.setAct_id(3030);
       gpibean7.setP1(3);
       gpibean7.setIs_NewLine(1);
       gpPack.list.add(gpibean7);
       GLN_Page_Item_Bean gpibean8 = new GLN_Page_Item_Bean();
       gpibean8.setType(53);
       gpibean8.setContent("1元充值100金砖");
       gpibean8.setAct_id(3030);
       gpibean8.setP1(1);
       gpibean8.setIs_NewLine(1);
       gpPack.list.add(gpibean8);
     }
     GLN_Page_Item_Bean gpibean9 = new GLN_Page_Item_Bean();
     gpibean9.setType(15);
     gpibean9.setContent("注：当前金砖充值比例为1:100，例如 10元可充1000金砖。");
     gpibean9.setIs_NewLine(1);
     gpPack.list.add(gpibean9);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_weixin_pay_choose_paytype_page(SanguoRequest req, SanguoResponse rps, Session ses) {
     int mny = req.getP1();
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     new GLN_Page_Item_Bean();
     gpPack.setPage_id(3030);
     gpPack.setPage_type(1);
     gpPack.setTitle("金砖充值");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1120);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(new StringBuilder().append("当前选择充值金额为：").append(mny).append("元").toString());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     gpibean2.setType(15);
     gpibean2.setContent("请选择一种支付方式");
     gpibean2.setIs_NewLine(1);
     gpPack.list.add(gpibean2);
     if ((req.getCid() > 979) && (req.getCid() < 990)) {
       GLN_Page_Item_Bean gpibean3 = new GLN_Page_Item_Bean();
       gpibean3.setType(53);
       gpibean3.setContent("支付宝");
       gpibean3.setAct_id(3007);
       gpibean3.setIs_NewLine(1);
       gpibean3.setP1(mny * 100);
       gpibean3.setP2(mny);
       gpibean3.setP3(88);
       gpPack.list.add(gpibean3);
       GLN_Page_Item_Bean gpibean4 = new GLN_Page_Item_Bean();
       gpibean4.setType(53);
       gpibean4.setContent("微信");
       gpibean4.setAct_id(3007);
       gpibean4.setIs_NewLine(1);
       gpibean4.setP1(mny * 100);
       gpibean4.setP2(mny);
       gpibean4.setP3(99);
       gpPack.list.add(gpibean4);
     }
     GLN_Page_Item_Bean gpibean5 = new GLN_Page_Item_Bean();
     gpibean5.setType(15);
     gpibean5.setContent("注：当前金砖充值比例为1:100，例如 10元可充1000金砖。");
     gpibean5.setIs_NewLine(1);
     gpPack.list.add(gpibean5);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int WEIXIN_EXCHANGE_DO(SanguoRequest req, SanguoResponse rps, Session ses) throws IOException
   {
     String spbill_create_ip = null;
     int usercid = 0;
     try {
       usercid = ses.getCid();
     } catch (Exception e) {
       e.printStackTrace();
     }
     int card_type = 0;
     try {
       card_type = req.getP3();
     } catch (Exception e2) {
       e2.printStackTrace();
     }
     if ((card_type == 88) || (card_type != 99)) {
       return 1; } int gold = req.getP1();
     int rmb = req.getP2();
     int cln_cid;
     try { cln_cid = req.getCid(); }
     catch (Exception e3)
     {
     
       cln_cid = usercid;
     }
     try {
       int billid = (int)PayDAO.insertPayForYDMM(ses.getRoleid(), rmb, 99, "", new StringBuilder(String.valueOf(usercid)).toString(), cln_cid, System.currentTimeMillis());
       if (billid > 0) {
         String randomStr = new StringBuilder().append("000000000").append(new Random().nextInt(1000000000)).toString();
         String orderid = new StringBuilder().append(String.valueOf(SanGuoUtil.SUBAREA_ID)).append("A").append(billid).append("A").append(String.valueOf(randomStr.substring(randomStr.length() - 10, randomStr.length()))).toString();
         PayDAO.updatTxid(billid, orderid);
         String nonce_str = new StringBuilder(String.valueOf(System.currentTimeMillis())).toString();
         String body = new StringBuilder().append("兑换").append(gold).append("金砖").toString();
         String out_trade_no = orderid;
         int total_fee = rmb * 100;
         try {
           spbill_create_ip = req.getUser_ip();
         } catch (Exception localException1) {
         }
         String notify_url = SanGuoUtil.weixin_callback_url;
         String sign_tmp = new StringBuilder().append("appid=wx212c255eda3db707&body=").append(body).append("&mch_id=1310494301&nonce_str=").append(nonce_str).append("&notify_url=").append(notify_url).append("&out_trade_no=").append(out_trade_no).append("&spbill_create_ip=").append(spbill_create_ip).append("&total_fee=").append(total_fee).append("&trade_type=APP&key=hytchxsgweixinpayxuzhijin201601X").toString();
         System.out.println(new StringBuilder().append("sign_tmp====").append(sign_tmp).toString());
         String sign = com.game.xiyou.MD5.MD5Encode(sign_tmp, "UTF-8").toUpperCase();
         HashMap<String, Object> hashMap = new HashMap();
         hashMap.put("appid", "wx212c255eda3db707");
         hashMap.put("body", body);
         hashMap.put("mch_id", "1310494301");
         hashMap.put("nonce_str", nonce_str);
         hashMap.put("notify_url", notify_url);
         hashMap.put("out_trade_no", out_trade_no);
         hashMap.put("spbill_create_ip", spbill_create_ip);
         hashMap.put("total_fee", new StringBuilder(String.valueOf(total_fee)).toString());
         hashMap.put("trade_type", "APP");
         hashMap.put("sign", sign);
         StringBuilder sb = new StringBuilder("<xml>");
         for (Map.Entry<String, Object> para : hashMap.entrySet()) {
           sb.append(String.format("<%s><![CDATA[%s]]></%s>", new Object[] { para.getKey(), para.getValue(), para.getKey() }));
         }
         sb.append("</xml>");
         String return_code = "";
         String result_code = "";
         String return_msg = "";
         Element rootElement = null;
         String responseStr = doPostUtf8("https://api.mch.weixin.qq.com/pay/unifiedorder", sb.toString());
         System.out.println(new StringBuilder().append("WXpay get prepayId url:https://api.mch.weixin.qq.com/pay/unifiedorder   para=").append(sb.toString()).toString());
         System.out.println(new StringBuilder().append("WXpay get prepayId result:").append(responseStr).toString());
         try {
           rootElement = DocumentHelper.parseText(responseStr).getRootElement();
           return_code = rootElement.elementText("return_code");
           return_msg = rootElement.elementText("return_msg");
           if (return_code.equals("SUCCESS"))
             result_code = rootElement.elementText("result_code");
         }
         catch (Exception e5) {
           System.out.println(new StringBuilder().append("Error YDMM WXpay get prepayId。  responseStr=").append(responseStr).toString());
           e5.printStackTrace();
         }
         if ((!return_code.equals("SUCCESS")) || (!result_code.equals("SUCCESS"))) {
           RequestProcess.sendMsgBox(rps, new StringBuilder().append("兑换金砖失败！原因：").append(return_msg).toString());
           return 1;
         }
         String prepayId = rootElement.elementText("prepay_id");
         String nonce_str2 = new StringBuilder(String.valueOf(System.currentTimeMillis())).toString();
         String time_sec = new StringBuilder(String.valueOf(System.currentTimeMillis() / 1000L)).toString();
         PayDAO.updateOrder_cardnum(billid, prepayId, "");
         RequestDirectPay.send_dPay_end_page(req, rps, ses);
         AliPay_Pack pay_pack = new AliPay_Pack();
         pay_pack.setState(3);
         pay_pack.setPay_id(prepayId);
         pay_pack.setMoney(time_sec);
         pay_pack.setCardpwd(nonce_str2);
         pay_pack.setCardtype("1310494301");
         HashMap hashMap2 = new HashMap();
         hashMap2.put("appid", "wx212c255eda3db707");
         hashMap2.put("partnerid", "1310494301");
         hashMap2.put("prepayid", prepayId);
         hashMap2.put("noncestr", nonce_str2);
         hashMap2.put("timestamp", time_sec);
         hashMap2.put("package", "Sign=WXPay");
         pay_pack.setCardno(createWeiXinAppSign(hashMap2, "hytchxsgweixinpayxuzhijin201601X"));
         rps.bufHT.put(Integer.valueOf(693), pay_pack);
       } else {
         RequestProcess.sendMsgBox(rps, "兑换金砖失败");
       }
     } catch (Exception e6) {
       e6.printStackTrace();
       RequestProcess.sendMsgBox(rps, "兑换金砖失败");
     }
     return 1;
   }
 
   public static String PayWebWeiXin(int areaid, int roleid, int rmb, String ip) throws IOException {
     String url = MTK_Logic.getSubareaInfobyID(areaid).getUrl();
     HashMap reMap = new HashMap();
     int gold = rmb * 100;
     try {
       int billid = (int)PayDAO.insertPayForYDMM(roleid, rmb, 99, "", new StringBuilder(String.valueOf(101)).toString(), 0, System.currentTimeMillis());
       if (billid > 0) {
         String randomStr = new StringBuilder().append("000000000").append(new Random().nextInt(1000000000)).toString();
         String orderid = new StringBuilder().append(String.valueOf(SanGuoUtil.SUBAREA_ID)).append("A").append(billid).append("A").append(String.valueOf(randomStr.substring(randomStr.length() - 10, randomStr.length()))).toString();
         PayDAO.updatTxid(billid, orderid);
         String nonce_str = new StringBuilder(String.valueOf(System.currentTimeMillis())).toString();
         String body = new StringBuilder().append("兑换").append(gold).append("金砖").toString();
         String out_trade_no = orderid;
         int total_fee = rmb * 100;
         String spbill_create_ip = "127.0.0.1";
         try {
           if (!ip.equals(""))
             spbill_create_ip = ip;
         }
         catch (Exception localException1) {
         }
         String notify_url = new StringBuilder().append(String.valueOf(SanGuoUtil.page_callback_url)).append("callback.jsp").toString();
         String sign_tmp = new StringBuilder().append("appid=").append(SanGuoUtil.page_app_id).append("&body=").append(body).append("&mch_id=").append(SanGuoUtil.page_mch_id).append("&nonce_str=").append(nonce_str).append("&notify_url=").append(notify_url).append("&out_trade_no=").append(out_trade_no).append("&spbill_create_ip=").append(spbill_create_ip).append("&total_fee=").append(total_fee).append("&trade_type=MWEB&key=").append(SanGuoUtil.page_app_key).toString();
         System.out.println(new StringBuilder().append("sign_tmp====").append(sign_tmp).toString());
         String sign = com.game.xiyou.MD5.MD5Encode(sign_tmp, "UTF-8").toUpperCase();
         HashMap<String, Object> hashMap = new HashMap();
         hashMap.put("appid", SanGuoUtil.page_app_id);
         hashMap.put("body", body);
         hashMap.put("mch_id", SanGuoUtil.page_mch_id);
         hashMap.put("nonce_str", nonce_str);
         hashMap.put("notify_url", notify_url);
         hashMap.put("out_trade_no", out_trade_no);
         hashMap.put("spbill_create_ip", spbill_create_ip);
         hashMap.put("total_fee", new StringBuilder(String.valueOf(total_fee)).toString());
         hashMap.put("trade_type", "MWEB");
         hashMap.put("sign", sign);
         StringBuilder sb = new StringBuilder("<xml>");
         for (Map.Entry<String, Object> para : hashMap.entrySet()) {
           sb.append(String.format("<%s><![CDATA[%s]]></%s>", new Object[] { para.getKey(), para.getValue(), para.getKey() }));
         }
         sb.append("</xml>");
         String return_code = "";
         String result_code = "";
         String return_msg = "";
         Element rootElement = null;
         String responseStr = doPostUtf8(SanGuoUtil.page_pay_url, sb.toString());
         System.out.println(new StringBuilder().append("Pagepay get prepayId url:").append(SanGuoUtil.page_pay_url).append("   para=").append(sb.toString()).toString());
         System.out.println(new StringBuilder().append("Pagepay get prepayId result:").append(responseStr).toString());
         try {
           rootElement = DocumentHelper.parseText(responseStr).getRootElement();
           return_code = rootElement.elementText("return_code");
           return_msg = rootElement.elementText("return_msg");
           if (return_code.equals("SUCCESS"))
             result_code = rootElement.elementText("result_code");
         }
         catch (Exception e2) {
           System.out.println(new StringBuilder().append("Error Pagepay get prepayId。  responseStr=").append(responseStr).toString());
           e2.printStackTrace();
         }
         if ((!return_code.equals("SUCCESS")) || (!result_code.equals("SUCCESS"))) {
           System.out.println(new StringBuilder().append(String.valueOf(roleid)).append("/result_code:").append(result_code).append("/return_msg:").append(return_msg).toString());
           reMap.put("result_code", return_code);
           reMap.put("return_msg", return_msg);
           return new StringBuilder().append(String.valueOf(return_code)).append("|").append(return_msg).toString();
         }
         reMap.put("result_code", return_code);
         reMap.put("return_msg", return_msg);
         if (rootElement.elementText("appid") != SanGuoUtil.page_app_id) {
           reMap.put("result_code", "APPID ERROR");
           return "AER";
         }if (rootElement.elementText("mch_id") != SanGuoUtil.page_mch_id) {
           reMap.put("result_code", "mch_id ERROR");
           return "MER";
         }
         reMap.put("appid", SanGuoUtil.page_app_id);
         reMap.put("mch_id", SanGuoUtil.page_mch_id);
         reMap.put("device_info", rootElement.elementText("device_info"));
         reMap.put("nonce_str", rootElement.elementText("nonce_str"));
         reMap.put("sign", rootElement.elementText("sign"));
         reMap.put("result_code", result_code);
         reMap.put("err_code", rootElement.elementText("err_code"));
         reMap.put("err_code_des", rootElement.elementText("err_code_des"));
         reMap.put("trade_type", rootElement.elementText("trade_type"));
         reMap.put("prepay_id", rootElement.elementText("prepay_id"));
         reMap.put("mweb_url", rootElement.elementText("mweb_url"));
         return rootElement.elementText("mweb_url");
       }
 
       reMap.put("result_code", "CREATE ERROR");
       return "CER";
     }
     catch (Exception e3) {
       e3.printStackTrace();
       reMap.put("result_code", "ERROR");
     }return "ERROR";
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestDirectPay_HYTC
 * JD-Core Version:    0.6.2
 */