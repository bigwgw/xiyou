 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.GameDaXiaoRcd;
 import com.game.xiyou.bean.GameDaXiaoRnd;
 import com.game.xiyou.bean.GameDaXiaoUser;
 import com.game.xiyou.bean.GameDaXiaoWager;
 import com.game.xiyou.bean.GameDaXiaoWinner;
 import com.game.xiyou.fight.GameDaXiao;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestGameDaXiao
 {
   public static int send_arena_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1558);
     gpPack.setPage_type(2);
     gpPack.setTitle("赌神大赛");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(82);
     gpibean.setContent("890005");
     gpibean.setP4(180);
     gpibean.setP5(50);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if ((GameDaXiao.isStart()) && (User.getLvl(ses.getSid()) >= 30)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("进入赌神大赛");
       gpibean.setAct_id(1437);
       gpibean.setP1(86);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       int curMatchTime = GameDaXiao.getCurMatchTime();
       int userHip = GameDaXiao.getUserHip(ses.getRoleid());
       int userRanking = GameDaXiao.getUserRanking(ses.getRoleid());
       String showString = new String();
       if ((-1 != userHip) && (userRanking != 0))
       {
         showString = "第" + curMatchTime + 
           "届赌神大赛进行中,快来参加夺取丰厚大奖！";
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(showString);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("每周二的21-22点比赛");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       GameDaXiaoRcd record = GameDaXiao.getLastWagerRcd(ses.getRoleid());
       if (record != null) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您在上届活动中参与" + record.getWagerRndCnt() + "轮投注,最终获得" + record.getHip() + "筹码.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(GameDaXiao.getStartLeavingTime());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("查看上届战况");
       gpibean.setAct_id(1560);
       gpibean.setP1(1575);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("比赛规则");
       gpibean.setAct_id(1559);
       gpibean.setP1(1575);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("刷新");
       gpibean.setAct_id(1575);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 0;
   }
 
   public static void send_main(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int type = req.getP1();
     int bet = 0;
     int roleId = ses.getRoleid();
     String sInputP1 = null;
 
     if (User.getLvl(ses.getSid()) < 30)
     {
       RequestProcess.sendMsgBox(rps, "对不起，您的等级未到30级，暂时不能参加赌神大赛活动。");
       return;
     }
 
     gpPack.setPage_id(1558);
     gpPack.setPage_type(2);
     gpPack.setTitle("赌神大赛");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (GameDaXiao.isStart())
     {
       if (GameDaXiao.getUser(roleId) == null)
       {
         GameDaXiao.addUser(roleId);
       }
 
       sInputP1 = req.getP_str1();
       if ((sInputP1 != null) && (type > 0))
       {
         bet = Integer.parseInt(sInputP1.trim());
         if ((bet == GameDaXiao.getUserHip(roleId)) && (bet < 500) && (bet != 0))
         {
           GameDaXiao.wager(roleId, type, bet);
         }
         else if (bet < 500)
         {
           RequestProcess.sendMsgBox(rps, "每次押注不能小于500筹码,如果您的剩余筹码不足500，本次须全押");
         }
         else if (bet > 10000)
         {
           RequestProcess.sendMsgBox(rps, "每次押注不能大于10000筹码");
         }
         else if (bet > GameDaXiao.getUserHip(roleId))
         {
           RequestProcess.sendMsgBox(rps, "您没有这么多筹码押注");
         }
         else
         {
           GameDaXiao.wager(roleId, type, bet);
         }
 
       }
 
       int curMatchTime = GameDaXiao.getCurMatchTime();
       int userHip = GameDaXiao.getUserHip(roleId);
       int userRanking = GameDaXiao.getUserRanking(roleId);
       String showString = new String();
 
       if ((-1 != userHip) && (userRanking != 0))
       {
         showString = "您现在有" + 
           userHip + "筹码," + 
           "排名第" + userRanking;
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(showString);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       GameDaXiaoRnd lastRound = GameDaXiao.getRound(GameDaXiao.getRndListSize() - 1);
       if (lastRound == null)
       {
         showString = "第一期";
       } else {
         showString = "上期(" + (lastRound.getRndNum() + 1) + ")开" + lastRound.getDice1() + "," + lastRound.getDice2() + "," + lastRound.getDice3();
         if ((lastRound.getDice1() == lastRound.getDice2()) && (lastRound.getDice2() == lastRound.getDice3())) {
           showString = showString + "豹子";
         } else {
           if (lastRound.getDice1() + lastRound.getDice2() + lastRound.getDice3() > 10) {
             showString = showString + "大";
           }
           else {
             showString = showString + "小";
           }
 
           if ((lastRound.getDice1() + lastRound.getDice2() + lastRound.getDice3()) % 2 != 0) {
             showString = showString + "单";
           }
           else {
             showString = showString + "双";
           }
         }
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(showString);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("赢家");
       gpibean.setAct_id(1563);
       gpibean.setP1(1558);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (lastRound != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("获" + lastRound.getRndBonues() + "筹码");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       } 
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("刷新");
       gpibean.setAct_id(1558);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       String overtime = SanGuoUtil.getLeavingTime(Util.formatTime(3600000L + GameDaXiao.getStartTime(), "yyyy-MM-dd HH:mm:ss"));
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("第" + curMatchTime + "届赌神大赛剩余" + overtime);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String leavingTime = GameDaXiao.getRoundEndLeavingTime();
       String showtimestr = new String();
 
       if (leavingTime == null)
       {
         showtimestr = "马上开盅了";
       }
       else
       {
         showtimestr = "还剩" + leavingTime + "开盅";
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(showtimestr + ",买定离手咯!");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("当前排行");
       gpibean.setAct_id(1562);
       gpibean.setP1(1558);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("投注记录");
       gpibean.setAct_id(1564);
       gpibean.setP1(1558);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       GameDaXiaoRnd curRound = GameDaXiao.getRound(GameDaXiao.getRndListSize());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("目前买小" + curRound.getXiaoSum());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("押注");
       gpibean.setAct_id(1561);
       gpibean.setP1(1);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("目前买大" + curRound.getDaSum());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("押注");
       gpibean.setAct_id(1561);
       gpibean.setP1(2);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("目前买单" + curRound.getDanSum());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("押注");
       gpibean.setAct_id(1561);
       gpibean.setP1(3);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("目前买双" + curRound.getShuangSum());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("押注");
       gpibean.setAct_id(1561);
       gpibean.setP1(4);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("目前买豹子" + curRound.getBaoZiSum());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("押注");
       gpibean.setAct_id(1561);
       gpibean.setP1(5);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("开奖记录");
       gpibean.setAct_id(1565);
       gpibean.setP1(1558);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("规则奖励");
       gpibean.setAct_id(1559);
       gpibean.setP1(1558);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "赌神大赛还没有开始，请关注擂台-赌神大赛的开场时间");
       RequestProcess.sendCancelQRTN(rps);
       return;
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_comments(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
 
     int back = req.getP1();
 
     gpPack.setPage_id(1559);
     gpPack.setPage_type(1);
     gpPack.setTitle("赌神大赛");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(back);
     gpPack.setPage_style(2);
     gpPack.setPage_tab(1);
     gpPack.setPage_action(1);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpPack.list = RequestTab.dushendasai(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_last_record(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int back = req.getP1();
 
     gpPack.setPage_id(1560);
     gpPack.setPage_type(2);
     gpPack.setTitle("赌神大赛");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(back);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = GameDaXiao.getGameDaXiaoRecord();
     if ((list == null) || (list.size() == 0))
     {
       RequestProcess.sendMsgBox(rps, "暂时没有排名");
       return;
     }
 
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
       gpibean.setAct_id(1563);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
     String strTitle = null;
     if ((list == null) || (list.size() == 0))
     {
       RequestProcess.sendMsgBox(rps, "暂时没有排名");
     }
     else for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         GameDaXiaoUser user = (GameDaXiaoUser)list.get(i);
         switch (i)
         {
         case 0:
           strTitle = "冠军:";
           break;
         case 1:
           strTitle = "亚军:";
           break;
         case 2:
           strTitle = "季军:";
           break;
         default:
           strTitle = Integer.toString(i + 1) + ":";
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(strTitle + TempLogic.getUserName(user.getRoleId()));
         gpibean.setAct_id(780);
         gpibean.setP1(user.getRoleId());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(user.getHip() + "筹码");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_wager(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int type = req.getP1();
 
     gpPack.setPage_id(1561);
     gpPack.setPage_type(1);
     gpPack.setTitle("赌神大赛");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1558);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您现在有" + GameDaXiao.getUserHip(ses.getRoleid()) + "筹码");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     String str = new String();
     if (type == 1) str = "请输入压小的筹码数量";
     if (type == 2) str = "请输入压大的筹码数量";
     if (type == 3) str = "请输入压单的筹码数量";
     if (type == 4) str = "请输入压双的筹码数量";
     if (type == 5) str = "请输入压豹子的筹码数量";
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(str);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("500");
     gpibean.setP1(7);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("确定压注");
     gpibean.setAct_id(1558);
     gpibean.setP1(type);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_ranking(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     boolean flag = true;
 
     gpPack.setPage_id(1562);
     gpPack.setPage_type(1);
     gpPack.setTitle("赌神大赛");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1558);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您现在排名第" + GameDaXiao.getUserRanking(ses.getRoleid()));
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     ArrayList list = GameDaXiao.getCurRankingList();
 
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
       gpibean.setAct_id(1563);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
 
     if (list.size() == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "暂时没有排名");
     } else {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         GameDaXiaoUser user = (GameDaXiaoUser)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(TempLogic.getUserName(user.getRoleId()));
         gpibean.setAct_id(780);
         gpibean.setP1(user.getRoleId());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(user.getHip() + "筹码");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
 
     if (flag)
       rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_winner(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     boolean flag = true;
     int pAGE_COUNT = 50;
 
     gpPack.setPage_id(1563);
     gpPack.setPage_type(2);
     gpPack.setTitle("赢家");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1558);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = GameDaXiao.getWinnerList();
 
     int N = 0;
     if (list.size() % pAGE_COUNT > 0)
     {
       N = list.size() / pAGE_COUNT;
       N++;
     } else {
       N = list.size() / pAGE_COUNT;
     }
 
     int pageid = req.getP5();
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(1563);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int start = pAGE_COUNT * pageid;
     String str1 = new String();
 
     if (list.size() == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "暂时没有赢家");
     } else {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         GameDaXiaoWinner winner = (GameDaXiaoWinner)list.get(i);
         if (winner.getXiao()) str1 = str1 + "买小";
         if (winner.getDa()) str1 = str1 + "买大";
         if (winner.getDan()) str1 = str1 + "买单";
         if (winner.getShuang()) str1 = str1 + "买双";
         if (winner.getBaozi()) str1 = str1 + "买豹子";
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(i + 1 + ".");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(winner.getRoleName());
         gpibean.setAct_id(780);
         gpibean.setP1(winner.getRoleId());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(str1 + "赢" + winner.getBonuse() + "筹码");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         str1 = "";
       }
     }
 
     if (flag)
       rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_wagerRcd(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     boolean flag = true;
     int gpibeanType = 0;
 
     gpPack.setPage_id(1564);
     gpPack.setPage_type(2);
     gpPack.setTitle("投注记录");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1558);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = GameDaXiao.getWagerRcdList(ses.getRoleid());
     GameDaXiaoUser user = GameDaXiao.getUser(ses.getRoleid());
     if ((list == null) || (list.size() == 0) || (user == null))
     {
       RequestProcess.sendMsgBox(rps, "暂时没有投注记录");
       return;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("参与10轮投注才能赢得活动奖励，目前您参与了" + user.getWageredRndCnt() + "轮投注");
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
       gpibean.setAct_id(1564);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
 
     String str1 = new String();
     String str2 = new String();
     for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
     {
       GameDaXiaoWager wager = (GameDaXiaoWager)list.get(i);
       if (1 == wager.getType()) str1 = "小";
       if (2 == wager.getType()) str1 = "大";
       if (3 == wager.getType()) str1 = "单";
       if (4 == wager.getType()) str1 = "双";
       if (5 == wager.getType()) str1 = "豹子";
 
       if (wager.getWagerResult() == 0)
       {
         str2 = "待定";
         gpibeanType = 10;
       }
       else if (1 == wager.getWagerResult())
       {
         str2 = "输局";
         gpibeanType = 10;
       }
       else
       {
         str2 = "赢局";
         gpibeanType = 16;
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(gpibeanType);
       gpibean.setContent("第" + (wager.getRndNum() + 1) + "轮,押" + str1 + wager.getWager() + "筹码," + str2);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_result(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     boolean flag = true;
 
     gpPack.setPage_id(1565);
     gpPack.setPage_type(2);
     gpPack.setTitle("开奖记录");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(1558);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = GameDaXiao.getRsltRcdList();
     if ((list == null) || (list.size() == 0))
     {
       RequestProcess.sendMsgBox(rps, "暂时没有开奖记录");
       return;
     }
 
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
       gpibean.setAct_id(1565);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
 
     String str = new String();
     for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
     {
       GameDaXiaoRnd curRnd = (GameDaXiaoRnd)list.get(i);
 
       if (curRnd.isRndEnd())
       {
         if ((curRnd.getDice1() == curRnd.getDice2()) && (curRnd.getDice2() == curRnd.getDice3())) {
           str = str + "豹子";
         } else {
           if (curRnd.getDice1() + curRnd.getDice2() + curRnd.getDice3() > 10) {
             str = str + "大";
           }
           else {
             str = str + "小";
           }
 
           if ((curRnd.getDice1() + curRnd.getDice2() + curRnd.getDice3()) % 2 != 0) {
             str = str + "单";
           }
           else {
             str = str + "双";
           }
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("第" + (curRnd.getRndNum() + 1) + "轮,开" + curRnd.getDice1() + "," + curRnd.getDice2() + "," + curRnd.getDice3() + str);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         str = "";
       }
     }
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_lastWagerRcd(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     boolean flag = true;
 
     int back = req.getP1();
 
     gpPack.setPage_id(1566);
     gpPack.setPage_type(2);
     gpPack.setTitle("投注记录");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(back);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     GameDaXiaoRcd record = GameDaXiao.getLastWagerRcd(ses.getRoleid());
     if (record == null)
     {
       RequestProcess.sendMsgBox(rps, "正在生成记录，请稍候再来");
       return;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您在上届活动中参与" + record.getWagerRndCnt() + "轮投注,最终获得" + record.getHip() + "筹码.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (record.getWagerRndCnt() < 10)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("在下届活动中参与10轮投注,将成为有效玩家，可以获得经验奖励.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestGameDaXiao
 * JD-Core Version:    0.6.2
 */