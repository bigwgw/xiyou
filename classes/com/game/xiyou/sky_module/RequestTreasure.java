 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.skymobi.handler.SkymobiHandler;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestTreasure
 {
   public static int send_treasure_goods(SanguoRequest req, SanguoResponse rps, Session ses, SkymobiHandler handler)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     int type = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1120);
 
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
 
     if (SanGuoUtil.SYS_IS_BUSY) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
     }
     else {
       if ((type < 1) || (type > 3)) {
         type = 1;
       }
 
       if (type != 0) {
         gpPack.setPage_tab(type);
       }
 
       gpPack.list = RequestTab.treasure_goods(req, rps, ses, handler);
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_treasure_goods2(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1199);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("经验书");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("宝物");
     gpibean.setAct_id(1120);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("经验书");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("副将");
     gpibean.setAct_id(1102);
     gpibean.setP1(3);
     gpibean.setP3(1);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("副将经验书");
     gpibean.setAct_id(1103);
     gpibean.setP1(83);
     gpibean.setP2(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("(50金砖)");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("     ");
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("购买");
     gpibean.setAct_id(1121);
     gpibean.setP1(83);
 
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("初级副将心法");
     gpibean.setAct_id(1103);
     gpibean.setP1(147);
     gpibean.setP2(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("(60金砖)");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("     ");
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("购买");
     gpibean.setAct_id(1121);
     gpibean.setP1(147);
 
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("高级副将心法");
     gpibean.setAct_id(1103);
     gpibean.setP1(148);
     gpibean.setP2(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("(80金砖)");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("     ");
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("购买");
     gpibean.setAct_id(1121);
     gpibean.setP1(148);
 
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("特级副将心法");
     gpibean.setAct_id(1103);
     gpibean.setP1(149);
     gpibean.setP2(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("(100金砖)");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("     ");
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("购买");
     gpibean.setAct_id(1121);
     gpibean.setP1(149);
 
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("一级技能书");
     gpibean.setAct_id(1103);
     gpibean.setP1(131);
     gpibean.setP2(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("(40金砖)");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("     ");
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("购买");
     gpibean.setAct_id(1121);
     gpibean.setP1(131);
 
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("二级技能书");
     gpibean.setAct_id(1103);
     gpibean.setP1(132);
     gpibean.setP2(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("(60金砖)");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("     ");
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("购买");
     gpibean.setAct_id(1121);
     gpibean.setP1(132);
 
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("三级技能书");
     gpibean.setAct_id(1103);
     gpibean.setP1(133);
     gpibean.setP2(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("(80金砖)");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("     ");
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("购买");
     gpibean.setAct_id(1121);
     gpibean.setP1(133);
 
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("四级技能书");
     gpibean.setAct_id(1103);
     gpibean.setP1(134);
     gpibean.setP2(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("(100金砖)");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("     ");
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("购买");
     gpibean.setAct_id(1121);
     gpibean.setP1(134);
 
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(76);
     gpibean.setContent("五级技能书");
     gpibean.setAct_id(1103);
     gpibean.setP1(135);
     gpibean.setP2(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("(120金砖)");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("     ");
     gpibean.setIs_NewLine(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("购买");
     gpibean.setAct_id(1121);
     gpibean.setP1(135);
 
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_treasure_buy(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     if ((gid == 447) && ((req.getCid() != 357) || (SanGuoUtil.getSubAreaId() < 1000))) {
       return 1;
     }
     int backtype = req.getP2();
 
     int error = req.getP3();
     int backstr = req.getP4();
     boolean flag = true;
 
     gpPack.setPage_id(1121);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("购买宝物");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1120);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (backtype == 6) {
       gpPack.setRtn_act_id(1103);
       gpPack.setRtn_p1(gid);
       gpPack.setRtn_p3(6);
       gpPack.setRtn_p4(backstr);
     }
     if (backtype == 5) {
       gpPack.setRtn_act_id(1103);
       gpPack.setRtn_p1(gid);
       gpPack.setRtn_p3(5);
       gpPack.setRtn_p4(backstr);
     }
     if (backtype == 3)
     {
       gpPack.setRtn_act_id(1200);
       gpPack.setRtn_p1(backstr);
       gpPack.setRtn_p2(backtype);
     }
     if (backtype == 4)
     {
       gpPack.setRtn_act_id(1103);
       gpPack.setRtn_p1(gid);
       gpPack.setRtn_p3(backtype);
       gpPack.setRtn_p4(backstr);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("您现有" + TempLogic.getUserGold(ses.getRoleid()) + "金砖");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (error == 1)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您输入的数量不正确");
     }
     if (error == 2)
     {
       RequestProcess.sendMsgBox_Sel(rps, "您没有足够的金砖购买宝物,快来购买金砖!", "购买金砖", 1198, 0, 0, 0, 0, 0);
     }
     Goods_Bean mgb = Goods_Logic.getGoodsInfo(gid);
     if (mgb.getPrice() <= 0)
     {
       return 2;
     }
     if (mgb != null)
     {
       if (mgb.getId() == 447) {
         mgb.setPrice(980);
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("价格:" + mgb.getPrice() + "金砖");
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
       gpibean.setContent("请输入购买数量");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("1");
       gpibean.setP1(2);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("确定购买");
       gpibean.setAct_id(1203);
       gpibean.setP1(gid);
       gpibean.setP2(backtype);
       gpibean.setP3(backstr);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("购买金砖");
       gpibean.setAct_id(1198);
       gpibean.setIs_NewLine(2);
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
 
   public static synchronized int send_treasure_buy_confirm(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     if ((gid == 447) && ((req.getCid() != 357) || (SanGuoUtil.getSubAreaId() < 1000))) {
       return 1;
     }
     int backtype = req.getP2();
     int backstr = req.getP3();
     int count = 0;
     try
     {
       count = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
     boolean flag = true;
 
     gpPack.setPage_id(1203);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("购买宝物");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1120);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Goods_Bean mgb = Goods_Logic.getGoodsInfo(gid);
 
     if (mgb != null)
     {
       if (count < 1)
       {
         req.setP1(gid);
         req.setP3(1);
         req.setP4(backstr);
         return 2;
       }
       if (count > 99) {
         req.setP1(gid);
         req.setP3(1);
         req.setP4(backstr);
         return 2;
       }
       if (TempLogic.getUserGold(ses.getRoleid()) < mgb.getPrice() * count)
       {
         req.setP1(gid);
         req.setP3(2);
         req.setP4(backstr);
         return 2;
       }
       if (mgb.getPrice() <= 0) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "该物品不能购买!");
       } else {
         if (ses.getAttribute("cost_time") != null) {
           long time = ((Long)ses.getAttribute("cost_time")).longValue();
           if (System.currentTimeMillis() - time < 3000L) {
             RequestProcess.sendMsgBox(rps, "操作太快,请稍后再试");
             return 1;
           }
         }
         if (TempLogic.getUserGold(ses.getRoleid()) >= mgb.getPrice() * count) {
           int i = TempLogic.userAddGold(ses.getRoleid(), 0 - mgb.getPrice() * count, 6, gid, count);
           if (i == 1) {
             Goods_Logic.userAddGoods(ses.getRoleid(), gid, count, 1);
             ses.setAttribute("cost_time", Long.valueOf(System.currentTimeMillis()));
           }
         } else {
           RequestProcess.sendMsgBox(rps, "您的金砖余额不足.");
           return 1;
         }
         flag = false;
         RequestProcess.sendMsgBox(rps, "您成功购买了" + count + "个" + mgb.getName() + "花费了" + mgb.getPrice() * count + "个金砖");
         ChatLogic.addPrivateChat(1000, "系统", ses.getRoleid(), "", "您成功购买了" + count + "个" + mgb.getName() + "花费了" + mgb.getPrice() * count + "个金砖");
         if (backtype == 5) {
           req.setP1(backstr);
           return 3;
         }
         if (backtype == 3) {
           req.setP1(backstr);
           req.setP3(backtype);
           return 4;
         }
         if (backtype == 4) {
           req.setP1(backstr);
           return 5;
         }
         if (backtype == 6) {
           req.setP1(backstr);
           return 3;
         }
         if (backtype == 0) {
           req.setP1(gid);
           req.setP2(0);
           req.setP3(0);
           req.setP4(0);
           send_treasure_buy(req, rps, ses);
         }
       }
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "系统没有这个物品!");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestTreasure
 * JD-Core Version:    0.6.2
 */