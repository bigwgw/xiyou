 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.Constant;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.CortegeCimelia;
 import com.game.xiyou.bean.GoodsTradeAttachment;
 import com.game.xiyou.bean.GoodsTradeBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.NpcSort;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.TalentBean;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.db.ArmingDAO;
 import com.game.xiyou.db.BankDAO;
 import com.game.xiyou.db.GoodsTradeDAO;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.CortegeArmingLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.GoodsTradeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.InnLogic;
 import com.game.xiyou.logic.LockLogic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.UserHeadInfo;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.List;
 import java.util.Map;
 
 public class RequestTrade
 {
   public static int send_trade_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(4509);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("物品交换");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((User.getLvl(ses.getSid()) < 35) && (User.getRoleType(ses.getSid()) < 10))
     {
       VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
       if ((vip == null) || (vip.getLevel() < 1))
       {
         RequestProcess.sendMsgBox(rps, "您未到达35级,不能发起交换,您如果成为vip1将不需要到35级就能发起交换");
         return 1;
       }
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("发起交换");
     gpibean.setAct_id(4510);
     gpibean.setP2(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("刷新");
     gpibean.setAct_id(4509);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("我发起的交换:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList list = GoodsTradeLogic.getProposeTrade(ses.getRoleid());
     for (int i = 0; (i < list.size()) && (i < 40); i++) {
       GoodsTradeBean bean = (GoodsTradeBean)list.get(i);
       if (bean.getState() == 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(i + 1 + "." + "您申请与" + TempLogic.getUserName(Integer.valueOf(bean.getBuy_roleid()).intValue()) + 
           "交换" + (bean.getSell_thing_num() > 0 ? bean.getSell_thing_num() + "个" : "") + (
           bean.getSell_thing_type() == 3 ? "仙宠:" + bean.getSell_thing_name() : bean.getSell_thing_name()) + (
           bean.getSell_silver() > 0 ? ",补银" + bean.getSell_silver() + "两" : ""));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("撤销交换");
         gpibean.setAct_id(4517);
         gpibean.setP1(bean.getId());
         gpibean.setP2(10);
         gpibean.setP3(ses.getRoleid());
         gpibean.setP4(Integer.parseInt(bean.getBuy_roleid()));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (bean.getState() == 1) {
         String str = "";
         String str1 = "";
         if (bean.getSell_silver() > 0) {
           str = ",补银" + bean.getSell_silver() + "两";
         }
         if (bean.getBuy_silver() > 0) {
           str1 = ",补银" + bean.getBuy_silver() + "两";
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(i + 1 + "." + "您申请交换" + (
           bean.getSell_thing_num() > 0 ? bean.getSell_thing_num() + "个" : "") + (
           bean.getSell_thing_type() == 3 ? "仙宠:" + bean.getSell_thing_name() : bean.getSell_thing_name()) + 
           str + 
           ",玩家" + TempLogic.getUserName(Integer.parseInt(bean.getBuy_roleid())) + "与您交换" + (
           bean.getBuy_thing_num() > 0 ? bean.getBuy_thing_num() + "个" : "") + (
           bean.getBuy_thing_type() == 3 ? "仙宠:" + bean.getBuy_thing_name() : bean.getBuy_thing_name()) + 
           str1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("查看详细:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getBuy_thing_type() == 3 ? "仙宠:" + bean.getBuy_thing_name() : bean.getBuy_thing_name());
 
         if (bean.getBuy_thing_type() == 1) {
           gpibean.setAct_id(4526);
           gpibean.setP1(bean.getBuy_thing_id());
           gpibean.setP2(5);
         }
         if (bean.getBuy_thing_type() == 2) {
           gpibean.setAct_id(4528);
           gpibean.setP1(bean.getBuy_thing_id());
           gpibean.setP2(5);
         }
         if (bean.getBuy_thing_type() == 3) {
           gpibean.setAct_id(4532);
           gpibean.setP1(bean.getBuy_thing_id());
           gpibean.setP3(5);
         }
         if (bean.getBuy_thing_type() == 5) {
           gpibean.setAct_id(4530);
           gpibean.setP1(bean.getBuy_thing_id());
           gpibean.setP2(5);
         }
 
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确定交换");
         gpibean.setAct_id(4521);
         gpibean.setP1(bean.getId());
         gpibean.setP2(2);
         gpibean.setP4(bean.getBuy_silver());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("撤销交换");
         gpibean.setAct_id(4517);
         gpibean.setP1(bean.getId());
         gpibean.setP2(11);
         gpibean.setP3(ses.getRoleid());
         gpibean.setP4(Integer.parseInt(bean.getBuy_roleid()));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if (bean.getState() == 2) {
         String str = "";
         String str1 = "";
         if (bean.getSell_silver() > 0) {
           str = ",补银" + bean.getSell_silver() + "两";
         }
         if (bean.getBuy_silver() > 0) {
           str1 = ",补银" + bean.getBuy_silver() + "两";
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(i + 1 + "." + "您申请交换" + (
           bean.getSell_thing_num() > 0 ? bean.getSell_thing_num() + "个" : "") + (
           bean.getSell_thing_type() == 3 ? "仙宠:" + bean.getSell_thing_name() : bean.getSell_thing_name()) + 
           str + 
           ",玩家" + TempLogic.getUserName(Integer.parseInt(bean.getBuy_roleid())) + "与您交换" + (
           bean.getBuy_thing_num() > 0 ? bean.getBuy_thing_num() + "个" : "") + (
           bean.getBuy_thing_type() == 3 ? "仙宠:" + bean.getBuy_thing_name() : bean.getBuy_thing_name()) + 
           str1 + 
           ",等待系统确认");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       bean.getState();
 
       bean.getState();
 
       if (bean.getState() == 12)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(i + 1 + "." + "您申请与" + TempLogic.getUserName(Integer.parseInt(bean.getBuy_roleid())) + 
           "交换" + (bean.getSell_thing_num() > 0 ? bean.getSell_thing_num() + "个" : "") + (
           bean.getSell_thing_type() == 3 ? "仙宠:" + bean.getSell_thing_name() : bean.getSell_thing_name()) + (
           bean.getSell_silver() > 0 ? ",补银" + bean.getSell_silver() + "两" : "") + 
           "对方已经撤销交换");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("撤销交换");
         gpibean.setAct_id(4517);
         gpibean.setP1(bean.getId());
         gpibean.setP2(10);
         gpibean.setP3(ses.getRoleid());
         gpibean.setP4(Integer.parseInt(bean.getBuy_roleid()));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (bean.getState() == 13)
       {
         String str = "";
         String str1 = "";
         if (bean.getSell_silver() > 0) {
           str = ",补银" + bean.getSell_silver() + "两";
         }
         if (bean.getBuy_silver() > 0) {
           str1 = ",补银" + bean.getBuy_silver() + "两";
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(i + 1 + "." + "您申请交换" + (
           bean.getSell_thing_num() > 0 ? bean.getSell_thing_num() + "个" : "") + (
           bean.getSell_thing_type() == 3 ? "仙宠:" + bean.getSell_thing_name() : bean.getSell_thing_name()) + 
           str + 
           ",玩家" + TempLogic.getUserName(Integer.parseInt(bean.getBuy_roleid())) + "与您交换" + (
           bean.getBuy_thing_num() > 0 ? bean.getBuy_thing_num() + "个" : "") + (
           bean.getBuy_thing_type() == 3 ? "仙宠:" + bean.getBuy_thing_name() : bean.getBuy_thing_name()) + 
           str1 + 
           "对方已经撤销交换");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("撤销交换");
         gpibean.setAct_id(4517);
         gpibean.setP1(bean.getId());
         gpibean.setP2(11);
         gpibean.setP3(ses.getRoleid());
         gpibean.setP4(Integer.parseInt(bean.getBuy_roleid()));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("我接收的交换:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList list1 = GoodsTradeLogic.getReceivetrade(ses.getRoleid());
 
     for (int i = 0; (i < list1.size()) && (i < 40); i++) {
       GoodsTradeBean bean = (GoodsTradeBean)list1.get(i);
 
       if (bean.getState() == 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(i + 1 + "." + TempLogic.getUserName(Integer.parseInt(bean.getSell_roleid())) + "与您交换" + (
           bean.getSell_thing_num() > 0 ? bean.getSell_thing_num() + "个" : "") + (
           bean.getSell_thing_type() == 3 ? "仙宠:" + bean.getSell_thing_name() : bean.getSell_thing_name()) + (
           bean.getSell_silver() > 0 ? ",补银" + bean.getSell_silver() + "两" : ""));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("查看");
         gpibean.setAct_id(4520);
         gpibean.setP1(bean.getId());
         gpibean.setP2(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
 
         gpibean.setContent("拒绝交换");
         gpibean.setAct_id(4517);
         gpibean.setP1(bean.getId());
         gpibean.setP2(12);
         gpibean.setP3(ses.getRoleid());
         gpibean.setP4(Integer.parseInt(bean.getSell_roleid()));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if (bean.getState() == 1) {
         String str = "";
         String str1 = "";
         if (bean.getSell_silver() > 0) {
           str = ",补银" + bean.getSell_silver() + "两";
         }
         if (bean.getBuy_silver() > 0) {
           str1 = ",补银" + bean.getBuy_silver() + "两";
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(i + 1 + "." + TempLogic.getUserName(Integer.parseInt(bean.getSell_roleid())) + "申请与您交换" + (
           bean.getSell_thing_num() > 0 ? bean.getSell_thing_num() + "个" : "") + (
           bean.getSell_thing_type() == 3 ? "仙宠:" + bean.getSell_thing_name() : bean.getSell_thing_name()) + 
           str + 
           "," + "我交换" + (
           bean.getBuy_thing_num() > 0 ? bean.getBuy_thing_num() + "个" : "") + (
           bean.getBuy_thing_type() == 3 ? "仙宠:" + bean.getBuy_thing_name() : bean.getBuy_thing_name()) + 
           str1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("撤销交换");
         gpibean.setAct_id(4517);
         gpibean.setP1(bean.getId());
         gpibean.setP2(13);
         gpibean.setP3(ses.getRoleid());
         gpibean.setP4(Integer.parseInt(bean.getSell_roleid()));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (bean.getState() == 2) {
         String str = "";
         String str1 = "";
         if (bean.getSell_silver() > 0) {
           str = ",补银" + bean.getSell_silver() + "两";
         }
         if (bean.getBuy_silver() > 0) {
           str1 = ",补银" + bean.getBuy_silver() + "两";
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(i + 1 + "." + TempLogic.getUserName(Integer.parseInt(bean.getSell_roleid())) + "用" + (
           bean.getSell_thing_num() > 0 ? bean.getSell_thing_num() + "个" : "") + (
           bean.getSell_thing_type() == 3 ? "仙宠:" + bean.getSell_thing_name() : bean.getSell_thing_name()) + 
           str + 
           "," + "申请与您交换" + (
           bean.getBuy_thing_num() > 0 ? bean.getBuy_thing_num() + "个" : "") + (
           bean.getBuy_thing_type() == 3 ? "仙宠:" + bean.getBuy_thing_name() : bean.getBuy_thing_name()) + 
           str1 + 
           ",等待系统确认");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       bean.getState();
 
       if (bean.getState() == 11)
       {
         String str = "";
         String str1 = "";
         if (bean.getSell_silver() > 0) {
           str = ",补银" + bean.getSell_silver() + "两";
         }
         if (bean.getBuy_silver() > 0) {
           str1 = ",补银" + bean.getBuy_silver() + "两";
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(i + 1 + "." + TempLogic.getUserName(Integer.parseInt(bean.getSell_roleid())) + "申请与您交换" + (
           bean.getSell_thing_num() > 0 ? bean.getSell_thing_num() + "个" : "") + (
           bean.getSell_thing_type() == 3 ? "仙宠:" + bean.getSell_thing_name() : bean.getSell_thing_name()) + 
           str + 
           "," + "我交换" + (
           bean.getBuy_thing_num() > 0 ? bean.getBuy_thing_num() + "个" : "") + (
           bean.getBuy_thing_type() == 3 ? "仙宠:" + bean.getBuy_thing_name() : bean.getBuy_thing_name()) + 
           str1 + 
           "对方已经撤销交换");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("撤销交换");
         gpibean.setAct_id(4517);
         gpibean.setP1(bean.getId());
         gpibean.setP2(13);
         gpibean.setP3(ses.getRoleid());
         gpibean.setP4(Integer.parseInt(bean.getSell_roleid()));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       bean.getState();
 
       bean.getState();
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("交换历史");
     gpibean.setAct_id(4518);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_sell_select_goods(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int buy_roleid = req.getP1();
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(4510);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("物品交换");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(4509);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     String name = "";
     try {
       name = TempLogic.getUserName(buy_roleid);
     } catch (Exception localException) {
     }
     if (name.equals("西游新手")) {
       RequestProcess.sendMsgBox(rps, "对方还没起名，您不能发起交换");
       return 1;
     }
 
     VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
 
     if ((User.getLvl(ses.getSid()) < 35) && (User.getRoleType(ses.getSid()) < 10))
     {
       if ((vip == null) || (vip.getLevel() < 1))
       {
         RequestProcess.sendMsgBox(rps, "您未到达35级,不能发起交换");
         return 1;
       }
     }
 
     GoodsTradeAttachment bean = (GoodsTradeAttachment)ses.getAttribute("tradeinfo" + ses.getRoleid());
 
     if ((type == 1) && (bean != null)) {
       ses.removeAttribute("tradeinfo" + ses.getRoleid());
       bean = (GoodsTradeAttachment)ses.getAttribute("tradeinfo" + ses.getRoleid());
     }
 
     if ((type == 2) && (buy_roleid > 0)) {
       ses.removeAttribute("tradeinfo" + ses.getRoleid());
       GoodsTradeAttachment GTAttachment = new GoodsTradeAttachment();
       GTAttachment.setRoleid(String.valueOf(buy_roleid));
       ses.setAttribute("tradeinfo" + ses.getRoleid(), GTAttachment);
       bean = (GoodsTradeAttachment)ses.getAttribute("tradeinfo" + ses.getRoleid());
       gpPack.setRtn_act_id(780);
 
       gpPack.setRtn_p1(buy_roleid);
     }
 
     if ((bean != null) && (bean.getThingid() > 0))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(bean.getThingname() + "(" + bean.getThingnum() + ")");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("删除");
       gpibean.setAct_id(4515);
 
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("选择交换物品");
       gpibean.setAct_id(4511);
 
       gpibean.setP3(4510);
       gpibean.setP4(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("补物品差价:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if ((bean != null) && (bean.getMoney() > 0)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent(bean.getMoney());
       gpibean.setP1(8);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("0");
       gpibean.setP1(6);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("两");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("指定人ID:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if ((bean != null) && (bean.getRoleid() != null) && (bean.getRoleid().length() > 0)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent(bean.getRoleid());
       gpibean.setP1(9);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(9);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("注:物品差价是低价物品和高价物品交换时补给高价物品拥有者的价格差额.如:A发起物品价值1000银两,B交换物品价值500银两,则B需要补给A,500银两差价");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("确定交换");
     gpibean.setAct_id(4516);
     if (type > 0) {
       gpibean.setP1(type);
     }
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_trade_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int buy_roleid = 0;
     String content = "";
     int sell_silver = 0;
     boolean existUser = false;
     try
     {
       buy_roleid = Integer.parseInt(req.getP_str2());
       if (User.loadUserRole(buy_roleid) != null) {
         existUser = true;
       }
 
     }
     catch (NumberFormatException e)
     {
       RequestProcess.sendMsgBox(rps, "请正确输入用户id");
       return 1;
     }
     try {
       sell_silver = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
     if ((SanGuoUtil.MONEY_CONTROL) && (sell_silver > 0) && 
       (BankDAO.getUserTodayUseSilver(ses.getRoleid()) > Constant.getsilverlimit(ses.getRoleid()))) {
       RequestProcess.sendMsgBox(rps, "您今天的银两操作量已达到上限，无法再进行该操作.");
       return 1;
     }
 
     content = req.getP_str3();
 
     int rtn = req.getP1();
 
     gpPack.setPage_id(4516);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("确定交换");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (existUser) {
       if ((!RoleLogic.isMyBlackList(buy_roleid, ses.getRoleid())) && (!RoleLogic.isMyBlackList(ses.getRoleid(), buy_roleid))) {
         if (sell_silver < 1000000) {
           UserManager cache = User.getUserManagerCache(ses.getSid());
           if ((cache != null) && (System.currentTimeMillis() - cache.getLastsendmailtime() > 15000L)) {
             if (cache != null) {
               cache.setLastsendmailtime(System.currentTimeMillis());
             }
             GoodsTradeAttachment bean = (GoodsTradeAttachment)ses.getAttribute("tradeinfo" + ses.getRoleid());
 
             if (bean != null) {
               String str = "";
               bean.setContent(content);
               bean.setRoleid(buy_roleid);
               bean.setMoney(sell_silver);
               if ((bean.getThingid() > 0) && (bean.getThingnum() > 0)) {
                 if (TempLogic.getUserSpace(ses.getSid()) >= 0) {
                   if ((User.loadUserRole(buy_roleid).getLvl() >= 35) || (User.loadUserRole(buy_roleid).getRoletype() > 10)) {
                     long lastacttime = 0L;
                     try {
                       lastacttime = ((Long)ses.getAttribute("addStallGoods")).longValue();
                     } catch (Exception localException1) {
                     }
                     long lastinntime = 0L;
                     try {
                       lastinntime = ((Long)ses.getAttribute("inntimestamp")).longValue();
                     } catch (Exception localException2) {
                     }
                     if ((System.currentTimeMillis() - lastacttime < 15000L) || (System.currentTimeMillis() - lastinntime < 15000L)) {
                       RequestProcess.sendMsgBox(rps, "操作太快,请稍后再试.");
                       return 1;
                     }
                     ses.setAttribute("inntimestamp", Long.valueOf(System.currentTimeMillis()));
                     ses.setAttribute("addStallGoods", Long.valueOf(System.currentTimeMillis()));
 
                     str = GoodsTradeLogic.trade_do(ses.getRoleid(), bean.getThingid(), bean.getThingtype(), bean.getThingname(), bean.getThingnum(), sell_silver, content, buy_roleid);
                     RequestProcess.sendMsgBox(rps, str);
                     bean.setThingid(0);
                     bean.setThingname("");
                     bean.setThingnum(0);
                     bean.setThingtype(0);
                     req.setP1(rtn);
                     send_trade_info(req, rps, ses);
                   } else {
                     RequestProcess.sendMsgBox(rps, "对方未到35级不能于之交换");
                   }
                 }
                 else {
                   str = "您的负重以超过最大负重";
                   RequestProcess.sendMsgBox(rps, str);
                 }
               }
               else RequestProcess.sendMsgBox(rps, "请添加交换物品");
 
               return 1;
             }
             send_trade_info(req, rps, ses);
             RequestProcess.sendMsgBox(rps, "请添加交换物品");
             return 1;
           }
 
           RequestProcess.sendMsgBox(rps, "请不要太过频繁发送交换");
           return 1;
         }
 
         RequestProcess.sendMsgBox(rps, "超多最大银两范围,重新输入");
         return 1;
       }
 
       RequestProcess.sendMsgBox(rps, "您无法给对方发交换");
       return 1;
     }
 
     RequestProcess.sendMsgBox(rps, "收件人不存在");
     return 1;
   }
 
   public static int send_buy_select_goods(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int tradeid = req.getP1();
 
     int clearCache = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(4520);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("物品交换");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(4509);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     GoodsTradeBean bean = null;
 
     if (clearCache == 1) {
       ses.removeAttribute("tradeinfo" + ses.getRoleid());
     }
     if (tradeid > 0) {
       bean = GoodsTradeLogic.gettradeinfo(tradeid);
     } else {
       GoodsTradeAttachment gt_attachment = (GoodsTradeAttachment)ses.getAttribute("tradeinfo" + ses.getRoleid());
       if ((gt_attachment != null) && (gt_attachment.getId() > 0)) {
         bean = GoodsTradeLogic.gettradeinfo(gt_attachment.getId());
       }
 
     }
 
     if (bean != null) {
       if (bean.getState() == 0) {
         int sell_roleid = Integer.parseInt(bean.getSell_roleid());
         int buy_roleid = Integer.parseInt(bean.getBuy_roleid());
         if (ses.getRoleid() == sell_roleid)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(TempLogic.getUserName(buy_roleid) + "申请和您交换物品");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("1." + (
             bean.getBuy_thing_type() == 3 ? "仙宠:" + bean.getBuy_thing_name() : bean.getBuy_thing_name()) + (
             bean.getBuy_thing_num() > 0 ? "(" + bean.getBuy_thing_num() + "个)" : ""));
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           int i = 1;
           if (bean.getBuy_silver() > 0) {
             i++;
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(i + "." + bean.getBuy_silver() + "银两");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您申请与" + TempLogic.getUserName(buy_roleid) + "交换物品的详细");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("1." + (
             bean.getSell_thing_type() == 3 ? "仙宠:" + bean.getSell_thing_name() : bean.getSell_thing_name()) + (
             bean.getSell_thing_num() > 0 ? "(" + bean.getSell_thing_num() + "个)" : ""));
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if (bean.getSell_silver() > 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("1." + bean.getSell_silver() + "银两");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           if (bean.getSell_content().length() > 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("备注:" + bean.getSell_content());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("同意交换");
           gpibean.setAct_id(4521);
           gpibean.setP1(tradeid);
           gpibean.setP2(2);
           gpibean.setP4(bean.getBuy_silver());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         if (ses.getRoleid() == buy_roleid)
         {
           if (bean != null) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(TempLogic.getUserName(sell_roleid) + "申请和您交换" + (bean.getSell_thing_type() == 3 ? "仙宠:" + bean.getSell_thing_name() : new StringBuilder("物品").append(bean.getSell_thing_name()).toString()) + (
               bean.getSell_thing_num() > 0 ? "(" + bean.getSell_thing_num() + "个)" : "") + (bean.getSell_silver() > 0 ? "补银" + bean.getSell_silver() + "两" : ""));
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent("1." + (
               bean.getSell_thing_type() == 3 ? "仙宠:" + bean.getSell_thing_name() : bean.getSell_thing_name()) + (
               bean.getSell_thing_num() > 0 ? "(" + bean.getSell_thing_num() + "个)" : ""));
 
             if (bean.getSell_thing_type() == 1) {
               gpibean.setAct_id(4526);
               gpibean.setP1(bean.getSell_thing_id());
               gpibean.setP2(3);
               gpibean.setP4(tradeid);
             }
             if (bean.getSell_thing_type() == 2) {
               gpibean.setAct_id(4528);
               gpibean.setP1(bean.getSell_thing_id());
               gpibean.setP2(3);
               gpibean.setP4(tradeid);
             }
             if (bean.getSell_thing_type() == 3) {
               gpibean.setAct_id(4532);
               gpibean.setP1(bean.getSell_thing_id());
               gpibean.setP3(3);
               gpibean.setP4(tradeid);
             }
             if (bean.getSell_thing_type() == 5) {
               gpibean.setAct_id(4530);
               gpibean.setP1(bean.getSell_thing_id());
               gpibean.setP2(3);
               gpibean.setP4(tradeid);
             }
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             int i = 1;
             if (bean.getSell_silver() > 0) {
               i++;
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent(i + "." + bean.getSell_silver() + "银两");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
 
             if (bean.getBuy_thing_id() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("与" + TempLogic.getUserName(Integer.parseInt(bean.getSell_roleid())) + "交换的物品:");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("1." + (
                 bean.getBuy_thing_type() == 3 ? "仙宠:" + bean.getBuy_thing_name() : bean.getBuy_thing_name()) + (
                 bean.getBuy_thing_num() > 0 ? "(" + bean.getBuy_thing_num() + "个" : ""));
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               if (bean.getBuy_silver() > 0) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("2." + bean.getBuy_silver() + "银两");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
             }
             else {
               GoodsTradeAttachment Bean1 = (GoodsTradeAttachment)ses.getAttribute("tradeinfo" + ses.getRoleid());
 
               if ((Bean1 != null) && (Bean1.getThingid() > 0))
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent(Bean1.getThingname() + "(" + Bean1.getThingnum() + ")");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("删除");
                 gpibean.setAct_id(4515);
                 gpibean.setP2(tradeid);
                 gpibean.setP3(4520);
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
               else {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("请选择与" + TempLogic.getUserName(Integer.parseInt(bean.getSell_roleid())) + "交换的物品");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("选择");
                 gpibean.setAct_id(4511);
                 gpibean.setP2(tradeid);
                 gpibean.setP3(4520);
                 gpibean.setP4(1);
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("补物品差价:");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(35);
               if ((Bean1 != null) && (Bean1.getMoney() > 0))
                 gpibean.setContent(String.valueOf(Bean1.getMoney()));
               else {
                 gpibean.setContent("");
               }
               gpibean.setP1(6);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("银两");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("注:物品差价是低价物品和高价物品交换时补给高价物品拥有者的价格差额.如:A发起物品价值1000银两,B交换物品价值500银两，则B需要补给A,500银两差价");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("同意交换");
             gpibean.setAct_id(4521);
             gpibean.setP1(tradeid);
             gpibean.setP2(1);
             gpibean.setP4(bean.getBuy_silver());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("取消");
             gpibean.setAct_id(4517);
             gpibean.setP1(tradeid);
             gpibean.setP2(12);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
         }
 
       }
       else
       {
         send_trade_info(req, rps, ses);
         return 1;
       }
     } else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "无此次交换");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_trade_selectgoods(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     int touser = 0;
     int tradeid = req.getP2();
     int frompage = req.getP3();
     int type = req.getP4();
     int money = 0;
     String content = "";
 
     gpPack.setPage_id(4511);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("药品");
 
     gpPack.setPage_tab(1);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(frompage);
     gpPack.setRtn_p1(tradeid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((frompage == 4520) && (type == 1))
     {
       try {
         if (req.getP_str1().length() > 0)
           money = Integer.parseInt(req.getP_str1());
       }
       catch (Exception e) {
         RequestProcess.sendMsgBox(rps, "您输入的银两不符合规则");
         return 1;
       }
 
       GoodsTradeAttachment Bean = (GoodsTradeAttachment)ses.getAttribute("tradeinfo" + ses.getRoleid());
 
       if (Bean == null) {
         GoodsTradeAttachment GtBean = new GoodsTradeAttachment();
         GtBean.setId(tradeid);
         GtBean.setMoney(money);
         ses.setAttribute("tradeinfo" + ses.getRoleid(), GtBean);
       } else {
         Bean.setId(tradeid);
         Bean.setMoney(money);
       }
       gpPack.setRtn_act_id(4520);
       gpPack.setRtn_p1(tradeid);
     }
     else if ((frompage == 4510) && (type == 1)) {
       if ((!req.getP_str3().equals("")) || (!req.getP_str3().equals(null))) {
         content = req.getP_str3();
       }
 
       String user = "";
 
       if (touser == 0) {
         if ((!req.getP_str2().equals("")) || (!req.getP_str2().equals(null)))
           user = req.getP_str2();
       }
       else {
         user = String.valueOf(touser);
       }
       try
       {
         if (req.getP_str1().length() > 0)
           money = Integer.parseInt(req.getP_str1());
       }
       catch (Exception e) {
         RequestProcess.sendMsgBox(rps, "您输入的银两不符合规则");
         return 1;
       }
 
       GoodsTradeAttachment Bean = (GoodsTradeAttachment)ses.getAttribute("tradeinfo" + ses.getRoleid());
 
       if (Bean == null) {
         GoodsTradeAttachment GtBean = new GoodsTradeAttachment();
         GtBean.setMoney(money);
         GtBean.setRoleid(user);
         GtBean.setContent(content);
         ses.setAttribute("tradeinfo" + ses.getRoleid(), GtBean);
       } else {
         Bean.setMoney(money);
         Bean.setRoleid(user);
         Bean.setContent(content);
       }
       gpPack.setRtn_act_id(frompage);
     }
     int stype = req.getP1();
     if ((stype < 1) || (stype > 5)) {
       stype = 1;
     }
     if (stype != 0) {
       gpPack.setPage_tab(stype);
     }
     gpPack.list = RequestTab.add_goods_jiaohuan(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_trade_goods_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int goodsid = req.getP1();
     int type = req.getP2();
     int frompage = req.getP3();
     int tradeid = req.getP4();
     boolean flag = true;
 
     gpPack.setPage_id(4526);
 
     gpPack.setPage_type(1);
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (type == 5) {
       gpPack.setRtn_act_id(4509);
     } else if (type == 4)
     {
       gpPack.setRtn_act_id(4521);
       gpPack.setRtn_p1(4);
       gpPack.setRtn_p2(tradeid);
     } else if (type == 3) {
       gpPack.setRtn_act_id(4520);
       gpPack.setRtn_p1(tradeid);
     } else if (type == 2) {
       gpPack.setRtn_act_id(4521);
       gpPack.setRtn_p1(3);
       gpPack.setRtn_p2(tradeid);
     } else {
       if (frompage == 4510) {
         gpPack.setRtn_act_id(4511);
         gpPack.setRtn_p3(frompage);
       }
       if (frompage == 4520) {
         gpPack.setRtn_act_id(4511);
         gpPack.setRtn_p2(tradeid);
         gpPack.setRtn_p3(frompage);
       }
 
     }
 
     Goods_Bean mgb = Goods_Logic.getGoodsInfo(goodsid);
     if (mgb != null)
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (mgb.getAdd_mp() > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("法力值:+" + mgb.getAdd_mp());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (mgb.getAdd_mp_rate() > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("法力值:+" + mgb.getAdd_mp_rate());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (mgb.getAdd_hp() > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("气血值:+" + mgb.getAdd_hp());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (mgb.getAdd_hp_rate() > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("气血值:+" + mgb.getAdd_hp_rate());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("介绍:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("   " + mgb.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_trade_addgoods(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int goodsid = req.getP1();
 
     int act = req.getP2();
 
     int type = req.getP3();
 
     int frompage = req.getP4();
 
     int tradeid = req.getP5();
 
     int count = 0;
     try
     {
       count = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
     boolean flag = true;
 
     gpPack.setPage_id(4527);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (type == 4)
     {
       gpPack.setRtn_act_id(4521);
       gpPack.setRtn_p1(4);
       gpPack.setRtn_p2(tradeid);
     }
     else if (type == 2) {
       gpPack.setRtn_act_id(4521);
       gpPack.setRtn_p1(3);
       gpPack.setRtn_p2(tradeid);
     } else {
       if (frompage == 4510) {
         gpPack.setRtn_act_id(4511);
         gpPack.setRtn_p3(frompage);
       }
       if (frompage == 4520) {
         gpPack.setRtn_act_id(4511);
         gpPack.setRtn_p2(tradeid);
         gpPack.setRtn_p3(frompage);
       }
 
     }
 
     MyGoodsBean goods = Goods_Logic.getMyGoods(ses.getRoleid(), goodsid);
 
     if (act != 0) {
       if ((count > 0) && (count < 11)) {
         if ((goods != null) && (GoodsTradeLogic.getJinQuanTypeByThingid(goodsid) > 0) && 
           (count > 1)) {
           RequestProcess.sendMsgBox(rps, "汉风券每次最多允许交易一张");
           return 1;
         }
 
         if ((goods != null) && (goods.getNum() >= count)) {
           GoodsTradeAttachment goodstradeBean = (GoodsTradeAttachment)ses.getAttribute("tradeinfo" + ses.getRoleid());
           if (goodstradeBean != null)
           {
             goodstradeBean.setThingid(goodsid);
             goodstradeBean.setThingname(goods.getName());
             goodstradeBean.setThingnum(count);
             goodstradeBean.setThingtype(1);
             if (frompage == 4520) {
               req.setP1(tradeid);
               send_buy_select_goods(req, rps, ses);
             } else {
               req.setP1(0);
               req.setP2(0);
               send_sell_select_goods(req, rps, ses);
             }
 
             return 1;
           }
           GoodsTradeAttachment bean = new GoodsTradeAttachment();
           bean.setThingid(goodsid);
           bean.setThingname(goods.getName());
           bean.setThingnum(count);
           bean.setThingtype(1);
           ses.setAttribute("tradeinfo" + ses.getRoleid(), bean);
           if (frompage == 4520) {
             req.setP1(tradeid);
             send_buy_select_goods(req, rps, ses);
           } else {
             req.setP1(0);
             req.setP2(0);
             send_sell_select_goods(req, rps, ses);
           }
           return 1;
         }
 
         RequestProcess.sendMsgBox(rps, "您没有该物品或交换的数量超出拥有数量");
         return 1;
       }
 
       RequestProcess.sendMsgBox(rps, "您交换的数量不正确");
       return 1;
     }
 
     if (act == 0) {
       if (goods != null) {
         gpPack.setTitle("添加" + goods.getName());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("物品:" + goods.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("总量:" + goods.getNum());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("交换数量");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(35);
         gpibean.setContent("1");
         gpibean.setP1(3);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("交换数量不超过10");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确定");
         gpibean.setAct_id(4527);
         gpibean.setP1(goodsid);
         gpibean.setP2(2);
         if (frompage == 4520) {
           gpibean.setP4(frompage);
           gpibean.setP5(tradeid);
         }
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "没有该物品");
       }
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_trade_arming_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int aid = req.getP1();
     int type = req.getP2();
     int frompage = req.getP3();
     int tradeid = req.getP4();
     boolean flag = true;
 
     gpPack.setPage_id(4528);
 
     gpPack.setPage_type(1);
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (type == 5) {
       gpPack.setRtn_act_id(4509);
     } else if (type == 3) {
       gpPack.setRtn_act_id(4520);
       gpPack.setRtn_p1(tradeid);
     }
     else if (type == 2) {
       gpPack.setRtn_act_id(4511);
       gpPack.setRtn_p1(2);
       gpPack.setRtn_p2(tradeid);
     }
 
     Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid);
     if (ab != null)
     {
       gpPack.setTitle(ab.getName());
 
       String armingImg = ab.getPic();
       if (armingImg.indexOf("arming/hand/") > -1)
       {
         armingImg = armingImg.replaceAll("arming/hand/", "a_");
         armingImg = armingImg.replaceAll(".jpg", ".sgp");
       }
       else if (armingImg.indexOf(".jpg") > -1)
       {
         armingImg = armingImg.replaceAll(".jpg", ".sgp");
       }
       else
       {
         armingImg = "a_144.sgp";
       }
       gpPack.setImgPath(armingImg);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + ab.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("等级:" + ab.getLevel());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("负重:" + ab.getWeight());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (!ab.getXG().equals("")) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("效果:" + ab.getXG());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (ab.getXq_count() > 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(12);
         gpibean.setContent("注：宝石镶嵌不会出现相同id,请不要购买异常装备,避免蒙受损失。");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (ab.getXq_1() != 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("宝石1id:" + ab.getXq_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (ab.getXq_2() != 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("宝石2id:" + ab.getXq_2());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (ab.getXq_3() != 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("宝石3id:" + ab.getXq_3());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (ab.getXq_count() == 3) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("宝石孔:");
         gpibean.setAct_id(1088);
         gpibean.setP1(aid);
         gpibean.setP2(2);
         gpibean.setP4(tradeid);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("已满");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("剩余宝石孔:");
         gpibean.setAct_id(1088);
         gpibean.setP1(aid);
         gpibean.setP2(2);
         gpibean.setP4(tradeid);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(3 - ab.getXq_count());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("介绍:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("   " + ab.getDesc());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (ab.getType() == 4) {
         String woodName = "无";
         int wood = ab.getWood();
         if (wood == 0)
           woodName = "金";
         else if (wood == 1)
           woodName = "木";
         else if (wood == 2)
           woodName = "土";
         else if (wood == 3)
           woodName = "水";
         else if (wood == 4) {
           woodName = "火";
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("五行:" + woodName);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       String str_need = ab.getNeed(ses.getSid());
       str_need = str_need.replace("<br/>", "");
       if (!str_need.equals("")) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("佩带所需条件:" + str_need);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     } else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有该装备");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_trade_selectarming(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int frompage = req.getP1();
     int tradeid = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(4522);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("装备");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(frompage);
 
     gpPack.setRtn_p1(2);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (frompage == 4520) {
       gpPack.setRtn_p1(tradeid);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("药品");
     gpibean.setAct_id(4511);
     gpibean.setP2(tradeid);
     gpibean.setP3(frompage);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("矿石");
     gpibean.setAct_id(4523);
     gpibean.setP2(tradeid);
     gpibean.setP1(frompage);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("杂物");
     gpibean.setAct_id(4524);
     gpibean.setP1(frompage);
     gpibean.setP2(tradeid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("仙宠");
     gpibean.setAct_id(4525);
     gpibean.setP1(frompage);
     gpibean.setP2(tradeid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     ArrayList list = ArmingLogic.getInnUserArmingList(ses.getRoleid());
 
     int N = 0;
     if (list.size() % 80 > 0)
     {
       N = list.size() / 80;
       N++;
     } else {
       N = list.size() / 80;
     }
 
     int pageid = req.getP5();
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(4522);
       gpibean.setP1(frompage);
       gpibean.setP2(tradeid);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 80;
     int start = pAGE_COUNT * pageid;
 
     if (list.size() == 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有交换装备");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         Arming_Bean bean = (Arming_Bean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setAct_id(4528);
         gpibean.setP1(bean.getId());
         gpibean.setP2(2);
         gpibean.setP3(frompage);
         gpibean.setP4(tradeid);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("     ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("添加");
         gpibean.setAct_id(4529);
         gpibean.setP1(bean.getId());
         gpibean.setP3(frompage);
         gpibean.setP4(tradeid);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_trade_addarming(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int armingid = req.getP1();
 
     int act = req.getP2();
 
     int frompage = req.getP3();
 
     int tradeid = req.getP4();
 
     boolean flag = true;
 
     gpPack.setPage_id(4529);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(4511);
 
     gpPack.setRtn_p1(2);
     gpPack.setRtn_p2(tradeid);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Arming_Bean bean = ArmingLogic.getArmingBeanByID(armingid, ses.getRoleid());
 
     if (act != 0) {
       if (bean == null) {
         RequestProcess.sendMsgBox(rps, "没有该装备");
         return 1;
       }if ((bean.getIs_lock() == 1) || (bean.getBd_arming() == 1)) {
         RequestProcess.sendMsgBox(rps, "此装备不能交换!");
         return 1;
       }if (LockLogic.isLock(ses.getRoleid(), armingid, 2)) {
         RequestProcess.sendMsgBox(rps, "您的装备已经上锁,需解锁以后才可执行此操作");
         return 1;
       }
       GoodsTradeAttachment goodstradeBean = (GoodsTradeAttachment)ses.getAttribute("tradeinfo" + ses.getRoleid());
       if (goodstradeBean != null)
       {
         goodstradeBean.setThingid(armingid);
         goodstradeBean.setThingname(bean.getName());
         goodstradeBean.setThingnum(1);
         goodstradeBean.setThingtype(2);
         if (frompage == 4520) {
           req.setP1(tradeid);
           send_buy_select_goods(req, rps, ses);
         } else {
           req.setP1(0);
           req.setP2(0);
           send_sell_select_goods(req, rps, ses);
         }
 
         return 1;
       }
       GoodsTradeAttachment gtbean = new GoodsTradeAttachment();
       gtbean.setThingid(armingid);
       gtbean.setThingname(bean.getName());
       gtbean.setThingnum(1);
       gtbean.setThingtype(2);
       ses.setAttribute("tradeinfo" + ses.getRoleid(), gtbean);
       if (frompage == 4520) {
         req.setP1(tradeid);
         send_buy_select_goods(req, rps, ses);
       } else {
         req.setP1(0);
         req.setP2(0);
         send_sell_select_goods(req, rps, ses);
       }
       return 1;
     }
 
     if (act == 0) {
       if (bean != null) {
         gpPack.setTitle("添加" + bean.getName());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("物品:" + bean.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("数量:1");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确定");
         gpibean.setAct_id(4529);
         gpibean.setP1(armingid);
         gpibean.setP2(2);
         gpibean.setP3(frompage);
         gpibean.setP4(tradeid);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "没有该装备");
       }
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_trade_selectstone(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int frompage = req.getP1();
     int tradeid = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(4523);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("矿石");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(frompage);
 
     gpPack.setRtn_p1(3);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (frompage == 4520) {
       gpPack.setRtn_p1(tradeid);
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("药品");
     gpibean.setAct_id(4511);
     gpibean.setP2(tradeid);
     gpibean.setP3(frompage);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("装备");
     gpibean.setAct_id(4522);
     gpibean.setP1(frompage);
     gpibean.setP2(tradeid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("杂物");
     gpibean.setAct_id(4524);
     gpibean.setP1(frompage);
     gpibean.setP2(tradeid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("仙宠");
     gpibean.setAct_id(4525);
     gpibean.setP1(frompage);
     gpibean.setP2(tradeid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     ArrayList list_Stone = ArmingLogic.getUserStoneList(ses.getRoleid());
     ArrayList list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 5);
 
     int N = 0;
     if ((list.size() + list_Stone.size()) % 80 > 0)
     {
       N = (list.size() + list_Stone.size()) / 80;
       N++;
     } else {
       N = (list.size() + list_Stone.size()) / 80;
     }
 
     int pageid = req.getP5();
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(4523);
       gpibean.setP1(frompage);
       gpibean.setP2(tradeid);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 80;
     int start = pAGE_COUNT * pageid;
     if ((list.size() == 0) && (list_Stone.size() == 0))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有交换矿石");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       int i = start;
       if (i < list_Stone.size())
       {
         do
         {
           StoneBean bean = (StoneBean)list_Stone.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getLevel() + "级" + bean.getName());
           gpibean.setAct_id(4530);
           gpibean.setP1(bean.getId());
           gpibean.setP2(2);
           gpibean.setP3(frompage);
           gpibean.setP4(tradeid);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("     ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("添加");
           gpibean.setAct_id(4531);
           gpibean.setP1(bean.getId());
           gpibean.setP3(frompage);
           gpibean.setP4(tradeid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < list_Stone.size());
       }
 
       for (; (i < start + pAGE_COUNT) && (i < list.size() + list_Stone.size()); i++)
       {
         MyGoodsBean bean = (MyGoodsBean)list.get(i - list_Stone.size());
         if (bean.getPresent() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(4526);
           gpibean.setP1(bean.getId());
           gpibean.setP2(2);
           gpibean.setP3(frompage);
           gpibean.setP4(tradeid);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + bean.getNum() + ")");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("     ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("添加");
           gpibean.setAct_id(4527);
           gpibean.setP1(bean.getId());
           gpibean.setP3(2);
           gpibean.setP4(frompage);
           gpibean.setP5(tradeid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
       }
 
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_trade_stone_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int type = req.getP2();
     int frompage = req.getP3();
     int tradeid = req.getP4();
 
     gpPack.setPage_id(4530);
 
     gpPack.setPage_type(1);
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (type == 5) {
       gpPack.setRtn_act_id(4509);
     } else if (type == 3) {
       gpPack.setRtn_act_id(4520);
       gpPack.setRtn_p1(tradeid);
     }
     else if (type == 2)
     {
       gpPack.setRtn_act_id(4521);
       gpPack.setRtn_p1(3);
       gpPack.setRtn_p2(tradeid);
     }
 
     StoneBean stone_bean = ArmingLogic.getStoneBeanByID(id, 1000);
     if (stone_bean == null) {
       stone_bean = ArmingLogic.getStoneBeanByID(id, ses.getRoleid());
     }
 
     if (stone_bean != null)
     {
       gpPack.setTitle(stone_bean.getName());
 
       gpPack.setImgPath("is_" + stone_bean.getType() + ".sgp");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + stone_bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("等级:" + stone_bean.getLevel());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果:" + stone_bean.getKang_Str());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("介绍:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("   可镶嵌于" + stone_bean.getXQ_Str() + "上");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_trade_addstone(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int stoneid = req.getP1();
     int act = req.getP2();
     int frompage = req.getP3();
     int tradeid = req.getP4();
 
     boolean flag = true;
 
     gpPack.setPage_id(4531);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(4521);
 
     gpPack.setRtn_p1(3);
     gpPack.setRtn_p2(tradeid);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     StoneBean bean = ArmingLogic.getStoneBeanByID(stoneid, ses.getRoleid());
     if (act != 0)
     {
       if (bean == null) {
         RequestProcess.sendMsgBox(rps, "没有该宝石");
         return 1;
       }
       GoodsTradeAttachment goodstradeBean = (GoodsTradeAttachment)ses.getAttribute("tradeinfo" + ses.getRoleid());
 
       if (goodstradeBean != null)
       {
         goodstradeBean.setThingid(stoneid);
         goodstradeBean.setThingname(bean.getName());
         goodstradeBean.setThingnum(1);
         goodstradeBean.setThingtype(5);
         if (frompage == 4520) {
           req.setP1(tradeid);
           send_buy_select_goods(req, rps, ses);
         } else {
           req.setP1(0);
           req.setP2(0);
           send_sell_select_goods(req, rps, ses);
         }
 
         return 1;
       }
       GoodsTradeAttachment gtbean = new GoodsTradeAttachment();
       gtbean.setThingid(stoneid);
       gtbean.setThingname(bean.getName());
       gtbean.setThingnum(1);
       gtbean.setThingtype(5);
       ses.setAttribute("tradeinfo" + ses.getRoleid(), gtbean);
       if (frompage == 4520) {
         req.setP1(tradeid);
         send_buy_select_goods(req, rps, ses);
       } else {
         req.setP1(0);
         req.setP2(0);
         send_sell_select_goods(req, rps, ses);
       }
       return 1;
     }
 
     if (act == 0) {
       if (bean != null)
       {
         gpPack.setTitle("添加" + bean.getName());
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("物品:" + bean.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("数量:1");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确定");
         gpibean.setAct_id(4531);
         gpibean.setP1(stoneid);
         gpibean.setP2(2);
         gpibean.setP3(frompage);
         gpibean.setP4(tradeid);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else {
         flag = false;
         RequestProcess.sendMsgBox(rps, "没有该宝石");
       }
     }
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_trade_selectgoods2(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int frompage = req.getP1();
     int tradeid = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(4524);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("杂物");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(frompage);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (frompage == 4520) {
       gpPack.setRtn_p1(tradeid);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("药品");
     gpibean.setAct_id(4511);
     gpibean.setP3(frompage);
     gpibean.setP2(tradeid);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("装备");
     gpibean.setAct_id(4522);
     gpibean.setP1(frompage);
     gpibean.setP2(tradeid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("矿石");
     gpibean.setAct_id(4523);
     gpibean.setP1(frompage);
     gpibean.setP2(tradeid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("仙宠");
     gpibean.setAct_id(4525);
     gpibean.setP1(frompage);
     gpibean.setP2(tradeid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     ArrayList list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 4);
     int N = 0;
     if (list.size() % 80 > 0)
     {
       N = list.size() / 80;
       N++;
     } else {
       N = list.size() / 80;
     }
 
     int pageid = req.getP5();
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(4524);
       gpibean.setP1(frompage);
       gpibean.setP2(tradeid);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 80;
     int start = pAGE_COUNT * pageid;
 
     if (list.size() == 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有交换的杂物");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         MyGoodsBean bean = (MyGoodsBean)list.get(i);
         if (bean.getPresent() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(4526);
           gpibean.setP1(bean.getId());
           gpibean.setP2(4);
           gpibean.setP3(frompage);
           gpibean.setP4(tradeid);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + bean.getNum() + ")");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("     ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("添加");
           gpibean.setAct_id(4527);
           gpibean.setP1(bean.getId());
           gpibean.setP3(4);
           gpibean.setP4(frompage);
           gpibean.setP5(tradeid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     }
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_trade_selectcortege(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int frompage = req.getP1();
     int tradeid = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(4525);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("仙宠");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(frompage);
 
     gpPack.setRtn_p1(5);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (frompage == 4520) {
       gpPack.setRtn_p1(tradeid);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("药品");
     gpibean.setAct_id(4511);
     gpibean.setP2(tradeid);
     gpibean.setP3(frompage);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("装备");
     gpibean.setAct_id(4522);
     gpibean.setP1(frompage);
     gpibean.setP2(tradeid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("矿石");
     gpibean.setAct_id(4523);
     gpibean.setP1(frompage);
     gpibean.setP2(tradeid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("杂物");
     gpibean.setAct_id(4524);
     gpibean.setP1(frompage);
     gpibean.setP2(tradeid);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     ArrayList list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
     int N = 0;
     if (list.size() % 80 > 0)
     {
       N = list.size() / 80;
       N++;
     } else {
       N = list.size() / 80;
     }
 
     int pageid = req.getP5();
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(4525);
       gpibean.setP1(frompage);
       gpibean.setP2(tradeid);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 80;
     int start = pAGE_COUNT * pageid;
 
     if (list.size() > 0) {
       int i = start;
       do {
         CortegeBean bean = (CortegeBean)list.get(i);
         if (bean.getPos() == 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName() + "(" + bean.getLvl() + "级)");
           gpibean.setAct_id(4532);
           gpibean.setP1(bean.getId());
           gpibean.setP3(frompage);
           gpibean.setP4(tradeid);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("     ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("添加");
           gpibean.setAct_id(4533);
           gpibean.setP1(bean.getId());
           gpibean.setP3(frompage);
           gpibean.setP4(tradeid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有交换的仙宠");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_trade_cortegeinfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int cid = req.getP1();
     int type = req.getP2();
     int frompage = req.getP3();
     int tradeid = req.getP4();
 
     boolean flag = true;
 
     gpPack.setPage_id(4532);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (frompage == 5) {
       gpPack.setRtn_act_id(4509);
     } else if (frompage == 3) {
       gpPack.setRtn_act_id(4520);
       gpPack.setRtn_p1(tradeid);
     } else {
       gpPack.setRtn_act_id(4521);
       gpPack.setRtn_p1(5);
       gpPack.setRtn_p2(tradeid);
     }
 
     CortegeBean cortege = null;
     if (type == 1)
       cortege = CortegeLogic.getCortege(cid);
     else {
       cortege = CortegeLogic.getCortege(cid);
     }
     if (cortege != null) {
       gpPack.setTitle(cortege.getName());
 
       String npcImg = cortege.getPic();
 
       gpPack.setImgPath(npcImg);
 
       String ss = "";
       if (cortege.getRoletype() > 10) {
         ss = "(转职)";
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("仙宠:" + ss + cortege.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("头衔:" + NPCLogic.getNpcSort(cortege.getSort()).getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String type_str = "";
       switch (cortege.getRoletype() % 10)
       {
       case 1:
         type_str = "金刚";
         break;
       case 2:
         type_str = "仙人";
         break;
       case 3:
         type_str = "妖魔";
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("职业:" + cortege.getLvl() + "级" + type_str);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("默契度:" + cortege.getMqd());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       int[] ppa = { cortege.getHp_p(), cortege.getMp_p(), cortege.getAp_p(), cortege.getSp_p() };
       int[] ppa_t = { 0, 1, 2, 3 };
 
       for (int j = 0; j < ppa.length; j++)
       {
         for (int i = 0; i < ppa.length; i++)
         {
           if ((j != i) && (ppa[j] > ppa[i]))
           {
             int t = ppa[i];
             ppa[i] = ppa[j];
             ppa[j] = t;
 
             t = ppa_t[i];
             ppa_t[i] = ppa_t[j];
             ppa_t[j] = t;
           }
 
         }
 
       }
 
       if (ppa[0] == cortege.getLvl() * 4)
       {
         switch (ppa_t[0])
         {
         case 0:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("战斗风格:气血型");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           break;
         case 1:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("战斗风格:法力型");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           break;
         case 2:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("战斗风格:攻击型");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           break;
         case 3:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("战斗风格:速度型");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         default:
           break;
         }
       }
       else {
         String[] t_name = { "血", "法", "攻", "速" };
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         if (ppa_t[0] == cortege.getLvl())
           gpibean.setContent("战斗风格:无");
         else {
           gpibean.setContent("战斗风格:" + t_name[ppa_t[0]] + t_name[ppa_t[1]] + "型");
         }
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(16);
       gpibean.setContent("气血:" + cortege.getHp() + "/" + Formulary.calcNpcMaxHp(cortege.getId(), cortege.getLvl(), cortege.getHp_p(), cortege.getCzl(), cortege.getHp_ini()));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(18);
       gpibean.setContent("法力:" + cortege.getMp() + "/" + Formulary.calcNpcMaxMp(cortege.getLvl(), cortege.getMp_p(), cortege.getCzl(), cortege.getMp_ini()));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("攻击:" + Formulary.calcNpcMaxAp(cortege.getId(), cortege.getLvl(), cortege.getAp_p(), cortege.getCzl(), cortege.getAp_ini()));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("防御:" + Formulary.calcNpcDf(cortege.getHp_p(), cortege.getLvl()));
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       int sp = Formulary.calcNpcMaxSp1(cortege.getId(), cortege.getCzl(), cortege.getSp_p(), cortege.getSp_ini());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("速度:" + sp);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       UserSkill skillbean = SkillLogic.getCortegeSkillID(cortege.getId());
 
       if ((skillbean != null) && ((skillbean.getSkillid() == 6) || (skillbean.getSkillid() == 11) || (skillbean.getSkillid() == 12) || (skillbean.getSkillid() == 5) || (skillbean.getSkillid() == 16)))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(-" + SanGuoUtil.floatToint(sp * 0.1F) + ")");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("成长率:" + cortege.getCzl());
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       ArrayList cortegeSkillList = SkillLogic.getCortegeAllSkill(cortege.getId());
       if ((cortegeSkillList != null) && (cortegeSkillList.size() > 0)) {
         int i = 0;
         for (UserSkill bean : cortegeSkillList)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("技能" + ++i + ":" + "(" + bean.getGrade() + "级)" + bean.getName());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("熟练度:" + bean.getUseCount());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("技能:无");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("气血初值:" + cortege.getHp_ini());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("法力初值:" + cortege.getMp_ini());
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("攻击初值:" + cortege.getAp_ini());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("速度初值:" + cortege.getSp_ini());
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       ArrayList list = CortegeLogic.getCortegeBooks(cid, 0);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("宝物:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if ((list != null) && (list.size() > 0)) {
         for (int i = 0; i < list.size(); i++) {
           CortegeCimelia bean = (CortegeCimelia)list.get(i);
           Map map = CortegeLogic.reverseCortegeBookUtil(bean.getBook_id(), 0);
           String bookname = (String)map.get("bookname");
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(bookname + ".");
           gpibean.setAct_id(1321);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("无");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("抗性:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       Arming_Bean ab = CortegeLogic.cortegeeffect(cid);
       int[] a = new int[10];
 
       Role role = NPCLogic.getNpcRoleType(cortege.getRoletype());
       if (role != null) {
         a[0] = Math.round(role.getKwldj() * 100.0F + ab.getK_wl());
         a[1] = Math.round(role.getKfjn() * 100.0F + ab.getK_feng());
         a[2] = Math.round(role.getKrl() * 100.0F + ab.getK_luan());
         a[3] = Math.round(role.getKwk() * 100.0F + ab.getK_wei());
         a[4] = Math.round(role.getKfs() * 100.0F + ab.getK_fa());
         a[5] = Math.round(role.getKyh() * 100.0F + ab.getK_yao());
         a[6] = Math.round(role.getKd() * 100.0F + ab.getK_du());
         a[7] = Math.round(role.getKrl() * 100.0F + ab.getK_ll());
         a[8] = Math.round(role.getKxhp() * 100.0F);
         a[9] = Math.round(role.getKss() * 100.0F + ab.getK_ss());
         String[] effect = { "抗物理", "抗封印", "抗乱魂", "抗定身", "抗飞砂", "抗真火", "抗万毒", "抗雷霆", "抗玄击", "抗舍生" };
         int index1 = 0;
         for (int i = 1; i < a.length; i++) {
           if (a[index1] < a[i]) {
             index1 = i;
           }
         }
         if (a[index1] != 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(effect[index1]);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(a[index1]);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         a[index1] = 0;
         int index2 = 0;
         for (int i = 1; i < a.length; i++) {
           if (a[index2] < a[i]) {
             index2 = i;
           }
         }
         if (a[index2] != 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(effect[index2]);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(a[index2]);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
       }
 
       if (cortege.getSort() == 3)
       {
         String tanfInfo = "";
         TalentBean talent = new TalentBean();
         talent = CortegeLogic.getTalent(cortege.getUpgrade_npc_id(), cortege.getId());
         int tmpId = 0;
         switch (cortege.getNpc_id()) {
         case 642:
           tmpId = 6;
           tanfInfo = "天赋：伤害转移（" + talent.getTalent_lvl() + "级）";
           break;
         case 651:
           tmpId = 1;
           tanfInfo = "天赋：偷袭（" + talent.getTalent_lvl() + "级）";
           break;
         case 850:
           tmpId = 5;
           tanfInfo = "天赋：护体（" + talent.getTalent_lvl() + "级）";
           break;
         case 836:
           tmpId = 4;
           tanfInfo = "天赋：法连（" + talent.getTalent_lvl() + "级）";
           break;
         case 893:
           tmpId = 2;
           tanfInfo = "天赋：伤害（" + talent.getTalent_lvl() + "级）";
           break;
         case 1310:
           tmpId = 3;
           tanfInfo = "天赋：残废（" + talent.getTalent_lvl() + "级）";
         }
 
         if (!"".equals(tanfInfo)) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(tanfInfo);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "没有该仙宠");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_trade_addcortege(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int cortegeid = req.getP1();
     int act = req.getP2();
     int frompage = req.getP3();
     int tradeid = req.getP4();
 
     boolean flag = true;
 
     gpPack.setPage_id(4533);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(4521);
 
     gpPack.setRtn_p1(5);
     gpPack.setRtn_p2(tradeid);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     CortegeBean bean = CortegeLogic.getMyCortege(ses.getRoleid(), cortegeid);
 
     if ((act != 0) && 
       (bean != null)) {
       if ((bean.getNpc_id() == 1166) || (bean.getNpc_id() == 2071))
       {
         RequestProcess.sendMsgBox(rps, "此仙宠不能交换!");
         return 1;
       }
       if (LockLogic.isLock(ses.getRoleid(), cortegeid, 1))
       {
         RequestProcess.sendMsgBox(rps, "您的仙宠已经上锁,需解锁以后才可执行此操作");
         return 1;
       }
 
       List arming_list = CortegeArmingLogic.getCortegeArmingList(cortegeid);
       if (arming_list != null)
       {
         for (Arming_Bean arming : arming_list)
         {
           if (LockLogic.isLock(ses.getRoleid(), arming.getId(), 2))
           {
             RequestProcess.sendMsgBox(rps, "您的副将带有已上锁的装备,请解锁或卸下该装备再执行此操作");
             return 1;
           }
         }
       }
       GoodsTradeAttachment goodstradeBean = (GoodsTradeAttachment)ses.getAttribute("tradeinfo" + ses.getRoleid());
       if (goodstradeBean != null)
       {
         goodstradeBean.setThingid(cortegeid);
         goodstradeBean.setThingname(bean.getName());
         goodstradeBean.setThingnum(1);
         goodstradeBean.setThingtype(3);
         if (frompage == 4520) {
           req.setP1(tradeid);
           send_buy_select_goods(req, rps, ses);
         } else {
           req.setP1(0);
           req.setP2(0);
           send_sell_select_goods(req, rps, ses);
         }
 
         return 1;
       }
       GoodsTradeAttachment gtbean = new GoodsTradeAttachment();
       gtbean.setThingid(cortegeid);
       gtbean.setThingname(bean.getName());
       gtbean.setThingnum(1);
       gtbean.setThingtype(3);
       ses.setAttribute("tradeinfo" + ses.getRoleid(), gtbean);
       if (frompage == 4520) {
         req.setP1(tradeid);
         send_buy_select_goods(req, rps, ses);
       } else {
         req.setP1(0);
         req.setP2(0);
         send_sell_select_goods(req, rps, ses);
       }
       return 1;
     }
 
     if (act == 0) {
       if (bean != null)
       {
         gpPack.setTitle("添加" + bean.getName());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("物品:仙宠" + bean.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("数量:1");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确定");
         gpibean.setAct_id(4533);
         gpibean.setP1(cortegeid);
         gpibean.setP2(2);
         gpibean.setP3(frompage);
         gpibean.setP4(tradeid);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if ((bean.getSort() < 4) && (bean.getLvl() >= 40))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(20);
           gpibean.setContent("注:成功交换仙宠后将损失此仙宠忠诚度.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       } else {
         flag = false;
         RequestProcess.sendMsgBox(rps, "没有该仙宠");
       }
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_delete(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int tradeid = req.getP2();
     int frompgae = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(4515);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("物品交换");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     GoodsTradeAttachment goodstradeBean = (GoodsTradeAttachment)ses.getAttribute("tradeinfo" + ses.getRoleid());
 
     if (goodstradeBean != null) {
       goodstradeBean.setThingid(0);
       goodstradeBean.setThingname("");
       goodstradeBean.setThingnum(0);
       goodstradeBean.setThingtype(0);
       if (frompgae == 4520) {
         req.setP1(tradeid);
         send_buy_select_goods(req, rps, ses);
       } else {
         req.setP1(0);
         req.setP2(0);
         send_sell_select_goods(req, rps, ses);
       }
     }
     return 1;
   }
 
   public static void send_cancle_trade(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int tradeid = req.getP1();
 
     GoodsTradeBean bean = GoodsTradeLogic.gettradeinfo(tradeid);
 
     if (bean != null) {
       int sellroleid = Integer.parseInt(bean.getSell_roleid());
       int buyroleid = Integer.parseInt(bean.getBuy_roleid());
       if (ses.getRoleid() == sellroleid) {
         UserHeadInfo.addHeadInfo_Type1(buyroleid, TempLogic.getUserName(sellroleid) + "不认可您的交换条件，取消了本次交换");
       }
       if (ses.getRoleid() == buyroleid)
         UserHeadInfo.addHeadInfo_Type1(sellroleid, TempLogic.getUserName(buyroleid) + "不认可您的交换条件，取消了本次交换");
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "无此次交换");
     }
   }
 
   public static int send_trade_history(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(4518);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("交换历史");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(4509);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = GoodsTradeLogic.gettradehistory(ses.getRoleid());
 
     int N = 0;
     if (list.size() % 80 > 0)
     {
       N = list.size() / 80;
       N++;
     } else {
       N = list.size() / 80;
     }
 
     int pageid = req.getP5();
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(4518);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 80;
     int start = pAGE_COUNT * pageid;
 
     if (list.size() != 0) {
       int i = start;
       do { GoodsTradeBean bean = (GoodsTradeBean)list.get(i);
         int sellroleid = Integer.parseInt(bean.getSell_roleid());
         int buyroleid = Integer.parseInt(bean.getBuy_roleid());
         if (sellroleid == ses.getRoleid())
         {
           if (bean.getState() == 20) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(bean.getUpdate_date().substring(5, 16) + ":" + "您用" + bean.getSell_thing_num() + "个" + bean.getSell_thing_name() + "," + (
               bean.getSell_silver() > 0 ? "并补银" + bean.getSell_silver() + "两" : "") + 
               "与" + TempLogic.getUserName(Integer.parseInt(bean.getBuy_roleid())) + 
               "交换" + 
               ",由于对方在规定时间内未完成交换,系统已将物品归还于您");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           if (bean.getState() == 21) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(bean.getUpdate_date().substring(5, 16) + ":" + "您用" + bean.getSell_thing_num() + "个" + bean.getSell_thing_name() + "," + (
               bean.getSell_silver() > 0 ? "并补银" + bean.getSell_silver() + "两" : "") + 
               "与" + TempLogic.getUserName(Integer.parseInt(bean.getBuy_roleid())) + 
               "交换" + bean.getBuy_thing_num() + "个" + bean.getBuy_thing_name() + (
               bean.getBuy_silver() > 0 ? "并补银" + bean.getBuy_silver() + "两" : "") + 
               ",由于您在规定时间内未完成交换,系统已将双方物品归还");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           if (bean.getState() == 22) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(bean.getUpdate_date().substring(5, 16) + ":" + "您用" + bean.getSell_thing_num() + "个" + bean.getSell_thing_name() + "," + (
               bean.getSell_silver() > 0 ? "并补银" + bean.getSell_silver() + "两" : "") + 
               "与" + TempLogic.getUserName(Integer.parseInt(bean.getBuy_roleid())) + 
               "交换" + bean.getBuy_thing_num() + "个" + bean.getBuy_thing_name() + (
               bean.getBuy_silver() > 0 ? "并补银" + bean.getBuy_silver() + "两" : "") + 
               ",交换成功,已获得对方物品");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
         }
 
         if (buyroleid == ses.getRoleid())
         {
           if (bean.getState() == 20)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(bean.getUpdate_date().substring(5, 16) + ":" + TempLogic.getUserName(sellroleid) + 
               "用" + bean.getSell_thing_num() + "个" + bean.getSell_thing_name() + "," + (
               bean.getSell_silver() > 0 ? "并补银" + bean.getSell_silver() + "两" : "") + 
               "与您交换" + 
               ".由于在规定时间内未完成交换,系统已将物品归还");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           if (bean.getState() == 21) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(bean.getUpdate_date().substring(5, 16) + ":" + TempLogic.getUserName(sellroleid) + 
               "用" + bean.getSell_thing_num() + "个" + bean.getSell_thing_name() + "," + (
               bean.getSell_silver() > 0 ? "并补银" + bean.getSell_silver() + "两" : "") + 
               "与您交换" + bean.getBuy_thing_num() + "个" + bean.getBuy_thing_name() + (
               bean.getBuy_silver() > 0 ? "并补银" + bean.getBuy_silver() + "两" : "") + 
               ",由于您在规定时间内未完成交换,系统已将双方物品归还");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           if (bean.getState() == 22) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(bean.getUpdate_date().substring(5, 16) + ":" + TempLogic.getUserName(sellroleid) + 
               "用" + bean.getSell_thing_num() + "个" + bean.getSell_thing_name() + "," + (
               bean.getSell_silver() > 0 ? "并补银" + bean.getSell_silver() + "两" : "") + 
               "与您交换" + bean.getBuy_thing_num() + "个" + bean.getBuy_thing_name() + (
               bean.getBuy_silver() > 0 ? "并补银" + bean.getBuy_silver() + "两" : "") + 
               ",交换成功,已获得交换物品");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
         i++; if (i >= list.size()) break;  } while (i < start + pAGE_COUNT);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂无交换历史");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static synchronized void send_update_trade(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int tradeid = req.getP1();
     int state = req.getP2();
 
     GoodsTradeBean bean = GoodsTradeLogic.gettradeinfo(tradeid);
     int sell_roleid = Integer.parseInt(bean.getSell_roleid());
     int buy_roleid = Integer.parseInt(bean.getBuy_roleid());
     if (bean != null) {
       if ((state == 10) || (state == 11) || (state == 12) || (state == 13)) {
         if (bean.getState() == 0)
         {
           if (bean.getSell_thing_type() == 1)
           {
             if (GoodsTradeLogic.getJinQuanTypeByThingid(bean.getSell_thing_id()) > 0) {
               GoodsTradeLogic.back_user_jinquan(0, sell_roleid, bean.getSell_thing_id());
               Goods_Logic.userAddGoods(sell_roleid, bean.getSell_thing_id(), 1, 109);
             } else {
               InnLogic.reBackMailToUserInn(Integer.parseInt(bean.getSell_roleid()), bean.getSell_thing_id(), bean.getSell_thing_num(), 110);
             }
           }
           if (bean.getSell_thing_type() == 2) {
             Arming_Bean arming = ArmingLogic.getArmingBeanByID(bean.getSell_thing_id());
             ArmingLogic.updateArmingUser(1000, Integer.parseInt(bean.getSell_roleid()), bean.getSell_thing_id(), arming.getType());
           }
           if (bean.getSell_thing_type() == 3) {
             CortegeLogic.updateCortegeRoleID(1000, Integer.parseInt(bean.getSell_roleid()), bean.getSell_thing_id());
           }
           if (bean.getSell_thing_type() == 5) {
             ArmingDAO.delUserStone(1000, bean.getSell_thing_id());
             ArmingDAO.userAddStone(Integer.parseInt(bean.getSell_roleid()), bean.getSell_thing_id());
             ArmingLogic.clearUserStoneBufByUser(Integer.parseInt(bean.getSell_roleid()));
             ArmingLogic.clearUserStoneBufByUser(1000);
           }
           if (bean.getSell_silver() > 0) {
             TempLogic.userAddMoney(Integer.parseInt(bean.getSell_roleid()), bean.getSell_silver(), 111, 0, 0);
           }
 
           GoodsTradeLogic.update_trade_state(tradeid, state);
           GoodsTradeDAO.insert_trade_log(Integer.parseInt(bean.getSell_roleid()), tradeid, state);
           if (state == 11) {
             UserHeadInfo.addHeadInfo_Type1(buy_roleid, TempLogic.getUserName(sell_roleid) + "已撤销此次交换");
           }
           if (state == 12) {
             UserHeadInfo.addHeadInfo_Type1(sell_roleid, TempLogic.getUserName(buy_roleid) + "已拒绝与您的交换");
           }
           if (sell_roleid > 0) {
             GoodsTradeLogic.clearnotfinishedtrade(sell_roleid);
             ses.removeAttribute("tradeinfo" + sell_roleid);
           }
           if (buy_roleid > 0) {
             GoodsTradeLogic.clearnotfinishedtrade(buy_roleid);
             ses.removeAttribute("tradeinfo" + buy_roleid);
           }
           if (state == 12)
             RequestProcess.sendMsgBox(rps, "拒绝成功");
           else
             RequestProcess.sendMsgBox(rps, "撤销成功");
         }
         else if (bean.getState() == 1) {
           if (bean.getSell_thing_type() == 1)
           {
             if (GoodsTradeLogic.getJinQuanTypeByThingid(bean.getSell_thing_id()) > 0) {
               GoodsTradeLogic.back_user_jinquan(0, sell_roleid, bean.getSell_thing_id());
               Goods_Logic.userAddGoods(sell_roleid, bean.getSell_thing_id(), 1, 109);
             } else {
               InnLogic.reBackMailToUserInn(Integer.parseInt(bean.getSell_roleid()), bean.getSell_thing_id(), bean.getSell_thing_num(), 110);
             }
           }
           if (bean.getSell_thing_type() == 2) {
             Arming_Bean arming = ArmingLogic.getArmingBeanByID(bean.getSell_thing_id());
             ArmingLogic.updateArmingUser(1000, Integer.parseInt(bean.getSell_roleid()), bean.getSell_thing_id(), arming.getType());
           }
           if (bean.getSell_thing_type() == 3) {
             CortegeLogic.updateCortegeRoleID(1000, Integer.parseInt(bean.getSell_roleid()), bean.getSell_thing_id());
           }
           if (bean.getSell_thing_type() == 5) {
             ArmingDAO.delUserStone(1000, bean.getSell_thing_id());
             ArmingDAO.userAddStone(Integer.parseInt(bean.getSell_roleid()), bean.getSell_thing_id());
             ArmingLogic.clearUserStoneBufByUser(Integer.parseInt(bean.getSell_roleid()));
             ArmingLogic.clearUserStoneBufByUser(1000);
           }
           if (bean.getSell_silver() > 0) {
             TempLogic.userAddMoney(Integer.parseInt(bean.getSell_roleid()), bean.getSell_silver(), 111, 0, 0);
           }
 
           if (bean.getBuy_thing_type() == 1) {
             Goods_Logic.userAddGoods(Integer.parseInt(bean.getBuy_roleid()), bean.getBuy_thing_id(), bean.getBuy_thing_num(), 110);
             if (GoodsTradeLogic.getJinQuanTypeByThingid(bean.getBuy_thing_id()) > 0) {
               GoodsTradeLogic.back_user_jinquan(0, buy_roleid, bean.getBuy_thing_id());
             }
           }
           if (bean.getBuy_thing_type() == 2) {
             Arming_Bean arming = ArmingLogic.getArmingBeanByID(bean.getBuy_thing_id());
             ArmingLogic.updateArmingUser(1000, Integer.parseInt(bean.getBuy_roleid()), bean.getBuy_thing_id(), arming.getType());
           }
           if (bean.getBuy_thing_type() == 3) {
             CortegeLogic.updateCortegeRoleID(1000, Integer.parseInt(bean.getBuy_roleid()), bean.getBuy_thing_id());
           }
           if (bean.getBuy_thing_type() == 5) {
             ArmingDAO.delUserStone(1000, bean.getBuy_thing_id());
             ArmingDAO.userAddStone(Integer.parseInt(bean.getBuy_roleid()), bean.getBuy_thing_id());
             ArmingLogic.clearUserStoneBufByUser(Integer.parseInt(bean.getBuy_roleid()));
             ArmingLogic.clearUserStoneBufByUser(1000);
           }
           if (bean.getBuy_silver() > 0) {
             TempLogic.userAddMoney(Integer.parseInt(bean.getBuy_roleid()), bean.getBuy_silver(), 111, 0, 0);
           }
           GoodsTradeLogic.update_trade_state(tradeid, state);
           GoodsTradeDAO.insert_trade_log(Integer.parseInt(bean.getBuy_roleid()), tradeid, state);
           if ((state == 12) || (state == 13)) {
             UserHeadInfo.addHeadInfo_Type1(Integer.parseInt(bean.getSell_roleid()), TempLogic.getUserName(Integer.parseInt(bean.getBuy_roleid())) + "已撤销此次交换");
           }
           if (state == 11) {
             UserHeadInfo.addHeadInfo_Type1(buy_roleid, TempLogic.getUserName(sell_roleid) + "已撤销此次交换");
           }
           if (sell_roleid > 0) {
             GoodsTradeLogic.clearnotfinishedtrade(Integer.parseInt(bean.getSell_roleid()));
             ses.removeAttribute("tradeinfo" + sell_roleid);
           }
           if (buy_roleid > 0) {
             GoodsTradeLogic.clearnotfinishedtrade(Integer.parseInt(bean.getBuy_roleid()));
             ses.removeAttribute("tradeinfo" + buy_roleid);
           }
 
           RequestProcess.sendMsgBox(rps, "撤销成功");
         } else if ((bean.getState() == 10) || (bean.getState() == 11) || (bean.getState() == 12) || (bean.getState() == 13)) {
           RequestProcess.sendMsgBox(rps, "此交换已经撤销");
         } else if ((bean.getState() == 20) || (bean.getState() == 21)) {
           RequestProcess.sendMsgBox(rps, "此交换在规定时间内未完成交换,已经被系统退回");
         } else if (bean.getState() == 22) {
           RequestProcess.sendMsgBox(rps, "此次交换已经完成");
         } else if (bean.getState() == 2) {
           RequestProcess.sendMsgBox(rps, "不能撤销此次交易");
         } else {
           RequestProcess.sendMsgBox(rps, "此次交换不存在");
         }
       }
       send_trade_info(req, rps, ses);
     }
   }
 
   public static void send_agreewith(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int tradeid = req.getP1();
     int state = req.getP2();
     int get_sil = req.getP4();
     int money = 0;
 
     if (state == 1) {
       try
       {
         if (req.getP_str1().length() > 0)
           money = Integer.parseInt(req.getP_str1());
       }
       catch (Exception e) {
         RequestProcess.sendMsgBox(rps, "您输入的银两不符合规则");
         return;
       }
     }
     if ((state == 1) || (state == 2)) {
       if ((SanGuoUtil.MONEY_CONTROL) && (BankDAO.getUserTodayUseSilver(ses.getRoleid()) > Constant.getsilverlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您今天的银两操作量已达到上限，无法再进行该操作.");
         return;
       }if ((SanGuoUtil.MONEY_CHECK) && (BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getSilver() + get_sil - money > Constant.getsilverlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您的银两携带过多,建议暂时不要继续交易,以免被盗损失.");
         return;
       }
     }
 
     GoodsTradeBean bean = GoodsTradeLogic.gettradeinfo(tradeid);
     if (bean != null) {
       if (bean.getState() > 2) {
         RequestProcess.sendMsgBox(rps, "此次交换已经撤销或被系统退回");
         send_trade_info(req, rps, ses);
         return;
       }
 
       if (state == 1)
       {
         GoodsTradeAttachment GoodsTradeAttachment = (GoodsTradeAttachment)ses.getAttribute("tradeinfo" + ses.getRoleid());
         if ((TempLogic.getUserSpace(ses.getSid()) <= 0) && (GoodsTradeAttachment.getThingtype() != 3)) {
           RequestProcess.sendMsgBox(rps, "您的负重已超过最大负重");
           return;
         }
         if (money >= 1000000) {
           RequestProcess.sendMsgBox(rps, "超多最大银两范围,重新输入");
           return;
         }
         if (GoodsTradeAttachment != null) {
           if ((GoodsTradeAttachment.getThingid() > 0) && (GoodsTradeAttachment.getThingnum() > 0)) {
             long lastacttime = 0L;
             try {
               lastacttime = ((Long)ses.getAttribute("addStallGoods")).longValue();
             } catch (Exception localException1) {
             }
             long lastinntime = 0L;
             try {
               lastinntime = ((Long)ses.getAttribute("inntimestamp")).longValue();
             } catch (Exception localException2) {
             }
             long laststalltime = 0L;
             try {
               laststalltime = ((Long)ses.getAttribute("stallbuytime")).longValue();
             } catch (Exception localException3) {
             }
             if ((System.currentTimeMillis() - lastacttime < 15000L) || (System.currentTimeMillis() - lastinntime < 15000L) || 
               (System.currentTimeMillis() - laststalltime < 15000L)) {
               send_trade_info(req, rps, ses);
               RequestProcess.sendMsgBox(rps, "操作太快,请稍后再试！");
             } else {
               ses.setAttribute("addStallGoods", Long.valueOf(System.currentTimeMillis()));
               ses.setAttribute("inntimestamp", Long.valueOf(System.currentTimeMillis()));
               String str = GoodsTradeLogic.Receive_trade_do(tradeid, Integer.parseInt(bean.getBuy_roleid()), 
                 GoodsTradeAttachment.getThingid(), GoodsTradeAttachment.getThingtype(), 
                 GoodsTradeAttachment.getThingname(), GoodsTradeAttachment.getThingnum(), 
                 money, state, Integer.parseInt(bean.getSell_roleid()));
               RequestProcess.sendMsgBox(rps, str);
               send_trade_info(req, rps, ses);
             }
           } else {
             RequestProcess.sendMsgBox(rps, "请添加交换物品");
           }
         } else {
           send_trade_info(req, rps, ses);
           RequestProcess.sendMsgBox(rps, "请添加交换物品");
         }
 
       }
 
       if (state == 2) {
         int rtn = GoodsTradeLogic.update_trade_state(tradeid, state);
         if (rtn > 0) {
           UserHeadInfo.addHeadInfo_Type1(Integer.parseInt(bean.getBuy_roleid()), "您与" + TempLogic.getUserName(Integer.parseInt(bean.getSell_roleid())) + "的物品交换已经完成，等待系统确认!");
           RequestProcess.sendMsgBox(rps, "您的交换已成功,等待系统确认");
         } else {
           RequestProcess.sendMsgBox(rps, "您的交换交换失败.");
         }
         send_trade_info(req, rps, ses);
       }
     }
     else {
       send_trade_info(req, rps, ses);
       RequestProcess.sendMsgBox(rps, "无此次交换");
     }
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestTrade
 * JD-Core Version:    0.6.2
 */