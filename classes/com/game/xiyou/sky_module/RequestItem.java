 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.HDUtil;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.LibaoBean;
 import com.game.xiyou.bean.LushuBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.NpcSort;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.SiteNPC;
 import com.game.xiyou.bean.SmlBean;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.UserInfo;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.bean.User_Arming_Profile_Bean;
 import com.game.xiyou.bean.User_gold_volume;
import com.game.xiyou.bean.VipRoleGetCortege;
import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.db.CortegeDAO;
 import com.game.xiyou.db.GoodsDAO;
 import com.game.xiyou.db.HDDAO;
 import com.game.xiyou.db.MateDAO;
import com.game.xiyou.db.RoleDAO;
import com.game.xiyou.db.TitleDAO;
import com.game.xiyou.db.VipDAO;
import com.game.xiyou.fight.FightSessionManager;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.BdSilverLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HDLogic;
 import com.game.xiyou.logic.HouseLogic;
 import com.game.xiyou.logic.LockLogic;
 import com.game.xiyou.logic.MarryLogic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.PayYHJ_Logic;
 import com.game.xiyou.logic.PubLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SchoolLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.TitleLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_TAB;
 import com.game.xiyou.mtk.db.MTK_DAO;
 import com.game.xiyou.mtk.logic.MTK_Logic;
import com.game.xiyou.pay.PayDAO;
import com.game.xiyou.pay.PayUtil;
import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.game.xiyou.sky_module.pack.User_Arming_Pack;
 import com.mag8.cache.engine.FluctuantCache;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Date;
 import java.util.HashMap;
 import java.util.Random;
 
 public class RequestItem
 {
   private static Random rnd = new Random();
   public static String[] present465 = { "", "金疮药[绑]300", "回春汤[绑]300", "祭坛", "30张1000银两代金券", "九转回魂汤10个", "强体丹10个", "收仙金葫1个", "七十二变1个" };
   public static String[] present464 = { "", "金疮药[绑]200", "回春汤[绑]200", "祭坛", "20张1000银两代金券", "千年保心丹10个", "强体丹5个", "收妖银葫2个", "七十二变1个" };
   public static String[] present463 = { "", "金疮药[绑]100", "回春汤[绑]100", "祭坛", "10张1000银两代金券", "通天理气丹10个", "强体丹3个", "收妖银葫1个", "七十二变1个" };
 
   private static int[][] change_header = { { 501, 502, 503, 504, 505, 506, 507, 508, 509, 510, 511, 512, 513, 514, 515,516,517,518,519,520,521 }, { 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115,116,117,118,119,120 } };
 
   public static int send_item_use_goods_jjl(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int type = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1072);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(gid);
     gpPack.setRtn_p2(type);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if ((type > 3) || (type < 1)) {
       RequestProcess.sendMsgBox(rps, "您的ID已经加入系统黑名单之中，请您正常游戏。");
       return 1;
     }
     if ((type == 3) && (gid != 350)) {
       RequestProcess.sendMsgBox(rps, "您的ID已经加入系统黑名单之中，请您正常游戏。");
       return 1;
     }if ((type == 1) && (gid != 349)) {
       RequestProcess.sendMsgBox(rps, "您的ID已经加入系统黑名单之中，请您正常游戏。");
       return 1;
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if (mgb != null)
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("使用" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       switch (type)
       {
       case 1:
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("选择要培养的仙宠");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         break;
       case 2:
         break;
       case 3:
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("选择要重修的仙宠");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("你可以对仙宠进行重修,将仙宠级别恢复为0级以便重新修炼,重修后所有数据均会恢复为仙宠0级时状态.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       ArrayList list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
 
       int N = 0;
       if (list.size() % 100 > 0)
       {
         N = list.size() / 100;
         N++;
       }
       else
       {
         N = list.size() / 100;
       }
 
       int pageid = req.getP5();
       if (pageid >= N)
       {
         pageid = 0;
       }
       if (N > 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(1072);
         gpibean.setP1(gid);
         gpibean.setP2(type);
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
           switch (type)
           {
           case 1:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(bean.getLvl() + "级" + bean.getName() + "(" + NPCLogic.getNpcSort(bean.getSort()).getName() + ")");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("选择");
             gpibean.setAct_id(1110);
             gpibean.setP1(bean.getId());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
             break;
           case 2:
             break;
           case 3:
             if (bean.getLvl() > 0)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(bean.getLvl() + "级" + bean.getName() + "(" + NPCLogic.getNpcSort(bean.getSort()).getName() + ")");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("重修");
               gpibean.setAct_id(2007);
               gpibean.setP1(bean.getId());
               gpibean.setP2(gid);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
             break;
           }
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
       }
       else if (type == 3)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您目前没有可重修的仙宠");
       }
       else if (type == 1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您目前没有可培养的仙宠");
       }
 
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
 
   public static int send_item_user_goods_ls(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     int target_site = req.getP1();
     int id = req.getP2();
     int siteid = req.getP3();
     int x = req.getP4();
     int y = req.getP5();
 
     gpPack.setPage_id(1073);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (User.getLvl(ses.getSid()) < 10) {
       RequestProcess.sendMsgBox(rps, "您还无法使用飞行符，请您升级到10级之后在使用");
       return 1;
     }
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     SiteBean site2 = SiteLogic.getSiteInfo(siteid);
 
     int mysite = User.getUserCurSiteId(ses.getSid());
     if (target_site != 0) {
       if (((mysite > 40) && (mysite < 47)) || (mysite == 34) || (mysite == 50)) {
         RequestProcess.sendMsgBox(rps, "当前场景无法使用飞行符");
         return 1;
       }
       int[] tpos = new int[2];
       tpos[0] = x;
       tpos[1] = y;
       User.setRolePosition(ses.getSid(), tpos);
       MyGoodsBean goods383 = Goods_Logic.getMyGoods(ses.getRoleid(), 383);
       MyGoodsBean goods74 = Goods_Logic.getMyGoods(ses.getRoleid(), 74);
       if ((goods383 != null) && (goods383.getNum() + goods383.getBd_num() > 0)) {
         if (goods383.getBd_num() > 0)
           BdSilverLogic.userAddBinDingGoods(ses.getRoleid(), 383, -1, 2);
         else
           Goods_Logic.userAddGoods(ses.getRoleid(), 383, -1, 2);
       }
       else if ((goods74 != null) && (goods74.getNum() + goods74.getBd_num() > 0)) {
         if (goods74.getBd_num() > 0)
           BdSilverLogic.userAddBinDingGoods(ses.getRoleid(), 74, -1, 2);
         else
           Goods_Logic.userAddGoods(ses.getRoleid(), 74, -1, 2);
       }
       else {
         RequestProcess.sendMsgBox(rps, "您没有飞行符");
         return 1;
       }
 
       site = User.getUserCurSite(ses.getSid());
 
       if (site.getId() != target_site)
       {
         RequestProcess.sendCancelQRTN(rps);
         return 2;
       }
 
       RequestProcess.sendCancelQRTN(rps);
       req.setP1(x);
       req.setP2(y);
       RequestProcess.update_userXY(req, rps, ses);
 
       return 1;
     }if ((siteid != 0) && ((siteid <= 40) || (siteid >= 47)) && (siteid != 34) && (siteid != 50)) {
       SiteLogic.updateUserLushuSite(ses.getRoleid(), id, siteid, x, y);
       String ss = "";
       if (id == 1)
         ss = "一";
       else if (id == 2)
         ss = "二";
       else if (id == 3) {
         ss = "三";
       }
       RequestProcess.sendMsgBox(rps, "您的第" + ss + "传送点设置为" + site2.getName() + "(" + x + "," + y + ")"); } else {
       if (id == 4) {
         if (((mysite > 40) && (mysite < 47)) || (mysite == 50) || (mysite == 34) || (mysite == 94)) {
           RequestProcess.sendMsgBox(rps, "您当前场景不支持飞行符");
           return 1;
         }
         if (User.getUserHomePlace(ses.getSid()) == mysite) {
           RequestProcess.sendMsgBox(rps, "您已经处于目标场景，不需要使用飞行符了");
           return 1;
         }
         int[] tpos = new int[2];
         if (User.getUserHomePlace(ses.getSid()) == 5) {
           tpos[0] = 140;
           tpos[1] = 168;
         } else {
           ArrayList sitemissionnpclist = NPCLogic.getSiteMissionNpc(User.getUserHomePlace(ses.getSid()), ses.getRoleid());
           for (int i = 0; i < sitemissionnpclist.size(); i++) {
             SiteNPC bean = (SiteNPC)sitemissionnpclist.get(i);
             if ((bean.getNpcid() == 244) || (bean.getNpcid() == 667) || (bean.getNpcid() == 916)) {
               tpos[0] = bean.getX();
               tpos[1] = bean.getY();
             }
           }
         }
         User.setRolePosition(ses.getSid(), tpos);
         req.setP1(User.getUserHomePlace(ses.getSid()));
         req.setP4(tpos[0]);
         req.setP5(tpos[1]);
 
         MyGoodsBean goods383 = Goods_Logic.getMyGoods(ses.getRoleid(), 383);
         MyGoodsBean goods74 = Goods_Logic.getMyGoods(ses.getRoleid(), 74);
         if ((goods383 != null) && (goods383.getNum() + goods383.getBd_num() > 0)) {
           if (goods383.getBd_num() > 0)
             BdSilverLogic.userAddBinDingGoods(ses.getRoleid(), 383, -1, 2);
           else
             Goods_Logic.userAddGoods(ses.getRoleid(), 383, -1, 2);
         }
         else if ((goods74 != null) && (goods74.getNum() + goods74.getBd_num() > 0)) {
           if (goods74.getBd_num() > 0)
             BdSilverLogic.userAddBinDingGoods(ses.getRoleid(), 74, -1, 2);
           else
             Goods_Logic.userAddGoods(ses.getRoleid(), 74, -1, 2);
         }
         else {
           RequestProcess.sendMsgBox(rps, "您没有飞行符");
         }
 
         RequestProcess.sendCancelQRTN(rps);
         if (User.getUserHomePlace(ses.getSid()) != User.getUserCurSiteId(ses.getSid())) {
           return 2;
         }
         req.setP1(x);
         req.setP2(y);
         RequestProcess.update_userXY(req, rps, ses);
         return 1;
       }
       if (((siteid >= 40) && (siteid <= 47)) || (siteid == 34) || (siteid == 50)) {
         RequestProcess.sendMsgBox(rps, "此场景不支持飞行符");
       }
     }
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 74);
     if (mgb == null) {
       mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 383);
     }
 
     if (mgb != null)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您目前还有" + (mgb.getNum() + mgb.getBd_num()) + "个飞行符");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       String sid = ses.getSid();
       LushuBean bean = SiteLogic.getUserLushu(ses.getRoleid());
       String name = "";
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("如果想下次快速到达此场景，请先设置传送点");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("传送至居住地：" + SiteLogic.getSiteInfo(User.getUserHomePlace(ses.getSid())).getName());
       gpibean.setAct_id(1073);
       gpibean.setP2(4);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if ((bean != null) && (bean.getSite1() != 0)) {
         name = SiteLogic.getSiteInfo(bean.getSite1()).getName();
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(name + "(" + bean.getX1() + "," + bean.getY1() + ")");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("传送");
         gpibean.setAct_id(1073);
         gpibean.setP1(bean.getSite1());
         gpibean.setP2(100);
         gpibean.setP4(bean.getX1());
         gpibean.setP5(bean.getY1());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("设置");
         gpibean.setAct_id(1073);
         gpibean.setP2(1);
         gpibean.setP3(User.getUserCurSiteId(ses.getSid()));
         gpibean.setP4(User.getX(sid));
         gpibean.setP5(User.getY(sid));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("第一传送点");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("设置");
         gpibean.setAct_id(1073);
         gpibean.setP2(1);
         gpibean.setP3(User.getUserCurSiteId(ses.getSid()));
         gpibean.setP4(User.getX(sid));
         gpibean.setP5(User.getY(sid));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if ((bean != null) && (bean.getSite2() != 0)) {
         name = SiteLogic.getSiteInfo(bean.getSite2()).getName();
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(name + "(" + bean.getX2() + "," + bean.getY2() + ")");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("传送");
         gpibean.setAct_id(1073);
         gpibean.setP1(bean.getSite2());
         gpibean.setP2(100);
         gpibean.setP4(bean.getX2());
         gpibean.setP5(bean.getY2());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("设置");
         gpibean.setAct_id(1073);
         gpibean.setP2(2);
         gpibean.setP3(User.getUserCurSiteId(ses.getSid()));
         gpibean.setP4(User.getX(sid));
         gpibean.setP5(User.getY(sid));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("第二传送点");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("设置");
         gpibean.setAct_id(1073);
         gpibean.setP2(2);
         gpibean.setP3(User.getUserCurSiteId(ses.getSid()));
         gpibean.setP4(User.getX(sid));
         gpibean.setP5(User.getY(sid));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if ((bean != null) && (bean.getSite3() != 0)) {
         name = SiteLogic.getSiteInfo(bean.getSite3()).getName();
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(name + "(" + bean.getX3() + "," + bean.getY3() + ")");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("传送");
         gpibean.setAct_id(1073);
         gpibean.setP1(bean.getSite3());
         gpibean.setP2(100);
         gpibean.setP4(bean.getX3());
         gpibean.setP5(bean.getY3());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("设置");
         gpibean.setAct_id(1073);
         gpibean.setP2(3);
         gpibean.setP3(User.getUserCurSiteId(ses.getSid()));
         gpibean.setP4(User.getX(sid));
         gpibean.setP5(User.getY(sid));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("第三传送点");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("  ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("设置");
         gpibean.setAct_id(1073);
         gpibean.setP2(3);
         gpibean.setP3(User.getUserCurSiteId(sid));
         gpibean.setP4(User.getX(sid));
         gpibean.setP5(User.getY(sid));
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("飞行符可以设置三个传送点，每次设置即以当前所在位置为准，每次传送会消耗一个飞行符");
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
 
   public static int send_map_move(SanguoRequest req, SanguoResponse rps, Session ses, SiteBean site)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int siteid = req.getP1();
     SiteBean site2 = SiteLogic.getSiteInfo(siteid);
     if (User.getLvl(ses.getSid()) < 10) {
       RequestProcess.sendMsgBox(rps, "您还无法使用飞行符，请您升级到10级之后在使用");
       return 1;
     }
     if (((site.getId() > 40) && (site.getId() < 47)) || (site.getId() == 34) || 
       (site.getId() == 50) || (site.getId() == 59) || (site.getId() == 86) || (site.getId() == 87)) {
       RequestProcess.sendMsgBox(rps, "当前场景无法使用地图传送");
       return 1;
     }
     if (((siteid > 40) && (siteid < 47)) || (siteid == 34) || 
       (siteid == 50) || (siteid == 59) || (siteid == 86) || (siteid == 87)) {
       RequestProcess.sendMsgBox(rps, "目标场景无法使用地图传送");
       return 1;
     }
     if (site2 == null) {
       RequestProcess.sendMsgBox(rps, "地图不存在");
       return 1;
     }
     if (site == null) {
       RequestProcess.sendMsgBox(rps, "数据异常，请稍后再试");
       return 1;
     }
 
     if (FightSessionManager.checkPkMe(req.getSid())) {
       RequestProcess.sendMsgBox(rps, "遭遇到PK战，无法传送");
       MTK_Logic.process_user_Fight_con2(req, rps, ses, site);
       return 1;
     }
 
     VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
     if ((SiteLogic.getSiteLevel(siteid) > User.getLvl(ses.getSid())) && 
       ((vip == null) || ((vip != null) && (vip.getLevel() < 1) && (vip.getLevel() >= 0) && (SiteLogic.getSiteLevel(siteid) > 20))) && 
       ((vip == null) || ((vip != null) && (vip.getLevel() < 3) && (vip.getLevel() >= 1) && (SiteLogic.getSiteLevel(siteid) > 30))) && 
       ((vip == null) || ((vip != null) && (vip.getLevel() < 5) && (vip.getLevel() >= 3) && (SiteLogic.getSiteLevel(siteid) > 40))) && (
       (vip == null) || ((vip != null) && (vip.getLevel() >= 5) && (SiteLogic.getSiteLevel(siteid) > 50)))) {
       RequestProcess.sendMsgBox(rps, "您的级别不能进入该地图,快去努力升级吧!");
       return 2;
     }if ((siteid == 16) && (User.getLvl(ses.getSid()) < 28) && ((vip == null) || ((vip != null) && (vip.getLevel() < 1)))) {
       RequestProcess.sendMsgBox(rps, "您还没有达到28级无法传送至宝象国");
       return 2;
     }
     if ((siteid == 18) && (User.getLvl(ses.getSid()) < 45) && ((vip == null) || ((vip != null) && (vip.getLevel() < 5)))) {
       RequestProcess.sendMsgBox(rps, "您还没有达到45级无法传送至乌鸡国");
       return 2;
     }
     if ((siteid == 69) && (User.getLvl(ses.getSid()) < 70)) {
       RequestProcess.sendMsgBox(rps, "您还没有达到70级无法传送至女儿国");
       return 2;
     }if ((siteid == 44) && (User.getLvl(ses.getSid()) < 30)) {
       RequestProcess.sendMsgBox(rps, "您还没有达到30级无法传送至花果山后山");
       return 2;
     }
 
     MyGoodsBean goods383 = Goods_Logic.getMyGoods(ses.getRoleid(), 383);
     MyGoodsBean goods74 = Goods_Logic.getMyGoods(ses.getRoleid(), 74);
     if ((goods383 != null) && (goods383.getNum() + goods383.getBd_num() > 0)) {
       if (goods383.getBd_num() > 0)
         BdSilverLogic.userAddBinDingGoods(ses.getRoleid(), 383, -1, 2);
       else
         Goods_Logic.userAddGoods(ses.getRoleid(), 383, -1, 2);
     }
     else if ((goods74 != null) && (goods74.getNum() + goods74.getBd_num() > 0)) {
       if (goods74.getBd_num() > 0)
         BdSilverLogic.userAddBinDingGoods(ses.getRoleid(), 74, -1, 2);
       else
         Goods_Logic.userAddGoods(ses.getRoleid(), 74, -1, 2);
     }
     else {
       RequestProcess.sendMsgBox(rps, "您没有飞行符");
       return 1;
     }
     RequestProcess.sendMsgBox(rps, "传送到" + site2.getName() + "，消耗飞行符x1");
     SiteLogic.setUserCurSite(ses.getSid(), siteid);
 
     SiteLogic.routeEnterSiteUser(ses.getSid(), ses.getRoleid(), 
       User.getUserCurSiteId(ses.getSid()));
 
     SiteLogic.routeExitSiteUser(ses.getRoleid(), site.getId());
 
     SiteLogic.clearSiteUserShowList(ses.getRoleid());
     RequestProcess.send_to_site(req, rps, ses, site2);
     return 1;
   }
 
   public static int send_item_user_goods_lh(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
     int gid = req.getP1();
 
     gpPack.setPage_id(1074);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int randnum = 0;
     String name = "";
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     String msg = "";
     if ((mgb != null) && ((gid == 401) || (gid == 73) || (gid == 428) || (gid == 308) || (gid == 433) || (gid == 471) || (gid == 495)))
     {
       randnum = new Random().nextInt(200);
       name = mgb.getName();
       if (Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2) == 1) {
         if (randnum < 60)
         {
           msg = "您打开了" + name + ",获得了2000银两.";
           TempLogic.userAddMoney(ses.getRoleid(), 2000, 21, 0, 0);
         }
         else if (randnum < 80)
         {
           msg = "您打开了" + name + ",获得了5000银两.";
           TempLogic.userAddMoney(ses.getRoleid(), 5000, 21, 0, 0);
         }
         else if (randnum < 90)
         {
           msg = "您打开了" + name + ",获得了10000银两.";
           TempLogic.userAddMoney(ses.getRoleid(), 10000, 21, 0, 0);
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "打开" + name + ",获得'10000银两'");
         }
         else if (randnum < 92)
         {
           msg = "您打开了" + name + ",获得了50000银两.";
           TempLogic.userAddMoney(ses.getRoleid(), 50000, 21, 0, 0);
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "打开" + name + ",获得'50000银两'");
         }
         else if (randnum < 152)
         {
           msg = "您打开了" + name + ",获得了10000经验.";
           User.increateRoleExp(ses.getRoleid(), 10000);
           User.reloadUserRole(ses.getSid());
           User.playerUpgrade(ses.getSid());
           User.reloadUserRole(ses.getSid());
         }
         else if (randnum < 162)
         {
           msg = "您打开了" + name + ",获得了20000经验.";
           User.increateRoleExp(ses.getRoleid(), 20000);
           User.reloadUserRole(ses.getSid());
           User.playerUpgrade(ses.getSid());
           User.reloadUserRole(ses.getSid());
         }
         else if (randnum < 164)
         {
           msg = "您打开了" + name + ",获得了100000经验.";
           User.increateRoleExp(ses.getRoleid(), 100000);
           User.reloadUserRole(ses.getSid());
           User.playerUpgrade(ses.getSid());
           User.reloadUserRole(ses.getSid());
         }
         else if (randnum <= 168)
         {
           msg = "您打开了" + name + ",获得了50金砖.";
           TempLogic.userAddGold(ses.getRoleid(), 50, 51, 0, 0);
         }
         else if (randnum <= 170)
         {
           msg = "您打开了" + name + ",获得了100金砖.";
           TempLogic.userAddGold(ses.getRoleid(), 100, 51, 0, 0);
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + name + ",获得'100金砖'");
         }
         else if (randnum <= 174)
         {
           msg = "您打开了" + name + ",获得了1个初级仙宠金丹.";
           Goods_Logic.userAddGoods(ses.getRoleid(), 147, 1, 34);
         }
         else if (randnum <= 178)
         {
           msg = "您打开了" + name + ",获得了1个高级仙宠金丹.";
           Goods_Logic.userAddGoods(ses.getRoleid(), 148, 1, 34);
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + name + ",获得一个'高级仙宠金丹'");
         }
         else if (randnum <= 180)
         {
           msg = "您打开了" + name + ",获得了1个特级仙宠金丹.";
           Goods_Logic.userAddGoods(ses.getRoleid(), 149, 1, 34);
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + name + ",获得一个'特级仙宠金丹'");
         }
         else if (randnum <= 184)
         {
           msg = "您打开了" + name + ",获得了1个收妖银葫.";
           Goods_Logic.userAddGoods(ses.getRoleid(), 68, 1, 34);
         }
         else if (randnum <= 185)
         {
           msg = "您打开了" + name + ",获得了1个收仙金葫.";
           Goods_Logic.userAddGoods(ses.getRoleid(), 69, 1, 34);
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + name + ",获得一个'收仙金葫'");
         }
         else if (randnum <= 189)
         {
           msg = "您打开了" + name + ",获得了1个微光之匙.";
           Goods_Logic.userAddGoods(ses.getRoleid(), 79, 1, 34);
         }
         else if (randnum <= 191)
         {
           msg = "您打开了" + name + ",获得了1个星光之匙.";
           Goods_Logic.userAddGoods(ses.getRoleid(), 80, 1, 34);
         }
         else if (randnum <= 192)
         {
           msg = "您打开了" + name + ",获得了1个月光之匙.";
           Goods_Logic.userAddGoods(ses.getRoleid(), 81, 1, 34);
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + name + ",获得一个'月光之匙'");
         }
         else if (randnum <= 196)
         {
           msg = "您打开了" + name + ",获得了1个原石宝锤.";
           Goods_Logic.userAddGoods(ses.getRoleid(), 157, 1, 34);
         }
         else if (randnum <= 197)
         {
           msg = "您打开了" + name + ",获得了1个精石宝锤.";
           Goods_Logic.userAddGoods(ses.getRoleid(), 158, 1, 34);
         }
         else if (randnum <= 198)
         {
           msg = "您打开了" + name + ",获得了1个灵石宝锤.";
           Goods_Logic.userAddGoods(ses.getRoleid(), 159, 1, 34);
 
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + name + ",获得一个'灵石宝锤'");
         }
         else if (randnum <= 199)
         {
           msg = "您打开了" + name + ",获得了1个救命毫毛.";
           Goods_Logic.userAddGoods(ses.getRoleid(), 78, 1, 34);
           ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + name + ",获得一个'救命毫毛'");
         }
         if (!msg.equals("")) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(msg);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("继续打开");
           gpibean.setAct_id(1074);
           gpibean.setP1(428);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           ChatLogic.addSystemMessage(ses.getRoleid(), msg);
         }
       } else {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您没有" + name + "了");
       }
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有" + name + "了");
     }
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_user_goods_wxlp(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1099);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int randnum = 0;
     int goodsid = 0;
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 328);
 
     if (mgb != null)
     {
       randnum = new Random().nextInt(200);
       if (randnum < 60)
       {
         TempLogic.userAddMoney(ses.getRoleid(), 2000, 21, 0, 0);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了2000银两.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (randnum < 80)
       {
         TempLogic.userAddMoney(ses.getRoleid(), 5000, 21, 0, 0);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了5000银两.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (randnum < 82)
       {
         TempLogic.userAddMoney(ses.getRoleid(), 50000, 21, 0, 0);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了50000银两.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "温馨礼品,获得'50000银两'");
       }
       else if (randnum < 142)
       {
         User.increateRoleExp(ses.getRoleid(), 10000);
         User.reloadUserRole(ses.getSid());
         User.playerUpgrade(ses.getSid());
         User.reloadUserRole(ses.getSid());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了10000经验.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (randnum < 162)
       {
         User.increateRoleExp(ses.getRoleid(), 20000);
         User.reloadUserRole(ses.getSid());
         User.playerUpgrade(ses.getSid());
         User.reloadUserRole(ses.getSid());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了20000经验.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (randnum < 164)
       {
         User.increateRoleExp(ses.getRoleid(), 100000);
         User.reloadUserRole(ses.getSid());
         User.playerUpgrade(ses.getSid());
         User.reloadUserRole(ses.getSid());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了100000经验.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (randnum < 168)
       {
         TempLogic.userAddGold(ses.getRoleid(), 5, 51, 0, 0);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了5金砖.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (randnum < 172)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 147, 1, 34);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了1本初级仙宠金丹.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (randnum < 176)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 148, 1, 34);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了1本高级仙宠金丹.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (randnum < 178)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 149, 1, 34);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了1本特级仙宠金丹.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "打开温馨礼品,获得一本'特级仙宠金丹'");
       }
       else if (randnum < 180)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 135, 1, 34);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了1本五级灵珠.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "打开温馨礼品,获得一本'五级灵珠'");
       }
       else if (randnum < 184)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 68, 1, 34);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了1个收妖银葫.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (randnum < 185)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 69, 1, 34);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了1个收仙金葫.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "打开温馨礼品,获得一本'收仙金葫'");
       }
       else if (randnum < 189)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 79, 1, 34);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了1个微光之钥.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (randnum <= 191)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 80, 1, 34);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了1个星光之钥.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (randnum <= 192)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 81, 1, 34);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了1个特级月光之钥.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "打开温馨礼品,获得一个'月光之钥'");
       }
       else if (randnum <= 196)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 157, 1, 34);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了1个原石宝锤.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (randnum <= 197)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 158, 1, 34);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了1个精石宝锤.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (randnum <= 198)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 159, 1, 34);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了1个灵石宝锤.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "打开温馨礼品,获得一个'灵石宝锤'");
       }
       else if (randnum <= 199)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 78, 1, 34);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了1个救命毫毛.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "打开温馨礼品,获得一个'救命毫毛'");
       }
       else if (randnum <= 200)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 257, 1, 34);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您打开了温馨礼品,获得了1个诛仙剑.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "打开温馨礼品,获得一个'诛仙剑'");
       }
 
       Goods_Logic.userAddGoods(ses.getRoleid(), 328, -1, 2);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有温馨礼品了");
     }
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_user_goods_jyd(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1075);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((gid != 151) && (gid != 82) && (gid != 391)) {
       return 1;
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if (mgb != null)
     {
       int r = Goods_Logic.do_user_tld(ses.getRoleid(), ses.getSid(), gid);
 
       if (r > 0)
       {
         if (gid == 391) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("使用交梨成功!您的体力值增加了" + r);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("使用强体丹成功!您的体力值增加了" + r);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
       else if (r == -5)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("15级才能使用强体丹,快快升吧!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (r == -7)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("体力值已满不需要使用");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (r == -8)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您今日已使用了3次强体丹,无法继续使用.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (r == -9)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("系统忙,请稍后再试.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
     else
     {
       mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 82);
 
       if (mgb != null)
       {
         int r = Goods_Logic.do_user_tld(ses.getRoleid(), ses.getSid(), 82);
 
         if (r > 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("使用强体丹成功!您的体力值增加了" + r);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else if (r == -5)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("15级才能使用强体丹,快快升吧!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else if (r == -7)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("体力值已满不需要使用");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else if (r == -8)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您今日已使用了3次强体丹,无法继续使用.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else if (r == -9)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("系统忙,请稍后再试.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您没有这个物品");
       }
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_user_goods_bx(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1076);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     String str = Goods_Logic.openBaoxiang(ses.getRoleid());
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(str);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     int id = str.indexOf("商城");
     if (id > 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("商城通道");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(1120);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_item_user_goods_gbx(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1077);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(Goods_Logic.openGaoBaoxiang(ses.getRoleid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_item_user_goods_tbx(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1078);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(Goods_Logic.openTeBaoxiang(ses.getRoleid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_item_user_goods_jz(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     return 1;
   }
 
   public static int send_item_user_goods_fjjyd(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1080);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if ((gid == 95) || (gid == 152))
     {
       if (mgb != null)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
         Goods_Logic.increateCortegeJydHour(ses.getRoleid(), 1);
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("使用仙宠经验丹成功!在一个小时内您的任何仙宠打怪得经验值翻倍!");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您没有仙宠经验丹了");
       }
     }
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static synchronized int send_item_use_goods_bag(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1082);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     int r = 0;
     if ((mgb != null) && ((mgb.getId() == 108) || (mgb.getId() == 109)|| (mgb.getId() == 503)))
     {
       if ((mgb.getBd_num() > 0) || (req.getP4() == 99))
         BdSilverLogic.userAddBinDingGoods(ses.getRoleid(), gid, -1, 2);
       else {
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
       }
       r = GoodsDAO.do_Use_Bag(ses.getRoleid(), gid);
       Goods_Logic.clearUserBagByID(ses.getRoleid());
     }
    
     if ((mgb != null) && ((gid == 503) || (gid == 109)|| (gid == 108)))
     {
       if (r > 0)
       {
         String str = "您成功使用" + mgb.getName() + ",10天内负重能力增加" + (gid == 503 ? 500 : 50);
         flag = false;
         RequestProcess.sendMsgBox(rps, str);
         req.setP1(4);
         RequestMyArticle.send_item_myphysic(req, rps, ses);
         return 1;
       }
 
       flag = false;
       RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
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
 
   public static int send_item_user_goods_xfsd(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1083);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(Goods_Logic.openXingFuShuiDi(ses.getRoleid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_user_goods_cfsd(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1084);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(Goods_Logic.openCaFuShuiDi(ses.getRoleid()));
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_user_goods_yuebing(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1085);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     String nr = "";
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if (mgb != null)
     {
       if (gid == 287)
       {
         int standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 100;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
 
         nr = "恭喜您获得100次战斗经验,祝您重阳节快乐!";
       }
 
     }
     else
     {
       nr = "您没有重阳糕可以食用了";
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(nr);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_user_goods_labazhou(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int gid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(4601);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     String nr = "";
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if (mgb != null)
     {
       if (gid == 406)
       {
         int standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 100;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
 
         nr = "恭喜您获得100次战斗经验,祝您腊八节快乐!";
       }
       else if (gid == 403)
       {
         int standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 200;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
 
         nr = "恭喜您获得200次战斗经验,祝您腊八节快乐!";
       }
       else if (gid == 404)
       {
         int standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 500;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
 
         nr = "恭喜您获得500次战斗经验,祝您腊八节快乐!";
       }
       else if (gid == 405)
       {
         int standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 1000;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
 
         nr = "恭喜您获得1000次战斗经验,祝您腊八节快乐!";
       }
 
     }
     else
     {
       nr = "您没有腊八粥可以食用了";
     }
 
     RequestProcess.sendMsgBox(rps, nr);
     req.setP1(4);
     return RequestMyArticle.send_item_myphysic(req, rps, ses);
   }
 
   public static int send_item_user_goods_yuanxiao(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(4602);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     String nr = "";
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if (mgb != null)
     {
       if (gid == 309)
       {
         int standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 50;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
 
         nr = "恭喜您获得50次战斗经验,祝您元宵快乐!";
       }
       else if (gid == 310)
       {
         int standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 200;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
 
         nr = "恭喜您获得200次战斗经验,祝您元宵快乐!";
       }
       else if (gid == 311)
       {
         int standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 500;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
 
         nr = "恭喜您获得500次战斗经验,祝您元宵快乐!";
       }
       else if (gid == 312)
       {
         int standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 1000;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
 
         nr = "恭喜您获得1000次战斗经验,祝您元宵快乐!";
       }
 
       User.reloadUserRole(ses.getRoleid());
       User.playerUpgradeOffline(ses.getRoleid());
       User.reloadUserRole(ses.getRoleid());
     }
     else
     {
       nr = "您没有元宵可以食用了";
     }
 
     RequestProcess.sendMsgBox(rps, nr);
     req.setP1(4);
     return RequestMyArticle.send_item_myphysic(req, rps, ses);
   }
 
   public static int send_item_user_goods_longlin(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(4603);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     String nr = "";
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if ((mgb != null) && (gid == 313))
     {
       int standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 30;
       User.increateRoleExp(ses.getRoleid(), standarExp);
       User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
       Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
 
       nr = "恭喜您获得30次战斗经验,祝您游戏愉快!";
 
       User.reloadUserRole(ses.getRoleid());
       User.playerUpgradeOffline(ses.getRoleid());
       User.reloadUserRole(ses.getRoleid());
     }
     else
     {
       nr = "您没有龙鳞可以食用了";
     }
 
     RequestProcess.sendCancelQRTN(rps);
 
     RequestProcess.sendMsgBox(rps, nr);
     req.setP1(4);
     return RequestMyArticle.send_item_myphysic(req, rps, ses);
   }
 
   public static int send_item_user_goods_jjlsp(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1086);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int gid = 249;
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     int r = 0;
 
     if (type == 1)
     {
       if ((mgb != null) && (mgb.getNum() >= 30))
       {
         r = Goods_Logic.userAddGoods(ses.getRoleid(), 249, -30, 33);
         if (r == 1)
         {
           Goods_Logic.userAddGoods(ses.getRoleid(), 69, 1, 33);
         }
         flag = false;
         RequestProcess.sendMsgBox(rps, "您成功合成了一块大将军令!");
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的将军令碎片不足,合成大将军令需要30块碎片!");
       }
 
     }
     else if ((mgb != null) && (mgb.getNum() >= 10))
     {
       r = Goods_Logic.userAddGoods(ses.getRoleid(), 249, -10, 33);
       if (r == 1)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 68, 1, 33);
       }
       flag = false;
       RequestProcess.sendMsgBox(rps, "您成功合成了一块大将军令!");
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您的将军令碎片不足,合成大将军令需要10块碎片!");
     }
 
     return 2;
   }
 
   public static int send_item_user_goods_zz(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     gpPack.setPage_id(1087);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     RequestProcess.sendMsgBox(rps, Goods_Logic.openZongZi(ses.getRoleid()));
 
     return 2;
   }
 
   public static int send_item_use_goods_jjl_cx(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int cid = req.getP1();
     int gid = req.getP2();
     int qr = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(2007);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("重修");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1072);
 
     gpPack.setRtn_p1(gid);
     gpPack.setRtn_p2(3);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (User.isFight(ses.getSid())) {
       RequestProcess.sendMsgBox(rps, "您有一场战斗正在进行，请结束后再操作");
       return 1;
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
     int r = -1;
 
     if (qr == 9)
     {
       if ((gid == 350) && (mgb != null) && (cb != null))
       {
         if (LockLogic.isLock(ses.getRoleid(), cid, 1))
         {
           req.setP1(cid);
           req.setP2(0);
           req.setP3(0);
           return 2;
         }
 
         r = PubLogic.do_FJCX(cb);
         if ((r == 1) && (User.getTransformTimes(cb.getRoletype()) == 0)) {
           PubLogic.remove_FJCX_arming(ses.getRoleid(), cid);
         }
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
       }
     }
 
     if (qr == 9)
     {
       switch (r)
       {
       case 1:
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的仙宠" + cb.getName() + "已成功完成重修,级别恢复为0级以便重新修炼");
         break;
       case -1:
         flag = false;
         RequestProcess.sendMsgBox(rps, "所选物品不存在");
         break;
       case -9:
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
       }
 
       req.setP1(gid);
       req.setP2(3);
       return 3;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("重修后将使仙宠级别恢复为0级以便重新修炼,您确定要重修仙宠" + cb.getName() + "吗?");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("确认");
     gpibean.setAct_id(2007);
     gpibean.setP1(cid);
     gpibean.setP2(gid);
     gpibean.setP3(9);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_user_goods_dalibao(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int type = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(2012);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("国庆大礼包");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (type > 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(TitleLogic.getLibaoBonus(ses.getRoleid(), User.getLvl(ses.getSid()), type));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 271);
     LibaoBean lb = TitleLogic.getUserLibao(ses.getRoleid(), User.getLvl(ses.getSid()));
     if (mgb != null)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您当前处于冲级大赛第" + lb.getRate() + "名");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("冲级大赛总榜");
       gpibean.setAct_id(2013);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("奖励说明");
       gpibean.setAct_id(2014);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       if (lb.getType1() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("2个强体丹(10级)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("     ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("领取");
         gpibean.setAct_id(2012);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       if (lb.getType2() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("5个强体丹(15级)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("     ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("领取");
         gpibean.setAct_id(2012);
         gpibean.setP1(2);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       if (lb.getType3() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("3个将军令(20级)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("     ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("领取");
         gpibean.setAct_id(2012);
         gpibean.setP1(3);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       if (lb.getType4() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("1个大将军令(25级)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("     ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("领取");
         gpibean.setAct_id(2012);
         gpibean.setP1(4);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       if (lb.getType5() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("白银10万两(30级)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("     ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("领取");
         gpibean.setAct_id(2012);
         gpibean.setP1(5);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       if (lb.getType6() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("10元的1个易容装(40级)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("     ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("领取");
         gpibean.setAct_id(2012);
         gpibean.setP1(6);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if (lb.getType7() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("30元的200金砖和高级新法书10本(50级)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("领取");
         gpibean.setAct_id(2012);
         gpibean.setP1(7);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (lb.getType8() == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("60元的500金砖和五级灵珠10本(60级)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("领取");
         gpibean.setAct_id(2012);
         gpibean.setP1(8);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有国庆大礼包了");
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_use_goods_fjjy(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int backtype = req.getP2();
     int backstr = req.getP3();
     int backtype1 = req.getP4();
     int pageid = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(2015);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (backtype == 1)
     {
       gpPack.setRtn_act_id(1009);
 
       gpPack.setRtn_p1(backstr);
     }
     if ((gid < 147) || (gid > 149)||(gid!=505)||(gid!=506)||(gid!=507)) {
       RequestProcess.sendMsgBox(rps, "您的ID已经加入系统黑名单之中，请您正常游戏。");
       return 1;
     }
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if (mgb != null)
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("使用" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       ArrayList list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
 
       int N = 0;
       if (list.size() % 100 > 0)
       {
         N = list.size() / 100;
         N++;
       }
       else
       {
         N = list.size() / 100;
       }
 
       if (pageid >= N)
       {
         pageid = 0;
       }
       if (N > 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(2015);
         gpibean.setP1(gid);
         gpibean.setP2(backtype);
         gpibean.setP3(backstr);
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
           if (bean.getLvl() < User.getFJLvlLimit(bean.getRoletype()))
           {
             if (gid == 147||gid == 505 ? bean.getLvl() <= 40 : gid == 148||gid == 506 ? (bean.getLvl() >= 41) || (bean.getLvl() <= 70) : (gid != 149) ||(gid != 507)|| ((bean.getLvl() >= 71) && (bean.getLvl() <= 100)))
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(bean.getLvl() + "级" + bean.getName() + "(" + NPCLogic.getNpcSort(bean.getSort()).getName() + ")");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("选择");
               gpibean.setAct_id(2029);
               gpibean.setP2(bean.getId());
               gpibean.setP1(gid);
               gpibean.setP3(9);
               gpibean.setP4(backtype);
 
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "没有玩家随行仙宠");
       }
     }
     else
     {
       if (backtype == 1)
       {
         req.setP1(backstr);
         req.setP2(0);
         req.setP3(0);
         req.setP4(0);
         req.setP5(0);
         RequestAdjutant.send_mycortegeinfo(req, rps, ses);
         return 1;
       }
 
       if (backtype1 == 1)
       {
         req.setP1(4);
         req.setP2(0);
         req.setP3(0);
         req.setP4(0);
         req.setP5(0);
         RequestMyArticle.send_item_myphysic(req, rps, ses);
         return 1;
       }
 
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品了");
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_use_goods_xh(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(2017);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if (mgb != null)
     {
       if ((mgb.getId() == 71) || (mgb.getId() == 72))
       {
         gpPack.setTitle(mgb.getName());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("使用" + mgb.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         boolean hasF = false;
 
         ArrayList list = SanGuoLogic.getMyAllOnlinFriend(ses.getRoleid());
 
         int N = 0;
         if (list.size() % 100 > 0)
         {
           N = list.size() / 100;
           N++;
         }
         else
         {
           N = list.size() / 100;
         }
 
         int pageid = req.getP5();
         if (pageid >= N)
         {
           pageid = 0;
         }
         if (N > 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("更多");
           gpibean.setAct_id(2017);
           gpibean.setP1(gid);
           gpibean.setP5(pageid + 1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         int pAGE_COUNT = 100;
         int start = pAGE_COUNT * pageid;
 
         if (list.size() > 0)
         {
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             UserInfo bean = (UserInfo)list.get(i);
             if ((mgb.getId() == 71) && (bean.getSex() == 0))
             {
               hasF = true;
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(bean.getName());
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("选择");
               gpibean.setAct_id(2018);
               gpibean.setP1(gid);
               gpibean.setP2(bean.getId());
               gpibean.setP3(9);
               gpibean.setP4(req.getP4());
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
             else if ((mgb.getId() == 72) && (bean.getSex() == 1))
             {
               hasF = true;
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(bean.getName());
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("选择");
               gpibean.setAct_id(2018);
               gpibean.setP1(gid);
               gpibean.setP2(bean.getId());
               gpibean.setP3(9);
               gpibean.setP4(req.getP4());
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
           }
         }
         if (!hasF)
         {
           if (mgb.getId() == 71)
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "目前没有可以赠与" + mgb.getName() + "的女性在线好友");
           }
           else
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "目前没有可以赠与" + mgb.getName() + "的男性在线好友");
           }
 
         }
 
       }
 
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
 
   public static int send_item_use_goods_xh_sel(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int id = req.getP2();
     int qr = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(2018);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(2017);
 
     gpPack.setRtn_p1(gid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     String user_name = RoleLogic.getRoleName(id);
 
     if ((mgb != null) && (user_name != null) && ((gid == 71) || (gid == 72)))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("送给" + user_name + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入赠送数量");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("1");
       gpibean.setP1(3);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定");
       gpibean.setAct_id(2019);
       gpibean.setP1(gid);
       gpibean.setP2(id);
       gpibean.setP3(9);
       gpibean.setP4(req.getP4());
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
 
   public static int send_item_use_goods_xh_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int gid = req.getP1();
     int id = req.getP2();
     int qr = req.getP3();
     int count = 0;
     try
     {
       count = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
 
     boolean flag = true;
 
     gpPack.setPage_id(2019);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     UserRole ur = TempLogic.getUserRoleBuf(id);
 
     int r = 0;
     String str = "";
     if ((mgb != null) && (ur != null) && ((mgb.getId() == 71) || (mgb.getId() == 72))) if (((req.getP4() == 99 ? mgb.getBd_num() : mgb.getNum()) >= count) && (count > 0))
       {
         if (qr == 9)
         {
           if (((gid == 71) && (ur.getSex() == 0)) || ((gid == 72) && (ur.getSex() == 1)))
           {
             if (count > 0)
             {
               int xg_count = 10 * count;
 
               if (FunctionSettingLogic.getHDStateFromMaster(15)) {
                 UserRole user = TempLogic.getUserRoleBuf(ses.getRoleid());
                 if (user.getSex() != ur.getSex())
                 {
                   str = "(情人节送礼友好度翻倍!)";
                   xg_count = 20 * count;
                 }
               }
               int re = 0;
               if (req.getP4() == 99)
                 re = BdSilverLogic.userAddBinDingGoods(ses.getRoleid(), gid, -count, 2);
               else {
                 re = Goods_Logic.userAddGoods(ses.getRoleid(), gid, -count, 2);
               }
               if (re != 1) {
                 RequestProcess.sendMsgBox(rps, "系统繁忙，稍后再试");
                 return 1;
               }
 
               if (SanGuoLogic.increateHyd(ses.getRoleid(), id, xg_count))
               {
                 SanGuoLogic.increateHyd(id, ses.getRoleid(), xg_count);
 
                 SanGuoLogic.terminateMyAllFriendCache(ses.getRoleid());
                 SanGuoLogic.terminateMyAllFriendCache(id);
 
                 MarryLogic.clearMarryBufByUser(ses.getRoleid());
                 MarryLogic.clearMarryBufByUser(id);
 
                 if (gid == 71)
                 {
                   ChatLogic.addPrivateChat(1000, "系统", id, "", "您的好友" + User.getRoleName(ses.getSid()) + "向您赠送" + count + "朵胭脂,增加了" + xg_count + "友好度.");
                 }
                 else if (gid == 72)
                 {
                   ChatLogic.addPrivateChat(1000, "系统", id, "", "您的好友" + User.getRoleName(ses.getSid()) + "向您赠送" + count + "个玉佩,增加了" + xg_count + "友好度.");
                 }
 
                 r = xg_count;
               }
             }
             else
             {
               r = -9;
             }
           }
         }
       }
 
     if ((mgb != null) && (ur != null) && ((gid == 71) || (gid == 72)) && (mgb.getNum() >= count) && (count > 0))
     {
       gpPack.setTitle(mgb.getName());
 
       if (qr == 9)
       {
         if (r > 0)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, str + "您与" + ur.getName() + "友好度增加" + r + "，当前友好度" + MateDAO.getFrdHYD(ses.getRoleid(), id));
           return 2;
         }
 
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
       }
     }
     else if (count <= 0 || ((mgb != null && req.getP4() == 99) ? mgb.getBd_num() : mgb.getNum()) < count) {
	     
	      flag = false;
	       RequestProcess.sendMsgBox(rps, "输入数量不正确");
	     }
	    else {
	      
	       flag = false;
	       RequestProcess.sendMsgBox(rps, "您没有这个物品");
	    } 
	    if (flag)
	     {
	       rps.bufHT.put(Integer.valueOf(600), gpPack);
	     }
	      return 1;
  }
 
   public static int send_item_use_goods_jnbook_sel_fj(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(2020);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (SanGuoUtil.SYS_IS_BUSY) {
       RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
       return 1;
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if ((mgb != null) && (gid >= 131) && (gid <= 135)||(gid >= 508) && (gid <= 512))
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("使用" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果:" + mgb.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("自身");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("选择");
       gpibean.setAct_id(2021);
       gpibean.setP1(gid);
       gpibean.setP2(-9);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       int book_lvl = mgb.getId() - 131 + 1;
 
       ArrayList list2 = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
       ArrayList list = new ArrayList();
 
       for (int i = 0; i < list2.size(); i++)
       {
         ArrayList fj_skill_list = SkillLogic.getCortegeAllSkill(((CortegeBean)list2.get(i)).getId());
 
         for (int j = 0; j < fj_skill_list.size(); j++)
         {
           UserSkill cortegeskill = (UserSkill)fj_skill_list.get(j);
           if ((cortegeskill != null) && ((cortegeskill.getEffecttype() == 0) || (book_lvl == 5)))
           {
             list.add((CortegeBean)list2.get(i));
             break;
           }
         }
       }
 
       int N = 0;
       if (list.size() % 100 > 0)
       {
         N = list.size() / 100;
         N++;
       }
       else
       {
         N = list.size() / 100;
       }
 
       int pageid = req.getP5();
       if (pageid >= N)
       {
         pageid = 0;
       }
       if (N > 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(2020);
         gpibean.setP1(gid);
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
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(bean.getName() + "(" + bean.getLvl() + "级)");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择");
           gpibean.setAct_id(2021);
           gpibean.setP1(gid);
           gpibean.setP2(bean.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
       }
 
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
 
   public static int send_item_use_goods_jnbook(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
 
     int cid = req.getP2();
     int backtype = req.getP3();
 
     int pageid = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(2021);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(2020);
 
     gpPack.setRtn_p1(gid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (SanGuoUtil.SYS_IS_BUSY) {
       RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
       return 1;
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if ((mgb != null) && (gid >= 131) && (gid <= 135)||(gid >= 508) && (gid <= 512))
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("使用" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果:" + mgb.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("特效：给仙宠使用效果为2倍，给散仙使用为1.5倍");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       int book_lvl=0;
       if( mgb.getId()>=131&& mgb.getId()<=135)
        book_lvl = mgb.getId() - 131 + 1;
       else
    	   book_lvl = mgb.getId() - 508 + 1; 
       if (cid == -9)
       {
         ArrayList list2 = SkillLogic.getRoleSkillAll(ses.getRoleid());
 
         ArrayList list = new ArrayList();
 
         for (int i = 0; i < list2.size(); i++)
         {
           if ((((UserSkill)list2.get(i)).getGrade() == book_lvl) || ((((UserSkill)list2.get(i)).getEffecttype() == 1) && (book_lvl == 5))) {
             list.add((UserSkill)list2.get(i));
           }
         }
         int N = 0;
         if (list.size() % 100 > 0)
         {
           N = list.size() / 100;
           N++;
         }
         else
         {
           N = list.size() / 100;
         }
 
         if (pageid >= N)
         {
           pageid = 0;
         }
         if (N > 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("更多");
           gpibean.setAct_id(2021);
           gpibean.setP1(gid);
           gpibean.setP2(cid);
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
             UserSkill bean = (UserSkill)list.get(i);
             if (bean.getEffecttype() == 0)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(bean.getName() + "(" + bean.getGrade() + "级)");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("选择");
               gpibean.setAct_id(2009);
               gpibean.setP1(gid);
               gpibean.setP2(cid);
               gpibean.setP3(bean.getSkillid());
               gpibean.setP4(9);
               gpibean.setP5(2021);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
             else if (book_lvl == 5)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(bean.getName() + "(化境)");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("选择");
               gpibean.setAct_id(2009);
               gpibean.setP1(gid);
               gpibean.setP2(cid);
               gpibean.setP3(bean.getSkillid());
               gpibean.setP4(9);
               gpibean.setP5(2021);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
             i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您目前没有" + book_lvl + "级技能");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
       else
       {
         CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
         ArrayList fj_skill_list = SkillLogic.getCortegeAllSkill(cid);
 
         boolean hasDis = false;
 
         if ((cb != null) && (fj_skill_list.size() > 0))
         {
           for (int i = 0; i < fj_skill_list.size(); i++)
           {
             UserSkill fj_skill = (UserSkill)fj_skill_list.get(i);
             if ((fj_skill.getGrade() == book_lvl) || ((fj_skill.getEffecttype() == 1) && (book_lvl == 5)))
             {
               if (fj_skill.getEffecttype() == 0)
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent(fj_skill.getName() + "(" + fj_skill.getGrade() + "级)");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("选择");
                 gpibean.setAct_id(2009);
                 gpibean.setP1(gid);
                 gpibean.setP2(cid);
                 gpibean.setP3(fj_skill.getSkillid());
                 gpibean.setP4(9);
                 gpibean.setP5(2021);
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
 
                 hasDis = true;
               }
               else if ((fj_skill.getEffecttype() == 1) && (book_lvl == 5))
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent(fj_skill.getName() + "(化境)");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("选择");
                 gpibean.setAct_id(2009);
                 gpibean.setP1(gid);
                 gpibean.setP2(cid);
                 gpibean.setP3(fj_skill.getSkillid());
                 gpibean.setP4(9);
                 gpibean.setP5(2021);
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
 
                 hasDis = true;
               }
             }
           }
 
           if (!hasDis)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("您的仙宠" + cb.getName() + "目前没有" + book_lvl + "级技能.");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
         }
         else if (cb == null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您没有这个仙宠");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您的仙宠" + cb.getName() + "目前没有" + book_lvl + "级技能");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
 
     }
     else
     {
       if (backtype == 1)
       {
         req.setP1(4);
         req.setP2(0);
         req.setP3(0);
         req.setP4(0);
         req.setP5(0);
         RequestMyArticle.send_item_myphysic(req, rps, ses);
         return 1;
       }
 
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_use_goods_jnbook_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int cid = req.getP2();
     int skillid = req.getP3();
     int qr = req.getP4();
     int lastpage = req.getP5();
     int count = 0;
     try {
       count = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
 
     gpPack.setPage_id(2022);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((count <= 0) || (count > 10)) {
       RequestProcess.sendMsgBox(rps, "输入错误,请重新输入");
       return 1;
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if ((mgb != null) && 
       (count > mgb.getNum())) {
       RequestProcess.sendMsgBox(rps, "数量不足,请重新输入");
       return 1;
     }
 
     UserSkill skillbean = null;
     int book_lvl = 1;
     int r = 0;
     if (mgb != null)
     {
       if (cid == -9)
       {
         skillbean = SkillLogic.getUserSkillBySkillid(ses.getRoleid(), skillid);
       }
       else
       {
         skillbean = SkillLogic.getCortegeSkillBySkillid(cid, skillid);
       }
 
       CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
       if(mgb.getId()>=131&&mgb.getId()<=135)
       book_lvl = mgb.getId() - 131 + 1;
       else
    	   book_lvl = mgb.getId() - 508 + 1;
       if ((qr == 9) && (mgb != null) && (skillbean != null) && ((skillbean.getEffecttype() == 0) || (book_lvl == 5)) && (gid >= 131) && (gid <= 135)||(gid >= 508) && (gid <= 512) && (
         (cid == -9) || (cb != null)))
       {
         if ((book_lvl == skillbean.getGrade()) || ((skillbean.getEffecttype() == 1) && (book_lvl == 5)))
         {
           r = HouseLogic.do_use_JNBook(ses.getSid(), ses.getRoleid(), gid, cid, skillid, count);
         }
       }
 
     }
     if (mgb != null && skillbean != null && (skillbean.getEffecttype() == 0 || book_lvl == 5) && gid >= 131 && gid <= 135||gid >= 508 && gid <= 512) {
         
         gpPack.setTitle(mgb.getName());
         
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("使用" + mgb.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
         if (qr == 9)
         {
           switch (r) {
             
             case -7:
            	 RequestProcess.sendMsgBox(rps, "您所选的技能当前熟练度已满,不需要使用" + mgb.getName());
               break;
             case -9:
            	 RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
               break;
             
             default:
               if (r > 0) {
                 if (skillbean.getEffecttype() == 1) {
                   if (cid == -9) {
                	   RequestProcess.sendMsgBox(rps, "您的化境技能" + skillbean.getName() + "已提高" + r + "熟练度，现熟练度为" + (skillbean.getUseCount() + r));
                     break;
                   } 
                   RequestProcess.sendMsgBox(rps, "化境技能" + skillbean.getName() + "已提高" + r + "熟练度，现熟练度为" + (skillbean.getUseCount() + r));
                   break;
                 } 
                 if (cid == -9) {
                	 RequestProcess.sendMsgBox(rps, "您的" + skillbean.getGrade() + "级技能" + skillbean.getName() + "已提高" + r + "熟练度，现熟练度为" + (skillbean.getUseCount() + r));
                   break;
                 } 
                 RequestProcess.sendMsgBox(rps, skillbean.getGrade() + "级技能" + skillbean.getName() + "已提高" + r + "熟练度，现熟练度为" + (skillbean.getUseCount() + r));
               } 
               break;
           } 
         }
       } else {
         RequestProcess.sendMsgBox(rps, "您没有这个物品");
       } 
       mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
       if (r == 1 && mgb.getNum() < 2)
       {
         return 2;
       }
       if (mgb == null)
       {
         return 2;
       }
       return 3;
     }     
 
   public static int send_item_use_goods_play_jys(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int qr = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(2023);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gid = 141;
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if ((mgb != null) && (gid == 141) && (mgb.getNum() > 0))
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("使用" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (qr == 9)
       {
         User.increateRoleExp(ses.getRoleid(), 2000);
         User.playerUpgrade(ses.getSid());
         User.reloadUserRole(ses.getRoleid());
         flag = false;
         RequestProcess.sendMsgBox(rps, "使用成功!增加2000经验");
         req.setP1(gid);
         req.setP2(0);
         return 2;
       }
 
       if (qr == 19)
       {
         TempLogic.userAddGold(ses.getRoleid(), 10, 99, 0, 0);
         flag = false;
         RequestProcess.sendMsgBox(rps, "使用成功!增加10金砖");
 
         req.setP1(gid);
         req.setP2(0);
         return 2;
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("增加自身经验");
       gpibean.setAct_id(2023);
       gpibean.setP1(gid);
       gpibean.setP2(9);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("增加仙宠经验");
       gpibean.setAct_id(2024);
       gpibean.setP1(gid);
       gpibean.setP2(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("增加技能熟练度");
       gpibean.setAct_id(2025);
       gpibean.setP1(gid);
       gpibean.setP2(9);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("增加金砖");
       gpibean.setAct_id(2023);
       gpibean.setP1(gid);
       gpibean.setP2(19);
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
 
   public static int send_item_use_goods_play_jys_fjsel(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int type = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(2024);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(2023);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if ((mgb != null) && (mgb.getNum() == 1) && (gid == 141))
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("使用" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       ArrayList list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
       int N = 0;
       if (list.size() % 150 > 0)
       {
         N = list.size() / 150;
         N++;
       }
       else
       {
         N = list.size() / 150;
       }
 
       int pageid = req.getP5();
       if (pageid >= N)
       {
         pageid = 0;
       }
       if (N > 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(2024);
         gpibean.setP1(gid);
         gpibean.setP2(type);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int pAGE_COUNT = 150;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() > 0)
       {
         int i = start;
         do {
           CortegeBean bean = (CortegeBean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(bean.getLvl() + "级" + bean.getName() + "(" + NPCLogic.getNpcSort(bean.getSort()).getName() + ")");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择");
           gpibean.setAct_id(2026);
           gpibean.setP1(gid);
           gpibean.setP2(bean.getId());
           gpibean.setP3(type);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
       }
 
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
 
   public static int send_item_use_goods_play_jnbook_sel_fj(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int qr = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(2025);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(2023);
 
     gpPack.setRtn_p1(gid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if ((mgb != null) && (gid == 141))
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("使用" + mgb.getName() + "技能熟练度");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("自身");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("选择");
       gpibean.setAct_id(2027);
       gpibean.setP1(gid);
       gpibean.setP2(-9);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       int book_lvl = mgb.getId() - 131 + 1;
 
       ArrayList list2 = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
       ArrayList list = new ArrayList();
 
       for (int i = 0; i < list2.size(); i++)
       {
         if (SkillLogic.getCortegeSkillID(((CortegeBean)list2.get(i)).getId()) != null)
         {
           list.add((CortegeBean)list2.get(i));
         }
       }
 
       int N = 0;
       if (list.size() % 100 > 0)
       {
         N = list.size() / 100;
         N++;
       }
       else
       {
         N = list.size() / 100;
       }
 
       int pageid = req.getP5();
       if (pageid >= N)
       {
         pageid = 0;
       }
       if (N > 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(2025);
         gpibean.setP1(gid);
         gpibean.setP2(qr);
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
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(bean.getName() + "(" + bean.getLvl() + "级)");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择");
           gpibean.setAct_id(2027);
           gpibean.setP1(gid);
           gpibean.setP2(bean.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
       }
 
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
 
   public static int send_item_use_goods_play_fj_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int gid = req.getP1();
     int cid = req.getP2();
     int type = req.getP3();
 
     CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if ((mgb != null) && (mgb.getNum() == 1) && (gid == 141))
     {
       if (cortege != null)
       {
         cortege.setExp(cortege.getExp() + 2000);
 
         int hp = cortege.getHp(); int mp = cortege.getMp();
 
         int lvl = SanGuoLogic.getLvlByCurExp(cortege.getExp());
         if (lvl > cortege.getLvl())
         {
           float czl = 0.0F;
           if (cortege.getLvl() < 20)
             czl = cortege.getCzl() - 0.2F;
           else if ((cortege.getLvl() >= 20) && (cortege.getLvl() < 50)) {
             czl = cortege.getCzl() - 0.1F;
           }
           hp = Formulary.calcNpcMaxHp(cortege.getId(), cortege.getLvl() + 1, cortege.getHp_p() + 1, czl, cortege.getHp_ini());
           mp = Formulary.calcNpcMaxMp(cortege.getLvl() + 1, cortege.getMp_p() + 1, czl, cortege.getMp_ini());
 
           int upLvl = lvl - cortege.getLvl();
           for (int i = 0; i < upLvl; i++)
           {
             cortege.setAttpoint(cortege.getAttpoint() + 4);
             cortege.setAp_p(cortege.getAp_p() + 1);
             cortege.setSp_p(cortege.getSp_p() + 1);
             cortege.setHp_p(cortege.getHp_p() + 1);
             cortege.setMp_p(cortege.getMp_p() + 1);
 
             if (cortege.getMqd() + 100 > 200000)
             {
               cortege.setMqd(200000);
             }
             else
             {
               cortege.setMqd(cortege.getMqd() + 100);
             }
           }
 
         }
 
         CortegeLogic.cortegeUpLvl(cortege.getId(), cortege.getAttpoint(), mp, hp, cortege.getAp_p(), cortege.getSp_p(), cortege.getHp_p(), cortege.getMp_p(), lvl, cortege.getExp(), cortege
           .getMqd());
 
         CortegeLogic.terminateCortegeList(ses.getRoleid());
 
         RequestProcess.sendMsgBox(rps, "使用成功,仙宠增加2000经验.");
         req.setP1(gid);
         req.setP2(type);
         return 2;
       }
 
       RequestProcess.sendMsgBox(rps, "选择仙宠错误");
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
 
     return 1;
   }
 
   public static int send_item_use_goods_play_jnbook(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int cid = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(2027);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(2025);
 
     gpPack.setRtn_p1(gid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if ((mgb != null) && (gid == 141))
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("使用" + mgb.getName() + "-技能熟练度");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       int book_lvl = mgb.getId() - 131 + 1;
 
       if (cid == -9)
       {
         ArrayList list = SkillLogic.getRoleSkillAll(ses.getRoleid());
 
         int N = 0;
         if (list.size() % 100 > 0)
         {
           N = list.size() / 100;
           N++;
         }
         else
         {
           N = list.size() / 100;
         }
 
         int pageid = req.getP5();
         if (pageid >= N)
         {
           pageid = 0;
         }
         if (N > 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("更多");
           gpibean.setAct_id(2027);
           gpibean.setP1(gid);
           gpibean.setP2(cid);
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
             UserSkill bean = (UserSkill)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(bean.getName() + "(" + bean.getGrade() + "级)");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("选择");
             gpibean.setAct_id(2028);
             gpibean.setP1(gid);
             gpibean.setP2(cid);
             gpibean.setP3(bean.getSkillid());
             gpibean.setP4(9);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您目前没有" + book_lvl + "级技能");
         }
 
       }
       else
       {
         CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
         UserSkill fj_skill = SkillLogic.getCortegeSkillID(cid);
 
         if ((cb != null) && (fj_skill != null))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(fj_skill.getName() + "(" + fj_skill.getGrade() + "级)");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择");
           gpibean.setAct_id(2028);
           gpibean.setP1(gid);
           gpibean.setP2(cid);
           gpibean.setP3(fj_skill.getSkillid());
           gpibean.setP4(9);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else if (cb == null)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您没有这个仙宠");
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的仙宠" + cb.getName() + "目前没有" + book_lvl + "级技能");
         }
       }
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
 
   public static int send_item_use_goods_play_jnbook_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int cid = req.getP2();
     int skillid = req.getP3();
     int qr = req.getP4();
     int count = 0;
     try {
       count = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException) {
     }
     boolean flag = true;
 
     gpPack.setPage_id(2028);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(2027);
 
     gpPack.setRtn_p1(gid);
     gpPack.setRtn_p2(cid);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((count <= 0) || (count > 10)) {
       RequestProcess.sendMsgBox(rps, "输入错误,请重新输入");
       return 1;
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if ((mgb != null) && 
       (count > mgb.getNum())) {
       RequestProcess.sendMsgBox(rps, "数量不足,请重新输入");
       return 1;
     }
 
     UserSkill skillbean = null;
     if (cid == -9)
     {
       skillbean = SkillLogic.getUserSkillBySkillid(ses.getRoleid(), skillid);
     }
     else
     {
       skillbean = SkillLogic.getCortegeSkillBySkillid(cid, skillid);
     }
 
     CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
 
     int r = 0;
 
     if ((qr == 9) && (mgb != null) && (skillbean != null) && (gid == 141) && ((cid == -9) || (cb != null)))
     {
       int book_gid = skillbean.getGrade() + 131 - 1;
 
       Goods_Logic.userAddGoods(ses.getRoleid(), book_gid, -1, 2);
 
       r = HouseLogic.do_use_JNBook(ses.getSid(), ses.getRoleid(), book_gid, cid, skillid, count);
     }
     if (mgb != null && skillbean != null && gid == 141) {
         gpPack.setTitle(mgb.getName());
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("使用" + mgb.getName() + "-技能熟练度");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
         if (qr == 9)
         {
           switch (r) {
             case 1:
               if (cid == -9) {
                 flag = false;
                 RequestProcess.sendMsgBox(rps, "您的" + skillbean.getGrade() + "级技能" + skillbean.getName() + "已提高100熟练度，现熟练度为" + (skillbean.getUseCount() + 100));
                 break;
               } 
               flag = false;
               RequestProcess.sendMsgBox(rps, skillbean.getGrade() + "级技能" + skillbean.getName() + "已提高100熟练度，现熟练度为" + (skillbean.getUseCount() + 100));
               break;
             case -9:
               flag = false;
               RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
               break;
           } 
         }
       } else {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您没有这个物品");
       } 
       if (flag)
       {
         rps.bufHT.put(Integer.valueOf(600), gpPack);
       }
       return 1;
     }
 
   public static int send_item_use_goods_fjxf(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int backtype = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(2029);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (backtype == 1)
     {
       gpPack.setRtn_act_id(1009);
     }
 
     if (SanGuoUtil.SYS_IS_BUSY) {
       RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
       return 1;
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if ((mgb != null) && (gid >= 147) && (gid <= 149)||(gid==505)||(gid==506)||(gid==507))
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("使用" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       ArrayList<CortegeBean> list2 = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
       ArrayList list = new ArrayList();
       for (CortegeBean bean : list2)
       {
         if ((mgb.getId() == 147) && (bean.getLvl() >= 0) && (bean.getLvl() < 41))
         {
           if (bean.getSort() >= 2 && bean.getSort() <= 5)
           {
             list.add(bean);
           }
 
         }
         else if ((mgb.getId() == 148) && (bean.getLvl() > 40) && (bean.getLvl() < 71))
         {
        	 if (bean.getSort() >= 2 && bean.getSort() <= 5)
           {
             list.add(bean);
           }
         }
         else if ((mgb.getId() == 149) && (bean.getLvl() > 70) && (bean.getLvl() < User.getFJLvlLimit(bean.getRoletype())))
         {
        	 if (bean.getSort() >= 2 && bean.getSort() <= 5)
           {
             list.add(bean);
           }
         }
         else if ((mgb.getId() == 505) && (bean.getLvl() >=0) && (bean.getLvl() < 41))
         {
        	 if (bean.getSort() >= 2 && bean.getSort() <= 5)
           {
             list.add(bean);
           }
         }
         else if ((mgb.getId() == 506) && (bean.getLvl() > 40) && (bean.getLvl() < 71))
         {
        	 if (bean.getSort() >= 2 && bean.getSort() <= 5)
           {
             list.add(bean);
           }
         }
         else if ((mgb.getId() == 507) && (bean.getLvl() > 70) && (bean.getLvl() < User.getFJLvlLimit(bean.getRoletype())))
         {
        	 if (bean.getSort() >= 2 && bean.getSort() <= 5)
           {
             list.add(bean);
           }
         }
       }
 
       if (list.size() == 0)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您没有可使用这个物品的仙宠");
       }
       else
       {
         int N = 0;
         if (list.size() % 100 > 0)
         {
           N = list.size() / 100;
           N++;
         }
         else
         {
           N = list.size() / 100;
         }
 
         int pageid = req.getP5();
         if (pageid >= N)
         {
           pageid = 0;
         }
         if (N > 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("更多");
           gpibean.setAct_id(2029);
           gpibean.setP1(gid);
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
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(bean.getLvl() + "级" + bean.getName() + "(" + NPCLogic.getNpcSort(bean.getSort()).getName() + ")");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("选择");
             gpibean.setAct_id(2010);
             gpibean.setP1(gid);
             gpibean.setP2(bean.getId());
             gpibean.setP3(9);
             gpibean.setP4(backtype);
             gpibean.setP5(2029);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
         }
 
       }
 
     }
     else
     {
       if (backtype == 1)
       {
         flag = false;
         req.setP1(4);
         req.setP2(0);
         RequestMyArticle.send_item_myphysic(req, rps, ses);
         return 1;
       }
 
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_use_goods_fjxf_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int gid = req.getP1();
     int cid = req.getP2();
     int qr = req.getP3();
     int lasetpage = req.getP5();
     int count = 0;
     try {
       count = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException) {
     }
     boolean flag = true;
 
     if ((count <= 0) || (count > 10)) {
       RequestProcess.sendMsgBox(rps, "输入错误,请重新输入");
       return 1;
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
 
     if ((mgb != null) && 
       (count > mgb.getNum())) {
       RequestProcess.sendMsgBox(rps, "数量不足,请重新输入");
       return 1;
     }
 
     int r = 0;
     int cb_lvl = cb.getLvl();
     int cb_exp = cb.getExp();
     int user_lvl = User.getLvl(ses.getSid());
     int add_exp = 0;
     int lvl_up = 0;
     int use_lvl = 0;
 
     int hdjb = 0;
     boolean hdqj = false;
     if ((qr == 9) && (mgb != null) && (cb != null) && (gid >= 147)  && (gid <= 149||(gid==505)||(gid==506)||(gid==507)))
     {
       VipRoleInfo vip = null;
       if (cb_lvl < 71) {
         vip = VipLogic.getUserVipInfo(ses.getRoleid());
       }
       boolean nomal = true;
       if (vip != null) {
         nomal = false;
         if ((vip.getLevel() >= 1) && (vip.getLevel() < 4) && (cb_lvl > 30))
           nomal = true;
         else if ((vip.getLevel() == 5) && (cb_lvl > 40))
           nomal = true;
         else if ((vip.getLevel() == 6) && (cb_lvl > 50))
           nomal = true;
         else if ((vip.getLevel() == 7) && (cb_lvl > 60))
           nomal = true;
         else if ((vip.getLevel() == 8) && (cb_lvl > 70))
           nomal = true;
       }
       else {
         nomal = true;
       }
       if ((User.getTransformTimes(User.getRoleType(ses.getSid())) == User.getTransformTimes(cb.getRoletype())) && (cb_lvl > user_lvl + 10) && (nomal))
       {
         r = 11;
       }
       if ((User.getTransformTimes(User.getRoleType(ses.getSid())) < User.getTransformTimes(cb.getRoletype())) && (nomal))
       {
         r = 11;
       }
       else if (User.isFight(ses.getSid()))
       {
         r = 21;
       }
       else
       {
         if ((HouseLogic.Has_XFBOOK_DUB) || (FunctionSettingLogic.getHDStateFromMaster(118)))
         {
           hdqj = true;
           hdjb = HouseLogic.getGQ60_UseXFBookCount(cid);
         }
 
         if (((mgb.getId() == 147||mgb.getId() == 505) && (cb.getLvl() >= 0) && (cb.getLvl() < 41)) || 
           ((mgb.getId() == 148||mgb.getId() == 506) && (cb.getLvl() > 40) && (cb.getLvl() < 71)) || (
           (mgb.getId() == 149||mgb.getId() == 507) && (cb.getLvl() > 70) && (cb.getLvl() < User.getFJLvlLimit(cb.getRoletype()))))
         {
           if ((hdqj) && (hdjb < 20))
           {
             if (mgb.getId() == 147||mgb.getId() == 505) {
               if (cb.getSort() == 4)
               {
                 add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 150 * 2;
               }
               else if (cb.getSort() == 3)
               {
                 add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 100 * 2;
               }
               else if (cb.getSort() == 2)
               {
                 add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 50 * 2;
               }
               else if (cb.getSort() == 5)
               {
                 add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 200 * 2;
               }
             }
             else if (mgb.getId() == 148||mgb.getId() == 506) {
               if (cb.getSort() == 4)
               {
                 add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 225 * 2;
               }
               else if (cb.getSort() == 3)
               {
                 add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 150 * 2;
               }
               else if (cb.getSort() == 2)
               {
                 add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 75 * 2;
               }
               else if (cb.getSort() == 5)
               {
                 add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 300 * 2;
               }
             } else if (mgb.getId() == 149||mgb.getId() == 507) {
               if (cb.getSort() == 4)
               {
                 add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 300 * 2;
               }
               else if (cb.getSort() == 3)
               {
                 add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 200 * 2;
               }
               else if (cb.getSort() == 2)
               {
                 add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 100 * 2;
               }
               else if (cb.getSort() == 5)
               {
                 add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 400 * 2;
               }
 
             }
 
           }
           else if (mgb.getId() == 147||mgb.getId() == 505) {
             if (cb.getSort() == 4)
             {
               add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 150;
             }
             else if (cb.getSort() == 3)
             {
               add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 100;
             }
             else if (cb.getSort() == 2)
             {
               add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 50 ;
             }
             else if (cb.getSort() == 5)
             {
               add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 200;
             }
           }
           else if (mgb.getId() == 148||mgb.getId() == 506) {
             if (cb.getSort() == 4)
             {
               add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 225;
             }
             else if (cb.getSort() == 3)
             {
               add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 150;
             }
             else if (cb.getSort() == 2)
             {
               add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 75;
             }
             else if (cb.getSort() == 5)
             {
               add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 300;
             }
           }
           else if (mgb.getId() == 149||mgb.getId() == 507) {
             if (cb.getSort() == 4)
             {
               add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 300;
             }
             else if (cb.getSort() == 3)
             {
               add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 200;
             }
             else if (cb.getSort() == 2)
             {
               add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 100;
             }
             else if (cb.getSort() == 5)
             {
               add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 400;
             }
           }
 
           if (hdqj)
           {
             if (hdjb + count > SanGuoUtil.fjxfs_count_limit)
             {
               int yxCount = SanGuoUtil.fjxfs_count_limit - hdjb;
               int add_yx_exp = add_exp * yxCount;
 
               int add_wx_exp = getStandarExp(mgb, cb) * (count - yxCount);
 
               add_exp = add_yx_exp + add_wx_exp;
             } else {
               add_exp *= count;
             }
           }
           else {
             add_exp *= count;
           }
           cb.setExp(cb.getExp() + add_exp);
           int hp = cb.getHp(); int mp = cb.getMp();
 
           int lvl = SanGuoLogic.getLvlByCurExp(cb.getExp());
 
           if (lvl < 71) {
             vip = VipLogic.getUserVipInfo(ses.getRoleid());
           }
           nomal = true;
           if (vip != null) {
             nomal = false;
             if ((vip.getLevel() >= 1) && (vip.getLevel() < 5) && (lvl > 30))
               nomal = true;
             else if ((vip.getLevel() == 5) && (lvl > 40))
               nomal = true;
             else if ((vip.getLevel() == 6) && (lvl > 50))
               nomal = true;
             else if ((vip.getLevel() == 7) && (lvl > 60))
               nomal = true;
             else if ((vip.getLevel() == 8) && (lvl > 70))
               nomal = true;
           }
           else {
             nomal = true;
           }
 
           if (((mgb.getId() == 147) && (lvl > 41))||
        		   ((mgb.getId() == 505) && (lvl > 41)) || 
        		   ((mgb.getId() == 148) && (lvl > 71)) || 
        		   ((mgb.getId() == 506) && (lvl > 71)) || 
        		   ((mgb.getId() == 507) && (lvl > User.getFJLvlLimit(cb.getRoletype()))) || 
        		   ((mgb.getId() == 149) && (lvl > User.getFJLvlLimit(cb.getRoletype())))) {
             r = 6;
           } else if ((User.getTransformTimes(User.getRoleType(ses.getSid())) == 0) && (lvl > user_lvl + 10) && (nomal)) {
             r = 11;
           } else {
             if (lvl > cb.getLvl())
             {
               lvl_up = lvl - cb.getLvl();
               use_lvl = lvl;
               if ((cb.getSort() == 5) && (
                 (cb.getLvl() == 20) || (cb.getLvl() == 50))) {
                 cb.setCzl(cb.getCzl() + 0.1F);
               }
 
               float czl = 0.0F;
               if (cb.getLvl() < 20)
                 czl = cb.getCzl() - 0.2F;
               else if ((cb.getLvl() >= 20) && (cb.getLvl() < 50)) {
                 czl = cb.getCzl() - 0.1F;
               }
               hp = Formulary.calcNpcMaxHp(cb.getId(), cb.getLvl() + (lvl - cb.getLvl()), cb.getHp_p() + (lvl - cb.getLvl()), cb.getCzl(), cb.getHp_ini());
               mp = Formulary.calcNpcMaxMp(cb.getLvl() + (lvl - cb.getLvl()), cb.getMp_p() + (lvl - cb.getLvl()), cb.getCzl(), cb.getMp_ini());
 
               int upLvl = lvl - cb.getLvl();
               for (int i = 0; i < upLvl; i++)
               {
                 cb.setAttpoint(cb.getAttpoint() + 4);
                 cb.setAp_p(cb.getAp_p() + 1);
                 cb.setSp_p(cb.getSp_p() + 1);
                 cb.setHp_p(cb.getHp_p() + 1);
                 cb.setMp_p(cb.getMp_p() + 1);
 
                 if (cb.getMqd() + 100 > 200000)
                 {
                   cb.setMqd(200000);
                 }
                 else
                 {
                   cb.setMqd(cb.getMqd() + 100);
                 }
               }
 
               SiteBean site = User.getUserCurSite(ses.getSid());
               RequestProcess.process_SEND_MAP_CORTEGE(req, rps, ses, site);
             }
 
             if (Goods_Logic.userAddGoods(ses.getRoleid(), gid, -count, 2) == 1) {
               CortegeLogic.cortegeUpLvl(cb.getId(), cb.getAttpoint(), mp, hp, cb.getAp_p(), cb.getSp_p(), cb.getHp_p(), cb.getMp_p(), lvl, cb.getExp(), cb.getMqd());
 
               CortegeLogic.terminateCortegeList(ses.getRoleid());
 
               if (hdqj)
               {
                 HouseLogic.addUseXFBookCount(cid, count);
               }
 
               r = 1;
             } else {
               r = 9;
             }
           }
         }
         else
         {
           r = 5;
         }
       }
     }
     if ((mgb != null) && (cb != null))
     {
       if (r == 1)
       {
         int lvl = SanGuoLogic.getLvlByCurExp(cb_exp + add_exp);
         int upLvl = lvl - cb_lvl;
 
         if (hdjb + count > 20)
           hdjb = 20;
         else {
           hdjb += count;
         }
         if ((hdqj) && (hdjb < 21))
         {
           if (upLvl > 0)
           {
             flag = false;
             String newstr = new String();
 
             newstr = "仙宠增加经验值" + r + ",级别提升" + upLvl + "级!";
             String str = "";
             if (20 - hdjb != 0) {
               str = mgb.getName() + "使用成功,仙宠" + cb.getName() + "增加经验值" + add_exp + ",级别提升至" + lvl + "级,此仙宠今日还可享受双倍金丹效果" + (20 - hdjb) + "次";
             }
             else {
               str = mgb.getName() + "使用成功,仙宠" + cb.getName() + "增加经验值" + add_exp + ",级别提升至" + lvl + "级";
             }
             RequestProcess.sendMsgBox(rps, str);
           }
           else
           {
             flag = false;
             String str = "";
             if (20 - hdjb != 0) {
               str = mgb.getName() + "使用成功,仙宠" + cb.getName() + "增加经验值" + add_exp + "此仙宠今日还可享受双倍金丹效果" + (20 - hdjb) + "次";
             }
             else {
               str = mgb.getName() + "使用成功,仙宠" + cb.getName() + "增加经验值" + add_exp;
             }
             RequestProcess.sendMsgBox(rps, str);
           }
           if (((mgb.getId() == 147) && (use_lvl >= 41)) || 
        		   ((mgb.getId() == 505) && (lvl > 41))||
             ((mgb.getId() == 148) && (use_lvl >= 71)) ||((mgb.getId() == 506) && (use_lvl >= 71))|| 
             ((mgb.getId() == 507) && (use_lvl >= User.getFJLvlLimit(cb.getRoletype())))||
             ((mgb.getId() == 149) && (use_lvl >= User.getFJLvlLimit(cb.getRoletype()))))
           {
             flag = false;
             req.setP1(4);
             req.setP2(0);
             req.setP3(0);
             req.setP4(0);
             req.setP5(0);
             RequestMyArticle.send_item_myphysic(req, rps, ses);
             return 1;
           }
 
           send_item_use_xfs_goods_num(req, rps, ses);
           return 1;
         }
 
         if (upLvl > 0)
         {
           flag = false;
 
           String str = mgb.getName() + "使用成功,仙宠" + cb.getName() + "增加经验值" + add_exp + ",级别提升至" + lvl + "级";
           RequestProcess.sendMsgBox(rps, str);
         }
         else
         {
           flag = false;
           String str = mgb.getName() + "使用成功,仙宠" + cb.getName() + "增加经验值" + add_exp;
           RequestProcess.sendMsgBox(rps, str);
         }
 
         if (((mgb.getId() == 147) && (use_lvl >= 41)) || 
        		 ((mgb.getId() == 505) && (lvl > 41))||
        		 ((mgb.getId() == 506) && (lvl > 71))||
           ((mgb.getId() == 148) && (use_lvl >= 71)) || 
           ((mgb.getId() == 507) && (use_lvl >= User.getFJLvlLimit(cb.getRoletype())))||
           ((mgb.getId() == 149) && (use_lvl >= User.getFJLvlLimit(cb.getRoletype()))))
         {
           flag = false;
           req.setP1(4);
           req.setP2(0);
           req.setP3(0);
           req.setP4(0);
           req.setP5(0);
           RequestMyArticle.send_item_myphysic(req, rps, ses);
           return 1;
         }
 
         send_item_use_xfs_goods_num(req, rps, ses);
         return 1;
       }
 
       if (r == 5)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您所选择的仙宠与金丹不对应");
       }
       else if (r == 6)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "输入错误,请重新输入");
       } else if (r == 9) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "操作太快了,请稍后再试");
       }
       else if (r == 11)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您所选择的仙宠已高于您10级,不能再使用金丹");
       }
       else if (r == 21)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "战斗中无法使用物品");
       }
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
       send_item_use_xfs_goods_num(req, rps, ses);
     }
     return 1;
   }
 
   public static int send_item_use_goods_stone_ys_a(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(2031);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (SanGuoUtil.SYS_IS_BUSY) {
       RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
       return 1;
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if (mgb != null)
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("使用" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (gid == 154)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("砸开" + mgb.getName() + "可获得4至7级宝石,需要消耗一个原石宝锤");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (gid == 155)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("砸开" + mgb.getName() + "可获得5至8级宝石,需要消耗一个精石宝锤");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (gid == 156)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("砸开" + mgb.getName() + "可获得7至10级宝石,需要消耗一个灵石宝锤");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定使用");
       gpibean.setAct_id(2032);
       gpibean.setP1(gid);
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
  
   public static int send_item_use_goods_stone_ys(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(2032);
 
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
 
     if (SanGuoUtil.SYS_IS_BUSY) {
       RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
       return 1;
     }
     if (ses.getAttribute("LAST_USE_GOODS_STONE_TIME") != null) {
       long time = ((Long)ses.getAttribute("LAST_USE_GOODS_STONE_TIME")).longValue();
       if (System.currentTimeMillis() - time < 3000L) {
         RequestProcess.sendMsgBox(rps, 3L - (System.currentTimeMillis() - time) / 1000L + "秒后才可继续使用!");
         return 1;
       }
 
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if (mgb != null)
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("使用" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       int qzsid = 0;
       String qzname = "";
       if (gid == 154)
       {
         qzsid = 157;
         qzname = "原石宝锤";
       }
       else if (gid == 155)
       {
         qzsid = 158;
         qzname = "精石宝锤";
       }
       else if (gid == 156)
       {
         qzsid = 159;
         qzname = "灵石宝锤";
       }
      
 
       MyGoodsBean qzb = Goods_Logic.getMyGoods(ses.getRoleid(), qzsid);
 
       if ((qzb != null) && (qzb.getNum() > 0))
       {
         if (Goods_Logic.userAddGoods(ses.getRoleid(), qzsid, -1, 2) != 1) {
           RequestProcess.sendMsgBox(rps, "您没有" + qzname + "这个物品");
           return 1;
         }
         if (Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2) != 1) {
           RequestProcess.sendMsgBox(rps, "您没有" + mgb.getName() + "这个物品");
           return 1;
         }
 
         StoneBean sbean = null;
         Random rnd = new Random();
         int r_int = rnd.nextInt(100);
         int next_lvl = 0;
 
         if (gid == 154)
         {
           if (r_int < 40)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 4, 5);
           }
           else if (r_int < 70)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 5, 5);
           }
           else if (r_int < 90)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 6, 5);
           }
           else
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 7, 5);
           }
           ses.setAttribute("LAST_USE_GOODS_STONE_TIME", Long.valueOf(System.currentTimeMillis()));
         }
         else if (gid == 155)
         {
           if (r_int < 40)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 5, 5);
           }
           else if (r_int < 70)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 6, 5);
           }
           else if (r_int < 90)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 7, 5);
           }
           else
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 8, 5);
           }
           ses.setAttribute("LAST_USE_GOODS_STONE_TIME", Long.valueOf(System.currentTimeMillis()));
         }
         else if (gid == 156)
         {
           if (r_int < 40)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 7, 5);
           }
           else if (r_int < 70)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 8, 5);
           }
           else if (r_int < 90)
           {
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 9, 5);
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
 
             sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), next_lvl, 5);
           }
           ses.setAttribute("LAST_USE_GOODS_STONE_TIME", Long.valueOf(System.currentTimeMillis()));
         }
        
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("恭喜您获得一块" + sbean.getLevel() + "级" + sbean.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (FunctionSettingLogic.isOpen(1))
         {
           if (qzsid == 157)
           {
             Goods_Logic.userAddGoods(ses.getRoleid(), 251, 1, 29);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(",开宝有奖活动赠送您1积分,仙宠积分已经存入您的杂物中");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
           else if (qzsid == 158)
           {
             Goods_Logic.userAddGoods(ses.getRoleid(), 251, 2, 29);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(",开宝有奖活动赠送您2积分,仙宠积分已经存入您的杂物中");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
           else if (qzsid == 159)
           {
             Goods_Logic.userAddGoods(ses.getRoleid(), 251, 5, 29);
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(",开宝有奖活动赠送您5积分,仙宠积分已经存入您的杂物中");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         }
         if (((gid == 154) && (sbean.getLevel() == 7)) || ((gid == 155) && (sbean.getLevel() == 8)) || ((gid == 156) && (sbean.getLevel() > 8))|| ((gid == 499) && (sbean.getLevel() > 8)))
         {
           if (next_lvl <= 10)
           {
             ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "砸开" + mgb.getName() + "得到" + sbean.getLevel() + "级" + sbean.getName() + "一块");
           }
           else
           {
             ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "砸开" + mgb.getName() + "得到" + StoneBean.K_TYPE_NAME[sbean.getK_type()] + sbean.getK_Val() + sbean.getName() + 
               "一块");
           }
 
         }
 
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("开" + mgb.getName() + "需要" + qzname + ",您可以在");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("[功能]项的[");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("商城");
         gpibean.setAct_id(1121);
         gpibean.setP1(qzsid);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("]中购买");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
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
 
   public static int send_item_use_goods_cortege(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(2033);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("暂时无法使用积分");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     return 1;
   }
 
   public static int send_item_use_goods_cortegeh(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int type = req.getP1();
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 251);
 
     return 1;
   }
 
   public static int send_item_use_goods_cortegem(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int type = req.getP1();
     int cid = req.getP2();
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 251);
 
     RequestProcess.sendMsgBox(rps, "您的积分不够");
 
     return 2;
   }
 
   public static int send_item_selectperson(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(2036);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (!User.isFight(ses.getSid()))
     {
       MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
       if (mgb != null)
       {
         gpPack.setTitle(mgb.getName());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("可使用" + mgb.getName() + "的人物:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         String desc = null;
         int limit_value = 0;
         int current_value = 0;
         switch (gid)
         {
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
         }
 
         limit_value = User.getLvl(ses.getSid());
         int max_lvl = RoleLogic.playerMaxUpgradeLvl(ses.getRoleid());
 
         if (max_lvl > limit_value)
         {
           limit_value = max_lvl;
         }
         int user_hp = User.getHp(ses.getSid());
         int user_maxhp = User.getMaxHp(ses.getSid());
         int user_mp = User.getMp(ses.getSid());
         int user_maxmp = User.getMaxMp(ses.getSid());
         if (current_value > limit_value)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("我(血" + user_hp + "/" + user_maxhp + ")");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("选择");
           gpibean.setAct_id(2037);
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
         }
         else
         {
           N = list.size() / 100;
         }
 
         int pageid = req.getP5();
         if (pageid >= N)
         {
           pageid = 0;
         }
         if (N > 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("更多");
           gpibean.setAct_id(2036);
           gpibean.setP1(gid);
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
             limit_value = bean.getLvl();
             switch (gid)
             {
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
 
             int max_hp = Formulary.calcNpcMaxHp(bean.getId(), bean.getLvl(), bean.getHp_p(), bean.getCzl(), bean.getHp_ini());
             int max_mp = Formulary.calcNpcMaxMp(bean.getLvl(), bean.getMp_p(), bean.getCzl(), bean.getMp_ini());
             if (current_value > limit_value)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(bean.getName() + "(血" + bean.getHp() + "/" + max_hp + ")");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("选择");
               gpibean.setAct_id(2037);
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
         RequestProcess.sendMsgBox(rps, "您没有这个物品");
       }
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "战斗中无法使用物品");
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_use_goods_918yhj(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int act = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(2042);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if ((mgb != null) && (gid >= 264) && (gid <= 269))
     {
       int gm_gid = 0;
       int needgold = 0;
       String gm_name = "";
 
       switch (gid)
       {
       case 264:
         gm_gid = 147;
         needgold = 30;
         gm_name = "初级仙宠金丹";
 
         break;
       case 265:
         gm_gid = 148;
         needgold = 40;
         gm_name = "高级仙宠金丹";
 
         break;
       case 266:
         gm_gid = 149;
         needgold = 50;
         gm_name = "特级仙宠心法";
 
         break;
       case 267:
         gm_gid = 133;
         needgold = 40;
         gm_name = "三级灵珠";
 
         break;
       case 268:
         gm_gid = 134;
         needgold = 50;
         gm_name = "四级灵珠";
 
         break;
       case 269:
         gm_gid = 135;
         needgold = 60;
         gm_name = "五级灵珠";
       }
 
       if (act == 9)
       {
         Calendar calendar = Calendar.getInstance();
         int date = calendar.get(5);
         int m = calendar.get(2);
 
         if ((m == 9) && (date >= 1) && (date <= 8))
         {
           if (TempLogic.getUserGold(ses.getRoleid()) < needgold)
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "您的金砖不足,使用本优惠券购买10本" + gm_name + "需要" + needgold + "金砖.");
           }
           else
           {
             TempLogic.userAddGold(ses.getRoleid(), -needgold, 75, gm_gid, 10);
 
             Goods_Logic.userAddGoods(ses.getRoleid(), gm_gid, 10, 1);
 
             Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
 
             flag = false;
             RequestProcess.sendMsgBox(rps, "您成功使用优惠券,用" + needgold + "金砖购买了10本" + gm_name);
           }
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的优惠券已过期失效");
         }
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("使用" + mgb.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(mgb.getDescr());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("使用");
         gpibean.setAct_id(2042);
         gpibean.setP1(gid);
         gpibean.setP2(9);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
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
 
   public static int send_item_dalibao_rate(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(2013);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("冲级大赛总榜");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(2012);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList list = null;
 
     list = TitleLogic.getLibaoRate(ses.getRoleid());
 
     int N = 0;
     if (list.size() % 100 > 0)
     {
       N = list.size() / 100;
       N++;
     }
     else
     {
       N = list.size() / 100;
     }
     int pageid = req.getP5();
     if (pageid >= N)
     {
       pageid = 0;
     }
     if (N > 1)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(2013);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
     for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
     {
       LibaoBean bean = (LibaoBean)list.get(i);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("第" + i + 1 + "名");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent(bean.getRolename());
       gpibean.setAct_id(780);
       gpibean.setP1(bean.getRoleid());
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("(" + bean.getLvl() + "级)");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_dalibao_rule(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(2014);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("冲级大赛奖励规则");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(2012);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("国庆冲级大赛,国庆期间领取大礼包玩家即同时参与了冲级大赛,可于礼包激活界面查看自己目前所处名次,活动结束后第一名奖励1000金砖,第二名奖励500金砖,第三名奖励200金砖,其他所有参与玩家随机抽取10人获赠100金砖幸运奖");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_use_xfs_goods_num(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int cid = req.getP2();
     int qr = req.getP3();
     int backtype = req.getP4();
     int lastPage = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(2010);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(lastPage);
 
     gpPack.setRtn_p1(gid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int act_id = 0;
     if (lastPage == 2029)
       act_id = 2030;
     else if (lastPage == 4438)
       act_id = 4439;
     else if (lastPage == 6207) {
       act_id = 6208;
     }
 
     if (SanGuoUtil.SYS_IS_BUSY) {
       RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
       return 1;
     }
 
     MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if (mygoods != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您的" + mygoods.getName() + "还剩余" + mygoods.getNum() + "个");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else {
       if (backtype == 1) {
         req.setP1(cid);
         req.setP2(0);
         req.setP3(0);
         req.setP4(1100);
         req.setP5(0);
         RequestAdjutant.send_mycortegeinfo(req, rps, ses);
       } else {
         req.setP1(4);
         req.setP2(0);
         req.setP3(0);
         req.setP4(0);
         req.setP5(0);
         RequestMyArticle.send_item_myphysic(req, rps, ses);
       }
       return 1;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请输入数量(1-10)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("1");
     gpibean.setP1(2);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("确定");
     gpibean.setAct_id(act_id);
     gpibean.setP1(gid);
     gpibean.setP2(cid);
     gpibean.setP3(qr);
     gpibean.setP5(lastPage);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("注：每次最多只能使用10颗");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_use_goods_fjjy_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int cid = req.getP1();
     int gid = req.getP2();
     int qr = req.getP3();
     int backtype = req.getP4();
     int backstr = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(2016);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(2015);
 
     gpPack.setRtn_p1(gid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if ((gid < 147) || (gid > 149)) {
       RequestProcess.sendMsgBox(rps, "您的ID已经加入系统黑名单之中，请您正常游戏。");
       return 1;
     }
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
     int r = 0;
     int cb_lvl = cb.getLvl();
     int cb_exp = cb.getExp();
 
     if (((qr == 9) || (qr == 10)) && (mgb != null) && (cb != null))
     {
       if (User.isFight(ses.getSid()))
       {
         r = 21;
       }
       else
       {
         int user_lvl = User.getLvl(ses.getSid());
 
         if (User.getTransformTimes(cb.getRoletype()) > 0)
         {
           user_lvl = 100;
         }
 
         int max_exp = Formulary.getNextLvlNeedExpCount(user_lvl + 9);
         int add_exp = max_exp - cb.getExp();
 
         if (qr == 9)
         {
           if (gid == 83)
           {
             if (add_exp < 5000)
             {
               qr = 1;
             }
           }
           else if (gid == 84)
           {
             if (add_exp < 10000)
             {
               qr = 1;
             }
           }
         }
 
         if (add_exp <= 0)
         {
           qr = 3;
         }
 
         if ((qr == 9) || (qr == 10))
         {
           r = PubLogic.do_user_FJJYS(ses.getRoleid(), cb, gid, ses.getSid());
         }
       }
     }
 
     if ((mgb != null) && (cb != null))
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("使用" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (User.isFight(ses.getSid()))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "战斗中无法使用物品");
       } else {
         if ((qr == 9) || (qr == 10))
         {
           int lvl = SanGuoLogic.getLvlByCurExp(cb_exp + r);
           int upLvl = lvl - cb_lvl;
 
           if (upLvl > 0)
           {
             flag = false;
             String newstr = new String();
 
             newstr = "仙宠增加经验值" + r + ",级别提升" + upLvl + "级!";
 
             RequestProcess.sendMsgBox(rps, newstr);
           }
           else
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "仙宠增加经验值" + r);
           }
 
           req.setP1(gid);
           req.setP2(backtype);
           req.setP3(backstr);
           req.setP4(1);
           return 2;
         }
         if (qr == 1)
         {
           int user_lvl = User.getLvl(ses.getSid());
           int max_exp = Formulary.getNextLvlNeedExpCount(user_lvl + 9);
           int add_exp = max_exp - cb.getExp();
 
           int ss = 0;
           if (gid == 83)
           {
             if (add_exp < 5000)
             {
               ss = 5000 - add_exp;
             }
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("仙宠可增加经验值5000,因级别达到高您10级,会有" + ss + "经验值浪费,请确认是否使用");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           else if (gid == 84)
           {
             if (add_exp < 10000)
             {
               ss = 10000 - add_exp;
             }
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("仙宠可增加经验值10000,因级别达到高您10级,会有" + ss + "经验值浪费,请确认是否使用");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("使用");
           gpibean.setAct_id(2016);
           gpibean.setP1(cid);
           gpibean.setP2(gid);
           gpibean.setP3(10);
           gpibean.setP4(backtype);
           gpibean.setP5(backstr);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else if (qr == 3)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "仙宠高于您已达10级,无需使用经验书");
         }
       }
     }
     else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_yhj_set_state(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int state = req.getP1();
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1070);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 241);
 
     if ((mgb != null) && (mgb.getNum() > 0))
     {
       int r = PayYHJ_Logic.update_User_PayYHJ_State(ses.getRoleid(), 1);
       return 2;
     }
 
     flag = false;
     RequestProcess.sendMsgBox(rps, "您目前没有充值优惠券");
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_user_allarming(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     User_Arming_Pack pack = new User_Arming_Pack();
     pack.setName(User.getUserName(ses.getSid()));
     pack.setRoletype(User.getRoleType(ses.getSid()));
     pack.setLvl(User.getLvl(ses.getSid()));
     pack.setHp(User.getMaxHp(ses.getSid()));
     pack.setMp(User.getMaxMp(ses.getSid()));
     pack.setAp(User.getAp(ses.getSid()));
     pack.setDf(User.getDf(ses.getSid()));
     pack.setSp(User.getSp(ses.getSid()));
     pack.setWeight(User.getMaxWeight(ses.getSid()));
     ArrayList list = new ArrayList();
     ArmingLogic.clearUserArmingsBuf(ses.getRoleid());
     list = ArmingLogic.getUserPackArmingListALL(ses.getRoleid());
 
     User_Arming_Profile_Bean uab = ArmingLogic.getUserProfile(ses.getRoleid());
     for (int i = 0; i < list.size(); i++) {
       Arming_Bean bean = (Arming_Bean)list.get(i);
 
       int id = bean.getId();
       if (id == uab.getBody())
         bean.setIs_use(1);
       else if (id == uab.getFoot())
         bean.setIs_use(1);
       else if (id == uab.getHead())
         bean.setIs_use(1);
       else if (id == uab.getLeft_hand())
         bean.setIs_use(1);
       else if (id == uab.getNeck())
         bean.setIs_use(1);
       else if (id == uab.getRight_hand()) {
         bean.setIs_use(1);
       }
     }
     pack.list = list;
     rps.bufHT.put(Integer.valueOf(730), pack);
     return 1;
   }
 
   public static int send_item_equip_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int xxid = req.getP1();
     int backtype = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1130);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("装备物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (backtype == 2)
     {
       gpPack.setRtn_act_id(1056);
     }
     if (backtype == 3)
     {
       gpPack.setRtn_act_id(1057);
     }
     if (backtype == 4)
     {
       gpPack.setRtn_act_id(1055);
     }
     else
     {
       gpPack.setRtn_act_id(1055);
     }
 
     if (xxid > 0)
     {
       ArmingLogic.unfixArming(ses.getRoleid(), xxid, ses.getSid());
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("我的装备(负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()) + ")");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     boolean isF = User.isFight(ses.getSid());
     User_Arming_Profile_Bean uab = ArmingLogic.getUserProfile(ses.getRoleid());
 
     int a_h = ArmingLogic.getUserArmingList(1, ses.getRoleid()).size();
     int a_n = ArmingLogic.getUserArmingList(4, ses.getRoleid()).size();
     int a_r = ArmingLogic.getUserArmingList(2, ses.getRoleid()).size();
     int a_l = ArmingLogic.getUserArmingList(5, ses.getRoleid()).size();
     int a_b = ArmingLogic.getUserArmingList(3, ses.getRoleid()).size();
     int a_f = ArmingLogic.getUserArmingList(6, ses.getRoleid()).size();
 
     if (uab.getHead() == 0)
     {
       if (isF)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("头盔:-");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (a_h > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("头盔:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("装备");
         gpibean.setAct_id(1056);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("头盔:无此项装备");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       Arming_Bean ab = ArmingLogic.getArmingBeanByID(uab.getHead());
 
       if (isF)
       {
         if (ab != null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("头盔:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(ab.getName());
           gpibean.setAct_id(1062);
           gpibean.setP3(uab.getHead());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("头盔:-");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
       else if (ab != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("头盔:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(ab.getName());
         gpibean.setAct_id(1062);
         gpibean.setP3(uab.getHead());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("卸下");
         gpibean.setAct_id(1130);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else if (a_h > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("头盔:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("装备");
         gpibean.setAct_id(1056);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("头盔:无此项装备");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (uab.getNeck() == 0)
     {
       if (isF)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("项饰:-");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (a_n > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("项饰:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("装备");
         gpibean.setAct_id(1056);
         gpibean.setP1(4);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("项饰:无此项装备");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       Arming_Bean ab = ArmingLogic.getArmingBeanByID(uab.getNeck());
 
       if (isF)
       {
         if (ab != null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("项饰:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(ab.getName());
           gpibean.setAct_id(1062);
           gpibean.setP3(uab.getNeck());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("项饰:-");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
       else if (ab != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("项饰:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(ab.getName());
         gpibean.setAct_id(1062);
         gpibean.setP3(uab.getNeck());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("卸下");
         gpibean.setAct_id(1130);
         gpibean.setP1(4);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else if (a_h > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("项饰:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("装备");
         gpibean.setAct_id(1056);
         gpibean.setP1(4);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("项饰:无此项装备");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (uab.getRight_hand() == 0)
     {
       if (isF)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("武器:-");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (a_r > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("武器:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("装备");
         gpibean.setAct_id(1056);
         gpibean.setP1(2);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("武器:无此项装备");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       Arming_Bean ab = ArmingLogic.getArmingBeanByID(uab.getRight_hand());
       if (isF)
       {
         if (ab != null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("武器:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(ab.getName());
           gpibean.setAct_id(1062);
           gpibean.setP3(uab.getRight_hand());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("武器:-");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
       else if (ab != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("武器:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(ab.getName());
         gpibean.setAct_id(1062);
         gpibean.setP3(uab.getRight_hand());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("卸下");
         gpibean.setAct_id(1130);
         gpibean.setP1(2);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else if (a_r > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("武器:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("装备");
         gpibean.setAct_id(1056);
         gpibean.setP1(2);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("武器:无此项装备");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (uab.getLeft_hand() == 0)
     {
       if (isF)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("护腕:-");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (a_l > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("护腕:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("装备");
         gpibean.setAct_id(1056);
         gpibean.setP1(5);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("护腕:无此项装备");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       Arming_Bean ab = ArmingLogic.getArmingBeanByID(uab.getLeft_hand());
 
       if (isF)
       {
         if (ab != null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("护腕:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(ab.getName());
           gpibean.setAct_id(1062);
           gpibean.setP3(uab.getLeft_hand());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("护腕:-");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
       else if (ab != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("护腕:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(ab.getName());
         gpibean.setAct_id(1062);
         gpibean.setP3(uab.getLeft_hand());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("卸下");
         gpibean.setAct_id(1130);
         gpibean.setP1(5);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else if (a_l > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("护腕:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("装备");
         gpibean.setAct_id(1056);
         gpibean.setP1(5);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("护腕:无此项装备");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (uab.getBody() == 0)
     {
       if (isF)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("铠甲:-");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (a_b > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("铠甲:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("装备");
         gpibean.setAct_id(1056);
         gpibean.setP1(3);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("铠甲:无此项装备");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       Arming_Bean ab = ArmingLogic.getArmingBeanByID(uab.getBody());
 
       if (isF)
       {
         if (ab != null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("铠甲:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(ab.getName());
           gpibean.setAct_id(1062);
           gpibean.setP3(uab.getBody());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("铠甲:-");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
       else if (ab != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("铠甲:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(ab.getName());
         gpibean.setAct_id(1062);
         gpibean.setP3(uab.getBody());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("卸下");
         gpibean.setAct_id(1130);
         gpibean.setP1(3);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else if (a_b > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("铠甲:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("装备");
         gpibean.setAct_id(1056);
         gpibean.setP1(3);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("铠甲:无此项装备");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (uab.getFoot() == 0)
     {
       if (isF)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("战靴:-");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (a_f > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("战靴:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("装备");
         gpibean.setAct_id(1056);
         gpibean.setP1(6);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("战靴:无此项装备");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       Arming_Bean ab = ArmingLogic.getArmingBeanByID(uab.getFoot());
 
       if (isF)
       {
         if (ab != null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("战靴:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(ab.getName());
           gpibean.setAct_id(1062);
           gpibean.setP3(uab.getFoot());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("战靴:-");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
       else if (ab != null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("战靴:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(ab.getName());
         gpibean.setAct_id(1062);
         gpibean.setP3(uab.getFoot());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("    ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("卸下");
         gpibean.setAct_id(1130);
         gpibean.setP1(6);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else if (a_f > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("战靴:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("装备");
         gpibean.setAct_id(1056);
         gpibean.setP1(6);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("战靴:无此项装备");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_use_51_jb3(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int gid = req.getP1();
     gid = 273;
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if ((mgb != null) && (gid == 273) && (mgb.getNum() > 0))
     {
       int standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 200;
       User.increateRoleExp(ses.getRoleid(), standarExp);
       User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
       Goods_Logic.userAddGoods(ses.getRoleid(), 273, -1, 2);
 
       RequestProcess.sendMsgBox(rps, "恭喜您获得" + standarExp + "经验,祝您劳动节快乐!");
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
     req.setP1(4);
     RequestMyArticle.send_item_myphysic(req, rps, ses);
     return 1;
   }
 
   public static int send_item_use_51_jb2(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int gid = req.getP1();
     gid = 274;
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if ((mgb != null) && (gid == 274) && (mgb.getNum() > 0))
     {
       int standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 500;
       User.increateRoleExp(ses.getRoleid(), standarExp);
       User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
       Goods_Logic.userAddGoods(ses.getRoleid(), 274, -1, 2);
 
       RequestProcess.sendMsgBox(rps, "恭喜您获得" + standarExp + "经验,祝您劳动节快乐!");
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
     req.setP1(4);
     RequestMyArticle.send_item_myphysic(req, rps, ses);
     return 1;
   }
 
   public static int send_item_use_51_jb1(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int gid = req.getP1();
     gid = 275;
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if ((mgb != null) && (gid == 275) && (mgb.getNum() > 0))
     {
       int standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 1000;
       User.increateRoleExp(ses.getRoleid(), standarExp);
       User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
       Goods_Logic.userAddGoods(ses.getRoleid(), 275, -1, 2);
 
       RequestProcess.sendMsgBox(rps, "恭喜您获得" + standarExp + "经验,祝您劳动节快乐!");
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
     req.setP1(4);
     RequestMyArticle.send_item_myphysic(req, rps, ses);
     return 1;
   }
 
   public static int send_item_use_51_ldjz(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int gid = req.getP1();
     gid = 271;
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if ((mgb != null) && (gid == 271) && (mgb.getNum() > 0))
     {
       int standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 50;
       User.increateRoleExp(ses.getRoleid(), standarExp);
       User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
       Goods_Logic.userAddGoods(ses.getRoleid(), 271, -1, 2);
 
       RequestProcess.sendMsgBox(rps, "恭喜您获得" + standarExp + "经验,祝您劳动节快乐!");
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
     req.setP1(4);
     RequestMyArticle.send_item_myphysic(req, rps, ses);
     return 1;
   }
 
   public static int send_item_use_51_lh(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int gid = req.getP1();
     gid = 272;
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if ((mgb != null) && (gid == 272) && (mgb.getNum() > 0))
     {
       Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
       int r = rnd.nextInt(200);
 
       if (r <= 60)
       {
         int money = 2000;
 
         TempLogic.userAddMoney(ses.getRoleid(), money, 58, 0, 0);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得" + money + "两银两,祝您劳动节快乐!");
       }
       else if (r <= 80)
       {
         int money = 5000;
 
         TempLogic.userAddMoney(ses.getRoleid(), money, 58, 0, 0);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得" + money + "两银两,祝您劳动节快乐!");
       }
       else if (r <= 82)
       {
         int money = 50000;
 
         TempLogic.userAddMoney(ses.getRoleid(), money, 58, 0, 0);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得" + money + "两银两,祝您劳动节快乐!");
 
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(req.getSid()) + "打开'劳动节礼盒'获得了" + money + "两银两!");
       }
       else if (r <= 142)
       {
         int standarExp = 10000;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
 
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得" + standarExp + "经验,祝您劳动节快乐!");
       }
       else if (r <= 162)
       {
         int standarExp = 20000;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
 
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得" + standarExp + "经验,祝您劳动节快乐!");
       }
       else if (r <= 164)
       {
         int standarExp = 100000;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
 
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得" + standarExp + "经验,祝您劳动节快乐!");
 
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(req.getSid()) + "打开'劳动节礼盒'获得了" + standarExp + "经验!");
       }
       else if (r <= 168)
       {
         int gold = 5;
 
         TempLogic.userAddGold(ses.getRoleid(), gold, 58, 0, 0);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得" + gold + "金砖,祝您劳动节快乐!");
       }
       else if (r <= 172)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 147, 1, 90);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得'初级仙宠金丹'一个,祝您劳动节快乐!");
       }
       else if (r <= 176)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 148, 1, 90);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得'高级仙宠金丹'一个,祝您劳动节快乐!");
       }
       else if (r <= 178)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 149, 1, 90);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得'特级仙宠金丹'一个,祝您劳动节快乐!");
 
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(req.getSid()) + "打开'劳动节礼盒'获得了'特级仙宠金丹'一个!");
       }
       else if (r <= 180)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 135, 1, 90);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得'五级灵珠'一本,祝您劳动节快乐!");
 
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(req.getSid()) + "打开'劳动节礼盒'获得了'五级灵珠'一个!");
       }
       else if (r <= 184)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 68, 1, 90);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得'收妖银葫'一个,祝您劳动节快乐!");
       }
       else if (r <= 185)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 69, 1, 90);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得'收仙金葫'一个,祝您劳动节快乐!");
 
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(req.getSid()) + "打开'劳动节礼盒'获得了'收仙金葫'一个!");
       }
       else if (r <= 189)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 79, 1, 90);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得'微光之钥'一个,祝您劳动节快乐!");
       }
       else if (r <= 191)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 80, 1, 90);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得'星光之钥'一个,祝您劳动节快乐!");
       }
       else if (r <= 192)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 81, 1, 90);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得'月光之钥'一个,祝您劳动节快乐!");
 
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(req.getSid()) + "打开'劳动节礼盒'获得了'月光之钥'一个!");
       }
       else if (r <= 196)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 157, 1, 90);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得'原石宝锤'一个,祝您劳动节快乐!");
       }
       else if (r <= 197)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 158, 1, 90);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得'精石宝锤'一个,祝您劳动节快乐!");
       }
       else if (r <= 198)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 159, 1, 90);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得'灵石宝锤'一个,祝您劳动节快乐!");
 
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(req.getSid()) + "打开'劳动节礼盒'获得了'灵石宝锤'一个!");
       }
       else if (r <= 190)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 78, 1, 90);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得'救命毫毛'一个,祝您劳动节快乐!");
 
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(req.getSid()) + "打开'劳动节礼盒'获得了'救命毫毛'一个!");
       }
       else if (r <= 200)
       {
         Goods_Logic.userAddGoods(ses.getRoleid(), 257, 1, 90);
         RequestProcess.sendMsgBox(rps, "恭喜您打开'劳动节礼盒'获得'诛仙剑'一个,祝您劳动节快乐!");
 
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(req.getSid()) + "打开'劳动节礼盒'获得了'诛仙剑'一个!");
       }
 
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
     req.setP1(4);
     RequestMyArticle.send_item_myphysic(req, rps, ses);
     return 1;
   }
 
   public static int send_item_use_sml(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1061);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("师门令");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SmlBean sml = SchoolLogic.get_MR_T_SML_info(ses.getRoleid());
 
     if (sml != null)
     {
       gpPack.setImgPath("i_76.sgp");
 
       int mr_count = 0;
       int td_count = 0;
       ArrayList list_td = SchoolLogic.getUserList_By_T(ses.getRoleid());
       if (list_td != null)
       {
         td_count = list_td.size();
       }
       ArrayList list_mr = SchoolLogic.getMRList_By_T(ses.getRoleid());
       if (list_mr != null)
       {
         mr_count = list_mr.size();
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("师门令  ");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(55);
       gpibean.setContent("说明");
       gpibean.setIs_NewLine(0);
       gpibean.setAct_id(4301);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("徒弟数:" + td_count);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(55);
       gpibean.setContent("查看");
       gpibean.setIs_NewLine(0);
       gpibean.setAct_id(4302);
       gpibean.setP1(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("门人数:" + mr_count);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(55);
       gpibean.setContent("查看");
       gpibean.setIs_NewLine(0);
       gpibean.setAct_id(4302);
       gpibean.setP1(2);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("经验值:" + sml.getExp());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("转化");
       gpibean.setIs_NewLine(0);
       gpibean.setAct_id(4305);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("技能存量:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("1级技能:" + sml.getS1());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("转化");
       gpibean.setIs_NewLine(0);
       gpibean.setAct_id(4308);
       gpibean.setP1(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("2级技能:" + sml.getS2());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("转化");
       gpibean.setIs_NewLine(0);
       gpibean.setAct_id(4308);
       gpibean.setP1(2);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("3级技能:" + sml.getS3());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("转化");
       gpibean.setIs_NewLine(0);
       gpibean.setAct_id(4308);
       gpibean.setP1(3);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("4级技能:" + sml.getS4());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("转化");
       gpibean.setIs_NewLine(0);
       gpibean.setAct_id(4308);
       gpibean.setP1(4);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("5级技能:" + sml.getS5());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("转化");
       gpibean.setIs_NewLine(0);
       gpibean.setAct_id(4308);
       gpibean.setP1(5);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("师门贡献  ");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       ArrayList gx_list = SchoolLogic.get_SML_MRGX_List(ses.getRoleid());
       if ((gx_list != null) && (gx_list.size() > 0))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(55);
         gpibean.setContent("更多");
         gpibean.setIs_NewLine(0);
         gpibean.setAct_id(4303);
         gpPack.list.add(gpibean);
 
         int i = 0;
         do {
           SmlBean gx_info = (SmlBean)gx_list.get(i);
 
           if (TempLogic.getUserRoleBuf(gx_info.getRid()) != null)
           {
             String td_name = TempLogic.getUserRoleBuf(gx_info.getRid()).getName();
 
             String content = gx_info.getTimeS() + ")" + td_name + "贡献";
             boolean has_v = false;
             if (gx_info.getExp() > 0)
             {
               content = content + gx_info.getExp() + "经验";
               has_v = true;
             }
 
             int sum_skill = gx_info.getS1() + gx_info.getS2() + gx_info.getS3() + gx_info.getS4() + gx_info.getS5();
             if (sum_skill > 0)
             {
               if (has_v)
               {
                 content = content + ",";
               }
               content = content + sum_skill + "技能";
               has_v = true;
             }
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(content);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           i++; if (i >= 5) break;  } while (i < gx_list.size());
       }
 
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您目前没有门人,无法使用师门令.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_item_sml_mrgx_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(4303);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("师门贡献");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1061);
 
     gpPack.setRtn_p1(283);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SmlBean sml = SchoolLogic.get_MR_T_SML_info(ses.getRoleid());
 
     if (sml != null)
     {
       ArrayList gx_list = SchoolLogic.get_SML_MRGX_List(ses.getRoleid());
       if ((gx_list != null) && (gx_list.size() > 0))
       {
         int i = 0;
         do {
           SmlBean gx_info = (SmlBean)gx_list.get(i);
 
           String td_name = TempLogic.getUserRoleBuf(gx_info.getRid()).getName();
 
           String content = gx_info.getTimeS() + ")" + td_name + "贡献";
           boolean has_v = false;
           if (gx_info.getExp() > 0)
           {
             content = content + gx_info.getExp() + "经验";
             has_v = true;
           }
 
           if (gx_info.getS1() > 0)
           {
             if (has_v)
             {
               content = content + ",";
             }
             content = content + gx_info.getS1() + "一级技能";
             has_v = true;
           }
 
           if (gx_info.getS2() > 0)
           {
             if (has_v)
             {
               content = content + ",";
             }
             content = content + gx_info.getS2() + "二级技能";
             has_v = true;
           }
 
           if (gx_info.getS3() > 0)
           {
             if (has_v)
             {
               content = content + ",";
             }
             content = content + gx_info.getS3() + "三级技能";
             has_v = true;
           }
 
           if (gx_info.getS4() > 0)
           {
             if (has_v)
             {
               content = content + ",";
             }
             content = content + gx_info.getS4() + "四级技能";
             has_v = true;
           }
 
           if (gx_info.getS5() > 0)
           {
             if (has_v)
             {
               content = content + ",";
             }
             content = content + gx_info.getS5() + "五级技能";
             has_v = true;
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(content);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           i++; if (i >= 50) break;  } while (i < gx_list.size());
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("目前没有贡献记录.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您目前没有门人,无法使用师门令.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_item_sml_td_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int ptype = req.getP1();
     String type_name = "徒弟";
     if (ptype == 2) {
       type_name = "门人";
     }
 
     gpPack.setPage_id(4303);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle(type_name + "列表");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1061);
 
     gpPack.setRtn_p1(283);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SmlBean sml = SchoolLogic.get_MR_T_SML_info(ses.getRoleid());
 
     if (sml != null)
     {
       ArrayList list = null;
 
       if (ptype == 2)
       {
         list = SchoolLogic.getMRList_By_T(ses.getRoleid());
       }
       else
       {
         list = SchoolLogic.getUserList_By_T(ses.getRoleid());
       }
 
       if ((list != null) && (list.size() > 0))
       {
         int i = 0;
         do
         {
           UserRole ur = (UserRole)list.get(i);
           int id = ur.getId();
           String name = ur.getName();
           int lvl = ur.getLvl();
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(75);
           gpibean.setContent(name);
           gpibean.setAct_id(1000);
           gpibean.setP1(id);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("(" + id + ")" + lvl + "级");
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           i++; if (i >= 50) break;  } while (i < list.size());
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("目前没有" + type_name + ".");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您目前没有门人,无法使用师门令.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_item_sml_get_skill(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int skill_lvl = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(4308);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("转化" + skill_lvl + "级技能熟练度");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1061);
 
     gpPack.setRtn_p1(283);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("选择仙宠:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList list2 = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
     ArrayList list = new ArrayList();
 
     for (int i = 0; i < list2.size(); i++)
     {
       ArrayList fj_skill_list = SkillLogic.getCortegeAllSkill(((CortegeBean)list2.get(i)).getId());
 
       for (int j = 0; j < fj_skill_list.size(); j++)
       {
         UserSkill cortegeskill = (UserSkill)fj_skill_list.get(j);
         if ((cortegeskill != null) && ((cortegeskill.getEffecttype() == 0) || (skill_lvl == 5)))
         {
           list.add((CortegeBean)list2.get(i));
           break;
         }
       }
     }
 
     int N = 0;
     if (list.size() % 100 > 0)
     {
       N = list.size() / 100;
       N++;
     }
     else
     {
       N = list.size() / 100;
     }
 
     int pageid = req.getP5();
     if (pageid >= N)
     {
       pageid = 0;
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
     if (list.size() > 0)
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         CortegeBean bean = (CortegeBean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getName() + "(" + bean.getLvl() + "级)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择");
         gpibean.setAct_id(4309);
         gpibean.setP1(skill_lvl);
         gpibean.setP2(bean.getId());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if (N > 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(4308);
         gpibean.setP1(skill_lvl);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有可以转化" + skill_lvl + "级技能熟练度的仙宠.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_use_get_skill_sel(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int skill_lvl = req.getP1();
 
     int cid = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(4309);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("转化" + skill_lvl + "级技能熟练度");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(4308);
 
     gpPack.setRtn_p1(skill_lvl);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("选择仙宠技能:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
     ArrayList fj_skill_list = SkillLogic.getCortegeAllSkill(cid);
 
     boolean hasDis = false;
 
     if ((cb != null) && (fj_skill_list.size() > 0))
     {
       for (int i = 0; i < fj_skill_list.size(); i++)
       {
         UserSkill fj_skill = (UserSkill)fj_skill_list.get(i);
         if ((fj_skill.getGrade() == skill_lvl) || ((fj_skill.getEffecttype() == 1) && (skill_lvl == 5)))
         {
           if (fj_skill.getEffecttype() == 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(fj_skill.getName() + "(" + fj_skill.getGrade() + "级)");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("选择");
             gpibean.setAct_id(4310);
             gpibean.setP1(skill_lvl);
             gpibean.setP2(cid);
             gpibean.setP3(fj_skill.getSkillid());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             hasDis = true;
           }
           else if ((fj_skill.getEffecttype() == 1) && (skill_lvl == 5))
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(fj_skill.getName() + "(化境)");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("选择");
             gpibean.setAct_id(4310);
             gpibean.setP1(skill_lvl);
             gpibean.setP2(cid);
             gpibean.setP3(fj_skill.getSkillid());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             hasDis = true;
           }
         }
       }
 
       if (!hasDis)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您的仙宠" + cb.getName() + "目前没有" + skill_lvl + "级技能.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else if (cb == null)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您没有这个仙宠");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您的仙宠" + cb.getName() + "目前没有" + skill_lvl + "级技能");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static synchronized int send_item_use_get_skill_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int skill_lvl = req.getP1();
     int cid = req.getP2();
     int skillid = req.getP3();
     int qr = req.getP4();
 
     int skill_val = 0;
     String skill_val_s = req.getP_str1();
     if ((skill_val_s != null) && (!skill_val_s.equals("")))
     {
       try
       {
         skill_val = Integer.parseInt(skill_val_s);
       }
       catch (Exception e)
       {
         e.printStackTrace();
       }
 
     }
 
     gpPack.setPage_id(4310);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("转化" + skill_lvl + "级技能熟练度");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(4308);
 
     gpPack.setRtn_p1(skill_lvl);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     UserSkill skillbean = null;
     int r = 0;
 
     int can_val = 0;
     SmlBean sml = SchoolLogic.get_MR_T_SML_info(ses.getRoleid());
 
     if (sml != null)
     {
       switch (skill_lvl)
       {
       case 1:
         can_val = sml.getS1();
         break;
       case 2:
         can_val = sml.getS2();
         break;
       case 3:
         can_val = sml.getS3();
         break;
       case 4:
         can_val = sml.getS4();
         break;
       case 5:
         can_val = sml.getS5();
       }
 
       skillbean = SkillLogic.getCortegeSkillBySkillid(cid, skillid);
       CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
 
       if ((skillbean != null) && ((skillbean.getEffecttype() == 0) || (skill_lvl == 5)) && (cb != null))
       {
         if (qr == 9)
         {
           if ((skill_val <= 0) || (skill_val > can_val))
           {
             r = -5;
           }
           else if ((skill_lvl == skillbean.getGrade()) || ((skillbean.getEffecttype() == 1) && (skill_lvl == 5)))
           {
             r = SchoolLogic.do_zh_SML_SKILL(ses.getRoleid(), skill_lvl, cid, skillbean.getSkillid(), skill_val);
           }
 
           switch (r)
           {
           case -5:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("输入的转化数量错误，请确认并重新输入.");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
             break;
           case -7:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("您的仙宠技能熟练度已满,不能继续转化.");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
             break;
           case -9:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("系统忙,请稍后再试.");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
             break;
           case -8:
           case -6:
           default:
             if (r > 0)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(15);
               gpibean.setContent("成功转化" + skillbean.getName() + "熟练度" + r + ",现熟练度为" + (skillbean.getUseCount() + r));
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
             else
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("您无法转化技能熟练度给此仙宠");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
             break;
           }
 
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("可转化熟练度:" + can_val);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("转化仙宠:" + cb.getName() + "(" + cb.getLvl() + "级)");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("转化技能:" + skillbean.getName());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("转化熟练度:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(35);
           gpibean.setContent("1");
           gpibean.setP1(4);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("确认转化");
           gpibean.setAct_id(4310);
           gpibean.setP1(skill_lvl);
           gpibean.setP2(cid);
           gpibean.setP3(skillbean.getSkillid());
           gpibean.setP4(9);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
       }
 
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您没有可转化的" + skill_lvl + "级技能点数");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_item_sml_get_exp(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(4305);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("转化经验");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1061);
 
     gpPack.setRtn_p1(283);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("选择仙宠:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     ArrayList list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
 
     int N = 0;
     if (list.size() % 100 > 0)
     {
       N = list.size() / 100;
       N++;
     }
     else
     {
       N = list.size() / 100;
     }
 
     int pageid = req.getP5();
     if (pageid >= N)
     {
       pageid = 0;
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
     if (list.size() > 0)
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         CortegeBean bean = (CortegeBean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getName() + "(" + bean.getLvl() + "级)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择");
         gpibean.setAct_id(4306);
         gpibean.setP1(bean.getId());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       if (N > 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("更多");
         gpibean.setAct_id(4305);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有可转化经验的仙宠.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static synchronized int send_item_use_get_exp_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int cid = req.getP1();
     int qr = req.getP4();
 
     int exp_val = 0;
     String exp_val_s = req.getP_str1();
     if ((exp_val_s != null) && (!exp_val_s.equals("")))
     {
       try
       {
         exp_val = Integer.parseInt(exp_val_s);
       }
       catch (Exception e)
       {
         e.printStackTrace();
       }
 
     }
 
     gpPack.setPage_id(4306);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("转化经验");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(4305);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int r = 0;
 
     int can_val = 0;
     SmlBean sml = SchoolLogic.get_MR_T_SML_info(ses.getRoleid());
     CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
 
     if ((sml != null) || (cb != null))
     {
       can_val = sml.getExp();
 
       if (qr == 9)
       {
         if ((exp_val <= 0) || (exp_val > can_val))
         {
           r = -5;
         }
         else
         {
           r = SchoolLogic.do_zh_SML_EXP(ses.getRoleid(), cb, exp_val);
         }
 
         switch (r)
         {
         case -5:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("输入的转化数量错误，请确认并重新输入.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           break;
         case -9:
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(15);
           gpibean.setContent("系统忙,请稍后再试.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           break;
         case -8:
         case -7:
         case -6:
         default:
           if (r > 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(15);
             gpibean.setContent("成功转化" + r + "经验给仙宠:" + cb.getName());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("您无法转化经验给此仙宠");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           break;
         }
 
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("可转化经验:" + can_val);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("转化仙宠:" + cb.getName() + "(" + cb.getLvl() + "级)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("转化经验:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(35);
         gpibean.setContent("1");
         gpibean.setIs_NewLine(1);
         gpibean.setP1(6);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("确认转化");
         gpibean.setAct_id(4306);
         gpibean.setP1(cid);
         gpibean.setP4(9);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您无法转化经验给此仙宠");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_item_sml_help(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(4303);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("师门令说明");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1061);
 
     gpPack.setRtn_p1(283);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("1.门人战斗获得的经验值和军训获得的经验值,师傅可获得5%的额外奖励,充入师门令中,师傅可以随时将师门令中存储的经验值加给自己的某个仙宠.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("2.门人在战斗中使用或者使用灵珠增加的熟练度,师傅也可以获得5%的奖励,存入师门令中,随时可以将熟练度加给某个仙宠.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_item_use_goods_crxf(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
 
     int backtype = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(4438);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("使用金丹");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if ((mgb != null) && (mgb.getNum() > 0) && (gid >= 302) && (gid <= 306))
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("使用" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       ArrayList<CortegeBean> list2 = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
       ArrayList list = new ArrayList();
       for (CortegeBean bean : list2)
       {
         if (((bean.getSort() == 5) || (bean.getSort() == 4)) && (bean.getLvl() < User.getFJLvlLimit(bean.getRoletype())))
         {
           list.add(bean);
         }
       }
 
       if (list.size() == 0)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您没有可使用这个物品的仙宠");
       }
       else
       {
         int N = 0;
         if (list.size() % 100 > 0)
         {
           N = list.size() / 100;
           N++;
         }
         else
         {
           N = list.size() / 100;
         }
 
         int pageid = req.getP5();
         if (pageid >= N)
         {
           pageid = 0;
         }
         if (N > 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("更多");
           gpibean.setAct_id(2029);
           gpibean.setP1(gid);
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
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(bean.getLvl() + "级" + bean.getName() + "(" + NPCLogic.getNpcSort(bean.getSort()).getName() + ")");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("选择");
             gpibean.setAct_id(2010);
             gpibean.setP1(gid);
             gpibean.setP2(bean.getId());
             gpibean.setP4(backtype);
             gpibean.setP5(4438);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
         }
 
       }
 
     }
     else
     {
       if (backtype == 1) {
         flag = false;
         req.setP1(4);
         req.setP2(0);
         RequestMyArticle.send_item_myphysic(req, rps, ses);
         return 1;
       }
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_use_goods_crxf_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int gid = req.getP1();
     int cid = req.getP2();
 
     int lastpage = req.getP5();
     boolean flag = true;
     int count = 0;
     try {
       count = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
 
     if (SanGuoUtil.SYS_IS_BUSY) {
       RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
       return 1;
     }
 
     if ((count <= 0) || (count > 10)) {
       RequestProcess.sendMsgBox(rps, "输入错误,请重新输入");
       return 1;
     }
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
 
     if ((mgb != null) && 
       (count > mgb.getNum())) {
       RequestProcess.sendMsgBox(rps, "数量不足,请重新输入");
       return 1;
     }
 
     int r = 0;
     int cb_lvl = cb.getLvl();
     int cb_exp = cb.getExp();
     int user_lvl = User.getLvl(ses.getSid());
     int add_exp = 0;
     int lvl_up = 0;
     int lvl = 0;
 
     int hdjb = 0;
     boolean hdqj = false;
 
     if ((mgb != null) && (cb != null) && (gid >= 302) && (gid <= 306))
     {
       if ((User.getTransformTimes(User.getRoleType(ses.getSid())) <= User.getTransformTimes(cb.getRoletype())) && (cb_lvl >= user_lvl + 10))
       {
         r = 11;
       }
       else if (User.isFight(ses.getSid()))
       {
         r = 21;
       } else if (cb.getLvl() >= User.getFJLvlLimit(cb.getRoletype())) {
         r = 12;
       }
       else
       {
         if (cb.getSort() == 5)
         {
           if (mgb.getId() == 302)
           {
             add_exp = SanGuoLogic.getStandarExp(cb.getLvl() > 0 ? cb.getLvl() : 1) * 100;
           }
           else if (mgb.getId() == 303)
           {
             add_exp = SanGuoLogic.getStandarExp(cb.getLvl() > 0 ? cb.getLvl() : 1) * 150;
           }
           else if (mgb.getId() == 304)
           {
             add_exp = SanGuoLogic.getStandarExp(cb.getLvl() > 0 ? cb.getLvl() : 1) * 200;
           }
           else if (mgb.getId() == 305)
           {
             add_exp = SanGuoLogic.getStandarExp(cb.getLvl() > 0 ? cb.getLvl() : 1) * 250;
           }
           else if (mgb.getId() == 306)
           {
             add_exp = SanGuoLogic.getStandarExp(cb.getLvl() > 0 ? cb.getLvl() : 1) * 300;
           }
         }
         else if (cb.getSort() == 4)
         {
           if (mgb.getId() == 302)
           {
             add_exp = SanGuoLogic.getStandarExp(cb.getLvl() > 0 ? cb.getLvl() : 1) * 50;
           }
           else if (mgb.getId() == 303)
           {
             add_exp = SanGuoLogic.getStandarExp(cb.getLvl() > 0 ? cb.getLvl() : 1) * 75;
           }
           else if (mgb.getId() == 304)
           {
             add_exp = SanGuoLogic.getStandarExp(cb.getLvl() > 0 ? cb.getLvl() : 1) * 100;
           }
           else if (mgb.getId() == 305)
           {
             add_exp = SanGuoLogic.getStandarExp(cb.getLvl() > 0 ? cb.getLvl() : 1) * 125;
           }
           else if (mgb.getId() == 306)
           {
             add_exp = SanGuoLogic.getStandarExp(cb.getLvl() > 0 ? cb.getLvl() : 1) * 150;
           }
         }
 
         if ((HouseLogic.Has_XFBOOK_DUB) || (FunctionSettingLogic.getHDStateFromMaster(118)))
         {
           hdqj = true;
           hdjb = HouseLogic.getGQ60_UseXFBookCount(cid);
           if (hdjb + count <= 20) {
             HouseLogic.addUseXFBookCount(cid, count);
             add_exp = 2 * add_exp * count;
           }
           else if (hdjb >= 20) {
             add_exp *= count;
           } else {
             HouseLogic.addUseXFBookCount(cid, 20 - hdjb);
             add_exp = 2 * add_exp * (20 - hdjb) + add_exp * (count - (20 - hdjb));
           }
 
         }
 
         if (!hdqj) {
           add_exp *= count;
         }
         cb.setExp(cb.getExp() + add_exp);
 
         int hp = cb.getHp(); int mp = cb.getMp();
         lvl = SanGuoLogic.getLvlByCurExp(cb.getExp());
         if ((User.getTransformTimes(User.getRoleType(ses.getSid())) == 0) && (lvl >= user_lvl + 10))
         {
           r = 11;
         }
         if (lvl > cb.getLvl())
         {
           lvl_up = lvl - cb.getLvl();
           float czl = 0.0F;
           if (cb.getLvl() < 20)
             czl = cb.getCzl() - 0.2F;
           else if ((cb.getLvl() >= 20) && (cb.getLvl() < 50)) {
             czl = cb.getCzl() - 0.1F;
           }
 
           hp = Formulary.calcNpcMaxHp(cb.getId(), cb.getLvl() + (lvl - cb.getLvl()), cb.getHp_p() + (lvl - cb.getLvl()), cb.getCzl(), cb.getHp_ini());
           mp = Formulary.calcNpcMaxMp(cb.getLvl() + (lvl - cb.getLvl()), cb.getMp_p() + (lvl - cb.getLvl()), cb.getCzl(), cb.getMp_ini());
 
           int upLvl = lvl - cb.getLvl();
           for (int i = 0; i < upLvl; i++)
           {
             cb.setAttpoint(cb.getAttpoint() + 4);
             cb.setAp_p(cb.getAp_p() + 1);
             cb.setSp_p(cb.getSp_p() + 1);
             cb.setHp_p(cb.getHp_p() + 1);
             cb.setMp_p(cb.getMp_p() + 1);
 
             if (cb.getMqd() + 100 > 200000)
             {
               cb.setMqd(200000);
             }
             else
             {
               cb.setMqd(cb.getMqd() + 100);
             }
           }
 
         }
 
         if (Goods_Logic.userAddGoods(ses.getRoleid(), gid, -count, 2) == 1) {
           CortegeLogic.cortegeUpLvl(cb.getId(), cb.getAttpoint(), mp, hp, cb.getAp_p(), cb.getSp_p(), cb.getHp_p(), cb.getMp_p(), lvl, cb.getExp(), cb.getMqd());
           CortegeLogic.terminateCortegeList(ses.getRoleid());
 
           r = 1;
         }
         else
         {
           r = 9;
         }
       }
 
     }
 
     if ((mgb != null) && (cb != null))
     {
       if (r == 1)
       {
         if (lvl_up > 0)
         {
           flag = false;
           String str = mgb.getName() + "使用成功,仙宠" + cb.getName() + "增加经验值" + add_exp + ",级别提升" + lvl_up + "级";
           RequestProcess.sendMsgBox(rps, str);
         }
         else
         {
           flag = false;
           String str = mgb.getName() + "使用成功,仙宠" + cb.getName() + "增加经验值" + add_exp;
           RequestProcess.sendMsgBox(rps, str);
         }
         send_item_use_xfs_goods_num(req, rps, ses);
 
         return 1;
       }
 
       if (r == 5)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您所选择的仙宠与金丹不对应");
       } else if (r == 9) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "操作太快了,请稍后再试.");
       }
       else if (r == 11)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您所选择的仙宠已高于您10级,不能再使用金丹");
       }
       else if (r == 12)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您所选择的仙宠已达最高等级,不能再使用金丹");
       }
       else if (r == 21)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "战斗中无法使用物品");
       }
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
       send_item_use_xfs_goods_num(req, rps, ses);
     }
     return 1;
   }
 
   public static int send_item_user_goods_toy(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     gid = 329;
     boolean flag = true;
 
     gpPack.setPage_id(4604);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if (mgb != null)
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("使用" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if ((HouseLogic.Has_XFBOOK_DUB) || (FunctionSettingLogic.getHDStateFromMaster(118)))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("今日活动每名仙宠可以享受20次双倍金丹效果.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       ArrayList list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
       if (list.size() == 0)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您没有可使用这个物品的仙宠");
       }
       else
       {
         int N = 0;
         if (list.size() % 100 > 0)
         {
           N = list.size() / 100;
           N++;
         }
         else
         {
           N = list.size() / 100;
         }
 
         int pageid = req.getP5();
         if (pageid >= N)
         {
           pageid = 0;
         }
         if (N > 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("更多");
           gpibean.setAct_id(4604);
           gpibean.setP1(gid);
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
             if (HDUtil.addCortegeExp(User.getLvl(ses.getRoleid()), bean.getLvl(), bean.getRoletype()))
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent(bean.getLvl() + "级" + bean.getName() + "(" + NPCLogic.getNpcSort(bean.getSort()).getName() + ")");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("选择");
               gpibean.setAct_id(4605);
               gpibean.setP1(gid);
               gpibean.setP2(bean.getId());
               gpibean.setP3(9);
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
             i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
         }
 
       }
 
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
 
   public static int send_item_use_goods_toy_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int gid = req.getP1();
     int cid = req.getP2();
     int qr = req.getP3();
     boolean flag = true;
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
 
     int r = 0;
     int cb_lvl = cb.getLvl();
     int cb_exp = cb.getExp();
     int user_lvl = User.getLvl(ses.getSid());
     int add_exp = 0;
     int lvl_up = 0;
 
     int hdjb = 0;
     boolean hdqj = false;
 
     if ((qr == 9) && (mgb != null) && (cb != null))
     {
       if ((User.getTransformTimes(User.getRoleType(ses.getSid())) == 0) && (cb_lvl >= user_lvl + 10))
       {
         r = 11;
       }
       else if (User.isFight(ses.getSid()))
       {
         r = 21;
       }
       else
       {
         if ((HouseLogic.Has_XFBOOK_DUB) || (FunctionSettingLogic.getHDStateFromMaster(118)))
         {
           hdqj = true;
           hdjb = HouseLogic.getGQ60_UseXFBookCount(cid);
         }
 
         if ((hdqj) && (hdjb < 20))
         {
           if (cb.getSort() == 4)
           {
             add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 225 * 2;
           }
           else
           {
             add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 150 * 2;
           }
 
         }
         else if (cb.getSort() == 4)
         {
           add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 225;
         }
         else
         {
           add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 150;
         }
 
         cb.setExp(cb.getExp() + add_exp);
 
         int hp = cb.getHp(); int mp = cb.getMp();
 
         int lvl = SanGuoLogic.getLvlByCurExp(cb.getExp());
         if (lvl > cb.getLvl())
         {
           lvl_up = lvl - cb.getLvl();
 
           float czl = 0.0F;
           if (cb.getLvl() < 20)
             czl = cb.getCzl() - 0.2F;
           else if ((cb.getLvl() >= 20) && (cb.getLvl() < 50)) {
             czl = cb.getCzl() - 0.1F;
           }
 
           hp = Formulary.calcNpcMaxHp(cb.getId(), cb.getLvl() + 1, cb.getHp_p() + 1, czl, cb.getHp_ini());
           mp = Formulary.calcNpcMaxMp(cb.getLvl() + 1, cb.getMp_p() + 1, czl, cb.getMp_ini());
 
           int upLvl = lvl - cb.getLvl();
           for (int i = 0; i < upLvl; i++)
           {
             cb.setAttpoint(cb.getAttpoint() + 4);
             cb.setAp_p(cb.getAp_p() + 1);
             cb.setSp_p(cb.getSp_p() + 1);
             cb.setHp_p(cb.getHp_p() + 1);
             cb.setMp_p(cb.getMp_p() + 1);
 
             if (cb.getMqd() + 100 > 200000)
             {
               cb.setMqd(200000);
             }
             else
             {
               cb.setMqd(cb.getMqd() + 100);
             }
           }
 
         }
 
         CortegeLogic.cortegeUpLvl(cb.getId(), cb.getAttpoint(), mp, hp, cb.getAp_p(), cb.getSp_p(), cb.getHp_p(), cb.getMp_p(), lvl, cb.getExp(), cb.getMqd());
 
         CortegeLogic.terminateCortegeList(ses.getRoleid());
 
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
 
         if (hdqj)
         {
           HouseLogic.addUseXFBookCount(cid, 1);
         }
 
         r = 1;
       }
 
     }
 
     if ((mgb != null) && (cb != null))
     {
       if (r == 1)
       {
         int lvl = SanGuoLogic.getLvlByCurExp(cb_exp + r);
         int upLvl = lvl - cb_lvl;
 
         hdjb++;
         String str = null;
         if ((hdqj) && (hdjb < 21))
         {
           if (upLvl > 0)
           {
             flag = false;
 
             str = mgb.getName() + "使用成功,仙宠" + cb.getName() + "增加经验值" + add_exp + ",级别提升" + lvl_up + "级,此仙宠今日还可享受双倍金丹效果" + (20 - hdjb) + "次";
             RequestProcess.sendMsgBox(rps, str);
           }
           else
           {
             flag = false;
             str = mgb.getName() + "使用成功,仙宠" + cb.getName() + "增加经验值" + add_exp + "此仙宠今日还可享受双倍金丹效果" + (20 - hdjb) + "次";
             RequestProcess.sendMsgBox(rps, str);
           }
 
           if (str != null) {
             ChatLogic.addSystemMessage(ses.getRoleid(), str);
           }
 
           if (mgb.getNum() == 1) {
             flag = false;
             req.setP1(4);
             req.setP2(0);
             RequestMyArticle.send_item_myphysic(req, rps, ses);
             return 1;
           }
           send_item_user_goods_toy(req, rps, ses);
           return 1;
         }
 
         if (upLvl > 0)
         {
           flag = false;
           str = mgb.getName() + "使用成功,仙宠" + cb.getName() + "增加经验值" + add_exp + ",级别提升" + lvl_up + "级";
           RequestProcess.sendMsgBox(rps, str);
         }
         else
         {
           flag = false;
           str = mgb.getName() + "使用成功,仙宠" + cb.getName() + "增加经验值" + add_exp;
           RequestProcess.sendMsgBox(rps, str);
         }
 
         if (str != null) {
           ChatLogic.addSystemMessage(ses.getRoleid(), str);
         }
 
         if (mgb.getNum() == 1) {
           flag = false;
           req.setP1(4);
           req.setP2(0);
           RequestMyArticle.send_item_myphysic(req, rps, ses);
           return 1;
         }
         send_item_user_goods_toy(req, rps, ses);
         return 1;
       }
 
       if (r == 5)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您所选择的仙宠与金丹不对应");
       }
       else if (r == 11)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您所选择的仙宠已高于您10级,不能再使用次物品了");
       }
       else if (r == 21)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "战斗中无法使用物品");
       }
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
     return 1;
   }
 
   public static int send_item_user_goods_do_zz(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int back_actid = req.getP2();
 
     gpPack.setPage_id(4610);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     String nr = "";
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if (mgb != null)
     {
       int standarExp = 0;
       if (gid == 309)
       {
         standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 50;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
         User.playerUpgrade(ses.getSid());
         User.reloadUserRole(ses.getSid());
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
 
         nr = "恭喜您获得50次战斗经验,祝您游戏愉快!";
       }
       else if ((gid == 396) || (gid == 406))
       {
         standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 100;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
         User.playerUpgrade(ses.getSid());
         User.reloadUserRole(ses.getSid());
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
 
         nr = "恭喜您获得100次战斗经验,祝您游戏愉快!";
       }
       else if ((gid == 276) || (gid == 396) || (gid == 403) || (gid == 310))
       {
         standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 200;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
         User.playerUpgrade(ses.getSid());
         User.reloadUserRole(ses.getSid());
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
 
         nr = "恭喜您获得200次战斗经验,祝您游戏愉快!";
       }
       else if ((gid == 277) || (gid == 397) || (gid == 404) || (gid == 311))
       {
         standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 500;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
         User.playerUpgrade(ses.getSid());
         User.reloadUserRole(ses.getSid());
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
 
         nr = "恭喜您获得500次战斗经验,祝您游戏愉快!";
       }
       else if ((gid == 278) || (gid == 398) || (gid == 405) || (gid == 312))
       {
         standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * 1000;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
         User.playerUpgrade(ses.getSid());
         User.reloadUserRole(ses.getSid());
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
 
         nr = "恭喜您获得1000次战斗经验,祝您游戏愉快!";
       }
       else if ((gid == 376) || (gid == 378)) {
         boolean flag = false;
         flag = TitleDAO.addUserYear(ses.getRoleid(), 6, 10);
         if (flag) {
           Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
           VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
           int year = 10;
           if (vip != null) {
             if (vip.getLevel() == 6) {
               year = SanGuoUtil.floatToint(year * 1.2F);
             }
             if (vip.getLevel() == 7) {
               year = SanGuoUtil.floatToint(year * 1.4F);
             }
             if (vip.getLevel() == 8) {
               year = SanGuoUtil.floatToint(year * 1.6F);
             }
           }
           nr = "恭喜您获得" + year + "年的修行";
         } else {
           nr = "一天只能使用一次修行丹或仙丹哦！";
         }
       }
       else if (gid == 345) {
         boolean flag = false;
         flag = TitleDAO.addUserYear(ses.getRoleid(), 7, 100);
         if (flag) {
           Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
           nr = "恭喜您获得100年的修行";
         } else {
           nr = "服务器忙，请稍后再试！";
         }
       }
 
       if ((!nr.equals("")) && (gid != 345) && (gid != 376) && (gid != 378)) {
         ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您使用" + mgb.getName() + "获得" + standarExp + "经验,祝您游戏愉快!");
       }
 
     }
     else if (gid == 276)
     {
       nr = "您没有枣泥粽可以食用了";
     }
     else if (gid == 277)
     {
       nr = "您没有什锦粽可以食用了";
     }
     else if (gid == 278)
     {
       nr = "您没有肉粽可以食用了";
     }
     else if (gid == 376)
     {
       nr = "您没有修行丹可以服用了";
     }
     else if (gid == 396)
     {
       nr = "您没有烤火鸡";
     }
     else if (gid == 397)
     {
       nr = "您没有火鸡王";
     }
     else if (gid == 398)
     {
       nr = "您没有金火鸡";
     }
     else if (gid == 403)
     {
       nr = "您没有珍品腊八粥";
     }
     else if (gid == 404)
     {
       nr = "您没有贡品腊八粥";
     }
     else if (gid == 405)
     {
       nr = "您没有御用腊八粥";
     }
     else if (gid == 406)
     {
       nr = "您没有腊八粥";
     }
     else if (gid == 309)
     {
       nr = "您没有元宵";
     }
     else if (gid == 310)
     {
       nr = "您没有枣泥元宵";
     }
     else if (gid == 311)
     {
       nr = "您没有精品元宵";
     }
     else if (gid == 312)
     {
       nr = "您没有贡品元宵";
     }
 
     RequestProcess.sendCancelQRTN(rps);
 
     RequestProcess.sendMsgBox(rps, nr);
 
     if (back_actid == 6066) {
       req.setP1(0);
       req.setP2(0);
       return RequestHD.send_hd_page(req, rps, ses);
     }
     req.setP1(4);
     return RequestMyArticle.send_item_myphysic(req, rps, ses);
   }
 
   public static int use_gold_volume(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int state = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(20000);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("金砖卷");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     String nr = "";
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if (mgb != null)
     {
       int type = 1;
       if (gid == 386) {
         type = 2;
       }
       User_gold_volume bean = Goods_Logic.select_User_gold_Volume(ses.getRoleid(), type);
       if (bean != null) {
         if ((gid == 385) && (bean.getState() == 1))
         {
           if (state == 1) {
             if (bean.getAdd_date().getTime() + 259200000L - System.currentTimeMillis() > 0L) {
               if (User.getLvl(ses.getSid()) >= 25) {
                 if (bean.getGold() > 0) {
                   int id = TempLogic.userAddGold(ses.getRoleid(), 500, 61, 0, 0);
                   if (id == 1) {
                     Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 4);
                     MTK_DAO.update_User_gold_Volume(ses.getRoleid());
                     FluctuantCache.getInstance().terminateCacheObject("select_User_gold_Volume|" + ses.getRoleid() + "|" + bean.getState());
                     RequestProcess.sendMsgBox(rps, "恭喜您500金砖，请您再接再厉后面的内容会更加丰富多彩");
                     req.setP1(4);
                     req.setP2(0);
                     req.setP3(0);
                     req.setP4(0);
                     req.setP5(0);
                     return RequestMyArticle.send_item_myphysic(req, rps, ses);
                   }
                 } else {
                   Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 4);
                   flag = false;
                   RequestProcess.sendMsgBox(rps, "您的奖励已经领取过了，此物品即将消失");
                 }
               } else {
                 flag = false;
                 RequestProcess.sendMsgBox(rps, "您还未到25级，无法获取活动金砖，请您加油升级哦~！");
               }
             } else {
               Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 4);
               flag = false;
               RequestProcess.sendMsgBox(rps, "很可惜您未在规定的时间内达到要求,请您不要灰心,后面的活动将更丰富，此物品即将消失");
             }
           }
 
           String time = SanGuoUtil.getLeavingTime(Util.formatTime(bean.getAdd_date().getTime() + 259200000L, "yyyy-MM-dd HH:mm:ss"));
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("剩余时间" + time);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           String enddate = Util.formatTime(bean.getAdd_date().getTime() + 259200000L, "yyyy-MM-dd HH:mm:ss");
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("三天内达到25级即可激活此金砖券免费领取500金砖，有效期至：" + enddate + "，到期未领取系统自动回收。");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("三天内达到25级可领取的金砖余额为：" + bean.getGold());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("兑换金砖");
           gpibean.setAct_id(20000);
           gpibean.setP1(gid);
           gpibean.setP2(1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         if ((gid == 386) && (bean.getState() == 2)) {
           if (state == 1) {
             if (bean.getAdd_date().getTime() + 864000000L - System.currentTimeMillis() > 0L) {
               if (User.getLvl(ses.getSid()) >= 30) {
                 if (bean.getGold() > 0) {
                   int id = TempLogic.userAddGold(ses.getRoleid(), 1000, 61, 0, 0);
                   if (id == 1) {
                     Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 4);
                     MTK_DAO.update_User_gold_Volume(ses.getRoleid());
                     FluctuantCache.getInstance().terminateCacheObject("select_User_gold_Volume|" + ses.getRoleid() + "|" + bean.getState());
                     RequestProcess.sendMsgBox(rps, "恭喜您获得1000金砖，请您再接再厉后面的内容会更加丰富多彩");
                     req.setP1(4);
                     req.setP2(0);
                     req.setP3(0);
                     req.setP4(0);
                     req.setP5(0);
                     return RequestMyArticle.send_item_myphysic(req, rps, ses);
                   }
                 } else {
                   Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 4);
                   flag = false;
                   RequestProcess.sendMsgBox(rps, "您的奖励已经领取过了，此物品即将消失");
                 }
               } else {
                 flag = false;
                 RequestProcess.sendMsgBox(rps, "您还未到30级，无法获取活动金砖，请您加油升级哦~！");
               }
             }
             else {
               Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 4);
               flag = false;
               RequestProcess.sendMsgBox(rps, "很可惜您未在规定的时间内达到要求,请您不要灰心,后面的活动将更丰富，此物品即将消失");
             }
 
           }
 
           String time = SanGuoUtil.getLeavingTime(Util.formatTime(bean.getAdd_date().getTime() + 864000000L, "yyyy-MM-dd HH:mm:ss"));
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("剩余时间" + time);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           String enddate = Util.formatTime(bean.getAdd_date().getTime() + 864000000L, "yyyy-MM-dd HH:mm:ss");
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("十天内达到30级即可激活此金砖券免费领取1000金砖，有效期至：" + enddate + "，到期未领取系统自动回收。");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("十天内达到30级可领取的金砖余额为：" + bean.getGold());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("兑换金砖");
           gpibean.setAct_id(20000);
           gpibean.setP1(gid);
           gpibean.setP2(1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       } else {
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统错误，请联系客服解决");
       }
 
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有金砖卷了");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_item_use_jn_goods_num(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int cid = req.getP2();
     int skillid = req.getP3();
     int qr = req.getP4();
     int lastpage = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(2009);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     if (lastpage == 1)
       gpPack.setRtn_act_id(2051);
     else {
       gpPack.setRtn_act_id(lastpage);
     }
 
     if (lastpage == 1106) {
       gpPack.setRtn_p1(cid);
       gpPack.setRtn_p2(skillid);
     } else if (lastpage == 1) {
       gpPack.setRtn_p1(skillid);
     } else {
       gpPack.setRtn_p1(gid);
       gpPack.setRtn_p2(cid);
     }
     gpPack.setRtn_p3(1);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (SanGuoUtil.SYS_IS_BUSY) {
       RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
       return 1;
     }
 
     MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if (mygoods != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您的" + mygoods.getName() + "还剩余" + mygoods.getNum() + "个");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       RequestProcess.sendMsgBox(rps, "您没有此物品");
 
       req.setP1(0);
       req.setP2(0);
       req.setP3(0);
       req.setP4(0);
       req.setP5(0);
       RequestMyArticle.send_item_myphysic(req, rps, ses);
 
       return 1;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请输入数量(1-10)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("1");
     gpibean.setP1(2);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("确定");
     gpibean.setAct_id(2022);
     gpibean.setP1(gid);
     gpibean.setP2(cid);
     gpibean.setP3(skillid);
     gpibean.setP4(qr);
     gpibean.setP5(lastpage);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("注：每次最多只能使用10颗");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   private static int getStandarExp(MyGoodsBean mgb, CortegeBean cb) {
     int add_exp = 0;
     if (mgb.getId() == 147) {
       if (cb.getSort() == 4)
         add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 150;
       else {
         add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 100;
       }
     }
     else if (mgb.getId() == 148) {
       if (cb.getSort() == 4)
         add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 225;
       else {
         add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 150;
       }
     }
     else if (mgb.getId() == 149) {
       if (cb.getSort() == 4)
         add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 300;
       else
         add_exp = SanGuoLogic.getStandarExp(cb.getLvl()) * 200;
     }
     return add_exp;
   }
 
   public static int send_item_user_goods_qsf(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int state = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(6040);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if (state == 1) {
       if ((gid == 402) && (mgb != null)) {
         ArrayList list = new ArrayList();
         list = NPCLogic.getSHJnpcid(3);
         int id = rnd.nextInt(list.size());
         NPCBean bean = NPCLogic.getNpcInfo(((NPCBean)list.get(id)).getNpcid());
         if (bean != null) {
           if (CortegeDAO.checkHDSendCortegeRole(ses.getRoleid())) {
             if (Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2) == 1) {
               int cid = CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 6);
               if (cid > 0) {
                 CortegeDAO.updateLuckeyUserGetCortege(ses.getRoleid(), cid);
                 RequestProcess.sendMsgBox(rps, "由于您在请神时灰常虔诚，金仙" + bean.getName() + "倍受感动，决定下凡助您一臂之力！");
                 ChatLogic.addSystemMessage(ses.getRoleid(), "由于您在请神时灰常虔诚，金仙" + bean.getName() + "倍受感动，决定下凡助您一臂之力！");
                 ChatLogic.sendWordChat(User.getUserName(ses.getSid()) + "(id" + ses.getRoleid() + ")使用请神符，口中默念“汉风护佑”！只见得云端光芒万丈，金仙" + bean.getName() + "踏五彩祥云飘然而来。");
               } else {
                 RequestProcess.sendMsgBox(rps, "系统忙，请稍后再点击领取");
               }
             } else {
               RequestProcess.sendMsgBox(rps, "您没有'请神符'了");
             }
           } else {
             Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
             RequestProcess.sendMsgBox(rps, "很可惜,您没有请到金仙,请不要气馁,下一次有可能就是您了");
           }
         }
         else RequestProcess.sendMsgBox(rps, "系统错误，请返回重新领取");
       }
       else if (gid != 402) {
         RequestProcess.sendMsgBox(rps, "使用'请神符'出错了，请稍后再尝试");
       } else {
         RequestProcess.sendMsgBox(rps, "您没有'请神符'了");
         req.setP1(4);
         req.setP2(0);
         req.setP3(0);
         RequestMyArticle.send_item_myphysic(req, rps, ses);
       }
 
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请神符请在获得后半小时内使用，默念“汉风保佑”即有机会召唤到随机金仙一名！");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (gid == 402)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定使用");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6400);
       gpibean.setP1(402);
       gpibean.setP2(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
   public static int open_jinxian_paihang(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     String str = null;
     int gid = req.getP1();
     int state = req.getP2();
      
     boolean flag = true;
 
     gpPack.setPage_id(5004);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("排行奖励");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     
     ArrayList list = new ArrayList();
     
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("如果您想看到金仙的造型可选下面选项进入'金仙馆查看'");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);

     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(60);
     gpibean.setContent("进入'金仙馆'");
     gpibean.setAct_id(1437);
     gpibean.setP1(89);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
     if(gid==499) {
    	 list = NPCLogic.getJinXianGuanNpc2(3, 6);
     } else if(gid==500) {
    	 list = NPCLogic.getJinXianGuanNpc2(3, 3);
     }else if(gid==501){
    	 list = NPCLogic.getJinXianGuanNpc2(3, 1);
     }
     if (list.size() == 0)
     {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("获取数据失败，请您尝试重新进入本页面");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
       }
       else
       {
         for (int i = 0; i < list.size(); i++) {
           NPCBean bean = (NPCBean)list.get(i);
           bean.setName(bean.getName().replaceAll("元神", ""));
   
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(5518);
           gpibean.setP1(bean.getNpcid());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(53);
                 gpibean.setContent("领取");
                 gpibean.setAct_id(5005);
                 gpibean.setP1(0);
                 gpibean.setP2(gid);
                 gpibean.setP3(bean.getNpcid());
                 gpibean.setP4(bean.getOpen_lvl());
                 gpibean.setIs_NewLine(2);
                 gpPack.list.add(gpibean);
               }
          }
     if (flag)
     {
    	 rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
   public static int open_jinxian_paihang_get(SanguoRequest req, SanguoResponse rps, Session ses)
   {
	   
	     String str = null;
	     int gid = req.getP2();
	     int npc_id = req.getP3();
	     int open_lv=req.getP4();
	     int state=req.getP1();
	     if (state == 0) {
	         RequestProcess.sendMsgBox_Sel_Type3(rps, "您确定要领取排行奖励的可选金仙么？", "确定", 5005, 1,gid, npc_id, open_lv,0, "取消", 5005, 2, 0, 0, 0, 0);
	       }
	       if (state == 2) {
	         RequestProcess.sendMsgBox(rps, "您取消了领取金仙");
	         return 1;
	       }
	       NPCBean npc = NPCLogic.getNpcInfo(npc_id);
	       MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
	       if(state==1) {
	    	   if(mgb!=null) {
	    	   if (npc != null && Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2) == 1) {
	    		   int cortegeid = CortegeLogic.insertCortege(ses.getRoleid(), npc.getNpcid(), 7);
	    		   if(cortegeid > 1) {
	    		    RequestProcess.sendMsgBox(rps, "恭喜您成功领取到金仙-" + npc.getName());
	    		    ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜!您领取了排行奖励获得了"+npc.getName()+",祝您在游戏愉快.");
	    		    req.setP1(4); req.setP2(0); req.setP3(0); req.setP4(0); req.setP5(0);
	    		    RequestMyArticle.send_item_myphysic(req,rps,ses);
	    	   }else {
	    		   RequestProcess.sendMsgBox(rps, "领取失败，请联系管理员");
	    	   }
	       }else {
	    	   RequestProcess.sendMsgBox(rps, "系统"+npc.getName()+"出错，请联系管理员");
	       }
	       }else {
	    	   RequestProcess.sendMsgBox(rps, "您没有这个道具");
	       }
	       }
	     return 1;
   }
   public static int open_qiandaizi(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     String str = null;
     int gid = req.getP1();
     int state = req.getP2();
      
     boolean flag = true;
 
     gpPack.setPage_id(5001);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
       if ((gid == 496) && (mgb != null)) {
             if (Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2) == 1) {
            	 int money=1000;
                 money += new Random().nextInt(9000);
               if ((money > 0 )&& (RoleDAO.updateRoleAtt(ses.getRoleid(), money, "update xiyou_user_role set silver = silver + ? where id = ?"))) {
            	   UserRole ur = User.reloadUserRole(ses.getRoleid());
                 str= "恭喜您使用了钱袋子获得"+money+"银两！";
                 GoodsDAO.saveLog_Money(ses.getRoleid(), money,5,0,0, ur.getSilver());
               } else {
                 RequestProcess.sendMsgBox(rps, "系统忙，请稍后再使用");
               }
             } else {
               RequestProcess.sendMsgBox(rps, "您没有'钱袋子'了");
             }
       }
       else if (gid != 496) {
         RequestProcess.sendMsgBox(rps, "使用'钱袋子'出错了，请稍后再尝试");
       } else {
         RequestProcess.sendMsgBox(rps, "您没有'钱袋子'了");
         req.setP1(4);
         req.setP2(0);
         req.setP3(0);
         RequestMyArticle.send_item_myphysic(req, rps, ses);
       }
       if(str != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(str);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("继续打开");
       gpibean.setP1(496);
       gpibean.setAct_id(5001);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       }
     if (flag)
     {
    	 rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
   public static int zanzhu_jinquan(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     String str = null;
     int gid = req.getP1();
     int state = req.getP2();
     int money = 0;
     long time=System.currentTimeMillis();
     boolean flag = true;
 
     gpPack.setPage_id(5002);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if((gid>0)&&(mgb != null)) {
     if(gid==424) {money=10;}
     if(gid==425) {money=30;}
     if(gid==426) {money=50;}
     if(gid==427) {money=100;}
     if(gid==497) {money=300;}
     if(gid==498) {money=500;}
             if (Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2) == 1) {
               if ((money > 0 &&(mgb != null))) {
            	   UserRole ur = User.reloadUserRole(ses.getRoleid());
            	   TempLogic.userAddGold(ses.getRoleid(),money*100, 2, 0, 0);
            	   PayUtil.skyPayPresent(ses.getRoleid(),money*100);
                 str= "感谢您的赞助，获得"+money*100+"金砖！";
                 ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜!您提交的赞助已经确认,获得了"+money*100+"金砖,祝您在游戏愉快.");
				PayDAO.insertIOS_Pay(ses.getRoleid(),money*100, money, 9000, time+"-ios-"+ses.getRoleid()+"-"+money, 1, "1",1) ;
                 GoodsDAO.saveLog_Gold(ses.getRoleid(), money*100,8,0,0, ur.getGold());
               } else {
                 RequestProcess.sendMsgBox(rps, "系统忙，请稍后再使用");
               }
             } else {
               RequestProcess.sendMsgBox(rps, "您没有'金券'了");
             }
       }
       else if (gid != 427&&gid != 426&&gid != 425&&gid != 424&&gid != 497&&gid != 498) {
         RequestProcess.sendMsgBox(rps, "使用'金券'出错了，请稍后再尝试");
       } else {
         RequestProcess.sendMsgBox(rps, "您没有'金券'了");
         req.setP1(4);
         req.setP2(0);
         req.setP3(0);
         RequestMyArticle.send_item_myphysic(req, rps, ses);
       }
       if(str != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(str);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
       }
     if (flag)
     {
    	 rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
   public static int send_item_use_goods_std(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int backtype = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(6207);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (backtype == 1)
     {
       gpPack.setRtn_act_id(1009);
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if ((mgb != null) && (gid == 418))
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("使用" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       ArrayList<CortegeBean> list2 = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
       ArrayList list = new ArrayList();
       for (CortegeBean bean : list2)
       {
         if (bean.getLvl() < User.getFJLvlLimit(bean.getRoletype())) {
           list.add(bean);
         }
 
       }
 
       if (list.size() == 0)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您没有可使用这个物品的仙宠");
       }
       else
       {
         int N = 0;
         if (list.size() % 100 > 0)
         {
           N = list.size() / 100;
           N++;
         }
         else
         {
           N = list.size() / 100;
         }
 
         int pageid = req.getP5();
         if (pageid >= N)
         {
           pageid = 0;
         }
         if (N > 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("更多");
           gpibean.setAct_id(6207);
           gpibean.setP1(gid);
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
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(bean.getLvl() + "级" + bean.getName() + "(" + NPCLogic.getNpcSort(bean.getSort()).getName() + ")");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("选择");
             gpibean.setAct_id(2010);
             gpibean.setP1(gid);
             gpibean.setP2(bean.getId());
             gpibean.setP3(9);
             gpibean.setP4(backtype);
             gpibean.setP5(6207);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
         }
 
       }
 
     }
     else
     {
       if (backtype == 1)
       {
         flag = false;
         req.setP1(4);
         req.setP2(0);
         RequestMyArticle.send_item_myphysic(req, rps, ses);
         return 1;
       }
 
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_use_goods_std_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int gid = req.getP1();
     int cid = req.getP2();
     int qr = req.getP3();
     int lasetpage = req.getP5();
     int count = 0;
     try {
       count = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
     if (SanGuoUtil.SYS_IS_BUSY) {
       RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
       return 1;
     }
 
     if ((count <= 0) || (count > 10)) {
       RequestProcess.sendMsgBox(rps, "输入错误,请重新输入");
       return 1;
     }
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
 
     if ((mgb != null) && 
       (count > mgb.getNum())) {
       RequestProcess.sendMsgBox(rps, "数量不足,请重新输入");
       return 1;
     }
 
     if ((cb != null) && (cb.getLvl() >= User.getFJLvlLimit(cb.getRoletype()))) {
       RequestProcess.sendMsgBox(rps, "您的仙宠已升至满级,不需要再使用[仙宠神通丹]");
       return 1;
     }
 
     int r = 0;
     int cb_lvl = cb.getLvl();
     int cb_exp = cb.getExp();
     int user_lvl = User.getLvl(ses.getSid());
     int add_exp = 0;
     int lvl_up = 0;
     int use_lvl = 0;
 
     int hdjb = 0;
     boolean hdqj = false;
     if ((qr == 9) && (mgb != null) && (cb != null) && (gid == 418))
     {
       if (User.isFight(ses.getSid()))
       {
         r = 21;
       }
       else
       {
         add_exp = 10000;
 
         add_exp *= count;
 
         cb.setExp(cb.getExp() + add_exp);
         int hp = cb.getHp(); int mp = cb.getMp();
 
         int lvl = SanGuoLogic.getLvlByCurExp(cb.getExp());
         VipRoleInfo vip = null;
         if (lvl < 71) {
           vip = VipLogic.getUserVipInfo(ses.getRoleid());
         }
         boolean nomal = true;
         if (vip != null) {
           nomal = false;
           if ((vip.getLevel() >= 1) && (vip.getLevel() < 5) && (lvl > 30))
             nomal = true;
           else if ((vip.getLevel() == 5) && (lvl > 40))
             nomal = true;
           else if ((vip.getLevel() == 6) && (lvl > 50))
             nomal = true;
           else if ((vip.getLevel() == 7) && (lvl > 60))
             nomal = true;
           else if ((vip.getLevel() == 8) && (lvl > 70))
             nomal = true;
         }
         else {
           nomal = true;
         }
 
         if ((User.getTransformTimes(User.getRoleType(ses.getSid())) <= User.getTransformTimes(cb.getRoletype())) && (lvl > user_lvl + 10) && (nomal)) {
           r = 11;
         } else {
           if (lvl > cb.getLvl())
           {
             lvl_up = lvl - cb.getLvl();
             use_lvl = lvl;
             if ((cb.getSort() == 5) && (
               (cb.getLvl() == 20) || (cb.getLvl() == 50))) {
               cb.setCzl(cb.getCzl() + 0.1F);
             }
 
             float czl = 0.0F;
             if (cb.getLvl() < 20)
               czl = cb.getCzl() - 0.2F;
             else if ((cb.getLvl() >= 20) && (cb.getLvl() < 50)) {
               czl = cb.getCzl() - 0.1F;
             }
             hp = Formulary.calcNpcMaxHp(cb.getId(), cb.getLvl() + (lvl - cb.getLvl()), cb.getHp_p() + (lvl - cb.getLvl()), cb.getCzl(), cb.getHp_ini());
             mp = Formulary.calcNpcMaxMp(cb.getLvl() + (lvl - cb.getLvl()), cb.getMp_p() + (lvl - cb.getLvl()), cb.getCzl(), cb.getMp_ini());
 
             int upLvl = lvl - cb.getLvl();
             for (int i = 0; i < upLvl; i++)
             {
               cb.setAttpoint(cb.getAttpoint() + 4);
               cb.setAp_p(cb.getAp_p() + 1);
               cb.setSp_p(cb.getSp_p() + 1);
               cb.setHp_p(cb.getHp_p() + 1);
               cb.setMp_p(cb.getMp_p() + 1);
 
               if (cb.getMqd() + 100 > 200000)
               {
                 cb.setMqd(200000);
               }
               else
               {
                 cb.setMqd(cb.getMqd() + 100);
               }
             }
 
             SiteBean site = User.getUserCurSite(ses.getSid());
             RequestProcess.process_SEND_MAP_CORTEGE(req, rps, ses, site);
           }
 
           if (add_exp > 0) {
             if (Goods_Logic.userAddGoods(ses.getRoleid(), gid, -count, 2) == 1)
             {
               CortegeLogic.cortegeUpLvl(cb.getId(), cb.getAttpoint(), mp, hp, cb.getAp_p(), cb.getSp_p(), cb.getHp_p(), cb.getMp_p(), lvl, cb.getExp(), cb.getMqd());
 
               CortegeLogic.terminateCortegeList(ses.getRoleid());
               r = 1;
             } else {
               r = 9;
             }
           }
           else r = 22;
 
         }
 
       }
 
     }
 
     if ((mgb != null) && (cb != null))
     {
       if (r == 1)
       {
         int lvl = SanGuoLogic.getLvlByCurExp(cb_exp + add_exp);
         int upLvl = lvl - cb_lvl;
 
         if (upLvl > 0)
         {
           String str = mgb.getName() + "使用成功,仙宠" + cb.getName() + "增加经验值" + add_exp + ",级别提升至" + lvl + "级";
           RequestProcess.sendMsgBox(rps, str);
         }
         else
         {
           String str = mgb.getName() + "使用成功,仙宠" + cb.getName() + "增加经验值" + add_exp;
           RequestProcess.sendMsgBox(rps, str);
         }
 
         send_item_use_xfs_goods_num(req, rps, ses);
         return 1;
       }
 
       if (r == 6)
       {
         RequestProcess.sendMsgBox(rps, "输入错误,请重新输入");
       } else if (r == 9) {
         RequestProcess.sendMsgBox(rps, "操作太快了,请稍后再试.");
       }
       else if (r == 11)
       {
         VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
         if (vip != null) {
           if (vip.getLevel() < 1)
             RequestProcess.sendMsgBox(rps, "您所选择的仙宠已高于您10级,不能再使用[仙宠神通丹],成为vip1可使30级内的仙宠参战");
           else if (vip.getLevel() < 4)
             RequestProcess.sendMsgBox(rps, "您所选择的仙宠不能再使用[仙宠神通丹]了,成为vip4可使40级内的仙宠参战，也可使40级内仙宠继续使用[仙宠神通丹]");
           else if (vip.getLevel() < 6)
             RequestProcess.sendMsgBox(rps, "您所选择的仙宠不能再使用[仙宠神通丹]了,成为vip6可使50级内的仙宠参战，也可使50级内仙宠继续使用[仙宠神通丹]");
           else if (vip.getLevel() < 7)
             RequestProcess.sendMsgBox(rps, "您所选择的仙宠不能再使用[仙宠神通丹]了,成为vip7可使60级内的仙宠参战，也可使60级内仙宠继续使用[仙宠神通丹]");
           else if (vip.getLevel() < 8)
             RequestProcess.sendMsgBox(rps, "您所选择的仙宠不能再使用[仙宠神通丹]了,成为vip8可使70级内的仙宠参战，也可使70级内仙宠继续使用[仙宠神通丹]");
         }
         else {
           RequestProcess.sendMsgBox(rps, "您所选择的仙宠已高于您10级,不能再使用[仙宠神通丹],成为vip1可使30级内的仙宠参战");
         }
       }
       else if (r == 21)
       {
         RequestProcess.sendMsgBox(rps, "战斗中无法使用物品");
       } else {
         RequestProcess.sendMsgBox(rps, "物品使用错误，请返回重新尝试");
       }
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
       send_item_use_xfs_goods_num(req, rps, ses);
     }
     return 1;
   }
 
   public static int use_72bian(final SanguoRequest req, final SanguoResponse rps, final Session ses) {
       final GLN_Page_Pack gpPack = new GLN_Page_Pack();
       GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
       final int gid = req.getP1();
       final int change = req.getP2();
       final int heaid = req.getP3();
       final boolean flag = true;
       gpPack.setPage_id(6213);
       gpPack.setPage_type(2);
       gpPack.setTitle("");
       gpPack.setImgId(0);
       gpPack.setPage_style(2);
       gpPack.setRtn_act_id(1055);
       gpPack.setRtn_p1(4);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
       final MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
       if (mgb != null) {
           if (change == 1 && heaid != 0) {
               RequestProcess.sendMsgBox_Sel_Type3(rps, "您确定要更改头像吗？", "确定", 2071, heaid, 0, 0, 0, 0, "取消", 1055, 4, 0, 0, 0, 0);
               return 1;
           }
           gpPack.setTitle(mgb.getName());
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("使用" + mgb.getName());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           final int[] headers = RequestItem.change_header[User.getSex(ses.getSid())];
           int N = 0;
           if (headers.length % 6 > 0) {
               N = headers.length / 6;
               ++N;
           }
           else {
               N = headers.length / 6;
           }
           int pageid = req.getP5();
           if (pageid >= N) {
               pageid = 0;
           }
           if (N > 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("更多");
               gpibean.setAct_id(6213);
               gpibean.setP1(gid);
               gpibean.setP5(pageid + 1);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
           }
           final int pAGE_COUNT = 6;
           final int start = pAGE_COUNT * pageid;
           if (headers.length > 0) {
               for (int i = start; i < start + pAGE_COUNT && i < headers.length; ++i) {
                   final int id = headers[i];
                   if (i % 2 == 0) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean.setType(80);
                       final int header = id + 100000;
                       gpibean.setContent(new StringBuilder(String.valueOf(header)).toString());
                       gpibean.setIs_NewLine(1);
                       gpPack.list.add(gpibean);
                   }
                   else {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean.setType(80);
                       final int header = id + 100000;
                       gpibean.setContent(new StringBuilder(String.valueOf(header)).toString());
                       gpibean.setIs_NewLine(2);
                       gpPack.list.add(gpibean);
                   }
                   gpibean = new GLN_Page_Item_Bean();
                   gpibean.setType(62);
                   gpibean.setContent("选择");
                   gpibean.setAct_id(6213);
                   gpibean.setP1(gid);
                   gpibean.setP2(1);
                   gpibean.setP3(id);
                   gpibean.setIs_NewLine(0);
                   gpPack.list.add(gpibean);
                   if (i % 2 == 1) {
                       gpibean = new GLN_Page_Item_Bean();
                       gpibean.setType(10);
                       gpibean.setContent("");
                       gpibean.setIs_NewLine(1);
                       gpPack.list.add(gpibean);
                   }
               }
           }
           if (N > 1) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("更多");
               gpibean.setAct_id(6213);
               gpibean.setP1(gid);
               gpibean.setP5(pageid + 1);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
           }
       }
       else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您没有这个物品");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
       }
       if (flag) {
           rps.bufHT.put(600, gpPack);
       }
       return 1;
   }
 
   public static int send_cortegeUpgrade(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int gid = req.getP1();
     int cid = req.getP2();
     int page = req.getP3();
 
     req.setP1(0);
     req.setP2(0);
     req.setP3(0);
 
     gpPack.setPage_id(6027);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if (mgb != null)
     {
       CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
       if (cortege != null)
       {
         if (cortege.getLvl() >= User.getFJLvlLimit(cortege.getRoletype())) {
           RequestProcess.sendMsgBox(rps, "选择仙宠错误");
           return 1;
         }
         int fightcount = HDUtil.getFightCountByGid(gid);
         if (fightcount > 0) {
           int addexp = SanGuoLogic.getStandarExp(cortege.getLvl()) * fightcount;
           cortege.setExp(cortege.getExp() + addexp);
 
           int hp = cortege.getHp(); int mp = cortege.getMp();
 
           int lvl = SanGuoLogic.getLvlByCurExp(cortege.getExp());
           if (lvl > cortege.getLvl())
           {
             hp = Formulary.calcNpcMaxHp(cortege.getId(), cortege.getLvl() + 1, cortege.getHp_p() + 1, cortege.getCzl(), cortege.getHp_ini());
             mp = Formulary.calcNpcMaxMp(cortege.getLvl() + 1, cortege.getMp_p() + 1, cortege.getCzl(), cortege.getMp_ini());
 
             int upLvl = lvl - cortege.getLvl();
             for (int i = 0; i < upLvl; i++)
             {
               cortege.setAttpoint(cortege.getAttpoint() + 4);
               cortege.setAp_p(cortege.getAp_p() + 1);
               cortege.setSp_p(cortege.getSp_p() + 1);
               cortege.setHp_p(cortege.getHp_p() + 1);
               cortege.setMp_p(cortege.getMp_p() + 1);
 
               if (cortege.getMqd() + 100 > 200000)
               {
                 cortege.setMqd(200000);
               }
               else
               {
                 cortege.setMqd(cortege.getMqd() + 100);
               }
             }
 
           }
 
           if (Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2) == 1)
           {
             CortegeLogic.cortegeUpLvl(cortege.getId(), cortege.getAttpoint(), mp, hp, cortege.getAp_p(), cortege.getSp_p(), cortege.getHp_p(), cortege.getMp_p(), lvl, cortege.getExp(), cortege
               .getMqd());
 
             CortegeLogic.terminateCortegeList(ses.getRoleid());
 
             String content = "使用" + mgb.getName() + "成功,仙宠" + cortege.getName() + "增加" + fightcount + "次战斗经验(" + addexp + ").";
             RequestProcess.sendMsgBox(rps, content);
             ChatLogic.addSystemMessage(ses.getRoleid(), content);
           }
 
           req.setP1(gid);
           req.setP2(page);
           return RequestActivity.send_cortege_exp_ys_page(req, rps, ses);
         }
         RequestProcess.sendMsgBox(rps, "战斗次数经验为0,请联系客服");
         return 1;
       }
 
       RequestProcess.sendMsgBox(rps, "选择仙宠错误");
 
       return 1;
     }
 
     Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
     if (gb != null) {
       RequestProcess.sendMsgBox(rps, "亲,您没有" + gb.getName() + ",无法给仙宠添加经验哟!");
     }
     req.setP1(gid);
     req.setP2(0);
     req.setP3(0);
     req.setP4(0);
     return RequestActivity.send_cortege_exp_ys_page(req, rps, ses);
   }
 
   public static int useZhaoMuXianChongGoods(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(6070);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("招募仙宠");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int r = PubLogic.do_zm(ses.getRoleid(), gid);
     if (r > 0)
     {
       CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), r);
 
       String tx = "";
       switch (cb.getSort())
       {
       case 2:
         tx = "帅才";
         break;
       case 3:
         tx = "金仙";
         break;
       case 4:
         tx = "散仙";
         break;
       case 5:
         tx = "仙宠";
       }
 
       if (cb != null)
       {
         String tishi = "";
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
           tishi = ",由于随行仙宠数量已满,仙宠已留守在童子处.";
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(tishi);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         ChatLogic.addSystemMessage(ses.getRoleid(), "成功召唤出仙宠" + cb.getName() + "(" + tx + ")" + tishi);
         if(cb.getSort()==3) {
          ChatLogic.addWorldChat("恭喜" + User.getRoleName(ses.getSid()) + "使用唤神符，成功抽取到金仙" + cb.getName() + "元神.", 4, cb.getId(), cb.getName());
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
       String str_g = "唤神符";
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您没有" + str_g + ",无法雇佣仙宠.");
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
 
   public static int send_item_use_goods_lucky_star(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     int type = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(6152);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("购买宝物");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
     gpPack.setPage_tab(1);
     gpPack.setPage_action(1);
 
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
     MyGoodsBean mgbBean = Goods_Logic.getMyGoods(ses.getRoleid(), 435);
     if ((mgbBean != null) && (mgbBean.getNum() > 0)) {
       gpPack.list = treasure_goods(req, rps, ses);
     } else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有幸运星!");
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static ArrayList<GLN_TAB> treasure_goods(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
     GLN_TAB tab = new GLN_TAB();
     ArrayList tablist = new ArrayList();
     ArrayList itemlist = new ArrayList();
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     int type = 0;
     int cid = req.getCid();
     int forcount = 3;
     if ((cid == 1003) || (cid == 119) || (cid == 291) || (cid == 359))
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
       } else if (k == 1) {
         type = 2;
         tab = new GLN_TAB();
         tab.setPage_id(2);
         tab.setPage_type(2);
         tab.setPage_style(3);
         tab.setTitle("灵珠仙丹");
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
           for (int i = 0; i < list.size(); i++)
           {
             MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean2 = new GLN_Page_Item_Bean();
             itemlist = new ArrayList();
             gpibean2.setType(10);
             gpibean2.setContent(bean.getName() + "(" + bean.getPrice() / 2 + "金砖)");
             gpibean2.setIs_NewLine(1);
             itemlist.add(gpibean2);
             gpibean.setItem(itemlist);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("购买");
             act.setAct_id(6153);
             act.setP1(bean.getId());
             gpibean.button.add(act);
 
             act = new GLN_List_Page_Item_Bean();
             act.setName("详细");
             act.setAct_id(6155);
             act.setP1(bean.getId());
             act.setP2(1);
             gpibean.button.add(act);
 
             tab.list.add(gpibean);
           }
         }
       } else if (k == 1) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("初级仙宠金丹(30金砖)");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("购买");
         act.setAct_id(6153);
         act.setP1(147);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(6155);
         act.setP1(147);
         act.setP2(2);
         gpibean.button.add(act);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("高级仙宠金丹(40金砖)");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("购买");
         act.setAct_id(6153);
         act.setP1(148);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(6155);
         act.setP1(148);
         act.setP2(2);
         gpibean.button.add(act);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("特级仙宠金丹(50金砖)");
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
         act.setAct_id(6155);
         act.setP1(149);
         act.setP2(2);
         gpibean.button.add(act);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("一级灵珠(20金砖)");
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
         act.setAct_id(6155);
         act.setP1(131);
         act.setP2(2);
         gpibean.button.add(act);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("二级灵珠(30金砖)");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("购买");
         act.setAct_id(6153);
         act.setP1(132);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(6155);
         act.setP1(132);
         act.setP2(2);
         gpibean.button.add(act);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("三级灵珠(40金砖)");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("购买");
         act.setAct_id(6153);
         act.setP1(133);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(6155);
         act.setP1(133);
         act.setP2(2);
         gpibean.button.add(act);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("四级灵珠(50金砖)");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("购买");
         act.setAct_id(6153);
         act.setP1(134);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(6155);
         act.setP1(134);
         act.setP2(2);
         gpibean.button.add(act);
         tab.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean2.setType(10);
         gpibean2.setContent("五级灵珠(60金砖)");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("购买");
         act.setAct_id(6153);
         act.setP1(135);
         gpibean.button.add(act);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("详细");
         act.setAct_id(6155);
         act.setP1(135);
         act.setP2(2);
         gpibean.button.add(act);
         tab.list.add(gpibean);
       }
       tablist.add(tab);
     }
 
     return tablist;
   }
 
   public static int send_treasure_buy(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(6153);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("购买宝物");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(6152);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("您现有" + TempLogic.getUserGold(ses.getRoleid()) + "金砖");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     Goods_Bean mgb = Goods_Logic.getGoodsInfo(gid);
     if (mgb.getPrice() <= 0) {
       return 2;
     }
     if (mgb != null)
     {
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
       gpibean.setType(10);
       gpibean.setContent("数量:1");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("确定购买");
       gpibean.setAct_id(6154);
       gpibean.setP1(gid);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "系统没有这个物品");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_treasure_buy_confirm(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int gid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(6154);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("购买宝物");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(6153);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Goods_Bean mgb = Goods_Logic.getGoodsInfo(gid);
 
     if (mgb != null)
     {
       if (mgb.getPrice() <= 0) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "该物品不能购买!");
       } else if (TempLogic.getUserGold(ses.getRoleid()) < mgb.getPrice() / 2)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的金砖不足!");
       } else {
         MyGoodsBean mgbBean = Goods_Logic.getMyGoods(ses.getRoleid(), 435);
         if ((mgbBean != null) && (mgbBean.getNum() > 0)) {
           if (TempLogic.userAddGold(ses.getRoleid(), 0 - mgb.getPrice() / 2, 6, gid, 1) == 1)
           {
             Goods_Logic.userAddGoods(ses.getRoleid(), gid, 1, 1);
             Goods_Logic.userAddGoods(ses.getRoleid(), 435, -1, 90);
           }
           flag = false;
           RequestProcess.sendMsgBox(rps, "您成功购买了1个" + mgb.getName() + "花费了" + mgb.getPrice() / 2 + "个金砖,消耗了一个幸运星物品");
         } else {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您没有幸运星!");
         }
       }
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "系统没有这个物品!");
     }
     req.setP1(4);
     req.setP2(0);
     RequestMyArticle.send_item_myphysic(req, rps, ses);
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_treasure_goods_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int type = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(6155);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("购买宝物");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(6152);
 
     gpPack.setRtn_p1(type);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("您现有" + TempLogic.getUserGold(ses.getRoleid()) + "金砖");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     Goods_Bean mgb = Goods_Logic.getGoodsInfo(gid);
     if (mgb != null)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + mgb.getName());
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
       gpibean.setType(10);
       gpibean.setContent("价格:" + mgb.getPrice() / 2 + "金砖");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("购买");
       gpibean.setAct_id(6152);
       gpibean.setP1(gid);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "系统没有这个物品");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_use_goods_add_user_exp(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(6156);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1058);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     String nr = "";
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
 
     if (mgb != null)
     {
       if ((gid == 483) && (FunctionSettingLogic.getHDStateFromMaster(145)) && 
         (!MTK_Logic.exHD_PresentByRoleid(ses.getRoleid(), 145))) {
         MTK_Logic.add_HD_Present_logs(ses.getRoleid(), 145, 0);
         ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您成功使用口罩,在抵抗瘟疫怪时增加抗物理100,杀怪更加得心应手.");
       }
 
       int fithtCount = HDUtil.getFightCountByGid(gid);
       if (fithtCount > 0) {
         int standarExp = SanGuoLogic.getStandarExp(User.getLvl(ses.getSid())) * fithtCount;
         User.increateRoleExp(ses.getRoleid(), standarExp);
         User.setCacheExp(ses.getSid(), User.getExp(ses.getSid()) + standarExp);
         Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 2);
         User.reloadUserRole(ses.getRoleid());
         User.playerUpgradeOffline(ses.getRoleid());
         User.reloadUserRole(ses.getRoleid());
 
         nr = "恭喜您使用" + mgb.getName() + "获得" + fithtCount + "次战斗经验(" + standarExp + "),祝您游戏快乐!";
 
         ChatLogic.addSystemMessage(ses.getRoleid(), nr);
       } else {
         nr = "非常抱歉,无法获得经验!";
       }
 
     }
     else
     {
       Goods_Bean bean = Goods_Logic.getGoodsInfo(gid);
       if (bean != null)
         nr = "您没有" + bean.getName() + "可以使用了";
       else {
         nr = "没有该物品！";
       }
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(nr);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     RequestProcess.sendCancelQRTN(rps);
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int goodsFengShenBangInfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int type = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(6155);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("封神榜");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     int cid = req.getCid();
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if (mgb != null)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("您现有" + mgb.getNum() + "个[封神榜]");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + mgb.getName());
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
       gpibean.setType(53);
       gpibean.setContent("抽取元神");
       gpibean.setAct_id(4612);
       gpibean.setP1(gid);
       gpibean.setP2(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "系统没有这个物品");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int useFengShenBangGoods(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int chouqu = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(4611);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("封神榜");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1055);
 
     gpPack.setRtn_p1(4);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (gid != 447) {
       RequestProcess.sendMsgBox(rps, "错误操作，请返回重新使用物品");
       return 1;
     }
     int cid = req.getCid();
     if (chouqu == 1) {
       RequestProcess.sendMsgBox_Sel(rps, "您确定消耗一个封神榜抽取其中的一个元神么?封神榜中可抽取到金仙，散仙的元神", "确定抽取", 4612, gid, 2, 0, 0, 0);
       return 1;
     }if (chouqu == 2) {
       int r = PubLogic.do_zm(ses.getRoleid(), gid);
       if (r > 0)
       {
         CortegeBean cb = CortegeLogic.getMyCortege(ses.getRoleid(), r);
 
         String tx = "";
         switch (cb.getSort())
         {
         case 3:
           tx = "金仙";
           break;
         case 4:
           tx = "散仙";
           break;
         case 5:
           tx = "仙宠";
         }
 
         if (cb != null)
         {
           String tishi = "";
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("成功抽取到(" + tx + ")元神:");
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
             tishi = ",由于随行仙宠数量已满,仙宠已留守在童子处.";
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(tishi);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           ChatLogic.addSystemMessage(ses.getRoleid(), "成功抽取出元神" + cb.getName() + "(" + tx + ")" + tishi);
           if (cb.getSort() == 3) {
             ChatLogic.addWorldChat("恭喜" + User.getRoleName(ses.getSid()) + "使用封神榜，成功抽取到金仙" + cb.getName() + "元神.", 4, cb.getId(), cb.getName());
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("继续抽取元神");
           gpibean.setAct_id(4612);
           gpibean.setP1(gid);
           gpibean.setP2(1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "成功抽取元神");
         }
       }
       else if (r == -1)
       {
         String str_g = "封神榜";
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您没有" + str_g + ",无法抽取其中的元神.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (r == -5)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统错误");
       }
     } else {
       RequestProcess.sendMsgBox(rps, "错误操作，请返回重新使用物品");
       return 1;
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_user_present_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int gid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(6053);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1058);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int state = HDLogic.getPresentState(ses.getRoleid(), gid);
 
     if (state > 0) {
       switch (gid) {
       case 465:
         for (int i = state; i < present465.length; i++) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(20);
           gpibean.setContent(present465[i]);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("    ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("领取");
           gpibean.setAct_id(6052);
           gpibean.setP1(gid);
           gpibean.setP2(i);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         break;
       case 464:
         for (int i = state; i < present464.length; i++) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(20);
           gpibean.setContent(present464[i]);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("    ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("领取");
           gpibean.setAct_id(6052);
           gpibean.setP1(gid);
           gpibean.setP2(i);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         break;
       case 463:
         for (int i = state; i < present463.length; i++) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(20);
           gpibean.setContent(present463[i]);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("    ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("领取");
           gpibean.setAct_id(6052);
           gpibean.setP1(gid);
           gpibean.setP2(i);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         break;
       default:
         break;
       }
     } else if (state == -1) {
       RequestProcess.sendMsgBox(rps, "奖品已经领取完毕,系统已将其回收，谢谢");
       Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 90);
     }
 
     RequestProcess.sendCancelQRTN(rps);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_item_user_present_use(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int gid = req.getP1();
     int cstate = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(6052);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1058);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int state = HDLogic.getPresentState(ses.getRoleid(), gid);
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), gid);
     if (mgb != null)
     {
       int lvl = User.getLvl(ses.getRoleid());
       String message = "";
       boolean point = false;
       int needlvl = 0;
       if (cstate > 0) {
         switch (cstate) {
         case 1:
           needlvl = 15;
           if (lvl >= 15) {
             if (cstate <= state) {
               if (HDDAO.updatPlayerPresentState(ses.getRoleid(), 2) == 1) {
                 if (gid == 465) {
                   message = message + "金疮药300个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 280, 300, 90);
                 } else if (gid == 464) {
                   message = message + "金疮药200个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 280, 200, 90);
                 } else if (gid == 463) {
                   message = message + "金疮药100个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 280, 100, 90);
                 }
 
               }
 
             }
             else
             {
               point = true;
             }
           }
           break;
         case 2:
           needlvl = 20;
           if (lvl >= 20) {
             if (cstate <= state) {
               if (HDDAO.updatPlayerPresentState(ses.getRoleid(), 3) == 1) {
                 if (gid == 465) {
                   message = message + "回春汤300个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 299, 300, 90);
                 } else if (gid == 464) {
                   message = message + "回春汤200个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 299, 200, 90);
                 } else if (gid == 463) {
                   message = message + "回春汤100个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 299, 100, 90);
                 }
 
               }
 
             }
             else
             {
               point = true;
             }
           }
           break;
         case 3:
           needlvl = 25;
           if (lvl >= 25) {
             if (cstate <= state) {
               if (HDDAO.updatPlayerPresentState(ses.getRoleid(), 4) == 1) {
                 if (gid == 465) {
                   message = message + "祭坛一个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 75, 1, 90);
                 } else if (gid == 464) {
                   message = message + "祭坛一个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 75, 1, 90);
                 } else if (gid == 463) {
                   message = message + "祭坛一个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 75, 1, 90);
                 }
 
               }
 
             }
             else
             {
               point = true;
             }
           }
 
           break;
         case 4:
           needlvl = 30;
           if (lvl >= 30) {
             if (cstate <= state) {
               if (HDDAO.updatPlayerPresentState(ses.getRoleid(), 5) == 1) {
                 if (gid == 465) {
                   message = message + "30张1000银两代金券";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 123, 30, 90);
                 } else if (gid == 464) {
                   message = message + "20张1000银两代金券";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 123, 20, 90);
                 } else if (gid == 463) {
                   message = message + "10张1000银两代金券";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 123, 10, 90);
                 }
 
               }
 
             }
             else
             {
               point = true;
             }
           }
           break;
         case 5:
           needlvl = 35;
           if (lvl >= 35) {
             if (cstate <= state) {
               if (HDDAO.updatPlayerPresentState(ses.getRoleid(), 6) == 1) {
                 if (gid == 465) {
                   message = message + "九转回魂汤10个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 35, 10, 90);
                 } else if (gid == 464) {
                   message = message + "千年保心丹10个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 34, 10, 90);
                 } else if (gid == 463) {
                   message = message + "通天理气丹10个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 33, 10, 90);
                 }
 
               }
 
             }
             else
             {
               point = true;
             }
           }
           break;
         case 6:
           needlvl = 40;
           if (lvl >= 40) {
             if (cstate <= state) {
               if (HDDAO.updatPlayerPresentState(ses.getRoleid(), 7) == 1) {
                 if (gid == 465) {
                   message = message + "强体丹10个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 151, 10, 90);
                 } else if (gid == 464) {
                   message = message + "强体丹5个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 151, 5, 90);
                 } else if (gid == 463) {
                   message = message + "强体丹3个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 151, 3, 90);
                 }
 
               }
 
             }
             else
             {
               point = true;
             }
           }
           break;
         case 7:
           needlvl = 45;
           if (lvl >= 45) {
             if (cstate <= state) {
               if (HDDAO.updatPlayerPresentState(ses.getRoleid(), 8) == 1)
                 if (gid == 465) {
                   message = message + "收仙金葫1个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 69, 1, 90);
                 } else if (gid == 464) {
                   message = message + "收妖银葫2个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 68, 2, 90);
                 } else if (gid == 463) {
                   message = message + "收妖银葫1个";
                   Goods_Logic.userAddGoods(ses.getRoleid(), 68, 1, 90);
                 } else if (gid == 380) {
                   needlvl = 50;
                 }
             }
             else {
               point = true;
             }
           }
           break;
         case 8:
           needlvl = 50;
           if (lvl >= 50) {
             if (cstate <= state) {
               if (HDDAO.updatPlayerPresentState(ses.getRoleid(), -1) == 1) {
                 message = message + "七十二变1个";
                 Goods_Logic.userAddGoods(ses.getRoleid(), 420, 1, 90);
                 Goods_Logic.userAddGoods(ses.getRoleid(), gid, -1, 90);
               }
             }
             else point = true;
           }
 
           break;
         }
 
       }
 
       if (point) {
         RequestProcess.sendMsgBox(rps, "请依次打开礼包,谢谢!");
       } else if (!message.equals("")) {
         RequestProcess.sendMsgBox(rps, "恭喜您获得" + message + ".请您收好");
         ChatLogic.addSystemMessage(ses.getRoleid(), "恭喜您获得" + message + ",请您收好.");
       } else {
         RequestProcess.sendMsgBox(rps, needlvl + "级才能打开礼包!");
       }
     }
     else {
       RequestProcess.sendMsgBox(rps, "您没有该物品");
     }
     RequestProcess.sendCancelQRTN(rps);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     req.setP1(gid);
     return send_item_user_present_list(req, rps, ses);
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestItem
 * JD-Core Version:    0.6.2
 */