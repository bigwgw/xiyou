 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.db.GoodsDAO;
 import com.game.xiyou.db.TitleDAO;
 import com.game.xiyou.fight.FightBase;
 import com.game.xiyou.fight.FightLogic;
 import com.game.xiyou.fight.FightSessionManager;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.InnLogic;
 import com.game.xiyou.logic.Mine_Logic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.manager.TaskThread;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.sjgo5.forum.Util;
 import java.util.ArrayList;
 import java.util.Calendar;
 import java.util.Date;
 import java.util.HashMap;
 import java.util.Random;
 
 public class RequestMine
 {
   public static int send_mine_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int actid = req.getP1();
     int newm = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1411);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("挖宝");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(201);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (((req.getCid() == 357) || (req.getCid() == 907) || (req.getCid() == 917) || (req.getCid() == 927) || (req.getCid() == 937)) && 
       (site.getId() != 44)) {
       RequestProcess.sendMsgBox(rps, "数据异常，请稍后再试!");
       return 1;
     }
 
     if (ses.getAttribute("wabao_time") != null) {
       long time = (System.currentTimeMillis() - ((Long)ses.getAttribute("wabao_time")).longValue()) / 1000L;
       if (time < 5L) {
         RequestProcess.sendMsgBox(rps, "操作过快，请稍后再试!");
         return 1;
       }
     }
     ses.setAttribute("wabao_time", Long.valueOf(System.currentTimeMillis()));
 
     if (FightSessionManager.checkPkMe(ses.getSid())) {
       MTK_Logic.process_user_Fight_con2(req, rps, ses, site);
       return 2;
     }
 
     int hor = Integer.parseInt(Util.formatTime(new Date().getTime(), "HH"));
     int wb_time = 200;
     int limit_count = 200;
 
     int user_can = 0;
     int can_cj = -1;
 
     Calendar calendar = Calendar.getInstance();
     int Date = calendar.get(5);
     int MONTH = calendar.get(2);
 
     actid -= hor;
 
     String ss_name = null;
     Random rnd = new Random();
 
     can_cj = -2;
 
     if (Mine_Logic.hasPay(ses.getRoleid()))
     {
       can_cj = -3;
 
       int user_lvl = User.getLvl(ses.getSid());
       if (user_lvl >= 10)
       {
         can_cj = 1;
         int[] db_c = Mine_Logic.getUser_WB_Count(ses.getRoleid());
         wb_time = db_c[0];
         user_can = db_c[1];
 
         if (limit_count > wb_time)
         {
           if (user_can > 0)
           {
             actid -= user_can * 10;
 
             if (TempLogic.getUserSpace(ses.getSid()) > 0)
             {
               if (newm == 1)
               {
                 int[] day_data = Mine_Logic.getUser_C_MAP(ses.getRoleid());
                 if (day_data != null)
                 {
                   int count = 0;
 
                   for (int i = 0; i < day_data.length; i++)
                   {
                     if (day_data[i] > 0)
                     {
                       count++;
                     }
                   }
 
                   if (count >= 9)
                   {
                     Mine_Logic.cleaar_User_C_MAP(ses.getRoleid());
 
                     Mine_Logic.create_User_C_MAP(ses.getRoleid());
 
                     Mine_Logic.addUser_WB_Count(ses.getRoleid());
                     user_can--;
 
                     if ((user_lvl >= 30) && (wb_time >= 199) && (FunctionSettingLogic.getHDStateFromMaster(3))) {
                       int day = 0;
                       int month = 0;
                       if (TaskThread.now_date != null)
                       {
                         day = SanGuoUtil.DAY_OF_MONTH;
                         month = SanGuoUtil.MONTH + 1;
 
                         if (MTK_Logic.GetFeastPresentCount(ses.getRoleid(), month, day, 271).intValue() < 1) {
                           int rtn = MTK_Logic.insertFeastPresentLogs(ses.getRoleid(), month, day, 271);
                           if (rtn == 1) {
                             Goods_Logic.userAddGoods(ses.getRoleid(), 271, 1, 90);
                             ChatLogic.addPrivateChat(1000, "系统", ses.getRoleid(), "", 
                               "恭喜您完成挖宝获得5.1'劳动奖章'1个,使用后可获得经验值奖励");
                           }
                         }
                       }
 
                     }
 
                     wb_time++;
                   }
 
                 }
                 else
                 {
                   Mine_Logic.cleaar_User_C_MAP(ses.getRoleid());
 
                   Mine_Logic.create_User_C_MAP(ses.getRoleid());
 
                   Mine_Logic.addUser_WB_Count(ses.getRoleid());
                   user_can--;
 
                   if ((user_lvl >= 30) && (wb_time >= 199) && (FunctionSettingLogic.getHDStateFromMaster(3)))
                   {
                     if (!MTK_Logic.get_User_Feast_log(ses.getRoleid(), 1, TaskThread.now_date.getDate(), 4))
                     {
                       ChatLogic.addPrivateChat(1000, "系统", ses.getRoleid(), "", 
                         "恭喜您完成挖宝获得5.1'劳动奖章'1个,使用后可获得经验值奖励");
                       Goods_Logic.userAddGoods(ses.getRoleid(), 271, 1, 90);
                       MTK_Logic.add_User_Feast_log(ses.getRoleid(), 1, TaskThread.now_date.getDate(), 4);
                     }
                   }
 
                   wb_time++;
                 }
 
               }
 
               if ((actid > 0) && (actid < 10))
               {
                 int type = 9;
                 int[] map = Mine_Logic.getUser_C_MAP(ses.getRoleid());
 
                 if ((map != null) && (map[(actid - 1)] == 0))
                 {
                   int ri = rnd.nextInt(10000);
                   if (ri < 600)
                   {
                     type = 1;
                     ss_name = "20两";
                     TempLogic.userAddMoney(ses.getRoleid(), 20, 85, 0, 0);
                   }
                   else if (ri < 800)
                   {
                     type = 1;
                     ss_name = "30两";
                     TempLogic.userAddMoney(ses.getRoleid(), 30, 85, 0, 0);
                   }
                   else if (ri < 950)
                   {
                     type = 1;
                     ss_name = "50两";
                     TempLogic.userAddMoney(ses.getRoleid(), 50, 85, 0, 0);
                   }
                   else if (ri < 1050)
                   {
                     type = 1;
                     ss_name = "80两";
                     TempLogic.userAddMoney(ses.getRoleid(), 80, 85, 0, 0);
                   }
                   else if (ri < 1130)
                   {
                     type = 1;
                     ss_name = "100两";
                     TempLogic.userAddMoney(ses.getRoleid(), 100, 85, 0, 0);
                   }
                   else if (ri < 1180)
                   {
                     type = 1;
                     ss_name = "200两";
                     TempLogic.userAddMoney(ses.getRoleid(), 200, 85, 0, 0);
                   }
                   else if (ri < 1200)
                   {
                     type = 1;
                     ss_name = "1000两";
                     TempLogic.userAddMoney(ses.getRoleid(), 1000, 85, 0, 0);
 
                     Mine_Logic.add_log_str(ses.getRoleid() + "/" + User.getRoleName(ses.getSid()) + "/" + "挖到1000两");
                   }
                   else if (ri < 1203)
                   {
                     int srr = rnd.nextInt(3);
                     type = 3;
                     int gid = 0;
                     if (srr == 0)
                     {
                       gid = 38;
                     }
                     else if (srr == 1)
                     {
                       gid = 48;
                     }
                     else
                     {
                       gid = 58;
                     }
                     Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
                     Goods_Logic.userAddGoods(ses.getRoleid(), gid, 1, 35);
 
                     ss_name = "1个" + gb.getName();
 
                     Mine_Logic.add_log_str(ses.getRoleid() + "/" + User.getRoleName(ses.getSid()) + "/" + "挖到" + gb.getName() + "一个");
                   }
                   else if (ri < 1205)
                   {
                     int srr = rnd.nextInt(3);
                     type = 3;
                     int gid = 0;
                     if (srr == 0)
                     {
                       gid = 39;
                     }
                     else if (srr == 1)
                     {
                       gid = 49;
                     }
                     else
                     {
                       gid = 59;
                     }
                     Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
                     Goods_Logic.userAddGoods(ses.getRoleid(), gid, 1, 35);
 
                     ss_name = "1个" + gb.getName();
 
                     Mine_Logic.add_log_str(ses.getRoleid() + "/" + User.getRoleName(ses.getSid()) + "/" + "挖到" + gb.getName() + "一个");
                   }
                   else if (ri < 1206)
                   {
                     int srr = rnd.nextInt(3);
                     type = 3;
                     int gid = 0;
                     if (srr == 0)
                     {
                       gid = 40;
                     }
                     else if (srr == 1)
                     {
                       gid = 50;
                     }
                     else
                     {
                       gid = 60;
                     }
                     Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
                     Goods_Logic.userAddGoods(ses.getRoleid(), gid, 1, 35);
 
                     ss_name = "1个" + gb.getName();
 
                     Mine_Logic.add_log_str(ses.getRoleid() + "/" + User.getRoleName(ses.getSid()) + "/" + "挖到" + gb.getName() + "一个");
                   }
                   else if (ri < 1216)
                   {
                     type = 4;
 
                     StoneBean sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 1, 6);
 
                     ss_name = "1个" + sbean.getLevel() + "级" + sbean.getName();
 
                     Mine_Logic.add_log_str(ses.getRoleid() + "/" + User.getRoleName(ses.getSid()) + "/" + "挖到" + ss_name);
                   }
                   else if (ri < 1221)
                   {
                     type = 4;
 
                     StoneBean sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 2, 6);
 
                     ss_name = "1个" + sbean.getLevel() + "级" + sbean.getName();
 
                     Mine_Logic.add_log_str(ses.getRoleid() + "/" + User.getRoleName(ses.getSid()) + "/" + "挖到" + ss_name);
                   }
                   else if (ri < 1224)
                   {
                     type = 4;
 
                     StoneBean sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 3, 6);
 
                     ss_name = "1个" + sbean.getLevel() + "级" + sbean.getName();
 
                     Mine_Logic.add_log_str(ses.getRoleid() + "/" + User.getRoleName(ses.getSid()) + "/" + "挖到" + ss_name);
                   }
                   else if (ri < 1234)
                   {
                     type = 10;
                     int srr = rnd.nextInt(8);
                     int gid = 0;
 
                     switch (srr)
                     {
                     case 0:
                       gid = 160;
                       break;
                     case 1:
                       gid = 170;
                       break;
                     case 2:
                       gid = 180;
                       break;
                     case 3:
                       gid = 190;
                       break;
                     case 4:
                       gid = 200;
                       break;
                     case 5:
                       gid = 210;
                       break;
                     case 6:
                       gid = 220;
                       break;
                     default:
                       gid = 230;
                     }
 
                     Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
                     Goods_Logic.userAddGoods(ses.getRoleid(), gid, 1, 35);
 
                     ss_name = "1个" + gb.getName();
 
                     Mine_Logic.add_log_str(ses.getRoleid() + "/" + User.getRoleName(ses.getSid()) + "/" + "挖到" + gb.getName());
                   }
                   else if (ri < 1239)
                   {
                     type = 10;
                     int gid = 0;
                     int srr = rnd.nextInt(8);
                     switch (srr)
                     {
                     case 0:
                       gid = 161;
                       break;
                     case 1:
                       gid = 171;
                       break;
                     case 2:
                       gid = 181;
                       break;
                     case 3:
                       gid = 191;
                       break;
                     case 4:
                       gid = 201;
                       break;
                     case 5:
                       gid = 211;
                       break;
                     case 6:
                       gid = 221;
                       break;
                     default:
                       gid = 231;
                     }
 
                     Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
                     Goods_Logic.userAddGoods(ses.getRoleid(), gid, 1, 35);
 
                     ss_name = "1个" + gb.getName();
 
                     Mine_Logic.add_log_str(ses.getRoleid() + "/" + User.getRoleName(ses.getSid()) + "/" + "挖到" + gb.getName());
                   }
                   else if (ri < 1339)
                   {
                     type = 6;
                     Goods_Bean gb = Goods_Logic.getGoodsInfo(71);
                     Goods_Logic.userAddGoods(ses.getRoleid(), 71, 1, 35);
 
                     ss_name = "1个" + gb.getName();
                   }
                   else if (ri < 1349)
                   {
                     type = 7;
                     Goods_Bean gb = Goods_Logic.getGoodsInfo(123);
                     Goods_Logic.userAddGoods(ses.getRoleid(), 123, 1, 35);
 
                     ss_name = "1个" + gb.getName();
 
                     Mine_Logic.add_log_str(ses.getRoleid() + "/" + User.getRoleName(ses.getSid()) + "/" + "挖到" + gb.getName() + "一个");
                   }
                   else if (ri < 1379)
                   {
                     type = 8;
 
                     if (SanGuoUtil.isTK())
                     {
                       TempLogic.userAddGold(ses.getRoleid(), 10, 35, 0, 0);
 
                       Mine_Logic.add_log_str(ses.getRoleid() + "/" + User.getRoleName(ses.getSid()) + "/" + "挖到十块金砖");
                     }
                     else
                     {
                       TempLogic.userAddGold(ses.getRoleid(), 1, 35, 0, 0);
 
                       Mine_Logic.add_log_str(ses.getRoleid() + "/" + User.getRoleName(ses.getSid()) + "/" + "挖到一块金砖");
                     }
 
                   }
                   else if (ri < 1382)
                   {
                     int gid = 154;
                     type = 5;
                     Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
                     Goods_Logic.userAddGoods(ses.getRoleid(), gid, 1, 35);
 
                     ss_name = "1个" + gb.getName();
 
                     Mine_Logic.add_log_str(ses.getRoleid() + "/" + User.getRoleName(ses.getSid()) + "/" + "挖到" + gb.getName() + "一块");
                   }
                   else if (ri < 1384)
                   {
                     int gid = 155;
                     type = 5;
                     Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
                     Goods_Logic.userAddGoods(ses.getRoleid(), gid, 1, 35);
 
                     ss_name = "1个" + gb.getName();
 
                     Mine_Logic.add_log_str(ses.getRoleid() + "/" + User.getRoleName(ses.getSid()) + "/" + "挖到" + gb.getName() + "一块");
                   }
                   else if (ri < 1385)
                   {
                     int gid = 156;
                     type = 5;
                     Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
                     Goods_Logic.userAddGoods(ses.getRoleid(), gid, 1, 35);
 
                     ss_name = "1个" + gb.getName();
 
                     Mine_Logic.add_log_str(ses.getRoleid() + "/" + User.getRoleName(ses.getSid()) + "/" + "挖到" + gb.getName() + "一块");
 
                     ChatLogic.sendWordChat("恭喜" + User.getRoleName(ses.getSid()) + "在宝洞中挖到宝石珍矿一块");
 
                     if (SanGuoUtil.has_SEND_FEED) {
                       SkyFEED_Logic.addUserFeed(req.getSkyId(), 9, "${fromSkyid}在${appName}的宝洞中挖到一块宝石珍矿");
                     }
                   }
                   else if (ri < 1395)
                   {
                     type = 4;
 
                     StoneBean sbean = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 1, 6);
 
                     ss_name = "1个" + sbean.getLevel() + "级" + sbean.getName();
 
                     Mine_Logic.add_log_str(ses.getRoleid() + "/" + User.getRoleName(ses.getSid()) + "/" + "挖到" + ss_name);
                   }
 
                   Mine_Logic.set_User_C_MAP_bl(ses.getRoleid(), actid - 1, type);
                   Mine_Logic.updateWBTime(ses.getRoleid());
                 }
 
               }
 
             }
             else
             {
               can_cj = -11;
             }
 
           }
           else
           {
             can_cj = -6;
           }
         }
         else
         {
           can_cj = -5;
         }
       }
 
     }
 
     if ((site.getId() == 600) || (site.getId() == 665) || (site.getId() == 852))
     {
       if (can_cj == 1)
       {
         boolean show_nbut = false;
 
         if (user_can > 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("剩余挖宝次数:" + user_can);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         if (actid > 0)
         {
           if (ss_name != null)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("恭喜您挖到" + ss_name);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           else
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("挖空了");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(12);
           gpibean.setContent("请点击'挖宝'按钮,挖开宝藏.");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         if (user_can > 0)
         {
           int[] day_data = Mine_Logic.getUser_C_MAP(ses.getRoleid());
 
           if (day_data != null)
           {
             int count = 0;
 
             for (int i = 0; i < day_data.length; i++)
             {
               if (day_data[i] > 0)
               {
                 count++;
               }
 
             }
 
             if (count >= 9)
             {
               show_nbut = true;
             }
 
           }
           else
           {
             Mine_Logic.create_User_C_MAP(ses.getRoleid());
 
             Mine_Logic.addUser_WB_Count(ses.getRoleid());
           }
 
           int[] map = Mine_Logic.getUser_C_MAP(ses.getRoleid());
 
           for (int i = 0; i < map.length; i++)
           {
             if (i % 3 == 0) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("   ");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
             }
 
             if (map[i] == 0)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("挖宝");
               gpibean.setAct_id(1411);
               gpibean.setP1(i + 1 + hor + user_can * 10);
 
               gpibean.setIs_NewLine(0);
 
               gpPack.list.add(gpibean);
             }
             else
             {
               int type = 20;
               if (map[i] != 9)
               {
                 type = 15;
               }
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(type);
               gpibean.setContent(" " + Mine_Logic.type_name[map[i]] + " ");
               gpibean.setIs_NewLine(0);
 
               gpPack.list.add(gpibean);
             }
 
           }
 
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您今日的挖宝机会已经用完,欢迎明天继续挑战!");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         if (show_nbut)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("       ");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(53);
           gpibean.setContent("继续挖宝");
           gpibean.setAct_id(1411);
           gpibean.setP2(1);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
       }
       else if (can_cj == -1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("宝石矿洞开放时间为每日9点至12点");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (can_cj == -2)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("对不起,只有充值过金砖的玩家才可以参加矿洞挖宝.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("金砖充值");
         gpibean.setAct_id(1198);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (can_cj == -3)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("参加矿洞挖宝需要等级到达10级");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (can_cj == -5)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您今日的挖宝次数已到达" + limit_count + "次上限,祝您明天好运");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (can_cj == -6)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您需要购买铲子(10000银两,可挖100次)继续挖宝");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("购买");
         gpibean.setAct_id(1412);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else if (can_cj == -11)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您的负重已满,请清理之后再来继续挖宝");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       for (int i = 0; i < Mine_Logic.log_str.length; i++)
       {
         if (Mine_Logic.log_str[i] != null)
         {
           String[] aa = Mine_Logic.log_str[i].split("/");
 
           String[] bb = aa[0].split("[)]");
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(bb[0] + ")");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(aa[1]);
           gpibean.setAct_id(780);
           gpibean.setP1(Integer.parseInt(bb[1]));
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(aa[2]);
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
 
   public static int send_mine_buy(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int gm = req.getP1();
     int rtn = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(1412);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("购买铲子");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1411);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     int lvl = User.getLvl(ses.getSid());
     int pr = 10000;
     int wb_time = 200;
     int limit_count = 200;
 
     if ((lvl >= 30) && (lvl < 40)) {
       limit_count = 300;
     }
     if ((lvl >= 40) && (lvl < 50)) {
       limit_count = 400;
     }
     if ((lvl >= 50) && (lvl < 60)) {
       limit_count = 500;
     }
     if ((lvl >= 60) && (lvl < 70)) {
       limit_count = 600;
     }
     if ((lvl >= 70) && (lvl < 80)) {
       limit_count = 700;
     }
     if ((lvl >= 80) && (lvl < 90)) {
       limit_count = 800;
     }
     if ((lvl >= 90) && (lvl < 100)) {
       limit_count = 900;
     }
     if (lvl >= 100) {
       limit_count = 1000;
     }
 
     int user_can = 0;
 
     int[] db_c = Mine_Logic.getUser_WB_Count(ses.getRoleid());
     wb_time = db_c[0];
     user_can = db_c[1];
 
     if (limit_count <= wb_time) {
       RequestProcess.sendMsgBox(rps, "您今天的挖宝次数已经满了，请明天再来购买铲子挖宝吧!");
     } else if (user_can > 0) {
       RequestProcess.sendMsgBox(rps, "您的铲子耐久还有" + user_can + "点，耐久没了再来购买吧!");
     } else {
       int r = -9;
 
       if (TempLogic.getUserMoney(ses.getRoleid()) >= pr)
       {
         r = Mine_Logic.addUser_Can_Count(ses.getRoleid(), 100);
         if (r == 1)
         {
           TempLogic.userAddMoney(ses.getRoleid(), -pr, 85, 0, 0);
         }
 
       }
       else
       {
         r = -1;
       }
 
       if (r == 1)
       {
         if (rtn == 6621) {
           req.setP1(0);
           req.setP2(0);
           req.setP3(0);
           req.setP4(0);
           req.setP5(0);
           send_helper_wb(req, rps, ses, site);
           return 2;
         }
         flag = false;
         RequestProcess.sendMsgBox(rps, "您成功购买了一把铲子花费10000两，获得了100次挖宝机会");
         RequestProcess.sendCancelQRTN(rps);
         return 2;
       }
 
       if (r == -1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的资金不足,无法购买铲子!");
       }
       else if (r == -9)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您今日的挖宝次数已到达100次上限,祝您明天好运.");
       }
 
     }
 
     return 1;
   }
 
   public static int send_helper_wb(SanguoRequest req, SanguoResponse rps, Session ses, SiteBean site)
   {
     if (!SanGuoUtil.WBZS) {
       RequestProcess.sendMsgBox(rps, "自动挖宝功能已关闭");
       return 1;
     }
 
     if (ses.getAttribute("wabao_time") != null) {
       long time = (System.currentTimeMillis() - ((Long)ses.getAttribute("wabao_time")).longValue()) / 1000L;
       if (time < 1L) {
         RequestProcess.sendMsgBox(rps, "操作过快，请稍后再试!");
         return 1;
       }
     }
     ses.setAttribute("wabao_time", Long.valueOf(System.currentTimeMillis()));
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int type = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(6621);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("土行孙");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
     if (vip == null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("师傅在此让我恭候有缘人，你我的缘分似乎还不够啊");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("如何成为有缘人?");
       gpibean.setAct_id(6622);
       gpibean.setP1(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       int lvl = User.getLvl(ses.getSid());
       int hor = Integer.parseInt(Util.formatTime(new Date().getTime(), "HH"));
       int wb_time = 200;
       int limit_count = 200;
       if ((lvl >= 30) && (lvl < 40)) {
         limit_count = 300;
       }
       if ((lvl >= 40) && (lvl < 50)) {
         limit_count = 400;
       }
       if ((lvl >= 50) && (lvl < 60)) {
         limit_count = 500;
       }
       if ((lvl >= 60) && (lvl < 70)) {
         limit_count = 600;
       }
       if ((lvl >= 70) && (lvl < 80)) {
         limit_count = 700;
       }
       if ((lvl >= 80) && (lvl < 90)) {
         limit_count = 800;
       }
       if ((lvl >= 90) && (lvl < 100)) {
         limit_count = 900;
       }
       if (lvl >= 100) {
         limit_count = 1000;
       }
 
       int user_can = 0;
       int[] db_c = Mine_Logic.getUser_WB_Count(ses.getRoleid());
       wb_time = db_c[0];
       user_can = db_c[1];
       if ((hor < 9) || (hor >= 12)) {
         RequestProcess.sendMsgBox(rps, "挖宝的开放时间为每日9点至12点!");
         return 1;
       }
       if (limit_count <= wb_time) {
         RequestProcess.sendMsgBox(rps, "您今天的挖宝次数已经满了，请明天再来吧!");
         return 1;
       }
       if (user_can <= 0) {
         RequestProcess.sendMsgBox(rps, "您需要购买铲子(可挖100次)!才能继续挖宝哦！友情提示铲子可以去挖宝人处购买。");
         return 1;
       }
       if ((User.getLvl(ses.getSid()) < 30) && ((vip == null) || ((vip != null) && (vip.getLevel() < 3)))) {
         RequestProcess.sendMsgBox(rps, "您的等级还不能参与挖宝，请尽快升级到30级吧，也可通过升级VIP等级到3级参与挖宝活动");
         return 1;
       }
 
       int vip_count = 0;
       if (vip != null) {
         if (vip.getLevel() >= 8)
           vip_count = 30;
         else if (vip.getLevel() >= 7)
           vip_count = 15;
         else if (vip.getLevel() >= 5)
           vip_count = 10;
         else if (vip.getLevel() >= 2) {
           vip_count = 5;
         }
       }
 
       if (limit_count - wb_time < vip_count) {
         vip_count = limit_count - wb_time;
       }
 
       if (user_can < vip_count) {
         vip_count = user_can;
       }
 
       if (user_can > 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("说明");
         gpibean.setAct_id(6622);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("今日还可以挖宝" + (type == 1 ? limit_count - wb_time - vip_count : limit_count - wb_time) + 
           "次，您的铲子耐久还有" + (type == 1 ? user_can - vip_count : user_can) + "点");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("挖宝");
         gpibean.setAct_id(6621);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("购买铲子");
         gpibean.setAct_id(1412);
         gpibean.setP1(2);
         gpibean.setP5(6621);
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("今日还可以挖宝" + (limit_count - wb_time) + "次，您需要购买铲子(10000银两,可挖100次)继续挖宝");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(53);
         gpibean.setContent("购买");
         gpibean.setAct_id(1412);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (type == 1)
       {
         if (User.getWeight(ses.getSid()) >= User.getMaxWeight(ses.getSid())) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您的负重到达上限，挖到的物品将转交给童子保管");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         boolean isfight = false;
         String wb_info = "本次共挖宝" + vip_count + "次，";
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(wb_info);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         int s_num = 0;
         int g_num = 0;
         int n_num = 0;
 
         ArrayList gids1 = new ArrayList();
         ArrayList gids2 = new ArrayList();
         for (int i = 0; i < vip_count; i++)
         {
           wb_info = WBinfo(req, rps, ses, site, wb_time);
           String[] arr = wb_info.split("/");
           if (arr.length > 1)
             switch (Integer.parseInt(arr[0])) {
             case 0:
               n_num++;
               break;
             case 1:
               s_num += Integer.parseInt(arr[1]);
               break;
             case 2:
               g_num += Integer.parseInt(arr[1]);
               break;
             case 3:
               gids1.add(arr[1]);
             default:
               break;
             }
           else gids2.add(wb_info);
 
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("获得" + g_num + "金砖," + s_num + "银两,挖空" + n_num + "次");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("获得物品包括:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         int n = 0;
         for (int i = 0; i < gids1.size(); i++)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(12);
           gpibean.setContent((String)gids1.get(i) + " ");
           if (n % 3 == 0)
             gpibean.setIs_NewLine(1);
           else {
             gpibean.setIs_NewLine(0);
           }
           gpPack.list.add(gpibean);
           n++;
         }
 
         for (int i = 0; i < gids2.size(); i++)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent((String)gids2.get(i) + " ");
           if (n % 3 == 0)
             gpibean.setIs_NewLine(1);
           else {
             gpibean.setIs_NewLine(0);
           }
           gpPack.list.add(gpibean);
           n++;
         }
 
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static String WBinfo(SanguoRequest req, SanguoResponse rps, Session ses, SiteBean site, int wb_time)
   {
     int count = Mine_Logic.addUser_WB_Count(ses.getRoleid());
     boolean cc = TitleDAO.addUserYear(ses.getRoleid(), 3, 1);
     if (cc) {
       ChatLogic.addSystemMessage(ses.getRoleid(), "您参加了挖宝活动，获得一年修行");
     }
 
     if ((User.getLvl(ses.getSid()) >= 30) && (wb_time >= 199) && (FunctionSettingLogic.getHDStateFromMaster(3))) {
       int day = 0;
       int month = 0;
       if (TaskThread.now_date != null)
       {
         day = SanGuoUtil.DAY_OF_MONTH;
         month = SanGuoUtil.MONTH + 1;
 
         if (MTK_Logic.GetFeastPresentCount(ses.getRoleid(), month, day, 271).intValue() < 1) {
           int rtn = MTK_Logic.insertFeastPresentLogs(ses.getRoleid(), month, day, 271);
           if (rtn == 1) {
             Goods_Logic.userAddGoods(ses.getRoleid(), 271, 1, 90);
             ChatLogic.addPrivateChat(1000, "系统", ses.getRoleid(), "", 
               "恭喜您完成挖宝获得5.1'劳动奖章'1个,使用后可获得经验值奖励");
           }
         }
       }
     }
 
     String str = "";
     int goodsid = 0;
     int gold = 0;
     int silver = 0;
     int logmessage = 0;
     int worldflag = 0;
     StoneBean sb = null;
     int randnum = new Random().nextInt(10000);
 
     if (randnum < 3000) {
       str = "0/空";
       return str;
     }if ((randnum >= 3000) && (randnum < 3500)) {
       silver = 20;
     } else if ((randnum >= 3500) && (randnum < 4000)) {
       silver = 30;
     } else if ((randnum >= 4000) && (randnum < 5000)) {
       silver = 50;
     } else if ((randnum >= 5000) && (randnum < 6000)) {
       silver = 80;
     } else if ((randnum >= 6000) && (randnum < 6350)) {
       silver = 100;
     } else if ((randnum >= 6350) && (randnum < 6450)) {
       silver = 200;
     } else if ((randnum >= 6450) && (randnum < 6500)) {
       silver = 1000;
       logmessage = 1;
     } else if ((randnum >= 6500) && (randnum < 6600)) {
       goodsid = GoodsDAO.getRandGoods(1, 11);
     } else if ((randnum >= 6600) && (randnum < 6800)) {
       goodsid = GoodsDAO.getRandGoods(1, 12);
     }
     else if ((randnum >= 6800) && (randnum < 8000)) {
       goodsid = GoodsDAO.getRandGoods(1, 13);
     }
     else if ((randnum >= 8000) && (randnum < 8050)) {
       goodsid = 71;
     } else if ((randnum >= 8050) && (randnum < 8100)) {
       goodsid = 74;
     } else if ((randnum >= 8100) && (randnum < 8300)) {
       gold = 1;
       logmessage = 1;
     }
     else if ((randnum >= 8300) && (randnum < 8400)) {
       gold = 1;
       logmessage = 1;
     }
     else if ((randnum >= 8400) && (randnum < 8600)) {
       goodsid = 12;
     } else if ((randnum >= 8600) && (randnum < 8800)) {
       goodsid = 13;
     } else if ((randnum >= 8800) && (randnum < 9000)) {
       goodsid = 14;
     } else if ((randnum >= 9000) && (randnum < 9100)) {
       goodsid = 15;
       logmessage = 1;
     } else if ((randnum >= 9100) && (randnum < 9150)) {
       goodsid = 16;
       logmessage = 1;
     } else if ((randnum >= 9150) && (randnum < 9200)) {
       goodsid = 32;
       logmessage = 1;
     } else if ((randnum >= 9200) && (randnum < 9300)) {
       goodsid = 31;
       logmessage = 1;
     } else if ((randnum >= 9300) && (randnum < 9500)) {
       goodsid = 30;
     } else if ((randnum >= 9500) && (randnum < 9700)) {
       goodsid = 29;
     } else if ((randnum >= 9700) && (randnum < 9900)) {
       goodsid = 28;
     } else if ((randnum >= 9900) && (randnum < 9915)) {
       goodsid = GoodsDAO.getRandGoods(2, 1);
       logmessage = 1;
     } else if ((randnum >= 9915) && (randnum < 9925)) {
       goodsid = GoodsDAO.getRandGoods(2, 2);
       logmessage = 1;
     } else if ((randnum >= 9925) && (randnum < 9930)) {
       goodsid = GoodsDAO.getRandGoods(2, 3);
       logmessage = 1;
     } else if ((randnum >= 9930) && (randnum < 9955)) {
       sb = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 1, 6);
       logmessage = 1;
     } else if ((randnum >= 9955) && (randnum < 9970)) {
       sb = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 2, 6);
       logmessage = 1;
     } else if ((randnum >= 9970) && (randnum < 9976)) {
       sb = ArmingLogic.create_Rnd_stone_for_user(ses.getRoleid(), 3, 6);
       logmessage = 1;
     } else if ((randnum >= 9976) && (randnum < 9986)) {
       goodsid = 87;
       logmessage = 1;
     } else if ((randnum >= 9986) && (randnum < 9990)) {
       goodsid = 88;
       logmessage = 1;
       worldflag = 1;
     } else if ((randnum >= 9990) && (randnum < 9992)) {
       goodsid = 89;
       logmessage = 1;
       worldflag = 1;
     } else if ((randnum >= 9992) && (randnum < 9997)) {
       goodsid = 154;
       logmessage = 1;
     } else if ((randnum >= 9997) && (randnum < 9999)) {
       goodsid = 155;
       logmessage = 1;
       worldflag = 1;
     } else if (randnum == 9999) {
       goodsid = 156;
       logmessage = 1;
       worldflag = 1;
     }
 
     String sid = ses.getSid();
     if (silver > 0) {
       str = "1/" + silver;
       TempLogic.userAddMoney(ses.getRoleid(), silver, 85, 0, 0);
       if (logmessage == 1) {
         Mine_Logic.add_log_minemessage("恭喜" + User.getRoleName(ses.getSid()) + 
           "挖到" + silver + "银两", rps, req, ses, site);
       }
     }
     if (gold > 0) {
       str = "2/" + gold;
       TempLogic.userAddGold(ses.getRoleid(), gold, 32, 0, 0);
       if (logmessage == 1) {
         Mine_Logic.add_log_minemessage("恭喜" + User.getRoleName(ses.getSid()) + 
           "挖到" + gold + "金砖", rps, req, ses, site);
       }
     }
 
     if (goodsid > 0) {
       Goods_Bean gb = Goods_Logic.getGoodsInfo(goodsid);
       str = gb.getName();
 
       if ((User.getWeight(ses.getSid()) + gb.getWeight() <= 
         User.getMaxWeight(ses.getSid())) || (gb.getWeight() == 0))
         Goods_Logic.userAddGoods(ses.getRoleid(), goodsid, 1, 35);
       else {
         int i = InnLogic.updateInnUserGoods_Pick(ses.getRoleid(), goodsid, 1, 1);
       }
 
       if (logmessage == 1) {
         Mine_Logic.add_log_minemessage(User.getRoleName(sid) + "挖到" + 
           gb.getName(), rps, req, ses, site);
       }
       if (worldflag == 1) {
         str = "3/" + str;
         ChatLogic.sendWordChat("恭喜" + User.getRoleName(sid) + "在花果山后山挖到一个" + gb.getName());
       }
     }
     if (sb != null) {
       str = sb.getLevel() + "级" + sb.getName();
       Mine_Logic.add_log_minemessage(User.getRoleName(sid) + "挖到" + 
         sb.getLevel() + "级" + 
         sb.getName(), rps, req, ses, site);
       str = "3/" + str;
     }
 
     return str;
   }
 
   public static void bzFight(SanguoRequest req, SanguoResponse rps, Session ses, SiteBean site) {
     FightBase fight = null;
     int teamid = NPCLogic.getHoubingNpc(User.getLvl(ses.getSid()));
     fight = FightLogic.initPlayerVsTeamNpcBoutFight(ses.getSid(), site.getId(), teamid, 10467);
     if (fight != null) {
       if (fight.getAppearYuanshen() == 1)
         RequestProcess.sendMsgBox(rps, "恭喜您遇到仙宠元神，可用收妖银葫或收仙金葫将其收降！");
       else {
         RequestProcess.sendMsgBox(rps, "您的运气好糟糕啊，遭遇到巡逻中的护宝猴兵队");
       }
       ses.setAttribute("MTK_Fight_Name", "护宝猴兵");
       MTK_Logic.send_init_fight_info(req, rps, ses, site, fight);
     }
   }
 
   public static int send_wbzs_help(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(6622);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("土行孙");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("VIP玩家可以开启连续挖宝功能");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("对应级别");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("vip2:连续挖5次");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("vip5:连续挖10次");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("vip7:连续挖15次");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("vip8:连续挖30次");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestMine
 * JD-Core Version:    0.6.2
 */