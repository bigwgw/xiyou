 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.GameChiBi;
 import com.game.xiyou.bean.GameChiBiRnd;
 import com.game.xiyou.bean.GameChiBiRole;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.db.GameChiBiDAO;
 import com.game.xiyou.db.GameExpDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 
 
 public class RequestGameChiBi
 {
   public static synchronized void send_game_chibi_main(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if (FunctionSettingLogic.getHDStateFromMaster(140)) {
       RequestProcess.sendMsgBox(rps, "该功能暂未开放,敬请期待.");
       return;
     }
     if (SanGuoUtil.SYS_IS_BUSY) {
       RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
       return;
     }
     int iSide = 0;
     int iBet = 0;
     String strRtn = null;
     String strInput = null;
     String sideStr = null;
     String showStr = null;
     String reportStr = null;
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(4430);
     gpPack.setPage_type(1);
     gpPack.setTitle("三界斗");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     VipRoleInfo vip = null;
     if (User.getLvl(ses.getSid()) < 20) {
       vip = VipLogic.getUserVipInfo(ses.getRoleid());
     }
     if ((User.getLvl(ses.getSid()) < 20) && ((vip == null) || ((vip != null) && (vip.getLevel() < 3)))) {
       RequestProcess.sendMsgBox(rps, "您还没有达到20，不能参与猜猜猜，请抓紧升级吧，您也可以成为vip3,将不需要达到20级可参与此功能");
       return;
     }
 
     reportStr = GameChiBi.getReport(0);
     iSide = req.getP1();
     if (User.isFight(ses.getSid())) {
       RequestProcess.sendMsgBox(rps, "您有一场战斗正在进行中,不能使用娱乐场功能.");
       return;
     }
     int type = req.getP2();
     if (type == 2)
     {
       long lastacttime = 0L;
       try {
         lastacttime = ((Long)ses.getAttribute("award_exp_time")).longValue();
       } catch (Exception localException1) {
       }
       if (System.currentTimeMillis() - lastacttime < 5000L) {
         RequestProcess.sendMsgBox(rps, "操作太快,请稍后再试");
         return;
       }
       ses.setAttribute("award_exp_time", Long.valueOf(System.currentTimeMillis()));
       GameChiBiRole role = GameChiBiDAO.getUserAwardSilver(ses.getRoleid());
       if ((role != null) && (role.getAward() == 1)) {
         User.reloadUserRole(role.getRoleId());
         GameChiBiDAO.updateUserAwardExpState(role.getWagerId());
         RoleDAO.updateRoleAtt(role.getRoleId(), role.getBonusGold(), "update xiyou_user_role set gold = gold + ? where id = ?");
         RoleDAO.updateRoleAtt(role.getRoleId(), role.getBonusSilver(), "update xiyou_user_role set silver = silver + ? where id = ?");
         FluctuantCache.getInstance().terminateCacheObject("SGgetUserRoleBuf|" + role.getRoleId());
         UserRole ur = User.reloadUserRole(role.getRoleId());
         if (ur != null) {
           GameExpDAO.saveLog_Exp(role.getRoleId(), role.getBonusSilver(), ur.getSilver(), 1);
         }
         ChatLogic.addSystemMessage(role.getRoleId(), "恭喜您成功领取战利品" + role.getBonusGold() + "金砖，"+role.getBonusSilver() + "银两.");
         if (User.playerUpgrade(ses.getSid())) {
           ChatLogic.addSystemMessage(role.getRoleId(), "恭喜您通过娱乐小游戏的胜利获得" + role.getBonusSilver() + "银两值奖励，您的级别提升到" + User.getLvl(role.getRoleId()) + "级");
         }
         RequestProcess.sendMsgBox(rps, "恭喜您成功领取战利品" + role.getBonusGold() + "金砖，"+role.getBonusSilver() + "银两.");
       } else {
         RequestProcess.sendMsgBox(rps, "您没有战利品可领取.");
         return;
       }
     }
     if ((iSide < 4) && (iSide > 0))
     {
       if (1 == iSide)
       {
         strInput = req.getP_str1();
       }
       else if (2 == iSide)
       {
         strInput = req.getP_str2();
       }
       else
       {
         strInput = req.getP_str3();
       }
 
       if ((strInput != null) && (!strInput.equals("")))
       {
         try
         {
           iBet = Integer.parseInt(strInput.trim());
         }
         catch (Exception e)
         {
           e.printStackTrace();
         }
       }
       long lastacttime = 0L;
       try {
         lastacttime = ((Long)ses.getAttribute("zhiyuantime")).longValue();
       } catch (Exception localException2) {
       }
       if (System.currentTimeMillis() - lastacttime > 5000L) {
         ses.setAttribute("zhiyuantime", Long.valueOf(System.currentTimeMillis()));
         strRtn = GameChiBi.reinforce(ses, iSide, iBet,req.getP3());
       } else {
         strRtn = "操作太快,请稍后再试";
       }
       if (strRtn != null)
       {
         RequestProcess.sendMsgBox(rps, strRtn);
       }
       else
       {
         reportStr = GameChiBi.getReport(iSide);
       }
     }
 
     String leavingTimeStr = GameChiBi.getEndLeavingTime();
     int curRndNum = GameChiBi.getCurRndNum();
     String strShow = new String();
     if (leavingTimeStr == null)
     {
       strShow = "第" + curRndNum + "次三界斗进行中,马上分胜负了,请求增援";
     }
     else
     {
       strShow = "第" + curRndNum + "次三界斗进行中,还有" + leavingTimeStr + "决出胜负,请求增援！";
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent(strShow);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent(reportStr);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList<GameChiBiRole> supplyList = GameChiBi.getSideSupply(curRndNum);
     if ((supplyList != null) && (supplyList.size() != 0))
     {
       for (GameChiBiRole curRole : supplyList)
       {
         sideStr = GameChiBi.getSideStr(curRole.getSide());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(sideStr + "目前军资" +curRole.getGold() + "金砖，"+ curRole.getSilver() + "银两");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("刷新");
     gpibean.setAct_id(4430);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (GameChiBiDAO.getUserAwardSilver(ses.getRoleid()) != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(65);
       gpibean.setContent("领取战利品");
       gpibean.setAct_id(4430);
       gpibean.setP2(2);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(65);
       gpibean.setContent("增援金砖");
       gpibean.setAct_id(4431);
       gpibean.setP1(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean); 
       
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(65);
       gpibean.setContent("增援银两");
       gpibean.setAct_id(4431);
       gpibean.setP1(2);
       gpPack.list.add(gpibean);
       
     }
 
     supplyList = GameChiBi.getUserRndWager(ses.getRoleid(), curRndNum);
     if ((supplyList != null) && (supplyList.size() != 0))
     {
       for (GameChiBiRole curRole : supplyList)
       {
         sideStr = GameChiBi.getSideStr(curRole.getSide());
         if (sideStr != null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("已增援" + sideStr + curRole.getGold() + "金砖，"+curRole.getSilver() + "银两");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
     }
     iSide = GameChiBi.getRndResult(curRndNum - 1);
     if (iSide == 0)
     {
       showStr = "暂时未决出胜败";
     }
     else
     {
       sideStr = GameChiBi.getSideStr(iSide);
       showStr = "上次战事" + sideStr + "胜";
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent(showStr);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("战利品排行");
     gpibean.setAct_id(4433);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("历史查询");
     gpibean.setAct_id(4434);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("声援记录");
     gpibean.setAct_id(4435);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("奖励排行");
     gpibean.setAct_id(4432);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("游戏说明");
     gpibean.setAct_id(4436);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_game_chibi_reinforce(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     UserRole ur = User.getUserRole(ses.getSid());
     if (ur == null) {
       RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
       return;
     }
     if (GameChiBiDAO.getUserAwardSilver(ses.getRoleid()) != null) {
       RequestProcess.sendMsgBox(rps, "您有战利品未领取,请先领取.");
       return;
     }
     int iCnt = 0;
     int avilableExp=0;
     String sideStr = null;
     String strType = null;
     String strNum = null;
     MyGoodsBean mgb = null;
     int type = req.getP1();
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     if(type==1) {
    	 strType = "金砖";
         strNum = "100";
         avilableExp = ur.getGold();
     }else if(type==2){
    	 strType = "银两";
         strNum = "10000";
         avilableExp = ur.getSilver();
     }
      
     if (avilableExp < 0) {
       avilableExp = 0;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("增援某势力的数额不能超过1000金砖，100000银两");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpPack.setPage_id(4431);
     gpPack.setPage_type(2);
     gpPack.setTitle("增援" + strType);
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(4430);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("您当前可用"+strType+"为: " + avilableExp);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("为您支持的一方增援" + strType);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     for (iCnt = 0; iCnt < 3; iCnt++)
     {
       sideStr = GameChiBi.getSideStr(iCnt + 1);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(sideStr);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent(strNum);
       gpibean.setP1(6);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("增援");
       gpibean.setAct_id(4430);
       gpibean.setP1(iCnt + 1);
       gpibean.setP3(type);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("您目前已增援:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     int curRndNum = GameChiBi.getCurRndNum();
     ArrayList<GameChiBiRole> supplyList = GameChiBi.getUserRndWager(ses.getRoleid(), curRndNum);
     if ((supplyList != null) && (supplyList.size() != 0))
     {
       for (GameChiBiRole curRole : supplyList)
       {
         sideStr = GameChiBi.getSideStr(curRole.getSide());
         if (sideStr != null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(sideStr + curRole.getGold() + "金砖，"+curRole.getSilver() + "银两");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
     }
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_game_chibi_winner(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int pAGE_COUNT = 50;
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(4432);
     gpPack.setPage_type(2);
     gpPack.setTitle("奖励排行");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(4430);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList rankingList = GameChiBi.getUserRankingList();
     if ((rankingList == null) || (rankingList.size() == 0))
     {
       RequestProcess.sendMsgBox(rps, "暂时没有排名");
       return;
     }
 
     int N = 0;
     if (rankingList.size() % pAGE_COUNT > 0)
     {
       N = rankingList.size() / pAGE_COUNT;
       N++;
     }
     else
     {
       N = rankingList.size() / pAGE_COUNT;
     }
 
     int pageid = req.getP5();
     if (pageid >= N)
     {
       pageid = 0;
     }
 
     if (N > 1)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(4432);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int start = pAGE_COUNT * pageid;
     for (int i = start; (i < start + pAGE_COUNT) && (i < rankingList.size()); i++)
     {
       GameChiBiRole curRole = (GameChiBiRole)rankingList.get(i);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(Integer.toString(i + 1) + ":" + TempLogic.getUserName(curRole.getRoleId()));
       gpibean.setAct_id(780);
       gpibean.setP1(curRole.getRoleId());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(curRole.getBonusGold() + "金砖，"+curRole.getBonusSilver() + "银两");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_game_chibi_round_winner(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int pAGE_COUNT = 50;
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(4433);
     gpPack.setPage_type(2);
     gpPack.setTitle("战利品排行");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(4430);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int curRndNum = GameChiBi.getCurRndNum();
     ArrayList rankingList = GameChiBi.getUserRndRankingList(curRndNum - 1);
     if ((rankingList == null) || (rankingList.size() == 0))
     {
       RequestProcess.sendMsgBox(rps, "暂时没有排名");
       return;
     }
 
     int N = 0;
     if (rankingList.size() % pAGE_COUNT > 0)
     {
       N = rankingList.size() / pAGE_COUNT;
       N++;
     }
     else
     {
       N = rankingList.size() / pAGE_COUNT;
     }
 
     int pageid = req.getP5();
     if (pageid >= N)
     {
       pageid = 0;
     }
     if (N > 1)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(4433);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int start = pAGE_COUNT * pageid;
     for (int i = start; (i < start + pAGE_COUNT) && (i < rankingList.size()); i++)
     {
       GameChiBiRole curRole = (GameChiBiRole)rankingList.get(i);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(Integer.toString(i + 1) + ":" + TempLogic.getUserName(curRole.getRoleId()));
       gpibean.setAct_id(780);
       gpibean.setP1(curRole.getRoleId());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(curRole.getBonusGold() + "金砖，"+curRole.getBonusSilver() + "银两");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_game_chibi_round_record(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int pAGE_COUNT = 50;
     String sideStr = null;
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(4434);
     gpPack.setPage_type(2);
     gpPack.setTitle("历史查询");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(4430);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList rndList = GameChiBi.getRndList();
     if ((rndList == null) || (rndList.size() == 0))
     {
       RequestProcess.sendMsgBox(rps, "暂时没有记录");
       return;
     }
 
     int N = 0;
     if (rndList.size() % pAGE_COUNT > 0)
     {
       N = rndList.size() / pAGE_COUNT;
       N++;
     }
     else
     {
       N = rndList.size() / pAGE_COUNT;
     }
 
     int pageid = req.getP5();
     if (pageid >= N)
     {
       pageid = 0;
     }
 
     if (N > 1)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(4434);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int start = pAGE_COUNT * pageid;
     for (int i = start; (i < start + pAGE_COUNT) && (i < rndList.size()); i++)
     {
       GameChiBiRnd curRnd = (GameChiBiRnd)rndList.get(i);
 
       sideStr = GameChiBi.getSideStr(curRnd.getResult());
       if (sideStr != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("第" + curRnd.getRndNum() + "次三界斗" + sideStr + "胜,共获得战利品" + curRnd.getBonusGoldSum() + "金砖，"+curRnd.getBonusSilverSum() + "银两");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_game_chibi_wager_record(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int pAGE_COUNT = 50;
     int pageid = req.getP5();
     int gpiBeanType = 0;
     String sideStr = null;
     String resultStr = null;
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(4435);
     gpPack.setPage_type(2);
     gpPack.setTitle("增援记录");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(4430);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = GameChiBi.getUserWagerRcd(ses.getRoleid(), pageid);
     if ((list == null) || (list.size() == 0))
     {
       RequestProcess.sendMsgBox(rps, "暂时没有记录");
       return;
     }
 
     int N = 0;
     if (list.size() % pAGE_COUNT > 0)
     {
       N = list.size() / pAGE_COUNT;
       N++;
     }
     else
     {
       N = list.size() / pAGE_COUNT;
     }
 
     if (pageid >= N)
     {
       pageid = 0;
     }
 
     if (N > 1)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(4435);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int start = pAGE_COUNT * pageid;
     for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
     {
       GameChiBiRole curRole = (GameChiBiRole)list.get(i);
       if (curRole == null)
       {
         break;
       }
 
       if (GameChiBi.getCurRndNum() == curRole.getRndNum())
       {
         resultStr = "待定";
         gpiBeanType = 10;
       }
       else if (curRole.getBonusSilver() == 0)
       {
         resultStr = "战败";
         gpiBeanType = 10;
       }
       else
       {
         resultStr = "胜利";
         gpiBeanType = 12;
       }
 
       sideStr = GameChiBi.getSideStr(curRole.getSide());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(gpiBeanType);
       gpibean.setContent("第" + curRole.getRndNum() + "次三界斗,增援" + sideStr + curRole.getGold() + "金砖，"+curRole.getSilver() + "银两" + resultStr);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_game_chibi_comments(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(4436);
     gpPack.setPage_type(2);
     gpPack.setTitle("游戏说明");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
     gpPack.setRtn_act_id(4430);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     /*if(ses.getRoleid()==2991) {
    	 gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(16);
         gpibean.setContent("下把即开："+GameChiBi.getSideStr(GameChiBi.getWinSide_two(GameChiBi.getCurRndNum())));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
     }*/
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.每次战事为10分钟.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.您可以选择向自己喜欢的势力支援军资进行征兵,以助其获取最终战争胜利.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("3.您所支援的势力如果获取了战争胜利,作为战胜方,您可以获得支援军资的2.7倍战利品.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("4.每次只能选择一个势力进行增援.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("5.声明：比赛结果会受天时,地利,人和影响,不保证任何势力肯定获胜或失败.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("6.任意势力的开奖几率都是一样的,均约等于33.3%.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("注:禁止利用游戏进行赌博");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestGameChiBi
 * JD-Core Version:    0.6.2
 */