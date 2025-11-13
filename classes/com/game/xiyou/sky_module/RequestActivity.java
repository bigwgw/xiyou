 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.HDUtil;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.FunctionSetting;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.HDNpcBean;
 import com.game.xiyou.bean.HDPhoneBean;
 import com.game.xiyou.bean.HDPhoneFlow;
 import com.game.xiyou.bean.HDPlayerBless;
 import com.game.xiyou.bean.HDPrizeBean;
 import com.game.xiyou.bean.HDRewardBean;
 import com.game.xiyou.bean.MatchSchedule;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.PhoneValidation;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
import com.game.xiyou.db.CortegeDAO;
import com.game.xiyou.db.HDDAO;
import com.game.xiyou.db.New_selecthdDAO;
import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.hd.Activity128;
 import com.game.xiyou.hd.ContNumberHuaFei;
 import com.game.xiyou.hd.DropChipHuaFei;
 import com.game.xiyou.hd.DropChipJinQuan;
 import com.game.xiyou.hd.HD;
 import com.game.xiyou.hd.HD.CJSendPhone;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HDLogic;
 import com.game.xiyou.logic.MAF_Logic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SchoolLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
import com.game.xiyou.logic.VipLogic;
import com.game.xiyou.manager.Session;
 import com.game.xiyou.manager.TaskThread;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.YDCard_Info;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.pay.JinQuanService;
 import com.game.xiyou.pay.PayDAO;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.HashMap;
 import java.util.Hashtable;
 import java.util.Random;
 import java.util.Vector;
 
 public class RequestActivity
 {
   public static int send_gold_end_hour_time = 22;
   public static int send_gold_minute_time = 9;
   public static int send_gold_begin_hour_time = 21;
   public static int send_gold_begin_minut_time_1 = 10;
   public static int send_gold_begin_minut_time_2 = 20;
   public static int send_gold_begin_minut_time_3 = 30;
   public static int send_gold_begin_minut_time_4 = 40;
   public static int send_gold_begin_minut_time_5 = 50;
   public static int send_gold_begin_minut_time_6 = 60;
   public static int send_gold_avg_num = 5;
 
   public static Object lock = new Object();
   public static final int GET_GOLD_MIN_LEVEL = 40;
   public static final int GET_GOLD_MIN_HYD = 60;
   private static Random rnd = new Random();
 
   public static int send_bless_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     HDNpcBean npcbean = HDLogic.getHDNpcInfoById(6);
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
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     String content = req.getP_str1();
     int type = req.getP1();
     req.setP1(0);
 
     gpPack.setPage_id(6007);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle(npcbean.getName());
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     UserRole ur = User.getUserManagerCache(ses.getSid()).getUserRole();
     if (ur == null) {
       RequestProcess.sendMsgBox(rps, "获取用户信息失败");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
 
     if (type == 1)
     {
       if ((content != null) && (!content.equals("")) && (content.indexOf(" ") == -1)) {
         MTK_Logic.strFilter(content, "");
         if (HDLogic.insert_player_blessing(ses.getRoleid(), ur.getName(), content)) {
           RequestProcess.sendMsgBox(rps, "祝福语发送成功！");
           if (HD.playerBlessings.size() > 0)
             HD.playerBlessings.put(Integer.valueOf(ses.getRoleid()), ur.getName() + "说“" + content + "”");
           else
             ChatLogic.addAreaChat(1, 1001, npcbean.getName(), ur.getName() + "说“" + content + "”");
         }
         else {
           RequestProcess.sendMsgBox(rps, "祝福语发送失败！");
         }
       } else {
         RequestProcess.sendMsgBox(rps, "祝福内容不合法,请您重新输入！");
       }
       return send_blessing_list(req, rps, ses);
     }if (type == 2)
     {
       long time = HDLogic.getPlayerBlessingTime(ses.getRoleid());
       if ((time <= 0L) || (System.currentTimeMillis() - time < 7200000L)) {
         RequestProcess.sendMsgBox(rps, "没到领取时间");
         return 1;
       }
       HDPrizeBean pb = HDLogic.getHDPrizeByActID(6);
       if (pb != null) {
         int rtn = HDUtil.addHDReward(pb, 6, ur, 0);
         if (rtn == 1) {
           if (pb.getGid() > 0) {
             Goods_Bean gb = Goods_Logic.getGoodsInfo(pb.getGid());
             if (gb != null) {
               int reward = HDLogic.insertActivityBonus(ur.getId(), 0, 6);
               if (reward == 1) {
                 Goods_Logic.userAddGoods(ur.getId(), pb.getGid(), pb.getCount(), 90);
                 ChatLogic.addSystemMessage(ur.getId(), "您成功领取了" + pb.getCount() + HDUtil.lc_name[pb.getCtype()] + gb.getName() + ",祝您游戏愉快");
                 RequestProcess.sendMsgBox(rps, "您成功领取了" + pb.getCount() + HDUtil.lc_name[pb.getCtype()] + gb.getName() + ",祝您游戏愉快");
               } else {
                 RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
               }
             }
           }
         }
         else RequestProcess.sendMsgBox(rps, HDUtil.addRewardBugLog(rtn, pb, ses)); 
       }
       else
       {
         RequestProcess.sendMsgBox(rps, "领取错误");
       }
       return send_blessing_list(req, rps, ses);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setContent("   " + npcbean.getTitle());
 
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if ((User.getLvl(ses.getSid()) >= 40) || (User.getTransformTimes(User.getRoleType(ses.getSid())) >= 1))
     {
       long time = HDLogic.getPlayerBlessingTime(ses.getRoleid());
       if (time > 0L) {
         HDPrizeBean pb = HDLogic.getHDPrizeByActID(6);
         if ((pb != null) && (pb.getStatus() == 1)) {
           Goods_Bean gb = Goods_Logic.getGoodsInfo(pb.getGid());
           if (gb != null) {
             String name = gb.getName();
             if (System.currentTimeMillis() - time >= 7200000L) {
               int bug = HDUtil.addHDReward(pb, 6, ur, 0);
               if (bug == 1) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(53);
                 gpibean.setContent("领取" + name);
                 gpibean.setAct_id(6007);
                 gpibean.setP1(2);
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               } else {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent(HDUtil.addRewardBugLog(bug, pb, ses));
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
             } else {
               long a = 120L - (System.currentTimeMillis() - time) / 60000L;
               long hour = a / 60L;
               long min = a - hour * 60L;
               String str = "";
               if (hour > 0L)
                 str = hour + "小时" + min + "分钟";
               else {
                 str = min + "分钟";
               }
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("离领取" + name + "剩余:");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(16);
               gpibean.setContent(str);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("我想说:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(30);
         gpibean.setContent("");
         gpibean.setP1(25);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确认");
         gpibean.setAct_id(6007);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(16);
       gpibean.setContent("40级以上的玩家可以在这里写下自己想说的话哦！");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(" ");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("其它玩家留言");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(6008);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("活动说明");
     gpibean.setIs_NewLine(0);
     gpibean.setAct_id(6012);
     gpibean.setP1(6);
     gpibean.setP2(6007);
     gpPack.list.add(gpibean);
 
     HDExplain(gpibean, gpPack, npcbean.getDescr());
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_blessing_list(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(6008);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("留言板");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(7);
 
     gpPack.setRtn_act_id(6007);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = HDLogic.getAllPlayerBlessingList();
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setContent("请在这里留下你的足迹..");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     int N = 0;
     if (list.size() % 20 > 0) {
       N = list.size() / 20;
       N++;
     } else {
       N = list.size() / 20;
     }
 
     int pageid = req.getP5();
     if (pageid >= N) {
       pageid = 0;
     }
 
     int pAGE_COUNT = 20;
     int start = pAGE_COUNT * pageid;
 
     for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
     {
       HDPlayerBless bean = (HDPlayerBless)list.get(i);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(bean.getName());
       gpibean.setAct_id(780);
       gpibean.setP1(bean.getRoleid());
       gpibean.setP2(6008);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(13);
       gpibean.setContent(":" + bean.getContent());
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     if (N > 1)
     {
       if (pageid != 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("上一页");
         gpibean.setAct_id(6008);
         gpibean.setP5(pageid - 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("下一页");
       gpibean.setAct_id(6008);
       gpibean.setP5(pageid + 1);
       if (pageid == 0)
         gpibean.setIs_NewLine(1);
       else {
         gpibean.setIs_NewLine(0);
       }
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(pageid + 1 + "/" + N);
       gpibean.setAct_id(6008);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_pay_reward_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     HDNpcBean npcbean = HDLogic.getHDNpcInfoById(1);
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
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     gpPack.setPage_id(6009);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle(npcbean.getName());
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setIs_NewLine(1);
     gpibean.setContent("   " + npcbean.getTitle());
     gpPack.list.add(gpibean);
 
     if ((SanGuoUtil.is_yd()) && (User.getLvl(ses.getSid()) >= 50) && (SanGuoUtil.getAppname().equals("sky"))) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setIs_NewLine(1);
       gpibean.setContent("领取金仙");
       gpibean.setAct_id(6021);
       gpPack.list.add(gpibean);
     }
 
     HDRewardBean hr = HDLogic.getRewardLogs(ses.getRoleid(), 1);
     int paymoney = 0;
     if (hr != null) {
       if (hr.getType1() > 0) {
         paymoney += 3000;
       }
       if (hr.getType2() > 0) {
         paymoney += 5000;
       }
       if (hr.getType3() > 0) {
         paymoney += 10000;
       }
       paymoney += hr.getGold_con();
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setIs_NewLine(1);
     gpibean.setContent("您今日已充值" + paymoney + "金");
     gpPack.list.add(gpibean);
 
     ArrayList list = HDLogic.getHDPrizeList(1);
     if ((list == null) || ((list != null) && (list.size() == 0))) {
       RequestProcess.sendMsgBox(rps, "没有活动奖品,请联系客服!");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
 
     for (int i = 0; i < list.size(); i++) {
       HDPrizeBean bean = (HDPrizeBean)list.get(i);
       if (bean != null)
       {
         if (bean.getGid() >= 1000) {
           int gid = bean.getGid();
           String goodname = "";
           if (gid == 1000)
             goodname = "4-7级宝石";
           else if (gid == 1001)
             goodname = "5-8级宝石";
           else if (gid == 1002) {
             goodname = "7-10级宝石";
           }
           int rtn = HDLogic.getPlayerReward(ses.getRoleid(), bean.getType(), 1);
           if (rtn >= bean.getMaxcount()) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setIs_NewLine(1);
             gpibean.setContent(goodname);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setIs_NewLine(0);
             gpibean.setContent("  已抽取");
             gpPack.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setIs_NewLine(1);
             gpibean.setContent("抽取" + goodname);
             gpibean.setAct_id(6064);
             gpibean.setP1(bean.getId());
             gpibean.setP2(paymoney);
             gpPack.list.add(gpibean);
           }
         }
         else 
         {
           Goods_Bean gb = Goods_Logic.getGoodsInfo(bean.getGid());
           if (gb != null)
           {
             String name = bean.getCount() + HDUtil.lc_name[bean.getCtype()] + gb.getName();
             int rtn = HDLogic.getPlayerReward(ses.getRoleid(), bean.getType(), 1);
             if (rtn >= bean.getMaxcount()) {
               boolean bool = HDLogic.isAddCortegeExpGoods(gb.getId());
               if (bool) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(53);
                 gpibean.setIs_NewLine(1);
                 gpibean.setContent("使用" + gb.getName());
                 gpibean.setP1(bean.getGid());
                 gpibean.setAct_id(6056);
                 gpPack.list.add(gpibean);
               } else {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setIs_NewLine(1);
                 gpibean.setContent(name);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(15);
                 gpibean.setIs_NewLine(0);
                 if (rtn == 1)
                   gpibean.setContent("  已领取");
                 else {
                   gpibean.setContent("  已领取" + rtn + "次");
                 }
                 gpPack.list.add(gpibean);
               }
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setIs_NewLine(1);
               gpibean.setContent("领取" + name);
               gpibean.setAct_id(6010);
               gpibean.setP1(bean.getId());
               gpibean.setP2(paymoney);
               gpPack.list.add(gpibean);
             }
           }
         }
       }
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("活动说明");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(6012);
     gpibean.setP1(1);
     gpibean.setP2(6009);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("温馨提示：每种奖励如果当日不领取，次日将无法领取哦!");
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
 
   public static int send_pay_reward_page2(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int npcid = req.getP1();
     HDNpcBean npcbean = HDLogic.getHDNpcInfoById(npcid);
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
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     gpPack.setPage_id(6032);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle(npcbean.getName());
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setIs_NewLine(1);
     gpibean.setContent("   " + npcbean.getTitle());
     gpPack.list.add(gpibean);
 
     HDRewardBean hr = HDLogic.getRewardLogs(ses.getRoleid(), npcid);
     int paymoney = 0;
     if (hr != null) {
       if (hr.getType1() > 0) {
         paymoney += 3000;
       }
       if (hr.getType2() > 0) {
         paymoney += 5000;
       }
       if (hr.getType3() > 0) {
         paymoney += 10000;
       }
       paymoney += hr.getGold_con();
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setIs_NewLine(1);
     gpibean.setContent("您今日已充值" + paymoney + "金");
     gpPack.list.add(gpibean);
 
     ArrayList list = HDLogic.getHDPrizeList(npcid);
     if ((list == null) || ((list != null) && (list.size() == 0))) {
       RequestProcess.sendMsgBox(rps, "没有活动奖品,请联系客服!");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
 
     for (int i = 0; i < list.size(); i++) {
       HDPrizeBean bean = (HDPrizeBean)list.get(i);
       if (bean != null) {
         Goods_Bean gb = Goods_Logic.getGoodsInfo(bean.getGid());
         if (gb != null)
         {
           String name = bean.getCount() + HDUtil.lc_name[bean.getCtype()] + gb.getName();
           int rtn = HDLogic.getPlayerReward(ses.getRoleid(), bean.getType(), npcid);
           if (rtn >= bean.getMaxcount()) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setIs_NewLine(1);
             gpibean.setContent(name);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setIs_NewLine(0);
             if (rtn == 1)
               gpibean.setContent("  已领取");
             else {
               gpibean.setContent("  已领取" + rtn + "次");
             }
             gpPack.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setIs_NewLine(1);
             gpibean.setContent("领取" + name);
             gpibean.setAct_id(6010);
             gpibean.setP1(bean.getId());
             gpibean.setP2(paymoney);
             gpibean.setP3(npcid);
             gpPack.list.add(gpibean);
           }
         }
       }
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("活动说明");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(6012);
     gpibean.setP1(npcid);
     gpibean.setP2(6032);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("温馨提示：每种奖励如果当日不领取，次日将无法领取哦!");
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
 
   public static int send_get_pay_reward(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int id = req.getP1();
     int money = req.getP2();
     int npcid = req.getP3();
     boolean flag = true;
     if (npcid != 146) {
       npcid = 1;
     }
 
     HDPrizeBean bean = HDLogic.getHDPrizeByID(id);
     if (bean != null) {
       int month = 0;
       int day = 0;
       int roleid = ses.getRoleid();
       if (TaskThread.now_date != null)
       {
         day = SanGuoUtil.DAY_OF_MONTH;
         month = SanGuoUtil.MONTH + 1;
 
         Goods_Bean gb = Goods_Logic.getGoodsInfo(bean.getGid());
         if ((gb == null) || (bean.getGold() <= 0)) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "奖励物品不存在,请联系客服.");
           if (npcid == 146) {
             req.setP1(npcid);
             return 5;
           }
           return 1;
         }
 
         if (money <= 0) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "亲,您今天没有充值哟!充值" + bean.getGold() + "金砖,您将可以领取" + bean.getCount() + HDUtil.lc_name[bean.getCtype()] + gb.getName() + "哦!");
           if (npcid == 146) {
             req.setP1(npcid);
             return 5;
           }
           return 1;
         }
 
         int rtn = HDDAO.getPlayerReward(ses.getRoleid(), bean.getType(), npcid);
         if (rtn >= bean.getMaxcount()) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您今天已经领取过充值" + bean.getGold() + "金砖奖励的" + gb.getName() + "哟!西游祝您天天有好心情");
           if (npcid == 146) {
             req.setP1(npcid);
             return 5;
           }
           return 1;
         }
 
         if (rtn < 0) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
           if (npcid == 146) {
             req.setP1(npcid);
             return 5;
           }
           return 1;
         }
 
         int gold = HDDAO.getPlayerConvertGold(roleid, month, day, npcid);
         if ((gold == 0) || (gold < bean.getGold())) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "继续充值" + (bean.getGold() - gold) + "金砖,将可以领取" + bean.getCount() + HDUtil.lc_name[bean.getCtype()] + gb.getName() + "哦!");
           if (npcid == 146) {
             req.setP1(npcid);
             return 5;
           }
           return 1;
         }
 
         int rtn1 = HDLogic.updatePlayerConvertGold(ses.getRoleid(), gold - bean.getGold(), bean.getType(), month, day, npcid);
         if (rtn1 == 1)
         {
           flag = false;
           int ret = Goods_Logic.userAddGoods(ses.getRoleid(), bean.getGid(), bean.getCount(), 25);
           if (ret == 1)
           {
             RequestProcess.sendMsgBox(rps, "恭喜您成功领取充值" + bean.getGold() + "金砖赠送的" + gb.getName() + bean.getCount() + "个,祝您游戏愉快,好运连连!");
             ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您成功领取充值" + bean.getGold() + "金砖赠送的" + gb.getName() + bean.getCount() + "个,祝您游戏愉快,好运连连!");
             if (npcid == 146) {
               req.setP1(npcid);
               return 5;
             }
             return send_pay_reward_page(req, rps, ses);
           }
 
           req.setP1(1);
           return 2;
         }
 
         flag = false;
         RequestProcess.sendMsgBox(rps, "添加奖品记录异常!");
         if (npcid == 146) {
           req.setP1(npcid);
           return 5;
         }
         return 1;
       }
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "无法领取奖励,请联系客服!");
       if (npcid == 146) {
         req.setP1(npcid);
         return 5;
       }
       return send_pay_reward_page(req, rps, ses);
     }
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_pay_reward_error(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int type = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(6011);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(6009);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (type == 1)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试.");
     }
     else if (type == 2)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "不要再来捣乱啦!你已经成功领取过了哦.");
     }
     else if (type == 4)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "还没收到礼物吗？您还未符合领取的条件哦,赶快去查看活动详情吧!");
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_cortege_exp_ys_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int page = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(6056);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(6009);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (page > 0) {
       gpPack.setRtn_act_id(page);
     }
 
     Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if (gb != null) {
       gpPack.setTitle("使用" + gb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("  " + gb.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (mgb == null) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(12);
         gpibean.setContent(" 您没有" + gb.getName() + "可以给仙宠使用");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int fightcount = HDUtil.getFightCountByGid(gid);
       if (fightcount > 0) {
         ArrayList<CortegeBean> cblist = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
         if ((cblist != null) && (cblist.size() > 0)) {
           int i = 0;
           for (CortegeBean cortege : cblist) {
             int addexp = HDUtil.useCortegeGoodsExp(fightcount, cortege.getLvl());
             if (addexp > 0)
             {
               int lvl = SanGuoLogic.getLvlByCurExp(cortege.getExp() + addexp);
               String exp = "";
               if (lvl > cortege.getLvl())
                 exp = "(升至" + lvl + "级)";
               else {
                 exp = "(+" + addexp + ")";
               }
               if (HDUtil.addCortegeExp(User.getLvl(ses.getRoleid()), lvl, cortege.getRoletype()))
               {
                 i++;
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(20);
                 gpibean.setContent(cortege.getLvl() + "级" + cortege.getName());
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(16);
                 gpibean.setContent(exp);
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("      ");
                 gpibean.setIs_NewLine(2);
                 gpPack.list.add(gpibean);
 
                 if (mgb != null)
                 {
                   if (addexp > 0) {
                     gpibean = new GLN_Page_Item_Bean();
                     gpibean.setType(62);
                     gpibean.setContent("选择");
                     gpibean.setAct_id(6027);
                     gpibean.setP1(gid);
                     gpibean.setP2(cortege.getId());
                     gpibean.setP3(page);
                     gpibean.setIs_NewLine(0);
                     gpPack.list.add(gpibean);
                   }
                 }
               }
             }
           }
           if (i == 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("您没有可使用这个物品的仙宠");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您没有副将");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("战斗次数经验为0，请联系客服");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("没有该物品");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("使用说明:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(" 1.0级仙宠不能使用");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(" 2.仙宠等级超过人物10级不能使用");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_gold_brick(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       HDNpcBean bean = HDLogic.getHDNpcInfoById(11);
       if (bean == null) {
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
       if (bean.getState() == 0) {
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
 
       int act = req.getP1();
      
       gpPack.setPage_id(6023);
 
       gpPack.setPage_type(1);
 
       gpPack.setTitle(bean.getName());
 
       gpPack.setPage_style(7);
 
       gpPack.setRtn_act_id(0);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       if (System.currentTimeMillis() - HDUtil.last_check_master_time > 2000L)
       {
         HDUtil.master_time = HDDAO.getMaster_time();
         HDUtil.last_check_master_time = System.currentTimeMillis();
       }
 
       int hor = Integer.parseInt(Util.formatTime(HDUtil.master_time.getTime(), "HH"));
       int min = Integer.parseInt(Util.formatTime(HDUtil.master_time.getTime(), "mm"));
       int day = Integer.parseInt(Util.formatTime(HDUtil.master_time.getTime(), "dd"));
 
       if (act != 9) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(20);
         gpibean.setIs_NewLine(1);
         gpibean.setContent("   " + bean.getTitle());
         gpPack.list.add(gpibean);
 
         if ((hor == send_gold_end_hour_time) && (min > send_gold_minute_time))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("本次秒金砖活动已经结束,请关注其它活动！");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(55);
           gpibean.setContent("说明");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(4493);
           gpPack.list.add(gpibean);
         }
         else if ((hor >= send_gold_begin_hour_time) && (hor <= send_gold_end_hour_time))
         {
           int time = 0;
           if (hor == send_gold_begin_hour_time)
           {
             if (min < send_gold_begin_minut_time_1)
             {
               HDUtil.FREE_SEND_GOLD_TIMER = 1;
               time = 2110;
             }
             else if (min < send_gold_begin_minut_time_2)
             {
               HDUtil.FREE_SEND_GOLD_TIMER = 2;
               time = 2120;
             }
             else if (min < send_gold_begin_minut_time_3)
             {
               HDUtil.FREE_SEND_GOLD_TIMER = 3;
               time = 2130;
             }
             else if (min < send_gold_begin_minut_time_4)
             {
               HDUtil.FREE_SEND_GOLD_TIMER = 4;
               time = 2140;
             }
             else if (min < send_gold_begin_minut_time_5)
             {
               HDUtil.FREE_SEND_GOLD_TIMER = 5;
               time = 2150;
             }
             else if (min < send_gold_begin_minut_time_6)
             {
               HDUtil.FREE_SEND_GOLD_TIMER = 6;
               time = 2200;
             }
 
           }
           else if ((hor == send_gold_end_hour_time) && (min < send_gold_begin_minut_time_1))
           {
             HDUtil.FREE_SEND_GOLD_TIMER = 7;
             time = 2300;
           }
 
           HDUtil.FREE_SEND_GOLD_LAST_COUNT = HDUtil.FREE_SEND_GOLD_TIMER * send_gold_avg_num;
 
           int fc_count = HDLogic.getLastGoldCount(day);
           if (fc_count <= 0)
           {
             if (HDUtil.FREE_SEND_GOLD_TIMER == 7)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("金砖已经全部秒完,感谢你的参与,请关注汉风西游其它活动！");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("说明");
               gpibean.setIs_NewLine(1);
               gpibean.setAct_id(6012);
               gpibean.setP1(11);
               gpibean.setP2(6023);
               gpPack.list.add(gpibean);
             }
             else if (time != 2300)
             {
               if (time == 2200)
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("本段活动免费金砖已经被领取完,下一发放时间:" + time / 100 + ":0" + (time + 100) % 100);
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
               else
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("本段活动免费金砖已经被领取完,下一发放金砖时间:" + time / 100 + ":" + (time + 100) % 100);
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("可抢免费1000金砖");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("本日剩余" + fc_count * 1000 + "金砖");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(55);
               gpibean.setContent("刷新");
               gpibean.setAct_id(6023);
               gpibean.setP1(0);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("敬请关注!!!");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("说明");
               gpibean.setIs_NewLine(0);
               gpibean.setAct_id(6012);
               gpibean.setP1(11);
               gpibean.setP2(6023);
               gpPack.list.add(gpibean);
             }
             else
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("免费金砖已经全部发完!");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
 
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("免费金砖发放ING...");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             if (HDLogic.hasGetFreeGold(req.getAccount_id()))
             {
               String[] userinfo = HDLogic.getFreeGoldUserInfo(req.getAccount_id());
               if ((userinfo != null) && (userinfo.length > 0)) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("您在" + userinfo[2] + "区的角色" + userinfo[1] + "(" + userinfo[0] + ")" + "已经在本次活动中已经成功秒到1000金砖了,剩下的机会请让给其他玩家吧,感谢您的参与！");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
 
             }
             else
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("抢金砖");
               gpibean.setIs_NewLine(1);
               gpibean.setAct_id(6023);
               gpibean.setP1(9);
               gpPack.list.add(gpibean);
 
               HDExplain(gpibean, gpPack, bean.getDescr());
             }
           }
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("金砖发放将于每天21:00开始,欢迎您积极参与抢金砖活动!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(18);
           gpibean.setContent("敬请关注!!!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("查看说明");
           gpibean.setIs_NewLine(0);
           gpibean.setAct_id(6012);
           gpibean.setP1(11);
           gpibean.setP2(6023);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(99);
           gpibean.setContent("");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           HDExplain(gpibean, gpPack, bean.getDescr());
         }
 
         if (HDUtil.FREE_SEND_GOLD_TIMER >= 7)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(55);
           gpibean.setContent("第七批中奖列表");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(6024);
           gpibean.setP1(7);
           gpPack.list.add(gpibean);
         }
         if (HDUtil.FREE_SEND_GOLD_TIMER >= 6)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(55);
           gpibean.setContent("第六批中奖列表");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(6024);
           gpibean.setP1(6);
           gpPack.list.add(gpibean);
         }
         if (HDUtil.FREE_SEND_GOLD_TIMER >= 5)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(55);
           gpibean.setContent("第五批中奖列表");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(6024);
           gpibean.setP1(5);
           gpPack.list.add(gpibean);
         }
         if (HDUtil.FREE_SEND_GOLD_TIMER >= 4)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(55);
           gpibean.setContent("第四批中奖列表");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(6024);
           gpibean.setP1(4);
           gpPack.list.add(gpibean);
         }
         if (HDUtil.FREE_SEND_GOLD_TIMER >= 3)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(55);
           gpibean.setContent("第三批中奖列表");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(6024);
           gpibean.setP1(3);
           gpPack.list.add(gpibean);
         }
         if (HDUtil.FREE_SEND_GOLD_TIMER >= 2)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(55);
           gpibean.setContent("第二批中奖列表");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(6024);
           gpibean.setP1(2);
           gpPack.list.add(gpibean);
         }
         if (HDUtil.FREE_SEND_GOLD_TIMER >= 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(55);
           gpibean.setContent("第一批中奖列表");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(6024);
           gpibean.setP1(1);
           gpPack.list.add(gpibean);
         }
 
       }
       else if (User.getLvl(ses.getSid()) >= 30)
       {
         if (HDUtil.FREE_SEND_GOLD_GET_TIMES >= HDUtil.FREE_SEND_GOLD_LAST_COUNT)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("很遗憾，您这次没秒到金砖，继续努力！");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         } else {
           synchronized (lock)
           {
             if (HDUtil.FREE_SEND_GOLD_GET_TIMES >= HDUtil.FREE_SEND_GOLD_LAST_COUNT)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("很遗憾，您这次没秒到金砖，继续努力！");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
             else
             {
               int r = HDLogic.do_GetFree_Gold_Brick(req.getAccount_id(), ses.getRoleid(), User.getUserName(req.getSid()), hor, day);
               if (r == 1)
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("恭喜您！成功秒到1000金砖！祝您游戏愉快！");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
               else
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("很遗憾，您这次没秒到金砖，继续努力！");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
             }
           }
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("很遗憾，您这次没秒到金砖，继续努力！");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
 
       return 1;
     } catch (Exception e) {
       e.printStackTrace();
     }return -9;
   }
 
   public static int send_gold_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int date = req.getP1();
 
     gpPack.setPage_id(6024);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("获奖名单");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(7);
 
     gpPack.setRtn_act_id(6023);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int day = Integer.parseInt(Util.formatTime(HDUtil.master_time.getTime(), "dd"));
 
     ArrayList list = HDLogic.get_gold_list_today_time(date, day);
 
     if ((list != null) && (list.size() > 0))
     {
       int N = 0;
       if (list.size() % 50 > 0)
       {
         N = list.size() / 50;
         N++;
       }
       else
       {
         N = list.size() / 50;
       }
 
       int pageid = req.getP5();
       if (pageid >= N)
       {
         pageid = 0;
       }
       if (N > 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("更多");
         gpibean.setAct_id(6024);
         gpibean.setP1(date);
         gpibean.setP2(day);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       int pAGE_COUNT = 50;
       int start = pAGE_COUNT * pageid;
 
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         String str = (String)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(str);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (N > 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("更多");
         gpibean.setAct_id(6024);
         gpibean.setP1(date);
         gpibean.setP2(day);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有获奖名单");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_all_hd_help(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       int actid = req.getP1();
       int pageid = req.getP2();
       HDNpcBean bean = HDLogic.getHDNpcInfoById(actid);
       if (bean == null) {
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
 
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       gpPack.setPage_id(6012);
 
       gpPack.setPage_type(2);
 
       gpPack.setTitle("活动说明");
 
       gpPack.setImgId(0);
 
       gpPack.setPage_style(3);
 
       gpPack.setRtn_act_id(pageid);
 
       gpPack.setRtn_p1(0);
       if (pageid == 6032) {
         gpPack.setRtn_p1(actid);
       }
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       
       HDExplain(gpibean, gpPack, bean.getDescr());
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static int cj_get_jiaozi(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       int actid = req.getP1();
 
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       gpPack.setPage_id(6025);
 
       gpPack.setPage_type(2);
 
       gpPack.setTitle("春节使者");
 
       gpPack.setImgId(0);
 
       gpPack.setPage_style(3);
 
       gpPack.setRtn_act_id(0);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       if (!FunctionSettingLogic.getHDStateFromMaster(14)) {
         RoleLogic.lockRoleLogon(1000, ses.getRoleid(), -1, "非活动期间领取饺子.");
       }
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       if (actid == 1) {
         try {
           Goods_Bean gbean = Goods_Logic.getGoodsInfo(308);
           if (gbean != null) {
             if (!HDLogic.isGetReward(ses.getRoleid(), 14)) {
               int rtn = HDLogic.insertActivityBonus(ses.getRoleid(), 1, 14);
               if (rtn == 1) {
                 Goods_Logic.userAddGoods(ses.getRoleid(), 308, 1, 90);
                 ChatLogic.addSystemMessage(ses.getRoleid(), "您成功领取了一个饺子,快去物品杂物栏查看吧!");
                 RequestProcess.sendMsgBox(rps, "成功领取一个饺子");
               } else {
                 RequestProcess.sendMsgBox(rps, "领取失败,请稍后再试");
               }
             } else {
               RequestProcess.sendMsgBox(rps, "您已经成功领取过饺子了");
             }
           }
           else RequestProcess.sendMsgBox(rps, "没有饺子"); 
         }
         catch (Exception e)
         {
           RequestProcess.sendMsgBox(rps, "领取失败,请稍后再试");
         }
         req.setP1(0);
         return cj_get_jiaozi(req, rps, ses);
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("  初一至初五，每天在线都达到2小时的30级以上玩家，初五当天即可获赠饺子1个");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       int ol2h_days = MTK_Logic.get_online2H_days(ses.getRoleid());
       if ((ol2h_days >= 5) && (User.getLvl(ses.getSid()) >= 30))
       {
         if (!HDLogic.isGetReward(ses.getRoleid(), 14))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("恭喜您初一至初五每天在线已满2小时");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("领取奖励饺子");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(6025);
           gpibean.setP1(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("奖励饺子已领取 ");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您目前" + ol2h_days + "天在线满2小时  ");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(55);
         gpibean.setContent("查");
         gpibean.setIs_NewLine(0);
         gpibean.setAct_id(6026);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("初一至初五，每天在线均达到2小时的30级以上玩家，初五当天即可获赠饺子1个！");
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
 
   public static int send_2H_online_logs_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       gpPack.setPage_id(6026);
 
       gpPack.setPage_type(2);
 
       gpPack.setTitle("在线记录");
 
       gpPack.setImgId(0);
 
       gpPack.setPage_style(7);
 
       gpPack.setRtn_act_id(6025);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("初一至初五，每天在线都达到2小时的30级以上玩家，初五当天即可获赠饺子1个");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       Vector ol2h_list = MTK_Logic.get_online2H_list(ses.getRoleid());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("31日");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (ol2h_list.contains(new Integer(31)))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("在线满2小时");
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
 
       for (int i = 1; i <= 4; i++)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(i + "日");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (ol2h_list.contains(new Integer(i)))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("在线满2小时");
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
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e) {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static int send_online_prize_page(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
       final GLN_Page_Pack gpPack = new GLN_Page_Pack();
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       final int actid = 18;
       final HDNpcBean bean = HDLogic.getHDNpcInfoById(actid);
       if (bean == null) {
           RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
           RequestProcess.sendSiteInfo(req, rps, ses);
           return 1;
       }
       if (!bean.isOpen()) {
           RequestProcess.sendMsgBox(rps, "活动已结束!");
           RequestProcess.sendSiteInfo(req, rps, ses);
           return 1;
       }
       if (!bean.ifCanGetPrize()) {
           RequestProcess.sendMsgBox(rps, "系统繁忙中,请在凌晨六点后再领取.");
           RequestProcess.sendSiteInfo(req, rps, ses);
           return 1;
       }
       gpPack.setPage_id(6028);
       gpPack.setPage_type(1);
       gpPack.setTitle(bean.getName());
       gpPack.setImgId(0);
       gpPack.setPage_style(9);
       gpPack.setRtn_act_id(0);
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
       final HDPrizeBean pb = HDLogic.getHDPrizeByActID(actid);
       final UserRole ur = User.getUserManagerCache(ses.getSid()).getUserRole();
       if (req.getP1() == 2) {
           final int rtn = HDUtil.addHDReward(pb, actid, ur, 0);
           UserRole ur1 = User.getUserManagerCache(req.getSid()).getUserRole();
           if (rtn == 1) {
               if (pb.getGid() > 0) {
                   final Goods_Bean gb = Goods_Logic.getGoodsInfo(pb.getGid());
                   if (gb != null) {
                       final int reward = HDLogic.insertActivityBonus(ur.getId(), 1, actid);
                       if (reward == 1) {
                           Goods_Logic.userAddGoods(ur.getId(), pb.getGid(), pb.getCount(), 90);
                           ChatLogic.addSystemMessage(ur.getId(), "您成功领取了" + pb.getCount() + HDUtil.lc_name[pb.getCtype()] + gb.getName() + ",祝您游戏愉快");
                           RequestProcess.sendMsgBox(rps, "您成功领取了" + pb.getCount() + HDUtil.lc_name[pb.getCtype()] + gb.getName() + ",祝您游戏愉快");
                       }
                       else {
                           RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
                       }
                   }
               }
           }
           else {
               RequestProcess.sendMsgBox(rps, HDUtil.addRewardBugLog(rtn, pb, ses));
           }
           req.setP1(0);
           return send_online_prize_page(req, rps, ses);
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setIs_NewLine(1);
       gpibean.setContent("   " + bean.getTitle());
       gpPack.list.add(gpibean);
       if (pb != null) {
           final Goods_Bean gb2 = Goods_Logic.getGoodsInfo(pb.getGid());
           if (gb2 != null) {
               final int bug = HDUtil.addHDReward(pb, actid, ur, 0);
               UserRole ur1 = User.getUserManagerCache(req.getSid()).getUserRole();
               if (bug == 1) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(53);
                   gpibean.setContent("我要领取" + gb2.getName());
                   gpibean.setAct_id(6028);
                   gpibean.setP1(2);
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
               }
               else {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent(HDUtil.addRewardBugLog(bug, pb, ses));
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
               }
           }
       }
       else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("缺少活动奖励信息(" + actid + ")");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("活动说明");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6012);
       gpibean.setP1(18);
       gpibean.setP2(6028);
       gpPack.list.add(gpibean);
       HDExplain(gpibean, gpPack, bean.getDescr());
       rps.bufHT.put(600, gpPack);
       return 1;
   }
 
   public static int send_huan_bao_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
       int actid = 20;
       HDNpcBean bean = HDLogic.getHDNpcInfoById(actid);
       if (bean == null) {
         RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
       if (!bean.isOpen()) {
         RequestProcess.sendMsgBox(rps, "活动已结束!");
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
       int p1 = req.getP1();
       if (p1 == 1) {
         duan_huan_sapling(req, rps, ses);
       }
 
       gpPack.setPage_id(6055);
 
       gpPack.setPage_type(1);
 
       gpPack.setTitle(bean.getName());
 
       gpPack.setPage_style(3);
 
       gpPack.setRtn_act_id(0);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setIs_NewLine(1);
       gpibean.setContent("   " + bean.getTitle());
       gpPack.list.add(gpibean);
 
       MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), 314);
       int smnum = 0;
       if (mygoods != null) {
         smnum = mygoods.getNum();
       }
       int count = HDLogic.getPlayerRewardLogsToday(ses.getRoleid(), 20);
       if (count == 0) {
         if (smnum >= 10) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("兑换神秘礼品");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(6055);
           gpibean.setP1(1);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(20);
           gpibean.setContent("您当前拥有:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if (smnum <= 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent(smnum + "颗树苗加油哦!");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent(smnum + "颗树苗(再收集" + (10 - smnum) + "颗树苗,可以兑换神秘礼品一份哟!)");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("今天已经兑换过奖品,活动期间每天可以兑换一次哟!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("活动说明");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6012);
       gpibean.setP1(20);
       gpibean.setP2(6055);
       gpPack.list.add(gpibean);
 
       HDExplain(gpibean, gpPack, bean.getDescr());
 
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     catch (Exception e)
     {
       e.printStackTrace();
       return -9;
     }
 
     return 1;
   }
 
   public static int duan_huan_sapling(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     String msg = "";
     MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), 314);
 
     boolean can_get = false;
     int roleid = ses.getRoleid();
     int count = HDLogic.getPlayerRewardLogsToday(roleid, 20);
     if (count == 0)
     {
       can_get = true;
     }
     if (can_get)
     {
       if ((mygoods != null) && (mygoods.getNum() >= 10))
       {
         int randnum = 0;
         String goods_name = "";
 
         randnum = new Random().nextInt(200);
         if (randnum < 60)
         {
           TempLogic.userAddMoney(ses.getRoleid(), 2000, 21, 0, 0);
           goods_name = "2000银两";
         }
         else if (randnum < 80)
         {
           TempLogic.userAddMoney(ses.getRoleid(), 5000, 21, 0, 0);
           goods_name = "5000银两";
         }
         else if (randnum < 90)
         {
           TempLogic.userAddMoney(ses.getRoleid(), 10000, 21, 0, 0);
           goods_name = "10000银两";
 
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "兑换小树苗,获得'10000银两'");
         }
         else if (randnum < 92)
         {
           TempLogic.userAddMoney(ses.getRoleid(), 50000, 21, 0, 0);
           goods_name = "50000银两";
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "兑换小树苗,获得'50000银两'");
         }
         else if (randnum < 152)
         {
           User.increateRoleExp(ses.getRoleid(), 10000);
           User.reloadUserRole(ses.getSid());
           User.playerUpgrade(ses.getSid());
           User.reloadUserRole(ses.getSid());
           goods_name = " 10000经验";
         }
         else if (randnum < 162)
         {
           User.increateRoleExp(ses.getRoleid(), 20000);
           User.reloadUserRole(ses.getSid());
           User.playerUpgrade(ses.getSid());
           User.reloadUserRole(ses.getSid());
           goods_name = " 20000经验";
         }
         else if (randnum < 164)
         {
           User.increateRoleExp(ses.getRoleid(), 100000);
           User.reloadUserRole(ses.getSid());
           User.playerUpgrade(ses.getSid());
           User.reloadUserRole(ses.getSid());
           goods_name = " 100000经验";
         }
         else if (randnum <= 168)
         {
           TempLogic.userAddGold(ses.getRoleid(), 50, 51, 0, 0);
           goods_name = " 50金砖";
         }
         else if (randnum <= 170)
         {
           TempLogic.userAddGold(ses.getRoleid(), 100, 51, 0, 0);
           goods_name = " 100金砖";
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "兑换小树苗,获得'100金砖'");
         }
         else if (randnum <= 174)
         {
           Goods_Logic.userAddGoods(ses.getRoleid(), 147, 1, 34);
           goods_name = "1个初级仙宠金丹";
         }
         else if (randnum <= 178)
         {
           Goods_Logic.userAddGoods(ses.getRoleid(), 148, 1, 34);
           goods_name = "1个高级仙宠金丹";
 
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "兑换小树苗,获得一个'高级仙宠金丹'");
         }
         else if (randnum <= 180)
         {
           Goods_Logic.userAddGoods(ses.getRoleid(), 149, 1, 34);
           goods_name = "1个特级仙宠金丹";
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "兑换小树苗,获得一个'特级仙宠金丹'");
         }
         else if (randnum <= 184)
         {
           Goods_Logic.userAddGoods(ses.getRoleid(), 68, 1, 34);
           goods_name = "1个收妖银葫";
         }
         else if (randnum <= 185)
         {
           Goods_Logic.userAddGoods(ses.getRoleid(), 69, 1, 34);
           goods_name = "1个收仙金葫";
 
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "兑换小树苗,获得一个'收仙金葫'");
         }
         else if (randnum <= 189)
         {
           Goods_Logic.userAddGoods(ses.getRoleid(), 79, 1, 34);
           goods_name = "1个微光之匙";
         }
         else if (randnum <= 191)
         {
           Goods_Logic.userAddGoods(ses.getRoleid(), 80, 1, 34);
           goods_name = "1个星光之匙";
         }
         else if (randnum <= 192)
         {
           Goods_Logic.userAddGoods(ses.getRoleid(), 81, 1, 34);
           goods_name = "1个月光之匙";
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "兑换小树苗,获得一个'月光之匙'");
         }
         else if (randnum <= 196)
         {
           Goods_Logic.userAddGoods(ses.getRoleid(), 157, 1, 34);
           goods_name = "1个原石宝锤";
         }
         else if (randnum <= 197)
         {
           Goods_Logic.userAddGoods(ses.getRoleid(), 158, 1, 34);
           goods_name = "1个精石宝锤";
         }
         else if (randnum <= 198)
         {
           Goods_Logic.userAddGoods(ses.getRoleid(), 159, 1, 34);
           goods_name = "1个灵石宝锤";
 
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "兑换小树苗,获得一个'灵石宝锤'");
         }
         else if (randnum <= 199)
         {
           Goods_Logic.userAddGoods(ses.getRoleid(), 78, 1, 34);
           goods_name = "1个救命毫毛.";
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "兑换小树苗,获得一个'救命毫毛'");
         }
 
         msg = "恭喜您成功用10棵树苗兑换获得了" + goods_name;
 
         int rtn = HDLogic.insertActivityBonus(roleid, 1, 20);
         if (rtn == 1)
         {
           Goods_Logic.userAddGoods(ses.getRoleid(), 314, -10, 2);
           ChatLogic.addSystemMessage(ses.getRoleid(), msg);
         }
       }
       else
       {
         msg = "兑换礼品需要10棵树苗喔.";
       }
     }
     else
     {
       msg = "今天已经兑换过奖品,活动期间每天可以兑换一次哟!";
     }
 
     RequestProcess.sendMsgBox(rps, msg);
     req.setP1(0);
     return send_huan_bao_page(req, rps, ses);
   }
 
   public static int send_315ChouJiangPage(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
       HDNpcBean bean = HDLogic.getHDNpcInfoById(83);
       if (bean == null) {
         RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
       if (!bean.isOpen()) {
         RequestProcess.sendMsgBox(rps, "活动已结束!");
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
 
       gpPack.setPage_id(6150);
 
       gpPack.setPage_type(1);
 
       gpPack.setTitle(bean.getName());
 
       gpPack.setPage_style(3);
 
       gpPack.setRtn_act_id(0);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       if (req.getP1() == 1) {
         if (req.getP2() >= 1) {
           RequestProcess.sendMsgBox(rps, "对不起,您目前没有抽奖资格,继续充值可以获得抽奖机会!");
         } else {
           UserRole user = User.getUserManagerCache(ses.getSid()).getUserRole();
           RequestProcess.sendMsgBox(rps, HDLogic.pay_send_prize(user));
         }
         req.setP1(0);
         req.setP2(0);
         return send_315ChouJiangPage(req, rps, ses);
       }
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setIs_NewLine(1);
       gpibean.setContent("   " + bean.getTitle());
       gpPack.list.add(gpibean);
 
       int num = HDLogic.getUser315ChouJiangNum(ses.getRoleid(), 83);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("您还拥有" + num + "次抽奖机会");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("我要抽大奖");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6150);
       gpibean.setP1(1);
       if (num < 1) {
         gpibean.setP2(1);
       }
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("获奖名单");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6151);
       gpPack.list.add(gpibean);
 
       HDExplain(gpibean, gpPack, bean.getDescr());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("活动说明");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6012);
       gpibean.setP1(83);
       gpibean.setP2(6150);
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
 
   public static int send_315ChouJianglist(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(6151);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("获奖名单");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(7);
 
     gpPack.setRtn_act_id(6150);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = HDLogic.get_315_HD_User_List();
 
     if ((list != null) && (list.size() > 0))
     {
       int N = 0;
       if (list.size() % 50 > 0)
       {
         N = list.size() / 50;
         N++;
       }
       else
       {
         N = list.size() / 50;
       }
 
       int pageid = req.getP5();
       if (pageid >= N)
       {
         pageid = 0;
       }
       if (N > 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("更多");
         gpibean.setAct_id(6151);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       int pAGE_COUNT = 50;
       int start = pAGE_COUNT * pageid;
 
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         String str = (String)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(str);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (N > 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("更多");
         gpibean.setAct_id(6151);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有获奖名单");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_cj_jinquan_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     HDNpcBean bean = HDLogic.getHDNpcInfoById(23);
     if (bean == null) {
       RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
     if (!bean.isOpen()) {
       RequestProcess.sendMsgBox(rps, "活动已结束!");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
 
     int act = req.getP1();
 
     gpPack.setPage_id(6078);
     gpPack.setPage_type(2);
     gpPack.setPage_style(3);
     gpPack.setTitle(bean.getName());
     gpPack.setImgId(0);
 
     gpPack.setRtn_act_id(0);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setIs_NewLine(1);
     gpibean.setContent("   " + bean.getTitle());
     gpPack.list.add(gpibean);
 
     if (HDUtil.isNewRole(ses.getSid(), ses.getRoleid(), 23)) {
       if (act == 1) {
         if (!PayDAO.exitPresentBySkyID(req.getAccount_id(), 424))
         {
           if (!HDDAO.getFree_JinQuan_Card(req.getAccount_id()).booleanValue())
           {
             if ((PayDAO.insertPresentLogsBySkyID(req.getAccount_id(), "", 424)) && (HDDAO.addPlayerChongJiBaoMingLogs(ses.getRoleid())))
               RequestProcess.sendMsgBox(rps, "您已经成功报名,30级以后不要忘记来老夫这领取10元金券哦!");
             else {
               RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
             }
             req.setP1(0);
             send_cj_jinquan_page(req, rps, ses);
             return 1;
           }
 
           RequestProcess.sendMsgBox(rps, "您账号其他角色已经领过10元汉风券,不能重复领取");
           return 1;
         }
       }
       else if (act == 2) {
         RequestProcess.sendMsgBox(rps, " 莫要戏弄老夫，待少侠30级后再来此激活");
         return 1;
       }
 
       if (!PayDAO.exitPresentBySkyID(req.getAccount_id(), 424))
       {
         int last_count = HDLogic.getAll_JinQuan_Card_Count();
         if (last_count > 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("一个帐号只能领取一张10元汉风券");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("领取汉风券");
           gpibean.setAct_id(6078);
           gpibean.setP1(1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("10元汉风券已发完,感谢您参与本次活动!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       } else {
         boolean join = HDLogic.isJoinCJActivity(ses.getRoleid());
         if (join) {
           if (User.getLvl(ses.getSid()) < 30) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("已领取10元未激活汉风券,30级可激活");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             int last_count = HDLogic.getAll_JinQuan_Card_Count();
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("当前剩余的汉风券:");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(12);
             gpibean.setContent(last_count + "张");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("我要激活");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(6078);
             gpibean.setP1(2);
             gpPack.list.add(gpibean);
           }
           else
           {
             YDCard_Info card_info = HDLogic.getJinQuan_Card_info(req.getAccount_id(), ses.getRoleid());
 
             if (card_info == null) {
               int last_count = HDLogic.getAll_JinQuan_Card_Count();
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("当前剩余的汉风券：");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent(last_count + "张");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
 
               if (last_count <= 0) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(15);
                 gpibean.setContent("非常遗憾,您晚了一步.");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
               else {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(15);
                 gpibean.setContent("(请激活10元汉风券)");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(53);
                 gpibean.setContent("我要激活");
                 gpibean.setIs_NewLine(1);
                 gpibean.setAct_id(6079);
                 gpibean.setP1(9);
                 gpPack.list.add(gpibean);
               }
             }
             else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("10元汉风券:");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               if (card_info.getState() == 1) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("卡号:" + card_info.getCardnum().substring(0, card_info.getCardnum().length() - 2) + "**");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("密码:" + card_info.getCardpwd().substring(0, card_info.getCardpwd().length() - 2) + "**");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(53);
                 gpibean.setContent("马上充值");
                 gpibean.setIs_NewLine(1);
                 gpibean.setAct_id(6080);
                 gpPack.list.add(gpibean);
               } else {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(15);
                 gpibean.setContent("卡号" + card_info.getCardnum().substring(0, card_info.getCardnum().length() - 2) + "**已充值");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
             }
           }
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("您账号的其他角色已领取10元汉风券.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("活动期间注册的玩家才能领取汉风券哦.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     HDExplain(gpibean, gpPack, bean.getDescr());
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("活动说明");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(6012);
     gpibean.setP1(23);
     gpibean.setP2(6078);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_use_jinquan_card(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int act = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(6079);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("10元汉风券");
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(6078);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (FunctionSettingLogic.getHDStateFromMaster(23)) {
       if (HDUtil.isNewRole(ses.getSid(), ses.getRoleid(), 23))
       {
         boolean join = HDLogic.isJoinCJActivity(ses.getRoleid());
         if (join)
         {
           if (act == 2) {
             RequestProcess.sendMsgBox(rps, "30级以上才能激活，赶快去升级吧！");
             req.setP1(0);
             return send_use_jinquan_card(req, rps, ses);
           }if (act == 9)
           {
             if (HDDAO.getFree_JinQuan_Card(req.getAccount_id()).booleanValue())
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("您账号其他角色已经成功激活了汉风券,不能重复打开。");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
             else
             {
               int r = HDLogic.do_GetFree_JinQuan_Card(req.getAccount_id(), ses.getRoleid(), User.getUserName(req.getSid()));
 
               if (r > 0)
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(15);
                 gpibean.setContent("祝贺您成功激活了10元汉风券!");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(15);
                 gpibean.setContent("请您尽快使用.");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 YDCard_Info card_info = HDLogic.getJinQuan_Card_info(req.getAccount_id(), ses.getRoleid());
 
                 if (card_info != null)
                 {
                   if (card_info.getState() == 1) {
                     gpibean = new GLN_Page_Item_Bean();
                     gpibean.setType(15);
                     gpibean.setContent("卡号:" + card_info.getCardnum().substring(0, card_info.getCardnum().length() - 2) + "**");
                     gpibean.setIs_NewLine(1);
                     gpPack.list.add(gpibean);
 
                     gpibean = new GLN_Page_Item_Bean();
                     gpibean.setType(15);
                     gpibean.setContent("密码:" + card_info.getCardpwd().substring(0, card_info.getCardpwd().length() - 2) + "**");
                     gpibean.setIs_NewLine(1);
                     gpPack.list.add(gpibean);
 
                     gpibean = new GLN_Page_Item_Bean();
                     gpibean.setType(53);
                     gpibean.setContent("马上充值");
                     gpibean.setIs_NewLine(1);
                     gpibean.setAct_id(6080);
                     gpPack.list.add(gpibean);
                   } else {
                     gpibean = new GLN_Page_Item_Bean();
                     gpibean.setType(15);
                     gpibean.setContent("卡号" + card_info.getCardnum().substring(0, card_info.getCardnum().length() - 2) + "**已充值");
                     gpibean.setIs_NewLine(1);
                     gpPack.list.add(gpibean);
                   }
                 }
 
               }
               else
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(15);
                 gpibean.setContent("非常遗憾,您晚了一步.");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("可打开充值卡已经全部被打开.请您继续关注其他活动.");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
             }
 
           }
           else
           {
             int last_count = HDLogic.getAll_JinQuan_Card_Count();
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("当前未激活的汉风券:");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(12);
             gpibean.setContent(last_count + "张");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             if (User.getLvl(ses.getSid()) < 30)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("到达30级后才可激活，查看卡密.");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("我要激活");
               gpibean.setIs_NewLine(1);
               gpibean.setAct_id(6079);
               gpibean.setP1(2);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("可激活汉风券数量有限,请快快升级,先到先得!");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
             else
             {
               YDCard_Info card_info = HDLogic.getJinQuan_Card_info(req.getAccount_id(), ses.getRoleid());
 
               if (card_info == null)
               {
                 if (last_count <= 0)
                 {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(15);
                   gpibean.setContent("非常遗憾,您晚了一步.");
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
 
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent("汉风券已经全部被激活.请您继续关注其他活动.");
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
 
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(20);
                   gpibean.setContent("此物品已作废.");
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
                 }
                 else
                 {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(15);
                   gpibean.setContent("恭喜您到达30级!");
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
 
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(53);
                   gpibean.setContent("我要激活");
                   gpibean.setIs_NewLine(1);
                   gpibean.setAct_id(6079);
                   gpibean.setP1(9);
                   gpPack.list.add(gpibean);
 
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent("可激活汉风券数量有限,请快快升级,先到先得!");
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
                 }
 
               }
               else
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(15);
                 gpibean.setContent("卡号:" + card_info.getCardnum());
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(15);
                 gpibean.setContent("密码:" + card_info.getCardpwd());
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
             }
           }
 
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您没有报名");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       } else {
         RequestProcess.sendMsgBox(rps, "您不是新注册的玩家！");
         req.setP1(4);
         return RequestMyArticle.send_item_myphysic(req, rps, ses);
       }
     } else {
       RequestProcess.sendMsgBox(rps, "活动已经结束");
       req.setP1(4);
       return RequestMyArticle.send_item_myphysic(req, rps, ses);
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_cj_jin_quan_exchange_gold(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     YDCard_Info card_info = HDLogic.getJinQuan_Card_info(req.getAccount_id(), ses.getRoleid());
     if (card_info == null) {
       RequestProcess.sendMsgBox(rps, "对不起,兑换失败,请稍后再试!");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
     FluctuantCache.getInstance().terminateCacheObject("getJinQuan_Card_info|" + req.getAccount_id() + "|" + ses.getRoleid());
 
     if (HDDAO.updateJiHuoJinQuanState(req.getAccount_id()) <= 0) {
       RequestProcess.sendMsgBox(rps, "对不起,兑换失败,请稍后再试!");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
     RequestProcess.sendMsgBox(rps, JinQuanService.jinJuanCharge_new(ses.getRoleid(), card_info.getCardnum(), card_info.getCardpwd()));
     req.setP1(0);
     return send_cj_jinquan_page(req, rps, ses);
   }
 
   public static int send_pay_stone_page(SanguoRequest req, SanguoResponse rps, Session ses) {
     int id = req.getP1();
     int money = req.getP2();
     boolean flag = true;
     HDPrizeBean bean = HDLogic.getHDPrizeByID(id);
     if (bean != null) {
       int month = 0;
       int day = 0;
       int roleid = ses.getRoleid();
       if (TaskThread.now_date != null)
       {
         day = SanGuoUtil.DAY_OF_MONTH;
         month = SanGuoUtil.MONTH + 1;
         String goodname = "";
         int gid = bean.getGid();
         if (gid == 1000)
           goodname = "4-7级宝石一块";
         else if (gid == 1001)
           goodname = "5-8级宝石一块";
         else if (gid == 1002) {
           goodname = "7-10级宝石一块";
         }
         if (money <= 0) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "亲,您今天没有充值哟!充值" + bean.getGold() + "金砖,您将可以抽取" + goodname + "哦!");
           return 1;
         }
 
         int rtn = HDDAO.getPlayerReward(ses.getRoleid(), bean.getType(), 1);
         if (rtn >= bean.getMaxcount()) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您今天已经抽取过充值" + bean.getGold() + "金砖奖励的随机" + goodname + "哟!西游祝您天天有好心情");
           return 1;
         }
 
         if (rtn < 0) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
           return 1;
         }
 
         int gold = HDDAO.getPlayerConvertGold(roleid, month, day, 1);
         if ((gold == 0) || (gold < bean.getGold())) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "继续充值" + (bean.getGold() - gold) + "金砖,将可以抽取" + goodname + "哦!");
           return 1;
         }
         int rtn1 = HDLogic.updatePlayerConvertGold(ses.getRoleid(), gold - bean.getGold(), bean.getType(), month, day, 1);
         if (rtn1 != 1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "添加奖品记录异常!");
           return 1;
         }
 
         StoneBean sbean = null;
         Random rnd = new Random();
         int r_int = rnd.nextInt(100);
         int next_lvl = 0;
 
         if (gid == 1000)
         {
           if (r_int < 40)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 4, 4);
           }
           else if (r_int < 70)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 5, 4);
           }
           else if (r_int < 90)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 6, 4);
           }
           else
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 7, 4);
           }
         }
         else if (gid == 1001)
         {
           if (r_int < 40)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 5, 4);
           }
           else if (r_int < 70)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 6, 4);
           }
           else if (r_int < 90)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 7, 4);
           }
           else
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 8, 4);
           }
         }
         else if (gid == 1002)
         {
           if (r_int < 40)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 7, 4);
           }
           else if (r_int < 70)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 8, 4);
           }
           else if (r_int < 90)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 9, 4);
           }
           else
           {
             int upll = rnd.nextInt(100);
 
             if (upll < 70)
             {
               next_lvl = 10;
             }
             else if (upll < 85)
             {
               next_lvl = 11;
             }
             else if (upll < 95)
             {
               next_lvl = 12;
             }
             else
             {
               next_lvl = 13;
             }
 
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), next_lvl, 4);
           }
         }
 
         if (sbean != null) {
           if (sbean.getLevel() > 7)
           {
             if (next_lvl <= 10)
             {
               ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "参与幸运宝石活动得到" + sbean.getLevel() + "级" + sbean.getName() + "一块");
             }
             else
             {
               ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "参与幸运宝石活动得到" + StoneBean.K_TYPE_NAME[sbean.getK_type()] + sbean.getK_Val() + sbean.getName() + 
                 "一块");
             }
           }
           RequestProcess.sendMsgBox(rps, "恭喜您参与幸运宝石活动得到" + sbean.getLevel() + "级" + sbean.getName() + "一块");
           ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您参与幸运宝石活动得到" + sbean.getLevel() + "级" + sbean.getName() + "一块");
         } else {
           RequestProcess.sendMsgBox(rps, "抽取异常!");
           return 1;
         }
       }
     }
     return send_pay_reward_page(req, rps, ses);
   }
 
   public static int send_HD_Get_Tlz(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     HDNpcBean bean = HDLogic.getHDNpcInfoById(32);
     if (bean == null) {
       RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
     if (!bean.isOpen()) {
       RequestProcess.sendMsgBox(rps, "活动已结束!");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
 
     boolean flag = true;
     int act = req.getP1();
     int user_id = req.getP2();
 
     req.setP1(0);
     req.setP2(0);
 
     gpPack.setPage_id(6081);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle(bean.getName());
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setIs_NewLine(1);
     gpibean.setContent("   " + bean.getTitle());
     gpPack.list.add(gpibean);
 
     if (TaskThread.now_date != null) {
       int month = 0;
       int day = 0;
       day = SanGuoUtil.DAY_OF_MONTH;
       month = TaskThread.now_date.getMonth() + 1;
       int addSinew;
       if (act != 0) {
         UserRole ur = User.getUserManagerCache(ses.getSid()).getUserRole();
         if (ur == null) {
           RequestProcess.sendMsgBox(rps, "网络异常，请重新登录");
           return 1;
         }
 
         int valueId = 0;
         addSinew = 0;
         switch (act) {
         case 1:
           ArrayList<UserRole> tudilist = SchoolLogic.getUserList_By_T(ses.getRoleid());
           if ((tudilist != null) && (tudilist.size() > 0)) {
             for (UserRole userRole : tudilist) {
               if (user_id == userRole.getId()) {
                 valueId = user_id;
                 addSinew = userRole.getLvl();
                 break;
               }
             }
           }
           break;
         case 2:
           int teacherId = SchoolLogic.getUserTeacher(ses.getRoleid());
           if (teacherId > 0) {
             UserRole t_user = TempLogic.getUserRoleBuf(teacherId);
             if (t_user != null) {
               valueId = teacherId;
               addSinew = t_user.getLvl();
               user_id = 1000;
             }
           }
           break;
         }
 
         if ((valueId <= 0) || (SiteLogic.getUserWhere(valueId) == null)) {
           RequestProcess.sendMsgBox(rps, "没有体力值可领取");
           return 1;
         }
 
         int maxSinew = 200;
         if (ur.getLvl() > 20)
         {
           maxSinew += (ur.getLvl() - 20) / 10 * 30;
         }
         if (ur.getSinew() + addSinew > maxSinew) {
           addSinew = maxSinew - ur.getSinew();
         }
         if (addSinew <= 0) {
           RequestProcess.sendMsgBox(rps, "您的体力值已经达到上限，无法领取");
           return 1;
         }
 
         int rtn = MTK_Logic.insertFeastPresentLogs(ses.getRoleid(), month, day, user_id);
         if (rtn == -1) {
           RequestProcess.sendMsgBox(rps, "网络真的很繁忙");
           return 1;
         }
         int r = RoleDAO.do_add_sinew(ses.getRoleid(), addSinew);
         if (r > 0)
         {
           ur.setSinew(ur.getSinew() + addSinew);
           ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您成功领取了" + addSinew + "点体力值！");
           RequestProcess.sendMsgBox(rps, "你领取了" + addSinew + "点体力值！");
         }
         return send_HD_Get_Tlz(req, rps, ses);
       }
 
       ArrayList<UserRole> tudilist = SchoolLogic.getUserList_By_T(ses.getRoleid());
       if ((tudilist != null) && (tudilist.size() > 0)) {
         for (UserRole userRole : tudilist) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(16);
           gpibean.setContent(userRole.getName() + "(" + userRole.getLvl() + "级)");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if (SiteLogic.getUserWhere(userRole.getId()) != null) {
             int count = MTK_Logic.GetFeastPresentCount(ses.getRoleid(), month, day, userRole.getId()).intValue();
             if (count < 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("领取" + userRole.getLvl() + "点体力");
               gpibean.setAct_id(6081);
               gpibean.setP1(1);
               gpibean.setP2(userRole.getId());
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("体力值已领取");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
           else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("徒弟不在线");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您还没有收徒哦！");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (SchoolLogic.getUserTeacher(ses.getRoleid()) > 0) {
         UserRole t_user = TempLogic.getUserRoleBuf(
           SchoolLogic.getUserTeacher(ses.getRoleid()));
         if (t_user != null) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("师傅:" + t_user.getName());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if (SiteLogic.getUserWhere(t_user.getId()) != null) {
             int count = MTK_Logic.GetFeastPresentCount(ses.getRoleid(), month, day, 1000).intValue();
             if (count < 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取" + t_user.getLvl() + "体力");
               gpibean.setP1(2);
               gpibean.setAct_id(6081);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("体力值已领取");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("师傅不在线");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(50);
           gpibean.setContent("师傅不在线");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("您还没有师傅哦！");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       HDExplain(gpibean, gpPack, bean.getDescr());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("活动说明");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6012);
       gpibean.setP1(32);
       gpibean.setP2(6081);
       gpPack.list.add(gpibean);
     } else {
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_cj_send_huafei(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int actid = 146;
     int pageid = 6302;
     int roleid = ses.getUserId();
     int p1=req.getP1();
     int p2=req.getP2();
     HDNpcBean bean = HDLogic.getHDNpcInfoById(actid);
    
     if (bean == null) {
       RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
     if (!bean.isOpen()) {
       RequestProcess.sendMsgBox(rps, "活动已结束!");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
     gpPack.setPage_id(pageid);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle(bean.getName());
 
     gpPack.setPage_style(7);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setIs_NewLine(1);
     gpibean.setContent("   " + bean.getTitle());
     gpPack.list.add(gpibean);
     
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setIs_NewLine(1);
     gpibean.setContent(bean.getDescr());
     gpPack.list.add(gpibean);
    
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("随机金仙礼盒*1、初级仙宠金丹*20、VIP2");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("需要等级：0");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1465)==-1) {
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("领取");
     gpibean.setAct_id(6303);
     gpibean.setP1(5);
     gpibean.setP2(1465);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
     }else if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1465)==1){
  	   gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("已领取");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
     }
     
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("100W银两、封神榜*1");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("需要等级：10");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1461)==-1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("领取");
       gpibean.setAct_id(6303);
       gpibean.setP1(1);
       gpibean.setP2(1461);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
       }else if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1461)==1){
    	   gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("已领取");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("千年蟠桃*5、封神榜*1");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("需要等级：20");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1462)==-1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("领取");
           gpibean.setAct_id(6303);
           gpibean.setP1(2);
           gpibean.setP2(1462);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           }else if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1462)==1){
        	   gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("已领取");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
           }
       
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("3000金砖、封神榜*1");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("需要等级：25");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1464)==-1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("领取");
       gpibean.setAct_id(6303);
       gpibean.setP1(4);
       gpibean.setP2(1464);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
       }else if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1464)==1){
    	   gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("已领取");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
       }
       
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("10000金砖、封神榜*1");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("需要等级：30");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1463)==-1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("领取");
           gpibean.setAct_id(6303);
           gpibean.setP1(3);
           gpibean.setP2(1463);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           }else if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1463)==1){
        	   gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("已领取");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
           }
       
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("高级仙宠金丹*100、封神榜*1");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("需要等级：40");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1466)==-1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("领取");
           gpibean.setAct_id(6303);
           gpibean.setP1(6);
           gpibean.setP2(1466);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           }else if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1466)==1){
        	   gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("已领取");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
           }
       
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("随机金仙礼盒*1、三级灵珠*30");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("需要等级：50");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1467)==-1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("领取");
           gpibean.setAct_id(6303);
           gpibean.setP1(7);
           gpibean.setP2(1467);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           }else if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1467)==1){
        	   gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("已领取");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
           }
       
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("奇珍灵石*1、转生丹*1");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("需要等级：60");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1468)==-1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("领取");
           gpibean.setAct_id(6303);
           gpibean.setP1(8);
           gpibean.setP2(1468);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           }else if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1468)==1){
        	   gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("已领取");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
           }
       
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("初级坐骑丹*100、钱袋子*100");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("需要等级：70");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1469)==-1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("领取");
           gpibean.setAct_id(6303);
           gpibean.setP1(9);
           gpibean.setP2(1469);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           }else if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1469)==1){
        	   gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("已领取");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
           }
       
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("老君金丹*2、5000金砖");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("需要等级：80");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1470)==-1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("领取");
           gpibean.setAct_id(6303);
           gpibean.setP1(10);
           gpibean.setP2(1470);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           }else if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1470)==1){
        	   gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("已领取");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
           }
       
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("特级仙宠金丹*100、5000金砖");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("需要等级：90");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1471)==-1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("领取");
           gpibean.setAct_id(6303);
           gpibean.setP1(11);
           gpibean.setP2(1471);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           }else if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1471)==1){
        	   gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("已领取");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
           }
       
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("第6批自选金仙*1、10000金砖");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("需要等级：100");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1472)==-1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("领取");
           gpibean.setAct_id(6303);
           gpibean.setP1(12);
           gpibean.setP2(1472);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           }else if(New_selecthdDAO.selectPlayerHdlingqu(actid, roleid, 1472)==1){
        	   gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("已领取");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
           }
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_cj_huafei_bm(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int p1 = req.getP1();
     int lastPage = req.getP2();
     int roleid = ses.getUserId();
     int roleid1 = ses.getRoleid();
     int actid=146;
     int pageid = 6303;
     int rtn ;
     String msg = "";
     switch (p1) {
     case 1:
    	 if(User.getLvl(roleid1)<10) {
    		 RequestProcess.sendMsgBox(rps, "您还没有达到10级，无法领取，抓紧升级吧！");
    	   break;
    	 }
    	 rtn=0;
    	 rtn=New_selecthdDAO.addPlayerHdlingqu(actid, roleid, lastPage);
       if(rtn==1) {
    	   RoleDAO.updateRoleAtt(ses.getRoleid(), 1000000, "update xiyou_user_role set silver = silver + ? where id = ?");
    	   Goods_Logic.userAddGoods(ses.getRoleid(), 447, 1, 8);
    	   ChatLogic.addSystemMessage(ses.getRoleid(), "成功领取了开服福利、100W银两、封神榜*1！");
    	   msg = "领取成功！";
       }else if(rtn==-1){
    	   msg = "您已经领取过了";
       }else {
      	 msg = "领取错误！"+rtn+"请联系管理员"+lastPage;
       }
       RequestProcess.sendMsgBox(rps, msg);
       break;
     case 2:
    	 if(User.getLvl(roleid1)<20) {
    		 RequestProcess.sendMsgBox(rps, "您还没有达到20级，无法领取，抓紧升级吧！");
    	   break;
    	 }
    	 rtn=0;
    	 rtn=New_selecthdDAO.addPlayerHdlingqu(actid, roleid, lastPage);
         if(rtn==1) {
      	   Goods_Logic.userAddGoods(ses.getRoleid(), 429, 5, 8);
      	   Goods_Logic.userAddGoods(ses.getRoleid(), 447, 1, 8);
      	   ChatLogic.addSystemMessage(ses.getRoleid(), "成功领取了开服福利、千年蟠桃*5、封神榜*1！");
      	   msg = "领取成功！";
         }else if(rtn==-1){
      	   msg = "您已经领取过了";
         }else {
        	 msg = "领取错误！"+rtn+"请联系管理员"+lastPage;
         }
         RequestProcess.sendMsgBox(rps, msg);
         break;
     case 3:
    	 if(User.getLvl(roleid1)<30) {
    		 RequestProcess.sendMsgBox(rps, "您还没有达到30级，无法领取，抓紧升级吧！");
    	   break;
    	 }
    	 rtn=0;
    	 rtn=New_selecthdDAO.addPlayerHdlingqu(actid, roleid, lastPage);
         if(rtn==1) {
        	 TempLogic.userAddGold(ses.getRoleid(),10000, 2, 0, 0);
      	   Goods_Logic.userAddGoods(ses.getRoleid(), 447, 1, 8);
      	   ChatLogic.addSystemMessage(ses.getRoleid(), "成功领取了开服福利、10000金砖、封神榜*1！");
      	   msg = "领取成功！";
         }else if(rtn==-1){
      	   msg = "您已经领取过了";
         }else {
        	 msg = "领取错误！"+rtn+"请联系管理员"+lastPage;
         }
         RequestProcess.sendMsgBox(rps, msg);
         break;
     case 4:
    	 if(User.getLvl(roleid1)<25) {
    		 RequestProcess.sendMsgBox(rps, "您还没有达到25级，无法领取，抓紧升级吧！");
    	   break;
    	 }
    	 rtn=0;
    	 rtn=New_selecthdDAO.addPlayerHdlingqu(actid, roleid, lastPage);
         if(rtn==1) {
        	 TempLogic.userAddGold(ses.getRoleid(),3000, 2, 0, 0);
      	   Goods_Logic.userAddGoods(ses.getRoleid(), 447, 1, 8);
      	   ChatLogic.addSystemMessage(ses.getRoleid(), "成功领取了开服福利、3000金砖、封神榜*1！");
      	   msg = "领取成功！";
         }else if(rtn==-1){
      	   msg = "您已经领取过了";
         }else {
        	 msg = "领取错误！"+rtn+"请联系管理员"+lastPage;
         }
         RequestProcess.sendMsgBox(rps, msg);
         break;
     case 5:
    	 rtn=0;
    	 rtn=New_selecthdDAO.addPlayerHdlingqu(actid, roleid, lastPage);
         if(rtn==1) {
           Goods_Logic.userAddGoods(ses.getRoleid(), 502, 1, 8);
           VipLogic.upOrCreateVipRoleInfo(ses.getRoleid(), 10000);
      	   Goods_Logic.userAddGoods(ses.getRoleid(), 505, 20, 8);
      	   ChatLogic.addSystemMessage(ses.getRoleid(), "成功领取了开服福利、随机金仙礼盒*1、初级仙宠金丹[绑]*20、VIP2！");
      	   msg = "领取成功！";
         }else if(rtn==-1){
      	   msg = "您已经领取过了";
         }else {
        	 msg = "领取错误！"+rtn+"请联系管理员"+lastPage;
         }
         RequestProcess.sendMsgBox(rps, msg);
         break;
     case 6:
    	 if(User.getLvl(roleid1)<40) {
    		 RequestProcess.sendMsgBox(rps, "您还没有达到40级，无法领取，抓紧升级吧！");
    	   break;
    	 }
    	 rtn=0;
    	 rtn=New_selecthdDAO.addPlayerHdlingqu(actid, roleid, lastPage);
         if(rtn==1) {
           Goods_Logic.userAddGoods(ses.getRoleid(), 506, 100, 8);
      	   Goods_Logic.userAddGoods(ses.getRoleid(), 447, 1, 8);
      	   ChatLogic.addSystemMessage(ses.getRoleid(), "成功领取了开服福利、高级仙宠金丹[绑]*100、封神榜*1！");
      	   msg = "领取成功！";
         }else if(rtn==-1){
      	   msg = "您已经领取过了";
         }else {
        	 msg = "领取错误！"+rtn+"请联系管理员"+lastPage;
         }
         RequestProcess.sendMsgBox(rps, msg);
         break;
     case 7:
    	 if(User.getLvl(roleid1)<50) {
    		 RequestProcess.sendMsgBox(rps, "您还没有达到50级，无法领取，抓紧升级吧！");
    	   break;
    	 }
    	 rtn=0;
    	 rtn=New_selecthdDAO.addPlayerHdlingqu(actid, roleid, lastPage);
         if(rtn==1) {
           Goods_Logic.userAddGoods(ses.getRoleid(), 502, 1, 8);
      	   Goods_Logic.userAddGoods(ses.getRoleid(), 510, 30, 8);
      	   ChatLogic.addSystemMessage(ses.getRoleid(), "成功领取了开服福利、随机金仙礼盒*1、三级灵珠[绑]*30！");
      	   msg = "领取成功！";
         }else if(rtn==-1){
      	   msg = "您已经领取过了";
         }else {
        	 msg = "领取错误！"+rtn+"请联系管理员"+lastPage;
         }
         RequestProcess.sendMsgBox(rps, msg);
         break;
     case 8:
    	 if(User.getLvl(roleid1)<60) {
    		 RequestProcess.sendMsgBox(rps, "您还没有达到60级，无法领取，抓紧升级吧！");
    	   break;
    	 }
    	 rtn=0;
    	 rtn=New_selecthdDAO.addPlayerHdlingqu(actid, roleid, lastPage);
         if(rtn==1) {
           Goods_Logic.userAddGoods(ses.getRoleid(), 156, 1, 8);
      	   Goods_Logic.userAddGoods(ses.getRoleid(), 460, 1, 8);
      	   ChatLogic.addSystemMessage(ses.getRoleid(), "成功领取了开服福利、奇珍灵石*1、转生丹[绑]*1！");
      	   msg = "领取成功！";
         }else if(rtn==-1){
      	   msg = "您已经领取过了";
         }else {
        	 msg = "领取错误！"+rtn+"请联系管理员"+lastPage;
         }
         RequestProcess.sendMsgBox(rps, msg);
         break;
     case 9:
    	 if(User.getLvl(roleid1)<70) {
    		 RequestProcess.sendMsgBox(rps, "您还没有达到70级，无法领取，抓紧升级吧！");
    	   break;
    	 }
    	 rtn=0;
    	 rtn=New_selecthdDAO.addPlayerHdlingqu(actid, roleid, lastPage);
         if(rtn==1) {
           Goods_Logic.userAddGoods(ses.getRoleid(), 488, 100, 8);
      	   Goods_Logic.userAddGoods(ses.getRoleid(), 496, 100, 8);
      	   ChatLogic.addSystemMessage(ses.getRoleid(), "成功领取了开服福利、初级坐骑丹[绑]*100、钱袋子*100！");
      	   msg = "领取成功！";
         }else if(rtn==-1){
      	   msg = "您已经领取过了";
         }else {
        	 msg = "领取错误！"+rtn+"请联系管理员"+lastPage;
         }
         RequestProcess.sendMsgBox(rps, msg);
         break;
     case 10:
    	 if(User.getLvl(roleid1)<80) {
    		 RequestProcess.sendMsgBox(rps, "您还没有达到80级，无法领取，抓紧升级吧！");
    	   break;
    	 }
    	 rtn=0;
    	 rtn=New_selecthdDAO.addPlayerHdlingqu(actid, roleid, lastPage);
         if(rtn==1) {
        	 TempLogic.userAddGold(ses.getRoleid(),5000, 2, 0, 0);
      	   Goods_Logic.userAddGoods(ses.getRoleid(), 431, 2, 8);
      	   ChatLogic.addSystemMessage(ses.getRoleid(), "成功领取了开服福利、老君金丹[绑]*2、5000金砖！");
      	   msg = "领取成功！";
         }else if(rtn==-1){
      	   msg = "您已经领取过了";
         }else {
        	 msg = "领取错误！"+rtn+"请联系管理员"+lastPage;
         }
         RequestProcess.sendMsgBox(rps, msg);
         break;
     case 11:
    	 if(User.getLvl(roleid1)<90) {
    		 RequestProcess.sendMsgBox(rps, "您还没有达到90级，无法领取，抓紧升级吧！");
    	   break;
    	 }
    	 rtn=0;
    	 rtn=New_selecthdDAO.addPlayerHdlingqu(actid, roleid, lastPage);
         if(rtn==1) {
        	 TempLogic.userAddGold(ses.getRoleid(),5000, 2, 0, 0);
      	   Goods_Logic.userAddGoods(ses.getRoleid(), 507, 100, 8);
      	   ChatLogic.addSystemMessage(ses.getRoleid(), "成功领取了开服福利、特级仙宠金丹*100、5000金砖！");
      	   msg = "领取成功！";
         }else if(rtn==-1){
      	   msg = "您已经领取过了";
         }else {
        	 msg = "领取错误！"+rtn+"请联系管理员"+lastPage;
         }
         RequestProcess.sendMsgBox(rps, msg);
         break;
     case 12:
    	 if(User.getLvl(roleid1)<100) {
    		 RequestProcess.sendMsgBox(rps, "您还没有达到100级，无法领取，抓紧升级吧！");
    	   break;
    	 }
    	 rtn=0;
    	 rtn=New_selecthdDAO.addPlayerHdlingqu(actid, roleid, lastPage);
         if(rtn==1) {
        	 TempLogic.userAddGold(ses.getRoleid(),10000, 2, 0, 0);
      	   Goods_Logic.userAddGoods(ses.getRoleid(), 499, 1, 8);
      	   ChatLogic.addSystemMessage(ses.getRoleid(), "成功领取了开服福利、第6批自选金仙*1、10000金砖！");
      	   msg = "领取成功！";
         }else if(rtn==-1){
      	   msg = "您已经领取过了";
         }else {
        	 msg = "领取错误！"+rtn+"请联系管理员"+lastPage;
         }
         RequestProcess.sendMsgBox(rps, msg);
         break;
     }
   
     
     return send_cj_send_huafei(req, rps, ses);
   }
 
   public static int Chip_JinQuan_Page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       int actid = 110;
       int pageid = 6306;
       int roleid = ses.getRoleid();
       long skyid = req.getAccount_id();
 
       HDNpcBean bean = HDLogic.getHDNpcInfoById(actid);
       if (bean == null) {
         RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
       if (!bean.isOpen()) {
         RequestProcess.sendMsgBox(rps, "活动已结束!");
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
       shareActivityPage(gpPack, gpibean, bean.getName(), bean.getTitle(), pageid, 0);
 
       if (req.getP1() == 1) {
         req.setP1(0);
         DropChipJinQuan chipJinQuan = new DropChipJinQuan(roleid);
         chipJinQuan.setSkyId(skyid);
         RequestProcess.sendMsgBox(rps, chipJinQuan.getPrize());
         return 1;
       }
 
       if (HDUtil.isNewRole(ses.getSid(), ses.getRoleid(), 110))
       {
         int last_count = DropChipJinQuan.getAll_Chip_JinQuan_Count();
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("当前未领取的汉风券:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(12);
         gpibean.setContent(last_count + "张");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         int count = HDLogic.getPlayerActivityRewardLogs(ses.getRoleid(), 110);
 
         if (count < 0) count = 0;
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("您拥有" + count + "/10个汉风金券碎片");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (last_count > 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("兑换");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(pageid);
           gpibean.setP1(1);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setContent("不好意思,汉风券已全部发完.下次再努力哦!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("不好意思，您不是活动期间注册的用户");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       HDExplain(gpibean, gpPack, bean.getDescr());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("活动说明");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6012);
       gpibean.setP1(110);
       gpibean.setP2(pageid);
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
 
   public static int Chip_HuaFei_Page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       int actid = 111;
       int pageid = 6307;
       int roleid = ses.getRoleid();
       long sg_userid = req.getAccount_id();
 
       HDNpcBean bean = HDLogic.getHDNpcInfoById(actid);
       if (bean == null) {
         RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
       if (!bean.isOpen()) {
         RequestProcess.sendMsgBox(rps, "活动已结束!");
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
       shareActivityPage(gpPack, gpibean, bean.getName(), bean.getTitle(), pageid, 0);
 
       int type = req.getP1();
       req.setP1(0);
       String edit = null;
       try {
         edit = req.getP_str1().trim();
       }
       catch (Exception localException1)
       {
       }
       if (type > 0) {
         DropChipHuaFei chipHuaFei = new DropChipHuaFei(roleid);
         chipHuaFei.setSg_userid(sg_userid);
         chipHuaFei.setType(type);
         chipHuaFei.setEdit(edit);
         RequestProcess.sendMsgBox(rps, chipHuaFei.getPrize());
         return Chip_HuaFei_Page(req, rps, ses);
       }
 
       if (HDUtil.isNewRole(ses.getSid(), ses.getRoleid(), 111)) {
         int last_count = HDLogic.getAllHuaFeiCount();
 
         gpPack.list.add(addItemBean(10, "当前剩余的10元话费:", 1));
         gpPack.list.add(addItemBean(12, last_count + "份", 0));
 
         if (last_count <= 0) {
           HDPhoneBean hpBean = HDLogic.getCJRoleInfoBysgUserid(req.getAccount_id());
           if (hpBean != null) {
             if (hpBean.getState() == 0)
               gpPack.list.add(addItemBean(15, "非常遗憾,您晚了一步.本次活动1000份10元话费已全部发完,感谢您参与本次活动", 1));
             else if (hpBean.getState() == 1)
               gpPack.list.add(addItemBean(15, "您已经成功申请到10元话费，活动结束后一周内发奖充值，您尾号" + hpBean.getPhone().substring(hpBean.getPhone().length() - 4, hpBean.getPhone().length()) + "的手机会收到成功充值的确认短消息", 1));
             else if (hpBean.getState() == 2)
               gpPack.list.add(addItemBean(15, "抱歉，该账号已经获得过10元话费奖励！", 1));
           }
           else
             gpPack.list.add(addItemBean(15, "您没有参加报名！", 1));
         }
         else
         {
           int count = HDLogic.getPlayerActivityRewardLogs(ses.getRoleid(), 111);
 
           if (count < 0) count = 0;
 
           gpPack.list.add(addItemBean(15, "您拥有" + count + "/10个话费礼券碎片", 1));
 
           if ((HD.validations.size() > 0) && (HD.validations.containsKey(Integer.valueOf(roleid))))
           {
             gpPack.list.add(addItemBean(20, "请在下面输入手机收到的短信验证码", 1));
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(35);
             gpibean.setContent("");
             gpibean.setP1(4);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(57);
             gpibean.setContent("确认");
             gpibean.setAct_id(6307);
             gpibean.setP1(2);
             gpibean.setIs_NewLine(2);
             gpPack.list.add(gpibean);
           } else {
             HDPhoneBean hpBean = HDLogic.getCJRoleInfoBysgUserid(sg_userid);
             if (hpBean != null) {
               if (hpBean.getState() == 0) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(57);
                 gpibean.setContent("领取话费");
                 gpibean.setAct_id(6307);
                 gpibean.setP1(3);
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               } else if (hpBean.getState() == 1) {
                 gpPack.list.add(addItemBean(15, "您已经成功申请到10元话费，活动结束后一周内发奖充值，您尾号" + hpBean.getPhone().substring(hpBean.getPhone().length() - 4, hpBean.getPhone().length()) + "的手机会收到成功充值的确认短消息", 1));
               } else if (hpBean.getState() == 2) {
                 gpPack.list.add(addItemBean(15, "抱歉，该账号已经获得过10元话费奖励！", 1));
               }
             } else {
               gpPack.list.add(addItemBean(20, "集齐10个话费碎片后，请在下面输入您的手机号", 1));
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(35);
               gpibean.setContent("");
               gpibean.setP1(11);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(57);
               gpibean.setContent("获取验证码");
               gpibean.setAct_id(6307);
               gpibean.setP1(1);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
 
               gpPack.list.add(addItemBean(15, "如果您输入的手机号参与过以前的冲级送话费活动.很遗憾,本次将不能获奖!", 1));
             }
           }
         }
       } else {
         gpPack.list.add(addItemBean(15, "不好意思，您不是活动期间注册的用户", 1));
       }
 
       HDExplain(gpibean, gpPack, bean.getDescr());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("活动说明");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6012);
       gpibean.setP1(111);
       gpibean.setP2(pageid);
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
 
   public static int ConvNumHuaFeiPage(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       int actid = 112;
       int pageid = 6308;
       int roleid = ses.getRoleid();
       long sg_userid = req.getAccount_id();
 
       HDNpcBean bean = HDLogic.getHDNpcInfoById(actid);
       if (bean == null) {
         RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
       if (!bean.isOpen()) {
         RequestProcess.sendMsgBox(rps, "活动已结束!");
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
 
       shareActivityPage(gpPack, gpibean, bean.getName(), bean.getTitle(), pageid, 0);
 
       int type = req.getP1();
       req.setP1(0);
       String edit = null;
       try {
         edit = req.getP_str1().trim();
       }
       catch (Exception localException1)
       {
       }
       if (type > 0) {
         ContNumberHuaFei huaFei = ContNumberHuaFei.getInstance();
         huaFei.setRoleid(roleid);
         huaFei.setSg_userid(sg_userid);
         huaFei.setType(type);
         huaFei.setEdit(edit);
         RequestProcess.sendMsgBox(rps, huaFei.getPrize());
         return ConvNumHuaFeiPage(req, rps, ses);
       }
 
       if (HDUtil.isNewRole(ses.getSid(), ses.getRoleid(), actid))
       {
         if ((HD.validations.size() > 0) && (HD.validations.containsKey(Integer.valueOf(roleid))))
         {
           gpPack.list.add(addItemBean(20, "请在下面输入手机收到的短信验证码", 1));
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(35);
           gpibean.setContent("");
           gpibean.setP1(4);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("确认");
           gpibean.setAct_id(6308);
           gpibean.setP1(2);
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
         } else {
           HDPhoneBean hpBean = HDLogic.getCJRoleInfoBysgUserid(sg_userid);
           if (hpBean != null) {
             if (hpBean.getState() == 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(57);
               gpibean.setContent("领取话费");
               gpibean.setAct_id(6308);
               gpibean.setP1(4);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             } else if (hpBean.getState() == 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("您已经成功申请到10元话费，活动结束后一周内发奖充值，您尾号" + hpBean.getPhone().substring(hpBean.getPhone().length() - 4, hpBean.getPhone().length()) + "的手机会收到成功充值的确认短消息");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             } else if (hpBean.getState() == 2) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("抱歉,该账号已经获得过10元话费奖励！");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
           } else {
             int rtn = HDDAO.getConvertNumberLog(sg_userid, actid);
             if (rtn > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(20);
               gpibean.setContent("请输入充值的手机号码");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(35);
               gpibean.setContent("");
               gpibean.setP1(11);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(57);
               gpibean.setContent("获取验证码");
               gpibean.setAct_id(6308);
               gpibean.setP1(1);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
             else if (rtn == -1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("系统繁忙,请稍后再试");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(20);
               gpibean.setContent("请输入您的兑换码");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(30);
               gpibean.setContent("");
               gpibean.setP1(10);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(57);
               gpibean.setContent("确认");
               gpibean.setP1(3);
               gpibean.setAct_id(6308);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
         }
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("不好意思，您不是活动期间注册的用户");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       HDExplain(gpibean, gpPack, bean.getDescr());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("活动说明");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6012);
       gpibean.setP1(actid);
       gpibean.setP2(pageid);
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
 
   public static int CJPhoneFlowPage(SanguoRequest req, SanguoResponse rps, Session ses) {
     try {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       int actid = 128;
       int pageid = 6360;
       int roleid = ses.getRoleid();
       long sg_userid = req.getSg_userid();
 
       HDNpcBean bean = HDLogic.getHDNpcInfoById(actid);
       if (bean == null) {
         RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
       if (!bean.isOpen()) {
         RequestProcess.sendMsgBox(rps, "活动已结束!");
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
 
       shareActivityPage(gpPack, gpibean, bean.getName(), bean.getTitle(), pageid, 0);
 
       int type = req.getP1();
       int p_type = req.getP2();
       req.setP1(0);
       req.setP2(0);
       String edit = null;
       try {
         edit = req.getP_str1().trim();
       }
       catch (Exception localException1)
       {
       }
       if (type > 0) {
         Activity128 act = new Activity128();
         act.setRoleid(roleid);
         act.setSg_userid(sg_userid);
         act.setType(type);
         act.setEdit(edit);
         RequestProcess.sendMsgBox(rps, act.getPrize());
         req.setP2(p_type);
         return CJPhoneFlowPage(req, rps, ses);
       }
       if (HDUtil.isNewRole(ses.getSid(), roleid, actid))
       {
         int count = HDLogic.getAllPhoneFlowCount();
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("当前免费流量券:剩余" + count + "张");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         HDPhoneFlow pf = HDLogic.getMyPhoneFlow(sg_userid);
         if (pf != null) {
           if (pf.getState() == 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setContent("申请流量手机号:" + pf.getPhone());
             gpibean.setType(10);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setContent("领取免费流量");
             gpibean.setType(53);
             gpibean.setAct_id(pageid);
             gpibean.setP1(3);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           } else if (pf.getState() == 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("申请成功,下月1日开始7日内流量赠送到位，您尾号" + new StringBuilder(String.valueOf(pf.getPhone())).toString().substring(new StringBuilder(String.valueOf(pf.getPhone())).toString().length() - 4, new StringBuilder(String.valueOf(pf.getPhone())).toString().length()) + "的手机会有短信通知，请耐心等候");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
         }
         else if (count > 0) {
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
             gpibean.setContent("请选择手机卡类型参加报名:");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("移动手机");
             if (p_type != 1) {
               gpibean.setType(62);
               gpibean.setAct_id(pageid);
               gpibean.setP2(1);
             }
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("联通手机");
             if (p_type != 2) {
               gpibean.setType(62);
               gpibean.setAct_id(pageid);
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
               gpibean.setP1(11);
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
 
               if (System.currentTimeMillis() - pv.getSave_time() > 180000L) {
                 HD.validations.remove(Integer.valueOf(ses.getRoleid()));
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(57);
                 gpibean.setContent("重新填写手机号");
                 gpibean.setAct_id(pageid);
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               } else {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent(str + "重新获取验证码");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(57);
               gpibean.setContent("获取验证码");
               gpibean.setAct_id(pageid);
               gpibean.setP1(1);
               gpibean.setP2(p_type);
               gpibean.setIs_NewLine(2);
               gpPack.list.add(gpibean);
             }
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("报名参加免费流量活动");
             gpibean.setAct_id(pageid);
             gpibean.setP1(2);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("免费流量已全部发放完毕");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("不好意思，您不是活动期间注册的用户");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       HDExplain(gpibean, gpPack, bean.getDescr());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("  ");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("活动说明");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6012);
       gpibean.setP1(actid);
       gpibean.setP2(pageid);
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
 
   public static int kuaNianJinQuan(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       int actid = 113;
       int pageid = 6309;
       int roleid = ses.getRoleid();
       long sg_userid = req.getAccount_id();
 
       HDNpcBean bean = HDLogic.getHDNpcInfoById(actid);
       if (bean == null) {
         RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
       if (!bean.isOpen()) {
         RequestProcess.sendMsgBox(rps, "活动已结束!");
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
 
       shareActivityPage(gpPack, gpibean, bean.getName(), bean.getTitle(), pageid, 0);
 
       int type = req.getP1();
       req.setP1(0);
       MatchSchedule schedule = MAF_Logic.getArenaSchedule(1);
       if (schedule == null)
       {
         RequestProcess.sendMsgBox(rps, "读取数据失败，请稍后再试");
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
 
       if (type == actid)
       {
         SanGuoUtil.getMerId();
 
         return kuaNianJinQuan(req, rps, ses);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("领取奖励");
       gpibean.setAct_id(6309);
       gpibean.setP1(actid);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       HDExplain(gpibean, gpPack, bean.getDescr());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("活动说明");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6012);
       gpibean.setP1(actid);
       gpibean.setP2(pageid);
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
 
   public static void HDExplain(GLN_Page_Item_Bean gpibean, GLN_Page_Pack gpPack, String explain)
   {
     if ((explain != null) && (explain.length() > 0)) {
       String[] hd_explain = explain.split("\\|");
       for (int i = 0; i < hd_explain.length; i++)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(hd_explain[i]);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
   }
 
   public static GLN_Page_Item_Bean addItemBean(int type, String content, int is_newLine) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(type);
     gpibean.setContent(content);
     gpibean.setIs_NewLine(is_newLine);
 
     return gpibean;
   }
 
   private static void shareActivityPage(GLN_Page_Pack gpPack, GLN_Page_Item_Bean gpibean, String name, String title, int page_id, int lastPage)
   {
     gpPack.setPage_id(page_id);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle(name);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(lastPage);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setIs_NewLine(1);
     gpibean.setContent("   " + title);
     gpPack.list.add(gpibean);
   }
 
   public static void sendGoldRainInit()
   {
     if (!FunctionSettingLogic.getHDStateFromMaster(130)) {
       return;
     }
     if (System.currentTimeMillis() - HDUtil.last_check_master_time > 2000L)
     {
       HDUtil.master_time = HDDAO.getMaster_time();
       HDUtil.last_check_master_time = System.currentTimeMillis();
     }
 
     int hor = Integer.parseInt(Util.formatTime(HDUtil.master_time.getTime(), "HH"));
     int min = Integer.parseInt(Util.formatTime(HDUtil.master_time.getTime(), "mm"));
     int day = Integer.parseInt(Util.formatTime(HDUtil.master_time.getTime(), "dd"));
 
     if ((hor == send_gold_end_hour_time) && (min >= send_gold_minute_time))
     {
       if ((hor == send_gold_end_hour_time) && (min == send_gold_minute_time)) {
         ChatLogic.sendWordChat("散财童子降金雨,免费金砖已经全部发完,感谢您的参与,请关注西游其它活动！");
       }
       return;
     }
 
     if ((hor >= send_gold_begin_hour_time) && (hor <= send_gold_end_hour_time))
     {
       int time = 0;
       int count = 0;
       if (hor == send_gold_begin_hour_time)
       {
         if ((min == 0) || (min == send_gold_begin_minut_time_1) || (min == send_gold_begin_minut_time_2) || 
           (min == send_gold_begin_minut_time_3) || (min == send_gold_begin_minut_time_4) || 
           (min == send_gold_begin_minut_time_5) || (min == send_gold_begin_minut_time_6)) {
           ChatLogic.sendWordChat("散财童子开始降金雨啦,在线既有机会免费获得1000金砖啊!");
         }
         if (min < send_gold_begin_minut_time_1)
         {
           HDUtil.FREE_SEND_GOLD_TIMER = 1;
 
           time = 2110;
           count = 6;
           sendGoldRainRun(time);
         }
         else if (min < send_gold_begin_minut_time_2)
         {
           HDUtil.FREE_SEND_GOLD_TIMER = 2;
 
           time = 2120;
           count = 5;
           sendGoldRainRun(time);
         }
         else if (min < send_gold_begin_minut_time_3)
         {
           HDUtil.FREE_SEND_GOLD_TIMER = 3;
 
           time = 2130;
           count = 4;
           sendGoldRainRun(time);
         }
         else if (min < send_gold_begin_minut_time_4)
         {
           HDUtil.FREE_SEND_GOLD_TIMER = 4;
 
           time = 2140;
           count = 3;
           sendGoldRainRun(time);
         }
         else if (min < send_gold_begin_minut_time_5)
         {
           HDUtil.FREE_SEND_GOLD_TIMER = 5;
 
           time = 2150;
           count = 2;
           sendGoldRainRun(time);
         }
         else if (min < send_gold_begin_minut_time_6)
         {
           HDUtil.FREE_SEND_GOLD_TIMER = 6;
 
           time = 2200;
           count = 1;
           sendGoldRainRun(time);
         }
       }
       else if ((hor == send_gold_end_hour_time) && (min < send_gold_begin_minut_time_1))
       {
         HDUtil.FREE_SEND_GOLD_TIMER = 7;
 
         time = 2300;
         count = 0;
         sendGoldRainRun(time);
       }
     }
   }
 
   public static void sendGoldRainRun(int time) {
     if (!FunctionSettingLogic.getHDStateFromMaster(130)) {
       return;
     }
     int hor = Integer.parseInt(Util.formatTime(HDUtil.master_time.getTime(), "HH"));
     int min = Integer.parseInt(Util.formatTime(HDUtil.master_time.getTime(), "mm"));
     int day = Integer.parseInt(Util.formatTime(HDUtil.master_time.getTime(), "dd"));
 
     if ((HDUtil.FREE_SEND_GOLD_GET_TIMES_NEW[HDUtil.FREE_SEND_GOLD_TIMER]) >= send_gold_avg_num) {
       return;
     }
 
     int fc_count = HDLogic.getLastGoldCount(day);
 
     if (fc_count <= 0) {
       return;
     }
 
     ArrayList list = new ArrayList();
     for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
       Session sess = (Session)e.nextElement();
       if (sess != null) {
         try
         {
           if ((sess.getRoleid() != 1000) && 
             (sess.getRoleid() != 1001) && 
             (sess.getRoleid() != 1078) && 
             (sess.getRoleid() != 1051) && 
             ((User.getLvl(sess.getSid()) >= 40) || (User.getRoleType(sess.getSid()) > 10)) && 
             (User.getHyd(sess.getSid()) >= 60) && 
             (HDLogic.hasGetFreeGoldBrickByRoleid(sess.getRoleid()) == 0))
             list.add(sess);
         }
         catch (Exception localException)
         {
         }
       }
     }
     if (list.size() > 0)
       for (int i = 0; i < list.size(); i++) {
         if ((HDUtil.FREE_SEND_GOLD_GET_TIMES_NEW[HDUtil.FREE_SEND_GOLD_TIMER]) >= send_gold_avg_num)
         {
           break;
         }
         int j = rnd.nextInt(list.size());
         Session ses = (Session)list.get(j);
         synchronized (lock)
         {
           try {
             String sky_id = RoleDAO.getMerchantUserByRoleid(ses.getRoleid());
             if ((sky_id != null) && (sky_id.length() > 0)) {
               int r = HDLogic.do_GetFree_Gold_Brick(Long.parseLong(sky_id), ses.getRoleid(), User.getUserName(ses.getSid()), hor, day);
 
               if ((r == 1) || (r == -1)) {
                 list.remove(j);
                 i--; } else {
                 if ((r == -2) || (r == 3)) {
                   break;
                 }
                 if (HDLogic.getLastGoldCount(day) <= 0)
                 {
                   break;
                 }
                 i--;
                 list.remove(j);
               }
             }
             else {
               list.remove(j);
             }
           }
           catch (Exception localException1)
           {
           }
         }
       }
   }
 
   public static synchronized int PhoneLogonPrizePage(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     HDNpcBean npcbean = HDLogic.getHDNpcInfoById(131);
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
     int act = req.getP1();
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     gpPack.setPage_id(6601);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle(npcbean.getName());
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setIs_NewLine(1);
     gpibean.setContent("   " + npcbean.getTitle());
     gpPack.list.add(gpibean);
 
     HDExplain(gpibean, gpPack, npcbean.getDescr());
 
     int cln_cid = req.getCid();
 
     int sg_userid = RoleLogic.getMerchantUserByRoleid(ses.getRoleid());
     if (sg_userid == 0) {
       RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试.");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
 
     int rtn = HDLogic.isCanGetPhoneLogonPrize(sg_userid);
     if (act == 1) {
       try
       {
         if (!SanGuoUtil.isHFCid(cln_cid)) {
           RequestProcess.sendMsgBox(rps, "您使用的不是官网(17hf.cn)下载的Android客户端");
           RequestProcess.sendSiteInfo(req, rps, ses);
           return 1;
         }
         if (rtn == 1) {
           RequestProcess.sendMsgBox(rps, "您已经领取过奖励了.");
           RequestProcess.sendSiteInfo(req, rps, ses);
           return 1;
         }if (rtn == 0)
         {
           UserRole ur = RoleDAO.getUserRole(ses.getRoleid());
           if ((ur.getLvl() >= 50) || (ur.getRoletype() > 10)) {
             if (HDDAO.updatePhoneLogonPrizeLog(sg_userid, SanGuoUtil.SUBAREA_ID, ses.getRoleid()) == 1) {
               HDLogic.clearGetPhoneLogonPrizeCache(sg_userid);
               TempLogic.userAddGold(ses.getRoleid(), 2000, 154, 0, 0);
               ChatLogic.addSystemMessage(ur.getId(), "您成功领取了2000金砖,祝您游戏愉快");
               RequestProcess.sendMsgBox(rps, "您成功领取了2000金砖,祝您游戏愉快");
               RequestProcess.sendSiteInfo(req, rps, ses);
               return 1;
             }
             RequestProcess.sendMsgBox(rps, "领取失败,请稍后再试");
             RequestProcess.sendSiteInfo(req, rps, ses);
           }
           else
           {
             RequestProcess.sendMsgBox(rps, "到达50级才可以领取奖励喔,赶快去升级吧.");
             RequestProcess.sendSiteInfo(req, rps, ses);
             return 1;
           }
         } else {
           RequestProcess.sendMsgBox(rps, "您不符合领取资格,无法领取奖励");
           RequestProcess.sendSiteInfo(req, rps, ses);
           return 1;
         }
       } catch (Exception e) {
         RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
         RequestProcess.sendSiteInfo(req, rps, ses);
         return 1;
       }
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     if (SanGuoUtil.isHFCid(cln_cid)) {
       rtn = HDLogic.isCanGetPhoneLogonPrize(sg_userid);
       if (rtn == 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("已领取2000金砖");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("领取2000金砖");
         gpibean.setIs_NewLine(1);
         gpibean.setAct_id(6601);
         gpibean.setP1(1);
         gpPack.list.add(gpibean);
       }
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("您当前使用的不是官网包,请到官网(17hf.cn)进行下载");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("活动说明");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(6012);
     gpibean.setP1(131);
     gpibean.setP2(6601);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static synchronized int PayDayPrizePage(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
       final HDNpcBean npcbean = HDLogic.getHDNpcInfoById(139);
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
       final int act = req.getP1();
       final GLN_Page_Pack gpPack = new GLN_Page_Pack();
       gpPack.setPage_id(6615);
       gpPack.setPage_type(1);
       gpPack.setTitle(npcbean.getName());
       gpPack.setPage_style(3);
       gpPack.setRtn_act_id(0);
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setIs_NewLine(1);
       gpibean.setContent("   " + npcbean.getTitle());
       gpPack.list.add(gpibean);
       HDExplain(gpibean, gpPack, npcbean.getDescr());
       int count = PayDAO.getPayCountDay(ses.getRoleid());
       if (SanGuoUtil.getMerId() == 6) {
           count /= 100;
       }
       int prize_count = PayDAO.getPresentCountByType(ses.getRoleid(), 10);
       if (act == 1) {
           try {
               if (SanGuoUtil.HOUR < 8 || SanGuoUtil.HOUR > 23) {
                   RequestProcess.sendMsgBox(rps, "现在还没到领奖时间,请稍后再来!");
                   RequestProcess.sendSiteInfo(req, rps, ses);
                   return 1;
               }
               if (ses.getAttribute("LAST_DAY_PRIZE_TIME") != null) {
                   final long time = (long)ses.getAttribute("LAST_DAY_PRIZE_TIME");
                   if (System.currentTimeMillis() - time < 3000L) {
                       RequestProcess.sendMsgBox(rps, "点击太快了.");
                       return 1;
                   }
               }
               ses.setAttribute("LAST_DAY_PRIZE_TIME", (Object)System.currentTimeMillis());
               if (prize_count >= 3) {
                   RequestProcess.sendMsgBox(rps, "领取已达上限,无法继续领取.");
                   return 1;
               }
               final UserRole ur = RoleDAO.getUserRole(ses.getRoleid());
               if (count < (prize_count + 1) * 100) {
                   RequestProcess.sendMsgBox(rps, "您今日充值金额不足以领取奖励喔.");
                   return 1;
               }
               if (ur.getLvl() < 30 && ur.getRoletype() <= 10) {
                   RequestProcess.sendMsgBox(rps, "到达30级才可以领取奖励喔,赶快去升级吧.");
                   return 1;
               }
               if (ur.getHyd() < 20) {
                   RequestProcess.sendMsgBox(rps, "活跃度到达20才可以领取奖励喔!");
                   return 1;
               }
               if (prize_count == 0 && PayDAO.insertPresentLogs(ses.getRoleid(), "", 10)) {
                   ++prize_count;
                   TempLogic.userAddGold(ses.getRoleid(), 3000, 154, 0, 0);
                   ChatLogic.addSystemMessage(ur.getId(), "本日充值达到100元获得3000金砖奖励,还可以领取2次,祝您游戏愉快!");
                   RequestProcess.sendMsgBox(rps, "本日充值达到100元获得3000金砖奖励,还可以领取2次,祝您游戏愉快!");
                   RequestProcess.sendSiteInfo(req, rps, ses);
                   return 1;
               }
               if (PayDAO.updatePresentLogsCount(ses.getRoleid(), 10)) {
                   ++prize_count;
                   TempLogic.userAddGold(ses.getRoleid(), 3000, 154, 0, 0);
                   ChatLogic.addSystemMessage(ur.getId(), "本日充值达到100元获得3000金砖奖励,还可以领取" + (3 - prize_count) + "次,祝您游戏愉快!");
                   RequestProcess.sendMsgBox(rps, "本日充值达到100元获得3000金砖奖励,还可以领取" + (3 - prize_count) + "次,祝您游戏愉快!");
                   RequestProcess.sendSiteInfo(req, rps, ses);
                   return 1;
               }
               RequestProcess.sendMsgBox(rps, "领取失败,请稍后再试!");
               return 1;
           }
           catch (Exception e) {
               RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试!");
               return 1;
           }
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("今天累计充值：");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(new StringBuilder(String.valueOf(count)).toString());
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("元");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
       if (count >= (prize_count + 1) * 100) {
           if (prize_count >= 3) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("领取已达上限");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
           }
           else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取3000金砖");
               gpibean.setIs_NewLine(1);
               gpibean.setAct_id(6615);
               gpibean.setP1(1);
               gpPack.list.add(gpibean);
           }
       }
       else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(50);
           gpibean.setContent("领取3000金砖");
           gpibean.setAct_id(6615);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("活动说明");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6012);
       gpibean.setP1(139);
       gpibean.setP2(6615);
       gpPack.list.add(gpibean);
       rps.bufHT.put(600, gpPack);
       return 1;
   }
 
   public static boolean isNewAreaCJPrizeOpen() {
     boolean flag = false;
     if (SanGuoUtil.NEW_AREA_CZ_PRIZE) {
       FunctionSetting function = FunctionSettingLogic.getSettingFromList(117);
       if (function != null) {
         long time = System.currentTimeMillis() - function.getTime().getTime();
         if ((time > 0L) && (time < 259200000L)) {
           flag = true;
         }
       }
     }
     return flag;
   }
 
   public static synchronized int NewAreaCJPrizePage(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
       gpPack.setPage_id(6623);
 
       gpPack.setPage_type(1);
 
       gpPack.setTitle("充值有奖");
 
       gpPack.setPage_style(3);
 
       gpPack.setRtn_act_id(0);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
 
       int act = req.getP1();
 
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("充值送福利啦");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("新区开放后三天内");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("只要充值1万金就送3000金,不限次数噢.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (isNewAreaCJPrizeOpen()) {
         int cln_cid = req.getCid();
 
           if (act == 1) {
             if (ses.getAttribute("last_newarea_prize_time") != null) {
               long time = ((Long)ses.getAttribute("last_newarea_prize_time")).longValue();
               if (System.currentTimeMillis() - time < 3000L) {
                 RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试.");
                 return 1;
               }
             }
             ses.setAttribute("last_newarea_prize_time", Long.valueOf(System.currentTimeMillis()));
             int count = HDDAO.getNewAreaCZPrizeLastcount(ses.getRoleid());
             int prize = count / 10000;
             if (prize > 0) {
               if (HDDAO.updateNewAreaCZPrize(ses.getRoleid(), -prize * 10000, prize * 3000) == 1) {
                 TempLogic.userAddGold(ses.getRoleid(), prize * 3000, 155, 0, 0);
                 for (int i = 0; i < prize; i++) {
                   ChatLogic.addSystemMessage(ses.getRoleid(), "充值送福利,您充值了10000万金砖,额外获得了3000金.");
                 }
                 RequestProcess.sendMsgBox(rps, "成功领取额外奖励金砖" + prize * 3000);
                 RequestProcess.sendSiteInfo(req, rps, ses);
                 return 1;
               }
               RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
               RequestProcess.sendSiteInfo(req, rps, ses);
               return 1;
             }
           }
 
           int allcount = HDDAO.getNewAreaCZPrizeAllcount(ses.getRoleid());
           int prizecount = HDDAO.getNewAreaCZPrizecount(ses.getRoleid());
           int lastcount = HDDAO.getNewAreaCZPrizeLastcount(ses.getRoleid());
           int can_get = lastcount / 10000 * 3000;
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您目前累计充值: ");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(12);
           gpibean.setContent(allcount + "金");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("已额外获得: ");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(12);
           gpibean.setContent(prizecount + "金");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("还可以领取: ");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(12);
           gpibean.setContent(can_get + "金");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           if (can_get > 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("领取");
             gpibean.setAct_id(6623);
             gpibean.setP1(1);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         FunctionSetting function = FunctionSettingLogic.getSettingFromList(117);
         if (function != null) {
           long time = 259200000L - (System.currentTimeMillis() - function.getTime().getTime());
           int day = (int)(time / 86400000L);
           int hour = (int)(time / 3600000L - day * 24);
           int minute = (int)(time / 60000L - hour * 60 - day * 24 * 60);
           if (time > 0L) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("距活动结束还有:" + day + "天" + hour + "时" + minute + "分");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("活动已结束.");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("活动已结束。");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("活动已结束.");
         gpibean.setIs_NewLine(1);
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
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestActivity
 * JD-Core Version:    0.6.2
 */