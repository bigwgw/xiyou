 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.Constant;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.IDCardBean;
 import com.game.xiyou.bean.PhoneValidation;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.BankDAO;
 import com.game.xiyou.hd.Activity127;
 import com.game.xiyou.hd.HD;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.IDCardLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.pay.PayDAO;
 import com.game.xiyou.sky_module.pack.AppleStorePay_pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.sjgo5.forum.bean.UserBean;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.Hashtable;
 
 public class RequestDirectPay
 {
   public static Object flow = new Object();
 
   public static String IOSPAY_TIME_WAIT = "ios_pay_38_time";
   public static final long IOSPAY_TIME_OUT = 30000L;
 
   public static int send_dPay_end_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(3001);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("购买金砖");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC")))
       gpPack.setRtn_act_id(1198);
     else {
       gpPack.setRtn_act_id(1120);
     }
 
     gpPack.setRtn_p1(3);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您的充值信息已提交,正在处理中请耐心等待.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("您可以继续游戏,充值成功后会自动为您增加金砖并同时在系统消息中提醒您查看.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (req.getP3() == 88) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("第一次使用支付宝的玩家需要安装支付宝插件,如果您需要充值,请安装支付宝插件成功后点击右下角返回再次选择支付宝选项和金额。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_dPay_sel_ch(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if ((SanGuoUtil.getMerId() == 7) && (FunctionSettingLogic.getHDStateFromMaster(136)) && (req.getSg_userid() > 6582888L)) {
       int sg_userid = RoleLogic.getMerchantUserByRoleid(ses.getRoleid());
       IDCardBean idcard = IDCardLogic.getIDCardBeanByUserid(sg_userid);
       if (idcard == null) {
         RequestIDCard.send_idcard_page(req, rps, ses);
         return 1;
       }
     }
 
     if (req.getCid() == 555) {
       RequestProcess.sendMsgBox(rps, "50级后开放");
       return 1;
     }
     if (req.getCid() == 356) {
       RequestProcess.sendMsgBox(rps, "操作失败");
       return 1;
     }
     if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC")) && (!SanGuoUtil.showPay(ses.getUserBean().getMerchant_user(), User.getLvl(ses.getRoleid())))) {
       req.setP1(0);
       req.setP2(0);
       req.setP1(0);
       req.setP2(0);
       req.setP2(0);
       RequestProcess.send_user_status1(req, rps, ses);
       return 1;
     }
     if ((SanGuoUtil.MONEY_CONTROL) && (BankDAO.getUserTodayUseGold(ses.getRoleid()) > Constant.getgoldlimit(ses.getRoleid()))) {
       RequestProcess.sendMsgBox(rps, "您今天的金砖操作量已达到上限，无法再获取金砖.");
       return 1;
     }if ((SanGuoUtil.MONEY_CHECK) && (BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getGold() > Constant.getgoldlimit(ses.getRoleid()))) {
       RequestProcess.sendMsgBox(rps, "您的金砖携带过多,建议暂时不要继续(充值/交易),以免被盗损失.");
       return 1;
     }
     if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC"))) {
       if ((req.getCid() == ses.getCid()) || (req.getCid() == 357) || (req.getCid() == 907) || (req.getCid() == 917) || (req.getCid() == 927) || (req.getCid() == 937))
       {
         if (req.getCid() == 919)
           RequestDirectPay_HYTC.send_egame_pay_choose_pay_money(req, rps, ses);
         else if (req.getCid() == 905) {
           RequestDirectPay_HYTC.send_yd_pay_mode(req, rps, ses);
         }
         else if ((req.getCid() == 357) || (req.getCid() == 907) || (req.getCid() == 917) || (req.getCid() == 927) || (req.getCid() == 937))
           RequestDirectPay_HYTC.send_yidong_mm_pay_choose_money_page(req, rps, ses);
         else if (req.getCid() == 366)
           RequestDirectPay_HYTC.send_new_360_pay_page(req, rps, ses);
         else if (req.getCid() == 356)
           RequestDirectPay_HYTC.send_new_360_pay_page(req, rps, ses);
         else if (req.getCid() == 908) {
           RequestDirectPay_HYTC.send_mumayi_pay_page(req, rps, ses);
         }
         else
         {
           RequestDirectPay_HYTC.send_CID_charging_mode(req, rps, ses);
         }
       }
       else RequestDirectPay_HYTC.send_CID_charging_mode(req, rps, ses);
 
       return 1;
     }
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(3001);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("获取金砖");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int g_count = TempLogic.getUserGold(ses.getRoleid());
     String now_g = "\t" + g_count + "金砖";
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您现在拥有:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent(now_g);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请选择支付方式:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("神州行卡充值 ");
     gpibean.setAct_id(3011);
     gpibean.setP1(10);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("K币兑换    ");
     gpibean.setAct_id(3000);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("联通卡充值  ");
     gpibean.setAct_id(3011);
     gpibean.setP1(15);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (SanGuoUtil.CARD_PAY_MPK)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("冒泡卡(新)  ");
       gpibean.setAct_id(3012);
       gpibean.setP1(10);
       gpibean.setP2(34);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("盛大卡充值  ");
     gpibean.setAct_id(3011);
     gpibean.setP1(11);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setContent("拥有金砖后您可以购买各种宝物,享受离恨天自动修炼,挖宝等功能,使您在西游的世界中尽情驰骋");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_dPay_11(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int card_type = req.getP1();
 
     gpPack.setPage_id(3011);
 
     gpPack.setPage_type(1);
 
     if (card_type == 10) {
       gpPack.setTitle("神州行卡充值");
     }
     else if (card_type == 14) {
       gpPack.setTitle("QQ卡充值");
     }
     else if (card_type == 11) {
       gpPack.setTitle("盛大卡充值");
     }
     else if (card_type == 15) {
       gpPack.setTitle("联通卡充值");
     }
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1120);
 
     gpPack.setRtn_p1(3);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请选择面值:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     int gold_cunt = 0;
     if (card_type == 10) {
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 10000)[0];
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("100元卡得" + gold_cunt + "金砖");
       gpibean.setAct_id(3012);
       gpibean.setP1(100);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 5000)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("50元卡得" + gold_cunt + "金砖  ");
       gpibean.setAct_id(3012);
       gpibean.setP1(50);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 3000)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("30元卡得" + gold_cunt + "金砖  ");
       gpibean.setAct_id(3012);
       gpibean.setP1(30);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (card_type == 14)
     {
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 10000)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("100元卡得" + gold_cunt + "金砖");
       gpibean.setAct_id(3012);
       gpibean.setP1(100);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 6000)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("60元卡得" + gold_cunt + "金砖  ");
       gpibean.setAct_id(3012);
       gpibean.setP1(60);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 3000)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("30元卡得" + gold_cunt + "金砖  ");
       gpibean.setAct_id(3012);
       gpibean.setP1(30);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 2000)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("20元卡得" + gold_cunt + "金砖  ");
       gpibean.setAct_id(3012);
       gpibean.setP1(20);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 1500)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("15元卡得" + gold_cunt + "金砖  ");
       gpibean.setAct_id(3012);
       gpibean.setP1(15);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 1000)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("10元卡得" + gold_cunt + "金砖  ");
       gpibean.setAct_id(3012);
       gpibean.setP1(10);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 500)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("5元卡得" + gold_cunt + "金砖    ");
       gpibean.setAct_id(3012);
       gpibean.setP1(5);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (card_type == 11)
     {
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 10000)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("100元卡得" + gold_cunt + "金砖");
       gpibean.setAct_id(3012);
       gpibean.setP1(100);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 5000)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("50元卡得" + gold_cunt + "金砖  ");
       gpibean.setAct_id(3012);
       gpibean.setP1(50);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 4500)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("45元卡得" + gold_cunt + "金砖  ");
       gpibean.setAct_id(3012);
       gpibean.setP1(45);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 3000)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("30元卡得" + gold_cunt + "金砖  ");
       gpibean.setAct_id(3012);
       gpibean.setP1(30);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 1000)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("10元卡得" + gold_cunt + "金砖  ");
       gpibean.setAct_id(3012);
       gpibean.setP1(10);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 500)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("5元卡得" + gold_cunt + "金砖    ");
       gpibean.setAct_id(3012);
       gpibean.setP1(5);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (card_type == 12) {
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 10000)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("100元卡得" + gold_cunt + "金砖");
       gpibean.setAct_id(3012);
       gpibean.setP1(100);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 6000)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("60元卡得" + gold_cunt + "金砖  ");
       gpibean.setAct_id(3012);
       gpibean.setP1(60);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 5000)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("50元卡得" + gold_cunt + "金砖  ");
       gpibean.setAct_id(3012);
       gpibean.setP1(50);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 3000)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("30元卡得" + gold_cunt + "金砖  ");
       gpibean.setAct_id(3012);
       gpibean.setP1(30);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 2000)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("20元卡得" + gold_cunt + "金砖  ");
       gpibean.setAct_id(3012);
       gpibean.setP1(20);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 1000)[0];
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("10元卡得" + gold_cunt + "金砖  ");
       gpibean.setAct_id(3012);
       gpibean.setP1(10);
       gpibean.setP2(card_type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else if (card_type != 13)
     {
       if (card_type == 15)
       {
         gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 10000)[0];
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("100元卡得" + gold_cunt + "金砖");
         gpibean.setAct_id(3012);
         gpibean.setP1(100);
         gpibean.setP2(card_type);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 5000)[0];
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("50元卡得" + gold_cunt + "金砖  ");
         gpibean.setAct_id(3012);
         gpibean.setP1(50);
         gpibean.setP2(card_type);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gold_cunt = com.game.xiyou.mtk.logic.MTK_Logic.getCard_info(card_type, 3000)[0];
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("30元卡得" + gold_cunt + "金砖  ");
         gpibean.setAct_id(3012);
         gpibean.setP1(30);
         gpibean.setP2(card_type);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (card_type == 10) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("支持中国移动手机充值卡(全国卡，浙江、辽宁、江苏、福建地方卡).");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(12);
       gpibean.setContent("警示:如果卡面值不对,会造成支付失败,且该充值卡作废!");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(" ");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (card_type == 14) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("支持腾讯公司发行的卡号8位或者9位的QQ卡.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(12);
       gpibean.setContent("警示:如果卡面值不对,会造成支付失败,且该充值卡作废!");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (card_type == 11) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("支持卡号以CS、S、CA、CSB开头的'盛大互动娱乐',卡号为15位,不支持卡号以数字开头的旧卡.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (card_type == 12) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("支持卡号长度为16位且卡号前两位是01或02的纯数字征途卡");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent(" ");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (card_type == 13) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("神州行");
       gpibean.setAct_id(3011);
       gpibean.setP1(10);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("联通卡");
       gpibean.setAct_id(3011);
       gpibean.setP1(15);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (card_type == 10) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("联通卡");
       gpibean.setAct_id(3011);
       gpibean.setP1(15);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (card_type == 11) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("神州行");
       gpibean.setAct_id(3011);
       gpibean.setP1(10);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (card_type == 14) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("神州行");
       gpibean.setAct_id(3011);
       gpibean.setP1(10);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("盛大卡");
       gpibean.setAct_id(3011);
       gpibean.setP1(11);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else if (card_type == 12) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("神州行");
       gpibean.setAct_id(3011);
       gpibean.setP1(10);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("盛大卡");
       gpibean.setAct_id(3011);
       gpibean.setP1(11);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else if (card_type == 13) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("神州行");
       gpibean.setAct_id(3011);
       gpibean.setP1(10);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("联通卡");
       gpibean.setAct_id(3011);
       gpibean.setP1(15);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else if (card_type == 15) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("神州行");
       gpibean.setAct_id(3011);
       gpibean.setP1(10);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("盛大卡");
       gpibean.setAct_id(3011);
       gpibean.setP1(11);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_dPay_input_Card_id(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int count = req.getP1();
 
     int card_type = req.getP2();
 
     if ((SanGuoUtil.MONEY_CONTROL) && (BankDAO.getUserTodayUseGold(ses.getRoleid()) > Constant.getgoldlimit(ses.getRoleid()))) {
       RequestProcess.sendMsgBox(rps, "您今天的金砖操作量已达到上限，无法再进行该操作.");
       return 1;
     }if ((SanGuoUtil.MONEY_CHECK) && (BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getGold() + count * 100 > Constant.getgoldlimit(ses.getRoleid()))) {
       RequestProcess.sendMsgBox(rps, "您的金砖携带过多,建议暂时不要继续(充值/交易),以免被盗损失.");
       return 1;
     }
 
     gpPack.setPage_id(3012);
 
     gpPack.setPage_type(1);
 
     if (card_type == 10) {
       gpPack.setTitle("神州行卡充值");
     }
     else if (card_type == 14) {
       gpPack.setTitle("QQ卡充值");
     }
     else if (card_type == 11) {
       gpPack.setTitle("盛大卡充值");
     }
     else if (card_type == 34)
     {
       gpPack.setTitle("冒泡卡充值");
     }
     else if (card_type == 15) {
       gpPack.setTitle("联通卡充值");
     }
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_p1(card_type);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (card_type == 34)
     {
       gpPack.setRtn_act_id(1120);
       gpPack.setRtn_p1(3);
     }
     else
     {
       gpPack.setRtn_act_id(3011);
     }
 
     if (card_type == 34)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("【冒泡卡】每元可充值100金砖");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(12);
       gpibean.setContent("卡面值：" + count + "元");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请输入卡序号:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     if (card_type == 11)
       gpibean.setType(30);
     else {
       gpibean.setType(35);
     }
     gpibean.setContent("");
     gpibean.setP1(21);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请输入卡密码:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("");
     gpibean.setP1(21);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent(" 确定 ");
     gpibean.setAct_id(661);
     gpibean.setP1(card_type);
     gpibean.setP2(count);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(" ");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (card_type == 10) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("支持中国移动手机充值卡(全国卡，浙江、辽宁、江苏、福建地方卡).");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(12);
       gpibean.setContent("警示:如果卡面值不对,会造成支付失败,且该充值卡作废!");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (card_type == 14) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("支持腾讯公司发行的卡号8位或者9位的QQ卡.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(12);
       gpibean.setContent("警示:如果卡面值不对,会造成支付失败,且该充值卡作废!");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (card_type == 11) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("支持卡号以CS、S、CA、CSB开头的'盛大互动娱乐',卡号为15位,不支持卡号以数字开头的旧卡.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (card_type == 12) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("支持卡号长度为16位且卡号前两位是01或02的纯数字征途卡");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (card_type == 34) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("使用'冒泡一卡通'充值,操作更方便,到账更及时.全国网吧有售,详情见官方论坛,客服电话:010-59059099");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int flow_back_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
     int p_type = req.getP2();
 
     int cln_cid = ses.getCid();
 
     req.setP1(0);
     req.setP2(0);
 
     String edit = null;
     try {
       edit = req.getP_str1().trim();
     }
     catch (Exception localException)
     {
     }
 
     gpPack.setPage_id(6350);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("汉风游戏流量回馈");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (!FunctionSettingLogic.getHDStateFromMaster(127)) {
       RequestProcess.sendMsgBox(rps, "暂无充值流量可领（请忽略收到的系统消息）！");
       return 1;
     }
 
     if (type > 0) {
       Activity127 act = new Activity127();
       act.setCln_cid(cln_cid);
       act.setEdit(edit);
       act.setRoleid(ses.getRoleid());
       act.setSg_userid(req.getSg_userid());
       act.setType(type);
       RequestProcess.sendMsgBox(rps, act.getPrize());
       req.setP2(p_type);
       return flow_back_info(req, rps, ses);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("活动内容:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("   当月25日前游戏内累计充值达到300元者，送手机流量券，移动150M，联通150M,赶快领取哟");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     int p_count = PayDAO.getRolePayMonthPrizeCount(ses.getRoleid(), 7);
     if ((p_count < 0) || (p_count >= 1)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您已经成功申请,下月1日开始7日内流量赠送到位，会有短信通知，请耐心等候喔~");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       String number = "";
       String phone = "";
 
       PhoneValidation pv = (PhoneValidation)HD.validations.get(Integer.valueOf(ses.getRoleid()));
       if (pv != null) {
         phone = pv.getPhone();
         number = pv.getNumber();
       }
 
       if (number.equals("")) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("请选择手机卡类型:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("移动手机");
         if (p_type != 1) {
           gpibean.setType(62);
           gpibean.setAct_id(6350);
           gpibean.setP2(1);
         }
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("联通手机");
         if (p_type != 2) {
           gpibean.setType(62);
           gpibean.setAct_id(6350);
           gpibean.setP2(2);
         }
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
       }
 
       if ((p_type > 0) || (pv != null))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("联通手机号:");
         if (p_type == 1) {
           gpibean.setContent("移动手机号:");
         }
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (!phone.equals("")) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(phone);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(35);
           gpibean.setContent("");
           gpibean.setP1(12);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("验证码:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(35);
         gpibean.setContent("");
         gpibean.setP1(11);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         if (!number.equals("")) {
           long a = 180L - (System.currentTimeMillis() - pv.getSave_time()) / 1000L;
           long min = a / 60L;
           long s = a - min * 60L;
           String str = "";
           if (min > 0L) {
             str = min + "分";
           }
           if ((min > 0L) || (s > 0L)) {
             str = str + (s >= 10L ? Long.valueOf(s) : new StringBuilder("0").append(s).toString()) + "秒后";
           }
 
           if ((!str.equals("")) && (pv.getActId() != 127)) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("请" + str + "获取验证码");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("已发送");
             gpibean.setIs_NewLine(2);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("如果3分钟内没有收到校验短信，您可以重新填写手机号和获取验证码,此服务免费");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             if (System.currentTimeMillis() - pv.getSave_time() > 180000L) {
               HD.validations.remove(Integer.valueOf(ses.getRoleid()));
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(57);
               gpibean.setContent("重新填写手机号");
               gpibean.setAct_id(6350);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(str + "重新获取验证码");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
 
           }
 
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("获取验证码");
           gpibean.setAct_id(6350);
           gpibean.setP1(1);
           gpibean.setP2(p_type);
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("提交");
         gpibean.setAct_id(6350);
         gpibean.setP1(2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("注:玩家满足条件即会收到流量赠送，申请使用的玩家，自下月1日开始7日内流量赠送到位，会有短信通知。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static GLN_Page_Item_Bean addItemBean(int type, String content, int is_newLine) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(type);
     gpibean.setContent(content);
     gpibean.setIs_NewLine(is_newLine);
     return gpibean;
   }
 
   public static int send_apple_store(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if (req.getCid() == 999) {
       RequestProcess.sendMsgBox(rps, "请升级最新版的客户端");
       return 1;
     }
     int p1 = req.getP1();
     if (p1 == 1) {
       RequestProcess.sendCancelQRTN(rps);
       return 1;
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(8010);
 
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
 
     int g_count = TempLogic.getUserGold(ses.getRoleid());
     String now_g = "\t" + g_count + "金砖";
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您现在拥有:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent(now_g);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     SanGuoUtil.getRan(1000);
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("刷新");
     gpibean.setAct_id(8010);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("退出");
     gpibean.setAct_id(8010);
     gpibean.setP1(1);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("充值金砖将在两分钟之内到账，您可以继续游戏,充值成功后会自动为您增加金砖并同时在系统消息中提醒您查看.如果长时间没有到账，请联系客服");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("请选择您要购买的道具:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.100金砖   6.00元      ");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("购买");
     gpibean.setAct_id(3008);
     gpibean.setP1(1);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.300金砖   12.00元    ");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("购买");
     gpibean.setAct_id(3008);
     gpibean.setP1(2);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("3.800金砖   25.00元    ");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("购买");
     gpibean.setAct_id(3008);
     gpibean.setP1(3);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("4.2500金砖   60.00元    ");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("购买");
     gpibean.setAct_id(3008);
     gpibean.setP1(4);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("5.6000金砖   98.00元  ");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("购买");
     gpibean.setAct_id(3008);
     gpibean.setP1(5);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_apple_store_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if (req.getCid() == 999) {
       RequestProcess.sendMsgBox(rps, "请升级最新版的客户端");
       return 1;
     }
     int type = req.getP1();
 
     if (ses.getAttribute(IOSPAY_TIME_WAIT) != null)
     {
       Long l = (Long)ses.getAttribute(IOSPAY_TIME_WAIT);
       if (System.currentTimeMillis() - l.longValue() < 30000L)
       {
         return RequestProcess.sendMsgBox(rps, "兑换正在处理中，请稍候...");
       }
 
       ses.removeAttribute(IOSPAY_TIME_WAIT);
     }
 
     AppleStorePay_pack asPack = new AppleStorePay_pack();
 
     String ssid_key = "xyol_";
 
     switch (type) {
     case 1:
       asPack.setSsid(ssid_key + "100_01");
       break;
     case 2:
       asPack.setSsid(ssid_key + "300_02");
       break;
     case 3:
       asPack.setSsid(ssid_key + "800_03");
       break;
     case 4:
       asPack.setSsid(ssid_key + "2500_04");
       break;
     case 5:
       asPack.setSsid(ssid_key + "6000_05");
     }
 
     ses.setAttribute(IOSPAY_TIME_WAIT, new Long(System.currentTimeMillis()));
     rps.bufHT.put(Integer.valueOf(3009), asPack);
 
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestDirectPay
 * JD-Core Version:    0.6.2
 */