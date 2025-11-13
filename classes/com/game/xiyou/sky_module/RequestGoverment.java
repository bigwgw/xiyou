 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.City_Bean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.FightPowerBean;
 import com.game.xiyou.bean.HorseBean;
 import com.game.xiyou.bean.HouseBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.NpcSort;
 import com.game.xiyou.bean.Official_Bean;
 import com.game.xiyou.bean.PriPointTemp;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.UserInfo;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.db.InnDAO;
 import com.game.xiyou.db.YamenDAO;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.FightPowerLogic;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HorseLogic;
 import com.game.xiyou.logic.InnLogic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.PubLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.TitleLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.UserHeadInfo;
 import com.game.xiyou.logic.YamenLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.game.xiyou.sky_module.pack.Special_Other_User_Info;
 import java.math.BigDecimal;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestGoverment
 {
   public static int send_goverment(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int type = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1380);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("官府");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     if ((type == 1) && 
       (!site.existPub())) {
       RequestProcess.send_to_site(req, rps, ses, site);
       return 1;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(52);
     gpibean.setContent("县府");
     gpibean.setAct_id(1381);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(52);
     gpibean.setContent("招贤馆");
     gpibean.setAct_id(1102);
     gpibean.setP1(3);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(52);
     gpibean.setContent("技能学校");
     gpibean.setAct_id(1382);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(52);
     gpibean.setContent("离恨天");
     gpibean.setAct_id(1204);
     gpibean.setP2(19);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (SanGuoUtil.has_horse)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(52);
       gpibean.setContent("军马场");
       gpibean.setAct_id(4423);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("通缉榜");
     gpibean.setAct_id(1383);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_goverment_goverment_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1381);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("县府");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1380);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     Official_Bean ob = YamenLogic.getUserOfficial(ses.getRoleid());
 
     HouseBean hb = InnLogic.getUserHouse(ses.getRoleid());
 
     City_Bean cb = YamenLogic.getCity_Bean(site.getId());
 
     if (site.existYaMen())
     {
       if (cb != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("居住人口:" + cb.getCitizen() + "/" + cb.getLimit());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if ((ob == null) || (ob.getSite_id() != site.getId()))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(52);
         gpibean.setContent("登记身份");
         gpibean.setAct_id(1384);
         gpibean.setP1(9);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (hb == null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("购买房产");
         gpibean.setAct_id(1385);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else {
         if (hb.getLevel() == 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您现在是" + hb.getName() + ",升级到瓦房需要2980金砖!升级后家中每天免费恢复气血法力二次,密室升为二级,效率更高!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         if (hb.getLevel() == 2) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您现在是" + hb.getName() + ",升级到宅院需要3980金砖!升级后家中每天免费恢复气血法力三次,密室升为三级,效率更高!新增一级演武厅可以修炼仙宠心法,直接增加仙宠经验,达到快速升级!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         if (hb.getLevel() == 3) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您现在是" + hb.getName() + ",升级到庄院需要4980金砖!升级后家中每天免费恢复气血法力四次,密室升为四级,演武厅二级,效率更高!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         if (hb.getLevel() == 4) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您现在是" + hb.getName() + ",升级到府第需要5980金砖!升级后家中每天免费恢复气血法力五次,密室升为五级,演武厅三级,效率更高!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         if (hb.getLevel() == 5) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您现在的" + hb.getName() + "已经是最高级了");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("升级房产");
         gpibean.setAct_id(1386);
         gpibean.setP1(2);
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
 
   public static int send_goverment_goverment_dj(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int qr = req.getP1();
 
     int parent = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1384);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("县府");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1381);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     int r = 0;
     if (qr == 9)
     {
       if (User.getLvl(ses.getSid()) < 15)
       {
         r = -10;
       }
       else
       {
         r = YamenLogic.do_DengJi(ses.getRoleid(), site.getId(), parent, 0);
       }
     }
     else if (qr == 10)
     {
       if (User.getLvl(ses.getSid()) < 10)
       {
         r = -10;
       }
       else
       {
         r = YamenLogic.do_DengJi(ses.getRoleid(), site.getId(), parent, 1);
       }
     }
 
     if (site.existYaMen())
     {
       if (qr == 9)
       {
         switch (r)
         {
         case 1:
           flag = false;
           RequestProcess.sendMsgBox(rps, "您已成功定居于" + site.getName() + ",您可到居住地购买房产");
           return 2;
         case -3:
           flag = false;
           RequestProcess.sendMsgBox(rps, "您已在本地登记");
           break;
         case -6:
           flag = false;
           RequestProcess.sendMsgBox(rps, "您在原登记地拥有房产,不能在此地定居.");
           break;
         case -7:
           flag = false;
           String str = "您在其他城市有官职在身,如在本地定居则会辞去原官职并丧失功勋,请问您确定在本地定居吗？";
           RequestProcess.sendMsgBox_Sel(rps, str, "确定", 1384, 10, 0, 0, 0, 0);
           break;
         case -9:
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
           break;
         case -10:
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的等级不满15级,不能在此地定居");
           break;
         case -12:
           flag = false;
           RequestProcess.sendMsgBox(rps, "此地居民数量已到达上线,请选择其他城市定居");
         case -11:
         case -8:
         case -5:
         case -4:
         case -2:
         case -1:
         case 0:
         default:
           break;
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
 
   public static int send_goverment_house_buy(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int action = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1385);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("雇佣道童");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int ret = 1;
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (action == 1)
     {
       ret = InnLogic.buyHouse(ses.getRoleid(), site.getId());
       if (ret == -1) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您没有1980个金砖去雇佣道童！");
       }
       if (ret == -2) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您已经雇佣了一个道童");
       }
       if (ret == 0) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "恭喜您雇佣童子成功,扣除您1980金砖,您还剩余" + TempLogic.getUserGold(ses.getRoleid()) + "金砖!以后您可以享受免费寄存物品装备和仙宠待遇,还可以修炼灵珠");
       }
 
     }
 
     if (ret != 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("雇佣童子后可以让童子帮您修炼灵珠,直接增加技能熟练度,还能帮仙宠修炼金丹,直接增加仙宠经验,童子等级越高,能修炼的灵珠和金丹的等级越高哦~！");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("雇佣童子需1980金砖");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("确定雇佣");
       gpibean.setAct_id(1385);
       gpibean.setP1(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_goverment_house_upgrade(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int action = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1386);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("升级童子");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     int ret = 1;
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     String str = "";
     boolean show_wuji = true;
     HouseBean hb = new HouseBean();
 
     if (action == 1)
     {
       ret = InnLogic.upgradeHouse(ses.getRoleid(), site.getId());
       if (ret == -1) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您没有足够的金砖雇佣童子!");
       }
       if (ret == -2) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的童子已经升到顶级了!");
       }
       if (ret == 0) {
         hb = InnLogic.getUserHouse(ses.getRoleid());
         flag = false;
         RequestProcess.sendMsgBox(rps, "恭喜您雇佣" + hb.getName() + "成功!!扣除您" + InnDAO.getHousePrice(hb.getLevel()) + "金砖,您还剩余" + TempLogic.getUserGold(ses.getRoleid()) + "金砖");
 
         RequestProcess.send_Site_Npc_List(req, rps, ses, site);
       }
 
       return 1;
     }
 
     hb = InnLogic.getUserHouse(ses.getRoleid());
     if (hb.getLevel() == 1) {
       str = "您现在雇佣的是" + hb.getName() + ",您要交纳" + InnDAO.getHousePrice(hb.getLevel() + 1) + "金砖雇佣道童吗?";
     }
     if (hb.getLevel() == 2) {
       str = "您现在雇佣的是" + hb.getName() + ",您要交纳" + InnDAO.getHousePrice(hb.getLevel() + 1) + "金砖雇佣金童吗?";
     }
     if (hb.getLevel() == 3) {
       str = "您现在雇佣的是" + hb.getName() + ",您要交纳" + InnDAO.getHousePrice(hb.getLevel() + 1) + "金砖雇佣灵童吗?";
     }
     if (hb.getLevel() == 4) {
       str = "您现在雇佣的是" + hb.getName() + ",您要交纳" + InnDAO.getHousePrice(hb.getLevel() + 1) + "金砖雇佣仙童吗?";
     }
     if (hb.getLevel() == 5) {
       str = "您现在雇佣的是" + hb.getName() + ",已经是最高级了";
       show_wuji = false;
     }
     if (action == 2) {
       flag = false;
       if (show_wuji)
         RequestProcess.sendMsgBox_Sel(rps, str, "确定", 1386, 1, 0, 0, 0, 0);
       else {
         RequestProcess.sendMsgBox(rps, str);
       }
       return 1;
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_pub_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1202);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("招贤馆");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1380);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existPub())
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("招募仙宠");
       gpibean.setAct_id(1102);
       gpibean.setP1(3);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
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
 
   public static int send_pub_zm_fj_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
     int otype = req.getP2();
 
     int backtype = req.getP3();
     int pageid = req.getP4();
     boolean flag = true;
 
     gpPack.setPage_id(1102);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("招贤馆");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (backtype == 3)
       gpPack.setRtn_act_id(1100);
     else if (backtype == 1)
       gpPack.setRtn_act_id(1120);
     else {
       gpPack.setRtn_act_id(1380);
     }
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if ((type > 4) || (type < 1)) {
       type = 3;
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(52);
     gpibean.setContent("招募仙宠");
     gpibean.setAct_id(1200);
     gpibean.setP1(type);
     gpibean.setP2(backtype);
     gpibean.setP3(otype);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     switch (type)
     {
     case 4:
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("常人");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("英才");
       gpibean.setAct_id(1102);
       gpibean.setP1(3);
       gpibean.setP2(otype);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("将才");
       gpibean.setAct_id(1102);
       gpibean.setP1(2);
       gpibean.setP2(otype);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
       break;
     case 3:
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("常人");
       gpibean.setAct_id(1102);
       gpibean.setP1(4);
       gpibean.setP2(otype);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("英才");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("将才");
       gpibean.setAct_id(1102);
       gpibean.setP1(2);
       gpibean.setP2(otype);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
       break;
     case 2:
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("常人");
       gpibean.setAct_id(1102);
       gpibean.setP1(4);
       gpibean.setP2(otype);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("英才");
       gpibean.setAct_id(1102);
       gpibean.setP1(3);
       gpibean.setP2(otype);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("将才");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     switch (otype)
     {
     case 2:
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("成长");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(1);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("血");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("法");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(3);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("攻");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(4);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("速");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(5);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       break;
     case 3:
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("成长");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(1);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("血");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(2);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("法");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("攻");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(4);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("速");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(5);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       break;
     case 4:
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("成长");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(1);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("血");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(2);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("法");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(3);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("攻");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("速");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(5);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       break;
     case 5:
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("成长");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(1);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("血");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(2);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("法");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(3);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("攻");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(4);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("速");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       break;
     default:
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("成长");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("血");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(2);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("法");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(3);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("攻");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(4);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("速");
       gpibean.setAct_id(1102);
       gpibean.setP1(type);
       gpibean.setP2(5);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     ArrayList list = PubLogic.getZMFJList(type, otype);
     if (list.size() == 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "暂时没有此类仙宠在野");
     }
     else
     {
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
         gpibean.setType(52);
         gpibean.setContent("更多");
         gpibean.setAct_id(1102);
         gpibean.setP1(type);
         gpibean.setP2(otype);
         gpibean.setP3(backtype);
         gpibean.setP4(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       for (int i = pageid * 100; (i < 100 + pageid * 100) && (i < list.size()); i++)
       {
         NPCBean bean = (NPCBean)list.get(i);
         switch (otype)
         {
         case 2:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(1201);
           gpibean.setP1(bean.getNpcid());
           gpibean.setP2(1);
           gpibean.setP3(backtype);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + bean.getHp_ini_min() + "-" + bean.getHp_ini_max() + ")");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           break;
         case 3:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(1201);
           gpibean.setP1(bean.getNpcid());
           gpibean.setP2(1);
           gpibean.setP3(backtype);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + bean.getMp_ini_min() + "-" + bean.getMp_ini_max() + ")");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           break;
         case 4:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(1201);
           gpibean.setP1(bean.getNpcid());
           gpibean.setP2(1);
           gpibean.setP3(backtype);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + bean.getAp_ini_min() + "-" + bean.getAp_ini_max() + ")");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           break;
         case 5:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(1201);
           gpibean.setP1(bean.getNpcid());
           gpibean.setP2(1);
           gpibean.setP3(backtype);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + (int)(bean.getCzl_ini_min() * bean.getSp_ini_min()) + "-" + bean.getSp_ini_max() + ")");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
           break;
         default:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(1201);
           gpibean.setP1(bean.getNpcid());
           gpibean.setP2(1);
           gpibean.setP3(backtype);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + bean.getCzl_ini_min() + "-" + bean.getCzl_ini_max() + ")");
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
 
   public static int send_pub_zm(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
     int otype = req.getP3();
     int backtype = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1200);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("招贤馆");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1102);
 
     gpPack.setRtn_p1(type);
     gpPack.setRtn_p2(otype);
     gpPack.setRtn_p3(backtype);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb1 = Goods_Logic.getMyGoods(ses.getRoleid(), 68);
     MyGoodsBean mgb_bd = Goods_Logic.getMyGoods(ses.getRoleid(), 153);
     int jjl_c = 0;
     if (mgb1 != null) jjl_c = mgb1.getNum();
     if (mgb_bd != null) jjl_c += mgb_bd.getNum();
 
     if (jjl_c == 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("将军令(" + jjl_c + ")");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("购买");
       gpibean.setAct_id(1121);
       gpibean.setP1(68);
       gpibean.setP2(backtype);
       gpibean.setP4(type);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else if ((mgb_bd == null) || (mgb_bd.getNum() == 0)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("将军令(" + jjl_c + ")");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(52);
       gpibean.setContent("使用");
       gpibean.setAct_id(1387);
       gpibean.setP1(68);
       gpibean.setP2(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("将军令(" + jjl_c + ")");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(52);
       gpibean.setContent("使用");
       gpibean.setAct_id(1387);
       gpibean.setP1(153);
       gpibean.setP2(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("几率:100%几率英才");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     MyGoodsBean mgb2 = Goods_Logic.getMyGoods(ses.getRoleid(), 69);
     MyGoodsBean mgb2_bd = Goods_Logic.getMyGoods(ses.getRoleid(), 272);
 
     int djjl_c = 0;
     if (mgb2 != null) djjl_c = mgb2.getNum();
     if (mgb2_bd != null) djjl_c += mgb2_bd.getNum();
 
     if (djjl_c == 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("大将军令(" + djjl_c + ")");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("购买");
       gpibean.setAct_id(1121);
       gpibean.setP1(69);
       gpibean.setP2(backtype);
       gpibean.setP4(type);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else if ((mgb2_bd == null) || (mgb2_bd.getNum() == 0)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("大将军令(" + djjl_c + ")");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(52);
       gpibean.setContent("使用");
       gpibean.setAct_id(1387);
       gpibean.setP1(69);
       gpibean.setP2(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("大将军令(" + djjl_c + ")");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(52);
       gpibean.setContent("使用");
       gpibean.setAct_id(1387);
       gpibean.setP1(272);
       gpibean.setP2(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("几率:70%几率英才,30%几率将才");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_pub_fj_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int nid = req.getP1();
     int t = req.getP2();
     int backtype = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(1201);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("仙宠");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int type = 3;
 
     NPCBean nb = NPCLogic.getNpcInfo(nid);
     if ((nb != null) && (nb.getOpen_lvl() <= PubLogic.open_lvl))
     {
       type = nb.getSort() - 1;
 
       String npcImg = nb.getPic();
 
       if (npcImg.indexOf("npc/") > -1)
       {
         npcImg = npcImg.replaceAll("npc/", "n_");
         npcImg = npcImg.replaceAll(".jpg", ".sgp");
       }
       else
       {
         npcImg = "n_1.sgp";
       }
       gpPack.setImgPath(npcImg);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("仙宠:" + nb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String tx = "";
       switch (type)
       {
       case 1:
         tx = "帅才";
         break;
       case 2:
         tx = "金仙";
         break;
       case 3:
         tx = "散仙";
         break;
       case 4:
         tx = "仙宠";
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("头衔:" + tx);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("成长率:" + nb.getCzl_ini_min() + "-" + nb.getCzl_ini_max());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("气血初值:" + nb.getHp_ini_min() + "-" + nb.getHp_ini_max());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("慧根初值:" + nb.getMp_ini_min() + "-" + nb.getMp_ini_max());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("攻击初值:" + nb.getAp_ini_min() + "-" + nb.getAp_ini_max());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("速度初值:" + (int)(nb.getCzl_ini_min() * nb.getSp_ini_min()) + "-" + nb.getSp_ini_max());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(52);
       gpibean.setContent("生平");
       gpibean.setAct_id(1388);
       gpibean.setP1(nb.getNpcid());
       gpibean.setP2(t);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(52);
       gpibean.setContent("数据说明");
       gpibean.setAct_id(1389);
       gpibean.setP1(nb.getNpcid());
       gpibean.setP2(t);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起,没有此仙宠");
     }
     if (t == 1)
     {
       gpPack.setRtn_act_id(1102);
       gpPack.setRtn_p1(type);
       gpPack.setRtn_p3(backtype);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_pub_zm_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int backtype = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1387);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("招贤馆");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1200);
 
     gpPack.setRtn_p1(3);
     gpPack.setRtn_p2(backtype);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int r = -5;
     if (r > 0)
     {
       CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), r);
 
       String tx = "";
       switch (cb.getSort() - 1)
       {
       case 1:
         tx = "帅才";
         break;
       case 2:
         tx = "将才";
         break;
       case 3:
         tx = "英才";
         break;
       case 4:
         tx = "常人";
       }
 
       if (cb != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("成功招募(" + tx + ")仙宠:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(cb.getName());
         gpibean.setAct_id(1009);
         gpibean.setP1(cb.getId());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         if (cb.getState() != 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("由于随行仙宠数量已满,仙宠已留守在馆驿.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "成功招募仙宠");
       }
     }
     else if (r == -1)
     {
       String str_g = "将军令";
       if (gid == 69)
       {
         str_g = "大将军令";
       }
 
       if (gid == 70)
       {
         str_g = "虎符";
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您没有" + str_g + ",无法雇佣仙宠.您可以在【功能】的【商城】中购买");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (r == -5)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "系统错误");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_pub_fj_sp(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int nid = req.getP1();
     int t = req.getP2();
     int backtype = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(1388);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("生平");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1201);
 
     gpPack.setRtn_p1(nid);
     gpPack.setRtn_p2(t);
     gpPack.setRtn_p3(backtype);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     NPCBean nb = NPCLogic.getNpcInfo(nid);
     if ((nb != null) && (nb.getOpen_lvl() <= PubLogic.open_lvl))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + nb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String npcImg = nb.getPic();
 
       if (npcImg.indexOf("npc/") > -1)
       {
         npcImg = npcImg.replaceAll("npc/", "n_");
         npcImg = npcImg.replaceAll(".jpg", ".sgp");
       }
       else
       {
         npcImg = "n_1.sgp";
       }
       gpPack.setImgPath(npcImg);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("介绍:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("   " + nb.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起,没有此仙宠.");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_pub_fj_help(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int nid = req.getP1();
 
     int t = req.getP2();
     int backtype = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(1389);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("数据说明");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1201);
 
     gpPack.setRtn_p1(nid);
     gpPack.setRtn_p2(t);
     gpPack.setRtn_p3(backtype);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("前一个页面给出了此仙宠各项数据的最差到最优数据的范围,玩家每次使用将军令培养会得到此范围内的一个随机数据.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("成长率:此数据为仙宠最重要参数,成长率越高,仙宠每次升级各项数值提升越多.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("气血:气血初值越高,以后每次升级和增加体质点时得到的气血值越多.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("法力:法力初值越高,以后每次升级和增加慧根点时得到的法力值越多.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("攻击:攻击初值越高,以后每次升级和增加力量点数时得到的攻击力提升越多.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("速度:速度初值越高基础越好,而速度的成长主要受成长率影响,成长率越高,每次增加1点敏捷得到的速度越多.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_pub_jm_fj_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
 
     int otype = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1390);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1202);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existPub())
     {
       if ((type > 4) || (type < 1)) type = 3;
 
       switch (type)
       {
       case 4:
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("常人在野武将名单");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
         break;
       case 3:
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("英才在野武将名单");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
         break;
       case 2:
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("将才在野武将名单");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
         break;
       case 1:
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("帅才在野武将名单");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       switch (otype)
       {
       case 2:
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("成长");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("血");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("法");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(3);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("攻");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(4);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("速");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(5);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         break;
       case 3:
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("成长");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("血");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(2);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("法");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("攻");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(4);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("速");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(5);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
         break;
       case 4:
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("成长");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("血");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(2);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("法");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(3);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("攻");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("速");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(5);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
         break;
       case 5:
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("成长");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("血");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(2);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("法");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(3);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("攻");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(4);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("速");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         break;
       default:
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("成长");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("血");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(2);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("法");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(3);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("攻");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(4);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(50);
         gpibean.setContent("速");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(5);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       ArrayList list = PubLogic.getZMFJList(type, otype);
 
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
         gpibean.setType(50);
         gpibean.setContent("更多");
         gpibean.setAct_id(1390);
         gpibean.setP1(type);
         gpibean.setP2(otype);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       int pAGE_COUNT = 100;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() == 0)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "暂时没有此类仙宠在野");
       }
       else
       {
         int i = start;
         do {
           NPCBean bean = (NPCBean)list.get(i);
 
           switch (otype)
           {
           case 2:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(1201);
             gpibean.setP1(bean.getNpcid());
             gpibean.setP2(2);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(" + bean.getHp_ini_min() + "-" + bean.getHp_ini_max() + ")");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
             break;
           case 3:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(1201);
             gpibean.setP1(bean.getNpcid());
             gpibean.setP2(2);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(" + bean.getMp_ini_min() + "-" + bean.getMp_ini_max() + ")");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             break;
           case 4:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(1201);
             gpibean.setP1(bean.getNpcid());
             gpibean.setP2(2);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(" + bean.getAp_ini_min() + "-" + bean.getAp_ini_max() + ")");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
             break;
           case 5:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(1201);
             gpibean.setP1(bean.getNpcid());
             gpibean.setP2(2);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(" + (int)(bean.getCzl_ini_min() * bean.getSp_ini_min()) + "-" + bean.getSp_ini_max() + ")");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
             break;
           default:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(1201);
             gpibean.setP1(bean.getNpcid());
             gpibean.setP2(2);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(" + bean.getCzl_ini_min() + "-" + bean.getCzl_ini_max() + ")");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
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
 
   public static int send_tongji_site_user(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1383);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("通缉榜");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1380);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     ArrayList list = SiteLogic.getSiteUser(ses.getRoleid(), 0, 1000);
     boolean f = false;
     ArrayList tongji_list = SanGuoLogic.getTongJiList(0, 60);
     ArrayList tongji_list_1 = new ArrayList();
     if (tongji_list.size() > 0) {
       for (UserInfo userInfo : tongji_list) {
         f = false;
         for (int i = 0; i < list.size(); i++) {
           String[] info = (String[])list.get(i);
           if (info[0].equals(String.valueOf(userInfo.getId()))) {
             f = true;
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(userInfo.getName());
             gpibean.setAct_id(780);
             gpibean.setP1(userInfo.getId());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(" " + userInfo.getGrade() + "级");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             if (userInfo.getId() == ses.getRoleid()) break;
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(52);
             gpibean.setContent("追杀");
             gpibean.setAct_id(1413);
             gpibean.setP1(userInfo.getId());
             gpibean.setP2(1);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             break;
           }
         }
         if (!f) {
           tongji_list_1.add(userInfo);
         }
       }
       for (UserInfo userInfo : tongji_list_1) {
         SiteBean bean = SiteLogic.getUserWhere(userInfo.getId());
         if (bean != null) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(userInfo.getName());
           gpibean.setAct_id(780);
           gpibean.setP1(userInfo.getId());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + bean.getName() + ")");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
       }
 
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("没有可通缉的对象");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_goverment_delete_parent(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int puid = req.getP1();
     int qr = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1039);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("县府");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(780);
 
     gpPack.setRtn_p1(puid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Official_Bean ob = YamenLogic.getUserOfficial(ses.getRoleid());
     if ((ob != null) && (ob.getParent() == puid))
     {
       UserRole ur = TempLogic.getUserRoleBuf(ob.getParent());
 
       if (qr == 9)
       {
         int r = YamenLogic.del_parent(ses.getRoleid(), puid, User.getRoleName(ses.getSid()));
 
         if (r == 1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您成功投诉并与" + ur.getName() + "解除了引荐关系");
           req.setP1(puid);
           return 2;
         }
 
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
       }
       else
       {
         String str = "您是否要投诉" + ur.getName() + "没有尽到对您的辅导责任,并与其解除引荐关系?";
         flag = false;
         RequestProcess.sendMsgBox_Sel(rps, str, "投诉", 1039, puid, 9, 0, 0, 0);
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您现在没有引荐人");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_goverment_goverment_ddj(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int qr = req.getP2();
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     int r = 0;
 
     if (User.getLvl(ses.getSid()) < 15)
     {
       r = -10;
     }
     else
     {
       r = YamenLogic.do_D_DengJi(ses.getRoleid(), id, qr);
       if (r > 0) UserHeadInfo.cleearInfo(ses.getRoleid());
 
     }
 
     if (r > 0)
     {
       RequestProcess.sendMsgBox(rps, "您已成功定居于" + SiteLogic.getSiteInfo(r).getName() + ",您可到居住地购买房产");
     }
 
     return 1;
   }
 
   public static int send_goverment_goverment_ddj_cancel(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(712);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("县府");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     if (id > 0) YamenDAO.delDJYJ(id);
 
     RequestProcess.sendMsgBox(rps, "您已取消了定居邀请");
     UserHeadInfo.cleearInfo(ses.getRoleid());
     flag = false;
     RequestProcess.send_to_site(req, rps, ses, site);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int jinxianguan(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     int type = req.getP1();
 
     gpPack.setPage_id(5517);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("金仙馆");
 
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
     if ((type < 1) || (type > 2)) {
       type = 1;
     }
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.jinxianguan_tab(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int jinxianguan_cortege_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     Special_Other_User_Info pack = new Special_Other_User_Info();
     int id = req.getP1();
     int backtype = req.getP4();
 
     boolean flag = true;
 
     boolean show_mes = false;
 
     NPCBean npc = NPCLogic.getJinXianGuanNpcInfo(id);
     if (npc == null) {
       SiteBean site = User.getUserCurSite(req.getSid());
       RequestProcess.send_to_site(req, rps, ses, site);
       return 1;
     }
 
     pack = new Special_Other_User_Info();
     pack.setIscortege(1);
     pack.setModeid(npc.getResourceid());
     pack.setPage("仙宠信息");
     pack.setRoleid(npc.getNpcid());
     pack.setName(npc.getName());
     pack.setLvl(npc.getLvl());
     pack.setRoletype(npc.getRoletype());
     pack.setTitle(NPCLogic.getNpcSort(npc.getSort()).getName());
     pack.setHeader(npc.getHeader());
     pack.setOnline(9);
     pack.setHp(npc.getHp_p());
     pack.setMp(npc.getMp_p());
     pack.setAp(npc.getAp_p());
     pack.setSp(npc.getSp_p());
     pack.setRtn_act(5517);
     if ((backtype == 1) || (backtype == 2)) {
       pack.setRtn_act(0);
     }
     pack.setStyle(2);
     pack.setWood(npc.getWood());
     if (npc.getSort() == 4) {
       pack.setR(250);
       pack.setG(0);
       pack.setB(0);
     } else if (npc.getSort() == 5) {
       pack.setR(180);
       pack.setG(180);
       pack.setB(180);
     } else if (npc.getSort() == 3) {
       pack.setR(250);
       pack.setG(180);
       pack.setB(0);
     }
     ReqListBean content = new ReqListBean();
     ArrayList actionlist = new ArrayList();
     ArrayList conlist = new ArrayList();
 
     content = new ReqListBean();
     content.setType(0);
     content.setContent("成长属性");
     conlist.add(content);
 
     content = new ReqListBean();
     content.setType(0);
     content.setContent("成长率:" + npc.getCzl_ini_min() + " - " + npc.getCzl_ini_max());
     conlist.add(content);
 
     content = new ReqListBean();
     content.setType(0);
     content.setContent("气血:" + npc.getHp_ini_min() + " - " + npc.getHp_ini_max());
     conlist.add(content);
 
     content = new ReqListBean();
     content.setType(0);
     content.setContent("法力:" + npc.getMp_ini_min() + " - " + npc.getMp_ini_max());
     conlist.add(content);
 
     content = new ReqListBean();
     content.setType(0);
     content.setContent("力量:" + npc.getAp_ini_min() + " - " + npc.getAp_ini_max());
     conlist.add(content);
 
     content = new ReqListBean();
     content.setType(0);
     content.setContent("敏捷:" + npc.getSp_ini_min() + " - " + npc.getSp_ini_max());
     conlist.add(content);
 
     String woodName = "无";
     int wood = npc.getWood();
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
 
     content = new ReqListBean();
     content.setType(0);
     content.setContent("五行:" + woodName);
     conlist.add(content);
 
     pack.setConlist(conlist);
     ReqListBean action = new ReqListBean();
 
     int talentid = 0;
     int header = 0;
 
     int[] aa = get_jinxianguan_cortege_info(id);
 
     if ((npc.getSort() == 3) && 
       (aa != null) && (aa[0] != 0) && (aa[1] != 0)) {
       action = new ReqListBean();
       action.setName("变身天赋");
       action.setAct_id(5519);
       action.setP1(aa[1]);
       action.setP2(aa[0]);
       action.setP3(npc.getNpcid());
       action.setP4(backtype);
       actionlist.add(action);
     }
 
     action = new ReqListBean();
     action.setName("仙宠介绍");
     action.setAct_id(5520);
     action.setP1(npc.getNpcid());
     action.setP3(backtype);
     actionlist.add(action);
 
     action = new ReqListBean();
     action.setName("模拟加点");
     action.setAct_id(5521);
     action.setP2(npc.getNpcid());
     action.setP3(backtype);
     actionlist.add(action);
 
     pack.setActionlist(actionlist);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(780), pack);
     }
     return 1;
   }
 
   public static int jinxianguan_cortege_talent(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int header = req.getP1();
     int talentid = req.getP2();
     int id = req.getP3();
     int backtype = req.getP4();
     boolean flag = true;
 
     gpPack.setPage_id(1387);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("仙宠天赋");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(5518);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(backtype);
     gpPack.setRtn_p5(0);
 
     if (backtype == 2) {
       gpPack.setRtn_act_id(0);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(80);
     gpibean.setContent(110000 + header);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (talentid == 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("天赋：偷袭");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("偷袭：忽视目标一定比例的躲避率、防御力和物理抗性。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("八戒几乎从来不正面迎敌而是埋伏偷袭，趁敌人没有防范的时候突然出手，而且其力猛耙沉，很容易一招致命，其天赋就是可以忽略敌人的一些防御能力。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else if (talentid == 2) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("天赋：伤害");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("伤害：增加物理攻击造成的伤害度，对方抗物理越低时越明显。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("偷袈裟的黑熊精虽然几乎不会什么法术，但却是西游记里少数仅凭功夫能和悟空缠斗的妖怪之一，伤害天赋就是使其直接打击伤害力得以强化。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else if (talentid == 3) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("天赋：残废");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("残废：使目标被攻击后进入残废状态，3回合内物理伤害大幅降低。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("黄风怪直接打斗实力并不强但善用黄风伤敌，孙悟空也被黄风怪吹至盲眼无法发挥正常的战斗力，而黄风怪的残废天赋就是使敌人无法正常发挥自己的物理攻击伤害。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else if (talentid == 4) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("天赋：法连");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("法连：法术攻击时有几率出现二次攻击，也会消耗双倍精力。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("小白龙因受天罚束缚住了其原本的强大法力，但是在其获得八部天龙的封号后神力解放，其天赋为使用法力攻击时有几率触发法术连击效果，但需要有足够的法力支持，法力不足的时候第二次法术会未中。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else if (talentid == 5) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("天赋：护体");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("护体：将受到气血伤害的一定比例转化为法力损失，以提高生存能力。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("沙僧并不擅长战斗在第一线，但其多数可以躲过妖怪的攻击再想办法解救同伴，生存能力是沙僧的特长，其天赋可以使用法力分担一部分受到的伤害提高生存几率，再反击或者救援同伴。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else if (talentid == 6) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("天赋：伤害转移");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("伤害转移：受到的伤害一定比例转移给随机目标。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("白骨精并不以攻击性法术见长，看到的往往是她的替身，因此很难对白骨精发起致命打击，其天赋为其受到伤害的一部分会随机转移到战场上的随机目标，敌我都有可能。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int jinxianguan_cortege_desc(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int backtype = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(1387);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("仙宠介绍");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(5518);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(backtype);
     gpPack.setRtn_p5(0);
 
     if (backtype == 2) {
       gpPack.setRtn_act_id(0);
     }
 
     NPCBean npc = NPCLogic.getNpcInfo(id);
 
     if (npc != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       gpibean.setContent(110000 + npc.getHeader());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(npc.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int jinxianguan_cortege_moni(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int act = req.getP1();
     int id = req.getP2();
     int type = req.getP5();
     int point = req.getP4();
 
     int backtype = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(1353);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("模拟加点");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(5518);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(backtype);
     gpPack.setRtn_p5(0);
 
     if (backtype == 2) {
       gpPack.setRtn_act_id(0);
     }
 
     NPCBean npc = NPCLogic.getJinXianGuanNpcInfo(id);
     if (act == 0) {
       CortegeLogic.pridictCortegeAttPoint(ses.getSid(), "clear", 0, npc, 0);
       CortegeLogic.pridictCortegeAttPoint(ses.getSid(), "init", 0, npc, 0);
     } else if (act == 3) {
       CortegeLogic.pridictCortegeAttPoint(ses.getSid(), "clear", 0, npc, 0);
       CortegeLogic.pridictCortegeAttPoint(ses.getSid(), "doinit", 0, npc, 0);
     }
     else if (act == 4) {
       CortegeLogic.pridictCortegeAttPoint(ses.getSid(), "add", type, npc, point);
     } else if (act == 2) {
       CortegeLogic.pridictCortegeAttPoint(ses.getSid(), "desc", type, npc, point);
     } else if (act == 1) {
       CortegeLogic.pridictCortegeAttPoint(ses.getSid(), "add", type, npc, point);
     }
     PriPointTemp temp = null;
     temp = (PriPointTemp)ses.getAttribute("cortegepripointtemp");
 
     int ap_p = temp.getAp_p();
     int hp_p = temp.getHp_p();
     int mp_p = temp.getMp_p();
     int sp_p = temp.getSp_p();
     int sparepoint = temp.getLeftP();
     int lvl = 0;
     lvl = npc.getLvl() + temp.getChangeLvlP();
     float curCzl = npc.getCzl() + temp.getChange_czl();
     BigDecimal b = new BigDecimal(curCzl);
     float czl = b.setScale(2, 4).floatValue();
     if (npc != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("副将:" + npc.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("重置");
       gpibean.setAct_id(5521);
       gpibean.setP1(3);
       gpibean.setP2(id);
       gpibean.setP3(backtype);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(lvl + "级" + com.game.xiyou.Constant.roleyname[npc.getRoletype()]);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("加5");
       gpibean.setAct_id(5521);
       gpibean.setP1(1);
       gpibean.setP2(id);
       gpibean.setP3(backtype);
       gpibean.setP5(5);
       gpibean.setP4(5);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("减5");
       gpibean.setAct_id(5521);
       gpibean.setP1(2);
       gpibean.setP2(id);
       gpibean.setP3(backtype);
       gpibean.setP5(5);
       gpibean.setP4(5);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("目前剩余点数:" + sparepoint);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("成长:" + czl);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("最优");
       gpibean.setAct_id(5521);
       gpibean.setP1(1);
       gpibean.setP2(id);
       gpibean.setP3(backtype);
       gpibean.setP5(6);
       gpibean.setP4(12);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("+真");
       gpibean.setAct_id(5521);
       gpibean.setP1(1);
       gpibean.setP2(id);
       gpibean.setP3(backtype);
       gpibean.setP5(6);
       gpibean.setP4(11);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("气血:" + Formulary.calcNpcMaxHp(npc.getNpcid(), lvl, hp_p, czl, npc.getHp_ini_min()) + " - " + Formulary.calcNpcMaxHp(npc.getNpcid(), lvl, hp_p, czl, npc.getHp_ini_max()) + "防御:" + Formulary.calcNpcDf(hp_p, lvl));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("体质点:" + hp_p);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("加10");
       gpibean.setAct_id(5521);
       gpibean.setP1(1);
       gpibean.setP2(id);
       gpibean.setP3(backtype);
       gpibean.setP5(1);
       gpibean.setP4(10);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("减10");
       gpibean.setAct_id(5521);
       gpibean.setP1(2);
       gpibean.setP2(id);
       gpibean.setP3(backtype);
       gpibean.setP5(1);
       gpibean.setP4(10);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("法力:" + Formulary.calcNpcMaxMp(lvl, mp_p, czl, npc.getMp_ini_min()) + " - " + Formulary.calcNpcMaxMp(lvl, mp_p, czl, npc.getMp_ini_max()));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("慧根点:" + mp_p);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("加10");
       gpibean.setAct_id(5521);
       gpibean.setP1(1);
       gpibean.setP2(id);
       gpibean.setP3(backtype);
       gpibean.setP5(2);
       gpibean.setP4(10);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("减10");
       gpibean.setAct_id(5521);
       gpibean.setP1(2);
       gpibean.setP2(id);
       gpibean.setP3(backtype);
       gpibean.setP5(2);
       gpibean.setP4(10);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("攻击:" + Formulary.calcNpcMaxAp(npc.getNpcid(), lvl, ap_p, czl, npc.getAp_ini_min()) + " - " + Formulary.calcNpcMaxAp(npc.getNpcid(), lvl, ap_p, czl, npc.getAp_ini_max()));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("力量点:" + ap_p);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("加10");
       gpibean.setAct_id(5521);
       gpibean.setP1(1);
       gpibean.setP2(id);
       gpibean.setP3(backtype);
       gpibean.setP5(3);
       gpibean.setP4(10);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("减10");
       gpibean.setAct_id(5521);
       gpibean.setP1(2);
       gpibean.setP2(id);
       gpibean.setP3(backtype);
       gpibean.setP5(3);
       gpibean.setP4(10);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("速度:" + Formulary.calcNpcMaxSp1(npc.getNpcid(), czl, sp_p, npc.getSp_ini_min()) + " - " + Formulary.calcNpcMaxSp1(npc.getNpcid(), czl, sp_p, npc.getSp_ini_max()));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("敏捷点:" + sp_p);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("加10");
       gpibean.setAct_id(5521);
       gpibean.setP1(1);
       gpibean.setP2(id);
       gpibean.setP3(backtype);
       gpibean.setP5(4);
       gpibean.setP4(10);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("减10");
       gpibean.setAct_id(5521);
       gpibean.setP1(2);
       gpibean.setP2(id);
       gpibean.setP3(backtype);
       gpibean.setP5(4);
       gpibean.setP4(10);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "此副将不存在");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int[] get_jinxianguan_cortege_info(int id)
   {
     int[] aa = new int[2];
 
     int talentid = 0;
     int header = 0;
     if ((id == 364) || (id == 365) || (id == 851)) {
       talentid = 1;
       header = 72;
     } else if ((id == 640) || (id == 649) || (id == 836)) {
       talentid = 4;
       header = 125;
     } else if ((id == 642) || (id == 650) || (id == 837)) {
       talentid = 6;
       header = 201;
     } else if ((id == 639) || (id == 648) || (id == 838)) {
       talentid = 3;
       header = 126;
     } else if ((id == 638) || (id == 647) || (id == 839)) {
       talentid = 2;
       header = 152;
     } else if ((id == 366) || (id == 367) || (id == 850)) {
       talentid = 5;
       header = 73;
     }
     aa[0] = talentid;
     aa[1] = header;
 
     return aa;
   }
 
   public static int send_FightPower_Page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if (!SanGuoUtil.can_fightpower) {
       RequestProcess.sendMsgBox(rps, "不好意思，战力挑战目前还没开放！");
       return -1;
     }
     if (User.getLvl(ses.getSid()) > 80) {
       RequestProcess.sendMsgBox(rps, "此活动只对80级以下的玩家开放");
       return -1;
     }
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(6087);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("战力挑战");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = FightPowerLogic.getRndPowerFightUser(ses.getSid());
 
     if ((list != null) && (list.size() > 0)) {
       for (FightPowerBean bean : list)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getRoleName());
         gpibean.setAct_id(780);
         gpibean.setP1(bean.getRoleId());
         gpibean.setP2(6087);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getLvl());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         int roleType = bean.getRoleType();
         String strRoleType = "";
         if (bean.getSex() == 1)
           strRoleType = "男";
         else {
           strRoleType = "女";
         }
         if (User.getTransformTimes(roleType) > 0) {
           strRoleType = "转";
         }
 
         switch (roleType % 10) {
         case 1:
           strRoleType = strRoleType + "佛";
           break;
         case 2:
           strRoleType = strRoleType + "仙";
           break;
         default:
           strRoleType = strRoleType + "妖";
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(strRoleType);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("战力:" + bean.getPower());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("获胜奖励:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(16);
         gpibean.setContent(bean.getWinExp() + "经验");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         if (bean.getFightResult() == 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("挑战");
           gpibean.setAct_id(6088);
           gpibean.setP1(bean.getRoleId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else if (bean.getFightResult() == 1) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("挑战成功");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("已挑战");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("没有可以挑战的对象！");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("战力排行");
     gpibean.setAct_id(1192);
     gpibean.setP1(6);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_FightPower_GL_Page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if (!SanGuoUtil.can_fightpower) {
       RequestProcess.sendMsgBox(rps, "不好意思，战力挑战目前还没开放！");
       return -1;
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(6089);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("战力挑战");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("我的战力：" + ses.getUserRole().getPower());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("按照此攻略进行，即可显著提高战斗力");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.购买vip(可以无视级别率领20级将，大幅提升战斗力)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("购买vip");
     gpibean.setAct_id(6209);
     gpibean.setP1(1000);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.使用灵珠(可以立即提升技能水平，提高战斗力)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("购买灵珠");
     gpibean.setAct_id(1120);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("3.使用仙宠金丹(可以让仙宠快速升级，提高战斗力)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("购买金丹");
     gpibean.setAct_id(1120);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("4.雇佣仙宠(借助仙宠战斗，大幅提高战斗力)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("雇佣仙宠");
     gpibean.setAct_id(4480);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("5.购买神秘套装(性能远胜普通装备，大幅提高战斗力)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("购买神秘套装");
     gpibean.setAct_id(5522);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("6.购买vip3(可以无视级别率领30级仙宠，大幅提升战斗力)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("购买vip3");
     gpibean.setAct_id(6209);
     gpibean.setP1(1000);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("7.购买金仙(西游中最强大的仙宠，战斗力培养潜力无限)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("购买收妖葫");
     gpibean.setAct_id(1120);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_User_FightPower_Info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if (!SanGuoUtil.can_fightpower) {
       RequestProcess.sendMsgBox(rps, "战力挑战暂未开启,敬请期待");
       return -1;
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(6090);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("战力信息");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1192);
 
     gpPack.setRtn_p1(6);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int roleId = req.getP1();
     int index = req.getP2();
 
     if ((roleId < 0) || (index < 0)) {
       RequestProcess.sendMsgBox(rps, "不好意思，操作有误，请重新尝试！");
       return -1;
     }
 
     ArrayList list = TitleLogic.getUserRateList(6);
     if ((list != null) && (list.size() > 0)) {
       UserRole bean = (UserRole)list.get(index);
       if ((bean != null) && (bean.getId() == roleId))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("角色：");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setAct_id(780);
         gpibean.setP1(bean.getId());
         gpibean.setP2(1192);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("战斗力：" + bean.getPower());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("主将等级：" + bean.getLvl() * 100);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         int power = 0;
         HorseBean hourse = HorseLogic.getMyRideHorse(roleId);
         if (hourse != null) {
           power += hourse.getLvl();
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("坐骑等级：" + power * 100);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         power = 0;
         ArrayList fightCorteges = CortegeLogic.getPlayerFightCortege(roleId);
         for (CortegeBean cortegeBean : fightCorteges)
         {
           power += cortegeBean.getLvl();
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("仙宠综合等级：" + power * 100);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         power = 0;
         ArrayList skills = SkillLogic.getRoleSkill(roleId, 0, 5);
         for (UserSkill userSkill : skills)
         {
           power += userSkill.getUseCount();
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("主将技能熟练度：" + power);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else {
         RequestProcess.sendMsgBox(rps, "操作有误，请重新尝试！");
         return -1;
       }
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestGoverment
 * JD-Core Version:    0.6.2
 */