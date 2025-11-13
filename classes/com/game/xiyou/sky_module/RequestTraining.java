 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.logic.AccomplishmentLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HouseLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestTraining
 {
   public static int send_barrack_dl_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP1();
     int rr = req.getP2();
 
     gpPack.setPage_id(1204);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("修仙");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
     gpPack.setPage_tab(1);
     gpPack.setPage_action(1);
 
     if (rr == 19) {
       gpPack.setRtn_act_id(1380);
     }
     else {
       gpPack.setRtn_act_id(0);
     }
 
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
 
     gpPack.list = RequestTab.training_tab(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_barrack_dl_sel(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int lvl = req.getP1();
     int time = req.getP2();
     int count = req.getP3();
 
     String str = "您确定炼制" + time + "个金丹吗?";
 
     RequestProcess.sendMsgBox_Sel(rps, str, "确定炼制", 1437, lvl, time, count, 0, 0);
 
     return 1;
   }
 
   public static int send_barrack_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     if (SanGuoUtil.SYS_IS_BUSY) {
       RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试.");
       return 1;
     }
     if ((SanGuoUtil.HOUR < 6) || (SanGuoUtil.HOUR > 22)) {
       RequestProcess.sendMsgBox(rps, "每日6:00~23:00之间可接受训练.");
       return 1;
     }
 
     int lvl = req.getP1();
     int time = req.getP2();
     int count = req.getP3();
     boolean flag = true;
     boolean hasQR = false;
 
     gpPack.setPage_id(1207);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("修仙");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if ((time <= 0) || (time > 10)) {
       RequestProcess.sendMsgBox(rps, "您所选择修炼的金单数错误，请重新操作");
       return 1;
     }
 
     lvl = User.getLvl(ses.getSid());
     VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
     if (((lvl > 14) && (lvl < User.getPlayerLvlLimit(ses.getRoleid(), User.getRoleType(ses.getSid())))) || ((vip != null) && (vip.getLevel() >= 3)))
     {
       int n_price = 20;
 
       if (lvl < 41)
         n_price = 60;
       else if (lvl < 71)
         n_price = 80;
       else {
         n_price = 100;
       }
 
       if ((HouseLogic.Has_Barrack_XL_BJ) || (FunctionSettingLogic.getHDStateFromMaster(121)))
       {
         n_price /= 2;
       }
 
       int n_gold = time * n_price;
 
       if (count < time)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的体力不够修炼" + time + "个金丹");
       }
       else if (TempLogic.getUserGold(ses.getRoleid()) < n_gold)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您的金砖数量不足" + n_gold + "金");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("购买金砖");
         gpibean.setAct_id(1198);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (lvl > User.getPlayerLvlLimit(ses.getRoleid(), User.getRoleType(ses.getSid())))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的实力已经超出离恨天可以修仙上限,需等更有能力的丹炉来到时才可修仙,请以后再来看看.");
       }
       else
       {
         int r = HouseLogic.do_barrack_xl(ses.getRoleid(), User.getLvl(ses.getSid()), time, n_gold, req.getSid());
 
         if (r < 1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您正在修仙当中,不能重新设置修仙.");
         }
         else if (r == 1)
         {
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
 
           if (time > 0) {
             AccomplishmentLogic.updateAccomplishment(ses.getRoleid(), 7, 0, time);
           }
 
           int add_exp = SanGuoLogic.getStandarExp(lvl) * uu_count;
           int jc = 0;
           if (time > 1)
           {
             jc = time - 1;
           }
           int add_all_exp = add_exp * time + add_exp * time * jc / 100;
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您本次共修仙" + time + "小时,支付" + n_gold + "金,在线或离线时修仙均有效,可获得同样修仙效果.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您本次炼丹有" + jc + "%加成，共可增加" + add_all_exp + "经验值");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpPack.setRtn_act_id(1204);
 
           hasQR = true;
         }
         else if (r == 7)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您今日已经设置了修仙计划,每天只能修仙一次");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("确定");
           gpibean.setAct_id(1204);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           hasQR = true;
         }
         else if (r == 5)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您的体力值不足" + time * 20 + "无法开始修仙,您可以使用强体丹来增加体力.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("确定");
           gpibean.setAct_id(1204);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           hasQR = true;
         }
         else if (r == 9)
         {
           flag = false;
 
           RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
 
           hasQR = true;
         }
       }
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "15级以后才可以到离恨天修仙,请您继续努力");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int use_384_training(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int lvl = req.getP1();
     int time = req.getP2();
     boolean flag = true;
     boolean hasQR = false;
 
     gpPack.setPage_id(1207);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("修仙");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     lvl = User.getLvl(ses.getSid());
 
     if ((lvl > 19) && (lvl < 100))
     {
       if (Goods_Logic.getUserGoodsCount(ses.getRoleid(), 384) < 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您没有通天符可免费修炼金丹");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if ((lvl >= SanGuoUtil.ROLE_LVL_LIMIT) || (lvl > 99))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的实力已经超出离恨天可以修仙上限,需等更有能力的丹炉来到时才可修仙,请以后再来看看.");
       }
       else
       {
         int r = HouseLogic.do_barrack_xl2(ses.getRoleid(), User.getLvl(ses.getSid()), req.getSid());
 
         if (r < 1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您正在修仙当中,不能重新设置修仙.");
         }
         else if (r == 1)
         {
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
 
           int add_exp = SanGuoLogic.getStandarExp(lvl) * uu_count;
           int jc = 0;
           if (time > 1)
           {
             jc = time - 1;
           }
           int add_all_exp = add_exp * time + add_exp * time * jc / 100;
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您本次共修仙" + time + "小时,使用通天符一个,在线或离线时修仙均有效,可获得同样修仙效果.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您本次炼丹有" + jc + "%加成，共可增加" + add_all_exp + "经验值");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpPack.setRtn_act_id(1204);
 
           hasQR = true;
         }
         else if (r == 7)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您今日已经设置了修仙计划,每天只能修仙一次");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("确定");
           gpibean.setAct_id(1204);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           hasQR = true;
         }
         else if (r == 5)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您的体力值不足" + time * 20 + "无法开始修仙,您可以使用强体丹来增加体力.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("确定");
           gpibean.setAct_id(1204);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
           hasQR = true;
         }
         else if (r == 9)
         {
           flag = false;
 
           RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
 
           hasQR = true;
         }
       }
     }
     else
     {
       flag = false;
       if (lvl < 20)
       {
         RequestProcess.sendMsgBox(rps, "20级以后才可使用通天符修仙,请您继续努力");
       }
       if (lvl > 99) {
         RequestProcess.sendMsgBox(rps, "您的实力已经超出界限，无法使用通天符炼丹");
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestTraining
 * JD-Core Version:    0.6.2
 */