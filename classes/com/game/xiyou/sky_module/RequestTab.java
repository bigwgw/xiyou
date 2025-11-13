 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.ArmingIncAttValueTemp;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.Armingsuit;
 import com.game.xiyou.bean.Attachment;
 import com.game.xiyou.bean.BaiShiBean;
 import com.game.xiyou.bean.BankLogBean;
 import com.game.xiyou.bean.Commentary;
 import com.game.xiyou.bean.Contacts;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.DaxiaoBean;
 import com.game.xiyou.bean.DialogAction;
 import com.game.xiyou.bean.Game_caiquan;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.HorseBean;
 import com.game.xiyou.bean.HorseType;
 import com.game.xiyou.bean.HouseBean;
 import com.game.xiyou.bean.JinQuanBean;
 import com.game.xiyou.bean.LoanAccBean;
 import com.game.xiyou.bean.MailBean;
 import com.game.xiyou.bean.MateMemBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.MyReligion_Bean;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.NPCMercenary;
 import com.game.xiyou.bean.NpcDialog;
 import com.game.xiyou.bean.NpcSort;
 import com.game.xiyou.bean.Order_Bean;
 import com.game.xiyou.bean.Order_Stat_Bean;
 import com.game.xiyou.bean.PlayerMercenary;
 import com.game.xiyou.bean.Religion_Bean;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.SiteNPC;
 import com.game.xiyou.bean.StallBean;
 import com.game.xiyou.bean.StallThingBean;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.TitleBean;
 import com.game.xiyou.bean.UserHasArmingSuit;
 import com.game.xiyou.bean.UserInfo;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserMission;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.bean.VersionInfo;
 import com.game.xiyou.bean.VipRoleGetCortege;
 import com.game.xiyou.bean.VipRoleGetPrize;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.bean.YearBean;
 import com.game.xiyou.db.CortegeDAO;
 import com.game.xiyou.db.LockDAO;
 import com.game.xiyou.db.SchoolDAO;
 import com.game.xiyou.fight.ArenaSessionManager;
 import com.game.xiyou.fight.SectFightManager;
 import com.game.xiyou.fight.SkillEffect;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.ArmingShopLogic;
 import com.game.xiyou.logic.BankLogic;
 import com.game.xiyou.logic.BourseLogic;
 import com.game.xiyou.logic.CommentaryLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.ForgeLogic;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.GameLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HorseLogic;
 import com.game.xiyou.logic.HouseLogic;
 import com.game.xiyou.logic.InnLogic;
 import com.game.xiyou.logic.LoanLogic;
 import com.game.xiyou.logic.LockLogic;
 import com.game.xiyou.logic.MailLogic;
 import com.game.xiyou.logic.MateLogic;
 import com.game.xiyou.logic.Mercenary_Logic;
 import com.game.xiyou.logic.Mine_Logic;
 import com.game.xiyou.logic.Mission;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.PubLogic;
 import com.game.xiyou.logic.ReligionLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SchoolLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.Stall_Logic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.TitleLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_TAB;
 import com.game.xiyou.mtk.logic.xyLogin_Logic;
 import com.sjgo5.forum.Util;
 import com.skymobi.handler.SkymobiHandler;
 import java.io.PrintStream;
 import java.text.ParseException;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Date;
 import java.util.Enumeration;
 import java.util.List;
 import java.util.Random;
 
 public class RequestTab
 {
   public static ArrayList<GLN_TAB> hospital_buy_medicinal_tab(SanguoRequest req, SanguoResponse rps, Session ses, SiteBean site)
   {
     ArrayList hplist = null;
     ArrayList mplist = null;
     ArrayList list = null;
     ArrayList mygoods = null;
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
 
     hplist = BourseLogic.getShopGoodsList(1, site.getId(), 1);
     mplist = BourseLogic.getShopGoodsList(2, site.getId(), 1);
     int pageid = req.getP5();
     int pid = 0;
     for (int k = 0; k < 3; k++) {
       if (k == 0) {
         list = hplist;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(2);
         tab.setPage_style(9);
         tab.setTitle("补气血药");
       } else if (k == 1) {
         list = mplist;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(2);
         tab.setPage_style(9);
         tab.setTitle("补法力药");
       } else {
         mygoods = BourseLogic.getUserSellGoodsList(ses.getRoleid(), 1, site.getId());
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(2);
         tab.setPage_style(9);
         tab.setTitle("回收药品");
       }
       if (k != 2)
       {
         if (list.size() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("暂时没有可供应的商品");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
           tab.list.add(gpibean);
         }
         else
         {
           int N = 0;
           if (list.size() % 80 > 0)
           {
             N = list.size() / 80;
             N++;
           } else {
             N = list.size() / 80;
           }
           if (k == 0)
             pid = pageid;
           else {
             pid = pageid;
           }
 
           if (pid >= N) {
             pid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2 = new GLN_Page_Item_Bean();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(5500);
             if (k == 0)
               act.setP1(1);
             else {
               act.setP1(2);
             }
             act.setP5(pid);
             gpibean.button.add(act);
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 80;
           int start = pAGE_COUNT * pid;
 
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             Goods_Bean bean = (Goods_Bean)list.get(i);
             gpibean = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2 = new GLN_Page_Item_Bean();
             gpibean2.setType(10);
             gpibean2.setContent(bean.getName() + "(" + bean.getBuy_price() + "两)");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("购买");
             act.setAct_id(1243);
             act.setP1(bean.getId());
             if (k == 0)
               act.setP2(1);
             else if (k == 1) {
               act.setP2(2);
             }
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(1242);
             act.setP1(bean.getId());
             if (k == 0)
               act.setP2(1);
             else if (k == 1) {
               act.setP2(2);
             }
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
         }
         tablist.add(tab);
       } else {
         if (mygoods.size() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("暂时没有可供应的商品");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
           tab.list.add(gpibean);
         }
         else
         {
           int N = 0;
           if (mygoods.size() % 80 > 0)
           {
             N = mygoods.size() / 80;
             N++;
           } else {
             N = mygoods.size() / 80;
           }
 
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean.setRow_id(pageid + 1);
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(5500);
             act.setP1(3);
             act.setP5(pageid);
             gpibean.button.add(act);
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 80;
           int start = pAGE_COUNT * pageid;
 
           for (int i = start; (i < start + pAGE_COUNT) && (i < mygoods.size()); i++)
           {
             MyGoodsBean bean = (MyGoodsBean)mygoods.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean.setRow_id(bean.getId());
             gpibean2.setType(10);
             gpibean2.setContent(bean.getName() + "(" + bean.getNum() + ")");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("出售");
             act.setAct_id(1247);
             act.setP1(bean.getId());
             act.setP2(2);
             act.setP3(3);
             gpibean.button.add(act);
             tab.list.add(gpibean);
           }
         }
         tablist.add(tab);
       }
     }
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> bank_gold_business(final SanguoRequest req, final SanguoResponse rps, final Session ses, final SiteBean site) {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
       GLN_TAB tab = new GLN_TAB();
       final ArrayList<GLN_TAB> tablist = new ArrayList<GLN_TAB>();
       ArrayList<GLN_Page_Item_Bean> itemlist = new ArrayList<GLN_Page_Item_Bean>();
       GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
       String tStr = "";
       int type = req.getP1();
       if (type < 1 || type > 3) {
           type = 1;
       }
       if (type == 1) {
           tStr = "供货";
           final int[] low = BankLogic.getGoldLowPrice_Coutn_buy();
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(1);
           tab.setPage_style(9);
           tab.setTitle("出售金砖");
           if (low[0] <= 0) {
               low[0] = 300;
           }
           if (SanGuoUtil.has_bank_999 && low[0] > 999) {
               low[0] = 999;
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("当前价格:" + low[0] + "两");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(String.valueOf(tStr) + "价格:");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(35);
           gpibean.setContent(new StringBuilder(String.valueOf(low[0])).toString());
           gpibean.setP1(3);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(String.valueOf(tStr) + "数量:");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(35);
           gpibean.setContent("1");
           gpibean.setP1(3);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("确定" + tStr);
           gpibean.setAct_id(1463);
           gpibean.setP1(2);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("金砖供求信息");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           final ArrayList<Order_Stat_Bean> list = (ArrayList<Order_Stat_Bean>)BankLogic.getGoldOrderStatInfoList();
           boolean hasS = false;
           int show_count_str = 0;
           for (int i = 0; i < list.size(); ++i) {
               final Order_Stat_Bean ob = list.get(i);
               String ss = "";
               if (ob.getType() == 1 && !hasS) {
                   ss = "*";
                   hasS = true;
               }
               show_count_str = 1;
               if (ob.getCount() > 100000 || ob.getPrice() > 900) {
                   show_count_str = 2;
               }
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(String.valueOf(ss) + ob.getPrice() + "两(" + ((ob.getType() == 0) ? "求" : "供"));
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
               if (show_count_str == 1) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(76);
                   gpibean.setContent(String.valueOf(ob.getCount()) + "个");
                   gpibean.setAct_id(1464);
                   gpibean.setP1(ob.getType());
                   gpibean.setP2(ob.getPrice());
                   gpibean.setP3(type);
                   gpibean.setIs_NewLine(0);
                   tab.list.add(gpibean);
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent(")");
                   gpibean.setIs_NewLine(0);
                   tab.list.add(gpibean);
               }
               if (show_count_str == 2) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent("大量)");
                   gpibean.setIs_NewLine(0);
                   tab.list.add(gpibean);
               }
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("声明:金银供求价格完全由玩家的自由交易产生与官方无关");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           tablist.add(tab);
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("求购金砖");
           tab.setAct_id(1455);
           tab.setP1(2);
           tablist.add(tab);
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("订单记录");
           tab.setAct_id(1455);
           tab.setP1(3);
           tablist.add(tab);
       }
       else if (type == 2) {
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("出售金砖");
           tab.setAct_id(1455);
           tab.setP1(1);
           tablist.add(tab);
           tStr = "求购";
           final int[] low = BankLogic.getGoldLowPrice_Coutn_buy();
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(1);
           tab.setPage_style(9);
           tab.setTitle("求购金砖");
           if (low[0] <= 0) {
               low[0] = 5000;
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("当前价格:" + low[0] + "两");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(String.valueOf(tStr) + "价格:");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(35);
           gpibean.setContent(new StringBuilder(String.valueOf(low[0])).toString());
           gpibean.setP1(8);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(String.valueOf(tStr) + "数量:");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(35);
           gpibean.setContent("1");
           gpibean.setP1(3);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("确定" + tStr);
           gpibean.setAct_id(1463);
           gpibean.setP1(1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("金砖供求信息");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           final ArrayList<Order_Stat_Bean> list = (ArrayList<Order_Stat_Bean>)BankLogic.getGoldOrderStatInfoList();
           boolean hasS = false;
           int show_count_str = 0;
           for (int i = 0; i < list.size(); ++i) {
               final Order_Stat_Bean ob = list.get(i);
               String ss = "";
               if (ob.getType() == 1 && !hasS) {
                   ss = "*";
                   hasS = true;
               }
               show_count_str = 1;
               if (ob.getCount() > 100000) {
                   show_count_str = 2;
               }
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(String.valueOf(ss) + ob.getPrice() + "两(" + ((ob.getType() == 0) ? "求" : "供"));
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
               if (show_count_str == 1) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(76);
                   gpibean.setContent(String.valueOf(ob.getCount()) + "个");
                   gpibean.setAct_id(1464);
                   gpibean.setP1(ob.getType());
                   gpibean.setP2(ob.getPrice());
                   gpibean.setP3(type);
                   gpibean.setIs_NewLine(0);
                   tab.list.add(gpibean);
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent(")");
                   gpibean.setIs_NewLine(0);
                   tab.list.add(gpibean);
               }
               if (show_count_str == 2) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent("大量)");
                   gpibean.setIs_NewLine(0);
                   tab.list.add(gpibean);
               }
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("声明:金银供求价格完全由玩家的自由交易产生与官方无关");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           tablist.add(tab);
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("订单记录");
           tab.setAct_id(1455);
           tab.setP1(3);
           tablist.add(tab);
       }
       else if (type == 3) {
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("出售金砖");
           tab.setAct_id(1455);
           tab.setP1(1);
           tablist.add(tab);
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("求购金砖");
           tab.setAct_id(1455);
           tab.setP1(2);
           tablist.add(tab);
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(2);
           tab.setPage_style(9);
           tab.setTitle("订单记录");
           ArrayList<Order_Bean> list2 = null;
           list2 = (ArrayList<Order_Bean>)BankLogic.getMyGoldOrderList(ses.getRoleid());
           int N = 0;
           if (list2.size() % 80 > 0) {
               N = list2.size() / 80;
               ++N;
           }
           else {
               N = list2.size() / 80;
           }
           int pageid = req.getP5();
           if (pageid >= N) {
               pageid = 0;
           }
           if (N > 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent("更多");
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               act = new GLN_List_Page_Item_Bean();
               act.setName("更多");
               act.setAct_id(1455);
               act.setP1(3);
               act.setP5(pageid + 1);
               gpibean.button.add(act);
               tab.list.add(gpibean);
           }
           final int pAGE_COUNT = 80;
           final int start = pAGE_COUNT * pageid;
           if (list2.size() == 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent("暂时没有订单信息");
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               tab.list.add(gpibean);
           }
           else {
               for (int j = start; j < start + pAGE_COUNT && j < list2.size(); ++j) {
                   final Order_Bean bean = list2.get(j);
                   String oState = "";
                   switch (bean.getState()) {
                       case 0: {
                           oState = "未成交";
                           break;
                       }
                       case 1: {
                           oState = "部分成交";
                           break;
                       }
                       case 2: {
                           oState = "已成交";
                           break;
                       }
                       case 3: {
                           oState = "撤单";
                           break;
                       }
                   }
                   if (bean.getShop_type() == 2) {
                       tStr = "出售";
                   }
                   else {
                       tStr = "求购";
                   }
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   if (bean.getState() == 3) {
                       gpibean2.setType(20);
                   }
                   else if (bean.getState() == 2) {
                       gpibean2.setType(12);
                   }
                   else if (bean.getState() == 1) {
                       gpibean2.setType(13);
                   }
                   else {
                       gpibean2.setType(10);
                   }
                   gpibean2.setContent(String.valueOf(bean.getDay()) + "日" + bean.getPrice() + "两" + tStr + "金砖" + bean.getCount() + "个(" + oState + ")");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("查看");
                   act.setAct_id(1465);
                   act.setP1(bean.getId());
                   act.setP2(bean.getShop_type());
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
           }
           tablist.add(tab);
       }
       return tablist;
   }
 
   public static ArrayList<GLN_TAB> inn_goods_save(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     ArrayList list_Stone = new ArrayList();
     int type = req.getP1();
     int pageid = req.getP5();
     String str = "";
 
     if ((type < 1) || (type > 5)) {
       type = 1;
     }
 
     if (type == 1) {
       ArrayList list = new ArrayList();
       str = "您暂时没有药品";
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(5);
       tab.setPage_style(9);
       tab.setTitle("药品");
       list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 1);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       gpibean.setShow(1);
       gpibean.setSrc_id(0);
       gpibean.setRoletype(0);
       gpibean.setName(" ");
       gpibean.setDescr(" ");
       gpibean.setR(0);
       gpibean.setG(0);
       gpibean.setB(0);
 
       tab.list.add(gpibean);
 
       int N = 0;
       if (list.size() % 25 > 0)
       {
         N = list.size() / 25;
         N++;
       } else {
         N = list.size() / 25;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean.setP5(pageid + 1);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1483);
         act.setP1(1);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 25;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(str);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       else
       {
         for (int i = start; 
           (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
           if (bean.getNum() > 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
 
             if (bean.getType() == 1)
               gpibean2.setType(12);
             else if (bean.getType() == 2)
               gpibean2.setType(22);
             else {
               gpibean2.setType(10);
             }
 
             gpibean2.setContent(bean.getName());
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
 
             gpibean2 = new GLN_Page_Item_Bean();
             gpibean2.setType(10);
             gpibean2.setContent("(" + bean.getNum() + "个)");
             gpibean2.setIs_NewLine(0);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("寄存");
             act.setAct_id(1502);
             act.setP1(bean.getId());
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(1501);
             act.setP1(bean.getId());
             act.setP2(1);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
 
             gpibean.setSrc_id(bean.getPic() + 200000);
             gpibean.setRoletype(0);
             gpibean.setName(bean.getName());
             gpibean.setDescr(bean.getDescr());
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
 
           if (bean.getBd_num() > 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
 
             if (bean.getType() == 1)
               gpibean2.setType(12);
             else if (bean.getType() == 2)
               gpibean2.setType(22);
             else {
               gpibean2.setType(10);
             }
 
             gpibean2.setContent(bean.getName() + "[绑]");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
 
             gpibean2 = new GLN_Page_Item_Bean();
             gpibean2.setType(10);
             gpibean2.setContent("(" + bean.getBd_num() + "个)");
             gpibean2.setIs_NewLine(0);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("寄存");
             act.setAct_id(1502);
             act.setP1(bean.getId());
             act.setP3(99);
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(1501);
             act.setP1(bean.getId());
             act.setP2(1);
             act.setP3(99);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
 
             gpibean.setSrc_id(bean.getPic() + 200000);
             gpibean.setRoletype(0);
             gpibean.setName(bean.getName());
             gpibean.setDescr(bean.getDescr());
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
             tab.list.add(gpibean);
           }
 
         }
 
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("装备");
       tab.setAct_id(1483);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("矿石");
       tab.setAct_id(1483);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("杂物");
       tab.setAct_id(1483);
       tab.setP1(4);
       tablist.add(tab);
     }
     else if (type == 2) {
       ArrayList list = new ArrayList();
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("药品");
       tab.setAct_id(1483);
       tab.setP1(1);
       tablist.add(tab);
 
       str = "您暂时没有装备";
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(5);
       tab.setPage_style(9);
       tab.setTitle("装备");
       list = ArmingLogic.getInnUserArmingList(ses.getRoleid());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       gpibean.setShow(1);
       gpibean.setSrc_id(0);
       gpibean.setRoletype(0);
       gpibean.setName(" ");
       gpibean.setDescr(" ");
       gpibean.setR(0);
       gpibean.setG(0);
       gpibean.setB(0);
 
       tab.list.add(gpibean);
 
       int N = 0;
       if (list.size() % 25 > 0)
       {
         N = list.size() / 25;
         N++;
       } else {
         N = list.size() / 25;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean.setP5(pageid + 1);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1483);
         act.setP1(2);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 25;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(str);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       else
       {
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           Arming_Bean bean = (Arming_Bean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(bean.getName() + "(" + bean.getLevel() + "级)");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("寄存");
           act.setAct_id(1498);
           act.setP1(bean.getId());
           act.setP2(1);
           gpibean.button.add(act);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1503);
           act.setP1(bean.getId());
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           int pic = 0;
           try {
             pic = Integer.valueOf(bean.getPic()).intValue();
           } catch (Exception e) {
             pic = 0;
           }
 
           gpibean.setShow(1);
           gpibean.setSrc_id(pic + 300000);
           gpibean.setRoletype(0);
           gpibean.setName(bean.getName());
           gpibean.setDescr(bean.getDesc());
           gpibean.setR(250);
           gpibean.setG(180);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("矿石");
       tab.setAct_id(1483);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("杂物");
       tab.setAct_id(1483);
       tab.setP1(4);
       tablist.add(tab);
     }
     else if (type == 3) {
       ArrayList list = new ArrayList();
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("药品");
       tab.setAct_id(1483);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("装备");
       tab.setAct_id(1483);
       tab.setP1(2);
       tablist.add(tab);
 
       str = "您暂时没有矿石";
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(5);
       tab.setPage_style(9);
       tab.setTitle("矿石");
       list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 5);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       gpibean.setShow(1);
       gpibean.setSrc_id(0);
       gpibean.setRoletype(0);
       gpibean.setName(" ");
       gpibean.setDescr(" ");
       gpibean.setR(0);
       gpibean.setG(0);
       gpibean.setB(0);
 
       tab.list.add(gpibean);
 
       list_Stone = ArmingLogic.getUserStoneList(ses.getRoleid());
       int N = 0;
       if (list.size() % 25 > 0)
       {
         N = list.size() / 25;
         N++;
       } else {
         N = list.size() / 25;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean.setP5(pageid + 1);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1483);
         act.setP1(3);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 25;
       int start = pAGE_COUNT * pageid;
       int i = start;
       if ((list.size() == 0) && (list_Stone.size() == 0))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(str);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       else
       {
         for (; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(bean.getName());
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
 
           gpibean2 = new GLN_Page_Item_Bean();
           gpibean2.setType(10);
           gpibean2.setContent("(" + bean.getNum() + "个)");
           gpibean2.setIs_NewLine(0);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("寄存");
           act.setAct_id(1502);
           act.setP1(bean.getId());
           act.setP2(5);
           gpibean.button.add(act);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1501);
           act.setP1(bean.getId());
           act.setP2(5);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(bean.getPic() + 200000);
           gpibean.setRoletype(0);
           gpibean.setName(bean.getName());
           gpibean.setDescr(bean.getDescr());
           gpibean.setR(250);
           gpibean.setG(180);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("杂物");
       tab.setAct_id(1483);
       tab.setP1(4);
       tablist.add(tab);
     }
     else if (type == 4) {
       ArrayList list = new ArrayList();
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("药品");
       tab.setAct_id(1483);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("装备");
       tab.setAct_id(1483);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("矿石");
       tab.setAct_id(1483);
       tab.setP1(3);
       tablist.add(tab);
 
       str = "您暂时没有杂物";
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(5);
       tab.setPage_style(9);
       tab.setTitle("杂物");
       list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 4);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       gpibean.setShow(1);
       gpibean.setSrc_id(0);
       gpibean.setRoletype(0);
       gpibean.setName(" ");
       gpibean.setDescr(" ");
       gpibean.setR(0);
       gpibean.setG(0);
       gpibean.setB(0);
 
       tab.list.add(gpibean);
 
       int N = 0;
       if (list.size() % 25 > 0)
       {
         N = list.size() / 25;
         N++;
       } else {
         N = list.size() / 25;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean.setP5(pageid + 1);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1483);
         act.setP1(4);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 25;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(str);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
         tab.list.add(gpibean);
       }
       else
       {
         for (int i = start; 
           (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
           if ((bean.getId() != 424) && (bean.getId() != 425) && (bean.getId() != 426) && (bean.getId() != 427))
           {
             if (bean.getNum() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
               gpibean2.setType(10);
               gpibean2.setContent(bean.getName());
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
 
               gpibean2 = new GLN_Page_Item_Bean();
               gpibean2.setType(10);
               gpibean2.setContent("(" + bean.getNum() + "个)");
               gpibean2.setIs_NewLine(0);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("寄存");
               act.setAct_id(1502);
               act.setP1(bean.getId());
               act.setP2(4);
               gpibean.button.add(act);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("详细");
               act.setAct_id(1501);
               act.setP1(bean.getId());
               act.setP2(4);
               gpibean.button.add(act);
 
               gpibean.setShow(1);
 
               gpibean.setSrc_id(bean.getPic() + 200000);
               gpibean.setRoletype(0);
               gpibean.setName(bean.getName());
               gpibean.setDescr(bean.getDescr());
               gpibean.setR(250);
               gpibean.setG(180);
               gpibean.setB(0);
 
               tab.list.add(gpibean);
             }
 
             if (bean.getBd_num() > 0)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
               gpibean2.setType(10);
               gpibean2.setContent(bean.getName() + "[绑]");
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
 
               gpibean2 = new GLN_Page_Item_Bean();
               gpibean2.setType(10);
               gpibean2.setContent("(" + bean.getBd_num() + "个)");
               gpibean2.setIs_NewLine(0);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("寄存");
               act.setAct_id(1502);
               act.setP1(bean.getId());
               act.setP2(4);
               act.setP3(99);
               gpibean.button.add(act);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("详细");
               act.setAct_id(1501);
               act.setP1(bean.getId());
               act.setP2(4);
               act.setP3(99);
               gpibean.button.add(act);
 
               gpibean.setShow(1);
 
               gpibean.setSrc_id(bean.getPic() + 200000);
               gpibean.setRoletype(0);
               gpibean.setName(bean.getName());
               gpibean.setDescr(bean.getDescr());
               gpibean.setR(250);
               gpibean.setG(180);
               gpibean.setB(0);
 
               tab.list.add(gpibean);
             }
           }
         }
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> inn_goods_pick(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     ArrayList list_Stone = new ArrayList();
     int type = req.getP1();
     int pageid = req.getP5();
     String str = "";
 
     if ((type < 1) || (type > 4)) {
       type = 1;
     }
 
     if (type == 1) {
       ArrayList list = new ArrayList();
       str = "您暂时没有药品";
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(5);
       tab.setPage_style(9);
       tab.setTitle("药品");
       list = InnLogic.getInnUserGoodsList(ses.getRoleid(), 1);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       gpibean.setShow(1);
       gpibean.setSrc_id(0);
       gpibean.setRoletype(0);
       gpibean.setName(" ");
       gpibean.setDescr(" ");
       gpibean.setR(0);
       gpibean.setG(0);
       gpibean.setB(0);
 
       tab.list.add(gpibean);
 
       int N = 0;
       if (list.size() % 25 > 0)
       {
         N = list.size() / 25;
         N++;
       } else {
         N = list.size() / 25;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean.setP5(pageid + 1);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1484);
         act.setP1(1);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 25;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(str);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       else
       {
         for (int i = start; 
           (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
           if (bean.getNum() > 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
 
             if (bean.getType() == 1)
               gpibean2.setType(12);
             else if (bean.getType() == 2)
               gpibean2.setType(22);
             else {
               gpibean2.setType(10);
             }
 
             gpibean2.setContent(bean.getName());
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
 
             gpibean2 = new GLN_Page_Item_Bean();
             gpibean2.setType(10);
             gpibean2.setContent("(" + bean.getNum() + "个)");
             gpibean2.setIs_NewLine(0);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("提取");
             act.setAct_id(1509);
             act.setP1(bean.getId());
             act.setP2(1);
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(1508);
             act.setP1(bean.getId());
             act.setP2(1);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
 
             gpibean.setSrc_id(bean.getPic() + 200000);
             gpibean.setRoletype(0);
             gpibean.setName(bean.getName());
             gpibean.setDescr(bean.getDescr());
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
 
           if (bean.getBd_num() > 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
 
             if (bean.getType() == 1)
               gpibean2.setType(12);
             else if (bean.getType() == 2)
               gpibean2.setType(22);
             else {
               gpibean2.setType(10);
             }
 
             gpibean2.setContent(bean.getName() + "[绑]");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
 
             gpibean2 = new GLN_Page_Item_Bean();
             gpibean2.setType(10);
             gpibean2.setContent("(" + bean.getBd_num() + "个)");
             gpibean2.setIs_NewLine(0);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("提取");
             act.setAct_id(1509);
             act.setP1(bean.getId());
             act.setP2(1);
             act.setP3(99);
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(1508);
             act.setP1(bean.getId());
             act.setP2(1);
             act.setP3(99);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
 
             gpibean.setSrc_id(bean.getPic() + 200000);
             gpibean.setRoletype(0);
             gpibean.setName(bean.getName());
             gpibean.setDescr(bean.getDescr());
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
 
         }
 
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("装备");
       tab.setAct_id(1484);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("矿石");
       tab.setAct_id(1484);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("杂物");
       tab.setAct_id(1484);
       tab.setP1(4);
       tablist.add(tab);
     }
     else if (type == 2) {
       ArrayList list = new ArrayList();
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("药品");
       tab.setAct_id(1484);
       tab.setP1(1);
       tablist.add(tab);
 
       str = "您暂时没有装备";
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(5);
       tab.setPage_style(9);
       tab.setTitle("装备");
       list = ArmingLogic.getInnSaveUserArmingList(ses.getRoleid());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       gpibean.setShow(1);
       gpibean.setSrc_id(0);
       gpibean.setRoletype(0);
       gpibean.setName(" ");
       gpibean.setDescr(" ");
       gpibean.setR(0);
       gpibean.setG(0);
       gpibean.setB(0);
 
       tab.list.add(gpibean);
 
       int N = 0;
       if (list.size() % 25 > 0)
       {
         N = list.size() / 25;
         N++;
       } else {
         N = list.size() / 25;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean.setP5(pageid + 1);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1484);
         act.setP1(2);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 25;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(str);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       else
       {
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           Arming_Bean bean = (Arming_Bean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(bean.getName() + "(" + bean.getLevel() + "级)");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("提取");
           act.setAct_id(1505);
           act.setP1(bean.getId());
           act.setP2(1);
           gpibean.button.add(act);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1510);
           act.setP1(bean.getId());
           act.setP2(1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           int pic = 0;
           try {
             pic = Integer.valueOf(bean.getPic()).intValue();
           } catch (Exception e) {
             pic = 0;
           }
           gpibean.setShow(1);
           gpibean.setSrc_id(pic + 300000);
           gpibean.setRoletype(0);
           gpibean.setName(bean.getName());
           gpibean.setDescr(bean.getDesc());
           gpibean.setR(250);
           gpibean.setG(180);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("矿石");
       tab.setAct_id(1484);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("杂物");
       tab.setAct_id(1484);
       tab.setP1(4);
       tablist.add(tab);
     } else if (type == 3) {
       ArrayList list = new ArrayList();
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("药品");
       tab.setAct_id(1484);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("装备");
       tab.setAct_id(1484);
       tab.setP1(2);
       tablist.add(tab);
 
       str = "您暂时没有矿石";
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(5);
       tab.setPage_style(9);
       tab.setTitle("矿石");
       list = InnLogic.getInnUserGoodsList(ses.getRoleid(), 5);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       gpibean.setShow(1);
       gpibean.setSrc_id(0);
       gpibean.setRoletype(0);
       gpibean.setName(" ");
       gpibean.setDescr(" ");
       gpibean.setR(0);
       gpibean.setG(0);
       gpibean.setB(0);
 
       tab.list.add(gpibean);
 
       int N = 0;
       if (list.size() % 25 > 0)
       {
         N = list.size() / 25;
         N++;
       } else {
         N = list.size() / 25;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean.setP5(pageid + 1);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1484);
         act.setP1(3);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 25;
       int start = pAGE_COUNT * pageid;
       int i = start;
       if ((list.size() == 0) && (list_Stone.size() == 0))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(str);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       else
       {
         for (; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(bean.getName());
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
 
           gpibean2 = new GLN_Page_Item_Bean();
           gpibean2.setType(10);
           gpibean2.setContent("(" + bean.getNum() + "个)");
           gpibean2.setIs_NewLine(0);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("提取");
           act.setAct_id(1509);
           act.setP1(bean.getId());
           act.setP2(5);
           gpibean.button.add(act);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1508);
           act.setP1(bean.getId());
           act.setP2(5);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(bean.getPic() + 200000);
           gpibean.setRoletype(0);
           gpibean.setName(bean.getName());
           gpibean.setDescr(bean.getDescr());
           gpibean.setR(250);
           gpibean.setG(180);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("杂物");
       tab.setAct_id(1484);
       tab.setP1(4);
       tablist.add(tab);
     } else if (type == 4) {
       ArrayList list = new ArrayList();
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("药品");
       tab.setAct_id(1484);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("装备");
       tab.setAct_id(1484);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("矿石");
       tab.setAct_id(1484);
       tab.setP1(3);
       tablist.add(tab);
 
       str = "您暂时没有杂物";
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(5);
       tab.setPage_style(9);
       tab.setTitle("杂物");
       list = InnLogic.getInnUserGoodsList(ses.getRoleid(), 4);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       gpibean.setShow(1);
       gpibean.setSrc_id(0);
       gpibean.setRoletype(0);
       gpibean.setName(" ");
       gpibean.setDescr(" ");
       gpibean.setR(0);
       gpibean.setG(0);
       gpibean.setB(0);
 
       tab.list.add(gpibean);
 
       int N = 0;
       if (list.size() % 25 > 0)
       {
         N = list.size() / 25;
         N++;
       } else {
         N = list.size() / 25;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean.setP5(pageid + 1);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1484);
         act.setP1(4);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 25;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(str);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
         tab.list.add(gpibean);
       }
       else
       {
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
           if (bean.getNum() > 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(bean.getName());
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
 
             gpibean2 = new GLN_Page_Item_Bean();
             gpibean2.setType(10);
             gpibean2.setContent("(" + bean.getNum() + "个)");
             gpibean2.setIs_NewLine(0);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("提取");
             act.setAct_id(1509);
             act.setP1(bean.getId());
             act.setP2(4);
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(1508);
             act.setP1(bean.getId());
             act.setP2(4);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
 
             gpibean.setSrc_id(bean.getPic() + 200000);
             gpibean.setRoletype(0);
             gpibean.setName(bean.getName());
             gpibean.setDescr(bean.getDescr());
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
 
           if (bean.getBd_num() > 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(bean.getName() + "[绑]");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
 
             gpibean2 = new GLN_Page_Item_Bean();
             gpibean2.setType(10);
             gpibean2.setContent("(" + bean.getBd_num() + "个)");
             gpibean2.setIs_NewLine(0);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("提取");
             act.setAct_id(1509);
             act.setP1(bean.getId());
             act.setP2(4);
             act.setP3(99);
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(1508);
             act.setP1(bean.getId());
             act.setP2(4);
             act.setP3(99);
             gpibean.button.add(act);
             gpibean.setShow(1);
 
             gpibean.setSrc_id(bean.getPic() + 200000);
             gpibean.setRoletype(0);
             gpibean.setName(bean.getName());
             gpibean.setDescr(bean.getDescr());
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
         }
 
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> myarticle_tab(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
       GLN_TAB tab = new GLN_TAB();
       final ArrayList<GLN_TAB> tablist = new ArrayList<GLN_TAB>();
       ArrayList<GLN_Page_Item_Bean> itemlist = new ArrayList<GLN_Page_Item_Bean>();
       GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
       int pageid = req.getP5();
       int type = req.getP1();
       String str = "";
       if (type < 1 || type > 4) {
           type = 1;
       }
       if (type == 1) {
           ArrayList list = new ArrayList();
           str = "您暂时没有物品";
           type = 1;
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(5);
           tab.setPage_style(2);
           tab.setTitle("物品");
           list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 1);
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList<GLN_Page_Item_Bean>();
           gpibean2.setType(10);
           gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem((ArrayList)itemlist);
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
           tab.list.add(gpibean);
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList<GLN_Page_Item_Bean>();
           gpibean2.setType(10);
           gpibean2.setContent("快速吃药");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem((ArrayList)itemlist);
           act = new GLN_List_Page_Item_Bean();
           act.setName("快速吃药");
           act.setAct_id(5600);
           act.setP1(1);
           gpibean.button.add(act);
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
           tab.list.add(gpibean);
           int N = 0;
           if (list.size() % 25 > 0) {
               N = list.size() / 25;
               ++N;
           }
           else {
               N = list.size() / 25;
           }
           if (pageid >= N) {
               pageid = 0;
           }
           if (N > 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent("更多");
               gpibean.setP5(pageid + 1);
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               act = new GLN_List_Page_Item_Bean();
               act.setName("更多");
               act.setAct_id(1055);
               act.setP1(type);
               act.setP5(pageid + 1);
               gpibean.button.add(act);
               gpibean.setShow(1);
               gpibean.setSrc_id(0);
               gpibean.setRoletype(0);
               gpibean.setName(" ");
               gpibean.setDescr(" ");
               gpibean.setR(0);
               gpibean.setG(0);
               gpibean.setB(0);
               tab.list.add(gpibean);
           }
           final int pAGE_COUNT = 25;
           final int start = pAGE_COUNT * pageid;
           if (list.size() == 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent(str);
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               gpibean.setShow(1);
               gpibean.setSrc_id(0);
               gpibean.setRoletype(0);
               gpibean.setName(" ");
               gpibean.setDescr(" ");
               gpibean.setR(0);
               gpibean.setG(0);
               gpibean.setB(0);
               tab.list.add(gpibean);
           }
           else {
               for (int i = start; i < start + pAGE_COUNT && i < list.size(); ++i) {
                   final MyGoodsBean bean = (MyGoodsBean) list.get(i);
                   if (bean.getNum() > 0) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean2 = new GLN_Page_Item_Bean();
                       itemlist = new ArrayList<GLN_Page_Item_Bean>();
                       if (bean.getType() == 1) {
                           gpibean2.setType(12);
                       }
                       else if (bean.getType() == 2) {
                           gpibean2.setType(22);
                       }
                       else {
                           gpibean2.setType(10);
                       }
                       gpibean2.setContent(bean.getName());
                       gpibean2.setIs_NewLine(1);
                       itemlist.add(gpibean2);
                       gpibean2 = new GLN_Page_Item_Bean();
                       gpibean2.setType(10);
                       gpibean2.setContent("(" + bean.getNum() + "个)");
                       gpibean2.setIs_NewLine(0);
                       itemlist.add(gpibean2);
                       gpibean.setItem((ArrayList)itemlist);
                       act = new GLN_List_Page_Item_Bean();
                       act.setName("使用");
                       act.setAct_id(1061);
                       act.setP1(bean.getId());
                       act.setP2(1);
                       gpibean.button.add(act);
                       act = new GLN_List_Page_Item_Bean();
                       act.setName("详细");
                       act.setAct_id(1060);
                       act.setP1(bean.getId());
                       act.setP2(1);
                       gpibean.button.add(act);
                       gpibean.setShow(1);
                       gpibean.setSrc_id(bean.getPic() + 200000);
                       gpibean.setRoletype(0);
                       gpibean.setName(bean.getName());
                       gpibean.setDescr(bean.getDescr());
                       gpibean.setR(250);
                       gpibean.setG(180);
                       gpibean.setB(0);
                       tab.list.add(gpibean);
                   }
                   if (bean.getBd_num() > 0) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean2 = new GLN_Page_Item_Bean();
                       itemlist = new ArrayList<GLN_Page_Item_Bean>();
                       if (bean.getType() == 1) {
                           gpibean2.setType(12);
                       }
                       else if (bean.getType() == 2) {
                           gpibean2.setType(22);
                       }
                       else {
                           gpibean2.setType(10);
                       }
                       gpibean2.setContent(String.valueOf(bean.getName()) + "[绑]");
                       gpibean2.setIs_NewLine(1);
                       itemlist.add(gpibean2);
                       gpibean2 = new GLN_Page_Item_Bean();
                       gpibean2.setType(10);
                       gpibean2.setContent("(" + bean.getBd_num() + "个)");
                       gpibean2.setIs_NewLine(0);
                       itemlist.add(gpibean2);
                       gpibean.setItem((ArrayList)itemlist);
                       act = new GLN_List_Page_Item_Bean();
                       act.setName("使用");
                       act.setAct_id(1061);
                       act.setP1(bean.getId());
                       act.setP2(1);
                       gpibean.button.add(act);
                       act = new GLN_List_Page_Item_Bean();
                       act.setName("详细");
                       act.setAct_id(1060);
                       act.setP1(bean.getId());
                       act.setP2(1);
                       gpibean.button.add(act);
                       gpibean.setShow(1);
                       gpibean.setSrc_id(bean.getPic() + 200000);
                       gpibean.setRoletype(0);
                       gpibean.setName(bean.getName());
                       gpibean.setDescr(bean.getDescr());
                       gpibean.setR(250);
                       gpibean.setG(180);
                       gpibean.setB(0);
                       tab.list.add(gpibean);
                   }
               }
           }
           tablist.add(tab);
           type = 2;
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("装备");
           tab.setAct_id(1055);
           tab.setP1(2);
           tablist.add(tab);
           type = 3;
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("矿石");
           tab.setAct_id(1055);
           tab.setP1(3);
           tablist.add(tab);
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("杂物");
           tab.setAct_id(1055);
           tab.setP1(4);
           tablist.add(tab);
       }
       else if (type == 2) {
           ArrayList list = new ArrayList();
           type = 1;
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("物品");
           tab.setAct_id(1055);
           tab.setP1(1);
           tablist.add(tab);
           str = "您暂时没有装备";
           type = 2;
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(5);
           tab.setPage_style(2);
           tab.setTitle("装备");
           list = ArmingLogic.getInnUserArmingList(ses.getRoleid());
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList<GLN_Page_Item_Bean>();
           gpibean2.setType(10);
           gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem((ArrayList)itemlist);
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
           tab.list.add(gpibean);
           int N = 0;
           if (list.size() % 25 > 0) {
               N = list.size() / 25;
               ++N;
           }
           else {
               N = list.size() / 25;
           }
           if (pageid >= N) {
               pageid = 0;
           }
           if (N > 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent("更多");
               gpibean.setP5(pageid + 1);
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               act = new GLN_List_Page_Item_Bean();
               act.setName("更多");
               act.setAct_id(1055);
               act.setP1(type);
               act.setP5(pageid + 1);
               gpibean.button.add(act);
               gpibean.setShow(1);
               gpibean.setSrc_id(0);
               gpibean.setRoletype(0);
               gpibean.setName(" ");
               gpibean.setDescr(" ");
               gpibean.setR(0);
               gpibean.setG(0);
               gpibean.setB(0);
               tab.list.add(gpibean);
           }
           final int pAGE_COUNT = 25;
           final int start = pAGE_COUNT * pageid;
           if (list.size() == 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent(str);
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               gpibean.setShow(1);
               gpibean.setSrc_id(0);
               gpibean.setRoletype(0);
               gpibean.setName(" ");
               gpibean.setDescr(" ");
               gpibean.setR(0);
               gpibean.setG(0);
               gpibean.setB(0);
               tab.list.add(gpibean);
           }
           else {
               for (int i = start; i < start + pAGE_COUNT && i < list.size(); ++i) {
                   final Arming_Bean bean2 = (Arming_Bean) list.get(i);
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   gpibean2.setContent(String.valueOf(bean2.getName()) + "(" + bean2.getLevel() + "级)");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   final Arming_Bean ab = ArmingLogic.getArmingBeanByID(bean2.getId(), ses.getRoleid());
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("装备");
                   act.setAct_id(732);
                   act.setP1(ab.getId());
                   act.setP2(ab.getType());
                   gpibean.button.add(act);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("详细");
                   act.setAct_id(1062);
                   act.setP3(bean2.getId());
                   gpibean.button.add(act);
                   gpibean.setShow(1);
                   int pic = 0;
                   try {
                       pic = Integer.valueOf(bean2.getPic());
                   }
                   catch (Exception e) {
                       pic = 0;
                   }
                   gpibean.setShow(1);
                   gpibean.setSrc_id(pic + 300000);
                   gpibean.setRoletype(0);
                   gpibean.setName(bean2.getName());
                   gpibean.setDescr(bean2.getDesc());
                   gpibean.setR(250);
                   gpibean.setG(180);
                   gpibean.setB(0);
                   tab.list.add(gpibean);
               }
           }
           tablist.add(tab);
           type = 3;
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("矿石");
           tab.setAct_id(1055);
           tab.setP1(3);
           tablist.add(tab);
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("杂物");
           tab.setAct_id(1055);
           tab.setP1(4);
           tablist.add(tab);
       }
       else if (type == 3) {
           ArrayList list = new ArrayList();
           type = 1;
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("物品");
           tab.setAct_id(1055);
           tab.setP1(1);
           tablist.add(tab);
           type = 2;
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("装备");
           tab.setAct_id(1055);
           tab.setP1(2);
           tablist.add(tab);
           str = "您暂时没有矿石";
           type = 3;
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(5);
           tab.setPage_style(2);
           tab.setTitle("矿石");
           list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 5);
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList<GLN_Page_Item_Bean>();
           gpibean2.setType(10);
           gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem((ArrayList)itemlist);
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
           tab.list.add(gpibean);
           final ArrayList list_Stone = ArmingLogic.getUserStoneList(ses.getRoleid());
           int N = 0;
           if ((list.size() + list_Stone.size()) % 25 > 0) {
               N = (list.size() + list_Stone.size()) / 25;
               ++N;
           }
           else {
               N = (list.size() + list_Stone.size()) / 25;
           }
           if (pageid >= N) {
               pageid = 0;
           }
           if (N > 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent("更多");
               gpibean.setP5(pageid + 1);
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               act = new GLN_List_Page_Item_Bean();
               act.setName("更多");
               act.setAct_id(1055);
               act.setP1(type);
               act.setP5(pageid + 1);
               gpibean.button.add(act);
               gpibean.setShow(1);
               gpibean.setSrc_id(0);
               gpibean.setRoletype(0);
               gpibean.setName(" ");
               gpibean.setDescr(" ");
               gpibean.setR(0);
               gpibean.setG(0);
               gpibean.setB(0);
               tab.list.add(gpibean);
           }
           final int pAGE_COUNT = 25;
           int i;
           final int start = i = pAGE_COUNT * pageid;
           if (list.size() == 0 && list_Stone.size() == 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent(str);
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               gpibean.setShow(1);
               gpibean.setSrc_id(0);
               gpibean.setRoletype(0);
               gpibean.setName(" ");
               gpibean.setDescr(" ");
               gpibean.setR(0);
               gpibean.setG(0);
               gpibean.setB(0);
               tab.list.add(gpibean);
           }
           else {
               while (i < start + pAGE_COUNT) {
                   if (i >= list.size()) {
                       break;
                   }
                   final MyGoodsBean bean = (MyGoodsBean) list.get(i);
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   gpibean2.setContent(bean.getName());
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean2 = new GLN_Page_Item_Bean();
                   gpibean2.setType(10);
                   gpibean2.setContent("(" + bean.getNum() + "个)");
                   gpibean2.setIs_NewLine(0);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("详细");
                   act.setAct_id(1060);
                   act.setP1(bean.getId());
                   act.setP2(5);
                   gpibean.button.add(act);
                   gpibean.setShow(1);
                   gpibean.setSrc_id(bean.getPic() + 200000);
                   gpibean.setRoletype(0);
                   gpibean.setName(bean.getName());
                   gpibean.setDescr(bean.getDescr());
                   gpibean.setR(250);
                   gpibean.setG(180);
                   gpibean.setB(0);
                   tab.list.add(gpibean);
                   ++i;
               }
               while (i < start + pAGE_COUNT && i < list_Stone.size() + list.size()) {
                   final StoneBean bean3 = (StoneBean) list_Stone.get(i - list.size());
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   gpibean2.setContent(String.valueOf(bean3.getLevel()) + "级" + bean3.getName() + "(" + StoneBean.XG_TYPE_NAME[bean3.getK_type()] + bean3.getK_Val() + ")");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("详细");
                   act.setAct_id(1064);
                   act.setP1(bean3.getId());
                   gpibean.button.add(act);
                   gpibean.setShow(1);
                   gpibean.setSrc_id(bean3.getType() + 201000);
                   gpibean.setRoletype(0);
                   gpibean.setName(bean3.getName());
                   String descr = "";
                   String tmpS = "+" + bean3.getK_Val();
                   if (bean3.getK_type() >= 12 && bean3.getK_type() <= 15) {
                       tmpS = String.valueOf(tmpS) + "点";
                   }
                   if (bean3.getK_type() < 8) {
                       descr = String.valueOf(descr) + StoneBean.K_TYPE_NAME[bean3.getK_type()] + tmpS;
                   }
                   else {
                       descr = String.valueOf(descr) + StoneBean.K_TYPE_NAME[bean3.getK_type()] + tmpS;
                   }
                   descr = String.valueOf(descr) + "\n\r可镶嵌于" + bean3.getXQ_Str() + "上";
                   gpibean.setDescr(descr);
                   gpibean.setR(250);
                   gpibean.setG(180);
                   gpibean.setB(0);
                   tab.list.add(gpibean);
                   ++i;
               }
           }
           tablist.add(tab);
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("杂物");
           tab.setAct_id(1055);
           tab.setP1(4);
           tablist.add(tab);
       }
       else if (type == 4) {
           ArrayList list = new ArrayList();
           type = 1;
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("物品");
           tab.setAct_id(1055);
           tab.setP1(1);
           tablist.add(tab);
           type = 2;
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("装备");
           tab.setAct_id(1055);
           tab.setP1(2);
           tablist.add(tab);
           type = 3;
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("矿石");
           tab.setAct_id(1055);
           tab.setP1(3);
           tablist.add(tab);
           str = "您暂时没有杂物";
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(5);
           tab.setPage_style(2);
           tab.setTitle("杂物");
           list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 4);
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList<GLN_Page_Item_Bean>();
           gpibean2.setType(10);
           gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem((ArrayList)itemlist);
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
           tab.list.add(gpibean);
           int N = 0;
           if (list.size() % 25 > 0) {
               N = list.size() / 25;
               ++N;
           }
           else {
               N = list.size() / 25;
           }
           if (pageid >= N) {
               pageid = 0;
           }
           if (N > 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent("更多");
               gpibean.setP5(pageid + 1);
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               act = new GLN_List_Page_Item_Bean();
               act.setName("更多");
               act.setAct_id(1055);
               act.setP1(type);
               act.setP5(pageid + 1);
               gpibean.button.add(act);
               gpibean.setShow(1);
               gpibean.setSrc_id(0);
               gpibean.setRoletype(0);
               gpibean.setName(" ");
               gpibean.setDescr(" ");
               gpibean.setR(0);
               gpibean.setG(0);
               gpibean.setB(0);
               tab.list.add(gpibean);
           }
           final int pAGE_COUNT = 25;
           int i;
           final int start = i = pAGE_COUNT * pageid;
           if (list.size() == 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent(str);
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               gpibean.setShow(1);
               gpibean.setSrc_id(0);
               gpibean.setRoletype(0);
               gpibean.setName(" ");
               gpibean.setDescr(" ");
               gpibean.setR(0);
               gpibean.setG(0);
               gpibean.setB(0);
               tab.list.add(gpibean);
           }
           else {
               while (i < start + pAGE_COUNT && i < list.size()) {
                   final MyGoodsBean bean = (MyGoodsBean) list.get(i);
                   if (bean.getNum() > 0) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean2 = new GLN_Page_Item_Bean();
                       itemlist = new ArrayList<GLN_Page_Item_Bean>();
                       gpibean2.setType(10);
                       gpibean2.setContent(bean.getName());
                       gpibean2.setIs_NewLine(1);
                       itemlist.add(gpibean2);
                       gpibean2 = new GLN_Page_Item_Bean();
                       gpibean2.setType(10);
                       gpibean2.setContent("(" + bean.getNum() + "个)");
                       gpibean2.setIs_NewLine(0);
                       itemlist.add(gpibean2);
                       gpibean.setItem((ArrayList)itemlist);
                       if ((bean.getAtt() == 1 || bean.getAtt() == 2) && !User.isFight(ses.getSid())) {
                           gpibean.setAction_types(6);
                           act = new GLN_List_Page_Item_Bean();
                           act.setName("使用");
                           act.setAct_id(1061);
                           act.setP1(bean.getId());
                           act.setP2(4);
                           gpibean.button.add(act);
                           act = new GLN_List_Page_Item_Bean();
                           act.setName("详细");
                           act.setAct_id(1060);
                           act.setP1(bean.getId());
                           act.setP2(4);
                           gpibean.button.add(act);
                       }
                       else {
                           gpibean.setAction_types(5);
                           act = new GLN_List_Page_Item_Bean();
                           act.setName("详细");
                           act.setAct_id(1060);
                           act.setP1(bean.getId());
                           act.setP2(4);
                           gpibean.button.add(act);
                       }
                       gpibean.setShow(1);
                       gpibean.setSrc_id(bean.getPic() + 200000);
                       gpibean.setRoletype(0);
                       gpibean.setName(bean.getName());
                       gpibean.setDescr(bean.getDescr());
                       gpibean.setR(250);
                       gpibean.setG(180);
                       gpibean.setB(0);
                       tab.list.add(gpibean);
                   }
                   if (bean.getBd_num() > 0) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean2 = new GLN_Page_Item_Bean();
                       itemlist = new ArrayList<GLN_Page_Item_Bean>();
                       gpibean2.setType(10);
                       gpibean2.setContent(String.valueOf(bean.getName()) + "[绑]");
                       gpibean2.setIs_NewLine(1);
                       itemlist.add(gpibean2);
                       gpibean2 = new GLN_Page_Item_Bean();
                       gpibean2.setType(10);
                       gpibean2.setContent("(" + bean.getBd_num() + "个)");
                       gpibean2.setIs_NewLine(0);
                       itemlist.add(gpibean2);
                       gpibean.setItem((ArrayList)itemlist);
                       if ((bean.getAtt() == 1 || bean.getAtt() == 2) && !User.isFight(ses.getSid())) {
                           gpibean.setAction_types(6);
                           act = new GLN_List_Page_Item_Bean();
                           act.setName("使用");
                           act.setAct_id(1061);
                           act.setP1(bean.getId());
                           act.setP2(4);
                           act.setP4(99);
                           gpibean.button.add(act);
                           act = new GLN_List_Page_Item_Bean();
                           act.setName("详细");
                           act.setAct_id(1060);
                           act.setP1(bean.getId());
                           act.setP2(4);
                           gpibean.button.add(act);
                       }
                       else {
                           gpibean.setAction_types(5);
                           act = new GLN_List_Page_Item_Bean();
                           act.setName("详细");
                           act.setAct_id(1060);
                           act.setP1(bean.getId());
                           act.setP2(4);
                           gpibean.button.add(act);
                       }
                       gpibean.setShow(1);
                       gpibean.setSrc_id(bean.getPic() + 200000);
                       gpibean.setRoletype(0);
                       gpibean.setName(bean.getName());
                       gpibean.setDescr(bean.getDescr());
                       gpibean.setR(250);
                       gpibean.setG(180);
                       gpibean.setB(0);
                       tab.list.add(gpibean);
                   }
                   ++i;
               }
           }
           tablist.add(tab);
       }
       return tablist;
   }
 
   public static ArrayList<GLN_TAB> mail_tab(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act_bean = new GLN_List_Page_Item_Bean();
     String touser = "";
     int act1 = req.getP2();
     int thingtype = req.getP3();
     int thingid = req.getP4();
 
     int isnew = 0;
 
     String act = null;
     if (act1 == 1) {
       act = "delete";
     }
 
     MailBean bean = (MailBean)ses.getAttribute("mailinfo");
     if ((isnew == 1) && 
       (bean != null)) {
       bean.setTouser("");
       bean.setCount("");
       bean.setContent("");
 
       if (bean.getAttachment() != null) {
         bean.cleareAttachment();
       }
 
     }
 
     if ((act != null) && 
       (act.equals("delete")) && (bean != null)) {
       bean.deleteAttachment(thingtype, thingid);
       bean.setTouser(req.getP_str1());
       bean.setCount(req.getP_str2());
       bean.setContent(req.getP_str3());
     }
 
     String str = "";
     int type = req.getP1();
 
     if ((type < 1) || (type > 4)) {
       type = 1;
     }
     int typeid = 0;
 
     ArrayList<MailBean> list = null;
     int count = 0;
     String deleteword = "";
     int sell_money = 0;
 
     if (type == 1) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(1);
       tab.setPage_style(2);
       tab.setTitle("新邮包");
 
       touser = String.valueOf(req.getP1());
       act1 = req.getP2();
       thingtype = req.getP3();
       thingid = req.getP4();
 
       isnew = req.getP5();
 
       if (!touser.equals("1"))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("收件人ID:");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(30);
         gpibean.setContent(touser);
         gpibean.setP1(8);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       } else if ((bean != null) && (bean.getTouser() != null) && (bean.getTouser().length() > 0))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("收件人ID:");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(30);
         gpibean.setContent(bean.getTouser());
         gpibean.setP1(8);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("收件人ID:");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(30);
         gpibean.setContent("");
         gpibean.setP1(8);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("邮寄物品");
       gpibean.setAct_id(1172);
 
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("赠送银两");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent(bean != null ? bean.getCount() : "");
       gpibean.setP1(6);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("附加信息");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       if (bean != null) {
         ses.setAttribute("java_mailcontent", bean.getContent());
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent(bean != null ? bean.getContent() : "");
       gpibean.setP1(50);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       if ((bean != null) && (bean.getAttachCount() > 0))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("==附件列表==");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         for (Enumeration e = bean.getAttachment(); e.hasMoreElements(); ) {
           Attachment attach = (Attachment)e.nextElement();
           switch (attach.getThingtype()) {
           case 0:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(attach.getNum() + attach.getName());
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
             break;
           case 1:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(attach.getName());
             gpibean.setAct_id(1173);
             gpibean.setP1(attach.getThingid());
             gpibean.setP2(3);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(" + attach.getNum() + ")");
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(提取需" + attach.getMoney() + "银两)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
             sell_money += attach.getMoney();
             break;
           case 2:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(attach.getName());
             gpibean.setAct_id(1174);
             gpibean.setP1(attach.getThingid());
             gpibean.setP2(1);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(" + attach.getNum() + ")");
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(提取需" + attach.getMoney() + "银两)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
             sell_money += attach.getMoney();
             break;
           case 3:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(attach.getName());
             gpibean.setAct_id(1187);
             gpibean.setP1(attach.getThingid());
             gpibean.setP3(1);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(" + attach.getNum() + ")");
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(提取需" + attach.getMoney() + "银两)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
             sell_money += attach.getMoney();
             break;
           case 5:
             StoneBean stonebean = ArmingLogic.getStoneBeanByID(attach.getThingid());
             if (stonebean != null)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent(stonebean.getLevel() + "级" + attach.getName());
               gpibean.setAct_id(1175);
               gpibean.setP1(attach.getThingid());
               gpibean.setP2(1);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("(提取需" + attach.getMoney() + "银两)");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
               sell_money += attach.getMoney();
             }
             break;
           case 4:
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("    ");
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("删除");
           gpibean.setAct_id(1170);
           gpibean.setP1(1);
           gpibean.setP2(1);
           gpibean.setP3(attach.getThingtype());
           gpibean.setP4(attach.getThingid());
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
         }
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("邮包无附件");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定发送");
       gpibean.setAct_id(1176);
       gpibean.setP4(sell_money);
 
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("未读." + MailLogic.getUnReadMailCount(ses.getRoleid()));
       tab.setAct_id(1170);
       tab.setP1(2);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("已读." + MailLogic.getReadedMailCount(ses.getRoleid()));
       tab.setAct_id(1170);
       tab.setP1(3);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("已发." + MailLogic.getSendedMailCount(ses.getRoleid()));
       tab.setAct_id(1170);
       tab.setP1(4);
       tablist.add(tab);
     }
     else if (type == 2) {
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("新邮包");
       tab.setAct_id(1170);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       typeid = 0;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(2);
       tab.setPage_style(2);
       tab.setTitle("未读." + MailLogic.getUnReadMailCount(ses.getRoleid()));
       list = MailLogic.getUnReadMailList(ses.getRoleid(), 0, 100);
       count = MailLogic.getUnReadMailCount(ses.getRoleid());
       str = "==" + count + "封未读邮包==";
       deleteword = "删除未读邮包";
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent(str);
       gpibean2.setIs_NewLine(1);
       gpibean.setRow_id(0);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
       tab.list.add(gpibean);
 
       if ((list != null) && (list.size() > 0)) {
         String str1 = "";
         String str_new = "";
         int i = 0;
         for (MailBean mail : list)
         {
           str1 = ++i + ".";
           str1 = str1 + Util.getFormatDate(mail.getCreation_date(), "MM-dd HH:mm");
           if (mail.getFromid() == 1000) {
             str_new = "系统信息";
           }
           else
           {
             str_new = mail.getFromusername();
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(str1);
           gpibean.setRow_id(mail.getId() * 10 + (type - 2));
           gpibean2.setIs_NewLine(1);
           gpibean.setAction_types(1);
           itemlist.add(gpibean2);
 
           gpibean2 = new GLN_Page_Item_Bean();
           gpibean2.setType(16);
           gpibean2.setContent(str_new);
           gpibean2.setIs_NewLine(0);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act_bean = new GLN_List_Page_Item_Bean();
           act_bean.setName("查看");
           act_bean.setAct_id(1185);
           act_bean.setP1(mail.getId());
           act_bean.setP2(typeid);
           gpibean.button.add(act_bean);
           tab.list.add(gpibean);
         }
 
         if (count > 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(deleteword);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act_bean = new GLN_List_Page_Item_Bean();
           act_bean.setName("删除");
           act_bean.setAct_id(1171);
           act_bean.setP1(typeid);
           act_bean.setP2(2);
           gpibean.button.add(act_bean);
           tab.list.add(gpibean);
         }
       }
 
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("已读." + MailLogic.getReadedMailCount(ses.getRoleid()));
       tab.setAct_id(1170);
       tab.setP1(3);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("已发." + MailLogic.getSendedMailCount(ses.getRoleid()));
       tab.setAct_id(1170);
       tab.setP1(4);
       tablist.add(tab);
     } else if (type == 3)
     {
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("新邮包");
       tab.setAct_id(1170);
       tab.setP1(1);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("未读." + MailLogic.getUnReadMailCount(ses.getRoleid()));
       tab.setAct_id(1170);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       typeid = 1;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(2);
       tab.setPage_style(2);
       tab.setTitle("已读." + MailLogic.getReadedMailCount(ses.getRoleid()));
       list = MailLogic.getReadedMailList(ses.getRoleid(), 0, 100);
       count = MailLogic.getReadedMailCount(ses.getRoleid());
       str = "==" + count + "封已读邮包==";
       deleteword = "删除已读邮包";
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent(str);
       gpibean2.setIs_NewLine(1);
       gpibean.setRow_id(0);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
       tab.list.add(gpibean);
 
       if ((list != null) && (list.size() > 0)) {
         String str1 = "";
         String str_new = "";
         int i = 0;
         for (MailBean mail : list)
         {
           str1 = ++i + ".";
           str1 = str1 + Util.getFormatDate(mail.getCreation_date(), "MM-dd HH:mm");
           if (mail.getFromid() == 1000) {
             str_new = "系统信息";
           }
           else
           {
             str_new = mail.getFromusername();
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(str1);
           gpibean.setRow_id(mail.getId() * 10 + (type - 2));
           gpibean2.setIs_NewLine(1);
           gpibean.setAction_types(1);
           itemlist.add(gpibean2);
 
           gpibean2 = new GLN_Page_Item_Bean();
           gpibean2.setType(16);
           gpibean2.setContent(str_new);
           gpibean2.setIs_NewLine(0);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act_bean = new GLN_List_Page_Item_Bean();
           act_bean.setName("查看");
           act_bean.setAct_id(1185);
           act_bean.setP1(mail.getId());
           act_bean.setP2(typeid);
           gpibean.button.add(act_bean);
           tab.list.add(gpibean);
         }
 
         if (count > 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(deleteword);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act_bean = new GLN_List_Page_Item_Bean();
           act_bean.setName("删除");
           act_bean.setAct_id(1171);
           act_bean.setP1(typeid);
           act_bean.setP2(2);
           gpibean.button.add(act_bean);
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("已发." + MailLogic.getSendedMailCount(ses.getRoleid()));
       tab.setAct_id(1170);
       tab.setP1(4);
       tablist.add(tab);
     } else if (type == 4) {
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("新邮包");
       tab.setAct_id(1170);
       tab.setP1(1);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("未读." + MailLogic.getUnReadMailCount(ses.getRoleid()));
       tab.setAct_id(1170);
       tab.setP1(2);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("已读." + MailLogic.getReadedMailCount(ses.getRoleid()));
       tab.setAct_id(1170);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       typeid = 2;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(2);
       tab.setPage_style(2);
       tab.setTitle("已发." + MailLogic.getSendedMailCount(ses.getRoleid()));
       list = MailLogic.getSendMailList(ses.getRoleid(), 0, 100);
       count = MailLogic.getSendedMailCount(ses.getRoleid());
       str = "==" + count + "封已发邮包==";
       deleteword = "删除已发邮包";
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent(str);
       gpibean2.setIs_NewLine(1);
       gpibean.setRow_id(0);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
       tab.list.add(gpibean);
 
       if ((list != null) && (list.size() > 0)) {
         String str1 = "";
         String str_new = "";
         int i = 0;
         for (MailBean mail : list)
         {
           str1 = ++i + ".";
           str1 = str1 + Util.getFormatDate(mail.getCreation_date(), "MM-dd HH:mm");
           if (mail.getFromid() == 1000) {
             str_new = "系统信息";
           }
           else {
             str_new = mail.getTousername();
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(str1);
           gpibean.setRow_id(mail.getId() * 10 + (type - 2));
           gpibean2.setIs_NewLine(1);
           gpibean.setAction_types(1);
           itemlist.add(gpibean2);
 
           gpibean2 = new GLN_Page_Item_Bean();
           gpibean2.setType(16);
           gpibean2.setContent(str_new);
           gpibean2.setIs_NewLine(0);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act_bean = new GLN_List_Page_Item_Bean();
           act_bean.setName("查看");
           act_bean.setAct_id(1185);
           act_bean.setP1(mail.getId());
           act_bean.setP2(typeid);
           gpibean.button.add(act_bean);
           tab.list.add(gpibean);
         }
 
         if (count > 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(deleteword);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act_bean = new GLN_List_Page_Item_Bean();
           act_bean.setName("删除");
           act_bean.setAct_id(1171);
           act_bean.setP1(typeid);
           act_bean.setP2(2);
           gpibean.button.add(act_bean);
           tab.list.add(gpibean);
         }
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> mailGoods_tab(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int pageid = req.getP5();
     int type = req.getP1();
     if ((type < 1) || (type > 6)) {
       type = 1;
     }
 
     String str = "";
     int start;
     if (type == 1) {
       ArrayList<MyGoodsBean> list = new ArrayList();
       str = "您暂时没有物品";
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(5);
       tab.setPage_style(2);
       tab.setTitle("物品");
       list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 1);
       ArrayList nlist = new ArrayList();
       for (MyGoodsBean bean : list) {
         if ((bean.getPresent() == 0) && (bean.getNum() > 0)) {
           nlist.add(bean);
         }
       }
       list = new ArrayList(nlist);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       gpibean.setShow(1);
       gpibean.setSrc_id(0);
       gpibean.setRoletype(0);
       gpibean.setName(" ");
       gpibean.setDescr(" ");
       gpibean.setR(0);
       gpibean.setG(0);
       gpibean.setB(0);
 
       tab.list.add(gpibean);
 
       int N = 0;
       if (list.size() % 25 > 0)
       {
         N = list.size() / 25;
         N++;
       } else {
         N = list.size() / 25;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean.setP5(pageid + 1);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1172);
         act.setP1(type);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 25;
       start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(str);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       else
       {
         for (int i = start; 
           (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           MyGoodsBean bean = (MyGoodsBean)list.get(i);
           if (bean.getPresent() == 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
 
             if (bean.getType() == 1)
               gpibean2.setType(12);
             else if (bean.getType() == 2)
               gpibean2.setType(22);
             else {
               gpibean2.setType(10);
             }
 
             gpibean2.setContent(bean.getName());
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
 
             gpibean2 = new GLN_Page_Item_Bean();
             gpibean2.setType(10);
             gpibean2.setContent("(" + bean.getNum() + "个)");
             gpibean2.setIs_NewLine(0);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("添加");
             act.setAct_id(1181);
             act.setP1(bean.getId());
             act.setP3(1);
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(1173);
             act.setP1(bean.getId());
             act.setP2(1);
             act.setP5(1185);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
 
             gpibean.setSrc_id(bean.getPic() + 200000);
             gpibean.setRoletype(0);
             gpibean.setName(bean.getName());
             gpibean.setDescr(bean.getDescr());
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
 
         }
 
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("装备");
       tab.setAct_id(1172);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("矿石");
       tab.setAct_id(1172);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("杂物");
       tab.setAct_id(1172);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠");
       tab.setAct_id(1172);
       tab.setP1(5);
       tablist.add(tab);
     }
     else
     {
       int N;
       if (type == 2) {
         ArrayList<Arming_Bean> list = new ArrayList();
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("物品");
         tab.setAct_id(1172);
         tab.setP1(1);
         tablist.add(tab);
 
         str = "您暂时没有装备";
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(5);
         tab.setPage_style(2);
         tab.setTitle("装备");
         list = ArmingLogic.getInnUserArmingList(ses.getRoleid());
         ArrayList lockList = LockDAO.getArmingDAO(ses.getRoleid());
         ArrayList nlist = new ArrayList();
         for (Arming_Bean bean : list) {
           if ((bean.getBd_arming() == 0) && (bean.getIs_lock() == 0) && (!lockList.contains(Integer.valueOf(bean.getId())))) {
             nlist.add(bean);
           }
         }
         list = new ArrayList(nlist);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
 
         N = 0;
         if (list.size() % 25 > 0)
         {
           N = list.size() / 25;
           N++;
         } else {
           N = list.size() / 25;
         }
 
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean.setP5(pageid + 1);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(1055);
           act.setP1(type);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
         int pAGE_COUNT = 25;
          start = pAGE_COUNT * pageid;
 
         if (list.size() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(str);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
         else
         {
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             Arming_Bean bean = (Arming_Bean)list.get(i);
             if (bean.getIs_lock() == 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
               gpibean2.setType(10);
               gpibean2.setContent(bean.getName() + "(" + bean.getLevel() + "级)");
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("添加");
               act.setAct_id(1182);
               act.setP1(bean.getId());
               gpibean.button.add(act);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("详细");
               act.setAct_id(1174);
               act.setP1(bean.getId());
               act.setP2(2);
               act.setP5(1185);
               gpibean.button.add(act);
 
               gpibean.setShow(1);
               int pic = 0;
               try {
                 pic = Integer.valueOf(bean.getPic()).intValue();
               } catch (Exception e) {
                 pic = 0;
               }
               gpibean.setShow(1);
               gpibean.setSrc_id(pic + 300000);
               gpibean.setRoletype(0);
               gpibean.setName(bean.getName());
               gpibean.setDescr(bean.getDesc());
               gpibean.setR(250);
               gpibean.setG(180);
               gpibean.setB(0);
 
               tab.list.add(gpibean);
             }
 
           }
 
         }
 
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("矿石");
         tab.setAct_id(1172);
         tab.setP1(3);
         tablist.add(tab);
 
         type = 4;
         tab = new GLN_TAB();
         tab.setPage_id(4);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("杂物");
         tab.setAct_id(1172);
         tab.setP1(4);
         tablist.add(tab);
 
         type = 5;
         tab = new GLN_TAB();
         tab.setPage_id(5);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("仙宠");
         tab.setAct_id(1172);
         tab.setP1(5);
         tablist.add(tab);
       }
       else
       {
         int pAGE_COUNT;
         if (type == 3) {
           ArrayList<MyGoodsBean> list = new ArrayList();
           type = 1;
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("物品");
           tab.setAct_id(1172);
           tab.setP1(1);
           tablist.add(tab);
 
           type = 2;
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("装备");
           tab.setAct_id(1172);
           tab.setP1(2);
           tablist.add(tab);
 
           str = "您暂时没有矿石";
           type = 3;
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(5);
           tab.setPage_style(2);
           tab.setTitle("矿石");
           list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 5);
 
           ArrayList nlist = new ArrayList();
           for (MyGoodsBean bean : list) {
             if (bean.getPresent() == 0) {
               nlist.add(bean);
             }
           }
           list = new ArrayList(nlist);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
 
           ArrayList list_Stone = ArmingLogic.getUserStoneList(ses.getRoleid());
            N = 0;
           if ((list.size() + list_Stone.size()) % 80 > 0)
           {
             N = (list.size() + list_Stone.size()) / 25;
             N++;
           } else {
             N = (list.size() + list_Stone.size()) / 25;
           }
 
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean.setP5(pageid + 1);
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1172);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(0);
             gpibean.setRoletype(0);
             gpibean.setName(" ");
             gpibean.setDescr(" ");
             gpibean.setR(0);
             gpibean.setG(0);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
           pAGE_COUNT = 25;
            start = pAGE_COUNT * pageid;
           int i = start;
           if ((list.size() == 0) && (list_Stone.size() == 0))
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(str);
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(0);
             gpibean.setRoletype(0);
             gpibean.setName(" ");
             gpibean.setDescr(" ");
             gpibean.setR(0);
             gpibean.setG(0);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
           else
           {
             do
             {
               MyGoodsBean bean = (MyGoodsBean)list.get(i);
               if (bean.getPresent() == 0)
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean2 = new GLN_Page_Item_Bean();
                 itemlist = new ArrayList();
                 gpibean2.setType(10);
                 gpibean2.setContent(bean.getName());
                 gpibean2.setIs_NewLine(1);
                 itemlist.add(gpibean2);
 
                 gpibean2 = new GLN_Page_Item_Bean();
                 gpibean2.setType(10);
                 gpibean2.setContent("(" + bean.getNum() + "个)");
                 gpibean2.setIs_NewLine(0);
                 itemlist.add(gpibean2);
                 gpibean.setItem(itemlist);
 
                 act = new GLN_List_Page_Item_Bean();
                 act.setName("添加");
                 act.setAct_id(1181);
                 act.setP1(bean.getId());
                 act.setP3(1);
                 gpibean.button.add(act);
 
                 act = new GLN_List_Page_Item_Bean();
                 act.setName("详细");
                 act.setAct_id(1173);
                 act.setP1(bean.getId());
                 act.setP2(2);
                 gpibean.button.add(act);
 
                 gpibean.setShow(1);
                 gpibean.setSrc_id(bean.getPic() + 200000);
 
                 gpibean.setRoletype(0);
                 gpibean.setName(bean.getName());
                 gpibean.setDescr(bean.getDescr());
                 gpibean.setR(250);
                 gpibean.setG(180);
                 gpibean.setB(0);
 
                 tab.list.add(gpibean);
               }
               i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
 
             for (; (i < start + pAGE_COUNT) && (i < list_Stone.size() + list.size()); i++)
             {
               StoneBean bean = (StoneBean)list_Stone.get(i - list.size());
 
               ArrayList listLock = LockDAO.getStoneDAO(ses.getRoleid());
               if (!listLock.contains(Integer.valueOf(bean.getId())))
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean2 = new GLN_Page_Item_Bean();
                 itemlist = new ArrayList();
                 gpibean2.setType(10);
                 gpibean2.setContent(bean.getLevel() + "级" + bean.getName() + "(" + StoneBean.XG_TYPE_NAME[bean.getK_type()] + bean.getK_Val() + ")");
                 gpibean2.setIs_NewLine(1);
                 itemlist.add(gpibean2);
                 gpibean.setItem(itemlist);
 
                 act = new GLN_List_Page_Item_Bean();
                 act.setName("添加");
                 act.setAct_id(1183);
                 act.setP1(bean.getId());
                 gpibean.button.add(act);
 
                 act = new GLN_List_Page_Item_Bean();
                 act.setName("详细");
                 act.setAct_id(1175);
                 act.setP1(bean.getId());
                 act.setP2(2);
                 act.setP5(1185);
                 gpibean.button.add(act);
 
                 gpibean.setShow(1);
                 gpibean.setSrc_id(bean.getType() + 201000);
 
                 gpibean.setRoletype(0);
                 gpibean.setName(bean.getName());
                 String descr = "";
                 String tmpS = "+" + bean.getK_Val();
                 if ((bean.getK_type() >= 12) && (bean.getK_type() <= 15))
                 {
                   tmpS = tmpS + "点";
                 }
                 if (bean.getK_type() < 8)
                 {
                   descr = descr + StoneBean.K_TYPE_NAME[bean.getK_type()] + tmpS;
                 }
                 else descr = descr + StoneBean.K_TYPE_NAME[bean.getK_type()] + tmpS;
 
                 descr = descr + "\n\r可镶嵌于" + bean.getXQ_Str() + "上";
                 gpibean.setDescr(descr);
                 gpibean.setR(250);
                 gpibean.setG(180);
                 gpibean.setB(0);
 
                 tab.list.add(gpibean);
               }
             }
 
           }
 
           tablist.add(tab);
 
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("杂物");
           tab.setAct_id(1172);
           tab.setP1(4);
           tablist.add(tab);
 
           type = 5;
           tab = new GLN_TAB();
           tab.setPage_id(5);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("仙宠");
           tab.setAct_id(1172);
           tab.setP1(5);
           tablist.add(tab);
         }
         else if (type == 4) {
           ArrayList<MyGoodsBean> list = new ArrayList();
           type = 1;
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("物品");
           tab.setAct_id(1172);
           tab.setP1(1);
           tablist.add(tab);
 
           type = 2;
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("装备");
           tab.setAct_id(1172);
           tab.setP1(2);
           tablist.add(tab);
 
           type = 3;
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("矿石");
           tab.setAct_id(1172);
           tab.setP1(3);
           tablist.add(tab);
 
           str = "您暂时没有杂物";
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(5);
           tab.setPage_style(2);
           tab.setTitle("杂物");
           list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 4);
 
           ArrayList nlist = new ArrayList();
           for (MyGoodsBean bean : list) {
             if ((bean.getPresent() == 0) && (bean.getNum() > 0)) {
               nlist.add(bean);
             }
           }
           list = new ArrayList(nlist);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
 
            N = 0;
           if (list.size() % 25 > 0)
           {
             N = list.size() / 25;
             N++;
           } else {
             N = list.size() / 25;
           }
 
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean.setP5(pageid + 1);
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1172);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(0);
             gpibean.setRoletype(0);
             gpibean.setName(" ");
             gpibean.setDescr(" ");
             gpibean.setR(0);
             gpibean.setG(0);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
            pAGE_COUNT = 25;
            start = pAGE_COUNT * pageid;
 
           if (list.size() == 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(str);
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(0);
             gpibean.setRoletype(0);
             gpibean.setName(" ");
             gpibean.setDescr(" ");
             gpibean.setR(0);
             gpibean.setG(0);
             gpibean.setB(0);
             tab.list.add(gpibean);
           }
           else
           {
             for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
             {
               MyGoodsBean bean = (MyGoodsBean)list.get(i);
               if (bean.getPresent() == 0) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean2 = new GLN_Page_Item_Bean();
                 itemlist = new ArrayList();
                 gpibean2.setType(10);
                 gpibean2.setContent(bean.getName());
                 gpibean2.setIs_NewLine(1);
                 itemlist.add(gpibean2);
 
                 gpibean2 = new GLN_Page_Item_Bean();
                 gpibean2.setType(10);
                 gpibean2.setContent("(" + bean.getNum() + "个)");
                 gpibean2.setIs_NewLine(0);
                 itemlist.add(gpibean2);
                 gpibean.setItem(itemlist);
 
                 act = new GLN_List_Page_Item_Bean();
                 act.setName("添加");
                 act.setAct_id(1181);
                 act.setP1(bean.getId());
                 act.setP3(1);
                 gpibean.button.add(act);
 
                 act = new GLN_List_Page_Item_Bean();
                 act.setName("详细");
                 act.setAct_id(1173);
                 act.setP1(bean.getId());
                 act.setP2(4);
                 act.setP5(1185);
                 gpibean.button.add(act);
 
                 gpibean.setShow(1);
 
                 gpibean.setSrc_id(bean.getPic() + 200000);
                 gpibean.setRoletype(0);
                 gpibean.setName(bean.getName());
                 gpibean.setDescr(bean.getDescr());
                 gpibean.setR(250);
                 gpibean.setG(180);
                 gpibean.setB(0);
 
                 tab.list.add(gpibean);
               }
             }
 
           }
 
           tablist.add(tab);
 
           type = 5;
           tab = new GLN_TAB();
           tab.setPage_id(5);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("仙宠");
           tab.setAct_id(1172);
           tab.setP1(5);
           tablist.add(tab);
         } else if (type == 5) {
           ArrayList list = new ArrayList();
           type = 1;
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("物品");
           tab.setAct_id(1172);
           tab.setP1(1);
           tablist.add(tab);
 
           type = 2;
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("装备");
           tab.setAct_id(1172);
           tab.setP1(2);
           tablist.add(tab);
 
           type = 3;
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("矿石");
           tab.setAct_id(1172);
           tab.setP1(3);
           tablist.add(tab);
 
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("杂物");
           tab.setAct_id(1172);
           tab.setP1(4);
           tablist.add(tab);
 
           type = 5;
           tab = new GLN_TAB();
           tab.setPage_id(5);
           tab.setPage_type(5);
           tab.setPage_style(2);
           tab.setTitle("仙宠");
 
           list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
           ArrayList lockList = LockDAO.getCortegesDAO(ses.getRoleid());
 
            N = 0;
           if (list.size() % 25 > 0)
           {
             N = list.size() / 25;
             N++;
           } else {
             N = list.size() / 25;
           }
 
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean.setP5(pageid + 1);
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1172);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(0);
             gpibean.setRoletype(0);
             gpibean.setName(" ");
             gpibean.setDescr(" ");
             gpibean.setR(0);
             gpibean.setG(0);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
            pAGE_COUNT = 25;
            start = pAGE_COUNT * pageid;
 
           if (list.size() == 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("您暂时没有可邮寄的仙宠");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(0);
             gpibean.setRoletype(0);
             gpibean.setName(" ");
             gpibean.setDescr(" ");
             gpibean.setR(0);
             gpibean.setG(0);
             gpibean.setB(0);
             tab.list.add(gpibean);
           }
           else
           {
             int count = 0;
             for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
             {
               CortegeBean bean = (CortegeBean)list.get(i);
               if (bean.getPos() == 0)
               {
                 if (!lockList.contains(Integer.valueOf(bean.getId())))
                 {
                   count++;
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList();
                   gpibean2.setType(10);
                   gpibean2.setContent(bean.getName() + "(" + bean.getLvl() + "级)");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem(itemlist);
 
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("添加");
                   act.setAct_id(1184);
                   act.setP1(bean.getId());
                   gpibean.button.add(act);
 
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("详细");
                   act.setAct_id(1187);
                   act.setP1(bean.getId());
                   act.setP3(2);
                   act.setP5(1172);
                   gpibean.button.add(act);
 
                   gpibean.setShow(1);
                   int ap = Formulary.calcNpcMaxAp(bean.getId(), bean.getLvl(), bean.getAp_p(), bean.getCzl(), bean.getAp_ini());
                   int sp = Formulary.calcNpcMaxSp(bean.getId(), bean.getCzl(), bean.getSp_p(), bean.getSp_ini());
                   int df = Formulary.calcNpcDf(bean.getHp_p(), bean.getLvl());
 
                   gpibean.setSrc_id(bean.getResourceid() + 2200000);
                   gpibean.setRoletype(bean.getRoletype());
                   gpibean.setName(bean.getName());
                   gpibean.setDescr(" 血:" + bean.getHp() + "\n\r 法:" + bean.getMp() + "\n\r 攻:" + ap + "\n\r 防:" + df + "\n\r 速:" + sp);
                   gpibean.setR(250);
                   gpibean.setG(180);
                   gpibean.setB(0);
 
                   tab.list.add(gpibean);
                 }
               }
             }
             if (count == 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
               gpibean2.setType(10);
               gpibean2.setContent("您暂时没有可邮寄的仙宠");
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               gpibean.setShow(1);
               gpibean.setSrc_id(0);
               gpibean.setRoletype(0);
               gpibean.setName(" ");
               gpibean.setDescr(" ");
               gpibean.setR(0);
               gpibean.setG(0);
               gpibean.setB(0);
               tab.list.add(gpibean);
             }
           }
 
           tablist.add(tab);
         }
       }
     }
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> friend_tab(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     ArrayList onlinelist = new ArrayList();
     ArrayList offlinelist = new ArrayList();
     ArrayList recent = new ArrayList();
     ArrayList enmitylist = new ArrayList();
 
     int pageid = req.getP5();
     int type = req.getP1();
     String str = "";
     if ((type > 8) || (type < 1)) {
       type = 1;
     }
     if ((req.getCid() != 901) && (type == 4)) {
       type = 1;
     }
     ArrayList list = new ArrayList();
     int count;
     if (type == 1)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(2);
       tab.setPage_style(2);
       tab.setTitle("好友");
       list = SanGuoLogic.getMyAllFriend(ses.getRoleid());
       onlinelist = SanGuoLogic.getMyAllOnlinFriend(ses.getRoleid());
       offlinelist = SanGuoLogic.getMyAllOfflinFriend(ses.getRoleid());
 
       boolean isnull = true;
       int shiFuID = 0;
       if (shiFuID == 0) {
         shiFuID = SchoolLogic.getUserTeacher(ses.getRoleid());
       }
       if ((shiFuID > 0) && (SiteLogic.getUserWhere(shiFuID) != null)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         String online = "";
         if (SiteLogic.getUserWhere(shiFuID) != null)
           online = "在线";
         else {
           online = "离线";
         }
         UserInfo aa = SanGuoLogic.getMyFriend(ses.getRoleid(), 
           shiFuID);
         int hyd = 0;
         if (aa != null) {
           hyd = aa.getHyd();
         }
         gpibean2.setContent(RoleLogic.getRoleName(shiFuID) + ".(" + online + ")" + hyd + "友好度");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("私聊");
         act.setAct_id(1023);
         act.setP1(shiFuID);
         act.setP2(1060);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("查看");
         act.setAct_id(780);
         act.setP1(shiFuID);
         act.setP2(req.getAct_id());
         gpibean.button.add(act);
 
         tab.list.add(gpibean);
         isnull = false;
       }
       int N = 0;
       if (list.size() % 25 > 0)
       {
         N = list.size() / 40;
         N++;
       } else {
         N = list.size() / 40;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1160);
         act.setP1(type);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         tab.list.add(gpibean);
       }
 
       int pAGE_COUNT = 40;
       int start = pAGE_COUNT * pageid;
       count = start;
       for (int i = start; (i < start + pAGE_COUNT) && (i < onlinelist.size()); i++) {
         UserInfo bean = (UserInfo)onlinelist.get(i);
         if (!RoleLogic.isMyBlackList(ses.getRoleid(), bean.getId()))
         {
           if ((shiFuID == 0) || (bean.getId() != shiFuID))
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(bean.getName() + "(在线)" + bean.getHyd() + "友好度");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("私聊");
             act.setAct_id(1023);
             act.setP1(bean.getId());
             act.setP2(1160);
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("查看");
             act.setAct_id(780);
             act.setP1(bean.getId());
             act.setP2(req.getAct_id());
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
             isnull = false;
             count++;
           }
 
         }
 
       }
 
       for (int i = start; (i < start + pAGE_COUNT) && (i < offlinelist.size()); i++) {
         UserInfo bean = (UserInfo)offlinelist.get(i);
         if (!RoleLogic.isMyBlackList(ses.getRoleid(), bean.getId()))
         {
           if ((shiFuID == 0) || (bean.getId() != shiFuID)) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(bean.getName() + "(离线)" + bean.getHyd() + "友好度");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("私聊");
             act.setAct_id(1023);
             act.setP1(bean.getId());
             act.setP2(1160);
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("查看");
             act.setAct_id(780);
             act.setP1(bean.getId());
             act.setP2(req.getAct_id());
             gpibean.button.add(act);
 
             isnull = false;
             tab.list.add(gpibean);
           }
         }
       }
       if (isnull) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("您暂时没有好友");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("最近");
       tab.setAct_id(1160);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("亲人");
       tab.setAct_id(1160);
       tab.setP1(3);
       tablist.add(tab);
 
       if (req.getCid() != 901) {
         type = 4;
         tab = new GLN_TAB();
         tab.setPage_id(4);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("仇人");
         tab.setAct_id(1160);
         tab.setP1(4);
         tablist.add(tab);
       }
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("黑名单");
       tab.setAct_id(1160);
       tab.setP1(5);
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("搜索");
       tab.setAct_id(1160);
       tab.setP1(6);
       tablist.add(tab);
 
       type = 7;
       tab = new GLN_TAB();
       tab.setPage_id(7);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("联系客服");
       tab.setAct_id(1160);
       tab.setP1(7);
       tablist.add(tab);
       if ((SanGuoUtil.GAME_PENGYOU) || (FunctionSettingLogic.getHDStateFromMaster(108)) || (FunctionSettingLogic.isFunctionTestUser(108, ses.getRoleid()))) {
         type = 8;
         tab = new GLN_TAB();
         tab.setPage_id(8);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("游戏圈");
         tab.setAct_id(1160);
         tab.setP1(8);
         tablist.add(tab);
       }
     }
     else
     {
       Contacts contact;
       if (type == 2) {
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("好友");
         tab.setAct_id(1160);
         tab.setP1(1);
         tablist.add(tab);
 
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(2);
         tab.setPage_style(2);
         tab.setTitle("最近");
         list = SanGuoLogic.getMyAllFriend(ses.getRoleid());
         onlinelist = SanGuoLogic.getMyAllOnlinFriend(ses.getRoleid());
         recent = SanGuoLogic.getRecentContacts(ses);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("系统信息");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("查看");
         act.setAct_id(1023);
         act.setP1(1000);
         act.setP2(1160);
         act.setP3(1);
         gpibean.button.add(act);
 
         tab.list.add(gpibean);
 
         if (recent.size() > 0)
         {
           int N = 0;
           if (recent.size() % 40 > 0)
           {
             N = recent.size() / 40;
             N++;
           } else {
             N = recent.size() / 40;
           }
 
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1160);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
           int i = start;
           do { contact = (Contacts)recent.get(i);
             if ((contact.getId() != 1000) && (contact.getId() != 2028)) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
               gpibean2.setType(10);
               gpibean2.setContent(RoleLogic.getRoleName(contact.getId()) + ".");
               if ((RoleLogic.getRoleName(contact.getId()) == null) || (RoleLogic.getRoleName(contact.getId()).equals(""))) {
                 gpibean2.setContent("客服");
               }
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("私聊");
               act.setAct_id(1023);
               if ((RoleLogic.getRoleName(contact.getId()) == null) || (RoleLogic.getRoleName(contact.getId()).equals("")))
                 act.setP1(1001);
               else {
                 act.setP1(contact.getId());
               }
               act.setP2(1162);
               gpibean.button.add(act);
               if ((RoleLogic.getRoleName(contact.getId()) != null) && (!RoleLogic.getRoleName(contact.getId()).equals(""))) {
                 act = new GLN_List_Page_Item_Bean();
                 act.setName("查看");
                 act.setAct_id(780);
                 act.setP1(contact.getId());
                 act.setP2(req.getAct_id());
                 gpibean.button.add(act);
               }
 
               tab.list.add(gpibean);
             }
             i++; if (i >= start + pAGE_COUNT) break;  } while (i < recent.size());
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("您暂时没有联系人");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
           tab.list.add(gpibean);
         }
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("亲人");
         tab.setAct_id(1160);
         tab.setP1(3);
         tablist.add(tab);
 
         if (req.getCid() != 901) {
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("仇人");
           tab.setAct_id(1160);
           tab.setP1(4);
           tablist.add(tab);
         }
 
         type = 5;
         tab = new GLN_TAB();
         tab.setPage_id(5);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("黑名单");
         tab.setAct_id(1160);
         tab.setP1(5);
         tablist.add(tab);
 
         type = 6;
         tab = new GLN_TAB();
         tab.setPage_id(6);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("搜索");
         tab.setAct_id(1160);
         tab.setP1(6);
         tablist.add(tab);
 
         type = 7;
         tab = new GLN_TAB();
         tab.setPage_id(7);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("联系客服");
         tab.setAct_id(1160);
         tab.setP1(7);
         tablist.add(tab);
 
         if ((SanGuoUtil.GAME_PENGYOU) || (FunctionSettingLogic.getHDStateFromMaster(108)) || (FunctionSettingLogic.isFunctionTestUser(108, ses.getRoleid()))) {
           type = 8;
           tab = new GLN_TAB();
           tab.setPage_id(8);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("游戏圈");
           tab.setAct_id(1160);
           tab.setP1(8);
           tablist.add(tab);
         }
       } else if (type == 3) {
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("好友");
         tab.setAct_id(1160);
         tab.setP1(1);
         tablist.add(tab);
 
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("最近");
         tab.setAct_id(1160);
         tab.setP1(2);
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(2);
         tab.setPage_style(2);
         tab.setTitle("亲人");
 
         boolean aaa = false;
         if (User.getRoleSpouse(ses.getSid()) > 0) {
           aaa = true;
           String name = RoleLogic.getRoleName(User.getRoleSpouse(ses.getSid()));
           if (User.getSex(ses.getSid()) == 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("(夫)");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
           }
           else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("(妻)");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
           }
 
           gpibean2 = new GLN_Page_Item_Bean();
           gpibean2.setType(10);
           gpibean2.setContent(name);
           gpibean2.setIs_NewLine(0);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("私聊");
           act.setAct_id(1023);
           act.setP1(User.getRoleSpouse(ses.getSid()));
           act.setP2(1160);
           gpibean.button.add(act);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("查看");
           act.setAct_id(780);
           act.setP1(User.getRoleSpouse(ses.getSid()));
           act.setP2(req.getAct_id());
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
 
         MateMemBean bean = MateLogic.getMateMemBeanByUserID(ses.getRoleid());
         if ((bean != null) && (bean.getMate_id() > 0)) {
           aaa = true;
           ArrayList<MateMemBean> mateMelist = MateLogic.getMateMemList(bean.getMate_id());
           for (MateMemBean mateMemBean : mateMelist) {
             if (mateMemBean.getUser_id() != ses.getRoleid())
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
               gpibean2.setType(10);
               gpibean2.setContent("(义)" + mateMemBean.getUser_name());
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("私聊");
               act.setAct_id(1023);
               act.setP1(mateMemBean.getUser_id());
               act.setP2(1160);
               gpibean.button.add(act);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("查看");
               act.setAct_id(780);
               act.setP1(mateMemBean.getUser_id());
               act.setP2(req.getAct_id());
               gpibean.button.add(act);
 
               tab.list.add(gpibean);
             }
           }
 
         }
 
         int shiFuID = SchoolLogic.getUserTeacher(ses.getRoleid());
         if (shiFuID > 0) {
           aaa = true;
           String name = RoleLogic.getRoleName(shiFuID);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("(师)" + RoleLogic.getRoleName(shiFuID));
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("私聊");
           act.setAct_id(1023);
           act.setP1(shiFuID);
           act.setP2(1060);
           gpibean.button.add(act);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("查看");
           act.setAct_id(780);
           act.setP1(shiFuID);
           act.setP2(req.getAct_id());
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
 
         ArrayList<UserRole> tudilist = SchoolLogic.getUserList_By_T(ses.getRoleid());
         if (tudilist.size() > 0) {
           aaa = true;
         }
         for (UserRole userRole : tudilist)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("(徒)" + userRole.getName());
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("私聊");
           act.setAct_id(1023);
           act.setP1(userRole.getId());
           act.setP2(1060);
           gpibean.button.add(act);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("查看");
           act.setAct_id(780);
           act.setP1(userRole.getId());
           act.setP2(req.getAct_id());
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
         if (!aaa) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("无亲友");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
           tab.list.add(gpibean);
         }
         tablist.add(tab);
 
         if (req.getCid() != 901) {
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("仇人");
           tab.setAct_id(1160);
           tab.setP1(4);
           tablist.add(tab);
         }
 
         type = 5;
         tab = new GLN_TAB();
         tab.setPage_id(5);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("黑名单");
         tab.setAct_id(1160);
         tab.setP1(5);
         tablist.add(tab);
 
         type = 6;
         tab = new GLN_TAB();
         tab.setPage_id(6);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("搜索");
         tab.setAct_id(1160);
         tab.setP1(6);
         tablist.add(tab);
 
         type = 7;
         tab = new GLN_TAB();
         tab.setPage_id(7);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("联系客服");
         tab.setAct_id(1160);
         tab.setP1(7);
         tablist.add(tab);
 
         if ((SanGuoUtil.GAME_PENGYOU) || (FunctionSettingLogic.getHDStateFromMaster(108)) || (FunctionSettingLogic.isFunctionTestUser(108, ses.getRoleid()))) {
           type = 8;
           tab = new GLN_TAB();
           tab.setPage_id(8);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("游戏圈");
           tab.setAct_id(1160);
           tab.setP1(8);
           tablist.add(tab);
         }
       } else if (type == 4) {
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("好友");
         tab.setAct_id(1160);
         tab.setP1(1);
         tablist.add(tab);
 
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("最近");
         tab.setAct_id(1160);
         tab.setP1(2);
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("亲人");
         tab.setAct_id(1160);
         tab.setP1(3);
         tablist.add(tab);
 
         type = 4;
         tab = new GLN_TAB();
         tab.setPage_id(4);
         tab.setPage_type(2);
         tab.setPage_style(2);
         tab.setTitle("仇人");
         enmitylist = SanGuoLogic.getMyAllEnmity(ses.getRoleid());
 
         if (enmitylist.size() > 0) {
           int N = 0;
           if (enmitylist.size() % 40 > 0)
           {
             N = enmitylist.size() / 40;
             N++;
           } else {
             N = enmitylist.size() / 40;
           }
 
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1160);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
           int i = start;
           do { UserInfo bean = (UserInfo)enmitylist.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(bean.getName() + "(" + bean.getGrade() + ")级");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("查看");
             act.setAct_id(780);
             act.setP1(bean.getId());
             act.setP2(req.getAct_id());
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
 
             i++; if (i >= start + pAGE_COUNT) break;  } while (i < enmitylist.size());
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("没有仇人");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
           tab.list.add(gpibean);
         }
         tablist.add(tab);
 
         type = 5;
         tab = new GLN_TAB();
         tab.setPage_id(5);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("黑名单");
         tab.setAct_id(1160);
         tab.setP1(5);
         tablist.add(tab);
 
         type = 6;
         tab = new GLN_TAB();
         tab.setPage_id(6);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("搜索");
         tab.setAct_id(1160);
         tab.setP1(6);
         tablist.add(tab);
 
         type = 7;
         tab = new GLN_TAB();
         tab.setPage_id(7);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("联系客服");
         tab.setAct_id(1160);
         tab.setP1(7);
         tablist.add(tab);
 
         if ((SanGuoUtil.GAME_PENGYOU) || (FunctionSettingLogic.getHDStateFromMaster(108)) || (FunctionSettingLogic.isFunctionTestUser(108, ses.getRoleid()))) {
           type = 8;
           tab = new GLN_TAB();
           tab.setPage_id(8);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("游戏圈");
           tab.setAct_id(1160);
           tab.setP1(8);
           tablist.add(tab);
         }
       } else if (type == 5) {
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("好友");
         tab.setAct_id(1160);
         tab.setP1(1);
         tablist.add(tab);
 
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("最近");
         tab.setAct_id(1160);
         tab.setP1(2);
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("亲人");
         tab.setAct_id(1160);
         tab.setP1(3);
         tablist.add(tab);
 
         if (req.getCid() != 901) {
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("仇人");
           tab.setAct_id(1160);
           tab.setP1(4);
           tablist.add(tab);
         }
 
         type = 5;
         tab = new GLN_TAB();
         tab.setPage_id(5);
         tab.setPage_type(2);
         tab.setPage_style(2);
         tab.setTitle("黑名单");
 
         list = RoleLogic.getPlayerBlackList(ses.getRoleid());
 
         if ((list != null) && (list.size() > 0)) {
           int N = 0;
           if (list.size() % 25 > 0)
           {
             N = list.size() / 40;
             N++;
           } else {
             N = list.size() / 40;
           }
 
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1160);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
           int i = start;
           do { int blackId = ((Integer)list.get(i)).intValue();
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(RoleLogic.getRoleName(blackId));
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("私聊");
             act.setAct_id(1023);
             act.setP1(blackId);
             act.setP2(1160);
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("查看");
             act.setAct_id(780);
             act.setP1(blackId);
             act.setP2(req.getAct_id());
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
 
             i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("您的黑名单为空！");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
           tab.list.add(gpibean);
         }
 
         tablist.add(tab);
 
         type = 6;
         tab = new GLN_TAB();
         tab.setPage_id(6);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("搜索");
         tab.setAct_id(1160);
         tab.setP1(6);
         tablist.add(tab);
 
         type = 7;
         tab = new GLN_TAB();
         tab.setPage_id(7);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("联系客服");
         tab.setAct_id(1160);
         tab.setP1(7);
         tablist.add(tab);
 
         if ((SanGuoUtil.GAME_PENGYOU) || (FunctionSettingLogic.getHDStateFromMaster(108)) || (FunctionSettingLogic.isFunctionTestUser(108, ses.getRoleid()))) {
           type = 8;
           tab = new GLN_TAB();
           tab.setPage_id(8);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("游戏圈");
           tab.setAct_id(1160);
           tab.setP1(8);
           tablist.add(tab);
         }
       } else if (type == 6) {
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("好友");
         tab.setAct_id(1160);
         tab.setP1(1);
         tablist.add(tab);
 
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("最近");
         tab.setAct_id(1160);
         tab.setP1(2);
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("亲人");
         tab.setAct_id(1160);
         tab.setP1(3);
         tablist.add(tab);
 
         if (req.getCid() != 901) {
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("仇人");
           tab.setAct_id(1160);
           tab.setP1(4);
           tablist.add(tab);
         }
 
         type = 5;
         tab = new GLN_TAB();
         tab.setPage_id(5);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("黑名单");
         tab.setAct_id(1160);
         tab.setP1(5);
         tablist.add(tab);
 
         type = 6;
         tab = new GLN_TAB();
         tab.setPage_id(6);
         tab.setPage_type(1);
         tab.setPage_style(2);
         tab.setTitle("搜索");
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("按名称搜索:");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(30);
         gpibean.setContent("");
         gpibean.setP1(6);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("搜索");
         gpibean.setAct_id(1165);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("按角色ID搜索:");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(35);
         gpibean.setContent("");
         gpibean.setP1(8);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("搜索");
         gpibean.setAct_id(780);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         tablist.add(tab);
 
         type = 7;
         tab = new GLN_TAB();
         tab.setPage_id(7);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("联系客服");
         tab.setAct_id(1160);
         tab.setP1(7);
         tablist.add(tab);
 
         if ((SanGuoUtil.GAME_PENGYOU) || (FunctionSettingLogic.getHDStateFromMaster(108)) || (FunctionSettingLogic.isFunctionTestUser(108, ses.getRoleid()))) {
           type = 8;
           tab = new GLN_TAB();
           tab.setPage_id(8);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("游戏圈");
           tab.setAct_id(1160);
           tab.setP1(8);
           tablist.add(tab);
         }
       } else if (type == 7) {
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("好友");
         tab.setAct_id(1160);
         tab.setP1(1);
         tablist.add(tab);
 
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("最近");
         tab.setAct_id(1160);
         tab.setP1(2);
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("亲人");
         tab.setAct_id(1160);
         tab.setP1(3);
         tablist.add(tab);
 
         if (req.getCid() != 901) {
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("仇人");
           tab.setAct_id(1160);
           tab.setP1(4);
           tablist.add(tab);
         }
 
         type = 5;
         tab = new GLN_TAB();
         tab.setPage_id(5);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("黑名单");
         tab.setAct_id(1160);
         tab.setP1(5);
         tablist.add(tab);
 
         type = 6;
         tab = new GLN_TAB();
         tab.setPage_id(6);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("搜索");
         tab.setAct_id(1160);
         tab.setP1(6);
         tablist.add(tab);
 
         type = 7;
         tab = new GLN_TAB();
         tab.setPage_id(7);
         tab.setPage_type(1);
         tab.setPage_style(2);
         tab.setTitle("联系客服");
 
         ArrayList myUndealList = SanGuoLogic.getMyUndealList(ses.getRoleid());
         ArrayList myDealingCaseList = SanGuoLogic.getMyDealingCaseList(ses.getRoleid());
         ArrayList myCaseList = SanGuoLogic.getMyCaseList(ses.getRoleid());
 
         if (((myUndealList.size() > 0) || (myDealingCaseList.size() + myUndealList.size() >= 3) || (myCaseList.size() > 0)) && (req.getP4() != 1)) {
           RequestChat.chat_my_quest_list(req, rps, ses);
           return null;
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您可以在这详细描述您遇到的问题（100字以内）");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(30);
         gpibean.setContent("");
         gpibean.setP1(100);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("收到您的问题后，客服妹妹将在24时内给予答复，答复后会有系统通知，请您及时关注。");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("发送");
         gpibean.setAct_id(1013);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         tablist.add(tab);
 
         if ((SanGuoUtil.GAME_PENGYOU) || (FunctionSettingLogic.getHDStateFromMaster(108)) || (FunctionSettingLogic.isFunctionTestUser(108, ses.getRoleid()))) {
           type = 8;
           tab = new GLN_TAB();
           tab.setPage_id(8);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("游戏圈");
           tab.setAct_id(1160);
           tab.setP1(8);
           tablist.add(tab);
         }
       }
       else if (type == 8) {
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("好友");
         tab.setAct_id(1160);
         tab.setP1(1);
         tablist.add(tab);
 
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("最近");
         tab.setAct_id(1160);
         tab.setP1(2);
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("亲人");
         tab.setAct_id(1160);
         tab.setP1(3);
         tablist.add(tab);
 
         if (req.getCid() != 901) {
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("仇人");
           tab.setAct_id(1160);
           tab.setP1(4);
           tablist.add(tab);
         }
 
         type = 5;
         tab = new GLN_TAB();
         tab.setPage_id(5);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("黑名单");
         tab.setAct_id(1160);
         tab.setP1(5);
         tablist.add(tab);
 
         type = 6;
         tab = new GLN_TAB();
         tab.setPage_id(6);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("搜索");
         tab.setAct_id(1160);
         tab.setP1(6);
         tablist.add(tab);
 
         type = 7;
         tab = new GLN_TAB();
         tab.setPage_id(7);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("联系客服");
         tab.setAct_id(1160);
         tab.setP1(7);
         tablist.add(tab);
 
         if ((SanGuoUtil.GAME_PENGYOU) || (FunctionSettingLogic.getHDStateFromMaster(108)) || (FunctionSettingLogic.isFunctionTestUser(108, ses.getRoleid())))
         {
           type = 8;
           tab = new GLN_TAB();
           tab.setPage_id(8);
           tab.setPage_type(1);
           tab.setPage_style(2);
           tab.setTitle("汉风游戏圈");
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("在游戏圈中，您可以和汉风旗下所有游戏中的玩家交流");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("进入汉风游戏圈");
           gpibean.setAct_id(1740);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           tablist.add(tab);
         }
       }
     }
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> mission_tab(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
       GLN_TAB tab = new GLN_TAB();
       final ArrayList<GLN_TAB> tablist = new ArrayList<GLN_TAB>();
       ArrayList<GLN_Page_Item_Bean> itemlist = new ArrayList<GLN_Page_Item_Bean>();
       GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
       int type = 0;
       String str = "";
       for (int k = 0; k < 3; ++k) {
           ArrayList<UserMission> list = new ArrayList<UserMission>();
           if (k == 0) {
               str = "您暂时没有主线任务";
               type = 1;
               tab = new GLN_TAB();
               tab.setPage_id(1);
               tab.setPage_type(1);
               tab.setPage_style(2);
               tab.setTitle("主线");
               Mission.terminateCacheUnDoneMission1(ses.getRoleid(), 1);
               list = (ArrayList<UserMission>)Mission.getUserAllUnDoneMission1(ses.getRoleid(), 1);
           }
           else if (k == 1) {
               str = "您暂时没有支线任务";
               type = 1;
               tab = new GLN_TAB();
               tab.setPage_id(2);
               tab.setPage_type(2);
               tab.setPage_style(2);
               tab.setTitle("支线");
               Mission.terminateCacheUnDoneMission1(ses.getRoleid(), 0);
               list = (ArrayList<UserMission>)Mission.getUserAllUnDoneMission1(ses.getRoleid(), 0);
           }
           else if (k == 2) {
               str = "您暂时没有磨难任务";
               type = 3;
               tab = new GLN_TAB();
               tab.setPage_id(3);
               tab.setPage_type(1);
               tab.setPage_style(3);
               tab.setTitle("磨难");
               Mission.terminateCacheUnDoneMission1(ses.getRoleid(), 4);
               list = (ArrayList<UserMission>)Mission.getUserAllUnDoneMission1(ses.getRoleid(), 4);
           }
           else if (k == 3) {
               str = "您暂时没有副本任务";
               type = 5;
               tab = new GLN_TAB();
               tab.setPage_id(4);
               tab.setPage_type(2);
               tab.setPage_style(2);
               tab.setTitle("副本");
               Mission.terminateCacheUnDoneMission1(ses.getRoleid(), 5);
               list = (ArrayList<UserMission>)Mission.getUserAllUnDoneMission1(ses.getRoleid(), 5);
           }
           if (k == 1) {
               if (list.size() == 0) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   gpibean2.setContent(str);
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   tab.list.add(gpibean);
               }
               else {
                   for (final UserMission bean : list) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean2 = new GLN_Page_Item_Bean();
                       itemlist = new ArrayList<GLN_Page_Item_Bean>();
                       gpibean2.setType(10);
                       gpibean2.setContent(bean.getName());
                       gpibean2.setIs_NewLine(1);
                       itemlist.add(gpibean2);
                       gpibean.setItem((ArrayList)itemlist);
                       act = new GLN_List_Page_Item_Bean();
                       act.setName("查看");
                       act.setAct_id(1152);
                       act.setP1(bean.getMissionid());
                       act.setP2(2);
                       gpibean.button.add(act);
                       tab.list.add(gpibean);
                   }
               }
           }
           else if (k == 2) {
               if (list.size() == 0) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent("暂时没有磨难任务");
                   gpibean.setIs_NewLine(1);
                   tab.list.add(gpibean);
               }
               else {
                   int count = 1;
                   for (final UserMission bean2 : list) {
                       if (bean2.getPic() != 0 && bean2.getBoss() != 0) {
                           gpibean = new GLN_Page_Item_Bean();
                           gpibean.setType(76);
                           gpibean.setContent(String.valueOf(count) + "." + bean2.getName());
                           gpibean.setAct_id(1153);
                           gpibean.setP1(bean2.getMissionid());
                           gpibean.setP2(3);
                           gpibean.setIs_NewLine(1);
                           tab.list.add(gpibean);
                           gpibean = new GLN_Page_Item_Bean();
                           String str2 = "";
                           if (bean2.getMissionstate() < 0) {
                               gpibean.setType(10);
                               str2 = "(已完成)";
                           }
                           else if (bean2.getMissionstate() > 0) {
                               gpibean.setType(17);
                               str2 = "(进行中)";
                           }
                           gpibean.setContent(str2);
                           gpibean.setIs_NewLine(0);
                           tab.list.add(gpibean);
                           ++count;
                       }
                   }
               }
           }
           else if (k == 0) {
               int count = 1;
               if (list.size() == 0) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2.setType(10);
                   gpibean2.setContent(str);
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   tab.list.add(gpibean);
               }
               else {
                   for (final UserMission bean2 : list) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean.setType(76);
                       gpibean.setContent(String.valueOf(count) + "." + bean2.getName());
                       gpibean.setAct_id(1152);
                       gpibean.setP1(bean2.getMissionid());
                       gpibean.setIs_NewLine(1);
                       tab.list.add(gpibean);
                       String yq = "";
                       String ts = "";
                       NpcDialog dialog = null;
                       if (bean2.getType() == 2) {
                           dialog = Mission.getMissionDescrForPaoHuan(ses.getRoleid(), bean2.getMissionid());
                       }
                       else {
                           dialog = Mission.getMissionDescr1(ses.getRoleid(), bean2.getMissionid());
                       }
                       int npcid = 0;
                       if (dialog != null) {
                           DialogAction dialogAction = new DialogAction();
                           ts = dialog.getDescr();
                           if (bean2.getType() == 2) {
                               dialogAction = Mission.getDialogAction1(dialog.getId(), ses.getRoleid());
                           }
                           else {
                               dialogAction = Mission.getDialogAction(dialog.getId());
                           }
                           if (dialogAction != null && dialogAction.getNextState() != 0) {
                               yq = Mission.finishDialogCon(ses.getRoleid(), dialog.getId());
                           }
                       }
                       else {
                           dialog = Mission.getSiteMissionDescr(ses.getRoleid(), bean2.getMissionid());
                           if (dialog != null) {
                               ts = dialog.getDescr();
                               if (dialog.getNext_state_id() > 0) {
                                   yq = Mission.finishSiteDialogCon(ses.getRoleid(), dialog.getId());
                               }
                           }
                       }
                       if (yq.length() > 0) {
                           gpibean = new GLN_Page_Item_Bean();
                           gpibean.setType(10);
                           gpibean.setContent("任务要求:" + yq);
                           gpibean.setIs_NewLine(1);
                           tab.list.add(gpibean);
                       }
                       else {
                           gpibean = new GLN_Page_Item_Bean();
                           gpibean.setType(10);
                           gpibean.setContent("任务要求:无");
                           gpibean.setIs_NewLine(1);
                           tab.list.add(gpibean);
                       }
                       SiteNPC npc = null;
                       if (dialog != null) {
                           npcid = dialog.getNpcid();
                       }
                       if (NPCLogic.getMissionNpcInfo(npcid) != null) {
                           npc = NPCLogic.getMissionNpcInfo(npcid);
                       }
                       else if (NPCLogic.getMissionNpcInfo2(npcid) != null) {
                           npc = NPCLogic.getMissionNpcInfo2(npcid);
                       }
                       else if (NPCLogic.getMissionNpcInfo3(npcid) != null) {
                           npc = NPCLogic.getMissionNpcInfo3(npcid);
                       }
                       if (npc != null) {
                           gpibean = new GLN_Page_Item_Bean();
                           gpibean.setType(80);
                           gpibean.setContent(new StringBuilder().append(110000 + Integer.valueOf(npc.getPic())).toString());
                           gpibean.setIs_NewLine(1);
                           tab.list.add(gpibean);
                       }
                       if (npc != null) {
                           gpibean = new GLN_Page_Item_Bean();
                           gpibean.setType(53);
                           gpibean.setContent("寻路");
                           gpibean.setAct_id(230);
                           gpibean.setP1(npc.getSiteid());
                           gpibean.setP2(npc.getX());
                           gpibean.setP3(npc.getY());
                           if (bean2.getType() != 2) {
                               gpibean.setP5(1);
                           }
                           gpibean.setIs_NewLine(1);
                           tab.list.add(gpibean);
                       }
                       if (ts.length() > 0) {
                           gpibean = new GLN_Page_Item_Bean();
                           gpibean.setType(10);
                           gpibean.setContent("任务提示:" + ts);
                           gpibean.setIs_NewLine(1);
                           tab.list.add(gpibean);
                       }
                       else {
                           gpibean = new GLN_Page_Item_Bean();
                           gpibean.setType(10);
                           gpibean.setContent("任务提示:无");
                           gpibean.setIs_NewLine(1);
                           tab.list.add(gpibean);
                       }
                       String prize = "";
                       if (dialog != null) {
                           prize = Mission.processDialogPrizeInfro(dialog.getId());
                       }
                       if (prize.length() > 0) {
                           gpibean = new GLN_Page_Item_Bean();
                           gpibean.setType(10);
                           gpibean.setContent("任务奖励:" + prize);
                           gpibean.setIs_NewLine(1);
                           tab.list.add(gpibean);
                       }
                       ++count;
                   }
               }
           }
           else if (list.size() == 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("暂时没有磨难任务");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
           }
           else {
               int count = 1;
               for (final UserMission bean2 : list) {
                   if (bean2.getPic() != 0 && bean2.getBoss() != 0) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean.setType(76);
                       gpibean.setContent(String.valueOf(count) + "." + bean2.getName());
                       gpibean.setAct_id(1153);
                       gpibean.setP1(bean2.getMissionid());
                       gpibean.setP2(5);
                       gpibean.setIs_NewLine(1);
                       tab.list.add(gpibean);
                       gpibean = new GLN_Page_Item_Bean();
                       String str2 = "";
                       if (bean2.getMissionstate() < 0) {
                           gpibean.setType(10);
                           str2 = "(已完成)";
                       }
                       else if (bean2.getMissionstate() > 0) {
                           gpibean.setType(17);
                           str2 = "(进行中)";
                       }
                       gpibean.setContent(str2);
                       gpibean.setIs_NewLine(0);
                       tab.list.add(gpibean);
                       ++count;
                   }
               }
           }
           tablist.add(tab);
       }
       return tablist;
   }
 
   public static ArrayList<GLN_TAB> forging_tab(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int type = req.getP1();
     int button = req.getP2();
     if ((type < 1) || (type > 6)) {
       type = 4;
     }
     if ((button <= 0) || (button > 6)) {
       button = 1;
     }
     int base = 0;
     if (type == 1) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(1);
       tab.setPage_style(9);
       tab.setTitle("头盔");
 
       if (button == 1) {
         base = 1;
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("力量型");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("气血型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(2);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("法力型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(3);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("敏捷型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(4);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         ArrayList list = ForgeLogic.getArmingList(type, base);
 
         if (list.size() == 0)
         {
           RequestProcess.sendMsgBox(rps, "暂时没有此类装备可以打造");
         }
         else
         {
           int N = 0;
           if (list.size() % 40 > 0)
           {
             N = list.size() / 40;
             N++;
           } else {
             N = list.size() / 40;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1272);
             gpibean.setP1(type);
             gpibean.setP2(base);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
 
           int i = start;
           do {
             Arming_Bean bean = (Arming_Bean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(1280);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("   ");
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("打造");
             gpibean.setAct_id(1281);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
 
             i++; if (i >= pAGE_COUNT + start) break;  } while (i < list.size());
         }
 
       }
       else if (button == 2) {
         base = 2;
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("力量型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(1);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("气血型");
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("法力型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(3);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("敏捷型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(4);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         ArrayList list = ForgeLogic.getArmingList(type, base);
 
         if (list.size() == 0)
         {
           RequestProcess.sendMsgBox(rps, "暂时没有此类装备可以打造");
         }
         else
         {
           int N = 0;
           if (list.size() % 40 > 0)
           {
             N = list.size() / 40;
             N++;
           } else {
             N = list.size() / 40;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1272);
             gpibean.setP1(type);
             gpibean.setP2(base);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
 
           int i = start;
           do {
             Arming_Bean bean = (Arming_Bean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(1280);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("   ");
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("打造");
             gpibean.setAct_id(1281);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
 
             i++; if (i >= pAGE_COUNT + start) break;  } while (i < list.size());
         }
 
       }
       else if (button == 3) {
         base = 3;
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("力量型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(1);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("气血型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(2);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("法力型");
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("敏捷型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(4);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         ArrayList list = ForgeLogic.getArmingList(type, base);
 
         if (list.size() == 0)
         {
           RequestProcess.sendMsgBox(rps, "暂时没有此类装备可以打造");
         }
         else
         {
           int N = 0;
           if (list.size() % 40 > 0)
           {
             N = list.size() / 40;
             N++;
           } else {
             N = list.size() / 40;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1272);
             gpibean.setP1(type);
             gpibean.setP2(base);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
 
           int i = start;
           do {
             Arming_Bean bean = (Arming_Bean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(1280);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("   ");
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("打造");
             gpibean.setAct_id(1281);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
 
             i++; if (i >= pAGE_COUNT + start) break;  } while (i < list.size());
         }
 
       }
       else
       {
         base = 4;
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("力量型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(1);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("气血型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(2);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("法力型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(3);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("敏捷型");
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         ArrayList list = ForgeLogic.getArmingList(type, base);
 
         if (list.size() == 0)
         {
           RequestProcess.sendMsgBox(rps, "暂时没有此类装备可以打造");
         }
         else
         {
           int N = 0;
           if (list.size() % 40 > 0)
           {
             N = list.size() / 40;
             N++;
           } else {
             N = list.size() / 40;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1272);
             gpibean.setP1(type);
             gpibean.setP2(base);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
 
           for (int i = start; (i < pAGE_COUNT + start) && (i < list.size()); i++)
           {
             Arming_Bean bean = (Arming_Bean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(1280);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("   ");
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("打造");
             gpibean.setAct_id(1281);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
 
         }
 
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("武器");
       tab.setAct_id(1272);
       tab.setP1(2);
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("铠甲");
       tab.setAct_id(1272);
       tab.setP1(3);
 
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("项链");
       tab.setAct_id(1272);
       tab.setP1(4);
 
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("护腕");
       tab.setAct_id(1272);
       tab.setP1(5);
 
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("战靴");
       tab.setAct_id(1272);
       tab.setP1(6);
 
       tablist.add(tab);
     } else if (type == 2) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("头盔");
       tab.setAct_id(1272);
       tab.setP1(1);
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(1);
       tab.setPage_style(9);
       tab.setTitle("武器");
 
       if (button == 1) {
         base = 1;
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("力量型");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("气血型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(2);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("法力型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(3);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("敏捷型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(4);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         ArrayList list = ForgeLogic.getArmingList(type, base);
 
         if (list.size() == 0)
         {
           RequestProcess.sendMsgBox(rps, "暂时没有此类装备可以打造");
         }
         else
         {
           int N = 0;
           if (list.size() % 40 > 0)
           {
             N = list.size() / 40;
             N++;
           } else {
             N = list.size() / 40;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1272);
             gpibean.setP1(type);
             gpibean.setP2(base);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
 
           int i = start;
           do {
             Arming_Bean bean = (Arming_Bean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(1280);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("   ");
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("打造");
             gpibean.setAct_id(1281);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
 
             i++; if (i >= pAGE_COUNT + start) break;  } while (i < list.size());
         }
 
       }
       else if (button == 2) {
         base = 2;
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("力量型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(1);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("气血型");
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("法力型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(3);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("敏捷型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(4);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         ArrayList list = ForgeLogic.getArmingList(type, base);
 
         if (list.size() == 0)
         {
           RequestProcess.sendMsgBox(rps, "暂时没有此类装备可以打造");
         }
         else
         {
           int N = 0;
           if (list.size() % 40 > 0)
           {
             N = list.size() / 40;
             N++;
           } else {
             N = list.size() / 40;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1272);
             gpibean.setP1(type);
             gpibean.setP2(base);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
 
           int i = start;
           do {
             Arming_Bean bean = (Arming_Bean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(1280);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("   ");
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("打造");
             gpibean.setAct_id(1281);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
 
             i++; if (i >= pAGE_COUNT + start) break;  } while (i < list.size());
         }
 
       }
       else if (button == 3) {
         base = 3;
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("力量型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(1);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("气血型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(2);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("法力型");
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("敏捷型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(4);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         ArrayList list = ForgeLogic.getArmingList(type, base);
 
         if (list.size() == 0)
         {
           RequestProcess.sendMsgBox(rps, "暂时没有此类装备可以打造");
         }
         else
         {
           int N = 0;
           if (list.size() % 40 > 0)
           {
             N = list.size() / 40;
             N++;
           } else {
             N = list.size() / 40;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1272);
             gpibean.setP1(type);
             gpibean.setP2(base);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
 
           int i = start;
           do {
             Arming_Bean bean = (Arming_Bean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(1280);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("   ");
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("打造");
             gpibean.setAct_id(1281);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
 
             i++; if (i >= pAGE_COUNT + start) break;  } while (i < list.size());
         }
 
       }
       else
       {
         base = 4;
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("力量型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(1);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("气血型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(2);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("法力型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(3);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("敏捷型");
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         ArrayList list = ForgeLogic.getArmingList(type, base);
 
         if (list.size() == 0)
         {
           RequestProcess.sendMsgBox(rps, "暂时没有此类装备可以打造");
         }
         else
         {
           int N = 0;
           if (list.size() % 40 > 0)
           {
             N = list.size() / 40;
             N++;
           } else {
             N = list.size() / 40;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1272);
             gpibean.setP1(type);
             gpibean.setP2(base);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
 
           for (int i = start; (i < pAGE_COUNT + start) && (i < list.size()); i++)
           {
             Arming_Bean bean = (Arming_Bean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(1280);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("   ");
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("打造");
             gpibean.setAct_id(1281);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
 
         }
 
       }
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("铠甲");
       tab.setAct_id(1272);
       tab.setP1(3);
 
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("项链");
       tab.setAct_id(1272);
       tab.setP1(4);
 
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("护腕");
       tab.setAct_id(1272);
       tab.setP1(5);
 
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("战靴");
       tab.setAct_id(1272);
       tab.setP1(6);
 
       tablist.add(tab);
     } else if (type == 3) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("头盔");
       tab.setAct_id(1272);
       tab.setP1(1);
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("武器");
       tab.setAct_id(1272);
       tab.setP1(2);
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(1);
       tab.setPage_style(9);
       tab.setTitle("铠甲");
 
       if (button == 1) {
         base = 1;
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("力量型");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("气血型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(2);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("法力型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(3);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("敏捷型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(4);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         ArrayList list = ForgeLogic.getArmingList(type, base);
 
         if (list.size() == 0)
         {
           RequestProcess.sendMsgBox(rps, "暂时没有此类装备可以打造");
         }
         else
         {
           int N = 0;
           if (list.size() % 40 > 0)
           {
             N = list.size() / 40;
             N++;
           } else {
             N = list.size() / 40;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1272);
             gpibean.setP1(type);
             gpibean.setP2(base);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
 
           int i = start;
           do {
             Arming_Bean bean = (Arming_Bean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(1280);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("   ");
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("打造");
             gpibean.setAct_id(1281);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
 
             i++; if (i >= pAGE_COUNT + start) break;  } while (i < list.size());
         }
 
       }
       else if (button == 2) {
         base = 2;
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("力量型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(1);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("气血型");
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("法力型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(3);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("敏捷型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(4);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         ArrayList list = ForgeLogic.getArmingList(type, base);
 
         if (list.size() == 0)
         {
           RequestProcess.sendMsgBox(rps, "暂时没有此类装备可以打造");
         }
         else
         {
           int N = 0;
           if (list.size() % 40 > 0)
           {
             N = list.size() / 40;
             N++;
           } else {
             N = list.size() / 40;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1272);
             gpibean.setP1(type);
             gpibean.setP2(base);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
 
           int i = start;
           do {
             Arming_Bean bean = (Arming_Bean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(1280);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("   ");
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("打造");
             gpibean.setAct_id(1281);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
 
             i++; if (i >= pAGE_COUNT + start) break;  } while (i < list.size());
         }
 
       }
       else if (button == 3) {
         base = 3;
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("力量型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(1);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("气血型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(2);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("法力型");
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("敏捷型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(4);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         ArrayList list = ForgeLogic.getArmingList(type, base);
 
         if (list.size() == 0)
         {
           RequestProcess.sendMsgBox(rps, "暂时没有此类装备可以打造");
         }
         else
         {
           int N = 0;
           if (list.size() % 40 > 0)
           {
             N = list.size() / 40;
             N++;
           } else {
             N = list.size() / 40;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1272);
             gpibean.setP1(type);
             gpibean.setP2(base);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
 
           int i = start;
           do {
             Arming_Bean bean = (Arming_Bean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(1280);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("   ");
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("打造");
             gpibean.setAct_id(1281);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
 
             i++; if (i >= pAGE_COUNT + start) break;  } while (i < list.size());
         }
 
       }
       else
       {
         base = 4;
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("力量型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(1);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("气血型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(2);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("法力型");
         gpibean.setAct_id(1272);
         gpibean.setP1(type);
         gpibean.setP2(3);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("敏捷型");
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         ArrayList list = ForgeLogic.getArmingList(type, base);
 
         if (list.size() == 0)
         {
           RequestProcess.sendMsgBox(rps, "暂时没有此类装备可以打造");
         }
         else
         {
           int N = 0;
           if (list.size() % 40 > 0)
           {
             N = list.size() / 40;
             N++;
           } else {
             N = list.size() / 40;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1272);
             gpibean.setP1(type);
             gpibean.setP2(base);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
 
           for (int i = start; (i < pAGE_COUNT + start) && (i < list.size()); i++)
           {
             Arming_Bean bean = (Arming_Bean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(1280);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("   ");
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("打造");
             gpibean.setAct_id(1281);
             gpibean.setP1(bean.getId());
             gpibean.setP2(type);
             gpibean.setP3(base);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
 
         }
 
       }
 
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("项链");
       tab.setAct_id(1272);
       tab.setP1(4);
 
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("护腕");
       tab.setAct_id(1272);
       tab.setP1(5);
 
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("战靴");
       tab.setAct_id(1272);
       tab.setP1(6);
 
       tablist.add(tab);
     } else if (type == 4) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("头盔");
       tab.setAct_id(1272);
       tab.setP1(1);
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("武器");
       tab.setAct_id(1272);
       tab.setP1(2);
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("铠甲");
       tab.setAct_id(1272);
       tab.setP1(3);
 
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(1);
       tab.setPage_style(9);
       tab.setTitle("项链");
 
       base = 6;
       ArrayList list = ForgeLogic.getArmingList(type, base);
 
       if (list.size() == 0)
       {
         RequestProcess.sendMsgBox(rps, "暂时没有此类装备可以打造");
       }
       else
       {
         int N = 0;
         if (list.size() % 40 > 0)
         {
           N = list.size() / 40;
           N++;
         } else {
           N = list.size() / 40;
         }
 
         int pageid = req.getP5();
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("更多");
           gpibean.setAct_id(1272);
           gpibean.setP1(type);
           gpibean.setP2(base);
           gpibean.setP5(pageid + 1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
 
         int pAGE_COUNT = 40;
         int start = pAGE_COUNT * pageid;
 
         for (int i = start; (i < pAGE_COUNT + start) && (i < list.size()); i++)
         {
           Arming_Bean bean = (Arming_Bean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(1280);
           gpibean.setP1(bean.getId());
           gpibean.setP2(type);
           gpibean.setP3(base);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("   ");
           gpibean.setIs_NewLine(2);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("打造");
           gpibean.setAct_id(1281);
           gpibean.setP1(bean.getId());
           gpibean.setP2(type);
           gpibean.setP3(base);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("护腕");
       tab.setAct_id(1272);
       tab.setP1(5);
 
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("战靴");
       tab.setAct_id(1272);
       tab.setP1(6);
 
       tablist.add(tab);
     } else if (type == 5) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("头盔");
       tab.setAct_id(1272);
       tab.setP1(1);
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("武器");
       tab.setAct_id(1272);
       tab.setP1(2);
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("铠甲");
       tab.setAct_id(1272);
       tab.setP1(3);
 
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("项链");
       tab.setAct_id(1272);
       tab.setP1(4);
 
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(1);
       tab.setPage_style(9);
       tab.setTitle("护腕");
 
       base = 6;
       ArrayList list = ForgeLogic.getArmingList(type, base);
 
       if (list.size() == 0)
       {
         RequestProcess.sendMsgBox(rps, "暂时没有此类装备可以打造");
       }
       else
       {
         int N = 0;
         if (list.size() % 40 > 0)
         {
           N = list.size() / 40;
           N++;
         } else {
           N = list.size() / 40;
         }
 
         int pageid = req.getP5();
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("更多");
           gpibean.setAct_id(1272);
           gpibean.setP1(type);
           gpibean.setP2(base);
           gpibean.setP5(pageid + 1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
 
         int pAGE_COUNT = 40;
         int start = pAGE_COUNT * pageid;
 
         for (int i = start; (i < pAGE_COUNT + start) && (i < list.size()); i++)
         {
           Arming_Bean bean = (Arming_Bean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(1280);
           gpibean.setP1(bean.getId());
           gpibean.setP2(type);
           gpibean.setP3(base);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("   ");
           gpibean.setIs_NewLine(2);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("打造");
           gpibean.setAct_id(1281);
           gpibean.setP1(bean.getId());
           gpibean.setP2(type);
           gpibean.setP3(base);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("战靴");
       tab.setAct_id(1272);
       tab.setP1(6);
 
       tablist.add(tab);
     } else {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("头盔");
       tab.setAct_id(1272);
       tab.setP1(1);
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("武器");
       tab.setAct_id(1272);
       tab.setP1(2);
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("铠甲");
       tab.setAct_id(1272);
       tab.setP1(3);
 
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("项链");
       tab.setAct_id(1272);
       tab.setP1(4);
 
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("护腕");
       tab.setAct_id(1272);
       tab.setP1(5);
 
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(1);
       tab.setPage_style(9);
       tab.setTitle("战靴");
 
       base = 6;
       ArrayList list = ForgeLogic.getArmingList(type, base);
 
       if (list.size() == 0)
       {
         RequestProcess.sendMsgBox(rps, "暂时没有此类装备可以打造");
       }
       else
       {
         int N = 0;
         if (list.size() % 40 > 0)
         {
           N = list.size() / 40;
           N++;
         } else {
           N = list.size() / 40;
         }
 
         int pageid = req.getP5();
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("更多");
           gpibean.setAct_id(1272);
           gpibean.setP1(type);
           gpibean.setP2(base);
           gpibean.setP5(pageid + 1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
 
         int pAGE_COUNT = 40;
         int start = pAGE_COUNT * pageid;
 
         for (int i = start; (i < pAGE_COUNT + start) && (i < list.size()); i++)
         {
           Arming_Bean bean = (Arming_Bean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(1280);
           gpibean.setP1(bean.getId());
           gpibean.setP2(type);
           gpibean.setP3(base);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("   ");
           gpibean.setIs_NewLine(2);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("打造");
           gpibean.setAct_id(1281);
           gpibean.setP1(bean.getId());
           gpibean.setP2(type);
           gpibean.setP3(base);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> stone_tab(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
     ArrayList<StoneBean> old_list = new ArrayList();
     ArrayList list = new ArrayList();
     int s1 = req.getP1();
     int s2 = req.getP2();
     int type = req.getP3();
     String name = null;
     String name2 = null;
     StoneBean sbean1 = null;
     StoneBean sbean2 = null;
     String str = "";
     if ((type < 1) || (type > 2)) {
       type = 1;
     }
     if (type == 1) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(2);
       tab.setPage_style(9);
       tab.setTitle("回收宝石");
 
       old_list = ArmingLogic.getUserStoneList(ses.getRoleid());
 
       ArrayList lockList = LockDAO.getStoneDAO(ses.getRoleid());
       if ((lockList != null) && (lockList.size() > 0) && (old_list != null) && (old_list.size() > 0))
         for (StoneBean stone : old_list)
         {
           if (!lockList.contains(Integer.valueOf(stone.getId())))
           {
             list.add(stone);
           }
         }
       else {
         list = old_list;
       }
 
       if ((list == null) || (list.size() == 0))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("您没有可以出售的宝石");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
       }
       else
       {
         int N = 0;
         if (list.size() % 40 > 0)
         {
           N = list.size() / 40;
           N++;
         } else {
           N = list.size() / 40;
         }
 
         int pageid = req.getP5();
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(1273);
           act.setP3(type);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
 
         int pAGE_COUNT = 40;
         int start = pAGE_COUNT * pageid;
 
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           StoneBean bean = (StoneBean)list.get(i);
 
           if (!lockList.contains(Integer.valueOf(bean.getId())))
           {
             int sell_price = ArmingLogic.get_stone_sell_price(bean.getLevel());
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(bean.getLevel() + "级" + bean.getName() + "(" + sell_price + "两)");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("出售");
             act.setAct_id(1283);
             act.setP1(bean.getId());
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(1064);
             act.setP1(bean.getId());
             act.setP2(1);
             act.setP3(9);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
         }
       }
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("宝石合成");
       tab.setAct_id(1273);
       tab.setP3(2);
       tablist.add(tab);
     }
     else if (type == 2) {
       list = new ArrayList();
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("回收宝石");
       tab.setAct_id(1273);
       tab.setP3(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(1);
       tab.setPage_style(9);
       tab.setTitle("宝石合成");
 
       VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
 
       if (((User.getTransformTimes(User.getRoleType(ses.getSid())) == 0) || (User.getLvl(ses.getSid()) < 70)) && (((vip != null) && (vip.getLevel() < 6)) || (vip == null)))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("只有70级以上的转职角色才能使用合成宝石");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
       else
       {
         if (s1 > 0)
         {
           sbean1 = ArmingLogic.getStoneBeanByID(s1, ses.getRoleid());
           if (sbean1 != null)
             name = sbean1.getName();
         }
         if (s2 > 0)
         {
           sbean2 = ArmingLogic.getStoneBeanByID(s2, ses.getRoleid());
           if (sbean2 != null)
             name2 = sbean2.getName();
         }
         if (name == null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("请选择基础材料:");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("[空]");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择");
           gpibean.setAct_id(1284);
           gpibean.setP3(1);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("[空]");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择");
           gpibean.setAct_id(1284);
           gpibean.setP3(1);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
         }
         else if ((name != null) && (name2 == null))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("[");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(sbean1.getLevel() + "级" + sbean1.getName());
           gpibean.setAct_id(1064);
           gpibean.setP1(sbean1.getId());
           gpibean.setP2(2);
           gpibean.setP3(9);
           gpibean.setP4(s1);
           gpibean.setP5(s2);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("]");
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择");
           gpibean.setAct_id(1284);
           gpibean.setP3(1);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("[空]");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择");
           gpibean.setAct_id(1284);
           gpibean.setP1(s1);
           gpibean.setP3(2);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
         }
         else if ((name != null) && (name2 != null))
         {
           int lvl = sbean1.getLevel();
 
           int need_money = (lvl + 1) * 100;
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("基础材料:");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(sbean1.getLevel() + "级" + sbean1.getName());
           gpibean.setAct_id(1064);
           gpibean.setP1(sbean1.getId());
           gpibean.setP2(2);
           gpibean.setP3(9);
           gpibean.setP4(s1);
           gpibean.setP5(s2);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择");
           gpibean.setAct_id(1284);
           gpibean.setP3(1);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(sbean2.getLevel() + "级" + sbean2.getName());
           gpibean.setAct_id(1064);
           gpibean.setP1(sbean2.getId());
           gpibean.setP2(2);
           gpibean.setP3(9);
           gpibean.setP4(s1);
           gpibean.setP5(s2);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择");
           gpibean.setAct_id(1284);
           gpibean.setP1(s1);
           gpibean.setP3(2);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("合成" + (lvl + 1 > 10 ? 10 : lvl + 1) + "级宝石需要花费" + need_money + "银两");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("确认合成");
           gpibean.setAct_id(1286);
           gpibean.setP1(s1);
           gpibean.setP2(s2);
           gpibean.setP3(99);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("宝石合成规则");
       gpibean.setAct_id(1285);
       gpibean.setP1(1);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> merge_tab(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
     int title = req.getP4();
     if ((title < 1) || (title > 2)) {
       title = 1;
     }
     if (title == 1) {
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(1);
       tab.setPage_style(9);
       tab.setTitle("矿石合成");
       int first = req.getP1();
 
       int second = req.getP2();
 
       int action = req.getP3();
       String str = new String();
       int level = 0;
       int type = 0;
       String name = new String();
       String name2 = new String();
       int firstid = 0;
       if (first > 0)
       {
         Goods_Bean mgb = Goods_Logic.getGoodsInfo(first);
         if (mgb != null)
         {
           firstid = mgb.getId();
           if ((firstid >= 38) && (firstid < 48)) {
             str = mgb.getLevel() + 1 + "级铁矿";
             type = 1;
           }
           if ((firstid >= 48) && (firstid < 58)) {
             str = mgb.getLevel() + 1 + "级银矿";
             type = 2;
           }
           if ((firstid >= 58) && (firstid < 68)) {
             str = mgb.getLevel() + 1 + "级金矿";
             type = 3;
           }
           name = mgb.getName();
           level = mgb.getLevel();
         }
       }
 
       if (second > 0)
       {
         if (action == 1)
         {
           Goods_Bean mgb2 = Goods_Logic.getGoodsInfo(second);
           name2 = mgb2.getName();
         }
         else
         {
           Arming_Bean bean2 = ArmingLogic.getArmingBeanByID(second, ses.getRoleid());
           name2 = bean2.getName();
         }
       }
       if ((first == 0) || ((name2 == null) && (name2.equals("小刀"))))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("请选择基础材料:");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("[空]");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择");
         gpibean.setAct_id(1287);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("[空]");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择");
         gpibean.setAct_id(1287);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
       }
       else if ((first > 0) && (second == 0))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您将要合成" + str);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("[" + name + "]");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择");
         gpibean.setAct_id(1287);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("[空]");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择");
         gpibean.setAct_id(1288);
         gpibean.setP1(first);
         gpibean.setP2(level);
         gpibean.setP3(type);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您将要合成" + str);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("[" + name + "]");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择");
         gpibean.setAct_id(1287);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("[" + name2 + "]");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择");
         gpibean.setAct_id(1288);
         gpibean.setP1(first);
         gpibean.setP2(level);
         gpibean.setP3(type);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
       }
 
       if ((first > 0) && (second > 0))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(12);
         gpibean.setContent("打造" + str + "需要花费" + ForgeLogic.getMergePrice(level + 1) + "银两");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确认合成");
         gpibean.setAct_id(1289);
         gpibean.setP1(first);
         gpibean.setP2(second);
         gpibean.setP3(action);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
       tablist.add(tab);
 
       title = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("购买矿石");
       tab.setAct_id(1275);
       tab.setP4(2);
       tablist.add(tab);
     }
     else if (title == 2)
     {
       title = 1;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("矿石合成");
       tab.setAct_id(1275);
       tab.setP4(1);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(2);
       tab.setPage_style(9);
       tab.setTitle("购买矿石");
 
       SiteBean site = User.getUserCurSite(ses.getSid());
 
       ArrayList list = BourseLogic.getShopGoodsList(5, site.getId(), 2);
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("暂时没有商品");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
       }
       else
       {
         int N = 0;
         if (list.size() % 40 > 0)
         {
           N = list.size() / 40;
           N++;
         } else {
           N = list.size() / 40;
         }
 
         int pageid = req.getP5();
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(1275);
           act.setP4(2);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
           tab.list.add(gpibean);
         }
 
         int pAGE_COUNT = 40;
         int start = pAGE_COUNT * pageid;
 
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           Goods_Bean bean = (Goods_Bean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(bean.getName() + "(" + bean.getBuy_price() + ")");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("购买");
           act.setAct_id(1293);
           act.setP1(bean.getId());
           act.setP2(5);
           gpibean.button.add(act);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1292);
           act.setP1(bean.getId());
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> training_tab(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int pageid = req.getP5();
     int type = req.getP1();
     if ((type < 1) || (type > 4)) {
       type = 1;
     }
 
     ArrayList list = new ArrayList();
     if (type == 1) {
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(1);
       tab.setPage_style(9);
       tab.setTitle("开始炼丹");
 
       int n_time = HouseLogic.getUser_Barrack_XL_Time(ses.getRoleid());
       if (n_time > 0)
       {
         int h = n_time / 60;
         int m = n_time % 60;
 
         if (h > 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("您本次炼丹结束还需" + h + "小时" + m + "分钟");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("您本次炼丹结束还需" + m + "分钟");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
       }
       else if (HouseLogic.hasUserBarrackXL_TODAY(ses.getRoleid()))
       {
         Calendar calendar = Calendar.getInstance();
         int h = calendar.get(11);
         int m = calendar.get(12);
         String lt_time = "";
         if (m > 0)
         {
           lt_time = 24 - h + "小时";
         }
         else
         {
           lt_time = 24 - h - 1 + "小时" + (60 - m) + "分钟";
         }
         RequestProcess.sendMsgBox(rps, "您今日已经设置了炼丹计划,每天只能炼丹一次," + lt_time + "后您可以再次进行炼丹");
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("请等待炼丹结束之后，再来设置炼丹计划");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
       else
       {
         int lvl = User.getLvl(ses.getSid());
 
         VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
 
         if (lvl > User.getPlayerLvlLimit(ses.getRoleid(), User.getRoleType(ses.getSid())))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您的实力已经超出修仙可以修炼上限,需等更有能力的丹炉来到时才可继续炼丹,请以后再来看看.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
         else if (((lvl > 19) && (lvl < User.getPlayerLvlLimit(ses.getRoleid(), User.getRoleType(ses.getSid())))) || ((vip != null) && (vip.getLevel() >= 3)))
         {
           int n_price = 20;
 
           if (lvl < 41)
             n_price = 60;
           else if (lvl < 71)
             n_price = 80;
           else {
             n_price = 100;
           }
 
           int uu_count = 150;
           if (lvl > 70)
           {
             uu_count = 200;
           }
           else if (lvl > 40)
           {
             uu_count = 150;
           }
           else
           {
             uu_count = 100;
           }
 
           if ((HouseLogic.Has_Barrack_XL_BJ) || (FunctionSettingLogic.getHDStateFromMaster(121)))
           {
             n_price /= 2;
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("好消息:今日修炼金丹半价优惠!");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您当前" + lvl + "级,炼丹费用为每个金丹" + n_price + "金砖,每颗金丹可以获得当前" + uu_count + "次战斗的标准经验值,每多炼1个金丹,可增加1%的经验值.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           int sinew = User.getUserManagerCache(ses.getSid()).getUserRole().getSinew();
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您当前体力值" + sinew + "(可供炼制" + sinew / 20 + "个金丹)");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您现在有" + TempLogic.getUserGold(ses.getRoleid()) + "金砖.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           int add_exp = SanGuoLogic.getStandarExp(lvl) * uu_count;
 
           if ((vip != null) && (vip.getLevel() >= 3)) {
             if ((vip.getLevel() >= 5) || (User.getLvl(ses.getSid()) >= 51))
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("10个金丹(+" + add_exp * 10 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(10);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("9个金丹(+" + add_exp * 9 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(9);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("8个金丹(+" + add_exp * 8 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(8);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("7个金丹(+" + add_exp * 7 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(7);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("6个金丹(+" + add_exp * 6 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(6);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("5个金丹(+" + add_exp * 5 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(5);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("4个金丹(+" + add_exp * 4 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(4);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("3个金丹(+" + add_exp * 3 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(3);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("2个金丹(+" + add_exp * 2 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(2);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("1个金丹(+" + add_exp + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(1);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             } else if ((vip.getLevel() >= 3) || ((User.getLvl(ses.getSid()) >= 41) && (User.getLvl(ses.getSid()) < 51))) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("5个金丹(+" + add_exp * 5 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(5);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("4个金丹(+" + add_exp * 4 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(4);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("3个金丹(+" + add_exp * 3 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(3);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("2个金丹(+" + add_exp * 2 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(2);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("1个金丹(+" + add_exp + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(1);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             }
           } else {
             if (lvl >= 51)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("10个金丹(+" + add_exp * 10 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(10);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("9个金丹(+" + add_exp * 9 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(9);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("8个金丹(+" + add_exp * 8 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(8);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("7个金丹(+" + add_exp * 7 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(7);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("6个金丹(+" + add_exp * 6 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(6);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("5个金丹(+" + add_exp * 5 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(5);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("4个金丹(+" + add_exp * 4 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(4);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("3个金丹(+" + add_exp * 3 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(3);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("2个金丹(+" + add_exp * 2 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(2);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("1个金丹(+" + add_exp + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(1);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             } else if ((lvl >= 41) && (lvl <= 50)) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("5个金丹(+" + add_exp * 5 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(5);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("4个金丹(+" + add_exp * 4 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(4);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("3个金丹(+" + add_exp * 3 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(3);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("2个金丹(+" + add_exp * 2 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(2);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("1个金丹(+" + add_exp + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(1);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             }
             else if ((lvl >= 31) && (lvl <= 40)) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("2个金丹(+" + add_exp * 2 + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(2);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("1个金丹(+" + add_exp + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(1);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             }
             else if ((lvl >= 20) && (lvl <= 30)) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("1个金丹(+" + add_exp + "经验)");
               gpibean.setAct_id(1207);
               gpibean.setP1(lvl);
               gpibean.setP2(1);
               gpibean.setP3(sinew / 20);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             }
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("成为vip可最多选择修炼5-10颗金丹");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("修仙说明:玩家可将炼丹委托给太上老君.(每日只可炼丹一次,最多可炼制10颗金丹,每炼制1颗金丹需要消耗20点体力值)");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("20级以后才可以请太上老君炼丹,请您继续努力.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("正在炼丹");
       tab.setAct_id(1204);
       tab.setP1(2);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("完成练丹");
       tab.setAct_id(1204);
       tab.setP1(3);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("说明");
       tab.setAct_id(1204);
       tab.setP1(4);
       tablist.add(tab);
     } else if (type == 2) {
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("开始炼丹");
       tab.setAct_id(1204);
       tab.setP1(1);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(2);
       tab.setPage_style(9);
       tab.setTitle("正在炼丹");
       list = HouseLogic.getXLUserList();
 
       int N = 0;
       if (list.size() % 40 > 0)
       {
         N = list.size() / 40;
         N++;
       } else {
         N = list.size() / 40;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1204);
         act.setP1(type);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
         tab.list.add(gpibean);
       }
 
       int pAGE_COUNT = 40;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() > 0)
       {
         int i = start;
         do {
           UserRole bean = (UserRole)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(bean.getName());
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("查看");
           act.setAct_id(780);
           act.setP1(bean.getId());
           act.setP2(req.getAct_id());
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
 
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("暂时还没有炼丹记录~");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("完成练丹");
       tab.setAct_id(1204);
       tab.setP1(3);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("说明");
       tab.setAct_id(1204);
       tab.setP1(4);
       tablist.add(tab);
     } else if (type == 3) {
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("开始炼丹");
       tab.setAct_id(1204);
       tab.setP1(1);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("正在炼丹");
       tab.setAct_id(1204);
       tab.setP1(2);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(2);
       tab.setPage_style(9);
       tab.setTitle("完成练丹");
       list = HouseLogic.getXL_End_UserList();
 
       int N = 0;
       if (list.size() % 40 > 0)
       {
         N = list.size() / 40;
         N++;
       } else {
         N = list.size() / 40;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1204);
         act.setP1(type);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
         tab.list.add(gpibean);
       }
 
       int pAGE_COUNT = 40;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() > 0)
       {
         int i = start;
         do {
           UserRole bean = (UserRole)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(bean.getName());
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("查看");
           act.setAct_id(780);
           act.setP1(bean.getId());
           act.setP2(req.getAct_id());
           gpibean.button.add(act);
           tab.list.add(gpibean);
 
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("目前没有人在炼丹");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("说明");
       tab.setAct_id(1204);
       tab.setP1(4);
       tablist.add(tab);
     } else if (type == 4) {
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("开始炼丹");
       tab.setAct_id(1204);
       tab.setP1(1);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("正在炼丹");
       tab.setAct_id(1204);
       tab.setP1(2);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("完成练丹");
       tab.setAct_id(1204);
       tab.setP1(3);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(1);
       tab.setPage_style(9);
       tab.setTitle("说明");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("每次炼丹可设定为1-10颗之间");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("每炼制一颗金丹需要20点体力值和一小时");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("20-40级玩家,每炼制一颗金丹需要60金砖,获得100次标准经验值");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("41-70级玩家,每炼制一颗金丹需要80金砖,获得150次标准经验值");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("71级以上玩家,每炼制一颗金丹需要100金砖,获得200次标准经验值");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("每多练一颗金丹,可增加1%的经验值");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("注意事项：");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1.20-30级玩家每天最多只能炼制1颗金丹");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2.31-40级玩家每天最多只能炼制2颗金丹");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3.41-50级玩家每天最多只能炼制5颗金丹");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4.50级以上玩家每天可以炼制10颗金丹");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> buy_armingshop_tab(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int type = req.getP1();
     String str = "";
     SiteBean site = User.getUserCurSite(ses.getSid());
     if ((type < 1) || (type > 6)) {
       type = 4;
     }
     ArrayList list = new ArrayList();
     if (type == 1) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(2);
       tab.setPage_style(9);
       tab.setTitle("头盔");
       list = ArmingShopLogic.getShopArmingList(type, site.getId());
 
       int N = 0;
       if (list.size() % 40 > 0)
       {
         N = list.size() / 40;
         N++;
       } else {
         N = list.size() / 40;
       }
 
       int pageid = req.getP5();
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1299);
         act.setP1(type);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         tab.list.add(gpibean);
       }
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("暂时没有装备销售");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
 
         RequestProcess.sendMsgBox(rps, "暂时没有此类装备出售.");
       }
       else
       {
         int pAGE_COUNT = 40;
         int start = pAGE_COUNT * pageid;
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           Arming_Bean bean = (Arming_Bean)list.get(i);
 
           String ss = "";
           if (bean.getBase_id() == 1)
             ss = "力量型";
           else if (bean.getBase_id() == 2)
             ss = "气血型";
           else if (bean.getBase_id() == 3)
             ss = "法力型";
           else if (bean.getBase_id() == 4)
             ss = "敏捷型";
           else if (bean.getBase_id() == 5) {
             ss = "平衡型";
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(bean.getName() + "(" + bean.getPrice() + "两)(" + ss + ")");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1297);
           act.setP1(bean.getId());
           act.setP2(type);
           act.setP3(req.getAct_id());
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("武器");
       tab.setAct_id(1299);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("铠甲");
       tab.setAct_id(1299);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("项链");
       tab.setAct_id(1299);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("护腕");
       tab.setAct_id(1299);
       tab.setP1(5);
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("战靴");
       tab.setAct_id(1299);
       tab.setP1(6);
       tablist.add(tab);
     } else if (type == 2) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("头盔");
       tab.setAct_id(1299);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(2);
       tab.setPage_style(9);
       tab.setTitle("武器");
       list = ArmingShopLogic.getShopArmingList(type, site.getId());
 
       int N = 0;
       if (list.size() % 40 > 0)
       {
         N = list.size() / 40;
         N++;
       } else {
         N = list.size() / 40;
       }
 
       int pageid = req.getP5();
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1299);
         act.setP1(type);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         tab.list.add(gpibean);
       }
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("暂时没有装备销售");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
 
         RequestProcess.sendMsgBox(rps, "暂时没有此类装备出售.");
       }
       else
       {
         int pAGE_COUNT = 40;
         int start = pAGE_COUNT * pageid;
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           Arming_Bean bean = (Arming_Bean)list.get(i);
 
           String ss = "";
           if (bean.getBase_id() == 1)
             ss = "力量型";
           else if (bean.getBase_id() == 2)
             ss = "气血型";
           else if (bean.getBase_id() == 3)
             ss = "法力型";
           else if (bean.getBase_id() == 4)
             ss = "敏捷型";
           else if (bean.getBase_id() == 5) {
             ss = "平衡型";
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(bean.getName() + "(" + bean.getPrice() + "两)(" + ss + ")");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1297);
           act.setP1(bean.getId());
           act.setP2(type);
           act.setP3(req.getAct_id());
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("铠甲");
       tab.setAct_id(1299);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("项链");
       tab.setAct_id(1299);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("护腕");
       tab.setAct_id(1299);
       tab.setP1(5);
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("战靴");
       tab.setAct_id(1299);
       tab.setP1(6);
       tablist.add(tab);
     } else if (type == 3) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("头盔");
       tab.setAct_id(1299);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("武器");
       tab.setAct_id(1299);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(2);
       tab.setPage_style(9);
       tab.setTitle("铠甲");
       list = ArmingShopLogic.getShopArmingList(type, site.getId());
 
       int N = 0;
       if (list.size() % 40 > 0)
       {
         N = list.size() / 40;
         N++;
       } else {
         N = list.size() / 40;
       }
 
       int pageid = req.getP5();
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1299);
         act.setP1(type);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         tab.list.add(gpibean);
       }
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("暂时没有装备销售");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
 
         RequestProcess.sendMsgBox(rps, "暂时没有此类装备出售.");
       }
       else
       {
         int pAGE_COUNT = 40;
         int start = pAGE_COUNT * pageid;
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           Arming_Bean bean = (Arming_Bean)list.get(i);
 
           String ss = "";
           if (bean.getBase_id() == 1)
             ss = "力量型";
           else if (bean.getBase_id() == 2)
             ss = "气血型";
           else if (bean.getBase_id() == 3)
             ss = "法力型";
           else if (bean.getBase_id() == 4)
             ss = "敏捷型";
           else if (bean.getBase_id() == 5) {
             ss = "平衡型";
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(bean.getName() + "(" + bean.getPrice() + "两)(" + ss + ")");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1297);
           act.setP1(bean.getId());
           act.setP2(type);
           act.setP3(req.getAct_id());
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("项链");
       tab.setAct_id(1299);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("护腕");
       tab.setAct_id(1299);
       tab.setP1(5);
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("战靴");
       tab.setAct_id(1299);
       tab.setP1(6);
       tablist.add(tab);
     } else if (type == 4) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("头盔");
       tab.setAct_id(1299);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("武器");
       tab.setAct_id(1299);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("铠甲");
       tab.setAct_id(1299);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(2);
       tab.setPage_style(9);
       tab.setTitle("项链");
       list = ArmingShopLogic.getShopArmingList(type, site.getId());
 
       int N = 0;
       if (list.size() % 40 > 0)
       {
         N = list.size() / 40;
         N++;
       } else {
         N = list.size() / 40;
       }
 
       int pageid = req.getP5();
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1299);
         act.setP1(type);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         tab.list.add(gpibean);
       }
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("暂时没有装备销售");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
 
         RequestProcess.sendMsgBox(rps, "暂时没有此类装备出售.");
       }
       else
       {
         int pAGE_COUNT = 40;
         int start = pAGE_COUNT * pageid;
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           Arming_Bean bean = (Arming_Bean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(bean.getName() + "(" + bean.getPrice() + "两)");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1297);
           act.setP1(bean.getId());
           act.setP2(type);
           act.setP3(req.getAct_id());
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("护腕");
       tab.setAct_id(1299);
       tab.setP1(5);
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("战靴");
       tab.setAct_id(1299);
       tab.setP1(6);
       tablist.add(tab);
     } else if (type == 5) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("头盔");
       tab.setAct_id(1299);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("武器");
       tab.setAct_id(1299);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("铠甲");
       tab.setAct_id(1299);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("项链");
       tab.setAct_id(1299);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(2);
       tab.setPage_style(9);
       tab.setTitle("护腕");
       list = ArmingShopLogic.getShopArmingList(type, site.getId());
 
       int N = 0;
       if (list.size() % 40 > 0)
       {
         N = list.size() / 40;
         N++;
       } else {
         N = list.size() / 40;
       }
 
       int pageid = req.getP5();
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1299);
         act.setP1(type);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         tab.list.add(gpibean);
       }
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("暂时没有装备销售");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
 
         RequestProcess.sendMsgBox(rps, "暂时没有此类装备出售.");
       }
       else
       {
         int pAGE_COUNT = 40;
         int start = pAGE_COUNT * pageid;
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           Arming_Bean bean = (Arming_Bean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(bean.getName() + "(" + bean.getPrice() + "两)");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1297);
           act.setP1(bean.getId());
           act.setP2(type);
           act.setP3(req.getAct_id());
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("战靴");
       tab.setAct_id(1299);
       tab.setP1(6);
       tablist.add(tab);
     } else if (type == 6) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("头盔");
       tab.setAct_id(1299);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("武器");
       tab.setAct_id(1299);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("铠甲");
       tab.setAct_id(1299);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("项链");
       tab.setAct_id(1299);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("护腕");
       tab.setAct_id(1299);
       tab.setP1(5);
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(2);
       tab.setPage_style(9);
       tab.setTitle("战靴");
       list = ArmingShopLogic.getShopArmingList(type, site.getId());
 
       int N = 0;
       if (list.size() % 40 > 0)
       {
         N = list.size() / 40;
         N++;
       } else {
         N = list.size() / 40;
       }
 
       int pageid = req.getP5();
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1299);
         act.setP1(type);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         tab.list.add(gpibean);
       }
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("暂时没有装备销售");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
 
         RequestProcess.sendMsgBox(rps, "暂时没有此类装备出售.");
       }
       else
       {
         int pAGE_COUNT = 40;
         int start = pAGE_COUNT * pageid;
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           Arming_Bean bean = (Arming_Bean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(bean.getName() + "(" + bean.getPrice() + "两)");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1297);
           act.setP1(bean.getId());
           act.setP2(type);
           act.setP3(req.getAct_id());
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> article_add_to_stall(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int pageid = req.getP5();
     int type = req.getP2();
     String str = "";
     if ((type < 1) || (type > 5)) {
       type = 1;
     }
     int pos = req.getP1();
     int start;
     if (type == 1) {
       ArrayList<MyGoodsBean> list = new ArrayList();
       str = "您暂时没有物品";
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(5);
       tab.setPage_style(3);
       tab.setTitle("药品");
       list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 1);
       ArrayList nlist = new ArrayList();
       for (MyGoodsBean bean : list) {
         if (bean.getPresent() == 0) {
           nlist.add(bean);
         }
       }
       list = new ArrayList(nlist);
       int N = 0;
       if (list.size() % 25 > 0)
       {
         N = list.size() / 25;
         N++;
       } else {
         N = list.size() / 25;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean.setP5(pageid + 1);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1316);
         act.setP1(pos);
         act.setP2(type);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 25;
       start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(str);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       else
       {
         for (int i = start; 
           (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           MyGoodsBean bean = (MyGoodsBean)list.get(i);
           if (bean.getPresent() == 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
 
             if (bean.getType() == 1)
               gpibean2.setType(12);
             else if (bean.getType() == 2)
               gpibean2.setType(22);
             else {
               gpibean2.setType(10);
             }
 
             gpibean2.setContent(bean.getName());
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
 
             gpibean2 = new GLN_Page_Item_Bean();
             gpibean2.setType(10);
             gpibean2.setContent("(" + bean.getNum() + "个)");
             gpibean2.setIs_NewLine(0);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("添加");
             act.setAct_id(1325);
             act.setP1(bean.getId());
             act.setP2(pos);
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(1312);
             act.setP1(bean.getId());
             act.setP2(pos);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
 
             gpibean.setSrc_id(bean.getPic() + 200000);
             gpibean.setRoletype(0);
             gpibean.setName(bean.getName());
             gpibean.setDescr(bean.getDescr());
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
 
         }
 
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("装备");
       tab.setAct_id(1316);
       tab.setP1(pos);
       tab.setP2(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("矿石");
       tab.setAct_id(1316);
       tab.setP1(pos);
       tab.setP2(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("杂物");
       tab.setAct_id(1316);
       tab.setP1(pos);
       tab.setP2(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠");
       tab.setAct_id(1316);
       tab.setP1(pos);
       tab.setP2(5);
       tablist.add(tab);
     }
     else
     {
       int N;
       if (type == 2) {
         ArrayList<Arming_Bean> list = new ArrayList();
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("药品");
         tab.setAct_id(1316);
         tab.setP1(pos);
         tab.setP2(1);
         tablist.add(tab);
 
         str = "您暂时没有装备";
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(5);
         tab.setPage_style(2);
         tab.setTitle("装备");
         list = ArmingLogic.getInnUserArmingList(ses.getRoleid());
 
         ArrayList lockList = LockDAO.getArmingDAO(ses.getRoleid());
 
         ArrayList nlist = new ArrayList();
         for (Arming_Bean bean : list) {
           if ((bean.getBd_arming() == 0) && (bean.getIs_lock() == 0) && (!lockList.contains(Integer.valueOf(bean.getId())))) {
             nlist.add(bean);
           }
         }
         list = new ArrayList(nlist);
 
         N = 0;
         if (list.size() % 25 > 0)
         {
           N = list.size() / 25;
           N++;
         } else {
           N = list.size() / 25;
         }
 
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(1316);
           act.setP1(pos);
           act.setP2(type);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
         int pAGE_COUNT = 25;
          start = pAGE_COUNT * pageid;
 
         if ((list == null) || (list.size() == 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(str);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
         else
         {
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             Arming_Bean bean = (Arming_Bean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(bean.getName() + "(" + bean.getLevel() + "级)");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("添加");
             act.setAct_id(1326);
             act.setP1(bean.getId());
             act.setP2(pos);
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(1313);
             act.setP2(pos);
             act.setP1(bean.getId());
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             int pic = 0;
             try {
               pic = Integer.valueOf(bean.getPic()).intValue();
             } catch (Exception e) {
               pic = 0;
             }
             gpibean.setShow(1);
             gpibean.setSrc_id(pic + 300000);
             gpibean.setRoletype(0);
             gpibean.setName(bean.getName());
             gpibean.setDescr(bean.getDesc());
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
 
         }
 
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("矿石");
         tab.setAct_id(1316);
         tab.setP1(pos);
         tab.setP2(3);
         tablist.add(tab);
 
         type = 4;
         tab = new GLN_TAB();
         tab.setPage_id(4);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("杂物");
         tab.setAct_id(1316);
         tab.setP1(pos);
         tab.setP2(4);
         tablist.add(tab);
 
         type = 5;
         tab = new GLN_TAB();
         tab.setPage_id(5);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("仙宠");
         tab.setAct_id(1316);
         tab.setP1(pos);
         tab.setP2(5);
         tablist.add(tab);
       } else if (type == 3) {
         ArrayList<MyGoodsBean> list = new ArrayList();
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("药品");
         tab.setAct_id(1316);
         tab.setP1(pos);
         tab.setP2(1);
         tablist.add(tab);
 
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("装备");
         tab.setAct_id(1316);
         tab.setP1(pos);
         tab.setP2(2);
         tablist.add(tab);
 
         str = "您暂时没有矿石";
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(5);
         tab.setPage_style(2);
         tab.setTitle("矿石");
         list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 5);
 
         ArrayList<MyGoodsBean> nlist = new ArrayList();
         for (MyGoodsBean bean : list) {
           if (bean.getPresent() == 0) {
             nlist.add(bean);
           }
         }
         list = new ArrayList(nlist);
 
         ArrayList list_Stone = ArmingLogic.getUserStoneList(ses.getRoleid());
 
         ArrayList lockList = LockDAO.getStoneDAO(ses.getRoleid());
 
          N = 0;
         if ((list.size() + list_Stone.size() - lockList.size()) % 25 > 0)
         {
           N = (list.size() + list_Stone.size() - lockList.size()) / 25;
           N++;
         } else {
           N = (list.size() + list_Stone.size() - lockList.size()) / 25;
         }
 
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean.setP5(pageid + 1);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(1316);
           act.setP1(pos);
           act.setP2(type);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
         int pAGE_COUNT = 25;
          start = pAGE_COUNT * pageid;
         int i = start;
         if ((list.size() == 0) && (list_Stone.size() == 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(str);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
         else
         {
           do
           {
             MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(bean.getName());
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
 
             gpibean2 = new GLN_Page_Item_Bean();
             gpibean2.setType(10);
             gpibean2.setContent("(" + bean.getNum() + "个)");
             gpibean2.setIs_NewLine(0);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("添加");
             act.setAct_id(1325);
             act.setP1(bean.getId());
             act.setP2(pos);
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(1312);
             act.setP1(bean.getId());
             act.setP2(pos);
             act.setP3(2);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(bean.getPic() + 200000);
             gpibean.setRoletype(0);
             gpibean.setName(bean.getName());
             gpibean.setDescr(bean.getDescr());
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
 
             i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
 
           for (; (i < start + pAGE_COUNT) && (i < list_Stone.size() + list.size()); i++)
           {
             StoneBean bean = (StoneBean)list_Stone.get(i - list.size());
 
             if (!lockList.contains(Integer.valueOf(bean.getId())))
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
               gpibean2.setType(10);
               gpibean2.setContent(bean.getLevel() + "级" + bean.getName() + "(" + StoneBean.XG_TYPE_NAME[bean.getK_type()] + bean.getK_Val() + ")");
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("添加");
               act.setAct_id(1327);
               act.setP1(bean.getId());
               act.setP2(pos);
               gpibean.button.add(act);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("详细");
               act.setAct_id(1314);
               act.setP1(bean.getId());
               act.setP2(pos);
               gpibean.button.add(act);
 
               gpibean.setShow(1);
               gpibean.setSrc_id(bean.getType() + 201000);
               gpibean.setRoletype(0);
               gpibean.setName(bean.getName());
               gpibean.setDescr(" ");
               gpibean.setR(250);
               gpibean.setG(180);
               gpibean.setB(0);
 
               tab.list.add(gpibean);
             }
           }
 
         }
 
         tablist.add(tab);
 
         type = 4;
         tab = new GLN_TAB();
         tab.setPage_id(4);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("杂物");
         tab.setAct_id(1316);
         tab.setP1(pos);
         tab.setP2(4);
         tablist.add(tab);
 
         type = 5;
         tab = new GLN_TAB();
         tab.setPage_id(5);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("仙宠");
         tab.setAct_id(1316);
         tab.setP1(pos);
         tab.setP2(5);
         tablist.add(tab);
       } else if (type == 4) {
         ArrayList list = new ArrayList();
         str = "您暂时没有物品";
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("药品");
         tab.setAct_id(1316);
         tab.setP1(pos);
         tab.setP2(1);
         tablist.add(tab);
 
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("装备");
         tab.setAct_id(1316);
         tab.setP1(pos);
         tab.setP2(2);
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("矿石");
         tab.setAct_id(1316);
         tab.setP1(pos);
         tab.setP2(3);
         tablist.add(tab);
 
         type = 4;
         tab = new GLN_TAB();
         tab.setPage_id(4);
         tab.setPage_type(5);
         tab.setPage_style(3);
         tab.setTitle("杂物");
 
         list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 4);
 
          N = 0;
         if (list.size() % 25 > 0)
         {
           N = list.size() / 25;
           N++;
         } else {
           N = list.size() / 25;
         }
 
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean.setP5(pageid + 1);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(1316);
           act.setP1(pos);
           act.setP2(type);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
         int pAGE_COUNT = 25;
          start = pAGE_COUNT * pageid;
 
         if (list.size() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(str);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
         else
         {
           int i = start;
           int count = 0;
           for (; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             MyGoodsBean bean = (MyGoodsBean)list.get(i);
             if (bean.getPresent() == 0)
             {
               if ((bean.getId() != 424) && (bean.getId() != 425) && (bean.getId() != 426) && (bean.getId() != 427))
               {
                 count++;
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean2 = new GLN_Page_Item_Bean();
                 itemlist = new ArrayList();
 
                 if (bean.getType() == 1)
                   gpibean2.setType(12);
                 else if (bean.getType() == 2)
                   gpibean2.setType(22);
                 else {
                   gpibean2.setType(10);
                 }
 
                 gpibean2.setContent(bean.getName());
                 gpibean2.setIs_NewLine(1);
                 itemlist.add(gpibean2);
 
                 gpibean2 = new GLN_Page_Item_Bean();
                 gpibean2.setType(10);
                 gpibean2.setContent("(" + bean.getNum() + "个)");
                 gpibean2.setIs_NewLine(0);
                 itemlist.add(gpibean2);
                 gpibean.setItem(itemlist);
 
                 act = new GLN_List_Page_Item_Bean();
                 act.setName("添加");
                 act.setAct_id(1325);
                 act.setP1(bean.getId());
                 act.setP2(pos);
                 act.setP4(2);
                 gpibean.button.add(act);
 
                 act = new GLN_List_Page_Item_Bean();
                 act.setName("详细");
                 act.setAct_id(1312);
                 act.setP1(bean.getId());
                 act.setP2(pos);
                 act.setP3(2);
                 gpibean.button.add(act);
 
                 gpibean.setShow(1);
 
                 gpibean.setSrc_id(bean.getPic() + 200000);
                 gpibean.setRoletype(0);
                 gpibean.setName(bean.getName());
                 gpibean.setDescr(bean.getDescr());
                 gpibean.setR(250);
                 gpibean.setG(180);
                 gpibean.setB(0);
 
                 tab.list.add(gpibean);
               }
 
             }
 
           }
 
           if (count == 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(str);
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(0);
             gpibean.setRoletype(0);
             gpibean.setName(" ");
             gpibean.setDescr(" ");
             gpibean.setR(0);
             gpibean.setG(0);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
         }
 
         tablist.add(tab);
 
         type = 5;
         tab = new GLN_TAB();
         tab.setPage_id(5);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("仙宠");
         tab.setAct_id(1316);
         tab.setP1(pos);
         tab.setP2(5);
         tablist.add(tab);
       }
       else if (type == 5) {
         ArrayList list = new ArrayList();
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("药品");
         tab.setAct_id(1316);
         tab.setP1(pos);
         tab.setP2(1);
         tablist.add(tab);
 
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("装备");
         tab.setAct_id(1316);
         tab.setP1(pos);
         tab.setP2(2);
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("矿石");
         tab.setAct_id(1316);
         tab.setP1(pos);
         tab.setP2(3);
         tablist.add(tab);
 
         type = 4;
         tab = new GLN_TAB();
         tab.setPage_id(4);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("杂物");
         tab.setAct_id(1316);
         tab.setP1(pos);
         tab.setP2(4);
         tablist.add(tab);
 
         str = "您暂时没有仙宠";
         type = 5;
         tab = new GLN_TAB();
         tab.setPage_id(5);
         tab.setPage_type(5);
         tab.setPage_style(2);
         tab.setTitle("仙宠");
         list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
         ArrayList lockList = LockDAO.getCortegesDAO(ses.getRoleid());
          N = 0;
         if (list.size() % 25 > 0)
         {
           N = list.size() / 25;
           N++;
         } else {
           N = list.size() / 25;
         }
 
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean.setP5(pageid + 1);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(1316);
           act.setP1(pos);
           act.setP2(type);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
         int pAGE_COUNT = 25;
          start = pAGE_COUNT * pageid;
 
         if (list.size() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(str);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
           tab.list.add(gpibean);
         }
         else
         {
           int count = 0;
           for (int i = 0; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             CortegeBean bean = (CortegeBean)list.get(i);
             if ((bean.getPos() == 0) && 
               (!lockList.contains(Integer.valueOf(bean.getId()))))
             {
               count++;
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
               gpibean2.setType(10);
               gpibean2.setContent("(" + bean.getLvl() + "级)" + bean.getName());
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("添加");
               act.setAct_id(1328);
               act.setP1(bean.getId());
               act.setP2(pos);
               gpibean.button.add(act);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("详细");
               act.setAct_id(1310);
               act.setP1(bean.getId());
               act.setP2(pos);
               act.setP3(2);
               gpibean.button.add(act);
 
               gpibean.setShow(1);
               int ap = Formulary.calcNpcMaxAp(bean.getId(), bean.getLvl(), bean.getAp_p(), bean.getCzl(), bean.getAp_ini());
               int sp = Formulary.calcNpcMaxSp(bean.getId(), bean.getCzl(), bean.getSp_p(), bean.getSp_ini());
               int df = Formulary.calcNpcDf(bean.getHp_p(), bean.getLvl());
 
               gpibean.setSrc_id(bean.getResourceid() + 2200000);
               gpibean.setRoletype(bean.getRoletype());
               gpibean.setName(bean.getName());
               gpibean.setDescr(" 血:" + bean.getHp() + "\n\r 法:" + bean.getMp() + "\n\r 攻:" + ap + "\n\r 防:" + df + "\n\r 速:" + sp);
               gpibean.setR(250);
               gpibean.setG(180);
               gpibean.setB(0);
 
               tab.list.add(gpibean);
             }
           }
 
           if (count == 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(str);
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(0);
             gpibean.setRoletype(0);
             gpibean.setName(" ");
             gpibean.setDescr(" ");
             gpibean.setR(0);
             gpibean.setG(0);
             gpibean.setB(0);
             tab.list.add(gpibean);
           }
         }
 
         tablist.add(tab);
       }
 
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> inn_tab(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int type = req.getP4();
     int lockid = req.getP1();
     int msg = req.getP2();
 
     boolean flag = true;
 
     if ((type < 1) || (type > 3))
       type = 1;
     int pageid;
     if (type == 1)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(1);
       tab.setPage_style(9);
       tab.setTitle("仙宠锁");
       tab.setP4(1);
 
       SiteBean site = User.getUserCurSite(ses.getSid());
 
       ArrayList li = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
       ArrayList l = LockLogic.getCortegeList(ses.getRoleid());
       if (msg == 1) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "密码错误");
       } else if (msg == 2) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "解锁成功");
       }
       if (lockid != 0) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的仙宠已经上锁，需解锁以后才可执行此操作");
       }
 
       if (li.size() > 0)
       {
         int N = 0;
         if (li.size() % 80 > 0) {
           N = li.size() / 80;
           N++;
         } else {
           N = li.size() / 80;
         }
 
         pageid = req.getP5();
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("更多");
           gpibean.setAct_id(1191);
           gpibean.setP1(lockid);
           gpibean.setP2(msg);
           gpibean.setP5(pageid + 1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
 
         int pAGE_COUNT = 80;
         int start = pAGE_COUNT * pageid;
 
         int i = start;
         do { CortegeBean bean = (CortegeBean)li.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + bean.getLvl() + "级)" + 
             bean.getName());
           gpibean.setAct_id(1009);
           gpibean.setP1(bean.getId());
           gpibean.setP4(1264);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("     ");
           gpibean.setIs_NewLine(2);
           tab.list.add(gpibean);
           int cid = bean.getId();
 
           if (LockLogic.isExist(cid, l))
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("解锁");
             gpibean.setAct_id(1442);
             gpibean.setP2(cid);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("上锁");
             gpibean.setAct_id(1443);
             gpibean.setP2(cid);
             gpibean.setP5(1);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < li.size());
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "你没有仙宠随行");
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("装备锁");
       tab.setAct_id(1421);
       tab.setP4(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("宝石锁");
       tab.setAct_id(1421);
       tab.setP4(3);
       tablist.add(tab);
     }
     else if (type == 2)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠锁");
       tab.setAct_id(1421);
       tab.setP4(1);
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(1);
       tab.setPage_style(9);
       tab.setTitle("装备锁");
 
       SiteBean site = User.getUserCurSite(ses.getSid());
 
       ArrayList<Arming_Bean> li = ArmingLogic.getInnUserArmingList(ses
         .getRoleid());
       if (li.size() > 0) {
         ArrayList nlist = new ArrayList();
         for (Arming_Bean bean : li) {
           if ((bean.getIs_lock() == 0) && (bean.getBd_arming() == 0)) {
             nlist.add(bean);
           }
         }
         li = new ArrayList(nlist);
         ArrayList l = LockLogic.getArming(ses.getRoleid());
 
         int N = 0;
         if (li.size() % 80 > 0) {
           N = li.size() / 80;
           N++;
         } else {
           N = li.size() / 80;
         }
 
          pageid = req.getP5();
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("更多");
           gpibean.setAct_id(1419);
           gpibean.setP1(lockid);
           gpibean.setP2(msg);
           gpibean.setP5(pageid + 1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
 
         int pAGE_COUNT = 80;
         int start = pAGE_COUNT * pageid;
         if (msg == 1) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "密码错误");
         } else if (msg == 2) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "解锁成功");
         }
         if (lockid != 0) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的装备已经上锁，需解锁以后才可执行此操作");
         }
         int i = start;
         do { Arming_Bean bean = (Arming_Bean)li.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(1062);
           gpibean.setP3(bean.getId());
           gpibean.setP4(2);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + bean.getLevel() + "级)");
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("     ");
           gpibean.setIs_NewLine(2);
           tab.list.add(gpibean);
 
           int aid = bean.getId();
 
           if (LockLogic.isExist(aid, l))
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("解锁");
             gpibean.setAct_id(1442);
             gpibean.setP1(aid);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("上锁");
             gpibean.setAct_id(1443);
             gpibean.setP1(aid);
             gpibean.setP5(2);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < li.size());
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "你没有装备可以上锁");
       }
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("宝石锁");
       tab.setAct_id(1421);
       tab.setP4(3);
       tablist.add(tab);
     }
     else if (type == 3) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠锁");
       tab.setAct_id(1421);
       tab.setP4(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("装备锁");
       tab.setAct_id(1421);
       tab.setP4(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(1);
       tab.setPage_style(9);
       tab.setTitle("宝石锁");
 
       SiteBean site = User.getUserCurSite(ses.getSid());
 
       ArrayList li = ArmingLogic.getUserStoneList(ses
         .getRoleid());
       ArrayList l = LockLogic.getStone(ses.getRoleid());
 
       int N = 0;
       if (li.size() % 100 > 0) {
         N = li.size() / 100;
         N++;
       } else {
         N = li.size() / 100;
       }
 
        pageid = req.getP5();
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("更多");
         gpibean.setAct_id(1189);
         gpibean.setP1(lockid);
         gpibean.setP2(msg);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       int pAGE_COUNT = 100;
       int start = pAGE_COUNT * pageid;
       if (msg == 1) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "密码错误");
       } else if (msg == 2) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "解锁成功");
         req.setP1(0);
         req.setP2(0);
         req.setP5(0);
         RequestInn.send_inn_stone_lock(req, rps, ses);
       }
       if (lockid != 0) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的宝石已经上锁，需解锁以后才可执行此操作");
       }
       if (li.size() > 0) {
         int i = start;
         do { StoneBean bean = (StoneBean)li.get(i);
           String tmpS = String.valueOf(bean.getK_Val());
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getLevel() + "级" + bean.getName() + 
             "(" + StoneBean.XG_TYPE_NAME[bean.getK_type()] + tmpS + 
             ")");
           gpibean.setAct_id(1064);
           gpibean.setP1(bean.getId());
           gpibean.setP2(4);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("     ");
           gpibean.setIs_NewLine(2);
           tab.list.add(gpibean);
 
           int bid = bean.getId();
 
           if (LockLogic.isExist(bid, l))
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(57);
             gpibean.setContent("解锁");
             gpibean.setAct_id(1442);
             gpibean.setP3(bid);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(57);
             gpibean.setContent("上锁");
             gpibean.setAct_id(1443);
             gpibean.setP3(bid);
             gpibean.setP5(3);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < li.size());
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "你没有宝石可以上锁");
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> stall_tab(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int pageid = 0;
     int type = req.getP4();
     if ((type < 1) || (type > 3)) {
       type = 2;
     }
     String str = "";
 
     ArrayList list = new ArrayList();
     VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
    
     if (type == 1) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(1);
       tab.setPage_style(9);
       tab.setTitle("我的摊位");
 
       int act1 = req.getP1();
 
       int pos = req.getP3();
 
       int money = 0;
       try {
         money = Integer.parseInt(req.getP_str1());
       }
       catch (Exception localException)
       {
       }
 
       StallBean myStall = Stall_Logic.getStallBy_RoleID(ses.getRoleid());
       int r = 0;
       if (myStall != null)
       {
         switch (act1)
         {
         case 1:
           int spcc = 0;
           for (int i = 0; i < myStall.getThings().length; i++)
           {
             if (myStall.getThings()[i] != null) spcc++;
           }
 
           if (spcc > 0)
           {
             if (money > 0)
             {
               r = Stall_Logic.do_chutan_dabao(ses.getRoleid(), money);
             }
             else
             {
               boolean hasError = false;
               boolean hasError2 = false;
               for (int i = 0; i < 5; i++)
               {
                 if ((i >= 0) && (i < myStall.getThings().length))
                 {
                   StallThingBean stb = myStall.getThings()[i];
                   if (stb != null)
                   {
                     if (stb.getMoney() > 1) {
                       hasError2 = true;
 
                       break;
                     }
                     if (stb.getSingleMoney() < 1)
                     {
                       hasError = true;
                       break;
                     }
 
                   }
 
                 }
 
               }
 
               if (hasError)
               {
                 r = -7;
               } else if (hasError2) {
                 r = -8;
               }
               else if ((!hasError) && (!hasError2))
               {
                 r = Stall_Logic.do_chutan(ses.getRoleid());
               }
 
             }
 
             if (r == 1) {
               req.setP1(0);
               req.setP2(0);
               req.setP3(0);
               req.setP4(2);
               req.setP5(0);
               RequestStall.send_stall_index(req, rps, ses);
               return null;
             }
 
             myStall = Stall_Logic.getStallBy_RoleID(ses.getRoleid());
           }
           else
           {
             r = -6;
           }
 
           break;
         case 3:
           r = Stall_Logic.del_stall_things(pos, ses);
         case 2:
         default:
           break;
         }
         
       }
       else if ((User.getLvl(ses.getSid()) >= 20) && (vip.getLevel()>=3))
       {
         myStall = Stall_Logic.CreatNewStall(ses.getRoleid(), User.getRoleName(ses.getSid()) + "的摊位");
       }
       else if (User.getLvl(ses.getSid()) < 20) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您还没有达到20级，无法铺设摊位");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       } else if (vip.getLevel()<3) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("只有VIP3的20级以上玩家才可以摆摊出售商品");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       if (myStall != null)
       {
         switch (act1)
         {
         case 1:
           if (r == 1)
           {
             RequestProcess.sendMsgBox(rps, "成功出摊,如有人购买系统将自动帮您完成交易.");
             req.setP1(0);
             req.setP2(0);
             req.setP3(0);
             req.setP4(0);
             req.setP_str1("");
             Stall_Logic.clearUserStall(ses.getRoleid());
             myStall = Stall_Logic.getStallBy_RoleID(ses.getRoleid());
           }
           else if (r == -8) {
             RequestProcess.sendMsgBox(rps, "您的摊位有总价计算的商品，请撤下按单价出摊");
           }
           else if (r == -6)
           {
             RequestProcess.sendMsgBox(rps, "您还没有选择出售的商品");
           }
           else if (r == -7)
           {
             RequestProcess.sendMsgBox(rps, "单独出售商品价格不能小于1");
           }
           else if (r == -9)
           {
             RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
           }
 
           break;
         case 3:
           if (r == 1)
           {
             RequestProcess.sendMsgBox(rps, "商品删除成功");
             Stall_Logic.clearUserStall(ses.getRoleid());
             myStall = Stall_Logic.getStallBy_RoleID(ses.getRoleid());
           }
           else if (r == -5)
           {
             RequestProcess.sendMsgBox(rps, "您的负重不足,请清理身上物品后再撤销此商品.");
           }
           else if (r == -9)
           {
             RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
           }
           break;
         case 2:
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("摊位名称:" + myStall.getName());
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("改名");
         gpibean.setAct_id(1315);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         if (myStall.getState() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("(未出摊)");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
         else if (myStall.getType() == 2)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("打包价:" + myStall.getMoney() + "两");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
 
         for (int i = 0; i < myStall.getThings().length; i++)
         {
           StallThingBean stb = myStall.getThings()[i];
           if (stb == null)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("[空]");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("选择");
             gpibean.setAct_id(1316);
             gpibean.setP1(i);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
           else if (myStall.getType() == 1)
           {
             if (stb.getType() == 3)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("[" + stb.getThing_name() + "." + stb.getSingleMoney() + "两]");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("改价");
               gpibean.setAct_id(1317);
               gpibean.setP1(3);
               gpibean.setP2(i);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("删除");
               gpibean.setAct_id(1264);
               gpibean.setP1(3);
               gpibean.setP3(i);
               gpibean.setP4(type);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
             else
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("[" + stb.getThing_name() + "(" + stb.getCount() + ")单价:" + stb.getSingleMoney() + "两]");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("改价");
               gpibean.setAct_id(1317);
               gpibean.setP2(i);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("删除");
               gpibean.setAct_id(1264);
               gpibean.setP1(3);
               gpibean.setP3(i);
               gpibean.setP4(type);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
 
           }
           else if (myStall.getType() == 2)
           {
             if (stb.getType() == 3)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("[" + stb.getThing_name() + "]");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("删除");
               gpibean.setAct_id(1264);
               gpibean.setP1(3);
               gpibean.setP3(i);
               gpibean.setP4(type);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
             else
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("[" + stb.getThing_name() + "(" + stb.getCount() + ")]");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("删除");
               gpibean.setAct_id(1264);
               gpibean.setP1(3);
               gpibean.setP3(i);
               gpibean.setP4(type);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           }
 
         }
 
         if (myStall.getState() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("打包价格:");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(35);
           gpibean.setContent(String.valueOf(myStall.getMoney()));
           gpibean.setP1(8);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(如果输入打包价格,此摊位的商品将不可单独出售,仅能已打包价格全部出售)");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("确定出摊");
           gpibean.setAct_id(1264);
           gpibean.setP1(1);
           gpibean.setP4(1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("撤销摊位");
           gpibean.setAct_id(1307);
           gpibean.setP1(1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("销售记录");
           gpibean.setAct_id(1308);
           gpibean.setP1(ses.getRoleid());
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("全部摊位");
       tab.setAct_id(1264);
       tab.setP4(2);
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("我的收藏");
       tab.setAct_id(1264);
       tab.setP4(3);
 
       tablist.add(tab);
     }
     else
     {
       int start;
       if (type == 2) {
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("我的摊位");
         tab.setAct_id(1264);
         tab.setP4(1);
 
         tablist.add(tab);
 
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(1);
         tab.setPage_style(2);
         tab.setTitle("全部摊位");
 
         int otype = req.getP1();
 
         if ((otype < 0) || (otype > 7))
         {
           otype = 0;
         }
 
         int style = req.getP2();
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("跳蚤市场:");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("自搜索");
         gpibean.setAct_id(1305);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         if (otype != 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("价格排序:");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           switch (style) {
           case 0:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("由高到低");
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("由低到高");
             gpibean.setAct_id(1264);
             gpibean.setP4(2);
             gpibean.setP2(1);
             gpibean.setP1(otype);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
 
             break;
           case 1:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("由高到低");
             gpibean.setAct_id(1264);
             gpibean.setP4(2);
             gpibean.setP2(0);
             gpibean.setP1(otype);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("由低到高");
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
 
             break;
           }
 
         }
 
         switch (otype)
         {
         case 0:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("药");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("丹");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(2);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("宠");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(3);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("装");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(4);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("矿");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(5);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("宝");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(6);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("杂");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(7);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           break;
         case 1:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("药");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("丹");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(2);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("宠");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(3);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("装");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(4);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("矿");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(5);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("宝");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(6);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("杂");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(7);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           break;
         case 2:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("药");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("丹");
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("宠");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(3);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("装");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(4);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("矿");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(5);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("宝");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(6);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("杂");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(7);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           break;
         case 3:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("药");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("丹");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(2);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("宠");
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("装");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(4);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("矿");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(5);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("宝");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(6);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("杂");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(7);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           break;
         case 4:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("药");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("丹");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(2);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("宠");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(3);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("装");
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("矿");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(5);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("宝");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(6);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("杂");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(7);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           break;
         case 5:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("药");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("丹");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(2);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("宠");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(3);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("装");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(4);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("矿");
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("宝");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(6);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("杂");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(7);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           break;
         case 6:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("药");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("丹");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(2);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("宠");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(3);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("装");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(4);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("矿");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(5);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("宝");
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("杂");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(7);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           break;
         case 7:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("药");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("丹");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(2);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("宠");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(3);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("装");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(4);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("矿");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(5);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("宝");
           gpibean.setAct_id(1264);
           gpibean.setP4(2);
           gpibean.setP1(6);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("杂");
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
         }
 
         ArrayList list1 = Stall_Logic.getStallList(otype, style);
         if ((list1 == null) || (list1.size() == 0))
         {
           if (otype == 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("暂时没有人铺设摊位");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("暂时没有物品出售");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
         }
         else
         {
           int N = 0;
           if (list1.size() % 50 > 0)
           {
             N = list1.size() / 50;
             N++;
           }
           else
           {
             N = list1.size() / 50;
           }
 
           pageid = req.getP5();
           if (pageid >= N)
           {
             pageid = 0;
           }
           if (N > 1)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1264);
             gpibean.setP1(otype);
             gpibean.setP2(style);
             gpibean.setP4(2);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 50;
           start = pAGE_COUNT * pageid;
 
           for (int i = start; (i < start + pAGE_COUNT) && (i < list1.size()); i++)
           {
             StallBean bean = (StallBean)list1.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(i + 1 + ".");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             String effect = "";
             if (otype == 6)
             {
               StoneBean stone = ArmingLogic.getStoneBeanByID(bean.getThing_id());
               String tmpS = String.valueOf(stone.getK_Val());
               effect = "(" + StoneBean.XG_TYPE_NAME[stone.getK_type()] + tmpS + ")";
               if (bean.getType() == 2)
               {
                 gpibean.setContent(bean.getName() + effect + ".包");
               }
               else
               {
                 gpibean.setContent(bean.getName() + effect);
               }
             } else if (otype == 3) {
               int ctype = CortegeLogic.getCortegeByID(bean.getThing_id()).getRoletype();
               UserSkill skill = null;
               try {
                 skill = (UserSkill)SkillLogic.getCortegeAllSkill(bean.getThing_id()).get(0);
               }
               catch (Exception localException1)
               {
               }
 
               if (skill != null)
                 effect = effect + skill.getGrade() + skill.getName().substring(0, 2);
               else {
                 effect = effect + "无技";
               }
               if (bean.getType() == 2)
               {
                 gpibean.setContent(bean.getName() + effect + ".包");
               }
               else
               {
                 gpibean.setContent(bean.getName() + effect);
               }
             } else if (otype == 0) {
               if (bean.getType() == 2)
               {
                 gpibean.setContent(bean.getName() + effect + ".包");
               }
               else
               {
                 gpibean.setContent(bean.getName() + effect);
               }
             }
             else if (bean.getType() == 2)
             {
               gpibean.setContent(bean.getName() + bean.getPv() + "个" + effect + ".包");
             }
             else
             {
               gpibean.setContent(bean.getName() + bean.getPv() + "个" + effect);
             }
 
             gpibean.setAct_id(1032);
             gpibean.setP1(bean.getRole_id());
             gpibean.setP2(2);
             gpibean.setP3(otype);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
 
             if (otype != 0)
             {
               if (bean.getSingleMoney() == 0)
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("总价:" + bean.getMoney() + "两");
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               }
               else
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("单价:" + bean.getSingleMoney() + "两");
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               }
             }
           }
           if (N > 1)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1264);
             gpibean.setP1(otype);
             gpibean.setP2(style);
             gpibean.setP4(2);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
         }
 
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(3);
         tab.setPage_style(2);
         tab.setTitle("我的收藏");
         tab.setAct_id(1264);
         tab.setP4(3);
 
         tablist.add(tab);
       } else {
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("我的摊位");
         tab.setAct_id(1264);
         tab.setP4(1);
 
         tablist.add(tab);
 
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("全部摊位");
         tab.setAct_id(1264);
         tab.setP4(2);
 
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(2);
         tab.setPage_style(2);
         tab.setTitle("我的收藏");
 
         int iCnt = 0;
         int act1 = req.getP1();
         int stall_id = req.getP2();
 
         if (1 == act1)
         {
           Stall_Logic.deleteFavoriteStall(ses.getRoleid(), stall_id);
         }
 
         List<StallBean> stall_list = Stall_Logic.getFavoriteStallList(ses.getRoleid());
         if ((stall_list == null) || (stall_list.size() == 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("您没有收藏摊位");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
           tab.list.add(gpibean);
         }
         else
         {
           for (StallBean stall : stall_list)
           {
             iCnt++;
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(iCnt + "." + stall.getName());
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("删除");
             act.setAct_id(4486);
             act.setP1(1);
             act.setP2(stall.getRole_id());
             act.setP4(3);
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("查看");
             act.setAct_id(1032);
             act.setP1(stall.getRole_id());
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
 
         }
 
         tablist.add(tab);
       }
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> school_tab(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
       GLN_TAB tab = new GLN_TAB();
       final ArrayList<GLN_TAB> tablist = new ArrayList<GLN_TAB>();
       ArrayList<GLN_Page_Item_Bean> itemlist = new ArrayList<GLN_Page_Item_Bean>();
       GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
       int type = req.getP1();
       if (type < 1 || type > 3) {
           type = 1;
       }
       final int lvl = User.getLvl(ses.getSid());
       final String str = "";
       final SiteBean site = User.getUserCurSite(ses.getSid());
       final int level = User.getLvl(ses.getSid());
       ArrayList list = new ArrayList();
       if (type == 1) {
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(2);
           tab.setPage_style(9);
           tab.setTitle("师徒信息");
           final String sid = ses.getSid();
           final int shiFuID = SchoolLogic.getUserTeacher(ses.getRoleid());
           final UserRole user = TempLogic.getUserRoleBuf(shiFuID);
           if (shiFuID != 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent("您现在的师傅是");
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               tab.list.add(gpibean);
               String typestr = "";
               if (user.getRoletype() == 1) {
                   typestr = "金刚";
               }
               else if (user.getRoletype() == 2) {
                   typestr = "妖族";
               }
               else {
                   typestr = "仙族";
               }
               String onle = "";
               boolean isonle = false;
               if (SiteLogic.getUserWhere(shiFuID) != null) {
                   onle = "在线";
                   isonle = true;
               }
               else {
                   onle = "离线";
               }
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent(String.valueOf(user.getName()) + "(" + user.getLvl() + "级" + typestr + ")" + onle);
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               act = new GLN_List_Page_Item_Bean();
               act.setName("查看");
               act.setAct_id(780);
               act.setP1(shiFuID);
               gpibean.button.add(act);
               tab.list.add(gpibean);
           }
           else if (level >= 50) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent("您现在是一位有实力的修士,可自立门户,将您的功法发扬光大!");
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               tab.list.add(gpibean);
           }
           if (level >= 20) {
               int can_td_c = SchoolLogic.getMaxSTCountByLevel(level);
               if (can_td_c < 1) {
                   can_td_c = 1;
               }
               final int TD_Count = SchoolDAO.getUserTD_Count(ses.getRoleid());
               int rtn = 0;
               if (can_td_c == 2) {
                   rtn = 30;
               }
               if (can_td_c == 3) {
                   rtn = 40;
               }
               if (can_td_c == 4) {
                   rtn = 50;
               }
               if (TD_Count > can_td_c) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   if (can_td_c < 5) {
                       gpibean2.setContent("您已经有" + can_td_c + "个徒弟了,如果您升到" + rtn + "级就可以再招1个徒弟");
                   }
                   else {
                       gpibean2.setContent("您已经有" + can_td_c + "个徒弟了,不能在收徒了");
                   }
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   tab.list.add(gpibean);
               }
               else {
                   if (TD_Count == 0) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean2 = new GLN_Page_Item_Bean();
                       itemlist = new ArrayList<GLN_Page_Item_Bean>();
                       gpibean2.setType(10);
                       gpibean2.setContent("您现在可以收徒弟啦,赶快去多招几个吧!每一个徒弟升级或者充值后您都将会得到银两奖励哦~");
                       gpibean2.setIs_NewLine(1);
                       itemlist.add(gpibean2);
                       gpibean.setItem((ArrayList)itemlist);
                       tab.list.add(gpibean);
                   }
                   else if (TD_Count < can_td_c) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean2 = new GLN_Page_Item_Bean();
                       itemlist = new ArrayList<GLN_Page_Item_Bean>();
                       gpibean2.setType(10);
                       gpibean2.setContent("您现在有" + TD_Count + "个徒弟,还可以再招" + (can_td_c - TD_Count) + "个徒弟");
                       gpibean2.setIs_NewLine(1);
                       itemlist.add(gpibean2);
                       gpibean.setItem((ArrayList)itemlist);
                       tab.list.add(gpibean);
                   }
                   else if (TD_Count == 5) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean2 = new GLN_Page_Item_Bean();
                       itemlist = new ArrayList<GLN_Page_Item_Bean>();
                       gpibean2.setType(10);
                       gpibean2.setContent("您已经有" + can_td_c + "个徒弟了,不能在收徒了");
                       gpibean2.setIs_NewLine(1);
                       itemlist.add(gpibean2);
                       gpibean.setItem((ArrayList)itemlist);
                   }
                   final ArrayList<UserRole> tudilist = (ArrayList<UserRole>)SchoolLogic.getUserList_By_T(ses.getRoleid());
                   for (final UserRole userRole : tudilist) {
                       String typestr2 = "";
                       if (userRole.getRoletype() == 1) {
                           typestr2 = "金刚";
                       }
                       else if (userRole.getRoletype() == 2) {
                           typestr2 = "妖族";
                       }
                       else {
                           typestr2 = "仙族";
                       }
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean2 = new GLN_Page_Item_Bean();
                       itemlist = new ArrayList<GLN_Page_Item_Bean>();
                       gpibean2.setType(10);
                       gpibean2.setContent(String.valueOf(userRole.getName()) + "(" + userRole.getLvl() + "级" + typestr2 + ")");
                       gpibean2.setIs_NewLine(1);
                       itemlist.add(gpibean2);
                       gpibean.setItem((ArrayList)itemlist);
                       act = new GLN_List_Page_Item_Bean();
                       act.setName("查看");
                       act.setAct_id(780);
                       act.setP1(userRole.getId());
                       act.setP2(req.getAct_id());
                       gpibean.button.add(act);
                       tab.list.add(gpibean);
                   }
                   final ArrayList<UserRole> mrlist = (ArrayList<UserRole>)SchoolLogic.getMRList_By_T(ses.getRoleid());
                   if (mrlist != null && mrlist.size() > 0) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean2 = new GLN_Page_Item_Bean();
                       itemlist = new ArrayList<GLN_Page_Item_Bean>();
                       gpibean2.setType(10);
                       gpibean2.setContent("您的门人信息");
                       gpibean2.setIs_NewLine(1);
                       itemlist.add(gpibean2);
                       gpibean.setItem((ArrayList)itemlist);
                       tab.list.add(gpibean);
                       for (int i = 0; i < 50; ++i) {
                           if (i >= mrlist.size()) {
                               break;
                           }
                           final UserRole ur = mrlist.get(i);
                           final int id = ur.getId();
                           final String name = ur.getName();
                           final int mrlvl = ur.getLvl();
                           String typestr3 = "";
                           if (ur.getRoletype() == 1) {
                               typestr3 = "金刚";
                           }
                           else if (ur.getRoletype() == 2) {
                               typestr3 = "妖族";
                           }
                           else {
                               typestr3 = "仙族";
                           }
                           gpibean = new GLN_Page_Item_Bean();
                           gpibean2 = new GLN_Page_Item_Bean();
                           itemlist = new ArrayList<GLN_Page_Item_Bean>();
                           gpibean2.setType(10);
                           gpibean2.setContent(String.valueOf(ur.getName()) + "(" + ur.getLvl() + "级" + typestr3 + ")");
                           gpibean2.setIs_NewLine(1);
                           itemlist.add(gpibean2);
                           gpibean.setItem((ArrayList)itemlist);
                           act = new GLN_List_Page_Item_Bean();
                           act.setName("查看");
                           act.setAct_id(780);
                           act.setP1(ur.getId());
                           act.setP2(req.getAct_id());
                           gpibean.button.add(act);
                           act = new GLN_List_Page_Item_Bean();
                           act.setName("贡献");
                           act.setAct_id(4303);
                           gpibean.button.add(act);
                           tab.list.add(gpibean);
                       }
                   }
                   else {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean2 = new GLN_Page_Item_Bean();
                       itemlist = new ArrayList<GLN_Page_Item_Bean>();
                       gpibean2.setType(10);
                       gpibean2.setContent("您目前没有门人,请多多照顾您的徒弟们吧");
                       gpibean2.setIs_NewLine(1);
                       itemlist.add(gpibean2);
                       gpibean.setItem((ArrayList)itemlist);
                       tab.list.add(gpibean);
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean2 = new GLN_Page_Item_Bean();
                       itemlist = new ArrayList<GLN_Page_Item_Bean>();
                       gpibean2.setType(10);
                       gpibean2.setContent("当您的徒弟升级到50级以后将自动成为门人,以后他升级您将获得奖励,奖励非常丰厚哦,不过您也要加油升级不然门人和徒弟们都要出徒啦");
                       gpibean2.setIs_NewLine(1);
                       itemlist.add(gpibean2);
                       gpibean.setItem((ArrayList)itemlist);
                       tab.list.add(gpibean);
                   }
               }
           }
           else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent("您现在还没有到20级,太低还不能收徒弟哦!");
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               tab.list.add(gpibean);
           }
           tablist.add(tab);
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("拜师学艺");
           tab.setAct_id(1334);
           tab.setP1(2);
           tablist.add(tab);
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("广招门徒");
           tab.setAct_id(1334);
           tab.setP1(3);
           tablist.add(tab);
       }
       else if (type == 2) {
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("师徒信息");
           tab.setAct_id(1334);
           tab.setP1(1);
           tablist.add(tab);
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(2);
           tab.setPage_style(9);
           tab.setTitle("拜师学艺");
           list = SchoolLogic.getBaiShiListByLevel(ses.getRoleid(), lvl, 0);
           final boolean alreadyUpgradeLvl = RoleLogic.playerAlreadyUpgradeLvl(ses.getRoleid(), 50);
           if (level < 50 && !alreadyUpgradeLvl) {
               final int shiFuID = SchoolLogic.getUserTeacher(ses.getRoleid());
               if (shiFuID > 0) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   gpibean2.setContent("您现在已经有以为师傅了，将有5%的升级经验奖励");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   tab.list.add(gpibean);
               }
               else {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   gpibean2.setContent("您现在还没有师傅赶快去拜一个师傅吧成功拜师后将有5%的升级经验奖励");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   tab.list.add(gpibean);
               }
               final BaiShiBean bean = SchoolLogic.getBaiShiByUser(ses.getRoleid(), 0);
               if (bean == null) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(18);
                   gpibean2.setContent("发拜师贴");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("发帖");
                   act.setAct_id(1348);
                   act.setP1(0);
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
               else {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(18);
                   gpibean2.setContent("我的拜师贴");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("查看");
                   act.setAct_id(1348);
                   act.setP1(0);
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
           }
           else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent("您现在是一位有实力的人士，不需要拜师");
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               tab.list.add(gpibean);
           }
           int N = 0;
           if (list.size() % 40 > 0) {
               N = list.size() / 40;
               ++N;
           }
           else {
               N = list.size() / 40;
           }
           int pageid = req.getP5();
           if (pageid >= N) {
               pageid = 0;
           }
           if (N > 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent("更多");
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               act = new GLN_List_Page_Item_Bean();
               act.setName("更多");
               act.setAct_id(1334);
               act.setP1(type);
               act.setP5(pageid + 1);
               gpibean.button.add(act);
               tab.list.add(gpibean);
           }
           final int pAGE_COUNT = 20;
           final int start = pAGE_COUNT * pageid;
           if (list.size() > 0) {
               for (int j = start; j < start + pAGE_COUNT; ++j) {
                   if (j >= list.size()) {
                       break;
                   }
                   final BaiShiBean bsb = (BaiShiBean) list.get(j);
                   String titn = (bsb.getTitleName() != null && !bsb.getTitleName().equals("")) ? bsb.getTitleName() : "";
                   if (titn.length() > 0) {
                       titn = "(" + titn + ")";
                   }
                   gpibean = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2 = new GLN_Page_Item_Bean();
                   gpibean2.setType(10);
                   gpibean2.setContent(String.valueOf(bsb.getName()) + titn + ".拜师");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setAct_id(1354);
                   act.setP1(bsb.getUserid());
                   act.setName("拜师");
                   act.setP2(0);
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
           }
           else {
               String no = "";
               no = "暂时没有适合您的拜师帖";
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent(no);
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               tab.list.add(gpibean);
           }
           tablist.add(tab);
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("广招门徒");
           tab.setAct_id(1334);
           tab.setP1(3);
           tablist.add(tab);
       }
       else if (type == 3) {
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("师徒信息");
           tab.setAct_id(1334);
           tab.setP1(1);
           tablist.add(tab);
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("拜师学艺");
           tab.setAct_id(1334);
           tab.setP1(2);
           tablist.add(tab);
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(2);
           tab.setPage_style(9);
           tab.setTitle("广招门徒");
           list = SchoolLogic.getBaiShiListByLevel(ses.getRoleid(), lvl, 1);
           if (level >= 20) {
               int can_td_c2 = SchoolLogic.getMaxSTCountByLevel(level);
               if (can_td_c2 < 1) {
                   can_td_c2 = 1;
               }
               final int TD_Count2 = SchoolDAO.getUserTD_Count(ses.getRoleid());
               int rtn2 = 0;
               if (can_td_c2 == 2) {
                   rtn2 = 30;
               }
               if (can_td_c2 == 3) {
                   rtn2 = 40;
               }
               if (can_td_c2 == 4) {
                   rtn2 = 50;
               }
               if (TD_Count2 >= can_td_c2) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   if (can_td_c2 >= 5) {
                       gpibean2.setContent("您已经有" + can_td_c2 + "个徒弟了,无法继续收徒");
                   }
                   else {
                       gpibean2.setContent("您已经有" + can_td_c2 + "个徒弟了,如果您升到" + rtn2 + "级就可以再招1个徒弟");
                   }
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   tab.list.add(gpibean);
               }
               else {
                   if (TD_Count2 == 0) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean2 = new GLN_Page_Item_Bean();
                       itemlist = new ArrayList<GLN_Page_Item_Bean>();
                       gpibean2.setType(10);
                       gpibean2.setContent("您现在可以收徒弟啦,赶快去多招几个吧!每一个徒弟升级或者充值后您都将会得到银两奖励哦~");
                       gpibean2.setIs_NewLine(1);
                       itemlist.add(gpibean2);
                       gpibean.setItem((ArrayList)itemlist);
                       tab.list.add(gpibean);
                   }
                   else if (TD_Count2 < can_td_c2) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean2 = new GLN_Page_Item_Bean();
                       itemlist = new ArrayList<GLN_Page_Item_Bean>();
                       gpibean2.setType(10);
                       gpibean2.setContent("您现在有" + TD_Count2 + "个徒弟,还可以再招" + (can_td_c2 - TD_Count2) + "个徒弟");
                       gpibean2.setIs_NewLine(1);
                       itemlist.add(gpibean2);
                       gpibean.setItem((ArrayList)itemlist);
                       tab.list.add(gpibean);
                   }
                   final BaiShiBean bean2 = SchoolLogic.getBaiShiByUser(ses.getRoleid(), 1);
                   can_td_c2 = SchoolLogic.getMaxSTCountByLevel(User.getLvl(ses.getSid()));
                   if (SchoolDAO.getUserTD_Count(ses.getRoleid()) >= can_td_c2) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean2 = new GLN_Page_Item_Bean();
                       itemlist = new ArrayList<GLN_Page_Item_Bean>();
                       gpibean2.setType(10);
                       gpibean2.setContent("您现在已经有" + can_td_c2 + "个徒弟了");
                       gpibean2.setIs_NewLine(1);
                       itemlist.add(gpibean2);
                       gpibean.setItem((ArrayList)itemlist);
                   }
                   else if (bean2 == null) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean2 = new GLN_Page_Item_Bean();
                       itemlist = new ArrayList<GLN_Page_Item_Bean>();
                       gpibean2.setType(18);
                       gpibean2.setContent("发招徒贴");
                       gpibean2.setIs_NewLine(1);
                       itemlist.add(gpibean2);
                       gpibean.setItem((ArrayList)itemlist);
                       act = new GLN_List_Page_Item_Bean();
                       act.setName("发帖");
                       act.setAct_id(1348);
                       act.setP1(1);
                       gpibean.button.add(act);
                       tab.list.add(gpibean);
                   }
                   else {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean2 = new GLN_Page_Item_Bean();
                       itemlist = new ArrayList<GLN_Page_Item_Bean>();
                       gpibean2.setType(18);
                       gpibean2.setContent("我的招徒贴");
                       gpibean2.setIs_NewLine(1);
                       itemlist.add(gpibean2);
                       gpibean.setItem((ArrayList)itemlist);
                       act = new GLN_List_Page_Item_Bean();
                       act.setName("查看");
                       act.setAct_id(1348);
                       act.setP1(1);
                       gpibean.button.add(act);
                       tab.list.add(gpibean);
                   }
               }
           }
           int N2 = 0;
           if (list.size() % 40 > 0) {
               N2 = list.size() / 40;
               ++N2;
           }
           else {
               N2 = list.size() / 40;
           }
           int pageid2 = req.getP5();
           if (pageid2 >= N2) {
               pageid2 = 0;
           }
           if (N2 > 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent("更多");
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               act = new GLN_List_Page_Item_Bean();
               act.setName("更多");
               act.setAct_id(1334);
               act.setP1(type);
               act.setP5(pageid2 + 1);
               gpibean.button.add(act);
               tab.list.add(gpibean);
           }
           final int pAGE_COUNT2 = 40;
           final int start2 = pAGE_COUNT2 * pageid2;
           if (list.size() > 0) {
               for (int k = start2; k < start2 + pAGE_COUNT2; ++k) {
                   if (k >= list.size()) {
                       break;
                   }
                   final BaiShiBean bsb2 = (BaiShiBean) list.get(k);
                   String titn2 = (bsb2.getTitleName() != null && !bsb2.getTitleName().equals("")) ? bsb2.getTitleName() : "";
                   if (titn2.length() > 0) {
                       titn2 = "(" + titn2 + ")";
                   }
                   gpibean = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2 = new GLN_Page_Item_Bean();
                   gpibean2.setType(10);
                   gpibean2.setContent(String.valueOf(bsb2.getName()) + titn2 + ".收徒");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setAct_id(1354);
                   act.setP1(bsb2.getUserid());
                   act.setName("收徒");
                   act.setP2(1);
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
           }
           else {
               String no2 = "";
               no2 = "暂时没有适合您的招徒帖";
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent(no2);
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               tab.list.add(gpibean);
           }
           tablist.add(tab);
       }
       return tablist;
   }
 
   public static ArrayList<GLN_TAB> send_gamble_game(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int page = req.getP4();
     String str = "";
     SiteBean site = User.getUserCurSite(ses.getSid());
     if ((page < 1) || (page > 4)) {
       page = 1;
     }
     ArrayList list = new ArrayList();
     if (page == 1) {
       int action = req.getP1();
       int type = req.getP2();
       int bet = 0;
       try {
         bet = Integer.parseInt(req.getP_str1().trim());
       }
       catch (Exception localException) {
       }
       page = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(1);
       tab.setPage_style(9);
       tab.setTitle("幸运宝");
 
       LoanAccBean laBean = LoanLogic.getUserLoanInfo(ses.getRoleid());
       if ((laBean != null) && (laBean.getLoan_gold() > 0))
       {
         RequestProcess.sendMsgBox(rps, "您的金砖借款尚未还清,暂时不能使用娱乐场功能.");
       }
       else
       {
         if ((action == 1) && (
           (type == 2) || (type == 4) || (type == 6) || (type == 8) || (type == 10))) {
           ses.removeAttribute("daxiao");
           MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 123);
           if (mgb != null) {
             TempLogic.userAddMoney(ses.getRoleid(), 1000, 28, 0, 0);
             RequestProcess.sendMsgBox(rps, GameLogic.buyDaxiao(ses.getRoleid(), site.getId(), type, 1000) + ",消耗了一个1000银两代金券!");
             Goods_Logic.userAddGoods(ses.getRoleid(), 123, -1, 2);
           }
           else {
             RequestProcess.sendMsgBox(rps, "您没有1000银两代金券了");
           }
         }
 
         if ((action == 2) && (
           (type == 2) || (type == 4) || (type == 6) || (type == 8) || (type == 10)))
         {
           ses.removeAttribute("daxiao");
           MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 124);
           if (mgb != null) {
             TempLogic.userAddMoney(ses.getRoleid(), 2000, 28, 0, 0);
             RequestProcess.sendMsgBox(rps, GameLogic.buyDaxiao(ses.getRoleid(), site.getId(), type, 2000) + ",消耗了一个2000银两代金券!");
             Goods_Logic.userAddGoods(ses.getRoleid(), 124, -1, 2);
           }
           else {
             RequestProcess.sendMsgBox(rps, "您没有2000银两代金券了");
           }
         }
 
         if (type > 0) {
           String daxiao = (String)ses.getAttribute("daxiao");
           if (daxiao != null) {
             RequestProcess.sendMsgBox(rps, GameLogic.buyDaxiao(ses.getRoleid(), site.getId(), type, bet));
             ses.removeAttribute("daxiao");
           }
 
         }
 
         DaxiaoBean db = GameLogic.getDaxiaoState(site.getId());
 
         if (db == null) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("本期数据正在生成中,请稍后再来!");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("上期(" + (db.getId() - 1) + ")开" + db.getPrenum1() + "," + db.getPrenum2() + "," + db.getPrenum3());
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((db.getPrenum1() == db.getPrenum2()) && (db.getPrenum2() == db.getPrenum3())) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("豹子");
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
           else if (db.getPrenum1() + db.getPrenum2() + db.getPrenum3() > 10) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("大");
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
             if ((db.getPrenum1() + db.getPrenum2() + db.getPrenum3()) % 2 == 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("单");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
             else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("双");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           }
           else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("小");
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
             if ((db.getPrenum1() + db.getPrenum2() + db.getPrenum3()) % 2 == 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("单");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
             else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("双");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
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
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("刷新");
           gpibean.setAct_id(1332);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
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
             tab.list.add(gpibean);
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
             tab.list.add(gpibean);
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
             tab.list.add(gpibean);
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
             tab.list.add(gpibean);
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
             tab.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("小(1赔2)");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if (SanGuoUtil.has_yj) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(65);
             gpibean.setContent("压金");
             gpibean.setAct_id(1336);
             gpibean.setP1(1);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(65);
           gpibean.setContent("压银");
           gpibean.setAct_id(1336);
           gpibean.setP1(2);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("大(1赔2)");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if (SanGuoUtil.has_yj) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(65);
             gpibean.setContent("压金");
             gpibean.setAct_id(1336);
             gpibean.setP1(3);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(65);
           gpibean.setContent("压银");
           gpibean.setAct_id(1336);
           gpibean.setP1(4);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("单(1赔2)");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if (SanGuoUtil.has_yj) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(65);
             gpibean.setContent("压金");
             gpibean.setAct_id(1336);
             gpibean.setP1(7);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(65);
           gpibean.setContent("压银");
           gpibean.setAct_id(1336);
           gpibean.setP1(8);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("双(1赔2)");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if (SanGuoUtil.has_yj) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(65);
             gpibean.setContent("压金");
             gpibean.setAct_id(1336);
             gpibean.setP1(9);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(65);
           gpibean.setContent("压银");
           gpibean.setAct_id(1336);
           gpibean.setP1(10);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("豹子(1赔10)");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if (SanGuoUtil.has_yj) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(65);
             gpibean.setContent("压金");
             gpibean.setAct_id(1336);
             gpibean.setP1(5);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(65);
           gpibean.setContent("压银");
           gpibean.setAct_id(1336);
           gpibean.setP1(6);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent("赢家");
           gpibean.setAct_id(1337);
           gpibean.setP1(db.getId() - 1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           if (SanGuoUtil.has_yj)
             gpibean.setContent("获" + db.getPresumgold() + "金" + db.getPresumsliver() + "银");
           else {
             gpibean.setContent("获" + db.getPresumsliver() + "银");
           }
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("历史查询");
           gpibean.setAct_id(1338);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("投注记录");
           gpibean.setAct_id(1339);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("赚钱排行");
           gpibean.setAct_id(1332);
           gpibean.setP4(3);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("游戏规则");
           gpibean.setAct_id(1341);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
         }
       }
 
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("猜拳");
       tab.setAct_id(1332);
       tab.setP4(2);
 
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("赢家排行");
       tab.setAct_id(1332);
       tab.setP4(3);
 
       tablist.add(tab);
     }
     else if (page == 2) {
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("幸运宝");
       tab.setAct_id(1332);
       tab.setP4(1);
 
       tablist.add(tab);
 
       page = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(1);
       tab.setPage_style(9);
       tab.setTitle("猜拳");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       if (SanGuoUtil.has_yj)
         gpibean.setContent("您目前有" + TempLogic.getUserMoney(ses.getRoleid()) + "银," + TempLogic.getUserGold(ses.getRoleid()) + "金");
       else {
         gpibean.setContent("您目前有" + TempLogic.getUserMoney(ses.getRoleid()) + "银");
       }
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(65);
       gpibean.setContent("我要挑战银");
       gpibean.setP1(1);
       gpibean.setAct_id(2104);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       if (SanGuoUtil.has_yj) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(65);
         gpibean.setContent("我要挑战金");
         gpibean.setAct_id(2104);
         gpibean.setP1(2);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("挑战记录");
       gpibean.setAct_id(2105);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("应战记录");
       gpibean.setAct_id(2106);
       gpibean.setIs_NewLine(0);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("【最新挑战】");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("刷新");
       gpibean.setAct_id(1332);
       gpibean.setP4(2);
       gpibean.setIs_NewLine(0);
       tab.list.add(gpibean);
 
       ArrayList daxiaolist = GameLogic.getChallengerItem();
       int N = 0;
       if (list.size() % 50 > 0)
       {
         N = list.size() / 50;
         N++;
       } else {
         N = list.size() / 50;
       }
 
       int pageid = req.getP5();
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(2103);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       int pAGE_COUNT = 50;
       int start = pAGE_COUNT * pageid;
 
       if (daxiaolist.size() == 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("请耐心等待,友友们正在创建挑战中...");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       } else {
         for (int i = start; (i < start + pAGE_COUNT) && (i < daxiaolist.size()); i++)
         {
           Game_caiquan bean = (Game_caiquan)daxiaolist.get(i);
           if (bean.getType() == 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName() + "挑战" + bean.getBet() + "金");
             gpibean.setAct_id(2107);
             gpibean.setP1(bean.getId());
             gpibean.setP2(2);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName() + "挑战" + bean.getBet() + "银");
             gpibean.setAct_id(2107);
             gpibean.setP1(bean.getId());
             gpibean.setP2(1);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
         }
 
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("赢家排行");
       gpibean.setAct_id(2108);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("赚币排行");
       gpibean.setAct_id(2109);
       gpibean.setIs_NewLine(0);
       tab.list.add(gpibean);
 
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("赢家排行");
       tab.setAct_id(1332);
       tab.setP4(3);
 
       tablist.add(tab);
     } else if (page == 3) {
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("幸运宝");
       tab.setAct_id(1332);
       tab.setP4(2);
 
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("猜拳");
       tab.setAct_id(1332);
       tab.setP4(2);
 
       tablist.add(tab);
 
       page = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(2);
       tab.setPage_style(9);
       tab.setTitle("赢家排行");
 
       ArrayList zqlist = null;
       TitleBean tb = TitleLogic.getUserRate(ses.getRoleid(), ses.getUserRole());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您目前排名第" + tb.getGamblerate());
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       zqlist = TitleLogic.getUserRateList(4);
 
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
       if (N > 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(17);
         gpibean2.setContent("更多");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(5506);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 100;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("暂时没有赚钱排行");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
       } else {
         for (int i = start; (i < start + pAGE_COUNT) && (i < zqlist.size()); i++)
         {
           UserRole bean = (UserRole)zqlist.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(bean.getOfficialname() + bean.getName() + "(赢" + bean.getExploit() + "金)");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("查看");
           act.setAct_id(780);
           act.setP5(bean.getId());
           act.setP2(req.getAct_id());
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> my_cortege_list(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     ArrayList list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
     if (list.size() > 0) {
       tab.setPage_type(5);
       tab.setPage_style(2);
       int i = 0;
       for (int k = 0; k < list.size() + 1; k++) {
         if (k < list.size()) {
           CortegeBean bean = (CortegeBean)list.get(k);
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
 
           gpibean2.setContent("(" + bean.getLvl() + "级)" + bean.getName());
           gpibean2.setIs_NewLine(1);
 
           if (bean.getPos() > 0) {
             gpibean2.setType(12);
           }
           else if ((User.getTransformTimes(bean.getRoletype()) == 0) || (User.getTransformTimes(User.getRoleType(ses.getSid())) > 0)) {
             gpibean2.setType(10);
           }
           else {
             gpibean2.setType(10);
           }
 
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1009);
           act.setP4(1100);
           act.setP1(bean.getId());
           gpibean.button.add(act);
 
           i++;
           if (bean.getPos() > 0) {
             if (i > 1)
             {
               act = new GLN_List_Page_Item_Bean();
               act.setName("上升");
               act.setAct_id(1100);
               act.setP1(bean.getId());
               act.setP2(1);
               gpibean.button.add(act);
             }
             if (i < CortegeLogic.getPlayerFightCortege(ses.getRoleid()).size())
             {
               act = new GLN_List_Page_Item_Bean();
               act.setName("下降");
               act.setAct_id(1100);
               act.setP1(bean.getId());
               act.setP2(2);
               gpibean.button.add(act);
             }
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("休息");
             act.setAct_id(1100);
             act.setP1(bean.getId());
             act.setP2(3);
             gpibean.button.add(act);
           }
           else
           {
             act = new GLN_List_Page_Item_Bean();
             act.setName("战斗");
             act.setAct_id(1100);
             act.setP1(bean.getId());
             act.setP2(4);
             gpibean.button.add(act);
           }
 
           if ((SanGuoUtil.hasZhuan) && (bean.getLvl() == 100) && (User.getTransformTimes(User.getRoleType(ses.getSid())) == 1) && (User.getTransformTimes(bean.getRoletype()) == 0))
           {
             act = new GLN_List_Page_Item_Bean();
             act.setName("转职");
             act.setAct_id(1101);
             act.setP1(bean.getId());
             gpibean.button.add(act);
           }
           else if ((SanGuoUtil.CAN_ZZ_ROLE) && (bean.getLvl() == 120) && (User.getTransformTimes(User.getRoleType(ses.getSid())) == 2) && (User.getTransformTimes(bean.getRoletype()) == 1))
           {
             act = new GLN_List_Page_Item_Bean();
             act.setName("转职");
             act.setAct_id(1101);
             act.setP1(bean.getId());
             gpibean.button.add(act);
           }
 
           gpibean.setShow(1);
           int ap = Formulary.calcNpcMaxAp(bean.getId(), bean.getLvl(), bean.getAp_p(), bean.getCzl(), bean.getAp_ini());
           int sp = Formulary.calcNpcMaxSp(bean.getId(), bean.getCzl(), bean.getSp_p(), bean.getSp_ini());
           int df = Formulary.calcNpcDf(bean.getHp_p(), bean.getLvl());
 
           gpibean.setSrc_id(bean.getResourceid() + 2200000);
 
           gpibean.setRoletype(bean.getRoletype());
           gpibean.setName(bean.getName());
           gpibean.setDescr(" 血:" + bean.getHp() + "\n\r 法:" + bean.getMp() + "\n\r 攻:" + ap + "\n\r 防:" + df + "\n\r 速:" + sp);
           gpibean.setR(250);
           gpibean.setG(180);
           gpibean.setB(0);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setContent("仙宠说明");
           gpibean2.setIs_NewLine(1);
           gpibean2.setType(10);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("查看");
           act.setAct_id(11000);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
         }
 
         tab.list.add(gpibean);
       }
     }
     else {
       tab = new GLN_TAB();
       tab.setPage_type(2);
       tab.setPage_style(3);
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("暂时还没有随行仙宠");
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setContent("仙宠说明");
       gpibean2.setIs_NewLine(1);
       gpibean2.setType(10);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("查看");
       act.setAct_id(11000);
       gpibean.button.add(act);
       tab.list.add(gpibean);
     }
 
     tablist.add(tab);
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> player_rate(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
       GLN_TAB tab = new GLN_TAB();
       final ArrayList<GLN_TAB> tablist = new ArrayList<GLN_TAB>();
       ArrayList<GLN_Page_Item_Bean> itemlist = new ArrayList<GLN_Page_Item_Bean>();
       GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
       ArrayList<UserRole> list = null;
       int type = req.getP1();
       String str = "";
       final SiteBean site = User.getUserCurSite(ses.getSid());
       final TitleBean tb = TitleLogic.getUserRate(ses.getRoleid(), ses.getUserRole());
       if (type < 1 || type > 6) {
           type = 1;
       }
       if (!SanGuoUtil.can_fightpower && type == 6) {
           type = 1;
       }
       list = new ArrayList<UserRole>();
       if (type == 1) {
           str = "您暂时没有高手排行";
           type = 1;
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(2);
           tab.setPage_style(3);
           tab.setTitle("高手");
           list = (ArrayList<UserRole>)TitleLogic.getUserRateList(1);
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList<GLN_Page_Item_Bean>();
           gpibean2.setType(10);
           if (tb != null) {
               gpibean2.setContent("您" + User.getLvl(ses.getSid()) + "级,排名第" + tb.getLevelrate());
           }
           else {
               gpibean2.setContent("您" + User.getLvl(ses.getSid()) + "级,暂时无排名");
           }
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem((ArrayList)itemlist);
           tab.list.add(gpibean);
           if (list != null && list.size() > 0) {
               int N = 0;
               if (list.size() % 40 > 0) {
                   N = list.size() / 40;
                   ++N;
               }
               else {
                   N = list.size() / 40;
               }
               int pageid = req.getP5();
               if (pageid >= N) {
                   pageid = 0;
               }
               if (N > 1) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   gpibean2.setContent("更多");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("更多");
                   act.setAct_id(1192);
                   act.setP1(type);
                   act.setP5(pageid + 1);
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
               int i;
               for (int pAGE_COUNT = 40, start = i = pAGE_COUNT * pageid; i < start + pAGE_COUNT && i < list.size(); ++i) {
                   final UserRole bean = list.get(i);
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   if (bean.getRoletype() > 10) {
                       gpibean2.setType(15);
                       gpibean2.setContent(String.valueOf(i + 1) + "." + bean.getName() + "(转)" + "(" + bean.getLvl() + "级)");
                   }
                   else {
                       gpibean2.setType(10);
                       gpibean2.setContent(String.valueOf(i + 1) + "." + bean.getName() + "(" + bean.getLvl() + "级)");
                   }
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("详细");
                   act.setAct_id(780);
                   act.setP1(bean.getId());
                   act.setP2(req.getAct_id());
                   act.setP4(type);
                   act.setP5(req.getAct_id());
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
               if (N > 1) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   gpibean2.setContent("更多");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("更多");
                   act.setAct_id(1192);
                   act.setP1(type);
                   act.setP5(pageid + 1);
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
           }
           else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent(str);
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               tab.list.add(gpibean);
           }
           tablist.add(tab);
           type = 2;
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("财富");
           tab.setAct_id(1192);
           tab.setP1(2);
           tablist.add(tab);
           type = 3;
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("恶人");
           tab.setAct_id(1192);
           tab.setP1(3);
           tablist.add(tab);
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("赌鬼");
           tab.setAct_id(1192);
           tab.setP1(4);
           tablist.add(tab);
           type = 5;
           tab = new GLN_TAB();
           tab.setPage_id(5);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("美女");
           tab.setAct_id(1192);
           tab.setP1(5);
           tablist.add(tab);
           if (SanGuoUtil.can_fightpower) {
               type = 6;
               tab = new GLN_TAB();
               tab.setPage_id(6);
               tab.setPage_type(3);
               tab.setPage_style(3);
               tab.setTitle("战力");
               tab.setAct_id(1192);
               tab.setP1(6);
               tablist.add(tab);
           }
       }
       else if (type == 2) {
           type = 1;
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("高手");
           tab.setAct_id(1192);
           tab.setP1(1);
           tablist.add(tab);
           type = 2;
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(2);
           tab.setPage_style(3);
           tab.setTitle("财富");
           str = "您暂时没有财富排行";
           list = (ArrayList<UserRole>)TitleLogic.getUserRateList(2);
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList<GLN_Page_Item_Bean>();
           gpibean2.setType(10);
           if (tb != null) {
               gpibean2.setContent("您有" + User.getRoleGold(ses.getRoleid()) + "金" + User.getRoleSilver(ses.getRoleid()) + "银,排名第" + tb.getMoneyrate());
           }
           else {
               gpibean2.setContent("您有" + User.getRoleGold(ses.getRoleid()) + "金" + User.getRoleSilver(ses.getRoleid()) + "银,暂无排名");
           }
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem((ArrayList)itemlist);
           tab.list.add(gpibean);
           if (list != null && list.size() > 0) {
               int N = 0;
               if (list.size() % 40 > 0) {
                   N = list.size() / 40;
                   ++N;
               }
               else {
                   N = list.size() / 40;
               }
               int pageid = req.getP5();
               if (pageid >= N) {
                   pageid = 0;
               }
               if (N > 1) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   gpibean2.setContent("更多");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("更多");
                   act.setAct_id(1192);
                   act.setP1(type);
                   act.setP5(pageid + 1);
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
               int i;
               for (int pAGE_COUNT = 40, start = i = pAGE_COUNT * pageid; i < start + pAGE_COUNT && i < list.size(); ++i) {
                   final UserRole bean = list.get(i);
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   if (bean.getRoletype() > 10) {
                       gpibean2.setType(15);
                       gpibean2.setContent(String.valueOf(i + 1) + ".(转)" + bean.getName() + bean.getGold() + "金" + bean.getSilver() + "银");
                   }
                   else {
                       gpibean2.setType(10);
                       gpibean2.setContent(String.valueOf(i + 1) + "." + bean.getName() + bean.getGold() + "金" + bean.getSilver() + "银");
                   }
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("详细");
                   act.setAct_id(780);
                   act.setP1(bean.getId());
                   act.setP2(req.getAct_id());
                   act.setP4(type);
                   act.setP5(req.getAct_id());
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
               if (N > 1) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   gpibean2.setContent("更多");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("更多");
                   act.setAct_id(1192);
                   act.setP1(type);
                   act.setP5(pageid + 1);
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
           }
           else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent(str);
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               tab.list.add(gpibean);
           }
           tablist.add(tab);
           type = 3;
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("恶人");
           tab.setAct_id(1192);
           tab.setP1(3);
           tablist.add(tab);
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("赌鬼");
           tab.setAct_id(1192);
           tab.setP1(4);
           tablist.add(tab);
           type = 5;
           tab = new GLN_TAB();
           tab.setPage_id(5);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("美女");
           tab.setAct_id(1192);
           tab.setP1(5);
           tablist.add(tab);
           if (SanGuoUtil.can_fightpower) {
               type = 6;
               tab = new GLN_TAB();
               tab.setPage_id(6);
               tab.setPage_type(3);
               tab.setPage_style(3);
               tab.setTitle("战力");
               tab.setAct_id(1192);
               tab.setP1(6);
               tablist.add(tab);
           }
       }
       else if (type == 3) {
           type = 1;
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("高手");
           tab.setAct_id(1192);
           tab.setP1(1);
           tablist.add(tab);
           type = 2;
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("财富");
           tab.setAct_id(1192);
           tab.setP1(2);
           tablist.add(tab);
           str = "您暂时没有恶人排行";
           type = 3;
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(2);
           tab.setPage_style(3);
           tab.setTitle("恶人");
           list = (ArrayList<UserRole>)TitleLogic.getUserRateList(3);
           if (list != null && list.size() > 0) {
               int N = 0;
               if (list.size() % 40 > 0) {
                   N = list.size() / 40;
                   ++N;
               }
               else {
                   N = list.size() / 40;
               }
               int pageid = req.getP5();
               if (pageid >= N) {
                   pageid = 0;
               }
               if (N > 1) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   gpibean2.setContent("更多");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("更多");
                   act.setAct_id(1192);
                   act.setP1(type);
                   act.setP5(pageid + 1);
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
               int i;
               for (int pAGE_COUNT = 40, start = i = pAGE_COUNT * pageid; i < start + pAGE_COUNT && i < list.size(); ++i) {
                   final UserRole bean = list.get(i);
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   if (bean.getRoletype() > 10) {
                       gpibean2.setType(15);
                       gpibean2.setContent(String.valueOf(i + 1) + ".(转)" + bean.getName() + "(杀" + bean.getKillnum() + "人)");
                   }
                   else {
                       gpibean2.setType(10);
                       gpibean2.setContent(String.valueOf(i + 1) + "." + bean.getName() + "(杀" + bean.getKillnum() + "人)");
                   }
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("详细");
                   act.setAct_id(780);
                   act.setP1(bean.getId());
                   act.setP2(req.getAct_id());
                   act.setP4(type);
                   act.setP5(req.getAct_id());
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
               if (N > 1) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   gpibean2.setContent("更多");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("更多");
                   act.setAct_id(1192);
                   act.setP1(type);
                   act.setP5(pageid + 1);
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
           }
           else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent(str);
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               tab.list.add(gpibean);
           }
           tablist.add(tab);
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("赌鬼");
           tab.setAct_id(1192);
           tab.setP1(4);
           tablist.add(tab);
           type = 5;
           tab = new GLN_TAB();
           tab.setPage_id(5);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("美女");
           tab.setAct_id(1192);
           tab.setP1(5);
           tablist.add(tab);
           if (SanGuoUtil.can_fightpower) {
               type = 6;
               tab = new GLN_TAB();
               tab.setPage_id(6);
               tab.setPage_type(3);
               tab.setPage_style(3);
               tab.setTitle("战力");
               tab.setAct_id(1192);
               tab.setP1(6);
               tablist.add(tab);
           }
       }
       else if (type == 4) {
           type = 1;
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("高手");
           tab.setAct_id(1192);
           tab.setP1(1);
           tablist.add(tab);
           type = 2;
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("财富");
           tab.setAct_id(1192);
           tab.setP1(2);
           tablist.add(tab);
           type = 3;
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("恶人");
           tab.setAct_id(1192);
           tab.setP1(3);
           tablist.add(tab);
           str = "您暂时没有赌鬼排行";
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(2);
           tab.setPage_style(3);
           tab.setTitle("赌鬼");
           list = (ArrayList<UserRole>)TitleLogic.getUserRateList(4);
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList<GLN_Page_Item_Bean>();
           gpibean2.setType(10);
           if (tb != null) {
               gpibean2.setContent("您目前排名第" + tb.getGamblerate() + ",赌鬼榜每周重新计算!");
           }
           else {
               gpibean2.setContent("您目前暂无排名,赌鬼榜每周重新计算!");
           }
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem((ArrayList)itemlist);
           tab.list.add(gpibean);
           if (list != null && list.size() > 0) {
               int N = 0;
               if (list.size() % 40 > 0) {
                   N = list.size() / 40;
                   ++N;
               }
               else {
                   N = list.size() / 40;
               }
               int pageid = req.getP5();
               if (pageid >= N) {
                   pageid = 0;
               }
               if (N > 1) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   gpibean2.setContent("更多");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("更多");
                   act.setAct_id(1192);
                   act.setP1(type);
                   act.setP5(pageid + 1);
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
               int i;
               for (int pAGE_COUNT = 40, start = i = pAGE_COUNT * pageid; i < start + pAGE_COUNT && i < list.size(); ++i) {
                   final UserRole bean = list.get(i);
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   if (bean.getRoletype() > 10) {
                       gpibean2.setType(15);
                       gpibean2.setContent(String.valueOf(i + 1) + "." + bean.getOfficialname() + "(转)" + bean.getName() + "(赢" + bean.getExploit() + "金)");
                   }
                   else {
                       gpibean2.setType(10);
                       gpibean2.setContent(String.valueOf(i + 1) + "." + bean.getOfficialname() + bean.getName() + "(赢" + bean.getExploit() + "金)");
                   }
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("详细");
                   act.setAct_id(780);
                   act.setP1(bean.getId());
                   act.setP2(req.getAct_id());
                   act.setP4(type);
                   act.setP5(req.getAct_id());
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
               if (N > 1) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   gpibean2.setContent("更多");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("更多");
                   act.setAct_id(1192);
                   act.setP1(type);
                   act.setP5(pageid + 1);
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
           }
           else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent(str);
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               tab.list.add(gpibean);
           }
           tablist.add(tab);
           type = 5;
           tab = new GLN_TAB();
           tab.setPage_id(5);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("美女");
           tab.setAct_id(1192);
           tab.setP1(5);
           tablist.add(tab);
           if (SanGuoUtil.can_fightpower) {
               type = 6;
               tab = new GLN_TAB();
               tab.setPage_id(6);
               tab.setPage_type(3);
               tab.setPage_style(3);
               tab.setTitle("战力");
               tab.setAct_id(1192);
               tab.setP1(6);
               tablist.add(tab);
           }
       }
       else if (type == 5) {
           type = 1;
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("高手");
           tab.setAct_id(1192);
           tab.setP1(1);
           tablist.add(tab);
           type = 2;
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("财富");
           tab.setAct_id(1192);
           tab.setP1(2);
           tablist.add(tab);
           type = 3;
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("恶人");
           tab.setAct_id(1192);
           tab.setP1(3);
           tablist.add(tab);
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("赌鬼");
           tab.setAct_id(1192);
           tab.setP1(4);
           tablist.add(tab);
           str = "您暂时没有美女排行";
           type = 5;
           tab = new GLN_TAB();
           tab.setPage_id(5);
           tab.setPage_type(2);
           tab.setPage_style(3);
           tab.setTitle("美女");
           list = (ArrayList<UserRole>)TitleLogic.getUserRateList(5);
           if (User.getSex(ses.getSid()) == 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               if (tb != null) {
                   gpibean2.setContent("您排名第" + tb.getHydrate() + ",美女榜每天更新!");
               }
               else {
                   gpibean2.setContent("您暂无排名,美女榜每天更新!");
               }
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               tab.list.add(gpibean);
           }
           if (list != null && list.size() > 0) {
               int N = 0;
               if (list.size() % 40 > 0) {
                   N = list.size() / 40;
                   ++N;
               }
               else {
                   N = list.size() / 40;
               }
               int pageid = req.getP5();
               if (pageid >= N) {
                   pageid = 0;
               }
               if (N > 1) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   gpibean2.setContent("更多");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("更多");
                   act.setAct_id(1192);
                   act.setP1(type);
                   act.setP5(pageid + 1);
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
               int i;
               for (int pAGE_COUNT = 40, start = i = pAGE_COUNT * pageid; i < start + pAGE_COUNT && i < list.size(); ++i) {
                   final UserRole bean = list.get(i);
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   if (bean.getRoletype() > 10) {
                       gpibean2.setType(15);
                       gpibean2.setContent(String.valueOf(i + 1) + ".(转)" + bean.getName() + "活力" + bean.getHyd() + ";魅力" + bean.getCharm());
                   }
                   else {
                       gpibean2.setType(10);
                       gpibean2.setContent(String.valueOf(i + 1) + "." + bean.getName() + "活力" + bean.getHyd() + ";魅力" + bean.getCharm());
                   }
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("详细");
                   act.setAct_id(780);
                   act.setP1(bean.getId());
                   act.setP2(req.getAct_id());
                   act.setP4(type);
                   act.setP5(req.getAct_id());
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
               if (N > 1) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   gpibean2.setContent("更多");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("更多");
                   act.setAct_id(1192);
                   act.setP1(type);
                   act.setP5(pageid + 1);
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
           }
           else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList<GLN_Page_Item_Bean>();
               gpibean2.setType(10);
               gpibean2.setContent(str);
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem((ArrayList)itemlist);
               tab.list.add(gpibean);
           }
           tablist.add(tab);
           if (SanGuoUtil.can_fightpower) {
               type = 6;
               tab = new GLN_TAB();
               tab.setPage_id(6);
               tab.setPage_type(3);
               tab.setPage_style(3);
               tab.setTitle("战力");
               tab.setAct_id(1192);
               tab.setP1(6);
               tablist.add(tab);
           }
       }
       else if (type == 6 && SanGuoUtil.can_fightpower) {
           type = 1;
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("高手");
           tab.setAct_id(1192);
           tab.setP1(1);
           tablist.add(tab);
           type = 2;
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("财富");
           tab.setAct_id(1192);
           tab.setP1(2);
           tablist.add(tab);
           type = 3;
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("恶人");
           tab.setAct_id(1192);
           tab.setP1(3);
           tablist.add(tab);
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("赌鬼");
           tab.setAct_id(1192);
           tab.setP1(4);
           tablist.add(tab);
           type = 5;
           tab = new GLN_TAB();
           tab.setPage_id(5);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("美女");
           tab.setAct_id(1192);
           tab.setP1(5);
           tablist.add(tab);
           type = 6;
           tab = new GLN_TAB();
           tab.setPage_id(6);
           tab.setPage_type(1);
           tab.setPage_style(2);
           tab.setTitle("战力");
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("我的战力:");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           final int power = ses.getUserRole().getPower();
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(19);
           gpibean.setContent(new StringBuilder(String.valueOf(power)).toString());
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("排名:");
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(19);
           gpibean.setContent((tb.getPowerrate() == 0) ? "未排名" : new StringBuilder().append(tb.getPowerrate()).toString());
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("战力强化攻略");
           gpibean.setAct_id(6089);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
           list = (ArrayList<UserRole>)TitleLogic.getUserRateList(6);
           if (list != null && list.size() > 0) {
               int N2 = 0;
               if (list.size() % 40 > 0) {
                   N2 = list.size() / 40;
                   ++N2;
               }
               else {
                   N2 = list.size() / 40;
               }
               int pageid2 = req.getP5();
               if (pageid2 >= N2) {
                   pageid2 = 0;
               }
               if (N2 > 1) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(57);
                   gpibean.setContent("更多");
                   gpibean.setAct_id(1192);
                   gpibean.setP1(type);
                   gpibean.setP5(pageid2 + 1);
                   gpibean.setIs_NewLine(1);
                   tab.list.add(gpibean);
               }
               int j;
               for (int pAGE_COUNT2 = 40, start2 = j = pAGE_COUNT2 * pageid2; j < start2 + pAGE_COUNT2 && j < list.size(); ++j) {
                   final UserRole bean2 = list.get(j);
                   String rName = bean2.getName();
                   if (rName != null && rName.length() > 3) {
                       rName = String.valueOf(rName.substring(0, 3)) + ".";
                   }
                   rName = String.valueOf(j + 1) + "." + rName;
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(76);
                   gpibean.setContent(rName);
                   gpibean.setAct_id(780);
                   gpibean.setP1(bean2.getId());
                   gpibean.setP2(1192);
                   gpibean.setP4(type);
                   gpibean.setIs_NewLine(1);
                   tab.list.add(gpibean);
                   final int roleType = bean2.getRoletype();
                   String strRoleType = "";
                   if (bean2.getSex() == 1) {
                       strRoleType = "男";
                   }
                   else {
                       strRoleType = "女";
                   }
                   if (User.getTransformTimes(roleType) > 0) {
                       strRoleType = "转";
                   }
                   switch (roleType % 10) {
                       case 1: {
                           strRoleType = String.valueOf(strRoleType) + "佛";
                           break;
                       }
                       case 2: {
                           strRoleType = String.valueOf(strRoleType) + "仙";
                           break;
                       }
                       default: {
                           strRoleType = String.valueOf(strRoleType) + "妖";
                           break;
                       }
                   }
                   strRoleType = String.valueOf(bean2.getLvl()) + strRoleType;
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent(strRoleType);
                   gpibean.setIs_NewLine(0);
                   tab.list.add(gpibean);
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(10);
                   gpibean.setContent("战力");
                   gpibean.setIs_NewLine(0);
                   tab.list.add(gpibean);
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(76);
                   gpibean.setContent(new StringBuilder().append(bean2.getPower()).toString());
                   gpibean.setAct_id(6090);
                   gpibean.setP1(bean2.getId());
                   gpibean.setP2(j);
                   gpibean.setIs_NewLine(0);
                   tab.list.add(gpibean);
               }
               if (N2 > 1) {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList<GLN_Page_Item_Bean>();
                   gpibean2.setType(10);
                   gpibean2.setContent("更多");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem((ArrayList)itemlist);
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("更多");
                   act.setAct_id(1192);
                   act.setP1(type);
                   act.setP5(pageid2 + 1);
                   gpibean.button.add(act);
                   tab.list.add(gpibean);
               }
           }
           else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("暂时没有战力排行！");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
           }
           tablist.add(tab);
       }
       return tablist;
   }
 
   public static ArrayList<GLN_TAB> religion_top_rate(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int type = req.getP1();
     String str = "";
     SiteBean site = User.getUserCurSite(ses.getSid());
     MyReligion_Bean rb = ReligionLogic.getUserReligion(ses.getRoleid());
 
     ArrayList list = new ArrayList();
 
     if ((type < 1) || (type > 3)) {
       type = 1;
     }
 
     if (type == 1) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(2);
       tab.setPage_style(3);
       tab.setTitle("人数");
       list = ReligionLogic.getReligionList(1, 1);
 
       if (list != null)
       {
         if (list.size() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("暂时没有教派排行");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
           tab.list.add(gpibean);
         }
         else
         {
           int N = 0;
           if (list.size() % 40 > 0)
           {
             N = list.size() / 40;
             N++;
           } else {
             N = list.size() / 40;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1193);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             Religion_Bean bean = (Religion_Bean)list.get(i);
 
             String tmpStr = "";
             tmpStr = "(" + bean.getMem_count() + "人)";
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(i + 1 + "." + bean.getName() + tmpStr);
             gpibean2.setIs_NewLine(1);
 
             if (rb != null) {
               gpibean.setType(15);
               gpibean.setContent(bean.getMaster_name());
               gpibean.setIs_NewLine(0);
             }
 
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(1196);
             act.setP1(bean.getId());
             act.setP2(6);
             act.setP3(type);
             gpibean.button.add(act);
 
             if (rb == null)
             {
               act = new GLN_List_Page_Item_Bean();
               act.setName("加入");
               act.setAct_id(1197);
               act.setP1(bean.getId());
               gpibean.button.add(act);
             }
 
             tab.list.add(gpibean);
           }
 
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1193);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
         }
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("活力");
       tab.setAct_id(1193);
       tab.setP1(2);
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("声望");
       tab.setAct_id(1193);
       tab.setP1(3);
 
       tablist.add(tab);
     }
     else if (type == 2)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("人数");
       tab.setAct_id(1193);
       tab.setP1(1);
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(2);
       tab.setPage_style(3);
       tab.setTitle("活力");
       list = ReligionLogic.getReligionList(2, 1);
 
       if (list != null)
       {
         if (list.size() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("暂时没有教派排行");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
           tab.list.add(gpibean);
         }
         else
         {
           int N = 0;
           if (list.size() % 40 > 0)
           {
             N = list.size() / 40;
             N++;
           } else {
             N = list.size() / 40;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1193);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             Religion_Bean bean = (Religion_Bean)list.get(i);
 
             String tmpStr = "";
             tmpStr = "(" + bean.getR_hyd() + ")";
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(i + 1 + "." + bean.getName() + tmpStr);
             gpibean2.setIs_NewLine(1);
 
             if (rb != null) {
               gpibean.setType(15);
               gpibean.setContent(bean.getMaster_name());
               gpibean.setIs_NewLine(0);
             }
 
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(1196);
             act.setP1(bean.getId());
             act.setP2(6);
             act.setP3(type);
             gpibean.button.add(act);
 
             if (rb == null)
             {
               act = new GLN_List_Page_Item_Bean();
               act.setName("加入");
               act.setAct_id(1197);
               act.setP1(bean.getId());
               gpibean.button.add(act);
             }
 
             tab.list.add(gpibean);
           }
 
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1193);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
         }
       }
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("声望");
       tab.setAct_id(1193);
       tab.setP1(3);
 
       tablist.add(tab);
     } else if (type == 3)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("人数");
       tab.setAct_id(1193);
       tab.setP1(1);
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("活力");
       tab.setAct_id(1193);
       tab.setP1(2);
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(2);
       tab.setPage_style(3);
       tab.setTitle("声望");
       list = ReligionLogic.getReligionList(3, 1);
 
       if (list != null)
       {
         if (list.size() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("暂时没有教派排行");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
           tab.list.add(gpibean);
         }
         else
         {
           int N = 0;
           if (list.size() % 40 > 0)
           {
             N = list.size() / 40;
             N++;
           } else {
             N = list.size() / 40;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1193);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
           int pAGE_COUNT = 40;
           int start = pAGE_COUNT * pageid;
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             Religion_Bean bean = (Religion_Bean)list.get(i);
 
             String tmpStr = "";
             tmpStr = "(" + bean.getCredit() + ")";
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(i + 1 + "." + bean.getName() + tmpStr);
             gpibean2.setIs_NewLine(1);
 
             if (rb != null) {
               gpibean.setType(15);
               gpibean.setContent(bean.getMaster_name());
               gpibean.setIs_NewLine(0);
             }
 
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(1196);
             act.setP1(bean.getId());
             act.setP2(6);
             act.setP3(type);
             gpibean.button.add(act);
 
             if (rb == null)
             {
               act = new GLN_List_Page_Item_Bean();
               act.setName("加入");
               act.setAct_id(1197);
               act.setP1(bean.getId());
               gpibean.button.add(act);
             }
 
             tab.list.add(gpibean);
           }
 
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1193);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
         }
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> other_rate_k(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
     ArrayList list = null;
     int type = req.getP1();
     String str = "";
     SiteBean site = User.getUserCurSite(ses.getSid());
     if ((type < 1) || (type > 9)) {
       type = 1;
     }
     list = new ArrayList();
     if (type == 1)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(2);
       tab.setPage_style(3);
       tab.setTitle("抗物理");
 
       Role role = RoleLogic.getRoleType(User.getRoleType(ses.getSid()));
       ArmingIncAttValueTemp incAtttemp = RoleLogic.getRoleOtherFightAtt(ses.getRoleid());
       int val = 0;
       val = Math.round((incAtttemp.getK_wl() + role.getKwldj()) * 100.0F);
 
       if (role != null) {
         list = SanGuoLogic.top_kang_lists[(type - 1)];
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("您" + SanGuoLogic.KANG_NAME[(type - 1)] + val + "%");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
 
         if ((list != null) && (list.size() > 0)) {
           int N = 0;
           if (list.size() % 50 > 0)
           {
             N = list.size() / 50;
             N++;
           } else {
             N = list.size() / 50;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 50;
           int start = pAGE_COUNT * pageid;
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             Role bean = (Role)list.get(i);
             if (bean != null)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
 
               if (bean.getRoletype() > 10) {
                 gpibean2.setType(15);
                 gpibean2.setContent(i + 1 + ".(转)" + bean.getName() + "(" + SanGuoLogic.KANG_NAME[(type - 1)] + Math.round(bean.getKwldj() * 100.0F) + ")");
               } else {
                 gpibean2.setType(10);
                 gpibean2.setContent(i + 1 + "." + bean.getName() + "(" + SanGuoLogic.KANG_NAME[(type - 1)] + Math.round(bean.getKwldj() * 100.0F) + ")");
               }
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("详细");
               act.setAct_id(780);
               act.setP1(bean.getId());
               act.setP2(req.getAct_id());
               act.setP4(type);
               act.setP5(req.getAct_id());
 
               gpibean.button.add(act);
 
               tab.list.add(gpibean);
             }
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
         }
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗舍生");
       tab.setAct_id(1195);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗定身");
       tab.setAct_id(1195);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗乱魂");
       tab.setAct_id(1195);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗封印");
       tab.setAct_id(1195);
       tab.setP1(5);
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗飞砂");
       tab.setAct_id(1195);
       tab.setP1(6);
       tablist.add(tab);
 
       type = 7;
       tab = new GLN_TAB();
       tab.setPage_id(7);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗真火");
       tab.setAct_id(1195);
       tab.setP1(7);
       tablist.add(tab);
 
       type = 8;
       tab = new GLN_TAB();
       tab.setPage_id(8);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗雷霆");
       tab.setAct_id(1195);
       tab.setP1(8);
       tablist.add(tab);
 
       type = 9;
       tab = new GLN_TAB();
       tab.setPage_id(9);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗万毒");
       tab.setAct_id(1195);
       tab.setP1(9);
       tablist.add(tab);
     }
     else if (type == 2)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗物理");
       tab.setAct_id(1195);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(2);
       tab.setPage_style(3);
       tab.setTitle("抗舍生");
 
       Role role = RoleLogic.getRoleType(User.getRoleType(ses.getSid()));
       ArmingIncAttValueTemp incAtttemp = RoleLogic.getRoleOtherFightAtt(ses.getRoleid());
       int val = 0;
       val = Math.round((incAtttemp.getK_ss() + role.getKss()) * 100.0F);
 
       if (role != null) {
         list = SanGuoLogic.top_kang_lists[9];
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("您" + SanGuoLogic.KANG_NAME[9] + val + "%");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
 
         if ((list != null) && (list.size() > 0)) {
           int N = 0;
           if (list.size() % 50 > 0)
           {
             N = list.size() / 50;
             N++;
           } else {
             N = list.size() / 50;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 50;
           int start = pAGE_COUNT * pageid;
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             Role bean = (Role)list.get(i);
             if (bean != null)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
               if (bean.getRoletype() > 10) {
                 gpibean2.setType(15);
                 gpibean2.setContent(i + 1 + ".(转)" + bean.getName() + "(" + SanGuoLogic.KANG_NAME[9] + Math.round(bean.getKss() * 100.0F) + ")");
               } else {
                 gpibean2.setType(10);
                 gpibean2.setContent(i + 1 + "." + bean.getName() + "(" + SanGuoLogic.KANG_NAME[9] + Math.round(bean.getKss() * 100.0F) + ")");
               }
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("详细");
               act.setAct_id(780);
               act.setP1(bean.getId());
               act.setP2(req.getAct_id());
               act.setP4(type);
               act.setP5(req.getAct_id());
 
               gpibean.button.add(act);
 
               tab.list.add(gpibean);
             }
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
         }
       }
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗定身");
       tab.setAct_id(1195);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗乱魂");
       tab.setAct_id(1195);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗封印");
       tab.setAct_id(1195);
       tab.setP1(5);
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗飞砂");
       tab.setAct_id(1195);
       tab.setP1(6);
       tablist.add(tab);
 
       type = 7;
       tab = new GLN_TAB();
       tab.setPage_id(7);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗真火");
       tab.setAct_id(1195);
       tab.setP1(7);
       tablist.add(tab);
 
       type = 8;
       tab = new GLN_TAB();
       tab.setPage_id(8);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗雷霆");
       tab.setAct_id(1195);
       tab.setP1(8);
       tablist.add(tab);
 
       type = 9;
       tab = new GLN_TAB();
       tab.setPage_id(9);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗万毒");
       tab.setAct_id(1195);
       tab.setP1(9);
       tablist.add(tab);
     }
     else if (type == 3)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗物理");
       tab.setAct_id(1195);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗舍生");
       tab.setAct_id(1195);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(2);
       tab.setPage_style(3);
       tab.setTitle("抗定身");
 
       Role role = RoleLogic.getRoleType(User.getRoleType(ses.getSid()));
       ArmingIncAttValueTemp incAtttemp = RoleLogic.getRoleOtherFightAtt(ses.getRoleid());
       int val = 0;
       val = Math.round((incAtttemp.getK_wei() + role.getKwk()) * 100.0F);
 
       if (role != null) {
         list = SanGuoLogic.top_kang_lists[(type - 1)];
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("您" + SanGuoLogic.KANG_NAME[(type - 1)] + val + "%");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
 
         if ((list != null) && (list.size() > 0)) {
           int N = 0;
           if (list.size() % 50 > 0)
           {
             N = list.size() / 50;
             N++;
           } else {
             N = list.size() / 50;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 50;
           int start = pAGE_COUNT * pageid;
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             Role bean = (Role)list.get(i);
             if (bean != null)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
 
               if (bean.getRoletype() > 10) {
                 gpibean2.setType(15);
                 gpibean2.setContent(i + 1 + ".(转)" + bean.getName() + "(" + SanGuoLogic.KANG_NAME[(type - 1)] + Math.round(bean.getKwk() * 100.0F) + ")");
               } else {
                 gpibean2.setType(10);
                 gpibean2.setContent(i + 1 + "." + bean.getName() + "(" + SanGuoLogic.KANG_NAME[(type - 1)] + Math.round(bean.getKwk() * 100.0F) + ")");
               }
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("详细");
               act.setAct_id(780);
               act.setP1(bean.getId());
               act.setP2(req.getAct_id());
               act.setP4(type);
               act.setP5(req.getAct_id());
 
               gpibean.button.add(act);
 
               tab.list.add(gpibean);
             }
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
         }
       }
 
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗乱魂");
       tab.setAct_id(1195);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗封印");
       tab.setAct_id(1195);
       tab.setP1(5);
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗飞砂");
       tab.setAct_id(1195);
       tab.setP1(6);
       tablist.add(tab);
 
       type = 7;
       tab = new GLN_TAB();
       tab.setPage_id(7);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗真火");
       tab.setAct_id(1195);
       tab.setP1(7);
       tablist.add(tab);
 
       type = 8;
       tab = new GLN_TAB();
       tab.setPage_id(8);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗雷霆");
       tab.setAct_id(1195);
       tab.setP1(8);
       tablist.add(tab);
 
       type = 9;
       tab = new GLN_TAB();
       tab.setPage_id(9);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗万毒");
       tab.setAct_id(1195);
       tab.setP1(9);
       tablist.add(tab);
     }
     else if (type == 4)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗物理");
       tab.setAct_id(1195);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗舍生");
       tab.setAct_id(1195);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗定身");
       tab.setAct_id(1195);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(2);
       tab.setPage_style(3);
       tab.setTitle("抗乱魂");
 
       Role role = RoleLogic.getRoleType(User.getRoleType(ses.getSid()));
       ArmingIncAttValueTemp incAtttemp = RoleLogic.getRoleOtherFightAtt(ses.getRoleid());
       int val = 0;
       val = Math.round((incAtttemp.getK_luan() + role.getKrl()) * 100.0F);
 
       if (role != null) {
         list = SanGuoLogic.top_kang_lists[(type - 1)];
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("您" + SanGuoLogic.KANG_NAME[(type - 1)] + val + "%");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
 
         if ((list != null) && (list.size() > 0)) {
           int N = 0;
           if (list.size() % 50 > 0)
           {
             N = list.size() / 50;
             N++;
           } else {
             N = list.size() / 50;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 50;
           int start = pAGE_COUNT * pageid;
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             Role bean = (Role)list.get(i);
             if (bean != null)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
               if (bean.getRoletype() > 10) {
                 gpibean2.setType(15);
                 gpibean2.setContent(i + 1 + ".(转)" + bean.getName() + "(" + SanGuoLogic.KANG_NAME[(type - 1)] + Math.round(bean.getKrl() * 100.0F) + ")");
               } else {
                 gpibean2.setType(10);
                 gpibean2.setContent(i + 1 + "." + bean.getName() + "(" + SanGuoLogic.KANG_NAME[(type - 1)] + Math.round(bean.getKrl() * 100.0F) + ")");
               }
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("详细");
               act.setAct_id(780);
               act.setP1(bean.getId());
               act.setP2(req.getAct_id());
               act.setP4(type);
               act.setP5(req.getAct_id());
 
               gpibean.button.add(act);
 
               tab.list.add(gpibean);
             }
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
         }
       }
 
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗封印");
       tab.setAct_id(1195);
       tab.setP1(5);
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗飞砂");
       tab.setAct_id(1195);
       tab.setP1(6);
       tablist.add(tab);
 
       type = 7;
       tab = new GLN_TAB();
       tab.setPage_id(7);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗真火");
       tab.setAct_id(1195);
       tab.setP1(7);
       tablist.add(tab);
 
       type = 8;
       tab = new GLN_TAB();
       tab.setPage_id(8);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗雷霆");
       tab.setAct_id(1195);
       tab.setP1(8);
       tablist.add(tab);
 
       type = 9;
       tab = new GLN_TAB();
       tab.setPage_id(9);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗万毒");
       tab.setAct_id(1195);
       tab.setP1(9);
       tablist.add(tab);
     }
     else if (type == 5)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗物理");
       tab.setAct_id(1195);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗舍生");
       tab.setAct_id(1195);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗定身");
       tab.setAct_id(1195);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗乱魂");
       tab.setAct_id(1195);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(2);
       tab.setPage_style(3);
       tab.setTitle("抗封印");
 
       Role role = RoleLogic.getRoleType(User.getRoleType(ses.getSid()));
       ArmingIncAttValueTemp incAtttemp = RoleLogic.getRoleOtherFightAtt(ses.getRoleid());
       int val = 0;
       val = Math.round((incAtttemp.getK_feng() + role.getKfjn()) * 100.0F);
 
       if (role != null) {
         list = SanGuoLogic.top_kang_lists[(type - 1)];
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("您" + SanGuoLogic.KANG_NAME[(type - 1)] + val + "%");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
 
         if ((list != null) && (list.size() > 0)) {
           int N = 0;
           if (list.size() % 50 > 0)
           {
             N = list.size() / 50;
             N++;
           } else {
             N = list.size() / 50;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 50;
           int start = pAGE_COUNT * pageid;
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             Role bean = (Role)list.get(i);
             if (bean != null)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
               if (bean.getRoletype() > 10) {
                 gpibean2.setType(15);
                 gpibean2.setContent(i + 1 + ".(转)" + bean.getName() + "(" + SanGuoLogic.KANG_NAME[(type - 1)] + Math.round(bean.getKfjn() * 100.0F) + ")");
               } else {
                 gpibean2.setType(10);
                 gpibean2.setContent(i + 1 + "." + bean.getName() + "(" + SanGuoLogic.KANG_NAME[(type - 1)] + Math.round(bean.getKfjn() * 100.0F) + ")");
               }
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("详细");
               act.setAct_id(780);
               act.setP1(bean.getId());
               act.setP2(req.getAct_id());
               act.setP4(type);
               act.setP5(req.getAct_id());
 
               gpibean.button.add(act);
 
               tab.list.add(gpibean);
             }
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
         }
       }
 
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗飞砂");
       tab.setAct_id(1195);
       tab.setP1(6);
       tablist.add(tab);
 
       type = 7;
       tab = new GLN_TAB();
       tab.setPage_id(7);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗真火");
       tab.setAct_id(1195);
       tab.setP1(7);
       tablist.add(tab);
 
       type = 8;
       tab = new GLN_TAB();
       tab.setPage_id(8);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗雷霆");
       tab.setAct_id(1195);
       tab.setP1(8);
       tablist.add(tab);
 
       type = 9;
       tab = new GLN_TAB();
       tab.setPage_id(9);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗万毒");
       tab.setAct_id(1195);
       tab.setP1(9);
       tablist.add(tab);
     }
     else if (type == 6)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗物理");
       tab.setAct_id(1195);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗舍生");
       tab.setAct_id(1195);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗定身");
       tab.setAct_id(1195);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗乱魂");
       tab.setAct_id(1195);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗封印");
       tab.setAct_id(1195);
       tab.setP1(5);
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(2);
       tab.setPage_style(3);
       tab.setTitle("抗飞砂");
 
       Role role = RoleLogic.getRoleType(User.getRoleType(ses.getSid()));
       ArmingIncAttValueTemp incAtttemp = RoleLogic.getRoleOtherFightAtt(ses.getRoleid());
       int val = 0;
       val = Math.round((incAtttemp.getK_fa() + role.getKfs()) * 100.0F);
 
       if (role != null) {
         list = SanGuoLogic.top_kang_lists[(type - 1)];
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("您" + SanGuoLogic.KANG_NAME[(type - 1)] + val + "%");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
 
         if ((list != null) && (list.size() > 0)) {
           int N = 0;
           if (list.size() % 50 > 0)
           {
             N = list.size() / 50;
             N++;
           } else {
             N = list.size() / 50;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 50;
           int start = pAGE_COUNT * pageid;
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             Role bean = (Role)list.get(i);
             if (bean != null)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
               if (bean.getRoletype() > 10) {
                 gpibean2.setType(15);
                 gpibean2.setContent(i + 1 + ".(转)" + bean.getName() + "(" + SanGuoLogic.KANG_NAME[(type - 1)] + Math.round(bean.getKfs() * 100.0F) + ")");
               } else {
                 gpibean2.setType(10);
                 gpibean2.setContent(i + 1 + "." + bean.getName() + "(" + SanGuoLogic.KANG_NAME[(type - 1)] + Math.round(bean.getKfs() * 100.0F) + ")");
               }
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("详细");
               act.setAct_id(780);
               act.setP1(bean.getId());
               act.setP2(req.getAct_id());
               act.setP4(type);
               act.setP5(req.getAct_id());
 
               gpibean.button.add(act);
 
               tab.list.add(gpibean);
             }
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
         }
       }
 
       tablist.add(tab);
 
       type = 7;
       tab = new GLN_TAB();
       tab.setPage_id(7);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗真火");
       tab.setAct_id(1195);
       tab.setP1(7);
       tablist.add(tab);
 
       type = 8;
       tab = new GLN_TAB();
       tab.setPage_id(8);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗雷霆");
       tab.setAct_id(1195);
       tab.setP1(8);
       tablist.add(tab);
 
       type = 9;
       tab = new GLN_TAB();
       tab.setPage_id(9);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗万毒");
       tab.setAct_id(1195);
       tab.setP1(9);
       tablist.add(tab);
     }
     else if (type == 7)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗物理");
       tab.setAct_id(1195);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗舍生");
       tab.setAct_id(1195);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗定身");
       tab.setAct_id(1195);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗乱魂");
       tab.setAct_id(1195);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗封印");
       tab.setAct_id(1195);
       tab.setP1(5);
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗飞砂");
       tab.setAct_id(1195);
       tab.setP1(6);
       tablist.add(tab);
 
       type = 7;
       tab = new GLN_TAB();
       tab.setPage_id(7);
       tab.setPage_type(2);
       tab.setPage_style(3);
       tab.setTitle("抗真火");
 
       Role role = RoleLogic.getRoleType(User.getRoleType(ses.getSid()));
       ArmingIncAttValueTemp incAtttemp = RoleLogic.getRoleOtherFightAtt(ses.getRoleid());
       int val = 0;
       val = Math.round((incAtttemp.getK_yao() + role.getKyh()) * 100.0F);
 
       if (role != null) {
         list = SanGuoLogic.top_kang_lists[(type - 1)];
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("您" + SanGuoLogic.KANG_NAME[(type - 1)] + val + "%");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
 
         if ((list != null) && (list.size() > 0)) {
           int N = 0;
           if (list.size() % 50 > 0)
           {
             N = list.size() / 50;
             N++;
           } else {
             N = list.size() / 50;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 50;
           int start = pAGE_COUNT * pageid;
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             Role bean = (Role)list.get(i);
             if (bean != null)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
               if (bean.getRoletype() > 10) {
                 gpibean2.setType(15);
                 gpibean2.setContent(i + 1 + ".(转)" + bean.getName() + "(" + SanGuoLogic.KANG_NAME[(type - 1)] + Math.round(bean.getKyh() * 100.0F) + ")");
               } else {
                 gpibean2.setType(10);
                 gpibean2.setContent(i + 1 + "." + bean.getName() + "(" + SanGuoLogic.KANG_NAME[(type - 1)] + Math.round(bean.getKyh() * 100.0F) + ")");
               }
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("详细");
               act.setAct_id(780);
               act.setP1(bean.getId());
               act.setP2(req.getAct_id());
               act.setP4(type);
               act.setP5(req.getAct_id());
 
               gpibean.button.add(act);
 
               tab.list.add(gpibean);
             }
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
         }
       }
 
       tablist.add(tab);
 
       type = 8;
       tab = new GLN_TAB();
       tab.setPage_id(8);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗雷霆");
       tab.setAct_id(1195);
       tab.setP1(8);
       tablist.add(tab);
 
       type = 9;
       tab = new GLN_TAB();
       tab.setPage_id(9);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗万毒");
       tab.setAct_id(1195);
       tab.setP1(9);
       tablist.add(tab);
     }
     else if (type == 8)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗物理");
       tab.setAct_id(1195);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗舍生");
       tab.setAct_id(1195);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗定身");
       tab.setAct_id(1195);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗乱魂");
       tab.setAct_id(1195);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗封印");
       tab.setAct_id(1195);
       tab.setP1(5);
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗飞砂");
       tab.setAct_id(1195);
       tab.setP1(6);
       tablist.add(tab);
 
       type = 7;
       tab = new GLN_TAB();
       tab.setPage_id(7);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗真火");
       tab.setAct_id(1195);
       tab.setP1(7);
       tablist.add(tab);
 
       type = 8;
       tab = new GLN_TAB();
       tab.setPage_id(8);
       tab.setPage_type(2);
       tab.setPage_style(3);
       tab.setTitle("抗雷霆");
 
       Role role = RoleLogic.getRoleType(User.getRoleType(ses.getSid()));
       ArmingIncAttValueTemp incAtttemp = RoleLogic.getRoleOtherFightAtt(ses.getRoleid());
       int val = 0;
       val = Math.round((incAtttemp.getK_ll() + role.getKll()) * 100.0F);
 
       if (role != null) {
         list = SanGuoLogic.top_kang_lists[(type - 1)];
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("您" + SanGuoLogic.KANG_NAME[(type - 1)] + val + "%");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
 
         if ((list != null) && (list.size() > 0)) {
           int N = 0;
           if (list.size() % 50 > 0)
           {
             N = list.size() / 50;
             N++;
           } else {
             N = list.size() / 50;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 50;
           int start = pAGE_COUNT * pageid;
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             Role bean = (Role)list.get(i);
             if (bean != null)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
               if (bean.getRoletype() > 10) {
                 gpibean2.setType(15);
                 gpibean2.setContent(i + 1 + ".(转)" + bean.getName() + "(" + SanGuoLogic.KANG_NAME[(type - 1)] + Math.round(bean.getKll() * 100.0F) + ")");
               } else {
                 gpibean2.setType(10);
                 gpibean2.setContent(i + 1 + "." + bean.getName() + "(" + SanGuoLogic.KANG_NAME[(type - 1)] + Math.round(bean.getKll() * 100.0F) + ")");
               }
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("详细");
               act.setAct_id(780);
               act.setP1(bean.getId());
               act.setP2(req.getAct_id());
               act.setP4(type);
               act.setP5(req.getAct_id());
 
               gpibean.button.add(act);
 
               tab.list.add(gpibean);
             }
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
         }
       }
 
       tablist.add(tab);
 
       type = 9;
       tab = new GLN_TAB();
       tab.setPage_id(9);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗万毒");
       tab.setAct_id(1195);
       tab.setP1(9);
       tablist.add(tab);
     }
     else if (type == 9)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗物理");
       tab.setAct_id(1195);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗舍生");
       tab.setAct_id(1195);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗定身");
       tab.setAct_id(1195);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗乱魂");
       tab.setAct_id(1195);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗封印");
       tab.setAct_id(1195);
       tab.setP1(5);
       tablist.add(tab);
 
       type = 6;
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗飞砂");
       tab.setAct_id(1195);
       tab.setP1(6);
       tablist.add(tab);
 
       type = 7;
       tab = new GLN_TAB();
       tab.setPage_id(7);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗真火");
       tab.setAct_id(1195);
       tab.setP1(7);
       tablist.add(tab);
 
       type = 8;
       tab = new GLN_TAB();
       tab.setPage_id(8);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("抗雷霆");
       tab.setAct_id(1195);
       tab.setP1(8);
       tablist.add(tab);
 
       type = 9;
       tab = new GLN_TAB();
       tab.setPage_id(9);
       tab.setPage_type(2);
       tab.setPage_style(3);
       tab.setTitle("抗万毒");
 
       Role role = RoleLogic.getRoleType(User.getRoleType(ses.getSid()));
       ArmingIncAttValueTemp incAtttemp = RoleLogic.getRoleOtherFightAtt(ses.getRoleid());
       int val = 0;
       val = Math.round((incAtttemp.getK_du() + role.getKd()) * 100.0F);
 
       if (role != null) {
         list = SanGuoLogic.top_kang_lists[(type - 1)];
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("您" + SanGuoLogic.KANG_NAME[(type - 1)] + val + "%");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
 
         if ((list != null) && (list.size() > 0)) {
           int N = 0;
           if (list.size() % 50 > 0)
           {
             N = list.size() / 50;
             N++;
           } else {
             N = list.size() / 50;
           }
 
           int pageid = req.getP5();
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
 
           int pAGE_COUNT = 50;
           int start = pAGE_COUNT * pageid;
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             Role bean = (Role)list.get(i);
             if (bean != null)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
               if (bean.getRoletype() > 10) {
                 gpibean2.setType(15);
                 gpibean2.setContent(i + 1 + ".(转)" + bean.getName() + "(" + SanGuoLogic.KANG_NAME[(type - 1)] + Math.round(bean.getKd() * 100.0F) + ")");
               } else {
                 gpibean2.setType(10);
                 gpibean2.setContent(i + 1 + "." + bean.getName() + "(" + SanGuoLogic.KANG_NAME[(type - 1)] + Math.round(bean.getKd() * 100.0F) + ")");
               }
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("详细");
               act.setAct_id(780);
               act.setP1(bean.getId());
               act.setP2(req.getAct_id());
               act.setP4(type);
               act.setP5(req.getAct_id());
 
               gpibean.button.add(act);
 
               tab.list.add(gpibean);
             }
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(1195);
             act.setP1(type);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
         }
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> treasure_goods(SanguoRequest req, SanguoResponse rps, Session ses, SkymobiHandler handler) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int type = 0;
     String str = "";
     SiteBean site = User.getUserCurSite(ses.getSid());
     int cid = req.getCid();
     int forcount = 3;
     if ((cid == 1003) || (cid == 119) || (cid == 291) || (cid == 359) || (cid == 356) || (cid == 350))
       forcount = 2;
     else {
       forcount = 2;
     }
     for (int k = 0; k < forcount; k++) {
       ArrayList list = new ArrayList();
       if (k == 0) {
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(2);
         tab.setPage_style(3);
         tab.setTitle("西游宝物");
         list = Goods_Logic.getTreasureGoodsList();
         ArrayList newlist = new ArrayList();
         for (int j = 0; j < list.size(); j++) {
           MyGoodsBean goods = (MyGoodsBean)list.get(j);
           if (goods.getId() == 376) {
             newlist.add(goods);
           }
         }
         for (int j = 0; j < list.size(); j++) {
           MyGoodsBean goods = (MyGoodsBean)list.get(j);
           if (goods.getId() == 82) {
             newlist.add(goods);
           }
         }
         for (int j = 0; j < list.size(); j++) {
           MyGoodsBean goods = (MyGoodsBean)list.get(j);
           if (goods.getId() == 349) {
             newlist.add(goods);
           }
         }
         for (int j = 0; j < list.size(); j++) {
           MyGoodsBean goods = (MyGoodsBean)list.get(j);
           if ((goods.getId() != 376) && (goods.getId() != 349) && (goods.getId() != 82)) {
             newlist.add(goods);
           }
         }
         list = new ArrayList(newlist);
       } else if (k == 1) {
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(2);
         tab.setPage_style(3);
         tab.setTitle("灵珠仙丹");
       } else {
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(1);
         tab.setPage_style(3);
         tab.setTitle("购买金砖");
       }
 
       int N = 0;
       if (list.size() % 40 > 0)
       {
         N = list.size() / 40;
         N++;
       } else {
         N = list.size() / 40;
       }
 
       int pageid = req.getP5();
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(5507);
         act.setP1(k + 1);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         tab.list.add(gpibean);
       }
 
       if (k == 0) {
         if (list.size() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("目前没有宝物!");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
           tab.list.add(gpibean);
         }
         else
         {
           int i = pageid * 40;
           do {
             MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(bean.getName() + "(" + bean.getPrice() + "金砖)");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("购买");
             act.setAct_id(1121);
             act.setP1(bean.getId());
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(1103);
             act.setP1(bean.getId());
             act.setP2(1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
 
             i++; if (i >= 40 + pageid * 40) break;  } while (i < list.size());
         }
 
       }
       else if (k == 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("初级仙宠金丹(60金砖)");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("购买");
         act.setAct_id(1121);
         act.setP1(147);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(1103);
         act.setP1(147);
         act.setP2(2);
         gpibean.button.add(act);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("高级仙宠金丹(80金砖)");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("购买");
         act.setAct_id(1121);
         act.setP1(148);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(1103);
         act.setP1(148);
         act.setP2(2);
         gpibean.button.add(act);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("特级仙宠金丹(100金砖)");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("购买");
         act.setAct_id(1121);
         act.setP1(149);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(1103);
         act.setP1(149);
         act.setP2(2);
         gpibean.button.add(act);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("一级灵珠(40金砖)");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("购买");
         act.setAct_id(1121);
         act.setP1(131);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(1103);
         act.setP1(131);
         act.setP2(2);
         gpibean.button.add(act);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("二级灵珠(60金砖)");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("购买");
         act.setAct_id(1121);
         act.setP1(132);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(1103);
         act.setP1(132);
         act.setP2(2);
         gpibean.button.add(act);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("三级灵珠(80金砖)");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("购买");
         act.setAct_id(1121);
         act.setP1(133);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(1103);
         act.setP1(133);
         act.setP2(2);
         gpibean.button.add(act);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("四级灵珠(100金砖)");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("购买");
         act.setAct_id(1121);
         act.setP1(134);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(1103);
         act.setP1(134);
         act.setP2(2);
         gpibean.button.add(act);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("五级灵珠(120金砖)");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("购买");
         act.setAct_id(1121);
         act.setP1(135);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(1103);
         act.setP1(135);
         act.setP2(2);
         gpibean.button.add(act);
         tab.list.add(gpibean);
       }
       else
       {
         int g_count = TempLogic.getUserGold(ses.getRoleid());
         String now_g = "  " + g_count + "金砖";
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您现在拥有:");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent(now_g);
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("请选择支付方式:");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
         if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC"))) {
           int usercid = req.getCid();
           if (usercid == 10) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("神州行卡充值 ");
             gpibean.setAct_id(3100);
             gpibean.setP1(10);
             gpibean.setP2(50);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("联通卡充值   ");
             gpibean.setAct_id(3100);
             gpibean.setP1(16);
             gpibean.setP2(0);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             if (xyLogin_Logic.getVersionInfo(req.getSg_userid()).getVersionNum() >= 105) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("银联银行卡充值   ");
               gpibean.setAct_id(663);
               gpibean.setP1(30);
               gpibean.setP2(0);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             }
           }
           else if ((usercid == 1009) || (usercid == 1003) || (usercid == 1004))
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("神州行卡充值 ");
             gpibean.setAct_id(3100);
             gpibean.setP1(10);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("联通卡充值   ");
             gpibean.setAct_id(3100);
             gpibean.setP1(16);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("电信卡充值   ");
             gpibean.setAct_id(3100);
             gpibean.setP1(21);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("神州行卡充值 ");
             gpibean.setAct_id(3100);
             gpibean.setP1(10);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("联通卡充值   ");
             gpibean.setAct_id(3100);
             gpibean.setP1(16);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("电信卡充值   ");
             gpibean.setAct_id(3100);
             gpibean.setP1(21);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("神州行卡充值 ");
           gpibean.setAct_id(3011);
           gpibean.setP1(10);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("K币兑换    ");
           gpibean.setAct_id(3000);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("联通卡充值  ");
           gpibean.setAct_id(3011);
           gpibean.setP1(15);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if (SanGuoUtil.CARD_PAY_MPK)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("冒泡卡(新)  ");
             gpibean.setAct_id(3012);
             gpibean.setP1(10);
             gpibean.setP2(34);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("盛大卡充值  ");
           gpibean.setAct_id(3011);
           gpibean.setP1(11);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(20);
         gpibean.setContent("拥有金砖后您可以购买各种宝物,享受离恨天自动修炼,挖宝等功能,使您在西游的世界中尽情驰骋");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> commentary(SanguoRequest req, SanguoResponse rps, Session ses, ArrayList<Commentary> clist) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int userid = req.getP1();
     int type = req.getP3();
     String str = "";
     int aa = req.getP2();
     SiteBean site = User.getUserCurSite(ses.getSid());
     if ((type < 1) || (type > 2)) {
       type = 1;
     }
     ArrayList list = new ArrayList();
     if (type == 1)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("性格特点");
 
       String user_name = RoleLogic.getRoleName(userid);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(user_name + "(ID" + userid + ")" + "性格特点:");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(1021);
       gpibean.setP1(userid);
       tab.list.add(gpibean);
 
       int N = 0;
       if (clist.size() % 40 > 0)
       {
         N = clist.size() / 40;
         N++;
       } else {
         N = clist.size() / 40;
       }
 
       int pageid = req.getP5();
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(2001);
         gpibean.setP1(userid);
         gpibean.setP2(aa);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       int PAGE_COUNT = 40;
       int start = PAGE_COUNT * pageid;
 
       for (int i = start; (i < start + PAGE_COUNT) && (i < clist.size()); i++) {
         Commentary bean = (Commentary)clist.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(i + 1 + "." + bean.getCommentary() + "(");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getHot() + "票");
         gpibean.setAct_id(2002);
         gpibean.setP1(userid);
         gpibean.setP2(bean.getId());
         gpibean.setP3(aa);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(")");
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         boolean show_button = true;
         boolean show_99 = true;
         if (!CommentaryLogic.isVote(bean.getId(), ses.getRoleid())) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("赞同");
           gpibean.setAct_id(2003);
           gpibean.setP1(userid);
           gpibean.setP2(bean.getId());
           gpibean.setP3(aa);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           show_button = false;
           show_99 = false;
         }
 
         if (ses.getRoleid() == userid) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("删除");
           gpibean.setAct_id(2004);
           gpibean.setP1(userid);
           gpibean.setP2(bean.getId());
           gpibean.setP3(aa);
           if (show_button) {
             gpibean.setIs_NewLine(1);
           }
           else {
             gpibean.setIs_NewLine(0);
           }
           tab.list.add(gpibean);
           show_99 = false;
         }
 
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("评价说明:");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1.好友之间可以互相进行评价，建立新评价需要支付10金砖，删除某评价也需要支付10金砖");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2.其他玩家可以赞同某评价，无需费用，赞同越多的评价越靠前");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       if (SanGuoLogic.isMyFriend(ses.getRoleid(), userid)) {
         tab.setTitle("评价好友");
       }
       else if (userid == ses.getRoleid()) {
         tab.setTitle("评价自己");
       }
       else {
         tab.setTitle("评价对方");
       }
       tab.setAct_id(2001);
       tab.setP1(userid);
       tab.setP2(req.getP2());
       tab.setP3(2);
       tablist.add(tab);
     } else if (type == 2) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("性格特点");
       tab.setAct_id(2001);
       tab.setP1(userid);
       tab.setP2(req.getP2());
       tab.setP3(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(1);
       tab.setPage_style(3);
       if (SanGuoLogic.isMyFriend(ses.getRoleid(), userid)) {
         tab.setTitle("评价好友");
       }
       else if (userid == ses.getRoleid()) {
         tab.setTitle("评价自己");
       }
       else {
         tab.setTitle("评价对方");
       }
 
       String user_name = RoleLogic.getRoleName(userid);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(user_name + "(ID" + userid + ")性格特点");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入您的评价(长度6字内):");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(6);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定");
       gpibean.setAct_id(1046);
       gpibean.setP1(userid);
       gpibean.setP2(aa);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("评价说明:");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1.好友之间可以互相进行评价，建立新评价需要支付10金砖，删除某评价也需要支付10金砖");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2.其他玩家可以赞同某评价，无需费用，赞同越多的评价越靠前");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> skill(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int type = 0;
     String str = "";
     int pageid = req.getP5();
     SiteBean site = User.getUserCurSite(ses.getSid());
     for (int k = 0; k < 2; k++) {
       ArrayList<UserSkill> list = new ArrayList();
       if (k == 0) {
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(1);
         tab.setPage_style(3);
         tab.setTitle("拥有技能");
         list = SkillLogic.getRoleSkill(ses.getRoleid(), pageid, 100);
       } else {
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(1);
         tab.setPage_style(3);
         tab.setTitle("技能说明");
       }
       if (k == 0) {
         if (list.size() >= 100) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
 
           gpibean.setContent("更多");
           gpibean.setAct_id(2050);
           gpibean.setIs_NewLine(1);
           gpibean.setP1(k + 1);
           gpibean.setP5(pageid + 1);
           tab.list.add(gpibean);
         }
 
         if (pageid > 0) {
           if ((list.size() < 100) && (list.size() > 0)) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
 
             gpibean.setContent("更多");
             gpibean.setAct_id(2050);
             gpibean.setIs_NewLine(1);
             gpibean.setP1(k + 1);
             gpibean.setP5(pageid + 1);
             tab.list.add(gpibean);
           }
 
           if (list.size() == 0) {
             req.setP5(0);
           }
 
         }
 
         if (list.size() > 0) {
           for (UserSkill bean : list) {
             str = "";
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             if (bean.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING)
               str = bean.getName() + "(化境)";
             else {
               str = bean.getName() + "(" + bean.getGrade() + "级)";
             }
             gpibean.setContent(str);
             gpibean.setAct_id(2051);
             gpibean.setP1(bean.getSkillid());
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("熟练度:" + bean.getUseCount());
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             if (bean.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("消耗法力:一次" + SkillLogic.getHuaJingSkillNeedMp(User.getRoleType(ses.getSid()), bean.getGrade(), bean.getUseCount()));
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("消耗法力:一次" + SkillLogic.getSkillNeedMp(User.getRoleType(ses.getSid()), bean.getGrade(), bean.getUseCount()));
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             }
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("当前效果:" + SkillEffect.getCurSkillEffect(bean.getSkillid(), bean.getGrade(), bean.getUseCount(), bean.getEffecttype(), User.getRoleType(ses.getSid()), User.getMp(ses.getSid())));
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             int ap = User.getAp(ses.getSid());
 
             if (bean.getSkillid() == 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("加成效果:" + SanGuoUtil.floatToint(ap * 0.5F));
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             } else if (bean.getTypeid() == 2)
             {
               int mp_p = User.getMp_p(ses.getSid());
               if (mp_p > 320) {
                 mp_p = 320;
               }
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("慧根加成:" + Math.round(20.0F * (mp_p / 320.0F)) + "%");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             } else if (bean.getTypeid() == 3) {
               int mp_p = User.getMp_p(ses.getSid());
               String st = SkillEffect.getCurSkillEffect(bean.getSkillid(), 
                 bean.getGrade(), bean.getUseCount(), bean.getEffecttype(), User.getRoleType(ses.getSid()), 
                 User.getMp(ses.getSid()));
               int hurt = 0;
               try {
                 hurt = Integer.valueOf(st).intValue();
               } catch (Exception e) {
                 hurt = 0;
               }
               if (mp_p > 320) {
                 mp_p = 320;
               }
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("慧根加成:" + SanGuoUtil.floatToint(hurt * (0.2F * (mp_p / 320.0F))));
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             }
 
           }
 
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("你还没学到技能");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("每个技能共分5级,每级的熟练度上限为6000,熟练度总上限为30000.熟练度越高技能效果越明显.当玩家达到90级并且达到熟练度上限时则此技能达到化境阶段,技能效果达到巅峰.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("金刚技能介绍");
         gpibean.setAct_id(2055);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("仙人技能介绍");
         gpibean.setAct_id(2055);
         gpibean.setP1(2);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("妖魔技能介绍");
         gpibean.setAct_id(2055);
         gpibean.setP1(3);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> user_arming(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int type = 0;
     String str = "";
     SiteBean site = User.getUserCurSite(ses.getSid());
     for (int k = 0; k < 3; k++) {
       ArrayList list = new ArrayList();
       if (k == 0)
       {
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(1);
         tab.setPage_style(3);
         tab.setTitle("战斗能力");
       } else if (k == 1)
       {
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(1);
         tab.setPage_style(3);
         tab.setTitle("抗性说明");
         list = list = ArmingShopLogic.getShopArmingList(type, site.getId());
       }
       else {
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(1);
         tab.setPage_style(3);
         tab.setTitle("能力说明");
         list = list = ArmingShopLogic.getShopArmingList(type, site.getId());
       }
 
       if (k == 0) {
         Role role = RoleLogic.getRoleType(User.getRoleType(ses.getSid()));
         ArmingIncAttValueTemp incAtttemp = RoleLogic.getRoleOtherFightAtt(ses.getRoleid());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("命中率:" + Math.round((incAtttemp.getR_mz() + role.getMzl()) * 100.0F) + "%");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("暴击率:" + Math.round((incAtttemp.getR_bj() + role.getWlbjl()) * 100.0F) + "%");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("反击率:" + Math.round((incAtttemp.getR_fj() + role.getFjl()) * 100.0F) + "%");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("致命率:" + Math.round((incAtttemp.getR_zm() + role.getZml()) * 100.0F) + "%");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("法术暴:" + Math.round((incAtttemp.getR_mf() + role.getFsbjl()) * 100.0F) + "%");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("反震率:" + Math.round((incAtttemp.getR_fz() + role.getFzl()) * 100.0F) + "%");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("躲避率:" + Math.round((incAtttemp.getR_hb() + role.getDsl()) * 100.0F) + "%");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("抗物理:" + Math.round((incAtttemp.getK_wl() + role.getKwldj()) * 100.0F) + "%");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("连击率:" + Math.round((incAtttemp.getR_lj() + role.getLjl()) * 100.0F) + "%");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("连击数:2-" + Math.round(incAtttemp.getLj_count() + 4));
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("抗玄击:" + Math.round((incAtttemp.getK_xi() + role.getKxhp()) * 100.0F) + "%");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("抗定身:" + Math.round((incAtttemp.getK_wei() + role.getKwk()) * 100.0F) + "%");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("抗乱魂:" + Math.round((incAtttemp.getK_luan() + role.getKrl()) * 100.0F) + "%");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("抗封印:" + Math.round((incAtttemp.getK_feng() + role.getKfjn()) * 100.0F) + "%");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("抗飞砂:" + Math.round((incAtttemp.getK_fa() + role.getKfs()) * 100.0F) + "%");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("抗真火:" + Math.round((incAtttemp.getK_yao() + role.getKyh()) * 100.0F) + "%");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("抗雷霆:" + Math.round((incAtttemp.getK_ll() + role.getKll()) * 100.0F) + "%");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("抗万毒:" + Math.round((incAtttemp.getK_du() + role.getKd()) * 100.0F) + "%");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("抗舍生:" + Math.round((incAtttemp.getK_ss() + role.getKss()) * 100.0F) + "%");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       } else if (k == 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("金刚原始具有抗物理20;抗玄击5;抗舍生10");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("仙人原始具有抗定身10;抗乱魂10;抗封印10");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("妖魔原始具有抗飞砂10;抗真火10;抗雷霆10;抗万毒10");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("1.抗物理：可抵抗直接物理攻击,此抗性提高可降低玩家所受到的伤害.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("2.抗玄击：可抵抗如来神掌和佛光普照的效果,此抗性提高可降低玩家所受到的伤害.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("3.抗定身：可抵抗定身咒技能效果,此抗性提高可降低玩家中计几率.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("4.抗乱魂：可抵抗乱魂咒技能效果,此抗性提高可降低玩家中计几率.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("5.抗封印：可抵抗封印咒技能效果,此抗性提高可降低玩家中计几率.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("6.抗飞砂：可抵抗飞砂走石技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("7.抗真火：可抵抗三昧真火技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("8.抗雷霆：可抵抗雷霆万钧技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("9.抗万毒：可抵抗万毒攻心技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("10.抗舍生：可抵抗舍生取义技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("命中率:有效击中敌人的可能性,命中率越高越不容易失手");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("暴击率:暴击敌人时,可以打出平时正常攻击力1.5倍的伤害效果");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("致命率:此攻击出现时,可在自己常规攻击力基础上额外伤害敌人HP当前血量的20%.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("法暴率:出现法术暴击时，法术伤害能力为平时1.5倍");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("反震率:被攻击目标激发反震时,会使敌人受到跟自己一样的伤害");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("躲避率:躲避使敌人攻击落空的技能,此比例越高,敌人越容易打空");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> religion(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int type = req.getP1();
     if ((type < 1) || (type > 4)) {
       type = 1;
     }
     String str = "";
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     ArrayList list = new ArrayList();
     if (type == 1) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(2);
       tab.setPage_style(2);
       tab.setTitle("人数");
 
       boolean show_flag = false;
       MyReligion_Bean rb = ReligionLogic.getUserReligion(ses.getRoleid());
       int isMem = 0;
       if ((rb != null) && (rb.getStatus() >= 0))
       {
         isMem = 1;
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(rb.getName());
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(1196);
         act.setP1(rb.getId());
         act.setP2(1);
         gpibean.button.add(act);
 
         tab.list.add(gpibean);
       }
       else
       {
         show_flag = true;
       }
       list = ReligionLogic.getReligionList(type, isMem);
       if ((list == null) || (list.size() == 0))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("暂时无教派");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
       }
       else
       {
         int N = 0;
         if (list.size() % 40 > 0)
         {
           N = list.size() / 40;
           N++;
         } else {
           N = list.size() / 40;
         }
 
         int pageid = req.getP5();
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(1210);
           act.setP1(type);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
 
         for (int i = pageid * 40; (i < 40 + pageid * 40) && (i < list.size()); i++)
         {
           Religion_Bean bean = (Religion_Bean)list.get(i);
           String tmpStr = "";
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           switch (type)
           {
           case 1:
             tmpStr = "(" + bean.getMem_count() + "人)";
             break;
           case 2:
             tmpStr = "(" + bean.getR_hyd() + ")";
             break;
           case 3:
             tmpStr = "(" + bean.getCredit() + ")";
           }
 
           gpibean2.setContent(bean.getName() + tmpStr);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1196);
           act.setP1(bean.getId());
           act.setP2(1);
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("活力");
       tab.setAct_id(1210);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("声望");
       tab.setAct_id(1210);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("搜索");
       tab.setAct_id(1210);
       tab.setP1(4);
       tab.setP2(1);
       tablist.add(tab);
 
       if (SanGuoUtil.religion_invite) {
         type = 5;
         tab = new GLN_TAB();
         tab.setPage_id(4);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("受邀信息");
         tab.setAct_id(6142);
         tablist.add(tab);
       }
     }
     else if (type == 2) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("人数");
       tab.setAct_id(1210);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(2);
       tab.setPage_style(2);
       tab.setTitle("活力");
 
       boolean show_flag = false;
       MyReligion_Bean rb = ReligionLogic.getUserReligion(ses.getRoleid());
       int isMem = 0;
       if ((rb != null) && (rb.getStatus() >= 0))
       {
         isMem = 1;
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(rb.getName());
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(1196);
         act.setP1(rb.getId());
         act.setP2(1);
         gpibean.button.add(act);
 
         tab.list.add(gpibean);
       }
       else
       {
         show_flag = true;
       }
       list = ReligionLogic.getReligionList(type, isMem);
       if ((list == null) || (list.size() == 0))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("暂时无教派");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
       }
       else
       {
         int N = 0;
         if (list.size() % 40 > 0)
         {
           N = list.size() / 40;
           N++;
         } else {
           N = list.size() / 40;
         }
 
         int pageid = req.getP5();
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(1210);
           act.setP1(type);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
 
         for (int i = pageid * 40; (i < 40 + pageid * 40) && (i < list.size()); i++)
         {
           Religion_Bean bean = (Religion_Bean)list.get(i);
           String tmpStr = "";
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           switch (type)
           {
           case 1:
             tmpStr = "(" + bean.getMem_count() + "人)";
             break;
           case 2:
             tmpStr = "(" + bean.getR_hyd() + ")";
             break;
           case 3:
             tmpStr = "(" + bean.getCredit() + ")";
           }
 
           gpibean2.setContent(bean.getName() + tmpStr);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1196);
           act.setP1(bean.getId());
           act.setP2(1);
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("声望");
       tab.setAct_id(1210);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("搜索");
       tab.setAct_id(1210);
       tab.setP1(4);
       tab.setP2(1);
       tablist.add(tab);
 
       if (SanGuoUtil.religion_invite) {
         type = 5;
         tab = new GLN_TAB();
         tab.setPage_id(4);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("受邀信息");
         tab.setAct_id(6142);
         tablist.add(tab);
       }
     }
     else if (type == 3) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("人数");
       tab.setAct_id(1210);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("活力");
       tab.setAct_id(1210);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(2);
       tab.setPage_style(2);
       tab.setTitle("声望");
 
       boolean show_flag = false;
       MyReligion_Bean rb = ReligionLogic.getUserReligion(ses.getRoleid());
       int isMem = 0;
       if ((rb != null) && (rb.getStatus() >= 0))
       {
         isMem = 1;
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(rb.getName());
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(1196);
         act.setP1(rb.getId());
         act.setP2(1);
         gpibean.button.add(act);
 
         tab.list.add(gpibean);
       }
       else
       {
         show_flag = true;
       }
       list = ReligionLogic.getReligionList(type, isMem);
       if ((list == null) || (list.size() == 0))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("暂时无教派");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
       }
       else
       {
         int N = 0;
         if (list.size() % 40 > 0)
         {
           N = list.size() / 40;
           N++;
         } else {
           N = list.size() / 40;
         }
 
         int pageid = req.getP5();
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(1210);
           act.setP1(type);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
 
         for (int i = pageid * 40; (i < 40 + pageid * 40) && (i < list.size()); i++)
         {
           Religion_Bean bean = (Religion_Bean)list.get(i);
           String tmpStr = "";
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           switch (type)
           {
           case 1:
             tmpStr = "(" + bean.getMem_count() + "人)";
             break;
           case 2:
             tmpStr = "(" + bean.getR_hyd() + ")";
             break;
           case 3:
             tmpStr = "(" + bean.getCredit() + ")";
           }
 
           gpibean2.setContent(bean.getName() + tmpStr);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1196);
           act.setP1(bean.getId());
           act.setP2(1);
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("搜索");
       tab.setAct_id(1210);
       tab.setP1(4);
       tab.setP2(1);
       tablist.add(tab);
 
       if (SanGuoUtil.religion_invite) {
         type = 5;
         tab = new GLN_TAB();
         tab.setPage_id(4);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("受邀信息");
         tab.setAct_id(6142);
         tablist.add(tab);
       }
     }
     else if (type == 4) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("人数");
       tab.setAct_id(1210);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("活力");
       tab.setAct_id(1210);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("声望");
       tab.setAct_id(1210);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(1);
       tab.setPage_style(2);
       tab.setTitle("搜索");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("教派名称:");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(3);
       gpibean.setIs_NewLine(0);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("搜索");
       gpibean.setAct_id(1210);
       gpibean.setP1(4);
       gpibean.setIs_NewLine(0);
       tab.list.add(gpibean);
 
       String nr = req.getP_str1();
       if (nr != null) {
         nr = nr;
         nr = nr.trim();
       } else {
         nr = "";
       }
       if (req.getP2() != 1) {
         if (nr.equals("")) {
           RequestProcess.sendMsgBox(rps, "请输入搜索条件");
         } else {
           MyReligion_Bean rb = ReligionLogic.getUserReligion(ses.getRoleid());
           ArrayList religionList = ReligionLogic.getSearchReligion(nr, 6);
           if ((religionList != null) && (religionList.size() > 0)) {
             for (int i = 0; i < religionList.size(); i++) {
               Religion_Bean religionBean = (Religion_Bean)religionList.get(i);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent(religionBean.getName());
               gpibean.setAct_id(1196);
               gpibean.setP1(religionBean.getId());
               gpibean.setP2(7);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               if ((rb == null) || (rb.getStatus() == -1))
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("    ");
                 gpibean.setIs_NewLine(2);
                 tab.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("加入");
                 gpibean.setAct_id(1197);
                 gpibean.setP1(religionBean.getId());
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               }
             }
           }
           else
           {
             RequestProcess.sendMsgBox(rps, "没有该帮派");
           }
         }
 
       }
 
       tablist.add(tab);
 
       if (SanGuoUtil.religion_invite) {
         type = 5;
         tab = new GLN_TAB();
         tab.setPage_id(4);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("受邀信息");
         tab.setAct_id(6142);
         tablist.add(tab);
       }
 
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> religionpk(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int type = 0;
     String str = "";
     SiteBean site = User.getUserCurSite(ses.getSid());
     for (int k = 0; k < 3; k++) {
       ArrayList list = new ArrayList();
       if (k == 0) {
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(2);
         tab.setPage_style(3);
         tab.setTitle("入围列表");
       } else if (k == 1) {
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(1);
         tab.setPage_style(3);
         tab.setTitle("奖励说明");
       } else {
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(1);
         tab.setPage_style(3);
         tab.setTitle("比赛规则");
       }
       if (k != 0)
       {
         if (k == 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("丰厚的教派大战奖励!只要参与就有奖励");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("比赛奖品:");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("冠军教派:声望100,每人获得随机5级宝石或4级矿石1块,随机100%药品10个.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("亚军教派:声望80,每人获得随机4级宝石或3级矿石1块,随机70%药品10个.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("季军教派:声望50,每人获得随机3级宝石或2级矿石1块,随机10级药品10个.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("第四名:参加成员每人获得随机2级宝石或1级矿石1块,随机9级药品10个.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("淘汰赛奖品:");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("胜者组:参加成员每人获得随机1级宝石或1级矿石1块,随机8级药品10个.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("败者组:参加成员每人获得随机1级宝石或1级矿石1块,随机7级药品10个.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("额外奖励:将前3名教派的教主分配金丹改为各教派本周比赛累计获胜次数前10名成员,每人获得额外5本金丹奖励.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         } else if (k == 2) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("1.每周六20点进行第一轮淘汰赛,淘汰赛由教派按抽签配对进行厮杀.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("2.每周六21点进行第二轮淘汰赛,淘汰赛由教派按抽签配对进行厮杀.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("4.教派战开始的前10分钟为进场时间,后50分钟为战斗阶段,比赛进入战斗阶段后将无法再入场,比赛进行中退出赛场的判定为弃权,无法再进入赛场.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("5.比赛胜负的评断按哪方将另一方场内成员全部打败清空场地者为胜,如比赛到结束时双方都仍有人在战斗,则以剩余人数加胜利次数多的一方为胜方.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("6.每轮比赛每个玩家赢6次或败3次以后即无法再入场战斗,比赛中途退出场地的属于自动弃权,无法再进入赛场.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("7.赛场内设置前线和大本营,玩家可以根据战术需要将成员合理分配在前线或大本营,当我方有人在前线阻挡敌人,大本营即是安全场所,当我方前线无人或都在战斗状态时大本营会开放,敌人有可能杀入大本营攻击我方休息中的成员.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
       }
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> article_add_to_tab(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int pageid = req.getP5();
     int type = req.getP1();
     String str = "";
     if ((type < 1) || (type > 4))
       type = 1;
     ArrayList nlist1;
     if (type == 1) {
       ArrayList<MyGoodsBean> list = new ArrayList();
       str = "您暂时没有物品";
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(5);
       tab.setPage_style(2);
       tab.setTitle("物品");
       list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 1);
       ArrayList<MyGoodsBean> newlist = new ArrayList();
       newlist = Goods_Logic.getUserGoodsList(ses.getRoleid(), 4);
 
       ArrayList nlist = new ArrayList();
       for (MyGoodsBean bean : list) {
         if (bean.getPresent() == 0) {
           nlist.add(bean);
         }
       }
       list = new ArrayList(nlist);
 
       nlist1 = new ArrayList();
       for (MyGoodsBean bean : newlist) {
         if (bean.getPresent() == 0) {
           nlist1.add(bean);
         }
       }
       newlist = new ArrayList(nlist1);
 
       int N = 0;
       if (list.size() % 25 > 0)
       {
         N = list.size() / 25;
         N++;
       } else {
         N = list.size() / 25;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean.setP5(pageid + 1);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(67);
         act.setP1(type);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 25;
       int start = pAGE_COUNT * pageid;
 
       if ((list.size() == 0) && (newlist.size() == 0))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(str);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       else
       {
         int i = start;
         do
         {
           MyGoodsBean bean = (MyGoodsBean)list.get(i);
           if (bean.getPresent() == 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
 
             if (bean.getType() == 1)
               gpibean2.setType(12);
             else if (bean.getType() == 2)
               gpibean2.setType(22);
             else {
               gpibean2.setType(10);
             }
 
             gpibean2.setContent(bean.getName());
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
 
             gpibean2 = new GLN_Page_Item_Bean();
             gpibean2.setType(10);
             gpibean2.setContent("(" + bean.getNum() + "个)");
             gpibean2.setIs_NewLine(0);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("添加");
             act.setAct_id(68);
             act.setP1(bean.getId());
             act.setP2(1);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
 
             gpibean.setSrc_id(bean.getPic() + 200000);
             gpibean.setRoletype(0);
             gpibean.setName(bean.getName());
             gpibean.setDescr(bean.getDescr());
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
 
         for (; (i < start + pAGE_COUNT) && (i < newlist.size() + list.size()); i++)
         {
           MyGoodsBean bean = (MyGoodsBean)newlist.get(i - list.size());
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
 
           if (bean.getType() == 1)
             gpibean2.setType(12);
           else if (bean.getType() == 2)
             gpibean2.setType(22);
           else {
             gpibean2.setType(10);
           }
 
           gpibean2.setContent(bean.getName());
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
 
           gpibean2 = new GLN_Page_Item_Bean();
           gpibean2.setType(10);
           gpibean2.setContent("(" + bean.getNum() + "个)");
           gpibean2.setIs_NewLine(0);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("添加");
           act.setAct_id(68);
           act.setP1(bean.getId());
           act.setP2(1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
 
           gpibean.setSrc_id(bean.getPic() + 200000);
           gpibean.setRoletype(0);
           gpibean.setName(bean.getName());
           gpibean.setDescr(bean.getDescr());
           gpibean.setR(250);
           gpibean.setG(180);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("装备");
       tab.setAct_id(67);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("矿石");
       tab.setAct_id(67);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠");
       tab.setAct_id(67);
       tab.setP1(4);
       tablist.add(tab);
     }
     else
     {
       int pAGE_COUNT;
       if (type == 2) {
         ArrayList<Arming_Bean> list = new ArrayList();
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("物品");
         tab.setAct_id(67);
         tab.setP1(1);
         tablist.add(tab);
 
         str = "您暂时没有装备";
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(5);
         tab.setPage_style(2);
         tab.setTitle("装备");
         list = ArmingLogic.getInnUserArmingList(ses.getRoleid());
 
         ArrayList nlist = new ArrayList();
         for (Arming_Bean bean : list) {
           if ((bean.getIs_lock() == 0) && (bean.getBd_arming() == 0)) {
             nlist.add(bean);
           }
         }
         list = new ArrayList(nlist);
 
         int N = 0;
         if (list.size() % 25 > 0)
         {
           N = list.size() / 25;
           N++;
         } else {
           N = list.size() / 25;
         }
 
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(67);
           act.setP1(type);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
         pAGE_COUNT = 25;
         int start = pAGE_COUNT * pageid;
 
         if ((list == null) || (list.size() == 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(str);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
         else
         {
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             Arming_Bean bean = (Arming_Bean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(bean.getName() + "(" + bean.getLevel() + "级)");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("添加");
             act.setAct_id(68);
             act.setP1(bean.getId());
             act.setP2(2);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             int pic = 0;
             try {
               pic = Integer.valueOf(bean.getPic()).intValue();
             } catch (Exception e) {
               pic = 0;
             }
             gpibean.setShow(1);
             gpibean.setSrc_id(pic + 300000);
             gpibean.setRoletype(0);
             gpibean.setName(bean.getName());
             gpibean.setDescr(bean.getDesc());
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
 
         }
 
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("矿石");
         tab.setAct_id(67);
         tab.setP1(3);
         tablist.add(tab);
 
         type = 4;
         tab = new GLN_TAB();
         tab.setPage_id(4);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("仙宠");
         tab.setAct_id(67);
         tab.setP1(4);
         tablist.add(tab);
       } else if (type == 3) {
         ArrayList<MyGoodsBean> list = new ArrayList();
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("物品");
         tab.setAct_id(67);
         tab.setP1(1);
         tablist.add(tab);
 
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("装备");
         tab.setAct_id(67);
         tab.setP1(2);
         tablist.add(tab);
 
         str = "您暂时没有矿石";
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(5);
         tab.setPage_style(2);
         tab.setTitle("矿石");
         list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 5);
 
         ArrayList nlist = new ArrayList();
         for (MyGoodsBean bean : list) {
           if (bean.getPresent() == 0) {
             nlist.add(bean);
           }
         }
         list = new ArrayList(nlist);
 
         ArrayList list_Stone = ArmingLogic.getUserStoneList(ses.getRoleid());
         int N = 0;
         if ((list.size() + list_Stone.size()) % 25 > 0)
         {
           N = (list.size() + list_Stone.size()) / 25;
           N++;
         } else {
           N = (list.size() + list_Stone.size()) / 25;
         }
 
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean.setP5(pageid + 1);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(67);
           act.setP1(type);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
          pAGE_COUNT = 25;
         int start = pAGE_COUNT * pageid;
         int i = start;
         if ((list.size() == 0) && (list_Stone.size() == 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(str);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
         else
         {
           do
           {
             MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(bean.getName());
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
 
             gpibean2 = new GLN_Page_Item_Bean();
             gpibean2.setType(10);
             gpibean2.setContent("(" + bean.getNum() + "个)");
             gpibean2.setIs_NewLine(0);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("添加");
             act.setAct_id(68);
             act.setP1(bean.getId());
             act.setP2(5);
 
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(bean.getPic() + 200000);
             gpibean.setRoletype(0);
             gpibean.setName(bean.getName());
             gpibean.setDescr(bean.getDescr());
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
 
             i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
 
           for (; (i < start + pAGE_COUNT) && (i < list_Stone.size() + list.size()); i++)
           {
             StoneBean bean = (StoneBean)list_Stone.get(i - list.size());
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(bean.getLevel() + "级" + bean.getName() + "(" + StoneBean.XG_TYPE_NAME[bean.getK_type()] + bean.getK_Val() + ")");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("添加");
             act.setAct_id(68);
             act.setP1(bean.getId());
             act.setP2(3);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(bean.getType() + 201000);
             gpibean.setRoletype(0);
             gpibean.setName(bean.getName());
             gpibean.setDescr(" ");
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
 
         }
 
         tablist.add(tab);
 
         type = 4;
         tab = new GLN_TAB();
         tab.setPage_id(4);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("仙宠");
         tab.setAct_id(67);
         tab.setP1(4);
         tablist.add(tab);
       } else if (type == 4) {
         ArrayList list = new ArrayList();
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("物品");
         tab.setAct_id(67);
         tab.setP1(1);
         tablist.add(tab);
 
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("装备");
         tab.setAct_id(67);
         tab.setP1(2);
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("矿石");
         tab.setAct_id(67);
         tab.setP1(3);
         tablist.add(tab);
 
         str = "您暂时没有仙宠";
         type = 4;
         tab = new GLN_TAB();
         tab.setPage_id(4);
         tab.setPage_type(5);
         tab.setPage_style(2);
         tab.setTitle("仙宠");
         list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
 
         int N = 0;
         if (list.size() % 25 > 0)
         {
           N = list.size() / 25;
           N++;
         } else {
           N = list.size() / 25;
         }
 
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean.setP5(pageid + 1);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(67);
           act.setP1(type);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
          pAGE_COUNT = 25;
         int start = pAGE_COUNT * pageid;
 
         if (list.size() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(str);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
           tab.list.add(gpibean);
         }
         else
         {
           int count = 0;
           for (int i = 0; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             CortegeBean bean = (CortegeBean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("(" + bean.getLvl() + "级)" + bean.getName());
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("添加");
             act.setAct_id(68);
             act.setP1(bean.getId());
             act.setP2(4);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             int ap = Formulary.calcNpcMaxAp(bean.getId(), bean.getLvl(), bean.getAp_p(), bean.getCzl(), bean.getAp_ini());
             int sp = Formulary.calcNpcMaxSp(bean.getId(), bean.getCzl(), bean.getSp_p(), bean.getSp_ini());
             int df = Formulary.calcNpcDf(bean.getHp_p(), bean.getLvl());
 
             gpibean.setSrc_id(bean.getResourceid() + 2200000);
             gpibean.setRoletype(bean.getRoletype());
             gpibean.setName(bean.getName());
             gpibean.setDescr(" 血:" + bean.getHp() + "\n\r 法:" + bean.getMp() + "\n\r 攻:" + ap + "\n\r 防:" + df + "\n\r 速:" + sp);
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
 
         }
 
         tablist.add(tab);
       }
 
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> pick_or_save_cortege(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int pageid = req.getP5();
     int type = req.getP1();
     String str = "";
     if ((type < 1) || (type > 2)) {
       type = 1;
     }
 
     if (type == 1) {
       ArrayList list = new ArrayList();
       str = "您暂时没有可留守的仙宠";
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(5);
       tab.setPage_style(9);
       tab.setTitle("仙宠留守");
 
       list = InnLogic.getPlayerCortege(ses.getRoleid(), 0, 0);
 
       int N = 0;
       if (list.size() % 25 > 0)
       {
         N = list.size() / 25;
         N++;
       } else {
         N = list.size() / 25;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1480);
         act.setP1(1);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 25;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(str);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
         tab.list.add(gpibean);
       }
       else
       {
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           CortegeBean bean = (CortegeBean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("(" + bean.getLvl() + "级)" + bean.getName());
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("留守");
           act.setAct_id(1485);
           act.setP1(bean.getId());
           act.setP2(1);
           gpibean.button.add(act);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1009);
           act.setP1(bean.getId());
           act.setP4(13);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           int ap = Formulary.calcNpcMaxAp(bean.getId(), bean.getLvl(), bean.getAp_p(), bean.getCzl(), bean.getAp_ini());
           int sp = Formulary.calcNpcMaxSp(bean.getId(), bean.getCzl(), bean.getSp_p(), bean.getSp_ini());
           int df = Formulary.calcNpcDf(bean.getHp_p(), bean.getLvl());
 
           gpibean.setSrc_id(bean.getResourceid() + 2200000);
           gpibean.setRoletype(bean.getRoletype());
           gpibean.setName(bean.getName());
           gpibean.setDescr(" 血:" + bean.getHp() + "\n\r 法:" + bean.getMp() + "\n\r 攻:" + ap + "\n\r 防:" + df + "\n\r 速:" + sp);
           gpibean.setR(250);
           gpibean.setG(180);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
       }
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠招领");
       tab.setAct_id(1480);
       tab.setP1(2);
       tablist.add(tab);
     }
     else if (type == 2) {
       ArrayList list = new ArrayList();
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠留守");
       tab.setAct_id(1480);
       tab.setP1(1);
       tablist.add(tab);
 
       str = "您暂时没有可招领的仙宠";
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(5);
       tab.setPage_style(9);
       tab.setTitle("仙宠招领");
       list = InnLogic.getPlayerCortege(ses.getRoleid(), 2);
 
       int N = 0;
       if (list.size() % 25 > 0)
       {
         N = list.size() / 25;
         N++;
       } else {
         N = list.size() / 25;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean.setP5(pageid + 1);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1480);
         act.setP1(2);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 25;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(str);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
         tab.list.add(gpibean);
       }
       else
       {
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           CortegeBean bean = (CortegeBean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("(" + bean.getLvl() + "级)" + bean.getName());
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("招领");
           act.setAct_id(1486);
           act.setP1(bean.getId());
           act.setP2(1);
           gpibean.button.add(act);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1009);
           act.setP1(bean.getId());
           act.setP4(14);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           int ap = Formulary.calcNpcMaxAp(bean.getId(), bean.getLvl(), bean.getAp_p(), bean.getCzl(), bean.getAp_ini());
           int sp = Formulary.calcNpcMaxSp(bean.getId(), bean.getCzl(), bean.getSp_p(), bean.getSp_ini());
           int df = Formulary.calcNpcDf(bean.getHp_p(), bean.getLvl());
 
           gpibean.setSrc_id(bean.getResourceid() + 2200000);
           gpibean.setRoletype(bean.getRoletype());
           gpibean.setName(bean.getName());
           gpibean.setDescr(" 血:" + bean.getHp() + "\n\r 法:" + bean.getMp() + "\n\r 攻:" + ap + "\n\r 防:" + df + "\n\r 速:" + sp);
           gpibean.setR(250);
           gpibean.setG(180);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> send_home_skill_house(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int type = 0;
     String str = "";
     SiteBean site = User.getUserCurSite(ses.getSid());
     for (int k = 0; k < 2; k++) {
       ArrayList list = new ArrayList();
       if (k == 0)
       {
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(1);
         tab.setPage_style(9);
         tab.setTitle("修炼灵珠");
       }
       else {
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(1);
         tab.setPage_style(9);
         tab.setTitle("修炼灵珠说明");
       }
 
       if (k == 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("注意事项：雇佣童子之后才可以享受免费寄存物品装备和仙宠待遇,还可以修炼灵珠哦亲.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
 
         if (hb != null) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您当前的童子等级是" + hb.getLevel() + "级(" + hb.getName() + ")");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
 
         int l_time = HouseLogic.getUser_Skill_XL_Time(ses.getRoleid());
 
         if (l_time > 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("您正在修炼当中,不能重新设置修炼.本次修炼还需" + l_time + "分钟.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("请选择要修炼的灵珠:");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent("一级灵珠");
           gpibean.setAct_id(1514);
           gpibean.setP1(1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent("二级灵珠");
           gpibean.setAct_id(1514);
           gpibean.setP1(2);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent("三级灵珠");
           gpibean.setAct_id(1514);
           gpibean.setP1(3);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent("四级灵珠");
           gpibean.setAct_id(1514);
           gpibean.setP1(4);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent("五级灵珠");
           gpibean.setAct_id(1514);
           gpibean.setP1(5);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("注意事项：雇佣童子之后才可以享受免费寄存物品装备和仙宠待遇,还可以修炼灵珠哦亲.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("1.玩家可以通过在密室中闭关来产生灵珠,设置好需要修炼技能的级别和数量,修炼灵珠会消耗对应级别所需要的金砖和闭关时间.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("2.设置后即开始闭关修炼,所设定的修炼内容开始启动倒计时,待本次修炼所需时间完成则可获取本次修炼的灵珠.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("3.每颗灵珠可增加对应级别的技能熟练度100.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("4.修炼得到的灵珠可以自己使用也可以出售盈利,修炼熟练度所产生的金砖消耗远低于实战中所需要消耗的药品支出,因此有很大获利可能为雇佣了童子的人带来盈利可能.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> send_home_ywt_house(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int type = 0;
     String str = "";
     SiteBean site = User.getUserCurSite(ses.getSid());
     for (int k = 0; k < 2; k++) {
       ArrayList list = new ArrayList();
       if (k == 0)
       {
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(1);
         tab.setPage_style(9);
         tab.setTitle("修炼金丹");
       }
       else {
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(1);
         tab.setPage_style(9);
         tab.setTitle("修炼金丹说明");
       }
 
       if (k == 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("注意事项：雇佣童子之后才可以享受免费寄存物品装备和仙宠待遇,还可以修炼灵珠和金丹.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
 
         if (hb != null) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您当前的童子等级是" + hb.getLevel() + "级(" + hb.getName() + ")");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
         int t = HouseLogic.getUser_ywt_XL_Time(ses.getRoleid());
         if (t >= 0)
         {
           int cid = HouseLogic.getUserYWTXL_cortegeid(ses.getRoleid());
           CortegeBean cbean = CortegeLogic.getCortegeByID_Buf(cid);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("您正在修炼当中,不能重新设置修炼.本次修炼还需" + t + "分钟.");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("您正在修炼的仙宠为:" + cbean.getName());
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("请选择要修炼的仙宠:");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
           if (list.size() > 0) {
             for (int i = 0; i < list.size(); i++) {
               CortegeBean bean = (CortegeBean)list.get(i);
               if ((bean.getSort() < 5) && (bean.getPos() == 0))
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("(" + NPCLogic.getNpcSort(bean.getSort()).getName() + ")" + bean.getName());
                 gpibean.setIs_NewLine(1);
                 tab.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("    ");
                 gpibean.setIs_NewLine(2);
                 tab.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("选择");
                 gpibean.setAct_id(1518);
                 gpibean.setP1(bean.getId());
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               }
             }
           }
           else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("你没有可修炼的仙宠");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
         }
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("1.玩家如将童子升至3级金童级别将可使用丹炉,并通过丹炉来给仙宠修炼金丹,修炼金丹会消耗对应级别所需要的金砖和时间.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("2.散仙可修炼初级仙宠金丹,金仙可修炼高级仙宠金丹.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("3.每修炼出一颗金丹，对仙宠使用后可使仙宠获得当前级别100次战斗标准经验值.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("4.得到的金丹可以自己使用也可以出售盈利,修炼所产生的金砖消耗远低于实战中所需要消耗的药品支出,因此有很大获利空间为雇佣童子的人带来盈利可能.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> shanhaijing(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int pageid = req.getP5();
     int type = req.getP1();
     int order_type = req.getP2();
     String str = "";
     if ((type < 1) || (type > 4)) {
       type = 1;
     }
     if ((order_type < 1) || (order_type > 5)) {
       order_type = 1;
     }
 
     if (type == 1) {
       ArrayList list = new ArrayList();
       str = "您暂时没有可留守的仙宠";
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(5);
       tab.setPage_style(3);
       tab.setTitle("仙宠");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       String ss = "";
       if (order_type == 1)
         ss = "成长";
       else if (order_type == 2)
         ss = "气血";
       else if (order_type == 3)
         ss = "法力";
       else if (order_type == 4)
         ss = "攻击";
       else if (order_type == 5) {
         ss = "速度";
       }
       gpibean2.setContent("点击设置排序(" + ss + ")");
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("成长");
       act.setAct_id(6200);
       act.setP1(type);
       act.setP2(1);
       gpibean.button.add(act);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("气血");
       act.setAct_id(6200);
       act.setP1(type);
       act.setP2(2);
       gpibean.button.add(act);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("法力");
       act.setAct_id(6200);
       act.setP1(type);
       act.setP2(3);
       gpibean.button.add(act);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("攻击");
       act.setAct_id(6200);
       act.setP1(type);
       act.setP2(4);
       gpibean.button.add(act);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("速度");
       act.setAct_id(6200);
       act.setP1(type);
       act.setP2(5);
       gpibean.button.add(act);
 
       gpibean.setShow(1);
       gpibean.setSrc_id(0);
       gpibean.setRoletype(0);
       gpibean.setName(" ");
       gpibean.setDescr(" 排序方法有\n\r 成长\n\r 气血\n\r 法力\n\r 攻击\n\r 速度\n\r 当前排序(" + ss + ")");
       gpibean.setR(0);
       gpibean.setG(0);
       gpibean.setB(0);
 
       tab.list.add(gpibean);
 
       list = new ArrayList();
       list = CortegeLogic.getshanhaijing(ses.getRoleid(), 5, order_type);
 
       if (list.size() == 0)
       {
         RequestProcess.sendMsgBox(rps, "暂时没有仙宠");
       }
       else
       {
         int N = 0;
         if (list.size() % 10 > 0)
         {
           N = list.size() / 10;
           N++;
         } else {
           N = list.size() / 10;
         }
 
         if (pageid >= N) {
           pageid = 0;
         }
 
         int pAGE_COUNT = 10;
         int start = pAGE_COUNT * pageid;
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           CortegeBean bean = (CortegeBean)list.get(i);
           if (bean.getUntake() == 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(23);
             if (order_type == 1)
               gpibean2.setContent(bean.getName() + "(" + bean.getMin_czl() + "-" + bean.getMax_czl() + ")");
             else if (order_type == 2)
               gpibean2.setContent(bean.getName() + "(" + bean.getMin_hp() + "-" + bean.getMax_hp() + ")");
             else if (order_type == 3)
               gpibean2.setContent(bean.getName() + "(" + bean.getMin_mp() + "-" + bean.getMax_mp() + ")");
             else if (order_type == 4)
               gpibean2.setContent(bean.getName() + "(" + bean.getMin_ap() + "-" + bean.getMax_ap() + ")");
             else if (order_type == 5) {
               gpibean2.setContent(bean.getName() + "(" + bean.getMin_sp() + "-" + bean.getMax_sp() + ")");
             }
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(6201);
             act.setP1(bean.getLvl());
             act.setP2(bean.getNpc_id());
             act.setP3(bean.getLvl());
             act.setP4(bean.getSort());
             act.setP5(pageid);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(bean.getResourceid() + 2200000);
             gpibean.setRoletype(bean.getRoletype());
             gpibean.setName(bean.getName());
             gpibean.setDescr(" ");
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(bean.getName() + "(?-?)");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(6201);
             act.setP1(bean.getLvl());
             act.setP2(bean.getNpc_id());
             act.setP3(bean.getLvl());
             act.setP4(bean.getSort());
             act.setP5(pageid);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(bean.getResourceid() + 2200000);
             gpibean.setRoletype(bean.getRoletype());
             gpibean.setName(bean.getName());
             gpibean.setDescr(" ");
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
 
         }
 
         if (N > 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean.setP5(pageid + 1);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(6200);
           act.setP1(type);
           act.setP2(order_type);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("散仙");
       tab.setAct_id(6200);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("金仙");
       tab.setAct_id(6200);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("收妖壶");
       tab.setAct_id(6200);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("金仙馆");
       tab.setAct_id(5517);
       tab.setP1(1);
       tablist.add(tab);
     } else if (type == 2) {
       ArrayList list = new ArrayList();
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠");
       tab.setAct_id(6200);
       tab.setP1(1);
       tablist.add(tab);
 
       str = "您暂时没有可招领的仙宠";
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(5);
       tab.setPage_style(3);
       tab.setTitle("散仙");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       String ss = "";
       if (order_type == 1)
         ss = "成长";
       else if (order_type == 2)
         ss = "气血";
       else if (order_type == 3)
         ss = "法力";
       else if (order_type == 4)
         ss = "攻击";
       else if (order_type == 5) {
         ss = "速度";
       }
       gpibean2.setContent("点击设置排序");
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("成长");
       act.setAct_id(6200);
       act.setP1(type);
       act.setP2(1);
       gpibean.button.add(act);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("气血");
       act.setAct_id(6200);
       act.setP1(type);
       act.setP2(2);
       gpibean.button.add(act);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("法力");
       act.setAct_id(6200);
       act.setP1(type);
       act.setP2(3);
       gpibean.button.add(act);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("攻击");
       act.setAct_id(6200);
       act.setP1(type);
       act.setP2(4);
       gpibean.button.add(act);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("速度");
       act.setAct_id(6200);
       act.setP1(type);
       act.setP2(5);
       gpibean.button.add(act);
 
       gpibean.setShow(1);
       gpibean.setSrc_id(0);
       gpibean.setRoletype(0);
       gpibean.setName(" ");
       gpibean.setDescr(" ");
       gpibean.setR(0);
       gpibean.setG(0);
       gpibean.setB(0);
 
       tab.list.add(gpibean);
 
       list = new ArrayList();
       list = CortegeLogic.getshanhaijing(ses.getRoleid(), 4, order_type);
 
       if (list.size() == 0)
       {
         RequestProcess.sendMsgBox(rps, "暂时没有仙宠");
       }
       else
       {
         int N = 0;
         if (list.size() % 10 > 0)
         {
           N = list.size() / 10;
           N++;
         } else {
           N = list.size() / 10;
         }
 
         if (pageid >= N) {
           pageid = 0;
         }
 
         int pAGE_COUNT = 10;
         int start = pAGE_COUNT * pageid;
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           CortegeBean bean = (CortegeBean)list.get(i);
           if (bean.getUntake() == 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(23);
             if (order_type == 1)
               gpibean2.setContent(bean.getName() + "(" + bean.getMin_czl() + "-" + bean.getMax_czl() + ")");
             else if (order_type == 2)
               gpibean2.setContent(bean.getName() + "(" + bean.getMin_hp() + "-" + bean.getMax_hp() + ")");
             else if (order_type == 3)
               gpibean2.setContent(bean.getName() + "(" + bean.getMin_mp() + "-" + bean.getMax_mp() + ")");
             else if (order_type == 4)
               gpibean2.setContent(bean.getName() + "(" + bean.getMin_ap() + "-" + bean.getMax_ap() + ")");
             else if (order_type == 5) {
               gpibean2.setContent(bean.getName() + "(" + bean.getMin_sp() + "-" + bean.getMax_sp() + ")");
             }
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(6201);
             act.setP1(bean.getLvl());
             act.setP2(bean.getNpc_id());
             act.setP3(bean.getLvl());
             act.setP4(bean.getSort());
             act.setP5(pageid);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(bean.getResourceid() + 2200000);
             gpibean.setRoletype(bean.getRoletype());
             gpibean.setName(bean.getName());
             gpibean.setDescr(" ");
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(bean.getName() + "(?-?)");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(6201);
             act.setP1(bean.getLvl());
             act.setP2(bean.getNpc_id());
             act.setP3(bean.getLvl());
             act.setP4(bean.getSort());
             act.setP5(pageid);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(bean.getResourceid() + 2200000);
             gpibean.setRoletype(bean.getRoletype());
             gpibean.setName(bean.getName());
             gpibean.setDescr(" ");
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
 
         }
 
         if (N > 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean.setP5(pageid + 1);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(6200);
           act.setP1(type);
           act.setP2(order_type);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("金仙");
       tab.setAct_id(6200);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("收妖壶");
       tab.setAct_id(6200);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("金仙馆");
       tab.setAct_id(5517);
       tab.setP1(1);
       tablist.add(tab);
     } else if (type == 3) {
       ArrayList list = new ArrayList();
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠");
       tab.setAct_id(6200);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("散仙");
       tab.setAct_id(6200);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(5);
       tab.setPage_style(3);
       tab.setTitle("金仙");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       String ss = "";
       if (order_type == 1)
         ss = "成长";
       else if (order_type == 2)
         ss = "气血";
       else if (order_type == 3)
         ss = "法力";
       else if (order_type == 4)
         ss = "攻击";
       else if (order_type == 5) {
         ss = "速度";
       }
       gpibean2.setContent("点击设置排序");
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("成长");
       act.setAct_id(6200);
       act.setP1(type);
       act.setP2(1);
       gpibean.button.add(act);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("气血");
       act.setAct_id(6200);
       act.setP1(type);
       act.setP2(2);
       gpibean.button.add(act);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("法力");
       act.setAct_id(6200);
       act.setP1(type);
       act.setP2(3);
       gpibean.button.add(act);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("攻击");
       act.setAct_id(6200);
       act.setP1(type);
       act.setP2(4);
       gpibean.button.add(act);
 
       act = new GLN_List_Page_Item_Bean();
       act.setName("速度");
       act.setAct_id(6200);
       act.setP1(type);
       act.setP2(5);
       gpibean.button.add(act);
 
       gpibean.setShow(1);
       gpibean.setSrc_id(0);
       gpibean.setRoletype(0);
       gpibean.setName(" ");
       gpibean.setDescr(" ");
       gpibean.setR(0);
       gpibean.setG(0);
       gpibean.setB(0);
 
       tab.list.add(gpibean);
 
       list = new ArrayList();
       list = CortegeLogic.getshanhaijing(ses.getRoleid(), 3, order_type);
 
       if (list.size() == 0)
       {
         RequestProcess.sendMsgBox(rps, "暂时没有仙宠");
       }
       else
       {
         int N = 0;
         if (list.size() % 10 > 0)
         {
           N = list.size() / 10;
           N++;
         } else {
           N = list.size() / 10;
         }
 
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean.setP5(pageid + 1);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(6200);
           act.setP1(type);
           act.setP2(order_type);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
         int pAGE_COUNT = 10;
         int start = pAGE_COUNT * pageid;
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           CortegeBean bean = (CortegeBean)list.get(i);
           if (bean.getUntake() == 0) {
             String name = bean.getName();
             if (name.indexOf("元神") != -1) {
               name = name.substring(0, name.indexOf("元神"));
             }
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(23);
             if (order_type == 1)
               gpibean2.setContent(name + "(" + bean.getMin_czl() + "-" + bean.getMax_czl() + ")");
             else if (order_type == 2)
               gpibean2.setContent(name + "(" + bean.getMin_hp() + "-" + bean.getMax_hp() + ")");
             else if (order_type == 3)
               gpibean2.setContent(name + "(" + bean.getMin_mp() + "-" + bean.getMax_mp() + ")");
             else if (order_type == 4)
               gpibean2.setContent(name + "(" + bean.getMin_ap() + "-" + bean.getMax_ap() + ")");
             else if (order_type == 5) {
               gpibean2.setContent(name + "(" + bean.getMin_sp() + "-" + bean.getMax_sp() + ")");
             }
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(6201);
             act.setP1(bean.getLvl());
             act.setP2(bean.getNpc_id());
             act.setP3(bean.getLvl());
             act.setP4(bean.getSort());
             act.setP5(pageid);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(bean.getResourceid() + 2200000);
             gpibean.setRoletype(bean.getRoletype());
             gpibean.setName(bean.getName());
             gpibean.setDescr(" ");
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(bean.getName() + "(?-?)");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(6201);
             act.setP1(bean.getLvl());
             act.setP2(bean.getNpc_id());
             act.setP3(bean.getLvl());
             act.setP4(bean.getSort());
             act.setP5(pageid);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(bean.getResourceid() + 2200000);
             gpibean.setRoletype(bean.getRoletype());
             gpibean.setName(bean.getName());
             gpibean.setDescr(" ");
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
 
         }
 
         if (N > 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean.setP5(pageid + 1);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(6200);
           act.setP1(type);
           act.setP2(order_type);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
       }
 
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("收妖壶");
       tab.setAct_id(6200);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("金仙馆");
       tab.setAct_id(5517);
       tab.setP1(1);
       tablist.add(tab);
     } else if (type == 4) {
       ArrayList list = new ArrayList();
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠");
       tab.setAct_id(6200);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("散仙");
       tab.setAct_id(6200);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("金仙");
       tab.setAct_id(6200);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("收妖壶");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("目前收录");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("收录");
       gpibean.setAct_id(6203);
       gpibean.setIs_NewLine(0);
       tab.list.add(gpibean);
 
       list = new ArrayList();
       list = CortegeLogic.getshanhaijing(ses.getRoleid(), 5);
       int count = 0;
       int count2 = 0;
       for (int i = 0; i < list.size(); i++)
       {
         CortegeBean bean = (CortegeBean)list.get(i);
         if (bean.getUntake() == 0)
           count++;
         else {
           count2++;
         }
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("仙宠" + count + "/" + count2 + "个");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       String ss = "";
       ss = getPrizeinfo(1, count, count2, ses);
       int id = ss.indexOf("再收集");
       if ((id == -1) && (ss.indexOf("本期仙宠图鉴收录完毕") == -1)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("领奖");
         gpibean.setAct_id(6204);
         gpibean.setP1(1);
         gpibean.setP2(count);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(ss);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
       list = new ArrayList();
       count = 0;
       count2 = 0;
       list = CortegeLogic.getshanhaijing(ses.getRoleid(), 4);
       for (int i = 0; i < list.size(); i++)
       {
         CortegeBean bean = (CortegeBean)list.get(i);
         if (bean.getUntake() == 0)
           count++;
         else {
           count2++;
         }
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("散仙" + count + "/" + count2 + "个");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       ss = getPrizeinfo(2, count, count2, ses);
 
       id = ss.indexOf("再收集");
       if ((id == -1) && (ss.indexOf("本期散仙图鉴收录完毕") == -1)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("领奖");
         gpibean.setAct_id(6204);
         gpibean.setP1(2);
         gpibean.setP2(count);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(ss);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
       list = new ArrayList();
       count = 0;
       count2 = 0;
       list = CortegeLogic.getshanhaijing(ses.getRoleid(), 3);
       for (int i = 0; i < list.size(); i++)
       {
         CortegeBean bean = (CortegeBean)list.get(i);
         if (bean.getUntake() == 0)
           count++;
         else {
           count2++;
         }
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("金仙" + count + "/" + count2 + "个");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       ss = getPrizeinfo(3, count, count2, ses);
 
       id = ss.indexOf("再收集");
       if ((id == -1) && (ss.indexOf("金仙图鉴收集奖励领取完成") == -1)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("领奖");
         gpibean.setAct_id(6204);
         gpibean.setP1(3);
         gpibean.setP2(count);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(ss);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("全部奖励列表");
       gpibean.setAct_id(6205);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("金仙馆");
       tab.setAct_id(5517);
       tab.setP1(1);
       tablist.add(tab);
     }
 
     return tablist;
   }
   public static String getPrizeinfo(int type, int count, int count2, Session ses) {
     String str = "";
     int id = CortegeLogic.getPrizeType(ses.getRoleid(), type);
     if (type == 1) {
       if ((count >= 0) && (id <= 0) && (count < 10))
         str = "再收集" + (10 - count) + "个普通仙宠即可领取奖励：收妖银葫1个";
       else if ((count >= 10) && (id == 0))
         str = "可领取收妖银葫1个";
       else if ((count >= 10) && (id <= 1) && (count < 15))
         str = "再收集" + (15 - count) + "个普通仙宠即可领取奖励：收妖银葫1个";
       else if ((count >= 15) && (id == 1))
         str = "可领取收妖银葫1个";
       else if ((count >= 15) && (id <= 2) && (count < 20))
         str = "再收集" + (20 - count) + "个普通仙宠即可领取奖励：随机散仙1个";
       else if ((count >= 20) && (id == 2))
         str = "可领取随机散仙1个";
       else if ((count >= 20) && (id <= 3) && (count < 25))
         str = "再收集" + (25 - count) + "个普通仙宠即可领取奖励：收妖银葫1个";
       else if ((count >= 25) && (id == 3))
         str = "可领取收妖银葫1个";
       else if ((count >= 25) && (id <= 4) && (count < 30))
         str = "再收集" + (30 - count) + "个普通仙宠即可领取奖励：随机散仙1个";
       else if ((count >= 30) && (id == 4))
         str = "可领取随机散仙1个";
       else if ((count >= 30) && (id <= 5) && (count < 35))
         str = "再收集" + (35 - count) + "个普通仙宠即可领取奖励：收妖银葫1个";
       else if ((count >= 35) && (id == 5))
         str = "可领取收妖银葫1个";
       else if ((count >= 35) && (id <= 6) && (count < 40))
         str = "再收集" + (40 - count) + "个普通仙宠即可领取奖励：随机散仙1个";
       else if ((count >= 40) && (id == 6))
         str = "可领取随机散仙1个";
       else if ((count >= 40) && (id <= 7) && (count < 50))
         str = "再收集" + (50 - count) + "个普通仙宠即可领取奖励：收妖银葫1个";
       else if ((count >= 50) && (id == 7))
         str = "可领取收妖银葫1个";
       else if ((count >= 50) && (id <= 8) && (count < 60))
         str = "再收集" + (60 - count) + "个普通仙宠即可领取奖励：随机散仙1个";
       else if ((count >= 60) && (id == 8))
         str = "可领取随机散仙1个";
       else if ((count >= 60) && (id <= 9) && (count < 70))
         str = "再收集" + (70 - count) + "个普通仙宠即可领取奖励：收妖银葫1个";
       else if ((count >= 70) && (id == 9))
         str = "可领取收仙金葫1个";
       else if ((count >= 70) && (id <= 10) && (count < 80))
         str = "再收集" + (80 - count) + "个普通仙宠即可领取奖励：随机散仙1个";
       else if ((count >= 80) && (id == 10))
         str = "可领取随机散仙1个";
       else if ((count >= 80) && (id <= 11) && (count < 90))
         str = "再收集" + (90 - count) + "个普通仙宠即可领取奖励：收妖银葫1个";
       else if ((count >= 90) && (id == 11))
         str = "可领取收妖银葫1个";
       else if ((count >= 90) && (id <= 12) && (count < 100))
         str = "再收集" + (100 - count) + "个普通仙宠即可领取奖励：随机散仙1个";
       else if ((count >= 100) && (id == 12))
         str = "可领取随机散仙1个";
       else {
         str = "您的仙宠图鉴已经收录完全";
       }
 
       if ((count == 99) && (id == 11))
         str = "本期仙宠图鉴收录完毕，请耐心等待下一批仙宠开放。";
     }
     else if (type == 2) {
       if ((count >= 0) && (id <= 0) && (count < 5))
         str = "再收集" + (5 - count) + "个散仙即可领取奖励：图鉴所不具备的随机散仙1个";
       else if ((count >= 5) && (id == 0))
         str = "可领取图鉴所不具备的随机散仙1个";
       else if ((count >= 5) && (id <= 1) && (count < 10))
         str = "再收集" + (10 - count) + "个散仙即可领取奖励：随机金仙1个";
       else if ((count >= 10) && (id == 1))
         str = "可领取随机金仙1个";
       else if ((count >= 10) && (id <= 2) && (count < 15))
         str = "再收集" + (15 - count) + "个散仙即可领取奖励：图鉴所不具备的随机散仙1个";
       else if ((count >= 15) && (id == 2))
         str = "可领取图鉴所不具备的随机散仙1个";
       else if ((count >= 15) && (id <= 3) && (count < 20))
         str = "再收集" + (20 - count) + "个散仙即可领取奖励：随机金仙1个";
       else if ((count >= 20) && (id == 3))
         str = "可领取随机金仙1个";
       else if ((count >= 20) && (id <= 4) && (count < 25))
         str = "再收集" + (25 - count) + "个散仙即可领取奖励：图鉴所不具备的随机散仙1个";
       else if ((count >= 25) && (id == 4))
         str = "可领取图鉴所不具备的随机散仙1个";
       else if ((count >= 25) && (id <= 5) && (count < 30))
         str = "再收集" + (30 - count) + "个散仙即可领取奖励：随机金仙1个";
       else if ((count >= 30) && (id == 5))
         str = "可领取随机金仙1个";
       else {
         str = "您的散仙图鉴已经收录完全";
       }
       if ((count >= 23) && (id == 4)) {
         str = "本期散仙图鉴收录完毕，请耐心等待下一批散仙开放。";
       }
 
     }
     else
     {
       if ((count >= 0) && (id <= 0) && (count < 3))
         str = "再收集" + (3 - count) + "个金仙即可领取奖励：图鉴所不具备的随机金仙1个";
       else if ((count >= 3) && (id == 0))
         str = "可领取图鉴所不具备的随机金仙1个";
       else if ((count >= 3) && (id <= 1) && (count < 6))
         str = "再收集" + (6 - count) + "个金仙即可领取奖励：图鉴所不具备的随机金仙1个";
       else if ((count >= 6) && (id == 1))
         str = "可领取图鉴所不具备的随机金仙1个";
       else if ((count >= 6) && (id <= 2) && (count < 9))
         str = "再收集" + (9 - count) + "个金仙即可领取奖励：图鉴所不具备的随机金仙1个";
       else if ((count >= 9) && (id == 2))
         str = "可领取图鉴所不具备的随机金仙1个";
       else if ((count >= 9) && (id <= 3) && (count < 12))
         str = "再收集" + (12 - count) + "个金仙即可领取奖励：图鉴所不具备的随机金仙1个";
       else if ((count >= 12) && (id == 3))
         str = "可领取图鉴所不具备的随机金仙1个";
       else {
         str = "金仙图鉴收集奖励领取完成";
       }
       if ((count == 12) && (id == 4)) {
         str = "金仙图鉴收集奖励领取完成。";
       }
 
     }
 
     return str;
   }
 
   public static ArrayList<GLN_TAB> shj_cortege_info(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
 
     int type = req.getP1();
     String str = "";
     int lvl = req.getP3();
     int sort = req.getP4();
     int re_pageid = req.getP5();
     type = lvl;
     if ((type < 1) || (type > 3)) {
       type = 1;
     }
 
     int npc_id = req.getP2();
     ArrayList list = CortegeLogic.getNPCinfo(npc_id, lvl, sort);
     CortegeBean bean1 = null;
     CortegeBean bean2 = null;
     CortegeBean bean3 = null;
     if (list != null) {
       if (list.size() == 3) {
         bean1 = (CortegeBean)list.get(0);
         bean2 = (CortegeBean)list.get(1);
         bean3 = (CortegeBean)list.get(2);
       } else if (list.size() == 1) {
         bean1 = (CortegeBean)list.get(0);
       }
     }
     boolean ff = false;
     if (list.size() == 3) {
       if (type == 1) {
         list = new ArrayList();
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(1);
         tab.setPage_style(3);
         tab.setTitle(bean1.getName());
 
         if (bean1 != null) {
           ff = CortegeDAO.selectNpcRoleList(ses.getRoleid(), bean1.getNpc_base_id());
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           if (bean1.getSort() == 5)
             str = "仙宠";
           else if (bean1.getSort() == 4)
             str = "散仙";
           else {
             str = "金仙";
           }
           gpibean.setContent(str + ":" + bean1.getName());
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(80);
           gpibean.setContent(110000 + bean1.getHeader());
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if (ff) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("成长率：(" + bean1.getMin_czl() + "-" + bean1.getMax_czl() + ")");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("血:(" + bean1.getMin_hp() + "-" + bean1.getMax_hp() + ")");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("法:(" + bean1.getMin_mp() + "-" + bean1.getMax_mp() + ")");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("攻:(" + bean1.getMin_ap() + "-" + bean1.getMax_ap() + ")");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("速:(" + bean1.getMin_sp() + "-" + bean1.getMax_sp() + ")");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("成长率：(?-?)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("血:(?-?)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("法:(?-?)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("攻:(?-?)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("速:(?-?)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("介绍:" + bean1.getDescr());
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
         if (!ff) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择" + str + "收录");
           gpibean.setAct_id(6203);
           gpibean.setP1(bean1.getNpc_base_id());
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
 
         tablist.add(tab);
 
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle(bean2.getName());
         tab.setAct_id(6201);
         tab.setP1(2);
         tab.setP2(bean2.getNpc_id());
         tab.setP3(bean2.getLvl());
         tab.setP4(bean2.getSort());
         tab.setP5(re_pageid);
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle(bean3.getName());
         tab.setAct_id(6201);
         tab.setP1(3);
         tab.setP2(bean3.getNpc_id());
         tab.setP3(bean3.getLvl());
         tab.setP4(bean3.getSort());
         tab.setP5(re_pageid);
         tablist.add(tab);
       }
       else if (type == 2)
       {
         list = new ArrayList();
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle(bean1.getName());
         tab.setAct_id(6201);
         tab.setP1(1);
         tab.setP2(bean1.getNpc_id());
         tab.setP3(bean1.getLvl());
         tab.setP4(bean1.getSort());
         tab.setP5(re_pageid);
         tablist.add(tab);
 
         str = "您暂时没有装备";
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(1);
         tab.setPage_style(3);
         tab.setTitle(bean2.getName());
 
         if (bean2 != null) {
           ff = CortegeDAO.selectNpcRoleList(ses.getRoleid(), bean2.getNpc_base_id());
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           if (bean2.getSort() == 5)
             str = "仙宠";
           else if (bean2.getSort() == 4)
             str = "散仙";
           else {
             str = "金仙";
           }
           gpibean.setContent(str + ":" + bean2.getName());
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(80);
           gpibean.setContent(110000 + bean2.getHeader());
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if (ff) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("成长率：(" + bean2.getMin_czl() + "-" + bean2.getMax_czl() + ")");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("血:(" + bean2.getMin_hp() + "-" + bean2.getMax_hp() + ")");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("法:(" + bean2.getMin_mp() + "-" + bean2.getMax_mp() + ")");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("攻:(" + bean2.getMin_ap() + "-" + bean2.getMax_ap() + ")");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("速:(" + bean2.getMin_sp() + "-" + bean2.getMax_sp() + ")");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("成长率：(?-?)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("血:(?-?)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("法:(?-?)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("攻:(?-?)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("速:(?-?)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("介绍:" + bean2.getDescr());
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
         if (!ff) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择" + str + "收录");
           gpibean.setAct_id(6203);
           gpibean.setP1(bean2.getNpc_base_id());
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
 
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle(bean3.getName());
         tab.setAct_id(6201);
         tab.setP1(3);
         tab.setP2(bean3.getNpc_id());
         tab.setP3(bean3.getLvl());
         tab.setP4(bean3.getSort());
         tab.setP5(re_pageid);
         tablist.add(tab);
       }
       else if (type == 3) {
         list = new ArrayList();
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle(bean1.getName());
         tab.setAct_id(6201);
         tab.setP1(1);
         tab.setP2(bean1.getNpc_id());
         tab.setP3(bean1.getLvl());
         tab.setP4(bean1.getSort());
         tab.setP5(re_pageid);
         tablist.add(tab);
 
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle(bean2.getName());
         tab.setAct_id(6201);
         tab.setP1(2);
         tab.setP2(bean2.getNpc_id());
         tab.setP3(bean2.getLvl());
         tab.setP4(bean2.getSort());
         tab.setP5(re_pageid);
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(1);
         tab.setPage_style(3);
         tab.setTitle(bean3.getName());
 
         if (bean3 != null) {
           ff = CortegeDAO.selectNpcRoleList(ses.getRoleid(), bean3.getNpc_base_id());
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           if (bean3.getSort() == 5)
             str = "仙宠";
           else if (bean3.getSort() == 4)
             str = "散仙";
           else {
             str = "金仙";
           }
           gpibean.setContent(str + ":" + bean3.getName());
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(80);
           gpibean.setContent(110000 + bean3.getHeader());
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if (ff) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("成长率：(" + bean3.getMin_czl() + "-" + bean3.getMax_czl() + ")");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("血:(" + bean3.getMin_hp() + "-" + bean3.getMax_hp() + ")");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("法:(" + bean3.getMin_mp() + "-" + bean3.getMax_mp() + ")");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("攻:(" + bean3.getMin_ap() + "-" + bean3.getMax_ap() + ")");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("速:(" + bean3.getMin_sp() + "-" + bean3.getMax_sp() + ")");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("成长率：(?-?)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("血:(?-?)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("法:(?-?)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("攻:(?-?)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("速:(?-?)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("介绍:" + bean3.getDescr());
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
         if (!ff) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择" + str + "收录");
           gpibean.setAct_id(6203);
           gpibean.setP1(bean3.getNpc_base_id());
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
 
         tablist.add(tab);
       }
     }
     else if ((bean1 != null) && (list.size() == 1)) {
       ff = CortegeDAO.selectNpcRoleList(ses.getRoleid(), bean1.getNpc_base_id());
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_type(1);
       tab.setPage_style(3);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       if (bean1.getSort() == 5)
         str = "仙宠";
       else if (bean1.getSort() == 4)
         str = "散仙";
       else {
         str = "金仙";
       }
       String name = bean1.getName();
       if (name.indexOf("元神") != -1) {
         name = name.substring(0, name.indexOf("元神"));
       }
       gpibean.setContent(str + ":" + name);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       gpibean.setContent(110000 + bean1.getHeader());
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       if (ff) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("成长率：(" + bean1.getMin_czl() + "-" + bean1.getMax_czl() + ")");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("血:(" + bean1.getMin_hp() + "-" + bean1.getMax_hp() + ")");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("法:(" + bean1.getMin_mp() + "-" + bean1.getMax_mp() + ")");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("攻:(" + bean1.getMin_ap() + "-" + bean1.getMax_ap() + ")");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("速:(" + bean1.getMin_sp() + "-" + bean1.getMax_sp() + ")");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("成长率：(?-?)");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("血:(?-?)");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("法:(?-?)");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("攻:(?-?)");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("速:(?-?)");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("介绍:" + bean1.getDescr());
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
       if (!ff) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择" + str + "收录");
         gpibean.setAct_id(6203);
         gpibean.setP1(bean1.getNpc_base_id());
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> choose_cortege_list(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int npcid = req.getP1();
     ArrayList list;
     if (npcid == 0)
       list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
     else {
       list = CortegeLogic.getPlayerCortegeBynpcid(ses.getRoleid(), npcid);
     }
     if (list.size() > 0) {
       tab.setPage_type(5);
       tab.setPage_style(3);
       int N = 0;
       if (list.size() % 10 > 0)
       {
         N = list.size() / 10;
         N++;
       } else {
         N = list.size() / 10;
       }
 
       int pageid = req.getP5();
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(6203);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 10;
       int count = 0;
       int start = pAGE_COUNT * pageid;
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         CortegeBean bean = (CortegeBean)list.get(i);
         if (bean.getPos() == 0) {
           count++;
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("(" + bean.getLvl() + "级)" + bean.getName());
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1009);
           act.setP4(6203);
           act.setP1(bean.getId());
           gpibean.button.add(act);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("收录");
           act.setAct_id(6202);
           act.setP1(bean.getId());
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           int ap = Formulary.calcNpcMaxAp(bean.getId(), bean.getLvl(), bean.getAp_p(), bean.getCzl(), bean.getAp_ini());
           int sp = Formulary.calcNpcMaxSp(bean.getId(), bean.getCzl(), bean.getSp_p(), bean.getSp_ini());
           int df = Formulary.calcNpcDf(bean.getHp_p(), bean.getLvl());
 
           gpibean.setSrc_id(bean.getResourceid() + 2200000);
           gpibean.setRoletype(bean.getRoletype());
           gpibean.setName(bean.getName());
           gpibean.setDescr(" 血:" + bean.getHp() + "\n\r 法:" + bean.getMp() + "\n\r 攻:" + ap + "\n\r 防:" + df + "\n\r 速:" + sp);
           gpibean.setR(250);
           gpibean.setG(180);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
       }
       if (count == 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("您暂时没有可收录的仙宠");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
         tab.list.add(gpibean);
       }
     }
     else if (npcid == 0) {
       tab = new GLN_TAB();
       tab.setPage_type(2);
       tab.setPage_style(3);
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("暂时还没有可收录的仙宠");
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
       tab.list.add(gpibean);
     }
     else {
       tab = new GLN_TAB();
       tab.setPage_type(2);
       tab.setPage_style(3);
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("暂时还没有可收录的此类仙宠");
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
       tab.list.add(gpibean);
     }
 
     tablist.add(tab);
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> xiuxing(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
 
     int type = req.getP1();
     String str = "";
     if ((type < 1) || (type > 2)) {
       type = 1;
     }
 
     if (type == 1) {
       ArrayList list = new ArrayList();
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("我的修行");
 
       YearBean bean = TitleLogic.getUserYear(ses.getRoleid(), 0, 0);
       if (bean == null) {
         bean = new YearBean();
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("修行状态:");
       gpibean.setAct_id(1000000);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       str = getMyTitleName(ses.getUserRole().getRoletype(), bean.getYear());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(bean.getYear() + "年(" + str + ")");
       gpibean.setAct_id(6301);
 
       int id = 0;
       int roletype = 0;
       try {
         roletype = ses.getUserRole().getRoletype();
       } catch (Exception localException) {
       }
       if (roletype == 1)
         id = 1;
       else if (roletype == 1)
         id = 2;
       else if (roletype == 1) {
         id = 3;
       }
       gpibean.setP1(id);
       gpibean.setIs_NewLine(0);
       tab.list.add(gpibean);
 
       int count = 0;
       int getyear = 0;
       int online = 0;
       int fight = 0;
       int wabao = 0;
       int qiaobao = 0;
       int huodong = 0;
 
       if (bean.getOnline() == 2) {
         online += 2;
       } else if (bean.getOnline() == 4) {
         online += 4;
       } else if (bean.getOnline() == 6) {
         online += 6;
       } else if (bean.getOnline() == 8) {
         count++;
         online += 8;
       }
 
       if (bean.getFight() >= 0) {
         fight = bean.getFight();
       } else {
         count++;
         fight = bean.getFight();
         getyear++;
       }
       if (bean.getWabao() == 1) {
         count++;
         wabao++;
         getyear++;
       }
       if (bean.getQiaobao() == 1) {
         count++;
         qiaobao++;
         getyear++;
       }
       if (bean.getHuodong() == 1) {
         count++;
         huodong++;
         getyear++;
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("每日提醒");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("(已完成" + count + "/5;已增加" + (getyear + online) + "/12年)");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       UserRole ur = User.getUserManagerCache(ses.getSid()).getUserRole();
       long time = (System.currentTimeMillis() - ses.getLastLogon()) / 60000L;
       time += ur.getDay_last_act_time();
       long hour = time / 60L;
       long minute = time % 60L;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("当前在线时间" + hour + "小时" + minute + "分钟");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("在线半小时:");
       gpibean.setAct_id(8650);
       gpibean.setP1(4);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(online + "年(" + online + "/8)");
       gpibean.setIs_NewLine(0);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("体力值战斗:");
       gpibean.setAct_id(8650);
       gpibean.setP1(5);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       if (fight >= 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("0年(0/1)");
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("1年(1/1)");
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("参加抢宝:");
       gpibean.setAct_id(8650);
       gpibean.setP1(6);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(qiaobao + "年(" + qiaobao + "/1)");
       gpibean.setIs_NewLine(0);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("参加挖宝:");
       gpibean.setAct_id(8650);
       gpibean.setP1(7);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(wabao + "年(" + wabao + "/1)");
       gpibean.setIs_NewLine(0);
       tab.list.add(gpibean);
 
       String ss = "";
       int h_type = 0;
       if (ArenaSessionManager.getBeginTime() - System.currentTimeMillis() < 540000L) {
         ss = "武神斗";
         h_type = 1;
       } else if (((SectFightManager.firstFightTime.getTime() - System.currentTimeMillis() < 540000L) && (SectFightManager.firstFightTime.getTime() - System.currentTimeMillis() > 0L)) || 
         ((SectFightManager.secondFightTime.getTime() - System.currentTimeMillis() < 540000L) && (SectFightManager.secondFightTime.getTime() - System.currentTimeMillis() > 0L)) || (
         (SectFightManager.finalFightTime.getTime() - System.currentTimeMillis() < 540000L) && (SectFightManager.finalFightTime.getTime() - System.currentTimeMillis() > 0L))) {
         ss = "教派大战";
         h_type = 2;
       }
       if (ss.equals("")) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("今晚暂无活动:");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("0年(0/1)");
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("活动" + ss + ":");
         gpibean.setAct_id(8650);
         gpibean.setP1(8);
         gpibean.setP2(h_type);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(huodong + "年(" + huodong + "/1)");
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("使用修行丹增加10年修行");
       gpibean.setAct_id(1061);
       gpibean.setP1(376);
       gpibean.setP2(6300);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("修行排行");
       tab.setAct_id(6300);
       tab.setP1(2);
       tablist.add(tab);
     }
     else if (type == 2) {
       ArrayList list = new ArrayList();
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("我的修行");
       tab.setAct_id(6300);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("修行排行");
       YearBean year = TitleLogic.getUserYear(ses.getRoleid());
       list = TitleLogic.getUserYearList();
       TitleBean tb = TitleLogic.getUserYearRate(ses.getRoleid(), year);
 
       int count = 0;
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您修行" + year.getYear() + "年,排名第" + tb.getLevelrate());
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       if ((list != null) && (list.size() > 0)) {
         int N = 0;
         if (list.size() % 40 > 0)
         {
           N = list.size() / 40;
           N++;
         } else {
           N = list.size() / 40;
         }
 
         int pageid = req.getP5();
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("更多");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(6300);
           gpibean.setP1(type);
           gpibean.setP5(pageid + 1);
           tab.list.add(gpibean);
         }
 
         for (int i = pageid * 40; (i < 40 + pageid * 40) && (i < list.size()); i++)
         {
           YearBean bean = (YearBean)list.get(i);
           if (bean != null)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(i + 1 + ".");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName() + "(" + bean.getYear() + "年" + getMyTitleName(bean.getRoletype(), bean.getYear()) + ")");
             gpibean.setIs_NewLine(0);
             gpibean.setAct_id(780);
             gpibean.setP1(bean.getRole_id());
             gpibean.setP2(req.getAct_id());
 
             tab.list.add(gpibean);
           }
         }
       }
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static String getMyTitleName(int type, int year)
   {
     String str = "";
     int id = 0;
     if (type > 10) {
       type %= 10;
     }
     if (type == 1)
       id = 1;
     else if (type == 2)
       id = 14;
     else if (type == 3) {
       id = 27;
     }
     if (year < 100)
       id += 0;
     else if ((year < 300) && (year >= 100))
       id++;
     else if ((year < 1000) && (year >= 300))
       id += 2;
     else if ((year < 2000) && (year >= 1000))
       id += 3;
     else if ((year < 3000) && (year >= 2000))
       id += 4;
     else if ((year < 4000) && (year >= 3000))
       id += 5;
     else if ((year < 5000) && (year >= 4000))
       id += 6;
     else if ((year < 6000) && (year >= 5000))
       id += 7;
     else if ((year < 7000) && (year >= 6000))
       id += 8;
     else if ((year < 8000) && (year >= 7000))
       id += 9;
     else if ((year < 9000) && (year >= 8000))
       id += 10;
     else if ((year < 9000) && (year >= 9000))
       id += 11;
     else {
       id += 12;
     }
     str = TitleLogic.getTitleName(id);
     return str;
   }
 
   public static ArrayList<GLN_TAB> xiulianTitleName(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int type = 0;
     String str = "";
     SiteBean site = User.getUserCurSite(ses.getSid());
     for (int k = 0; k < 3; k++) {
       ArrayList list = new ArrayList();
       if (k == 0)
       {
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(1);
         tab.setPage_style(3);
         tab.setTitle("妖魔");
       } else if (k == 1)
       {
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(1);
         tab.setPage_style(3);
         tab.setTitle("神仙");
       }
       else {
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(1);
         tab.setPage_style(3);
         tab.setTitle("金刚");
       }
       if (k == 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("60");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("小妖");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("100");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("山精");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("300");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("地怪");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("1000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("千年老妖");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("2000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("夜叉");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("3000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("罗刹");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("4000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("修罗");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("5000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("魔王");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("6000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("邪魔太岁");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("7000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("三界妖王");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("8000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("五行魔君");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("9000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("天魔大帝");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("9999");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("万圣魔尊");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
       }
       else if (k == 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("60");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("仙童");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("100");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("隐士");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("300");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("真人");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("1000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("半仙之体");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("2000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("天仙");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("3000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("灵宫");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("4000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("游神");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("5000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("星君");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("6000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("八卦天师");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("7000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("三界仙君");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("8000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("真法仙帝");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("9000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("大罗金仙");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("9999");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("九天玄仙");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("60");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("沙弥");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("100");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("比丘");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("300");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("行者");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("1000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("转职灵童");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("2000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("罗汉");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("3000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("金刚");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("4000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("护法");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("5000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("金身");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("6000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("灵台使者");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("7000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("金身罗汉");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("8000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("珈蓝尊者");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("9000");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("秘藏菩萨");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("9999");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("万圣佛祖");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> add_goods_jiaohuan(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     ArrayList list_Stone = new ArrayList();
     int type = req.getP1();
     int tradeid = req.getP2();
     int frompage = req.getP3();
     int stype = req.getP4();
     int pageid = req.getP5();
     String str = "";
 
     if ((type < 1) || (type > 5))
       type = 1;
     int start;
     if (type == 1) {
       ArrayList<MyGoodsBean> list = new ArrayList();
       str = "您暂时没有药品";
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(5);
       tab.setPage_style(3);
       tab.setTitle("药品");
       list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 1);
 
       ArrayList nlist = new ArrayList();
       for (MyGoodsBean bean : list) {
         if ((bean.getPresent() == 0) && (bean.getNum() > 0)) {
           nlist.add(bean);
         }
       }
       list = new ArrayList(nlist);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
 
       gpibean.setShow(1);
       gpibean.setSrc_id(0);
       gpibean.setRoletype(0);
       gpibean.setName(" ");
       gpibean.setDescr(" ");
       gpibean.setR(0);
       gpibean.setG(0);
       gpibean.setB(0);
 
       tab.list.add(gpibean);
 
       int N = 0;
       if (list.size() % 25 > 0)
       {
         N = list.size() / 25;
         N++;
       } else {
         N = list.size() / 25;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(4511);
         act.setP1(type);
         act.setP2(tradeid);
         act.setP3(frompage);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 25;
       start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(str);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       else
       {
         for (int i = start; 
           (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           MyGoodsBean bean = (MyGoodsBean)list.get(i);
           if (bean.getPresent() == 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
 
             if (bean.getType() == 1)
               gpibean2.setType(12);
             else if (bean.getType() == 2)
               gpibean2.setType(22);
             else {
               gpibean2.setType(10);
             }
 
             gpibean2.setContent(bean.getName());
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
 
             gpibean2 = new GLN_Page_Item_Bean();
             gpibean2.setType(10);
             gpibean2.setContent("(" + bean.getNum() + "个)");
             gpibean2.setIs_NewLine(0);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("添加");
             act.setAct_id(4527);
             act.setP1(bean.getId());
             act.setP3(1);
             act.setP4(frompage);
             act.setP5(tradeid);
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(4526);
             act.setP1(bean.getId());
             act.setP2(1);
             act.setP3(frompage);
             act.setP4(tradeid);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
 
             gpibean.setSrc_id(bean.getPic() + 200000);
             gpibean.setRoletype(0);
             gpibean.setName(bean.getName());
             gpibean.setDescr(bean.getDescr());
             gpibean.setR(250);
             gpibean.setG(180);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
 
         }
 
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("装备");
       tab.setAct_id(4511);
       tab.setP1(2);
       tab.setP2(tradeid);
       tab.setP3(frompage);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("矿石");
       tab.setAct_id(4511);
       tab.setP1(3);
       tab.setP2(tradeid);
       tab.setP3(frompage);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("杂物");
       tab.setAct_id(4511);
       tab.setP1(4);
       tab.setP2(tradeid);
       tab.setP3(frompage);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠");
       tab.setAct_id(4511);
       tab.setP1(5);
       tab.setP2(tradeid);
       tab.setP3(frompage);
       tablist.add(tab);
     }
     else
     {
       int pAGE_COUNT;
       if (type == 2) {
         ArrayList<Arming_Bean> list = new ArrayList();
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("药品");
         tab.setAct_id(4511);
         tab.setP1(1);
         tab.setP2(tradeid);
         tab.setP3(frompage);
         tablist.add(tab);
 
         str = "您暂时没有装备";
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(5);
         tab.setPage_style(3);
         tab.setTitle("装备");
         list = ArmingLogic.getInnUserArmingList(ses.getRoleid());
 
         ArrayList nlist = new ArrayList();
 
         ArrayList lockList = LockDAO.getArmingDAO(ses.getRoleid());
         for (Arming_Bean bean : list) {
           if ((bean.getBd_arming() == 0) && (bean.getIs_lock() == 0) && (!lockList.contains(Integer.valueOf(bean.getId())))) {
             nlist.add(bean);
           }
         }
         list = new ArrayList(nlist);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
 
         int N = 0;
         if (list.size() % 25 > 0)
         {
           N = list.size() / 25;
           N++;
         } else {
           N = list.size() / 25;
         }
 
         if (pageid >= N) {
           pageid = 0;
         }
         if (N > 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(4511);
           act.setP1(type);
           act.setP2(tradeid);
           act.setP3(frompage);
           act.setP5(pageid + 1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
         pAGE_COUNT = 25;
          start = pAGE_COUNT * pageid;
 
         if (list.size() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(str);
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
         else
         {
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             Arming_Bean bean = (Arming_Bean)list.get(i);
             if (bean.getIs_lock() == 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
               gpibean2.setType(10);
               gpibean2.setContent(bean.getName() + "(" + bean.getLevel() + "级)");
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("添加");
               act.setAct_id(4529);
               act.setP1(bean.getId());
               act.setP3(frompage);
               act.setP4(tradeid);
               gpibean.button.add(act);
 
               act = new GLN_List_Page_Item_Bean();
               act.setName("详细");
               act.setAct_id(4528);
               act.setP1(bean.getId());
               act.setP2(2);
               act.setP3(frompage);
               act.setP4(tradeid);
               gpibean.button.add(act);
 
               gpibean.setShow(1);
               int pic = 0;
               try {
                 pic = Integer.valueOf(bean.getPic()).intValue();
               } catch (Exception e) {
                 pic = 0;
               }
 
               gpibean.setShow(1);
               gpibean.setSrc_id(pic + 300000);
               gpibean.setRoletype(0);
               gpibean.setName(bean.getName());
               gpibean.setDescr(bean.getDesc());
               gpibean.setR(250);
               gpibean.setG(180);
               gpibean.setB(0);
 
               tab.list.add(gpibean);
             }
 
           }
 
         }
 
         tablist.add(tab);
 
         type = 3;
         tab = new GLN_TAB();
         tab.setPage_id(3);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("矿石");
         tab.setAct_id(4511);
         tab.setP1(3);
         tab.setP2(tradeid);
         tab.setP3(frompage);
         tablist.add(tab);
 
         type = 4;
         tab = new GLN_TAB();
         tab.setPage_id(4);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("杂物");
         tab.setAct_id(4511);
         tab.setP1(4);
         tab.setP2(tradeid);
         tab.setP3(frompage);
         tablist.add(tab);
 
         type = 5;
         tab = new GLN_TAB();
         tab.setPage_id(5);
         tab.setPage_type(3);
         tab.setPage_style(3);
         tab.setTitle("仙宠");
         tab.setAct_id(4511);
         tab.setP1(5);
         tab.setP2(tradeid);
         tab.setP3(frompage);
         tablist.add(tab);
       }
       else
       {
         int N;
         if (type == 3) {
           ArrayList<MyGoodsBean> list = new ArrayList();
           type = 1;
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("药品");
           tab.setAct_id(4511);
           tab.setP1(1);
           tab.setP2(tradeid);
           tab.setP3(frompage);
           tablist.add(tab);
 
           type = 2;
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("装备");
           tab.setAct_id(4511);
           tab.setP1(2);
           tab.setP2(tradeid);
           tab.setP3(frompage);
           tablist.add(tab);
 
           str = "您暂时没有矿石";
           type = 3;
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(5);
           tab.setPage_style(3);
           tab.setTitle("矿石");
           list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 5);
 
           ArrayList nlist = new ArrayList();
           ArrayList lockList = LockDAO.getStoneDAO(ses.getRoleid());
           for (MyGoodsBean bean : list) {
             if ((bean.getPresent() == 0) && (!lockList.contains(Integer.valueOf(bean.getId())))) {
               nlist.add(bean);
             }
           }
           list = new ArrayList(nlist);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
 
           list_Stone = ArmingLogic.getUserStoneList(ses.getRoleid());
           N = 0;
           if ((list.size() + list_Stone.size()) % 25 > 0)
           {
             N = (list.size() + list_Stone.size()) / 25;
             N++;
           } else {
             N = (list.size() + list_Stone.size()) / 25;
           }
 
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(4511);
             act.setP1(type);
             act.setP2(tradeid);
             act.setP3(frompage);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(0);
             gpibean.setRoletype(0);
             gpibean.setName(" ");
             gpibean.setDescr(" ");
             gpibean.setR(0);
             gpibean.setG(0);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
            pAGE_COUNT = 25;
            start = pAGE_COUNT * pageid;
           int i = start;
           if ((list.size() == 0) && (list_Stone.size() == 0))
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(str);
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(0);
             gpibean.setRoletype(0);
             gpibean.setName(" ");
             gpibean.setDescr(" ");
             gpibean.setR(0);
             gpibean.setG(0);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
           else
           {
             if (i < list_Stone.size())
             {
               do
               {
                 StoneBean bean = (StoneBean)list_Stone.get(i);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean2 = new GLN_Page_Item_Bean();
                 itemlist = new ArrayList();
                 gpibean2.setType(10);
                 gpibean2.setContent(bean.getLevel() + "级" + bean.getName());
                 gpibean2.setIs_NewLine(1);
                 itemlist.add(gpibean2);
                 gpibean.setItem(itemlist);
 
                 act = new GLN_List_Page_Item_Bean();
                 act.setName("添加");
                 act.setAct_id(4531);
                 act.setP1(bean.getId());
                 act.setP3(frompage);
                 act.setP4(tradeid);
                 gpibean.button.add(act);
 
                 act = new GLN_List_Page_Item_Bean();
                 act.setName("详细");
                 act.setAct_id(4530);
                 act.setP1(bean.getId());
                 act.setP2(2);
                 act.setP3(frompage);
                 act.setP4(tradeid);
                 gpibean.button.add(act);
 
                 gpibean.setShow(1);
                 gpibean.setSrc_id(bean.getPic() + 200000);
                 gpibean.setRoletype(0);
                 gpibean.setName(bean.getName());
                 gpibean.setDescr(bean.getKang_Str());
                 gpibean.setR(250);
                 gpibean.setG(180);
                 gpibean.setB(0);
 
                 tab.list.add(gpibean);
 
                 i++; if (i >= start + pAGE_COUNT) break;  } while (i < list_Stone.size());
             }
 
             for (; (i < start + pAGE_COUNT) && (i < list.size()); i++)
             {
               MyGoodsBean bean = (MyGoodsBean)list.get(i);
               if (bean.getPresent() == 0) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean2 = new GLN_Page_Item_Bean();
                 itemlist = new ArrayList();
                 gpibean2.setType(10);
                 gpibean2.setContent(bean.getName());
                 gpibean2.setIs_NewLine(1);
                 itemlist.add(gpibean2);
 
                 gpibean2 = new GLN_Page_Item_Bean();
                 gpibean2.setType(10);
                 gpibean2.setContent("(" + bean.getNum() + "个)");
                 gpibean2.setIs_NewLine(0);
                 itemlist.add(gpibean2);
                 gpibean.setItem(itemlist);
 
                 act = new GLN_List_Page_Item_Bean();
                 act.setName("添加");
                 act.setAct_id(4527);
                 act.setP1(bean.getId());
                 act.setP3(2);
                 act.setP4(frompage);
                 act.setP5(tradeid);
                 gpibean.button.add(act);
 
                 act = new GLN_List_Page_Item_Bean();
                 act.setName("详细");
                 act.setAct_id(4526);
                 act.setP1(bean.getId());
                 act.setP2(2);
                 act.setP3(frompage);
                 act.setP4(tradeid);
                 gpibean.button.add(act);
 
                 gpibean.setShow(1);
                 gpibean.setSrc_id(bean.getPic() + 200000);
                 gpibean.setRoletype(0);
                 gpibean.setName(bean.getName());
                 gpibean.setDescr(bean.getDescr());
                 gpibean.setR(250);
                 gpibean.setG(180);
                 gpibean.setB(0);
 
                 tab.list.add(gpibean);
               }
             }
 
           }
 
           tablist.add(tab);
 
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("杂物");
           tab.setAct_id(4511);
           tab.setP1(4);
           tab.setP2(tradeid);
           tab.setP3(frompage);
           tablist.add(tab);
 
           type = 5;
           tab = new GLN_TAB();
           tab.setPage_id(5);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("仙宠");
           tab.setAct_id(4511);
           tab.setP1(5);
           tab.setP2(tradeid);
           tab.setP3(frompage);
           tablist.add(tab);
         } else if (type == 4) {
           ArrayList<MyGoodsBean> list = new ArrayList();
           type = 1;
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("药品");
           tab.setAct_id(4511);
           tab.setP1(1);
           tab.setP2(tradeid);
           tab.setP3(frompage);
           tablist.add(tab);
 
           type = 2;
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("装备");
           tab.setAct_id(4511);
           tab.setP1(2);
           tab.setP2(tradeid);
           tab.setP3(frompage);
           tablist.add(tab);
 
           type = 3;
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("矿石");
           tab.setAct_id(4511);
           tab.setP1(3);
           tab.setP2(tradeid);
           tab.setP3(frompage);
           tablist.add(tab);
 
           str = "您暂时没有杂物";
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(5);
           tab.setPage_style(3);
           tab.setTitle("杂物");
           list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 4);
 
           ArrayList nlist = new ArrayList();
           for (MyGoodsBean bean : list) {
             if ((bean.getPresent() == 0) && (bean.getNum() > 0)) {
               nlist.add(bean);
             }
           }
           list = new ArrayList(nlist);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
 
            N = 0;
           if (list.size() % 25 > 0)
           {
             N = list.size() / 25;
             N++;
           } else {
             N = list.size() / 25;
           }
 
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(4511);
             act.setP1(type);
             act.setP2(tradeid);
             act.setP3(frompage);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(0);
             gpibean.setRoletype(0);
             gpibean.setName(" ");
             gpibean.setDescr(" ");
             gpibean.setR(0);
             gpibean.setG(0);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
            pAGE_COUNT = 25;
            start = pAGE_COUNT * pageid;
 
           if (list.size() == 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(str);
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(0);
             gpibean.setRoletype(0);
             gpibean.setName(" ");
             gpibean.setDescr(" ");
             gpibean.setR(0);
             gpibean.setG(0);
             gpibean.setB(0);
             tab.list.add(gpibean);
           }
           else
           {
             for (int i = start; 
               (i < start + pAGE_COUNT) && (i < list.size()); i++)
             {
               MyGoodsBean bean = (MyGoodsBean)list.get(i);
               if (bean.getPresent() == 0) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean2 = new GLN_Page_Item_Bean();
                 itemlist = new ArrayList();
                 gpibean2.setType(10);
                 gpibean2.setContent(bean.getName());
                 gpibean2.setIs_NewLine(1);
                 itemlist.add(gpibean2);
 
                 gpibean2 = new GLN_Page_Item_Bean();
                 gpibean2.setType(10);
                 gpibean2.setContent("(" + bean.getNum() + "个)");
                 gpibean2.setIs_NewLine(0);
                 itemlist.add(gpibean2);
                 gpibean.setItem(itemlist);
 
                 act = new GLN_List_Page_Item_Bean();
                 act.setName("添加");
                 act.setAct_id(4527);
                 act.setP1(bean.getId());
                 act.setP3(4);
                 act.setP4(frompage);
                 act.setP5(tradeid);
                 gpibean.button.add(act);
 
                 act = new GLN_List_Page_Item_Bean();
                 act.setName("详细");
                 act.setAct_id(4526);
                 act.setP1(bean.getId());
                 act.setP2(2);
                 act.setP3(frompage);
                 act.setP4(tradeid);
                 gpibean.button.add(act);
 
                 gpibean.setShow(1);
 
                 gpibean.setSrc_id(bean.getPic() + 200000);
                 gpibean.setRoletype(0);
                 gpibean.setName(bean.getName());
                 gpibean.setDescr(bean.getDescr());
                 gpibean.setR(250);
                 gpibean.setG(180);
                 gpibean.setB(0);
 
                 tab.list.add(gpibean);
               }
             }
 
           }
 
           tablist.add(tab);
 
           type = 5;
           tab = new GLN_TAB();
           tab.setPage_id(5);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("仙宠");
           tab.setAct_id(4511);
           tab.setP1(5);
           tab.setP2(tradeid);
           tab.setP3(frompage);
           tablist.add(tab);
         }
         else if (type == 5) {
           ArrayList list = new ArrayList();
           type = 1;
           tab = new GLN_TAB();
           tab.setPage_id(1);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("药品");
           tab.setAct_id(4511);
           tab.setP1(1);
           tab.setP2(tradeid);
           tab.setP3(frompage);
           tablist.add(tab);
 
           type = 2;
           tab = new GLN_TAB();
           tab.setPage_id(2);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("装备");
           tab.setAct_id(4511);
           tab.setP1(2);
           tab.setP2(tradeid);
           tab.setP3(frompage);
           tablist.add(tab);
 
           type = 3;
           tab = new GLN_TAB();
           tab.setPage_id(3);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("矿石");
           tab.setAct_id(4511);
           tab.setP1(3);
           tab.setP2(tradeid);
           tab.setP3(frompage);
           tablist.add(tab);
 
           type = 4;
           tab = new GLN_TAB();
           tab.setPage_id(4);
           tab.setPage_type(3);
           tab.setPage_style(3);
           tab.setTitle("杂物");
           tab.setAct_id(4511);
           tab.setP1(4);
           tab.setP2(tradeid);
           tab.setP3(frompage);
           tablist.add(tab);
 
           str = "您暂时没有仙宠";
           type = 5;
           tab = new GLN_TAB();
           tab.setPage_id(5);
           tab.setPage_type(5);
           tab.setPage_style(3);
           tab.setTitle("仙宠");
           list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
           ArrayList lockList = LockDAO.getCortegesDAO(ses.getRoleid());
 
            N = 0;
           if (list.size() % 25 > 0)
           {
             N = list.size() / 25;
             N++;
           } else {
             N = list.size() / 25;
           }
 
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent("更多");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("更多");
             act.setAct_id(4511);
             act.setP1(type);
             act.setP2(tradeid);
             act.setP3(frompage);
             act.setP5(pageid + 1);
             gpibean.button.add(act);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(0);
             gpibean.setRoletype(0);
             gpibean.setName(" ");
             gpibean.setDescr(" ");
             gpibean.setR(0);
             gpibean.setG(0);
             gpibean.setB(0);
 
             tab.list.add(gpibean);
           }
            pAGE_COUNT = 25;
            start = pAGE_COUNT * pageid;
 
           if (list.size() == 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(str);
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             gpibean.setShow(1);
             gpibean.setSrc_id(0);
             gpibean.setRoletype(0);
             gpibean.setName(" ");
             gpibean.setDescr(" ");
             gpibean.setR(0);
             gpibean.setG(0);
             gpibean.setB(0);
             tab.list.add(gpibean);
           }
           else
           {
             int i = start;
             int count = 0;
             for (; (i < start + pAGE_COUNT) && (i < list.size()); i++)
             {
               CortegeBean bean = (CortegeBean)list.get(i);
               if (bean.getPos() == 0)
               {
                 if (!lockList.contains(Integer.valueOf(bean.getId())))
                 {
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean2 = new GLN_Page_Item_Bean();
                   itemlist = new ArrayList();
                   gpibean2.setType(10);
                   gpibean2.setContent(bean.getName() + "(" + bean.getLvl() + "级)");
                   gpibean2.setIs_NewLine(1);
                   itemlist.add(gpibean2);
                   gpibean.setItem(itemlist);
 
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("添加");
                   act.setAct_id(4533);
                   act.setP1(bean.getId());
                   act.setP3(frompage);
                   act.setP4(tradeid);
                   gpibean.button.add(act);
 
                   act = new GLN_List_Page_Item_Bean();
                   act.setName("详细");
                   act.setAct_id(4532);
                   act.setP1(bean.getId());
                   act.setP3(frompage);
                   act.setP4(tradeid);
                   gpibean.button.add(act);
 
                   gpibean.setShow(1);
                   int ap = Formulary.calcNpcMaxAp(bean.getId(), bean.getLvl(), bean.getAp_p(), bean.getCzl(), bean.getAp_ini());
                   int sp = Formulary.calcNpcMaxSp(bean.getId(), bean.getCzl(), bean.getSp_p(), bean.getSp_ini());
                   int df = Formulary.calcNpcDf(bean.getHp_p(), bean.getLvl());
 
                   gpibean.setSrc_id(bean.getResourceid() + 2200000);
                   gpibean.setRoletype(bean.getRoletype());
                   gpibean.setName(bean.getName());
                   gpibean.setDescr(" 血:" + bean.getHp() + "\n\r 法:" + bean.getMp() + "\n\r 攻:" + ap + "\n\r 防:" + df + "\n\r 速:" + sp);
                   gpibean.setR(250);
                   gpibean.setG(180);
                   gpibean.setB(0);
 
                   tab.list.add(gpibean);
                   count++;
                 }
               }
             }
             if (count == 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean2 = new GLN_Page_Item_Bean();
               itemlist = new ArrayList();
               gpibean2.setType(10);
               gpibean2.setContent(str);
               gpibean2.setIs_NewLine(1);
               itemlist.add(gpibean2);
               gpibean.setItem(itemlist);
 
               gpibean.setShow(1);
               gpibean.setSrc_id(0);
               gpibean.setRoletype(0);
               gpibean.setName(" ");
               gpibean.setDescr(" ");
               gpibean.setR(0);
               gpibean.setG(0);
               gpibean.setB(0);
               tab.list.add(gpibean);
             }
           }
 
           tablist.add(tab);
         }
       }
     }
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> article_jishou(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int pageid = req.getP5();
     int type = req.getP1();
     String str = "";
     if ((type < 1) || (type > 3)) {
       type = 1;
     }
 
     if (type == 1)
     {
       str = "您暂时没有装备";
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(5);
       tab.setPage_style(3);
       tab.setTitle("装备");
       ArrayList list = ArmingLogic.getInnUserArmingList(ses.getRoleid());
 
       ArrayList lockList = LockDAO.getArmingDAO(ses.getRoleid());
       ArrayList lists = new ArrayList();
       for (int i = 0; i < list.size(); i++) {
         Arming_Bean bean = (Arming_Bean)list.get(i);
         if (!lockList.contains(Integer.valueOf(bean.getId()))) {
           lists.add(bean);
         }
       }
 
       list = new ArrayList(lists);
 
       int N = 0;
       if (list.size() % 25 > 0)
       {
         N = list.size() / 25;
         N++;
       } else {
         N = list.size() / 25;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean.setP5(pageid + 1);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(2102);
         act.setP1(type);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 25;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(str);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       else
       {
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           Arming_Bean bean = (Arming_Bean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(bean.getName() + "(" + bean.getLevel() + "级)");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("选择");
           act.setAct_id(2092);
           act.setP1(bean.getId());
           gpibean.button.add(act);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(2083);
           act.setP1(bean.getId());
           act.setP2(1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           int pic = 0;
           try {
             pic = Integer.valueOf(bean.getPic()).intValue();
           } catch (Exception e) {
             pic = 0;
           }
           gpibean.setShow(1);
           gpibean.setSrc_id(pic + 300000);
           gpibean.setRoletype(0);
           gpibean.setName(bean.getName());
           gpibean.setDescr(bean.getDesc());
           gpibean.setR(250);
           gpibean.setG(180);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("矿石");
       tab.setAct_id(2102);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠");
       tab.setAct_id(2102);
       tab.setP1(3);
       tablist.add(tab);
     } else if (type == 2)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("装备");
       tab.setAct_id(2102);
       tab.setP1(1);
       tablist.add(tab);
 
       str = "您暂时没有矿石";
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(5);
       tab.setPage_style(3);
       tab.setTitle("矿石");
 
       ArrayList list_Stone = ArmingLogic.getUserStoneList(ses.getRoleid());
       ArrayList lockList = LockDAO.getStoneDAO(ses.getRoleid());
       ArrayList lists = new ArrayList();
       for (int i = 0; i < list_Stone.size(); i++) {
         StoneBean bean = (StoneBean)list_Stone.get(i);
         if (!lockList.contains(Integer.valueOf(bean.getId()))) {
           lists.add(bean);
         }
       }
       list_Stone = new ArrayList(lists);
 
       int N = 0;
       if (list_Stone.size() % 25 > 0)
       {
         N = list_Stone.size() / 25;
         N++;
       } else {
         N = list_Stone.size() / 25;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean.setP5(pageid + 1);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(2102);
         act.setP1(type);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 25;
       int start = pAGE_COUNT * pageid;
       int i = start;
       if (list_Stone.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(str);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       else
       {
         for (; (i < start + pAGE_COUNT) && (i < list_Stone.size()); i++)
         {
           StoneBean bean = (StoneBean)list_Stone.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent(bean.getLevel() + "级" + bean.getName() + "(" + StoneBean.XG_TYPE_NAME[bean.getK_type()] + bean.getK_Val() + ")");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("选择");
           act.setAct_id(2094);
           act.setP1(bean.getId());
           gpibean.button.add(act);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(2099);
           act.setP1(bean.getId());
           act.setP2(1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(bean.getType() + 201000);
 
           gpibean.setRoletype(0);
           gpibean.setName(bean.getName());
           gpibean.setDescr(" ");
           gpibean.setR(250);
           gpibean.setG(180);
           gpibean.setB(0);
           tab.list.add(gpibean);
         }
 
       }
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠");
       tab.setAct_id(2102);
       tab.setP1(3);
       tablist.add(tab);
     } else if (type == 3)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("装备");
       tab.setAct_id(2102);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("矿石");
       tab.setAct_id(2102);
       tab.setP1(2);
       tablist.add(tab);
 
       str = "您暂时没有仙宠";
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(5);
       tab.setPage_style(3);
       tab.setTitle("仙宠");
       ArrayList list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
       ArrayList lockList = LockDAO.getCortegesDAO(ses
         .getRoleid());
       ArrayList lists = new ArrayList();
       for (int i = 0; i < list.size(); i++) {
         CortegeBean bean = (CortegeBean)list.get(i);
         if (!lockList.contains(Integer.valueOf(bean.getId()))) {
           lists.add(bean);
         }
       }
       list = new ArrayList(lists);
 
       int N = 0;
       if (list.size() % 25 > 0)
       {
         N = list.size() / 25;
         N++;
       } else {
         N = list.size() / 25;
       }
 
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean.setP5(pageid + 1);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(2102);
         act.setP1(type);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 25;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(str);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
         tab.list.add(gpibean);
       }
       else
       {
         for (int i = 0; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           CortegeBean bean = (CortegeBean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setType(10);
           gpibean2.setContent("(" + bean.getLvl() + "级)" + bean.getName());
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("选择");
           act.setP1(bean.getId());
           act.setAct_id(2095);
           gpibean.button.add(act);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(2098);
           act.setP1(bean.getId());
           act.setP2(1);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           int ap = Formulary.calcNpcMaxAp(bean.getId(), bean.getLvl(), bean.getAp_p(), bean.getCzl(), bean.getAp_ini());
           int sp = Formulary.calcNpcMaxSp(bean.getId(), bean.getCzl(), bean.getSp_p(), bean.getSp_ini());
           int df = Formulary.calcNpcDf(bean.getHp_p(), bean.getLvl());
 
           gpibean.setSrc_id(bean.getResourceid() + 2200000);
           gpibean.setRoletype(bean.getRoletype());
           gpibean.setName(bean.getName());
           gpibean.setDescr(" 血:" + bean.getHp() + "\n\r 法:" + bean.getMp() + "\n\r 攻:" + ap + "\n\r 防:" + df + "\n\r 速:" + sp);
           gpibean.setR(250);
           gpibean.setG(180);
           gpibean.setB(0);
 
           tab.list.add(gpibean);
         }
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> mercenary_tab(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     ArrayList<NPCMercenary> list = Mercenary_Logic.getNpcMercenaryByLvl(15);
 
     if ((list != null) && (list.size() > 0)) {
       tab.setPage_type(5);
       tab.setPage_style(2);
       for (NPCMercenary bean : list)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         String str = "";
         PlayerMercenary mercenary = Mercenary_Logic.getPlayerMercenaryByNpcId(ses.getRoleid(), bean.getNpcid());
         if (mercenary != null) {
           str = SanGuoUtil.convertTime(mercenary.getSurplusSecond());
           if (2 == mercenary.getState())
           {
             act = new GLN_List_Page_Item_Bean();
             act.setName("休息");
             act.setAct_id(4480);
             act.setP1(2);
             act.setP2(bean.getNpcid());
             act.setP4(1);
             gpibean.button.add(act);
           }
           else if (1 == mercenary.getState())
           {
             act = new GLN_List_Page_Item_Bean();
             act.setName("战斗");
             act.setAct_id(4480);
             act.setP1(2);
             act.setP2(bean.getNpcid());
             act.setP4(2);
             gpibean.button.add(act);
           }
           else
           {
             System.out.println("MERCENARY DEBUG:RequestMercenary.send_camp.invalid state = " + mercenary.getState());
             continue;
           }
         } else {
           act = new GLN_List_Page_Item_Bean();
           act.setName("雇佣");
           act.setAct_id(4480);
           act.setP1(1);
           act.setP2(bean.getNpcid());
           gpibean.button.add(act);
         }
 
         gpibean2.setContent(bean.getName() + " " + str);
         gpibean2.setIs_NewLine(1);
         if (mercenary == null)
           gpibean2.setType(10);
         else if (mercenary.getState() == 2)
           gpibean2.setType(12);
         else {
           gpibean2.setType(15);
         }
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(4481);
         act.setP1(bean.getNpcid());
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(bean.getResourceid() + 2200000);
         gpibean.setRoletype(bean.getRoletype());
         gpibean.setName(bean.getName());
         gpibean.setDescr(" 血:" + bean.getHp() + "\n\r 法:" + bean.getMp() + "\n\r 攻:" + bean.getAp() + "\n\r 防:" + bean.getDf() + "\n\r 速:" + bean.getSp());
         gpibean.setR(250);
         gpibean.setG(180);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
 
     }
 
     tablist.add(tab);
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> send_or_take_money(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int pageid = req.getP5();
     int type = req.getP1();
     String str = "";
     if ((type < 1) || (type > 3)) {
       type = 1;
     }
 
     if (type == 1)
     {
       str = "您暂时没有装备";
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("银两取款");
 
       int money = TempLogic.getUserMoney(ses.getRoleid());
       int balance = BankLogic.getBalance(ses.getRoleid());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您目前有" + money + "两");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("钱庄存款" + balance + "两");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("取款数目:");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("0");
       gpibean.setP1(8);
       gpibean.setIs_NewLine(0);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定");
       gpibean.setAct_id(1457);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("银两存款");
       tab.setAct_id(1451);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("存取记录");
       tab.setAct_id(1451);
       tab.setP1(3);
       tablist.add(tab);
     }
     else if (type == 2)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("银两取款");
       tab.setAct_id(1451);
       tab.setP1(1);
       tablist.add(tab);
 
       str = "您暂时没有矿石";
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("银两存款");
 
       int money = TempLogic.getUserMoney(ses.getRoleid());
       int balance = BankLogic.getBalance(ses.getRoleid());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您目前有" + money + "两");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("钱庄存款" + balance + "两");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("存款数目:");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("0");
       gpibean.setP1(8);
       gpibean.setIs_NewLine(0);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定");
       gpibean.setAct_id(1459);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("存取记录");
       tab.setAct_id(1451);
       tab.setP1(3);
       tablist.add(tab);
     }
     else if (type == 3) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("银两取款");
       tab.setAct_id(1451);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("银两存款");
       tab.setAct_id(1451);
       tab.setP1(2);
       tablist.add(tab);
 
       str = "您暂时没有矿石";
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("存取记录");
 
       ArrayList list = BankLogic.getMoneyLogList(ses.getRoleid());
 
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
         gpibean.setAct_id(1451);
         gpibean.setP1(3);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       int pAGE_COUNT = 100;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("暂时没有存取款记录");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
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
             tab.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(bean.getTime() + type_str + bean.getMoney() + "两");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
         }
       }
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> send_or_take_gold(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int pageid = req.getP5();
     int type = req.getP1();
     String str = "";
     if ((type < 1) || (type > 3)) {
       type = 1;
     }
 
     if (type == 1)
     {
       str = "您暂时没有装备";
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("金砖取款");
 
       int money = TempLogic.getUserGold(ses.getRoleid());
       int balance = BankLogic.getBalance_gold(ses.getRoleid());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您目前有" + money + "金砖");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("钱庄存款" + balance + "金砖");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("取款数目:");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("0");
       gpibean.setP1(8);
       gpibean.setIs_NewLine(0);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定");
       gpibean.setAct_id(1460);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("金砖存款");
       tab.setAct_id(1453);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("存取记录");
       tab.setAct_id(1453);
       tab.setP1(3);
       tablist.add(tab);
     }
     else if (type == 2)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("金砖取款");
       tab.setAct_id(1453);
       tab.setP1(1);
       tablist.add(tab);
 
       str = "您暂时没有矿石";
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("金砖存款");
 
       int money = TempLogic.getUserGold(ses.getRoleid());
       int balance = BankLogic.getBalance_gold(ses.getRoleid());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您目前有" + money + "金砖");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("钱庄存款" + balance + "金砖");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("存款数目:");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("0");
       gpibean.setP1(8);
       gpibean.setIs_NewLine(0);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定");
       gpibean.setAct_id(1462);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("存取记录");
       tab.setAct_id(1453);
       tab.setP1(3);
       tablist.add(tab);
     }
     else if (type == 3) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("金砖取款");
       tab.setAct_id(1453);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("金砖存款");
       tab.setAct_id(1453);
       tab.setP1(2);
       tablist.add(tab);
 
       str = "您暂时没有矿石";
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("存取记录");
 
       ArrayList list = BankLogic.getMoneyLogList_Gold(ses.getRoleid());
 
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
         gpibean.setAct_id(1453);
         gpibean.setP1(3);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       int pAGE_COUNT = 100;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("暂时没有存取款记录");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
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
             tab.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(bean.getTime() + type_str + bean.getMoney() + "金砖");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
         }
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> cortege_desc(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int pageid = req.getP5();
     int type = req.getP1();
     String str = "";
     if ((type < 1) || (type > 5)) {
       type = 1;
     }
 
     if (type == 1)
     {
       str = "您暂时没有装备";
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("仙宠种类");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("西游的世界中有上千种各异能力不同的神怪仙宠，每个仙宠都有自己独特的能力，有进化、变身等不同能力，主要分仙宠、散仙、金仙三大类");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("仙宠：普通仙宠都是由普通的动物精灵或者人修炼而来，随着道行的提升可以进化，造型或能力均可多次提升，普通仙宠的能力并不次于散仙，缺点就是因为道行过浅而无法完全驾驭自己的法术，因此主角不能指挥他使用技能只能靠他自行决定技能的施放。");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("散仙：作为西游中耳熟能详的各路仙怪，已经修炼到了可以自如驾驭各种仙法，成为主角的可靠伙伴。");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("金仙：实力最强大，都是西游记中的知名强大神仙和妖怪，不仅可以完全驾驭发挥技能操控，每个都有自己独特的变身能力，具有很强的爆发力，经常可以扭转战局。");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠特点");
       tab.setAct_id(11000);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("散仙特点");
       tab.setAct_id(11000);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("金仙特点");
       tab.setAct_id(11000);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("获取途径");
       tab.setAct_id(11000);
       tab.setP1(5);
       tablist.add(tab);
     }
     else if (type == 2)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠种类");
       tab.setAct_id(11000);
       tab.setP1(1);
       tablist.add(tab);
 
       str = "您暂时没有矿石";
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("仙宠特点");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1.仙宠在修炼过程中可以进化为更高级的造型，以及隐藏潜力的解放");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2.普通仙宠因为修炼程度不够，不能与主角达到完全的配合度，其技能的使用是随机触发的");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3.仙宠的级别上升还有双方的默契度上升都可以提升普通仙宠使用技能的几率");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4.普通仙宠使用金丹类道具加经验效果按道具描述*2倍");
       gpibean.setP1(8);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5.普通仙宠使用普通仙宠丹按道具描述效果为准");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("6.普通仙宠使用灵珠类道具加熟练效果按道具描述*2倍");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("散仙特点");
       tab.setAct_id(11000);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("金仙特点");
       tab.setAct_id(11000);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("获取途径");
       tab.setAct_id(11000);
       tab.setP1(5);
       tablist.add(tab);
     }
     else if (type == 3) {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠种类");
       tab.setAct_id(11000);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠特点");
       tab.setAct_id(11000);
       tab.setP1(2);
       tablist.add(tab);
 
       str = "您暂时没有矿石";
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("散仙特点");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1.为西游记中的知名神怪，造型精美");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2.散仙可以自主学习1个技能，通过找菩提祖师可以更换随机技能");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3.散仙已经修炼到可以和主角充分配合，主角可以完全操作其技能的施放");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4.散仙级使用金丹类道具加经验效果按道具描述*1.5倍");
       gpibean.setP1(8);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5.散仙级使用普通仙宠丹效果按道具描述*0.5倍");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("6.散仙级使用灵珠类道具加熟练效果按道具描述*1.5倍");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("金仙特点");
       tab.setAct_id(11000);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("获取途径");
       tab.setAct_id(11000);
       tab.setP1(5);
       tablist.add(tab);
     }
     else if (type == 4)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠种类");
       tab.setAct_id(11000);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠特点");
       tab.setAct_id(11000);
       tab.setP1(2);
       tablist.add(tab);
 
       str = "您暂时没有矿石";
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("散仙特点");
       tab.setAct_id(11000);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("金仙特点");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1.为西游记中实力最强的神怪阵容组成，每个均可独当一面");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2.队伍里不能有重复金仙参战");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3.金仙有变身潜能和独特天赋");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4.金仙级使用金丹类道具加经验效果按道具描述效果为准");
       gpibean.setP1(8);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5.金仙级不能使用普通仙宠丹");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("6.金仙级使用灵珠类道具加熟练效果按道具描述效果为准");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("获取途径");
       tab.setAct_id(11000);
       tab.setP1(5);
       tablist.add(tab);
     }
     else if (type == 5)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠种类");
       tab.setAct_id(11000);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙宠特点");
       tab.setAct_id(11000);
       tab.setP1(2);
       tablist.add(tab);
 
       str = "您暂时没有矿石";
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("散仙特点");
       tab.setAct_id(11000);
       tab.setP1(3);
       tablist.add(tab);
 
       type = 4;
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("金仙特点");
       tab.setAct_id(11000);
       tab.setP1(4);
       tablist.add(tab);
 
       type = 5;
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("获取途径");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1.普通仙宠可以在战斗中随时收服");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2.有时候会在体力值战斗中遇到散仙或金仙的元神可以使用<收妖银葫>和<收仙金葫>收服，元神状态很弱小是收服强力仙宠的最佳良机");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3.通过《山海经》玩法，可获得随机奖励的仙宠，包括普通，散仙，金仙");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("收服技巧:");
       gpibean.setP1(8);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("1.收服仙宠每次会消耗法力");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2.被收服目标血越少收服成功率越高");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3.比被收服目标级别越高收服成功率越高");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("4.使用<收妖银葫>可以提高收服仙宠和散仙的几率");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("5.使用<收仙金葫>可以大幅提高收服散仙和金仙的几率(金仙只能用金葫)");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> dushendasai(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int type = 0;
     String str = "";
     SiteBean site = User.getUserCurSite(ses.getSid());
     for (int k = 0; k < 2; k++) {
       ArrayList list = new ArrayList();
       if (k == 0)
       {
         type = 1;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(1);
         tab.setPage_style(3);
         tab.setTitle("比赛奖励");
       }
       else {
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(1);
         tab.setPage_style(3);
         tab.setTitle("比赛规则");
         list = list = ArmingShopLogic.getShopArmingList(type, site.getId());
       }
 
       if (k == 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("奖品:");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("第1名:100万两.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("第2名:80万两.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("第3名:50万两.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("第4-20名:每人20万两.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("第21-50名:每人10万银两.");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("50名以外的有效参赛者获得幸运奖，奖品为剩余筹码等量的经验值");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("注意：比赛过程中参加10期以上投注者判断为有效玩家，才有资格获取奖励！");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("1.每周二举办赌神大赛，比赛当天晚上21点-22点之间，30级以上玩家可到擂台点选赌神大赛进场参赛。");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("2.每个玩家进场后默认为5000筹码，每次最少需要下500筹码，上限10000筹码。");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("3.有效参赛者：比赛过程中参加10轮以上的参赛者判定为有效玩家。");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("4.至22点，按活动中玩家积分排名确定前50名，筹码相同者以先进入比赛者为优先。");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("5.庄家向赢家收取百分之五的筹码做佣金。");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> jinxianguan_tab(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int pageid = req.getP5();
     int type = req.getP1();
     String str = "";
 
     if ((type < 1) || (type > 2)) {
       type = 1;
     }
 
     if (type == 1) {
       ArrayList list = new ArrayList();
       str = "您暂时没有物品";
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(1);
       tab.setPage_style(2);
       tab.setTitle("金仙馆");
 
       list = NPCLogic.getJinXianGuanNpc(3, PubLogic.open_lvl);
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("获取数据失败，请您尝试重新进入本页面");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
       }
       else
       {
         for (int i = 0; i < list.size(); i++) {
           NPCBean bean = (NPCBean)list.get(i);
           bean.setName(bean.getName().replaceAll("元神", ""));
           if (i % 2 == 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(5518);
             gpibean.setP1(bean.getNpcid());
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(5518);
             gpibean.setP1(bean.getNpcid());
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
           }
 
         }
 
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       if (User.getLvl(ses.getSid()) > 9) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(60);
         gpibean.setContent("进入'金仙馆'");
         gpibean.setAct_id(1437);
         gpibean.setP1(89);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("散仙馆");
       tab.setAct_id(5517);
       tab.setP1(2);
       tablist.add(tab);
     }
     else if (type == 2) {
       ArrayList list = new ArrayList();
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("金仙馆");
       tab.setAct_id(5517);
       tab.setP1(1);
       tablist.add(tab);
 
       str = "您暂时没有装备";
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(1);
       tab.setPage_style(2);
       tab.setTitle("散仙馆");
 
       list = NPCLogic.getJinXianGuanNpc(4, 3);
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("获取数据失败，请您尝试重新进入本页面");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
       }
       else
       {
         for (int i = 0; i < list.size(); i++) {
           NPCBean bean = (NPCBean)list.get(i);
           bean.setName(bean.getName().replaceAll("元神", ""));
           if (i % 2 == 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(5518);
             gpibean.setP1(bean.getNpcid());
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(5518);
             gpibean.setP1(bean.getNpcid());
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
           }
 
         }
 
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       if (User.getLvl(ses.getSid()) > 9) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(60);
         gpibean.setContent("进入'散仙馆'");
         gpibean.setAct_id(1437);
         gpibean.setP1(90);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> arming_suit_tab(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act_bean = new GLN_List_Page_Item_Bean();
     String touser = "";
     int act1 = req.getP2();
     int thingtype = req.getP3();
     int thingid = req.getP4();
 
     int isnew = 0;
 
     String str = "";
     int type = req.getP1();
 
     if ((type < 1) || (type > 6)) {
       type = 1;
     }
     int typeid = 0;
 
     ArrayList list = null;
     int count = 0;
     String deleteword = "";
 
     if (type == 1) {
       list = new ArrayList();
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(1);
       tab.setPage_style(2);
       tab.setTitle("共工套装");
 
       list = ArmingLogic.getArmingSuitList(ses.getRoleid(), type - 1);
       Armingsuit suit = ArmingLogic.getArmingSuit(type - 1);
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("获取数据失败，请您尝试重新进入本页面");
         gpibean.setIs_NewLine(2);
         tab.list.add(gpibean);
       }
       else
       {
         if (suit != null) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("套装属性：");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(24);
           gpibean.setContent("穿戴全套套装可额外");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(24);
           gpibean.setContent(suit.getDescr());
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
 
         for (int i = 0; i < list.size(); i++) {
           Arming_Bean bean = (Arming_Bean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(22);
           gpibean.setContent(bean.getName());
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("   ");
           gpibean.setIs_NewLine(2);
           tab.list.add(gpibean);
 
           if (!bean.isCan_up_or_buy()) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("购买");
             gpibean.setAct_id(5523);
             gpibean.setP1(bean.getId());
             gpibean.setP2(bean.getLevel() - 1);
             gpibean.setP4(type);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
 
         }
 
       }
 
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("祝融套装");
       tab.setAct_id(5522);
       tab.setP1(2);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("刑天套装");
       tab.setAct_id(5522);
       tab.setP1(3);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("应龙套装");
       tab.setAct_id(5522);
       tab.setP1(4);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("雷神套装");
       tab.setAct_id(5522);
       tab.setP1(5);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("宝石兑换");
       tab.setAct_id(5522);
       tab.setP1(6);
       tablist.add(tab);
     }
     else if (type == 2) {
       list = new ArrayList();
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("共工套装");
       tab.setAct_id(5522);
       tab.setP1(1);
       tablist.add(tab);
 
       str = "共工套装";
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(1);
       tab.setPage_style(2);
       tab.setTitle("祝融套装");
 
       list = ArmingLogic.getArmingSuitList(ses.getRoleid(), type - 1);
       Armingsuit suit = ArmingLogic.getArmingSuit(type - 2);
       UserHasArmingSuit mysuit = null;
       mysuit = userArmingIsSuit(suit, ses.getRoleid());
       Armingsuit hasarm = ArmingLogic.getUserHasBuyOrUpArmclass(ses.getRoleid(), type - 2);
       boolean ff = userHasArmingSuit(hasarm);
       if ((hasarm != null) && (mysuit != null) && (ff)) {
         if (User.getLvl(ses.getSid()) >= (type - 1) * 10) {
           if (list.size() == 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("获取数据失败，请您尝试重新进入本页面");
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
           }
           else
           {
             Armingsuit suit1 = ArmingLogic.getArmingSuit(type - 1);
             if (suit1 != null) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("套装属性：");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(24);
               gpibean.setContent("穿戴全套套装可额外");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(24);
               gpibean.setContent(suit1.getDescr());
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             }
             for (int i = 0; i < list.size(); i++) {
               Arming_Bean bean = (Arming_Bean)list.get(i);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(22);
               gpibean.setContent(bean.getName());
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("   ");
               gpibean.setIs_NewLine(2);
               tab.list.add(gpibean);
 
               int oldarmid = 0;
               if (bean.isBody())
                 oldarmid = mysuit.getBody();
               else if (bean.isNeck())
                 oldarmid = mysuit.getNeck();
               else if (bean.isLeft_hand())
                 oldarmid = mysuit.getLeft_hand();
               else if (bean.isRight_hand())
                 oldarmid = mysuit.getRight_hand();
               else if (bean.isHead())
                 oldarmid = mysuit.getHead();
               else if (bean.isFoot()) {
                 oldarmid = mysuit.getFoot();
               }
               if (!bean.isCan_up_or_buy()) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("升级");
                 gpibean.setAct_id(5523);
                 gpibean.setP1(bean.getId());
                 gpibean.setP2(bean.getLevel() - 1);
                 gpibean.setP3(oldarmid);
                 gpibean.setP4(type);
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               }
             }
           }
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您还没有达到" + (type - 1) * 10 + "级,无法升级当前套装");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您还没有全套的共工套装,无法升级当前套装");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("刑天套装");
       tab.setAct_id(5522);
       tab.setP1(3);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("应龙套装");
       tab.setAct_id(5522);
       tab.setP1(4);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("雷神套装");
       tab.setAct_id(5522);
       tab.setP1(5);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("宝石兑换");
       tab.setAct_id(5522);
       tab.setP1(6);
       tablist.add(tab);
     } else if (type == 3) {
       list = new ArrayList();
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("共工套装");
       tab.setAct_id(5522);
       tab.setP1(1);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("祝融套装");
       tab.setAct_id(5522);
       tab.setP1(2);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(1);
       tab.setPage_style(2);
       tab.setTitle("刑天套装");
 
       list = ArmingLogic.getArmingSuitList(ses.getRoleid(), type - 1);
       Armingsuit suit = ArmingLogic.getArmingSuit(type - 2);
       UserHasArmingSuit mysuit = null;
       mysuit = userArmingIsSuit(suit, ses.getRoleid());
       Armingsuit hasarm = ArmingLogic.getUserHasBuyOrUpArmclass(ses.getRoleid(), type - 2);
       boolean ff = userHasArmingSuit(hasarm);
       if ((hasarm != null) && (mysuit != null) && (ff)) {
         if (User.getLvl(ses.getSid()) >= (type - 1) * 10) {
           if (list.size() == 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("获取数据失败，请您尝试重新进入本页面");
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
           }
           else
           {
             Armingsuit suit1 = ArmingLogic.getArmingSuit(type - 1);
             if (suit1 != null) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(24);
               gpibean.setContent("套装属性：");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(24);
               gpibean.setContent("穿戴全套套装可额外");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(suit1.getDescr());
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             }
             for (int i = 0; i < list.size(); i++) {
               Arming_Bean bean = (Arming_Bean)list.get(i);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(22);
               gpibean.setContent(bean.getName());
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("   ");
               gpibean.setIs_NewLine(2);
               tab.list.add(gpibean);
 
               int oldarmid = 0;
               if (bean.isBody())
                 oldarmid = mysuit.getBody();
               else if (bean.isNeck())
                 oldarmid = mysuit.getNeck();
               else if (bean.isLeft_hand())
                 oldarmid = mysuit.getLeft_hand();
               else if (bean.isRight_hand())
                 oldarmid = mysuit.getRight_hand();
               else if (bean.isHead())
                 oldarmid = mysuit.getHead();
               else if (bean.isFoot()) {
                 oldarmid = mysuit.getFoot();
               }
 
               if (!bean.isCan_up_or_buy()) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("升级");
                 gpibean.setAct_id(5523);
                 gpibean.setP1(bean.getId());
                 gpibean.setP2(bean.getLevel() - 1);
                 gpibean.setP3(oldarmid);
                 gpibean.setP4(type);
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               }
             }
           }
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您还没有达到" + (type - 1) * 10 + "级,无法升级当前套装");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您还没有全套的祝融套装,无法升级当前套装");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("应龙套装");
       tab.setAct_id(5522);
       tab.setP1(4);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("雷神套装");
       tab.setAct_id(5522);
       tab.setP1(5);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("宝石兑换");
       tab.setAct_id(5522);
       tab.setP1(6);
       tablist.add(tab);
     } else if (type == 4) {
       list = new ArrayList();
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("共工套装");
       tab.setAct_id(5522);
       tab.setP1(1);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("祝融套装");
       tab.setAct_id(5522);
       tab.setP1(2);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("刑天套装");
       tab.setAct_id(5522);
       tab.setP1(3);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(1);
       tab.setPage_style(2);
       tab.setTitle("应龙套装");
 
       list = ArmingLogic.getArmingSuitList(ses.getRoleid(), type - 1);
       Armingsuit suit = ArmingLogic.getArmingSuit(type - 2);
       UserHasArmingSuit mysuit = null;
       mysuit = userArmingIsSuit(suit, ses.getRoleid());
       Armingsuit hasarm = ArmingLogic.getUserHasBuyOrUpArmclass(ses.getRoleid(), type - 2);
       boolean ff = userHasArmingSuit(hasarm);
       if ((hasarm != null) && (mysuit != null) && (ff)) {
         if (User.getLvl(ses.getSid()) >= (type - 1) * 10) {
           if (list.size() == 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("获取数据失败，请您尝试重新进入本页面");
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
           }
           else
           {
             Armingsuit suit1 = ArmingLogic.getArmingSuit(type - 1);
             if (suit1 != null) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("套装属性：");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(24);
               gpibean.setContent("穿戴全套套装可额外");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(24);
               gpibean.setContent(suit1.getDescr());
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             }
 
             for (int i = 0; i < list.size(); i++) {
               Arming_Bean bean = (Arming_Bean)list.get(i);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(22);
               gpibean.setContent(bean.getName());
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("   ");
               gpibean.setIs_NewLine(2);
               tab.list.add(gpibean);
 
               int oldarmid = 0;
               if (bean.isBody())
                 oldarmid = mysuit.getBody();
               else if (bean.isNeck())
                 oldarmid = mysuit.getNeck();
               else if (bean.isLeft_hand())
                 oldarmid = mysuit.getLeft_hand();
               else if (bean.isRight_hand())
                 oldarmid = mysuit.getRight_hand();
               else if (bean.isHead())
                 oldarmid = mysuit.getHead();
               else if (bean.isFoot()) {
                 oldarmid = mysuit.getFoot();
               }
 
               if (!bean.isCan_up_or_buy()) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("升级");
                 gpibean.setAct_id(5523);
                 gpibean.setP1(bean.getId());
                 gpibean.setP2(bean.getLevel() - 1);
                 gpibean.setP3(oldarmid);
                 gpibean.setP4(type);
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               }
             }
           }
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您还没有达到" + (type - 1) * 10 + "级,无法升级当前套装");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您还没有全套的刑天套装,无法升级当前套装");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("雷神套装");
       tab.setAct_id(5522);
       tab.setP1(5);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("宝石兑换");
       tab.setAct_id(5522);
       tab.setP1(6);
       tablist.add(tab);
     } else if (type == 5) {
       list = new ArrayList();
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("共工套装");
       tab.setAct_id(5522);
       tab.setP1(1);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("祝融套装");
       tab.setAct_id(5522);
       tab.setP1(2);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("刑天套装");
       tab.setAct_id(5522);
       tab.setP1(3);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("应龙套装");
       tab.setAct_id(5522);
       tab.setP1(4);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(1);
       tab.setPage_style(2);
       tab.setTitle("雷神套装");
 
       list = ArmingLogic.getArmingSuitList(ses.getRoleid(), type - 1);
       Armingsuit suit = ArmingLogic.getArmingSuit(type - 2);
       UserHasArmingSuit mysuit = null;
       mysuit = userArmingIsSuit(suit, ses.getRoleid());
       Armingsuit hasarm = ArmingLogic.getUserHasBuyOrUpArmclass(ses.getRoleid(), type - 2);
       boolean ff = userHasArmingSuit(hasarm);
       if ((hasarm != null) && (mysuit != null) && (ff)) {
         if (User.getLvl(ses.getSid()) >= (type - 1) * 10) {
           if (list.size() == 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("获取数据失败，请您尝试重新进入本页面");
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
           }
           else
           {
             Armingsuit suit1 = ArmingLogic.getArmingSuit(type - 1);
             if (suit1 != null) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("套装属性：");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(24);
               gpibean.setContent("穿戴全套套装可额外");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(24);
               gpibean.setContent(suit1.getDescr());
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             }
             for (int i = 0; i < list.size(); i++) {
               Arming_Bean bean = (Arming_Bean)list.get(i);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(22);
               gpibean.setContent(bean.getName());
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("   ");
               gpibean.setIs_NewLine(2);
               tab.list.add(gpibean);
 
               int oldarmid = 0;
               if (bean.isBody())
                 oldarmid = mysuit.getBody();
               else if (bean.isNeck())
                 oldarmid = mysuit.getNeck();
               else if (bean.isLeft_hand())
                 oldarmid = mysuit.getLeft_hand();
               else if (bean.isRight_hand())
                 oldarmid = mysuit.getRight_hand();
               else if (bean.isHead())
                 oldarmid = mysuit.getHead();
               else if (bean.isFoot()) {
                 oldarmid = mysuit.getFoot();
               }
 
               if (!bean.isCan_up_or_buy()) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("升级");
                 gpibean.setAct_id(5523);
                 gpibean.setP1(bean.getId());
                 gpibean.setP2(bean.getLevel() - 1);
                 gpibean.setP3(oldarmid);
                 gpibean.setP4(type);
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               }
             }
           }
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您还没有达到" + (type - 1) * 10 + "级,无法升级当前套装");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您还没有全套的应龙套装,无法升级当前套装");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("宝石兑换");
       tab.setAct_id(5522);
       tab.setP1(6);
       tablist.add(tab);
     } else if (type == 6) {
       list = new ArrayList();
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("共工套装");
       tab.setAct_id(5522);
       tab.setP1(1);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("祝融套装");
       tab.setAct_id(5522);
       tab.setP1(2);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("刑天套装");
       tab.setAct_id(5522);
       tab.setP1(3);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(4);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("应龙套装");
       tab.setAct_id(5522);
       tab.setP1(4);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(5);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("雷神套装");
       tab.setAct_id(5522);
       tab.setP1(5);
       tablist.add(tab);
 
       tab = new GLN_TAB();
       tab.setPage_id(6);
       tab.setPage_type(1);
       tab.setPage_style(2);
       tab.setTitle("宝石兑换");
 
       list = ArmingLogic.getArmingSuitList(ses.getRoleid(), 4);
       Armingsuit suit = ArmingLogic.getArmingSuit(4);
       UserHasArmingSuit mysuit = null;
       mysuit = userArmingIsSuit(suit, ses.getRoleid());
       Armingsuit hasarm = ArmingLogic.getUserHasBuyOrUpArmclass(ses.getRoleid(), 4);
       boolean ff = userHasArmingSuit(hasarm);
       if ((hasarm != null) && (mysuit != null) && (ff)) {
         if (User.getLvl(ses.getSid()) >= (type - 1) * 10) {
           if (list.size() == 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("获取数据失败，请您尝试重新进入本页面");
             gpibean.setIs_NewLine(2);
             tab.list.add(gpibean);
           }
           else
           {
             for (int i = 0; i < list.size(); i++) {
               Arming_Bean bean = (Arming_Bean)list.get(i);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(bean.getName());
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("   ");
               gpibean.setIs_NewLine(2);
               tab.list.add(gpibean);
 
               int oldarmid = 0;
               if (bean.isBody())
                 oldarmid = mysuit.getBody();
               else if (bean.isNeck())
                 oldarmid = mysuit.getNeck();
               else if (bean.isLeft_hand())
                 oldarmid = mysuit.getLeft_hand();
               else if (bean.isRight_hand())
                 oldarmid = mysuit.getRight_hand();
               else if (bean.isHead())
                 oldarmid = mysuit.getHead();
               else if (bean.isFoot()) {
                 oldarmid = mysuit.getFoot();
               }
 
               if (oldarmid > 0) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("兑换");
                 gpibean.setAct_id(5526);
                 gpibean.setP1(oldarmid);
                 gpibean.setP4(type);
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               }
             }
           }
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您还没有达到" + (type - 1) * 10 + "级,无法兑换宝石");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您还没有全套的雷神套装,无法兑换宝石");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static UserHasArmingSuit userArmingIsSuit(Armingsuit suit, int roleid) {
     boolean body = false;
     boolean head = false;
     boolean foot = false;
     boolean left_hand = false;
     boolean right_hand = false;
     boolean neck = false;
 
     UserHasArmingSuit mysuit = new UserHasArmingSuit();
     ArrayList list = ArmingLogic.getUserArmingListALL(roleid);
     if ((list == null) && (list.size() < 6)) {
       return null;
     }
     for (int i = 0; i < list.size(); i++) {
       Arming_Bean bean = (Arming_Bean)list.get(i);
       if ((suit.getBody() == bean.getClass_id()) && (!body)) {
         body = true;
         mysuit.setBody(bean.getId());
       }
       if ((suit.getFoot() == bean.getClass_id()) && (!foot)) {
         foot = true;
         mysuit.setFoot(bean.getId());
       }
       if ((suit.getLeft_hand() == bean.getClass_id()) && (!left_hand)) {
         left_hand = true;
         mysuit.setLeft_hand(bean.getId());
       }
       if ((suit.getRight_hand() == bean.getClass_id()) && (!right_hand)) {
         right_hand = true;
         mysuit.setRight_hand(bean.getId());
       }
       if ((suit.getNeck() == bean.getClass_id()) && (!neck)) {
         neck = true;
         mysuit.setNeck(bean.getId());
       }
       if ((suit.getHead() == bean.getClass_id()) && (!head)) {
         head = true;
         mysuit.setHead(bean.getId());
       }
       if ((head) && (neck) && (left_hand) && (right_hand) && (body) && (foot)) {
         return mysuit;
       }
 
     }
 
     return mysuit;
   }
 
   public static boolean userHasArmingSuit(Armingsuit suit) {
     if ((suit != null) && (suit.getBody() > 0) && (suit.getLeft_hand() > 0) && (suit.getRight_hand() > 0) && (suit.getHead() > 0) && 
       (suit.getNeck() > 0) && (suit.getFoot() > 0)) {
       return true;
     }
 
     return false;
   }
 
   public static ArrayList<GLN_TAB> hanfeng_jinquan(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
     int pageid = req.getP5();
     int type = req.getP1();
     int make = req.getP4();
     String str = "";
     if ((type < 1) || (type > 2)) {
       type = 2;
     }
 
     if (type == 1)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("查看金券");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(16);
       gpibean.setContent("欢迎您使用汉风金券");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(16);
       gpibean.setContent("请点击按钮查看金券");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(99);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       ArrayList<JinQuanBean> list = BankLogic.getJinQuanList(ses.getRoleid());
       if (list.size() > 0) {
         for (JinQuanBean jqBean : list) {
           String str1 = "";
           int type1 = 15;
           if (jqBean.getStatus() == 1) {
             str1 = "(激活)";
           } else if (jqBean.getStatus() == 2) {
             str1 = "(锁)";
           } else if (jqBean.getStatus() == 3) {
             type = 10;
             str1 = "(废券)";
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(type1);
           gpibean.setContent("汉风" + jqBean.getRmb() + "元金券" + str1);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("    ");
           gpibean.setIs_NewLine(2);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("查看");
           gpibean.setAct_id(6039);
           gpibean.setP1(jqBean.getId());
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("您没有汉风金券哦");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(99);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("介绍:激活后获取卡号与密码,通过卡号和密码可在汉风游戏任意区的钱庄兑换金砖,暂时不使用可以将金券上锁,上锁后金券不能激活,交易,和丢弃.");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(" ");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("金券充值");
       tab.setAct_id(6036);
       tab.setP1(2);
       tablist.add(tab);
     }
     else if (type == 2)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("查看金券");
       tab.setAct_id(6036);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(1);
       tab.setPage_style(3);
       tab.setTitle("金券充值");
 
       String cardNum = "";
       String password = "";
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("输入金券卡号:");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent(cardNum);
       gpibean.setP1(20);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("输入金券密码:");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent(password);
       gpibean.setP1(10);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(56);
       gpibean.setContent("确定兑换");
       gpibean.setAct_id(6043);
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(99);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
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
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("卡" + bean.getCardnum() + tstr);
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
       }
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> vip_desc_tab(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int type = req.getP1();
     int target = req.getP2();
     String str = "";
     int id = req.getP4();
 
     int roleid = ses.getRoleid();
     if (id != 0) {
       roleid = id;
     }
 
     VipRoleInfo vip = VipLogic.getUserVipInfo(roleid);
     int maxtab = 5;
 
     if (maxtab < SanGuoUtil.VIP_LVL_LIMIT + 2) {
       maxtab = SanGuoUtil.VIP_LVL_LIMIT + 2;
     }
     if ((type < 1) || (type > 2)) {
       type = 1;
     }
 
     boolean has = false;
     int cc = 22;
 
     if (type == 1) {
       ArrayList list = new ArrayList();
       str = "您暂时没有物品";
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(1);
       tab.setPage_style(2);
       tab.setTitle("vip");
 
       if (((vip != null) && (target > vip.getLevel())) || (vip == null)) {
         has = true;
         cc = 26;
       }
       if (target == 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("vip");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("下一等级");
         gpibean.setAct_id(6209);
         gpibean.setP1(1);
         gpibean.setP2(target + 1);
         gpibean.setP3(1);
         gpibean.setP4(roleid);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
       }
       else if (target == SanGuoUtil.VIP_LVL_LIMIT)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("上一等级");
         gpibean.setAct_id(6209);
         gpibean.setP1(1);
         gpibean.setP2(target - 1);
         gpibean.setP3(1);
         gpibean.setP4(roleid);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("vip-" + target);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("上一等级");
         gpibean.setAct_id(6209);
         gpibean.setP1(1);
         gpibean.setP2(target - 1);
         gpibean.setP3(1);
         gpibean.setP4(roleid);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("vip-" + target);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("下一等级");
         gpibean.setAct_id(6209);
         gpibean.setP1(1);
         gpibean.setP2(target + 1);
         gpibean.setP3(1);
         gpibean.setP4(roleid);
         gpibean.setIs_NewLine(0);
         tab.list.add(gpibean);
       }
 
       int[] vc = VipLogic.getVipCount();
       int vcount = 0;
       if ((vc != null) && (vc[0] != 0)) {
         vcount = vc[0];
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(22);
       gpibean.setContent("当前vip玩家共有" + vcount + "人");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       if (target == 0) {
         if (has) {
           int gold = getVipLvlNeedGold(target);
           int needgold = gold;
           if (vip != null) {
             needgold = gold - VipLogic.getUserVIPGold(roleid).intValue();
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(22);
           gpibean.setContent("您升级到vip还需" + needgold + "元");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("充值");
           gpibean.setAct_id(1198);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         if (has)
           gpibean.setContent("1.解除20级以内地图场景级别限制(未激活)");
         else {
           gpibean.setContent("1.解除20级以内地图场景级别限制(已激活)");
         }
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         gpibean.setContent("2.赠送巨灵神令牌10个");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         VipRoleGetPrize prize = VipLogic.getUserCanGetVipPrize(roleid, target);
         if ((prize != null) && (ses.getRoleid() == roleid)) {
           if (prize.getGid412() > 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("领取");
             gpibean.setAct_id(6210);
             gpibean.setP1(412);
             gpibean.setP2(target);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(cc);
             gpibean.setContent("(已领取)");
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         if (has)
           gpibean.setContent("3.授权乾坤血包使用3天(打怪战斗结束后自动恢复，不消耗药品)(未激活)");
         else {
           gpibean.setContent("3.授权乾坤血包使用3天(打怪战斗结束后自动恢复，不消耗药品)(已激活)");
         }
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
       else if (target == 1) {
         if ((has) && (ses.getRoleid() == roleid)) {
           int gold = getVipLvlNeedGold(target);
           int needgold = gold;
           if (vip != null) {
             needgold = gold - VipLogic.getUserVIPGold(roleid).intValue();
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(22);
           gpibean.setContent("您升级到vip" + target + "还需" + needgold + "元");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("充值");
           gpibean.setAct_id(1198);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         if (has)
           gpibean.setContent("1.每天可额外采摘1个仙桃(未激活)");
         else {
           gpibean.setContent("1.每天可额外采摘1个仙桃(已激活)");
         }
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         if (has)
           gpibean.setContent("2.无视自身级别，可设置仙宠等级30级以下的任何仙宠参战(未激活)");
         else {
           gpibean.setContent("2.无视自身级别，可设置仙宠等级30级以下的任何仙宠参战(已激活)(仙宠大于玩家10级将无法获得经验)");
         }
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         if (has)
           gpibean.setContent("3.解除30级以内地图场景级别限制(未激活)");
         else {
           gpibean.setContent("3.解除30级以内地图场景级别限制(已激活)");
         }
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         gpibean.setContent("4.赠送龙宫宝库套装5折优惠券3张");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         VipRoleGetPrize prize = VipLogic.getUserCanGetVipPrize(roleid, target);
         if ((prize != null) && (ses.getRoleid() == roleid)) {
           if (prize.getGid416() > 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("领取");
             gpibean.setAct_id(6210);
             gpibean.setP1(416);
             gpibean.setP2(target);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(cc);
             gpibean.setContent("(已领取)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         gpibean.setContent("5.赠送巨灵神令牌30个");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         if ((prize != null) && (ses.getRoleid() == roleid)) {
           if (prize.getGid412() > 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("领取");
             gpibean.setAct_id(6210);
             gpibean.setP1(412);
             gpibean.setP2(target);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(cc);
             gpibean.setContent("(已领取)");
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         if (has)
           gpibean.setContent("6.授权乾坤血包使用3天,如果您之前的乾坤血包未到有效期时间将叠加(打怪战斗结束后自动恢复，不消耗药品)(未激活)");
         else {
           gpibean.setContent("6.授权乾坤血包使用3天,如果您之前的乾坤血包未到有效期时间将叠加(打怪战斗结束后自动恢复，不消耗药品)(已激活)");
         }
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       } else if (target == 2) {
         if ((has) && (ses.getRoleid() == roleid)) {
           int gold = getVipLvlNeedGold(target);
           int needgold = gold;
           if (vip != null) {
             needgold = gold - VipLogic.getUserVIPGold(roleid).intValue();
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(22);
           gpibean.setContent("您升级到vip" + target + "还需" + needgold + "元");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("充值");
           gpibean.setAct_id(1198);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         if (has)
           gpibean.setContent("1.得到仙宠指挥旗(未激活)");
         else {
           gpibean.setContent("1.得到仙宠指挥旗(已激活)");
         }
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);

         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         if (has)
           gpibean.setContent("2.升级到每天可额外采摘2个仙桃(未激活)");
         else {
           gpibean.setContent("2.升级到每天可额外采摘2个仙桃(已激活)");
         }
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         if (has)
           gpibean.setContent("3.无需到20就可率领2名仙宠参战(未激活)");
         else {
           gpibean.setContent("3.无需到20就可率领2名仙宠参战(已激活)");
         }
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         gpibean.setContent("4.获赠随机散仙1名");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         VipRoleGetCortege getcor = VipLogic.getUserVIPGetCortege(roleid, target);
         if (ses.getRoleid() == roleid) {
           if (getcor != null) {
             if ((getcor.getState() == 0) && (getcor.getCortegeid() == 0)) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6211);
               gpibean.setP1(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("领取");
             gpibean.setAct_id(6211);
             gpibean.setP1(target);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
 
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         gpibean.setContent("5.赠送龙宫宝库套装5折优惠券3张");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         VipRoleGetPrize prize = VipLogic.getUserCanGetVipPrize(roleid, target);
         if ((prize != null) && (ses.getRoleid() == roleid)) {
           if (prize.getGid416() > 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("领取");
             gpibean.setAct_id(6210);
             gpibean.setP1(416);
             gpibean.setP2(target);
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(cc);
             gpibean.setContent("(已领取)");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         gpibean.setContent("6.赠送哪吒令牌50个");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         if ((prize != null) && (ses.getRoleid() == roleid)) {
           if (prize.getGid413() > 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("领取");
             gpibean.setAct_id(6210);
             gpibean.setP1(413);
             gpibean.setP2(target);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(cc);
             gpibean.setContent("(已领取)");
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         if (has)
           gpibean.setContent("7.授权乾坤血包使用3天,如果您之前的乾坤血包未到有效期时间将叠加(打怪战斗结束后自动恢复，不消耗药品)(未激活)");
         else {
           gpibean.setContent("7.授权乾坤血包使用3天,如果您之前的乾坤血包未到有效期时间将叠加(打怪战斗结束后自动恢复，不消耗药品)(已激活)");
         }
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       } else if (target == 3) {
         if ((has) && (ses.getRoleid() == roleid)) {
           int gold = getVipLvlNeedGold(target);
           int needgold = gold;
           if (vip != null) {
             needgold = gold - VipLogic.getUserVIPGold(roleid).intValue();
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(22);
           gpibean.setContent("您升级到vip" + target + "还需" + needgold + "元");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("充值");
           gpibean.setAct_id(1198);
           gpibean.setIs_NewLine(0);
           tab.list.add(gpibean);
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         if (has)
           gpibean.setContent("1.无视目前级别，立即开启挖宝玩法(未激活)");
         else {
           gpibean.setContent("1.无视目前级别，立即开启挖宝玩法(已激活)");
         }
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         if (has)
           gpibean.setContent("2.开启所有交易功能(未激活)");
         else {
           gpibean.setContent("2.开启所有交易功能(已激活)");
         }
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
		
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         if (has)
           gpibean.setContent("3.升级到每天可额外采摘3个仙桃(未激活)");
         else {
           gpibean.setContent("3.升级到每天可额外采摘3个仙桃(已激活)");
         }
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         if (has)
           gpibean.setContent("4.无需到40级就可率领3名仙宠参战(未激活)");
         else {
           gpibean.setContent("4.无需到40级就可率领3名仙宠参战(已激活)");
         }
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         if (has)
           gpibean.setContent("5.无视级别限制，每天可以最多修炼5颗金丹(未激活)");
         else {
           gpibean.setContent("5.无视级别限制，每天可以最多修炼5颗金丹(已激活)");
         }
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         if (has)
           gpibean.setContent("6.解除40级以内地图场景级别限制(未激活)");
         else {
           gpibean.setContent("6.解除40级以内地图场景级别限制(已激活)");
         }
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         gpibean.setContent("7.获赠随机散仙1名");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         VipRoleGetPrize prize = VipLogic.getUserCanGetVipPrize(roleid, target);
         VipRoleGetCortege getcor = VipLogic.getUserVIPGetCortege(roleid, target);
         if (ses.getRoleid() == roleid) {
           if (getcor != null) {
             if ((getcor.getState() == 0) && (getcor.getCortegeid() == 0)) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6211);
               gpibean.setP1(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("领取");
             gpibean.setAct_id(6211);
             gpibean.setP1(target);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
 
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         gpibean.setContent("8.赠送仙宠神通丹20个");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         if ((prize != null) && (ses.getRoleid() == roleid)) {
           if (prize.getGid418() > 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("领取");
             gpibean.setAct_id(6210);
             gpibean.setP1(418);
             gpibean.setP2(target);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(cc);
             gpibean.setContent("(已领取)");
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         gpibean.setContent("9.赠送散仙令牌100个");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         if (prize != null) {
           if ((prize.getGid414() > 0) && (ses.getRoleid() == roleid)) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("领取");
             gpibean.setAct_id(6210);
             gpibean.setP1(414);
             gpibean.setP2(target);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(cc);
             gpibean.setContent("(已领取)");
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         if (has)
           gpibean.setContent("10.授权乾坤血包使用3天,如果您之前的乾坤血包未到有效期时间将叠加(打怪战斗结束后自动恢复，不消耗药品)(未激活)");
         else {
           gpibean.setContent("10.授权乾坤血包使用3天,如果您之前的乾坤血包未到有效期时间将叠加(打怪战斗结束后自动恢复，不消耗药品)(已激活)");
         }
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
 
         if (!SanGuoUtil.getAppname().equals("sky")) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("11.战斗助手每次战斗生效5次");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         }
       }
       else if (target == 4) {
         if (target > SanGuoUtil.VIP_LVL_LIMIT) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("当前vip级别未开放，继续充值也会有效累计总额，待此vip开放时直接可直接获得升级");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         } else {
           if ((has) && (ses.getRoleid() == roleid)) {
             int gold = getVipLvlNeedGold(target);
             int needgold = gold;
             if (vip != null) {
               needgold = gold - VipLogic.getUserVIPGold(roleid).intValue();
             }
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(22);
             gpibean.setContent("您升级到vip" + target + "还需" + needgold + "元");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("充值");
             gpibean.setAct_id(1198);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("1.得到散仙指挥旗(打怪升级时参战散仙经验值加倍)(未激活)");
           else {
             gpibean.setContent("1.得到散仙指挥旗(打怪升级时参战散仙经验值加倍)(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("2.每天可以额外做1次跑环任务(未激活)");
           else {
             gpibean.setContent("2.每天可以额外做1次跑环任务(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("3.无视自身级别，可设置仙宠等级40级以下的任何仙宠参战(未激活)");
           else {
             gpibean.setContent("3.无视自身级别，可设置仙宠等级40级以下的任何仙宠参战(已激活)(仙宠大于玩家10级将无法获得经验)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("4.得到自身打怪基础经验值增加10%(未激活)");
           else {
             gpibean.setContent("4.得到自身打怪基础经验值增加10%(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("5.获赠随机金仙1名");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           VipRoleGetPrize prize = VipLogic.getUserCanGetVipPrize(roleid, target);
           VipRoleGetCortege getcor = VipLogic.getUserVIPGetCortege(roleid, target);
           if (ses.getRoleid() == roleid) {
             if (getcor != null) {
               if ((getcor.getState() == 0) && (getcor.getCortegeid() == 0)) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(53);
                 gpibean.setContent("领取");
                 gpibean.setAct_id(6211);
                 gpibean.setP1(target);
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               } else {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(cc);
                 gpibean.setContent("(已领取)");
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               }
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6211);
               gpibean.setP1(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
 
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("6.赠送仙宠神通丹20个");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid418() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(418);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("7.赠送救命毫毛1根");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid387() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(387);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("8.赠送散仙令牌100个");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid414() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(414);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("9.授权乾坤血包使用3天,如果您之前的乾坤血包未到有效期时间将叠加(打怪战斗结束后自动恢复，不消耗药品)(未激活)");
           else {
             gpibean.setContent("9.授权乾坤血包使用3天,如果您之前的乾坤血包未到有效期时间将叠加(打怪战斗结束后自动恢复，不消耗药品)(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if (!SanGuoUtil.getAppname().equals("sky")) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(cc);
             gpibean.setContent("10.战斗助手每次战斗生效10次");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
         }
       } else if (target == 5) {
         if (target > SanGuoUtil.VIP_LVL_LIMIT) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("当前vip级别未开放，继续充值也会有效累计总额，待此vip开放时直接可直接获得升级");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         } else {
           if ((has) && (ses.getRoleid() == roleid)) {
             int gold = getVipLvlNeedGold(target);
             int needgold = gold;
             if (vip != null) {
               needgold = gold - VipLogic.getUserVIPGold(roleid).intValue();
             }
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(22);
             gpibean.setContent("您升级到vip" + target + "还需" + needgold + "元");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("充值");
             gpibean.setAct_id(1198);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("1.参战仙宠打怪基础经验值增加10%(未激活)");
           else {
             gpibean.setContent("1.参战仙宠打怪基础经验值增加10%(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("2.每天可以额外做2次跑环任务(未激活)");
           else {
             gpibean.setContent("2.每天可以额外做2次跑环任务(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("3.无视级别，每天可以最多修炼10颗金丹(未激活)");
           else {
             gpibean.setContent("3.无视级别，每天可以最多修炼10颗金丹(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("4.解除50级以内地图场景级别限制(未激活)");
           else {
             gpibean.setContent("4.解除50级以内地图场景级别限制(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("5.获赠金仙1馆2馆自选金仙1名");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           VipRoleGetPrize prize = VipLogic.getUserCanGetVipPrize(roleid, target);
           VipRoleGetCortege getcor = VipLogic.getUserVIPGetCortege(roleid, target);
           if (ses.getRoleid() == roleid) {
             if (getcor != null) {
               if ((getcor.getState() == 0) && (getcor.getCortegeid() == 0)) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(53);
                 gpibean.setContent("领取");
                 gpibean.setAct_id(6211);
                 gpibean.setP1(target);
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               } else {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(cc);
                 gpibean.setContent("(已领取)");
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               }
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6211);
               gpibean.setP1(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
 
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("6.赠送仙宠神通丹20个");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid418() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(418);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("7.赠送1把诛仙剑");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid257() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(257);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("8.赠送可改变一次个性头像的“七十二变”1个");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid420() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(420);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("9.赠送金仙令牌100个");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid415() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(415);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("10.授权乾坤血包使用15天,如果您之前的乾坤血包未到有效期时间将叠加(打怪战斗结束后自动恢复，不消耗药品)(未激活)");
           else {
             gpibean.setContent("10.授权乾坤血包使用15天,如果您之前的乾坤血包未到有效期时间将叠加(打怪战斗结束后自动恢复，不消耗药品)(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if (!SanGuoUtil.getAppname().equals("sky")) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(cc);
             gpibean.setContent("11.战斗助手每次战斗生效20次");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
         }
       } else if (target == 6) {
         if (target > SanGuoUtil.VIP_LVL_LIMIT) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("当前vip级别未开放，继续充值也会有效累计总额，待此vip开放时直接可直接获得升级");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         } else {
           if ((has) && (ses.getRoleid() == roleid)) {
             int gold = getVipLvlNeedGold(target);
             int needgold = gold;
             if (vip != null) {
               needgold = gold - VipLogic.getUserVIPGold(roleid).intValue();
             }
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(22);
             gpibean.setContent("您升级到vip" + target + "还需" + needgold + "元");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("充值");
             gpibean.setAct_id(1198);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("1.赠送随机10级宝石一颗(未激活,激活此VIP即可获得)");
           else {
             gpibean.setContent("1.赠送随机10级宝石一颗(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("2.无需转职70级以上即可使用合成1-7级宝石功能特权(未激活)");
           else {
             gpibean.setContent("2.无需转职70级以上即可使用合成1-7级宝石功能特权(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("3.在线道行修行系统每天有效道行乘以1.2(未激活)");
           else {
             gpibean.setContent("3.在线道行修行系统每天有效道行乘以1.2(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("4.升级到每天可以额外做3次跑环任务(未激活)");
           else {
             gpibean.setContent("4.升级到每天可以额外做3次跑环任务(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("5.无视目前级别，可直接率领最高50级的副将参战(未激活)");
           else {
             gpibean.setContent("5.无视目前级别，可直接率领最高50级的副将参战(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("6.获赠第三批自选金仙1名");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           VipRoleGetPrize prize = VipLogic.getUserCanGetVipPrize(roleid, target);
           VipRoleGetCortege getcor = VipLogic.getUserVIPGetCortege(roleid, target);
           if (ses.getRoleid() == roleid) {
             if (getcor != null) {
               if ((getcor.getState() == 0) && (getcor.getCortegeid() == 0)) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(53);
                 gpibean.setContent("领取");
                 gpibean.setAct_id(6211);
                 gpibean.setP1(target);
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               } else {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(cc);
                 gpibean.setContent("(已领取)");
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               }
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6211);
               gpibean.setP1(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
 
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("7.赠送仙宠神通丹20个");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid418() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(418);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("8.赠送1把诛仙剑");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid257() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(257);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
 
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("9.赠送金仙令牌100个");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid415() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(415);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("10.授权乾坤血包使用15天,如果您之前的乾坤血包未到有效期时间将叠加(打怪战斗结束后自动恢复，不消耗药品)(未激活)");
           else {
             gpibean.setContent("10.授权乾坤血包使用15天,如果您之前的乾坤血包未到有效期时间将叠加(打怪战斗结束后自动恢复，不消耗药品)(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if (!SanGuoUtil.getAppname().equals("sky")) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(cc);
             gpibean.setContent("11.战斗助手每次战斗生效40次");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
         }
       } else if (target == 7) {
         if (target > SanGuoUtil.VIP_LVL_LIMIT) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("当前vip级别未开放，继续充值也会有效累计总额，待此vip开放时直接可直接获得升级");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         } else {
           if ((has) && (ses.getRoleid() == roleid)) {
             int gold = getVipLvlNeedGold(target);
             int needgold = gold;
             if (vip != null) {
               needgold = gold - VipLogic.getUserVIPGold(roleid).intValue();
             }
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(22);
             gpibean.setContent("您升级到vip" + target + "还需" + needgold + "元");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("充值");
             gpibean.setAct_id(1198);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("1.赠送随机10级宝石一颗(未激活,激活此VIP即可获得)");
           else {
             gpibean.setContent("1.赠送随机10级宝石一颗(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("2.无需转职70级以上即可使用合成1-8级宝石功能特权(未激活)");
           else {
             gpibean.setContent("2.无需转职70级以上即可使用合成1-8级宝石功能特权(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("3.在线道行修行系统每天有效道行乘以1.4(未激活)");
           else {
             gpibean.setContent("3.在线道行修行系统每天有效道行乘以1.4(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("4.无视目前级别，可直接率领最高60级的副将参战(未激活)");
           else {
             gpibean.setContent("4.无视目前级别，可直接率领最高60级的副将参战(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("5.获赠第四批自选金仙1名");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           VipRoleGetPrize prize = VipLogic.getUserCanGetVipPrize(roleid, target);
           VipRoleGetCortege getcor = VipLogic.getUserVIPGetCortege(roleid, target);
           if (ses.getRoleid() == roleid) {
             if (getcor != null) {
               if ((getcor.getState() == 0) && (getcor.getCortegeid() == 0)) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(53);
                 gpibean.setContent("领取");
                 gpibean.setAct_id(6211);
                 gpibean.setP1(target);
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               } else {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(cc);
                 gpibean.setContent("(已领取)");
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               }
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6211);
               gpibean.setP1(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
 
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("6.赠送仙宠神通丹50个");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid418() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(418);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("7.赠送1把诛仙剑");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid257() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(257);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("8.赠送1个完美丹(绑定),可以直接将仙宠物全部属性培养到最完美");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid459() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(459);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("9.赠送金仙令牌100个");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid415() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(415);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("10.授权乾坤血包使用15天,如果您之前的乾坤血包未到有效期时间将叠加(打怪战斗结束后自动恢复，不消耗药品)(未激活)");
           else {
             gpibean.setContent("10.授权乾坤血包使用15天,如果您之前的乾坤血包未到有效期时间将叠加(打怪战斗结束后自动恢复，不消耗药品)(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("11.解除70级以内地图场景级别限制(未激活)");
           else {
             gpibean.setContent("11.解除70级以内地图场景级别限制(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if (!SanGuoUtil.getAppname().equals("sky")) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(cc);
             gpibean.setContent("12.战斗助手每次战斗生效60次");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
           }
         }
       }
       else if (target == 8)
       {
         if (target > SanGuoUtil.VIP_LVL_LIMIT) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("当前vip级别未开放，继续充值也会有效累计总额，待此vip开放时直接可直接获得升级");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
         } else {
           if ((has) && (ses.getRoleid() == roleid)) {
             int gold = getVipLvlNeedGold(target);
             int needgold = gold;
             if (vip != null) {
               needgold = gold - VipLogic.getUserVIPGold(roleid).intValue();
             }
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(22);
             gpibean.setContent("您升级到vip" + target + "还需" + needgold + "元");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("充值");
             gpibean.setAct_id(1198);
             gpibean.setIs_NewLine(0);
             tab.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("1.赠送随机10级宝石一颗(未激活,激活此VIP即可获得)");
           else {
             gpibean.setContent("1.赠送随机10级宝石一颗(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("2.无需转职70级以上即可使用合成1-9级宝石功能特权(未激活)");
           else {
             gpibean.setContent("2.无需转职70级以上即可使用合成1-9级宝石功能特权(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("3.在线道行修行系统每天有效道行乘以1.6(未激活)");
           else {
             gpibean.setContent("3.在线道行修行系统每天有效道行乘以1.6(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("4.无视目前级别，可直接率领最高70级的副将参战(未激活)");
           else {
             gpibean.setContent("4.无视目前级别，可直接率领最高70级的副将参战(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("5.获赠第五批自选金仙1名");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           VipRoleGetPrize prize = VipLogic.getUserCanGetVipPrize(roleid, target);
           VipRoleGetCortege getcor = VipLogic.getUserVIPGetCortege(roleid, target);
           if (ses.getRoleid() == roleid) {
             if (getcor != null) {
               if ((getcor.getState() == 0) && (getcor.getCortegeid() == 0)) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(53);
                 gpibean.setContent("领取");
                 gpibean.setAct_id(6211);
                 gpibean.setP1(target);
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               } else {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(cc);
                 gpibean.setContent("(已领取)");
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               }
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6211);
               gpibean.setP1(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
 
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("6.赠送仙宠神通丹50个");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid418() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(418);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("7.赠送1把诛仙剑");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid257() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(257);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("8.赠送1个完美丹(绑定),可以直接将仙宠物全部属性培养到最完美");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid459() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(459);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("9.赠送1个转生丹(绑定)，可保留级别一次洗掉副将所有点数，重新分配点数的珍贵宝物。");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid460() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(460);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(1);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           gpibean.setContent("10.赠送金仙令牌100个");
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if ((prize != null) && (ses.getRoleid() == roleid)) {
             if (prize.getGid415() > 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(6210);
               gpibean.setP1(415);
               gpibean.setP2(target);
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(cc);
               gpibean.setContent("(已领取)");
               gpibean.setIs_NewLine(0);
               tab.list.add(gpibean);
             }
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("11.授权乾坤血包使用15天,如果您之前的乾坤血包未到有效期时间将叠加(打怪战斗结束后自动恢复，不消耗药品)(未激活)");
           else {
             gpibean.setContent("11.授权乾坤血包使用15天,如果您之前的乾坤血包未到有效期时间将叠加(打怪战斗结束后自动恢复，不消耗药品)(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(cc);
           if (has)
             gpibean.setContent("12.解除80级以内地图场景级别限制(未激活)");
           else {
             gpibean.setContent("12.解除80级以内地图场景级别限制(已激活)");
           }
           gpibean.setIs_NewLine(1);
           tab.list.add(gpibean);
 
           if (!SanGuoUtil.getAppname().equals("sky")) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(cc);
             gpibean.setContent("13.战斗助手每次战斗生效80次");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(cc);
             gpibean.setContent("14.获得改名权限一次");
             gpibean.setIs_NewLine(1);
             tab.list.add(gpibean);
 
             if (VipLogic.getUserVIPLevel(ses.getRoleid()).getLevel() == 8) {
               if (VipLogic.getUserCanGetVipRename(roleid) == 0) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(53);
                 gpibean.setContent("领取");
                 gpibean.setAct_id(6634);
                 gpibean.setIs_NewLine(0);
                 gpibean.setP2(type);
                 gpibean.setP3(target);
                 tab.list.add(gpibean);
               } else {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(cc);
                 gpibean.setContent("(已领取)");
                 gpibean.setIs_NewLine(0);
                 tab.list.add(gpibean);
               }
             }
           }
         }
       }
       else if (target == 9) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(cc);
         gpibean.setContent("当前vip级别未开放，继续充值也会有效累计总额，待此vip开放时直接可直接获得升级");
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("vip说明");
       tab.setAct_id(6209);
       tab.setP1(2);
       tab.setP2(1);
       tablist.add(tab);
     }
     else if (type == 2) {
       ArrayList list = new ArrayList();
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("vip");
       tab.setAct_id(6209);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(1);
       tab.setPage_style(2);
       tab.setTitle("vip说明");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(" 1.vip系统是赠送给充值玩家的额外特权福利，符合条件时即可自动获得，并不需要专门购买。");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("2.一次性充值达到更高vip标准时，直接获得前面所有vip特权，如直接充值100元即可获得vip1和vip2的全部特权。");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("3.当某级别VIP尚未开放，继续充值时也不会浪费，而是会累计，待此vip开放时即可直接获得。");
       gpibean.setIs_NewLine(1);
       tab.list.add(gpibean);
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static int getVipLvlNeedGold(int lvl) {
     int gold = 1;
     if (lvl == 0)
       gold = 1;
     else if (lvl == 1)
       gold = 50;
     else if (lvl == 2)
       gold = 100;
     else if (lvl == 3)
       gold = 200;
     else if (lvl == 4)
       gold = 500;
     else if (lvl == 5)
       gold = 1000;
     else if (lvl == 6)
       gold = 2000;
     else if (lvl == 7)
       gold = 4000;
     else if (lvl == 8) {
       gold = 10000;
     }
     return gold;
   }
 
   public static ArrayList<GLN_TAB> send_horse_list_get(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
     ArrayList list = new ArrayList();
     int type = req.getP1();
     list = HorseLogic.getHorseTypeByTypeid(type);
 
     if ((list != null) && (list.size() > 0)) {
       tab.setPage_type(5);
       tab.setPage_style(2);
       int i = 0;
       for (int k = 0; k < list.size() + 1; k++) {
         if (k < list.size()) {
           HorseType bean = (HorseType)list.get(k);
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           if (k == 0) {
             gpibean2.setContent(bean.getName() + "(可领取)");
             gpibean2.setType(22);
           } else {
             gpibean2.setContent(bean.getName() + "(不可领取)");
             gpibean2.setType(26);
           }
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("领取");
           act.setAct_id(4424);
           act.setP1(bean.getId());
           act.setP2(bean.getTypeid());
 
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(Integer.valueOf(bean.getImg()).intValue());
 
           gpibean.setRoletype(bean.getRole_type());
           gpibean.setName(bean.getName());
           gpibean.setDescr(" 气血初值:" + bean.getHp_ini() + "\n\r 法力初值:" + bean.getMp_ini() + "\n\r 攻击初值:" + bean.getAp_ini() + "\n\r 速度初值:" + bean.getSp_ini());
           gpibean.setR(250);
           gpibean.setG(180);
           gpibean.setB(0);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean2 = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2.setContent("仙宠说明");
           gpibean2.setIs_NewLine(1);
           gpibean2.setType(10);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("查看");
           act.setAct_id(4426);
           gpibean.button.add(act);
 
           gpibean.setShow(1);
           gpibean.setSrc_id(0);
           gpibean.setRoletype(0);
           gpibean.setName(" ");
           gpibean.setDescr(" ");
           gpibean.setR(0);
           gpibean.setG(0);
           gpibean.setB(0);
         }
 
         tab.list.add(gpibean);
       }
 
     }
 
     tablist.add(tab);
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> send_zhuanzhi_horse_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
     ArrayList list = new ArrayList();
     list = HorseLogic.getHorseTypeByTypeid(4);
 
     if ((list != null) && (list.size() > 0)) {
       tab.setPage_type(5);
       tab.setPage_style(2);
       int i = 0;
       for (int k = 0; k < list.size(); k++) {
         HorseType bean = (HorseType)list.get(k);
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setContent(bean.getName());
         gpibean2.setType(22);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("购买");
         act.setAct_id(4428);
         act.setP1(bean.getId());
         act.setP2(100);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(Integer.valueOf(bean.getImg()).intValue());
 
         gpibean.setRoletype(bean.getRole_type());
         gpibean.setName(bean.getName());
         String str = "";
         if (bean.getHp_ini() != -1000) {
           str = str + " 气血初值:" + bean.getHp_ini();
         }
         if (bean.getMp_ini() != -1000) {
           str = str + " 法力初值:" + bean.getMp_ini();
         }
         if (bean.getAp_ini() != -1000) {
           str = str + " 攻击初值:" + bean.getAp_ini();
         }
         if (bean.getSp_ini() != -1000) {
           str = str + " 速度初值:" + bean.getSp_ini();
         }
         gpibean.setDescr(str);
         gpibean.setR(250);
         gpibean.setG(180);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
 
     }
 
     tablist.add(tab);
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> send_horse_list_lvlup(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
     ArrayList list = new ArrayList();
     int type = req.getP1();
     list = HorseLogic.getHorseTypeByTypeid(3);
     HorseBean horse = HorseLogic.getMyVIPHorse(ses.getRoleid());
     VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
     if (vip == null) {
       RequestProcess.sendMsgBox(rps, "您还不是VIP用户，无法升级神兽坐骑");
       return null;
     }
     if (vip.getLevel() < 2) {
       RequestProcess.sendMsgBox(rps, "您还不是VIP2级用户，无法升级神兽坐骑");
       return null;
     }
 
     if (horse == null) {
       RequestProcess.sendMsgBox(rps, "您没有可升级为神兽坐骑的VIP坐骑");
       return null;
     }
     if (horse.getLvl() < 30) {
       RequestProcess.sendMsgBox(rps, "您的VIP坐骑还不足30级，无法升级为神兽坐骑");
       return null;
     }
     if (TempLogic.getUserGold(ses.getRoleid()) < 4980) {
       RequestProcess.sendMsgBox(rps, "您的金砖不足4980金，无法升级为神兽坐骑");
       return null;
     }
 
     if ((list != null) && (list.size() > 0)) {
       tab.setPage_type(5);
       tab.setPage_style(2);
       for (int k = 0; k < list.size(); k++) {
         HorseType bean = (HorseType)list.get(k);
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setContent(bean.getName());
         gpibean2.setType(22);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("查看");
         act.setAct_id(4426);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("升级");
         act.setAct_id(4425);
         act.setP1(bean.getId());
         act.setP2(bean.getTypeid());
         gpibean.button.add(act);
 
         gpibean.setShow(1);
 
         gpibean.setSrc_id(0);
 
         gpibean.setRoletype(bean.getRole_type());
         gpibean.setName(bean.getName());
         String str = "";
         if (bean.isHpEffect()) {
           str = str + " 血:" + bean.getHp_ini() + "\n\r";
         }
         if (bean.isMpEffect()) {
           str = str + " 法:" + bean.getMp_ini() + "\n\r";
         }
         if (bean.isApEffect()) {
           str = str + " 攻:" + bean.getAp_ini() + "\n\r";
         }
         if (bean.isSpEffect()) {
           str = str + " 速:" + bean.getSp_ini() + "\n\r";
         }
         gpibean.setDescr(str);
         gpibean.setR(250);
         gpibean.setG(180);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
     }
 
     tablist.add(tab);
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> send_horse_list_all(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
     ArrayList list = new ArrayList();
     int type = req.getP1();
     int lastpage = req.getP5();
     list = HorseLogic.getHorseTypeList();
 
     if ((list != null) && (list.size() > 0)) {
       tab.setPage_type(5);
       tab.setPage_style(2);
       int i = 0;
       for (int k = 0; k < list.size(); k++)
       {
         HorseType bean = (HorseType)list.get(k);
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setContent(bean.getName());
         gpibean2.setType(22);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(4426);
         act.setP1(bean.getId());
         act.setP5(4421);
 
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(Integer.valueOf(bean.getImg()).intValue());
 
         gpibean.setRoletype(bean.getRole_type());
         gpibean.setName(bean.getName());
         String str = "100级属性";
         if (bean.isHpEffect()) {
           str = str + " 血:" + HorseLogic.getHorseHp(bean.getId(), 100, 100, bean.getCzl_ini()) + "\n\r";
         }
         if (bean.isMpEffect()) {
           str = str + " 法:" + HorseLogic.getHorseMp(bean.getId(), 100, 100, bean.getCzl_ini()) + "\n\r";
         }
         if (bean.isApEffect()) {
           str = str + " 攻:" + HorseLogic.getHorseAp(bean.getId(), 100, 100, bean.getCzl_ini()) + "\n\r";
         }
         if (bean.isSpEffect()) {
           str = str + " 速:" + HorseLogic.getHorseSp(bean.getId(), 100, bean.getCzl_ini()) + "\n\r";
         }
         gpibean.setDescr(str);
         gpibean.setR(250);
         gpibean.setG(180);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
 
     }
 
     tablist.add(tab);
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> help_fight_player_list(SanguoRequest req, SanguoResponse rps) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int count = 0;
     if (Session.getSessions() != null) {
       tab.setPage_type(5);
       tab.setPage_style(2);
       int i = 0;
       for (Enumeration e = Session.getSessions(); e.hasMoreElements(); ) {
         Session sess = (Session)e.nextElement();
         UserRole user = TempLogic.getUserRoleBuf(sess.getRoleid());
         count++;
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setContent("(" + user.getLvl() + "级" + RoleLogic.getRoleType(user.getRoletype()).getName() + ")" + user.getName());
         gpibean2.setIs_NewLine(1);
         gpibean2.setType(22);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("助战");
         act.setAct_id(6103);
         act.setP1(sess.getRoleid());
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         int hp = User.getMaxHp(user.getId(), user.getRoletype(), user.getLvl(), user.getHp_p() + User.getRoleArmingHp_p(user.getId()));
         int mp = User.getMaxMp(user.getId(), user.getRoletype(), user.getLvl(), user.getMp_p() + User.getRoleArmingMp_p(user.getId()));
         int ap = User.getAp(user.getId(), user.getRoletype(), user.getLvl(), user.getAp_p());
         int sp = User.getSp(user.getId(), user.getRoletype(), user.getSp_p() + User.getRoleArmingSp_p(user.getId()));
         int df = User.getDf(user.getId(), user.getHp_p());
 
         gpibean.setSrc_id(user.getModeid() + 2000000);
 
         gpibean.setRoletype(user.getRoletype());
         gpibean.setName(user.getName());
         gpibean.setDescr(" 血:" + hp + "\n\r 法:" + mp + "\n\r 攻:" + ap + "\n\r 防:" + df + "\n\r 速:" + sp);
         gpibean.setR(250);
         gpibean.setG(180);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
         if (count > 9)
           break;
       }
     }
     else
     {
       tab = new GLN_TAB();
       tab.setPage_type(2);
       tab.setPage_style(3);
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("暂时还没有在线玩家");
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
       tab.list.add(gpibean);
     }
 
     tablist.add(tab);
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> choose_cortege_list_to_transform(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     ArrayList<CortegeBean> list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
     ArrayList new_list = new ArrayList();
     for (CortegeBean c : list) {
       if ((c.getRoletype() < 10) && (c.getLvl() >= 100) && (c.getSort() != 5)) {
         new_list.add(c);
       }
       if ((SanGuoUtil.CAN_ZZ_ROLE) && (c.getRoletype() < 100) && (c.getLvl() >= 120) && (c.getSort() != 5)) {
         new_list.add(c);
       }
     }
 
     list = new ArrayList(new_list);
 
     if (list.size() > 0) {
       tab.setPage_type(5);
       tab.setPage_style(3);
       int N = 0;
       if (list.size() % 10 > 0)
       {
         N = list.size() / 10;
         N++;
       } else {
         N = list.size() / 10;
       }
 
       int pageid = req.getP5();
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(6203);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         tab.list.add(gpibean);
       }
       int pAGE_COUNT = 10;
       int count = 0;
       int start = pAGE_COUNT * pageid;
       int i = start;
       do {
         CortegeBean bean = (CortegeBean)list.get(i);
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("(" + bean.getLvl() + "级)" + bean.getName());
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("转职");
         act.setAct_id(1101);
         act.setP1(bean.getId());
         act.setP5(10000);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(1009);
         act.setP4(1100);
         act.setP1(bean.getId());
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         int ap = Formulary.calcNpcMaxAp(bean.getId(), bean.getLvl(), 
           bean.getAp_p(), bean.getCzl(), bean.getAp_ini());
         int sp = Formulary.calcNpcMaxSp(bean.getId(), bean.getCzl(), 
           bean.getSp_p(), bean.getSp_ini());
         int df = Formulary.calcNpcDf(bean.getHp_p(), bean.getLvl());
 
         gpibean.setSrc_id(bean.getResourceid() + 2200000);
         gpibean.setRoletype(bean.getRoletype());
         gpibean.setName(bean.getName());
         gpibean.setDescr(" 血:" + bean.getHp() + "\n\r 法:" + 
           bean.getMp() + "\n\r 攻:" + ap + "\n\r 防:" + df + 
           "\n\r 速:" + sp);
         gpibean.setR(250);
         gpibean.setG(180);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
 
         i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
     }
     else
     {
       tab = new GLN_TAB();
       tab.setPage_type(2);
       tab.setPage_style(3);
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("您还没有可转职的仙宠,使用仙宠金丹可迅速提高仙宠等级");
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
       tab.list.add(gpibean);
     }
 
     tablist.add(tab);
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> user_transfer_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int pageid = req.getP5();
     int type = req.getP1();
     int order_type = req.getP2();
     String str = "";
     if ((type < 1) || (type > 3)) {
       type = 1;
     }
 
     if (type == 1)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(5);
       tab.setPage_style(3);
       tab.setTitle("佛");
 
       for (int i = 1; i <= 6; i++) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(com.game.xiyou.logic.TransformLogic.PLAYER_ROLE[type][(i - 1)]);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("转职");
         act.setAct_id(10001);
         act.setP1(type);
         act.setP2(i);
         act.setP3(1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(i + 2000000);
         gpibean.setRoletype(1);
         gpibean.setName(com.game.xiyou.logic.TransformLogic.PLAYER_ROLE[type][(i - 1)]);
         gpibean.setDescr(com.game.xiyou.logic.TransformLogic.PLAYER_ROLE_INFO[type][(i - 1)]);
         gpibean.setR(250);
         gpibean.setG(180);
         gpibean.setB(0);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("妖");
       tab.setAct_id(1002);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙");
       tab.setAct_id(1002);
       tab.setP1(3);
       tablist.add(tab);
     }
     else if (type == 2) {
       ArrayList list = new ArrayList();
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("佛");
       tab.setAct_id(1002);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(5);
       tab.setPage_style(3);
       tab.setTitle("妖");
 
       for (int i = 1; i <= 6; i++) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(com.game.xiyou.logic.TransformLogic.PLAYER_ROLE[type][(i - 1)]);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("转职");
         act.setAct_id(10001);
         act.setP1(3);
         act.setP2(i);
         act.setP3(1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(i + 6 + 2000000);
         gpibean.setRoletype(3);
         gpibean.setName(com.game.xiyou.logic.TransformLogic.PLAYER_ROLE[type][(i - 1)]);
         gpibean.setDescr(com.game.xiyou.logic.TransformLogic.PLAYER_ROLE_INFO[type][(i - 1)]);
         gpibean.setR(250);
         gpibean.setG(180);
         gpibean.setB(0);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(3);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("仙");
       tab.setAct_id(1002);
       tab.setP1(3);
       tablist.add(tab);
     }
     else if (type == 3) {
       ArrayList list = new ArrayList();
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("佛");
       tab.setAct_id(1002);
       tab.setP1(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("妖");
       tab.setAct_id(1002);
       tab.setP1(2);
       tablist.add(tab);
 
       type = 3;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(5);
       tab.setPage_style(3);
       tab.setTitle("仙");
 
       for (int i = 1; i <= 6; i++) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(com.game.xiyou.logic.TransformLogic.PLAYER_ROLE[type][(i - 1)]);
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("转职");
         act.setAct_id(10001);
         act.setP1(2);
         act.setP2(i);
         act.setP3(1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(i + 12 + 2000000);
         gpibean.setRoletype(2);
         gpibean.setName(com.game.xiyou.logic.TransformLogic.PLAYER_ROLE[type][(i - 1)]);
         gpibean.setDescr(com.game.xiyou.logic.TransformLogic.PLAYER_ROLE_INFO[type][(i - 1)]);
         gpibean.setR(250);
         gpibean.setG(180);
         gpibean.setB(0);
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> hospital_buy_bd_medicinal_tab(SanguoRequest req, SanguoResponse rps, Session ses, SiteBean site)
   {
     ArrayList hplist = null;
     ArrayList mplist = null;
     ArrayList list = null;
     ArrayList mygoods = null;
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
 
     hplist = BourseLogic.getShopGoodsList(1, site.getId(), 1);
     mplist = BourseLogic.getShopGoodsList(2, site.getId(), 1);
     int pageid = req.getP5();
     int pid = 0;
     for (int k = 0; k < 2; k++) {
       if (k == 0) {
         list = hplist;
         tab = new GLN_TAB();
         tab.setPage_id(1);
         tab.setPage_type(2);
         tab.setPage_style(9);
         tab.setTitle("补气血药");
       } else if (k == 1) {
         list = mplist;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(2);
         tab.setPage_style(9);
         tab.setTitle("补法力药");
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(15);
       gpibean2.setContent("注:使用绑定银购买的药品将不能进行邮寄交易等操作.");
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
       tab.list.add(gpibean);
 
       if (list.size() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("暂时没有可供应的商品");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
         tab.list.add(gpibean);
       }
       else
       {
         int N = 0;
         if (list.size() % 80 > 0) {
           N = list.size() / 80;
           N++;
         } else {
           N = list.size() / 80;
         }
         if (k == 0)
           pid = pageid;
         else {
           pid = pageid;
         }
 
         if (pid >= N) {
           pid = 0;
         }
         if (N > 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2 = new GLN_Page_Item_Bean();
           gpibean2.setType(10);
           gpibean2.setContent("更多");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("更多");
           act.setAct_id(5500);
           if (k == 0)
             act.setP1(1);
           else {
             act.setP1(2);
           }
           act.setP5(pid);
           gpibean.button.add(act);
           tab.list.add(gpibean);
         }
 
         int pAGE_COUNT = 80;
         int start = pAGE_COUNT * pid;
 
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++) {
           Goods_Bean bean = (Goods_Bean)list.get(i);
           gpibean = new GLN_Page_Item_Bean();
           itemlist = new ArrayList();
           gpibean2 = new GLN_Page_Item_Bean();
           gpibean2.setType(10);
           gpibean2.setContent(bean.getName() + "(" + 
             bean.getBuy_price() + "绑银)");
           gpibean2.setIs_NewLine(1);
           itemlist.add(gpibean2);
           gpibean.setItem(itemlist);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("购买");
           act.setAct_id(1243);
           act.setP1(bean.getId());
           if (k == 0)
             act.setP2(1);
           else if (k == 1) {
             act.setP2(2);
           }
           act.setP3(99);
           gpibean.button.add(act);
 
           act = new GLN_List_Page_Item_Bean();
           act.setName("详细");
           act.setAct_id(1242);
           act.setP1(bean.getId());
           if (k == 0)
             act.setP2(1);
           else if (k == 1) {
             act.setP2(2);
           }
           act.setP4(99);
           gpibean.button.add(act);
 
           tab.list.add(gpibean);
         }
       }
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static ArrayList<GLN_TAB> send_shop_zh_goods_list(SanguoRequest req, SanguoResponse rps, Session ses, int good_type)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int type = req.getP2();
 
     if ((type < 1) || (type > 2)) {
       type = 1;
     }
 
     ArrayList list = new ArrayList();
     SiteBean site = User.getUserCurSite(ses.getSid());
     list = BourseLogic.getShopGoodsList(good_type, site.getId(), 3);
 
     if (type == 1)
     {
       type = 1;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(5);
       tab.setPage_style(3);
       tab.setTitle("普通银购买");
 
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
       if (N > 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1265);
         act.setP1(good_type);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
 
       int pAGE_COUNT = 80;
       int start = pAGE_COUNT * pageid;
 
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         Goods_Bean bean = (Goods_Bean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(bean.getName() + "(" + bean.getBuy_price() + ")");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(1267);
         act.setP1(bean.getId());
         act.setP2(good_type);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("购买");
         act.setAct_id(1268);
         act.setP1(bean.getId());
         act.setP2(good_type);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
 
         gpibean.setSrc_id(bean.getPic() + 200000);
         gpibean.setRoletype(0);
         gpibean.setName(bean.getName());
         gpibean.setDescr(bean.getDescr());
         gpibean.setR(250);
         gpibean.setG(180);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(2);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("绑定银购买");
       tab.setAct_id(1265);
       tab.setP1(good_type);
       tab.setP2(2);
       tablist.add(tab);
     }
     else if (type == 2)
     {
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(3);
       tab.setPage_style(3);
       tab.setTitle("普通银购买");
       tab.setAct_id(1265);
       tab.setP1(4);
       tab.setP2(1);
       tablist.add(tab);
 
       type = 2;
       tab = new GLN_TAB();
       tab.setPage_id(1);
       tab.setPage_type(5);
       tab.setPage_style(3);
       tab.setTitle("绑定银购买");
 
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
       if (N > 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("更多");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1265);
         act.setP1(good_type);
         act.setP5(pageid + 1);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
         gpibean.setSrc_id(0);
         gpibean.setRoletype(0);
         gpibean.setName(" ");
         gpibean.setDescr(" ");
         gpibean.setR(0);
         gpibean.setG(0);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
 
       int pAGE_COUNT = 80;
       int start = pAGE_COUNT * pageid;
 
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         Goods_Bean bean = (Goods_Bean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent(bean.getName() + "(" + bean.getBuy_price() + ")");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(1267);
         act.setP1(bean.getId());
         act.setP2(good_type);
         act.setP3(99);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("购买");
         act.setAct_id(1268);
         act.setP1(bean.getId());
         act.setP2(good_type);
         act.setP3(99);
         gpibean.button.add(act);
 
         gpibean.setShow(1);
 
         gpibean.setSrc_id(bean.getPic() + 200000);
         gpibean.setRoletype(0);
         gpibean.setName(bean.getName());
         gpibean.setDescr(bean.getDescr());
         gpibean.setR(250);
         gpibean.setG(180);
         gpibean.setB(0);
 
         tab.list.add(gpibean);
       }
 
       tablist.add(tab);
     }
 
     return tablist;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestTab
 * JD-Core Version:    0.6.2
 */