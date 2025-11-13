 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.BindPhoneRole;
 import com.game.xiyou.bean.ChiBiUser;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.MapPosBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.SiteNPC;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.db.GoodsDAO;
 import com.game.xiyou.db.InnDAO;
 import com.game.xiyou.db.LockDAO;
 import com.game.xiyou.db.PhoneLogonDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.db.SanGuoDAO;
 import com.game.xiyou.fight.ChiBiFightManager;
 import com.game.xiyou.fight.DuelFightManager;
 import com.game.xiyou.fight.FightSessionManager;
 import com.game.xiyou.ht.HTDao;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.BdSilverLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.GoodsTradeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.InnLogic;
 import com.game.xiyou.logic.LockLogic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.StrangerMessLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.Msg_New_Type;
 import com.game.xiyou.mtk.db.xyLogin_DAO;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.pay.PayDAO;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.mag8.cache.engine.FluctuantCache;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.Hashtable;
 
 public class RequestInn
 {
   public static Hashtable<Long, String> bingingphone = new Hashtable();
   public static Hashtable<String, Integer> yzmphone = new Hashtable();
 
   public static int noinValidation = 0;
   public static int scbdValidation = 1;
   public static int jcbdValidation = 2;
   public static int bdsjValidation = 3;
   public static int mmbhValidation = 4;
 
   public static int send_inn_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag1 = true;
 
     gpPack.setPage_id(1415);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("馆驿");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     ArrayList list = InnLogic.getPlayerCortege(ses.getRoleid(), 2);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("寄存物品");
     gpibean.setAct_id(1416);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("提取物品");
     gpibean.setAct_id(1417);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("城市传送");
     gpibean.setAct_id(1418);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (list.size() > 0) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("(" + list.size() + ")");
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     boolean flag = LockLogic.isLock(ses.getRoleid());
 
     if (flag) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("使用物品锁");
       gpibean.setAct_id(1421);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("设置物品锁");
       gpibean.setAct_id(1422);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag1) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_inn_inn_goods(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
 
     boolean flag = true;
 
     int type = req.getP2();
 
     gpPack.setPage_id(1416);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("寄存物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
     gpPack.setPage_tab(1);
     gpPack.setPage_action(1);
 
     gpPack.setRtn_act_id(1415);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_inn_inn_arming(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int action = req.getP2();
     int armingid = req.getP1();
 
     boolean flag = true;
 
     if (action == 1)
     {
       if (ArmingLogic.SaveUserArming(ses.getRoleid(), armingid) == 100) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放！");
       } else {
         flag = false;
         RequestProcess.sendMsgBox(rps, "寄存装备成功");
         req.setP1(0);
         req.setP2(0);
         return send_inn_inn_goods(req, rps, ses);
       }
 
     }
 
     return 1;
   }
 
   public static int send_inn_inn_ore(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1424);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("寄存物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1415);
 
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
     gpibean.setType(62);
     gpibean.setContent("药品");
     gpibean.setAct_id(1416);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("装备");
     gpibean.setAct_id(1423);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("矿石");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("杂物");
     gpibean.setAct_id(1425);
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
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(1424);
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
         gpibean.setAct_id(1426);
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
         gpibean.setType(62);
         gpibean.setContent("寄存");
         gpibean.setAct_id(1427);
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
 
   public static int send_inn_inn_others(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1425);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("寄存物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1415);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("药品");
     gpibean.setAct_id(1416);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("装备");
     gpibean.setAct_id(1423);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("矿石");
     gpibean.setAct_id(1424);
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
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(1425);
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
 
         if (GoodsTradeLogic.getJinQuanTypeByThingid(bean.getId()) <= 0)
         {
           String name = "";
           if (bean.getName().length() > 8)
             name = bean.getName().substring(0, 5) + "...";
           else {
             name = bean.getName();
           }
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(name);
           gpibean.setAct_id(1426);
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
           gpibean.setType(62);
           gpibean.setContent("寄存");
           gpibean.setAct_id(1427);
           gpibean.setP1(bean.getId());
           gpibean.setP2(4);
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
 
   public static int send_inn_inn_goods_save(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int type = req.getP2();
     int error = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(1427);
 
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
 
     if (error == 1)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您输入的数量不正确");
     }
 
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
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("寄存后如在馆驿提取每次须100两");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入寄存数量(1到30个)");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("1");
       gpibean.setP1(2);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定");
       gpibean.setAct_id(1446);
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
 
     gpPack.setRtn_act_id(1416);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_inn_inn_goods_save_confirm(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int type = req.getP2();
 
     int count = 0;
     try {
       count = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
     boolean flag = true;
 
     gpPack.setPage_id(1446);
 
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
       if ((count > mgb.getNum()) || (count < 1) || (count > 30))
       {
         req.setP1(gid);
         req.setP2(type);
         req.setP3(1);
         return 2;
       }
 
       long lastacttime = 0L;
       try {
         lastacttime = ((Long)ses.getAttribute("addStallGoods")).longValue();
       } catch (Exception localException1) {
       }
       if (System.currentTimeMillis() - lastacttime < 15000L) {
         RequestProcess.sendMsgBox(rps, "操作太快,请稍后再试.");
         req.setP1(gid);
         req.setP2(type);
         req.setP3(1);
         return 2;
       }
       ses.setAttribute("addStallGoods", Long.valueOf(System.currentTimeMillis()));
 
       synchronized (ses.getRoleid().intern())
       {
         int ret = InnLogic.updateInnUserGoods(ses.getRoleid(), gid, count, 1, ses.getSid(), 0);
         if (ret == 100)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
         }
         else if (ret == 101) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您操作频繁,请稍候再试!");
         }
         else if (ret == 102) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您存在馆驿里的物品数量不能超过200个!");
         }
         else {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您成功寄存了" + count + "个" + mgb.getName() + ",目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
         }
       }
     }
     flag = false;
     RequestProcess.sendMsgBox(rps, "您没有这个物品");
 
     gpPack.setRtn_act_id(1416);
     return 5;
   }
 
   public static int send_inn_goods_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
 
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1426);
 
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
 
       if (mgb.getName().length() > 8) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("名称:" + mgb.getName().substring(0, 8));
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("\t " + mgb.getName().substring(8));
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
       gpibean.setType(62);
       gpibean.setContent("寄存");
       gpibean.setAct_id(1427);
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
       gpPack.setRtn_act_id(1424);
     }
     else if (type == 4)
     {
       gpPack.setRtn_act_id(1425);
     }
     else
     {
       gpPack.setRtn_act_id(1416);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_arming_detail(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int armingid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1428);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1423);
 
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
 
     Arming_Bean ab = ArmingLogic.getArmingBeanByID(armingid, ses.getRoleid());
 
     if (ab != null)
     {
       String[] str1 = ab.getXG().split(",");
       gpPack.setTitle(ab.getName());
 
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
       gpibean.setContent("名称:" + ab.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果:" + ab.getXG());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("   " + ab.getXG());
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
 
       String str = ab.getNeed(ses.getSid());
       str = str.replace("<br/>", "");
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("佩戴所需条件:" + str);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有这个物品");
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_inn_goods_pick(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1417);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("提取物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
     gpPack.setPage_tab(1);
     gpPack.setPage_action(1);
 
     gpPack.setRtn_act_id(1415);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_inn_inn_arming_pick(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int armingid = req.getP1();
 
     int action = req.getP2();
 
     int type = req.getP3();
 
     boolean flag = true;
 
     if (action == 2) {
       flag = false;
       String str = "提取装备将要花费100银两,确认提取吗?";
       RequestProcess.sendMsgBox_Sel(rps, str, "确认", 1429, armingid, 1, 0, 0, 0);
     }
     if (action == 1)
     {
       int ret = ArmingLogic.pickUserArming(ses.getRoleid(), armingid, 1, ses.getSid());
       if (ret == 100) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
       }
       if (ret == -1) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "提取装备失败!");
       }
       if (ret == -2) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的负重不够,无法提取装备!");
       }
       if (ret == -3) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您没有100两,无法提取装备!");
       }
       if (ret == 1) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "提取装备成功!花费了100两");
       }
 
     }
 
     return 1;
   }
 
   public static int send_inn_inn_ore_pick(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1430);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("提取物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1415);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("药品");
     gpibean.setAct_id(1417);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("装备");
     gpibean.setAct_id(1429);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("矿石");
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("杂物");
     gpibean.setAct_id(1431);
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
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(1430);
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
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setAct_id(1432);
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
         gpibean.setType(62);
         gpibean.setContent("提取");
         gpibean.setAct_id(1433);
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
 
   public static int send_inn_inn_others_pick(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1431);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("提取物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1415);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("药品");
     gpibean.setAct_id(1417);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("装备");
     gpibean.setAct_id(1429);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("矿石");
     gpibean.setAct_id(1430);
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
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(1431);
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
         String name = "";
         if (bean.getName().length() > 8)
           name = bean.getName().substring(0, 5) + "...";
         else {
           name = bean.getName();
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(name);
         gpibean.setAct_id(1432);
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
         gpibean.setType(62);
         gpibean.setContent("提取");
         gpibean.setAct_id(1433);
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
 
   public static int send_inn_goods_info_pick(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int type = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1432);
 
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
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     Goods_Bean mgb = Goods_Logic.getGoodsInfo(gid);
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
         gpibean.setContent("\t " + mgb.getName().substring(8));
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
       gpibean.setType(62);
       gpibean.setContent("提取");
       gpibean.setAct_id(1433);
       gpibean.setP1(gid);
       gpibean.setP2(type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您没有这个物品");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (type == 5)
     {
       gpPack.setRtn_act_id(1430);
     }
     else if (type == 4)
     {
       gpPack.setRtn_act_id(1431);
     }
     else
     {
       gpPack.setRtn_act_id(1417);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_arming_detail_pick(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int armingid = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1434);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1429);
 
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
 
     Arming_Bean ab = ArmingLogic.getInnArmingBeanByID(armingid, ses.getRoleid());
 
     if (ab != null)
     {
       gpPack.setTitle(ab.getName());
 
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
       gpibean.setContent("名称:" + ab.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("   " + ab.getXG());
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
 
       String str = ab.getNeed(ses.getSid());
       str = str.replace("<br/>", "");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("佩戴所需条件:" + str);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("您没有这个装备");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_inn_goods_pick_select(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int type = req.getP2();
     int error = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(1433);
 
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
 
     if (error == 1)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您输入的数量不正确");
     }
     if (error == 2)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您的负重不够了");
     }
     if (error == 3)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您没有足够的银两来提取物品");
     }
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
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("寄存数量:" + mgb.getNum());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("请输入提取数量(1到30个)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(35);
         gpibean.setContent("1");
         gpibean.setP1(2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确定提取");
         gpibean.setAct_id(1435);
         gpibean.setP1(gid);
         gpibean.setP2(type);
         gpibean.setP3(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("每提取一次物品需花费100两");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
     if (type == 5)
     {
       gpPack.setRtn_act_id(1430);
     }
     else if (type == 4)
     {
       gpPack.setRtn_act_id(1431);
     }
     else
     {
       gpPack.setRtn_act_id(1417);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_inn_inn_goods_pick_confirm(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int gid = req.getP1();
     int type = req.getP2();
     int backtype = req.getP3();
     int count = req.getP4();
 
     if (backtype == 1)
       try {
         count = Integer.parseInt(req.getP_str1().trim());
       }
       catch (Exception localException)
       {
       }
     boolean flag = true;
 
     gpPack.setPage_id(1435);
 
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
 
     if (backtype == 1) {
       String str = "提取物品将要花费100银两,确认提取吗?";
       RequestProcess.sendMsgBox_Sel(rps, str, "确认", 1435, gid, type, 0, count, 0);
       return 7;
     }
 
     ArrayList list = InnLogic.getInnUserGoodsList(ses.getRoleid(), type);
     for (int i = 0; i < list.size(); i++)
     {
       MyGoodsBean mgb = (MyGoodsBean)list.get(i);
       if (mgb.getId() == gid)
       {
         if ((count > mgb.getNum()) || (count < 1) || (count > 30))
         {
           req.setP1(gid);
           req.setP2(type);
           req.setP3(1);
           return 2;
         }
         if (User.getWeight(ses.getSid()) + count > User.getMaxWeight(ses.getSid()))
         {
           req.setP1(gid);
           req.setP2(type);
           req.setP3(2);
           return 2;
         }
 
         if (TempLogic.getUserMoney(ses.getRoleid()) < 100)
         {
           req.setP1(gid);
           req.setP2(type);
           req.setP3(3);
           return 2;
         }
 
         long lastacttime = 0L;
         try {
           lastacttime = ((Long)ses.getAttribute("addStallGoods")).longValue();
         } catch (Exception localException1) {
         }
         if (System.currentTimeMillis() - lastacttime < 15000L) {
           RequestProcess.sendMsgBox(rps, "操作太快,请稍后再试.");
           req.setP1(gid);
           req.setP2(type);
           req.setP3(1);
           return 2;
         }
         ses.setAttribute("addStallGoods", Long.valueOf(System.currentTimeMillis()));
 
         int ret = InnLogic.updateInnUserGoods(ses.getRoleid(), gid, count, 2, ses.getSid(), 0);
         if (ret == 100) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
         }
         else if (ret == 101) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您操作频繁,请稍候再试!");
         }
         else {
           TempLogic.userAddMoney(ses.getRoleid(), -100, 6, 0, 0);
 
           flag = false;
           RequestProcess.sendMsgBox(rps, "您成功提取了" + count + "个" + mgb.getName() + ",花费了100两," + "目前负重" + User.getWeight(ses.getSid()) + "/" + User.getMaxWeight(ses.getSid()));
         }
 
       }
 
     }
 
     gpPack.setRtn_act_id(1417);
     return 5;
   }
 
   public static int send_inn_inn_transfer(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int error = req.getP1();
 
     if (error == 1)
     {
       RequestProcess.sendMsgBox(rps, "传送类型不匹配不能传送!");
     }
     if (error == 2)
     {
       RequestProcess.sendMsgBox(rps, "您的银两不够,不能传送!");
     }
     if (error == 3)
     {
       RequestProcess.sendMsgBox(rps, "传送失败!");
     }
     if (error == 4)
     {
       RequestProcess.sendMsgBox(rps, "您在10级前还不能使用传送功能,先在新手村区加紧练级吧!");
     }
 
     return 1;
   }
 
   public static int send_inn_inn_transfer_confirm(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int siteid = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1436);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("城市传送");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1418);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (User.getLvl(ses.getSid()) < 10)
     {
       req.setP1(4);
       return 2;
     }
 
     SiteBean tosite = SiteLogic.getSiteInfo(siteid);
 
     String str = "您确定免费传送到" + tosite.getName() + "吗?";
 
     flag = false;
     RequestProcess.sendMsgBox_Sel(rps, str, "确定传送", 1437, siteid, 0, 0, 0, 0);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_inn_transfer_confirm2(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int siteid = req.getP1();
 
     int state = req.getP2();
 
     int tarnpc = req.getP3();
 
     int type = req.getP4();
 
     int update = req.getP5();
 
     boolean flag1 = true;
 
     gpPack.setPage_id(1437);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("传送");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1418);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int flag = 0;
 
     if (FightSessionManager.checkPkMe(req.getSid())) {
       RequestProcess.sendMsgBox(rps, "遭遇到PK战，无法传送");
       SiteBean site = User.getUserCurSite(ses.getSid());
       MTK_Logic.process_user_Fight_con2(req, rps, ses, site);
       return 1;
     }
 
     boolean ff = false;
     SiteBean bean2 = SiteLogic.getSiteInfo(siteid);
     SiteBean mysite = User.getUserCurSite(ses.getSid());
 
     if (bean2 != null) {
       if (mysite.getId() != siteid) {
         VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
         if ((siteid == 43) && (User.getLvl(ses.getSid()) < 15) && ((vip == null) || ((vip != null) && (vip.getLevel() < 1)))) {
           RequestProcess.sendMsgBox(rps, "您还没有达到15级，无法传送到蟠桃园");
           RequestProcess.sendCancelQRTN(rps);
           return 1;
         }if ((siteid == 50) && (User.getLvl(ses.getSid()) < 20)) {
           RequestProcess.sendMsgBox(rps, "您还没有达到20级，无法进入大闹天宫活动");
           RequestProcess.sendCancelQRTN(rps);
           return 1;
         }if ((siteid == 44) && (User.getLvl(ses.getSid()) < 30) && ((vip == null) || ((vip != null) && (vip.getLevel() < 3)))) {
           RequestProcess.sendMsgBox(rps, "您还没有达到30级，无法传送到花果山后山,您达到VIP3级时不需要达到30级就可挖宝了");
           RequestProcess.sendCancelQRTN(rps);
           return 1;
         }if ((siteid == 45) && (User.getLvl(ses.getSid()) < 20) && ((vip == null) || ((vip != null) && (vip.getLevel() < 1)))) {
           RequestProcess.sendMsgBox(rps, "您还没有达到20级，无法传送到离恨天");
           RequestProcess.sendCancelQRTN(rps);
           return 1;
         }if ((siteid == 59) && (User.getLvl(ses.getSid()) < 47) && ((vip == null) || ((vip != null) && (vip.getLevel() < 5)))) {
           RequestProcess.sendMsgBox(rps, "您还没有达到47级，无法传送到阴阳界");
           RequestProcess.sendCancelQRTN(rps);
           return 1;
         }if (((siteid == 41) || (siteid == 46) || (siteid == 42)) && (User.getLvl(ses.getSid()) < 15)) {
           RequestProcess.sendMsgBox(rps, "您还没有达到15级，无法传送到" + SiteLogic.getSiteInfo(siteid).getName());
           RequestProcess.sendCancelQRTN(rps);
           return 1;
         }if (type == 1) {
           RequestProcess.sendMsgBox(rps, "您还没有达到16级，无法传送到" + SiteLogic.getSiteInfo(siteid).getName());
           RequestProcess.sendCancelQRTN(rps);
           return 1;
         }if ((siteid == 86) && (User.getLvl(ses.getSid()) < 30)) {
           RequestProcess.sendMsgBox(rps, "您还没有达到30级，无法传送到赌神大赛");
           RequestProcess.sendCancelQRTN(rps);
           return 1;
         }if ((siteid == 87) && (User.getLvl(ses.getSid()) < 20)) {
           RequestProcess.sendMsgBox(rps, "您还没有达到20级，无法传送到修罗杀阵");
           RequestProcess.sendCancelQRTN(rps);
           return 1;
         }
         int side = 0;
         if (siteid == 50) {
           side = ChiBiFightManager.getPlayerSide(ses.getRoleid());
           try {
             ChiBiFightManager.getChiBiPkUser(ses.getRoleid()).setSiteid(0);
           } catch (Exception localException) {
           }
           ChiBiFightManager.getDanaotiangong_Mode(ChiBiFightManager.getChiBiPkUser(ses.getRoleid()), ses);
         }
         ArrayList sitemissionnpclist = NPCLogic.getSiteMissionNpc(siteid, ses.getRoleid());
 
         int fromOldSiteId2 = 0;
         int x = 0;
         int y = 0;
         if ((sitemissionnpclist != null) && (sitemissionnpclist.size() > 0)) {
           for (int i = 0; i < sitemissionnpclist.size(); i++) {
             SiteNPC bean = (SiteNPC)sitemissionnpclist.get(i);
             if ((bean.getType_id() == 10) || (bean.getType_id() == 2))
             {
               if (bean.getNpcid() == 727) {
                 x = 260;
                 y = 532;
                 fromOldSiteId2 = User.getUserCurSiteId(ses.getSid());
                 break;
               }if ((bean.getNpcid() == tarnpc) && (tarnpc != 0)) {
                 x = bean.getX();
                 y = bean.getY();
                 fromOldSiteId2 = User.getUserCurSiteId(ses.getSid());
                 break;
               }if ((bean.getNpcid() == 718) || (bean.getNpcid() == 556) || (bean.getNpcid() == 898)) {
                 x = bean.getX();
                 y = bean.getY();
                 fromOldSiteId2 = User.getUserCurSiteId(ses.getSid());
                 break;
               }if ((bean.getNpcid() == 608) || (bean.getNpcid() == 734) || (bean.getNpcid() == 736) || (bean.getNpcid() == 739) || (bean.getNpcid() == 747)) {
                 x = bean.getX();
                 y = bean.getY();
                 fromOldSiteId2 = User.getUserCurSiteId(ses.getSid());
                 break;
               }if ((bean.getNpcid() == 859) || (bean.getNpcid() == 858)) {
                 x = bean.getX();
                 y = bean.getY();
                 if (bean.getNpcid() == 859) {
                   x = 510;
                   y = 160;
                 }
                 fromOldSiteId2 = User.getUserCurSiteId(ses.getSid());
                 break;
               }if (bean.getNpcid() == 1079) {
                 x = bean.getX();
                 y = bean.getY();
                 fromOldSiteId2 = User.getUserCurSiteId(ses.getSid());
                 break;
               }
             }
           }
 
           flag = 1;
           if ((x == 0) && (y == 0)) {
             MapPosBean posbean = SanGuoDAO.getRandPosBySiteid(siteid);
             x = posbean.getX();
             y = posbean.getY();
             if (siteid == 34) {
               x = 148;
               y = 188;
             }
           }
         } else {
           MapPosBean posbean = SanGuoDAO.getRandPosBySiteid(siteid);
           x = posbean.getX();
           y = posbean.getY();
           if (siteid == 34) {
             x = 148;
             y = 188;
           }
           flag = 1;
         }
         if ((siteid >= 89) && (siteid <= 93) && ((User.getUserCurSiteId(ses.getSid()) < 89) || (User.getUserCurSiteId(ses.getSid()) > 93))) {
           fromOldSiteId2 = User.getUserCurSiteId(ses.getSid());
         }
         if (siteid == 50) {
           if (ChiBiFightManager.isOpen()) {
             if (side == ChiBiFightManager.HUAGUOSHAN) {
               x = 1050;
               y = 252;
             } else if (side == ChiBiFightManager.TIANBING) {
               x = 198;
               y = 252;
             }
           } else {
             x = 198;
             y = 252;
           }
         }
         if (siteid == 59) {
           x = 210;
           y = 240;
         } else if (siteid == 18) {
           x = 502;
           y = 320;
         } else if (siteid == 86) {
           x = 156;
           y = 210;
         } else if (siteid == 87) {
           int dustate = DuelFightManager.waitFight(ses.getSid());
           if (dustate != 0) {
             req.setP1(dustate);
             RequestFactory.send_duel_error(req, rps, ses);
             return 1;
           }
 
         }
 
         if (update == 1) {
           if (User.getMyModeid(ses.getSid()) > 0) {
             User.getUserRole(ses.getSid()).setModeid(User.getMyModeid(ses.getSid()));
             User.getUserRole(ses.getSid()).setMymode(0);
           }
           User.getUserRole(ses.getSid()).setBasename("");
           ChiBiUser user = null;
           try {
             user = ChiBiFightManager.getChiBiPkUser(ses.getRoleid());
           } catch (Exception localException1) {
           }
           if (user != null) {
             ChiBiFightManager.getChiBiPkUser(ses.getRoleid()).setSiteid(1);
           }
         }
         if (state != 0) {
           fromOldSiteId2 = 0;
         }
         if ((fromOldSiteId2 == 44) || (fromOldSiteId2 == 45) || (fromOldSiteId2 == 46) || (fromOldSiteId2 == 45) || 
           (fromOldSiteId2 == 43) || (fromOldSiteId2 == 42) || (fromOldSiteId2 == 41) || (fromOldSiteId2 == 34) || 
           (fromOldSiteId2 == 50)) {
           fromOldSiteId2 = User.getUserRole(ses.getSid()).getHomeplace();
         }
         int fromOldSiteId = User.getUserCurSiteId(ses.getSid());
         int[] tpos = new int[2];
         tpos[0] = x;
         tpos[1] = y;
         User.setRolePosition(ses.getSid(), tpos);
         SanGuoDAO.updateRolePostion(ses.getRoleid(), x, y);
 
         SiteLogic.setUserCurSite(ses.getSid(), siteid);
         SanGuoLogic.insertRoleSiteLog(ses.getRoleid(), 
           User.getUserCurSiteId(ses.getSid()), 
           User.getUserFromSiteId(ses.getSid()), fromOldSiteId2);
 
         SiteLogic.routeEnterSiteUser(ses.getSid(), ses.getRoleid(), 
           User.getUserCurSiteId(ses.getSid()));
 
         SiteLogic.routeExitSiteUser(ses.getRoleid(), fromOldSiteId);
 
         SiteLogic.clearSiteUserShowList(ses.getRoleid());
 
         if ((User.getUserFromSiteId(ses.getSid()) == 87) && (User.getUserCurSiteId(ses.getSid()) != User.getUserFromSiteId(ses.getSid())))
           DuelFightManager.terminateOnline(ses.getRoleid());
       }
       else {
         flag = 1;
       }
 
     }
 
     if (flag == 0)
     {
       req.setP1(3);
       return 2;
     }
     if (flag == 1)
     {
       MapPosBean posbean = SanGuoDAO.getRandPosBySiteid(siteid);
       req.setP1(posbean.getX());
       req.setP1(posbean.getY());
       req.setP3(0);
       req.setP4(0);
       req.setP5(0);
       RequestProcess.update_userXY(req, rps, ses);
       flag1 = false;
       return 3;
     }
 
     if (flag1) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_inn_cortege(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     int action = req.getP2();
 
     boolean flag = true;
 
     if (action == 1)
     {
       CortegeBean bean = CortegeLogic.getMyCortege(ses.getRoleid(), id);
       if ((bean == null) || (bean.getNpc_id() == 1166) || (bean.getNpc_id() == 2071))
       {
         RequestProcess.sendMsgBox(rps, "此仙宠不能留守!");
       }
       else
       {
         int ret = InnLogic.updateCortegeState(id, 2, ses.getRoleid());
         ArrayList list;
         if (ret == 1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "留守仙宠成功");
           list = InnLogic.getPlayerCortege(ses.getRoleid(), 0, 0);
         }
         else if (ret == 100) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "留守仙宠失败!");
         }
 
       }
 
     }
 
     return send_inn_inn_goods(req, rps, ses);
   }
 
   public static int send_inn_inn_cortege_pick(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
 
     int action = req.getP2();
     boolean flag = true;
 
     if (action == 2) {
       flag = false;
       String str = "招领仙宠将要花费200银两,确认提取吗?";
       RequestProcess.sendMsgBox_Sel(rps, str, "确认", 1420, id, 1, 0, 0, 0);
     }
     if (action == 1)
     {
       boolean f = SanGuoUtil.playerCanUseBinDingSilver(ses);
       int money = TempLogic.getUserMoney(ses.getRoleid());
       if (f) {
         money += BdSilverLogic.getUserBinDingMoney(ses.getRoleid());
       }
       if (money < 200)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您没有200两,无法招领仙宠!");
       }
       else if (CortegeLogic.getPlayerFollowCortegeNum(ses.getRoleid()) > 9)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的随行仙宠已经有10人了,不能再招领仙宠了!");
       }
       else {
         int ret = InnLogic.updateCortegeState(id, 0, ses.getRoleid());
         if (ret == 1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "招领仙宠成功!花费了200两");
 
           if (f) {
             int user_bd_money = BdSilverLogic.getUserBinDingMoney(ses.getRoleid());
             if (user_bd_money > 0) {
               if (user_bd_money >= 200) {
                 BdSilverLogic.userAddBdSliver(ses.getRoleid(), -200, 32, 0, 0);
               } else {
                 BdSilverLogic.userAddBdSliver(ses.getRoleid(), -user_bd_money, 32, 0, 0);
                 TempLogic.userAddMoney(ses.getRoleid(), -(200 - user_bd_money), 32, 0, 0);
               }
             }
             else TempLogic.userAddMoney(ses.getRoleid(), -200, 32, 0, 0); 
           }
           else
           {
             TempLogic.userAddMoney(ses.getRoleid(), -200, 32, 0, 0);
           }
 
         }
         else if (ret == 100) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "招领仙宠失败!");
         }
 
       }
 
     }
 
     return send_inn_inn_goods_pick(req, rps, ses);
   }
 
   public static int send_inn_inn_lock(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
 
     int otype = req.getP1();
 
     int upact = req.getP2();
 
     boolean flag1 = true;
 
     gpPack.setPage_id(1264);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("物品锁");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
     gpPack.setPage_tab(1);
     gpPack.setPage_action(1);
 
     gpPack.setRtn_act_id(1414);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int type = req.getP4();
     if ((type < 1) || (type > 3)) {
       type = 1;
     }
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (SanGuoUtil.SYS_IS_BUSY) {
       flag1 = false;
       RequestProcess.sendMsgBox(rps, "系统正在自我升级,此功能稍后开放!");
     } else {
       gpPack.list = RequestTab.inn_tab(req, rps, ses);
     }
 
     if (flag1) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_inn_password(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int msg = req.getP1();
 
     boolean flag1 = true;
 
     gpPack.setPage_id(1422);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("物品锁");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1414);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请输入要使用的密码,以后贵重物品上锁或解锁都需要使用此密码,请妥善保管不要告知他人.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     boolean flag = LockLogic.isLock(ses.getRoleid());
     boolean blackflag = LockLogic.isPay(ses.getRoleid());
     if (msg == 1) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起,只有充值卡充值用户才能使用物品锁");
     } else if (msg == 2) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "密码格式只能是数字或字母");
     } else if (msg == 3) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "两次密码不相等");
     } else if (msg == 4) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "密码请输入6-12位");
     }
 
     if (flag)
     {
       req.setP1(0);
       return 2;
     }
     if (!blackflag) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起,只有充值卡充值用户才能使用物品锁.");
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("可设置的密码长度为6-12位");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入密码");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("");
       gpibean.setP1(12);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("再次输入密码");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("");
       gpibean.setP1(12);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定设置");
       gpibean.setAct_id(1439);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent(" ");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("贵重物品上锁后，即使您的帐号码不小心被别人知道了，在您找回帐号密码前，贵重的装备和仙宠也会安全的留在您的帐号上");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("汉风官网：17hf.cn");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag1) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_inn_passwordhandle(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     String password = "";
     String comfirm = "";
 
     int p1 = req.getP1();
 
     if ((!req.getP_str1().equals(null)) && (!req.getP_str1().equals(""))) {
       password = req.getP_str1();
     }
     if ((!req.getP_str2().equals(null)) && (!req.getP_str2().equals(""))) {
       comfirm = req.getP_str2();
     }
     boolean flag1 = true;
 
     gpPack.setPage_id(1439);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site != null) {
       boolean flag = LockLogic.isLock(ses.getRoleid());
       boolean blackflag = LockLogic.isPay(ses.getRoleid());
       if (flag)
       {
         req.setP_str1("");
         req.setP_str2("");
         return 2;
       }
       if (!blackflag)
       {
         req.setP1(1);
         req.setP_str1("");
         req.setP_str2("");
         return 3;
       }
       boolean whiteflag = SanGuoUtil.isNumericWord(password);
       if (!whiteflag)
       {
         req.setP1(2);
         req.setP_str1("");
         req.setP_str2("");
         return 3;
       }if ((password.length() > 12) || (password.length() < 6))
       {
         req.setP1(4);
         req.setP_str1("");
         req.setP_str2("");
         return 3;
       }if (password.equals(comfirm))
       {
         req.setP_str1(password);
         req.setP_str2("");
         req.setP5(1);
         req.setP4(1);
         return send_inn_verify_password_set(req, rps, ses);
       }
 
       req.setP1(3);
       req.setP_str1("");
       req.setP_str2("");
       return 3;
     }
 
     if (flag1) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_inn_modify(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag1 = true;
 
     gpPack.setPage_id(1438);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("馆驿");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     boolean flag = LockLogic.ismodifiedpassword(ses.getRoleid());
     if (!flag) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入要更换的密码,此密码10天后生效,生效前可随时取消此申请,取消后可继续使用以前物品锁密码.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入新密码:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("");
       gpibean.setP1(8);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("再次输入新密码:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("");
       gpibean.setP1(8);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定设置");
       gpibean.setAct_id(1440);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpPack.setRtn_act_id(1421);
     }
     else
     {
       RequestProcess.sendMsgBox_Sel(rps, "确认取消密码重置", "确定", 1441, 0, 0, 0, 0, 0);
 
       return 2;
     }
 
     if (flag1) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_inn_modifyhandle(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     String password = "";
     String comfirm = "";
 
     if ((!req.getP_str1().equals(null)) && (!req.getP_str1().equals(""))) {
       password = req.getP_str1();
     }
     if ((!req.getP_str2().equals(null)) && (!req.getP_str2().equals(""))) {
       comfirm = req.getP_str2();
     }
 
     boolean flag1 = true;
 
     gpPack.setPage_id(1440);
 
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
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     boolean flag = LockLogic.isLock(ses.getRoleid());
     boolean blackflag = LockLogic.isPay(ses.getRoleid());
     if (!flag)
     {
       return 2;
     }
     if (!blackflag)
     {
       return 3;
     }
 
     boolean whiteflag = SanGuoUtil.isNumericWord(password);
     if (whiteflag)
     {
       return 3;
     }if ((password.equals(comfirm)) && (password.length() <= 8)) {
       LockLogic.modifyPassword(password, ses.getRoleid());
 
       return 4;
     }
 
     return 3;
   }
 
   public static int send_inn_inn_modifycancel(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     boolean flag1 = true;
 
     gpPack.setPage_id(1441);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle(" ");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     boolean flag = LockLogic.isLock(ses.getRoleid());
     boolean blackflag = LockLogic.isPay(ses.getRoleid());
     if (!flag)
       return 2;
     if (!blackflag) {
       return 3;
     }
     LockLogic.cancelmondify(ses.getRoleid());
 
     return 4;
   }
 
   public static int send_inn_arming_lock(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int lockid = req.getP1();
     int msg = req.getP2();
     int pageid = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(1190);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("装备锁");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1421);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     ArrayList list = ArmingLogic.getUserArmingListALL(ses.getRoleid());
     ArrayList l = LockLogic.getArming(ses.getRoleid());
 
     int N = 0;
     if (list.size() % 80 > 0)
     {
       N = list.size() / 80;
       N++;
     } else {
       N = list.size() / 80;
     }
 
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(1419);
       gpibean.setP1(lockid);
       gpibean.setP2(msg);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 80;
     int start = pAGE_COUNT * pageid;
     if (msg == 1) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "密码错误");
     } else if (msg == 2) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "解锁成功");
     }
     if (lockid != 0) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您的装备已经上锁，需解锁以后才可执行此操作");
     }
     if (list.size() > 0)
     {
       int i = start;
       do {
         Arming_Bean bean = (Arming_Bean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setAct_id(1062);
         gpibean.setP3(bean.getId());
         gpibean.setP4(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(" + bean.getLevel() + "级)");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("     ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         int aid = bean.getId();
 
         if (LockLogic.isExist(aid, l))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("解锁");
           gpibean.setAct_id(1442);
           gpibean.setP1(aid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("上锁");
           gpibean.setAct_id(1443);
           gpibean.setP1(aid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "你没有装备可以上锁");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_stone_lock(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int lockid = req.getP1();
     int msg = req.getP2();
     int pageid = req.getP5();
     boolean flag = true;
 
     gpPack.setPage_id(1189);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("宝石锁");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1421);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     ArrayList list = ArmingLogic.getUserStoneList(ses
       .getRoleid());
     ArrayList l = LockLogic.getStone(ses.getRoleid());
 
     int N = 0;
     if (list.size() % 100 > 0) {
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
       gpibean.setType(57);
       gpibean.setContent("更多");
       gpibean.setAct_id(1189);
       gpibean.setP1(lockid);
       gpibean.setP2(msg);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 100;
     int start = pAGE_COUNT * pageid;
     if (msg == 1) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "密码错误");
     } else if (msg == 2) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "解锁成功");
       req.setP1(0);
       req.setP2(0);
       req.setP5(0);
       send_inn_stone_lock(req, rps, ses);
     }
     if (lockid != 0) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您的宝石已经上锁，需解锁以后才可执行此操作");
     }
     if (list.size() > 0) {
       int i = start;
       do { StoneBean bean = (StoneBean)list.get(i);
         String tmpS = bean.getK_Val();
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getLevel() + "级" + bean.getName() + 
           "(" + StoneBean.XG_TYPE_NAME[bean.getK_type()] + tmpS + 
           ")");
         gpibean.setAct_id(1064);
         gpibean.setP1(bean.getId());
         gpibean.setP2(4);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("     ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         int bid = bean.getId();
 
         if (LockLogic.isExist(bid, l))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("解锁");
           gpibean.setAct_id(1442);
           gpibean.setP3(bid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("上锁");
           gpibean.setAct_id(1443);
           gpibean.setP3(bid);
           gpibean.setP5(3);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "你没有宝石可以上锁");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_cortege_lock(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int lockid = req.getP1();
     int msg = req.getP2();
     int arming_lock = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(1191);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("仙宠锁");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1421);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     ArrayList list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
     ArrayList l = LockLogic.getCortegeList(ses.getRoleid());
     if (msg == 1) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "密码错误");
     } else if (msg == 2) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "解锁成功");
     }
     if (lockid != 0) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您的仙宠已经上锁，需解锁以后才可执行此操作");
     }
     if (arming_lock != 0)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您的仙宠带有已上锁的装备,请解锁或卸下该装备再执行此操作");
     }
     if (list.size() > 0)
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
         gpibean.setAct_id(1191);
         gpibean.setP1(lockid);
         gpibean.setP2(msg);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int pAGE_COUNT = 80;
       int start = pAGE_COUNT * pageid;
 
       int i = start;
       do { CortegeBean bean = (CortegeBean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent("(" + bean.getLvl() + "级)" + bean.getName());
         gpibean.setAct_id(1009);
         gpibean.setP1(bean.getId());
         gpibean.setP4(9);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("     ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
         int cid = bean.getId();
 
         if (LockLogic.isExist(cid, l))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("解锁");
           gpibean.setAct_id(1442);
           gpibean.setP2(cid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("上锁");
           gpibean.setAct_id(1443);
           gpibean.setP2(cid);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "你没有仙宠随行");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_inn_undo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int aid = req.getP1();
     int cid = req.getP2();
     int bid = req.getP3();
     boolean flag = true;
 
     gpPack.setPage_id(1442);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("解锁");
 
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
     gpibean.setContent("解锁后将不再受到锁定保护,请您注意物品安全.请在下面输入物品锁密码");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("密码:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("");
     gpibean.setP1(15);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("确定");
     gpibean.setAct_id(1444);
     gpibean.setP1(aid);
     gpibean.setP2(cid);
     gpibean.setP3(bid);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if ((aid == 0) && (cid != 0) && (bid == 0)) {
       gpPack.setRtn_act_id(1421);
 
       gpPack.setRtn_p4(1);
     } else if ((aid != 0) && (cid == 0) && (bid == 0)) {
       gpPack.setRtn_act_id(1421);
 
       gpPack.setRtn_p4(2);
     } else if ((aid == 0) && (cid == 0) && (bid != 0)) {
       gpPack.setRtn_act_id(1421);
 
       gpPack.setRtn_p4(3);
     } else {
       gpPack.setRtn_act_id(1421);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_inn_encrypt(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int aid = req.getP1();
     int cid = req.getP2();
     int bid = req.getP3();
 
     int locktype = req.getP5();
 
     boolean flag = true;
 
     gpPack.setPage_id(1443);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("上锁");
 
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
     if (locktype == 1)
       gpibean.setContent("上锁需支付5金砖,上锁以后仙宠处于受保护状态，不可进行邮寄、解雇、培养、学技、重修、没收宝物等操作.");
     else if (locktype == 2)
       gpibean.setContent("上锁需支付5金砖,上锁以后装备处于受保护状态,不可邮寄和丢弃装备,不可进行宝石操作.");
     else if (locktype == 3)
       gpibean.setContent("上锁需支付5金砖,上锁以后宝石处于受保护状态，不可进行邮寄、丢弃、回收、合成等操作.");
     else {
       gpibean.setContent("上锁需支付5金砖.");
     }
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     int balance = TempLogic.getUserGold(ses.getRoleid());
     if (balance >= 5) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定");
       gpibean.setAct_id(1445);
       gpibean.setP1(aid);
       gpibean.setP2(cid);
       gpibean.setP3(bid);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您的账户余额不足5金砖");
     }
 
     if ((aid == 0) && (cid != 0) && (bid == 0)) {
       gpPack.setRtn_act_id(1421);
 
       gpPack.setRtn_p4(1);
     } else if ((aid != 0) && (cid == 0) && (bid == 0)) {
       gpPack.setRtn_act_id(1421);
 
       gpPack.setRtn_p4(2);
     } else if ((aid == 0) && (cid == 0) && (bid != 0)) {
       gpPack.setRtn_act_id(1421);
 
       gpPack.setRtn_p4(3);
     } else {
       gpPack.setRtn_act_id(1421);
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_inn_undohandle(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int aid = req.getP1();
     int bid = req.getP3();
     int cid = req.getP2();
 
     int msg = 0;
     String password = "";
     if ((!req.getP_str1().equals(null)) && (!req.getP_str1().equals(""))) {
       password = req.getP_str1();
     }
     boolean flag1 = true;
 
     gpPack.setPage_id(1444);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     boolean flag = LockLogic.isLock(ses.getRoleid());
     boolean blackflag = LockLogic.isPay(ses.getRoleid());
     boolean whiteflag = SanGuoUtil.isNumericWord(password);
     if (!flag)
     {
       req.setP1(0);
       req.setP2(0);
       req.setP3(0);
       req.setP_str1("");
       return 2;
     }
     if (!blackflag)
     {
       req.setP1(0);
       req.setP2(0);
       req.setP3(0);
       req.setP_str1("");
       return 3;
     }if (whiteflag) {
       msg = LockLogic.unchain(ses.getRoleid(), aid, cid, bid, password);
       if ((aid == 0) && (cid != 0) && (bid == 0))
       {
         req.setP1(0);
         req.setP2(msg);
         req.setP3(0);
         req.setP_str1("");
         req.setP4(1);
         return 4;
       }if ((aid != 0) && (cid == 0) && (bid == 0))
       {
         req.setP1(0);
         req.setP2(msg);
         req.setP3(0);
         req.setP_str1("");
         req.setP4(2);
         return 5;
       }if ((aid == 0) && (cid == 0) && (bid != 0))
       {
         req.setP1(0);
         req.setP2(msg);
         req.setP3(0);
         req.setP_str1("");
         req.setP4(3);
         return 7;
       }
 
       req.setP1(0);
       req.setP2(0);
       req.setP3(0);
       req.setP_str1("");
       return 6;
     }
 
     req.setP1(0);
     req.setP2(0);
     req.setP3(0);
     req.setP_str1("");
     return 2;
   }
 
   public static int send_inn_inn_encrypthandle(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int aid = req.getP1();
     int cid = req.getP2();
     int bid = req.getP3();
 
     boolean flag1 = true;
 
     gpPack.setPage_id(1445);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     boolean flag = LockLogic.isLock(ses.getRoleid());
     boolean blackflag = LockLogic.isPay(ses.getRoleid());
     int balance = TempLogic.getUserGold(ses.getRoleid());
     if (!flag)
     {
       req.setP1(0);
       req.setP2(0);
       req.setP3(0);
       return 2;
     }if (!blackflag)
     {
       req.setP1(0);
       req.setP2(0);
       req.setP3(0);
       return 3;
     }if (balance >= 5) {
       LockLogic.settingLock(ses.getRoleid(), aid, cid, bid);
       if ((aid == 0) && (cid != 0) && (bid == 0))
       {
         req.setP1(0);
         req.setP2(0);
         req.setP3(0);
         req.setP4(1);
         return 4;
       }if ((aid != 0) && (cid == 0) && (bid == 0))
       {
         req.setP1(0);
         req.setP2(0);
         req.setP3(0);
         req.setP4(2);
         return 5;
       }if ((aid == 0) && (cid == 0) && (bid != 0))
       {
         req.setP1(0);
         req.setP2(0);
         req.setP3(0);
         req.setP4(3);
         return 7;
       }
       req.setP1(0);
       req.setP2(0);
       req.setP3(0);
       return 6;
     }
 
     if (flag1) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   static boolean hasFirstBindPhone(long skyId)
   {
     int rtn = InnDAO.getPlayerBPhoneCount(skyId);
     if (rtn == 0) {
       return false;
     }
     return true;
   }
 
   public static int send_inn_already_binging_phone(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int act1 = req.getP1();
     String str1 = req.getP_str1();
     boolean flag = true;
 
     gpPack.setPage_id(14452);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("绑定手机号");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1414);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     BindPhoneRole bean = InnLogic.getBingingPhoneInfo(req.getAccount_id());
     if ((bean == null) || (act1 == 1)) {
       RequestProcess.sendMsgBox(rps, "您未绑定手机号,请先绑定");
       req.setP1(0);
       return 1;
     }
     if (act1 == 3) {
       if ((str1 != null) && (str1.length() > 0)) {
         Role passbean = LockLogic.getVerifyPassword(ses.getRoleid());
         if ((passbean != null) && (passbean.getPassword_verify().equals(str1))) {
           if (System.currentTimeMillis() - bean.getCreation_date() > 3600000L) {
             req.setP1(0);
             req.setP2(2);
             req.setP3(1);
             inputPhoneValidation(req, rps, ses);
             return 1;
           }
           RequestProcess.sendMsgBox(rps, "绑定手机号码一小时之内不能解绑");
           return 1;
         }
 
         RequestProcess.sendMsgBox(rps, "密码保护答案错误");
         return 1;
       }
 
       flag = false;
       RequestProcess.sendMsgBox(rps, "请输入密码保护答案");
       return 1;
     }
 
     if (bean != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
 
       gpibean.setContent("已绑定手机号:" + bean.getPhone().substring(0, 3) + "******" + bean.getPhone().substring(9));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (act1 == 2) {
       Role passbean = LockLogic.getVerifyPassword(ses.getRoleid());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("解除绑定后你将无法再使用手机号码找回物品锁密码功能");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("密码保护问题");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(passbean.getPassword_verify_title());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入密码保护问题答案");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(50);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("确认解除绑定");
       gpibean.setAct_id(14452);
       gpibean.setP1(3);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       int act_id = 0;
       if (bean == null)
         act_id = 14452;
       else {
         act_id = 14453;
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("找回密码保护答案");
       gpibean.setAct_id(act_id);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("解除手机绑定");
       gpibean.setAct_id(14452);
       gpibean.setP1(2);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int inputPhoneValidation(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int act = req.getP1();
     int act2 = req.getP2();
     int act3 = req.getP3();
     String va_str1 = req.getP_str1();
     boolean flag = true;
 
     gpPack.setPage_id(14454);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("绑定手机号");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1414);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (act == 1) {
       if ((va_str1 != null) && (!va_str1.equals(""))) {
         BindPhoneRole bean = InnLogic.getBingingPhoneInfo(req.getAccount_id());
         int state = bean.getState();
         String phone = bean.getPhone();
 
         if (SanGuoUtil.lockTime.containsKey(phone)) {
           long time = ((Long)SanGuoUtil.lockTime.get(phone)).longValue();
           if (System.currentTimeMillis() < time) {
             RequestProcess.sendMsgBox(rps, "错误次数过多，请在" + ((time - System.currentTimeMillis()) / 60000L + 1L) + "分钟后进行尝试");
             return 0;
           }
           SanGuoUtil.lockTime.remove(phone);
         }
 
         if (InnLogic.toCompareValidation(bean, req.getAccount_id(), va_str1)) {
           if (state == 1) {
             flag = false;
 
             InnLogic.updatephonelog(req.getAccount_id(), phone, 2);
 
             ArrayList rolelist = RoleLogic.getUserAllRole(ses.getUserId());
             Boolean br = Boolean.valueOf(false);
             int i = 0;
             for (UserRole role : rolelist) {
               if (GoodsDAO.isFirstBangding(role.getId())) {
                 i++;
               }
             }
             if (i > 0) {
               br = Boolean.valueOf(true);
             }
 
             if ((PayDAO.exitPresentBySkyID((int)req.getAccount_id(), 11)) || (br.booleanValue())) {
               RequestProcess.sendMsgBox(rps, "恭喜您绑定手机成功");
             } else {
               PayDAO.insertPresentLogsBySkyID((int)req.getAccount_id(), "", 11);
               TempLogic.userAddMoney(ses.getRoleid(), 50000, 110, 0, 0);
               ChatLogic.addSystemMessage(ses.getRoleid(), "首次绑定手机成功，恭喜您获得5万两银子奖励!");
               RequestProcess.sendMsgBox(rps, "恭喜您绑定手机成功,获得5万两银子奖励");
             }
 
             return 2;
           }if (state == 2) {
             if (InnLogic.deleteRolePhoneBinging(req.getAccount_id())) {
               if (FunctionSettingLogic.getHDStateFromMaster(129)) {
                 PhoneLogonDAO.deletePhoneLogoninfo(phone);
               }
               RequestProcess.sendMsgBox(rps, "解除绑定成功");
               return 3;
             }
             RequestProcess.sendMsgBox(rps, "解除绑定失败");
             return 1;
           }
           if (state == 3) {
             flag = false;
 
             InnLogic.updatephonelog(req.getAccount_id(), phone, 1);
             RequestProcess.sendMsgBox(rps, "手机号绑定成功");
             return 2;
           }if (state == 4) {
             flag = false;
             RequestProcess.sendMsgBox_Sel_Type3(rps, "您确定需要支付200金砖获取密码保护答案吗？", "确认", 14454, 7, 0, 0, 0, 0, "取消", 1421, 0, 0, 0, 0, 0);
             return 1;
           }
         }
         else {
           if (SanGuoUtil.errCount.containsKey(phone)) {
             int count = ((Integer)SanGuoUtil.errCount.get(phone)).intValue();
             if (count < 2) {
               SanGuoUtil.errCount.put(phone, Integer.valueOf(count + 1));
             } else {
               SanGuoUtil.errCount.remove(phone);
               SanGuoUtil.lockTime.put(phone, Long.valueOf(System.currentTimeMillis() + 600000L));
             }
           } else {
             SanGuoUtil.errCount.put(phone, Integer.valueOf(1));
           }
 
           RequestProcess.sendMsgBox(rps, "验证码错误，请重新输入");
           return 1;
         }
       } else {
         RequestProcess.sendMsgBox(rps, "验证码不能为空");
         return 1;
       }
     } else if (act == 2)
     {
       BindPhoneRole bean = InnLogic.getBingingPhoneInfo(req.getAccount_id());
       if (bean != null) {
         String message = "您好！您的验证码是" + bean.getValidation() + "，请到游戏里输入验证码";
         int rtn = InnLogic.insertSendSms(message, bean.getPhone());
         if (rtn == 1) {
           bingingphone.put(Long.valueOf(req.getAccount_id()), System.currentTimeMillis());
           RequestProcess.sendMsgBox(rps, "发送成功");
           return 3;
         }if (rtn == -99) {
           RequestProcess.sendMsgBox(rps, "超过每日发送上限");
           return 3;
         }
       }
     } else if (act == 3) {
       BindPhoneRole bean = InnLogic.getBingingPhoneInfo(req.getAccount_id());
       if ((bean != null) && ((bean.getState() == 1) || (bean.getState() == 3)) && 
         (InnLogic.deleteRolePhoneBinging(req.getAccount_id()))) {
         flag = false;
         return 3;
       }
     } else {
       if (act == 4) {
         BindPhoneRole bean = InnLogic.getBingingPhoneInfo(req.getAccount_id());
         String phone = bean.getPhone();
         if (InnLogic.sendValidationMes(req.getAccount_id(), jcbdValidation, phone, "")) {
           bingingphone.put(Long.valueOf(req.getAccount_id()), System.currentTimeMillis());
           flag = false;
           req.setP2(3);
           RequestProcess.sendMsgBox(rps, "发送成功,请等待...");
           return 4;
         }
         req.setP2(2);
         RequestProcess.sendMsgBox(rps, "对不起,获取验证码失败,请重新获取");
         return 1;
       }
       if (act == 5) {
         if (InnLogic.updatePhoneBDState(req.getAccount_id(), "", 0)) {
           flag = false;
           RequestProcess.sendMsgBox(rps, "取消成功");
           return 2;
         }
       } else { if (act == 6) {
           flag = false;
           req.setP2(0);
           RequestProcess.sendMsgBox(rps, "切莫着急,请先休息一会儿再点击");
           return 3;
         }if (act == 7) {
           if (TempLogic.getUserGold(ses.getRoleid()) < 200) {
             flag = false;
             RequestProcess.sendMsgBox(rps, "对不起,您的余额不足200金砖");
             req.setP1(0);
             return 1;
           }
           Role role = LockDAO.getRolePasswordDAO(ses.getRoleid());
           if (role != null) {
             BindPhoneRole bean = InnLogic.getBingingPhoneInfo(req.getAccount_id());
             String password = role.getPassword_verify();
             String phone = bean.getPhone();
             int rtn = TempLogic.userAddGold(ses.getRoleid(), -200, 131, 0, 0);
             if (rtn == 1) {
               ChatLogic.addSystemMessage(ses.getRoleid(), "您支付了200金砖获取密保答案");
               if (InnLogic.sendValidationMes(req.getAccount_id(), noinValidation, phone, password)) {
                 flag = false;
                 RequestProcess.sendMsgBox(rps, "发送成功,10分钟之内您将会收到密码保护答案短信");
                 req.setP1(0);
                 return 2;
               }
               flag = false;
               RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
               req.setP1(0);
               return 1;
             }
 
             flag = false;
             RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
             req.setP1(0);
             return 1;
           }
 
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
           req.setP1(0);
           return 1;
         }
         if (act == 9) {
           flag = false;
           req.setP2(2);
           RequestProcess.sendMsgBox(rps, "切莫着急,请先休息一会儿再点击");
           return 4;
         } } 
     }
     if (act3 != 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请在下面输入您的手机收到的短信验证码");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("");
       gpibean.setP1(4);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("确定");
       gpibean.setAct_id(14454);
       gpibean.setP1(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (act2 == 2) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("如果您想解除手机绑定,请点击'获取验证码'按钮");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (bingingphone.containsKey(Long.valueOf(req.getAccount_id()))) {
         long coolingtime = Long.parseLong((String)bingingphone.get(Long.valueOf(req.getAccount_id())));
         if (System.currentTimeMillis() - coolingtime < 600000L) {
           long a = 600L - (System.currentTimeMillis() - coolingtime) / 1000L;
           long min = a / 60L;
           long s = a - min * 60L;
           String str = min + ":" + (s >= 10L ? Long.valueOf(s) : new StringBuilder("0").append(s).toString());
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("获取验证码");
           gpibean.setAct_id(14454);
           gpibean.setP1(9);
           gpibean.setP3(1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("冷却时间:" + str);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         } else {
           bingingphone.remove(Long.valueOf(req.getAccount_id()));
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("获取验证码");
           gpibean.setAct_id(14454);
           gpibean.setP1(4);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("获取验证码");
         gpibean.setAct_id(14454);
         gpibean.setP1(4);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("如果您不想解除手机绑定,请点击'取消解除绑定'按钮");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("取消解除绑定");
       gpibean.setAct_id(14454);
       gpibean.setP1(5);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (act2 == 3) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("如果您不想解除手机绑定,请点击'取消解除绑定'按钮");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("取消解除绑定");
       gpibean.setAct_id(14454);
       gpibean.setP1(5);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (act2 == 4) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("如果您重新发送之后还未收到验证码,请点击'取消本次获取密保答案'按钮");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("取消本次获取密保答案");
       gpibean.setAct_id(14454);
       gpibean.setP1(5);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("如果您的手机号码不小心输入错误,可以点击下面的'重新绑定'按钮,绑定新的手机号码");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("重新绑定");
       gpibean.setAct_id(14454);
       gpibean.setP1(3);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (act2 != 2) {
       if (bingingphone.containsKey(Long.valueOf(req.getAccount_id()))) {
         long coolingtime = Long.parseLong((String)bingingphone.get(Long.valueOf(req.getAccount_id())));
         if (System.currentTimeMillis() - coolingtime < 600000L) {
           long a = 600L - (System.currentTimeMillis() - coolingtime) / 1000L;
           long min = a / 60L;
           long s = a - min * 60L;
           String str = min + ":" + (s >= 10L ? Long.valueOf(s) : new StringBuilder("0").append(s).toString());
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("如果您的手机在10分钟之后还没有收到验证码,请点击'重新发送'按钮获取验证码");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("重新发送");
           gpibean.setAct_id(14454);
           gpibean.setP1(6);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("冷却时间:" + str);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
         else {
           bingingphone.remove(Integer.valueOf(ses.getRoleid()));
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("如果您的手机在10分钟之后还没有收到验证码,请点击'重新发送'按钮获取验证码");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("重新发送");
           gpibean.setAct_id(14454);
           gpibean.setP1(2);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("如果您的手机在10分钟之后还没有收到验证码,请点击'重新发送'按钮获取验证码");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("重新发送");
         gpibean.setAct_id(14454);
         gpibean.setP1(2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_settings(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(1414);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("功能设置");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((SanGuoUtil.getAppname() != null) && (SanGuoUtil.getAppname().equals("HYTC")) && 
       (req.getCid() >= 100) && (req.getCid() < 1000) && (Integer.valueOf(req.getCln_ver()).intValue() >= 127)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("周围玩家坐骑显示:" + (User.getUserManagerCache(ses.getSid()).getUserRole().getShow_player_horse() == 1 ? "开" : "关"));
       gpibean.setAct_id(3063);
       gpibean.setP2(User.getUserManagerCache(ses.getSid()).getUserRole().getShow_player_horse() == 1 ? 0 : 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("管理角色");
     gpibean.setAct_id(1470);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     boolean flag = LockLogic.isLock(ses.getRoleid());
 
     if (flag) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("使用物品锁");
       gpibean.setAct_id(1421);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("设置物品锁");
       gpibean.setAct_id(1422);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     boolean has_verify = LockLogic.hasVerifyPassword(ses.getRoleid());
     if (flag)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("修改密码");
       gpibean.setAct_id(14491);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (has_verify) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("修改密码保护");
         gpibean.setP5(2);
         gpibean.setAct_id(1449);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("设置密码保护");
         gpibean.setP5(3);
         gpibean.setAct_id(1449);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("信息过滤");
     gpibean.setAct_id(14493);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("频道过滤");
     gpibean.setAct_id(14495);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("防骚扰设置");
     gpibean.setAct_id(14494);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (SanGuoUtil.bingingPhone) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("绑定手机号");
       gpibean.setAct_id(14451);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       BindPhoneRole bean = InnLogic.getBingingPhoneInfo(req.getSg_userid());
       if ((bean != null) && 
         (bean.getState() == noinValidation) && (FunctionSettingLogic.getHDStateFromMaster(129))) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("设置登录密码");
         gpibean.setAct_id(14456);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if ((SanGuoUtil.getMerId() == 7) && (FunctionSettingLogic.getHDStateFromMaster(136))) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("实名身份认证");
       gpibean.setAct_id(6612);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_inn_verify_password_set(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int act = req.getP5();
     int p4 = req.getP4();
     String password_req = req.getP_str1();
     if ((password_req != null) && (!password_req.equals("")) && 
       (!password_req.equals(null))) {
       ses.setAttribute("password", password_req);
     }
     int type = req.getP3();
 
     gpPack.setPage_id(1449);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("物品锁");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1414);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if ((act == 1) && (p4 != 2)) {
       String password = String.valueOf(ses.getAttribute("password"));
       if ((password == null) || ("".equals(password)) || 
         ("null".equals(password))) {
         RequestProcess.sendMsgBox(rps, "设置密码出现异常,为了您的物品财产安全,请您重新输入.");
         return 1;
       }
 
     }
 
     Role bean = LockLogic.getVerifyPassword(ses.getRoleid());
 
     if (((act == 1) && (((bean.getPassword_verify().equals("")) && (bean.getPassword().equals(password_req))) || ((!bean.getPassword_verify().equals("")) && (bean.getPassword_verify().equals(password_req))))) || ((p4 != 2) && (password_req != null) && (!password_req.equals("")) && (!password_req.equals(null))))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入密码保护的问题与答案,以后修改密码需要使用此答案，请妥善保管不要告知他人.");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入密码保护问题");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(50);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入密码保护问题答案(6-12字内)");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(50);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("确定设置");
       gpibean.setAct_id(14490);
       gpibean.setP2(p4);
       gpibean.setP3(type);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (act == 2) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("密码保护问题");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(bean.getPassword_verify_title());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入密码保护问题答案");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(50);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("确定修改");
       gpibean.setP5(1);
       gpibean.setP4(2);
       gpibean.setP3(1);
       gpibean.setAct_id(1449);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else if (act == 3) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入您的物品锁密码");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("");
       gpibean.setP1(12);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("确定");
       gpibean.setP5(1);
       gpibean.setP4(2);
       gpibean.setP3(2);
       gpibean.setAct_id(1449);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else {
       RequestProcess.sendMsgBox(rps, "密码输入错误");
       return 1;
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_inn_verify_password_set_handle(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int p4 = req.getP2();
     int type = req.getP3();
 
     String password = "";
     if (p4 != 2) {
       password = ses.getAttribute("password");
       if ((password == null) || ("".equals(password)) || 
         ("null".equals(password))) {
         RequestProcess.sendMsgBox(rps, 
           "设置密码或密保时出现异常,为了您的物品财产安全,请您重新输入.");
         return 1;
       }
 
     }
 
     RequestProcess.sendMsgBox(rps, String.valueOf(p4));
     String password_verify_title = "";
     String password_verify = "";
     boolean flag = true;
     if ((!req.getP_str1().equals(null)) && (!req.getP_str1().trim().equals("")) && 
       (!req.getP_str2().equals(null)) && 
       (!req.getP_str2().trim()
       .equals("")) && 
       (req.getP_str2().trim().length() > 5) && 
       (req.getP_str2().trim().length() < 13)) {
       password_verify_title = req.getP_str1().trim();
       password_verify = req.getP_str2().trim();
     } else {
       flag = false;
     }
     Role bean = LockLogic.getVerifyPassword(ses.getRoleid());
     if (bean == null) {
       RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试.");
       return 1;
     }
 
     if ((p4 == 1) && 
       (LockLogic.isLock(ses.getRoleid()))) {
       RequestProcess.sendMsgBox(rps, "由于您异常操作,已被加入黑名单.");
       return 1;
     }
 
     if (type == 1) {
       password = ses.getAttribute("password");
       if ((password == null) || (!password.equals(bean.getPassword_verify()))) {
         RequestProcess.sendMsgBox(rps, "由于您异常操作,已被加入黑名单.");
         return 1;
       }
     }
     else if (p4 != 1) {
       password = ses.getAttribute("password");
       if ((password == null) || (!password.equals(bean.getPassword()))) {
         RequestProcess.sendMsgBox(rps, "由于您异常操作,已被加入黑名单.");
         return 1;
       }
       if ((bean != null) && (!bean.getPassword_verify().equals("")) && (!bean.getPassword_verify_title().equals(""))) {
         RequestProcess.sendMsgBox(rps, "由于您异常操作,已被加入黑名单.");
         return 1;
       }
 
     }
 
     if ((flag) && 
       (LockLogic.updateVerifyPassword(ses.getRoleid(), 
       password_verify_title, password_verify))) {
       if (p4 == 1) {
         LockLogic.settingPassword(password, ses.getRoleid());
       }
       RequestProcess.sendMsgBox(rps, "设置成功，请牢记您的密码及密保，不要透露给别人!");
       req.setP1(0);
       send_inn_settings(req, rps, ses);
       return 1;
     }if ((req.getP_str2().trim().length() <= 5) || (req.getP_str2().trim().length() > 12))
       RequestProcess.sendMsgBox(rps, "密码保护问题的答案应该在6-12位之间,请你重新输入");
     else {
       RequestProcess.sendMsgBox(rps, "密码保护修改失败");
     }
     return 1;
   }
 
   public static int send_inn_change_password(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(14491);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("物品锁");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1414);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Role bean = LockLogic.getVerifyPassword(ses.getRoleid());
 
     if (bean.getPassword_verify().equals("")) {
       RequestProcess.sendMsgBox(rps, "请先设置密码保护");
       return 1;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("密码保护问题");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent(bean.getPassword_verify_title());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请输入密码保护问题答案");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
     gpibean.setContent("");
     gpibean.setP1(50);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请输入新密码(6-12位)");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("");
     gpibean.setP1(50);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("确定修改");
     gpibean.setP5(1);
     gpibean.setAct_id(14492);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent(" ");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("贵重物品上锁后，即使您的帐号码不小心被别人知道了，在您找回帐号密码前，贵重的装备和仙宠也会安全的留在您的帐号上");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("汉风官网：17hf.cn");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_inn_change_password_handle(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     String password_verify = req.getP_str1();
     String password = req.getP_str2().trim();
     if (!SanGuoUtil.isNumericWord(password)) {
       RequestProcess.sendMsgBox(rps, "密码修改失败!此处无法设置中文,请输入字母或数字或者字母和数字组合。");
       return 1;
     }
     Role bean = LockLogic.getVerifyPassword(ses.getRoleid());
     if ((bean.getPassword_verify().equals(password_verify)) && (password.length() > 5) && (password.length() < 13)) {
       LockLogic.settingPasswordLogs(bean.getPassword(), ses.getRoleid());
       LockLogic.settingPassword(password, ses.getRoleid());
       RequestProcess.sendMsgBox(rps, "恭喜您密码修改成功!");
       send_inn_settings(req, rps, ses);
       return 1;
     }if ((req.getP_str2().trim().length() <= 5) || (req.getP_str2().trim().length() > 12)) {
       RequestProcess.sendMsgBox(rps, "密码应该在6-12位之间，请你重新输入");
       return 1;
     }
     RequestProcess.sendMsgBox(rps, "密码修改失败!");
     return 1;
   }
 
   public static int send_inn_manager_role(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1470);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("角色管理");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1414);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     ArrayList rolelist = RoleLogic.getUserAllRole(ses.getUserId());
     int i = 0;
     for (UserRole bean : rolelist) {
       if (!RoleLogic.isDelete(bean.getId())) {
         i++;
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent(bean.getName() + "(" + bean.getLvl() + "级" + 
           com.game.xiyou.Constant.roleyname[bean.getBaseRoletype()] + ")");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("升");
         gpibean.setP1(bean.getId());
         gpibean.setIs_NewLine(1);
         gpibean.setAct_id(1471);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setP1(bean.getId());
         gpibean.setContent("降");
         gpibean.setAct_id(1472);
         gpPack.list.add(gpibean);
 
         if ((bean.getLvl() < 30) && (ses.getRoleid() != bean.getId())) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setP1(bean.getId());
           gpibean.setContent("删");
           gpibean.setAct_id(1473);
           gpPack.list.add(gpibean);
         }
         if (i == 3) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(99);
           gpibean.setContent("");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
     }
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_inn_manager_role_UP(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int roleid = req.getP1();
     ArrayList list = RoleLogic.getUserAllRole(ses.getUserId());
     int preRoleid = 0; int preRolePos = 0;
     for (UserRole bean : list) {
       if (!RoleLogic.isDelete(bean.getId())) {
         if (roleid == bean.getId()) {
           RoleDAO.updateRolePos(roleid, preRolePos);
           RoleDAO.updateRolePos(preRoleid, bean.getPos() == preRolePos ? bean.getPos() + 1 : bean.getPos());
           break;
         }
         preRoleid = bean.getId();
         preRolePos = bean.getPos();
       }
     }
 
     return send_inn_manager_role(req, rps, ses);
   }
 
   public static int send_inn_manager_role_DOWN(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int roleid = req.getP1();
     ArrayList list = RoleLogic.getUserAllRole(ses.getUserId());
     int nextRoleid = 0; int nextRolePos = 0;
     for (int i = list.size() - 1; i >= 0; i--) {
       UserRole bean = (UserRole)list.get(i);
       if (!RoleLogic.isDelete(bean.getId())) {
         if (roleid == bean.getId()) {
           RoleDAO.updateRolePos(roleid, nextRolePos == bean.getPos() ? nextRolePos + 1 : nextRolePos);
           RoleDAO.updateRolePos(nextRoleid, bean.getPos());
           break;
         }
         nextRoleid = bean.getId();
         nextRolePos = bean.getPos();
       }
     }
     return send_inn_manager_role(req, rps, ses);
   }
 
   public static int send_inn_tmp_unlock(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int from_page_id = req.getP5();
     int return_page_id = req.getP4();
     int good_type = req.getP3();
     int good_id = req.getP2();
 
     String pass = req.getP_str1();
 
     if ((!LockLogic.isLock(ses.getRoleid())) || (!LockLogic.isLock(ses.getRoleid(), good_id, good_type)) || (
       (!req.getP_str1().equals("")) && (LockLogic.equalPasswd(ses.getRoleid(), pass))))
     {
       ses.setAttribute("checked_tmp_lock", Integer.valueOf(good_id));
       req.setP1(Integer.parseInt(ses.getAttribute("tmp_unlock_p1").toString()));
       req.setP2(Integer.parseInt(ses.getAttribute("tmp_unlock_p2").toString()));
       req.setP3(Integer.parseInt(ses.getAttribute("tmp_unlock_p3").toString()));
       req.setP4(Integer.parseInt(ses.getAttribute("tmp_unlock_p4").toString()));
       req.setP5(Integer.parseInt(ses.getAttribute("tmp_unlock_p5").toString()));
 
       ses.removeAttribute("tmp_unlock_p1");
       ses.removeAttribute("tmp_unlock_p2");
       ses.removeAttribute("tmp_unlock_p3");
       ses.removeAttribute("tmp_unlock_p4");
       ses.removeAttribute("tmp_unlock_p5");
 
       ses.removeAttribute("tmp_unlock_rtn1");
       ses.removeAttribute("tmp_unlock_rtn2");
       ses.removeAttribute("tmp_unlock_rtn3");
       ses.removeAttribute("tmp_unlock_rtn4");
       ses.removeAttribute("tmp_unlock_rtn5");
 
       switch (from_page_id) {
       case 1135:
         RequestAdjutant.send_cortege_confiscate(req, rps, ses);
         break;
       case 1400:
         RequestSkillSchool.send_skillschool_select_cortege(req, rps, ses);
         break;
       case 4483:
         RequestAdjutant.send_arming_info(req, rps, ses);
       case 1397:
         RequestSkillSchool.send_skillschool_skill_cortege_upgrade(req, rps, ses);
       }
 
       return 1;
     }if ((!req.getP_str1().equals("")) && (!LockLogic.equalPasswd(ses.getRoleid(), pass))) {
       RequestProcess.sendMsgBox(rps, "物品锁密码输入错误!");
     }
 
     gpPack.setPage_id(14420);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("密码锁验证");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(return_page_id);
 
     gpPack.setRtn_p1(Integer.parseInt(ses.getAttribute("tmp_unlock_rtn1").toString()));
     gpPack.setRtn_p2(Integer.parseInt(ses.getAttribute("tmp_unlock_rtn2").toString()));
     gpPack.setRtn_p3(Integer.parseInt(ses.getAttribute("tmp_unlock_rtn3").toString()));
     gpPack.setRtn_p4(Integer.parseInt(ses.getAttribute("tmp_unlock_rtn4").toString()));
     gpPack.setRtn_p5(Integer.parseInt(ses.getAttribute("tmp_unlock_rtn5").toString()));
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("您需要输入物品锁密码以进行此操作");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请输入密码:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("");
     gpibean.setP1(15);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("验证");
     gpibean.setP5(from_page_id);
     gpibean.setP4(return_page_id);
     gpibean.setP3(good_type);
     gpibean.setP2(good_id);
     gpibean.setAct_id(14420);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_inn_binging_phone(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int act = req.getP1();
     String str1 = req.getP_str1();
     String phone = req.getP_str2();
     boolean flag = true;
 
     gpPack.setPage_id(14451);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1414);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int lvl = User.getLvl(ses.getSid());
     if ((lvl < 40) && (User.getTransformTimes(User.getRoleType(ses.getSid())) == 0)) {
       RequestProcess.sendMsgBox(rps, "到达40级才能进行绑定");
       return 4;
     }
 
     if (LockLogic.hasVerifyPassword(ses.getRoleid()))
     {
       BindPhoneRole phonebean = InnLogic.getBingingPhoneInfo(req.getAccount_id());
       if (phonebean != null) {
         if (phonebean.getState() == noinValidation) {
           send_inn_already_binging_phone(req, rps, ses);
           return 1;
         }if ((phonebean.getState() == scbdValidation) || (phonebean.getState() == bdsjValidation)) {
           req.setP1(0);
           req.setP2(1);
           inputPhoneValidation(req, rps, ses);
           return 1;
         }if (phonebean.getState() == jcbdValidation) {
           req.setP1(0);
           req.setP2(3);
           inputPhoneValidation(req, rps, ses);
           return 1;
         }if (phonebean.getState() == mmbhValidation) {
           req.setP1(0);
           req.setP2(4);
           inputPhoneValidation(req, rps, ses);
           return 1;
         }
       } else {
         Role bean = LockLogic.getVerifyPassword(ses.getRoleid());
         if (act == 1) {
           if (!bean.getPassword_verify().equals(str1)) {
             RequestProcess.sendMsgBox(rps, "密码保护答案错误");
             return 1;
           }
           if ((phone == null) || (phone.equals(""))) {
             RequestProcess.sendMsgBox(rps, "请输入手机号码");
             return 1;
           }
           if (phone.length() == 11) {
             if (InnLogic.isBdPhone(phone)) {
               RequestProcess.sendMsgBox(rps, "该手机号码已经被绑定");
               return 1;
             }
             if (!hasFirstBindPhone(req.getAccount_id())) {
               String validation = InnLogic.getValidation();
               String message = "您好！您的验证码是" + validation + "，请输入验证码完成手机绑定";
               int statelog = 0;
 
               if (!InnLogic.hasBingPhonelog(req.getAccount_id(), phone)) {
                 statelog = 1;
               }
               if (InnLogic.insertRolePhone(req.getAccount_id(), phone, validation, 1, statelog) == 1) {
                 int rtn = InnLogic.insertSendSms(message, phone);
                 if (rtn == 1) {
                   bingingphone.put(Long.valueOf(req.getAccount_id()), System.currentTimeMillis());
                   req.setP1(0);
                   inputPhoneValidation(req, rps, ses);
                   return 1;
                 }if (rtn == -99) {
                   RequestProcess.sendMsgBox(rps, "超过每日发送上限");
                   return 1;
                 }
                 RequestProcess.sendMsgBox(rps, "绑定手机号码失败");
                 return 1;
               }
 
               RequestProcess.sendMsgBox(rps, "绑定手机号码失败");
               return 1;
             }
 
             String validation = InnLogic.getValidation();
             String message = "您好！您的验证码是" + validation + "，请到游戏里输入验证码完成手机绑定";
             int statelog = 0;
 
             if (!InnLogic.hasBingPhonelog(req.getAccount_id(), phone)) {
               statelog = 1;
             }
             if (InnLogic.insertRolePhone(req.getAccount_id(), phone, validation, 3, statelog) == 1) {
               int rtn = InnLogic.insertSendSms(message, phone);
               if (rtn == 1) {
                 bingingphone.put(Long.valueOf(req.getAccount_id()), System.currentTimeMillis());
                 req.setP1(0);
                 inputPhoneValidation(req, rps, ses);
                 return 1;
               }if (rtn == -99) {
                 RequestProcess.sendMsgBox(rps, "超过每日发送上限");
                 return 1;
               }
               RequestProcess.sendMsgBox(rps, "绑定手机号码失败");
               return 1;
             }
 
             RequestProcess.sendMsgBox(rps, "绑定手机号码失败");
             return 1;
           }
 
           RequestProcess.sendMsgBox(rps, "不是11位的手机号码");
           return 1;
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("绑定手机号可以在忘记物品锁密码时通过短信的方式找回密码");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         if (bean != null)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("密码保护问题");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(bean.getPassword_verify_title());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("请输入密码保护问题答案");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(30);
           gpibean.setContent("");
           gpibean.setP1(50);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("请输入想绑定的手机号");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(35);
           gpibean.setContent("");
           gpibean.setP1(12);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("确定绑定");
           gpibean.setAct_id(14451);
           gpibean.setP1(1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("绑定手机号可以在忘记物品锁密码时通过短信的方式找回密码(第一次绑定还有50000两银子的奖励哦)");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("为了你的账号安全,请您在绑定手机号前,先设置密码保护");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_send_phone_message(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int act1 = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(14453);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("绑定手机号");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(14452);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (act1 == 2) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "不要着急,请休息一会再点击");
       req.setP1(0);
       return 2;
     }
     BindPhoneRole bean = InnLogic.getBingingPhoneInfo(req.getAccount_id());
     if (act1 == 1) {
       if (bean == null) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您未绑定手机号,请先绑定");
         req.setP1(0);
         return 1;
       }
       if (TempLogic.getUserGold(ses.getRoleid()) >= 200) {
         if (InnLogic.sendValidationMes(req.getAccount_id(), mmbhValidation, bean.getPhone(), "")) {
           bingingphone.put(Long.valueOf(req.getAccount_id()), System.currentTimeMillis());
           req.setP1(0);
           req.setP2(4);
           inputPhoneValidation(req, rps, ses);
           return 1;
         }
         flag = false;
         RequestProcess.sendMsgBox(rps, "对不起,发送失败.");
         req.setP1(0);
         return 1;
       }
 
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起,您的余额不足200金砖");
       req.setP1(0);
       return 1;
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("点击确认后系统将会给你所绑定的手机发送一条验证码,通过验证码你将可以获取密码保护答案");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("获取成功后,系统将会从您的账户余额中扣除200金砖作为本次服务的手续费.");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (bingingphone.containsKey(Long.valueOf(req.getAccount_id()))) {
       long coolingtime = Long.parseLong((String)bingingphone.get(Long.valueOf(req.getAccount_id())));
       if (System.currentTimeMillis() - coolingtime < 600000L) {
         long a = 600L - (System.currentTimeMillis() - coolingtime) / 1000L;
         long min = a / 60L;
         long s = a - min * 60L;
         String str = min + ":" + (s >= 10L ? Long.valueOf(s) : new StringBuilder("0").append(s).toString());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("确定");
         gpibean.setAct_id(14453);
         gpibean.setP1(2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("冷却时间:" + str);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else {
         bingingphone.remove(Long.valueOf(req.getAccount_id()));
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("确定");
         gpibean.setAct_id(14453);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("确定");
       gpibean.setAct_id(14453);
       gpibean.setP1(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("如果您未收到短信,请检查绑定手机号是否正确");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_manager_role_DELETE(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1473);
 
     gpPack.setPage_type(1);
     gpPack.setTitle("删除角色");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1470);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (!LockLogic.isLock(ses.getRoleid())) {
       RequestProcess.sendMsgBox(rps, "您还未设置物品锁，不能进行角色删除，请您先设置物品锁！");
       return 2;
     }if (ses.getUserRole().getLvl() < 30) {
       RequestProcess.sendMsgBox(rps, "您还未到达三十级，不能对其他角色进行删除操作，快去升级吧！");
       return 2;
     }
     UserRole usr = User.loadUserRole(req.getP1());
     if (usr != null) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("确定要删除[" + usr.getLvl() + "级" + 
         usr.getName() + "]角色吗？");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("请输入物品锁密码:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent("");
     gpibean.setP1(50);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("确定");
     gpibean.setAct_id(1475);
     gpibean.setP2(req.getP1());
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_inn_manager_role_DELETE_DO(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if ((LockLogic.isLock(ses.getRoleid())) && ((req.getP_str1() == null) || (!LockLogic.equalPasswd(ses.getRoleid(), req.getP_str1())))) {
       RequestProcess.sendMsgBox(rps, "物品锁密码输入错误");
       return 1;
     }
 
     boolean f = false;
     UserRole role = null;
     ArrayList rolelist = RoleLogic.getUserAllRole(ses.getUserId());
     for (UserRole bean : rolelist) {
       if (bean.getId() == req.getP2()) {
         f = true;
         role = bean;
         break;
       }
     }
     if (!f) {
       RequestProcess.sendMsgBox(rps, "对不起，你没有该角色");
       return 1;
     }
     if ((role != null) && (role.getLvl() >= 30)) {
       RequestProcess.sendMsgBox(rps, "对不起，你删除的角色等级不符合条件，只能删除30级以下角色");
       return 1;
     }
     RoleLogic.deleteRole(req.getP2(), "玩家删除角色.");
     HTDao.updateRoleName(req.getP2(), req.getP2());
     RoleLogic.deleteRoleName(req.getP2());
     RequestProcess.sendMsgBox(rps, "角色删除成功");
     FluctuantCache.getInstance().terminateCacheObject("getLockRoleBean|" + req.getP2());
     return send_inn_manager_role(req, rps, ses);
   }
 
   public static int send_inn_msgfilter_setting(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP5();
     if (type != 0) {
       StrangerMessLogic.setUserStrangerMsgSet(ses.getRoleid(), type);
       RequestProcess.sendMsgBox(rps, "信息过滤设置成功");
     }
 
     gpPack.setPage_id(14493);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("信息过滤设置");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1414);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (StrangerMessLogic.getUserStrangerMsgSet(ses.getRoleid()) != 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("开启第一档");
       gpibean.setP5(1);
       gpibean.setAct_id(14493);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(" 第一档开启");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (StrangerMessLogic.getUserStrangerMsgSet(ses.getRoleid()) != 2) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("开启第二档");
       gpibean.setP5(2);
       gpibean.setAct_id(14493);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(" 第二档开启");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (StrangerMessLogic.getUserStrangerMsgSet(ses.getRoleid()) != 3) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("开启第三档");
       gpibean.setP5(3);
       gpibean.setAct_id(14493);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(" 第三档开启");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("说明:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第一档接收所有消息");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第二档只接收系统、客服、好友的信息");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("第三档只接收系统、客服的信息");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("设置此功能可防止信息打扰，每次设置在24小时内有效，24小时后自动恢复第一档");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_inn_channelfilter_setting(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int channel_id = req.getP5();
     if (channel_id != 0) {
       StrangerMessLogic.setChannelFilterSet(ses.getSid(), channel_id);
       RequestProcess.sendMsgBox(rps, "频道过滤设置成功");
     }
 
     gpPack.setPage_id(14495);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("频道过滤设置");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1414);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (StrangerMessLogic.getChannelFilterSet(ses.getSid()) == 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("取消区域频道过滤");
       gpibean.setP5(-1);
       gpibean.setAct_id(14495);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("开启区域频道过滤");
       gpibean.setP5(1);
       gpibean.setAct_id(14495);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (StrangerMessLogic.getChannelFilterSet(ses.getSid()) == 4) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("取消教派频道过滤");
       gpibean.setP5(-1);
       gpibean.setAct_id(14495);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("开启教派频道过滤");
       gpibean.setP5(4);
       gpibean.setAct_id(14495);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (StrangerMessLogic.getChannelFilterSet(ses.getSid()) == 5) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("取消商业频道过滤");
       gpibean.setP5(-1);
       gpibean.setAct_id(14495);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("开启商业频道过滤");
       gpibean.setP5(5);
       gpibean.setAct_id(14495);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("说明:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("同一时间内只能过滤一个频道");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("设置此功能可防止信息打扰，每次设置在30分钟内有效，下线或30分钟后自动取消频道过滤");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_inn_channeluserfilter(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int userid = req.getP5();
     int act = req.getP4();
     int lvl = req.getP3();
     if ((userid != 0) && (act != 0)) {
       StrangerMessLogic.setChannelUserFilter(ses.getSid(), userid, act, lvl);
 
       RequestProcess.sendMsgBox(rps, "操作成功");
       RequestProcess.sendSiteInfo(req, rps, ses);
     }
 
     return 1;
   }
 
   public static int send_inn_disturb_setting(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int type = req.getP5();
     if (type == 1) {
       StrangerMessLogic.setUserStrangerAddSet(ses.getRoleid(), 1);
       RequestProcess.sendMsgBox(rps, "设置成功,24小时内所有的好友申请都将被拒绝");
     } else if (type == 2) {
       StrangerMessLogic.setUserStrangerAddSet(ses.getRoleid(), 0);
       RequestProcess.sendMsgBox(rps, "设置成功,现在可以接受好友申请");
     }
 
     gpPack.setPage_id(14494);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("防骚扰设置");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1414);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (StrangerMessLogic.getUserStrangerAddSet(ses.getRoleid()) != 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("拒绝所有好友申请");
       gpibean.setP5(1);
       gpibean.setAct_id(14494);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("接受好友申请");
       gpibean.setP5(2);
       gpibean.setAct_id(14494);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("说明:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("设置此功能可拒绝所有好友申请，每次设置在24小时内有效，24小时后自动重新接受好友申请");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int update_login_pwd(SanguoRequest req, SanguoResponse rps)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     int act = req.getP1();
     String phone = req.getP_str1();
     String yzm = req.getP_str2();
     String new_pass = req.getP_str3();
 
     if ((SanGuoUtil.getMerId() != 7) || (!FunctionSettingLogic.getHDStateFromMaster(143))) {
       RequestProcess.sendMsgBox(rps, "该功能暂未开放,敬请期待.");
       return 1;
     }
 
     gpPack.setPage_id(6143);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("汉风游戏");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(9090);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (act == 1) {
       if (("".equals(phone)) || (phone.length() != 11)) {
         RequestProcess.sendMsgBox(rps, "请您输入正确的手机号.");
       }
 
       long skyid = InnDAO.getSgUserIdByPhone(phone);
       if ((!InnDAO.isBdPhone(phone)) || (skyid <= 0L)) {
         RequestProcess.sendMsgBox(rps, "当前手机还未绑定任何账号,为了您快速便捷的找回密码,请输入您之前绑定的手机号.");
       }
 
       String[] strings = InnDAO.getUserAccountByMerchatuser(skyid);
       if (strings == null) {
         RequestProcess.sendMsgBox(rps, "绑定手机号码输入错误!");
       }
 
       Integer times = (Integer)yzmphone.get(req.getUser_ip());
       if ((times != null) && (times.intValue() >= 3)) {
         RequestProcess.sendMsgBox(rps, "您今天已经操作了三次,不能再继续操作");
         req.setP1(0);
         return update_login_pwd(req, rps);
       }
 
       if (InnDAO.getUserUpdateTimes(phone) >= 5) {
         RequestProcess.sendMsgBox(rps, "您今天操作次数过多,不能再继续操作");
         req.setP1(0);
         return update_login_pwd(req, rps);
       }
 
       if (InnLogic.sendValidationMes(skyid, 5, phone, "")) {
         InnDAO.insertPwdLog(skyid, phone);
         bingingphone.put(Long.valueOf(req.getAccount_id()), System.currentTimeMillis());
         if (times != null)
           yzmphone.put(req.getUser_ip(), Integer.valueOf(times.intValue() + 1));
         else {
           yzmphone.put(req.getUser_ip(), Integer.valueOf(1));
         }
         RequestProcess.sendMsgBox(rps, "发送成功,请等待...");
       } else {
         RequestProcess.sendMsgBox(rps, "对不起,获取验证码失败,请重新获取");
       }
 
     }
     else if (act == 2) {
       if (("".equals(phone)) || (phone.length() != 11)) {
         RequestProcess.sendMsgBox(rps, "请您输入正确的手机号.");
       }
       if (!SanGuoUtil.isNumericWord(new_pass)) {
         RequestProcess.sendMsgBox(rps, "密码格式只能是数字或字母!");
       }
 
       if ((new_pass.length() < 6) || (new_pass.length() > 12)) {
         RequestProcess.sendMsgBox(rps, "密码必须处于6-12位之间!");
       }
 
       long skyid = InnDAO.getSgUserIdByPhone(phone);
       if ((!InnDAO.isBdPhone(phone)) || (skyid <= 0L)) {
         RequestProcess.sendMsgBox(rps, "当前手机还未绑定任何账号,为了您快速便捷的找回密码,请输入您之前绑定的手机号.");
       }
 
       String[] strings = InnDAO.getUserAccountByMerchatuser(skyid);
       if (strings == null) {
         RequestProcess.sendMsgBox(rps, "绑定手机号码输入错误!");
       }
 
       BindPhoneRole bean = InnLogic.getBingingPhoneInfo(skyid);
       if (InnLogic.toCompareValidation(bean, skyid, yzm)) {
         xyLogin_DAO.updateUserPassword_by_Skyid(skyid, new_pass);
         if (PhoneLogonDAO.updatePhoneLogonPass(skyid, new_pass) != 1) {
           PhoneLogonDAO.insertPhoneLogonInfo(skyid, phone, SanGuoUtil.getSubAreaId(), 0, 0, "", 1, 0, new_pass, "2018-01-01 00:00:00");
         }
 
         ArrayList tylist = new ArrayList();
         Msg_New_Type ty = new Msg_New_Type();
         ty.setAct_id(809);
         ty.setButton_name("确定");
         ty.setP1(0);
         ty.setP2(0);
         ty.setP3(0);
         ty.setP4(0);
         ty.setP5(0);
         tylist.add(ty);
         RequestProcess.sendMsgBox_type20_Sel(rps, "恭喜您设置成功!请牢牢记住密码" + new_pass + "哦!", tylist);
       } else {
         RequestProcess.sendMsgBox(rps, "验证码输入错误");
       }
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("请在此输入您绑定的手机号：");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent(phone);
     gpibean.setP1(15);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("请在此输入验证码：");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent(yzm);
     gpibean.setP1(15);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (bingingphone.containsKey(Long.valueOf(req.getAccount_id()))) {
       long coolingtime = Long.parseLong((String)bingingphone.get(Long.valueOf(req.getAccount_id())));
       if (System.currentTimeMillis() - coolingtime < 600000L) {
         long a = 600L - (System.currentTimeMillis() - coolingtime) / 1000L;
         long min = a / 60L;
         long s = a - min * 60L;
         String str = min + ":" + (s >= 10L ? Long.valueOf(s) : new StringBuilder("0").append(s).toString());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("冷却时间:" + str);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       } else {
         bingingphone.remove(Long.valueOf(req.getAccount_id()));
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("获取验证码");
         gpibean.setAct_id(6143);
         gpibean.setP1(1);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     } else {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("获取验证码");
       gpibean.setAct_id(6143);
       gpibean.setP1(1);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(15);
     gpibean.setContent("请在此输入新密码：");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(35);
     gpibean.setContent(new_pass);
     gpibean.setP1(15);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(57);
     gpibean.setContent("确定");
     gpibean.setAct_id(6143);
     gpibean.setP1(2);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int edit_phone_logon_pass(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     long skyid = 0L;
     try {
       skyid = Long.parseLong(RoleDAO.getMerchantUserByRoleid(ses.getRoleid())); } catch (Exception localException) {
     }
     int act = req.getP1();
 
     gpPack.setPage_id(14456);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("汉风游戏");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1414);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (!FunctionSettingLogic.getHDStateFromMaster(129)) {
       RequestProcess.sendMsgBox(rps, "手机号登录功能尚未开放,敬请期待.");
       return 1;
     }
     if (skyid <= 0L) {
       RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试!.");
       return 1;
     }
     if (skyid != req.getSg_userid()) {
       RequestProcess.sendMsgBox(rps, "由于您异常操作,已被加入黑名单,请规范游戏.");
       return 1;
     }
 
     BindPhoneRole phone = InnLogic.getBingingPhoneInfo(skyid);
     if ((phone != null) && (phone.getState() == noinValidation)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(15);
       gpibean.setContent("已绑定手机号:" + phone.getPhone());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入物品锁密码");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("");
       gpibean.setP1(15);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("设置登录密码");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("");
       gpibean.setP1(15);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(57);
       gpibean.setContent("确定");
       gpibean.setAct_id(14457);
       gpibean.setP1(2);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int edit_phone_logon_pass_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     long userid = 0L;
     try {
       userid = Long.parseLong(RoleDAO.getMerchantUserByRoleid(ses.getRoleid())); } catch (Exception localException) {
     }
     int act = req.getP1();
     String password = req.getP_str2();
 
     gpPack.setPage_id(14457);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("汉风游戏");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1414);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (!FunctionSettingLogic.getHDStateFromMaster(129)) {
       RequestProcess.sendMsgBox(rps, "手机号登录功能尚未开放,敬请期待.");
       return 1;
     }
     if (userid <= 0L) {
       RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试!.");
       return 1;
     }
     if (userid != req.getSg_userid()) {
       RequestProcess.sendMsgBox(rps, "由于您异常操作,已被加入黑名单,请规范游戏.");
       return 1;
     }
     UserRole ur = RoleDAO.getUserRole(ses.getRoleid());
     if (ur == null) {
       return 1;
     }
     if (!LockLogic.isLock(ses.getRoleid())) {
       RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试.");
       return 1;
     }
     if ((req.getP_str1() == null) || (!LockLogic.equalPasswd(ses.getRoleid(), req.getP_str1().trim()))) {
       RequestProcess.sendMsgBox(rps, "物品锁密码输入错误");
       return 1;
     }
     BindPhoneRole phone = InnLogic.getBingingPhoneInfo(userid);
     if ((phone != null) && (phone.getState() == noinValidation)) {
       if (act == 2) {
         if (!SanGuoUtil.isNumericWord(password)) {
           RequestProcess.sendMsgBox(rps, "密码格式只能是数字或字母!");
           return 1;
         }
         if ((password.length() < 6) || (password.length() > 12)) {
           RequestProcess.sendMsgBox(rps, "密码必须处于6-12位之间!");
           return 1;
         }
         if (!PhoneLogonDAO.updatePhoneLogonPass(userid, phone.getPhone(), SanGuoUtil.getSubAreaId(), ur.getUserid(), ur.getId(), ur.getName(), ur.getRoletype(), ur.getLvl(), password)) {
           PhoneLogonDAO.insertPhoneLogonInfo(userid, phone.getPhone(), SanGuoUtil.getSubAreaId(), ur.getUserid(), ur.getId(), ur.getName(), ur.getRoletype(), ur.getLvl(), password, ur.getLast_logon());
         }
         RequestProcess.sendMsgBox(rps, "恭喜您设置成功!请牢牢记住登录密码" + password + "哦!");
         return send_inn_settings(req, rps, ses);
       }
 
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "您还没有绑定过手机号,无法进行该操作.");
       return 1;
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestInn
 * JD-Core Version:    0.6.2
 */