 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.Constant;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.BankLogBean;
 import com.game.xiyou.bean.JinQuanBean;
 import com.game.xiyou.bean.LoanAccBean;
 import com.game.xiyou.bean.OrderBargainBean;
 import com.game.xiyou.bean.Order_Bean;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.UserRole;
import com.game.xiyou.bean.VipRoleInfo;
import com.game.xiyou.db.BankDAO;
 import com.game.xiyou.db.LockDAO;
 import com.game.xiyou.logic.BankLogic;
 import com.game.xiyou.logic.GoodsTradeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.LoanLogic;
 import com.game.xiyou.logic.LockLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_TAB;
 import com.game.xiyou.pay.JinQuanService;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestBank
 {
   public static int send_bank_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1450);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("钱庄");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (SanGuoUtil.SYS_IS_BUSY)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
     }
     else
     {
       int money = TempLogic.getUserMoney(ses.getRoleid());
       int gold = TempLogic.getUserGold(ses.getRoleid());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("您目前有" + money + "两" + gold + "金砖");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("银两取款");
       gpibean.setAct_id(1451);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("银两存款");
       gpibean.setAct_id(1452);
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("金砖取款");
       gpibean.setAct_id(1453);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("金砖存款");
       gpibean.setAct_id(1454);
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("金砖充值");
       gpibean.setAct_id(1198);
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("充值奖励说明");
       gpibean.setAct_id(4705);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bank_bank_qk(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
 
     int type = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1451);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("银两取款");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((type < 1) || (type > 3)) {
       type = 1;
     }
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.send_or_take_money(req, rps, ses);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bank_bank_ck(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1452);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("银两存款");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     int money = TempLogic.getUserMoney(ses.getRoleid());
     int balance = BankLogic.getBalance(ses.getRoleid());
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您目前有" + money + "两");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("钱庄存款" + balance + "两");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("存款数目:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("0");
     gpibean.setP1(8);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("确定");
     gpibean.setAct_id(1459);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("存款记录");
     gpibean.setAct_id(1458);
     gpibean.setP1(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bank_bank_gold_qk(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
 
     int type = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1453);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("金砖取款");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((type < 1) || (type > 3)) {
       type = 1;
     }
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.send_or_take_gold(req, rps, ses);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bank_bank_gold_ck(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1454);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("金砖存款");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     int money = TempLogic.getUserGold(ses.getRoleid());
     int balance = BankLogic.getBalance_gold(ses.getRoleid());
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您目前有" + money + "金砖");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("钱庄存款" + balance + "金砖");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("存款数目:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("0");
     gpibean.setP1(8);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("确定");
     gpibean.setAct_id(1462);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("金砖存取记录");
     gpibean.setAct_id(1461);
     gpibean.setP1(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bank_create_order(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
       final GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
       final GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
       final GLN_TAB tab = new GLN_TAB();
       final int type = req.getP1();
       if (VipLogic.getRoleVipLvlByRoleid(ses.getRoleid()) < 3) {
           RequestProcess.sendMsgBox(rps, "对不起,该功能暂不对VIP3以下玩家开放.");
           return 1;
       }
       if (User.getLvl(ses.getSid()) < 35 && User.getRoleType(ses.getSid()) < 10) {
           RequestProcess.sendMsgBox(rps, "对不起,该功能暂不对35级以下玩家开放.");
           return 1;
       }
       if (SanGuoUtil.MONEY_CONTROL) {
           if (type == 1 && BankDAO.getUserTodayUseGold(ses.getRoleid()) > Constant.getgoldlimit(ses.getRoleid())) {
               RequestProcess.sendMsgBox(rps, "您今天的金砖操作量已达到上限，无法再进行该操作.");
               return 1;
           }
           if (type == 2 && BankDAO.getUserTodayUseSilver(ses.getRoleid()) > Constant.getsilverlimit(ses.getRoleid())) {
               RequestProcess.sendMsgBox(rps, "您今天的银两操作量已达到上限，无法再进行该操作.");
               return 1;
           }
       }
       boolean flag = true;
       gpPack.setPage_id(1455);
       gpPack.setPage_type(1);
       gpPack.setTitle("金砖交易");
       gpPack.setImgId(0);
       gpPack.setPage_style(9);
       gpPack.setPage_action(1);
       gpPack.setPage_tab(1);
       gpPack.setRtn_act_id(0);
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
       if (type != 0) {
           gpPack.setPage_tab(type);
       }
       final SiteBean site = User.getUserCurSite(ses.getSid());
       final LoanAccBean laBean = LoanLogic.getUserLoanInfo(ses.getRoleid());
       if (laBean != null && laBean.getLoan_gold() > 0) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的金砖借款尚未还清,暂时不能使用金砖交易.");
       }
       else if (User.getLvl(req.getSid()) < 35||VipLogic.getRoleVipLvlByRoleid(ses.getRoleid()) < 3) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "35级以上玩家且VIP3,才可以使用金砖交易功能.");
       }
       else {
           gpPack.list = RequestTab.bank_gold_business(req, rps, ses, site);
       }
       if (flag) {
           rps.bufHT.put(600, gpPack);
       }
       return 1;
   }
 
   public static int send_bank_myorder(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1456);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("订单记录");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     ArrayList list = null;
 
     list = BankLogic.getMyGoldOrderList(ses.getRoleid());
 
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
       gpibean.setAct_id(1456);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 80;
     int start = pAGE_COUNT * pageid;
     if (list.size() == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "没有订单信息");
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         Order_Bean bean = (Order_Bean)list.get(i);
 
         String oState = "";
 
         switch (bean.getState())
         {
         case 0:
           oState = "未成交";
           break;
         case 1:
           oState = "部分成交";
           break;
         case 2:
           oState = "已成交";
           break;
         case 3:
           oState = "撤单";
         }
 
         String tStr = "";
         if (bean.getShop_type() == 2)
         {
           tStr = "出售";
         }
         else
         {
           tStr = "求购";
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getDay() + "日" + bean.getPrice() + "两" + tStr + "金砖" + bean.getCount() + "个");
         gpibean.setAct_id(1465);
         gpibean.setP1(bean.getId());
         gpibean.setP2(bean.getShop_type());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(" + oState + ")");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bank_bank_qk_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int money = 0;
     try {
       money = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
 
     boolean flag = true;
 
     gpPack.setPage_id(1457);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("银两取款");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (SanGuoUtil.SYS_IS_BUSY)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
     }
     else if (money > 0)
     {
       int r = BankLogic.do_qk(ses.getRoleid(), site.getId(), money);
       int ye = BankLogic.getBalance(ses.getRoleid());
 
       if (r == 1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "取款成功,您目前剩余存款" + ye + "两");
         return 2;
       }
       if (r == -1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "余额不足,请确认取款金额");
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "取款数额不正确,请重新输入.");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bank_bank_log_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1458);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("钱庄");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     ArrayList list = BankLogic.getMoneyLogList(ses.getRoleid());
 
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
       gpibean.setAct_id(1458);
       gpibean.setP1(type);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
 
     if (list.size() == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "暂时没有存取款记录");
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         BankLogBean bean = (BankLogBean)list.get(i);
         String type_str = "存";
         if (bean.getType() == 2) type_str = "取";
 
         if (bean.getBank_money() > 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(bean.getTime() + type_str + bean.getMoney() + "两,余额" + bean.getBank_money() + "两");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(bean.getTime() + type_str + bean.getMoney() + "两");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
 
     }
 
     if (type == 2)
     {
       gpPack.setRtn_act_id(1451);
     }
     else
     {
       gpPack.setRtn_act_id(1452);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bank_bank_ck_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int money = 0;
     try {
       money = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException) {
     }
     boolean flag = true;
 
     gpPack.setPage_id(1459);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("银两存款");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (SanGuoUtil.SYS_IS_BUSY)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
     }
     else if (money > 0)
     {
       int r = BankLogic.do_ck(ses.getRoleid(), site.getId(), money);
       int ye = BankLogic.getBalance(ses.getRoleid());
 
       if (r == 1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "存款成功,您目前钱庄存款" + ye + "两");
         return 2;
       }
       if (r == -1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "现金不足,请确认存款金额");
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
       }
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "存款数额不正确,请重新输入.");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bank_bank_gold_qk_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int gold = 0;
     try {
       gold = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
     boolean flag = true;
 
     gpPack.setPage_id(1460);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("取款");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (SanGuoUtil.SYS_IS_BUSY)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
     }
     else if (gold > 0)
     {
       int r = BankLogic.do_qk_gold(ses.getRoleid(), site.getId(), gold);
       int ye = BankLogic.getBalance_gold(ses.getRoleid());
 
       if (r == 1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "取款成功,您目前剩余金砖存款" + ye + "块");
         return 2;
       }
       if (r == -1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "余额不足,请确认取款金砖数额");
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "金砖数额不正确,请重新输入.");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bank_bank_log_list_gold(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int type = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1461);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("钱庄");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     ArrayList list = BankLogic.getMoneyLogList_Gold(ses.getRoleid());
 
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
       gpibean.setAct_id(1461);
       gpibean.setP1(type);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
     if (list.size() == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "暂时没有存取款记录");
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         BankLogBean bean = (BankLogBean)list.get(i);
         String type_str = "存";
         if (bean.getType() == 2) type_str = "取";
         if (bean.getBank_money() > 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(bean.getTime() + type_str + bean.getMoney() + "金砖,余额" + bean.getBank_money() + "金砖");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(bean.getTime() + type_str + bean.getMoney() + "金砖");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
 
     }
 
     if (type == 2)
     {
       gpPack.setRtn_act_id(1453);
     }
     else
     {
       gpPack.setRtn_act_id(1454);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bank_bank_gold_ck_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int gold = 0;
     try {
       gold = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException) {
     }
     boolean flag = true;
 
     gpPack.setPage_id(1462);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("金砖存款");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (SanGuoUtil.SYS_IS_BUSY)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
     }
     else if (gold > 0)
     {
       int r = BankLogic.do_ck_gold(ses.getRoleid(), site.getId(), gold);
       int ye = BankLogic.getBalance_gold(ses.getRoleid());
 
       if (r == 1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "存款成功,您目前剩余金砖存款" + ye + "块");
         return 2;
       }
 
       if (r == -1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "现金不足,请确认存款金砖数");
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
       }
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "金砖数额不正确,请重新输入.");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bank_create_order_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
     int price = 0;
     int count = 0;
     try {
       price = Integer.parseInt(req.getP_str1().trim());
       count = Integer.parseInt(req.getP_str2().trim());
     } catch (Exception localException) {
     }
     if (VipLogic.getRoleVipLvlByRoleid(ses.getRoleid()) < 1) {
       RequestProcess.sendMsgBox(rps, "对不起,该功能暂不对VIP1以下玩家开放.");
       return 1;
     }if ((User.getLvl(ses.getSid()) < 35) && (User.getRoleType(ses.getSid()) < 10)) {
       RequestProcess.sendMsgBox(rps, "对不起,该功能暂不对35级以下玩家开放.");
       return 1;
     }
     if (SanGuoUtil.MONEY_CHECK) {
       if ((type == 1) && (BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getGold() + count > Constant.getgoldlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您的金砖携带过多,建议暂时不要继续(充值/交易),以免被盗损失.");
         return 1;
       }if ((type == 2) && (BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getSilver() + count * price > Constant.getsilverlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您的银两携带过多,建议暂时不要继续(充值/交易),以免被盗损失.");
         return 1;
       }
     }
     boolean flag = true;
 
     gpPack.setPage_id(1463);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("钱庄");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1455);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (SanGuoUtil.SYS_IS_BUSY)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
     }
     else
     {
       int user_id = ses.getRoleid();
 
       int rtn = 0;
 
       if (count <= 0)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您输入数量错误,请返回重新输入");
       }
       else if (price * count <= 0)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您输入价格错误,请返回重新输入");
       }
       else if (type == 2)
       {
         if (count > 999) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "一次性最多只能出售999金砖,请返回重新输入");
         } else if (price > 999)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您提供金砖的价格不能高于999,请返回重新输入");
         }
         else
         {
           rtn = BankLogic.create_order(user_id, count, price, 2, ses.getSid());
 
           if (rtn == 1)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("您已下出售订单：单价" + price + "两，供货" + count + "金砖");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("如有玩家以此价购买，您将收到银两.您也可以到出售记录中撤销订单即可返还金砖");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("成功出售后系统将收取成交金额5%的手续费.");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           else if (rtn == -2)
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "您输入的数量大于您的所携带的金砖数量,请返回重新输入");
           }
           else if (rtn == -5)
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "出售金砖失败,请稍后再试");
           }
           else if (rtn == -3)
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "您的金砖借款尚未还清,暂时不能使用金砖交易.");
           }
 
         }
 
       }
       else if (count > 999) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "一次性最多只能求购999金砖,请返回重新输入");
       } else if (price < 1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您收购金砖的价格不能低于1,请返回重新输入");
       } else if (price > 999)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您收购金砖的价格不能高于999,请返回重新输入");
       }
       else
       {
         rtn = BankLogic.create_order(user_id, count, price, 1, ses.getSid());
         if (rtn == 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您已下求购订单：单价" + price + "两，共求" + count + "金砖");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("如有玩家以此价出售您将收到金砖,您也可以到求购记录中撤销订单即可返还定金");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else if (rtn == -1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的资金不足,请返回重新输入");
         }
         else if (rtn == -5)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "求购金砖失败,请稍后再试");
         }
 
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bank_order_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int otype = req.getP1();
     int price = req.getP2();
     int type = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(1464);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("银两取款");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1455);
 
     gpPack.setRtn_p1(type);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     String str = "供货";
     if (otype == 0) str = "求购";
 
     ArrayList list = BankLogic.getOrderList(price, otype);
     int sum = 0;
     for (int i = 0; i < list.size(); i++)
     {
       sum += ((Order_Bean)list.get(i)).getCount();
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(price + "两(总" + str + "量" + sum + "个)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     for (int i = 0; i < list.size(); i++)
     {
       Order_Bean obean = (Order_Bean)list.get(i);
       String user_name = TempLogic.getUserName(obean.getUser_id());
 
       String count_str = obean.getCount() + "个";
       if (obean.getCount() > 100000)
       {
         count_str = "大量";
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(user_name);
       gpibean.setAct_id(780);
       gpibean.setP1(obean.getUser_id());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(obean.getDay() + "日" + str + count_str);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bank_myorder_detail(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int orderid = req.getP1();
     int type = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1465);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1455);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     Order_Bean bean = BankLogic.getGoldOrderBean(orderid, type);
     if ((bean == null) || (bean.getUser_id() != ses.getRoleid()))
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "查询订单不存在!");
     }
     else
     {
       String tStr = "";
       if (type == 2)
       {
         gpPack.setTitle("钱庄");
         tStr = "出售";
       }
       else
       {
         gpPack.setTitle("钱庄");
         tStr = "求购";
       }
 
       SimpleDateFormat df = new SimpleDateFormat("M月d日 HH:mm");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(tStr + "日期:" + df.format(bean.getCreation_date()));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(tStr + "价格:" + bean.getPrice() + "两");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(tStr + "数量:" + bean.getCount());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (bean.getCj_count() > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("成交数量:" + bean.getCj_count());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("明细");
         gpibean.setAct_id(1466);
         gpibean.setP1(orderid);
         gpibean.setP2(type);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("成交数量:" + bean.getCj_count());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (bean.getState() < 2)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("撤销订单");
         gpibean.setAct_id(1467);
         gpibean.setP1(orderid);
         gpibean.setP2(type);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bank_myorder_detail_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int orderid = req.getP1();
 
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1466);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1455);
 
     gpPack.setRtn_p1(orderid);
     gpPack.setRtn_p2(type);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (type == 2)
     {
       gpPack.setTitle("钱庄");
     }
     else
     {
       gpPack.setTitle("钱庄");
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("成交明细");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList list = BankLogic.getGoldOrderCJList(orderid, type);
 
     int N = 0;
     if (list.size() % 150 > 0)
     {
       N = list.size() / 150;
       N++;
     } else {
       N = list.size() / 150;
     }
 
     int pageid = req.getP5();
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(1466);
       gpibean.setP1(orderid);
       gpibean.setP2(type);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 150;
     int start = pAGE_COUNT * pageid;
     if (list.size() == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "暂时没有成交信息");
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         OrderBargainBean obb = (OrderBargainBean)list.get(i);
 
         if (type == 2)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + obb.getTimeDateFormat() + ")" + obb.getPrice() + "两成交" + obb.getCount() + "个");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + obb.getTimeDateFormat() + ")" + obb.getPrice() + "两成交" + obb.getCount() + "个");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bank_cancel_order(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int orderid = req.getP1();
 
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1467);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1455);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     int user_id = ses.getRoleid();
 
     int rtn = BankLogic.cancel_Order(user_id, orderid, type);
 
     switch (rtn)
     {
     case 1:
       flag = false;
       RequestProcess.sendMsgBox(rps, "撤单成功!");
       break;
     case -5:
       flag = false;
       RequestProcess.sendMsgBox(rps, "订单不存在!");
       break;
     case -6:
       flag = false;
       RequestProcess.sendMsgBox(rps, "此订单不能撤销!");
       break;
     case -8:
       flag = false;
       RequestProcess.sendMsgBox(rps, "此订单已成交!");
       break;
     case -7:
     case -4:
     case -3:
     case -2:
     case -1:
     case 0:
     default:
       flag = false;
       RequestProcess.sendMsgBox(rps, rtn + "系统忙,请稍后再试!");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 3;
   }
 
   public static int send_bank_RechargeRewardInfo(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(4705);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("奖励说明");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("累计充值奖励:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.本日分配金砖达到10000金砖获得500金砖奖励.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.本周分配金砖达到20000金砖获得1500金砖奖励.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("3.本月分配金砖达到50000金砖获得3000金砖奖励.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_bank_bank_jinquan(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     int type = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(6036);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("金券");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((type < 1) || (type > 2)) {
       type = 2;
     }
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
     gpPack.list = RequestTab.hanfeng_jinquan(req, rps, ses);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_bank_jin_quan_exchange_gold(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     gpPack.setPage_id(6038);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("金券兑金");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (id > 0) {
       gpPack.setRtn_act_id(6039);
       gpPack.setRtn_p1(id);
     }
 
     String cardNum = "";
     String password = "";
     if (id > 0) {
       JinQuanBean bean = BankLogic.getJinQuanInfoById(id, ses.getRoleid());
       if (bean != null) {
         cardNum = bean.getCardnum();
         password = bean.getPassword();
       }
 
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("输入金券卡号:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent(cardNum);
     gpibean.setP1(30);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("输入金券密码:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent(password);
     gpibean.setP1(20);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("确定兑换");
     gpibean.setAct_id(6043);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(99);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList<JinQuanBean> list = BankLogic.getJinQuanUserPayLogs(ses.getRoleid());
     if (list != null) {
       SimpleDateFormat df = new SimpleDateFormat("MM月dd日HH:mm");
       for (JinQuanBean bean : list) {
         String tstr = "成功 ";
         if (bean.getStatus() == 100)
           tstr = "兑换中 ";
         else if (bean.getStatus() == 1012) {
           tstr = "失败 ";
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(df.format(Long.valueOf(bean.getCreation_date())));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("卡" + bean.getCardnum() + tstr);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_bank_jin_quan_activation(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int status = req.getP2();
     req.setP1(0);
     req.setP2(0);
     boolean flag = true;
 
     gpPack.setPage_id(6040);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("汉风金券");
 
     gpPack.setImgPath("jinquan.sgp");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(6036);
 
     gpPack.setRtn_p1(2);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     JinQuanBean jqBean = BankLogic.getJinQuanInfoById(id, ses.getRoleid());
     if (jqBean == null) {
       RequestProcess.sendMsgBox(rps, "没有金券");
       req.setP1(0);
       req.setP2(0);
       return 2;
     }
     if (status == 1) {
       flag = false;
       RequestProcess.sendMsgBox_Sel_Type3(rps, "您确定要激活汉风券吗？", "确认", 6040, id, 2, 0, 0, 0, "取消", 6039, id, 0, 0, 0, 0);
       return 1;
     }
 
     if (status == 2) {
       String msg = "";
       int gid = GoodsTradeLogic.getJinQuanIDByRmb(jqBean.getRmb());
       if (gid > 0) {
         int count = BankDAO.jinQuanOperateCount(ses.getRoleid(), 1);
         if (count < 0) {
           msg = "激活失败，请重新激活";
         } else if (count < 5) {
           int rtn = Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 142);
           if (rtn == 1)
             BankLogic.updateJinQuanStatusByID(id, ses.getRoleid(), 1, jqBean.getOrderId(), jqBean.getCardnum());
           else
             msg = "扣除物品失败，请重新激活";
         }
         else {
           msg = "每天最多只能激活5张汉风金券";
         }
       } else {
         msg = "您没有该物品";
       }
       if (!msg.equals(""))
       {
         RequestProcess.sendMsgBox(rps, msg);
       }
       req.setP1(id);
       return send_bank_jin_quan_activation(req, rps, ses);
     }
 
     gpPack.setTitle("使用" + jqBean.getRmb() + "汉风券");
 
     String cardNum = jqBean.getCardnum();
     String password = jqBean.getPassword();
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("名称:汉风金券");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("卡号:" + cardNum);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("密码:" + password);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(99);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("立即兑金");
     gpibean.setAct_id(6038);
     gpibean.setP1(id);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("介绍:该金券已经激活,此券无法进行交易.请尽快到钱庄进行金砖兑换使用此金券,以避免被盗号者窃取.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_bank_jin_quan_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     JinQuanBean jqBean = BankLogic.getJinQuanInfoById(id, ses.getRoleid());
 
     gpPack.setPage_id(6039);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("汉风券");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(6036);
 
     gpPack.setRtn_p1(2);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (jqBean != null) {
       gpPack.setTitle("汉风" + jqBean.getRmb() + "元金券");
 
       String cardNum = jqBean.getCardnum();
       String password = jqBean.getPassword();
       int status = jqBean.getStatus();
 
       if ((status != 1) && (status != 3)) {
         cardNum = "************";
         password = "******";
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:汉风券" + jqBean.getRmb() * 100 + "金");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("卡号:" + cardNum);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("密码:" + password);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(99);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (status == 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(56);
         gpibean.setContent("上物品锁");
         gpibean.setAct_id(6029);
         gpibean.setP1(jqBean.getId());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (status == 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(56);
         gpibean.setContent("立即兑金");
         gpibean.setAct_id(6038);
         gpibean.setP1(id);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (status == 2) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(56);
         gpibean.setContent("解物品锁");
         gpibean.setAct_id(6030);
         gpibean.setP2(jqBean.getId());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if ((status != 1) && (status != 3) && (status != 2)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(56);
         gpibean.setContent("激活");
         gpibean.setAct_id(6040);
         gpibean.setP1(id);
         gpibean.setP2(1);
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
       }
 
       if (status == 3) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(20);
         gpibean.setContent("此金券已经被兑换，将会在48小时候自动删除.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(20);
         gpibean.setContent("介绍:激活后获取卡号与密码,通过卡号和密码可在汉风游戏任意区的钱庄兑换金砖,暂时不使用可以将金券上锁,上锁后金券不能激活,交易,和丢弃.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_bank_jin_quan_lock(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     try
     {
       int id = req.getP1();
       boolean isLock = LockLogic.isLock(ses.getRoleid());
 
       if (isLock)
       {
         JinQuanBean jqBean = BankLogic.getJinQuanInfoById(id, ses.getRoleid());
         if (jqBean == null) {
           req.setP1(2);
           RequestProcess.sendMsgBox(rps, "没有该金券,请稍后再试");
           return send_bank_bank_jinquan(req, rps, ses);
         }
 
         BankLogic.updateJinQuanStatusByID(id, ses.getRoleid(), 2, "", "");
         RequestProcess.sendMsgBox(rps, "金券上锁成功");
         return send_bank_bank_jinquan(req, rps, ses);
       }
       RequestProcess.sendMsgBox(rps, "请先设置物品锁");
       return RequestInn.send_inn_inn_password(req, rps, ses);
     }
     catch (Exception e)
     {
       e.printStackTrace();
     }return -9;
   }
 
   public static int send_bank_jin_quan_undo_lock(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int act = req.getP1();
     int id = req.getP2();
     int roleid = ses.getRoleid();
     String password = "";
     if ((!req.getP_str1().equals(null)) && (!req.getP_str1().equals(""))) {
       password = req.getP_str1();
     }
 
     gpPack.setPage_id(6030);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("金券解锁");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(6036);
 
     gpPack.setRtn_p1(2);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (act == 1) {
       Role bean = LockDAO.getRolePasswordDAO(roleid);
       if (bean != null) {
         if (bean.getPassword().equals(password))
         {
           JinQuanBean jqBean = BankLogic.getJinQuanInfoById(id, ses.getRoleid());
           if (jqBean == null) {
             req.setP1(2);
             RequestProcess.sendMsgBox(rps, "没有该金券,请稍后再试");
             return send_bank_bank_jinquan(req, rps, ses);
           }
 
           BankLogic.updateJinQuanStatusByID(id, ses.getRoleid(), 0, "", "");
           RequestProcess.sendMsgBox(rps, "汉风券解锁成功");
         } else {
           RequestProcess.sendMsgBox(rps, "密码错误");
         }
       }
       else RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
 
       req.setP1(id);
       req.setP_str1("");
       return send_bank_jin_quan_info(req, rps, ses);
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("解锁后金券将不再受到锁定保护,请您注意金券安全.请在下面输入物品锁密码");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("密码:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("");
     gpibean.setP1(12);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("确定");
     gpibean.setAct_id(6030);
     gpibean.setP1(1);
     gpibean.setP2(id);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_bank_jin_quan_do_gold(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     gpPack.setPage_id(6043);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("金券充值");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     String cardNum = req.getP_str1();
     String password = req.getP_str2();
     RequestProcess.sendMsgBox(rps, JinQuanService.jinJuanCharge_new(ses.getRoleid(), cardNum, password));
     return send_bank_jin_quan_exchange_gold(req, rps, ses);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestBank
 * JD-Core Version:    0.6.2
 */