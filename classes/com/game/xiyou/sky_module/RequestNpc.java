 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.SiteNPC;
 import com.game.xiyou.bean.TeamNpc;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.fight.FightBase;
 import com.game.xiyou.fight.FightSessionManager;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.UserHeadInfo;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestNpc
 {
   public static int send_npc_selectgoods1(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(700);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     FightBase fight = FightSessionManager.getBoutFight(User.getFightKey(ses.getSid()));
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请选择使用的物品:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (fight != null) {
       ArrayList list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 1);
 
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
         gpibean.setAct_id(700);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int pAGE_COUNT = 100;
       int start = pAGE_COUNT * pageid;
       if (list.size() == 0)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "你暂时没有此类物品");
       }
       else
       {
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
           String str = "";
           if (bean.getAdd_mp() > 0) {
             str = "+" + bean.getAdd_mp();
           }
           if (bean.getAdd_mp_rate() > 0) {
             str = "+" + bean.getAdd_mp_rate() / 10 + "成";
           }
           if (bean.getAdd_hp() > 0) {
             str = "+" + bean.getAdd_hp();
           }
           if (bean.getAdd_hp_rate() > 0) {
             str = "+" + bean.getAdd_hp_rate() / 10 + "成";
           }
 
           if (bean.getType() == 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(16);
             gpibean.setContent(bean.getName() + "(" + (bean.getNum() + bean.getBd_num()) + ")");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           } else if (bean.getType() == 2) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(18);
             gpibean.setContent(bean.getName() + "(" + (bean.getNum() + bean.getBd_num()) + ")");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           else if (bean.getType() == 3) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(19);
             gpibean.setContent(bean.getName() + "(" + (bean.getNum() + bean.getBd_num()) + ")");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           if (bean.getType() == 1)
             gpibean.setType(65);
           else if (bean.getType() == 2)
             gpibean.setType(62);
           else {
             gpibean.setType(56);
           }
           gpibean.setContent(str);
           gpibean.setAct_id(701);
           gpibean.setP1(bean.getId());
           gpibean.setP2(bean.getType());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_npc_callcortege(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int attobject = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(705);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     FightBase fight = FightSessionManager.getBoutFight(User.getFightKey(ses.getSid()));
     ArrayList list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
     String r = "";
     if (ses.getAttribute("fightRand") != null) {
       r = (String)ses.getAttribute("fightRand");
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请选择仙宠出战:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (fight != null) {
       if (list.size() > 0) {
         for (CortegeBean bean : list)
           if ((bean.getPos() == 0) && (bean.getHp() > 1) && (!fight.isFightCortege(bean.getId())))
           {
             String ss = "";
             switch (bean.getRoletype() % 10) {
             case 1:
               ss = ".佛";
               break;
             case 2:
               ss = ".仙";
               break;
             case 3:
               ss = ".魔";
               break;
             }
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName() + ss);
             gpibean.setAct_id(1043);
             gpibean.setP1(bean.getId());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(" + bean.getLvl() + "级)");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             if ((fight.getFightMode() == 2) || (fight.getFightMode() == 3))
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(65);
               gpibean.setContent("出战");
               gpibean.setAct_id(702);
               gpibean.setP1(bean.getId());
               gpibean.setP2(attobject);
               gpibean.setP3(2);
               gpibean.setP4(7);
               gpibean.setP5(1);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
             else if ((fight.getFightMode() == 7) || (fight.getFightMode() == 6)) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(65);
               gpibean.setContent("出战");
               gpibean.setAct_id(703);
               gpibean.setP1(bean.getId());
               gpibean.setP2(attobject);
               gpibean.setP3(2);
               gpibean.setP4(7);
               gpibean.setP5(1);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(65);
               gpibean.setContent("出战");
               gpibean.setAct_id(704);
               gpibean.setP1(bean.getId());
               gpibean.setP2(attobject);
               gpibean.setP3(2);
               gpibean.setP4(7);
               gpibean.setP5(1);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
       }
       else {
         flag = false;
         RequestProcess.sendMsgBox(rps, "你没有随行仙宠");
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_npc_qc(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int state = req.getP1();
 
     int invitePlayer = req.getP3();
 
     int qcmoney = req.getP4();
 
     boolean flag = true;
 
     gpPack.setPage_id(706);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("xxx");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (FightSessionManager.newOrOldQC(invitePlayer, qcmoney, ses)) {
       RequestProcess.sendMsgBox(rps, "此次切磋已经超时");
       return 1;
     }
     if (state != 1) {
       UserHeadInfo.cleearInfo(ses.getRoleid());
     }
 
     if (User.getHp(ses.getSid()) <= 0)
     {
       FightSessionManager.dealQcMe(ses.getSid(), 1, invitePlayer);
       state = 19;
     }
     else if (!User.isFight(ses.getSid())) {
       if ((state = FightSessionManager.dealQcMe(ses.getSid(), state, invitePlayer)) == 2) {
         if (FunctionSettingLogic.getHDStateFromMaster(31)) {
           MyGoodsBean mgb1 = Goods_Logic.getMyGoods(ses.getRoleid(), 434);
           MyGoodsBean mgb2 = Goods_Logic.getMyGoods(invitePlayer, 434);
           if ((mgb1 != null) && (mgb2 != null)) {
             RequestProcess.sendMsgBox(rps, "驱鬼切磋战，挑战之后，获胜方获得驱鬼奖励50次标准战斗经验值");
           }
         }
 
         SiteBean site = User.getUserCurSite(ses.getSid());
         MTK_Logic.process_user_Fight_con(req, rps, ses, site);
         flag = false;
       }
     }
     else {
       RequestProcess.sendMsgBox(rps, "您已经进入战斗,切磋无效");
     }
 
     if (state == 0) {
       flag = false;
 
       RequestProcess.sendMsgBox(rps, "该切磋已经超时");
       FightSessionManager.clearQCInvite(ses.getRoleid());
     } else if (state == 1) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "你银两不够参与切磋所需赌注");
     } else if (state == 3) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "已拒绝对方切磋");
     } else if (state == 4) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您的银两携带过多,建议暂时不要切磋,以免被盗损失.");
     } else if (state == 5) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对方银两不够,无法进行切磋.");
     }
     else if (state == 19) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "你的气血不足,无法进行切磋.");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_npc_cpc(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int state = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(707);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     UserHeadInfo.cleearInfo(ses.getRoleid());
 
     if ((state = FightSessionManager.dealCPCMe(ses.getSid(), state)) == 2)
     {
       SiteBean site = User.getUserCurSite(ses.getSid());
       SiteLogic.updateSiteUserXyState(ses.getRoleid(), User.getX(ses.getSid()), User.getY(ses.getSid()), 3);
       MTK_Logic.process_user_Fight_con(req, rps, ses, site);
       return 3;
     }
 
     if (state == 0) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对方无法进入战斗");
     } else if (state == 1) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "你银两不够参与武神斗所需赌注");
     } else if (state == 3) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "已拒绝对方武神斗");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_npc_teamnpc(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int teamid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(713);
 
     gpPack.setPage_type(2);
 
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
 
     SiteNPC bean = NPCLogic.getSiteNpcInfo(site.getId(), teamid);
 
     if ((bean != null) && (bean.getNpcid() != 0))
     {
       ArrayList temp = NPCLogic.getTeamNpcList(teamid);
 
       NPCBean npcteam = NPCLogic.getNpcInfo(teamid);
 
       gpPack.setTitle(npcteam.getName());
 
       for (TeamNpc npcinfo : temp)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(npcinfo.getName() + " (人数:?)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("     ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("查看");
         gpibean.setAct_id(714);
         gpibean.setP1(npcinfo.getNpcid());
         gpibean.setP2(1);
         gpibean.setP3(teamid);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
     else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "没有该NPC群");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_npc_npcinfo1(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int npcid = req.getP1();
     int backtype = req.getP2();
     int teamid = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(714);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     NPCBean npcinfo = NPCLogic.getNpcInfo(npcid);
     if (npcinfo == null) {
       RequestProcess.sendMsgBox200(rps, "没有该NPC.");
       return 1;
     }
 
     gpPack.setImgId(0);
 
     String npcImg = npcinfo.getPic();
 
     if ((npcImg != null) && (npcImg.indexOf("npc/") > -1))
     {
       npcImg = npcImg.replaceAll("npc/", "n_");
       npcImg = npcImg.replaceAll(".jpg", ".sgp");
     }
     else
     {
       npcImg = "n_1.sgp";
     }
     gpPack.setImgPath(npcImg);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (npcinfo != null) {
       gpPack.setTitle(npcinfo.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("级别:" + (npcinfo.getLvl() == 0 ? "未知" : Integer.valueOf(npcinfo.getLvl())));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能:无");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("介绍:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("   " + npcinfo.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (backtype == 1) {
         gpPack.setRtn_act_id(713);
         gpPack.setRtn_p1(teamid);
       } else {
         gpPack.setRtn_act_id(0);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_npc_npcinfo(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int sitenpcid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(715);
 
     gpPack.setPage_type(1);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     if (sitenpcid == 1000) {
       return 2;
     }
     if (sitenpcid == 11)
     {
       return send_npc_YYSZinfo(req, rps, ses);
     }
 
     SiteNPC npcinfo = NPCLogic.getFightNpcInfo(sitenpcid);
     gpPack.setImgId(0);
 
     String npcImg = npcinfo.getPic();
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (npcinfo != null) {
       gpPack.setTitle(npcinfo.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("级别:" + (npcinfo.getLvl() == 0 ? "未知" : Integer.valueOf(npcinfo.getLvl())));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("生命:" + npcinfo.getHp());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("介绍:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("   " + npcinfo.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "此地没有该NPC");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_npc_WKinfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int sitenpcid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(715);
 
     gpPack.setPage_type(1);
 
     gpPack.setImgId(0);
 
     String npcImg = "n_694.sgp";
 
     gpPack.setImgPath(npcImg);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpPack.setTitle("倭寇");
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("级别:未知");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("生命:未知");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("介绍:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setContent("   侵犯我国领土的日本海盗");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_npc_YYSZinfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int sitenpcid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(715);
 
     gpPack.setPage_type(1);
 
     gpPack.setImgId(0);
 
     String npcImg = "yysz.sgp";
 
     gpPack.setImgPath(npcImg);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpPack.setTitle("阴阳使者");
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("级别:未知");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("生命:未知");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("介绍:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setContent("   负责引导孤魂野鬼,重回阳世");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_npc_kefuinfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(716);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("西游客服");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(" 在线客服为您服务，您在新手村可以直接询问问题，如果出了新手村，可以进入‘好友’功能的[他]来向客服提问");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_npc_qcbet(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int qcuser = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1027);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(780);
 
     gpPack.setRtn_p1(qcuser);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (User.getLvl(ses.getSid()) < 10) {
       req.setP1(qcuser);
       req.setP2(1);
       return 2;
     }
     if ((qcuser <= 0) || (User.loadUserRole(qcuser) == null) || (User.loadUserRole(qcuser).getLvl() < 10)) {
       req.setP1(qcuser);
       req.setP2(1);
       return 3;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请输入切磋赌注:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("");
     gpibean.setP1(6);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("两");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(66);
     gpibean.setContent("确定");
     gpibean.setAct_id(8000);
     gpibean.setP1(qcuser);
     gpibean.setP2(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_npc_waitQc(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int qcuser = req.getP1();
     int act1 = req.getP2();
     int bet = 0;
     String act = "";
     if (act1 == 1) {
       act = "qc";
     } else {
       RequestProcess.sendMsgBox(rps, "您已经向对方发起切磋,请等待.");
       SiteBean site = User.getUserCurSite(req.getSid());
       RequestProcess.send_to_site(req, rps, ses, site);
       return 1;
     }
 
     if (User.getLvl(ses.getSid()) < 10) {
       RequestProcess.sendMsgBox(rps, "10级之前无法切磋，请您尽快升级~！");
       return 1;
     }
     if ((qcuser <= 0) || (User.loadUserRole(qcuser) == null) || (User.loadUserRole(qcuser).getLvl() < 10)) {
       RequestProcess.sendMsgBox(rps, "对方还未到10级，无法切磋！");
       return 1;
     }
 
     boolean flag = false;
 
     gpPack.setPage_id(8000);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(780);
 
     gpPack.setRtn_p1(qcuser);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     if (User.getLvl(ses.getSid()) < 10)
     {
       return 2;
     }
     int state = 0;
     if ((act != null) && (qcuser > 0)) {
       state = FightSessionManager.initeQcInvite(ses.getSid(), qcuser, site.getId(), bet);
     }
     if ((state == 0) && 
       ((state = FightSessionManager.waitEnterQc(ses.getSid())) == 2)) {
       MTK_Logic.process_user_Fight_con(req, rps, ses, site);
     }
 
     SanGuoUtil.getRan(500);
     if (state == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("等待对方同意切磋...");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       SanGuoUtil.getRan(500);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(66);
       gpibean.setContent("刷新");
       gpibean.setAct_id(8000);
       gpibean.setP1(qcuser);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       flag = true;
     } else if (state == 1) {
       RequestProcess.sendMsgBox(rps, "气血值为0,不能切磋");
     } else if (state != 2)
     {
       if (state == 3) {
         RequestProcess.sendMsgBox(rps, "你目前是组队状态,只能队长才能发起切磋");
       }
       else if (state == 4) {
         RequestProcess.sendMsgBox(rps, "对方已向您发起切磋,请等待.");
       } else if (state == 5) {
         RequestProcess.sendMsgBox(rps, "你银两不够,不能切磋.");
       } else if (state == 6) {
         RequestProcess.sendMsgBox(rps, "对方已离开此场景,不能与对方切磋");
       } else if (state == 7) {
         RequestProcess.send_Site_Npc_List(req, rps, ses, site);
         RequestProcess.sendUserInfo(req, rps, ses);
         RequestProcess.sendSiteInfo(req, rps, ses);
         RequestProcess.sendChat_Short(req, rps, ses, site);
         RequestProcess.sendMsgBox(rps, "对方拒绝与你切磋");
       } else if (state == 8) {
         RequestProcess.send_Site_Npc_List(req, rps, ses, site);
         RequestProcess.sendUserInfo(req, rps, ses);
         RequestProcess.sendSiteInfo(req, rps, ses);
         RequestProcess.sendChat_Short(req, rps, ses, site);
         RequestProcess.sendMsgBox(rps, "对方不在线,不能切磋");
       } else if (state == 9) {
         RequestProcess.sendMsgBox(rps, "您已经向对方发起切磋,请等待.");
       } else if (state == 200) {
         RequestProcess.send_Site_Npc_List(req, rps, ses, site);
         RequestProcess.sendUserInfo(req, rps, ses);
         RequestProcess.sendSiteInfo(req, rps, ses);
         RequestProcess.sendChat_Short(req, rps, ses, site);
         RequestProcess.sendMsgBox(rps, "对方在规定时间内没加入战斗,本次战斗无效");
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_npc_watiPK(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int pkuser = req.getP1();
     int act1 = req.getP2();
     String act = "";
     if (act1 == 1) {
       act = "fight";
     }
 
     boolean flag = true;
 
     gpPack.setPage_id(8001);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("PK战");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     int state = 0;
     if ((act != null) && (pkuser > 0)) {
       state = FightSessionManager.initePkInvite(ses.getSid(), pkuser, site.getId());
     }
     if ((state == 0) && 
       ((state = FightSessionManager.waitEnterPk(ses.getSid())) == 2)) {
       MTK_Logic.process_user_Fight_con(req, rps, ses, site);
       SiteLogic.updateSiteUserXyState(ses.getRoleid(), User.getX(ses.getSid()), User.getY(ses.getSid()), 4);
       flag = false;
     }
 
     if (state == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("等待对方进入PK...");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(66);
       gpibean.setContent("刷新");
       gpibean.setAct_id(8001);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (state == 1) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "气血值为0,不能战斗");
     }
     else if (state != 2)
     {
       if (state == 3) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "你目前是组队状态,只能队长才能发起战斗");
       }
       else if (state == 5)
       {
         flag = false;
         MTK_Logic.process_user_Fight_con(req, rps, ses, site);
       }
       else if (state == 6) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "对方已离开此场景,不能PK对方");
       }
       else if (state == 7) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "对方级别小于20级,不能PK对方");
       }
       else if (state == 8) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "你已超过PK标志5次,不能再对其它玩家进行PK,被别的玩家PK一次可减少一个标志");
       }
       else if (state == 9) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "对方现在有5个被pk标志处于被保护状态无法成为pk目标.");
       }
       else if (state == 10) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的级别小于20级,不能PK对方");
       } else if (state == 20) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "小于20级不能发起PK.");
       }
       else if (state == 200) {
         flag = false;
         RequestProcess.send_Site_Npc_List(req, rps, ses, site);
         RequestProcess.sendUserInfo(req, rps, ses);
         RequestProcess.sendSiteInfo(req, rps, ses);
         RequestProcess.sendChat_Short(req, rps, ses, site);
         RequestProcess.sendMsgBox(rps, "对方在规定时间内没加入战斗,本次战斗无效");
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_npc_sfbjWaitPk(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int pkuser = req.getP1();
     int act1 = req.getP2();
     int goodsid = req.getP3();
     String act = "";
     if (act1 == 1) {
       act = "fight";
     }
     boolean flag = true;
 
     gpPack.setPage_id(1413);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("追杀");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     int state = 0;
     if ((act != null) && (pkuser > 0))
     {
       state = FightSessionManager.initSfBjPkInvite(ses.getSid(), pkuser, goodsid, site.getId());
     }
     if ((state == 0) && 
       ((state = FightSessionManager.waitEnterPk(ses.getSid())) == 2)) {
       if (goodsid == 257) {
         Goods_Logic.userAddGoods(ses.getRoleid(), 257, -1, 2);
       }
       MTK_Logic.process_user_Fight_con(req, rps, ses, site);
       flag = false;
     }
 
     if (state == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("等待对方进入PK...");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       SanGuoUtil.getRan(500);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(66);
       gpibean.setContent("刷新");
       gpibean.setAct_id(1413);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (state == 1) {
       RequestProcess.sendMsgBox(rps, "气血值为0,不能战斗");
       flag = false;
     } else if (state != 2)
     {
       if (state == 3) {
         RequestProcess.sendMsgBox(rps, "你目前是组队状态,只能队长才能发起战斗");
         flag = false;
       } else if (state == 5) {
         MTK_Logic.process_user_Fight_con(req, rps, ses, site);
         flag = false;
       } else if (state == 6) {
         RequestProcess.sendMsgBox(rps, "对方已离开此场景,不能PK对方");
         flag = false;
       } else if (state == 60) {
         RequestProcess.sendMsgBox(rps, "当前场景不支持PK");
         flag = false;
       } else if (state == 7) {
         RequestProcess.sendMsgBox(rps, "对方级别小于20级,不能PK对方");
         flag = false;
       } else if (state == 8) {
         RequestProcess.sendMsgBox(rps, "你已超过PK标志5次,不能再对其它玩家进行PK,被别的玩家PK一次可减少一个标志");
         flag = false;
       } else if (state == 9) {
         RequestProcess.sendMsgBox(rps, "对方现在有5个被pk标志处于被保护状态无法成为pk目标.");
         flag = false;
       } else if (state == 10) {
         RequestProcess.sendMsgBox(rps, "你还没有达到20级,不能PK对方.");
         flag = false;
       } else if (state == 11) {
         RequestProcess.sendMsgBox(rps, "对方不是您的仇人,不能使用诛仙剑.");
         flag = false;
       } else if (state == 200) {
         RequestProcess.send_Site_Npc_List(req, rps, ses, site);
         RequestProcess.sendUserInfo(req, rps, ses);
         RequestProcess.sendSiteInfo(req, rps, ses);
         RequestProcess.sendChat_Short(req, rps, ses, site);
         RequestProcess.sendMsgBox(rps, "对方在规定时间内没加入战斗,本次战斗无效");
         flag = false;
       }
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestNpc
 * JD-Core Version:    0.6.2
 */