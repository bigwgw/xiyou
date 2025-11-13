 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.Armingsuit;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.User_Arming_Profile_Bean;
 import com.game.xiyou.db.LockDAO;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.ArmingShopLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.LockLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestArmingshop
 {
   public static int send_armingshop_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1263);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("武器店");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existArm())
     {
       if ((site.getId() == 2) || (site.getId() == 3) || (site.getId() == 823))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("小刀(武器)");
         gpibean.setAct_id(1297);
         gpibean.setP1(189);
         gpibean.setP2(2);
         gpibean.setP3(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("购买");
         gpibean.setAct_id(1298);
         gpibean.setP1(189);
         gpibean.setP2(2);
         gpibean.setP3(1);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("镔铁斧(武器)");
         gpibean.setAct_id(1297);
         gpibean.setP1(2);
         gpibean.setP2(2);
         gpibean.setP3(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("购买");
         gpibean.setAct_id(1298);
         gpibean.setP1(2);
         gpibean.setP2(2);
         gpibean.setP3(1);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("镔铁甲(铠甲)");
         gpibean.setAct_id(1297);
         gpibean.setP1(82);
         gpibean.setP2(3);
         gpibean.setP3(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("购买");
         gpibean.setAct_id(1298);
         gpibean.setP1(82);
         gpibean.setP2(3);
         gpibean.setP3(1);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("祈福链坠(项饰)");
         gpibean.setAct_id(1297);
         gpibean.setP1(72);
         gpibean.setP2(4);
         gpibean.setP3(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("购买");
         gpibean.setAct_id(1298);
         gpibean.setP1(72);
         gpibean.setP2(4);
         gpibean.setP3(1);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("如意手环(护腕)");
         gpibean.setAct_id(1297);
         gpibean.setP1(62);
         gpibean.setP2(5);
         gpibean.setP3(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("购买");
         gpibean.setAct_id(1298);
         gpibean.setP1(62);
         gpibean.setP2(5);
         gpibean.setP3(1);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多装备");
         gpibean.setAct_id(1299);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("购买装备");
         gpibean.setAct_id(1299);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("回收装备");
       gpibean.setAct_id(1300);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       flag = false;
 
       RequestProcess.send_to_site(req, rps, ses, site);
     }
 
     if (site.getId() != 2) {
       gpPack.setRtn_act_id(1260);
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_armingshop_detail(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int armingid = req.getP1();
 
     int type = req.getP2();
 
     int backtype = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(1297);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("购买装备");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1299);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existArm())
     {
       if ((type > 6) || (type < 1)) type = 1;
 
       gpPack.setRtn_p1(type);
 
       Arming_Bean ab = ArmingShopLogic.getShopArmingClassBean(armingid, site.getId());
 
       if (ab != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("携带银:" + TempLogic.getUserMoney(ses.getRoleid()) + "两");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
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
         gpibean.setContent("购买价:" + ab.getPrice() + "两");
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
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("五行:随机");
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
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("购买");
         gpibean.setAct_id(1302);
         gpibean.setP1(armingid);
         gpibean.setP2(type);
         gpibean.setP3(backtype);
         gpibean.setP4(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (SanGuoUtil.playerCanUseBinDingSilver(ses)) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("绑银购买");
           gpibean.setAct_id(1302);
           gpibean.setP1(armingid);
           gpibean.setP2(type);
           gpibean.setP3(backtype);
           gpibean.setP4(2);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     }
     else
     {
       flag = false;
 
       RequestProcess.send_to_site(req, rps, ses, site);
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_armingshop_buy(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int armingid = req.getP1();
 
     int type = req.getP2();
     int backtype = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(1298);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("购买装备");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1299);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existArm())
     {
       if ((type > 6) || (type < 1)) type = 1;
 
       gpPack.setRtn_p1(type);
 
       Arming_Bean ab = ArmingShopLogic.getShopArmingClassBean(armingid, site.getId());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("您现有" + TempLogic.getUserMoney(ses.getRoleid()) + "两");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (ab != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("装备:" + ab.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("价格:" + ab.getPrice() + "两");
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
 
         if (ab.getType() == 4) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(20);
           gpibean.setContent("五行：随机");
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
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("购买");
         gpibean.setAct_id(1302);
         gpibean.setP1(armingid);
         gpibean.setP2(type);
         gpibean.setP3(backtype);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         int need_dhj = 0;
         if (ab.getLevel() == 1)
         {
           need_dhj = 291;
         }
         else if (ab.getLevel() == 2)
         {
           need_dhj = 292;
         }
         else if (ab.getLevel() == 3)
         {
           need_dhj = 293;
         }
 
         if (need_dhj > 0)
         {
           MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), need_dhj);
           if ((mgb != null) && (mgb.getNum() > 0))
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("您持有'" + mgb.getName() + "'购买后可免除一件装备银两.");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
         }
 
       }
 
     }
     else
     {
       flag = false;
 
       RequestProcess.send_to_site(req, rps, ses, site);
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_armingshop_buy_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int armingid = req.getP1();
 
     int type = req.getP2();
     int backtype = req.getP3();
     int count = 1;
 
     boolean flag = true;
 
     gpPack.setPage_id(1302);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("购买装备");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existArm())
     {
       String str = ArmingShopLogic.buy_Shop_Arming(armingid, ses.getRoleid(), count, site.getId(), ses.getSid(), req.getP4());
 
       flag = false;
       RequestProcess.sendMsgBox(rps, str);
       if ((type > 6) || (type < 1)) type = 1;
 
       req.setP1(type);
       req.setP2(0);
       if (backtype == 1) {
         return 3;
       }
       return 2;
     }
 
     flag = false;
 
     RequestProcess.send_to_site(req, rps, ses, site);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_armingshop_type(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
 
     boolean flag = true;
     int type = req.getP1();
 
     gpPack.setPage_id(1299);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("军械商");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
     gpPack.setPage_tab(1);
     gpPack.setPage_action(4);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if ((type < 1) || (type > 6)) {
       type = 4;
     }
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.buy_armingshop_tab(req, rps, ses);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_armingshop_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1301);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("购买装备");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1299);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existArm())
     {
       if ((type > 6) || (type < 1)) type = 1;
 
       ArrayList list = ArmingShopLogic.getShopArmingList(type, site.getId());
 
       int N = 0;
       if (list.size() % 80 > 0)
       {
         N = list.size() / 80;
         N++;
       } else {
         N = list.size() / 80;
       }
 
       int pageid = req.getP2();
       if (pageid >= N) {
         pageid = 0;
       }
       if (N > 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(1301);
         gpibean.setP1(type);
         gpibean.setP2(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (list.size() == 0)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "暂时没有此类装备出售.");
       }
       else
       {
         int i = pageid * 80;
         do {
           Arming_Bean bean = (Arming_Bean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName() + "(" + bean.getPrice() + "两)");
           gpibean.setAct_id(1297);
           gpibean.setP1(bean.getId());
           gpibean.setP2(type);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("    ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("购买");
           gpibean.setAct_id(1298);
           gpibean.setP1(bean.getId());
           gpibean.setP2(type);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           i++; if (i >= 80 + pageid * 80) break;  } while (i < list.size());
       }
 
     }
     else
     {
       flag = false;
 
       RequestProcess.send_to_site(req, rps, ses, site);
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_armingshop_sell(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1300);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("武器店");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     ArrayList list2 = ArmingLogic.getInnUserArmingList(ses.getRoleid());
 
     ArrayList list = new ArrayList();
 
     ArrayList lockList = LockDAO.getArmingDAO(ses.getRoleid());
 
     if (list2.size() > 0)
     {
       User_Arming_Profile_Bean pf = ArmingLogic.getUserProfile(ses.getRoleid());
       for (int i = 0; i < list2.size(); i++)
       {
         int id = ((Arming_Bean)list2.get(i)).getId();
         int class_id = ((Arming_Bean)list2.get(i)).getClass_id();
         if ((pf.getBody() != id) && (pf.getFoot() != id) && (pf.getHead() != id) && (pf.getLeft_hand() != id) && 
           (pf.getNeck() != id) && (pf.getRight_hand() != id) && (((Arming_Bean)list2.get(i)).getIs_lock() == 0) && (((Arming_Bean)list2.get(i)).getBd_arming() == 0) && 
           (class_id != 173) && (class_id != 172) && (class_id != 189))
         {
           list.add((Arming_Bean)list2.get(i));
         }
       }
     }
 
     int N = 0;
     if (list.size() % 80 > 0)
     {
       N = list.size() / 80;
       N++;
     } else {
       N = list.size() / 80;
     }
 
     int pageid = req.getP1();
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(1300);
       gpibean.setP1(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (list.size() == 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您没有可以出售的装备");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       for (int i = pageid * 80; (i < 80 + pageid * 80) && (i < list.size()); i++)
       {
         Arming_Bean bean = (Arming_Bean)list.get(i);
 
         if (!lockList.contains(Integer.valueOf(bean.getId())))
         {
           int sell_price = ArmingLogic.get_sell_price(bean.getLevel());
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(1303);
           gpibean.setP1(bean.getId());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + sell_price + "两)");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("      ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("出售");
           gpibean.setAct_id(1304);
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
 
   public static int send_armingshop_arming_detail(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int armingid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1303);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("武器店");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1300);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     Arming_Bean ab = ArmingLogic.getArmingBeanByID(armingid, ses.getRoleid());
 
     if (ab != null)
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
       gpibean.setContent("效果:" + ab.getXG());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("负重:" + ab.getWeight());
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
 
       if (ab.getType() == 4) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("五行:随机");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       String str_need = ab.getNeed(ses.getSid());
       str_need = str_need.replace("<br/>", "");
       if (!str_need.equals(""))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("佩带条件:" + str_need);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个装备");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static synchronized int send_armingshop_sell_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int aid = req.getP1();
 
     int qr = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1304);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("武器店");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1300);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid, ses.getRoleid());
 
     if ((qr == 9) && (ab != null) && (ab.getLevel() > 4) && (ab.getIs_lock() == 0) && (ab.getBd_arming() == 0))
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, ArmingLogic.do_sell_arming(ses, aid, ab.getType(), ab.getLevel()));
       req.setP1(0);
       req.setP2(0);
       return 3;
     }
     if (site.existArm())
     {
       if (qr != 9)
       {
         if (ab != null)
         {
           if ((ab.getIs_lock() == 0) && (ab.getBd_arming() == 0))
           {
             if (ab.getLevel() > 4)
             {
               if (LockLogic.isLock(ses.getRoleid(), aid, 2))
               {
                 req.setP1(aid);
                 req.setP2(0);
                 return 2;
               }
 
               int sell_price = ArmingLogic.get_sell_price(ab.getLevel());
               String str = "出售价为:" + sell_price + "两,确定要出售" + ab.getName() + "吗?";
               flag = false;
               RequestProcess.sendMsgBox_Sel(rps, str, "确定出售", 1304, aid, 9, 0, 0, 0);
             }
             else
             {
               flag = false;
               RequestProcess.sendMsgBox(rps, "低级装备不能出售");
             }
           }
           else
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "此装备不能出售");
           }
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "装备不存在");
         }
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "装备成功出售");
         req.setP1(0);
         req.setP2(0);
         return 3;
       }
     } else {
       flag = false;
 
       RequestProcess.send_to_site(req, rps, ses, site);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int arming_suit(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     int type = req.getP1();
 
     gpPack.setPage_id(5517);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("神兵套装");
 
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
     if ((type < 1) || (type > 6)) {
       type = 1;
     }
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.arming_suit_tab(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int buy_arming_suit(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int armid = req.getP1();
     int lvl = req.getP2();
     int oldarmid = req.getP3();
     int type = req.getP4();
     boolean flag = true;
 
     gpPack.setPage_id(5523);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("购买套装");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(5522);
 
     gpPack.setRtn_p1(type);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Arming_Bean arming = ArmingLogic.getArmingClass(armid);
     Armingsuit suit = ArmingLogic.getArmingSuit(lvl);
 
     if ((arming != null) && (suit != null)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(22);
       gpibean.setContent(arming.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(22);
       gpibean.setContent(suit.getSuit_name());
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(24);
       gpibean.setContent("效果：" + arming.getXG());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("套装效果：");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(24);
       gpibean.setContent("穿戴全套套装可");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(24);
       gpibean.setContent(suit.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(22);
       gpibean.setContent("负重:" + arming.getWeight());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(22);
       if (lvl == 0)
         gpibean.setContent("佩带所需等级:等级大于1");
       else {
         gpibean.setContent("佩带所需等级:等级大于" + lvl * 10);
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(22);
       if (lvl == 0) {
         gpibean.setContent("您当前等级:等级" + User.getLvl(ses.getSid()) + "级(可装备)");
       }
       else if (User.getLvl(ses.getSid()) >= lvl * 10)
         gpibean.setContent("您当前等级:等级" + User.getLvl(ses.getSid()) + "级(可装备)");
       else {
         gpibean.setContent("您当前等级:等级" + User.getLvl(ses.getSid()) + "级(不可装备)");
       }
 
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (lvl == 0)
       {
         if (Goods_Logic.getUserGoodsCount(ses.getRoleid(), 416) > 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("购买所需金砖:49金砖");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("如果您有[神兵打折券],可半价购买神兵套装部件");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("[神兵打折券]可从vip1，vip2奖励中获得");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("vip1查看");
           gpibean.setAct_id(6209);
           gpibean.setP1(1);
           gpibean.setP2(1);
           gpibean.setP3(1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("vip2查看");
           gpibean.setAct_id(6209);
           gpibean.setP1(1);
           gpibean.setP2(1);
           gpibean.setP3(1);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("购买所需金砖:98金砖");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("购买");
         gpibean.setAct_id(5525);
         gpibean.setP1(armid);
         gpibean.setP2(lvl);
         gpibean.setP4(type);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else {
         int price = 0;
         if (arming.getLevel() == 2)
           price = 198;
         else if (arming.getLevel() == 3)
           price = 398;
         else if (arming.getLevel() == 4)
           price = 598;
         else if (arming.getLevel() == 5) {
           price = 998;
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("升级所需金砖:" + price + "金砖");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("升级");
         gpibean.setAct_id(5524);
         gpibean.setP1(armid);
         gpibean.setP2(lvl);
         gpibean.setP3(oldarmid);
         gpibean.setP4(type);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static void buy_arming_suit2(SanguoRequest req, SanguoResponse rps, Session ses) {
     int armid = req.getP1();
     int state = req.getP3();
     int type = req.getP4();
     int gid = req.getP5();
 
     if ((armid < 545) || (armid > 550)) {
       RequestProcess.sendMsgBox(rps, "您的操作有误，请您正常游戏，您的ID已经记录到黑名单中");
       return;
     }
 
     if ((gid == 416) && (Goods_Logic.getUserGoodsCount(ses.getRoleid(), gid) > 0) && (state == 0)) {
       RequestProcess.sendMsgBox_Sel_Type3(rps, "点击确定将以49金砖购买该装备消耗一个优惠卷，取消将返回购买列表", "确定", 5525, armid, 0, 1, type, gid, "取消", 5525, 0, 0, 2, 0, 0);
       return;
     }
     if (state == 2) {
       arming_suit(req, rps, ses);
       return;
     }
 
     String str = ArmingShopLogic.buy_Arming_suit(armid, ses.getRoleid(), 1, ses.getSid());
 
     RequestProcess.sendMsgBox(rps, str);
     req.setP1(type);
     req.setP2(0);
     req.setP3(0);
     req.setP4(0);
     req.setP5(0);
     arming_suit(req, rps, ses);
   }
 
   public static int lvlup_arming_suit(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int armid = req.getP1();
     int lvl = req.getP2();
     int oldarmid = req.getP3();
     int type = req.getP4();
     if (oldarmid == 0) {
       RequestProcess.sendMsgBox(rps, "系统错误，请重新操作");
       return 1;
     }
 
     if ((armid < 551) || (armid > 574)) {
       RequestProcess.sendMsgBox(rps, "您的操作有误，请您正常游戏，您的ID已经记录到黑名单中");
       return 1;
     }
 
     String str = ArmingShopLogic.lvlup_Arming_suit(armid, ses.getRoleid(), 1, ses.getSid(), oldarmid, lvl);
     RequestProcess.sendMsgBox(rps, str);
     req.setP1(type);
     req.setP2(0);
     req.setP3(0);
     req.setP4(0);
     req.setP5(0);
     arming_suit(req, rps, ses);
     return 1;
   }
 
   public static int suit_convert_stone(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int armid = req.getP1();
     int convert = req.getP2();
     int type = req.getP4();
     boolean flag = true;
 
     gpPack.setPage_id(5526);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("兑换宝石");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(5522);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Arming_Bean arming = ArmingLogic.getArmingBeanByID(armid, ses.getRoleid());
     if ((arming != null) && ((arming.getClass_id() < 569) || (arming.getClass_id() > 574))) {
       RequestProcess.sendMsgBox(rps, "您的操作有误，请您正常游戏，您的ID已经记录到黑名单中");
       return 1;
     }
     if (convert == 1) {
       if ((arming != null) && (arming.getLevel() == 5)) {
         if (ArmingLogic.userArmingIsSuit(arming.getClass_id(), arming.getLevel() - 1)) {
           if (User.getLvl(ses.getSid()) >= 50) {
             StoneBean sbean = null;
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 8, 3);
             if (sbean != null) {
               ArmingLogic.chuckArming(ses.getRoleid(), arming.getType(), arming.getId());
               RequestProcess.sendMsgBox(rps, "您成功使用" + arming.getName() + "兑换到一个" + sbean.getLevel() + "级" + sbean.getName());
               req.setP1(type);
               req.setP2(0);
               req.setP3(0);
               req.setP4(0);
               req.setP5(0);
               arming_suit(req, rps, ses);
               return 1;
             }
           } else {
             RequestProcess.sendMsgBox(rps, "您还未到达50级无法兑换宝石");
           }
         }
         else RequestProcess.sendMsgBox(rps, "您的装备不是[雷神套装]的部件，无法兑换宝石");
       }
       else {
         RequestProcess.sendMsgBox(rps, "您的装备不存在，请正确操作");
       }
     }
     if (arming.getLevel() != 5) {
       RequestProcess.sendMsgBox(rps, "服务器无响应，请稍后再试");
       return 1;
     }
     if (arming != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(arming.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("雷神套装");
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果：" + arming.getXG());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("介绍:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("   " + arming.getDesc());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("兑换");
       gpibean.setAct_id(5526);
       gpibean.setP1(armid);
       gpibean.setP2(1);
       gpibean.setP4(type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestArmingshop
 * JD-Core Version:    0.6.2
 */