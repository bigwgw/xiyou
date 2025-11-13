 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MAF_Cortege_Brief;
 import com.game.xiyou.bean.MAF_FightResult;
 import com.game.xiyou.bean.MAF_Player;
 import com.game.xiyou.bean.MAF_Player_Brief;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.MAF_Logic;
 import com.game.xiyou.logic.MAF_Single_Logic;
 import com.game.xiyou.logic.SubAreaLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.Change_dst_ID;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.sjgo5.forum.Util;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestMAF_Single
 {
   public static int send_arena_index(SanguoRequest req, Session ses, GLN_Page_Pack gpPack)
   {
     String strTime = null;
 
     if (!SanGuoUtil.has_MAF_Single) {
       return 0;
     }
 
     if (MAF_Single_Logic.isRunning()) {
       return 2;
     }
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     if (MAF_Single_Logic.getCurMatchMode() == 0)
       gpibean.setContent("乾坤武斗大会");
     else {
       gpibean.setContent("金戈铁马第二战");
     }
     gpibean.setAct_id(4440);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (MAF_Single_Logic.isStartDate()) {
       strTime = MAF_Single_Logic.getStartLeavingTime();
     }
     else if (MAF_Single_Logic.getCurMatchMode() == 0)
       strTime = "每月第一天比赛";
     else {
       strTime = "金戈铁马第二天";
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(strTime);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     return 1;
   }
 
   public static void send_main(SanguoRequest req, SanguoResponse rps, Session ses) {
     int actType = req.getP1();
     int listType = req.getP2();
     String strSubAreaName = null;
     String strFight = null;
     String strRank = null;
     ArrayList list = null;
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     gpPack.setPage_id(1152);
     gpPack.setPage_type(1);
     if (MAF_Single_Logic.getCurMatchMode() == 0)
       gpPack.setTitle("乾坤斗法大会");
     else {
       gpPack.setTitle("金戈铁马第二战");
     }
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (1 == actType) {
       Change_dst_ID dst = new Change_dst_ID();
       dst.setNew_dst_id(MAF_Single_Logic.getServer());
       dst.setAct_id(3);
       dst.setP1(SanGuoUtil.SUBAREA_ID);
       dst.setP2(ses.getRoleid());
 
       System.out.println("MAF CLIENT DEBUG:RequestMAF_Single.send_main:server id = " + dst.getNew_dst_id());
       rps.bufHT.put(Integer.valueOf(5), dst);
       return;
     }
 
     if (2 == actType)
     {
       if (FunctionSettingLogic.getHDStateFromMaster(44)) {
         if (SanGuoUtil.getMerId() == 6)
           MAF_Single_Logic.prizeForSkyKuaNian2017(req.getAccount_id(), ses.getRoleid(), rps, gpPack);
         else if (SanGuoUtil.getMerId() == 7)
           MAF_Single_Logic.prizeForZYKuaNian2017(req.getAccount_id(), ses.getRoleid(), rps, gpPack);
       }
       else {
         MAF_Single_Logic.prize(ses.getRoleid(), rps, gpPack);
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
     GLN_Page_Item_Bean gpibean;
     if (MAF_Single_Logic.isRunning()) {
       if (MAF_Single_Logic.getCurMatchMode() == 0) {
         GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("第" + MAF_Single_Logic.getCurMatchTimes() + "届,第" + MAF_Single_Logic.getCurMatchRnd() + "天");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       String refreshLeavingTime = SanGuoUtil.getLeavingTime(Util.formatTime(MAF_Single_Logic.getRefreshTime(), "yyyy-MM-dd HH:mm:ss"));
       if ((refreshLeavingTime != null) && (refreshLeavingTime.length() != 0)) {
         GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent(" " + refreshLeavingTime + "更新");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent(" 刷 新 ");
       gpibean.setAct_id(4440);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (MAF_Single_Logic.getCurMatchMode() == 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("历届榜单");
         gpibean.setAct_id(4446);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("奖励说明");
       gpibean.setAct_id(4442);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("比赛规则");
       gpibean.setAct_id(4441);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(99);
       gpibean.setContent("");
       gpibean.setAct_id(0);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(MAF_Single_Logic.getStartLeavingTime());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent(" 刷 新 ");
       gpibean.setAct_id(4440);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (MAF_Single_Logic.getCurMatchMode() == 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("历届榜单");
         gpibean.setAct_id(4446);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("奖励说明");
       gpibean.setAct_id(4442);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("比赛规则");
       gpibean.setAct_id(4441);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(99);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (MAF_Single_Logic.allowPrize(ses.getRoleid())) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("领取奖励");
         gpibean.setAct_id(4440);
         gpibean.setP1(2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         rps.bufHT.put(Integer.valueOf(600), gpPack);
         return;
       }
     }
 
     if (1 == MAF_Single_Logic.getCurMatchMode()) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(18);
       gpibean.setContent("我区" + MAF_Single_Logic.getMyAreaPoint(MAF_Single_Logic.getCurMatchTimes()) + "胜");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("VS");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(18);
       gpibean.setContent("对方" + MAF_Single_Logic.getOppAreaPoint(MAF_Single_Logic.getCurMatchTimes()) + "胜");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (listType == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("全部选手名次");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(56);
       gpibean.setContent("本区选手名次");
       gpibean.setIs_NewLine(0);
       gpibean.setAct_id(req.getAct_id());
       gpibean.setP1(req.getP1());
       gpibean.setP2(1);
       gpibean.setP5(req.getP5());
       gpPack.list.add(gpibean);
 
       strRank = "";
       list = MAF_Single_Logic.getWinnerList(MAF_Single_Logic.getCurMatchTimes());
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(56);
       gpibean.setContent("全部选手名次");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(req.getAct_id());
       gpibean.setP1(req.getP1());
       gpibean.setP2(0);
       gpibean.setP5(req.getP5());
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("本区选手名次");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       strRank = "总";
       list = MAF_Single_Logic.getSubAreaWinnerList(MAF_Single_Logic.getCurMatchTimes());
     }
 
     if ((list == null) || (list.size() == 0)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有排名信息");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       RequestProcess.sendCancelQRTN(rps);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     for (int i = 0; i < list.size(); i++) {
       MAF_Player curUser = (MAF_Player)list.get(i);
       if (curUser != null)
       {
         if (curUser.getId() == ses.getRoleid()) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(strRank + curUser.getOrder());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           strSubAreaName = SubAreaLogic.getMafSubAreaName(curUser.getSubAreaId());
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(18);
           gpibean.setContent(strSubAreaName);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(26);
           gpibean.setContent(Integer.toString(curUser.getLvl()));
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(26);
           gpibean.setContent(curUser.getName());
           gpibean.setAct_id(4444);
           gpibean.setP1(curUser.getId());
           gpibean.setP2(curUser.getSubAreaId());
           gpibean.setP5(req.getAct_id());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           if (curUser.getSum_times() == 0)
             strFight = "未参战";
           else {
             strFight = curUser.getSum_win_cnt() + "胜" + (curUser.getSum_times() - curUser.getSum_win_cnt()) + "负";
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(75);
           gpibean.setContent(strFight);
           gpibean.setAct_id(4445);
           gpibean.setP1(curUser.getId());
           gpibean.setP2(curUser.getSubAreaId());
           gpibean.setP3(MAF_Single_Logic.getCurMatchTimes());
           gpibean.setP5(req.getAct_id());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
 
     }
 
     int N = 0;
     int pageid = req.getP5();
     int pAGE_COUNT = 50;
 
     if (list.size() % pAGE_COUNT > 0) {
       N = list.size() / pAGE_COUNT;
       N++;
     } else {
       N = list.size() / pAGE_COUNT;
     }
 
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("更多");
       gpibean.setAct_id(4440);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int start = pAGE_COUNT * pageid;
     for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++) {
       MAF_Player curUser = (MAF_Player)list.get(i);
       if (curUser != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(strRank + curUser.getOrder());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         strSubAreaName = SubAreaLogic.getMafSubAreaName(curUser.getSubAreaId());
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent(strSubAreaName);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(26);
         gpibean.setContent(Integer.toString(curUser.getLvl()));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(26);
         gpibean.setContent(curUser.getName());
         gpibean.setAct_id(4444);
         gpibean.setP1(curUser.getId());
         gpibean.setP2(curUser.getSubAreaId());
         gpibean.setP5(req.getAct_id());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         if (curUser.getSum_times() == 0)
           strFight = "未参战";
         else {
           strFight = curUser.getSum_win_cnt() + "胜" + (curUser.getSum_times() - curUser.getSum_win_cnt()) + "负";
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(75);
         gpibean.setContent(strFight);
         gpibean.setAct_id(4445);
         gpibean.setP1(curUser.getId());
         gpibean.setP2(curUser.getSubAreaId());
         gpibean.setP3(MAF_Single_Logic.getCurMatchTimes());
         gpibean.setP5(req.getAct_id());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
     RequestProcess.sendCancelQRTN(rps);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_comments(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(4441);
     gpPack.setPage_type(1);
     gpPack.setTitle("活动规则");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(4440);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.乾坤武斗大会参加资格要求为活动举办之前一个月的各区斗将月榜前50名玩家。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.比赛时间为赛期内每天22点-23点。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("3.每天每个选手最多可进行15场战斗。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("4.获胜次数越高越快者，排名越靠前。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("5.三天比赛结束，按总积分确定最终名次。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("6.玩家在比赛场地中使用的药品由汉风游戏免费提供。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("7.玩家在进入比赛场地后将不能改变自身的装备,仙宠。请各位入场前仔细检查自己的装备。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static GLN_Page_Item_Bean addItemBean(int type, String content)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(type);
     gpibean.setContent(content);
     gpibean.setIs_NewLine(1);
 
     return gpibean;
   }
 
   public static void send_award(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(4442);
     gpPack.setPage_type(1);
     gpPack.setTitle("活动奖励");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(4440);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (FunctionSettingLogic.getHDStateFromMaster(44)) {
       if (SanGuoUtil.getMerId() == 6) {
         gpPack.list.add(addItemBean(10, "1.冠军:现金大奖二千元"));
         gpPack.list.add(addItemBean(10, "2.亚军:现金大奖一千元"));
         gpPack.list.add(addItemBean(10, "3.季军:现金大奖五百元"));
         gpPack.list.add(addItemBean(10, "4.4-10名：每人300元汉风券"));
         gpPack.list.add(addItemBean(10, "5.11-30名：每人200元汉风券"));
         gpPack.list.add(addItemBean(10, "6.31-100名：每人100元汉风券"));
         gpPack.list.add(addItemBean(10, "7.101-500名：每人20元汉风券"));
         gpPack.list.add(addItemBean(10, "8.比赛次数满20次,但未进入前500名的,有100人随机获得2000金砖"));
         gpPack.list.add(addItemBean(10, "9.所有参赛者,每参加一场比赛战胜可获得20次标准战斗经验值,战败10次（级别封顶者无效）"));
       } else if (SanGuoUtil.getMerId() == 7) {
         gpPack.list.add(addItemBean(10, "1.冠军:现金大奖二千元"));
         gpPack.list.add(addItemBean(10, "2.亚军:现金大奖一千元"));
         gpPack.list.add(addItemBean(10, "3.季军:现金大奖五百元"));
         gpPack.list.add(addItemBean(10, "4.4-10名：每人300元汉风券"));
         gpPack.list.add(addItemBean(10, "5.11-30名：每人200元汉风券"));
         gpPack.list.add(addItemBean(10, "6.31-100名：每人100元汉风券"));
         gpPack.list.add(addItemBean(10, "7.101-500名：每人20元汉风券"));
         gpPack.list.add(addItemBean(10, "8.比赛次数满20次,但未进入前500名的,有100人随机获得2000金砖"));
         gpPack.list.add(addItemBean(10, "9.所有参赛者,每参加一场比赛战胜可获得20次标准战斗经验值,战败10次（级别封顶者无效）"));
       }
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1.冠军：30000金砖,10级宝石1块");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2.亚军：20000金砖,10级宝石1块");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3.季军：10000金砖,10级宝石1块");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4.4-16名：5000金砖,9级宝石1块");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5.17-32名：2000金砖,8级宝石1块");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("6.比赛次数满20次,但未进入前32名的,有50人随机获得2000金砖");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("7.所有参赛者,每参加一场比赛战胜可获得20次标准战斗经验值,战败10次（级别封顶者无效）");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_playerInfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int roleid = req.getP1();
     int areaid = req.getP2();
     int lastpage = req.getP5();
     int iCnt = 0;
     boolean bFlagCortege = false;
     String strTransform = "";
 
     if ((areaid <= 0) || (roleid <= 0)) {
       RequestProcess.sendMsgBox(rps, "没有该玩家");
       System.out.println("MAF CLIENT DEBUG:RequestMAF_Single.send_playerInfo:invlid input parameter. area id = " + areaid + " role id = " + 
         roleid);
       return;
     }
 
     MAF_Player_Brief user = MAF_Logic.getMasterPlayerBrief(areaid, roleid);
     if (user == null) {
       RequestProcess.sendMsgBox(rps, "没有该玩家");
       System.out.println("MAF CLIENT DEBUG:RequestMAF_Single.send_playerInfo:invlid input parameter. area id = " + areaid + " role id = " + 
         roleid);
       return;
     }
 
     String strAreaName = SubAreaLogic.getMafSubAreaName(areaid);
     if ((strAreaName == null) || (strAreaName.length() <= 0)) {
       RequestProcess.sendMsgBox(rps, "没有该玩家");
       System.out.println("MAF CLIENT DEBUG:RequestMAF_Single.send_playerInfo:invlid input parameter. area id = " + areaid + " role id = " + 
         roleid);
       return;
     }
 
     strTransform = "";
     if (user.getPlayer_transform() > 0) {
       strTransform = "(" + user.getPlayer_transform() + "转)";
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     gpPack.setPage_id(4444);
     gpPack.setPage_type(1);
     gpPack.setPage_style(6);
     gpPack.setImgId(0);
     gpPack.setTitle(strAreaName + "-" + strTransform + user.getName() + "(" + user.getRoleId() + ")");
 
     gpPack.setRtn_act_id(lastpage);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent(user.getLvl() + user.getType() + user.getFightStyle());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("仙宠:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     for (iCnt = 0; iCnt < 3; iCnt++) {
       MAF_Cortege_Brief cortege = user.getCorteg(iCnt);
       if ((cortege.getName() != null) && (cortege.getName().length() > 0) && (!cortege.getName().equals("NULL")))
       {
         strTransform = "";
         if (cortege.getTransform() > 0) {
           strTransform = "(" + cortege.getTransform() + "转)";
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent(strTransform + cortege.getName() + cortege.getLvl() + cortege.getFightStyle());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
         bFlagCortege = true;
       }
     }
     if (!bFlagCortege) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("无");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("坐骑:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (user.getHorseName() == null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("无");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       strTransform = "";
       if (user.getHorse_transform() > 0) {
         strTransform = "(" + user.getHorse_transform() + "转)";
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(strTransform + user.getHorseName() + user.getHorseLvl());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_player_fight_log(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int roleid = req.getP1();
     int areaid = req.getP2();
     int game_times = req.getP3();
     int lastpage = req.getP5();
     int gpiType = 0;
     int opponentAreaId = 0;
     int opponentId = 0;
     String strRes = null;
     String strName = null;
     String strAreaName = null;
 
     if ((areaid <= 0) || (roleid <= 0)) {
       RequestProcess.sendMsgBox(rps, "没有该玩家");
       System.out.println("MAF SERVER DEBUG:RequestMAF_Single.send_playerInfo:invlid input parameter. area id = " + areaid + " role id = " + 
         roleid);
       return;
     }
 
     ArrayList list = MAF_Logic.getMasterPlayerFightLog(areaid, roleid, 1, game_times, MAF_Single_Logic.getCurMatchMode());
     if ((list == null) || (list.size() == 0)) {
       RequestProcess.sendMsgBox(rps, "暂时没有战斗记录");
       System.out.println("MAF SERVER DEBUG:RequestMAF_Single.send_player_fight_log:invlid input parameter. area id = " + areaid + " role id = " + 
         roleid);
       return;
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     gpPack.setPage_id(4445);
     gpPack.setPage_type(1);
     gpPack.setPage_style(3);
     gpPack.setImgId(0);
     gpPack.setTitle("战斗记录");
 
     gpPack.setRtn_act_id(lastpage);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     for (MAF_FightResult fr : list) {
       if (fr.getP1() == roleid) {
         opponentAreaId = fr.getArea_id2();
         opponentId = fr.getP2();
         strName = fr.getName2();
         strAreaName = SubAreaLogic.getMafSubAreaName(fr.getArea_id2());
       } else {
         opponentAreaId = fr.getArea_id1();
         opponentId = fr.getP1();
         strName = fr.getName1();
         strAreaName = SubAreaLogic.getMafSubAreaName(fr.getArea_id1());
       }
 
       if (1 == fr.getTurn_id()) {
         gpiType = 12;
       } else if (2 == fr.getTurn_id()) {
         gpiType = 13;
       } else if (3 == fr.getTurn_id()) {
         gpiType = 15;
       } else {
         System.out.println("MAF SERVER DEBUG:RequestMAF_Religion.send_PlayerFightRcd:invalid turn id.");
         continue;
       }
 
       String strTurn = "第" + fr.getTurn_id() + "天";
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(gpiType);
       gpibean.setContent(strTurn);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (fr.getWinnerId() == roleid) {
         strRes = "战胜";
         gpiType = 16;
       } else {
         strRes = "负于";
         gpiType = 18;
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(gpiType);
       gpibean.setContent(strRes);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(strAreaName + "-" + strName + "(" + opponentId + ")");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       MAF_Player_Brief player = MAF_Logic.getMasterPlayerBrief(opponentAreaId, opponentId);
       if (player != null) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent(player.getLvl());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_ranking_log(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int iCnt = 0;
     int gameTimes = req.getP1();
     int listType = req.getP2();
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     String strSubAreaName = null;
     String strFight = null;
     String strRank = null;
     ArrayList list = null;
 
     gpPack.setPage_id(4446);
     gpPack.setPage_type(1);
     gpPack.setPage_style(3);
     gpPack.setImgId(0);
     gpPack.setTitle("历届榜单");
 
     gpPack.setRtn_act_id(4446);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (gameTimes == 0) {
       gpPack.setRtn_act_id(4440);
 
       if (MAF_Single_Logic.getCurMatchTimes() - 1 == 0) {
         GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("暂时没有比赛记录");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         rps.bufHT.put(Integer.valueOf(600), gpPack);
         return;
       }
 
       for (iCnt = MAF_Single_Logic.getCurMatchTimes() - 1; iCnt > 0; iCnt--) {
         MAF_Player champion = MAF_Single_Logic.getChampion(iCnt);
         if (champion != null)
         {
           GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent("第" + iCnt + "届");
           gpibean.setAct_id(4446);
           gpibean.setP1(iCnt);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("(冠军:" + SubAreaLogic.getMafSubAreaName(champion.getSubAreaId()) + "-" + champion.getName() + ")");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
     GLN_Page_Item_Bean gpibean;
     if (listType == 0) {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("全部选手名次");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(56);
       gpibean.setContent("本区选手名次");
       gpibean.setIs_NewLine(0);
       gpibean.setAct_id(req.getAct_id());
       gpibean.setP1(req.getP1());
       gpibean.setP2(1);
       gpibean.setP5(req.getP5());
       gpPack.list.add(gpibean);
 
       strRank = "";
       list = MAF_Single_Logic.getWinnerList(gameTimes);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(56);
       gpibean.setContent("全部选手名次");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(req.getAct_id());
       gpibean.setP1(req.getP1());
       gpibean.setP2(0);
       gpibean.setP5(req.getP5());
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("本区选手名次");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       strRank = "总";
       list = MAF_Single_Logic.getSubAreaWinnerList(gameTimes);
     }
 
     if ((list == null) || (list.size() == 0)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有排名信息");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     for (int i = 0; i < list.size(); i++) {
       MAF_Player curUser = (MAF_Player)list.get(i);
       if (curUser != null)
       {
         if (curUser.getId() == ses.getRoleid()) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(strRank + curUser.getOrder());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           strSubAreaName = SubAreaLogic.getMafSubAreaName(curUser.getSubAreaId());
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(18);
           gpibean.setContent(strSubAreaName);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(26);
           gpibean.setContent(Integer.toString(curUser.getLvl()));
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(26);
           gpibean.setContent(curUser.getName());
           gpibean.setAct_id(4444);
           gpibean.setP1(curUser.getId());
           gpibean.setP2(curUser.getSubAreaId());
           gpibean.setP5(req.getAct_id());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           if (curUser.getSum_times() == 0)
             strFight = "未参战";
           else {
             strFight = curUser.getSum_win_cnt() + "胜" + (curUser.getSum_times() - curUser.getSum_win_cnt()) + "负";
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(75);
           gpibean.setContent(strFight);
           gpibean.setAct_id(4445);
           gpibean.setP1(curUser.getId());
           gpibean.setP2(curUser.getSubAreaId());
           gpibean.setP3(MAF_Single_Logic.getCurMatchTimes());
           gpibean.setP5(req.getAct_id());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
 
     }
 
     int N = 0;
     int pageid = req.getP5();
     int pAGE_COUNT = 50;
 
     if (list.size() % pAGE_COUNT > 0) {
       N = list.size() / pAGE_COUNT;
       N++;
     } else {
       N = list.size() / pAGE_COUNT;
     }
 
     if (pageid >= N) {
       pageid = 0;
     }
 
     int start = pAGE_COUNT * pageid;
     for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++) {
       MAF_Player curUser = (MAF_Player)list.get(i);
       if (curUser != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(strRank + curUser.getOrder());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         strSubAreaName = SubAreaLogic.getMafSubAreaName(curUser.getSubAreaId());
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent(strSubAreaName);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(26);
         gpibean.setContent(Integer.toString(curUser.getLvl()));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(26);
         gpibean.setContent(curUser.getName());
         gpibean.setAct_id(4444);
         gpibean.setP1(curUser.getId());
         gpibean.setP2(curUser.getSubAreaId());
         gpibean.setP5(req.getAct_id());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         if (curUser.getSum_times() == 0)
           strFight = "未参战";
         else {
           strFight = curUser.getSum_win_cnt() + "胜" + (curUser.getSum_times() - curUser.getSum_win_cnt()) + "负";
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(75);
         gpibean.setContent(strFight);
         gpibean.setAct_id(4445);
         gpibean.setP1(curUser.getId());
         gpibean.setP2(curUser.getSubAreaId());
         gpibean.setP3(gameTimes);
         gpibean.setP5(req.getAct_id());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("更多");
       gpibean.setAct_id(4446);
       gpibean.setP1(gameTimes);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestMAF_Single
 * JD-Core Version:    0.6.2
 */