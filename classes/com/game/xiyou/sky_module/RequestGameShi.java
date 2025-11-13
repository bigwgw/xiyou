 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.Constant;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Game_caiquan;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.db.BankDAO;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.GameLogic;
 import com.game.xiyou.logic.MTK_GameLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.Random;
 
 public class RequestGameShi
 {
   public static int send_game_shi(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if (FunctionSettingLogic.getHDStateFromMaster(140)) {
       RequestProcess.sendMsgBox(rps, "该功能暂未开放,敬请期待.");
       return 1;
     }
 
     RequestProcess.sendMsgBox(rps, "该功能暂未开放,敬请期待.");
     return 1;
   }
 
   public static int send_game_shi_n(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(2104);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("我要挑战");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(2103);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     if (type == 2)
       gpibean.setContent("您有" + TempLogic.getUserGold(ses.getRoleid()) + "金");
     else {
       gpibean.setContent("您有" + TempLogic.getUserMoney(ses.getRoleid()) + "银");
     }
 
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (type == 2) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(65);
       gpibean.setContent("挑战银");
       gpibean.setP1(1);
       gpibean.setAct_id(2104);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else if (SanGuoUtil.has_yj) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(65);
       gpibean.setContent("挑战金");
       gpibean.setAct_id(2104);
       gpibean.setP1(2);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请您选择金额");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     int bet = 0;
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setAct_id(2113);
     gpibean.setP1(type);
     if (type == 2) {
       bet = 20;
       gpibean.setContent(bet);
       gpibean.setP2(bet);
     } else {
       bet = 1000;
       gpibean.setContent(bet);
       gpibean.setP2(bet);
     }
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setAct_id(2113);
     gpibean.setP1(type);
     if (type == 2) {
       bet = 50;
       gpibean.setContent(bet);
       gpibean.setP2(bet);
     } else {
       bet = 2000;
       gpibean.setContent(bet);
       gpibean.setP2(bet);
     }
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setAct_id(2113);
     gpibean.setP1(type);
     if (type == 2) {
       bet = 100;
       gpibean.setContent(bet);
       gpibean.setP2(bet);
     } else {
       bet = 5000;
       gpibean.setContent(bet);
       gpibean.setP2(bet);
     }
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setAct_id(2113);
     gpibean.setP1(type);
     if (type == 2) {
       bet = 200;
       gpibean.setContent(bet);
       gpibean.setP2(bet);
     } else {
       bet = 10000;
       gpibean.setContent(bet);
       gpibean.setP2(bet);
     }
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setAct_id(2113);
     gpibean.setP1(type);
     if (type == 2) {
       bet = 500;
       gpibean.setContent(bet);
       gpibean.setP2(bet);
     } else {
       bet = 50000;
       gpibean.setContent(bet);
       gpibean.setP2(bet);
     }
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setAct_id(2113);
     gpibean.setP1(type);
     if (type == 2) {
       bet = 999;
       gpibean.setContent(bet);
       gpibean.setP2(bet);
     } else {
       bet = 99999;
       gpibean.setContent(bet);
       gpibean.setP2(bet);
     }
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
 
     if (type == 2)
       gpibean.setContent("如果其它友友获胜,您的投入的游戏币就要输光哦,如果您获胜,您将获得您投入游戏币的95%金,如果平局则退回挑战金砖");
     else {
       gpibean.setContent("如果其它友友获胜,您的投入的游戏币就要输光哦,如果您获胜,您将获得您投入游戏币的95%银,如果平局则退回挑战银两");
     }
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("挑战记录");
     gpibean.setAct_id(2105);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("应战记录");
     gpibean.setAct_id(2106);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赢家排行");
     gpibean.setAct_id(2108);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赚币排行");
     gpibean.setAct_id(2109);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_game_shi_sign(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
     int money = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(2104);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("我要挑战");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(2103);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     if (type == 2)
       gpibean.setContent("您有" + TempLogic.getUserGold(ses.getRoleid()) + "金");
     else {
       gpibean.setContent("您有" + TempLogic.getUserMoney(ses.getRoleid()) + "银");
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请您出招");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("石头");
     gpibean.setAct_id(2110);
     gpibean.setP1(type);
     gpibean.setP2(1);
     gpibean.setP3(money);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("剪刀");
     gpibean.setAct_id(2110);
     gpibean.setP1(type);
     gpibean.setP2(2);
     gpibean.setP3(money);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent(" 布 ");
     gpibean.setAct_id(2110);
     gpibean.setP1(type);
     gpibean.setP2(3);
     gpibean.setP3(money);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
 
     if (type == 2) {
       gpibean.setContent("如果其它友友获胜,您的投入的游戏币就要输光哦,如果您获胜,您将获得您投入游戏币的95%金,如果平局则退回挑战金砖");
     }
     else {
       gpibean.setContent("如果其它友友获胜,您的投入的游戏币就要输光哦,如果您获胜,您将获得您投入游戏币的95%银,如果平局则退回挑战银两");
     }
 
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("挑战记录");
     gpibean.setAct_id(2105);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("应战记录");
     gpibean.setAct_id(2106);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赢家排行");
     gpibean.setAct_id(2108);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赚币排行");
     gpibean.setAct_id(2109);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_game_shi_n_(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int type = req.getP1();
     int value = req.getP2();
     int bet = req.getP3();
 
     boolean flag = true;
 
     if (type == 2) {
       if (!SanGuoUtil.has_yj) {
         RequestProcess.sendMsgBox(rps, "金砖下注暂时关闭");
         return 1;
       }
       if ((SanGuoUtil.MONEY_CONTROL) && (BankDAO.getUserTodayUseGold(ses.getRoleid()) > Constant.getgoldlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您今天的金砖操作量已达到上限，无法再进行该操作.");
         return 1;
       }if ((SanGuoUtil.MONEY_CHECK) && (BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getGold() + bet > Constant.getgoldlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您的金砖携带过多,建议暂时不要继续挑战,以免被盗损失.");
         return 1;
       }
     } else if (type == 1) {
       if ((SanGuoUtil.MONEY_CONTROL) && (BankDAO.getUserTodayUseSilver(ses.getRoleid()) > Constant.getsilverlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您今天的银两操作量已达到上限，无法再进行该操作.");
         return 1;
       }if ((SanGuoUtil.MONEY_CHECK) && (BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getSilver() + bet > Constant.getsilverlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您的银两携带过多,建议暂时不要继续挑战,以免被盗损失.");
         return 1;
       }
 
     }
 
     gpPack.setPage_id(2110);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("猜拳");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(2103);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (type == 2)
     {
       if ((bet != 20) && (bet != 50) && (bet != 100) && (bet != 200) && (bet != 500) && (bet != 999)) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您好,您的金砖不够挑战,或者超出限制,请重新输入!");
         return 1;
       }
 
     }
     else if ((bet != 1000) && (bet != 2000) && (bet != 5000) && (bet != 10000) && (bet != 50000) && (bet != 99999)) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您好,您的银两不够挑战,或者超出限制,请重新输入!");
       return 1;
     }
 
     if (type == 2) {
       if ((TempLogic.getUserGold(ses.getRoleid()) < bet) || (bet < 20)) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您好,您的金砖不够挑战,或者超出限制,请重新输入!");
         return 1;
       }
     }
     else if ((TempLogic.getUserMoney(ses.getRoleid()) < bet) || (bet < 100)) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您好,您的银两不够挑战,或者超出限制,请重新输入!");
       return 1;
     }
 
     if (type == 2) {
       if ((value >= 1) && (value <= 3)) {
         MTK_GameLogic.addChallenger(ses.getRoleid(), bet, value);
         int npcNum = MTK_GameLogic.selectChallengerCount(1, bet, value, 1000);
         int allNum = MTK_GameLogic.selectChallengerCount(1, bet, value, 0);
         if (allNum > npcNum * 2) {
           Random ra = new Random();
           int randValue = ra.nextInt(3) + 1;
           MTK_GameLogic.addNpcChallenger(1000, bet, randValue);
         }
         flag = false;
         RequestProcess.sendMsgBox(rps, "您已经成功创建了对所有友友的公开挑战!请耐心等待其它友友来应战吧!");
         req.setP1(type);
         send_game_shi_n(req, rps, ses);
       } else {
         flag = false;
         RequestProcess.sendMsgBox(rps, "请您正确出招!");
       }
 
     }
     else if ((value >= 1) && (value <= 3)) {
       GameLogic.addChallenger(ses.getRoleid(), bet, value);
       int npcNum = MTK_GameLogic.selectChallengerCount(0, bet, value, 1000);
       int allNum = MTK_GameLogic.selectChallengerCount(0, bet, value, 0);
       if (allNum > npcNum * 2) {
         Random ra = new Random();
         int randValue = ra.nextInt(3) + 1;
         GameLogic.addNpcChallenger(1000, bet, randValue);
       }
       flag = false;
       RequestProcess.sendMsgBox(rps, "您已经成功创建了对所有友友的公开挑战!请耐心等待其它友友来应战吧!");
       req.setP1(type);
       send_game_shi_n(req, rps, ses);
     } else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "请您正确出招!");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_game_shi_d(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int id = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(2107);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("猜拳");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(2103);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Game_caiquan challenger = GameLogic.getChallengerInfo(id);
     int bet = challenger.getBet();
     if (challenger.getType() == 1) {
       if ((SanGuoUtil.MONEY_CONTROL) && (BankDAO.getUserTodayUseGold(ses.getRoleid()) > Constant.getgoldlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您今天的金砖操作量已达到上限，无法再进行该操作.");
         return 1;
       }if ((SanGuoUtil.MONEY_CHECK) && (BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getGold() + bet > Constant.getgoldlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您的金砖携带过多,建议暂时不要继续猜拳,以免被盗损失.");
         return 1;
       }
     } else {
       if ((SanGuoUtil.MONEY_CONTROL) && (BankDAO.getUserTodayUseSilver(ses.getRoleid()) > Constant.getsilverlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您今天的银两操作量已达到上限，无法再进行该操作.");
         return 1;
       }if ((SanGuoUtil.MONEY_CHECK) && (BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getSilver() + bet > Constant.getsilverlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您的银两携带过多,建议暂时不要继续猜拳,以免被盗损失.");
         return 1;
       }
     }
 
     int gold = TempLogic.getUserGold(ses.getRoleid());
     int money;
     int money;
     if (challenger.getType() == 1)
       money = TempLogic.getUserGold(ses.getRoleid());
     else {
       money = TempLogic.getUserMoney(ses.getRoleid());
     }
 
     Game_caiquan answer = GameLogic.getAnswerCount(ses.getRoleid());
     if (answer.getCount() > 10) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您好,您参加公开应战次数已经到10次了,您需要自己亲自向其它友友");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("挑战");
       gpibean.setAct_id(2104);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("一个,才可以继续应战别人的!");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     } else if (challenger.getState() != 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("对不起,您晚了一步,这场挑战已结束!赶快再去");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("抢一个");
       gpibean.setAct_id(2103);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("来玩吧!");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     } else if (money < bet) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您的游戏币不足,对不起!不够玩这个挑战!赶快再去");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("抢一个");
       gpibean.setAct_id(2103);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("投入小点的来玩吧!");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else if (ses.getRoleid() == challenger.getUser_id()) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您不能跟自己发布的挑战进行比赛!赶快再去");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("抢一个");
       gpibean.setAct_id(2103);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("来玩吧!");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       if (challenger.getType() == 1)
         gpibean.setContent("您目前共有" + gold + "金");
       else {
         gpibean.setContent("您目前共有" + money + "银");
       }
 
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("这是一场未知的的挑战");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       if (challenger.getType() == 1)
         gpibean.setContent("投入的游戏币是" + challenger.getBet() + "金");
       else {
         gpibean.setContent("投入的游戏币是" + challenger.getBet() + "银");
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请您出招");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("石头");
       gpibean.setP1(id);
       gpibean.setP2(challenger.getType());
       gpibean.setP3(1);
       gpibean.setAct_id(2111);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("剪刀");
       gpibean.setP1(id);
       gpibean.setP2(challenger.getType());
       gpibean.setP3(2);
       gpibean.setAct_id(2111);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent(" 布 ");
       gpibean.setP1(id);
       gpibean.setP2(challenger.getType());
       gpibean.setP3(3);
       gpibean.setAct_id(2111);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("如果赢得挑战,您将获得挑战人投入游戏币95%的金币!如果双方平手则退回金币");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("挑战记录");
     gpibean.setAct_id(2105);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("应战记录");
     gpibean.setAct_id(2106);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赢家排行");
     gpibean.setAct_id(2108);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赚币排行");
     gpibean.setAct_id(2109);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static synchronized int send_game_shi_d_1(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(2111);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("猜拳");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(2103);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int id = req.getP1();
 
     int value = req.getP3();
     if ((value < 1) || (value > 3)) {
       RequestProcess.sendMsgBox(rps, "您的ID已加入黑名单,请正常游戏.如有下次将直接封号!");
       send_game_shi(req, rps, ses);
       return 1;
     }
 
     if (id == 0) {
       send_game_shi(req, rps, ses);
       return 1;
     }
 
     Game_caiquan challenger = GameLogic.getChallengerInfo(id);
 
     int c_value = challenger.getValue();
     int money;
     int money;
     if (challenger.getType() == 1)
       money = TempLogic.getUserGold(ses.getRoleid());
     else {
       money = TempLogic.getUserMoney(ses.getRoleid());
     }
 
     if (money < challenger.getBet())
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您的游戏币不足,对不起!不够玩这个挑战!赶快再去抢一个投入游戏币小点的来玩吧!");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("抢一个");
       gpibean.setAct_id(2103);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (challenger.getState() != 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您好,这个挑战已经被其它友友抢走了,赶快再去抢一个来玩吧");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("抢一个");
       gpibean.setAct_id(2103);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       if (challenger.getValue() == 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(28);
         gpibean.setContent("对方出的是[石头]");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (challenger.getValue() == 2) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(28);
         if ((req.getCln_ver() != null) && (Integer.valueOf(req.getCln_ver()).intValue() <= 130))
           gpibean.setContent("对方出的是[剪子]");
         else {
           gpibean.setContent("对方出的是[剪刀]");
         }
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (challenger.getValue() == 3) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(28);
         gpibean.setContent("对方出的是[布]");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       if (challenger.getType() == 1)
         gpibean.setContent("投入的游戏币是" + challenger.getBet() + "金");
       else {
         gpibean.setContent("投入的游戏币是" + challenger.getBet() + "银");
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (value == 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(28);
         gpibean.setContent("您出的是[石头]");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (value == 2) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(28);
         if ((req.getCln_ver() != null) && (Integer.valueOf(req.getCln_ver()).intValue() <= 130))
           gpibean.setContent("您出的是[剪子]");
         else {
           gpibean.setContent("您出的是[剪刀]");
         }
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (value == 3) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(28);
         gpibean.setContent("您出的是[布]");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int state = 0;
       int bonus = 0;
       if ((value == 1) || (value == 2) || (value == 3)) {
         if ((value - c_value == 1) || (c_value - value == 2))
           state = 1;
         if ((c_value - value == 1) || (c_value + 2 == value))
           state = 2;
         if (c_value == value)
           state = 3;
         if (FunctionSettingLogic.getHDStateFromMaster(141))
           bonus = challenger.getBet();
         else {
           bonus = challenger.getBet() * 95 / 100;
         }
       }
       if (state == 2)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         if (challenger.getType() == 1)
           gpibean.setContent("恭喜您,您赢了," + bonus + "金是您的了.再去应战吧");
         else {
           gpibean.setContent("恭喜您,您赢了," + bonus + "银是您的了.再去应战吧");
         }
 
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("应战");
         gpibean.setAct_id(2103);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (state == 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("很遗憾,您输了!加油,再去挑战一个,赢回来吧");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("挑战");
         gpibean.setAct_id(2103);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (state == 3) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("双方平局了!再去挑战一个来玩吧");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("挑战");
         gpibean.setAct_id(2103);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (challenger.getType() == 1)
         MTK_GameLogic.AnswerChallenger(challenger.getUser_id(), ses.getRoleid(), state, challenger.getBet(), bonus, challenger.getId(), c_value, value);
       else {
         GameLogic.AnswerChallenger(challenger.getUser_id(), ses.getRoleid(), state, challenger.getBet(), bonus, challenger.getId(), c_value, value);
       }
 
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("挑战记录");
     gpibean.setAct_id(2105);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("应战记录");
     gpibean.setAct_id(2106);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赢家排行");
     gpibean.setAct_id(2108);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赚币排行");
     gpibean.setAct_id(2109);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_game_shi_h1(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int pageid = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(2105);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("挑战记录");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(2103);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = new ArrayList();
     list = GameLogic.getMyChallengerItem(ses.getRoleid());
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("【我的历史挑战记录】");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     int state = 0;
 
     int N = 0;
     if (list.size() % 100 > 0)
     {
       N = list.size() / 100;
       N++;
     } else {
       N = list.size() / 100;
     }
 
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(2105);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
 
     if ((list == null) || (list.size() == 0))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您还没有挑战过...");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++) {
         Game_caiquan bean = (Game_caiquan)list.get(i);
         state = bean.getState();
         if ((bean.getState() == 0) || (bean.getState() == 5)) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getId());
           gpibean.setP1(bean.getId());
           gpibean.setAct_id(2112);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("尚未有人接战!");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else
         {
           if (bean.getState() == 1)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("第");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getId());
             gpibean.setP1(bean.getId());
             gpibean.setAct_id(2112);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
             if (bean.getType() == 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("局" + bean.getName() + "接受了您的挑战,您获胜,赚了" + bean.getBet() * 95 / 100 + "金");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("局" + bean.getName() + "接受了您的挑战,您获胜,赚了" + bean.getBet() * 95 / 100 + "银");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
 
           }
 
           if (bean.getState() == 2) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("第");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getId());
             gpibean.setP1(bean.getId());
             gpibean.setAct_id(2112);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             if (bean.getType() == 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("局" + bean.getName() + "接受了您的挑战,您失败,赔了" + bean.getBet() + "金");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("局" + bean.getName() + "接受了您的挑战,您失败,赔了" + bean.getBet() + "银");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
 
           }
 
           if (bean.getState() == 3) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("第");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getId());
             gpibean.setP1(bean.getId());
             gpibean.setAct_id(2112);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("局" + bean.getName() + "接受了您的挑战,平局");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
           if (bean.getState() == 4) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("对方拒绝了挑战");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
       }
 
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("挑战记录");
     gpibean.setAct_id(2105);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("应战记录");
     gpibean.setAct_id(2106);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赢家排行");
     gpibean.setAct_id(2108);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赚币排行");
     gpibean.setAct_id(2109);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_game_shi_h2(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int pageid = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(2106);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("应战记录");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(2103);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = new ArrayList();
     list = GameLogic.getMyAnswerItem(ses.getRoleid());
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("【我的历史应战记录】");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     int N = 0;
     if (list.size() % 100 > 0)
     {
       N = list.size() / 100;
       N++;
     } else {
       N = list.size() / 100;
     }
 
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(2106);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
     if (list.size() == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您还没有挑战过...");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++) {
         Game_caiquan bean = (Game_caiquan)list.get(i);
 
         if (bean.getState() == 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("第");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getId());
           gpibean.setP1(bean.getId());
           gpibean.setAct_id(2112);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           if (bean.getType() == 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("局您应战了" + bean.getName() + "失败,您输了" + bean.getBet() + "金");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("局您应战了" + bean.getName() + "失败,您输了" + bean.getBet() + "银");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
         }
 
         if (bean.getState() == 2) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("第");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getId());
           gpibean.setP1(bean.getId());
           gpibean.setAct_id(2112);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           if (bean.getType() == 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("局您应战了" + bean.getName() + "胜利,您赚了" + bean.getBet() * 95 / 100 + "金");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("局您应战了" + bean.getName() + "胜利,您赚了" + bean.getBet() * 95 / 100 + "银");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
         }
 
         if (bean.getState() == 3) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("第");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getId());
           gpibean.setP1(bean.getId());
           gpibean.setAct_id(2112);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("局您应战了" + bean.getName() + "平局!");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
         if (bean.getState() == 4) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您拒绝了挑战!");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
 
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("挑战记录");
     gpibean.setAct_id(2105);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("应战记录");
     gpibean.setAct_id(2106);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赢家排行");
     gpibean.setAct_id(2108);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赚币排行");
     gpibean.setAct_id(2109);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_game_shi_p1(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(2108);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("赢家排行");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(2103);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = new ArrayList();
     list = GameLogic.getWinUserItem();
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("排行榜按照净胜局数排列,比如赢10局输5局,则净胜5局");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     int N = 0;
     if (list.size() % 100 > 0)
     {
       N = list.size() / 100;
       N++;
     } else {
       N = list.size() / 100;
     }
 
     int pageid = req.getP5();
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(2108);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
     if (list.size() == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("目前还没有玩家胜利");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++) {
         Game_caiquan bean = (Game_caiquan)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setAct_id(780);
         gpibean.setP1(bean.getUser_id());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(" + bean.getUser_id() + ")净胜" + bean.getWintime() + "局");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("挑战记录");
     gpibean.setAct_id(2105);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("应战记录");
     gpibean.setAct_id(2106);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赢家排行");
     gpibean.setAct_id(2108);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赚币排行");
     gpibean.setAct_id(2109);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_game_shi_p2(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(2109);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("赚钱排行");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(2103);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = new ArrayList();
     list = GameLogic.getFundUserItem();
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("每周刷新清零");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     int N = 0;
     if (list.size() % 100 > 0)
     {
       N = list.size() / 100;
       N++;
     } else {
       N = list.size() / 100;
     }
 
     int pageid = req.getP5();
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(2108);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
     if (list.size() == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("目前还没有玩家赢钱");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++) {
         Game_caiquan bean = (Game_caiquan)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setAct_id(780);
         gpibean.setP1(bean.getUser_id());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(" + bean.getUser_id() + ")净胜" + bean.getWintime() + "局");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("挑战记录");
     gpibean.setAct_id(2105);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("应战记录");
     gpibean.setAct_id(2106);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赢家排行");
     gpibean.setAct_id(2108);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赚币排行");
     gpibean.setAct_id(2109);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_game_shi_n1(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int id = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(2112);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("猜拳");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(2103);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Game_caiquan bean = GameLogic.getChallengerInfo(id);
     String state = "";
     String value = "";
     if (bean.getState() == 1)
       state = "获胜";
     else if (bean.getState() == 2)
       state = "失败";
     else if (bean.getState() == 3) {
       state = "平局";
     }
     if (bean.getValue() == 1) {
       value = "[石头]";
     } else if (bean.getValue() == 2) {
       value = "[剪刀]";
       if ((req.getCln_ver() != null) && (Integer.valueOf(req.getCln_ver()).intValue() <= 130))
         value = "[剪子]";
     }
     else if (bean.getValue() == 3) {
       value = "[布]";
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     if (SanGuoUtil.has_yj)
       gpibean.setContent("您目前有" + TempLogic.getUserMoney(ses.getRoleid()) + "银" + TempLogic.getUserGold(ses.getRoleid()) + "金");
     else {
       gpibean.setContent("您目前有" + TempLogic.getUserMoney(ses.getRoleid()) + "银");
     }
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("应战编号:" + id);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("挑战人:" + bean.getName());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("应战类型:公开应战!");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("挑战发起时间" + bean.getTime());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     if (bean.getType() == 1)
       gpibean.setContent("投入的游戏币是:" + bean.getBet() + "金");
     else {
       gpibean.setContent("投入的游戏币是:" + bean.getBet() + "银");
     }
 
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("状态:" + state);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if ((bean.getState() > 0) && (bean.getState() <= 3)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(28);
       gpibean.setContent("挑战方出的是" + value);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("挑战记录");
     gpibean.setAct_id(2105);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("应战记录");
     gpibean.setAct_id(2106);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赢家排行");
     gpibean.setAct_id(2108);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("赚币排行");
     gpibean.setAct_id(2109);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestGameShi
 * JD-Core Version:    0.6.2
 */