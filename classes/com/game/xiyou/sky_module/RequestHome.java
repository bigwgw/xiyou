 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.HouseBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.NpcSort;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.BdSilverLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HouseLogic;
 import com.game.xiyou.logic.InnLogic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestHome
 {
   public static int send_home_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int home_id = req.getP1();
     int owner_id = req.getP2();
     int action = req.getP3();
     boolean flag1 = true;
 
     gpPack.setPage_id(1480);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("存取仙宠");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existYaMen())
     {
       int flag = 0;
 
       HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
       if (hb != null)
       {
         home_id = hb.getId();
       }
 
       if ((action == 1) && (home_id > 0) && (hb != null) && (owner_id == ses.getRoleid()) && (home_id == hb.getId()) && (ses.getRoleid() == hb.getUser_id())) {
         if (InnLogic.useHouse(site.getId(), home_id, owner_id, ses.getRoleid(), ses.getSid()) == 1) {
           flag1 = false;
           RequestProcess.sendMsgBox(rps, "您和仙宠的气血和法力都完全恢复了");
           req.setP1(0);
           req.setP2(0);
           req.setP3(0);
           return 2;
         }
 
         hb = InnLogic.getUserHouse(ses.getRoleid(), site.getId());
       }
 
       if (hb == null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您只有在" + site.getName() + "购买房产后才可以在这里拥有管家功能,在家中可以免费寄存物品装备和仙宠,并且可以闭关修炼");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         ArrayList list = InnLogic.getPlayerCortege(ses.getRoleid(), 2);
 
         gpPack.setTitle("管家(" + hb.getName() + ")");
 
         if (hb.getLevel() > 5) {
           hb.setLevel(5);
         }
 
         if (hb.getUsetime() < hb.getLevel()) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("休息");
           gpibean.setAct_id(1480);
           gpibean.setP1(hb.getId());
           gpibean.setP2(hb.getUser_id());
           gpibean.setP3(1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + (hb.getLevel() - hb.getUsetime()) + "次)");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         if ((flag == 1) || (User.getRoleSpouse(ses.getSid()) > 0)) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("夫妻公共库房");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(66);
           gpibean.setContent("提取物品");
           gpibean.setAct_id(1482);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         if (flag == 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("私人库房");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(66);
           gpibean.setContent("寄存物品");
           gpibean.setAct_id(1483);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(66);
           gpibean.setContent("提取物品");
           gpibean.setAct_id(1484);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("厢房");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(66);
           gpibean.setContent("仙宠留守");
           gpibean.setAct_id(1485);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(66);
           gpibean.setContent("仙宠招领");
           gpibean.setAct_id(1486);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if (list.size() > 0) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(" + list.size() + ")");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("密室");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(66);
           gpibean.setContent(hb.getLevel() + "级密室");
           gpibean.setAct_id(1487);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("演武厅");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if (hb.getLevel() < 3) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(hb.getName() + "没有演武厅");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(66);
             gpibean.setContent(hb.getLevel() - 2 + "演武厅");
             gpibean.setAct_id(1488);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
       }
 
     }
     else
     {
       flag1 = false;
 
       RequestProcess.send_to_site(req, rps, ses, site);
     }
 
     if (flag1) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_rest(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int home_id = req.getP1();
     int owner_id = req.getP2();
     int action = req.getP3();
     boolean flag1 = true;
 
     gpPack.setPage_id(1479);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("休息室");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existYaMen())
     {
       int flag = 0;
       UserRole spouseuser = null;
       HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
       if (hb != null)
       {
         home_id = hb.getId();
       }
       else {
         home_id = 0;
         if (User.getRoleSpouse(ses.getSid()) > 0) {
           spouseuser = TempLogic.getUserRoleBuf(User.getRoleSpouse(ses.getSid()));
           hb = InnLogic.getUserHouse(spouseuser.getId());
 
           if (hb != null)
           {
             flag = 1;
             home_id = hb.getId();
           }
 
         }
 
       }
 
       if ((action == 1) && (home_id > 0))
       {
         if (InnLogic.useHouse(site.getId(), home_id, owner_id, ses.getRoleid(), ses.getSid()) == 1) {
           flag1 = false;
           RequestProcess.sendMsgBox(rps, "您和仙宠的气血和法力都完全恢复了");
           req.setP1(0);
           req.setP2(0);
           req.setP3(0);
           send_home_rest(req, rps, ses);
           return 2;
         }
 
         if (flag == 1)
         {
           hb = InnLogic.getUserHouse(spouseuser.getId(), site.getId());
         }
         else
         {
           hb = InnLogic.getUserHouse(ses.getRoleid(), site.getId());
         }
       }
 
       if (hb == null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您只有在" + site.getName() + "雇佣童子后才可以在这里免费休息");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         if (flag == 1) {
           gpPack.setTitle("您配偶" + spouseuser.getName() + "的(" + hb.getName() + ")");
         }
         else {
           gpPack.setTitle(hb.getName());
         }
 
         if (hb.getUsetime() < hb.getLevel()) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("休息介绍：");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("  当您雇佣童子后，可根据童子的等级获取一定次数的休息机会，每次休息可以恢复您与您的仙宠的全部精血。");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(66);
           gpibean.setContent("休息");
           gpibean.setAct_id(1479);
           gpibean.setP1(hb.getId());
           gpibean.setP2(hb.getUser_id());
           gpibean.setP3(1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + (hb.getLevel() - hb.getUsetime()) + "次)");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           String content = "  您今天的休息次数已经用完，可以升级童子或等到明天再来免费休息！";
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(content);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("休息介绍：");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("  当您雇佣童子后，可根据童子的等级获取一定次数的休息机会，每次休息可以恢复您与您的仙宠的全部精血。");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
     } else {
       flag1 = false;
       RequestProcess.send_to_site(req, rps, ses, site);
     }
 
     if (flag1) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_public_goods(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1481);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("寄存物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1480);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("药品");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("矿石");
     gpibean.setAct_id(1489);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("杂物");
     gpibean.setAct_id(1490);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     ArrayList list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 1);
 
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
       gpibean.setType(66);
       gpibean.setContent("更多");
       gpibean.setAct_id(1481);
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
       gpibean.setContent("您暂时没有药品可以寄存");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         MyGoodsBean bean = (MyGoodsBean)list.get(i);
         String name = "";
         if (bean.getName().length() > 8)
           name = bean.getName().substring(0, 5) + "...";
         else {
           name = bean.getName();
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(name);
         gpibean.setAct_id(1491);
         gpibean.setP1(bean.getId());
         gpibean.setP2(1);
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
         gpibean.setType(66);
         gpibean.setContent("寄存");
         gpibean.setAct_id(1492);
         gpibean.setP1(bean.getId());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_public_ore(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1489);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("寄存物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1480);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("药品");
     gpibean.setAct_id(1481);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("矿石");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("杂物");
     gpibean.setAct_id(1490);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     ArrayList list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 5);
 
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
       gpibean.setType(66);
       gpibean.setContent("更多");
       gpibean.setAct_id(1489);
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
       gpibean.setContent("您暂时没有矿石可以寄存");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setAct_id(1491);
         gpibean.setP1(bean.getId());
         gpibean.setP2(5);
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
         gpibean.setType(66);
         gpibean.setContent("寄存");
         gpibean.setAct_id(1492);
         gpibean.setP1(bean.getId());
         gpibean.setP2(5);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_public_others(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1490);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("寄存物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1480);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("药品");
     gpibean.setAct_id(1481);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("矿石");
     gpibean.setAct_id(1489);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("杂物");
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
       gpibean.setType(66);
       gpibean.setContent("更多");
       gpibean.setAct_id(1490);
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
       gpibean.setContent("您暂时没有杂物可以寄存");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
         String name = "";
         if (bean.getName().length() > 8)
           name = bean.getName().substring(0, 5) + "...";
         else {
           name = bean.getName();
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(name);
         gpibean.setAct_id(1491);
         gpibean.setP1(bean.getId());
         gpibean.setP2(4);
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
         gpibean.setType(66);
         gpibean.setContent("寄存");
         gpibean.setAct_id(1492);
         gpibean.setP1(bean.getId());
         gpibean.setP2(4);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_public_goods_info(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1491);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("物品详细");
 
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
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if (mgb != null)
     {
       gpPack.setTitle(mgb.getName());
 
       if (mgb.getName().length() > 8) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("名称:" + mgb.getName().substring(0, 8));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    " + mgb.getName().substring(8));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("名称:" + mgb.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       gpibean.setContent(200000 + mgb.getPic());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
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
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(66);
       gpibean.setContent("寄存");
       gpibean.setAct_id(1492);
       gpibean.setP1(gid);
       gpibean.setP2(type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
     if (type == 5)
     {
       gpPack.setRtn_act_id(1489);
     }
     else if (type == 4)
     {
       gpPack.setRtn_act_id(1490);
     }
     else
     {
       gpPack.setRtn_act_id(1481);
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_public_goods_save(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1492);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("寄存物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if (mgb != null)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("拥有数量:" + mgb.getNum());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       int maxcount = 30;
       if ((User.getTransformTimes(User.getRoleType(ses.getSid())) > 0) && 
         (mgb.getType() > 0) && (mgb.getType() < 4)) {
         maxcount = 99;
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入寄存数量(1到" + maxcount + "个)");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("1");
       gpibean.setP1(2);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(66);
       gpibean.setContent("确定寄存");
       gpibean.setAct_id(1493);
       gpibean.setP1(gid);
       gpibean.setP2(type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
 
     if (type == 5)
     {
       gpPack.setRtn_act_id(1489);
     }
     else if (type == 4)
     {
       gpPack.setRtn_act_id(1490);
     }
     else
     {
       gpPack.setRtn_act_id(1481);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_public_goods_save_confirm(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int gid = req.getP1();
     int type = req.getP2();
     int count = 0;
     try {
       count = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
 
     gpPack.setPage_id(1493);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("寄存物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     boolean ff = true;
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     int maxcount = 30;
     if ((User.getTransformTimes(User.getRoleType(ses.getSid())) > 0) && 
       (mgb.getType() > 0) && (mgb.getType() < 4)) {
       maxcount = 99;
     }
     if ((count > mgb.getNum()) || (count < 1) || (count > maxcount))
     {
       RequestProcess.sendMsgBox(rps, "您输入的数量不正确");
 
       ff = false;
     }
     if (mgb != null)
     {
       HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
       if ((hb == null) && 
         (User.getRoleSpouse(ses.getSid()) > 0)) {
         hb = InnLogic.getUserHouse(User.getRoleSpouse(ses.getSid()));
       }
 
       if (ff) {
         int ret = InnLogic.updateHomeUserGoods(ses.getRoleid(), hb.getId(), gid, count, 1, ses.getSid());
         if (ret == 100) {
           RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
         }
         else if (ret == 101) {
           RequestProcess.sendMsgBox(rps, "您操作频繁,请稍候再试!");
         }
         else if (ret == 102) {
           RequestProcess.sendMsgBox(rps, "您的公共库房只能存放200个物品!");
         }
         else {
           RequestProcess.sendMsgBox(rps, "您成功寄存了" + count + "个" + mgb.getName() + "目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
         }
       }
       else
       {
         RequestProcess.sendMsgBox(rps, "您没有这个物品");
       }
 
     }
 
     if (type == 5)
     {
       return 2;
     }
     if (type == 4)
     {
       return 3;
     }
 
     return 4;
   }
 
   public static int send_home_public_goods_pick(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1482);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("提取物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1480);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existInn())
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("药品");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("矿石");
       gpibean.setAct_id(1494);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("杂物");
       gpibean.setAct_id(1495);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
 
       if ((hb == null) && 
         (User.getRoleSpouse(ses.getSid()) > 0)) {
         hb = InnLogic.getUserHouse(User.getRoleSpouse(ses.getSid()));
       }
 
       ArrayList list = InnLogic.getHomeGoodsList(hb.getId(), 1);
 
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
         gpibean.setType(66);
         gpibean.setContent("更多");
         gpibean.setAct_id(1482);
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
         gpibean.setContent("您暂时没有药品可以提取");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         int i = start;
         do {
           MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(bean.getName() + "(" + bean.getNum() + ")");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("     ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(66);
           gpibean.setContent("提取");
           gpibean.setAct_id(1496);
           gpibean.setP1(bean.getId());
           gpibean.setP2(1);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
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
 
   public static int send_home_public_ore_pick(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1494);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("提取物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1480);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("药品");
     gpibean.setAct_id(1482);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("矿石");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("杂物");
     gpibean.setAct_id(1495);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
     if ((hb == null) && 
       (User.getRoleSpouse(ses.getSid()) > 0)) {
       hb = InnLogic.getUserHouse(User.getRoleSpouse(ses.getSid()));
     }
 
     ArrayList list = InnLogic.getHomeGoodsList(hb.getId(), 5);
 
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
       gpibean.setType(66);
       gpibean.setContent("更多");
       gpibean.setAct_id(1494);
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
       gpibean.setContent("您暂时没有矿石可以提取");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getName() + "(" + bean.getNum() + ")");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("     ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("提取");
         gpibean.setAct_id(1496);
         gpibean.setP1(bean.getId());
         gpibean.setP2(5);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_public_others_pick(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1495);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("提取物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1480);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("药品");
     gpibean.setAct_id(1482);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("矿石");
     gpibean.setAct_id(1494);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("杂物");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
 
     if ((hb == null) && 
       (User.getRoleSpouse(ses.getSid()) > 0)) {
       hb = InnLogic.getUserHouse(User.getRoleSpouse(ses.getSid()));
     }
 
     ArrayList list = InnLogic.getHomeGoodsList(hb.getId(), 4);
 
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
       gpibean.setType(66);
       gpibean.setContent("更多");
       gpibean.setAct_id(1495);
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
       gpibean.setContent("您暂时没有杂物可以提取");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
         if (bean.getName().length() > 8) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(bean.getName().substring(0, 5) + "...");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(bean.getName());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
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
         gpibean.setType(66);
         gpibean.setContent("提取");
         gpibean.setAct_id(1496);
         gpibean.setP1(bean.getId());
         gpibean.setP2(4);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_public_goods_pick_select(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1496);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("提取物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
 
     if ((hb == null) && 
       (User.getRoleSpouse(ses.getSid()) > 0)) {
       hb = InnLogic.getUserHouse(User.getRoleSpouse(ses.getSid()));
     }
 
     ArrayList list = InnLogic.getHomeGoodsList(hb.getId(), type);
 
     for (int i = 0; i < list.size(); i++)
     {
       MyGoodsBean mgb = (MyGoodsBean)list.get(i);
       if (mgb.getId() == gid)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("名称:" + mgb.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("寄存数量:" + mgb.getNum());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         int maxcount = 30;
         if ((User.getTransformTimes(User.getRoleType(ses.getSid())) > 0) && 
           (mgb.getType() > 0) && (mgb.getType() < 4)) {
           maxcount = 99;
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("请输入提取数量(1到" + maxcount + "个)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(35);
         gpibean.setContent("1");
         gpibean.setP1(2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("确定提取");
         gpibean.setAct_id(1497);
         gpibean.setP1(gid);
         gpibean.setP2(type);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (type == 5)
     {
       gpPack.setRtn_act_id(1494);
     }
     else if (type == 4)
     {
       gpPack.setRtn_act_id(1495);
     }
     else
     {
       gpPack.setRtn_act_id(1482);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_public_goods_pick_confirm(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int gid = req.getP1();
     int type = req.getP2();
     int count = 0;
     try {
       count = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
 
     gpPack.setPage_id(1497);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("提取物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
     if ((hb == null) && 
       (User.getRoleSpouse(ses.getSid()) > 0)) {
       hb = InnLogic.getUserHouse(User.getRoleSpouse(ses.getSid()));
     }
 
     ArrayList list = InnLogic.getHomeGoodsList(hb.getId(), type);
     for (int i = 0; i < list.size(); i++)
     {
       MyGoodsBean mgb = (MyGoodsBean)list.get(i);
       if (mgb.getId() == gid)
       {
         int maxcount = 30;
         if ((User.getTransformTimes(User.getRoleType(ses.getSid())) > 0) && 
           (mgb.getType() > 0) && (mgb.getType() < 4)) {
           maxcount = 99;
         }
         if ((count > mgb.getNum()) || (count < 1) || (count > maxcount))
         {
           RequestProcess.sendMsgBox(rps, "您输入的数量不正确");
         }
         else if (User.getWeight(ses.getSid()) + count > User.getMaxWeight(ses.getSid()))
         {
           RequestProcess.sendMsgBox(rps, "您的负重不够了");
         }
         else
         {
           int ret = InnLogic.updateHomeUserGoods(ses.getRoleid(), hb.getId(), gid, count, 2, ses.getSid());
           if (ret == 100) {
             RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
           }
           else if (ret == 101) {
             RequestProcess.sendMsgBox(rps, "您操作频繁,请稍候再试!");
           }
           else {
             String str = "您成功提取了" + count + "个" + mgb.getName() + "目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid());
             RequestProcess.sendMsgBox(rps, str);
           }
         }
       }
     }
     if (type == 5)
     {
       return 2;
     }
     if (type == 4)
     {
       return 3;
     }
 
     return 4;
   }
 
   public static int send_home_goods(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1483);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("寄存物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
     gpPack.setPage_tab(1);
     gpPack.setPage_action(1);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int type = req.getP1();
 
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.inn_goods_save(req, rps, ses);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_arming(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int armingid = req.getP1();
     int action = req.getP2();
 
     if (action == 1)
     {
       int is_flag = ArmingLogic.SaveUserArming(ses.getRoleid(), armingid);
       if (is_flag == 1)
       {
         RequestProcess.sendMsgBox(rps, "寄存装备成功");
         req.setP1(0);
         req.setP2(0);
         return 2;
       }
       RequestProcess.sendMsgBox(rps, "寄存装备失败，请稍后再试");
     }
 
     return 1;
   }
 
   public static int send_home_ore(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1499);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("寄存物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1480);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("药品");
     gpibean.setAct_id(1483);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("装备");
     gpibean.setAct_id(1498);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("矿石");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("杂物");
     gpibean.setAct_id(1500);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     ArrayList list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 5);
 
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
       gpibean.setType(66);
       gpibean.setContent("更多");
       gpibean.setAct_id(1499);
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
       gpibean.setContent("您暂时没有矿石可以寄存");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setAct_id(1501);
         gpibean.setP1(bean.getId());
         gpibean.setP2(5);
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
         gpibean.setType(66);
         gpibean.setContent("寄存");
         gpibean.setAct_id(1502);
         gpibean.setP1(bean.getId());
         gpibean.setP2(5);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_others(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1500);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("寄存物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1480);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("药品");
     gpibean.setAct_id(1483);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("装备");
     gpibean.setAct_id(1498);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("矿石");
     gpibean.setAct_id(1499);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("杂物");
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
       gpibean.setType(66);
       gpibean.setContent("更多");
       gpibean.setAct_id(1500);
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
       gpibean.setContent("您暂时没有杂物可以寄存");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         MyGoodsBean bean = (MyGoodsBean)list.get(i);
         String Name = "";
         if (bean.getName().length() > 8)
           Name = bean.getName().substring(0, 5) + "...";
         else {
           Name = bean.getName();
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(Name);
         gpibean.setAct_id(1501);
         gpibean.setP1(bean.getId());
         gpibean.setP2(4);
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
         gpibean.setType(66);
         gpibean.setContent("寄存");
         gpibean.setAct_id(1502);
         gpibean.setP1(bean.getId());
         gpibean.setP2(4);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_goods_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1501);
 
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
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if (mgb != null)
     {
       gpPack.setTitle(mgb.getName());
       String Name1 = "";
       String Name2 = "";
       boolean show_name = false;
       if (mgb.getName().length() > 8) {
         Name1 = mgb.getName().substring(0, 8);
         Name2 = mgb.getName().substring(8);
         show_name = true;
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       if (show_name)
         gpibean.setContent("名称:" + Name1);
       else {
         gpibean.setContent("名称:" + mgb.getName());
       }
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (show_name) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    " + Name2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       gpibean.setContent(200000 + mgb.getPic());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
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
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(66);
       gpibean.setContent("寄存");
       gpibean.setAct_id(1502);
       gpibean.setP1(gid);
       gpibean.setP2(type);
       gpibean.setP3(req.getP3());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
 
     if (type == 5)
     {
       req.setP1(3);
       gpPack.setRtn_act_id(1483);
     }
     else if (type == 4)
     {
       req.setP1(4);
       gpPack.setRtn_act_id(1483);
     }
     else
     {
       req.setP1(1);
       gpPack.setRtn_act_id(1483);
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_goods_save(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1502);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("寄存物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if (mgb != null)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + (req.getP3() == 99 ? mgb.getName() + "[绑]" : mgb.getName()));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("拥有数量:" + (req.getP3() == 99 ? mgb.getBd_num() : mgb.getNum()));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       int maxcount = 30;
       if ((User.getTransformTimes(User.getRoleType(ses.getSid())) > 0) && 
         (mgb.getType() > 0) && (mgb.getType() < 4)) {
         maxcount = 99;
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入寄存数量(1到" + maxcount + "个)");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("1");
       gpibean.setP1(2);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(66);
       gpibean.setContent("确定寄存");
       gpibean.setAct_id(1504);
       gpibean.setP1(gid);
       gpibean.setP2(type);
       gpibean.setP3(req.getP3());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
 
     if (type == 5)
     {
       req.setP1(3);
       gpPack.setRtn_act_id(1483);
     }
     else if (type == 4)
     {
       req.setP1(4);
       gpPack.setRtn_act_id(1483);
     }
     else
     {
       req.setP1(1);
       gpPack.setRtn_act_id(1483);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_goods_save_confirm(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int gid = req.getP1();
     int type = req.getP2();
     int count = 0;
     try {
       count = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
 
     gpPack.setPage_id(1504);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("寄存物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (gid == 402) {
       RequestProcess.sendMsgBox(rps, "'请神符'无法存放到童子处，请在半个小时内使用，否者是会消失的哦");
       return 1;
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     boolean ff = true;
     if (mgb == null) {
       RequestProcess.sendMsgBox(rps, "您没有这个物品!");
     } else {
       int maxcount = 30;
       if ((User.getTransformTimes(User.getRoleType(ses.getSid())) > 0) && 
         (mgb.getType() > 0) && (mgb.getType() < 4)) {
         maxcount = 99;
       }
       if (count <= (req.getP3() == 99 ? mgb.getBd_num() : mgb.getNum())) { if ((count >= 1) && (count <= maxcount));
       } else {
         RequestProcess.sendMsgBox(rps, "您输入的数量不正确");
 
         ff = false;
       }
     }
     if (mgb != null)
     {
       if (ff) {
         int ret = InnLogic.updateInnUserGoods(ses.getRoleid(), gid, count, 1, ses.getSid(), req.getP3());
         HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
         int cou = 200;
         if (hb != null) {
           if (hb.getLevel() == 1)
             cou = 250;
           else if (hb.getLevel() == 2)
             cou = 300;
           else if (hb.getLevel() == 3)
             cou = 350;
           else if (hb.getLevel() == 4)
             cou = 400;
           else if (hb.getLevel() == 5) {
             cou = 450;
           }
         }
         if (ret == 100)
         {
           RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
         }
         else if (ret == 101) {
           RequestProcess.sendMsgBox(rps, "您操作频繁,请稍候再试!");
         }
         else if (ret == 102) {
           if (hb == null)
             RequestProcess.sendMsgBox(rps, "您存在童子的物品数量不能超过200个!");
           else
             RequestProcess.sendMsgBox(rps, "您存在" + hb.getName() + "的物品数量不能超过" + cou + "个!");
         }
         else
         {
           String str = "您成功寄存了" + count + "个" + mgb.getName() + "目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid());
           RequestProcess.sendMsgBox(rps, str);
         }
       }
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "您没有这个物品!");
     }
 
     if (type == 5)
     {
       return 2;
     }
     if (type == 4)
     {
       return 3;
     }
 
     return 4;
   }
 
   public static int send_home_arming_detail(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int armingid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1503);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1483);
 
     gpPack.setRtn_p1(2);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     Arming_Bean ab = ArmingLogic.getArmingBeanByID(armingid, ses.getRoleid());
 
     if (ab != null)
     {
       gpPack.setTitle(ab.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + ab.getName());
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
 
   public static int send_home_goods_pick(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1484);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("提取物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
     gpPack.setPage_tab(1);
     gpPack.setPage_action(1);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int type = req.getP1();
 
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.inn_goods_pick(req, rps, ses);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_arming_pick(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int armingid = req.getP1();
     int action = req.getP2();
     boolean flag = true;
 
     if (action == 1)
     {
       int ret = ArmingLogic.pickUserArmingForHome(ses.getRoleid(), armingid, 1, ses.getSid());
 
       if (ret == -1) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "提取装备失败!");
       }
       if (ret == -2) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的负重不够,无法提取装备!");
       }
       if (ret == 1) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "提取装备成功!");
         req.setP1(2);
         req.setP2(0);
         send_home_goods_pick(req, rps, ses);
         return 2;
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_ore_pick(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1506);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("提取物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1480);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("药品");
     gpibean.setAct_id(1484);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("装备");
     gpibean.setAct_id(1505);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("矿石");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("杂物");
     gpibean.setAct_id(1507);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     ArrayList list = InnLogic.getInnUserGoodsList(ses.getRoleid(), 5);
 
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
       gpibean.setType(66);
       gpibean.setContent("更多");
       gpibean.setAct_id(1506);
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
       gpibean.setContent("您暂时没有矿石可以提取!");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setAct_id(1508);
         gpibean.setP1(bean.getId());
         gpibean.setP2(5);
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
         gpibean.setType(66);
         gpibean.setContent("提取");
         gpibean.setAct_id(1509);
         gpibean.setP1(bean.getId());
         gpibean.setP2(5);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_others_pick(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1507);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("提取物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1480);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("药品");
     gpibean.setAct_id(1484);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("装备");
     gpibean.setAct_id(1505);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("矿石");
     gpibean.setAct_id(1506);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("杂物");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     ArrayList list = InnLogic.getInnUserGoodsList(ses.getRoleid(), 4);
 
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
       gpibean.setType(66);
       gpibean.setContent("更多");
       gpibean.setAct_id(1507);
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
       gpibean.setContent("您暂时没有杂物可以提取!");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
         String Name1 = "";
         if (bean.getName().length() > 8) {
           Name1 = bean.getName().substring(0, 5) + "...";
         }
         else {
           Name1 = bean.getName();
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(Name1);
         gpibean.setAct_id(1508);
         gpibean.setP1(bean.getId());
         gpibean.setP2(4);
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
         gpibean.setType(66);
         gpibean.setContent("提取");
         gpibean.setAct_id(1509);
         gpibean.setP1(bean.getId());
         gpibean.setP2(4);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_goods_info_pick(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1508);
 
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
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     Goods_Bean mgb = Goods_Logic.getGoodsInfo(gid);
     if (mgb != null)
     {
       gpPack.setTitle(mgb.getName());
 
       String name1 = "";
       String name2 = "";
       if (mgb.getName().length() > 8) {
         name1 = mgb.getName().substring(0, 8);
         name2 = mgb.getName().substring(8);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("名称:" + name1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("\t " + name2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("名称:" + mgb.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       gpibean.setContent(200000 + mgb.getPic());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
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
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(66);
       gpibean.setContent("提取");
       gpibean.setAct_id(1509);
       gpibean.setP1(gid);
       gpibean.setP2(type);
       gpibean.setP3(req.getP3());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
 
     if (type == 5)
     {
       req.setP1(3);
       gpPack.setRtn_act_id(1484);
     }
     else if (type == 4)
     {
       req.setP1(4);
       gpPack.setRtn_act_id(1484);
     }
     else
     {
       req.setP1(1);
       gpPack.setRtn_act_id(1484);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_goods_pick_select(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1509);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("提取物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = InnLogic.getInnUserGoodsList(ses.getRoleid(), type);
 
     for (int i = 0; i < list.size(); i++)
     {
       MyGoodsBean mgb = (MyGoodsBean)list.get(i);
       if (mgb.getId() == gid)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("名称:" + mgb.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (req.getP3() == 99) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("寄存数量:" + mgb.getBd_num());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("寄存数量:" + mgb.getNum());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         int maxcount = 30;
         if ((User.getTransformTimes(User.getRoleType(ses.getSid())) > 0) && 
           (mgb.getType() > 0) && (mgb.getType() < 4)) {
           maxcount = 99;
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("请输入提取数量(1到" + maxcount + "个)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(35);
         gpibean.setContent("1");
         gpibean.setP1(2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("确定提取");
         gpibean.setAct_id(1511);
         gpibean.setP1(gid);
         gpibean.setP2(type);
         gpibean.setP3(req.getP3());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
 
     if (type == 5)
     {
       req.setP1(3);
       gpPack.setRtn_act_id(1484);
     }
     else if (type == 4)
     {
       req.setP1(4);
       gpPack.setRtn_act_id(1484);
     }
     else
     {
       req.setP1(1);
       gpPack.setRtn_act_id(1484);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_goods_pick_confirm(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int gid = req.getP1();
     int type = req.getP2();
     int count = 0;
     try {
       count = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
 
     gpPack.setPage_id(1511);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("提取物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SiteBean site = User.getUserCurSite(ses.getSid());
     ArrayList list = InnLogic.getInnUserGoodsList(ses.getRoleid(), type);
 
     for (int i = 0; i < list.size(); i++)
     {
       MyGoodsBean mgb = (MyGoodsBean)list.get(i);
       if (mgb.getId() == gid)
       {
         int maxcount = 30;
         if ((User.getTransformTimes(User.getRoleType(ses.getSid())) > 0) && 
           (mgb.getType() > 0) && (mgb.getType() < 4)) {
           maxcount = 99;
         }
 
         if (count <= (req.getP3() == 99 ? mgb.getBd_num() : mgb.getNum())) { if ((count >= 1) && (count <= maxcount));
         } else
         {
           RequestProcess.sendMsgBox(rps, "您输入的数量不正确"); continue;
         }if (mgb.getWeight() >= 0) {
           if ((User.getWeight(ses.getSid()) + count > User.getMaxWeight(ses.getSid())) && (mgb.getWeight() > 0))
           {
             if (mgb.getWeight() > 0) {
               RequestProcess.sendMsgBox(rps, "您的负重不够了");
             }
           }
           else
           {
             int ret = InnLogic.updateInnUserGoods(ses.getRoleid(), gid, count, 2, ses.getSid(), req.getP3());
             if (ret == 100) {
               RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
             }
             else if (ret == 101) {
               RequestProcess.sendMsgBox(rps, "您操作频繁,请稍候再试!");
             }
             else {
               HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
               String str = "";
               if (hb == null) {
                 int money = TempLogic.getUserMoney(ses.getRoleid());
                 boolean f = SanGuoUtil.playerCanUseBinDingSilver(ses);
                 if (f) {
                   money += BdSilverLogic.getUserBinDingMoney(ses.getRoleid());
                 }
                 if (money < 100) {
                   RequestProcess.sendMsgBox(rps, "您身上的银两不足此次提取!");
                 }
                 else if (f) {
                   int user_bd_money = BdSilverLogic.getUserBinDingMoney(ses.getRoleid());
                   if (user_bd_money > 0) {
                     if (user_bd_money > 100) {
                       BdSilverLogic.userAddBdSliver(ses.getRoleid(), -100, 6, 0, 0);
                       str = "您成功提取了" + count + "个" + mgb.getName() + ",目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()) + "。由于您没有雇佣童子，本次提取扣去费用绑定银100两";
                     } else {
                       BdSilverLogic.userAddBdSliver(ses.getRoleid(), -user_bd_money, 6, 0, 0);
                       TempLogic.userAddMoney(ses.getRoleid(), -(100 - user_bd_money), 6, 0, 0);
                       str = "您成功提取了" + count + "个" + mgb.getName() + ",目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()) + "。由于您没有雇佣童子，本次提取扣去费用绑定银" + user_bd_money + "两,普通银" + (100 - user_bd_money) + "两";
                     }
                   } else {
                     TempLogic.userAddMoney(ses.getRoleid(), -100, 6, 0, 0);
                     str = "您成功提取了" + count + "个" + mgb.getName() + ",目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()) + "。由于您没有雇佣童子，本次提取扣去费用100两";
                   }
                 } else {
                   TempLogic.userAddMoney(ses.getRoleid(), -100, 6, 0, 0);
                   str = "您成功提取了" + count + "个" + mgb.getName() + ",目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()) + "。由于您没有雇佣童子，本次提取扣去费用100两";
                 }
 
               }
               else
               {
                 str = "您成功提取了" + count + "个" + mgb.getName() + ",目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid());
               }
               RequestProcess.sendMsgBox(rps, str);
             }
           }
         }
       }
 
     }
 
     if (type == 5)
     {
       req.setP1(3);
       send_home_goods_pick(req, rps, ses);
       return 2;
     }
     if (type == 4)
     {
       req.setP1(4);
       send_home_goods_pick(req, rps, ses);
       return 3;
     }
 
     req.setP1(1);
     send_home_goods_pick(req, rps, ses);
     return 4;
   }
 
   public static int send_home_arming_detail_pick(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int armingid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1510);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1484);
 
     gpPack.setRtn_p1(2);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     Arming_Bean ab = ArmingLogic.getInnArmingBeanByID(armingid, ses.getRoleid());
 
     if (ab != null)
     {
       gpPack.setTitle(ab.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + ab.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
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
 
   public static int send_home_corteges(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag1 = true;
 
     gpPack.setPage_id(1480);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("存取仙宠");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
     gpPack.setPage_tab(1);
     gpPack.setPage_action(1);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int type = req.getP1();
 
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.pick_or_save_cortege(req, rps, ses);
 
     if (flag1) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_cortege(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int action = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1485);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("存取仙宠");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1480);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (action == 1)
     {
       if (InnLogic.updateCortegeState(id, 2, ses.getRoleid()) == 1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "留守仙宠成功!");
         ArrayList list = InnLogic.getPlayerCortege(ses.getRoleid(), 0, 0);
         if (list.size() == 0) {
           req.setP1(1);
           return 2;
         }
         req.setP1(1);
         req.setP2(0);
         send_home_corteges(req, rps, ses);
         return 1;
       }
 
       flag = false;
       RequestProcess.sendMsgBox(rps, "留守仙宠失败!");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_cortege_pick(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int action = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1486);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("存取仙宠");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1480);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (action == 1)
     {
       if (CortegeLogic.getPlayerFollowCortegeNum(ses.getRoleid()) > 9)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的随行仙宠已经有10人了,不能再招领仙宠了!");
       }
       else {
         if (InnLogic.updateCortegeState(id, 0, ses.getRoleid()) == 1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "招领仙宠成功");
           ArrayList list = InnLogic.getPlayerCortege(ses.getRoleid(), 2);
           if (list.size() == 0) {
             req.setP1(2);
             return 2;
           }
           req.setP1(2);
           req.setP2(0);
           send_home_corteges(req, rps, ses);
           return 1;
         }
 
         flag = false;
         RequestProcess.sendMsgBox(rps, "招领仙宠失败");
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_skill_house(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1487);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("修炼灵珠");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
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
 
     gpPack.list = RequestTab.send_home_skill_house(req, rps, ses);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_skill_sel_lvl(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1512);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("修炼灵珠");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1487);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
     if (hb == null)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "雇佣童子,从此可以享受免费寄存物品装备和仙宠待遇,还可以修炼灵珠哦亲.");
     }
     else
     {
       int t = HouseLogic.getUser_Skill_XL_Time(ses.getRoleid());
       if (t >= 0)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您正在修炼当中,不能重新设置修炼.本次修炼还需" + t + "分钟.");
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("请选择要修炼的灵珠:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("一级灵珠");
         gpibean.setAct_id(1514);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("二级灵珠");
         gpibean.setAct_id(1514);
         gpibean.setP1(2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("三级灵珠");
         gpibean.setAct_id(1514);
         gpibean.setP1(3);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("四级灵珠");
         gpibean.setAct_id(1514);
         gpibean.setP1(4);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("五级灵珠");
         gpibean.setAct_id(1514);
         gpibean.setP1(5);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_skill_sel_count(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int lvl = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1514);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("修炼灵珠");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1487);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existYaMen())
     {
       HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
       if (hb == null)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "雇佣童子,从此可以享受免费寄存物品装备和仙宠待遇,还可以修炼灵珠哦亲.");
       }
       else if ((lvl < 1) || (lvl > 5))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "请选择要修炼的灵珠");
       }
       else
       {
         int n_gold = 0;
         int n_time = 0;
         String book_name = "";
 
         switch (hb.getLevel())
         {
         case 1:
           n_time = 150;
           break;
         case 2:
           n_time = 120;
           break;
         case 3:
           n_time = 90;
           break;
         case 4:
           n_time = 60;
           break;
         case 5:
           n_time = 30;
         }
 
         switch (lvl)
         {
         case 1:
           n_gold = 20;
           book_name = "一级灵珠";
           break;
         case 2:
           n_gold = 30;
           book_name = "二级灵珠";
           break;
         case 3:
           n_gold = 40;
           book_name = "三级灵珠";
           break;
         case 4:
           n_gold = 50;
           book_name = "四级灵珠";
           break;
         case 5:
           n_gold = 60;
           book_name = "五级灵珠";
         }
 
         String time_str = "";
         if (n_time > 60) {
           time_str = n_time / 60 + "小时" + n_time % 60 + "分钟";
         }
         else
         {
           time_str = n_time + "分钟";
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("修炼" + book_name + "每个需要" + n_gold + "个金砖," + time_str);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("修炼数量:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(35);
         gpibean.setContent("1");
         gpibean.setP1(3);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("确定");
         gpibean.setAct_id(1515);
         gpibean.setP1(lvl);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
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
 
   public static int send_home_skill_do(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int lvl = req.getP1();
     int count = 0;
     if ((!req.getP_str1().equals(null)) && (!req.getP_str1().equals(""))) {
       count = Integer.parseInt(req.getP_str1());
     }
     boolean flag = true;
 
     gpPack.setPage_id(1515);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("修炼灵珠");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1514);
 
     gpPack.setRtn_p1(lvl);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existYaMen())
     {
       HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
       if (hb == null)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "雇佣童子,从此可以享受免费寄存物品装备和仙宠待遇,还可以修炼灵珠哦亲.");
       }
       else if ((lvl < 1) || (lvl > 5))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "请选择要修炼的灵珠");
       }
       else
       {
         int n_gold = 0;
         int n_time = 150;
 
         switch (hb.getLevel())
         {
         case 1:
           n_time = 150;
           break;
         case 2:
           n_time = 120;
           break;
         case 3:
           n_time = 90;
           break;
         case 4:
           n_time = 60;
           break;
         case 5:
           n_time = 30;
         }
 
         if (hb.getLevel() > 5) {
           hb.setLevel(5);
           n_time = 30;
         }
 
         switch (lvl)
         {
         case 1:
           n_gold = 20;
           break;
         case 2:
           n_gold = 30;
           break;
         case 3:
           n_gold = 40;
           break;
         case 4:
           n_gold = 50;
           break;
         case 5:
           n_gold = 60;
         }
 
         int all_n_time = n_time * count;
 
         if (count * n_gold > TempLogic.getUserGold(ses.getRoleid()))
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的金砖数量不足,无法设置修炼");
         }
         else if ((count < 1) || (count > 100))
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "修炼灵珠的数量不合法,请返回重新输入.");
         }
         else
         {
           int r = HouseLogic.do_skill_close_xl(ses.getRoleid(), lvl, count, n_gold, hb.getLevel(), all_n_time);
 
           if (r < 1)
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "您正在修炼当中,不能重新设置修炼.本次修炼还需" + -r + "分钟.");
           } else {
             if (r == 1)
             {
               flag = false;
               RequestProcess.sendMsgBox(rps, "您的" + hb.getName() + "已进入闭关状态,正在进行修炼,扣除您" + count * n_gold + "金砖,您还剩余" + TempLogic.getUserGold(ses.getRoleid()) + "金砖");
               return 2;
             }
             if (r == 9)
             {
               flag = false;
               RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
               return 2;
             }
           }
         }
       }
     }
     else {
       flag = false;
 
       RequestProcess.send_to_site(req, rps, ses, site);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_skill_help(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1513);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("闭关说明");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1487);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existYaMen())
     {
       HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
       if (hb == null)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, " 雇佣童子,从此可以享受免费寄存物品装备和仙宠待遇,还可以修炼灵珠哦亲.");
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("1.玩家可以通过在密室中闭关来产生灵珠,设置好需要修炼技能的级别和数量,修炼灵珠会消耗对应级别所需要的金砖和闭关时间.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("2.设置后即开始闭关修炼,所设定的修炼内容开始启动倒计时,待本次修炼所需时间完成则可获取本次修炼的灵珠.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("3.每本灵珠可增加对应级别的技能熟练度100.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("4.修炼得到的灵珠可以自己使用也可以出售盈利,修炼熟练度所产生的金砖消耗远低于实战中所需要消耗的药品支出,因此有很大获利可能为拥有房子的人带来盈利可能.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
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
 
   public static int send_home_ywt_house(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1488);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("修炼金丹");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
     gpPack.setPage_tab(1);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.send_home_ywt_house(req, rps, ses);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_home_ywt_sel_fj(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1516);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("修炼金丹");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1488);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existYaMen())
     {
       HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
       if (hb == null)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "雇佣童子,从此可以享受免费寄存物品装备和仙宠待遇,还可以修炼灵珠哦亲.");
       }
       else if (hb.getLevel() < 3)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您还没有雇佣童子");
       }
       else
       {
         int t = HouseLogic.getUser_ywt_XL_Time(ses.getRoleid());
         if (t >= 0)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您正在修炼当中,不能重新设置修炼.本次修炼还需" + t + "分钟.");
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("参战仙宠不可修炼，如需修炼，请先仙宠设置休息");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("请选择要修炼的仙宠:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           ArrayList<CortegeBean> list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
           if (list.size() > 0) {
             for (CortegeBean bean : list)
               if ((bean.getSort() < 5) && (bean.getPos() == 0))
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("(" + NPCLogic.getNpcSort(bean.getSort()).getName() + ")" + bean.getName());
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("    ");
                 gpibean.setIs_NewLine(2);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(66);
                 gpibean.setContent("选择");
                 gpibean.setAct_id(1518);
                 gpibean.setP1(bean.getId());
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
               }
           }
           else {
             flag = false;
             RequestProcess.sendMsgBox(rps, "你没有可修炼的仙宠");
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
 
   public static int send_home_ywt_help(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1517);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("演武厅说明");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1488);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existYaMen())
     {
       HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
       if (hb == null)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "雇佣童子,从此可以享受免费寄存物品装备和仙宠待遇,还可以修炼灵珠哦亲.");
       }
       else if (hb.getLevel() < 3)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您还没有雇佣童子");
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("1.玩家如将房屋建设至3级以后将可使用演武厅,并通过演武厅来生产仙宠金丹书,生产金丹书会消耗对应级别所需要的金砖和闭关时间.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("2.英才仙宠可修炼初级仙宠金丹,将才仙宠可修炼高级仙宠金丹.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("3.每炼制一颗金丹可使仙宠获得当前级别100次战斗标准经验值.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("4.得到的金丹书可以自己使用也可以出售盈利,修炼所产生的金砖消耗远低于实战中所需要消耗的药品支出,因此有很大获利空间为拥有房子的人带来盈利可能.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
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
 
   public static int send_home_ywt_sel_lvl(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int cid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1518);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("修炼金丹");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1516);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     if (site.existYaMen())
     {
       HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
 
       CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
 
       if (hb == null)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "雇佣童子,从此可以享受免费寄存物品装备和仙宠待遇,还可以修炼灵珠哦亲.");
       }
       else if (hb.getLevel() < 3)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的" + hb.getName() + "还不到金童级别,无法修炼,请升级您的" + hb.getName() + "哦~！");
       }
       else if ((cb == null) || (cb.getSort() > 4))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "请先选择修炼的等级");
       }
       else
       {
         int t = HouseLogic.getUser_ywt_XL_Time(ses.getRoleid());
         if (t >= 0)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您正在修炼当中,不能重新设置修炼.本次修炼还需" + t + "分钟.");
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("请选择要修炼的金丹:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           int ywt_lvl = hb.getLevel() - 2;
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(66);
           gpibean.setContent("初级仙宠金丹");
           gpibean.setAct_id(1519);
           gpibean.setP1(cid);
           gpibean.setP2(1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if ((ywt_lvl > 1) && (cb.getSort() < 4)) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(66);
             gpibean.setContent("高级仙宠金丹");
             gpibean.setAct_id(1519);
             gpibean.setP1(cid);
             gpibean.setP2(2);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           if ((ywt_lvl > 2) && (cb.getSort() < 4)) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(66);
             gpibean.setContent("特级仙宠金丹");
             gpibean.setAct_id(1519);
             gpibean.setP1(cid);
             gpibean.setP2(3);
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
 
   public static int send_home_ywt_sel_count(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int cid = req.getP1();
     int lvl = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1519);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("修炼金丹");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1488);
 
     gpPack.setRtn_p1(cid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     if (site.existYaMen())
     {
       HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
 
       CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
 
       if (hb == null)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, " 雇佣童子,从此可以享受免费寄存物品装备和仙宠待遇,还可以修炼灵.");
       }
       else if (hb.getLevel() < 3)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您还没有雇佣童子");
       }
       else if ((lvl < 1) || (lvl > 3))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "请选择要修炼的金丹");
       }
       else if ((cb == null) || (cb.getSort() > 4))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "请先选择修炼金丹的个数");
       }
       else
       {
         int n_gold = 0;
         int n_time = 0;
         String book_name = "";
         switch (hb.getLevel())
         {
         case 3:
           n_time = 60;
           break;
         case 4:
           n_time = 40;
           break;
         case 5:
           n_time = 20;
         }
 
         switch (lvl)
         {
         case 1:
           n_gold = 40;
           book_name = "初级仙宠金丹";
           break;
         case 2:
           n_gold = 50;
           book_name = "高级仙宠金丹";
           break;
         case 3:
           n_gold = 60;
           book_name = "特级仙宠金丹";
         }
 
         String time_str = "";
         if (n_time > 60) {
           time_str = n_time / 60 + "小时" + n_time % 60 + "分钟";
         }
         else {
           time_str = n_time + "分钟";
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("修炼" + book_name + "每个需要" + n_gold + "金砖," + time_str + ".");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("修炼数量:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(35);
         gpibean.setContent("1");
         gpibean.setP1(3);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("确定");
         gpibean.setAct_id(1520);
         gpibean.setP1(cid);
         gpibean.setP2(lvl);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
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
 
   public static int send_home_ywt_do(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int cid = req.getP1();
     int lvl = req.getP2();
     int count = 0;
     try {
       count = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
     boolean flag = true;
 
     gpPack.setPage_id(1520);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("修炼金丹");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1519);
 
     gpPack.setRtn_p1(cid);
     gpPack.setRtn_p2(lvl);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existYaMen())
     {
       HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
 
       CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
 
       if (hb == null)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, " 您只有在" + site.getName() + "雇佣童子之后才可以在这里拥有修炼功能,在家中可以免费寄存物品装备和仙宠,并且可以闭关修炼");
       }
       else if (hb.getLevel() < 3)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您还没有雇佣童子");
       }
       else if ((lvl < 1) || (lvl > 5))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "请选择要修炼的灵珠");
       }
       else if ((cb == null) || (cb.getSort() > 4))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "请先选择修炼仙宠");
       }
       else
       {
         int n_gold = 0;
         int n_time = 0;
 
         switch (hb.getLevel())
         {
         case 3:
           n_time = 60;
           break;
         case 4:
           n_time = 40;
           break;
         case 5:
           n_time = 20;
         }
 
         switch (lvl)
         {
         case 1:
           n_gold = 40;
           break;
         case 2:
           n_gold = 50;
           break;
         case 3:
           n_gold = 60;
         }
 
         int all_n_time = n_time * count;
 
         if (count * n_gold > TempLogic.getUserGold(ses.getRoleid()))
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的金砖数量不足,无法设置修炼");
         }
         else if ((count < 1) || (count > 100))
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "修炼金丹的数量不合法,请返回重新输入.");
         }
         else
         {
           int r = HouseLogic.do_ywt_close_xl(ses.getRoleid(), lvl, count, n_gold, hb.getLevel(), all_n_time, cb);
 
           if (r < 1)
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "您正在修炼当中,不能重新设置修炼.本次修炼还需" + -r + "分钟.");
           } else {
             if (r == 1)
             {
               flag = false;
               FluctuantCache.getInstance().terminateCacheObject("getPlayerAllCortege|" + ses.getRoleid());
               RequestProcess.sendMsgBox(rps, "您的仙宠开始修炼,扣除您" + count * n_gold + "金砖,您还剩余" + TempLogic.getUserGold(ses.getRoleid()) + "金砖");
               return 2;
             }
 
             flag = false;
             RequestProcess.sendMsgBox(rps, "您选择的修炼不合法");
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
 
   public static int send_home_txt(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1481);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("闭关说明");
 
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
     gpibean.setContent("童子：雇佣童子须1980金，童子可帮您修炼灵珠(每颗150分钟)!");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("道童：雇佣道童须2980金，道童可帮您加快修炼灵珠的效率！(每颗120分钟)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("金童：雇佣金童须3980金，金童可帮您提高修炼灵珠效率(每颗90分钟)，并可修炼金丹！ ");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("灵童：雇佣灵童须4980金，灵童可帮您大大提升修炼灵珠(每颗60分钟)和金丹的效率！");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("仙童：雇佣仙童须5980金，仙童可帮您把修炼灵珠(每本30分钟)和金丹的效率提升至最高！");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestHome
 * JD-Core Version:    0.6.2
 */