 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.bean.HDNpcBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HDLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.text.SimpleDateFormat;
 import java.util.ArrayList;
 import java.util.Date;
 import java.util.HashMap;
 
 public class RequestZnq
 {
   public static final int ZNQ_LQ = 315;
   public static final int ZNQ_LH = 471;
 
   public static String getPrize(Session ses, int type)
   {
     String message = "";
     UserRole ur = User.getUserManagerCache(ses.getSid()).getUserRole();
     if (ur == null) {
       return "网络繁忙，请重新登录";
     }
     int roleid = ur.getId();
     if (type == 1)
     {
       message = "连续5天在线达2小时的35级以上或转职玩家,才能领取奖励";
       if ((User.getTransformTimes(ur.getRoletype()) > 0) || (ur.getLvl() >= 35))
       {
         int ol2h_days = MTK_Logic.get_online2H_days(roleid);
         if (ol2h_days >= 5) {
           if (!HDLogic.getPlayerRewardLogs(roleid, 660))
           {
             int rtn = HDLogic.insertActivityBonus(roleid, 0, 660);
             if (rtn == 1) {
               Goods_Logic.userAddGoods(ses.getRoleid(), 471, 1, 2);
               message = "恭喜您成功领取了一个周年庆礼盒,祝您游戏愉快!";
             }
           }
           else
           {
             message = "您已领取了在线奖励礼盒,不能重复领取.";
           }
         }
         else message = message + "，您目前" + ol2h_days + "天在线2小时，坚持哦！";
       }
 
     }
     else if (type == 2)
     {
       message = "加入西游满一周年的20级以上老玩家，更可额外获赠周年庆礼盒1个喔";
       SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
       try {
         if ((ur.getLvl() < 20) || (sdf.parse(ur.getCreation_date()).getTime() >= 1555171200000L)) break label363;
         if (!HDLogic.getPlayerRewardLogs(roleid, 1320))
         {
           int rtn = HDLogic.insertActivityBonus(roleid, 0, 1320);
           if (rtn == 1) {
             Goods_Logic.userAddGoods(ses.getRoleid(), 471, 1, 2);
             message = "恭喜您成功领取了一个周年庆礼盒,祝您游戏愉快!";
           }
         }
         else
         {
           message = "您已领取了答谢奖励礼盒,不能重复领取.";
         }
       }
       catch (Exception e) {
         message = "系统繁忙,请稍后再试";
       }
     } else if (type == 3) {
       MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), 315);
       if ((mygoods != null) && (mygoods.getNum() >= 10))
       {
         int rtn = HDLogic.insertActivityBonus(ses.getRoleid(), 0, 264);
         if (rtn == 1)
         {
           if (Goods_Logic.userAddGoods(ses.getRoleid(), 315, -10, 2) == 1) {
             Goods_Logic.userAddGoods(ses.getRoleid(), 471, 1, 2);
             message = "恭喜您成功兑换一个周年庆礼盒,祝您游戏愉快!";
           } else {
             message = "系统忙,请您稍后再试";
           }
 
         }
         else
         {
           message = "系统忙,请您稍后再试";
         }
       }
       else
       {
         message = "十张礼券才可兑换一个周年庆礼盒,您目前数量不足请继续努力.";
       }
     }
     label363: return message;
   }
 
   public static int send_znq_dh_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     HDNpcBean npcbean = HDLogic.getHDNpcInfoById(132);
     if (npcbean == null) {
       RequestProcess.sendMsgBox(rps, "缺少NPC对话内容信息");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
     if (!npcbean.isOpen()) {
       RequestProcess.sendMsgBox(rps, "活动已结束!");
       RequestProcess.sendSiteInfo(req, rps, ses);
       return 1;
     }
     int act = req.getP1();
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     gpPack.setPage_id(6602);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle(npcbean.getName());
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setIs_NewLine(1);
     gpibean.setContent("   " + npcbean.getTitle());
     gpPack.list.add(gpibean);
 
     if ((act == 1) || (act == 2) || (act == 3)) {
       RequestProcess.sendMsgBox(rps, getPrize(ses, act));
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setContent("在线奖励礼盒");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (!HDLogic.getPlayerRewardLogs(ses.getRoleid(), 660))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("领取");
       gpibean.setIs_NewLine(1);
       gpibean.setAct_id(6602);
       gpibean.setP1(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(52);
       gpibean.setContent("已领取");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setContent("周年答谢礼盒");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (!HDLogic.getPlayerRewardLogs(ses.getRoleid(), 1320)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("领取");
       gpibean.setAct_id(6602);
       gpibean.setP1(2);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(52);
       gpibean.setContent("已领取");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(20);
     gpibean.setContent("兑换周年庆礼盒");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     MyGoodsBean mygoods = Goods_Logic.getMyGoods(ses.getRoleid(), 315);
 
     if ((mygoods != null) && (mygoods.getNum() > 0))
     {
       gpPack.list.add(addItemBean(15, "您拥有" + mygoods.getNum() + "张周年庆礼券", 1));
 
       if (mygoods.getNum() >= 10)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("兑换");
         gpibean.setIs_NewLine(1);
         gpibean.setAct_id(6602);
         gpibean.setP1(3);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpPack.list.add(addItemBean(15, "十张礼券可兑换一个周年庆礼盒,您目前数量不足请继续努力.", 1));
       }
 
     }
     else
     {
       gpPack.list.add(addItemBean(15, "您当前没有周年庆礼券,可在活动期间体力值打怪随机获得.", 1));
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(53);
     gpibean.setContent("活动说明");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(6012);
     gpibean.setP1(132);
     gpibean.setP2(6602);
     gpPack.list.add(gpibean);
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static GLN_Page_Item_Bean addItemBean(int type, String content, int is_newLine) {
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(type);
     gpibean.setContent(content);
     gpibean.setIs_NewLine(is_newLine);
 
     return gpibean;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestZnq
 * JD-Core Version:    0.6.2
 */