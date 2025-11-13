 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FightResult;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.SectPkUser;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.SitePlunder;
 import com.game.xiyou.db.TitleDAO;
 import com.game.xiyou.fight.DuelFightManager;
 import com.game.xiyou.fight.TreasureSessionManager;
 import com.game.xiyou.logic.Mine_Logic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestFactory
 {
   public static int send_factory_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1410);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("战场");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     if (site.existFactory()) {
       if (User.getLvl(ses.getSid()) >= 20)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("宝洞");
         gpibean.setAct_id(2000);
         gpibean.setP1(600);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("宝洞中蕴藏珍宝以及危险,挖矿时可能受到意外袭击");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("修罗杀阵");
         gpibean.setAct_id(8009);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("玩家可以随时在其中畅快格斗,一较高低");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "20级以上玩家才可以进入战场");
       }
     }
     else {
       flag = false;
 
       RequestProcess.send_to_site(req, rps, ses, site);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_sg_treasure(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
     int npcid = req.getP1();
 
     gpPack.setPage_id(22);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     StringBuffer sb = new StringBuffer();
 
     if (ses != null) {
       if (TreasureSessionManager.isOpen()) {
         SitePlunder sitePlunder = SanGuoLogic.getSitePlunder(site.getId(), npcid);
         if ((sitePlunder != null) && (sitePlunder.getPlunderGrade() > 0)) {
           if (((User.getLvl(ses.getSid()) > sitePlunder.getPlunderGrade() * 10) && (User.getLvl(ses.getSid()) <= sitePlunder.getPlunderGrade() * 10 + 10)) || (
             (User.getLvl(ses.getSid()) >= 100) && (sitePlunder.getPlunderGrade() == 10)))
           {
             if (sitePlunder.getWintimes() < TreasureSessionManager.MAX_TURN_WIN_TIMES)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("进入抢宝的玩家只要能战胜其它玩家就获得宝藏,你在本次抢宝中赢了" + SanGuoLogic.getPlunderWinTimes(TreasureSessionManager.getTurnId(), ses.getRoleid()) + "次");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(sitePlunder.getPlunderGrade() + "级宝藏(" + (TreasureSessionManager.MAX_TURN_WIN_TIMES - sitePlunder.getWintimes()) + ")");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
               if (npcid != 0) {
                 ses.setAttribute("treasNpcid", Integer.valueOf(npcid));
               }
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("抢宝");
               gpibean.setAct_id(8007);
 
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
             else
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("抢宝人数已满,不能进入.");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("宝藏每二小时出现一次,进入抢宝的玩家只要能战胜其它玩家就获得宝藏");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("距离宝藏出现时间还有" + Util.getTime2(Util.formatTime(TreasureSessionManager.getTurnBeginTime() + 3600000L * TreasureSessionManager.getTurnLastTime(), "yyyy-MM-dd HH:mm:ss")));
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("你的等级不允许进入该宝藏抢宝，请去" + (User.getLvl(ses.getSid()) - 1) / 10 + "级宝藏碰碰运气吧.");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("没有宝藏");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("宝藏每二小时出现一次,进入抢宝的玩家只要能战胜其它玩家就获得宝藏");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("距离宝藏出现时间还有" + Util.getTime2(new StringBuilder(String.valueOf(Util.formatTime(System.currentTimeMillis(), "yyyy-MM-dd"))).append(TreasureSessionManager.BEGIN_STR_TIME).toString()));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_plunder_wait(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int npcid = 0;
 
     int act1 = req.getP1();
     String act = "";
     if (act1 == 1)
     {
       if (!User.isFight(ses.getSid()))
         act = "leave";
       else {
         RequestProcess.sendMsgBox(rps, "您即将进入战斗，无法退出，请等待几秒钟");
       }
     }
 
     boolean flag = true;
 
     gpPack.setPage_id(8007);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     TitleDAO.addUserYear(ses.getRoleid(), 4, 1);
 
     if ((act != null) && (act.equals("leave"))) {
       TreasureSessionManager.terminateOnline(ses.getRoleid());
       RequestProcess.sendCancelQRTN(rps);
       return 1;
     }
 
     if (!TreasureSessionManager.isOpen())
     {
       req.setP1(5);
       return 2;
     }
     if (User.getHp(ses.getSid()) <= 0)
     {
       req.setP1(2);
       return 2;
     }
 
     if (Mine_Logic.getUserQBCount(ses.getRoleid()) >= 3)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("您今天已经赢得了3份宝藏,不能再参与抢宝,请明天再来.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("退出抢宝");
       gpibean.setAct_id(8007);
       gpibean.setP1(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       if (ses.getAttribute("treasNpcid") != null) {
         try {
           npcid = ((Integer)ses.getAttribute("treasNpcid")).intValue();
         } catch (Exception e) {
           npcid = 0;
         }
       }
       int state = 0;
       SanGuoUtil.getRan(500);
       if ((state = TreasureSessionManager.waitFight(ses.getSid(), site.getId(), npcid)) == 6) {
         ses.setAttribute("pkfrom", "plunder");
         MTK_Logic.process_user_Fight_con(req, rps, ses, site);
         ses.removeAttribute("treasNpcid");
 
         return 3;
       }if (User.isFight(ses.getSid()))
       {
         req.setP1(3);
         return 2;
       }if (state != 2)
       {
         req.setP1(state);
         return 2;
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("页面自动刷新等待和其它抢宝玩家开始战斗,只要您在宝藏出现时间内赢得战斗就可以抢到宝藏!");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("刷新");
       gpibean.setAct_id(8007);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("退出抢宝");
       gpibean.setAct_id(8007);
       gpibean.setP1(1);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_plunder_error(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int type = req.getP1();
 
     if (type == 1)
     {
       RequestProcess.sendMsgBox(rps, "你在本期的抢宝决斗中被打败,不能再参加此期抢宝,等下期再来吧.");
     } else if (type == 2)
     {
       RequestProcess.sendMsgBox(rps, "你气血值为零,不能参加战斗.");
     }
     else if (type == 5)
     {
       RequestProcess.sendMsgBox(rps, "抢宝未开放.");
     } else if (type == 8)
     {
       RequestProcess.sendMsgBox(rps, "你在本轮已抢过宝藏,不能再参加本轮抢宝.请等待下一轮.");
     } else if (type == 6)
     {
       RequestProcess.sendMsgBox(rps, "抢宝还未开放.");
     } else if (type == 9)
     {
       RequestProcess.sendMsgBox(rps, "抢宝人数已满,不能进入.");
     } else if (type == 10)
     {
       RequestProcess.sendMsgBox(rps, "你的级别不允许进入此抢宝.");
     }
     else {
       RequestProcess.sendMsgBox(rps, "出错.");
     }
 
     return 1;
   }
 
   public static int send_duel_index(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int fightid = req.getP1();
     int act = req.getP2();
     String act_1 = "";
     if (act == 1) {
       act_1 = "fight";
     }
     if (act == 2) {
       act_1 = "leave";
     }
     boolean flag = true;
 
     gpPack.setPage_id(8009);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("修罗杀阵");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SanGuoUtil.getRan(500);
     SiteBean site = User.getUserCurSite(ses.getSid());
     String message = "";
     int state = 0;
     try {
       if (User.isFight(ses.getSid())) {
         ses.setAttribute("pkfrom", "duel");
         MTK_Logic.process_user_Fight_con(req, rps, ses, site);
         ses.setAttribute("fight_jdc", "1");
         return 4;
       }
     }
     catch (Exception localException) {
       if ((User.getLvl(ses.getSid()) < 20) || (User.getLvl(ses.getSid()) > 70)) {
         RequestProcess.sendMsgBox(rps, "20~70级玩家才可以进入修罗杀阵");
         return 1;
       }
       if (DuelFightManager.isOpen())
       {
         if (act_1 != null) {
           if (act_1.equals("fight")) {
             if (Math.abs(User.getLvl(ses.getRoleid()) - User.getLvl(fightid)) > 20) {
               message = "实力相差悬殊,无法攻击当前玩家";
             } else {
               state = DuelFightManager.fightAct(ses.getRoleid(), fightid);
               if (state == 1) {
                 ses.setAttribute("pkfrom", "duel");
                 MTK_Logic.process_user_Fight_con(req, rps, ses, site);
                 ses.setAttribute("fight_jdc", "1");
                 return 4;
               }if (state == 0)
                 message = "该玩家已经离开修罗杀阵或处于战斗状态,请选择其它玩家决斗.";
               else if (state == -1)
                 message = "您正在15秒保护期间，无法攻击当前玩家.";
               else if (state == -2)
                 message = "目标玩家正在15秒保护期间，您无法攻击此玩家.";
               else if (state == -3)
                 message = "您已经输了5场战斗或赢了10场战斗导致您无法参与决斗，请等待下一期的决斗";
               else if (state == -5)
                 message = "您处于战斗状态，无法攻击当前玩家";
               else if ((state == -4) || (state == -6))
                 message = "该玩家已经离开修罗杀阵或处于战斗状态";
               else if (state == -7)
                 message = "决斗玩家不在修罗杀阵景，无法战斗";
               else if (state == -8)
                 message = "您或决斗玩家不在修罗杀阵景，无法战斗";
             }
           }
           else if (act_1.equals("leave"))
           {
             RequestProcess.send_to_site(req, rps, ses, site);
             return 4;
           }
         }
       }
 
       if (message.length() > 0) {
         flag = false;
         RequestProcess.sendMsgBox(rps, message);
         message = "";
       }
       if (DuelFightManager.isWaitTime()) {
         if ((User.getLvl(ses.getSid()) >= 20) && (User.getLvl(ses.getSid()) <= 70)) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("距修罗杀阵开放还有" + DuelFightManager.getFightStartLeavingTime());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("上期决斗记录");
           gpibean.setAct_id(2067);
           gpibean.setP1(DuelFightManager.getDuelId() - 1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("修罗杀阵说明");
           gpibean.setAct_id(2069);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         } else {
           flag = false;
           RequestProcess.sendMsgBox(rps, "20~70级玩家才可以进入修罗杀阵");
         }
       }
       else if (DuelFightManager.isOpen()) {
         if ((User.getLvl(ses.getSid()) >= 20) && (User.getLvl(ses.getSid()) <= 70)) {
           int[] wininfo = SanGuoLogic.getPlayerDuelWinInfo(DuelFightManager.getDuelId(), ses.getRoleid());
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("今日已战胜" + wininfo[0] + "次,获" + wininfo[1] + "经验");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("列表");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(56);
           gpibean.setContent("战况");
           gpibean.setAct_id(2068);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(56);
           gpibean.setContent("记录");
           gpibean.setAct_id(2067);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(56);
           gpibean.setContent("刷新");
           gpibean.setAct_id(8009);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           ArrayList waiting = DuelFightManager.getWaitPlayer(User.getLvl(ses.getSid()));
 
           int N = 0;
           if (waiting.size() % 10 > 0)
           {
             N = waiting.size() / 10;
             N++;
           } else {
             N = waiting.size() / 10;
           }
 
           int pageid = req.getP5();
           if (pageid != 0)
             ses.setAttribute("duelmypage", Integer.valueOf(pageid));
           else
             try {
               pageid = ((Integer)ses.getAttribute("duelmypage")).intValue();
             }
             catch (Exception localException1) {
             }
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(8009);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           int pAGE_COUNT = 10;
           int start = pAGE_COUNT * pageid;
           boolean show_player = false;
           for (int i = start; 
             (i < start + pAGE_COUNT) && (i < waiting.size()); i++) {
             SectPkUser user = (SectPkUser)waiting.get(i);
             if ((user != null) && (user.getId() != ses.getRoleid())) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(user.getGrade() + "级" + RoleLogic.getRoleType(user.getRoletype()).getName() + "(奖" + user.getWinexp() + ")");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("攻");
               gpibean.setAct_id(8009);
               gpibean.setP1(user.getId());
               gpibean.setP2(1);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
 
               show_player = true;
             }
           }
           if (!show_player) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("暂无其他玩家");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("退出");
           gpibean.setAct_id(8009);
           gpibean.setP2(2);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("修罗杀阵说明");
           gpibean.setAct_id(2069);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           flag = false;
           RequestProcess.sendMsgBox(rps, "20~70级玩家才可以进入修罗杀阵");
         }
 
       }
 
       if (flag)
         rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_duel_wait_index(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int fightid = req.getP1();
     int act = req.getP2();
     String act_1 = "";
     if (act == 1) {
       act_1 = "fight";
     }
     if (act == 2) {
       act_1 = "leave";
     }
     boolean flag = true;
 
     gpPack.setPage_id(0);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("修罗杀阵");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((User.getLvl(ses.getSid()) >= 20) && (User.getLvl(ses.getSid()) <= 70)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("距修罗杀阵开放还有" + DuelFightManager.getFightStartLeavingTime());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("上期决斗记录");
       gpibean.setAct_id(2067);
       gpibean.setP1(DuelFightManager.getDuelId() - 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("修罗杀阵说明");
       gpibean.setAct_id(2069);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "20~70级玩家才可以进入修罗杀阵");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_duel_error(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int type = req.getP1();
 
     if (type == 1)
       RequestProcess.sendMsgBox(rps, "20~70级玩家才可以进入修罗杀阵");
     else if (type == 3)
       RequestProcess.sendMsgBox(rps, "气血值为0不能进行战斗");
     else if (type == 5)
       RequestProcess.sendMsgBox(rps, "修罗杀阵未开放");
     else if (type == 7)
       RequestProcess.sendMsgBox(rps, "你已经战败5次,不可以再进入战斗");
     else if (type == 9)
       RequestProcess.sendMsgBox(rps, "你已经胜利10次,不可以再进入战斗");
     else {
       RequestProcess.sendMsgBox(rps, "出错");
     }
 
     return 1;
   }
 
   public static int send_duel_logs(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int duelid = req.getP1();
 
     int rtn = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(2067);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("决斗记录");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1410);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (rtn > 0) {
       gpPack.setRtn_act_id(rtn);
     }
 
     if (duelid == 0) {
       duelid = DuelFightManager.getDuelId();
     }
     if (DuelFightManager.isOpen()) {
       int[] wininfo = SanGuoLogic.getPlayerDuelWinInfo(duelid, ses.getRoleid());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("今日已战胜" + wininfo[0] + "次，获" + wininfo[1] + "经验");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(56);
       gpibean.setContent("列表");
       gpibean.setAct_id(8009);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(56);
       gpibean.setContent("战况");
       gpibean.setAct_id(2068);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("记录");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     int pageid = req.getP5();
     ArrayList logs = SanGuoLogic.getDuelFightLogs(duelid, pageid, 80);
 
     if (logs.size() >= 80) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(2067);
       gpibean.setP1(duelid);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (pageid > 0) {
       if ((logs.size() < 80) && (logs.size() > 0)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(2067);
         gpibean.setP1(duelid);
         gpibean.setP5(0);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (logs.size() == 0) {
         req.setP5(0);
         req.setP1(duelid);
         return 2;
       }
     }
     if (logs.size() == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂无决斗记录");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       for (FightResult bean : logs)
       {
         if (bean.getP1() == bean.getWiner()) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName1());
           gpibean.setAct_id(780);
           gpibean.setP1(bean.getP1());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("战胜");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName2());
           gpibean.setAct_id(780);
           gpibean.setP1(bean.getP2());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName2());
           gpibean.setAct_id(780);
           gpibean.setP1(bean.getP2());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("战胜");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName1());
           gpibean.setAct_id(780);
           gpibean.setP1(bean.getP1());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getDescr());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_duel_zk(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int rtn = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(2068);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("战况");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1410);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (rtn > 0) {
       gpPack.setRtn_act_id(rtn);
     }
 
     if (DuelFightManager.isOpen())
     {
       int[] wininfo = SanGuoLogic.getPlayerDuelWinInfo(DuelFightManager.getDuelId(), ses.getRoleid());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("今日已战胜" + wininfo[0] + "次，获" + wininfo[1] + "经验");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(56);
       gpibean.setContent("列表");
       gpibean.setAct_id(8009);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("战况");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(56);
       gpibean.setContent("记录");
       gpibean.setAct_id(2067);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       ArrayList fighting = DuelFightManager.getFightingPlayer();
 
       ArrayList base = new ArrayList();
 
       if (fighting != null) {
         for (int i = 0; i < fighting.size(); i++) {
           SectPkUser su = (SectPkUser)fighting.get(i);
           if (i == 0) {
             base.add(su);
           } else {
             boolean ff = true;
             for (int k = 0; k < base.size(); k++) {
               if ((su.getId() == ((SectPkUser)base.get(k)).getId()) || (su.getId() == ((SectPkUser)base.get(k)).getFightuserId())) {
                 ff = false;
               }
             }
             if (ff) {
               base.add(su);
             }
           }
         }
       }
       if (base.size() > 0) {
         fighting = new ArrayList(base);
       }
 
       if (fighting.size() == 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("暂无战况");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         int N = 0;
         if (fighting.size() % 100 > 0)
         {
           N = fighting.size() / 100;
           N++;
         } else {
           N = fighting.size() / 100;
         }
 
         int pageid = req.getP5();
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(50);
           gpibean.setContent("更多");
           gpibean.setAct_id(2068);
           gpibean.setP5(pageid + 1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         int pAGE_COUNT = 100;
         int start = pAGE_COUNT * pageid;
 
         int i = start;
         do {
           SectPkUser user = (SectPkUser)fighting.get(i);
           if (user != null)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(user.getName());
             gpibean.setAct_id(780);
             gpibean.setP1(user.getId());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("VS");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(user.getFightuserName());
             gpibean.setAct_id(780);
             gpibean.setP1(user.getFightuserId());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < fighting.size());
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "修罗杀阵未开放");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_duel_sm(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int rtn = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(2069);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("修罗杀阵说明");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(8009);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (rtn > 0) {
       gpPack.setRtn_act_id(rtn);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.20~70级玩家可以进入修罗杀阵");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.每次战败会损失当前级别升级标准经验值的2%");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("3.每次战斗获胜经验值为目标所损失经验值的50%");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("4.战胜可以获得的经验值显示在可挑战列表里");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("5.战胜对手比自己级别高的越多越容易爆高级物品");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestFactory
 * JD-Core Version:    0.6.2
 */