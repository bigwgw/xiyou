 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.NPCBean;
 import com.game.xiyou.bean.NpcSort;
 import com.game.xiyou.bean.VipRoleGetCortege;
 import com.game.xiyou.bean.VipRoleGetPrize;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.db.CortegeDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.db.VipDAO;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.FunctionSettingLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.mag8.cache.engine.FluctuantCache;
 import com.skymobi.keyword.KeywordFilter;
 import java.util.ArrayList;
 import java.util.HashMap;
 import java.util.Random;
 
 public class RequestVip
 {
   public static int send_vip_desc(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
 
     int type = req.getP1();
     int target = req.getP2();
     int state = req.getP3();
     int id = req.getP4();
 
     gpPack.setPage_id(6209);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("vip说明");
 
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
 
     int roleid = ses.getRoleid();
     if (id != 0) {
       roleid = id;
     }
 
     VipRoleInfo vip = VipLogic.getUserVipInfo(roleid);
     if ((vip != null) && (state == 0)) {
       req.setP2(vip.getLevel());
     }
     if ((type < 1) || (type > 2)) {
       type = 1;
     }
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
 
     gpPack.list = RequestTab.vip_desc_tab(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_user_choose_cortege_for_sort_3(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int npcid = req.getP1();
     int state = req.getP2();
     int choose = req.getP3();
     int openlvl = req.getP4();
     int prizelvl = req.getP5();
 
     int yuanshen = get_yuanshen_npcid(npcid);
     if (state == 0) {
       RequestProcess.sendMsgBox_Sel_Type3(rps, "您确定要领取vip" + prizelvl + "奖励的可选金仙么？", "确定", 5527, npcid, 1, choose, openlvl, prizelvl, "取消", 5527, 0, 2, 0, 0, 0);
     }
     if (state == 2) {
       RequestProcess.sendMsgBox(rps, "您取消了领取金仙");
       return 1;
     }
     NPCBean npc = NPCLogic.getNpcInfo(npcid);
     if (state == 1) {
       VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
       if ((vip != null) && (vip.getLevel() >= 5)) {
         if ((npc != null) && (npc.getOpen_lvl() == openlvl)) {
           VipRoleGetCortege info = VipDAO.getUserVIPGetCortege(ses.getRoleid(), choose, openlvl, prizelvl);
           if ((info != null) && (info.getViplvl() >= 5) && (info.getChoose() == 1) && (info.getCortegeid() == 0) && (info.getState() == 0)) {
             if (info.getCortegeid() == 0) {
               NPCBean bean = NPCLogic.getNpcInfo(yuanshen);
               if (bean != null) {
                 int cortegeid = CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 7);
                 VipDAO.updateOrInsertVipRoleGetCortege(ses.getRoleid(), cortegeid, 3, 1, 1, info.getViplvl(), false);
                 RequestProcess.sendMsgBox(rps, "恭喜您成功领取到金仙-" + bean.getName());
               } else {
                 RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
               }
             } else {
               RequestProcess.sendMsgBox(rps, "您已经领取过自选金仙了，无法再次领取");
             }
           }
           else RequestProcess.sendMsgBox(rps, "您已经领取过自选金仙了，无法再次领取"); 
         }
         else
         {
           RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
         }
       }
       else RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试");
 
     }
 
     return 1;
   }
 
   public static int get_yuanshen_npcid(int id) {
     int npcid = 0;
     if ((id == 364) || (id == 365) || (id == 851))
       npcid = 851;
     else if ((id == 640) || (id == 649) || (id == 836))
       npcid = 836;
     else if ((id == 642) || (id == 650) || (id == 837))
       npcid = 837;
     else if ((id == 639) || (id == 648) || (id == 838))
       npcid = 838;
     else if ((id == 638) || (id == 647) || (id == 839))
       npcid = 839;
     else if ((id == 366) || (id == 367) || (id == 850))
       npcid = 850;
     else if ((id == 1291) || (id == 1309))
       npcid = 1309;
     else if ((id == 1292) || (id == 1310))
       npcid = 1310;
     else if ((id == 1293) || (id == 1311))
       npcid = 1311;
     else if ((id == 1294) || (id == 1312))
       npcid = 1312;
     else if ((id == 1295) || (id == 1313))
       npcid = 1313;
     else if ((id == 1296) || (id == 1314))
       npcid = 1314;
     else if ((id == 1839) || (id == 1816))
       npcid = 1839;
     else if ((id == 1841) || (id == 1818))
       npcid = 1841;
     else if ((id == 1843) || (id == 1820))
       npcid = 1843;
     else if ((id == 1845) || (id == 1822))
       npcid = 1845;
     else if ((id == 1847) || (id == 1824))
       npcid = 1847;
     else if ((id == 1849) || (id == 362))
       npcid = 1849;
     else if (id == 1867)
       npcid = 1867;
     else if (id == 1869)
       npcid = 1869;
     else if (id == 1871)
       npcid = 1871;
     else if (id == 1873)
       npcid = 1873;
     else if (id == 1875)
       npcid = 1875;
     else if (id == 1877)
       npcid = 1877;
     else if (id == 1879)
       npcid = 1879;
     else if (id == 1881)
       npcid = 1881;
     else if (id == 1883)
       npcid = 1883;
     else if (id == 1885)
       npcid = 1885;
     else if (id == 1887)
       npcid = 1887;
     else if (id == 1889) {
       npcid = 1889;
     }
 
     return npcid;
   }
 
   public static int get_user_vip_prize(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int gid = req.getP1();
     int viplvl = req.getP2();
 
     VipRoleGetPrize prize = VipLogic.getUserCanGetVipPrize(ses.getRoleid(), viplvl);
 
     if ((prize != null) && (prize.getPrizeCount(gid) > 0)) {
       Goods_Bean goods = Goods_Logic.getGoodsInfo(gid);
       if (goods != null) {
         if (VipDAO.updateVipUplvlprizeCount(ses.getRoleid(), viplvl, gid)) {
           Goods_Logic.userAddGoods(ses.getRoleid(), gid, prize.getPrizeCount(gid), 113);
           RequestProcess.sendMsgBox(rps, "恭喜您领取到" + goods.getName() + "(" + prize.getPrizeCount(gid) + "个)");
           req.setP1(1);
           req.setP2(viplvl);
           req.setP3(1);
           send_vip_desc(req, rps, ses);
         } else {
           RequestProcess.sendMsgBox(rps, "系统繁忙，请稍后再试");
         }
       }
       else RequestProcess.sendMsgBox(rps, "系统繁忙，请稍后再试"); 
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "您不能领取该物品或您已经领取过该物品了");
     }
 
     return 1;
   }
 
   public static int get_user_vip_prize_cortege(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int viplvl = req.getP1();
     VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
     VipRoleGetCortege getcor = VipLogic.getUserVIPGetCortege(ses.getRoleid(), viplvl);
 
     if (getcor != null) {
       if (viplvl <= vip.getLevel()) {
         if ((getcor.getState() == 0) && (getcor.getCortegeid() == 0)) {
           if (getcor.getChoose() == 1) {
             req.setP1(viplvl);
             req.setP2(0);
             get_vip_choose_cortege(req, rps, ses);
           }
           else if (getcor.getSort() == 4) {
             ArrayList list = new ArrayList();
             list = NPCLogic.getVIPnpcid(4, 1);
             int id = new Random().nextInt(list.size());
             NPCBean bean = NPCLogic.getNpcInfo(((NPCBean)list.get(id)).getNpcid());
             int cortegeid = CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 7);
             VipDAO.updateOrInsertVipRoleGetCortege(ses.getRoleid(), cortegeid, 4, 0, FunctionSettingLogic.getSetting(4), viplvl, false);
             RequestProcess.sendMsgBox(rps, "恭喜您领取到vip奖励，随机散仙" + bean.getName());
             req.setP1(1);
             req.setP2(viplvl);
             req.setP3(1);
             send_vip_desc(req, rps, ses);
           } else if (getcor.getSort() == 3) {
             ArrayList list = new ArrayList();
             list = NPCLogic.getVIPnpcid(3, 1);
             int id = new Random().nextInt(list.size());
             NPCBean bean = NPCLogic.getNpcInfo(((NPCBean)list.get(id)).getNpcid());
             int cortegeid = CortegeLogic.insertCortege(ses.getRoleid(), bean.getNpcid(), 7);
             VipDAO.updateOrInsertVipRoleGetCortege(ses.getRoleid(), cortegeid, 3, 0, 1, viplvl, false);
             RequestProcess.sendMsgBox(rps, "恭喜您领取到vip奖励，随机金仙" + bean.getName());
             req.setP1(1);
             req.setP2(viplvl);
             req.setP3(1);
             send_vip_desc(req, rps, ses);
           }
         }
         else
           RequestProcess.sendMsgBox(rps, "您已经领取过该奖励了，无法再次领取奖励哦~");
       }
       else {
         RequestProcess.sendMsgBox(rps, "您还无法领取当前奖励，请联系客服查询您的奖励状态");
       }
     }
     else if (vip == null)
       RequestProcess.sendMsgBox(rps, "您还不是VIP用户，无法领取该奖励,成为vip有很多功能，还有散仙,金仙送哦~");
     else {
       RequestProcess.sendMsgBox(rps, "此奖励您当前vip等级无法领取，请升级您的vip等级");
     }
 
     return 1;
   }
 
   public static int get_vip_choose_cortege(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int targetlvl = req.getP1();
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(6212);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("领取vip金仙");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(6209);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     ArrayList list = new ArrayList();
 
     if (User.getLvl(ses.getSid()) > 9) {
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
     }
 
     if (targetlvl == 5) {
       list = NPCLogic.getJinXianGuanNpc2(3, 1);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("<金仙一馆>");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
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
           VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
           if ((vip != null) && (vip.getLevel() >= 5)) {
             int choose = 1;
             if ((vip.getLevel() >= 5) && (vip.getLevel() < 7))
               choose = 1;
             else if ((vip.getLevel() >= 7) && (vip.getLevel() < 9))
               choose = 1;
             else if ((vip.getLevel() >= 9) && (vip.getLevel() <= 10)) {
               choose = FunctionSettingLogic.getSetting(17);
             }
             if (choose <= FunctionSettingLogic.getSetting(4)) {
               VipRoleGetCortege info = VipDAO.getUserVIPGetCortege(ses.getRoleid(), choose, bean.getOpen_lvl());
 
               if ((info != null) && (info.getViplvl() >= 5) && (info.getViplvl() == targetlvl) && (info.getChoose() == 1) && (info.getCortegeid() == 0) && (info.getState() == 0)) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(53);
                 gpibean.setContent("领取");
                 gpibean.setAct_id(5527);
                 gpibean.setP1(bean.getNpcid());
                 gpibean.setP3(choose);
                 gpibean.setP4(bean.getOpen_lvl());
                 gpibean.setP5(info.getViplvl());
                 gpibean.setIs_NewLine(2);
                 gpPack.list.add(gpibean);
               }
 
             }
 
           }
 
         }
 
       }
 
       list = NPCLogic.getJinXianGuanNpc2(3, 2);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("<金仙二馆>");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (targetlvl == 6)
       list = NPCLogic.getJinXianGuanNpc2(3, 3);
     else if (targetlvl == 7)
       list = NPCLogic.getJinXianGuanNpc2(3, 4);
     else if (targetlvl == 8) {
       list = NPCLogic.getJinXianGuanNpc2(3, 5);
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
         VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
         if ((vip != null) && (vip.getLevel() >= 5)) {
           int choose = 1;
           if ((vip.getLevel() >= 5) && (vip.getLevel() < 7))
             choose = 1;
           else if ((vip.getLevel() >= 7) && (vip.getLevel() < 9))
             choose = 1;
           else if ((vip.getLevel() >= 9) && (vip.getLevel() <= 10)) {
             choose = FunctionSettingLogic.getSetting(17);
           }
           if (choose <= FunctionSettingLogic.getSetting(4)) {
             VipRoleGetCortege info = VipDAO.getUserVIPGetCortege(ses.getRoleid(), choose, bean.getOpen_lvl());
 
             if ((info != null) && (info.getViplvl() >= 5) && (info.getViplvl() == targetlvl) && (info.getChoose() == 1) && (info.getCortegeid() == 0) && (info.getState() == 0)) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(53);
               gpibean.setContent("领取");
               gpibean.setAct_id(5527);
               gpibean.setP1(bean.getNpcid());
               gpibean.setP3(choose);
               gpibean.setP4(bean.getOpen_lvl());
               gpibean.setP5(info.getViplvl());
               gpibean.setIs_NewLine(2);
               gpPack.list.add(gpibean);
             }
           }
 
         }
 
       }
 
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int cortege_py(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int cid = req.getP1();
     req.setP1(0);
     boolean flag = true;
 
     gpPack.setPage_id(6107);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1058);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 459);
 
     if (mgb != null)
     {
       if (cid > 0) {
         CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
         if (cortege != null)
         {
           NPCBean nb = NPCLogic.getNpcInfo(cortege.getNpc_base_id());
           if (nb != null)
           {
             if ((cortege.getAp_ini() >= nb.getAp_ini_max()) && (cortege.getHp_ini() >= nb.getHp_ini_max()) && (cortege.getMp_ini() >= nb.getMp_ini_max()) && (cortege.getSp_ini() >= nb.getSp_ini_max()) && (cortege.getCzl() >= nb.getCzl_ini_max()))
             {
               RequestProcess.sendMsgBox(rps, "您的仙宠" + cortege.getName() + "(" + cortege.getId() + ")各项初值已经是最优不需要使用完美丹!");
             }
             else
             {
               cortege.setAp_ini(nb.getAp_ini_max());
               cortege.setHp_ini(nb.getHp_ini_max());
               cortege.setMp_ini(nb.getMp_ini_max());
               cortege.setSp_ini(nb.getSp_ini_max());
 
               float czl = nb.getCzl_ini_max();
               if (User.getTransformTimes(cortege.getRoletype()) > 0)
               {
                 czl += 0.1F * User.getTransformTimes(cortege.getRoletype());
               }
               if (cortege.isZhen())
                 cortege.setCzl(CortegeDAO.add(czl, 0.05F));
               else {
                 cortege.setCzl(czl);
               }
 
               CortegeDAO.updateCortegeInti(cortege);
 
               Goods_Logic.userAddGoods(ses.getRoleid(), 459, -1, 2);
 
               CortegeLogic.terminateCortegeList(ses.getRoleid());
 
               RequestProcess.sendMsgBox(rps, "使用完美丹成功,仙宠" + cortege.getName() + "(" + cortege.getId() + ")各项初值变成最优");
               ChatLogic.addSystemMessage(ses.getRoleid(), "使用完美丹成功,仙宠" + cortege.getName() + "(" + cortege.getId() + ")各项初值变成最优");
             }
             req.setP1(4);
             req.setP2(0);
             return RequestMyArticle.send_item_myphysic(req, rps, ses);
           }
 
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "选择仙宠错误");
 
           return 1;
         }
       }
       else
       {
         gpPack.setTitle(mgb.getName());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("使用" + mgb.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         ArrayList list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
         int N = 0;
         if (list.size() % 50 > 0)
         {
           N = list.size() / 50;
           N++;
         }
         else
         {
           N = list.size() / 50;
         }
 
         int pageid = req.getP5();
         if (pageid >= N)
         {
           pageid = 0;
         }
         if (N > 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(57);
           gpibean.setContent("更多");
           gpibean.setAct_id(6107);
           gpibean.setP5(pageid + 1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         int pAGE_COUNT = 50;
         int start = pAGE_COUNT * pageid;
 
         if (list.size() > 0)
         {
           int x = 0;
           for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
           {
             CortegeBean bean = (CortegeBean)list.get(i);
             x++;
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(bean.getLvl() + "级" + bean.getName() + "(" + NPCLogic.getNpcSort(bean.getSort()).getName() + ")");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(57);
             gpibean.setContent("选择");
             gpibean.setAct_id(6107);
             gpibean.setP1(bean.getId());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
           if (x == 0)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("您没有可以使用的仙宠");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
       }
     } else {
       flag = false;
       req.setP1(4);
       req.setP2(0);
       RequestMyArticle.send_item_myphysic(req, rps, ses);
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int cortege_xidian(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int cid = req.getP1();
     req.setP1(0);
     boolean flag = true;
 
     gpPack.setPage_id(6108);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(1058);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean mgb = Goods_Logic.getMyGoods(ses.getRoleid(), 460);
 
     if (mgb != null)
     {
       if (cid > 0) {
         CortegeBean cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
         if (cortege != null)
         {
           if (Goods_Logic.userAddGoods(ses.getRoleid(), 460, -1, 2) == 1)
           {
             CortegeDAO.updateCortegeXiDian(cortege.getLvl(), cortege.getId());
 
             CortegeLogic.terminateCortegeList(ses.getRoleid());
 
             RequestProcess.sendMsgBox(rps, "使用转生丹成功,仙宠" + cortege.getName() + "(" + cortege.getId() + ")各项属性点已重新分配");
             ChatLogic.addSystemMessage(ses.getRoleid(), "使用转生丹成功,仙宠" + cortege.getName() + "(" + cortege.getId() + ")各项属性点已重新分配");
             req.setP1(4);
             req.setP2(0);
             return RequestMyArticle.send_item_myphysic(req, rps, ses);
           }
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统繁忙,请稍后再试.");
 
           return 1;
         }
 
         flag = false;
         RequestProcess.sendMsgBox(rps, "选择仙宠错误");
 
         return 1;
       }
 
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("使用" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       ArrayList list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
       int N = 0;
       if (list.size() % 50 > 0)
       {
         N = list.size() / 50;
         N++;
       }
       else
       {
         N = list.size() / 50;
       }
 
       int pageid = req.getP5();
       if (pageid >= N)
       {
         pageid = 0;
       }
       if (N > 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(57);
         gpibean.setContent("更多");
         gpibean.setAct_id(6108);
         gpibean.setP5(pageid + 1);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       int pAGE_COUNT = 50;
       int start = pAGE_COUNT * pageid;
 
       if (list.size() > 0)
       {
         int x = 0;
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           CortegeBean bean = (CortegeBean)list.get(i);
           if (bean.getLvl() > 0)
           {
             x++;
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(bean.getLvl() + "级" + bean.getName() + "(" + NPCLogic.getNpcSort(bean.getSort()).getName() + ")");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(57);
             gpibean.setContent("选择");
             gpibean.setAct_id(6108);
             gpibean.setP1(bean.getId());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         }
         if (x == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您没有可以使用的仙宠");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
     }
     else {
       flag = false;
       req.setP1(4);
       req.setP2(0);
       RequestMyArticle.send_item_myphysic(req, rps, ses);
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int player_rename(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     if (VipLogic.getRoleVipLvlByRoleid(ses.getRoleid()) < 8) {
       RequestProcess.sendMsgBox(rps, "vip8才能激活改名功能.");
       return 1;
     }
 
     int c = VipLogic.getUserCanGetVipRename(ses.getRoleid());
 
     int act = req.getP1();
     int type = req.getP2();
     int target = req.getP3();
     if (act == 1) {
       String newname = req.getP_str1();
       if (c > 0) {
         RequestProcess.sendMsgBox(rps, "已经使用过昵称修改权限!");
       } else if ((newname == null) || (newname == "") || (newname.trim().equals("")) || (newname.equals("")) || (newname.trim().length() == 0)) {
         RequestProcess.sendMsgBox(rps, "昵称不能为空!");
       } else if ((newname.length() > 5) || (newname.trim().length() > 5)) {
         RequestProcess.sendMsgBox(rps, "请重新填写昵称,不能大于5个字符!");
       } else if (newname.length() < 2) {
         RequestProcess.sendMsgBox(rps, "请重新填写昵称，不能小于2个字符!");
       } else if ((newname.indexOf("西游新手") != -1) || (newname.equals("西游新手"))) {
         RequestProcess.sendMsgBox(rps, "不能使用此昵称");
       }
       else if ((RequestProcess.filter.containKeyword(newname)) || (SanGuoUtil.checkFilter(newname)) || (RequestProcess.findStrSensitiveWord(newname))) {
         RequestProcess.sendMsgBox(rps, "不允许使用该昵称!");
       } else if (!SanGuoLogic.allowName(newname)) {
         RequestProcess.sendMsgBox(rps, "不允许使用该昵称!");
       } else if (newname.length() <= 0) {
         RequestProcess.sendMsgBox(rps, "请重新填写昵称，最少1个字符");
       } else if ((newname.indexOf(" ") != -1) || (newname.indexOf("_") != -1)) {
         RequestProcess.sendMsgBox(rps, "昵称中不得含有空格或下划线");
       } else if ((req.getCid() > 979) && (req.getCid() < 990) && 
         (RequestProcess.wxCheckContext(req, rps, ses, newname) != 0)) {
         RequestProcess.sendMsgBox(rps, "不允许使用该昵称!");
       } else if (SanGuoLogic.existUserName(newname)) {
         RequestProcess.sendMsgBox(rps, "该角色昵称已被使用,请用其它昵称!");
       } else {
         int rename_flag = RoleDAO.update_user_name(ses.getRoleid(), newname);
         RoleDAO.update_user_name_for_search(ses.getRoleid(), newname);
         if (rename_flag == 1) {
           String key = "SGgetUserRoleBuf|" + ses.getRoleid();
           FluctuantCache.getInstance().terminateCacheObject(key);
           User.reloadUserRole(ses.getSid());
           req.setP1(0);
           req.setP2(0);
           req.setP3(0);
           RequestProcess.sendUserInfo(req, rps, ses);
           VipLogic.insertUserGetVipRename(ses.getRoleid());
           RequestProcess.sendMsgBox(rps, "成功修改昵称!");
         } else {
           RequestProcess.sendMsgBox(rps, "修改昵称失败!");
         }
         RequestProcess.send_user_status1(req, rps, ses);
         return 1;
       }
 
     }
 
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     gpPack.setPage_id(6634);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("修改昵称");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(2);
 
     gpPack.setRtn_act_id(6209);
 
     gpPack.setRtn_p1(type);
     gpPack.setRtn_p2(target);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("更改昵称:");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(30);
     gpibean.setContent("");
     gpibean.setP1(5);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(56);
     gpibean.setContent("修改");
     gpibean.setAct_id(6634);
     gpibean.setP1(1);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestVip
 * JD-Core Version:    0.6.2
 */