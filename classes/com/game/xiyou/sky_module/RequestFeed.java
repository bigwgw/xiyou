 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.game.xiyou.sky_module.pack.SKY_Feed_Pack;
 import com.game.xiyou.sky_module.pack.SKY_Show_IM;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestFeed
 {
   public static int send_SHOW_IM(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int type = req.getP1();
 
     SKY_Show_IM im_pack = new SKY_Show_IM();
 
     im_pack.setType((short)type);
 
     rps.bufHT.put(Integer.valueOf(363), im_pack);
 
     return 1;
   }
 
   public static int send_MP_MAIN_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(4700);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle(" ");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(1);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("   设置我的冒泡账号");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("修改密码和冒泡昵称,完善个人资料让您的账号更炫更安全");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("个人设置");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(363);
     gpibean.setP1(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("更换账号");
     gpibean.setIs_NewLine(2);
     gpibean.setAct_id(363);
     gpibean.setP1(2);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("  ");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("   冒泡好友聊天");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("冒个泡,来聊聊吧,这里有你的冒泡好友");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("马上聊天");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(363);
     gpibean.setP1(3);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("  ");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("   分享我的状态");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("把游戏故事分享给你的朋友吧");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent(" 分享 ");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(4701);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int send_FEED_page(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(4701);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("分享我的动态");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(1);
 
     gpPack.setRtn_act_id(4700);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("分享游戏动态信息,更好的和您的朋友交流游戏经验.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     UserRole ur = User.getUserManagerCache(req.getSid()).getUserRole();
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("我是<西游>" + SanGuoUtil.SUBAREA_NAME + " " + ur.getLvl() + "级" + RoleLogic.getRoleType(ur.getRoletype()).getName() + " " + ur.getName() + ",快来和我一起游戏.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("马上分享");
     gpibean.setIs_NewLine(1);
     gpibean.setAct_id(362);
     gpibean.setP1(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
 
     return 1;
   }
 
   public static int process_sky_feed_send(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     SKY_Feed_Pack feed_pack = new SKY_Feed_Pack();
 
     UserRole ur = User.getUserManagerCache(req.getSid()).getUserRole();
 
     String content = "我是<西游>" + SanGuoUtil.SUBAREA_NAME + " " + ur.getLvl() + "级" + RoleLogic.getRoleType(ur.getRoletype()).getName() + " " + ur.getName() + ",快来和我一起游戏.";
 
     feed_pack.setContent(content);
 
     rps.bufHT.put(Integer.valueOf(362), feed_pack);
 
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestFeed
 * JD-Core Version:    0.6.2
 */