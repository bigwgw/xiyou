 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.HDUtil;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.FunctionState;
 import com.game.xiyou.bean.HDNpcBean;
 import com.game.xiyou.bean.LotteryMTKBean;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.HDLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.db.MTK_DAO;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.Vector;
 
 public class RequestGuanggunJie
 {
   public static int send_ggj_npc_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     HDNpcBean npcbean = HDLogic.getHDNpcInfoById(133);
     if (npcbean == null) {
       RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
     if (!npcbean.isOpen()) {
       RequestProcess.sendMsgBox(rps, "活动已结束!");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
 
     gpPack.setPage_id(6603);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle(npcbean.getName());
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(7);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(17);
     gpibean.setContent("活动时间:" + npcbean.getTitle());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(99);
     gpibean.setContent(" ");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (HDUtil.isNewRole(ses.getSid(), ses.getRoleid(), 133)) {
       int ol1h_days = MTK_Logic.get_online1H_days(ses.getRoleid());
       if (ol1h_days >= 3) {
         if (!HDLogic.getPlayerRewardLogs(ses.getRoleid(), 133)) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(55);
           gpibean.setContent("领取金蛋");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(6608);
           gpPack.list.add(gpibean);
         }
       } else {
         UserRole ur = User.getUserManagerCache(ses.getSid()).getUserRole();
         if (ur != null) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("您目前" + ol1h_days + "天在线满1小时  ");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(55);
           gpibean.setContent("查看时长");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(6607);
           gpPack.list.add(gpibean);
 
           long time = (System.currentTimeMillis() - ses.getLastLogon()) / 60000L;
           time += ur.getDay_last_act_time();
           if (time < 60L) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(20);
             gpibean.setContent("还差" + (60L - time) + "分钟在线满一小时");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
       }
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您不是活动期间注册的玩家");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(55);
     gpibean.setContent("我的金蛋");
     gpibean.setAct_id(6604);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(55);
     gpibean.setContent("活动说明");
     gpibean.setIs_NewLine(2);
     gpibean.setAct_id(6012);
     gpibean.setP1(133);
     gpibean.setP2(6603);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(" ");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(55);
     gpibean.setContent("奖品列表");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(6605);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(55);
     gpibean.setContent("大奖得主");
     gpibean.setIs_NewLine(2);
     gpibean.setAct_id(6606);
     gpPack.list.add(gpibean);
 
     RequestHD.HDExplain(gpibean, gpPack, npcbean.getDescr());
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_1H_online_logs_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       int act = req.getP1();
 
       gpPack.setPage_id(6607);
 
       gpPack.setPage_type(2);
 
       gpPack.setTitle("在线记录");
 
       gpPack.setImgId(0);
 
       gpPack.setPage_style(7);
 
       gpPack.setRtn_act_id(6603);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("活动期间新注册玩家只要连续3天在线满1小时,可领取金蛋奖励.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       Vector ol1h_list = MTK_Logic.get_online1H_list(ses.getRoleid());
       FunctionState bean = FunctionSettingLogic.getHDSwitchInfo(133);
       if (bean != null) {
         int day1 = bean.getDay1();
         int day2 = bean.getDay2();
         for (int i = day1; i <= day2; i++)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(i + "日");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if (ol1h_list.contains(new Integer(i)))
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("在线满1小时");
             gpibean.setIs_NewLine(2);
             gpPack.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(12);
             gpibean.setContent("未满足");
             gpibean.setIs_NewLine(2);
             gpPack.list.add(gpibean);
           }
         }
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("系统繁忙,请稍后再试");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static int send_ggj_get_free_egg(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       if (!FunctionSettingLogic.getHDStateFromMaster(133)) {
         RequestProcess.sendMsgBox(rps, "活动已结束");
         return 1;
       }
 
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       gpPack.setPage_id(6608);
 
       gpPack.setPage_type(1);
 
       gpPack.setTitle("领取奖励金蛋");
 
       gpPack.setImgId(0);
 
       gpPack.setPage_style(7);
 
       gpPack.setRtn_act_id(6603);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       gpPack.setTitle("领取金蛋");
 
       if (User.getLvl(ses.getSid()) < 30) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("30级以上玩家才可以领取金蛋哦.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else if (HDLogic.getPlayerRewardLogs(ses.getRoleid(), 133))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("您已领取了答谢奖励金蛋,不能重复领取.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (MTK_Logic.get_online1H_days(ses.getRoleid()) >= 3)
       {
         int rtn = HDLogic.insertActivityBonus(ses.getRoleid(), 0, 133);
         if (rtn == 1) {
           int r = MTK_Logic.add_User_Lottery_By_jl(ses.getRoleid(), 0, (SanGuoUtil.MONTH + 1) * 100 + SanGuoUtil.DAY_OF_MONTH);
           if (r == 1)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("恭喜您成功领取了一枚金蛋,祝您幸运常伴,得中大奖!");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("系统忙,请您稍后再试");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("您的在线时间不够,不能领取哦");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static synchronized int send_ggj_buy_egg_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       if (!FunctionSettingLogic.getHDStateFromMaster(133)) {
         RequestProcess.sendMsgBox(rps, "活动已结束");
         return 1;
       }
 
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       int act = req.getP1();
 
       int lastpage = req.getP2();
 
       gpPack.setPage_id(6609);
 
       gpPack.setPage_type(1);
 
       gpPack.setTitle("购买金蛋");
 
       gpPack.setImgId(0);
 
       gpPack.setPage_style(7);
 
       if (lastpage == 6604)
         gpPack.setRtn_act_id(6604);
       else {
         gpPack.setRtn_act_id(6603);
       }
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       if (User.getLvl(ses.getSid()) < 30) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("30级以上玩家才可以购买金蛋哦.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         int l_count = MTK_Logic.get_master_lottery_count();
         if (l_count <= 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("目前金蛋已经售空,每天20点补充新的金蛋您再尝试.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           int type = (SanGuoUtil.MONTH + 1) * 100 + SanGuoUtil.DAY_OF_MONTH;
           ArrayList my_list = MTK_Logic.getUserLotteryList(ses.getRoleid(), type);
 
           if (my_list.size() >= 10)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("您本期已购买了10枚金蛋,请下期继续购买.");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           else if (MTK_Logic.buy_role_buf_list.contains(new Integer(ses.getRoleid())))
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("您刚刚购买过金蛋,每5分钟只能购买1枚,请稍后再买");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           else if (act == 1)
           {
             int r = MTK_Logic.do_buy_Lottery(ses.getRoleid());
 
             if (r == 1)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("恭喜您成功购买了一枚金蛋,祝您幸运常伴,得中大奖!");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
             else if (r == -5)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("您的金砖数量不足,每个金蛋需要100金");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
             else
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("系统忙,请您稍后再试");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
 
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("每枚金蛋需要100金,祝您幸运常伴,得中大奖!");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("确认购买");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(6609);
             gpibean.setP1(1);
             gpibean.setP2(lastpage);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(55);
             gpibean.setContent("取消");
             gpibean.setIs_NewLine(2);
             gpibean.setAct_id(6604);
 
             gpPack.list.add(gpibean);
           }
 
         }
 
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static int send_ggj_my_egg_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       gpPack.setPage_id(6604);
 
       gpPack.setPage_type(1);
 
       gpPack.setTitle("我的金蛋");
 
       gpPack.setImgId(0);
 
       gpPack.setPage_style(7);
 
       gpPack.setRtn_act_id(6603);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       int l_count = MTK_Logic.get_master_lottery_count();
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("剩余" + l_count + "个");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       if (l_count > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("购买");
         gpibean.setIs_NewLine(0);
         gpibean.setAct_id(6609);
         gpibean.setP2(6604);
         gpPack.list.add(gpibean);
       }
       int type;
       int type;
       if (!HDUtil.isActStart(133, SanGuoUtil.DAY_OF_MONTH))
       {
         type = (SanGuoUtil.MONTH + 1) * 100 + SanGuoUtil.DAY_OF_MONTH - 1;
       }
       else
       {
         type = (SanGuoUtil.MONTH + 1) * 100 + SanGuoUtil.DAY_OF_MONTH;
       }
 
       ArrayList my_list = MTK_Logic.getUserLotteryList(ses.getRoleid(), type);
 
       boolean has_free = false;
       if (my_list.size() > 0)
       {
         for (LotteryMTKBean l_info : my_list)
         {
           if (l_info.getState() < 1)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("漂亮的金蛋");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("砸开");
             gpibean.setIs_NewLine(2);
             gpibean.setAct_id(6610);
             gpibean.setP1(l_info.getId());
             gpPack.list.add(gpibean);
 
             if (l_info.getState() < 0)
             {
               has_free = true;
             }
 
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("号码" + (SanGuoUtil.SUBAREA_ID * 10000 + l_info.getId()));
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("   ");
             gpibean.setIs_NewLine(2);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(55);
             gpibean.setContent("查看");
             gpibean.setIs_NewLine(0);
             gpibean.setAct_id(6611);
             gpibean.setP1(l_info.getId());
             gpPack.list.add(gpibean);
           }
 
         }
 
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("您当前没有金蛋.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (has_free)
       {
         UserRole ur = User.getUserManagerCache(req.getSid()).getUserRole();
         if ((ur != null) && ((ur.getLvl() >= 30) || (ur.getRoletype() > 10)))
         {
           MTK_Logic.update_25Lottery(ses.getRoleid());
         }
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(99);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("温馨提示：");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("1.每天的金蛋必须在当天晚上20-22点砸开,过期作废.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("2.金蛋100金砖一个.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("3.前一天的砸奖记录保留至第二天18点之前,到时间即清空.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static int send_ggj_kj_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       int jj_id = req.getP1();
 
       gpPack.setPage_id(6610);
 
       gpPack.setPage_type(1);
 
       gpPack.setTitle("砸金蛋");
 
       gpPack.setImgId(0);
 
       gpPack.setPage_style(7);
 
       gpPack.setRtn_act_id(6604);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       UserRole ur = User.getUserManagerCache(req.getSid()).getUserRole();
 
       if ((ur != null) && (ur.getLvl() < 30) && (ur.getRoletype() < 10))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("必须达到30级才能砸开金蛋,请您努力加油!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (!HDUtil.isActStart(133, SanGuoUtil.DAY_OF_MONTH))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent(HDUtil.getMatchTimeLong(133, SanGuoUtil.DAY_OF_MONTH));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (ur != null)
       {
         LotteryMTKBean l_info = MTK_DAO.getLotteryInfo(ses.getRoleid(), jj_id);
         if ((l_info != null) && (l_info.getState() < 1))
         {
           int nr = MTK_Logic.do_kj_Lottery(jj_id, ses.getRoleid(), l_info.getType(), ses, ur.getName());
           if (nr < 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("系统忙,请稍后再试");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("恭喜您砸金蛋中得'" + LotteryMTKBean.nr_name[nr] + "'");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您砸金蛋中得'" + LotteryMTKBean.nr_name[nr] + "'");
           }
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("系统忙,请稍后再试");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static int send_ggj_detail_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       int jj_id = req.getP1();
 
       gpPack.setPage_id(6611);
 
       gpPack.setPage_type(1);
 
       gpPack.setTitle("我的金蛋");
 
       gpPack.setImgId(0);
 
       gpPack.setPage_style(7);
 
       gpPack.setRtn_act_id(6604);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       LotteryMTKBean l_info = MTK_Logic.getLotteryInfo(ses.getRoleid(), jj_id);
 
       if (l_info != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("号码:" + (SanGuoUtil.SUBAREA_ID * 10000 + l_info.getId()));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (l_info.getState() < 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("未开奖");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("已中得'" + l_info.getNr_Name() + "'");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("系统忙,请稍后再试.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static int send_ggj_present_list_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       gpPack.setPage_id(6605);
 
       gpPack.setPage_type(2);
 
       gpPack.setTitle("奖品列表");
 
       gpPack.setImgId(0);
 
       gpPack.setPage_style(7);
 
       gpPack.setRtn_act_id(6603);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       for (int i = LotteryMTKBean.nr_name_list.length - 1; i > 0; i--)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent(LotteryMTKBean.nr_name_list[i]);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static int send_ggj_present_owner_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       gpPack.setPage_id(6606);
 
       gpPack.setPage_type(2);
 
       gpPack.setTitle("大奖得主列表");
 
       gpPack.setImgId(0);
 
       gpPack.setPage_style(7);
 
       gpPack.setRtn_act_id(6603);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       ArrayList list = MTK_Logic.getMasterLotteryMsgs();
 
       for (String[] msg : list)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(msg[0]);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent(msg[1]);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestGuanggunJie
 * JD-Core Version:    0.6.2
 */