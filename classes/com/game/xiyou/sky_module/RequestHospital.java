 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.db.GoodsDAO;
 import com.game.xiyou.logic.BankLogic;
 import com.game.xiyou.logic.BdSilverLogic;
 import com.game.xiyou.logic.BourseLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.HospitalLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_TAB;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestHospital
 {
   public static int send_hospital_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1240);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("医馆");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (User.getLvl(ses.getSid()) > 10) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("全员治疗");
       gpibean.setAct_id(1241);
       gpibean.setP1(99);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("免费治疗");
       gpibean.setAct_id(1241);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if ((site.getId() == 2) || (site.getId() == 3) || (site.getId() == 823)) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("跌打药(血)");
       gpibean.setAct_id(1242);
       gpibean.setP1(1);
       gpibean.setP2(1);
       gpibean.setP3(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("   ");
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("购买");
       gpibean.setAct_id(1243);
       gpibean.setP1(1);
       gpibean.setP2(1);
       gpibean.setP3(1);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("止血药(血)");
       gpibean.setAct_id(1242);
       gpibean.setP1(2);
       gpibean.setP2(1);
       gpibean.setP3(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("   ");
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("购买");
       gpibean.setAct_id(1243);
       gpibean.setP1(2);
       gpibean.setP2(1);
       gpibean.setP3(1);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("金创药(血)");
       gpibean.setAct_id(1242);
       gpibean.setP1(3);
       gpibean.setP2(1);
       gpibean.setP3(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("   ");
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("购买");
       gpibean.setAct_id(1243);
       gpibean.setP1(3);
       gpibean.setP2(1);
       gpibean.setP3(1);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("回春汤(法)");
       gpibean.setAct_id(1242);
       gpibean.setP1(17);
       gpibean.setP2(2);
       gpibean.setP3(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("   ");
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("购买");
       gpibean.setAct_id(1243);
       gpibean.setP1(17);
       gpibean.setP2(2);
       gpibean.setP3(1);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("花蜜酒(法)");
       gpibean.setAct_id(1242);
       gpibean.setP1(18);
       gpibean.setP2(2);
       gpibean.setP3(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("   ");
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("购买");
       gpibean.setAct_id(1243);
       gpibean.setP1(18);
       gpibean.setP2(2);
       gpibean.setP3(1);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("清泉酒(法)");
       gpibean.setAct_id(1242);
       gpibean.setP1(19);
       gpibean.setP2(2);
       gpibean.setP3(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("   ");
       gpibean.setIs_NewLine(2);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("购买");
       gpibean.setAct_id(1243);
       gpibean.setP1(19);
       gpibean.setP2(2);
       gpibean.setP3(1);
       gpibean.setIs_NewLine(0);
       gpPack.list.add(gpibean);
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(76);
       gpibean.setContent("购买药品");
       gpibean.setAct_id(1244);
       gpibean.setP1(1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("药品回收");
     gpibean.setAct_id(1245);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_hospital_cure(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int qr = req.getP1();
 
     int fj = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1241);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("医馆");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1240);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     boolean hasCure = false;
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if ((qr == 9) && (User.getLvl(ses.getSid()) <= 10))
     {
       int user_id = ses.getRoleid();
       int user_money = TempLogic.getUserMoney(user_id);
 
       if (fj == 0)
       {
         int cum = HospitalLogic.cureUserNeedMoney(ses.getRoleid(), ses.getSid());
 
         if ((user_money < cum) && (cum > 0))
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您身上的银两不足,无法治疗.成为vip可免费得到乾坤血包，可在战斗结束后免费恢复");
         }
         else
         {
           String r = HospitalLogic.cure_do(ses.getRoleid(), ses.getSid());
 
           hasCure = true;
           if (cum > 0)
           {
             TempLogic.userAddMoney(ses.getRoleid(), -cum, 31, 0, 0);
             flag = false;
             RequestProcess.sendMsgBox(rps, "治疗完成,花费" + cum + "两,恢复" + r + ".成为vip可免费得到乾坤血包，可在战斗结束后免费恢复");
           }
           else
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "治疗完成,恢复" + r + ".成为vip可免费得到乾坤血包，可在战斗结束后免费恢复");
           }
 
         }
 
       }
       else
       {
         int cfm = HospitalLogic.cureFGNeedMoney(ses.getRoleid(), fj, ses.getSid());
         if ((user_money < cfm) && (cfm > 0))
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您身上的银两不足,无法治疗.成为vip可免费得到乾坤血包，可在战斗结束后免费恢复");
         }
         else
         {
           String r = HospitalLogic.cure_FJ_do(ses.getRoleid(), fj);
 
           hasCure = true;
           if (cfm > 0)
           {
             TempLogic.userAddMoney(ses.getRoleid(), -cfm, 31, 0, 0);
             flag = false;
             RequestProcess.sendMsgBox(rps, "治疗完成,花费" + cfm + "两,恢复" + r + ".成为vip可免费得到乾坤血包，可在战斗结束后免费恢复");
           }
           else
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "治疗完成,恢复" + r + ".成为vip可免费得到乾坤血包，可在战斗结束后免费恢复");
           }
 
         }
 
       }
 
     }
     else if (qr == 99)
     {
       int user_id = ses.getRoleid();
       int cc = GoodsDAO.getUserCureCount(user_id);
 
       if (User.isFight(ses.getSid()))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "战斗中不能治疗");
       }
       else if (cc >= 100)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您今日治疗次数已满.成为vip可免费得到乾坤血包，可在战斗结束后免费恢复");
       }
       else
       {
         int user_money = TempLogic.getUserMoney(user_id);
 
         boolean f = SanGuoUtil.playerCanUseBinDingSilver(ses);
 
         int user_bd_money = 0;
         if (f) {
           user_bd_money = BdSilverLogic.getUserBinDingMoney(user_id);
         }
 
         int hp_sum = User.getMaxHp(ses.getSid()) - User.getHp(ses.getSid());
         int mp_sum = User.getMaxMp(ses.getSid()) - User.getMp(ses.getSid());
 
         if (hp_sum < 0) hp_sum = 0;
         if (mp_sum < 0) mp_sum = 0;
 
         ArrayList list_t = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
 
         ArrayList list = new ArrayList();
         for (int i = 0; i < list_t.size(); i++)
         {
           CortegeBean cb = (CortegeBean)list_t.get(i);
 
           int hp = Formulary.calcNpcMaxHp(cb.getId(), cb.getLvl(), cb.getHp_p(), cb.getCzl(), cb.getHp_ini()) - cb.getHp();
           int mp = Formulary.calcNpcMaxMp(cb.getLvl(), cb.getMp_p(), cb.getCzl(), cb.getMp_ini()) - cb.getMp();
 
           if ((hp > 0) || (mp > 0))
           {
             list.add(cb);
             if (hp > 0) hp_sum += hp;
             if (mp > 0) mp_sum += mp;
 
           }
 
         }
 
         float rate = BankLogic.getBankRate();
         int need_money = (int)(hp_sum / 20 * rate + mp_sum / 20 * rate);
 
         if (hp_sum + mp_sum > 0)
         {
           int total_money = user_money;
 
           if (f) {
             total_money += user_bd_money;
           }
           if (total_money < need_money)
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "您身上的银两不足,无法治疗.成为vip可免费得到乾坤血包，可在战斗结束后免费恢复");
           }
           else
           {
             HospitalLogic.cure_do(user_id, ses.getSid());
 
             for (int i = 0; i < list.size(); i++)
             {
               CortegeBean bean = (CortegeBean)list.get(i);
               HospitalLogic.cure_FJ_do(user_id, bean.getId());
             }
 
             String str = "您与全体随行仙宠已经全部治疗完毕,共恢复" + hp_sum + "气血与" + mp_sum + "法力,消耗" + need_money + "两.成为vip可免费得到乾坤血包，可在战斗结束后免费恢复";
             if (f) {
               if (user_bd_money > 0) {
                 if (user_bd_money >= need_money) {
                   BdSilverLogic.userAddBdSliver(ses.getRoleid(), -need_money, 31, 0, 0);
                   str = "您与全体随行仙宠已经全部治疗完毕,共恢复" + hp_sum + "气血与" + mp_sum + "法力,消耗绑定银" + need_money + "两.成为vip可免费得到乾坤血包，可在战斗结束后免费恢复";
                 } else {
                   BdSilverLogic.userAddBdSliver(ses.getRoleid(), -user_bd_money, 31, 0, 0);
                   TempLogic.userAddMoney(ses.getRoleid(), -(need_money - user_bd_money), 31, 0, 0);
                   str = "您与全体随行仙宠已经全部治疗完毕,共恢复" + hp_sum + "气血与" + mp_sum + "法力,消耗银" + (need_money - user_bd_money) + "两,绑定银" + user_bd_money + ".成为vip可免费得到乾坤血包，可在战斗结束后免费恢复";
                 }
               }
               else TempLogic.userAddMoney(ses.getRoleid(), -need_money, 31, 0, 0);
             }
             else {
               TempLogic.userAddMoney(ses.getRoleid(), -need_money, 31, 0, 0);
             }
 
             flag = false;
             RequestProcess.sendMsgBox(rps, str);
 
             if (cc == 0)
             {
               GoodsDAO.createUserCureCount(user_id);
             }
             else
             {
               GoodsDAO.addUserCureCount(user_id);
             }
           }
 
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您现在不需要治疗");
         }
 
       }
 
     }
     else if (User.isFight(ses.getSid()))
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "战斗中不能治疗");
     }
     else
     {
       ArrayList list_t = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
 
       ArrayList list = new ArrayList();
       for (int i = 0; i < list_t.size(); i++)
       {
         CortegeBean cb = (CortegeBean)list_t.get(i);
 
         int hp = Formulary.calcNpcMaxHp(cb.getId(), cb.getLvl(), cb.getHp_p(), cb.getCzl(), cb.getHp_ini()) - cb.getHp();
         int mp = Formulary.calcNpcMaxMp(cb.getLvl(), cb.getMp_p(), cb.getCzl(), cb.getMp_ini()) - cb.getMp();
 
         if ((hp > 0) || (mp > 0))
         {
           list.add(cb);
         }
       }
 
       if ((User.getHp(ses.getSid()) < User.getMaxHp(ses.getSid())) || (User.getMp(ses.getSid()) < User.getMaxMp(ses.getSid())))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("自身");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("补满");
         gpibean.setAct_id(1241);
         gpibean.setP1(9);
         gpibean.setP2(0);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else if ((list.size() == 0) && (!hasCure) && (qr != 9))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您现在不需要治疗");
       }
 
       if (list.size() > 0)
       {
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
           gpibean.setAct_id(1241);
           gpibean.setP1(qr);
           gpibean.setP2(fj);
           gpibean.setP5(pageid + 1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         int pAGE_COUNT = 100;
         int start = pAGE_COUNT * pageid;
 
         for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
         {
           CortegeBean bean = (CortegeBean)list.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(bean.getName());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("补满");
           gpibean.setAct_id(1241);
           gpibean.setP1(9);
           gpibean.setP2(bean.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     RequestProcess.sendUserStateInfo(req, rps, ses);
 
     return 1;
   }
 
   public static int send_hospital_goods_detail(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int goodsid = req.getP1();
     int type = req.getP2();
     int retype = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(1242);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("医馆");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (retype == 1) {
       gpPack.setRtn_act_id(1244);
       gpPack.setRtn_p3(req.getP4());
     } else {
       gpPack.setRtn_act_id(1244);
 
       gpPack.setRtn_p1(type);
       gpPack.setRtn_p3(req.getP4());
     }
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (type == 2)
     {
       gpPack.setTitle("法力药品");
     }
     else
     {
       gpPack.setTitle("治疗药品");
     }
 
     Goods_Bean bean = BourseLogic.getGoodsBean(goodsid, site.getId());
 
     if ((bean == null) || ((type != 1) && (type != 2)))
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起,物品不存在!");
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       gpibean.setContent(200000 + bean.getPic());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("当前价格:" + bean.getBuy_price() + "两");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("等级:" + bean.getLevel());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("负重:" + bean.getWeight());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (type == 2)
       {
         if (bean.getAdd_mp() > 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("法力值:+" + bean.getAdd_mp());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("法力值:+" + bean.getAdd_mp_rate() + "%");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
       else if (bean.getAdd_hp() > 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("气血值:+" + bean.getAdd_hp());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("气血值:+" + bean.getAdd_hp_rate() + "%");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("介绍:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("   " + bean.getDescr());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("购买");
       gpibean.setAct_id(1243);
       gpibean.setP1(goodsid);
       gpibean.setP2(type);
       gpibean.setP3(req.getP4());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_hospital_direct_buy(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int goodsid = req.getP1();
 
     int type = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1243);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("医馆");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1244);
     gpPack.setRtn_p1(type);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(req.getP3());
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     Goods_Bean bean = BourseLogic.getGoodsBean(goodsid, site.getId());
 
     if (bean == null)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "对不起,物品不存在!");
     }
     else
     {
       int weight = bean.getWeight();
 
       if (req.getP3() == 99) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("携带绑定银:" + BdSilverLogic.getUserBinDingMoney(ses.getRoleid()) + "两");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(15);
         gpibean.setContent("携带银两:" + TempLogic.getUserMoney(ses.getRoleid()) + "两");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("物品:" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("当前价:" + bean.getBuy_price() + "两");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("等级:" + bean.getLevel());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (bean.getType() == 2)
       {
         if (bean.getAdd_mp() > 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("法力值:+" + bean.getAdd_mp());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("法力值:+" + bean.getAdd_mp_rate() + "%");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
       else if (bean.getAdd_hp() > 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("气血值:+" + bean.getAdd_hp());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("气血值:+" + bean.getAdd_hp_rate() + "%");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("购买数量");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("1");
       gpibean.setP1(3);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("确定购买");
       gpibean.setAct_id(1249);
       gpibean.setP1(bean.getId());
       gpibean.setP2(weight);
       gpibean.setP3(req.getP3());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_hospital_direct_buy_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int goodsid = req.getP1();
     int weight = req.getP2();
     int count = 0;
     try {
       count = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException1)
     {
     }
     boolean flag = true;
 
     gpPack.setPage_id(1249);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("医馆");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1244);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     int user_id = ses.getRoleid();
 
     if ((TempLogic.getUserSpace(ses.getSid()) < weight * count) && (weight > 0))
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您的负重不够,无法携带想要购买的物品");
     }
     else if ((count <= 0) || (count > 999))
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "输入数量错误,请返回重新输入");
     }
     else
     {
       String rtn = "";
       try {
         if (req.getP3() == 99) {
           if (SanGuoUtil.playerCanUseBinDingSilver(ses)) {
             int user_money = BdSilverLogic.getUserBinDingMoney(user_id);
             rtn = direct_buy(user_id, site.getId(), goodsid, count, user_money, req.getP3());
           } else {
             rtn = "您不能使用绑定银购买该物品.";
           }
         } else {
           int user_money = TempLogic.getUserMoney(user_id);
           rtn = direct_buy(user_id, site.getId(), goodsid, count, user_money, req.getP3());
         }
       }
       catch (Exception e) {
         e.printStackTrace();
       }
 
       flag = false;
       RequestProcess.sendMsgBox(rps, rtn);
       return 2;
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_hospital_goods_list(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
 
     GLN_TAB tab = new GLN_TAB();
 
     int type = req.getP1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1244);
 
     gpPack.setPage_type(2);
 
     if (req.getP3() == 99)
       gpPack.setTitle("绑银购药");
     else {
       gpPack.setTitle("购买药品");
     }
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setPage_action(1);
 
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
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (req.getP2() == 99) {
       if ((SanGuoUtil.playerCanUseBinDingSilver(ses)) && (BdSilverLogic.getUserBinDingMoney(ses.getRoleid()) > 10000)) {
         RequestProcess.sendMsgBox_Sel_Type3(rps, "您身上绑定银已超过1万两,建议您优先使用绑定银购买相关物品!", "确定", 1244, type, 0, 99, 0, 0, "取消", 1244, type, 0, 0, 0, 0);
         flag = false;
       } else {
         gpPack.list = RequestTab.hospital_buy_medicinal_tab(req, rps, ses, site);
       }
     } else if (req.getP3() == 99)
       gpPack.list = RequestTab.hospital_buy_bd_medicinal_tab(req, rps, ses, site);
     else {
       gpPack.list = RequestTab.hospital_buy_medicinal_tab(req, rps, ses, site);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_hospital_sell_goods_sel(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_List_Page_Item_Bean ibean = new GLN_List_Page_Item_Bean();
 
     GLN_Page_Item_Bean gpibean2 = new GLN_Page_Item_Bean();
 
     GLN_TAB tab = new GLN_TAB();
 
     ArrayList itemlist = new ArrayList();
 
     GLN_List_Page_Item_Bean act = new GLN_List_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1245);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("回收药品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setPage_action(1);
 
     gpPack.setPage_tab(0);
 
     gpPack.setRtn_act_id(1244);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     tab = new GLN_TAB();
     tab.setPage_type(2);
     tab.setPage_style(3);
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     ArrayList list = null;
 
     list = BourseLogic.getUserSellGoodsList(ses.getRoleid(), 1, site.getId());
 
     if (list.size() == 0)
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean2 = new GLN_Page_Item_Bean();
       itemlist = new ArrayList();
       gpibean2.setType(10);
       gpibean2.setContent("暂时没有可供应的商品");
       gpibean2.setIs_NewLine(1);
       itemlist.add(gpibean2);
       gpibean.setItem(itemlist);
       tab.list.add(gpibean);
     }
     else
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
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean.setRow_id(pageid + 1);
         gpibean2.setType(57);
         gpibean2.setContent("更多");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1245);
         act.setP1(pageid + 1);
         gpibean.button.add(act);
         tab.list.add(gpibean);
       }
 
       int pAGE_COUNT = 80;
       int start = pAGE_COUNT * pageid;
 
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         MyGoodsBean bean = (MyGoodsBean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean2 = new GLN_Page_Item_Bean();
         itemlist = new ArrayList();
         gpibean.setRow_id(bean.getId());
         gpibean2.setType(10);
         gpibean2.setContent(bean.getName() + "(" + bean.getNum() + ")");
         gpibean2.setIs_NewLine(1);
         itemlist.add(gpibean2);
         gpibean.setItem(itemlist);
 
         act = new GLN_List_Page_Item_Bean();
         act.setName("更多");
         act.setAct_id(1247);
         act.setP1(bean.getId());
         gpibean.button.add(act);
         tab.list.add(gpibean);
       }
     }
     gpPack.list.add(tab);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_hospital_sell_goods(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     int goodsid = req.getP1();
     int type = req.getP2();
 
     int retype = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(1247);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("医馆");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1244);
 
     gpPack.setRtn_p1(3);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (retype != 0) {
       gpPack.setRtn_act_id(1244);
 
       gpPack.setRtn_p1(retype);
     }
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     int g_type = 0;
 
     String tStr = "";
 
     tStr = "回收";
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("回收");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     Goods_Bean bean = BourseLogic.getGoodsBean(goodsid, site.getId());
 
     if (bean != null)
     {
       g_type = bean.getType();
 
       int weight = bean.getWeight();
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("物品:" + bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("当前价格:" + bean.getHs_price() + "两");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent(tStr + "数量:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent("1");
       gpibean.setP1(3);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(53);
       gpibean.setContent("确定" + tStr);
       gpibean.setAct_id(1252);
       gpibean.setP1(goodsid);
       gpibean.setP2(type);
       gpibean.setP3(weight);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "所选商品不存在!");
     }
 
     if (type == 1)
     {
       gpPack.setRtn_act_id(1244);
 
       gpPack.setRtn_p1(3);
     }
     else
     {
       gpPack.setRtn_act_id(1244);
       gpPack.setRtn_p1(3);
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_hospital_create_order_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int goodsid = req.getP1();
     int type = req.getP2();
 
     int count = 0;
     try {
       count = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException) {
     }
     boolean flag = true;
 
     gpPack.setPage_id(1252);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("医馆");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1244);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     int user_id = ses.getRoleid();
 
     Goods_Bean bean = BourseLogic.getGoodsBean(goodsid, site.getId());
     int price = bean.getHs_price();
     int rtn = 0;
     if ((count <= 0) || (count > 999))
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您输入数量错误,请返回重新输入");
     }
     else if (type == 2)
     {
       long lastacttime = 0L;
       try {
         lastacttime = ((Long)ses.getAttribute("addStallGoods")).longValue();
       } catch (Exception localException1) {
       }
       long lastinntime = 0L;
       try {
         lastinntime = ((Long)ses.getAttribute("inntimestamp")).longValue();
       } catch (Exception localException2) {
       }
       if ((System.currentTimeMillis() - lastacttime < 15000L) || (System.currentTimeMillis() - lastinntime < 15000L)) {
         RequestProcess.sendMsgBox(rps, "操作太快,请稍后再试.");
         return 1;
       }
       ses.setAttribute("inntimestamp", Long.valueOf(System.currentTimeMillis()));
       ses.setAttribute("addStallGoods", Long.valueOf(System.currentTimeMillis()));
 
       long lastselltime = 0L;
       try {
         lastselltime = ((Long)ses.getAttribute("lastselltime")).longValue();
       } catch (Exception localException3) {
       }
       int time = (int)((System.currentTimeMillis() - lastselltime) / 1000L);
       if (time > 5) {
         ses.setAttribute("lastselltime", Long.valueOf(System.currentTimeMillis()));
         rtn = sell_goods(user_id, site.getId(), goodsid, count, price, 2, 1, ses.getSid());
       } else {
         RequestProcess.sendMsgBox(rps, "操作过于频繁,请" + (5 - time) + "秒后再试");
         return 1;
       }
 
       if (rtn == 1)
       {
         flag = false;
         req.setP1(0);
         req.setP2(0);
         req.setP3(0);
         req.setP_str1("");
         RequestProcess.sendMsgBox(rps, "您已成功以单价" + price + "两回收了" + count + "个" + bean.getName() + "!得到货款" + price * count);
         return 2;
       }
 
       if (rtn == -2)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您输入的数量大于您的所携带的数量,请返回重新输入");
       }
       else if (rtn == -5)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "提交失败,请稍后再试");
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static String direct_buy(int user_id, int site, int gid, int count, int user_money, int type)
   {
     String rtn = "";
 
     Goods_Bean gb = Goods_Logic.getGoodsInfo(gid);
 
     if (user_money < 0) return "您的资金不足.";
 
     if (type == 99) {
       if (BdSilverLogic.getUserBinDingMoney(user_id) < gb.getBuy_price() * count) {
         return "您的绑定银余额不足,无法购买!";
       }
     }
     else if (TempLogic.getUserMoney(user_id) < gb.getBuy_price() * count) return "您的现金余额不足无法购买!";
 
     if (gb == null) {
       return rtn = "所选物品不存在";
     }
 
     if (BourseLogic.can_Buy_Goods(gid, site))
     {
       Goods_Bean goods = BourseLogic.getGoodsBean(gid, site);
 
       String goodsname = goods.getName();
 
       if (type == 99)
       {
         BdSilverLogic.userAddBdSliver(user_id, -gb.getBuy_price() * count, 1, gid, count);
       }
       else {
         TempLogic.userAddMoney(user_id, 0 - gb.getBuy_price() * count, 1, gid, count);
       }
 
       if (type == 99) {
         BdSilverLogic.userAddBinDingGoods(user_id, gid, count, 1);
 
         rtn = "您已成功.以单价" + gb.getBuy_price() + "两购买了" + count + "个" + 
           goodsname + ",";
         rtn = rtn + "您还剩下绑定银" + BdSilverLogic.getUserBinDingMoney(user_id) + 
           "两";
       }
       else
       {
         Goods_Logic.userAddGoods(user_id, gid, count, 1);
 
         rtn = "您已成功.以单价" + gb.getBuy_price() + "两购买了" + count + "个" + 
           goodsname + ",";
 
         rtn = rtn + "您还剩下" + TempLogic.getUserMoney(user_id) + "两";
       }
 
       BourseLogic.clearOrderBuf(gid, site);
       BourseLogic.clearOrderBufByUser(user_id, site, 1);
     }
     else
     {
       return "所选商品不存在.";
     }
     return rtn;
   }
 
   public static int sell_goods(int user_id, int site, int gid, int count, int price, int type, int shop_type, String sid)
   {
     int rtn = -5;
 
     if (type == 2)
     {
       if (Goods_Logic.getUserGoodsCount(user_id, gid) < count)
       {
         return -2;
       }
     }
     try {
       int r = Goods_Logic.userAddGoods(user_id, gid, -count, 30);
       if (r == 1)
       {
         TempLogic.userAddMoney(user_id, count * price, 1, gid, count);
       }
       else
       {
         return -2;
       }
       rtn = 1;
     } catch (Exception e) {
       e.printStackTrace();
     }
 
     BourseLogic.clearOrderBuf(gid, site);
     BourseLogic.clearOrderBufByUser(user_id, site, shop_type);
     return rtn;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestHospital
 * JD-Core Version:    0.6.2
 */