 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.HDUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.Armingsuit;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.MyBagBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.TalentBean;
 import com.game.xiyou.bean.User_Arming_Profile_Bean;
 import com.game.xiyou.db.ArmingDAO;
 import com.game.xiyou.db.ArmingShopDAO;
 import com.game.xiyou.db.GoodsDAO;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.LockLogic;
 import com.game.xiyou.logic.PayYHJ_Logic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.sjgo5.forum.Util;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Date;
 import java.util.HashMap;
 import java.util.Map;
 import java.util.Random;
 
 public class RequestMyArticle
 {
   private static String goods_hc_s = "";
 
   public static int send_item_myphysic(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
 
     int type = req.getP1();
 
     if (req.getP2() == 1000) {
       RequestProcess.sendCancelQRTN(rps);
       SiteBean site = User.getUserCurSite(ses.getSid());
       RequestProcess.send_Site_Npc_List(req, rps, ses, site);
     }
 
     gpPack.setPage_id(1055);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
     gpPack.setPage_tab(1);
     gpPack.setPage_action(1);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if ((type < 1) || (type > 4)) {
       type = 1;
     }
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.myarticle_tab(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_item_myarming_list(SanguoRequest req, SanguoResponse rps, Session ses) {
     int type = req.getP1();
     int eq = req.getP2();
     int aid = req.getP3();
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1056);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("装备");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("我的装备");
     gpibean.setAct_id(1130);
     gpibean.setP2(2);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (type == 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("药品");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(1055);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("装备");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("矿石");
       gpibean.setIs_NewLine(0);
       gpibean.setAct_id(1057);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("杂物");
       gpibean.setIs_NewLine(0);
       gpibean.setAct_id(1058);
       gpPack.list.add(gpibean);
     }
 
     if (eq == 2)
     {
       ArmingLogic.unfixArming(ses.getRoleid(), type, ses.getSid());
     }
     else if ((eq == 1) && (aid > 0))
     {
       Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid);
       String xg = "";
       if (ab != null)
       {
         xg = ab.getXG();
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(12);
       gpibean.setContent(ab.getName() + "装备成功." + xg);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     ArrayList list;
  
     if (type == 0)
     {
       list = ArmingLogic.getInnUserArmingList(ses.getRoleid());
     }
     else
     {
       list = ArmingLogic.getUserArmingList(type, ses.getRoleid());
     }
 
     User_Arming_Profile_Bean uab = ArmingLogic.getUserProfile(ses.getRoleid());
     int now_eq = 0;
     if (type > 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您目前有" + list.size() + "个" + com.game.xiyou.logic.ArmingShopLogic.type_names[(type - 1)]);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       switch (type)
       {
       case 1:
         now_eq = uab.getHead();
         break;
       case 2:
         now_eq = uab.getRight_hand();
         break;
       case 3:
         now_eq = uab.getBody();
         break;
       case 4:
         now_eq = uab.getNeck();
         break;
       case 5:
         now_eq = uab.getLeft_hand();
         break;
       case 6:
         now_eq = uab.getFoot();
       }
     }
 
     if (list.size() == 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您暂时没有装备");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (type > 0)
     {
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
         gpibean.setAct_id(1056);
         gpibean.setP1(type);
         gpibean.setP2(eq);
         gpibean.setP3(aid);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int pAGE_COUNT = 80;
       int start = pAGE_COUNT * pageid;
 
       int i = start;
       do {
         Arming_Bean bean = (Arming_Bean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setIs_NewLine(1);
         gpibean.setAct_id(1062);
         gpibean.setP3(bean.getId());
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(" + bean.getLevel() + "级)");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
         int actStr = 0;
         if (bean.getId() == now_eq) {
           actStr = 1;
         }
         if (User.isFight(ses.getSid())) {
           actStr = 2;
         }
         if (actStr == 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("   ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("装备");
           gpibean.setIs_NewLine(0);
           gpibean.setAct_id(1056);
           gpibean.setP1(type);
           gpibean.setP2(1);
           gpibean.setP3(bean.getId());
           gpPack.list.add(gpibean);
         }
         if (actStr == 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("   ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("卸下");
           gpibean.setIs_NewLine(0);
           gpibean.setAct_id(1056);
           gpibean.setP1(type);
           gpibean.setP2(2);
           gpPack.list.add(gpibean);
         }
         i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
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
 
       int pageid = req.getP5();
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(1056);
         gpibean.setP1(type);
         gpibean.setP2(eq);
         gpibean.setP3(aid);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int pAGE_COUNT = 80;
       int start = pAGE_COUNT * pageid;
 
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         Arming_Bean bean = (Arming_Bean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setIs_NewLine(1);
         gpibean.setAct_id(1062);
         gpibean.setP3(bean.getId());
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(" + bean.getLevel() + "级)");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
         int actStr = 0;
         if (User.isFight(ses.getSid()))
         {
           actStr = 2;
         }
         if (actStr == 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("   ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("装备");
           gpibean.setIs_NewLine(0);
           gpibean.setAct_id(1056);
           gpibean.setP1(type);
           gpibean.setP2(1);
           gpibean.setP3(bean.getId());
           gpPack.list.add(gpibean);
         }
       }
 
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_item_myarming_eq_error(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int aid = req.getP3();
     int type = req.getP2();
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     boolean flag = true;
 
     gpPack.setPage_id(1063);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("装备");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid, ses.getRoleid());
     if (ab != null)
     {
       flag = false;
       String ab_need = ab.getNeed(ses.getSid());
       ab_need = ab_need.replace("<br/>", "");
       String str = "现在无法满足" + ab.getName() + "装备条件," + ab_need;
       RequestProcess.sendMsgBox(rps, str);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "所选武器不存在");
     }
 
     if (type == 0)
     {
       gpPack.setRtn_act_id(1055);
     }
     else
     {
       gpPack.setRtn_act_id(1055);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int IsSuccess(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int type = req.getP2();
 
     int aid = req.getP1();
     int rr = 0;
     int msg_id = 0;
     int type1 = 0;
     if (type == 0)
       type1 = 1;
     else if (type == 1)
       type1 = 4;
     else if (type == 2)
       type1 = 5;
     else if (type == 3)
       type1 = 3;
     else if (type == 4)
       type1 = 2;
     else if (type == 5) {
       type1 = 6;
     }
 
     if (aid == 0)
     {
       ArmingLogic.unfixArming(ses.getRoleid(), type1, ses.getSid());
     }
     else if (aid > 0)
     {
       Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid, ses.getRoleid());
       if (ab != null)
       {
         rr = ArmingLogic.eqArming(ses.getRoleid(), type, aid, ses.getSid());
 
         if (rr == -1)
         {
           msg_id = 1;
         }
       }
     }
     if ((aid > 0) && (rr == 1))
     {
       msg_id = 0;
     }
     return msg_id;
   }
 
   public static int SuccessOrFall(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int type = req.getP2();
 
     int aid = req.getP1();
     int rr = 0;
     int msg_id = 0;
     int type1 = 0;
     if (type == 0)
       type1 = 1;
     else if (type == 1)
       type1 = 4;
     else if (type == 2)
       type1 = 5;
     else if (type == 3)
       type1 = 3;
     else if (type == 4)
       type1 = 2;
     else if (type == 5) {
       type1 = 6;
     }
 
     if (aid == 0)
     {
       ArmingLogic.unfixArming(ses.getRoleid(), type1, ses.getSid());
       ArmingLogic.clearUserArmingsBuf(ses.getRoleid());
       msg_id = 2;
     }
     else if (aid > 0)
     {
       Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid, ses.getRoleid());
       if (ab != null)
       {
         rr = ArmingLogic.eqArming(ses.getRoleid(), type, aid, ses.getSid());
 
         if (rr == -1)
         {
           msg_id = 1;
         }
       }
     }
     if ((aid > 0) && (rr == 1))
     {
       msg_id = 0;
       ArmingLogic.clearUserArmingsBuf(ses.getRoleid());
     }
     return msg_id;
   }
 
   public static int send_item_myore(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1057);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("矿石");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("我的装备");
     gpibean.setAct_id(1130);
     gpibean.setP2(3);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("药品");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(1055);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("装备");
     gpibean.setIs_NewLine(0);
     gpibean.setAct_id(1056);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("矿石");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("杂物");
     gpibean.setIs_NewLine(0);
     gpibean.setAct_id(1058);
     gpPack.list.add(gpibean);
 
     ArrayList list_Stone = ArmingLogic.getUserStoneList(ses.getRoleid());
 
     ArrayList list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 5);
 
     int N = 0;
     if ((list.size() + list_Stone.size()) % 100 > 0)
     {
       N = (list.size() + list_Stone.size()) / 100;
       N++;
     } else {
       N = (list.size() + list_Stone.size()) / 100;
     }
 
     int pageid = req.getP5();
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(1057);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
 
     if ((list.size() == 0) && (list_Stone.size() == 0))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您暂时没有矿石");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       int i = start;
       if (list.size() > 0)
       {
         do
         {
           MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(75);
           gpibean.setContent(bean.getName());
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(1060);
           gpibean.setP1(bean.getId());
           gpibean.setP2(5);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + bean.getNum() + ")");
           gpibean.setIs_NewLine(0);
           gpibean.setAct_id(1060);
           gpibean.setP1(bean.getId());
           gpibean.setP2(5);
           gpPack.list.add(gpibean);
 
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
       }
 
       for (; (i < start + pAGE_COUNT) && (i < list_Stone.size() + list.size()); i++)
       {
         StoneBean bean = (StoneBean)list_Stone.get(i - list.size());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(75);
         gpibean.setContent(bean.getLevel() + "级" + bean.getName());
         gpibean.setAct_id(1064);
         gpibean.setP1(bean.getId());
         gpibean.setIs_NewLine(1);
 
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_mygoods(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1058);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("杂物");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("我的装备");
     gpibean.setAct_id(1130);
     gpibean.setP2(4);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("药品");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(1055);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("装备");
     gpibean.setIs_NewLine(0);
     gpibean.setAct_id(1056);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("矿石");
     gpibean.setIs_NewLine(0);
     gpibean.setAct_id(1057);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("杂物");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     ArrayList list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 4);
     if (list.size() == 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您暂时没有此类物品");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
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
         gpibean.setAct_id(1058);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int pAGE_COUNT = 50;
       int start = pAGE_COUNT * pageid;
 
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(75);
         gpibean.setContent(bean.getName());
         gpibean.setIs_NewLine(1);
         gpibean.setAct_id(1060);
         gpibean.setP1(bean.getId());
         gpibean.setP2(4);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(" + bean.getNum() + ")");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         if (((bean.getAtt() == 1) || (bean.getAtt() == 2)) && (!User.isFight(ses.getSid())))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("      ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("使用");
           gpibean.setIs_NewLine(0);
           gpibean.setAct_id(1061);
           gpibean.setP1(bean.getId());
           gpibean.setP2(4);
           gpPack.list.add(gpibean);
         }
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_goos_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int gid = req.getP1();
     int type = req.getP2();
 
     int cid = req.getP3();
     int locid = req.getP4();
     int retype = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(1060);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (type == 5)
     {
       gpPack.setRtn_p1(3);
       gpPack.setRtn_act_id(1055);
     }
     if (type == 4)
     {
       gpPack.setRtn_p1(4);
       gpPack.setRtn_act_id(1055);
     }
     if (type == 1)
     {
       gpPack.setRtn_p1(1);
       gpPack.setRtn_act_id(1055);
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if (mgb != null)
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       gpibean.setContent(200000 + mgb.getPic());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (mgb.getAdd_mp() > 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("法力值:+" + mgb.getAdd_mp());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (mgb.getAdd_mp_rate() > 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("法力值:+" + mgb.getAdd_mp_rate());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (mgb.getAdd_hp() > 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("气血值:+" + mgb.getAdd_hp());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (mgb.getAdd_hp_rate() > 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("气血值:+" + mgb.getAdd_hp_rate());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if ((mgb.getId() >= 160) && (mgb.getId() <= 240)) {
         Map map1 = CortegeLogic.CortegeBookUtil(mgb.getId());
         int book_id = ((Integer)map1.get("book_id")).intValue();
         int value = ((Integer)map1.get("value")).intValue();
         int limit_chapter = ((Integer)map1.get("limit_chapter")).intValue();
         Map map2 = CortegeLogic.reverseCortegeBookUtil(book_id, limit_chapter);
         String bookname = (String)map2.get("bookname");
         String chaptername = (String)map2.get("chaptername");
         String effect = (String)map2.get("effect");
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("宝物:" + bookname);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
         if (chaptername != null) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("章节:" + chaptername);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("领悟值:" + value);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
         if (chaptername != null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("效果:增加");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(effect);
           gpibean.setIs_NewLine(0);
           gpibean.setAct_id(1065);
           gpibean.setP1(gid);
           gpibean.setP2(cid);
           gpibean.setP3(4);
           gpibean.setP4(type);
           gpibean.setP5(locid);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("效果:增加领悟值");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       } else { if ((mgb.getId() >= 242) && (mgb.getId() <= 245));
         switch (gid)
         {
         case 242:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("效果:可洗10点体质");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           break;
         case 243:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("效果:可洗10点慧根");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           break;
         case 244:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("效果:可洗10点力量");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           break;
         case 245:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("效果:可洗10点敏捷");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           break;
         default:
             break;
          }
           String lvl_str = "--";
 
           if (mgb.getLevel() > 0)
           {
              lvl_str = Integer.toString(mgb.getLevel());
           }
           
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("等级:" + lvl_str);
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
 
       if ((mgb.getId() >= 160) && (mgb.getId() <= 240)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("古籍修炼说明");
         gpibean.setIs_NewLine(1);
         gpibean.setAct_id(1067);
         gpibean.setP1(type);
         gpibean.setP2(2);
         gpibean.setP3(cid);
         gpibean.setP4(gid);
         gpibean.setP5(locid);
 
         gpPack.list.add(gpibean);
       }
 
       if ((mgb.getPresent() == 0) || (mgb.getType() == 8))
       {
         if (((mgb.getAtt() == 1) || (mgb.getAtt() == 2)) && (!User.isFight(ses.getSid())))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent(" 使用 ");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(1061);
           gpibean.setP1(gid);
           gpibean.setP2(type);
           gpPack.list.add(gpibean);
 
           if ((gid != 427) && (gid != 426) && (gid != 425) && (gid != 424)) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent(" 丢弃 ");
             gpibean.setIs_NewLine(0);
             gpibean.setAct_id(1068);
             gpibean.setP1(gid);
             gpibean.setP2(type);
             gpPack.list.add(gpibean);
           }
 
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent(" 丢弃 ");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(1068);
           gpibean.setP1(gid);
           gpibean.setP2(type);
           gpPack.list.add(gpibean);
         }
 
       }
       else if (((mgb.getAtt() == 1) || (mgb.getAtt() == 2)) && (!User.isFight(ses.getSid())))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent(" 使用 ");
         gpibean.setIs_NewLine(1);
         gpibean.setAct_id(1061);
         gpibean.setP1(gid);
         gpibean.setP2(type);
         gpPack.list.add(gpibean);
       }
 
       int defaultHpGoodsId = User.getDefaultHpGoods(ses.getSid());
       int defaultMpGoodsId = User.getDefaultMpGoods(ses.getSid());
       if (((mgb.getType() != 1) && (mgb.getType() != 2)) || (gid == defaultHpGoodsId) || (gid == defaultMpGoodsId))
       {
         if (mgb.getId() == 241)
         {
           if (PayYHJ_Logic.get_UserHasYHJ(ses.getRoleid()))
           {
             Date limit_date = PayYHJ_Logic.get_User_PayYHJ_LimitDate(ses.getRoleid());
             SimpleDateFormat df = new SimpleDateFormat("yyyy.MM.dd");
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("失效日期:" + df.format(limit_date));
             gpibean.setIs_NewLine(1);
             gpibean.setP1(gid);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("激活状态:" + (PayYHJ_Logic.get_User_PayYHJ_State(ses.getRoleid()) ? "已激活" : "未激活"));
             gpibean.setIs_NewLine(1);
             gpibean.setP1(gid);
             gpPack.list.add(gpibean);
 
             if (!PayYHJ_Logic.get_User_PayYHJ_State(ses.getRoleid()))
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("优惠充值");
               gpibean.setIs_NewLine(1);
               gpibean.setAct_id(1070);
               gpibean.setP1(1);
               gpibean.setP2(type);
               gpPack.list.add(gpibean);
             }
             else
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("优惠充值");
               gpibean.setIs_NewLine(1);
               gpibean.setAct_id(1071);
               gpPack.list.add(gpibean);
             }
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("此优惠券已经过期失效,将被自动销毁");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
             Goods_Logic.userAddGoods(ses.getRoleid(), 241, -10, 26);
           }
         }
       }
     } else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_quick_use_phy(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int rtype = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1059);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("快速恢复");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SiteBean site = User.getUserCurSite(ses.getSid());
     if (!User.isFight(ses.getSid()))
     {
       ArrayList hp_list = Goods_Logic.getUserPhysicList(ses.getRoleid(), 1);
       ArrayList mp_list = Goods_Logic.getUserPhysicList(ses.getRoleid(), 2);
 
       if ((hp_list.size() == 0) && (mp_list.size() == 0))
       {
         flag = false;
 
         RequestProcess.sendMsgBox(rps, "您的药品数量不足无法快速恢复");
       }
       else
       {
         int hp_index = 0;
         int mp_index = 0;
         int hp = 0;
         int mp = 0;
 
         int all_hp = 0;
         int all_mp = 0;
 
         String m_Str = "";
 
         while ((User.getHp(ses.getSid()) < User.getMaxHp(ses.getSid())) && (hp_index < hp_list.size()))
         {
           MyGoodsBean mgb = (MyGoodsBean)hp_list.get(hp_index);
 
           if (mgb.getNum() < 1)
           {
             hp_index++;
           }
           else
           {
             int use_count = 0;
 
             if (mgb.getAdd_hp() <= 0) { if (mgb.getAdd_hp_rate() <= 0);
             } else {
               for (; (use_count < mgb.getNum()) && (User.getHp(ses.getSid()) < User.getMaxHp(ses.getSid())) && (hp < User.getMaxHp(ses.getSid())); use_count++)
               {
                 if (mgb.getAdd_hp() > 0) {
                   int addHp = mgb.getAdd_hp();
                   if (addHp + User.getHp(ses.getSid()) > User.getMaxHp(ses.getSid())) {
                     addHp = User.getMaxHp(ses.getSid()) - User.getHp(ses.getSid());
                   }
 
                   hp += User.increateRoleHp(ses.getRoleid(), addHp);
                 }
                 else if (mgb.getAdd_hp_rate() > 0) {
                   int addHp = mgb.getAdd_hp_rate() * User.getMaxHp(ses.getSid()) / 100;
                   if (addHp + User.getHp(ses.getSid()) > User.getMaxHp(ses.getSid())) {
                     addHp = User.getMaxHp(ses.getSid()) - User.getHp(ses.getSid());
                   }
 
                   hp += User.increateRoleHp(ses.getRoleid(), addHp);
                 }
 
               }
 
               if ((use_count > 0) && (hp > 0))
               {
                 Goods_Logic.userAddGoods(ses.getRoleid(), mgb.getId(), -use_count, 27);
                 int last_num = mgb.getNum() - use_count;
                 mgb.setNum(last_num);
 
                 m_Str = m_Str + use_count + "个" + mgb.getName() + ",";
               }
 
               if (mgb.getNum() > 0) continue;
               hp_index++; continue;
             }
 
             hp_index++;
           }
         }
 
         if (hp > 0) all_hp += hp;
         int last_num;
         while ((User.getMp(ses.getSid()) < User.getMaxMp(ses.getSid())) && (mp_index < mp_list.size()))
         {
           MyGoodsBean mgb = (MyGoodsBean)mp_list.get(mp_index);
 
           if (mgb.getNum() < 1)
           {
             mp_index++;
           }
           else
           {
             int use_count = 0;
 
             if (mgb.getAdd_mp() <= 0) { if (mgb.getAdd_mp_rate() <= 0);
             } else
             {
               for (; (use_count < mgb.getNum()) && (User.getMp(ses.getSid()) < User.getMaxMp(ses.getSid())) && (mp < User.getMaxMp(ses.getSid())); use_count++)
               {
                 if (mgb.getAdd_mp() > 0) {
                   int addMp = mgb.getAdd_mp();
                   if (addMp + User.getMp(ses.getSid()) > User.getMaxMp(ses.getSid())) {
                     addMp = User.getMaxMp(ses.getSid()) - User.getMp(ses.getSid());
                   }
 
                   mp += User.increateRoleMp(ses.getRoleid(), addMp);
                 }
                 else if (mgb.getAdd_mp_rate() > 0) {
                   int addMp = mgb.getAdd_mp_rate() * User.getMaxMp(ses.getSid()) / 100;
                   if (addMp + User.getMp(ses.getSid()) > User.getMaxMp(ses.getSid())) {
                     addMp = User.getMaxMp(ses.getSid()) - User.getMp(ses.getSid());
                   }
 
                   mp += User.increateRoleMp(ses.getRoleid(), addMp);
                 }
 
               }
 
               if ((use_count > 0) && (mp > 0))
               {
                 Goods_Logic.userAddGoods(ses.getRoleid(), mgb.getId(), -use_count, 27);
                 last_num = mgb.getNum() - use_count;
                 mgb.setNum(last_num);
 
                 m_Str = m_Str + use_count + "个" + mgb.getName() + ",";
               }
 
               if (use_count < mgb.getNum()) continue;
               mp_index++; continue;
             }
 
             mp_index++;
           }
         }
 
         if (mp > 0) all_mp += mp;
 
         if (m_Str.length() > 0)
         {
           m_Str = m_Str.substring(0, m_Str.length() - 1);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("自身恢复气血:" + hp + ",法力:" + mp);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("消耗" + m_Str);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           m_Str = "";
         }
 
         ArrayList<CortegeBean> list = CortegeLogic.getPlayerFightCortege(ses.getRoleid());
 
         for (CortegeBean cbean : list)
         {
           hp = 0;
           mp = 0;
 
           int max_hp = Formulary.calcNpcMaxHp(cbean.getId(), cbean.getLvl(), cbean.getHp_p(), cbean.getCzl(), cbean.getHp_ini());
           int max_mp = Formulary.calcNpcMaxMp(cbean.getLvl(), cbean.getMp_p(), cbean.getCzl(), cbean.getMp_ini());
           int c_hp = cbean.getHp();
           int c_mp = cbean.getMp();
 
           while ((c_hp < max_hp) && (hp_index < hp_list.size()))
           {
             MyGoodsBean mgb = (MyGoodsBean)hp_list.get(hp_index);
 
             if (mgb.getNum() < 1)
             {
               hp_index++;
             }
             else
             {
               int use_count = 0;
 
               if (mgb.getAdd_hp() <= 0) { if (mgb.getAdd_hp_rate() <= 0);
               } else
               {
                 for (; (use_count < mgb.getNum()) && (c_hp < max_hp) && (hp < max_hp); use_count++)
                 {
                   if (mgb.getAdd_hp() > 0) {
                     int addHp = mgb.getAdd_hp();
                     if (addHp + c_hp > max_hp) {
                       addHp = max_hp - c_hp;
                     }
 
                     CortegeLogic.updateCortegeAtt(cbean.getId(), cbean.getMp(), c_hp + addHp, cbean.getExp(), cbean.getMqd());
                     hp += addHp;
                     c_hp += addHp;
                   }
                   else if (mgb.getAdd_hp_rate() > 0) {
                     int addHp = mgb.getAdd_hp_rate() * max_hp / 100;
                     if (addHp + c_hp > max_hp) {
                       addHp = max_hp - c_hp;
                     }
 
                     CortegeLogic.updateCortegeAtt(cbean.getId(), cbean.getMp(), c_hp + addHp, cbean.getExp(), cbean.getMqd());
                     hp += addHp;
                     c_hp += addHp;
                   }
 
                 }
 
                 if ((use_count > 0) && (hp > 0))
                 {
                   Goods_Logic.userAddGoods(ses.getRoleid(), mgb.getId(), -use_count, 27);
                    last_num = mgb.getNum() - use_count;
                   mgb.setNum(last_num);
 
                   m_Str = m_Str + use_count + "个" + mgb.getName() + ",";
                 }
 
                 if (use_count < mgb.getNum()) continue;
                 hp_index++; continue;
               }
 
               hp_index++;
             }
 
           }
 
           if (hp > 0) all_hp += hp;
 
           while ((c_mp < max_mp) && (mp_index < mp_list.size()))
           {
             MyGoodsBean mgb = (MyGoodsBean)mp_list.get(mp_index);
 
             if (mgb.getNum() < 1)
             {
               mp_index++;
             }
             else
             {
               int use_count = 0;
 
               if (mgb.getAdd_mp() <= 0) { if (mgb.getAdd_mp_rate() <= 0);
               } else
               {
                 for (; (use_count < mgb.getNum()) && (c_mp < max_mp) && (mp < max_mp); use_count++)
                 {
                   if (mgb.getAdd_mp() > 0) {
                     int addMp = mgb.getAdd_mp();
                     if (addMp + c_mp > max_mp) {
                       addMp = max_mp - c_mp;
                     }
 
                     CortegeLogic.updateCortegeAtt(cbean.getId(), c_mp + addMp, c_hp, cbean.getExp(), cbean.getMqd());
                     mp += addMp;
                     c_mp += addMp;
                   }
                   else if (mgb.getAdd_mp_rate() > 0) {
                     int addMp = mgb.getAdd_mp_rate() * max_mp / 100;
                     if (addMp + c_mp > max_mp) {
                       addMp = max_mp - c_mp;
                     }
 
                     CortegeLogic.updateCortegeAtt(cbean.getId(), c_mp + addMp, c_hp, cbean.getExp(), cbean.getMqd());
                     mp += addMp;
                     c_mp += addMp;
                   }
 
                 }
 
                 if ((use_count > 0) && (mp > 0))
                 {
                   Goods_Logic.userAddGoods(ses.getRoleid(), mgb.getId(), -use_count, 27);
                    last_num = mgb.getNum() - use_count;
                   mgb.setNum(last_num);
 
                   m_Str = m_Str + use_count + "个" + mgb.getName() + ",";
                 }
 
                 if (use_count < mgb.getNum()) continue;
                 mp_index++; continue;
               }
 
               mp_index++;
             }
           }
 
           if (mp > 0) all_mp += mp;
 
           if (m_Str.length() > 0)
           {
             m_Str = m_Str.substring(0, m_Str.length() - 1);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("仙宠" + cbean.getName() + "恢复气血:" + hp + ",法力:" + mp);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("消耗" + m_Str);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             m_Str = "";
           }
         }
 
         if ((all_hp == 0) && (all_mp == 0))
         {
           CortegeLogic.terminateCortegeList(ses.getRoleid());
 
           flag = false;
 
           RequestProcess.sendMsgBox(rps, "您现在不需要恢复");
         }
         else
         {
           CortegeLogic.terminateCortegeList(ses.getRoleid());
         }
       }
     }
     else
     {
       flag = false;
 
       RequestProcess.sendMsgBox(rps, "战斗中不能使用快速恢复");
     }
 
     if (rtype != 1)
     {
       gpPack.setRtn_act_id(1055);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static void goods_use(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int gid = req.getP1();
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (!User.isFight(ses.getSid()))
     {
       MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
       if (mgb != null)
       {
         if ((mgb.getType() < 4) || (mgb.getType() == 8))
         {
           send_goods_use(req, rps, ses);
         }
         else
         {
           switch (gid)
           {
           case 83:
           case 84:
             req.setP1(gid);
             RequestItem.send_item_use_goods_fjjy(req, rps, ses);
 
             break;
           case 71:
           case 72:
             req.setP1(gid);
             RequestItem.send_item_use_goods_xh(req, rps, ses);
 
             break;
           case 131:
           case 132:
           case 133:
           case 134:
           case 135:
           case 508:
           case 509:
           case 510:
           case 511:
           case 512:
             req.setP1(gid);
             RequestItem.send_item_use_goods_jnbook_sel_fj(req, rps, ses);
 
             break;
           case 513:
           case 514:
           case 515:
               req.setP1(gid);
               RequestNewItem.use_qiankun_hp(req, rps, ses);
               break;
           case 141:
             req.setP1(gid);
             RequestItem.send_item_use_goods_play_jys(req, rps, ses);
 
             break;
           case 147:
           case 148:
           case 149:
           case 505:
           case 506:
           case 507:
             req.setP1(gid);
             RequestItem.send_item_use_goods_fjxf(req, rps, ses);
 
             break;
           case 517:
        	   req.setP1(gid);
        	   RequestNewItem.use_tianfu_box(req, rps, ses);
        	   break;
           case 154:
		   req.setP1(154);
             RequestItem.send_item_use_goods_stone_ys(req, rps, ses);
 
             break;
           case 155:
		   req.setP1(155);
             RequestItem.send_item_use_goods_stone_ys(req, rps, ses);
 
             break;
           case 156:
             req.setP1(156);
             RequestItem.send_item_use_goods_stone_ys(req, rps, ses);
          
             break;
           case 251:
             req.setP1(gid);
             RequestItem.send_item_use_goods_cortege(req, rps, ses);
 
             break;
           case 242:
           case 243:
           case 244:
           case 245:
             req.setP1(gid);
             RequestItem.send_item_selectperson(req, rps, ses);
 
             break;
           case 257:
             if ((site.getType_id() != 5) && (site.getId() != 50)) {
               req.setP1(gid);
               RequestPublic.send_bj_select_user(req, rps, ses);
             }
             else
             {
               send_goods_use(req, rps, ses);
             }
             break;
           case 264:
           case 265:
           case 266:
           case 267:
           case 268:
           case 269:
             req.setP1(gid);
             RequestItem.send_item_use_goods_918yhj(req, rps, ses);
 
             break;
           case 279:
             break;
           case 283:
             RequestItem.send_item_use_sml(req, rps, ses);
 
             break;
           case 288:
             req.setP1(gid);
             RequestHD.send_item_user_goods_30CZcard(req, rps, ses);
             break;
           case 302:
           case 303:
           case 304:
           case 305:
           case 306:
             req.setP1(gid);
             RequestItem.send_item_use_goods_crxf(req, rps, ses);
             break;
           case 307:
             req.setP1(gid);
             RequestHD.send_item_user_goods_YXHD_10CZcard(req, rps, ses);
             break;
           case 320:
           case 321:
           case 322:
             req.setP1(gid);
             RequestHD.send_item_user_goods_SKY_CZcard(req, rps, ses);
             break;
           case 323:
             if (site.getType_id() == 6) {
               req.setP1(gid);
               RequestPublic.send_bj_select_user(req, rps, ses);
             }
             else
             {
               send_goods_use(req, rps, ses);
             }
             break;
           case 331:
           case 379:
             use_box_send_arming(req, rps, ses);
             break;
           case 362:
           case 363:
           case 364:
           case 365:
           case 366:
             add_talent_exp(req, rps, ses);
             break;
           case 74:
           case 383:
             req.setP1(0);
             req.setP2(0);
             req.setP3(0);
             req.setP5(0);
             RequestItem.send_item_user_goods_ls(req, rps, ses);
             break;
           case 385:
           case 386:
             req.setP1(gid);
             req.setP2(0);
             req.setP3(0);
             req.setP4(0);
             req.setP5(0);
             RequestItem.use_gold_volume(req, rps, ses);
             break;
           case 384:
             if (User.getLvl(ses.getSid()) >= 18)
               RequestProcess.sendMsgBox_Sel(rps, "使用通天符将传送到离恨天，并且可以免费修炼一颗金丹", "使用", 1437, 45, 0, 0, 0, 0);
             else {
               RequestProcess.sendMsgBox(rps, "18级后可以使用通天符,传送到离恨天修炼仙丹");
             }
             break;
           case 394:
             req.setP1(gid);
             req.setP2(0);
             req.setP3(0);
             req.setP4(0);
             req.setP5(0);
             RequestHD.user_kb_card(req, rps, ses);
             break;
           case 395:
             RequestHD.send_item_user_goods_MP5_CZcard(req, rps, ses);
             break;
           case 308:
           case 401:
             req.setP1(gid);
             RequestItem.send_item_user_goods_lh(req, rps, ses);
             break;
           case 402:
             req.setP1(gid);
             req.setP2(0);
             req.setP3(0);
             req.setP4(0);
             req.setP5(0);
             RequestItem.send_item_user_goods_qsf(req, rps, ses);
             break;
           case 416:
             req.setP1(0);
             req.setP2(0);
             req.setP3(0);
             req.setP4(0);
             req.setP5(0);
             RequestArmingshop.arming_suit(req, rps, ses);
             break;
           case 418:
             req.setP1(gid);
             RequestItem.send_item_use_goods_std(req, rps, ses);
             break;
           case 420:
             req.setP1(gid);
             RequestItem.use_72bian(req, rps, ses);
             break;
           case 424:
               if (User.getLvl(ses.getSid()) >= 10) {
                 req.setP1(424);
                 RequestItem.zanzhu_jinquan(req, rps, ses);
               } else {
                 RequestProcess.sendMsgBox(rps, "您还未达到10级,暂时不能金券");
               }
               break;
           case 425:
               if (User.getLvl(ses.getSid()) >= 10) {
                 req.setP1(425);
                 RequestItem.zanzhu_jinquan(req, rps, ses);
               } else {
                 RequestProcess.sendMsgBox(rps, "您还未达到10级,暂时不能金券");
               }
               break;
           case 426:
               if (User.getLvl(ses.getSid()) >= 10) {
                 req.setP1(426);
                 RequestItem.zanzhu_jinquan(req, rps, ses);
               } else {
                 RequestProcess.sendMsgBox(rps, "您还未达到10级,暂时不能金券");
               }
               break;
           case 427:
             if (User.getLvl(ses.getSid()) >= 10) {
               req.setP1(427);
               RequestItem.zanzhu_jinquan(req, rps, ses);
             } else {
               RequestProcess.sendMsgBox(rps, "您还未达到10级,暂时不能金券");
             }
             break;
           case 497:
               if (User.getLvl(ses.getSid()) >= 10) {
                 req.setP1(497);
                 RequestItem.zanzhu_jinquan(req, rps, ses);
               } else {
                 RequestProcess.sendMsgBox(rps, "您还未达到10级,暂时不能金券");
               }
               break;
           case 498:
               if (User.getLvl(ses.getSid()) >= 10) {
                 req.setP1(498);
                 RequestItem.zanzhu_jinquan(req, rps, ses);
               } else {
                 RequestProcess.sendMsgBox(rps, "您还未达到10级,暂时不能金券");
               }
               break;
           case 447:
             req.setP1(447);
             RequestItem.goodsFengShenBangInfo(req, rps, ses);
             break;
           case 459:
             req.setP1(0);
             RequestVip.cortege_py(req, rps, ses);
             break;
           case 460:
             req.setP1(0);
             RequestVip.cortege_xidian(req, rps, ses);
             break;
           case 465:
             req.setP1(465);
             RequestItem.send_item_user_present_list(req, rps, ses);
             break;
           case 464:
             req.setP1(464);
             RequestItem.send_item_user_present_list(req, rps, ses);
             break;
           case 463:
             req.setP1(463);
             RequestItem.send_item_user_present_list(req, rps, ses);
             break;
			 case 496:
             req.setP1(496);
             RequestItem.open_qiandaizi(req, rps, ses);
             break;
		   case 499:
			 req.setP1(499);
	         RequestItem.open_jinxian_paihang(req, rps, ses);
	         break;
		   case 500:
			 req.setP1(500);
	         RequestItem.open_jinxian_paihang(req, rps, ses);
	         break;
		   case 501:
			 req.setP1(501);
	         RequestItem.open_jinxian_paihang(req, rps, ses);
	         break;
		   case 502:
				 req.setP1(502);
		         RequestNewItem.open_suiji_jinxian_3(req, rps, ses);
		         break;
			   
           default:
             send_goods_use(req, rps, ses);
             break;
           }
         }
 
       }
       else if (req.getP2() == 6300) {
         RequestProcess.sendMsgBox(rps, "您没有修行丹，请到商城购买");
         req.setP1(1);
         RequestProcess.xiuxing(req, rps, ses);
       } else {
         RequestProcess.sendMsgBox(rps, "物品数量不足.");
         RequestProcess.sendCancelQRTN(rps);
         send_item_myphysic(req, rps, ses);
       }
     }
   }
 
   public static void goods_hc(SanguoRequest req, SanguoResponse rps, Session ses, int goodsid)
   {
     synchronized (goods_hc_s) {
       int ret = 0;
       int addGoodsId = 0;
       int gid = goodsid;
       switch (gid) {
       case 448:
         addGoodsId = 69;
         ret = Goods_Logic.userAddGoods(ses.getRoleid(), addGoodsId, 1, 20);
         RequestProcess.sendMsgBox(rps, "恭喜您,成功合成" + GoodsDAO.getGoodsName(addGoodsId));
         break;
       case 449:
         addGoodsId = 68;
         ret = Goods_Logic.userAddGoods(ses.getRoleid(), addGoodsId, 1, 20);
         RequestProcess.sendMsgBox(rps, "恭喜您,成功合成" + GoodsDAO.getGoodsName(addGoodsId));
         break;
       case 450:
         int krd = new Random().nextInt(100);
         if (krd < 30) {
           addGoodsId = GoodsDAO.getRandGoods(2, 1);
           ret = Goods_Logic.userAddGoods(ses.getRoleid(), addGoodsId, 1, 20);
         } else if (krd < 60) {
           addGoodsId = GoodsDAO.getRandGoods(2, 2);
           ret = Goods_Logic.userAddGoods(ses.getRoleid(), addGoodsId, 1, 20);
         } else if (krd < 80) {
           addGoodsId = GoodsDAO.getRandGoods(2, 3);
           ret = Goods_Logic.userAddGoods(ses.getRoleid(), addGoodsId, 1, 20);
         } else if (krd < 95) {
           addGoodsId = GoodsDAO.getRandGoods(2, 4);
           ret = Goods_Logic.userAddGoods(ses.getRoleid(), addGoodsId, 1, 20);
         } else {
           addGoodsId = GoodsDAO.getRandGoods(2, 5);
           ret = Goods_Logic.userAddGoods(ses.getRoleid(), addGoodsId, 1, 20);
         }
         RequestProcess.sendMsgBox(rps, "恭喜您,成功合成" + GoodsDAO.getGoodsName(addGoodsId));
         break;
       case 451:
         int brd = new Random().nextInt(100);
         String stoneName = "";
         if (brd < 30) {
           ret = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 1, 2).getType();
           stoneName = StoneBean.TYPE_NAME[ret];
           addGoodsId = 1;
         } else if (brd < 60) {
           ret = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 2, 2).getType();
           stoneName = StoneBean.TYPE_NAME[ret];
           addGoodsId = 2;
         } else if (brd < 80) {
           ret = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 3, 2).getType();
           stoneName = StoneBean.TYPE_NAME[ret];
           addGoodsId = 3;
         } else if (brd < 95) {
           ret = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 4, 2).getType();
           stoneName = StoneBean.TYPE_NAME[ret];
           addGoodsId = 4;
         } else {
           ret = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 5, 2).getType();
           stoneName = StoneBean.TYPE_NAME[ret];
           addGoodsId = 5;
         }
         RequestProcess.sendMsgBox(rps, "恭喜您,成功合成" + addGoodsId + "级" + stoneName);
         break;
       case 452:
         int yrd = new Random().nextInt(100);
         if (yrd < 30) {
           addGoodsId = GoodsDAO.getRandGoods(1, 3);
           ret = Goods_Logic.userAddGoods(ses.getRoleid(), addGoodsId, 1, 20);
         } else if (yrd < 60) {
           addGoodsId = GoodsDAO.getRandGoods(1, 4);
           ret = Goods_Logic.userAddGoods(ses.getRoleid(), addGoodsId, 1, 20);
         } else if (yrd < 80) {
           addGoodsId = GoodsDAO.getRandGoods(1, 5);
           ret = Goods_Logic.userAddGoods(ses.getRoleid(), addGoodsId, 1, 20);
         } else if (yrd < 95) {
           addGoodsId = GoodsDAO.getRandGoods(1, 6);
           ret = Goods_Logic.userAddGoods(ses.getRoleid(), addGoodsId, 1, 20);
         } else {
           addGoodsId = GoodsDAO.getRandGoods(1, 7);
           ret = Goods_Logic.userAddGoods(ses.getRoleid(), addGoodsId, 1, 20);
         }
         RequestProcess.sendMsgBox(rps, "恭喜您,成功合成" + GoodsDAO.getGoodsName(addGoodsId));
         break;
       }
 
       if (ret > 0)
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -10, 2);
       else
         RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试.");
     }
   }
 
   public static int send_goods_use(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int gid = req.getP1();
     int type = req.getP2();
 
     int fj = req.getP3();
     int qr = req.getP4();
     int pageid = req.getP5();
 
     boolean flag = true;
 
     gpPack.setPage_id(1061);
 
     gpPack.setPage_type(2);
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     if (type == 5)
     {
       gpPack.setRtn_p1(3);
       gpPack.setRtn_act_id(1055);
     }
     else if (type == 4)
     {
       gpPack.setRtn_p1(4);
       gpPack.setRtn_act_id(1055);
     }
     else {
       gpPack.setRtn_p1(1);
       gpPack.setRtn_act_id(1055);
     }
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (gid == 316) {
       req.setP1(1);
       req.setP2(0);
       req.setP3(0);
       req.setP4(0);
       req.setP5(0);
       RequestHD.send_znq_jq(req, rps, ses);
       return 1;
     }
 
     if (!User.isFight(ses.getSid()))
     {
       MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
       if (mgb != null)
       {
         gpPack.setTitle("使用" + mgb.getName());
 
         if (mgb.getType() < 4)
         {
           if (qr == 9)
           {
             RequestProcess.sendMsgBox(rps, Goods_Logic.useGoods_Physic(ses.getRoleid(), gid, fj, ses.getSid()));
             RequestProcess.sendUserStateInfo(req, rps, ses);
           }
           int user_hp = User.getHp(ses.getSid());
           int user_maxhp = User.getMaxHp(ses.getSid());
           int user_mp = User.getMp(ses.getSid());
           int user_maxmp = User.getMaxMp(ses.getSid());
 
           String temp = Util.formatTime(Calendar.getInstance().getTimeInMillis(), "MMddHHmmss");
           switch (mgb.getType())
           {
           case 1:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("我(血" + user_hp + "/" + user_maxhp + ")");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("选择");
             gpibean.setAct_id(1061);
             gpibean.setP1(gid);
             gpibean.setP2(type);
             gpibean.setP3(0);
             gpibean.setP4(9);
             gpibean.setP5(0);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             break;
           case 2:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("我(精" + user_mp + "/" + user_maxmp + ")");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("选择");
             gpibean.setIs_NewLine(0);
             gpibean.setAct_id(1061);
             gpibean.setP1(gid);
             gpibean.setP2(type);
             gpibean.setP3(0);
             gpibean.setP4(9);
             gpibean.setP5(0);
             gpPack.list.add(gpibean);
 
             break;
           case 3:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("我(血" + user_hp + "/" + user_maxhp + "精" + user_mp + "/" + user_maxmp + ")");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("选择");
             gpibean.setIs_NewLine(0);
             gpibean.setAct_id(1061);
             gpibean.setP1(gid);
             gpibean.setP2(type);
             gpibean.setP3(0);
             gpibean.setP4(9);
             gpibean.setP5(0);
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
 
           if (pageid >= N) {
             pageid = 0;
           }
           if (N > 1) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("更多");
             gpibean.setAct_id(1061);
             gpibean.setP5(pageid + 1);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           int pAGE_COUNT = 100;
           int start = pAGE_COUNT * pageid;
 
           if (list.size() > 0)
           {
             int i = start;
             do {
               CortegeBean bean = (CortegeBean)list.get(i);
 
               int max_hp = Formulary.calcNpcMaxHp(bean.getId(), bean.getLvl(), bean.getHp_p(), bean.getCzl(), bean.getHp_ini());
               int max_mp = Formulary.calcNpcMaxMp(bean.getLvl(), bean.getMp_p(), bean.getCzl(), bean.getMp_ini());
 
               switch (mgb.getType())
               {
               case 1:
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent(bean.getName() + "(血" + bean.getHp() + "/" + max_hp + ")");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("选择");
                 gpibean.setIs_NewLine(0);
                 gpibean.setAct_id(1061);
                 gpibean.setP1(gid);
                 gpibean.setP2(type);
                 gpibean.setP3(bean.getId());
                 gpibean.setP4(9);
                 gpibean.setP5(0);
                 gpPack.list.add(gpibean);
 
                 break;
               case 2:
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent(bean.getName() + "(精" + bean.getMp() + "/" + max_mp + ")");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("选择");
                 gpibean.setIs_NewLine(0);
                 gpibean.setAct_id(1061);
                 gpibean.setP1(gid);
                 gpibean.setP2(type);
                 gpibean.setP3(bean.getId());
                 gpibean.setP4(9);
                 gpibean.setP5(0);
                 gpPack.list.add(gpibean);
 
                 break;
               case 3:
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent(bean.getName() + "(血" + bean.getHp() + "/" + max_hp + "精" + bean.getMp() + "/" + max_mp + ")");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("选择");
                 gpibean.setIs_NewLine(0);
                 gpibean.setAct_id(1061);
                 gpibean.setP1(gid);
                 gpibean.setP2(type);
                 gpibean.setP3(bean.getId());
                 gpibean.setP4(9);
                 gpibean.setP5(0);
                 gpPack.list.add(gpibean);
               }
               i++; if (i >= pAGE_COUNT + start) break;  } while (i < list.size());
           }
 
         }
         else
         {
           if (mgb.getType() == 8) {
             if (mgb.getNum() < 10) {
               RequestProcess.sendMsgBox(rps, "您的碎片不足,凑齐10个才可合成");
               return -2;
             }
             goods_hc(req, rps, ses, gid);
             req.setP1(4);
             send_item_myphysic(req, rps, ses);
             return 1;
           }
 
           gpPack.setPage_type(1);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(20);
           gpibean.setContent("名称:" + mgb.getName());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           String lvl_str = "--";
 
           if (mgb.getLevel() > 0)
           {
             lvl_str = Integer.toString(mgb.getLevel());
           }
 
           if ((gid != 82) && (gid != 151)) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(20);
             gpibean.setContent("等级:" + lvl_str);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(20);
           gpibean.setContent("剩余数量:" + mgb.getNum());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           switch (gid)
           {
           case 349:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("仙宠培养");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1072);
             gpibean.setP1(gid);
             gpibean.setP2(1);
             gpPack.list.add(gpibean);
 
             break;
           case 350:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("仙宠重修");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1072);
             gpibean.setP1(gid);
             gpibean.setP2(3);
             gpPack.list.add(gpibean);
 
             break;
           case 70:
             break;
           case 73:
           case 428:
           case 471:
           case 495:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("打开后,会得到随机道具");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("确定打开");
             gpibean.setIs_NewLine(1);
             gpibean.setP1(gid);
             gpibean.setAct_id(1074);
             gpPack.list.add(gpibean);
             break;
           case 328:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("打开温馨礼品后,会得到随机物品");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(53);
             gpibean.setContent("确定打开");
             gpibean.setIs_NewLine(1);
             gpibean.setP1(328);
             gpibean.setAct_id(1099);
             gpPack.list.add(gpibean);
             break;
           case 82:
           case 151:
           case 391:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("确定使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1075);
             gpibean.setP1(gid);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("使用可增加50点体力，每天最多只能使用3次");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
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
 
             break;
           case 504:
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("确定使用");
               gpibean.setIs_NewLine(1);
               gpibean.setAct_id(5010);
               gpibean.setP1(gid);
               gpPack.list.add(gpibean);
   
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("使用可增加100点体力，每天最多只能使用2次");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
   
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
   
               break;
           case 87:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("打开微光宝盒会随机获得普通物品,");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("需要消耗一个微光之匙");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("确定使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1076);
             gpPack.list.add(gpibean);
             break;
           case 88:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("打开星光宝盒会随机获得高级物品,");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("需要消耗一个星光之匙");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("确定使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1077);
             gpPack.list.add(gpibean);
             break;
           case 89:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("打开月光宝盒会随机获得特级物品,");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("需要消耗一个月光之匙");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("确定使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1078);
             gpPack.list.add(gpibean);
             break;
           case 99:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("使用卷轴后会直接传送到九江");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("确定使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1079);
             gpibean.setP1(gid);
             gpPack.list.add(gpibean);
             break;
           case 100:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("使用卷轴后会直接传送到典家村");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("确定使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1079);
             gpibean.setP1(gid);
             gpPack.list.add(gpibean);
             break;
           case 101:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("使用卷轴后会直接传送到海昌");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("确定使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1079);
             gpibean.setP1(gid);
             gpPack.list.add(gpibean);
             break;
           case 102:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("使用卷轴后会直接传送到百药谷");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("确定使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1079);
             gpibean.setP1(gid);
             gpPack.list.add(gpibean);
             break;
           case 103:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("使用卷轴后会直接传送到乱坟岗");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("确定使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1079);
             gpibean.setP1(gid);
             gpPack.list.add(gpibean);
             break;
           case 104:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("使用卷轴后会直接传送到梨树村");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("确定使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1079);
             gpibean.setP1(gid);
             gpPack.list.add(gpibean);
             break;
           case 95:
           case 152:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("使用后,1小时内仙宠打怪可得到体力");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("确定使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1080);
             gpibean.setP1(gid);
             gpPack.list.add(gpibean);
             break;
           case 96:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("使用后,1小时内仙宠打怪可得到三倍经验");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("确定使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1081);
             gpibean.setP1(gid);
             gpPack.list.add(gpibean);
             break;
           case 108:
             int n = 0;
             MyBagBean mbb = Goods_Logic.getMyBag(ses.getRoleid());
             String str = "";
             if (mbb.get_Wei() > 0)
             {
               if (!mbb.getBigBagTime().equals("-")) {
                 str = "你背包在使用中,剩余时间:" + mbb.getBigBagTime();
                 n = 1;
               } else {
                 str = "使用后,10天内负重能力增加100";
               }
             }
             else str = "使用后,10天内负重能力增加100";
 
             if (n == 1)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("不能重复使用背包!");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(str);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             if (n == 1) break;
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("确定使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1082);
             gpibean.setP1(gid);
             gpibean.setP4(req.getP4());
             gpPack.list.add(gpibean);
 
             break;
           case 503:
               int n2 = 0;
               MyBagBean mbb2 = Goods_Logic.getMyBag(ses.getRoleid());
               String str2 = "";
               if (mbb2.get_Wei() > 0)
               {
                 if (!mbb2.getLvXingBagTime().equals("-")) {
                   str2 = "旅行者的背包在使用中,剩余时间:" + mbb2.getLvXingBagTime();
                   n2 = 1;
                 } else {
                   str2 = "使用后,10天内负重能力增加500";
                 }
               }
               else str2 = "使用后,10天内负重能力增加500";
   
               if (n2 == 1)
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(15);
                 gpibean.setContent("不能重复使用!");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(str2);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
   
               if (n2 == 1) break;
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("确定使用");
               gpibean.setIs_NewLine(1);
               gpibean.setAct_id(1082);
               gpibean.setP1(gid);
               gpibean.setP4(req.getP4());
               gpPack.list.add(gpibean);
   
               break;
           case 109:
             int n1 = 0;
             MyBagBean mbb1 = Goods_Logic.getMyBag(ses.getRoleid());
             String str1 = "";
 
             if (mbb1.get_Wei() > 0)
             {
               if (!mbb1.getBagTime().equals("-")) {
                 str1 = "你乾坤袋在使用中,剩余时间:" + mbb1.getBagTime();
                 n1 = 1;
               } else {
                 str1 = "使用后,10天内负重能力增加50";
               }
             }
             else {
               str1 = "使用后,10天内负重能力增加50";
             }
 
             if (n1 == 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("不能重复使用乾坤袋!");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(str1);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             if (n1 == 1) break;
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("确定使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1082);
             gpibean.setP1(gid);
             gpPack.list.add(gpibean);
 
             break;
           case 247:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("10个幸福水滴可以随机兑换金砖,");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("宝石和代金券");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("兑换水滴");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1083);
             gpibean.setP1(247);
             gpPack.list.add(gpibean);
             break;
           case 248:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("10个财富水滴可以随机兑换大量金砖,");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("宝石和宝盒");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("兑换水滴");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1084);
             gpibean.setP1(248);
             gpPack.list.add(gpibean);
             break;
           case 249:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("碎片合成");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("合成收妖银葫");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1086);
             gpibean.setP1(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("消耗10块碎片");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("合成收仙金葫");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1086);
             gpibean.setP1(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("消耗30块碎片");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
             break;
           case 256:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("食用西游粽子后会得到200次战斗经验哦");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("确定食用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1087);
             gpPack.list.add(gpibean);
             break;
           case 257:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("诛仙剑无法在活动场景使用");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             break;
           case 271:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("使用后将获得50次战斗经验值奖励");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(2080);
             gpibean.setP1(271);
             gpPack.list.add(gpibean);
             break;
           case 272:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("打开可获得惊喜奖励");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(2082);
             gpibean.setP1(272);
             gpPack.list.add(gpibean);
             break;
           case 329:
           case 429:
           case 430:
           case 431:
           case 455:
           case 456:
           case 457:
           case 458:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("仙宠食用后会获得" + HDUtil.getFightCountByGid(gid) + "战斗经验值");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("食用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(6056);
             gpibean.setP1(gid);
             gpibean.setP2(1058);
             gpPack.list.add(gpibean);
 
             break;
           case 273:
           case 274:
           case 275:
           case 276:
           case 277:
           case 278:
           case 284:
           case 285:
           case 286:
           case 287:
           case 309:
           case 310:
           case 311:
           case 312:
           case 313:
           case 330:
           case 403:
           case 404:
           case 405:
           case 406:
           case 421:
           case 422:
           case 423:
           case 437:
           case 438:
           case 439:
           case 440:
           case 442:
           case 443:
           case 444:
           case 445:
           case 468:
           case 469:
           case 470:
           case 472:
           case 473:
           case 474:
           case 475:
           case 476:
           case 477:
           case 478:
           case 479:
           case 480:
           case 483:
           case 484:
           case 485:
           case 486:
           case 491:
           case 492:
           case 493:
           case 494:
             req.setP1(gid);
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(57);
             gpibean.setContent("使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(6156);
             gpibean.setP1(gid);
             gpPack.list.add(gpibean);
             break;
           case 376:
           case 378:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("修行丹,增加10年修行");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("服用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(4610);
             gpibean.setP1(gid);
             gpPack.list.add(gpibean);
             break;
           case 345:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("人参果,增加100年修行");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("服用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(4610);
             gpibean.setP1(345);
             gpPack.list.add(gpibean);
             break;
           case 432:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("召唤仙宠");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(6070);
             gpibean.setP1(432);
             gpPack.list.add(gpibean);
             break;
           case 433:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(1074);
             gpibean.setP1(433);
             gpPack.list.add(gpibean);
             break;
           case 435:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(57);
             gpibean.setContent("使用");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(6152);
             gpibean.setP1(435);
             gpPack.list.add(gpibean);
           default:
             break;
           }
 
         }
 
       }
       else
       {
         flag = false;
         if (type == 6300) {
           RequestProcess.sendMsgBox(rps, "您没有修行丹，请到商城购买");
           req.setP1(1);
           RequestProcess.xiuxing(req, rps, ses);
         } else {
           RequestProcess.sendMsgBox(rps, "您没有这个物品");
           send_item_myphysic(req, rps, ses);
         }
 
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
 
   public static int send_goods_chuck(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int type = req.getP2();
     int qr = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(1068);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     if (type == 5)
     {
       gpPack.setRtn_p1(3);
       gpPack.setRtn_act_id(1055);
     }
     else if (type == 4)
     {
       gpPack.setRtn_p1(4);
       gpPack.setRtn_act_id(1055);
     } else {
       gpPack.setRtn_p1(1);
       gpPack.setRtn_act_id(1055);
     }
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if (mgb == null)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
     else if ((qr == 999) && (mgb != null))
     {
       if ((mgb.getPresent() == 0) || (mgb.getType() == 8))
       {
         Goods_Logic.chuckGoods(ses.getRoleid(), type, gid);
         flag = false;
         RequestProcess.sendMsgBox(rps, "您丢弃了一个" + mgb.getName());
         if (type == 5)
         {
           req.setP1(3);
           send_item_myphysic(req, rps, ses);
           return 1;
         }
         if (type == 4)
         {
           req.setP1(4);
           send_item_myphysic(req, rps, ses);
           return 1;
         }
         req.setP1(1);
         send_item_myphysic(req, rps, ses);
         return 1;
       }
 
       flag = false;
       RequestProcess.sendMsgBox(rps, "不能丢弃" + mgb.getName());
     }
     else if (mgb != null)
     {
       flag = false;
       RequestProcess.sendMsgBox_Sel(rps, "您确定要丢弃这件物品吗？", "确定", 1068, gid, type, 999, 0, 0);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_setDefaultGoods(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1069);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if (mgb != null) {
       if (mgb.getType() == 1) {
         User.setDefaultHpGoods(ses.getSid(), gid);
 
         flag = false;
 
         RequestProcess.sendMsgBox(rps, "已成功设置" + mgb.getName() + "为默认血药");
       }
       else if (mgb.getType() == 2) {
         User.setDefaultMpGoods(ses.getSid(), gid);
         flag = false;
         RequestProcess.sendMsgBox(rps, "已成功设置" + mgb.getName() + "为默认精药");
       } else {
         flag = false;
         RequestProcess.sendMsgBox(rps, "设置出错,请重新操作");
       }
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "你没有该药品");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static void arming_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int aid = req.getP3();
     int eq = req.getP2();
     Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid, ses.getRoleid());
     if (eq != 0)
     {
       if (ab != null)
       {
         if (eq == 2)
         {
           ArmingLogic.unfixArming(ses.getRoleid(), ab.getType(), ses.getSid());
           RequestProcess.sendMsgBox(rps, ab.getName() + "卸下成功.");
         }
         else if ((eq == 1) && (aid > 0))
         {
           int rr = ArmingLogic.eqArming(ses.getRoleid(), ab.getType(), aid, ses.getSid());
 
           if (rr == -1)
           {
             send_item_myarming_eq_error(req, rps, ses);
             return;
           }
           RequestProcess.sendMsgBox(rps, ab.getName() + "装备成功." + ab.getXG());
         }
       }
     }
 
     send_arming_info(req, rps, ses, ab);
   }
 
   public static int send_arming_info(SanguoRequest req, SanguoResponse rps, Session ses, Arming_Bean ab)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int aid = req.getP3();
     int eq = req.getP2();
     int backtype = req.getP4();
 
     gpPack.setPage_id(1062);
 
     gpPack.setPage_type(1);
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     if (backtype == 1) {
       gpPack.setRtn_act_id(1055);
     } else if (backtype == 2) {
       gpPack.setRtn_act_id(1264);
       gpPack.setRtn_p4(2);
     } else {
       gpPack.setRtn_act_id(1055);
     }
 
     gpPack.setRtn_p1(2);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     User_Arming_Profile_Bean uab = ArmingLogic.getUserProfile(ses.getRoleid());
     int type = ab.getType();
     int now_eq = 0;
 
     switch (type)
     {
     case 1:
       now_eq = uab.getHead();
       break;
     case 2:
       now_eq = uab.getRight_hand();
       break;
     case 3:
       now_eq = uab.getBody();
       break;
     case 4:
       now_eq = uab.getNeck();
       break;
     case 5:
       now_eq = uab.getLeft_hand();
       break;
     case 6:
       now_eq = uab.getFoot();
     }
 
     if (ab != null)
     {
       gpPack.setTitle(ab.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + ab.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (LockLogic.isLock(ses.getRoleid(), aid, 2)) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(锁)");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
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
       gpibean.setContent("等级:" + ab.getLevel());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("负重:" + ab.getWeight());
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
 
       if (!ab.getXG().equals(""))
       {
         gpibean = new GLN_Page_Item_Bean();
       }gpibean.setType(10);
       gpibean.setContent("效果:" + ab.getXG());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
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
 
       String str_need = ab.getNeed(ses.getSid());
       str_need = str_need.replace("<br/>", "");
       if (!str_need.equals(""))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("佩带所需条件:" + str_need);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int s_bsk = 3 - ab.getXq_count();
       boolean issuit = ArmingLogic.userArmingIsSuit(ab.getClass_id(), ab.getLevel() - 1);
       if (issuit) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("宝石孔:无宝石孔");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (s_bsk == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("宝石孔:已满");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("洗孔");
         gpibean.setIs_NewLine(0);
         gpibean.setAct_id(1088);
         gpibean.setP1(aid);
         gpPack.list.add(gpibean);
       }
       else if (ab.getXq_count() > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("剩余宝石孔:" + s_bsk);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("洗孔");
         gpibean.setIs_NewLine(0);
         gpibean.setAct_id(1088);
         gpibean.setP1(aid);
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
 
       if (ab.getC_user() != 0)
       {
         String user_name = RoleLogic.getRoleName(ab.getC_user());
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("制作人:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(user_name);
         gpibean.setAct_id(780);
         gpibean.setP1(ab.getC_user());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       Armingsuit suit = ArmingLogic.getArmingSuit(ab.getLevel() - 1);
 
       if ((suit != null) && ((ab.getClass_id() == suit.getBody()) || (ab.getClass_id() == suit.getHead()) || (ab.getClass_id() == suit.getNeck()) || 
         (ab.getClass_id() == suit.getLeft_hand()) || (ab.getClass_id() == suit.getRight_hand()) || (ab.getClass_id() == suit.getFoot()))) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("套装属性：");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("穿戴全套套装可额外");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(suit.getDescr());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (!User.isFight(ses.getSid()))
       {
         if (ab.getId() == now_eq)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("卸下");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(1062);
           gpibean.setP2(2);
           gpibean.setP3(aid);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("装备");
           gpibean.setIs_NewLine(1);
           gpibean.setAct_id(1062);
           gpibean.setP2(1);
           gpibean.setP3(aid);
           gpPack.list.add(gpibean);
 
           if (!issuit) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("丢弃");
             gpibean.setIs_NewLine(0);
             gpibean.setAct_id(1089);
             gpibean.setP1(aid);
             gpibean.setP2(type);
             gpPack.list.add(gpibean);
           }
         }
       }
     }
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_arming_chuck(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int aid = req.getP1();
     int type = req.getP2();
     int qr = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(1089);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid, ses.getRoleid());
 
     if (qr == 999)
     {
       if (LockLogic.isLock(ses.getRoleid(), aid, 2))
       {
         flag = false;
         req.setP1(aid);
         req.setP2(0);
         RequestInn.send_inn_arming_lock(req, rps, ses);
       }
       else
       {
         ArmingLogic.chuckArming(ses.getRoleid(), type, aid);
 
         flag = false;
         RequestProcess.sendMsgBox(rps, "您丢弃了一个" + ab.getName());
         req.setP1(2);
         req.setP2(0);
         req.setP3(0);
         send_item_myphysic(req, rps, ses);
         return 1;
       }
     }
     else
     {
       User_Arming_Profile_Bean uab = ArmingLogic.getUserProfile(ses.getRoleid());
 
       if (ab != null)
       {
         flag = false;
         RequestProcess.sendMsgBox_Sel(rps, "您确定要丢弃这件物品吗？", "确定", 1089, aid, type, 999, 0, 0);
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_arming_stone_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int aid = req.getP1();
     int type = req.getP2();
     int tradeid = req.getP4();
 
     boolean flag = true;
 
     gpPack.setPage_id(1088);
 
     gpPack.setPage_type(1);
 
     if (type == 2)
       gpPack.setTitle("宝石孔信息");
     else {
       gpPack.setTitle("洗孔");
     }
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1062);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(aid);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (type == 2) {
       gpPack.setRtn_act_id(4528);
       gpPack.setRtn_p1(aid);
       gpPack.setRtn_p2(3);
       gpPack.setRtn_p4(tradeid);
     }
     if ((type != 2) && 
       (LockLogic.isLock(ses.getRoleid(), aid, 2))) {
       RequestProcess.sendMsgBox(rps, "您的装备已经上锁,需解锁以后才可执行此操作");
       return 1;
     }
 
     Arming_Bean ab = null;
     if (type != 2)
       ab = ArmingLogic.getArmingBeanByID(aid, ses.getRoleid());
     else {
       ab = ArmingLogic.getArmingBeanByID(aid);
     }
 
     if (ab != null)
     {
       if (type == 2) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("装备-" + ab.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("装备洗孔-" + ab.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       int[] xq = new int[3];
       xq[0] = ab.getXq_1();
       xq[1] = ab.getXq_2();
       xq[2] = ab.getXq_3();
 
       for (int i = 0; i < xq.length; i++)
       {
         if (xq[i] == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("宝石孔" + (i + 1) + ":空");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("属性:无");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           StoneBean stoneB = ArmingLogic.getStoneBeanByID(xq[i]);
           if (stoneB != null)
           {
             String tmpS = "+" + stoneB.getK_Val();
             if ((stoneB.getK_type() >= 11) && (stoneB.getK_type() <= 14))
             {
               tmpS = tmpS + "点";
             }
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("宝石孔" + (i + 1) + ":" + stoneB.getLevel() + "级" + stoneB.getName());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("宝石id:" + stoneB.getId());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             if (stoneB.getK_type() < 10)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("属性:");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               if (type != 2) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(76);
                 gpibean.setContent(StoneBean.K_TYPE_NAME[stoneB.getK_type()]);
                 gpibean.setAct_id(1095);
                 gpibean.setP1(aid);
                 gpibean.setP2(5);
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
               } else {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent(StoneBean.K_TYPE_NAME[stoneB.getK_type()]);
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
               }
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(tmpS);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
             else
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("属性:" + StoneBean.K_TYPE_NAME[stoneB.getK_type()] + tmpS);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
             if (type != 2) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("洗孔");
               gpibean.setAct_id(1094);
               gpibean.setP1(aid);
               gpibean.setP2(i + 1);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("宝石孔" + (i + 1) + ":空");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("属性:无");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
       }
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "所选装备不存在");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_arming_stone_xk(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int aid = req.getP1();
     int xq = req.getP2();
     int qr = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(1094);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("洗孔");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1088);
 
     gpPack.setRtn_p1(aid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid, ses.getRoleid());
     StoneBean stoneB = null;
     int r = 0;
     int need_money = 0;
 
     if ((xq > 0) && (xq < 4))
     {
       int st_id = 0;
       switch (xq)
       {
       case 1:
         st_id = ab.getXq_1();
         break;
       case 2:
         st_id = ab.getXq_2();
         break;
       case 3:
         st_id = ab.getXq_3();
       }
 
       if (st_id > 0)
       {
         stoneB = ArmingLogic.getStoneBeanByID(st_id);
         if (stoneB != null)
         {
           switch (stoneB.getLevel())
           {
           case 1:
             need_money = 500;
             break;
           case 2:
             need_money = 1000;
             break;
           case 3:
             need_money = 2000;
             break;
           case 4:
             need_money = 4000;
             break;
           case 5:
             need_money = 8000;
             break;
           case 6:
             need_money = 12000;
             break;
           case 7:
             need_money = 18000;
             break;
           case 8:
             need_money = 25000;
             break;
           case 9:
             need_money = 40000;
             break;
           case 10:
             need_money = 60000;
           }
 
         }
 
       }
 
       if (qr == 9)
       {
         if ((TempLogic.getUserMoney(ses.getRoleid()) >= need_money) && (need_money > 0))
         {
           r = ArmingLogic.do_xk(ab, stoneB, xq, ses.getRoleid());
           if (r == 1)
           {
             TempLogic.userAddMoney(ses.getRoleid(), -need_money, 86, 0, 0);
           }
 
         }
         else
         {
           r = -1;
         }
       }
 
     }
 
     if (ab != null)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("装备洗孔-" + ab.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       if (qr == 9)
       {
         switch (r)
         {
         case 1:
           flag = false;
           RequestProcess.sendMsgBox(rps, "洗孔完成,您可以重新镶嵌新的宝石了");
           send_arming_stone_info(req, rps, ses);
           break;
         case -1:
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的资金不足" + need_money + "两,无法洗孔");
           break;
         case -9:
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
         default:
           break;
         }
       }
       else {
         int st_id = 0;
         switch (xq)
         {
         case 1:
           st_id = ab.getXq_1();
           break;
         case 2:
           st_id = ab.getXq_2();
           break;
         case 3:
           st_id = ab.getXq_3();
         }
 
         if (st_id > 0)
         {
           if (stoneB != null)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("洗此装备孔需要花费银两" + need_money + "两");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("洗孔后已镶嵌的" + stoneB.getLevel() + "级" + stoneB.getName() + "将被损毁");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(12);
             gpibean.setContent("是否确认洗孔?");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("确认洗孔");
             gpibean.setAct_id(1094);
             gpibean.setP1(aid);
             gpibean.setP2(xq);
             gpibean.setP3(9);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           else
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "所选宝石不存在");
           }
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "所选宝石不存在");
         }
       }
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "所选装备不存在");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_stone_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int type = req.getP2();
     int bk = req.getP3();
 
     StoneBean stone_bean = ArmingLogic.getStoneBeanByID(id, ses.getRoleid());
 
     gpPack.setPage_id(1064);
 
     gpPack.setPage_type(1);
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (type == 1) {
       gpPack.setRtn_act_id(1274);
     } else if (type == 2) {
       gpPack.setRtn_act_id(1274);
       gpPack.setRtn_p1(req.getP4());
       gpPack.setRtn_p2(req.getP5());
       gpPack.setRtn_p3(2);
     } else if (type == 3) {
       gpPack.setRtn_act_id(1284);
       gpPack.setRtn_p1(req.getP4());
     } else if (type == 4) {
       gpPack.setRtn_act_id(1264);
       gpPack.setRtn_p4(3);
     } else {
       gpPack.setRtn_act_id(1055);
       gpPack.setRtn_p1(3);
     }
 
     if (stone_bean != null)
     {
       gpPack.setImgPath("is_" + stone_bean.getType() + ".sgp");
 
       gpPack.setTitle(stone_bean.getName());
 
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
 
       String tmpS = "+" + stone_bean.getK_Val();
       if ((stone_bean.getK_type() >= 12) && (stone_bean.getK_type() <= 15))
       {
         tmpS = tmpS + "点";
       }
 
       String kstr = "";
       if (stone_bean.getK_type() < 8)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("效果:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(StoneBean.K_TYPE_NAME[stone_bean.getK_type()]);
         gpibean.setIs_NewLine(0);
         gpibean.setAct_id(1095);
         gpibean.setP1(id);
         gpibean.setP2(type);
         gpibean.setP3(bk);
         gpibean.setP4(req.getP4());
         gpibean.setP5(req.getP5());
 
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(tmpS);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("效果:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(StoneBean.K_TYPE_NAME[stone_bean.getK_type()] + tmpS);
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
       gpibean.setContent("   可镶嵌于" + stone_bean.getXQ_Str() + "上");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if ((!User.isFight(ses.getSid())) && (bk != 9))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("镶嵌");
         gpibean.setIs_NewLine(1);
         gpibean.setAct_id(1090);
         gpibean.setP1(id);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("丢弃");
         gpibean.setIs_NewLine(0);
         gpibean.setAct_id(1091);
         gpibean.setP1(id);
         gpPack.list.add(gpibean);
       }
     }
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_item_effectinfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int type = req.getP2();
 
     gpPack.setPage_id(1095);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("抗性");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (type == 5) {
       gpPack.setRtn_act_id(1088);
       gpPack.setRtn_p1(id);
     } else {
       gpPack.setRtn_act_id(1064);
       gpPack.setRtn_p1(id);
       gpPack.setRtn_p2(type);
       gpPack.setRtn_p3(req.getP3());
       gpPack.setRtn_p4(req.getP4());
       gpPack.setRtn_p5(req.getP5());
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.抗物理：可抵抗直接物理攻击,此抗性提高可降低玩家所受到的伤害.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.抗玄击：可抵抗如来神掌和佛光普照的效果,此抗性提高可降低玩家所受到的伤害.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("3.抗定身：可抵抗定身咒技能效果,此抗性提高可降低玩家中计几率.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("4.抗乱魂：可抵抗乱魂咒技能效果,此抗性提高可降低玩家中计几率.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("5.抗封印：可抵抗封印咒技能效果,此抗性提高可降低玩家中计几率.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("6.抗飞砂：可抵抗飞砂走石技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("7.抗真火：可抵抗三昧真火技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("8.抗雷霆：可抵抗雷霆万钧技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("9.抗万毒：可抵抗万毒攻心技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("10.抗舍生：可抵抗舍生取义技能效果,此抗性提高可降低玩家受到技能打击时的伤害.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_stone_xq(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     boolean flag = true;
     StoneBean stone_bean = ArmingLogic.getStoneBeanByID(id, ses.getRoleid());
 
     gpPack.setPage_id(1090);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("镶嵌装备");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(3);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (stone_bean != null)
     {
       ArrayList list2 = ArmingLogic.getUserArmingListCanXQ(ses.getRoleid());
 
       ArrayList list = new ArrayList();
 
       for (int i = 0; i < list2.size(); i++)
       {
         Arming_Bean bean = (Arming_Bean)list2.get(i);
         if ((stone_bean.can_XQ(bean.getType())) && (!ArmingLogic.userArmingIsSuit(bean.getClass_id(), bean.getLevel() - 1)))
         {
           list.add(bean);
         }
 
       }
 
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
         gpibean.setAct_id(1090);
         gpibean.setP1(id);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int pAGE_COUNT = 100;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您没有可以镶嵌这块宝石的装备");
       }
       else
       {
         int i = start;
         do {
           Arming_Bean bean = (Arming_Bean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(bean.getName());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("  ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("镶嵌");
           gpibean.setAct_id(1092);
           gpibean.setP1(id);
           gpibean.setP2(bean.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这种宝石");
     }
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static synchronized int send_stone_xq_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int aid = req.getP2();
     int qr = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(1092);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(3);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     StoneBean stone_bean = ArmingLogic.getStoneBeanByID(id, ses.getRoleid());
     Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid, ses.getRoleid());
 
     int r = 0;
     if ((stone_bean != null) && (ab != null))
     {
       if (qr == 9)
       {
         if (LockLogic.isLock(ses.getRoleid(), aid, 2))
         {
           flag = false;
           req.setP1(aid);
           req.setP2(0);
           RequestInn.send_inn_arming_lock(req, rps, ses);
         }
 
         ArrayList l = LockLogic.getStone(ses.getRoleid());
         if (LockLogic.isExist(stone_bean.getId(), l))
         {
           flag = false;
           req.setP1(id);
           req.setP2(0);
           RequestInn.send_inn_stone_lock(req, rps, ses);
         }
         else if (ab.getXq_count() < 3)
         {
           if (ses.getAttribute("lastxqtime") != null) {
             long lastxqTime = (System.currentTimeMillis() - ((Long)ses.getAttribute("lastxqtime")).longValue()) / 1000L;
             if ((lastxqTime < 3L) && (ses.getAttribute("lastxqtime") != null)) {
               RequestProcess.sendMsgBox(rps, "操作过于频繁,请稍后再试.");
               return 1;
             }
           }
           if ((stone_bean.can_XQ(ab.getType())) && (!ArmingLogic.userArmingIsSuit(ab.getClass_id(), ab.getLevel() - 1))) {
             ses.setAttribute("lastxqtime", Long.valueOf(System.currentTimeMillis()));
             r = ArmingLogic.do_xq(ab, stone_bean, ses.getRoleid());
           } else {
             r = -4;
           }
 
         }
         else
         {
           r = -3;
         }
       }
 
     }
 
     if ((stone_bean != null) && (ab != null))
     {
       if (qr == 9)
       {
         if (r == 1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "镶嵌成功." + ab.getName() + "提升了能力" + stone_bean.getKang_Str());
 
           req.setP1(3);
           req.setP2(0);
           req.setP3(0);
           send_item_myphysic(req, rps, ses);
           return 1;
         }
 
         if (r == -3)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "这件装备的宝石孔已满,不能再镶嵌宝石");
         }
         else if (r == -9)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
         }
 
       }
       else
       {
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
 
         if (!ab.getXG().equals(""))
           gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("效果:" + ab.getXG());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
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
 
         String str_need = ab.getNeed(ses.getSid());
         str_need = str_need.replace("<br/>", "");
         if (!str_need.equals(""))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("佩带所需条件:" + str_need);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         int s_bsk = 3 - ab.getXq_count();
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
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("宝石效果:" + stone_bean.getKang_Str());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(12);
         gpibean.setContent("是否确定将这颗" + stone_bean.getName() + "镶嵌在" + ab.getName() + "上?");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("镶嵌");
         gpibean.setAct_id(1092);
         gpibean.setP1(id);
         gpibean.setP2(aid);
         gpibean.setP3(9);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这种宝石");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_stone_chuck(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int qr = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1091);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     StoneBean ab = ArmingLogic.getStoneBeanByID(id, ses.getRoleid());
 
     if (qr == 999)
     {
       if (ab != null)
       {
         ArrayList l = LockLogic.getStone(ses.getRoleid());
         if (LockLogic.isExist(ab.getId(), l)) {
           flag = false;
           req.setP1(id);
           req.setP2(0);
           RequestInn.send_inn_stone_lock(req, rps, ses);
         } else {
           ArmingLogic.chuckStone(ses.getRoleid(), id);
 
           ArmingDAO.save_stone_log(ses.getRoleid(), id, ab.getLevel(), 29);
           flag = false;
           RequestProcess.sendMsgBox(rps, "您丢弃了一个" + ab.getName());
           send_item_myore(req, rps, ses);
           return 1;
         }
 
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "宝石不存在");
       }
 
     }
     else if (ab != null)
     {
       flag = false;
       RequestProcess.sendMsgBox_Sel(rps, "您确定要丢弃这件物品吗？", "确定", 1091, id, 999, 0, 0, 0);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int use_box_send_arming(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int goodsid = req.getP1();
 
     int count = Goods_Logic.getUserGoodsCount(ses.getRoleid(), goodsid);
     String str = "";
     if (count <= 0) {
       RequestProcess.sendMsgBox(rps, "您没有此物品");
     }
     else if (goodsid == 379) {
       int[] aa = { 541, 542, 543, 544 };
       for (int i = 0; i < aa.length; i++) {
         int id = aa[i];
         Arming_Bean ab = ArmingLogic.getArmingClass(id);
         if ((ab != null) && (TempLogic.getUserSpace(ses.getSid()) >= ab.getWeight())) {
           int a_id = ArmingShopDAO.create_Arming_For_User(ab, 1, ses.getRoleid(), 5);
           ArmingLogic.clearUserArmingsBuf(ses.getRoleid());
           ArmingDAO.eqArming(ses.getRoleid(), ab.getType(), a_id);
           ArmingLogic.clearUserArmingProBuf(ses.getRoleid());
           ArmingLogic.clearUserArmingsBuf(ses.getRoleid(), ab.getType());
           if (i == 0)
             str = ab.getName();
           else {
             str = str + "," + ab.getName();
           }
         }
       }
       Goods_Logic.userAddGoods(ses.getRoleid(), 379, -1, 4);
       RequestProcess.sendMsgBox(rps, "恭喜您得到" + str);
     }
 
     RequestProcess.sendCancelQRTN(rps);
     SiteBean site = User.getUserCurSite(ses.getSid());
     RequestProcess.send_Site_Npc_List(req, rps, ses, site);
     return 1;
   }
 
   public static int add_talent_exp(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int gid = req.getP1();
 
     gpPack.setPage_id(1063);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("天赋丹分金木水火土五种属性，金仙吸收同五行天赋丹可随机增加80-120天赋点，吸收不同五行天赋丹会随机增加50-90天赋点。");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("确定使用");
     gpibean.setAct_id(1063);
     gpibean.setP1(gid);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int add_talent_exp2(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int gid = req.getP1();
     if (!isTfd(gid)) {
       RequestProcess.sendMsgBox(rps, "您使用的不是天赋丹,您的ID已经加入系统黑名单之中，请您正常游戏。");
       req.setP1(4);
       send_item_myphysic(req, rps, ses);
       return 1;
     }
 
     gpPack.setPage_id(1063);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean goods = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if (goods != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您当前使用的物品是：" + goods.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     ArrayList<CortegeBean> list = CortegeLogic.getUserCortegeSort3(ses.getRoleid());
     if ((list == null) || (list.size() == 0)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您暂时没有可使用天赋丹的金仙。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       for (CortegeBean bean : list) {
         int wood = bean.getWood();
         String woodName = "无";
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
         gpibean.setType(76);
         gpibean.setContent(bean.getName() + "(" + bean.getLvl() + ")" + woodName);
         gpibean.setAct_id(1009);
         gpibean.setP1(bean.getId());
         gpibean.setP4(15);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("        ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("使用");
         gpibean.setAct_id(1066);
         gpibean.setP1(gid);
         gpibean.setP2(bean.getId());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
   public static boolean isTfd(int gid) {
     boolean flag = false;
     if (gid == 362)
       flag = true;
     else if (gid == 363)
       flag = true;
     else if (gid == 364)
       flag = true;
     else if (gid == 365)
       flag = true;
     else if (gid == 366) {
       flag = true;
     }
     return flag;
   }
 
   public static int add_talent_exp3(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int gid = req.getP1();
     int cid = req.getP2();
     if (!isTfd(gid)) {
       RequestProcess.sendMsgBox(rps, "您使用的不是天赋丹,您的ID已经加入系统黑名单之中，请您正常游戏。");
       req.setP1(4);
       send_item_myphysic(req, rps, ses);
       return 1;
     }
 
     CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
     int gwood = 0;
     if (gid == 362)
       gwood = 0;
     else if (gid == 363)
       gwood = 1;
     else if (gid == 364)
       gwood = 3;
     else if (gid == 365)
       gwood = 4;
     else if (gid == 366) {
       gwood = 2;
     }
     TalentBean talent = CortegeLogic.getTalent(cortege.getUpgrade_npc_id(), cid);
     MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if (mygoods != null) {
       if ((cortege != null) && (talent != null)) {
         int talent_exp = 0;
         if (cortege.getWood() == gwood)
           talent_exp = 80 + new Random().nextInt(41);
         else {
           talent_exp = 50 + new Random().nextInt(41);
         }
         int canlvl = get_talent_can_update_lvl(cortege.getRoletype());
         if (talent.getTalent_lvl() >= canlvl) {
           RequestProcess.sendMsgBox(rps, "您的仙宠天赋等级已经是最高等级" + canlvl + "级了，无法继续使用天赋丹了");
           req.setP1(4);
           send_item_myphysic(req, rps, ses);
           return 1;
         }
         int rtn = CortegeLogic.updateTalentEXP(ses.getRoleid(), cortege.getId(), talent_exp);
         if (rtn >= 0) {
           RequestProcess.sendMsgBox(rps, "恭喜您使用天赋丹成功，金仙" + cortege.getName() + "增加" + talent_exp + "点天赋点");
           if (rtn == 1) {
             int uplvl = CortegeLogic.getTalent(cortege.getUpgrade_npc_id(), cid).getTalent_lvl();
             ChatLogic.addPrivateChat(1000, "系统信息", ses.getRoleid(), User.getUserName(ses.getSid()), 
               "你的金仙" + cortege.getName() + "的天赋升级了" + (uplvl - talent.getTalent_lvl()) + "级!");
             add_talent_exp2(req, rps, ses);
           }
           Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
         }
         else if (rtn == -2) {
           RequestProcess.sendMsgBox(rps, "天赋等级过高,无法使用.");
         } else {
           RequestProcess.sendMsgBox(rps, "使用天赋丹出错，请返回重新使用");
         }
 
       }
       else
       {
         RequestProcess.sendMsgBox(rps, "使用天赋丹出错，请返回重新使用");
       }
     } else {
       RequestProcess.sendMsgBox(rps, "您已经没有天赋丹可消耗了");
       req.setP1(4);
       send_item_myphysic(req, rps, ses);
     }
 
     return 1;
   }
   public static int get_talent_can_update_lvl(int cortype) {
     int lvl = 0;
     if (cortype < 10)
       lvl = 100;
     else if ((cortype > 10) && (cortype <= 20))
       lvl = 120;
     else if ((cortype > 20) && (cortype <= 30))
       lvl = 140;
     else if (cortype > 30) {
       lvl = 160;
     }
     return lvl;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestMyArticle
 * JD-Core Version:    0.6.2
 */