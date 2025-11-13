 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MAF_Cortege_Brief;
 import com.game.xiyou.bean.MAF_FightResult;
 import com.game.xiyou.bean.MAF_Player;
 import com.game.xiyou.bean.MAF_Player_Brief;
 import com.game.xiyou.bean.MAF_Religion_Bean;
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.ReligionPair;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.MAF_Logic;
 import com.game.xiyou.logic.MAF_Religion_Logic;
 import com.game.xiyou.logic.MAF_Single_Logic;
 import com.game.xiyou.logic.ReligionLogic;
 import com.game.xiyou.logic.SubAreaLogic;
 import com.game.xiyou.logic.UserHeadInfo;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.Subarea_Info;
 import com.game.xiyou.sky_module.pack.Change_dst_ID;
 import com.game.xiyou.sky_module.pack.Common_Subarea_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.game.xiyou.sky_module.pack.ResourceIsHave_Pack;
 import com.sjgo5.forum.Util;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.List;
 
 public class RequestMAF_Religion
 {
   public static final int ACT_TYPE_LIST = 0;
   public static final int ACT_TYPE_ENTER = 1;
   public static final int ACT_TYPE_PRIZE = 2;
   public static final int ACT_TYPE_SORTITION = 3;
   public static final int ACT_TYPE_CANCLE = 4;
   public static final int ACT_TYPE_ADD = 5;
   public static final int ACT_TYPE_SORTITION_GROUP = 8;
 
   public static int send_arena_index(SanguoRequest req, Session ses, GLN_Page_Pack gpPack)
   {
     String strTime = null;
 
     if (!SanGuoUtil.has_MAF_Religion)
     {
       return 0;
     }
 
     if (!MAF_Religion_Logic.isArenaShowIndex())
     {
       return 0;
     }
 
     if (MAF_Religion_Logic.isRunning())
     {
       return 2;
     }
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     if (MAF_Religion_Logic.getCurMatchMode() == 0)
     {
       gpibean.setContent("跨区教派战");
     }
     else
     {
       gpibean.setContent("金戈铁马第三战");
     }
     gpibean.setAct_id(4460);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (MAF_Religion_Logic.isStartDate())
     {
       strTime = MAF_Religion_Logic.getStartLeavingTime();
     }
     else if (MAF_Religion_Logic.getCurMatchMode() == 0)
     {
       strTime = "每月第一天比赛";
     }
     else
     {
       strTime = "金戈铁马第三天";
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(strTime);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     return 1;
   }
 
   public static void construct_main_func(SanguoRequest req, SanguoResponse rps, Session ses, GLN_Page_Pack gpPack)
   {
     if (MAF_Religion_Logic.isPairTime())
     {
       String sortitionLeavingTime = SanGuoUtil.getLeavingTime(Util.formatTime(MAF_Religion_Logic.getSortitionStartTime(), "yyyy-MM-dd HH:mm:ss"));
 
       if (MAF_Religion_Logic.getCurMatchMode() == 0)
       {
         GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent(sortitionLeavingTime + "后抽签开始");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent(" 刷 新 ");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(4460);
       gpibean.setP1(req.getP1());
       gpibean.setP2(req.getP2());
       gpibean.setP3(req.getP3());
       gpPack.list.add(gpibean);
 
       if (MAF_Religion_Logic.getCurMatchMode() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("历届榜单");
         gpibean.setAct_id(4466);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("奖励说明");
       gpibean.setAct_id(4462);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("比赛规则");
       gpibean.setAct_id(4461);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else if (MAF_Religion_Logic.isSortitionTime())
     {
       String sortitionLeavingTime = SanGuoUtil.getLeavingTime(Util.formatTime(MAF_Religion_Logic.getSortitionEndTime(), "yyyy-MM-dd HH:mm:ss"));
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(sortitionLeavingTime + "后抽签结束");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent(" 刷 新 ");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(4460);
       gpibean.setP1(req.getP1());
       gpibean.setP2(req.getP2());
       gpibean.setP3(req.getP3());
       gpPack.list.add(gpibean);
 
       if (MAF_Religion_Logic.isQualifiedMaster(ses.getRoleid()))
       {
         if (1 == MAF_Religion_Logic.getCurMatchTimes())
         {
           if (!MAF_Religion_Logic.isDrew(ses.getRoleid()))
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("对阵抽签");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(4460);
             gpibean.setP1(3);
             gpPack.list.add(gpibean);
           }
 
         }
         else if (!MAF_Religion_Logic.isDrew(ses.getRoleid()))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("对阵抽签");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(4460);
           gpibean.setP1(3);
           gpPack.list.add(gpibean);
         }
 
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("历届榜单");
       gpibean.setAct_id(4466);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("奖励说明");
       gpibean.setAct_id(4462);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("比赛规则");
       gpibean.setAct_id(4461);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       if (MAF_Religion_Logic.isQualifiedMaster(ses.getRoleid()))
       {
         MyReligion_Bean my_religion = ReligionLogic.getUserReligion(ses.getRoleid());
         if (my_religion != null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("参赛选手");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(4467);
           gpibean.setP1(0);
           gpibean.setP2(MAF_Religion_Logic.getCurMatchTimes());
           gpibean.setP3(SanGuoUtil.getSubAreaId());
           gpibean.setP4(my_religion.getId());
           gpPack.list.add(gpibean);
         }
       }
     }
     else if (MAF_Religion_Logic.isShowTime())
     {
       String startLeavingTime = SanGuoUtil.getLeavingTime(Util.formatTime(MAF_Religion_Logic.getStartTime(), "yyyy-MM-dd HH:mm:ss"));
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(startLeavingTime + "后开始比赛");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent(" 刷 新 ");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(4460);
       gpibean.setP1(req.getP1());
       gpibean.setP2(req.getP2());
       gpibean.setP3(req.getP3());
       gpPack.list.add(gpibean);
 
       if (MAF_Religion_Logic.getCurMatchMode() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("历届榜单");
         gpibean.setAct_id(4466);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("奖励说明");
       gpibean.setAct_id(4462);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("比赛规则");
       gpibean.setAct_id(4461);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       if (MAF_Religion_Logic.isQualifiedMaster(ses.getRoleid()))
       {
         MyReligion_Bean my_religion = ReligionLogic.getUserReligion(ses.getRoleid());
         if (my_religion != null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("参赛选手");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(4467);
           gpibean.setP1(0);
           gpibean.setP2(MAF_Religion_Logic.getCurMatchTimes());
           gpibean.setP3(SanGuoUtil.getSubAreaId());
           gpibean.setP4(my_religion.getId());
           gpPack.list.add(gpibean);
         }
       }
     }
     else if (MAF_Religion_Logic.isRunning())
     {
       String endLeavingTime = SanGuoUtil.getLeavingTime(Util.formatTime(MAF_Religion_Logic.getEndTime(), "yyyy-MM-dd HH:mm:ss"));
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(endLeavingTime + "后比赛结束");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent(" 刷 新 ");
       gpibean.setAct_id(4460);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (MAF_Religion_Logic.isQualifiedPlayer(ses.getRoleid()))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("进入会场");
         gpibean.setAct_id(4460);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("历届榜单");
       gpibean.setAct_id(4466);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("奖励说明");
       gpibean.setAct_id(4462);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("比赛规则");
       gpibean.setAct_id(4461);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent(" 刷 新 ");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(4460);
       gpibean.setP1(req.getP1());
       gpibean.setP2(req.getP2());
       gpibean.setP3(req.getP3());
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("历届榜单");
       gpibean.setAct_id(4466);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("奖励说明");
       gpibean.setAct_id(4462);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("比赛规则");
       gpibean.setAct_id(4461);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       if (MAF_Religion_Logic.allowPrize(ses.getRoleid()))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("领取奖励");
         gpibean.setAct_id(4460);
         gpibean.setIs_NewLine(1);
         gpibean.setP1(2);
         gpPack.list.add(gpibean);
       }
     }
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(99);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
   }
 
   public static void construct_rank_list(SanguoRequest req, SanguoResponse rps, Session ses, GLN_Page_Pack gpPack)
   {
     int list_type = req.getP3();
     int game_times = 0;
     String strSubAreaName = null;
 
     List list = null;
 
     game_times = MAF_Religion_Logic.getCurMatchTimes();
     if (game_times == 0)
     {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有排名信息");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       RequestProcess.sendCancelQRTN(rps);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     if (MAF_Religion_Logic.isLastTimeShowResult())
     {
       game_times--;
     }
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("对阵");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(4460);
     gpibean.setP1(0);
     gpibean.setP2(0);
     gpibean.setP3(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("成绩");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     switch (list_type)
     {
     case 0:
       if (MAF_Religion_Logic.getCurMatchMode() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("全部");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(56);
         gpibean.setContent("本区");
         gpibean.setAct_id(4460);
         gpibean.setIs_NewLine(0);
         gpibean.setP2(1);
         gpibean.setP3(1);
         gpPack.list.add(gpibean);
       }
 
       list = MAF_Religion_Logic.getMasterReligionList(game_times);
       break;
     case 1:
       if (MAF_Religion_Logic.getCurMatchMode() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(56);
         gpibean.setContent("全部");
         gpibean.setIs_NewLine(1);
         gpibean.setAct_id(4460);
         gpibean.setP2(1);
         gpibean.setP3(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("本区");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       list = MAF_Religion_Logic.getMasterReligionListByArea(game_times, SanGuoUtil.getSubAreaId());
       break;
     }
 
     if ((list == null) || (list.size() == 0))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("正在统计参赛教派信息,请稍候再来.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       RequestProcess.sendCancelQRTN(rps);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     int N = 0;
     int pageid = req.getP5();
     int pAGE_COUNT = 50;
 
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
 
     int start = pAGE_COUNT * pageid;
     for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
     {
       MAF_Religion_Bean curRel = (MAF_Religion_Bean)list.get(i);
       if (curRel != null)
       {
         strSubAreaName = SubAreaLogic.getMafSubAreaName(curRel.getSubAreaId());
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent(strSubAreaName);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(curRel.getName() + "(积" + curRel.getPoint() + "分)");
         gpibean.setAct_id(4467);
         gpibean.setP1(0);
         gpibean.setP2(game_times);
         gpibean.setP3(curRel.getSubAreaId());
         gpibean.setP4(curRel.getId());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
     if (N > 1)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("更多");
       gpibean.setAct_id(4460);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
   }
 
   public static void construct_pair_list(SanguoRequest req, SanguoResponse rps, Session ses, GLN_Page_Pack gpPack)
   {
     int list_type = req.getP3();
     int curTimes = 0;
     int curRnd = 0;
     String strSubAreaName = null;
 
     ArrayList list = null;
 
     curTimes = MAF_Religion_Logic.getCurMatchTimes();
     if (curTimes == 0)
     {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有对阵信息");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       RequestProcess.sendCancelQRTN(rps);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     curRnd = MAF_Religion_Logic.getCurMatchRnd();
     if (curRnd == 0)
     {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有对阵信息");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       RequestProcess.sendCancelQRTN(rps);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("对阵");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("成绩");
     gpibean.setAct_id(4460);
     gpibean.setIs_NewLine(0);
     gpibean.setP1(0);
     gpibean.setP2(1);
     gpibean.setP3(0);
     gpPack.list.add(gpibean);
 
     switch (list_type)
     {
     case 0:
       if (MAF_Religion_Logic.getCurMatchMode() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("全部");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(56);
         gpibean.setContent("本区");
         gpibean.setAct_id(4460);
         gpibean.setIs_NewLine(0);
         gpibean.setP3(1);
         gpPack.list.add(gpibean);
       }
 
       if ((curRnd > 1) && (MAF_Religion_Logic.isPairTime()))
       {
         list = MAF_Religion_Logic.getMasterReligionPairListByRnd(curTimes, curRnd - 1);
       }
       else
       {
         list = MAF_Religion_Logic.getMasterReligionPairListByRnd(curTimes, curRnd);
       }
       break;
     case 1:
       if (MAF_Religion_Logic.getCurMatchMode() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(56);
         gpibean.setContent("全部");
         gpibean.setIs_NewLine(1);
         gpibean.setAct_id(4460);
         gpibean.setP3(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("本区");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       list = MAF_Religion_Logic.getMasterReligionPairListByArea(curTimes, curRnd);
       break;
     }
 
     if (MAF_Religion_Logic.isPairTime())
     {
       if (MAF_Religion_Logic.getCurMatchMode() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("等待抽签决定对阵,请点击'成绩'选项查看参战教派信息");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         RequestProcess.sendCancelQRTN(rps);
         rps.bufHT.put(Integer.valueOf(600), gpPack);
         return;
       }
     }
 
     if (MAF_Religion_Logic.isLastTimeShowResult())
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("比赛已结束,请点击'成绩'选项查看参战教派信息");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       RequestProcess.sendCancelQRTN(rps);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     if ((list == null) || (list.size() == 0))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有排名信息");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       RequestProcess.sendCancelQRTN(rps);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     int N = 0;
     int pageid = req.getP5();
     int pAGE_COUNT = 50;
 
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
 
     MAF_Religion_Bean religion1 = null;
     MAF_Religion_Bean religion2 = null;
     int start = pAGE_COUNT * pageid;
     for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
     {
       ReligionPair pair = (ReligionPair)list.get(i);
       if (pair != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(99);
         gpibean.setContent("");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if ((pair.getSect1_area_id() == 0) || (pair.getSect1_id() == 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(16);
           gpibean.setContent("无对阵教派");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else if ((1 == pair.getDrew_flag()) || (3 == pair.getDrew_flag()))
         {
           strSubAreaName = SubAreaLogic.getMafSubAreaName(pair.getSect1_area_id());
           if (strSubAreaName == null)
           {
             System.out.println("MAF CLIENT DEBUG:RequestMAF_Religion.construct_pair_list:SubAreaLogic.getMafSubAreaName failed. area_id = " + pair.getSect1_area_id());
             return;
           }
 
           if (MAF_Religion_Logic.getCurMatchMode() == 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(18);
             gpibean.setContent(strSubAreaName);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           religion1 = MAF_Religion_Logic.getMasterReligion(MAF_Religion_Logic.getCurMatchTimes(), pair.getSect1_area_id(), pair.getSect1_id());
           if (religion1 == null)
           {
             System.out.println("MAF CLIENT DEBUG:RequestMAF_Religion.construct_pair_list:MAF_Religion_Logic.getMasterReligion failed. game_times = " + 
               MAF_Religion_Logic.getCurMatchTimes() + " area_id = " + pair.getSect1_area_id() + " religion_id = " + pair.getSect1_id());
             continue;
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(religion1.getName());
           gpibean.setAct_id(4467);
           gpibean.setP1(0);
           gpibean.setP2(MAF_Religion_Logic.getCurMatchTimes());
           gpibean.setP3(religion1.getSubAreaId());
           gpibean.setP4(religion1.getId());
           if (MAF_Religion_Logic.getCurMatchMode() == 0)
           {
             gpibean.setIs_NewLine(0);
           }
           else
           {
             gpibean.setIs_NewLine(1);
           }
           gpPack.list.add(gpibean);
         }
 
         if (MAF_Religion_Logic.getCurMatchMode() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(18);
           gpibean.setContent("-");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(18);
           gpibean.setContent("  VS  ");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
         if ((pair.getSect2_area_id() == 0) || (pair.getSect2_id() == 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(16);
           gpibean.setContent("无对阵教派");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else if ((2 == pair.getDrew_flag()) || (3 == pair.getDrew_flag()))
         {
           strSubAreaName = SubAreaLogic.getMafSubAreaName(pair.getSect2_area_id());
           if (strSubAreaName == null)
           {
             System.out.println("MAF CLIENT DEBUG:RequestMAF_Religion.construct_pair_list:SubAreaLogic.getMafSubAreaName failed. area_id = " + pair.getSect2_area_id());
             return;
           }
 
           if (MAF_Religion_Logic.getCurMatchMode() == 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(18);
             gpibean.setContent(strSubAreaName);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
           religion2 = MAF_Religion_Logic.getMasterReligion(MAF_Religion_Logic.getCurMatchTimes(), pair.getSect2_area_id(), pair.getSect2_id());
           if (religion2 == null)
           {
             System.out.println("MAF CLIENT DEBUG:RequestMAF_Religion.construct_pair_list:MAF_Religion_Logic.getMasterReligion failed. game_times = " + 
               MAF_Religion_Logic.getCurMatchTimes() + " area_id = " + pair.getSect2_area_id() + " religion_id = " + pair.getSect2_id());
             return;
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(religion2.getName());
           gpibean.setAct_id(4467);
           gpibean.setP1(0);
           gpibean.setP2(MAF_Religion_Logic.getCurMatchTimes());
           gpibean.setP3(religion2.getSubAreaId());
           gpibean.setP4(religion2.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
         if ((pair.getSect1_area_id() == 0) || (pair.getSect1_id() == 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(18);
           gpibean.setContent("0战0胜");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else
         {
           int fight_times = 0;
           int win_times = 0;
           religion1 = MAF_Religion_Logic.getMasterReligion(MAF_Religion_Logic.getCurMatchTimes(), pair.getSect1_area_id(), pair.getSect1_id());
           if (religion1 == null)
           {
             System.out.println("MAF CLIENT DEBUG:RequestMAF_Religion.construct_pair_list:MAF_Religion_Logic.getMasterReligion failed. game_times = " + MAF_Religion_Logic.getCurMatchTimes() + 
               " area_id = " + pair.getSect1_area_id() + " religion_id = " + pair.getSect1_id());
             continue;
           }
 
           if (MAF_Religion_Logic.isPairTime())
           {
             fight_times = MAF_Religion_Logic.getReligionSumFightTimes(MAF_Religion_Logic.getCurMatchTimes(), religion1.getSubAreaId(), religion1.getId());
             win_times = MAF_Religion_Logic.getReligionSumWinTimes(MAF_Religion_Logic.getCurMatchTimes(), religion1.getSubAreaId(), religion1.getId());
           }
           else
           {
             fight_times = MAF_Religion_Logic.getReligionTodayFightTimes(MAF_Religion_Logic.getCurMatchTimes(), religion1.getSubAreaId(), religion1.getId());
             win_times = MAF_Religion_Logic.getReligionTodayWinTimes(MAF_Religion_Logic.getCurMatchTimes(), religion1.getSubAreaId(), religion1.getId());
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(18);
           gpibean.setContent(fight_times + "战" + win_times + "胜");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         if ((pair.getSect2_area_id() == 0) || (pair.getSect2_id() == 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(18);
           gpibean.setContent("0战0胜");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else
         {
           int fight_times = 0;
           int win_times = 0;
           religion2 = MAF_Religion_Logic.getMasterReligion(MAF_Religion_Logic.getCurMatchTimes(), pair.getSect2_area_id(), pair.getSect2_id());
           if (religion2 == null)
           {
             System.out.println("MAF CLIENT DEBUG:RequestMAF_Religion.construct_pair_list:MAF_Religion_Logic.getMasterReligion failed. game_times = " + MAF_Religion_Logic.getCurMatchTimes() + 
               " area_id = " + pair.getSect1_area_id() + " religion_id = " + pair.getSect1_id());
           }
           else
           {
             if (MAF_Religion_Logic.isPairTime())
             {
               fight_times = MAF_Religion_Logic.getReligionSumFightTimes(MAF_Religion_Logic.getCurMatchTimes(), religion2.getSubAreaId(), religion2.getId());
               win_times = MAF_Religion_Logic.getReligionSumWinTimes(MAF_Religion_Logic.getCurMatchTimes(), religion2.getSubAreaId(), religion2.getId());
             }
             else
             {
               fight_times = MAF_Religion_Logic.getReligionTodayFightTimes(MAF_Religion_Logic.getCurMatchTimes(), religion2.getSubAreaId(), religion2.getId());
               win_times = MAF_Religion_Logic.getReligionTodayWinTimes(MAF_Religion_Logic.getCurMatchTimes(), religion2.getSubAreaId(), religion2.getId());
             }
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(18);
             gpibean.setContent(fight_times + "战" + win_times + "胜");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         }
       }
     }
     if (N > 1)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("更多");
       gpibean.setAct_id(req.getAct_id());
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
   }
 
   public static void construct_sortition_group_func(SanguoRequest req, SanguoResponse rps, Session ses, GLN_Page_Pack gpPack)
   {
     gpPack.setRtn_act_id(4460);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyReligion_Bean my_religion = ReligionLogic.getUserReligion(ses.getRoleid());
     if (my_religion == null)
     {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("抽签出错，请稍候重试");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       RequestProcess.sendCancelQRTN(rps);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     int game_times = MAF_Religion_Logic.getCurMatchTimes();
     int turn_id = MAF_Religion_Logic.getCurMatchRnd();
     if ((game_times == 0) || (turn_id == 0))
     {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("抽签出错，请稍候重试");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       RequestProcess.sendCancelQRTN(rps);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     MAF_Religion_Logic.terminateMasterReligionList(game_times);
     MAF_Religion_Bean master_religion = MAF_Religion_Logic.getMasterReligion(game_times, SanGuoUtil.getSubAreaId(), my_religion.getId());
     if (master_religion == null)
     {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("抽签出错，请稍候重试");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       RequestProcess.sendCancelQRTN(rps);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您抽到了" + master_religion.getTypeName() + "签,将与其它" + master_religion.getTypeName() + "教派对阵.请再次抽签决定对手.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     MAF_Religion_Logic.updateMasterReligionTypeDrewFlag(game_times, SanGuoUtil.getSubAreaId(), master_religion.getId(), 1);
     MAF_Religion_Logic.terminateMasterReligionList(game_times);
     RequestProcess.sendCancelQRTN(rps);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void construct_sortition_func(SanguoRequest req, SanguoResponse rps, Session ses, GLN_Page_Pack gpPack)
   {
     gpPack.setRtn_act_id(4460);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyReligion_Bean my_religion = ReligionLogic.getUserReligion(ses.getRoleid());
     if (my_religion == null)
     {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("抽签出错，请稍候重试");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       RequestProcess.sendCancelQRTN(rps);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     int game_times = MAF_Religion_Logic.getCurMatchTimes();
     int turn_id = MAF_Religion_Logic.getCurMatchRnd();
     if ((game_times == 0) || (turn_id == 0))
     {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("抽签出错，请稍候重试");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       RequestProcess.sendCancelQRTN(rps);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     MAF_Religion_Logic.terminateMasterReligionPairList(game_times);
     ReligionPair pair = MAF_Religion_Logic.getMasterReligionPair(game_times, turn_id, SanGuoUtil.getSubAreaId(), my_religion.getId());
     if (pair == null)
     {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("抽签出错，请稍候重试");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       RequestProcess.sendCancelQRTN(rps);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您抽到了" + pair.getPair_id() + "号签,将与另一个" + pair.getPair_id() + "号签教派对战.请等待抽签结果.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     int state = 0;
     if ((pair.getSect1_area_id() == SanGuoUtil.getSubAreaId()) && (pair.getSect1_id() == my_religion.getId()))
     {
       if (pair.getDrew_flag() == 0)
       {
         state = 1;
       }
       else
       {
         state = 3;
       }
 
     }
     else if (pair.getDrew_flag() == 0)
     {
       state = 2;
     }
     else
     {
       state = 3;
     }
 
     MAF_Religion_Logic.updateMasterReligionPairState(game_times, turn_id, pair.getPair_type(), pair.getPair_id(), state);
     MAF_Religion_Logic.terminateMasterReligionPairList(game_times);
     RequestProcess.sendCancelQRTN(rps);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_main(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int act_type = req.getP1();
     int list_mode = 0;
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     gpPack.setPage_id(1152);
     gpPack.setPage_type(1);
     if (MAF_Religion_Logic.getCurMatchMode() == 0)
     {
       gpPack.setTitle("跨区教派战(第" + MAF_Religion_Logic.getCurMatchTimes() + "届 第" + MAF_Religion_Logic.getCurMatchRnd() + "天)");
     }
     else
     {
       gpPack.setTitle("金戈铁马第三战");
     }
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     switch (act_type)
     {
     case 0:
       list_mode = req.getP2();
 
       construct_main_func(req, rps, ses, gpPack);
       if (list_mode == 0)
       {
         construct_pair_list(req, rps, ses, gpPack);
       }
       else
       {
         construct_rank_list(req, rps, ses, gpPack);
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       break;
     case 1:
       if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC")))
       {
         Common_Subarea_Pack com_pack = new Common_Subarea_Pack();
         com_pack.setId(ses.getUserId());
         com_pack.setIs_quickreg(1);
         com_pack.setCid(req.getCid());
 
         Subarea_Info sub = new Subarea_Info();
         sub.setId(1000);
         sub.setFull_name("乾坤武斗");
         sub.setState(2);
         sub.setState(0);
         sub.setG(255);
         sub.setR(255);
         sub.setB(255);
         String url = "http://117.135.138.152/xiyou_kuaqu/";
 
         if (ses.getCid() == 10)
           url = url + "Send_RequestEntry";
         else if (ses.getCid() == 1000)
           url = url + "Start_java";
         else if (ses.getCid() == 11)
           url = url + "Start_sohu";
         else {
           url = "http://117.135.138.152/xiyou_kuaqu/Start_java";
         }
 
         sub.setUrl(url);
         com_pack.list.add(sub);
         rps.bufHT.put(Integer.valueOf(1), com_pack);
 
         ResourceIsHave_Pack pack = new ResourceIsHave_Pack();
         pack.setName("123.45");
         pack.setAct_id(3);
         pack.setP1(SanGuoUtil.SUBAREA_ID);
         pack.setP2(ses.getRoleid());
         pack.setP3(1);
         rps.bufHT.put(Integer.valueOf(706), pack);
       }
       else {
         Change_dst_ID dst = new Change_dst_ID();
         dst.setNew_dst_id(MAF_Religion_Logic.getServer());
         dst.setAct_id(3);
         dst.setP1(SanGuoUtil.SUBAREA_ID);
         dst.setP2(ses.getRoleid());
         dst.setP3(1);
         rps.bufHT.put(Integer.valueOf(5), dst);
       }
       break;
     case 2:
       if (FunctionSettingLogic.getHDStateFromMaster(45)) {
         if (SanGuoUtil.getMerId() == 6)
           MAF_Religion_Logic.prizeForKuaNian2014(ses.getRoleid(), req, rps, gpPack);
         else if (SanGuoUtil.getMerId() == 7)
           MAF_Religion_Logic.prizeForKuaNian2014(ses.getRoleid(), req, rps, gpPack);
       }
       else {
         MAF_Religion_Logic.prize(ses.getRoleid(), req, rps, gpPack);
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       break;
     case 3:
       construct_sortition_func(req, rps, ses, gpPack);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       break;
     default:
       System.out.println("MAF CLIENT DEBUG:RequestMAF_Religion.send_main:invalid input parameters. p1 = " + req.getP1());
     }
   }
 
   public static void send_religionInfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int act_type = req.getP1();
     int area_id = 0;
     int religion_id = 0;
     int player_id = 0;
     int game_times = 0;
 
     switch (act_type)
     {
     case 0:
       game_times = req.getP2();
       area_id = req.getP3();
       religion_id = req.getP4();
       break;
     case 4:
       game_times = MAF_Religion_Logic.getCurMatchTimes();
       area_id = req.getP2();
       religion_id = req.getP3();
       player_id = req.getP4();
 
       UserHeadInfo.addHeadInfo_Type1(player_id, "您的教派首领已经取消了您参加跨区教派战的资格,有疑问请联系教派首领.");
       MAF_Religion_Logic.updateMasterReligionPlayerQualify(player_id, 0);
       break;
     case 5:
       game_times = MAF_Religion_Logic.getCurMatchTimes();
       area_id = req.getP2();
       religion_id = req.getP3();
       player_id = req.getP4();
 
       UserHeadInfo.addHeadInfo_Type1(player_id, "您的教派首领已经赋予了您参加跨区教派战的资格,请届时做好准备.");
       MAF_Religion_Logic.updateMasterReligionPlayerQualify(player_id, 1);
       break;
     case 1:
     case 2:
     case 3:
     }
 
     if ((area_id <= 0) || (religion_id <= 0))
     {
       RequestProcess.sendMsgBox(rps, "没有该教派");
       System.out.println("MAF CLIENT DEBUG:RequestMAF_Religion.send_religionInfo:invlid input parameter. area id = " + area_id + " religion id = " + religion_id);
       return;
     }
 
     String strAreaName = SubAreaLogic.getMafSubAreaName(area_id);
     if ((strAreaName == null) || (strAreaName.length() <= 0))
     {
       RequestProcess.sendMsgBox(rps, "没有该教派");
       System.out.println("MAF CLIENT DEBUG:RequestMAF_Religion.send_religionInfo:invlid input parameter. area id = " + area_id + " religion id = " + religion_id);
       return;
     }
 
     MAF_Religion_Bean religion = MAF_Religion_Logic.getMasterReligion(game_times, area_id, religion_id);
     if (religion == null)
     {
       RequestProcess.sendMsgBox(rps, "没有该教派");
       System.out.println("MAF CLIENT DEBUG:RequestMAF_Religion.send_religionInfo:invlid input parameter. area id = " + area_id + " religion id = " + religion_id);
       return;
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     gpPack.setPage_id(4467);
     gpPack.setPage_type(1);
     gpPack.setPage_style(3);
     gpPack.setImgId(0);
     gpPack.setTitle(strAreaName + "-" + religion.getName() + "(积" + religion.getPoint() + "分)");
 
     gpPack.setRtn_act_id(4460);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     List list = MAF_Religion_Logic.getMasterPlayerListByReligion(game_times, area_id, religion_id);
     if ((list == null) || (list.size() == 0))
     {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有参赛选手");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("参赛" + MAF_Religion_Logic.countPresent(religion.getSubAreaId(), religion_id) + "人");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     int name_type = 0;
     MyReligion_Bean my_religion = ReligionLogic.getUserReligion(ses.getRoleid());
     for (MAF_Player player : list)
     {
       if (player.getQualify_status() == 0)
       {
         if ((my_religion == null) || (my_religion.getId() != religion_id) || (2 != my_religion.getStatus()))
         {
           continue;
         }
         name_type = 78;
       }
       else
       {
         name_type = 76;
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(name_type);
       gpibean.setContent(player.getName());
       gpibean.setAct_id(4464);
       gpibean.setP1(game_times);
       gpibean.setP2(player.getSubAreaId());
       gpibean.setP3(player.getId());
       gpibean.setP4(player.getReligionId());
       gpibean.setP5(req.getAct_id());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(75);
       gpibean.setContent(player.getSum_times() + "战" + player.getSum_win_cnt() + "胜");
       gpibean.setAct_id(4465);
       gpibean.setP1(game_times);
       gpibean.setP2(player.getSubAreaId());
       gpibean.setP3(player.getId());
       gpibean.setP4(player.getReligionId());
       gpibean.setP5(req.getAct_id());
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       if ((MAF_Religion_Logic.isSortitionTime()) || (MAF_Religion_Logic.isShowTime()))
       {
         if ((my_religion != null) && (my_religion.getId() == religion_id) && (2 == my_religion.getStatus()))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("  ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           if ((MAF_Religion_Logic.getCurMatchMode() == 0) && (ses.getRoleid() != player.getId()))
           {
             if (1 == player.getQualify_status())
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(57);
               gpibean.setContent("取消参赛");
               gpibean.setAct_id(4467);
               gpibean.setP1(4);
               gpibean.setP2(player.getSubAreaId());
               gpibean.setP3(player.getReligionId());
               gpibean.setP4(player.getId());
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
             else if (player.getQualify_status() == 0)
             {
               if (MAF_Religion_Logic.countPresent(religion.getSubAreaId(), religion_id) >= 15)
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("替补选手");
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
               }
               else
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(55);
                 gpibean.setContent("设置参赛");
                 gpibean.setIs_NewLine(0);
                 gpibean.setAct_id(4467);
                 gpibean.setP1(5);
                 gpibean.setP2(player.getSubAreaId());
                 gpibean.setP3(player.getReligionId());
                 gpibean.setP4(player.getId());
                 gpPack.list.add(gpibean);
               }
             }
             else
             {
               System.out.println("MAF CLIENT DEBUG:RequestMAF_Religion.send_religionInfo:player.got invalid player qualify status.");
             }
           }
         }
       }
     }
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_player_fight_log(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int game_times = req.getP1();
     int areaid = req.getP2();
     int roleid = req.getP3();
 
     int religion_id = req.getP4();
     int lastpage = req.getP5();
 
     int gpiType = 0;
     int opponentAreaId = 0;
     int opponentId = 0;
     String strRes = null;
     String strName = null;
     String strAreaName = null;
 
     if ((areaid <= 0) || (roleid <= 0))
     {
       RequestProcess.sendMsgBox(rps, "没有该玩家");
       System.out.println("MAF CLIENT DEBUG:RequestMAF_Religion.send_playerInfo:invlid input parameter. area id = " + areaid + " role id = " + roleid);
       return;
     }
 
     ArrayList list = MAF_Logic.getMasterPlayerFightLog(areaid, roleid, 2, game_times, MAF_Religion_Logic.getCurMatchMode());
     if ((list == null) || (list.size() == 0))
     {
       RequestProcess.sendMsgBox(rps, "暂时没有战斗记录");
 
       return;
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     gpPack.setPage_id(4465);
     gpPack.setPage_type(1);
     gpPack.setPage_style(3);
     gpPack.setImgId(0);
     gpPack.setTitle("战斗记录");
 
     gpPack.setRtn_act_id(lastpage);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(game_times);
     gpPack.setRtn_p3(areaid);
     gpPack.setRtn_p4(religion_id);
     gpPack.setRtn_p5(0);
 
     for (MAF_FightResult fr : list)
     {
       if (fr.getP1() == roleid)
       {
         opponentAreaId = fr.getArea_id2();
         opponentId = fr.getP2();
         strName = fr.getName2();
         strAreaName = SubAreaLogic.getMafSubAreaName(fr.getArea_id2());
       }
       else
       {
         opponentAreaId = fr.getArea_id1();
         opponentId = fr.getP1();
         strName = fr.getName1();
         strAreaName = SubAreaLogic.getMafSubAreaName(fr.getArea_id1());
       }
 
       if (1 == fr.getTurn_id())
       {
         gpiType = 12;
       }
       else if (2 == fr.getTurn_id())
       {
         gpiType = 13;
       }
       else if (3 == fr.getTurn_id())
       {
         gpiType = 15;
       }
       else
       {
         System.out.println("MAF SERVER DEBUG:RequestMAF_Religion.send_PlayerFightRcd:invalid turn id.");
         continue;
       }
 
       String strTurn = "第" + fr.getTurn_id() + "天";
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(gpiType);
       gpibean.setContent(strTurn);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (fr.getWinnerId() == roleid)
       {
         strRes = "战胜";
         gpiType = 16;
       }
       else
       {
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
       if (player != null)
       {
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
     int game_times = req.getP1();
     int listType = req.getP2();
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     String strSubAreaName = null;
     ArrayList list = null;
 
     gpPack.setPage_id(4466);
     gpPack.setPage_type(1);
     gpPack.setPage_style(3);
     gpPack.setImgId(0);
     gpPack.setTitle("历届榜单");
 
     gpPack.setRtn_act_id(4460);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (game_times == 0)
     {
       gpPack.setRtn_act_id(4460);
       game_times = MAF_Religion_Logic.getCurMatchTimes() - 1;
       if (game_times == 0)
       {
         GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("暂时没有比赛记录");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
         rps.bufHT.put(Integer.valueOf(600), gpPack);
         return;
       }
 
       for (iCnt = game_times; iCnt > 0; iCnt--)
       {
         GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("第" + iCnt + "届");
         gpibean.setAct_id(4466);
         gpibean.setP1(iCnt);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         MAF_Religion_Bean champion = MAF_Religion_Logic.getChampion(iCnt);
         if (champion != null)
         {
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
     if (listType == 0)
     {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("全部教派名次");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(56);
       gpibean.setContent("本区教派名次");
       gpibean.setIs_NewLine(0);
       gpibean.setAct_id(req.getAct_id());
       gpibean.setP1(req.getP1());
       gpibean.setP2(1);
       gpibean.setP5(req.getP5());
       gpPack.list.add(gpibean);
 
       list = MAF_Religion_Logic.getWinnerList(game_times);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(56);
       gpibean.setContent("全部教派名次");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(req.getAct_id());
       gpibean.setP1(req.getP1());
       gpibean.setP2(0);
       gpibean.setP5(req.getP5());
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("本区教派名次");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       list = MAF_Religion_Logic.getSubAreaWinnerList(game_times);
     }
 
     if ((list == null) || (list.size() == 0))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有排名信息");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       rps.bufHT.put(Integer.valueOf(600), gpPack);
       return;
     }
 
     int N = 0;
     int pageid = req.getP5();
     int pAGE_COUNT = 50;
     int gpiType = 0;
 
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
 
     int start = pAGE_COUNT * pageid;
     for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
     {
       MAF_Religion_Bean curRel = (MAF_Religion_Bean)list.get(i);
       if (curRel != null)
       {
         if (1 == curRel.getType())
         {
           gpiType = 12;
         }
         else if (2 == curRel.getType())
         {
           gpiType = 15;
         }
         else if (3 == curRel.getType())
         {
           gpiType = 13;
         }
         else
         {
           System.out.println("MAF CLIENT DEBUG:RequestMAF_Religion:invalid religion type = " + curRel.getType() + " religion id = " + curRel.getId());
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(gpiType);
         gpibean.setContent("第" + curRel.getOrder() + "名");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         strSubAreaName = SubAreaLogic.getMafSubAreaName(curRel.getSubAreaId());
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(18);
         gpibean.setContent(strSubAreaName);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(curRel.getName());
         gpibean.setAct_id(4467);
         gpibean.setP1(0);
         gpibean.setP2(game_times);
         gpibean.setP3(curRel.getSubAreaId());
         gpibean.setP4(curRel.getId());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(75);
         gpibean.setContent("积" + curRel.getPoint() + "分");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
     if (N > 1)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("更多");
       gpibean.setAct_id(4466);
       gpibean.setP1(game_times);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_playerInfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int game_times = 0;
     int areaid = req.getP1();
     int roleid = req.getP2();
     int religion_id = 0;
     int lastpage = req.getP5();
     int iCnt = 0;
     boolean bFlagCortege = false;
     String strTransform = "";
 
     if (lastpage == 4467)
     {
       game_times = req.getP1();
       areaid = req.getP2();
       roleid = req.getP3();
       religion_id = req.getP4();
     }
 
     if ((areaid <= 0) || (roleid <= 0))
     {
       RequestProcess.sendMsgBox(rps, "没有该玩家");
       System.out.println("MAF CLIENT DEBUG:RequestMAF_Religion.send_playerInfo:invlid input parameter. area id = " + areaid + " role id = " + roleid);
       return;
     }
 
     String strAreaName = SubAreaLogic.getMafSubAreaName(areaid);
     if ((strAreaName == null) || (strAreaName.length() <= 0))
     {
       RequestProcess.sendMsgBox(rps, "没有该玩家");
       System.out.println("MAF CLIENT DEBUG:RequestMAF_Religion.send_playerInfo:SubAreaLogic.getSubAreaName failed. area id = " + areaid + " role id = " + roleid);
       return;
     }
 
     MAF_Player_Brief user = MAF_Logic.getMasterPlayerBrief(areaid, roleid);
     if (user == null)
     {
       RequestProcess.sendMsgBox(rps, "没有该玩家");
       System.out.println("MAF CLIENT DEBUG:RequestMAF_Religion.send_playerInfo:MAF_Single_Logic.getMasterPlayerBrief. area id = " + areaid + " role id = " + roleid);
       return;
     }
 
     strTransform = "";
     if (user.getPlayer_transform() > 0)
     {
       strTransform = "(" + user.getPlayer_transform() + "转)";
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     gpPack.setPage_id(4464);
     gpPack.setPage_type(1);
     gpPack.setPage_style(6);
     gpPack.setImgId(0);
     gpPack.setTitle(strAreaName + "-" + strTransform + user.getName() + "(" + user.getRoleId() + ")");
 
     gpPack.setRtn_act_id(lastpage);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(game_times);
     gpPack.setRtn_p3(areaid);
     gpPack.setRtn_p4(religion_id);
     gpPack.setRtn_p5(0);
 
     String userImg = user.getHeader();
     if (userImg != null)
     {
       if (userImg.indexOf("/") > -1)
       {
         userImg = userImg.replaceAll("/", "_");
       }
       userImg = userImg.replaceAll(".jpg", ".sgp");
       gpPack.setImgPath(userImg);
     }
 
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
     gpibean.setContent("副将:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     for (iCnt = 0; iCnt < 3; iCnt++)
     {
       MAF_Cortege_Brief cortege = user.getCorteg(iCnt);
       if ((cortege.getName() != null) && (cortege.getName().length() > 0) && (!cortege.getName().equals("NULL")))
       {
         strTransform = "";
         if (cortege.getTransform() > 0)
         {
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
     if (!bFlagCortege)
     {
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
 
     if (user.getHorseName() == null)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("无");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       strTransform = "";
       if (user.getHorse_transform() > 0)
       {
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
 
   public static void send_comments(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(4461);
     gpPack.setPage_type(1);
     gpPack.setTitle("比赛规则");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(4460);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.每天比赛的当天凌晨0点-中午12点,由教派头领抽签选定晚上的对手教派(如到时间未抽签的系统自动配对),到12点时比赛对阵表正式确定.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.比赛开始后,抽签配组的两个教派进场进行15人对15人的比赛.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("3.比赛分出胜负后,按战胜次数减去战败次数,获胜方再加10分的规则产生本次比赛积分.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("4.同样积分的教派,按先比赛结束,产生积分者为领先.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("5.比赛共3天,按3天的总积分来确定最终名次.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpPack.list.add(gpibean);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static void send_award(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(4462);
     gpPack.setPage_type(1);
     gpPack.setTitle("活动奖励");
     gpPack.setImgId(0);
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(4460);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.获奖条件：只有在比赛中,参与了10次战斗以上的玩家,才有资格获得本教派相应名次的奖励,没有参赛或者参战过少的玩家,即使本教派获得了名次也不会获得奖励.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.活动中总参战次数达到10次以上的玩家,系统会随机抽取50人获得2000金砖幸运奖.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("3.比赛中,所有参赛者每参加一场比赛,胜方可获得20次标准经验值,败方获得10次标准经验值(级别封顶者无效).");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(99);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("冠军：获得“联赛冠军”荣誉称号,每位选手获得随机10级宝石一块及5000金砖.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("亚军：获得“联赛亚军”荣誉称号,每位选手获得随机9级宝石一块及3000金砖.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("季军：获得“联赛季军”荣誉称号,每位选手获得随机8级宝石一块及2000金砖.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("4-10名：获得“联赛新锐”誉称号,每位选手获得随机7级宝石一块及1000金砖");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("11-20名：每位选手获得随机6级宝石一块及100000银两");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("21-30名：每位选手获得随机5级宝石一块及50000银两");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("30名以外：每位选手获得20000银两");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
   }
 
   public static int go_maf_religion(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC"))) {
       if ((MAF_Single_Logic.isPlayerQualified(ses.getRoleid())) && (MAF_Single_Logic.isRunning())) {
         Common_Subarea_Pack com_pack = new Common_Subarea_Pack();
         com_pack.setId(ses.getUserId());
         com_pack.setIs_quickreg(1);
         com_pack.setCid(req.getCid());
 
         Subarea_Info sub = new Subarea_Info();
         sub.setId(1000);
         sub.setFull_name("乾坤武斗");
         sub.setState(2);
         sub.setState(0);
         sub.setG(255);
         sub.setR(255);
         sub.setB(255);
         String url = "http://117.135.138.152/xiyou_kuaqu/";
 
         if (ses.getCid() == 10)
           url = url + "Send_RequestEntry";
         else if (ses.getCid() == 1000)
           url = url + "Start_java";
         else if (ses.getCid() == 11)
           url = url + "Start_sohu";
         else {
           url = "http://117.135.138.152/xiyou_kuaqu/Start_java";
         }
 
         sub.setUrl(url);
         com_pack.list.add(sub);
         rps.bufHT.put(Integer.valueOf(1), com_pack);
 
         ResourceIsHave_Pack pack = new ResourceIsHave_Pack();
         pack.setName("123.45");
         pack.setAct_id(3);
         pack.setP1(SanGuoUtil.SUBAREA_ID);
         pack.setP2(ses.getRoleid());
         pack.setP3(1);
         rps.bufHT.put(Integer.valueOf(706), pack);
         return 2;
       }
       RequestProcess.sendMsgBox(rps, "您没有资格参加'跨区教派战'，跨区教派战参加资格要求为活动举办之前一个月的各区教派战月榜前3名的教派成员");
       return 2;
     }
 
     if ((MAF_Single_Logic.isPlayerQualified(ses.getRoleid())) && (MAF_Single_Logic.isRunning())) {
       Change_dst_ID dst = new Change_dst_ID();
       dst.setNew_dst_id(MAF_Single_Logic.getServer());
       dst.setAct_id(3);
       dst.setP1(SanGuoUtil.SUBAREA_ID);
       dst.setP2(ses.getRoleid());
       dst.setP3(1);
       rps.bufHT.put(Integer.valueOf(5), dst);
       return 2;
     }
     if (!MAF_Single_Logic.isRunning()) {
       RequestProcess.sendMsgBox(rps, "'跨区教派战'还未开始");
     }
     else if (!MAF_Single_Logic.isPlayerQualified(ses.getRoleid())) {
       RequestProcess.sendMsgBox(rps, "您没有资格参加'跨区教派战'，跨区教派战参加资格要求为活动举办之前一个月的各区教派战月榜前3名的教派成员");
     }
 
     return 2;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestMAF_Religion
 * JD-Core Version:    0.6.2
 */