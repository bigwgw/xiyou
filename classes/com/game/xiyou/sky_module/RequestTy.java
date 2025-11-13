 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.MarryBean;
 import com.game.xiyou.bean.MateBean;
 import com.game.xiyou.bean.MateMemBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.SiteBean;
 import com.game.xiyou.bean.UserInfo;
 import com.game.xiyou.bean.UserManager;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.db.MarryDAO;
 import com.game.xiyou.db.MateDAO;
 import com.game.xiyou.db.RoleDAO;
 import com.game.xiyou.logic.BdSilverLogic;
 import com.game.xiyou.logic.ChatLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.MarryLogic;
 import com.game.xiyou.logic.MateLogic;
 import com.game.xiyou.logic.SanGuoLogic;
 import com.game.xiyou.logic.SchoolLogic;
 import com.game.xiyou.logic.SiteLogic;
 import com.game.xiyou.logic.SpyLogic;
 import com.game.xiyou.logic.TempLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.UserHeadInfo;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.sjgo5.forum.Util;
 import com.skymobi.keyword.KeywordFilter;
 import java.util.ArrayList;
 import java.util.HashMap;
 
 public class RequestTy
 {
   public static int send_ty_mate(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int type = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1342);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("结拜");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     MateMemBean mmb = null;
     if (site.existTaoyuan())
     {
       mmb = MateLogic.getMateMemBeanByUserID(ses.getRoleid());
 
       if (type == 5)
       {
         mmb = MateLogic.getMateMemBeanByUserID(ses.getRoleid());
       }
 
       if (type == 3)
       {
         MateBean mb = MateLogic.getMateBeanByID(id);
 
         int err_r = 0;
         ArrayList list = MateLogic.getMateMemList(id);
         for (MateMemBean l_b : list)
         {
           if ((l_b != null) && (l_b.getUser_id() > 0))
           {
             if ((SchoolLogic.getUserTeacher(ses.getRoleid()) == l_b.getUser_id()) || 
               (SchoolLogic.getUserTeacher(l_b.getUser_id()) == ses.getRoleid()))
             {
               err_r = 32;
             }
 
             if (User.getRoleSpouse(ses.getSid()) == l_b.getUser_id())
             {
               err_r = 31;
             }
 
           }
 
         }
 
         if (mmb != null)
         {
           req.setP1(6);
           send_ty_mate_error(req, rps, ses);
           return 1;
         }
         if (mb == null)
         {
           req.setP1(16);
           send_ty_mate_error(req, rps, ses);
           return 1;
         }
         if (!MateLogic.checkFrdYQ(ses.getRoleid(), id))
         {
           req.setP1(11);
           send_ty_mate_error(req, rps, ses);
           return 1;
         }
 
         if (err_r == 31)
         {
           req.setP1(31);
           send_ty_mate_error(req, rps, ses);
           return 1;
         }
 
         if (err_r == 32)
         {
           req.setP1(32);
           send_ty_mate_error(req, rps, ses);
           return 1;
         }
 
         if (mb.getState() == 1)
         {
           req.setP1(20);
           send_ty_mate_error(req, rps, ses);
           return 1;
         }
 
         if (mb.getSite() == site.getId())
         {
           MateLogic.addMateMem(ses.getRoleid(), id);
           mmb = MateLogic.getMateMemBeanByUserID(ses.getRoleid());
         }
         else
         {
           req.setP1(16);
           send_ty_mate_error(req, rps, ses);
           return 1;
         }
 
       }
       else if (type == 13)
       {
         if (mmb == null)
         {
           req.setP1(16);
           send_ty_mate_error(req, rps, ses);
           return 1;
         }
 
         if ((mmb.getCreateUser() == ses.getRoleid()) && (mmb.getSite() == site.getId()) && (mmb.getState() == 0))
         {
           int r = MateLogic.cancelMate(mmb.getMate_id(), ses.getRoleid(), mmb.getUse_goods_type());
           if (r == 1)
           {
             req.setP1(13);
             send_ty_mate_error(req, rps, ses);
             return 1;
           }
 
         }
 
       }
       else if (type == 9)
       {
         if (mmb == null)
         {
           req.setP1(16);
           send_ty_mate_error(req, rps, ses);
           return 1;
         }
 
         if ((mmb.getCreateUser() == ses.getRoleid()) && (mmb.getSite() == site.getId()) && (mmb.getState() == 0))
         {
           int size = MateLogic.getMateMemList(mmb.getMate_id()).size();
           if ((size > 1) && (size <= 5))
           {
             int r = MateLogic.startMate(mmb.getMate_id(), site.getName());
             if (r == 1)
             {
               RequestProcess.sendCancelQRTN(rps);
 
               return 1;
             }
           }
           else
           {
             req.setP1(26);
             send_ty_mate_error(req, rps, ses);
             return 1;
           }
 
         }
 
       }
       else if (type == 23)
       {
         if (mmb == null)
         {
           req.setP1(16);
 
           send_ty_mate_error(req, rps, ses);
           return 1;
         }
 
         if ((mmb.getSite() == site.getId()) && (mmb.getState() == 0) && (mmb.getCreateUser() != ses.getRoleid()))
         {
           int r = MateLogic.quitMate(mmb.getMate_id(), ses.getRoleid());
 
           if (r == 1)
           {
             req.setP1(23);
             send_ty_mate_error(req, rps, ses);
             return 1;
           }
 
         }
 
       }
 
     }
 
     if (site.existTaoyuan())
     {
       if (mmb != null)
       {
         ArrayList list = MateLogic.getMateMemList(id);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您可以邀请友好度1000以上的好友进行结拜");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("祭坛席位(" + list.size() + "/5)");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         for (int i = 0; 
           i < list.size(); i++)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("席位" + (i + 1) + ":");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(((MateMemBean)list.get(i)).getUser_name());
           gpibean.setAct_id(780);
           gpibean.setP1(((MateMemBean)list.get(i)).getUser_id());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
         if ((mmb.getMate_id() == id) && (mmb.getCreateUser() == ses.getRoleid()))
         {
           for (; i < 5; i++)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("席位" + (i + 1) + ":");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent("[空]");
             gpibean.setAct_id(1363);
             gpibean.setP1(mmb.getMate_id());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
 
           if (list.size() > 1)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(66);
             gpibean.setContent("开始结拜");
             gpibean.setAct_id(1342);
             gpibean.setP2(9);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(66);
           gpibean.setContent("终止结拜");
           gpibean.setAct_id(1342);
           gpibean.setP2(13);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else if (mmb.getMate_id() == id)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(66);
           gpibean.setContent("退出结拜");
           gpibean.setAct_id(1342);
           gpibean.setP2(23);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("刷新");
         gpibean.setAct_id(1342);
         gpibean.setP1(mmb.getMate_id());
         gpibean.setP2(5);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您没有参加这次结拜!");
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
 
   public static int send_ty_marry_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1343);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("求婚");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     MarryBean mb = MarryLogic.getMarryInfoByUser(ses.getRoleid());
 
     if (site.existTaoyuan())
     {
       if (mb == null)
       {
         if (User.getRoleSpouse(ses.getSid()) == 0)
         {
           ArrayList qhList = MarryLogic.getMarryInfoByQH(ses.getRoleid());
           if ((qhList != null) && (qhList.size() > 0) && (User.getRoleSpouse(ses.getSid()) == 0))
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(66);
             gpibean.setContent("与求婚者完婚");
             gpibean.setAct_id(1364);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(66);
           gpibean.setContent("我要结婚");
           gpibean.setAct_id(1365);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(66);
           gpibean.setContent("我要离婚");
           gpibean.setAct_id(1366);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
       }
       else
       {
         ArrayList qhList = MarryLogic.getMarryInfoByQH(ses.getRoleid());
         if ((qhList != null) && (qhList.size() > 0) && (User.getRoleSpouse(ses.getSid()) == 0))
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(66);
           gpibean.setContent("与求婚者完婚");
           gpibean.setAct_id(1364);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         RequestProcess.sendCancelQRTN(rps);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您正在向" + mb.getMarry_user_name() + "求婚,请等待对方回应");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("取消求婚");
         gpibean.setAct_id(1367);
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
 
   public static int send_ty_scboy_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int qr = req.getP1();
 
     String nr = req.getP_str1();
 
     boolean flag = true;
 
     gpPack.setPage_id(1344);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("桃园");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existTaoyuan())
     {
       if (qr == 99)
       {
         if (TempLogic.getUserGold(ses.getRoleid()) >= 1000)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("散财1000金砖");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("贺词:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(30);
           gpibean.setContent("今天心情好");
           ses.setAttribute("java_sancaitongzi", "今天心情好");
           gpibean.setP1(57);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(66);
           gpibean.setContent("散1000金砖");
           gpibean.setAct_id(1344);
           gpibean.setP1(999);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的金砖不足1000块,散财童子不能为您散财.");
         }
 
       }
       else if (qr == 66)
       {
         if (TempLogic.getUserMoney(ses.getRoleid()) >= 100000)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("散财10万银两");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("贺词:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(30);
           gpibean.setContent("今天心情好");
           ses.setAttribute("java_sancaitongzi", "今天心情好");
           gpibean.setP1(57);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(66);
           gpibean.setContent("散10万银两");
           gpibean.setAct_id(1344);
           gpibean.setP1(666);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的银两不足10万两,散财童子不能为您散财.");
         }
 
       }
       else if (qr == 33)
       {
         if (TempLogic.getUserGold(ses.getRoleid()) >= 500)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("散财500金砖");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("贺词:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(30);
           gpibean.setContent("今天心情好");
           ses.setAttribute("java_sancaitongzi", "今天心情好");
           gpibean.setP1(57);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(66);
           gpibean.setContent("散500金砖");
           gpibean.setAct_id(1344);
           gpibean.setP1(333);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的金砖不足500块,散财童子不能为您散财.");
         }
       } else {
         if (qr == 999)
         {
           if (SanGuoUtil.getAppname().equals("HYTC")) {
             if (nr.equals(""))
             {
               if (ses.getAttribute("java_sancaitongzi") != null)
               {
                 nr = String.valueOf(ses.getAttribute("java_sancaitongzi"));
               }
               else nr = null;
             }
             else
               nr = nr.trim();
           }
           else {
             nr = nr.trim();
           }
           if (TempLogic.getUserGold(ses.getRoleid()) >= 1000)
           {
             int r = Goods_Logic.do_SanCaiBoy_ForUser(ses.getRoleid(), 1, nr);
             ses.removeAttribute("java_sancaitongzi");
             if (r == 1)
             {
               flag = false;
               RequestProcess.sendMsgBox(rps, "恭喜您成功的散出了1000金砖.");
               return 2;
             }
 
             flag = false;
             RequestProcess.sendMsgBox(rps, "符合条件的玩家太少,欢迎稍后再来.");
             return 3;
           }
 
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的金砖不足1000块,散财童子不能为您散财.");
           return 3;
         }
 
         if (qr == 666)
         {
           if (SanGuoUtil.getAppname().equals("HYTC")) {
             if (nr.equals(""))
             {
               if (ses.getAttribute("java_sancaitongzi") != null)
               {
                 nr = String.valueOf(ses.getAttribute("java_sancaitongzi"));
               }
               else nr = null;
             }
             else
               nr = nr.trim();
           }
           else {
             nr = nr.trim();
           }
           if (TempLogic.getUserMoney(ses.getRoleid()) >= 100000)
           {
             int r = Goods_Logic.do_SanCaiBoy_ForUser(ses.getRoleid(), 2, nr);
             ses.removeAttribute("java_sancaitongzi");
             if (r == 1)
             {
               flag = false;
               RequestProcess.sendMsgBox(rps, "恭喜您成功的散出了10万银两");
               return 2;
             }
 
             flag = false;
             RequestProcess.sendMsgBox(rps, "符合条件的玩家太少,欢迎稍后再来");
             return 3;
           }
 
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的银两不足10万两,散财童子不能为您散财.");
           return 3;
         }
 
         if (qr == 333)
         {
           if (SanGuoUtil.getAppname().equals("HYTC")) {
             if (nr.equals(""))
             {
               if (ses.getAttribute("java_sancaitongzi") != null)
               {
                 nr = String.valueOf(ses.getAttribute("java_sancaitongzi"));
               }
               else nr = null;
             }
             else
               nr = nr.trim();
           }
           else {
             nr = nr.trim();
           }
           if (TempLogic.getUserGold(ses.getRoleid()) >= 500)
           {
             int r = Goods_Logic.do_SanCaiBoy_ForUser(ses.getRoleid(), 3, nr);
             ses.removeAttribute("java_sancaitongzi");
             if (r == 1)
             {
               flag = false;
               RequestProcess.sendMsgBox(rps, "恭喜您成功的散出了500金砖");
               return 2;
             }
 
             flag = false;
             RequestProcess.sendMsgBox(rps, "符合条件的玩家太少,欢迎稍后再来");
             return 3;
           }
 
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的金砖不足500块,散财童子不能为您散财.");
           return 3;
         }
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("选择要求散财童子为您散财的方式:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("散10万银两");
         gpibean.setAct_id(1344);
         gpibean.setP1(66);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("散500金砖");
         gpibean.setAct_id(1344);
         gpibean.setP1(33);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("散1000金砖");
         gpibean.setAct_id(1344);
         gpibean.setP1(99);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("获得奖励机会的条件是:级别在15级以上并且本次登录游戏在线30分钟以上的玩家");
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
 
   public static int send_ty_spy_index(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1345);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("千里眼");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (TempLogic.getUserGold(ses.getRoleid()) < 10)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您身上的金砖不足,无法使用千里眼查询其他玩家位置");
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("输入玩家名称或ID:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(20);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(66);
       gpibean.setContent("查询");
       gpibean.setAct_id(1368);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("用户可以在此查询某玩家的当前位置,每次支付10金砖,查到位置以后显示追踪选项,点追踪可以瞬移到目标地点");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_ty_spy_search(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     String name = req.getP_str1();
 
     if (name == null) name = "";
 
     name = Util.getFormatString(name);
     if ((RequestProcess.filter.containKeyword(name)) || (SanGuoUtil.checkFilter(name))) {
       RequestProcess.sendMsgBox(rps, "输入名称不合法");
       return 1;
     }
 
     boolean flag = true;
 
     gpPack.setPage_id(1368);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("千里眼");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     if (TempLogic.getUserGold(ses.getRoleid()) < 10) {
       gpPack.setRtn_act_id(0);
     }
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     UserRole ur = null;
 
     if (!name.equals(""))
     {
       ur = SpyLogic.search_Role(name);
     }
 
     if (ur == null)
     {
       if (name.equals(""))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您输入的名称或ID不合法,请返回重新输入.");
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "没有找到符合条件的用户");
       }
 
     }
     else if ((ur != null) && (!name.equals("")) && (ur.getId() == User.getRoleId(ses.getSid()))) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您不能对自己进行追踪");
     } else if (ur.getLvl() < 15) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您无法追踪15级以下玩家!");
     }
     else if (TempLogic.getUserGold(ses.getRoleid()) < 10)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "查找需要消费10金砖,您身上的金砖不足,无法使用查询其他玩家位置");
     }
     else
     {
       String ss_sid = SanGuoLogic.getSIDbyRoleID(ur.getId());
       if (ss_sid == null)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, ur.getName() + "(ID:" + ur.getId() + ")不在线或刚刚上线,暂时追踪不到他的消息,无功不受禄本次打探免费!");
       }
       else
       {
         SiteBean ss_site = User.getUserCurSite(ss_sid);
         if (ss_site == null) {
           flag = false;
           RequestProcess.sendMsgBox(rps, ur.getName() + "(ID:" + ur.getId() + ")不在线或刚刚上线,暂时追踪不到他的消息,无功不受禄本次打探免费!");
         }
         else
         {
           TempLogic.userAddGold(ses.getRoleid(), -10, 50, 0, 0);
 
           if (ss_site.existBank())
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("搜索的玩家在城中,当他离开城市时我将提醒您");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             SpyLogic.addGZ(ur.getId(), ses.getRoleid());
           }
 
           if (ss_site.getId() != 34) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("查到" + ur.getName() + "(ID:" + ur.getId() + ")目前在" + ss_site.getName() + "(已消费10金砖),您是否进行追踪?");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           } else {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("查到" + ur.getName() + "(ID:" + ur.getId() + ")目前在" + ss_site.getName() + "(已消费10金砖)");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(57);
             gpibean.setContent("好的,我已经知道了.");
             gpibean.setAct_id(1345);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
           if (ss_site.getId() != 34)
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(66);
             gpibean.setContent("确定");
             gpibean.setAct_id(1369);
             gpibean.setP1(ss_site.getId() * 8);
             gpibean.setP2(ur.getLvl());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(66);
             gpibean.setContent("取消");
             gpibean.setAct_id(1345);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         }
 
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_ty_spy_transfer(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int nr = req.getP1();
     int lvl = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1369);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("千里眼");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     int siteid = nr / 8;
     VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
     if (lvl < 15) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您无法追踪15级以下玩家!");
       return 2;
     }if (SiteLogic.getSiteLevel(siteid) > User.getLvl(ses.getSid()))
     {
       if (((vip == null) || ((vip != null) && (vip.getLevel() < 1) && (vip.getLevel() >= 0) && (SiteLogic.getSiteLevel(siteid) > 20))) && 
         ((vip == null) || ((vip != null) && (vip.getLevel() < 3) && (vip.getLevel() >= 1) && (SiteLogic.getSiteLevel(siteid) > 30))) && 
         ((vip == null) || ((vip != null) && (vip.getLevel() < 5) && (vip.getLevel() >= 3) && (SiteLogic.getSiteLevel(siteid) > 40))) && (
         (vip == null) || ((vip != null) && (vip.getLevel() >= 5) && (SiteLogic.getSiteLevel(siteid) > 50)))) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的级别不能进入对方所在场景,无法进行追踪,快去努力升级吧!");
         return 2; } 
     }if ((siteid == 16) && (User.getLvl(ses.getSid()) < 28) && ((vip == null) || ((vip != null) && (vip.getLevel() < 1)))) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您还没有达到28级无法追踪至宝象国");
       return 2;
     }
     if ((siteid == 18) && (User.getLvl(ses.getSid()) < 45) && ((vip == null) || ((vip != null) && (vip.getLevel() < 5)))) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您还没有达到45级无法追踪至乌鸡国");
       return 2;
     }
     if ((siteid == 69) && (User.getLvl(ses.getSid()) < 70)) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您还没有达到70级无法追踪至女儿国");
       return 2;
     }if ((siteid == 44) && (User.getLvl(ses.getSid()) < 30)) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您还没有达到30级无法追踪至花果山后山");
       return 2;
     }
     if (siteid != 34)
     {
       SiteLogic.setUserCurSite(ses.getSid(), siteid);
 
       SiteLogic.routeEnterSiteUser(ses.getSid(), ses.getRoleid(), 
         User.getUserCurSiteId(ses.getSid()));
 
       SiteLogic.routeExitSiteUser(ses.getRoleid(), site.getId());
 
       SiteLogic.clearSiteUserShowList(ses.getRoleid());
     }
 
     flag = false;
     RequestProcess.send_to_site(req, rps, ses, site);
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_ty_mate_name(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     boolean flag = true;
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     String name = "";
 
     gpPack.setPage_id(13420);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("结拜");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SiteBean site = User.getUserCurSite(ses.getSid());
     MateMemBean mmb = null;
 
     MyGoodsBean bean = Goods_Logic.getMyGoods(ses.getRoleid(), 75);
     if ((bean == null) || (bean.getNum() + bean.getBd_num() <= 0)) {
       RequestProcess.sendMsgBox(rps, "您没有祭坛，请到云游商人处购买");
       return 1;
     }
     int type = 0;
     if (bean.getBd_num() > 0) {
       BdSilverLogic.userAddBinDingGoods(ses.getRoleid(), 75, -1, 2);
       type = 99;
     } else {
       Goods_Logic.userAddGoods(ses.getRoleid(), 75, -1, 2);
     }
     if (site.existTaoyuan())
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("请输入结拜称号2-4个字：");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent("");
       gpibean.setP1(20);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(66);
       gpibean.setContent("确定");
       gpibean.setAct_id(13421);
       gpibean.setP1(type);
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
 
   public static int send_ty_mate_name_search(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     String name = req.getP_str1();
 
     if (name == null) {
       name = "";
     }
 
     name = Util.getFormatString(name);
     if ((RequestProcess.filter.containKeyword(name)) || (SanGuoUtil.checkFilter(name))) {
       RequestProcess.sendMsgBox(rps, "输入名称不合法");
       return 1;
     }
 
     String filterName = RequestProcess.filter.filterText(name);
     boolean flag = true;
     int id = 0;
 
     gpPack.setPage_id(13421);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("结拜");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     SiteBean site = User.getUserCurSite(ses.getSid());
     MateMemBean mmb = null;
     UserRole ur = null;
     if (!name.equals(""))
     {
       ur = SpyLogic.search_Role(name);
     }
     if (site.existTaoyuan())
     {
       if (name.equals(""))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您输入的名称不能为空,请返回重新输入.");
       }
       else if (MateDAO.isMateNameExist(name)) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您输入的名称已存在,请返回重新输入.");
       }
       else if (!name.equals(filterName)) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您输入的名称不合法,请返回重新输入.");
       }
       else if (name.length() > 4) {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您输入的名称过长,请返回重新输入.");
       }
       else if (name.length() < 2)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您输入的名称过短,请返回重新输入.");
       }
       else
       {
         mmb = MateLogic.getMateMemBeanByUserID(ses.getRoleid());
         if (mmb != null)
         {
           if ((mmb.getCreateUser() == ses.getRoleid()) && (mmb.getState() == 0) && (mmb.getSite() == site.getId()))
           {
             id = mmb.getMate_id();
           }
           else
           {
             req.setP1(6);
             send_ty_mate_error(req, rps, ses);
             return 3;
           }
         }
         else
         {
           int r = MateLogic.create_Mate(ses.getRoleid(), site.getId(), name, req.getP1());
           if (r == -1)
           {
             req.setP1(1);
             send_ty_mate_error(req, rps, ses);
             return 3;
           }
           if (r == -9)
           {
             req.setP1(9);
             send_ty_mate_error(req, rps, ses);
             return 3;
           }
 
           id = r;
           mmb = MateLogic.getMateMemBeanByUserID(ses.getRoleid());
 
           if (site.existTaoyuan()) {
             req.setP1(id);
             req.setP2(5);
             send_ty_mate(req, rps, ses);
             return 1;
           }
 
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
 
   public static int send_ty_xa(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1346);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("摆设祭坛");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     if (site.existTaoyuan())
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("摆设祭坛后，可邀请友好度大于1000的好友结拜为兄弟！");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (MateLogic.getMateMemBeanByUserID(ses.getRoleid()) == null)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("摆设祭坛");
         gpibean.setAct_id(13420);
         gpibean.setP2(5);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         int m_site = MateLogic.getMateMemBeanByUserID(ses.getRoleid()).getSite();
         SiteBean siteInfo = SiteLogic.getSiteInfo(m_site);
         String tmp_s = "(进行中)";
         if (siteInfo != null)
         {
           tmp_s = "('" + siteInfo.getName() + "'进行中)";
         }
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("义结金兰" + tmp_s);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("虽生为异姓，既结为兄弟，则同心协力，");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("除暴安良，救困扶危，上报国家，下安黎庶。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("不求同年同月同日生，只愿同年同月同日死。");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("皇天后土，实鉴此心，背义忘恩，天人共戮！");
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
 
   public static int send_ty_mate_sel_player(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int uid = req.getP2();
     int qr = req.getP3();
 
     boolean flag = true;
 
     gpPack.setPage_id(1363);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("结拜");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     MateMemBean mmb = MateLogic.getMateMemBeanByUserID(ses.getRoleid());
 
     if ((mmb != null) && (qr == 9) && (uid > 0))
     {
       if (MateLogic.checkFrd(ses.getRoleid(), uid))
       {
         ChatLogic.addPrivateChat(1000, "系统", uid, "", "您的好友" + User.getRoleName(ses.getSid()) + "正在" + site.getName() + "唐太宗发起结拜,邀请您参与他的结拜");
         MateLogic.addYQ(mmb.getMate_id(), uid, site.getId());
         req.setP1(uid);
         req.setP2(mmb.getMate_id());
         return 2;
       }
 
     }
 
     if (site.existTaoyuan())
     {
       if ((mmb != null) && (mmb.getState() == 0) && (mmb.getSite() == site.getId()))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("=选择要结拜的好友=");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         ArrayList list = MateLogic.getFrdByUser(ses.getRoleid());
 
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
           gpibean.setType(66);
           gpibean.setContent("更多");
           gpibean.setAct_id(1363);
           gpibean.setP1(id);
           gpibean.setP2(uid);
           gpibean.setP3(qr);
           gpibean.setP5(pageid + 1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         int pAGE_COUNT = 100;
         int start = pAGE_COUNT * pageid;
 
         if (list.size() == 0)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "目前你与所有好友的友好度都未达到1000,没有可结拜的好友");
         }
         else
         {
           int i = start;
           do {
             UserRole bean = (UserRole)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName());
             gpibean.setAct_id(780);
             gpibean.setP1(bean.getId());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(66);
             gpibean.setContent("选择");
             gpibean.setAct_id(1363);
             gpibean.setP2(bean.getId());
             gpibean.setP3(9);
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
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
 
   public static int send_ty_marry_sel_qh(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1364);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("完婚");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     if (site.existTaoyuan())
     {
       if (User.getRoleSpouse(ses.getSid()) == 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("=选择向您求婚的对象=");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         ArrayList list = MarryLogic.getMarryInfoByQH(ses.getRoleid());
 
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
           gpibean.setType(66);
           gpibean.setContent("更多");
           gpibean.setAct_id(1364);
           gpibean.setP5(pageid + 1);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
 
         int pAGE_COUNT = 100;
         int start = pAGE_COUNT * pageid;
 
         if (list.size() == 0)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "目前没有向您求婚的好友");
         }
         else
         {
           int i = start;
           do {
             MarryBean bean = (MarryBean)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getUser_name());
             gpibean.setAct_id(780);
             gpibean.setP1(bean.getUser_id());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(66);
             gpibean.setContent("完婚");
             gpibean.setAct_id(1371);
             gpibean.setP1(bean.getUser_id());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
         }
 
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您已结婚");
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
 
   public static int send_ty_marry_sel(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int uid = req.getP1();
 
     int qr = req.getP2();
 
     boolean flag = true;
 
     int min_hyd = 2000;
 
     gpPack.setPage_id(1365);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("结婚");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     int r = 0;
 
     if ((qr == 9) && (uid > 0) && (User.getRoleSpouse(ses.getSid()) == 0))
     {
       UserInfo aa = SanGuoLogic.getMyFriend(ses.getRoleid(), uid);
 
       if ((aa != null) && (aa.getHyd() >= min_hyd))
       {
         if (!SanGuoLogic.isMyMate(ses.getRoleid(), uid))
         {
           if ((SchoolLogic.getUserTeacher(ses.getRoleid()) != uid) && (SchoolLogic.getUserTeacher(uid) != ses.getRoleid()))
           {
             ChatLogic.addPrivateChat(1000, "系统", uid, "", "您的好友" + User.getRoleName(ses.getSid()) + "在" + site.getName() + "翠兰处向您求婚.");
             r = MarryLogic.addYQ(ses.getRoleid(), uid, site.getId());
           }
           else
           {
             r = -12;
           }
         }
         else
         {
           r = -11;
         }
       }
       else
       {
         r = -5;
       }
     }
 
     if (site.existTaoyuan())
     {
       if (qr == 9)
       {
         if (r == -5)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "双方友好度不够,需达到" + min_hyd + "才可成亲,您可到云游商人购买鲜花使用来增加双方友好度.");
         }
         else if (r == -7)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您必须拥有一处住房才能发起求婚");
         }
         else if (r == -11)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "要发起求婚请先解除与她的结拜关系.");
         }
         else if (r == -12)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "要发起求婚请先解除与她的师徒关系.");
         }
         else if (r == -9)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "已发送求婚信息,请等待对方同意");
           RequestProcess.sendCancelQRTN(rps);
           return 1;
         }
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("您可以向友好度2000以上的异性好友求婚");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("选择要向哪位好友求婚");
         gpibean.setAct_id(13650);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("祝福新人贺千番 ");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("满堂笑语友朋欢");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("好意换得蝴蝶梦");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("红颜君子永相伴");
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
 
   public static int choose_friend_marry_sel(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int uid = req.getP1();
 
     int qr = req.getP2();
 
     boolean flag = true;
 
     int min_hyd = 2000;
 
     gpPack.setPage_id(13650);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("选择好友");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1365);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     int r = 0;
 
     if ((qr == 9) && (uid > 0) && (User.getRoleSpouse(ses.getSid()) == 0))
     {
       UserInfo aa = SanGuoLogic.getMyFriend(ses.getRoleid(), uid);
 
       if ((aa != null) && (aa.getHyd() >= min_hyd))
       {
         if (!SanGuoLogic.isMyMate(ses.getRoleid(), uid))
         {
           if ((SchoolLogic.getUserTeacher(ses.getRoleid()) != uid) && (SchoolLogic.getUserTeacher(uid) != ses.getRoleid()))
           {
             ChatLogic.addPrivateChat(1000, "系统", uid, "", "您的好友" + User.getRoleName(ses.getSid()) + "在" + site.getName() + "桃园向您求婚.");
             r = MarryLogic.addYQ(ses.getRoleid(), uid, site.getId());
           }
           else
           {
             r = -12;
           }
         }
         else
         {
           r = -11;
         }
       }
       else
       {
         r = -5;
       }
     }
 
     if (site.existTaoyuan())
     {
       if (qr == 9)
       {
         if (r == -5)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "双方友好度不够,需达到" + min_hyd + "才可成亲,您可到云游商人购买鲜花使用来增加双方友好度.");
         }
         else if (r == -7)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您必须拥有一处住房才能发起求婚");
         }
         else if (r == -11)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "要发起求婚请先解除与她的结拜关系.");
         }
         else if (r == -12)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "要发起求婚请先解除与她的师徒关系.");
         }
         else if (r == -9)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试.");
         }
         else
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "已发送求婚信息,请等待对方同意");
           RequestProcess.sendCancelQRTN(rps);
           return 1;
         }
 
       }
       else if (User.getRoleSpouse(ses.getSid()) == 0)
       {
         ArrayList list = MarryLogic.getMyAllOnlinFriendCanMarry(ses.getRoleid(), User.getSex(ses.getSid()));
 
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
         if (N > 1)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("更多");
           gpibean.setIs_NewLine(1);
 
           gpibean.setAct_id(13650);
           gpibean.setP5(pageid + 1);
 
           gpPack.list.add(gpibean);
         }
 
         int pAGE_COUNT = 100;
         int start = pAGE_COUNT * pageid;
 
         if (list.size() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("您目前没有可结婚的在线好友");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else
         {
           int i = start;
           do {
             UserRole bean = (UserRole)list.get(i);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName() + "(" + bean.getExp() + ")");
             gpibean.setIs_NewLine(1);
             gpibean.setAct_id(780);
             gpibean.setP1(bean.getId());
             gpPack.list.add(gpibean);
 
             if (bean.getExp() >= 2000) {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(62);
               gpibean.setContent("选择");
               gpibean.setIs_NewLine(0);
               gpibean.setAct_id(13650);
               gpibean.setP1(bean.getId());
               gpibean.setP2(9);
               gpPack.list.add(gpibean);
             }
             i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
         }
 
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您已结婚");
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
 
   public static int send_ty_marry_lh(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1366);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("离婚");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     if (site.existTaoyuan())
     {
       if (User.getRoleSpouse(ses.getSid()) != 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("请选择离婚方式");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("协议离婚:您与配偶都同意离婚采用此方式,需支付10000两离婚费用.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("强制离婚：如配偶不同意离婚则采用此方式进行单方面的强制离婚,需支付100000两费用.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("协议离婚");
         gpibean.setAct_id(1372);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(1万两)");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("强制离婚");
         gpibean.setAct_id(1373);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("(10万两)");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您目前还没有结婚");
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
 
   public static int send_ty_marry_cancel(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int qr = req.getP1();
     boolean flag = true;
 
     gpPack.setPage_id(1367);
 
     gpPack.setPage_type(2);
 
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
 
     MarryBean mb = MarryLogic.getMarryInfoByUser(ses.getRoleid());
 
     int r = 0;
     if ((mb != null) && (qr == 9))
     {
       r = MarryLogic.cancelYQ(mb);
     }
 
     if (site.existTaoyuan())
     {
       if (mb != null)
       {
         if (qr == 0)
         {
           String str = "";
           str = "您确定要取消向" + mb.getMarry_user_name() + "的求婚!";
           flag = false;
           RequestProcess.sendMsgBox_Sel(rps, str, "确定", 1367, 9, 0, 0, 0, 0);
         }
         else if (qr == 9)
         {
           if (r == 1)
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "您已取消向" + mb.getMarry_user_name() + "的求婚!");
             RequestProcess.sendCancelQRTN(rps);
             return 1;
           }
           if (r == -9)
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
           }
           RequestProcess.sendCancelQRTN(rps);
           return 1;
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
 
   public static int send_ty_mate_yqqr(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int uid = req.getP1();
 
     int id = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1370);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(1342);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
     if (site.existTaoyuan())
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "邀请已发送,请等待对方加入!");
 
       MateMemBean mmb = null;
       mmb = MateLogic.getMateMemBeanByUserID(ses.getRoleid());
       if (mmb != null) {
         req.setP1(mmb.getMate_id());
         req.setP2(5);
         req.setP3(0);
         req.setP4(0);
         req.setP5(0);
         send_ty_mate(req, rps, ses);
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
 
   public static int send_ty_marry_do(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int qr = req.getP2();
     boolean flag = true;
 
     gpPack.setPage_id(1371);
 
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
     MarryBean mb = MarryLogic.getMarryInfoByUser(id);
     int r = 0;
     if ((mb != null) && (qr == 9) && (mb.getMarry_user_id() == ses.getRoleid()) && (User.getRoleSpouse(ses.getSid()) == 0) && (User.getSex(ses.getSid()) != RoleDAO.getUserRole(mb.getUser_id()).getSex()))
     {
       r = MarryLogic.do_Mary(mb);
     }
 
     if (site.existTaoyuan())
     {
       if ((mb == null) || (mb.getMarry_user_id() != ses.getRoleid()))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "求婚不存在");
       }
       else if (SanGuoLogic.isMyMate(ses.getRoleid(), mb.getUser_id()))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您与" + mb.getUser_name() + "已是结拜关系,不能再结婚");
       }
       else if ((SchoolLogic.getUserTeacher(ses.getRoleid()) == mb.getUser_id()) || (SchoolLogic.getUserTeacher(mb.getUser_id()) == ses.getRoleid()))
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您与" + mb.getUser_name() + "已是师徒关系,不能再结婚");
       } else if (User.getSex(ses.getSid()) == RoleDAO.getUserRole(mb.getUser_id()).getSex())
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您与" + mb.getUser_name() + "是同性,不能结婚");
       }
       else if (User.getRoleSpouse(ses.getSid()) != 0)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您已接受了" + mb.getUser_name() + "的求婚,恭喜您与" + mb.getUser_name() + "喜结连理");
         RequestProcess.sendCancelQRTN(rps);
       }
       else if (qr != -9)
       {
         flag = false;
         String str = "您确定同意" + mb.getUser_name() + "的求婚吗?";
         RequestProcess.sendMsgBox_Sel(rps, str, "确定", 1371, id, 9, 0, 0, 0);
       }
       else
       {
         if (r == 1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您已与" + mb.getUser_name() + "喜结良缘");
         }
         else if (r == -9)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
         }
         RequestProcess.sendCancelQRTN(rps);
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
 
   public static int send_ty_marry_xylh_sq(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     boolean flag = true;
 
     gpPack.setPage_id(1372);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("桃园");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     int r = 0;
     UserRole m_role = User.loadUserRole(User.getRoleSpouse(ses.getSid()));
     UserRole u_role = User.getUserManagerCache(ses.getSid()).getUserRole();
 
     if (TempLogic.getUserMoney(ses.getRoleid()) < 10000)
     {
       r = -2;
     }
     else
     {
       r = MarryLogic.do_xylh(u_role, m_role);
     }
     if (site.existTaoyuan())
     {
       if (User.getRoleSpouse(ses.getSid()) != 0)
       {
         if (r == 1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "离婚申请成功发送");
         }
         else if (r == -2)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您的银两不足,无法与她协议离婚");
         }
         else if (r == -3)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您现在没有配偶,不能提交协议离婚");
         }
         else if (r == -5)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您已提出了协议离婚请等待配偶处理");
         }
         else if (r == -9)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
         }
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您目前还没有结婚");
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
 
   public static int send_ty_marry_qzlh_sq(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1373);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("桃园");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     int r = 0;
 
     UserRole m_role = User.loadUserRole(User.getRoleSpouse(ses.getSid()));
     UserRole u_role = User.getUserManagerCache(ses.getSid()).getUserRole();
 
     if (TempLogic.getUserMoney(ses.getRoleid()) < 100000)
     {
       r = -2;
     }
     else
     {
       r = MarryLogic.do_qzlh(u_role, m_role);
     }
     if (site.existTaoyuan())
     {
       if (r == 1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您与" + m_role.getName() + "解除了婚姻您恢复了自由身");
       }
       else if (r == -2)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您的银两不足,无法强制离婚");
       }
       else if (r == -3)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您现在没有配偶,不能强制离婚");
       }
       else if (r == -9)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
       }
       return 1;
     }
 
     flag = false;
 
     RequestProcess.send_to_site(req, rps, ses, site);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_ty_mate_quit(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int qr = req.getP2();
 
     boolean flag = true;
 
     gpPack.setPage_id(1035);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(780);
 
     gpPack.setRtn_p1(id);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MateMemBean mmb = MateLogic.getMateMemBeanByUserID(ses.getRoleid());
 
     int r = 0;
     if (mmb != null)
     {
       if (qr == 9)
       {
         r = MateLogic.memQuit(mmb.getMate_id(), ses.getRoleid());
       }
     }
 
     if (mmb == null)
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您目前还没有结拜");
     }
     else if (qr == 9)
     {
       if (r == 1)
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "您已解除结义关系");
         RequestProcess.sendCancelQRTN(rps);
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
       }
 
     }
     else
     {
       ArrayList list = MateLogic.getMateMemList(mmb.getMate_id());
 
       if (list.size() > 1)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("如果您选择解除结义其他义兄弟会收到信息提示,如其他人谅解您则不会受到惩罚.");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("解除");
         gpibean.setAct_id(1035);
         gpibean.setP1(id);
         gpibean.setP2(9);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("算了");
         gpibean.setAct_id(780);
         gpibean.setP1(id);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("是否要解除结拜?");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(66);
         gpibean.setContent("解除");
         gpibean.setAct_id(1035);
         gpibean.setP2(9);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static void send_ty_mate_error(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int type = req.getP1();
 
     switch (type)
     {
     case 1:
       RequestProcess.sendMsgBox(rps, "您的香案不足");
       break;
     case 9:
       RequestProcess.sendMsgBox(rps, "系统忙,请稍后再试");
       break;
     case 6:
       RequestProcess.sendMsgBox(rps, "您已参加了其他结拜");
       break;
     case 11:
       RequestProcess.sendMsgBox(rps, "您不能参与这个结拜");
       break;
     case 20:
       RequestProcess.sendMsgBox(rps, "此结拜已经开始，不能加入");
       break;
     case 16:
       RequestProcess.sendMsgBox(rps, "结拜不存在");
       break;
     case 23:
       RequestProcess.sendMsgBox(rps, "您已成功退出此结拜");
       break;
     case 13:
       RequestProcess.sendMsgBox(rps, "您已终止了此结拜");
       break;
     case 26:
       RequestProcess.sendMsgBox(rps, "结拜人数不得低于2人超于5人");
       break;
     case 31:
       RequestProcess.sendMsgBox(rps, "您不能与配偶结拜.");
       break;
     case 32:
       RequestProcess.sendMsgBox(rps, "您不能参与这个结拜,请先解除与结拜者的师徒关系.");
     }
   }
 
   public static int semd_ty_marry_xylh_tp(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     int qr = req.getP1();
 
     gpPack.setPage_id(0);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(9);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     int r = 0;
     boolean hastp = false;
     if (User.getRoleSpouse(ses.getSid()) == 0)
     {
       hastp = true;
       r = 1;
       UserHeadInfo.cleearInfo(ses.getRoleid());
     }
     else
     {
       UserRole m_role = User.loadUserRole(User.getRoleSpouse(ses.getSid()));
       UserRole u_role = User.getUserManagerCache(ses.getSid()).getUserRole();
 
       if (MarryDAO.has_xylh(m_role.getId()))
       {
         hastp = true;
 
         if (qr == 9)
         {
           r = MarryLogic.do_xylh_ty(u_role, m_role);
           UserHeadInfo.cleearInfo(ses.getRoleid());
         }
         else if (qr == 1)
         {
           r = MarryLogic.do_xylh_fj(u_role, m_role);
           UserHeadInfo.cleearInfo(ses.getRoleid());
         }
       }
     }
     if (hastp)
     {
       if (r == 0)
       {
         RequestProcess.sendMsgBox(rps, "对方的协议离婚申请已过期");
       }
       else if (r == 1)
       {
         if (qr == 9)
         {
           RequestProcess.sendMsgBox(rps, "您同意了协议离婚,婚姻关系已解除,恭喜您恢复了自由身");
         }
         else if (qr == 1)
         {
           RequestProcess.sendMsgBox(rps, "您反对请求已提交,此协议离婚失效");
         }
       }
       else if (r == -3)
       {
         RequestProcess.sendMsgBox(rps, "您现在没有配偶,不能提交协议离婚投票");
       }
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "没有离婚申请");
     }
     return 1;
   }
 
   public static int semd_ty_mate_quit_tp(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int uid = req.getP1();
     int mid = req.getP2();
     int type = req.getP3();
 
     SiteBean site = User.getUserCurSite(ses.getSid());
 
     int r = 0;
 
     if (MateLogic.getFDQuitCount(mid, uid) >= 0)
     {
       r = MateLogic.do_Quit_TP(mid, ses.getRoleid(), uid, type);
     }
     else
     {
       r = -5;
     }
     UserHeadInfo.cleearInfo(ses.getRoleid());
 
     if (r == 1)
     {
       RequestProcess.sendMsgBox(rps, "您的表态成功提交");
     }
     else if (r == -5)
     {
       RequestProcess.sendMsgBox(rps, "退出结拜信息已过期");
     }
     else if (r == -6)
     {
       RequestProcess.sendMsgBox(rps, "您之前已经表态,不能重复提交");
     }
     else
     {
       RequestProcess.sendMsgBox(rps, "系统忙请稍后再试");
     }
     RequestProcess.send_to_site(req, rps, ses, site);
     return 1;
   }
 
   public static int send_ty_modify_birthday(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
     int result = req.getP1();
 
     gpPack.setPage_id(1377);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("更改生辰");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(0);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (result == 1) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "输入生日不能为空");
     } else if (result == 2) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "请输入4位长度的月份和日期");
     } else if (result == 3) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "请输入正确的月份");
     } else if (result == 4) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "请输入正确的日期");
     }
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("  将西游生日设置成对自己有非凡意义的那天吧,明年您生日之际我们将有豪礼相送");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("生日修改说明");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(10);
     gpibean.setContent("  凡西游玩家都有一次修改自己生日的机会,修改成功后,我们将在明年您生日的时候送上祝福礼包,如果您没有修改生日,我们将默认您进入三国的那一天为您的生日,那一天您也会收到我们送出的生日祝福礼包");
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(12);
     gpibean.setContent("输入您新的生日(格式：1221,前两位为月份,后两位为日期)");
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
     gpibean.setContent("确认设置");
     gpibean.setAct_id(1378);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_ty_modify_birthday_handle(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     String birthday = req.getP_str1();
 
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
 
     if (flag1) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestTy
 * JD-Core Version:    0.6.2
 */