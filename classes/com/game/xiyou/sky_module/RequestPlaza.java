 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.Constant;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.BaiShiBean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.DaxiaoBean;
 import com.game.xiyou.bean.DaxiaoItemBean;
 import com.game.xiyou.bean.FightHelperDropBean;
 import com.game.xiyou.bean.FightHelperLogsBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.LoanAccBean;
 import com.game.xiyou.bean.MateBean;
 import com.game.xiyou.bean.MateMemBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.TitleBean;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.db.BankDAO;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.db.SchoolDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.FightHelperLogic;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.GameLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.LoanLogic;
 import com.game.xiyou.logic.MateLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SchoolLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.TempleLogic;
 import com.game.xiyou.logic.TitleLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.UserHeadInfo;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.sjgo5.forum.Util;
 import com.skymobi.keyword.KeywordFilter;
 import java.text.ParseException;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Date;
 import java.util.HashMap;
 import java.util.Random;
 
 public class RequestPlaza
 {
   public static int send_plaza(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1330);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("广场");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("寺庙");
     gpibean.setAct_id(1331);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (!FunctionSettingLogic.getHDStateFromMaster(140)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("娱乐场");
       gpibean.setAct_id(SanGuoUtil.getOpenGame());
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("桃园");
     gpibean.setAct_id(1333);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("孔庙");
     gpibean.setAct_id(1334);
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_temple_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int action = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1331);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("寺庙");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int pkF = User.getPkFlag(ses.getSid());
     if (pkF > 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您目前有" + pkF + "个杀人标志");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     UserRole ur = User.getUserManagerCache(req.getSid()).getUserRole();
 
     if (action == 1)
     {
       if (ur != null)
       {
         if (ur.getLvl() < 15)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您需要到达15级以后才可以获赠体力值.");
         }
         else if (ur.getJl_times() > 0) {
           if ((ur.getToday_get_sinew() == 0) && (ur.getSub_sinew() > 0)) {
             int gsub_s = ur.getSub_sinew();
 
             int rr = RoleLogic.do_get_sinew(req.getSid(), ses.getRoleid());
             flag = false;
             if (rr >= 0)
             {
               RequestProcess.sendMsgBox(rps, "您已领取体力值，现在进行战斗，您和仙宠都将获得多倍经验值奖励以及更高的掉宝机会.");
 
               String content = "恭喜您成功领取今日体力值" + rr + "点,当前体力值为" + ur.getSinew() + "点";
 
               if (gsub_s > rr)
               {
                 content = "恭喜您成功领取今日体力值" + rr + "点,,当前体力值为" + ur.getSinew() + "点,您的体力值已到达上限.";
               }
 
               ChatLogic.addSystemMessage(ses.getRoleid(), content);
 
               req.setP1(0);
               return send_temple_index(req, rps, ses);
             }
 
             RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
           }
           else
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "您今天的体力值已经领取过了,请明天再来.");
           }
         }
         else {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您在线半小时以后才可以来领取今日体力值奖励.");
         }
       }
 
     }
 
     int abl_get_tlz = ur.getSub_sinew();
 
     if (ur.getToday_get_sinew() == 0) {
       if ((SanGuoUtil.DUB_tlz) || (FunctionSettingLogic.getHDStateFromMaster(115)))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("今日可领取双倍体力值!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (abl_get_tlz == 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("目前暂无可领体力值");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("目前可领体力值:" + abl_get_tlz + "点");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("领取体力值");
         gpibean.setAct_id(1331);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int limit_s = 200;
 
       if (ur.getLvl() > 20)
       {
         limit_s += (ur.getLvl() - 20) / 10 * 30;
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("您当前级别体力值上限为:" + limit_s + "点");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (Integer.parseInt(Util.formatTime(new Date().getTime(), "HH")) > 5)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("今日体力值已领取");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("请在5点以后来领取今日体力值");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (SanGuoUtil.temple_zc)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("寺庙方丈");
       gpibean.setAct_id(1601);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("寺庙方丈出售洗点佛经和半价救命毫毛");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("(1)15级以上玩家每天在线达到半小时的时候，都可以到寺庙方丈领取一份与级别相同的体力值奖励.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("(2)拥有体力值以后玩家再进行战斗将获得3-5倍经验值奖励,并且掉宝率大大提高.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("   15-30级，体力值提供3倍经验值奖励效果");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("   31-70级，体力值提供4倍经验值奖励效果");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("   71-100级，体力值提供5倍经验值奖励效果");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("(3)如果某天没有领取体力值,则第二天可以领取当天体力值和昨天未领的一半.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("(4)未使用和领取的体力值,每周一凌晨自动清空.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_temple_change1(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1601);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("寺庙方丈");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1331);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("求取佛经");
     gpibean.setAct_id(1602);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("可通过为寺庙捐香火求取真经");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("救命毫毛");
     gpibean.setAct_id(1610);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("半价购买救命毫毛");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_temple_buy_fsf(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int act = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1610);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("救命毫毛");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1601);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Goods_Bean mgb = Goods_Logic.getGoodsInfo(78);
 
     if (act == 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("您现在有" + TempLogic.getUserGold(ses.getRoleid()) + "金砖");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("价格:" + mgb.getPrice() / 2 + "金砖");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("负重:+0");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("确定购买");
       gpibean.setAct_id(1610);
       gpibean.setP1(99);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (SanGuoUtil.temple_zc)
     {
       String st = TempleLogic.do_buyfsf(req.getSid());
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(st);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("活动结束");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_temple_change2_1(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1603);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("观音菩萨");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1602);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((!SanGuoUtil.has_xidianshizhe) && (!FunctionSettingLogic.getHDStateFromMaster(117))) {
       RequestProcess.sendMsgBox(rps, "洗点活动已经结束，请您等待下次活动开启");
       RequestProcess.sendCancelQRTN(rps);
       SiteBean site = User.getUserCurSite(ses.getSid());
       RequestProcess.send_Site_Npc_List(req, rps, ses, site);
       return 1;
     }
 
     if (!User.isFight(ses.getSid()))
     {
       int value = User.getLvl(ses.getSid());
       int free_value = 0;
       String desc = null;
       String name = null;
       int limit_value = 0;
       int current_value = 0;
       switch (gid) {
       case 242:
         name = "塑身丹";
         desc = "体质";
         current_value = User.getInitHp_p(ses.getSid());
         free_value = current_value - value;
         break;
       case 243:
         name = "换血丹";
         desc = "慧根";
         current_value = User.getInitMp_p(ses.getSid());
         free_value = current_value - value;
         break;
       case 244:
         name = "重生丹";
         desc = "力量";
         current_value = User.getInitAp_p(ses.getSid());
         free_value = current_value - value;
         break;
       case 245:
         name = "转世丹";
         desc = "敏捷";
         current_value = User.getInitSp_p(ses.getSid());
         free_value = current_value - value;
         break;
       default:
         RequestProcess.sendMsgBox(rps, "请选择要求取并使用的仙丹.");
         return 2;
       }
 
       gpPack.setTitle(name);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("可使用" + name + "的人物:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       limit_value = User.getLvl(ses.getSid());
       int max_lvl = RoleLogic.playerMaxUpgradeLvl(ses.getRoleid());
 
       if (max_lvl > limit_value)
       {
         limit_value = max_lvl;
       }
       int user_hp = User.getHp(ses.getSid());
       int user_maxhp = User.getMaxHp(ses.getSid());
 
       if (current_value > limit_value) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("我:" + desc + "(" + current_value + ")可洗点数(" + free_value + ")");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择");
         gpibean.setAct_id(1604);
         gpibean.setP1(gid);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       ArrayList list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
 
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
         gpibean.setAct_id(1603);
         gpibean.setP1(gid);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int pAGE_COUNT = 100;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() > 0)
       {
         free_value = 0;
         int i = start;
         do {
           CortegeBean bean = (CortegeBean)list.get(i);
           limit_value = bean.getLvl();
           value = limit_value;
           switch (gid) {
           case 242:
             desc = "体质";
             current_value = bean.getHp_p();
             free_value = current_value - value;
             break;
           case 243:
             desc = "慧根";
             current_value = bean.getMp_p();
             free_value = current_value - value;
             break;
           case 244:
             desc = "力量";
             current_value = bean.getAp_p();
             free_value = current_value - value;
             break;
           case 245:
             desc = "敏捷";
             current_value = bean.getSp_p();
             free_value = current_value - value;
             break;
           }
 
           int max_hp = Formulary.calcNpcMaxHp(bean.getId(), bean.getLvl(), bean.getHp_p(), bean.getCzl(), bean.getHp_ini());
           if (current_value > limit_value)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(bean.getName() + desc + "(" + current_value + ")可洗点数(" + free_value + ")");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("选择");
             gpibean.setAct_id(1604);
             gpibean.setP1(gid);
             gpibean.setP2(bean.getId());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "战斗中无法使用物品");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_temple_change2_2(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
 
     int cid = req.getP2();
 
     int act = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(1604);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("洗点");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1602);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (SanGuoDAO.getPlayerBuyJingShuTimes(ses.getRoleid()) >= 10)
     {
       RequestProcess.sendMsgBox(rps, "您今日求取仙丹已经达到10颗上限,无法继续求取.");
       return 1;
     }
 
     if (act == 9)
     {
       String msg = TempleLogic.do_buyjingshu(ses.getSid(), ses.getRoleid(), gid, cid);
       RequestProcess.sendMsgBox(rps, msg);
       return send_temple_change2(req, rps, ses);
     }
 
     String desc = null;
     String cname = null;
     int limit_value = 0;
     int current_value = 0;
     if (cid == 0) {
       limit_value = User.getLvl(ses.getSid());
       int max_lvl = RoleLogic.playerMaxUpgradeLvl(ses.getRoleid());
 
       if (max_lvl > limit_value)
       {
         limit_value = max_lvl;
       }
 
       switch (gid) {
       case 242:
         desc = "体质";
         current_value = User.getInitHp_p(ses.getSid());
         break;
       case 243:
         desc = "慧根";
         current_value = User.getInitMp_p(ses.getSid());
         break;
       case 244:
         desc = "力量";
         current_value = User.getInitAp_p(ses.getSid());
         break;
       case 245:
         desc = "敏捷";
         current_value = User.getInitSp_p(ses.getSid());
         break;
       default:
         break;
       }
     } else {
       CortegeBean bean = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
       limit_value = bean.getLvl();
       cname = bean.getName();
       switch (gid) {
       case 242:
         desc = "体质";
         current_value = bean.getHp_p();
         break;
       case 243:
         desc = "慧根";
         current_value = bean.getMp_p();
         break;
       case 244:
         desc = "力量";
         current_value = bean.getAp_p();
         break;
       case 245:
         desc = "敏捷";
         current_value = bean.getSp_p();
         break;
       }
 
     }
 
     int value = current_value - 10 > limit_value ? current_value - 10 : limit_value;
     int free_value = current_value - value;
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("求取并使用此仙丹每颗需要280金砖");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (cid == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("我当前" + desc + ":" + current_value);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(cname + "当前" + desc + ":" + current_value);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("使用后" + desc + ":" + value);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("增加可支配点数:" + free_value);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (free_value <= 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("现在不需要使用仙丹洗点.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpPack.setRtn_act_id(1602);
 
       gpPack.setRtn_p1(0);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定");
       gpibean.setAct_id(1604);
       gpibean.setP1(gid);
       gpibean.setP2(cid);
       gpibean.setP3(9);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_temple_change2(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1602);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("洗点");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("每次参拜观音菩萨求赐神丹一颗，需280金砖");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("求取塑身丹");
     gpibean.setAct_id(1603);
     gpibean.setP1(242);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("每颗塑身丹可最多洗出10点体质");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("求取换血丹");
     gpibean.setAct_id(1603);
     gpibean.setP1(243);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("每颗换血丹可最多洗出10点慧根");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("求取重生丹");
     gpibean.setAct_id(1603);
     gpibean.setP1(244);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("每颗重生丹可最多洗出10点力量");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("求取转世丹");
     gpibean.setAct_id(1603);
     gpibean.setP1(245);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("每颗转世丹可最多洗出10点敏捷");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_temple_change3(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1605);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("兑换佛经");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1601);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("施主可用任意两本经书兑换一本其他经书");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("兑换大藏经");
     gpibean.setAct_id(1606);
     gpibean.setP1(242);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("兑换洗髓经");
     gpibean.setAct_id(1606);
     gpibean.setP1(243);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("兑换金刚经");
     gpibean.setAct_id(1606);
     gpibean.setP1(244);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("兑换易筋经");
     gpibean.setAct_id(1606);
     gpibean.setP1(245);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_temple_change3_1(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1606);
 
     gpPack.setPage_type(2);
 
     String st1 = "";
     if (gid == 242)
       st1 = "兑换大藏经";
     else if (gid == 243)
       st1 = "兑换洗髓经";
     else if (gid == 244)
       st1 = "兑换金刚经";
     else if (gid == 245) {
       st1 = "兑换易筋经";
     }
 
     gpPack.setTitle("寺庙>" + st1);
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1605);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean goods242 = Goods_Logic.getMyGoods(ses.getRoleid(), 242);
     MyGoodsBean goods243 = Goods_Logic.getMyGoods(ses.getRoleid(), 243);
     MyGoodsBean goods244 = Goods_Logic.getMyGoods(ses.getRoleid(), 244);
     MyGoodsBean goods245 = Goods_Logic.getMyGoods(ses.getRoleid(), 245);
     int num = 0;
     if ((goods242 != null) && (goods242.getNum() > 0)) {
       num += goods242.getNum();
     }
     if ((goods243 != null) && (goods243.getNum() > 0)) {
       num += goods243.getNum();
     }
     if ((goods244 != null) && (goods244.getNum() > 0)) {
       num += goods244.getNum();
     }
     if ((goods245 != null) && (goods245.getNum() > 0)) {
       num += goods245.getNum();
     }
     if ((goods242 == null) && (goods243 == null) && (goods244 == null) && (goods245 == null))
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "你没有经书可以用来兑换.");
     }
     else if (num < 2) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "你没有足够的经书可以用来兑换.");
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请选择您要用来兑换的经书");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if ((goods242 != null) && (goods242.getNum() > 0)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("大藏经(" + goods242.getNum() + ")");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择");
         gpibean.setAct_id(1607);
         gpibean.setP1(gid);
         gpibean.setP2(242);
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
       }
       if ((goods243 != null) && (goods243.getNum() > 0)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("洗髓经(" + goods243.getNum() + ")");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择");
         gpibean.setAct_id(1607);
         gpibean.setP1(gid);
         gpibean.setP2(243);
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
       }
       if ((goods244 != null) && (goods244.getNum() > 0))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("金刚经(" + goods244.getNum() + ")");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择");
         gpibean.setAct_id(1607);
         gpibean.setP1(gid);
         gpibean.setP2(244);
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
       }
 
       if ((goods245 != null) && (goods245.getNum() > 0))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("易筋经(" + goods245.getNum() + ")");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择");
         gpibean.setAct_id(1607);
         gpibean.setP1(gid);
         gpibean.setP2(245);
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_temple_change3_2(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int cgid1 = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1607);
 
     gpPack.setPage_type(2);
 
     String st1 = "";
     if (gid == 242)
       st1 = "兑换大藏经";
     else if (gid == 243)
       st1 = "兑换洗髓经";
     else if (gid == 244)
       st1 = "兑换金刚经";
     else if (gid == 245) {
       st1 = "兑换易筋经";
     }
 
     gpPack.setTitle("寺庙>" + st1);
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1605);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请选择您要用来兑换的经书");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     String cgname = "";
     if (cgid1 == 242)
       cgname = "大藏经";
     else if (cgid1 == 243)
       cgname = "洗髓经";
     else if (cgid1 == 244)
       cgname = "金刚经";
     else if (cgid1 == 245) {
       cgname = "易筋经";
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("已选:" + cgname);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     MyGoodsBean goods242 = Goods_Logic.getMyGoods(ses.getRoleid(), 242);
     MyGoodsBean goods243 = Goods_Logic.getMyGoods(ses.getRoleid(), 243);
     MyGoodsBean goods244 = Goods_Logic.getMyGoods(ses.getRoleid(), 244);
     MyGoodsBean goods245 = Goods_Logic.getMyGoods(ses.getRoleid(), 245);
 
     if ((goods242 != null) && (goods242.getNum() > 0)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("大藏经(" + goods242.getNum() + ")");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("选择");
       gpibean.setAct_id(1608);
       gpibean.setP1(gid);
       gpibean.setP2(cgid1);
       gpibean.setP3(242);
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
     }
     if ((goods243 != null) && (goods243.getNum() > 0)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("洗髓经(" + goods243.getNum() + ")");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("选择");
       gpibean.setAct_id(1608);
       gpibean.setP1(gid);
       gpibean.setP2(cgid1);
       gpibean.setP3(243);
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
     }
     if ((goods244 != null) && (goods244.getNum() > 0))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("金刚经(" + goods244.getNum() + ")");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("选择");
       gpibean.setAct_id(1608);
       gpibean.setP1(gid);
       gpibean.setP2(cgid1);
       gpibean.setP3(244);
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
     }
 
     if ((goods245 != null) && (goods245.getNum() > 0))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("易筋经(" + goods245.getNum() + ")");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("选择");
       gpibean.setAct_id(1608);
       gpibean.setP1(gid);
       gpibean.setP2(cgid1);
       gpibean.setP3(245);
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_temple_change3_3(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int cgid1 = req.getP2();
     int cgid2 = req.getP3();
     int act = req.getP4();
 
     boolean flag = true;
 
     gpPack.setPage_id(1608);
 
     gpPack.setPage_type(1);
 
     String st1 = "";
     if (gid == 242)
       st1 = "兑换大藏经";
     else if (gid == 243)
       st1 = "兑换洗髓经";
     else if (gid == 244)
       st1 = "兑换金刚经";
     else if (gid == 245) {
       st1 = "兑换易筋经";
     }
 
     gpPack.setTitle("寺庙>" + st1);
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1605);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (act == 0)
     {
       String cname1 = "";
       String cname2 = "";
       String gname = "";
 
       if (cgid1 == 242)
         cname1 = "大藏经,";
       else if (cgid1 == 243)
         cname1 = "洗髓经,";
       else if (cgid1 == 244)
         cname1 = "金刚经,";
       else if (cgid1 == 245) {
         cname1 = "易筋经,";
       }
       if (cgid2 == 242)
         cname2 = "大藏经";
       else if (cgid2 == 243)
         cname2 = "洗髓经";
       else if (cgid2 == 244)
         cname2 = "金刚经";
       else if (cgid2 == 245) {
         cname2 = "易筋经";
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("已选:" + cname1 + cname2);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (gid == 242)
         gname = "请您确认用以上两本经书兑换大藏经一本";
       else if (gid == 243)
         gname = "请您确认用以上两本经书兑换洗髓经一本";
       else if (gid == 244)
         gname = "请您确认用以上两本经书兑换金刚经一本";
       else if (gid == 245) {
         gname = "请您确认用以上两本经书兑换易筋经一本";
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(gname);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("确认");
       gpibean.setAct_id(1608);
       gpibean.setP1(gid);
       gpibean.setP2(cgid1);
       gpibean.setP3(cgid2);
       gpibean.setP4(99);
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_gamble_game_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     
    
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int action = req.getP1();
     int type = req.getP2();
 
     int bet = 0;
     try {
       bet = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException) {
     }
     if (action == 1)
       bet = 1000;
     else if (action == 2) {
       bet = 2000;
     }
     int bet2 = bet;
     if ((type == 5) || (type == 6)) {
       bet2 = bet * 10;
     }
     if ((type == 1) || (type == 3) || (type == 5) || (type == 7) || (type == 9)) {
       if (!SanGuoUtil.has_yj) {
         RequestProcess.sendMsgBox(rps, "金砖下注暂时关闭");
         return 1;
       }
       if ((SanGuoUtil.MONEY_CONTROL) && (BankDAO.getUserTodayUseGold(ses.getRoleid()) > Constant.getgoldlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您今天的金砖操作量已达到上限，无法再进行该操作.");
         return 1;
       }if ((SanGuoUtil.MONEY_CHECK) && (BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getGold() + bet2 > Constant.getgoldlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您的金砖携带过多,建议暂时不要继续挑战,以免被盗损失.");
         return 1;
       }
     } else if ((type == 2) || (type == 4) || (type == 6) || (type == 8) || (type == 10)) {
       if ((SanGuoUtil.MONEY_CONTROL) && (BankDAO.getUserTodayUseSilver(ses.getRoleid()) > Constant.getsilverlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您今天的银两操作量已达到上限，无法再进行该操作.");
         return 1;
       }if ((SanGuoUtil.MONEY_CHECK) && (BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getSilver() + bet2 > Constant.getsilverlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您的银两携带过多,建议暂时不要继续挑战,以免被盗损失.");
         return 1;
       }
     }
     boolean flag = true;
 
     gpPack.setPage_id(1332);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("猜猜猜");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (User.isFight(ses.getSid())) {
       return RequestProcess.sendMsgBox_Sel(rps, "您有一场战斗正在进行中,不能使用娱乐场功能.", "继续战斗", 530, 0, 0, 0, 0, 0);
     }
 
     VipRoleInfo vip = null;
     if (User.getLvl(ses.getSid()) < 20) {
       vip = VipLogic.getUserVipInfo(ses.getRoleid());
     }
     if ((User.getLvl(ses.getSid()) < 20) && ((vip == null) || ((vip != null) && (vip.getLevel() < 2)))) {
       return RequestProcess.sendMsgBox(rps, "您还没有达到20，不能参与猜猜猜，请抓紧升级吧，您也可以成为vip2,将不需要达到20级可参与此功能");
     }
 
     LoanAccBean laBean = LoanLogic.getUserLoanInfo(ses.getRoleid());
     if ((laBean != null) && (laBean.getLoan_gold() > 0))
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您的金砖借款尚未还清,暂时不能使用娱乐场功能.");
     }
     else
     {
       if ((action == 1) && (
         (type == 2) || (type == 4) || (type == 6) || (type == 8) || (type == 10))) {
         ses.removeAttribute("daxiao");
         MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 123);
         if (mgb != null) {
           if (Goods_Logic.userAddGoods(ses.getRoleid(), 123, -1, 2) == 1) {
             TempLogic.userAddMoney(ses.getRoleid(), 1000, 28, 0, 0);
             RequestProcess.sendMsgBox(rps, GameLogic.buyDaxiao(ses.getRoleid(), site.getId(), type, 1000) + ",消耗了一个1000银两代金券!");
           }
         }
         else RequestProcess.sendMsgBox(rps, "您没有1000银两代金券了");
 
       }
 
       if ((action == 2) && (
         (type == 2) || (type == 4) || (type == 6) || (type == 8) || (type == 10)))
       {
         ses.removeAttribute("daxiao");
         MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 124);
         if (mgb != null) {
           if (Goods_Logic.userAddGoods(ses.getRoleid(), 124, -1, 2) == 1) {
             TempLogic.userAddMoney(ses.getRoleid(), 2000, 28, 0, 0);
             RequestProcess.sendMsgBox(rps, GameLogic.buyDaxiao(ses.getRoleid(), site.getId(), type, 2000) + ",消耗了一个2000银两代金券!");
           }
         }
         else RequestProcess.sendMsgBox(rps, "您没有2000银两代金券了");
 
       }
 
       if (type > 0) {
         String daxiao = (String)ses.getAttribute("daxiao");
         if (daxiao != null) {
           ses.removeAttribute("daxiao");
           RequestProcess.sendMsgBox(rps, GameLogic.buyDaxiao(ses.getRoleid(), site.getId(), type, bet));
         }
 
       }
 
       DaxiaoBean db = GameLogic.getDaxiaoState(site.getId());
 
       if (db == null) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("本期数据正在生成中,请稍后再来!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(28);
         gpibean.setContent("上期(" + (db.getId() - 1) + ")开[" + db.getPrenum1() + "],[" + db.getPrenum2() + "],[" + db.getPrenum3() + "]");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if ((db.getPrenum1() == db.getPrenum2()) && (db.getPrenum2() == db.getPrenum3())) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("豹子");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else if (db.getPrenum1() + db.getPrenum2() + db.getPrenum3() > 10) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("大");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           if ((db.getPrenum1() + db.getPrenum2() + db.getPrenum3()) % 2 == 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("单");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
           else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("双");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("小");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           if ((db.getPrenum1() + db.getPrenum2() + db.getPrenum3()) % 2 == 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("单");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
           else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("双");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
         }
 
         int rand_num = new Random().nextInt(1000);
         Calendar footcal = Calendar.getInstance();
         SimpleDateFormat footformatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
         String foottime = footformatter.format(footcal.getTime());
 
         SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
         Date date = null;
         try {
           date = df.parse(foottime);
         } catch (ParseException e1) {
           e1.printStackTrace();
         }
         Date now = null;
         try {
           now = df.parse(db.getTime());
         } catch (ParseException e) {
           e.printStackTrace();
         }
         long l = now.getTime() - date.getTime();
         long day = l / 86400000L;
         long hour = l / 3600000L - day * 24L;
         long min = l / 60000L - day * 24L * 60L - hour * 60L;
         long s = l / 1000L - day * 24L * 60L * 60L - hour * 60L * 60L - min * 60L;
         hour += day * 24L;
         String showtimestr = "还有" + min + "分" + s + "秒开盅";
         if ((min < 1L) && (s < 10L)) showtimestr = "马上开盅了";
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(showtimestr + "各位客官赶快下啦买定离手咯!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("刷新");
         gpibean.setAct_id(1332);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if ((db.getSumxiaogold() > 0) || (db.getSumxiaosliver() > 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           if (SanGuoUtil.has_yj)
             gpibean.setContent("目前买小" + db.getSumxiaogold() + "金" + db.getSumxiaosliver() + "银");
           else {
             gpibean.setContent("目前买小" + db.getSumxiaosliver() + "银");
           }
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         if ((db.getSumdagold() > 0) || (db.getSumdasliver() > 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           if (SanGuoUtil.has_yj)
             gpibean.setContent("目前买大" + db.getSumdagold() + "金" + db.getSumdasliver() + "银");
           else {
             gpibean.setContent("目前买大" + db.getSumdasliver() + "银");
           }
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         if ((db.getSumdangold() > 0) || (db.getSumdansliver() > 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           if (SanGuoUtil.has_yj)
             gpibean.setContent("目前买单" + db.getSumdangold() + "金" + db.getSumdansliver() + "银");
           else {
             gpibean.setContent("目前买单" + db.getSumdansliver() + "银");
           }
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         if ((db.getSumshuanggold() > 0) || (db.getSumshuangsliver() > 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           if (SanGuoUtil.has_yj)
             gpibean.setContent("目前买双" + db.getSumshuanggold() + "金" + db.getSumshuangsliver() + "银");
           else {
             gpibean.setContent("目前买双" + db.getSumshuangsliver() + "银");
           }
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         if ((db.getSumbaozigold() > 0) || (db.getSumbaozisliver() > 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           if (SanGuoUtil.has_yj)
             gpibean.setContent("目前买豹子" + db.getSumbaozigold() + "金" + db.getSumbaozisliver() + "银");
           else {
             gpibean.setContent("目前买豹子" + db.getSumbaozisliver() + "银");
           }
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("小(1赔2)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (SanGuoUtil.has_yj) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(65);
           gpibean.setContent("压金");
           gpibean.setAct_id(1336);
           gpibean.setP1(1);
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(65);
         gpibean.setContent("压银");
         gpibean.setAct_id(1336);
         gpibean.setP1(2);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("大(1赔2)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (SanGuoUtil.has_yj) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(65);
           gpibean.setContent("压金");
           gpibean.setAct_id(1336);
           gpibean.setP1(3);
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(65);
         gpibean.setContent("压银");
         gpibean.setAct_id(1336);
         gpibean.setP1(4);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("单(1赔2)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (SanGuoUtil.has_yj) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(65);
           gpibean.setContent("压金");
           gpibean.setAct_id(1336);
           gpibean.setP1(7);
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(65);
         gpibean.setContent("压银");
         gpibean.setAct_id(1336);
         gpibean.setP1(8);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("双(1赔2)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (SanGuoUtil.has_yj) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(65);
           gpibean.setContent("压金");
           gpibean.setAct_id(1336);
           gpibean.setP1(9);
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(65);
         gpibean.setContent("压银");
         gpibean.setAct_id(1336);
         gpibean.setP1(10);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("豹子(1赔10)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (SanGuoUtil.has_yj) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(65);
           gpibean.setContent("压金");
           gpibean.setAct_id(1336);
           gpibean.setP1(5);
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(65);
         gpibean.setContent("压银");
         gpibean.setAct_id(1336);
         gpibean.setP1(6);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("赢家");
         gpibean.setAct_id(1337);
         gpibean.setP1(db.getId() - 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         if (SanGuoUtil.has_yj)
           gpibean.setContent("获" + db.getPresumgold() + "金" + db.getPresumsliver() + "银");
         else {
           gpibean.setContent("获" + db.getPresumsliver() + "银");
         }
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("历史查询");
         gpibean.setAct_id(1338);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("投注记录");
         gpibean.setAct_id(1339);
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("赚钱排行");
         gpibean.setAct_id(1340);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("游戏规则");
         gpibean.setAct_id(1341);
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
       }
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_ty_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1333);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("桃园");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1330);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existTaoyuan())
     {
       MateMemBean mmb = MateLogic.getMateMemBeanByUserID(ses.getRoleid());
 
       if ((mmb != null) && (mmb.getState() == 0) && (mmb.getSite() == site.getId()))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("继续结拜");
         gpibean.setAct_id(1342);
         gpibean.setP1(mmb.getMate_id());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       ArrayList list = MateLogic.getMatesByFrd(ses.getRoleid(), site.getId());
       for (int i = 0; i < list.size(); i++)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("加入与" + ((MateBean)list.get(i)).getCreateUser_Name() + "的结拜");
         gpibean.setAct_id(1342);
         gpibean.setP1(((MateBean)list.get(i)).getMate_id());
         gpibean.setP2(3);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("月下老人");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("对话");
       gpibean.setAct_id(1343);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("散财童子");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("对话");
       gpibean.setAct_id(1344);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("包打听");
       gpibean.setAct_id(1345);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("对话");
       gpibean.setAct_id(1345);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       if (Goods_Logic.getUserGoodsCount(ses.getRoleid(), 75) > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("摆设香案");
         gpibean.setAct_id(1346);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       flag = false;
 
       RequestProcess.send_to_site(req, rps, ses, site);
     }
 
     if (site.getId() != 2) {
       gpPack.setRtn_act_id(1330);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_school_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
     int type = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1334);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("老夫子");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
     gpPack.setPage_tab(1);
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if ((type < 1) || 
       (type != 0)) {
       gpPack.setPage_tab(type);
     }
     gpPack.list = RequestTab.school_tab(req, rps, ses);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_temple_wg(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1335);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("求签问卜");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1331);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("预测自己");
     gpibean.setAct_id(1351);
     gpibean.setP1(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("预测仙宠");
     gpibean.setAct_id(1352);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_temple_zb(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int act1 = req.getP1();
 
     String act = "";
     if (act1 == 1) {
       act = "init";
     }
     boolean flag = true;
 
     gpPack.setPage_id(1351);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("寺庙");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1331);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_temple_cor_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1352);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("寺庙");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList<CortegeBean> list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
     if (list.size() > 0) {
       for (CortegeBean bean : list)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(" + bean.getLvl() + "级)" + bean.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择");
         gpibean.setAct_id(1353);
         gpibean.setP1(bean.getId());
         gpibean.setP2(1);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     } else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "你没有仙宠随行");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_temple_cor_zb(SanguoRequest req, SanguoResponse rps, Session ses) {
     return 1;
   }
 
   public static int send_gamble_game_daxiao(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1336);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("猜猜猜");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1332);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ses.setAttribute("daxiao", "1");
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您现在有" + TempLogic.getUserGold(ses.getRoleid()) + "金" + TempLogic.getUserMoney(ses.getRoleid()) + "银");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     String str = new String();
     if (type == 1) str = "请输入压小的金砖数量";
     if (type == 2) str = "请输入压小的银两数量";
     if (type == 3) str = "请输入压大的金砖数量";
     if (type == 4) str = "请输入压大的银两数量";
     if (type == 5) str = "请输入压豹子的金砖数量";
     if (type == 6) str = "请输入压豹子的银两数量";
     if (type == 7) str = "请输入压单的金砖数量";
     if (type == 8) str = "请输入压单的银两数量";
     if (type == 9) str = "请输入压双的金砖数量";
     if (type == 10) str = "请输入压双的银两数量";
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(str);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if ((type == 1) || (type == 3) || (type == 5) || (type == 7) || (type == 9)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("1");
       gpibean.setP1(3);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("1");
       gpibean.setP1(5);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("确定压注");
     gpibean.setAct_id(1332);
     gpibean.setP2(type);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if ((type == 2) || (type == 4) || (type == 6) || (type == 8) || (type == 10)) {
       MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 123);
       if (mgb != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("使用1000银两代金券");
         gpibean.setAct_id(1332);
         gpibean.setP1(1);
         gpibean.setP2(type);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 124);
       if (mgb != null) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("使用2000银两代金券");
         gpibean.setAct_id(1332);
         gpibean.setP1(2);
         gpibean.setP2(type);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("提示:开心游戏注意休息,娱乐心态切莫贪婪");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_gamble_daoxiao_winner(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gameid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1337);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("娱乐场>赢家");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1332);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = null;
 
     list = GameLogic.getDaXiaoWinnerList(gameid);
 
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
       gpibean.setAct_id(1337);
       gpibean.setP1(gameid);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
 
     String str1 = new String();
     String str2 = new String();
 
     if (list.size() == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "暂时没有赢家");
     } else {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         UserRole bean = (UserRole)list.get(i);
         if ((bean.getTitle() == 1) || (bean.getTitle() == 2)) str1 = "买小";
         if ((bean.getTitle() == 3) || (bean.getTitle() == 4)) str1 = "买大";
         if ((bean.getTitle() == 5) || (bean.getTitle() == 6)) str1 = "买豹子";
         if ((bean.getTitle() == 7) || (bean.getTitle() == 8)) str1 = "买单";
         if ((bean.getTitle() == 9) || (bean.getTitle() == 10)) str1 = "买双";
         if ((bean.getTitle() == 1) || (bean.getTitle() == 3) || (bean.getTitle() == 5) || (bean.getTitle() == 7) || (bean.getTitle() == 9)) str2 = "金";
         if ((bean.getTitle() == 2) || (bean.getTitle() == 4) || (bean.getTitle() == 6) || (bean.getTitle() == 8) || (bean.getTitle() == 10)) str2 = "银";
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setAct_id(780);
         gpibean.setP1(bean.getId());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(str1 + "赢" + bean.getGold() + str2);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_gamble_daxiao_history(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1338);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("历史查询");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1332);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = null;
 
     list = GameLogic.getDaxiaoHistoryList();
 
     int N = 0;
     if (list.size() % 30 > 0)
     {
       N = list.size() / 30;
       N++;
     } else {
       N = list.size() / 30;
     }
 
     int pageid = req.getP5();
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(1338);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 30;
     int start = pAGE_COUNT * pageid;
 
     if (list.size() == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "暂时没有历史记录");
     } else {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         DaxiaoBean db = (DaxiaoBean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(16);
         gpibean.setContent("第" + db.getId() + "期开" + db.getPrenum1() + db.getPrenum2() + db.getPrenum3());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if ((db.getPrenum1() == db.getPrenum2()) && (db.getPrenum2() == db.getPrenum3())) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("豹子");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else if (db.getPrenum1() + db.getPrenum2() + db.getPrenum3() > 10) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("大");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           if ((db.getPrenum1() + db.getPrenum2() + db.getPrenum3()) % 2 == 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("单");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
           else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("双");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("小");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           if ((db.getPrenum1() + db.getPrenum2() + db.getPrenum3()) % 2 == 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("单");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
           else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("双");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         }
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_gamble_daxiao_record(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1339);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("投注记录");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1332);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = null;
 
     list = GameLogic.getDaxiaoItem(ses.getRoleid());
 
     if (list.size() == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "暂时没有投注记录");
     }
     else {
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
         gpibean.setAct_id(1339);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       int pAGE_COUNT = 100;
       int start = pAGE_COUNT * pageid;
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         DaxiaoItemBean bean = (DaxiaoItemBean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("第" + bean.getGame_id() + "期" + bean.getDescr());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_gamble_daxiao_rate(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1340);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("赚钱排行");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1332);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = null;
     TitleBean tb = TitleLogic.getUserRate(ses.getRoleid(), ses.getUserRole());
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您目前排名第" + tb.getGamblerate());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     list = TitleLogic.getUserRateList(4);
 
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
       gpibean.setAct_id(1340);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
 
     if (list.size() == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "暂时没有赚钱排行");
     } else {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         UserRole bean = (UserRole)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getOfficialname() + bean.getName());
         gpibean.setAct_id(780);
         gpibean.setP1(bean.getId());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(赢" + bean.getExploit() + "金)");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_gamble_daxiao_rule(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1341);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("猜猜猜");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1332);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("小4,5,6,7,8,9,10");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("大11,12,13,14,15,16,17");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("单5,7,9,11,13,15,17");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("双4,6,8,10,12,14,16");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("豹子:三个骰子点数相同");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("娱乐场每次从赢家奖金提取2.5%作为服务费");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("注:禁止利用游戏进行赌博");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_school_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
     int show_back = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1347);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("拜师帖");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1334);
 
     gpPack.setRtn_p1(0);
     if (type == 0)
       gpPack.setRtn_p1(2);
     else if (type == 1) {
       gpPack.setRtn_p1(3);
     }
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int lvl = User.getLvl(ses.getSid());
     ArrayList list = SchoolLogic.getBaiShiListByLevel(ses.getRoleid(), lvl, type);
 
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
       gpibean.setAct_id(1347);
       gpibean.setP1(type);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
 
     if (list.size() > 0)
     {
       if (type == 0)
       {
         gpPack.setTitle("拜师帖");
       }
       else
       {
         gpPack.setTitle("招徒帖");
       }
       int i = start;
       do {
         BaiShiBean bsb = (BaiShiBean)list.get(i);
         String titn = (bsb.getTitleName() != null) && (!bsb.getTitleName().equals("")) ? bsb.getTitleName() : "";
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bsb.getName() + titn);
         gpibean.setAct_id(1354);
         gpibean.setP1(bsb.getUserid());
         gpibean.setP2(type);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
     }
     else
     {
       if (show_back == 1) {
         if (type == 0)
           req.setP1(2);
         else if (type == 1) {
           req.setP1(3);
         }
         send_school_index(req, rps, ses);
         return 1;
       }
       flag = false;
       RequestProcess.sendMsgBox(rps, "暂时没有适合您的" + (type == 0 ? "拜师帖" : "招徒帖"));
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_school_commit(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
 
     int qr = req.getP2();
 
     String content = "";
     if ((!req.getP_str1().equals(null)) && (!req.getP_str1().equals(""))) {
       content = req.getP_str1().trim();
     }
     if ((RequestProcess.filter.containKeyword(content)) || (SanGuoUtil.checkFilter(content))) {
       RequestProcess.sendMsgBox(rps, "输入内容不合法，请重新输入");
       return 1;
     }
     boolean flag = true;
 
     gpPack.setPage_id(1348);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1334);
 
     gpPack.setRtn_p1(0);
     if (type == 0)
       gpPack.setRtn_p1(2);
     else if (type == 1) {
       gpPack.setRtn_p1(3);
     }
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int can_td_c = SchoolLogic.getMaxSTCountByLevel(User.getLvl(ses.getSid()));
     if (can_td_c < 1) can_td_c = 1;
     BaiShiBean bean = SchoolLogic.getBaiShiByUser(ses.getRoleid(), type);
     int r = 0;
     if (bean == null)
     {
       if (qr == 9)
       {
         if ((content == null) || (content.trim().equals("")))
         {
           r = -1;
         }
         else if (content.length() > 20)
         {
           r = -4;
         }
         else if ((type == 0) && (50 < User.getLvl(ses.getSid())))
         {
           r = -3;
         }
         else if ((type == 1) && (20 > User.getLvl(ses.getSid())))
         {
           r = -5;
         }
         else if ((type == 1) && (SchoolDAO.getUserTD_Count(ses.getRoleid()) >= can_td_c))
         {
           r = -6;
         }
         else
         {
           r = SchoolLogic.do_FB_BST(ses.getRoleid(), content, type);
 
           if (r > 0)
           {
             req.setP1(ses.getRoleid());
           }req.setP2(type);
           return 2;
         }
 
       }
 
     }
     else
     {
       req.setP1(ses.getRoleid());
       req.setP2(type);
       return 2;
     }
 
     if (qr == 9)
     {
       switch (r)
       {
       case -1:
         flag = false;
         RequestProcess.sendMsgBox(rps, "输入内容不合法");
         break;
       case -2:
         flag = false;
         RequestProcess.sendMsgBox(rps, "您已有一位师傅,不能再拜师");
         break;
       case -3:
         flag = false;
         RequestProcess.sendMsgBox(rps, "您已有达到50级,不能再发送拜师帖");
         break;
       case -4:
         flag = false;
         RequestProcess.sendMsgBox(rps, "您输入的内容超过20字");
         break;
       case -5:
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的等级不足20级,不能再发送收徒帖");
         break;
       case -6:
         flag = false;
         if (SchoolDAO.getUserTD_Count(ses.getRoleid()) == 5)
           RequestProcess.sendMsgBox(rps, "您已有" + can_td_c + "个徒弟,已达收徒上限,不能再发送收徒贴了.");
         else {
           RequestProcess.sendMsgBox(rps, "您已有" + can_td_c + "个徒弟,不能再发送收徒贴,通过提高等级可以继续收徒");
         }
         break;
       case -9:
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
       case -8:
       case -7:
       }
 
     }
 
     if ((type == 0) && (SchoolLogic.getUserTeacher(ses.getRoleid()) != 0))
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您已有一位师傅,不能再拜师");
     }
     else
     {
       if (type == 0)
       {
         gpPack.setTitle("老夫子>拜师");
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("拜师公告");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpPack.setTitle("老夫子>收徒");
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("收徒公告");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("注意：输入的内容不得超过20字");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(50);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("发布");
       gpibean.setAct_id(1348);
       gpibean.setP1(type);
       gpibean.setP2(9);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_school_new_sel(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1349);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("查询新手玩家");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1334);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     BaiShiBean bsb = SchoolLogic.getBaiShiByUser(ses.getRoleid(), 1);
 
     if ((User.getLvl(ses.getSid()) > 20) && (bsb != null))
     {
       ArrayList list = SchoolLogic.getCZTNewUserByLevel(User.getLvl(ses.getSid()) > 10 ? 10 : User.getLvl(ses.getSid()));
 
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
         gpibean.setAct_id(1349);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       int pAGE_COUNT = 100;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("=" + list.size() + "个可招为徒弟的新手玩家=");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("=" + list.size() + "个可招为徒弟的新手玩家=");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         int i = start;
         do {
           UserRole bean = (UserRole)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(780);
           gpibean.setP1(bean.getId());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("招徒");
           gpibean.setAct_id(1029);
           gpibean.setP1(bean.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起,您现在没有招徒贴,不能招收徒弟");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_school_help(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1350);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("老夫子说明");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.游戏玩家之间可以结成师徒关系,玩家到10级可以收徒,玩家拜师无需级别限制,当徒弟级别达到师傅级别时自动出徒解除师徒关系,达到50级则无法再拜师,每个玩家只允许有1个师傅,同一玩家收徒弟数量1-5人.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.徒弟拜师后如师傅不在线获得经验值加成5%,师傅在线获得经验值加成10%.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("3.徒弟如感觉师傅不负责任可选择结束师徒关系,师傅也可以将不努力的徒弟逐出师门.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("4.10-20级徒弟每次升级师傅可获得徒弟升级相同的银两奖励,21-50级徒弟发生充值行为时师傅会获得一定银两奖励.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("5.10级可收1徒弟,20级可收2徒弟,30级可收3徒弟,40级可收4徒弟,50级可收5徒弟.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (site.getId() != 2) {
       gpPack.setRtn_act_id(1334);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_school_detail(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
       final GLN_Page_Pack gpPack = new GLN_Page_Pack();
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       final int id = req.getP1();
       final int type = req.getP2();
       final int qr = req.getP3();
       final int backstr = req.getP4();
       final boolean flag = true;
       gpPack.setPage_id(1354);
       gpPack.setPage_type(1);
       gpPack.setTitle("老夫子");
       gpPack.setImgId(0);
       gpPack.setPage_style(9);
       gpPack.setRtn_act_id(0);
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
       final SiteBean site = User.getUserCurSite(ses.getSid());
       final BaiShiBean bean = SchoolLogic.getBaiShiByUser(id, type);
       int r = 0;
       if (bean != null) {
           if (qr == 9) {
               if (type == 1 && User.getLvl(ses.getSid()) >= 50) {
                   r = -3;
               }
               else if (type == 2 && User.getLvl(ses.getSid()) < 20) {
                   String ss = "";
                   if (type == 1) {
                       ss = "拜师";
                   }
                   else if (type == 2) {
                       ss = "收徒";
                   }
                   RequestProcess.sendMsgBox(rps, "您还未达到20级无法" + ss);
               }
               else if (SchoolDAO.getUserTD_Count(ses.getRoleid()) > SchoolLogic.getMaxSTCountByLevel(User.getLvl(ses.getSid())) && SchoolDAO.getUserTD_Count(ses.getRoleid()) == 5) {
                   RequestProcess.sendMsgBox(rps, "您已经有" + SchoolLogic.getMaxSTCountByLevel(User.getLvl(ses.getSid())) + "位徒弟了，无法继续收徒");
               }
               else {
                   r = SchoolLogic.do_RP(ses.getRoleid(), id, type);
                   if (r == 1) {
                       req.setP1(id);
                       req.setP2(type);
                       req.setP3(0);
                       return 2;
                   }
               }
           }
           else if (qr == 19) {
               r = SchoolLogic.del_RP_By_RpUSERandTID(ses.getRoleid(), id, type);
           }
       }
       if (bean != null) {
           if (id == ses.getRoleid()) {
               final ArrayList<UserRole> rpList = (ArrayList<UserRole>)SchoolLogic.getTIE_RP_TIE(id, type);
               if (type == 0) {
                   if (rpList.size() > 0) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean.setType(10);
                       gpibean.setContent("人气:");
                       gpibean.setIs_NewLine(1);
                       gpPack.list.add(gpibean);
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean.setType(76);
                       gpibean.setContent(new StringBuilder().append(rpList.size()).toString());
                       gpibean.setAct_id(1356);
                       gpibean.setP1(id);
                       gpibean.setP2(type);
                       gpibean.setIs_NewLine(0);
                       gpPack.list.add(gpibean);
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean.setType(10);
                       gpibean.setContent("人想收您为徒");
                       gpibean.setIs_NewLine(0);
                       gpPack.list.add(gpibean);
                   }
                   else {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean.setType(10);
                       gpibean.setContent("人气:" + rpList.size() + "人想收您为徒");
                       gpibean.setIs_NewLine(1);
                       gpPack.list.add(gpibean);
                   }
               }
               else if (rpList.size() > 0) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent("人气:");
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(76);
                   gpibean.setContent(new StringBuilder().append(rpList.size()).toString());
                   gpibean.setAct_id(1356);
                   gpibean.setP1(id);
                   gpibean.setP2(type);
                   gpibean.setIs_NewLine(0);
                   gpPack.list.add(gpibean);
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent("人想拜您为师");
                   gpibean.setIs_NewLine(0);
                   gpPack.list.add(gpibean);
               }
               else {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent("人气:" + rpList.size() + "人想拜您为师");
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
               }
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("公告:" + bean.getContent());
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
               if (type == 0) {
                   if (rpList.size() > 0) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean.setType(76);
                       gpibean.setContent("选择师傅");
                       gpibean.setAct_id(1356);
                       gpibean.setP1(id);
                       gpibean.setP2(type);
                       gpibean.setIs_NewLine(1);
                       gpPack.list.add(gpibean);
                   }
               }
               else if (rpList.size() > 0) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(76);
                   gpibean.setContent("选择徒弟");
                   gpibean.setAct_id(1356);
                   gpibean.setP1(id);
                   gpibean.setP2(type);
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
               }
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("修改");
               gpibean.setAct_id(1357);
               gpibean.setP1(id);
               gpibean.setP2(type);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("删除");
               gpibean.setAct_id(1358);
               gpibean.setP1(id);
               gpibean.setP2(type);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("请定时返回查看确认回复状况");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
               gpPack.setRtn_act_id(1334);
               gpPack.setRtn_p1(0);
               if (type == 0) {
                   gpPack.setRtn_p1(2);
               }
               else if (type == 1) {
                   gpPack.setRtn_p1(3);
               }
           }
           else {
               if (r == -1) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent("您已有一位师傅,不能再拜师");
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
               }
               else if (r == -3) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent("您已有达到50级,不能再拜师");
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
               }
               else if (r == -9) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent("系统忙,请稍后再试");
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
               }
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("发帖人:");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent(bean.getName());
               gpibean.setAct_id(780);
               gpibean.setP1(bean.getUserid());
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("职业:" + bean.getLvl() + "级" + bean.getOfficialname());
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("公告:" + bean.getContent());
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
               final ArrayList<UserRole> rpList = (ArrayList<UserRole>)SchoolLogic.getTIE_RP_TIE(id, type);
               if (type == 0) {
                   if (rpList.size() > 0) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean.setType(10);
                       gpibean.setContent("人气:");
                       gpibean.setIs_NewLine(1);
                       gpPack.list.add(gpibean);
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean.setType(76);
                       gpibean.setContent(new StringBuilder().append(rpList.size()).toString());
                       gpibean.setAct_id(1359);
                       gpibean.setP1(id);
                       gpibean.setP2(type);
                       gpibean.setIs_NewLine(0);
                       gpPack.list.add(gpibean);
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean.setType(10);
                       gpibean.setContent("人想收他为徒");
                       gpibean.setIs_NewLine(0);
                       gpPack.list.add(gpibean);
                   }
                   else {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean.setType(10);
                       gpibean.setContent("人气:" + rpList.size() + "人想收他为徒");
                       gpibean.setIs_NewLine(1);
                       gpPack.list.add(gpibean);
                   }
               }
               else if (rpList.size() > 0) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent("人气:");
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(76);
                   gpibean.setContent(new StringBuilder().append(rpList.size()).toString());
                   gpibean.setAct_id(1359);
                   gpibean.setP1(id);
                   gpibean.setP2(type);
                   gpibean.setIs_NewLine(0);
                   gpPack.list.add(gpibean);
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent("人想拜他为师");
                   gpibean.setIs_NewLine(0);
                   gpPack.list.add(gpibean);
               }
               else {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent("人气:" + rpList.size() + "人想拜他为师");
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
               }
               if (SchoolLogic.hasRP(ses.getRoleid(), bean.getUserid(), type)) {
                   if (type == 0) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean.setType(62);
                       gpibean.setContent("取消收徒");
                       gpibean.setAct_id(1354);
                       gpibean.setP1(id);
                       gpibean.setP2(type);
                       gpibean.setP3(19);
                       gpibean.setIs_NewLine(1);
                       gpPack.list.add(gpibean);
                   }
                   else {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean.setType(62);
                       gpibean.setContent("取消拜师");
                       gpibean.setAct_id(1354);
                       gpibean.setP1(id);
                       gpibean.setP2(type);
                       gpibean.setP3(19);
                       gpibean.setIs_NewLine(1);
                       gpPack.list.add(gpibean);
                   }
               }
               else if (type == 0) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(62);
                   gpibean.setContent("收他为徒");
                   gpibean.setAct_id(1354);
                   gpibean.setP1(id);
                   gpibean.setP2(type);
                   gpibean.setP3(9);
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
               }
               else {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(62);
                   gpibean.setContent("拜他为师");
                   gpibean.setAct_id(1354);
                   gpibean.setP1(id);
                   gpibean.setP2(type);
                   gpibean.setP3(9);
                   gpibean.setIs_NewLine(1);
                   gpPack.list.add(gpibean);
               }
               gpPack.setRtn_act_id(1334);
               gpPack.setRtn_p1(0);
               if (type == 0) {
                   gpPack.setRtn_p1(2);
               }
               else if (type == 1) {
                   gpPack.setRtn_p1(3);
               }
           }
       }
       else {
           if (backstr == 1) {
               req.setP1(type);
               req.setP2(1);
               send_school_list(req, rps, ses);
               return 1;
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("所选内容不存在");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           gpPack.setRtn_act_id(1347);
           gpPack.setRtn_p1(type);
       }
       if (flag) {
           rps.bufHT.put(600, gpPack);
       }
       return 1;
   }
 
   public static int send_school_new_st(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int userid = req.getP1();
 
     int br = req.getP2();
 
     int qr = req.getP3();
 
     String content = "";
     if ((!req.getP_str1().equals(null)) && (!req.getP_str1().equals("")))
     {
       content = req.getP_str1();
     }
     boolean flag = true;
 
     gpPack.setPage_id(1029);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("招收新手玩家");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (userid != 0) {
       String name = "";
       try {
         name = TempLogic.getUserName(userid);
       } catch (Exception localException) {
       }
       if (name.equals("西游新手")) {
         RequestProcess.sendMsgBox(rps, "对方还没起名，您不能收对方为徒");
         return 1;
       }
     }
 
     int r = 0;
     if (qr == 9)
     {
       if (User.getLvl(ses.getSid()) >= 20)
       {
         UserRole user = User.loadUserRole(userid);
         if ((user.getLvl() < User.getLvl(ses.getSid())) && (user.getLvl() <= 30))
         {
           if (SchoolLogic.getUserTeacher(user.getId()) == 0)
           {
             int td_count = SchoolDAO.getUserTD_Count(ses.getRoleid());
             int can_td_c2 = SchoolLogic.getMaxSTCountByLevel(User.getLvl(ses.getSid()));
 
             if (td_count >= can_td_c2)
             {
               r = -6;
             }
             else
             {
               UserHeadInfo.addHeadInfo_Type3(user.getId(), User.getRoleName(ses.getSid()) + "想招收您为徒", "同意", 1360, User.getRoleId(ses.getSid()), 1, 0, 0, user.getId() - User.getRoleId(ses.getSid()) + 255, "拒绝", 1361, User.getRoleId(ses.getSid()), 1, 0, 0, 0);
               r = 1;
             }
           }
         }
         else {
           r = -7;
         }
       }
 
     }
 
     if (User.getLvl(ses.getSid()) >= 20)
     {
       if (qr == 9)
       {
         if (r == 1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "招徒邀请发送成功");
           return 1;
         }
         if (r == -6)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的收徒数量已满,不能再招收新的徒弟.");
         }
         else if (r == -7)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您还不到20级，无法收徒，请加油升级.");
         }
         else
         {
           flag = false;
           if (SchoolLogic.getUserTeacher(userid) == ses.getRoleid())
             RequestProcess.sendMsgBox(rps, "您已经成功收他为徒，请不要重复点击收徒.");
           else {
             RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
           }
         }
 
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("收徒邀请信息");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(30);
         gpibean.setContent("");
         gpibean.setP1(50);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("发送");
         gpibean.setAct_id(1029);
         gpibean.setP1(userid);
         gpibean.setP2(br);
         gpibean.setP3(9);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您的等级不满20级,不能收徒");
     }
     if (br == 6)
     {
       gpPack.setRtn_act_id(780);
 
       gpPack.setRtn_p1(userid);
     }
     else
     {
       gpPack.setRtn_act_id(1349);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_school_school_rp_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1355);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("老夫子");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1354);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(type);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (type == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您的收徒请求已经发送,请等待对方审核");
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您的拜师请求已经发送,请等待对方审核");
     }
     if (type == 0)
       req.setP1(2);
     else if (type == 1) {
       req.setP1(3);
     }
     send_school_index(req, rps, ses);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_school_mydetail_rp_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     int type = req.getP2();
 
     int qr = req.getP3();
 
     int uid = req.getP4();
 
     boolean flag = true;
 
     gpPack.setPage_id(1356);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("老夫子");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1354);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(type);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(1);
     gpPack.setRtn_p5(0);
 
     BaiShiBean bean = SchoolLogic.getBaiShiByUser(id, type);
 
     int r = 0;
     if ((bean != null) && (id == ses.getRoleid()) && (qr == 9) && (uid > 0))
     {
       if (SchoolLogic.hasRP(uid, id, type))
       {
         if (!SanGuoLogic.isMyMate(ses.getRoleid(), uid))
         {
           if (User.getRoleSpouse(ses.getSid()) != uid)
           {
             if (type == 0)
             {
               if (!SanGuoUtil.bsList.contains(Integer.valueOf(id))) {
                 r = SchoolLogic.do_bs(id, uid);
                 SanGuoUtil.bsList.add(Integer.valueOf(id));
               } else {
                 RequestProcess.sendMsgBox(rps, "每天只能拜师一次，请明日再试");
               }
 
             }
             else if (!SanGuoUtil.bsList.contains(Integer.valueOf(uid))) {
               r = SchoolLogic.do_bs(uid, id);
               SanGuoUtil.bsList.add(Integer.valueOf(uid));
             } else {
               RequestProcess.sendMsgBox(rps, "每天只能拜师一次，请明日再试");
             }
 
           }
           else
           {
             r = -23;
           }
         }
         else
         {
           r = -22;
         }
       }
       else r = -5;
 
     }
 
     if ((bean != null) && (id == ses.getRoleid()))
     {
       if (r == -1)
       {
         if (type == 0)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您已有一位师傅,不能再拜师");
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "此人已有一位师傅,不能收他为徒");
         }
       }
       else if (r == -5)
       {
         if (type == 0)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "此人今日已收徒,明天才能继续接受拜师");
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您今天已经收过徒弟,明天才能继续收徒");
         }
       }
       else if (r == -6)
       {
         if (type == 0)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "对方的徒弟数量已满,不能再拜师");
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的徒弟数量已满,不能收他为徒");
         }
       }
       else if (r == -22)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您无法拜自己的兄弟为师,请先解除兄弟关系");
       }
       else if (r == -23)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您无法拜自己的配偶为师,请先解除夫妻关系");
       }
       else if (r == -2)
       {
         if (type == 0)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您无法拜自己的徒弟为师");
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您无法收自己的师傅为徒");
         }
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("发帖人:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(bean.getName());
       gpibean.setAct_id(780);
       gpibean.setP1(bean.getUserid());
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       if (type == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("=想收我为徒的人=");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("=想拜我为师的人=");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       ArrayList list = SchoolLogic.getTIE_RP_TIE(id, type);
 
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
         gpibean.setAct_id(1356);
         gpibean.setP1(id);
         gpibean.setP2(type);
         gpibean.setP3(qr);
         gpibean.setP4(uid);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int pAGE_COUNT = 100;
       int start = pAGE_COUNT * pageid;
 
       int i = start;
       do {
         UserRole bsb = (UserRole)list.get(i);
         String titn = (bsb.getTitleName() != null) && (!bsb.getTitleName().equals("")) ? "<" + bsb.getTitleName() + ">" : "";
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bsb.getName() + titn);
         gpibean.setAct_id(780);
         gpibean.setP1(bsb.getUserid());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("同意");
         gpibean.setAct_id(1356);
         gpibean.setP1(id);
         gpibean.setP2(type);
         gpibean.setP3(9);
         gpibean.setP4(bsb.getUserid());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "此帖已不存在");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_school_rp_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1359);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("老夫子");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1354);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(type);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     BaiShiBean bean = SchoolLogic.getBaiShiByUser(id, type);
 
     if (bean != null)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("发帖人:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(bean.getName());
       gpibean.setAct_id(780);
       gpibean.setP1(bean.getUserid());
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       if (type == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("=想收他为徒的人=");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("=想拜他为师的人=");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       ArrayList list = SchoolLogic.getTIE_RP_TIE(id, type);
 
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
         gpibean.setAct_id(1359);
         gpibean.setP1(id);
         gpibean.setP2(type);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int pAGE_COUNT = 100;
       int start = pAGE_COUNT * pageid;
 
       int i = start;
       do {
         UserRole bsb = (UserRole)list.get(i);
         String titn = (bsb.getTitleName() != null) && (bsb.getTitleName().equals("")) ? "&lt;" + bsb.getTitleName() + "&gt;" : "";
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bsb.getName() + titn);
         gpibean.setAct_id(780);
         gpibean.setP1(bsb.getUserid());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "此帖已不存在");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_school_update(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     int type = req.getP2();
 
     int qr = req.getP3();
 
     String content = "";
     if ((!req.getP_str1().equals(null)) && (!req.getP_str1().equals(""))) {
       content = req.getP_str1();
     }
     if ((RequestProcess.filter.containKeyword(content)) || (SanGuoUtil.checkFilter(content))) {
       RequestProcess.sendMsgBox(rps, "输入内容不合法，请重新输入");
       return 1;
     }
     boolean flag = true;
 
     gpPack.setPage_id(1357);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("老夫子");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1334);
 
     gpPack.setRtn_p1(0);
     if (type == 0)
       gpPack.setRtn_p1(2);
     else if (type == 1) {
       gpPack.setRtn_p1(3);
     }
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     BaiShiBean bean = SchoolLogic.getBaiShiByUser(ses.getRoleid(), type);
     int r = 0;
     if (bean != null)
     {
       if (qr == 9)
       {
         if ((content == null) || (content.trim().equals("")))
         {
           r = -1;
         } else if (content.trim().length() > 20) {
           r = -2;
         }
         else
         {
           r = SchoolLogic.do_Update_BST(ses.getRoleid(), content, type);
 
           if (r > 0) {
             req.setP1(ses.getRoleid());
             req.setP2(type);
             req.setP3(0);
             req.setP_str1("");
             return 2;
           }
 
         }
 
       }
 
     }
 
     if (qr == 9)
     {
       switch (r)
       {
       case -1:
         flag = false;
         RequestProcess.sendMsgBox(rps, "输入内容不合法");
         break;
       case -2:
         flag = false;
         RequestProcess.sendMsgBox(rps, "您输入的内容超过20字");
         break;
       case -9:
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
       }
 
     }
 
     if (type == 0)
     {
       gpPack.setTitle("老夫子>拜师");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("拜师公告");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       gpPack.setTitle("老夫子>收徒");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("收徒公告");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
     gpibean.setContent("");
     gpibean.setP1(50);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("发布");
     gpibean.setAct_id(1357);
     gpibean.setP2(type);
     gpibean.setP3(9);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_school_del(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     int type = req.getP2();
 
     int qr = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(1358);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("老夫子");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     BaiShiBean bean = SchoolLogic.getBaiShiByUser(id, type);
     int r = 0;
     if ((bean != null) && (id == ses.getRoleid()))
     {
       if (qr == 9)
       {
         r = SchoolLogic.del_TIE(ses.getRoleid(), type);
       }
 
     }
 
     if ((bean != null) && (id == ses.getRoleid()))
     {
       if (qr == 9)
       {
         if (r == 1)
         {
           if (type == 0)
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "拜师帖已删除");
           }
           else
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "招徒帖已删除");
           }
           if (type == 0)
             req.setP1(2);
           else if (type == 1) {
             req.setP1(3);
           }
           send_school_index(req, rps, ses);
           return 2;
         }
 
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙请稍后再试");
       }
       else
       {
         String str = "";
         if (type == 0)
         {
           str = "确定要删除您的拜师帖吗?";
         }
         else
         {
           str = "确定要删除您的招徒帖吗?";
         }
         flag = false;
         RequestProcess.sendMsgBox_Sel(rps, str, "确认", 1358, id, type, 9, 0, 0);
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "所选内容不存在");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_school_d_bs(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int id = req.getP1();
     int check_code = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(1360);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int r = 0;
 
     if (id > 0)
     {
       BaiShiBean bsb = SchoolLogic.getBaiShiByUser(id, 1);
 
       UserHeadInfo.cleearInfo(ses.getRoleid());
 
       if ((bsb == null) || (check_code != ses.getRoleid() - id + 255)) {
         r = -6;
       } else if (User.getLvl(ses.getSid()) < 50) {
         UserRole t_user = User.loadUserRole(id);
         if ((t_user != null) && (t_user.getLvl() > User.getLvl(ses.getSid())))
         {
           if (SchoolLogic.getUserTeacher(ses.getRoleid()) == 0)
           {
             if (!SanGuoLogic.isMyMate(ses.getRoleid(), id))
             {
               if (User.getRoleSpouse(ses.getSid()) != id)
               {
                 if (!SanGuoUtil.bsList.contains(Integer.valueOf(ses.getRoleid()))) {
                   r = SchoolLogic.do_bs(ses.getRoleid(), id);
                   SanGuoUtil.bsList.add(Integer.valueOf(ses.getRoleid()));
                 } else {
                   RequestProcess.sendMsgBox(rps, "每天只能拜师一次，请明日再试");
                 }
               }
               else
               {
                 r = -23;
               }
             }
             else
             {
               r = -22;
             }
           }
           else
           {
             r = -1;
           }
 
         }
         else
         {
           r = -21;
         }
       }
       else
       {
         r = -21;
       }
 
     }
 
     switch (r)
     {
     case 1:
       flag = false;
       RequestProcess.sendMsgBox(rps, "恭喜您已成功拜师");
       break;
     case -21:
       flag = false;
       RequestProcess.sendMsgBox(rps, "您的等级过高无法拜师");
       break;
     case -22:
       flag = false;
       RequestProcess.sendMsgBox(rps, "您无法拜自己的兄弟为师,请先解除兄弟关系");
       break;
     case -23:
       flag = false;
       RequestProcess.sendMsgBox(rps, "您无法拜自己的配偶为师,请先解除夫妻关系");
       break;
     case -1:
       flag = false;
       RequestProcess.sendMsgBox(rps, "您已有一位师傅,无法再拜师");
       break;
     case -2:
       flag = false;
       RequestProcess.sendMsgBox(rps, "您无法拜自己的土地为师傅");
       break;
     case -6:
       flag = false;
       RequestProcess.sendMsgBox(rps, "您无法拜此人为师");
       break;
     case -5:
       flag = false;
       RequestProcess.sendMsgBox(rps, "此人今日已收徒,明天才能继续接受拜师");
       break;
     default:
       flag = false;
       RequestProcess.sendMsgBox(rps, "您无法拜此人为师");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_school_st_jj(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int id = req.getP1();
     String userName = RoleLogic.getRoleName(id);
     UserHeadInfo.cleearInfo(ses.getRoleid());
     RequestProcess.sendMsgBox(rps, "您成功拒绝了" + userName + "的收徒邀请");
     return 1;
   }
 
   public static int send_school_jcgx(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
 
     int uid = req.getP2();
 
     int qr = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(1036);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("老夫子");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(780);
 
     gpPack.setRtn_p1(uid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int r = 0;
 
     if (type == 1)
     {
       if (uid != SchoolLogic.getUserTeacher(ses.getRoleid()))
       {
         r = -77;
       }
 
     }
     else if (ses.getRoleid() != SchoolLogic.getUserTeacher(uid))
     {
       r = -77;
     }
 
     if (qr == 9)
     {
       if (type == 1)
       {
         r = SchoolLogic.do_jcgx_T(ses.getRoleid(), uid, type);
       }
       else
       {
         r = SchoolLogic.do_jcgx_T(uid, ses.getRoleid(), type);
       }
     }
     if (r != -77)
     {
       if (qr == 9)
       {
         if (r == 1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您已成功与" + RoleLogic.getRoleName(uid) + "解除师徒关系.");
           req.setP1(uid);
           req.setP2(0);
           RequestProcess.other_user_info(req, rps, ses);
           return 1;
         }
 
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙请稍后再试");
       }
       else
       {
         if (type == 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("如果您觉得师傅不尽职可以解除师徒关系。");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您确定要解除师徒关系吗?");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("解除师徒关系后您将无法再享受到徒弟升级的奖励.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您确定要解除师徒关系吗?");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("解除");
         gpibean.setAct_id(1036);
         gpibean.setP1(type);
         gpibean.setP2(uid);
         gpibean.setP3(9);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("算了");
         gpibean.setAct_id(780);
         gpibean.setP1(uid);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "你们已经解除师徒关系");
       req.setP1(uid);
       RequestProcess.other_user_info(req, rps, ses);
       return 1;
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_fight_helper_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if (SanGuoUtil.getAppname().equals("sky")) {
       return 1;
     }
 
     int viplvl = VipLogic.getRoleVipLvlByRoleid(ses.getRoleid());
     int type = req.getP1();
 
     UserRole ur = null;
     try {
       ur = User.getUserManagerCache(ses.getSid()).getUserRole();
     } catch (Exception e) {
       RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试.");
       return 1;
     }
     long time = (System.currentTimeMillis() - ses.getLastLogon()) / 60000L;
     time += ur.getDay_last_act_time();
 
     if ((type == 1) && (viplvl < 3) && (time > 29L) && (User.getHyd(ses.getSid()) > 99) && 
       (FightHelperLogic.selectFightTry(ses.getRoleid()) == null)) {
       FightHelperLogic.insertFightTry(ses.getRoleid());
       RequestProcess.sendMsgBox(rps, "恭喜您领取10倍战斗试用机会一次");
     }
 
     FightHelperLogsBean logbean = FightHelperLogic.selectFightLogs(ses.getRoleid(), SanGuoUtil.DAY_OF_MONTH);
 
     ArrayList dropList = FightHelperLogic.selectFightDrop(ses.getRoleid());
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(6632);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("战斗助手");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1331);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (viplvl < 3) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("您目前在线时长: " + time / 60L + "小时" + time % 60L + "分钟");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("活跃度: " + User.getHyd(ses.getSid()));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("今日试用机会 ");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       if (FightHelperLogic.selectFightTry(ses.getRoleid()) != null) {
         gpibean.setType(15);
         gpibean.setContent("已领取");
       } else if ((User.getLvl(ses.getSid()) > 49) && (time > 29L) && (User.getHyd(ses.getSid()) > 99)) {
         gpibean.setType(57);
         gpibean.setContent("领取");
         gpibean.setAct_id(6632);
         gpibean.setP1(1);
       } else {
         gpibean.setType(57);
         gpibean.setContent("刷新");
         gpibean.setAct_id(6632);
         gpibean.setP1(0);
       }
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("今日战斗次数" + (logbean == null ? 0 : logbean.getFight_count()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("战斗助手说明");
     gpibean.setAct_id(6633);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (dropList != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("本日掉落");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       for (int i = dropList.size() - 1; i >= 0; i--) {
         FightHelperDropBean drop = (FightHelperDropBean)dropList.get(i);
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent(drop.getDescr());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_fight_helper_text(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(6633);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("战斗助手说明");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(6632);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("功能只对耗费体力值,并且敌人与玩家等级差在十级以内的的战斗生效");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.vip3以上玩家可享受耗费体力值战斗,一次战斗产生多次战斗经验与掉落(扣除对应次数体力)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.非vip3以上玩家,满足条件:等级大于49级,活跃度100,在线半小时,可在方丈处领取一次单次战斗十次战斗经验与掉落试用，领取后下次战斗生效(每日领取一次,扣除10点体力，当日有效)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("(注:任务，副本，活动不享受刷体助手加成，体力值开关没有打开或没有体力值不生效)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("每个仙宠每日战斗助手最多生效500次");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("每次战斗后会扣除随身携带药品补充血量(百分比药物不支持),药品不足则停止计算战斗结果");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("请确认负重，以防超重导致掉落物品无法获取");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("vip对应效果");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("vip3:1次战斗=5次结果");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("vip4:1次战斗=10次结果");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("vip5:1次战斗=20次结果");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("vip6:1次战斗=40次结果");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("vip7:1次战斗=60次结果");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("vip8:1次战斗=80次结果");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestPlaza
 * JD-Core Version:    0.6.2
 */