 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.Constant;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.CortegeCimelia;
 import com.game.xiyou.bean.LoanAccBean;
 import com.game.xiyou.bean.NpcSort;
 import com.game.xiyou.bean.PawnBean;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.TalentBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.db.ArmingDAO;
 import com.game.xiyou.db.ArmingShopDAO;
 import com.game.xiyou.db.BankDAO;
 import com.game.xiyou.fight.SkillEffect;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeArmingLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.LoanLogic;
 import com.game.xiyou.logic.LockLogic;
 import com.game.xiyou.logic.Mine_Logic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.PawnshopLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.game.xiyou.sky_module.pack.Special_Other_User_Info;
 import com.mag8.cache.engine.FluctuantCache;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.List;
 import java.util.Map;
 
 public class RequestPawnshop
 {
   public static int send_pawnshop_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(2075);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("当铺");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1260);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SiteBean site = User.getUserCurSite(ses.getSid());
     if (site.existShop())
     {
       if (SanGuoUtil.SYS_IS_BUSY)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("寄售贵重品");
         gpibean.setAct_id(2076);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("购买寄售品");
         gpibean.setAct_id(2077);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         LoanAccBean laBean = LoanLogic.getUserLoanInfo(ses.getRoleid());
         if ((laBean != null) && (laBean.getLoan_gold() > 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("金砖还款");
           gpibean.setAct_id(2079);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起,此地没有当铺!");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_pawn_edit(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     boolean flag = true;
 
     int act = req.getP1();
     int gold = 0;
     if ((act == 1) && (
       (req.getP_str1() != null) || (req.getP_str1().equals("")))) {
       try {
         gold = Integer.parseInt(req.getP_str1());
       } catch (Exception e) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "请注意输入的格式");
       }
     }
 
     if ((SanGuoUtil.MONEY_CHECK) && 
       (BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getGold() + gold > Constant.getgoldlimit(ses.getRoleid()))) {
       RequestProcess.sendMsgBox(rps, "您的金砖携带过多,建议暂时不要继续(充值/交易),以免被盗损失.");
       return 1;
     }
 
     gpPack.setPage_id(2076);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("当铺");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     PawnBean userPawn = PawnshopLogic.getPawnBy_RoleID(ses.getRoleid());
 
     int r = 0;
 
     VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
 
     LoanAccBean laBean = LoanLogic.getUserLoanInfo(ses.getRoleid());
 
     if (userPawn != null)
     {
       switch (act)
       {
       case 1:
         if ((laBean != null) && (laBean.getLoan_gold() > 0))
         {
           r = -22;
         }
         else if ((gold > 99) && (gold < 200000))
         {
           if (userPawn.getThing_id() > 0)
           {
             if (userPawn.getState() == 0)
             {
               r = PawnshopLogic.do_jishou(ses.getRoleid(), gold);
               userPawn = PawnshopLogic.getPawnBy_RoleID(ses.getRoleid());
             }
             else
             {
               r = -5;
             }
           }
           else
           {
             r = -6;
           }
         }
         else
         {
           r = -7;
         }
 
         break;
       case 3:
         if (userPawn.getThing_id() <= 0)
           break;
         int d_rr = PawnshopLogic.delPawnThings(ses.getRoleid());
         if (d_rr == 1)
         {
           r = PawnshopLogic.add_user_things(ses.getRoleid(), userPawn);
           userPawn = PawnshopLogic.getPawnBy_RoleID(ses.getRoleid());
         }
         else
         {
           r = d_rr;
         }
 
         break;
       case 5:
         PawnshopLogic.del_Buy_user(ses.getRoleid());
         userPawn = PawnshopLogic.getPawnBy_RoleID(ses.getRoleid());
       case 2:
       case 4:
       default:
         break;
       }
 
     }
     else if ((User.getLvl(ses.getSid()) >= 50) || (User.getRoleType(ses.getSid()) >= 10) || ((vip != null) && (vip.getLevel() >= 3)))
     {
       if ( ((vip != null) && (vip.getLevel() >= 3)))
       {
         if ((laBean != null) && (laBean.getLoan_gold() > 0))
         {
           r = -22;
         }
         else
         {
           userPawn = PawnshopLogic.creatNewPawn(ses.getRoleid());
         }
       }
       else
       {
         r = -2;
       }
     }
     else
     {
       r = -77;
     }
 
     if (userPawn != null)
     {
       switch (act)
       {
       case 1:
         if (r == 1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "成功寄售,如有人购买系统将自动帮您完成交易");
           req.setP1(0);
           send_pawn_edit(req, rps, ses);
           return 1;
         }
         if (r == -4)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您身上银两不足支付手续费");
           req.setP1(0);
           send_pawn_edit(req, rps, ses);
           return 1;
         }
         if (r == -5)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "商品已成功寄售");
           req.setP1(0);
           send_pawn_edit(req, rps, ses);
           return 1;
         }
         if (r == -6)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您还没有选择出售的商品");
           req.setP1(0);
           send_pawn_edit(req, rps, ses);
           return 1;
         }
         if (r == -7)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "寄售商品价格应该在100-200000金");
           req.setP1(0);
           send_pawn_edit(req, rps, ses);
           return 1;
         }
         if (r == -9)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
           req.setP1(0);
           send_pawn_edit(req, rps, ses);
           return 1;
         }
         if (r == -22)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的金砖借款尚未还清,暂时不能使用当铺寄售功能.");
           req.setP1(0);
           send_pawn_edit(req, rps, ses);
           return 1;
         }
 
         break;
       case 3:
         if (r == 1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "寄售商品撤销成功");
           req.setP1(0);
           send_pawn_edit(req, rps, ses);
           return 1;
         }
         if (r == -7)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "请先取消寄售");
           req.setP1(0);
           send_pawn_edit(req, rps, ses);
           return 1;
         }
         if (r == -9)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
           req.setP1(0);
           send_pawn_edit(req, rps, ses);
           return 1;
         }
 
         break;
       case 2:
       }
 
       if (userPawn.getState() == 0)
       {
         if (userPawn.getThing_id() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择寄售品");
           gpibean.setAct_id(2102);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(userPawn.getThing_name());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("删除");
           gpibean.setAct_id(2076);
           gpibean.setP1(3);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("设置价格:");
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
         gpibean.setContent("金");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         if (userPawn.getBuy_roleid() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("指定购买人");
           gpibean.setIs_NewLine(1);
           gpibean.setP1(1);
           gpibean.setAct_id(2081);
           gpPack.list.add(gpibean);
         }
         else
         {
           UserRole bUR = TempLogic.getUserRoleBuf(userPawn.getBuy_roleid());
           String bURName = "-";
           if (bUR != null)
           {
             bURName = bUR.getName();
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("指定购买人" + bURName);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("删除");
           gpibean.setIs_NewLine(0);
           gpibean.setP1(5);
           gpibean.setAct_id(2076);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确定寄售");
         gpibean.setIs_NewLine(1);
         gpibean.setP1(1);
         gpibean.setAct_id(2076);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("1.寄售使用交易货币为金砖");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("2.如不指定购买人则所有玩家都可以交易");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("3.只可以寄售装备,宝石,仙宠;普通物品不可寄售");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("4.每次寄售成功以后需缴纳3%的手续费,");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (userPawn.getState() == 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("寄售时间:" + userPawn.getDay());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("价格:" + userPawn.getGold() + "金");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         switch (userPawn.getThing_type())
         {
         case 3:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent(userPawn.getThing_name());
           gpibean.setIs_NewLine(0);
           gpibean.setP1(userPawn.getThing_id());
           gpibean.setP2(2);
           gpibean.setAct_id(2098);
           gpPack.list.add(gpibean);
           break;
         case 2:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent(userPawn.getThing_name());
           gpibean.setIs_NewLine(0);
           gpibean.setP1(userPawn.getThing_id());
           gpibean.setP2(2);
           gpibean.setAct_id(2083);
           gpPack.list.add(gpibean);
           break;
         case 5:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent(userPawn.getThing_name());
           gpibean.setIs_NewLine(0);
           gpibean.setP1(userPawn.getThing_id());
           gpibean.setP2(2);
           gpibean.setAct_id(2099);
           gpPack.list.add(gpibean);
         case 4:
         }
 
         if (userPawn.getBuy_roleid() > 0)
         {
           UserRole bUR = TempLogic.getUserRoleBuf(userPawn.getBuy_roleid());
           String bURName = "-";
           if (bUR != null)
           {
             bURName = bUR.getName();
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("指定购买人" + bURName);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("撤销寄售");
         gpibean.setIs_NewLine(1);
         gpibean.setAct_id(2085);
         gpPack.list.add(gpibean);
       }
       else if (userPawn.getState() == 2)
       {
         gpibean.setType(10);
         gpibean.setContent("价格:" + userPawn.getGold() + "金");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         switch (userPawn.getThing_type())
         {
         case 3:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent(userPawn.getThing_name());
           gpibean.setIs_NewLine(0);
           gpibean.setP1(userPawn.getThing_id());
           gpibean.setP2(2);
           gpibean.setAct_id(2098);
           gpPack.list.add(gpibean);
           break;
         case 2:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent(userPawn.getThing_name());
           gpibean.setIs_NewLine(0);
           gpibean.setP1(userPawn.getThing_id());
           gpibean.setP2(2);
           gpibean.setAct_id(2083);
           gpPack.list.add(gpibean);
           break;
         case 5:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent(userPawn.getThing_name());
           gpibean.setIs_NewLine(0);
           gpibean.setP1(userPawn.getThing_id());
           gpibean.setP2(2);
           gpibean.setAct_id(2099);
           gpPack.list.add(gpibean);
         case 4:
         }
 
         if (userPawn.getBuy_roleid() > 0)
         {
           UserRole bUR = TempLogic.getUserRoleBuf(userPawn.getBuy_roleid());
           String bURName = "-";
           if (bUR != null)
           {
             bURName = bUR.getName();
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("指定购买人" + bURName);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("寄售已经成交,请等待系统处理.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else if (r == -2)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "VIP3玩家才可以寄售商品");
       RequestProcess.sendCancelQRTN(rps);
     }
     else if (r == -22)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您的金砖借款尚未还清,暂时不能使用此功能.");
     }
     else if (r == -77)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您需要达到50级后才可以使用寄售功能");
     }
     else
     {
       flag = false;
       req.setP1(0);
       RequestProcess.sendMsgBox(rps, "寄售商品已成交或已撤销");
       send_pawn_edit(req, rps, ses);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_pawn_index(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     boolean flag = true;
     int pageid = req.getP5();
 
     gpPack.setPage_id(2077);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("当铺");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SiteBean site = User.getUserCurSite(ses.getSid());
     VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
     if(vip.getLevel()<3) {
    	 RequestProcess.sendMsgBox(rps, "VIP3的玩家才可以购买贵重品!");
    	 return 1;
     }
	 if(User.getLvl(ses.getRoleid())<50) {
    	 RequestProcess.sendMsgBox(rps, "50级的玩家才可以购买贵重品!");
    	 return 1;
     }
     if (site.existShop())
     {
       if (SanGuoUtil.SYS_IS_BUSY)
       {
         RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
       }
       else
       {
         ArrayList list = PawnshopLogic.getPawnList();
 
         int N = 0;
         if (list.size() % 100 > 0)
         {
           N = list.size() / 100;
           N++;
         } else {
           N = list.size() / 100;
         }
 
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("更多");
           gpibean.setAct_id(2077);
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
           gpibean.setContent("暂时没有寄售商品");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             PawnBean bean = (PawnBean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(i + 1 + ":" + bean.getThing_name());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent(bean.getGold() + "金");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("购买");
             gpibean.setIs_NewLine(0);
             gpibean.setP1(bean.getRole_id());
             gpibean.setAct_id(2100);
             gpibean.setP2(3);
             gpPack.list.add(gpibean);
           }
 
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("1.寄售使用交易货币为金砖");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("2.如不指定购买人则所有玩家都可以交易");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("3.只可以寄售装备、宝石、仙宠，普通物品不可寄售");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("提示:只有当铺交易才受系统保护,玩家私下交易产生纠纷系统概不负责.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
     else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起,此地没有当铺!");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_loan_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     RequestProcess.sendMsgBox(rps, "该功能暂未开放,敬请期待.");
     return 1;
   }
 
   public static int send_loan_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     RequestProcess.sendMsgBox(rps, "该功能暂未开放,敬请期待.");
     return 1;
   }
 
   public static int send_loan_repay(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(2079);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("还金砖");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SiteBean site = User.getUserCurSite(ses.getSid());
     if (site.existShop())
     {
       if (((User.getLvl(ses.getSid()) >= 30) || (User.getTransformTimes(User.getRoleType(ses.getSid())) > 0)) && (Mine_Logic.hasPay10000(ses.getRoleid())))
       {
         LoanAccBean laBean = LoanLogic.getUserLoanInfo(User.getRoleId(ses.getSid()));
 
         if ((laBean == null) || (laBean.getLoan_gold() == 0))
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您目前不需要还金砖");
         }
         else
         {
           if (laBean.getDay() < 3)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("您当前信用" + laBean.getCredit() + ",本次还金砖后可以增加10信用.");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("本次需还" + laBean.getLoan_gold() + "金");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("确定还金砖");
           gpibean.setAct_id(2101);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("1.三天内偿还只需要1%利息.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("2.超过3天后每天会产生1%利息,因此您借用后请尽快偿还.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("3.每次按期3天内偿还可以获得信用加分,以后能获得更高的借金砖额度.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
       else if ((User.getLvl(ses.getSid()) < 30) && (User.getRoleType(ses.getSid()) < 10))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的等级不满30级,不能使用金砖借用功能!");
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "只有充值过10000金砖玩家才可使用金砖借用!");
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起,此地没有当铺!");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_loan_repay_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     boolean flag = true;
 
     gpPack.setPage_id(2101);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("还金砖");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existShop())
     {
       int r = 0;
       if (((User.getLvl(ses.getSid()) >= 30) || (User.getTransformTimes(User.getRoleType(ses.getSid())) > 0)) && (Mine_Logic.hasPay10000(ses.getRoleid())))
       {
         LoanAccBean laBean = LoanLogic.getUserLoanInfo(User.getRoleId(ses.getSid()));
 
         if ((laBean == null) || (laBean.getLoan_gold() == 0))
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您目前不需要还金砖");
         }
         else if (FluctuantCache.getInstance().getCacheObject("JspBusy|" + ses.getRoleid()) != null)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试!");
         }
         else
         {
           FluctuantCache.getInstance().putCacheObject("JspBusy|" + ses.getRoleid(), "1");
 
           r = LoanLogic.do_repay(User.getRoleId(ses.getSid()), User.getLvl(ses.getSid()));
           FluctuantCache.getInstance().terminateCacheObject("JspBusy|" + ses.getRoleid());
         } 
         } else { 
         switch (r)
         {
         case 1:
           flag = false;
           RequestProcess.sendMsgBox(rps, "您成功还清了所借的金砖");
           RequestProcess.sendCancelQRTN(rps);
           break;
         case 2:
           flag = false;
           RequestProcess.sendMsgBox(rps, "您成功还清了所借的金砖,信用额度增加了10.");
           RequestProcess.sendCancelQRTN(rps);
           break;
         case -6:
           flag = false;
           RequestProcess.sendMsgBox(rps, "您目前的金砖不足");
           break;
         case -9:
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
           break;
         default:
           if ((User.getLvl(ses.getSid()) < 35) && (User.getRoleType(ses.getSid()) < 10))
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "您的等级不满30级,不能使用金砖借用功能!");
           }
           else
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "只有充值过10000金砖玩家才可使用金砖借用!"); } 
           break;
         }
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起,此地没有当铺!");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_selectarming(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int pageid = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(2102);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("装备");
 
     gpPack.setImgId(0);
     gpPack.setPage_style(2);
     gpPack.setPage_tab(1);
 
     gpPack.setRtn_act_id(2076);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int type = req.getP1();
 
     if ((type < 1) || (type > 3)) {
       type = 1;
     }
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.article_jishou(req, rps, ses);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_selectstone(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int pageid = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(2089);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("矿石");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(2076);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     PawnBean userPawn = PawnshopLogic.getPawnBy_RoleID(ses.getRoleid());
 
     if ((userPawn == null) || (userPawn.getState() != 0))
     {
       req.setP1(0);
       send_pawn_edit(req, rps, ses);
       return 1;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("装备");
     gpibean.setAct_id(2102);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("矿石");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("仙宠");
     gpibean.setAct_id(2090);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     ArrayList list_Stone = ArmingLogic.getUserStoneList(ses.getRoleid());
 
     int N = 0;
     if (list_Stone.size() % 100 > 0)
     {
       N = list_Stone.size() / 100;
       N++;
     } else {
       N = list_Stone.size() / 100;
     }
 
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(2089);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
 
     if (list_Stone.size() == 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("你暂时没有宝石");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       int i = start;
       if (i < list_Stone.size())
       {
         for (; (i < start + pAGE_COUNT) && (i < list_Stone.size()); i++)
         {
           StoneBean bean = (StoneBean)list_Stone.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getLevel() + "级" + bean.getName());
           gpibean.setAct_id(2099);
           gpibean.setP1(bean.getId());
           gpibean.setP2(1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("  ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择");
           gpibean.setAct_id(2094);
           gpibean.setP1(bean.getId());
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
 
   public static int send_selectcortege(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(2090);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("仙宠");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(2076);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("装备");
     gpibean.setAct_id(2102);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("矿石");
     gpibean.setAct_id(2089);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("仙宠");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     ArrayList<CortegeBean> list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
 
     if (list.size() > 0) {
       for (CortegeBean bean : list)
         if (bean.getPos() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName() + "(" + bean.getLvl() + "级)");
           gpibean.setP1(bean.getId());
           gpibean.setP2(1);
           gpibean.setAct_id(2098);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("  ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("添加");
           gpibean.setP1(bean.getId());
           gpibean.setAct_id(2095);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("你还没有仙宠");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_arming_info(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int aid = req.getP1();
     int retype = req.getP2();
     int pawn_id = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(2083);
 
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
     if (retype == 1) {
       gpPack.setRtn_act_id(2102);
     }
     if (retype == 2) {
       gpPack.setRtn_act_id(2076);
     }
     if (retype == 3) {
       gpPack.setRtn_act_id(2100);
       gpPack.setRtn_p1(pawn_id);
     }
     Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid);
 
     if (ab != null)
     {
       String[] str = ab.getXG().split(",");
       gpPack.setTitle(ab.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + ab.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (User.getShowImg(ses.getSid()) == 0)
       {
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
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("负重:" + ab.getWeight());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (!ab.getXG().equals("")) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("效果:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
         for (int i = 0; i < str.length; i++)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(20);
           gpibean.setContent("   " + str[i]);
           if (i == 0) {
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           } else {
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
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
 
       int s_bsk = 3 - ab.getXq_count();
 
       if (ab.getXq_count() > 0)
       {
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
 
       if (s_bsk == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("宝石孔:已满");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("剩余宝石孔:" + s_bsk);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("没有该装备");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_cortegeinfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     Special_Other_User_Info pack = new Special_Other_User_Info();
     int cid = req.getP1();
     int retype = req.getP2();
     int pawn_id = req.getP3();
     boolean flag = true;
 
     if (retype == 1) {
       pack.setRtn_act(2090);
     }
 
     if (retype == 2) {
       pack.setRtn_act(2076);
     }
 
     if (retype == 3) {
       pack.setRtn_act(2100);
       pack.setP1(pawn_id);
     }
     CortegeBean cortege = null;
 
     cortege = CortegeLogic.getCortege(cid);
 
     if (cortege != null) { pack.setIscortege(1);
       pack.setModeid(cortege.getResourceid());
       pack.setPage("仙宠信息");
       pack.setRoleid(cortege.getId());
       pack.setName(cortege.getName());
       pack.setLvl(cortege.getLvl());
       pack.setRoletype(cortege.getRoletype());
       pack.setTitle(NPCLogic.getNpcSort(cortege.getSort()).getName());
       pack.setHeader(cortege.getHeader());
       pack.setOnline(9);
       pack.setHp(cortege.getHp_p());
       pack.setMp(cortege.getMp_p());
       pack.setAp(cortege.getAp_p());
       pack.setSp(cortege.getSp_p());
       pack.setStyle(2);
       pack.setWood(cortege.getWood());
 
       if (cortege.getSort() == 4) {
         pack.setR(250);
         pack.setG(0);
         pack.setB(0);
       } else if (cortege.getSort() == 5) {
         pack.setR(180);
         pack.setG(180);
         pack.setB(180);
       } else if (cortege.getSort() == 3) {
         pack.setR(250);
         pack.setG(180);
         pack.setB(0);
       }
 
       ReqListBean content = new ReqListBean();
       ArrayList actionlist = new ArrayList();
       ArrayList conlist = new ArrayList();
 
       String zz_tmp = "";
       if (User.getTransformTimes(cortege.getRoletype()) > 0)
       {
         zz_tmp = "(转)";
       }
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("气血:" + cortege.getHp() + "/" + Formulary.calcNpcMaxHp(cortege.getId(), cortege.getLvl(), cortege.getHp_p(), cortege.getCzl(), cortege.getHp_ini()));
       conlist.add(content);
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("法力:" + cortege.getMp() + "/" + Formulary.calcNpcMaxMp(cortege.getLvl(), cortege.getMp_p(), cortege.getCzl(), cortege.getMp_ini()));
       conlist.add(content);
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("攻击:" + Formulary.calcNpcMaxAp(cortege.getId(), cortege.getLvl(), cortege.getAp_p(), cortege.getCzl(), cortege.getAp_ini()));
       conlist.add(content);
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("防御:" + Formulary.calcNpcDf(cortege.getHp_p(), cortege.getLvl()));
       conlist.add(content);
 
       int sp = Formulary.calcNpcMaxSp1(cortege.getId(), cortege.getCzl(), cortege.getSp_p(), cortege.getSp_ini());
 
       UserSkill skillbean = SkillLogic.getCortegeSkillID(cortege.getId());
       if ((skillbean != null) && ((skillbean.getSkillid() == 6) || (skillbean.getSkillid() == 11) || (skillbean.getSkillid() == 12) || (skillbean.getSkillid() == 5) || (skillbean.getSkillid() == 16))) {
         content = new ReqListBean();
         content.setType(0);
         content.setContent("速度:" + sp + "(-" + SanGuoUtil.floatToint(sp * 0.1F) + ")");
         conlist.add(content);
       } else {
         content = new ReqListBean();
         content.setType(0);
         content.setContent("速度:" + sp);
         conlist.add(content);
       }
 
       ArrayList<UserSkill> cortegeSkillList = SkillLogic.getCortegeAllSkill(cortege.getId());
       if ((cortegeSkillList != null) && (cortegeSkillList.size() > 0)) {
         int i = 0;
         for (UserSkill bean : cortegeSkillList) {
           content = new ReqListBean();
           content.setType(0);
           if (bean.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING)
             content.setContent("技能" + ++i + ":(化境" + bean.getGrade() + ")" + bean.getName());
           else {
             content.setContent("技能" + ++i + ":(" + bean.getGrade() + "级)" + bean.getName());
           }
           conlist.add(content);
 
           content = new ReqListBean();
           content.setType(0);
           content.setContent("熟练度:" + bean.getUseCount());
           conlist.add(content);
         }
 
       }
       else
       {
         content = new ReqListBean();
         content.setType(0);
         content.setContent("技能:无");
         conlist.add(content);
       }
 
       String type_str = "";
       switch (cortege.getBaseRoletype())
       {
       case 1:
         type_str = "佛";
         break;
       case 2:
         type_str = "仙";
         break;
       case 3:
         type_str = "妖";
       }
 
       int[] ppa = { 
         cortege.getHp_p(), cortege.getMp_p(), cortege.getAp_p(), cortege.getSp_p() };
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
 
       if (ppa[0] == cortege.getLvl() * 5)
       {
         switch (ppa_t[0])
         {
         case 0:
           content = new ReqListBean();
           content.setType(0);
           content.setContent("战斗风格:气血型");
           conlist.add(content);
           break;
         case 1:
           content = new ReqListBean();
           content.setType(0);
           content.setContent("战斗风格:法力型");
           conlist.add(content);
           break;
         case 2:
           content = new ReqListBean();
           content.setType(0);
           content.setContent("战斗风格:攻击型");
           conlist.add(content);
           break;
         case 3:
           content = new ReqListBean();
           content.setType(0);
           content.setContent("战斗风格:速度型");
           conlist.add(content);
         default:
           break;
         }
       }
       else {
         String[] t_name = { "血", "法", "攻", "速" };
         content = new ReqListBean();
         content.setType(0);
         if (ppa_t[0] == cortege.getLvl())
           content.setContent("战斗风格:无");
         else {
           content.setContent("战斗风格:" + t_name[ppa_t[0]] + t_name[ppa_t[1]] + "型");
         }
         conlist.add(content);
       }
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("成长率:" + cortege.getCzl());
       conlist.add(content);
 
       content = new ReqListBean();
       content.setType(12);
       content.setContent("初值与分点情况");
       conlist.add(content);
 
       String space = "";
       if (String.valueOf(cortege.getHp_ini()).length() == 1)
         space = "    ";
       else if (String.valueOf(cortege.getHp_ini()).length() == 2)
         space = "   ";
       else if (String.valueOf(cortege.getHp_ini()).length() == 3) {
         space = "  ";
       }
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("气血:" + cortege.getHp_ini() + space + "体质点:" + cortege.getHp_p());
       conlist.add(content);
 
       if (String.valueOf(cortege.getMp_ini()).length() == 1)
         space = "    ";
       else if (String.valueOf(cortege.getMp_ini()).length() == 2)
         space = "   ";
       else if (String.valueOf(cortege.getMp_ini()).length() == 3) {
         space = "  ";
       }
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("法力:" + cortege.getMp_ini() + space + "慧根点:" + cortege.getMp_p());
       conlist.add(content);
 
       if (String.valueOf(cortege.getAp_ini()).length() == 1)
         space = "    ";
       else if (String.valueOf(cortege.getAp_ini()).length() == 2)
         space = "   ";
       else if (String.valueOf(cortege.getAp_ini()).length() == 3) {
         space = "  ";
       }
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("攻击:" + cortege.getAp_ini() + space + "力量点:" + cortege.getAp_p());
       conlist.add(content);
 
       if (String.valueOf(cortege.getSp_ini()).length() == 1)
         space = "    ";
       else if (String.valueOf(cortege.getSp_ini()).length() == 2)
         space = "   ";
       else if (String.valueOf(cortege.getSp_ini()).length() == 3) {
         space = "  ";
       }
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("速度:" + cortege.getSp_ini() + space + "敏捷点:" + cortege.getSp_p());
       conlist.add(content);
 
       int count = 0;
       if (cortege.getLvl() < 30)
       {
         count = 0;
       }
       else if ((cortege.getLvl() >= 30) && (cortege.getLvl() < 60))
       {
         count = 1;
       }
       else if ((cortege.getLvl() >= 60) && (cortege.getLvl() < 90))
       {
         count = 2;
       }
       else if (cortege.getLvl() >= 90)
       {
         count = 3;
       }
 
       if (User.getTransformTimes(cortege.getRoletype()) > 0)
       {
         count = 3;
       }
 
       if (count > 0)
       {
         for (int i = 0; i < count; i++)
         {
           ArrayList list = CortegeLogic.getCortegeBooks(cid, i + 1);
           if ((list != null) && (list.size() != 0))
           {
             CortegeCimelia bean = (CortegeCimelia)list.get(0);
             if (bean.getLoc_id() > 3)
             {
               System.out
                 .println("CORTEGE ARMING DEBUG:RequestAdjutant.send_mycortegeinfo:invalid cimelia loc id.");
             }
             else
             {
               Map map = CortegeLogic.reverseCortegeBookUtil(bean.getBook_id(), 0);
               String bookname = (String)map.get("bookname");
 
               content = new ReqListBean();
               content.setType(0);
               content.setContent(bookname);
               conlist.add(content);
             }
           }
           else {
             Arming_Bean arming = CortegeArmingLogic.getCortegeArmingByLocID(cid, i + 1);
             if (arming != null)
             {
               if (arming.getLoc_id() > 3)
               {
                 System.out
                   .println("CORTEGE ARMING DEBUG:RequestAdjutant.send_mycortegeinfo:invalid arming loc id.");
               }
               else
               {
                 content = new ReqListBean();
                 content.setType(0);
                 content.setContent("宝物:" + arming.getName());
                 conlist.add(content);
               }
 
             }
             else
             {
               content = new ReqListBean();
               content.setType(0);
               content.setContent("宝物:无");
               conlist.add(content);
             }
           }
         }
       }
       Arming_Bean ab = CortegeLogic.cortegeeffect(cid);
       int[] a = new int[10];
       if (cortege != null) {
         String ss = "";
         Role role = NPCLogic.getNpcRoleType(cortege.getRoletype());
         if (role != null) {
           a[0] = Math.round(role.getKwldj() * 100.0F + ab.getK_wl());
           a[1] = Math.round(role.getKfjn() * 100.0F + ab.getK_feng());
           a[2] = Math.round(role.getKrl() * 100.0F + ab.getK_luan());
           a[3] = Math.round(role.getKwk() * 100.0F + ab.getK_wei());
           a[4] = Math.round(role.getKfs() * 100.0F + ab.getK_fa());
           a[5] = Math.round(role.getKyh() * 100.0F + ab.getK_yao());
           a[6] = Math.round(role.getKd() * 100.0F + ab.getK_du());
           a[7] = Math.round(role.getKll() * 100.0F + ab.getK_ll());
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
             ss = effect[index1] + a[index1];
           }
 
           a[index1] = 0;
           int index2 = 0;
           for (int i = 1; i < a.length; i++) {
             if (a[index2] < a[i]) {
               index2 = i;
             }
           }
           if (a[index2] != 0) {
             if (ss.length() > 0)
               ss = ss + "," + effect[index2] + a[index2];
             else {
               ss = ss + effect[index2] + a[index2];
             }
           }
         }
 
         content = new ReqListBean();
         content.setType(0);
         content.setContent("抗性:" + ss);
         conlist.add(content);
 
         if (cortege.getSort() == 3)
         {
           TalentBean talent = new TalentBean();
           talent = CortegeLogic.getTalent(cortege.getUpgrade_npc_id(), cortege.getId());
 
           int talentid = talent.getTalent_id();
 
           if (talentid == 1) {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：偷袭（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 2) {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：伤害（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 3)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：残废（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 4)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：法连（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 5)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：护体（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 6)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：伤害转移（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 7)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：流血（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 8)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("吸血：伤害转移（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 9)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("吸法：伤害转移（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 10)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("复活：伤害转移（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 11)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("风行：伤害转移（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 12)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("火行：伤害转移（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 13)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("禁法：伤害转移（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 14)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("眩目：伤害转移（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 15)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：法暴（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 16)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：反震（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 17)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：封印（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 18)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：眩晕（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 19)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：蝎毒（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 20)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：仙控（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 21)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：合击（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 22)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：双击（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 23)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：玄击（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else if (talentid == 24)
           {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：混乱（" + talent.getTalent_lvl() + "级）");
             conlist.add(content);
           }
           else {
             content = new ReqListBean();
             content.setType(0);
             content.setContent("天赋：" + talent.getTalent_name() + "(" + talent.getTalent_lvl() + "级)");
             conlist.add(content);
           }
         }
       }
       pack.setConlist(conlist);
     } else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "没有该仙宠");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(780), pack);
     }
     return 1;
   }
 
   public static int send_stone_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     int id = req.getP1();
     int retype = req.getP2();
     int pawn_id = req.getP3();
 
     gpPack.setPage_id(2099);
 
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
     if (retype == 1) {
       gpPack.setRtn_act_id(2102);
     }
 
     if (retype == 2) {
       gpPack.setRtn_act_id(2076);
     }
 
     if (retype == 3) {
       gpPack.setRtn_act_id(2100);
       gpPack.setRtn_p1(pawn_id);
     }
     StoneBean stone_bean = ArmingLogic.getStoneBeanByID(id);
 
     if (stone_bean != null)
     {
       gpPack.setTitle(stone_bean.getName());
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + stone_bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (User.getShowImg(ses.getSid()) == 0)
       {
         gpPack.setImgPath("is_" + stone_bean.getType() + ".sgp");
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("等级:" + stone_bean.getLevel());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String tmpS = "+" + stone_bean.getK_Val();
       if ((stone_bean.getK_type() >= 12) && (stone_bean.getK_type() <= 15))
       {
         tmpS = tmpS + "点";
       }
 
       String kstr = "";
       if (stone_bean.getK_type() < 8)
       {
         kstr = StoneBean.K_TYPE_NAME[stone_bean.getK_type()] + tmpS;
       }
       else
       {
         kstr = StoneBean.K_TYPE_NAME[stone_bean.getK_type()] + tmpS;
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果:" + kstr);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("介绍:可镶嵌于" + stone_bean.getXQ_Str() + "上");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_addarming(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int armingid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(2092);
 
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
 
     Arming_Bean bean = ArmingLogic.getArmingBeanByID(armingid, ses.getRoleid());
     if ((bean != null) && (bean.getIs_lock() == 0) && (bean.getBd_arming() == 0))
     {
       PawnBean userPawn = PawnshopLogic.getPawnBy_RoleID(ses.getRoleid());
       if ((userPawn != null) && (userPawn.getState() == 0))
       {
         if (LockLogic.isLock(ses.getRoleid(), armingid, 2))
         {
           req.setP1(armingid);
           RequestInn.send_inn_arming_lock(req, rps, ses);
           return 1;
         }
         if (bean.getName().lastIndexOf("(绑)") > -1)
         {
           RequestProcess.sendMsgBox(rps, "添加失败,绑定物品无法寄售");
           req.setP1(0);
           send_pawn_edit(req, rps, ses);
           return 1;
         }
 
         if ((ArmingShopDAO.de_User_Arming(armingid, ses.getRoleid()) == 1) && (PawnshopLogic.addNewPawnThing(ses.getRoleid(), 2, armingid, bean.getName()) == 1))
         {
           req.setP1(0);
           send_pawn_edit(req, rps, ses);
           return 1;
         }
 
       }
 
     }
 
     if ((bean != null) && (bean.getIs_lock() == 1))
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "此装备不能出售");
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "商品添加失败");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_addstone(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int stoneid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(2094);
 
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
 
     StoneBean bean = ArmingLogic.getStoneBeanByID(stoneid, ses.getRoleid());
     if (bean != null)
     {
       PawnBean userPawn = PawnshopLogic.getPawnBy_RoleID(ses.getRoleid());
 
       if ((userPawn != null) && (userPawn.getState() == 0))
       {
         if ((ArmingLogic.delUserStone(stoneid, ses.getRoleid()) == 1) && (PawnshopLogic.addNewPawnThing(ses.getRoleid(), 5, stoneid, bean.getLevel() + "级" + bean.getName()) == 1))
         {
           ArmingDAO.save_stone_log(ses.getRoleid(), stoneid, bean.getLevel(), 21);
           req.setP1(0);
           send_pawn_edit(req, rps, ses);
           return 1;
         }
 
       }
 
     }
 
     flag = false;
     RequestProcess.sendMsgBox(rps, "商品添加失败");
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_addcortege(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int cortegeid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(2095);
 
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
 
     CortegeBean bean = CortegeLogic.getMyCortege(ses.getRoleid(), cortegeid);
     if (bean != null)
     {
       PawnBean userPawn = PawnshopLogic.getPawnBy_RoleID(ses.getRoleid());
 
       if ((userPawn != null) && (userPawn.getState() == 0) && 
         (bean.getState() == 0))
       {
         if (LockLogic.isLock(ses.getRoleid(), cortegeid, 1))
         {
           req.setP1(cortegeid);
           req.setP2(0);
           req.setP_str1("");
           RequestInn.send_inn_cortege_lock(req, rps, ses);
           return 1;
         }
 
         List<Arming_Bean> arming_list = CortegeArmingLogic.getCortegeArmingList(cortegeid);
         if (arming_list != null)
         {
           for (Arming_Bean arming : arming_list)
           {
             if (LockLogic.isLock(ses.getRoleid(), arming.getId(), 2))
             {
               req.setP3(arming.getId());
               RequestInn.send_inn_cortege_lock(req, rps, ses);
               return 1;
             }
           }
         }
         if (PawnshopLogic.addNewPawnThing(ses.getRoleid(), 3, cortegeid, bean.getName() + "(" + bean.getLvl() + "级)") == 1)
         {
           CortegeLogic.updateCortegeRoleID(ses.getRoleid(), 1000, cortegeid, 2);
           req.setP1(0);
           send_pawn_edit(req, rps, ses);
           return 1;
         }
 
       }
 
     }
 
     flag = false;
     RequestProcess.sendMsgBox(rps, "商品添加失败");
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_select_role(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int type = req.getP1();
     String buy_user = "";
     if (type != 1) {
       buy_user = req.getP_str1();
     }
 
     boolean flag = true;
 
     gpPack.setPage_id(2081);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(2076);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     PawnBean userPawn = PawnshopLogic.getPawnBy_RoleID(ses.getRoleid());
 
     int r = 0;
     int buy_user_id = 0;
     boolean existUser = false;
 
     if ((userPawn != null) && (userPawn.getState() == 0))
     {
       if ((buy_user != null) && (!buy_user.equals("")))
       {
         try
         {
           buy_user_id = Integer.parseInt(buy_user);
           if (User.loadUserRole(buy_user_id) != null)
             existUser = true;
         }
         catch (NumberFormatException e) {
           buy_user_id = SanGuoLogic.getUserIdByName(buy_user);
           if (buy_user_id > 0) {
             existUser = true;
           }
         }
       }
 
       if (existUser)
       {
         r = PawnshopLogic.set_pawn_buy_user(ses.getRoleid(), buy_user_id);
         if (r == 1)
         {
           req.setP1(0);
           req.setP_str1("");
           send_pawn_edit(req, rps, ses);
           return 1;
         }
       }
       else
       {
         r = -7;
       }
 
     }
 
     if ((userPawn != null) && (userPawn.getState() == 0))
     {
       if ((buy_user == null) || (buy_user.equals("")))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("购买人ID或昵称");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(30);
         gpibean.setContent("");
         gpibean.setP1(8);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确定");
         gpibean.setAct_id(2081);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean); 
       }
 
     }
 
     switch (r)
     {
     case 1:
       break;
     case -7:
       flag = false;
       RequestProcess.sendMsgBox(rps, "指定买家不存在");
       break;
     case -9:
       flag = false;
       RequestProcess.sendMsgBox(rps, "操作失败,请稍后再试.");
     default:
       
 
       flag = false;
       req.setP1(0);
       RequestProcess.sendMsgBox(rps, "寄售商品已成交或已撤销");
       send_pawn_edit(req, rps, ses);
       break;
     }
 
     label486: if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_pawn_cancel(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int act = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(2085);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("当铺");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(2076);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     PawnBean userPawn = PawnshopLogic.getPawnBy_RoleID(ses.getRoleid());
 
     int r = 0;
     if (act == 1)
     {
       if ((userPawn == null) || (userPawn.getState() == 0))
       {
         r = -6;
       }
       else if (userPawn.getState() == 1)
       {
         r = PawnshopLogic.pawn_do_cancel(ses.getRoleid());
       }
       else
       {
         r = -5;
       }
 
     }
 
     if ((userPawn != null) && (userPawn.getState() == 1))
     {
       if (act == 1)
       {
         switch (r)
         {
         case 1:
           flag = false;
           RequestProcess.sendMsgBox(rps, "寄售已成功撤销");
           req.setP1(0);
           send_pawn_edit(req, rps, ses);
 
           break;
         case -5:
           flag = false;
           RequestProcess.sendMsgBox(rps, "此寄售已成交,不能撤销");
           break;
         case -6:
           flag = false;
           RequestProcess.sendMsgBox(rps, "没有寄售商品,不能撤销");
           break;
         case -9:
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
         default:
           break;
         }
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox_Sel(rps, "是否决定撤销寄售?", "撤销", 2085, 1, 0, 0, 0, 0);
       }
     }
     else
     {
       flag = false;
       req.setP1(0);
       RequestProcess.sendMsgBox(rps, "寄售商品已成交或已撤销");
       send_pawn_edit(req, rps, ses);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_pawn_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int pawn_id = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(2100);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("当铺");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(2077);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     PawnBean userPawn = PawnshopLogic.getPawnBy_RoleID(pawn_id);
 
     if ((userPawn != null) && (userPawn.getState() == 1))
     {
       UserRole ur = TempLogic.getUserRoleBuf(userPawn.getRole_id());
       if (ur != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("寄售人:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(ur.getName());
         gpibean.setP1(userPawn.getRole_id());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("寄售时间:" + userPawn.getDay());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       switch (userPawn.getThing_type())
       {
       case 3:
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent(userPawn.getThing_name());
         gpibean.setP1(userPawn.getThing_id());
         gpibean.setP2(3);
         gpibean.setP3(pawn_id);
         gpibean.setAct_id(2098);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         break;
       case 2:
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent(userPawn.getThing_name());
         gpibean.setP1(userPawn.getThing_id());
         gpibean.setP2(3);
         gpibean.setP3(pawn_id);
         gpibean.setAct_id(2083);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         break;
       case 5:
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent(userPawn.getThing_name());
         gpibean.setP1(userPawn.getThing_id());
         gpibean.setP2(3);
         gpibean.setP3(pawn_id);
         gpibean.setAct_id(2099);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       case 4:
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("价格:" + userPawn.getGold() + "金");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (userPawn.getBuy_roleid() > 0)
       {
         UserRole bUR = TempLogic.getUserRoleBuf(userPawn.getBuy_roleid());
         String bURName = "-";
         if (bUR != null)
         {
           bURName = bUR.getName();
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("指定购买人:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bURName);
         gpibean.setP1(userPawn.getBuy_roleid());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确认购买");
       gpibean.setP1(userPawn.getRole_id());
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(2096);
       gpPack.list.add(gpibean);
     }
     else
     {
       flag = false;
       req.setP1(0);
       RequestProcess.sendMsgBox(rps, "寄售商品已成交或已撤销");
       send_pawn_index(req, rps, ses);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_pawn_buy(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int pawn_id = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(2096);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("当铺");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(2100);
 
     gpPack.setRtn_p1(pawn_id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     PawnBean userPawn = PawnshopLogic.getPawnBy_RoleID(pawn_id);
     VipRoleInfo vip = null;
     if (User.getLvl(ses.getSid()) < 40) {
       vip = VipLogic.getUserVipInfo(ses.getRoleid());
     }
 
     if ((userPawn != null) && (userPawn.getState() == 1))
     {
       LoanAccBean laBean = LoanLogic.getUserLoanInfo(ses.getRoleid());
       if (userPawn.getRole_id() == ses.getRoleid())
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您不能购买自己寄售的商品");
       }
       else if ((laBean != null) && (laBean.getLoan_gold() > 0))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的金砖借款尚未还清,暂时不能使用此功能.");
       }
       else if ((userPawn.getBuy_roleid() > 0) && (userPawn.getBuy_roleid() != ses.getRoleid()))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "对不起,你不是此寄售商品的指定买家.");
       }
       else if ((User.getLvl(ses.getSid()) < 40) && (User.getRoleType(ses.getSid()) < 10) && ((vip == null) || ((vip != null) && (vip.getLevel() < 3))))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "对不起,你需要达到40级VIP3才能购买寄售商品.");
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(userPawn.getThing_name());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("寄售价格:" + userPawn.getGold() + "金");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("输入卖家价格完成交易");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(35);
         gpibean.setContent("");
         gpibean.setP1(5);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确定");
         gpibean.setP1(pawn_id);
         gpibean.setAct_id(2097);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       flag = false;
       req.setP1(0);
       RequestProcess.sendMsgBox(rps, "寄售商品已成交或已撤销");
       send_pawn_edit(req, rps, ses);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_pawn_buy_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     boolean flag = true;
     int pawn_id = req.getP1();
     int confirmmoney = 0;
     try {
       confirmmoney = Integer.parseInt(req.getP_str1());
     } catch (Exception e) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "请注意输入的格式");
     }
 
     gpPack.setPage_id(2097);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("跳蚤市场");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     PawnBean userPawn = PawnshopLogic.getPawnBy_RoleID(pawn_id);
 
     int r = 0;
 
     if ((userPawn != null) && (userPawn.getState() == 1))
     {
       VipRoleInfo vip = null;
       if (User.getLvl(ses.getSid()) < 40) {
         vip = VipLogic.getUserVipInfo(ses.getRoleid());
       }
       LoanAccBean laBean = LoanLogic.getUserLoanInfo(ses.getRoleid());
       if (userPawn.getRole_id() == ses.getRoleid())
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您不能购买自己摊位的商品");
       }
       else if ((User.getLvl(ses.getSid()) < 15) && ((vip == null) || ((vip != null) && (vip.getLevel() < 3))))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "对不起,寄售商品暂不对未满15级且VIP2以下玩家开放.");
       }
       else if ((laBean != null) && (laBean.getLoan_gold() > 0))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的金砖借款尚未还清,暂时不能使用此功能.");
       }
       else if ((userPawn.getBuy_roleid() > 0) && (userPawn.getBuy_roleid() != ses.getRoleid()))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "对不起,你不是此寄售商品的指定买家.");
       }
       else if ((User.getLvl(ses.getSid()) < 40) && (User.getRoleType(ses.getSid()) < 10) && ((vip == null) || ((vip != null) && (vip.getLevel() < 3))))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "对不起,你需要达到40级或VIP3后才能购买寄售商品.");
       }
       else if (FluctuantCache.getInstance().getCacheObject("JspBusy|" + ses.getRoleid()) != null)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试!");
       }
       else
       {
         FluctuantCache.getInstance().putCacheObject("JspBusy|" + ses.getRoleid(), "1");
 
         if (confirmmoney == userPawn.getGold())
         {
           synchronized (String.valueOf(ses.getRoleid()).intern()) {
             if (TempLogic.getUserGold(ses.getRoleid()) >= confirmmoney)
             {
               if (ses.getAttribute("cost_time") != null) {
                 long time = ((Long)ses.getAttribute("cost_time")).longValue();
                 if (System.currentTimeMillis() - time < 5000L) {
                   RequestProcess.sendMsgBox(rps, "操作太快,请稍后再试");
                   return 1;
                 }
               }
 
               if (TempLogic.userAddGold(ses.getRoleid(), -userPawn.getGold(), 65, 0, 0) == 1) {
                 ses.setAttribute("cost_time", Long.valueOf(System.currentTimeMillis()));
 
                 r = PawnshopLogic.pawn_do_buy(userPawn, ses.getRoleid());
 
                 if (r == 1)
                 {
                   ChatLogic.addPrivateChat(1000, "系统", userPawn.getRole_id(), "", "您寄售的商品已被成功售出,30分钟后资金将会到账");
 
                   ChatLogic.addPrivateChat(1000, "系统", ses.getRoleid(), "", "您成功以" + userPawn.getGold() + "金的价格购得" + userPawn.getThing_name() + ",贵重物品交易需要服务器端认证,大约30分钟后您将会收到商品.");
 
                   flag = false;
                   RequestProcess.sendMsgBox(rps, "您成功以" + userPawn.getGold() + "金的价格购得" + userPawn.getThing_name() + ",贵重物品交易需要服务器端认证,大约30分钟后您将会收到商品.");
                 }
               }
             }
             else
             {
               flag = false;
               RequestProcess.sendMsgBox(rps, "您的资金不足,无法购买此商品.");
             }
           }
 
         }
 
         flag = false;
         RequestProcess.sendMsgBox(rps, "您输入价格与实际价格不符,请重新输入.");
 
         FluctuantCache.getInstance().terminateCacheObject("JspBusy|" + ses.getRoleid());
       }
 
     }
     else
     {
       flag = false;
       req.setP1(0);
       RequestProcess.sendMsgBox(rps, "寄售商品已成交或已撤销");
       send_pawn_edit(req, rps, ses);
     }
 
     if (r == 1)
     {
       send_pawn_index(req, rps, ses);
     }
     else
     {
       req.setP1(pawn_id);
       send_pawn_info(req, rps, ses);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestPawnshop
 * JD-Core Version:    0.6.2
 */