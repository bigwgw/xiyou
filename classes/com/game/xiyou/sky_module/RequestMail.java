 package com.game.xiyou.sky_module;
 
 import com.game.xiyou.Constant;
 import com.game.xiyou.SanGuoUtil;
 import com.game.xiyou.bean.Arming_Bean;
 import com.game.xiyou.bean.Attachment;
 import com.game.xiyou.bean.CortegeBean;
 import com.game.xiyou.bean.CortegeCimelia;
 import com.game.xiyou.bean.Goods_Bean;
 import com.game.xiyou.bean.MailBean;
 import com.game.xiyou.bean.MyGoodsBean;
 import com.game.xiyou.bean.NpcSort;
 import com.game.xiyou.bean.Role;
 import com.game.xiyou.bean.StoneBean;
 import com.game.xiyou.bean.UserRole;
 import com.game.xiyou.bean.UserSkill;
 import com.game.xiyou.bean.VipRoleInfo;
 import com.game.xiyou.db.BankDAO;
 import com.game.xiyou.db.LockDAO;
 import com.game.xiyou.db.MailDAO;
 import com.game.xiyou.fight.SkillEffect;
 import com.game.xiyou.logic.ArmingLogic;
 import com.game.xiyou.logic.CortegeArmingLogic;
 import com.game.xiyou.logic.CortegeLogic;
 import com.game.xiyou.logic.Formulary;
 import com.game.xiyou.logic.GoodsTradeLogic;
 import com.game.xiyou.logic.Goods_Logic;
 import com.game.xiyou.logic.LockLogic;
 import com.game.xiyou.logic.MailLogic;
 import com.game.xiyou.logic.NPCLogic;
 import com.game.xiyou.logic.RoleLogic;
 import com.game.xiyou.logic.SkillLogic;
 import com.game.xiyou.logic.User;
 import com.game.xiyou.logic.VipLogic;
 import com.game.xiyou.manager.Session;
 import com.game.xiyou.mtk.bean.GLN_List_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.GLN_Page_Item_Bean;
 import com.game.xiyou.mtk.bean.ReqListBean;
 import com.game.xiyou.mtk.logic.MTK_Logic;
 import com.game.xiyou.sky_module.pack.GLN_Head_Page_Pack;
 import com.game.xiyou.sky_module.pack.GLN_Page_Pack;
 import com.game.xiyou.sky_module.pack.Special_Other_User_Info;
 import com.sjgo5.forum.Util;
 import com.sjgo5.forum.bean.UserBean;
 import com.skymobi.keyword.KeywordFilter;
 import java.io.PrintStream;
 import java.util.ArrayList;
 import java.util.Enumeration;
 import java.util.HashMap;
 import java.util.List;
 import java.util.Map;
 
 public class RequestMail
 {
   public static int send_mail_index(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
 
     gpPack.setPage_id(1170);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("邮包");
 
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
     if ((req.getP1() > 4) || (req.getP1() < 1)) {
       req.setP1(1);
     }
 
     gpPack.setPage_tab(req.getP1());
 
     gpPack.list = RequestTab.mail_tab(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_mail_maillist(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     int typeid = req.getP1();
     int act1 = req.getP2();
     int mailid = req.getP3();
     String act = null;
     if (act1 == 1)
     {
       act = "delete";
     }
     if (act1 == 2)
     {
       act = "deleteall";
     }
 
     String deleteword = "";
     int count = 0;
     ArrayList list = null;
     switch (typeid)
     {
     case 0:
       if (act != null) {
         if (act.equals("delete"))
           MailLogic.deleteReciveMail(mailid, ses.getRoleid());
         else if (act.equals("deleteall")) {
           MailLogic.deleteAllUnReadMail(ses.getRoleid());
         }
 
       }
 
       break;
     case 1:
       if (act != null) {
         if (act.equals("delete"))
           MailLogic.deleteReciveMail(mailid, ses.getRoleid());
         else if (act.equals("deleteall")) {
           MailLogic.deleteAllReadedMail(ses.getRoleid());
         }
 
       }
 
       break;
     case 2:
       if (act != null) {
         if (act.equals("delete"))
           MailLogic.deleteSendMail(ses.getSid(), mailid);
         else if (act.equals("deleteall")) {
           MailLogic.deleteAllSendedMail(ses.getSid());
         }
 
       }
 
       break;
     case 3:
     }
 
     return send_mail_index(req, rps, ses);
   }
 
   public static int send_mail2_sendmail(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     String touser = String.valueOf(req.getP1());
 
     int act1 = req.getP2();
     int thingtype = req.getP3();
     int thingid = req.getP4();
 
     int type = req.getP5();
     int sell_money = 0;
 
     String act = null;
     if (act1 == 1) {
       act = "delete";
     }
     boolean flag = true;
 
     gpPack.setPage_id(1025);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("发送邮包");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1170);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MailBean bean = (MailBean)ses.getAttribute("mailinfo");
     if ((type == 1) && 
       (bean != null)) {
       bean.setTouser("");
       bean.setCount("");
       bean.setContent("");
 
       if (bean.getAttachment() != null) {
         bean.cleareAttachment();
       }
 
     }
 
     if ((act != null) && 
       (act.equals("delete")) && (bean != null)) {
       bean.deleteAttachment(thingtype, thingid);
       bean.setTouser(req.getP_str1());
       bean.setCount(req.getP_str2());
       bean.setContent(req.getP_str3());
     }
 
     VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
     if ((ses.getRoleid() == 1001) || (ses.getRoleid() == 1078) || 
       ((req.getCid() != 357) && (req.getCid() != 907) && (req.getCid() != 917) && 
       (req.getCid() != 927) && (req.getCid() != 937) && (vip != null) && (vip.getLevel() >= 3)) || (
       ((req.getCid() == 357) || (req.getCid() == 907) || (req.getCid() == 917) || 
       (req.getCid() == 927) || (req.getCid() == 937)) && (vip != null) && (vip.getLevel() >= 3)))
     {
       if (!touser.equals("0"))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("收件人ID或昵称:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(30);
         gpibean.setContent(touser);
         gpibean.setP1(8);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else if ((bean != null) && (bean.getTouser() != null) && (bean.getTouser().length() > 0))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("收件人ID或昵称:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(30);
         gpibean.setContent(bean.getTouser());
         gpibean.setP1(8);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("收件人ID或昵称:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(30);
         gpibean.setContent("");
         gpibean.setP1(8);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("邮寄物品");
       gpibean.setAct_id(1172);
 
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("赠送银两");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(35);
       gpibean.setContent(bean != null ? bean.getCount() : "");
       gpibean.setP1(6);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("附加信息");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(30);
       gpibean.setContent(bean != null ? bean.getContent() : "");
       gpibean.setP1(50);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if ((bean != null) && (bean.getAttachCount() > 0))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("==附件列表==");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         for (Enumeration e = bean.getAttachment(); e.hasMoreElements(); ) {
           Attachment attach = (Attachment)e.nextElement();
           switch (attach.getThingtype()) {
           case 0:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(attach.getNum() + attach.getName());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
             break;
           case 1:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(attach.getName());
             gpibean.setAct_id(1173);
             gpibean.setP1(attach.getThingid());
             gpibean.setP2(3);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(" + attach.getNum() + ")");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(提取需" + attach.getMoney() + "银两)");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
             sell_money += attach.getMoney();
 
             break;
           case 2:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(attach.getName());
             gpibean.setAct_id(1174);
             gpibean.setP1(attach.getThingid());
             gpibean.setP2(1);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(" + attach.getNum() + ")");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(提取需" + attach.getMoney() + "银两)");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
             sell_money += attach.getMoney();
 
             break;
           case 3:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(attach.getName());
             gpibean.setAct_id(1187);
             gpibean.setP1(attach.getThingid());
             gpibean.setP3(1);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(" + attach.getNum() + ")");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(提取需" + attach.getMoney() + "银两)");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
             sell_money += attach.getMoney();
 
             break;
           case 5:
             StoneBean stonebean = ArmingLogic.getStoneBeanByID(attach.getThingid());
             if (stonebean != null)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent(stonebean.getLevel() + "级" + attach.getName());
               gpibean.setAct_id(1175);
               gpibean.setP1(attach.getThingid());
               gpibean.setP2(1);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("(提取需" + attach.getMoney() + "银两)");
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
               sell_money += attach.getMoney();
             }
 
             break;
           case 4:
           }
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("    ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("删除");
           gpibean.setAct_id(1025);
           gpibean.setP2(1);
           gpibean.setP3(attach.getThingtype());
           gpibean.setP4(attach.getThingid());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("邮包无附件");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("确定发送");
       gpibean.setAct_id(1176);
 
       gpibean.setP4(sell_money);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "非VIP3及以上玩家,无法发送邮件.");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
 
     return 1;
   }
 
   public static int send_mail2_selectgoods(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Head_Page_Pack gpPack = new GLN_Head_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     GLN_List_Page_Item_Bean bean = new GLN_List_Page_Item_Bean();
 
     String touser = req.getP_str1();
     String count = req.getP_str2();
     String content = req.getP_str3();
 
     gpPack.setPage_id(1172);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("物品");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
     gpPack.setPage_tab(1);
     gpPack.setPage_action(1);
 
     gpPack.setRtn_act_id(1170);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MailBean mailbean = (MailBean)ses.getAttribute("mailinfo");
     if (mailbean == null) {
       mailbean = new MailBean(touser, count, content);
       ses.setAttribute("mailinfo", mailbean);
     } else if ((touser != null) && (touser.length() > 0)) {
       mailbean.setTouser(touser);
       mailbean.setCount(count);
       mailbean.setContent(content);
     }
     int type = req.getP1();
     if ((type < 1) || (type > 6)) {
       type = 1;
     }
     if (type != 0) {
       gpPack.setPage_tab(type);
     }
     gpPack.list = RequestTab.mailGoods_tab(req, rps, ses);
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_mail2_goods_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int goodsid = req.getP1();
     int type = req.getP2();
     int back_s1 = req.getP3();
     int back_s2 = req.getP4();
     int state = 0;
     try
     {
       state = req.getP5();
     } catch (Exception e) {
       state = 0;
     }
 
     boolean flag = true;
 
     gpPack.setPage_id(1173);
 
     gpPack.setPage_type(1);
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     if (type == 1) {
       gpPack.setRtn_act_id(1172);
     }
     if (type == 2) {
       gpPack.setRtn_act_id(1172);
     }
     if (type == 3)
     {
       gpPack.setRtn_act_id(1170);
     }
     if (type == 4)
     {
       gpPack.setRtn_act_id(1172);
     }
     if (type == 5) {
       gpPack.setRtn_act_id(700);
     }
     if (type == 6) {
       gpPack.setRtn_act_id(1185);
       gpPack.setRtn_p1(back_s1);
       gpPack.setRtn_p2(back_s2);
     }
 
     if (state == 1185)
     {
       MailBean bean = (MailBean)ses.getAttribute("mailinfo");
       if (bean == null) {
         return send_mail_index(req, rps, ses);
       }
     }
 
     Goods_Bean mgb = Goods_Logic.getGoodsInfo(goodsid);
     if (mgb != null)
     {
       gpPack.setTitle(mgb.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + mgb.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(80);
       gpibean.setContent(200000 + mgb.getPic());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (mgb.getAdd_mp() > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("法力值:+" + mgb.getAdd_mp());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (mgb.getAdd_mp_rate() > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("法力值:+" + mgb.getAdd_mp_rate());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (mgb.getAdd_hp() > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("气血值:+" + mgb.getAdd_hp());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       if (mgb.getAdd_hp_rate() > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("气血值:+" + mgb.getAdd_hp_rate());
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
       gpibean.setContent("   " + mgb.getDescr());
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
 
   public static int send_mail2_addgoods(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int goodsid = req.getP1();
 
     int act = req.getP2();
 
     int type = req.getP3();
 
     int money = 0;
     int count = 0;
     try
     {
       money = Integer.parseInt(req.getP_str2().trim());
       count = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
     boolean flag = true;
 
     gpPack.setPage_id(1181);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1170);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MyGoodsBean bean = Goods_Logic.getMyGoods(ses.getRoleid(), goodsid);
     if (type != 1)
     {
       int tradeCount = 31;
       boolean tradeHfquan = true;
       if (GoodsTradeLogic.getJinQuanTypeByThingid(goodsid) > 0) {
         tradeCount = 2;
 
         MailBean mailbean = (MailBean)ses.getAttribute("mailinfo");
         for (Enumeration e = mailbean.getAttachment(); e.hasMoreElements(); ) {
           Attachment attach = (Attachment)e.nextElement();
           if (GoodsTradeLogic.getJinQuanTypeByThingid(attach.getThingid()) > 0) {
             tradeHfquan = false;
             break;
           }
         }
       }
 
       if ((count > 0) && (count < tradeCount) && (tradeHfquan))
       {
         if ((act != 0) && (bean != null) && (money >= 0) && (bean.getPresent() == 0)) {
           MailBean mailbean = (MailBean)ses.getAttribute("mailinfo");
           if (mailbean != null) {
             Attachment attach = new Attachment(1, goodsid, count, bean.getName(), money);
             int curnum = mailbean.getAttachmentNum(attach);
             MyGoodsBean goods = Goods_Logic.getMyGoods(ses.getRoleid(), goodsid);
 
             if ((goods != null) && (goods.getNum() >= curnum + count)) {
               mailbean.addAttachment(attach);
 
               req.setP1(0);
               req.setP2(0);
               req.setP_str1("");
               req.setP_str2("");
               return 2;
             }
 
             act = 1;
           }
         }
         else if (bean.getPresent() == 1) {
           act = 3;
         }
       } else if (!tradeHfquan)
         act = 4;
       else {
         act = 2;
       }
     }
 
     if (act == 0) {
       if (bean != null) {
         gpPack.setTitle("添加" + bean.getName());
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("物品:" + bean.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("总量:" + bean.getNum());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("交易数量");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(35);
         gpibean.setContent("1");
         gpibean.setP1(3);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("交易总价");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(35);
         gpibean.setContent("0");
         gpibean.setP1(6);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("总价为0默认为赠送,交易数量不超过10");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确定");
         gpibean.setAct_id(1181);
         gpibean.setP1(goodsid);
         gpibean.setP2(2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "没有该物品");
       }
     } else if (act == 1) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "你没有该物品或邮寄的数量超出拥有数量");
     } else if (act == 2) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "你邮寄的数量不正确");
     } else if (act == 3) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "绑定物品无法邮寄");
     } else if (act == 4) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "您有一张汉风券正在交易中，请稍候");
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_mail2_selectarming(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1177);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("装备");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1170);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("药品");
     gpibean.setAct_id(1172);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("矿石");
     gpibean.setAct_id(1178);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("杂物");
     gpibean.setAct_id(1179);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("仙宠");
     gpibean.setAct_id(1180);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     ArrayList list = ArmingLogic.getInnUserArmingList(ses.getRoleid());
 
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
       gpibean.setAct_id(1177);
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
       gpibean.setContent("暂时没有邮寄装备");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         Arming_Bean bean = (Arming_Bean)list.get(i);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getName());
         gpibean.setAct_id(1174);
         gpibean.setP1(bean.getId());
         gpibean.setP2(2);
         gpibean.setP5(1185);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("     ");
         gpibean.setIs_NewLine(2);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("添加");
         gpibean.setAct_id(1182);
         gpibean.setP1(bean.getId());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_mail2_arming_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int aid = req.getP1();
     int type = req.getP2();
     int back_s1 = req.getP3();
     int back_s2 = req.getP4();
     int state = 0;
     try
     {
       state = req.getP5();
     } catch (Exception e) {
       state = 0;
     }
     boolean flag = true;
 
     gpPack.setPage_id(1174);
 
     gpPack.setPage_type(1);
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (type == 1) {
       gpPack.setRtn_act_id(1170);
     }
     if (type == 2) {
       gpPack.setRtn_act_id(1172);
     }
     if (type == 3) {
       gpPack.setRtn_act_id(1185);
       gpPack.setRtn_p1(back_s1);
       gpPack.setRtn_p2(back_s2);
     }
 
     if (state == 1185)
     {
       MailBean bean = (MailBean)ses.getAttribute("mailinfo");
       if (bean == null) {
         return send_mail_index(req, rps, ses);
       }
     }
     Arming_Bean ab = ArmingLogic.getArmingBeanByID(aid);
     if (ab != null)
     {
       String[] str = ab.getXG().split(",");
       gpPack.setTitle(ab.getName());
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + ab.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("负重:" + ab.getWeight());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (!ab.getXG().equals("")) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("效果:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
         for (int i = 0; i < str.length; i++)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(20);
           gpibean.setContent("   " + str[i]);
           if (i == 0) {
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           } else {
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
         }
 
       }
 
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
 
       String str_need = ab.getNeed(ses.getSid());
       str_need = str_need.replace("<br/>", "");
       if (!str_need.equals("")) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("佩带所需条件:" + str_need);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (ab.getXq_count() > 0)
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(12);
         gpibean.setContent("注：宝石镶嵌不会出现相同id,请不要购买异常装备,避免蒙受损失。");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (ab.getXq_1() != 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("宝石1id:" + ab.getXq_1());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (ab.getXq_2() != 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("宝石2id:" + ab.getXq_2());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
 
       if (ab.getXq_3() != 0) {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("宝石3id:" + ab.getXq_3());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
     } else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "你没有该装备");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_mail2_addarming(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int armingid = req.getP1();
 
     int act = req.getP2();
     int money = 0;
     try
     {
       money = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
     boolean flag = true;
 
     gpPack.setPage_id(1182);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1172);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     Arming_Bean bean = ArmingLogic.getArmingBeanByID(armingid, ses.getRoleid());
     if ((act != 0) && (bean != null) && (money >= 0) && (!LockLogic.isLock(ses.getRoleid(), armingid, 2)) && (bean.getIs_lock() == 0) && (bean.getBd_arming() == 0)) {
       MailBean mailbean = (MailBean)ses.getAttribute("mailinfo");
       if (mailbean != null) {
         Attachment attach = new Attachment(2, armingid, 1, bean.getName(), money);
         mailbean.addAttachment(attach);
       }
 
       req.setP1(0);
       req.setP2(0);
       req.setP_str1("");
       return 2;
     }
 
     if (act == 0) {
       if (bean != null) {
         if (bean.getIs_lock() == 1)
         {
           flag = false;
           RequestProcess.sendMsgBox(rps, "此装备不能邮寄!");
         }
         else {
           if (LockLogic.isLock(ses.getRoleid(), armingid, 2))
           {
             req.setP1(armingid);
             return 3;
           }
 
           gpPack.setTitle("添加" + bean.getName());
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("物品:" + bean.getName());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("数量:1");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("交易总价");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(35);
           gpibean.setContent("");
           gpibean.setP1(6);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("总价为0默认为赠送");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("确定");
           gpibean.setAct_id(1182);
           gpibean.setP1(armingid);
           gpibean.setP2(2);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
       }
       else {
         flag = false;
         RequestProcess.sendMsgBox(rps, "没有该装备");
       }
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_mail2_selectgoods1(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1178);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("矿石");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1170);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("药品");
     gpibean.setAct_id(1172);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("装备");
     gpibean.setAct_id(1177);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("杂物");
     gpibean.setAct_id(1179);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("仙宠");
     gpibean.setAct_id(1180);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     ArrayList list_Stone = ArmingLogic.getUserStoneList(ses.getRoleid());
     ArrayList list = Goods_Logic.getUserGoodsList(ses.getRoleid(), 5);
 
     int N = 0;
     if ((list.size() + list_Stone.size()) % 80 > 0)
     {
       N = (list.size() + list_Stone.size()) / 80;
       N++;
     } else {
       N = (list.size() + list_Stone.size()) / 80;
     }
 
     int pageid = req.getP5();
     if (pageid >= N) {
       pageid = 0;
     }
     if (N > 1) {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("更多");
       gpibean.setAct_id(1178);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 80;
     int start = pAGE_COUNT * pageid;
     if ((list.size() == 0) && (list_Stone.size() == 0))
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有邮寄矿石");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       int i = start;
       if (i < list_Stone.size())
       {
         do
         {
           StoneBean bean = (StoneBean)list_Stone.get(i);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getLevel() + "级" + bean.getName());
           gpibean.setAct_id(1175);
           gpibean.setP1(bean.getId());
           gpibean.setP2(2);
           gpibean.setP5(1185);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("     ");
           gpibean.setIs_NewLine(2);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("添加");
           gpibean.setAct_id(1183);
           gpibean.setP1(bean.getId());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           i++; if (i >= start + pAGE_COUNT) break;  } while (i < list_Stone.size());
       }
 
       for (; (i < start + pAGE_COUNT) && (i < list.size() + list_Stone.size()); i++)
       {
         MyGoodsBean bean = (MyGoodsBean)list.get(i - list_Stone.size());
         if (bean.getPresent() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(1173);
           gpibean.setP1(bean.getId());
           gpibean.setP2(2);
           gpibean.setP5(1185);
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
           gpibean.setContent("添加");
           gpibean.setAct_id(1181);
           gpibean.setP1(bean.getId());
           gpibean.setP3(1);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
       }
 
     }
 
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_mail2_stone_info(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int id = req.getP1();
     int type = req.getP2();
     int mailid = req.getP3();
     int typeid = req.getP4();
     int state = 0;
 
     int ownerid = ses.getRoleid();
     try
     {
       state = req.getP5();
     } catch (Exception e) {
       state = 0;
     }
 
     gpPack.setPage_id(1175);
 
     gpPack.setPage_type(1);
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
     if (type == 1) {
       gpPack.setRtn_act_id(1170);
     }
     if (type == 2)
     {
       gpPack.setRtn_act_id(1172);
     }
     if (type == 3) {
       gpPack.setRtn_act_id(1185);
       gpPack.setRtn_p1(mailid);
       gpPack.setRtn_p2(typeid);
 
       if (2 == typeid)
       {
         MailBean m = MailLogic.getSendMailDetail(mailid, ses.getRoleid());
         if (m == null)
         {
           return send_mail_index(req, rps, ses);
         }
         ownerid = m.getToid();
       }
 
     }
 
     if (state == 1185)
     {
       MailBean bean = (MailBean)ses.getAttribute("mailinfo");
       if (bean == null) {
         return send_mail_index(req, rps, ses);
       }
     }
 
     StoneBean stone_bean = ArmingLogic.getStoneBeanByID(id, 1000);
     if (stone_bean == null) {
       stone_bean = ArmingLogic.getStoneBeanByID(id, ownerid);
     }
 
     if (stone_bean != null)
     {
       gpPack.setTitle(stone_bean.getName());
 
       gpPack.setImgPath("is_" + stone_bean.getType() + ".sgp");
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("名称:" + stone_bean.getName());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("等级:" + stone_bean.getLevel());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("效果:" + stone_bean.getKang_Str());
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("介绍:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(20);
       gpibean.setContent("   可镶嵌于" + stone_bean.getXQ_Str() + "上");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     rps.bufHT.put(Integer.valueOf(600), gpPack);
     return 1;
   }
 
   public static int send_mail2_addstone(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int stoneid = req.getP1();
     int act = req.getP2();
     int money = 0;
     try
     {
       money = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException) {
     }
     boolean flag = true;
 
     gpPack.setPage_id(1183);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1172);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     StoneBean bean = ArmingLogic.getStoneBeanByID(stoneid, ses.getRoleid());
     if ((act != 0) && (bean != null) && (money >= 0)) {
       MailBean mailbean = (MailBean)ses.getAttribute("mailinfo");
       if (mailbean != null) {
         Attachment attach = new Attachment(5, stoneid, 1, bean.getName(), money);
         mailbean.addAttachment(attach);
       }
 
       req.setP1(0);
       req.setP2(0);
       req.setP_str1("");
       req.setP_str2("");
       return 2;
     }
 
     if (act == 0) {
       if (bean != null)
       {
         gpPack.setTitle("添加" + bean.getName());
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("物品:" + bean.getName());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("数量:1");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("交易总价");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(35);
         gpibean.setContent("");
         gpibean.setP1(6);
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("总价为0默认为赠送");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("确定");
         gpibean.setAct_id(1183);
         gpibean.setP1(stoneid);
         gpibean.setP2(2);
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       else {
         flag = false;
         RequestProcess.sendMsgBox(rps, "没有该宝石");
       }
     }
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_mail2_selectgoods2(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1179);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("杂物");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1170);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("药品");
     gpibean.setAct_id(1172);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("装备");
     gpibean.setAct_id(1177);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("矿石");
     gpibean.setAct_id(1178);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("仙宠");
     gpibean.setAct_id(1180);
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
       gpibean.setAct_id(1179);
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
       gpibean.setContent("暂时没有邮寄的杂物");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     else
     {
       for (int i = start; (i < start + pAGE_COUNT) && (i < list.size()); i++)
       {
         MyGoodsBean bean = (MyGoodsBean)list.get(i);
         if (bean.getPresent() == 0)
         {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getName());
           gpibean.setAct_id(1173);
           gpibean.setP1(bean.getId());
           gpibean.setP2(4);
           gpibean.setP5(1185);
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
           gpibean.setContent("添加");
           gpibean.setAct_id(1181);
           gpibean.setP1(bean.getId());
           gpibean.setP3(1);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
       }
     }
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_mail2_selectcortege(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     boolean flag = true;
 
     gpPack.setPage_id(1180);
 
     gpPack.setPage_type(2);
 
     gpPack.setTitle("仙宠");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1170);
 
     gpPack.setRtn_p1(0);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("药品");
     gpibean.setAct_id(1172);
     gpibean.setIs_NewLine(1);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("装备");
     gpibean.setAct_id(1177);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("矿石");
     gpibean.setAct_id(1178);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     gpibean = new GLN_Page_Item_Bean();
     gpibean.setType(62);
     gpibean.setContent("杂物");
     gpibean.setAct_id(1179);
     gpibean.setIs_NewLine(0);
     gpPack.list.add(gpibean);
 
     ArrayList list = CortegeLogic.getPlayerAllCortege(ses.getRoleid());
     ArrayList lockList = LockDAO.getCortegesDAO(ses.getRoleid());
 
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
       gpibean.setAct_id(1180);
       gpibean.setP5(pageid + 1);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
 
     int pAGE_COUNT = 80;
     int start = pAGE_COUNT * pageid;
 
     if (list.size() > 0) {
       int i = start;
       do {
         CortegeBean bean = (CortegeBean)list.get(i);
         if (bean.getPos() == 0)
         {
           if (!lockList.contains(Integer.valueOf(bean.getId())))
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(76);
             gpibean.setContent(bean.getName() + "(" + bean.getLvl() + "级)");
             gpibean.setAct_id(1187);
             gpibean.setP1(bean.getId());
             gpibean.setP3(2);
             gpibean.setP5(1185);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("     ");
             gpibean.setIs_NewLine(2);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("添加");
             gpibean.setAct_id(1184);
             gpibean.setP1(bean.getId());
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         }
         i++; if (i >= start + pAGE_COUNT) break;  } while (i < list.size());
     }
     else
     {
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("暂时没有邮寄的仙宠");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     }
     if (flag)
     {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_mail2_cortegeinfo(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
     Special_Other_User_Info pack = new Special_Other_User_Info();
     int cid = req.getP1();
 
     int type = req.getP2();
     int backtype = req.getP3();
     int back_s1 = req.getP4();
     int back_s2 = req.getP5();
 
     boolean flag = true;
 
     if (backtype == 1) {
       pack.setRtn_act(1170);
     }
     if (backtype == 2)
     {
       pack.setP1(5);
       pack.setRtn_act(1172);
     }
     if (backtype == 3) {
       pack.setRtn_act(1185);
       pack.setP1(back_s1);
       pack.setP2(back_s2);
     }
 
     MailBean mailbean = (MailBean)ses.getAttribute("mailinfo");
     if (mailbean == null) {
       return send_mail_index(req, rps, ses);
     }
 
     CortegeBean cortege = null;
     if (type == 1)
       cortege = CortegeLogic.getCortege(cid);
     else {
       cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
     }
     if (cortege != null)
     {
       pack.setIscortege(1);
       pack.setModeid(cortege.getResourceid());
       pack.setPage("仙宠信息");
       pack.setRoleid(cortege.getId());
       pack.setName(cortege.getName());
       pack.setLvl(cortege.getLvl());
       pack.setRoletype(cortege.getRoletype());
       pack.setTitle(NPCLogic.getNpcSort(cortege.getSort()).getName());
       pack.setHeader(cortege.getHeader());
       pack.setOnline(9);
       pack.setHp(cortege.getHp_p());
       pack.setMp(cortege.getMp_p());
       pack.setAp(cortege.getAp_p());
       pack.setSp(cortege.getSp_p());
       pack.setStyle(2);
       pack.setWood(cortege.getWood());
       if (cortege.getSort() == 4) {
         pack.setR(250);
         pack.setG(0);
         pack.setB(0);
       } else if (cortege.getSort() == 5) {
         pack.setR(180);
         pack.setG(180);
         pack.setB(180);
       } else if (cortege.getSort() == 3) {
         pack.setR(250);
         pack.setG(180);
         pack.setB(0);
       }
       ReqListBean content = new ReqListBean();
       ArrayList actionlist = new ArrayList();
       ArrayList conlist = new ArrayList();
 
       String zz_tmp = "";
       if (User.getTransformTimes(cortege.getRoletype()) > 0)
       {
         zz_tmp = "(转)";
       }
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("气血:" + cortege.getHp() + "/" + Formulary.calcNpcMaxHp(cortege.getId(), cortege.getLvl(), cortege.getHp_p(), cortege.getCzl(), cortege.getHp_ini()));
       conlist.add(content);
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("法力:" + cortege.getMp() + "/" + Formulary.calcNpcMaxMp(cortege.getLvl(), cortege.getMp_p(), cortege.getCzl(), cortege.getMp_ini()));
       conlist.add(content);
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("攻击:" + Formulary.calcNpcMaxAp(cortege.getId(), cortege.getLvl(), cortege.getAp_p(), cortege.getCzl(), cortege.getAp_ini()));
       conlist.add(content);
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("防御:" + Formulary.calcNpcDf(cortege.getHp_p(), cortege.getLvl()));
       conlist.add(content);
 
       int sp = Formulary.calcNpcMaxSp1(cortege.getId(), cortege.getCzl(), cortege.getSp_p(), cortege.getSp_ini());
 
       UserSkill skillbean = SkillLogic.getCortegeSkillID(cortege.getId());
       if ((skillbean != null) && ((skillbean.getSkillid() == 6) || (skillbean.getSkillid() == 11) || (skillbean.getSkillid() == 12) || (skillbean.getSkillid() == 5) || (skillbean.getSkillid() == 16))) {
         content = new ReqListBean();
         content.setType(0);
         content.setContent("速度:" + sp + "(-" + SanGuoUtil.floatToint(sp * 0.1F) + ")");
         conlist.add(content);
       } else {
         content = new ReqListBean();
         content.setType(0);
         content.setContent("速度:" + sp);
         conlist.add(content);
       }
 
       ArrayList<UserSkill> cortegeSkillList = SkillLogic.getCortegeAllSkill(cortege.getId());
       if ((cortegeSkillList != null) && (cortegeSkillList.size() > 0)) {
         int i = 0;
         for (UserSkill bean : cortegeSkillList) {
           content = new ReqListBean();
           content.setType(0);
           if (bean.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING)
             content.setContent("技能" + ++i + ":(化境)" + bean.getName());
           else {
             content.setContent("技能" + ++i + ":(" + bean.getGrade() + "级)" + bean.getName());
           }
           conlist.add(content);
 
           content = new ReqListBean();
           content.setType(0);
           content.setContent("熟练度:" + bean.getUseCount());
           conlist.add(content);
         }
 
       }
       else
       {
         content = new ReqListBean();
         content.setType(0);
         content.setContent("技能:无");
         conlist.add(content);
       }
 
       String type_str = "";
       switch (cortege.getBaseRoletype())
       {
       case 1:
         type_str = "佛";
         break;
       case 2:
         type_str = "仙";
         break;
       case 3:
         type_str = "妖";
       }
 
       int[] ppa = { 
         cortege.getHp_p(), cortege.getMp_p(), cortege.getAp_p(), cortege.getSp_p() };
       int[] ppa_t = { 0, 1, 2, 3 };
 
       for (int j = 0; j < ppa.length; j++)
       {
         for (int i = 0; i < ppa.length; i++)
         {
           if ((j != i) && (ppa[j] > ppa[i]))
           {
             int t = ppa[i];
             ppa[i] = ppa[j];
             ppa[j] = t;
 
             t = ppa_t[i];
             ppa_t[i] = ppa_t[j];
             ppa_t[j] = t;
           }
         }
 
       }
 
       if (ppa[0] == cortege.getLvl() * 5)
       {
         switch (ppa_t[0])
         {
         case 0:
           content = new ReqListBean();
           content.setType(0);
           content.setContent("战斗风格:气血型");
           conlist.add(content);
           break;
         case 1:
           content = new ReqListBean();
           content.setType(0);
           content.setContent("战斗风格:法力型");
           conlist.add(content);
           break;
         case 2:
           content = new ReqListBean();
           content.setType(0);
           content.setContent("战斗风格:攻击型");
           conlist.add(content);
           break;
         case 3:
           content = new ReqListBean();
           content.setType(0);
           content.setContent("战斗风格:速度型");
           conlist.add(content);
         default:
           break;
         }
       }
       else {
         String[] t_name = { "血", "法", "攻", "速" };
         content = new ReqListBean();
         content.setType(0);
         if (ppa_t[0] == cortege.getLvl())
           content.setContent("战斗风格:无");
         else {
           content.setContent("战斗风格:" + t_name[ppa_t[0]] + t_name[ppa_t[1]] + "型");
         }
         conlist.add(content);
       }
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("成长率:" + cortege.getCzl());
       conlist.add(content);
 
       content = new ReqListBean();
       content.setType(12);
       content.setContent("初值与分点情况");
       conlist.add(content);
 
       String space = "";
       if (String.valueOf(cortege.getHp_ini()).length() == 1)
         space = "    ";
       else if (String.valueOf(cortege.getHp_ini()).length() == 2)
         space = "   ";
       else if (String.valueOf(cortege.getHp_ini()).length() == 3) {
         space = "  ";
       }
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("气血:" + cortege.getHp_ini() + space + "体质点:" + cortege.getHp_p());
       conlist.add(content);
 
       if (String.valueOf(cortege.getMp_ini()).length() == 1)
         space = "    ";
       else if (String.valueOf(cortege.getMp_ini()).length() == 2)
         space = "   ";
       else if (String.valueOf(cortege.getMp_ini()).length() == 3) {
         space = "  ";
       }
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("法力:" + cortege.getMp_ini() + space + "慧根点:" + cortege.getMp_p());
       conlist.add(content);
 
       if (String.valueOf(cortege.getAp_ini()).length() == 1)
         space = "    ";
       else if (String.valueOf(cortege.getAp_ini()).length() == 2)
         space = "   ";
       else if (String.valueOf(cortege.getAp_ini()).length() == 3) {
         space = "  ";
       }
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("攻击:" + cortege.getAp_ini() + space + "力量点:" + cortege.getAp_p());
       conlist.add(content);
 
       if (String.valueOf(cortege.getSp_ini()).length() == 1)
         space = "    ";
       else if (String.valueOf(cortege.getSp_ini()).length() == 2)
         space = "   ";
       else if (String.valueOf(cortege.getSp_ini()).length() == 3) {
         space = "  ";
       }
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("速度:" + cortege.getSp_ini() + space + "敏捷点:" + cortege.getSp_p());
       conlist.add(content);
 
       int count = 0;
       if (cortege.getLvl() < 30)
       {
         count = 0;
       }
       else if ((cortege.getLvl() >= 30) && (cortege.getLvl() < 60))
       {
         count = 1;
       }
       else if ((cortege.getLvl() >= 60) && (cortege.getLvl() < 90))
       {
         count = 2;
       }
       else if (cortege.getLvl() >= 90)
       {
         count = 3;
       }
 
       if (User.getTransformTimes(cortege.getRoletype()) > 0)
       {
         count = 3;
       }
 
       if (count > 0)
       {
         for (int i = 0; i < count; i++)
         {
           ArrayList list = CortegeLogic.getCortegeBooks(cid, i + 1);
           if ((list != null) && (list.size() != 0))
           {
             CortegeCimelia bean = (CortegeCimelia)list.get(0);
             if (bean.getLoc_id() > 3)
             {
               System.out
                 .println("CORTEGE ARMING DEBUG:RequestAdjutant.send_mycortegeinfo:invalid cimelia loc id.");
             }
             else
             {
               Map map = CortegeLogic.reverseCortegeBookUtil(bean.getBook_id(), 0);
               String bookname = (String)map.get("bookname");
 
               content = new ReqListBean();
               content.setType(0);
               content.setContent(bookname);
               conlist.add(content);
             }
           }
           else {
             Arming_Bean arming = CortegeArmingLogic.getCortegeArmingByLocID(cid, i + 1);
             if (arming != null)
             {
               if (arming.getLoc_id() > 3)
               {
                 System.out
                   .println("CORTEGE ARMING DEBUG:RequestAdjutant.send_mycortegeinfo:invalid arming loc id.");
               }
               else
               {
                 content = new ReqListBean();
                 content.setType(0);
                 content.setContent("宝物:" + arming.getName());
                 conlist.add(content);
               }
 
             }
             else
             {
               content = new ReqListBean();
               content.setType(0);
               content.setContent("宝物:无");
               conlist.add(content);
             }
           }
         }
       }
       Arming_Bean ab = CortegeLogic.cortegeeffect(cid);
       int[] a = new int[10];
       if (cortege != null) {
         String ss = "";
         Role role = NPCLogic.getNpcRoleType(cortege.getRoletype());
         if (role != null) {
           a[0] = Math.round(role.getKwldj() * 100.0F + ab.getK_wl());
           a[1] = Math.round(role.getKfjn() * 100.0F + ab.getK_feng());
           a[2] = Math.round(role.getKrl() * 100.0F + ab.getK_luan());
           a[3] = Math.round(role.getKwk() * 100.0F + ab.getK_wei());
           a[4] = Math.round(role.getKfs() * 100.0F + ab.getK_fa());
           a[5] = Math.round(role.getKyh() * 100.0F + ab.getK_yao());
           a[6] = Math.round(role.getKd() * 100.0F + ab.getK_du());
           a[7] = Math.round(role.getKll() * 100.0F + ab.getK_ll());
           a[8] = Math.round(role.getKxhp() * 100.0F);
           a[9] = Math.round(role.getKss() * 100.0F + ab.getK_ss());
           String[] effect = { "抗物理", "抗封印", "抗乱魂", "抗定身", "抗飞砂", "抗真火", "抗万毒", "抗雷霆", "抗玄击", "抗舍生" };
           int index1 = 0;
           for (int i = 1; i < a.length; i++) {
             if (a[index1] < a[i]) {
               index1 = i;
             }
           }
           if (a[index1] != 0)
           {
             ss = effect[index1] + a[index1];
           }
 
           a[index1] = 0;
           int index2 = 0;
           for (int i = 1; i < a.length; i++) {
             if (a[index2] < a[i]) {
               index2 = i;
             }
           }
           if (a[index2] != 0) {
             if (ss.length() > 0)
               ss = ss + "," + effect[index2] + a[index2];
             else {
               ss = ss + effect[index2] + a[index2];
             }
           }
         }
 
         content = new ReqListBean();
         content.setType(0);
         content.setContent("抗性:" + ss);
         conlist.add(content);
       }
       pack.setConlist(conlist);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "没有该仙宠");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(780), pack);
     }
     return 1;
   }
 
   public static int send_mail2_cortegeinfo2(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     Special_Other_User_Info pack = new Special_Other_User_Info();
 
     int cid = req.getP1();
 
     int type = req.getP2();
     int backtype = req.getP3();
     int back_s1 = req.getP4();
     int back_s2 = req.getP5();
 
     boolean flag = true;
 
     if (backtype == 1) {
       pack.setRtn_act(1170);
     }
     if (backtype == 2)
     {
       pack.setRtn_act(1180);
     }
     if (backtype == 3) {
       pack.setRtn_act(1185);
       pack.setP1(back_s1);
       pack.setP2(back_s2);
     }
 
     CortegeBean cortege = null;
     if (type == 1)
       cortege = CortegeLogic.getCortege(cid);
     else {
       cortege = CortegeLogic.getMyCortege(ses.getRoleid(), cid);
     }
     if (cortege != null) {
       pack = new Special_Other_User_Info();
       pack.setIscortege(1);
       pack.setModeid(cortege.getResourceid());
       pack.setPage("仙宠信息");
       pack.setRoleid(cortege.getId());
       pack.setName(cortege.getName());
       pack.setLvl(cortege.getLvl());
       pack.setRoletype(cortege.getRoletype());
       pack.setTitle(NPCLogic.getNpcSort(cortege.getSort()).getName());
       pack.setHeader(cortege.getHeader());
       pack.setOnline(9);
       pack.setHp(cortege.getHp_p());
       pack.setMp(cortege.getMp_p());
       pack.setAp(cortege.getAp_p());
       pack.setSp(cortege.getSp_p());
       pack.setStyle(2);
       pack.setWood(cortege.getWood());
       if (cortege.getSort() == 4) {
         pack.setR(250);
         pack.setG(0);
         pack.setB(0);
       } else if (cortege.getSort() == 5) {
         pack.setR(180);
         pack.setG(180);
         pack.setB(180);
       } else if (cortege.getSort() == 3) {
         pack.setR(250);
         pack.setG(180);
         pack.setB(0);
       }
 
       String type_str = "";
       switch (cortege.getBaseRoletype())
       {
       case 1:
         type_str = "佛";
         break;
       case 2:
         type_str = "仙";
         break;
       case 3:
         type_str = "妖";
       }
 
       String zz_tmp = "";
       if (User.getTransformTimes(cortege.getRoletype()) > 0)
       {
         zz_tmp = "(转)";
       }
 
       int[] ppa = { cortege.getHp_p(), cortege.getMp_p(), cortege.getAp_p(), cortege.getSp_p() };
       int[] ppa_t = { 0, 1, 2, 3 };
 
       for (int j = 0; j < ppa.length; j++)
       {
         for (int i = 0; i < ppa.length; i++)
         {
           if ((j != i) && (ppa[j] > ppa[i]))
           {
             int t = ppa[i];
             ppa[i] = ppa[j];
             ppa[j] = t;
 
             t = ppa_t[i];
             ppa_t[i] = ppa_t[j];
             ppa_t[j] = t;
           }
         }
 
       }
 
       ReqListBean content = new ReqListBean();
       ArrayList actionlist = new ArrayList();
       ArrayList conlist = new ArrayList();
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("气血:" + cortege.getHp() + "/" + Formulary.calcNpcMaxHp(cortege.getId(), cortege.getLvl(), cortege.getHp_p(), cortege.getCzl(), cortege.getHp_ini()));
       conlist.add(content);
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("法力:" + cortege.getMp() + "/" + Formulary.calcNpcMaxMp(cortege.getLvl(), cortege.getMp_p(), cortege.getCzl(), cortege.getMp_ini()));
       conlist.add(content);
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("攻击:" + Formulary.calcNpcMaxAp(cortege.getId(), cortege.getLvl(), cortege.getAp_p(), cortege.getCzl(), cortege.getAp_ini()));
       conlist.add(content);
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("防御:" + Formulary.calcNpcDf(cortege.getHp_p(), cortege.getLvl()));
       conlist.add(content);
 
       int sp = Formulary.calcNpcMaxSp1(cortege.getId(), cortege.getCzl(), cortege.getSp_p(), cortege.getSp_ini());
 
       UserSkill skillbean = SkillLogic.getCortegeSkillID(cortege.getId());
       if ((skillbean != null) && ((skillbean.getSkillid() == 6) || (skillbean.getSkillid() == 11) || (skillbean.getSkillid() == 12) || (skillbean.getSkillid() == 5) || (skillbean.getSkillid() == 16))) {
         content = new ReqListBean();
         content.setType(0);
         content.setContent("速度:" + sp + "(-" + SanGuoUtil.floatToint(sp * 0.1F) + ")");
         conlist.add(content);
       } else {
         content = new ReqListBean();
         content.setType(0);
         content.setContent("速度:" + sp);
         conlist.add(content);
       }
 
       ArrayList<UserSkill> cortegeSkillList = SkillLogic.getCortegeAllSkill(cortege.getId());
       if ((cortegeSkillList != null) && (cortegeSkillList.size() > 0)) {
         int i = 0;
         for (UserSkill bean : cortegeSkillList) {
           content = new ReqListBean();
           content.setType(0);
           if (bean.getEffecttype() == SkillEffect.EFFECTTYPE_HUAJING)
             content.setContent("技能" + ++i + ":(化境)" + bean.getName());
           else {
             content.setContent("技能" + ++i + ":(" + bean.getGrade() + "级)" + bean.getName());
           }
           conlist.add(content);
 
           content = new ReqListBean();
           content.setType(0);
           content.setContent("熟练度:" + bean.getUseCount());
           conlist.add(content);
         }
 
       }
       else
       {
         content = new ReqListBean();
         content.setType(0);
         content.setContent("技能:无");
         conlist.add(content);
       }
 
       if (ppa[0] == cortege.getLvl() * 5)
       {
         switch (ppa_t[0])
         {
         case 0:
           content = new ReqListBean();
           content.setType(0);
           content.setContent("战斗风格:气血型");
           conlist.add(content);
           break;
         case 1:
           content = new ReqListBean();
           content.setType(0);
           content.setContent("战斗风格:法力型");
           conlist.add(content);
           break;
         case 2:
           content = new ReqListBean();
           content.setType(0);
           content.setContent("战斗风格:攻击型");
           conlist.add(content);
           break;
         case 3:
           content = new ReqListBean();
           content.setType(0);
           content.setContent("战斗风格:速度型");
           conlist.add(content);
         default:
           break;
         }
       }
       else {
         String[] t_name = { "血", "法", "攻", "速" };
         content = new ReqListBean();
         content.setType(0);
         if (ppa_t[0] == cortege.getLvl())
           content.setContent("战斗风格:无");
         else {
           content.setContent("战斗风格:" + t_name[ppa_t[0]] + t_name[ppa_t[1]] + "型");
         }
         conlist.add(content);
       }
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("成长率:" + cortege.getCzl());
       conlist.add(content);
 
       content = new ReqListBean();
       content.setType(12);
       content.setContent("初值与分点情况");
       conlist.add(content);
 
       String space = "";
       if (String.valueOf(cortege.getHp_ini()).length() == 1)
         space = "    ";
       else if (String.valueOf(cortege.getHp_ini()).length() == 2)
         space = "   ";
       else if (String.valueOf(cortege.getHp_ini()).length() == 3) {
         space = "  ";
       }
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("气血:" + cortege.getHp_ini() + space + "体质点:" + cortege.getHp_p());
       conlist.add(content);
 
       if (String.valueOf(cortege.getMp_ini()).length() == 1)
         space = "    ";
       else if (String.valueOf(cortege.getMp_ini()).length() == 2)
         space = "   ";
       else if (String.valueOf(cortege.getMp_ini()).length() == 3) {
         space = "  ";
       }
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("法力:" + cortege.getMp_ini() + space + "慧根点:" + cortege.getMp_p());
       conlist.add(content);
 
       if (String.valueOf(cortege.getAp_ini()).length() == 1)
         space = "    ";
       else if (String.valueOf(cortege.getAp_ini()).length() == 2)
         space = "   ";
       else if (String.valueOf(cortege.getAp_ini()).length() == 3) {
         space = "  ";
       }
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("攻击:" + cortege.getAp_ini() + space + "力量点:" + cortege.getAp_p());
       conlist.add(content);
 
       if (String.valueOf(cortege.getSp_ini()).length() == 1)
         space = "    ";
       else if (String.valueOf(cortege.getSp_ini()).length() == 2)
         space = "   ";
       else if (String.valueOf(cortege.getSp_ini()).length() == 3) {
         space = "  ";
       }
 
       content = new ReqListBean();
       content.setType(0);
       content.setContent("速度:" + cortege.getSp_ini() + space + "敏捷点:" + cortege.getSp_p());
       conlist.add(content);
 
       int count = 0;
       if (cortege.getLvl() < 30)
       {
         count = 0;
       }
       else if ((cortege.getLvl() >= 30) && (cortege.getLvl() < 60))
       {
         count = 1;
       }
       else if ((cortege.getLvl() >= 60) && (cortege.getLvl() < 90))
       {
         count = 2;
       }
       else if (cortege.getLvl() >= 90)
       {
         count = 3;
       }
 
       if (User.getTransformTimes(cortege.getRoletype()) > 0)
       {
         count = 3;
       }
 
       if (count > 0)
       {
         for (int i = 0; i < count; i++)
         {
           ArrayList list = CortegeLogic.getCortegeBooks(cid, i + 1);
           if ((list != null) && (list.size() != 0))
           {
             CortegeCimelia bean = (CortegeCimelia)list.get(0);
             if (bean.getLoc_id() > 3)
             {
               System.out
                 .println("CORTEGE ARMING DEBUG:RequestAdjutant.send_mycortegeinfo:invalid cimelia loc id.");
             }
             else
             {
               Map map = CortegeLogic.reverseCortegeBookUtil(bean.getBook_id(), 0);
               String bookname = (String)map.get("bookname");
 
               content = new ReqListBean();
               content.setType(0);
               content.setContent(bookname);
               conlist.add(content);
             }
           }
           else {
             Arming_Bean arming = CortegeArmingLogic.getCortegeArmingByLocID(cid, i + 1);
             if (arming != null)
             {
               if (arming.getLoc_id() > 3)
               {
                 System.out
                   .println("CORTEGE ARMING DEBUG:RequestAdjutant.send_mycortegeinfo:invalid arming loc id.");
               }
               else
               {
                 content = new ReqListBean();
                 content.setType(0);
                 content.setContent("宝物:" + arming.getName());
                 conlist.add(content);
               }
 
             }
             else
             {
               content = new ReqListBean();
               content.setType(0);
               content.setContent("宝物:无");
               conlist.add(content);
             }
           }
         }
       }
       Arming_Bean ab = CortegeLogic.cortegeeffect(cid);
       int[] a = new int[10];
       if (cortege != null) {
         String ss = "";
         Role role = NPCLogic.getNpcRoleType(cortege.getRoletype());
         if (role != null) {
           a[0] = Math.round(role.getKwldj() * 100.0F + ab.getK_wl());
           a[1] = Math.round(role.getKfjn() * 100.0F + ab.getK_feng());
           a[2] = Math.round(role.getKrl() * 100.0F + ab.getK_luan());
           a[3] = Math.round(role.getKwk() * 100.0F + ab.getK_wei());
           a[4] = Math.round(role.getKfs() * 100.0F + ab.getK_fa());
           a[5] = Math.round(role.getKyh() * 100.0F + ab.getK_yao());
           a[6] = Math.round(role.getKd() * 100.0F + ab.getK_du());
           a[7] = Math.round(role.getKll() * 100.0F + ab.getK_ll());
           a[8] = Math.round(role.getKxhp() * 100.0F);
           a[9] = Math.round(role.getKss() * 100.0F + ab.getK_ss());
           String[] effect = { "抗物理", "抗封印", "抗乱魂", "抗定身", "抗飞砂", "抗真火", "抗万毒", "抗雷霆", "抗玄击", "抗舍生" };
           int index1 = 0;
           for (int i = 1; i < a.length; i++) {
             if (a[index1] < a[i]) {
               index1 = i;
             }
           }
           if (a[index1] != 0)
           {
             ss = effect[index1] + a[index1];
           }
 
           a[index1] = 0;
           int index2 = 0;
           for (int i = 1; i < a.length; i++) {
             if (a[index2] < a[i]) {
               index2 = i;
             }
           }
           if (a[index2] != 0) {
             if (ss.length() > 0)
               ss = ss + "," + effect[index2] + a[index2];
             else {
               ss = ss + effect[index2] + a[index2];
             }
           }
         }
 
         content = new ReqListBean();
         content.setType(0);
         content.setContent("抗性:" + ss);
         conlist.add(content);
       }
       pack.setConlist(conlist);
     }
     else
     {
       flag = false;
       RequestProcess.sendMsgBox(rps, "没有该仙宠");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(780), pack);
     }
     return 1;
   }
 
   public static int send_mail2_addcortege(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int cortegeid = req.getP1();
     int act = req.getP2();
     int money = 0;
     try {
       money = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException)
     {
     }
     boolean flag = true;
 
     gpPack.setPage_id(1184);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1172);
 
     gpPack.setRtn_p1(5);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     CortegeBean bean = CortegeLogic.getMyCortege(ses.getRoleid(), cortegeid);
     if ((act != 0) && (bean != null) && (money >= 0) && (!LockLogic.isLock(ses.getRoleid(), cortegeid, 1))) {
       MailBean mailbean = (MailBean)ses.getAttribute("mailinfo");
       if (mailbean != null) {
         Attachment attach = new Attachment(3, cortegeid, 1, "仙宠" + bean.getName(), money);
         mailbean.addAttachment(attach);
       }
 
       req.setP1(0);
       req.setP2(0);
       req.setP_str1("");
       req.setP_str2("");
       return 2;
     }
 
     if (act == 0) {
       if (bean != null)
       {
         if ((bean.getNpc_id() == 1166) || (bean.getNpc_id() == 2071))
         {
           RequestProcess.sendMsgBox(rps, "此仙宠不能邮寄!");
         }
         else
         {
           if (LockLogic.isLock(ses.getRoleid(), cortegeid, 1))
           {
             req.setP1(cortegeid);
             return 3;
           }
 
           List<Arming_Bean> arming_list = CortegeArmingLogic.getCortegeArmingList(cortegeid);
           if (arming_list != null)
           {
             for (Arming_Bean arming : arming_list)
             {
               if (LockLogic.isLock(ses.getRoleid(), arming.getId(), 2))
               {
                 req.setP3(arming.getId());
                 return 3;
               }
             }
           }
 
           gpPack.setTitle("添加" + bean.getName());
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("物品:仙宠" + bean.getName());
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("数量:1");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("交易总价");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(35);
           gpibean.setContent("");
           gpibean.setP1(6);
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("总价为0默认为赠送");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("邮寄等级大于40级的散仙或金仙，对方提取后忠诚度清零");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(62);
           gpibean.setContent("确定");
           gpibean.setAct_id(1184);
           gpibean.setP1(cortegeid);
           gpibean.setP2(2);
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           if ((bean.getSort() < 5) && (bean.getLvl() >= 40))
           {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(20);
             gpibean.setContent("注:成功交易等级大于40级的散仙或金仙后将损失此仙宠忠诚度.");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
 
         }
 
       }
       else
       {
         flag = false;
         RequestProcess.sendMsgBox(rps, "没有该仙宠");
       }
     }
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_mail2_send(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int touser = 0;
     String content = "";
     int pmoney = 0;
     try
     {
       touser = Integer.parseInt(req.getP_str1());
     } catch (NumberFormatException e) {
       touser = 0;
     }
     try
     {
       pmoney = Integer.parseInt(req.getP_str2().trim());
     }
     catch (Exception localException) {
     }
     content = req.getP_str3();
 
     if (SanGuoUtil.getAppname().equals("HYTC")) {
       if (content.equals(""))
       {
         if (ses.getAttribute("java_mailcontent") != null)
         {
           content = String.valueOf(ses.getAttribute("java_mailcontent"));
         }
         else content = null;
       }
       else
         content = content.trim();
     }
     else {
       content = content.trim();
     }
     boolean contain = false;
     if (RequestProcess.filter != null) {
       contain = RequestProcess.filter.containKeyword(content);
       if (!contain) {
         contain = SanGuoUtil.checkFilter(content);
       }
     }
     if (!contain) {
       contain = RequestProcess.findStrSensitiveWord(content);
     }
     if (contain) {
       RequestProcess.sendMsgBox(rps, "附加信息不合法,请重新输入.");
       return 1;
     }
     int sell_money = req.getP4();
 
     if ((sell_money > 0) || (pmoney > 0)) {
       if ((SanGuoUtil.MONEY_CONTROL) && (BankDAO.getUserTodayUseSilver(ses.getRoleid()) > Constant.getsilverlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您今天的银两操作量已达到上限，无法再进行该操作.");
         return 1;
       }if ((SanGuoUtil.MONEY_CHECK) && (BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getSilver() + sell_money - pmoney > Constant.getsilverlimit(ses.getRoleid()))) {
         RequestProcess.sendMsgBox(rps, "您的银两携带过多,建议暂时不要继续交易,以免被盗损失.");
         return 1;
       }
     }
     boolean flag = true;
     if (req.getP_str1().equals("")) {
       flag = false;
       RequestProcess.sendMsgBox(rps, "请填写收件人的ID");
     } else {
       if (pmoney > 9999999) {
         RequestProcess.sendMsgBox(rps, "您填写的银两已经超出可邮寄银两的最大上限，请返回重新操作");
         return 1;
       }
 
       gpPack.setPage_id(1176);
 
       gpPack.setPage_type(1);
 
       gpPack.setImgId(0);
 
       gpPack.setPage_style(3);
 
       gpPack.setRtn_act_id(1170);
 
       gpPack.setRtn_p1(0);
       gpPack.setRtn_p2(0);
       gpPack.setRtn_p3(0);
       gpPack.setRtn_p4(0);
       gpPack.setRtn_p5(0);
       VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
 
       VipRoleInfo t_vip = VipLogic.getUserVIPLevel(touser);
       if ((vip == null) || (vip.getLevel() < 3)) {
         RequestProcess.sendMsgBox(rps, "非VIP3及以上玩家,无法发送邮件.");
         return 1;
       }
 
       if ((t_vip == null) || (t_vip.getLevel() < 3)) {
         RequestProcess.sendMsgBox(rps, "对不起,只能给VIP3及以上玩家发送邮件");
         return 1;
       }if (User.isFight(ses.getSid())) {
         RequestProcess.sendMsgBox(rps, "战斗中不能发送邮件.");
         return 1;
       }
       if ((User.getLvl(ses.getSid()) >= 35) || 
         (User.getRoleType(ses.getSid()) > 10) || 
         ((req.getCid() != 357) && (req.getCid() != 907) && (req.getCid() != 917) && 
         (req.getCid() != 927) && (req.getCid() != 937) && (vip != null) && (vip.getLevel() >= 1)) || (
         ((req.getCid() == 357) || (req.getCid() == 907) || (req.getCid() == 917) || 
         (req.getCid() == 927) || (req.getCid() == 937)) && (vip != null) && (vip.getLevel() >= 2))) {
         if (!RoleLogic.isMyBlackList(touser, ses.getRoleid())) {
           if (!RoleLogic.isMyBlackList(ses.getRoleid(), touser)) {
             flag = false;
             if (touser == 0)
               RequestProcess.sendMsgBox(rps, MailLogic.sendMail(ses.getSid(), req.getP_str1(), content, pmoney));
             else {
               RequestProcess.sendMsgBox(rps, MailLogic.sendMail(ses.getSid(), String.valueOf(touser), content, pmoney));
             }
             ses.removeAttribute("java_mailcontent");
             send_mail_index(req, rps, ses);
           } else {
             flag = false;
             RequestProcess.sendMsgBox(rps, "您已将对方加黑,无法给对方发邮包");
           }
         } else {
           flag = false;
           RequestProcess.sendMsgBox(rps, "您已被对方加黑,无法给对方发邮包");
         }
       } else {
         flag = false;
         if (req.getCid() == 937)
           RequestProcess.sendMsgBox(rps, "您还没有达到35级,无法发送邮包,加油升级吧.成为vip5级将不需要达到35即可发送邮包");
         else {
           RequestProcess.sendMsgBox(rps, "您还没有达到35级,无法发送邮包,加油升级吧.成为vip3级将不需要达到35即可发送邮包");
         }
 
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_mail2_maildetail(SanguoRequest req, SanguoResponse rps, Session ses)
   {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int mailid = req.getP1();
     int typeid = req.getP2();
 
     int act = req.getP3();
     int thingtype = req.getP4();
     int thingid = req.getP5();
 
     boolean flag = true;
 
     gpPack.setPage_id(1185);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("邮包详细");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1171);
 
     gpPack.setRtn_p1(typeid);
     gpPack.setRtn_p2(0);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     VipRoleInfo t_vip = VipLogic.getUserVIPLevel(ses.getRoleid());
     if ((t_vip == null) || (t_vip.getLevel() < 3)) {
       RequestProcess.sendMsgBox(rps, "非VIP3及以上玩家,无法查看邮件.");
       return 1;
     }
 
     MailBean bean = null;
     String message = null;
     switch (typeid) {
     case 0:
       bean = MailLogic.getReciveMailDetail(mailid, ses.getRoleid());
       MailLogic.setMailReaded(mailid, ses.getRoleid());
       break;
     case 1:
       bean = MailLogic.getReciveMailDetail(mailid, ses.getRoleid());
       break;
     case 2:
       if (act == 1) {
         message = MailLogic.deleteMailAttachment(ses.getSid(), mailid, thingtype, thingid);
       }
       bean = MailLogic.getSendMailDetail(mailid, ses.getRoleid());
     }
 
     if (bean != null) {
       if (message != null) {
         flag = false;
         RequestProcess.sendMsgBox(rps, message);
 
         req.setP1(mailid);
         req.setP2(typeid);
         req.setP3(0);
         req.setP4(0);
         req.setP5(0);
         send_mail2_maildetail(req, rps, ses);
         return 1;
       }
 
       if ((typeid == 0) || (typeid == 1)) {
         if (bean.getFromid() == 1000) {
           gpPack.setTitle("系统信息");
         } else {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent("发信人:");
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
 
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(76);
           gpibean.setContent(bean.getFromusername());
           gpibean.setAct_id(780);
           gpibean.setP1(bean.getFromid());
           gpibean.setIs_NewLine(0);
           gpPack.list.add(gpibean);
         }
 
       }
       else
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("收信人:");
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
 
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(76);
         gpibean.setContent(bean.getTousername());
         gpibean.setAct_id(780);
         gpibean.setP1(bean.getToid());
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("消息内容:" + MTK_Logic.strFilter(bean.getContent(), ses.getUserBean().getName()));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("时间:" + Util.getFormatDate(bean.getCreation_date(), "yyyy-MM-dd HH:mm"));
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(10);
       gpibean.setContent("附件:");
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
 
       if (bean.getAttachCount() > 0) {
         for (Enumeration e = bean.getAttachment(); e.hasMoreElements(); ) {
           Attachment attach = (Attachment)e.nextElement();
 
           switch (attach.getThingtype()) {
           case 0:
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent(attach.getNum() + "银两");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
             break;
           case 1:
             Goods_Bean goods = Goods_Logic.getGoodsInfo(attach.getThingid());
             if (goods != null)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent(goods.getName());
               gpibean.setAct_id(1173);
               gpibean.setP1(attach.getThingid());
               gpibean.setP2(6);
               gpibean.setP3(mailid);
               gpibean.setP4(typeid);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("(" + attach.getNum() + ")");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
 
               if (attach.getMoney() > 0) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("(购买需" + attach.getMoney() + "银两)");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
             }
 
             break;
           case 2:
             Arming_Bean arming = ArmingLogic.getArmingBeanByID(attach.getThingid());
             if (arming != null)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent(arming.getName());
               gpibean.setAct_id(1174);
               gpibean.setP1(attach.getThingid());
               gpibean.setP2(3);
               gpibean.setP3(mailid);
               gpibean.setP4(typeid);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("(" + attach.getNum() + ")");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
               if (attach.getMoney() > 0) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("(需" + attach.getMoney() + "银两)");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
             }
             break;
           case 3:
             CortegeBean cortege = CortegeLogic.getMyCortege(1000, attach.getThingid());
             if (cortege != null)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent("仙宠" + cortege.getName());
               gpibean.setAct_id(11870);
               gpibean.setP1(attach.getThingid());
               gpibean.setP2(1);
               gpibean.setP3(3);
               gpibean.setP4(mailid);
               gpibean.setP5(typeid);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("(" + attach.getNum() + ")");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
 
               if (attach.getMoney() > 0) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("(需" + attach.getMoney() + "银两)");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
             } else {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(10);
               gpibean.setContent("仙宠");
               gpibean.setIs_NewLine(0);
               gpPack.list.add(gpibean);
             }
             break;
           case 5:
             StoneBean stonebean = ArmingLogic.getStoneBeanByID(attach.getThingid(), 1000);
             if (stonebean != null)
             {
               gpibean = new GLN_Page_Item_Bean();
               gpibean.setType(76);
               gpibean.setContent(stonebean.getLevel() + "级" + stonebean.getName());
               gpibean.setAct_id(1175);
               gpibean.setP1(attach.getThingid());
               gpibean.setP2(3);
               gpibean.setP3(mailid);
               gpibean.setP4(typeid);
               gpibean.setIs_NewLine(1);
               gpPack.list.add(gpibean);
 
               if (attach.getMoney() > 0) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("(需" + attach.getMoney() + "银两)");
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
             }
             break;
           case 4:
           }
           if (attach.getState() == 0) {
             if ((typeid == 0) || (typeid == 1)) {
               if (attach.getMoney() == 0) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("提取");
                 gpibean.setAct_id(1186);
                 gpibean.setP1(attach.getThingid());
                 gpibean.setP2(typeid);
                 gpibean.setP3(attach.getThingtype());
                 gpibean.setP4(mailid);
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
               } else {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("    ");
                 gpibean.setIs_NewLine(2);
                 gpPack.list.add(gpibean);
 
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(62);
                 gpibean.setContent("购买");
                 gpibean.setAct_id(1186);
                 gpibean.setP1(attach.getThingid());
                 gpibean.setP2(typeid);
                 gpibean.setP3(attach.getThingtype());
                 gpibean.setP4(mailid);
                 gpibean.setIs_NewLine(0);
                 gpPack.list.add(gpibean);
               }
 
             }
 
           }
           else
           {
             if (5 == attach.getThingtype())
             {
               StoneBean stone = ArmingLogic.getStoneBeanByID(attach.getThingid());
               if (stone != null)
               {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(76);
                 gpibean.setContent(stone.getLevel() + "级" + stone.getName());
                 gpibean.setAct_id(1175);
                 gpibean.setP1(attach.getThingid());
                 gpibean.setP2(3);
                 gpibean.setP3(mailid);
                 gpibean.setP4(typeid);
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
             }
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("(已提取)");
             gpibean.setIs_NewLine(0);
             gpPack.list.add(gpibean);
           }
         }
       } else {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(10);
         gpibean.setContent("无");
         gpibean.setIs_NewLine(0);
         gpPack.list.add(gpibean);
       }
       if ((typeid == 0) || (typeid == 1))
       {
         gpibean = new GLN_Page_Item_Bean();
         gpibean.setType(62);
         gpibean.setContent("回复邮包");
         gpibean.setAct_id(1025);
         gpibean.setP1(bean.getFromid());
         gpibean.setIs_NewLine(1);
         gpPack.list.add(gpibean);
       }
       gpibean = new GLN_Page_Item_Bean();
       gpibean.setType(62);
       gpibean.setContent("删除此邮包");
       gpibean.setAct_id(1171);
       gpibean.setP1(typeid);
       gpibean.setP2(1);
       gpibean.setP3(mailid);
       gpibean.setIs_NewLine(1);
       gpPack.list.add(gpibean);
     } else {
       flag = false;
       RequestProcess.sendMsgBox(rps, "没有此邮包");
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 
   public static int send_mail2_takeattach(SanguoRequest req, SanguoResponse rps, Session ses) {
     GLN_Page_Pack gpPack = new GLN_Page_Pack();
 
     GLN_Page_Item_Bean gpibean = new GLN_Page_Item_Bean();
 
     int thingid = req.getP1();
     int typeid = req.getP2();
     int thingtype = req.getP3();
     int mailid = req.getP4();
     int act = req.getP5();
 
     int confirmmoney = 0;
     try {
       confirmmoney = Integer.parseInt(req.getP_str1().trim());
     }
     catch (Exception localException) {
     }
     boolean flag = true;
 
     gpPack.setPage_id(1186);
 
     gpPack.setPage_type(1);
 
     gpPack.setTitle("");
 
     gpPack.setImgId(0);
 
     gpPack.setPage_style(3);
 
     gpPack.setRtn_act_id(1185);
 
     gpPack.setRtn_p1(mailid);
     gpPack.setRtn_p2(typeid);
     gpPack.setRtn_p3(0);
     gpPack.setRtn_p4(0);
     gpPack.setRtn_p5(0);
 
     MailBean mail = MailLogic.getReciveMailDetail(mailid, ses.getRoleid());
     Attachment attach = null;
     if (mail != null) {
       attach = MailDAO.getMailAttachment(mailid, thingtype, thingid);
       if ((attach != null) && (attach.getState() == 0)) {
         if ((attach.getMoney() == 0) && (attach.getThingtype() == 0)) {
           if ((SanGuoUtil.MONEY_CONTROL) && (BankDAO.getUserTodayUseSilver(ses.getRoleid()) > Constant.getsilverlimit(ses.getRoleid()))) {
             RequestProcess.sendMsgBox(rps, "您今天的银两操作量已达到上限，无法再进行该操作.");
             return 1;
           }if ((SanGuoUtil.MONEY_CHECK) && (BankDAO.getUserAllMoneyInfo(ses.getRoleid()).getSilver() + attach.getNum() > Constant.getsilverlimit(ses.getRoleid()))) {
             RequestProcess.sendMsgBox(rps, "您的银两拥有量过多,暂时无法提取.");
             return 1;
           }
         }
         VipRoleInfo vip = VipLogic.getUserVipInfo(ses.getRoleid());
         if (attach.getMoney() == 0) {
           gpibean = new GLN_Page_Item_Bean();
           gpibean.setType(10);
           gpibean.setContent(MailLogic.takeAttachment(ses.getSid(), mailid, thingtype, thingid, 0));
           gpibean.setIs_NewLine(1);
           gpPack.list.add(gpibean);
         }
         else if (act == 0)
         {
           if (((req.getCid() != 357) && (req.getCid() != 907) && (req.getCid() != 917) && 
             (req.getCid() != 927) && (req.getCid() != 937) && (vip != null) && (vip.getLevel() >= 1)) || (
             ((req.getCid() == 357) || (req.getCid() == 907) || (req.getCid() == 917) || 
             (req.getCid() == 927) || (req.getCid() == 937)) && (vip != null) && (vip.getLevel() >= 2))) {
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("您目前有:" + User.getRoleSilver(ses.getRoleid()) + "两");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("发件人:(ID" + mail.getFromid() + ")" + mail.getFromusername());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             if (attach.getThingtype() == 1)
             {
               Goods_Bean goods = Goods_Logic.getGoodsInfo(attach.getThingid());
               if (goods != null) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("物品:" + goods.getName());
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
             }
             else if (attach.getThingtype() == 2)
             {
               Arming_Bean arming = ArmingLogic.getArmingBeanByID(attach.getThingid());
               if (arming != null) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("装备:" + arming.getName());
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
             } else if (attach.getThingtype() == 3)
             {
               CortegeBean bean = CortegeLogic.getMyCortege(1000, attach.getThingid());
               if (bean != null) {
                 gpibean = new GLN_Page_Item_Bean();
                 gpibean.setType(10);
                 gpibean.setContent("仙宠:" + bean.getName());
                 gpibean.setIs_NewLine(1);
                 gpPack.list.add(gpibean);
               }
             }
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("数量:" + attach.getNum());
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("对方报价:" + attach.getMoney() + "两");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(10);
             gpibean.setContent("输入对方报价完成交易");
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(35);
             gpibean.setContent("");
             gpibean.setP1(15);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
 
             gpibean = new GLN_Page_Item_Bean();
             gpibean.setType(62);
             gpibean.setContent("确定");
             gpibean.setAct_id(1186);
             gpibean.setP1(attach.getThingid());
             gpibean.setP2(typeid);
             gpibean.setP3(attach.getThingtype());
             gpibean.setP4(mailid);
             gpibean.setP5(1);
             gpibean.setIs_NewLine(1);
             gpPack.list.add(gpibean);
           }
           else
           {
             flag = false;
             RequestProcess.sendMsgBox(rps, "非VIP1及以上玩家无法提取邮包.");
           }
         } else if (act == 1) {
           if ((vip != null) && (vip.getLevel() >= 1)) {
             flag = false;
             RequestProcess.sendMsgBox(rps, MailLogic.takeAttachment(ses.getSid(), mailid, thingtype, thingid, confirmmoney));
 
             req.setP1(mailid);
             req.setP2(typeid);
             req.setP3(act);
             req.setP4(thingtype);
             req.setP5(thingid);
             return 2;
           }
           RequestProcess.sendMsgBox(rps, "非VIP1及以上玩家无法提取邮包.");
         }
       }
       else {
         flag = false;
         RequestProcess.sendMsgBox(rps, "没有该附件或附件已被提取!");
       }
 
     }
 
     if (flag) {
       rps.bufHT.put(Integer.valueOf(600), gpPack);
     }
     return 1;
   }
 }

/* Location:           C:\Users\HOUJUN\Desktop\fsdownload\xiyou_ceshi1.jar
 * Qualified Name:     xiyou_ceshi1.WEB-INF.classes.com.game.xiyou.sky_module.RequestMail
 * JD-Core Version:    0.6.2
 */